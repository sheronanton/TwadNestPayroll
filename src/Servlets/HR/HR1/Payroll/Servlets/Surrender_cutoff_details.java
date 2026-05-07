package Servlets.HR.HR1.Payroll.Servlets;


import Servlets.Security.classes.UserProfile;
import java.io.*;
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

public class Surrender_cutoff_details extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 File reportFile=null;
   	     Connection connection=null;
     	 PrintWriter out=response.getWriter();
     try {
    	 LoadDriver driver = new LoadDriver();
 		 connection = driver.getConnection();                       
     }
     catch(Exception e) {
         System.out.println("Exception in connection..."+e);
     }   
 	PreparedStatement ps=null;
     DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
     
		java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				
				e1.printStackTrace();
			}
		
		
		
		HttpSession session = request.getSession(false);
		
	
		String updatedby = (String) session.getAttribute("UserId");    
        
  
              try
             {
                 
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
     		String xml="";
     		xml="<response>";
             int netamount=0;
             String output="",pay_group="",pay_subgroup="",header="",presentdate="",incrementdate="";
             int unit_id=0,txtOffId=0,increment_qtr=0; 
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             
             try {
            	 String command=request.getParameter("command");
            	 if(command.equalsIgnoreCase("getemployee"))
            	 {
            		 xml=xml+"<command>getemployee</command>";
            		 int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
            		 int emp_id=Integer.parseInt(request.getParameter("emp_id"));
            		 
            		 String sql="SELECT employee_name, " +
            		 "  DESIGNATION,flag " +
            		 "FROM " +
            		 "  (SELECT MIN(flag) as flag , " +
            		 "    employee_id " +
            		 "  FROM " +
            		 "    (SELECT employee_id, " +
            		 "      0 AS flag " +
            		 "    FROM hrm_pay_bill_group_emp_link " +
            		 "    WHERE employee_id           ="+emp_id+" " +
            		 "    AND accounting_for_office_id="+acc_off_id+" " +
            		 "    UNION " +
            		 "    SELECT employee_id, " +
            		 "      1 AS flag " +
            		 "    FROM hrm_pay_detached_emp_mst " +
            		 "    WHERE employee_id="+emp_id+" " +
            		 "    AND OFFICE_ID    ="+acc_off_id+" " +
            		 "    AND detachment_id= " +
            		 "      (SELECT MAX(detachment_id) " +
            		 "      FROM hrm_pay_detached_emp_mst " +
            		 "      WHERE employee_id="+emp_id+" " +
            		 "      ) " +
            		 "    ) " +
            		 "  GROUP BY employee_id " +
            		 "  ) mst " +
            		 "JOIN " +
            		 "  (SELECT EMPLOYEE_ID, " +
            		 "    EMPLOYEE_NAME " +
            		 "    || '.' " +
            		 "    || EMPLOYEE_INITIAL AS employee_name, " +
            		 "    DESIGNATION " +
            		 "  FROM VIEW_EMPLOYEE2 " +
            		 "  ) emp " +
            		 "ON mst.employee_id =emp.employee_id" ;
            		 ps=connection.prepareStatement(sql);
            		ResultSet rs=ps.executeQuery();
            		if(rs.next())
            		{
            			xml=xml+"<flag>success</flag><employee_name>"+rs.getString("employee_name")+"</employee_name>";
            			xml=xml+"<design>"+rs.getString("DESIGNATION")+"</design>";
            			xml=xml+"<empstatus>"+rs.getInt("flag")+"</empstatus>";
            			
            		}
            		else
            		{
            			xml=xml+"<flag>failure</flag>";
            		}
            		
            	 }
            	 if(command.equalsIgnoreCase("Add"))
            	 {
            		 xml=xml+"<command>Add</command>";
            	     int employee=Integer.parseInt(request.getParameter("txtEmployeeid"));
            	     String cutoffdate=request.getParameter("last_surrender_dt");
            	     String remark=request.getParameter("remark");  
            	     int office_id=Integer.parseInt(request.getParameter("office_id"));
            	     
            	     
            	     String sql="INSERT " 
            	     +"INTO HRM_PAY_EL_SUR_CUTOFF_MST " 
            	     +"  ( " 
            	     +"    EMPLOYEE_ID, " 
            	     +"    LAST_SURRENDER_DATE, " 
            	     +"    REMARKS, " 
            	     +"    UPDATED_BY_USER_ID, " 
            	     +"    UPDATED_DATE, " 
            	     +"    PROCESS_FLOW_ID, " 
            	     +"    OFFICE_ID " 
            	     +"  ) " 
            	     +"  VALUES " 
            	     +"  ( " 
            	     +"    ?, " 
            	     +"    to_date(?,'dd/mm/yyyy'), " 
            	     +"    ?, " 
            	     +"    ?, " 
            	     +"    ?, " 
            	     +"    ?, " 
            	     +"    ? " 
            	     +"  )";

            	     
            	    PreparedStatement psmt=connection.prepareStatement(sql);
            	    psmt.setInt(1,employee);
            	    psmt.setString(2, cutoffdate);
            	    psmt.setString(3, remark);
            	    psmt.setString(4, updatedby);
            	    psmt.setTimestamp(5, ts);
            	    psmt.setString(6, "CR");
            		psmt.setInt(7, office_id);
            		psmt.execute();
            		
            		 xml=xml+"<flag>success</flag>";
            		 
            		 
            	 }
            	 else if(command.equalsIgnoreCase("Update"))
            	 {
            		 xml=xml+"<command>Update</command>";
            	     int employee=Integer.parseInt(request.getParameter("txtEmployeeid"));
            	     String cutoffdate=request.getParameter("last_surrender_dt");
            	     String remark=request.getParameter("remark");  
            	     int office_id=Integer.parseInt(request.getParameter("office_id"));
            	     
            	     
            	     String sql="UPDATE HRM_PAY_EL_SUR_CUTOFF_MST " 
		            	    	    +"SET LAST_SURRENDER_DATE = to_date(?,'dd/mm/yyyy'), " 
									+"  REMARKS               = ?, " 
									+"  UPDATED_BY_USER_ID    = ?, " 
									+"  UPDATED_DATE          = ?, " 
									+"  PROCESS_FLOW_ID       = 'MD', " 
									+"  OFFICE_ID             = ? " 
									+"  WHERE EMPLOYEE_ID       = ?";
		            PreparedStatement pstmt=connection.prepareStatement(sql);
		            pstmt.setString(1, cutoffdate);
		            pstmt.setString(2, remark);
		            pstmt.setString(3, updatedby);
		            pstmt.setTimestamp(4, ts);
           	        pstmt.setInt(5, office_id);
           	        pstmt.setInt(6, employee);
            	     
            	    pstmt.execute();
           	        xml=xml+"<flag>success</flag>";
            	        
            	     
            	     
            	     
            	     
            	     
            	     
            	     
            	     
            	 }
            	 else if(command.equalsIgnoreCase("GetDate"))
            	 {
            		 int count=0;
            		 String surdate="";
            		 xml=xml+"<command>GetDate</command>";
            		 int emp_id=Integer.parseInt(request.getParameter("emp_id"));
            		 String sql2="select count(*) from hrm_pay_el_sur_pay_details where employee_id="+emp_id+" and process_flow_id<>'FR'";
            		 Statement stmt1=connection.createStatement();
            		 ResultSet rs1=stmt1.executeQuery(sql2);
            		 if(rs1.next())
            			  count=rs1.getInt(1);
            		 
            		 

            		 String sql="select  TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') AS surrenderdate from HRM_PAY_EL_SUR_MST where employee_id="+emp_id;
            		 System.out.println("Ssql :"+sql);
            	     Statement stmt=connection.createStatement();
            	     ResultSet rs =stmt.executeQuery(sql);
            	     if(rs.next())
            	     {
            	    	     surdate=rs.getString("surrenderdate") ;
            	             xml=xml+"<surrenderdate>"+surdate+"</surrenderdate>";            	             
            	     }
            	     else
            	    	 xml=xml+"<surrenderdate>empty</surrenderdate>";
            		
            
            		 xml=xml+"<count>"+count+"</count>";
            	     xml=xml+"<flag>success</flag>"; 
            	     
            	 }
            	 else if(command.equalsIgnoreCase("delete"))
            	 {
            		 
            		 xml=xml+"<command>Delete</command>";
            		 int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
            		 
            		 String sql="delete from HRM_PAY_EL_SUR_CUTOFF_MST where employee_id="+txtEmployeeid;
            		 Statement stmt=connection.createStatement();
            		 stmt.executeQuery(sql);
	 
            		 xml=xml+"<flag>success</flag>"; 
            		 
            		 
            		 
            	 }
            	 
            	 
            	 else if(command.equalsIgnoreCase("Get"))
            	 {
            		 xml=xml+"<command>Get</command>";
            		 int Office_id=Integer.parseInt(request.getParameter("office_id"));
            		 String sql="SELECT EMPLOYEE_ID, " 
            		 +"  surrenderdate, " 
            		 +"  REMARKS, " 
            		 +"  PROCESS_FLOW_ID, " 
            		 +"  employee_name, " 
            		 +"  designation " 
            		 +"FROM( " 
            		 +"  (SELECT EMPLOYEE_ID, " 
            		 +"    TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') AS surrenderdate, " 
            		 +"    REMARKS, " 
            		 +"    PROCESS_FLOW_ID " 
            		 +"  FROM HRM_PAY_EL_SUR_CUTOFF_MST where OFFICE_ID="+Office_id 
            		 +"  ) cutoff " 
            		 +"JOIN " 
            		 +"  (SELECT employee_id,employee_name FROM hrm_mst_employees " 
            		 +"  ) emp " 
            		 +"ON cutoff.employee_id=emp.employee_id " 
            		 +"JOIN " 
            		 +"  (SELECT employee_id,designation_id FROM hrm_emp_current_posting " 
            		 +"  ) post " 
            		 +"ON post.employee_id=emp.employee_id " 
            		 +"JOIN " 
            		 +"  (SELECT designation_id,designation FROM hrm_mst_designations " 
            		 +"  ) desig " 
            		 +"ON desig.designation_id=post.designation_id)";
 System.out.println("sql-------"+sql);
            		 Statement stmt=connection.createStatement();
            		 ResultSet rs=stmt.executeQuery(sql);
            		 while(rs.next())
            		 {
            			 xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
            			 xml=xml+"<surrenderdate>"+rs.getString("surrenderdate")+"</surrenderdate>";
            			 xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
            			 xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
            			 xml=xml+"<employee_name>"+rs.getString("employee_name")+"</employee_name>";
            			 xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
            			 
		 
            		 }
            		 
            		 xml=xml+"<flag>success</flag>"; 
            		 
            		 
            		 
            	 }
            	 else if(command.equalsIgnoreCase("edit"))
            	 {
            		 xml=xml+"<command>edit</command>";
            		 int emp_id=Integer.parseInt(request.getParameter("txtEmployeeid"));
            		 
            		 String sql="SELECT EMPLOYEE_ID,  TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') AS surrenderdate,  REMARKS,PROCESS_FLOW_ID FROM HRM_PAY_EL_SUR_CUTOFF_MST where employee_id="+emp_id;
            		 
            		 Statement stmt=connection.createStatement();
            		 ResultSet rs=stmt.executeQuery(sql);
            		 while (rs.next())
            		 {
            		 
            			 xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
            			 xml=xml+"<surrenderdate>"+rs.getString("surrenderdate")+"</surrenderdate>";
            			 xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
            			 xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
            			 
            			 
            		 }
            		 xml=xml+"<flag>success</flag>"; 
            		 
            		 
            	 }
            	 else if(command.equalsIgnoreCase("Validate"))
            	 {


            		 xml=xml+"<command>Validate</command>";
            	     int employee=Integer.parseInt(request.getParameter("txtEmployeeid"));
            	     String cutoffdate=request.getParameter("last_surrender_dt");
            	     String remark=request.getParameter("remark");  
            	     int office_id=Integer.parseInt(request.getParameter("office_id"));
            	     
            	     
            	     String sql="UPDATE HRM_PAY_EL_SUR_CUTOFF_MST " 
		            	    	    +"SET LAST_SURRENDER_DATE = to_date(?,'dd/mm/yyyy'), " 
									+"  REMARKS               = ?, " 
									+"  UPDATED_BY_USER_ID    = ?, " 
									+"  UPDATED_DATE          = ?, " 
									+"  PROCESS_FLOW_ID       = 'FR', " 
									+"  OFFICE_ID             = ? " 
									+"  WHERE EMPLOYEE_ID       = ?";
		            PreparedStatement pstmt=connection.prepareStatement(sql);
		            pstmt.setString(1, cutoffdate);
		            pstmt.setString(2, remark);
		            pstmt.setString(3, updatedby);
		            pstmt.setTimestamp(4, ts);
           	        pstmt.setInt(5, office_id);
           	        pstmt.setInt(6, employee);
            	     
            	     pstmt.execute();
           	        xml=xml+"<flag>success</flag>";
            	        

            		 
            		 
            	 }
             }
         	catch(Exception e)
         	{
         		e.printStackTrace();
         	}
         	xml=xml+"</response>";
    		System.out.println(xml);
    		out.println(xml);
    		out.close();   
}
}
