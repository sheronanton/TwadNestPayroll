package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;
import java.io.*;
import java.math.BigDecimal;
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

public class hrm_pay_emp_ex_gratia_rep extends HttpServlet {
        /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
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
          HttpSession session=request.getSession(false);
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
      
      String salmonth="",salyear="",month_name="",emp_id=""; 
      String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
      
      try{
      	File reportFile=null;
         
        
    
		    
      	
       	 
        	  
          
           	  
           
         String  pro_id=request.getParameter("pro_id");
        
         System.out.println("process id is--->"+pro_id);
             String path1 = getServletContext().getRealPath("/images/")+File.separator;
              reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_pay_emp_ex_gratia.jasper"));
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
             
              Map map=new HashMap();
              
             
              map.put("process_id",pro_id);
              
             
          
          
            
              JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
              
          	if (output.equalsIgnoreCase("PDF"))   
             {           
             	System.out.println("inside pdf");
            	  byte buf[] =
                        	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                        response.setContentType("application/pdf");
                        response.setContentLength(buf.length);
                        response.setHeader ("Content-Disposition", "attachment;filename=\"Employee Ex Gratia Report.pdf\"");
                        OutputStream out = response.getOutputStream();
                        out.write(buf, 0, buf.length);
                        out.close();
             }
            
		    
		    
    }
      catch(Exception e)
      {
    	  System.out.println("error-->"+e);
      }
    }
   
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	PrintWriter out=response.getWriter();
    //	File reportFile=null;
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
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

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
                 
                     response.sendRedirect(request.getContextPath()+"/index.jsp");
                 }
               
             }catch(Exception e)
             {
             System.out.println("Redirect Error :"+e);
             }           
            // int netamount=0;
             String xml="";
             
            // String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             String cmd=request.getParameter("command");
             //response.setCharacterEncoding("UTF-8");
             
             System.out.println("command...for pay process_id."+cmd);
             
            	
            		
                try
                {
              
      		
      		    if(cmd.equalsIgnoreCase("getProcess_id"))
      		    {
      		    	 String  smonth=request.getParameter("smonth");
                     String eff_year=request.getParameter("eff_year");
                     String  txtOffId=request.getParameter("txtOffId");
                     String  pay_bill_group_id=request.getParameter("pay_bill_group_id");
              
         		  System.out.println("txtOffId"+txtOffId+"salmonth.."+smonth+"salyear-->"+eff_year);	
         		//xml="";
      		    	xml=xml+"<resp><command>getProcess_id</command>";
      		    	System.out.println("in ...getProcess");
      		    	try
      		    	{
      		    		

      		    	String sql=	"SELECT PAY_PROCESS_ID, " +
      		    		"  PAY_PROCESS_DESC " +
      		    		"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
      		    		"WHERE ACCOUNTING_FOR_OFFICE_ID ='"+txtOffId+"' " +
      		    		"AND PAY_PROCESS_YEAR         ='"+eff_year+"' " +
      		    		"AND PAY_PROCESS_MONTH        ='"+smonth+"' " +
      		    		"AND PAY_BILL_GROUP_ID        ='"+pay_bill_group_id+"'" + 
      		    		"AND SUPPLEMENT_TYPE_ID        ='7' ";

      		    		 System.out.println(sql);
      		    		
      		    		
      		    PreparedStatement		ps=connection.prepareStatement(sql);
      		    
                 ResultSet       rs=ps.executeQuery();
                       
                        while(rs.next())
                        {
                        	 xml=xml+"<count><PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
                        	 xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></count>";
                         
                           
                        }
                       
                        xml=xml+"<flag>success</flag></resp>";  
      		    		
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		xml=xml+"<flag>failure_1</flag></resp>";
      		    	}
      		    	 
                    
                     	
                    
      		    }
                }
                catch(Exception e)
                {
                	System.out.println("Error is here--->"+e);
                }
      	
         	
         	System.out.println(xml);
    		out.println(xml);
    	    out.close();
}
    
}
