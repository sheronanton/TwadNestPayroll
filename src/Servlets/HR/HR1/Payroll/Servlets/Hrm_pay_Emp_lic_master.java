package Servlets.HR.HR1.Payroll.Servlets;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Reports.exception_details;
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

import org.apache.naming.java.javaURLContextFactory;



public class Hrm_pay_Emp_lic_master extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
        private Connection con=null;
        private PreparedStatement ps=null;
        private ResultSet rs=null;
       
        String grad_pay="";
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    }
    
   
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	response.setContentType(CONTENT_TYPE);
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
             DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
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
      		
      		    if(cmd.equalsIgnoreCase("getEmpl"))
      		    {
      		    	xml = "<response><command>getEmpl</command>";
      				System.out.println("welcome to servlet");
      				int emp_id=Integer.parseInt(request.getParameter("eid"));
      				int office=Integer.parseInt(request.getParameter("offid"));
      				String sql1="select EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID="+emp_id+" and ACCOUNTING_FOR_OFFICE_ID="+office;
      				
      				
      				
      				String sql="SELECT mst.employee_id, " +
      				"  DESIGNATION_ID, " +
      				"  empname, " +
      				"  DESIGNATION " +
      				"FROM " +
      				"  (SELECT employee_id, " +
      				"    EMPLOYEE_NAME " +
      				"    ||'.' " +
      				"    ||EMPLOYEE_INITIAL AS empname, " +
      				"    DESIGNATION " +
      				"  FROM VIEW_EMPLOYEE2 " +
      				" where EMPLOYEE_ID  ="+emp_id+" " +
      				"  )mst " +
      				"JOIN " +
      				"  (SELECT EMPLOYEE_ID, OFFICE_ID, DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " +
      				"  )sub " +
      				"ON sub.EMPLOYEE_ID=mst.EMPLOYEE_ID";

      				
      				xml="";
      				
      				
      				
      				try
      				{
      					ps=con.prepareStatement(sql1);
      					rs=ps.executeQuery();
      					if(rs.next()){
      				
      				try{
      					ps=null;
      					rs=null;
      					ps=con.prepareStatement(sql);
      					rs=ps.executeQuery();
      					if(rs.next()){

      					
      						
      						xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";	
      						xml=xml+"<DESIGNATION_ID>"+rs.getInt("DESIGNATION_ID")+"</DESIGNATION_ID>";
      						xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
      						xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
      						
      	                   xml=xml+"<flag>success</flag></response>";
      	              
      					
      					}
      					
      						
      						
      						//System.out.println(xml);
      					
      				}
      				catch(Exception e){
      				System.out.println("Error is here ===>"+e);
      				}
      					}
      					
      				}
      				catch(Exception e){
      					
      				}
      			}
      		    if(cmd.equalsIgnoreCase("Addvalues"))
      		    {
      		    	xml=xml+"<response><command>Addvalues</command>";
      		    	int account_id=0;
      		    	String []   b_name;
  		    		String []  PolicyNo;
  		    		String []  Amount;
  		    		String [] months;
  		    		String [] month;
  		    		String [] year;
  		    		String [] Rem;
  		    		System.out.println("branch is---->"+account_id);
  		    		
  		    		 int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
  		    		
  		    		 int  emp_id=Integer.parseInt(request.getParameter("eid"));
  		    		b_name=request.getParameterValues("branch");
  		    		PolicyNo=request.getParameterValues("Policy");
  		    		Amount=request.getParameterValues("Amt");
  		    		months=request.getParameterValues("che_month");
  		    		  month=request.getParameterValues("mon");
  		    		  year=request.getParameterValues("yr");
  		    		Rem=request.getParameterValues("Rem");
  		    		String  Remarks=request.getParameter("Ramarks");
  		    	
      		    	try
      		    	{
      		    		String sql="DELETE FROM HRM_PAY_EMP_LIC_LINK_MST WHERE EMPLOYEE_ID =? ";
      		    		ps=con.prepareStatement(sql);
      		    		ps.setInt(1, emp_id);
      		    		ps.executeUpdate();

      		    	}
      		      catch(Exception e)
      	        	{
      			System.out.println("Error is here====>"+e);
      		        }
      		
      		    		try
      		    		{
      		    		String sq="SELECT MAX(LIC_ACCOUNT_ID) as lic_id FROM HRM_PAY_EMP_LIC_LINK_MST";
      		    		ps=con.prepareStatement(sq);
      		    		rs1=ps.executeQuery();
      		    		while(rs1.next())
      		    		{
      		    			account_id=rs1.getInt("lic_id");
      		    			
      		    		}
      		    		account_id = account_id + 1;
      		    		System.out.println("--total--->"+account_id);
      		    		
      		    		}
      		    		catch(Exception e)
      		    		{
      		    			System.out.println("Error is oo---->"+e);
      		    		}
      		    		
      		    		
      		    		/*System.out.println("txtOffId-->"+txtOffId);
      		    		System.out.println("emp_id-->"+emp_id);
      		    		System.out.println("b_name-->"+b_name);
      		    		System.out.println("PolicyNo-->"+PolicyNo);
      		    		System.out.println("Amount-->"+Amount);
      		    		System.out.println("months-->"+months);
      		    		System.out.println("month-->"+month);
      		    		System.out.println("year-->"+year);
      		    		System.out.println("Remarks-->"+Remarks);*/
      		    		
      		    		
      		    	
      		   for(int j=0;j<PolicyNo.length;j++)
      		   {
      			 String sq="SELECT  LIC_POLICY_NO,EMPLOYEE_ID FROM HRM_PAY_EMP_LIC_LINK_MST where EMPLOYEE_ID="+emp_id+" and LIC_POLICY_NO='"+PolicyNo[j]+"'";
		    		ps=con.prepareStatement(sq);
		    		rs1=ps.executeQuery();
		    		if(rs1.next())
		    		{
		    			
		    			try
	      		    	{
	      		    		String sql="UPDATE HRM_PAY_EMP_LIC_LINK_MST " +
	      		    		"SET  LIC_POLICY_NO       = ?, " +
	      		    		"  LIC_BRANCH_ID       = ?, " +
	      		    		"  AMOUNT_OF_RECOVERY  = ?, " +
	      		    		" MONTHS_OF_RECOVERY  = ?, " +
	      		    		"  RECOVERY_UPTO_MONTH = ?, " +
	      		    		"  RECOVERY_UPTO_YEAR  = ?, " +
	      		    		"  REMARKS             = ? " +
	      		    		"WHERE LIC_POLICY_NO   =? and EMPLOYEE_ID = ? ";
	                    
	      		    		 ps=con.prepareStatement(sql);
	      		    		ps.setString(1, PolicyNo[j]);
	      		    		ps.setInt(2, Integer.parseInt(b_name[j]));
	      		    		ps.setInt(3, Integer.parseInt(Amount[j]));
	      		    		ps.setString(4, months[j]);
	      		    		ps.setInt(5, Integer.parseInt(month[j]));
	      		    		ps.setInt(6, Integer.parseInt(year[j]));
	      		    		ps.setString(7, Rem[j]);
	      		    		ps.setString(8, PolicyNo[j]);
	      		    		ps.setInt(9, emp_id);
	      		    		ps.executeUpdate();
	      		    		//System.out.println(sql);
	      		    		
	      		    	}
	      		    	catch (Exception e)
	      		    	{
	      		    		System.out.println("sql error --->"+e);
	      		    	}
		    			
		    		}
		    		else
		    		{
		    			
		    			try
		    			{
		    			String sql="INSERT " +
      		    		"INTO HRM_PAY_EMP_LIC_LINK_MST " +
      		    		"  ( " +
      		    		"    LIC_ACCOUNT_ID, " +
      		    		"    EMPLOYEE_ID, " +
      		    		"    LIC_POLICY_NO, " +
      		    		"    LIC_BRANCH_ID, " +
      		    		"    AMOUNT_OF_RECOVERY, " +
      		    		"    MONTHS_OF_RECOVERY, " +
      		    		"    RECOVERY_UPTO_MONTH, " +
      		    		"    RECOVERY_UPTO_YEAR, " +
      		    		"    REMARKS, " +
      		    		"    UPDATED_BY_USER_ID, " +
      		    		"    UPDATED_DATE, " +
      		    		"    PROCESS_FLOW_ID, " +
      		    		"    UPDATED_BY_OFFICE_ID " +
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
      		    		"    ? " +
      		    		"  )";

      		    		ps=con.prepareStatement(sql);
      		    		ps.setInt(1, account_id);
      		    		ps.setInt(2, emp_id);
      		    		ps.setString(3, PolicyNo[j]);
      		    		ps.setInt(4, Integer.parseInt(b_name[j]));
      		    		ps.setInt(5, Integer.parseInt(Amount[j]));
      		    		ps.setString(6, months[j]);
      		    		ps.setInt(7, Integer.parseInt(month[j]));
      		    		ps.setInt(8, Integer.parseInt(year[j]));
      		    		ps.setString(9, Rem[j]);
      		    		ps.setInt(10, emp_id);
      		    		 ps.setTimestamp(11, ts);
      		    		 ps.setString(12, "CR");
      		    		
      		    		ps.setInt(13, txtOffId);
      		    		ps.executeUpdate();
		    		}
      		    	catch (Exception e)
      		    	{
      		    		System.out.println("sql --> error --->"+e);
      		    	}
		    			
		    			
		    		}
      		   }
      		    	
      		    		
      		    		
      		    		
      		    		 xml=xml+"<flag>SUCCESS</flag></response>";	
      		    	
      		    }
      		    if(cmd.equalsIgnoreCase("updation"))
      		    {
      		    	xml=xml+"<response><command>updation</command>";
      		    	
  		    		
 		    		
 		    		int   b_name=Integer.parseInt(request.getParameter("branch"));
 		    		
 		    		
 		    		String  PolicyNo=request.getParameter("Policy");
 		    		int  Amount=Integer.parseInt(request.getParameter("Amt"));
 		    		String  months=request.getParameter("che_month");
 		    		int  month=Integer.parseInt(request.getParameter("mon"));
 		    		int  year=Integer.parseInt(request.getParameter("yr"));
 		    		String  Remarks=request.getParameter("Ramarks");
 		    	
 		    		System.out.println("b_name------>"+b_name);
 		    		System.out.println("PolicyNo------>"+PolicyNo);
 		    		System.out.println("Amount------>"+Amount);
 		    		System.out.println("month------>"+month);
 		    		System.out.println("year------>"+year);
 		    		System.out.println("Remarks------>"+Remarks);
 		    		
      		    	
      		    }
      		    if(cmd.equalsIgnoreCase("deletion"))
      		    {
      		    	
           		    	xml=xml+"<response><command>deletion</command>";
           		    	
       		    	//	String[]  PolicyNo;
      		    		
           		     int  emp_id=Integer.parseInt(request.getParameter("eid"));
   		    		
           		  String	PolicyNo=request.getParameter("Policy");
   		    	 
      		    		try
      		    		{
      		    			String sql="DELETE FROM HRM_PAY_EMP_LIC_LINK_MST WHERE EMPLOYEE_ID =? AND LIC_POLICY_NO = ?";

      		    			ps=con.prepareStatement(sql);
      		    			ps.setInt(1,emp_id );
      		    			ps.setString(2, PolicyNo);
      		    			ps.executeUpdate();
      		    			
      		    			xml=xml+"<flag>SUCCESS</flag></response>";	
      		    		}
        		  
      		    		catch(Exception e)
      		    		{
      		    			System.out.println("Error====>"+e);
      		    		}
        		   }	
      		    
      		    if(cmd.equalsIgnoreCase("getDetails"))
      		    {
      		    	xml=xml+"<response><command>getDetails</command>";
      		    	try
      		    	{
      		    		int e_id=Integer.parseInt(request.getParameter("eid"));
      		    		
      		    		String sql="SELECT mst.EMPLOYEE_ID, " +
      		    		"  LIC_POLICY_NO, " +
      		    		"  MST.LIC_BRANCH_ID, " +
      		    		"  AMOUNT_OF_RECOVERY, " +
      		    		"  MONTHS_OF_RECOVERY, " +
      		    		"  RECOVERY_UPTO_MONTH, " +
      		    		"  RECOVERY_UPTO_YEAR, " +
      		    		"  LIC_BRANCH_NAME, " +
      		    		"  REMARKS, " +
      		    		"  empname, " +
      		    		"  DESIGNATION " +
      		    		"FROM " +
      		    		"  (SELECT EMPLOYEE_ID, " +
      		    		"    LIC_POLICY_NO, " +
      		    		"    LIC_BRANCH_ID, " +
      		    		"    AMOUNT_OF_RECOVERY, " +
      		    		"    MONTHS_OF_RECOVERY, " +
      		    		"    RECOVERY_UPTO_MONTH, " +
      		    		"    RECOVERY_UPTO_YEAR, " +
      		    		"    REMARKS " +
      		    		"  FROM HRM_PAY_EMP_LIC_LINK_MST " +
      		    		"  WHERE EMPLOYEE_ID= ? " +
      		    		"  )MST " +
      		    		"JOIN " +
      		    		"  (SELECT LIC_BRANCH_ID, LIC_BRANCH_NAME FROM HRM_PAY_LIC_BRANCH_MST " +
      		    		"  )SUB " +
      		    		"ON SUB.LIC_BRANCH_ID=MST.LIC_BRANCH_ID " +
      		    		"LEFT OUTER JOIN " +
      		    		"  (SELECT EMPLOYEE_ID, " +
      		    		"    EMPLOYEE_INITIAL " +
      		    		"    || '.' " +
      		    		"    || EMPLOYEE_NAME AS empname, " +
      		    		"    DESIGNATION " +
      		    		"  FROM VIEW_EMPLOYEE2 " +
      		    		"  ) sub1 " +
      		    		"ON sub1.EMPLOYEE_ID=mst.EMPLOYEE_ID " +
      		    		"ORDER BY LIC_BRANCH_ID DESC";
      		    		
      		    		ps=con.prepareStatement(sql);
      		    		ps.setInt(1, e_id);
      		    		rs=ps.executeQuery();
      		    		while(rs.next())
      		    		{
      		    	      xml=xml+"<count><EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
                       	  xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
                       	  xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
                          xml=xml+"<LIC_BRANCH_NAME>"+rs.getString("LIC_BRANCH_NAME")+"</LIC_BRANCH_NAME>";
                       	  xml=xml+"<LIC_POLICY_NO>"+rs.getString("LIC_POLICY_NO")+"</LIC_POLICY_NO>";
                       	  xml=xml+"<LIC_BRANCH_ID>"+rs.getInt("LIC_BRANCH_ID")+"</LIC_BRANCH_ID>";
                       	  xml=xml+"<AMOUNT_OF_RECOVERY>"+rs.getInt("AMOUNT_OF_RECOVERY")+"</AMOUNT_OF_RECOVERY>";
                       	  xml=xml+"<MONTHS_OF_RECOVERY>"+rs.getString("MONTHS_OF_RECOVERY")+"</MONTHS_OF_RECOVERY>";
                       	  xml=xml+"<RECOVERY_UPTO_MONTH>"+rs.getInt("RECOVERY_UPTO_MONTH")+"</RECOVERY_UPTO_MONTH>";
                       	  xml=xml+"<RECOVERY_UPTO_YEAR>"+rs.getInt("RECOVERY_UPTO_YEAR")+"</RECOVERY_UPTO_YEAR>";
                       	  xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS></count>";
      		    		}
      		    		  xml=xml+"<flag>SUCCESS</flag></response>";	

      		    	}
      		    	catch(Exception e)
      		    	{
      		    		 xml=xml+"<flag>Fail</flag></response>";	
      		    		System.out.println("Error is=====>"+e);
      		    	}
      		    }
      		   
      		  
         	}
             
         	catch(Exception e)
         	{
         		System.out.println("ERROR is here--->"+e);
         	}
         	System.out.println(xml);
    		out.println(xml);
    	  out.close();
}
    
}
