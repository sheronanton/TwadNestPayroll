package Servlets.HR.HR1.Payroll.Servlets;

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
public class Hrm_Emp_Rep_Period_Process_Link_Serv extends HttpServlet {
	String command = "";
	String xml = "";
	String [] slno;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		ResultSet result;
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
		if(command.equalsIgnoreCase("getDetails")){
			
			System.out.println("Exsisting details");		
			xml=xml+"<command>getDetails</command>";
			try{
				int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
				int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));	
				int PROCESS_YEAR=Integer.parseInt(request.getParameter("PROCESS_YEAR"));
				int PROCESS_MONTH=Integer.parseInt(request.getParameter("PROCESS_MONTH"));
				//String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
				int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
				//String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
				int	SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
				
				
				
				ps=con.prepareStatement("SELECT Rep_Perd_Breakup_Slno, " +
						"	PROCESS_FLOW_ID ,	" +
						"	REMARKS	,	" +
						"  ASSOCIATED_PAY_BILL_TYPE " +
						"FROM Hrm_Pay_Emp_Rep_Perd_Bill_Link " +
						"WHERE Employee_Id           =? " +
						"AND Salary_Year             =? " +
						"AND Salary_Month            =? ");
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );		
//				ps.setInt(4,PROCESS_YEAR );
//				ps.setInt(5,PROCESS_MONTH );	
//				ps.setInt(6,SALARY_PROCESS_ID );	
				res=ps.executeQuery();
				while(res.next()){
					xml=xml+"<count>";
					xml=xml+"<SL_NO>"+res.getInt("Rep_Perd_Breakup_Slno")+"</SL_NO>";	
					xml=xml+"<BILL_TYPE>"+res.getString("ASSOCIATED_PAY_BILL_TYPE")+"</BILL_TYPE>";	
					xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";
					xml=xml+"</count>";
				
					cnt++;
				}
				{if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
				}
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}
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
				
				int office=Integer.parseInt(request.getParameter("acc_off_id"));

				String sql1="SELECT EMPLOYEE_ID, " +
				"  PAY_BILL_GROUP_ID, " +
				"  PAY_BILL_SUBGROUP_ID, " +
				"  0 AS FLAG " +
				"FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
				"WHERE EMPLOYEE_ID           ="+emp_id+" " +
				"AND ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
				"UNION " +
				"SELECT EMPLOYEE_ID, " +
				"  PAY_BILL_GROUP_ID, " +
				"  PAY_BILL_SUB_GROUP_ID, " +
				"  1 AS FLAG " +
				"FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
				"WHERE EMPLOYEE_ID           ="+emp_id+"  " +
				"AND ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
				"AND PAY_PROCESS_ID         IN " +
				"  (SELECT MAX(PAY_PROCESS_ID) " +
				"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
				"  WHERE ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
				"  AND PAY_PROCESS_STATUS_ID     =1 " +
				"  AND BILL_TYPE_ID              ='REG' " +
				"  )";
				
				String sql="select employee_id,EMPLOYEE_NAME ||'.'||EMPLOYEE_INITIAL as empname,DESIGNATION from VIEW_EMPLOYEE2 where EMPLOYEE_ID="+emp_id;
