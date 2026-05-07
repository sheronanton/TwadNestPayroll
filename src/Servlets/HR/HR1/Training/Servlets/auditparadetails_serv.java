package Servlets.HR.HR1.Training.Servlets;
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
public class auditparadetails_serv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }

    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	Connection con = null;
         Statement statement=null;    
         int txtOffId, Audit_para_id, office_id_audited, txtEmployeeid,auto_no = 0,desg_name1;
         ResultSet results3=null,results=null,rs1=null;
 		 PreparedStatement ps=null, ps1=null,ps2=null,ps3=null;
         response.setContentType("text/xml");
         PrintWriter out=response.getWriter();   
         String cmd = "",sql = null; 
         String xml="";
         String office_id="";
         ResultSet result = null;
  		 String audit_cat, Audit_Name, para_type,desg_name, Slip_No, Para_Gist, Objection_Made, Voucher_Details, Scheme_Details, Remarks, Status_Para, emp_name,Para_No;
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
         System.out.println("aa");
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
		
		// CODE TO FETCH THE DESIGNATION ID
				 if(cmd.equalsIgnoreCase("load"))
		{
                      System.out.println("Getting values");
                      xml="<response><command>load</command>";
                  	desg_name = request.getParameter("desg_name");
                      System.out.println("DESIGNATION: " + desg_name);
                      try
                      {
                      ps3=con.prepareStatement("select DESIGNATION_ID from HRM_MST_DESIGNATIONS where DESIGNATION=?");
                      ps3.setString(1,desg_name);
                      System.out.println("DESIGNATION:"+desg_name);
                      rs1=ps3.executeQuery();
                      System.out.println("resultset:"+rs1);
                      xml=xml+"<flag>success</flag>";
                      System.out.println("flag:"+xml);
                      
                      while(rs1.next())
                      {
                    	  xml=xml+"<desig>"+ rs1.getInt("DESIGNATION_ID")+"</desig>";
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
            //code for office name reterival
				 else if(cmd.equalsIgnoreCase("load1"))
					{
			                      System.out.println("Getting values");
			                      xml="<response><command>load1</command>";
			                      office_id_audited = Integer.parseInt(request.getParameter("office_id_audited"));
			                      System.out.println("Office id: " + office_id_audited);
			                      try
			                      {
			                      ps3=con.prepareStatement("select OFFICE_NAME from COM_MST_OFFICES where OFFICE_ID=?");
			                      ps3.setInt(1,office_id_audited);
			                      System.out.println("office id:"+office_id_audited);
			                      rs1=ps3.executeQuery();
			                      System.out.println("resultset:"+rs1);
			                      xml=xml+"<flag>success</flag>";
			                      System.out.println("flag:"+xml);
			                      
			                      while(rs1.next())
			                      {
			                    	  xml=xml+"<office_name_level>"+ rs1.getString("OFFICE_NAME")+"</office_name_level>";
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
				 else if(cmd.equalsIgnoreCase("load2"))
					{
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
			                    	  xml=xml+"<desg_name1>"+ rs1.getInt("DESIGNATION_ID")+"</desg_name1>";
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
				 
				 
		//CODE FOR EMPLOYEE ID CHECK
			        else if(cmd.equalsIgnoreCase("idcheck"))
		              {
		                  xml="<response><command>idcheck</command>";
		                  try 
		                      {
		                	  txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
		                	  ps = con.prepareStatement("select * from HRM_AUDIT_PARAS_TRN where EMPLOYEE_ID=?"); 
		                          ps.setInt(1,txtEmployeeid);
		                          result = ps.executeQuery();                       
		                          if(result.next())      
		                          {
		                              xml=xml+"<flag>failure</flag>";
		                          }
		                          else 
		                          {
		                              xml=xml+"<flag>success</flag>";    
		                          }
		                      }
		                  catch(Exception e1)
		                      { 
		                      System.out.println("Exception in idcheck ===> "+e1);
		                      }  
		                  xml=xml+"</response>";
		              }
				 
		//CODE FOR CHECKING OFFICE ID
				 
			        else if(cmd.equalsIgnoreCase("office_idcheck"))
		              {
		                  xml="<response><command>office_idcheck</command>";
		                  try 
		                      {
		                	  office_id_audited=Integer.parseInt(request.getParameter("office_id_audited"));
		                	  ps = con.prepareStatement("select * from COM_MST_OFFICES where OFFICE_ID=?"); 
		                          ps.setInt(1,office_id_audited);
		                          result = ps.executeQuery();                       
		                          if(result.next())      
		                          {
		                        	  xml=xml+"<flag>success</flag>";  
		                          }
		                          else 
		                          {  
		                              xml=xml+"<flag>failure</flag>";
		                          }
		                      }
		                  catch(Exception e1)
		                      { 
		                      System.out.println("Exception in  office idcheck ===> "+e1);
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
         				ps1 = con.prepareStatement("select max(AUDIT_PARA_ID) from HRM_AUDIT_PARAS_MST ");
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

         			txtOffId = Integer.parseInt(request.getParameter("txtOffId"));
         			Audit_Name = request.getParameter("Audit_Name");
         			office_id_audited = Integer.parseInt(request.getParameter("office_id_audited"));
         			String  ss=request.getParameter("Audit_Period_cover_frm");
         			String 	ss1=request.getParameter("Audit_Period_Cover_To");
         		    String ss2=request.getParameter("Audit_conduct_frm");
         			String ss3=request.getParameter("Audit_conduct_to");
         			Para_No = request.getParameter("Para_No");
         			para_type = request.getParameter("para_type");
         			
         			Slip_No = request.getParameter("Slip_No");
         			
         			String ss4=request.getParameter("Slip_Date");
         			Para_Gist = request.getParameter("Para_Gist");
         			Objection_Made = request.getParameter("Objection_Made");
         			Voucher_Details = request.getParameter("Voucher_Details");
         			Scheme_Details = request.getParameter("Scheme_Details");
         			Remarks = request.getParameter("Remarks");
         			audit_cat = request.getParameter("audit_cat");
         			
         			txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
         			emp_name = request.getParameter("emp_name");
         			desg_name1 = Integer.parseInt(request.getParameter("desg_name1"));
         			Status_Para = request.getParameter("Status_Para");

         			try {

         				ps = con.prepareStatement("insert into HRM_AUDIT_PARAS_MST(AUDIT_PARA_ID,OFFICE_ID,AUDIT_NAME,AUDIT_OFFICE_ID,AUDIT_PERIOD_FROM,AUDIT_PERIOD_TO,AUDIT_CONDUCTED_FROM,AUDIT_CONDUCTED_TO,PARA_NO,PARA_TYPE,SLIP_NO,SLIP_DATE,PARA_GIST,OBJECTION_MADE,VOUCHER_REF,SCHEME_REF,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,AUDIT_CATEGORY)values(?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,clock_timestamp(),'CR',?)");
         				
         				System.out.println("into txtOffId"+txtOffId);
         				ps.setInt(1, auto_no);
         				ps.setInt(2, txtOffId);
         				System.out.println("into auto_no"+auto_no);
         				ps.setString(3, Audit_Name);
         				System.out.println("into Audit_Name"+Audit_Name);
         				ps.setInt(4, office_id_audited);
         				System.out.println("into office_id_audited"+office_id_audited);
         				
         				ps.setString(5,ss);
         				System.out.println("1"+ss);
         				ps.setString(6,ss1);
         				System.out.println("2"+ss1);
         				ps.setString(7,ss2);
         				System.out.println("3"+ss2);
         				ps.setString(8,ss3);
         				System.out.println("4"+ss3);
         				ps.setString(9, Para_No);
         				System.out.println("5"+Para_No);
         				ps.setString(10, para_type);
         				System.out.println("6"+para_type);
         				ps.setString(11, Slip_No);
         				System.out.println("7"+Slip_No);
         				ps.setString(12,ss4);
         				System.out.println("8sdf"+ss4);

         				ps.setString(13, Para_Gist);
         				System.out.println("9"+Para_Gist);
         				ps.setString(14, Objection_Made);
         				System.out.println("10"+Objection_Made);
         				ps.setString(15, Voucher_Details);
         				System.out.println("11"+Voucher_Details);
         				ps.setString(16, Scheme_Details);
         				System.out.println("12"+Scheme_Details);
         				ps.setString(17, Remarks);
         				System.out.println("13"+Remarks);
         				System.out.println("14"+ts);
         				ps.setString(18, updatedby);
         				System.out.println("15"+updatedby);
         				ps.setString(19, "audit_cat");
         				System.out.println("16"+audit_cat);
         				System.out.println("this is finish test1");
         				ps.executeUpdate();
         				System.out.println("this is finish");

         				ps1 = con.prepareStatement("INSERT " +
         						"INTO HRM_AUDIT_PARAS_TRN " +
         						"  ( " +
         						"    AUDIT_PARA_ID, " +
         						"    EMPLOYEE_ID, " +
         						"    DESIGNATION_ID, " +
         						"    PARA_STATUS, " +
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
         						"    clock_timestamp(), " +
         						"    'CR' " +
         						"  )" );
         				ps1.setInt(1, auto_no);
         				System.out.println("num"+auto_no);
         				ps1.setInt(2, txtEmployeeid);
         				System.out.println("num"+txtEmployeeid);
         				ps1.setInt(3, desg_name1);
         				System.out.println("num"+desg_name1);
         				ps1.setString(4, Status_Para);
         				System.out.println("num"+Status_Para);
         				ps1.setString(5, updatedby);
         				System.out.println("num"+updatedby);
         				ps1.executeUpdate();

         				xml = xml + "<flag>success</flag>";

         				xml = xml + "<Audit_para_id>" + auto_no + "</Audit_para_id>";
         				xml = xml + "<txtOffId>" + txtOffId + "</txtOffId>";
         				xml = xml + "<audit_cat>" + audit_cat + "</audit_cat>";
         				xml = xml + "<Audit_Name>" + Audit_Name + "</Audit_Name>";
         				xml = xml + "<office_id_audited>" + office_id_audited+ "</office_id_audited>";
         				
         				xml = xml + "<Audit_Period_cover_frm>" + ss+ "</Audit_Period_cover_frm>";
         				xml = xml + "<Audit_Period_Cover_To>" + ss1+ "</Audit_Period_Cover_To>";
         				xml = xml + "<Audit_conduct_frm>" + ss2+ "</Audit_conduct_frm>";
         				xml = xml + "<Audit_conduct_to>" + ss3+ "</Audit_conduct_to>";
         				
         				xml = xml + "<Para_No>" + Para_No + "</Para_No>";
         				xml = xml + "<para_type>" + para_type + "</para_type>";
         				xml = xml + "<Slip_No>" + Slip_No + "</Slip_No>";
         				
         				xml = xml + "<Slip_Date>" + ss4 + "</Slip_Date>";
         				
         				xml = xml + "<Para_Gist>" + Para_Gist + "</Para_Gist>";
         				xml = xml + "<Objection_Made>" + Objection_Made+ "</Objection_Made>";
         				xml = xml + "<Voucher_Details>" + Voucher_Details+ "</Voucher_Details>";
         				xml = xml + "<Scheme_Details>" + Scheme_Details+ "</Scheme_Details>";
         				xml = xml + "<Remarks>" + Remarks + "</Remarks>";

         				xml = xml + "<Audit_para_id>" + auto_no + "</Audit_para_id>";
         				xml = xml + "<txtOffId>" + txtOffId + "</txtOffId>";
         				xml = xml + "<txtEmployeeid>" + txtEmployeeid+ "</txtEmployeeid>";
         				xml = xml + "<desg_name1>" + desg_name1 + "</desg_name1>";
         				xml = xml + "<Status_Para>" + Status_Para + "</Status_Para>";
         			} catch (Exception e) {
         				System.out.println("Exception:" + e);
         				xml = xml + "<flag>failure</flag>";
         			}
         			xml = xml + "</response>";
            	 }

            	 else if (cmd.equalsIgnoreCase("deleted")) {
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
             }
		
        
        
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