package Servlets.HR.HR1.Payroll.Servlets;


import Servlets.Security.classes.UserProfile;
import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

public class hrm_increment_report extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	
    	File reportFile=null;
   	 Connection connection=null;
     try {
    	 LoadDriver driver = new LoadDriver();
 		connection=driver.getConnection();                     
     }
     catch(Exception e) {
         System.out.println("Exception in connection..."+e);
     }   
              try
             {
                 HttpSession session=request.getSession(false);
                 if(session==null)
                 {
                  //   System.out.println(request.getContextPath()+"/index.jsp");
                     response.sendRedirect(request.getContextPath()+"/index.jsp");
                 }
               //  System.out.println(session);
             }catch(Exception e)
             {
             System.out.println("Redirect Error :"+e);
             }           
             int netamount=0;
             String output="",pay_group="",pay_subgroup="",header="",presentdate="",incrementdate="",basicdate="";
             int unit_id=0,txtOffId=0,increment_qtr=0; 
             String type="";
             String incdt="";
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             
             try {
                 output="PDF";
                 System.out.println(output);
                 txtOffId=Integer.parseInt(request.getParameter("cmbOffice_code"));
                 unit_id=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
      		     pay_group=request.getParameter("pay_group_id");
      		     type=request.getParameter("type_val");

      		     increment_qtr=Integer.parseInt(request.getParameter("inc_quarter"));
      		     Calendar cal = Calendar.getInstance();
      		     int year = cal.get(Calendar.YEAR);
      		     int prevyear=year-1;
      		     if(increment_qtr==1)
      		     {
      		    	 header="01.01."+year;
      		    	 basicdate="30/12/"+prevyear;
      		    	 presentdate="1.1."+(year-1)+" FN";
      		    	 incrementdate="1.1."+year+" FN";
      		    	   incdt="01/01/"+year;
      		     }
      		     else if(increment_qtr==2)
      		     {
      		    	 header="01.04."+year;
      		    	 basicdate="30/03/"+year;
      		    	 presentdate="1.4."+(year-1)+" FN";
       		    	 incrementdate="1.4."+year+" FN";
       		    	 incdt="01/04/"+year;
      		     }
      		     else if(increment_qtr==3)
      		     {
    		    	 header="01.07."+year;
    		    	 basicdate="30/06/"+year;
    		    	 presentdate="1.7."+(year-1)+" FN";
       		    	 incrementdate="1.7."+year+" FN";
       		    	 incdt="01/07/"+year;
      		     }
      		     else if(increment_qtr==4)
      		     {
  		    	 header="01.10."+year;
  		    	 basicdate="30/09/"+year;
  		    	 presentdate="1.10."+(year-1)+" FN";
   		    	 incrementdate="1.10."+year+" FN";
   		    	  incdt="01/10/"+year;
      		     }
             
      		   
  		     System.out.println("type : "+type);
               Map map=new HashMap();  
      		   
      		if(type.equalsIgnoreCase("group")){
      		  reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Increment_groupwise.jasper"));
      		}
      		else{
 		     pay_subgroup=request.getParameter("pay_subgroup_id");
 		     System.out.println("pay_subgroup "+pay_subgroup);
             map.put("subgroup",pay_subgroup);
      		  reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Increment.jasper"));
      		}
      		    
      		    
      		    
       
             System.out.println("calling servlet");
           
             System.out.println("Report File:"+reportFile);                                      
            
             if (!reportFile.exists())
             {
                 System.out.println("does not exsist");
                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
             }
             System.out.println(JRLoader.loadObject(reportFile.getPath()));
             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
             String redir=getServletContext().getRealPath("WEB-INF/ReportSrc/");
             String repdir=redir+"/";
             System.out.println(repdir);

             
             System.out.println("----->"+basicdate);
             System.out.println("----->"+presentdate);
             System.out.println("----->"+incrementdate+"-------->"+incdt);
             
             map.put("presentdate",presentdate);
             map.put("incrementdate",incrementdate);
             map.put("paygroup",pay_group);
             map.put("basicdate", basicdate);
             map.put("unit_id",unit_id);
             map.put("office_id",txtOffId);
             map.put("increqtr",increment_qtr);
             map.put("incdt",incdt);
             map.put("header", header);
             
           
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
             
         	if (output.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"Increment.html\"");
                    PrintWriter out = response.getWriter();
                    JRHtmlExporter exporter = new JRHtmlExporter();
                    exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                    exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                    exporter.exportReport();
                    out.flush();
                    out.close();
            }
            else if (output.equalsIgnoreCase("PDF"))   
            {           	  
           	  byte buf[] =JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"Increment.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (output.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Increment.xls\"");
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
    
         	}
         	catch(Exception e)
         	{
         		e.printStackTrace();
         	}
}
}
