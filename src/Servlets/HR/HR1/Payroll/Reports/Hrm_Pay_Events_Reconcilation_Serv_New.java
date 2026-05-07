package Servlets.HR.HR1.Payroll.Reports;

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
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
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

/**
 * Servlet implementation class Hrm_Pay_Bill_Process_Validation
 */
public class Hrm_Pay_Events_Reconcilation_Serv_New extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
	String [] month_names={"January","February","March","April","May","June","July","August","September","October","November","December"};
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  /** Session Checking */               
   
                           
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType(CONTENT_TYPE);
		   //PrintWriter out=response.getWriter(); 
	        
	        /* Variables Declaration */ 
	       
		   Connection con=null;
	        String xml="";
	        boolean yes=false;
	        /* Session Checking */
	        HttpSession session = request.getSession(false);       
	    	try {
				if (session == null) {
					xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
					//out.println(xml);
					System.out.println(xml);
					//out.close();
					return;

				}
				System.out.println(session);

			} catch (Exception e) {
				System.out.println("Redirect Error :" + e);
			}   
	     
	        /* Database Connection */
	        try {
	        	LoadDriver driver = new LoadDriver();
				con=driver.getConnection();
				CommonModel cm=new CommonModel();
	        } catch (Exception e) {
	            System.out.println("Exception in opening connection :" + e);
	           

	        }
	        int count=0;
	        
	        String userid=(String)session.getAttribute("UserId");
	        System.out.println("session id is:"+userid);
	        String html="";
	        String updatedby=(String)session.getAttribute("UserId");
	       
	        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
	        java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			response.setContentType("text/xml");
			response.setHeader("Cache-Control", "no-cache");
	     
			try
			{
				xml="";
	        /* Variables Declaration */ 	
	      //  String command=request.getParameter("command");
	        int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("cmbOffice_code"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("syear"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("smonth"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("pro_id"));
			String PAY_BILL_GROUP_ID=request.getParameter("pay_group_id");
			int unit_code=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			System.out.println("pay bill group id  "+PAY_BILL_GROUP_ID );
			String rgroup=request.getParameter("rgroup");
			String rtype=request.getParameter("rtype");
			//xml="<response>";
			


//			if(command.equalsIgnoreCase("Earnings"))
//			{
			     	          
//		         
//		          CallableStatement call1=con.prepareCall("{call  hrm_pay_list_events(?,?,?,?,?)}");
//		         
//		          call1.setInt(1,SALARY_PROCESS_ID);
//		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
//		          call1.setString(3,PAY_BILL_GROUP_ID);
//		          call1.setInt(4,SALARY_YEAR);
//		          call1.setInt(5,SALARY_MONTH);	
//		    
//		          call1.execute();
//		         
//		          xml=xml+"<command>Earnings</command>";
				
//			}
			System.out.println("report type  "+rtype);
		          JasperPrint jasperPrint=null;
		    	 	File reportFile=null;
			
			System.out.println("SALARY_YEAR="+SALARY_YEAR);
			System.out.println("SALARY_PROCESS_ID="+SALARY_PROCESS_ID);
			System.out.println("ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID);
			System.out.println("PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID);
			System.out.println("SALARY_MONTH="+SALARY_MONTH);
			System.out.println("unit_code="+unit_code);
			
  	 	     Map map=new HashMap();
  	 		if(rgroup.equalsIgnoreCase("element")){
  	 			System.out.println("SALARY_YEAR="+SALARY_YEAR);
  	 			System.out.println("rgroup="+rgroup);
  	 			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_Emp_Events_Reports_element_New.jasper"));	
  	 		

  	 		}
  	 		else{
  	 			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_Emp_Events_Reports_employee_New.jasper"));	
  	 	
  	 		}
  	 	 if (!reportFile.exists())
	      {
	          System.out.println("does not exsist");
	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
	      }
	      System.out.println(JRLoader.loadObject(reportFile.getPath()));
	     JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
  	 	      System.out.println("Report File:"+reportFile); 
  	  

  	 	   map.put("month_word", month_names[SALARY_MONTH-1]);
	 	      map.put("year", SALARY_YEAR);
	 	      map.put("month",SALARY_MONTH);
	 	    //  map.put("unit_id", unit_code);
	 	    // map.put("office_id",ACCOUNTING_FOR_OFFICE_ID);    	 	    
	 	     map.put("process_id", SALARY_PROCESS_ID);
	 	   // map.put("pay_group", PAY_BILL_GROUP_ID);
  	 	  
  	 	    
  	 	    
  	 	      jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);  	 	      
  	 	      System.out.println("report type=" + rtype);
  	 	       if (rtype.equalsIgnoreCase("HTML"))   
  	 	       {
  	 	               response.setContentType("text/html");
  	 	               response.setHeader ("Content-Disposition", "attachment;filename=\"Monthly Paybill Events Reconcilation Reports.html\"");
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
  	 	           response.setHeader ("Content-Disposition", "attachment;filename=\"Monthly Paybill Events Reconcilation Reports.pdf\"");
  	 	           OutputStream out = response.getOutputStream();
  	 	           out.write(buf, 0, buf.length);
  	 	           out.close();
  	 	           
  	 	          
  	 	       }
  	 	       else if (rtype.equalsIgnoreCase("EXCEL"))   
  	 	       {
  	 	                response.setContentType("application/vnd.ms-excel");
  	 	                response.setHeader ("Content-Disposition", "attachment;filename=\"Monthly Paybill Events Reconcilation Reports.xls\"");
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
			
			catch(Exception e)
			{
				System.out.println("exception thrown "+ e);
				//xml="<response><flag>success</flag></response>";
			}
	        
			//out.print(xml);
			//System.out.println("xml  "+xml);
	        
	      //  out.close();
	        }
}