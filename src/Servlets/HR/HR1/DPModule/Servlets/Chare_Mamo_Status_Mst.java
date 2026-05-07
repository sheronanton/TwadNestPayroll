package Servlets.HR.HR1.DPModule.Servlets;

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
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Chare_Mamo_Status_Mst extends HttpServlet 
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
		try 
		{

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
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			
		}
		
		ResultSet rs = null, rss = null;
		PreparedStatement ps = null, pss = null;
		String xml = "";
		int t_id = 0;
		int val1=0;
		String status_id,status_desc;

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		//System.out.println("java");

		String command;
		command = request.getParameter("command");

		if (command.equalsIgnoreCase("Get")) 
		{

			xml = "<response><command>get</command>";
			try 
			{
			
				ps = con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_DP_MEMO_STATUS_MST order by MEMO_STATUS_ID");
				xml = xml + "<flag>success</flag>";
				rs=ps.executeQuery();
				while (rs.next()) 
				{
					
					xml = xml + "<MEMO_STATUS_ID>"+ rs.getString("MEMO_STATUS_ID")+ "</MEMO_STATUS_ID>";
					xml = xml + "<MEMO_STATUS_DESC>"+ rs.getString("MEMO_STATUS_DESC")+ "</MEMO_STATUS_DESC>";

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

			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";

		}

		else if (command.equalsIgnoreCase("Add")) 
		{
			
			  status_id = request.getParameter("status_id"); 
			  status_desc = request.getParameter("status_desc"); 

			  xml = "<response><command>Add</command>";		
			 int val = 0;

					try 
					{

						pss = con.prepareStatement("select max(MEMO_STATUS_ID) from HRM_DP_MEMO_STATUS_MST ");
						rss = pss.executeQuery();
						while (rss.next()) 
						{

							val1 = (rss.getInt(1))+1;

						}

				pss = con.prepareStatement("select count(MEMO_STATUS_ID) from HRM_DP_MEMO_STATUS_MST where MEMO_STATUS_ID='"+ status_id + "'");
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) 
				{

					val = rss.getInt(1);

				}

				if (val == 1) 
				{
					xml = xml + "<flag>same</flag>";

				} 
				else 
				{

				    ps = con.prepareStatement("insert into HRM_DP_MEMO_STATUS_MST VALUES('"+ val1+ "','"+ status_desc+ "',null,clock_timestamp(),'CR')");
					ps.executeUpdate();
					ps = con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_DP_MEMO_STATUS_MST order by MEMO_STATUS_ID");
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) 
					{
						
						xml = xml + "<MEMO_STATUS_ID>"+ rs.getString("MEMO_STATUS_ID")+ "</MEMO_STATUS_ID>";
						xml = xml + "<MEMO_STATUS_DESC>"+ rs.getString("MEMO_STATUS_DESC")+ "</MEMO_STATUS_DESC>";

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

			     } 
			    catch (SQLException e) 
			    {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			     }
			         xml = xml + "</response>";

		} 
		else if (command.equalsIgnoreCase("Update")) 
		{

			  status_id = request.getParameter("status_id"); 
			  status_desc = request.getParameter("status_desc"); 

		 xml = "<response><command>Update</command>";
			try 
			{

      			HttpSession session = request.getSession(false);
				String updatedby = (String) session.getAttribute("UserId");
				ps = con.prepareStatement("update HRM_DP_MEMO_STATUS_MST set MEMO_STATUS_DESC=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='MD' where MEMO_STATUS_ID=?");
				ps.setString(1, status_desc);
				ps.setString(2, updatedby);
				ps.setString(3, status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_DP_MEMO_STATUS_MST order by MEMO_STATUS_ID");
				 rs = ps.executeQuery();
				 xml = xml + "<flag>success</flag>";

					while (rs.next()) 
					{
						
						xml = xml + "<MEMO_STATUS_ID>"+ rs.getString("MEMO_STATUS_ID")+ "</MEMO_STATUS_ID>";
						xml = xml + "<MEMO_STATUS_DESC>"+ rs.getString("MEMO_STATUS_DESC")+ "</MEMO_STATUS_DESC>";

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
				
			    status_id = request.getParameter("status_id"); 
				
				ps = con.prepareStatement("delete from HRM_DP_MEMO_STATUS_MST where MEMO_STATUS_ID=?");
				ps.setString(1,status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_DP_MEMO_STATUS_MST order by MEMO_STATUS_ID");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					
					xml = xml + "<MEMO_STATUS_ID>"+ rs.getString("MEMO_STATUS_ID")+ "</MEMO_STATUS_ID>";
					xml = xml + "<MEMO_STATUS_DESC>"+ rs.getString("MEMO_STATUS_DESC")+ "</MEMO_STATUS_DESC>";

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
			catch (SQLException e) 
			{
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			    xml = xml + "</response>";
			
		 } 
		
		else if (command.equalsIgnoreCase("validate")) 
		{

			xml = "<response><command>validate</command>";
			 try 
			 {

				  status_id = request.getParameter("status_id"); 
				  status_desc = request.getParameter("status_desc"); 

				HttpSession session = request.getSession(false);
				String updatedby = (String) session.getAttribute("UserId");

				ps = con.prepareStatement("update HRM_DP_MEMO_STATUS_MST set MEMO_STATUS_DESC=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='FR' where MEMO_STATUS_ID=?");
				ps.setString(1, status_desc);
				ps.setString(2, updatedby);
				ps.setString(3, status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_DP_MEMO_STATUS_MST order by MEMO_STATUS_ID");
				rs = ps.executeQuery();
				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					
					xml = xml + "<MEMO_STATUS_ID>"+ rs.getString("MEMO_STATUS_ID")+ "</MEMO_STATUS_ID>";
					xml = xml + "<MEMO_STATUS_DESC>"+ rs.getString("MEMO_STATUS_DESC")+ "</MEMO_STATUS_DESC>";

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
			 catch (SQLException e) 
			 {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			  }
			   xml = xml + "</response>";
		}

		out.println(xml);
		out.close();

	}
	  
	}



