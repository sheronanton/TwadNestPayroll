package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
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

public class Local_Institution_branch_master extends HttpServlet {
	/**
	 * 
	 */
	ResultSet rs = null, rss = null, rsss = null;
	PreparedStatement ps = null, pss = null, psss = null;
	Connection con = null;
	String xml1 = "", xml2 = "", xmllo = "", xml3 = "",xml="";
	//String xml = "";
	private static final long serialVersionUID = 1L;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection connection = null;
		Statement statement = null;

		ResultSet results3 = null;
		PreparedStatement ps = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		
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
			if (strCommand.equalsIgnoreCase("Get")) {
				xml = "Database Service not Available";
			} else {
				xml = "<response><status>success</status><value>databaseError</value></response>";
			}
			pw.write(xml);
			pw.flush();
			pw.close();
			System.out.println("databse connection error");
			return;
		}

	//url = "../../../../HRM_Pay_local_inst_branch?command=get&acc_no="+ acc_no+"&cata_type="+cata_type+"&cata_sub_type="+cata_sub_type;
		if (strCommand.equalsIgnoreCase("get")) {
			int acc_no;
			acc_no = Integer.parseInt(request.getParameter("acc_no"));
			String cata_type;
			cata_type = request.getParameter("cata_type");
			String cata_sub_type;
			cata_sub_type = request.getParameter("cata_sub_type");
			xmllo = "";
			xmllo = "<response><command>get</command>";
			System.out.println("under get");
			try {
				datas(connection,acc_no, cata_type, cata_sub_type);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			xmllo = xmllo + "</response>";
			//pw.println(xmllo);
			System.out.println(xmllo);
			xml=xmllo;
		}else if (strCommand.equalsIgnoreCase("get1")) {
			int acc_no;
			acc_no = Integer.parseInt(request.getParameter("acc_no"));
			String cata_type;
			cata_type = request.getParameter("cata_type");
			String cata_sub_type;
			cata_sub_type = request.getParameter("cata_sub_type");
			xml1 = "";
			xml1 = "<response><command1>get1</command1>";
			System.out.println("under get1");
			datas1(connection,acc_no, cata_type, cata_sub_type);
			xml1 = xml1 + "</response>";
			//pw.println(xml1);
			System.out.println(xml1);
			xml=xml1;
		}else if (strCommand.equalsIgnoreCase("submitt")) {
			xml2 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			String updatedby = (String) session.getAttribute("UserId");
			//String dojj = "";
			//dojj = request.getParameter("doj");
			//java.sql.Date f1 = null;
		//	String dateString1 = dojj;
			//java.util.Date d1 = null;

			//if (dojj == "") {

			//	f1 = null;

			//} else {
				//System.out.println("before converting date");
//
			//	SimpleDateFormat dateFormat1 = new SimpleDateFormat(
				//		"dd/MM/yyyy");

				//try {
				//	d1 = dateFormat1.parse(dojj.trim());
			//	} catch (ParseException e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				//}
				//dateFormat1.applyPattern("yyyy-MM-dd");
				//dateString1 = dateFormat1.format(d1);
				//f1 = java.sql.Date.valueOf(dateString1);
				//System.out.println(f1);
			//}

			String subs = "";
			if (some == "0") {
				subs = "nullpass";
			} else {
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);

			}
			//int bnk;
			//bnk = Integer.parseInt(request.getParameter("bnk"));

			// System.out.println(name.substring(0,5)); .length();
			int off_id;
			off_id = Integer.parseInt(request.getParameter("off_id"));
			int acc_no;
			acc_no = Integer.parseInt(request.getParameter("acc_no"));
			String cata_type;
			cata_type = request.getParameter("cata_type");
			String cata_sub_type;
			cata_sub_type = request.getParameter("cata_sub_type");

			xml2 = "<response><command2>submit</command2>";
			System.out.println("under submit");
			datas2(connection, off_id,acc_no, cata_sub_type,subs, updatedby);
			xml2 = xml2 + "</response>";
			//out.println(xml2);
			System.out.println(xml2);
			xml="";
			xml=xml2;
		}else if (strCommand.equalsIgnoreCase("validate")) {
			xml3 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			int off_id;
			off_id = Integer.parseInt(request.getParameter("off_id"));
			int acc_no;
			acc_no = Integer.parseInt(request.getParameter("acc_no"));
			String cata_type;
			cata_type = request.getParameter("cata_type");
			String cata_sub_type;
			cata_sub_type = request.getParameter("cata_sub_type");
			String updatedby = (String) session.getAttribute("UserId");

			String subs = "";
			if (some == "0") {
				subs = "nullpass";
			} else {
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);

			}
			//int bnk;
			//bnk = Integer.parseInt(request.getParameter("bnk"));
			int off_id1;
			off_id1 = Integer.parseInt(request.getParameter("off_id"));
			// System.out.println(name.substring(0,5)); .length();

			xml3 = "<response><command3>validate</command3>";
			System.out.println("under submit");
			datas33(connection,  off_id,acc_no, cata_sub_type,subs, updatedby);
			xml3 = xml3 + "</response>";
			//out.println(xml3);
			System.out.println(xml3);
			xml="";
			xml=xml3;
		}
		int count = 0;
		String txtOffId = "", institutionName = "", categoryname = "", selectBranch = "";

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
		try {
			connection.setAutoCommit(false);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		// System.out.println("##########554545##Enter servlet");
		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				txtOffId = request.getParameter("txtOffId") != null ? request
						.getParameter("txtOffId").trim() : "";
				txtOffId = txtOffId.replaceAll(" ", "");
				String Acc_unit_code = request.getParameter("Acc_unit_code") != null ? request
						.getParameter("Acc_unit_code").trim() : "";

				institutionName = request.getParameter("institutionName");
				selectBranch = request.getParameter("selectBranch");
				selectBranch = selectBranch.substring(0,
						selectBranch.length() - 1);
				String branch[] = null;
				branch = selectBranch.split(",");
				sql = "delete from HRM_PAY_LOCAL_INSTN_BRANCH_MST where OFFICE_ID='"
						+ txtOffId
						+ "' and INSTN_ID='"
						+ institutionName
						+ "' ";
				System.out.println(sql);
				Statement sts = connection.createStatement();
				xml = xml + "<response>";

				ResultSet rs = sts.executeQuery(sql);
				PreparedStatement st = null;
				sql = "insert into HRM_PAY_LOCAL_INSTN_BRANCH_MST (OFFICE_ID,ACCOUNTING_UNIT_ID,INSTN_ID,INSTN_BRANCH_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)"
						+ "values(?,?,?,?,?,clock_timestamp(),?)";
				for (int i = 0; i < branch.length; i++) {

					// System.out.println("dd"+sql);
					st = connection.prepareStatement(sql);
					st.setString(1, txtOffId);
					st.setString(2, Acc_unit_code);
					st.setString(3, institutionName);
					st.setString(4, branch[i]);
					st.setString(5, updatedby);
					// st.setTimestamp(6, ts);
					st.setString(6, "CR");
					st.executeQuery();
				}
				// Insert bank details

				xml = "<response><status>success</status><value>added</value></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("Get")) {
			try {
			} catch (Exception e) {
				try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				e.printStackTrace();
			}

		}

		else if (strCommand.equalsIgnoreCase("getInstitution")) {

			try {

				categoryname = request.getParameter("categoryname") != null ? request
						.getParameter("categoryname") : "";
						xml="";
				sql = "select instn_id,instn_name from  hrm_pay_instn_mst where instn_category='"
						+ categoryname + "' and process_flow_status_id='FR' ";
				System.out.println(sql);
				Statement st = connection.createStatement();
				xml = xml + "<response>";

				ResultSet rs = st.executeQuery(sql);
				// System.out.println( "8888"+rs.next());

				while (rs.next()) {
					xml = xml + "<record>";
					// System.out.println(sql);
					xml = xml + "<branchId>" + rs.getString("instn_id")
							+ "</branchId>";
					xml = xml + "<BANK_BRANCH_NAME>"
							+ rs.getString("instn_name")
							+ "</BANK_BRANCH_NAME>";
					xml = xml + "</record>";
				}

				xml = xml + "</response>";
			} catch (Exception e) {
				xml = xml + "<response><status>failure</status></response>";
				e.printStackTrace();
			}

		} else if (strCommand.equalsIgnoreCase("getBranches")) {

			try {

				institutionName = request.getParameter("institutionName") != null ? request
						.getParameter("institutionName") : "";

				sql = "select instn_branch_id,instn_branch_name from  hrm_pay_instn_branch_mst where instn_id='"
						+ institutionName + "' and process_flow_status_id='FR'";
				System.out.println(sql);
				Statement st = connection.createStatement();
				xml = xml + "<response>";

				ResultSet rs = st.executeQuery(sql);
				// System.out.println( "8888"+rs.next());

				while (rs.next()) {
					xml = xml + "<record>";
					// System.out.println(sql);
					xml = xml + "<branchId>" + rs.getString("instn_branch_id")
							+ "</branchId>";
					xml = xml + "<BANK_BRANCH_NAME>"
							+ rs.getString("instn_branch_name")
							+ "</BANK_BRANCH_NAME>";
					xml = xml + "</record>";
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
	public void datas2(Connection con,int off_id, int acc,String bnk, String some, String updatedby) {

		try {
			System.out.println("offic_id"+off_id+"acc"+acc+"bnk"+bnk+"some  "+some+"updatedby  "+updatedby);
			psss = con.prepareStatement("DELETE " +
							"FROM " +
							"  HRM_PAY_LOCAL_INSTN_BRANCH_MST " +
							"WHERE " +
							"  ACCOUNTING_UNIT_ID=? " +
							"AND INSTN_ID        =? " +
							"AND PROCESS_FLOW_ID<>'FR'");
			psss.setInt(1,acc);
			psss.setString(2,bnk);
			try {
				psss.executeUpdate();
			} catch (Exception e) {
				e.printStackTrace();
			}
			psss.close();
			con.commit();
			System.out.println("successfully deleted");
			// System.out.println("my input "+some);

			if (some == "nullpass") {
				System.out.println("no selection");
				xml2 = xml2 + "<flag2>success</flag2>";
			} else {

				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					String nnn = "";
					nnn = elements[j];
					// System.out.println(nnn);
					int val = 0;

					pss = con
							.prepareStatement(
									"SELECT " +
									"  COUNT(INSTN_BRANCH_ID) " +
									"FROM " +
									"  hrm_pay_local_instn_branch_mst " +
									"WHERE " +
									"  INSTN_BRANCH_ID     =? " +
									"AND ACCOUNTING_UNIT_ID=? " +
									"AND INSTN_ID          =?");
					pss.setString(1,nnn);
					pss.setInt(2,acc);
					pss.setString(3,bnk);
					
					rss = pss.executeQuery();
					String value = "";
					while (rss.next()) {

						val = rss.getInt(1);
						System.out.println("value" + val);

					}
//int off_id, int acc,String bnk, String some, String updatedby
					if (val == 1) {
						System.out.println("already inserted");

					} else {
						psss = con
								.prepareStatement("INSERT " +
										"INTO " +
										"  HRM_PAY_LOCAL_INSTN_BRANCH_MST " +
										"  ( " +
										"    OFFICE_ID, " +
										"    ACCOUNTING_UNIT_ID, " +
										"    INSTN_ID, " +
										"    INSTN_BRANCH_ID, " +
										"    UPDATED_BY_USER_ID, " +
										"    UPDATED_DATE, " +
										"    PROCESS_FLOW_ID " +
										"  ) " +
										"  VALUES " +
										"  ( " +
										"    ?, " +
										"    ?, " +
										"    ?, " +
										"    ?, " +
										"    ?, " +
										"    clock_timestamp(), " +
										"    'CR' " +
										"  )");
						psss.setInt(1, off_id);
						psss.setInt(2, acc);
						psss.setString(3, bnk);
						psss.setString(4, nnn);
						psss.setString(5, updatedby);
						//psss.setDate(5, f1);

						try {
							psss.executeUpdate();
						} catch (SQLException e) {
							xml2 = xml2 + "<flag2>failure</flag2>";
							e.printStackTrace();
						}
					}
				}

				psss.close();
				con.commit();

				xml2 = xml2 + "<flag2>success</flag2>";

			}

		}

		catch (Exception e) {
			xml2 = xml2 + "<flag2>failure</flag2>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}
	public void datas33(Connection con,int off_id, int acc,String bnk, String some, String updatedby) {
		System.out.println("offic_id"+off_id+"acc"+acc+"bnk"+bnk+"some  "+some+"updatedby  "+updatedby);
		try {

			if (some == "nullpass") {

				System.out.println("no selection so record deleted");
				xml3 = xml3 + "<flag3>success</flag3>";
			} else {
				// System.out.println("my input "+some);
				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					String nnn = "";
					nnn = elements[j];
					// System.out.println(nnn);

					psss = con
							.prepareStatement("UPDATE " +
									"  HRM_PAY_LOCAL_INSTN_BRANCH_MST " +
									"SET " +
									"  PROCESS_FLOW_ID   ='FR', " +
									"  updated_by_user_id='"         
									+ updatedby         
									+ "', " +
									"  updated_date      =clock_timestamp() " +
									"WHERE " +
									"  accounting_unit_id=? " +
									"AND INSTN_ID        =? " +
									"AND INSTN_BRANCH_ID =?");
					psss.setInt(1, acc);
					psss.setString(2, bnk);
					psss.setString(3, nnn);

					try {
						psss.executeUpdate();
					} catch (SQLException e) {
						xml3 = xml3 + "<flag3>failure</flag3>";
						e.printStackTrace();
					}
				}

				psss.close();
				con.commit();

				xml3 = xml3 + "<flag3>success</flag3>";

			}
		}

		catch (Exception e) {
			xml3 = xml3 + "<flag3>failure</flag3>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}
	public void datas1(Connection con,int acc, String bnk, String dist) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			
			System.out.print("acc"+acc+"bnk"+bnk+"dist "+dist);
			//String sqlsd="SELECT aa.INSTN_BRANCH_ID, bb.INSTN_BRANCH_NAME    , aa.PROCESS_FLOW_ID  FROM (SELECT a.INSTN_BRANCH_ID, a.PROCESS_FLOW_ID FROM hrm_pay_local_instn_branch_mst a WHERE accounting_unit_id=? AND instn_id =? ORDER BY INSTN_BRANCH_ID  )aa LEFT OUTER JOIN  (SELECT * FROM HRM_PAY_INSTN_BRANCH_MST )bb    ON aa.INSTN_BRANCH_ID=bb.INSTN_BRANCH_ID";
			//System.out.println(sqlsd);
			pss = con
					.prepareStatement("SELECT " +
							"  aa.INSTN_BRANCH_ID, " +
							"  bb.INSTN_BRANCH_NAME , " +
							"  aa.PROCESS_FLOW_ID " +
							"FROM " +
							"  ( " +
							"    SELECT " +
							"      a.INSTN_BRANCH_ID, " +
							"      a.PROCESS_FLOW_ID " +
							"    FROM " +
							"      hrm_pay_local_instn_branch_mst a " +
							"    WHERE " +
							"      accounting_unit_id=? " +
							"    AND instn_id        =? " +
							"    ORDER BY " +
							"      INSTN_BRANCH_ID " +
							"  ) " +
							"  aa " +
							"LEFT OUTER JOIN " +
							"  ( " +
							"    SELECT " +
							"      * " +
							"    FROM " +
							"      HRM_PAY_INSTN_BRANCH_MST " +
							"  ) " +
							"  bb " +
							"ON " +
							"  aa.INSTN_BRANCH_ID=bb.INSTN_BRANCH_ID");
			pss.setInt(1,acc);
			pss.setString(2, dist);
			rss = pss.executeQuery();

			xml1 = xml1 + "<flag1>success</flag1>";

			while (rss.next()) {

				xml1 = xml1 + "<bank_name1>" + rss.getString("INSTN_BRANCH_NAME")
						+ "</bank_name1>";
				xml1 = xml1 + "<bank_id1>" + rss.getInt("INSTN_BRANCH_ID")
						+ "</bank_id1>";
				xml1 = xml1 + "<process_flow_id1>"
						+ rss.getString("PROCESS_FLOW_ID")
						+ "</process_flow_id1>";

			}

		}

		catch (SQLException e) {
			xml1 = xml1 + "<flag1>failure</flag1>";
			e.printStackTrace();
		}
		try {
			rss.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}
	public void datas(Connection con,int acc, String bnk, String dist)
	throws SQLException {

try {
	// select a2.gradepay_code,
	// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
	// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
	// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
	ps = con.prepareStatement(" SELECT INSTN_BRANCH_ID," +
			"  instn_branch_name" +
			" FROM hrm_pay_instn_branch_mst" +
			"  WHERE PROCESS_FLOW_STATUS_ID='FR' and INSTN_ID='"+dist+"'" +
			"AND instn_branch_id NOT      IN" +
			"  (SELECT a.INSTN_BRANCH_ID" +
			"     FROM hrm_pay_local_instn_branch_mst a" +
			"    WHERE accounting_unit_id=?" +
			"  AND instn_id              =?" +
			"  ) order by instn_branch_name");
	ps.setInt(1,acc);
	ps.setString(2,dist);
	rs = ps.executeQuery();

	xmllo = xmllo + "<flag>success</flag>";

	while (rs.next()) {

		xmllo = xmllo + "<bank_name>" + rs.getString("instn_branch_name")
				+ "</bank_name>";
		xmllo = xmllo + "<bank_id>" + rs.getInt("INSTN_BRANCH_ID")
				+ "</bank_id>";

	}

}

catch (SQLException e) {
	xmllo = xmllo + "<flag>failure</flag>";
	e.printStackTrace();
}
rs.close();
// xml = xml + "</response>";

}


	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection connection = null;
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
			System.out.println("Exception in connection..." + e);
		}
		try {
			HttpSession session = request.getSession(false);
			if (session == null) {
				// System.out.println(request.getContextPath()+"/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");
			}
			// System.out.println(session);
		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		String output = "", txtOffId = "";
		try {
			output = request.getParameter("output");
			txtOffId = request.getParameter("txtOffId");
		} catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		try {
			Map parameters = new HashMap();
			String s = "", MyQry = "";
			MyQry = "SELECT * FROM (SELECT ddd.Empid,ddd.Employee_Name,ddd.Designation,ddd.Office_Id,ss.Salary_Type_Code,ss.Pay_Bill_Group_Id,ss.Vehicle_Acct_Applicable,"
					+ "    ss.Scheme_Acct_Applicable,ss.Effective_Date_From ,ss.Process_Flow_Id,aa.Pay_Band_Id,bb.Gradepay,bb.Gradepay_Code,bb.Salary_Type_Desc,"
					+ "    cc.PAY_BILL_GROUP_DESC  FROM (SELECT Empid, Employee_Name ||' '||Employee_Initial AS Employee_Name, Designation, Office_Id"
					+ "    From (Select Employee_Id As Empid, Designation_Id, Office_Id From Hrm_Emp_Current_Posting Where Office_Id="
					+ txtOffId
					+ " )B  Left Outer Join (Select Employee_Id,Employee_Name,Employee_Initial From Hrm_Mst_Employees)A On A.Employee_Id=B.Empid"
					+ " Left Outer Join (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F On F.Desig=B.Designation_Id )Ddd"
					+ " INNER JOIN  (SELECT Employee_Id, Salary_Type_Code, Pay_Bill_Group_Id,  CASE WHEN Vehicle_Acct_Applicable='Y' THEN 'Yes'"
					+ " ELSE 'No'  END AS Vehicle_Acct_Applicable, Case   When Scheme_Acct_Applicable='Y'  Then 'Yes'  Else 'No'  End  As Scheme_Acct_Applicable, To_Char(Effective_Date_From,'dd/mm/yyyy') As Effective_Date_From, "
					+ "Process_Flow_Id FROM Hrm_Pay_Emp_Element_Cfg )Ss ON Ddd.Empid=Ss.Employee_Id LEFT OUTER JOIN (SELECT Employee_Id,Pay_Band_Id FROM Hrm_Pay_Emp_Payfix_Mst"
					+ ")Aa ON Ss.Employee_Id=Aa.Employee_Id LEFT OUTER JOIN (SELECT Gradepay_Code,Gradepay,PAY_BAND_CODE FROM Hrm_Pay_Gradepay_Mst)Bb ON PAY_BAND_CODE=Aa.Pay_Band_Id LEFT OUTER JOIN (SELECT Salary_Type_Code,Salary_Type_Desc FROM Hrm_Pay_Salary_Types_Mst"
					+ ")Bb  ON Bb.Salary_Type_Code=Ss.Salary_Type_Code LEFT OUTER JOIN ( SELECT PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST "
					+ ")Cc On Cc.Pay_Bill_Group_Id =Ss.Pay_Bill_Group_Id ) bbb LEFT OUTER JOIN (SELECT EMPLOYEE_ID, BANK_NAME, BANK_BRANCH_NAME, "
					+ "Emp_Bank_Account_No, Account_Type, Payment_Mode, Effective_From_Date From (Select Employee_Id, Bank_Id, Bank_Branch_Id, "
					+ "Emp_Bank_Account_No, Account_Type, Payment_Mode, To_Char(Effective_From_Date,'dd/mm/yyyy') As Effective_From_Date From Hrm_Pay_Emp_Bank_Ac_Mst Order By Employee_Id ) a LEFT OUTER JOIN (SELECT BANK_ID AS bid,BANK_NAME FROM HRM_PAY_GLOBAL_BANK_MST ) d ON d.bid=a.BANK_ID LEFT OUTER JOIN    (SELECT BANK_BRANCH_NAME,"
					+ " BANK_BRANCH_ID AS br_id, BANK_ID FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST ) f On F.Br_Id   =A.Bank_Branch_Id And F.Bank_Id=A.Bank_Id )aaa ON aaa.EMPLOYEE_ID=bbb.Empid ";
			s = request.getRealPath("/Reports/HRM_Pay_Emp_Element_Cfg.jrxml");
			output = request.getParameter("output");
			JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
			System.out.println(MyQry);
			JRDesignQuery query = new JRDesignQuery();
			query.setText(MyQry);
			jasperDesign.setQuery(query);
			JasperReport jasperReport = JasperManager
					.compileReport(jasperDesign);
			JasperPrint jasperPrint = JasperManager.fillReport(jasperReport,
					null, connection);
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			if (output.equalsIgnoreCase("pdf")) {
				OutputStream os = response.getOutputStream();
				response.setContentType("application/pdf");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"HRM_Pay_Emp_Element_Cfg.pdf\"");
				os.write(JasperManager.printReportToPdf(jasperPrint));
				os.close();
			} else if (output.equalsIgnoreCase("excel")) {
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"HRM_Pay_Emp_Element_Cfg.xls\"");
				OutputStream os = response.getOutputStream();
				JRXlsExporter exporterXLS = new JRXlsExporter();
				exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT,
						jasperPrint);
				exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,
						bout);
				exporterXLS.setParameter(
						JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET,
						Boolean.TRUE);
				exporterXLS.setParameter(
						JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE,
						Boolean.TRUE);
				exporterXLS.setParameter(
						JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND,
						Boolean.FALSE);
				exporterXLS
						.setParameter(
								JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS,
								Boolean.TRUE);
				exporterXLS.exportReport();
				byte[] buf = bout.toByteArray();
				os.write(buf);
				os.close();
			} else if (output.equalsIgnoreCase("html")) {
				/*
				 * response.setContentType("text/html"); response.setHeader
				 * ("Content-Disposition",
				 * "attachment;filename=\"ViewBalance.html\""); JRHtmlExporter
				 * exporter = new JRHtmlExporter();
				 * 
				 * exporter.setParameter(JRHtmlExporterParameter.
				 * IS_USING_IMAGES_TO_ALIGN, false);
				 * exporter.setParameter(JRExporterParameter.JASPER_PRINT,
				 * jasperPrint);
				 * exporter.setParameter(JRExporterParameter.OUTPUT_WRITER,
				 * bout); exporter.exportReport(); byte[]
				 * buf=bout.toByteArray(); os.write(buf); // byte[]
				 * buf=bout.getBytes(); // os.write(buf);
				 * //os.write(JasperManager.p(jasperPrint));
				 */
				response.setContentType("text/html");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"HRM_Pay_Emp_Element_Cfg.html\"");
				PrintWriter out = response.getWriter();
				JRHtmlExporter exporter = new JRHtmlExporter();
				// File f=new
				// File(getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
				exporter.setParameter(
						JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN, false);
				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
						jasperPrint);
				exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
				exporter.exportReport();
				out.flush();
				out.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
