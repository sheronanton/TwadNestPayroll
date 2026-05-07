package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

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

public class Hrm_Pay_Fixation_Emp_Status_Report extends HttpServlet {
               
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = 
    "text/html; charset=windows-1252";
    
    public void init(ServletConfig config) throws ServletException {
    super.init(config);
    }
 
    public void doPost(HttpServletRequest request,
                   HttpServletResponse response) throws ServletException, 
                                                        IOException {
        String desigval="",newdesigval="";                                                
       
        Connection connection = null;
        
        try {


            ResourceBundle rs = 
                ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString = "";

            String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
            String strdsn = rs.getString("Config.DSN");
            String strhostname = rs.getString("Config.HOST_NAME");
            String strportno = rs.getString("Config.PORT_NUMBER");
            String strsid = rs.getString("Config.SID");
            String strdbusername = rs.getString("Config.USER_NAME");
            String strdbpassword = rs.getString("Config.PASSWORD");

//            ConnectionString = 
//                    strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + 
//                    ":" + strsid.trim();
            ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

            Class.forName(strDriver.trim());
            connection = 
                    DriverManager.getConnection(ConnectionString, strdbusername.trim(), 
                                                strdbpassword.trim());
        } catch (Exception ex) {
            String connectMsg = 
                "Could not create the connection" + ex.getMessage() + " " + 
                ex.getLocalizedMessage();
            System.out.println(connectMsg);
        }
    response.setContentType(CONTENT_TYPE);
       try
            {
                    HttpSession session=request.getSession(false);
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
    
    // JasperDesign jasperDesign = null;
    File reportFile=null;
    
    String offlevel="";
    String office="";
    String officetype="";
    String officeselected="";
    String designationlevel="";
    String designation="";
    String outputtype="";
    String ordertype="";
    String oflevel="";
    String hier="";
    String command="";
    String selectStatus="";
    
    
    Map map=null;
    try {
      
         System.out.println("inside employee details report");
    
         selectStatus=request.getParameter("paystatus");
         System.out.println("selectStatus--->"+selectStatus);
         
        offlevel=request.getParameter("offlevel");
        designationlevel=request.getParameter("designationlevel");
        outputtype=request.getParameter("outputtype");
        ordertype=request.getParameter("ordertype");
        command=request.getParameter("rad_all");
        
        System.out.println("Office Level:"+offlevel);
        System.out.println("Designation  Level:"+designationlevel);
        System.out.println("Output Type:"+outputtype);
        System.out.println("Order Type:"+ordertype);
        System.out.println("command"+command);
        
        designation=request.getParameter("designation");
        System.out.println("Designation  Level:"+designation);
        
        office=request.getParameter("office");
        System.out.println("Office Range Combo:"+office);
        
        officetype=request.getParameter("officetype");
        System.out.println("Office Type Option:"+officetype);
        
        officeselected=request.getParameter("officeselected");
        System.out.println("Office Selected:"+officeselected);
        
        oflevel=request.getParameter("rad_off");
        System.out.println("office level new..."+oflevel);
        
     
        
        hier=request.getParameter("allhier");
        System.out.println("include off hier:"+hier);
        
        
    }
    catch(Exception e) {
        System.out.println("Assigning Error:"+e);
    }
    
    try {
        System.out.println("calling Employee Detail servlet");
        
        
       /*************************************************************************/ 
        /*  to get the office level  */
                        HttpSession session=request.getSession(false);
                        UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                         
                       System.out.println("user id::"+empProfile.getEmployeeId());
                       int empid=empProfile.getEmployeeId();
                       int oid=0;
                       String deptid="",officelevel="";
                        
                        PreparedStatement ps=null;
                        PreparedStatement ps1=null;
                        
                       
                            try
                           {
                                  
                                   ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                           " inner join com_mst_offices b on b.office_id=a.office_id "+
                                           " where a.employee_id=?" );
                                   ps.setInt(1,empid);
                                   ResultSet results=ps.executeQuery();
                                   System.out.println("Employee id:"+empid);
                        
                                        if(results.next()) 
                                        {
                                           officelevel=results.getString("OFFICE_LEVEL_ID");
                                           oid=results.getInt("office_id");
                                        }
                                   results.close();
                                   ps.close();
                                       /* other office  */ 
                                       String  profile=(String)session.getAttribute("profile");
                                       if(profile.equalsIgnoreCase("other")) {
                                         
                                          ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                          ps.setString(1,officelevel);
                                          results=ps.executeQuery();
                                               if(results.next()) 
                                               {
                                                   oid=results.getInt("office_id");
                                               }
                                       }
                                            /* other office  */ 
                                   System.out.println("office id:"+oid);
                                   System.out.println("office level:"+officelevel);
                                   System.out.println("dept id:"+deptid);
                                   
                                   }
                                    catch(Exception e)
                                   {
                                       System.out.println(e);
                                   }
                           
        /*  to get the office level  */
        
        
         // order by  Office / Designation 
                String offids="";
                
                
                 if(command.equalsIgnoreCase("All"))
                
                 {
                	  if(oid==5000)
                	  {
                              System.out.println("----------------------all OTHERS-------------------------");
                    	  
                    	  try{
                              ps=connection.prepareStatement("select office_id from com_mst_offices where office_status_id not in ('CL','NC','RD') ");
                              ResultSet results=null;
                               results=ps.executeQuery();
                               int i=0;
                               while(results.next()) 
                               {
                                   offids+=results.getInt("office_id")+",";
                                   i++;
                               }
                              // System.out.println(offids);
                               if(i!=0) {
                            	   offids=offids.substring(0,offids.length()-1);    
                                   System.out.println("office id in ho..."+offids);
                               }
                                
                          }
                          catch(Exception e){
                              System.out.println("error in all:"+e);
                          }  
                	  }
                	  else
                	  {
                    	  System.out.println("inside else part-->");
                		  
                    	  System.out.println("-->>>>>>>"+"Select Distinct Office_Id,off_order From Com_Mst_All_Offices_View Where  region_office_id in ("+oid+") order by off_order");
                    	  
                		  try{
                              ps=connection.prepareStatement("Select Distinct Office_Id,off_order From Com_Mst_All_Offices_View Where  region_office_id in ("+oid+") order by off_order ");
                              ResultSet results=null;
                               results=ps.executeQuery();
                               int i=0;
                               while(results.next()) 
                               {
                                   offids+=results.getInt("office_id")+",";
                                   i++;
                               }
                               System.out.println("============"+offids);
                               if(i!=0) {
                            	   offids=offids.substring(0,offids.length()-1);    
                                   System.out.println("office id in ho..."+offids);
                               }
                                
                          }
                          catch(Exception e){
                              System.out.println("error in all:"+e);
                          }
                    	  
                	  }
                 }
               
               
                 else  if(oflevel.equalsIgnoreCase("HO")) 
                    { //Head Office
                    
                           
                         if(hier!=null)
                          {
                              System.out.println("report 2.2");
                              
                              
                              try{
                                  ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW order by off_order");
                                  ResultSet results=null;
                                   results=ps.executeQuery();
                                   int i=0;
                                   while(results.next()) 
                                   {
                                       offids+=results.getInt("office_id")+",";
                                       i++;
                                   }
                                  // System.out.println(offids);
                                   if(i!=0) {
                                	   offids=offids.substring(0,offids.length()-1);    
                                       System.out.println("office id in ho..."+offids);
                                   }
                                    
                              }
                              catch(Exception e){
                                  System.out.println("error in all:"+e);
                              }
                              
                              
                              
                          }
                          
                        else                     //if(hier==null)
                        {
                        System.out.println("report 2.1");
                        offids=String.valueOf(oid);
                        System.out.println("inside ho report 2.1..."+offids);
                        }
                          
                    }
                    
                    //start for region
                     else if(oflevel.equalsIgnoreCase("RG"))               //Regin  Office
                     { 
                          
                          System.out.println("inside region");
                          System.out.println("office level..."+officelevel);
                         hier=request.getParameter("allhier");
                         System.out.println("include off hier-1..."+hier);
                          
                          
                          //if(hier.equalsIgnoreCase("include"))  // Region All
                           if(hier!=null)
                          {
                              System.out.println("report 3.1");
                               if(officelevel.equalsIgnoreCase("HO"))
                               {
                                  try{
                                      ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('RN','CL','DN','SD') and region_office_id in ("+officeselected+") order by off_order");
                                      ResultSet results=null;
                                       results=ps.executeQuery();
                                       int i=0;
                                       oid=0;
                                       System.out.println("office id:" + offids);
                                       while(results.next()) 
                                       {
                                           offids+=results.getInt("office_id")+",";  
                                           //offids=results.getInt("office_id")+",";
                                           i++;
                                       }
                                       System.out.println("outside i"+ offids);
                                      if(i!=0)
                                      {
                                          //offids+=oid;                                         
                                          offids=offids.substring(0,offids.length()-1);
                                          System.out.println("in i..."+ offids);
                                          //offids=oid;
                                      }
                                      else{
                                          offids=String.valueOf(oid);
                                      }
                                      
                                        
                                  }
                                  catch(Exception e){
                                      System.out.println("error in all:"+e);
                                  }
                                  
                              }
                              
                              else if(officelevel.equalsIgnoreCase("RN"))
                              {
                                  //offids=String.valueOf(oid);
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('RN','CL','DN','SD') and region_office_id in ("+officeselected+") order by off_order");
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        System.out.println("office id:" + offids);
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";  
                                            //offids=results.getInt("office_id")+",";
                                            i++;
                                        }
                                        System.out.println("outside i"+ offids);
                                       if(i!=0)
                                       {
                                           //offids+=oid;                                         
                                           offids=offids.substring(0,offids.length()-1);
                                           System.out.println("in i..."+ offids);
                                           //offids=oid;
                                       }
                                       else{
                                           offids=String.valueOf(oid);
                                       }
                                       
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                              }
                                
                          }
                         
                         else if(hier==null)  // Region Specific
                          {
                          
                                    System.out.println("inside specific region");
                                      System.out.println("report 4.1");
                                       if(officelevel.equalsIgnoreCase("HO"))
                                      {
                                           try{
                                            // from this it is real
                                               //offids=officeselected+","+oid;
                                               offids=officeselected;
                                               System.out.println("region selected..."+offids);
                                                 
                                           }
                                           catch(Exception e){
                                               System.out.println("error in all:"+e);
                                           }
                                           
                                       }
                                       
                                       else if(officelevel.equalsIgnoreCase("RN")) {
                                           offids=String.valueOf(oid);
                                       }
                                      
                                 
                          }
                                                  
                     }
                    //end for region
                    
                    //start for circle
                     else   if(oflevel.equalsIgnoreCase("CR") ) { //Circle  Office
                          //if(hier.equalsIgnoreCase("include"))  // Circle All
                           if(hier!=null)
                          {
                              System.out.println("report 5.1");
                              String options=request.getParameter("regions");
                              System.out.println("Region selected:"+options);
                              
                              
                               if(officelevel.equalsIgnoreCase("HO")) {
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('CL','DN','SD') and circle_office_id in ("+officeselected+") order by off_order");
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                        System.out.println("offids..."+offids);
                                       if(i!=0)
                                       {
                                       
                                           offids=offids.substring(0,offids.length()-1);
                                           System.out.println("in i circle..."+offids);
                                       
                                          /*
                                           Statement st=connection.createStatement();
                                           ResultSet rs=null;
                                           String tempoffids=offids.substring(0,offids.length()-1);
                                           rs=st.executeQuery("select distinct REGION_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+tempoffids+")");
                                           int j=0;
                                           while(rs.next()) 
                                           {
                                               offids+=rs.getInt("REGION_OFFICE_ID")+",";
                                               j++;
                                           }
                                           offids+=oid;
                                           
                                           */
                                           
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                       
                                       
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                                   
                               }
                               else if(officelevel.equalsIgnoreCase("RN")) {
                               System.out.println("inside region");
                               officeselected=request.getParameter("officeselected");
                               System.out.println("officeselected..."+officeselected);
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('CL','DN','SD') and circle_office_id in ("+officeselected+") order by off_order");
                                       //ps.setInt(1,oid);
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                       // System.out.println(offids);
                                       if(i!=0)
                                       {
                                          offids+=oid;
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                               }
                              else if(officelevel.equalsIgnoreCase("CL")) 
                              {
                                  //offids=String.valueOf(oid);
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('CL','DN','SD') and circle_office_id in ("+officeselected+") order by off_order");
                                       //ps.setInt(1,oid);
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                       // System.out.println(offids);
                                       if(i!=0)
                                       {
                                          offids+=oid;
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                              }
                                
                          }
                          else if(hier==null) // Circle Specific
                          {
                                        System.out.println("report 6.1");
                                      if(officelevel.equalsIgnoreCase("HO")) {
                                          try{
                                             
                                                Statement st=connection.createStatement();
                                                 ResultSet rs=null;
                                                  rs=st.executeQuery("select distinct CIRCLE_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+officeselected+")");
                                                  int j=0;
                                                  while(rs.next()) 
                                                  {
                                                      offids+=rs.getInt("CIRCLE_OFFICE_ID")+",";
                                                      j++;
                                                  }
                                                  //offids+=officeselected+","+oid;  from this it is real
                                              offids+=officeselected;
                                          }
                                          catch(Exception e){
                                              System.out.println("error in all:"+e);
                                          }
                                          
                                      }
                                      else if(officelevel.equalsIgnoreCase("RN")) {
                                          try{
                                             // offids=officeselected+","+oid; from this it is real
                                              offids=officeselected;
                                          }
                                          catch(Exception e){
                                              System.out.println("error in all:"+e);
                                          }
                                      }
                                      else if(officelevel.equalsIgnoreCase("CL")) {
                                         offids=String.valueOf(oid);
                                      }
                                
                              
                          }
                          
                     }
                     
                    //end for circle
                    
                     //start for Internal audit wing
                     else   if(oflevel.equalsIgnoreCase("AW") ) { //Audit Wing Office
                          //if(hier.equalsIgnoreCase("include"))  // Audit Wing All
                           if(hier!=null)
                          {
                              System.out.println("report 10A.1");
                              String options=request.getParameter("regions");
                              System.out.println("Region selected:"+options);
                              System.out.println("The officelevel is ______________________"+officelevel);
                              
                              System.out.println("The office selected is___________________________"+officeselected);
                              
                               if(officelevel.equalsIgnoreCase("HO")) {
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('AW') and AUDITWING_OFFICE_ID in ("+officeselected+") order by off_order");
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                        System.out.println("offids audit wing.."+offids);
                                       if(i!=0)
                                       {
                                       
                                           offids=offids.substring(0,offids.length()-1);
                                           System.out.println("in i audit..."+offids);
                                       
                                          /*
                                           Statement st=connection.createStatement();
                                           ResultSet rs=null;
                                           String tempoffids=offids.substring(0,offids.length()-1);
                                           rs=st.executeQuery("select distinct REGION_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+tempoffids+")");
                                           int j=0;
                                           while(rs.next()) 
                                           {
                                               offids+=rs.getInt("REGION_OFFICE_ID")+",";
                                               j++;
                                           }
                                           offids+=oid;
                                           
                                           */
                                           
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                       
                                       
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                                   
                               }
                               else if(officelevel.equalsIgnoreCase("RN")) {
                               System.out.println("inside region");
                               officeselected=request.getParameter("officeselected");
                               System.out.println("officeselected..."+officeselected);
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('AW') and AUDITWING_OFFICE_ID in ("+officeselected+") order by off_order");
                                       //ps.setInt(1,oid);
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                       // System.out.println(offids);
                                       if(i!=0)
                                       {
                                          offids+=oid;
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                               }
                              else if(officelevel.equalsIgnoreCase("CL")) 
                              {
                                  //offids=String.valueOf(oid);
                                   try{
                                       ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('AW') and AUDITWING_OFFICE_ID in ("+officeselected+") order by off_order");
                                       //ps.setInt(1,oid);
                                       ResultSet results=null;
                                        results=ps.executeQuery();
                                        int i=0;
                                        oid=0;
                                        while(results.next()) 
                                        {
                                            offids+=results.getInt("office_id")+",";
                                            i++;
                                        }
                                       // System.out.println(offids);
                                       if(i!=0)
                                       {
                                          offids+=oid;
                                       }
                                       else{
                                               offids=String.valueOf(oid);
                                       }
                                         
                                   }
                                   catch(Exception e){
                                       System.out.println("error in all:"+e);
                                   }
                              }
                                
                          }
                          else if(hier==null) // Circle Specific
                          {
                                        System.out.println("report 11A.1");
                                      if(officelevel.equalsIgnoreCase("HO")) {
                                          try{
                                             
                                                Statement st=connection.createStatement();
                                                 ResultSet rs=null;
                                                  rs=st.executeQuery("select distinct AUDITWING_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+officeselected+")");
                                                  int j=0;
                                                  while(rs.next()) 
                                                  {
                                                      offids+=rs.getInt("AUDITWING_OFFICE_ID")+",";
                                                      j++;
                                                  }
                                                  //offids+=officeselected+","+oid;  from this it is real
                                              offids+=officeselected;
                                          }
                                          catch(Exception e){
                                              System.out.println("error in all:"+e);
                                          }
                                          
                                      }
                                      else if(officelevel.equalsIgnoreCase("RN")) {
                                          try{
                                             // offids=officeselected+","+oid; from this it is real
                                              offids=officeselected;
                                          }
                                          catch(Exception e){
                                              System.out.println("error in all:"+e);
                                          }
                                      }
                                      else if(officelevel.equalsIgnoreCase("CL")) {
                                         offids=String.valueOf(oid);
                                      }
                                
                              
                          }
                          System.out.println("----------------End Of Audit Wing--------------------");
                     }
                     
                     //end of internal audit wing
                    
                    //start for division
                     else   if(oflevel.equalsIgnoreCase("DV") ) { //Division  Office
                          //if(hier.equalsIgnoreCase("include"))  // Division All
                           if(hier!=null)
                          {
                                  System.out.println("report 7.1");
                                  
                                  //String agg=request.getParameter("aggid");
                                  //System.out.println(agg);
                                  //if(agg!=null){
                                  System.out.println("aggre  yes All");
                                  
                                      if(officelevel.equalsIgnoreCase("HO")) {
                                      System.out.println("ho");
                                            try{
                                                ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='DN' and OFFICE_ID in ("+officeselected+")");
                                                ResultSet results=null;
                                                 results=ps.executeQuery();
                                                 int i=0;
                                                 while(results.next()) 
                                                 {
                                                     offids+=results.getInt("office_id")+",";
                                                     i++;
                                                 }
                                                // System.out.println(offids);
                                                if(i!=0)
                                                {
                                                
                                                   // offids=offids.substring(0,offids.length()-1);
                                                   // System.out.println("in i division..."+offids);
                                                   
                                                    Statement st=connection.createStatement();
                                                    ResultSet rs=null;
                                                    String tempoffids=offids.substring(0,offids.length()-1);
                                                    
                                                    rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+tempoffids+") and OFFICE_LEVEL_ID='SD' order by off_order");
                                                    while(rs.next()) 
                                                    {
                                                        offids+=rs.getInt("OFFICE_ID")+",";
                                                       
                                                    }
                                                    
                                                    
                                                    offids=offids.substring(0,offids.length()-1);
                                                    System.out.println("in subdivision..."+offids);
                                                    /*
                                                    st=connection.createStatement();
                                                    rs=null;
                                                    rs=st.executeQuery("select distinct CIRCLE_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+tempoffids+")");
                                                    int j=0;
                                                    oid=0;
                                                    String circleoffids="";
                                                    while(rs.next()) 
                                                    {
                                                        offids+=rs.getInt("CIRCLE_OFFICE_ID")+",";
                                                        circleoffids+=rs.getInt("CIRCLE_OFFICE_ID")+",";
                                                        j++;
                                                    }
                                                    if(j!=0){
                                                        st=connection.createStatement();
                                                        rs=null;
                                                        tempoffids=circleoffids.substring(0,circleoffids.length()-1);
                                                        rs=st.executeQuery("select distinct REGION_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+tempoffids+")");
                                                        int k=0;
                                                        while(rs.next()) 
                                                        {
                                                            offids+=rs.getInt("REGION_OFFICE_ID")+",";
                                                            k++;
                                                        }
                                                        
                                                    }
                                                   
                                                    offids+=oid;
                                                    */
                                                }
                                                else{
                                                        offids=String.valueOf(oid);
                                                }
                                                
                                                
                                                  
                                            }
                                            catch(Exception e){
                                                System.out.println("error in all:"+e);
                                            }
                                            
                                        }
                                        else if(officelevel.equalsIgnoreCase("RN")) {
                                        System.out.println("rn");
                                            try{
                                                //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='DN' and REGION_OFFICE_ID=?");
                                                //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('DN','SD') and OFFICE_ID in ("+officeselected+")");
                                                ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('DN','SD') and  DIVISION_OFFICE_ID in ("+officeselected+") order by off_order");
                                               // ps.setInt(1,oid);
                                                ResultSet results=null;
                                                 results=ps.executeQuery();
                                                 int i=0;
                                                 while(results.next()) 
                                                 {
                                                     offids+=results.getInt("office_id")+",";
                                                     i++;
                                                 }
                                                // System.out.println(offids);
                                                if(i!=0)
                                                {
                                                    offids=offids.substring(0,offids.length()-1);
                                                    System.out.println("in i division1...."+offids);
                                              
                                                }
                                                else{
                                                        offids=String.valueOf(oid);
                                                }
                                                  
                                            }
                                            catch(Exception e){
                                                System.out.println("error in all:"+e);
                                            }
                                        }
                                        else if(officelevel.equalsIgnoreCase("CL")) {
                                        System.out.println("cl");
                                          try{
                                                   //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='DN' and CIRCLE_OFFICE_ID=?");
                                                   ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('DN','SD') and  DIVISION_OFFICE_ID in ("+officeselected+") order by off_order");
                                                   //ps.setInt(1,oid);
                                                   ResultSet results=null;
                                                    results=ps.executeQuery();
                                                    int i=0;
                                                    while(results.next()) 
                                                    {
                                                        offids+=results.getInt("office_id")+",";
                                                        i++;
                                                    }
                                                    if(i!=0){
                                                    
                                                        offids=offids.substring(0,offids.length()-1);
                                                        System.out.println("in circle division...."+offids);
                                                      /*
                                                        Statement st=connection.createStatement();
                                                        String tempoffids=offids.substring(0,offids.length()-1);
                                                        
                                                        ResultSet rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+tempoffids+") and OFFICE_LEVEL_ID='SD'");
                                                        while(rs.next()) 
                                                        {
                                                            offids+=rs.getInt("OFFICE_ID")+",";
                                                           
                                                        }
                                                       
                                                        offids+=oid;*/
                                                    }
                                                    else{
                                                        offids=String.valueOf(oid);
                                                    }
                                              }
                                              catch(Exception e){
                                                  System.out.println(e);
                                              }
                                        }
                                      else if(officelevel.equalsIgnoreCase("DN")) {
                                      System.out.println("dn");
                                       
                                          ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID =? and OFFICE_LEVEL_ID='SD'");
                                          ps.setInt(1,oid);
                                          ResultSet rs=ps.executeQuery();
                                          int i=0;
                                          while(rs.next()) 
                                          {
                                              offids+=rs.getInt("OFFICE_ID")+",";
                                              i++;
                                             
                                          }
                                          if(i!=0){
                                              offids+=oid;
                                          }
                                          else{
                                               offids=String.valueOf(oid);
                                          }
                                      }
                                      
                              
                                
                          }
                          else if(hier==null) // Division Specific
                          {
                                       System.out.println("report is 8.1");
                                        
                                      // String agg=request.getParameter("aggid");
                                       
                                      // if(agg!=null){
                                       
                                           if(officelevel.equalsIgnoreCase("HO")) {
                                               try{
                                                  
                                                     Statement st=connection.createStatement();
                                                      ResultSet rs=null;
                                                       //rs=st.executeQuery("select distinct CIRCLE_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+officeselected+")");
                                                        rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                                        " where" + 
                                                        " division_OFFICE_ID in ("+officeselected+")" + 
                                                        " and OFFICE_LEVEL_ID in ('DN') order by off_order");
                                                       int i=0;
                                                       while(rs.next()) 
                                                       {
                                                           offids+=rs.getInt("OFFICE_ID")+",";
                                                           i++;
                                                       }
                                                   if(i!=0)
                                                   {
                                                   
                                                       offids=offids.substring(0,offids.length()-1);
                                                       System.out.println("offids in divi..."+offids);
                                                                                          
                                                   
                                                   }
                                                   else{
                                                       
                                                       st=connection.createStatement();
                                                       rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='SD'");
                                                       while(rs.next()) 
                                                       {
                                                           offids+=rs.getInt("OFFICE_ID")+",";
                                                          
                                                       }
                                                      // offids+=officeselected+","+oid;  from this it is real
                                                       offids+=officeselected;
                                                   }
                                               }
                                               catch(Exception e){
                                                   System.out.println("error in all:"+e);
                                               }
                                               
                                           }
                                           else if(officelevel.equalsIgnoreCase("RN")) {
                                               try{
                                               
                                               
                                                   Statement st=connection.createStatement();
                                                   ResultSet rs=null;
                                                   
                                                   rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                                   " where" + 
                                                   " division_OFFICE_ID in ("+officeselected+")" + 
                                                   " and OFFICE_LEVEL_ID in ('DN') order by off_order");
                                                   int i=0;
                                                   
                                                   while(rs.next()) 
                                                   {
                                                       offids+=rs.getInt("OFFICE_ID")+",";
                                                       i++;
                                                   }
                                                   
                                                   if(i!=0)
                                                   {
                                                   
                                                       offids=offids.substring(0,offids.length()-1);
                                                       System.out.println("offids in divi..."+offids);
                                                   }
                                                   
                                                   else{
                                                       
                                                       st=connection.createStatement();
                                                       rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='SD'");
                                                       while(rs.next()) 
                                                       {
                                                           offids+=rs.getInt("OFFICE_ID")+",";
                                                          
                                                       }
                                                      // offids+=officeselected+","+oid;  from this it is real
                                                       offids+=officeselected;
                                                   }
                                                   
                                                   
                                               }
                                               catch(Exception e){
                                                   System.out.println("error in all:"+e);
                                               }
                                           }
                                           else if(officelevel.equalsIgnoreCase("CL")) {
                                           
                                           
                                               Statement st=connection.createStatement();
                                               ResultSet rs=null;
                                               
                                               rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                               " where" + 
                                               " division_OFFICE_ID in ("+officeselected+")" + 
                                               " and OFFICE_LEVEL_ID in ('DN') order by off_order");
                                               int i=0;
                                               
                                               while(rs.next()) 
                                               {
                                                   offids+=rs.getInt("OFFICE_ID")+",";
                                                   i++;
                                               }
                                               
                                               if(i!=0)
                                               {
                                               
                                                   offids=offids.substring(0,offids.length()-1);
                                                   System.out.println("offids in divi..."+offids);
                                               }
                                               
                                               else{
                                                   
                                                   st=connection.createStatement();
                                                   rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='SD'");
                                                   while(rs.next()) 
                                                   {
                                                       offids+=rs.getInt("OFFICE_ID")+",";
                                                      
                                                   }
                                                  // offids+=officeselected+","+oid;  from this it is real
                                                   offids+=officeselected;
                                               }
                                               
                                              
                                           
                                           }
                                           else if(officelevel.equalsIgnoreCase("DN")) {
                                                   
                                                      ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID =? and OFFICE_LEVEL_ID='SD'");
                                                      ps.setInt(1,oid);
                                                      ResultSet rs=ps.executeQuery();
                                                      int i=0;
                                                      while(rs.next()) 
                                                      {
                                                          offids+=rs.getInt("OFFICE_ID")+",";
                                                          i++;
                                                         
                                                      }
                                                      if(i!=0){
                                                          offids+=oid;
                                                      }
                                                      else{
                                                           offids=String.valueOf(oid);
                                                      }
                                               }
                                       
                                       
                                      // }
                               
                             
                                       
                             }
                                  
                              
                          }
                          
                    //end for division
                         
                     
                      else   if(oflevel.equalsIgnoreCase("LB") ) { //Lab  Office
                           //if(hier.equalsIgnoreCase("include"))  // Lab All
                            if(hier!=null)
                           {
                                   System.out.println("report 12.1");
                                   
                                   //String agg=request.getParameter("aggid");
                                   //System.out.println(agg);
                                   //if(agg!=null){
                                   System.out.println("aggre  yes All");
                                   
                                       if(officelevel.equalsIgnoreCase("HO")) {
                                       System.out.println("ho");
                                             try{
                                                 ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='LB' and OFFICE_ID in ("+officeselected+")");
                                                 ResultSet results=null;
                                                  results=ps.executeQuery();
                                                  int i=0;
                                                  while(results.next()) 
                                                  {
                                                      offids+=results.getInt("office_id")+",";
                                                      i++;
                                                  }
                                                 // System.out.println(offids);
                                                 if(i!=0)
                                                 {
                                                 
                                                    // offids=offids.substring(0,offids.length()-1);
                                                    // System.out.println("in i division..."+offids);
                                                    
                                                     Statement st=connection.createStatement();
                                                     ResultSet rs=null;
                                                     String tempoffids=offids.substring(0,offids.length()-1);
                                                     
                                                     rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+tempoffids+") and OFFICE_LEVEL_ID='LB' order by off_order");
                                                     while(rs.next()) 
                                                     {
                                                         offids+=rs.getInt("OFFICE_ID")+",";
                                                        
                                                     }
                                                     
                                                     
                                                     offids=offids.substring(0,offids.length()-1);
                                                     System.out.println("in subdivision..."+offids);
                                                  
                                                 }
                                                 else{
                                                         offids=String.valueOf(oid);
                                                 }
                                                 
                                                 
                                                   
                                             }
                                             catch(Exception e){
                                                 System.out.println("error in all:"+e);
                                             }
                                             
                                         }
                                         else if(officelevel.equalsIgnoreCase("RN")) {
                                         System.out.println("rn");
                                             try{
                                                 //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='DN' and REGION_OFFICE_ID=?");
                                                 //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('DN','SD') and OFFICE_ID in ("+officeselected+")");
                                                 ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('LB') and  DIVISION_OFFICE_ID in ("+officeselected+") order by off_order");
                                                // ps.setInt(1,oid);
                                                 ResultSet results=null;
                                                  results=ps.executeQuery();
                                                  int i=0;
                                                  while(results.next()) 
                                                  {
                                                      offids+=results.getInt("office_id")+",";
                                                      i++;
                                                  }
                                                 // System.out.println(offids);
                                                 if(i!=0)
                                                 {
                                                     offids=offids.substring(0,offids.length()-1);
                                                     System.out.println("in i division1...."+offids);
                                                
                                                 }
                                                 else{
                                                         offids=String.valueOf(oid);
                                                 }
                                                   
                                             }
                                             catch(Exception e){
                                                 System.out.println("error in all:"+e);
                                             }
                                         }
                                         else if(officelevel.equalsIgnoreCase("CL")) {
                                         System.out.println("cl");
                                           try{
                                                    //ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID='DN' and CIRCLE_OFFICE_ID=?");
                                                    ps=connection.prepareStatement("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW where OFFICE_LEVEL_ID in ('LB') and  DIVISION_OFFICE_ID in ("+officeselected+") order by off_order");
                                                    //ps.setInt(1,oid);
                                                    ResultSet results=null;
                                                     results=ps.executeQuery();
                                                     int i=0;
                                                     while(results.next()) 
                                                     {
                                                         offids+=results.getInt("office_id")+",";
                                                         i++;
                                                     }
                                                     if(i!=0){
                                                     
                                                         offids=offids.substring(0,offids.length()-1);
                                                         System.out.println("in circle division...."+offids);
                                                       /*
                                                         Statement st=connection.createStatement();
                                                         String tempoffids=offids.substring(0,offids.length()-1);
                                                         
                                                         ResultSet rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+tempoffids+") and OFFICE_LEVEL_ID='SD'");
                                                         while(rs.next()) 
                                                         {
                                                             offids+=rs.getInt("OFFICE_ID")+",";
                                                            
                                                         }
                                                        
                                                         offids+=oid;*/
                                                     }
                                                     else{
                                                         offids=String.valueOf(oid);
                                                     }
                                               }
                                               catch(Exception e){
                                                   System.out.println(e);
                                               }
                                         }
                                       else if(officelevel.equalsIgnoreCase("DN")) {
                                       System.out.println("dn");
                                        
                                           ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID =? and OFFICE_LEVEL_ID='LB'");
                                           ps.setInt(1,oid);
                                           ResultSet rs=ps.executeQuery();
                                           int i=0;
                                           while(rs.next()) 
                                           {
                                               offids+=rs.getInt("OFFICE_ID")+",";
                                               i++;
                                              
                                           }
                                           if(i!=0){
                                               offids+=oid;
                                           }
                                           else{
                                                offids=String.valueOf(oid);
                                           }
                                       }
                                       
                             
                                 
                           }
                           else if(hier==null) // Division Specific
                           {
                                        System.out.println("report is 8.1");
                                         
                                       // String agg=request.getParameter("aggid");
                                        
                                       // if(agg!=null){
                                        
                                            if(officelevel.equalsIgnoreCase("HO")) {
                                                try{
                                                   
                                                      Statement st=connection.createStatement();
                                                       ResultSet rs=null;
                                                        //rs=st.executeQuery("select distinct CIRCLE_OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where OFFICE_ID in ("+officeselected+")");
                                                         rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                                         " where" + 
                                                         " division_OFFICE_ID in ("+officeselected+")" + 
                                                         " and OFFICE_LEVEL_ID in ('LB') order by off_order");
                                                        int i=0;
                                                        while(rs.next()) 
                                                        {
                                                            offids+=rs.getInt("OFFICE_ID")+",";
                                                            i++;
                                                        }
                                                    if(i!=0)
                                                    {
                                                    
                                                        offids=offids.substring(0,offids.length()-1);
                                                        System.out.println("offids in divi..."+offids);
                                                                                           
                                                    
                                                    }
                                                    else{
                                                        
                                                        st=connection.createStatement();
                                                        rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='LB'");
                                                        while(rs.next()) 
                                                        {
                                                            offids+=rs.getInt("OFFICE_ID")+",";
                                                           
                                                        }
                                                       // offids+=officeselected+","+oid;  from this it is real
                                                        offids+=officeselected;
                                                    }
                                                }
                                                catch(Exception e){
                                                    System.out.println("error in all:"+e);
                                                }
                                                
                                            }
                                            else if(officelevel.equalsIgnoreCase("RN")) {
                                                try{
                                                
                                                
                                                    Statement st=connection.createStatement();
                                                    ResultSet rs=null;
                                                    
                                                    rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                                    " where" + 
                                                    " division_OFFICE_ID in ("+officeselected+")" + 
                                                    " and OFFICE_LEVEL_ID in ('LB') order by off_order");
                                                    int i=0;
                                                    
                                                    while(rs.next()) 
                                                    {
                                                        offids+=rs.getInt("OFFICE_ID")+",";
                                                        i++;
                                                    }
                                                    
                                                    if(i!=0)
                                                    {
                                                    
                                                        offids=offids.substring(0,offids.length()-1);
                                                        System.out.println("offids in divi..."+offids);
                                                    }
                                                    
                                                    else{
                                                        
                                                        st=connection.createStatement();
                                                        rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='LB'");
                                                        while(rs.next()) 
                                                        {
                                                            offids+=rs.getInt("OFFICE_ID")+",";
                                                           
                                                        }
                                                       // offids+=officeselected+","+oid;  from this it is real
                                                        offids+=officeselected;
                                                    }
                                                    
                                                    
                                                }
                                                catch(Exception e){
                                                    System.out.println("error in all:"+e);
                                                }
                                            }
                                            else if(officelevel.equalsIgnoreCase("CL")) {
                                            
                                            
                                                Statement st=connection.createStatement();
                                                ResultSet rs=null;
                                                
                                                rs=st.executeQuery("select distinct OFFICE_ID,off_order from COM_MST_ALL_OFFICES_VIEW " + 
                                                " where" + 
                                                " division_OFFICE_ID in ("+officeselected+")" + 
                                                " and OFFICE_LEVEL_ID in ('LB') order by off_order");
                                                int i=0;
                                                
                                                while(rs.next()) 
                                                {
                                                    offids+=rs.getInt("OFFICE_ID")+",";
                                                    i++;
                                                }
                                                
                                                if(i!=0)
                                                {
                                                
                                                    offids=offids.substring(0,offids.length()-1);
                                                    System.out.println("offids in divi..."+offids);
                                                }
                                                
                                                else{
                                                    
                                                    st=connection.createStatement();
                                                    rs=st.executeQuery("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID in ("+officeselected+") and OFFICE_LEVEL_ID='LB'");
                                                    while(rs.next()) 
                                                    {
                                                        offids+=rs.getInt("OFFICE_ID")+",";
                                                       
                                                    }
                                                   // offids+=officeselected+","+oid;  from this it is real
                                                    offids+=officeselected;
                                                }
                                                
                                               
                                            
                                            }
                                            else if(officelevel.equalsIgnoreCase("DN")) {
                                                    
                                                       ps=connection.prepareStatement("select distinct OFFICE_ID from COM_MST_ALL_OFFICES_VIEW where DIVISION_OFFICE_ID =? and OFFICE_LEVEL_ID='LB'");
                                                       ps.setInt(1,oid);
                                                       ResultSet rs=ps.executeQuery();
                                                       int i=0;
                                                       while(rs.next()) 
                                                       {
                                                           offids+=rs.getInt("OFFICE_ID")+",";
                                                           i++;
                                                          
                                                       }
                                                       if(i!=0){
                                                           offids+=oid;
                                                       }
                                                       else{
                                                            offids=String.valueOf(oid);
                                                       }
                                                }
                                        
                                        
                                
                              
                                        
                              }
                                   
