package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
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

import javax.servlet.ServletConfig;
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
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

import java.util.*;

public class Leave_cutoff_details_serv extends HttpServlet 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	ResultSet results4 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt;

	public void init(ServletConfig config) throws ServletException 
	{
		super.init(config);
		try 
		{
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

		} 
		catch (Exception e) 
		{
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException 
	{
		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;

		String xml = "";
		int found = 0;
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try 
		{
			if (session == null) 
			{
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			System.out.println(session);

		} catch (Exception e) 
		{
			System.out.println("Redirect Error :" + e);
		}
		try 
		{
			strCommand = request.getParameter("command");
		} catch (Exception e) 
		{
			e.printStackTrace();
		}

		ResultSet rs=null,rss=null;
        PreparedStatement ps=null,pss=null;
        
        int auto_no=0;
		int count = 0;
		
		 String slno="",noofdaysavail="",fromdate="",noofdays="",todate="",sanprono="";
         String sanprodate="",sanofficeid="",remarks1="";
         String lv_id="";
		String txtOffId="",remarks="";
		String noofdaysavailed="";	
     
		String upto = "", txtEmployeeid = "", over = "",cod = "",leavetypeid = "",sql1 = "";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try 
		{
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} 
		catch (ParseException e1) 
		{
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println(strCommand);
		if (strCommand.equalsIgnoreCase("Add")) 
		{
			try 
			{

	         	leavetypeid = request.getParameter("leavetypeid");
	         	
				cod = request.getParameter("cod");
				txtOffId = request.getParameter("txtOffId");
				txtEmployeeid = request.getParameter("txtEmployeeid");
				upto=request.getParameter("upto");
				over=request.getParameter("over");
				
				noofdaysavailed = request.getParameter("noofdaysavailed");
				remarks=request.getParameter("remarks");
				
				noofdaysavail = request.getParameter("noofdaysavail");
				//leavetypeid1 = request.getParameter("leavetypeid1");
				slno = request.getParameter("slno");				
				sanprono = request.getParameter("sanprono");
				sanprodate = request.getParameter("sanprodate");
				sanofficeid = request.getParameter("sanofficeid");
			
				sql = "insert into  HRM_LEAVE_CUTOFF_MST (EMPLOYEE_ID,LEAVE_TYPE_ID,BALANCE_UPTO_LIMIT,BALANCE_OVER_LIMIT,AVAILED_SOFAR,CUTOFF_DATE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,REMARKS,OFFICE_ID) values(?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),?,?,?)";

				System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
	
				st.setString(1,txtEmployeeid);
				st.setString(2,leavetypeid);
				st.setString(3,upto);
				st.setString(4,over);
				st.setString(5,noofdaysavailed);
				st.setString(6,cod);
				st.setString(7,updatedby);
				//st.setTimestamp(8,ts);
				st.setString(8, "CR");
				st.setString(9,remarks);
				st.setString(10,txtOffId);
				
				st.executeQuery();	
		
			xml = "<response><status>success</status><command>Add</command></response>";
			st.close();	
	      
				
	         connection.commit();
		}
			 catch (Exception e)
			 {
				xml = "<response><status>Notadded</status><command>Add</command></response>";
				e.printStackTrace();
			}
			 System.out.println("xml="+xml);
			 System.out.println(xml);
	       

		}
		else if (strCommand.equalsIgnoreCase("getavail"))
		{
			String leavetypeid_1 = request.getParameter("leavetypeid");
			sql="select MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where leave_type_code='"+leavetypeid_1+"'";
System.out.println("getavaileid");
			try{
				Statement sttt2 = connection.createStatement();
				ResultSet emprsss = sttt2.executeQuery(sql);

				//stt2.executeQuery(sql);
				xml = "<response><command>getavail</command>";
				xml=xml+"<status>success</status>";

				if (emprsss.next()) 
				{

					xml += "<LEAVE_TYPE_ID>" + emprsss.getString("MAX_DAYS_ALLOWED")+ "</LEAVE_TYPE_ID> ";


				}
				//xml=xml+"</response>";
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response><command>getavail</command><status>failure</status></response>";
			}
		

		xml=xml+"</response>";
		System.out.println(xml);
		}
	
		else if (strCommand.equalsIgnoreCase("pass")) 
        {
	            
	            //slno = request.getParameter("slno");txtEmployeeid
			txtEmployeeid = request.getParameter("empidd");
			leavetypeid = request.getParameter("lea");
			String txtOff= request.getParameter("off");
	
			String cod_1 = request.getParameter("cod");
		remarks=request.getParameter("remarks");
		    String 	arrStr= request.getParameter("arrStr");
		   int noofdayav=Integer.parseInt(request.getParameter("noofdayav"));
	            
	            
	            String[] elements = arrStr.split("__");
	            int arr_len=elements.length;
	            
	            System.out.println("loop"+arr_len);
	            String[] arrs = null;
	            try 
	            {
	            	String zero=null;
	            for(int n=0;n<arr_len;n++)
	            {
	            	int len=elements[n].length();
	            	String subs = elements[n].substring(0, len - 1);
	            	arrs=subs.split(",");
	            	
	            	//mst values arrs[0],
	            	
	            	int local_len=arrs.length;
	            	String one = null, two = null, three = null, four = null, five = null, six = null, eve = null;
	            	for(int j=0;j<local_len;j++)
	            	{
	            		 zero =arrs[0];
	            		 one=arrs[1];
	            		 two=arrs[2];
	            		 three=arrs[3];
	            		 four=arrs[4];
	            		 five=arrs[5];
	            		 six=arrs[6];
	            		 eve=arrs[7];
	            		
	            	}
	            	
	            	 sql1 = "INSERT " +
	            	 "INTO HRM_LEAVE_CUTOFF_TRN " +
	            	 "  ( " +
	            	 "    EMPLOYEE_ID, " +
	            	 "    LEAVE_TYPE_ID, " +
	            	 "    FROM_DATE, " +
	            	 "    TO_DATE, " +
	            	 "    NO_OF_DAYS, " +
	            	 "    SANC_PROC_NO, " +
	            	 "    SANC_PROC_DATE, " +
	            	 "    SANC_OFFICE_ID, " +
	            	 "    REMARKS, " +
	            	 "    UPDATED_BY_USER_ID, " +
	            	 "    UPDATED_DATE, " +
	            	 "    PROCESS_FLOW_ID, " +
	            	 "    OFFICE_ID " +
	            	 "  ) " +
	            	 "  VALUES " +
	            	 "  ( " +
	            	 "    ?, " +
	            	 "    ?, " +
	            	 "    to_date(?,'dd/mm/yyyy'), " +
	            	 "    to_date(?,'dd/mm/yyyy'), " +
	            	 "    ?, " +
	            	 "    ?, " +
	            	 "    to_date(?,'dd/mm/yyyy'), " +
	            	 "    ?, " +
	            	 "    ?, " +
	            	 "    ?, " +
	            	 "    clock_timestamp(), " +
	            	 "    ?, " +
	            	 "    ? " +
	            	 "  )";
	            	 
	            	 
					   System.out.println(sql1);
					   PreparedStatement st1;
					 
						st1 = connection.prepareStatement(sql1);
						
					//   st1 = connection.prepareStatement(sql1);
					   st1.setString(1, txtEmployeeid);
					   st1.setString(2, leavetypeid);
					   
					   st1.setString(3, two);
					   st1.setString(4, five);
					   st1.setString(5, four);
					  
					   st1.setString(6, one);
					   st1.setString(7,three);
					   st1.setString(8, eve);
					   
					   st1.setString(9,six);
					   st1.setString(10, updatedby);
					   //st1.setTimestamp(12, ts);
					   st1.setString(11, "CR");
					   st1.setString(12, txtOff);
					  
					   st1.executeUpdate();
					  
	            	  
					   xml = "<response><flag>success</flag><command>pass</command></response>";
	            }
	            PreparedStatement st3;
	            String  sql3="INSERT " +
           	 "INTO HRM_LEAVE_CUTOFF_MST " +
           	 "  ( " +
           	 "    EMPLOYEE_ID, " +
           	 "    LEAVE_TYPE_ID, " +          	
           	 "    AVAILED_SOFAR, " +
           	 "    CUTOFF_DATE, " +
           	 "    UPDATED_BY_USER_ID, " +
           	 "    UPDATED_DATE, " +
           	 "    PROCESS_FLOW_ID, " +
           	 "    REMARKS, " +
           	 "    OFFICE_ID " +
           	 "  ) " +
           	 "  VALUES " +
           	 "  ( " +
           	 "    ?, " +
           	 "    ?, " +
           	
           	 "    ?, " +
           	 "    to_date(?,'dd/mm/yyyy'), " +
           	 "    ?, " +
           	 "    clock_timestamp(), " +
           	 "    ?, " +
           	 "    ?, " +
           	 "    ? " +
           	 "  )";
	            
				    st3 = connection.prepareStatement(sql3);
				    st3.setString(1,txtEmployeeid);
					st3.setString(2,leavetypeid);				
					st3.setInt(3,noofdayav);
					st3.setString(4,cod_1);
					st3.setString(5,updatedby);
					//st3.setTimestamp(8,ts);
					st3.setString(6, "CR");
					st3.setString(7,remarks);
					st3.setString(8,txtOff);
					
					st3.executeQuery();	
	            } 
	            catch (SQLException e) 
	            {
	            	
	            	 xml = "<response><flag>failure</flag></response>";
					
					e.printStackTrace();
				}
	            System.out.println(xml);
	         
	        }
		

		
		if (strCommand.equalsIgnoreCase("Update")) 
		{
			try 
			{
				
				System.out.println("updateinside in java");

	         	leavetypeid = request.getParameter("leavetypeid");
	    //System.out.println("leavetypeid="+leavetypeid);
				 //cod = request.getParameter("cod");
				txtOffId = request.getParameter("txtOffId");
	     //System.out.println("txtOffId="+txtOffId);
				txtEmployeeid = request.getParameter("txtEmployeeid");
		 //System.out.println("txtEmployeeid="+txtEmployeeid);	
				upto=request.getParameter("upto");
		 //System.out.println("upto="+upto);
				over=request.getParameter("over");
		//System.out.println("over="+over);		
				
				noofdaysavailed = request.getParameter("noofdaysavailed");
	//System.out.println("noofdaysavailed="+noofdaysavailed);		
				remarks=request.getParameter("remarks");
				
				noofdaysavail = request.getParameter("noofdaysavail");
								
				sql = "UPDATE HRM_LEAVE_CUTOFF_MST " +
				" SET BALANCE_UPTO_LIMIT    ='"+upto+"', " +
				"  BALANCE_OVER_LIMIT      ='"+over+"' , " +
				"  AVAILED_SOFAR ='"+noofdaysavailed+"',"+
				"  UPDATED_BY_USER_ID='"+updatedby+"', " +
				"  UPDATED_DATE      =clock_timestamp() , " +
				"  PROCESS_FLOW_ID   ='MD', " +
				"  REMARKS           ='"+remarks+"' " +
				" WHERE EMPLOYEE_ID   ='"+txtEmployeeid+"' " +
				" AND LEAVE_TYPE_ID   ='"+leavetypeid+"'"  ;
	//System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);				
		//System.out.println("before");
				st.executeQuery();	
		//System.out.println("after");
			xml = "<response><status>success</status><command>Update</command></response>";
			st.close();	
	      
				
	         connection.commit();
		}
			 catch (Exception e)
			{
				xml = "<response><status>Notadded</status><command>Update</command></response>";
				e.printStackTrace();
			}
			
			 System.out.println(xml);
	          
		}
		
		
		if (strCommand.equalsIgnoreCase("Validate")) 
		{
			try 
			{

	         	leavetypeid = request.getParameter("leave_type");
	         	//System.out.println("leavetypeid="+leavetypeid);
				// cod = request.getParameter("cod");
				txtOffId = request.getParameter("txtOffId");
				txtEmployeeid = request.getParameter("txtEmployeeid");
				upto=request.getParameter("upto");
				over=request.getParameter("over");
				
				noofdaysavailed = request.getParameter("noofdaysavailed");
				
				remarks=request.getParameter("remarks");
				
				noofdaysavail = request.getParameter("noofdaysavail");
				//leavetypeid1 = request.getParameter("leavetypeid1");
				slno = request.getParameter("slno");				
				sanprono = request.getParameter("sanprono");
				sanprodate = request.getParameter("sanprodate");
				sanofficeid = request.getParameter("sanofficeid");
				
				sql = "UPDATE HRM_LEAVE_CUTOFF_MST " +
				" SET BALANCE_UPTO_LIMIT    ='"+upto+"', " +
				"  BALANCE_OVER_LIMIT      ='"+over+"' , " +
				"  AVAILED_SOFAR ='"+noofdaysavailed+"',"+
				//"  CUTOFF_DATE       =to_date('"+cod+"','dd/mm/yyyy'), " +
				"  UPDATED_BY_USER_ID='"+updatedby+"', " +
				"  UPDATED_DATE      =clock_timestamp() , " +
				"  PROCESS_FLOW_ID   ='FR', " +
				"  REMARKS           ='"+remarks+"' " +
				" WHERE EMPLOYEE_ID   ='"+txtEmployeeid+"' " +
				" AND LEAVE_TYPE_ID   ='"+leavetypeid+"'"  ;
					
				
				System.out.println(sql);
				PreparedStatement st = connection.prepareStatement(sql);
			    st.executeQuery();	
			
			xml = "<response><status>success</status><command>Validate</command></response>";
			st.close();	
	      
				
	         connection.commit();
		}
			 catch (Exception e)
			{
				xml = "<response><status>Notadded</status><command>Validate</command></response>";
				e.printStackTrace();
			}
			
			 System.out.println(xml);
	          
		}
	      
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		leavetypeid = request.getParameter("leavetypeid");
        		txtEmployeeid = request.getParameter("txtEmployeeid");
        		      
        	sql="delete from HRM_LEAVE_CUTOFF_MST  WHERE EMPLOYEE_ID='"+txtEmployeeid+"' " +
				" AND LEAVE_TYPE_ID   ='"+leavetypeid+"'"  ;
        	
		    Statement st = connection.createStatement();
		    st.execute(sql);
		    xml="<response><status>success</status><command>delete</command></response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	System.out.println(xml);
	          
        }
		
		if (strCommand.equalsIgnoreCase("Get")) 
		{
			try 
			{
              //  leavetypeid = request.getParameter("leavetypeid");	         				
				txtEmployeeid = request.getParameter("emp_id");
				sql="SELECT aa.LEAVE_TYPE_ID, " +
				"  bb.LEAVE_TYPE_NAME " +
				"FROM " +
				"  (SELECT LEAVE_TYPE_ID FROM HRM_LEAVE_CUTOFF_MST WHERE employee_id='"+txtEmployeeid+"' " +
				"  AND PROCESS_FLOW_ID<>'FR' " +
				"  )aa " +
				"LEFT OUTER JOIN " +
				"  (SELECT * FROM HRM_LEAVE_TYPES_MST " +
				"  )bb " +
				"ON aa.LEAVE_TYPE_ID=bb.LEAVE_TYPE_CODE";
				 System.out.println(sql);
				Statement stt2 = connection.createStatement();
				ResultSet emprs = stt2.executeQuery(sql);
				
				//stt2.executeQuery(sql);
				 xml += "<response><command>Get</command>";
				 xml=xml+"<status>success</status>";

				 while (emprs.next()) 
				{
					
					xml += "<LEAVE_TYPE_ID>" + emprs.getString("LEAVE_TYPE_ID")+ "</LEAVE_TYPE_ID> ";
					xml += "<LEAVE_TYPE_NAME>" + emprs.getString("LEAVE_TYPE_NAME")+ "</LEAVE_TYPE_NAME> ";
					
				}
				 System.out.println(sql);
					xml=xml+"</response>";
					System.out.println("-"+xml+"-");
			 }
			        	catch (Exception e)
			        	{
			        		e.printStackTrace();
			        		 xml="<response><command>Get</command><status>failure</status></response>";
						}

		  }
          if (strCommand.equalsIgnoreCase("cutoff")) 
          {
				
			int empid = Integer.parseInt(request.getParameter("txtEmployeeid"));
			System.out.print(empid);
			try{
			xml = "<response> <command>cutoff</command>";
			String mysql = "select to_char(CUTOFF_DATE,'dd/mm/yyyy') as  CUTOFF_DATE from HRM_LEAVE_CUTOFF_CFG where PROCESS_FLOW_ID='FR'and employee_id=?";
			PreparedStatement stt = connection.prepareStatement(mysql);
			stt.setInt(1, empid);
			ResultSet ems = stt.executeQuery();
			if (ems.next())
			{
				xml += "<flag>Success</flag><CUTOFF_DATE>"
						+ ems.getString("CUTOFF_DATE")
						+ "</CUTOFF_DATE> ";
				
			}
			else
			{
				xml += "<flag>failure</flag>";
			}
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response> <command>cutoff</command><flag>failure</flag>";
				
			}
			xml += "</response>";
			System.out.println("my xml"+xml);
			
		}
          
          
          if (strCommand.equalsIgnoreCase("cutoffupdate")) 
          {
				
			int empid = Integer.parseInt(request.getParameter("txtEmployeeid"));
			System.out.print(empid);
			try{
			xml = "<response> <command>cutoff</command>";
			String mysql = "select to_char(CUTOFF_DATE,'dd/mm/yyyy') as  CUTOFF_DATE from HRM_LEAVE_CUTOFF_MST where PROCESS_FLOW_ID not in 'FR' and employee_id=?";
			PreparedStatement stt = connection.prepareStatement(mysql);
			stt.setInt(1, empid);
			ResultSet ems = stt.executeQuery();
			if (ems.next())
			{
				xml += "<flag>Success</flag><CUTOFF_DATE>"
						+ ems.getString("CUTOFF_DATE")
						+ "</CUTOFF_DATE> ";
				
			}
			else
			{
				xml += "<flag>failure</flag>";
			}
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response> <command>cutoffupdate</command><flag>failure</flag>";
				
			}
			xml += "</response>";
			System.out.println("my xml"+xml);
			
		}
          
          
		 if(strCommand.equalsIgnoreCase("leavetype_wo"))
		    {
			int  txteid=Integer.parseInt(request.getParameter("txtEmployeeid"));
			 String myquery="SELECT LEAVE_TYPE_CODE, " +
			 "  LEAVE_TYPE_NAME " +
			 "FROM HRM_LEAVE_TYPES_MST " +
			 "WHERE PROCESS_FLOW_ID    ='FR' " +
			 "AND LEAVE_TYPE_CODE NOT IN " +
			 "  (SELECT LEAVE_TYPE_ID FROM hrm_leave_cutoff_mst WHERE employee_id=? " +
			 "  ) " +
			 "AND LEAVE_TYPE_CODE IN " +
			 "  (SELECT LEAVE_TYPE_CODE " +
			 "  FROM hrm_leave_attributes_mst " +
			 "  WHERE applicable_gender IN " +
			 "    (SELECT DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
			 "    FROM HRM_MST_EMPLOYEES " +
			 "    WHERE EMPLOYEE_ID=? " +
			 "    ) " +
			 "  OR applicable_gender IN " +
			 "    (SELECT DECODE(GENDER,'F','F') AS GENDER " +
			 "    FROM HRM_MST_EMPLOYEES " +
			 "    WHERE EMPLOYEE_ID=? " +
			 "    ) " +
			 "  ) " +
			 "ORDER BY LEAVE_TYPE_NAME";
			 //Statement st = connection.createStatement();  
			 xml="<response><command>leavetype_wo</command>";
			 try{
				 
	        	PreparedStatement st1 = connection.prepareStatement( myquery);
	        	st1.setInt(1, txteid);
	        	st1.setInt(2, txteid);
	        	st1.setInt(3, txteid);
	        	ResultSet stt=st1.executeQuery();
	        	while(stt.next())
	        	{
	        		xml+="<LEAVE_TYPE_CODE>"+stt.getString("LEAVE_TYPE_CODE")+"</LEAVE_TYPE_CODE>";
	        		xml+="<LEAVE_TYPE_NAME>"+stt.getString("LEAVE_TYPE_NAME")+"</LEAVE_TYPE_NAME>";
	        		
	        	}
	        xml+="<flag>success</flag>";
			 }
			 catch(SQLException e)
			 {
				 e.getMessage();
				 xml+="<flag>failure</flag>";
				 
			 }
		    xml+="</response>";
		    System.out.print(xml);
		    }
		
		 if(strCommand.equalsIgnoreCase("getexisting"))
		    {
		        
		    	try
		    	{
		       System.out.println("enter get");
		       int j=0; 
		            txtEmployeeid=request.getParameter("txtEmployeeid");
		            // leavetypeid=request.getParameter("leavetypeid");
		        	Statement st = connection.createStatement();    
		        	PreparedStatement st1 = connection.prepareStatement
		        	("SELECT * " +
		        	"FROM " +
		        	"  (SELECT EMPLOYEE_ID, " +
		        	"    LEAVE_TYPE_ID, " +
		        	"    BALANCE_UPTO_LIMIT, " +
		        	"    BALANCE_OVER_LIMIT, " +
		        	"    AVAILED_SOFAR, " +
		        	"    REMARKS, " +
		        	"    PROCESS_FLOW_ID, " +
		        	"    OFFICE_ID " +
		        	"  FROM HRM_LEAVE_CUTOFF_MST " +
		        	"  WHERE EMPLOYEE_ID="+ txtEmployeeid +" " +
		        	"  )aa " +
		        	"LEFT OUTER JOIN " +
		        	"  (SELECT leave_type_code,leave_type_name FROM hrm_leave_types_mst " +
		        	"  )bb " +
		        	"ON bb.leave_type_code=aa.leave_type_id");
				ResultSet result = st1.executeQuery();
				xml="<response>";
				count=0;
				while (result.next()) 
				{
		
				count++;
				
				xml+=
				
				"<LEAVE_TYPE_NAME>"+result.getString("leave_type_name")+"</LEAVE_TYPE_NAME>"
				+"<BALANCE_UPTO_LIMIT>"+result.getInt("BALANCE_UPTO_LIMIT")+"</BALANCE_UPTO_LIMIT>"
				+"<BALANCE_OVER_LIMIT>"+result.getInt("BALANCE_OVER_LIMIT")+"</BALANCE_OVER_LIMIT>"
				+"<AVAILED_SOFAR>"+result.getString("AVAILED_SOFAR")+"</AVAILED_SOFAR>"
				//+"<CUTOFF_DATE>"+result.getString("CUTOFF_DATE")+"</CUTOFF_DATE>"				
				+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>"
				 ;
				}
	//System.out.println("xml="+xml);
		
			if (count == 0) 
			{
			
				xml+="<status>Nodate</status>";
			}
			else
			{
			xml+="<status>sucess</status>";
			}
			
		   }
		    	catch (Exception e)
		    	{
		    		e.printStackTrace();
				}
		    	xml+="</response>";
		    	System.out.println("xml  "+xml);
		    }
		
	
		if (strCommand.equalsIgnoreCase("loaddata")) 
		{
			try 
			{

              //  leavetypeid = request.getParameter("leavetypeid");	         	
				 xml += "<response><command>loaddata</command>";
				 xml=xml+"<status>success</status>";
				txtEmployeeid = request.getParameter("emp_id");
				lv_id=request.getParameter("sele_id");
				if((lv_id.equalsIgnoreCase("SL")) || (lv_id.equalsIgnoreCase("CL"))|| (lv_id.equalsIgnoreCase("SCL"))||(lv_id.equalsIgnoreCase("HL"))||
						   (lv_id.equalsIgnoreCase("SDL"))||(lv_id.equalsIgnoreCase("LADPN"))||
								   (lv_id.equalsIgnoreCase("LABRN"))||(lv_id.equalsIgnoreCase("COFF"))||(lv_id.equalsIgnoreCase("RH"))
										   ||(lv_id.equalsIgnoreCase("UELMC"))||(lv_id.equalsIgnoreCase("UELPA"))||(lv_id.equalsIgnoreCase("FNEMP")))
			{
					
						
					String sql21="SELECT AVAILED_SOFAR, " +				
					"  REMARKS " +
					"FROM HRM_LEAVE_CUTOFF_MST " +
					"WHERE employee_id   ='"+txtEmployeeid+"' " +
					"AND leave_type_id='"+lv_id+"' " +
					"AND process_flow_id<>'FR'";
						
						Statement stt2 = connection.createStatement();
						ResultSet emprs = stt2.executeQuery(sql21);
						
					 while (emprs.next()) 
						{
							
							xml += "<AVAILED_SOFAR>" + emprs.getInt("AVAILED_SOFAR")+ "</AVAILED_SOFAR> ";
							//xml += "<CUTOFF_DATE>" + emprs.getString("CUTOFF_DATE")+ "</CUTOFF_DATE> ";
							xml += "<REMARKS>" + emprs.getString("REMARKS")+ "</REMARKS> ";
							
						}
						 System.out.println(sql21);
							xml=xml+"</response>";
							System.out.println("-"+xml+"-");
				}
				
				else if((lv_id.equalsIgnoreCase("EL")))
				{
					String sql2="SELECT BALANCE_UPTO_LIMIT, " +
					//"  TO_CHAR(CUTOFF_DATE,'dd/MM/YYYY') AS CUTOFF_DATE, " +
					"  BALANCE_OVER_LIMIT, " +
					"  REMARKS " +
					"FROM HRM_LEAVE_CUTOFF_MST " +
					"WHERE employee_id   ='"+txtEmployeeid+"' " +
					"AND leave_type_id='"+lv_id+"'" +
					"AND process_flow_id<>'FR'" ;
						
						Statement stt2 = connection.createStatement();
						ResultSet emprs = stt2.executeQuery(sql2);
						
						 while (emprs.next()) 
						{
							//System.out.println("-"+xml+"-"+"\n emprs is "+emprs.getInt("BALANCE_UPTO_LIMIT"));
							xml += "<BALANCE_UPTO_LIMIT>" + emprs.getInt("BALANCE_UPTO_LIMIT")+ "</BALANCE_UPTO_LIMIT> ";
							//xml += "<CUTOFF_DATE>" + emprs.getString("CUTOFF_DATE")+ "</CUTOFF_DATE> ";
							xml += "<REMARKS>" + emprs.getString("REMARKS")+ "</REMARKS> ";
							xml += "<BALANCE_OVER_LIMIT>" + emprs.getInt("BALANCE_OVER_LIMIT")+ "</BALANCE_OVER_LIMIT> ";
							
						}
						 System.out.println(sql2);
							xml=xml+"</response>";
							System.out.println("-"+xml+"-");
				}
				
				else
				{

					String sql3="SELECT AVAILED_SOFAR, " +				
					"REMARKS " +
					"FROM HRM_LEAVE_CUTOFF_MST " +
					"WHERE employee_id   ='"+txtEmployeeid+"' " +
					"AND leave_type_id='"+lv_id+"' " +
					"AND process_flow_id<>'FR'";
						Statement stt2 = connection.createStatement();
						ResultSet emprs = stt2.executeQuery(sql3);
						 while (emprs.next()) 
						{
							
							xml += "<AVAILED_SOFAR>" + emprs.getInt("AVAILED_SOFAR")+ "</AVAILED_SOFAR> ";
							xml += "<REMARKS>" + emprs.getString("REMARKS")+ "</REMARKS> ";
							
						}
						 System.out.println(sql3);
							xml=xml+"</response>";
							System.out.println("-"+xml+"-");
				}
			
			 }
			        	catch (Exception e)
			        	{
			        		e.printStackTrace();
			        		 xml="<response><command>loaddata</command><status>failure</status></response>";
						}

		  }
		
		System.out.println(xml);
		pw.write(xml);


			
	}
		
		
		
 } 
		
		
	   



	
