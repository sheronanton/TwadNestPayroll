package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

public class Create_Leave_Abscond extends HttpServlet  {
	private static final long serialVersionUID = 1L;
	
    private ResultSet results3=null,rs=null;
    private PreparedStatement ps=null;
   
    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
    	
        /**
         * Variables Declaration 
         */
        String strCommand = "",sql,remarks,absent_date,auth_name,auth_desig,rep_date; 
        String xml="";
        int empId,last_office,offid = 0;
    	int rep_id=0;
        PrintWriter out = response.getWriter();
        Connection con=null;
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
            System.out.println(session+"hello");
                
        }catch(Exception e)
        {
           System.out.println("Redirect Error :"+e);
        }
        try{
        	
    	 	
    	 	
	        try{
	        	LoadDriver driver=new LoadDriver();
	        	con=driver.getConnection();
                    
        }
        catch(Exception e){
        	System.out.println("Exception in opening con :"+e); 
        }
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        
        
        /**
         * Command Parameter 
         */
        
          strCommand = request.getParameter("command");      
        
        String updatedby=(String)session.getAttribute("UserId");
       
              
        long l=System.currentTimeMillis();
        Timestamp ts=new Timestamp(l);
		System.out.println("Enter servlet"+strCommand);
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{
        		//boolean idcheck=true;
        	
        		PreparedStatement st=null;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		absent_date=request.getParameter("absent_date")!=null?request.getParameter("absent_date"):"";   
        		last_office=Integer.parseInt(request.getParameter("last_office")!=null?request.getParameter("last_office"):"");   
        		auth_name=request.getParameter("auth_name")!=null?request.getParameter("auth_name"):"";  
        		auth_desig=request.getParameter("auth_desig")!=null?request.getParameter("auth_desig"):"";  
        		rep_date=request.getParameter("rep_date")!=null?request.getParameter("rep_date"):"";  
        		remarks=request.getParameter("remarks")!=null?request.getParameter("remarks"):"";  
        		offid=Integer.parseInt(request.getParameter("offid")!=null?request.getParameter("offid"):""); 
        		
        		ps =con.prepareStatement("select max(ABSCOND_REPORT_ID) as report_id from hrm_leave_emp_abscond_mst");
        		results3=ps.executeQuery();
        		
			    if(results3.next())	
			    {
			         rep_id=results3.getInt("report_id");
			    }
			    rep_id++;
			    System.out.println(rep_id);
						 sql="insert into hrm_leave_emp_abscond_mst (EMPLOYEE_ID,"+
						    "ABSCOND_REPORT_ID,"+
						    "REPORTING_OFFICE_ID,"     +
						    "REPORT_DATE,"+
						    "ABSCOND_FROM_DATE," +
						    "REMARKS,"+   
						    "UPDATED_BY_USER_ID," +
						    "UPDATED_DATE," +
						    "PROCESS_FLOW_ID,LAST_WORKING_OFFICE_ID,REPORTING_AUTH_NAME,REPORTING_AUTH_DESIG)" +
						        			"values(?,?,?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?)";
						        System.out.println("dd"+sql);
								 st =con.prepareStatement(sql);
								 st.setInt(1, empId);
								st.setInt(2, rep_id);
								st.setInt(3, offid);
								st.setString(4, rep_date);
								st.setString(5,absent_date);
								st.setString(6, remarks);
								st.setString(7, updatedby);
								st.setInt(10,last_office);
								st.setTimestamp(8, ts);
								st.setString(9, "CR");
								st.setString(11,auth_name );
								st.setString(12, auth_desig);
								
								st.executeUpdate();
								 System.out.println("second");
								xml=xml+"<response><command>Add</command>";
								 xml=xml+"<flag>success</flag>";
								 
								
									xml=xml+"</response>";
								
								 st.close();
						            
						        	}
        	catch (Exception e) {
        		xml=xml+"<response><command>Add</command>flag>failure</flag></response>";
        		e.printStackTrace();
			}
        	
          }
        else if(strCommand.equalsIgnoreCase("abscondloademp"))
        	{
        	System.out.println("loademp");
   			xml="";
            xml +="<response><command>loademp</command>";
            try{
            	int empId1 = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):""); 
            	offid = 0;
                UserProfile up=null;
                up=(UserProfile)session.getAttribute("UserProfile");
                PreparedStatement ps = null;
                boolean flag=true;                  
                ps=con.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE EMPLOYEE_ID=?");
                ps.setInt(1,empId1);
                results3=ps.executeQuery();
                if(!results3.next()){
                      xml=xml+"<flag>failure</flag></response>";
                      flag=false;
                }else if(up.getEmployeeId()!=empId1){
                      int OfficeId=0;
                      sql="select CONTROLLING_OFFICE_ID from HRM_EMP_CONTROLLING_OFFICE where employee_id=?";
                      ps=con.prepareStatement(sql);
                      ps.setInt(1,empId1);
                      results3=ps.executeQuery();
                      if(results3.next()) {
                          OfficeId=results3.getInt("CONTROLLING_OFFICE_ID");
                       }

                       if(OfficeId!=0){
                             sql="select OFFICE_ID  from HRM_EMP_CURRENT_POSTING where employee_id=?";
                             ps=con.prepareStatement(sql);
                             ps.setInt(1,up.getEmployeeId());
                             results3=ps.executeQuery(); 
                             if(results3.next()) {
                                    offid=results3.getInt("OFFICE_ID");
                                    if(offid!=OfficeId){
                                           System.out.println("Admin Session:"+session.getAttribute("Admin"));
                                                          if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
                                                          {//response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Can not see profile. Because Employee Id "+strEmpId+" is not under your Office!");
                                                           xml=xml+"<flag>failure1</flag></response>";
                                                           flag=false;
                                                          }
                                      }
                              }else{
                                  // response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Current Posting is not available. Can not see the profile for "+strEmpId+"!");
                                  xml=xml+"<flag>failure2</flag></response>";
                                  flag=false;
                             }
                                 
                             }else{
                                //if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
                                {
                                      xml=xml+"<flag>failure3</flag></response>";
                                      flag=false;
                                      }
                                  }
                    }                             
                   if(flag)
                       {
                               //con.setAutoCommit(false);
                                System.out.println("ok1");
                      
                      
                                ps=con.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" +
                                        "                    (select c.employee_id,c.employee_name,c.employee_initial,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" +
                                        "                    (select a.employee_id,a.employee_name,a.employee_initial,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" +
                                        "                    (select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where employee_id=? )a\n" +
                                        "                    left outer join\n" +
                                        "                    (select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" +
                                        "                    on a.employee_id=b.empid)c\n" +
                                        "                    left outer join\n" +
                                        "                    (select office_id as offid,office_name from com_mst_offices)d\n" +
                                        "                    on c.office_id=d.offid)e\n" +
                                        "                    left outer join\n" +
                                        "                    (select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" +
                                        "                    on f.desig=e.designation_id\n");
                            ps.setInt(1,empId1);
                            results3=ps.executeQuery();
                            if(results3.next()) {
                            		System.out.println("emp "+results3.getString("employee_name"));
                                    xml=xml+"<emp_name>"+results3.getString("employee_name")+" </emp_name>";
                                    xml=xml+"<date_of_birth>"+results3.getString("dob")+" </date_of_birth>";
                                    xml=xml+"<gpf_no>"+results3.getInt("gpf_no")+" </gpf_no>";
                                    xml=xml+"<designation>"+results3.getString("designation")+" </designation>";
                                    xml=xml+"<emp_id>"+results3.getInt("employee_id")+" </emp_id>";
                                    xml=xml+"<flag>success</flag></response>";
                              }
    }
                   results3.close();
   ps.close();
   pw.write(xml);
		pw.flush();
		pw.close();
}
                catch(Exception e)
                {
                    xml=xml+"<flag>failure</flag></response>";
                    System.out.println("Exception"+e);
                }
        	}
        else if(strCommand.equalsIgnoreCase("loademp"))
    	{
    	System.out.println("loademp");
               xml="<response><command>loademp</command>";
                try
               {
              
                	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
                   UserProfile up=null;
                   up=(UserProfile)session.getAttribute("UserProfile");
                   boolean flag=true;
                   
                   ps=con.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE EMPLOYEE_ID=?");
                   ps.setInt(1,empId);
                   rs=ps.executeQuery();
                   if(!rs.next())
                   {
                      xml=xml+"<flag>failure</flag></response>";
                      flag=false;
                   }
                   else  if(up.getEmployeeId()!=empId)
                    {
                                  int OfficeId=0;
                                  sql="select CONTROLLING_OFFICE_ID from HRM_EMP_CONTROLLING_OFFICE where employee_id=?";
                                  ps=con.prepareStatement(sql);
                                  ps.setInt(1,empId);
                                  rs=ps.executeQuery();
                                 
                                 if(rs.next()) {
                                      OfficeId=rs.getInt("CONTROLLING_OFFICE_ID");
                                  }

                                  if(OfficeId!=0)
                                  {
                                         sql="select OFFICE_ID  from HRM_EMP_CURRENT_POSTING where employee_id=?";
                                          ps=con.prepareStatement(sql);
                                          ps.setInt(1,up.getEmployeeId());
                                          rs=ps.executeQuery();  
                                           if(rs.next()) {
                                               offid=rs.getInt("OFFICE_ID");
                                              if(offid!=OfficeId)
                                              {
                                                  System.out.println("Admin Session:"+session.getAttribute("Admin"));
                                                          if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
                                                          {//response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Can not see profile. Because Employee Id "+strEmpId+" is not under your Office!");
                                                           xml=xml+"<flag>failure1</flag></response>";
                                                           flag=false;
                                                          }
                                              }
                                          }
                                          else
                                          {
                                                 // response.sendRedirect(request.getContextPath()+"/org/Library/jsps/Messenger.jsp?message=" + "Current Posting is not available. Can not see the profile for "+strEmpId+"!");
                                                  xml=xml+"<flag>failure2</flag></response>";
                                              flag=false;
                                          }
                                  
                                  }
                                  else{
                                      //if(session.getAttribute("Admin")==null || !((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
                                      {
                                      xml=xml+"<flag>failure3</flag></response>";
                                      flag=false;
                                      }
                                  }
                    }
                    
                              
                   if(flag)
                       {
                               //con.setAutoCommit(false);
                                System.out.println("ok1");
                                ps =con.prepareStatement("select employee_id as report_id from hrm_leave_emp_abscond_mst where employee_id=?");
                                ps.setInt(1, empId);
                        		rs=ps.executeQuery();
                        		if(rs.next())
                        			 xml=xml+"<flag>exists</flag></response>";
                        		else
                        		{
                			    
                       
                                ps=con.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
		                                "					(select c.employee_id,c.employee_name,c.employee_initial,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" + 
		                                "					(select a.employee_id,a.employee_name,a.employee_initial,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" + 
		                                "					(select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where employee_id=? )a\n" + 
		                                "					left outer join\n" + 
		                                "					(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" + 
		                                "					on a.employee_id=b.empid)c\n" + 
		                                "					left outer join\n" + 
		                                "					(select office_id as offid,office_name from com_mst_offices)d\n" + 
		                                "					on c.office_id=d.offid)e\n" + 
		                                "					left outer join\n" + 
		                                "					(select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" + 
		                                "					on f.desig=e.designation_id\n");
		                    ps.setInt(1,empId);
		                    rs=ps.executeQuery();
		                    if(rs.next()) {
		                    		xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
		                        	xml=xml+"<date_of_birth>"+rs.getString("dob")+" </date_of_birth>";
		                            xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
		                            xml=xml+"<designation>"+rs.getString("designation")+" </designation>";
		                            xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
	                                xml=xml+"<flag>success</flag></response>";
		                    }
		                  	}
    }
   rs.close();
   ps.close();
}
                catch(Exception e)
                {
                	xml=xml+"<flag>failure</flag></response>";
                	System.out.println("Exception"+e);
                }
               
               
                

               }else if(strCommand.equalsIgnoreCase("loadoffice"))
        {
        	xml="<response><command>loadoffice</command>";
        	int off_id;
        	try
        	{
        		 off_id=Integer.parseInt(request.getParameter("off_id"));
        		 System.out.println(off_id);
        		 ps=con.prepareStatement("select office_id,office_name,office_status_id from com_mst_offices where office_id=?" );
        		 ps.setInt(1,off_id);
        		 rs=ps.executeQuery();
        		 if(rs.next())
        		 {
        				 
        			 xml=xml+"<flag>succuss</flag><officename>"+rs.getString("office_name")+"</officename></response>";
        		 }
        		 else
        		xml=xml+"<flag>failure</flag></response>";
        	}
          
        	catch(Exception e)
        	{
        		xml=xml+"<flag>failure</flag></response>";
        		System.out.println("Exception in load office"+e);
        	}
        	}
        else  if(strCommand.equalsIgnoreCase("loadpopup"))
        {
        	xml="<response><command>loadpopup</command>";
        	
        	try
        	{
        		   UserProfile up=null;
                   up=(UserProfile)session.getAttribute("UserProfile");
                   sql="select OFFICE_ID  from HRM_EMP_CURRENT_POSTING where employee_id=?";
                   ps=con.prepareStatement(sql);
                   ps.setInt(1,up.getEmployeeId());
                   rs=ps.executeQuery();  
                    if(rs.next()) {
                        offid=rs.getInt("OFFICE_ID");
                    }
        		// off_id=Integer.parseInt(request.getParameter("off_id"));
        		 System.out.println(offid);
        		 ps=con.prepareStatement("SELECT c.employee_id, " +
"  c.employee_name " +
"  ||' ' " +
"  ||c.EMPLOYEE_INITIAL AS employee_name, " +
"  ABSCOND_REPORT_ID, " +
"  to_char(ABSCOND_FROM_DATE,'dd/mm/yyyy') as ABSCOND_FROM_DATE,desig,office_name " +
"FROM " +
"  (SELECT * " +
"  FROM " +
"    (SELECT ABSCOND_REPORT_ID, " +
"      employee_id, " +
"      ABSCOND_FROM_DATE " +
"    FROM hrm_leave_emp_abscond_mst " +
"    WHERE reporting_office_id=? and process_flow_id<>'FR' " +
"    )a " +
"  LEFT OUTER JOIN " +
"    (SELECT employee_id AS eid, " +
"      employee_name, " +
"      employee_initial, " +
"      gpf_no, " +
"      TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " +
"    FROM hrm_mst_employees " +
"    )a1 " +
"  ON a1.eid=a.employee_id " +
"  LEFT OUTER JOIN " +
"    (SELECT employee_id AS empid, " +
"      designation_id , " +
"      office_id " +
"    FROM hrm_emp_current_posting " +
"    )b " +
"  ON a.employee_id=b.empid " +
"  )c " +
"LEFT OUTER JOIN " +
"  (SELECT office_id AS offid,office_name FROM com_mst_offices " +
"  )d " +
"ON c.office_id=d.offid " +
"LEFT OUTER JOIN " +
"  (SELECT designation_id AS desig,DESIGNATION FROM hrm_mst_designations " +
"  )f " +
"ON f.desig=c.designation_id"    );
        		 ps.setInt(1,offid);
        		 rs=ps.executeQuery();
        		 
        		 int f=0;
        		// xml=xml+"<emp>";
        		while(rs.next())
        		 {
        				 
        			
        			
        			 xml=xml+"<emp><emp_name>"+rs.getString("employee_name")+" </emp_name>";
        			
                 	xml=xml+"<ABSCOND_REPORT_ID>"+rs.getString("ABSCOND_REPORT_ID")+" </ABSCOND_REPORT_ID>";
                 	
                 	xml=xml+"<ABSCOND_FROM_DATE>"+rs.getString("ABSCOND_FROM_DATE")+" </ABSCOND_FROM_DATE>";
                 	
                     xml=xml+"<designation>"+rs.getString("desig")+" </designation>";
                    
                     xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id></emp>";
                    
                     f=1;
        		 }
        		 if(f==1)
        		 xml=xml+"<flag>succuss</flag></response>";
        		 else
        		xml=xml+"<emp></emp><flag>failure</flag></response>";
        	}
          
        	catch(Exception e)
        	{
        		xml=xml+"<flag>failure</flag></response>";
        		System.out.println("Exception in load office"+e);
        	}
        	}
        else if(strCommand.equalsIgnoreCase("Update"))
        {
        	xml="<response><command>Update</command>";
        	try
        	{
        		 System.out.println("updatbefore");
        	rep_id=Integer.parseInt(request.getParameter("Rep_id")!=null?request.getParameter("Rep_id"):"");
        	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
    		absent_date=request.getParameter("absent_date")!=null?request.getParameter("absent_date"):"";   
    		last_office=Integer.parseInt(request.getParameter("last_office")!=null?request.getParameter("last_office"):"");   
    		auth_name=request.getParameter("auth_name")!=null?request.getParameter("auth_name"):"";  
    		auth_desig=request.getParameter("auth_desig")!=null?request.getParameter("auth_desig"):"";  
    		rep_date=request.getParameter("rep_date")!=null?request.getParameter("rep_date"):"";  
    		remarks=request.getParameter("remarks")!=null?request.getParameter("remarks"):"";  
    		offid=Integer.parseInt(request.getParameter("offid")!=null?request.getParameter("offid"):""); 
    		 System.out.println("after");
        	 ps=con.prepareStatement( "UPDATE HRM_LEAVE_EMP_ABSCOND_MST " 
        			 +"SET REPORTING_OFFICE_ID = ?, " 
        			 +"  REPORT_DATE           = to_date(?,'dd-mm-yyyy') , " 
        			 +"  EMPLOYEE_ID           = ? , " 
        			
        			 +"  ABSCOND_FROM_DATE      = to_date(?,'dd-mm-yyyy') , " 
        			 +"  REMARKS                = ? , " 
        			 +"  UPDATED_BY_USER_ID     = ? , " 
        			 +"  UPDATED_DATE           = ? , " 
        			 +"  PROCESS_FLOW_ID        = ? , " 
        			 +"  LAST_WORKING_OFFICE_ID = ? , " 
        			 +"  REPORTING_AUTH_NAME    = ? , " 
        			 +"  REPORTING_AUTH_DESIG   = ? " 
        			 +" WHERE ABSCOND_REPORT_ID  = ? ");
        	   ps.setInt(3, empId);
				ps.setInt(12, rep_id);
				ps.setInt(1, offid);
				ps.setString(2, rep_date);
				ps.setString(4,absent_date);
				ps.setString(5, remarks);
				ps.setString(6, updatedby);
				ps.setInt(9,last_office);
				ps.setTimestamp(7, ts);
				ps.setString(8, "MD");
				ps.setString(10,auth_name );
				ps.setString(11, auth_desig);
        	 ps.executeUpdate();
        	 System.out.println("updated");
        	 xml=xml+"<flag>success</flag></response>"; 
        	}
        	catch(Exception e)
        	{
        		 xml=xml+"<flag>failure</flag></response>"; 
        		e.printStackTrace();
        	}
        	
        }
        else   if(strCommand.equalsIgnoreCase("loadreport"))
        {
        	xml="<response><command>loadreport</command>";
        	rep_id=Integer.parseInt(request.getParameter("Rep_id"));
        	 ps=con.prepareStatement( "SELECT c.employee_id, " 
+"  c.employee_name " 
+"  ||' ' " 
+"  ||c.EMPLOYEE_INITIAL                    AS employee_name, " 
+"  TO_CHAR(ABSCOND_FROM_DATE,'dd/mm/yyyy') AS ABSCOND_FROM_DATE, " 
+"  desig, " 
+"  office_name, " 
+"  TO_CHAR(REPORT_DATE,'dd/mm/yyyy')AS REPORT_DATE, " 
+"  REPORTING_AUTH_NAME, " 
+"  REPORTING_AUTH_DESIG, " 
+"  REMARKS, " 
+"  LAST_WORKING_OFFICE_ID ,DESIGNATION,process_flow_id " 
+"FROM " 
+"  (SELECT * " 
+"  FROM " 
+"    (SELECT employee_id, " 
+"      REPORT_DATE, " 
+"      REMARKS, " 
+"      LAST_WORKING_OFFICE_ID, " 
+"      ABSCOND_FROM_DATE , " 
+"      REPORTING_AUTH_NAME, " 
+"      REPORTING_AUTH_DESIG,process_flow_id " 
+"    FROM hrm_leave_emp_abscond_mst " 
+"    WHERE ABSCOND_REPORT_ID=? " 
+"    )a " 
+"  LEFT OUTER JOIN " 
+"    (SELECT employee_id AS eid, " 
+"      employee_name, " 
+"      employee_initial, " 
+"      gpf_no, " 
+"      TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " 
+"    FROM hrm_mst_employees " 
+"    )a1 " 
+"  ON a1.eid=a.employee_id " 
+"  LEFT OUTER JOIN " 
+"    (SELECT employee_id AS empid, " 
+"      designation_id , " 
+"      office_id " 
+"    FROM hrm_emp_current_posting " 
+"    )b " 
+"  ON a.employee_id=b.empid " 
+"  )c " 
+"LEFT OUTER JOIN " 
+"  (SELECT office_id AS offid,office_name FROM com_mst_offices " 
+"  )d " 
+"ON c.LAST_WORKING_OFFICE_ID=d.offid " 
+"LEFT OUTER JOIN " 
+"  (SELECT designation_id AS desig,DESIGNATION FROM hrm_mst_designations " 
+"  )f " 
+"ON f.desig=c.designation_id");
        	ps.setInt(1, rep_id);
        	 rs=ps.executeQuery();
        	 if(rs.next())
        	 {
        		 if((rs.getString("process_flow_id").equalsIgnoreCase("CR")) || (rs.getString("process_flow_id").equalsIgnoreCase("MD")))
        		 {
        		 xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
             	 xml=xml+"<ABSCOND_FROM_DATE>"+rs.getString("ABSCOND_FROM_DATE")+" </ABSCOND_FROM_DATE>";
                 xml=xml+"<LAST_WORKING_OFFICE_ID>"+rs.getInt("LAST_WORKING_OFFICE_ID")+" </LAST_WORKING_OFFICE_ID>";
                 xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
                 xml=xml+"<REPORT_DATE>"+rs.getString("REPORT_DATE")+" </REPORT_DATE>";
                 xml=xml+"<designation>"+rs.getString("DESIGNATION")+" </designation>";
                 xml=xml+"<REPORTING_AUTH_NAME>"+rs.getString("REPORTING_AUTH_NAME")+" </REPORTING_AUTH_NAME>";
                 xml=xml+"<REPORTING_AUTH_DESIG>"+rs.getString("REPORTING_AUTH_DESIG")+" </REPORTING_AUTH_DESIG>";
                 xml=xml+"<office_name>"+rs.getString("office_name")+" </office_name>";
                 xml=xml+"<REMARKS>"+rs.getString("REMARKS")+" </REMARKS>";
                
                 xml=xml+"<flag>success</flag></response>"; 
        		 }
        		 else
        		 xml=xml+"<flag>already</flag></response>"; 
        	 }
        	 else
        		 xml=xml+"<flag>notexist</flag></response>";  
        	
        }
        else   if(strCommand.equalsIgnoreCase("Delete"))
        {
        	try
        	{
        	xml="<response><command>delete</command>";
        	rep_id=Integer.parseInt(request.getParameter("Rep_id"));
       	    ps=con.prepareStatement("delete from hrm_leave_emp_abscond_mst WHERE ABSCOND_REPORT_ID=? ");
       	    ps.setInt(1, rep_id);
       	    ps.executeUpdate();
       	   xml=xml+"<flag>success</flag></response>"; 
        	}
        	catch(Exception e)
        	{
        		 xml=xml+"<flag>failure</flag></response>"; 
        		e.printStackTrace();
        	}
       	    
        }
        else   if(strCommand.equalsIgnoreCase("Validate"))
        {
        	try
        	{
        	xml="<response><command>validate</command>";
        	rep_id=Integer.parseInt(request.getParameter("Rep_id"));
        	 ps=con.prepareStatement("select ABSCOND_REPORT_ID from hrm_leave_emp_abscond_mst WHERE ABSCOND_REPORT_ID=? and process_flow_id='FR' ");
        	 ps.setInt(1, rep_id);
        	 rs=ps.executeQuery();
        	 if(rs.next())
        	 {
        		  xml=xml+"<flag>already</flag></response>"; 
        	 }
        	 else
        	 {
       	    ps=con.prepareStatement("update hrm_leave_emp_abscond_mst set process_flow_id='FR' WHERE ABSCOND_REPORT_ID=? ");
       	    ps.setInt(1, rep_id);
       	    ps.executeUpdate();
       	   xml=xml+"<flag>success</flag></response>"; 
        	 }
        	}
        	catch(Exception e)
        	{
        		 xml=xml+"<flag>failure</flag></response>"; 
        		e.printStackTrace();
        	}
       	    
        }else if(strCommand.equalsIgnoreCase("checkabscond")){
        	int employeeId = Integer.parseInt(request.getParameter("empId")); 
        	int max = 0;		
        	sql="select a.ABSCOND_REPORT_ID as ABSCOND_REPORT_ID,a.ABSCOND_FROM_DATE as ABSCOND_FROM_DATE,b.OFFICE_NAME as OFFICE_NAME,a.REPORTING_AUTH_NAME as REPORTING_AUTH_NAME,a.REPORTING_AUTH_DESIG as REPORTING_AUTH_DESIG,a.REPORT_DATE as REPORT_DATE,a.REMARKS as REMARKS from HRM_LEAVE_EMP_ABSCOND_MST a,COM_MST_OFFICES b where a.EMPLOYEE_ID=? and a.PROCESS_FLOW_ID='FR' and a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID";
        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, employeeId);
        	results3 = preparedStatement.executeQuery();
        	xml="";
        	xml+="<response><command>checkabscond</command>";
        	while(results3.next()){        		
        		xml+="<ABSCOND_REPORT_ID>"+results3.getInt("ABSCOND_REPORT_ID")+"</ABSCOND_REPORT_ID>";
        		max++;
        	}
        	if(max == 0){
        		xml+="<flag>notexist</flag>";
        	}else{
        		xml+="<flag>exist</flag>";
        	}
        	xml+="</response>";
        	
        }else if(strCommand.equalsIgnoreCase("abscondingDetail")){
        	int employeeId = Integer.parseInt(request.getParameter("empId"));        	
        	int abscondReportId = Integer.parseInt(request.getParameter("abscondReportId"));
        	SimpleDateFormat sdfInput =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");
			
			sql="SELECT * " +
			"FROM " +
			"  (SELECT a.ABSCOND_REPORT_ID AS ABSCOND_REPORT_ID, " +
			"    a.ABSCOND_FROM_DATE       AS ABSCOND_FROM_DATE, " +
			"    a.LAST_WORKING_OFFICE_ID  AS LAST_WORKING_OFFICE_ID, " +
			"    b.OFFICE_NAME             AS OFFICE_NAME, " +
			"    a.REPORTING_AUTH_NAME     AS REPORTING_AUTH_NAME, " +
			"    a.REPORTING_AUTH_DESIG    AS REPORTING_AUTH_DESIG, " +
			"    a.REPORT_DATE             AS REPORT_DATE, " +
			"    a.REMARKS                 AS REMARKS " +
			"  FROM HRM_LEAVE_EMP_ABSCOND_MST a, " +
			"    COM_MST_OFFICES b " +
			"  WHERE a.EMPLOYEE_ID         = ? " +
			"  AND a.ABSCOND_REPORT_ID     =? " +
			"  AND a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID " +
			"  )aa " +
			"LEFT OUTER JOIN " +
			"  (SELECT ABSCOND_REPORT_ID, " +
			"    EMPLOYEE_ID                            AS details_emp_id, " +
			"    TO_CHAR(DUTY_JOINED_DATE,'dd/mm/yyyy') AS DUTY_JOINED_DATE, " +
			"    JOIN_SESSION, " +
			"    NO_OF_DAYS_TREAT_DUTY, " +
			"    TO_CHAR(DUTY_DATE_FROM,'dd/mm/yyyy') AS DUTY_DATE_FROM, " +
			"    NO_OF_DAYS_TREAT_EL, " +
			"    TO_CHAR(EL_DATE_FROM,'dd/mm/yyyy') AS EL_DATE_FROM, " +
			"    NO_OF_DAYS_TREAT_EOLPA, " +
			"    TO_CHAR(EOLPA_DATE_FROM,'dd/mm/yyyy') AS EOLPA_DATE_FROM, " +
			"    NO_OF_DAYS_TREAT_LOP, " +
			"    TO_CHAR(LOP_DATE_FROM,'dd/mm/yyyy') AS LOP_DATE_FROM, " +
			"    REMARKS                             AS details_remark, " +
			"    APPR_AUTHORITY_NAME, " +
			"    APPR_AUTHORITY_DESIG " +
			"  FROM HRM_LEAVE_EMP_ABSCOND_CLOS " +
			"  )ddd " +
			"ON aa.ABSCOND_REPORT_ID=ddd.ABSCOND_REPORT_ID" ;

        	//sql="select a.ABSCOND_FROM_DATE as ABSCOND_FROM_DATE,a.LAST_WORKING_OFFICE_ID as LAST_WORKING_OFFICE_ID,b.OFFICE_NAME as OFFICE_NAME,a.REPORTING_AUTH_NAME as REPORTING_AUTH_NAME,a.REPORTING_AUTH_DESIG as REPORTING_AUTH_DESIG,a.REPORT_DATE as REPORT_DATE,a.REMARKS as REMARKS from HRM_LEAVE_EMP_ABSCOND_MST a,COM_MST_OFFICES b where a.EMPLOYEE_ID=? and a.ABSCOND_REPORT_ID=? and a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID";
        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, employeeId);
        	preparedStatement.setInt(2, abscondReportId);
        	results3 = preparedStatement.executeQuery();        	
        	xml="";
        	xml+="<response><command>absconddetail</command>";
        	if(results3.next()){
        		Date date = (Date) sdfInput.parse(results3.getString("ABSCOND_FROM_DATE"));
        		Date date1 = (Date) sdfInput.parse(results3.getString("REPORT_DATE"));        		
        		xml+="<flag>exist</flag>"
        			+"<ABSCOND_FROM_DATE>"+sdfOutput.format(date)+"</ABSCOND_FROM_DATE>"
        			+"<OFFICE_NAME>"+results3.getString("OFFICE_NAME")+"</OFFICE_NAME>"
        			+"<LAST_WORKING_OFFICE_ID>"+results3.getInt("LAST_WORKING_OFFICE_ID")+"</LAST_WORKING_OFFICE_ID>"
        			+"<REPORTING_AUTH_NAME>"+results3.getString("REPORTING_AUTH_NAME")+"</REPORTING_AUTH_NAME>"
        			+"<REPORTING_AUTH_DESIG>"+results3.getString("REPORTING_AUTH_DESIG")+"</REPORTING_AUTH_DESIG>"
        			+"<REPORT_DATE>"+sdfOutput.format(date1)+"</REPORT_DATE>"
        			+"<details_emp_id>"+results3.getString("details_emp_id")+"</details_emp_id>"
        			+"<DUTY_JOINED_DATE>"+results3.getString("DUTY_JOINED_DATE")+"</DUTY_JOINED_DATE>"
        			+"<JOIN_SESSION>"+results3.getString("JOIN_SESSION")+"</JOIN_SESSION>"
        			+"<NO_OF_DAYS_TREAT_DUTY>"+results3.getString("NO_OF_DAYS_TREAT_DUTY")+"</NO_OF_DAYS_TREAT_DUTY>"
        			+"<DUTY_DATE_FROM>"+results3.getString("DUTY_DATE_FROM")+"</DUTY_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_EL>"+results3.getString("NO_OF_DAYS_TREAT_EL")+"</NO_OF_DAYS_TREAT_EL>"
        			+"<EL_DATE_FROM>"+results3.getString("EL_DATE_FROM")+"</EL_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_EOLPA>"+results3.getString("NO_OF_DAYS_TREAT_EOLPA")+"</NO_OF_DAYS_TREAT_EOLPA>"
        			+"<EOLPA_DATE_FROM>"+results3.getString("EOLPA_DATE_FROM")+"</EOLPA_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_LOP>"+results3.getString("NO_OF_DAYS_TREAT_LOP")+"</NO_OF_DAYS_TREAT_LOP>"
        			+"<LOP_DATE_FROM>"+results3.getString("LOP_DATE_FROM")+"</LOP_DATE_FROM>"
        			+"<details_remark>"+results3.getString("details_remark")+"</details_remark>"
        			+"<APPR_AUTHORITY_NAME>"+results3.getString("APPR_AUTHORITY_NAME")+"</APPR_AUTHORITY_NAME>"
        			+"<APPR_AUTHORITY_DESIG>"+results3.getString("APPR_AUTHORITY_DESIG")+"</APPR_AUTHORITY_DESIG>"
        			+"<REMARKS>"+results3.getString("REMARKS")+"</REMARKS>";
        	}else{
        		xml+="<flag>fail</flag>";
        	}
        	xml+="</response>";
        }else if(strCommand.equalsIgnoreCase("Addreport")){
        	int row = 0;
        	CommonModel common = new CommonModel();
        	int employeeId = Integer.parseInt(request.getParameter("empId"));        	
        	java.sql.Date absentDate = common.date_convertion(request.getParameter("absent_date"));       	        	
        	int reportId = Integer.parseInt(request.getParameter("rep_id"));
        	java.sql.Date dutyReportDate = common.date_convertion(request.getParameter("duty_rep_date"));
        	java.sql.Date absentTo = common.date_convertion(request.getParameter("absentTo"));
        	String joinSession = request.getParameter("joinSession");
        	int daysDuty = Integer.parseInt(request.getParameter("days_duty"));
        	java.sql.Date dutyDateFrom = common.date_convertion(request.getParameter("duty_date_from"));
        	int eldays = Integer.parseInt(request.getParameter("el_days"));
        	java.sql.Date elDateFrom = common.date_convertion(request.getParameter("el_date_from"));
        	int eolpaDays = Integer.parseInt(request.getParameter("eolpa_days"));
        	java.sql.Date eolpaDateFrom = common.date_convertion(request.getParameter("eolpa_date_from"));
        	int lopDays = Integer.parseInt(request.getParameter("lop_days"));
        	java.sql.Date lopDateFrom = common.date_convertion(request.getParameter("lop_date_from"));
        	String closRemarks = request.getParameter("clos_remarks");
        	String app_auth = request.getParameter("app_auth");
        	String app_desig = request.getParameter("app_desig");
        	xml="";
        	sql="insert into HRM_LEAVE_EMP_ABSCOND_CLOS(ABSCOND_REPORT_ID,EMPLOYEE_ID,ABSCOND_FROM_DATE,ABSCOND_TO_DATE,DUTY_JOINED_DATE,JOIN_SESSION,NO_OF_DAYS_TREAT_DUTY,DUTY_DATE_FROM,NO_OF_DAYS_TREAT_EL,EL_DATE_FROM,NO_OF_DAYS_TREAT_EOLPA,EOLPA_DATE_FROM,NO_OF_DAYS_TREAT_LOP,LOP_DATE_FROM,REMARKS,APPR_AUTHORITY_NAME,APPR_AUTHORITY_DESIG,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR')";        	
        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, reportId);
        	preparedStatement.setInt(2, employeeId);
        	preparedStatement.setDate(3, absentDate);
        	preparedStatement.setDate(4, absentTo);
        	preparedStatement.setDate(5, dutyReportDate);
        	preparedStatement.setString(6, joinSession);
        	preparedStatement.setInt(7, daysDuty);
        	preparedStatement.setDate(8, dutyDateFrom);
        	preparedStatement.setInt(9, eldays);
        	preparedStatement.setDate(10, elDateFrom);
        	preparedStatement.setInt(11, eolpaDays);
        	preparedStatement.setDate(12, eolpaDateFrom);
        	preparedStatement.setInt(13, lopDays);
        	preparedStatement.setDate(14, lopDateFrom);
        	preparedStatement.setString(15, closRemarks);
        	preparedStatement.setString(16, app_auth);
        	preparedStatement.setString(17, app_desig);
        	preparedStatement.setString(18, userid);
        	row = preparedStatement.executeUpdate();
        	if(row == 0){
        		xml+="<response><command>Addreport</command>"
        			+"<flag>fail</flag></response>";
        	}else{        		
        		xml+="<response><command>Addreport</command>"
        			+"<flag>success</flag></response>";
        	}
        }else if(strCommand.equalsIgnoreCase("listabscond")){
        	int employeeId = Integer.parseInt(request.getParameter("empId"));        	
        	int abscondReportId = Integer.parseInt(request.getParameter("abscondReportId"));
        	SimpleDateFormat sdfInput =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");        	
			//sql="select a.ABSCOND_FROM_DATE as ABSCOND_FROM_DATE,a.LAST_WORKING_OFFICE_ID as LAST_WORKING_OFFICE_ID,b.OFFICE_NAME as OFFICE_NAME,a.REPORTING_AUTH_NAME as REPORTING_AUTH_NAME,a.REPORTING_AUTH_DESIG as REPORTING_AUTH_DESIG,a.REPORT_DATE as REPORT_DATE,a.REMARKS as REMARKS,c.ABSCOND_FROM_DATE as ABSCOND_FROM_DATE,c.DUTY_JOINED_DATE as DUTY_JOINED_DATE,c.JOIN_SESSION as JOIN_SESSION,c.NO_OF_DAYS_TREAT_DUTY as NO_OF_DAYS_TREAT_DUTY,c.DUTY_DATE_FROM as DUTY_DATE_FROM,c.NO_OF_DAYS_TREAT_EL,EL_DATE_FROM as NO_OF_DAYS_TREAT_EL,EL_DATE_FROM,c.NO_OF_DAYS_TREAT_EOLPA as NO_OF_DAYS_TREAT_EOLPA,c.EOLPA_DATE_FROM as EOLPA_DATE_FROM,c.NO_OF_DAYS_TREAT_LOP as NO_OF_DAYS_TREAT_LOP,c.LOP_DATE_FROM as LOP_DATE_FROM,c.REMARKS as REMARKS,c.APPR_AUTHORITY_NAME as APPR_AUTHORITY_NAME,c.APPR_AUTHORITY_DESIG as APPR_AUTHORITY_DESIG,c.PROCESS_FLOW_ID as PROCESS_FLOW_ID from HRM_LEAVE_EMP_ABSCOND_MST a,HRM_LEAVE_EMP_ABSCOND_CLOS c,COM_MST_OFFICES b where a.EMPLOYEE_ID='9315' and a.ABSCOND_REPORT_ID='11' and a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID and a.employee_id=c.employee_id and a.abscond_report_id=c.abscond_report_id and c.process_flow_id<>'FR'";
			//sql="select a.ABSCOND_FROM_DATE as ABSCOND_FROM_DATE,a.LAST_WORKING_OFFICE_ID as LAST_WORKING_OFFICE_ID,b.OFFICE_NAME as OFFICE_NAME,a.REPORTING_AUTH_NAME as REPORTING_AUTH_NAME,a.REPORTING_AUTH_DESIG as REPORTING_AUTH_DESIG,a.REPORT_DATE as REPORT_DATE,a.REMARKS as REMARKS,c.DUTY_JOINED_DATE as DUTY_JOINED_DATE,c.JOIN_SESSION as JOIN_SESSION,c.NO_OF_DAYS_TREAT_DUTY as NO_OF_DAYS_TREAT_DUTY,c.DUTY_DATE_FROM as DUTY_DATE_FROM,c.NO_OF_DAYS_TREAT_EL as NO_OF_DAYS_TREAT_EL,c.EL_DATE_FROM as EL_DATE_FROM,c.NO_OF_DAYS_TREAT_EOLPA as NO_OF_DAYS_TREAT_EOLPA,c.EOLPA_DATE_FROM as EOLPA_DATE_FROM,c.NO_OF_DAYS_TREAT_LOP as NO_OF_DAYS_TREAT_LOP,c.LOP_DATE_FROM as LOP_DATE_FROM,c.REMARKS as CREMARKS,c.APPR_AUTHORITY_NAME as APPR_AUTHORITY_NAME,c.APPR_AUTHORITY_DESIG as APPR_AUTHORITY_DESIG from HRM_LEAVE_EMP_ABSCOND_MST a,HRM_LEAVE_EMP_ABSCOND_CLOS c,COM_MST_OFFICES b where a.EMPLOYEE_ID=? and a.ABSCOND_REPORT_ID=? and a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID and a.employee_id=c.employee_id and a.abscond_report_id=c.abscond_report_id and c.process_flow_id<>'FR'";
			sql="SELECT a.ABSCOND_FROM_DATE AS ABSCOND_FROM_DATE, " +
			"  a.LAST_WORKING_OFFICE_ID AS LAST_WORKING_OFFICE_ID, " +
			"  b.OFFICE_NAME            AS OFFICE_NAME, " +
			"  a.REPORTING_AUTH_NAME    AS REPORTING_AUTH_NAME, " +
			"  a.REPORTING_AUTH_DESIG   AS REPORTING_AUTH_DESIG, " +
			"  a.REPORT_DATE            AS REPORT_DATE, " +
			"  a.REMARKS                AS REMARKS, " +
			"  c.DUTY_JOINED_DATE       AS DUTY_JOINED_DATE, " +
			"  c.JOIN_SESSION           AS JOIN_SESSION, " +
			"  c.NO_OF_DAYS_TREAT_DUTY  AS NO_OF_DAYS_TREAT_DUTY, " +
			"  c.DUTY_DATE_FROM         AS DUTY_DATE_FROM, " +
			"  c.NO_OF_DAYS_TREAT_EL    AS NO_OF_DAYS_TREAT_EL, " +
			"  c.EL_DATE_FROM           AS EL_DATE_FROM, " +
			"  c.NO_OF_DAYS_TREAT_EOLPA AS NO_OF_DAYS_TREAT_EOLPA, " +
			"  c.EOLPA_DATE_FROM        AS EOLPA_DATE_FROM, " +
			"  c.NO_OF_DAYS_TREAT_LOP   AS NO_OF_DAYS_TREAT_LOP, " +
			"  c.LOP_DATE_FROM          AS LOP_DATE_FROM, " +
			"  c.REMARKS                AS CREMARKS, " +
			"  c.APPR_AUTHORITY_NAME    AS APPR_AUTHORITY_NAME, " +
			"  c.APPR_AUTHORITY_DESIG   AS APPR_AUTHORITY_DESIG, " +
			"  c.process_flow_id        AS process_flow_id_details " +
			"FROM HRM_LEAVE_EMP_ABSCOND_MST a, " +
			"  HRM_LEAVE_EMP_ABSCOND_CLOS c, " +
			"  COM_MST_OFFICES b " +
			"WHERE a.EMPLOYEE_ID         =? " +
			"AND a.ABSCOND_REPORT_ID     =? " +
			"AND a.LAST_WORKING_OFFICE_ID=b.OFFICE_ID " +
			"AND a.employee_id           =c.employee_id " +
			"AND a.abscond_report_id     =c.abscond_report_id";

        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, employeeId);
        	preparedStatement.setInt(2, abscondReportId);
        	results3 = preparedStatement.executeQuery();        	
        	xml="";
        	xml+="<response><command>updatelist</command>";
        	if(results3.next()){
        		Date date = (Date) sdfInput.parse(results3.getString("ABSCOND_FROM_DATE"));
        		Date date1 = (Date) sdfInput.parse(results3.getString("REPORT_DATE"));
        		Date date2 = (Date) sdfInput.parse(results3.getString("DUTY_JOINED_DATE"));
        		Date date3 = (Date) sdfInput.parse(results3.getString("DUTY_DATE_FROM"));
        		Date date4 = (Date) sdfInput.parse(results3.getString("EL_DATE_FROM"));
        		Date date5 = (Date) sdfInput.parse(results3.getString("EOLPA_DATE_FROM"));
        		Date date6 = (Date) sdfInput.parse(results3.getString("LOP_DATE_FROM"));
        		xml+="<flag>success</flag>"
        			+"<ABSCOND_FROM_DATE>"+sdfOutput.format(date)+"</ABSCOND_FROM_DATE>"
        			+"<OFFICE_NAME>"+results3.getString("OFFICE_NAME")+"</OFFICE_NAME>"
        			+"<LAST_WORKING_OFFICE_ID>"+results3.getInt("LAST_WORKING_OFFICE_ID")+"</LAST_WORKING_OFFICE_ID>"
        			+"<REPORTING_AUTH_NAME>"+results3.getString("REPORTING_AUTH_NAME")+"</REPORTING_AUTH_NAME>"
        			+"<REPORTING_AUTH_DESIG>"+results3.getString("REPORTING_AUTH_DESIG")+"</REPORTING_AUTH_DESIG>"
        			+"<REPORT_DATE>"+sdfOutput.format(date1)+"</REPORT_DATE>"
        			+"<REMARKS>"+results3.getString("REMARKS")+"</REMARKS>"
        			+"<DUTY_JOINED_DATE>"+sdfOutput.format(date2)+"</DUTY_JOINED_DATE>"
        			+"<JOIN_SESSION>"+results3.getString("JOIN_SESSION")+"</JOIN_SESSION>"
        			+"<NO_OF_DAYS_TREAT_DUTY>"+results3.getInt("NO_OF_DAYS_TREAT_DUTY")+"</NO_OF_DAYS_TREAT_DUTY>"
        			+"<DUTY_DATE_FROM>"+sdfOutput.format(date3)+"</DUTY_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_EL>"+results3.getInt("NO_OF_DAYS_TREAT_EL")+"</NO_OF_DAYS_TREAT_EL>"
        			+"<EL_DATE_FROM>"+sdfOutput.format(date4)+"</EL_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_EOLPA>"+results3.getInt("NO_OF_DAYS_TREAT_EOLPA")+"</NO_OF_DAYS_TREAT_EOLPA>"
        			+"<EOLPA_DATE_FROM>"+sdfOutput.format(date5)+"</EOLPA_DATE_FROM>"
        			+"<NO_OF_DAYS_TREAT_LOP>"+results3.getInt("NO_OF_DAYS_TREAT_LOP")+"</NO_OF_DAYS_TREAT_LOP>"
        			+"<LOP_DATE_FROM>"+sdfOutput.format(date6)+"</LOP_DATE_FROM>"
        			+"<CREMARKS>"+results3.getString("CREMARKS")+"</CREMARKS>"
        			+"<APPR_AUTHORITY_NAME>"+results3.getString("APPR_AUTHORITY_NAME")+"</APPR_AUTHORITY_NAME>"
        			+"<process_flow_id_details>"+results3.getString("process_flow_id_details")+"</process_flow_id_details>"
        			
        			+"<APPR_AUTHORITY_DESIG>"+results3.getString("APPR_AUTHORITY_DESIG")+"</APPR_AUTHORITY_DESIG>";;
        	}else{
        		xml+="<flag>fail</flag>";
        	}
        	xml+="</response>";
        	
        	
        }else if(strCommand.equalsIgnoreCase("Updateabscond")){
        	int row = 0;        	
        	CommonModel common = new CommonModel();
        	int employeeId = Integer.parseInt(request.getParameter("empId"));        	
        	java.sql.Date absentDate = common.date_convertion(request.getParameter("absent_date"));       	        	
        	int reportId = Integer.parseInt(request.getParameter("rep_id"));
        	java.sql.Date dutyReportDate = common.date_convertion(request.getParameter("duty_rep_date"));
        	java.sql.Date absentTo = common.date_convertion(request.getParameter("absentTo"));
        	String joinSession = request.getParameter("joinSession");
        	int daysDuty = Integer.parseInt(request.getParameter("days_duty"));
        	java.sql.Date dutyDateFrom = common.date_convertion(request.getParameter("duty_date_from"));
        	int eldays = Integer.parseInt(request.getParameter("el_days"));
        	java.sql.Date elDateFrom = common.date_convertion(request.getParameter("el_date_from"));
        	int eolpaDays = Integer.parseInt(request.getParameter("eolpa_days"));
        	java.sql.Date eolpaDateFrom = common.date_convertion(request.getParameter("eolpa_date_from"));
        	int lopDays = Integer.parseInt(request.getParameter("lop_days"));
        	java.sql.Date lopDateFrom = common.date_convertion(request.getParameter("lop_date_from"));
        	String closRemarks = request.getParameter("clos_remarks");
        	String app_auth = request.getParameter("app_auth");
        	String app_desig = request.getParameter("app_desig");
        	xml="";
        	sql="update HRM_LEAVE_EMP_ABSCOND_CLOS set ABSCOND_TO_DATE=?,DUTY_JOINED_DATE=?,JOIN_SESSION=?,NO_OF_DAYS_TREAT_DUTY=?,DUTY_DATE_FROM=?,NO_OF_DAYS_TREAT_EL=?,EL_DATE_FROM=?,NO_OF_DAYS_TREAT_EOLPA=?,EOLPA_DATE_FROM=?,NO_OF_DAYS_TREAT_LOP=?,LOP_DATE_FROM=?,REMARKS=?,APPR_AUTHORITY_NAME=?,APPR_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where ABSCOND_REPORT_ID=? and EMPLOYEE_ID=? and ABSCOND_FROM_DATE=?";        	
        	PreparedStatement preparedStatement = con.prepareStatement(sql);        	
        	preparedStatement.setDate(1, absentTo);
        	preparedStatement.setDate(2, dutyReportDate);
        	preparedStatement.setString(3, joinSession);
        	preparedStatement.setInt(4, daysDuty);
        	preparedStatement.setDate(5, dutyDateFrom);
        	preparedStatement.setInt(6, eldays);
        	preparedStatement.setDate(7, elDateFrom);
        	preparedStatement.setInt(8, eolpaDays);
        	preparedStatement.setDate(9, eolpaDateFrom);
        	preparedStatement.setInt(10, lopDays);
        	preparedStatement.setDate(11, lopDateFrom);
        	preparedStatement.setString(12, closRemarks);
        	preparedStatement.setString(13, app_auth);
        	preparedStatement.setString(14, app_desig);
        	preparedStatement.setString(15, userid);
        	preparedStatement.setInt(16, reportId);
        	preparedStatement.setInt(17, employeeId);
        	preparedStatement.setDate(18, absentDate);
        	row = preparedStatement.executeUpdate();
        	if(row == 0){
        		xml+="<response><command>Update</command>"
        			+"<flag>fail</flag></response>";
        	}else{        		
        		xml+="<response><command>Update</command>"
        			+"<flag>success</flag></response>";
        	}
        	
        }else if(strCommand.equalsIgnoreCase("deleteabscond")){
        	int employeeId = Integer.parseInt(request.getParameter("empId"));
        	int reportId = Integer.parseInt(request.getParameter("rep_id"));
        	int row = 0;
        	xml="";
        	sql="delete from HRM_LEAVE_EMP_ABSCOND_CLOS WHERE ABSCOND_REPORT_ID=? and EMPLOYEE_ID=?";
        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, reportId);
        	preparedStatement.setInt(2, employeeId);
        	row = preparedStatement.executeUpdate();
        	if(row == 0){
        		xml+="<response><command>delete</command>"
        			+"<flag>fail</flag></response>";
        	}else{        		
        		xml+="<response><command>delete</command>"
        			+"<flag>success</flag></response>";
        	}
        }else if(strCommand.equalsIgnoreCase("validateabscond")){
        	int row = 0;        	
        	CommonModel common = new CommonModel();
        	int employeeId = Integer.parseInt(request.getParameter("empId"));        	
        	java.sql.Date absentDate = common.date_convertion(request.getParameter("absent_date"));       	        	
        	int reportId = Integer.parseInt(request.getParameter("rep_id"));
        	java.sql.Date dutyReportDate = common.date_convertion(request.getParameter("duty_rep_date"));
        	java.sql.Date absentTo = common.date_convertion(request.getParameter("absentTo"));
        	String joinSession = request.getParameter("joinSession");
        	int daysDuty = Integer.parseInt(request.getParameter("days_duty"));
        	java.sql.Date dutyDateFrom = common.date_convertion(request.getParameter("duty_date_from"));
        	int eldays = Integer.parseInt(request.getParameter("el_days"));
        	java.sql.Date elDateFrom = common.date_convertion(request.getParameter("el_date_from"));
        	int eolpaDays = Integer.parseInt(request.getParameter("eolpa_days"));
        	java.sql.Date eolpaDateFrom = common.date_convertion(request.getParameter("eolpa_date_from"));
        	int lopDays = Integer.parseInt(request.getParameter("lop_days"));
        	java.sql.Date lopDateFrom = common.date_convertion(request.getParameter("lop_date_from"));
        	String closRemarks = request.getParameter("clos_remarks");
        	String app_auth = request.getParameter("app_auth");
        	String app_desig = request.getParameter("app_desig");
        	//int row = 0;
        	System.out.println("Test employeeId "+employeeId+"reportId "+reportId);
        	boolean isValid = false;
        	xml="";
        	sql="select PROCESS_FLOW_ID from HRM_LEAVE_EMP_ABSCOND_CLOS where ABSCOND_REPORT_ID=? and EMPLOYEE_ID=? and PROCESS_FLOW_ID='FR'";
        	PreparedStatement preparedStatement = con.prepareStatement(sql);
        	preparedStatement.setInt(1, reportId);
        	preparedStatement.setInt(2, employeeId);
        	results3 = preparedStatement.executeQuery();        	
        	if(results3.next()){
        		isValid = true;        		        			
        	}else{
        		xml="";
            	sql="update HRM_LEAVE_EMP_ABSCOND_CLOS set ABSCOND_TO_DATE=?,DUTY_JOINED_DATE=?,JOIN_SESSION=?,NO_OF_DAYS_TREAT_DUTY=?,DUTY_DATE_FROM=?,NO_OF_DAYS_TREAT_EL=?,EL_DATE_FROM=?,NO_OF_DAYS_TREAT_EOLPA=?,EOLPA_DATE_FROM=?,NO_OF_DAYS_TREAT_LOP=?,LOP_DATE_FROM=?,REMARKS=?,APPR_AUTHORITY_NAME=?,APPR_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where ABSCOND_REPORT_ID=? and EMPLOYEE_ID=? and ABSCOND_FROM_DATE=?";        	
            	PreparedStatement preparedSt = con.prepareStatement(sql);        	
            	preparedSt.setDate(1, absentTo);
            	preparedSt.setDate(2, dutyReportDate);
            	preparedSt.setString(3, joinSession);
            	preparedSt.setInt(4, daysDuty);
            	preparedSt.setDate(5, dutyDateFrom);
            	preparedSt.setInt(6, eldays);
            	preparedSt.setDate(7, elDateFrom);
            	preparedSt.setInt(8, eolpaDays);
            	preparedSt.setDate(9, eolpaDateFrom);
            	preparedSt.setInt(10, lopDays);
            	preparedSt.setDate(11, lopDateFrom);
            	preparedSt.setString(12, closRemarks);
            	preparedSt.setString(13, app_auth);
            	preparedSt.setString(14, app_desig);
            	preparedSt.setString(15, userid);
            	preparedSt.setInt(16, reportId);
            	preparedSt.setInt(17, employeeId);
            	preparedSt.setDate(18, absentDate);
            	row = preparedSt.executeUpdate();
	        	if(row == 0){
	        		xml+="<response><command>validate</command>"
	        			+"<flag>fail</flag></response>";	        			
	        	}else{        		
	        		xml+="<response><command>validate</command>"
	        			+"<flag>success</flag></response>";	        			
	        	}	        	
        	}
        	if(isValid){
        		xml+="<response><command>alreadyvalidate</command>"
        			+"<flag>success</flag></response>";
        	}
        }
        	
			    }
			    catch(Exception e)
			    {			    	
			    	 xml=xml+"<response><flag>failure</flag></response>"; 
			    	 System.out.println("Exception finally"+e);
			    }
			    System.out.println(xml);
			    out.print(xml);
    }    
    
}