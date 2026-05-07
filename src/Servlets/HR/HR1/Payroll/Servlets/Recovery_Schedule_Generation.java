package Servlets.HR.HR1.Payroll.Servlets;



import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.Payroll.Model.CommonModel;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Recovery_Schedule_Generation extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con=driver.getConnection();
		CommonModel cm=new CommonModel();
		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");
		String command;
		PreparedStatement ps=null;
		ResultSet rs=null;
		command = request.getParameter("command");
		int acc_unit_id = 0,acc_office_code=0,sales_year,sales_month,pay_process_id;
		String pay_bill_group_id,recovery_code,month_name;
		HttpSession session = request.getSession(false);
		
//		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		
		Map<String, String[]> paramMap = request.getParameterMap();
		for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
		    System.out.println("------------------------------Parameter: " + entry.getKey() + " = " + Arrays.toString(entry.getValue()));
		}
		
		if (command.equalsIgnoreCase("LoadProcess")) {
			xml = "<response><command>LoadProcess</command>";
//			System.out.println("under get");
			acc_unit_id = Integer.parseInt(request.getParameter("acc_unit_id"));
			acc_office_code=Integer.parseInt(request.getParameter("acc_office_code"));
			sales_year=Integer.parseInt(request.getParameter("sales_year"));
			
			String salesMonthParam = request.getParameter("sales_month");
			 sales_month = 0; // default value or handle as needed

			if (salesMonthParam != null && !salesMonthParam.trim().isEmpty()) {
			    try {
			        sales_month = Integer.parseInt(salesMonthParam);
			    } catch (NumberFormatException e) {
			        // handle invalid number input
			        throw new IllegalArgumentException("Invalid sales_month value: " + salesMonthParam);
			    }
			} else {
			    // handle missing parameter
			    throw new IllegalArgumentException("Missing sales_month parameter");
			}
			
			
			
			String group=request.getParameter("group");
			String sql="";
			try
			{
				sql="SELECT PAY_PROCESS_ID, " +
				"  PAY_PROCESS_DESC " +
				"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
				"WHERE PAY_BILL_GROUP_ID     =? " +
				"AND ACCOUNTING_FOR_OFFICE_ID=? " +
				"AND pay_process_year        =? " +
				"AND pay_process_month       =? " +
				"AND BILL_TYPE_ID            ='REG'";
//				System.out.println(sql);
			   ps=con.prepareStatement(sql);
				ps.setString(1, group);
				ps.setInt(2, acc_office_code);
				ps.setInt(3, sales_year);
				ps.setInt(4, sales_month);
				rs=ps.executeQuery();		
			
			 xml=xml+"<flag>success</flag>";
			 while(rs.next())
			 {
			 xml=xml+"<count>";
			 xml=xml+"<SALARY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</SALARY_PROCESS_ID>";
			 xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
			 xml=xml+"</count>";
			 }
			
			}
			catch(Exception e)
			{
				xml=xml+"<flag>failure</flag>";
			}
			 xml=xml+"</response>";
		}
		
	

	
