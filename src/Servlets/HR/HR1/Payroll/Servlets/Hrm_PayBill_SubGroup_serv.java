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

public class Hrm_PayBill_SubGroup_serv extends HttpServlet {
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
			paybillgroupid = request.getParameter("paybillgroupid");
			xml = "<response><command>get</command>";
			try 
			{

				ps = con.prepareStatement("SELECT a.office_id, " +
								"  a.PAY_BILL_GROUP_ID, " +
								"  a.PAY_BILL_SUBGROUP_ID, " +
								"  a.PAY_BILL_SUB_GROUP_DESC, " +
								"  a.PAY_BILL_SUBGROUP_SHORT_DESC, " +
								"  a.PROCESS_FLOW_ID, " +
								"  b.OFFICE_NAME, " +
								"  c.accounting_unit_id ,a.ORDER_SEQ_NO " +
								"FROM " +
								"  (SELECT office_id, " +
								"    PAY_BILL_GROUP_ID, " +
								"    PAY_BILL_SUBGROUP_ID, " +
								"    PAY_BILL_SUB_GROUP_DESC, " +
								"    PAY_BILL_SUBGROUP_SHORT_DESC, " +
								"    PROCESS_FLOW_ID ,ORDER_SEQ_NO " +
								"  FROM HRM_PAY_BILL_SUBGROUP_MST where office_id="+txtOffice_Id+"" +
								"  ) a " +
								"LEFT OUTER JOIN " +
								"  (SELECT * FROM com_mst_offices " +
								"  )b " +
								"ON a.office_id=b.OFFICE_ID " +
								"LEFT OUTER JOIN " +
								"  (SELECT accounting_unit_id, " +
								"    ACCOUNTING_UNIT_OFFICE_ID " +
								"  FROM fas_mst_acct_units " +
								"  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) " +
								"  )c " +
								"ON b.OFFICE_ID =c.ACCOUNTING_UNIT_OFFICE_ID " +
								"WHERE PAY_BILL_GROUP_ID='"+paybillgroupid+"'" +
								"ORDER BY pay_bill_subgroup_id");

				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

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
					xml = xml + "<ORDER_SEQ_NO>"
							+ rs.getInt("ORDER_SEQ_NO")
							+ "</ORDER_SEQ_NO>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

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

			int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));

			paybillgroupid = request.getParameter("paybillgroupid");
			txtsubgrpid = request.getParameter("txtsubgrpid");
			txtsubgrpdesc = request.getParameter("txtsubgrpdesc");
			txtsubgrpshortdesc = request.getParameter("txtsubgrpshortdesc");
			String order_seq_no=request.getParameter("order_seq_no");
			
			xml = "<response><command>Add</command>";
			try {
				int val = 0;

				String sql = "insert into HRM_PAY_BILL_SUBGROUP_MST(OFFICE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID,PAY_BILL_SUB_GROUP_DESC,PAY_BILL_SUBGROUP_SHORT_DESC,ACCOUNTING_UNIT_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,ORDER_SEQ_NO) "
						+ " values(?,?,?,?,?,?,?,clock_timestamp(),?,?)";
				ps = con.prepareStatement(sql);
				System.out.println("inserted");
				ps.setInt(1, office_Id);
				ps.setString(2, paybillgroupid);
				ps.setString(3, txtsubgrpid);
				ps.setString(4, txtsubgrpdesc);
				ps.setString(5, txtsubgrpshortdesc);
				ps.setInt(6, ac_unit);
				ps.setString(7, updatedby);
				ps.setString(8, "CR");
				ps.setInt(9, Integer.parseInt(order_seq_no));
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

			int txtOffice_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));

			int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));

			paybillgroupid = request.getParameter("paybillgroupid");
			txtsubgrpid = request.getParameter("txtsubgrpid");
			txtsubgrpdesc = request.getParameter("txtsubgrpdesc");
			txtsubgrpshortdesc = request.getParameter("txtsubgrpshortdesc");
			String order_seq_no=request.getParameter("order_seq_no");
			xml = "<response><command>Update</command>";

			int val = 0;
			try 
			{
				String sql = "update  HRM_PAY_BILL_SUBGROUP_MST set OFFICE_ID=?,PAY_BILL_SUB_GROUP_DESC=?,PAY_BILL_SUBGROUP_SHORT_DESC=?," +
						"UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',ORDER_SEQ_NO=? where PAY_BILL_GROUP_ID=? and PAY_BILL_SUBGROUP_ID=? and ACCOUNTING_UNIT_ID=?";
						
				ps = con.prepareStatement(sql);

				System.out.println("updated");

				ps.setInt(1, txtOffice_Id);								
				ps.setString(2, txtsubgrpdesc);
				ps.setString(3, txtsubgrpshortdesc);
			
				ps.setString(4, updatedby);		
				ps.setInt(5, Integer.parseInt(order_seq_no));
				ps.setString(6, paybillgroupid);
				ps.setString(7, txtsubgrpid);
				ps.setInt(8, ac_unit);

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
				int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));
				paybillgroupid = request.getParameter("paybillgroupid");
				txtsubgrpid = request.getParameter("txtsubgrpid");

				ps = con.prepareStatement("delete from HRM_PAY_BILL_SUBGROUP_MST where PAY_BILL_GROUP_ID=? and PAY_BILL_SUBGROUP_ID=? AND ACCOUNTING_UNIT_ID=?");
				//System.out.println("deleted");
				ps.setString(1, paybillgroupid);
				ps.setString(2, txtsubgrpid);
				ps.setInt(3,ac_unit);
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

		
			int txtOffice_Id = Integer.parseInt(request.getParameter("txtOffice_Id"));
			int ac_unit = Integer.parseInt(request.getParameter("ac_unit"));
			paybillgroupid = request.getParameter("paybillgroupid");
			txtsubgrpid = request.getParameter("txtsubgrpid");
			txtsubgrpdesc = request.getParameter("txtsubgrpdesc");
			txtsubgrpshortdesc = request.getParameter("txtsubgrpshortdesc");

			xml = "<response><command>validate</command>";
   
			try 
			{
				String sql = "update  HRM_PAY_BILL_SUBGROUP_MST set OFFICE_ID=?,PAY_BILL_SUB_GROUP_DESC=?,PAY_BILL_SUBGROUP_SHORT_DESC=?," +
				"UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where PAY_BILL_GROUP_ID=? and PAY_BILL_SUBGROUP_ID=? AND ACCOUNTING_UNIT_ID=? ";
				
			  System.out.println("sql:" + sql);
				ps = con.prepareStatement(sql);

				ps.setInt(1, txtOffice_Id);								
				ps.setString(2, txtsubgrpdesc);
				ps.setString(3, txtsubgrpshortdesc);
				
				ps.setString(4, updatedby);				
				ps.setString(5, paybillgroupid);
				ps.setString(6, txtsubgrpid);
				ps.setInt(7, ac_unit);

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
		System.out.println("xml"+xml);
		out.println(xml);
	
		out.close();
	}

}
