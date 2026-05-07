package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Leave_extn_Approval_servlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection = null;
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		/**
		 * Variables Declaration
		 */
		String strCommand = "", sql, type, pre_off_name, presid_suffix, prceed_No = "", preceed_date = "", txtSubject = "", txtRef = "", page1 = "", page2 = "", auth_name = "", auth_Desig = "";
		String xml = "";
		int count = 0, empId, leaveReq_id, year, txtOffId;

		/**
		 * Set Content Type
		 */
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		/**
		 * Session Checking
		 */
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath() + "/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			LoadDriver driver = new LoadDriver();
			connection = driver.getConnection();

		} catch (Exception e) {
			System.out.println("Exception in opening connection :" + e);
		}

		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		/**
		 * Command Parameter
		 */
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}
		String updatedby = (String) session.getAttribute("UserId");

		long l = System.currentTimeMillis();
		java.sql.Timestamp ts = new java.sql.Timestamp(l);

		// System.out.println("Enter servlet");
		if (strCommand.equalsIgnoreCase("Add")) {
			// System.out.println("Enter1 servlet");
			try {
				// boolean idcheck=true;
				empId = Integer
						.parseInt(request.getParameter("empId") != null ? request
								.getParameter("empId")
								: "");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
				// txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");
				pre_off_name = request.getParameter("pre_off_name") != null ? request
						.getParameter("pre_off_name")
						: "";

				presid_suffix = request.getParameter("presid_suffix") != null ? request
						.getParameter("presid_suffix")
						: "";
				prceed_No = request.getParameter("prceed_No") != null ? request
						.getParameter("prceed_No") : "";
				preceed_date = request.getParameter("preceed_date") != null ? request
						.getParameter("preceed_date")
						: "";
				txtSubject = request.getParameter("txtSubject") != null ? request
						.getParameter("txtSubject")
						: "";
				txtRef = request.getParameter("txtRef") != null ? request
						.getParameter("txtRef") : "";
				type = request.getParameter("type") != null ? request
						.getParameter("type") : "";
				page1 = request.getParameter("page1") != null ? request
						.getParameter("page1") : "";
				page2 = request.getParameter("page2") != null ? request
						.getParameter("page2") : "";
				auth_name = request.getParameter("auth_name") != null ? request
						.getParameter("auth_name") : "";
				auth_Desig = request.getParameter("auth_Desig") != null ? request
						.getParameter("auth_Desig")
						: "";
				txtOffId = Integer
						.parseInt(request.getParameter("txtOffId") != null ? request
								.getParameter("txtOffId")
								: "");
				String sanctioned[] = null, sanctionedsplit[] = null;
				sanctioned = (request.getParameter("sanctioned") != null ? request
						.getParameter("sanctioned")
						: "").substring(
						0,
						(request.getParameter("sanctioned") != null ? request
								.getParameter("sanctioned") : "").length() - 1)
						.split("-");

				int sac_Count = 0;
				for (int i = 0; i < sanctioned.length; i++) {
					sac_Count++;
				}
				sanctionedsplit = new String[sac_Count];
				for (int i = 0; i < sanctioned.length; i++) {
					sanctionedsplit[i] = sanctioned[i];
				}
				
				//start
				String sanctioned_org[] = null, sanctionedsplit_org[] = null;
				sanctioned_org = (request.getParameter("sanctioned_org") != null ? request
						.getParameter("sanctioned_org")
						: "").substring(
						0,
						(request.getParameter("sanctioned_org") != null ? request
								.getParameter("sanctioned_org") : "").length() - 1)
						.split("-");

				int sac_Countorg = 0;
				for (int i = 0; i < sanctioned_org.length; i++) {
					sac_Countorg++;
				}
				sanctionedsplit_org = new String[sac_Countorg];
				for (int i = 0; i < sanctioned_org.length; i++) {
					sanctionedsplit_org[i] = sanctioned_org[i];
				}
				//end
				
				String cond_check="SELECT LEAVE_APPL_STATUS_ID " +
				"FROM HRM_LEAVE_APPLN_MST " +
				"WHERE LEAVE_APPLN_YEAR='"+ year + "' " +
				"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "' " +
				"AND PROCESS_FLOW_ID   ='FR'";
				Statement ssss = connection.createStatement();
				ResultSet rssss = ssss.executeQuery(cond_check);
				String status="";
				while (rssss.next()) {
					status = rssss.getString("LEAVE_APPL_STATUS_ID");
				}
				if(status!="SAN")
				{
					
					
					//mst data
					
					sql = "select to_char(DATE_OF_JOIN_DUTY,'dd/mm/yyyy') as DATE_OF_JOIN_DUTY from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR='"
						+ year + "' and LEAVE_APPLN_SLNO='" + leaveReq_id + "'";
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql);
				String joindate = "";
				while (rs.next()) {
					joindate = rs.getString("DATE_OF_JOIN_DUTY");
				}
				System.out.println(joindate+"precced date"+preceed_date);
				connection.setAutoCommit(false);
				sql = "insert into HRM_LEAVE_APPROVALS_MST (PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,SANCTION_PROC_NO,SANCTION_PROC_DATE,"
						+ "PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,"
						+ "OFFICE_ID,LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO,EMPLOYEE_ID,SANCTION_TYPE,JOINING_DATE) "
						+ "values(?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-MM-yyyy'))";
				// System.out.println("dd"+sql+"/n"+type);
				PreparedStatement st = connection.prepareStatement(sql);
				st.setString(1, pre_off_name);
				st.setString(2, presid_suffix);
				st.setString(3, prceed_No);

				st.setString(4, preceed_date);
				st.setString(5, txtSubject);
				st.setString(6, txtRef);
				st.setString(7, page1);
				st.setString(8, page2);
				st.setString(9, auth_name);
				st.setString(10, auth_Desig);
				st.setString(11, updatedby);
				st.setTimestamp(12, ts);
				st.setString(13, "CR");
				st.setInt(14, txtOffId);
				st.setInt(15, year);
				st.setInt(16, leaveReq_id);
				st.setInt(17, empId);
				st.setString(18, type);
				st.setString(19, joindate);
				st.executeQuery();
				sql = "select max(LEAVE_APPROVAL_ID) AS LEAVEID from HRM_LEAVE_APPROVALS_MST";
				s = connection.createStatement();
				rs = s.executeQuery(sql);
				int approvalId = 0;
				while (rs.next())
					approvalId = rs.getInt("LEAVEID");
				// for loop
				for (int i = 0; i < sanctionedsplit_org.length; i++) {
					String sanctioneddataorg[] = null;
					sanctioneddataorg = sanctionedsplit_org[i].split("/");

					sql = "UPDATE HRM_LEAVE_APPLN_TRN " +
					"SET NO_OF_DAYS_APPROVED = '"+sanctioneddataorg[2]+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+year+"' " +
					"AND LEAVE_APPLN_SLNO         = '"+leaveReq_id+"' " +					
					"AND LEAVE_TYPE_ID            = '"+sanctioneddataorg[1]+"'"

;
					st = connection.prepareStatement(sql);

//					st.setString(1, sanctioneddata[0]);
//					st.setInt(2, txtOffId);
//
//					st.setInt(3, empId);
//					st.setString(4, sanctioneddata[1]);
//					st.setString(5, "");
//
//					st.setString(6, updatedby);
//					st.setTimestamp(7, ts);
//					st.setString(8, "CR");
//					st.setInt(9, approvalId);
					st.executeQuery();
				}
				//mst data
				}
				
				sql = "select to_char(DATE_OF_JOIN_DUTY,'dd/mm/yyyy') as DATE_OF_JOIN_DUTY from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR='"
						+ year + "' and LEAVE_APPLN_SLNO='" + leaveReq_id + "'";
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql);
				String joindate = "";
				while (rs.next()) {
					joindate = rs.getString("DATE_OF_JOIN_DUTY");
				}
				System.out.println(joindate+"precced date"+preceed_date);
				connection.setAutoCommit(false);
				PreparedStatement st=null;
