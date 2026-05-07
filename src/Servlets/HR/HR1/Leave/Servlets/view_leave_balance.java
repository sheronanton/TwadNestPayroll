package Servlets.HR.HR1.Leave.Servlets;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

import java.util.Calendar;
import java.util.GregorianCalendar;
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


public class view_leave_balance extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";



	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}

	public void doPost(HttpServletRequest request, 
			HttpServletResponse response) throws ServletException, IOException 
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

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
		}
		catch(Exception e) {
			System.out.println("Exception in connection..."+e);
		}   
		try
		{
			HttpSession session=request.getSession(false);
			if(session==null)
			{
				System.out.println(request.getContextPath()+"/index.jsp");
				response.sendRedirect(request.getContextPath()+"/index.jsp");

			}
			System.out.println(session);

		}catch(Exception e)
		{
			System.out.println("Redirect Error :"+e);
		}






		File reportFile=null;


		// String optbase=request.getParameter("type");

		try {


			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/bnk_bran_detail_new.jasper"));
			System.out.println("reportFile"+reportFile);
			System.out.println(reportFile.getAbsolutePath());

			String path = 
				getServletContext().getRealPath("/WEB-INF/ReportSrc") + 
				File.separator;
			System.out.println("path="+path);

			// }
			// reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/RelievalTransferDetails.jasper"));
			if (!reportFile.exists())
				throw new JRRuntimeException("File J not found. The report design must be compiled first.");

			JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());



			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, connection);

			String rtype= request.getParameter("type");
			if (rtype.equalsIgnoreCase("HTML"))   
			{
				response.setContentType("text/html");
				response.setHeader ("Content-Disposition", "attachment;filename=\"Bank_Branch_details.html\"");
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
			else      if (rtype.equalsIgnoreCase("PDF"))   
			{
				byte buf[] = 
					JasperExportManager.exportReportToPdf(jasperPrint);
				response.setContentType("application/pdf");
				response.setContentLength(buf.length);
				// response.setHeader("content-disposition", "inline;filename=OpenActionItems.pdf");
				//response.setContentType("application/force-download");

				response.setHeader ("Content-Disposition", "attachment;filename=\"Bank_Branch_details.pdf\"");
				OutputStream out = response.getOutputStream();
				out.write(buf, 0, buf.length);
				out.close();
			}
			else      if (rtype.equalsIgnoreCase("EXCEL"))   
			{

				response.setContentType("application/vnd.ms-excel");
				response.setHeader ("Content-Disposition", "attachment;filename=\"Bank_Branch_details.xls\"");
				JRXlsExporter exporterXLS = new JRXlsExporter(); 
				exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 

				ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
				exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
				exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
				exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE); 
				exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE); 
				exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
				exporterXLS.exportReport(); 
				byte []bytes;
				bytes = xlsReport.toByteArray();
				ServletOutputStream ouputStream = response.getOutputStream();
				ouputStream.write(bytes, 0, bytes.length);
				ouputStream.flush();
				ouputStream.close();

			}
			else      if (rtype.equalsIgnoreCase("TXT"))   
			{

				response.setContentType("text/plain");
				response.setHeader ("Content-Disposition", "attachment;filename=\"Bank_Branch_details.txt\"");

				JRTextExporter exporter = new JRTextExporter();
				exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
				ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
				exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,txtReport); 
				exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Integer(200));
				exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Integer(50));
				exporter.exportReport(); 

				byte []bytes;
				bytes = txtReport.toByteArray();
				ServletOutputStream ouputStream = response.getOutputStream();
				ouputStream.write(bytes, 0, bytes.length);
				ouputStream.flush();
				ouputStream.close();

			}



			connection.close();


		} catch (Exception ex) {
			String connectMsg = 
				"Could not create the report " + ex.getMessage() + " " + 
				ex.getLocalizedMessage();

			System.out.println(connectMsg);
		}



			}
	public void doGet(HttpServletRequest request, 
			HttpServletResponse response) throws ServletException, IOException 
			{
		Connection connection=null;
		String command=null;
		String xml="";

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

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
		}
		catch(Exception e) {
			System.out.println("Exception in connection..."+e);
		} 

		response.setContentType("text/xml");
		PrintWriter pw=response.getWriter();    
		response.setHeader("Cache-Control","no-cache");


		/**
		 * Session Checking 
		 */
		HttpSession session=request.getSession(false);
		try
		{            
			if(session==null)
			{
				System.out.println(request.getContextPath()+"/index.jsp");
				response.sendRedirect(request.getContextPath()+"/index.jsp");

			}
			System.out.println(session+"hello");

		}catch(Exception e)
		{
			System.out.println("Redirect Error :"+e);
		}
		try{




			String userid=(String)session.getAttribute("UserId");
			System.out.println("session id is:"+userid);



			int empId=0;
			command = request.getParameter("command");      

			String updatedby=(String)session.getAttribute("UserId");
			ResultSet results3=null,rs=null;
			PreparedStatement ps=null;

			long l=System.currentTimeMillis();
			Timestamp ts=new Timestamp(l);
			System.out.println("Enter servlet"+command);

			int offid=0;
			//  command=request.getParameter("command");
			if(command.equalsIgnoreCase("loademp"))
			{
				System.out.println("loademp");
				xml="<response><command>loademp</command>";
				try
				{

					empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
					UserProfile up=null;
					up=(UserProfile)session.getAttribute("UserProfile");
					boolean flag=true;

					ps=connection.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE EMPLOYEE_ID=?");
					ps.setInt(1,empId);
					rs=ps.executeQuery();
					if(!rs.next())
					{
						xml=xml+"<eflag>failure</eflag></response>";
						flag=false;
					}
					else  if(up.getEmployeeId()!=empId)
					{
						int OfficeId=0;
						String  sql="select CONTROLLING_OFFICE_ID from HRM_EMP_CONTROLLING_OFFICE where employee_id=?";
						ps=connection.prepareStatement(sql);
						ps.setInt(1,empId);
						rs=ps.executeQuery();

						if(rs.next()) {
							OfficeId=rs.getInt("CONTROLLING_OFFICE_ID");
						}

						if(OfficeId!=0)
						{
							sql="select OFFICE_ID  from HRM_EMP_CURRENT_POSTING where employee_id=?";
							ps=connection.prepareStatement(sql);
							ps.setInt(1,up.getEmployeeId());
							rs=ps.executeQuery();  
							if(rs.next()) {
								offid=rs.getInt("OFFICE_ID");
								if(offid!=OfficeId)
								{
									System.out.println("Admin Session:"+session.getAttribute("Admin"));
									if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
									{//response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Can not see profile. Because Employee Id "+strEmpId+" is not under your Office!");
										xml=xml+"<eflag>failure1</eflag></response>";
										flag=false;
									}
								}
							}
							else
							{
								// response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Current Posting is not available. Can not see the profile for "+strEmpId+"!");
								xml=xml+"<eflag>failure2</eflag></response>";
								flag=false;
							}

						}
						else{
							//if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
							{
								xml=xml+"<eflag>failure3</eflag></response>";
								flag=false;
							}
						}
					}

					System.out.println("before flag");            
					if(flag)
					{

						{


							ps=connection.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
									"					(select c.employee_id,c.employee_name,c.employee_initial,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" + 
									"					(select a.employee_id,a.employee_name,a.employee_initial,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" + 
									"					(select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where employee_id=? )a\n" + 
									"					left outer join\n" + 
									"					(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" + 
									"					on a.employee_id=b.empid)c\n" + 
									"					left outer join\n" + 
									"					(select office_id as offid,office_name from com_mst_offices)d\n" + 
									"					on c.office_id=d.offid)e\n" + 
									"					left outer join\n" + 
									"					(select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" + 
							"					on f.desig=e.designation_id\n");
							ps.setInt(1,empId);
							rs=ps.executeQuery();
							System.out.println("first sql"); 
							if(rs.next()) {
								xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
								xml=xml+"<date_of_birth>"+rs.getString("dob")+" </date_of_birth>";
								xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
								xml=xml+"<designation>"+rs.getString("designation")+" </designation>";
								xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
								xml=xml+"<eflag>success</eflag>";
							}
							System.out.println("end...>"); 
String sql453="SELECT a.EMPLOYEE_ID, " +
"  a.LEAVE_TYPE_ID        AS LEAVE_TYPE_ID, " +
"  a.BALANCE_UPTO_LIMIT   AS BALANCE_UPTO_LIMIT, " +
"  a.BALANCE_OVER_LIMIT   AS BALANCE_OVER_LIMIT, " +
"  a.AVAILED_SOFAR        AS AVAILED_SOFAR, " +
"  a.REMARKS              AS REMARKS, " +
"  a.MODE_OF_UPDATION     AS MODE_OF_UPDATION, " +
"  b.LEAVE_TYPE_NAME      AS LEAVE_TYPE_NAME, " +
"  coalesce((bs.no_of_days),0) AS to_be_approve " +
"FROM " +
"  (SELECT EMPLOYEE_ID, " +
"    LEAVE_TYPE_ID, " +
"    BALANCE_UPTO_LIMIT, " +
"    BALANCE_OVER_LIMIT, " +
"    AVAILED_SOFAR, " +
"    REMARKS, " +
"    MODE_OF_UPDATION " +
"  FROM HRM_LEAVE_BALANCE_TRN " +
"  WHERE process_flow_id='FR' " +
"  AND employee_id      ='"+empId+"' " +
"  )a " +
"LEFT OUTER JOIN " +
"  (SELECT LEAVE_TYPE_CODE AS lcode, " +
"    LEAVE_TYPE_NAME, " +
"    LIST_ORDER_SEQ " +
"  FROM HRM_LEAVE_TYPES_MST " +
"  )b " +
"ON b.lcode=a.LEAVE_TYPE_ID " +
"LEFT OUTER JOIN " +
"  (SELECT LEAVE_TYPE_ID    AS LEAVE_TYPE_ID , " +
"    coalesce(SUM(NO_OF_DAYS),0) AS no_of_days " +
"  FROM " +
"    (SELECT LEAVE_APPLN_YEAR, " +
"      LEAVE_APPLN_SLNO, " +
"      EMPLOYEE_ID " +
"    FROM HRM_LEAVE_APPLN_MST " +
"    WHERE EMPLOYEE_ID        ='"+empId+"' " +
"    AND LEAVE_APPL_STATUS_ID<>'SAN' " +
"    )a " +
"  LEFT OUTER JOIN ( " +
"    (SELECT LEAVE_APPLN_YEAR, " +
"      LEAVE_APPLN_SLNO, " +
"      LEAVE_TYPE_ID, " +
"      NO_OF_DAYS AS NO_OF_DAYS " +
"    FROM HRM_LEAVE_APPLN_TRN " +
"    WHERE process_flow_id='FR' " +
"    ) " +
"  UNION " +
"    (SELECT LEAVE_APPLN_YEAR, " +
"      LEAVE_APPLN_SLNO, " +
"      LEAVE_TYPE_ID, " +
"      NO_OF_DAYS_EXTN AS NO_OF_DAYS " +
"    FROM HRM_LEAVE_APPLN_EXTN " +
"    WHERE process_flow_id    ='FR' " +
"    AND LEAVE_APPL_STATUS_ID<>'SAN' " +
"    ) )b " +
"  ON a.LEAVE_APPLN_YEAR =b.LEAVE_APPLN_YEAR " +
"  AND a.LEAVE_APPLN_SLNO=b.LEAVE_APPLN_SLNO " +
"  GROUP BY LEAVE_TYPE_ID " +
"  )bs ON a.LEAVE_TYPE_ID =bs.LEAVE_TYPE_ID " +
"ORDER BY b.LIST_ORDER_SEQ"  ;
System.out.println(sql453);
PreparedStatement psnew =connection.prepareStatement(sql453);
rs=psnew.executeQuery();
							//rs=ps.executeQuery(sql453);
							//ps.setInt(1,empId);
							//ps.setInt(2,empId);
						//	System.out.println(empId);
							//rs=ps.executeQuery();
							System.out.println("second sql"); 
							int f=0;
							while(rs.next()) {
								xml=xml+"<LEAVE_TYPE_ID>"+rs.getString("LEAVE_TYPE_NAME")+" </LEAVE_TYPE_ID>";
								xml=xml+"<BALANCE_UPTO_LIMIT>"+rs.getInt("BALANCE_UPTO_LIMIT")+" </BALANCE_UPTO_LIMIT>";
								xml=xml+"<BALANCE_OVER_LIMIT>"+rs.getInt("BALANCE_OVER_LIMIT")+" </BALANCE_OVER_LIMIT>";
								xml=xml+"<AVAILED_SOFAR>"+rs.getInt("AVAILED_SOFAR")+" </AVAILED_SOFAR>";
								xml=xml+"<REMARKS>"+rs.getString("REMARKS")+" </REMARKS>";
								xml=xml+"<to_be_approve>"+rs.getString("to_be_approve")+" </to_be_approve>";
								xml=xml+"<flag>success</flag>";
								f=1;
							}
							if(f==0)
								xml=xml+"<flag>success</flag>";

						}
					}
					xml=xml+"</response>";
					System.out.println("after flag");  
					rs.close();
					ps.close();
				}
				catch(Exception e)
				{
					xml=xml+"<flag>failure</flag></response>";
					System.out.println("Exception---->"+e);
				}

			}
			
			if(command.equalsIgnoreCase("loademp_sess"))
			{
				System.out.println("loademp");
				xml="<response><command>loademp</command>";
				try
				{

					empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
					UserProfile up=null;
					up=(UserProfile)session.getAttribute("UserProfile");


					


							ps=connection.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
									"					(select c.employee_id,c.employee_name,c.employee_initial,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" + 
									"					(select a.employee_id,a.employee_name,a.employee_initial,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" + 
									"					(select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where employee_id=? )a\n" + 
									"					left outer join\n" + 
									"					(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" + 
									"					on a.employee_id=b.empid)c\n" + 
									"					left outer join\n" + 
									"					(select office_id as offid,office_name from com_mst_offices)d\n" + 
									"					on c.office_id=d.offid)e\n" + 
									"					left outer join\n" + 
									"					(select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" + 
							"					on f.desig=e.designation_id\n");
							ps.setInt(1,empId);
							rs=ps.executeQuery();
							System.out.println("first sql"); 
							if(rs.next()) {
								xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
								xml=xml+"<date_of_birth>"+rs.getString("dob")+" </date_of_birth>";
								xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
								xml=xml+"<designation>"+rs.getString("designation")+" </designation>";
								xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
								xml=xml+"<eflag>success</eflag>";
							}
							System.out.println("end...>"); 

							String sql453="SELECT a.EMPLOYEE_ID, " +
							"  a.LEAVE_TYPE_ID        AS LEAVE_TYPE_ID, " +
							"  a.BALANCE_UPTO_LIMIT   AS BALANCE_UPTO_LIMIT, " +
							"  a.BALANCE_OVER_LIMIT   AS BALANCE_OVER_LIMIT, " +
							"  a.AVAILED_SOFAR        AS AVAILED_SOFAR, " +
							"  a.REMARKS              AS REMARKS, " +
							"  a.MODE_OF_UPDATION     AS MODE_OF_UPDATION, " +
							"  b.LEAVE_TYPE_NAME      AS LEAVE_TYPE_NAME, " +
							"  coalesce((bs.no_of_days),0) AS to_be_approve " +
							"FROM " +
							"  (SELECT EMPLOYEE_ID, " +
							"    LEAVE_TYPE_ID, " +
							"    BALANCE_UPTO_LIMIT, " +
							"    BALANCE_OVER_LIMIT, " +
							"    AVAILED_SOFAR, " +
							"    REMARKS, " +
							"    MODE_OF_UPDATION " +
							"  FROM HRM_LEAVE_BALANCE_TRN " +
							"  WHERE process_flow_id='FR' " +
							"  AND employee_id      ='"+empId+"' " +
							"  )a " +
							"LEFT OUTER JOIN " +
							"  (SELECT LEAVE_TYPE_CODE AS lcode, " +
							"    LEAVE_TYPE_NAME, " +
							"    LIST_ORDER_SEQ " +
							"  FROM HRM_LEAVE_TYPES_MST " +
							"  )b " +
							"ON b.lcode=a.LEAVE_TYPE_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT LEAVE_TYPE_ID    AS LEAVE_TYPE_ID , " +
							"    coalesce(SUM(NO_OF_DAYS),0) AS no_of_days " +
							"  FROM " +
							"    (SELECT LEAVE_APPLN_YEAR, " +
							"      LEAVE_APPLN_SLNO, " +
							"      EMPLOYEE_ID " +
							"    FROM HRM_LEAVE_APPLN_MST " +
							"    WHERE EMPLOYEE_ID        ='"+empId+"' " +
							"    AND LEAVE_APPL_STATUS_ID<>'SAN' " +
							"    )a " +
							"  LEFT OUTER JOIN ( " +
							"    (SELECT LEAVE_APPLN_YEAR, " +
							"      LEAVE_APPLN_SLNO, " +
							"      LEAVE_TYPE_ID, " +
							"      NO_OF_DAYS AS NO_OF_DAYS " +
							"    FROM HRM_LEAVE_APPLN_TRN " +
							"    WHERE process_flow_id='FR' " +
							"    ) " +
							"  UNION " +
							"    (SELECT LEAVE_APPLN_YEAR, " +
							"      LEAVE_APPLN_SLNO, " +
							"      LEAVE_TYPE_ID, " +
							"      NO_OF_DAYS_EXTN AS NO_OF_DAYS " +
							"    FROM HRM_LEAVE_APPLN_EXTN " +
							"    WHERE process_flow_id    ='FR' " +
							"    AND LEAVE_APPL_STATUS_ID<>'SAN' " +
							"    ) )b " +
							"  ON a.LEAVE_APPLN_YEAR =b.LEAVE_APPLN_YEAR " +
							"  AND a.LEAVE_APPLN_SLNO=b.LEAVE_APPLN_SLNO " +
							"  GROUP BY LEAVE_TYPE_ID " +
							"  )bs ON a.LEAVE_TYPE_ID =bs.LEAVE_TYPE_ID " +
							"ORDER BY b.LIST_ORDER_SEQ"  ;
							System.out.println(sql453);
							PreparedStatement psnew =connection.prepareStatement(sql453);
							rs=psnew.executeQuery();
							//ps.setInt(1,empId);
							//System.out.println(empId);
							//rs=ps.executeQuery();
							System.out.println("second sql"); 
							int f=0;
							while(rs.next()) {
								xml=xml+"<LEAVE_TYPE_ID>"+rs.getString("LEAVE_TYPE_NAME")+" </LEAVE_TYPE_ID>";
								xml=xml+"<BALANCE_UPTO_LIMIT>"+rs.getInt("BALANCE_UPTO_LIMIT")+" </BALANCE_UPTO_LIMIT>";
								xml=xml+"<BALANCE_OVER_LIMIT>"+rs.getInt("BALANCE_OVER_LIMIT")+" </BALANCE_OVER_LIMIT>";
								xml=xml+"<AVAILED_SOFAR>"+rs.getInt("AVAILED_SOFAR")+" </AVAILED_SOFAR>";
								xml=xml+"<REMARKS>"+rs.getString("REMARKS")+" </REMARKS>";
								xml=xml+"<to_be_approve>"+rs.getString("to_be_approve")+" </to_be_approve>";
								xml=xml+"<flag>success</flag>";
								f=1;
							}
							if(f==0)
								xml=xml+"<flag>success</flag>";

						
					
					xml=xml+"</response>";
					System.out.println("after flag");  
					rs.close();
					ps.close();
				}
				catch(Exception e)
				{
					xml=xml+"<flag>failure</flag></response>";
					System.out.println("Exception---->"+e);
				}

			}

		}
		catch(Exception e)
		{
			System.out.print("e"+e);
		}
		pw.println(xml);
		System.out.println("xml"+xml);

			}

}
