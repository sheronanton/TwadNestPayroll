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
import java.sql.Statement;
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
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;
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
public class Hrm_pay_emp_surrender_sanction_report_bulk extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null;
	Connection con = null;
	String xml = "";
    /**
     * @see HttpServlet#HttpServlet()
     */
	String [] month_names={"January","February","March","April","May","June","July","August","September","October","November","December"};
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  /** Session Checking */       
		  Connection con=null;
	        String xml="";
	        String command;
			command = request.getParameter("command");
	        boolean yes=false;
	        PrintWriter out = response.getWriter();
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
	//	String xml = "";
		
		 if(command.equalsIgnoreCase("getDetails"))
        {
        	try
			{
			 xml="<response><command>getDetails</command>";
			    int office_id=Integer.parseInt(request.getParameter("txtOffId"));
				int acct_unitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				String syear=request.getParameter("syear");
				String smonth=request.getParameter("smonth");
				
				//System.out.println("employee is->"+employee);
				System.out.println("office_id is->"+office_id);
				System.out.println("acct_unitid is->"+acct_unitid);
				System.out.println("syear is->"+syear);
				System.out.println("smonth is->"+smonth);
				
				String sql=         "SELECT employee, " +
				"  empname, " +
				"  flag, " +
				"  PAY_PROCESS_ID " +
				"FROM " +
				"  (SELECT EMPLOYEE_ID AS EMPLOYEE " +
				"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
				"  WHERE SLS_SANCTION_ID IN " +
				"    (SELECT SLS_SANCTION_ID " +
				"    FROM HRM_PAY_SLS_SAN_MST_NEW " +
				"    WHERE ACCOUNTING_OFFICE_ID=" +office_id+" " +
				"    ) " +
				"  AND sls_year = " +syear +" " +
				"  )sur " +
				"JOIN " +
				"  (SELECT employee_id, " +
				"    employee_name " +
				"    ||'.' " +
				"    ||employee_initial AS empname " +
				"  FROM hrm_mst_employees " +
				"  ) emp " +
				"ON emp.employee_id=sur.employee " +
				"JOIN " +
				"  (SELECT employee_id, " +
				"    PAY_PROCESS_ID, " +
				"    'y' AS flag " +
				"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
				"  WHERE PAY_PROCESS_ID IN " +
				"    (SELECT PAY_PROCESS_ID " +
				"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
				"    WHERE pay_process_year=" +syear +" " +
				"    AND PAY_PROCESS_MONTH = " +smonth +"" +
				"    AND BILL_TYPE_ID      ='SUP' " +
				"    AND SUPPLEMENT_TYPE_ID=2 " +
				"    ) " +
				"  )sub1 " +
				"ON sub1.employee_id=sur.employee"; 
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				while(rs.next())
				{
					 xml=xml+"<count><employee>"+rs.getInt("employee")+"</employee>";
						xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
						xml=xml+"<flag>"+rs.getString("flag")+"</flag>";
						xml=xml+"<PAY_PROCESS_ID>"+rs.getString("PAY_PROCESS_ID")+"</PAY_PROCESS_ID></count>";
					
				}
			}
				catch(Exception e)
				{
					System.out.println(e);
					xml=xml+"<flags>fail</flag>s</response>";
				}
				xml=xml+"<flags>success</flags></response>";
				System.out.println(xml);
				out.println(xml);
				out.close();
        }
        
		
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
		    int OFFICE_ID=Integer.parseInt(request.getParameter("txtOffId"));
	        int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("cmbOffice_code"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("eff_year"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("eff_month"));
			int unit_code=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			int pro_id=Integer.parseInt(request.getParameter("pro_id"));
			String  paygroup=request.getParameter("pay_bill_group_id");
			String  group=request.getParameter("group");
			Statement stmt=null,stmt1=null;
			String emp_id="";
			String sql1="select employee_id from HRM_PAY_REG_BILL_PROC_INCLSN where PAY_PROCESS_ID="+pro_id;
			 stmt1=con.createStatement();
			   ResultSet rst1=stmt1.executeQuery(sql1);
			   while(rst1.next())
   		    {
				   emp_id=emp_id+rst1.getInt("employee_id")+",";
   		    }
			   if(emp_id.equalsIgnoreCase(""))
			   {
				   emp_id="0";
			   }
			   else
			   {			   
			   emp_id=emp_id.substring(0,emp_id.length()-1);
			   }
		    	System.out.println(emp_id);
			System.out.println(emp_id);
			
			
			
			
			
			
			
			
			
			
			//String rgroup=request.getParameter("rgroup");
			String rtype=request.getParameter("output");

			System.out.println("report type  "+rtype);
		          JasperPrint jasperPrint=null;
		    	 	File reportFile=null;
			
			System.out.println("SALARY_YEAR="+SALARY_YEAR);

			System.out.println("ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID);

			System.out.println("SALARY_MONTH="+SALARY_MONTH);
			System.out.println("unit_code="+unit_code);
			System.out.println("group type  "+group);
  	 	     Map map=new HashMap();
  	 	  
 if(group.equalsIgnoreCase("C"))
  	 			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_emp_payroll_sls_report_bulk.jasper"));
 else
	 reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_Emp_sls_home_bulk.jasper"));
 
 System.out.println(reportFile);
  	 			String path=getServletContext().getRealPath("/WEB-INF/ReportSrc//");
  	 			path=path+"/";
  	 			System.out.println("path="+path);
  	 	 if (!reportFile.exists())
	      {
	          System.out.println("does not exsist");
	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
	      }
	      System.out.println(JRLoader.loadObject(reportFile.getPath()));
	     JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
  	 	      System.out.println("Report File:"+reportFile); 
  	  

  	 	     // map.put("month_word", month_names[SALARY_MONTH-1]);
	 	      map.put("year", SALARY_YEAR);
	 	      map.put("month",month_names[SALARY_MONTH-1]);	 
	 	      map.put("office_id",ACCOUNTING_FOR_OFFICE_ID);    	 	    
	 	      map.put("SUBREPORT_DIR",path);    
	 	      map.put("emp_id",emp_id);    
	 	     map.put("OFFICE_ID", OFFICE_ID);
  	 	    System.out.println(map);
  	 	    
  	 	      jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);  	 	      
  	 	      System.out.println("report type=" + rtype);
  	 	       if (rtype.equalsIgnoreCase("HTML"))   
  	 	       {
  	 	               response.setContentType("text/html");
  	 	               response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Report.html\"");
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
  	 	           response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Report.pdf\"");
  	 	           OutputStream out = response.getOutputStream();
  	 	           out.write(buf, 0, buf.length);
  	 	           out.close();
  	 	           
  	 	          
  	 	       }
  	 	       else if (rtype.equalsIgnoreCase("EXCEL"))   
  	 	       {
  	 	                response.setContentType("application/vnd.ms-excel");
  	 	                response.setHeader ("Content-Disposition", "attachment;filename=\"SLS Report.xls\"");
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