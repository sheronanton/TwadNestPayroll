package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class Hrm_LTA_Sanction_Mst extends HttpServlet {
	String command = "";
	String xml = "";
	int slno=0;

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
		if(command.equalsIgnoreCase("details")){
			
			System.out.println("Exsisting details");		
			xml=xml+"<command>details</command>";
			try{
				int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
				int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));			
				//String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
				int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
				int DESIGNATION_ID=0;
				int slno_no=Integer.parseInt(request.getParameter("slno_no"));
				
				
				String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			
				String query="SELECT DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING WHERE EMPLOYEE_ID=?";
				ps=con.prepareStatement(query);
				ps.setInt(1, EMPLOYEE_ID);
				rs=ps.executeQuery();
				if(rs.next())
					DESIGNATION_ID=rs.getInt("DESIGNATION_ID");
				
				if(PAY_ELEMENT_ID.equals("E14") && DESIGNATION_ID!=69)
				{
					xml=xml+"<flag>NOT</flag>";
				}
				else
				{
				ps=con.prepareStatement("SELECT PAY_ELEMENT_VALUE, " +
						"  PROCESS_FLOW_ID, " +
						"  REMARKS " +
						"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
						"WHERE EMPLOYEE_ID =? " +
						"AND SALARY_YEAR   =? " +
						"AND SALARY_MONTH  =? " +
						"AND PAY_ELEMENT_ID=? AND ATTENDANCE_BREAKUP_SLNO=? ");
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );		
	
				ps.setString(4,PAY_ELEMENT_ID );
				ps.setInt(5,slno_no);		
				res=ps.executeQuery();
				if(res.next()){
					
					xml=xml+"<PAY_ELEMENT_VALUE>"+res.getInt("PAY_ELEMENT_VALUE")+"</PAY_ELEMENT_VALUE>";					
					xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";
							
					xml=xml+"<flag>success</flag>";
				}
				
				else{
					xml=xml+"<flag>failure</flag>";
				}
				}
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}
		
		if(command.equalsIgnoreCase("load_grid"))
		{
			xml=xml+"<command>load_grid</command>";
			int c=0;
			int office_id=Integer.parseInt(request.getParameter("acc_unit_for_Office_code"));
			String sql="SELECT a.EMPLOYEE_ID, " +
			"  ename, " +
			"  designation_id, " +
			"  designation, " +
			"  a.LTA_CODE, " +
			"  lta_desc, " +
			"  SANC_PROC_NO, " +
			"  TO_CHAR(SANC_PROC_DATE,'dd/mm/yyyy') AS SANC_PROC_DATE, " +
			"  SANCTIONED_AMOUNT, " +
			"  SANCTION_OFFICE_ID, " +
			"  office_name, " +
			"  a.PAY_ELEMENT_ID, " +
			"  PAY_ELEMENT_NAME, " +
			"  PROCESS_FLOW_ID " +
			"FROM " +
			"  (SELECT EMPLOYEE_ID, " +
			"    LTA_CODE, " +
			"    SANC_PROC_NO, " +
			"    SANC_PROC_DATE, " +
			"    SANCTIONED_AMOUNT, " +
			"    SANCTION_OFFICE_ID, " +
			"    PAY_ELEMENT_ID, " +
			"    PROCESS_FLOW_ID " +
			"  FROM hrm_lta_sanction_mst " +
			"  WHERE employee_id IN " +
			"    (SELECT employee_id " +
			"    FROM hrm_pay_bill_group_emp_link " +
			"    WHERE accounting_for_office_id=? " +
			"    ) " +
			"  )a " +
			"LEFT OUTER JOIN " +
			"  (SELECT employee_id, " +
			"    employee_initial " +
			"    || '.' " +
			"    || employee_name AS ename " +
			"  FROM hrm_mst_employees " +
			"  )b " +
			"ON a.employee_id=b.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT lta_code,lta_desc FROM HRM_LTA_TYPE_MST " +
			"  )c " +
			"ON a.LTA_CODE=c.LTA_CODE " +
			"LEFT OUTER JOIN " +
			"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
			"  )d " +
			"ON a.PAY_ELEMENT_ID=d.PAY_ELEMENT_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT office_id,office_name FROM com_mst_offices " +
			"  )e " +
			"ON a.SANCTION_OFFICE_ID=e.office_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT employee_id,designation_id FROM hrm_emp_current_posting " +
			"  )f " +
			"ON a.employee_id=f.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT designation_id,designation FROM hrm_mst_designations " +
			"  )g " +
			"ON f.designation_id=g.designation_id"

;
			
			try{
				ps=con.prepareStatement(sql);
			ps.setInt(1, office_id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				c++;
				
				xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<ename>"+rs.getString("ename")+"</ename>";
				xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
				
				xml=xml+"<LTA_CODE>"+rs.getString("LTA_CODE")+"</LTA_CODE>";
				xml=xml+"<lta_desc>"+rs.getString("lta_desc")+"</lta_desc>";
				
				xml=xml+"<SANC_PROC_NO>"+rs.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
				xml=xml+"<SANC_PROC_DATE>"+rs.getString("SANC_PROC_DATE")+"</SANC_PROC_DATE>";
				
				xml=xml+"<SANCTIONED_AMOUNT>"+rs.getLong("SANCTIONED_AMOUNT")+"</SANCTIONED_AMOUNT>";
				xml=xml+"<SANCTION_OFFICE_ID>"+rs.getInt("SANCTION_OFFICE_ID")+"</SANCTION_OFFICE_ID>";
				
				xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
				xml=xml+"<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
				xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
				
				
				xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			}
			
			xml=xml+"<count>"+c+"</count>" ;
			if(c>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
			
			}
			
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
			}
			
			
			
		}
		
		if(command.equalsIgnoreCase("retrive_grid_value")){
			xml=xml+"<command>retrive_grid_value</command>";
			
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String pay_element_id=request.getParameter("pay_element_id");
			String lta_type=request.getParameter("lta_type");
			
			
			String sql="SELECT EMPLOYEE_ID, " +
			"  LTA_CODE, " +
			"  SANC_PROC_NO, " +
			"  SANC_PROC_DATE, " +
			"  SANCTIONED_AMOUNT, " +
			"  SANCTION_OFFICE_ID, " +
			"  PROCESS_FLOW_ID, " +
			"  PAY_ELEMENT_ID " +
			"FROM hrm_lta_sanction_mst " +
			"WHERE EMPLOYEE_ID =? " +
			"AND LTA_CODE      =? " +
			"AND PAY_ELEMENT_ID=?"  ;
			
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
		else if(command.equalsIgnoreCase("getpayelement")){
			xml=xml+"<command>getpayelement</command>";

			try{
				String  sub_type=request.getParameter("sub_type");
				System.out.println(sub_type);
				Statement st=con.createStatement();
				String sql="SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='"+sub_type+"'";
				System.out.println(sql);
				res=null;
				 res=st.executeQuery("SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='"+sub_type+"' order by LIST_SEQ_NO ");
				 
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<PAY_ELEMENT_ID>"+res.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
				xml=xml+"<PAY_ELEMENT_NAME>"+res.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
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
		
		else if(command.equalsIgnoreCase("get_pay_element"))
		{
			xml=xml+"<command>get_pay_element</command>";
			String lta_type=request.getParameter("lta_type");
			String sql="";
			int c=0;
			
			if(lta_type.equalsIgnoreCase("HBA"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D11','D13','D15','D18','D20','D22') order by pay_element_name";
			}
			else if(lta_type.equalsIgnoreCase("HBA_INT"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D12','D14','D16','D19','D21','D23') order by pay_element_name";
			}
			else if(lta_type.equalsIgnoreCase("MCA"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D24','D26') order by pay_element_name";
			}
			else if(lta_type.equalsIgnoreCase("MCA_INT"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D25','D27') order by pay_element_name";
			}
			else if(lta_type.equalsIgnoreCase("MA"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D28','D30') order by pay_element_name";
			}
			else if(lta_type.equalsIgnoreCase("MA_INT"))
			{
				sql="select pay_element_id,pay_element_name from hrm_pay_elements_mst where pay_element_id in ('D29','D31') order by pay_element_name";
			}
			try {
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				while(rs.next())
				{
					c++;
					xml=xml+"<pay_element_id>"+rs.getString("pay_element_id")+"</pay_element_id>" ;
					xml=xml+"<pay_element_name>"+rs.getString("pay_element_name")+"</pay_element_name>" ;
				}
				xml=xml+"<count>"+c+"</count>" ;
				if(c>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml=xml+"<flag>failure</flag>";
				System.out.println("exception  is  === "+e);
				e.printStackTrace();
			}
				
		}
//		
//		else if(command.equalsIgnoreCase("empcheck")){
//			xml=xml+"<command>empcheck</command>";
//		}
		else if(command.equalsIgnoreCase("empcheck")){
			
			System.out.println("Employee checking");
			
			xml=xml+"<command>empcheck</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
//				String pay_group_id=request.getParameter("pay_group_id");
//				int pay_sub=Integer.parseInt(request.getParameter("pay_subgroup_id"));
//				int syear=Integer.parseInt(request.getParameter("syear"));
//				int smonth=Integer.parseInt(request.getParameter("smonth"));
				//int office_id=Integer.parseInt(request.getParameter("office_id"));
//				System.out.println(pay_group_id);
				ps=con.prepareStatement("SELECT mst.EMPLOYEE_ID, " +
						"  Emp_Name, " +
						"  Designation " +
						"FROM " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUBGROUP_ID, " +
						"    ACCOUNTING_UNIT_ID " +
						"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
						"  WHERE EMPLOYEE_ID           =? " +
						"  AND ACCOUNTING_UNIT_ID      =?" +
						"  AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"  )mst " +
						"LEFT OUTER JOIN " +
						"  (SELECT Employee_Id, " +
						"    Employee_Prefix " +
						"    || ' ' " +
						"    || Employee_Initial " +
						"    || '.' " +
						"    || Employee_Name AS Emp_Name, " +
						"    Designation, " +
						"    coalesce(list_seq_no,0) AS list_seq_no " +
						"  FROM View_Employee2 " +
						"  )Emp " +
						"ON Emp.Employee_Id=Mst.Employee_Id"
);
				ps.setInt(1,emp_id);
				ps.setInt(2,unit_code);
				ps.setInt(3,acc_off_id);
//				ps.setInt(4,syear);
//				ps.setInt(5,smonth);
				res=ps.executeQuery();
				if(res.next()){		
					
					xml=xml+"<Emp_Name>"+res.getString("Emp_Name")+"</Emp_Name>" ;
					xml=xml+"<Designation>"+res.getString("Designation")+"</Designation>" ;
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
				String pay_group_id=request.getParameter("pay_group_id");
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(smonth);
				res=null;
				ps=con.prepareStatement("SELECT  PAY_PROCESS_ID,PAY_PROCESS_DESC FROM HRM_PAY_REG_BILL_PROCESS_MST where ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and PAY_BILL_GROUP_ID=?" +
						" and PAY_PROCESS_YEAR=? and PAY_PROCESS_MONTH=?");
				ps.setInt(1,cmbOffice_code);
				ps.setInt(2,cmbAcc_UnitCode);
				ps.setString(3,pay_group_id);
				ps.setInt(4,syear);
				ps.setInt(5,smonth);				
				res=ps.executeQuery();
				if(res.next()){
					System.out.println("value is there");
					xml=xml+"<PAY_PROCESS_ID>"+res.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";			
					xml=xml+"<PAY_PROCESS_DESC>"+res.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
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
		ResultSet res = null;
		PreparedStatement ps = null;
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
//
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
		
		int EMPLOYEE_ID=Integer.parseInt(request.getParameter("txtEmployeeid"));
		String lta_type=request.getParameter("lta_type");
		String proceeding_no=request.getParameter("proceeding_no");
		String proceeding_Date=request.getParameter("proceeding_Date");
		Long sanction_amt=Long.parseLong(request.getParameter("sanction_amt"));		
		int sanction_office_id=Integer.parseInt(request.getParameter("sanction_office_id"));
		String pay_elements=request.getParameter("pay_elements");
		
		//int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
		//int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
		//int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
		//int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
		//int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
		//String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
		//String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
		//slno=Integer.parseInt(request.getParameter("pay_elements"));
		
		
		if(command.equalsIgnoreCase("add")){
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>add</command>";
			try{
				//String CR="CR";
//				ps=null;
//				res =null;
//				ps=con.prepareStatement("select max(ATTENDANCE_BREAKUP_SLNO)as slno from HRM_PAY_ELIGIBLE_ALLOWANCES")	;
//			res=ps.executeQuery();
//			if(res.next()){
//				slno=res.getInt("slno");
//			}
//			slno=slno+1;
//				Statement st=con.createStatement();
//			String sql=" INSERT INTO HRM_PAY_EMP_RECOVERY_TRN (" +						
//						
//						"ACCOUNTING_UNIT_ID ," +
//						"  ACCOUNTING_FOR_OFFICE_ID ," +
//						" SALARY_YEAR ," +
//						" SALARY_MONTH ," +
//						"SALARY_PROCESS_ID ," +
//						" PAY_BILL_GROUP_ID ," +
//						"  PAY_BILL_SUBGROUP_ID ," +
//						" EMPLOYEE_ID," +
//						"  PAY_ELEMENT_ID," +
//						" LOAN_ADVANCE_AMOUNT," +
//						"   TOTAL_NO_INSTALMENTS," +
//						"   AMT_RECOVD_UPTO_PRV_MONTH," +
//						"   AMT_TOBE_RECOVD_DUR_MONTH," +
//						" BAL_TO_BE_RECOVERED," +
//						" CURRENT_INST_NO," +
//						" HBA_TYPE," +
//						"ACC_HEAD_CODE ," +
//						"REG_SUBS_AMT ," +
//						"  ARR_SUBS_AMT," +
//						" ARR_SUBS_INST_NO," +
//						" ARR_SUBS_TOT_INST," +
//						" REFUND_AMOUNT," +
//						"  REFUND_INST_NO," +
//						" REFUND_TOT_INST," +
//						"GPF_IMP_1PERC_DA," +
//						" REL_YEAR," +
//						" REL_MONTH," +
//						" PLI_ACCT_NO," +
//						"  LIC_POLICY_NO," +
//						"UPDATED_BY_USER_ID," +
//						"UPDATED_DATE," +
//						" OFFICE_ID," +
//						"   PROCESS_FLOW_ID," +
//						"REMARKS," +
//						"  BRANCH  ) VALUES ("+ ACCOUNTING_UNIT_ID +"," +
//						 ACCOUNTING_FOR_OFFICE_ID  +","+ SALARY_YEAR +"," + SALARY_MONTH  +
//						","+SALARY_PROCESS_ID +	",'"+ PAY_BILL_GROUP_ID  +"','" + PAY_BILL_SUBGROUP_ID +"'," +
//						 EMPLOYEE_ID +" ,'" + PAY_ELEMENT_ID +"'," + LOAN_ADVANCE_AMOUNT +","+ TOTAL_NO_INSTALMENTS + "," +
//						   AMT_RECOVD_UPTO_PRV_MONTH +"," + AMT_TOBE_RECOVD_DUR_MONTH +",	"+ BAL_TO_BE_RECOVERED +
//							","+ CURRENT_INST_NO+",'" + HBA_TYPE +"'," + ACC_HEAD_CODE +"," + REG_SUBS_AMT +"," +
//							  ARR_SUBS_AMT +"," + ARR_SUBS_INST_NO +"," + ARR_SUBS_TOT_INST+"," + REFUND_AMOUNT +", " +
//							","+  REFUND_INST_NO +" ,"+ REFUND_TOT_INST +"," + GPF_IMP_1PERC_DA +"," 
//							+","+ REL_YEAR +"," +
//							","+ REL_MONTH +",''"
//							+ PLI_ACCT_NO +"','"
//							+  LIC_POLICY_NO +"','"
//							+ userid + "','"
//							+ ts  +"'',"
//							+ OFFICE_ID  +","
//						+  CR +"','"
//							+ REMARKS + "','"
//							+ BRANCH + "')";
//						
//				System.out.println(sql);
//				cnt=st.executeUpdate(sql);
//						
				

				
System.out.println("Query Executed");
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_LTA_SANCTION_MST " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    LTA_CODE, " +
						"    SANC_PROC_NO, " +
						"    SANC_PROC_DATE, " +
						"    SANCTIONED_AMOUNT, " +
						"    SANCTION_OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    PAY_ELEMENT_ID " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    'CR', " +
						"    ? " +
						"  )"
);	
				
				ps.setInt(1,EMPLOYEE_ID );
				ps.setString(2,lta_type );
				ps.setString(3,proceeding_no );			
				ps.setString(4, proceeding_Date);
				ps.setLong(5,sanction_amt );
				ps.setInt(6,sanction_office_id );
				
				ps.setString(7,userid );
		
				
				ps.setString(8,pay_elements );
						
				//ps.setString(9,REMARKS );
				
				
				System.out.println("Query Executed");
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
			System.out.println("update");
			xml=xml+"<command>update</command>";
			System.out.println("tes5t");
			try{
				System.out.println("inside try");
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_LTA_SANCTION_MST " +
						"SET SANC_PROC_NO    =?, " +
						"  SANC_PROC_DATE    =to_date(?,'dd/mm/yyyy'), " +
						"  SANCTIONED_AMOUNT =?, " +
						"  SANCTION_OFFICE_ID=?, " +
						"  PROCESS_FLOW_ID   ='MD', " +
						"  UPDATED_BY_USER_ID=?, " +
						"  UPDATED_DATE      =clock_timestamp() " +
						"WHERE EMPLOYEE_ID   = ? " +
						"AND LTA_CODE        = ? " +
						"AND PAY_ELEMENT_ID  = ?"
);
			
				ps.setString(1,proceeding_no );
				
				ps.setString(2,proceeding_Date );
		
				
				ps.setLong(3,sanction_amt );
				//ps.setInt(4,OFFICE_ID );		
				ps.setInt(4,sanction_office_id );
				ps.setString(5,userid );
				ps.setInt(6,EMPLOYEE_ID );
				ps.setString(7,lta_type );		
	
				ps.setString(8,pay_elements);
				//ps.setInt(9,slno );	
				cnt=ps.executeUpdate();
				//System.out.println(amt_to_given+" "+userid+" "+REMARKS+" "+EMPLOYEE_ID+" "+SALARY_YEAR+" "+SALARY_MONTH+" "+PAY_ELEMENT_ID);		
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
		
		if(command.equalsIgnoreCase("validate")){
			cnt=0;
			System.out.println("validate");
			xml=xml+"<command>validate</command>";
			try{
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_LTA_SANCTION_MST " +
						"SET SANC_PROC_NO    =?, " +
						"  SANC_PROC_DATE    =to_date(?,'dd/mm/yyyy'), " +
						"  SANCTIONED_AMOUNT =?, " +
						"  SANCTION_OFFICE_ID=?, " +
						"  PROCESS_FLOW_ID   ='FR', " +
						"  UPDATED_BY_USER_ID=?, " +
						"  UPDATED_DATE      =clock_timestamp() " +
						"WHERE EMPLOYEE_ID   = ? " +
						"AND LTA_CODE        = ? " +
						"AND PAY_ELEMENT_ID  = ?"
);
			
				ps.setString(1,proceeding_no );
				
				ps.setString(2,proceeding_Date );
		
				
				ps.setLong(3,sanction_amt );
				//ps.setInt(4,OFFICE_ID );		
				ps.setInt(4,sanction_office_id );
				ps.setString(5,userid );
				ps.setInt(6,EMPLOYEE_ID );
				ps.setString(7,lta_type );		
	
				ps.setString(8,pay_elements);
				//ps.setInt(9,slno );	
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
		if(command.equalsIgnoreCase("delete")){
		System.out.println("delete");
		xml=xml+"<command>delete</command>";
		try{
			ps=con.prepareStatement("DELETE " +
					"FROM HRM_LTA_SANCTION_MST " +
					"WHERE EMPLOYEE_ID  = ? " +
					"AND LTA_CODE       = ? " +
					"AND PAY_ELEMENT_ID = ?"
);
			ps.setInt(1,EMPLOYEE_ID );
			ps.setString(2,lta_type );					
			ps.setString(3,pay_elements);	
	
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
