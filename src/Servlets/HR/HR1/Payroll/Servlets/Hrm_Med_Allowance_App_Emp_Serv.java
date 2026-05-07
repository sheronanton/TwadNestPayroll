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
public class Hrm_Med_Allowance_App_Emp_Serv extends HttpServlet {
	String command = "";
	String xml = "";
	String [] emp_id;
	String [] med_all;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome Medicals Allowance Servlet");
		Connection con = null;
		ResultSet result = null;
		ResultSet res = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		PreparedStatement ps3 = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
		Calendar cal = Calendar.getInstance();
        int day = cal.get(Calendar.DATE);
  	       int month = cal.get(Calendar.MONTH) + 1;
  	      int year = cal.get(Calendar.YEAR);

		try {

			 LoadDriver driver = new LoadDriver();
			con=driver.getConnection();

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
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			String pay_subgroup_id=request.getParameter("pay_subgroup_id");
			try{
				ps=null;
			ps=con.prepareStatement("SELECT emp.EMPLOYEE_ID, " +
					"  emp_name, " +
					"  DESIGNATION " +
					"FROM ( " +
					"  (SELECT EMPLOYEE_ID " +
					"  FROM Hrm_Pay_Bill_Group_Emp_Link " +
					"  WHERE Accounting_Unit_Id    =? " +
					"  AND Accounting_For_Office_Id=? " +
					"  AND Pay_Bill_Group_Id       =? " +
					"  AND PAY_BILL_SUBGROUP_ID    =? " +
					"  )emp " +
					"JOIN " +
					"  (SELECT employee_id AS emp_id, " +
					"    employee_prefix " +
					"    ||' ' " +
					"    ||employee_initial " +
					"    ||'.' " +
					"    ||employee_name AS emp_name " +
					"  FROM hrm_mst_employees " +
					"  ) ename " +
					"ON emp.EMPLOYEE_ID=ename.emp_id " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
					"  )d_id " +
					"ON emp.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
					"JOIN " +
					"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
					"  )des " +
					"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) " +
					"ORDER BY EMPLOYEE_ID");
			ps.setInt(1,unit_id );
			ps.setInt(2,off_id );
			ps.setString(3,group_id );
			ps.setString(4,pay_subgroup_id );

			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
				xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";			
				xml=xml+"</count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
			}
			catch(Exception e){
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		if(command.equalsIgnoreCase("getdetails")){
			System.out.println("Enter into getdetails");
			xml=xml+"<command>getdetails</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			String pay_subgroup_id=request.getParameter("pay_subgroup_id");
			try{
				ps=null;
			ps=con.prepareStatement("SELECT med.Employee_Id, " +
					"  Med_Allow_Option, " +
					"  EFFECT_FROM,PROCESS_FLOW_ID " +
					"FROM " +
					"  (SELECT Employee_Id " +
					"  FROM Hrm_Pay_Bill_Group_Emp_Link " +
					"  WHERE Accounting_Unit_Id    =? " +
					"  AND Accounting_For_Office_Id=? " +
					"  AND PAY_BILL_GROUP_ID       =? " +
					"  AND PAY_BILL_SUBGROUP_ID    =? " +
					"  )Mst " +
					"JOIN " +
					"  (SELECT Employee_Id, Med_Allow_Option, EFFECT_FROM,PROCESS_FLOW_ID FROM HRM_PAY_MED_ALLOW_MST " +
					"  )med " +
					"ON mst.Employee_Id=med.employee_id order by med.Employee_Id");
			ps.setInt(1,unit_id );
			ps.setInt(2,off_id );
			ps.setString(3,group_id );
			ps.setString(4,pay_subgroup_id );
			res=ps.executeQuery();
			while(res.next()){
				java.sql.Date h_date=res.getDate("EFFECT_FROM");
				SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");			    
			    System.out.println(dateF.format(h_date));
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<med_allowance>"+res.getString("Med_Allow_Option")+"</med_allowance>";
				xml=xml+"<EFFECT_FROM>"+dateF.format(h_date)+"</EFFECT_FROM>";		
				xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				xml=xml+"</count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
			}
			catch(Exception e){
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		if (command.equalsIgnoreCase("add")) {
	        xml = xml+"<command>add</command>";
	        
	        
		    try {
		    
		       
		       
		        emp_id=request.getParameterValues("emp_id");
		        med_all=request.getParameterValues("medical_all");		      
     			String effect_Date=request.getParameter("effect_date");
				
				for(int i=0;i<emp_id.length;i++){
					System.out.println(emp_id[i]);
					System.out.println(med_all[i]);
					
				}
		        for(int i=0;i<emp_id.length;i++){
		        	
		        	ps=con.prepareStatement("select EMPLOYEE_ID,PROCESS_FLOW_ID from HRM_PAY_MED_ALLOW_MST where EMPLOYEE_ID=?");
		        	ps.setInt(1, Integer.parseInt(emp_id[i]));    	    
		        	res=ps.executeQuery();
		        	if(res.next()){
		        		String flow=res.getString("PROCESS_FLOW_ID");
		        		if(flow.equalsIgnoreCase("CR")){
		        		if(med_all[i].equalsIgnoreCase("Y")){
		        			System.out.println("Hello");
		        			ps3=con.prepareStatement("update HRM_PAY_MED_ALLOW_MST set EFFECT_FROM=to_date(?,'dd/mm/yyyy'),UPDATED_BY_USER_ID=?,PROCESS_FLOW_ID='CR',UPDATED_DATE=clock_timestamp() where EMPLOYEE_ID=?" );
			        		ps3.setString(1, effect_Date);
			        		ps3.setString(2, updatedby);
			        		ps3.setInt(3, Integer.parseInt(emp_id[i]));
			        		cnt=ps3.executeUpdate();
			        	}
		        		else
		        		{
		        			ps1=con.prepareStatement("delete from HRM_PAY_MED_ALLOW_MST where EMPLOYEE_ID=?");
		        			ps1.setInt(1, Integer.parseInt(emp_id[i]));
		        			cnt=ps1.executeUpdate();
		        		}
		        		}
		        	}
		        	else{
		        		if(med_all[i].equalsIgnoreCase("Y")){
			        		
			        
		        		ps2=con.prepareStatement("insert into HRM_PAY_MED_ALLOW_MST(EMPLOYEE_ID,MED_ALLOW_OPTION,EFFECT_FROM,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID )values(?,?,to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),'CR')");
		        		ps2.setInt(1, Integer.parseInt(emp_id[i]));
		        		ps2.setString(2, "Y");
		        		ps2.setString(3, effect_Date);
		        		ps2.setString(4, updatedby);
		        		cnt=ps2.executeUpdate();
		        		}
		        	}
		        	
	    	    	
	    	}
	    	
		   
		        
		        System.out.println(cnt);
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
		else if (command.equalsIgnoreCase("validate")) {
	        xml = xml+"<command>add</command>";
	        
	        
		    try {
		    
		       
		       
		        emp_id=request.getParameterValues("emp_id");
		        med_all=request.getParameterValues("medical_all");		      
     			String effect_Date=request.getParameter("effect_date");
				
				for(int i=0;i<emp_id.length;i++){
					System.out.println(emp_id[i]);
					System.out.println(med_all[i]);
					
				}
		        for(int i=0;i<emp_id.length;i++){
		        	
		        	ps=con.prepareStatement("select EMPLOYEE_ID,PROCESS_FLOW_ID from HRM_PAY_MED_ALLOW_MST where EMPLOYEE_ID=?");
		        	ps.setInt(1, Integer.parseInt(emp_id[i]));    	    
		        	res=ps.executeQuery();
		        	if(res.next()){
		        		String flow=res.getString("PROCESS_FLOW_ID");
		        		if(flow.equalsIgnoreCase("CR")){
		        		if(med_all[i].equalsIgnoreCase("Y")){
			        		ps3=con.prepareStatement("update HRM_PAY_MED_ALLOW_MST set EFFECT_FROM=to_date(?,'dd/mm/yyyy'),UPDATED_BY_USER_ID=?,PROCESS_FLOW_ID='FR',UPDATED_DATE=clock_timestamp() where EMPLOYEE_ID=?" );
			        		ps3.setString(1, effect_Date);
			        		ps3.setString(2, updatedby);
			        		ps3.setInt(3, Integer.parseInt(emp_id[i]));
			        		cnt=ps3.executeUpdate();
			        	}
		        		else
		        		{
		        			ps1=con.prepareStatement("delete from HRM_PAY_MED_ALLOW_MST where EMPLOYEE_ID=?");
		        			ps1.setInt(1, Integer.parseInt(emp_id[i]));
		        			cnt=ps1.executeUpdate();
		        		}
		        		}
		        	}
		        	else{
		        		if(med_all[i].equalsIgnoreCase("Y")){
			        		
			        
		        		ps2=con.prepareStatement("insert into HRM_PAY_MED_ALLOW_MST(EMPLOYEE_ID,MED_ALLOW_OPTION,EFFECT_FROM,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID )values(?,?,to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),'FR')");
		        		ps2.setInt(1, Integer.parseInt(emp_id[i]));
		        		ps2.setString(2, "Y");
		        		ps2.setString(3, effect_Date);
		        		ps2.setString(4, updatedby);
		        		cnt=ps2.executeUpdate();
		        		}
		        	}
		        	
	    	    	
	    	}
	    	
		   
		        
		        System.out.println(cnt);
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
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
