package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;
import java.io.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.lowagie.text.pdf.PdfWriter;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

public class hrm_pay_slip_specific_emp extends HttpServlet {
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
             String output="",txtOffId="",salmonth="",salyear="",acc_office_code="",
             numtoword="",acc_unit_id="",month_name="",emp_id=""; 
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             
             try {
                 output=request.getParameter("output");
                 System.out.println(output);
                 txtOffId=request.getParameter("txtOffId");
                 salmonth=request.getParameter("eff_month");
                 salyear=request.getParameter("eff_year");
                 emp_id=request.getParameter("eid");
      		    month_name=monthNames[Integer.parseInt(salmonth)-1];
           
      		
      	      String Net_Amount="";
      		    
      	    Net_Amount=  "(Rupees "+EnglishNumberToWords.convert(netamount)+" Only)";
      		    
      	  BigDecimal employee = new BigDecimal(emp_id); 
       	  
          int	accounting_for_office_id=0;
          	  
          	  
          	  String sql="select pay_process_id as pay_process_id,accounting_for_office_id from hrm_pay_reg_bill_proc_inclsn where employee_id="+employee+" and pay_process_year="+salyear+" and pay_process_month="+salmonth + " and pay_process_id>0 ";
            		    
            		    Statement stmt=connection.createStatement();
            		    ResultSet rst=stmt.executeQuery(sql);
            		  int pay_process_id=0;  
            		    if(rst.next())
            		    {
            		    	pay_process_id=rst.getInt("pay_process_id");
            		    	accounting_for_office_id=rst.getInt("accounting_for_office_id");
            		    }
            		    System.out.println(netamount +","+ sql);
      		    
            		    String ptype=request.getParameter("ptype1");   
             System.out.println("calling servlet");
             String path1 = getServletContext().getRealPath("/images/")+File.separator;
             
             
             
             
             int comYear=0;
             int comMonth=0;
             
             String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
      		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
      		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
         PreparedStatement psp=connection.prepareStatement(sqlqry);
         ResultSet rest=psp.executeQuery();
         if(rest.next()){
      	   comYear=rest.getInt("comYear");
      	   comMonth=rest.getInt("comMonth");
         }
         
         
         if ((Integer.parseInt(salyear) <  comYear) || (Integer.parseInt(salyear)==comYear && Integer.parseInt(salmonth)< comMonth) ) {
        		System.out.println("6th pay");
        	 if(ptype.equalsIgnoreCase("P"))
             {
            	 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip_black.jasper"));
             }
            	 else
           	{
           	   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip.jasper"));
                System.out.println("Report File:"+reportFile);                              
            }  
        }      
        else{
        	System.out.println("7th pay");
        	if(ptype.equalsIgnoreCase("P"))  {
       	      reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip_black_7th.jasper"));
           }
       	 else{
      	    reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip_7th.jasper"));
                                      
             }  
        }
           /*  
             if(ptype.equalsIgnoreCase("P"))
             {
            	 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip_black.jasper"));
             }
            	 else
           	{
           	 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip_7th.jasper"));
                System.out.println("Report File:"+reportFile);                              
            }  */
             //reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_slip.jasper"));
             System.out.println("Report File:"+reportFile);                                      
            
             
             String pdf_owner_pwd=null;
             String pdf_user_pwd=null;
             ResourceBundle rs1 = ResourceBundle
						.getBundle("Servlets.Security.servlets.Config");
             pdf_owner_pwd = rs1.getString("Config.PDF_OWNER_PASSWORD");
             pdf_user_pwd = rs1.getString("Config.PDF_USER_PASSWORD");
             
             
             if (!reportFile.exists())
             {
                 System.out.println("does not exsist");
                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
             }
             System.out.println(JRLoader.loadObject(reportFile.getPath()));
             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
             String redir=getServletContext().getRealPath("WEB-INF/ReportSrc/");
             String repdir=redir+"/";
             System.out.println(repdir);
             BigDecimal employee1 = new BigDecimal(emp_id); 

             Map map=new HashMap();
             map.put("emp_id",employee1);
             map.put("month",salmonth);
             map.put("year",salyear);
             map.put("month_words",month_name);
             map.put("SUBREPORT_DIR",repdir);
             map.put("net_pay_word",Net_Amount);
             map.put("img", path1);
             map.put("process_id", pay_process_id);
         	map.put("office_id",accounting_for_office_id);
         	System.out.println("employee1"+employee1);
         	System.out.println("salmonth"+salmonth);
         	System.out.println("month_name"+month_name);
         	System.out.println("sub Directo"+repdir);
         	System.out.println("netAmount"+Net_Amount);
         	System.out.println("pay_process_id"+pay_process_id);
           	System.out.println("accounting_for_office_id"+accounting_for_office_id);
          
            
           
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
//      		String ss="test";
//      		// JasperReport jr=JasperCompileManager.compileReportToFile(jasperReport);
//             JasperPrint jp=JasperFillManager.fillReport(jasperReport,map,connection);
//             JRPdfExporter exporter = new JRPdfExporter();      
//             exporter.setParameter(JRExporterParameter.JASPER_PRINT, jp);
//             exporter.setParameter(JRExporterParameter.OUTPUT_FILE,new File("/home/nic/upload/"+ss));
//             exporter.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, "hi");
//             exporter.setParameter(JRPdfExporterParameter.USER_PASSWORD, "hi");
//             exporter.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
//             exporter.exportReport();
//      		
      		
//      	  JRPdfExporter exp = new JRPdfExporter();
//          exp.setParameter(JRPdfExporterParameter.IS_128_BIT_KEY, Boolean.TRUE);
//          exp.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
//          exp.setParameter(JRPdfExporterParameter.USER_PASSWORD, "twadnest");
//          exp.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, "test");
//      		
//         	System.out.println("inside pdf");
//        	  byte buf[] =
//                    	JasperExportManager.exportReportToPdf(jasperPrint);  
                    response.setContentType("application/pdf");
                  //  response.setContentLength(buf.length);
                    response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Slip .pdf\"");
                    OutputStream out = response.getOutputStream();
                    JRPdfExporter exporter = new JRPdfExporter();
                    
                    exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, out);
                    exporter.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, pdf_owner_pwd);
                    exporter.setParameter(JRPdfExporterParameter.USER_PASSWORD, pdf_user_pwd);
                    exporter.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
                    exporter.setParameter(JRPdfExporterParameter.PERMISSIONS, PdfWriter.AllowPrinting);
                    exporter.exportReport();
                    //out.write(buf, 0, buf.length);
                ///    out.close();
      
        
             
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
}
