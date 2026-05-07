package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.*;
import java.util.*;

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

public class view_impound_interest_serv extends HttpServlet{
	   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/html; charset=windows-1252";
		    public void init(ServletConfig config) throws ServletException {
		    super.init(config);
		    }
		    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
		    {
		    	 Connection connection = null;
		         ResultSet result1;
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
//		             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" + strsid.trim();
		             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
		             Class.forName(strDriver.trim());
		             connection = DriverManager.getConnection(ConnectionString, strdbusername.trim(), strdbpassword.trim());
		         } catch (Exception ex) {
		             String connectMsg = "Could not create the connection" + ex.getMessage() + " " + ex.getLocalizedMessage();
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
		                 ResultSet rs=null;
		                 PreparedStatement ps=null;
		                  String gpf_no="",gpf_no2="";
		                  String emp_name="",opening_balance="",financial_year="",year1="",year2=""; 
		                  String total_interest="",design="",rate=""; 
		                  float rate1=8;
		                 String int_date=null;DateFormat formatter ; 
	 	                 Date date = new Date() ;   
	 	                 Date lastfindate = new Date() ;  
		                 try	                 
		                 {  
		                   gpf_no=request.getParameter("txtEmpId1");
		                   gpf_no2=request.getParameter("txtEmpId2");
		                  // emp_name=request.getParameter("emp_name"); 
                          // opening_balance=request.getParameter("close_bal"); 
 	                	   financial_year= request.getParameter("fin_year"); 
 	                	   //missing_int=request.getParameter("part_interest");
 	                	  // total_interest=request.getParameter("total_interest");
 	                	   // round_missing_int=request.getParameter("rounded_missing");
 	                	  // design=request.getParameter("design");
 	                	  // rate=request.getParameter("rate");
 	                	   ps=connection.prepareStatement("select INTEREST_RATE from HRM_GPF_MST_INT_RATE where FINANCIAL_YEAR=?");
 	                       ps.setString(1,financial_year);
 	                       rs=ps.executeQuery();
 	                       if(rs.next())
 	                       {
 	                    	  rate1=rs.getFloat("INTEREST_RATE");
 	                       }
 	                      
// 	                      System.out.println("date = "+date);
 	                         formatter = new SimpleDateFormat("dd-MMM-yyyy");
                          date = (Date)formatter.parse("31-Mar-2008");   
                      //    date.setMonth(2);
                        //  date.setDate(31);
                      //    date.setYear(Integer.parseInt(year2)-1900);
//                         int_date = formatter.format(date);
 	                	     if(financial_year.length()>8){
 	                	    	 year1=financial_year.substring(0,4);
 	                	    	 year2=financial_year.substring(5,financial_year.length());
 	                	    	System.out.println("Year1= "+year1);
 	                	    	System.out.println("Year2= "+year2);
 	                	    	date.setMonth(2);
      	 	                	date.setDate(31);
 	 	                		date.setYear(Integer.parseInt(year2)-1900);
 	 	                		date = (Date)formatter.parse("31-Mar-"+year2);  
 	                	     }
 	                	     
 	                	    int_date = formatter.format(date);
// 	                	     if(lastfindate.before(date)){
// 	                	    	int_date = formatter.format(lastfindate);
// 	                	     }
// 	                	     else{
// 	                	    	int_date = formatter.format(date);
// 	                	     }
		                 }	 		                	 
		                 catch(Exception e) {
		                     System.out.println("Exception in assigning..."+e);
		                 }
		               
		                 System.out.println("int_date= "+int_date+ " gpfno ="+gpf_no+" gpfno2= "+gpf_no2+" year1= "+year1+" year2 "+year2+" rate1 "+rate1+" ");
		               File reportFile=null;
		               try {
		                   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/view_impound_full_interest.jasper"));
		                   String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/")+File.separator;
		                if (!reportFile.exists())
		               throw new JRRuntimeException("File J not found. The report design must be compiled first.");      
		               JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		               Map map=new HashMap();
			              map.put("gpfno",gpf_no);
			              map.put("gpfno2",gpf_no2);
			              map.put("financial_year",financial_year);		              
			              map.put("name",emp_name);
			            //  map.put("opening_balance",opening_balance);
			              map.put("year1",year1);
			              map.put("year2",year2);
			           //   map.put("design",design);
			            //  map.put("total",total_interest);
			              map.put("SUBREPORT_DIR",path);
			              map.put("interest",rate1);
			              map.put("intdate", int_date);         
		              JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
		               String rtype= request.getParameter("cmbReportType");
		               if (rtype.equalsIgnoreCase("HTML"))   
		               {
		                           response.setContentType("text/html");
		                           response.setHeader ("Content-Disposition", "attachment;filename=\"Regular_interest_view.html\"");
		                           PrintWriter out = response.getWriter();
		                           JRHtmlExporter exporter = new JRHtmlExporter();
		                           exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		                           exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		                           exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
		                           exporter.exportReport();
		                            out.flush();
		                           out.close();
		               }
		               else if (rtype.equalsIgnoreCase("PDF"))   
		               {
		                           byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
		                           response.setContentType("application/pdf");
		                           response.setContentLength(buf.length);                     
		                           response.setHeader ("Content-Disposition", "attachment;filename=\"Regular_interest_view.pdf\"");
		                           OutputStream out = response.getOutputStream();
		                           out.write(buf, 0, buf.length);
		                           out.close();
		               }
		               else if (rtype.equalsIgnoreCase("EXCEL"))   
		               {
		                        response.setContentType("application/vnd.ms-excel");
		                        response.setHeader ("Content-Disposition", "attachment;filename=\"Regular_interest_view.xls\"");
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
		               else if (rtype.equalsIgnoreCase("TXT"))   
		               {
	                       response.setContentType("text/plain");
		                   response.setHeader ("Content-Disposition", "attachment;filename=\"Regular_interest_view.txt\"");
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
		               } catch (Exception ex) {
		               String connectMsg = "Could not create the report " + ex.getMessage() + " " + ex.getLocalizedMessage();
		               System.out.println(connectMsg);
		               }
		          }
		          }

