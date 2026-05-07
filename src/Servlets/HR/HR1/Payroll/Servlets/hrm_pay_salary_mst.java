package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

public class hrm_pay_salary_mst extends HttpServlet 
{  
    private Connection connection=null;
    private Statement statement=null;    
    private ResultSet results2=null;
    private ResultSet results3=null;
    private PreparedStatement ps=null;
    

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
                  System.out.println("Exception in creating statement:"+e);
              }          
           }
          catch(Exception e)
          {
             System.out.println("Exception in openeing connection:"+e);
          }

    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
        
        
        /**
         * Variables Declaration 
         */
        String strCommand = ""; 
        String xml="";
        int ret_code=0;
        String salarycode=null;
        String salarydesc="";
        String strsalary_shortdesc="";       
        String process_flow_id=null;
        
        /**
         * Set Content Type
         */
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();    
        response.setHeader("Cache-Control","no-cache");
        
        
        /**
         * Session Checking 
         */
        HttpSession session=request.getSession(false);
        try
        {            
            if(session==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
            System.out.println(session);
                
        }catch(Exception e)
        {
           System.out.println("Redirect Error :"+e);
        }
        
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        
        
        /**
         * Command Parameter 
         */
        try
        {
          strCommand = request.getParameter("command");      
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
        
        try {
            /** Get Bank ID */
            salarycode= request.getParameter("salarycode");          
        }
        catch(Exception e) {
            System.out.println(e);
        }
        
        try
        {
            /** Get Bank Name */
        	salarydesc = request.getParameter("salarydesc").toUpperCase();            
            System.out.println("Bank Name -->"+salarydesc);
            
            /** Get Bank Short Description Name */
            strsalary_shortdesc = request.getParameter("salary_shortdesc").toUpperCase();            
            System.out.println("salary short Desc -->"+strsalary_shortdesc);
            
          
            
        }        
        catch(Exception e)
        { 
            System.out.println("in getting values in all other values **** "+ e);
        }

        
        
        /** 
         *  Delete Operation 
         */
           if(strCommand.equalsIgnoreCase("Delete"))
           {
                    xml="<response><command>Delete</command>";
                    try
                    {
                      salarycode= request.getParameter("salarycode");                      
                    }
                    catch(Exception e)
                    { 
                        System.out.println("in getting values in cadre id**** "+ e);
                    }        
                    
                    
                    try
                    {
                    
                           PreparedStatement pstmt = connection.prepareStatement("delete from hrm_pay_salary_types_mst where salary_type_code=?");
                           pstmt.setString(1,salarycode);
                           pstmt.executeUpdate();                           
                           xml=xml+"<flag>success</flag><salarycode>"+salarycode+"</salarycode>";
                           pstmt.close();
                    }
                    catch(SQLException e) 
                    {
                      ret_code = e.getErrorCode();
                      System.err.println(ret_code + e.getMessage());
                      xml=xml+"<flag>failure</flag>";
                    }
                    xml=xml+"</response>";
                        
            }
           else if(strCommand.equalsIgnoreCase("Validate"))
           {
                    xml="<response><command>Validate</command>";
                    try
                    {
                      salarycode= request.getParameter("salarycode");                      
                    }
                    catch(Exception e)
                    { 
                        System.out.println("in getting values in salarycode**** "+ e);
                    }        
                    System.out.println(salarycode);
                    
                    try
                    {
                    
                           PreparedStatement pstmt = connection.prepareStatement("Update hrm_pay_salary_types_mst set process_flow_status_id='FR' where salary_type_code=?");
                           pstmt.setString(1,salarycode);
                           pstmt.executeUpdate();                           
                           xml=xml+"<flag>success</flag><salarycode>"+salarycode+"</salarycode>";
                           pstmt.close();
                    }
                    catch(SQLException e) 
                    {
                      ret_code = e.getErrorCode();
                      System.err.println(ret_code + e.getMessage());
                      xml=xml+"<flag>failure</flag>";
                    }
                    xml=xml+"</response>";
                        
            }
       
              
            /**
             * Updation Operation 
             */
            
             else if(strCommand.equalsIgnoreCase("Update"))
             {
                    xml="<response><command>Update</command>";
                    try
                    {
                            CallableStatement pstmt = connection.prepareCall("{call HRM_pay_salarytypePROCEDURE(?,?,?,?,?,?,?)}");
                                            
                            pstmt.setString(1, salarycode);
                            pstmt.setString(2, salarydesc);
                            pstmt.setString(3, strsalary_shortdesc);
                           
                            pstmt.registerOutParameter(4,Types.NUMERIC);
                            pstmt.setString(5,"update");
                            pstmt.setString(6,userid);
                            
                            long l=System.currentTimeMillis();
                            Timestamp ts=new Timestamp(l);
                            pstmt.setTimestamp(7,ts);
                            pstmt.execute();
                            
                            int errcode=pstmt.getInt(4);
                            System.out.println("SQLCODE:::"+errcode);
                            if(errcode!=0)
                            {
                               xml=xml+"<flag>failure</flag>";
                            }
                            else
                                xml=xml+"<flag>success</flag>";
                            pstmt.close();
                                    
                    }        
                    catch(SQLException e) 
                    {
                      ret_code = e.getErrorCode();
                      System.err.println(ret_code + e.getMessage());
                      xml=xml+"<flag>failure</flag>";                                               
                    }
                    xml=xml+"</response>";
           }
                
        /**
         * Record Adding 
         */
        else if(strCommand.equalsIgnoreCase("Add"))
        {
                     xml="<response><command>Add</command>";
                     int cnt=0;
                     
                     try {                        
                         String sql="select  count(*) as cnt from hrm_pay_salary_types_mst where salary_type_code like '%"+ salarycode +"%'";
                         System.out.println(sql);
                         ps=connection.prepareStatement(sql);
                         results3=ps.executeQuery();
                         while (results3.next()) {
                          cnt=results3.getInt("cnt");
                         }
                         
                         if(cnt == 0)
                         {                            
                               CallableStatement pstmt = connection.prepareCall("{call HRM_pay_salarytypePROCEDURE(?,?,?,?,?,?,?)}");
                               pstmt.setString (1,salarycode);                                                            
                               pstmt.setString(2, salarydesc);
                               pstmt.setString(3, strsalary_shortdesc);                                                       
                               
                               pstmt.registerOutParameter(4,Types.NUMERIC);
                               pstmt.setString(5,"insert");
                               pstmt.setString(6,userid);
                               
                               long l=System.currentTimeMillis();
                               Timestamp ts=new Timestamp(l);
                               pstmt.setTimestamp(7,ts);
                               
                               pstmt.executeUpdate();
                             //   salarycode = pstmt.getString(1);
                                
                                  //  System.out.println("value is:"+pstmt.getInt(1));
                                    int errcode=pstmt.getInt(4);
                                    System.out.println("SQLCODE:::"+errcode);
                                    if(errcode!=0)
                                    {
                                           xml=xml+"<flag>failure</flag>";
                                    }
                                    else                                    
                                       xml=xml+"<flag>success</flag>";                                       
                                      // xml=xml+"<salarycode>"+salarycode+"</salarycode>";
                                       pstmt.close();
                         }
                         else {
                             xml=xml+"<flag>Already</flag>";
                         }
                                                
                      }        
                      catch(SQLException e) 
                      {
                        ret_code = e.getErrorCode();
                        System.err.println(ret_code + e.getMessage());
                        xml=xml+"<flag>failure</flag>";
                      }
                      
                      xml=xml+"</response>";
                      
        }
        
        
        
        /**
         * Fetch All Records from DB 
         */
        else if(strCommand.equals("Get"))
        { 
              xml="<response><command>Get</command>";
                  try {
                   System.out.println("bef res");
                   
            
                   results2 = statement.executeQuery("select * from HRM_pay_salary_types_mst  ");
                      System.out.println("aft res");
                             try
                             {
                                 xml=xml+"<flag>success</flag>";
                             while(results2.next())
                           { 
                            
                                salarycode=results2.getString("salary_type_code");
                               salarydesc=results2.getString("salary_type_desc");
                               
                               strsalary_shortdesc=results2.getString("SALARY_TYPE_SHORT_DESC");
                              process_flow_id=results2.getString("process_flow_status_id");
                              
                               xml=xml+ "<salarycode>" + salarycode + "</salarycode><salarydesc>" + salarydesc + "</salarydesc><salary_shortdesc>" + strsalary_shortdesc + "</salary_shortdesc><process_flow_id>"+process_flow_id+"</process_flow_id>";
                           }
                             }catch(Exception aee){System.out.println("Exception in the getting values OF GET: " + aee);}  
                           results2.close();
                           response.setHeader("cache-control","no-cache");
                      }
                      catch(Exception e1)
                      {             System.out.println("Exception is in Get"+e1);
                          xml=xml+"<flag>failure</flag>";
                      }
                  xml=xml+"</response>";
              }  
        
        
        
        
              System.out.println("xml is : " + xml);
              pw.write(xml);
              pw.flush();
              pw.close();
        
    }
    
   
                
    
}
