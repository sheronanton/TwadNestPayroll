package Servlets.HR.HR1.Payroll.Servlets;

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
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Element_types_mst extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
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
			//System.out.println("Exception in openeing connection :" + e);
			// sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

		}
		ResultSet rs = null, rss = null;
		PreparedStatement ps = null, pss = null;
		String xml = "";
		int t_id = 0;
		String t_desc;

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		//System.out.println("java");

		String command;
		command = request.getParameter("command");

		if (command.equalsIgnoreCase("Get")) {

			xml = "<response><command>get</command>";
			try {
				// select a2.gradepay_code,
				// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
				// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
				// hrm_pay_oldscale_mst a2 where
				// a1.gradepay_code=a2.gradepay_code
				ps = con
						.prepareStatement("select pay_element_type_id,pay_element_type_name,process_flow_status_id,LIST_ORDER_NO from hrm_pay_element_types_mst order by LIST_ORDER_NO");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {
					//System.out.println("looping");
					xml = xml + "<pay_element_type_id>"
							+ rs.getString("pay_element_type_id")
							+ "</pay_element_type_id>";
					xml = xml + "<pay_element_type_name>"
							+ rs.getString("pay_element_type_name")
							+ "</pay_element_type_name>";
					xml = xml + "<LIST_ORDER_NO>"
					+ rs.getInt("LIST_ORDER_NO")
					+ "</LIST_ORDER_NO>";

					if (rs.getString("process_flow_status_id")
							.equalsIgnoreCase("FR")) {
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
			xml = xml + "</response>";

		}

		else if (command.equalsIgnoreCase("Add")) {
			// t_id = Integer.getInteger(request.getParameter("t_id"));
			// t_desc= request.getParameter("t_desc");
			String ele_name = request.getParameter("ele_name"); // 2
			String ele_type = request.getParameter("ele_type"); // 1
			String lstOrd= request.getParameter("lstOrd"); // 3
	
			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				// System.out.println("this is add"+t_id+" == "+t_desc);

				// select a1.old_payscale_code from hrm_pay_oldscale_mst a1
				// where a1.old_payscale_code=

				pss = con
						.prepareStatement("select count(pay_element_type_id) from hrm_pay_element_types_mst where pay_element_type_id='"
								+ ele_type + "'");
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) {

					val = rss.getInt(1);
					//System.out.println("value" + val);

				}

				if (val == 1) {
					xml = xml + "<flag>same</flag>";

				} else {

					ps = con
							.prepareStatement("insert into hrm_pay_element_types_mst VALUES('"
									+ ele_type
									+ "','"
									+ ele_name
									+ "','CR',null,null,'"+Integer.parseInt(lstOrd) +"')");

					ps.executeUpdate();
					ps = con
							.prepareStatement("select pay_element_type_id,pay_element_type_name,process_flow_status_id,LIST_ORDER_NO from hrm_pay_element_types_mst order by LIST_ORDER_NO");
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) {
						//System.out.println("looping");
						xml = xml + "<pay_element_type_id>"
								+ rs.getString("pay_element_type_id")
								+ "</pay_element_type_id>";
						xml = xml + "<pay_element_type_name>"
								+ rs.getString("pay_element_type_name")
								+ "</pay_element_type_name>";
						xml = xml + "<LIST_ORDER_NO>"
						+ rs.getInt("LIST_ORDER_NO")
						+ "</LIST_ORDER_NO>";

						if (rs.getString("process_flow_status_id")
								.equalsIgnoreCase("FR")) {
							xml = xml + "<vali>DISABLE</vali>";
						} else {
							xml = xml + "<vali>ENABLE</vali>";
						}
					}

				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("add xml" + xml);

		} else if (command.equalsIgnoreCase("Update")) {

			String ele_name = request.getParameter("ele_name");
			String ele_type = request.getParameter("ele_type");
			String lstOrd= request.getParameter("lstOrd"); // 3
			System.out.println(lstOrd);
			xml = "<response><command>Update</command>";
			try {

				// update hrm_pay_oldscale_mst set
				// old_pay_scale='1000-20',gradepay_code='222',process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id='11263'
				// where old_payscale_code='2'
				HttpSession session = request.getSession(false);
				// UserProfile up=null;
				// up=(UserProfile)session.getAttribute("UserProfile");
				// int emp_code=up.getEmployeeId();
				String updatedby = (String) session.getAttribute("UserId");

				ps = con
						.prepareStatement("update hrm_pay_element_types_mst set pay_element_type_name=?,process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id=?,LIST_ORDER_NO=? where pay_element_type_id=?");
				ps.setString(1, ele_name);
				ps.setString(2, updatedby);
				ps.setInt(3, Integer.parseInt(lstOrd));
				ps.setString(4, ele_type);
				
				ps.executeUpdate();
				ps = con
						.prepareStatement("select pay_element_type_id,pay_element_type_name,process_flow_status_id,LIST_ORDER_NO from hrm_pay_element_types_mst order by pay_element_type_id");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {
					//System.out.println("looping");
					xml = xml + "<pay_element_type_id>"
							+ rs.getString("pay_element_type_id")
							+ "</pay_element_type_id>";
					xml = xml + "<pay_element_type_name>"
							+ rs.getString("pay_element_type_name")
							+ "</pay_element_type_name>";
					xml = xml + "<LIST_ORDER_NO>"
					+ rs.getInt("LIST_ORDER_NO")
					+ "</LIST_ORDER_NO>";
					if (rs.getString("process_flow_status_id")
							.equalsIgnoreCase("FR")) {
						xml = xml + "<vali>DISABLE</vali>";
					} else {
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {
				// System.out.println(request.getQueryString());
				String numbers = request.getParameter("tid1");
				// t_id = Integer.getInteger(request.getParameter("t_id"));
				// t_id = request.getParameter("tid1");

				ps = con
						.prepareStatement("delete from hrm_pay_element_types_mst where pay_element_type_id=?");
				ps.setString(1, numbers);

				ps.executeUpdate();
				ps = con
						.prepareStatement("select pay_element_type_id,pay_element_type_name,process_flow_status_id,LIST_ORDER_NO from hrm_pay_element_types_mst order by LIST_ORDER_NO");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {
					//System.out.println("looping");
					xml = xml + "<pay_element_type_id>"
							+ rs.getString("pay_element_type_id")
							+ "</pay_element_type_id>";
					xml = xml + "<pay_element_type_name>"
							+ rs.getString("pay_element_type_name")
							+ "</pay_element_type_name>";
					xml = xml + "<LIST_ORDER_NO>"
					+ rs.getInt("LIST_ORDER_NO")
					+ "</LIST_ORDER_NO>";
					if (rs.getString("process_flow_status_id")
							.equalsIgnoreCase("FR")) {
						xml = xml + "<vali>DISABLE</vali>";
					} else {
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {

				String numbers = request.getParameter("tid1");

				HttpSession session = request.getSession(false);

				String updatedby = (String) session.getAttribute("UserId");

				ps = con
						.prepareStatement("update hrm_pay_element_types_mst set process_flow_status_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where pay_element_type_id=?");
				ps.setString(1, updatedby);
				ps.setString(2, numbers);

				ps.executeUpdate();
				//System.out.println("validated");
				ps = con
						.prepareStatement("select pay_element_type_id,pay_element_type_name,process_flow_status_id from hrm_pay_element_types_mst order by LIST_ORDER_NO");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {
					//System.out.println("looping");
					xml = xml + "<pay_element_type_id>"
							+ rs.getString("pay_element_type_id")
							+ "</pay_element_type_id>";
					xml = xml + "<pay_element_type_name>"
							+ rs.getString("pay_element_type_name")
							+ "</pay_element_type_name>";

					if (rs.getString("process_flow_status_id")
							.equalsIgnoreCase("FR")) {
						xml = xml + "<vali>DISABLE</vali>";
					} else {
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		System.out.println("my responce xml is :" + xml);

		out.println(xml);
		out.close();

	}

}
