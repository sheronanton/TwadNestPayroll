package Servlets.HR.HR1.Payroll.Reports;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Hrm_LTA_Office_Report
 */
public class Hrm_LTA_Office_Report_new extends HttpServlet {
	private static final long serialVersionUID = 1L;
      Connection con=null;
      
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Office_Report_new() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		// TODO Auto-generated method stub
		
		
		try
		{
			LoadDriver lod=new LoadDriver();
			con=lod.getConnection();
			
			String	[]monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
			String 	output=request.getParameter("outputType");
			String 	ltaCode=request.getParameter("ltaCode");
			int 	from_year=Integer.parseInt(request.getParameter("fromYear"));
			int 	to_year=Integer.parseInt(request.getParameter("toYear"));
			int		accUnit=Integer.parseInt(request.getParameter("accUnit"));
			
			if (output.equalsIgnoreCase("PDF"))   
            {    
				File reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/LTA_Details_Office_Wise.jasper"));
				JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
				Map map=new HashMap();
	            map.put("from_year",from_year);
	            map.put("to_year",to_year);
	            map.put("p_lta_code",ltaCode);
	            map.put("accUnit",accUnit);
	            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
	               
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"LTA Office Wise Report.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
			
		}
		catch(Exception e)
		{
			System.out.println("ERROR :"+e);
		}
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		try
		{
			LoadDriver lod=new LoadDriver();
			con=lod.getConnection();
			
			String	[]monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
			String 	output=request.getParameter("outputType");
			String 	ltaCode=request.getParameter("ltaCode");
			int 	pYear=Integer.parseInt(request.getParameter("pYear"));
			int		pMonth=Integer.parseInt(request.getParameter("pMonth"));
			
			if (output.equalsIgnoreCase("PDF"))   
            {    
				File reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/LTA_Details_All_Office.jasper"));
				JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
				Map map=new HashMap();
	            map.put("p_year",pYear);
	            map.put("p_month",pMonth);
	            map.put("p_lta_code",ltaCode);
	            map.put("yearMonth",monthArray[pMonth-1]+" - "+pYear);
	            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
	               
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"LTA Office Wise Report.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
			
		}
		catch(Exception e)
		{
			System.out.println("ERROR :"+e);
		}
	}

}
