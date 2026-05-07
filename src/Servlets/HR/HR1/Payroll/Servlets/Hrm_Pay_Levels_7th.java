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
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

public class Hrm_Pay_Levels_7th extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }

      
 
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
 {
		Connection connection = null;
        PreparedStatement ps=null;
		ResultSet res = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");
//
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();

			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			if (strCommand.equalsIgnoreCase("Get")) {
				xml = "Database Service not Available";
			} else {
				xml = "<response><status>success</status><value>databaseError</value></response>";
			}
			pw.write(xml);
			pw.flush();
			pw.close();
			return;
		}

	

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		if (strCommand.equalsIgnoreCase("Add")) {
			xml="";
			xml+="<response><command>Add</command>";
			try {
				String sqls="";
				int payLevelId=0;
				int payLevelMin=0;
				int payLevelMax=0;
				int exGradePay=0;
				String postGroup=null;
				String payBand=null;
				
				payLevelId   =Integer.parseInt(request.getParameter("payLevelId"));
				payLevelMin  =Integer.parseInt(request.getParameter("payLevelMin"));
				payLevelMax  =Integer.parseInt(request.getParameter("payLevelMax"));
				exGradePay   =Integer.parseInt(request.getParameter("exGradePay"));
				payBand      =request.getParameter("payBand");
				postGroup      =request.getParameter("postGroup");
				
				sqls="INSERT " +
						"INTO HRM_PAY_LEVELS_7TH " +
						"  ( " +
						"    PAY_LEVEL_ID, " +
						"    PAY_LEVEL_MINIMUM, " +
						"    PAY_LEVEL_MAXIMUM, " +
						"    GRADE_PAY, " +
						"    PAY_BAND_ID,POST_GROUP,PROCESS_FLOW_ID " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?,'CR' " +
						"  )";
				    ps=connection.prepareStatement(sqls);
				    ps.setInt(1, payLevelId);
				    ps.setInt(2, payLevelMin);
				    ps.setInt(3, payLevelMax);
				    ps.setInt(4, exGradePay);
				    ps.setString(5, payBand);
				    ps.setString(6, postGroup);
				    ps.executeUpdate();
				    		
				    xml=xml+"<flag>success</flag></response>";
				
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
			
		}
		else if(strCommand.equalsIgnoreCase("Update")){
			xml=xml+"<response><command>Update</command>";
			try{
				int payLevelId=0;
				int payLevelMin=0;
				int payLevelMax=0;
				int exGradePay=0;
				String postGroup=null;
				String payBand=null;
				
				payLevelId   =Integer.parseInt(request.getParameter("payLevelId"));
				payLevelMin  =Integer.parseInt(request.getParameter("payLevelMin"));
				payLevelMax  =Integer.parseInt(request.getParameter("payLevelMax"));
				exGradePay   =Integer.parseInt(request.getParameter("exGradePay"));
				payBand      =request.getParameter("payBand");
				postGroup      =request.getParameter("postGroup");
				sql="UPDATE HRM_PAY_LEVELS_7TH " +
						" SET PAY_LEVEL_MINIMUM =?, " +
						"  PAY_LEVEL_MAXIMUM    =?, " +
						"  GRADE_PAY         =?, " +
						"  PAY_BAND_ID          =?, " +
						" POST_GROUP             =?, " +
						" PROCESS_FLOW_ID             ='MD' " +
						" WHERE PAY_LEVEL_ID    = ?";
				  ps=connection.prepareStatement(sql);
				  ps.setInt(1, payLevelMin);
				  ps.setInt(2, payLevelMax);
				  ps.setInt(3, exGradePay);
				  ps.setString(4, payBand);
				  ps.setString(5, postGroup);
				  ps.setInt(6, payLevelId);
				  ps.executeUpdate();
				  xml=xml+"<flag>success</flag></response>";
			}
			catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
			
		}else if(strCommand.equalsIgnoreCase("Validate")){
			xml=xml+"<response><command>Validate</command>";
			try{
				int payLevelId=0;
				int payLevelMin=0;
				int payLevelMax=0;
				int exGradePay=0;
				String postGroup=null;
				String payBand=null;
				
				payLevelId   =Integer.parseInt(request.getParameter("payLevelId"));
				payLevelMin  =Integer.parseInt(request.getParameter("payLevelMin"));
				payLevelMax  =Integer.parseInt(request.getParameter("payLevelMax"));
				exGradePay   =Integer.parseInt(request.getParameter("exGradePay"));
				payBand      =request.getParameter("payBand");
				postGroup      =request.getParameter("postGroup");
				sql="UPDATE HRM_PAY_LEVELS_7TH " +
						" SET PAY_LEVEL_MINIMUM =?, " +
						"  PAY_LEVEL_MAXIMUM    =?, " +
						"  GRADE_PAY         =?, " +
						"  PAY_BAND_ID          =?, " +
						" POST_GROUP             =?, " +
						" PROCESS_FLOW_ID             ='FR' " +
						" WHERE PAY_LEVEL_ID    = ?";
				  ps=connection.prepareStatement(sql);
				  ps.setInt(1, payLevelMin);
				  ps.setInt(2, payLevelMax);
				  ps.setInt(3, exGradePay);
				  ps.setString(4, payBand);
				  ps.setString(5, postGroup);
				  ps.setInt(6, payLevelId);
				  ps.executeUpdate();
				  xml=xml+"<flag>success</flag></response>";
			}
			catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
			
		}
		else if(strCommand.equalsIgnoreCase("Delete")){
		    	xml=xml+"<response><command>Delete</command>";
		    	try{
		    		int payLevelId=0;
		    		payLevelId   =Integer.parseInt(request.getParameter("payLevelId"));
		    		 sql="DELETE FROM HRM_PAY_LEVELS_7TH WHERE PAY_LEVEL_ID = ?";
		    		ps=connection.prepareStatement(sql);
		    		ps.setInt(1, payLevelId);
		    		ps.executeUpdate();
		    		xml=xml+"<flag>success</flag></response>";	
		    	}
		    	catch(Exception e){
		    		System.out.println("Erros is----->"+e);
		    		xml=xml+"<flag>failure</flag></response>";
		    	}
		    	
		    }
		else if(strCommand.equalsIgnoreCase("getPayLevelDet")){
			xml=xml+"<response><command>getPayLevelDet</command>";
			try{
				sql="SELECT A.PAY_LEVEL_ID, " +
						"  PAY_LEVEL_MINIMUM, " +
					"  PAY_LEVEL_MAXIMUM, " +
					"  GRADE_PAY, " +
					"  PAY_BAND_ID, " +
					"  pay_deatils,POST_GROUP,PROCESS_FLOW_ID " +
					"FROM " +
					"  (SELECT PAY_LEVEL_ID, " +
					"    PAY_LEVEL_MINIMUM, " +
					"    PAY_LEVEL_MAXIMUM, " +
					"    GRADE_PAY, " +
					"    PAY_BAND_ID,POST_GROUP,PROCESS_FLOW_ID " +
					"  FROM HRM_PAY_LEVELS_7TH " +
					"  )A " +
					"LEFT OUTER JOIN " +
					"  (SELECT pay_band_code, " +
					"    start_basic " +
					"    || '-' " +
					"    || end_basic AS pay_deatils " +
					"  FROM hrm_pay_band_mst " +
					"  )B " +
					"ON A.PAY_BAND_ID=B.pay_band_code order by PAY_LEVEL_ID";

				ps=connection.prepareStatement(sql);
				res=ps.executeQuery();
				while(res.next()){
					xml=xml+"<count><PAY_LEVEL_ID>"+res.getInt("PAY_LEVEL_ID")+"</PAY_LEVEL_ID>";	
					xml=xml+"<PAY_LEVEL_MINIMUM>"+res.getInt("PAY_LEVEL_MINIMUM")+"</PAY_LEVEL_MINIMUM>";	
					xml=xml+"<PAY_LEVEL_MAXIMUM>"+res.getInt("PAY_LEVEL_MAXIMUM")+"</PAY_LEVEL_MAXIMUM>";	
					xml=xml+"<GRADE_PAY>"+res.getInt("GRADE_PAY")+"</GRADE_PAY>";
					xml=xml+"<pay_deatils>"+res.getString("pay_deatils")+"</pay_deatils>";	
					xml=xml+"<PAY_GROUP>"+res.getString("POST_GROUP")+"</PAY_GROUP>";	
					xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";	
					xml=xml+"<PAY_BAND_ID>"+res.getString("PAY_BAND_ID")+"</PAY_BAND_ID></count>";	
				}
				xml=xml+"<flag>success</flag></response>";
			}
			catch (Exception e) {
				xml = "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
		}
		

		System.out.println(xml);
		pw.write(xml);
		pw.flush();
		pw.close();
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
         catch(Exception e) {
             System.out.println("Exception in connection..."+e);
         }   
         try {
         File reportFile=null;
         Map map=new HashMap();
         String rtype= request.getParameter("reportType");
         reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_level_7th.jasper"));
         JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
         JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);  
         if (rtype.equalsIgnoreCase("PDF"))   
         {           	  
        	  byte buf[] =
                    	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                    response.setContentType("application/pdf");
                    response.setContentLength(buf.length);
                    response.setHeader ("Content-Disposition", "attachment;filename=\"PayLevel.pdf\"");
                    OutputStream out = response.getOutputStream();
                    out.write(buf, 0, buf.length);
                    out.close();
         }
    }catch(Exception e) {
        System.out.println("Exception in assigning..."+e);
    }
    } 
}
