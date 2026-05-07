package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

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
import java.lang.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Hrm_pay_emp_suspended extends HttpServlet {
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

	@SuppressWarnings("null")
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		int empid = 0,tot=0;
		
		command = request.getParameter("command");
		
		HttpSession session = request.getSession(false);
	
		String updatedby = (String) session.getAttribute("UserId");

		
		
		if (command.equalsIgnoreCase("GetStatus"))
		{
			xml="";
			int employee=Integer.parseInt(request.getParameter("emp_id"));
			
			
			try
			{
			
			xml+="<response><command>GetStatus</command>";
			String sql="select EMPLOYEE_STATUS_ID from HRM_EMP_CURRENT_POSTING WHERE EMPLOYEE_ID="+employee;
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			while(rst.next())
			{
				xml+="<empstatus>"+rst.getString("EMPLOYEE_STATUS_ID")+"</empstatus>";
			}
			String sql1="SELECT COUNT(*) AS TOT FROM  HRM_PAY_EMP_SUSPENSION_LINK  WHERE EMPLOYEE_ID="+employee;
			System.out.println(sql1);
			Statement stm=con.createStatement();
			ResultSet rs=stm.executeQuery(sql1);
			while(rs.next())
			         tot=rs.getInt("TOT");
			
			if(tot>0)
			
			{
				  xml+="<flag>entry</flag>";
			 String sql2="SELECT TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy')AS DATE_EFFECTIVE_FROM , REMARK FROM HRM_PAY_EMP_SUSPENSION_LINK WHERE EMPLOYEE_ID="+employee;
			 System.out.println(sql2);
			 Statement stm1=con.createStatement();
				ResultSet rs1=stm.executeQuery(sql2);
			  while(rs1.next())
			  {
				  xml+="<effectdate>"+rs1.getString("DATE_EFFECTIVE_FROM")+"</effectdate>";
				  xml+="<remark>"+rs1.getString("remark")+"</remark>";
				  
			  }
			
			
			}
			
			else
			{
				 xml+="<flag>entry</flag>";
			}
			
			
			
			
			
			
			
			
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		}
		else if(command.equalsIgnoreCase("empcheck"))
		{
			xml="";
			
			System.out.println("Employee checking");
			
			xml=xml+"<response><command>empcheck</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				
				ps=con.prepareStatement("SELECT ename.EMPLOYEE_ID, " 
						+"  emp_name, " 
						+"  DESIGNATION " 
						+"FROM ( " 
						+"  (SELECT employee_id , " 
						+"    employee_prefix " 
						+"    ||' ' " 
						+"    ||employee_initial " 
						+"    ||'.' " 
						+"    ||employee_name AS emp_name " 
						+"  FROM hrm_mst_employees " 
						+"  WHERE employee_id= ?" 
						+"  ) ename " 
						+"JOIN " 
						+"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " 
						+"  )d_id " 
						+"ON ename.EMPLOYEE_ID=d_id.EMPLOYEE_ID " 
						+"JOIN " 
						+"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " 
						+"  )des " 
						+"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) " 
						+"ORDER BY EMPLOYEE_ID");
				ps.setInt(1,emp_id);
				
				//ps.setInt(4,pay_group_id);
				//ps.setInt(5, pay_subgroup_id);
			ResultSet	res=ps.executeQuery();
				if(res.next()){
					xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
					xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
				
					xml=xml+"<flag>success</flag>";
				}
				else{
					xml=xml+"<flag>failure</flag>";
				}
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
			xml+="</response>"; 
		
		}
		
		
		
		else if(command.equalsIgnoreCase("Add"))
		{
			xml="";
			int employee=Integer.parseInt(request.getParameter("emp_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			String pay_group=request.getParameter("pay_group");
			String pay_subgroup=request.getParameter("pay_subgroup");
			String emp_date=request.getParameter("emp_date");
			String remark=request.getParameter("remark");
			String process="CR";
			//System.out.println(""+employee+""+unit_id+""+office_id+""+pay_group+""+pay_subgroup+""+emp_date);
			try
			{
			
			xml+="<response><command>Add</command>";
			String sql="INSERT " 
						+"INTO HRM_PAY_EMP_SUSPENSION_LINK " 
						+"  ( " 
						+"    EMPLOYEE_ID, " 
						+"    ACCOUNTING_FOR_OFFICE_ID, " 
						+"    ACCOUNTING_UNIT_ID, " 
						+"    PAY_BILL_GROUP_ID, " 
						+"    PAY_BILL_SUB_GROUP_ID, " 
						+"    DATE_EFFECTIVE_FROM, " 
						+"    UPDATED_BY_USER_ID, " 
						+"    PROCESS_FLOW_ID, " 
						+"    UPDATED_DATE, " 
						+"    REMARK " 
						+"  ) " 
						+"  VALUES " 
						+"  ( " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"   to_date(?,'dd/mm/yyyy'), " 
						+"    ?, " 
						+"    ?, " 
						+"    clock_timestamp(), " 
						+"    ? " 
						+"  )";
			ps=con.prepareStatement(sql);
			ps.setInt(1, employee);
			ps.setInt(2, office_id);
			ps.setInt(3, unit_id);
			ps.setString(4, pay_group);
			ps.setString(5,pay_subgroup);
			ps.setString(6,emp_date);
			ps.setString(7,updatedby);
			ps.setString(8,process);
			
			ps.setString(9,remark);
			ps.executeUpdate();
		 
			xml+="<flag>success</flag>";
			
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
		}
	
		else if(command.equalsIgnoreCase("Validate"))
		{
			xml="";
			int employee=Integer.parseInt(request.getParameter("emp_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			String pay_group=request.getParameter("pay_group");
			String pay_subgroup=request.getParameter("pay_subgroup");
			String emp_date=request.getParameter("emp_date");
			String remark=request.getParameter("remark");
			String process="FR";
			try
			{
				
				xml+="<response><command>Validate</command>";
				String sql="UPDATE HRM_PAY_EMP_SUSPENSION_LINK " 
				+"SET ACCOUNTING_FOR_OFFICE_ID = ?, " 
				+"  ACCOUNTING_UNIT_ID         = ?, " 
				+"  PAY_BILL_GROUP_ID          = ?, " 
				+"  PAY_BILL_SUB_GROUP_ID      = ?, " 
				+"  DATE_EFFECTIVE_FROM        = to_date(?,'dd/mm/yyyy'), " 
				+"  UPDATED_BY_USER_ID         = ?, " 
				+"  PROCESS_FLOW_ID            = ?, " 
				+"  UPDATED_DATE               = clock_timestamp(), " 
				+"  REMARK                   = ? " 
				+"WHERE EMPLOYEE_ID = ?";
				
				
				ps=con.prepareStatement(sql);
				
				ps.setInt(1, office_id);
				ps.setInt(2, unit_id);
				ps.setString(3, pay_group);
				ps.setString(4,pay_subgroup);
				ps.setString(5,emp_date);
				ps.setString(6,updatedby);
				ps.setString(7,process);
				
				ps.setString(8,remark);
				ps.setInt(9, employee);
				ps.executeUpdate();
			 
				xml+="<flag>success</flag>";
				
				xml+="</response>";
				
				
				
				
				
				
				
				
				
				
				
				
				
				
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
			
		}
		else if (command.equalsIgnoreCase("Delete")) {}

		out.println(xml);
		out.close();

	}

	
}