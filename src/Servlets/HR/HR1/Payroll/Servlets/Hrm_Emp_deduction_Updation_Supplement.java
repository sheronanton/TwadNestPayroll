package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class Hrm_Emp_deduction_Updation_Supplement extends HttpServlet {
	String command = "";
	String xml = "";

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		int cnt = 0;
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
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		ResultSet rs = null;
		PreparedStatement ps = null;
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

		xml = "";
		xml = "<response>";
		int sgroup = 0;
		try {
			command = request.getParameter("command");

			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		System.out.println("assign....." + command);
		if (command.equalsIgnoreCase("getDetails")) {
			cnt = 0;
			System.out.println("Exsisting details");
			xml = xml + "<command>details</command>";
			try {
				int SALARY_YEAR = Integer.parseInt(request
						.getParameter("SALARY_YEAR"));
				int SALARY_MONTH = Integer.parseInt(request
						.getParameter("SALARY_MONTH"));
				int SALARY_PROCESS_ID = Integer.parseInt(request
						.getParameter("SALARY_PROCESS_ID"));
				String PAY_BILL_GROUP_ID = request
						.getParameter("PAY_BILL_GROUP_ID");
				// String
				// PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
				int EMPLOYEE_ID = Integer.parseInt(request
						.getParameter("EMPLOYEE_ID"));
				String PAY_ELEMENT_ID = request.getParameter("PAY_ELEMENT_ID");

				ps = con.prepareStatement("SELECT LOAN_ADVANCE_AMOUNT, "
						+ "  TOTAL_NO_INSTALMENTS, "
						+ "  AMT_RECOVD_UPTO_PRV_MONTH, "
						+ "  AMT_TOBE_RECOVD_DUR_MONTH, "
						+ "  AMT_RECOVD_DUR_MONTH, "
						+ "  BAL_TO_BE_RECOVERED, "
						+ "  CURRENT_INST_NO, "
						+ "  HBA_TYPE, "
						+ "  ACC_HEAD_CODE, "
						+ "  REG_SUBS_AMT, "
						+ "  ARR_SUBS_AMT, "
						+ "  ARR_SUBS_INST_NO, "
						+ "  ARR_SUBS_TOT_INST, "
						+ "  REFUND_AMOUNT, "
						+ "  REFUND_INST_NO, "
						+ "  REFUND_TOT_INST, "
						+ "  GPF_IMP_1PERC_DA, "
						+ "  REL_YEAR, "
						+ "  REL_MONTH, "
						+ "  PLI_ACCT_NO, "
						+ "  LIC_POLICY_NO, "
						+ "  INSTN_CATEGORY_CODE, "
						+ "  INSTN_ID, "
						+ "  INSTN_BRANCH_ID, "
						+ "  INSTN_OLD_CODE, "
						+ "  INSTN_OLD_DESC, "
						+ "  PROCESS_FLOW_ID, "
						+ "  REMARKS, "
						+ "  REF_DOC_NO, "
						+ "  REF_DOC_DATE, "
						+ "  EFFECTIVE_FROM_YEAR, "
						+ "  EFFECTIVE_FROM_MONTH, "
						+ "  BAL_INST_NO1, "
						+ "  BAL_INST_REC_AMT1, "
						+ "  BAL_INST_NO2, "
						+ "  BAL_INST_REC_AMT2, "
						+ "  BRANCH,SANCTION_AMT "
						+ "FROM Hrm_Pay_Emp_Recovery_Trn "
						+ "WHERE  Salary_Process_Id = ? "
						+ "AND Employee_Id       = ? "
						+ "AND PAY_ELEMENT_ID    = ? and salary_year=? and salary_month=? ");

				ps.setInt(1, SALARY_PROCESS_ID);
				ps.setInt(2, EMPLOYEE_ID);
				ps.setString(3, PAY_ELEMENT_ID);
				ps.setInt(4, SALARY_YEAR);
				ps.setInt(5, SALARY_MONTH);
				res = ps.executeQuery();
				if (res.next()) {

					xml = xml + "<LOAN_ADVANCE_AMOUNT>"
							+ res.getInt("LOAN_ADVANCE_AMOUNT")
							+ "</LOAN_ADVANCE_AMOUNT>";
					xml = xml + "<TOTAL_NO_INSTALMENTS>"
							+ res.getInt("TOTAL_NO_INSTALMENTS")
							+ "</TOTAL_NO_INSTALMENTS>";
					xml = xml + "<AMT_RECOVD_UPTO_PRV_MONTH>"
							+ res.getInt("AMT_RECOVD_UPTO_PRV_MONTH")
							+ "</AMT_RECOVD_UPTO_PRV_MONTH>";
					xml = xml + "<AMT_TOBE_RECOVD_DUR_MONTH>"
							+ res.getInt("AMT_TOBE_RECOVD_DUR_MONTH")
							+ "</AMT_TOBE_RECOVD_DUR_MONTH>";
					xml = xml + "<AMT_RECOVD_DUR_MONTH>"
							+ res.getInt("AMT_RECOVD_DUR_MONTH")
							+ "</AMT_RECOVD_DUR_MONTH>";
					xml = xml + "<BAL_TO_BE_RECOVERED>"
							+ res.getInt("BAL_TO_BE_RECOVERED")
							+ "</BAL_TO_BE_RECOVERED>";
					xml = xml + "<CURRENT_INST_NO>"
							+ res.getInt("CURRENT_INST_NO")
							+ "</CURRENT_INST_NO>";
					xml = xml + "<HBA_TYPE>" + res.getString("HBA_TYPE")
							+ "</HBA_TYPE>";
					xml = xml + "<ACC_HEAD_CODE>" + res.getInt("ACC_HEAD_CODE")
							+ "</ACC_HEAD_CODE>";
					xml = xml + "<REG_SUBS_AMT>" + res.getInt("REG_SUBS_AMT")
							+ "</REG_SUBS_AMT>";
					xml = xml + "<ARR_SUBS_AMT>" + res.getInt("ARR_SUBS_AMT")
							+ "</ARR_SUBS_AMT>";
					xml = xml + "<ARR_SUBS_INST_NO>"
							+ res.getInt("ARR_SUBS_INST_NO")
							+ "</ARR_SUBS_INST_NO>";
					xml = xml + "<ARR_SUBS_TOT_INST>"
							+ res.getInt("ARR_SUBS_TOT_INST")
							+ "</ARR_SUBS_TOT_INST>";
					xml = xml + "<REFUND_AMOUNT>" + res.getInt("REFUND_AMOUNT")
							+ "</REFUND_AMOUNT>";
					xml = xml + "<REFUND_INST_NO>"
							+ res.getInt("REFUND_INST_NO")
							+ "</REFUND_INST_NO>";
					xml = xml + "<REFUND_TOT_INST>"
							+ res.getInt("REFUND_TOT_INST")
							+ "</REFUND_TOT_INST>";
					xml = xml + "<GPF_IMP_1PERC_DA>"
							+ res.getInt("GPF_IMP_1PERC_DA")
							+ "</GPF_IMP_1PERC_DA>";
					xml = xml + "<REL_YEAR>" + res.getInt("REL_YEAR")
							+ "</REL_YEAR>";
					xml = xml + "<REL_MONTH>" + res.getInt("REL_MONTH")
							+ "</REL_MONTH>";
					xml = xml + "<PLI_ACCT_NO>" + res.getString("PLI_ACCT_NO")
							+ "</PLI_ACCT_NO>";
					xml = xml + "<LIC_POLICY_NO>"
							+ res.getString("LIC_POLICY_NO")
							+ "</LIC_POLICY_NO>";
					xml = xml + "<INSTN_CATEGORY_CODE>"
							+ res.getString("INSTN_CATEGORY_CODE")
							+ "</INSTN_CATEGORY_CODE>";
					xml = xml + "<INSTN_ID>" + res.getString("INSTN_ID")
							+ "</INSTN_ID>";
					xml = xml + "<INSTN_BRANCH_ID>"
							+ res.getString("INSTN_BRANCH_ID")
							+ "</INSTN_BRANCH_ID>";
					xml = xml + "<INSTN_OLD_CODE>"
							+ res.getString("INSTN_OLD_CODE")
							+ "</INSTN_OLD_CODE>";
					xml = xml + "<INSTN_OLD_DESC>"
							+ res.getString("INSTN_OLD_DESC")
							+ "</INSTN_OLD_DESC>";

					xml = xml + "<PROCESS_FLOW_ID>"
							+ res.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>";
					xml = xml + "<REMARKS>" + res.getString("REMARKS")
							+ "</REMARKS>";
					xml = xml + "<REF_DOC_NO>" + res.getString("REF_DOC_NO")
							+ "</REF_DOC_NO>";
					xml = xml + "<EFFECTIVE_FROM_YEAR>"
							+ res.getInt("EFFECTIVE_FROM_YEAR")
							+ "</EFFECTIVE_FROM_YEAR>";
					xml = xml + "<EFFECTIVE_FROM_MONTH>"
							+ res.getInt("EFFECTIVE_FROM_MONTH")
							+ "</EFFECTIVE_FROM_MONTH>";
					xml = xml + "<BAL_INST_NO1>" + res.getInt("BAL_INST_NO1")
							+ "</BAL_INST_NO1>";
					xml = xml + "<BAL_INST_REC_AMT1>"
							+ res.getInt("BAL_INST_REC_AMT1")
							+ "</BAL_INST_REC_AMT1>";
					xml = xml + "<BAL_INST_NO2>" + res.getInt("BAL_INST_NO2")
							+ "</BAL_INST_NO2>";
					xml = xml + "<BAL_INST_REC_AMT2>"
							+ res.getInt("BAL_INST_REC_AMT2")
							+ "</BAL_INST_REC_AMT2>";

					xml = xml + "<BRANCH>" + res.getString("BRANCH")
							+ "</BRANCH>";
					xml = xml + "<SANCTION_AMT>" + res.getInt("SANCTION_AMT")
							+ "</SANCTION_AMT>";

					xml = xml + "<flag>success</flag>";
					// cnt++;
				} else {
					xml = xml + "<flag>failure</flag>";
				}
			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				System.out.println("ERROR : " + e);

			}

		} else if (command.equalsIgnoreCase("getcaption")) {
			xml = xml + "<command>getcaption</command>";
			int SALARY_YEAR = Integer.parseInt(request
					.getParameter("SALARY_YEAR"));
			int SALARY_MONTH = Integer.parseInt(request
					.getParameter("SALARY_MONTH"));
			int ACCOUNTING_FOR_OFFICE_ID = Integer.parseInt(request
					.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			// int
			// ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			String PAY_ELEMENT_ID = request.getParameter("PAY_ELEMENT_ID");
			String PAY_BILL_GROUP_ID = request
					.getParameter("PAY_BILL_GROUP_ID");
			try {
				ps = con.prepareStatement("SELECT PAY_ELEMENT_CAPTION,PROCESS_FLOW_ID, "
						+ "  PAY_ELEMENT_CAPTION_SHORT "
						+ "FROM Hrm_Pay_Off_Specific_Caption "
						+ "WHERE Accounting_For_Office_Id=? "
						+ "AND Salary_Year               =? "
						+ "AND Salary_Month              =? "
						+ "AND Pay_Element_Id            =? "
						+ "AND PAY_BILL_GROUP_ID			=?");
				ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
				ps.setInt(2, SALARY_YEAR);
				ps.setInt(3, SALARY_MONTH);
				ps.setString(4, PAY_ELEMENT_ID);
				ps.setString(5, PAY_BILL_GROUP_ID);
				res = ps.executeQuery();
				if (res.next()) {
					xml = xml + "<caption>"
							+ res.getString("PAY_ELEMENT_CAPTION")
							+ "</caption>";
					xml = xml + "<short_desc>"
							+ res.getString("PAY_ELEMENT_CAPTION_SHORT")
							+ "</short_desc>";
					xml = xml + "<flow_id>" + res.getString("PROCESS_FLOW_ID")
							+ "</flow_id>";
					xml = xml + "<flag>success</flag>";

				} else
					xml = xml + "<flag>failure</flag>";
			} catch (Exception e) {
				System.out.println("Error:" + e);
			}
		}

		else if (command.equalsIgnoreCase("getpayelement")) {
			xml = "";
			xml = "<response><command>getpayelement</command>";

			try {
				String sub_type = request.getParameter("sub_type");
				System.out.println(sub_type);
				Statement st = con.createStatement();
				String sql = "SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_TYPE_ID='D' and ELEMENT_SUB_TYPE='"
						+ sub_type + "' and ACTIVE_STATUS='Y'";
				System.out.println(sql);
				res = null;
				res = st.executeQuery("SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_TYPE_ID='D' and ACTIVE_STATUS='Y' and ELEMENT_SUB_TYPE='"
						+ sub_type + "' order by PAY_ELEMENT_ID");
				System.out.println(xml);
				while (res.next()) {
					xml = xml + "<count>";
					xml = xml + "<PAY_ELEMENT_ID>"
							+ res.getString("PAY_ELEMENT_ID")
							+ "</PAY_ELEMENT_ID>";
					xml = xml + "<PAY_ELEMENT_NAME>"
							+ res.getString("PAY_ELEMENT_NAME")
							+ "</PAY_ELEMENT_NAME>";
					xml = xml + "</count>";
					cnt++;
				}
				if (cnt > 0)
					xml = xml + "<flag>success</flag>";
				else
					xml = xml + "<flag>failure</flag>";
			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
			}

		}

		else if (command.equalsIgnoreCase("empcheck")) {

			System.out.println("New Employee Checking");

			xml = xml + "<command>empcheck</command>";
			try {
				int emp_id = Integer.parseInt(request.getParameter("emp_id"));
				int unit_code = Integer.parseInt(request
						.getParameter("unit_code"));
				int acc_off_id = Integer.parseInt(request
						.getParameter("acc_off_id"));
				int year = Integer.parseInt(request.getParameter("year"));
				int month = Integer.parseInt(request.getParameter("month"));
				// System.out.println(pay_group_id);

				System.out.println(emp_id);
				System.out.println(unit_code);
				System.out.println(acc_off_id);
				System.out.println(year);
				System.out.println(month);

				ps = con.prepareStatement("SELECT mst.EMPLOYEE_ID, "
						+ "  PAY_PROCESS_STATUS_ID, "
						+ "  mst.PAY_BILL_GROUP_ID , "
						+ "  mst.PAY_BILL_GROUP_ID " + "  || '-' "
						+ "  || PAY_BILL_GROUP_Desc AS group_desc, "
						+ "  mst.Pay_Bill_Subgroup_Id , "
						+ "  mst.Pay_Bill_Subgroup_Id " + "  || '-' "
						+ "  || Pay_Bill_Sub_Group_Desc AS sub_desc, "
						+ "  Emp_Name, " + "  Designation , "
						+ "  PAY_PROCESS_ID , " + "  PAY_PROCESS_ID "
						+ "  || '-' "
						+ "  || PAY_PROCESS_DESC AS process_desc " + "FROM "
						+ "  (SELECT EMPLOYEE_ID, " + "    PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_SUB_GROUP_ID AS PAY_BILL_SUBGROUP_ID, "
						+ "    ACCOUNTING_UNIT_ID "
						+ "  FROM HRM_PAY_REG_BILL_PROC_INCLSN "
						+ "  WHERE EMPLOYEE_ID           =? "
						+ "  AND ACCOUNTING_UNIT_ID      =? "
						+ "  AND ACCOUNTING_FOR_OFFICE_ID=? "
						+ "  AND pay_process_year        ="
						+ year
						+ " "
						+ "  AND pay_process_month       ="
						+ month
						+ " "
						+ "  )mst "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT Employee_Id, "
						+ "    Employee_Prefix "
						+ "    || ' ' "
						+ "    || Employee_Initial "
						+ "    || '.' "
						+ "    || Employee_Name AS Emp_Name, "
						+ "    Designation, "
						+ "    coalesce(list_seq_no,0) AS list_seq_no "
						+ "  FROM View_Employee2 "
						+ "  )Emp "
						+ "ON Emp.Employee_Id=Mst.Employee_Id "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_GROUP_Desc, "
						+ "    ACCOUNTING_UNIT_ID "
						+ "  FROM HRM_PAY_BILL_GROUP_MST "
						+ "  )grp "
						+ "ON mst.ACCOUNTING_UNIT_ID=grp.ACCOUNTING_UNIT_ID "
						+ "AND mst.PAY_BILL_GROUP_ID=grp.PAY_BILL_GROUP_ID "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT Pay_Bill_Subgroup_Id, "
						+ "    Pay_Bill_Sub_Group_Desc, "
						+ "    ACCOUNTING_UNIT_ID, "
						+ "    PAY_BILL_GROUP_ID "
						+ "  FROM Hrm_Pay_Bill_Subgroup_Mst "
						+ "  )Sub "
						+ "ON Sub.Pay_Bill_Subgroup_Id=Mst.Pay_Bill_Subgroup_Id "
						+ "AND mst.ACCOUNTING_UNIT_ID =sub.ACCOUNTING_UNIT_ID "
						+ "AND mst.PAY_BILL_GROUP_ID  =sub.PAY_BILL_GROUP_ID "
						+ " JOIN "
						+ "  (SELECT PAY_PROCESS_ID, "
						+ "    PAY_PROCESS_DESC, "
						+ "    PAY_BILL_GROUP_ID, "
						+ "    ACCOUNTING_UNIT_ID , "
						+ "    PAY_PROCESS_STATUS_ID "
						+ "  FROM HRM_PAY_REG_BILL_PROCESS_MST "
						+ "  WHERE PAY_PROCESS_YEAR =? "
						+ "  AND PAY_PROCESS_MONTH  =? "
						+ "  AND BILL_TYPE_ID       ='SUP' "
						+ "  AND SUPPLEMENT_TYPE_ID =1 "
						+ "  AND PAY_PROCESS_ID    IN "
						+ "    (SELECT PAY_PROCESS_ID "
						+ "    FROM hrm_pay_reg_bill_proc_inclsn "
						+ "    WHERE EMPLOYEE_ID     =? "
						+ "    AND PAY_PROCESS_YEAR  =? "
						+ "    AND PAY_PROCESS_MONTH = ?"
						+ "    ) "
						+ "  )pro "
						+ "ON pro.ACCOUNTING_UNIT_ID=mst.ACCOUNTING_UNIT_ID "

				);
				ps.setInt(1, emp_id);
				ps.setInt(2, unit_code);
				ps.setInt(3, acc_off_id);
				ps.setInt(4, year);
				ps.setInt(5, month);
				ps.setInt(6, emp_id);
				ps.setInt(7, year);
				ps.setInt(8, month);
				res = ps.executeQuery();
				if (res.next()) {
					System.out.println("Come Here");
					xml = xml + "<count><emp_name>" + res.getString("emp_name")
							+ "</emp_name>";
					xml = xml + "<DESIGNATION>" + res.getString("DESIGNATION")
							+ "</DESIGNATION>";
					xml = xml + "<Pay_Bill_Group_Id>"
							+ res.getString("Pay_Bill_Group_Id")
							+ "</Pay_Bill_Group_Id>";
					xml = xml + "<PAY_BILL_GROUP_Desc>"
							+ res.getString("group_desc")
							+ "</PAY_BILL_GROUP_Desc>";
					xml = xml + "<PAY_BILL_SUBGROUP_ID>"
							+ res.getString("PAY_BILL_SUBGROUP_ID")
							+ "</PAY_BILL_SUBGROUP_ID>";
					xml = xml + "<Pay_Bill_Sub_Group_Desc>"
							+ res.getString("sub_desc")
							+ "</Pay_Bill_Sub_Group_Desc>";
					xml = xml + "<PAY_PROCESS_ID>"
							+ res.getInt("PAY_PROCESS_ID")
							+ "</PAY_PROCESS_ID>";
					xml = xml + "<PAY_PROCESS_DESC>"
							+ res.getString("process_desc")
							+ "</PAY_PROCESS_DESC>";
					xml = xml + "<PAY_PROCESS_STATUS_ID>"
							+ res.getInt("PAY_PROCESS_STATUS_ID")
							+ "</PAY_PROCESS_STATUS_ID></count>";
					xml = xml + "<flag>success</flag>";
				}

			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				System.out.println("ERROR : " + e);

			}

		} else if (command.equalsIgnoreCase("process_id")) {
		} else if (command.equalsIgnoreCase("checkgradepay")) {

			System.out.println("Process id");
			xml = xml + "<command>checkgradepay</command>";
			try {

				int emp_id = Integer.parseInt(request.getParameter("emp_id"));
				PreparedStatement ps1 = null;
				ResultSet res1 = null;
				System.out.println(emp_id);
				res = null;

				ps = con.prepareStatement("select GRADE_PAY_ID from HRM_PAY_EMP_PAYFIX_MST where  PAY_FIXATION_ID=(select max(PAY_FIXATION_ID) as fix from HRM_PAY_EMP_PAYFIX_MST where employee_id=?)");

				ps.setInt(1, emp_id);
				res = ps.executeQuery();
				if (res.next()) {
					System.out.println("value is there="
							+ res.getString("GRADE_PAY_ID"));
					ps1 = con
							.prepareStatement("select GRADEPAY from  HRM_PAY_GRADEPAY_MST where GRADEPAY_CODE=?");
					ps1.setString(1, res.getString("GRADE_PAY_ID"));
					res1 = ps1.executeQuery();
					if (res1.next()) {
						int payamount = res1.getInt("GRADEPAY");
						if (payamount >= 1900)
							xml = xml + "<flag>success</flag>";
						else
							xml = xml + "<flag>failure</flag>";
					} else
						xml = xml + "<flag>failure</flag>";

				} else
					xml = xml + "<flag>failure</flag>";

			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				System.out.println("ERROR : " + e);

			}

		}
		// checkgradepay
		xml = xml + "</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		PreparedStatement ps = null, pst = null;
		int cnt = 0;
		PrintWriter out = response.getWriter();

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
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}

		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		int count = 0;

		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/mm/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {

			e1.printStackTrace();
		}
		xml = "";
		xml = "<response>";
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command = request.getParameter("command");
		try {

			int OFFICE_ID = Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID = Integer.parseInt(request
					.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID = Integer.parseInt(request
					.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR = Integer.parseInt(request
					.getParameter("SALARY_YEAR"));
			int SALARY_MONTH = Integer.parseInt(request
					.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID = Integer.parseInt(request
					.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID = request
					.getParameter("PAY_BILL_GROUP_ID");
			String SUB_TYPE = request.getParameter("SUB_TYPE");
			System.out.println(SUB_TYPE);
			String PAY_BILL_SUBGROUP_ID = request
					.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID = Integer.parseInt(request
					.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID = request.getParameter("PAY_ELEMENT_ID");
			int LOAN_ADVANCE_AMOUNT = Integer.parseInt(request
					.getParameter("LOAN_ADVANCE_AMOUNT"));
			int TOTAL_NO_INSTALMENTS = Integer.parseInt(request
					.getParameter("TOTAL_NO_INSTALMENTS"));
			int AMT_RECOVD_UPTO_PRV_MONTH = Integer.parseInt(request
					.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
			int AMT_TOBE_RECOVD_DUR_MONTH = Integer.parseInt(request
					.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
			int AMT_RECOVD_DUR_MONTH = Integer.parseInt(request
					.getParameter("AMT_RECOVD_DUR_MONTH"));
			int BAL_TO_BE_RECOVERED = Integer.parseInt(request
					.getParameter("BAL_TO_BE_RECOVERED"));
			int CURRENT_INST_NO = Integer.parseInt(request
					.getParameter("CURRENT_INST_NO"));
			String HBA_TYPE = request.getParameter("HBA_TYPE");
			int ACC_HEAD_CODE = Integer.parseInt(request
					.getParameter("ACC_HEAD_CODE"));
			int REG_SUBS_AMT = Integer.parseInt(request
					.getParameter("REG_SUBS_AMT"));
			int ARR_SUBS_AMT = Integer.parseInt(request
					.getParameter("ARR_SUBS_AMT"));
			int ARR_SUBS_INST_NO = Integer.parseInt(request
					.getParameter("ARR_SUBS_INST_NO"));
			int ARR_SUBS_TOT_INST = Integer.parseInt(request
					.getParameter("ARR_SUBS_TOT_INST"));
			int REFUND_AMOUNT = Integer.parseInt(request
					.getParameter("REFUND_AMOUNT"));
			int REFUND_INST_NO = Integer.parseInt(request
					.getParameter("REFUND_INST_NO"));
			int REFUND_TOT_INST = Integer.parseInt(request
					.getParameter("REFUND_TOT_INST"));
			int GPF_IMP_1PERC_DA = Integer.parseInt(request
					.getParameter("GPF_IMP_1PERC_DA"));
			int REL_YEAR = Integer.parseInt(request.getParameter("REL_YEAR"));
			int REL_MONTH = Integer.parseInt(request.getParameter("REL_MONTH"));
			int EFFECTIVE_FROM_YEAR = Integer.parseInt(request
					.getParameter("EFFECTIVE_FROM_YEAR"));
			int EFFECTIVE_FROM_MONTH = Integer.parseInt(request
					.getParameter("EFFECTIVE_FROM_MONTH"));
			int BAL_INST_NO1 = Integer.parseInt(request
					.getParameter("BAL_INST_NO1"));
			int BAL_INST_REC_AMT1 = Integer.parseInt(request
					.getParameter("BAL_INST_REC_AMT1"));
			int BAL_INST_NO2 = Integer.parseInt(request
					.getParameter("BAL_INST_NO2"));
			int BAL_INST_REC_AMT2 = Integer.parseInt(request
					.getParameter("BAL_INST_REC_AMT2"));
			String PLI_ACCT_NO = request.getParameter("PLI_ACCT_NO");
			String LIC_POLICY_NO = request.getParameter("LIC_POLICY_NO");
			String REMARKS = request.getParameter("REMARKS");
			String BRANCH = request.getParameter("BRANCH");
			// String flow_id=request.getParameter("flow_id");

			int SANCTION_AMT = Integer.parseInt(request
					.getParameter("SANCTION_AMT"));
			String IS_RECOVERY_EFFECTED = request
					.getParameter("IS_RECOVERY_EFFECTED");
			String PAY_ELEMENT_CAPTION = request
					.getParameter("PAY_ELEMENT_CAPTION");
			String PAY_ELEMENT_CAPTION_SHORT = request
					.getParameter("PAY_ELEMENT_CAPTION_SHORT");
			System.out.println(PAY_ELEMENT_CAPTION);
			System.out.println(PAY_ELEMENT_CAPTION_SHORT);
			String INSTN_OLD_DESC = "";

			String REF_DOC_NO = "";
			String INSTN_CATEGORY_CODE = "";
			String INSTN_ID = "";
			String INSTN_OLD_CODE = "";
			int INSTN_BRANCH_ID = 0;
			// String FLAG=request.getParameter("flag");

			if (PAY_ELEMENT_ID.equalsIgnoreCase("D06")) {
				ARR_SUBS_TOT_INST = TOTAL_NO_INSTALMENTS;
				ARR_SUBS_INST_NO = CURRENT_INST_NO;
				ARR_SUBS_AMT = AMT_RECOVD_DUR_MONTH;
			}

			if (PAY_ELEMENT_ID.equalsIgnoreCase("D02")) {
				REG_SUBS_AMT = AMT_RECOVD_DUR_MONTH;
			}

			if (PAY_ELEMENT_ID.equalsIgnoreCase("D01")) {
				AMT_RECOVD_DUR_MONTH = REG_SUBS_AMT;
			}

			if (command.equalsIgnoreCase("add")) {
				cnt = 0;
				System.out.println("ADD");
				xml = xml + "<command>add</command>";
				try {
					String CR = "CR";

					ps = con.prepareStatement("delete from HRM_PAY_EMP_RECOVERY_TRN WHERE SALARY_PROCESS_ID    =? "
							+ "AND EMPLOYEE_ID            =? "
							+ "AND SALARY_YEAR            =? "
							+ "AND SALARY_MONTH            =? " +

							"AND PAY_ELEMENT_ID         =? ");
					ps.setInt(1, SALARY_PROCESS_ID);
					ps.setInt(2, EMPLOYEE_ID);
					ps.setInt(3, SALARY_YEAR);
					ps.setInt(4, SALARY_MONTH);
					ps.setString(5, PAY_ELEMENT_ID);
					System.out.println("Query Executed");

					cnt = ps.executeUpdate();

					ps = null;
					cnt = 0;

					System.out.println("Query Executed");
					ps = con.prepareStatement("INSERT "
							+ "INTO HRM_PAY_EMP_RECOVERY_TRN " + "  ( "
							+ "    ACCOUNTING_UNIT_ID, "
							+ "    ACCOUNTING_FOR_OFFICE_ID, "
							+ "    SALARY_YEAR, " + "    SALARY_MONTH, "
							+ "    SALARY_PROCESS_ID, "
							+ "    PAY_BILL_GROUP_ID, "
							+ "    PAY_BILL_SUBGROUP_ID, "
							+ "    EMPLOYEE_ID, " + "    PAY_ELEMENT_ID, "
							+ "    LOAN_ADVANCE_AMOUNT, "
							+ "    TOTAL_NO_INSTALMENTS, "
							+ "    AMT_RECOVD_UPTO_PRV_MONTH, "
							+ "    AMT_TOBE_RECOVD_DUR_MONTH, "
							+ "    AMT_RECOVD_DUR_MONTH, "
							+ "    BAL_TO_BE_RECOVERED, "
							+ "    CURRENT_INST_NO, " + "    HBA_TYPE, "
							+ "    ACC_HEAD_CODE, " + "    REG_SUBS_AMT, "
							+ "    ARR_SUBS_AMT, " + "    ARR_SUBS_INST_NO, "
							+ "    ARR_SUBS_TOT_INST, " + "    REFUND_AMOUNT, "
							+ "    REFUND_INST_NO, " + "    REFUND_TOT_INST, "
							+ "    GPF_IMP_1PERC_DA, " + "    REL_YEAR, "
							+ "    REL_MONTH, " + "    PLI_ACCT_NO, "
							+ "    LIC_POLICY_NO, "
							+ "    INSTN_CATEGORY_CODE, " + "    INSTN_ID, "
							+ "    INSTN_BRANCH_ID, " + "    INSTN_OLD_CODE, "
							+ "    INSTN_OLD_DESC, "
							+ "    UPDATED_BY_USER_ID, " + "    UPDATED_DATE, "
							+ "    OFFICE_ID, " + "    PROCESS_FLOW_ID, "
							+ "    REMARKS, " + "    REF_DOC_NO, "
							+ "    REF_DOC_DATE, "
							+ "    EFFECTIVE_FROM_YEAR, "
							+ "    EFFECTIVE_FROM_MONTH, "
							+ "    BAL_INST_NO1, " + "    BAL_INST_REC_AMT1, "
							+ "    BAL_INST_NO2, " + "    BAL_INST_REC_AMT2, "
							+ "    BRANCH," + "	IS_RECOVERY_EFFECTED,"
							+ " 	SANCTION_AMT " + "  ) " + "  VALUES " + "  ( "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?," + "	 ?," + "	 ? )");

					ps.setInt(1, ACCOUNTING_UNIT_ID);
					ps.setInt(2, ACCOUNTING_FOR_OFFICE_ID);
					ps.setInt(3, SALARY_YEAR);
					ps.setInt(4, SALARY_MONTH);
					ps.setInt(5, SALARY_PROCESS_ID);
					ps.setString(6, PAY_BILL_GROUP_ID);
					ps.setString(7, PAY_BILL_SUBGROUP_ID);
					ps.setInt(8, EMPLOYEE_ID);
					ps.setString(9, PAY_ELEMENT_ID);
					ps.setInt(10, LOAN_ADVANCE_AMOUNT);
					ps.setInt(11, TOTAL_NO_INSTALMENTS);
					ps.setInt(12, AMT_RECOVD_UPTO_PRV_MONTH);
					ps.setInt(13, AMT_TOBE_RECOVD_DUR_MONTH);
					ps.setInt(14, AMT_RECOVD_DUR_MONTH);
					ps.setInt(15, BAL_TO_BE_RECOVERED);
					ps.setInt(16, CURRENT_INST_NO);
					ps.setString(17, HBA_TYPE);
					ps.setInt(18, ACC_HEAD_CODE);
					ps.setInt(19, REG_SUBS_AMT);
					ps.setInt(20, ARR_SUBS_AMT);
					ps.setInt(21, ARR_SUBS_INST_NO);
					ps.setInt(22, ARR_SUBS_TOT_INST);
					ps.setInt(23, REFUND_AMOUNT);
					ps.setInt(24, REFUND_INST_NO);
					ps.setInt(25, REFUND_TOT_INST);
					ps.setInt(26, GPF_IMP_1PERC_DA);
					ps.setInt(27, REL_YEAR);
					ps.setInt(28, REL_MONTH);
					ps.setString(29, PLI_ACCT_NO);
					ps.setString(30, LIC_POLICY_NO);
					ps.setString(31, INSTN_CATEGORY_CODE);
					ps.setString(32, INSTN_ID);
					ps.setInt(33, INSTN_BRANCH_ID);
					ps.setString(34, INSTN_OLD_CODE);
					ps.setString(35, INSTN_OLD_DESC);
					ps.setString(36, userid);
					ps.setTimestamp(37, ts);
					ps.setInt(38, OFFICE_ID);
					ps.setString(39, "CR");

					ps.setString(40, REMARKS);
					ps.setString(41, REF_DOC_NO);
					ps.setTimestamp(42, ts);
					ps.setInt(43, EFFECTIVE_FROM_YEAR);
					ps.setInt(44, EFFECTIVE_FROM_MONTH);
					ps.setInt(45, BAL_INST_NO1);
					ps.setInt(46, BAL_INST_REC_AMT1);
					ps.setInt(47, BAL_INST_NO2);
					ps.setInt(48, BAL_INST_REC_AMT2);
					ps.setString(49, BRANCH);
					ps.setString(50, "Y");
					ps.setInt(51, SANCTION_AMT);

					// System.out.println("Query Executed");

					cnt = ps.executeUpdate();

					String sql = "select EMPLOYEE_ID from HRM_PAY_ELIGIBLE_DEDUCTIONS where Employee_id=? and SALARY_YEAR=? and SALARY_MONTH=? and PAY_ELEMENT_ID=?";
					ps = con.prepareStatement(sql);
					ps.setInt(1, EMPLOYEE_ID);
					ps.setInt(2, SALARY_YEAR);
					ps.setInt(3, SALARY_MONTH);
					ps.setString(4, PAY_ELEMENT_ID);
					System.out.println("PAY_ELEMENT_ID===>" + PAY_ELEMENT_ID);
					result = ps.executeQuery();

					if (!result.next()) {
						// System.out.println("Inside If---------->");

						sql = "INSERT " + "INTO HRM_PAY_ELIGIBLE_DEDUCTIONS "
								+ "  ( " + "    EMPLOYEE_ID, "
								+ "    SALARY_YEAR, " + "    SALARY_MONTH, "
								+ "    ATTENDANCE_BREAKUP_SLNO, "
								+ "    PAY_ELEMENT_ID, "
								+ "    PAY_ELEMENT_VALUE, "
								+ "    UPDATED_BY_USER_ID, "
								+ "    UPDATED_DATE, "
								+ "    PROCESS_FLOW_ID, "
								+ "    ASSOCIATED_BILL_TYPE, "
								+ "    TOTAL_NO_OF_INSTALMENTS, "
								+ "    CURRENT_INST_NO, "
								+ "    BAL_INST_NO1, "
								+ "    BAL_INST_REC_AMT1, "
								+ "    BAL_INST_NO2, "
								+ "    BAL_INST_REC_AMT2 " + "  ) "
								+ "  VALUES " + "  ( " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
								+ "    ?, " + "    now(), " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ? " + "  )";
						ps = con.prepareStatement(sql);
						ps.setInt(1, EMPLOYEE_ID);
						ps.setInt(2, SALARY_YEAR);
						ps.setInt(3, SALARY_MONTH);
						ps.setInt(4, 1);
						ps.setString(5, PAY_ELEMENT_ID);
						ps.setInt(6, AMT_RECOVD_DUR_MONTH);
						ps.setString(7, userid);
						ps.setString(8, "CR");
						ps.setString(9, "SUP");
						ps.setInt(10, TOTAL_NO_INSTALMENTS);
						ps.setInt(11, CURRENT_INST_NO);
						ps.setInt(12, BAL_INST_NO1);
						ps.setInt(13, BAL_INST_REC_AMT1);
						ps.setInt(14, BAL_INST_NO2);
						ps.setInt(15, BAL_INST_REC_AMT2);
						cnt = ps.executeUpdate();
					}

					else {
						// System.out.println("Inside Else---------->");
						sql = " UPDATE HRM_PAY_ELIGIBLE_DEDUCTIONS "
								+ " SET TOTAL_NO_OF_INSTALMENTS = ?, "
								+ "  CURRENT_INST_NO           = ?, "
								+ "  BAL_INST_NO1              = ?, "
								+ "  BAL_INST_REC_AMT1         = ?, "
								+ "  BAL_INST_NO2              = ?, "
								+ "  BAL_INST_REC_AMT2         = ?, "
								+ "  PAY_ELEMENT_VALUE         = ?, "
								+ "  UPDATED_BY_USER_ID        = ?, "
								+ "  UPDATED_DATE               = now(), "
								+ "  PROCESS_FLOW_ID           = ?, "
								+ "  ASSOCIATED_BILL_TYPE      =  ? "
								+ " WHERE EMPLOYEE_ID           = ? "
								+ " AND SALARY_YEAR             = ? "
								+ " AND SALARY_MONTH            = ? "
								+ " AND PAY_ELEMENT_ID          = ?";

						ps = con.prepareStatement(sql);
						ps.setInt(1, TOTAL_NO_INSTALMENTS);
						ps.setInt(2, CURRENT_INST_NO);
						ps.setInt(3, BAL_INST_NO1);
						ps.setInt(4, BAL_INST_REC_AMT1);
						ps.setInt(5, BAL_INST_NO2);
						ps.setInt(6, BAL_INST_REC_AMT2);
						ps.setInt(7, AMT_RECOVD_DUR_MONTH);
						ps.setString(8, userid);
						ps.setString(9, "CR");
						ps.setString(10, "SUP");
						ps.setInt(11, EMPLOYEE_ID);
						ps.setInt(12, SALARY_YEAR);
						ps.setInt(13, SALARY_MONTH);
						ps.setString(14, PAY_ELEMENT_ID);
						cnt = ps.executeUpdate();

					}

					if (SUB_TYPE.equalsIgnoreCase("MSD")) {
						pst = con
								.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_OFF_SPECIFIC_CAPTION where ACCOUNTING_UNIT_ID=? and SALARY_YEAR=? and SALARY_MONTH=? and PAY_ELEMENT_ID=? and PAY_BILL_GROUP_ID=? ");
						pst.setInt(1, ACCOUNTING_UNIT_ID);
						pst.setInt(2, SALARY_YEAR);
						pst.setInt(3, SALARY_MONTH);
						pst.setString(4, PAY_ELEMENT_ID);
						pst.setString(5, PAY_BILL_GROUP_ID);
						result = pst.executeQuery();
						if (result.next()) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, "
									+ "  PAY_ELEMENT_CAPTION_SHORT                             = ?, "
									+ "  Updated_By_User_Id                                    = ?, "
									+ "  Updated_Date                                          = now(), "
									+ "  Process_Flow_Id                                       = ? "
									+ "WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? "
									+ "AND SALARY_YEAR                                         = ? "
									+ "AND SALARY_MONTH                                        = ? "
									+ "AND Pay_Element_Id                                      = ? "
									+ "AND Pay_Bill_Group_Id                                   = ?");
							ps.setString(1, PAY_ELEMENT_CAPTION);
							ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
							ps.setString(3, userid);
							ps.setString(4, "CR");
							ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(6, SALARY_YEAR);
							ps.setInt(7, SALARY_MONTH);
							ps.setString(8, PAY_ELEMENT_ID);
							ps.setString(9, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();

						} else {

							ps = null;
							ps = con.prepareStatement("INSERT "
									+ "INTO HRM_PAY_OFF_SPECIFIC_CAPTION "
									+ "  ( " + "    ACCOUNTING_FOR_OFFICE_ID, "
									+ "    SALARY_YEAR, "
									+ "    SALARY_MONTH, "
									+ "    PAY_ELEMENT_ID, "
									+ "    PAY_ELEMENT_CAPTION, "
									+ "    PAY_ELEMENT_CAPTION_SHORT, "
									+ "    ACCOUNTING_UNIT_ID, "
									+ "    UPDATED_BY_USER_ID, "
									+ "    UPDATED_DATE, "
									+ "    PROCESS_FLOW_ID,"
									+ "PAY_BILL_GROUP_ID " + "  ) "
									+ "  VALUES " + "  ( " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    now(), "
									+ "    ? ," + "	?" + "  )");
							ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(2, SALARY_YEAR);
							ps.setInt(3, SALARY_MONTH);
							ps.setString(4, PAY_ELEMENT_ID);
							ps.setString(5, PAY_ELEMENT_CAPTION);
							ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
							ps.setInt(7, ACCOUNTING_UNIT_ID);
							ps.setString(8, userid);
							ps.setString(9, "CR");
							ps.setString(10, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();
						}
					}

					System.out.println(cnt);
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";

				} catch (Exception e) {
					xml = xml + "<flag>failure</flag>";
					System.out.println("ERROR " + e);
				}
			}
			if (command.equalsIgnoreCase("update")) {
				cnt = 0;
				System.out.println("update");
				xml = xml + "<command>update</command>";
				try {

					ps = con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN "
							+ "SET LOAN_ADVANCE_AMOUNT    =?, "
							+ "  TOTAL_NO_INSTALMENTS     =?, "
							+ "  AMT_RECOVD_UPTO_PRV_MONTH=?, "
							+ "  AMT_TOBE_RECOVD_DUR_MONTH=?, "
							+ "  AMT_RECOVD_DUR_MONTH     =?, "
							+ "  BAL_TO_BE_RECOVERED      =?, "
							+ "  CURRENT_INST_NO          =?, "
							+ "  HBA_TYPE                 =?, "
							+ "  ACC_HEAD_CODE            =?, "
							+ "  REG_SUBS_AMT             =?, "
							+ "  ARR_SUBS_AMT             =?, "
							+ "  ARR_SUBS_INST_NO         =?, "
							+ "  ARR_SUBS_TOT_INST        =?, "
							+ "  REFUND_AMOUNT            =?, "
							+ "  REFUND_INST_NO           =?, "
							+ "  REFUND_TOT_INST          =?, "
							+ "  GPF_IMP_1PERC_DA         =?, "
							+ "  REL_YEAR                 =?, "
							+ "  REL_MONTH                =?, "
							+ "  PLI_ACCT_NO              =?, "
							+ "  LIC_POLICY_NO            =?, "
							+ "  INSTN_CATEGORY_CODE      =?, "
							+ "  INSTN_ID                 =?, "
							+ "  INSTN_BRANCH_ID          =?, "
							+ "  INSTN_OLD_CODE           =?, "
							+ "  INSTN_OLD_DESC           =?, "
							+ "  UPDATED_BY_USER_ID       =?, "
							+ "  UPDATED_DATE             =?, "
							+ "  OFFICE_ID                =?, "
							+ "  PROCESS_FLOW_ID          =?, "
							+ "  REMARKS                  =?, "
							+ "  REF_DOC_NO               =?, "
							+ "  REF_DOC_DATE             =?, "
							+ "  EFFECTIVE_FROM_YEAR      =?, "
							+ "  EFFECTIVE_FROM_MONTH     =?, "
							+ "  BAL_INST_NO1             =?, "
							+ "  BAL_INST_REC_AMT1        =?, "
							+ "  BAL_INST_NO2             =?, "
							+ "  BAL_INST_REC_AMT2        =?, "
							+ "  BRANCH                   =?, "
							+ "  IS_RECOVERY_EFFECTED     =?, "
							+ "  SANCTION_AMT             =? "
							+ "WHERE SALARY_PROCESS_ID    =? "
							+ "AND EMPLOYEE_ID            =? "
							+ "AND PAY_ELEMENT_ID         =? ");

					ps.setInt(1, LOAN_ADVANCE_AMOUNT);
					ps.setInt(2, TOTAL_NO_INSTALMENTS);
					ps.setInt(3, AMT_RECOVD_UPTO_PRV_MONTH);
					ps.setInt(4, AMT_TOBE_RECOVD_DUR_MONTH);
					ps.setInt(5, AMT_RECOVD_DUR_MONTH);
					ps.setInt(6, BAL_TO_BE_RECOVERED);
					ps.setInt(7, CURRENT_INST_NO);
					ps.setString(8, HBA_TYPE);
					ps.setInt(9, ACC_HEAD_CODE);
					ps.setInt(10, REG_SUBS_AMT);
					ps.setInt(11, ARR_SUBS_AMT);
					ps.setInt(12, ARR_SUBS_INST_NO);
					ps.setInt(13, ARR_SUBS_TOT_INST);
					ps.setInt(14, REFUND_AMOUNT);
					ps.setInt(15, REFUND_INST_NO);
					ps.setInt(16, REFUND_TOT_INST);
					ps.setInt(17, GPF_IMP_1PERC_DA);
					ps.setInt(18, REL_YEAR);
					ps.setInt(19, REL_MONTH);
					ps.setString(20, PLI_ACCT_NO);
					ps.setString(21, LIC_POLICY_NO);
					ps.setString(22, INSTN_CATEGORY_CODE);
					ps.setString(23, INSTN_ID);
					ps.setInt(24, INSTN_BRANCH_ID);
					ps.setString(25, INSTN_OLD_CODE);
					ps.setString(26, INSTN_OLD_DESC);
					ps.setString(27, userid);
					ps.setTimestamp(28, ts);
					ps.setInt(29, OFFICE_ID);
					ps.setString(30, "CR");

					ps.setString(31, REMARKS);
					ps.setString(32, REF_DOC_NO);
					ps.setTimestamp(33, ts);
					ps.setInt(34, EFFECTIVE_FROM_YEAR);
					ps.setInt(35, EFFECTIVE_FROM_MONTH);
					ps.setInt(36, BAL_INST_NO1);
					ps.setInt(37, BAL_INST_REC_AMT1);
					ps.setInt(38, BAL_INST_NO2);
					ps.setInt(39, BAL_INST_REC_AMT2);
					ps.setString(40, BRANCH);
					ps.setString(41, "Y");
					ps.setInt(42, SANCTION_AMT);
					ps.setInt(43, SALARY_PROCESS_ID);
					ps.setInt(44, EMPLOYEE_ID);
					ps.setString(45, PAY_ELEMENT_ID);
					System.out.println("Query Executed");

					cnt = ps.executeUpdate();

					String sql = "select EMPLOYEE_ID from HRM_PAY_ELIGIBLE_DEDUCTIONS where Employee_id=? and SALARY_YEAR=? and SALARY_MONTH=? and PAY_ELEMENT_ID=?";
					ps = con.prepareStatement(sql);
					ps.setInt(1, EMPLOYEE_ID);
					ps.setInt(2, SALARY_YEAR);
					ps.setInt(3, SALARY_MONTH);
					ps.setString(4, PAY_ELEMENT_ID);
					// System.out.println("PAY_ELEMENT_ID===>"+PAY_ELEMENT_ID);
					result = ps.executeQuery();

					if (!result.next()) {
						System.out.println("Inside If---------->");
						sql = "INSERT " + "INTO HRM_PAY_ELIGIBLE_DEDUCTIONS "
								+ "  ( " + "    EMPLOYEE_ID, "
								+ "    SALARY_YEAR, " + "    SALARY_MONTH, "
								+ "    ATTENDANCE_BREAKUP_SLNO, "
								+ "    PAY_ELEMENT_ID, "
								+ "    PAY_ELEMENT_VALUE, "
								+ "    UPDATED_BY_USER_ID, "
								+ "    UPDATED_DATE, "
								+ "    PROCESS_FLOW_ID, "
								+ "    ASSOCIATED_BILL_TYPE, "
								+ "    TOTAL_NO_OF_INSTALMENTS, "
								+ "    CURRENT_INST_NO, "
								+ "    BAL_INST_NO1, "
								+ "    BAL_INST_REC_AMT1, "
								+ "    BAL_INST_NO2, "
								+ "    BAL_INST_REC_AMT2 " + "  ) "
								+ "  VALUES " + "  ( " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
								+ "    ?, " + "    now(), " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ? " + "  )";
						ps = con.prepareStatement(sql);
						ps.setInt(1, EMPLOYEE_ID);
						ps.setInt(2, SALARY_YEAR);
						ps.setInt(3, SALARY_MONTH);
						ps.setInt(4, 1);
						ps.setString(5, PAY_ELEMENT_ID);
						ps.setInt(6, AMT_RECOVD_DUR_MONTH);
						ps.setString(7, userid);
						ps.setString(8, "CR");
						ps.setString(9, "SUP");
						ps.setInt(10, TOTAL_NO_INSTALMENTS);
						ps.setInt(11, CURRENT_INST_NO);
						ps.setInt(12, BAL_INST_NO1);
						ps.setInt(13, BAL_INST_REC_AMT1);
						ps.setInt(14, BAL_INST_NO2);
						ps.setInt(15, BAL_INST_REC_AMT2);
						cnt = ps.executeUpdate();
					}

					else {
						// System.out.println("Inside Else---------->");

						sql = " UPDATE HRM_PAY_ELIGIBLE_DEDUCTIONS "
								+ " SET TOTAL_NO_OF_INSTALMENTS = ?, "
								+ "  CURRENT_INST_NO           = ?, "
								+ "  BAL_INST_NO1              = ?, "
								+ "  BAL_INST_REC_AMT1         = ?, "
								+ "  BAL_INST_NO2              = ?, "
								+ "  BAL_INST_REC_AMT2         = ?, "
								+ "  PAY_ELEMENT_VALUE         = ?, "
								+ "  UPDATED_BY_USER_ID        = ?, "
								+ "  UPDATED_DATE               = now(), "
								+ "  PROCESS_FLOW_ID           = ?, "
								+ "  ASSOCIATED_BILL_TYPE      =  ? "
								+ " WHERE EMPLOYEE_ID           = ? "
								+ " AND SALARY_YEAR             = ? "
								+ " AND SALARY_MONTH            = ? "
								+ " AND PAY_ELEMENT_ID          = ?";

						ps = con.prepareStatement(sql);
						ps.setInt(1, TOTAL_NO_INSTALMENTS);
						ps.setInt(2, CURRENT_INST_NO);
						ps.setInt(3, BAL_INST_NO1);
						ps.setInt(4, BAL_INST_REC_AMT1);
						ps.setInt(5, BAL_INST_NO2);
						ps.setInt(6, BAL_INST_REC_AMT2);
						ps.setInt(7, AMT_RECOVD_DUR_MONTH);
						ps.setString(8, userid);
						ps.setString(9, "CR");
						ps.setString(10, "SUP");
						ps.setInt(11, EMPLOYEE_ID);
						ps.setInt(12, SALARY_YEAR);
						ps.setInt(13, SALARY_MONTH);
						ps.setString(14, PAY_ELEMENT_ID);
						cnt = ps.executeUpdate();

					}

					if (SUB_TYPE.equalsIgnoreCase("MSD")) {
						pst = con
								.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_OFF_SPECIFIC_CAPTION where ACCOUNTING_UNIT_ID=? and SALARY_YEAR=? and SALARY_MONTH=? and PAY_ELEMENT_ID=? and PAY_BILL_GROUP_ID=? ");
						pst.setInt(1, ACCOUNTING_UNIT_ID);
						pst.setInt(2, SALARY_YEAR);
						pst.setInt(3, SALARY_MONTH);
						pst.setString(4, PAY_ELEMENT_ID);
						pst.setString(5, PAY_BILL_GROUP_ID);
						result = pst.executeQuery();
						if (result.next()) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, "
									+ "  PAY_ELEMENT_CAPTION_SHORT                             = ?, "
									+ "  Updated_By_User_Id                                    = ?, "
									+ "  Updated_Date                                          = now(), "
									+ "  Process_Flow_Id                                       = ? "
									+ "WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? "
									+ "AND SALARY_YEAR                                         = ? "
									+ "AND SALARY_MONTH                                        = ? "
									+ "AND Pay_Element_Id                                      = ? "
									+ "AND Pay_Bill_Group_Id                                   = ?");
							ps.setString(1, PAY_ELEMENT_CAPTION);
							ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
							ps.setString(3, userid);
							ps.setString(4, "CR");
							ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(6, SALARY_YEAR);
							ps.setInt(7, SALARY_MONTH);
							ps.setString(8, PAY_ELEMENT_ID);
							ps.setString(9, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();

						} else {

							ps = null;
							ps = con.prepareStatement("INSERT "
									+ "INTO HRM_PAY_OFF_SPECIFIC_CAPTION "
									+ "  ( " + "    ACCOUNTING_FOR_OFFICE_ID, "
									+ "    SALARY_YEAR, "
									+ "    SALARY_MONTH, "
									+ "    PAY_ELEMENT_ID, "
									+ "    PAY_ELEMENT_CAPTION, "
									+ "    PAY_ELEMENT_CAPTION_SHORT, "
									+ "    ACCOUNTING_UNIT_ID, "
									+ "    UPDATED_BY_USER_ID, "
									+ "    UPDATED_DATE, "
									+ "    PROCESS_FLOW_ID,"
									+ "PAY_BILL_GROUP_ID " + "  ) "
									+ "  VALUES " + "  ( " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    now(), "
									+ "    ? ," + "	?" + "  )");
							ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(2, SALARY_YEAR);
							ps.setInt(3, SALARY_MONTH);
							ps.setString(4, PAY_ELEMENT_ID);
							ps.setString(5, PAY_ELEMENT_CAPTION);
							ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
							ps.setInt(7, ACCOUNTING_UNIT_ID);
							ps.setString(8, userid);
							ps.setString(9, "CR");
							ps.setString(10, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();
						}
					}

					System.out.println(cnt);
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {
					xml = xml + "<flag>failure</flag>";
					System.out.println("ERROR " + e);
				}
			}

			if (command.equalsIgnoreCase("validate")) {
				cnt = 0;
				System.out.println("validate");
				xml = xml + "<command>validate</command>";
				try {

					ps = con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN "
							+ "SET LOAN_ADVANCE_AMOUNT    =?, "
							+ "  TOTAL_NO_INSTALMENTS     =?, "
							+ "  AMT_RECOVD_UPTO_PRV_MONTH=?, "
							+ "  AMT_TOBE_RECOVD_DUR_MONTH=?, "
							+ "  AMT_RECOVD_DUR_MONTH     =?, "
							+ "  BAL_TO_BE_RECOVERED      =?, "
							+ "  CURRENT_INST_NO          =?, "
							+ "  HBA_TYPE                 =?, "
							+ "  ACC_HEAD_CODE            =?, "
							+ "  REG_SUBS_AMT             =?, "
							+ "  ARR_SUBS_AMT             =?, "
							+ "  ARR_SUBS_INST_NO         =?, "
							+ "  ARR_SUBS_TOT_INST        =?, "
							+ "  REFUND_AMOUNT            =?, "
							+ "  REFUND_INST_NO           =?, "
							+ "  REFUND_TOT_INST          =?, "
							+ "  GPF_IMP_1PERC_DA         =?, "
							+ "  REL_YEAR                 =?, "
							+ "  REL_MONTH                =?, "
							+ "  PLI_ACCT_NO              =?, "
							+ "  LIC_POLICY_NO            =?, "
							+ "  INSTN_CATEGORY_CODE      =?, "
							+ "  INSTN_ID                 =?, "
							+ "  INSTN_BRANCH_ID          =?, "
							+ "  INSTN_OLD_CODE           =?, "
							+ "  INSTN_OLD_DESC           =?, "
							+ "  UPDATED_BY_USER_ID       =?, "
							+ "  UPDATED_DATE             =?, "
							+ "  OFFICE_ID                =?, "
							+ "  PROCESS_FLOW_ID          =?, "
							+ "  REMARKS                  =?, "
							+ "  REF_DOC_NO               =?, "
							+ "  REF_DOC_DATE             =?, "
							+ "  EFFECTIVE_FROM_YEAR      =?, "
							+ "  EFFECTIVE_FROM_MONTH     =?, "
							+ "  BAL_INST_NO1             =?, "
							+ "  BAL_INST_REC_AMT1        =?, "
							+ "  BAL_INST_NO2             =?, "
							+ "  BAL_INST_REC_AMT2        =?, "
							+ "  BRANCH                   =?, "
							+ "  IS_RECOVERY_EFFECTED     =?, "
							+ "  SANCTION_AMT             =? "
							+ "WHERE SALARY_PROCESS_ID    =? "
							+ "AND EMPLOYEE_ID            =? "
							+ "AND PAY_ELEMENT_ID         =? ");

					ps.setInt(1, LOAN_ADVANCE_AMOUNT);
					ps.setInt(2, TOTAL_NO_INSTALMENTS);
					ps.setInt(3, AMT_RECOVD_UPTO_PRV_MONTH);
					ps.setInt(4, AMT_TOBE_RECOVD_DUR_MONTH);
					ps.setInt(5, AMT_RECOVD_DUR_MONTH);
					ps.setInt(6, BAL_TO_BE_RECOVERED);
					ps.setInt(7, CURRENT_INST_NO);
					ps.setString(8, HBA_TYPE);
					ps.setInt(9, ACC_HEAD_CODE);
					ps.setInt(10, REG_SUBS_AMT);
					ps.setInt(11, ARR_SUBS_AMT);
					ps.setInt(12, ARR_SUBS_INST_NO);
					ps.setInt(13, ARR_SUBS_TOT_INST);
					ps.setInt(14, REFUND_AMOUNT);
					ps.setInt(15, REFUND_INST_NO);
					ps.setInt(16, REFUND_TOT_INST);
					ps.setInt(17, GPF_IMP_1PERC_DA);
					ps.setInt(18, REL_YEAR);
					ps.setInt(19, REL_MONTH);
					ps.setString(20, PLI_ACCT_NO);
					ps.setString(21, LIC_POLICY_NO);
					ps.setString(22, INSTN_CATEGORY_CODE);
					ps.setString(23, INSTN_ID);
					ps.setInt(24, INSTN_BRANCH_ID);
					ps.setString(25, INSTN_OLD_CODE);
					ps.setString(26, INSTN_OLD_DESC);
					ps.setString(27, userid);
					ps.setTimestamp(28, ts);
					ps.setInt(29, OFFICE_ID);
					ps.setString(30, "FR");

					ps.setString(31, REMARKS);
					ps.setString(32, REF_DOC_NO);
					ps.setTimestamp(33, ts);
					ps.setInt(34, EFFECTIVE_FROM_YEAR);
					ps.setInt(35, EFFECTIVE_FROM_MONTH);
					ps.setInt(36, BAL_INST_NO1);
					ps.setInt(37, BAL_INST_REC_AMT1);
					ps.setInt(38, BAL_INST_NO2);
					ps.setInt(39, BAL_INST_REC_AMT2);
					ps.setString(40, BRANCH);
					ps.setString(41, "Y");
					ps.setInt(42, SANCTION_AMT);
					ps.setInt(43, SALARY_PROCESS_ID);
					ps.setInt(44, EMPLOYEE_ID);
					ps.setString(45, PAY_ELEMENT_ID);
					System.out.println("Query Executed");

					cnt = ps.executeUpdate();

					if (SUB_TYPE.equalsIgnoreCase("MSD")) {
						pst = con
								.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_OFF_SPECIFIC_CAPTION where ACCOUNTING_UNIT_ID=? and SALARY_YEAR=? and SALARY_MONTH=? and PAY_ELEMENT_ID=? and PAY_BILL_GROUP_ID=? ");
						pst.setInt(1, ACCOUNTING_UNIT_ID);
						pst.setInt(2, SALARY_YEAR);
						pst.setInt(3, SALARY_MONTH);
						pst.setString(4, PAY_ELEMENT_ID);
						pst.setString(5, PAY_BILL_GROUP_ID);
						result = pst.executeQuery();
						if (result.next()) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, "
									+ "  PAY_ELEMENT_CAPTION_SHORT                             = ?, "
									+ "  Updated_By_User_Id                                    = ?, "
									+ "  Updated_Date                                          = now(), "
									+ "  Process_Flow_Id                                       = ? "
									+ "WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? "
									+ "AND SALARY_YEAR                                         = ? "
									+ "AND SALARY_MONTH                                        = ? "
									+ "AND Pay_Element_Id                                      = ? "
									+ "AND Pay_Bill_Group_Id                                   = ?");
							ps.setString(1, PAY_ELEMENT_CAPTION);
							ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
							ps.setString(3, userid);
							ps.setString(4, "FR");
							ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(6, SALARY_YEAR);
							ps.setInt(7, SALARY_MONTH);
							ps.setString(8, PAY_ELEMENT_ID);
							ps.setString(9, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();

						} else {

							ps = null;
							ps = con.prepareStatement("INSERT "
									+ "INTO HRM_PAY_OFF_SPECIFIC_CAPTION "
									+ "  ( " + "    ACCOUNTING_FOR_OFFICE_ID, "
									+ "    SALARY_YEAR, "
									+ "    SALARY_MONTH, "
									+ "    PAY_ELEMENT_ID, "
									+ "    PAY_ELEMENT_CAPTION, "
									+ "    PAY_ELEMENT_CAPTION_SHORT, "
									+ "    ACCOUNTING_UNIT_ID, "
									+ "    UPDATED_BY_USER_ID, "
									+ "    UPDATED_DATE, "
									+ "    PROCESS_FLOW_ID,"
									+ "PAY_BILL_GROUP_ID " + "  ) "
									+ "  VALUES " + "  ( " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    ?, " + "    ?, "
									+ "    ?, " + "    now(), "
									+ "    ? ," + "	?" + "  )");
							ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
							ps.setInt(2, SALARY_YEAR);
							ps.setInt(3, SALARY_MONTH);
							ps.setString(4, PAY_ELEMENT_ID);
							ps.setString(5, PAY_ELEMENT_CAPTION);
							ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
							ps.setInt(7, ACCOUNTING_UNIT_ID);
							ps.setString(8, userid);
							ps.setString(9, "FR");
							ps.setString(10, PAY_BILL_GROUP_ID);
							cnt = ps.executeUpdate();
						}
					}

					System.out.println(cnt);
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {
					xml = xml + "<flag>failure</flag>";
					System.out.println("ERROR " + e);
				}
			}
			if (command.equalsIgnoreCase("delete")) {
				System.out.println("delete");
				xml = xml + "<command>delete</command>";
				try {
					ps = con.prepareStatement("delete from HRM_PAY_EMP_RECOVERY_TRN  WHERE  SALARY_YEAR = ? "
							+ "AND SALARY_MONTH             = ? "
							+ "AND SALARY_PROCESS_ID        = ? "
							+ "AND PAY_BILL_GROUP_ID        = ? "
							+ "AND EMPLOYEE_ID              = ? "
							+ "AND PAY_ELEMENT_ID           = ?");
					ps.setInt(1, SALARY_YEAR);
					ps.setInt(2, SALARY_MONTH);
					ps.setInt(3, SALARY_PROCESS_ID);
					ps.setString(4, PAY_BILL_GROUP_ID);
					ps.setInt(5, EMPLOYEE_ID);
					ps.setString(6, PAY_ELEMENT_ID);
					cnt = ps.executeUpdate();
					
					String sql="Delete From Hrm_Pay_Eligible_Deductions Where Salary_Year=? And Salary_Month=? And Pay_Element_Id=? And Employee_Id=?";
					ps=con.prepareStatement(sql);
					ps.setInt(1, SALARY_YEAR);
					ps.setInt(2, SALARY_MONTH);
					ps.setString(3, PAY_ELEMENT_ID);
					ps.setInt(4, EMPLOYEE_ID);
					ps.executeUpdate();
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {
					xml = xml + "<flag>failure</flag>";
					System.out.println("ERROR " + e);
				}
			}

		} catch (Exception e) {
			xml = xml + "<flag>failure</flag>";
			System.out.println("ERROR : " + e);

		}
		xml = xml + "</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
	}
}
