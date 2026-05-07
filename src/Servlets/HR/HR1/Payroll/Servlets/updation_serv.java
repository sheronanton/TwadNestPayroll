package Servlets.HR.HR1.Payroll.Servlets;
import java.io.ByteArrayOutputStream;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.sql.Timestamp;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
public class updation_serv {

	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	 //   super.init(config);
	    }

    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    { 
    	//System.out.println("into the servlet");
    	Connection con = null;
         Statement statement=null;    
         int Accounts_id, institution_branch, txtEmployeeid,auto_no = 0,amt_recovery,yr_recovery_effect;
         ResultSet results3=null,results=null,rs1=null;
 		 PreparedStatement ps=null, ps1=null,ps2=null,ps3=null;
         response.setContentType("text/xml");
         PrintWriter out=response.getWriter();   
         String cmd = "",sql = null; 
         String xml="";
         String office_id="";
         ResultSet result = null;
  		 String institution, policy_no, Remarks,cmbsgroup;
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
        // System.out.println("aa");
         CommonModel cm=new CommonModel();
         long l = System.currentTimeMillis();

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
           cmd = request.getParameter("command");
           
           System.out.println(" my last command"+cmd);
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
       
    	try
        {
    		LoadDriver lb;
    		lb = new LoadDriver();
    		con=lb.getConnection();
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
                con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
               
        }
    	catch (Exception e)
    	{
    		if(cmd.equalsIgnoreCase("Get"))
    		{
    			xml="Database Service not Available";
    		}
    		else
    		{
    			 xml="<response><status>success</status><value>databaseError</value></response>";
    		}
    		out.write(xml);
    		 out.flush();
    	       out.close();	
    	       System.out.println("databse connection error");
		return;
		}
    	
         int count=0;
    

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
			e1.printStackTrace();
		}
		
	
				 if(cmd.equalsIgnoreCase("load2"))
					{		System.out.println("Into the servlet");
			                      System.out.println("Getting values");
			                      xml="<response><command>load1</command>";
			                      txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
			                      System.out.println("emp id: " + txtEmployeeid);
			                      try
			                      {
			                      ps3=con.prepareStatement("SELECT * " +
                          "FROM " +
                          "  (SELECT EMPLOYEE_ID, " +
                          "    DESIGNATION_ID, " +
                          "  FROM HR_MST_EMP_CURRENT_POSTING " +
                          "  ORDER BY EMPLOYEE_ID " +
                          "  ) aa " +
                          "LEFT OUTER JOIN " +
                          "  (SELECT EMPLOYEE_NAME FROM HRM_MST_EMPLOYEES " +
                          "  )bb " +
                          "ON aa.EMPLOYEE_ID=bb.EMPLOYEE_ID "+ "LEFT OUTER JOIN " +
                          "  (SELECT DESIGNATION FROM HRM_MST_DESIGNATIONS " +
                          "  )cc " +
                          "ON aa.DESIGNATION_ID=cc.DESIGNATION_ID ");
			                      ps3.setInt(1,txtEmployeeid);
			                      System.out.println("emp id:"+txtEmployeeid);
			                      rs1=ps3.executeQuery();
			                      System.out.println("resultset:"+rs1);
			                      xml=xml+"<flag>success</flag>";
			                      System.out.println("flag:"+xml);
			                      
			                      while(rs1.next())
			                      {
			                    	  xml=xml+"<emp_name>"+ rs1.getString("EMPLOYEE_NAME")+"</emp_name>";
			                    	  xml=xml+"<desg_name>"+ rs1.getString("DESIGNATION")+"</desg_name>";
			                    	  //xml=xml+"<desg_name1>"+ rs1.getInt("DESIGNATION_ID")+"</desg_name1>";
			                    	  System.out.println("xml:"+xml);
			                    	 
			                    	  
			                      }
			                      
			                  }
			                  catch(Exception e)
			                  {
			                	  System.out.println("exception in retriving"+e);
			                      xml=xml+"<flag>failure</flag>";  
			                  }
			                  xml=xml+"</response>";
			        }	
				 

            	
		//old code:
				 else if (cmd.equalsIgnoreCase("add")) {
            		 System.out.println("hai");
         			xml = "<response><command>add</command>";
         			System.out.println("into add");
         			

         			try {
         				System.out.println("INTO AUTO GENERATION");
         				ps1 = con.prepareStatement("select max(ACCOUNT_ID) from HRM_PAY_EMP_LIC_PLI_AC_MST ");
         				System.out.println("prepare statement:" + ps1);
         				result = ps1.executeQuery();
         				System.out.println("result:" + result);
         				if (result.next()) {
         					auto_no = result.getInt(1);
         				}
         				auto_no = auto_no + 1;
         			} catch (SQLException e) {
         				System.out.println("exception catched:" + e);
         			}
         			txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
         			institution = request.getParameter("institution");
         			institution_branch=Integer.parseInt(request.getParameter("institution_branch"));
         			policy_no=request.getParameter("policy_no");
         			amt_recovery=Integer.parseInt(request.getParameter("amt_recovery"));
         			//cmbsgroup=request.getParameter("cmbsgroup");
         			yr_recovery_effect=Integer.parseInt(request.getParameter("yr_recovery_effect"));
         			Remarks = request.getParameter("Remarks");


         			try {


         				ps1 = con.prepareStatement("INSERT " +
         						"INTO HRM_PAY_EMP_LIC_PLI_AC_MST " +
         						"  ( " +
         						"    ACCOUNT_ID, " +
         						"    EMPLOYEE_ID, " +
         						"    INSTITUTION_ID, " +
         						"    BRANCH_ID, " +
         						"    POLICY_AC_NO, " +
         						"    AMOUNT_OF_RECOVERY, " +
         						"    RECOVERY_UPTO_YEAR, " +
         						"    REMARKS, " +
         						"    UPDATED_BY_USER_ID, " +
         						"    UPDATED_DATE, " +
         						"    PROCESS_FLOW_ID " +
         						"  ) " +
         						"  VALUES " +
         						"  ( " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    ?, " +
         						"    clock_timestamp(), " +
         						"    'CR' " +
         						"  )" );
         				ps1.setInt(1, auto_no);
         				System.out.println("num"+auto_no);
         				ps1.setInt(2, txtEmployeeid);
         				System.out.println("num"+txtEmployeeid);
         				ps1.setString(3, institution);
         				System.out.println("num"+institution);
         				ps1.setInt(4, institution_branch);
         				System.out.println("num"+institution_branch);
         				ps1.setString(5, policy_no);
         				System.out.println("num"+policy_no);
         				ps1.setInt(6, amt_recovery);
         				System.out.println("num"+amt_recovery);
         				//ps1.setString(7, cmbsgroup);
         				//System.out.println("num"+cmbsgroup);
         				ps1.setInt(7, yr_recovery_effect);
         				System.out.println("num"+yr_recovery_effect);
         				ps1.setString(8, Remarks);
         				System.out.println("num"+Remarks);
         				ps1.setString(9, updatedby);
         				System.out.println("num"+updatedby);
         				ps1.executeUpdate();

         				xml = xml + "<flag>success</flag>";

         				xml = xml + "<Accounts_id>" + auto_no + "</Accounts_id>";
         				xml = xml + "<txtEmployeeid>" + txtEmployeeid + "</txtEmployeeid>";
         				xml = xml + "<institution>" + institution + "</institution>";
         				xml = xml + "<institution_branch>" + institution_branch + "</institution_branch>";
         				xml = xml + "<policy_no>" + policy_no + "</policy_no>";
         				xml = xml + "<amt_recovery>" + amt_recovery + "</amt_recovery>";
         				//xml = xml + "<cmbsgroup>" + cmbsgroup + "</cmbsgroup>";
         				xml = xml + "<yr_recovery_effect>" + yr_recovery_effect + "</yr_recovery_effect>";
         				xml = xml + "<Remarks>" + Remarks + "</Remarks>";

         			} catch (Exception e) {
         				System.out.println("Exception:" + e);
         				xml = xml + "<flag>failure</flag>";
         			}
         			xml = xml + "</response>";
         			System.out.println("xml:" +xml);
            	 }
				 
	         		/*else if(cmd.equalsIgnoreCase("inschk1"))
                 {
                     xml="<response><command>inschecking1</command>"; 
                     try 
                             {
                                 ps = con.prepareStatement("select INSTN_ID,INSTN_NAME from HRM_PAY_INSTN_MST");
                                 result = ps.executeQuery();
                                 xml=xml+"<flag>success</flag>";
                                 while (result.next()) 
                                     {
                                         xml=xml+"<institution>"+result.getString("INSTN_ID")+"</institution>";
                                         System.out.println("INSTN_ID"+result.getString("INSTN_ID"));
                                         xml=xml+"<institution_name>"+result.getString("INSTN_NAME")+"</institution_name>";
                                         System.out.println("INSTN_NAME"+result.getString("INSTN_NAME"));
                                     }
                             }
                       catch(Exception e) 
                             {
                                     System.out.println("Exception in statechk ===> "+e);   
                                     xml=xml+"<flag>failure</flag>";  
                             }
                         xml=xml+"</response>";
                 }
             else if(cmd.equalsIgnoreCase("branchchk"))
                 {
                     xml="<response><command>branchchk</command>"; 
                     try 
                             {
                                 institution=request.getParameter("institution");
                                 ps = con.prepareStatement("select INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST where INSTN_ID="+institution);
                                 result = ps.executeQuery();
                                 xml=xml+"<flag>success</flag>";
                                 while (result.next()) 
                                     {
                                         xml=xml+"<institution_branch>"+result.getString("INSTN_BRANCH_NAME")+"</institution_branch>";
                                         //System.out.println("district_name"+result.getString("district_name"));
                                     }
                             }
                       catch(Exception e) 
                             {
                                     System.out.println("Exception in districtchk ===> "+e);   
                                     xml=xml+"<flag>failure</flag>";  
                             }
                         xml=xml+"</response>";
                         System.out.println(xml);   
                 }*/
				 
				 
				 
             /* else if(cmd.equalsIgnoreCase("loadtype"))
			        {
			        	
			        	//System.out.println("under loadtype");
			        	try
			        	{
			        		
			          String typre=request.getParameter("etype");
			          
			 System.out.println("type is    "+typre);
			          sql="select INSTN_BRANCH_ID,INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST where INSTN_ID='"+typre+"' and PROCESS_FLOW_STATUS_ID='FR'" ;    
			     
			     System.out.println(sql);
					Statement st = con.createStatement();
					
					ResultSet result1 = st.executeQuery(sql);
					xml="";
					 //xml=xml+"<flag>success</flag>";
					xml="<response> <status>success</status>" ;
					int i=0;
					while(result1.next()) 
					{
						
						xml=xml+"<count>";
						
						xml+="<INSTN_BRANCH_ID>"+result1.getString("INSTN_BRANCH_ID")+"</INSTN_BRANCH_ID>" +
			     		"<INSTN_BRANCH_NAME>"+result1.getString("INSTN_BRANCH_NAME")+"</INSTN_BRANCH_NAME>";		
						xml=xml+"</count>";	 
						
						i++;
					}
					 
					 xml=xml+"</response>";
			      	}
			        	catch (Exception e) 
			        	{
			        //xml=xml+"<flag>failure</flag>";  
			        		xml="<response> <status>failure</status> </response>";
			        		e.printStackTrace();
						}
			        	
			        	System.out.println("my xml is "+xml);
			        	
			        }
*/
            /*	 else if (cmd.equalsIgnoreCase("deleted")) {
         			xml="<response><command>deleted</command>";
         			System.out.println("Deleted");
                     txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
                     try 
                         {
                             ps2 = con.prepareStatement("delete from HRM_AUDIT_PARAS_TRN where EMPLOYEE_ID=?");  
                             ps2.setInt(1,txtEmployeeid);
                             ps2.executeUpdate();
                             xml = xml+"<flag>success</flag>";
                             xml=xml+"<id>" + txtEmployeeid + "</id>";
                         }
                     catch(Exception e) 
                         {
                             xml=xml+"<flag>failure</flag>";
                         }
                     xml=xml+"</response>";

         		}else if(cmd.equalsIgnoreCase("gett"))
                 {
                     xml="<response><command>gett</command>";
                     try 
                         {
                           Statement  stmt = con.createStatement();
                          String sql1= "SELECT * " +
                          "FROM " +
                          "  (SELECT AUDIT_PARA_ID, " +
                          "    EMPLOYEE_ID, " +
                          "    DESIGNATION_ID, " +
                          "    PARA_STATUS, " +
                          "    UPDATED_BY_USER_ID, " +
                          "    UPDATED_DATE, " +
                          "    PROCESS_FLOW_ID " +
                          "  FROM HRM_AUDIT_PARAS_TRN " +
                          "  ORDER BY EMPLOYEE_ID " +
                          "  ) aa " +
                          "LEFT OUTER JOIN " +
                          "  (SELECT * FROM HRM_MST_DESIGNATIONS " +
                          "  )bb " +
                          "ON aa.DESIGNATION_ID=bb.DESIGNATION_ID " +
                          "LEFT OUTER JOIN " +
                          "  (SELECT * FROM HRM_MST_EMPLOYEES " +
                          "  )cc " +
                          "ON aa.EMPLOYEE_ID=cc.EMPLOYEE_ID";
                          System.out.println("SQl "+sql1);
                             result = stmt.executeQuery(sql1);
                             xml=xml+"<flag>success</flag>";
                             while(result.next())      
                                 {
                                     xml=xml+"<txtEmployeeid>" + result.getInt("EMPLOYEE_ID") + "</txtEmployeeid>";
                                     xml=xml+"<emp_name>" + result.getString("EMPLOYEE_NAME") + "</emp_name>";
                                     xml=xml+"<desg_name>" + result.getString("DESIGNATION") + "</desg_name>";
                                     xml=xml+"<Status_Para>" + result.getString("PARA_STATUS") + "</Status_Para>";
                                     if(result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR"))
                                     {
                                     xml=xml+"<vali>DISABLE</vali>";
                                     }
                                     else
                                     {
                                     	  xml=xml+"<vali>ENABLE</vali>";
                                     }
                                     
                                 }
                         }
                     catch(Exception e1)
                         {
                             System.out.println("Exception in Getting records ===> "+e1);
                             xml=xml+"<flag>failure</flag>";
                         }
                     xml=xml+"</response>";
             }*/

        
        
		 else if(cmd.equalsIgnoreCase("loadempid"))
        {
        	try
        	{
        		
          String typre=request.getParameter("ltype");
          
          System.out.println("LEAVE type is    "+typre);
          sql="SELECT EMPLOYEE_ID FROM HRM_LEAVE_CUTOFF_MST  where LEAVE_TYPE_ID='"+typre+"'";    
    
         System.out.println(sql);
		Statement st = con.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<EMPLOYEE_ID>"+result1.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;	
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml="<response> <status>failure</status> </response>";
        		e.printStackTrace();
			}
        	
        	System.out.println("my xml is "+xml);
        	
        }
       else if(cmd.equalsIgnoreCase("getCutoff"))
       {
    	   try
    	   {
    		   
    		   String leavetype=request.getParameter("leavetype_id");
    		   int employeeid=Integer.parseInt(request.getParameter("employee_id"));
    		   sql="SELECT to_char(CUTOFF_DATE,'dd/MM/YYYY')as CUTOFF_DATE,AVAILED_SOFAR FROM HRM_LEAVE_CUTOFF_MST WHERE EMPLOYEE_ID="+employeeid+" AND LEAVE_TYPE_ID='"+leavetype+"'";
    		   Statement st = con.createStatement();
    			ResultSet result1 = st.executeQuery(sql);
    			xml="";
    			xml="<response> <flag>success</flag><command>cutoffdate</command>" ;
    			int i=0;
    			while(result1.next()) 
    			{
    				
    			
    				
    				xml+="<CUTOFF_DATE>"+result1.getString("CUTOFF_DATE")+"</CUTOFF_DATE>" ;	
    			    xml+="<AVAILED_SOFAR>"+result1.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>";
    				
    				
    			}
    			xml=xml+"</response>";
    			
    		   
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <status>failure</status> </response>";
       		  e.printStackTrace();
    	   }
    	   
       }
      
		 else if(cmd.equalsIgnoreCase("Office"))
       {
    	  office_id=request.getParameter("office_id");
    	  
    	  String sql2="select office_name from com_mst_offices where office_id="+office_id;
    	  try
    	  {
    	  Statement stm = con.createStatement();
  		
  		  ResultSet result1 = stm.executeQuery(sql2);
  		 xml=xml+"<response><command>Office</command>";
		 xml=xml+"<flag>success</flag>";
		 while(result1.next())
			 xml+="<office_name>"+result1.getString("office_name")+"</office_name>" ;	
		 xml=xml+"</response>";
  		  
    	  }
    	  catch(Exception e)
    	  {
    		  
    	  }
    	  
    	  
       }
   
   
        System.out.println(xml);
       out.write(xml);
       out.flush();
        out.close();  
    }

}