                               System.out.println("----------------------End Of Lab-------------------------");
                           }
                    
                    
                    
                           
                           //end for Lab
                         
                         
         
              try
              {
            	
              String optbase=request.getParameter("optselect");
              System.out.println("Option Selected:"+optbase);
             String optbase1=request.getParameter("optselectgrp");
             System.out.println("Option Selected:"+optbase1);
             System.out.println("office idSSS "+offids);
             // String checksel=request.getParameter("allhier");
              
           
            map = new HashMap();
        //System.out.println("Designation / Rank :"+destRank);
        System.out.println("Office Selected:"+officeselected);
        
        String offselqry="";
            
           reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_Pay_Fixation_Emp_Status_Report.jasper"));
           String reportsDirPath = request.getRealPath("/WEB-INF/ReportSrc/");
           String s1=reportsDirPath+"/";
            JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
            
            String rtype= request.getParameter("outputtype");     
            System.out.println("Command value"+command);
            
           if(command.equalsIgnoreCase("All"))
            {
                
             	     System.out.println("command all");
                    
                    System.out.println("map  "+ offids);
                    
                    
                    rtype="PDF";
                  
                    map.put("office_id",offids);  
                    map.put("SUBREPORT_DIR",s1);
                    offselqry=offids;
                    System.out.println("pdf generated" );
            }
           
           else
           {
      
         
            if(hier!=null)
            {
               System.out.println("check");
                 
                 System.out.println("office_id"+ offids);
               
                 map.put("office_id",offids); 
                 map.put("SUBREPORT_DIR",s1);
                 offselqry=offids;
                
            }
               //map = new HashMap();
                
          
             else if(hier==null)
             {
            	 
            	 
            	 System.out.println("uncheck hier null");
                   //reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Emp_ValidationSummary_New.jasper"));
                   if(oflevel.equalsIgnoreCase("ho"))
                   {
                	   
                	   System.out.println("uncheck head");
                       map.put("office_id",offids); 
                       map.put("SUBREPORT_DIR",s1);
                       offselqry=offids;
                       //map.put("des_id",newdesigval);
                   }
                   
                   else
                   {
                      System.out.println("uncheck");
                   
                     map.put("office_id",officeselected); 
                     map.put("SUBREPORT_DIR",s1);
                     offselqry=officeselected;
                     //map.put("des_id",newdesigval);
                   }
              }
           
               else 
               {
                  System.out.println("othter");
                  System.out.println("office ids:"+offids);
                  System.out.println("desig ids:"+newdesigval);
                   //reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Emp_ValidationSummary_New.jasper"));
                   map.put("office_id",offids);
                   map.put("SUBREPORT_DIR",s1);
                   offselqry=offids;
                   //map.put("des_id",newdesigval);
               }    
            
           }
           
         
          /* if(command.equalsIgnoreCase("All")){
        	 
           }
           else{
        	   offselqry=officeselected;
           }*/
           
        
           String repqry="";
           
           
           if(selectStatus.equalsIgnoreCase("All")){
        	   
        	   String title="Check List of Employees for Pay Fixation as on 01-10-2017";
        	   
        	   repqry="SELECT A.employee_id, " +
        			   "  PAY_BAND_ID, " +
        			   "  PAYBAND, " +
        			   "  GRADEPAY_CODE, " +
        			   "  TO_CHAR(GRADEPAY,'9,99,999') as GRADEPAY, " +
        			   "  EmpName, " +
        			   "  DESIGNATION, " +
        			   "  OFFICE_NAME, " +
        			   "  EMPLOYEE_GRADE,DECODE(eff_from,null,' ' ,eff_from) as eff_from, " +
        			   "  DECODE(EMPLOYEE_GRADE, 'Normal', ' ', DECODE(EMPLOYEE_GRADE, 'Super Grade', ' ( Super Grade )', '( ' " +
        			   "  || EMPLOYEE_GRADE " +
        			   "  || ' Grade )'))                                          AS EMP_GRADE, " +
        			   "  DECODE(STATUS,NULL,'6TH PAY',STATUS)                     AS PAY_STATUS, " +
        			   "   DECODE(PayLevel,NULL,' ',PayLevel) AS PayLevel,DECODE(LEVEL_IN_PAY_MATRIX,NULL,' ',LEVEL_IN_PAY_MATRIX) AS LEVEL_IN_PAY_MATRIX, " +
        			   "  DECODE(REVISED_BASIC_PAY,NULL,' -',REVISED_BASIC_PAY)    AS REVISED_BASIC_PAY, " +
        			   "  DECODE(TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999'),NULL,'',TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999')) AS PAY_ELEMENT_VALUE, " +
        			   "  DECODE(SplPay,NULL,' ',SplPay)                           AS SplPay " +
        			   "FROM " +
        			   "  (SELECT employee_id, " +
        			   "    OFFICE_ID, " +
        			   "    DESIGNATION_ID " +
        			   "  FROM hrm_emp_current_posting " +
        			   "  WHERE office_id            IN("+offselqry+") " +
        			   "  AND DEPARTMENT_ID           ='TWAD' " +
        			   "  AND EMPLOYEE_STATUS_ID NOT IN('SAN','DIS','RES','MEV','VRS','DTH','CMR','DPN') " +
        			   "  )A " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    EMPLOYEE_NAME " +
        			   "    || '.' " +
        			   "    || EMPLOYEE_INITIAL AS EmpName " +
        			   "  FROM hrm_mst_employees " +
        			   "  )B " +
        			   "ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
        			   "  )c " +
        			   "ON A.DESIGNATION_ID=C.DESIGNATION_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT OFFICE_ID,OFFICE_NAME,OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
        			   "  )D " +
        			   "ON A.OFFICE_ID=D.OFFICE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, to_char(PAY_FIXATION_AS_ON,'dd/mm/yyyy') as eff_from," +
        			   "    '7TH PAY' AS STATUS, " +
        			   "    TO_CHAR(REVISED_BASIC_PAY,'9,99,999') as REVISED_BASIC_PAY, " +
        			   "    LEVEL_IN_PAY_MATRIX " +
        			   "  FROM HRM_PAY_FIXATION_7TH where RECORD_STATUS_ID='FR' " +
        			   "  )E " +
        			   "ON A.EMPLOYEE_ID=E.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "(SELECT PAY_LEVEL_ID, " +
        			   "  TO_CHAR(PAY_LEVEL_MINIMUM,'9,99,999') " +
        			   "  || ' - ' " +
        			   "  || ltrim(TO_CHAR(PAY_LEVEL_MAXIMUM,'9,99,999')) AS PayLevel " +
        			   " FROM HRM_PAY_LEVELS_7TH " +
        			   ")lev ON lev.PAY_LEVEL_ID=E.LEVEL_IN_PAY_MATRIX " +
        			   " LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR    <=2017 " +
        			   "    AND salary_month     <=10 " +
        			   "    AND pay_element_id   IN('E01') " +
        			   "    AND PAY_ELEMENT_VALUE<>0 " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )F " +
        			   "ON A.EMPLOYEE_ID=F.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE AS SplPay " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR    <=2017 " +
        			   "    AND salary_month     <=10 " +
        			   "    AND pay_element_id   IN('E02') " +
        			   "    AND PAY_ELEMENT_VALUE<>0 " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )J " +
        			   "ON A.EMPLOYEE_ID=J.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_PROCESS_YEAR, " +
        			   "    PAY_PROCESS_MONTH, " +
        			   "    PAY_BAND_ID, " +
        			   "    GRADE_PAY_CODE, " +
        			   "    EMPLOYEE_GRADE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_PROCESS_ID, " +
        			   "      PAY_PROCESS_YEAR, " +
        			   "      PAY_PROCESS_MONTH, " +
        			   "      PAY_BAND_ID, " +
        			   "      GRADE_PAY_CODE, " +
        			   "      EMPLOYEE_GRADE, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY PAY_PROCESS_YEAR DESC,PAY_PROCESS_MONTH DESC ) AS rowid_process " +
        			   "    FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
        			   "    WHERE PAY_PROCESS_YEAR<=2017 " +
        			   "    AND PAY_PROCESS_MONTH <=10 " +
        			   "    ) " +
        			   "  WHERE rowid_process=1 " +
        			   "  )G " +
        			   "ON A.EMPLOYEE_ID=G.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   " (SELECT PAY_BAND_CODE, " +
        			   "  TO_CHAR(start_basic,'9,99,999') " +
        			   "  || ' - ' " +
        			   "  || ltrim(TO_CHAR(end_basic,'9,99,999') )AS PAYBAND " +
        			   "FROM HRM_PAY_BAND_MST" +
        			   "  )H " +
        			   "ON G.PAY_BAND_ID=H.PAY_BAND_CODE " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT GRADEPAY_CODE,GRADEPAY FROM HRM_PAY_GRADEPAY_MST " +
        			   "  )I " +
        			   "ON G.GRADE_PAY_CODE=I.GRADEPAY_CODE " +
        			   "ORDER BY OFF_ORDER, " +
        			   "  DESIGNATION_ID";

        	     map.put("qry", repqry);
        	     map.put("title", title);
        	     System.out.println("------->"+repqry);
           } 
           else if(selectStatus.equalsIgnoreCase("7th")){
        	   
        	   String eid="";
        	   
        	   String title="Check List of Employees Covered Under 7th Pay Commission as on 01-10-2017";
        	   repqry="SELECT A.employee_id, " +
        			   "  PAY_BAND_ID, " +
        			   "  PAYBAND, " +
        			   "  GRADEPAY_CODE, " +
        			   "    TO_CHAR(GRADEPAY,'9,99,999') as GRADEPAY, " +
        			   "  EmpName, " +
        			   "  DESIGNATION, " +
        			   "  OFFICE_NAME, " +
        			   "  EMPLOYEE_GRADE,DECODE(eff_from,null,' ' ,eff_from) as eff_from, " +
        			   "  DECODE(EMPLOYEE_GRADE, 'Normal', ' ', DECODE(EMPLOYEE_GRADE, 'Super Grade', ' ( Super Grade )', '( ' " +
        			   "  || EMPLOYEE_GRADE " +
        			   "  || ' Grade )'))                                          AS EMP_GRADE, " +
        			   "  STATUS                                                   AS PAY_STATUS, " +
        			   "  DECODE(REVISED_BASIC_PAY,NULL,' -',REVISED_BASIC_PAY)    AS REVISED_BASIC_PAY, " +
        			   "  DECODE(LEVEL_IN_PAY_MATRIX,NULL,' ',LEVEL_IN_PAY_MATRIX) AS LEVEL_IN_PAY_MATRIX,PayLevel, " +
        			  " DECODE(TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999'),NULL,'',TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999')) AS PAY_ELEMENT_VALUE, " +
        			   "  DECODE(SplPay,NULL,' ',SplPay)                           AS SplPay " +
        			   "FROM " +
        			   "  (SELECT employee_id, " +
        			   "    OFFICE_ID, " +
        			   "    DESIGNATION_ID " +
        			   "  FROM hrm_emp_current_posting " +
        			   "  WHERE office_id            IN("+offselqry+") " +
        			   "  AND DEPARTMENT_ID           ='TWAD' " +
        			   "  AND EMPLOYEE_STATUS_ID NOT IN('SAN','DIS','RES','MEV','VRS','DTH','CMR','DPN') " +
        			   "  AND employee_id            IN " +
        			   "    ( SELECT EMPLOYEE_ID FROM HRM_PAY_FIXATION_7TH where RECORD_STATUS_ID='FR' " +
        			   "    ) " +
        			   "  )A " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    EMPLOYEE_NAME " +
        			   "    || '.' " +
        			   "    || EMPLOYEE_INITIAL AS EmpName " +
        			   "  FROM hrm_mst_employees " +
        			   "  )B " +
        			   "ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
        			   "  )c " +
        			   "ON A.DESIGNATION_ID=C.DESIGNATION_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT OFFICE_ID,OFFICE_NAME,OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
        			   "  )D " +
        			   "ON A.OFFICE_ID=D.OFFICE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID,to_char(PAY_FIXATION_AS_ON,'dd/mm/yyyy') as eff_from, " +
        			   "    '7TH PAY' AS STATUS, " +
        			   "    TO_CHAR(REVISED_BASIC_PAY,'9,99,999') as REVISED_BASIC_PAY, " +
        			   "    LEVEL_IN_PAY_MATRIX " +
        			   "  FROM HRM_PAY_FIXATION_7TH where RECORD_STATUS_ID='FR' " +
        			   "  )E " +
        			   "ON A.EMPLOYEE_ID=E.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "(SELECT PAY_LEVEL_ID, " +
        			   "  TO_CHAR(PAY_LEVEL_MINIMUM,'9,99,999') " +
        			   "  || ' - ' " +
        			   "  || ltrim(TO_CHAR(PAY_LEVEL_MAXIMUM,'9,99,999')) AS PayLevel " +
        			   " FROM HRM_PAY_LEVELS_7TH " +
        			   ")lev ON lev.PAY_LEVEL_ID=E.LEVEL_IN_PAY_MATRIX" +
        			   " LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR     <=2017 " +
        			   "    AND salary_month      <=10 " +
        			   "    AND pay_element_id    IN('E01') " +
        			   "    AND PAY_ELEMENT_VALUE <>0 " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )F " +
        			   "ON A.EMPLOYEE_ID=F.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE AS SplPay " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR     <=2017 " +
        			   "    AND salary_month      <=10 " +
        			   "    AND pay_element_id    IN('E02') " +
        			   "    AND PAY_ELEMENT_VALUE <>0 " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )J " +
        			   "ON A.EMPLOYEE_ID=J.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_PROCESS_YEAR, " +
        			   "    PAY_PROCESS_MONTH, " +
        			   "    PAY_BAND_ID, " +
        			   "    GRADE_PAY_CODE, " +
        			   "    EMPLOYEE_GRADE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_PROCESS_ID, " +
        			   "      PAY_PROCESS_YEAR, " +
        			   "      PAY_PROCESS_MONTH, " +
        			   "      PAY_BAND_ID, " +
        			   "      GRADE_PAY_CODE, " +
        			   "      EMPLOYEE_GRADE, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY PAY_PROCESS_YEAR DESC,PAY_PROCESS_MONTH DESC ) AS rowid_process " +
        			   "    FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
        			   "    WHERE PAY_PROCESS_YEAR<=2017 " +
        			   "    AND PAY_PROCESS_MONTH <=10 " +
        			   "    ) " +
        			   "  WHERE rowid_process=1 " +
        			   "  )G " +
        			   "ON A.EMPLOYEE_ID=G.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   " (SELECT PAY_BAND_CODE, " +
        			   "  TO_CHAR(start_basic,'9,99,999') " +
        			   "  || ' - ' " +
        			   "  || ltrim(TO_CHAR(end_basic,'9,99,999') )AS PAYBAND " +
        			   "FROM HRM_PAY_BAND_MST" +
        			   "  )H " +
        			   "ON G.PAY_BAND_ID=H.PAY_BAND_CODE " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT GRADEPAY_CODE,GRADEPAY FROM HRM_PAY_GRADEPAY_MST " +
        			   "  )I " +
        			   "ON G.GRADE_PAY_CODE=I.GRADEPAY_CODE " +
        			   "ORDER BY OFF_ORDER, " +
        			   "  DESIGNATION_ID";
        	     /*ps=connection.prepareStatement(repqry);
        	     ResultSet rs=ps.executeQuery();
        	     while(rs.next()){
        	    	 eid=eid+rs.getString("employee_id")+",";
        	     }
        	     System.out.println("before eid---->"+eid);
        	     eid=eid.substring(0, eid.length()-1);*/
        	   System.out.println("after eid---->"+eid);
        	      map.put("qry", repqry);
        	      map.put("title", title);
        	      System.out.println("------->"+repqry);
           }
           else if(selectStatus.equalsIgnoreCase("6th")){
        	   String title="Check List of Employees Covered Under 6th Pay Commission as on 01-10-2017 ";
        	   repqry="SELECT A.employee_id, " +
        			   "  PAY_BAND_ID, " +
        			   "  PAYBAND, " +
        			   "  GRADEPAY_CODE, " +
        			   "  TO_CHAR(GRADEPAY,'9,99,999') as GRADEPAY, " +
        			   "  EmpName, " +
        			   "  DESIGNATION, " +
        			   "  OFFICE_NAME,EMPLOYEE_GRADE, ' ' as eff_from, " +
        			   "  DECODE(EMPLOYEE_GRADE, 'Normal', ' ', DECODE(EMPLOYEE_GRADE, 'Super Grade', ' ( Super Grade )', '( ' " +
        			   "  || EMPLOYEE_GRADE " +
        			   "  || ' Grade )'))                                          AS EMP_GRADE, " +
        			   "  '6TH PAY'                                                AS PAY_STATUS, " +
        			   "  DECODE(REVISED_BASIC_PAY,NULL,' -',REVISED_BASIC_PAY)    AS REVISED_BASIC_PAY, " +
        			   "    ' ' as PAYLEVEL,DECODE(LEVEL_IN_PAY_MATRIX,NULL,' ',LEVEL_IN_PAY_MATRIX) AS LEVEL_IN_PAY_MATRIX, " +
        			   "  DECODE(TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999'),NULL,'',TO_CHAR(PAY_ELEMENT_VALUE,'9,99,999')) AS PAY_ELEMENT_VALUE, " +
        			   "  DECODE(SplPay,NULL,' ',SplPay)                           AS SplPay " +
        			   "FROM " +
        			   "  (SELECT employee_id, " +
        			   "    OFFICE_ID, " +
        			   "    DESIGNATION_ID " +
        			   "  FROM hrm_emp_current_posting " +
        			   "  WHERE office_id            IN("+offselqry+") " +
        			   "  AND DEPARTMENT_ID           ='TWAD' " +
        			   "  AND EMPLOYEE_STATUS_ID NOT IN('SAN','DIS','RES','MEV','VRS','DTH','CMR','DPN') " +
        			   "  AND employee_id NOT        IN " +
        			   "    ( SELECT EMPLOYEE_ID FROM HRM_PAY_FIXATION_7TH  " +
        			   "    ) " +
        			   "  )A " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    EMPLOYEE_NAME " +
        			   "    || '.' " +
        			   "    || EMPLOYEE_INITIAL AS EmpName " +
        			   "  FROM hrm_mst_employees " +
        			   "  )B " +
        			   "ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
        			   "  )c " +
        			   "ON A.DESIGNATION_ID=C.DESIGNATION_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT OFFICE_ID, OFFICE_NAME, OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
        			   "  )D " +
        			   "ON A.OFFICE_ID=D.OFFICE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    '7TH PAY' AS STATUS, " +
        			   "    TO_CHAR(REVISED_BASIC_PAY,'9,99,999') as REVISED_BASIC_PAY, " +
        			   "    LEVEL_IN_PAY_MATRIX " +
        			   "  FROM HRM_PAY_FIXATION_7TH " +
        			   "  )E " +
        			   "ON A.EMPLOYEE_ID=E.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR     <=2017 " +
        			   "    AND salary_month      <=10 " +
        			   "    AND pay_element_value <>0 " +
        			   "    AND pay_element_id    IN('E01') " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )F " +
        			   "ON A.EMPLOYEE_ID=F.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN ( " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_ELEMENT_VALUE AS SplPay " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_ELEMENT_VALUE, " +
        			   "      SALARY_YEAR, " +
        			   "      SALARY_MONTH, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY SALARY_YEAR DESC,SALARY_MONTH DESC,pay_element_value DESC) AS id_row " +
        			   "    FROM HRM_PAY_ELIGIBLE_PAY " +
        			   "    WHERE SALARY_YEAR  <=2017 " +
        			   "    AND salary_month   <=10 " +
        			   "    AND pay_element_value <>0 " +
        			   "    AND pay_element_id IN('E02') " +
        			   "    ) " +
        			   "  WHERE id_row=1 " +
        			   "  ) )J " +
        			   "ON A.EMPLOYEE_ID=J.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT EMPLOYEE_ID, " +
        			   "    PAY_PROCESS_YEAR, " +
        			   "    PAY_PROCESS_MONTH, " +
        			   "    PAY_BAND_ID, " +
        			   "    GRADE_PAY_CODE, " +
        			   "    EMPLOYEE_GRADE " +
        			   "  FROM " +
        			   "    (SELECT EMPLOYEE_ID, " +
        			   "      PAY_PROCESS_ID, " +
        			   "      PAY_PROCESS_YEAR, " +
        			   "      PAY_PROCESS_MONTH, " +
        			   "      PAY_BAND_ID, " +
        			   "      GRADE_PAY_CODE, " +
        			   "      EMPLOYEE_GRADE, " +
        			   "      ROW_NUMBER() OVER (PARTITION BY EMPLOYEE_ID ORDER BY PAY_PROCESS_YEAR DESC,PAY_PROCESS_MONTH DESC ) AS rowid_process " +
        			   "    FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
        			   "    WHERE PAY_PROCESS_YEAR<=2017 " +
        			   "    AND PAY_PROCESS_MONTH <=10 " +
        			   "    ) " +
        			   "  WHERE rowid_process=1 " +
        			   "  )G " +
        			   "ON A.EMPLOYEE_ID=G.EMPLOYEE_ID " +
        			   "LEFT OUTER JOIN " +
        			   " (SELECT PAY_BAND_CODE, " +
        			   "  TO_CHAR(start_basic,'9,99,999') " +
        			   "  || ' - ' " +
        			   "  || ltrim(TO_CHAR(end_basic,'9,99,999') )AS PAYBAND " +
        			   "FROM HRM_PAY_BAND_MST" +
        			   "  )H " +
        			   "ON G.PAY_BAND_ID=H.PAY_BAND_CODE " +
        			   "LEFT OUTER JOIN " +
        			   "  (SELECT GRADEPAY_CODE,GRADEPAY FROM HRM_PAY_GRADEPAY_MST " +
        			   "  )I " +
        			   "ON G.GRADE_PAY_CODE=I.GRADEPAY_CODE " +
        			   "ORDER BY OFF_ORDER, " +
        			   "  DESIGNATION_ID";
        	   map.put("qry", repqry);
        	   map.put("title", title);
        	   System.out.println("------->"+repqry);
           }
           
           
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
        
        
        if (!reportFile.exists())
        throw new JRRuntimeException("File J not found. The report design must be compiled first.");

        
              
        
        
     
        
        System.out.println("type"+rtype);
                
        
             if (rtype.equalsIgnoreCase("HTML"))   
             {
                         response.setContentType("text/html");
                         response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Fixation Status Report.html\"");
                         PrintWriter out = response.getWriter();
                         JRHtmlExporter exporter = new JRHtmlExporter();
                         // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
                         //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
                         //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
                         //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
                         exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                         exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                         exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                         exporter.exportReport();
                          out.flush();
                         out.close();
                        
             }
             else      if (rtype.equalsIgnoreCase("PDF"))   
             {
                        System.out.println("System pdf generated");
                         System.out.println(map);
                         byte buf[] = 
                           JasperExportManager.exportReportToPdf(jasperPrint);
                         response.setContentType("application/pdf");
                         response.setContentLength(buf.length);
                        // response.setHeader("content-disposition", "inline;filename=OpenActionItems.pdf");
                        //response.setContentType("application/force-download");
                     
                         response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Fixation Status Report.pdf\"");
                         OutputStream out = response.getOutputStream();
                         out.write(buf, 0, buf.length);
                         out.close();
                         System.out.println("output");
             }
             else      if (rtype.equalsIgnoreCase("EXCEL"))   
             {
        
                      response.setContentType("application/vnd.ms-excel");
                      response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Fixation Status Report.xls\"");
                      JRXlsExporter exporterXLS = new JRXlsExporter(); 
                      exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 
                      
                     ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
                      exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
                      exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
                      exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE); 
                      exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE); 
                      exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
                      exporterXLS.exportReport(); 
                      byte []bytes;
                     bytes = xlsReport.toByteArray();
                     ServletOutputStream ouputStream = response.getOutputStream();
                     ouputStream.write(bytes, 0, bytes.length);
                     ouputStream.flush();
                     ouputStream.close();

             }
             else      if (rtype.equalsIgnoreCase("TXT"))   
             {
             
                     response.setContentType("text/plain");
                      response.setHeader ("Content-Disposition", "attachment;filename=\"Pay Fixation Status Report.txt\"");
                      
                 JRTextExporter exporter = new JRTextExporter();
                 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                 ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
                 exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,txtReport); 
                 exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Integer(200));
                 exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Integer(50));
                 exporter.exportReport(); 
                 
                      byte []bytes;
                     bytes = txtReport.toByteArray();
                     ServletOutputStream ouputStream = response.getOutputStream();
                     ouputStream.write(bytes, 0, bytes.length);
                     ouputStream.flush();
                     ouputStream.close();

             }
             
        }
        catch(Exception e)
        {
          System.out.println(e.getMessage());
        }
             
              
      
    
    } catch (Exception ex) {
        String connectMsg = 
            "Could not create the report " + ex.getMessage() + " " + 
            ex.getLocalizedMessage();
        System.out.println(connectMsg);
    }


    }
    
    
        public void doGet(HttpServletRequest request, 
                          HttpServletResponse response) throws ServletException, 
                                                               IOException {
                                                               
                                                               
  
                                                               
        Connection connection = null;
            PreparedStatement ps1=null;
            Statement s=null;
            ResultSet result1=null;
        try {


        ResourceBundle rs =
        ResourceBundle.getBundle("Servlets.Security.servlets.Config");
        String ConnectionString = "";

        String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
        String strdsn = rs.getString("Config.DSN");
        String strhostname = rs.getString("Config.HOST_NAME");
        String strportno = rs.getString("Config.PORT_NUMBER");
        String strsid = rs.getString("Config.SID");
        String strdbusername = rs.getString("Config.USER_NAME");
        String strdbpassword = rs.getString("Config.PASSWORD");

//        ConnectionString =
//            strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + 
//            ":" + strsid.trim();

        ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
        Class.forName(strDriver.trim());
        connection =
            DriverManager.getConnection(ConnectionString, strdbusername.trim(), 
                                        strdbpassword.trim());
        } catch (Exception ex) {
        String connectMsg =
        "Could not create the connection" + ex.getMessage() + " " + 
        ex.getLocalizedMessage();
        System.out.println(connectMsg);
        }
        try
        {
            HttpSession session=request.getSession(false);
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
             ResultSet result=null;
             PreparedStatement ps=null;
                            
            System.out.println("Employee Detail Report GET");
            response.setContentType("text/html");
            response.setHeader("Cache-Control","no-cache");
            PrintWriter out = response.getWriter();
            String strCommand="",optview="";
            
            try {
                strCommand=request.getParameter("OLevel");
                System.out.println("Command....."+strCommand);
                optview=request.getParameter("optview");
                System.out.println("optview....."+optview);
               
            }
            
            catch(Exception e) {
                System.out.println("Exception in assigning..."+e);
            }
        String html="";
        if(strCommand.equalsIgnoreCase("region"))
        {
        
        
        /*  to get the office level  */
                        HttpSession session=request.getSession(false);
                        UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                         
                       System.out.println("user id::"+empProfile.getEmployeeId());
                       int empid=empProfile.getEmployeeId();
                       int oid=0;
                       String deptid="",offlevel="";
                       
                            try
                           {
                                  
                                   ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                           " inner join com_mst_offices b on b.office_id=a.office_id "+
                                           " where a.employee_id=?" );
                                   ps.setInt(1,empid);
                                   ResultSet results=ps.executeQuery();
                                        if(results.next()) 
                                        {
                                           offlevel=results.getString("OFFICE_LEVEL_ID");
                                           oid=results.getInt("office_id");
                                        }
                                   results.close();
                                   ps.close();
                                       /* other office  */ 
                                       String  profile=(String)session.getAttribute("profile");
                                       if(profile.equalsIgnoreCase("other")) {
                                          offlevel="HO";
                                          ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                          ps.setString(1,offlevel);
                                          results=ps.executeQuery();
                                               if(results.next()) 
                                               {
                                                   oid=results.getInt("office_id");
                                               }
                                       }
                                            /* other office  */ 
                                   System.out.println("office id:"+oid);
                                   System.out.println("dept id:"+deptid);
                                   
                                   }
                                    catch(Exception e)
                           {
                               System.out.println(e);
                           }
                           
        /*  to get the office level  */
        
        /* find the specific Office */
        
        
        try
        {
             if(offlevel.equalsIgnoreCase("CL")){
                PreparedStatement psc=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                psc.setInt(1,oid);
                ResultSet rsc=psc.executeQuery();
                if(rsc.next()) {
                    oid=rsc.getInt("CONTROLLING_OFFICE_ID");
                }
            }
            else  if(offlevel.equalsIgnoreCase("DN")){
                PreparedStatement psd=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                psd.setInt(1,oid);
                ResultSet rsd=psd.executeQuery();
                if(rsd.next()) {
                   int officecl=rsd.getInt("CONTROLLING_OFFICE_ID");
                    PreparedStatement psc=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                    psc.setInt(1,officecl);
                    ResultSet rsc=psc.executeQuery();
                    if(rsc.next()) {
                       oid=rsc.getInt("CONTROLLING_OFFICE_ID");
                    }
                }
            }
        }
        catch(Exception e){
            System.out.println("error in find specific region :"+e);
        }
                
                       
        System.out.println("region office Id:"+oid);
        
        /* end of find the specific office  region*/
        
        
        
        
        System.out.println("region");
        System.out.println("Command::"+strCommand);
        String checktrue="";
        try
        {
        //String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW  ";
        if(offlevel.equalsIgnoreCase("HO")){
        	checktrue="checked=checked";
          String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW ";
          ps=connection.prepareStatement(sql );
          result=ps.executeQuery();
        }
        else
        {
        	
        	checktrue="checked=checked";
          String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW where REGION_OFFICE_ID=? ";
          ps=connection.prepareStatement(sql );
          ps.setInt(1,oid);
          result=ps.executeQuery();
        }
        
        int count=0;
        html="<table cellpadding=0 cellspacing=0 border=0 width='100%'>";
        html=html+"<tr ><td colspan='2'><a href='javascript:regionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:regionclose()'>Close</a></td></tr>";
        boolean bool=false;
        while(result.next()) {
            if(bool=!bool)
            {
                
                html=html+"<tr bgcolor=\"pink\"><td><input type='checkbox'  "+checktrue+"  name='chkregion' value='"+result.getInt("REGION_OFFICE_ID")+"'  ></td>";
                html=html+"<td>"+result.getString("REGION_OFFICE_NAME")+"</td></tr>";
            }
            else 
            {
                
                html=html+"<tr ><td><input type='checkbox' "+checktrue+" name='chkregion' value='"+result.getInt("REGION_OFFICE_ID")+"' ></td>";
                html=html+"<td>"+result.getString("REGION_OFFICE_NAME")+"</td></tr>";
            }
            count++;
        }
        
        if(count==0)
        {
        html="There is no Region";
        }
        /*
        else {
        if(offlevel.equalsIgnoreCase("HO")){
        html=html+"<tr ><td colspan='2'><a href='javascript:regionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:regionclose()'>Close</a></td></tr>";
        }
        else {
            html=html+"<tr ><td colspan='2'><a href='javascript:regionclose()'>Close</a></td></tr>";
        }
        //html=html+"</table>"; 
        
        }*/
         html=html+"</table>"; 
        
        }
        catch(Exception e) {
        System.out.println("Region selection error "+e);
        html="There is no Region";
        
        }
        
        }
        else if(strCommand.equalsIgnoreCase("circle"))
        {
        
        System.out.println("circle");
        System.out.println("Command::"+strCommand);
        
        
        /*  to get the office level  */
                            HttpSession session=request.getSession(false);
                            UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                             
                           System.out.println("user id::"+empProfile.getEmployeeId());
                           int empid=empProfile.getEmployeeId();
                           int oid=0;
                           String deptid="",offlevel="";
                           
                                try
                               {
                                      
                                       ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                               " inner join com_mst_offices b on b.office_id=a.office_id "+
                                               " where a.employee_id=?" );
                                       ps.setInt(1,empid);
                                       ResultSet results=ps.executeQuery();
                                            if(results.next()) 
                                            {
                                               offlevel=results.getString("OFFICE_LEVEL_ID");
                                               oid=results.getInt("office_id");
                                            }
                                       results.close();
                                       ps.close();
                                           /* other office  */ 
                                           String  profile=(String)session.getAttribute("profile");
                                           if(profile.equalsIgnoreCase("other")) {
                                              offlevel="HO";
                                              ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                              ps.setString(1,offlevel);
                                              results=ps.executeQuery();
                                                   if(results.next()) 
                                                   {
                                                       oid=results.getInt("office_id");
                                                   }
                                           }
                                                /* other office  */ 
                                       System.out.println("office id:"+oid);
                                       System.out.println("dept id:"+deptid);
                                       
                                       }
                                        catch(Exception e)
                               {
                                   System.out.println(e);
                               }
                               
        /*  to get the office level  */       
        
        /* find the specific Office */
        
        
        try
        {
                 if(offlevel.equalsIgnoreCase("DN")){
                    PreparedStatement psd=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                    psd.setInt(1,oid);
                    ResultSet rsd=psd.executeQuery();
                    if(rsd.next()) {
                      oid=rsd.getInt("CONTROLLING_OFFICE_ID");
                        
                    }
                }
            }
            catch(Exception e){
                System.out.println("error in find specific region :"+e);
            }
                    
                           
        System.out.println("circle office Id:"+oid);
        
        /* end of find the specific office  region*/
        
        
        
        
        
        
        
        try
        {
        	 String checktrue="";
        String options=request.getParameter("regions");
        System.out.println("Region selected:"+options);
        if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
        	checktrue="";
                String sql="select  CIRCLE_OFFICE_ID,CIRCLE_OFFICE_NAME from COM_MST_CIRCLES_HVIEW where REGION_OFFICE_ID in ("+options+") order by circle_office_name";
            System.out.println(sql);
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
        }
        else {
        	checktrue="checked=checked";
            String sql="select  CIRCLE_OFFICE_ID,CIRCLE_OFFICE_NAME from COM_MST_CIRCLES_HVIEW where CIRCLE_OFFICE_ID ="+oid+" order by circle_office_name";
            System.out.println(sql);
            Statement st=connection.createStatement( );
            result=st.executeQuery(sql);
            
        }
        int count=0;
        html="<table cellpadding=0 cellspacing=0 border=0  width='100%'>";
            html=html+"<tr ><td colspan='2'><a href='javascript:circleselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:circleclose()'>Close</a></td></tr>";
        boolean bool=false;
        while(result.next()) {
            if(bool=!bool)
            {
            html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' "+checktrue+" name='chkcircle' value='"+result.getInt("CIRCLE_OFFICE_ID")+"'  ></td>";
            html=html+"<td >"+result.getString("CIRCLE_OFFICE_NAME")+"</td></tr>";
            }
            else
            {
            html=html+"<tr ><td ><input type='checkbox' "+checktrue+" name='chkcircle' value='"+result.getInt("CIRCLE_OFFICE_ID")+"' ></td>";
            html=html+"<td >"+result.getString("CIRCLE_OFFICE_NAME")+"</td></tr>";
            }
            count++;
        }
        html=html+"</table>";
        
        if(count==0)
        {
            html="There is no Circle";
        }
        /*
        else {
            if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
                    html=html+"<tr ><td colspan='2'><a href='javascript:circleselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:circleclose()'>Close</a></td></tr>";
            }
            else {
                html=html+"<tr ><td colspan='2'><a href='javascript:circleclose()'>Close</a></td></tr>";
            }
            html=html+"</tbody></table>"; 
            
        }*/
        
         html=html+"</tbody></table>"; 
        
        }
        catch(Exception e) {
        System.out.println("Circle selection error "+e);
        html="There is no Circle";
        
        }
        }
        
        else if(strCommand.equalsIgnoreCase("division"))
        {
        
        System.out.println("division");
        System.out.println("Command::"+strCommand);
        /*  to get the office level  */
                                HttpSession session=request.getSession(false);
                                UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                                 
                               System.out.println("user id::"+empProfile.getEmployeeId());
                               int empid=empProfile.getEmployeeId();
                               int oid=0;
                               String deptid="",offlevel="";
                               
                                    try
                                   {
                                          
                                           ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                                   " inner join com_mst_offices b on b.office_id=a.office_id "+
                                                   " where a.employee_id=?" );
                                           ps.setInt(1,empid);
                                           ResultSet results=ps.executeQuery();
                                                if(results.next()) 
                                                {
                                                   offlevel=results.getString("OFFICE_LEVEL_ID");
                                                   oid=results.getInt("office_id");
                                                }
                                           results.close();
                                           ps.close();
                                               /* other office  */ 
                                               String  profile=(String)session.getAttribute("profile");
                                               if(profile.equalsIgnoreCase("other")) {
                                                  offlevel="HO";
                                                  ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                                  ps.setString(1,offlevel);
                                                  results=ps.executeQuery();
                                                       if(results.next()) 
                                                       {
                                                           oid=results.getInt("office_id");
                                                       }
                                               }
                                                    /* other office  */ 
                                           System.out.println("office id:"+oid);
                                           System.out.println("dept id:"+deptid);
                                           
                                           }
                                            catch(Exception e)
                                   {
                                       System.out.println(e);
                                   }
                                   
            /*  to get the office level  */       
            
            /* find the specific Office */
            
          
                                           
            System.out.println("division office Id:"+oid);
            
            /* end of find the specific office  region*/
        
        
        
        
        
        
        try
        {
            String options=request.getParameter("circles");
            String oftyp=request.getParameter("offtype");
            String reg=request.getParameter("regions");
            
            System.out.println("circle selected:"+options);
            System.out.println("office type selected..."+oftyp);
            
            String checktrue="";
            
            
            System.out.println("offlevel--->"+offlevel);
            
            if(offlevel.equalsIgnoreCase("HO")){
                 //   String   sql="select  DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME from COM_MST_DIVISIONS_HVIEW where  CIRCLE_OFFICE_ID in ("+options+")";
            	checktrue="";
                   
                   String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                               " (" +
                               " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                               " where REGION_OFFICE_ID in ("+reg+") and CIRCLE_OFFICE_ID in ("+options+") "+
                               " ) a" +
                               " left outer join" +
                               " (" +
                               " select office_id ,primary_work_id from com_mst_offices" +
                               " ) b" +
                               " on a.division_office_id=b.office_id" +
                               " where primary_work_id in ("+oftyp+")";
                     
                     System.out.println("------------"+sql); 
                      /*     
                  ps1=connection.prepareStatement(sql);      
                  ps1.setString(1,options);
                  ps1.setString(2,oftyp);
                  result=ps1.executeQuery();
                  */
                  
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
                
            }
            else if(offlevel.equalsIgnoreCase("RN"))
            {
            	checktrue="";
                
                String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                            " (" +
                            " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                            " where REGION_OFFICE_ID in ("+oid+") and CIRCLE_OFFICE_ID in ("+options+") "+
                            " ) a" +
                            " left outer join" +
                            " (" +
                            " select office_id ,primary_work_id from com_mst_offices" +
                            " ) b" +
                            " on a.division_office_id=b.office_id" +
                            " where primary_work_id in ("+oftyp+")";
                  
                System.out.println("=========="+sql); 
                   /*     
                ps1=connection.prepareStatement(sql);
                ps1.setString(1,options);
                ps1.setString(2,oftyp);
                result=ps1.executeQuery();
                */
                
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
            }
            else if(offlevel.equalsIgnoreCase("CL"))
            {
            	checktrue="";
                String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                            " (" +
                            " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                            " where CIRCLE_OFFICE_ID in ("+options+") "+
                            " ) a" +
                            " left outer join" +
                            " (" +
                            " select office_id ,primary_work_id from com_mst_offices" +
                            " ) b" +
                            " on a.division_office_id=b.office_id" +
                            " where primary_work_id in ("+oftyp+")";
                  
                System.out.println(">>>>>>>>>>>>>>>>"+sql); 
                   /*     
                ps1=connection.prepareStatement(sql);
                ps1.setString(1,options);
                ps1.setString(2,oftyp);
                result=ps1.executeQuery();
                */
                
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
            }

            else {
            	checktrue="checked=checked";
                String   sql="select  DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME from COM_MST_DIVISIONS_HVIEW where  DIVISION_OFFICE_ID ="+oid;
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
                System.out.println("------------------>"+sql); 
            }
        
          
         int count=0;
         html="<table cellpadding=0 cellspacing=0 border=0  width='100%'>";
         html=html+"<tr ><td colspan='2'><a href='javascript:divisionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:divisionclose()'>Close</a></td></tr>";
         boolean bool=false;
            while(result.next()) {
                if(bool=!bool)
                {
                html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' "+checktrue+" name='chkdivision' value='"+result.getInt("DIVISION_OFFICE_ID")+"' ></td>";
                html=html+"<td >"+result.getString("DIVISION_OFFICE_NAME")+"</td></tr>";
                }
                else
                {
                html=html+"<tr ><td ><input type='checkbox' "+checktrue+" name='chkdivision' value='"+result.getInt("DIVISION_OFFICE_ID")+"' ></td>";
                html=html+"<td >"+result.getString("DIVISION_OFFICE_NAME")+"</td></tr>";
                }
                count++;
            }
            html=html+"</table>";
        
            if(count==0)
            {
                html="There is no Division";
            }
            /*
            else {
                if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")  || offlevel.equalsIgnoreCase("CL")){
                html=html+"<tr ><td colspan='2'><a href='javascript:divisionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:divisionclose()'>Close</a></td></tr>";
                }
                else{
                    html=html+"<tr ><td colspan='2'><a href='javascript:divisionclose()'>Close</a></td></tr>";
                }
                html=html+"</tbody></table>"; 
                
            }*/
            
             html=html+"</tbody></table>"; 
            
        }
        catch(Exception e) {
            System.out.println("Division selection error "+e);
            html="There is no Division";
            
        }
        
        }
        
        
            else if(strCommand.equalsIgnoreCase("audit"))
            {
            
            System.out.println("audit");
            System.out.println("Command::"+strCommand);
            
            
            /*  to get the office level  */
                                HttpSession session=request.getSession(false);
                                UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                                 
                               System.out.println("user id::"+empProfile.getEmployeeId());
                               int empid=empProfile.getEmployeeId();
                               int oid=0;
                               String deptid="",offlevel="";
                               
                                    try
                                   {
                                          
                                           ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                                   " inner join com_mst_offices b on b.office_id=a.office_id "+
                                                   " where a.employee_id=?" );
                                           ps.setInt(1,empid);
                                           ResultSet results=ps.executeQuery();
                                                if(results.next()) 
                                                {
                                                   offlevel=results.getString("OFFICE_LEVEL_ID");
                                                   oid=results.getInt("office_id");
                                                }
                                           results.close();
                                           ps.close();
                                               /* other office  */ 
                                               String  profile=(String)session.getAttribute("profile");
                                               if(profile.equalsIgnoreCase("other")) {
                                                  offlevel="HO";
                                                  ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                                  ps.setString(1,offlevel);
                                                  results=ps.executeQuery();
                                                       if(results.next()) 
                                                       {
                                                           oid=results.getInt("office_id");
                                                       }
                                               }
                                                    /* other office  */ 
                                           System.out.println("office id:"+oid);
                                           System.out.println("dept id:"+deptid);
                                           
                                           }
                                            catch(Exception e)
                                   {
                                       System.out.println(e);
                                   }
                                   
            /*  to get the office level  */       
            
            /* find the specific Office */
            
             /* end of find the specific office  region*/
             
             
             
            /* try
            {
                     if(offlevel.equalsIgnoreCase("DN")){
                        PreparedStatement psd=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                        psd.setInt(1,oid);
                        ResultSet rsd=psd.executeQuery();
                        if(rsd.next()) {
                          oid=rsd.getInt("CONTROLLING_OFFICE_ID");
                            
                        }
                    }
                }
                catch(Exception e){
                    System.out.println("error in find specific region :"+e);
                }
                        
                               
            System.out.println("circle office Id:"+oid);*/
            
            
            
            
            
            
            
            
            
            try
            {
            String options=request.getParameter("regions");
            System.out.println("Region selected:"+options);
            
            
            
            
            if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
            	
                    String sql="select  AUDITWING_OFFICE_ID,AUDITWING_OFFICE_NAME from COM_MST_AUDIT_WING_HVIEW where REGION_OFFICE_ID in ("+options+")";
                System.out.println(sql);
                    Statement st=connection.createStatement( );
                    result=st.executeQuery(sql);
            }
            else {
                String sql="select  AUDITWING_OFFICE_ID,AUDITWING_OFFICE_NAME from COM_MST_AUDIT_WING_HVIEW where AUDITWING_OFFICE_ID ="+oid;
                System.out.println(sql);
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
                
            }
            int count=0;
            html="<table cellpaddings0 cellspacing=0 border=0  width='100%'>";
                html=html+"<tr ><td colspan='2'><a href='javascript:auditselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:auditclose()'>Close</a></td></tr>";
            boolean bool=false;
            while(result.next()) {
                if(bool=!bool)
                {
                html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox'  name='chkaudit'  value='"+result.getInt("AUDITWING_OFFICE_ID")+"'  ></td>";
                html=html+"<td >"+result.getString("AUDITWING_OFFICE_NAME")+"</td></tr>";
                }
                else
                {
                html=html+"<tr ><td ><input type='checkbox' name='chkaudit'  value='"+result.getInt("AUDITWING_OFFICE_ID")+"' ></td>";
                html=html+"<td >"+result.getString("AUDITWING_OFFICE_NAME")+"</td></tr>";
                }
                count++;
            }
            html=html+"</table>";
            
            if(count==0)
            {
                html="There is no Audit Wing";
            }
            /*
            else {
                if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
                        html=html+"<tr ><td colspan='2'><a href='javascript:circleselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:circleclose()'>Close</a></td></tr>";
                }
                else {
                    html=html+"<tr ><td colspan='2'><a href='javascript:circleclose()'>Close</a></td></tr>";
                }
                html=html+"</tbody></table>"; 
                
            }*/
            
             html=html+"</tbody></table>"; 
            
            }
            catch(Exception e) {
            System.out.println("Circle selection error "+e);
            html="There is no Audit Wing";
            
            }
            }
            
            
            else if(strCommand.equalsIgnoreCase("lab"))
            {
            
            System.out.println("lab");
            System.out.println("Command::"+strCommand);
            /*  to get the office level  */
                                    HttpSession session=request.getSession(false);
                                    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                                     
                                   System.out.println("user id::"+empProfile.getEmployeeId());
                                   int empid=empProfile.getEmployeeId();
                                   int oid=0;
                                   String deptid="",offlevel="";
                                   
                                        try
                                       {
                                              
                                               ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                                       " inner join com_mst_offices b on b.office_id=a.office_id "+
                                                       " where a.employee_id=?" );
                                               ps.setInt(1,empid);
                                               ResultSet results=ps.executeQuery();
                                                    if(results.next()) 
                                                    {
                                                       offlevel=results.getString("OFFICE_LEVEL_ID");
                                                       oid=results.getInt("office_id");
                                                    }
                                               results.close();
                                               ps.close();
                                                   /* other office  */ 
                                                   String  profile=(String)session.getAttribute("profile");
                                                   if(profile.equalsIgnoreCase("other")) {
                                                      offlevel="HO";
                                                      ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                                      ps.setString(1,offlevel);
                                                      results=ps.executeQuery();
                                                           if(results.next()) 
                                                           {
                                                               oid=results.getInt("office_id");
                                                           }
                                                   }
                                                        /* other office  */ 
                                               System.out.println("office id:"+oid);
                                               System.out.println("dept id:"+deptid);
                                               
                                               }
                                                catch(Exception e)
                                       {
                                           System.out.println(e);
                                       }
                                       
                /*  to get the office level  */       
                
                /* find the specific Office */
                
              
                                               
                System.out.println("division office Id:"+oid);
                
                /* end of find the specific office  region*/
            
            
            
            
            
            
            try
            {
                String options=request.getParameter("circles");
                String reg=request.getParameter("regions");
                
                System.out.println("circle selected:"+options);
                System.out.println("region selected...."+reg);
                if(offlevel.equalsIgnoreCase("HO")){
                     //   String   sql="select  DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME from COM_MST_DIVISIONS_HVIEW where  CIRCLE_OFFICE_ID in ("+options+")";
                       
                       
                       String sql=" select LAB_OFFICE_ID,LAB_OFFICE_NAME,CIRCLE_OFFICE_ID,REGION_OFFICE_ID from COM_MST_LABS_HVIEW" +
                                   " where REGION_OFFICE_ID in ("+reg+") and CIRCLE_OFFICE_ID in ("+options+") order by LAB_OFFICE_NAME";
                                   
                         System.out.println(sql); 
                          /*     
                      ps1=connection.prepareStatement(sql);      
                      ps1.setString(1,options);
                      ps1.setString(2,oftyp);
                      result=ps1.executeQuery();
                      */
                      
                    Statement st=connection.createStatement( );
                    result=st.executeQuery(sql);
                    
                }
                else if(offlevel.equalsIgnoreCase("RN"))
                {
                    
                    
                    String sql=" select LAB_OFFICE_ID,LAB_OFFICE_NAME,CIRCLE_OFFICE_ID,REGION_OFFICE_ID from COM_MST_LABS_HVIEW" +
                                " where REGION_OFFICE_ID in ("+reg+") and CIRCLE_OFFICE_ID in ("+options+") order by LAB_OFFICE_NAME";
                      
                      System.out.println(sql); 
                       /*     
                    ps1=connection.prepareStatement(sql);
                    ps1.setString(1,options);
                    ps1.setString(2,oftyp);
                    result=ps1.executeQuery();
                    */
                    
                    Statement st=connection.createStatement( );
                    result=st.executeQuery(sql);
                }
                else if(offlevel.equalsIgnoreCase("CL"))
                {
                    String sql=" select LAB_OFFICE_ID,LAB_OFFICE_NAME,CIRCLE_OFFICE_ID,REGION_OFFICE_ID from COM_MST_LABS_HVIEW" +
                                   " where REGION_OFFICE_ID in ("+reg+") and CIRCLE_OFFICE_ID in ("+options+") order by LAB_OFFICE_NAME";
                      
                      System.out.println(sql); 
                       /*     
                    ps1=connection.prepareStatement(sql);
                    ps1.setString(1,options);
                    ps1.setString(2,oftyp);
                    result=ps1.executeQuery();
                    */
                    
                    Statement st=connection.createStatement( );
                    result=st.executeQuery(sql);
                }

                else {
                    String   sql="select  LAB_OFFICE_ID,LAB_OFFICE_NAME from COM_MST_LABS_HVIEW where  LAB_OFFICE_ID ="+oid+" order by LAB_OFFICE_NAME";
                    Statement st=connection.createStatement( );
                    result=st.executeQuery(sql);
                }
            
              
             int count=0;
             html="<table cellpadding=0 cellspacing=0 border=0  width='100%'>";
             html=html+"<tr ><td colspan='2'><a href='javascript:labselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:labclose()'>Close</a></td></tr>";
             boolean bool=false;
                while(result.next()) {
                    if(bool=!bool)
                    {
                    html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='chklab' value='"+result.getInt("LAB_OFFICE_ID")+"' ></td>";
                    html=html+"<td >"+result.getString("LAB_OFFICE_NAME")+"</td></tr>";
                    }
                    else
                    {
                    html=html+"<tr ><td ><input type='checkbox' name='chklab' value='"+result.getInt("LAB_OFFICE_ID")+"' ></td>";
                    html=html+"<td >"+result.getString("LAB_OFFICE_NAME")+"</td></tr>";
                    }
                    count++;
                }
                html=html+"</table>";
            
                if(count==0)
                {
                    html="There is no Lab";
                }
                /*
                else {
                    if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")  || offlevel.equalsIgnoreCase("CL")){
                    html=html+"<tr ><td colspan='2'><a href='javascript:divisionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:divisionclose()'>Close</a></td></tr>";
                    }
                    else{
                        html=html+"<tr ><td colspan='2'><a href='javascript:divisionclose()'>Close</a></td></tr>";
                    }
                    html=html+"</tbody></table>"; 
                    
                }*/
                
                 html=html+"</tbody></table>"; 
                
            }
            catch(Exception e) {
                System.out.println("Lab selection error "+e);
                html="There is no Lab";
                
            }
            
            }
        
        else if(strCommand.equalsIgnoreCase("offtype"))
        {
            
                  
           
            
            
            System.out.println("office type.......");
            System.out.println("Command::"+strCommand);
            try
            {
            //String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW  ";
            System.out.println("before select statement");
            /*
            if(strCommand.equalsIgnoreCase("offtype"))
            {*/
              System.out.println("inside offtype");
              String sql="select * from COM_MST_WORK_NATURE";
              System.out.println(sql);
              ps1=connection.prepareStatement(sql);
              //s=connection.createStatement();
              result1=ps1.executeQuery(sql);
              System.out.println(result1);
              
                 
           // }
            /*
            else
            {
              String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW where REGION_OFFICE_ID=? ";
              ps=connection.prepareStatement(sql );
              ps.setInt(1,oid);
              result=ps.executeQuery();
            }
            */
              String checktrue="";
              checktrue="checked=checked";
            int count=0;
            System.out.println(count);
            html="<table cellpadding=0 cellspacing=0 border=0 width='100%'>";
            html=html+"<tr ><td colspan='2'><a href='javascript:offtypeselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:offtypeclose()'>Close</a></td></tr>";
            System.out.println(html);
            
            boolean bool=false;
            System.out.println(bool);
            System.out.println(result1);
            while(result1.next()) 
            {
              
                if(bool=!bool)
                {
                             
                    html=html+"<tr bgcolor=\"pink\"><td><input type='checkbox' "+checktrue+" name='chkofftype' value='"+result1.getString("WORK_NATURE_ID")+"' onclick='oftypeonchange()' ></td>";
                    html=html+"<td>"+result1.getString("WORK_NATURE_DESC")+"</td></tr>";
                    System.out.println(html);      
                    
                 }
               
                else 
                {
                    System.out.println("inside else part");
                    html=html+"<tr ><td><input type='checkbox'  "+checktrue+"  name='chkofftype' value='"+result1.getString("WORK_NATURE_ID")+"' onclick='oftypeonchange()'></td>";
                    html=html+"<td>"+result1.getString("WORK_NATURE_DESC")+"</td></tr>";
                }
               count++;
            }
               // html=html+"</table>";
            
            if(count==0)
            {
            html="There is no Office Type";
            }
    
            
             html=html+"</tbody></table>";
            }
            
            
            
            catch(Exception e) {
            System.out.println("Office Type selection error "+e.getMessage());
            html="There is no Office Type";
            
            }
            
            }
        
        
        System.out.println("Html:"+html);
        out.println(html);
        
            
            
        
        }

        

        }