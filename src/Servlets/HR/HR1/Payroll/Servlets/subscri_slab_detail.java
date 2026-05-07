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

public class subscri_slab_detail extends HttpServlet {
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
			//String code = request.getParameter("code"); // 2
			int desc = Integer.parseInt(request.getParameter("desc")); // 1
			int sh_desc = Integer.parseInt(request.getParameter("sh_desc")); // 1
			int percent = Integer.parseInt(request.getParameter("percent")); // 1
			//String remark = request.getParameter("remark"); // 1
			

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
			

					ps = con
							.prepareStatement("insert into HRM_PAY_GPF_SUBS_SLAB_MST(pay_from,pay_to,min_subs_amt,updated_by_user_id,updated_date,process_flow_id) values('"+desc+"','"+sh_desc+"','"+percent+"','"+updatedby+"',clock_timestamp(),'CR')");
					ps.executeUpdate();
					// System.out.println("inserted");
					datas(con);
				

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("add xml" + xml);

		}

		 else if (command.equalsIgnoreCase("Update")) {
			 int code = Integer.parseInt(request.getParameter("code"));
			 int desc = Integer.parseInt(request.getParameter("desc")); // 1
				int sh_desc = Integer.parseInt(request.getParameter("sh_desc")); // 1
				int percent = Integer.parseInt(request.getParameter("percent")); // 1
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update HRM_PAY_GPF_SUBS_SLAB_MST set min_subs_amt='"+percent+"',pay_from='"+desc+"',pay_to='"+sh_desc+"',process_flow_id='MD',updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where gpf_slab_code=?");
				ps.setInt(1, code);
				
				
				
				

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

				 int code = Integer.parseInt(request.getParameter("code"));

				ps = con
						.prepareStatement("delete from HRM_PAY_GPF_SUBS_SLAB_MST where gpf_slab_code='"+code+"'");
				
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
				 int code = Integer.parseInt(request.getParameter("code"));

				ps = con
						.prepareStatement("update HRM_PAY_GPF_SUBS_SLAB_MST set process_flow_id='FR',updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where gpf_slab_code=?");
				ps.setInt(1, code);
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
					.prepareStatement("select sm.gpf_slab_code,sm.pay_from,sm.pay_to,sm.min_subs_amt,sm.process_flow_id from hrm_pay_gpf_subs_slab_mst sm order by sm.gpf_slab_code");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<pay_breakup_code>" + rs.getInt("gpf_slab_code")
						+ "</pay_breakup_code>";
				xml = xml + "<pay_breakup_desc>" + rs.getInt("pay_from")
						+ "</pay_breakup_desc>";
				xml = xml + "<pay_breakup_short_desc>" + rs.getInt("pay_to")
						+ "</pay_breakup_short_desc>";
				xml = xml + "<applicable_percent>"+ rs.getInt("min_subs_amt")+ "</applicable_percent>";
				//xml = xml + "<remarks>"+ rs.getString("remarks")+ "</remarks>";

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