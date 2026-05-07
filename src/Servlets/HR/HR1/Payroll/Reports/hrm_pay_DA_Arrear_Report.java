package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;


public class hrm_pay_DA_Arrear_Report extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
   String sub_type="";
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {}
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
   	 Connection connection=null;
   	 PreparedStatement ps=null;
   	 ResultSet res=null;
   	 String col="";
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
     File reportFile=null,path=null,path1=null,path2=null;
     String rtype= request.getParameter("cmbReportType");
   try 
     { 
	   String output="",txtOffId="",
       month_name="",
       paygroup="",paysubgroup=""; 
	   int salmonth = 0,salyear=0,acc_unit_id=0,acc_office_code=0,pay_process_id=0;
       String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
       try {
    	   rtype=request.getParameter("output");
           txtOffId=request.getParameter("txtOffId");
           salmonth=Integer.parseInt(request.getParameter("eff_month"));
           salyear=Integer.parseInt(request.getParameter("eff_year"));
           acc_office_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			acc_unit_id = Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			paygroup=request.getParameter("pay_bill_group_id");
			col=request.getParameter("color");
		    month_name=monthNames[salmonth-1];
		    pay_process_id=Integer.parseInt(request.getParameter("pro_id"));
		 
		  
	
       }                
       catch(Exception e) {
           System.out.println("Exception in assigning..."+e);
       }
       
			String reportsDirPath = request.getRealPath("/WEB-INF/ReportSrc/");
			
            System.out.println("report path"+ reportsDirPath);
            String s1=reportsDirPath+"/";

         
          // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/pay_bill_rep_home.jasper"));
            if(col.equalsIgnoreCase("C"))
                reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/DA_ARREAR_REPORT.jasper"));
           else
        	   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/DA_ARREAR_REPORT_black.jasper"));
    	 
            
            
           // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/DA_ARREAR_REPORT.jasper"));
//           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           if (!reportFile.exists())
           {
               System.out.println("does not exsist");
               throw new JRRuntimeException("File J not found. The report design must be compiled first.");
           }
           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
           Map map=new HashMap();
           
           map.put("SUBREPORT_DIR",s1);           
           map.put("proc_id", pay_process_id);
            map.put("office_id",acc_office_code);             
          
           JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);    
           if (rtype.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"DA ARREAR BILL REPORT.html\"");
                    PrintWriter out = response.getWriter();
                    JRHtmlExporter exporter = new JRHtmlExporter();
                    exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                    exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                    exporter.exportReport();
                    out.flush();
                    out.close();
            }
            else if (rtype.equalsIgnoreCase("PDF"))   
            {           	  
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"DA ARREAR BILL REPORT.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (rtype.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"DA ARREAR BILL REPORT.xls\"");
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
       
        } catch (Exception ex) 
        {
            String connectMsg = 
            "Could not create the report " + ex.getMessage() + " " + 
            ex.getLocalizedMessage();
            System.out.println(connectMsg);
       }
}
}
