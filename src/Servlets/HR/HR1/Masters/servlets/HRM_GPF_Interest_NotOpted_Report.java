package Servlets.HR.HR1.Masters.servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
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

public class HRM_GPF_Interest_NotOpted_Report extends HttpServlet{
	   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = 
		    "text/html; charset=windows-1252";
		    
		    public void init(ServletConfig config) throws ServletException {
		    super.init(config);
		    }

		    public void doGet(HttpServletRequest request,
		                   HttpServletResponse response) throws ServletException, 
		                                                        IOException 
		    {
		    	
		    	 Connection connection = null;
		         ResultSet result1;
		         Map map=null;
		         try {


		             ResourceBundle rs = ResourceBundle.getBundle("Servlets.Security.servlets.Config");
		             String ConnectionString = "";

		             String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
		             String strdsn = rs.getString("Config.DSN");
		             String strhostname = rs.getString("Config.HOST_NAME");
		             String strportno = rs.getString("Config.PORT_NUMBER");
		             String strsid = rs.getString("Config.SID");
		             String strdbusername = rs.getString("Config.USER_NAME");
		             String strdbpassword = rs.getString("Config.PASSWORD");

//		             ConnectionString = 
//		                     strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + 
//		                     ":" + strsid.trim();
		             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

		             Class.forName(strDriver.trim());
		             connection = 
		                     DriverManager.getConnection(ConnectionString, strdbusername.trim(), 
		                                                 strdbpassword.trim());
		         } catch (Exception ex) {
		             String connectMsg = 
		                 "Could not create the connection" + ex.getMessage() + " " + 
		                 ex.getLocalizedMessage();
		             System.out.println(connectMsg);
		         }
		     response.setContentType(CONTENT_TYPE);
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
		                 try{
		                	 String fin_year= request.getParameter("fin_year");     
		             //  File  reportFile = new File(getServletContext().getRealPath("/Reports/HRM_GPF_Interest_NotOpted_Report.jasper"));
		                // System.out.println("reportFile"+ reportFile);
		               //  JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		                 String query1="select designation,OFFICE_NAME,EMPLOYEE_NAME1 as EMPLOYEE_NAME,EMPLOYEE_ID,DATE_OF_REQUEST,FIN_YEAR " +
		                 		"from (select designation,OFFICE_NAME,EMPLOYEE_NAME1,EMPLOYEE_ID from " +
		                 		"(select designation,OFFICE_NAME,EMPLOYEE_ID from (select OFFICE_ID," +
		                 		"designation,EMPLOYEE_ID from (select DESIGNATION_ID,OFFICE_ID," +
		                 		"EMPLOYEE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID in " +
		                 		"(select GPF_NO from HRM_GPF_INTEREST_NOT_OPTED where FIN_YEAR='"+fin_year+"') " +
		                 		"and EMPLOYEE_STATUS_ID not in ('SAN','DTH','VRS','DIS')) a left outer join" +
		                 		" ( select DESIGNATION_ID as id1, designation from hrm_mst_designations) b on " +
		                 		"a.DESIGNATION_ID=b.id1) c left outer join (select OFFICE_ID,OFFICE_NAME  " +
		                 		"from COM_MST_OFFICES) d on c.OFFICE_ID=d.OFFICE_ID ) e left outer join (select " +
		                 		"EMPLOYEE_ID as EMPLOYEE_ID1,EMPLOYEE_NAME ||'.'||EMPLOYEE_INITIAL as EMPLOYEE_NAME1 from " +
		                 		"HRM_MST_EMPLOYEES) f on e.EMPLOYEE_ID=f.EMPLOYEE_ID1) g left outer join (select GPF_NO," +
		                 		"DATE_OF_REQUEST,FIN_YEAR from HRM_GPF_INTEREST_NOT_OPTED where FIN_YEAR='"+fin_year+"') h on " +
		                 		"g.EMPLOYEE_ID=h.GPF_NO";
		                 
		                 System.out.println("query----------------"+query1);
		                 map = new HashMap();
		              
		                 map.put("query",query1);
		                 map.put("title","GPF INTEREST NOT OPTED DETAILS");
		                System.out.println("--------------------------");
		                String s=	request.getRealPath("/Reports/HRM_GPF_Interest_NotOpted_Report.jrxml");
				    	System.out.println("The Servlet Path---> "+s);
				    	System.out.println("Before");
				    	System.out.println(query1);
				    	try {
							JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
							JRDesignQuery query=new JRDesignQuery();
							query.setText(query1);
							jasperDesign.setQuery(query);
							
							JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
							
							//
							JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
							
							//ByteOutputStream bout=new ByteOutputStream();
						        
							//response.setContentType("application/vnd.ms-excel");
							String output=request.getParameter("cmbReportType");
							if(output.equalsIgnoreCase("PDF"))
							{
								OutputStream os=response.getOutputStream();
							response.setContentType("application/pdf");
							response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_GPF_Interest_NotOpted_Report.pdf\"");
							os.write(JasperManager.printReportToPdf(jasperPrint));
							}
							else if(output.equalsIgnoreCase("EXCEL"))
							{
								response.setContentType("application/vnd.ms-excel");
								response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_GPF_Interest_NotOpted_Report.xls\"");
								OutputStream os=response.getOutputStream();
								ByteArrayOutputStream bout=new ByteArrayOutputStream();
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
									//byte[] buf=bout.getBytes();
									//os.write(buf);
								}
							else if(output.equalsIgnoreCase("HTML"))
							{
								response.setContentType("text/html");
			                    response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_GPF_Interest_NotOpted_Report.html\"");
			                     PrintWriter out1 = response.getWriter();
			                    JRHtmlExporter exporter = new JRHtmlExporter();
			                    // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
			                    //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
			                    //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
			                    //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
			                    exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
			                    exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
			                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out1);
			                    exporter.exportReport();
			                     out1.flush();
			                    out1.close();
						}
		                 
		                 }
		  catch (Exception e) {
			e.printStackTrace();
		}
		    
		    }              
		    catch (Exception e) {
				e.printStackTrace();
			}             
		    }
}
		   
		    	
	    