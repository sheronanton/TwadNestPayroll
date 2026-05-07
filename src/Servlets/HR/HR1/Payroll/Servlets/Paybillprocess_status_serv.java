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

public class Paybillprocess_status_serv extends HttpServlet 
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
		String status_id,status_desc,alias_id;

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
			
				ps = con.prepareStatement("select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC,PAY_BILL_PROCESS_ALIAS_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_PAY_BILLPROCESS_STATUS_MST order by PAY_BILL_PROCESS_STATUS_ID");
				xml = xml + "<flag>success</flag>";
				rs=ps.executeQuery();
				while (rs.next()) 
				{
					
					xml = xml + "<PAY_BILL_PROCESS_STATUS_ID>"+ rs.getString("PAY_BILL_PROCESS_STATUS_ID")+ "</PAY_BILL_PROCESS_STATUS_ID>";
					xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+ rs.getString("PAY_BILL_PROCESS_STATUS_DESC")+ "</PAY_BILL_PROCESS_STATUS_DESC>";
					xml = xml + "<PAY_BILL_PROCESS_ALIAS_ID>"+ rs.getString("PAY_BILL_PROCESS_ALIAS_ID")+ "</PAY_BILL_PROCESS_ALIAS_ID>";
                    String process=rs.getString("PROCESS_FLOW_ID");
					 System.out.println("System process id :"+process);
					if (process.equalsIgnoreCase("FR")) 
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
			  alias_id = request.getParameter("alias_id");

			  xml = "<response><command>Add</command>";

			 int val = 0;

			
				try 
				{

					pss = con.prepareStatement("select max(PAY_BILL_PROCESS_STATUS_ID) from HRM_PAY_BILLPROCESS_STATUS_MST ");
					rss = pss.executeQuery();
					while (rss.next()) 
					{

						val1 = (rss.getInt(1))+1;

					}
							
				pss = con.prepareStatement("select count(PAY_BILL_PROCESS_STATUS_ID) from HRM_PAY_BILLPROCESS_STATUS_MST where PAY_BILL_PROCESS_STATUS_ID='"+ status_id + "'");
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

				    ps = con.prepareStatement("insert into HRM_PAY_BILLPROCESS_STATUS_MST VALUES('"+ val1+ "','"+ status_desc+ "','"+ alias_id+ "',null,clock_timestamp(),'CR')");
					ps.executeUpdate();
					ps = con.prepareStatement("select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC,PAY_BILL_PROCESS_ALIAS_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_PAY_BILLPROCESS_STATUS_MST order by PAY_BILL_PROCESS_STATUS_ID");
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) 
					{
						
						xml = xml + "<PAY_BILL_PROCESS_STATUS_ID>"+ rs.getString("PAY_BILL_PROCESS_STATUS_ID")+ "</PAY_BILL_PROCESS_STATUS_ID>";
						xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+ rs.getString("PAY_BILL_PROCESS_STATUS_DESC")+ "</PAY_BILL_PROCESS_STATUS_DESC>";
						xml = xml + "<PAY_BILL_PROCESS_ALIAS_ID>"+ rs.getString("PAY_BILL_PROCESS_ALIAS_ID")+ "</PAY_BILL_PROCESS_ALIAS_ID>";
						String process=rs.getString("PROCESS_FLOW_ID");
						if (process.equalsIgnoreCase("FR")) 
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
			  alias_id = request.getParameter("alias_id");

		 xml = "<response><command>Update</command>";
			try 
			{

      			 HttpSession session = request.getSession(false);
				 String updatedby = (String) session.getAttribute("UserId");
				ps = con.prepareStatement("update HRM_PAY_BILLPROCESS_STATUS_MST set PAY_BILL_PROCESS_STATUS_DESC=?,PAY_BILL_PROCESS_ALIAS_ID=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='MD' where PAY_BILL_PROCESS_STATUS_ID=?");
				ps.setString(1, status_desc);
				ps.setString(2, alias_id);
				ps.setString(3, updatedby);
				ps.setString(4, status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC,PAY_BILL_PROCESS_ALIAS_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_PAY_BILLPROCESS_STATUS_MST order by PAY_BILL_PROCESS_STATUS_ID");
				 rs = ps.executeQuery();
				 xml = xml + "<flag>success</flag>";

				  while (rs.next()) 
					{
						
						xml = xml + "<PAY_BILL_PROCESS_STATUS_ID>"+ rs.getString("PAY_BILL_PROCESS_STATUS_ID")+ "</PAY_BILL_PROCESS_STATUS_ID>";
						xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+ rs.getString("PAY_BILL_PROCESS_STATUS_DESC")+ "</PAY_BILL_PROCESS_STATUS_DESC>";
						xml = xml + "<PAY_BILL_PROCESS_ALIAS_ID>"+ rs.getString("PAY_BILL_PROCESS_ALIAS_ID")+ "</PAY_BILL_PROCESS_ALIAS_ID>";
						String process=rs.getString("PROCESS_FLOW_ID");
						if (process.equalsIgnoreCase("FR")) 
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
				
				ps = con.prepareStatement("delete from HRM_PAY_BILLPROCESS_STATUS_MST where PAY_BILL_PROCESS_STATUS_ID=?");
				ps.setString(1,status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC,PAY_BILL_PROCESS_ALIAS_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_PAY_BILLPROCESS_STATUS_MST order by PAY_BILL_PROCESS_STATUS_ID");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					
					xml = xml + "<PAY_BILL_PROCESS_STATUS_ID>"+ rs.getString("PAY_BILL_PROCESS_STATUS_ID")+ "</PAY_BILL_PROCESS_STATUS_ID>";
					xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+ rs.getString("PAY_BILL_PROCESS_STATUS_DESC")+ "</PAY_BILL_PROCESS_STATUS_DESC>";
					xml = xml + "<PAY_BILL_PROCESS_ALIAS_ID>"+ rs.getString("PAY_BILL_PROCESS_ALIAS_ID")+ "</PAY_BILL_PROCESS_ALIAS_ID>";
					String process=rs.getString("PROCESS_FLOW_ID");
					if (process.equalsIgnoreCase("FR")) 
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
				  alias_id = request.getParameter("alias_id");

				HttpSession session = request.getSession(false);
				String updatedby = (String) session.getAttribute("UserId");

				ps = con.prepareStatement("update HRM_PAY_BILLPROCESS_STATUS_MST set PAY_BILL_PROCESS_STATUS_DESC=?,PAY_BILL_PROCESS_ALIAS_ID=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='FR' where PAY_BILL_PROCESS_STATUS_ID=?");
				ps.setString(1, status_desc);
				ps.setString(2, alias_id);
				ps.setString(3, updatedby);
				ps.setString(4, status_id);
				ps.executeUpdate();
				ps = con.prepareStatement("select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC,PAY_BILL_PROCESS_ALIAS_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID from HRM_PAY_BILLPROCESS_STATUS_MST order by PAY_BILL_PROCESS_STATUS_ID");
				rs = ps.executeQuery();
				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					
					xml = xml + "<PAY_BILL_PROCESS_STATUS_ID>"+ rs.getString("PAY_BILL_PROCESS_STATUS_ID")+ "</PAY_BILL_PROCESS_STATUS_ID>";
					xml = xml + "<PAY_BILL_PROCESS_STATUS_DESC>"+ rs.getString("PAY_BILL_PROCESS_STATUS_DESC")+ "</PAY_BILL_PROCESS_STATUS_DESC>";
					xml = xml + "<PAY_BILL_PROCESS_ALIAS_ID>"+ rs.getString("PAY_BILL_PROCESS_ALIAS_ID")+ "</PAY_BILL_PROCESS_ALIAS_ID>";
					String process=rs.getString("PROCESS_FLOW_ID");
					if (process.equalsIgnoreCase("FR")) 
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
	
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         try {
             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
             String ConnectionString="";
             String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
             String strdsn=rs.getString("Config.DSN");
             String strhostname=rs.getString("Config.HOST_NAME");
             String strportno=rs.getString("Config.PORT_NUMBER");
             String strsid=rs.getString("Config.SID");
             String strdbusername=rs.getString("Config.USER_NAME");
             String strdbpassword=rs.getString("Config.PASSWORD");
//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
         }
         catch(Exception e) 
         {
             System.out.println("Exception in connection..."+e);
         }   
                  try
                 {
                     HttpSession session=request.getSession(false);
                     if(session==null)
                     {
                      //   System.out.println(request.getContextPath()+"/index.jsp");
                         response.sendRedirect(request.getContextPath()+"/index.jsp");
                     }
                   //  System.out.println(session);
                 }catch(Exception e)
                 {
                 System.out.println("Redirect Error :"+e);
                 }                
                 String output="";                
                 try {
                     output=request.getParameter("output");
                 }                
                 catch(Exception e) {
                     System.out.println("Exception in assigning..."+e);
                 }
                 try
                 {
             		Map parameters = new HashMap();
             		String s = "",MyQry="";
             		MyQry="SELECT PAY_BILL_PROCESS_STATUS_ID, " +
             		"  PAY_BILL_PROCESS_STATUS_DESC, " +
             		"  PAY_BILL_PROCESS_ALIAS_ID " +
             		"FROM HRM_PAY_BILLPROCESS_STATUS_MST " +
             		"ORDER BY PAY_BILL_PROCESS_STATUS_ID";
             		
             		s=request.getRealPath("/WEB-INF/ReportSrc/pay_bill_process_status.jrxml");
             		output=request.getParameter("output");
             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
                System.out.println(MyQry);
             	JRDesignQuery query=new JRDesignQuery();
             	query.setText(MyQry);
             	jasperDesign.setQuery(query);
             	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
             	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
                ByteArrayOutputStream bout=new ByteArrayOutputStream();
             	if(output.equalsIgnoreCase("pdf"))
             	{
             	OutputStream os=response.getOutputStream();
             	response.setContentType("application/pdf");
             	response.setHeader ("Content-Disposition", "attachment;filename=\"pay_bill_process_status.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"pay_bill_process_status.xls\"");
             		OutputStream os=response.getOutputStream();
             			JRXlsExporter exporterXLS = new JRXlsExporter(); 
             			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
             			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
             			exporterXLS.exportReport();
             		    byte[] buf=bout.toByteArray();
             		    os.write(buf);
             			os.close();
             		}
             	else if(output.equalsIgnoreCase("html"))
             	{
             		/*response.setContentType("text/html");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.html\"");
                     JRHtmlExporter exporter = new JRHtmlExporter();
                     
                     exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                     exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
                     exporter.exportReport();
             		    byte[] buf=bout.toByteArray();
             		    os.write(buf);
                   //  byte[] buf=bout.getBytes();
             	//	os.write(buf);
             		//os.write(JasperManager.p(jasperPrint)); */
             		 response.setContentType("text/html");
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"pay_bill_process_status.html\"");
             		 PrintWriter out = response.getWriter();
             		 JRHtmlExporter exporter = new JRHtmlExporter();
             		 // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
             		 //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
             		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
             		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
             		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
             		 exporter.exportReport();
             		  out.flush();
             		 out.close();
             		}
             	}
             	catch(Exception e)
             	{
             		e.printStackTrace();
             	}
    }
	  
	}



