package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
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

public class Hrm_pay_Access_privileges_serv extends HttpServlet 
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
         String strCommand = "",year,dateofRequest,sql; 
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
    	catch (Exception e) 
    	{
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
        String txtOffId="",txtuserId="",paybillgroupid="",dtefrom="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	//System.out.println("##########554545##Enter servlet");
	    if(strCommand.equalsIgnoreCase("Add"))
        {
        	//System.out.println("inside Add");
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		txtuserId=request.getParameter("txtuserId");
        		paybillgroupid=request.getParameter("paybillgroupid");
        		dtefrom=request.getParameter("dtefrom");       		
        	        		 
        sql="insert into HRM_PAY_USER_AUTH_MST (OFFICE_ID,PAY_BILL_GROUP_ID,USER_ID,DATE_EFFECTIVE_FROM,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)" +
        			"values(?,?,?,to_date(?,'dd-MM-yyyy'),?,clock_timestamp(),?)";
      System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, txtOffId);
		st.setString(2, paybillgroupid);
		st.setString(3, txtuserId);
		st.setString(4, dtefrom);
		st.setString(5, updatedby);	
		st.setString(6, "CR");
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }

	    if(strCommand.equalsIgnoreCase("check_id"))
        {
        	//System.out.println("inside Add");
        	try
        	{
        		String myval = request.getParameter("myval")!=null?request.getParameter("myval").trim():""; 
        		//txtOffId=txtOffId.replaceAll(" ", "");  
        		txtOffId=request.getParameter("txtOffId");
        		//paybillgroupid=request.getParameter("paybillgroupid");
        		//dtefrom=request.getParameter("dtefrom");       		
        	        		 
					        sql="SELECT COUNT(d.user_id) as cnt " +
					        "FROM " +
					        "  (SELECT Employee_Id AS Empid, " +
					        "    Designation_Id , " +
					        "    Office_Id, " +
					        "    Employee_Status_Id, " +
					        "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
					        "  FROM hrm_emp_current_posting " +
					        "  WHERE office_id       ="+txtOffId+" " +
					        "  AND Employee_Status_Id='WKG' " +
					        "  )a " +
					        "LEFT OUTER JOIN " +
					        "  ( SELECT Office_Id AS Offid, Office_Name FROM Com_Mst_Offices " +
					        "  )b " +
					        "ON b.Offid=a.Office_Id " +
					        "LEFT OUTER JOIN " +
					        "  (SELECT Employee_Id, " +
					        "    Employee_Name, " +
					        "    Employee_Initial, " +
					        "    Gpf_No, " +
					        "    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
					        "  FROM Hrm_Mst_Employees " +
					        "  )c " +
					        "ON c.Employee_Id=a.Empid " +
					        "LEFT OUTER JOIN " +
					        "  ( SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
					        "  )d " +
					        "ON d.Desig=a.Designation_Id " +
					        "LEFT OUTER JOIN " +
					        "  (SELECT Employee_Status_Id , " +
					        "    EMPLOYEE_STATUS_DESC " +
					        "  FROM HRM_MST_EMPLOYEE_STATUS " +
					        "  )e " +
					        "ON e.Employee_Status_Id=a.Employee_Status_Id " +
					        "INNER JOIN " +
					        "  (SELECT user_id , employee_id FROM sec_mst_users WHERE LOGIN_ENABLED=1 " +
					        "  )d " +
					        "ON d.employee_id=a.Empid " +
					        "WHERE user_id   ='"+myval+"'";

      //System.out.println(sql);
        PreparedStatement st ;//= connection.prepareStatement(sql);
   st = connection.prepareStatement(sql);
//		st.setString(1, txtOffId);
//		st.setString(2, paybillgroupid);
//		st.setString(3, txtuserId);
//		st.setString(4, dtefrom);
//		st.setString(5, updatedby);	
//		st.setString(6, "CR");
   ResultSet rr =st.executeQuery();
   int cnt=0;
   if(rr.next())
   {
	   cnt=rr.getInt("cnt");
   }
   if(cnt>0)
   {
	   xml="<response><status>success</status></response>";
   }
   else
   {
	   xml="<response><status>fail</status></response>";
   }
		
		 st.close();
		 rr.close();
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
	    if(strCommand.equalsIgnoreCase("Get"))
	    {
	    	try
	    	{
	    		
	    		//System.out.println("enter 98get");
	    		int officeid=Integer.parseInt(request.getParameter("offid"));
	    		int j=0; 
	    		Statement st = connection.createStatement();    
	    		PreparedStatement st1 = null;
	    		sql="SELECT a.OFFICE_ID, " +
	    		"  PAY_BILL_GROUP_ID, " +
	    		"  USER_ID, " +
	    		"  DATE_EFFECTIVE_FROM, " +
	    		"  PROCESS_FLOW_ID, " +
	    		"  pay_bill_group_desc " +
	    		"FROM " +
	    		"  (SELECT office_id, " +
	    		"    PAY_BILL_GROUP_ID, " +
	    		"    USER_ID, " +
	    		"    TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy')AS DATE_EFFECTIVE_FROM, " +
	    		"    PROCESS_FLOW_ID " +
	    		"  FROM HRM_PAY_USER_AUTH_MST " +
	    		"  WHERE OFFICE_ID="+officeid+" " +
	    		"  )a " +
	    		"LEFT OUTER JOIN " +
	    		"  (SELECT office_id AS office_id,office_name FROM com_mst_offices " +
	    		"  )b " +
	    		"ON a.office_id=b.office_id " +
	    		"LEFT OUTER JOIN " +
	    		"  (SELECT pay_bill_group_id, " +
	    		"    pay_bill_group_desc, " +
	    		"    OFFICE_ID " +
	    		"  FROM hrm_pay_bill_group_mst " +
	    		"  )nn " +
	    		"ON a.PAY_BILL_GROUP_ID=nn.pay_bill_group_id " +
	    		"AND a.OFFICE_ID       =nn.OFFICE_ID";
	    		//System.out.println(sql);
	    		ResultSet result = st.executeQuery(sql);
	    		xml+="<response>";
	    		while (result.next()) 
	    		{

	    			count++;

	    			xml+=
	    				"<OFFICE_ID>"+result.getString("OFFICE_ID")+"</OFFICE_ID>"
	    				+"<PAY_BILL_GROUP_ID>"+result.getString("PAY_BILL_GROUP_ID")+"</PAY_BILL_GROUP_ID>"
	    				+"<PAY_BILL_GROUP_DESC>"+result.getString("PAY_BILL_GROUP_DESC")+"</PAY_BILL_GROUP_DESC>"
	    				+"<DATE_EFFECTIVE_FROM>"+result.getString("DATE_EFFECTIVE_FROM")+"</DATE_EFFECTIVE_FROM>"
	    				+"<USER_ID>"+result.getString("USER_ID")+"</USER_ID>"
	    				+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
	    		}
	    		//System.out.println("j value"+j +sql);

	    		if (count == 0) 
	    		{

	    			xml+="<status>Nodata</status>";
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
	    
    
    
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		
        		txtuserId=request.getParameter("txtuserId");
        		paybillgroupid=request.getParameter("paybillgroupid");
        		
        	sql="delete from HRM_PAY_USER_AUTH_MST where USER_ID='"+txtuserId+"' and PAY_BILL_GROUP_ID='"+paybillgroupid+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e)
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        
        
        
        /*if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		paycode = request.getParameter("paycode")!=null?request.getParameter("paycode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        		gpay=request.getParameter("gradepay");
        		payband=request.getParameter("payband");
        		listorderno=request.getParameter("listorderno");
            	
        sql="update HRM_PAY_GRADEPAY_MST set GRADEPAY_CODE=?,GRADEPAY=?,PAY_BAND_CODE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='MD',list_order_no=? where GRADEPAY_CODE=?" ;
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, paycode);
		st.setString(2, gpay);
		st.setString(3, payband);	
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);
		st.setString(6, listorderno);
		st.setString(7, paycode);
		st.executeQuery();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
       if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		paycode = request.getParameter("paycode")!=null?request.getParameter("paycode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        		gpay=request.getParameter("gradepay");
        		payband=request.getParameter("payband");
        		listorderno=request.getParameter("listorderno");
        		
        sql="update HRM_PAY_GRADEPAY_MST set GRADEPAY_CODE=?,GRADEPAY=?,PAY_BAND_CODE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='FR',list_order_no=? where GRADEPAY_CODE=?" ;
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
        st.setString(1, paycode);
		st.setString(2, gpay);
		st.setString(3, payband);	
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);	
		st.setString(6, listorderno);
		st.setString(7, paycode);
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        		paycode = request.getParameter("paycode")!=null?request.getParameter("paycode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");            
        	sql="select * from HRM_PAY_GRADEPAY_MST where GRADEPAY_CODE='"+paycode+"'" ;
   //     System.out.println(sql);
        	ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		 xml="<response><status>success</status><value>existing</value></response>";
		}
		else{
			xml="<response><status>success</status><value>Notexisting</value></response>";
		}
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }*/
    if(strCommand.equalsIgnoreCase("edit"))
     {
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		txtuserId=request.getParameter("txtuserId");
        		paybillgroupid=request.getParameter("paybillgroupid");
        		dtefrom=request.getParameter("dtefrom");      
         sql="select * from HRM_PAY_USER_AUTH_MST where OFFICE_ID='"+txtOffId+"'";
         System.out.println(sql);
		 Statement st = connection.createStatement();
		 ResultSet result=st.executeQuery(sql);
		 while(result.next())
		 {
			
			    java.sql.Date DateOfFormation1 = result.getDate("DATE_EFFECTIVE_FROM");
			    java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
			    dtefrom = sdf1.format(DateOfFormation1);
			
			     xml="<response><status>success</status><value>no</value>" +
			 		"<txtOffId>"+result.getString("OFFICE_ID")+"</txtOffId>" +
			 		"<txtuserId>"+result.getString("USER_ID")+"</txtuserId>" +
			 		"<paybillgroupid>"+result.getString("PAY_BILL_GROUP_ID")+"</paybillgroupid>" +
			 		"<dtefrom>"+dtefrom+"</dtefrom>" +
			 		"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow></response>";
		  }
		
        	}
        	catch (Exception e)
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
  
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}
