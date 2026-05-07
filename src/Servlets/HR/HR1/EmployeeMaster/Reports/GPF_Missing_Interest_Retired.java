package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

/**
 * Servlet implementation class GPF_Missing_Interest_Retired
 */
public class GPF_Missing_Interest_Retired extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Missing_Interest_Retired() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
    	   Connection con=null;
    	   ResultSet rs=null;
    	    PreparedStatement ps=null;
    	   String output=request.getParameter("optoutputtype");
           try {
                       
                                    ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                    String ConnectionString="";

                                    String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                    String strdsn=rs1.getString("Config.DSN");
                                    String strhostname=rs1.getString("Config.HOST_NAME");
                                    String strportno=rs1.getString("Config.PORT_NUMBER");
                                    String strsid=rs1.getString("Config.SID");
                                    String strdbusername=rs1.getString("Config.USER_NAME");
                                    String strdbpassword=rs1.getString("Config.PASSWORD");
//                                    ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                    ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                    Class.forName(strDriver.trim());
                                    con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                   }
                   catch(Exception e)
                       {
                          System.out.println("Exception in openeing connection :"+e); 
                          //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                          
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
    	try
    	{
    		String fin_year="",slip_fin_year=""; 
    		int year=0;
            ps=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED " );
    	    rs=ps.executeQuery();
                 if(rs.next()) 
                 {
                	 slip_fin_year=rs.getString("SLIP_ISSUED_FIN_YEAR");
                 
                 }
            rs.close();
            ps.close();
            System.out.println("slip_fin_year------------"+slip_fin_year);
            String slip[]=slip_fin_year.split("-");
        	System.out.println("slip------------"+slip[0]+"    "+slip[1]);
        	year=Integer.parseInt(slip[1]);
        	fin_year=year+"-"+(year+1);
        	System.out.println("fin_year------------"+fin_year);
    	Map parameters = new HashMap();
    	
    	parameters.put("fin_year", fin_year);

    	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");
    	String s=	request.getRealPath("/Reports/pending_balance1.jrxml");
    	System.out.println("The Servlet Path---> "+s);
    	System.out.println("Before");
    	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
    	System.out.println("After");

    	
    	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
    	
    	//
    	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
    	OutputStream os=response.getOutputStream();
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
    	//ByteOutputStream bout=new ByteOutputStream();
    	//response.setContentType("application/vnd.ms-excel");
    	if(output.equalsIgnoreCase("pdf"))
    	{
    	response.setContentType("application/pdf");
    	response.setHeader ("Content-Disposition", "attachment;filename=\"PendingBalance.pdf\"");
    	os.write(JasperManager.printReportToPdf(jasperPrint));
    	}
    	else if(output.equalsIgnoreCase("excel"))
    	{
    		response.setContentType("application/vnd.ms-excel");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"PendingBalance.xls\"");

    			JRXlsExporter exporterXLS = new JRXlsExporter(); 
    			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
    			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
    			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
    			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
    			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
    			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
    			exporterXLS.exportReport();
    			//byte[] buf=bout.getBytes();
                            byte[] buf=bout.toByteArray();
    			os.write(buf);
    		}
    	else if(output.equalsIgnoreCase("html"))
    	{
    		response.setContentType("text/html");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"PendingBalance.html\"");
            JRHtmlExporter exporter = new JRHtmlExporter();
            
            exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
            exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
            exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
            exporter.exportReport();
    		    byte[] buf=bout.toByteArray();
    		    os.write(buf);
          //  byte[] buf=bout.getBytes();
    	//	os.write(buf);
    		//os.write(JasperManager.p(jasperPrint));
    		}
    	
    	
    	/*//Code used for Excel report
    	*/
    	//;
    	
    	//os.write(Jaspe)
    	//os.write(buf);
    	
    	os.close();
    	
    	System.out.println("Written print");
    	//JasperViewer.viewReport(jasperPrint);
    	//JasperManager.printReportToPdfFile(jasperPrint, "C:\\sample.pdf");
    	System.out.println("jasp compltd");
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	
    }
    	/**
    	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
    	 */
    	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		doProcess(request, response);
    		// TODO Auto-generated method stub
    	}

    	/**
    	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
    	 */
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		doProcess(request, response);
    		// TODO Auto-generated method stub
    	}

}
