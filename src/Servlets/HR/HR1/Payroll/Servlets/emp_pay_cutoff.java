package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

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
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class emp_pay_cutoff extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		int empid = 0;
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("geting")) {
			xml = "<response><command>get22</command>";
			System.out.println("under get");
			empid = Integer.parseInt(request.getParameter("empid"));
			String typ=request.getParameter("typee");
			datas(con, empid,typ);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")) 
		{
		
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String pay_ele =request.getParameter("pay_ele"); // 1
			int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
			int year = Integer.parseInt(request.getParameter("year"));
			 int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
			 int val = Integer.parseInt(request.getParameter("val"));
			 String typ=request.getParameter("typee");
	
			xml = "<response><command>Add</command>";

		//	int val = 0;

			try {

				ps = con
						.prepareStatement("INSERT " +
								"INTO HRM_PAY_EMP_ELEMENT_CUTOFF_MST " +
								"  ( " +
								"    SALARY_YEAR, " +
								"    SALARY_MONTH, " +
								"    EMPLOYEE_ID, " +
								"    PAY_ELEMENT_ID, " +
								"    ELEMENT_VALUE, " +
								"    OFFICE_ID, " +
								"    UPDATED_BY_USER_ID, " +
								"    UPDATED_DATE, " +
								"    PROCESS_FLOW_ID " +
								"  ) " +
								"  VALUES " +
								"  ( " +
								"    '"+year+"', " +
								"    '"+last_recovered_month+"', " +
								"    '"+txtEmployeeid+"', " +
								"    '"+pay_ele+"', " +
								"    '"+val+"', " +
								"    '"+off_id+"', " +
								"    '"+updatedby+"', " +
								"    clock_timestamp(), " +
								"    'CR' " +
								"  )");
			
				ps.executeUpdate();
				// System.out.println("inserted");
				ps.close();
				con.commit();
				
				datas(con, txtEmployeeid,typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("add xml" + xml);

		}

		else if (command.equalsIgnoreCase("Update")) {
			
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String pay_ele =request.getParameter("pay_ele"); // 1
		//	int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
			int year = Integer.parseInt(request.getParameter("year"));
			 int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
			 int val = Integer.parseInt(request.getParameter("val"));
			 String typ=request.getParameter("typee");
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update HRM_PAY_EMP_ELEMENT_CUTOFF_MST set SALARY_YEAR=?,SALARY_MONTH=?,ELEMENT_VALUE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=? and PAY_ELEMENT_ID=?");

				ps.setInt(1, year);
				ps.setInt(2, last_recovered_month);
				ps.setInt(3, val);
				ps.setString(4, updatedby);
				ps.setInt(5, txtEmployeeid);
				ps.setString(6, pay_ele);
				try
				{
					ps.executeUpdate();
					ps.close();
					con.commit();
					//String typ=request.getParameter("typee");
					datas(con, txtEmployeeid,typ);
					//xml =xml + "<flag>success</flag>";
					
				}catch(SQLException e)
				{
					e.getErrorCode();
				}
				
				

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		else if (command.equalsIgnoreCase("payband")) {
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2

			xml = "<response1><command1>payband</command1>";
			try {

				ps = con.prepareStatement("SELECT a.pay_band_id, "
						+ "  b.gradepay " + "FROM " + "  (SELECT pay_band_id, "
						+ "    grade_pay_id "
						+ "  FROM hrm_pay_emp_payfix_mst "
						+ "  WHERE employee_id='" + txtEmployeeid + "' "
						+ "  )a " + "LEFT OUTER JOIN "
						+ "  (SELECT * FROM hrm_pay_gradepay_mst " + "  )b "
						+ "ON a.grade_pay_id=b.GRADEPAY_CODE");

				rs = ps.executeQuery();

				xml = xml + "<flag1>Success</flag1>";

				while (rs.next()) {

					xml = xml + "<pay_band_id>" + rs.getString("pay_band_id")
							+ "</pay_band_id>";
					xml = xml + "<gradepay>" + rs.getInt("gradepay")
							+ "</gradepay>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag1>failure</flag1>";
				e.printStackTrace();
			}
			xml = xml + "</response1>";
			//System.out.println(xml);
		} else if (command.equalsIgnoreCase("loadpay_ele")) {
			// empid=Integer.parseInt(request.getParameter("empid"));
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con.prepareStatement("SELECT pay_element_id, "
						+ "  pay_element_name " + "FROM hrm_pay_elements_mst "
						+ "WHERE pay_element_type_id='" + pay_type + "' "
						+ "AND process_flow_id      ='FR' "
						+ "ORDER BY pay_element_name");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					xml = xml + "<pay_element_id>"
							+ rss.getString("pay_element_id")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>"
							+ rss.getString("pay_element_name")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		//	System.out.println(xml);
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {

				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2
				String pay_ele =request.getParameter("pay_ele"); // 1
				//int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
				//int year = Integer.parseInt(request.getParameter("year"));
				// int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
				// int val = Integer.parseInt(request.getParameter("val"));
				 String typ=request.getParameter("typee");

				ps = con
						.prepareStatement("delete from HRM_PAY_EMP_ELEMENT_CUTOFF_MST  where EMPLOYEE_ID='"+txtEmployeeid+"' and PAY_ELEMENT_ID='"+pay_ele+"'");

				ps.executeUpdate();
				//String typ=request.getParameter("typee");
				datas(con, txtEmployeeid,typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {
				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2
				String pay_ele =request.getParameter("pay_ele"); // 1
				//int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
				//int year = Integer.parseInt(request.getParameter("year"));
				// int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
				// int val = Integer.parseInt(request.getParameter("val"));
				 String typ=request.getParameter("typee");


				ps = con
						.prepareStatement("update HRM_PAY_EMP_ELEMENT_CUTOFF_MST set process_flow_id='FR',updated_by_user_id='"
								+ updatedby
								+ "',updated_date=clock_timestamp() where EMPLOYEE_ID='"+txtEmployeeid+"' and PAY_ELEMENT_ID='"+pay_ele+"'");
				// ps.setInt(1, code);
				// ps.setString(2, numbers);
				try
				{
				ps.executeUpdate();
				System.out.println("validated");
				//String typ=request.getParameter("typee");
				datas(con, txtEmployeeid,typ);
				}
				catch(SQLException e)
				{
					e.getErrorCode();
					xml = xml + "<flag>failure</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("testele")) {

			xml = "<response>";
			try {

				String pay_ele = request.getParameter("pay_ele");
				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2

				pss = con
						.prepareStatement("select count(salary_year) as nn from HRM_PAY_EMP_ELEMENT_CUTOFF_MST where EMPLOYEE_ID='"+txtEmployeeid+"' and PAY_ELEMENT_ID='"+pay_ele+"'");
				rss = pss.executeQuery();
				// String value = "";
				int vall = 0;
				while (rss.next()) {

					vall = rss.getInt(1);
					System.out.println("value" + vall);

				}

				if (vall == 1) {
					xml = xml + "<flag>avail</flag>";

				} else {
					xml = xml + "<flag>no</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>no</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		System.out.println(xml);
		out.println(xml);
		out.close();

	}

	public void connect() {

		try {

			ResourceBundle rs1 = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs1.getString("Config.DSN");
			String strhostname = rs1.getString("Config.HOST_NAME");
			String strportno = rs1.getString("Config.PORT_NUMBER");
			String strsid = rs1.getString("Config.SID");
			String strdbusername = rs1.getString("Config.USER_NAME");
			String strdbpassword = rs1.getString("Config.PASSWORD");
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			con = DriverManager.getConnection(ConnectionString, strdbusername
					.trim(), strdbpassword.trim());
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}

	}

	public void datas(Connection con, int empid,String typun) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con
					.prepareStatement("SELECT a.salary_year, " +
							"  a.salary_month, " +
							"  a.month, " +
							"  a.pay_element_id, " +
							"  a.element_value, " +
							"  a.process_flow_id, " +
							"  b.pay_element_name, " +
							"  b.PAY_ELEMENT_TYPE_ID, " +
							"  c.PAY_ELEMENT_TYPE_NAME " +
							"FROM " +
							"  (SELECT salary_year, " +
							"    salary_month, " +
							"    pay_element_id, " +
							"    element_value, " +
							"    process_flow_id, " +
							"    TO_CHAR(rtrim(TO_CHAR(to_date(salary_month,'MM'), 'Month')) " +
							"    ||',' " +
							"    ||salary_year) AS MONTH " +
							"  FROM hrm_pay_emp_element_cutoff_mst " +
							"  WHERE EMPLOYEE_ID='"+empid+"' " +
							"  ORDER BY pay_element_id " +
							"  )a " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM hrm_pay_elements_mst WHERE pay_element_type_id IN('"+typun+"') " +
							"  )b " +
							"ON A.Pay_Element_Id=B.Pay_Element_Id " +
							"INNER JOIN " +
							"  (SELECT pay_element_type_id, " +
							"    PAY_ELEMENT_TYPE_NAME " +
							"  FROM hrm_pay_element_types_mst " +
							"  )C " +
							"ON b.PAY_ELEMENT_TYPE_ID=c.pay_element_type_id" );
			try
			{
				rs = ps.executeQuery();
			}
			catch(SQLException e)
			{
				e.getErrorCode();
			}

		

			while (rs.next()) {
				System.out.println("working under loop");

				xml = xml + "<salary_year>" + rs.getInt("salary_year")
						+ "</salary_year>";
				xml = xml + "<month>" + rs.getString("month") + "</month>";
				xml = xml + "<pay_element_id>" + rs.getString("pay_element_id")
						+ "</pay_element_id>";
				xml = xml + "<salary_month>" + rs.getInt("salary_month")
						+ "</salary_month>";
				xml = xml + "<element_value>" + rs.getInt("element_value")
						+ "</element_value>";
				xml = xml + "<pay_element_name>"
						+ rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<PAY_ELEMENT_TYPE_ID>"
						+ rs.getString("PAY_ELEMENT_TYPE_ID")
						+ "</PAY_ELEMENT_TYPE_ID>";
				xml = xml + "<PAY_ELEMENT_TYPE_NAME>"
						+ rs.getString("PAY_ELEMENT_TYPE_NAME")
						+ "</PAY_ELEMENT_TYPE_NAME>";
				// xml = xml + "<remarks>"+ rs.getString("remarks")+
				// "</remarks>";

				if (rs.getString("process_flow_id").equalsIgnoreCase("FR")) {
					xml = xml + "<vali>DISABLE</vali>";
				} else {
					xml = xml + "<vali>ENABLE</vali>";
				}
			}
			xml = xml + "<flag>success</flag>";
		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}