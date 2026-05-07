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


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;

public class hrm_lnadv_emp_loan_Sanction extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	ResultSet results333 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt,empstmt1;
	private String ladyr;
	private String preoffname;
	private String presuf;
	private String preoffdesg;
	private String prd_Sub;
	private String prd_ref1;
	private String prd_ref2;
	private String cpy2;
	private String evtdt;
	private String prd_ref;
	private String Doffdsg;
	private String hoa;
	private String Doffid;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			LoadDriver driver = new LoadDriver();
			connection=driver.getConnection();

			empstmt = connection
			.prepareStatement("select LOAN_APPL_YEAR,LOAN_APPL_ID from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID=? AND PROCESS_FLOW_ID='FR'");
			empstmt1 = connection
	.prepareStatement("select * from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_ID=? AND LOAN_APPL_YEAR=?");
			Pstatement = connection
					.prepareStatement("select pay_element_name from (select PAY_ELEMENT_ID,pay_element_name from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='RCP' or ELEMENT_SUB_TYPE='RCI' AND PAY_ELEMENT_TYPE_ID='D')e where  e.PAY_ELEMENT_ID=?");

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
		String ACCOUNTING_UNIT_ID = "";
		String xml = "";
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
		String loancode = "", eid1 = "", offid = "", laid = "", spn = "", sandate = "", samt = "", saname = "", sadesg = "", remark = "";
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

		if (strCommand.equalsIgnoreCase("Add")) {
			try {

				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				laid = request.getParameter("laid");
				spn = request.getParameter("spn");
				sandate = request.getParameter("sandate");
				samt = request.getParameter("samt");
				saname = request.getParameter("saname");
				sadesg = request.getParameter("sadesg");
				remark = request.getParameter("Remarks1");
				ladyr = request.getParameter("ladyr");
				
				preoffname=request.getParameter("preoffname");
				presuf=request.getParameter("presuf");
				preoffdesg=request.getParameter("preoffdesg");
				prd_Sub=request.getParameter("prd_Sub");
				prd_ref=request.getParameter("prd_ref");
				prd_ref1=request.getParameter("prd_ref1");
				prd_ref2=request.getParameter("prd_ref2");
				cpy2=request.getParameter("cpy2");
				evtdt=request.getParameter("evtdt");
				hoa=request.getParameter("hoa");
				Doffdsg=request.getParameter("Doffdsg");
				Doffid=request.getParameter("Doffid");
				
				try {
					sql = "select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
					PreparedStatement ppst = connection.prepareStatement(sql);
					ppst.setString(1, offid);
					results333 = ppst.executeQuery();
					if (results333.next()) {
						ACCOUNTING_UNIT_ID = results333
								.getString("ACCOUNTING_UNIT_ID");
					}
					ppst.close();
					results333.close();
				} catch (Exception e) {

				}

				sql = "insert into HRM_LNADV_EMP_LOAN_SANC_NEW(LOAN_APPL_ID,EMPLOYEE_ID,LOAN_CODE,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,SANCTIONED_LOAN_AMOUNT,UPDATED_BY_USER_ID,UPDATED_DATE,REMARKS,PROCESS_FLOW_ID,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,LOAN_APPL_YEAR,PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,PRE_OFFICER_DESIG,PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,COPY_TO,EVENT_DATE,HEAD_OF_ACCT,DRAW_OFFICER_DESIG,DRAW_OFFICE_ID)"
						+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setString(1, laid);
				st.setString(2, eid1);
				st.setString(3, loancode);
				st.setString(4, spn);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = sandate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(sandate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				st.setDate(5, f1);
				st.setString(6, offid);
				st.setString(7, ACCOUNTING_UNIT_ID);
				st.setString(8, samt);
				st.setString(9, updatedby);
				st.setTimestamp(10, ts);
				st.setString(11, remark);
				st.setString(12, "CR");
				st.setString(13, saname);
				st.setString(14, sadesg);
				st.setString(15, ladyr);
				st.setString(16, preoffname);
				st.setString(17, presuf);
				st.setString(18, preoffdesg);
				st.setString(19, prd_Sub);
				st.setString(20, prd_ref);
				st.setString(21, prd_ref1);
				st.setString(22, prd_ref2);
				st.setString(23, cpy2);
				
				java.sql.Date f7 = null;
				System.out.println("before converting date");
				String dateString7 = evtdt;
				System.out.println(dateString7);
				SimpleDateFormat dateFormat7 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d7 = null;
				d7 = dateFormat7.parse(evtdt.trim());
				dateFormat7.applyPattern("yyyy-MM-dd");
				dateString7 = dateFormat7.format(d7);
				f7 = java.sql.Date.valueOf(dateString7);
				System.out.println(f7);
				
				
				
				st.setDate(24, f7);
				st.setString(25, hoa);
				st.setString(26, Doffdsg);
				st.setString(27,Doffid);
			
				st.executeQuery();
				xml = "<response><status>success</status><command>Add</command></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		if(strCommand.equalsIgnoreCase("GetLoan"))
		{
			count=0;
			System.out.println("GetLoan");
			try{
			String eid = request.getParameter("eid");
			empstmt.setString(1, eid);
			ResultSet emprs = empstmt.executeQuery();
			xml="";
			xml += "<response>";
			while (emprs.next())
			{
				count++;
				
				xml += "<LOAN_APPL_ID>" + emprs.getString("LOAN_APPL_ID")
				+ "</LOAN_APPL_ID> ";
				xml += "<LOAN_APPL_YEAR>" + emprs.getString("LOAN_APPL_YEAR")
				+ "</LOAN_APPL_YEAR> ";
			}
			if(count>0)
			xml += "<status>success</status> ";
			else
				xml += "<status>fail</status> ";
			
			xml += "</response>";
			}
			catch(Exception e)
			{
				xml += "<status>fail</status> ";
				xml += "</response>";
				System.out.println(e);
			}
			
		}
		else
		if (strCommand.equalsIgnoreCase("Get")) {
			try{
			laid = request.getParameter("laid");
			ladyr = request.getParameter("ladyr");
		// ----------------------------------------
		xml += "<response>";

		empstmt1.setString(1, laid);
		empstmt1.setString(2, ladyr);
		ResultSet emprs = empstmt1.executeQuery();
		if (emprs.next())
		{
			java.sql.Date DateOfFormation4 = emprs
					.getDate("APPLIED_DATE");
			java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
			String date14 = sdf4.format(DateOfFormation4);

			xml += "<APPLIED_DATE>" + date14 + "</APPLIED_DATE> ";
			xml += "<OFFICE_ID>" + emprs.getString("OFFICE_ID")
					+ "</OFFICE_ID> ";
			xml += "<APPLIED_LOAN_AMOUNT>"
					+ emprs.getString("APPLIED_LOAN_AMOUNT")
					+ "</APPLIED_LOAN_AMOUNT> ";
			xml += "<REASON_CODE>" + emprs.getString("REASON_CODE")
					+ "</REASON_CODE> ";
			xml += "<REMARKS>" + emprs.getString("REMARKS")
					+ "</REMARKS> ";
			xml += "<LOAN_CODE>" + emprs.getString("LOAN_CODE")
					+ "</LOAN_CODE> ";
			xml += "<LOAN_APPL_YEAR>" + emprs.getString("LOAN_APPL_YEAR")
			+ "</LOAN_APPL_YEAR> ";
			xml += "<status>success</status> ";
			Statement st = connection.createStatement();
			String sqlstr = "select * from HRM_LNADV_EMP_LOAN_SANC_NEW where LOAN_APPL_ID='"
					+ laid + "' AND LOAN_APPL_YEAR='"+ladyr+"'";
		System.out.println(sqlstr);
			ResultSet result = st.executeQuery(sqlstr);

			if (result.next())

			{
				
				xml+="<tab2>success</tab2>";
				xml += "<spn>" + result.getString("SANC_PROC_NO")
						+ "</spn> ";
				java.sql.Date DateOfFormation1 = result
						.getDate("SANC_PROC_DATE");

				java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat(
						"dd/MM/yyyy");
				String date11 = sdf1.format(DateOfFormation1);

				xml += "<spd>" + date11 + "</spd> ";
				xml += "<slamt>"
						+ result.getString("SANCTIONED_LOAN_AMOUNT")
						+ "</slamt> ";
				xml += "<sauth>"
						+ result.getString("SIGN_AUTHORITY_NAME")
						+ "</sauth> ";
				xml += "<sauthdsg>"
						+ result.getString("SIGN_AUTHORITY_DESIG")
						+ "</sauthdsg> ";
				xml += "<PROCESS_FLOW_ID>"
						+ result.getString("PROCESS_FLOW_ID")
						+ "</PROCESS_FLOW_ID> ";
				
				xml += "<PRE_OFFICER_NAME>"
					+ result.getString("PRE_OFFICER_NAME")
					+ "</PRE_OFFICER_NAME> ";
				
				xml += "<PRE_OFFICER_SUFFIX>"
					+ result.getString("PRE_OFFICER_SUFFIX")
					+ "</PRE_OFFICER_SUFFIX> ";
				
				xml += "<PRE_OFFICER_DESIG>"
					+ result.getString("PRE_OFFICER_DESIG")
					+ "</PRE_OFFICER_DESIG> ";
				
				xml += "<PROCEED_SUBJECT>"
					+ result.getString("PROCEED_SUBJECT")
					+ "</PROCEED_SUBJECT> ";
				
				xml += "<PROCEED_REFERENCE>"
					+ result.getString("PROCEED_REFERENCE")
					+ "</PROCEED_REFERENCE> ";
				
				xml += "<REF_ADDL_PARA_1>"
					+ result.getString("REF_ADDL_PARA_1")
					+ "</REF_ADDL_PARA_1> ";
				
				xml += "<REF_ADDL_PARA_2>"
					+ result.getString("REF_ADDL_PARA_2")
					+ "</REF_ADDL_PARA_2> ";
				
				xml += "<COPY_TO>"
					+ result.getString("COPY_TO")
					+ "</COPY_TO> ";
				
				
				java.sql.Date DateOfFormation11 = result
				.getDate("EVENT_DATE");

		java.text.SimpleDateFormat sdf11 = new java.text.SimpleDateFormat(
				"dd/MM/yyyy");
		String date111 = sdf11.format(DateOfFormation11);

				
				
				xml += "<EVENT_DATE>"
					+date111
					+ "</EVENT_DATE> ";
				
				xml += "<HEAD_OF_ACCT>"
					+ result.getString("HEAD_OF_ACCT")
					+ "</HEAD_OF_ACCT> ";
				
				xml += "<DRAW_OFFICER_DESIG>"
					+ result.getString("DRAW_OFFICER_DESIG")
					+ "</DRAW_OFFICER_DESIG> ";
				
				xml += "<DRAW_OFFICE_ID>"
					+ result.getString("DRAW_OFFICE_ID")
					+ "</DRAW_OFFICE_ID> ";
				
				
				
			}
			else
			{
				xml+="<tab2>No</tab2>";
			}

				xml += "</response>";

				System.out.println(xml);
			} 
			}catch (Exception e) {
				e.printStackTrace();
			}

		}

		if (strCommand.equalsIgnoreCase("update")) {
			try {
				loancode = request.getParameter("loan_code");
				laid = request.getParameter("laid");
				spn = request.getParameter("spn");
				sandate = request.getParameter("sandate");
				samt = request.getParameter("samt");
				saname = request.getParameter("saname");
				sadesg = request.getParameter("sadesg");
				remark = request.getParameter("Remarks1");
				ladyr = request.getParameter("ladyr");
				
				preoffname=request.getParameter("preoffname");
				presuf=request.getParameter("presuf");
				preoffdesg=request.getParameter("preoffdesg");
				prd_Sub=request.getParameter("prd_Sub");
				prd_ref=request.getParameter("prd_ref");
				prd_ref1=request.getParameter("prd_ref1");
				prd_ref2=request.getParameter("prd_ref2");
				cpy2=request.getParameter("cpy2");
				evtdt=request.getParameter("evtdt");
				hoa=request.getParameter("hoa");
				Doffdsg=request.getParameter("Doffdsg");
				Doffid=request.getParameter("Doffid");
				
				
				
				String sql1 = "update HRM_LNADV_EMP_LOAN_SANC_NEW set "
						+ "LOAN_CODE=?,SANC_PROC_NO=?,SANC_PROC_DATE=?,SANCTIONED_LOAN_AMOUNT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,REMARKS=?,PROCESS_FLOW_ID='MD',SIGN_AUTHORITY_NAME=?,SIGN_AUTHORITY_DESIG=?,PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,PRE_OFFICER_DESIG=?,PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,COPY_TO=?,EVENT_DATE=?,HEAD_OF_ACCT=?,DRAW_OFFICER_DESIG=?,DRAW_OFFICE_ID=? where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+ladyr+"'";

				PreparedStatement st = connection.prepareStatement(sql1);
				System.out.println(sql1);

				// st.setString(1, ass_pay_id);

				st.setString(1, loancode);
				st.setString(2, spn);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = sandate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(sandate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				st.setDate(3, f1);
				st.setString(4, samt);
				st.setString(5, updatedby);
				st.setTimestamp(6, ts);
				st.setString(7, remark);

				st.setString(8, saname);
				st.setString(9, sadesg);
				st.setString(10, preoffname);
				st.setString(11, presuf);
				st.setString(12, preoffdesg);
				st.setString(13, prd_Sub);
				st.setString(14, prd_ref);
				st.setString(15, prd_ref1);
				st.setString(16, prd_ref2);
				st.setString(17, cpy2);
				
				java.sql.Date f7 = null;
				System.out.println("before converting date");
				String dateString7 = evtdt;
				System.out.println(dateString7);
				SimpleDateFormat dateFormat7 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d7 = null;
				d7 = dateFormat7.parse(evtdt.trim());
				dateFormat7.applyPattern("yyyy-MM-dd");
				dateString7 = dateFormat7.format(d7);
				f7 = java.sql.Date.valueOf(dateString7);
				System.out.println(f7);
				
				
				
				st.setDate(18, f7);
				st.setString(19, hoa);
				st.setString(20, Doffdsg);
				st.setString(21,Doffid);
				st.setString(22, laid);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Update</command></response>";
			} catch (Exception e) {
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("delete")) {
			try {
				laid = request.getParameter("laid");
				ladyr = request.getParameter("ladyr");
				sql = "delete from HRM_LNADV_EMP_LOAN_SANC_NEW where LOAN_APPL_ID='"
						+ laid + "' AND LOAN_APPL_YEAR='"+ladyr+"'";

				// System.out.println(sql);
				Statement st = connection.createStatement();
				st.execute(sql);
				xml = "<response> <status>success</status> <command>delete</command> </response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("Validate")) {
			try {
				
				laid = request.getParameter("laid");
				ladyr = request.getParameter("ladyr");
				
				
				String sql2 = "update HRM_LNADV_EMP_LOAN_SANC_NEW set "
						+ "UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR' where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+ladyr+"'";

				PreparedStatement st = connection.prepareStatement(sql2);
				System.out.println(sql2);
				st = connection.prepareStatement(sql2);
				// st.setString(1, ass_pay_id);
				st.setString(1, updatedby);
				st.setTimestamp(2, ts);
				st.setString(3, laid);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Validated</command></response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		System.out.println(xml);
		pw.write(xml);

	}

}
