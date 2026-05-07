package Servlets.HR.HR1.Leave.Reports.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.Security.classes.UserProfile;

import java.sql.*;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import net.sf.jasperreports.engine.JRException;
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
/**
 * Servlet implementation class ListOfEmp_YearExp_Office
 */
public class list_of_Appl_received_status extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public list_of_Appl_received_status() {
        super();
        // TODO Auto-generated constructor stub
    }

 
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        System.out.println("hello");
        Connection connection=null;
        String office_sele=request.getParameter("allofficeid");
        String from_date=request.getParameter("from_date");
        String to_datee=request.getParameter("to_date");
        String script_cond=request.getParameter("script_cond");
        
        Map map=null;
        String My_report_query="";

     
    	  
     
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

//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                          Class.forName(strDriver.trim());
                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
        }
        catch(Exception e) {
            System.out.println("Exception in connection..."+e);
        }
        
        
        System.out.println("from_date  "+from_date+"   to_datee  "+to_datee+"       office_sele      "+office_sele);
        try{
        if(office_sele.equalsIgnoreCase("alloffice"))
        {
      	  System.out.println("under alloffice condition");
      	String sql="SELECT OFFICE_ID FROM COM_MST_OFFICES where office_id between 5000 and 5050" 
      			;
      	PreparedStatement ps=connection.prepareStatement(sql);
      	ResultSet rss=ps.executeQuery();
      	while(rss.next())
      	{
      		
      		My_report_query+="'"+rss.getString("OFFICE_ID")+"',";
      	}
      	System.out.println("before "+My_report_query);
      	 office_sele=My_report_query.substring(0,My_report_query.length()-1);
      	 System.out.println("after "+office_sele);
        }
        }
        catch(Exception e)
        {
      	  e.getMessage();
      	  System.out.println(e);
        }
        
        System.out.println(office_sele);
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
                   
                	if(script_cond.equalsIgnoreCase("SAN"))
                	{
                		if(office_sele.equalsIgnoreCase("alloffice"))
                		{
                			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Appl_received(All_office).jasper"));
                		}else
                		{
                			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Appl_received.jasper"));
                		}
                		
                	}else
                	{
                		if(office_sele.equalsIgnoreCase("alloffice"))
                		{
                			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Appl_received_yet_san(All_office).jasper"));
                		}else
                		{
                			reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Appl_received_yet_san.jasper"));
                		}
                	}
                	
                        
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
                map = new HashMap();
                map.put("Office_ID",office_sele);
	    	       map.put("Frm_date",from_date);
	    	       map.put("To_dte",to_datee);
	    	       //map.put("My_report_query",My_report_query);
	    	       
               
               JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map,  connection);
                
                String rtype= request.getParameter("type");
                if (rtype.equalsIgnoreCase("HTML"))   
                {
                            response.setContentType("text/html");
                            response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_Appl_received_status_Report.html\"");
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
                else if (rtype.equalsIgnoreCase("PDF"))   
                {
                            byte buf[] = 
                              JasperExportManager.exportReportToPdf(jasperPrint);
                            response.setContentType("application/pdf");
                            response.setContentLength(buf.length);
                           // response.setHeader("content-disposition", "inline;filename=OpenActionItems.pdf");
                           //response.setContentType("application/force-download");
                        
                            response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_Appl_received_status_Report.pdf\"");
                            OutputStream out = response.getOutputStream();
                            out.write(buf, 0, buf.length);
                            out.close();
                }
                else if (rtype.equalsIgnoreCase("EXCEL"))   
                {
                
                        response.setContentType("application/vnd.ms-excel");
                         response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_Appl_received_status_Report.xls\"");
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
                         response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_Appl_received_status_Report.txt\"");
                         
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
