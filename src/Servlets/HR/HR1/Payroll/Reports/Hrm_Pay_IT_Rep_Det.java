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

public class Hrm_Pay_IT_Rep_Det extends HttpServlet {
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
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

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
             int procyear=0;
             int prcomonth=0;
             int offid=0;
             String chkbill="";
             try
             {
            	    offid=Integer.parseInt(request.getParameter("offid"));
            		procyear=Integer.parseInt(request.getParameter("year"));
            		prcomonth=Integer.parseInt(request.getParameter("month"));
            		chkbill=request.getParameter("chkbill");
             }
             
            
             
             catch(Exception e)
             {
            	 
             } 
            // System.out.println("Redirect Error :"+offid);
            // System.out.println("Redirect Error :"+chkbill);
             
             String subqry="";

             if(chkbill.equalsIgnoreCase("REG")){
             	subqry=  " AND BILL_TYPE_ID ='REG' AND SUPPLEMENT_TYPE_ID=0";
             }
             else if(chkbill.equalsIgnoreCase("SUP")){
             	subqry = "AND BILL_TYPE_ID ='SUP' AND SUPPLEMENT_TYPE_ID=1" ;
             }
             else{
             	subqry="AND ((BILL_TYPE_ID ='REG' AND SUPPLEMENT_TYPE_ID=0) OR (BILL_TYPE_ID ='SUP' AND SUPPLEMENT_TYPE_ID=1))";
             }
             
             
            		 //txtOffId="",salmonth="",salyear="",acc_office_code="",
             //numtoword="",acc_unit_id="",month_name="",emp_id=""; 
             //String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             try
     		{
     			query=" SELECT * " +
     					"FROM " +
     					"  (SELECT A.EMPLOYEE_ID, " +
     					"    EMPLOYEE_NAME, " +
     					"    DESIGNATION,DESIGNATION_ID, " +
     					"    DECODE(PAN_NO,NULL,' ',PAN_NO) AS PAN_NO, " +
     					"    TOTAL, " +
     					"    DECODE(IT_AMOUNT,NULL,0,IT_AMOUNT) AS IT_AMOUNT, " +
     					"    DECODE(NHISAMT,NULL,0,NHISAMT)     AS NHISAMT , " +
     					"    BILL_TYPE_ID, " +
     					"    OFFICE_NAME " +
     					"  FROM " +
     					"    (SELECT EMPLOYEE_ID, " +
     					"      DESIGNATION_ID " +
     					"    FROM HRM_EMP_CURRENT_POSTING " +
     					"    WHERE office_id             ="+offid+" " +
     					"    AND EMPLOYEE_STATUS_ID NOT IN ('SAN', 'VRS', 'DTH', 'DIS', 'MEV', 'CMR', 'RES') " +
     					"    ) A " +
     					"  JOIN " +
     					"    (SELECT PAY_PROCESS_ID, " +
     					"      ACCOUNTING_FOR_OFFICE_ID, " +
     					"      EMPLOYEE_ID " +
     					"    FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
     					"    WHERE PAY_PROCESS_ID IN " +
     					"      (SELECT PAY_PROCESS_ID " +
     					"      FROM HRM_PAY_REG_BILL_PROCESS_MST " +
     					"    WHERE PAY_PROCESS_MONTH="+prcomonth+" " +
     					"    AND PAY_PROCESS_YEAR   ="+procyear+" " +
     					" "+subqry+" " +
     					"    ) " +
     					"  )B " +
     					"  ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT PAY_PROCESS_ID, " +
     					"      BILL_TYPE_ID " +
     					"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
     					"    ORDER BY BILL_TYPE_ID " +
     					"    )BILL_TYPE " +
     					"  ON B.PAY_PROCESS_ID=BILL_TYPE.PAY_PROCESS_ID " +
     					"  JOIN " +
     					"    (SELECT EMPLOYEE_ID, BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW " +
     					"    )D " +
     					"  ON D.EMPLOYEE_ID=A.EMPLOYEE_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT EMPLOYEE_ID, BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW_7TH " +
     					"    )seventh " +
     					"  ON D.EMPLOYEE_ID=seventh.EMPLOYEE_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT EMPLOYEE_ID, " +
     					"      EMPLOYEE_INITIAL " +
     					"      || ' . ' " +
     					"      || EMPLOYEE_NAME AS EMPLOYEE_NAME, " +
     					"      DESIGNATION " +
     					"    FROM VIEW_EMPLOYEE2 " +
     					"    )C " +
     					"  ON C.EMPLOYEE_ID=A.EMPLOYEE_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT SUM(PAY_ELEMENT_VALUE) AS TOTAL , " +
     					"      EMPLOYEE_ID, " +
     					"      SALARY_PROCESS_ID " +
     					"    FROM HRM_PAY_EMP_EARNINGS_TRN " +
     					"    GROUP BY EMPLOYEE_ID, " +
     					"      SALARY_PROCESS_ID " +
     					"    ) I " +
     					"  ON I.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
     					"  AND I.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT EMPLOYEE_ID, " +
     					"      PAY_ELEMENT_ID, " +
     					"      SALARY_PROCESS_ID, " +
     					"      AMT_RECOVD_DUR_MONTH AS IT_AMOUNT " +
     					"    FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
     					"    WHERE PAY_ELEMENT_ID      ='D43' " +
     					"    AND AMT_RECOVD_DUR_MONTH <> 0 " +
     					"    )J " +
     					"  ON J.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
     					"  AND J.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT EMPLOYEE_ID, " +
     					"      PAY_ELEMENT_ID, " +
     					"      SALARY_PROCESS_ID, " +
     					"      AMT_RECOVD_DUR_MONTH AS NHISAMT " +
     					"    FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
     					"    WHERE PAY_ELEMENT_ID      ='D44' " +
     					"    AND AMT_RECOVD_DUR_MONTH <> 0 " +
     					"    AND IS_RECOVERY_EFFECTED  ='Y' " +
     					"    )K " +
     					"  ON K.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
     					"  AND K.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT EMPLOYEE_ID,PAN_NO FROM HRM_PAY_EMP_BANK_AC_MST " +
     					"    )pan " +
     					"  ON A.EMPLOYEE_ID=pan.EMPLOYEE_ID " +
     					"  LEFT OUTER JOIN " +
     					"    (SELECT OFFICE_ID, " +
     					"      OFFICE_NAME " +
     					"    FROM COM_MST_OFFICES " +
     					"    WHERE OFFICE_STATUS_ID ='CR' " +
     					"    )OFFI " +
     					"  ON B.ACCOUNTING_FOR_OFFICE_ID=OFFI.OFFICE_ID " +
     					"  ORDER BY ACCOUNTING_FOR_OFFICE_ID , " +
     					"    DESIGNATION_ID, " +
     					"    EMPLOYEE_ID " +
     					"  ) " +
     					"WHERE TOTAL >0 " +
     					"ORDER BY BILL_TYPE_ID,DESIGNATION_ID";

     		}
     		catch(Exception es)
     		{
     			
     		} 
     		
