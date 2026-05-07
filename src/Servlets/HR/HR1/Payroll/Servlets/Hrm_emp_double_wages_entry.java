package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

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
import java.util.StringTokenizer;

import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class Hrm_emp_double_wages_entry extends HttpServlet {

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		int cnt=0;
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

		String xml = "";
		String strCommand = "";
		int sgroup = 0;
		try {
			strCommand = request.getParameter("command");
			System.out.println("assign....." + strCommand);
			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		if(strCommand.equalsIgnoreCase("empcheck")){
			
			System.out.println("Employee checking");
			xml="";
			xml+="<response><command>empcheck</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				String pay_group_id=request.getParameter("pay_group_id");
				String pay_subgroup_id=request.getParameter("pay_subgroup_id");
				System.out.println(pay_group_id);
				ps=con.prepareStatement("select EMPLOYEE_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID=? and ACCOUNTING_UNIT_ID=? and ACCOUNTING_FOR_OFFICE_ID=? and PAY_BILL_GROUP_ID=? and PAY_BILL_SUBGROUP_ID=?");
				ps.setInt(1,emp_id);
				ps.setInt(2,unit_code);
				ps.setInt(3,acc_off_id);
				ps.setString(4,pay_group_id);
				ps.setString(5,pay_subgroup_id);
				
				res=ps.executeQuery();
				if(res.next()){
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
			xml=xml+"</response>";
				 
		}
		else if(strCommand.equalsIgnoreCase("details")){
			xml+="<response><command>details</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int year=Integer.parseInt(request.getParameter("year"));
			int month=Integer.parseInt(request.getParameter("month"));
			res=null;
			try{
			ps=con.prepareStatement("SELECT   to_char(DATE_WORKED_FOR_DBL_WAGES,'dd/mm/yyyy')as DATE_WORKED_FOR_DBL_WAGES,TO_BE_CLAIMED_IN_REG_SUP," +
					"IS_CLAIM_PROCESSED,UPDATED_BY_USER_ID, UPDATED_DATE, PROCESS_FLOW_ID,UPDATED_BY_OFFICE_ID," +
					" REMARKS FROM HRM_PAY_EMP_DOUBLE_WAGES_TRN where EMPLOYEE_ID=? and SALARY_MONTH=? and SALARY_YEAR=?");
			ps.setInt(1, emp_id);
			ps.setInt(2, month);
			ps.setInt(3, year);
			res=ps.executeQuery();
			while(res.next()){
			//	xml=xml+"<NO_OF_DAYS_DBL_WAGE_CLAIMED>"+res.getString("NO_OF_DAYS_DBL_WAGE_CLAIMED")+"</NO_OF_DAYS_DBL_WAGE_CLAIMED>";
				xml=xml+"<DATE_WORKED_FOR_DBL_WAGES>"+res.getString("DATE_WORKED_FOR_DBL_WAGES")+"</DATE_WORKED_FOR_DBL_WAGES>";
				xml=xml+"<TO_BE_CLAIMED_IN_REG_SUP>"+res.getString("TO_BE_CLAIMED_IN_REG_SUP")+"</TO_BE_CLAIMED_IN_REG_SUP>";
				xml=xml+"<IS_CLAIM_PROCESSED>"+res.getString("IS_CLAIM_PROCESSED")+"</IS_CLAIM_PROCESSED>";
				xml=xml+"<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";
				xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				xml=xml+"<flag>success</flag>";
			}
						}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
			}
			xml=xml+"</response>";
		}
		else if(strCommand.equalsIgnoreCase("getpaydetail")){
			xml="";
			res=null;
			xml+="<response><command>getpaydetail</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			try{
				ps=con.prepareStatement("select PAY_BAND,GRADEPAY,BASIC_PAY,SPL_PAY,PP,PP_5 from HRM_PAY_EMP_BASICPAY_VIEW where EMPLOYEE_ID=?");
				ps.setInt(1, emp_id);
			res=ps.executeQuery();
			if(res.next()){
				xml=xml+"<PAY_BAND>"+res.getString("PAY_BAND")+"</PAY_BAND>";
				xml=xml+"<GRADEPAY>"+res.getBigDecimal("GRADEPAY")+"</GRADEPAY>";
				xml=xml+"<BASIC_PAY>"+res.getBigDecimal("BASIC_PAY")+"</BASIC_PAY>";
				xml=xml+"<SPL_PAY>"+res.getBigDecimal("SPL_PAY")+"</SPL_PAY>";
				xml=xml+"<PP>"+res.getBigDecimal("PP")+"</PP>";
				xml=xml+"<PP_5>"+res.getBigDecimal("PP_5")+"</PP_5>";
				cnt++;
			}
			if(cnt>0){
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
			xml=xml+"</response>";
		}
		else if(strCommand.equalsIgnoreCase("holiday")){
			xml="";
			res=null;
			xml+="<response><command>holiday</command>";
			int month=Integer.parseInt(request.getParameter("month"));
			int year=Integer.parseInt(request.getParameter("year"));
			try{
			ps=con.prepareStatement("select HOLIDAY_DATE,HOLIDAY_SLNO,HOLIDAY_DESC from HRM_LEAVE_HOLIDAYS_MST order by HOLIDAY_DATE");
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<HOLIDAY_SLNO>"+res.getInt("HOLIDAY_SLNO")+"</HOLIDAY_SLNO>";
				xml=xml+"<HOLIDAY_DESC>"+res.getString("HOLIDAY_DESC")+"</HOLIDAY_DESC>";
				java.sql.Date h_date=res.getDate("HOLIDAY_DATE");
				SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
			    
			    System.out.println(dateF.format(h_date));
			    xml=xml+"<HOLIDAY_DATE>"+dateF.format(h_date)+"</HOLIDAY_DATE>";
				xml=xml+"</count>";
				cnt++;
			System.out.println(res.getDate("HOLIDAY_DATE"));
			}
			if(cnt>0){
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
			xml=xml+"</response>";
		}
		if(strCommand.equalsIgnoreCase("getsupgroup")){
			xml="<response><command>getsubgroup</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			System.out.println(group_id);
			try{
			ps=con.prepareStatement("select  PAY_BILL_SUBGROUP_ID,PAY_BILL_SUB_GROUP_DESC from HRM_PAY_BILL_SUBGROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and  PAY_BILL_GROUP_ID=?");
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
			xml=xml+"</response>";
		}

		catch(Exception e){
			xml=xml+"<flag>failure</flag>";
			System.out.println("ERROR "+e);
		}
		
	}
		
		System.out.println(xml);
		out.println(xml);
	
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		
		int cnt=0;
		PrintWriter out=response.getWriter();
		String xml="";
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
		xml="";
xml="<response>";	
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String cmd=request.getParameter("command");
		try{			
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String pay_group_id=request.getParameter("pay_group_id");
			int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));
			int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
			String no_of_days=request.getParameter("no_of_days");
			String reg=request.getParameter("regular");
			String claim_val=request.getParameter("claim_val");
			String remark=request.getParameter("remark");
			String holiday=request.getParameter("holiday");
			
			
		if(cmd.equalsIgnoreCase("add")){
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>add</command>";
			try{
				ps=con.prepareStatement("INSERT INTO HRM_PAY_EMP_DOUBLE_WAGES_TRN " +
						" (" +
						" ACCOUNTING_UNIT_ID, ACCOUNTING_FOR_OFFICE_ID,SALARY_YEAR," +
						" SALARY_MONTH," +
						" EMPLOYEE_ID," +
						" PAY_BILL_GROUP_ID," +
						"PAY_BILL_SUB_GROUP_ID," +
						
						" DATE_WORKED_FOR_DBL_WAGES," +
						" TO_BE_CLAIMED_IN_REG_SUP," +
						" IS_CLAIM_PROCESSED," +
						"  UPDATED_BY_USER_ID," +
						" UPDATED_DATE," +
						" PROCESS_FLOW_ID," +
						"UPDATED_BY_OFFICE_ID,REMARKS )VALUES (?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?)");
				StringTokenizer st = new StringTokenizer(holiday);
				while (st.hasMoreTokens()) {
					

				ps.setInt(1, cmbAcc_UnitCode);				
				ps.setInt(2, cmbOffice_code);
				ps.setInt(3, syear);
				ps.setInt(4, smonth);
				ps.setInt(5, txtEmployeeid);
				ps.setString(6, pay_group_id);
				ps.setInt(7, pay_subgroup_id);				
				ps.setString(8, st.nextToken());
				ps.setString(9, reg);
				ps.setString(10, claim_val);
				ps.setString(11,userid);
				ps.setTimestamp(12, ts);
				ps.setString(13, "CR");
				ps.setInt(14, office_id);
				ps.setString(15, remark);
				cnt=ps.executeUpdate();	
				
				}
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
		else if(cmd.equalsIgnoreCase("update")){
			cnt=0;
			System.out.println("update");
			xml=xml+"<command>update</command>";
			try{
				ps1=con.prepareStatement("delete from  HRM_PAY_EMP_DOUBLE_WAGES_TRN where EMPLOYEE_ID=? and SALARY_MONTH=? and SALARY_YEAR=?");
				ps1.setInt(1, txtEmployeeid);
				ps1.setInt(2, smonth);
				ps1.setInt(3, syear);
				ps1.executeUpdate();				
				
				
				ps=con.prepareStatement("INSERT INTO HRM_PAY_EMP_DOUBLE_WAGES_TRN " +
						" (" +
						" ACCOUNTING_UNIT_ID, ACCOUNTING_FOR_OFFICE_ID,SALARY_YEAR," +
						" SALARY_MONTH," +
						" EMPLOYEE_ID," +
						" PAY_BILL_GROUP_ID," +
						"PAY_BILL_SUB_GROUP_ID," +
						
						" DATE_WORKED_FOR_DBL_WAGES," +
						" TO_BE_CLAIMED_IN_REG_SUP," +
						" IS_CLAIM_PROCESSED," +
						"  UPDATED_BY_USER_ID," +
						" UPDATED_DATE," +
						" PROCESS_FLOW_ID," +
						"UPDATED_BY_OFFICE_ID,REMARKS )VALUES (?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?)");
				StringTokenizer st = new StringTokenizer(holiday);
				while (st.hasMoreTokens()) {
					

				ps.setInt(1, cmbAcc_UnitCode);				
				ps.setInt(2, cmbOffice_code);
				ps.setInt(3, syear);
				ps.setInt(4, smonth);
				ps.setInt(5, txtEmployeeid);
				ps.setString(6, pay_group_id);
				ps.setInt(7, pay_subgroup_id);				
				ps.setString(8, st.nextToken());
				ps.setString(9, reg);
				ps.setString(10, claim_val);
				ps.setString(11,userid);
				ps.setTimestamp(12, ts);
				ps.setString(13, "CR");
				ps.setInt(14, office_id);
				ps.setString(15, remark);
				cnt=ps.executeUpdate();	
				}
			System.out.println("query Executed");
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
		else if(cmd.equalsIgnoreCase("delete")){
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>delete</command>";
			try{
				ps=con.prepareStatement("delete from  HRM_PAY_EMP_DOUBLE_WAGES_TRN where EMPLOYEE_ID=? and SALARY_MONTH=? and SALARY_YEAR=?");
				ps.setInt(1, txtEmployeeid);
				ps.setInt(2, smonth);
				ps.setInt(3, syear);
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
		else if(cmd.equalsIgnoreCase("validate")){
			cnt=0;
			System.out.println("validate");
			xml=xml+"<command>validate</command>";
			try{
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_DOUBLE_WAGES_TRN " +
						"SET   " +
						" TO_BE_CLAIMED_IN_REG_SUP    = ?, IS_CLAIM_PROCESSED          = ?" +
						", UPDATED_BY_USER_ID          = ?, UPDATED_DATE                = ?" +
						", PROCESS_FLOW_ID             = ?, UPDATED_BY_OFFICE_ID        = ?" +
						", REMARKS                     = ?" +
						"where EMPLOYEE_ID=? and SALARY_MONTH=? and SALARY_YEAR=? and DATE_WORKED_FOR_DBL_WAGES  = to_date(?,'dd/mm/yyyy')");
				StringTokenizer st = new StringTokenizer(holiday);
				while (st.hasMoreTokens()) {
				
				ps.setString(1, reg);
				ps.setString(2, claim_val);
				ps.setString(3,userid);
				ps.setTimestamp(4, ts);
				ps.setString(5, "FR");
				ps.setInt(6, office_id);
				ps.setString(7, remark);
				ps.setInt(8, txtEmployeeid);
				ps.setInt(9, smonth);
				ps.setInt(10, syear);
				ps.setString(11, st.nextToken());
			cnt=ps.executeUpdate();
				}
			System.out.println("query Executed");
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
			System.out.println("Value Getting Erro"+e);
		}
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
