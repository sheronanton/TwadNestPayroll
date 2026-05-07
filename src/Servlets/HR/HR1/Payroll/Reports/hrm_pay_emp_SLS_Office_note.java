package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;
import java.io.*;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

import com.bala.nic.EnglishNumberToWords;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;


public class hrm_pay_emp_SLS_Office_note extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	String pay_group="";
    	String pay_sub="";
        String Net_Amount="";
    	int unit_id=0;
    	int office_id=0;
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
                 
                
                 
                
           
                 
               
      		 
            	String cmd=request.getParameter("cmd");
            	String sls_id=request.getParameter("sls_id");
            	 
            	 if(cmd.equalsIgnoreCase("O"))
            	 {
            		 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_sls_Office_Note.jasper"));
            	 }
            	 else
            		 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_sls_Draft_proceding.jasper"));
            	 
            	 
   	 			String path=getServletContext().getRealPath("/WEB-INF/ReportSrc//");
   	 			path=path+"/";
   	 			System.out.println("path="+path);

      		    

            Map map=new HashMap();
       
            
                 map.put("sanc_id",Integer.parseInt(sls_id));
        
      
            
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
           

          System.out.println("Map="+map);
           
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
             output="PDF";
         	if (output.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Office Note.html\"");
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
                       response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Office Note.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (output.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Office Note.xls\"");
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
