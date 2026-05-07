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

public class office_saltype_link_mst extends HttpServlet {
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

		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("Get")) {
			xml = "<response><command>get</command>";
			datas(con);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")) {

			// System.out.println("calling to add");
			String salary_type_id = request.getParameter("salary_type_id"); // 2
			int txtOffice_Id = Integer.parseInt(request
					.getParameter("txtOffice_Id")); // 1

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				pss = con
						.prepareStatement("select count(office_id) from hrm_pay_officesaltype_link_mst where office_id='"
								+ txtOffice_Id + "'");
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
							.prepareStatement("insert into hrm_pay_officesaltype_link_mst values('"
									+ txtOffice_Id
									+ "','"
									+ salary_type_id
									+ "',null,null,'CR')");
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

		else if (command.equalsIgnoreCase("loadname")) {

			// System.out.println("calling to loadname");
			int txtOffice_Id = Integer.parseInt(request
					.getParameter("txtOffice_Id"));

			// System.out.println("office id     :" + txtOffice_Id);
			xml = "<response><command>loadname</command>";

			int val = 0;

			try {
				ps = con
						.prepareStatement("select office_name from com_mst_offices where office_id='"
								+ txtOffice_Id + "'");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<office_name>" + rs.getString("office_name")
							+ "</office_name>";

				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("office name xml" + xml);

		} else if (command.equalsIgnoreCase("Update")) {

			String salary_type_id = request.getParameter("salary_type_id"); // 2
			int txtOffice_Id = Integer.parseInt(request
					.getParameter("txtOffice_Id")); // 1
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update hrm_pay_officesaltype_link_mst set salary_type_id=?,process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id=? where office_id=?");
				ps.setString(1, salary_type_id);
				ps.setString(2, updatedby);
				ps.setInt(3, txtOffice_Id);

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

				int numbers = Integer.parseInt(request.getParameter("tid1"));

				ps = con
						.prepareStatement("delete from hrm_pay_officesaltype_link_mst where office_id=?");
				ps.setInt(1, numbers);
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

				int numbers = Integer.parseInt(request.getParameter("tid1"));

				ps = con
						.prepareStatement("update hrm_pay_officesaltype_link_mst set process_flow_status_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where office_id=?");
				ps.setString(1, updatedby);
				ps.setInt(2, numbers);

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
					.prepareStatement("select a.office_id,c.office_name,a.salary_type_id,a.process_flow_status_id,b.salary_type_desc from hrm_pay_officesaltype_link_mst a,hrm_pay_salary_types_mst b,com_mst_offices c where a.salary_type_id=b.salary_type_code and a.office_id=c.office_id order by office_id ");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<office_id>" + rs.getString("office_id")
						+ "</office_id>";
				xml = xml + "<office_name>" + rs.getString("office_name")
						+ "</office_name>";
				xml = xml + "<salary_type_id>" + rs.getString("salary_type_id")
						+ "</salary_type_id>";
				xml = xml + "<salary_type_desc>"
						+ rs.getString("salary_type_desc")
						+ "</salary_type_desc>";
				if (rs.getString("process_flow_status_id").equalsIgnoreCase(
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
