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
public class EmpSelectionPopupforOffice extends HttpServlet {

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

			//ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}int oid = 0;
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
				

				ps = con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
				ps.setInt(1, empid);
				rs = ps.executeQuery();
				if (rs.next()) {
					oid = rs.getInt("OFFICE_ID");
				}
				rs.close();
				ps.close();

				String sql = "SELECT Offid, "
						+ "  Employee_Id, "
						+ "  Employee_Name, "
						+ "  Employee_Initial , "
						+ "  Gpf_No, "
						+ "  Designation, "
						+ "  EMPLOYEE_STATUS_ID, "
						+ "  Dob "
						+ "FROM "
						+"  (SELECT Office_Id AS Offid, " 
						+"    Office_Name " 
						+"  FROM Com_Mst_Offices " 
						+"  WHERE Office_Id IN " 
						+"    (SELECT Office_Id FROM com_office_control WHERE controlling_office_id=? " 
						+"    ) " 
						+"  )Aa " 
						+ "LEFT OUTER JOIN "
						+ "  (SELECT A.Employee_Id, "
						+ "    A.Employee_Name, "
						+ "    A.Employee_Initial, "
						+ "    A.Gpf_No, "
						+ "    Employee_Status_Id, "
						+ "    A.Dob, "
						+ "    Date_Effective_From, "
						+ "    Designation, "
						+ "    B.Office_Id "
						+ "  FROM "
						+ "    (SELECT Employee_Id AS Empid, "
						+ "      Designation_Id , "
						+ "      Office_Id, "
						+ "      Employee_Status_Id, "
						+ "      TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From "
						+ "    FROM hrm_emp_current_posting "
						+ "    )b "
						+ "  LEFT OUTER JOIN "
						+ "    (SELECT Employee_Id, "
						+ "      Employee_Name, "
						+ "      Employee_Initial, "
						+ "      Gpf_No, "
						+ "      TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob "
						+ "    FROM Hrm_Mst_Employees "
						+ "    )A "
						+ "  ON A.Employee_Id=B.Empid "
						+ "  LEFT OUTER JOIN "
						+ "    (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations "
						+ "    )F " + "  ON F.Desig         =b.Designation_Id "
						+ "  )Bb ON bb.Office_Id=Aa.Offid";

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

				UserProfile empProfile = (UserProfile) session
						.getAttribute("UserProfile");

				System.out.println("user id::" + empProfile.getEmployeeId());
				int empid = empProfile.getEmployeeId();
				

				ps = con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
				ps.setInt(1, empid);
				rs = ps.executeQuery();
				if (rs.next()) {
					oid = rs.getInt("OFFICE_ID");
				}
				rs.close();
				ps.close();
System.out.println("inside loadem===>");
				// int count=0;

				String sql ="SELECT Employee_Name " 
				+"  ||' ' " 
				+"  ||Employee_Initial AS Employee_Name, " 
				+"  Designation, " 
				+"  b.Designation_Id  ,curr_off_id ,Desig " 
				+"FROM " 
				+"  (SELECT Employee_Id AS Empid, " 
				+"    Designation_Id , " 
				+"    Employee_Status_Id,hrm_pay_get_control_id(office_id) as curr_off_id, " 
				+"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " 
				+"  FROM hrm_emp_current_posting " 
				+"  WHERE Employee_Id='"
										+ nn
										+ "' " 
				+"  )b " 
				+"LEFT OUTER JOIN " 
				+"  (SELECT Employee_Id, " 
				+"    Employee_Name, " 
				+"    Employee_Initial, " 
				+"    Gpf_No, " 
				+"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " 
				+"  FROM Hrm_Mst_Employees " 
				+"  )A " 
				+"ON A.Employee_Id=B.Empid " 
				+"LEFT OUTER JOIN " 
				+"  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " 
				+"  )F " 
				+"ON F.Desig=b.Designation_Id " ;
				

