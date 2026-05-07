package Servlets.HR.HR1.Payroll.Reports;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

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

/**
 * Servlet implementation class Hrm_pay_emp_bank_details_reports
 */
public class Hrm_pay_emp_bank_details_reports extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_pay_emp_bank_details_reports() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		

    	//PrintWriter outof=response.getWriter();
    	int acc_unit_id,acc_office_code,sales_year,sales_month,pay_process_id;
    	String pay_bill_group_id="",pay_sub="";
		String recovery_code,month_name;
		LoadDriver driver = new LoadDriver();
		con=driver.getConnection();
		ResultSet res=null;
			JasperPrint jasperPrint=null;
	  	 	File reportFile=null;
	  	 	System.out.println("Welcome to the report");
			try
			{
				System.out.println("test2");
			
		    String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
		   int officeid=Integer.parseInt(request.getParameter("cmbOffice_code"));	
		  String output=request.getParameter("output");
		  System.out.println("officeid="+officeid);
				  Map map=new HashMap();

	  	 	      map.put("office_id", officeid);
	  	 	 
	  	 	   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Employee_Bank_Account_Details.jasper"));
	  	 	      System.out.println("Report File:"+reportFile); 
	  	 	 

				   System.out.println(reportFile);
				   if(reportFile!=null)  {  
		  	 	      if (!reportFile.exists())
		  	 	      {
		  	 	          System.out.println("does not exsist");
		  	 	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
		  	 	      }
		  	 	      System.out.println(JRLoader.loadObject(reportFile.getPath()));
		  	 	      JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		  	 	     
		  	 	    
		  	 	  
		  	 	    
		  	 	    
		  	 	      jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
		  	 	      String rtype= request.getParameter("output");
		  	 	      System.out.println("Cmbn Report type="+rtype);
		  	 	       if (rtype.equalsIgnoreCase("HTML"))   
		  	 	       {
		  	 	               response.setContentType("text/html");
		  	 	               response.setHeader ("Content-Disposition", "attachment;filename=\"Recovery_schedule_report.html\"");
		  	 	               PrintWriter out1 = response.getWriter();
		  	 	               JRHtmlExporter exporter = new JRHtmlExporter();
		  	 	               exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		  	 	               exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		  	 	               exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out1);
		  	 	               exporter.exportReport();
		  	 	               out1.flush();
		  	 	               out1.close();
		  	 	       }
		  	 	       else if (rtype.equalsIgnoreCase("PDF"))   
		  	 	       {
		  	 	           byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
		  	 	           response.setContentType("application/pdf");
		  	 	           response.setContentLength(buf.length);
		  	 	           response.setHeader ("Content-Disposition", "attachment;filename=\"Recovery_schedule_report.pdf\"");
		  	 	           OutputStream out1 = response.getOutputStream();
		  	 	           out1.write(buf, 0, buf.length);
		  	 	           out1.close();
		  	 	          
		  	 	       }
		  	 	       else if (rtype.equalsIgnoreCase("EXCEL"))   
		  	 	       {
		  	 	                response.setContentType("application/vnd.ms-excel");
		  	 	                response.setHeader ("Content-Disposition", "attachment;filename=\"Recovery_schedule_report.xls\"");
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
		  	 	 else {
		  	 		 System.out.println("Welcome To Servlet");
		  	 		response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/Recovery_Schedule_generation.jsp?msg=niljasper");
		  	 		 
		  	 	 }
		  	 		
		  	 	       }
		  	 	    catch (Exception ex) 
		  	 	   {
		  	 	       String connectMsg = 
		  	 	       "Could not create report " + ex.getMessage() + " " + 
		  	 	       ex.getLocalizedMessage();
		  	 	    response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/Recovery_Schedule_generation.jsp?msg=server");
		  	 	       System.out.println(connectMsg);
		  	 	  }
			
			
		
    	
   

		
		
		
		
		
	}

}
