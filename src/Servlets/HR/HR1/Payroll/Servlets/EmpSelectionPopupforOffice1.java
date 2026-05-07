package Servlets.HR.HR1.Payroll.Servlets;


import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class EmpSelectionPopupforOffice1 extends HttpServlet {
    
    
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    
    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
    Connection con=null;
    try {
        
                    ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                     String ConnectionString="";

                     String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
                     String strdsn=rs.getString("Config.DSN");
                     String strhostname=rs.getString("Config.HOST_NAME");
                     String strportno=rs.getString("Config.PORT_NUMBER");
                     String strsid=rs.getString("Config.SID");
                     String strdbusername=rs.getString("Config.USER_NAME");
                     String strdbpassword=rs.getString("Config.PASSWORD");

//                     ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                     ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                      Class.forName(strDriver.trim());
                      con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                      
                      System.out.println("connection success");
    }
    catch(Exception e) {
        System.out.println("Exception in connection..."+e);
    }
     ResultSet rs=null;
     PreparedStatement ps=null;
    PrintWriter out = response.getWriter();
    HttpSession session=request.getSession(false);
    try
    {
            if(session==null)
            {
                   String xml="<response><command>sessionout</command><flag>sessionout</flag></response>";
                    out.println(xml); 
                    System.out.println(xml);  
                    out.close();
                    return;
                  
                }
                System.out.println(session);
                    
    }catch(Exception e)
    {
            System.out.println("Redirect Error :"+e);
    }

    
                      
         response.setContentType("text/xml");
         response.setHeader("Cache-Control","no-cache");
        
         String xml="";
         String strCommand="";
         int sgroup=0;
         try {
             strCommand=request.getParameter("Command");
             System.out.println("assign....."+strCommand);
            // sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
            // System.out.println("sgroup is"+sgroup);
         }
         
         catch(Exception e) {
             System.out.println("Exception in assigning..."+e);
         }
         
         
     if(strCommand.equalsIgnoreCase("Emp")) 
     {
             xml="<response>";
            
              try
             {
                System.out.println("sgroup::"+sgroup);
                
             int count=0;
                        
             UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                  
             System.out.println("user id::"+empProfile.getEmployeeId());
             int empid=empProfile.getEmployeeId();
             int  oid=0;
             
             ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
             ps.setInt(1,empid);
             rs=ps.executeQuery();
             if(rs.next()) 
             {
                  oid=rs.getInt("OFFICE_ID");
             }
             rs.close();
             ps.close();
            
             String sql="SELECT * " +
             "FROM " +
             "  (SELECT Employee_Id AS Empid, " +
             "    Designation_Id , " +
             "    Office_Id, " +
             "    Employee_Status_Id, " +
             "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
             "  FROM hrm_emp_current_posting " +
             "  WHERE office_id =? " +
             "  UNION " +
             "  SELECT Employee_Id AS Empid, " +
             "    Designation_Id , " +
             "    Office_Id, " +
             "    Employee_Status_Id, " +
             "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
             "  FROM hrm_emp_current_posting " +
             "  WHERE Employee_Status_Id IN ('TRT','DPN') " +
             "  )a " +
             "LEFT OUTER JOIN " +
             "  ( SELECT Office_Id AS Offid, Office_Name FROM Com_Mst_Offices " +
             "  )b " +
             "ON b.Offid=a.Office_Id " +
             "LEFT OUTER JOIN " +
             "  (SELECT Employee_Id, " +
             "    Employee_Name, " +
             "    Employee_Initial, " +
             "    Gpf_No, " +
             "    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
             "  FROM Hrm_Mst_Employees " +
             "  )c " +
             "ON c.Employee_Id=a.Empid " +
             "LEFT OUTER JOIN " +
             "  ( SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
             "  )d " +
             "ON d.Desig=a.Designation_Id " +
             "LEFT OUTER JOIN " +
             "  (SELECT Employee_Status_Id , " +
             "    EMPLOYEE_STATUS_DESC " +
             "  FROM HRM_MST_EMPLOYEE_STATUS " +
             "  )e " +
             "ON e.Employee_Status_Id=a.Employee_Status_Id"
;
             
             
             
                   System.out.println(sql);
                   ps=con.prepareStatement(sql);
                   ps.setInt(1,oid);
                   rs=ps.executeQuery();
                     
                       
                       while(rs.next())           
                       {
                       
                         // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                         xml=xml+"<employee>";
                         xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                         xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                         xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                         xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                         xml=xml+"<dob>" +rs.getString("dob")+"</dob>"; 
                         xml=xml+"<Employee_Status_Id>" +rs.getString("EMPLOYEE_STATUS_DESC")+"</Employee_Status_Id>"; 
                        /* if( rs.getDate("DATE_OF_BIRTH")!=null)
                         {
                           String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                            String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                         xml=xml+"<dob>" +od+"</dob>";
                         }
                         else {
                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>"; 
                         }*/
                         xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                         xml=xml+"</employee>";
                          // System.out.println("ok");
                          count++;
                       }
             
            
                // System.out.println("count::"+count);
                     if(count==0)
                         xml="<response><flag>failure</flag>";
                    else
                        xml=xml+"<flag>success</flag>";
                    
                 
         }
       
         catch(Exception e) {
         
             System.out.println("catch........"+e);
            // e.printStackTrace();
             
            xml="<response><flag>failure</flag>";
         }
             
         xml=xml+"</response>";    
         
    
     }
     else
    	 if(strCommand.equalsIgnoreCase("loadempedit"))
    	 {
    		 //txtEmployeeid
    		 boolean checkStatus = false;
    		 boolean srStatus = false;
    		 String sql = "";
    		 xml="<response><command>loadempedit</command>";
    		// String sessionEmployeeId = (String)session.getAttribute("UserId");
    		 int nn=Integer.parseInt(request.getParameter("txtEmployeeid"));
    		 UserProfile up=null;
  			up=(UserProfile)session.getAttribute("UserProfile");
 			int sessionEmployeeId=up.getEmployeeId();
 			String employeename = "";
 			String desgination = "";
 			String statusId = "";
    		   // int empid=empProfile.getEmployeeId();
                int  oid=-1;
                int sessionOfficeId =0;
                
                UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                
                System.out.println("user id::"+empProfile.getEmployeeId());
                int empid=empProfile.getEmployeeId();
                //int  oid=0;
                try{
                ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
                ps.setInt(1,empid);
                rs=ps.executeQuery();
                if(rs.next()) 
                {
                	sessionOfficeId=rs.getInt("OFFICE_ID");
                }
                rs.close();
                ps.close();
                }
                catch(SQLException e)
                {
                	e.getMessage();
                }
                try {
                	sql="SELECT (aa.employee_name " +
							"  ||'.' " +
							"  ||aa.employee_initial) AS empn, " +
							"  bb.designation         AS Designation, " +
							"  aa.office_id           AS OFFICE_ID, " +
							"  aa.employee_status_id  AS EMPLOYEE_STATUS_ID " +
							"FROM " +
							"  (SELECT a.EMPLOYEE_ID, " +
							"    a.office_id, " +
							"    a.designation_id AS designation_id, " +
							"    b.employee_initial, " +
							"    b.employee_name, " +
							"    a.employee_status_id " +
							"  FROM HRM_EMP_CURRENT_POSTING a, " +
							"    HRM_MST_EMPLOYEES b " +
							"  WHERE a.employee_id=? " +
							"  AND a.employee_id  =b.employee_id " +
							"  )aa " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM HRM_MST_DESIGNATIONS " +
							"  )bb " +
							"ON aa.designation_id=bb.designation_id";
                	//System.out.println("sql "+sql);
					ps=con.prepareStatement(sql);
					ps.setInt(1,nn);
					rs=ps.executeQuery();
					if(rs.next()) 
					{						
						if(rs.getString("OFFICE_ID")==null){
							oid = -1;
						}else{
					     oid = rs.getInt("OFFICE_ID");
						}
						employeename = rs.getString("empn");
						desgination = rs.getString("Designation");
						statusId = rs.getString("EMPLOYEE_STATUS_ID");
					}else{
						xml += "<status>wrong</status>";
					}
					if((sessionOfficeId == oid)&&(statusId.equalsIgnoreCase("WKG"))){
						checkStatus = true;						
					}else if((sessionOfficeId != oid)&&(oid !=-1)){
						sql="select CONTROLLING_OFFICE_ID from HRM_EMP_CONTROLLING_OFFICE where EMPLOYEE_ID=?";
						ps = con.prepareStatement(sql);
						ps.setInt(1, nn);
						rs = ps.executeQuery();
						if(rs.next()){
							if(sessionOfficeId==rs.getInt("CONTROLLING_OFFICE_ID")){
								//checkStatus = true;
								srStatus = true;
							}							
						}
						
							
					}else if(oid == -1){
						if((statusId.equalsIgnoreCase("TRN"))||(statusId.equalsIgnoreCase("DPN"))||(statusId.equalsIgnoreCase("TRT"))){
							checkStatus = true;
						}
					}
					
					rs.close();
					ps.close();
//					xml=xml+"<Office_Id>"+rs.getInt("Office_Id")+"</Office_Id>";
//                    xml=xml+"<empn>" +rs.getString("Employee_Name")+"</empn>";
//                    xml=xml+"<Designation>" +rs.getString("Designation")+"</Designation><flag>Success</flag>";
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					xml += "<status>fail</status>";
					e1.printStackTrace();
					
				}
				if(statusId=="")
				{
					xml += "<name>"+employeename+"</name><desg>"+desgination+"</desg><emp_status>nostatusid</emp_status>";
				}else
				{
					xml += "<name>"+employeename+"</name><desg>"+desgination+"</desg><emp_status>"+statusId+"</emp_status>";
				}
				
				if(!checkStatus){
					if(!srStatus){
						xml += "<status>not_sr</status>";
					}else{
						xml += "<status>sr</status>";
					}
				}else{
					xml += "<status>sameoff</status>";
				}
				
				
				
//             try
//            {
//                             
//            //int count=0;         
//           
//            sql= "SELECT * " +
//            "FROM ( " +
//            "  (SELECT Employee_Id AS Empid, " +
//            "    Designation_Id , " +
//            "    Office_Id, " +
//            "    Employee_Status_Id, " +
//            "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
//            "  FROM hrm_emp_current_posting " +
//            "  WHERE office_id =? " +
//            "  UNION " +
//            "  SELECT Employee_Id AS Empid, " +
//            "    Designation_Id , " +
//            "    Office_Id, " +
//            "    Employee_Status_Id, " +
//            "    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
//            "  FROM hrm_emp_current_posting " +
//            "  WHERE Employee_Status_Id IN ('TRT','DPN') " +
//            "  )a " +
//            "LEFT OUTER JOIN " +
//            "  ( SELECT Office_Id AS Offid, Office_Name FROM Com_Mst_Offices " +
//            "  )b " +
//            "ON b.Offid=a.Office_Id " +
//            "LEFT OUTER JOIN " +
//            "  (SELECT Employee_Id, " +
//            "    Employee_Name, " +
//            "    Employee_Initial, " +
//            "    Gpf_No, " +
//            "    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
//            "  FROM Hrm_Mst_Employees " +
//            "  )c " +
//            "ON c.Employee_Id=a.Empid " +
//            "LEFT OUTER JOIN " +
//            "  ( SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
//            "  )d " +
//            "ON d.Desig=a.Designation_Id " +
//            "LEFT OUTER JOIN " +
//            "  (SELECT Employee_Status_Id , " +
//            "    EMPLOYEE_STATUS_DESC " +
//            "  FROM HRM_MST_EMPLOYEE_STATUS " +
//            "  )e " +
//            "ON e.Employee_Status_Id=a.Employee_Status_Id ) " +
//            "WHERE Employee_Id      =?";
//            
//            
//            
//                  System.out.println(sql);
//                  ps=con.prepareStatement(sql);
//                  ps.setInt(1,oid);
//                  ps.setInt(2,nn);
//                  rs=ps.executeQuery();
//                    
//                      
//                      if(rs.next())           
//                      {
//                      
//                        // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
//                       // xml=xml+"<employee>";
//                        xml=xml+"<Office_Id>"+rs.getInt("Office_Id")+"</Office_Id>";
//                        xml=xml+"<empn>" +rs.getString("Employee_Name")+"</empn>";
//                        xml=xml+"<Designation>" +rs.getString("Designation")+"</Designation><flag>Success</flag>";
//                       // xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
//                      
//                       // xml=xml+"</employee>";
//                       
//                         //count++;
//                      }else
//                      {
//                    	  xml=xml+"<flag>failure</flag>";
//                      }
//            
//           
//             
//                   
//                
//        }
//      
//        catch(Exception e) {
//        
//            System.out.println("catch........"+e);
//       
//            
//           xml="<response><flag>failure</flag>";
//        }
            
        xml=xml+"</response>";  
    	 }
   
    out.println(xml); 
    System.out.println(xml);       
    }

    }

