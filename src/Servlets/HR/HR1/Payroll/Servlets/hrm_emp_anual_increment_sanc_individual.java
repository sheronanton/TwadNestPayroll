package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class hrm_emp_anual_increment_sanc_individual extends HttpServlet {
	String command = "";
	String xml = "";
	int emp_id=0;
	String inc_san="";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		int cnt=0;
//		try {
//
//			ResourceBundle rs = ResourceBundle
//					.getBundle("Servlets.Security.servlets.Config");
//			String ConnectionString = "";
//
//			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
//			String strdsn = rs.getString("Config.DSN");
//			String strhostname = rs.getString("Config.HOST_NAME");
//			String strportno = rs.getString("Config.PORT_NUMBER");
//			String strsid = rs.getString("Config.SID");
//			String strdbusername = rs.getString("Config.USER_NAME");
//			String strdbpassword = rs.getString("Config.PASSWORD");
//
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
//
//			Class.forName(strDriver.trim());
//			con = DriverManager.getConnection(ConnectionString,
//					strdbusername.trim(), strdbpassword.trim());
//
//			System.out.println("connection success");
//		} catch (Exception e) {
//			System.out.println("Exception in connection..." + e);
//		}
		try {

			 LoadDriver driver = new LoadDriver();
			 con=driver.getConnection();

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		ResultSet rs = null;
		PreparedStatement ps = null;
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

xml="";
xml="<response>";
		int sgroup = 0;
		try {
			command = request.getParameter("command");
		
			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		System.out.println("assign....." + command);
		
		
		
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome Annual Servlet");
		Connection con = null;
		ResultSet result = null;
		ResultSet res = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
	
		try {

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
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}

	
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
        int count=0;
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		Calendar cal = Calendar.getInstance();
        int day = cal.get(Calendar.DATE);
  	       int month = cal.get(Calendar.MONTH) + 1;
  	      int year = cal.get(Calendar.YEAR);
      System.out.println(year);
		xml="";
xml="<response>";
System.out.println("Hello");
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		command=request.getParameter("command");
		System.out.println(command);
		if(command.equalsIgnoreCase("getEmployee")){
			System.out.println("Enter into getEmployee");
			xml=xml+"<command>getEmployee</command>";	
	
			int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
			System.out.println(inc_quarter);
			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			String pay_subgroup_id=request.getParameter("pay_subgroup_id");
			System.out.println(group_id);
			
		      if(month==1 || month==2 || month==3)
    	      {
    	    	  if(inc_quarter==4)
    	    		  year=year-1;
    	    	  
    	      }
        System.out.println(year);
			try{
			ps=con.prepareStatement("SELECT mst.Employee_Id " +
					"FROM " +
					"  (SELECT Employee_Id " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  WHERE Pay_Bill_Group_Id =? " +
					"  AND Pay_Bill_Subgroup_Id=? " +
				
					"  AND Accounting_Unit_Id  =? " +
					"  AND ACCOUNTING_FOR_OFFICE_ID           =? " +
					"  GROUP BY Employee_Id " +
					"  )Mst " +
					"JOIN " +
					"  (SELECT Employee_Id " +
					"  FROM Hrm_Pay_Emp_Inc_Sanc_Trn " +
					"  WHERE Year_Of_Increment =? " +
					"  AND Increment_Qtr       =? " +
					"  AND PROCESS_FLOW_ID=?  " +
				
					"  )inc " +
					"ON inc.Employee_Id=mst.Employee_Id");
			
			
			ps.setString(1, group_id);
			ps.setInt(2,Integer.parseInt(pay_subgroup_id ));
//			ps.setInt(3,year );
//			ps.setInt(4,month );
			ps.setInt(3,unit_code );
			ps.setInt(4,off_id );
			
			ps.setInt(5,year );
			ps.setInt(6,inc_quarter );
			//ps.setString(7,"CR" );
			ps.setString(7,"CR" );
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				//xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
				//xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"</count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
			}
	
	}
		if(command.equalsIgnoreCase("getdetail")){
			System.out.println("Enter into getEmployee");
			xml=xml+"<command>getdetail</command>";	
			int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			System.out.println(inc_quarter);
			//System.out.println(group_id);
		      if(month==1 || month==2 || month==3)
    	      {
    	    	  if(inc_quarter==4)
    	    		  year=year-1;
    	    	  
    	      }
        System.out.println(year);
			try{
				ps=con.prepareStatement("SELECT qtr.Employee_Id, " +
						"  Is_Increment_Effected, " +
						"  Sanc_Proc_No, " +
						"  San_Proc_Date, " +
						"  DATE_EFFECTIVE_FROM, " +
						"  emp_name, " +
						"  DESIGNATION , " +
						"  BASIC_PAY " +
						"FROM " +
						"  (SELECT Employee_Id, " +
						"    Is_Increment_Effected, " +
						"    Sanc_Proc_No, " +
						"    San_Proc_Date, " +
						"    TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS DATE_EFFECTIVE_FROM " +
						"  FROM HRM_PAY_EMP_INC_SANC_TRN " +
						"  WHERE Year_Of_Increment=? " +
						"  AND Increment_Qtr      =? " +
						"  AND EMPLOYEE_ID        =? " +
						"  )qtr " +
						"JOIN " +
						"  (SELECT employee_id AS emp_id, " +
						"    employee_prefix " +
						"    ||' ' " +
						"    ||employee_initial " +
						"    ||'.' " +
						"    ||employee_name AS emp_name " +
						"  FROM hrm_mst_employees " +
						"  ) ename " +
						"ON qtr.EMPLOYEE_ID=ename.emp_id " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
						"  )d_id " +
						"ON qtr.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID,BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						"  )basic " +
						"ON basic.EMPLOYEE_ID=qtr.EMPLOYEE_ID " +
						"JOIN " +
						"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
						"  )des " +
						"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID " +
						"ORDER BY EMPLOYEE_ID");
				ps.setInt(1,year );
				ps.setInt(2,inc_quarter );
				ps.setInt(3,emp_id );
				//ps.setString(3,"N" );
			
				res=ps.executeQuery();
				if(res.next()){
					//xml=xml+"<count>";
					xml=xml+"<IS_INCREMENT_EFFECTED>"+res.getString("IS_INCREMENT_EFFECTED")+"</IS_INCREMENT_EFFECTED>";
					xml=xml+"<SANC_PROC_NO>"+res.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
					java.sql.Date h_date=res.getDate("SAN_PROC_DATE");
					SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
				    
				    System.out.println(dateF.format(h_date));
				 xml=xml+"<SAN_PROC_DATE>"+dateF.format(h_date)+"</SAN_PROC_DATE>";
					xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
					xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<DATE_EFFECTIVE_FROM>"+res.getString("DATE_EFFECTIVE_FROM")+"</DATE_EFFECTIVE_FROM>";
					xml=xml+"<BASIC_PAY>"+res.getInt("BASIC_PAY")+"</BASIC_PAY>";
					//xml=xml+"</count>";
					cnt++;
					System.out.println(res.getInt("BASIC_PAY"));
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";	
				}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
			}
	
	}
		if (command.equalsIgnoreCase("add")) {
	        xml = xml+"<command>add</command>";
		    try {
	    	
		       
		        emp_id=Integer.parseInt(request.getParameter("emp_id"));
		       // inc_san=Integer.parseInt(request.getParameterValues("inc_san"));
		        inc_san=request.getParameter("inc_sanc");
		        int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));			
//				int group_id=Integer.parseInt(request.getParameter("group_id"));			
//				int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));				
				int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
				String san_pro_no=request.getParameter("san_pro_no");
				String san_pro_date =request.getParameter("san_pro_date");
				String effect_date=request.getParameter("effect_date");
				int basic_pay_value=Integer.parseInt(request.getParameter("basic_pay_value"));
				int revised_pay_value=Integer.parseInt(request.getParameter("revised_pay_value"));
				
			      if(month==1 || month==2 || month==3)
	    	      {
	    	    	  if(inc_quarter==4)
	    	    		  year=year-1;
	    	    	  
	    	      }
	        System.out.println(year);
	    			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INC_SANC_TRN " +
"SET IS_INCREMENT_EFFECTED = ?, " +
"  UPDATED_BY_USER_ID      = ?, " +
"  UPDATED_DATE            =  now(), " +
" PROCESS_FLOW_ID       = ?,OFFICE_ID=?,DATE_EFFECTIVE_FROM=TO_DATE(?,'DD/MM/YYYY'),BASIC_PAY_VALUE = ?, REVISED_PAY_VALUE = ? , SAN_PROC_DATE=to_date(?,'dd/mm/yyyy'), SANC_PROC_NO=?  where EMPLOYEE_ID=? " +
"AND YEAR_OF_INCREMENT     =? " +
"AND INCREMENT_QTR         =? " +
"AND ACCOUNTING_UNIT_ID    =?" );
	    			
	    	    	
	    	    	ps.setString(1, inc_san);
	    		    ps.setString(2, updatedby);	
	    		    ps.setString(3, "CR");	
	    		    ps.setInt(4,off_id);
	    		    ps.setString(5,effect_date);
	    		    ps.setInt(6,basic_pay_value);
	    		    ps.setInt(7,revised_pay_value);
	    		    ps.setString(8, san_pro_date);
	    		    ps.setString(9, san_pro_no);
	    		    ps.setInt(10, emp_id);
	    		    ps.setInt(11, year);
	    	    	ps.setInt(12,inc_quarter);
	    		    ps.setInt(13, unit_id);
	    		    ps.executeUpdate();	
	    		   con.commit();
	    		  cnt++;
//	    		}
	    		System.out.println("Record already in db");
		    
		        if(cnt>0)
		        xml=xml+"<flag>success</flag>";
		        else
		        	xml=xml+"<flag>failure</flag>";
//		        ps.close();
//		        con.commit();
		    } catch (Exception e) {
		    	xml=xml+"<flag>failure</flag>";
		        e.printStackTrace();
		    }

		}
		if(command.equalsIgnoreCase("validate")){
			  xml = xml+"<command>validate</command>";
			    try {
			    	
				       
			        emp_id=Integer.parseInt(request.getParameter("emp_id"));
			       // inc_san=Integer.parseInt(request.getParameterValues("inc_san"));
			        inc_san=request.getParameter("inc_sanc");
			        int unit_id=Integer.parseInt(request.getParameter("unit_code"));
				int off_id=Integer.parseInt(request.getParameter("off_id"));			
//					int group_id=Integer.parseInt(request.getParameter("group_id"));			
//					int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));				
					int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
					String san_pro_no=request.getParameter("san_pro_no");
					String san_pro_date =request.getParameter("san_pro_date");
					String effect_date=request.getParameter("effect_date");
					int basic_pay_value=Integer.parseInt(request.getParameter("basic_pay_value"));
					int revised_pay_value=Integer.parseInt(request.getParameter("revised_pay_value"));
				      if(month==1 || month==2 || month==3)
		    	      {
		    	    	  if(inc_quarter==4)
		    	    		  year=year-1;
		    	    	  
		    	      }
		        System.out.println(year);
		    			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INC_SANC_TRN " +
	"SET IS_INCREMENT_EFFECTED = ?, " +
	"  UPDATED_BY_USER_ID      = ?, " +
	"  UPDATED_DATE            =  now(), " +
	" PROCESS_FLOW_ID       = ?,OFFICE_ID=?,DATE_EFFECTIVE_FROM=TO_DATE(?,'DD/MM/YYYY'),BASIC_PAY_VALUE = ?, REVISED_PAY_VALUE = ? , SAN_PROC_DATE=to_date(?,'dd/mm/yyyy'), SANC_PROC_NO=?   where EMPLOYEE_ID=? " +
	"AND YEAR_OF_INCREMENT     =? " +
	"AND INCREMENT_QTR         =? " +
	"AND ACCOUNTING_UNIT_ID    =?" );
		    			
		    	    	
		    			ps.setString(1, inc_san);
		    		    ps.setString(2, updatedby);	
		    		    ps.setString(3, "FR");	
		    		    ps.setInt(4,off_id);
		    		    ps.setString(5,effect_date);
		    		    ps.setInt(6,basic_pay_value);
		    		    ps.setInt(7,revised_pay_value);
		    		    ps.setString(8, san_pro_date);
		    		    ps.setString(9, san_pro_no);
		    		    ps.setInt(10, emp_id);
		    		    ps.setInt(11, year);
		    	    	ps.setInt(12,inc_quarter);
		    		    ps.setInt(13, unit_id);
		    		    ps.executeUpdate();	
		    		   con.commit();
		    		  cnt++;
//		    		}
		    		System.out.println("Record already in db");
			    
			        if(cnt>0)
			        xml=xml+"<flag>success</flag>";
			        else
			        	xml=xml+"<flag>failure</flag>";
//			        ps.close();
//			        con.commit();
			    } catch (Exception e) {
			    	xml=xml+"<flag>failure</flag>";
			        e.printStackTrace();
			    }
		}

