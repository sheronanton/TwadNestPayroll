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

public class Conveyance_emp_rep extends HttpServlet {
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
     			query="SELECT ACCOUNTING_FOR_OFFICE_ID, " +
     					"  Office_Short_Name, " +
     					"  A.EMPLOYEE_ID, " +
     					"  Empname, " +
     					"  Designation, " +
     					"  Pay_Band, " +
     					"  Gradepay, " +
     					"  Basic_Pay_EL, " +
     					"  PAY_ELEMENT_VALUE " +
     					"FROM " +
     					"  (SELECT EMPLOYEE_ID, " +
     					"    PAY_ELEMENT_VALUE, " +
     					"    ACCOUNTING_FOR_OFFICE_ID " +
     					"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
     					"  WHERE SALARY_YEAR ="+year+"" +
     					"  AND SALARY_MONTH  ="+month+" " +
     					"  AND PAY_ELEMENT_ID='E10' " +
     					"  )A " +
     					"LEFT OUTER JOIN " +
     					"  (SELECT Employee_Id, " +
     					"    Employee_Name " +
     					"    || '.' " +
     					"    || Employee_Initial AS Empname , " +
     					"    Office_Short_Name, " +
     					"    Designation " +
     					"  FROM View_Employee2 " +
     					"  ) B " +
     					"ON A.Employee_Id=B.Employee_Id " +
     					"LEFT OUTER JOIN " +
     					"  (SELECT Employee_Id, " +
     					"    Pay_Band, " +
     					"    Gradepay, " +
     					"    BASIC_PAY AS Basic_Pay_EL " +
     					"  FROM Hrm_Pay_Emp_Basicpay_View " +
     					"  )C " +
     					"ON C.Employee_Id=A.Employee_Id " +
     					"LEFT OUTER JOIN " +
     					"  (SELECT Office_Id,Off_Order FROM Com_Mst_All_Offices_View " +
     					"  ) I " +
     					"ON I.Office_Id=A.ACCOUNTING_FOR_OFFICE_ID " +
     					"left outer join " +
     					"(SELECT employee_id,designation_id FROM hrm_emp_current_posting " +
     					")k ON a.EMPLOYEE_ID=k.EMPLOYEE_ID "+

     					"ORDER BY Off_Order,designation_id, " +
     					"  Empname";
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
     			
     			
     				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_emp_conveyance_rep.jasper"));
     			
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
			 HSSFSheet sheet =  hwb.createSheet("Conveyance Employee Report ");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 //sheet.removeMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 rowhead.createCell((short) 0).setCellValue("Conveyance Employee Report " );
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			 //System.out.println("off_type--->"+off_type);
			
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("Eocde");	
			 rowhead.createCell((short) 2).setCellValue("Emp Name ");
			 rowhead.createCell((short) 3).setCellValue("Designation ");
			 rowhead.createCell((short) 4).setCellValue("Office Name ");
			 rowhead.createCell((short) 5).setCellValue("Pay Band ");
			 rowhead.createCell((short) 6).setCellValue("Grade Pay ");
			 rowhead.createCell((short) 7).setCellValue("Basic Pay ");
			 rowhead.createCell((short) 8).setCellValue("Conveyance Amount ");
			
			
			
			 int i=0;
		PreparedStatement	 ps=con.prepareStatement(query);
		ResultSet	 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	i++;
				 	RowNo++;
				 	String desig_name=rs.getString("DESIGNATION");
				 	int ecode=rs.getInt("EMPLOYEE_ID");
				 	String	ename=rs.getString("Empname");
				 	 desig_name=rs.getString("Designation");
				 	String	off_name=rs.getString("Office_Short_Name");
				 	String pay_band=rs.getString("Pay_Band");
				 	String basic_pay=rs.getString("Basic_Pay_EL");
				 	String grade_pay=rs.getString("Gradepay");
				 	int pay_ele_value=rs.getInt("PAY_ELEMENT_VALUE");
					
										
					//String date_of_join_office=rs.getString("date_of_join_office");
					//String Join_Date_Design=rs.getString("Join_Date_Design");
					//String Boar_Join_Date=rs.getString("Boar_Join_Date");
					//String Retire_Date=rs.getString("Retire_Date");
					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(ecode);
					rowhead.createCell((short) 2).setCellValue(ename);
					rowhead.createCell((short) 3).setCellValue(desig_name);
					rowhead.createCell((short) 4).setCellValue(off_name);
					rowhead.createCell((short) 5).setCellValue(pay_band);
					rowhead.createCell((short) 6).setCellValue(grade_pay);
					rowhead.createCell((short) 7).setCellValue(basic_pay);
					rowhead.createCell((short) 8).setCellValue(pay_ele_value);
					
					
					
					//rowhead.createCell((short) 8).setCellValue(Join_Date_Design);
					//rowhead.createCell((short) 9).setCellValue(date_of_join_office);
					////rowhead.createCell((short) 10).setCellValue(Retire_Date);	
					
				 
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Conveyance Employee Report .xls\"");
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
