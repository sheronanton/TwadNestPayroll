package Servlets.HR.HR1.Leave.Servlets;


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

public class Leave_attributes_details_serv extends HttpServlet 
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
        String leavetypecode="",paybreakupcode="",countedforservice="",balanceavailed="",yearlyorservice="",gender="",spell="";
        int maximum=0,balancedays=0;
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
        		//leavetypecode = request.getParameter("leavetypecode")!=null?request.getParameter("leavetypecode").trim():""; 
        		//leavetypecode=leavetypecode.replaceAll(" ", "");  
        		
        		
        		leavetypecode=request.getParameter("leavetypecode");
        		paybreakupcode=request.getParameter("paybreakupcode");
        		countedforservice=request.getParameter("countedforservice");
        		balanceavailed=request.getParameter("balanceavailed");
        		yearlyorservice=request.getParameter("yearlyorservice");
        		gender=request.getParameter("gender");
        		spell=request.getParameter("spell");
        		maximum=Integer.parseInt(request.getParameter("maximumdays"));
        		balancedays=Integer.parseInt(request.getParameter("balancedays"));
        		
        		
     
       			sql="INSERT INTO HRM_LEAVE_ATTRIBUTES_MST   ( LEAVE_TYPE_CODE, PAY_BREAKUP_CODE,COUNTED_FOR_SERVICE, BALANCE_OR_AVAILED, YEARLY_OR_SERVICE," +
       					"MAX_DAYS_ALLOWED,APPLICABLE_GENDER,FIRST_SECOND_SPELL,UPDATED_BY_USER_ID, UPDATED_DATE, PROCESS_FLOW_ID,MAX_BAL_DAYS_ALLOWED) VALUES" +
       					"(?,?,?,?,?,?,?,?,?,?,?,?)";
 
           
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, leavetypecode);
		st.setString(2, paybreakupcode);
		st.setString(3, countedforservice);	
		st.setString(4, balanceavailed);
		st.setString(5, yearlyorservice);
		st.setInt(6,maximum);
		st.setString(7, gender);
		st.setString(8, spell);
		
		st.setString(9, updatedby);
		st.setTimestamp(10, ts);
		st.setString(11, "CR");
		st.setInt(12,balancedays );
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
        	try{
       System.out.println("enter get");
       int j=0; 
       leavetypecode=request.getParameter("leavetypecode");
       	
        	Statement st = connection.createStatement();    
        	PreparedStatement st1 = null;
        sql="SELECT LEAVE_TYPE_CODE," 
+"  LEAVE_TYPE_NAME, " 
+"  PAY_BREAKUP_CODE, " 
+"  COUNTED_FOR_SERVICE, " 
+"  BALANCE_OR_AVAILED, " 
+"  YEARLY_OR_SERVICE, " 
+"  MAX_DAYS_ALLOWED, " 
+"  APPLICABLE_GENDER, " 
+"  FIRST_SECOND_SPELL, " 
+"  UPDATED_BY_USER_ID, " 
+"  UPDATED_DATE, " 
+"  PROCESS_FLOW_ID, " 
+"  MAX_BAL_DAYS_ALLOWED " 
+"FROM ( " 
+"  (SELECT LEAVE_TYPE_CODE, " 
+"    PAY_BREAKUP_CODE, " 
+"    COUNTED_FOR_SERVICE, " 
+"    BALANCE_OR_AVAILED, " 
+"    YEARLY_OR_SERVICE, " 
+"    MAX_DAYS_ALLOWED, " 
+"    APPLICABLE_GENDER, " 
+"    FIRST_SECOND_SPELL, " 
+"    UPDATED_BY_USER_ID, " 
+"    UPDATED_DATE, " 
+"    PROCESS_FLOW_ID, " 
+"    MAX_BAL_DAYS_ALLOWED " 
+"  FROM HRM_LEAVE_ATTRIBUTES_MST " 
+"  )attr " 
+"JOIN " 
+"  ( SELECT LIST_ORDER_SEQ,LEAVE_TYPE_CODE AS LV, LEAVE_TYPE_NAME FROM HRM_LEAVE_TYPES_MST " 
+"  ) type " 
+"ON attr.LEAVE_TYPE_CODE=type.LV)ORDER BY type.LIST_ORDER_SEQ";

		ResultSet result = st.executeQuery(sql);
		xml+="<response>";
		while (result.next()) {

              System.out.println("welcome");
		
			j++;	
			
		count++;
		
		xml+=
		"<LEAVE_TYPE_CODE>"+result.getString("LEAVE_TYPE_CODE")+"</LEAVE_TYPE_CODE>"
		+"<LEAVE_TYPE_NAME>"+result.getString("LEAVE_TYPE_NAME")+"</LEAVE_TYPE_NAME>"
		+"<PAY_BREAKUP_CODE>"+result.getString("PAY_BREAKUP_CODE")+"</PAY_BREAKUP_CODE>"
       +"<COUNTED_FOR_SERVICE>"+result.getString("COUNTED_FOR_SERVICE")+"</COUNTED_FOR_SERVICE>"
		+"<BALANCE_OR_AVAILED>"+result.getString("BALANCE_OR_AVAILED")+"</BALANCE_OR_AVAILED>"
		+"<YEARLY_OR_SERVICE>"+result.getString("YEARLY_OR_SERVICE")+"</YEARLY_OR_SERVICE>"
		+"<MAX_DAYS_ALLOWED>"+result.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>"
		+"<MAX_BAL_DAYS_ALLOWED>"+result.getInt("MAX_BAL_DAYS_ALLOWED")+"</MAX_BAL_DAYS_ALLOWED>"
		+"<APPLICABLE_GENDER>"+result.getString("APPLICABLE_GENDER")+"</APPLICABLE_GENDER>"
		+"<FIRST_SECOND_SPELL>"+result.getString("FIRST_SECOND_SPELL")+"</FIRST_SECOND_SPELL>"
		+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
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
        	try{
        		
        		leavetypecode=request.getParameter("leavetypecode");
        		paybreakupcode=request.getParameter("paybreakupcode");
        		countedforservice=request.getParameter("countedforservice");
        		balanceavailed=request.getParameter("balanceavailed");
        		yearlyorservice=request.getParameter("yearlyorservice");
        		gender=request.getParameter("gender");
        		spell=request.getParameter("spell");
        		maximum=Integer.parseInt(request.getParameter("maximumdays"));
        		balancedays=Integer.parseInt(request.getParameter("balancedays"));
        		
        		System.out.println("maximum"+maximum);
        		System.out.println("leavetypecode"+leavetypecode);
        		
        	//	sql="update HRM_LEAVE_ATTRIBUTES_MST set MAX_DAYS_ALLOWED=? WHERE LEAVE_TYPE_CODE=?";
            	
       sql="update HRM_LEAVE_ATTRIBUTES_MST set PAY_BREAKUP_CODE=?,COUNTED_FOR_SERVICE=?,BALANCE_OR_AVAILED=?,YEARLY_OR_SERVICE=?," +
        		"MAX_DAYS_ALLOWED=?,APPLICABLE_GENDER=?,FIRST_SECOND_SPELL=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD',MAX_BAL_DAYS_ALLOWED=? where LEAVE_TYPE_CODE=?" ;
        
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        /*st.setInt(1,maximum);
        st.setString(2, leavetypecode);*/
        
       st.setString(1, paybreakupcode);
		st.setString(2, countedforservice);	
		st.setString(3, balanceavailed);
		st.setString(4, yearlyorservice);
		st.setInt(5,maximum);
		st.setString(6, gender);
		st.setString(7, spell);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
	    st.setInt(10,balancedays );
		st.setString(11, leavetypecode);
		st.executeQuery();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        	
               leavetypecode=request.getParameter("leavetypecode");          
        	sql="delete from HRM_LEAVE_ATTRIBUTES_MST where LEAVE_TYPE_CODE='"+leavetypecode+"'" ;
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
        		leavetypecode=request.getParameter("leavetypecode");
        		paybreakupcode=request.getParameter("paybreakupcode");
        		countedforservice=request.getParameter("countedforservice");
        		balanceavailed=request.getParameter("balanceavailed");
        		yearlyorservice=request.getParameter("yearlyorservice");
        		gender=request.getParameter("gender");
        		spell=request.getParameter("spell");
        		maximum=Integer.parseInt(request.getParameter("maximumdays"));
        		balancedays=Integer.parseInt(request.getParameter("balancedays"));
        		
            	
        sql="update HRM_LEAVE_ATTRIBUTES_MST set PAY_BREAKUP_CODE=?,COUNTED_FOR_SERVICE=?,BALANCE_OR_AVAILED=?,YEARLY_OR_SERVICE=?," +
        		"MAX_DAYS_ALLOWED=?,APPLICABLE_GENDER=?,FIRST_SECOND_SPELL=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR',MAX_BAL_DAYS_ALLOWED=? where LEAVE_TYPE_CODE=?" ;
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, paybreakupcode);
		st.setString(2, countedforservice);	
		st.setString(3, balanceavailed);
		st.setString(4, yearlyorservice);
		st.setInt(5,maximum);
		st.setString(6, gender);
		st.setString(7, spell);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
		st.setInt(10, balancedays);
		st.setString(11, leavetypecode);
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
      /*  if(strCommand.equalsIgnoreCase("check"))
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
        	try{
        		//)!=null?request.getParameter("paycode").trim():""; 
        		//paycode=paycode.replaceAll(" ", "");  
        		
        		leavetypecode = request.getParameter("leavetypecode");
        	sql="select * from HRM_LEAVE_ATTRIBUTES_MST where LEAVE_TYPE_CODE='"+leavetypecode+"'";
   System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			 xml="<response><status>success</status><value>no</value><leavetypecode>"+result.getString("LEAVE_TYPE_CODE")+"</leavetypecode>" +
			 		"<paybreakupcode>"+result.getString("PAY_BREAKUP_CODE")+"</paybreakupcode>" +
			 				"<service>"+result.getString("COUNTED_FOR_SERVICE")+"</service>" +	 	
			 				"<balance>"+result.getString("BALANCE_OR_AVAILED")+"</balance>" +	 	
			 				"<year>"+result.getString("YEARLY_OR_SERVICE")+"</year>" +	 	
			 				"<days>"+result.getString("MAX_DAYS_ALLOWED")+"</days>" +	
                            "<balancedays>"+result.getInt("MAX_BAL_DAYS_ALLOWED")+"</balancedays>"+	
			 				"<gender>"+result.getString("APPLICABLE_GENDER")+"</gender>" +	 	
			 				"<spell>"+result.getString("FIRST_SECOND_SPELL")+"</spell>" +	 	
			 				
			 				
			 				
			 				
			 				"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow></response>";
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
