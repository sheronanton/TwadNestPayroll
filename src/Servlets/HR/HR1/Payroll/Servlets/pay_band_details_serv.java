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

public class pay_band_details_serv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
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
        String paycode="",spay="",epay="",listorderno="";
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
        	try{
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        		spay=request.getParameter("startpay");
        		 epay=request.getParameter("endpay");
        		 listorderno=request.getParameter("listorderno");
        		 
        			sql="insert into HRM_PAY_BAND_MST(PAY_BAND_CODE,START_BASIC,END_BASIC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_STATUS_ID,LIST_ORDER_NO)" +
        			"values(?,?,?,?,?,?,?)";
           
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, paycode);
		st.setString(2, spay);
		st.setString(3, epay);	
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);
		st.setString(6, "CR");
		st.setString(7, listorderno);
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
    if(strCommand.equalsIgnoreCase("Get"))
    {
        	try
        	{
       System.out.println("enter get");
       int j=0; 
       	
        	Statement st = connection.createStatement();    
        	PreparedStatement st1 = null;
        sql="select * from hrm_pay_band_mst order by start_basic";
		ResultSet result = st.executeQuery(sql);
		xml+="<response>";
		while (result.next()) 
		{
try{
	
	sql="select pay_band_code,START_BASIC,END_BASIC from hrm_pay_band_mst order by START_BASIC";
	 //System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	//st1.setString(1, result.getString("PAY_BAND_CODE"));
	ResultSet result1 = st1.executeQuery();	
}catch (Exception e) 
{
	e.printStackTrace();
}

		
			j++;	
				
		count++;
		
		xml+=
		"<PAY_BAND_CODE>"+result.getString("PAY_BAND_CODE")+"</PAY_BAND_CODE>"
		+"<START_PAY>"+result.getString("START_BASIC")+"</START_PAY>"
		+"<END_PAY>"+result.getString("END_BASIC")+"</END_PAY>"
		+"<LIST_ORDER_NO>"+result.getString("LIST_ORDER_NO")+"</LIST_ORDER_NO>"
		 +"<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_STATUS_ID")+"</PROCESS_FLOW_STATUS_ID>";
		}
	System.out.println("j value"+j +sql);

	if (count == 0) {
	
		xml+="<status>Nodate</status>";
	}
	else{
	xml+="<status>sucess</status>";
	}
	xml+="</response>";
    	}
    	catch (Exception e) {
    		e.printStackTrace();
		}

    }
    
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try
        	{
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        		spay=request.getParameter("startpay");
        		epay=request.getParameter("endpay");
        		listorderno=request.getParameter("listorderno");
            	
        sql="update HRM_PAY_BAND_MST set PAY_BAND_CODE=?,START_BASIC=?,END_BASIC=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='MD',list_order_no=? where PAY_BAND_CODE=?" ;
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, paycode);
		st.setString(2, spay);
		st.setString(3, epay);	
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);
		st.setString(6, listorderno);	
		st.setString(7, paycode);
		st.executeQuery();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");            
        	sql="delete from HRM_PAY_BAND_MST where PAY_BAND_CODE='"+paycode+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        		spay=request.getParameter("startpay");
        		epay=request.getParameter("endpay");
        		listorderno=request.getParameter("listorderno");
            	
        sql="update HRM_PAY_BAND_MST set pay_band_code=?,start_basic=?,end_basic=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='FR',list_order_no=? where PAY_BAND_CODE=?" ;
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
        st.setString(1, paycode);
		st.setString(2, spay);
		st.setString(3, epay);	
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
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");            
        	sql="select * from HRM_PAY_BAND_MST where pay_band_code='"+paycode+"'" ;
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
        }
    if(strCommand.equalsIgnoreCase("edit"))
        {
        	try{
        		paycode = request.getParameter("paybandcode")!=null?request.getParameter("paybandcode").trim():""; 
        		paycode=paycode.replaceAll(" ", "");  
        	sql="select * from HRM_PAY_BAND_MST where PAY_BAND_CODE='"+paycode+"'";
   System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			 xml="<response><status>success</status><value>no</value><paybandcode>"+result.getString("PAY_BAND_CODE")+"</paybandcode>" +
			 		"<startpay>"+result.getString("START_BASIC")+"</startpay>" +
			 				"<endpay>"+result.getString("END_BASIC")+"</endpay>" +
			 				"<listorderno>"+result.getString("LIST_ORDER_NO")+"</listorderno>" +	
			 				"<ProcessFlow>"+result.getString("PROCESS_FLOW_STATUS_ID")+"</ProcessFlow></response>";
		}
		
        	}
        	catch (Exception e) {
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
