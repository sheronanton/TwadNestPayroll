package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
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


@SuppressWarnings("serial")
public class hrm_emp_paybill_group_entry extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		int cnt=0;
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
		if(command.equalsIgnoreCase("getsupgroup")){
			xml=xml+"<command>getsubgroup</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			System.out.println(group_id);
			try{
			ps=con.prepareStatement("select  PAY_BILL_SUBGROUP_ID,PAY_BILL_SUB_GROUP_DESC from HRM_PAY_BILL_SUBGROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and  PAY_BILL_GROUP_ID=? order by PAY_BILL_SUBGROUP_ID");
			ps.setInt(1,off_id );
			ps.setInt(2,unit_id );
			ps.setString(3,group_id );
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<sub_id>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</sub_id>";
				xml=xml+"<sub_desc>"+res.getString("PAY_BILL_SUB_GROUP_DESC")+"</sub_desc>";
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
		else if(command.equalsIgnoreCase("empcheck")){
			
			System.out.println("Employee checking");		
			xml=xml+"<command>empcheck</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
				System.out.println(emp_id);
				System.out.println(txtOffId);
				ps=con.prepareStatement("select EMPLOYEE_ID from  HRM_PAY_BILL_GROUP_EMP_LINK where  EMPLOYEE_ID=?");
				ps.setInt(1,emp_id);
				res=ps.executeQuery();
				if(res.next()){
					System.out.println("Emp_link");
					xml=xml+"<EMPLOYEE_STATUS_ID>another</EMPLOYEE_STATUS_ID>";
					xml=xml+"<flag>success</flag>";
				}
				else{
					String Status="";
					res=null;
					ps=null;
	//				ps=con.prepareStatement("select hrm_pay_check_emp_data(?) as datas from dual");
					ps=con.prepareStatement("select hrm_pay_check_emp_data(?) as datas ");
					ps.setInt(1,emp_id);
					res=ps.executeQuery();
					if(res.next()){
						Status=res.getString("datas");
					}
					System.out.println("Status "+Status);
                       if(Status.equalsIgnoreCase("Y")){               	   
                    	   
                    	
                    		   ps=con.prepareStatement("select EMPLOYEE_ID,hrm_pay_get_control_id(OFFICE_ID) AS OFFICE_ID,PROCESS_FLOW_STATUS_ID from HRM_EMP_CURRENT_POSTING  where EMPLOYEE_ID=? ");
       						ps.setInt(1,emp_id);
//       						ps.setInt(2,txtOffId);				
       						res=ps.executeQuery();
       						if(res.next()){
       							//System.out.println("welcome to if loop");
       							xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
       							xml=xml+"<OFFICE_ID>"+res.getInt("OFFICE_ID")+"</OFFICE_ID>";
       							//xml=xml+"<EMPLOYEE_STATUS_ID>"+res.getString("EMPLOYEE_STATUS_ID")+"</EMPLOYEE_STATUS_ID>";
       							xml=xml+"<EMPLOYEE_STATUS_ID>"+res.getString("PROCESS_FLOW_STATUS_ID")+"</EMPLOYEE_STATUS_ID>";
       							xml=xml+"<flag>success</flag>";
                    	   
       							}
                       }
					else{
						System.out.println("LpC");
						xml=xml+"<EMPLOYEE_STATUS_ID>lpc</EMPLOYEE_STATUS_ID>";
						xml=xml+"<flag>success</flag>";
					}
				}
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}
		
		
else if(command.equalsIgnoreCase("details")){
			
			System.out.println("Exsisting details");		
			xml=xml+"<command>details</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int acc_unit_id=Integer.parseInt(request.getParameter("acc_unit_id"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				System.out.println(emp_id);
				System.out.println(acc_unit_id);
				System.out.println(acc_off_id);
				ps=con.prepareStatement("SELECT   PAY_BILL_GROUP_ID, PAY_BILL_SUBGROUP_ID, DATE_EFFECTIVE_FROM,  " +
						" PROCESS_FLOW_ID, REMARKS FROM HRM_PAY_BILL_GROUP_EMP_LINK  where EMPLOYEE_ID=? and ACCOUNTING_UNIT_ID=? and ACCOUNTING_FOR_OFFICE_ID=?");
				ps.setInt(1,emp_id);
				ps.setInt(2,acc_unit_id);	
				ps.setInt(3,acc_off_id);
				res=ps.executeQuery();
				if(res.next()){
					
					xml=xml+"<PAY_BILL_GROUP_ID>"+res.getString("PAY_BILL_GROUP_ID")+"</PAY_BILL_GROUP_ID>";
					xml=xml+"<PAY_BILL_SUBGROUP_ID>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>";
					java.sql.Date h_date=res.getDate("DATE_EFFECTIVE_FROM");
					SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
				    
				    System.out.println(dateF.format(h_date));
					xml=xml+"<DATE_EFFECTIVE_FROM>"+dateF.format(h_date)+"</DATE_EFFECTIVE_FROM>";
					xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";
					xml=xml+"<flag>success</flag>";
				}
				else{
					xml=xml+"<flag>failure</flag>";
				}
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}
		
		
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		PreparedStatement ps3 = null;
		PreparedStatement ps4 = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
	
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
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
	try{
		int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
		System.out.println("officeid:"+txtOffId);
		int payprocessid =0;
		int acc_unit_id=Integer.parseInt(request.getParameter("acc_unit_id"));
		int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
		String pay_group_id=request.getParameter("pay_group_id");
		String pay_subgroup_id=request.getParameter("pay_subgroup_id");

		
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		String effective_date=request.getParameter("effective_date");
		String remark=request.getParameter("remark");
		if(command.equalsIgnoreCase("add")){
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>add</command>";
			try{
				PreparedStatement ps31=null;
				String sql="";
				sql="delete from HRM_PAY_BILL_GROUP_EMP_LINK where employee_id="+emp_id;
				ps31=con.prepareStatement(sql);
			int i=ps31.executeUpdate();
				ps=con.prepareStatement("INSERT INTO HRM_PAY_BILL_GROUP_EMP_LINK (" +
						"   EMPLOYEE_ID,  ACCOUNTING_UNIT_ID,ACCOUNTING_FOR_OFFICE_ID, PAY_BILL_GROUP_ID," +
						" PAY_BILL_SUBGROUP_ID, DATE_EFFECTIVE_FROM, UPDATED_BY_USER_ID, UPDATED_DATE," +
						" PROCESS_FLOW_ID, REMARKS )VALUES  (?,?,?,?,?,to_date(?,'dd/MM/yyyy'),?,?,?,?)");
				ps.setInt(1, emp_id);
				ps.setInt(2, acc_unit_id);
				ps.setInt(3, acc_off_id);
				ps.setString(4, pay_group_id);
				ps.setString(5, pay_subgroup_id);
				ps.setString(6, effective_date);
				ps.setString(7, userid);
				ps.setTimestamp(8, ts);
				ps.setString(9, "FR");
				ps.setString(10, remark);
				cnt=ps.executeUpdate();				
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
		}
		catch(Exception e){
			xml=xml+"<flag>failure</flag>";
			System.out.println("ERROR "+e);
		}
		}
		if(command.equalsIgnoreCase("update")){
			cnt=0;
			System.out.println("UPDATE");
			xml=xml+"<command>update</command>";
			String newpay_group_id=request.getParameter("newpay_group_id");
			String newpay_subgroup_id=request.getParameter("newpay_subgroup_id");
			System.out.println(pay_group_id);
			System.out.println(pay_subgroup_id);
			System.out.println(newpay_group_id);
			System.out.println(newpay_subgroup_id);
			int newprocid=0;
			int syear =0;
			int smonth=0;
			try{
				
				  CallableStatement call1=con.prepareCall("call hrm_pay_emp_change_bill_group(?,?,?,?,?,?,?)");
			      call1.setInt(1,txtOffId);
			      call1.setString(2,pay_group_id);
			      call1.setString(3,pay_subgroup_id);
			      call1.setInt(4,emp_id);
			      call1.setString(5,newpay_group_id);
			      call1.setString(6,newpay_subgroup_id);	        
			      call1.setString(7,effective_date);	        
			      call1.execute();
			      
			      cnt++;
				/**	ps = con.prepareStatement("SELECT PAY_PROCESS_YEAR, " +
						"  PAY_PROCESS_MONTH, " +
						"  PAY_PROCESS_ID " +
						"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"WHERE PAY_PROCESS_ID = " +
						"  (SELECT MAX(PAY_PROCESS_ID) AS PAY_PROCESS_ID " +
						"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
						"  WHERE PAY_BILL_GROUP_ID      = ? " +
						"  AND pay_process_status_id   != 7 " +
						"  AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						"  AND BILL_TYPE_ID             ='REG' " +
						"  )");
				ps.setString(1, pay_group_id);
				ps.setInt(2, txtOffId);
				result = ps.executeQuery();
				if(result.next())
				{
					payprocessid = result.getInt("PAY_PROCESS_ID");
					syear = result.getInt("PAY_PROCESS_YEAR");
					smonth = result.getInt("PAY_PROCESS_MONTH");
					System.out.println("Process id:"+payprocessid);
				}
				
				newprocid=0;
				ps = con.prepareStatement("select max(PAY_PROCESS_ID) as PAY_PROCESS_ID from HRM_PAY_REG_BILL_PROCESS_MST where PAY_BILL_GROUP_ID = ? and pay_process_status_id != 7 and ACCOUNTING_FOR_OFFICE_ID = ? AND BILL_TYPE_ID='REG' AND PAY_PROCESS_YEAR=? AND PAY_PROCESS_MONTH=?");
				
				ps.setString(1, newpay_group_id);
				ps.setInt(2, txtOffId);
				ps.setInt(3, syear);
				ps.setInt(4, smonth);
				result = ps.executeQuery();
				if(result.next())
				{
					newprocid = result.getInt("PAY_PROCESS_ID");
					System.out.println("newprocid :"+newprocid);
				}
				
				
				ps1 = con.prepareStatement("Update HRM_PAY_BILL_GROUP_EMP_LINK set PAY_BILL_GROUP_ID=?, PAY_BILL_SUBGROUP_ID=?, DATE_EFFECTIVE_FROM=to_date(?,'dd/MM/yyyy'), UPDATED_BY_USER_ID=?, UPDATED_DATE=?, PROCESS_FLOW_ID=?, REMARKS=? where EMPLOYEE_ID=?");
				ps1.setString(1, newpay_group_id);
				ps1.setString(2, newpay_subgroup_id);
				ps1.setString(3, effective_date);
				ps1.setString(4, userid);
				ps1.setTimestamp(5, ts);
				ps1.setString(6, "CR");
				ps1.setString(7, remark);
				ps1.setInt(8, emp_id);
				cnt=ps1.executeUpdate();
				System.out.println("COUNT :"+cnt);
				if(newprocid>0)
				{
					
					ps2 = con.prepareStatement("Update HRM_PAY_REG_BILL_PROC_INCLSN set PAY_BILL_GROUP_ID=?, PAY_BILL_SUB_GROUP_ID=?, UPDATED_BY_USER_ID=?, UPDATED_DATE=?, PROCESS_FLOW_ID=?,PAY_PROCESS_ID="+newprocid+" where EMPLOYEE_ID=? and PAY_PROCESS_ID=?");
					ps2.setString(1, newpay_group_id);
					ps2.setString(2, newpay_subgroup_id);
					ps2.setString(3, userid);
					ps2.setTimestamp(4, ts);
					ps2.setString(5, "CR");
					ps2.setInt(6, emp_id);
					ps2.setInt(7, payprocessid);
					ps2.executeUpdate();
					
				ps1 = con.prepareStatement("Update HRM_PAY_EMP_EARNINGS_TRN set PAY_BILL_GROUP_ID=?, PAY_BILL_SUBGROUP_ID=?, UPDATED_BY_USER_ID=?, UPDATED_DATE=?, PROCESS_FLOW_ID=?, REMARKS=?,SALARY_PROCESS_ID="+newprocid+" where EMPLOYEE_ID=? and SALARY_PROCESS_ID=?");
				ps1.setString(1, newpay_group_id);
				ps1.setString(2, newpay_subgroup_id);
				ps1.setString(3, userid);
				ps1.setTimestamp(4, ts);
				ps1.setString(5, "CR");
				ps1.setString(6, remark);
				ps1.setInt(7, emp_id);
				ps1.setInt(8, payprocessid);
				ps1.executeUpdate();
				
				ps1 = con.prepareStatement("Update HRM_PAY_EMP_RECOVERY_SCHEDULE set PAY_BILL_GROUP_ID=?, PAY_BILL_SUBGROUP_ID=?, UPDATED_BY_USER_ID=?, UPDATED_DATE=?, PROCESS_FLOW_ID=?, REMARKS=?,SALARY_PROCESS_ID="+newprocid+" where EMPLOYEE_ID=? and SALARY_PROCESS_ID=?");
				ps1.setString(1, newpay_group_id);
				ps1.setString(2, newpay_subgroup_id);
				ps1.setString(3, userid);
				ps1.setTimestamp(4, ts);
				ps1.setString(5, "CR");
				ps1.setString(6, remark);
				ps1.setInt(7, emp_id);
				ps1.setInt(8, payprocessid);
				ps1.executeUpdate();
				
				ps1 = con.prepareStatement("Update HRM_PAY_EMP_RECOVERY_TRN set PAY_BILL_GROUP_ID=?, PAY_BILL_SUBGROUP_ID=?, UPDATED_BY_USER_ID=?, UPDATED_DATE=?, PROCESS_FLOW_ID=?, REMARKS=?,SALARY_PROCESS_ID="+newprocid+" where EMPLOYEE_ID=? and SALARY_PROCESS_ID=?");
				ps1.setString(1, newpay_group_id);
				ps1.setString(2, newpay_subgroup_id);
				ps1.setString(3, userid);
				ps1.setTimestamp(4, ts);
				ps1.setString(5, "CR");
				ps1.setString(6, remark);
				ps1.setInt(7, emp_id);
				ps1.setInt(8, payprocessid);
				ps1.executeUpdate();
				
				
				
				ps2 = con.prepareStatement("UPDATE HRM_PAY_EMP_EARNINGS_BREAKUP SET SALARY_PROCESS_ID  = ? , PAY_BILL_GROUP_ID  = ? , PAY_BILL_SUBGROUP_ID = ? " +
						" WHERE  SALARY_PROCESS_ID        = ? AND EMPLOYEE_ID              = ?");
				ps2.setInt(1, newprocid);
				ps2.setString(2, newpay_group_id);
				ps2.setString(3, newpay_subgroup_id);				
				ps2.setInt(4, emp_id);
				ps2.setInt(5, payprocessid);
				ps2.executeUpdate();
				
				
				ps2 = con.prepareStatement("UPDATE HRM_PAY_EMP_REP_PERD_BILL_LINK " +
						"SET PAY_BILL_GROUP_ID     = ? , " +
						"  PAY_BILL_SUBGROUP_ID    = ? , " +
						"  ASSOCIATED_PROCESS_ID   = ? , " +
						"  UPDATED_BY_USER_ID      = ? , " +
						"  UPDATED_DATE            = ? , " +
						"  PROCESS_FLOW_ID         = ? , " +
						"  REMARKS                 = ? " +
						"WHERE EMPLOYEE_ID         = ? " +
						"AND ASSOCIATED_PROCESS_ID = ?");
		
		ps2.setString(1, newpay_group_id);
		ps2.setString(2, newpay_subgroup_id);
		ps2.setInt(3, newprocid);
		ps2.setString(4, userid);
		ps2.setTimestamp(5, ts);
		ps2.setString(6, "CR");
		ps2.setString(7, "Change Sub Dvn");
		ps2.setInt(8, emp_id);
		ps2.setInt(9, payprocessid);
		ps2.executeUpdate();
				}
				else
				{
					String sql="DELETE FROM HRM_PAY_REG_BILL_PROC_INCLSN WHERE  PAY_PROCESS_ID ="+payprocessid+" AND EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_REP_PERD_BILL_LINK WHERE  ASSOCIATED_PROCESS_ID ="+payprocessid+" AND  EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_EARNINGS_BREAKUP WHERE  SALARY_PROCESS_ID ="+payprocessid+" AND  EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_RECOVERY_TRN WHERE  SALARY_PROCESS_ID ="+payprocessid+"  AND EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_RECOVERY_TRN WHERE  SALARY_PROCESS_ID ="+payprocessid+"  AND EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_RECOVERY_SCHEDULE WHERE  SALARY_PROCESS_ID ="+payprocessid+" AND  EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					sql="DELETE FROM HRM_PAY_EMP_REP_PERD_BREAKUP WHERE  SALARY_YEAR ="+syear+"  AND SALARY_MONTH ="+smonth+" AND  EMPLOYEE_ID   = "+emp_id ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();
					
					
				}
				
				**/
				System.out.println("COUNT :"+cnt);
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
		}
		catch(Exception e){
			xml=xml+"<flag>failure</flag>";
			System.out.println("ERROR "+e);
		}
		}
		if(command.equalsIgnoreCase("delete")){
			cnt=0;
			System.out.println("delete");
			xml=xml+"<command>delete</command>";
			try{
				ps=con.prepareStatement("delete from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID=? and ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=?");
				ps.setInt(1, emp_id);
				ps.setInt(2, acc_off_id);
				ps.setInt(3, acc_unit_id);
				cnt=ps.executeUpdate();				
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
		}
		catch(Exception e){
			xml=xml+"<flag>failure</flag>";
			System.out.println("ERROR "+e);
		}
		}
	}
	catch(Exception e){
		xml=xml+"<flag>failure</flag>";
		System.out.println("ERROR : "+e);
		
	}
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
