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

public class view_partial_interest_serv extends HttpServlet{
	   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = 
		    "text/html; charset=windows-1252";
		    
		    public void init(ServletConfig config) throws ServletException {
		    super.init(config);
		    }

		    public void doPost(HttpServletRequest request,
		                   HttpServletResponse response) throws ServletException, 
		                                                        IOException 
		    {
		    	
		    	 Connection connection = null;
		         ResultSet result1;
		      //   Map map=null;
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
		                 ResultSet rs=null;
		                 PreparedStatement ps=null;
		                  String gpf_no="";
		                  String emp_name="",opening_balance="",financial_year="",year1="",year2=""; 
		                  String total="",total_missing_int="",round_missing_int=""; 
		                  String total_partial_int="",round_total_partial_int="",rate="";  
		                  String excess_total_int="",round_excess_total="";
		                  Connection con=null;
		                  String int_date=null;DateFormat formatter ; 
	 	                     Date date = null ;  
	 	                    Date lastfindate = new Date() ;  
	 	                    
		                 try	                 
		                 {  
		                	 gpf_no=request.getParameter("gpf_no");
		                	 emp_name=request.getParameter("emp_name"); 
                             opening_balance=request.getParameter("close_bal"); 
 	                	     financial_year= request.getParameter("fin_year"); 
 	                	     //missing_int=request.getParameter("part_interest");
 	                	     total_missing_int=request.getParameter("total_missing");
 	                	     round_missing_int=request.getParameter("rounded_missing");
 	                	     total_partial_int=request.getParameter("tot_interest");
 	                	     round_total_partial_int=request.getParameter("round_interest");
 	                	     rate=request.getParameter("rate");
 	                	     excess_total_int=request.getParameter("tot_excess");
 	                	     round_excess_total=request.getParameter("roundtotal_excess");
 	                	   ps=connection.prepareStatement("select INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST where gpf_no=?");
 	                       ps.setInt(1,Integer.parseInt(gpf_no));
 	                       rs=ps.executeQuery();
 	                       if(rs.next())
 	                       {
 	                    	  date=rs.getDate("INT_TOBE_CALC_DATE");
 	                       }
 	                      System.out.println("date = "+date);
 	                              formatter = new SimpleDateFormat("dd-MMM-yyyy");
 	                          //date = (Date)formatter.parse("11-June-07");    
 	                             int_date = formatter.format(date);
 	                	     if(financial_year.length()>8){
 	                	    	 year1=financial_year.substring(0,4);
 	                	    	 year2=financial_year.substring(5,financial_year.length());
 	                	    	System.out.println("Year1= "+year1);
 	                	    	System.out.println("Year2= "+year2);
 	                	    	 //System.out.println("lastfindate= "+lastfindate);
 	                	    	lastfindate.setMonth(2);
 	                	    //	System.out.println("lastfindate= "+lastfindate);
 	 	                	   
 	 	                	 lastfindate.setDate(31);
 	 	                	// System.out.println("lastfindate= "+lastfindate);
 	 	                	  lastfindate.setYear(Integer.parseInt(year2)-1900);
 	 	               //	 System.out.println("lastfindate@@= "+lastfindate);
 	                	     }
 	                	     if(lastfindate.before(date)){
 	                	    	int_date = formatter.format(lastfindate);
 	                	     }
 	                	     else{
 	                	    	int_date = formatter.format(date);
 	                	     }
 	                	    
 	                	     
		                 }	 		                	 
		                 catch(Exception e) {
		                     System.out.println("Exception in assigning..."+e);
		                 }
		               
		                 System.out.println("int_date= "+int_date);
		               File reportFile=null;
		            
		               try {
		               //    System.out.println("calling servlet");
		                   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/view_regular_partial_interest1.jasper"));
		              //     System.out.println(reportFile.getAbsolutePath());
		                   String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/")+File.separator;
//		              System.out.println("path="+path);
		                if (!reportFile.exists())
		               throw new JRRuntimeException("File J not found. The report design must be compiled first.");      
		               JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		               Map map=new HashMap();
			              map.put("gpfno",gpf_no);
			              map.put("financial_year",financial_year);		              
			              map.put("name",emp_name);
			              map.put("opening_balance",opening_balance);
			              map.put("year1",year1);
			              map.put("year2",year2);
			              map.put("Missing_total",total_missing_int);
			              map.put("Missing_roundedtotal",round_missing_int);
			              map.put("partial_total",total_partial_int);
			              map.put("partial_roundedtotal",round_total_partial_int);
			              map.put("SUBREPORT_DIR",path);
			              map.put("interest",rate);
			              map.put("excess_total",excess_total_int);
			              map.put("excess_roundedtotal",round_excess_total);        
		                  map.put("intdate", int_date);         
		              JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
		               
		               String rtype= request.getParameter("cmbReportType");
		               if (rtype.equalsIgnoreCase("HTML"))   
		               {
		                           response.setContentType("text/html");
		                           response.setHeader ("Content-Disposition", "attachment;filename=\"Partial_interest_view.html\"");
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
		                           byte buf[] = 
		                             JasperExportManager.exportReportToPdf(jasperPrint);
		                           response.setContentType("application/pdf");
		                           response.setContentLength(buf.length);                     
		                           response.setHeader ("Content-Disposition", "attachment;filename=\"Partial_interest_view.pdf\"");
		                           OutputStream out = response.getOutputStream();
		                           out.write(buf, 0, buf.length);
		                           out.close();
		               }
		               else if (rtype.equalsIgnoreCase("EXCEL"))   
		               {
		               
		                       response.setContentType("application/vnd.ms-excel");
		                        response.setHeader ("Content-Disposition", "attachment;filename=\"Partial_interest_view.xls\"");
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
		                        response.setHeader ("Content-Disposition", "attachment;filename=\"View_Current_Balance.txt\"");
		                        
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
		               String connectMsg = 
		                   "Could not create the report " + ex.getMessage() + " " + 
		                   ex.getLocalizedMessage();
		               System.out.println(connectMsg);
		               }
		               
		                 
		          }
		          }

