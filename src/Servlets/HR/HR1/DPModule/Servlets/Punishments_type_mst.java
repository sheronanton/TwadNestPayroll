package Servlets.HR.HR1.DPModule.Servlets;

//Servlets/HR/HR1/Payroll/Servlets
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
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

public class Punishments_type_mst extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		try {

			LoadDriver ld=new LoadDriver();
			 con= ld.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			// System.out.println("Exception in openeing connection :"+e);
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

		// System.out.println("java");

		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
		UserProfile up = null;
		up = (UserProfile) session.getAttribute("UserProfile");
		int emp_code = up.getEmployeeId();
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("Get")) {

			xml = "<response><command>get</command>";
			try {
				// select a2.gradepay_code,
				// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
				// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
				// hrm_pay_oldscale_mst a2 where
				// a1.gradepay_code=a2.gradepay_code
				ps = con.prepareStatement("SELECT PUNISHMENT_TYPE_ID, " +
						"  PUNISHMENT_DESC, " +
						"  UPDATED_BY_USER_ID, " +
						"  UPDATED_DATE, " +
						"  PROCESS_FLOW_ID, " +
						"  LIST_SEQ_NO " +
						"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
						"ORDER BY list_seq_no"

);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<PUNISHMENT_TYPE_ID>"
							+ rs.getString("PUNISHMENT_TYPE_ID")
							+ "</PUNISHMENT_TYPE_ID>";
					xml = xml + "<PUNISHMENT_DESC>"
							+ rs.getString("PUNISHMENT_DESC")
							+ "</PUNISHMENT_DESC>";
					xml = xml + "<LIST_SEQ_NO>"
							+ rs.getString("LIST_SEQ_NO")
							+ "</LIST_SEQ_NO>";
					
					if (rs.getString("PROCESS_FLOW_ID")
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
			String old_scale = request.getParameter("old_scale"); // 2
			String scale_Code = request.getParameter("scale_Code"); // 1
			int payScale = Integer.parseInt(request.getParameter("payscale")); // 3

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				// System.out.println("this is add"+t_id+" == "+t_desc);

				// select a1.old_payscale_code from hrm_pay_oldscale_mst a1
				// where a1.old_payscale_code=

				pss = con
						.prepareStatement("SELECT COUNT(PUNISHMENT_TYPE_ID) " +
								"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
								"WHERE PUNISHMENT_TYPE_ID='"+ scale_Code + "'"  );
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) {

					val = rss.getInt(1);
					// System.out.println("value"+val);

				}

				if (val >= 1) {
					xml = xml + "<flag>same</flag>";

				} else {
		

					ps = con.prepareStatement("INSERT " +
							"INTO HRM_DP_PUNISHMENT_TYPES_MST " +
							"  ( " +
							"    PUNISHMENT_TYPE_ID, " +
							"    PUNISHMENT_DESC, " +
							"    UPDATED_BY_USER_ID, " +
							"    UPDATED_DATE, " +
							"    PROCESS_FLOW_ID, " +
							"    LIST_SEQ_NO " +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    '"+scale_Code+"', " +
							"    '"+old_scale+"', " +
							"    '"+updatedby+"', " +
							"    sysdate, " +
							"    'CR', " +
							"    "+payScale+" " +
							"  )"
);

					ps.executeUpdate();
				
					ps = con.prepareStatement("SELECT PUNISHMENT_TYPE_ID, " +
							"  PUNISHMENT_DESC, " +
							"  UPDATED_BY_USER_ID, " +
							"  UPDATED_DATE, " +
							"  PROCESS_FLOW_ID, " +
							"  LIST_SEQ_NO " +
							"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
							"ORDER BY list_seq_no"

	);
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) {

						xml = xml + "<PUNISHMENT_TYPE_ID>"
								+ rs.getString("PUNISHMENT_TYPE_ID")
								+ "</PUNISHMENT_TYPE_ID>";
						xml = xml + "<PUNISHMENT_DESC>"
								+ rs.getString("PUNISHMENT_DESC")
								+ "</PUNISHMENT_DESC>";
						xml = xml + "<LIST_SEQ_NO>"
								+ rs.getString("LIST_SEQ_NO")
								+ "</LIST_SEQ_NO>";
						
						if (rs.getString("PROCESS_FLOW_ID")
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
			// System.out.println("add xml"+xml);

		} else if (command.equalsIgnoreCase("Update")) {

			String a = request.getParameter("scale_Code");
			String b = request.getParameter("old_scale");
			int payscale = Integer.parseInt(request.getParameter("payscale"));
			xml = "<response><command>Update</command>";
			try {

				// update hrm_pay_oldscale_mst set
				// old_pay_scale='1000-20',gradepay_code='222',process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id='11263'
				// where old_payscale_code='2'
				

				ps = con.prepareStatement("UPDATE HRM_DP_PUNISHMENT_TYPES_MST " +
						"SET PUNISHMENT_DESC      ='"+b+"', " +
						"  UPDATED_BY_USER_ID     = '"+updatedby+"', " +
						"  UPDATED_DATE           = sysdate, " +
						"  PROCESS_FLOW_ID        = 'MD', " +
						"  LIST_SEQ_NO            = "+payscale+" " +
						"WHERE PUNISHMENT_TYPE_ID = '"+a+"'"
);
				

				ps.executeUpdate();

				// started

				ps = con.prepareStatement("SELECT PUNISHMENT_TYPE_ID, " +
						"  PUNISHMENT_DESC, " +
						"  UPDATED_BY_USER_ID, " +
						"  UPDATED_DATE, " +
						"  PROCESS_FLOW_ID, " +
						"  LIST_SEQ_NO " +
						"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
						"ORDER BY list_seq_no"

);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<PUNISHMENT_TYPE_ID>"
							+ rs.getString("PUNISHMENT_TYPE_ID")
							+ "</PUNISHMENT_TYPE_ID>";
					xml = xml + "<PUNISHMENT_DESC>"
							+ rs.getString("PUNISHMENT_DESC")
							+ "</PUNISHMENT_DESC>";
					xml = xml + "<LIST_SEQ_NO>"
							+ rs.getString("LIST_SEQ_NO")
							+ "</LIST_SEQ_NO>";
					
					if (rs.getString("PROCESS_FLOW_ID")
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
		} else if (command.equalsIgnoreCase("loadpay_ele")) {
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con
						.prepareStatement("select a1.gradepay_code, a1.gradepay from hrm_pay_gradepay_mst a1  where process_flow_status_id='FR' and PAY_BAND_CODE='"
								+ pay_type + "' order by a1.gradepay");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					xml = xml + "<pay_element_id>"
							+ rss.getString("gradepay_code")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>" + rss.getInt("gradepay")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			// System.out.println(xml);
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {
				// System.out.println(request.getQueryString());
				String numbers = request.getParameter("tid1");
				// t_id = Integer.getInteger(request.getParameter("t_id"));
				// t_id = request.getParameter("tid1");

				ps = con.prepareStatement("DELETE FROM HRM_DP_PUNISHMENT_TYPES_MST WHERE PUNISHMENT_TYPE_ID = '"+numbers+"'");
				//ps.setString(1, numbers);

				ps.executeUpdate();
				ps = con.prepareStatement("SELECT PUNISHMENT_TYPE_ID, " +
						"  PUNISHMENT_DESC, " +
						"  UPDATED_BY_USER_ID, " +
						"  UPDATED_DATE, " +
						"  PROCESS_FLOW_ID, " +
						"  LIST_SEQ_NO " +
						"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
						"ORDER BY list_seq_no"

);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<PUNISHMENT_TYPE_ID>"
							+ rs.getString("PUNISHMENT_TYPE_ID")
							+ "</PUNISHMENT_TYPE_ID>";
					xml = xml + "<PUNISHMENT_DESC>"
							+ rs.getString("PUNISHMENT_DESC")
							+ "</PUNISHMENT_DESC>";
					xml = xml + "<LIST_SEQ_NO>"
							+ rs.getString("LIST_SEQ_NO")
							+ "</LIST_SEQ_NO>";
					
					if (rs.getString("PROCESS_FLOW_ID")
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
			System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {
				// System.out.println(request.getQueryString());
				String numbers = request.getParameter("tid1");
				// t_id = Integer.getInteger(request.getParameter("t_id"));
				// t_id = request.getParameter("tid1");

				

				ps = con.prepareStatement("UPDATE HRM_DP_PUNISHMENT_TYPES_MST " +
						"SET PROCESS_FLOW_ID      = 'FR', " +
						"  UPDATED_BY_USER_ID     ='"+updatedby+"', " +
						"  UPDATED_DATE           = sysdate " +
						"WHERE PUNISHMENT_TYPE_ID = ?");
				
				ps.setString(1, numbers);

				ps.executeUpdate();
				// System.out.println("validated");

				xml = xml + "<flag>success</flag>";

				ps = con.prepareStatement("SELECT PUNISHMENT_TYPE_ID, " +
						"  PUNISHMENT_DESC, " +
						"  UPDATED_BY_USER_ID, " +
						"  UPDATED_DATE, " +
						"  PROCESS_FLOW_ID, " +
						"  LIST_SEQ_NO " +
						"FROM HRM_DP_PUNISHMENT_TYPES_MST " +
						"ORDER BY list_seq_no"

);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<PUNISHMENT_TYPE_ID>"
							+ rs.getString("PUNISHMENT_TYPE_ID")
							+ "</PUNISHMENT_TYPE_ID>";
					xml = xml + "<PUNISHMENT_DESC>"
							+ rs.getString("PUNISHMENT_DESC")
							+ "</PUNISHMENT_DESC>";
					xml = xml + "<LIST_SEQ_NO>"
							+ rs.getString("LIST_SEQ_NO")
							+ "</LIST_SEQ_NO>";
					
					if (rs.getString("PROCESS_FLOW_ID")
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

		// System.out.println(xml);
		out.println(xml);
		out.close();

	}

}
