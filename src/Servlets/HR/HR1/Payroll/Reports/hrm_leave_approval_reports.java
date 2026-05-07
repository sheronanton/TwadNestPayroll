package Servlets.HR.HR1.Payroll.Reports;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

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
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

/**
 * Servlet implementation class ICS_Sagoserve_Collection_Charge_Details_RepServ
 */
public class hrm_leave_approval_reports extends HttpServlet {
	private static final String CONTENT_TYPE = "text/html; charset=windows-1252";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public hrm_leave_approval_reports() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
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

//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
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
         
        try 
          {
                //String dist_code[]=request.getParameter("dist_code").split(",");    
                //System.out.println(dist_code.length+"  "+dist_code);
                int leave_approval_id=Integer.parseInt(request.getParameter("approval_id"));    
                int leave_app_year=Integer.parseInt(request.getParameter("app_year"));  
                int leave_app_slno=Integer.parseInt(request.getParameter("sl_no"));
               // String month_name=request.getParameter("month_name");    
               // System.out.println("month_name:"+month_name);
              //  String dcode="";
              //  int s_month;
      
                //System.out.println("District Code:"+dcode);
                System.out.println("calling servlet");
                reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Approval_Report.jasper"));
                System.out.println("Report File:"+reportFile); 
               
                if (!reportFile.exists())
                {
                    System.out.println("does not exsist");
                    throw new JRRuntimeException("File J not found. The report design must be compiled first.");
                }
                System.out.println(JRLoader.loadObject(reportFile.getPath()));
                JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                String repdir=getServletContext().getRealPath("/WEB-INF/ReportSrc");
                System.out.println(repdir);
                Map map=new HashMap();
                map.put("leave_approval_id",leave_approval_id);
                map.put("SUBREPORT_DIR",repdir);
                map.put("leave_app_year",leave_app_year);
                map.put("leave_app_slno",leave_app_slno);
                
                System.out.println("leave_approval_id:"+leave_approval_id);
                System.out.println("leave_app_year:"+leave_app_year);
                System.out.println("leave_app_slno:"+leave_app_slno);
                System.out.println("SUBREPORT_DIR:"+repdir+"/Leave_approval_sub_report");
                String rtype="PDF";
                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
                
               
                if (rtype.equalsIgnoreCase("HTML"))   
                 {
                         response.setContentType("text/html");
                         response.setHeader ("Content-Disposition", "attachment;filename=\"Leave Approval Reports.html\"");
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
                            response.setHeader ("Content-Disposition", "attachment;filename=\"Leave Approval Reports.pdf\"");
                            OutputStream out = response.getOutputStream();
                            out.write(buf, 0, buf.length);
                            out.close();
                 }
                 else if (rtype.equalsIgnoreCase("EXCEL"))   
                 {
                          
                          response.setContentType("application/vnd.ms-excel");
                          response.setHeader ("Content-Disposition", "attachment;filename=\"Leave Approval Reports.xls\"");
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
            
             } catch (Exception ex) 
             {
                 String connectMsg = 
                 "Could not create the report " + ex.getMessage() + " " + 
                 ex.getLocalizedMessage();
                 System.out.println(connectMsg);
            }
	}

}
