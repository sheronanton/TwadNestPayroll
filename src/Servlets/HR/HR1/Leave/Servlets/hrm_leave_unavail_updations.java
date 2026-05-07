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

public class hrm_leave_unavail_updations extends HttpServlet {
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
		int txtOffice_Id1 = 0;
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
		if(strCommand.equalsIgnoreCase("loadleavereqid")){
   			String employeeId = request.getParameter("eid1");
   			xml = "";
   			int change = 0;
   			try {
   				System.out.println("employeeId "+employeeId);
   				//sql="select leave_type_id from HRM_LEAVE_APPLN_TRN where employee_id=?";
   				sql="select leave_appln_year, leave_appln_slno from HRM_LEAVE_APPLN_MST where employee_id=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, employeeId);
			ResultSet	rs= preparedStatement.executeQuery();
				xml += "<response>";
				while(rs.next()){
					xml += "<LEAVE_REQUEST_ID>"+rs.getString("leave_appln_year")+"/"+rs.getString("leave_appln_slno")+"</LEAVE_REQUEST_ID>";
					change++;
				}				
				if(change>0){
					xml +="<flag>Success</flag>";
				}else{
					xml +="<flag>failure</flag>";
				}
				xml += "</response>";
				pw.write(xml);
	   			pw.flush();
	   			pw.close();	
			} catch (SQLException e) {
				// TODO Auto-generated catch block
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
		
		
		
		if (strCommand.equalsIgnoreCase("Update")) {
			try {
				eid1 = request.getParameter("eid1");
				int slno = Integer.parseInt(request.getParameter("slno"));
				offid = request.getParameter("offid1");
				ton = request.getParameter("ton");

				tod = request.getParameter("tod");
				ron = request.getParameter("ron");
				rod = request.getParameter("rod");

				txtOffice_Id1 = Integer.parseInt(request.getParameter("txtOffice_Id1"));
				jd = request.getParameter("jd");
				ejt = Integer.parseInt(request.getParameter("ejt"));

				//ajt = Integer.parseInt(request.getParameter("ajt"));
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

				System.out.println("inside Update");

				
				

				sql = "update HRM_LEAVE_UNAVAIL_JT_EL_TRN set EL_CONVERSION_SLNO=?, EMPLOYEE_ID=?,OFFICE_ID=?,TRANSFER_ORDER_NO=?,TRANSFER_ORDER_DATE=?,RELIEVAL_ORDER_NO=?,RELIEVAL_ORDER_DATE=?,TRANSFER_FROM_OFFICE=?,JOINING_OFFICE=?,JOINING_DATE=?,ELIGIBLE_JOIN_TIME_DAYS=?,UNAVAILED_JOIN_TIME_DAYS=?,APPR_AUTHORITY_NAME=?,APPR_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=? where EL_CONVERSION_SLNO='"+slno+"'";
				PreparedStatement pss = connection.prepareStatement(sql);
				pss.setInt(1, slno);
				pss.setString(2, eid1);
				pss.setString(3, offid);
				pss.setString(4, ton);
				pss.setDate(5, f1);
				pss.setString(6, ron);
				pss.setDate(7, f2);
				pss.setInt(8, txtOffice_Id);
				pss.setInt(9, txtOffice_Id1);
				pss.setDate(10,f3);
				pss.setInt(11, ejt);
				pss.setInt(12, ujt);
				pss.setString(13, app_name);
				pss.setString(14, app_desg);
				pss.setString(15, updatedby);
				pss.setTimestamp(16, ts);
				pss.setString(17, "MD");
				pss.executeUpdate();

				xml = "<response> <status>success</status> <command>Update</command> </response>";

			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}

		}

		
		

		if (strCommand.equalsIgnoreCase("Delete")) {
			try {
				//eid1 = request.getParameter("eid1");
				int slno = Integer.parseInt(request.getParameter("slno"));
				
				System.out.println("inside Update");

				sql = "delete from HRM_LEAVE_UNAVAIL_JT_EL_TRN  where EL_CONVERSION_SLNO='"
					+ slno+"'";					

			Statement stt = connection.createStatement();
			stt.execute(sql);	
				

				

				xml = "<response> <status>success</status> <command>Delete</command> </response>";

			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}

		}

		
		
		
	
		
		
		if (strCommand.equalsIgnoreCase("Validate")) {
			try {
				eid1 = request.getParameter("eid1");
				int slno = Integer.parseInt(request.getParameter("slno"));
				offid = request.getParameter("offid1");
				ton = request.getParameter("ton");

				tod = request.getParameter("tod");
				ron = request.getParameter("ron");
				rod = request.getParameter("rod");

				txtOffice_Id1 = Integer.parseInt(request.getParameter("txtOffice_Id1"));
				jd = request.getParameter("jd");
				ejt = Integer.parseInt(request.getParameter("ejt"));

				//ajt = Integer.parseInt(request.getParameter("ajt"));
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

				System.out.println("inside Validate");

				
				System.out.println(auto_no);

				sql = "update HRM_LEAVE_UNAVAIL_JT_EL_TRN set EL_CONVERSION_SLNO=?, EMPLOYEE_ID=?,OFFICE_ID=?,TRANSFER_ORDER_NO=?,TRANSFER_ORDER_DATE=?,RELIEVAL_ORDER_NO=?,RELIEVAL_ORDER_DATE=?,TRANSFER_FROM_OFFICE=?,JOINING_OFFICE=?,JOINING_DATE=?,ELIGIBLE_JOIN_TIME_DAYS=?,UNAVAILED_JOIN_TIME_DAYS=?,APPR_AUTHORITY_NAME=?,APPR_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=? where EL_CONVERSION_SLNO='"+slno+"'";
				PreparedStatement pss = connection.prepareStatement(sql);
				pss.setInt(1, slno);
				pss.setString(2, eid1);
				pss.setString(3, offid);
				pss.setString(4, ton);
				pss.setDate(5, f1);
				pss.setString(6, ron);
				pss.setDate(7, f2);
				pss.setInt(8, txtOffice_Id);
				pss.setInt(9, txtOffice_Id1);
				pss.setDate(10, f3);
				pss.setInt(11, ejt);
				pss.setInt(12, ujt);
				pss.setString(13, app_name);
				pss.setString(14, app_desg);
				pss.setString(15, updatedby);
				pss.setTimestamp(16, ts);
				pss.setString(17, "FR");
				pss.executeUpdate();

				xml = "<response> <status>success</status> <command>Validate</command> </response>";

			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("LoadLoanID")) {
			
			xml = "<response>";

			try {

				count = 0;

				UserProfile empProfile = (UserProfile) session
						.getAttribute("UserProfile");

				System.out.println("user id::" + empProfile.getEmployeeId());
				int empid = empProfile.getEmployeeId();
				
				System.out.println(empid);
				
				int oid = 0;
				try {
					ps = connection
							.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
					ps.setInt(1, empid);
					results3 = ps.executeQuery();
					if (results3.next()) {
						oid = results3.getInt("OFFICE_ID");
					}

				} catch (Exception e) {
					System.out.println("catch" + e);
					// e.printStackTrace();
					 
					 
				}

				
				
				
			String sql3 = "SELECT aa.EL_CONVERSION_SLNO, " +
			"  aa.RELIEVAL_ORDER_NO, " +
			"  aa.TRANSFER_ORDER_NO, " +
			"  (bb.employee_name " +
			"  ||'.' " +
			"  ||bb.employee_initial) AS Employee_Name, " +
			"  cc.designation as Designation, " +
			"  bb.employee_id AS Employee_Id " +
			"FROM " +
			"  (SELECT EL_CONVERSION_SLNO, " +
			"    RELIEVAL_ORDER_NO, " +
			"    TRANSFER_ORDER_NO, " +
			"    EMPLOYEE_ID " +
			"  FROM HRM_LEAVE_UNAVAIL_JT_EL_TRN " +
			"  WHERE PROCESS_FLOW_ID<>'FR' " +
			"  )aa " +
			"LEFT OUTER JOIN " +
			"  (SELECT a.employee_id, " +
			"    a.employee_name, " +
			"    a.employee_initial, " +
			"    b.designation_id AS desg " +
			"  FROM hrm_mst_employees a, " +
			"    hrm_emp_current_posting b " +
			"  WHERE a.employee_id=b.employee_id " +
			"  )bb " +
			"ON aa.employee_id=bb.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT * FROM hrm_mst_designations " +
			"  )cc " +
			"ON bb.desg=cc.DESIGNATION_ID"  ;
				
				
				//String sql3="select * from  HRM_LEAVE_UNAVAIL_JT_EL_TRN";
				
				System.out.println(sql3);
				
			//	Statement stt2 = connection.createStatement();
				//stt2.executeQuery(sql3);
			PreparedStatement st3 = connection.prepareStatement(sql3);
			//st3.setInt(1, oid);
				ResultSet results5 = st3.executeQuery();

				while (results5.next()) {
					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
					xml = xml + "<employee>";
					xml = xml + "<empid>" + results5.getString("Employee_Id")
							+ "</empid>";
					xml = xml + "<empname>"
							+ results5.getString("Employee_Name")
							+ "</empname>";
					// xml=xml+"<initial>"
					// +results3.getString("EMPLOYEE_INITIAL")+"</initial>";
					xml = xml + "<designation>"
							+ results5.getString("Designation")
							+ "</designation>";
					// xml=xml+"<dob>" +results3.getString("dob")+"</dob>";
					/*
					 * if( rs.getDate("DATE_OF_BIRTH")!=null) { String[]
					 * sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
					 * String od=sd[2]+"/"+sd[1]+"/"+sd[0]; xml=xml+"<dob>"
					 * +od+"</dob>"; } else { xml=xml+"<dob>"
					 * +rs.getDate("DATE_OF_BIRTH")+"</dob>"; }
					 */
					// xml=xml+"<gpf>" +results3.getString("GPF_NO")+"</gpf>";
					xml = xml + "<slno>"
							+ results5.getString("EL_CONVERSION_SLNO")
							+ "</slno>";
					 xml = xml + "<ron>"
					 + results5.getString("RELIEVAL_ORDER_NO")
					 + "</ron>";
					 xml = xml + "<ton>"
					 + results5.getString("TRANSFER_ORDER_NO")
					 + "</ton>";
					xml = xml + "</employee>";
					// System.out.println("ok");
					count++;
				}
				// System.out.println("count::"+count);
				if (count == 0)
					xml = "<response><flag>failure</flag>";
				else
					xml = xml + "<flag>success</flag>";
				System.out.println(xml);
				results3.close();
				ps.close();
				
			
			}

			catch (Exception e) {
				System.out.println(xml);
				System.out.println("catch........" + e);
				e.printStackTrace();

				xml = "<response><flag>failure</flag>";
			}

			xml = xml + "</response>";

		}
		
		
		
		if (strCommand.equalsIgnoreCase("Get_off_id")) {
			try {

			System.out.println("in Get_off_id ");
			//	int slno = Integer.parseInt(request.getParameter("slno"));
				// String eid2 = request.getParameter("leave_type");
				
				String off_id=request.getParameter("off_id");
			
				
				
				xml += "<response>";
				String sql1="select * from COM_MST_OFFICES where OFFICE_ID='"+off_id+"'";
				System.out.println(sql1);
				Statement stt3 = connection.createStatement();
				stt3.executeQuery(sql1);
				ResultSet emprs1 = stt3.executeQuery(sql1);
				
					if (emprs1.next()) {
						xml += "<off_name>" + emprs1.getString("OFFICE_NAME")
						+ "</off_name> ";
						xml += "<status>success</status>";
					}
				
				
				
				
				
				
				xml+="</response> ";

				
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}

		if (strCommand.equalsIgnoreCase("Get")) {
			try {

				// String eid = request.getParameter("laid");
				// eid1 = request.getParameter("eid1");
				int slno = Integer.parseInt(request.getParameter("slno"));
				// String eid2 = request.getParameter("leave_type");
				
				String off_id=request.getParameter("off_id");
				String off_id1=request.getParameter("off_id1");
				
				 System.out.println(off_id);
				 System.out.println(off_id1);
				 System.out.println(slno);
				xml += "<response>";

				sql = "SELECT a.EL_CONVERSION_SLNO, " +
				"  a.TRANSFER_ORDER_DATE, " +
				"  a.RELIEVAL_ORDER_DATE, " +
				"  a.JOINING_DATE, " +
				"  a.ELIGIBLE_JOIN_TIME_DAYS, " +
				"  a.UNAVAILED_JOIN_TIME_DAYS, " +
				"  a.APPR_AUTHORITY_NAME, " +
				"  a.APPR_AUTHORITY_DESIG, " +
				"  a.RELIEVAL_ORDER_NO, " +
				"  a.TRANSFER_ORDER_NO,a.OFFICE_ID,a.TRANSFER_FROM_OFFICE,a.JOINING_OFFICE,a.PROCESS_FLOW_ID, " +
				"  (bb.employee_name " +
				"  ||'.' " +
				"  ||bb.employee_initial) AS Employee_Name, " +
				"  cc.designation         AS Designation, " +
				"  bb.employee_id         AS Employee_Id " +
				"FROM " +
				"  (SELECT * " +
				"  FROM HRM_LEAVE_UNAVAIL_JT_EL_TRN " +
				"  WHERE PROCESS_FLOW_ID<>'FR' " +
				"  AND EL_CONVERSION_SLNO='"+slno+"' " +
				"  )a " +
				"LEFT OUTER JOIN " +
				"  (SELECT a1.employee_id, " +
				"    a1.employee_name, " +
				"    a1.employee_initial, " +
				"    b.designation_id AS desg " +
				"  FROM hrm_mst_employees a1, " +
				"    hrm_emp_current_posting b " +
				"  WHERE a1.employee_id=b.employee_id " +
				"  )bb " +
				"ON a.employee_id=bb.employee_id " +
				"LEFT OUTER JOIN " +
				"  (SELECT * FROM hrm_mst_designations " +
				"  )cc " +
				"ON bb.desg=cc.DESIGNATION_ID";

				
				Statement stt2 = connection.createStatement();
				stt2.executeQuery(sql);
				ResultSet emprs = stt2.executeQuery(sql);
				if (emprs.next()) {

					
					
					
					java.sql.Date DateOfFormation4 = emprs.getDate("TRANSFER_ORDER_DATE");
					java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date14 = sdf4.format(DateOfFormation4);
										

					java.sql.Date DateOfFormation5 = emprs.getDate("RELIEVAL_ORDER_DATE");
					java.text.SimpleDateFormat sdf5 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date15 = sdf5.format(DateOfFormation5);
				
					java.sql.Date DateOfFormation3 = emprs
							.getDate("JOINING_DATE");
					java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date13 = sdf3.format(DateOfFormation3);

					slno = emprs.getInt("EL_CONVERSION_SLNO");

					xml += "<slno>" + slno + "</slno> ";
					xml += "<eid1>" + emprs.getInt("EMPLOYEE_ID")
							+ "</eid1> ";
					xml += "<offid1>" + emprs.getString("OFFICE_ID") + "</offid1> ";

					xml += "<ton>" + emprs.getString("TRANSFER_ORDER_NO")
							+ "</ton> ";
					xml += "<tod>"
							+date14
							+ "</tod> ";

					xml += "<ron>" + emprs.getString("RELIEVAL_ORDER_NO")
							+ "</ron> ";

					xml += "<rod>" +date15
							+ "</rod> ";

					xml += "<txtOffice_Id>"
							+ emprs.getString("TRANSFER_FROM_OFFICE")
							+ "</txtOffice_Id> ";
					xml += "<txtOffice_Id1>" + emprs.getInt("JOINING_OFFICE")
							+ "</txtOffice_Id1> ";

					xml += "<jd>" + date13
							+ "</jd> ";
					xml += "<ejt>" + emprs.getString("ELIGIBLE_JOIN_TIME_DAYS")
							+ "</ejt> ";
					xml += "<ujt>" + emprs.getString("UNAVAILED_JOIN_TIME_DAYS")
							+ "</ujt> ";

					xml += "<app_name>" + emprs.getString("APPR_AUTHORITY_NAME")
							+ "</app_name> ";
					xml += "<app_desg>" + emprs.getString("APPR_AUTHORITY_DESIG")
							+ "</app_desg> ";
					
					xml += "<Employee_Name>"
							+ emprs.getString("Employee_Name")
							+ "</Employee_Name> ";
					xml += "<Designation>"
						+ emprs.getString("Designation")
						+ "</Designation> ";
					xml += "<PROCESS_FLOW_ID>"
						+ emprs.getString("PROCESS_FLOW_ID")
						+ "</PROCESS_FLOW_ID> ";
					xml += "<status>success</status> ";
					 
				}
				
				String off=emprs.getString("TRANSFER_FROM_OFFICE");
				System.out.println(off);
				
				String sql1="select * from COM_MST_OFFICES where OFFICE_ID='"+off+"'";
				Statement stt3 = connection.createStatement();
				stt3.executeQuery(sql1);
				ResultSet emprs1 = stt3.executeQuery(sql1);
				
					if (emprs1.next()) {
						xml += "<off_name>" + emprs1.getString("OFFICE_NAME")
						+ "</off_name> ";
						xml += "<status>success</status>";
					}
				
				
				
				
				
				String off1=emprs.getString("JOINING_OFFICE");
				System.out.println(off1);
				
				String sql2="select * from COM_MST_OFFICES where OFFICE_ID='"+off1+"'";
				Statement stt4 = connection.createStatement();
				stt4.executeQuery(sql2);
				ResultSet emprs2 = stt4.executeQuery(sql2);
				
					if (emprs2.next()) {
						xml += "<off_name1>" + emprs2.getString("OFFICE_NAME")
						+ "</off_name1> ";
						xml += "<status>success</status>";
					}
				xml+="</response> ";

				
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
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