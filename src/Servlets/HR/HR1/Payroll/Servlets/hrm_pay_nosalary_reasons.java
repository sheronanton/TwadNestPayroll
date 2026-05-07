package Servlets.HR.HR1.Payroll.Servlets;

import java.io.*;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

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

public class hrm_pay_nosalary_reasons extends HttpServlet {
	private Connection connection = null;
	private Statement statement = null;
	private ResultSet results2 = null;
	private ResultSet results3 = null;
	private PreparedStatement ps = null;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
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
			try {
				statement = connection.createStatement();
				connection.clearWarnings();
			} catch (SQLException e) {
				System.out.println("Exception in creating statement:" + e);
			}
		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		/**
		 * Variables Declaration
		 */
		String strCommand = "";
		String xml = "";
		int ret_code = 0;
		String salarycode = null;
		String salarydesc = "";

		String process_flow_id = null;

		/**
		 * Set Content Type
		 */
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		/**
		 * Session Checking
		 */
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath() + "/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);
		String updatedby = (String) session.getAttribute("UserId");

		
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			

		} catch (Exception e) {
			System.out.println(e);
		}

		try {
			
			salarydesc = request.getParameter("salarydesc").toUpperCase();
			

		} catch (Exception e) {
			System.out.println("in getting values in all other values **** "
					+ e);
		}

		/**
		 * Delete Operation
		 */
		if (strCommand.equalsIgnoreCase("Delete")) {
			xml = "<response><command>Delete</command>";
			try {
				salarycode = request.getParameter("salarycode");
			} catch (Exception e) {
				System.out.println("in getting values in cadre id**** " + e);
			}

			try {

				PreparedStatement pstmt = connection
						.prepareStatement("delete from hrm_pay_nosalary_reasons_mst where NOSALARY_REASON_ID=?");
				pstmt.setString(1, salarycode);
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><salarycode>" + salarycode
						+ "</salarycode>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		} else if (strCommand.equalsIgnoreCase("Validate")) {
			xml = "<response><command>Validate</command>";
			try {
				salarycode = request.getParameter("salarycode");
			} catch (Exception e) {
				System.out.println("in getting values in salarycode**** " + e);
			}
			System.out.println(salarycode);

			try {

				PreparedStatement pstmt = connection
						.prepareStatement("Update hrm_pay_nosalary_reasons_mst set PROCESS_FLOW_ID='FR' where NOSALARY_REASON_ID=?");
				pstmt.setString(1, salarycode);
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><salarycode>" + salarycode
						+ "</salarycode>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		}

		else if (strCommand.equalsIgnoreCase("Update")) {

			salarycode = request.getParameter("salarycode");
			salarydesc = request.getParameter("salarydesc");
			java.sql.Timestamp ts = null;
			long l = System.currentTimeMillis();
			ts = new Timestamp(l);

			xml = "<response><command>Update</command>";
			try {

				PreparedStatement pstmt = connection
						.prepareStatement("update   hrm_pay_nosalary_reasons_mst set NOSALARY_REASON_ID=?,NOSALARY_REASON_DESC=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=? where NOSALARY_REASON_ID='"
								+ salarycode + "'");

				pstmt.setString(1, salarycode);
				pstmt.setString(2, salarydesc);

				pstmt.setString(3, updatedby);
				pstmt.setTimestamp(4, ts);
				pstmt.setString(5, "CR");
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><salarycode>" + salarycode
						+ "</salarycode>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		}
		

		else if (strCommand.equalsIgnoreCase("Add")) {
			xml = "<response><command>Add</command>";
			int auto_no = 0;
			try {
				salarycode = request.getParameter("salarycode");
				salarydesc = request.getParameter("salarydesc");
			} catch (Exception e) {
				System.out.println("in getting values in salarycode**** " + e);
			}
			System.out.println(salarycode);

			try {

				PreparedStatement pstmt1 = connection
						.prepareStatement("select max(NOSALARY_REASON_ID) from hrm_pay_nosalary_reasons_mst");
				results2 = pstmt1.executeQuery();

				while (results2.next()) {

					auto_no = (results2.getInt(1)) + 1;

				}
				java.sql.Timestamp ts = null;
				long l = System.currentTimeMillis();
				ts = new Timestamp(l);

				PreparedStatement pstmt = connection
						.prepareStatement("insert into  hrm_pay_nosalary_reasons_mst (NOSALARY_REASON_ID,NOSALARY_REASON_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)values(?,?,?,?,?)");
				pstmt.setInt(1, auto_no);
				pstmt.setString(2, salarydesc);
				pstmt.setString(3, updatedby);
				pstmt.setTimestamp(4, ts);
				pstmt.setString(5, "CR");
				pstmt.executeQuery();
				xml = xml + "<flag>success</flag><salarycode>" + salarycode
						+ "</salarycode>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		}

		else if (strCommand.equals("Get")) {
			xml = "<response><command>Get</command>";
			try {
				System.out.println("bef res");

				results2 = statement
						.executeQuery("select * from hrm_pay_nosalary_reasons_mst order by NOSALARY_REASON_ID ");
				System.out.println("aft res");
				try {
					xml = xml + "<flag>success</flag>";
					while (results2.next()) {

						salarycode = results2.getString("NOSALARY_REASON_ID");
						salarydesc = results2.getString("NOSALARY_REASON_DESC");

						process_flow_id = results2.getString("PROCESS_FLOW_ID");

						xml = xml + "<salarycode>" + salarycode
								+ "</salarycode><salarydesc>" + salarydesc
								+ "</salarydesc><process_flow_id>"
								+ process_flow_id + "</process_flow_id>";
					}
				} catch (Exception aee) {
					System.out
							.println("Exception in the getting values OF GET: "
									+ aee);
				}
				results2.close();
				response.setHeader("cache-control", "no-cache");
			} catch (Exception e1) {
				System.out.println("Exception is in Get" + e1);
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";
		}

		System.out.println("xml is : " + xml);
		pw.write(xml);
		pw.flush();
		pw.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String output = "";
		try {
			output = request.getParameter("output");
		} catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		try {
			Map parameters = new HashMap();
			String s = "", MyQry = "";
			MyQry = "select * from hrm_pay_nosalary_reasons_mst order by NOSALARY_REASON_ID";
			s = request
					.getRealPath("/WEB-INF/ReportSrc/nosalary_reasons_report.jrxml");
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
						"attachment;filename=\"nosalary_reasons_report.pdf\"");
				os.write(JasperManager.printReportToPdf(jasperPrint));
				os.close();
			} else if (output.equalsIgnoreCase("excel")) {
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"nosalary_reasons_report.xls\"");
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

				response.setContentType("text/html");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"nosalary_reasons_report.html\"");
				PrintWriter out = response.getWriter();
				JRHtmlExporter exporter = new JRHtmlExporter();

				exporter
						.setParameter(
								JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,
								false);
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
