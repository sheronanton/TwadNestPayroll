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
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

import java.util.*;

public class Leave_cutoff_details_serv_new extends HttpServlet 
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
			LoadDriver load = new LoadDriver();
			connection = load.getConnection();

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
		//System.out.println(strCommand);

		 if (strCommand.equalsIgnoreCase("adddata")) 
        {
			try{
				//System.out.println("under command     "+strCommand);
				//slno = request.getParameter("slno");txtEmployeeid
				txtEmployeeid = request.getParameter("txtEmployeeid");
				//leavetypeid = request.getParameter("lea");
				String txtOff= request.getParameter("off_id");	
				String cod_1 = request.getParameter("cod");
				String unchecked_entry=request.getParameter("unchecked_entry");

				String others=request.getParameter("others");
				String el_val=request.getParameter("el_val");
				String[] othersarr=others.split(",");
			String selected="";
				for(int i=0;i<othersarr.length;i++)
				{
					//System.out.println("under for loop");
					String[] temp=othersarr[i].split("_");
					String remar,lev_type;
					int values=0;
					String[] temp_data;
					temp_data=temp[0].split("-");
					selected=selected+"'"+temp_data[0]+"',";
				}
				if(el_val.equalsIgnoreCase(""))
				{
					
				}
				else
				{
					selected=selected+"'EL',";
				}
				String sele=selected.substring(0, selected.length()-1);
					if(others.equalsIgnoreCase(""))
					{
						System.out.println("null data in others");
						System.out.println("data in others ");
						sql = "DELETE " +
						"FROM " +
						"  HRM_LEAVE_CUTOFF_MST " +
						"WHERE " +
						"  EMPLOYEE_ID        =? " +
						"AND PROCESS_FLOW_ID <>'FR'";

						//System.out.println(sql);
						try{
							PreparedStatement st = connection.prepareStatement(sql);
							st = connection.prepareStatement(sql);

							st.setString(1,txtEmployeeid);


							st.executeQuery();
							//System.out.println("deleted");
							st.close();
						}
						catch(SQLException e){
							e.getMessage();
						}
					}
					else
					{
						
						
						//System.out.println("deleting by others not null");
						try{
						String my_sql12="SELECT " +
						"  EMPLOYEE_ID, " +
						"  LEAVE_TYPE_ID, " +
						"  PROCESS_FLOW_ID " +
						"FROM " +
						"  HRM_LEAVE_CUTOFF_MST " +
						"WHERE " +
						"  EMPLOYEE_ID       ="+txtEmployeeid+" " +
						"AND PROCESS_FLOW_ID<>'FR'";
//System.out.println(my_sql12);
						PreparedStatement ps1=connection.prepareStatement(my_sql12);
						ResultSet rs1=ps1.executeQuery();
						while(rs1.next())
						{
							//System.out.println("Inside   deletion of data");
						
							String lev_type=rs1.getString("LEAVE_TYPE_ID");
							//System.out.println("already exist LEAVE_TYPE_ID for deletion : "+lev_type);
							
							
							sql = "DELETE " +
							"FROM " +
							"  HRM_LEAVE_CUTOFF_MST " +
							"WHERE " +
							"  EMPLOYEE_ID        ="+txtEmployeeid+" " +
							" and LEAVE_TYPE_ID='"+lev_type+"'";
							
							//System.out.println("LEAVE_TYPE_ID_Delete _query"+sql);
							PreparedStatement st = connection.prepareStatement(sql);
							st = connection.prepareStatement(sql);

							//st.setString(1,txtEmployeeid);


							st.executeQuery();
							System.out.println("deleted");
							st.close();
							
						}
						
						

						//System.out.println(sql);
						
							
							
						}
						catch(SQLException e){
							e.getMessage();
						}
					
						
					

				
					for(int i=0;i<othersarr.length;i++)
					{
						//System.out.println("under for loop");
						String[] temp=othersarr[i].split("_");
						String remar,lev_type;
						int values=0;
						String[] temp_data;
						temp_data=temp[0].split("-");
						lev_type=temp_data[0];
						values=Integer.parseInt(temp_data[1]);
						remar=temp[1].toString();
						//System.out.println(" my inputs "+lev_type   +"    "+values+  "           "+remar);
						try{
							String my_sql = "INSERT " +
							"INTO " +
							"  HRM_LEAVE_CUTOFF_MST " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    LEAVE_TYPE_ID, " +
							"    BALANCE_UPTO_LIMIT, " +
							"    BALANCE_OVER_LIMIT, " +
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
							"    "+txtEmployeeid+", " +
							"    '"+lev_type+"', " +
							"    0, " +
							"    0, " +
							"    "+values+", " +
							"    TO_DATE('"+cod_1+"','dd/mm/yyyy'), " +
							"    '"+updatedby+"', " +
							"    clock_timestamp(), " +
							"    'CR', " +
							"    '"+remar+"', " +
							"    "+txtOff+" " +
							"  )";


							System.out.println(my_sql);

							PreparedStatement stt = connection.prepareStatement(my_sql);

//							//st.setString(1,txtEmployeeid);
//							//st.setString(2,lev_type);
//							//st.setInt(3,0);
//							//st.setInt(4,0);
//							//st.setInt(5,values);
//							st.setString(6,cod_1);
//							st.setString(7,updatedby);
//							//st.setTimestamp(8,ts);
//							st.setString(8, "CR");
//							st.setString(9,remar);
//							st.setString(10,txtOff);

							stt.executeQuery();
						}
						catch(SQLException e)
						{
							e.getMessage();

						}

					}
					}
				//}
				if(el_val!="")
				{
					String[] el_valarr=el_val.split(",");
					int length=el_valarr.length;
					//				String uptoo="",oveer="",rema="";
					//				if(length==1)
					//				{
					//					uptoo=el_valarr[0];
					//					
					//				}
					//				else if(length==2)
					//				{
					//					oveer=el_valarr[1];
					//				}
					//				else if(length==3)
					//				{
					//					rema=el_valarr[2];
					//				}
					//				
					sql = "insert into  HRM_LEAVE_CUTOFF_MST (EMPLOYEE_ID,LEAVE_TYPE_ID,BALANCE_UPTO_LIMIT,BALANCE_OVER_LIMIT,AVAILED_SOFAR,CUTOFF_DATE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,REMARKS,OFFICE_ID) values(?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),?,?,?)";

					System.out.println(sql);
					try{
						PreparedStatement st = connection.prepareStatement(sql);
						st = connection.prepareStatement(sql);

						st.setString(1,txtEmployeeid);
						st.setString(2,"EL");
						st.setString(3,el_valarr[0]);
						st.setString(4,el_valarr[1]);
						st.setString(5,"0");
						st.setString(6,cod_1);
						st.setString(7,updatedby);
						//st.setTimestamp(8,ts);
						st.setString(8, "CR");
						st.setString(9,el_valarr[2]);
						st.setString(10,txtOff);

						st.executeQuery();
					}
					catch(SQLException e)
					{
						e.getMessage();
					}

				}
				xml = "<response><status>success</status><command>adddata</command></response>";
			}catch(Exception ee)
			{
				xml = "<response><status>fail</status><command>adddata</command></response>";
			}

			System.out.println(xml);

        }
		 else if(strCommand.equalsIgnoreCase("post_method")){
			 int employeeId = Integer.parseInt(request.getParameter("emp"));
//				String vali_load = request.getParameter("command");
//				if(vali_load.equalsIgnoreCase("vali_load"))
//				{
//					
//				}
				
				ResultSet resultSet = null;
				
				boolean isThere = false;
				try {
					sql="SELECT " +
					"  aa.LEAVE_TYPE_CODE    AS LEAVE_TYPE_CODE, " +
					"  aa.LEAVE_TYPE_NAME    AS LEAVE_TYPE_NAME, " +
					"  bb.BALANCE_UPTO_LIMIT AS BALANCE_UPTO_LIMIT, " +
					"  bb.BALANCE_OVER_LIMIT AS BALANCE_OVER_LIMIT, " +
					"  bb.AVAILED_SOFAR      AS AVAILED_SOFAR, " +
					"  bb.REMARKS            AS REMARKS, " +
					"  gg.MAX_DAYS_ALLOWED,gg.MAX_BAL_DAYS_ALLOWED, " +
					"  bb.PROCESS_FLOW_ID " +
					"FROM " +
					"  ( " +
					"    SELECT " +
					"      LEAVE_TYPE_CODE, " +
					"      LEAVE_TYPE_NAME,LIST_ORDER_SEQ " +
					"    FROM " +
					"      HRM_LEAVE_TYPES_MST " +
					"    WHERE " +
					"      PROCESS_FLOW_ID    ='FR' " +
					"    AND LEAVE_TYPE_CODE IN " +
					"      ( " +
					"        SELECT " +
					"          LEAVE_TYPE_CODE " +
					"        FROM " +
					"          hrm_leave_attributes_mst " +
					"        WHERE " +
					"          applicable_gender IN " +
					"          ( " +
					"            SELECT " +
					"              DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
					"            FROM " +
					"              HRM_MST_EMPLOYEES " +
					"            WHERE " +
					"              EMPLOYEE_ID="+employeeId+" " +
					"          ) " +
					"        OR applicable_gender IN " +
					"          ( " +
					"            SELECT " +
					"              DECODE(GENDER,'F','F') AS GENDER " +
					"            FROM " +
					"              HRM_MST_EMPLOYEES " +
					"            WHERE " +
					"              EMPLOYEE_ID= "+employeeId+" " +
					"          ) " +
					"      ) " +
					"    ORDER BY " +
					"      LEAVE_TYPE_NAME " +
					"  ) " +
					"  aa " +
					"LEFT OUTER JOIN " +
					"  ( " +
					"    SELECT " +
					"      EMPLOYEE_ID, " +
					"      LEAVE_TYPE_ID, " +
					"      BALANCE_UPTO_LIMIT, " +
					"      BALANCE_OVER_LIMIT, " +
					"      AVAILED_SOFAR, " +
					"      REMARKS, " +
					"      PROCESS_FLOW_ID, " +
					"      OFFICE_ID " +
					"    FROM " +
					"      HRM_LEAVE_CUTOFF_MST " +
					"    WHERE " +
					"      EMPLOYEE_ID= "+employeeId+" " +
					"  ) " +
					"  bb " +
					"ON " +
					"  bb.LEAVE_TYPE_ID=aa.LEAVE_TYPE_CODE " +
					"LEFT OUTER JOIN " +
					"  ( " +
					"    SELECT " +
					"      * " +
					"    FROM " +
					"      hrm_leave_attributes_mst " +
					"  ) " +
					"  gg " +
					"ON " +
					"  gg.LEAVE_TYPE_CODE=aa.LEAVE_TYPE_CODE order by aa.LIST_ORDER_SEQ";
					PreparedStatement preparedStatement = connection.prepareStatement(sql);
					resultSet = preparedStatement.executeQuery();
					xml = "<response><command>list</command>";
					while(resultSet.next()){
						xml +="<LEAVE_ID>"+resultSet.getString("LEAVE_TYPE_CODE")+"</LEAVE_ID>"
							+"<LEAVE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</LEAVE_NAME>"
							+"<BALANCE_UPTO_LIMIT>"+resultSet.getInt("BALANCE_UPTO_LIMIT")+"</BALANCE_UPTO_LIMIT>"
							+"<BALANCE_OVER_LIMIT>"+resultSet.getInt("BALANCE_OVER_LIMIT")+"</BALANCE_OVER_LIMIT>"
							+"<AVAILED_SOFAR>"+resultSet.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>"
							+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"+"<MAX_BAL_DAYS_ALLOWED>"+resultSet.getInt("MAX_BAL_DAYS_ALLOWED")+"</MAX_BAL_DAYS_ALLOWED>"+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>"+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
						isThere = true;
					}
					if(isThere){
						xml +="<status>success</status>";
					}else{
						xml +="<status>fail</status>";
					}
					xml += "</response>";
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					xml +="<response><status>fail</status></response>";
					e.printStackTrace();
				}
				
				 System.out.println(xml);
				
		 }
		 		
		
		else if (strCommand.equalsIgnoreCase("validation_process")) 
        {
			try
			{
				System.out.println("under command     "+strCommand);
				//slno = request.getParameter("slno");txtEmployeeid
				txtEmployeeid = request.getParameter("txtEmployeeid");
				//leavetypeid = request.getParameter("lea");
				String txtOff= request.getParameter("off_id");	
				String cod_1 = request.getParameter("cod");
				String values=request.getParameter("values");
System.out.println("values   "+values);
				String rema=request.getParameter("rema");
				String type=request.getParameter("type");
				int upto_el=0,over_el=0,val_other=0;
				if(type.equalsIgnoreCase("EL"))
				{
					System.out.println("type is EL");
					String[] othersarr=values.split("-");
					System.out.println("othersarr    "+othersarr[0]);
					System.out.println("length "+othersarr.length);
					for(int i=0; i<othersarr.length;i++){
						System.out.println("test "+othersarr[i]);
					}
					upto_el=Integer.parseInt(othersarr[0].trim());
					System.out.println("set before over here "+othersarr[1]);
					if(othersarr[1].equalsIgnoreCase(""))
					{
						System.out.println("set over here "+othersarr[1]);
						over_el=0;
					}
					else
					{
					over_el=Integer.parseInt(othersarr[1].trim());
					}
					
					System.out.println("over_el   "+over_el);
					sql = "UPDATE " +
					"  HRM_LEAVE_CUTOFF_MST " +
					"  SET " +
					"  BALANCE_UPTO_LIMIT = "+upto_el+", " +
					"  BALANCE_OVER_LIMIT = "+over_el+", " +
					"  AVAILED_SOFAR      = 0, " +
					"  CUTOFF_DATE        = TO_DATE('"+cod_1+"','dd/mm/yyyy'), " +
					"  UPDATED_BY_USER_ID = '"+updatedby+"', " +
					"  UPDATED_DATE       = clock_timestamp(), " +
					"  PROCESS_FLOW_ID    = 'FR', " +
					"  REMARKS            = '"+rema+"', " +
					"  OFFICE_ID          = "+txtOff+" " +
					"  WHERE " +
					"  EMPLOYEE_ID     = "+txtEmployeeid+" " +
					"  AND LEAVE_TYPE_ID = 'EL'";
				}
				else
				{
					
					System.out.println("type is     "+type);
					if(values.equalsIgnoreCase(""))
					{
					
					}
					else
					{
					val_other=Integer.parseInt(values);
					}
					sql = "UPDATE " +
					"  HRM_LEAVE_CUTOFF_MST " +
					"SET " +
					"  BALANCE_UPTO_LIMIT = 0, " +
					"  BALANCE_OVER_LIMIT = 0, " +
					"  AVAILED_SOFAR      = "+val_other+", " +
					"  CUTOFF_DATE        = TO_DATE('"+cod_1+"','dd/mm/yyyy'), " +
					"  UPDATED_BY_USER_ID = '"+updatedby+"', " +
					"  UPDATED_DATE       = clock_timestamp(), " +
					"  PROCESS_FLOW_ID    = 'FR', " +
					"  REMARKS            = '"+rema+"', " +
					"  OFFICE_ID          = "+txtOff+" " +
					"WHERE " +
					"  EMPLOYEE_ID     = "+txtEmployeeid+" " +
					"AND LEAVE_TYPE_ID = '"+type+"'";
				}
				

				System.out.println(sql);
				try{
					PreparedStatement st = connection.prepareStatement(sql);
					st = connection.prepareStatement(sql);

//					st.setString(1,txtEmployeeid);
//					st.setString(2,"EL");
//					st.setString(3,el_valarr[0]);
//					st.setString(4,el_valarr[1]);
//					st.setString(5,"0");
//					st.setString(6,cod_1);
//					st.setString(7,updatedby);
//					//st.setTimestamp(8,ts);
//					st.setString(8, "CR");
//					st.setString(9,el_valarr[2]);
//					st.setString(10,txtOff);

					st.executeQuery();
				}
				catch(SQLException e)
				{
					e.getMessage();
				}
				
			

				xml = "<response><status>success</status><command>validation_process</command></response>";
			}catch(Exception ee)
			{
				xml = "<response><status>fail</status><command>validation_process</command></response>";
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
				
	           System.out.println(sql);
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
          
          
          
          if (strCommand.equalsIgnoreCase("validatecheck")) 
          {
				
			int empid = Integer.parseInt(request.getParameter("txtEmployeeid"));
			System.out.print(empid);
			try
			{
			xml = "<response> <command>validatecheck</command>";
			String mysql = "SELECT * FROM HRM_LEAVE_CUTOFF_MST where employee_id=? and PROCESS_FLOW_ID='FR'";
			PreparedStatement stt = connection.prepareStatement(mysql);
			stt.setInt(1, empid);
			ResultSet ems = stt.executeQuery();			
			if (ems.next())
			{
				xml="<response><status>success</status><value>existing</value></response>";	
			}
			else
			{
				xml="<response><status>success</status><value>Notexisting</value></response>";
			}
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response><status>fail</status></response>";
				
			}
			xml += "</response>";
			System.out.println("my xml"+xml);
			
		}

  
	
		
		System.out.println(xml);
		pw.write(xml);


			
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException
	{
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");
//		int employeeId = Integer.parseInt(request.getParameter("emp"));
////		String vali_load = request.getParameter("command");
////		if(vali_load.equalsIgnoreCase("vali_load"))
////		{
////			
////		}
//		String sql = "";
//		ResultSet resultSet = null;
//		String xml="";
//		boolean isThere = false;
//		try {
//			sql="SELECT " +
//			"  aa.LEAVE_TYPE_CODE    AS LEAVE_TYPE_CODE, " +
//			"  aa.LEAVE_TYPE_NAME    AS LEAVE_TYPE_NAME, " +
//			"  bb.BALANCE_UPTO_LIMIT AS BALANCE_UPTO_LIMIT, " +
//			"  bb.BALANCE_OVER_LIMIT AS BALANCE_OVER_LIMIT, " +
//			"  bb.AVAILED_SOFAR      AS AVAILED_SOFAR, " +
//			"  bb.REMARKS            AS REMARKS, " +
//			"  gg.MAX_DAYS_ALLOWED, " +
//			"  bb.PROCESS_FLOW_ID " +
//			"FROM " +
//			"  ( " +
//			"    SELECT " +
//			"      LEAVE_TYPE_CODE, " +
//			"      LEAVE_TYPE_NAME,LIST_ORDER_SEQ " +
//			"    FROM " +
//			"      HRM_LEAVE_TYPES_MST " +
//			"    WHERE " +
//			"      PROCESS_FLOW_ID    ='FR' " +
//			"    AND LEAVE_TYPE_CODE IN " +
//			"      ( " +
//			"        SELECT " +
//			"          LEAVE_TYPE_CODE " +
//			"        FROM " +
//			"          hrm_leave_attributes_mst " +
//			"        WHERE " +
//			"          applicable_gender IN " +
//			"          ( " +
//			"            SELECT " +
//			"              DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
//			"            FROM " +
//			"              HRM_MST_EMPLOYEES " +
//			"            WHERE " +
//			"              EMPLOYEE_ID="+employeeId+" " +
//			"          ) " +
//			"        OR applicable_gender IN " +
//			"          ( " +
//			"            SELECT " +
//			"              DECODE(GENDER,'F','F') AS GENDER " +
//			"            FROM " +
//			"              HRM_MST_EMPLOYEES " +
//			"            WHERE " +
//			"              EMPLOYEE_ID= "+employeeId+" " +
//			"          ) " +
//			"      ) " +
//			"    ORDER BY " +
//			"      LEAVE_TYPE_NAME " +
//			"  ) " +
//			"  aa " +
//			"LEFT OUTER JOIN " +
//			"  ( " +
//			"    SELECT " +
//			"      EMPLOYEE_ID, " +
//			"      LEAVE_TYPE_ID, " +
//			"      BALANCE_UPTO_LIMIT, " +
//			"      BALANCE_OVER_LIMIT, " +
//			"      AVAILED_SOFAR, " +
//			"      REMARKS, " +
//			"      PROCESS_FLOW_ID, " +
//			"      OFFICE_ID " +
//			"    FROM " +
//			"      HRM_LEAVE_CUTOFF_MST " +
//			"    WHERE " +
//			"      EMPLOYEE_ID= "+employeeId+" " +
//			"  ) " +
//			"  bb " +
//			"ON " +
//			"  bb.LEAVE_TYPE_ID=aa.LEAVE_TYPE_CODE " +
//			"LEFT OUTER JOIN " +
//			"  ( " +
//			"    SELECT " +
//			"      * " +
//			"    FROM " +
//			"      hrm_leave_attributes_mst " +
//			"  ) " +
//			"  gg " +
//			"ON " +
//			"  gg.LEAVE_TYPE_CODE=aa.LEAVE_TYPE_CODE order by aa.LIST_ORDER_SEQ";
//			PreparedStatement preparedStatement = connection.prepareStatement(sql);
//			resultSet = preparedStatement.executeQuery();
//			xml = "<response><command>list</command>";
//			while(resultSet.next()){
//				xml +="<LEAVE_ID>"+resultSet.getString("LEAVE_TYPE_CODE")+"</LEAVE_ID>"
//					+"<LEAVE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</LEAVE_NAME>"
//					+"<BALANCE_UPTO_LIMIT>"+resultSet.getInt("BALANCE_UPTO_LIMIT")+"</BALANCE_UPTO_LIMIT>"
//					+"<BALANCE_OVER_LIMIT>"+resultSet.getInt("BALANCE_OVER_LIMIT")+"</BALANCE_OVER_LIMIT>"
//					+"<AVAILED_SOFAR>"+resultSet.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>"
//					+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>"+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
//				isThere = true;
//			}
//			if(isThere){
//				xml +="<status>success</status>";
//			}else{
//				xml +="<status>fail</status>";
//			}
//			xml += "</response>";
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			xml +="<response><status>fail</status></response>";
//			e.printStackTrace();
//		}
//		 pw.flush();
//		 System.out.println(xml);
//		 pw.write(xml);
//		 pw.close();
		
	}	
 } 
		
		
	   



	
