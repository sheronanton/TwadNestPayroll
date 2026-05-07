package Servlets.HR.HR1.Payroll.Servlets;


import Servlets.Security.classes.UserProfile;
import java.io.*;
import java.math.BigDecimal;
import java.sql.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.*;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

public class Hrm_LTA_Manual_Entry_form extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
        private Connection connection=null;
        private PreparedStatement statement=null,pstmt=null,pstmt1=null,pstmt2=null,pstmt3=null,pstmt4=null,pstmt5=null,pstmt6=null;
        private ResultSet rset=null,rset1=null,rset2=null;
       
        String grad_pay="";
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    
   
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	PrintWriter out=response.getWriter();
    	File reportFile=null;
   	 Connection con=null;
   	 PreparedStatement ps=null;
   	 ResultSet rs1=null;
   	 int count=0;
   	HttpSession session=request.getSession(false);
    try {
    		LoadDriver load = new LoadDriver();
            con=load.getConnection();
         }catch(Exception e)
                {
            	e.printStackTrace();
                   //System.out.println("Exception in openeing connection :"+e); 
                   //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                   
                }
              try
             {
              session=request.getSession(false);
                 if(session==null)
                 {
                 
                     response.sendRedirect(request.getContextPath()+"/index.jsp");
                 }
               
             }catch(Exception e)
             {
             System.out.println("Redirect Error :"+e);
             }           
           
             String xml="";
            
             String cmd=request.getParameter("command");
           //  HttpSession session = request.getSession(false);
             String updatedby = (String) session.getAttribute("UserId");
             DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
             java.util.Date date= new java.util.Date();
             String dateString= dateFormat.format(date);
        		
        		
        		java.sql.Timestamp ts=null;
        			try {
        				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
        			} catch (ParseException e1) {
        			
        				e1.printStackTrace();
        			}
             System.out.println("command...for pay process_id."+cmd);
             try {
            	
            		
      		 
      		xml="";
      		
      		    if(cmd.equalsIgnoreCase("Add"))
      		    {
      		    	xml=xml+"<response><command>Add</command>";
      		    	//int branch_id=Integer.parseInt(request.getParameter("branch_id"));
      		    	
      		    	
      		    	try
      		    	{
      		    		
      		    		
      		    		
      		    		
      		    		
      		    		int Acc_id=Integer.parseInt(request.getParameter("Acc_id"));
      		    		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
      		    		int p_year=Integer.parseInt(request.getParameter("p_year"));
      		    		int p_month=Integer.parseInt(request.getParameter("p_month"));
          		    	String lta_cod=request.getParameter("lta_cod");
          		    	String pay_ele_id=request.getParameter("pay_ele_id");
          		    	int amt_receive=Integer.parseInt(request.getParameter("amt_receive"));
          		    	String remarks=request.getParameter("remarks");
          		    	int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
          		    	
          		    	
          		    	
      String sql="INSERT " +
    		  "INTO HRM_LTA_RECOVERY_TRN " +
    		  "  ( " +
    		  "    ACCOUNTING_UNIT_ID, " +
    		  "    ACCOUNTING_FOR_OFFICE_ID, " +
    		  "    EMPLOYEE_ID, " +
    		  "    PROCESS_YEAR, " +
    		  "    PROCESS_MONTH, " +
    		  "    LTA_CODE, " +
    		  "    PAY_ELEMENT_ID, " +
    		  "    AMOUNT_RECOVERED, " +
    		  "    REMARKS, " +
    		  "    UPDATED_BY_USER_ID, " +
    		  "    UPDATED_DATE, " +
    		  "    PROCESS_FLOW_ID, " +
    		  "    PAY_PROCESS_ID, " +
    		  "    DATA_FROM " +
    		  "  ) " +
    		  "  VALUES " +
    		  "  ( " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ?, " +
    		  "    ? " +
    		  "  )";

      
 ps=con.prepareStatement(sql);
 
 ps.setInt(1, Acc_id);
 ps.setInt(2, txtOffId);
 ps.setInt(3, emp_id);
 ps.setInt(4, p_year);
 ps.setInt(5, p_month);
 ps.setString(6, lta_cod);
 ps.setString(7, pay_ele_id);
 ps.setInt(8, amt_receive);
 ps.setString(9, remarks);
 ps.setString(10, updatedby);
 ps.setTimestamp(11, ts);
 ps.setString(12, "CR");
 ps.setString(13,"0");
 ps.setString(14,"M");
 ps.executeUpdate();
      		    		
 xml=xml+"<flag>SUCCESS</flag></response>";		    		
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		System.out.println("Sql error is===>"+e);
      		    		xml=xml+"<flag>failure_1</flag></response>";
      		    	}
      		    	
      		    }
      		    else if(cmd.equalsIgnoreCase("Update"))
      		    {
      		    	xml=xml+"<response><command>Update</command>";
      		    	//int branch_id=Integer.parseInt(request.getParameter("branch_id"));
      		    	
      		    	
      		    	try
      		    	{
      		    		
      		    		
      		    		
      		    		
      		    		
      		    		int Acc_id=Integer.parseInt(request.getParameter("Acc_id"));
      		    		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
      		    		int p_year=Integer.parseInt(request.getParameter("p_year"));
      		    		int p_month=Integer.parseInt(request.getParameter("p_month"));
          		    	String lta_cod=request.getParameter("lta_cod");
          		    	String pay_ele_id=request.getParameter("pay_ele_id");
          		    	int amt_receive=Integer.parseInt(request.getParameter("amt_receive"));
          		    	String remarks=request.getParameter("remarks");
          		    	int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
          		    	
          		    	
          		    	
      
String sql="UPDATE HRM_LTA_RECOVERY_TRN " +
		"SET PAY_ELEMENT_ID           =?, " +
		"  AMOUNT_RECOVERED           =?, " +
		"  REMARKS                    =?, " +
		"  UPDATED_BY_USER_ID         = ?, " +
		"  UPDATED_DATE               = ?, " +
		"  PROCESS_FLOW_ID            = ?, " +
		"  PAY_PROCESS_ID             = ?, " +
		"  DATA_FROM                  = ? " +
		"WHERE ACCOUNTING_UNIT_ID     = ? " +
		"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
		"AND EMPLOYEE_ID              = ? " +
		"AND PROCESS_YEAR             = ? " +
		"AND PROCESS_MONTH            = ?";

      
 ps=con.prepareStatement(sql);
 
 ps.setInt(9, Acc_id);
 ps.setInt(10, txtOffId);
 ps.setInt(11, emp_id);
 ps.setInt(12, p_year);
 ps.setInt(13, p_month);
 ps.setString(6, lta_cod);
 ps.setString(1, pay_ele_id);
 ps.setInt(2, amt_receive);
 ps.setString(3, remarks);
 ps.setString(4, updatedby);
 ps.setTimestamp(5, ts);
 ps.setString(6, "MD");
 ps.setString(7,"0");
 ps.setString(8,"M");
 ps.executeUpdate();
      		    		
 xml=xml+"<flag>SUCCESS</flag></response>";		    		
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		System.out.println("Sql error is===>"+e);
      		    		xml=xml+"<flag>failure_1</flag></response>";
      		    	}
      		    	
      		    }
      		    else if(cmd.equalsIgnoreCase("valid"))
      		    {

      		    	xml=xml+"<response><command>valid</command>";
      		    	//int branch_id=Integer.parseInt(request.getParameter("branch_id"));
      		    	
      		    	
      		    	try
      		    	{
      		    		
      		    		
      		    		
      		    		
      		    		
      		    		int Acc_id=Integer.parseInt(request.getParameter("Acc_id"));
      		    		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
      		    		int p_year=Integer.parseInt(request.getParameter("p_year"));
      		    		int p_month=Integer.parseInt(request.getParameter("p_month"));
          		    	String lta_cod=request.getParameter("lta_cod");
          		    	String pay_ele_id=request.getParameter("pay_ele_id");
          		    	int amt_receive=Integer.parseInt(request.getParameter("amt_receive"));
          		    	String remarks=request.getParameter("remarks");
          		    	int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
          		    	
          		    	
          		    	
      
String sql="UPDATE HRM_LTA_RECOVERY_TRN " +
		"SET PAY_ELEMENT_ID           =?, " +
		"  AMOUNT_RECOVERED           =?, " +
		"  REMARKS                    =?, " +
		"  UPDATED_BY_USER_ID         = ?, " +
		"  UPDATED_DATE               = ?, " +
		"  PROCESS_FLOW_ID            = ?, " +
		"  PAY_PROCESS_ID             = ?, " +
		"  DATA_FROM                  = ? " +
		"WHERE ACCOUNTING_UNIT_ID     = ? " +
		"AND ACCOUNTING_FOR_OFFICE_ID = ? " +
		"AND EMPLOYEE_ID              = ? " +
		"AND PROCESS_YEAR             = ? " +
		"AND PROCESS_MONTH            = ?";

      
 ps=con.prepareStatement(sql);
 
 ps.setInt(9, Acc_id);
 ps.setInt(10, txtOffId);
 ps.setInt(11, emp_id);
 ps.setInt(12, p_year);
 ps.setInt(13, p_month);
 ps.setString(6, lta_cod);
 ps.setString(1, pay_ele_id);
 ps.setInt(2, amt_receive);
 ps.setString(3, remarks);
 ps.setString(4, updatedby);
 ps.setTimestamp(5, ts);
 ps.setString(6, "FR");
 ps.setString(7,"0");
 ps.setString(8,"M");
 ps.executeUpdate();
      		    		
 xml=xml+"<flag>SUCCESS</flag></response>";		    		
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		System.out.println("Sql error is===>"+e);
      		    		xml=xml+"<flag>failure_1</flag></response>";
      		    	}
      		    	
      		    
      		    }
      		    else if(cmd.equalsIgnoreCase("Delete"))
      		    {
      		    	xml=xml+"<response><command>Delete</command>";
      		    	try
      		    	{
      		    		int branch_id=Integer.parseInt(request.getParameter("branch_id"));
      		    		String sql="DELETE FROM HRM_PAY_LIC_BRANCH_MST WHERE LIC_BRANCH_ID = ?";
      		    		ps=con.prepareStatement(sql);
      		    		ps.setInt(1, branch_id);
      		    		ps.executeUpdate();
      		    		xml=xml+"<flag>SUCCESS</flag></response>";	
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		System.out.println("Erros is----->"+e);
      		    		xml=xml+"<flag>failure_1</flag></response>";
      		    	}
      		    	
      		    }
      		  
      		    else if(cmd.equalsIgnoreCase("getvalue"))
            {
      			// System.out.println("Inside get=>");
      			 
      			xml=xml+"<response><command>getvalue</command>";
           	 try
           	 {
           String sql=	 "SELECT LIC_BRANCH_ID,DISTRICT_CODE, " +
           "  LIC_BRANCH_NAME, " +
           "  LIC_BRANCH_ADDR1, " +
           "  LIC_BRANCH_ADDR2, " +
           "  LIC_BRANCH_ADDR3, " +
           "  LIC_BRANCH_PINCODE, " +
           "  REMARKS, " +
           "  DISTRICT_NAME " +
           "FROM " +
           "  (SELECT LIC_BRANCH_ID, " +
           "    LIC_BRANCH_NAME, " +
           "    LIC_BRANCH_ADDR1, " +
           "    LIC_BRANCH_ADDR2, " +
           "    LIC_BRANCH_ADDR3, " +
           "    LIC_BRANCH_PINCODE, " +
           "    REMARKS, " +
           "    DISTRICT " +
           "  FROM HRM_PAY_LIC_BRANCH_MST " +
           "  )mst " +
           "JOIN " +
           "  (SELECT DISTRICT_CODE,DISTRICT_NAME FROM COM_MST_DISTRICTS " +
           "  )sub " +
           "ON sub.DISTRICT_CODE=mst.DISTRICT order by LIC_BRANCH_ID desc";
           ps=con.prepareStatement(sql);
           rs1= ps.executeQuery();
           while(rs1.next())
           {
        	   xml=xml+"<count><LIC_BRANCH_ID>"+rs1.getInt("LIC_BRANCH_ID")+"</LIC_BRANCH_ID>";
				xml=xml+"<LIC_BRANCH_NAME>"+rs1.getString("LIC_BRANCH_NAME")+"</LIC_BRANCH_NAME>";
				xml=xml+"<LIC_BRANCH_ADDR1>"+rs1.getString("LIC_BRANCH_ADDR1")+"</LIC_BRANCH_ADDR1>";
				xml=xml+"<LIC_BRANCH_ADDR2>"+rs1.getString("LIC_BRANCH_ADDR2")+"</LIC_BRANCH_ADDR2>";
				xml=xml+"<LIC_BRANCH_ADDR3>"+rs1.getString("LIC_BRANCH_ADDR3")+"</LIC_BRANCH_ADDR3>";
				xml=xml+"<REMARKS>"+rs1.getString("REMARKS")+"</REMARKS>";
				xml=xml+"<LIC_BRANCH_PINCODE>"+rs1.getInt("LIC_BRANCH_PINCODE")+"</LIC_BRANCH_PINCODE>";				
				xml=xml+"<DISTRICT_CODE>"+rs1.getInt("DISTRICT_CODE")+"</DISTRICT_CODE>";				
				xml=xml+"<DISTRICT_NAME>"+rs1.getString("DISTRICT_NAME")+"</DISTRICT_NAME></count>";
           }
           xml=xml+"<flag>SUCCESS</flag></response>";
           	 }
           	 catch(Exception e)
           	 {
           		 System.out.println("Sql Error is----->"+e);
           		xml=xml+"<flag>failure_1</flag></response>";
           	 }

            }
      		 
         	}
             
         	catch(Exception e)
         	{
         		System.out.println("ERROR is--->"+e);
         	}
         	System.out.println(xml);
    		out.println(xml);
    	  out.close();
}
    
}
