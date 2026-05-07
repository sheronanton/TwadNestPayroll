package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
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
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

//import com.sun.xml.internal.messaging.saaj.util.ByteOutputStream;

/**
 * Servlet implementation class ViewBalanceReport
 */
public class ViewBalanceReport extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewBalanceReport() {
        super();
      
    }
private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
{
	   Connection con=null;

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
//                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    String gpf_no=request.getParameter("txtEmpId1");
    //String fin_year=request.getParameter("fin_year");
     String date_sel=request.getParameter("date");
    String output=request.getParameter("optoutputtype");
    System.out.println("Date format is============="+date_sel);
    String var[]=date_sel.split("/");
    int ac_month=Integer.parseInt(var[1]);
    int ac_year=Integer.parseInt(var[2]);
    int first,second;
    
    if(ac_month<4) {
    
            first=ac_year-1;
            second=ac_year;
    }
    
    else {
        first=ac_year;
        second=ac_year+1;
    }
    String fin_year=first+"-"+second;
    
    System.out.println("ac_month-----------------="+ac_month); 
    System.out.println("ac_year-----------------="+ac_year); 
    System.out.println("first-----------------="+first); 
    System.out.println("second-----------------="+second); 
    System.out.println("fin_year-----------------="+fin_year); 
	try
	{
	//Map parameters = new HashMap();
	//parameters.put("Title", "The Cat Report");

	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");
	String s=	request.getRealPath("/Reports/view_balance.jrxml");
	System.out.println("The Servlet Path---> "+s);
	System.out.println("Before");
	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
	System.out.println("After");
	String MyQry="SELECT emp.gpf_no,'"+date_sel+"' AS OnDate,'"+fin_year+"' as financial_year,emp.employee_id,emp.employee_name || ' ' || emp.employee_initial AS employee_name," +
        "(SELECT offc.office_id FROM com_mst_offices offc WHERE offc.office_id = cp.office_id) AS office_id,(SELECT offc.office_name " +
        "FROM com_mst_offices offc  WHERE offc.office_id = cp.office_id) AS office_name,  (SELECT desg.designation    FROM " +
        "hrm_mst_designations desg WHERE cp.designation_id = desg.designation_id) AS designation,  coalesce((SELECT SUM(hgw.withdrwal_amount) " +
        "FROM hrm_gpf_withdrawalnew hgw WHERE hgw.gpf_no = emp.gpf_no AND to_date(hgw.ac_month || '-' || + hgw.ac_year,    'mm-yyyy') BETWEEN to_date(4 || '-' || "+first+",    'mm-yyyy') " +
        " AND to_date("+ac_month+" || '-' || "+second+",    'mm-yyyy')), 0) AS db, coalesce((SELECT hgi.opening_balance_regular FROM hrm_gpf_regular_ob hgi " +
        "WHERE emp.gpf_no = hgi.gpf_no AND hgi.financial_year = '"+fin_year+"'),0) AS ob,coalesce((SELECT SUM(hgs.sub_amount + hgs.arr_amount) FROM " +
        "hrm_gpf_subscriptionnew hgs where hgs.gpf_no = emp.gpf_no AND to_date(hgs.ac_month || '-' || + hgs.ac_year,    'mm-yyyy') BETWEEN to_date(4 || '-' || "+first+",    'mm-yyyy') " +
        "AND to_date("+ac_month+" || '-' || "+second+",    'mm-yyyy') ),0) AS cr, coalesce((SELECT SUM(hgs.sub_amount) FROM hrm_gpf_subscriptionnew hgs " +
        "where hgs.gpf_no = emp.gpf_no AND to_date(hgs.ac_month || '-' || + hgs.ac_year,    'mm-yyyy') BETWEEN to_date(4 || '-' || "+first+",    'mm-yyyy') " +
        "AND to_date("+ac_month+" || '-' || "+second+",    'mm-yyyy')),0) AS samount,coalesce((SELECT SUM(hgs.arr_amount)  FROM hrm_gpf_subscriptionnew hgs " +
        "where hgs.gpf_no = emp.gpf_no AND to_date(hgs.ac_month || '-' || + hgs.ac_year,    'mm-yyyy') BETWEEN to_date(4 || '-' || "+first+",    'mm-yyyy') AND to_date("+ac_month+" || '-' || "+second+",    'mm-yyyy')), " +
        " 0) AS sarramount FROM hrm_mst_employees emp, hrm_emp_current_posting cp WHERE emp.employee_id = cp.employee_id  AND emp.gpf_no = "+gpf_no+"  AND cp.employee_status_id = 'WKG'";
        System.out.println(MyQry);
	JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	
	//
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, con);
	OutputStream os=response.getOutputStream();
	//ByteOutputStream bout=new ByteOutputStream();
        ByteArrayOutputStream bout=new ByteArrayOutputStream();
	//response.setContentType("application/vnd.ms-excel");
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.xls\"");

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
		 response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.html\"");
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
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
			}

}
