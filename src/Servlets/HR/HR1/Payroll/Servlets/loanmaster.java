package Servlets.HR.HR1.Payroll.Servlets;

import java.io.*;

import java.io.ByteArrayOutputStream;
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

public class loanmaster extends HttpServlet {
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
		String code1 = "";
		String name1 = "";
		String sname1 = "";
		String ltype1 = "";
		String ltype2 = "";
		String inst1 = "";
		int maxamt1 = 0;
		String code_chk = "";
		String sql = "";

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

		/**
		 * Delete Operation
		 */
		if (strCommand.equalsIgnoreCase("Delete")) {
			xml = "<response><command>Delete</command>";
			try {
				code1 = request.getParameter("code1");
			} catch (Exception e) {
				System.out.println("in getting values in code**** " + e);
			}

			try {

				PreparedStatement pstmt = connection
						.prepareStatement("delete from HRM_LNADV_LOANS_MST where LOAN_CODE=?");
				pstmt.setString(1, code1);
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><code1>" + code1 + "</code1>";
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
				code1 = request.getParameter("code1");
			} catch (Exception e) {
				System.out.println("in getting values in code1**** " + e);
			}
			System.out.println(code1);

			try {

				PreparedStatement pstmt = connection
						.prepareStatement("Update HRM_LNADV_LOANS_MST set PROCESS_FLOW_ID='FR' where LOAN_CODE=?");
				pstmt.setString(1, code1);
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><code1>" + code1 + "</code1>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		}

		else if (strCommand.equalsIgnoreCase("Update")) {

			code1 = request.getParameter("code1");
			name1 = request.getParameter("name1");
			sname1 = request.getParameter("sname1");
			ltype1 = request.getParameter("ltype1");
			inst1 = request.getParameter("inst1");
			maxamt1 = Integer.parseInt(request.getParameter("maxamt1"));
			System.out.println(code1);
			System.out.println(name1);
			System.out.println(sname1);
			System.out.println(ltype1);
			System.out.println(inst1);
			System.out.println(maxamt1);

			java.sql.Timestamp ts = null;
			long l = System.currentTimeMillis();
			ts = new Timestamp(l);

			xml = "<response><command>Update</command>";
			try {

				PreparedStatement pstmt = connection
						.prepareStatement("update HRM_LNADV_LOANS_MST set LOAN_CODE=?,LOAN_DESC=?,LOAN_SHORT_DESC=?,LOAN_TYPE=?,INT_APPLICABLE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,MAX_AMT_ALLOWED=? where LOAN_CODE='"
								+ code1 + "'");

				pstmt.setString(1, code1);
				pstmt.setString(2, name1);
				pstmt.setString(3, sname1);
				pstmt.setString(4, ltype1);
				pstmt.setString(5, inst1);
				pstmt.setString(6, updatedby);
				pstmt.setTimestamp(7, ts);
				pstmt.setString(8, "CR");
				pstmt.setInt(9, maxamt1);
				pstmt.executeUpdate();
				xml = xml + "<flag>success</flag><code1>" + code1 + "</code1>";
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";
			System.out.println(xml);

		}

		else if (strCommand.equalsIgnoreCase("Add")) {
			xml = "<response><command>Add</command>";

			try {
				code1 = request.getParameter("code1");
				name1 = request.getParameter("name1");
				sname1 = request.getParameter("sname1");
				ltype1 = request.getParameter("ltype1");
				inst1 = request.getParameter("inst1");
				maxamt1 = Integer.parseInt(request.getParameter("maxamt1"));
				System.out.println(code1);
			} catch (Exception e) {
				System.out.println("in getting values in code1**** " + e);
			}
			System.out.println(code1);

			try {

				java.sql.Timestamp ts = null;
				long l = System.currentTimeMillis();
				ts = new Timestamp(l);

				PreparedStatement pstmt = connection
						.prepareStatement("insert into HRM_LNADV_LOANS_MST (LOAN_CODE,LOAN_DESC,LOAN_SHORT_DESC,LOAN_TYPE,INT_APPLICABLE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,MAX_AMT_ALLOWED) values(?,?,?,?,?,?,?,?,?)");
				pstmt.setString(1, code1);
				pstmt.setString(2, name1);
				pstmt.setString(3, sname1);
				pstmt.setString(4, ltype1);
				pstmt.setString(5, inst1);
				pstmt.setString(6, updatedby);
				pstmt.setTimestamp(7, ts);
				pstmt.setString(8, "CR");
				pstmt.setInt(9, maxamt1);

				pstmt.executeQuery();
				xml = xml + "<flag>success</flag><code1>" + code1 + "</code1>";
				System.out.println(xml);
				pstmt.close();
			} catch (SQLException e) {
				ret_code = e.getErrorCode();
				System.err.println(ret_code + e.getMessage());
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";

		}

		if (strCommand.equalsIgnoreCase("check")) {

			try {
				code1 = request.getParameter("code1") != null ? request
						.getParameter("code1").trim() : "";

				sql = "select * from HRM_LNADV_LOANS_MST where LOAN_CODE='"
						+ code1 + "'";
				// System.out.println(sql);
				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				if (rs.next()) {
					xml = "<response><flag>success</flag><command>existing</command></response>";
				} else {
					xml = "<response><flag>success</flag><command>Notexisting</command></response>";
				}
			} catch (Exception e) {
				xml = "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
		} else if (strCommand.equals("Get")) {
			xml = "<response><command>Get</command>";
			try {
				System.out.println("bef res");

				results2 = statement
						.executeQuery("select * from HRM_LNADV_LOANS_MST order by LOAN_CODE ");
				System.out.println("aft res");
				try {
					xml = xml + "<flag>success</flag>";
					while (results2.next()) {

						code1 = results2.getString("LOAN_CODE");
						name1 = results2.getString("LOAN_DESC");
						sname1 = results2.getString("LOAN_SHORT_DESC");
						ltype1 = results2.getString("LOAN_TYPE");
						inst1 = results2.getString("INT_APPLICABLE");
						maxamt1 = results2.getInt("MAX_AMT_ALLOWED");

						process_flow_id = results2.getString("PROCESS_FLOW_ID");

						xml = xml + "<code1>" + code1 + "</code1><name1>"
								+ name1 + "</name1><sname1>" + sname1
								+ "</sname1><ltype1>" + ltype1
								+ "</ltype1><inst1>" + inst1
								+ "</inst1><maxamt1>" + maxamt1
								+ "</maxamt1><process_flow_id>"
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
			MyQry = "SELECT LOAN_CODE,loan_desc,loan_short_desc,CASE WHEN LOAN_TYPE='S' THEN 'Short Term' ELSE 'Long Term' END loantype , CASE WHEN int_applicable='Y'  THEN 'Yes' ELSE 'N' END Intappl,max_amt_allowed FROM HRM_LNADV_LOANS_MST";
			s = request.getRealPath("/WEB-INF/ReportSrc/loan_mst.jrxml");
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
						"attachment;filename=\"loan_mst.pdf\"");
				os.write(JasperManager.printReportToPdf(jasperPrint));
				os.close();
			} else if (output.equalsIgnoreCase("excel")) {
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"loan_mst.xls\"");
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
						"attachment;filename=\"loan_mst.html\"");
				PrintWriter out = response.getWriter();
				JRHtmlExporter exporter = new JRHtmlExporter();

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
