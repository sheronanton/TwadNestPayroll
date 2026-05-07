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

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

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

import Servlets.Security.classes.UserProfile;

public class instn_branch extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    private static final String DOC_TYPE = null;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
        Connection con=null;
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
//                                 ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
        ResultSet rs=null,rss=null;
        PreparedStatement ps=null,pss=null;
        String xml="";
        int t_id=0;
        String t_desc;
        
        response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        response.setHeader("Cache-Control","no-cache");  
  
        //System.out.println("java");
        
        String command;  
        command = request.getParameter("command");
       
        
         if(command.equalsIgnoreCase("Get")) 
         {
            
            xml="<response><command>get</command>";
            try{
            	
            	
            	    String inst_id=request.getParameter("inst_id");
            	    String sql="SELECT a1.instn_branch_id, " 
								+"  a1.instn_branch_name, " 
								+"  a1.instn_branch_short_name, " 
								+"  a2.instn_name, " 
								+"  a1.address1, " 
								+"  a1.address2, " 
								+"  a1.address3, " 
								+"  a1.city, " 
								+"  a1.district_code, " 
								+"  a1.process_flow_status_id, " 
								+"  a2.instn_id " 
								+"FROM " 
								+"  (SELECT INSTN_BRANCH_ID, " 
								+"    INSTN_BRANCH_NAME, " 
								+"    INSTN_ID, " 
								+"    UPDATED_BY_USER_ID, " 
								+"    UPDATED_DATE, " 
								+"    ADDRESS1, " 
								+"    ADDRESS2, " 
								+"    ADDRESS3, " 
								+"    CITY, " 
								+"    DISTRICT_CODE, " 
								+"    INSTN_BRANCH_SHORT_NAME, " 
								+"    PROCESS_FLOW_STATUS_ID " 
								+"  FROM HRM_PAY_INSTN_BRANCH_MST " 
								+"  WHERE INSTN_ID='"+inst_id+"' ORDER BY  INSTN_BRANCH_ID " 
								+"  ) a1 " 
								+"JOIN " 
								+"  (SELECT INSTN_ID, " 
								+"    INSTN_NAME, " 
								+"    INSTN_CATEGORY, " 
								+"    UPDATED_BY_USER_ID, " 
								+"    UPDATED_DATE, " 
								+"    PROCESS_FLOW_STATUS_ID " 
								+"  FROM HRM_PAY_INSTN_MST " 
								+"  )A2 " 
								+"ON a1.instn_id=a2.instn_id";
				    ps=con.prepareStatement(sql);
                    rs=ps.executeQuery();
                    
                    xml=xml+"<flag>success</flag>";
                        
                        while(rs.next()){
                        	
                        	xml=xml+"<instn_branch_id>"+rs.getInt("instn_branch_id")+"</instn_branch_id>";      
                            xml=xml+"<instn_branch_name>"+rs.getString("instn_branch_name")+"</instn_branch_name>";                
                            xml=xml+"<instn_branch_short_name>"+rs.getString("instn_branch_short_name")+"</instn_branch_short_name>";
                            xml=xml+"<instn_name>"+rs.getString("instn_name")+"</instn_name>";
                            xml=xml+"<address1>"+rs.getString("address1")+"</address1>";
                            xml=xml+"<address2>"+rs.getString("address2")+"</address2>";
                            xml=xml+"<address3>"+rs.getString("address3")+"</address3>";
                            xml=xml+"<city>"+rs.getString("city")+"</city>";
                            xml=xml+"<district_code>"+rs.getInt("district_code")+"</district_code>";
                           // xml=xml+"<process_flow_status_id>"+rs.getString("process_flow_status_id")+"</process_flow_status_id>";
                            xml=xml+"<instn_id>"+rs.getString("instn_id")+"</instn_id>";
                            
                            
                            if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                            {
                            xml=xml+"<vali>DISABLE</vali>";
                            }
                            else
                            {
                            	  xml=xml+"<vali>ENABLE</vali>";
                            }
                        }
                    
                    }
           
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
          //  System.out.println("my xml  :"+xml);
          
        }
         
        else if(command.equalsIgnoreCase("Add")) 
        {  
          /*
           * url = "../../../../../instn_branch?command=Add&bran_name="
					+ bran_name + "&bran_id=" + bran_id + "&combo_val="+ opt"&addr1="+ addr1"&addr2="+ addr2"&addr3="+ addr3"&cityy="+ cityy"&dis_code="+ dis_code"&sh_code="+ sh_code;

           */
        	int bran_id=0;//Integer.parseInt(request.getParameter("bran_id")); //1
            String bran_name=request.getParameter("bran_name"); //2
            String combo_val=request.getParameter("combo_val");
            String addr1=request.getParameter("addr1");
            String addr2=request.getParameter("addr2");
            String addr3=request.getParameter("addr3");
            String cityy=request.getParameter("cityy");
            int dis_code=Integer.parseInt(request.getParameter("dis_code"));
            String sh_code=request.getParameter("sh_code");
            
           
           
            xml="<response><command>Add</command>";
            
            int val=0;
            
            try{
           // System.out.println("this is add"+t_id+" == "+t_desc);
                
                
            	 //select  a1.old_payscale_code from hrm_pay_oldscale_mst a1 where a1.old_payscale_code=
            	
            	pss=con.prepareStatement("select coalesce(max(instn_branch_id),0) from hrm_pay_instn_branch_mst");
                rss=pss.executeQuery();
                String value="";
                while(rss.next()){

                val=rss.getInt(1);
                val+=1;
                System.out.println("value"+val);
                
                }

            	String namm="";
            	
            	pss=con.prepareStatement("select instn_name from hrm_pay_instn_mst where instn_id='"+combo_val+"'");
                 rss=pss.executeQuery();

                 while(rss.next()){

                	 namm=rss.getString(1);
                 //System.out.println("my output"+rss.getInt(1));
                 }

          //insert into hrm_pay_instn_branch_mst values(5,'brn_name','brn_id',null,null,'add1','add2','add3','city',34,'sh_name','CR')
                        ps=con.prepareStatement("insert into hrm_pay_instn_branch_mst values("+val+",'"+bran_name+"','"+combo_val+"',null,null,'"+addr1+"','"+addr2+"','"+addr3+"','"+cityy+"',"+dis_code+",'"+sh_code+"','CR')");
                        ps.executeUpdate();
                        ps=con.prepareStatement("select a1.instn_branch_id,a1.instn_branch_name,a1.instn_branch_short_name,a2.instn_name,a1.address1,a1.address2,a1.address3,a1.city,a1.district_code,a1.process_flow_status_id, a2.instn_id from hrm_pay_instn_branch_mst a1,hrm_pay_instn_mst a2 where a1.instn_id=a2.instn_id order by a1.instn_branch_id");
                        rs=ps.executeQuery();
                        
                        xml=xml+"<flag>success</flag>";
                            
                            while(rs.next()){
                            	
                            	xml=xml+"<instn_branch_id>"+rs.getInt("instn_branch_id")+"</instn_branch_id>";      
                                xml=xml+"<instn_branch_name>"+rs.getString("instn_branch_name")+"</instn_branch_name>";                
                                xml=xml+"<instn_branch_short_name>"+rs.getString("instn_branch_short_name")+"</instn_branch_short_name>";
                                xml=xml+"<instn_name>"+rs.getString("instn_name")+"</instn_name>";
                                xml=xml+"<address1>"+rs.getString("address1")+"</address1>";
                                xml=xml+"<address2>"+rs.getString("address2")+"</address2>";
                                xml=xml+"<address3>"+rs.getString("address3")+"</address3>";
                                xml=xml+"<city>"+rs.getString("city")+"</city>";
                                xml=xml+"<district_code>"+rs.getInt("district_code")+"</district_code>";
                               // xml=xml+"<process_flow_status_id>"+rs.getString("process_flow_status_id")+"</process_flow_status_id>";
                                xml=xml+"<instn_id>"+rs.getString("instn_id")+"</instn_id>";
                                
                                
                                if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                                {
                                xml=xml+"<vali>DISABLE</vali>";
                                }
                                else
                                {
                                	  xml=xml+"<vali>ENABLE</vali>";
                                }
                            }
                      
             
                             
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
           // System.out.println("add xml"+xml);
           
        }
        else if(command.equalsIgnoreCase("Update")) 
        {
        	int bran_id=Integer.parseInt(request.getParameter("bran_id")); //1
            String bran_name=request.getParameter("bran_name"); //2
            String combo_val=request.getParameter("combo_val");
            String addr1=request.getParameter("addr1");
            String addr2=request.getParameter("addr2");
            String addr3=request.getParameter("addr3");
            String cityy=request.getParameter("cityy");
            int dis_code=Integer.parseInt(request.getParameter("dis_code"));
            String sh_code=request.getParameter("sh_code");
            
            xml="<response><command>Update</command>";          
            try{
                
            	HttpSession session=request.getSession(false);
            	//UserProfile up=null;
               // up=(UserProfile)session.getAttribute("UserProfile");
                //int emp_code=up.getEmployeeId();
                String updatedby=(String)session.getAttribute("UserId");
                
               
            	ps=con.prepareStatement("update hrm_pay_instn_branch_mst set INSTN_BRANCH_NAME=?,INSTN_ID=?,updated_by_user_id=?,updated_date=clock_timestamp(),ADDRESS1=?,ADDRESS2=?,ADDRESS3=?,CITY=?,DISTRICT_CODE=?,INSTN_BRANCH_SHORT_NAME=?,process_flow_status_id='MD' where INSTN_BRANCH_ID=?");
                ps.setString(1,bran_name);
                ps.setString(2,combo_val);
                ps.setString(3,updatedby);
                ps.setString(4,addr1);
                ps.setString(5,addr2);
                ps.setString(6,addr3);
                ps.setString(7,cityy);
                ps.setInt(8,dis_code);
                ps.setString(9,sh_code);
                ps.setInt(10,bran_id);
                              
                ps.executeUpdate();
                ps=con.prepareStatement("select a1.instn_branch_id,a1.instn_branch_name,a1.instn_branch_short_name,a2.instn_name,a1.address1,a1.address2,a1.address3,a1.city,a1.district_code,a1.process_flow_status_id, a2.instn_id from hrm_pay_instn_branch_mst a1,hrm_pay_instn_mst a2 where a1.instn_id=a2.instn_id order by a1.instn_branch_id");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next()){
                    	
                    	xml=xml+"<instn_branch_id>"+rs.getInt("instn_branch_id")+"</instn_branch_id>";      
                        xml=xml+"<instn_branch_name>"+rs.getString("instn_branch_name")+"</instn_branch_name>";                
                        xml=xml+"<instn_branch_short_name>"+rs.getString("instn_branch_short_name")+"</instn_branch_short_name>";
                        xml=xml+"<instn_name>"+rs.getString("instn_name")+"</instn_name>";
                        xml=xml+"<address1>"+rs.getString("address1")+"</address1>";
                        xml=xml+"<address2>"+rs.getString("address2")+"</address2>";
                        xml=xml+"<address3>"+rs.getString("address3")+"</address3>";
                        xml=xml+"<city>"+rs.getString("city")+"</city>";
                        xml=xml+"<district_code>"+rs.getInt("district_code")+"</district_code>";
                       // xml=xml+"<process_flow_status_id>"+rs.getString("process_flow_status_id")+"</process_flow_status_id>";
                        xml=xml+"<instn_id>"+rs.getString("instn_id")+"</instn_id>";
                        
                        
                        if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                        {
                        xml=xml+"<vali>DISABLE</vali>";
                        }
                        else
                        {
                        	  xml=xml+"<vali>ENABLE</vali>";
                        }
                    }
           
          
                
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("Delete")) 
        {
           
          
            
           xml="<response><command>Delete</command>";
          try{
        	  //System.out.println(request.getQueryString());
        	  int numbers = Integer.parseInt(request.getParameter("tid1"));
                //t_id = Integer.getInteger(request.getParameter("t_id"));
        	 // t_id = request.getParameter("tid1");
        	  
                ps=con.prepareStatement("delete from hrm_pay_instn_branch_mst where instn_branch_id=?");
                ps.setInt(1,numbers);
                       
                ps.executeUpdate();
                ps=con.prepareStatement("select a1.instn_branch_id,a1.instn_branch_name,a1.instn_branch_short_name,a2.instn_name,a1.address1,a1.address2,a1.address3,a1.city,a1.district_code,a1.process_flow_status_id, a2.instn_id from hrm_pay_instn_branch_mst a1,hrm_pay_instn_mst a2 where a1.instn_id=a2.instn_id order by a1.instn_branch_id");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next()){
                    	
                    	xml=xml+"<instn_branch_id>"+rs.getInt("instn_branch_id")+"</instn_branch_id>";      
                        xml=xml+"<instn_branch_name>"+rs.getString("instn_branch_name")+"</instn_branch_name>";                
                        xml=xml+"<instn_branch_short_name>"+rs.getString("instn_branch_short_name")+"</instn_branch_short_name>";
                        xml=xml+"<instn_name>"+rs.getString("instn_name")+"</instn_name>";
                        xml=xml+"<address1>"+rs.getString("address1")+"</address1>";
                        xml=xml+"<address2>"+rs.getString("address2")+"</address2>";
                        xml=xml+"<address3>"+rs.getString("address3")+"</address3>";
                        xml=xml+"<city>"+rs.getString("city")+"</city>";
                        xml=xml+"<district_code>"+rs.getInt("district_code")+"</district_code>";
                       // xml=xml+"<process_flow_status_id>"+rs.getString("process_flow_status_id")+"</process_flow_status_id>";
                        xml=xml+"<instn_id>"+rs.getString("instn_id")+"</instn_id>";
                        
                        
                        if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                        {
                        xml=xml+"<vali>DISABLE</vali>";
                        }
                        else
                        {
                        	  xml=xml+"<vali>ENABLE</vali>";
                        }
                    }
               
            
              
          }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
            //System.out.println("delete xml:"+xml);
        }
        else if(command.equalsIgnoreCase("validate")) 
        {
        	
            
            
            xml="<response><command>validate</command>";
           try{
         	  //System.out.println(request.getQueryString());
         	  int numbers = Integer.parseInt(request.getParameter("tid1"));
                 //t_id = Integer.getInteger(request.getParameter("t_id"));
         	 // t_id = request.getParameter("tid1");
         	   
         	    
         	    
         	   HttpSession session=request.getSession(false);
           //	UserProfile up=null;
               //up=(UserProfile)session.getAttribute("UserProfile");
               //int emp_code=up.getEmployeeId();
               String updatedby=(String)session.getAttribute("UserId");
             
                 ps=con.prepareStatement("update hrm_pay_instn_branch_mst set process_flow_status_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where INSTN_BRANCH_ID=?");
                 ps.setString(1,updatedby);
                 ps.setInt(2,numbers);
                        
                 
                 
                 ps.executeUpdate();
                // System.out.println("validated");
             
               
                
                 ps=con.prepareStatement("select a1.instn_branch_id,a1.instn_branch_name,a1.instn_branch_short_name,a2.instn_name,a1.address1,a1.address2,a1.address3,a1.city,a1.district_code,a1.process_flow_status_id, a2.instn_id from hrm_pay_instn_branch_mst a1,hrm_pay_instn_mst a2 where a1.instn_id=a2.instn_id order by a1.instn_branch_id");
                 rs=ps.executeQuery();
                 
                 xml=xml+"<flag>success</flag>";
                     
                     while(rs.next()){
                     	
                     	xml=xml+"<instn_branch_id>"+rs.getInt("instn_branch_id")+"</instn_branch_id>";      
                         xml=xml+"<instn_branch_name>"+rs.getString("instn_branch_name")+"</instn_branch_name>";                
                         xml=xml+"<instn_branch_short_name>"+rs.getString("instn_branch_short_name")+"</instn_branch_short_name>";
                         xml=xml+"<instn_name>"+rs.getString("instn_name")+"</instn_name>";
                         xml=xml+"<address1>"+rs.getString("address1")+"</address1>";
                         xml=xml+"<address2>"+rs.getString("address2")+"</address2>";
                         xml=xml+"<address3>"+rs.getString("address3")+"</address3>";
                         xml=xml+"<city>"+rs.getString("city")+"</city>";
                         xml=xml+"<district_code>"+rs.getInt("district_code")+"</district_code>";
                        // xml=xml+"<process_flow_status_id>"+rs.getString("process_flow_status_id")+"</process_flow_status_id>";
                         xml=xml+"<instn_id>"+rs.getString("instn_id")+"</instn_id>";
                         
                         
                         if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                         {
                         xml=xml+"<vali>DISABLE</vali>";
                         }
                         else
                         {
                         	  xml=xml+"<vali>ENABLE</vali>";
                         }
                     }
                 
               
                
               
           }
             catch(SQLException e) {
                 xml=xml+"<flag>failure</flag>";
                 e.printStackTrace();
             }
             xml=xml+"</response>";
        }
         
        else if(command.equalsIgnoreCase("autogen")) 
        {
        	xml="<response><command>autogen</command>";
        	
        	//System.out.println("calling my special function");
           try{
         	     ps=con.prepareStatement("select max(instn_branch_id) as length from hrm_pay_instn_branch_mst");
                 rs=ps.executeQuery();
                 
                 xml=xml+"<flag>success</flag>";                     
                     while(rs.next()){                     	
                     	xml=xml+"<length>"+rs.getInt("length")+"</length>";
                     }
                 
           }
             catch(SQLException e) {
                 xml=xml+"<flag>failure</flag>";
                 e.printStackTrace();
             }
             xml=xml+"</response>";
        }
         
        
         
       
        out.println(xml);
        out.close();
        

        }

        
  }
