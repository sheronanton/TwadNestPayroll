package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class hrm_emp_anual_increment_sanc_serv extends HttpServlet {
	String command = "";
	String xml = "";
	String [] emp_id;
	String [] inc_san;
	String [] basic;
	String [] revised;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
//		Connection con = null;
//		ResultSet res;
//		int cnt=0;
//		try {
//
//			ResourceBundle rs = ResourceBundle
//					.getBundle("Servlets.Security.servlets.Config");
//			String ConnectionString = "";
//
//			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
//			String strdsn = rs.getString("Config.DSN");
//			String strhostname = rs.getString("Config.HOST_NAME");
//			String strportno = rs.getString("Config.PORT_NUMBER");
//			String strsid = rs.getString("Config.SID");
//			String strdbusername = rs.getString("Config.USER_NAME");
//			String strdbpassword = rs.getString("Config.PASSWORD");
//
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
//
//			Class.forName(strDriver.trim());
//			con = DriverManager.getConnection(ConnectionString,
//					strdbusername.trim(), strdbpassword.trim());
//
//			System.out.println("connection success");
//		} catch (Exception e) {
//			System.out.println("Exception in connection..." + e);
//		}
//		ResultSet rs = null;
//		PreparedStatement ps = null;
//		PrintWriter out = response.getWriter();
//		HttpSession session = request.getSession(false);
//		try {
//			if (session == null) {
//				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
//				out.println(xml);
//				System.out.println(xml);
//				out.close();
//				return;
//
//			}
//			System.out.println(session);
//
//		} catch (Exception e) {
//			System.out.println("Redirect Error :" + e);
//		}
//
//		response.setContentType("text/xml");
//		response.setHeader("Cache-Control", "no-cache");
//
//xml="";
//xml="<response>";
//		int sgroup = 0;
//		try {
//			command = request.getParameter("command");
//		
//			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
//			// System.out.println("sgroup is"+sgroup);
//		}
//
//		catch (Exception e) {
//			System.out.println("Exception in assigning..." + e);
//		}
//		System.out.println("assign....." + command);
//		
//		
//		
//		xml=xml+"</response>";
//		System.out.println(xml);
//		out.println(xml);
//		out.close();
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome Annual Servlet");
		Connection con = null;
		ResultSet result = null;
		ResultSet res = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
	
//		try {
//
//			ResourceBundle rs = ResourceBundle
//					.getBundle("Servlets.Security.servlets.Config");
//			String ConnectionString = "";
//
//			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
//			String strdsn = rs.getString("Config.DSN");
//			String strhostname = rs.getString("Config.HOST_NAME");
//			String strportno = rs.getString("Config.PORT_NUMBER");
//			String strsid = rs.getString("Config.SID");
//			String strdbusername = rs.getString("Config.USER_NAME");
//			String strdbpassword = rs.getString("Config.PASSWORD");
//
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
//
//			Class.forName(strDriver.trim());
//			con = DriverManager.getConnection(ConnectionString,
//					strdbusername.trim(), strdbpassword.trim());
//
//			System.out.println("connection success");
//		} catch (Exception e) {
//			System.out.println("Exception in connection..." + e);
//		}
		try {

			 LoadDriver driver = new LoadDriver();
			 con=driver.getConnection();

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
        int count=0;
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		xml="";
        xml="<response>";

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		command=request.getParameter("command");
		if (command.equalsIgnoreCase("getEmployee")) {
			
			xml = xml + "<command>getEmployee</command>";
			
			int unit_id = Integer.parseInt(request.getParameter("unit_code"));
			int off_id = Integer.parseInt(request.getParameter("off_id"));
			String group_id = request.getParameter("group_id");
			String pay_subgroup_id = request.getParameter("pay_subgroup_id");
			int inc_quarter = Integer.parseInt(request.getParameter("inc_quarter"));

			// System.out.println(group_id);
			Calendar cal = Calendar.getInstance();
			int day = cal.get(Calendar.DATE);
			int month = cal.get(Calendar.MONTH) + 1;
			int year = cal.get(Calendar.YEAR);
			if (month == 1 || month == 2 || month == 3) {
				if (inc_quarter == 4)
					year = year - 1;

			}

			try {
				ps = null;
				/*
				 * ps=con.prepareStatement("SELECT qtr.EMPLOYEE_ID, " +
				 * "  emp_name, " + "  DESIGNATION, " + "  BASIC_PAY " +
				 * "FROM ( " + "  (SELECT EMPLOYEE_ID " +
				 * "  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
				 * "  WHERE ACCOUNTING_UNIT_ID    =? " +
				 * "  AND ACCOUNTING_FOR_OFFICE_ID=? " +
				 * "  AND PAY_BILL_GROUP_ID       =? " +
				 * "  AND PAY_BILL_SUBGROUP_ID    =? " + "  )emp " + "JOIN " +
				 * "  (SELECT EMPLOYEE_ID FROM HRM_PAY_EMP_INCREMENT_MST WHERE INCREMENT_QTR=? and EMPLOYEE_ID not in "
				 * +
				 * "(select EMPLOYEE_ID from HRM_PAY_EMP_INC_SANC_TRN where INCREMENT_QTR=? and YEAR_OF_INCREMENT=? and PROCESS_FLOW_ID='FR' and IS_INCREMENT_EFFECTED='Y' )"
				 * + "  )qtr " + "ON qtr.EMPLOYEE_ID=emp.EMPLOYEE_ID " + "JOIN "
				 * + "  (SELECT employee_id AS emp_id, " +
				 * "    employee_prefix " + "    ||' ' " +
				 * "    ||employee_initial " + "    ||'.' " +
				 * "    ||employee_name AS emp_name " +
				 * "  FROM hrm_mst_employees " + "  ) ename " +
				 * "ON qtr.EMPLOYEE_ID=ename.emp_id " + "JOIN " +
				 * "  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting "
				 * + "  )d_id " + "ON qtr.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
				 * "JOIN " +
				 * "  (SELECT EMPLOYEE_ID,BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW "
				 * + "  )basic " + "ON basic.EMPLOYEE_ID=emp.EMPLOYEE_ID " +
				 * "JOIN " +
				 * "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS "
				 * + "  )des " + "ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) "
				 * + "ORDER BY EMPLOYEE_ID");
				 */
				String sql = "SELECT qtr.EMPLOYEE_ID, "
						+ "  emp_name, LEVEL_OF_PAY, "
						+ "  DESIGNATION, "
						+ "  BASIC_PAY, "
						+ "  basic, "
						+ "  coalesce(payflag,NULL,'N',payflag) AS payflag, "
						+ "  HRM_PAY_GET_NEXT_PAYVALUE (basic,LEVEL_OF_PAY) as paynextvalue "
						+ " FROM ( "
						+ "  (SELECT EMPLOYEE_ID "
						+ "  FROM HRM_PAY_BILL_GROUP_EMP_LINK "
						+ "  WHERE ACCOUNTING_UNIT_ID    =? "
						+ "  AND ACCOUNTING_FOR_OFFICE_ID=? "
						+ "  AND PAY_BILL_GROUP_ID       =? "
						+ "  AND PAY_BILL_SUBGROUP_ID    =? "
						+ "  )emp "
						+ " JOIN "
						+ "  (SELECT EMPLOYEE_ID "
						+ "  FROM HRM_PAY_EMP_INCREMENT_MST "
						+ "  WHERE INCREMENT_QTR  =? "
						+ "  AND EMPLOYEE_ID NOT IN "
						+ "    (SELECT EMPLOYEE_ID "
						+ "    FROM HRM_PAY_EMP_INC_SANC_TRN "
						+ "    WHERE INCREMENT_QTR      =? "
						+ "    AND YEAR_OF_INCREMENT    =? "
						+ "    AND PROCESS_FLOW_ID      ='FR' "
						+ "    AND IS_INCREMENT_EFFECTED='Y' "
						+ "    ) "
						+ "  )qtr "
						+ " ON qtr.EMPLOYEE_ID=emp.EMPLOYEE_ID "
						+ " JOIN "
						+ "  (SELECT employee_id AS emp_id, "
						+ "    employee_prefix "
						+ "    ||' ' "
						+ "    ||employee_initial "
						+ "    ||'.' "
						+ "    ||employee_name AS emp_name "
						+ "  FROM hrm_mst_employees "
						+ "  ) ename "
						+ " ON qtr.EMPLOYEE_ID=ename.emp_id "
						+ " JOIN "
						+ "  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting "
						+ "  )d_id "
						+ " ON qtr.EMPLOYEE_ID=d_id.EMPLOYEE_ID "
						+ " JOIN "
						+ "  (SELECT EMPLOYEE_ID,BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW "
						+ "  )basic "
						+ " ON basic.EMPLOYEE_ID=emp.EMPLOYEE_ID "
						+ " LEFT OUTER JOIN "
						+ "  (SELECT MAX(pay_fixation_id) AS pay_fixation_id, "
						+ "    EMPLOYEE_ID "
						+ "  FROM HRM_PAY_EMP_PAYFIX_MST_7TH "
						+ "  GROUP BY EMPLOYEE_ID "
						+ "  )a "
						+ " ON qtr.EMPLOYEE_ID=a.EMPLOYEE_ID "
						+ " LEFT OUTER JOIN "
						+ "  (SELECT pay_fixation_id, "
						+ "    LEVEL_OF_PAY, "
						+ "    BASIC_PAY AS Basic, "
						+ "    'Y'       AS payflag "
						+ "  FROM HRM_PAY_EMP_PAYFIX_MST_7TH "
						+ "  )b "
						+ " ON A.pay_fixation_id=b.pay_fixation_id "
						+ " JOIN "
						+ "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS "
						+ "  )des "
						+ " ON d_id.DESIGNATION_ID=des.DESIGNATION_ID) "
						+ " ORDER BY EMPLOYEE_ID";

				System.out.println("--------->" + sql);

				System.out.println("unit_id-->" + unit_id + "-->" + off_id);
				System.out.println("group_id-->" + group_id + "-->"
						+ pay_subgroup_id);
				System.out.println("inc_quarter-->" + inc_quarter + "-->"
						+ inc_quarter + "---->" + year);
				ps = con.prepareCall(sql);
				ps.setInt(1, unit_id);
				ps.setInt(2, off_id);
				ps.setString(3, group_id);
				ps.setString(4, pay_subgroup_id);
				ps.setInt(5, inc_quarter);
				ps.setInt(6, inc_quarter);
				ps.setInt(7, year);
				res = ps.executeQuery();
				while (res.next()) {
					xml = xml + "<count>";
					xml = xml + "<EMPLOYEE_ID>" + res.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<emp_name>" + res.getString("emp_name")
							+ "</emp_name>";
					xml = xml + "<DESIGNATION>" + res.getString("DESIGNATION")
							+ "</DESIGNATION>";
					xml = xml + "<BASIC_PAY>" + res.getInt("BASIC_PAY")
							+ "</BASIC_PAY>";
					xml = xml + "<basic>" + res.getInt("basic") + "</basic>";
					xml = xml + "<payflag>" + res.getString("payflag")
							+ "</payflag>";
					xml = xml + "<paynextvalue>" + res.getInt("paynextvalue")
							+ "</paynextvalue>";
					xml = xml + "</count>";
					cnt++;
				}
				if (cnt > 0)
					xml = xml + "<flag>success</flag>";
				else
					xml = xml + "<flag>failure</flag>";
			} catch (Exception e) {
				System.out.println(e);
				xml = xml + "<flag>failure</flag>";
			}

		}
		if (command.equalsIgnoreCase("add")) {
			xml = xml + "<command>add</command>";
			try {
				Calendar cal = Calendar.getInstance();
				int day = cal.get(Calendar.DATE);
				int month = cal.get(Calendar.MONTH) + 1;
				int year = cal.get(Calendar.YEAR);

				emp_id = request.getParameterValues("emp_id");
				inc_san = request.getParameterValues("inc_san");
				basic = request.getParameterValues("basic");
				revised = request.getParameterValues("revised");
				
				int off_id = Integer.parseInt(request.getParameter("off_id"));				
				int inc_quarter = Integer.parseInt(request.getParameter("inc_quarter"));
				String san_pro_no = request.getParameter("san_pro_no");
				String san_pro_date = request.getParameter("san_pro_date");
				String effect_Date = request.getParameter("effect_date");
				int unit_id = Integer.parseInt(request.getParameter("unit_code"));
				
				if (month == 1 || month == 2 || month == 3) {
					if (inc_quarter == 4)
						year = year - 1;

				}
				

				for (int i = 0; i < emp_id.length; i++) {
					// String employee_id=emp_id[i];
					ps1 = con
							.prepareStatement("SELECT   PROCESS_FLOW_ID,IS_INCREMENT_EFFECTED FROM HRM_PAY_EMP_INC_SANC_TRN where EMPLOYEE_ID=? and YEAR_OF_INCREMENT=? and INCREMENT_QTR=?");
					ps1.setString(1, emp_id[i]);
					ps1.setInt(2, year);
					ps1.setInt(3, inc_quarter);
					result = ps1.executeQuery();
					if (result.next()) {
						if (result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("CR")) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_EMP_INC_SANC_TRN "
									+ "SET IS_INCREMENT_EFFECTED = ?,"
									+ "BASIC_PAY_VALUE=?,"
									+ "REVISED_PAY_VALUE=?, "
									+ "  UPDATED_BY_USER_ID      = ?, "
									+ "  UPDATED_DATE            =  clock_timestamp(), "
									+ " PROCESS_FLOW_ID       = ?, OFFICE_ID=?, DATE_EFFECTIVE_FROM=to_date(?,'dd/mm/yyyy') , SAN_PROC_DATE=to_date(?,'dd/mm/yyyy'), SANC_PROC_NO=?  where EMPLOYEE_ID=? "
									+ "AND YEAR_OF_INCREMENT     =? "
									+ "AND INCREMENT_QTR         =? "
									+ "AND ACCOUNTING_UNIT_ID    =?");

							ps.setString(1, inc_san[i]);
							ps.setInt(2, Integer.parseInt(basic[i]));
							ps.setInt(3, Integer.parseInt(revised[i]));
							ps.setString(4, updatedby);
							ps.setString(5, "CR");
							ps.setInt(6, off_id);
							ps.setString(7, effect_Date);
							ps.setString(8, san_pro_date);
							ps.setString(9, san_pro_no);
							ps.setString(10, emp_id[i]);
							ps.setInt(11, year);
							ps.setInt(12, inc_quarter);
							ps.setInt(13, unit_id);
							// ps.setInt(7, month);
							ps.executeUpdate();
							con.commit();
							cnt++;
							// }
							
						}
					} else {
						ps = null;
						ps = con.prepareStatement("INSERT "
								+ "INTO HRM_PAY_EMP_INC_SANC_TRN "
								+ "  ( "
								+ "    EMPLOYEE_ID, "
								+ "    YEAR_OF_INCREMENT, "
								+ "    INCREMENT_QTR, "
								+ "    SANC_PROC_NO, "
								+ "    SAN_PROC_DATE, "
								+ "    IS_INCREMENT_EFFECTED, "
								+ "    UPDATED_BY_USER_ID, "
								+ "    UPDATED_DATE, "
								+ "    PROCESS_FLOW_ID, "
								+ "BASIC_PAY_VALUE,"
								+ "REVISED_PAY_VALUE,OFFICE_ID,DATE_EFFECTIVE_FROM,ACCOUNTING_UNIT_ID"
								+ "  ) " + "  VALUES " + "  ( " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, "
								+ "    to_date(?,'dd/MM/yyyy'), " +

								"    ?, " + "    ?, " + "    clock_timestamp(), "
								+ "    ?,?,? ,?,to_date(?,'dd/mm/yyyy'),?"
								+ "  )");
						ps.setString(1, emp_id[i]);
						ps.setInt(2, year);
						ps.setInt(3, inc_quarter);
						ps.setString(4, san_pro_no);
						ps.setString(5, san_pro_date);

						ps.setString(6, inc_san[i]);
						ps.setString(7, updatedby);
						ps.setString(8, "CR");
						ps.setInt(9, Integer.parseInt(basic[i]));
						ps.setInt(10, Integer.parseInt(revised[i]));
						ps.setInt(11, off_id);
						ps.setString(12, effect_Date);
						ps.setInt(13, unit_id);
						ps.executeUpdate();
						con.commit();
						cnt++;
					}
				}
				//System.out.println(cnt);
				if (cnt > 0)
					xml = xml + "<flag>success</flag>";
				else
					xml = xml + "<flag>failure</flag>";
				// ps.close();
				// con.commit();
			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}

		}
		if(command.equalsIgnoreCase("validate")){
			  xml = xml+"<command>validate</command>";
			    try {
			    	  Calendar cal = Calendar.getInstance();
			          int day = cal.get(Calendar.DATE);
			    	  int month = cal.get(Calendar.MONTH) + 1;
			    	  int year = cal.get(Calendar.YEAR);
			       
			        emp_id=request.getParameterValues("emp_id");
			        inc_san=request.getParameterValues("inc_san");
			        basic=request.getParameterValues("basic");
			        revised=request.getParameterValues("revised");
			        int unit_id=Integer.parseInt(request.getParameter("unit_code"));
					int off_id=Integer.parseInt(request.getParameter("off_id"));			
//					int group_id=Integer.parseInt(request.getParameter("group_id"));			
//					int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));				
					int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
					String san_pro_no=request.getParameter("san_pro_no");
					String san_pro_date =request.getParameter("san_pro_date");
					String effect_date=request.getParameter("effect_date");
				      if(month==1 || month==2 || month==3){
		    	    	  if(inc_quarter==4)
		    	    		  year=year-1;
		    	    	  
		    	      }
				for (int i = 0; i < emp_id.length; i++) {
					ps1 = con
							.prepareStatement("SELECT   PROCESS_FLOW_ID,IS_INCREMENT_EFFECTED FROM HRM_PAY_EMP_INC_SANC_TRN where EMPLOYEE_ID=? and YEAR_OF_INCREMENT=? and INCREMENT_QTR=?");
					ps1.setString(1, emp_id[i]);
					ps1.setInt(2, year);
					ps1.setInt(3, inc_quarter);
					result = ps1.executeQuery();
					if (result.next()) {
						if (result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("CR") && inc_san[i].equalsIgnoreCase("Y")) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_EMP_INC_SANC_TRN "
									+ "SET IS_INCREMENT_EFFECTED = ?,"
									+ "BASIC_PAY_VALUE=?,"
									+ "REVISED_PAY_VALUE=?, "
									+ "  UPDATED_BY_USER_ID      = ?, "
									+ "  UPDATED_DATE            =  clock_timestamp(), "
									+ " PROCESS_FLOW_ID       = ?, OFFICE_ID=?, DATE_EFFECTIVE_FROM=to_date(?,'dd/mm/yyyy') , SAN_PROC_DATE=to_date(?,'dd/mm/yyyy'), SANC_PROC_NO=?  where EMPLOYEE_ID=? "
									+ "AND YEAR_OF_INCREMENT     =? "
									+ "AND INCREMENT_QTR         =?  "
									+ "AND ACCOUNTING_UNIT_ID    =?");

							ps.setString(1, inc_san[i]);
							ps.setInt(2, Integer.parseInt(basic[i]));
							ps.setInt(3, Integer.parseInt(revised[i]));
							ps.setString(4, updatedby);
							ps.setString(5, "FR");
							ps.setInt(6, off_id);
							ps.setString(7, effect_date);
							ps.setString(8, san_pro_date);
							ps.setString(9, san_pro_no);
							ps.setString(10, emp_id[i]);
							ps.setInt(11, year);
							ps.setInt(12, inc_quarter);
							ps.setInt(13, unit_id);
							// ps.setInt(7, month);
							ps.executeUpdate();
							con.commit();
							cnt++;
							// }
						} else if (result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("CR") && inc_san[i].equalsIgnoreCase("N")) {
							ps = null;
							ps = con.prepareStatement("UPDATE HRM_PAY_EMP_INC_SANC_TRN "
									+ "SET IS_INCREMENT_EFFECTED = ?,"
									+ "BASIC_PAY_VALUE=?,"
									+ "REVISED_PAY_VALUE=?, "
									+ "  UPDATED_BY_USER_ID      = ?, "
									+ "  UPDATED_DATE            =  clock_timestamp(), "
									+ " PROCESS_FLOW_ID       = ?,OFFICE_ID=?, DATE_EFFECTIVE_FROM=to_date(?,'dd/mm/yyyy') where EMPLOYEE_ID=? "
									+ "AND YEAR_OF_INCREMENT     =? "
									+ "AND INCREMENT_QTR         =? "
									+ "AND ACCOUNTING_UNIT_ID    =?");

							ps.setString(1, inc_san[i]);
							ps.setInt(2, Integer.parseInt(basic[i]));
							ps.setInt(3, Integer.parseInt(revised[i]));
							ps.setString(4, updatedby);
							ps.setString(5, "CR");
							ps.setInt(6, off_id);
							ps.setString(7, effect_date);
							ps.setString(8, emp_id[i]);
							ps.setInt(9, year);
							ps.setInt(10, inc_quarter);
							ps.setInt(11, unit_id);
							// ps.setInt(7, month);
							ps.executeUpdate();
							con.commit();
							cnt++;
							// }
						}
					} else {

						String fl = "";
						if (inc_san[i].equalsIgnoreCase("N"))
							fl = "CR";
						else
							fl = "FR";

						ps = null;
						ps = con.prepareStatement("INSERT "
								+ "INTO HRM_PAY_EMP_INC_SANC_TRN "
								+ "  ( "
								+ "    EMPLOYEE_ID, "
								+ "    YEAR_OF_INCREMENT, "
								+ "    INCREMENT_QTR, "
								+ "    SANC_PROC_NO, "
								+ "    SAN_PROC_DATE, "
								+ "    IS_INCREMENT_EFFECTED, "
								+ "    UPDATED_BY_USER_ID, "
								+ "    UPDATED_DATE, "
								+ "    PROCESS_FLOW_ID, "
								+ "BASIC_PAY_VALUE,"
								+ "REVISED_PAY_VALUE,OFFICE_ID, DATE_EFFECTIVE_FROM , ACCOUNTING_UNIT_ID    "
								+ "  ) " + "  VALUES " + "  ( " + "    ?, "
								+ "    ?, " + "    ?, " + "    ?, "
								+ "    to_date(?,'dd/MM/yyyy'), " +

								"    ?, " + "    ?, " + "    clock_timestamp(), "
								+ "    ?,?,? ,?,to_date(?,'dd/mm/yyyy'),?"
								+ "  )");
						ps.setString(1, emp_id[i]);
						ps.setInt(2, year);
						ps.setInt(3, inc_quarter);
						ps.setString(4, san_pro_no);
						ps.setString(5, san_pro_date);

						ps.setString(6, inc_san[i]);
						ps.setString(7, updatedby);
						ps.setString(8, fl);
						ps.setInt(9, Integer.parseInt(basic[i]));
						ps.setInt(10, Integer.parseInt(revised[i]));
						ps.setInt(11, off_id);
						ps.setString(12, effect_date);
						ps.setInt(13, unit_id);
						ps.executeUpdate();
						con.commit();
						cnt++;
					}
				}
			        if(cnt>0)
			            xml=xml+"<flag>success</flag>";
			        else
			        	xml=xml+"<flag>failure</flag>";

			    } catch (Exception e) {
			    	xml=xml+"<flag>failure</flag>";
			        e.printStackTrace();
			    }
		}

		if (command.equalsIgnoreCase("getRecords")) {
			xml = "";
			xml = "<response>";
			String pay_subgroup_id = request.getParameter("pay_subgroup_id");
			int off_id = Integer.parseInt(request.getParameter("off_id"));
			String group_id = request.getParameter("group_id");
			int unit_code = Integer.parseInt(request.getParameter("unit_code"));
			int inc_quarter = Integer.parseInt(request.getParameter("inc_quarter"));
			Calendar cal = Calendar.getInstance();
			int day = cal.get(Calendar.DATE);
			int month = cal.get(Calendar.MONTH) + 1;
			int year = cal.get(Calendar.YEAR);
			if (month == 1 || month == 2 || month == 3) {
				if (inc_quarter == 4)
					year = year - 1;

			}

			try {
				xml = xml + "<command>getRecords</command>";
				ps = con.prepareStatement("SELECT mst.Employee_Id ,"
						+ "Sanc_Proc_No, "
						+ " San_Proc_Date,  "
						+ "Is_Increment_Effected,"
						+ "Process_Flow_Id ,DATE_EFFECTIVE_FROM  "
						+ "FROM "
						+ "  (SELECT Employee_Id, "
						+ "    Sanc_Proc_No, "
						+ "    San_Proc_Date, "
						+ "    Is_Increment_Effected, "
						+ "    Process_Flow_Id,TO_CHAR(DATE_EFFECTIVE_FROM,'DD/MM/YYYY') AS DATE_EFFECTIVE_FROM "
						+ "  FROM HRM_PAY_EMP_INC_SANC_TRN "
						+ "  WHERE Increment_Qtr  =? "
						+ "  AND Year_Of_Increment=? And PROCESS_FLOW_ID!='FR' "
						+ "  )Mst " + "JOIN " + "  (SELECT Employee_Id "
						+ "  FROM Hrm_Pay_Bill_Group_Emp_Link "
						+ "  WHERE Accounting_Unit_Id    =? "
						+ "  AND Accounting_For_Office_Id=? "
						+ "  AND Pay_Bill_Group_Id       =? "
						+ "  AND Pay_Bill_Subgroup_Id    = ? " +

						"  )Emp " + "ON Emp.Employee_Id=Mst.Employee_Id "
						+ "ORDER BY Employee_Id");
				ps.setInt(1, inc_quarter);
				ps.setInt(2, year);
				ps.setInt(3, unit_code);
				ps.setInt(4, off_id);
				ps.setString(5, group_id);
				ps.setString(6, pay_subgroup_id);
				result = ps.executeQuery();
				while (result.next()) {
					// xml=xml+"<count>";
					xml = xml + "<count><SANC_PROC_NO>"
							+ result.getString("Sanc_Proc_No")
							+ "</SANC_PROC_NO>";
					java.sql.Date h_date = result.getDate("San_Proc_Date");
					SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
					
					xml = xml + "<SAN_PROC_DATE>" + dateF.format(h_date)
							+ "</SAN_PROC_DATE>";
					xml = xml + "<EMPLOYEE_ID>"
							+ result.getString("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<IS_INCREMENT_EFFECTED>"
							+ result.getString("Is_Increment_Effected")
							+ "</IS_INCREMENT_EFFECTED>";
					xml = xml + "<PROCESS_FLOW_ID>"
							+ result.getString("Process_Flow_Id")
							+ "</PROCESS_FLOW_ID>";
					xml = xml + "<DATE_EFFECT>"
							+ result.getString("DATE_EFFECTIVE_FROM")
							+ "</DATE_EFFECT>";

					xml = xml + "</count>";
					cnt++;
				}
				if (cnt > 0)
					xml = xml + "<flag>success</flag>";
				else
					xml = xml + "<flag>failure</flag>";

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
		}

	
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
