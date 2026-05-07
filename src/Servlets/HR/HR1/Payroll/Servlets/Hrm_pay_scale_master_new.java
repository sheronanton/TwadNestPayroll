package Servlets.HR.HR1.Payroll.Servlets;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

public class Hrm_pay_scale_master_new extends HttpServlet {
    
   
    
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
    }
    catch(Exception e) {
        System.out.println("Exception in connection..."+e);
    }
     ResultSet rs=null;
     PreparedStatement ps=null;
    PrintWriter out = response.getWriter();
    HttpSession session=request.getSession(false);
    //HttpSession session = request.getSession(false);
	
	//System.out.println("command :" + command);
	String updatedby = (String) session.getAttribute("UserId");
	 DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
     java.util.Date date= new java.util.Date();
     String dateString= dateFormat.format(date);
		
		
		java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
			
				e1.printStackTrace();
			}
    /*try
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
*/
    
                      
         response.setContentType("text/xml");
         response.setHeader("Cache-Control","no-cache");
        
         String xml="";
         String strCommand="";
         int sgroup=0;
         try {
             strCommand=request.getParameter("Command");
             System.out.println("assign....."+strCommand);
             sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
         }
         
         catch(Exception e) {
             System.out.println("Exception in assigning..."+e);
         }
         
         
         if(strCommand.equalsIgnoreCase("SGroup")) {
             xml="<response><command>SGroup</command>";
              try
             {
            	 int ss=Integer.parseInt(request.getParameter("cmbsgroup"));
             System.out.println("sgroup::"+ss);
         ps=con.prepareStatement("select DESIGNATION_ID,DESIGNATION from HRM_MST_DESIGNATIONS  where SERVICE_GROUP_ID=? order by DESIGNATION" );
         ps.setInt(1,ss);
         rs=ps.executeQuery();
         int count=0;
             xml=xml+"<flag>success</flag>";
         while(rs.next())           {
         
            xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
            count++;
         }
         System.out.println("count::"+count);
             if(count==0)
                 xml="<response><flag>failure</flag>";
            else 
                xml=xml+"<flag>success</flag>";
         
         }
                    
         catch(Exception e) {
         
             System.out.println("catch........"+e);
            xml="<response><flag>failure</flag>";
         }
             
         xml=xml+"</response>";    
         
    
     }
     if(strCommand.equalsIgnoreCase("getCadreId"))
     {
    	 xml="<response><command>getCadreId</command>";
         try
        {
        	System.out.println("insicdde get details");
        	 sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
        	 int desig_id=Integer.parseInt(request.getParameter("desig_id"));
       
    ps=con.prepareStatement("select CADRE_ID from HRM_MST_DESIGNATIONS  where SERVICE_GROUP_ID=? and DESIGNATION_ID=? order by DESIGNATION" );
    ps.setInt(1,sgroup);
    ps.setInt(2,desig_id);
    rs=ps.executeQuery();
    int count=0;
        xml=xml+"<flag>success</flag>";
    while(rs.next())           {
    
       xml=xml+"<option><id>"+rs.getInt("CADRE_ID")+"</id></option>";
       count++;
    }
    System.out.println("count::"+count);
        if(count==0)
            xml="<response><flag>failure</flag>";
       else 
           xml=xml+"<flag>success</flag>";
    
    }
               
    catch(Exception e) {
    
        System.out.println("catch........"+e);
       xml="<response><flag>failure</flag>";
    }
        
    xml=xml+"</response>";    
     }
     if(strCommand.equalsIgnoreCase("grade"))
     {


			
			String band=request.getParameter("new_payband");
			xml="";
			xml = "<response><command>grade</command>";
			int cnt=0;
			try
			{


			 ps=con.prepareStatement("select GRADEPAY_CODE,GRADEPAY from HRM_PAY_GRADEPAY_MST where PAY_BAND_CODE=? order by GRADEPAY ");
			 ps.setString(1, band);														
	         rs=ps.executeQuery();
			 while(rs.next())
			   {
				 xml=xml+"<grade><GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
				 xml=xml+"<GRADEPAY>"+rs.getInt("GRADEPAY")+"</GRADEPAY></grade>";
				 cnt++;
			    }
												

			  if(cnt>0)
			     xml=xml+"<flag>success</flag>";
				 else
				 xml=xml+"<flag>failure</flag>";
										
				 xml=xml+"</response>";
									
			 }
			 catch(Exception e)
			 {
				System.out.println("ERROR: "+e);
			 }
		
		
     }
    if(strCommand.equalsIgnoreCase("SGroup1")) 
    {
        xml="<response>";
       try
          {
             System.out.println("sgroup::"+sgroup);
             ps=con.prepareStatement("select DESIGNATION_ID,DESIGNATION from HRM_MST_DESIGNATIONS  where SERVICE_GROUP_ID=? order by DESIGNATION" );
             ps.setInt(1,sgroup);
             rs=ps.executeQuery();
             int count=0;
             xml=xml+"<flag>success</flag>";
             while(rs.next())         
             {
    
               xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
               count++;
             }
              System.out.println("count::"+count);
         if(count==0)
              xml="<response><flag>failure</flag>";
         else 
             xml=xml+"<flag>success</flag>";
    
    }
               
    catch(Exception e) {
    
        System.out.println("catch........"+e);
        xml="<response><flag>failure</flag>";
    }
        
    xml=xml+"</response>";    
    
    
    }
    else if(strCommand.equalsIgnoreCase("Add"))
    {

		xml="<response><command>ADD</command>";
		int desig_id=Integer.parseInt(request.getParameter("desig_id"));
		//String cadre_id=request.getParameter("cadre_id");
		String new_payband=request.getParameter("new_payband");
		String new_gpay=request.getParameter("new_gpay");
		String Remarks=request.getParameter("Remarks");
		String grade=request.getParameter("grade");
		try
		{
		String sql="DELETE " +
		"FROM HRM_PAY_NEW_SCALES_MST " +
		"WHERE DESIGNATION_ID=?" +
		"AND GRADE_ID        =?";
          ps=con.prepareStatement(sql);
          ps.setInt(1, desig_id);
          ps.setString(2, grade);
          ps.executeUpdate();
          
		 sql="INSERT " +
		"INTO HRM_PAY_NEW_SCALES_MST " +
		"  ( " +
		"    DESIGNATION_ID, " +
		"    GRADE_ID, " +
		"    PAY_BAND_ID, " +
		"    GRADE_PAY_ID, " +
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
		"    ? " +
		"  )";

		
		ps=con.prepareStatement(sql);
		ps.setInt(1,desig_id);
		ps.setString(2,grade);
		ps.setString(3,new_payband);
		ps.setString(4,new_gpay);
		ps.setString(5,Remarks);
		ps.setString(6,updatedby);
		ps.setTimestamp(7, ts);
		ps.setString(8,"CR");
		ps.executeUpdate();
		
		xml=xml+"<flag>SUCCESS</flag></response>";
		}
		catch(Exception e)
		{
			
		}
		
		
    }
    else if(strCommand.equalsIgnoreCase("updation"))
    {
    	xml="<response><command>updation</command>";
    	
    	
    	
    	int desig_id=Integer.parseInt(request.getParameter("desig_id"));
		//String cadre_id=request.getParameter("cadre_id");
    	String new_payband=request.getParameter("new_payband");
		String new_gpay=request.getParameter("new_gpay");
		String Remarks=request.getParameter("Remarks");
		String grade=request.getParameter("grade");
		
		System.out.println("inside new_payband-->"+new_payband);
		System.out.println("inside new_gpay-->"+new_gpay);
		System.out.println("inside desig_id-->"+desig_id);
		System.out.println("inside Remarks-->"+Remarks);
		System.out.println("inside grade-->"+grade);
		try
		{
			String sql="UPDATE HRM_PAY_NEW_SCALES_MST " +
			"SET   PAY_BAND_ID        = ?, " +
			"  GRADE_PAY_ID       = ?, " +
			"  REMARKS            =? " +
			"WHERE DESIGNATION_ID = ?" +
			"AND GRADE_ID         =?";
			ps=con.prepareStatement(sql);
			ps.setString(1, new_payband);
			ps.setString(2, new_gpay);
			ps.setString(3, Remarks);
			ps.setInt(4, desig_id);
			ps.setString(5, grade);
			ps.executeUpdate();
			
			 xml=xml+"<flag>SUCCESS</flag>";
		}
		catch(Exception e)
		{
			xml = xml + "<flag>failure</flag>";
			System.out.println("Exception is -->"+e);
			
		}
		xml = xml + "</response>";
    }
    else if(strCommand.equalsIgnoreCase("deletion"))
    {
    	xml="<response><command>deletion</command>";
		int desig_id=Integer.parseInt(request.getParameter("desig_id"));
		String grade=request.getParameter("grade");
	try
	{
		String sql="DELETE " +
		"FROM HRM_PAY_NEW_SCALES_MST " +
		"WHERE DESIGNATION_ID=?" +
		"AND GRADE_ID        =?";
          ps=con.prepareStatement(sql);
          ps.setInt(1, desig_id);
          ps.setString(2, grade);
          ps.executeUpdate();
          xml=xml+"<flag>SUCCESS</flag></response>";
	}
	catch(Exception e)
	{
		System.out.println("Exception"+e);
	}
    }
    else if(strCommand.equalsIgnoreCase("GetDetails"))
    {
    	xml="<response><command>GetDetails</command>";
		//int desig_id=Integer.parseInt(request.getParameter("desig_id"));
		//String cadre_id=request.getParameter("cadre_id");
		System.out.println("desig_id is====>");
		try
		{
			String sql="SELECT * " +
			"FROM " +
			"  (SELECT PAY_BAND_ID, " +
			"    GRADE_ID, " +
			"    DESIGNATION_ID, " +
			"    GRADE_PAY_ID, " +
			"    REMARKS " +
			"  FROM HRM_PAY_NEW_SCALES_MST " +
			"  )mst " +
			"LEFT OUTER JOIN " +
			"  (SELECT DESIGNATION_ID, " +
			"    DESIGNATION, " +
			"    SERVICE_GROUP_ID " +
			"  FROM HRM_MST_DESIGNATIONS " +
			"  )sub " +
			"ON sub.DESIGNATION_ID=mst.DESIGNATION_ID " +
			"JOIN " +
			"  (SELECT GRADEPAY,GRADEPAY_CODE FROM hrm_pay_gradepay_mst " +
			"  )GG " +
			"ON GG.GRADEPAY_CODE=mst.GRADE_PAY_ID " +
			"JOIN " +
			"  (SELECT PAY_BAND_CODE, " +
			"    START_BASIC " +
			"    || '-' " +
			"    || END_BASIC AS PAY " +
			"  FROM HRM_PAY_BAND_MST " +
			"  )PP " +
			"ON PP.PAY_BAND_CODE=mst.PAY_BAND_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT SERVICE_GROUP_ID,SERVICE_GROUP_NAME FROM HRM_MST_SERVICE_GROUP " +
			"  )sg " +
			"ON sg.SERVICE_GROUP_ID=sub.SERVICE_GROUP_ID";
		
           ps=con.prepareStatement(sql);
           rs=ps.executeQuery();
           while(rs.next())
           {

				xml=xml+"<count><PAY_BAND_ID>"+rs.getString("PAY_BAND_ID")+"</PAY_BAND_ID>";
				xml=xml+"<PAY_BAND_CODE>"+rs.getString("PAY_BAND_CODE")+"</PAY_BAND_CODE>";
				xml=xml+"<PAY>"+rs.getString("PAY")+"</PAY>";
				xml=xml+"<GRADE_PAY_ID>"+rs.getInt("GRADEPAY")+"</GRADE_PAY_ID>";
				xml=xml+"<GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
				xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				xml=xml+"<SERVICE_GROUP_NAME>"+rs.getString("SERVICE_GROUP_ID")+"</SERVICE_GROUP_NAME>";
				xml=xml+"<DESIGNATION_ID>"+rs.getString("DESIGNATION_ID")+"</DESIGNATION_ID>";
				xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"<GRADE_ID>"+rs.getString("GRADE_ID")+"</GRADE_ID></count>";
           }
           xml=xml+"<flag>SUCCESS</flag></response>";
		}
		catch(Exception e)
		{
			System.out.println("Sql error is--->"+e);
		}
    	
    }
     else    if(strCommand.equalsIgnoreCase("Emp")) 
     {
             xml="<response>";
            
              try
             {
                System.out.println("sgroup::"+sgroup);
                String empname=request.getParameter("txtEmpName").trim();
                String strgroup=request.getParameter("cmbsgroup").trim();
               String strdes=request.getParameter("cmbdes").trim();
             int count=0;
             int group=0,des=0;
             System.out.println("empname::"+empname.length());
             System.out.println("cmbsgroup::"+strgroup);
             System.out.println("strdes::"+strdes);
             group=Integer.parseInt(strgroup);
             des=Integer.parseInt(strdes);
             System.out.println("Group integer:"+group);
             System.out.println("Designation interger:"+des);
               if((empname!=null && empname.length()!=0) && group!=0 && des!=0)
               {
                System.out.println("block1");
                    //group=Integer.parseInt(strgroup);
                    //des=Integer.parseInt(strdes);
                   /* String sql="select HRM_MST_EMPLOYEES.EMPLOYEE_ID,HRM_MST_EMPLOYEES.EMPLOYEE_NAME,HRM_MST_DESIGNATIONS.DESIGNATION,HRM_MST_EMPLOYEES.DATE_OF_BIRTH,HRM_MST_EMPLOYEES.GPF_NO ";
                    sql=sql+" from HRM_MST_EMPLOYEES, HRM_MST_DESIGNATIONS, HRM_MST_SERVICE_GROUP, HRM_EMP_CURRENT_POSTING ";
                    sql=sql+" where HRM_MST_DESIGNATIONS.SERVICE_GROUP_ID=HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID and ";
                    sql=sql+" HRM_EMP_CURRENT_POSTING.DESIGNATION_ID=HRM_MST_DESIGNATIONS.DESIGNATION_ID and ";
                    sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_ID=HRM_EMP_CURRENT_POSTING.EMPLOYEE_ID";
                    */
                   String sql="select HRM_MST_EMPLOYEES.EMPLOYEE_ID,HRM_MST_EMPLOYEES.EMPLOYEE_NAME,HRM_MST_EMPLOYEES.EMPLOYEE_INITIAL,HRM_MST_DESIGNATIONS.DESIGNATION,HRM_MST_EMPLOYEES.DATE_OF_BIRTH,HRM_MST_EMPLOYEES.GPF_NO ";
                   sql=sql+" from HRM_MST_EMPLOYEES, HRM_MST_DESIGNATIONS, HRM_MST_SERVICE_GROUP, HRM_EMP_CURRENT_POSTING ";
                   sql=sql+" where HRM_MST_DESIGNATIONS.SERVICE_GROUP_ID=HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID and ";
                   sql=sql+" HRM_EMP_CURRENT_POSTING.DESIGNATION_ID=HRM_MST_DESIGNATIONS.DESIGNATION_ID and ";
                   sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_ID=HRM_EMP_CURRENT_POSTING.EMPLOYEE_ID and ";
                   sql=sql+"  HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID=? and ";
                   sql=sql+"  HRM_MST_DESIGNATIONS.DESIGNATION_ID =? and " ;
                   sql=sql+" upper(HRM_MST_EMPLOYEES.EMPLOYEE_NAME) like ? order by EMPLOYEE_NAME";  
                   
                   
                         ps=con.prepareStatement(sql);
                         ps.setInt(1,group);
                         ps.setInt(2,des);
                         ps.setString(3,(empname+"%").toUpperCase());
                         rs=ps.executeQuery();
                         
                             xml=xml+"<flag>success</flag>";
                         while(rs.next())           
                         {
                         
                           // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                           xml=xml+"<employee>";
                           xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                           xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                           xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                           xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                             if(rs.getDate("DATE_OF_BIRTH")!=null)
                             {
                               String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                                String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                                 xml=xml+"<dob>" +od+"</dob>";
                             }
                             else
                             {
                               xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>";
                             }
                           xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                           xml=xml+"</employee>";
                            
                            count++;
                         }
               }
               else     if((empname==null || empname.length()==0) && group!=0 && des!=0)
               {
                   System.out.println("block2");
                   // group=Integer.parseInt(strgroup);
                   // des=Integer.parseInt(strdes);
                 
                   String sql="select HRM_MST_EMPLOYEES.EMPLOYEE_ID,HRM_MST_EMPLOYEES.EMPLOYEE_NAME,HRM_MST_EMPLOYEES.EMPLOYEE_INITIAL,HRM_MST_DESIGNATIONS.DESIGNATION,HRM_MST_EMPLOYEES.DATE_OF_BIRTH,HRM_MST_EMPLOYEES.GPF_NO ";
                   sql=sql+" from HRM_MST_EMPLOYEES, HRM_MST_DESIGNATIONS, HRM_MST_SERVICE_GROUP, HRM_EMP_CURRENT_POSTING ";
                   sql=sql+" where HRM_MST_DESIGNATIONS.SERVICE_GROUP_ID=HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID and ";
                   sql=sql+" HRM_EMP_CURRENT_POSTING.DESIGNATION_ID=HRM_MST_DESIGNATIONS.DESIGNATION_ID and ";
                   sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_ID=HRM_EMP_CURRENT_POSTING.EMPLOYEE_ID and ";
                   sql=sql+"  HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID=? and ";
                   sql=sql+"  HRM_MST_DESIGNATIONS.DESIGNATION_ID =?   order by EMPLOYEE_NAME" ;
                   //sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_NAME like ?";  
                   System.out.println("here is ok1");
                     ps=con.prepareStatement(sql);
                         ps.setInt(1,group);
                         ps.setInt(2,des);
                         //ps.setString(3,(empname+"%").toUpperCase());
                         rs=ps.executeQuery();
                   System.out.println("here is ok2");
                             xml=xml+"<flag>success</flag>";
                         while(rs.next())           
                         {
                         
                           // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                           xml=xml+"<employee>";
                           xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                           xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                           xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                           xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                           if(rs.getDate("DATE_OF_BIRTH")!=null)
                           {
                             String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                              String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                               xml=xml+"<dob>" +od+"</dob>";
                           }
                           else
                           {
                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>";
                           }
                          
                           xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                           xml=xml+"</employee>";
                            
                            count++;
                         }
                   System.out.println("here is ok3");
               }
             else     if((empname==null || empname.length()==0) && group!=0 && des==0)
             {
                 System.out.println("block3");
                 // group=Integer.parseInt(strgroup);
                 // des=Integer.parseInt(strdes);
                
                 String sql="select HRM_MST_EMPLOYEES.EMPLOYEE_ID,HRM_MST_EMPLOYEES.EMPLOYEE_NAME,HRM_MST_EMPLOYEES.EMPLOYEE_INITIAL,HRM_MST_DESIGNATIONS.DESIGNATION,HRM_MST_EMPLOYEES.DATE_OF_BIRTH,HRM_MST_EMPLOYEES.GPF_NO ";
                 sql=sql+" from HRM_MST_EMPLOYEES, HRM_MST_DESIGNATIONS, HRM_MST_SERVICE_GROUP, HRM_EMP_CURRENT_POSTING ";
                 sql=sql+" where HRM_MST_DESIGNATIONS.SERVICE_GROUP_ID=HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID and ";
                 sql=sql+" HRM_EMP_CURRENT_POSTING.DESIGNATION_ID=HRM_MST_DESIGNATIONS.DESIGNATION_ID and ";
                 sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_ID=HRM_EMP_CURRENT_POSTING.EMPLOYEE_ID and ";
                 sql=sql+"  HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID=?  order by EMPLOYEE_NAME ";
                // sql=sql+"  HRM_MST_DESIGNATIONS.DESIGNATION_ID =?  " ;
                 //sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_NAME like ?";  
                 
                   ps=con.prepareStatement(sql);
                       ps.setInt(1,group);
                      // ps.setInt(2,des);
                      // ps.setString(3,(empname+"%").toUpperCase());
                       rs=ps.executeQuery();
                       
                           xml=xml+"<flag>success</flag>";
                       while(rs.next())           
                       {
                       
                         // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                         xml=xml+"<employee>";
                         xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                         xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                         xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                         xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                           if(rs.getDate("DATE_OF_BIRTH")!=null)
                           {
                             String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                              String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                               xml=xml+"<dob>" +od+"</dob>";
                           }
                           else
                           {
                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>";
                           }
                         xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                         xml=xml+"</employee>";
                          
                          count++;
                       }
             }
             else     if((empname!=null && empname.length()!=0) && group==0 && des==0)
             {
                 System.out.println("group4");
                 // group=Integer.parseInt(strgroup);
                 // des=Integer.parseInt(strdes);
                
                 String sql="select a.EMPLOYEE_ID,a.EMPLOYEE_NAME,a.EMPLOYEE_INITIAL, " + 
                 " b.DESIGNATION,a.DATE_OF_BIRTH,a.GPF_NO   from HRM_MST_EMPLOYEES a " + 
                 "left outer join  HRM_EMP_CURRENT_POSTING d on a.EMPLOYEE_ID=d.EMPLOYEE_ID " + 
                 " left outer join  HRM_MST_DESIGNATIONS b on d.DESIGNATION_ID=b.DESIGNATION_ID  " + 
                // " left outer join  HRM_MST_SERVICE_GROUP c on b.SERVICE_GROUP_ID=c.SERVICE_GROUP_ID  " + 
                 " where   upper(a.EMPLOYEE_NAME) like ?  order by EMPLOYEE_NAME";  
                   System.out.println(sql);
                   ps=con.prepareStatement(sql);
                      // ps.setInt(1,group);
                      // ps.setInt(2,des);
                      ps.setString(1,(empname+"%").toUpperCase());
                      System.out.println("empname:::::"+(empname+"%").toUpperCase());
                       rs=ps.executeQuery();
                     
                        xml=xml+"<flag>success</flag>";
                       while(rs.next())           
                       {
                       
                         // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                         xml=xml+"<employee>";
                         xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                         xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                         xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                         xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                         if( rs.getDate("DATE_OF_BIRTH")!=null)
                         {
                           String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                            String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                         xml=xml+"<dob>" +od+"</dob>";
                         }
                         else {
                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>"; 
                         }
                         xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                         xml=xml+"</employee>";
                           System.out.println("ok");
                          count++;
                       }
             }
             else     if((empname!=null && empname.length()!=0) && group!=0 && des==0)
             {
                 System.out.println("group4");
                 // group=Integer.parseInt(strgroup);
                  //des=Integer.parseInt(strdes);
                
                 String sql="select HRM_MST_EMPLOYEES.EMPLOYEE_ID,HRM_MST_EMPLOYEES.EMPLOYEE_NAME,HRM_MST_EMPLOYEES.EMPLOYEE_INITIAL,HRM_MST_DESIGNATIONS.DESIGNATION,HRM_MST_EMPLOYEES.DATE_OF_BIRTH,HRM_MST_EMPLOYEES.GPF_NO ";
                 sql=sql+" from HRM_MST_EMPLOYEES, HRM_MST_DESIGNATIONS, HRM_MST_SERVICE_GROUP, HRM_EMP_CURRENT_POSTING ";
                 sql=sql+" where HRM_MST_DESIGNATIONS.SERVICE_GROUP_ID=HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID and ";
                 sql=sql+" HRM_EMP_CURRENT_POSTING.DESIGNATION_ID=HRM_MST_DESIGNATIONS.DESIGNATION_ID and ";
                 sql=sql+" HRM_MST_EMPLOYEES.EMPLOYEE_ID=HRM_EMP_CURRENT_POSTING.EMPLOYEE_ID and ";
                 sql=sql+"  HRM_MST_SERVICE_GROUP.SERVICE_GROUP_ID=? and  ";
                 // sql=sql+"  HRM_MST_DESIGNATIONS.DESIGNATION_ID =?  " ;
                 sql=sql+" upper(HRM_MST_EMPLOYEES.EMPLOYEE_NAME) like ?  order by EMPLOYEE_NAME";  
                   System.out.println(sql);
                   ps=con.prepareStatement(sql);
                       ps.setInt(1,group);
                      // ps.setInt(2,des);
                      ps.setString(2,(empname+"%").toUpperCase());
                       rs=ps.executeQuery();
                     
                        xml=xml+"<flag>success</flag>";
                       while(rs.next())           
                       {
                       
                         // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                         xml=xml+"<employee>";
                         xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                         xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                         xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                         xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                           if(rs.getDate("DATE_OF_BIRTH")!=null)
                           {
                             String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                              String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                               xml=xml+"<dob>" +od+"</dob>";
                           }
                           else
                           {
                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>";
                           }
                         xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                         xml=xml+"</employee>";
                           System.out.println("ok");
                          count++;
                       }
             }
                 System.out.println("count::"+count);
                     if(count==0)
                         xml="<response><flag>failure</flag>";
                    
                 
         }
       
         catch(Exception e) {
         
             System.out.println("catch........"+e);
            // e.printStackTrace();
             
            xml="<response><flag>failure</flag>";
         }
             
         xml=xml+"</response>";    
         
    
     }
    else     if(strCommand.equalsIgnoreCase("GPF")) 
    {
        xml="<response>";
        System.out.println("group gpf");
        System.out.println("gpf no from request::"+request.getParameter("txtgpf"));
        int gpfno=Integer.parseInt(request.getParameter("txtgpf"));
        try
        {
                String sql="select a.EMPLOYEE_ID,a.EMPLOYEE_NAME,a.EMPLOYEE_INITIAL, " + 
                " b.DESIGNATION,a.DATE_OF_BIRTH,a.GPF_NO   from HRM_MST_EMPLOYEES a " + 
                "left outer join  HRM_EMP_CURRENT_POSTING d on a.EMPLOYEE_ID=d.EMPLOYEE_ID " + 
                " left outer join  HRM_MST_DESIGNATIONS b on d.DESIGNATION_ID=b.DESIGNATION_ID  " + 
                " left outer join  HRM_MST_SERVICE_GROUP c on b.SERVICE_GROUP_ID=c.SERVICE_GROUP_ID  " + 
                " where   a.GPF_NO = ?  order by EMPLOYEE_NAME";  
                  System.out.println(sql);
                  ps=con.prepareStatement(sql);
                      ps.setInt(1,gpfno);
                    
                     System.out.println("Gpf No:"+gpfno);
                      rs=ps.executeQuery();
                    
                       xml=xml+"<flag>success</flag>";
                     if(rs.next())           
                      {
                      
                        // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
                        xml=xml+"<employee>";
                        xml=xml+"<empid>"+rs.getInt("EMPLOYEE_ID")+"</empid>";
                        xml=xml+"<empname>" +rs.getString("EMPLOYEE_NAME")+"</empname>";
                        xml=xml+"<initial>" +rs.getString("EMPLOYEE_INITIAL")+"</initial>";
                        xml=xml+"<designation>" +rs.getString("DESIGNATION")+"</designation>";
                        if( rs.getDate("DATE_OF_BIRTH")!=null)
                        {
                          String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
                           String od=sd[2]+"/"+sd[1]+"/"+sd[0];
                        xml=xml+"<dob>" +od+"</dob>";
                        }
                        else {
                            xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>"; 
                        }
                        xml=xml+"<gpf>" +rs.getString("GPF_NO")+"</gpf>";
                        xml=xml+"</employee>";
                          System.out.println("ok");
                        
                      }
                      else  
                      {
                         xml="<response><flag>failure</flag>";
                      }
        }
        catch(Exception e) {
        
            System.out.println("catch........"+e);
           // e.printStackTrace();
            
           xml="<response><flag>failure</flag>";
        }
            
        xml=xml+"</response>";    
    }
    out.println(xml); 
    System.out.println(xml);       
}

}
