package Servlets.HR.HR1.Masters.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class MenuServlet extends HttpServlet 
{
    private static final String CONTENT_TYPE = "text/html; charset=windows-1252";
      private Connection connection=null;
      private Statement statement=null;
      private ResultSet results=null;
      private ResultSet results1=null;
      private PreparedStatement ps=null;
      private PreparedStatement ps1=null;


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
                           
//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                          Class.forName(strDriver.trim());
                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());

              try
              {
                statement=connection.createStatement();
                connection.clearWarnings();
              }
              catch(SQLException e)
              {
                 // System.out.println("Exception in creating statement:"+e);
              }          
           }
          catch(Exception e)
          {
            // System.out.println("Exception in openeing connection:"+e);
          }
    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException 
    {
        String strCommand = ""; 
           String xml="";
           String xml1="";
           PrintWriter pw=response.getWriter();
           response.setContentType("text/xml");
           response.setHeader("cache-control","no-cache");
           HttpSession session=request.getSession(true);
           String userid=(String)(session.getAttribute("userid"));
        //   System.out.println("servlet called");
           
           String str="";
           
           
        try
        {
            //HttpSession session=request.getSession(false);
            if(session==null)
            {
              //  System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
            
            }
        //    System.out.println(session);
                
        }catch(Exception e)
        {
      //  System.out.println("Redirect Error :"+e);
        }
        
           
            try
           {
             str=request.getParameter("Type");

             
           //  System.out.println(str);
            
           }

           catch(Exception e)
           {
             e.printStackTrace();
           }
        if(str.equals("major"))
            {
                    try
                    {
                      String strmajor=request.getParameter("First");
                      String sql="select MINOR_SYSTEM_ID,MINOR_SYSTEM_DESC from SEC_MST_MINOR_SYSTEMS where MAJOR_SYSTEM_ID=?";
                    ps=connection.prepareStatement(sql);
                    ps.setString(1,strmajor);
                    results=ps.executeQuery();
                    while(results.next())
                    {
                      String temp=results.getString("MINOR_SYSTEM_ID");
                      xml=xml+"<option><desc>"+results.getString("MINOR_SYSTEM_DESC")+"</desc><id>"+temp+"</id></option>";
                    }
                   
                    } 
                    
                    catch(Exception e)
                    {
                //    System.out.println(e);
                    }
            }
            
            
        else if(str.equals("minor"))
           {
           try
           {
             String strmajor=request.getParameter("First");
               String strminor=request.getParameter("Second");
           String sql="select SUB_SYSTEM_ID,SUB_SYSTEM_DESC from SEC_MST_SUBSYSTEMS where MAJOR_SYSTEM_ID=? and MINOR_SYSTEM_ID=?";
           ps=connection.prepareStatement(sql);
           ps.setString(1,strmajor);
           ps.setString(2,strminor);
           results=ps.executeQuery();
           while(results.next())
           {
             String temp=results.getString("SUB_SYSTEM_ID");
             xml=xml+"<option><desc>"+results.getString("SUB_SYSTEM_DESC")+"</desc><id>"+temp+"</id></option>";
           }
          
           } 
           
           catch(Exception e)
           {
       //    System.out.println(e);
           }
           }
        else if(str.equals("menucat"))
           {
           try
           {
             String strmajor=request.getParameter("First");
               String strminor=request.getParameter("Second");
               String strsub=request.getParameter("Third");
           String sql1="select distinct(Menu_Category) from SEC_MST_INTRANET_MENUS where MAJOR_SYSTEM_ID=? and MINOR_SYSTEM_ID=? and SUB_SYSTEM_ID=? and Menu_Category is not null order by Menu_Category" ;
           ps1=connection.prepareStatement(sql1);
           ps1.setString(1,strmajor);
           ps1.setString(2,strminor);
           ps1.setString(3,strsub);
           results1=ps1.executeQuery();
           while(results1.next())
           {
             String temp=results1.getString("Menu_Category");
             xml=xml+"<option><desc>"+results1.getString("Menu_Category")+"</desc><id>"+temp+"</id></option>";
           }
          
           } 
           
           catch(Exception e)
           {
        //   System.out.println(e);
           }
           }
        
         

            
        pw.write("<select>"+ xml +"</select>");
         //   System.out.println("xml is" +xml);
         
           
    }
}
