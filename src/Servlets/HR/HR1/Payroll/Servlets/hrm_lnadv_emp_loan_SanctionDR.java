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

public class hrm_lnadv_emp_loan_SanctionDR extends HttpServlet {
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
	
		if (strCommand.equalsIgnoreCase("Acc")) {
			System.out.println("inside");
			String Acc=request.getParameter("hacc");
			 sql="select ACCOUNT_HEAD_DESC from COM_MST_ACCOUNT_HEADS where ACCOUNT_HEAD_CODE='"+Acc+"'";
			 try{
				 Statement st=connection.createStatement();
				 ResultSet emprs = st.executeQuery(sql);
					xml="";
					xml += "<response>";
			
					if(emprs.next())
					{xml += "<status>success</status> ";
						
						xml += "<Accname>" + emprs.getString("ACCOUNT_HEAD_DESC")
						+ "</Accname> ";
					
					}
					else
					{
						xml += "<status>fail</status> ";	
					}
					
					
					
					xml += "</response>";
							 
					}
					catch(Exception e)
					{
						xml += "<status>fail</status> ";
						xml += "</response>";
						System.out.println(e);
					}
					System.out.println(xml);
					pw.write(xml);
			 
			 
			 
			 
		}
		else{
		
		loancode = request.getParameter("loan_code");
		ladyr = request.getParameter("ladyr");
		
		
		 
		
		
		//----------------
		
		//Recovery
		
	System.out.println("strCommand "+strCommand);
		if (strCommand.equalsIgnoreCase("RAdd")) {
			try {

				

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
				
				
				//------------------------Sanction Details------------
				try {
					sql = "select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
					PreparedStatement ppst = connection.prepareStatement(sql);
					ppst.setString(1, offid);
					results333 = ppst.executeQuery();
					if (results333.next()) {
						ACCOUNTING_UNIT_ID = results333.getString("ACCOUNTING_UNIT_ID");
					}
					ppst.close();
					results333.close();
				} catch (Exception e) {

				}

				sql = "insert into HRM_LNADV_EMP_LOAN_SANC_NEW(LOAN_APPL_ID,EMPLOYEE_ID,LOAN_CODE,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,SANCTIONED_LOAN_AMOUNT,UPDATED_BY_USER_ID,UPDATED_DATE,REMARKS,PROCESS_FLOW_ID,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,LOAN_APPL_YEAR,PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,PRE_OFFICER_DESIG,PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,COPY_TO,EVENT_DATE,HEAD_OF_ACCT,DRAW_OFFICER_DESIG,DRAW_OFFICE_ID)"
						+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setInt(1, loanApp);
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
				st.setInt(15, year);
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
	
				st.close();
//				connection.commit();
				//----------------------------------------------------
				
				String sqls="select PAY_ELEMENT_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"+loancode+"'";
				PreparedStatement paystmt = connection.prepareStatement(sqls);
				System.out.println(sqls);
				ResultSet rss=paystmt.executeQuery();
				String pay_ele_code="";
				if(rss.next())
				pay_ele_code=rss.getString(1);
			System.out.println(pay_ele_code);
				
				sql = "insert into HRM_LNADV_EMP_LOAN_RECOVERY(LOAN_APPL_ID,LOAN_APPL_YEAR,PAY_ELEMENT_CODE,EMPLOYEE_ID,LOAN_CODE,OFFICE_ID,INSTALMENT1_AMOUNT,INSTALMENT2_AMOUNT,INSTALMENT3_AMOUNT,INSTALMENT1_PERIOD_IN_MTHS,INSTALMENT2_PERIOD_IN_MTHS,INSTALMENT3_PERIOD_IN_MTHS,UPDATED_BY_USER_ID,UPDATED_DATE,RECOVERY_STARTING_YEAR,RECOVERY_STARTING_MONTH,PROCESS_FLOW_ID,REMARKS)"
						+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

				PreparedStatement psts = connection.prepareStatement(sql);				
				psts.setInt(1,loanApp);
				psts.setInt(2,year);
				psts.setString(3, pay_ele_code);
				psts.setString(4, eid1);
				psts.setString(5, loancode);
				psts.setString(6, offid);
				
				psts.setString(7, amt1);
				psts.setString(8, amt2);
				psts.setString(9, "");
				
				psts.setString(10, prd1);
				psts.setString(11, prd2);
				psts.setString(12, "");
				
				psts.setString(13, updatedby);
				psts.setTimestamp(14, ts);
				
				psts.setString(15, recyr);
				psts.setString(16, recmonth);
				psts.setString(17, "CR");
				psts.setString(18, Rremarks);
				
				psts.executeQuery();
				xml = "<response><status>success</status><command>Add</command></response>";
				psts.close();
				connection.commit();
			} catch (Exception e) {
				try{
				connection.rollback();
				}
				catch(Exception e2)
				{
					e2.printStackTrace();
				}
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		
		

		
		
		
		if (strCommand.equalsIgnoreCase("RValidate")) {
			try {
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
				//--------------------Sanction-----------------
				
				String sql2 = "update HRM_LNADV_EMP_LOAN_SANC_NEW set "
					+ "UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR' where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

			PreparedStatement st = connection.prepareStatement(sql2);
			System.out.println(sql2);
			st = connection.prepareStatement(sql2);
			// st.setString(1, ass_pay_id);
			st.setString(1, updatedby);
			st.setTimestamp(2, ts);
			st.setInt(3, loanApp);
			st.executeUpdate();
			//connection.commit();
				//----------------------------------------------
				
				String sqls="select PAY_ELEMENT_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"+loancode+"'";
				PreparedStatement paystmt = connection.prepareStatement(sqls);
				ResultSet rss=paystmt.executeQuery();
				rss.next();
				String pay_ele_code=rss.getString(1);
			System.out.println(pay_ele_code);
				
				String sql1 = "update HRM_LNADV_EMP_LOAN_RECOVERY set "
						+"PAY_ELEMENT_CODE=?,LOAN_CODE=?,OFFICE_ID=?,INSTALMENT1_AMOUNT=?,INSTALMENT2_AMOUNT=?,INSTALMENT3_AMOUNT=?,INSTALMENT1_PERIOD_IN_MTHS=?,INSTALMENT2_PERIOD_IN_MTHS=?,INSTALMENT3_PERIOD_IN_MTHS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,RECOVERY_STARTING_YEAR=?,RECOVERY_STARTING_MONTH=?,PROCESS_FLOW_ID='FR',REMARKS =? where LOAN_APPL_ID=?"+" AND LOAN_APPL_YEAR='"+year+"'";

				PreparedStatement st1 = connection.prepareStatement(sql1);
				System.out.println(sql1);

				st1.setString(1, pay_ele_code);				
				st1.setString(2, loancode);
				st1.setString(3, offid);
				
				st1.setString(4, amt1);
				st1.setString(5, amt2);
				st1.setString(6, "");
				
				st1.setString(7, prd1);
				st1.setString(8, prd2);
				st1.setString(9, "");
				
				st1.setString(10, updatedby);
				st1.setTimestamp(11, ts);
				
				st1.setString(12, recyr);
				st1.setString(13, recmonth);
			
				st1.setString(14, Rremarks);
				st1.setInt(15, loanApp);
				st1.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Validated</command></response>";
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
		
		
		
		if(strCommand.equalsIgnoreCase("GetLoan"))
		{
			 int employeeId = Integer.parseInt(request.getParameter("empName"));
	    	 int officeId = Integer.parseInt(request.getParameter("officeId"));
	    	 xml = "";
	    	 sql = "";
	    	 String reason = "";
	    	 count = 0;
	    	 try {
	    		 xml = "<response><command>getloanid</command>";
	    		 //sql = "select loan_appl_year,loan_appl_id,reason from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID=? and OFFICE_ID=? order by loan_appl_id";
	    		 sql = "SELECT * " +
	 					"FROM " +
						"  (SELECT * " +
						"  FROM HRM_LNADV_EMP_LOAN_APPL_TRN " +
						"  WHERE EMPLOYEE_ID=? " +
						"  AND OFFICE_ID    =? " +
						"  AND PROCESS_FLOW_ID='FR' " +
						"  order by loan_appl_id "+
						"  )aa " +
						"LEFT OUTER JOIN " +
						"  ( SELECT loan_code,loan_desc FROM HRM_LNADV_LOANS_MST " +
						"  )bb " +
						"ON aa.LOAN_CODE=bb.loan_code";
	    		 ps = connection.prepareStatement(sql);
	    		 ps.setInt(1, employeeId);
	    		 ps.setInt(2, officeId);
	    		 results333 = ps.executeQuery();				 
				 while(results333.next()){					 
					 xml +="<loan_appl_year>"+results333.getInt("loan_appl_year")+
					 		"/"+results333.getInt("loan_appl_id")+"-"+results333.getString("loan_desc")+"</loan_appl_year>";
					 count++;
				 }
				 if(count==0){
					 xml +="<status>fail</status>";
				 }else{
					 xml +="<status>success</status>";
				 }
				 xml += "</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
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
				//ladyr = request.getParameter("ladyr");	
				xml += "<response>";				
				System.out.println(laid+""+ladyr);
				empstmt1.setInt(1, loanApp);
				empstmt1.setInt(2, year);
				//empstmt1.setString(2, ladyr);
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
					xml += "<REASON_CODE>" + emprs.getString("REASON")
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
						.getDate("BILL_DATE");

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
						+ loanApp + "' AND LOAN_APPL_YEAR='"+year+"'";
			System.out.println(sqlstr2);
				ResultSet result3 = st.executeQuery(sqlstr2);

				if (result3.next())

				{
		xml+="<tab4>success</tab4>";
					

			xml += "<INSTALMENT1_AMOUNT>" + result3.getString("INSTALMENT1_AMOUNT") + "</INSTALMENT1_AMOUNT> ";
			xml += "<INSTALMENT2_AMOUNT>"
					+ result3.getString("INSTALMENT2_AMOUNT")
					+ "</INSTALMENT2_AMOUNT> ";
			//xml += "<INSTALMENT3_AMOUNT>"+ result3.getString("INSTALMENT3_AMOUNT")+ "</INSTALMENT3_AMOUNT> ";
			xml += "<INSTALMENT1_PERIOD_IN_MTHS>"
					+ result3.getString("INSTALMENT1_PERIOD_IN_MTHS")
					+ "</INSTALMENT1_PERIOD_IN_MTHS> ";
			xml += "<INSTALMENT2_PERIOD_IN_MTHS>"
				+ result3.getString("INSTALMENT2_PERIOD_IN_MTHS")
				+ "</INSTALMENT2_PERIOD_IN_MTHS> ";
			//xml += "<INSTALMENT3_PERIOD_IN_MTHS>"+ result3.getString("INSTALMENT3_PERIOD_IN_MTHS")+ "</INSTALMENT3_PERIOD_IN_MTHS> ";
			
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
			 
					 
		 
			}catch (Exception e) {
				e.printStackTrace();
			}

		}

//		
		
		System.out.println(xml);
		pw.write(xml);

	
	}
	}

}
