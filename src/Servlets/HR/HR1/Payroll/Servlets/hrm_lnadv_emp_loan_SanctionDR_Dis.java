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

public class hrm_lnadv_emp_loan_SanctionDR_Dis extends HttpServlet {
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
		String process ="null";
		
		String ladyr="",loancode = "", eid1 = "", offid = "", laid = "";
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
		//----------------
		
		//Recovery
		
	
		
		//-----------------------
		

		if (strCommand.equalsIgnoreCase("DAdd")) {
			try {

				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);				
				Billno = request.getParameter("Billno");
				Bdate = request.getParameter("Bdate");
				Paydate = request.getParameter("Paydate");
				paymod = request.getParameter("paymod");
			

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

				sql = "insert into HRM_LNADV_EMP_LOANS_DISBURSED(LOAN_APPL_ID,EMPLOYEE_ID,LOAN_CODE,BILL_NO,BILL_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,MODE_OF_PAYMENT,UPDATED_BY_USER_ID,UPDATED_DATE,DATE_OF_PAYMENT,LOAN_APPL_YEAR,PROCESS_FLOW_ID)"
						+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?)";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setInt(1, loanApp);
				st.setString(2, eid1);
				st.setString(3, loancode);
				st.setString(4, Billno);
				
				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = Bdate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(Bdate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				st.setDate(5, f1);
				
				
				st.setString(6, offid);
				st.setString(7, ACCOUNTING_UNIT_ID);
				st.setString(8, paymod);
				st.setString(9, updatedby);
				st.setTimestamp(10, ts);

				
				java.sql.Date f11 = null;
				System.out.println("before converting date");
				String dateString11 = Paydate;
				System.out.println(dateString11);
				SimpleDateFormat dateFormat11 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d11;
				d11 = dateFormat11.parse(Paydate.trim());
				dateFormat11.applyPattern("yyyy-MM-dd");
				dateString11 = dateFormat11.format(d11);
				f11 = java.sql.Date.valueOf(dateString11);
				System.out.println(f11);

				st.setDate(11, f11);
				
				st.setInt(12, year);
				st.setString(13, "CR");
				st.executeQuery();
				xml = "<response><status>success</status><command>Add</command></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		
		//------------------
		

		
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
			try {
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);	
				xml += "<response>";
				
				String Fstmt="select PROCESS_FLOW_ID from HRM_LNADV_EMP_LOAN_SANC_NEW where LOAN_APPL_ID='"+loanApp+"' AND LOAN_APPL_YEAR='"+year+"'";
				
				 try{
					 Statement sts=connection.createStatement();
					 
					 ResultSet rst=sts.executeQuery(Fstmt);
					 if(rst.next())
					 process= rst.getString("PROCESS_FLOW_ID");
					 
					 
					 }
					 catch(Exception e)
					 {
						 System.out.println(e);
						 
					 }
					 
					 if(process.equals("FR"))
					 {
				// ----------------------------------------
		

				empstmt1.setInt(1, loanApp);
				empstmt1.setInt(2, year);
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
						+ loanApp + "' AND LOAN_APPL_YEAR='"+year+"'";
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
						
						//-------------------------------------
						
						String sqlstr1 = "select * from HRM_LNADV_EMP_LOANS_DISBURSED where LOAN_APPL_ID='"
							+ loanApp + "' AND LOAN_APPL_YEAR='"+year+"'";
				System.out.println(sqlstr1);
					ResultSet result1 = st.executeQuery(sqlstr1);

					if (result1.next())

					{
						xml+="<tab3>success</tab3>";
						xml += "<Billno>" + result1.getString("BILL_NO")
								+ "</Billno> ";
						java.sql.Date DateOfFormation11 = result1
								.getDate("BILL_DATE");

						java.text.SimpleDateFormat sdf11 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						String date111 = sdf11.format(DateOfFormation11);

						xml += "<Bdate>" + date111 + "</Bdate> ";
						
						
						java.sql.Date DateOfFormation111 = result1
						.getDate("DATE_OF_PAYMENT");

				java.text.SimpleDateFormat sdf111 = new java.text.SimpleDateFormat(
						"dd/MM/yyyy");
				String date1111 = sdf111.format(DateOfFormation111);

				xml += "<Paydate>" + date1111 + "</Paydate> ";
						
						
						xml += "<paymt>"
								+ result1.getString("MODE_OF_PAYMENT")
								+ "</paymt> ";
						
						xml += "<DPROCESS_FLOW_ID>"
							+ result1.getString("PROCESS_FLOW_ID")
							+ "</DPROCESS_FLOW_ID> ";
					
						
					}
					else
					{
						xml+="<tab3>No</tab3>";
					}
						//-----------------------------------
						
			String sqlstr2 = "select * from HRM_LNADV_EMP_LOAN_RECOVERY where LOAN_APPL_ID='"
						+ loanApp + "' AND LOAN_APPL_YEAR='"+year+"' AND PROCESS_FLOW_ID='FR'";
			System.out.println(sqlstr2);
				ResultSet result3 = st.executeQuery(sqlstr2);

				if (result3.next())

				{
		xml+="<tab4>success</tab4>";
					

			xml += "<INSTALMENT1_AMOUNT>" + result3.getString("INSTALMENT1_AMOUNT") + "</INSTALMENT1_AMOUNT> ";
			xml += "<INSTALMENT2_AMOUNT>"
					+ result3.getString("INSTALMENT2_AMOUNT")
					+ "</INSTALMENT2_AMOUNT> ";
			xml += "<INSTALMENT3_AMOUNT>"
					+ result3.getString("INSTALMENT3_AMOUNT")
					+ "</INSTALMENT3_AMOUNT> ";
			xml += "<INSTALMENT1_PERIOD_IN_MTHS>"
					+ result3.getString("INSTALMENT1_PERIOD_IN_MTHS")
					+ "</INSTALMENT1_PERIOD_IN_MTHS> ";
			xml += "<INSTALMENT2_PERIOD_IN_MTHS>"
				+ result3.getString("INSTALMENT2_PERIOD_IN_MTHS")
				+ "</INSTALMENT2_PERIOD_IN_MTHS> ";
			xml += "<INSTALMENT3_PERIOD_IN_MTHS>"
				+ result3.getString("INSTALMENT3_PERIOD_IN_MTHS")
				+ "</INSTALMENT3_PERIOD_IN_MTHS> ";
			
				xml += "<RECOVERY_STARTING_YEAR>"
					+ result3.getString("RECOVERY_STARTING_YEAR")
					+ "</RECOVERY_STARTING_YEAR> ";
				
				xml += "<RECOVERY_STARTING_MONTH>"
					+ result3.getString("RECOVERY_STARTING_MONTH")
					+ "</RECOVERY_STARTING_MONTH> ";
				xml += "<RREMARKS>"
					+ result3.getString("REMARKS")
					+ "</RREMARKS> ";
			
			xml += "<RPROCESS_FLOW_ID>"
					+ result3.getString("PROCESS_FLOW_ID")
					+ "</RPROCESS_FLOW_ID> ";
					
				}
				else
				{
					xml+="<tab4>No</tab4>";
				}
					
				} else {

					xml += "<status>Nodate</status> ";
				}

				xml += "</response>";

				System.out.println(xml);
			}
		 else
			 {
			 xml += "<status>Nodate</status> ";

				xml += "</response>";

				System.out.println(xml);
			 }
					 
		 
			}catch (Exception e) {
				e.printStackTrace();
			}

		}


			
		
		
		//------------------------------------------------------
		
		
		if (strCommand.equalsIgnoreCase("Dupdate")) {
			try {
				loancode = request.getParameter("loan_code");				
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				Billno = request.getParameter("Billno");
				Bdate = request.getParameter("Bdate");
				Paydate = request.getParameter("Paydate");
				paymod = request.getParameter("paymod");				
				String sql1 = "update HRM_LNADV_EMP_LOANS_DISBURSED set "
						+ "PROCESS_FLOW_ID='MD',LOAN_CODE=?,BILL_NO=?,BILL_DATE=?,DATE_OF_PAYMENT=?,MODE_OF_PAYMENT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? WHERE LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

				PreparedStatement st = connection.prepareStatement(sql1);
				System.out.println(sql1);

				// st.setString(1, ass_pay_id);

				st.setString(1, loancode);
				st.setString(2, Billno);

				java.sql.Date f1 = null;
				
				System.out.println("before converting date");
				String dateString1 = Bdate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(Bdate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				st.setDate(3, f1);
				
				java.sql.Date f11 = null;
				System.out.println("before converting date");
				String dateString11 = Paydate;
				System.out.println(dateString11);
				SimpleDateFormat dateFormat11 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d11;
				d11 = dateFormat11.parse(Paydate.trim());
				dateFormat11.applyPattern("yyyy-MM-dd");
				dateString11 = dateFormat11.format(d11);
				f11 = java.sql.Date.valueOf(dateString11);
				System.out.println(f11);

				st.setDate(4, f11);
				
				st.setString(5, paymod);
				st.setString(6, updatedby);
				st.setTimestamp(7, ts);
				
				
				
				st.setInt(8, loanApp);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Update</command></response>";
			} catch (Exception e) {
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}

		}
		
		
		if (strCommand.equalsIgnoreCase("DValidate")) {
			try {
				loancode = request.getParameter("loan_code");
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				Billno = request.getParameter("Billno");
				Bdate = request.getParameter("Bdate");
				Paydate = request.getParameter("Paydate");
				paymod = request.getParameter("paymod");				
				String sql1 = "update HRM_LNADV_EMP_LOANS_DISBURSED set "
						+ " PROCESS_FLOW_ID='FR',LOAN_CODE=?,BILL_NO=?,BILL_DATE=?,DATE_OF_PAYMENT=?,MODE_OF_PAYMENT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? WHERE LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

				PreparedStatement st = connection.prepareStatement(sql1);
				System.out.println(sql1);

				// st.setString(1, ass_pay_id);

				st.setString(1, loancode);
				st.setString(2, Billno);

				java.sql.Date f1 = null;
				
				System.out.println("before converting date");
				String dateString1 = Bdate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(Bdate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				st.setDate(3, f1);
				
				java.sql.Date f11 = null;
				System.out.println("before converting date");
				String dateString11 = Paydate;
				System.out.println(dateString11);
				SimpleDateFormat dateFormat11 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d11;
				d11 = dateFormat11.parse(Paydate.trim());
				dateFormat11.applyPattern("yyyy-MM-dd");
				dateString11 = dateFormat11.format(d11);
				f11 = java.sql.Date.valueOf(dateString11);
				System.out.println(f11);

				st.setDate(4, f11);
				
				st.setString(5, paymod);
				st.setString(6, updatedby);
				st.setTimestamp(7, ts);
				
				
				
				st.setInt(8, loanApp);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Validated</command></response>";
			} catch (Exception e) {
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}

		}
		
		
		
		//--------------------------------------------------------
		
		
		if (strCommand.equalsIgnoreCase("Ddelete")) {
			try {
				laid = request.getParameter("laid");
				ladyr = request.getParameter("ladyr");
				
				sql = "delete from HRM_LNADV_EMP_LOANS_DISBURSED where LOAN_APPL_ID='"
						+ laid + "'"+" AND LOAN_APPL_YEAR='"+ladyr+"'";

				// System.out.println(sql);
				Statement st = connection.createStatement();
				st.execute(sql);
				xml = "<response> <status>success</status> <command>delete</command> </response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}

		
		
		System.out.println(xml);
		pw.write(xml);

	
	}

}
