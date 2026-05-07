package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Array;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//import org.apache.naming.java.javaURLContextFactory;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

import java.util.*;

public class hrm_leave_unavail extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	ResultSet results4 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt;
	private char[] rs31;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;

		String xml = "";
		int found = 0;
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		int count = 0;
		String offid = "";
		int txtOffice_Id = 0;
		int jo = 0;
		int auto_no = 0;
		int ujt = 0;
		int ajt = 0;
		int ejt = 0;
		String ton = "", eid1 = "", tod = "", ron = "", rod = "", jd = "", app_name = "", app_desg = "";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println(strCommand);

		
		if (strCommand.equalsIgnoreCase("check")) {

			try {
				String txtOffice_Id_1 = request.getParameter("txtOffice_Id") != null ? request
						.getParameter("txtOffice_Id").trim() : "";

				sql ="select OFFICE_NAME from COM_MST_OFFICES where  OFFICE_ID='"+txtOffice_Id_1 + "'";
				// System.out.println(sql);
				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				if (rs.next()) {
					xml = "<response> <status>success</status> <command>existing</command> </response>";
				} else {
					xml = "<response><status>success</status><command>Notexisting</command></response>";
				}
			} catch (Exception e) {
				xml = "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
		}
		

		if (strCommand.equalsIgnoreCase("check1")) {

			try {
				String txtOffice_Id_2 = request.getParameter("txtOffice_Id1") != null ? request
						.getParameter("txtOffice_Id1").trim() : "";

				sql ="select OFFICE_NAME from COM_MST_OFFICES where  OFFICE_ID='"+txtOffice_Id_2 + "'";
				// System.out.println(sql);
				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				if (rs.next()) {
					xml = "<response> <status>success</status> <command>existing</command> </response>";
				} else {
					xml = "<response><status>success</status><command>Notexisting_1</command></response>";
				}
			} catch (Exception e) {
				xml = "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
		}

		if (strCommand.equalsIgnoreCase("Chk")) {
			System.out.println("inside chk");
			try {
				eid1 = request.getParameter("eid1");
				System.out.println("inside eid"+eid1);
				String sql1 = "select * from HRM_LEAVE_UNAVAIL_JT_EL_TRN  where EMPLOYEE_ID='"+eid1 + "'";
				// System.out.println(sql);
				ResultSet rs1 = null;
				Statement st1 = connection.createStatement();
				rs1 = st1.executeQuery(sql1);
				if (rs1.next()) {
					xml = "<response><status>success</status><command>existing</command></response>";
				} else {
					xml = "<response><status>success</status><command>Notexistingid</command></response>";
				}
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
			System.out.println(xml);
		
		}
		
		
		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				ton = request.getParameter("ton");

				tod = request.getParameter("tod");
				ron = request.getParameter("ron");
				rod = request.getParameter("rod");

				int txtOffice_Id1 = Integer.parseInt(request.getParameter("txtOffice_Id1"));
				jd = request.getParameter("jd");
				ejt = Integer.parseInt(request.getParameter("ejt"));

				ajt = Integer.parseInt(request.getParameter("ajt"));
				ujt = Integer.parseInt(request.getParameter("ujt"));
				app_name = request.getParameter("app_name");

				app_desg = request.getParameter("app_desg");
				txtOffice_Id = Integer.parseInt(request
						.getParameter("txtOffice_Id"));
				
				
				
				
				
				
				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = tod;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(tod.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				 System.out.println(f1);

				// System.out.println(appldate);

				// ********************************************************

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = rod;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d2;
				d2 = dateFormat2.parse(rod.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);
				 System.out.println(f2);

				// ********************************************************

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = jd;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d3;
				d3 = dateFormat3.parse(jd.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat2.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);

				 System.out.println(f3);
				

				System.out.println("inside Add");

				PreparedStatement ps1 = connection
						.prepareStatement("select MAX(EL_CONVERSION_SLNO)  from HRM_LEAVE_UNAVAIL_JT_EL_TRN");
				results3 = ps1.executeQuery();

				while (results3.next()) {

					auto_no = (results3.getInt(1)) + 1;

				}

				
				System.out.println(auto_no);

				
				
				sql = "INSERT  INTO HRM_LEAVE_UNAVAIL_JT_EL_TRN  (EL_CONVERSION_SLNO,EMPLOYEE_ID,OFFICE_ID,TRANSFER_ORDER_NO,TRANSFER_ORDER_DATE,RELIEVAL_ORDER_NO,RELIEVAL_ORDER_DATE,TRANSFER_FROM_OFFICE,JOINING_OFFICE,JOINING_DATE,ELIGIBLE_JOIN_TIME_DAYS,UNAVAILED_JOIN_TIME_DAYS,APPR_AUTHORITY_NAME,APPR_AUTHORITY_DESIG,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
				PreparedStatement pss = connection.prepareStatement(sql);
				pss.setInt(1,auto_no);
				pss.setString(2,eid1);
				pss.setString(3,offid);
				pss.setString(4,ton);
				pss.setDate(5,f1);
				pss.setString(6,ron);
				pss.setDate(7,f2);
				pss.setInt(8,txtOffice_Id);
				pss.setInt(9,txtOffice_Id1);
				pss.setDate(10,f3);
				pss.setInt(11,ejt);
				pss.setInt(12,ujt);
				pss.setString(13,app_name);
				pss.setString(14,app_desg);
				pss.setString(15,updatedby);
				pss.setTimestamp(16,ts);
				pss.setString(17,"CR");
				pss.executeQuery();

				xml = "<response> <status>success</status> <command>Add</command> </response>";

			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}

		}

		System.out.println(xml);
		pw.write(xml);

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;

	}
}