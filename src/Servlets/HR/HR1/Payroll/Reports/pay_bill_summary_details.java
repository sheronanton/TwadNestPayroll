package Servlets.HR.HR1.Payroll.Reports;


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
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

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


public class pay_bill_summary_details extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
   
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
   	 Connection connection=null;
   	 PreparedStatement ps=null;
   	 ResultSet res=null;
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
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

         Class.forName(strDriver.trim());
         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
     }
     catch(Exception e) {
         System.out.println("Exception in connection..."+e);
     }   
     File reportFile=null,path=null,path1=null,path2=null;
     String rtype= request.getParameter("cmbReportType");
   try 
     { 
	   int pay_process_id=0;
	   String output="",txtOffId="",salmonth="",salyear="",
       acc_office_code="",acc_unit_id="",month_name="",
       paygroup="",paysubgroup=""; 
       String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
       try {
    	   rtype=request.getParameter("output");
    	 
          
            salmonth=request.getParameter("eff_month");
            salyear=request.getParameter("eff_year");
            acc_office_code=request.getParameter("cmbOffice_code");
			acc_unit_id = request.getParameter("cmbAcc_UnitCode");
			paygroup=request.getParameter("pay_bill_group_id");
			  month_name=monthNames[Integer.parseInt(salmonth)-1];
			    pay_process_id=Integer.parseInt(request.getParameter("pro_id"));
			paysubgroup=request.getParameter("pay_bill_subgroup_id");
			System.out.println(paysubgroup);
		    if(paysubgroup.equalsIgnoreCase("0")){
		    	ps=connection.prepareStatement("Select  Pay_Bill_Subgroup_Id, Pay_Bill_Sub_Group_Desc, Pay_Bill_Subgroup_Short_Desc From  " +
        		" Hrm_Pay_Bill_Subgroup_Mst Where Pay_Bill_Group_Id=?  And Office_Id=?");
		    	ps.setString(1, paygroup);
		    	ps.setInt(2, Integer.parseInt(acc_office_code));
		    	res=ps.executeQuery();
		    	paysubgroup="";
		    	while(res.next()){
		    		paysubgroup=paysubgroup+"'"+res.getString("Pay_Bill_Subgroup_Id")+"',";
		    		
		    	}
		    	paysubgroup=paysubgroup.substring(0,paysubgroup.length()-1);
		    	System.out.println(paysubgroup);
		    }
		    else
		    {
		    	paysubgroup="'"+paysubgroup+"'";
		    }
		  System.out.println("paysubgroup="+paysubgroup);
       }                
       catch(Exception e) {
           System.out.println("Exception in assigning..."+e);
       }
       
			String reportsDirPath = request.getRealPath("/WEB-INF/ReportSrc/");
			
            System.out.println("report path"+ reportsDirPath);
            String s1=reportsDirPath+"/";

            String cmd=request.getParameter("print");
          if(cmd.equalsIgnoreCase("VIEW"))        	  
            reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_summary.jasper"));
          else
        	reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_summary_black.jasper"));
         
           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           if (!reportFile.exists())
           {
               System.out.println("does not exsist");
               throw new JRRuntimeException("File J not found. The report design must be compiled first.");
           }
           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
           Map map=new HashMap();
           map.put("month",Integer.parseInt(salmonth));
           map.put("year",Integer.parseInt(salyear));
           map.put("unit_id",Integer.parseInt(acc_unit_id));
           map.put("office_id",Integer.parseInt(acc_office_code));
           map.put("SUBREPORT_DIR",s1);
           map.put("pay_group", paygroup);
           map.put("pay_sub",paysubgroup);
           map.put("month_word", month_name);
           map.put("pay_process_id", pay_process_id);
           
                         
          
           JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);    
           if (rtype.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillSummaryReport.html\"");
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
                       response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillSummaryReport.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (rtype.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillSummaryReport.xls\"");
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
