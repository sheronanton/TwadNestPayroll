package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;

import java.io.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.lowagie.text.pdf.PdfWriter;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

public class hrm_emp_pay_slip extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
        private Connection connection=null;
        private PreparedStatement statement=null,pstmt=null,pstmt1=null,pstmt2=null,pstmt3=null,pstmt4=null,pstmt5=null,pstmt6=null;
        private ResultSet rset=null,rset1=null,rset2=null;
        PreparedStatement pstmt7=null,pstmt8=null,pstmt9=null,pstmt10=null;
        String grad_pay="";
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 HttpSession session=request.getSession(false);
	      try{
	        	 LoadDriver driver = new LoadDriver();
	     		 connection=driver.getConnection();    

	           }
	          catch(Exception e)
	          {
	             System.out.println("Exception in openeing connection:"+e);
	          }
	          
		try
      {
         
          if(session==null)
          {
          
              response.sendRedirect(request.getContextPath()+"/index.jsp");
          }
       
      }catch(Exception e)
      {
      System.out.println("Redirect Error :"+e);
      }                
      String output="";                
      try {
          output=request.getParameter("output");
      }                
      catch(Exception e) {
          System.out.println("Exception in assigning..."+e);
      }
     // String userid=(String)session.getAttribute("UserId");
      
     // System.out.println("userid-->"+userid);
      
      
      String salmonth="",salyear="",month_name="",emp_id=""; 
      String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
      
      try{
      	File reportFile=null;
         
        
    
		    
      	
       	 
        	  
          
           	  
           salmonth=request.getParameter("eff_month");
           salyear=request.getParameter("year");
           emp_id=request.getParameter("eid");
           
        
         
             String path1 = getServletContext().getRealPath("/images/")+File.separator;
              reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_emp_pay_slip.jasper"));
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
              BigDecimal employee1 = new BigDecimal(emp_id); 
              int smonth=Integer.parseInt(salmonth);
              month_name=monthNames[smonth-1];
              Map map=new HashMap();
              
              map.put("emp_id",employee1);
              map.put("month",salmonth);
              map.put("year",salyear);
              map.put("month_words",month_name);
              map.put("SUBREPORT_DIR",repdir);
           
              map.put("img", path1);
          
          	 System.out.println("emp_id-->"+employee1);
          	 System.out.println("month-->"+salmonth);
          	 System.out.println("year-->"+salyear);
             System.out.println("month_name-->"+month_name);
            
              JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
              System.out.println("Befor Pdf--->"+output);
              
              String pdf_owner_pwd=null;
              String pdf_user_pwd=null;
              ResourceBundle rs1 = ResourceBundle
						.getBundle("Servlets.Security.servlets.Config");
              pdf_owner_pwd = rs1.getString("Config.PDF_OWNER_PASSWORD");
              pdf_user_pwd = rs1.getString("Config.PDF_USER_PASSWORD");
              
             // System.out.println("pdf_owner_path-->"+pdf_owner_pwd);
            //  System.out.println("pdf_owner_path-->"+pdf_user_pwd);
              
          	if (output.equalsIgnoreCase("PDF"))   
             {           
//          		String ss="test";
//          		// JasperReport jr=JasperCompileManager.compileReportToFile(jasperReport);
//                 JasperPrint jp=JasperFillManager.fillReport(jasperReport,map,connection);
//                 JRPdfExporter exporter = new JRPdfExporter();      
//                 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jp);
//                 exporter.setParameter(JRExporterParameter.OUTPUT_FILE,new File("/home/nic/upload/"+ss));
//                 exporter.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, "hi");
//                 exporter.setParameter(JRPdfExporterParameter.USER_PASSWORD, "hi");
//                 exporter.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
//                 exporter.exportReport();
//          		
          		
//          	  JRPdfExporter exp = new JRPdfExporter();
//              exp.setParameter(JRPdfExporterParameter.IS_128_BIT_KEY, Boolean.TRUE);
//              exp.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
//              exp.setParameter(JRPdfExporterParameter.USER_PASSWORD, "twadnest");
//              exp.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, "test");
//          		
//             	System.out.println("inside pdf");
//            	  byte buf[] =
//                        	JasperExportManager.exportReportToPdf(jasperPrint);  
                        response.setContentType("application/pdf");
                      //  response.setContentLength(buf.length);
                        response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Slip Report.pdf\"");
                        OutputStream out = response.getOutputStream();
                        JRPdfExporter exporter = new JRPdfExporter();
                        
                        exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                        exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, out);
                        exporter.setParameter(JRPdfExporterParameter.OWNER_PASSWORD, pdf_owner_pwd);
                        exporter.setParameter(JRPdfExporterParameter.USER_PASSWORD, pdf_user_pwd);
                        exporter.setParameter(JRPdfExporterParameter.IS_ENCRYPTED, Boolean.TRUE);
                        exporter.setParameter(JRPdfExporterParameter.PERMISSIONS, PdfWriter.AllowPrinting);
                        exporter.exportReport();
                        //out.write(buf, 0, buf.length);
                    ///    out.close();
          
            
                 
             }
		    
		    
    }
      catch(Exception e)
      {
    	  System.out.println("error-->"+e);
      }
    }
   
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection = null;
	        PreparedStatement ps = null;
	        ResultSet res=null;
	        response.setContentType(CONTENT_TYPE);
	        PrintWriter out = response.getWriter();
	        String xml = "";

	        try {

	        	LoadDriver driver=new LoadDriver();
	        	connection=driver.getConnection();

	        } catch (Exception e) {
	            System.out.println("Exception in openeing connection:" + e);
	        }
	        
	       
	        String cmd=request.getParameter("command");
             
      		  
      		
      		    if(cmd.equalsIgnoreCase("getProcess"))
      		    {
      		    	
      		    	xml=xml+"<response><command>getProcess</command>";
      		    	 String  salmonth=request.getParameter("eff_month");
            		 String  salyear=request.getParameter("year");
            		 String  emp_id=request.getParameter("eid");
      		    	
      		    	try
      		    	{
      		    		

      		    		
      		    		 
      		    		String sql="SELECT PAY_PROCESS_STATUS_ID, " +
     "  employee_id " +
     "FROM " +
     "  (SELECT pay_process_id, " +
     "    PAY_PROCESS_STATUS_ID " +
     "  FROM hrm_pay_reg_bill_process_mst " +
     "  WHERE pay_process_year ='"+salyear+"' " +
     "  AND pay_process_month  ='"+salmonth+"' " +
     "  AND bill_type_id       ='REG' " +
     "  )test " +
     "JOIN " +
     "  (SELECT pay_process_id, " +
     "    employee_id " +
     "  FROM hrm_pay_reg_bill_proc_inclsn " +
     "  WHERE employee_id    ='"+emp_id+"' " +
     "  AND pay_process_year ='"+salyear+"' " +
     "  AND pay_process_month ='"+salmonth+"' " +
     "  )test1 " +
     "ON test1.pay_process_id=test.pay_process_id";
      		    		
      		    		ps=connection.prepareStatement(sql);
                        
                        res=ps.executeQuery();
                       
                        if(res.next())
                        {
                        	 xml=xml+"<PAY_PROCESS_STATUS_ID>"+res.getString("PAY_PROCESS_STATUS_ID")+"</PAY_PROCESS_STATUS_ID>";
                        	
                         
                           xml=xml+"<flag>success</flag></response>";
                        }
                        else
                        {
                        	xml=xml+"<flag>failure</flag></response>";
                        }
                       
      		    		
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		xml=xml+"<flag>failure_1</flag></response>";
      		    	}
      		    	
      		    }
      		
      	
         
             out.write(xml);
             out.close();
        	System.out.println("XML === "+xml);
}
    
}
