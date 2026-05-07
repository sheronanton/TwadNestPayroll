package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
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

import java.util.Date;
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

public class Pay_Bill_Process_Freeze extends HttpServlet {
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
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("Get")) {
			xml = "<response><command>get</command>";
			System.out.println("under get");
			datas(con);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")) {

			System.out.println("calling to add");
			
			//url = "../../../../Pay_Bill_Process_Details?command=Add&pro_year="
				//+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id;
			int  pro_year = Integer.parseInt(request.getParameter("pro_year")); // 2
			int smonth = Integer.parseInt(request.getParameter("smonth")); // 1
			String pay_bill_Group_id = request.getParameter("pay_bill_Group_id"); // 1
			String proc_des = request.getParameter("proc_des"); // 1
			int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code")); // 1
			int unit_id = Integer.parseInt(request.getParameter("unit_id")); // 1
			int off_id= Integer.parseInt(request.getParameter("off_id")); // 1
            String pay_bill_type=request.getParameter("pay_bill_type");
			xml = "<response><command>Add</command>";

			int val = 0;
			CommonModel cm=new CommonModel();

			try {
				pss = con
						.prepareStatement("SELECT COUNT(ACCOUNTING_UNIT_ID) " +
								"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
								"WHERE ACCOUNTING_UNIT_ID    =? " +
								"AND ACCOUNTING_FOR_OFFICE_ID=? " +
								"AND PAY_BILL_GROUP_ID       =? " +
								"AND PAY_PROCESS_YEAR        =? " +
								"AND PAY_PROCESS_MONTH       =?"
);
				
				pss.setInt(1, unit_id);
				pss.setInt(2, cmbOffice_code);
				pss.setString(3, pay_bill_Group_id);
				pss.setInt(4, pro_year);
				pss.setInt(5, smonth);
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) {

					val = rss.getInt(1);
					System.out.println("value" + val);

				}

				if (val >= 1) {
					xml = xml + "<flag>same</flag>";

				} else {
//Statement st=
					
					String mysql="INSERT " +
					"INTO HRM_PAY_REG_BILL_PROCESS_MST " +
					"  ( " +
					"    ACCOUNTING_UNIT_ID, " +
					"    ACCOUNTING_FOR_OFFICE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_PROCESS_YEAR, " +
					"    PAY_PROCESS_MONTH, " +
					"    PAY_PROCESS_DESC, " +
					"    PAY_PROCESS_STATUS_ID, " +
					"    PAY_PROCESS_STATUS_DATE, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID, " +
					"    UPDATED_BY_OFFICE_ID, " +
					"    BILL_TYPE_ID      "+
					"  ) " +
					"  VALUES " +
					"  ( " +
					"    "+unit_id+", " +
					"    "+cmbOffice_code+", " +
					"    '"+pay_bill_Group_id+"', " +
					"    "+pro_year+", " +
					"    "+smonth+", " +
					"    '"+proc_des+"', " +
					"    '1', " +	
					"    sysdate, " +
					"    '"+updatedby+"', " +	
					"    clock_timestamp(), " +
					"    'CR', " +
					"    "+off_id+", " +
					"    '"+pay_bill_type+"'"+
					"  )";
					//Statement st = null;
					System.out.println(mysql);					
					//st = con.createStatement();
					//st.executeUpdate(mysql);
					
					
					ps=con.prepareStatement(mysql);
					ps.execute();
					xml = xml + "<flag>success</flag>";
					
				}
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("add xml" + xml);

		}

		else if (command.equalsIgnoreCase("Update")) {

			int  pro_year = Integer.parseInt(request.getParameter("pro_year")); // 2
			int  pro_id = Integer.parseInt(request.getParameter("pro_id")); // 2
			int smonth = Integer.parseInt(request.getParameter("smonth")); // 1
			String pay_bill_Group_id = request.getParameter("pay_bill_Group_id"); // 1
			String proc_des = request.getParameter("proc_des"); // 1
			int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code")); // 1
			int unit_id = Integer.parseInt(request.getParameter("unit_id")); // 1
			int off_id= Integer.parseInt(request.getParameter("off_id")); // 1
			String pay_bill_type=request.getParameter("pay_bill_type");
			int pro_status=Integer.parseInt(request.getParameter("pro_status"));
			
			xml = "<response><command>Update</command>";
			try {

				ps = con.prepareStatement("UPDATE HRM_PAY_REG_BILL_PROCESS_MST " +
						"SET PAY_PROCESS_DESC         =?, PAY_PROCESS_STATUS_ID =? ," +
						"  UPDATED_BY_USER_ID         =?, " +
						"  UPDATED_DATE               =clock_timestamp(), " +
						"  PROCESS_FLOW_ID            ='MD', " +
						"  PAY_PROCESS_STATUS_DATE    =sysdate, " +
						"  UPDATED_BY_OFFICE_ID       =? ," +
						"  BILL_TYPE_ID       =? " +
						
						"WHERE ACCOUNTING_UNIT_ID     = ? " +
						"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND PAY_PROCESS_YEAR         = ? " +
						"AND PAY_PROCESS_MONTH        = ? " +
						"AND PAY_PROCESS_ID           = ?"
);
				ps.setString(1, proc_des);
				ps.setInt(2,pro_status);
				ps.setString(3, updatedby);
				ps.setInt(4, off_id);
				ps.setString(5, pay_bill_type);
				ps.setInt(6, unit_id);
				ps.setInt(7, cmbOffice_code);
				ps.setString(8, pay_bill_Group_id);
				ps.setInt(9, pro_year);
				ps.setInt(10, smonth);
				ps.setInt(11, pro_id);

				ps.executeUpdate();
				xml = xml + "<flag>success</flag>";
				//datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {

				int  pro_year = Integer.parseInt(request.getParameter("pro_year")); // 2
				int  pro_id = Integer.parseInt(request.getParameter("pro_id")); // 2
				int smonth = Integer.parseInt(request.getParameter("smonth")); // 1
				String pay_bill_Group_id = request.getParameter("pay_bill_Group_id"); // 1
				String proc_des = request.getParameter("proc_des"); // 1
				int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code")); // 1
				int unit_id = Integer.parseInt(request.getParameter("unit_id")); // 1
				int off_id= Integer.parseInt(request.getParameter("off_id")); // 1

				ps = con.prepareStatement("DELETE " +
						"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"WHERE ACCOUNTING_UNIT_ID     = ? " +
						"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND PAY_PROCESS_YEAR         = ? " +
						"AND PAY_PROCESS_MONTH        = ? " +
						"AND PAY_PROCESS_ID           = ?"
);
//				ps.setString(1, proc_des);
//				ps.setString(2, updatedby);
//				ps.setInt(3, off_id);
				ps.setInt(1, unit_id);
				ps.setInt(2, cmbOffice_code);
				ps.setString(3, pay_bill_Group_id);
				ps.setInt(4, pro_year);
				ps.setInt(5, smonth);
				ps.setInt(6, pro_id);

				ps.executeUpdate();
				xml = xml + "<flag>success</flag>";
				//datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {

				int  pro_year = Integer.parseInt(request.getParameter("pro_year")); // 2
				int  pro_id = Integer.parseInt(request.getParameter("pro_id")); // 2
				int smonth = Integer.parseInt(request.getParameter("smonth")); // 1
				String pay_bill_Group_id = request.getParameter("pay_bill_Group_id"); // 1
				String proc_des = request.getParameter("proc_des"); // 1
				int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code")); // 1
				int unit_id = Integer.parseInt(request.getParameter("unit_id")); // 1
				int off_id= Integer.parseInt(request.getParameter("off_id")); // 1
                int pro_status=Integer.parseInt(request.getParameter("pro_status"));
				ps = con.prepareStatement("UPDATE HRM_PAY_REG_BILL_PROCESS_MST " +
						"SET UPDATED_BY_USER_ID       =?, " +
						"  UPDATED_DATE               =clock_timestamp(), " +
						"  PROCESS_FLOW_ID            ='FR', " +
						"  UPDATED_BY_OFFICE_ID       =? , " +
						"  PAY_PROCESS_STATUS_DATE    =sysdate , PAY_PROCESS_STATUS_ID=? " +
						"WHERE ACCOUNTING_UNIT_ID     = ? " +
						"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND PAY_PROCESS_YEAR         = ? " +
						"AND PAY_PROCESS_MONTH        = ? " +
						"AND PAY_PROCESS_ID           = ?" );
				//ps.setString(1, proc_des);
				ps.setString(1, updatedby);
				ps.setInt(2, off_id);
				ps.setInt(3,pro_status);
				ps.setInt(4, unit_id);
				ps.setInt(5, cmbOffice_code);
				ps.setString(6, pay_bill_Group_id);
				ps.setInt(7, pro_year);
				ps.setInt(8, smonth);
				ps.setInt(9, pro_id);
				

				ps.executeUpdate();
				System.out.println("validated");
				xml = xml + "<flag>success</flag>";
				//datas(con);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		else if (command.equalsIgnoreCase("SubType")) {

			xml = "<response><command>SubType</command>";
			try {
//url="../../../../Pay_Bill_Process_Details?command=SubType&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year;
				
				int unit_id = Integer.parseInt(request.getParameter("unit_id"));
				int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code"));
				int pro_year = Integer.parseInt(request.getParameter("pro_year"));
				String pay_bill_Group_id = request.getParameter("pay_bill_Group_id");

				ps = con.prepareStatement("SELECT PAY_PROCESS_MONTH " +
						"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"WHERE accounting_unit_id    =? " +
						"AND pay_process_year        =? " +
						"AND accounting_for_office_id=? " +
						"AND PAY_BILL_GROUP_ID       =?");
				ps.setInt(1, unit_id);
				ps.setInt(2, pro_year);
				ps.setInt(3, cmbOffice_code);
				ps.setString(4, pay_bill_Group_id);

				rss = ps.executeQuery();
				
				String value = "";
				while (rss.next()) {

					xml = xml + "<month>"+rss.getInt(1)+"</month>";
					

				}
				xml = xml + "<flag>success</flag>";
				rss.close();
				ps.close();
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		else if (command.equalsIgnoreCase("load_year")) {

			xml = "<response><command>load_year</command>";
			try {
//url="../../../../Pay_Bill_Process_Details?command=load_year&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pay_bill_Group_id="+pay_bill_Group_id;
							
				int unit_id = Integer.parseInt(request.getParameter("unit_id"));
				int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code"));
				String pay_bill_Group_id = request.getParameter("pay_bill_Group_id");
				ps = con.prepareStatement("SELECT DISTINCT PAY_PROCESS_YEAR " +
						"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"WHERE ACCOUNTING_UNIT_ID    =? " +
						"AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"AND PAY_BILL_GROUP_ID       =? " +
						"AND PROCESS_FLOW_ID        <>'FR' " +
						"ORDER BY PAY_PROCESS_YEAR");
				ps.setInt(1, unit_id);
				ps.setInt(2, cmbOffice_code);
				ps.setString(3, pay_bill_Group_id);

				rss = ps.executeQuery();
				
				String value = "";
				while (rss.next()) {

					xml = xml + "<PAY_PROCESS_YEAR>"+rss.getInt(1)+"</PAY_PROCESS_YEAR>";
					

				}
				xml = xml + "<flag>success</flag>";
				rss.close();
				ps.close();
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		else if (command.equalsIgnoreCase("Load_Name")) {

			xml = "<response><command>Load_Name</command>";
			try {
//url="../../../../Pay_Bill_Process_Details?command=SubType&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year;
				
				int unit_id = Integer.parseInt(request.getParameter("unit_id"));
				int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code"));
				int pro_year = Integer.parseInt(request.getParameter("pro_year"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				String pay_bill_Group_id = request.getParameter("pay_bill_Group_id");
				ps = con.prepareStatement("SELECT * " +
						"FROM " +
						"  (SELECT PAY_PROCESS_ID, " +
						"    PAY_PROCESS_DESC, " +
						"    PAY_PROCESS_STATUS_ID, " +
						"    TO_CHAR(PAY_PROCESS_STATUS_DATE,'dd/mm/yyyy') AS PAY_PROCESS_STATUS_DATE, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    UPDATED_BY_OFFICE_ID, " +
						"    BILL_TYPE_ID " +
						"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"  WHERE ACCOUNTING_UNIT_ID    =? " +
						"  AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"  AND PAY_BILL_GROUP_ID       =? " +
						"  AND PAY_PROCESS_YEAR        =? " +
						"  AND PAY_PROCESS_MONTH       =? " +
						"  AND process_flow_id        <>'FR' " +
						"  )aa " +
						"LEFT OUTER JOIN " +
						"  (SELECT PAY_BILL_PROCESS_STATUS_ID, " +
						"    PAY_BILL_PROCESS_STATUS_DESC " +
						"  FROM HRM_PAY_BILLPROCESS_STATUS_MST " +
						"  )bb " +
						"ON aa.PAY_PROCESS_STATUS_ID=bb.PAY_BILL_PROCESS_STATUS_ID" );
				ps.setInt(1, unit_id);
				ps.setInt(2, cmbOffice_code);
				ps.setString(3, pay_bill_Group_id);
				ps.setInt(4, pro_year);
				ps.setInt(5, smonth);

				rss = ps.executeQuery();
				
				String value = "";
				while (rss.next()) {

					xml = xml + "<PAY_PROCESS_DESC>"+rss.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
					xml = xml + "<PAY_PROCESS_STATUS_ID>"+rss.getInt("PAY_PROCESS_STATUS_ID")+"</PAY_PROCESS_STATUS_ID>";
					xml = xml + "<PAY_PROCESS_ID>"+rss.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
					xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+rss.getString("PAY_BILL_PROCESS_STATUS_DESC")+"</PAY_BILL_PROCESS_STATUS_DESC>";
					xml = xml + "<PAY_PROCESS_STATUS_DATE>"+rss.getString("PAY_PROCESS_STATUS_DATE")+"</PAY_PROCESS_STATUS_DATE>";
					xml = xml + "<BILL_TYPE_ID>"+rss.getString("BILL_TYPE_ID")+"</BILL_TYPE_ID>";
					
					

				}
				xml = xml + "<flag>success</flag>";
				rss.close();
				ps.close();
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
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

			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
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
			ps = con.prepareStatement("SELECT a2.PAY_ELEMENT_TYPE_ID, "
					+ "  a2.ELEMENT_SUB_TYPE, " + "  a1.pay_element_id, "
					+ "  a2.PAY_ELEMENT_NAME, " + "  a1.function_name, "
					+ "  a1.business_rule1, " + "  a1.business_rule2, "
					+ "  a1.business_rule3, " + "  a1.process_flow_id "
					+ "FROM " + "  (SELECT fm.pay_element_id, "
					+ "    fm.function_name, " + "    fm.business_rule1, "
					+ "    fm.business_rule2, " + "    fm.business_rule3, "
					+ "    fm.process_flow_id "
					+ "  FROM hrm_pay_element_func_mst fm "
					+ "  ORDER BY fm.function_name " + "  )a1 "
					+ "LEFT OUTER JOIN " + "  (SELECT pay_element_id, "
					+ "    PAY_ELEMENT_NAME, " + "    PAY_ELEMENT_TYPE_ID, "
					+ "    ELEMENT_SUB_TYPE " + "  FROM HRM_PAY_ELEMENTS_MST "
					+ "  )a2 " + "ON a1.pay_element_id=a2.pay_element_id");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {
				xml = xml + "<PAY_ELEMENT_TYPE_ID>"
						+ rs.getString("PAY_ELEMENT_TYPE_ID")
						+ "</PAY_ELEMENT_TYPE_ID>";
				xml = xml + "<ELEMENT_SUB_TYPE>"
						+ rs.getString("ELEMENT_SUB_TYPE")
						+ "</ELEMENT_SUB_TYPE>";

				xml = xml + "<pay_element_id>" + rs.getString("pay_element_id")
						+ "</pay_element_id>";
				xml = xml + "<pay_element_name>"
						+ rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<function_name>" + rs.getString("function_name")
						+ "</function_name>";
				xml = xml + "<business_rule1>" + rs.getString("business_rule1")
						+ "</business_rule1>";
				xml = xml + "<business_rule2>" + rs.getString("business_rule2")
						+ "</business_rule2>";
				xml = xml + "<business_rule3>" + rs.getString("business_rule3")
						+ "</business_rule3>";
				if (rs.getString("process_flow_id").equalsIgnoreCase("FR")) {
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