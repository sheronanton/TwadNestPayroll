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

public class create_deputation1 extends HttpServlet {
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
	                statement=connection.prepareStatement("SELECT * " +
	                		"FROM hrm_leave_appln_trn, " +
	                		"  HRM_LEAVE_TYPES_MST " +
	                		"WHERE HRM_LEAVE_APPLN_TRN.LEAVE_TYPE_ID = HRM_LEAVE_TYPES_MST.LEAVE_TYPE_CODE " +
	                		"AND HRM_LEAVE_APPLN_TRN.EMPLOYEE_ID     =?");
	                pstmt=connection.prepareStatement("select LEAVE_APPLN_SLNO,LEAVE_TYPE_ID from HRM_LEAVE_APPLN_TRN where LEAVE_TYPE_ID=? ORDER BY LEAVE_APPLN_SLNO");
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
		 res1=rset.getString("LEAVE_TYPE_ID");
		 res=rset.getString("LEAVE_TYPE_ID");
		
		 System.out.println(res);
		 out.write("<dprt> <place id=\""+res1+"\""+"> "+res+"</place> </dprt> ");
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
						 res1=rset.getString("LEAVE_TYPE_ID");
						 res=rset.getString("LEAVE_APPLN_SLNO");
						
						 System.out.println(res);
							out.write("<service> <desg id=\"" + res + "\""
									+ "> " + res1 + "</desg> </service> ");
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
				 if(serv.equals("update"))
				 {
					 try{
					 pstmt.setString(1,op);
					 rset_up=pstmt.executeQuery();
				System.out.println(rset_up.findColumn("DEPUTATIONIST_ID"));
					 if(rset_up.next())
					 {
					 out.println("<update>");
						out.println("<status>success</status>");
						
					 for(int i=1;i<=21;i++)
					 {
					 out.println("<details>");
					 if(i==rset_up.findColumn("POSTING_ORDER_DATE")||i==rset_up.findColumn("DATE_OF_BIRTH")||i==rset_up.findColumn("DATE_OF_JOINING"))
					 {
						 SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						 out.println("<data>"+dateFormat.format(rset_up.getDate(i))+"</data>");
					 }
					 else
					 out.println("<data>"+rset_up.getString(i)+"</data>");
					out.println("</details>");
					 }
					 
					 String twad_desg=rset_up.getString("DES_IN_TWAD");
					 stmt2=connection.createStatement();
					 
					 String sql1="select SERVICE_GROUP_ID from HRM_MST_DESIGNATIONS where DESIGNATION_ID=\'"+twad_desg.trim()+"\'";
					 System.out.println(sql1);
					 rset2=stmt2.executeQuery(sql1);
					
					if (rset2.next())
					{
						System.out.println(rset2.getString(1));
					 out.println("<twad_dsg>");
					 out.println("<desg>"+rset2.getString(1).trim()+"</desg>");
					 out.println("</twad_dsg>");
					
					}
					else{
						System.out.println("not found");
					}
					 }
					 else
					 {
						 out.println("<update>");
						 out.println("<status>Fail</status>");
						 out.println("<details>");
						 out.println("<data>no</data>");
						 out.println("</details>");
					 }
					 }
					 catch(Exception e)
					 {
						 out.println(e);
					 }
					 out.println("</update>");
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
