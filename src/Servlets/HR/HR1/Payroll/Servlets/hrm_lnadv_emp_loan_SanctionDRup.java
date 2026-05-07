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


import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;

public class hrm_lnadv_emp_loan_SanctionDRup extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results333 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt,empstmt1;
	 String Billno;
 String Bdate;
	 String paymod;
	 String Paydate;
	private String amt1;
	private String amt2;
	private String amt3;
	private String prd1;
	private String prd2;
	private String prd3;
	private String recyr;
	private String recmonth;
	private String Rremarks;
	
	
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
			connection.setAutoCommit(false);
			empstmt = connection
					.prepareStatement("select LOAN_APPL_YEAR,LOAN_APPL_ID from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID=? AND PROCESS_FLOW_ID='FR'");
			empstmt1 = connection
			.prepareStatement("select * from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_ID=? AND LOAN_APPL_YEAR=?");
			
		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("req "+request+" res ");
		System.out.println("java reuest");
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
		String process ="null";
		
		String ladyr="",loancode = "", eid1 = "", offid = "", laid = "", spn = "", sandate = "", samt = "", saname = "", sadesg = "", remark = "";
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
		
		loancode = request.getParameter("loan_code");
		ladyr = request.getParameter("ladyr");
		
		
		 
		
		
		//----------------
		
		//Recovery
		

		
		
		if (strCommand.equalsIgnoreCase("RUpdate")) {
			try {
				
				
				System.out.println("Update");
				
				
				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				laid = request.getParameter("laid");								
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				//ladyr = request.getParameter("ladyr");
				
				amt1 = request.getParameter("amt1");
				amt2 = request.getParameter("amt2");
				//amt3 = request.getParameter("amt3");
				
				prd1 = request.getParameter("prd1");
				prd2 = request.getParameter("prd2");
				//prd3 = request.getParameter("prd3");
				recyr = request.getParameter("recyr");
				recmonth = request.getParameter("recmonth");
				Rremarks=request.getParameter("Rremarks");
				
				
				spn = request.getParameter("spn");
				sandate = request.getParameter("sandate");
				samt = request.getParameter("samt");
				saname = request.getParameter("saname");
				sadesg = request.getParameter("sadesg");
				remark = request.getParameter("Remarks1");

				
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
						+ "LOAN_CODE=?,SANC_PROC_NO=?,SANC_PROC_DATE=?,SANCTIONED_LOAN_AMOUNT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,REMARKS=?,PROCESS_FLOW_ID='MD',SIGN_AUTHORITY_NAME=?,SIGN_AUTHORITY_DESIG=?,PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,PRE_OFFICER_DESIG=?,PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,COPY_TO=?,EVENT_DATE=?,HEAD_OF_ACCT=?,DRAW_OFFICER_DESIG=?,DRAW_OFFICE_ID=? where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

				PreparedStatement st = connection.prepareStatement(sql1);
				System.out.println(sql1);

				// st.setString(1, ass_pay_id);

				st.setString(1, loancode);
				st.setString(2, spn);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = sandate;
				System.out.println("1111111"+sandate);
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
				st.setInt(22, loanApp);
				st.executeUpdate();
				//connection.commit();
				
				//------------------------------------------
				
				String sqls="select PAY_ELEMENT_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"+loancode+"'";
				PreparedStatement paystmt = connection.prepareStatement(sqls);
				ResultSet rss=paystmt.executeQuery();
				rss.next();
				String pay_ele_code=rss.getString(1);
				System.out.println(pay_ele_code);
				
			 sql1 = "update HRM_LNADV_EMP_LOAN_RECOVERY set "
						+"PAY_ELEMENT_CODE=?,LOAN_CODE=?,INSTALMENT1_AMOUNT=?,INSTALMENT2_AMOUNT=?,INSTALMENT3_AMOUNT=?,INSTALMENT1_PERIOD_IN_MTHS=?,INSTALMENT2_PERIOD_IN_MTHS=?,INSTALMENT3_PERIOD_IN_MTHS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,RECOVERY_STARTING_YEAR=?,RECOVERY_STARTING_MONTH=?,PROCESS_FLOW_ID='MD',REMARKS =? where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

				st = connection.prepareStatement(sql1);
				System.out.println(sql1);

				st.setString(1, pay_ele_code);
				
				st.setString(2, loancode);
				//st.setString(3, offid);
				
				st.setString(3, amt1);
				st.setString(4, amt2);
				st.setString(5, "");
				
				st.setString(6, prd1);
				st.setString(7, prd2);
				st.setString(8, "");
				
				st.setString(9, updatedby);
				st.setTimestamp(10, ts);
				
				st.setString(11, recyr);
				st.setString(12, recmonth);
			
				st.setString(13, Rremarks);
				st.setInt(14, loanApp);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Update</command></response>";
			} catch (Exception e) {
				
				try{
					connection.rollback();
					}
					catch(Exception e2)
					{
						e2.printStackTrace();
					}
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}

		}
		
		
		
		
		
		if (strCommand.equalsIgnoreCase("RDelete")) {
			try {
				laid = request.getParameter("laid");												
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				//ladyr = request.getParameter("ladyr");
				
				sql = "delete from HRM_LNADV_EMP_LOAN_RECOVERY  where LOAN_APPL_ID='"
						+ loanApp + "'"+" AND LOAN_APPL_YEAR='"+year+"'";

				// System.out.println(sql);
				Statement st = connection.createStatement();
				st.execute(sql);
				
				String	sql1 = "delete from HRM_LNADV_EMP_LOAN_SANC_NEW where LOAN_APPL_ID='"
					+ loanApp + "' AND LOAN_APPL_YEAR='"+year+"'";

			// System.out.println(sql);
			Statement stx = connection.createStatement();
		stx.execute(sql1);
			
				xml = "<response> <status>success</status> <command>delete</command> </response>";
				connection.commit();
			} catch (Exception e) {
				try{
					connection.rollback();
					}
					catch(Exception e2)
					{
						e2.printStackTrace();
					}
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		
	
//		
		
		System.out.println(xml);
		pw.write(xml);

	
	}

}
