package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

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
/**
 * Servlet implementation class Surrender_Process_Add
 */
public class Surrender_Process_Add extends HttpServlet {
	private static final long serialVersionUID = 1L;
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
    public Surrender_Process_Add() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if(command.equalsIgnoreCase("getDetails"))
		{
			try
			{
				xml = "<response><command>getDetails</command>";
				System.out.println("in getdetails");
				int off_id =Integer.parseInt(request.getParameter("office_id"));
				int acct_id =Integer.parseInt(request.getParameter("acct_id"));
				String syear=request.getParameter("syear");
				String smonth=request.getParameter("smonth");
				
				
				System.out.println("in getdetails"+off_id);
				System.out.println("in getdetails"+syear);
				System.out.println("in getdetails"+smonth);
				
				String sss="SELECT employee, " +
				"  empname, " +
				"  flag, " +
				"  PAY_PROCESS_ID " +
				"FROM " +
				"  (SELECT employee_id AS employee " +
				"  FROM hrm_pay_el_sur_san_mst " +
				"  WHERE sanc_office_id = ? " +
				"  AND sls_year         = ?" +
				"  )sur " +
				"JOIN " +
				"  (SELECT employee_id, " +
				"    employee_name " +
				"    ||'.' " +
				"    ||employee_initial AS empname " +
				"  FROM hrm_mst_employees " +
				"  ) emp " +
				"ON emp.employee_id=sur.employee " +
				"LEFT OUTER JOIN " +
				"  (SELECT employee_id, " +
				"    PAY_PROCESS_ID, " +
				"    'y' AS flag " +
				"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
				"  WHERE pay_process_year= ? " +
				"  AND pay_process_month = ? " +
				"  )sub1 " +
				"ON sub1.employee_id=sur.employee"; 
				
				System.out.println("in sql query 1111");
				ps=con.prepareStatement(sss);
				System.out.println("in sql query-------------------------->");
				ps.setInt(1,off_id);
				System.out.println("in sql query");
				ps.setString(2,syear);
				ps.setString(3,syear);
				ps.setString(4,smonth);
				 rs=ps.executeQuery();
				System.out.println("in sql query");
					
				
				while(rss.next()){
					System.out.println("value is there");
					xml=xml+"<count><employee>"+rs.getInt("employee")+"</employee>";			
					xml=xml+"<empname>"+rs.getString("empname")+"</empname></count>";
					
					xml=xml+"<flag>success</flag></response>";
			}
			}
			catch(Exception es)
			{
				System.out.println("SQL--------->"+es);
			}
		}
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
