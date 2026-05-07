package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class hrm_pay_emp_bonus_update
 */
public class hrm_pay_emp_bonus_update extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String xml = "";

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public hrm_pay_emp_bonus_update() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		ResultSet res = null;
		ResultSet res1 = null;
		ResultSet res2 = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		int cnt = 0;
		PrintWriter out = response.getWriter();

		try {

			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();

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
		System.out.println("welcome");

		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);
		String html = "";
		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/mm/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command = request.getParameter("command");

		System.out.println("welcome " + command);

		try {
			xml = "";
			if (command.equalsIgnoreCase("getEmpDetailsEmp")) {

				xml = "";

				xml = "<response>";
				System.out.println("Enter into getEmployee");
				xml = xml + "<command>getEmpDetailsEmp</command>";
				int syear=0;
				syear=Integer.parseInt(request.getParameter("syear"));
				
				int off_id = Integer.parseInt(request
						.getParameter("acc_off_id"));

				String group_id = request.getParameter("pay_group_id");
				int pay_process_id = Integer.parseInt(request
						.getParameter("pay_process_id"));
				int empID = Integer.parseInt(request.getParameter("empID"));

				// System.out.println(group_id);
				try {
					ps = con.prepareStatement("SELECT MST.EMPLOYEE_ID, "
							+ "  EMPLOYEE_NAME, "
							+ "  DESIGNATION, "
							+ "  BASIC_PAY, "
							+ "  DA_RATE, "
							+ "  (BASIC_PAY * DA_RATE/100) AS DA_AMOUNT, "
							+ "  SANC_PROC_NO, "
							+ "  SAN_PROC_DATE, "
							+ "  DECODE(IS_BONUS_EFFECTED,NULL,'Y',IS_BONUS_EFFECTED) AS IS_BONUS_EFFECTED, "
							+ "   hrm_pay_calc_maxbonus_amt(" +syear+" )          AS BONUS_AMOUNT , "
							+ "  GRADEPAY "
							+ "FROM "
							+ "  (SELECT DISTINCT EMPLOYEE_ID AS EMPLOYEE_ID "
							+ "FROM "
							+ "  (SELECT EMPLOYEE_ID "
							+ "  FROM HRM_PAY_BILL_GROUP_EMP_LINK "
							+ "  WHERE ACCOUNTING_FOR_OFFICE_ID=? "
							+ "  AND PAY_BILL_GROUP_ID         =? "
							+ "  AND employee_id               =? "
							+ "  UNION "
							+ "  SELECT EMPLOYEE_ID "
							+ "  FROM HRM_PAY_DETACHED_EMP_MST "
							+ "  WHERE DETACHMENT_ID = "
							+ "    (SELECT MAX(DETACHMENT_ID) FROM HRM_PAY_DETACHED_EMP_MST WHERE employee_id=? "
							+ "    ) "
							+ "  AND OFFICE_ID        =? "
							+ "  AND PAY_BILL_GROUP_ID=? "
							+ "  ))mst "
							+ "LEFT OUTER JOIN "
							+ "  (SELECT EMPLOYEE_ID, "
							+ "    EMPLOYEE_NAME "
							+ "    || ' . ' "
							+ "    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, "
							+ "    DESIGNATION "
							+ "  FROM VIEW_EMPLOYEE2 "
							+ "  )EMP "
							+ "ON EMP.EMPLOYEE_ID=MST.EMPLOYEE_ID "
							+ "JOIN "
							+ "  (SELECT EMPLOYEE_ID, "
							+ "    BASIC_PAY, "
							+ "    GRADE_PAY_ID "
							+ "  FROM HRM_PAY_EMP_PAYFIX_MST "
							+ "  WHERE PAY_FIXATION_ID IN "
							+ "    (SELECT PAY_FIXATION_ID "
							+ "    FROM "
							+ "      (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID, "
							+ "        EMPLOYEE_ID "
							+ "      FROM HRM_PAY_EMP_PAYFIX_MST "
							+ "      GROUP BY EMPLOYEE_ID "
							+ "      )A "
							+ "    ) "
							+ "  )PAY "
							+ "ON PAY.EMPLOYEE_ID=MST.EMPLOYEE_ID "
							+ "LEFT OUTER JOIN "
							+ "  (SELECT GRADEPAY_CODE,GRADEPAY FROM HRM_PAY_GRADEPAY_MST "
							+ "  )GP "
							+ "ON GP.GRADEPAY_CODE=PAY.GRADE_PAY_ID "
							+ "LEFT OUTER JOIN "
							+ "  (SELECT DA_RATE "
							+ "  FROM HRM_PAY_DA_RATE_MST "
							+ "  WHERE DA_RATE_SLNO = "
							+ "    (SELECT MAX(DA_RATE_SLNO) FROM HRM_PAY_DA_RATE_MST "
							+ "    ) "
							+ "  )DA "
							+ "ON 1=1 "
							+ "LEFT OUTER JOIN "
							+ "  (SELECT EMPLOYEE_ID, "
							+ "    SANC_PROC_NO, "
							+ "    TO_CHAR(SAN_PROC_DATE,'DD/MM/YYYY') AS SAN_PROC_DATE, "
							+ "    IS_BONUS_EFFECTED, " + "    BONUS_AMOUNT "
							+ "  FROM HRM_PAY_EMP_BONUS_SANC_TRN "
							+ "  WHERE PAY_PROCESS_ID=? " + "  )BON "
							+ "ON BON.EMPLOYEE_ID=MST.EMPLOYEE_ID "
							+ "ORDER BY EMPLOYEE_ID");

					ps.setInt(1, off_id);
					ps.setString(2, group_id);
					ps.setInt(3, empID);
					ps.setInt(4, empID);
					ps.setInt(5, off_id);
					ps.setString(6, group_id);
					
					ps.setInt(7, pay_process_id);

					res = ps.executeQuery();
					while (res.next()) {
						xml = xml + "<count>";
						xml = xml + "<EMPLOYEE_ID>" + res.getInt("EMPLOYEE_ID")
								+ "</EMPLOYEE_ID>";
						xml = xml + "<EMPLOYEE_NAME>"
								+ res.getString("EMPLOYEE_NAME")
								+ "</EMPLOYEE_NAME>";
						xml = xml + "<DESIGNATION>"
								+ res.getString("DESIGNATION")
								+ "</DESIGNATION>";
						xml = xml + "<BASIC_PAY>" + res.getInt("BASIC_PAY")
								+ "</BASIC_PAY>";
						xml = xml + "<DA_AMOUNT>" + res.getInt("DA_AMOUNT")
								+ "</DA_AMOUNT>";

						xml = xml + "<SANC_PROC_NO>"
								+ res.getString("SANC_PROC_NO")
								+ "</SANC_PROC_NO>";
						xml = xml + "<SAN_PROC_DATE>"
								+ res.getString("SAN_PROC_DATE")
								+ "</SAN_PROC_DATE>";
						xml = xml + "<IS_BONUS_EFFECTED>"
								+ res.getString("IS_BONUS_EFFECTED")
								+ "</IS_BONUS_EFFECTED>";
						xml = xml + "<BONUS_AMOUNT>"
								+ res.getInt("BONUS_AMOUNT")
								+ "</BONUS_AMOUNT>";
						xml = xml + "<GRADEPAY>" + res.getInt("GRADEPAY")
								+ "</GRADEPAY>";

						xml = xml + "</count>";
						cnt++;
					}
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {

					System.out.println("Exception " + e);

					xml = xml + "<flag>failure</flag>";
				}
				xml = xml + "</response>";
				ps.close();
				res.close();

			} else if (command.equalsIgnoreCase("getEmpDetails")) {
				xml = "";

				xml = "<response>";
				System.out.println("Enter into getEmployee");
				xml = xml + "<command>getEmpDetails</command>";

				int syear=0;
				syear=Integer.parseInt(request.getParameter("syear"));
				
				int off_id = Integer.parseInt(request
						.getParameter("acc_off_id"));

				String group_id = request.getParameter("pay_group_id");
				int pay_process_id = Integer.parseInt(request
						.getParameter("pay_process_id"));

				// System.out.println(group_id);
				try {
					ps = con.prepareStatement("SELECT MST.EMPLOYEE_ID, " +
							"  EMPLOYEE_NAME, " +
							"  DESIGNATION, " +
							"  BASIC_PAY, " +
							"  DA_RATE, " +
							"  (BASIC_PAY * DA_RATE/100) AS DA_AMOUNT, " +
							"  SANC_PROC_NO, " +
							"  SAN_PROC_DATE, " +
							"  DECODE(IS_BONUS_EFFECTED,NULL,'Y',IS_BONUS_EFFECTED) AS IS_BONUS_EFFECTED, " +
							"  hrm_pay_calc_maxbonus_amt("+ syear +")          AS BONUS_AMOUNT , " +
							"  GRADEPAY , " +
							"  DESIGNATION_ID " +
							"FROM " +
							"  (SELECT EMPLOYEE_ID " +
							"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
							"  WHERE ACCOUNTING_FOR_OFFICE_ID=? " +
							"  AND PAY_BILL_GROUP_ID         =? " +
							"  )mst " +
							"LEFT OUTER JOIN " +
							"  (SELECT EMPLOYEE_ID, " +
							"    EMPLOYEE_NAME " +
							"    || ' . ' " +
							"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
							"    DESIGNATION " +
							"  FROM VIEW_EMPLOYEE2 " +
							"  )EMP " +
							"ON EMP.EMPLOYEE_ID=MST.EMPLOYEE_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT EMPLOYEE_ID, " +
							"    BASIC_PAY, " +
							"    GRADE_PAY_ID , " +
							"    B.GRADEPAY " +
							"  FROM HRM_PAY_EMP_PAYFIX_MST A , " +
							"    HRM_PAY_GRADEPAY_MST B " +
							"  WHERE A.GRADE_PAY_ID =B.GRADEPAY_CODE " +
							"  AND PAY_FIXATION_ID IN " +
							"    (SELECT PAY_FIXATION_ID " +
							"    FROM " +
							"      (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID, " +
							"        EMPLOYEE_ID " +
							"      FROM HRM_PAY_EMP_PAYFIX_MST " +
							"      GROUP BY EMPLOYEE_ID " +
							"      )A " +
							"    ) " +
							"  )PAY " +
							"ON PAY.EMPLOYEE_ID=MST.EMPLOYEE_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT GRADEPAY_CODE,GRADEPAY FROM HRM_PAY_GRADEPAY_MST " +
							"  )GP " +
							"ON GP.GRADEPAY_CODE=PAY.GRADE_PAY_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT DA_RATE " +
							"  FROM HRM_PAY_DA_RATE_MST " +
							"  WHERE DA_RATE_SLNO = " +
							"    (SELECT MAX(DA_RATE_SLNO) FROM HRM_PAY_DA_RATE_MST " +
							"    ) " +
							"  )DA " +
							"ON 1=1 " +
							"LEFT OUTER JOIN " +
							"  (SELECT EMPLOYEE_ID, " +
							"    SANC_PROC_NO, " +
							"    TO_CHAR(SAN_PROC_DATE,'DD/MM/YYYY') AS SAN_PROC_DATE, " +
							"    IS_BONUS_EFFECTED, " +
							"    BONUS_AMOUNT " +
							"  FROM HRM_PAY_EMP_BONUS_SANC_TRN " +
							"  WHERE PAY_PROCESS_ID=? " +
							"  )BON " +
							"ON BON.EMPLOYEE_ID=MST.EMPLOYEE_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " +
							"  ) CUR " +
							"ON CUR.EMPLOYEE_ID =MST.EMPLOYEE_ID " +
							"WHERE GRADEPAY     <4400 " +
							"OR DESIGNATION_ID IN (48,51,52,53,54,55,56,57,58) " +
							"ORDER BY EMPLOYEE_ID");

					ps.setInt(1, off_id);
					ps.setString(2, group_id);
					ps.setInt(3, pay_process_id);

					res = ps.executeQuery();
					while (res.next()) {
						xml = xml + "<count>";
						xml = xml + "<EMPLOYEE_ID>" + res.getInt("EMPLOYEE_ID")
								+ "</EMPLOYEE_ID>";
						xml = xml + "<EMPLOYEE_NAME>"
								+ res.getString("EMPLOYEE_NAME")
								+ "</EMPLOYEE_NAME>";
						xml = xml + "<DESIGNATION>"
								+ res.getString("DESIGNATION")
								+ "</DESIGNATION>";
						xml = xml + "<BASIC_PAY>" + res.getInt("BASIC_PAY")
								+ "</BASIC_PAY>";
						xml = xml + "<DA_AMOUNT>" + res.getInt("DA_AMOUNT")
								+ "</DA_AMOUNT>";

						xml = xml + "<SANC_PROC_NO>"
								+ res.getString("SANC_PROC_NO")
								+ "</SANC_PROC_NO>";
						xml = xml + "<SAN_PROC_DATE>"
								+ res.getString("SAN_PROC_DATE")
								+ "</SAN_PROC_DATE>";
						xml = xml + "<IS_BONUS_EFFECTED>"
								+ res.getString("IS_BONUS_EFFECTED")
								+ "</IS_BONUS_EFFECTED>";
						xml = xml + "<BONUS_AMOUNT>"
								+ res.getInt("BONUS_AMOUNT")
								+ "</BONUS_AMOUNT>";
						xml = xml + "<GRADEPAY>" + res.getInt("GRADEPAY")
								+ "</GRADEPAY>";

						xml = xml + "</count>";
						cnt++;
					}
					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {

					System.out.println("Exception " + e);

					xml = xml + "<flag>failure</flag>";
				}
				xml = xml + "</response>";
				ps.close();
				res.close();
			}

			else if (command.equalsIgnoreCase("savedetails")) {

				xml = "";

				xml = "<response>";
				System.out.println("Enter into savedetails");
				xml = xml + "<command>savedetails</command>";

				int off_id = Integer.parseInt(request
						.getParameter("acc_off_id"));

				String group_id = request.getParameter("pay_group_id");
				int pay_process_id = Integer.parseInt(request
						.getParameter("pay_process_id"));
				int syear = Integer.parseInt(request.getParameter("syear"));
				int smonth = Integer.parseInt(request.getParameter("smonth"));
				int unit_code = Integer.parseInt(request
						.getParameter("unit_code"));

				String san_pro_no = request.getParameter("san_pro_no");
				String san_pro_date = request.getParameter("san_pro_date");

				String[] emp_id;
				String[] basic_pay;
				String[] da_amount;
				String[] bonus_amount;
				String[] is_bonus_effect;
				String[] gradepay;
				
				
				
				emp_id = request.getParameterValues("emp_id");
				basic_pay = request.getParameterValues("basic_pay");
				da_amount = request.getParameterValues("da_amount");
				bonus_amount = request.getParameterValues("bonus_amount");
				is_bonus_effect = request.getParameterValues("is_bonus_effect");
				gradepay = request.getParameterValues("gradepay");
				System.out.println("emp_id-->"+emp_id);
				// System.out.println(group_id);
				try {

					for (int i = 0; i < emp_id.length; i++) {
						String sql = "DELETE FROM HRM_PAY_EMP_BONUS_SANC_TRN WHERE EMPLOYEE_ID="
								+ Integer.parseInt(emp_id[i])
								+ " AND PAY_PROCESS_ID=" + pay_process_id;
						// System.out.println(sql);
						ps = con.prepareStatement(sql);
						res = ps.executeQuery();

						sql = "";
						ps = null;
						sql = "INSERT " + "INTO HRM_PAY_EMP_BONUS_SANC_TRN "
								+ "  ( " + "    EMPLOYEE_ID, "
								+ "    BONUS_YEAR, " + "    SANC_PROC_NO, "
								+ "    SAN_PROC_DATE, "
								+ "    IS_BONUS_EFFECTED, "
								+ "    UPDATED_BY_USER_ID, "
								+ "    UPDATED_DATE, "
								+ "    PROCESS_FLOW_ID, "
								+ "    BASIC_PAY_AMOUNT, " + "    DA_AMOUNT, "
								+ "    BONUS_AMOUNT, " + "    OFFICE_ID, "
								+ "    ACCOUNTING_UNIT_ID, "
								+ "    PAY_PROCESS_ID, "
								+ "    PAY_PROCESS_YEAR, "
								+ "    PAY_PROCESS_MONTH ,GRADE_PAY " + "  ) "
								+ "  VALUES " + "  ( " + "    ?, " + "    ?, "
								+ "    ?, " + "    to_date(?,'dd/mm/yyyy'), "
								+ "    ?, " + "    ?, " + "    clock_timestamp(), "
								+ "    'CR', " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
								+ "    ?, " + "    ?, " + "    ? " + "  )";
						ps = con.prepareStatement(sql);
						ps.setInt(1, Integer.parseInt(emp_id[i]));
						ps.setInt(2, syear);
						ps.setString(3, san_pro_no);
						ps.setString(4, san_pro_date);
						ps.setString(5, is_bonus_effect[i]);
						ps.setString(6, updatedby);
						ps.setInt(7, Integer.parseInt(basic_pay[i]));
						ps.setInt(8, Integer.parseInt(da_amount[i]));
						ps.setInt(9, Integer.parseInt(bonus_amount[i]));
						ps.setInt(10, off_id);
						ps.setInt(11, unit_code);
						ps.setInt(12, pay_process_id);
						ps.setInt(13, syear);
						ps.setInt(14, smonth);
						ps.setInt(15, Integer.parseInt(gradepay[i]));
						ps.executeUpdate();
						cnt++;

					}

					if (cnt > 0)
						xml = xml + "<flag>success</flag>";
					else
						xml = xml + "<flag>failure</flag>";
				} catch (Exception e) {

					System.out.println("Exception " + e);

					xml = xml + "<flag>failure</flag>";
				}
				xml = xml + "</response>";
				ps.close();
				res.close();

			}

			out.print(xml);
			System.out.println("Html  " + xml);
		} catch (Exception e) {

			System.out.println("ERROR : " + e);

		}
		out.close();
	}

}
