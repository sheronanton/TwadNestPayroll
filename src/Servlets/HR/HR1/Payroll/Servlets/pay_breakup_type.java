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

public class pay_breakup_type extends HttpServlet {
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
			String code = request.getParameter("code"); // 2
			String desc = request.getParameter("desc"); // 1
			String sh_desc = request.getParameter("sh_desc"); // 1
			int percent = Integer.parseInt(request.getParameter("percent")); // 1
			String remark = request.getParameter("remark"); // 1
			

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				pss = con
						.prepareStatement("select count(tm.pay_breakup_code) as val from hrm_pay_breakup_types_mst tm where tm.pay_breakup_code='"+code+"'");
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
							.prepareStatement("insert into hrm_pay_breakup_types_mst values('"+code+"','"+desc+"','"+sh_desc+"','"+updatedby+"',clock_timestamp(),'"+percent+"','"+remark+"','CR')");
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

			 String code = request.getParameter("code"); // 2
				String desc = request.getParameter("desc"); // 1
				String sh_desc = request.getParameter("sh_desc"); // 1
				int percent = Integer.parseInt(request.getParameter("percent")); // 1
				String remark = request.getParameter("remark"); // 1
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update hrm_pay_breakup_types_mst set pay_breakup_desc=?,pay_breakup_short_desc=?,process_flow_id='MD',remarks=?,updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where pay_breakup_code='"+code+"'");
				ps.setString(1, desc);
				ps.setString(2, sh_desc);
				ps.setString(3, remark);
				
				
				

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

				 String code = request.getParameter("code"); // 2

				ps = con
						.prepareStatement("delete from hrm_pay_breakup_types_mst where pay_breakup_code='"+code+"'");
				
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

				//String numbers =request.getParameter("pay_element_id");
				 String code = request.getParameter("code"); // 2

				ps = con
						.prepareStatement("update hrm_pay_breakup_types_mst set process_flow_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where pay_breakup_code='"+code+"' ");
				ps.setString(1, updatedby);
				//ps.setString(2, numbers);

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
					.prepareStatement("select br.pay_breakup_code,br.pay_breakup_desc,br.pay_breakup_short_desc,br.applicable_percent,br.remarks,br.process_flow_id from hrm_pay_breakup_types_mst br order by br.pay_breakup_code");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<pay_breakup_code>" + rs.getString("pay_breakup_code")
						+ "</pay_breakup_code>";
				xml = xml + "<pay_breakup_desc>" + rs.getString("pay_breakup_desc")
						+ "</pay_breakup_desc>";
				xml = xml + "<pay_breakup_short_desc>" + rs.getString("pay_breakup_short_desc")
						+ "</pay_breakup_short_desc>";
				xml = xml + "<applicable_percent>"+ rs.getInt("applicable_percent")+ "</applicable_percent>";
				xml = xml + "<remarks>"+ rs.getString("remarks")+ "</remarks>";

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