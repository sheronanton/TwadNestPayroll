package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import java.sql.SQLException;

import javax.servlet.*;
import javax.servlet.http.*;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;

public class Hrm_pay_event_types_mst_serv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    Connection connection=null;
    Statement statement=null;         
    ResultSet results3=null;
    PreparedStatement ps=null;
   
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    try{
            ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                        String ConnectionString="";
                       
                        String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
                        String strdsn=rs.getString("Config.DSN");
                        String strhostname=rs.getString("Config.HOST_NAME");
                        String strportno=rs.getString("Config.PORT_NUMBER");
                        String strsid=rs.getString("Config.SID");
                        String strdbusername=rs.getString("Config.USER_NAME");
                        String strdbpassword=rs.getString("Config.PASSWORD");
                          
//                        ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                        ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                         Class.forName(strDriver.trim());
                         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                    

               
          }
         catch(Exception e)
         {
            System.out.println("Exception in openeing connection:"+e);
         }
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
//			+ strportno.trim() + ":" + strsid.trim();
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
		int val1=0;
		String event_code,event_desc,event_short_desc;

		response.setContentType("text/xml");
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		System.out.println("java java");
		String command = request.getParameter("command");
		System.out.println("get command"+command+"after");
		
		
		if (command.equalsIgnoreCase("get")) 
		{

			xml = "<response><command>get</command>";
			try 
			{
				String sql="select EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,PROCESS_FLOW_ID from HRM_PAY_EVENT_TYPES_MST order by EVENT_CODE";
				System.out.println(sql);
				ps = con.prepareStatement(sql);
				
				xml = xml + "<flag>success</flag>";
				rs=ps.executeQuery();

				while (rs.next()) 
				{

					xml = xml + "<EVENT_CODE>"+ rs.getInt("EVENT_CODE")+ "</EVENT_CODE>";
					xml = xml + "<EVENT_DESC>"+ rs.getString("EVENT_DESC")+ "</EVENT_DESC>";
					xml = xml + "<EVENT_SHORT_DESC>"+ rs.getString("EVENT_SHORT_DESC")+ "</EVENT_SHORT_DESC>";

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
			System.out.println(xml);
		}

		else if (command.equalsIgnoreCase("Add")) 
		{

			event_desc = request.getParameter("event_desc"); 
			event_short_desc = request.getParameter("event_short_desc");
			HttpSession session = request.getSession(false);
			String updatedby = (String) session.getAttribute("UserId");

			xml = "<response><command>Add</command>";

			int val = 0;

			try 
			{

             	pss = con.prepareStatement("select max(EVENT_CODE) from HRM_PAY_EVENT_TYPES_MST ");
				rss = pss.executeQuery();
				while (rss.next()) 
				{
					val1 = (rss.getInt(1))+1;
				}

					String mysql="insert into HRM_PAY_EVENT_TYPES_MST(EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID) VALUES('"+val1+"','"+ event_desc+ "','"+ event_short_desc+ "','"+updatedby+"',clock_timestamp(),'CR')";
					//System.out.println(mysql);
					ps = con.prepareStatement(mysql);
					ps.executeUpdate();
					ps = con.prepareStatement("select EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,PROCESS_FLOW_ID from HRM_PAY_EVENT_TYPES_MST order by EVENT_CODE");
					rs = ps.executeQuery();

					xml = xml + "<flag>success</flag>";

					while (rs.next()) 
					{

						xml = xml + "<EVENT_CODE>"+ rs.getString("EVENT_CODE")+ "</EVENT_CODE>";
						xml = xml + "<EVENT_DESC>"+ rs.getString("EVENT_DESC")+ "</EVENT_DESC>";
						xml = xml + "<EVENT_SHORT_DESC>"+ rs.getString("EVENT_SHORT_DESC")+ "</EVENT_SHORT_DESC>";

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
		else if (command.equalsIgnoreCase("Update")) 
		{
			event_code = request.getParameter("event_code"); 
			event_desc = request.getParameter("event_desc"); 
			event_short_desc = request.getParameter("event_short_desc");

			xml = "<response><command>Update</command>";
			try 
			{

				HttpSession session = request.getSession(false);
				String updatedby = (String) session.getAttribute("UserId");
				ps = con.prepareStatement("update HRM_PAY_EVENT_TYPES_MST set EVENT_DESC=?,EVENT_SHORT_DESC=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='MD' where EVENT_CODE=?");
				ps.setString(1, event_desc);
				ps.setString(2, event_short_desc);
				ps.setString(3, updatedby);
				ps.setString(4, event_code);
				ps.executeUpdate();
				ps = con.prepareStatement("select EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,PROCESS_FLOW_ID from HRM_PAY_EVENT_TYPES_MST order by EVENT_CODE");
				rs = ps.executeQuery();
				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{

					xml = xml + "<EVENT_CODE>"+ rs.getString("EVENT_CODE")+ "</EVENT_CODE>";
					xml = xml + "<EVENT_DESC>"+ rs.getString("EVENT_DESC")+ "</EVENT_DESC>";
					xml = xml + "<EVENT_SHORT_DESC>"+ rs.getString("EVENT_SHORT_DESC")+ "</EVENT_SHORT_DESC>";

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

				event_code = request.getParameter("event_code"); 

				ps = con.prepareStatement("delete from HRM_PAY_EVENT_TYPES_MST where EVENT_CODE=?");
				ps.setString(1,event_code);
				ps.executeUpdate();
				ps = con.prepareStatement("select EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,PROCESS_FLOW_ID from HRM_PAY_EVENT_TYPES_MST order by EVENT_CODE");
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{

					xml = xml + "<EVENT_CODE>"+ rs.getString("EVENT_CODE")+ "</EVENT_CODE>";
					xml = xml + "<EVENT_DESC>"+ rs.getString("EVENT_DESC")+ "</EVENT_DESC>";
					xml = xml + "<EVENT_SHORT_DESC>"+ rs.getString("EVENT_SHORT_DESC")+ "</EVENT_SHORT_DESC>";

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
				event_code = request.getParameter("event_code"); 
				event_desc = request.getParameter("event_desc"); 
				event_short_desc = request.getParameter("event_short_desc");
				
				HttpSession session = request.getSession(false);
				String updatedby = (String) session.getAttribute("UserId");
				String sql="update HRM_PAY_EVENT_TYPES_MST set EVENT_DESC=?,EVENT_SHORT_DESC=?,UPDATED_BY_USER_ID=?,updated_date=clock_timestamp(),PROCESS_FLOW_ID='FR' where EVENT_CODE=?";
				
				System.out.println("validate:"+sql);
				ps = con.prepareStatement(sql);
				ps.setString(1, event_desc);
				ps.setString(2, event_short_desc);
				ps.setString(3, updatedby);
				ps.setString(4, event_code);
				ps.executeUpdate();
				ps = con.prepareStatement("select EVENT_CODE,EVENT_DESC,EVENT_SHORT_DESC,PROCESS_FLOW_ID from HRM_PAY_EVENT_TYPES_MST order by EVENT_CODE");
				rs = ps.executeQuery();
				xml = xml + "<flag>success</flag>";

				while (rs.next()) 
				{
					xml = xml + "<EVENT_CODE>"+ rs.getString("EVENT_CODE")+ "</EVENT_CODE>";
					xml = xml + "<EVENT_DESC>"+ rs.getString("EVENT_DESC")+ "</EVENT_DESC>";
					xml = xml + "<EVENT_SHORT_DESC>"+ rs.getString("EVENT_SHORT_DESC")+ "</EVENT_SHORT_DESC>";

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
//            ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
            		MyQry="SELECT EVENT_CODE, " +
        			"  EVENT_DESC, " +
        			"  EVENT_SHORT_DESC " +
        			"FROM HRM_PAY_EVENT_TYPES_MST " +
        			"ORDER BY EVENT_CODE";
            		
            		s=request.getRealPath("/WEB-INF/ReportSrc/Pay_Event_Types.jrxml");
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
            	response.setHeader ("Content-Disposition", "attachment;filename=\"event_master_types.pdf\"");
            	os.write(JasperManager.printReportToPdf(jasperPrint));
            	os.close();
            	}
            	else if(output.equalsIgnoreCase("excel"))
            	{
            		response.setContentType("application/vnd.ms-excel");
            		response.setHeader ("Content-Disposition", "attachment;filename=\"event_master_types.xls\"");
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
            		 response.setHeader ("Content-Disposition", "attachment;filename=\"event_master_types.html\"");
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