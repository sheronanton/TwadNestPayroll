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

public class Global_bank_details_serv extends HttpServlet 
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
        String bankid="",bankname="",bankshortname="",micrcode="";
        String aliascode1="",aliascode2="";
        String ifsccode="",remarks="";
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
        		 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
        		 bankid=bankid.replaceAll(" ", "");  
        		 bankname=request.getParameter("bankname");
        		 bankshortname=request.getParameter("bankshortname");
        		 micrcode=request.getParameter("micrcode");
        		 ifsccode=request.getParameter("ifsccode");
        		 remarks=request.getParameter("remarks");
        		 aliascode1=request.getParameter("aliascode1");
        		 aliascode2=request.getParameter("aliascode2");
        		 
        		sql="insert into HRM_PAY_GLOBAL_BANK_MST(BANK_ID,BANK_NAME,BANK_SHORT_NAME,MICR_CODE,IFSC_CODE,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,ALIAS_CODE1,ALIAS_CODE2)" +
        			"values(?,?,?,?,?,?,?,?,?,?,?)";
           
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, bankid);
		st.setString(2, bankname);
		st.setString(3, bankshortname);	
		st.setString(4, micrcode);
		st.setString(5, ifsccode);
		st.setString(6, remarks);
		st.setString(7, updatedby);
		st.setTimestamp(8, ts);
		st.setString(9, "CR");
		st.setString(10,aliascode1);
		st.setString(11,aliascode2);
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
        	sql="select * from HRM_PAY_GLOBAL_BANK_MST order by BANK_ID";
        	ResultSet result = st.executeQuery(sql);
        	xml+="<response>";
		while (result.next()) 
		{

			try
			{
	
	sql="select BANK_ID from HRM_PAY_GLOBAL_BANK_MST where BANK_ID=?";
//	 System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	st1.setString(1, result.getString("BANK_ID"));
	ResultSet result1 = st1.executeQuery();	
          }catch (Exception e) 
          {
	e.printStackTrace();
         }

		
	j++;	
				
		count++;
		
		xml+=
		"<BANK_ID>"+result.getString("BANK_ID")+"</BANK_ID>"
		+"<BANK_NAME>"+result.getString("BANK_NAME")+"</BANK_NAME>"
		+"<BANK_SHORT_NAME>"+result.getString("BANK_SHORT_NAME")+"</BANK_SHORT_NAME>"
		+"<MICR_CODE>"+result.getString("MICR_CODE")+"</MICR_CODE>"
		+"<IFSC_CODE>"+result.getString("IFSC_CODE")+"</IFSC_CODE>"
		+"<ALIAS_CODE1>"+result.getString("ALIAS_CODE1")+"</ALIAS_CODE1>"
		+"<ALIAS_CODE2>"+result.getString("ALIAS_CODE2")+"</ALIAS_CODE2>"
		+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>"
		 +"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
		}
	System.out.println("j value"+j +sql);

	if (count == 0) 
	{
	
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
        	 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
       		 bankid=bankid.replaceAll(" ", "");  
       		 bankname=request.getParameter("bankname");
       		 bankshortname=request.getParameter("bankshortname");
       		 micrcode=request.getParameter("micrcode");
       		 ifsccode=request.getParameter("ifsccode");
       		 remarks=request.getParameter("remarks");
       		 aliascode1=request.getParameter("aliascode1");
   		     aliascode2=request.getParameter("aliascode2");
            	
        sql="update HRM_PAY_GLOBAL_BANK_MST set BANK_ID=?,BANK_NAME=?,BANK_SHORT_NAME=?,MICR_CODE=?,IFSC_CODE=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD',ALIAS_CODE1=?,ALIAS_CODE2=? where BANK_ID=?" ;
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, bankid);
		st.setString(2, bankname);
		st.setString(3, bankshortname);
		st.setString(4, micrcode);
		st.setString(5, ifsccode);
		st.setString(6, remarks);
		
		st.setString(7, updatedby);
		st.setTimestamp(8, ts);
		st.setString(9,aliascode1);
		st.setString(10,aliascode2);
		st.setString(11, bankid);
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
        	try
        	{
        		 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
           		 bankid=bankid.replaceAll(" ", "");  
        	sql="delete from HRM_PAY_GLOBAL_BANK_MST where BANK_ID='"+bankid+"'" ;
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
        	try
        	{
        		 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
          		 bankid=bankid.replaceAll(" ", "");  
          		 bankname=request.getParameter("bankname");
          		 bankshortname=request.getParameter("bankshortname");
          		 micrcode=request.getParameter("micrcode");
          		 ifsccode=request.getParameter("ifsccode");
          		 remarks=request.getParameter("remarks");
          		 aliascode1=request.getParameter("aliascode1");
       		     aliascode2=request.getParameter("aliascode2");
            	
        sql="update HRM_PAY_GLOBAL_BANK_MST set BANK_ID=?,BANK_NAME=?,BANK_SHORT_NAME=?,MICR_CODE=?,IFSC_CODE=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR',ALIAS_CODE1=?,ALIAS_CODE2=? where BANK_ID=?" ;
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
        st.setString(1, bankid);
		st.setString(2, bankname);
		st.setString(3, bankshortname);	
		st.setString(4, micrcode);	
		st.setString(5, ifsccode);	
		st.setString(6, remarks);	
		st.setString(7, updatedby);
		st.setTimestamp(8, ts);	
		
		st.setString(9,aliascode1);
		st.setString(10,aliascode2);
		
        st.setString(11, bankid);	
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e)
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try
        	{
        		 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
          		 bankid=bankid.replaceAll(" ", "");  
        	sql="select * from HRM_PAY_GLOBAL_BANK_MST where BANK_ID='"+bankid+"'" ;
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
        	try
        	{
        		 bankid = request.getParameter("bankid")!=null?request.getParameter("bankid").trim():""; 
          		 bankid=bankid.replaceAll(" ", "");  
        	sql="select * from HRM_PAY_GLOBAL_BANK_MST where BANK_ID='"+bankid+"'";
        System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			 xml="<response><status>success</status><value>no</value><bankid>"+result.getString("BANK_ID")+"</bankid>" +
			 		"<bankname>"+result.getString("BANK_NAME")+"</bankname>" +
			 		"<bankshortname>"+result.getString("BANK_SHORT_NAME")+"</bankshortname>" +	
			 		"<micrcode>"+result.getString("MICR_CODE")+"</micrcode>" +
			 		"<ifsccode>"+result.getString("IFSC_CODE")+"</ifsccode>" +
			 		"<alias_code1>"+result.getString("ALIAS_CODE1")+"</alias_code1>" +
			 		"<alias_code2>"+result.getString("ALIAS_CODE2")+"</alias_code2>" +
			 		"<remarks>"+result.getString("REMARKS")+"</remarks>" +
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
