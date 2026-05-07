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
import java.sql.Statement;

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

public class Local_bnk_mst_detail extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null, psss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;
	String xml1 = "", xml2 = "", xml3 = "";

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
		int acc;
		acc = Integer.parseInt(request.getParameter("acc"));
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("get")) {
			xml = "";
			xml = "<response><command>get</command>";
			System.out.println("under get");
			try {
				datas(con, acc);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
			System.out.println(xml);
		} else if (command.equalsIgnoreCase("get1")) {
			xml1 = "";
			xml1 = "<response><command1>get1</command1>";
			System.out.println("under get1");
			datas1(con, acc);
			xml1 = xml1 + "</response>";
			out.println(xml1);
			System.out.println(xml1);
		} else if (command.equalsIgnoreCase("submitt")) {
			xml2 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			String subs = "";
			if (some.equalsIgnoreCase("nullval")) {
				subs = "nullpass";
			} else {
				int len = some.length();
				subs = some.substring(0, len - 1);

			}
			System.out.println("sub values is " + subs);

			xml2 = "<response><command2>submit</command2>";
			System.out.println("under submit");
			datas2(con, acc, subs, updatedby);
			xml2 = xml2 + "</response>";
			out.println(xml2);
			System.out.println(xml2);
		} else if (command.equalsIgnoreCase("validate")) {
			xml3 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			int len = some.length();
			String subs = some.substring(0, len - 1);
			System.out.println(subs);
			// System.out.println(name.substring(0,5)); .length();

			xml3 = "<response><command3>validate</command3>";
			System.out.println("under submit");
			datas3(con, acc, subs, updatedby);
			xml3 = xml3 + "</response>";
			out.println(xml3);
			System.out.println(xml3);
		}

		System.out.println("final out close");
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

	public void datas(Connection con, int acc) throws SQLException {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con
					.prepareStatement("select gb.bank_id,gb.bank_name from hrm_pay_global_bank_mst gb where gb.process_flow_id='FR' and  gb.bank_id not in (select lb.bank_id from hrm_pay_local_bank_mst lb,hrm_pay_global_bank_mst gb where gb.process_flow_id='FR' and lb.accounting_unit_id='"
							+ acc + "' )");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<bank_name>" + rs.getString("bank_name")
						+ "</bank_name>";
				xml = xml + "<bank_id>" + rs.getInt("bank_id") + "</bank_id>";

			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		rs.close();
		// xml = xml + "</response>";

	}

	public void datas1(Connection con, int acc) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			pss = con
					.prepareStatement("select lb.bank_id,gb.bank_name,lb.process_flow_id from hrm_pay_local_bank_mst lb,hrm_pay_global_bank_mst gb where gb.process_flow_id='FR' and lb.accounting_unit_id='"
							+ acc + "' and lb.bank_id = gb.bank_id");
			rss = pss.executeQuery();

			xml1 = xml1 + "<flag1>success</flag1>";

			while (rss.next()) {

				xml1 = xml1 + "<bank_name1>" + rss.getString("bank_name")
						+ "</bank_name1>";
				xml1 = xml1 + "<bank_id1>" + rss.getInt("bank_id")
						+ "</bank_id1>";
				xml1 = xml1 + "<process_flow_id1>"
						+ rss.getString("process_flow_id")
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

	public void datas2(Connection con, int acc, String some, String updatedby) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code

			psss = con
					.prepareStatement("delete from hrm_pay_local_bank_mst where accounting_unit_id='"
							+ acc + "' and process_flow_id<>'FR'");
			try {
				psss.executeUpdate();
			} catch (Exception e) {
				e.printStackTrace();
			}
			psss.close();
	//		con.commit();

			if (some == "nullpass") {
				System.out.println("no selection");
				xml2 = xml2 + "<flag2>success</flag2>";
			} else {
				// System.out.println("my input "+some);
				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					int nnn = 0;
					nnn = Integer.parseInt(elements[j]);
					// System.out.println(nnn);
					int val = 0;

					pss = con
							.prepareStatement("select count(accounting_unit_id)from hrm_pay_local_bank_mst where bank_id='"
									+ nnn
									+ "' and accounting_unit_id='"
									+ acc
									+ "'");
					rss = pss.executeQuery();
					String value = "";
					while (rss.next()) {

						val = rss.getInt(1);
						System.out.println("value" + val);

					}

					if (val == 1) {
						System.out.println("already inserted");

					} else {
						psss = con
								.prepareStatement("insert into hrm_pay_local_bank_mst values (?,?,?,clock_timestamp(),'CR')");
						psss.setInt(1, acc);
						psss.setInt(2, nnn);
						psss.setString(3, updatedby);

						try {
							psss.executeUpdate();
						} catch (SQLException e) {
							xml2 = xml2 + "<flag2>failure</flag2>";
							e.printStackTrace();
						}
					}
				}

				psss.close();
				//con.commit();

				xml2 = xml2 + "<flag2>success</flag2>";

			}

		}

		catch (Exception e) {
			xml2 = xml2 + "<flag2>failure</flag2>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

	public void datas3(Connection con, int acc, String some, String updatedby) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code

			if (some == "nullpass") {

				System.out.println("no selection so record deleted");
				xml3 = xml3 + "<flag3>success</flag3>";
			} else {
				// System.out.println("my input "+some);
				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					int nnn = 0;
					nnn = Integer.parseInt(elements[j]);
					// System.out.println(nnn);

					psss = con
							.prepareStatement("update hrm_pay_local_bank_mst set process_flow_id='FR',updated_by_user_id='"
									+ updatedby
									+ "',updated_date=clock_timestamp() where accounting_unit_id=? and bank_id=? ");
					psss.setInt(1, acc);
					psss.setInt(2, nnn);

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
}