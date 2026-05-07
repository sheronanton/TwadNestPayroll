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

import java.util.Calendar;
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

public class Pay_Bill_Process_Status_Updation_closed_off extends HttpServlet {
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

	

		if (command.equalsIgnoreCase("Update"))
		{
			xml = "<response><command>Update</command>";
			try
			{
					int i=0;
					
					int  pro_year = Integer.parseInt(request.getParameter("pro_year")); // 2
					
					int smonth = Integer.parseInt(request.getParameter("smonth")); // 1
					String pay_bill_Group_id = request.getParameter("pay_bill_Group_id"); // 1
					//String proc_des = request.getParameter("proc_des"); // 1
					int cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code")); // 1
					int unit_id = Integer.parseInt(request.getParameter("unit_id")); // 1
					int off_id= Integer.parseInt(request.getParameter("off_id")); // 1
					String pay_bill_type=request.getParameter("pay_bill_type");
					int supp_type= Integer.parseInt(request.getParameter("supp_type"));
					
					
						System.out.println("Come here");
						ps=con.prepareStatement("UPDATE HRM_PAY_REG_BILL_PROCESS_MST " +
								"SET PAY_PROCESS_STATUS_ID    = ?, " +
								"  UPDATED_BY_USER_ID         = ?, " +
								"  UPDATED_DATE               = now(), " +
								"  PROCESS_FLOW_ID            = ?, " +
								"  UPDATED_BY_OFFICE_ID       = ? " +
								"WHERE ACCOUNTING_UNIT_ID     = ? " +
								"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
								"AND PAY_BILL_GROUP_ID        = ? " +
								"AND PAY_PROCESS_YEAR         = ? " +
								"AND PAY_PROCESS_MONTH        = ? " +
								"AND PAY_PROCESS_ID           = ?");
						ps.setInt(1,supp_type );
						ps.setString(2, updatedby);
						ps.setString(3, "MD");
						ps.setInt(4, off_id);
						ps.setInt(5, unit_id);
						ps.setInt(6, cmbOffice_code);
						ps.setString(7, pay_bill_Group_id);
						ps.setInt(8, pro_year);
						ps.setInt(9, smonth);
						ps.setString(10, pay_bill_type);
						i=ps.executeUpdate();
						if(i>0)
							xml = xml + "<flag>success</flag>";
						else
							xml = xml + "<flag>failure</flag>";
				
			} catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			
			xml = xml + "</response>";
		}

		System.out.println(command);
		
	
if(command.equalsIgnoreCase("getstatusid"))
{
	xml="<response>";
			System.out.println("getstatusid");		
			xml=xml+"<command>getstatusid</command>";
			try{
				int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));			
				String pay_group_id=request.getParameter("pay_group_id");
				int syear=Integer.parseInt(request.getParameter("syear"));
				int salarymonth=Integer.parseInt(request.getParameter("smonth"));				
				String pay_process_id=request.getParameter("pay_process_id");
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(salarymonth);
				System.out.println(pay_process_id);
				rss=null;
				ps=con.prepareStatement("SELECT PAY_PROCESS_STATUS_ID " +
						"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"  WHERE PAY_PROCESS_ID =? " +
						"  AND PAY_PROCESS_YEAR =? " +
						"  AND PAY_PROCESS_MONTH=? " );
				
				 
				ps.setString(1,pay_process_id);
				ps.setInt(2,syear);
				ps.setInt(3,salarymonth);	
				rss=ps.executeQuery();
				if(rss.next()){
					System.out.println("value is there");
					xml=xml+"<PAY_PROCESS_ID>"+rss.getInt("PAY_PROCESS_STATUS_ID")+"</PAY_PROCESS_ID>";			
					
					
					xml=xml+"<flag>success</flag>";
				}
				else
					xml=xml+"<flag>failure</flag>";
				
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			xml = xml + "</response>";
				 
		}		
if(command.equalsIgnoreCase("process_id")){
	xml="<response>";
			System.out.println("Process id");		
			xml=xml+"<command>processid</command>";
			try{
				int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));			
				int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth1=Integer.parseInt(request.getParameter("smonth"));
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(smonth1);
				rss=null;
				ps=con.prepareStatement("SELECT  PAY_PROCESS_ID,PAY_PROCESS_DESC,PROCESS_FLOW_ID FROM HRM_PAY_REG_BILL_PROCESS_MST where ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and PAY_BILL_GROUP_ID=?" +
						" and PAY_PROCESS_YEAR=? and PAY_PROCESS_MONTH=? ");
				ps.setInt(1,cmbOffice_code);
				ps.setInt(2,cmbAcc_UnitCode);
				ps.setInt(3,pay_group_id);
				ps.setInt(4,syear);
				ps.setInt(5,smonth1);				
				rss=ps.executeQuery();
				while(rss.next()){
					System.out.println("value is there");
					xml=xml+"<PAY_PROCESS_ID>"+rss.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";			
					xml=xml+"<PAY_PROCESS_DESC>"+rss.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
					
					xml=xml+"<flag>success</flag>";
				}
				
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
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

	/*public void datas(Connection con) {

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

	}*/

}