if(command.equalsIgnoreCase("getRecords")){
	 xml = xml+"<command>getRecords</command>";
	 int inc_quarter=Integer.parseInt(request.getParameter("inc_quarter"));
     if(month==1 || month==2 || month==3)
     {
   	  if(inc_quarter==4)
   		  year=year-1;
   	  
     }
System.out.println(year);

	try {
		ps=con.prepareStatement("select EMPLOYEE_ID,SANC_PROC_NO,SAN_PROC_DATE,to_char(DATE_EFFECTIVE_FROM,'DD/MM/YYYY') AS DATE_EFFECTIVE_FROM ,IS_INCREMENT_EFFECTED,PROCESS_FLOW_ID from HRM_PAY_EMP_INC_SANC_TRN where INCREMENT_QTR=? and  YEAR_OF_INCREMENT=?  ");
		ps.setInt(1,inc_quarter);
		ps.setInt(2, year);
		result=ps.executeQuery();
		while(result.next()){
			xml=xml+"<count>";
			 xml=xml+"<SANC_PROC_NO>"+result.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
			 java.sql.Date h_date=result.getDate("SAN_PROC_DATE");
				SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
			    
			    System.out.println(dateF.format(h_date));
			 xml=xml+"<SAN_PROC_DATE>"+dateF.format(h_date)+"</SAN_PROC_DATE>";
			 xml=xml+"<EMPLOYEE_ID>"+result.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
			 xml=xml+"<IS_INCREMENT_EFFECTED>"+result.getString("IS_INCREMENT_EFFECTED")+"</IS_INCREMENT_EFFECTED>";
			 xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			 xml=xml+"<DATE_EFFECT>"+result.getString("DATE_EFFECTIVE_FROM")+"</DATE_EFFECT>";
			 
			 xml=xml+"</count>";
			 cnt++;
		}
		if(cnt>0)
			 xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>failure</flag>";
			
	} catch (SQLException e) {
		xml=xml+"<flag>failure</flag>";
		e.printStackTrace();
	}
}

	
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
