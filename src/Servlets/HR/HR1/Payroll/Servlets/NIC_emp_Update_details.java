package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class NIC_emp_Update_details extends HttpServlet {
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
		if(command.equalsIgnoreCase("details")){
			cnt=0;
			System.out.println("Exsisting details");		
			xml=xml+"<command>details</command>";
			try{

				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
	
				int pay_process_id=Integer.parseInt(request.getParameter("pay_process_id"));

			
				
				
				ps=con.prepareStatement("SELECT REMARKS " +						
						"FROM HRM_PAY_EMP_MONTHLY_REMARKS " +
						"WHERE EMPLOYEE_ID     = ? " +
						
						"AND PROCESS_ID = ? "   );
		
		
			
	
						ps.setInt(1,emp_id );
						ps.setInt(2,pay_process_id );

				res=ps.executeQuery();
				if(res.next()){
					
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
		else if(command.equalsIgnoreCase("getcaption")){}
		if(command.equalsIgnoreCase("getsupgroup")){
			xml=xml+"<command>getsubgroup</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			System.out.println(group_id);
			System.out.println(off_id);
			System.out.println(unit_id);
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
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				//String pay_group_id=request.getParameter("pay_group_id");
				//String pay_subgroup_id=request.getParameter("pay_subgroup_id");
				//System.out.println(pay_group_id);
				ps=con.prepareStatement("SELECT EMPLOYEE_ID, " +
						"  emp_name, " +
						"  DESIGNATION,Pay_Bill_Group_Id,PAY_BILL_SUBGROUP_ID " +
						"FROM ( " +
						"  (SELECT Employee_Id ,Pay_Bill_Group_Id,PAY_BILL_SUBGROUP_ID" +
						"  FROM Hrm_Pay_Bill_Group_Emp_Link " +
						"  WHERE Employee_Id           =? " +
						"  AND Accounting_Unit_Id      =? " +
						"  AND Accounting_For_Office_Id=? " +
					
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
				ps.setInt(1,emp_id);
				ps.setInt(2,unit_code);
				ps.setInt(3,acc_off_id);
				//ps.setInt(4,pay_group_id);
				//ps.setInt(5, pay_subgroup_id);
				res=ps.executeQuery();
				if(res.next()){
					xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
					xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<Pay_Bill_Group_Id>"+res.getString("Pay_Bill_Group_Id")+"</Pay_Bill_Group_Id>";
					xml=xml+"<PAY_BILL_SUBGROUP_ID>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>";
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
		else if(command.equalsIgnoreCase("process_id")){
			
			System.out.println("Process id");		
			xml=xml+"<command>processid</command>";
			try{
				int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));			
				int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(smonth);
				res=null;
				ps=con.prepareStatement("SELECT  PAY_PROCESS_ID,PAY_PROCESS_DESC,PROCESS_FLOW_ID FROM HRM_PAY_REG_BILL_PROCESS_MST where ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and PAY_BILL_GROUP_ID=?" +
						" and PAY_PROCESS_YEAR=? and PAY_PROCESS_MONTH=? and PAY_PROCESS_STATUS_ID <> 7");
				ps.setInt(1,cmbOffice_code);
				ps.setInt(2,cmbAcc_UnitCode);
				ps.setInt(3,pay_group_id);
				ps.setInt(4,syear);
				ps.setInt(5,smonth);				
				res=ps.executeQuery();
				while(res.next()){
					System.out.println("value is there");
					xml=xml+"<PAY_PROCESS_ID>"+res.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";			
					xml=xml+"<PAY_PROCESS_DESC>"+res.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
					
					xml=xml+"<flag>success</flag>";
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
	//response.sendRedirect("org/hrms/payroll/jsp/NIC_udates_office_details_recovery_trn.jsp?offid=0&flag=success");
	Connection con = null;
	ResultSet result = null;
	PreparedStatement ps = null;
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

	//response.setContentType("text/xml");
	//response.setHeader("Cache-Control", "no-cache");
	
try{
int i=0;
	String emp_id=request.getParameter("eid").trim();
	String process_id=request.getParameter("procid").trim();
	String txtOffId=request.getParameter("txtOffId").trim();
	String cmbAcc_UnitCode=request.getParameter("cmbAcc_UnitCode").trim();
	String syear=request.getParameter("syear").trim();
	String smonth=request.getParameter("smonth").trim();

System.out.println("emp_id="+emp_id);
System.out.println("process_id="+process_id);
System.out.println("txtOffId="+txtOffId);
System.out.println("cmbAcc_UnitCode="+cmbAcc_UnitCode);
System.out.println("syear="+syear);
System.out.println("smonth="+smonth);

		ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
				"SET ACCOUNTING_UNIT_ID    =?, " +
				"  ACCOUNTING_FOR_OFFICE_ID=?, " +
				"  SALARY_PROCESS_ID       =? " +
				"WHERE EMPLOYEE_ID         =? " +
				"AND SALARY_YEAR           = ? " +
				"AND SALARY_MONTH          =? ");
ps.setInt(1,Integer.parseInt(cmbAcc_UnitCode));
ps.setInt(2,Integer.parseInt(txtOffId));
ps.setInt(3,Integer.parseInt(process_id));
ps.setInt(4,Integer.parseInt(emp_id));
ps.setInt(5,Integer.parseInt(syear));
ps.setInt(6,Integer.parseInt(smonth));
i=ps.executeUpdate();

	
	if(i>0)
		response.sendRedirect("org/hrms/payroll/jsp/NIC_udates_office_details_recovery_trn.jsp?offid=0&flag=success");
	else
		response.sendRedirect("org/hrms/payroll/jsp/NIC_udates_office_details_recovery_trn.jsp?offid=0&flag=failure");
}
catch(Exception e){

	System.out.println(" Test ERROR : "+e);
	
}

}
}
