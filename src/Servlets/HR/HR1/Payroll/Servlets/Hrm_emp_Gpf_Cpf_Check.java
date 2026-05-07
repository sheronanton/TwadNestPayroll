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

public class Hrm_emp_Gpf_Cpf_Check extends HttpServlet {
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
     		String xml="";
     		xml="<response>";
             int netamount=0;
             String output="",pay_group="",pay_subgroup="",header="",presentdate="",incrementdate="";
             int unit_id=0,txtOffId=0,increment_qtr=0; 
             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
             
             try {
            	 String command=request.getParameter("command");
            	 
            	 if(command.equalsIgnoreCase("GPFCPF"))
            	 {
            		 xml=xml+"<command>GetGPFCPF</command>";
            	 String payelement=request.getParameter("PAY_ELEMENT_ID");
            	 int salary_year=Integer.parseInt(request.getParameter("salary_year"));
            	 int salary_month=Integer.parseInt(request.getParameter("salary_month"));
            	 int employee=Integer.parseInt(request.getParameter("employee"));
            	 if(payelement.equalsIgnoreCase("D01"))
            	 {
            		 PreparedStatement ps=connection.prepareStatement("select hrm_pay_check_min_gpf(?,?,?) ");
            		 ps.setInt(1, employee);
            		 ps.setInt(2,salary_year);
            		 ps.setInt(3,salary_month);
            		 ResultSet rs=ps.executeQuery();
            		 if(rs.next())
            			 netamount=rs.getInt(1);
            		 
            		 System.out.println("netamount");
            		 xml=xml+"<amount>"+netamount+"</amount>";
            		 
            		 
            	 }
            	 else if(payelement.equalsIgnoreCase("D05"))
            	 {PreparedStatement ps=connection.prepareStatement("select hrm_pay_check_min_cps(?,?,?) ");
        		 ps.setInt(1, employee);
        		 ps.setInt(2,salary_year);
        		 ps.setInt(3,salary_month);
        		 ResultSet rs=ps.executeQuery();
        		 if(rs.next())
        			 netamount=rs.getInt(1);
        		 
        		 System.out.println("netamount");
        		 xml=xml+"<amount>"+netamount+"</amount>";
            		 
            	 }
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
