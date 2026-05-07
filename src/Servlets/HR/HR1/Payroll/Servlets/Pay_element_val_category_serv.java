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

import Servlets.Security.classes.UserProfile;

public class Pay_element_val_category_serv extends HttpServlet 
{
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;

	public void init(ServletConfig config) throws ServletException 
	{
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
			{
		Connection con = null;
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
			//System.out.println("Exception in openeing connection :" + e);
			// sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

		}
		ResultSet rs = null, rss = null;
		PreparedStatement ps = null, pss = null;
		String xml = "";
		int c_id = 0;
		String c_desc;

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		System.out.println("java");

		String command;
		command = request.getParameter("command");

		if (command.equalsIgnoreCase("Get")) 
		{

			xml = "<response><command>get</command>";
			try
			{
				
				ps = con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC,PROCESS_FLOW_STATUS_ID from HRM_PAY_ELEMENT_VAL_CATEG_MST order by ELEMENT_VAL_CATEG_ID");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					//System.out.println("looping");
					xml = xml + "<ELEMENT_VAL_CATEG_ID>"
							+ rs.getString("ELEMENT_VAL_CATEG_ID")
							+ "</ELEMENT_VAL_CATEG_ID>";
					xml = xml + "<ELEMENT_VAL_CATEG_DESC>"
							+ rs.getString("ELEMENT_VAL_CATEG_DESC")
							+ "</ELEMENT_VAL_CATEG_DESC>";
                   
					if (rs.getString("PROCESS_FLOW_STATUS_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			}

			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";

		}

		else if (command.equalsIgnoreCase("Add")) 
		{
			
			String catg_id = request.getParameter("catg_id"); // 2
			String catg_desc = request.getParameter("catg_desc"); // 1

			xml = "<response><command>Add</command>";

			int val = 0;

			try 
			{
				pss = con.prepareStatement("select count(ELEMENT_VAL_CATEG_ID) from HRM_PAY_ELEMENT_VAL_CATEG_MST where ELEMENT_VAL_CATEG_ID='"+ catg_id + "'");
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) 
				{

					val = rss.getInt(1);
					//System.out.println("value" + val);
				}

				if (val == 1) 
				{
					xml = xml + "<flag>same</flag>";

				} 
				else 
				{

					ps = con.prepareStatement("insert into HRM_PAY_ELEMENT_VAL_CATEG_MST VALUES('"+ catg_id+ "','"+ catg_desc+ "','CR',null,null)");
					ps.executeUpdate();
					ps = con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC,process_flow_status_id from HRM_PAY_ELEMENT_VAL_CATEG_MST order by ELEMENT_VAL_CATEG_ID");
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) 
					{
						//System.out.println("looping");
						xml = xml + "<ELEMENT_VAL_CATEG_ID>"+ rs.getString("ELEMENT_VAL_CATEG_ID")+ "</ELEMENT_VAL_CATEG_ID>";
						xml = xml + "<ELEMENT_VAL_CATEG_DESC>"+ rs.getString("ELEMENT_VAL_CATEG_DESC")+ "</ELEMENT_VAL_CATEG_DESC>";

						if (rs.getString("process_flow_status_id").equalsIgnoreCase("FR")) 
						{
							xml = xml + "<vali>DISABLE</vali>";
						} 
						else 
						{
							xml = xml + "<vali>ENABLE</vali>";
						}
					}

				}

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("add xml" + xml);

		} 
		else if (command.equalsIgnoreCase("Update"))
		{

			String catg_id = request.getParameter("catg_id"); // 2
			String catg_desc = request.getParameter("catg_desc"); // 1

			xml = "<response><command>Update</command>";
			try 
			{
		     	HttpSession session = request.getSession(false);			
				String updatedby = (String) session.getAttribute("UserId");
				ps = con.prepareStatement("update HRM_PAY_ELEMENT_VAL_CATEG_MST set ELEMENT_VAL_CATEG_DESC=?,PROCESS_FLOW_STATUS_ID='MD',UPDATED_DATE=clock_timestamp(),UPDATED_BY_USER_ID=? where ELEMENT_VAL_CATEG_ID=?");
				ps.setString(1, catg_desc);
				ps.setString(2, updatedby);
				ps.setString(3, catg_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC,PROCESS_FLOW_STATUS_ID from HRM_PAY_ELEMENT_VAL_CATEG_MST order by ELEMENT_VAL_CATEG_ID");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					//System.out.println("looping");
					xml = xml + "<ELEMENT_VAL_CATEG_ID>"
							+ rs.getString("ELEMENT_VAL_CATEG_ID")
							+ "</ELEMENT_VAL_CATEG_ID>";
					xml = xml + "<ELEMENT_VAL_CATEG_DESC>"
							+ rs.getString("ELEMENT_VAL_CATEG_DESC")
							+ "</ELEMENT_VAL_CATEG_DESC>";

					if (rs.getString("PROCESS_FLOW_STATUS_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} 
		else if (command.equalsIgnoreCase("Delete")) 
		{

			xml = "<response><command>Delete</command>";
			try 
			{

				String catg_id = request.getParameter("catg_id");
		  	    ps = con.prepareStatement("delete from HRM_PAY_ELEMENT_VAL_CATEG_MST where ELEMENT_VAL_CATEG_ID=?");
				ps.setString(1, catg_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC,PROCESS_FLOW_STATUS_ID from HRM_PAY_ELEMENT_VAL_CATEG_MST order by ELEMENT_VAL_CATEG_ID");	
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next())
				{
					//System.out.println("looping");
					xml = xml + "<ELEMENT_VAL_CATEG_ID>"
					+ rs.getString("ELEMENT_VAL_CATEG_ID")
					+ "</ELEMENT_VAL_CATEG_ID>";
			        xml = xml + "<ELEMENT_VAL_CATEG_DESC>"
					+ rs.getString("ELEMENT_VAL_CATEG_DESC")
					+ "</ELEMENT_VAL_CATEG_DESC>";

					if (rs.getString("PROCESS_FLOW_STATUS_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("delete xml:" + xml);
		} 
		else if (command.equalsIgnoreCase("validate"))
		{

			xml = "<response><command>validate</command>";
			try 
			{

				String catg_id = request.getParameter("catg_id");

				HttpSession session = request.getSession(false);

				String updatedby = (String) session.getAttribute("UserId");
       			ps = con.prepareStatement("update HRM_PAY_ELEMENT_VAL_CATEG_MST set process_flow_status_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where ELEMENT_VAL_CATEG_ID=?");
				ps.setString(1, updatedby);
				ps.setString(2, catg_id);

				ps.executeUpdate();
				//System.out.println("validated");
				ps = con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC,PROCESS_FLOW_STATUS_ID from HRM_PAY_ELEMENT_VAL_CATEG_MST order by ELEMENT_VAL_CATEG_ID");	
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					//System.out.println("looping");
					xml = xml + "<ELEMENT_VAL_CATEG_ID>"
					+ rs.getString("ELEMENT_VAL_CATEG_ID")
					+ "</ELEMENT_VAL_CATEG_ID>";
			        xml = xml + "<ELEMENT_VAL_CATEG_DESC>"
					+ rs.getString("ELEMENT_VAL_CATEG_DESC")
					+ "</ELEMENT_VAL_CATEG_DESC>";
			        
					if (rs.getString("PROCESS_FLOW_STATUS_ID").equalsIgnoreCase("FR")) 
					{
						xml = xml + "<vali>DISABLE</vali>";
					} 
					else 
					{
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			} 
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		System.out.println("my responce xml is :" + xml);

		out.println(xml);
		out.close();

	}

}
