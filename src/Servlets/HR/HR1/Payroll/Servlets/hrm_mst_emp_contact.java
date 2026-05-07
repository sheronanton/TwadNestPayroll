package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.Security.classes.UserProfile;

public class hrm_mst_emp_contact extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    private static final String DOC_TYPE = null;
    Connection con=null;
    
    ResultSet rs=null,rss=null;
    PreparedStatement ps=null,pss=null,pss1=null;
    String xml="";
    int t_id=0;
    String t_desc;
   

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        try {
            
            ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rs1.getString("Config.DSN");
            String strhostname=rs1.getString("Config.HOST_NAME");
            String strportno=rs1.getString("Config.PORT_NUMBER");
            String strsid=rs1.getString("Config.SID");
            String strdbusername=rs1.getString("Config.USER_NAME");
            String strdbpassword=rs1.getString("Config.PASSWORD");
//            ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
            ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

            Class.forName(strDriver.trim());
            con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
}
catch(Exception e)
{
e.printStackTrace();
  System.out.println("Exception in openeing connection :"+e); 
  //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
  
}
    }

    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
    	
    	 HttpSession session=request.getSession(false);
        
    	  int count=0;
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
      
        response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        response.setHeader("Cache-Control","no-cache");  
        UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
	      
   	    System.out.println("user id::"+empProfile.getEmployeeId());
   	int empid=empProfile.getEmployeeId(); 
   	String update_user=(String)session.getAttribute("UserId");
        System.out.println("java"+update_user);
        
        String command;  
        command = request.getParameter("command");
        
        session=request.getSession(false);
        
       
        	if(command.equalsIgnoreCase("insert")) 
        {
        		
        		
        		
        		
        	int id=Integer.parseInt(request.getParameter("id")); //1
            String Adrs1=request.getParameter("Adrs1"); //2
            String Adrs2=request.getParameter("Adrs2");
            String Adrs3=request.getParameter("Adrs3");
            String pin=request.getParameter("pin");
            String disct=request.getParameter("disct");
            String phone=request.getParameter("phone");
            
            
            String PerAdrs1=request.getParameter("PerAdrs1");
            String PerAdrs2=request.getParameter("PerAdrs2");
            String PerAdrs3=request.getParameter("PerAdrs3");
            String PerPin=request.getParameter("PerPin");
            String PerDisct=request.getParameter("PerDisct");
            String Perphone=request.getParameter("Perphone");
            String Mob=request.getParameter("Mob");
            String email=request.getParameter("email");
            
            xml="<response>";          
            try{
            pss=con.prepareStatement("select count(*) from HRM_MST_EMP_CONTACT_INFO where EMPLOYEE_ID="+id);
           rss= pss.executeQuery();
          if(rss.next())
          {
        	  count=rss.getInt(1);
        	  System.out.println("count of record"+count);
          }
            
            }
            catch(Exception e)
            {
         
            e.printStackTrace();
            }
            
           
            try{
            	if(count>0)
          	  {
          	  pss1=con.prepareStatement("update HRM_MST_EMP_CONTACT_INFO set present_res_address1=?,present_res_address2=?,present_res_address3=?,present_res_pincode=?,present_res_district_code=?,present_res_phone=?,permanent_res_address1=?,permanent_res_address2=?,permanent_res_address3=?,permanent_res_pincode=?,permanent_res_district_code=?,contact_phone_no=?,contact_cell_no=?,email_addr=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? where EMPLOYEE_ID=?");
          	 
          	pss1.setString(1,Adrs1);
          	pss1.setString(2,Adrs2);
          	pss1.setString(3,Adrs3);
          System.out.println(pin+"fgfg");
         
            	 pss1.setInt(4,Integer.parseInt(pin));
             
             
             
             if(!disct.equals("null"))
            	 pss1.setInt(5,0);
             else
            	 pss1.setInt(5,0);
             
      
            	
            	 pss1.setString(6,phone);
             	
             pss1.setString(7,PerAdrs1);
             pss1.setString(8,PerAdrs2);
             pss1.setString(9,PerAdrs3);
             
    
            	 pss1.setInt(10,Integer.parseInt(PerPin));
          
	   
             if(!PerDisct.equals("null"))
            	 pss1.setInt(11,0);
             else
            	 pss1.setInt(11,0);
             
             
             pss1.setString(12,Perphone);
  	        
  	      
  	        	pss1.setLong(13,Long.parseLong(Mob));
  	        
  	        	
  	      pss1.setString(14,email); 
  	    pss1.setString(15,update_user);
        pss1.setTimestamp(16, new Timestamp(System.currentTimeMillis()));
  	      
  	    pss1.setInt(17,id);
          	  pss1.execute();
          	 con.commit();
          	xml=xml+"<flag>success</flag>";
          System.out.println(xml);
          	  }
            	else{
            	ps=con.prepareStatement("insert into HRM_MST_EMP_CONTACT_INFO (EMPLOYEE_ID,present_res_address1,present_res_address2,present_res_address3,present_res_pincode,present_res_district_code,present_res_phone,permanent_res_address1,permanent_res_address2,permanent_res_address3,permanent_res_pincode,permanent_res_district_code,UPDATED_BY_USER_ID,UPDATED_DATE,contact_phone_no,contact_cell_no,email_addr)  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                ps.setInt(1,id);
                ps.setString(2,Adrs1);
                ps.setString(3,Adrs2);
                ps.setString(4,Adrs3);
              
               
                ps.setInt(5,Integer.parseInt(pin));
               
                
                
                if(!disct.equals("null"))
                ps.setInt(6,0);
                else
                	 ps.setInt(6,0);
                
               
                	ps.setString(7,phone);
               
                ps.setString(8,PerAdrs1);
                ps.setString(9,PerAdrs2);
                ps.setString(10,PerAdrs3);
                ps.setInt(11,Integer.parseInt(PerPin));
               
	   
                if(!PerDisct.equals("null"))
                	ps.setInt(12,0);
                else
                	ps.setInt(12,0);
                
                ps.setString(13,update_user);
     	       	ps.setTimestamp(14, new Timestamp(System.currentTimeMillis()));
     	        ps.setString(15,Perphone);
     	        
     	       ps.setLong(16,Long.parseLong(Mob));
     	     
     	    
     	        ps.setString(17,email);          
                ps.execute();
                con.commit();
                
                xml=xml+"<flag>success</flag>";
            	}
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag> </response>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
        }
       

       
        out.println(xml);
        out.close();
        

        }

        
  }
