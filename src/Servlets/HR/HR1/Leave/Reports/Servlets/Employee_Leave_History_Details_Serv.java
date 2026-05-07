package Servlets.HR.HR1.Leave.Reports.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;

import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;

import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;


import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRCsvExporterParameter;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;

import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

public class Employee_Leave_History_Details_Serv extends HttpServlet{
	
private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
   
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }

    
  	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
  		
  	 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    public void doPost(HttpServletRequest request, 
            HttpServletResponse response) throws ServletException, IOException {
    	response.setContentType(CONTENT_TYPE);
  	 	System.out.println("Welcome to Servlet Post Method");
  	 	Connection connection=null;
  	 	Statement st=null;
  	     try{
         	LoadDriver driver=new LoadDriver();
         	connection=driver.getConnection();
                     
         }
         catch(Exception e){
         	System.out.println("Exception in opening connection :"+e); 
         }
  	 	JasperPrint jasperPrint=null;
  	 	File reportFile=null;
  	 	try 
  	 	{
  	 		
  	 		
  	 		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
  	 		
  	 		 String leave_his=request.getParameter("leave_his");
  	 	     Map map=new HashMap();
  	 		if(leave_his.equalsIgnoreCase("all")){
  	 			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_history_details_all.jasper"));	
  	 	
    	   	 	       	 	   
    	 	      map.put("emp_id", emp_id);
  	 		}
  	 		else{
  	 			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_history_details.jasper"));	
  	 		 String fin_year_from=request.getParameter("from_date");
  	 		 String fin_year_to=request.getParameter("to_date");
      	 	   System.out.println("to_date:"+fin_year_to); 
      	 	   Date from_date = df.parse(fin_year_from);    
      	 	   System.out.println("today"+from_date);
      	 	   Date to_date = df.parse(fin_year_to);    
    	 	   System.out.println("today"+to_date);
    	 	 
    	 	      map.put("from_date", from_date);
    	 	      map.put("to_date",to_date);
    	 	      map.put("emp_id", emp_id);
  	 		}
  	 	 if (!reportFile.exists())
	      {
	          System.out.println("does not exsist");
	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
	      }
	      System.out.println(JRLoader.loadObject(reportFile.getPath()));
	     JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
  	 	      System.out.println("Report File:"+reportFile); 
  	  
  		   System.out.println("emp_id:"+emp_id);
  	 	     
  	 	  
  	 	    
  	 	    
  	 	      jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
  	 	      String rtype= request.getParameter("report");
  	 	      //rtype="TXT";
  	 	      System.out.println("report type=" + rtype);
  	 	       if (rtype.equalsIgnoreCase("HTML"))   
  	 	       {
  	 	               response.setContentType("text/html");
  	 	               response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.html\"");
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
  	 	       {	System.out.println(rtype);
  	 	           byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
  	 	           response.setContentType("application/pdf");
  	 	           response.setContentLength(buf.length);
  	 	           response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.pdf\"");
  	 	           OutputStream out = response.getOutputStream();
  	 	           out.write(buf, 0, buf.length);
  	 	           out.close();
  	 	           
  	 	          
  	 	       }
  	 	       else if (rtype.equalsIgnoreCase("EXCEL"))   
  	 	       {
  	 	                response.setContentType("application/vnd.ms-excel");
  	 	                response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.xls\"");
  	 	                JRXlsExporter exporterXLS = new JRXlsExporter(); 
  	 	                exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 
  	 	                ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
  	 	                exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
  	 	                exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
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
  	 	    catch (Exception ex) 
  	 	   {
  	 	       String connectMsg = 
  	 	       "Could not create the report " + ex.getMessage() + " " + 
  	 	       ex.getLocalizedMessage();
  	 	       System.out.println(connectMsg);
  	 	  }
}
}

