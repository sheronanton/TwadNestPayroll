package Servlets.HR.HR1.Payroll.Servlets;
//Servlets/HR/HR1/Payroll/Servlets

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

public class Old_Pay_Scale extends HttpServlet {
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
                      // System.out.println("Exception in openeing connection :"+e); 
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
  
       // System.out.println("java");
        
        String command;  
        command = request.getParameter("command");
       
        
         if(command.equalsIgnoreCase("Get")) 
         {
            
            xml="<response><command>get</command>";
            try{
                   //select a2.gradepay_code, a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
                    ps=con.prepareStatement("SELECT a1.old_payscale_code, " +
                    		"  a1.OLD_PAY_SCALE, " +
                    		"  a1.GRADEPAY_CODE, " +
                    		"  a1.PROCESS_FLOW_STATUS_ID, " +
                    		"  a2.GRADEPAY, " +
                    		"  a2.PAY_BAND_CODE " +
                    		"FROM " +
                    		"  (SELECT * FROM hrm_pay_oldscale_mst ORDER BY old_payscale_code " +
                    		"  )A1 " +
                    		"LEFT OUTER JOIN " +
                    		"  (SELECT * FROM hrm_pay_gradepay_mst " +
                    		"  )A2 " +
                    		"ON A1.GRADEPAY_CODE=A2.GRADEPAY_CODE");
                    rs=ps.executeQuery();
                    
                    xml=xml+"<flag>success</flag>";
                        
                        while(rs.next()){
                        	
                        	xml=xml+"<gradepay_code>"+rs.getString("gradepay_code")+"</gradepay_code>";      
                            xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                            xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                            xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                            xml=xml+"<PAY_BAND_CODE>"+rs.getString("PAY_BAND_CODE")+"</PAY_BAND_CODE>";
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
         
        else if(command.equalsIgnoreCase("Add")) 
        {  
            //t_id = Integer.getInteger(request.getParameter("t_id"));
            //t_desc= request.getParameter("t_desc");
            String old_scale=request.getParameter("old_scale"); //2
            String scale_Code=request.getParameter("scale_Code"); //1
            String payScale=request.getParameter("payscale"); //3
           
            xml="<response><command>Add</command>";
            
            int val=0;
            
            try{
           // System.out.println("this is add"+t_id+" == "+t_desc);
                
                
            	 //select  a1.old_payscale_code from hrm_pay_oldscale_mst a1 where a1.old_payscale_code=
            	
            	pss=con.prepareStatement("select  count(a1.old_payscale_code) from hrm_pay_oldscale_mst a1 where a1.old_payscale_code='"+scale_Code+"'");
                rss=pss.executeQuery();
                String value="";
                while(rss.next()){

                val=rss.getInt(1);
               // System.out.println("value"+val);
                
                }

            	if(val==1)
            	{
            		 xml=xml+"<flag>same</flag>";
         
            	}
            	else
            	{
            	
            	
            	
            	
            	pss=con.prepareStatement("select a1.gradepay from hrm_pay_gradepay_mst a1 where a1.gradepay_code='"+payScale+"'");
                 rss=pss.executeQuery();

                 while(rss.next()){

                 val=rss.getInt(1);
                 //System.out.println("my output"+rss.getInt(1));
                 }

            	
            	
            	
              
              
               
                        ps=con.prepareStatement("insert into hrm_pay_oldscale_mst VALUES('"+scale_Code+"','"+old_scale+"','"+payScale+"',null,null,'CR')");
                       
                    
                        ps.executeUpdate();
                        /*xml=xml+"<flag>success</flag>";
                        
                        
                    	xml=xml+"<gradepay_code>"+payScale+"</gradepay_code>";     
                        xml=xml+"<old_payscale_code>"+scale_Code+"</old_payscale_code>";  
                        xml=xml+"<old_pay_scale>"+old_scale+"</old_pay_scale>";
                        xml=xml+"<gradepay>"+val+"</gradepay>";
                        */
                        
                        ps=con.prepareStatement("select  a2.gradepay_code,a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code order by a2.old_payscale_code");
                        rs=ps.executeQuery();
                        
                        xml=xml+"<flag>success</flag>";
                            
                            while(rs.next()){
                            	
                            	xml=xml+"<gradepay_code>"+rs.getString("gradepay_code")+"</gradepay_code>";     
                                xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                                xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                                xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                                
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
            
            String a = request.getParameter("scale_Code");
            String b= request.getParameter("old_scale");
            String payscale=request.getParameter("payscale");
            xml="<response><command>Update</command>";          
            try{
                
            	//update hrm_pay_oldscale_mst set old_pay_scale='1000-20',gradepay_code='222',process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id='11263' where old_payscale_code='2'
            	 HttpSession session=request.getSession(false);
            	UserProfile up=null;
                up=(UserProfile)session.getAttribute("UserProfile");
                int emp_code=up.getEmployeeId();
                String updatedby=(String)session.getAttribute("UserId");
                
               
            	ps=con.prepareStatement("update hrm_pay_oldscale_mst set old_pay_scale=?,gradepay_code=?,process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id=? where old_payscale_code=?");
                ps.setString(1,b);
                ps.setString(2,payscale);
                ps.setString(3,updatedby);
                ps.setString(4,a);
               
                
                ps.executeUpdate();
                
                //started
                
                ps=con.prepareStatement("select  a2.gradepay_code,a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code order by a2.old_payscale_code");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next()){
                    	
                    	xml=xml+"<gradepay_code>"+rs.getString("gradepay_code")+"</gradepay_code>";     
                        xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                        xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                        xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                        
                        if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                        {
                        xml=xml+"<vali>DISABLE</vali>";
                        }
                        else
                        {
                        	  xml=xml+"<vali>ENABLE</vali>";
                        }
                    }
                //ended
                
                /*
                pss=con.prepareStatement("select  a1.gradepay from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code and a1.gradepay_code='"+payscale+"'");
                rss=pss.executeQuery();
int val=0;
                while(rss.next()){

                val=rss.getInt(1);
               
                }
               
                xml=xml+"<flag>success</flag>";
                xml=xml+"<gradepay_code>"+payscale+"</gradepay_code>";
                xml=xml+"<old_payscale_code>"+a+"</old_payscale_code>";  
                xml=xml+"<old_pay_scale>"+b+"</old_pay_scale>";
                xml=xml+"<gradepay>"+val+"</gradepay>";
                */
                
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if (command.equalsIgnoreCase("loadpay_ele")) {
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con.prepareStatement("select a1.gradepay_code, a1.gradepay from hrm_pay_gradepay_mst a1  where process_flow_status_id='FR' and PAY_BAND_CODE='"+pay_type+"' order by a1.gradepay");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					xml = xml + "<pay_element_id>"
							+ rss.getString("gradepay_code")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>"
							+ rss.getInt("gradepay")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		//	System.out.println(xml);
		}
        else if(command.equalsIgnoreCase("Delete")) 
        {
           
          
            
           xml="<response><command>Delete</command>";
          try{
        	  //System.out.println(request.getQueryString());
        	  String numbers = request.getParameter("tid1");
                //t_id = Integer.getInteger(request.getParameter("t_id"));
        	 // t_id = request.getParameter("tid1");
        	  
                ps=con.prepareStatement("delete from hrm_pay_oldscale_mst where old_payscale_code=?");
                ps.setString(1,numbers);
                       
                ps.executeUpdate();
               
                
                ps=con.prepareStatement("select  a2.gradepay_code,a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code order by a2.old_payscale_code");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next()){
                    	
                    	xml=xml+"<gradepay_code>"+rs.getString("gradepay_code")+"</gradepay_code>";     
                        xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                        xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                        xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                        
                        if(rs.getString("process_flow_status_id").equalsIgnoreCase("FR"))
                        {
                        xml=xml+"<vali>DISABLE</vali>";
                        }
                        else
                        {
                        	  xml=xml+"<vali>ENABLE</vali>";
                        }
                    }
                /*
                xml=xml+"<flag>success</flag>";
                
                ps=con.prepareStatement("select a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code");
                 rs=ps.executeQuery();
              
                while(rs.next()){
                    xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                    xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                    xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                }
                */
              
          }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
            System.out.println("delete xml:"+xml);
        }
        else if(command.equalsIgnoreCase("validate")) 
        {
        	
            
            
            xml="<response><command>validate</command>";
           try{
         	  //System.out.println(request.getQueryString());
         	  String numbers = request.getParameter("tid1");
                 //t_id = Integer.getInteger(request.getParameter("t_id"));
         	 // t_id = request.getParameter("tid1");
         	   
         	    
         	    
         	   HttpSession session=request.getSession(false);
           	UserProfile up=null;
               up=(UserProfile)session.getAttribute("UserProfile");
               int emp_code=up.getEmployeeId();
               String updatedby=(String)session.getAttribute("UserId");
             
                 ps=con.prepareStatement("update hrm_pay_oldscale_mst set process_flow_status_id='FR',updated_date=clock_timestamp(),updated_by_user_id=? where old_payscale_code=?");
                 ps.setString(1,updatedby);
                 ps.setString(2,numbers);
                        
                 
                 
                 ps.executeUpdate();
               //  System.out.println("validated");
             
               
                 xml=xml+"<flag>success</flag>";
                 
                 ps=con.prepareStatement("select  a2.gradepay_code,a2.old_payscale_code,a2.old_pay_scale,a1.gradepay, a2.process_flow_status_id from hrm_pay_gradepay_mst a1, hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code order by a2.old_payscale_code");
                 rs=ps.executeQuery();
                 
                
                     
                     while(rs.next()){
                     	
                    		xml=xml+"<gradepay_code>"+rs.getString("gradepay_code")+"</gradepay_code>";     
                         xml=xml+"<old_payscale_code>"+rs.getString("old_payscale_code")+"</old_payscale_code>";                
                         xml=xml+"<old_pay_scale>"+rs.getString("old_pay_scale")+"</old_pay_scale>";
                         xml=xml+"<gradepay>"+rs.getString("gradepay")+"</gradepay>";
                         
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

      //  System.out.println(xml);
        out.println(xml);
        out.close();
        

        }

        
  }