//				sql = "insert into HRM_LEAVE_APPROVALS_MST (PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,SANCTION_PROC_NO,SANCTION_PROC_DATE,"
//						+ "PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,"
//						+ "OFFICE_ID,LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO,EMPLOYEE_ID,SANCTION_TYPE,JOINING_DATE) "
//						+ "values(?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-MM-yyyy'))";
//				// System.out.println("dd"+sql+"/n"+type);
//				PreparedStatement st = connection.prepareStatement(sql);
//				st.setString(1, pre_off_name);
//				st.setString(2, presid_suffix);
//				st.setString(3, prceed_No);
//
//				st.setString(4, preceed_date);
//				st.setString(5, txtSubject);
//				st.setString(6, txtRef);
//				st.setString(7, page1);
//				st.setString(8, page2);
//				st.setString(9, auth_name);
//				st.setString(10, auth_Desig);
//				st.setString(11, updatedby);
//				st.setTimestamp(12, ts);
//				st.setString(13, "CR");
//				st.setInt(14, txtOffId);
//				st.setInt(15, year);
//				st.setInt(16, leaveReq_id);
//				st.setInt(17, empId);
//				st.setString(18, type);
//				st.setString(19, joindate);
//				st.executeQuery();
				sql = "select max(LEAVE_APPROVAL_ID) AS LEAVEID from HRM_LEAVE_APPROVALS_MST";
				s = connection.createStatement();
				rs = s.executeQuery(sql);
				int approvalId = 0;
				while (rs.next())
					approvalId = rs.getInt("LEAVEID");
				// for loop
				for (int i = 0; i < sanctionedsplit.length; i++) {
					String sanctioneddata[] = null;
					sanctioneddata = sanctionedsplit[i].split("/");

					sql = "UPDATE HRM_LEAVE_APPLN_EXTN " +
					"SET NO_OF_DAYS_EXTN_APPROVED = '"+sanctioneddata[2]+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+year+"' " +
					"AND LEAVE_APPLN_SLNO         = '"+leaveReq_id+"' " +
					"AND EXTENSION_SLNO           = '"+sanctioneddata[0]+"' " +
					"AND LEAVE_TYPE_ID            = '"+sanctioneddata[1]+"'"

;
					st = connection.prepareStatement(sql);

//					st.setString(1, sanctioneddata[0]);
//					st.setInt(2, txtOffId);
//
//					st.setInt(3, empId);
//					st.setString(4, sanctioneddata[1]);
//					st.setString(5, "");
//
//					st.setString(6, updatedby);
//					st.setTimestamp(7, ts);
//					st.setString(8, "CR");
//					st.setInt(9, approvalId);
					st.executeQuery();
				
			}
				xml = xml + "<response><command>Add</command>";
				xml = xml + "<flag>success</flag>";

				xml = xml + "</response>";
