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
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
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
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Ack_LPC_Rec extends HttpServlet {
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
		CommonModel cm=new CommonModel();
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		int empid = 0;
		HttpSession session = request.getSession(false);
		//System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("geting")) {
			xml = "<response><command>get22</command>";
			System.out.println("under get");
			empid = Integer.parseInt(request.getParameter("empid"));
			String typ=request.getParameter("off_id");
			datas(con, empid,typ);
			xml = xml + "</response>";
		}
		
	     else  if(command.equalsIgnoreCase("checkemployee"))
	        {

	    	 xml="<response55><command55>checkemployee</command55>";	
	    	 try{
	        		int OFFICE_ID=0;
	        		int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); // 2 
	        		int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
	        	 String	sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID='"+txtEmployeeid+"'" ;
	                System.out.println(sql);
	        		Statement st = con.createStatement();
	        		ResultSet rs= st.executeQuery(sql);
	        		while(rs.next())
	        		{
	        			OFFICE_ID=rs.getInt("OFFICE_ID");
	        		}
	        		
	       		
	        		if(OFFICE_ID==off_id)
	        		{
	        			 xml=xml+"<flag55>success</flag55>"; 
	        			
	        			
	        		}
	        		else
	        		{
	        			xml=xml+"<flag55>failure</flag55>"; 
	        		}
	        		
	        	}
	        	
	        	catch (Exception e) {
	        		xml=xml+"<flag55>failure</flag55>"; 
	        		e.printStackTrace();
				}
	        	xml=xml+"</response55>";
	        	System.out.println("xml is "+xml);
	        	
	        }
	       else if (command.equalsIgnoreCase("Add")) 
		{
		
			
			//url = "../../../../Ack_LPC_Rec?command=Add&txtEmployeeid=" + txtEmployeeid+ "&doj=" + doj+ "&lpc_slno=" + lpc_slno+ "&ac_unit=" + ac_unit+ "&off_id=" + off_id;
			
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			
			
			String dojj = request.getParameter("doj");
	 
			
			java.sql.Date f1 = cm.date_convertion(dojj);
			
			int lpc_slno =Integer.parseInt(request.getParameter("lpc_slno")); // 1
			int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
			int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));
			 //int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
			// int val = Integer.parseInt(request.getParameter("val"));
			// String typ=request.getParameter("typee");
	
			xml = "<response><command>Add</command>";

		//	int val = 0;

			try {

				ps = con
						.prepareStatement("INSERT " +
								"INTO HRM_PAY_EMP_LPC_RECEIVED_MST " +
								"  ( " +
								"    employee_id, " +
								"    lpc_issue_sl_no, " +
								"    process_flow_id, " +
								"    received_date, " +
								"    receiving_accounting_unit_id, " +
								"    receiving_office_id, " +
								"    updated_by_user_id, " +
								"    updated_date " +
								"  ) " +
								"  VALUES " +
								"  ( " +
								"    ?, " +
								"    ?, " +
								"    'CR', " +
								"    ?, " +
								"    ?, " +
								"    ?, " +
								"    ?, " +
								"    clock_timestamp() " +
								"  )");
				ps.setInt(1, txtEmployeeid);
				ps.setInt(2, lpc_slno);
				ps.setDate(3, f1);
				ps.setInt(4, ac_unit);
				ps.setInt(5, off_id);
				ps.setString(6, updatedby);
				//ps.setString(6, pay_ele);
				//ps.setDate(parameterIndex, x);
			
				ps.executeUpdate();
				// System.out.println("inserted");
				ps.close();
				con.commit();
				xml = xml + "<flag>success</flag>";
				//datas(con, txtEmployeeid,typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("add xml" + xml);

		}

		else if (command.equalsIgnoreCase("Update")) {
			
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			
			
String dojj = request.getParameter("doj");
	 
			
			java.sql.Date f1 = cm.date_convertion(dojj);
			int lpc_slno =Integer.parseInt(request.getParameter("lpc_slno")); // 1
			int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
			int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));
			xml = "<response><command>Update</command>";
			try {

				ps = con
						.prepareStatement("update HRM_PAY_EMP_LPC_RECEIVED_MST set RECEIVED_DATE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=? and LPC_ISSUE_SL_NO=? and RECEIVING_OFFICE_ID=?");

				ps.setDate(1, f1);
				ps.setString(2, updatedby);
				ps.setInt(3, txtEmployeeid);
				ps.setInt(4, lpc_slno);
				ps.setInt(5, off_id);
				//ps.setString(6, pay_ele);
				try
				{
					ps.executeUpdate();
					ps.close();
					con.commit();
					//String typ=request.getParameter("typee");
					//datas(con, txtEmployeeid,typ);
					xml =xml + "<flag>success</flag>";
					
				}catch(SQLException e)
				{
					e.getErrorCode();
				}
				
				

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		else if (command.equalsIgnoreCase("payband")) {
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			int offid = Integer.parseInt(request
					.getParameter("offid")); // 2
			
			xml = "<response1><command1>payband</command1>";
			try {

				ps = con.prepareStatement("SELECT aaa.slno, " +
						"  bbb.decoded_date, " +
						"  bbb.PROCESS_FLOW_ID, " +
						"  aaa.ISSUING_OFFICE_ID, " +
						"  aaa.OFFICE_NAME " +
						"FROM " +
						"  (SELECT MAX(LPC_ISSUE_SL_NO) AS slno, " +
						"    ISSUING_OFFICE_ID, " +
						"    bb.OFFICE_NAME " +
						"  FROM HRM_PAY_EMP_LPC_ISSUED_MST, " +
						"    COM_MST_OFFICES bb " +
						"  WHERE EMPLOYEE_ID        ='"+txtEmployeeid+"' " +
						"  AND bb.office_id         =ISSUING_OFFICE_ID " +
						"  AND LPC_SENT_TO_OFFICE_ID='"+offid+"' " +
						"  GROUP BY ISSUING_OFFICE_ID, " +
						"    bb.OFFICE_NAME " +
						"  )aaa " +
						"LEFT OUTER JOIN " +
						"  (SELECT LPC_ISSUE_SL_NO, " +
						"    DECODE(TO_CHAR(RECEIVED_DATE,'dd/MM/yyyy'),NULL,'NO_VALUE',TO_CHAR(RECEIVED_DATE,'dd/MM/yyyy')) AS decoded_date, " +
						"    PROCESS_FLOW_ID " +
						"  FROM HRM_PAY_EMP_LPC_RECEIVED_MST " +
						"  )bbb " +
						"ON aaa.slno=bbb.LPC_ISSUE_SL_NO");
				

				rs = ps.executeQuery();

				xml = xml + "<flag1>Success</flag1>";

				while (rs.next()) {

					xml = xml + "<lpc_slno>" + rs.getInt("slno")
							+ "</lpc_slno>";
					xml = xml + "<decoded_date>" + rs.getString("decoded_date")
							+ "</decoded_date>";
					xml = xml + "<PROCESS_FLOW_ID>" + rs.getString("PROCESS_FLOW_ID")
					+ "</PROCESS_FLOW_ID>";
					xml = xml + "<ISSUING_OFFICE_ID>" + rs.getInt("ISSUING_OFFICE_ID")
					+ "</ISSUING_OFFICE_ID>";
					xml = xml + "<OFFICE_NAME>" + rs.getString("OFFICE_NAME")
					+ "</OFFICE_NAME>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag1>failure</flag1>";
				e.printStackTrace();
			}
			xml = xml + "</response1>";
			//System.out.println(xml);
		} else if (command.equalsIgnoreCase("loadpay_ele")) {
			// empid=Integer.parseInt(request.getParameter("empid"));
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con.prepareStatement("SELECT pay_element_id, "
						+ "  pay_element_name " + "FROM hrm_pay_elements_mst "
						+ "WHERE pay_element_type_id='" + pay_type + "' "
						+ "AND process_flow_id      ='FR' "
						+ "ORDER BY pay_element_name");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					xml = xml + "<pay_element_id>"
							+ rss.getString("pay_element_id")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>"
							+ rss.getString("pay_element_name")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		//	System.out.println(xml);
		} else if (command.equalsIgnoreCase("Delete")) {

			xml = "<response><command>Delete</command>";
			try {

				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2
				String pay_ele =request.getParameter("pay_ele"); // 1
				//int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
				//int year = Integer.parseInt(request.getParameter("year"));
				// int last_recovered_month = Integer.parseInt(request.getParameter("last_recovered_month"));
				// int val = Integer.parseInt(request.getParameter("val"));
				 String typ=request.getParameter("typee");

				ps = con
						.prepareStatement("delete from HRM_PAY_EMP_ELEMENT_CUTOFF_MST  where EMPLOYEE_ID='"+txtEmployeeid+"' and PAY_ELEMENT_ID='"+pay_ele+"'");

				ps.executeUpdate();
				//String typ=request.getParameter("typee");
				datas(con, txtEmployeeid,typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("delete xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {

			xml = "<response><command>validate</command>";
			try {
				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2
				
				
				String dojj = request.getParameter("doj");
				 
				
				java.sql.Date f1 = cm.date_convertion(dojj);
				int lpc_slno =Integer.parseInt(request.getParameter("lpc_slno")); // 1
				int off_id = Integer.parseInt(request.getParameter("off_id")); // 1
				int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));


				ps = con
						.prepareStatement("update HRM_PAY_EMP_LPC_RECEIVED_MST set UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where EMPLOYEE_ID=? and LPC_ISSUE_SL_NO=? and RECEIVING_OFFICE_ID=?");
				//ps.setDate(1, f1);
				ps.setString(1, updatedby);
				ps.setInt(2, txtEmployeeid);
				ps.setInt(3, lpc_slno);
				ps.setInt(4, off_id);
				try
				{
				ps.executeUpdate();
				System.out.println("validated");
				xml = xml + "<flag>success</flag>";
				//String typ=request.getParameter("typee");
				//datas(con, txtEmployeeid,typ);
				}
				catch(SQLException e)
				{
					e.getErrorCode();
					xml = xml + "<flag>failure</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("testele")) {

			xml = "<response>";
			try {

				String pay_ele = request.getParameter("pay_ele");
				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2

				pss = con
						.prepareStatement("select count(salary_year) as nn from HRM_PAY_EMP_ELEMENT_CUTOFF_MST where EMPLOYEE_ID='"+txtEmployeeid+"' and PAY_ELEMENT_ID='"+pay_ele+"'");
				rss = pss.executeQuery();
				// String value = "";
				int vall = 0;
				while (rss.next()) {

					vall = rss.getInt(1);
					System.out.println("value" + vall);

				}

				if (vall == 1) {
					xml = xml + "<flag>avail</flag>";

				} else {
					xml = xml + "<flag>no</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>no</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		//System.out.println(xml);
		out.println(xml);
		out.close();

	}

	public void connect() {

		
		LoadDriver driver = new LoadDriver();
		con=driver.getConnection();
		

	}

	public void datas(Connection con, int empid,String typun) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con
					.prepareStatement("SELECT a.salary_year, " +
							"  a.salary_month, " +
							"  a.month, " +
							"  a.pay_element_id, " +
							"  a.element_value, " +
							"  a.process_flow_id, " +
							"  b.pay_element_name, " +
							"  b.PAY_ELEMENT_TYPE_ID, " +
							"  c.PAY_ELEMENT_TYPE_NAME " +
							"FROM " +
							"  (SELECT salary_year, " +
							"    salary_month, " +
							"    pay_element_id, " +
							"    element_value, " +
							"    process_flow_id, " +
							"    TO_CHAR(rtrim(TO_CHAR(to_date(salary_month,'MM'), 'Month')) " +
							"    ||',' " +
							"    ||salary_year) AS MONTH " +
							"  FROM hrm_pay_emp_element_cutoff_mst " +
							"  WHERE EMPLOYEE_ID='"+empid+"' " +
							"  ORDER BY pay_element_id " +
							"  )a " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM hrm_pay_elements_mst WHERE pay_element_type_id IN('"+typun+"') " +
							"  )b " +
							"ON A.Pay_Element_Id=B.Pay_Element_Id " +
							"INNER JOIN " +
							"  (SELECT pay_element_type_id, " +
							"    PAY_ELEMENT_TYPE_NAME " +
							"  FROM hrm_pay_element_types_mst " +
							"  )C " +
							"ON b.PAY_ELEMENT_TYPE_ID=c.pay_element_type_id" );
			try
			{
				rs = ps.executeQuery();
			}
			catch(SQLException e)
			{
				e.getErrorCode();
			}

		

			while (rs.next()) {
				System.out.println("working under loop");

				xml = xml + "<salary_year>" + rs.getInt("salary_year")
						+ "</salary_year>";
				xml = xml + "<month>" + rs.getString("month") + "</month>";
				xml = xml + "<pay_element_id>" + rs.getString("pay_element_id")
						+ "</pay_element_id>";
				xml = xml + "<salary_month>" + rs.getInt("salary_month")
						+ "</salary_month>";
				xml = xml + "<element_value>" + rs.getInt("element_value")
						+ "</element_value>";
				xml = xml + "<pay_element_name>"
						+ rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<PAY_ELEMENT_TYPE_ID>"
						+ rs.getString("PAY_ELEMENT_TYPE_ID")
						+ "</PAY_ELEMENT_TYPE_ID>";
				xml = xml + "<PAY_ELEMENT_TYPE_NAME>"
						+ rs.getString("PAY_ELEMENT_TYPE_NAME")
						+ "</PAY_ELEMENT_TYPE_NAME>";
				// xml = xml + "<remarks>"+ rs.getString("remarks")+
				// "</remarks>";

				if (rs.getString("process_flow_id").equalsIgnoreCase("FR")) {
					xml = xml + "<vali>DISABLE</vali>";
				} else {
					xml = xml + "<vali>ENABLE</vali>";
				}
			}
			xml = xml + "<flag>success</flag>";
		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}