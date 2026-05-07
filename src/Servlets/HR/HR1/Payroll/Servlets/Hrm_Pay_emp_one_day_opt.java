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
import java.text.DateFormat;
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

public class Hrm_Pay_emp_one_day_opt extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	

	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0; 
	
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		
		
		command = request.getParameter("command");
		System.out.println("command--->"+command);
		HttpSession session = request.getSession(false);
	
		String updatedby = (String) session.getAttribute("UserId");

	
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
		 if(command.equalsIgnoreCase("getemployee")){
			 try
			 {
					xml="<response><command>getemployee</command>";
			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT A.EMPLOYEE_ID AS EMPID,ONE_DAY_OPT, " +
					"  EMPLOYEE_NAME      AS empname , " +
					"  DESIGNATION,office_name " +
					"FROM " +
					"  (SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUBGROUP_ID,ACCOUNTING_FOR_OFFICE_ID " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  WHERE EMPLOYEE_ID           ="+emp_id+" " +
					"  AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
					"  UNION " +
					"  SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUB_GROUP_ID,0 as ACCOUNTING_FOR_OFFICE_ID " +
					"  FROM HRM_PAY_DETACHED_EMP_MST " +
					"  WHERE DETACHMENT_ID= " +
					"    (SELECT MAX(DETACHMENT_ID) " +
					"    FROM HRM_PAY_DETACHED_EMP_MST " +
					"    WHERE EMPLOYEE_ID="+emp_id+" " +
					"    ) " +
					"  AND OFFICE_ID="+office+" " +
					"  )A " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    EMPLOYEE_NAME " +
					"    || ' . ' " +
					"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )B " +
					" ON B.EMPLOYEE_ID=A.EMPLOYEE_ID" +
					 "  left outer join " +
					 "(SELECT office_id,office_name FROM com_mst_offices " +
					 " )C ON A.ACCOUNTING_FOR_OFFICE_ID=c.office_id "+
					 "left outer join " +
					 "(SELECT EMPLOYEE_ID,ONE_DAY_OPT FROM HRM_MST_EMP_ONE_DAY_OPT " +
					 ")opt ON a.EMPLOYEE_ID=opt.EMPLOYEE_ID";
			
			
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				int cnt=0;
				if(rs.next()){
			
			
			

					
					xml=xml+"<employee_id>"+rs.getInt("EMPID")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
					xml=xml+"<ONE_DAY_OPT>"+rs.getString("ONE_DAY_OPT")+"</ONE_DAY_OPT>";
					
					cnt++;
				
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
					
					xml=xml+"</response>";
					
					System.out.println(xml);
				
			}
			catch(Exception e){
			System.out.println("Error--->"+e);
			}
				
			
		}
		if(command.equalsIgnoreCase("Add_values"))
		{
			
			String one_day_opt="";
			 xml="<response><command>Add_values</command>";
			 int empid = 0;
			 empid=Integer.parseInt(request.getParameter("employee"));
			 one_day_opt =request.getParameter("one_day_opt");
			 System.out.println("empid-->"+empid);
			 System.out.println("one_day_opt-->"+one_day_opt);
			 String sql=null;
			 try
			 {
				 sql="INSERT " +
						 "INTO HRM_MST_EMP_ONE_DAY_OPT " +
						 "  ( " +
						 "    EMPLOYEE_ID, " +
						 "    ONE_DAY_OPT, " +
						 "    UPDATED_BY_USER_ID, " +
						 "    UPDATED_DATE, " +
						 "    PROCESS_FLOW_ID " +
						 "  ) " +
						 "  VALUES " +
						 "  ( " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ? " +
						 "  )";
				 ps=con.prepareStatement(sql);
				 ps.setInt(1, empid);
				 ps.setString(2, one_day_opt);
				 ps.setString(3,updatedby);
				 ps.setTimestamp(4, ts);
				 ps.setString(5,"CR");
				 ps.executeUpdate();

				 xml=xml+"<flag>success</flag>";
			 }
			
			 catch(Exception e)
			 {
					System.out.println("Error--->"+e);
					 xml=xml+"<flag>failure</flag>";
			}
			
			 xml=xml+"</response>";
		}
		if(command.equalsIgnoreCase("update_values"))
		{
			String one_day_opt="";
			 xml="<response><command>update_values</command>";
			 int empid = 0;
			 empid=Integer.parseInt(request.getParameter("employee"));
			 one_day_opt =request.getParameter("one_day_opt");
			 System.out.println("empid-->"+empid);
			 System.out.println("one_day_opt-->"+one_day_opt);
			 String sql=null;
			 try
			 {
			 
			 sql="DELETE FROM HRM_MST_EMP_ONE_DAY_OPT WHERE EMPLOYEE_ID = ?";
	            ps=con.prepareStatement(sql);
	            ps.setInt(1, empid);
                ps.executeUpdate();
			 
                sql="INSERT " +
						 "INTO HRM_MST_EMP_ONE_DAY_OPT " +
						 "  ( " +
						 "    EMPLOYEE_ID, " +
						 "    ONE_DAY_OPT, " +
						 "    UPDATED_BY_USER_ID, " +
						 "    UPDATED_DATE, " +
						 "    PROCESS_FLOW_ID " +
						 "  ) " +
						 "  VALUES " +
						 "  ( " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ? " +
						 "  )";
				 ps=con.prepareStatement(sql);
				 ps.setInt(1, empid);
				 ps.setString(2, one_day_opt);
				 ps.setString(3,updatedby);
				 ps.setTimestamp(4, ts);
				 ps.setString(5,"CR");
				 ps.executeUpdate();

				 xml=xml+"<flag>success</flag>";
				

			 }
			 catch(Exception e)
			 {
					System.out.println("Error--->"+e);
					 xml=xml+"<flag>failure</flag>";
			}
			
			 xml=xml+"</response>";
		}
		if(command.equalsIgnoreCase("delvalues"))
		{
			
			 xml="<response><command>delvalues</command>";
			 int empid = 0;
			 empid=Integer.parseInt(request.getParameter("employee"));
			
			 String sql=null;
			 try
			 {
			 
			  sql="DELETE FROM HRM_MST_EMP_ONE_DAY_OPT WHERE EMPLOYEE_ID = ?";
	            ps=con.prepareStatement(sql);
	            ps.setInt(1, empid);
                ps.executeUpdate();
                xml=xml+"<flag>success</flag>";
			 }
			 catch(Exception e)
			 {
					System.out.println("Error--->"+e);
					 xml=xml+"<flag>failure</flag>";
			}
			 xml=xml+"</response>";
		}
			
			
System.out.println(xml);
		out.println(xml);
		out.close();

	}

	
}