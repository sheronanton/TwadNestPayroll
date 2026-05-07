package Servlets.HR.HR1.Leave.Servlets;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import javax.servlet.*;
import javax.servlet.http.*;

import java.io.PrintWriter;
import java.io.IOException;
import java.util.ResourceBundle;
import java.sql.*;
import java.util.*;

public class leave_combo extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	
    /**
     * @see HttpServlet#HttpServlet()
     */
	private Connection connection=null;
    private PreparedStatement statement=null,pstmt=null;
    Statement stmt=null,stmt2=null;
    private ResultSet rset=null,rset1=null,rset_up=null,rset2=null;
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
	                statement=connection.prepareStatement(
	                		"SELECT * " +
	                		"FROM hrm_leave_appln_trn, " +
	                		"  HRM_LEAVE_TYPES_MST " +
	                		"WHERE HRM_LEAVE_APPLN_TRN.LEAVE_TYPE_ID  = HRM_LEAVE_TYPES_MST.LEAVE_TYPE_CODE " +
	                		"AND HRM_LEAVE_APPLN_TRN.PROCESS_FLOW_ID <>'FR' " +
	                		"AND HRM_LEAVE_APPLN_TRN.LEAVE_APPLN_SLNO =?");
	                pstmt=connection.prepareStatement("SELECT * " +
	                		"FROM hrm_leave_appln_trn, " +
	                		"  HRM_LEAVE_TYPES_MST " +
	                		"WHERE HRM_LEAVE_APPLN_TRN.LEAVE_TYPE_ID = HRM_LEAVE_TYPES_MST.LEAVE_TYPE_CODE " +
	                		"AND HRM_LEAVE_APPLN_TRN.LEAVE_APPLN_SLNO     =?");
	              //  pstmt=connection.prepareStatement("select * from HRM_MST_DEPUTN_EMPLOYEES where DEPUTATIONIST_ID=?");
	                //connection.clearWarnings();
	                System.out.println("done");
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
		response.setContentType("text/xml");
		PrintWriter out=response.getWriter();
		String serv=request.getParameter("serv");
		 String op=request.getParameter("key");
		 
		 System.out.println(op+""+serv);
		 if(serv.equals("dept"))
		 {
		 try{
		
      statement.setString(1,op);

	 rset=statement.executeQuery();

	 out.write("<result>");
	 String res="",res1="";
	 
	 while(rset.next())
	 {
		 res1=rset.getString("LEAVE_TYPE_NAME");
		 res=rset.getString("LEAVE_TYPE_ID");
		
		 System.out.println(res);
		 out.write("<dprt> <place id=\""+res+"\""+"> "+res1+"</place> </dprt> ");
	 }
	 out.write("</result>");
		 }
		 catch(Exception e)
		 {
			 System.out.println(e);
		 }
	}
		 else
			{
			 if(serv.equals("desg"))
			 {
				 System.out.println("Inside desg....");	
				 try{
					System.out.println(op);	
					pstmt.setString(1,op);

					 rset=pstmt.executeQuery();

					 out.write("<result>");
					 String res="",res1="";
					 
					 while(rset.next())
					 {
						 res1=rset.getString("LEAVE_TYPE_NAME");
						 res=rset.getString("LEAVE_TYPE_ID");
						
						 System.out.println(res);
							out.write("<service> <desg id=\"" + res + "\""
									+ "> " + res + "</desg> </service> ");
					 }
					 out.write("</result>");
						 }
						 catch(Exception e)
						 {
							 System.out.println(e);
						 }
					}
		
			
			 
			 
			}
		 out.close();
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request,response);
	}

}
