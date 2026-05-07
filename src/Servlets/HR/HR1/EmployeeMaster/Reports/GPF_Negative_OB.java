package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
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

import Servlets.Security.classes.UserProfile;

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
public class GPF_Negative_OB extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Negative_OB() {
        super();
        // TODO Auto-generated constructor stub
    }
    private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
    	   Connection con=null;
    	   int empid=0,office_id=0;
    	   String level="",var="";
    	
    	    ResultSet rs=null;
    	    PreparedStatement ps=null;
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
                                       UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                              	      
                                  	    System.out.println("user id::"+empProfile.getEmployeeId());
                                  	    empid=empProfile.getEmployeeId();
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
        
        String fin_year=request.getParameter("fin_year");
      //  String fin_year1=fin_year.substring(0,4);
      //  String fin_year2=fin_year.substring(5);
      //  System.out.println(fin_year1+fin_year2);
       
       String type=request.getParameter("type");
    	//   String validated=request.getParameter("validated");
        
        String output=request.getParameter("optoutputtype");


        System.out.println("fin_year-----------------="+fin_year); 
        System.out.println("type-----------------="+type); 
    	try
    	{
    	
            
            
           
    		Map parameters = new HashMap();
    		String s = "";
    		String t1 = fin_year;
    		String t2 = type;
            
    	//Map parameters = new HashMap();
    	//parameters.put("Title", "The Cat Report");

    	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");

    	String MyQry="";
    	
    	if(!type.equalsIgnoreCase("Regular"))
    	{ 
    		
    		
    		parameters.put("Title",t1);
    		parameters.put("type", t2);
    		
    		MyQry="";
    		MyQry="SELECT gpf.GPF_NO, " +
    		"  e.employee_name, " +
    		"  c.office_id, " +
    		"  c.office_name, " +
    		"  c.DESIGNATION, " +
    		"  coalesce(gpf.Imp2003,0) AS OB, " +
    		"  coalesce( " +
    		"  (SELECT SUM(imp.impound_amount) " +
    		"  FROM hrm_gpf_impound_disbnew imp " +
    		"  WHERE imp.gpf_no    =gpf.gpf_no " +
    		"  AND imp.IMPOUND_TYPE='"+type+"' " +
    		"  AND imp.FIN_YEAR    ='"+fin_year+"' " +
    		"  ),0)AS DISB " +
    		"FROM " +
    		"  (SELECT GPF_NO, " +
    		"    OPENING_BALANCE AS Imp2003 " +
    		"  FROM HRM_GPF_IMPOUND_OB " +
    		"  WHERE IMPOUND_TYPE_ID='"+type+"' " +
    		"  AND FINANCIAL_YEAR   ='"+fin_year+"' " +
    		"  AND OPENING_BALANCE  <0 " +
    		"  )gpf " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT emp.gpf_no, " +
    		"    emp.employee_id, " +
    		"    emp.employee_name " +
    		"    ||' ' " +
    		"    ||emp.employee_initial AS employee_name " +
    		"  FROM hrm_mst_employees emp " +
    		"  )e " +
    		"ON e.gpf_no=gpf.gpf_no " +
    		"LEFT OUTER JOIN " +
    		"  ( SELECT employee_id,office_id,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " +
    		"  )cp " +
    		"ON e.employee_id=cp.employee_id " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT oo.office_id, " +
    		"    oo.office_name, " +
    		"    d.DESIGNATION_ID, " +
    		"    d.DESIGNATION " +
    		"  FROM com_mst_offices oo, " +
    		"    HRM_MST_DESIGNATIONS d " +
    		"  )c " +
    		"ON c.office_id      =cp.office_id " +
    		"AND c.designation_id=cp.designation_id " +
    		"ORDER BY c.office_id";
    	
    		
    		s=request.getRealPath("/Reports/Negative_impound.jrxml");
    	
    	}
    	
    	
    	else if(type.equalsIgnoreCase("Regular"))
    	{
    		System.out.println("Regular");
    		System.out.println(t1);
    		System.out.println(t2);
    		parameters.put("Title",t1);
		parameters.put("type", t2);
		MyQry="";
    		
    		 MyQry="SELECT gpf.GPF_NO, " +
    		 "  e.employee_name, " +
    		 "  c.office_id, " +
    		 "  c.office_name, " +
    		 "  c.DESIGNATION, " +
    		 "  coalesce(gpf.ImpReg,0) AS OB, " +
    		 "  coalesce( " +
    		 "  (SELECT SUM(imp.impound_amount) " +
    		 "  FROM hrm_gpf_impound_disbnew imp " +
    		 "  WHERE imp.gpf_no=gpf.gpf_no " +
    		 "  AND imp.FIN_YEAR='"+fin_year+"' " +
    		 "  ),0)AS DISB " +
    		 "FROM " +
    		 "  (SELECT GPF_NO, " +
    		 "    OPENING_BALANCE_REGULAR AS ImpReg " +
    		 "  FROM HRM_GPF_REGULAR_OB " +
    		 "  WHERE FINANCIAL_YEAR     ='"+fin_year+"' " +
    		 "  AND OPENING_BALANCE_REGULAR<0 " +
    		 "  )gpf " +
    		 "LEFT OUTER JOIN " +
    		 "  (SELECT emp.gpf_no, " +
    		 "    emp.employee_id, " +
    		 "    emp.employee_name " +
    		 "    ||' ' " +
    		 "    ||emp.employee_initial AS employee_name " +
    		 "  FROM hrm_mst_employees emp " +
    		 "  )e " +
    		 "ON e.gpf_no=gpf.gpf_no " +
    		 "LEFT OUTER JOIN " +
    		 "  ( SELECT employee_id,office_id,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " +
    		 "  )cp " +
    		 "ON e.employee_id=cp.employee_id " +
    		 "LEFT OUTER JOIN " +
    		 "  (SELECT oo.office_id, " +
    		 "    oo.office_name, " +
    		 "    d.DESIGNATION_ID, " +
    		 "    d.DESIGNATION " +
    		 "  FROM com_mst_offices oo, " +
    		 "    HRM_MST_DESIGNATIONS d " +
    		 "  )c " +
    		 "ON c.office_id      =cp.office_id " +
    		 "AND c.designation_id=cp.designation_id " +
    		 "ORDER BY c.office_id";
    		
    		 s=request.getRealPath("/Reports/Negative_Regular.jrxml");
    	
    	}
    	
    	//System.out.println("The Servlet Path---> "+s);
    	//System.out.println("Before");
    	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
    	//System.out.println("After");
            System.out.println(MyQry);
    	JRDesignQuery query=new JRDesignQuery();
    	query.setText(MyQry);
    	jasperDesign.setQuery(query);
    	
    	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
    	
    	//
    	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
    	OutputStream os=response.getOutputStream();
    	//ByteOutputStream bout=new ByteOutputStream();
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
    	//response.setContentType("application/vnd.ms-excel");
    	if(output.equalsIgnoreCase("pdf"))
    	{
    	response.setContentType("application/pdf");
    	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_OB.pdf\"");
    	os.write(JasperManager.printReportToPdf(jasperPrint));
    	}
    	else if(output.equalsIgnoreCase("excel"))
    	{
    		response.setContentType("application/vnd.ms-excel");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_OB.xls\"");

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

            response.setContentType("text/html");
            response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_OB.html\"");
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
