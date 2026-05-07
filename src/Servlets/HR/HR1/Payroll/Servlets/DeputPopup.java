package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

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
public class DeputPopup extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    private Connection connection=null;
    private  PreparedStatement statement=null;
    ResultSet  rset=null;
    
    
   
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
	                statement=connection.prepareStatement("select DEPUTATIONIST_ID,DEPUTATIONIST_NAME,DEPUTATIONIST_INITIAL,DEPUTATIONIST_PREFIX,POSTING_ORDER_DATE,DES_IN_TWAD from HRM_MST_DEPUTN_EMPLOYEES where OTHER_DEPT_ID=?");
	               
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
		    
	
		response.setContentType("text/xml");
		PrintWriter out=response.getWriter();

		
		String department=request.getParameter("department");
		statement.setString(1,department);
		
	     rset= statement.executeQuery();
	       
		
	     out.println("<popup>");
		out.println("<status>success</status>");
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		while(rset.next())
		{
			
		 out.println("<employee id=\""+rset.getInt("DEPUTATIONIST_ID")+"\" desgTwad=\""+rset.getString("DES_IN_TWAD")+"\" Orderdate=\""+dateFormat.format(rset.getDate("POSTING_ORDER_DATE"))+"\">");
		 out.println(rset.getString("DEPUTATIONIST_PREFIX")+" "+rset.getString("DEPUTATIONIST_INITIAL")+"."+rset.getString("DEPUTATIONIST_NAME"));
		 out.println("</employee>");
			
		}
		out.println("</popup>");
		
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

