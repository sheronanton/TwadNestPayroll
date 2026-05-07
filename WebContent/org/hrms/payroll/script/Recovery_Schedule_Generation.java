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
		
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("LoadProcess")) {
			xml = "<response><command>LoadProcess</command>";
			System.out.println("under get");
			acc_unit_id = Integer.parseInt(request.getParameter("acc_unit_id"));
			acc_office_code=Integer.parseInt(request.getParameter("acc_office_code"));
			sales_year=Integer.parseInt(request.getParameter("sales_year"));
			sales_month=Integer.parseInt(request.getParameter("sales_month"));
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
			System.out.println(sql);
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
		
	

	
		System.out.println(xml);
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
	  	 	System.out.println("Welcome to the report");
			try
			{
				System.out.println("test2");
			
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
			System.out.println("Month Name"+month_name+"Sales_year"+sales_year+"sales_month"+sales_month+"office_code"+acc_office_code);
			System.out.println("UNITID Name"+acc_unit_id+"pay_process_id"+pay_process_id+"pay_bill_group_id"+pay_bill_group_id+"sales_year"+sales_year);
			ps=con.prepareStatement("Select  Pay_Bill_Subgroup_Id, Pay_Bill_Sub_Group_Desc, Pay_Bill_Subgroup_Short_Desc From  " +
    		" Hrm_Pay_Bill_Subgroup_Mst Where Pay_Bill_Group_Id=?  And Office_Id=?");
	    	ps.setString(1, pay_bill_group_id);
	    	ps.setInt(2, acc_office_code);
	    	res=ps.executeQuery();
	    	pay_sub="";
	    	while(res.next()){
	    		pay_sub=pay_sub+"'"+res.getString("Pay_Bill_Subgroup_Id")+"',";
	    		//pay_sub=pay_sub+res.getString("Pay_Bill_Subgroup_Id")+",";
	    	   	System.out.println("pay_sub"+pay_sub);
	    	}
	    	pay_sub=pay_sub.substring(0,pay_sub.length()-1);
	    	System.out.println("pay_sub"+pay_sub);
			System.out.println("test1");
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
	  	 	   if(recovery_code.equals("D07")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/FBF_Recover.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
	  		   else if(recovery_code.equals("D08")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/PHF_Recovery.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
	  	 	   else if(recovery_code.equals("D10")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/provident_fund.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
	  	 	   else if(recovery_code.equals("D11") || recovery_code.equals("D13")){
	  	 		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/House_Building_Allowance_master.jasper"));
	  	 	      System.out.println("Report File:"+reportFile); 
			
	  	 	   }
	  	 	   else if(recovery_code.equals("D12") || recovery_code.equals("D14")){
		  	 		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/House_Building_interest_advance.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				
		  	 	   }
	  	 	  else if(recovery_code.equals("D17")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/SPL_PF_Recovery.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
	 
				else if(recovery_code.equals("D28")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/marriage_advance.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D30")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/marriage_advance_II.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D33")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/festival_advance.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D34")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/handloomadvance.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D39")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/LIC_Recovery_january_2011.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D42")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/PLI_Recovery.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D43")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Tax_Recovery_january_2011_SD_10_new.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D44")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/EWF_Recovery.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D52")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Co-Operative.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D53")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Co-Operative_others.jasper"));
		  	 	      System.out.println("Report File:"+reportFile); 
				}
				else if(recovery_code.equals("D54")){
					reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Professional_Tax.jasper"));
		  	 	      System.out.println("Report File:"+reportFile);
		  	 	      }
				else
					reportFile=null;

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
		  	 	      String rtype= request.getParameter("cmbreporttype");
		  	 	      System.out.println("Cmbn Report type"+rtype);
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