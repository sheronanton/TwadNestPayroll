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

public class Adcoc_details_rep extends HttpServlet {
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
             String ecs_date="";
             try
             {
            	 ecs_date=request.getParameter("ecs_date");
                 
            	 
             }
             
            
             
             catch(Exception e)
             {
            	 
             } 
             System.out.println("Redirect Error :"+ecs_date);
             
            		 //txtOffId="",salmonth="",salyear="",acc_office_code="",
             //numtoword="",acc_unit_id="",month_name="",emp_id=""; 
             //String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             try
     		{
     			query="SELECT A.EMPLOYEE_ID,PAY_BILL_GROUP_ID, " +
    					"  empname,DESIGNATION_ID, " +
    					"  designation, " +
    					"  ECS_TRANS_DATE, " +
    					"  ADHOC_BILL_TYPE_DESC, " +
    					"  ECS_AMOUNT, " +
    					"  DECODE(REMARKS,NULL,' ',REMARKS) AS REMARKS " +
    					"FROM " +
    					"  (SELECT TO_CHAR(ECS_TRANS_DATE,'dd/mm/yyyy') AS ECS_TRANS_DATE, " +
    					"    EMPLOYEE_ID,DESIGNATION_ID, " +
    					"    ADHOC_BILL_TYPE_ID, " +
    					"    ECS_AMOUNT, " +
    					"    REMARKS " +
    					"  FROM HRM_PAY_ADHOC_BILL_TRN " +
    					"  WHERE ECS_TRANS_DATE=to_date('"+ecs_date+"','dd/mm/yyyy') " +
    					"  )A " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT employee_id, " +
    					"    employee_name " +
    					"    || '.' " +
    					"    || employee_initial AS empname, " +
    					"    designation " +
    					"  FROM view_employee2 " +
    					"  )B " +
    					"ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT ADHOC_BILL_TYPE_ID,ADHOC_BILL_TYPE_DESC FROM HRM_PAY_ADHOC_BILL_TYPES " +
    					"  )C " +
    					"ON A.ADHOC_BILL_TYPE_ID=C.ADHOC_BILL_TYPE_ID " +
    					"LEFT OUTER JOIN " +
    "(SELECT EMPLOYEE_ID,PAY_BILL_GROUP_ID FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
    ")D ON A.EMPLOYEE_ID=D.EMPLOYEE_ID ORDER BY PAY_BILL_GROUP_ID , EMPLOYEE_ID";
     		}
     		catch(Exception es)
     		{
     			
     		}
     		
             try {
            	 output=request.getParameter("output");
                 
     
             System.out.println("calling output"+output);
             
             //String path1 = getServletContext().getRealPath("/images/")+File.separator;
            // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_pay_conveyance_rep.jasper"));
            // System.out.println("Report File:"+reportFile);   
             
             
             if(output.equalsIgnoreCase("EXCEl"))
 			{
 				System.out.println("EXCEL");
 				
 				generateExcelReport(request,response,query,connection);
             	
 			}
     		else
     		{
     			
     			
     				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_Pay_Adhoc_Details_Rep.jasper"));
     			
     			}
     			
             if (!reportFile.exists())
             {
                 System.out.println("does not exsist");
                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
             }
             System.out.println(JRLoader.loadObject(reportFile.getPath()));
             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
           
             Map map=new HashMap();
             
             map.put("query",query);
             
           
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
             
         	 if (output.equalsIgnoreCase("PDF"))   
            {           	  
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"Adhoc details Report..pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            /*else if (output.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Physically Challenged Employees.xls\"");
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
                     
            }*/
    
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
			 HSSFSheet sheet =  hwb.createSheet("Adhoc details Report");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 //sheet.removeMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 rowhead.createCell((short) 0).setCellValue("Adhoc details Report" );
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			 //System.out.println("off_type--->"+off_type);
			
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("ECS Date");	
			 rowhead.createCell((short) 2).setCellValue("E Code ");
			 rowhead.createCell((short) 3).setCellValue("Employee Name");
			 rowhead.createCell((short) 4).setCellValue("Desiganation");
			 rowhead.createCell((short) 5).setCellValue("Adhoc Describtion ");
			 rowhead.createCell((short) 6).setCellValue("Ecs Amount ");
			 rowhead.createCell((short) 7).setCellValue("Remarks");
			
			
			
			 int i=0;
		PreparedStatement	 ps=con.prepareStatement(query);
		ResultSet	 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	i++;
				 	RowNo++;
				 	String ecs_dt=rs.getString("ECS_TRANS_DATE");
					int code=rs.getInt("EMPLOYEE_ID");
					String Emp_name=rs.getString("empname");
					String desig_name=rs.getString("DESIGNATION");
					String ad_type=rs.getString("ADHOC_BILL_TYPE_DESC");
					int ecs_mt=rs.getInt("ECS_AMOUNT");
					String remarks=rs.getString("REMARKS");
										
					//String date_of_join_office=rs.getString("date_of_join_office");
					//String Join_Date_Design=rs.getString("Join_Date_Design");
					//String Boar_Join_Date=rs.getString("Boar_Join_Date");
					//String Retire_Date=rs.getString("Retire_Date");
					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(ecs_dt);
					rowhead.createCell((short) 2).setCellValue(code);
					rowhead.createCell((short) 3).setCellValue(Emp_name);
					rowhead.createCell((short) 4).setCellValue(desig_name);
					rowhead.createCell((short) 5).setCellValue(ad_type);
					rowhead.createCell((short) 6).setCellValue(ecs_mt);
					rowhead.createCell((short) 7).setCellValue(remarks);
					
					
					
					//rowhead.createCell((short) 8).setCellValue(Join_Date_Design);
					//rowhead.createCell((short) 9).setCellValue(date_of_join_office);
					////rowhead.createCell((short) 10).setCellValue(Retire_Date);	
					
				 
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Adhoc details Report.xls\"");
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