connection.commit();
				//st.close();

			} 
			catch(SQLException s)
			{
				s.getMessage();
				System.out.println(s);
				xml = xml + "<response><flag>failure</flag></response>";
				try {
					connection.rollback();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				}
				//s.printStackTrace();
			}
			catch (Exception e) {
				xml = xml + "<response><flag>failure</flag></response>";
				//e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("GetSanctioned")) {
			try {
				// System.out.println("enter get");
				response.setContentType("text/xml");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
				Statement st = connection.createStatement();
				xml = "<table cellspacing='3' cellpadding='2' border='1' width='100%'><tr class='tdH'>"
					+ "<th style=' background-color: rgb(181,195,246);' colspan='8' align='left'>Leave Extension Sanction  Details</th>"
					+ "</tr><tr style='background-color: rgb(181,195,246);'><th colspan='1'>S No</th><th>Leave Type</th><th>Extn Applied Date</th><th>From Date"
					+ "</th><th>To Date</th><th>No.Of Days Applied</th><th>No.Of Days Sanctioned</th><th>Status</th></tr>";
String MST_sql="SELECT LEAVE_APPL_STATUS_ID, " +
"  aa.LEAVE_APPLN_SLNO AS LEAVE_APPLN_SLNO, " +
"  Status, " +
"  LEAVE_TYPE_ID, " +
"  TO_CHAR(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, " +
"  TO_CHAR(TO_DATE,'dd/mm/yyyy')   AS TO_DATE_C, " +
"  TO_DATE, " +
"  NO_OF_DAYS, " +
"  coalesce(NO_OF_DAYS_APPROVED,0) AS NO_OF_DAYS_APPROVED, " +
"  b.leave_type_name          AS leave_type_name " +
"FROM " +
"  (SELECT LEAVE_APPLN_YEAR, " +
"    LEAVE_APPLN_SLNO, " +
"    LEAVE_APPL_STATUS_ID, " +
"    DECODE(LEAVE_APPL_STATUS_ID,'APL','Yet To Be Sanctioned','SAN','Sanctioned') AS Status " +
"  FROM HRM_LEAVE_APPLN_MST " +
"  WHERE LEAVE_APPLN_YEAR ='"+year+"' " +
"  AND LEAVE_APPLN_SLNO   ='"+leaveReq_id+"' " +
"  AND process_flow_id    ='FR' " +
"  ) aa " +
"LEFT OUTER JOIN " +
"  (SELECT LEAVE_APPLN_YEAR, " +
"    LEAVE_APPLN_SLNO, " +
"    LEAVE_TYPE_ID, " +
"    FROM_DATE, " +
"    TO_DATE, " +
"    NO_OF_DAYS, " +
"    NO_OF_DAYS_APPROVED " +
"  FROM HRM_LEAVE_APPLN_TRN " +
"  WHERE process_flow_id ='FR' " +
"  )bb " +
"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
"AND aa.LEAVE_APPLN_SLNO=bb.LEAVE_APPLN_SLNO " +
"LEFT OUTER JOIN " +
"  (SELECT leave_type_code,leave_type_name FROM hrm_leave_types_mst " +
"  ) b " +
"ON bb.LEAVE_TYPE_ID=b.leave_type_code " +
"ORDER BY TO_DATE";

System.out.println(MST_sql);
ResultSet resultss = st.executeQuery(MST_sql);

boolean flag = true;
// xml=xml+"<command>Get</command>";
int days = 0;

while (resultss.next()) {
	count++;
	flag = false;
	xml = xml
			+ "<tr align='center'><td align='left'>"
			+ count
			+ "</td><td align='left'>"
			+ "<input type='hidden' id='org_no"
			+ count
			+ "' name='org_no"
			+ count
			+ "' value='"
			+ resultss.getString("LEAVE_APPLN_SLNO")
			+ "' /> "
			+ "<input type='hidden' id='leavetype"
			+ count
			+ "' name='leavetype"
			+ count
			+ "' value='"
			+ resultss.getString("LEAVE_TYPE_ID")
			+ "' /> "
			+ resultss.getString("leave_type_name")
			+ "</td><td align='left'></td><td align='left'><input type='hidden' value='"
			+ resultss.getString("FROM_DATE")
			+ "' id='from"
			+ count
			+ "' name='from"
			+ count
			+ "' />"
			+ resultss.getString("FROM_DATE")
			+ "</td><td align='left'><input type='hidden' value='"
			+ resultss.getString("TO_DATE_C")
			+ "' id='to"
			+ count
			+ "' name='to"
			+ count
			+ "' />"
			+ resultss.getString("TO_DATE_C")
			+ "</td><td align='left'><input type='hidden' value='"
			+ resultss.getString("NO_OF_DAYS")
			+ "' id='nodays"
			+ count
			+ "' name='nodays"
			+ count
			+ "' />"
			+ resultss.getString("NO_OF_DAYS")
			+ "</td><td align='left'><input type='text'  id='nodaysApplied" 
			+ count
			+ "' name='nodaysApplied"
			+ count
			+ "' value='"+ resultss.getString("NO_OF_DAYS_APPROVED")+"'" ;
			if(resultss.getString("LEAVE_APPL_STATUS_ID").equalsIgnoreCase("SAN"))
			{
				xml=xml+"disabled='disabled' class='disab'";
			}
			
			
			xml=xml+"' onkeypress='return numbersonly1(event,this);' onblur='countdays("
			+ count + ")'/>" + "</td><td align='left'>"+resultss.getString("Status")+"</td></tr>";
	days = days
			+ Integer.parseInt(resultss.getString("NO_OF_DAYS"));

}
				
				sql="SELECT LEAVE_TYPE_ID, " +
				"  leave_type_name, " +
				"  FROM_DATE, " +
				"  TO_DATE, " +
				"  TO_DATE_C, " +
				"  NO_OF_DAYS_EXTN,NO_OF_DAYS_EXTN_APPROVED, " +
				"  EXTENSION_SLNO, " +
				"  EXTN_REQUEST_DATE,LEAVE_APPL_STATUS_ID, " +
				"  DECODE(LEAVE_APPL_STATUS_ID,'APL','Yet To Be Sanctioned','SAN','Sanctioned') AS Status " +
				" FROM " +
				"  (SELECT LEAVE_TYPE_ID, " +
				"    TO_CHAR(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, " +
				"    TO_CHAR(TO_DATE,'dd/mm/yyyy')   AS TO_DATE_C, " +
				"    TO_DATE, " +
				"    NO_OF_DAYS_EXTN,NO_OF_DAYS_EXTN_APPROVED, " +
				"    LEAVE_APPL_STATUS_ID, " +
				"    TO_CHAR(EXTN_REQUEST_DATE,'dd/mm/yyyy') AS EXTN_REQUEST_DATE, " +				
				" EXTENSION_SLNO " +
				"  FROM HRM_LEAVE_APPLN_EXTN " +
				"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+leaveReq_id+"' " +
				"  AND PROCESS_FLOW_ID   ='FR' " +
				"  ) a " +
				"LEFT OUTER JOIN " +
				"  (SELECT leave_type_code,leave_type_name FROM hrm_leave_types_mst " +
				"  ) b " +
				"ON a.LEAVE_TYPE_ID=b.leave_type_code " +
				"ORDER BY TO_DATE";
				
//				sql = "select LEAVE_TYPE_ID,leave_type_name, FROM_DATE, TO_DATE,NO_OF_DAYS from (select LEAVE_TYPE_ID,to_char(FROM_DATE,'dd/mm/yyyy') as FROM_DATE,to_char(TO_DATE,'dd/mm/yyyy')"
//						+ " as TO_DATE,NO_OF_DAYS from HRM_LEAVE_APPLN_TRN where LEAVE_APPLN_YEAR='"
//						+ year
//						+ "' "
//						+ " and LEAVE_APPLN_SLNO='"
//						+ leaveReq_id
//						+ "' and PROCESS_FLOW_ID='FR') a left outer join "
//						+ " (select leave_type_code,leave_type_name from hrm_leave_types_mst) b on a.LEAVE_TYPE_ID=b.leave_type_code";
				System.out.println(sql);
				ResultSet result = st.executeQuery(sql);
				
				

				while (result.next()) {
					count++;
					flag = false;
					xml = xml
							+ "<tr align='center'><td align='left'>"
							+ count
							+ "</td><td align='left'>"
							+ "<input type='hidden' id='extn_no"
							+ count
							+ "' name='extn_no"
							+ count
							+ "' value='"
							+ result.getString("EXTENSION_SLNO")
							+ "' /> "
							+ "<input type='hidden' id='leavetype"
							+ count
							+ "' name='leavetype"
							+ count
							+ "' value='"
							+ result.getString("LEAVE_TYPE_ID")
							+ "' /> "
							+ result.getString("leave_type_name")
							+ "</td><td align='left'>"+ result.getString("EXTN_REQUEST_DATE")+"</td><td align='left'><input type='hidden' value='"
							+ result.getString("FROM_DATE")
							+ "' id='from"
							+ count
							+ "' name='from"
							+ count
							+ "' />"
							+ result.getString("FROM_DATE")
							+ "</td><td align='left'><input type='hidden' value='"
							+ result.getString("TO_DATE_C")
							+ "' id='to"
							+ count
							+ "' name='to"
							+ count
							+ "' />"
							+ result.getString("TO_DATE_C")
							+ "</td><td align='left'><input type='hidden' value='"
							+ result.getString("NO_OF_DAYS_EXTN")
							+ "' id='nodays"
							+ count
							+ "' name='nodays"
							+ count
							+ "' />"
							+ result.getString("NO_OF_DAYS_EXTN")
							+ "</td><td align='left'><input type='text'  id='nodaysApplied"
							+ count
							+ "' name='nodaysApplied"+ count+"' value='"+ result.getString("NO_OF_DAYS_EXTN_APPROVED")+"'"; 
							
							if(result.getString("LEAVE_APPL_STATUS_ID").equalsIgnoreCase("SAN"))
							{
								xml=xml+"disabled='disabled' class='disab'";
							}
								xml=xml+	" onkeypress='return numbersonly1(event,this);' onblur='countdays("
							+ count + ")'/>" + "</td><td align='left'>"+result.getString("Status")+"</td></tr>";
					days = days
							+ Integer.parseInt(result.getString("NO_OF_DAYS_EXTN"));

				}
				xml = xml
						
						+ " <tr><td class='table' colspan='5' align='right'><input type='hidden' name='count'  value='"
						+ count+"' />Total</td>"
						+ "<td class='table' >    <input name='Nodays_prf' id='Nodays_prf' disabled='disabled' value='"
						+ days
						+ "'  onkeypress='return numbersonly1(event,this);' ></td>"
						+ "<td class='table' colspan='2'>    <input  name='Nodays_santioned' id='Nodays_santioned'  onkeypress='return numbersonly1(event,this);' ></td>"
						+ "</tr></table>";
				if (flag) {
					xml = "Leave Sanctioned details not found";
				}
				System.out.println(sql);

				System.out.println("-" + xml + "-");
			} catch (Exception e) {
				e.printStackTrace();
			}

		}else if (strCommand.equalsIgnoreCase("GetUpdateSanctioned")) {
			try {
				// System.out.println("enter get");
				response.setContentType("text/xml");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int extn_no=Integer.parseInt(loan[2]);
				int employeeId = Integer.parseInt(request.getParameter("empId"));
				int leaveApprovalId = Integer.parseInt(request.getParameter("approv_id"));
				// leave_sno=Integer.parseInt(loan [2]);
				Statement st = connection.createStatement();
				sql = "SELECT LEAVE_TYPE_ID, " +
				"  leave_type_name, " +
				"  FROM_DATE, " +
				"  TO_DATE, " +
				"  NO_OF_DAYS, " +
				"  c.SANC_NO_OF_DAYS as SANC_NO_OF_DAYS " +
				"FROM " +
				"  (SELECT LEAVE_TYPE_ID, " +
				"    EMPLOYEE_ID, " +
				"    TO_CHAR(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, " +
				"    TO_CHAR(TO_DATE,'dd/mm/yyyy')   AS TO_DATE, " +
				"    NO_OF_DAYS " +
				"  FROM HRM_LEAVE_APPLN_TRN " +
				"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+leaveReq_id+"' " +
				"  AND PROCESS_FLOW_ID   ='FR' " +
				"  AND EMPLOYEE_ID       ='"+employeeId+"' " +
				"  ) a " +
				"LEFT OUTER JOIN " +
				"  (SELECT leave_type_code,leave_type_name FROM hrm_leave_types_mst " +
				"  ) b " +
				"ON a.LEAVE_TYPE_ID=b.leave_type_code " +
				"LEFT OUTER JOIN " +
				"  (SELECT EMPLOYEE_ID, " +
				"    LEAVE_APPROVAL_ID, " +
				"    LEAVE_TYPE_ID, " +
				"    SANC_NO_OF_DAYS " +
				"  FROM HRM_LEAVE_APPROVALS_TRN " +
				"  WHERE LEAVE_APPROVAL_ID='"+leaveApprovalId+"' " +
				"  )c " +
				"ON b.leave_type_code=c.LEAVE_TYPE_ID";
				// System.out.println(sql);
				ResultSet result = st.executeQuery(sql);
				xml = "<table cellspacing='3' cellpadding='2' border='1' width='100%'><tr class='tdH'>"
						+ "<th style=' background-color: rgb(181,195,246);' colspan='6' align='left'>Leave Sanction  Details</th>"
						+ "</tr><tr style='background-color: rgb(181,195,246);'><th colspan='1'>S No</th><th>Leave Type</th><th>From Date"
						+ "</th><th>To Date</th><th>No.Of Days Applied</th><th>No.Of Days Sanctioned</th></tr>";

				boolean flag = true;
				// xml=xml+"<command>Get</command>";
				int days = 0;
				int sanctionDays = 0;

				while (result.next()) {
					count++;
					flag = false;
					xml = xml
							+ "<tr align='center'><td align='left'>"
							+ count
							+ "</td><td align='left'>"
							+ "<input type='hidden' id='leavetype"
							+ count
							+ "' name='leavetype"
							+ count
							+ "' value='"
							+ result.getString("LEAVE_TYPE_ID")
							+ "' /> "
							+ result.getString("leave_type_name")
							+ "</td><td align='left'><input type='hidden' value='"
							+ result.getString("FROM_DATE")
							+ "' id='from"
							+ count
							+ "' name='from"
							+ count
							+ "' />"
							+ result.getString("FROM_DATE")
							+ "</td><td align='left'><input type='hidden' value='"
							+ result.getString("TO_DATE")
							+ "' id='to"
							+ count
							+ "' name='to"
							+ count
							+ "' />"
							+ result.getString("TO_DATE")
							+ "</td><td align='left'><input type='hidden' value='"
							+ result.getString("NO_OF_DAYS")
							+ "' id='nodays"
							+ count
							+ "' name='nodays"
							+ count
							+ "' />"
							+ result.getString("NO_OF_DAYS")
							+ "</td><td align='left'><input type='text'  id='nodaysApplied"
							+ count
							+ "' name='nodaysApplied"
							+ count
							+"'value='"+ result.getString("SANC_NO_OF_DAYS")							
							+ "' onkeypress='return numbersonly1(event,this);' onblur='countdays("
							+ count + ")'/>"							
							+"</td></tr>";
					days = days
							+ Integer.parseInt(result.getString("NO_OF_DAYS"));
						sanctionDays += result.getInt("SANC_NO_OF_DAYS");

				}
				xml = xml
						+ "<tr><td colspan='5'><input type='hidden' name='count'  value='"
						+ count
						+ "'</td></tr>"
						+ " <tr><td class='table' colspan='4' align='right'>Total</td>"
						+ "<td class='table' >    <input  name='Nodays_prf' id='Nodays_prf' value='"
						+ days
						+ "'  onkeypress='return numbersonly1(event,this);' ></td>"
						+ "<td class='table' >    <input  name='Nodays_santioned' id='Nodays_santioned' value='"+sanctionDays+"'  onkeypress='return numbersonly1(event,this);' ></td>"
						+ "</tr></table>";
				if (flag) {
					xml = "Leave Sanctioned details not found";
				}
				System.out.println(sql);

				System.out.println("-" + xml + "-");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} 
		else if (strCommand.equalsIgnoreCase("GetOthers_load")) {
			try {
				System.out.println("enter get");
				response.setContentType("text/xml");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year = Integer.parseInt(loan[0]);
				leaveReq_id  = Integer.parseInt(loan[1]);
				int  extn_slno=Integer.parseInt(loan [2]);
				Statement st = connection.createStatement();

				sql = "select to_char(DATE_APPLIED,'dd/mm/yyyy') as DATE_APPLIED,PREFIX_NO_DAYS,SUFFIX_NO_DAYS,PURPOSE_ALIAS_CODE as LEAVE_PURPOSE_ID,MC_ATTACHED,ADDRESS1_DUR_LEAVE,"
						+ "ADDRESS2_DUR_LEAVE,ADDRESS3_DUR_LEAVE,CONTACT_PHONE_NO,RECOMMEND_OFFICER_NAME,RECOMMEND_OFFICER_DESIG "
						+ "from HRM_LEAVE_APPLN_MST  where LEAVE_APPLN_SLNO='"
						+ leaveReq_id + "' and LEAVE_APPLN_YEAR='" + year + "'";
				// System.out.println(sql);
				xml = "<response><flag>success</flag>";
				ResultSet result = st.executeQuery(sql);
				if (result.next()) {
					xml = xml + "<DATE_APPLIED>"
							+ result.getString("DATE_APPLIED")
							+ "</DATE_APPLIED>";
					xml = xml + "<PREFIX_NO_DAYS>"
							+ result.getString("PREFIX_NO_DAYS")
							+ "</PREFIX_NO_DAYS>";
					xml = xml + "<SUFFIX_NO_DAYS>"
							+ result.getString("SUFFIX_NO_DAYS")
							+ "</SUFFIX_NO_DAYS>";
					xml = xml + "<LEAVE_PURPOSE_ID>"
							+ result.getString("LEAVE_PURPOSE_ID")
							+ "</LEAVE_PURPOSE_ID>";
					xml = xml + "<MC_ATTACHED>"
							+ result.getString("MC_ATTACHED")
							+ "</MC_ATTACHED>";
					xml = xml + "<ADDRESS1_DUR_LEAVE>"
							+ result.getString("ADDRESS1_DUR_LEAVE")
							+ "</ADDRESS1_DUR_LEAVE>";
					xml = xml + "<ADDRESS2_DUR_LEAVE>"
							+ result.getString("ADDRESS2_DUR_LEAVE")
							+ "</ADDRESS2_DUR_LEAVE>";

					xml = xml + "<ADDRESS3_DUR_LEAVE>"
							+ result.getString("ADDRESS3_DUR_LEAVE")
							+ "</ADDRESS3_DUR_LEAVE>";
					xml = xml + "<CONTACT_PHONE_NO>"
							+ result.getString("CONTACT_PHONE_NO")
							+ "</CONTACT_PHONE_NO>";
					xml = xml + "<RECOMMEND_OFFICER_NAME>"
							+ result.getString("RECOMMEND_OFFICER_NAME")
							+ "</RECOMMEND_OFFICER_NAME>";
					xml = xml + "<RECOMMEND_OFFICER_DESIG>"
							+ result.getString("RECOMMEND_OFFICER_DESIG")
							+ "</RECOMMEND_OFFICER_DESIG>";

				}

				// System.out.println(sql);
				xml = xml + "</response>";
				// System.out.println("-"+xml+"-");
			} catch (Exception e) {
				e.printStackTrace();
			}

		}else if (strCommand.equalsIgnoreCase("GetOthers")) {
			try {
				System.out.println("enter get");
				response.setContentType("text/xml");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
				Statement st = connection.createStatement();

				sql = "select to_char(DATE_APPLIED,'dd/mm/yyyy') as DATE_APPLIED,PREFIX_NO_DAYS,SUFFIX_NO_DAYS,PURPOSE_ALIAS_CODE as LEAVE_PURPOSE_ID,MC_ATTACHED,ADDRESS1_DUR_LEAVE,"
						+ "ADDRESS2_DUR_LEAVE,ADDRESS3_DUR_LEAVE,CONTACT_PHONE_NO,RECOMMEND_OFFICER_NAME,RECOMMEND_OFFICER_DESIG "
						+ "from HRM_LEAVE_APPLN_MST  where LEAVE_APPLN_SLNO='"
						+ leaveReq_id + "' and LEAVE_APPLN_YEAR='" + year + "'";
				// System.out.println(sql);
				xml = "<response><flag>success</flag>";
				ResultSet result = st.executeQuery(sql);
				if (result.next()) {
					xml = xml + "<DATE_APPLIED>"
							+ result.getString("DATE_APPLIED")
							+ "</DATE_APPLIED>";
					xml = xml + "<PREFIX_NO_DAYS>"
							+ result.getString("PREFIX_NO_DAYS")
							+ "</PREFIX_NO_DAYS>";
					xml = xml + "<SUFFIX_NO_DAYS>"
							+ result.getString("SUFFIX_NO_DAYS")
							+ "</SUFFIX_NO_DAYS>";
					xml = xml + "<LEAVE_PURPOSE_ID>"
							+ result.getString("LEAVE_PURPOSE_ID")
							+ "</LEAVE_PURPOSE_ID>";
					xml = xml + "<MC_ATTACHED>"
							+ result.getString("MC_ATTACHED")
							+ "</MC_ATTACHED>";
					xml = xml + "<ADDRESS1_DUR_LEAVE>"
							+ result.getString("ADDRESS1_DUR_LEAVE")
							+ "</ADDRESS1_DUR_LEAVE>";
					xml = xml + "<ADDRESS2_DUR_LEAVE>"
							+ result.getString("ADDRESS2_DUR_LEAVE")
							+ "</ADDRESS2_DUR_LEAVE>";

					xml = xml + "<ADDRESS3_DUR_LEAVE>"
							+ result.getString("ADDRESS3_DUR_LEAVE")
							+ "</ADDRESS3_DUR_LEAVE>";
					xml = xml + "<CONTACT_PHONE_NO>"
							+ result.getString("CONTACT_PHONE_NO")
							+ "</CONTACT_PHONE_NO>";
					xml = xml + "<RECOMMEND_OFFICER_NAME>"
							+ result.getString("RECOMMEND_OFFICER_NAME")
							+ "</RECOMMEND_OFFICER_NAME>";
					xml = xml + "<RECOMMEND_OFFICER_DESIG>"
							+ result.getString("RECOMMEND_OFFICER_DESIG")
							+ "</RECOMMEND_OFFICER_DESIG>";

				}

				// System.out.println(sql);
				xml = xml + "</response>";
				// System.out.println("-"+xml+"-");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("Get")) {
			try {
				System.out.println("enter get");
				response.setContentType("text/xml");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
//				String approvalId = request.getParameter("approv_id") != null ? request
//						.getParameter("approv_id")
//						: "";
				// leave_sno=Integer.parseInt(loan [2]);
				Statement st = connection.createStatement();

				sql = "select PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,SANCTION_PROC_NO,to_char(SANCTION_PROC_DATE,'dd/mm/yyyy') as SANCTION_PROC_DATE,"
						+ "PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,SANCTION_TYPE "
						+ "from HRM_LEAVE_APPROVALS_MST where LEAVE_APPLN_YEAR='"
						+ year
						+ "' and LEAVE_APPLN_SLNO='" + leaveReq_id + "'";

				// System.out.println(sql);
				xml = "<response><flag>success</flag>";
				ResultSet result = st.executeQuery(sql);
				if (result.next()) {
					xml = xml + "<PRE_OFFICER_NAME>"
							+ result.getString("PRE_OFFICER_NAME")
							+ "</PRE_OFFICER_NAME>";
					xml = xml + "<PRE_OFFICER_SUFFIX>"
							+ result.getString("PRE_OFFICER_SUFFIX")
							+ "</PRE_OFFICER_SUFFIX>";
					xml = xml + "<SANCTION_PROC_NO>"
							+ result.getString("SANCTION_PROC_NO")
							+ "</SANCTION_PROC_NO>";
					xml = xml + "<SANCTION_PROC_DATE>"
							+ result.getString("SANCTION_PROC_DATE")
							+ "</SANCTION_PROC_DATE>";
					xml = xml + "<PROCEED_SUBJECT>"
							+ result.getString("PROCEED_SUBJECT")
							+ "</PROCEED_SUBJECT>";
					xml = xml + "<PROCEED_REFERENCE>"
							+ result.getString("PROCEED_REFERENCE")
							+ "</PROCEED_REFERENCE>";
					xml = xml + "<REF_ADDL_PARA_1>"
							+ result.getString("REF_ADDL_PARA_1")
							+ "</REF_ADDL_PARA_1>";
					xml = xml + "<REF_ADDL_PARA_2>"
							+ result.getString("REF_ADDL_PARA_2")
							+ "</REF_ADDL_PARA_2>";
					xml = xml + "<SIGN_AUTHORITY_NAME>"
							+ result.getString("SIGN_AUTHORITY_NAME")
							+ "</SIGN_AUTHORITY_NAME>";
					xml = xml + "<SIGN_AUTHORITY_DESIG>"
							+ result.getString("SIGN_AUTHORITY_DESIG")
							+ "</SIGN_AUTHORITY_DESIG>";
					xml = xml + "<SANCTION_TYPE>"
							+ result.getString("SANCTION_TYPE")
							+ "</SANCTION_TYPE>";

				}
				sql = "SELECT LEAVE_APPLN_YEAR, " +
				"  LEAVE_APPLN_SLNO, " +
				"  EXTENSION_SLNO, " +
				"  LEAVE_TYPE_ID, " +
				"  EMPLOYEE_ID, " +
				"  NO_OF_DAYS_EXTN_APPROVED " +
				"FROM HRM_LEAVE_APPLN_EXTN " +
				"WHERE LEAVE_APPLN_YEAR='"+ year+ "' " +
				"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "'" ;
				xml = xml + "<record>";
				// System.out.println(sql);
				result = st.executeQuery(sql);
				while (result.next()) {
					xml = xml + "<LEAVE_TYPE_ID>"
							+ result.getString("EXTENSION_SLNO")
							+ "</LEAVE_TYPE_ID>";
					xml = xml + "<SANC_NO_OF_DAYS>"
							+ result.getString("NO_OF_DAYS_EXTN_APPROVED")
							+ "</SANC_NO_OF_DAYS>";
				}

				// System.out.println(sql);
				xml = xml + "</record></response>";
				// System.out.println("-"+xml+"-");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("update")) {
			try {
				empId = Integer
						.parseInt(request.getParameter("empId") != null ? request
								.getParameter("empId")
								: "");
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
				// txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");
				pre_off_name = request.getParameter("pre_off_name") != null ? request
						.getParameter("pre_off_name")
						: "";
				type = request.getParameter("type") != null ? request
						.getParameter("type") : "";
				presid_suffix = request.getParameter("presid_suffix") != null ? request
						.getParameter("presid_suffix")
						: "";
				prceed_No = request.getParameter("prceed_No") != null ? request
						.getParameter("prceed_No") : "";
				preceed_date = request.getParameter("preceed_date") != null ? request
						.getParameter("preceed_date")
						: "";
				txtSubject = request.getParameter("txtSubject") != null ? request
						.getParameter("txtSubject")
						: "";
				txtRef = request.getParameter("txtRef") != null ? request
						.getParameter("txtRef") : "";

				page1 = request.getParameter("page1") != null ? request
						.getParameter("page1") : "";
				page2 = request.getParameter("page2") != null ? request
						.getParameter("page2") : "";
				auth_name = request.getParameter("auth_name") != null ? request
						.getParameter("auth_name") : "";
				auth_Desig = request.getParameter("auth_Desig") != null ? request
						.getParameter("auth_Desig")
						: "";
				txtOffId = Integer
						.parseInt(request.getParameter("txtOffId") != null ? request
								.getParameter("txtOffId")
								: "");
				String sanctioned[] = null, sanctionedsplit[] = null;
				sanctioned = (request.getParameter("sanctioned") != null ? request
						.getParameter("sanctioned")
						: "").substring(
						0,
						(request.getParameter("sanctioned") != null ? request
								.getParameter("sanctioned") : "").length() - 1)
						.split("-");
//				int approv_id = Integer.parseInt(request
//						.getParameter("approv_id") != null ? request
//						.getParameter("approv_id") : "");
				
				//start
				//start
				String sanctioned_org[] = null, sanctionedsplit_org[] = null;
				sanctioned_org = (request.getParameter("sanctioned_org") != null ? request
						.getParameter("sanctioned_org")
						: "").substring(
						0,
						(request.getParameter("sanctioned_org") != null ? request
								.getParameter("sanctioned_org") : "").length() - 1)
						.split("-");

				int sac_Countorg = 0;
				for (int i = 0; i < sanctioned_org.length; i++) {
					sac_Countorg++;
				}
				sanctionedsplit_org = new String[sac_Countorg];
				for (int i = 0; i < sanctioned_org.length; i++) {
					sanctionedsplit_org[i] = sanctioned_org[i];
				}
				//end
				
				String cond_check="SELECT LEAVE_APPL_STATUS_ID " +
				"FROM HRM_LEAVE_APPLN_MST " +
				"WHERE LEAVE_APPLN_YEAR='"+ year + "' " +
				"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "' " +
				"AND PROCESS_FLOW_ID   ='FR'";
				Statement ssss = connection.createStatement();
				ResultSet rssss = ssss.executeQuery(cond_check);
				String status="";
				while (rssss.next()) {
					status = rssss.getString("LEAVE_APPL_STATUS_ID");
				}
				if(status!="SAN")
				{
					
					
					//mst data
					
					sql = "select to_char(DATE_OF_JOIN_DUTY,'dd/mm/yyyy') as DATE_OF_JOIN_DUTY from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR='"
						+ year + "' and LEAVE_APPLN_SLNO='" + leaveReq_id + "'";
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql);
				String joindate = "";
				while (rs.next()) {
					joindate = rs.getString("DATE_OF_JOIN_DUTY");
				}
				System.out.println(joindate+"precced date"+preceed_date);
				connection.setAutoCommit(false);
				sql = "update HRM_LEAVE_APPROVALS_MST set PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,SANCTION_PROC_NO=?,SANCTION_PROC_DATE=to_date(?,'dd/mm/yyyy'),"
					+ "PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,SIGN_AUTHORITY_NAME=?,SIGN_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,SANCTION_TYPE=?,JOINING_DATE=to_date(?,'dd/mm/yyyy') "
					+ " where LEAVE_APPLN_YEAR='"+ year+ "' " +
			"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "'";
			// System.out.println(sql);
			PreparedStatement st = connection.prepareStatement(sql);
			st.setString(1, pre_off_name);
			st.setString(2, presid_suffix);
			st.setString(3, prceed_No);

			st.setString(4, preceed_date);
			st.setString(5, txtSubject);
			st.setString(6, txtRef);
			st.setString(7, page1);
			st.setString(8, page2);
			st.setString(9, auth_name);
			st.setString(10, auth_Desig);
			st.setString(11, updatedby);
			st.setTimestamp(12, ts);
			st.setString(13, "MD");
			st.setString(14, type);
			st.setString(15, joindate);
			//st.setInt(16, approv_id);
				st.executeQuery();
				sql = "select max(LEAVE_APPROVAL_ID) AS LEAVEID from HRM_LEAVE_APPROVALS_MST";
				s = connection.createStatement();
				rs = s.executeQuery(sql);
				int approvalId = 0;
				while (rs.next())
					approvalId = rs.getInt("LEAVEID");
				// for loop
				for (int i = 0; i < sanctionedsplit_org.length; i++) {
					String sanctioneddataorg[] = null;
					sanctioneddataorg = sanctionedsplit_org[i].split("/");

					sql = "UPDATE HRM_LEAVE_APPLN_TRN " +
					"SET NO_OF_DAYS_APPROVED = '"+sanctioneddataorg[2]+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+year+"' " +
					"AND LEAVE_APPLN_SLNO         = '"+leaveReq_id+"' " +					
					"AND LEAVE_TYPE_ID            = '"+sanctioneddataorg[1]+"'"

;
					st = connection.prepareStatement(sql);

//					st.setString(1, sanctioneddata[0]);
//					st.setInt(2, txtOffId);
//
//					st.setInt(3, empId);
//					st.setString(4, sanctioneddata[1]);
//					st.setString(5, "");
//
//					st.setString(6, updatedby);
//					st.setTimestamp(7, ts);
//					st.setString(8, "CR");
//					st.setInt(9, approvalId);
					st.executeQuery();
				}
				//mst data
				}
				//end
				int sac_Count = 0;
				for (int i = 0; i < sanctioned.length; i++) {
					sac_Count++;
				}
				sanctionedsplit = new String[sac_Count];
				for (int i = 0; i < sanctioned.length; i++) {
					sanctionedsplit[i] = sanctioned[i];
				}
				sql = "select to_char(DATE_OF_JOIN_DUTY,'dd/mm/yyyy') as DATE_OF_JOIN_DUTY from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR='"
						+ year + "' and LEAVE_APPLN_SLNO='" + leaveReq_id + "'";
				Statement s = connection.createStatement();
				ResultSet rs = s.executeQuery(sql);
				String joindate = "";
				while (rs.next()) {
					joindate = rs.getString("DATE_OF_JOIN_DUTY");
				}
				connection.setAutoCommit(false);
				sql = "update HRM_LEAVE_APPROVALS_MST set PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,SANCTION_PROC_NO=?,SANCTION_PROC_DATE=to_date(?,'dd/mm/yyyy'),"
						+ "PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,SIGN_AUTHORITY_NAME=?,SIGN_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,SANCTION_TYPE=?,JOINING_DATE=to_date(?,'dd/mm/yyyy') "
						+ " where LEAVE_APPLN_YEAR='"+ year+ "' " +
				"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "'";
				// System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);
				st.setString(1, pre_off_name);
				st.setString(2, presid_suffix);
				st.setString(3, prceed_No);

				st.setString(4, preceed_date);
				st.setString(5, txtSubject);
				st.setString(6, txtRef);
				st.setString(7, page1);
				st.setString(8, page2);
				st.setString(9, auth_name);
				st.setString(10, auth_Desig);
				st.setString(11, updatedby);
				st.setTimestamp(12, ts);
				st.setString(13, "MD");
				st.setString(14, type);
				st.setString(15, joindate);
				//st.setInt(16, approv_id);
				st.executeUpdate();
				for (int i = 0; i < sanctionedsplit.length; i++) {

					String sanctioneddata[] = null;
					sanctioneddata = sanctionedsplit[i].split("/");
					sql = "UPDATE HRM_LEAVE_APPLN_EXTN " +
					"SET NO_OF_DAYS_EXTN_APPROVED = '"+sanctioneddata[2]+"', " +
					"  UPDATED_DATE               =clock_timestamp(), " +
					"  UPDATED_BY_USER_ID         ='"+updatedby+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+ year+ "' " +
					"AND LEAVE_APPLN_SLNO         = '" + leaveReq_id + "' " +
					"AND PROCESS_FLOW_ID          = 'FR' " +
					"AND LEAVE_APPL_STATUS_ID     = 'APL' and EXTENSION_SLNO='"+sanctioneddata[0]+"' and  LEAVE_TYPE_ID='"+sanctioneddata[1]+"'"
;
					st = connection.prepareStatement(sql);

					//st.setInt(1, txtOffId);

					//st.setInt(2, empId);
//					st.setString(3, sanctioneddata[1]);
//					st.setString(4, "");
//
//					st.setString(5, updatedby);
//					st.setTimestamp(6, ts);
//					//st.setString(7, "MD");
//					//st.setInt(8, approv_id);
//					st.setString(9, sanctioneddata[0]);
					st.executeUpdate();
				}
				
				connection.commit();
				xml = xml + "<response><command>Update</command>";
				xml = xml + "<flag>success</flag>";

				xml = xml + "</response>";
			}
			catch(SQLException s)
			{
				try {
					connection.rollback();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			catch (Exception e) {
				xml = xml + "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
		} else if (strCommand.equalsIgnoreCase("delete")) {
			try {
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year  = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno=Integer.parseInt(loan [2]);
//				String sanctioned[] = null, sanctionedsplit[] = null;
//				sanctioned = (request.getParameter("sanctioned") != null ? request
//						.getParameter("sanctioned")
//						: "").substring(
//						0,
//						(request.getParameter("sanctioned") != null ? request
//								.getParameter("sanctioned") : "").length() - 1)
//						.split("-");
//				int approv_id = Integer.parseInt(request
//						.getParameter("approv_id") != null ? request
//						.getParameter("approv_id") : "");
//				int sac_Count = 0;
//				for (int i = 0; i < sanctioned.length; i++) {
//					sac_Count++;
//				}
//				sanctionedsplit = new String[sac_Count];
//				for (int i = 0; i < sanctioned.length; i++) {
//					sanctionedsplit[i] = sanctioned[i];
//				}
				sql = "DELETE " +
				"FROM HRM_LEAVE_APPROVALS_MST " +
				"WHERE LEAVE_APPLN_YEAR = '"+year+"' " +
				"AND LEAVE_APPLN_SLNO   = '"+leaveReq_id+"' " +
				"AND process_flow_id   <>'FR'"
;
				// System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);

				//st.setInt(1, approv_id);
				st.executeUpdate();
//				for (int i = 0; i < sanctionedsplit.length; i++) {
//					String sanctioneddata[] = null;
//					sanctioneddata = sanctionedsplit[i].split("/");
					sql = "UPDATE HRM_LEAVE_APPLN_EXTN " +
					"SET NO_OF_DAYS_EXTN_APPROVED = '0', " +
					"  UPDATED_DATE               =clock_timestamp(), " +
					"  UPDATED_BY_USER_ID         ='"+updatedby+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+year+"' " +
					"AND LEAVE_APPLN_SLNO         = '"+leaveReq_id+"' " +
					"AND PROCESS_FLOW_ID          = 'FR' " +
					"AND LEAVE_APPL_STATUS_ID     = 'APL'"
;
					st = connection.prepareStatement(sql);

					//st.setInt(1, approv_id);
					//st.setString(2, sanctioneddata[0]);
					st.executeUpdate();
					
					String cond_check="SELECT LEAVE_APPL_STATUS_ID " +
					"FROM HRM_LEAVE_APPLN_MST " +
					"WHERE LEAVE_APPLN_YEAR='"+ year + "' " +
					"AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "' " +
					"AND PROCESS_FLOW_ID   ='FR'";
					Statement ssss = connection.createStatement();
					ResultSet rssss = ssss.executeQuery(cond_check);
					String status="";
					while (rssss.next()) {
						status = rssss.getString("LEAVE_APPL_STATUS_ID");
					}
					if(status!="SAN")
					{
					sql = "UPDATE HRM_LEAVE_APPLN_TRN " +
					"SET NO_OF_DAYS_APPROVED = '0', " +
					"  UPDATED_DATE               =clock_timestamp(), " +
					"  UPDATED_BY_USER_ID         ='"+updatedby+"' " +
					"WHERE LEAVE_APPLN_YEAR       = '"+year+"' " +
					"AND LEAVE_APPLN_SLNO         = '"+leaveReq_id+"' " +
					"AND PROCESS_FLOW_ID          = 'FR' " 
;
					st = connection.prepareStatement(sql);

					//st.setInt(1, approv_id);
					//st.setString(2, sanctioneddata[0]);
					st.executeUpdate();
					}
//				}
				xml = xml + "<response>";
				xml = xml + "<command>Delete</command>";
				xml = xml + "<flag>success</flag>";

				xml = xml + "</response>";
			} catch (Exception e) {
				xml = xml + "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		} else if (strCommand.equalsIgnoreCase("Validate")) {
			try {
				String loan[] = null;
				loan = (request.getParameter("leaveReq_id") != null ? request
						.getParameter("leaveReq_id") : "").split("-");
				year = Integer.parseInt(loan[0]);
				leaveReq_id = Integer.parseInt(loan[1]);
				int leave_sno = Integer.parseInt(loan[2]);
				String sanctioned[] = null, sanctionedsplit[] = null;
				sanctioned = (request.getParameter("sanctioned") != null ? request
						.getParameter("sanctioned") : "").substring(
						0,
						(request.getParameter("sanctioned") != null ? request
								.getParameter("sanctioned") : "").length() - 1)
						.split("-");

				String sanctioned_org[] = null, sanctionedsplit_org[] = null;
				sanctioned_org = (request.getParameter("sanctioned_org") != null ? request
						.getParameter("sanctioned_org") : "")
						.substring(
								0,
								(request.getParameter("sanctioned_org") != null ? request
										.getParameter("sanctioned_org") : "")
										.length() - 1).split("-");

				int sac_Countorg = 0;
				for (int i = 0; i < sanctioned_org.length; i++) {
					sac_Countorg++;
				}
				sanctionedsplit_org = new String[sac_Countorg];
				for (int i = 0; i < sanctioned_org.length; i++) {
					sanctionedsplit_org[i] = sanctioned_org[i];
				}
				// end

				String cond_check = "SELECT LEAVE_APPL_STATUS_ID "
						+ "FROM HRM_LEAVE_APPLN_MST "
						+ "WHERE LEAVE_APPLN_YEAR='" + year + "' "
						+ "AND LEAVE_APPLN_SLNO  ='" + leaveReq_id + "' "
						+ "AND PROCESS_FLOW_ID   ='FR'";
				Statement ssss = connection.createStatement();
				ResultSet rssss = ssss.executeQuery(cond_check);
				String status = "";
				while (rssss.next()) {
					status = rssss.getString("LEAVE_APPL_STATUS_ID");
				}
				System.out.println("master status:::::"+status);
				if(status.equalsIgnoreCase("SAN"))
				{
					
				}
				else {
					sql = "select to_char(DATE_OF_JOIN_DUTY,'dd/mm/yyyy') as DATE_OF_JOIN_DUTY from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR='"
							+ year
							+ "' and LEAVE_APPLN_SLNO='"
							+ leaveReq_id
							+ "'";
					Statement s = connection.createStatement();
					ResultSet rs = s.executeQuery(sql);
					String joindate = "";
					while (rs.next()) {
						joindate = rs.getString("DATE_OF_JOIN_DUTY");
					}
					System.out
							.println(joindate + "precced date" + preceed_date);
					connection.setAutoCommit(false);
					sql = "update HRM_LEAVE_APPROVALS_MST set PROCESS_FLOW_ID=? "
							+ " where LEAVE_APPLN_YEAR       = '"
							+ year
							+ "' "
							+ "AND LEAVE_APPLN_SLNO         = '"
							+ leaveReq_id
							+ "'";
					// System.out.println(sql);

					PreparedStatement st = connection.prepareStatement(sql);
					st.setString(1, "FR");
					st.executeQuery();

					sql = "update HRM_LEAVE_APPLN_MST set LEAVE_APPL_STATUS_ID=? "
							+ " where LEAVE_APPLN_SLNO=? and LEAVE_APPLN_YEAR=?";
					st = connection.prepareStatement(sql);
					st.setString(1, "SAN");
					st.setInt(2, leaveReq_id);
					st.setInt(3, year);
					st.executeUpdate();
					sql = "select max(LEAVE_APPROVAL_ID) AS LEAVEID from HRM_LEAVE_APPROVALS_MST";
					s = connection.createStatement();
					rs = s.executeQuery(sql);
					int approvalId = 0;
					while (rs.next())
						approvalId = rs.getInt("LEAVEID");
					// for loop
					for (int i = 0; i < sanctionedsplit_org.length; i++) {
						String sanctioneddataorg[] = null;
						sanctioneddataorg = sanctionedsplit_org[i].split("/");

						sql = "UPDATE HRM_LEAVE_APPLN_TRN "
								+ "SET NO_OF_DAYS_APPROVED = '"
								+ sanctioneddataorg[2] + "' "
								+ "WHERE LEAVE_APPLN_YEAR       = '" + year
								+ "' " + "AND LEAVE_APPLN_SLNO         = '"
								+ leaveReq_id + "' "
								+ "AND LEAVE_TYPE_ID            = '"
								+ sanctioneddataorg[1] + "'"

						;
						st = connection.prepareStatement(sql);
						st.executeQuery();
					}

				}

				int sac_Count = 0;
				for (int i = 0; i < sanctioned.length; i++) {
					sac_Count++;
				}
				sanctionedsplit = new String[sac_Count];
				for (int i = 0; i < sanctioned.length; i++) {
					sanctionedsplit[i] = sanctioned[i];
				}
				connection.setAutoCommit(false);
				sql = "update HRM_LEAVE_APPROVALS_MST set PROCESS_FLOW_ID=? "
						+ " where LEAVE_APPLN_YEAR       = '" + year + "' "
						+ "AND LEAVE_APPLN_SLNO         = '" + leaveReq_id
						+ "'";
				// System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);

				st.setString(1, "FR");

				st.executeUpdate();

				for (int i = 0; i < sanctionedsplit.length; i++) {
					String sanctioneddata[] = null;
					sanctioneddata = sanctionedsplit[i].split("/");
					sql = "UPDATE HRM_LEAVE_APPLN_EXTN "
							+ "SET LEAVE_APPL_STATUS_ID       ='SAN', "
							+ "  UPDATED_DATE               =clock_timestamp(), "
							+ "  UPDATED_BY_USER_ID         ='" + updatedby
							+ "' " + "WHERE LEAVE_APPLN_YEAR       = '" + year
							+ "' " + "AND LEAVE_APPLN_SLNO         = '"
							+ leaveReq_id + "' "
							+ "AND PROCESS_FLOW_ID          = 'FR' "
							+ "AND LEAVE_APPL_STATUS_ID     = 'APL' "
							+ "AND EXTENSION_SLNO           ='"
							+ sanctioneddata[0] + "' "
							+ "AND LEAVE_TYPE_ID            ='"
							+ sanctioneddata[1] + "'";
					st = connection.prepareStatement(sql);

					st.executeUpdate();
				}

				connection.commit();
				xml = xml + "<response><command>validate</command>";
				xml = xml + "<flag>success</flag>";

				xml = xml + "</response>";
			} catch (SQLException s) {
				try {
					connection.rollback();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("problem is " + s);
				xml = "<response><status>failure</status></response>";
			} catch (Exception e) {
				System.out.println("problem is " + e);
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		} else if (strCommand.equalsIgnoreCase("getApp_Id")) {

			try {
				xml = xml + "<response>";
				String offid = "";
				boolean flag = true;
				boolean isExist = false;
				ResultSet resultSet = null;
				empId = Integer
						.parseInt(request.getParameter("empId") != null ? request
								.getParameter("empId")
								: "");
//				sql="SELECT LEAVE_APPLN_SLNO, " +
//				"  LEAVE_APPLN_YEAR " +
//				"FROM " +
//				"  (SELECT LEAVE_APPLN_SLNO, " +
//				"    LEAVE_APPLN_YEAR, " +
//				"    EMPLOYEE_ID " +
//				"  FROM HRM_LEAVE_APPLN_MST " +
//				"  WHERE employee_id       =?" +
//				"  AND PROCESS_FLOW_ID     ='FR' " +
//				"  AND LEAVE_APPL_STATUS_ID='APL' " +
//				"  ) a " +
//				"LEFT OUTER JOIN " +
//				"  (SELECT LEAVE_APPLN_SLNO AS sno, " +
//				"    LEAVE_APPLN_YEAR       AS apl_year, " +
//				"    EMPLOYEE_ID " +
//				"  FROM HRM_LEAVE_APPROVALS_MST " +
//				"  )c " +
//				"ON a.LEAVE_APPLN_SLNO  =c.sno " +
//				"AND a.LEAVE_APPLN_YEAR =c.apl_year " +
//				"AND a.EMPLOYEE_ID      =c.EMPLOYEE_ID";
//				PreparedStatement preparedStatement = connection.prepareStatement(sql);
//				preparedStatement.setInt(1, empId);
//				resultSet = preparedStatement.executeQuery();
//				while(resultSet.next()){
//					isExist = true;
//				}
				if(!isExist){
					System.out.println("1 check "+isExist);
					
					
					sql="SELECT LEAVE_APPLN_YEAR, " +
					"  LEAVE_APPLN_SLNO, " +
					"  MAX(EXTENSION_SLNO) as EXTENSION_SLNO " +
					"FROM HRM_LEAVE_APPLN_EXTN " +
					"WHERE EMPLOYEE_ID        ='"+empId+"' " +
					"AND process_flow_id      ='FR' " +
					"AND LEAVE_APPL_STATUS_ID<>'SAN' " +
					"AND NO_OF_DAYS_EXTN_APPROVED=0 " +
					"GROUP BY LEAVE_APPLN_YEAR, " +
					"  LEAVE_APPLN_SLNO" 
					
;

//				sql ="SELECT LEAVE_APPLN_YEAR, " +
//				"  LEAVE_APPLN_SLNO, " +
//				"  employee_id " +
//				"FROM HRM_LEAVE_APPLN_MST " +
//				"WHERE PROCESS_FLOW_ID   ='FR' " +
//				"AND LEAVE_APPL_STATUS_ID='APL' " +
//				"AND employee_id         ='"+empId+"' " +
//				"MINUS " +
//				"SELECT LEAVE_APPLN_YEAR, " +
//				"  LEAVE_APPLN_SLNO, " +
//				"  employee_id " +
//				"FROM HRM_LEAVE_APPROVALS_MST" ;
				System.out.println(sql);
				Statement st = connection.createStatement();
				ResultSet rs = st.executeQuery(sql);
				

				xml = xml + "<command>getApp_Id</command>";

				while (rs.next()) {
					if (flag) {
						xml = xml + "<flag>success</flag>";
						flag = false;
					}
					xml = xml + "<record>";
					offid = "Leave Sno: " + rs.getInt("LEAVE_APPLN_SLNO")
							+ " - Year: " + rs.getInt("LEAVE_APPLN_YEAR")+" - Extn Sl.NO :"+rs.getInt("EXTENSION_SLNO");
					xml = xml + "<appid>" + rs.getInt("LEAVE_APPLN_YEAR")+"-"+rs.getInt("LEAVE_APPLN_SLNO")+"-"+rs.getInt("EXTENSION_SLNO")+ "</appid>";
					xml = xml + "<appvalue>" + offid + "</appvalue>";
					xml = xml + "</record>";
				}
				if (flag) {
					xml = xml + "<flag>nodata</flag>";
				}
				}else{
					xml = xml + "<command>getApp_Id</command><flag>isExist</flag>";
				}
				xml = xml + "</response>";

			} catch (Exception e) {
				xml = xml + "<response><status>failure</status></response>";
				e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("getupdateApp_Id")) {

			try {
				String offid = "";
				boolean flag = true;
				// empId =
				// Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");
				int appr_id = Integer.parseInt(request
						.getParameter("approv_id") != null ? request
						.getParameter("approv_id") : "");

				sql = "select LEAVE_APPLN_SLNO,LEAVE_APPLN_YEAR from HRM_LEAVE_APPROVALS_MST where PROCESS_FLOW_ID <>'FR' and LEAVE_APPROVAL_ID='"
						+ appr_id + "'";
				// System.out.println(sql);
				Statement st = connection.createStatement();
				ResultSet rs = st.executeQuery(sql);
				xml = xml + "<response>";

				xml = xml + "<command>getupdateApp_Id</command>";

				while (rs.next()) {
					if (flag) {
						xml = xml + "<flag>success</flag>";
						flag = false;
					}
					xml = xml + "<record>";
					offid = "Sno: " + rs.getInt("LEAVE_APPLN_SLNO")
							+ " - Year: " + rs.getInt("LEAVE_APPLN_YEAR");

					xml = xml + "<appid>" + rs.getInt("LEAVE_APPLN_SLNO") + "-"
							+ rs.getInt("LEAVE_APPLN_YEAR") + "</appid>";
					xml = xml + "<appvalue>" + offid + "</appvalue>";
					xml = xml + "</record>";
				}

				if (flag) {
					xml = xml + "<flag>nodata</flag>";
				}

				xml = xml + "</response>";

			} catch (Exception e) {
				xml = xml + "<response><status>failure</status></response>";
				e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("getapproval_Id")) {

			try {
				boolean flag = true;
				empId = Integer
						.parseInt(request.getParameter("empId") != null ? request
								.getParameter("empId")
								: "");
				// int appr_id =
				// Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");				
				sql="SELECT aa.LEAVE_APPLN_YEAR AS LEAVE_APPLN_YEAR, " +
				"  aa.LEAVE_APPLN_SLNO      AS LEAVE_APPLN_SLNO, " +
				"  MAX(EXTENSION_SLNO)      AS EXTENSION_SLNO, " +
				"  aa.LEAVE_APPROVAL_ID     AS LEAVE_APPROVAL_ID " +
				"FROM " +
				"  (SELECT * " +
				"  FROM HRM_LEAVE_APPROVALS_MST " +
				"  WHERE EMPLOYEE_ID   ='"+empId+"' " +
				"  AND process_flow_id<>'FR' " +
				"  )aa " +
				"INNER JOIN " +
				"  (SELECT * " +
				"  FROM hrm_leave_appln_extn " +
				"  WHERE  " +
				"   LEAVE_APPL_STATUS_ID      <>'SAN' " +
				"  )bb " +
				"ON aa.LEAVE_APPLN_YEAR  =bb.LEAVE_APPLN_YEAR " +
				"AND aa.LEAVE_APPLN_SLNO =bb.LEAVE_APPLN_SLNO " +
				"GROUP BY aa.LEAVE_APPLN_YEAR, " +
				"  aa.LEAVE_APPLN_SLNO, " +
				"  aa.LEAVE_APPROVAL_ID order by  LEAVE_APPROVAL_ID desc";
				// System.out.println(sql);
				Statement st = connection.createStatement();
				ResultSet rs = st.executeQuery(sql);
				xml = xml + "<response>";

				xml = xml + "<command>getApp_Id</command>";

				if (rs.next()) {
					if (flag) {
						xml = xml + "<flag>success</flag>";
						flag = false;
					}
					xml = xml + "<record>";
					// offid="Sno: "+rs.getInt("LEAVE_APPLN_SLNO")+" - Year: "+rs.getInt("LEAVE_APPLN_YEAR");


				String	offid = "Approval Sno: " + rs.getInt("LEAVE_APPROVAL_ID")+ " Leave Slno :"+rs.getInt("LEAVE_APPLN_SLNO")
							+ " - Year: " + rs.getInt("LEAVE_APPLN_YEAR")+" - Extn Sl.NO :"+rs.getInt("EXTENSION_SLNO");
					xml = xml + "<appid>" + rs.getInt("LEAVE_APPLN_YEAR")+"-"+rs.getInt("LEAVE_APPLN_SLNO")+"-"+rs.getInt("EXTENSION_SLNO")+ "</appid>";
					xml = xml + "<appvalue>" + offid + "</appvalue>";
					xml = xml + "</record>";
 
					
				}

				if (flag) {
					xml = xml + "<flag>nodata</flag>";
				}

				xml = xml + "</response>";

			} catch (Exception e) {
				xml = xml + "<response><status>failure</status></response>";
				e.printStackTrace();
			}

		}

		System.out.println(xml);
		pw.write(xml);
		pw.flush();
		pw.close();
	}

}
