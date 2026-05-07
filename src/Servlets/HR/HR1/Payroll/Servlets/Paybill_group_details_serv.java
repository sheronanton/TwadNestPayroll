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

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

public class Paybill_group_details_serv extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    private static final String DOC_TYPE = null;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
        Connection con=null;
        try {
                    
        	LoadDriver driver = new LoadDriver();
			con=driver.getConnection();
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
        int auto_no=0;
        response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        response.setHeader("Cache-Control","no-cache");  
  
        System.out.println("java");
        
        String command;  
        command = request.getParameter("command");
       
        
         if(command.equalsIgnoreCase("Get")) 
         {
            
            xml="<response><command>get</command>";
            try
            {
                  
            	    int txtOffice_Id=Integer.parseInt(request.getParameter("txtOffice_Id"));
                    ps=con.prepareStatement("select a.office_id, b.office_name,a.pay_bill_group_id,a.pay_bill_group_desc,a.pay_bill_group_short_desc,a.PROCESS_FLOW_ID from hrm_pay_bill_group_mst a,com_mst_offices b where a.office_id=b.office_id and a.office_id=?  order by PAY_BILL_GROUP_ID");
                    ps.setInt(1,txtOffice_Id);
                    rs=ps.executeQuery();
                    
                    xml=xml+"<flag>success</flag>";
                        
                        while(rs.next())
                        {
                        	
                        	xml=xml+"<office_id>"+rs.getString("office_id")+"</office_id>"; 
                        	xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
                            xml=xml+"<group_id>"+rs.getString("pay_bill_group_id")+"</group_id>";  
                            xml=xml+"<group_desc>"+rs.getString("pay_bill_group_desc")+"</group_desc>"; 
                            xml=xml+"<group_short_desc>"+rs.getString("pay_bill_group_short_desc")+"</group_short_desc>"; 
                                                  
                            if(rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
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
            System.out.println("xml   :"+xml);
          
        }
         
        else if(command.equalsIgnoreCase("Add")) 
        {  
            
        	System.out.println("calling to add");
          //String salary_type_id=request.getParameter("salary_type_id"); //2
            int office_Id=Integer.parseInt(request.getParameter("office_Id")); 
           String groupid=request.getParameter("group_id");
            String group_desc=request.getParameter("group_desc");
            String group_short_desc=request.getParameter("group_short_desc");
            int ac_unit=Integer.parseInt(request.getParameter("ac_unit"));
    // int txtgoroup_id=Integer.parseInt(request.getParameter("txtgoroup_id")); 
           // String payScale=request.getParameter("payscale"); //3
           
            xml="<response><command>Add</command>";
            
            int val=0;
            
            try{
            	//pss=con.prepareStatement("select count(office_id) from hrm_pay_bill_group_mst where office_id='"+office_Id+"'");
            	 ps=con.prepareStatement("select max(PAY_BILL_GROUP_ID) from HRM_PAY_BILL_GROUP_MST where office_id=?");
            	 ps.setInt(1,office_Id);
                 rs=ps.executeQuery();

                 if(rs.next())
                 {

                 auto_no=(rs.getInt(1))+1;
             
                 }
                 else
                 {
                	 auto_no=1;
                 }
       
                        ps=con.prepareStatement("insert into hrm_pay_bill_group_mst(PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC,PAY_BILL_GROUP_SHORT_DESC,OFFICE_ID,PROCESS_FLOW_ID,ACCOUNTING_UNIT_ID) values('"+groupid+"','"+group_desc+"','"+group_short_desc+"',"+office_Id+",'CR',"+ac_unit+")");
                        ps.executeUpdate();
                        System.out.println("inserted");
                        ps=con.prepareStatement("select a.office_id, b.office_name,a.pay_bill_group_id,a.pay_bill_group_desc,a.pay_bill_group_short_desc,a.PROCESS_FLOW_ID from hrm_pay_bill_group_mst a,com_mst_offices b where a.office_id=b.office_id order by PAY_BILL_GROUP_ID");
                        rs=ps.executeQuery();
                        
                        xml=xml+"<flag>success</flag>";
                            
                            while(rs.next())
                            {
                            	
                            	xml=xml+"<office_id>"+rs.getString("office_id")+"</office_id>"; 
                            	xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
                                xml=xml+"<group_id>"+rs.getString("pay_bill_group_id")+"</group_id>";  
                                xml=xml+"<group_desc>"+rs.getString("pay_bill_group_desc")+"</group_desc>"; 
                                xml=xml+"<group_short_desc>"+rs.getString("pay_bill_group_short_desc")+"</group_short_desc>"; 
                                                      
                                if(rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
                                {
                                xml=xml+"<vali>DISABLE</vali>";
                                }
                                else
                                {
                                	  xml=xml+"<vali>ENABLE</vali>";
                                }
                            }
                        
                   
            }
            catch(SQLException e) 
            {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
            System.out.println("add xml"+xml);
           
        }
         
        else if(command.equalsIgnoreCase("loadname")) 
        {  
            
        	System.out.println("calling to loadname");
          // String salary_type_id=request.getParameter("salary_type_id"); //2
        	 int txtOffice_Id=Integer.parseInt(request.getParameter("txtOffice_Id"));
        	 System.out.println("txtOffice_Id"+txtOffice_Id);
           // String payScale=request.getParameter("payscale"); //3
           System.out.println("office id     :"+txtOffice_Id);
            xml="<response><command>loadname</command>";
            
            int val=0;
            
            try
            {
            	        ps=con.prepareStatement("select office_name from com_mst_offices where office_id='"+txtOffice_Id+"'");
                        rs=ps.executeQuery();
                        
                        xml=xml+"<flag>success</flag>";
                            
                            while(rs.next())
                            {
                            	
                            	xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";      
                         
                            }
            	
                             
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
            System.out.println("office name xml"+xml);
           
        }
         
   else if(command.equalsIgnoreCase("Update")) 
   {          
    	//int office_Id=Integer.parseInt(request.getParameter("office_Id")); 
        String groupid=request.getParameter("groupid");
        String group_desc=request.getParameter("group_desc");
        String group_short_desc=request.getParameter("group_short_desc");
    	
        	 // String salary_type_id=request.getParameter("salary_type_id"); //2
       int office_Id=Integer.parseInt(request.getParameter("office_Id")); //1
            xml="<response><command>Update</command>";          
            try
            {
                
            	//update hrm_pay_oldscale_mst set old_pay_scale='1000-20',gradepay_code='222',process_flow_status_id='MD',updated_date=clock_timestamp(),updated_by_user_id='11263' where old_payscale_code='2'
            	 HttpSession session=request.getSession(false);
            	//UserProfile up=null;
               // up=(UserProfile)session.getAttribute("UserProfile");
                //int emp_code=up.getEmployeeId();
                String updatedby=(String)session.getAttribute("UserId");
                
               
            	ps=con.prepareStatement("update HRM_PAY_BILL_GROUP_MST set PAY_BILL_GROUP_DESC=?,PAY_BILL_GROUP_SHORT_DESC=?,updated_date=clock_timestamp(),updated_by_user_id=?,PROCESS_FLOW_ID='MD' where PAY_BILL_GROUP_ID=? and OFFICE_ID=?");
              
                ps.setString(1,group_desc);
                ps.setString(2,group_short_desc);
               
                ps.setString(3,updatedby);
                ps.setString(4,groupid);
                ps.setInt(5,office_Id);
               
                
                ps.executeUpdate();
                ps=con.prepareStatement("select a.office_id, b.office_name,a.pay_bill_group_id,a.pay_bill_group_desc,a.pay_bill_group_short_desc,a.PROCESS_FLOW_ID from hrm_pay_bill_group_mst a,com_mst_offices b where a.office_id=b.office_id order by PAY_BILL_GROUP_ID");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next())
                    {
                    	
                    	xml=xml+"<office_id>"+rs.getString("office_id")+"</office_id>"; 
                    	xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
                        xml=xml+"<group_id>"+rs.getString("pay_bill_group_id")+"</group_id>";  
                        xml=xml+"<group_desc>"+rs.getString("pay_bill_group_desc")+"</group_desc>"; 
                        xml=xml+"<group_short_desc>"+rs.getString("pay_bill_group_short_desc")+"</group_short_desc>"; 
                                              
                        if(rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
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
        	  //int numbers = Integer.parseInt(request.getParameter("tid1"));
        	  int office_Id=Integer.parseInt(request.getParameter("office_Id"));
        	  String groupid=request.getParameter("groupid");      	  
                ps=con.prepareStatement("delete from HRM_PAY_BILL_GROUP_MST where pay_bill_group_id=? and office_id=?");
                ps.setString(1,groupid);
                ps.setInt(2,office_Id);
                ps.executeUpdate();
                ps=con.prepareStatement("select a.office_id, b.office_name,a.pay_bill_group_id,a.pay_bill_group_desc,a.pay_bill_group_short_desc,a.PROCESS_FLOW_ID from hrm_pay_bill_group_mst a,com_mst_offices b where a.office_id=b.office_id order by PAY_BILL_GROUP_ID");
                rs=ps.executeQuery();
                
                xml=xml+"<flag>success</flag>";
                    
                    while(rs.next())
                    {
                    	
                    	xml=xml+"<office_id>"+rs.getString("office_id")+"</office_id>"; 
                    	xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
                        xml=xml+"<group_id>"+rs.getString("pay_bill_group_id")+"</group_id>";  
                        xml=xml+"<group_desc>"+rs.getString("pay_bill_group_desc")+"</group_desc>"; 
                        xml=xml+"<group_short_desc>"+rs.getString("pay_bill_group_short_desc")+"</group_short_desc>"; 
                                              
                        if(rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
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
            System.out.println("delete xml:"+xml);
        }
        else if(command.equalsIgnoreCase("validate")) 
        {
        	
            
            
            xml="<response><command>validate</command>";
           try{
         	  //System.out.println(request.getQueryString());
        	  // int numbers = Integer.parseInt(request.getParameter("tid1"));
        	   String groupid=request.getParameter("groupid");
        	   int office_Id=Integer.parseInt(request.getParameter("office_Id"));
        	   
        	   
                 //t_id = Integer.getInteger(request.getParameter("t_id"));
         	 // t_id = request.getParameter("tid1");
         	   HttpSession session=request.getSession(false);
           //	UserProfile up=null;
               //up=(UserProfile)session.getAttribute("UserProfile");
              // int emp_code=up.getEmployeeId();
               String updatedby=(String)session.getAttribute("UserId");
             
                 ps=con.prepareStatement("update  HRM_PAY_BILL_GROUP_MST set PROCESS_FLOW_ID='FR',updated_date=clock_timestamp(),updated_by_user_id=? where pay_bill_group_id=? and office_id=?");
                 ps.setString(1,updatedby);
                 ps.setString(2,groupid);
                 ps.setInt(3,office_Id);
                 ps.executeUpdate();
                 System.out.println("validated");
             
                 ps=con.prepareStatement("select a.office_id, b.office_name,a.pay_bill_group_id,a.pay_bill_group_desc,a.pay_bill_group_short_desc,a.PROCESS_FLOW_ID from hrm_pay_bill_group_mst a,com_mst_offices b where a.office_id=b.office_id order by PAY_BILL_GROUP_ID");
                 rs=ps.executeQuery();
                 
                 xml=xml+"<flag>success</flag>";
                     
                     while(rs.next())
                     {
                     	
                     	 xml=xml+"<office_id>"+rs.getString("office_id")+"</office_id>"; 
                     	 xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
                         xml=xml+"<group_id>"+rs.getString("pay_bill_group_id")+"</group_id>";  
                         xml=xml+"<group_desc>"+rs.getString("pay_bill_group_desc")+"</group_desc>"; 
                         xml=xml+"<group_short_desc>"+rs.getString("pay_bill_group_short_desc")+"</group_short_desc>"; 
                                               
                         if(rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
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
         
        
         
       
        out.println(xml);
        out.close();
        

        }

        
  }
