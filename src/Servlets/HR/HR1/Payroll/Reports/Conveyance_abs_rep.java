package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;
import java.io.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.swing.plaf.synth.Region;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

public class Conveyance_abs_rep extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	File reportFile=null;
   	 Connection connection=null;
     try {
         ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
         String ConnectionString="";
         String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
         String strdsn=rs.getString("Config.DSN");
         String strhostname=rs.getString("Config.HOST_NAME");
         String strportno=rs.getString("Config.PORT_NUMBER");
         String strsid=rs.getString("Config.SID");
         String strdbusername=rs.getString("Config.USER_NAME");
         String strdbpassword=rs.getString("Config.PASSWORD");
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
         Class.forName(strDriver.trim());
         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
     }
     catch(Exception e) {
         System.out.println("Exception in connection..."+e);
     }   
              try
             {
                 HttpSession session=request.getSession(false);
                 if(session==null)
                 {
                  //   System.out.println(request.getContextPath()+"/index.jsp");
                     response.sendRedirect(request.getContextPath()+"/index.jsp");
                 }
               //  System.out.println(session);
             }catch(Exception e)
             {
             System.out.println("Redirect Error :"+e);
             }           
             int netamount=0;
             String output="";  String query="";
             int year=0,month=0;
             try
             {
            	 year=Integer.parseInt(request.getParameter("year"));
                 month=Integer.parseInt(request.getParameter("month"));
            	 
             }
             
            
             
             catch(Exception e)
             {
            	 
             } 
             System.out.println("Redirect Error :"+year);
             System.out.println("Redirect Error :"+month);
            		 //txtOffId="",salmonth="",salyear="",acc_office_code="",
             //numtoword="",acc_unit_id="",month_name="",emp_id=""; 
             //String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             try
     		{
     			query="SELECT designation_id, " +
     					"  designation, " +
     					"  COUNT(employee_id) AS cnt " +
     					"FROM " +
     					"  (SELECT employee_id FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
     					"  )A " +
     					"LEFT JOIN " +
     					"  (SELECT DISTINCT(EMPLOYEE_ID) AS emp_id " +
     					"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
     					"  WHERE PAY_ELEMENT_ID='E10' " +
     					"  AND SALARY_YEAR    IN ("+year+") " +
     					"  AND SALARY_MONTH   IN ("+month+") " +
     					"  )B " +
     					"ON a.employee_id=b.emp_id " +
     					"LEFT JOIN " +
     					"  ( SELECT employee_id,designation_id FROM hrm_emp_current_posting " +
     					"  )C " +
     					"ON a.employee_id=c.employee_id " +
     					"LEFT JOIN " +
     					"  (SELECT designation_id,designation FROM HRM_MST_DESIGNATIONS " +
     					"  )d " +
     					"ON c.designation_id=d.designation_id " +
     					"WHERE B.emp_id    IS NOT NULL " +
     					"GROUP BY designation_id, " +
     					"  designation " +
     					"ORDER BY designation_id";
     		}
     		catch(Exception es)
     		{
     			
     		}
     		
             try {
            	 output=request.getParameter("output");
                 
     
             System.out.println("calling output"+output);
             
             //String path1 = getServletContext().getRealPath("/images/")+File.separator;
             reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_pay_conveyance_rep.jasper"));
             System.out.println("Report File:"+reportFile);   
             
             
             if(output.equalsIgnoreCase("EXCEl"))
 			{
 				System.out.println("EXCEL");
 				
 				generateExcelReport(request,response,query,connection);
             	
 			}
     		else
     		{
     			
     			
     				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_pay_conveyance_rep.jasper"));
     			
     			}
     			
             if (!reportFile.exists())
             {
                 System.out.println("does not exsist");
                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
             }
             System.out.println(JRLoader.loadObject(reportFile.getPath()));
             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
            String month_name=monthNames[month-1];
             Map map=new HashMap();
             map.put("query",query);
             map.put("year",year);
             map.put("month",month);
             map.put("month_word", month_name);
         	  
           
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
             
         	if (output.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"PaySlip Report.html\"");
                    PrintWriter out = response.getWriter();
                    JRHtmlExporter exporter = new JRHtmlExporter();
                    exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                    exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                    exporter.exportReport();
                    out.flush();
                    out.close();
            }
            else if (output.equalsIgnoreCase("PDF"))   
            {           	  
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Slip Report.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (output.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Slip Report.xls\"");
                     JRXlsExporter exporterXLS = new JRXlsExporter(); 
                     exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 
                     ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
                     exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
                     exporterXLS.exportReport(); 
                     byte []bytes;
                     bytes = xlsReport.toByteArray();
                     ServletOutputStream ouputStream = response.getOutputStream();
                     ouputStream.write(bytes, 0, bytes.length);
                     
                     ouputStream.flush();
                     ouputStream.close();
                     
            }
    
         	}
         	catch(Exception e)
         	{
         		e.printStackTrace();
         	}
}
    private void generateExcelReport(HttpServletRequest request,
			HttpServletResponse response, String query,
			Connection connection2) {
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 String off_nmae="";
		
		 try
		 {
			 int cols=0;
			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFSheet sheet =  hwb.createSheet("Conveyance Abstract Report ");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 //sheet.removeMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 rowhead.createCell((short) 0).setCellValue("Conveyance Abstract Report " );
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			 //System.out.println("off_type--->"+off_type);
			
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("Designaiton");	
			 rowhead.createCell((short) 2).setCellValue("Count ");
			
			
			
			 int i=0;
		PreparedStatement	 ps=con.prepareStatement(query);
		ResultSet	 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	i++;
				 	RowNo++;
				 	String desig_name=rs.getString("DESIGNATION");
					int count=rs.getInt("cnt");
										
					//String date_of_join_office=rs.getString("date_of_join_office");
					//String Join_Date_Design=rs.getString("Join_Date_Design");
					//String Boar_Join_Date=rs.getString("Boar_Join_Date");
					//String Retire_Date=rs.getString("Retire_Date");
					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(desig_name);
					rowhead.createCell((short) 2).setCellValue(count);
					
					
					
					//rowhead.createCell((short) 8).setCellValue(Join_Date_Design);
					//rowhead.createCell((short) 9).setCellValue(date_of_join_office);
					////rowhead.createCell((short) 10).setCellValue(Retire_Date);	
					
				 
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Conveyance Abstract Report .xls\"");
		     ServletOutputStream fileOut = response.getOutputStream();
		     hwb.write(fileOut);
		     fileOut.close();
			
		 }
		 catch(Exception e)
		 {
			 System.out.println(e);
		 }
		
		
	}
}
