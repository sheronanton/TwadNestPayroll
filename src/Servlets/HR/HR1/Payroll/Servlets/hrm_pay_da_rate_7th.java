package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

public class hrm_pay_da_rate_7th extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection connection = null;
		Connection con = null;
		Statement statement = null; 

		ResultSet results3 = null;
		ResultSet result = null;
		PreparedStatement st = null;
		Statement stt = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";

		String board_pro_date1 = "";
		String date_from1 = "";
		String date_to1 = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);

		int count = 0;
		int auto_no = 0;
		// int da_slno=0;
		int da_rate = 0;
		String board_pro = "", board_date = "", board_pro_date = "", date_from = "", date_to = "";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");
		String daArrEff=null;
		String daSupEff=null;

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			if (strCommand.equalsIgnoreCase("Get")) {
				xml = "Database Service not Available";
			} else {
				xml = "<response><status>success</status><value>databaseError</value></response>";
			}
			pw.write(xml);
			pw.flush();
			pw.close();
			System.out.println("databse connection error");
			return;
		}

		// System.out.println("##########554545##Enter servlet");
		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				// int da_slno = 0;
				// da_slno = Integer.parseInt(request.getParameter("da_slno"));
				board_pro = request.getParameter("board_pro");
				board_pro_date = request.getParameter("board_pro_date");
				da_rate = Integer.parseInt(request.getParameter("da_rate"));
				date_from = request.getParameter("date_from");
				date_to = request.getParameter("date_to");
				daArrEff = request.getParameter("daArrEffect");
				daSupEff = request.getParameter("daSupEffect");

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = board_pro_date;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(board_pro_date.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = date_from;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(date_from.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = date_to;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(date_to.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);

				long l = System.currentTimeMillis();
				ts = new Timestamp(l);

				PreparedStatement pstmt1 = con
						.prepareStatement("select max(DA_RATE_SLNO) from HRM_PAY_DA_RATE_MST_7TH");
				result = pstmt1.executeQuery();

				while (result.next()) {

					auto_no = (result.getInt(1)) + 1;

				}

				sql = "insert into HRM_PAY_DA_RATE_MST_7TH (BP_NO,BP_DATE,DA_RATE,DATE_EFFECTIVE_FROM,DATE_EFFECTIVE_TO,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,DA_RATE_SLNO,DA_ARR_EFFECT,DA_SUP_EFFECT)values(?,?,?,?,?,?,?,?,?,?,?)";

				st = con.prepareStatement(sql);

				st.setString(1, board_pro);
				st.setDate(2, f1);
				st.setInt(3, da_rate);
				st.setDate(4, f2);
				st.setDate(5, f3);
				st.setString(6, updatedby);
				st.setTimestamp(7, ts);
				st.setString(8, "CR");
				st.setInt(9, auto_no);
				st.setString(10, daArrEff);
				st.setString(11, daSupEff);
				st.executeQuery();

				xml = "<response><status>success</status><value>added</value></response>";

			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
			// xml=xml+"</response>";

		}

		if (strCommand.equalsIgnoreCase("Get")) {
			try {
				System.out.println("enter get");
				int j = 0;
				int da_slno = 0;

				Statement st1 = con.createStatement();
				// PreparedStatement st11 = null;
				sql = "select * from HRM_PAY_DA_RATE_MST_7TH order by DA_RATE_SLNO";
				result = st1.executeQuery(sql);
				xml += "<response>";
				while (result.next()) {
					try {

						sql = "select DA_RATE_SLNO from HRM_PAY_DA_RATE_MST_7TH where DA_RATE_SLNO=?";
						System.out.println(">>>>>>>>>... " + sql);
						st = con.prepareStatement(sql);

						st.setInt(1, result.getInt("DA_RATE_SLNO"));
						ResultSet result1 = st.executeQuery();

						java.sql.Date DateOfFormation1 = result
								.getDate("BP_DATE");

						java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						board_pro_date1 = sdf1.format(DateOfFormation1);

						java.sql.Date DateOfFormation2 = result
								.getDate("DATE_EFFECTIVE_FROM");

						java.text.SimpleDateFormat sdf2 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						date_from1 = sdf2.format(DateOfFormation2);

						java.sql.Date DateOfFormation3 = result
								.getDate("DATE_EFFECTIVE_TO");

						java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						date_to1 = sdf3.format(DateOfFormation3);

					} catch (Exception e) {
						e.printStackTrace();
					}

					j++;

					count++;

					xml += "<da_slno>" + result.getInt("DA_RATE_SLNO")
							+ "</da_slno>" + "<board_pro>"
							+ result.getString("BP_NO") + "</board_pro>"
							+ "<board_pro_date>" + board_pro_date1
							+ "</board_pro_date>" + "<da_rate>"
							+ result.getInt("DA_RATE") + "</da_rate>"
							+ "<date_from>" + date_from1 + "</date_from>"
							+ "<date_to>" + date_to1 + "</date_to>"
							+ "<PROCESS_FLOW_ID>"
							+ result.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>"
							+ "<DA_ARR_EFFECT>"
							+ result.getString("DA_ARR_EFFECT")
							+ "</DA_ARR_EFFECT>"
							+ "<DA_SUP_EFFECT>"
							+ result.getString("DA_SUP_EFFECT")
							+ "</DA_SUP_EFFECT>";
				}
				System.out.println("j value" + j + sql);

				if (count == 0) {

					xml += "<status>Nodata</status>";
				} else {
					xml += "<status>success</status>";
				}
				xml += "</response>";
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

		/* ========================= */

		if (strCommand.equalsIgnoreCase("Update")) {
			try {
				int da_slno = 0;
				da_slno = Integer.parseInt(request.getParameter("da_slno"));
				board_pro = request.getParameter("board_pro");
				board_pro_date = request.getParameter("board_pro_date");
				da_rate = Integer.parseInt(request.getParameter("da_rate"));
				date_from = request.getParameter("date_from");
				date_to = request.getParameter("date_to");
				daArrEff = request.getParameter("daArrEffect");
				daSupEff = request.getParameter("daSupEffect");

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = board_pro_date;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(board_pro_date.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = date_from;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(date_from.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = date_to;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(date_to.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);

				long l = System.currentTimeMillis();
				ts = new Timestamp(l);

				// System.out.println("-------------");

				sql = "update HRM_PAY_DA_RATE_MST_7TH set DA_RATE_SLNO=?,BP_NO=?,BP_DATE=?,DA_RATE=?,DATE_EFFECTIVE_FROM=?,DATE_EFFECTIVE_TO=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,DA_ARR_EFFECT=?,DA_SUP_EFFECT=? where DA_RATE_SLNO='"
						+ da_slno + "'";
				st = con.prepareStatement(sql);

				System.out.println(sql);
				st.setInt(1, da_slno);
				st.setString(2, board_pro);
				st.setDate(3, f1);
				st.setInt(4, da_rate);
				st.setDate(5, f2);
				st.setDate(6, f3);
				st.setString(7, updatedby);
				st.setTimestamp(8, ts);
				st.setString(9, "MD");
				st.setString(10, daArrEff);
				st.setString(11, daSupEff);
				st.executeUpdate();
				xml = "<response><status>success</status><value>update</value></response>";

			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("Delete")) {
			try {
				int da_slno = 0;
				da_slno = Integer.parseInt(request.getParameter("da_slno"));
				sql = "delete from HRM_PAY_DA_RATE_MST_7TH where DA_RATE_SLNO='"
						+ da_slno + "'";
				// System.out.println(sql);
				Statement st1 = con.createStatement();
				st1.execute(sql);
				xml = "<response><status>success</status><value>delete</value></response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}

		if (strCommand.equalsIgnoreCase("Validate")) {
			try {
				int da_slno = 0;
				int j = 0;
				da_slno = Integer.parseInt(request.getParameter("da_slno"));
				board_pro = request.getParameter("board_pro");
				board_pro_date = request.getParameter("board_pro_date");
				da_rate = Integer.parseInt(request.getParameter("da_rate"));
				date_from = request.getParameter("date_from");
				date_to = request.getParameter("date_to");
				daArrEff = request.getParameter("daArrEffect");
				daSupEff = request.getParameter("daSupEffect");

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = board_pro_date;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(board_pro_date.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = date_from;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(date_from.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = date_to;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(date_to.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);

				long l = System.currentTimeMillis();
				ts = new Timestamp(l);

				sql = "update HRM_PAY_DA_RATE_MST_7TH set DA_RATE_SLNO=?,BP_NO=?,BP_DATE=?,DA_RATE=?,DATE_EFFECTIVE_FROM=?,DATE_EFFECTIVE_TO=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,DA_ARR_EFFECT=?,DA_SUP_EFFECT=? where DA_RATE_SLNO='"
						+ da_slno + "'";
				st = con.prepareStatement(sql);
				// xml += "<response>";

				System.out.println(sql);
				st.setInt(1, da_slno);
				st.setString(2, board_pro);
				st.setDate(3, f1);
				st.setInt(4, da_rate);
				st.setDate(5, f2);
				st.setDate(6, f3);
				st.setString(7, updatedby);
				st.setTimestamp(8, ts);
				st.setString(9, "FR");
				st.setString(10, daArrEff);
				st.setString(11, daSupEff);
				st.executeUpdate();
				st = con
						.prepareStatement("select * from HRM_PAY_DA_RATE_MST_7TH order by da_rate_slno");
				result = st.executeQuery();
				xml += "<response>";
				// xml=xml+"<status>success</status>";

				while (result.next()) {
					try {

						java.sql.Date DateOfFormation1 = result
								.getDate("BP_DATE");

						java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						board_pro_date1 = sdf1.format(DateOfFormation1);

						java.sql.Date DateOfFormation2 = result
								.getDate("DATE_EFFECTIVE_FROM");

						java.text.SimpleDateFormat sdf2 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						date_from1 = sdf2.format(DateOfFormation2);

						java.sql.Date DateOfFormation3 = result
								.getDate("DATE_EFFECTIVE_TO");

						java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						date_to1 = sdf3.format(DateOfFormation3);

					} catch (Exception e) {
						e.printStackTrace();
					}

					xml += "<status>success</status><value>validate</value><da_slno>"
							+ result.getInt("DA_RATE_SLNO")
							+ "</da_slno>"
							+ "<board_pro>"
							+ result.getString("BP_NO")
							+ "</board_pro>"
							+ "<board_pro_date>"
							+ board_pro_date1
							+ "</board_pro_date>"
							+ "<da_rate>"
							+ result.getInt("DA_RATE")
							+ "</da_rate>"
							+ "<date_from>"
							+ date_from1
							+ "</date_from>"
							+ "<date_to>"
							+ date_to1
							+ "</date_to>"
							+ "<PROCESS_FLOW_ID>"
							+ result.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>";

				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		if (strCommand.equalsIgnoreCase("Edit")) {
			try {
				int da_slno = 0;
				da_slno = Integer.parseInt(request.getParameter("da_slno"));
				sql = "select * from HRM_PAY_DA_RATE_MST_7TH where DA_RATE_SLNO=?";
				// System.out.println(sql);
				st = con.prepareStatement(sql);
				st.setInt(1, da_slno);
				result = st.executeQuery();

				while (result.next()) {

					java.sql.Date DateOfFormation1 = result.getDate("BP_DATE");

					java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					board_pro_date1 = sdf1.format(DateOfFormation1);

					java.sql.Date DateOfFormation2 = result
							.getDate("DATE_EFFECTIVE_FROM");

					java.text.SimpleDateFormat sdf2 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					date_from1 = sdf2.format(DateOfFormation2);

					java.sql.Date DateOfFormation3 = result
							.getDate("DATE_EFFECTIVE_TO");

					java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					date_to1 = sdf3.format(DateOfFormation3);

					xml = "<response><status>success</status><value>no</value><da_slno>"
							+ result.getInt("DA_RATE_SLNO")
							+ "</da_slno>"
							+ "<board_pro>"
							+ result.getString("BP_NO")
							+ "</board_pro>"
							+ "<board_pro_date>"
							+ board_pro_date1
							+ "</board_pro_date>"
							+ "<da_rate>"
							+ result.getInt("DA_RATE")
							+ "</da_rate>"
							+ "<date_from>"
							+ date_from1
							+ "</date_from>"
							+ "<date_to>"
							+ date_to1
							+ "</date_to>"
							+"<DA_ARR_EFFECT>"
							+result.getString("DA_ARR_EFFECT")
							+"</DA_ARR_EFFECT>"
							+"<DA_SUP_EFFECT>"
							+result.getString("DA_SUP_EFFECT")
							+"</DA_SUP_EFFECT>"
							+ "<PROCESS_FLOW_ID>"
							+ result.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID></response>";
				}
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}

		System.out.println(xml);
		pw.write(xml);
		pw.flush();
		pw.close();
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException

	{
		Connection con = null;
		try {
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		try {
			HttpSession session = request.getSession(false);
			if (session == null) {
				// System.out.println(request.getContextPath()+"/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");
			}
			// System.out.println(session);
		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		String output = "";
		try {
			output = request.getParameter("output");
		} catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		try {
			Map parameters = new HashMap();
			String s = "", MyQry = "";
			MyQry = "SELECT DA_RATE_SLNO,BP_NO,to_char(BP_DATE,'dd/mm/yyyy') as BP_DATE,DA_RATE,to_char(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') as DATE_EFFECTIVE_FROM,to_char(DATE_EFFECTIVE_TO,'dd/mm/yyyy') as DATE_EFFECTIVE_TO,DA_ARR_EFFECT,DA_SUP_EFFECT FROM HRM_PAY_DA_RATE_MST_7TH ORDER BY da_rate_slno";
			s = request.getRealPath("/WEB-INF/ReportSrc/da_rate_7th.jrxml");
			output = request.getParameter("output");
			JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
			System.out.println(MyQry);
			JRDesignQuery query = new JRDesignQuery();
			query.setText(MyQry);
			jasperDesign.setQuery(query);
			JasperReport jasperReport = JasperManager
					.compileReport(jasperDesign);
			JasperPrint jasperPrint = JasperManager.fillReport(jasperReport,
					null, con);
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			if (output.equalsIgnoreCase("pdf")) {
				OutputStream os = response.getOutputStream();
				response.setContentType("application/pdf");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"da_rate_details 7th.pdf\"");
				os.write(JasperManager.printReportToPdf(jasperPrint));
				os.close();
			} else if (output.equalsIgnoreCase("excel")) {
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"da_rate_details 7th.xls\"");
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
						"attachment;filename=\"da_rate_details 7th.html\"");
				PrintWriter out = response.getWriter();
				JRHtmlExporter exporter = new JRHtmlExporter();
				// File f=new
				// File(getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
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