             try {
            	 output=request.getParameter("output");
                 
     
             System.out.println("calling output"+output);
             
             //String path1 = getServletContext().getRealPath("/images/")+File.separator;
            // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/IT_REPORT_1.jasper"));
             System.out.println("Report File:"+reportFile);   
             
             
             if(output.equalsIgnoreCase("EXCEl"))
 			{
 				System.out.println("EXCEL");
 				
 				generateExcelReport(request,response,query,connection);
             	
 			}
     		else
     		{
     			
     			
     				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/IT_REPORT_1.jasper"));
     			
     			}
     			
             if (!reportFile.exists())
             {
                 System.out.println("does not exsist");
                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
             }
             System.out.println(JRLoader.loadObject(reportFile.getPath()));
             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
            String month_name=monthNames[prcomonth-1];
             Map map=new HashMap();
             map.put("query",query);
             map.put("year",procyear);
             map.put("month",prcomonth);
             
             map.put("monthname", month_name);
         	  
           
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
             
         	if (output.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"Pay IT Report.html\"");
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
                       response.setHeader ("Content-Disposition", "attachment;filename=\"Pay IT Report.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (output.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Pay IT  Report.xls\"");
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
    @SuppressWarnings("deprecation")
	private void generateExcelReport(HttpServletRequest request,
			HttpServletResponse response, String query,
			Connection connection2) {
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 String off_nmae="";
		 int Emp_Id=0;
		 String empName="";
		 String Designation="";
		 int Total=0;
		 int itAmount=0;
		 int count=0;
		 int i=0;
		 int grd_tot=0;
		 int nhisAmt=0;
         String billtype="";
		 try
		 {
			 int cols=0;
			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFSheet sheet =  hwb.createSheet("Pay IT Report Details");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 rowhead.createCell((short) 0).setCellValue("Pay IT Report Details" );
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
					
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("EmpId");	
			 rowhead.createCell((short) 2).setCellValue("Employee Name");
			 rowhead.createCell((short) 3).setCellValue("Designation");
			 rowhead.createCell((short) 4).setCellValue("Pan No");
			 rowhead.createCell((short) 5).setCellValue("Total");
			 rowhead.createCell((short) 6).setCellValue("IT Amount");
			 rowhead.createCell((short) 7).setCellValue("NHIS Amount");
			 rowhead.createCell((short) 8).setCellValue("Bill Type");
			
			
			
			PreparedStatement	 ps=con.prepareStatement(query);
			ResultSet	 rs=ps.executeQuery();
			 while(rs.next()){
				 	i++;
				 	RowNo++;
				 					 	
				 	 Emp_Id=rs.getInt("EMPLOYEE_ID");
				 	 empName=rs.getString("EMPLOYEE_NAME");
				 	 Designation=rs.getString("DESIGNATION");
				 	 String panNo=rs.getString("PAN_NO");
				 	 Total=rs.getInt("TOTAL");
				 	 itAmount=rs.getInt("IT_AMOUNT");
				 	 nhisAmt=rs.getInt("NHISAMT");
				  	 billtype=rs.getString("BILL_TYPE_ID");

					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(Emp_Id);
					rowhead.createCell((short) 2).setCellValue(empName);
					rowhead.createCell((short) 3).setCellValue(Designation);
					rowhead.createCell((short) 4).setCellValue(panNo);
					rowhead.createCell((short) 5).setCellValue(Total);
					rowhead.createCell((short) 6).setCellValue(itAmount);
					rowhead.createCell((short) 7).setCellValue(nhisAmt);	
					rowhead.createCell((short) 8).setCellValue(billtype);
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Bill IT Report.xls\"");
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
