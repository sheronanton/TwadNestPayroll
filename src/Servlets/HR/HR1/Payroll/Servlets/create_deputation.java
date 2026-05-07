package Servlets.HR.HR1.Payroll.Servlets;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

import java.io.PrintWriter;
import java.io.IOException;
import java.util.ResourceBundle;
import java.sql.*;
import java.util.*;

public class create_deputation extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	Connection connection = null;
	Connection con = null;
	Statement statement = null;
	ResultSet results = null;

	PreparedStatement statement1 = null;
	Statement stmt = null;
	ResultSet rset = null, rset1 = null;
	


	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		// / opening connection to the database

		try {

			LoadDriver driver = new LoadDriver();
			con=driver.getConnection();
			statement1 = con
					.prepareStatement("select OTHER_DEPT_OFFICE_ID,OTHER_DEPT_OFFICE_NAME from HRM_MST_OTHER_DEPT_OFFICES where OTHER_DEPT_ID=?");

		} catch (Exception e) {

			System.out.println("Exception in openeing connection:" + e);

		}
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		String xml = null;

		response.setHeader("Cache-Control", "no-cache");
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

		String serv = request.getParameter("serv");
		String op = request.getParameter("key");

		

		if (serv != null && op != null) {
			System.out.println(op + "" + serv);
			if (serv.equals("dept")) {
				try {

					statement1.setString(1, op);

					rset = statement1.executeQuery();

					out.write("<result>");
					String res = "", res1 = "";

					while (rset.next()) {
						res1 = rset.getString("OTHER_DEPT_OFFICE_ID");
						res = rset.getString("OTHER_DEPT_OFFICE_NAME");

						System.out.println(res);
						out.write("<dprt> <place id=\"" + res1 + "\"" + "> "
								+ res + "</place> </dprt> ");
					}
					out.write("</result>");
				} catch (Exception e) {
					System.out.println(e);
				}
			} else {
				if (serv.equals("desg")) {
					try {

						stmt = con.createStatement();
						rset1 = stmt
								.executeQuery("select DESIGNATION_ID,DESIGNATION from HRM_MST_DESIGNATIONS where SERVICE_GROUP_ID="
										+ op);
						out.write("<result>");
						String res = "";
						String res2 = "";

						while (rset1.next()) {

							res = rset1.getString("DESIGNATION_ID");
							res2 = rset1.getString("DESIGNATION");
							System.out.println(res);
							// out.write("<service> <desg>"+res.trim()+"</desg> </service>");
							out.write("<service> <desg id=\"" + res + "\""
									+ "> " + res2 + "</desg> </service> ");
						}
						out.write("</result>");
					} catch (Exception e) {
						System.out.println(e);
					}

				}

			}
		}

		else {

			try {

				String name_prf = request.getParameter("name_prf");
				String name_initial = request.getParameter("name_initial");
				String name = request.getParameter("name");
				String department = request.getParameter("department");
				int off_deput = Integer.parseInt(request
						.getParameter("off_deput"));
				String desg_prnt = request.getParameter("desg_prnt");
				String desg_twad = request.getParameter("desg_twad");

				String doj = request.getParameter("doj");
				String post_or_no = request.getParameter("post_or_no");
				String pod = request.getParameter("pod");
				int int_perio_dept = Integer.parseInt(request
						.getParameter("int_perio_dept"));
				String gender = request.getParameter("gender");
				String hadicapped = request.getParameter("hadicapped");
				String dob = request.getParameter("dob");
				String pan_no = request.getParameter("pan_no");
				String gpf = request.getParameter("gpf");
				String remark = request.getParameter("remark");

				String userid = (String) session.getAttribute("UserId");
				System.out.println("session id is:" + userid);
				String updatedby = (String) session.getAttribute("UserId");

				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date date = new java.util.Date();
				String dateString = dateFormat.format(date);
				java.sql.Timestamp ts = null;
				ts = new java.sql.Timestamp(dateFormat.parse(dateString)
						.getTime());

				System.out.println("values retrived sucessfully");

				String sql = "";
				sql = "insert into HRM_MST_DEPUTN_EMPLOYEES(DEPUTATIONIST_NAME,DEPUTATIONIST_INITIAL,DEPUTATIONIST_PREFIX,GPF_NUMBER,PAN_NO,DATE_OF_BIRTH,GENDER,IS_HANDICAPPED,OTHER_DEPT_ID,OTHER_DEPT_OFFICE_ID,DATE_OF_JOINING,POSTING_ORDER_NO,POSTING_ORDER_DATE,INITITAL_DEPTNPERIOD_MONTHS,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,DES_IN_PARENT_DEPT,DES_IN_TWAD,DEPUTATIONIST_ID) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

				/*-----------------------------------------Date Conversion---------------------------------------------*/

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = doj;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(doj.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = pod;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(pod.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = dob;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(dob.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);

				long l = System.currentTimeMillis();
				ts = new Timestamp(l);
				
				PreparedStatement pstmt1 = con
				.prepareStatement("select max(DEPUTATIONIST_ID) from HRM_MST_DEPUTN_EMPLOYEES");
		results = pstmt1.executeQuery();
int auto_no=0;
		while (results.next()) {

			 auto_no = (results.getInt(1)) + 1;
		}

				System.out.println("query : " + sql);
				PreparedStatement ps = null;
				ps = con.prepareStatement(sql);
					

				ps.setString(1, name);
				ps.setString(2, name_initial);
				ps.setString(3, name_prf);
				ps.setString(4, gpf);
				ps.setString(5, pan_no);
				ps.setDate(6, f3);
				ps.setString(7, gender);
				ps.setString(8, hadicapped);
				ps.setString(9, department);
				ps.setInt(10, off_deput);
				ps.setDate(11, f1);
				ps.setString(12, post_or_no);
				ps.setDate(13, f2);
				ps.setInt(14, int_perio_dept);
				ps.setString(15, remark);
				System.out.println("session id is:" + userid);
				ps.setString(16, updatedby);
				ps.setTimestamp(17, ts);
				ps.setString(18, desg_prnt);
				ps.setString(19, desg_twad);
				ps.setInt(20,auto_no);
				ps.executeUpdate();
				System.out.println("Record Inserted Successfully");

				xml = "<response>";

				xml = xml + "<flag>success</flag>";
				
				xml = xml + "</response>";
				System.out.println(xml);
				out.println(xml);

			}

			catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();

			}

		}

		out.close();
	}

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);

	}

}