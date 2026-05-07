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
import java.text.ParseException;
import java.text.SimpleDateFormat;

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

public class vehicle_allotment extends HttpServlet {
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
//url = "../../../../vehicle_allotment?command=Add&txtEmployeeid=" + txtEmployeeid+ "&desc=" + desc+ "&doj=" + doj+ "&mark=" + mark+ "&off_id=" + off_id;
			// System.out.println("calling to add");
			int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2
			int vehi_no = Integer.parseInt(request.getParameter("desc")); // 1
			int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
			//int percent = Integer.parseInt(request.getParameter("percent")); // 1
			//String doj = request.getParameter("doj"); // 1
			String remark = request.getParameter("mark"); // 1
			String dojj = "";
			dojj = request.getParameter("doj");
			java.sql.Date f1 = null;
			String dateString1 = dojj;
			java.util.Date d1 = null;
			

			if(dojj=="")
			{
				
				f1=null;
				
			}
			else
			{
				System.out.println("before converting date");
				
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				
				try {
					d1 = dateFormat1.parse(dojj.trim());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
			}
			

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
			

					ps = con
							.prepareStatement("insert into hrm_pay_emp_vehicle_link_trn(OFFICE_ID,EMPLOYEE_ID,FROM_DATE,VEHICLE_ID,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID) values('"+off_id+"','"+txtEmployeeid+"',?,'"+vehi_no+"','"+remark+"','"+updatedby+"',clock_timestamp(),'CR')");
					ps.setDate(1,f1);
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
			 int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2
				int vehi_no = Integer.parseInt(request.getParameter("desc")); // 1
				int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
				int code = Integer.parseInt(request.getParameter("code")); // 1
				//String doj = request.getParameter("doj"); // 1
				String remark = request.getParameter("mark"); // 1
				String dojj = "";
				dojj = request.getParameter("doj");
				java.sql.Date f1 = null;
				String dateString1 = dojj;
				java.util.Date d1 = null;
				

				if(dojj=="")
				{
					
					f1=null;
					
				}
				else
				{
					System.out.println("before converting date");
					
					SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
					
					try {
						d1 = dateFormat1.parse(dojj.trim());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					dateFormat1.applyPattern("yyyy-MM-dd");
					dateString1 = dateFormat1.format(d1);
					f1 = java.sql.Date.valueOf(dateString1);
					System.out.println(f1);
				}
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update hrm_pay_emp_vehicle_link_trn set FROM_DATE=?,VEHICLE_ID='"+vehi_no+"',REMARKS='"+remark+"',process_flow_id='MD',updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where EMPLOYEE_ID='"+txtEmployeeid+"' and TRANS_SLNO='"+code+"'");
			
				ps.setDate(1,f1);
				
				
				
				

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
				 int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2

				ps = con
						.prepareStatement("delete from hrm_pay_emp_vehicle_link_trn where TRANS_SLNO='"+code+"' and EMPLOYEE_ID='"+txtEmployeeid+"'");
				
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

				 int code = Integer.parseInt(request.getParameter("code"));
				 int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2

				ps = con
						.prepareStatement("update hrm_pay_emp_vehicle_link_trn set process_flow_id='FR',updated_by_user_id='"+updatedby+"',updated_date=clock_timestamp() where TRANS_SLNO='"+code+"' and EMPLOYEE_ID='"+txtEmployeeid+"'");
				//ps.setInt(1, code);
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
		else if (command.equalsIgnoreCase("checkvehi")) {

			xml = "<response>";
			try {

				 int vehiid = Integer.parseInt(request.getParameter("vehiid"));
				 int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2

				 pss = con
					.prepareStatement("select count(vehicle_id) from hrm_pay_emp_vehicle_link_trn where employee_id='"+txtEmployeeid+"' and vehicle_id='"+vehiid+"'");
			rss = pss.executeQuery();
			//String value = "";
			int vall=0;
			while (rss.next()) {

				vall = rss.getInt(1);
				System.out.println("value" + vall);

			}

			if (vall == 1) {
				xml = xml + "<flag>avail</flag>";

			}
			else
			{
				xml = xml + "<flag>no</flag>";
			}

			} catch (SQLException e) {
				xml = xml + "<flag>no</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		System.out.println(xml);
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
					.prepareStatement("SELECT kk.employee_id, " +
							"  b.Employee_Name " +
							"  ||' .' " +
							"  ||b.Employee_Initial AS emp_name, " +
							"  f.Designation, " +
							"  kk.trans_slno, " +
							"  kk.vehicle_id, " +
							"  kk.from_date, " +
							"  kk.remarks, " +
							"  kk.process_flow_id " +
							"FROM " +
							"  (SELECT employee_id, " +
							"    trans_slno, " +
							"    vehicle_id, " +
							"    TO_CHAR(from_date,'dd/mm/yyyy') AS from_date, " +
							"    remarks, " +
							"    process_flow_id " +
							"  FROM hrm_pay_emp_vehicle_link_trn " +
							"  ORDER BY trans_slno " +
							"  )kk " +
							"LEFT OUTER JOIN " +
							"  (SELECT Employee_Id,Employee_Name,Employee_Initial FROM Hrm_Mst_Employees " +
							"  )b " +
							"ON b.Employee_Id=kk.employee_id " +
							"LEFT OUTER JOIN " +
							"  (SELECT hr.employee_id,hr.designation_id FROM hrm_emp_current_posting hr " +
							"  )mm " +
							"ON kk.employee_id=mm.employee_id " +
							"LEFT OUTER JOIN " +
							"  (SELECT Designation_Id ,Designation FROM Hrm_Mst_Designations " +
							"  )F " +
							"ON F.Designation_Id =mm.Designation_Id" );
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<employee_id>" + rs.getInt("employee_id")
						+ "</employee_id>";
				xml = xml + "<emp_name>" + rs.getString("emp_name")
				+ "</emp_name>";
				xml = xml + "<Designation>" + rs.getString("Designation")
				+ "</Designation>";			
				xml = xml + "<trans_slno>" + rs.getInt("trans_slno")
						+ "</trans_slno>";
				xml = xml + "<vehicle_id>" + rs.getInt("vehicle_id")
						+ "</vehicle_id>";
				xml = xml + "<from_date>"+ rs.getString("from_date")+ "</from_date>";
				xml = xml + "<remarks>" + rs.getString("remarks")
				+ "</remarks>";	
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