//				xml="";
//				xml = "<response><command>getEmployee</command>";
				cnt=0;
				try
				{
					ps=con.prepareStatement(sql1);
					rs=ps.executeQuery();
					if(rs.next()){
				
				try{
					
					xml=xml+"<PAY_BILL_GROUP_ID>"+rs.getString("PAY_BILL_GROUP_ID")+"</PAY_BILL_GROUP_ID>";
					xml=xml+"<PAY_BILL_SUBGROUP_ID>"+rs.getString("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>";
					
					ps=null;
					rs=null;
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next()){

						
						xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";					
						xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
						xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
						
						cnt++;
					
					}
					if(cnt>0)
						xml=xml+"<flag>success</flag>";
						else
							xml=xml+"<flag>failure</flag>";
						
					
						
						System.out.println(xml);
					
				}
				catch(Exception e){
				
				}
					}
					else
					{
						xml=xml+"<flag>failure</flag><data>paybill</data>";
					xml=xml+"</response>";
					}
				}
				catch(Exception e){
					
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
				String pay_group_id=request.getParameter("pay_group_id");
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(smonth);
				res=null;
				ps=con.prepareStatement("SELECT  PAY_PROCESS_ID,PAY_PROCESS_DESC,BILL_TYPE_ID FROM HRM_PAY_REG_BILL_PROCESS_MST where ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and PAY_BILL_GROUP_ID=?" +
						" and PAY_PROCESS_YEAR=? and PAY_PROCESS_MONTH=?");
				ps.setInt(1,cmbOffice_code);
				ps.setInt(2,cmbAcc_UnitCode);
				ps.setString(3,pay_group_id);
				ps.setInt(4,syear);
				ps.setInt(5,smonth);				
				res=ps.executeQuery();
				while(res.next()){
					System.out.println("value is there");
					xml=xml+"<PAY_PROCESS_ID>"+res.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";			
					xml=xml+"<PAY_PROCESS_DESC>"+res.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
					xml=xml+"<BILL_TYPE_ID>"+res.getString("BILL_TYPE_ID")+"</BILL_TYPE_ID>";
					xml=xml+"<flag>success</flag>";
				}
				
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}

		else if(command.equalsIgnoreCase("breakup")){
			
			System.out.println("breakup checking");
			
			xml=xml+"<command>breakup</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				String pay_group_id=request.getParameter("pay_group_id");
				String pay_sub=request.getParameter("pay_subgroup_id");
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				//int office_id=Integer.parseInt(request.getParameter("office_id"));
				System.out.println(pay_group_id);
				
					ps=con.prepareStatement("SELECT REP_PERD_BREAKUP_SLNO, " +
							"  FROM_DATE, " +
							"  TO_DATE , " +
							"  ASSOCIATED_PAY_PROCESS_ID , " +
							"  BILL_TYPE_ID " +
							"FROM " +
							"  (SELECT REP_PERD_BREAKUP_SLNO, " +
							"    FROM_DATE, " +
							"    TO_DATE , " +
							"    ASSOCIATED_PAY_PROCESS_ID " +
							"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
							"  WHERE EMPLOYEE_ID       =? " +
							"  AND SALARY_YEAR         =? " +
							"  AND SALARY_MONTH        =? " +
							
							"  )mst " +
							"LEFT OUTER JOIN " +
							"  (SELECT BILL_TYPE_ID,PAY_PROCESS_ID FROM HRM_PAY_REG_BILL_PROCESS_MST " +
							"  )bill " +
							"ON bill.PAY_PROCESS_ID=mst.ASSOCIATED_PAY_PROCESS_ID");
					ps.setInt(1,emp_id);
					ps.setInt(2,syear);
					ps.setInt(3,smonth);
					
					result=ps.executeQuery();
					java.sql.Date h_date;
        			SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
        		    
        		   
					while(result.next()){
						h_date=null;
						xml=xml+"<count>";
						xml=xml+"<slno>"+result.getInt("REP_PERD_BREAKUP_SLNO")+"</slno>" ;
						h_date=result.getDate("FROM_DATE");
						xml=xml+"<FROM_DATE>"+dateF.format(h_date)+"</FROM_DATE>" ;
						h_date=null;
						h_date=result.getDate("TO_DATE");
						xml=xml+"<TO_DATE>"+dateF.format(h_date)+"</TO_DATE>" ;
						xml=xml+"<ASSOCIATED_PAY_PROCESS_ID>"+result.getInt("ASSOCIATED_PAY_PROCESS_ID")+"</ASSOCIATED_PAY_PROCESS_ID>" ;
						xml=xml+"<BILL_TYPE_ID>"+result.getString("BILL_TYPE_ID")+"</BILL_TYPE_ID>" ;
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
		xml="";
xml="<response>";	
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
	try{
		
		
		int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
		int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
		int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
		int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
		int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
		int PROCESS_YEAR=Integer.parseInt(request.getParameter("PROCESS_YEAR"));
		int PROCESS_MONTH=Integer.parseInt(request.getParameter("PROCESS_MONTH"));
		int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
		String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
		String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
		int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));		
		String bill_type=request.getParameter("amt_to_given");
		 //slno=Integer.parseInt(request.getParameterValues("slno"));
		slno=request.getParameterValues("slno");
		 //emp_id=request.getParameterValues("emp_id");
		String REMARKS=request.getParameter("remarks");
		
		if(command.equalsIgnoreCase("add")){
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>add</command>";
			try{
				
				ps=con.prepareStatement("Delete  " +
						"FROM Hrm_Pay_Emp_Rep_Perd_Bill_Link " +
						"WHERE Employee_Id           =? " +
						"AND Salary_Year             =? " +
						"AND Salary_Month            =? " +
						"AND Associated_Process_Year =? " +
						"AND Associated_Process_Month=? " +
						"AND ASSOCIATED_PROCESS_ID=?	"	+
						"AND ASSOCIATED_PAY_BILL_TYPE=?	" +
						"AND PROCESS_FLOW_ID!='FR'	");
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );		
				ps.setInt(4,PROCESS_YEAR );
				ps.setInt(5,PROCESS_MONTH );	
				ps.setInt(6,SALARY_PROCESS_ID );	
				ps.setString(7,bill_type );
				cnt=ps.executeUpdate();

				
System.out.println("Query Executed");
for(int i=0;i<slno.length;i++){
	ps=null;
	ps1=con.prepareStatement("select * from HRM_PAY_EMP_REP_PERD_BILL_LINK where  Employee_Id           =? " +
						"AND Salary_Year             =? " +
						"AND Salary_Month            =? " +
						"AND REP_PERD_BREAKUP_SLNO            =? " );
	ps1.setInt(1, EMPLOYEE_ID);
	ps1.setInt(2,SALARY_YEAR );
	ps1.setInt(3,SALARY_MONTH );	
	ps1.setInt(4,Integer.parseInt(slno[i]) );
	res=ps1.executeQuery();
	if(res.next()){
		cnt++;
	}
	else{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_REP_PERD_BILL_LINK " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    REP_PERD_BREAKUP_SLNO, " +
						"    ASSOCIATED_OFFICE_ID, " +
						"    ACCOUNTING_UNIT_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUBGROUP_ID, " +
						"    ASSOCIATED_PROCESS_YEAR, " +
						"    ASSOCIATED_PROCESS_MONTH, " +
						"    ASSOCIATED_PROCESS_ID, " +
						"    ASSOCIATED_PAY_BILL_TYPE, " +
						"    UPDATED_BY_USER_ID, " +
						"    Updated_Date, " +
						"    Process_Flow_Id, " +
						"    REMARKS " +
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
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )" );	
				
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );			
				ps.setInt(4, Integer.parseInt(slno[i]));
				ps.setInt(5,ACCOUNTING_FOR_OFFICE_ID );
				ps.setInt(6,ACCOUNTING_UNIT_ID );	
				ps.setString(7,PAY_BILL_GROUP_ID );
				ps.setString(8,PAY_BILL_SUBGROUP_ID );
				ps.setInt(9,PROCESS_YEAR );
				ps.setInt(10,PROCESS_MONTH );
				ps.setInt(11,SALARY_PROCESS_ID );
				ps.setString(12,bill_type );
				ps.setString(13,userid );
		
				
				ps.setString(14,"CR" );
						
				ps.setString(15,REMARKS );
				
				
				System.out.println("Query Executed");
				cnt=ps.executeUpdate();	
}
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
//		if(command.equalsIgnoreCase("update")){
//			cnt=0;
//			System.out.println("update");
//			xml=xml+"<command>update</command>";
//			System.out.println("tes5t");
//			try{
//				System.out.println("inside try");
//				ps=null;
//				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_REP_PERD_BILL_LINK Set  " +
//						" ASSOCIATED_PROCESS_YEAR  = ?," +
//						" ASSOCIATED_PROCESS_MONTH = ?," +
//						" ASSOCIATED_PROCESS_ID    =?," +
//						" ASSOCIATED_PAY_BILL_TYPE = ?," +
//						" UPDATED_BY_USER_ID       = ?," +
//						" UPDATED_DATE             = clock_timestamp()," +
//						" PROCESS_FLOW_ID          = ?," +
//						" Remarks                  = ? " +
//						" WHERE EMPLOYEE_ID            = ? " +
//						" AND SALARY_YEAR              = ? " +
//						" And Salary_Month             = ? " +
//						" AND REP_PERD_BREAKUP_SLNO    = ? " );
//			
//				ps.setInt(1,PROCESS_YEAR );
//				ps.setInt(2,PROCESS_MONTH );
//				ps.setInt(3,SALARY_PROCESS_ID );
//				ps.setString(4,bill_type );
//				ps.setString(5,userid );
//				ps.setString(6,"CR" );
//				ps.setString(7,REMARKS );
//				ps.setInt(8,EMPLOYEE_ID );
//				ps.setInt(9,SALARY_YEAR );
//				ps.setInt(10,SALARY_MONTH );			
//				ps.setInt(11, slno);	
//				
//				cnt=ps.executeUpdate();
//				
//			if(cnt>0)
//				xml=xml+"<flag>success</flag>";
//			else
//				xml=xml+"<flag>failure</flag>";
//		}
//		catch(Exception e){
//			xml=xml+"<flag>failure</flag>";
//			System.out.println("ERROR "+e);
//		}
//		}
		
		if(command.equalsIgnoreCase("validate")){
			cnt=0;
			System.out.println("validate");
			xml=xml+"<command>validate</command>";
			try{
				
				ps=con.prepareStatement("Delete  " +
						"FROM Hrm_Pay_Emp_Rep_Perd_Bill_Link " +
						"WHERE Employee_Id           =? " +
						"AND Salary_Year             =? " +
						"AND Salary_Month            =? " +
						"AND Associated_Process_Year =? " +
						"AND Associated_Process_Month=? " +
						"AND ASSOCIATED_PROCESS_ID=?	"	+
						"AND ASSOCIATED_PAY_BILL_TYPE=?	" +
						"AND PROCESS_FLOW_ID!='FR'	");
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );		
				ps.setInt(4,PROCESS_YEAR );
				ps.setInt(5,PROCESS_MONTH );	
				ps.setInt(6,SALARY_PROCESS_ID );	
				ps.setString(7,bill_type );
				cnt=ps.executeUpdate();

				
System.out.println("Query Executed");
for(int i=0;i<slno.length;i++){
	ps=null;
	ps1=con.prepareStatement("select * from HRM_PAY_EMP_REP_PERD_BILL_LINK where  Employee_Id           =? " +
						"AND Salary_Year             =? " +
						"AND Salary_Month            =? " +
						"AND REP_PERD_BREAKUP_SLNO            =? " );
	ps1.setInt(1, EMPLOYEE_ID);
	ps1.setInt(2,SALARY_YEAR );
	ps1.setInt(3,SALARY_MONTH );	
	ps1.setInt(4,Integer.parseInt(slno[i]) );
	res=ps1.executeQuery();
	if(res.next()){
		cnt++;
	}
	else{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_REP_PERD_BILL_LINK " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    REP_PERD_BREAKUP_SLNO, " +
						"    ASSOCIATED_OFFICE_ID, " +
						"    ACCOUNTING_UNIT_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUBGROUP_ID, " +
						"    ASSOCIATED_PROCESS_YEAR, " +
						"    ASSOCIATED_PROCESS_MONTH, " +
						"    ASSOCIATED_PROCESS_ID, " +
						"    ASSOCIATED_PAY_BILL_TYPE, " +
						"    UPDATED_BY_USER_ID, " +
						"    Updated_Date, " +
						"    Process_Flow_Id, " +
						"    REMARKS " +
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
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )" );	
				
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );			
				ps.setInt(4, Integer.parseInt(slno[i]));
				ps.setInt(5,ACCOUNTING_FOR_OFFICE_ID );
				ps.setInt(6,ACCOUNTING_UNIT_ID );	
				ps.setString(7,PAY_BILL_GROUP_ID );
				ps.setString(8,PAY_BILL_SUBGROUP_ID );
				ps.setInt(9,PROCESS_YEAR );
				ps.setInt(10,PROCESS_MONTH );
				ps.setInt(11,SALARY_PROCESS_ID );
				ps.setString(12,bill_type );
				ps.setString(13,userid );
		
				
				ps.setString(14,"FR" );
						
				ps.setString(15,REMARKS );
				
				
				System.out.println("Query Executed");
				cnt=ps.executeUpdate();	
}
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
		if(command.equalsIgnoreCase("delete")){
		System.out.println("delete");
		xml=xml+"<command>delete</command>";
		try{
			for(int i=0;i<slno.length;i++){
			ps=con.prepareStatement(" DELETE " +
					" FROM HRM_PAY_EMP_REP_PERD_BILL_LINK " +
					" WHERE EMPLOYEE_ID         = ? " +
					" AND SALARY_YEAR           = ? " +
					" AND SALARY_MONTH          = ? " +
					" AND REP_PERD_BREAKUP_SLNO = ? ");
			ps.setInt(1,EMPLOYEE_ID );
			ps.setInt(2,SALARY_YEAR );
			ps.setInt(3,SALARY_MONTH );		

			ps.setInt(4,Integer.parseInt(slno[i]) );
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
