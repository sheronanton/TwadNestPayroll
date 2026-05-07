package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.ResourceBundle;
import java.sql.*;
import java.text.SimpleDateFormat;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Hrm_mst_deput_employees
 */
public class Hrm_mst_deput_employees_edit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    private Connection connection=null;
    private  PreparedStatement statement=null;
    
   
	  public void init(ServletConfig config) throws ServletException {
	        super.init(config);
	        try
	                  {
	        				ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                         String ConnectionString="";
	                        
	                         String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
	                         String strdsn=rs.getString("Config.DSN");
	                         String strhostname=rs.getString("Config.HOST_NAME");
	                         String strportno=rs.getString("Config.PORT_NUMBER");
	                         String strsid=rs.getString("Config.SID");
	                         String strdbusername=rs.getString("Config.USER_NAME");
	                         String strdbpassword=rs.getString("Config.PASSWORD");
	                           
//	                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	                          Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
	              try
	              {
	                statement=connection.prepareStatement("update HRM_MST_DEPUTN_EMPLOYEES set Deputationist_Name=?,DEPUTATIONIST_INITIAL=?,DEPUTATIONIST_PREFIX=?,GPF_NUMBER=?,PAN_NO=?,DATE_OF_BIRTH=?,GENDER=?,is_handicapped=?,OTHER_DEPT_ID=?,OTHER_DEPT_OFFICE_ID=?,DATE_OF_JOINING=?,POSTING_ORDER_NO=?,POSTING_ORDER_DATE=?,Initital_DeptnPeriod_Months=?,REMARKS=?,DES_IN_PARENT_DEPT=?, DES_IN_TWAD=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? where DEPUTATIONIST_ID=?");
	               
	                //connection.clearWarnings();
	              
	              }
	              catch(SQLException e)
	              {
	                  System.out.println("Exception in creating statement:"+e);
	              }          
	           }
	          catch(Exception e)
	          {
	             System.out.println("Exception in openeing connection:"+e);
	          }

	    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try{
			  response.setHeader("Cache-Control","no-cache");
		         HttpSession session=request.getSession(false);
		         try
		         {            
		             if(session==null)
		             {
		                 System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
		                 response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
		                return;
		             }
		             System.out.println(session);
		                 
		         }catch(Exception e)
		         {
		            System.out.println("Redirect Error :"+e);
		         }
		    
	 String update_user=(String)session.getAttribute("user_id");
		response.setContentType("text/xml");
		PrintWriter out=response.getWriter();

		String id=request.getParameter("id");
		String name_prf=request.getParameter("name_prf");
		
		String name_initial=request.getParameter("name_initial");
		String name=request.getParameter("name");
		
		String department=request.getParameter("department");
		String off_deput=request.getParameter("off_deput");

		String desg_prnt=request.getParameter("desg_prnt");
		String desg_service=request.getParameter("desg_service");
	 	
		String desg_twad=request.getParameter("desg_twad");
		String doj=request.getParameter("doj");
		
		String post_or_no=request.getParameter("post_or_no");
		String pod=request.getParameter("pod");
		
		String int_perio_dept=request.getParameter("int_perio_dept");
		String gender=request.getParameter("gender");

		String hadicapped=request.getParameter("hadicapped");
		String dob=request.getParameter("dob");

		String pan_no=request.getParameter("pan");
		String gpf=request.getParameter("gpf");
		String Remarks=request.getParameter("remark");

		java.sql.Date f1=null;  
		System.out.println("before converting date");
	    String dateString1 = doj;
	  SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
	    java.util.Date d1;                    
	    d1 = dateFormat1.parse(doj.trim());
	    dateFormat1.applyPattern("yyyy-MM-dd");
	    dateString1 = dateFormat1.format(d1);
	    f1 = java.sql.Date.valueOf(dateString1);
	     System.out.println(f1);
	     
	     java.sql.Date f2=null;  
	     System.out.println("before converting date");
	     String dateString2 = pod;
	     SimpleDateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
	     java.util.Date d2= dateFormat2.parse(pod.trim());
	     dateFormat2.applyPattern("yyyy-MM-dd");
	     dateString2 = dateFormat2.format(d2);
	      f2 = java.sql.Date.valueOf(dateString2);
	      
	      System.out.println(f2); 
	      
	      java.sql.Date f3=null;  
			 System.out.println("before converting date");
	      String dateString3 = dob;
	      SimpleDateFormat dateFormat3 = new SimpleDateFormat("dd/MM/yyyy");
	      java.util.Date d3;                    
	      d3 = dateFormat3.parse(dob.trim());
	      dateFormat3.applyPattern("yyyy-MM-dd");
	      dateString3 = dateFormat3.format(d3);
	       f3 = java.sql.Date.valueOf(dateString3);
	       System.out.println(f3);
	       Timestamp  t= new Timestamp(System.currentTimeMillis());
	       
  //-----------------------------------------------------------------
	       
	       statement.setString(1,name);
	       statement.setString(2,name_initial);
	       statement.setString(3,name_prf);
	       statement.setString(4, gpf);
	       statement.setString(5,pan_no);
	       statement.setDate(6,f3);
	       statement.setString(7, gender);
	       statement.setString(8,hadicapped);
	       statement.setString(9, department);
	       
	       statement.setInt(10,Integer.parseInt(off_deput));
	       statement.setDate(11,f1);
	       statement.setString(12,post_or_no);
	       statement.setDate(13,f2);
	       statement.setInt(14,Integer.parseInt(int_perio_dept));
	       statement.setString(15,Remarks);
	       statement.setString(16,desg_prnt);
	       statement.setString(17,desg_twad);
	      
	       statement.setString(18,update_user);
	       statement.setTimestamp(19, new Timestamp(System.currentTimeMillis()));
	       statement.setInt(20,Integer.parseInt(id));
	       
//-------------------------------------------------------------------
	       int status= statement.executeUpdate();
		if(status==1)
		{
		out.println("<update>");
		out.println("<status>success</status> </update>");
		}
		else
		{
			out.println("<update>");
			out.println("<status>Fail</status> </update>");
		}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		// out.close();
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request,response);
	}

}