				System.out.println(sql);
				ps = con.prepareStatement(sql);
				// ps.setInt(1,oid);
				rs = ps.executeQuery();
				int off=0;
				if (rs.next()) {

					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
					// xml=xml+"<employee>";
					 off=rs.getInt("curr_off_id");
					int temp=rs.getInt("Designation_Id");
					System.out.println("temp is====>"+temp);
					//if( temp==4 ||  temp ==6 || temp==7 || temp==8)										
					xml = xml + "<Office_Id>" + rs.getInt("curr_off_id")+ "</Office_Id>";
				//	else
					//	xml = xml + "<Office_Id>" + rs.getInt("Office_Id")+ "</Office_Id>";
					
					xml = xml + "<empn>" + rs.getString("Employee_Name")
							+ "</empn>";
					xml = xml + "<Desig>" + rs.getInt("Desig")
					+ "</Desig>";
					xml = xml + "<Designation>" + rs.getString("Designation")
							+ "</Designation><flag>Success</flag>";
					// xml=xml+"<designation>"
					// +rs.getString("DESIGNATION")+"</designation>";

					// xml=xml+"</employee>";

					// count++;
					
					
					
					
					
					
					
					
				} else {
					xml = xml + "<flag>failure</flag>";
				}
				
//				Getting PAY_BAND_CODE
				sql= "SELECT PAY_BAND_CODE,gradepay  FROM HRM_PAY_EMP_BASICPAY_VIEW  where employee_id="+nn;
				ps = con.prepareStatement(sql);

				rs = ps.executeQuery();
				if (rs.next()) {
					String payband=rs.getString("PAY_BAND_CODE");
					int gradepay = rs.getInt("gradepay");
					xml = xml + "<payband>"+ payband+"</payband>";
					xml = xml + "<gradepay>"+ gradepay+"</gradepay>";

				}
				else {
					xml = xml + "<flag>failure</flag>";
				}
//				Getting BANK NAME 
				String sql2 = "SELECT AC.BANK_ID ,BNK.bank_name ,  AC.bank_branch_id ,BRC.bank_branch_name ,  emp_bank_account_no FROM hrm_pay_emp_bank_ac_mst AC LEFT JOIN \n"
						+ "hrm_pay_global_bank_mst BNK ON BNK.bank_id = AC.bank_id\n"
						+ "LEFT JOIN hrm_pay_global_bank_branch_mst BRC ON BRC.bank_id= AC.bank_id AND BRC.bank_branch_id= AC.bank_branch_id\n"
						+ "WHERE employee_id="+nn;
				ps = con.prepareStatement(sql2);
				rs = ps.executeQuery();
				if (rs.next()) {
					int bankId=rs.getInt("BANK_ID");
					int bankBranchId = rs.getInt("bank_branch_id");
					String bankName =rs.getString("bank_name");
					String bankBranchName =rs.getString("bank_branch_name");

					xml = xml + "<bankId>"+ bankId+"</bankId>";
					xml = xml + "<bankBranchId>"+ bankBranchId+"</bankBranchId>";

					xml = xml + "<bankName>"+ bankName+"</bankName>";
					xml = xml + "<bankBranchName>"+ bankBranchName+"</bankBranchName>";

				}
				else {
					xml = xml + "<flag>failure</flag>";
				}
				///
				
				
				
				 sql=" SELECT PAYBILL_COVERED_OFFICE_ID " +
						" FROM HRM_PAY_BILL_GROUP_OFFICES_MST " +
						" WHERE PAY_BILL_OFFICE_ID = ? "; 
				System.out.println("sql"+sql+"oid"+oid);
				   ps = con.prepareStatement(sql);
					 ps.setInt(1,oid);
					rs = ps.executeQuery();
System.out.println("sql---->"+sql);
int I=0;
					while (rs.next()) 
					{
						//int off_id=rs.getInt("PAYBILL_COVERED_OFFICE_ID");
						System.out.println("INSIDE"+off+"-"+rs.getInt("PAYBILL_COVERED_OFFICE_ID"));
						if(rs.getInt("PAYBILL_COVERED_OFFICE_ID")==off)
					        I=1;
							
					

			}
				if(I==1)
				{
					xml = xml+"<flag1>true</flag1>";
			}
			else
			{
				xml = xml+"<flag1>false</flag1>";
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
