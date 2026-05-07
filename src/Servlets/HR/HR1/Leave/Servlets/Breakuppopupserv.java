package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Breakuppopupserv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException 
    {
	    super.init(config);
	    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	System.out.println("java");
    	 Connection connection=null;
         Statement statement=null;         
         ResultSet results3=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String txtEmployeeid="",leavetypeid="";
         String strCommand = "",year,dateofRequest,sql,sql2,sql1,sql3; 
         String xml="";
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
         try
         {
        	 
           strCommand = request.getParameter("command");   
       	System.out.println(strCommand);
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
                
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
                 
//               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                Class.forName(strDriver.trim());
                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
              
        }    	
    	catch (Exception e) {
    		if(strCommand.equalsIgnoreCase("Get"))
    		{
    			xml="Database Service not Available";
    		}
    		else
    		{
    			 xml="<response><status>success</status><value>databaseError</value></response>";
    		}
    		pw.write(xml);
    		 pw.flush();
    	       pw.close();	
    	       System.out.println("databse connection error");
		return;
		}
    	
        int count=0;
        String noofdaysavail="",noofdays="",sanprono="",fromdate="",todate="";
        String cod="";
        int  slno=0;
        String sanprodate="",sanofficeid="",remarks1="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1)
		{
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		System.out.println("before update");
        if(strCommand.equalsIgnoreCase("Update"))
        {
        	//System.out.println("after update");
        	try
        	{
        		//cod=request.getParameter("cod");
        		txtEmployeeid = request.getParameter("txtEmployeeid");

        		leavetypeid = request.getParameter("leave_type");

        		slno=Integer.parseInt(request.getParameter("slno"));
        		noofdaysavail= request.getParameter("noofdaysavail");        		
        		fromdate=request.getParameter("fromdate");
        		noofdays=request.getParameter("noofdays");
        		todate=request.getParameter("todate");
        		sanprono=request.getParameter("sanprono");
        		sanprodate=request.getParameter("sanprodate");
        		sanofficeid=request.getParameter("sanofficeid");
        		remarks1=request.getParameter("remarks1");
        		
        		int noofdaysavd=Integer.parseInt(request.getParameter("noofdaysavd"));

        		sql="UPDATE HRM_LEAVE_CUTOFF_TRN " +              
        		"SET FROM_DATE=to_date(?,'dd/mm/yyyy'),"+
        		"  TO_DATE=to_date(?,'dd/mm/yyyy'), " +
        		"  NO_OF_DAYS        =?, " +
        		"  SANC_PROC_NO      =?, " +
        		"  SANC_PROC_DATE=to_date(?,'dd/mm/yyyy')," +
        		"  SANC_OFFICE_ID    =?, " +
        		"  REMARKS           =?, " +
        		"  UPDATED_BY_USER_ID=?, " +
        		"  UPDATED_DATE=clock_timestamp(), " +
        		"  PROCESS_FLOW_ID='MD' " +
        		"WHERE TRANS_SLNO =? and LEAVE_TYPE_ID=?"  ;
        		PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        		st = connection.prepareStatement(sql);   
        		//st.setInt(1,slno);
        		st.setString(1, fromdate);
        		st.setString(2, todate);
        		st.setString(3, noofdays);	
        		st.setString(4, sanprono);
        		st.setString(5, sanprodate);
        		st.setString(6, sanofficeid);
        		st.setString(7, remarks1);
        		st.setString(8, updatedby); 

        		st.setInt(9,slno);
        		st.setString(10, leavetypeid); 

        		st.executeUpdate();

        
        		String my_sqll="UPDATE HRM_LEAVE_CUTOFF_MST SET AVAILED_SOFAR=?,UPDATED_BY_USER_ID=?, UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' WHERE EMPLOYEE_ID=? AND LEAVE_TYPE_ID=?";
        		System.out.println(my_sqll);
        		PreparedStatement st331 = connection.prepareStatement(my_sqll);   
        		
        		st331.setInt(1,noofdaysavd);
        		st331.setString(2,updatedby);
        		st331.setString(3,txtEmployeeid);
        		st331.setString(4,leavetypeid);
        		  	
        		st331.executeUpdate();
        		xml="<response><status>success</status><value>update</value></response>";
        		

        	}
        	catch (Exception e) 
        	{
        		System.out.print("catch");
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
        	}
        	System.out.println(xml);
        }
      
      

		    if(strCommand.equalsIgnoreCase("Get"))
		    {

		    	try
		    	{
		    		System.out.println("enter get");
		    		int j=0; 
		    		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		    		String my_sele=request.getParameter("leave_type");
		    		Statement st = connection.createStatement();    
		    		PreparedStatement st1 = connection.prepareStatement(
		    				"SELECT ae.AVAILED_SOFAR, " +
		    				"  bn.REMARKS, " +
		    				"  bn.TRANS_SLNO, " +
		    				"  TO_CHAR(bn.FROM_DATE,'dd/MM/YYYY') AS FROM_DATE, " +
		    				"  TO_CHAR(bn.TO_DATE,'dd/MM/YYYY')   AS TO_DATE, " +
		    				"  bn.NO_OF_DAYS, " +
		    				"  bn.SANC_PROC_NO, " +
		    				"  TO_CHAR(bn.SANC_PROC_DATE,'dd/MM/YYYY') AS SANC_PROC_DATE, " +
		    				"  bn.SANC_OFFICE_ID, " +
		    				"  bn.PROCESS_FLOW_ID " +
		    				"FROM " +
		    				"  (SELECT * " +
		    				"  FROM HRM_LEAVE_CUTOFF_MST " +
		    				"  WHERE employee_id    =? " +
		    				"  AND leave_type_id    =? " +
		    				"  AND process_flow_id <>'FR' " +
		    				"  )ae " +
		    				"LEFT OUTER JOIN " +
		    				"  (SELECT * FROM HRM_LEAVE_CUTOFF_TRN WHERE employee_id=? " +
		    				"  )bn " +
		    		"ON ae.LEAVE_TYPE_ID=bn.LEAVE_TYPE_ID"  ) ;
		    		st1.setInt(1,emp_id);
		    		st1.setString(2,my_sele);
		    		st1.setInt(3,emp_id);
		    		// System.out.println(sql);
		    		ResultSet result = st1.executeQuery();
		    		xml+="<response>";
		    		while (result.next()) 
		    		{

		    			count++;

		    			xml+=
		    				"<fromdate>"+result.getString("FROM_DATE")+"</fromdate>"
		    				+"<slno>"+result.getString("TRANS_SLNO")+"</slno>"
		    				+"<AVAILED_SOFAR>"+result.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>"
		    				+"<todate>"+result.getString("TO_DATE")+"</todate>"
		    				+"<noofdays>"+result.getString("NO_OF_DAYS")+"</noofdays>"
		    				+"<sanprono>"+result.getString("SANC_PROC_NO")+"</sanprono>"
		    				+"<sanprodate>"+result.getString("SANC_PROC_DATE")+"</sanprodate>"
		    				+"<sanofficeid>"+result.getString("SANC_OFFICE_ID")+"</sanofficeid>"
		    				+"<remarks1>"+result.getString("REMARKS")+"</remarks1>"
		    				+"<process_flow_id>"+result.getString("PROCESS_FLOW_ID")+"</process_flow_id>";
		    		}
		    		System.out.println("xml="+xml);

		    		if (count == 0) 
		    		{

		    			xml+="<status>Nodate</status>";
		    		}
		    		else
		    		{
		    			xml+="<status>success</status>";
		    		}
		    		xml+="</response>";
		    	}
		    	catch (Exception e)
		    	{
		    		e.printStackTrace();
		    	}

		    }
		  
		    
		    if (strCommand.equalsIgnoreCase("Delete")) 
		    {
		    	try 
		    	{

		    		slno=Integer.parseInt(request.getParameter("slno")); 		            
		    		int emp_id=Integer.parseInt(request.getParameter("txtEmployeeid"));
		    		leavetypeid = request.getParameter("leave_type");

		    		System.out.println("inside delete");
		    		System.out.println(slno);
		    		System.out.println(emp_id);
		    		System.out.println(leavetypeid);


		    		PreparedStatement ps1 = connection.prepareStatement("select count(*) as len from HRM_LEAVE_CUTOFF_TRN  where EMPLOYEE_ID='"+emp_id+"'");
		    		results3 = ps1.executeQuery();				
		    		int rs31=0;
		    		if(results3.next())

		    		{
		    			rs31 = Integer.parseInt(results3.getString(1));
		    		}

		    		System.out.println(rs31);
		    		if(rs31<=1)
		    		{

		    			sql = "delete from HRM_LEAVE_CUTOFF_TRN  where TRANS_SLNO='"
		    				+ slno
		    				+ "' and LEAVE_TYPE_ID='"
		    				+ leavetypeid
		    				+ "' and EMPLOYEE_ID='" + emp_id + "'";

		    			Statement stt = connection.createStatement();
		    			stt.execute(sql);



		    			sql1 = "delete from HRM_LEAVE_CUTOFF_MST where LEAVE_TYPE_ID='"
		    				+ leavetypeid + "' and EMPLOYEE_ID='" + emp_id + "'";
		    			Statement sttt = connection.createStatement();
		    			sttt.execute(sql1);

		    			xml = "<response> <status>success</status> <value>delete</value> </response>";
		    		}

		    		else 
		    		{
		    			sql = "delete from HRM_LEAVE_CUTOFF_TRN  where TRANS_SLNO='"
		    				+ slno
		    				+ "' and LEAVE_TYPE_ID='"
		    				+ leavetypeid
		    				+ "' and EMPLOYEE_ID='" + emp_id + "'";

		    			Statement stt = connection.createStatement();
		    			stt.execute(sql);
		    			xml = "<response> <status>success</status> <value>delete</value> </response>";
		    		}
		    	} catch (Exception e) 
		    	{
		    		xml="<response><status>failure</status></response>";
		    		e.printStackTrace();
		    	}

		    }
 

		    if(strCommand.equalsIgnoreCase("Validate"))
	        {
	        	try
	        	{
	        		txtEmployeeid = request.getParameter("txtEmployeeid");
	        		leavetypeid = request.getParameter("leave_type");        		
	        		slno=Integer.parseInt(request.getParameter("slno"));
	        		//noofdaysavail= request.getParameter("noofdaysavail");        		
	                fromdate=request.getParameter("fromdate");
	                noofdays=request.getParameter("noofdays");
	                todate=request.getParameter("todate");
	                sanprono=request.getParameter("sanprono");
	                sanprodate=request.getParameter("sanprodate");
	                sanofficeid=request.getParameter("sanofficeid");
	                remarks1=request.getParameter("remarks1");
	                int noofdaysavd=Integer.parseInt(request.getParameter("noofdaysavd"));
	                
	                PreparedStatement ps1 = connection.prepareStatement("select count(*) as len from HRM_LEAVE_CUTOFF_TRN  where EMPLOYEE_ID='"+txtEmployeeid+"'");
		    		results3 = ps1.executeQuery();				
		    		int rs31=0;
		    		if(results3.next())

		    		{
		    			rs31 = Integer.parseInt(results3.getString(1));
		    		}

		    		System.out.println(rs31);
		    		
		    		if(rs31<=1)
		    		{
	                
	                sql3="UPDATE HRM_LEAVE_CUTOFF_TRN " +              
	                "SET FROM_DATE=to_date(?,'dd/mm/yyyy'),"+
	                "  TO_DATE=to_date(?,'dd/mm/yyyy'), " +
	                "  NO_OF_DAYS        =?, " +
	                "  SANC_PROC_NO      =?, " +
	                "  SANC_PROC_DATE=to_date(?,'dd/mm/yyyy')," +
	                "  SANC_OFFICE_ID    =?, " +
	                "  REMARKS           =?, " +
	                "  UPDATED_BY_USER_ID=?, " +
	                "  UPDATED_DATE=clock_timestamp(), " +
	                "  PROCESS_FLOW_ID='FR' " +
	                "WHERE TRANS_SLNO =? and LEAVE_TYPE_ID=?"  ;
	                PreparedStatement st = connection.prepareStatement(sql3);     	
	           System.out.println(sql3);
	                st = connection.prepareStatement(sql3);   
	                 //st.setInt(1,slno);
	                st.setString(1, fromdate);
	        		st.setString(2, todate);
	        		st.setString(3, noofdays);	
	        		st.setString(4, sanprono);
	        		st.setString(5, sanprodate);
	        		st.setString(6, sanofficeid);
	        		st.setString(7, remarks1);
	        		st.setString(8, updatedby);      		         		
	        		st.setInt(9,slno);
	        		st.setString(10,leavetypeid);
	        		
	        		st.executeUpdate();
	        		st.close();
	        		connection.commit();
	        		
	        		int txtemp=Integer.parseInt(txtEmployeeid);                
	        		String my_sqlval1="UPDATE HRM_LEAVE_CUTOFF_MST SET AVAILED_SOFAR=?,UPDATED_BY_USER_ID=?, UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' WHERE EMPLOYEE_ID=? AND LEAVE_TYPE_ID=?";
	        		System.out.println(my_sqlval1);
	        		PreparedStatement st5 = connection.prepareStatement(my_sqlval1); 
	        		
	        		st5.setInt(1,noofdaysavd);
	        		st5.setString(2,updatedby);
	        		st5.setInt(3,txtemp);
	        		st5.setString(4,leavetypeid);
	        		  	
	        		st5.executeUpdate();
	        		st.close();
	        		connection.commit();
	        		xml="<response><status>success</status><value>Validate</value></response>";
	        	}	
		    		else 
		    		{
		    			  String sql6="UPDATE HRM_LEAVE_CUTOFF_TRN " +              
			                "SET FROM_DATE=to_date(?,'dd/mm/yyyy'),"+
			                "  TO_DATE=to_date(?,'dd/mm/yyyy'), " +
			                "  NO_OF_DAYS        =?, " +
			                "  SANC_PROC_NO      =?, " +
			                "  SANC_PROC_DATE=to_date(?,'dd/mm/yyyy')," +
			                "  SANC_OFFICE_ID    =?, " +
			                "  REMARKS           =?, " +
			                "  UPDATED_BY_USER_ID=?, " +
			                "  UPDATED_DATE=clock_timestamp(), " +
			                "  PROCESS_FLOW_ID='FR' " +
			                "WHERE TRANS_SLNO =? and LEAVE_TYPE_ID=?"  ;
			                PreparedStatement st = connection.prepareStatement(sql6);     	
			    System.out.println(sql6);
			                st = connection.prepareStatement(sql6);   
			                 //st.setInt(1,slno);
			                st.setString(1, fromdate);
			        		st.setString(2, todate);
			        		st.setString(3, noofdays);	
			        		st.setString(4, sanprono);
			        		st.setString(5, sanprodate);
			        		st.setString(6, sanofficeid);
			        		st.setString(7, remarks1);
			        		st.setString(8, updatedby);      		         		
			        		st.setInt(9,slno);
			        		st.setString(10,leavetypeid);
			        		
			        		st.executeUpdate();
			        		st.close();
			        		connection.commit();
			        		xml="<response><status>success</status><value>Validate</value></response>";
		    		}
	        	}		
	        	catch (Exception e) 
	        	{
	        		xml="<response><status>failure</status></response>";
	        		e.printStackTrace();
				}
	        
	      }
        System.out.println("test1fin");
        System.out.println("xml "+xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}