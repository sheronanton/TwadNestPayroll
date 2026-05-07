package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class EmpSelectionPopupforOffice_7th extends HttpServlet {

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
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
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		ResultSet rs = null;
		PreparedStatement ps = null;
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

		String xml = "";
		String strCommand = "";
		int sgroup = 0;
		try {
			strCommand = request.getParameter("Command");
			System.out.println("assign....." + strCommand);
			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}

		if (strCommand.equalsIgnoreCase("Emp")) {
			xml = "<response>";

			try {
				System.out.println("sgroup::" + sgroup);

				int count = 0;

				UserProfile empProfile = (UserProfile) session
						.getAttribute("UserProfile");

				System.out.println("user id::" + empProfile.getEmployeeId());
				int empid = empProfile.getEmployeeId();
				int oid = 0;

				ps = con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
				ps.setInt(1, empid);
				rs = ps.executeQuery();
				if (rs.next()) {
					oid = rs.getInt("OFFICE_ID");
				}
				rs.close();
				ps.close();

				String sql = "SELECT Offid, " 
				+"  Employee_Id, " 
				+"  Employee_Name, " 
				+"  Employee_Initial , " 
				+"  Gpf_No, " 
				+"  Designation, " 
				+"  EMPLOYEE_STATUS_ID, " 
				+"  Dob " 
				+"FROM " 
				+"  (SELECT Office_Id AS Offid, " 
				+"    Office_Name " 
				+"  FROM Com_Mst_Offices " 
				+"  WHERE Office_Id=? " 
				+"  )Aa " 
				+"LEFT OUTER JOIN " 
				+"  (SELECT A.Employee_Id, " 
				+"    A.Employee_Name, " 
				+"    A.Employee_Initial, " 
				+"    A.Gpf_No, " 
				+"    Employee_Status_Id, " 
				+"    A.Dob, " 
				+"    Date_Effective_From, " 
				+"    Designation, " 
				+"    B.Office_Id " 
				+"  FROM " 
				+"    (SELECT Employee_Id AS Empid, " 
				+"      Designation_Id , " 
				+"      Office_Id, " 
				+"      Employee_Status_Id, " 
				+"      TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " 
				+"    FROM hrm_emp_current_posting  where Employee_Id not in(select Employee_Id from hrm_pay_fixation_7th) " 
				+"    UNION " 
				+"    SELECT DISTINCT EMPLOYEE_ID AS Empid, " 
				+"      OFFICE_ID, " 
				+"      MAX(SERVICE_LIST_SLNO) AS SL, " 
				+"      NULL                   AS FM , " 
				+"      NULL                   AS ST " 
				+"    FROM HRM_EMP_SERVICE_DATA " 
				+"    GROUP BY EMPLOYEE_ID, " 
				+"      OFFICE_ID " 
				+"    )b " 
				+"  LEFT OUTER JOIN " 
				+"    (SELECT Employee_Id, " 
				+"      Employee_Name, " 
				+"      Employee_Initial, " 
				+"      Gpf_No, " 
				+"      TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " 
				+"    FROM Hrm_Mst_Employees " 
				+"    )A " 
				+"  ON A.Employee_Id=B.Empid " 
				+"  LEFT OUTER JOIN " 
				+"    (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " 
				+"    )F " 
				+"  ON F.Desig         =b.Designation_Id " 
				+"  )Bb ON bb.Office_Id=Aa.Offid" ;

				System.out.println(sql);
				ps = con.prepareStatement(sql);
				ps.setInt(1, oid);
				rs = ps.executeQuery();

				while (rs.next()) {

					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
					xml = xml + "<employee>";
					xml = xml + "<empid>" + rs.getInt("EMPLOYEE_ID")
							+ "</empid>";
					xml = xml + "<empname>" + rs.getString("EMPLOYEE_NAME")
							+ "</empname>";
					xml = xml + "<initial>" + rs.getString("EMPLOYEE_INITIAL")
							+ "</initial>";
					xml = xml + "<designation>" + rs.getString("DESIGNATION")
							+ "</designation>";
					xml = xml + "<dob>" + rs.getString("dob") + "</dob>";
					/*
					 * if( rs.getDate("DATE_OF_BIRTH")!=null) { String[]
					 * sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
					 * String od=sd[2]+"/"+sd[1]+"/"+sd[0]; xml=xml+"<dob>"
					 * +od+"</dob>"; } else { xml=xml+"<dob>"
					 * +rs.getDate("DATE_OF_BIRTH")+"</dob>"; }
					 */
					xml = xml + "<gpf>" + rs.getString("GPF_NO") + "</gpf>";
					xml = xml + "</employee>";
					// System.out.println("ok");
					count++;
				}

				// System.out.println("count::"+count);
				if (count == 0)
					xml = "<response><flag>failure</flag>";
				else
					xml = xml + "<flag>success</flag>";

			}

			catch (Exception e) {

				System.out.println("catch........" + e);
				// e.printStackTrace();

				xml = "<response><flag>failure</flag>";
			}

			xml = xml + "</response>";

		} else if (strCommand.equalsIgnoreCase("loadempedit")) {
			// txtEmployeeid
			xml = "<response>";
			int nn = Integer.parseInt(request.getParameter("txtEmployeeid"));

			try {

				// int count=0;

				String sql = "SELECT Employee_Name "
						+ "  ||' ' "
						+ "  ||Employee_Initial AS Employee_Name, "
						+ "  Designation, "
						+ "  B.Office_Id "
						+ "FROM "
						+ "  (SELECT Employee_Id AS Empid, "
						+ "    Designation_Id , "
						+ "    Office_Id, "
						+ "    Employee_Status_Id, "
						+ "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From "
						+ "  FROM hrm_emp_current_posting "
						+ "  WHERE Employee_Id='"
						+ nn
						+ "' "
						+ "  )b "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT Employee_Id, "
						+ "    Employee_Name, "
						+ "    Employee_Initial, "
						+ "    Gpf_No, "
						+ "    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob "
						+ "  FROM Hrm_Mst_Employees "
						+ "  )A "
						+ "ON A.Employee_Id=B.Empid "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations "
						+ "  )F " + "ON F.Desig=b.Designation_Id";

				System.out.println(sql);
				ps = con.prepareStatement(sql);
				// ps.setInt(1,oid);
				rs = ps.executeQuery();

				if (rs.next()) {

					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
					// xml=xml+"<employee>";
					xml = xml + "<Office_Id>" + rs.getInt("Office_Id")
							+ "</Office_Id>";
					xml = xml + "<empn>" + rs.getString("Employee_Name")
							+ "</empn>";
					xml = xml + "<Designation>" + rs.getString("Designation")
							+ "</Designation><flag>Success</flag>";
					// xml=xml+"<designation>"
					// +rs.getString("DESIGNATION")+"</designation>";

					// xml=xml+"</employee>";

					// count++;
				} else {
					xml = xml + "<flag>failure</flag>";
				}

			}

			catch (Exception e) {

				System.out.println("catch........" + e);

				xml = "<response><flag>failure</flag>";
			}

			xml = xml + "</response>";
		}

		out.println(xml);
		System.out.println(xml);
	}

}
