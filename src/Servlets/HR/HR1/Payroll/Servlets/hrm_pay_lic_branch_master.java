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

public class hrm_pay_lic_branch_master extends HttpServlet {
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
      		    	
      		    	int brc_id=0;
      		    	
      		    	int brc_ids=0;
      		    	try
      		    	{
      		    		try
      		    		{
      		    		String sq="SELECT MAX(LIC_BRANCH_ID) FROM HRM_PAY_LIC_BRANCH_MST";
      		    		ps=con.prepareStatement(sq);
      		    		rs1=ps.executeQuery();
      		    		while(rs1.next())
      		    		{System.out.println("inside before id===>");
      		    			 brc_id=rs1.getInt(1);
      		    			System.out.println("inside Branch id===>");
      		    		}
      		    		 brc_id = brc_id + 1;
      		    		}
      		    		catch(Exception e)
      		    		{
      		    			System.out.println("Error is oo---->"+e);
      		    		}
      		    		
      		    		
      		    		
      		    		System.out.println("Max Branch id===>"+brc_id);
      		    		//int brc_id=1;
      		    		
      		    		String Branch_name=request.getParameter("Branch_name");
          		    	String Add_1=request.getParameter("Add_1");
          		    	String Add_2=request.getParameter("Add_2");
          		    	String Add_3=request.getParameter("Add_3");
          		    	String dist=request.getParameter("dist");
          		    	String Pincode=request.getParameter("Pincode");
          		    	String Remarks=request.getParameter("Remarks");
          		    	String txtOffId=request.getParameter("txtOffId");
          		    	
          		    	System.out.println("txtOffId------>"+txtOffId);
          		    	System.out.println("Remarks------>"+Remarks);
          		    	System.out.println("Pincode------>"+Pincode);
          		    	System.out.println("dist------>"+dist);
          		    	System.out.println("Add_1------>"+Add_1);
          		    	System.out.println("Branch_name------>"+Branch_name);
          		    	
      String sql="INSERT " +
      "INTO HRM_PAY_LIC_BRANCH_MST " +
      "  ( " +
      "    LIC_BRANCH_ID, " +
      "    LIC_BRANCH_NAME, " +
      "    LIC_BRANCH_ADDR1, " +
      "    LIC_BRANCH_ADDR2, " +
      "    LIC_BRANCH_ADDR3, " +
      "    LIC_BRANCH_PINCODE, " +
      "    REMARKS, " +
      "    UPDATED_BY_USER_ID, " +
      "    UPDATED_BY_OFFICE_ID, " +
      "    UPDATED_DATE, " +
      "    PROCESS_FLOW_ID, " +
      "    DISTRICT " +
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
      "    ? " +
      "  )";
      
 ps=con.prepareStatement(sql);
 
 ps.setInt(1, brc_id);
 ps.setString(2, Branch_name);
 ps.setString(3, Add_1);
 ps.setString(4, Add_2);
 ps.setString(5, Add_3);
 ps.setString(6, Pincode);
 ps.setString(7, Remarks);
 ps.setString(8, updatedby);
 ps.setString(9, txtOffId);
 ps.setTimestamp(10, ts);
 ps.setString(11, "CR");
 ps.setString(12,dist);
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
      		    	try
      		    	{
      		    		int branch_id=Integer.parseInt(request.getParameter("branch_id"));
      		    		String Branch_name=request.getParameter("Branch_name");
          		    	String Add_1=request.getParameter("Add_1");
          		    	String Add_2=request.getParameter("Add_2");
          		    	String Add_3=request.getParameter("Add_3");
          		    	String dist=request.getParameter("dist");
          		    	String Pincode=request.getParameter("Pincode");
          		    	String Remarks=request.getParameter("Remarks");
          		    	
      		    		
      		    		String sql="UPDATE HRM_PAY_LIC_BRANCH_MST " +
      		    		"SET LIC_BRANCH_NAME    = ?, " +
      		    		" LIC_BRANCH_ADDR1   = ?, " +
      		    		" LIC_BRANCH_ADDR2   = ?, " +
      		    		" LIC_BRANCH_ADDR3   = ?, " +
      		    		" LIC_BRANCH_PINCODE = ?, " +
      		    		" REMARKS            = ?, " +
      		    		" DISTRICT           = ? " +
      		    		"WHERE LIC_BRANCH_ID    = ?";
      		    		
      		    		ps=con.prepareStatement(sql);
      		    		ps.setString(1, Branch_name);
      		    		ps.setString(2, Add_1);
      		    		 ps.setString(3, Add_2);
      		    		 ps.setString(4, Add_3);
      		    		 ps.setString(5, Pincode);
      		    		 ps.setString(6, Remarks);
      		    		 ps.setString(7, dist);
      		    		 ps.setInt(8, branch_id);
      		    		 ps.executeUpdate();
      		    		xml=xml+"<flag>SUCCESS</flag></response>";		  
      		    	}
      		    	catch(Exception e)
      		    	{
      		    		System.out.println("Sql Error is===>"+e);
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
