package Servlets.HR.HR1.Payroll.Servlets;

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
import java.text.DateFormat;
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
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

public class Surrender_cutoff_details_new extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		try {

			LoadDriver driver = new LoadDriver();
			con=driver.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);
			// sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

		}
		ResultSet rs = null, rss = null;
		PreparedStatement ps = null, pss = null;
		String xml = "";
		int t_id = 0;
		String paybillgroupid = "", txtsubgrpid = "", txtsubgrpdesc = "", txtsubgrpshortdesc = "";
		int auto_no = 0;
		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		System.out.println("java");
		DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
     
		java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				
				e1.printStackTrace();
			}
		
		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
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

		String updatedby = (String) session.getAttribute("UserId");
		if (command.equalsIgnoreCase("Get")) 
		{
			int txtOffice_Id=Integer.parseInt(request.getParameter("txtOffice_Id"));
			String group_id = request.getParameter("group_id");
			System.out.println("txtOffice_Id---->"+txtOffice_Id);
			xml = "<response><command>get</command>";
			try 
			{
				
				String sql="SELECT EMPLOYEE_ID, " 
           		 +"  surrenderdate, " 
           		 +"  REMARKS, " 
           		 +"  PROCESS_FLOW_ID, " 
           		 +"  employee_name, " 
           		 +"  designation " 
           		 +"FROM " 
           		 +"  (SELECT EMPLOYEE_ID, " 
           		 +"    TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') AS surrenderdate, " 
           		 +"    REMARKS, " 
           		 +"    PROCESS_FLOW_ID " 
           		 +"  FROM HRM_PAY_EL_SUR_CUTOFF_MST WHERE EMPLOYEE_ID IN (SELECT EMPLOYEE_ID FROM HRM_PAY_BILL_GROUP_EMP_LINK WHERE  PAY_BILL_GROUP_ID='"+group_id+"' AND  ACCOUNTING_FOR_OFFICE_ID="+txtOffice_Id+") " 
           		 +"  ) cutoff " 
           		 +"JOIN " 
           		 +"  (SELECT employee_id,employee_name || '.' || EMPLOYEE_INITIAL as employee_name FROM hrm_mst_employees " 
           		 +"  ) emp " 
           		 +"ON cutoff.employee_id=emp.employee_id " 
           		 +"JOIN " 
           		 +"  (SELECT employee_id,designation_id FROM hrm_emp_current_posting " 
           		 +"  ) post " 
           		 +"ON post.employee_id=emp.employee_id " 
           		 +"JOIN " 
           		 +"  (SELECT designation_id,designation FROM hrm_mst_designations " 
           		 +"  ) desig " 
           		 +"ON desig.designation_id=post.designation_id order by PROCESS_FLOW_ID,EMPLOYEE_ID ";
				System.out.println(sql);
				ps=con.prepareStatement(sql);			
				rs = ps.executeQuery();
				
				

				while (rs.next()) 
				{ 
					xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
   			 xml=xml+"<surrenderdate>"+rs.getString("surrenderdate")+"</surrenderdate>";
			 xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
			 xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			 xml=xml+"<employee_name>"+rs.getString("employee_name")+"</employee_name>";
			 xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
			 }
				xml = xml + "<flag>success</flag>";
			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("xml   :" + xml);

		}

		 if (command.equalsIgnoreCase("Add")) 
		{

			System.out.println("calling to add");

			int office_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			System.out.println("office_Id="+office_Id);

			int emp_id = Integer.parseInt(request.getParameter("emp_id"));

			String surrender_date = request.getParameter("surrender_date");
			String	remark = request.getParameter("remark");
			String	isnew = request.getParameter("isnew");
			
			
			xml = "<response><command>Add</command>";
			try {
				int val = 0;
				
				String sql="SELECT EMPLOYEE_ID, " +
				"  OFFICE_ID " +
				"FROM HRM_PAY_EL_SUR_CUTOFF_MST " +
				"WHERE EMPLOYEE_ID=? " +
				"AND OFFICE_ID    =? ";
				ps = con.prepareStatement(sql);
				ps.setInt(1, emp_id);
				ps.setInt(2, office_Id);
				rs=ps.executeQuery();
				if(!rs.next())
				{
					System.out.println("inside if loop");
					
					sql="INSERT " 
		           	     +"INTO HRM_PAY_EL_SUR_CUTOFF_MST " 
		           	     +"  ( " 
		           	     +"    EMPLOYEE_ID, " 
		           	     +"    LAST_SURRENDER_DATE, " 
		           	     +"    REMARKS, " 
		           	     +"    UPDATED_BY_USER_ID, " 
		           	     +"    UPDATED_DATE, " 
		           	     +"    PROCESS_FLOW_ID, " 
		           	     +"    OFFICE_ID ,IS_NEWLY_JOINED " 
		           	     +"  ) " 
		           	     +"  VALUES " 
		           	     +"  ( " 
		           	     +"    ?, " 
		           	     +"    to_date(?,'dd/mm/yyyy'), " 
		           	     +"    ?, " 
		           	     +"    ?, " 
		           	     +"    ?, " 
		           	     +"    ?, " 
		           	     +"    ?, " 
		           	     +"    ? " 
		           	     +"  )";

						ps = con.prepareStatement(sql);
						System.out.println("inserted");
						
						ps.setInt(1, emp_id);
						ps.setString(2, surrender_date);
						ps.setString(3, remark);
						ps.setString(4, updatedby);
		        	    ps.setTimestamp(5, ts);
		        	    ps.setString(6, "CR");
		        		ps.setInt(7, office_Id);
		        		ps.setString(8, isnew);
						ps.executeQuery();

						xml = xml + "<flag>success</flag>";

						/*ps = con.prepareStatement("SELECT a.office_id, "
								+ "  a.PAY_BILL_GROUP_ID, "
								+ "  a.PAY_BILL_SUBGROUP_ID, "
								+ "  a.PAY_BILL_SUB_GROUP_DESC, "
								+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
								+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
								+ "  c.accounting_unit_id " + "FROM "
								+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
								+ "    PAY_BILL_SUBGROUP_ID, "
								+ "    PAY_BILL_SUB_GROUP_DESC, "
								+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
								+ "    PROCESS_FLOW_ID "
								+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a "
								+ "LEFT OUTER JOIN "
								+ "  (SELECT * FROM com_mst_offices " + "  )b "
								+ "ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN "
								+ "  (SELECT accounting_unit_id, "
								+ "    ACCOUNTING_UNIT_OFFICE_ID "
								+ "  FROM fas_mst_acct_units "
								+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
								+ "  )c "
								+ "ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID");

						rs = ps.executeQuery();

						while (rs.next()) 
						{

							xml = xml + "<PAY_BILL_GROUP_ID>"
									+ rs.getString("PAY_BILL_GROUP_ID")
									+ "</PAY_BILL_GROUP_ID>";
							xml = xml + "<txtsubgrpid>"
									+ rs.getString("PAY_BILL_SUBGROUP_ID")
									+ "</txtsubgrpid>";
							xml = xml + "<txtsubgrpdesc>"
									+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
									+ "</txtsubgrpdesc>";
							xml = xml + "<txtsubgrpshortdesc>"
									+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
									+ "</txtsubgrpshortdesc>";

							if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
							{
								xml = xml + "<vali>DISABLE</vali>";
							} 
							else 
							{
								xml = xml + "<vali>ENABLE</vali>";
							}
						}*/
					
				}
				else
				{
					xml = xml + "<flag>failure1</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		    System.out.println("add xml" + xml);

		}

		if (command.equalsIgnoreCase("Update")) 
		{

			System.out.println("calling to Update");
			int office_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			System.out.println("office_Id="+office_Id);

			int emp_id = Integer.parseInt(request.getParameter("emp_id"));

			String surrender_date = request.getParameter("surrender_date");
			String	remark = request.getParameter("remark");
			String	isnew = request.getParameter("isnew");
			xml = "<response><command>Update</command>";

			int val = 0;
			try 
			{
				 String sql="UPDATE HRM_PAY_EL_SUR_CUTOFF_MST " 
     	    	    +"SET LAST_SURRENDER_DATE = to_date(?,'dd/mm/yyyy'), " 
						+"  REMARKS               = ?, " 
						+"  UPDATED_BY_USER_ID    = ?, " 
						+"  UPDATED_DATE          = ?, " 
						+"  PROCESS_FLOW_ID       = 'MD', " 
						+"  OFFICE_ID             = ? , IS_NEWLY_JOINED=?  " 
						+"  WHERE EMPLOYEE_ID       = ?";
						
				ps = con.prepareStatement(sql);

				System.out.println("updated");

				ps.setString(1, surrender_date);								
				ps.setString(2, remark);
				ps.setString(3, updatedby);
				ps.setTimestamp(4, ts);
				ps.setInt(5, office_Id);
				ps.setString(6, isnew);
				ps.setInt(7, emp_id);
				
				
				ps.executeUpdate();
				ps.close();
				
				xml = xml + "<flag>success</flag>";

				
				
				
				
	     
	   
				
				
				
//				ps = con.prepareStatement("SELECT a.office_id, "
//						+ "  a.PAY_BILL_GROUP_ID, "
//						+ "  a.PAY_BILL_SUBGROUP_ID, "
//						+ "  a.PAY_BILL_SUB_GROUP_DESC, "
//						+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
//						+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
//						+ "  c.accounting_unit_id " + "FROM "
//						+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
//						+ "    PAY_BILL_SUBGROUP_ID, "
//						+ "    PAY_BILL_SUB_GROUP_DESC, "
//						+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
//						+ "    PROCESS_FLOW_ID "
//						+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a "
//						+ "LEFT OUTER JOIN "
//						+ "  (SELECT * FROM com_mst_offices " + "  )b "
//						+ "ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN "
//						+ "  (SELECT accounting_unit_id, "
//						+ "    ACCOUNTING_UNIT_OFFICE_ID "
//						+ "  FROM fas_mst_acct_units "
//						+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
//						+ "  )c "
//						+ "ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID");
//
//				rs = ps.executeQuery();
//
//				while (rs.next()) 
//				{
//
//					xml = xml + "<PAY_BILL_GROUP_ID>"
//							+ rs.getString("PAY_BILL_GROUP_ID")
//							+ "</PAY_BILL_GROUP_ID>";
//					xml = xml + "<txtsubgrpid>"
//							+ rs.getString("PAY_BILL_SUBGROUP_ID")
//							+ "</txtsubgrpid>";
//					xml = xml + "<txtsubgrpdesc>"
//							+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
//							+ "</txtsubgrpdesc>";
//					xml = xml + "<txtsubgrpshortdesc>"
//							+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
//							+ "</txtsubgrpshortdesc>";
//
//					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
//					{
//						xml = xml + "<vali>DISABLE</vali>";
//					} 
//					else 
//					{
//						xml = xml + "<vali>ENABLE</vali>";
//					}
//				}


			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
	
		}
		
		if (command.equalsIgnoreCase("Delete")) 
		{

			xml = "<response><command>Delete</command>";
			try 
			{
				int emp_id = Integer.parseInt(request.getParameter("emp_id"));
				 String sql="delete from HRM_PAY_EL_SUR_CUTOFF_MST where EMPLOYEE_ID="+emp_id;

				ps = con.prepareStatement(sql);
				//System.out.println("deleted");
			//	ps.setInt(1, emp_id);
				
				//System.out.println("del2");
				ps.executeUpdate();
				//System.out.println("del3");
				
				xml = xml + "<flag>success</flag>";
				
				/*ps = con.prepareStatement("SELECT a.office_id, "
						+ "  a.PAY_BILL_GROUP_ID, "
						+ "  a.PAY_BILL_SUBGROUP_ID, "
						+ "  a.PAY_BILL_SUB_GROUP_DESC, "
						+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
						+ "  c.accounting_unit_id " + "FROM "
						+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_SUBGROUP_ID, "
						+ "    PAY_BILL_SUB_GROUP_DESC, "
						+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "    PROCESS_FLOW_ID "
						+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a  "
						+ " LEFT OUTER JOIN "
						+ "  (SELECT * FROM com_mst_offices " + "  )b  "
						+ " ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN  "
						+ "  (SELECT accounting_unit_id, "
						+ "    ACCOUNTING_UNIT_OFFICE_ID "
						+ "  FROM fas_mst_acct_units  "
						+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
						+ "  )c "
						+ " ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID ");
				rs = ps.executeQuery();
				
				while (rs.next()) 
				{
					
					xml = xml + "<PAY_BILL_GROUP_ID>"
							+ rs.getString("PAY_BILL_GROUP_ID")
							+ "</PAY_BILL_GROUP_ID>";
					xml = xml + "<txtsubgrpid>"
							+ rs.getString("PAY_BILL_SUBGROUP_ID")
							+ "</txtsubgrpid>";
					xml = xml + "<txtsubgrpdesc>"
							+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
							+ "</txtsubgrpdesc>";
					xml = xml + "<txtsubgrpshortdesc>"
							+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
							+ "</txtsubgrpshortdesc>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
					
				}*/

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			
			
		}

		else if (command.equalsIgnoreCase("validate")) 
		{

		
			int office_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			System.out.println("office_Id="+office_Id);

			int emp_id = Integer.parseInt(request.getParameter("emp_id"));

			String surrender_date = request.getParameter("surrender_date");
			System.out.println("surrender_date--."+surrender_date);
			String	remark = request.getParameter("remark");
			String	isnew = request.getParameter("isnew");
			xml = "<response><command>validate</command>";
   
			try 
			{
				
				
				String sql1="DELETE FROM HRM_PAY_EL_SUR_MST WHERE EMPLOYEE_ID="+emp_id;
				ps=con.prepareStatement(sql1);
				ps.executeUpdate();
				
				
				 String sql="UPDATE HRM_PAY_EL_SUR_CUTOFF_MST " 
     	    	    +"SET LAST_SURRENDER_DATE = to_date(?,'dd/mm/yyyy'), " 
						+"  REMARKS               = ?, " 
						+"  UPDATED_BY_USER_ID    = ?, " 
						+"  UPDATED_DATE          = ?, " 
						+"  PROCESS_FLOW_ID       = 'FR', " 
						+"  OFFICE_ID             = ? ,IS_NEWLY_JOINED =? " 
						+"  WHERE EMPLOYEE_ID       = ?";
      ps=con.prepareStatement(sql);
     ps.setString(1, surrender_date);
     ps.setString(2, remark);
     ps.setString(3, updatedby);
     ps.setTimestamp(4, ts);
     ps.setInt(5, office_Id);
     ps.setString(6, isnew);
     ps.setInt(7, emp_id);

				ps.executeUpdate();
				ps.close();
				
				xml = xml + "<flag>success</flag>";

			/*	ps = con.prepareStatement("SELECT a.office_id, "
						+ "  a.PAY_BILL_GROUP_ID, "
						+ "  a.PAY_BILL_SUBGROUP_ID, "
						+ "  a.PAY_BILL_SUB_GROUP_DESC, "
						+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
						+ "  c.accounting_unit_id " + "FROM "
						+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_SUBGROUP_ID, "
						+ "    PAY_BILL_SUB_GROUP_DESC, "
						+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "    PROCESS_FLOW_ID "
						+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT * FROM com_mst_offices " + "  )b "
						+ "ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN "
						+ "  (SELECT accounting_unit_id, "
						+ "    ACCOUNTING_UNIT_OFFICE_ID "
						+ "  FROM fas_mst_acct_units "
						+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
						+ "  )c "
						+ "ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID");

				rs = ps.executeQuery();

				while (rs.next()) 
				{

					xml = xml + "<PAY_BILL_GROUP_ID>"
							+ rs.getString("PAY_BILL_GROUP_ID")
							+ "</PAY_BILL_GROUP_ID>";
					xml = xml + "<txtsubgrpid>"
							+ rs.getString("PAY_BILL_SUBGROUP_ID")
							+ "</txtsubgrpid>";
					xml = xml + "<txtsubgrpdesc>"
							+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
							+ "</txtsubgrpdesc>";
					xml = xml + "<txtsubgrpshortdesc>"
							+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
							+ "</txtsubgrpshortdesc>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
					{
						xml = xml + "<vali>DISABLE</vali>";
					} else
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}*/

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			System.out.println("add xml" + xml);

		}
		if (command.equalsIgnoreCase("empcheck")) 
		{


			System.out.println("calling to add");

			int office_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			

			int emp_id = Integer.parseInt(request.getParameter("emp_id"));

			
			
			
			xml = "<response><command>empcheck</command>";
			try {
				int val = 0;
int i=0;
				String sql="SELECT EMPLOYEE_ID, " +
				"  OFFICE_ID,PROCESS_FLOW_ID " +
				"FROM HRM_PAY_EL_SUR_CUTOFF_MST " +
				"WHERE EMPLOYEE_ID=? " ;
//				"AND OFFICE_ID    =? ";
				
				ps = con.prepareStatement(sql);
				System.out.println("inserted");
				
				ps.setInt(1, emp_id);
//				ps.setInt(2, office_Id);
				
				rs=ps.executeQuery();
				if(rs.next())
				{
				
				i++;
				if(i>0)
				{
					xml = xml + "<flag>success</flag>";
					xml = xml + "<PROCESS_FLOW_ID>"
					+ rs.getString("PROCESS_FLOW_ID")
					+ "</PROCESS_FLOW_ID>";
				}
				else
				{
					
					xml = xml + "<flag>nofreeze</flag>";
				}
				//xml = xml + "<PROCESS_FLOW_ID>PROCESS_FLOW_ID</PROCESS_FLOW_ID>";
				}
//				else
//				xml = xml + "<flag1>failure1</flag1>";
				/*ps = con.prepareStatement("SELECT a.office_id, "
						+ "  a.PAY_BILL_GROUP_ID, "
						+ "  a.PAY_BILL_SUBGROUP_ID, "
						+ "  a.PAY_BILL_SUB_GROUP_DESC, "
						+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
						+ "  c.accounting_unit_id " + "FROM "
						+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_SUBGROUP_ID, "
						+ "    PAY_BILL_SUB_GROUP_DESC, "
						+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "    PROCESS_FLOW_ID "
						+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT * FROM com_mst_offices " + "  )b "
						+ "ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN "
						+ "  (SELECT accounting_unit_id, "
						+ "    ACCOUNTING_UNIT_OFFICE_ID "
						+ "  FROM fas_mst_acct_units "
						+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
						+ "  )c "
						+ "ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID");

				rs = ps.executeQuery();

				while (rs.next()) 
				{

					xml = xml + "<PAY_BILL_GROUP_ID>"
							+ rs.getString("PAY_BILL_GROUP_ID")
							+ "</PAY_BILL_GROUP_ID>";
					xml = xml + "<txtsubgrpid>"
							+ rs.getString("PAY_BILL_SUBGROUP_ID")
							+ "</txtsubgrpid>";
					xml = xml + "<txtsubgrpdesc>"
							+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
							+ "</txtsubgrpdesc>";
					xml = xml + "<txtsubgrpshortdesc>"
							+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
							+ "</txtsubgrpshortdesc>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}*/


			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		    System.out.println("add xml" + xml);

		
		}
		else if(command.equalsIgnoreCase("loademp"))
		{



			System.out.println("calling to add");

			int office_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			

			int emp_id = Integer.parseInt(request.getParameter("emp_id"));

			String group_id = request.getParameter("pay_group_id");
			
			
			xml = "<response><command>loademp</command>";
			try {
				int val = 0;

				String sql="SELECT EMPLOYEE_ID, " +
						"  EMPLOYEE_NAME " +
						"  || '.' " +
						"  || EMPLOYEE_INITIAL AS EMPLOYEE_NAME , " +
						"  DESIGNATION " +
						"FROM VIEW_EMPLOYEE2 " +
						"WHERE EMPLOYEE_ID= " +
						"  (SELECT EMPLOYEE_ID " +
						"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
						"  WHERE EMPLOYEE_ID           =? " +
						"  AND ACCOUNTING_FOR_OFFICE_ID=? AND PAY_BILL_GROUP_ID     =? " +
						"  )";
				
				ps = con.prepareStatement(sql);
				System.out.println("inserted");
				
				ps.setInt(1, emp_id);
				ps.setInt(2, office_Id);
				ps.setString(3, group_id);
				
				rs=ps.executeQuery();
				if(rs.next())
				{
				xml = xml + "<EMPLOYEE_NAME>"+rs.getString("EMPLOYEE_NAME")+"</EMPLOYEE_NAME>";
				xml = xml + "<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
				
				xml = xml + "<flag>success</flag>";
				}
				else
				xml = xml + "<flag>failure1</flag>";
				/*ps = con.prepareStatement("SELECT a.office_id, "
						+ "  a.PAY_BILL_GROUP_ID, "
						+ "  a.PAY_BILL_SUBGROUP_ID, "
						+ "  a.PAY_BILL_SUB_GROUP_DESC, "
						+ "  a.PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "  a.PROCESS_FLOW_ID, " + "  b.OFFICE_NAME, "
						+ "  c.accounting_unit_id " + "FROM "
						+ "  (SELECT office_id, " + "    PAY_BILL_GROUP_ID, "
						+ "    PAY_BILL_SUBGROUP_ID, "
						+ "    PAY_BILL_SUB_GROUP_DESC, "
						+ "    PAY_BILL_SUBGROUP_SHORT_DESC, "
						+ "    PROCESS_FLOW_ID "
						+ "  FROM HRM_PAY_BILL_SUBGROUP_MST " + "  ) a "
						+ "LEFT OUTER JOIN "
						+ "  (SELECT * FROM com_mst_offices " + "  )b "
						+ "ON a.office_id=b.OFFICE_ID " + "LEFT OUTER JOIN "
						+ "  (SELECT accounting_unit_id, "
						+ "    ACCOUNTING_UNIT_OFFICE_ID "
						+ "  FROM fas_mst_acct_units "
						+ "  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) "
						+ "  )c "
						+ "ON b.OFFICE_ID=c.ACCOUNTING_UNIT_OFFICE_ID");

				rs = ps.executeQuery();

				while (rs.next()) 
				{

					xml = xml + "<PAY_BILL_GROUP_ID>"
							+ rs.getString("PAY_BILL_GROUP_ID")
							+ "</PAY_BILL_GROUP_ID>";
					xml = xml + "<txtsubgrpid>"
							+ rs.getString("PAY_BILL_SUBGROUP_ID")
							+ "</txtsubgrpid>";
					xml = xml + "<txtsubgrpdesc>"
							+ rs.getString("PAY_BILL_SUB_GROUP_DESC")
							+ "</txtsubgrpdesc>";
					xml = xml + "<txtsubgrpshortdesc>"
							+ rs.getString("PAY_BILL_SUBGROUP_SHORT_DESC")
							+ "</txtsubgrpshortdesc>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}*/


			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		    System.out.println("add xml" + xml);

		
		
		}
		//System.out.println("xml"+xml);
		out.println(xml);
	
		out.close();
	}

}
