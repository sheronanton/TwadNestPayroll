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

public class func_assoc_pay_ele extends HttpServlet {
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
		HttpSession session = request.getSession(false);
		System.out.println("command"+command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("Get")) {
			xml = "<response><command>get</command>";
			System.out.println("under get");
			datas(con);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")) {

			// System.out.println("calling to add");
			String pay_element_id = request.getParameter("pay_element_id"); // 2
			String func_name = request.getParameter("func_name"); // 1
			String busi_1 = request.getParameter("busi_1"); // 1
			String busi_2 = request.getParameter("busi_2"); // 1
			String busi_3 = request.getParameter("busi_3"); // 1
			

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				pss = con
						.prepareStatement("select count(fm.pay_element_id) as val from hrm_pay_element_func_mst fm where fm.pay_element_id='"+pay_element_id+"'");
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) {

					val = rss.getInt(1);
					System.out.println("value" + val);

				}

				if (val == 1) {
					xml = xml + "<flag>same</flag>";

				} else {

					ps = con
							.prepareStatement("insert into hrm_pay_element_func_mst values('"+pay_element_id+"','"+func_name+"','"+updatedby+"',clock_timestamp(),'CR','"+busi_1+"','"+busi_2+"','"+busi_3+"')");
					ps.executeUpdate();
					// System.out.println("inserted");
					datas(con);
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("add xml" + xml);

		}

		 else if (command.equalsIgnoreCase("Update")) {

			 String pay_element_id = request.getParameter("pay_element_id"); // 2
				String func_name = request.getParameter("func_name"); // 1
				String busi_1 = request.getParameter("busi_1"); // 1
				String busi_2 = request.getParameter("busi_2"); // 1
				String busi_3 = request.getParameter("busi_3"); // 1
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update hrm_pay_element_func_mst set business_rule1=?,business_rule2=?,business_rule3=?,function_name=?,process_flow_id='MD',updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where pay_element_id=?");
				ps.setString(1, busi_1);
				ps.setString(2, busi_2);
				ps.setString(3, busi_3);
				ps.setString(4, func_name);
				ps.setString(5, pay_element_id);
				
				

				ps.executeUpdate();
				datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {

				String numbers = request.getParameter("pay_element_id");

				ps = con
						.prepareStatement("delete from hrm_pay_element_func_mst where pay_element_id=?");
				ps.setString(1, numbers);
				ps.executeUpdate();
				datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {

				String numbers =request.getParameter("pay_element_id");

				ps = con
						.prepareStatement("update hrm_pay_element_func_mst set process_flow_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where pay_element_id=? ");
				ps.setString(1, updatedby);
				ps.setString(2, numbers);

				ps.executeUpdate();
				System.out.println("validated");

				datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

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

	public void datas(Connection con) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con
					.prepareStatement("SELECT a2.PAY_ELEMENT_TYPE_ID, " +
							"  a2.ELEMENT_SUB_TYPE, " +
							"  a1.pay_element_id, " +
							"  a2.PAY_ELEMENT_NAME, " +
							"  a1.function_name, " +
							"  a1.business_rule1, " +
							"  a1.business_rule2, " +
							"  a1.business_rule3, " +
							"  a1.process_flow_id " +
							"FROM " +
							"  (SELECT fm.pay_element_id, " +
							"    fm.function_name, " +
							"    fm.business_rule1, " +
							"    fm.business_rule2, " +
							"    fm.business_rule3, " +
							"    fm.process_flow_id " +
							"  FROM hrm_pay_element_func_mst fm " +
							"  ORDER BY fm.function_name " +
							"  )a1 " +
							"LEFT OUTER JOIN " +
							"  (SELECT pay_element_id, " +
							"    PAY_ELEMENT_NAME, " +
							"    PAY_ELEMENT_TYPE_ID, " +
							"    ELEMENT_SUB_TYPE " +
							"  FROM HRM_PAY_ELEMENTS_MST " +
							"  )a2 " +
							"ON a1.pay_element_id=a2.pay_element_id");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {
				xml = xml + "<PAY_ELEMENT_TYPE_ID>" + rs.getString("PAY_ELEMENT_TYPE_ID")
				+ "</PAY_ELEMENT_TYPE_ID>";
				xml = xml + "<ELEMENT_SUB_TYPE>" + rs.getString("ELEMENT_SUB_TYPE")
				+ "</ELEMENT_SUB_TYPE>";
				

				xml = xml + "<pay_element_id>" + rs.getString("pay_element_id")
						+ "</pay_element_id>";
				xml = xml + "<pay_element_name>" + rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<function_name>" + rs.getString("function_name")
						+ "</function_name>";
				xml = xml + "<business_rule1>"+ rs.getString("business_rule1")+ "</business_rule1>";
				xml = xml + "<business_rule2>"+ rs.getString("business_rule2")+ "</business_rule2>";
				xml = xml + "<business_rule3>"+ rs.getString("business_rule3")+ "</business_rule3>";
				if (rs.getString("process_flow_id").equalsIgnoreCase(
						"FR")) {
					xml = xml + "<vali>DISABLE</vali>";
				} else {
					xml = xml + "<vali>ENABLE</vali>";
				}
			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}