//		System.out.println(xml);
		out.println(xml);
		out.close();

	}
	
		

	

	
    public void doGet(HttpServletRequest request, 
            HttpServletResponse response) throws ServletException, IOException {
    	//PrintWriter outof=response.getWriter();
    	int acc_unit_id,acc_office_code,sales_year,sales_month,pay_process_id;
    	String pay_bill_group_id="",pay_sub="";
		String recovery_code,month_name;
		LoadDriver driver = new LoadDriver();
		con=driver.getConnection();
		ResultSet res=null;
			JasperPrint jasperPrint=null;
	  	 	File reportFile=null;
//	  	 	System.out.println("Welcome to the report");
			try
			{
//				System.out.println("test2");
				Map<String, String[]> paramMap = request.getParameterMap();
				for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
				    System.out.println("------------------------------Parameter: " + entry.getKey() + " = " + Arrays.toString(entry.getValue()));
				}
				
				
		    String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
		    sales_year=Integer.parseInt(request.getParameter("syear"));
			sales_month=Integer.parseInt(request.getParameter("smonth"));
			acc_office_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			acc_unit_id = Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
		    month_name=monthNames[sales_month-1];
			pay_process_id=Integer.parseInt(request.getParameter("pay_process_id"));
			pay_bill_group_id=request.getParameter("pay_bill_group_id");
			recovery_code=request.getParameter("recovery_code");
				
//				  sales_year=Integer.parseInt(request.getParameter("sales_year"));
//				  sales_month=Integer.parseInt(request.getParameter("sales_month"));
//				  month_name=request.getParameter("month_name");
//					acc_office_code=Integer.parseInt(request.getParameter("acc_office_code"));
//					acc_unit_id = Integer.parseInt(request.getParameter("acc_unit_id"));
//		
//					pay_process_id=Integer.parseInt(request.getParameter("pay_process_id"));
//					pay_bill_group_id=Integer.parseInt(request.getParameter("pay_bill_group_id"));
//					recovery_code=request.getParameter("recovery_code");
//			
//			System.out.println(recovery_code);
			String sup_type="";
//			System.out.println("Month Name"+month_name+"Sales_year"+sales_year+"sales_month"+sales_month+"office_code"+acc_office_code);
//			System.out.println("UNITID Name"+acc_unit_id+"pay_process_id"+pay_process_id+"pay_bill_group_id"+pay_bill_group_id+"sales_year"+sales_year);
			ps=con.prepareStatement("select ELEMENT_SUB_TYPE from HRM_PAY_ELEMENTS_MST where pay_element_id=?");
	    	ps.setString(1, recovery_code);
//	    	ps.setInt(2, acc_office_code);
	    	res=ps.executeQuery();
	    	pay_sub="";
	    	if(res.next()){
	    		sup_type=res.getString("ELEMENT_SUB_TYPE");
//	    		pay_sub=pay_sub+res.getString("Pay_Bill_Subgroup_Id")+",";
//	    	   	System.out.println("pay_sub"+pay_sub);
	    	}
	    	   String redir=getServletContext().getRealPath("WEB-INF/ReportSrc/");
	             String repdir=redir+"/";
//	             System.out.println(repdir);
	    

	
				  Map map=new HashMap();
	  	 	      map.put("month",month_name);
	  	 	      map.put("year", sales_year);
	  	 	      map.put("UNITID", acc_unit_id);
	  	 	      map.put("PROCESSID", pay_process_id);
	  	 	      map.put("PAYGROUPID", pay_bill_group_id);
	  	 	      map.put("OFFICEID", acc_office_code);
	  	 	      map.put("PAYSUBGROUPID", pay_sub);
	  	 	      map.put("SALESYEAR", sales_year);
	  	 	      map.put("SALESMONTH", sales_month);
	  	 	   if(recovery_code.equals("D01") || recovery_code.equals("D03") ){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/GPF_Recovery.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
				}
	  	 	else if(recovery_code.equals("D05") || recovery_code.equals("D06")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/CPS_Recovery.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
				}
	  	
	  		   else if(sup_type.equalsIgnoreCase("STD")|| sup_type.equalsIgnoreCase("STD")   && !recovery_code.equals("D02")&& !recovery_code.equals("D04")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/std_recovery_one_time.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	   map.put("element_id", recovery_code);
				}	
	  		 else if(sup_type.equalsIgnoreCase("TAX")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/tax_recovery_schedule.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	   map.put("element_id", recovery_code);
				}	
	  	 	   else if(recovery_code.equals("D10")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/RCP_GPF_installment_rep.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	   map.put("element_id", recovery_code);
				}
	  	 	   else if(recovery_code.equals("D11") || recovery_code.equals("D13") || recovery_code.equals("D15") || recovery_code.equals("D18") || recovery_code.equals("D20") || recovery_code.equals("D22")){
	  	 		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/House_Building_Allowance_master.jasper"));
//	  	 	      System.out.println("Report File:"+reportFile); 
	  	 	      map.put("SUBREPORT_DIR", repdir);
			
	  	 	   }
	  	 	   else if(recovery_code.equals("D12") || recovery_code.equals("D14") || recovery_code.equals("D16") || recovery_code.equals("D19") || recovery_code.equals("D21") || recovery_code.equals("D23")){
		  	 		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/House_Building_interest_advance.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	      map.put("SUBREPORT_DIR", repdir);
				
		  	 	   }
	  	 	  else if((sup_type.equalsIgnoreCase("RCP") || sup_type.equalsIgnoreCase("RCI")) && !recovery_code.equals("D17")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/RCP_installment_rep.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	   map.put("element_id", recovery_code);
				}
	 
	  	 	else if(recovery_code.equals("D39")){
				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/LIC_Recovery.jasper"));
//	  	 	      System.out.println("Report File:"+reportFile); 
	  	 	   map.put("element_id", recovery_code);
	  	 	   map.put("SUBREPORT_DIR", repdir);
			}
				else if(sup_type.equalsIgnoreCase("SAV")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Saving_shedule_rec.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
		  	 	   map.put("element_id", recovery_code);
				}
				else if(recovery_code.equals("D53")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Co-Operative_others.jasper"));
//		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else
				{
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/std_recovery_one_time.jasper"));
					map.put("element_id", recovery_code);
				}

//				   System.out.println(reportFile);
				   if(reportFile!=null)  {  
		  	 	      if (!reportFile.exists())
		  	 	      {
//		  	 	          System.out.println("does not exsist");
		  	 	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
		  	 	      }
//		  	 	      System.out.println(JRLoader.loadObject(reportFile.getPath()));
		  	 	      JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		  	 	     
		  	 	   java.util.List a=java.util.Arrays.asList("a");
		  	 	  
		  	 	    System.out.println(a);
		  	 	 System.out.println("===== Request Parameters =====");
	  	 	    	map.forEach((k, v) -> System.out.println(k + " = " + v));
	  	 	    	System.out.println("==============================");
		  	 	      jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
		  	 	      String rtype= request.getParameter("cmbreporttype");
//		  	 	      System.out.println("Cmbn Report type"+rtype);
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
		  	 	    	   
		  	 	    	System.out.println("===== Request Parameters =====");
		  	 	    	map.forEach((k, v) -> System.out.println(k + " = " + v));
		  	 	    	System.out.println("==============================");
		  	 	    	   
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
//		  	 		 System.out.println("Welcome To Servlet");
		  	 		response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/Recovery_Schedule_generation.jsp?msg=niljasper");
		  	 		 
		  	 	 }
		  	 		
		  	 	       }
		  	 	    catch (Exception ex) 
		  	 	   {
		  	 	       String connectMsg =  "Could not create report " + ex.getMessage() + " " + 
		  	 	       ex.getLocalizedMessage();
		  	 	    response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/Recovery_Schedule_generation.jsp?msg=server");
		  	 	       System.out.println(connectMsg);
		  	 	  }
			
			
		
    	
   
}
}