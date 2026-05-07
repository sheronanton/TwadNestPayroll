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
public class Hrm_Emp_monthly_deduction_Updation extends HttpServlet {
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
			cnt=0;
			System.out.println("Exsisting details");		
			xml=xml+"<command>details</command>";
			try{
				int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
				int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
				int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
				String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
				//String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
				int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
				String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			
				
				
				ps=con.prepareStatement("SELECT LOAN_ADVANCE_AMOUNT, " +
						"  TOTAL_NO_INSTALMENTS, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH, " +
						"  AMT_RECOVD_DUR_MONTH, " +
						"  BAL_TO_BE_RECOVERED, " +
						"  CURRENT_INST_NO, " +
						"  HBA_TYPE, " +
						"  ACC_HEAD_CODE, " +
						"  REG_SUBS_AMT, " +
						"  ARR_SUBS_AMT, " +
						"  ARR_SUBS_INST_NO, " +
						"  ARR_SUBS_TOT_INST, " +
						"  REFUND_AMOUNT, " +
						"  REFUND_INST_NO, " +
						"  REFUND_TOT_INST, " +
						"  GPF_IMP_1PERC_DA, " +
						"  REL_YEAR, " +
						"  REL_MONTH, " +
						"  PLI_ACCT_NO, " +
						"  LIC_POLICY_NO, " +
						"  INSTN_CATEGORY_CODE, " +
						"  INSTN_ID, " +
						"  INSTN_BRANCH_ID, " +
						"  INSTN_OLD_CODE, " +
						"  INSTN_OLD_DESC, " +
						"  PROCESS_FLOW_ID, " +
						"  REMARKS, " +
						"  REF_DOC_NO, " +
						"  REF_DOC_DATE, " +
						"  EFFECTIVE_FROM_YEAR, " +
						"  EFFECTIVE_FROM_MONTH, " +
						"  BAL_INST_NO1, " +
						"  BAL_INST_REC_AMT1, " +
						"  BAL_INST_NO2, " +
						"  BAL_INST_REC_AMT2, " +
						"  BRANCH " +
						"FROM Hrm_Pay_Emp_Recovery_Trn " +
						"WHERE Salary_Year     = ? " +
						"AND Salary_Month      = ? " +
						"AND Salary_Process_Id = ? " +
						"AND Pay_Bill_Group_Id = ? " +
						"AND Employee_Id       = ? " +
						"AND PAY_ELEMENT_ID    = ?"  );
						ps.setInt(1,SALARY_YEAR );
						ps.setInt(2,SALARY_MONTH );
						ps.setInt(3,SALARY_PROCESS_ID );
						ps.setString(4,PAY_BILL_GROUP_ID );				
						ps.setInt(5,EMPLOYEE_ID );
						ps.setString(6,PAY_ELEMENT_ID );

				res=ps.executeQuery();
				if(res.next()){
					
					xml=xml+"<LOAN_ADVANCE_AMOUNT>"+res.getInt("LOAN_ADVANCE_AMOUNT")+"</LOAN_ADVANCE_AMOUNT>";
					xml=xml+"<TOTAL_NO_INSTALMENTS>"+res.getInt("TOTAL_NO_INSTALMENTS")+"</TOTAL_NO_INSTALMENTS>";					
					xml=xml+"<AMT_RECOVD_UPTO_PRV_MONTH>"+res.getInt("AMT_RECOVD_UPTO_PRV_MONTH")+"</AMT_RECOVD_UPTO_PRV_MONTH>";
					xml=xml+"<AMT_TOBE_RECOVD_DUR_MONTH>"+res.getInt("AMT_TOBE_RECOVD_DUR_MONTH")+"</AMT_TOBE_RECOVD_DUR_MONTH>";
					xml=xml+"<AMT_RECOVD_DUR_MONTH>"+res.getInt("AMT_RECOVD_DUR_MONTH")+"</AMT_RECOVD_DUR_MONTH>";
					xml=xml+"<BAL_TO_BE_RECOVERED>"+res.getInt("BAL_TO_BE_RECOVERED")+"</BAL_TO_BE_RECOVERED>";
					xml=xml+"<CURRENT_INST_NO>"+res.getInt("CURRENT_INST_NO")+"</CURRENT_INST_NO>";
					xml=xml+"<HBA_TYPE>"+res.getString("HBA_TYPE")+"</HBA_TYPE>";
					xml=xml+"<ACC_HEAD_CODE>"+res.getInt("ACC_HEAD_CODE")+"</ACC_HEAD_CODE>";
					xml=xml+"<REG_SUBS_AMT>"+res.getInt("REG_SUBS_AMT")+"</REG_SUBS_AMT>";
					xml=xml+"<ARR_SUBS_AMT>"+res.getInt("ARR_SUBS_AMT")+"</ARR_SUBS_AMT>";
					xml=xml+"<ARR_SUBS_INST_NO>"+res.getInt("ARR_SUBS_INST_NO")+"</ARR_SUBS_INST_NO>";
					xml=xml+"<ARR_SUBS_TOT_INST>"+res.getInt("ARR_SUBS_TOT_INST")+"</ARR_SUBS_TOT_INST>";
					xml=xml+"<REFUND_AMOUNT>"+res.getInt("REFUND_AMOUNT")+"</REFUND_AMOUNT>";
					xml=xml+"<REFUND_INST_NO>"+res.getInt("REFUND_INST_NO")+"</REFUND_INST_NO>";
					xml=xml+"<REFUND_TOT_INST>"+res.getInt("REFUND_TOT_INST")+"</REFUND_TOT_INST>";
					xml=xml+"<GPF_IMP_1PERC_DA>"+res.getInt("GPF_IMP_1PERC_DA")+"</GPF_IMP_1PERC_DA>";
					xml=xml+"<REL_YEAR>"+res.getInt("REL_YEAR")+"</REL_YEAR>";
					xml=xml+"<REL_MONTH>"+res.getInt("REL_MONTH")+"</REL_MONTH>";
					xml=xml+"<PLI_ACCT_NO>"+res.getString("PLI_ACCT_NO")+"</PLI_ACCT_NO>";
					xml=xml+"<LIC_POLICY_NO>"+res.getString("LIC_POLICY_NO")+"</LIC_POLICY_NO>";
					xml=xml+"<INSTN_CATEGORY_CODE>"+res.getString("INSTN_CATEGORY_CODE")+"</INSTN_CATEGORY_CODE>";
					xml=xml+"<INSTN_ID>"+res.getString("INSTN_ID")+"</INSTN_ID>";
					xml=xml+"<INSTN_BRANCH_ID>"+res.getString("INSTN_BRANCH_ID")+"</INSTN_BRANCH_ID>";
					xml=xml+"<INSTN_OLD_CODE>"+res.getString("INSTN_OLD_CODE")+"</INSTN_OLD_CODE>";
					xml=xml+"<INSTN_OLD_DESC>"+res.getString("INSTN_OLD_DESC")+"</INSTN_OLD_DESC>";

					xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";
					xml=xml+"<REF_DOC_NO>"+res.getString("REF_DOC_NO")+"</REF_DOC_NO>";
//					java.sql.Date h_date=res.getDate("REF_DOC_DATE");
//					SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
//				    
//				    System.out.println(dateF.format(h_date));
//				    xml=xml+"<REF_DOC_DATE>"+dateF.format(h_date)+"</REF_DOC_DATE>";
				
					xml=xml+"<EFFECTIVE_FROM_YEAR>"+res.getInt("EFFECTIVE_FROM_YEAR")+"</EFFECTIVE_FROM_YEAR>";
					xml=xml+"<EFFECTIVE_FROM_MONTH>"+res.getInt("EFFECTIVE_FROM_MONTH")+"</EFFECTIVE_FROM_MONTH>";
					xml=xml+"<BAL_INST_NO1>"+res.getInt("BAL_INST_NO1")+"</BAL_INST_NO1>";
					xml=xml+"<BAL_INST_REC_AMT1>"+res.getInt("BAL_INST_REC_AMT1")+"</BAL_INST_REC_AMT1>";
					xml=xml+"<BAL_INST_NO2>"+res.getInt("BAL_INST_NO2")+"</BAL_INST_NO2>";
					xml=xml+"<BAL_INST_REC_AMT2>"+res.getInt("BAL_INST_REC_AMT2")+"</BAL_INST_REC_AMT2>";
		
					xml=xml+"<BRANCH>"+res.getString("BRANCH")+"</BRANCH>";					
					
					
					
					xml=xml+"<flag>success</flag>";
					//cnt++;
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
		else if(command.equalsIgnoreCase("getcaption")){
			xml=xml+"<command>getcaption</command>";
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			//int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));		
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			try{
			ps=con.prepareStatement("SELECT PAY_ELEMENT_CAPTION,PROCESS_FLOW_ID, " +
					"  PAY_ELEMENT_CAPTION_SHORT " +
					"FROM Hrm_Pay_Off_Specific_Caption " +
					"WHERE Accounting_For_Office_Id=? " +
					"AND Salary_Year               =? " +
					"AND Salary_Month              =? " +
					"AND Pay_Element_Id            =? " +
					"AND PAY_BILL_GROUP_ID			=?");
			ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(2, SALARY_YEAR);
			ps.setInt(3, SALARY_MONTH);
			ps.setString(4, PAY_ELEMENT_ID);
			ps.setString(5, PAY_BILL_GROUP_ID);
			res=ps.executeQuery();
			if(res.next()){
				xml=xml+"<caption>"+res.getString("PAY_ELEMENT_CAPTION")+"</caption>";
				xml=xml+"<short_desc>"+res.getString("PAY_ELEMENT_CAPTION_SHORT")+"</short_desc>";
				xml=xml+"<flow_id>"+res.getString("PROCESS_FLOW_ID")+"</flow_id>";
				xml=xml+"<flag>success</flag>";
				
			}
			else
				xml=xml+"<flag>failure</flag>";
			}
			catch(Exception e){
				System.out.println("Error:" +e);
			}
		}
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
		else if(command.equalsIgnoreCase("getpayelement")){
			xml="";
			xml="<response><command>getpayelement</command>";

			try{
				String  sub_type=request.getParameter("sub_type");
				System.out.println(sub_type);
				Statement st=con.createStatement();
				String sql="SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_TYPE_ID='D' and ELEMENT_SUB_TYPE='"+sub_type+"'";
				System.out.println(sql);
				res=null;
				 res=st.executeQuery("SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_TYPE_ID='D' and ELEMENT_SUB_TYPE='"+sub_type+"'");
				 System.out.println(xml);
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
		else if(command.equalsIgnoreCase("empcheck1")){

			
			System.out.println("Employee checking");
			
			xml=xml+"<command>empcheck</command>";
			try{
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				//String pay_group_id=request.getParameter("pay_group_id");
				//String pay_subgroup_id=request.getParameter("pay_subgroup_id");
				//System.out.println(pay_group_id);
				ps=con.prepareStatement("SELECT emp.EMPLOYEE_ID, " +
						"  emp_name, " +
						"  DESIGNATION,Pay_Bill_Group_Id,PAY_BILL_SUBGROUP_ID " +
						"FROM ( " +
						"  (SELECT Employee_Id ,Pay_Bill_Group_Id,PAY_BILL_SUB_GROUP_ID as PAY_BILL_SUBGROUP_ID" +
						"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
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
				String sq="SELECT emp.EMPLOYEE_ID, " +
				"  emp_name, " +
				"  DESIGNATION, " +
				"  Pay_Bill_Group_Id, " +
				"  PAY_BILL_SUBGROUP_ID , " +
				"  MIN(FLAG) AS FLAG " +
				"FROM ( " +
				"  (SELECT Employee_Id , " +
				"    Pay_Bill_Group_Id, " +
				"    PAY_BILL_SUBGROUP_ID , " +
				"    0 AS FLAG " +
				"  FROM Hrm_Pay_Bill_Group_Emp_Link " +
				"  WHERE Employee_Id           =? " +
				"  AND Accounting_For_Office_Id=? " +
				"  UNION " +
				"  SELECT EMPLOYEE_ID, " +
				"    PAY_BILL_GROUP_ID, " +
				"    PAY_BILL_SUB_GROUP_ID, " +
				"    1 AS FLAG " +
				"  FROM HRM_PAY_DETACHED_EMP_MST " +
				"  WHERE EMPLOYEE_ID=? " +
				"  AND OFFICE_ID    =? " +
				"  AND DETACHMENT_ID= " +
				"    (SELECT MAX(DETACHMENT_ID) " +
				"    FROM HRM_PAY_DETACHED_EMP_MST " +
				"    WHERE EMPLOYEE_ID=? " +
				"    ) " +
				"  )emp " +
				"JOIN " +
				"  (SELECT employee_id AS emp_id, " +
				"    coalesce(employee_prefix,'') " +
				"    ||' ' " +
				"    ||coalesce(employee_initial,'') " +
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
				"GROUP BY emp.EMPLOYEE_ID, " +
				"  emp_name, " +
				"  DESIGNATION, " +
				"  Pay_Bill_Group_Id, " +
				"  PAY_BILL_SUBGROUP_ID " +
				"ORDER BY EMPLOYEE_ID" ;
				System.out.println(sq);
				ps=con.prepareStatement(sq);
				ps.setInt(1,emp_id);
				ps.setInt(2,acc_off_id);
				ps.setInt(3,emp_id);
				ps.setInt(4,acc_off_id);
				ps.setInt(5,emp_id);
				
				//ps.setInt(4,pay_group_id);
				//ps.setInt(5, pay_subgroup_id);
				res=ps.executeQuery();
				if(res.next()){
					xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
					xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<Pay_Bill_Group_Id>"+res.getString("Pay_Bill_Group_Id")+"</Pay_Bill_Group_Id>";
					xml=xml+"<PAY_BILL_SUBGROUP_ID>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>";
					xml=xml+"<STATUS>"+res.getInt("FLAG")+"</STATUS>";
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
				//int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
				String pay_group_id=request.getParameter("pay_group_id");
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				System.out.println(cmbOffice_code);
				System.out.println(cmbAcc_UnitCode);
		
				System.out.println(pay_group_id);
				System.out.println(syear);
				System.out.println(smonth);
				res=null;
				ps=con.prepareStatement("SELECT  PAY_PROCESS_ID,PAY_PROCESS_DESC,PROCESS_FLOW_ID FROM HRM_PAY_REG_BILL_PROCESS_MST where ACCOUNTING_FOR_OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and PAY_BILL_GROUP_ID=?" +
						" and PAY_PROCESS_YEAR=? and PAY_PROCESS_MONTH=? and PAY_PROCESS_STATUS_ID <> '7' and BILL_TYPE_ID='REG'");
				ps.setInt(1,cmbOffice_code);
				ps.setInt(2,cmbAcc_UnitCode);
				ps.setString(3, String.valueOf(pay_group_id));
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
else if(command.equalsIgnoreCase("checkgradepay")){
			
			System.out.println("Process id");		
			xml=xml+"<command>checkgradepay</command>";
			try{
			
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				PreparedStatement ps1=null;
				ResultSet res1=null;
				System.out.println(emp_id);
				res=null;
				
				ps=con.prepareStatement("select GRADE_PAY_ID,max(PAY_FIXATION_ID) from HRM_PAY_EMP_PAYFIX_MST where employee_id=? group by GRADE_PAY_ID");
			
				ps.setInt(1,emp_id);				
				res=ps.executeQuery();
				if(res.next()){
					System.out.println("value is there="+res.getString("GRADE_PAY_ID"));
					ps1=con.prepareStatement("select GRADEPAY from  HRM_PAY_GRADEPAY_MST where GRADEPAY_CODE=?");
					ps1.setString(1, res.getString("GRADE_PAY_ID"));
					res1=ps1.executeQuery();
					if(res1.next()){
					int payamount=res1.getInt("GRADEPAY");
					if(payamount>=1900)						
						xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";	
					}
					else
						xml=xml+"<flag>failure</flag>";		
					
					
				
				}
				else
					xml=xml+"<flag>failure</flag>";		
				
			}
			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
				System.out.println("ERROR : "+e);
				
			}
			
				 
		}
		//checkgradepay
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

//		ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//				+ strportno.trim() + ":" + strsid.trim();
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
	int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
	String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
	String deduc_sub_type=request.getParameter("deduc_sub_type");
	System.out.println(deduc_sub_type);
	String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
	int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
	String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
	int LOAN_ADVANCE_AMOUNT=Integer.parseInt(request.getParameter("LOAN_ADVANCE_AMOUNT"));
	int TOTAL_NO_INSTALMENTS=Integer.parseInt(request.getParameter("TOTAL_NO_INSTALMENTS"));
	int AMT_RECOVD_UPTO_PRV_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
	int AMT_TOBE_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
	int AMT_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_DUR_MONTH"));
	int BAL_TO_BE_RECOVERED=Integer.parseInt(request.getParameter("BAL_TO_BE_RECOVERED"));
	int CURRENT_INST_NO=Integer.parseInt(request.getParameter("CURRENT_INST_NO"));
	String HBA_TYPE=request.getParameter("HBA_TYPE");
	int ACC_HEAD_CODE=Integer.parseInt(request.getParameter("ACC_HEAD_CODE"));
	int REG_SUBS_AMT=Integer.parseInt(request.getParameter("REG_SUBS_AMT"));
	int ARR_SUBS_AMT=Integer.parseInt(request.getParameter("ARR_SUBS_AMT"));
	int ARR_SUBS_INST_NO=Integer.parseInt(request.getParameter("ARR_SUBS_INST_NO"));
	int ARR_SUBS_TOT_INST=Integer.parseInt(request.getParameter("ARR_SUBS_TOT_INST"));
	int REFUND_AMOUNT=Integer.parseInt(request.getParameter("REFUND_AMOUNT"));
	int REFUND_INST_NO=Integer.parseInt(request.getParameter("REFUND_INST_NO"));
	int REFUND_TOT_INST=Integer.parseInt(request.getParameter("REFUND_TOT_INST"));
	int GPF_IMP_1PERC_DA=Integer.parseInt(request.getParameter("GPF_IMP_1PERC_DA"));
	int REL_YEAR=Integer.parseInt(request.getParameter("REL_YEAR"));
	int REL_MONTH=Integer.parseInt(request.getParameter("REL_MONTH"));
	int EFFECTIVE_FROM_YEAR=Integer.parseInt(request.getParameter("EFFECTIVE_FROM_YEAR"));
	int EFFECTIVE_FROM_MONTH=Integer.parseInt(request.getParameter("EFFECTIVE_FROM_MONTH"));
	String BAL_NO1=request.getParameter("BAL_INST_NO1");
	String BAL_REC_AMT1=request.getParameter("BAL_INST_REC_AMT1");
	String BAL_NO2=request.getParameter("BAL_INST_NO2");
	String BAL_REC_AMT2=request.getParameter("BAL_INST_REC_AMT2");
	String PLI_ACCT_NO=request.getParameter("PLI_ACCT_NO");
	String LIC_POLICY_NO=request.getParameter("LIC_POLICY_NO");
	String REMARKS=request.getParameter("REMARKS");
	String BRANCH=request.getParameter("BRANCH");	
	String flow_id=request.getParameter("flow_id");	
	
	String PAY_ELEMENT_CAPTION=request.getParameter("PAY_ELEMENT_CAPTION");	
	String PAY_ELEMENT_CAPTION_SHORT=request.getParameter("PAY_ELEMENT_CAPTION_SHORT");
	System.out.println(PAY_ELEMENT_CAPTION);
	System.out.println(PAY_ELEMENT_CAPTION_SHORT);
	String INSTN_OLD_DESC="nil";

	String REF_DOC_NO = "nil";
	String INSTN_CATEGORY_CODE="nil";
	String INSTN_ID="nil";
	String INSTN_OLD_CODE="nil";
	String FLAG=request.getParameter("flag");	

	int BAL_INST_NO1=0;
	int BAL_INST_REC_AMT1=0;
	int BAL_INST_NO2=0;
	int BAL_INST_REC_AMT2=0;
	
	int  INSTN_BRANCH_ID=0;	
	if(BAL_NO1.equalsIgnoreCase("null"))
		BAL_INST_NO1=0;
	else
		BAL_INST_NO1=Integer.parseInt(BAL_NO1);
	
	
	
	if(BAL_REC_AMT1.equalsIgnoreCase("null"))
		BAL_INST_REC_AMT1=0;
	else
		BAL_INST_REC_AMT1=Integer.parseInt(BAL_REC_AMT1);

	if(BAL_NO2.equalsIgnoreCase("null"))
		BAL_INST_NO2=0;
	else
		BAL_INST_NO2=Integer.parseInt(BAL_NO2);
	
	
	if(BAL_REC_AMT2.equalsIgnoreCase("null"))
		BAL_INST_REC_AMT2=0;
	else
		BAL_INST_REC_AMT2=Integer.parseInt(BAL_REC_AMT2);
	
	
	System.out.println("BAL_INST_NO1"+BAL_INST_NO1);
	System.out.println("BAL_INST_REC_AMT1"+BAL_INST_REC_AMT1);
	System.out.println("BAL_INST_NO2"+BAL_INST_NO2);
	System.out.println("BAL_INST_REC_AMT2"+BAL_INST_REC_AMT2);
	
System.out.println(BRANCH)	;	
if(PAY_ELEMENT_ID.equalsIgnoreCase("D06")){
	ARR_SUBS_TOT_INST=TOTAL_NO_INSTALMENTS;
	ARR_SUBS_INST_NO=CURRENT_INST_NO;
	AMT_RECOVD_DUR_MONTH=ARR_SUBS_AMT;
}
	if(command.equalsIgnoreCase("add")){
		cnt=0;
		System.out.println("ADD");
		xml=xml+"<command>add</command>";
		try{
			String CR="CR";

			

			if(PAY_ELEMENT_ID.equalsIgnoreCase("D02")){
				REG_SUBS_AMT=AMT_RECOVD_DUR_MONTH;
				AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
				AMT_RECOVD_DUR_MONTH=0;
				
			}
			
			System.out.println(BAL_INST_REC_AMT1);
			System.out.println(BAL_INST_REC_AMT2);
System.out.println("Query Executed Y");
			ps=con.prepareStatement("INSERT " +
"INTO HRM_PAY_EMP_RECOVERY_TRN " +
"  ( " +
"    ACCOUNTING_UNIT_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    SALARY_YEAR, " +
"    SALARY_MONTH, " +
"    SALARY_PROCESS_ID, " +
"    PAY_BILL_GROUP_ID, " +
"    PAY_BILL_SUBGROUP_ID, " +
"    EMPLOYEE_ID, " +
"    PAY_ELEMENT_ID, " +
"    LOAN_ADVANCE_AMOUNT, " +
"    TOTAL_NO_INSTALMENTS, " +
"    AMT_RECOVD_UPTO_PRV_MONTH, " +
"    AMT_TOBE_RECOVD_DUR_MONTH, " +
"    AMT_RECOVD_DUR_MONTH, " +
"    BAL_TO_BE_RECOVERED, " +
"    CURRENT_INST_NO, " +
"    HBA_TYPE, " +
"    ACC_HEAD_CODE, " +
"    REG_SUBS_AMT, " +
"    ARR_SUBS_AMT, " +
"    ARR_SUBS_INST_NO, " +
"    ARR_SUBS_TOT_INST, " +
"    REFUND_AMOUNT, " +
"    REFUND_INST_NO, " +
"    REFUND_TOT_INST, " +
"    GPF_IMP_1PERC_DA, " +
"    REL_YEAR, " +
"    REL_MONTH, " +
"    PLI_ACCT_NO, " +
"    LIC_POLICY_NO, " +
"    INSTN_CATEGORY_CODE, " +
"    INSTN_ID, " +
"    INSTN_BRANCH_ID, " +
"    INSTN_OLD_CODE, " +
"    INSTN_OLD_DESC, " +
"    UPDATED_BY_USER_ID, " +
"    UPDATED_DATE, " +
"    OFFICE_ID, " +
"    PROCESS_FLOW_ID, " +
"    REMARKS, " +
"    REF_DOC_NO, " +
"    REF_DOC_DATE, " +
"    EFFECTIVE_FROM_YEAR, " +
"    EFFECTIVE_FROM_MONTH, " +
"    BAL_INST_NO1, " +
"    BAL_INST_REC_AMT1, " +
"    BAL_INST_NO2, " +
"    BAL_INST_REC_AMT2, " +
"    BRANCH , IS_RECOVERY_EFFECTED " +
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
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, " +
"    ?, 'Y' )"  );	
			
			ps.setInt(1,ACCOUNTING_UNIT_ID );
			ps.setInt(2,ACCOUNTING_FOR_OFFICE_ID );
			ps.setInt(3,SALARY_YEAR );
			ps.setInt(4,SALARY_MONTH );
			ps.setInt(5,SALARY_PROCESS_ID );
			ps.setString(6,PAY_BILL_GROUP_ID );
			ps.setString(7,PAY_BILL_SUBGROUP_ID );
			ps.setInt(8,EMPLOYEE_ID );
			ps.setString(9,PAY_ELEMENT_ID );
			ps.setInt(10,LOAN_ADVANCE_AMOUNT );
			ps.setInt(11,TOTAL_NO_INSTALMENTS );
			ps.setInt(12,AMT_RECOVD_UPTO_PRV_MONTH );
			ps.setInt(13,AMT_TOBE_RECOVD_DUR_MONTH );
			ps.setInt(14,AMT_RECOVD_DUR_MONTH );
			ps.setInt(15,BAL_TO_BE_RECOVERED);
			ps.setInt(16,CURRENT_INST_NO );
			ps.setString(17,HBA_TYPE );
			ps.setInt(18,ACC_HEAD_CODE );
			ps.setInt(19,REG_SUBS_AMT );
			ps.setInt(20,ARR_SUBS_AMT );
			ps.setInt(21,ARR_SUBS_INST_NO );
			ps.setInt(22,ARR_SUBS_TOT_INST );
			ps.setInt(23,REFUND_AMOUNT );
			ps.setInt(24,REFUND_INST_NO );
			ps.setInt(25,REFUND_TOT_INST );
			ps.setInt(26,GPF_IMP_1PERC_DA );
			ps.setInt(27,REL_YEAR );
			ps.setInt(28,REL_MONTH );
			ps.setString(29,PLI_ACCT_NO );
			ps.setString(30,LIC_POLICY_NO );
			ps.setString(31,INSTN_CATEGORY_CODE );
			ps.setString(32,INSTN_ID );
			ps.setInt(33,INSTN_BRANCH_ID );			
			ps.setString(34,INSTN_OLD_CODE );
			ps.setString(35,INSTN_OLD_DESC );
			ps.setString(36,userid );
			ps.setTimestamp(37,ts );
			ps.setInt(38,OFFICE_ID );
			ps.setString(39,"CR" );
					
			ps.setString(40,REMARKS );
			ps.setString(41,REF_DOC_NO );
			ps.setTimestamp(42,ts );
			ps.setInt(43,EFFECTIVE_FROM_YEAR );
			ps.setInt(44,EFFECTIVE_FROM_MONTH );
			ps.setInt(45,BAL_INST_NO1 );
			ps.setInt(46,BAL_INST_REC_AMT1 );
			ps.setInt(47,BAL_INST_NO2 );
			ps.setInt(48,BAL_INST_REC_AMT2 );
			ps.setString(49,BRANCH );	
			
			System.out.println("Query Executed");
			System.out.println(flow_id);
			cnt=ps.executeUpdate();	
			if(deduc_sub_type.equalsIgnoreCase("MSD") && !flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
	ps=con.prepareStatement("INSERT " +
			"INTO HRM_PAY_OFF_SPECIFIC_CAPTION " +
			"  ( " +
			"    ACCOUNTING_FOR_OFFICE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    PAY_ELEMENT_ID, " +
			"    PAY_ELEMENT_CAPTION, " +
			"    PAY_ELEMENT_CAPTION_SHORT, " +
			"    ACCOUNTING_UNIT_ID, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID," +
			"PAY_BILL_GROUP_ID " +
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
			"    clock_timestamp(), " +
			"    ? ," +
			"	?" +
			"  )");
			ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(2, SALARY_YEAR);
			ps.setInt(3, SALARY_MONTH);
			ps.setString(4, PAY_ELEMENT_ID);
			ps.setString(5, PAY_ELEMENT_CAPTION);
			ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
			ps.setInt(7, ACCOUNTING_UNIT_ID);
			ps.setString(8, userid);
			ps.setString(9, "CR");
			ps.setString(10, PAY_BILL_GROUP_ID);
			cnt=ps.executeUpdate();
		}
			else if(deduc_sub_type.equalsIgnoreCase("MSD") && flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
			ps=con.prepareStatement("UPDATE HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, " +
					"  PAY_ELEMENT_CAPTION_SHORT                             = ?, " +
					"  Updated_By_User_Id                                    = ?, " +
					"  Updated_Date                                          = clock_timestamp(), " +
					"  Process_Flow_Id                                       = ? " +
					"WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? " +
					"AND SALARY_YEAR                                         = ? " +
					"AND SALARY_MONTH                                        = ? " +
					"AND Pay_Element_Id                                      = ? " +
					"AND Pay_Bill_Group_Id                                   = ?");
			ps.setString(1, PAY_ELEMENT_CAPTION);
			ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
			ps.setString(3, userid);
			ps.setString(4, "CR");
			ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(6, SALARY_YEAR);
			ps.setInt(7, SALARY_MONTH);
			ps.setString(8, PAY_ELEMENT_ID);
			ps.setString(9, PAY_BILL_GROUP_ID);				
			cnt=ps.executeUpdate();
			}
		System.out.println(cnt);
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
		try{
			

			if(PAY_ELEMENT_ID.equalsIgnoreCase("D01") || PAY_ELEMENT_ID.equalsIgnoreCase("D05")){
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET REG_SUBS_AMT=?," +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				
				ps.setInt(1,REG_SUBS_AMT );
				ps.setString(2,userid );
				ps.setTimestamp(3,ts );
				ps.setInt(4,OFFICE_ID );
				ps.setString(5,"CR" );
				ps.setString(6,REMARKS );
				ps.setInt(7,SALARY_YEAR );
				ps.setInt(8,SALARY_MONTH );
				ps.setInt(9,SALARY_PROCESS_ID );
				ps.setString(10,PAY_BILL_GROUP_ID );				
				ps.setInt(11,EMPLOYEE_ID );
				ps.setString(12,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
				
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D02")){
				ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET LOAN_ADVANCE_AMOUNT      = ?, " +
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  REG_SUBS_AMT       = ?, " +
				
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? , "  +
					"BAL_TO_BE_RECOVERED   =?    , IS_RECOVERY_EFFECTED='Y'   "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");

			ps.setInt(1,LOAN_ADVANCE_AMOUNT );
			ps.setInt(2,TOTAL_NO_INSTALMENTS );
			ps.setInt(3,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setInt(4,AMT_RECOVD_DUR_MONTH );				
			ps.setInt(5,CURRENT_INST_NO );
			ps.setInt(6,BAL_INST_NO1);
			ps.setInt(7,BAL_INST_REC_AMT1);
			ps.setInt(8,BAL_INST_NO2);
			ps.setInt(9,BAL_INST_REC_AMT2);
			ps.setString(10,userid );
			ps.setTimestamp(11,ts );
			ps.setInt(12,OFFICE_ID );
			ps.setString(13,"CR" );
			ps.setString(14,REMARKS );
			ps.setInt(15,BAL_TO_BE_RECOVERED );
			ps.setInt(16,SALARY_YEAR );
			ps.setInt(17,SALARY_MONTH );
			ps.setInt(18,SALARY_PROCESS_ID );
			ps.setString(19,PAY_BILL_GROUP_ID );				
			ps.setInt(20,EMPLOYEE_ID );
			ps.setString(21,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D06")){
				ARR_SUBS_TOT_INST=TOTAL_NO_INSTALMENTS;
				ARR_SUBS_INST_NO=CURRENT_INST_NO;
				ps=null;
				if(FLAG.equalsIgnoreCase("Y")){
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET ARR_SUBS_AMT=?,AMT_RECOVD_DUR_MONTH=?," +
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? , IS_RECOVERY_EFFECTED='Y'  "  +
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					
					ps.setInt(1,ARR_SUBS_AMT );
					ps.setInt(2,ARR_SUBS_AMT );
					ps.setString(3,userid );
					ps.setTimestamp(4,ts );
					ps.setInt(5,OFFICE_ID );
					ps.setString(6,"CR" );
					ps.setString(7,REMARKS );
				
					ps.setInt(8,SALARY_YEAR );
					ps.setInt(9,SALARY_MONTH );
					ps.setInt(10,SALARY_PROCESS_ID );
					ps.setString(11,PAY_BILL_GROUP_ID );				
					ps.setInt(12,EMPLOYEE_ID );
					ps.setString(13,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
					
				}
				else{
					
					//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
					//System.out.println(BAL_INST_NO1);
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET LOAN_ADVANCE_AMOUNT      = ?, " +
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=?  , " +
						
							"BAL_TO_BE_RECOVERED   =? ,ARR_SUBS_AMT=? ,ARR_SUBS_TOT_INST=?,ARR_SUBS_INST_NO=?  , IS_RECOVERY_EFFECTED='Y'   "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
		
					ps.setLong(1,LOAN_ADVANCE_AMOUNT );
					ps.setInt(2,TOTAL_NO_INSTALMENTS );
					ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(6,CURRENT_INST_NO );
					ps.setInt(7,BAL_INST_NO1);
					ps.setLong(8,BAL_INST_REC_AMT1);
					ps.setInt(9,BAL_INST_NO2);
					ps.setLong(10,BAL_INST_REC_AMT2);
					ps.setString(11,userid );
					ps.setTimestamp(12,ts );
					ps.setInt(13,OFFICE_ID );
					ps.setString(14,"CR" );
					ps.setString(15,REMARKS );		
					ps.setLong(16,BAL_TO_BE_RECOVERED);
					ps.setInt(17, ARR_SUBS_AMT);
					ps.setInt(18, ARR_SUBS_TOT_INST);
					ps.setInt(19, ARR_SUBS_INST_NO);
					ps.setInt(20,SALARY_YEAR );
					ps.setInt(21,SALARY_MONTH );
					ps.setInt(22,SALARY_PROCESS_ID );
					ps.setString(23,PAY_BILL_GROUP_ID );				
					ps.setInt(24,EMPLOYEE_ID );
					ps.setString(25,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
				}
						
						
			
			
			}
			else if( PAY_ELEMENT_ID.equalsIgnoreCase("D03") || PAY_ELEMENT_ID.equalsIgnoreCase("D04") ){
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"  set ARR_SUBS_AMT               = ?, " +
						"  ARR_SUBS_TOT_INST          = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"  REL_YEAR                   = ?, " +
						"  REL_MONTH                  = ?, " +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				ps.setInt(1,ARR_SUBS_AMT );
				ps.setInt(2,ARR_SUBS_TOT_INST );
				ps.setInt(3,CURRENT_INST_NO );
				ps.setInt(4,REL_YEAR );
				ps.setInt(5,REL_MONTH );
				ps.setString(6,userid );
				ps.setTimestamp(7,ts );
				ps.setInt(8,OFFICE_ID );
				ps.setString(9,"CR" );
				ps.setString(10,REMARKS );
				ps.setInt(11,SALARY_YEAR );
				ps.setInt(12,SALARY_MONTH );
				ps.setInt(13,SALARY_PROCESS_ID );
				ps.setString(14,PAY_BILL_GROUP_ID );				
				ps.setInt(15,EMPLOYEE_ID );
				ps.setString(16,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D09") || PAY_ELEMENT_ID.equalsIgnoreCase("D36") ||PAY_ELEMENT_ID.equalsIgnoreCase("D37") || PAY_ELEMENT_ID.equalsIgnoreCase("D38") || PAY_ELEMENT_ID.equalsIgnoreCase("D47") || PAY_ELEMENT_ID.equalsIgnoreCase("D48") || PAY_ELEMENT_ID.equalsIgnoreCase("D49") || PAY_ELEMENT_ID.equalsIgnoreCase("D50")  || PAY_ELEMENT_ID.equalsIgnoreCase("D51")  || PAY_ELEMENT_ID.equalsIgnoreCase("D52")  ||PAY_ELEMENT_ID.equalsIgnoreCase("D53")  || PAY_ELEMENT_ID.equalsIgnoreCase("D54")  || PAY_ELEMENT_ID.equalsIgnoreCase("D55")  || PAY_ELEMENT_ID.equalsIgnoreCase("D56")  || PAY_ELEMENT_ID.equalsIgnoreCase("D59")  || PAY_ELEMENT_ID.equalsIgnoreCase("D60")){
				ps=null;
				if(FLAG.equalsIgnoreCase("Y")){
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					
					ps.setInt(1,AMT_RECOVD_DUR_MONTH );
					ps.setString(2,userid );
					ps.setTimestamp(3,ts );
					ps.setInt(4,OFFICE_ID );
					ps.setString(5,"CR" );
					ps.setString(6,REMARKS );
					ps.setInt(7,SALARY_YEAR );
					ps.setInt(8,SALARY_MONTH );
					ps.setInt(9,SALARY_PROCESS_ID );
					ps.setString(10,PAY_BILL_GROUP_ID );				
					ps.setInt(11,EMPLOYEE_ID );
					ps.setString(12,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
					
				}
				else{
					
					//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
					//System.out.println(BAL_INST_NO1);
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET LOAN_ADVANCE_AMOUNT      = ?, " +
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? ," +
						
							"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
		
					ps.setLong(1,LOAN_ADVANCE_AMOUNT );
					ps.setInt(2,TOTAL_NO_INSTALMENTS );
					ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(6,CURRENT_INST_NO );
					ps.setInt(7,BAL_INST_NO1);
					ps.setLong(8,BAL_INST_REC_AMT1);
					ps.setInt(9,BAL_INST_NO2);
					ps.setLong(10,BAL_INST_REC_AMT2);
					ps.setString(11,userid );
					ps.setTimestamp(12,ts );
					ps.setInt(13,OFFICE_ID );
					ps.setString(14,"CR" );
					ps.setString(15,REMARKS );		
					ps.setLong(16,BAL_TO_BE_RECOVERED);
					ps.setInt(17,SALARY_YEAR );
					ps.setInt(18,SALARY_MONTH );
					ps.setInt(19,SALARY_PROCESS_ID );
					ps.setString(20,PAY_BILL_GROUP_ID );				
					ps.setInt(21,EMPLOYEE_ID );
					ps.setString(22,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
				}
						
						
			
			}
			else if( PAY_ELEMENT_ID.equalsIgnoreCase("D10")  ){
				ps=null;

				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				//BAL_INST_REC_AMT1=BAL_INST_REC_AMT1-AMT_RECOVD_DUR_MONTH;
				System.out.println(BAL_INST_NO1);
				System.out.println("BAL_INST_NO1"+BAL_INST_NO1);
				System.out.println("LOAN_ADVANCE_AMOUNT"+LOAN_ADVANCE_AMOUNT);
				System.out.println("TOTAL_NO_INSTALMENTS"+TOTAL_NO_INSTALMENTS);
				System.out.println("AMT_RECOVD_UPTO_PRV_MONTH"+AMT_RECOVD_UPTO_PRV_MONTH);
				System.out.println("AMT_RECOVD_DUR_MONTH"+AMT_RECOVD_DUR_MONTH);
				System.out.println("CURRENT_INST_NO"+CURRENT_INST_NO);
				System.out.println("BAL_TO_BE_RECOVERED"+BAL_TO_BE_RECOVERED);
				System.out.println("userid"+userid);
				System.out.println("ts"+ts);
				System.out.println("OFFICE_ID"+OFFICE_ID);
				System.out.println("REMARKS"+REMARKS);
				System.out.println("AMT_TOBE_RECOVD_DUR_MONTH"+AMT_TOBE_RECOVD_DUR_MONTH);	
				System.out.println("SALARY_YEAR"+SALARY_YEAR);
				System.out.println("SALARY_MONTH"+SALARY_MONTH);
				System.out.println("SALARY_PROCESS_ID"+SALARY_PROCESS_ID);
				System.out.println("PAY_BILL_GROUP_ID"+PAY_BILL_GROUP_ID);
				System.out.println("EMPLOYEE_ID"+EMPLOYEE_ID);
				System.out.println("PAY_ELEMENT_ID"+PAY_ELEMENT_ID);
				System.out.println("EFFECTIVE_FROM_YEAR"+EFFECTIVE_FROM_YEAR);
				
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET LOAN_ADVANCE_AMOUNT      = ?, " +
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  AMT_RECOVD_DUR_MONTH       = ?, " +
					"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? ," +
				
					"BAL_TO_BE_RECOVERED   =?," +
					"EFFECTIVE_FROM_YEAR=?," +
					"EFFECTIVE_FROM_MONTH=?    , IS_RECOVERY_EFFECTED='Y'   "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");

			ps.setLong(1,LOAN_ADVANCE_AMOUNT );
			ps.setInt(2,TOTAL_NO_INSTALMENTS );
			ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
			ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
			ps.setInt(6,CURRENT_INST_NO );
			ps.setInt(7,BAL_INST_NO1);
			ps.setLong(8,BAL_INST_REC_AMT1);
			ps.setInt(9,BAL_INST_NO2);
			ps.setLong(10,BAL_INST_REC_AMT2);
			ps.setString(11,userid );
			ps.setTimestamp(12,ts );
			ps.setInt(13,OFFICE_ID );
			ps.setString(14,"CR" );
			ps.setString(15,REMARKS );		
			ps.setLong(16,BAL_TO_BE_RECOVERED);
			ps.setInt(17,EFFECTIVE_FROM_YEAR);
			ps.setInt(18,EFFECTIVE_FROM_MONTH);
			ps.setInt(19,SALARY_YEAR );
			ps.setInt(20,SALARY_MONTH );
			ps.setInt(21,SALARY_PROCESS_ID );
			ps.setString(22,PAY_BILL_GROUP_ID );				
			ps.setInt(23,EMPLOYEE_ID );
			ps.setString(24,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
		
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D24") || PAY_ELEMENT_ID.equalsIgnoreCase("D26") ||PAY_ELEMENT_ID.equalsIgnoreCase("D28") || PAY_ELEMENT_ID.equalsIgnoreCase("D30") || PAY_ELEMENT_ID.equalsIgnoreCase("D32") || PAY_ELEMENT_ID.equalsIgnoreCase("D34") || PAY_ELEMENT_ID.equalsIgnoreCase("D35") || PAY_ELEMENT_ID.equalsIgnoreCase("D45")  || PAY_ELEMENT_ID.equalsIgnoreCase("D57") ||    PAY_ELEMENT_ID.equalsIgnoreCase("D17") ){
				ps=null;

				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				
				System.out.println(BAL_INST_NO1);
				System.out.println("BAL_INST_NO1"+BAL_INST_NO1);
				System.out.println("LOAN_ADVANCE_AMOUNT"+LOAN_ADVANCE_AMOUNT);
				System.out.println("TOTAL_NO_INSTALMENTS"+TOTAL_NO_INSTALMENTS);
				System.out.println("AMT_RECOVD_UPTO_PRV_MONTH"+AMT_RECOVD_UPTO_PRV_MONTH);
				System.out.println("AMT_RECOVD_DUR_MONTH"+AMT_RECOVD_DUR_MONTH);
				System.out.println("CURRENT_INST_NO"+CURRENT_INST_NO);
				System.out.println("BAL_TO_BE_RECOVERED"+BAL_TO_BE_RECOVERED);
				System.out.println("userid"+userid);
				System.out.println("ts"+ts);
				System.out.println("OFFICE_ID"+OFFICE_ID);
				System.out.println("REMARKS"+REMARKS);
				System.out.println("AMT_TOBE_RECOVD_DUR_MONTH"+AMT_TOBE_RECOVD_DUR_MONTH);	
				System.out.println("SALARY_YEAR"+SALARY_YEAR);
				System.out.println("SALARY_MONTH"+SALARY_MONTH);
				System.out.println("SALARY_PROCESS_ID"+SALARY_PROCESS_ID);
				System.out.println("PAY_BILL_GROUP_ID"+PAY_BILL_GROUP_ID);
				System.out.println("EMPLOYEE_ID"+EMPLOYEE_ID);
				System.out.println("PAY_ELEMENT_ID"+PAY_ELEMENT_ID);
				
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =?  , IS_RECOVERY_EFFECTED='Y'     "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"CR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
		
			}
			
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D25") || PAY_ELEMENT_ID.equalsIgnoreCase("D27") ||PAY_ELEMENT_ID.equalsIgnoreCase("D29") || PAY_ELEMENT_ID.equalsIgnoreCase("D31") || PAY_ELEMENT_ID.equalsIgnoreCase("D46") || PAY_ELEMENT_ID.equalsIgnoreCase("D58") || PAY_ELEMENT_ID.equalsIgnoreCase("D33") ){
				
				ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"CR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
		
			}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D12") || PAY_ELEMENT_ID.equalsIgnoreCase("D14") ||PAY_ELEMENT_ID.equalsIgnoreCase("D16") || PAY_ELEMENT_ID.equalsIgnoreCase("D19") || PAY_ELEMENT_ID.equalsIgnoreCase("D21") || PAY_ELEMENT_ID.equalsIgnoreCase("D23")  ){
				
			ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
		
					
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET" +
							"  HBA_TYPE                   = ?, " +
							"  ACC_HEAD_CODE              = ?, " +
							" LOAN_ADVANCE_AMOUNT      = ?, " +
							
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? ," +
						
							"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					ps.setString(1,HBA_TYPE );
					ps.setInt(2,ACC_HEAD_CODE );
					ps.setLong(3,LOAN_ADVANCE_AMOUNT );
					ps.setInt(4,TOTAL_NO_INSTALMENTS );
					ps.setLong(5,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(6,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(7,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(8,CURRENT_INST_NO );
					ps.setInt(9,BAL_INST_NO1);
					ps.setLong(10,BAL_INST_REC_AMT1);
					ps.setInt(11,BAL_INST_NO2);
					ps.setLong(12,BAL_INST_REC_AMT2);
					ps.setString(13,userid );
					ps.setTimestamp(14,ts );
					ps.setInt(15,OFFICE_ID );
					ps.setString(16,"CR" );
					ps.setString(17,REMARKS );		
					ps.setLong(18,BAL_TO_BE_RECOVERED);
					ps.setInt(19,SALARY_YEAR );
					ps.setInt(20,SALARY_MONTH );
					ps.setInt(21,SALARY_PROCESS_ID );
					ps.setString(22,PAY_BILL_GROUP_ID );				
					ps.setInt(23,EMPLOYEE_ID );
					ps.setString(24,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
		
			}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D11") || PAY_ELEMENT_ID.equalsIgnoreCase("D13") ||PAY_ELEMENT_ID.equalsIgnoreCase("D15") || PAY_ELEMENT_ID.equalsIgnoreCase("D18") || PAY_ELEMENT_ID.equalsIgnoreCase("D20") || PAY_ELEMENT_ID.equalsIgnoreCase("D22")  ){
			
			ps=null;
			//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
			//System.out.println(BAL_INST_NO1);
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET" +
					"  HBA_TYPE                   = ?, " +
					"  ACC_HEAD_CODE              = ?, " +
					" LOAN_ADVANCE_AMOUNT      = ?, " +
					
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  AMT_RECOVD_DUR_MONTH       = ?, " +
					"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? ," +
				
					"BAL_TO_BE_RECOVERED   =?    , IS_RECOVERY_EFFECTED='Y'   "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");
			ps.setString(1,HBA_TYPE );
			ps.setInt(2,ACC_HEAD_CODE );
			ps.setLong(3,LOAN_ADVANCE_AMOUNT );
			ps.setInt(4,TOTAL_NO_INSTALMENTS );
			ps.setLong(5,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setLong(6,AMT_RECOVD_DUR_MONTH );			
			ps.setLong(7,AMT_TOBE_RECOVD_DUR_MONTH );	
			ps.setInt(8,CURRENT_INST_NO );
			ps.setInt(9,BAL_INST_NO1);
			ps.setLong(10,BAL_INST_REC_AMT1);
			ps.setInt(11,BAL_INST_NO2);
			ps.setLong(12,BAL_INST_REC_AMT2);
			ps.setString(13,userid );
			ps.setTimestamp(14,ts );
			ps.setInt(15,OFFICE_ID );
			ps.setString(16,"CR" );
			ps.setString(17,REMARKS );		
			ps.setLong(18,BAL_TO_BE_RECOVERED);
			ps.setInt(19,SALARY_YEAR );
			ps.setInt(20,SALARY_MONTH );
			ps.setInt(21,SALARY_PROCESS_ID );
			ps.setString(22,PAY_BILL_GROUP_ID );				
			ps.setInt(23,EMPLOYEE_ID );
			ps.setString(24,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();

	
		}
//		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D17") ){	
//			ps=null;
//			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
//					"  set REG_SUBS_AMT               = ?, " +
//					"  ARR_SUBS_AMT               = ?, " +
//					"  ARR_SUBS_INST_NO           =?, " +
//					"  ARR_SUBS_TOT_INST          = ?, " +
//					"  REFUND_AMOUNT              = ?, " +
//					"  REFUND_INST_NO             = ?, " +
//					"  REFUND_TOT_INST            = ?, " +
//					"  GPF_IMP_1PERC_DA           = ?, " +
//					"  REL_YEAR                   = ?, " +
//					"  REL_MONTH                  = ?, " +	
//		
//					"  UPDATED_BY_USER_ID         = ?, " +
//					"  UPDATED_DATE               =?, " +
//					"  OFFICE_ID                  = ?, " +
//					"  PROCESS_FLOW_ID            = ?," +
//					"	REMARKS=?  "  +
//					"WHERE  SALARY_YEAR              = ? " +
//					"AND SALARY_MONTH             = ? " +
//					"AND SALARY_PROCESS_ID        = ? " +
//					"AND PAY_BILL_GROUP_ID        = ? " +
//					"AND EMPLOYEE_ID              = ? " +
//					"AND PAY_ELEMENT_ID           = ? ");
//			ps.setInt(1,REG_SUBS_AMT );
//			ps.setInt(2,ARR_SUBS_AMT );
//			ps.setInt(3,ARR_SUBS_INST_NO );
//			ps.setInt(4,ARR_SUBS_TOT_INST );
//			ps.setInt(5,REFUND_AMOUNT );
//			ps.setInt(6,REFUND_INST_NO );
//			ps.setInt(7,REFUND_TOT_INST );
//			ps.setInt(8,GPF_IMP_1PERC_DA );
//			ps.setInt(9,REL_YEAR );
//			ps.setInt(10,REL_MONTH );
//			ps.setString(11,userid );
//			ps.setTimestamp(12,ts );
//			ps.setInt(13,OFFICE_ID );
//			ps.setString(14,"CR" );
//			ps.setString(15,REMARKS );
//			ps.setInt(16,SALARY_YEAR );
//			ps.setInt(17,SALARY_MONTH );
//			ps.setInt(18,SALARY_PROCESS_ID );
//			ps.setString(19,PAY_BILL_GROUP_ID );				
//			ps.setInt(20,EMPLOYEE_ID );
//			ps.setString(21,PAY_ELEMENT_ID );
//			cnt=ps.executeUpdate();
//			
//		}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D91") || PAY_ELEMENT_ID.equalsIgnoreCase("D92") ||PAY_ELEMENT_ID.equalsIgnoreCase("D93") || PAY_ELEMENT_ID.equalsIgnoreCase("D94") || PAY_ELEMENT_ID.equalsIgnoreCase("D95")){
			ps=null;
			if(FLAG.equalsIgnoreCase("Y")){
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				
				ps.setInt(1,AMT_RECOVD_DUR_MONTH );
				ps.setString(2,userid );
				ps.setTimestamp(3,ts );
				ps.setInt(4,OFFICE_ID );
				ps.setString(5,"CR" );
				ps.setString(6,REMARKS );
				ps.setInt(7,SALARY_YEAR );
				ps.setInt(8,SALARY_MONTH );
				ps.setInt(9,SALARY_PROCESS_ID );
				ps.setString(10,PAY_BILL_GROUP_ID );				
				ps.setInt(11,EMPLOYEE_ID );
				ps.setString(12,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
				
			}
			else{
				
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"CR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
			}
					
					
		
		}
		else if(!PAY_ELEMENT_ID.equalsIgnoreCase("")){
			ps=null;
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=?  , IS_RECOVERY_EFFECTED='Y' "  +
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");
			
			ps.setInt(1,AMT_RECOVD_DUR_MONTH );
			ps.setString(2,userid );
			ps.setTimestamp(3,ts );
			ps.setInt(4,OFFICE_ID );
			ps.setString(5,"CR" );
			ps.setString(6,REMARKS );
			ps.setInt(7,SALARY_YEAR );
			ps.setInt(8,SALARY_MONTH );
			ps.setInt(9,SALARY_PROCESS_ID );
			ps.setString(10,PAY_BILL_GROUP_ID );				
			ps.setInt(11,EMPLOYEE_ID );
			ps.setString(12,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
			
		}

			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			if(deduc_sub_type.equalsIgnoreCase("MSD") && !flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
	ps=con.prepareStatement("INSERT " +
			"INTO HRM_PAY_OFF_SPECIFIC_CAPTION " +
			"  ( " +
			"    ACCOUNTING_FOR_OFFICE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    PAY_ELEMENT_ID, " +
			"    PAY_ELEMENT_CAPTION, " +
			"    PAY_ELEMENT_CAPTION_SHORT, " +
			"    ACCOUNTING_UNIT_ID, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID," +
			"PAY_BILL_GROUP_ID" +
			" " +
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
			"    clock_timestamp(), " +
			"    ?," +
			"? " +
			"  )");
			ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(2, SALARY_YEAR);
			ps.setInt(3, SALARY_MONTH);
			ps.setString(4, PAY_ELEMENT_ID);
			ps.setString(5, PAY_ELEMENT_CAPTION);
			ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
			ps.setInt(7, ACCOUNTING_UNIT_ID);
			ps.setString(8, userid);
			ps.setString(9, "CR");
			ps.setString(10, PAY_BILL_GROUP_ID);
			cnt=ps.executeUpdate();
		}
else if(deduc_sub_type.equalsIgnoreCase("MSD") && flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
			ps=con.prepareStatement("UPDATE  HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, " +
					"  PAY_ELEMENT_CAPTION_SHORT                             = ?, " +
					"  Updated_By_User_Id                                    = ?, " +
					"  Updated_Date                                          = clock_timestamp(), " +
					"  Process_Flow_Id                                       = ? " +
					"WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? " +
					"AND SALARY_YEAR                                         = ? " +
					"AND SALARY_MONTH                                        = ? " +
					"AND Pay_Element_Id                                      = ? " +
					"AND Pay_Bill_Group_Id                                   = ?");
			ps.setString(1, PAY_ELEMENT_CAPTION);
			ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
			ps.setString(3, userid);
			ps.setString(4, "CR");
			ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(6, SALARY_YEAR);
			ps.setInt(7, SALARY_MONTH);
			ps.setString(8, PAY_ELEMENT_ID);
			ps.setString(9, PAY_BILL_GROUP_ID);				
			cnt=ps.executeUpdate();
			}
		System.out.println(cnt);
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
			

			if(PAY_ELEMENT_ID.equalsIgnoreCase("D01") || PAY_ELEMENT_ID.equalsIgnoreCase("D05")){
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET REG_SUBS_AMT=?," +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				
				ps.setInt(1,REG_SUBS_AMT );
				ps.setString(2,userid );
				ps.setTimestamp(3,ts );
				ps.setInt(4,OFFICE_ID );
				ps.setString(5,"FR" );
				ps.setString(6,REMARKS );
				ps.setInt(7,SALARY_YEAR );
				ps.setInt(8,SALARY_MONTH );
				ps.setInt(9,SALARY_PROCESS_ID );
				ps.setString(10,PAY_BILL_GROUP_ID );				
				ps.setInt(11,EMPLOYEE_ID );
				ps.setString(12,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
				
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D02")){
				ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET LOAN_ADVANCE_AMOUNT      = ?, " +
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  REG_SUBS_AMT       = ?, " +
				
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? , "  +
					"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");

			ps.setInt(1,LOAN_ADVANCE_AMOUNT );
			ps.setInt(2,TOTAL_NO_INSTALMENTS );
			ps.setInt(3,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setInt(4,AMT_RECOVD_DUR_MONTH );				
			ps.setInt(5,CURRENT_INST_NO );
			ps.setInt(6,BAL_INST_NO1);
			ps.setInt(7,BAL_INST_REC_AMT1);
			ps.setInt(8,BAL_INST_NO2);
			ps.setInt(9,BAL_INST_REC_AMT2);
			ps.setString(10,userid );
			ps.setTimestamp(11,ts );
			ps.setInt(12,OFFICE_ID );
			ps.setString(13,"FR" );
			ps.setString(14,REMARKS );
			ps.setInt(15,BAL_TO_BE_RECOVERED );
			ps.setInt(16,SALARY_YEAR );
			ps.setInt(17,SALARY_MONTH );
			ps.setInt(18,SALARY_PROCESS_ID );
			ps.setString(19,PAY_BILL_GROUP_ID );				
			ps.setInt(20,EMPLOYEE_ID );
			ps.setString(21,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D06")){

				ps=null;
				if(FLAG.equalsIgnoreCase("Y")){
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET ARR_SUBS_AMT=?,AMT_RECOVD_DUR_MONTH=?," +
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					
					ps.setInt(1,ARR_SUBS_AMT );
					ps.setInt(2,ARR_SUBS_AMT );
					ps.setString(3,userid );
					ps.setTimestamp(4,ts );
					ps.setInt(5,OFFICE_ID );
					ps.setString(6,"FR" );
					ps.setString(7,REMARKS );
				
					ps.setInt(8,SALARY_YEAR );
					ps.setInt(9,SALARY_MONTH );
					ps.setInt(10,SALARY_PROCESS_ID );
					ps.setString(11,PAY_BILL_GROUP_ID );				
					ps.setInt(12,EMPLOYEE_ID );
					ps.setString(13,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
					
				}
				else{
					
					//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
					//System.out.println(BAL_INST_NO1);
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET LOAN_ADVANCE_AMOUNT      = ?, " +
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=?  , " +
						
							"BAL_TO_BE_RECOVERED   =? ,ARR_SUBS_AMT=? ,ARR_SUBS_TOT_INST=?,ARR_SUBS_INST_NO=?  , IS_RECOVERY_EFFECTED='Y'   "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
		
					ps.setLong(1,LOAN_ADVANCE_AMOUNT );
					ps.setInt(2,TOTAL_NO_INSTALMENTS );
					ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(6,CURRENT_INST_NO );
					ps.setInt(7,BAL_INST_NO1);
					ps.setLong(8,BAL_INST_REC_AMT1);
					ps.setInt(9,BAL_INST_NO2);
					ps.setLong(10,BAL_INST_REC_AMT2);
					ps.setString(11,userid );
					ps.setTimestamp(12,ts );
					ps.setInt(13,OFFICE_ID );
					ps.setString(14,"CR" );
					ps.setString(15,REMARKS );		
					ps.setLong(16,BAL_TO_BE_RECOVERED);
					ps.setInt(17, ARR_SUBS_AMT);
					ps.setInt(18, ARR_SUBS_TOT_INST);
					ps.setInt(19, ARR_SUBS_INST_NO);
					ps.setInt(20,SALARY_YEAR );
					ps.setInt(21,SALARY_MONTH );
					ps.setInt(22,SALARY_PROCESS_ID );
					ps.setString(23,PAY_BILL_GROUP_ID );				
					ps.setInt(24,EMPLOYEE_ID );
					ps.setString(25,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
				}
						
						
			
			
			}
			else if( PAY_ELEMENT_ID.equalsIgnoreCase("D03") || PAY_ELEMENT_ID.equalsIgnoreCase("D04") ){
				ps=null;
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"  set ARR_SUBS_AMT               = ?, " +
						"  ARR_SUBS_TOT_INST          = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"  REL_YEAR                   = ?, " +
						"  REL_MONTH                  = ?, " +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				ps.setInt(1,ARR_SUBS_AMT );
				ps.setInt(2,ARR_SUBS_TOT_INST );
				ps.setInt(3,CURRENT_INST_NO );
				ps.setInt(4,REL_YEAR );
				ps.setInt(5,REL_MONTH );
				ps.setString(6,userid );
				ps.setTimestamp(7,ts );
				ps.setInt(8,OFFICE_ID );
				ps.setString(9,"FR" );
				ps.setString(10,REMARKS );
				ps.setInt(11,SALARY_YEAR );
				ps.setInt(12,SALARY_MONTH );
				ps.setInt(13,SALARY_PROCESS_ID );
				ps.setString(14,PAY_BILL_GROUP_ID );				
				ps.setInt(15,EMPLOYEE_ID );
				ps.setString(16,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D09") || PAY_ELEMENT_ID.equalsIgnoreCase("D36") ||PAY_ELEMENT_ID.equalsIgnoreCase("D37") || PAY_ELEMENT_ID.equalsIgnoreCase("D38") || PAY_ELEMENT_ID.equalsIgnoreCase("D47") || PAY_ELEMENT_ID.equalsIgnoreCase("D48") || PAY_ELEMENT_ID.equalsIgnoreCase("D49") || PAY_ELEMENT_ID.equalsIgnoreCase("D50")  || PAY_ELEMENT_ID.equalsIgnoreCase("D51")  || PAY_ELEMENT_ID.equalsIgnoreCase("D52")  ||PAY_ELEMENT_ID.equalsIgnoreCase("D53")  || PAY_ELEMENT_ID.equalsIgnoreCase("D54")  || PAY_ELEMENT_ID.equalsIgnoreCase("D55")  || PAY_ELEMENT_ID.equalsIgnoreCase("D56")  || PAY_ELEMENT_ID.equalsIgnoreCase("D59")  || PAY_ELEMENT_ID.equalsIgnoreCase("D60")){
				ps=null;
				if(FLAG.equalsIgnoreCase("Y")){
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					
					ps.setInt(1,AMT_RECOVD_DUR_MONTH );
					ps.setString(2,userid );
					ps.setTimestamp(3,ts );
					ps.setInt(4,OFFICE_ID );
					ps.setString(5,"FR" );
					ps.setString(6,REMARKS );
					ps.setInt(7,SALARY_YEAR );
					ps.setInt(8,SALARY_MONTH );
					ps.setInt(9,SALARY_PROCESS_ID );
					ps.setString(10,PAY_BILL_GROUP_ID );				
					ps.setInt(11,EMPLOYEE_ID );
					ps.setString(12,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
					
				}
				else{
					
					//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
					//System.out.println(BAL_INST_NO1);
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET LOAN_ADVANCE_AMOUNT      = ?, " +
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? ," +
						
							"BAL_TO_BE_RECOVERED   =?     , IS_RECOVERY_EFFECTED='Y'  "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
		
					ps.setLong(1,LOAN_ADVANCE_AMOUNT );
					ps.setInt(2,TOTAL_NO_INSTALMENTS );
					ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(6,CURRENT_INST_NO );
					ps.setInt(7,BAL_INST_NO1);
					ps.setLong(8,BAL_INST_REC_AMT1);
					ps.setInt(9,BAL_INST_NO2);
					ps.setLong(10,BAL_INST_REC_AMT2);
					ps.setString(11,userid );
					ps.setTimestamp(12,ts );
					ps.setInt(13,OFFICE_ID );
					ps.setString(14,"FR" );
					ps.setString(15,REMARKS );		
					ps.setLong(16,BAL_TO_BE_RECOVERED);
					ps.setInt(17,SALARY_YEAR );
					ps.setInt(18,SALARY_MONTH );
					ps.setInt(19,SALARY_PROCESS_ID );
					ps.setString(20,PAY_BILL_GROUP_ID );				
					ps.setInt(21,EMPLOYEE_ID );
					ps.setString(22,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
				}
						
						
			
			}
			else if( PAY_ELEMENT_ID.equalsIgnoreCase("D10")  ){
				ps=null;

				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				//BAL_INST_REC_AMT1=BAL_INST_REC_AMT1-AMT_RECOVD_DUR_MONTH;
				System.out.println(BAL_INST_NO1);
				System.out.println("BAL_INST_NO1"+BAL_INST_NO1);
				System.out.println("LOAN_ADVANCE_AMOUNT"+LOAN_ADVANCE_AMOUNT);
				System.out.println("TOTAL_NO_INSTALMENTS"+TOTAL_NO_INSTALMENTS);
				System.out.println("AMT_RECOVD_UPTO_PRV_MONTH"+AMT_RECOVD_UPTO_PRV_MONTH);
				System.out.println("AMT_RECOVD_DUR_MONTH"+AMT_RECOVD_DUR_MONTH);
				System.out.println("CURRENT_INST_NO"+CURRENT_INST_NO);
				System.out.println("BAL_TO_BE_RECOVERED"+BAL_TO_BE_RECOVERED);
				System.out.println("userid"+userid);
				System.out.println("ts"+ts);
				System.out.println("OFFICE_ID"+OFFICE_ID);
				System.out.println("REMARKS"+REMARKS);
				System.out.println("AMT_TOBE_RECOVD_DUR_MONTH"+AMT_TOBE_RECOVD_DUR_MONTH);	
				System.out.println("SALARY_YEAR"+SALARY_YEAR);
				System.out.println("SALARY_MONTH"+SALARY_MONTH);
				System.out.println("SALARY_PROCESS_ID"+SALARY_PROCESS_ID);
				System.out.println("PAY_BILL_GROUP_ID"+PAY_BILL_GROUP_ID);
				System.out.println("EMPLOYEE_ID"+EMPLOYEE_ID);
				System.out.println("PAY_ELEMENT_ID"+PAY_ELEMENT_ID);
				
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET LOAN_ADVANCE_AMOUNT      = ?, " +
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  AMT_RECOVD_DUR_MONTH       = ?, " +
					"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? ," +
				
					"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");

			ps.setLong(1,LOAN_ADVANCE_AMOUNT );
			ps.setInt(2,TOTAL_NO_INSTALMENTS );
			ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
			ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
			ps.setInt(6,CURRENT_INST_NO );
			ps.setInt(7,BAL_INST_NO1);
			ps.setLong(8,BAL_INST_REC_AMT1);
			ps.setInt(9,BAL_INST_NO2);
			ps.setLong(10,BAL_INST_REC_AMT2);
			ps.setString(11,userid );
			ps.setTimestamp(12,ts );
			ps.setInt(13,OFFICE_ID );
			ps.setString(14,"FR" );
			ps.setString(15,REMARKS );		
			ps.setLong(16,BAL_TO_BE_RECOVERED);
			ps.setInt(17,SALARY_YEAR );
			ps.setInt(18,SALARY_MONTH );
			ps.setInt(19,SALARY_PROCESS_ID );
			ps.setString(20,PAY_BILL_GROUP_ID );				
			ps.setInt(21,EMPLOYEE_ID );
			ps.setString(22,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
		
			}
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D24") || PAY_ELEMENT_ID.equalsIgnoreCase("D26") ||PAY_ELEMENT_ID.equalsIgnoreCase("D28") || PAY_ELEMENT_ID.equalsIgnoreCase("D30") || PAY_ELEMENT_ID.equalsIgnoreCase("D32") || PAY_ELEMENT_ID.equalsIgnoreCase("D34") || PAY_ELEMENT_ID.equalsIgnoreCase("D35") || PAY_ELEMENT_ID.equalsIgnoreCase("D45")  || PAY_ELEMENT_ID.equalsIgnoreCase("D57") ||    PAY_ELEMENT_ID.equalsIgnoreCase("D17") ){
				ps=null;

				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				
				System.out.println(BAL_INST_NO1);
				System.out.println("BAL_INST_NO1"+BAL_INST_NO1);
				System.out.println("LOAN_ADVANCE_AMOUNT"+LOAN_ADVANCE_AMOUNT);
				System.out.println("TOTAL_NO_INSTALMENTS"+TOTAL_NO_INSTALMENTS);
				System.out.println("AMT_RECOVD_UPTO_PRV_MONTH"+AMT_RECOVD_UPTO_PRV_MONTH);
				System.out.println("AMT_RECOVD_DUR_MONTH"+AMT_RECOVD_DUR_MONTH);
				System.out.println("CURRENT_INST_NO"+CURRENT_INST_NO);
				System.out.println("BAL_TO_BE_RECOVERED"+BAL_TO_BE_RECOVERED);
				System.out.println("userid"+userid);
				System.out.println("ts"+ts);
				System.out.println("OFFICE_ID"+OFFICE_ID);
				System.out.println("REMARKS"+REMARKS);
				System.out.println("AMT_TOBE_RECOVD_DUR_MONTH"+AMT_TOBE_RECOVD_DUR_MONTH);	
				System.out.println("SALARY_YEAR"+SALARY_YEAR);
				System.out.println("SALARY_MONTH"+SALARY_MONTH);
				System.out.println("SALARY_PROCESS_ID"+SALARY_PROCESS_ID);
				System.out.println("PAY_BILL_GROUP_ID"+PAY_BILL_GROUP_ID);
				System.out.println("EMPLOYEE_ID"+EMPLOYEE_ID);
				System.out.println("PAY_ELEMENT_ID"+PAY_ELEMENT_ID);
				
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"FR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
		
			}
			
			else if(PAY_ELEMENT_ID.equalsIgnoreCase("D25") || PAY_ELEMENT_ID.equalsIgnoreCase("D27") ||PAY_ELEMENT_ID.equalsIgnoreCase("D29") || PAY_ELEMENT_ID.equalsIgnoreCase("D31") || PAY_ELEMENT_ID.equalsIgnoreCase("D46") || PAY_ELEMENT_ID.equalsIgnoreCase("D58") || PAY_ELEMENT_ID.equalsIgnoreCase("D33") ){
				
				ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =? , IS_RECOVERY_EFFECTED='Y'      "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"FR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
		
			}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D12") || PAY_ELEMENT_ID.equalsIgnoreCase("D14") ||PAY_ELEMENT_ID.equalsIgnoreCase("D16") || PAY_ELEMENT_ID.equalsIgnoreCase("D19") || PAY_ELEMENT_ID.equalsIgnoreCase("D21") || PAY_ELEMENT_ID.equalsIgnoreCase("D23")  ){
				
			ps=null;
				//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
				System.out.println(BAL_INST_NO1);
		
					
					ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
							"SET" +
							"  HBA_TYPE                   = ?, " +
							"  ACC_HEAD_CODE              = ?, " +
							" LOAN_ADVANCE_AMOUNT      = ?, " +
							
							"  TOTAL_NO_INSTALMENTS       = ?, " +
							"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
							
							"  AMT_RECOVD_DUR_MONTH       = ?, " +
							"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
							"  CURRENT_INST_NO            = ?, " +
							"BAL_INST_NO1=?," +
							"BAL_INST_REC_AMT1=?,"+
							"BAL_INST_NO2=?," +
							"BAL_INST_REC_AMT2=?,"+
							"  UPDATED_BY_USER_ID         = ?, " +
							"  UPDATED_DATE               =?, " +
							"  OFFICE_ID                  = ?, " +
							"  PROCESS_FLOW_ID            = ?," +
							"	REMARKS=? ," +
						
							"BAL_TO_BE_RECOVERED   =?  , IS_RECOVERY_EFFECTED='Y'     "+
							"WHERE  SALARY_YEAR              = ? " +
							"AND SALARY_MONTH             = ? " +
							"AND SALARY_PROCESS_ID        = ? " +
							"AND PAY_BILL_GROUP_ID        = ? " +
							"AND EMPLOYEE_ID              = ? " +
							"AND PAY_ELEMENT_ID           = ? ");
					ps.setString(1,HBA_TYPE );
					ps.setInt(2,ACC_HEAD_CODE );
					ps.setLong(3,LOAN_ADVANCE_AMOUNT );
					ps.setInt(4,TOTAL_NO_INSTALMENTS );
					ps.setLong(5,AMT_RECOVD_UPTO_PRV_MONTH );			
					ps.setLong(6,AMT_RECOVD_DUR_MONTH );			
					ps.setLong(7,AMT_TOBE_RECOVD_DUR_MONTH );	
					ps.setInt(8,CURRENT_INST_NO );
					ps.setInt(9,BAL_INST_NO1);
					ps.setLong(10,BAL_INST_REC_AMT1);
					ps.setInt(11,BAL_INST_NO2);
					ps.setLong(12,BAL_INST_REC_AMT2);
					ps.setString(13,userid );
					ps.setTimestamp(14,ts );
					ps.setInt(15,OFFICE_ID );
					ps.setString(16,"FR" );
					ps.setString(17,REMARKS );		
					ps.setLong(18,BAL_TO_BE_RECOVERED);
					ps.setInt(19,SALARY_YEAR );
					ps.setInt(20,SALARY_MONTH );
					ps.setInt(21,SALARY_PROCESS_ID );
					ps.setString(22,PAY_BILL_GROUP_ID );				
					ps.setInt(23,EMPLOYEE_ID );
					ps.setString(24,PAY_ELEMENT_ID );
					cnt=ps.executeUpdate();
		
			}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D11") || PAY_ELEMENT_ID.equalsIgnoreCase("D13") ||PAY_ELEMENT_ID.equalsIgnoreCase("D15") || PAY_ELEMENT_ID.equalsIgnoreCase("D18") || PAY_ELEMENT_ID.equalsIgnoreCase("D20") || PAY_ELEMENT_ID.equalsIgnoreCase("D22")  ){
			
			ps=null;
			//BAL_INST_NO1=TOTAL_NO_INSTALMENTS-CURRENT_INST_NO;
			//System.out.println(BAL_INST_NO1);
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
					"SET" +
					"  HBA_TYPE                   = ?, " +
					"  ACC_HEAD_CODE              = ?, " +
					" LOAN_ADVANCE_AMOUNT      = ?, " +
					
					"  TOTAL_NO_INSTALMENTS       = ?, " +
					"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
					
					"  AMT_RECOVD_DUR_MONTH       = ?, " +
					"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
					"  CURRENT_INST_NO            = ?, " +
					"BAL_INST_NO1=?," +
					"BAL_INST_REC_AMT1=?,"+
					"BAL_INST_NO2=?," +
					"BAL_INST_REC_AMT2=?,"+
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? ," +
				
					"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");
			ps.setString(1,HBA_TYPE );
			ps.setInt(2,ACC_HEAD_CODE );
			ps.setLong(3,LOAN_ADVANCE_AMOUNT );
			ps.setInt(4,TOTAL_NO_INSTALMENTS );
			ps.setLong(5,AMT_RECOVD_UPTO_PRV_MONTH );			
			ps.setLong(6,AMT_RECOVD_DUR_MONTH );			
			ps.setLong(7,AMT_TOBE_RECOVD_DUR_MONTH );	
			ps.setInt(8,CURRENT_INST_NO );
			ps.setInt(9,BAL_INST_NO1);
			ps.setLong(10,BAL_INST_REC_AMT1);
			ps.setInt(11,BAL_INST_NO2);
			ps.setLong(12,BAL_INST_REC_AMT2);
			ps.setString(13,userid );
			ps.setTimestamp(14,ts );
			ps.setInt(15,OFFICE_ID );
			ps.setString(16,"FR" );
			ps.setString(17,REMARKS );		
			ps.setLong(18,BAL_TO_BE_RECOVERED);
			ps.setInt(19,SALARY_YEAR );
			ps.setInt(20,SALARY_MONTH );
			ps.setInt(21,SALARY_PROCESS_ID );
			ps.setString(22,PAY_BILL_GROUP_ID );				
			ps.setInt(23,EMPLOYEE_ID );
			ps.setString(24,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();

	
		}
//		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D17") ){	
//			ps=null;
//			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
//					"  set REG_SUBS_AMT               = ?, " +
//					"  ARR_SUBS_AMT               = ?, " +
//					"  ARR_SUBS_INST_NO           =?, " +
//					"  ARR_SUBS_TOT_INST          = ?, " +
//					"  REFUND_AMOUNT              = ?, " +
//					"  REFUND_INST_NO             = ?, " +
//					"  REFUND_TOT_INST            = ?, " +
//					"  GPF_IMP_1PERC_DA           = ?, " +
//					"  REL_YEAR                   = ?, " +
//					"  REL_MONTH                  = ?, " +	
//		
//					"  UPDATED_BY_USER_ID         = ?, " +
//					"  UPDATED_DATE               =?, " +
//					"  OFFICE_ID                  = ?, " +
//					"  PROCESS_FLOW_ID            = ?," +
//					"	REMARKS=?  "  +
//					"WHERE  SALARY_YEAR              = ? " +
//					"AND SALARY_MONTH             = ? " +
//					"AND SALARY_PROCESS_ID        = ? " +
//					"AND PAY_BILL_GROUP_ID        = ? " +
//					"AND EMPLOYEE_ID              = ? " +
//					"AND PAY_ELEMENT_ID           = ? ");
//			ps.setInt(1,REG_SUBS_AMT );
//			ps.setInt(2,ARR_SUBS_AMT );
//			ps.setInt(3,ARR_SUBS_INST_NO );
//			ps.setInt(4,ARR_SUBS_TOT_INST );
//			ps.setInt(5,REFUND_AMOUNT );
//			ps.setInt(6,REFUND_INST_NO );
//			ps.setInt(7,REFUND_TOT_INST );
//			ps.setInt(8,GPF_IMP_1PERC_DA );
//			ps.setInt(9,REL_YEAR );
//			ps.setInt(10,REL_MONTH );
//			ps.setString(11,userid );
//			ps.setTimestamp(12,ts );
//			ps.setInt(13,OFFICE_ID );
//			ps.setString(14,"FR" );
//			ps.setString(15,REMARKS );
//			ps.setInt(16,SALARY_YEAR );
//			ps.setInt(17,SALARY_MONTH );
//			ps.setInt(18,SALARY_PROCESS_ID );
//			ps.setString(19,PAY_BILL_GROUP_ID );				
//			ps.setInt(20,EMPLOYEE_ID );
//			ps.setString(21,PAY_ELEMENT_ID );
//			cnt=ps.executeUpdate();
//			
//		}
		else if(PAY_ELEMENT_ID.equalsIgnoreCase("D91") || PAY_ELEMENT_ID.equalsIgnoreCase("D92") ||PAY_ELEMENT_ID.equalsIgnoreCase("D93") || PAY_ELEMENT_ID.equalsIgnoreCase("D94") || PAY_ELEMENT_ID.equalsIgnoreCase("D95")){
			ps=null;
			if(FLAG.equalsIgnoreCase("Y")){
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
				
				ps.setInt(1,AMT_RECOVD_DUR_MONTH );
				ps.setString(2,userid );
				ps.setTimestamp(3,ts );
				ps.setInt(4,OFFICE_ID );
				ps.setString(5,"FR" );
				ps.setString(6,REMARKS );
				ps.setInt(7,SALARY_YEAR );
				ps.setInt(8,SALARY_MONTH );
				ps.setInt(9,SALARY_PROCESS_ID );
				ps.setString(10,PAY_BILL_GROUP_ID );				
				ps.setInt(11,EMPLOYEE_ID );
				ps.setString(12,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
				
			}
			else{
				
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +
						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH       = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"BAL_INST_NO1=?," +
						"BAL_INST_REC_AMT1=?,"+
						"BAL_INST_NO2=?," +
						"BAL_INST_REC_AMT2=?,"+
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               =?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?," +
						"	REMARKS=? ," +
					
						"BAL_TO_BE_RECOVERED   =?   , IS_RECOVERY_EFFECTED='Y'    "+
						"WHERE  SALARY_YEAR              = ? " +
						"AND SALARY_MONTH             = ? " +
						"AND SALARY_PROCESS_ID        = ? " +
						"AND PAY_BILL_GROUP_ID        = ? " +
						"AND EMPLOYEE_ID              = ? " +
						"AND PAY_ELEMENT_ID           = ? ");
	
				ps.setLong(1,LOAN_ADVANCE_AMOUNT );
				ps.setInt(2,TOTAL_NO_INSTALMENTS );
				ps.setLong(3,AMT_RECOVD_UPTO_PRV_MONTH );			
				ps.setLong(4,AMT_RECOVD_DUR_MONTH );			
				ps.setLong(5,AMT_TOBE_RECOVD_DUR_MONTH );	
				ps.setInt(6,CURRENT_INST_NO );
				ps.setInt(7,BAL_INST_NO1);
				ps.setLong(8,BAL_INST_REC_AMT1);
				ps.setInt(9,BAL_INST_NO2);
				ps.setLong(10,BAL_INST_REC_AMT2);
				ps.setString(11,userid );
				ps.setTimestamp(12,ts );
				ps.setInt(13,OFFICE_ID );
				ps.setString(14,"FR" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
			}
					
					
		
		}
		else if(!PAY_ELEMENT_ID.equalsIgnoreCase("")){
			ps=null;
			ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN SET AMT_RECOVD_DUR_MONTH=?," +
					"  UPDATED_BY_USER_ID         = ?, " +
					"  UPDATED_DATE               =?, " +
					"  OFFICE_ID                  = ?, " +
					"  PROCESS_FLOW_ID            = ?," +
					"	REMARKS=? , IS_RECOVERY_EFFECTED='Y' "  +
					"WHERE  SALARY_YEAR              = ? " +
					"AND SALARY_MONTH             = ? " +
					"AND SALARY_PROCESS_ID        = ? " +
					"AND PAY_BILL_GROUP_ID        = ? " +
					"AND EMPLOYEE_ID              = ? " +
					"AND PAY_ELEMENT_ID           = ? ");
			
			ps.setInt(1,AMT_RECOVD_DUR_MONTH );
			ps.setString(2,userid );
			ps.setTimestamp(3,ts );
			ps.setInt(4,OFFICE_ID );
			ps.setString(5,"FR" );
			ps.setString(6,REMARKS );
			ps.setInt(7,SALARY_YEAR );
			ps.setInt(8,SALARY_MONTH );
			ps.setInt(9,SALARY_PROCESS_ID );
			ps.setString(10,PAY_BILL_GROUP_ID );				
			ps.setInt(11,EMPLOYEE_ID );
			ps.setString(12,PAY_ELEMENT_ID );
			cnt=ps.executeUpdate();
			
		}

			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			if(deduc_sub_type.equalsIgnoreCase("MSD") && !flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
	ps=con.prepareStatement("INSERT " +
			"INTO HRM_PAY_OFF_SPECIFIC_CAPTION " +
			"  ( " +
			"    ACCOUNTING_FOR_OFFICE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    PAY_ELEMENT_ID, " +
			"    PAY_ELEMENT_CAPTION, " +
			"    PAY_ELEMENT_CAPTION_SHORT, " +
			"    ACCOUNTING_UNIT_ID, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID," +
			"PAY_BILL_GROUP_ID" +
			" " +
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
			"    clock_timestamp(), " +
			"    ?," +
			"? " +
			"  )");
			ps.setInt(1, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(2, SALARY_YEAR);
			ps.setInt(3, SALARY_MONTH);
			ps.setString(4, PAY_ELEMENT_ID);
			ps.setString(5, PAY_ELEMENT_CAPTION);
			ps.setString(6, PAY_ELEMENT_CAPTION_SHORT);
			ps.setInt(7, ACCOUNTING_UNIT_ID);
			ps.setString(8, userid);
			ps.setString(9, "FR");
			ps.setString(10, PAY_BILL_GROUP_ID);
			cnt=ps.executeUpdate();
		}
else if(deduc_sub_type.equalsIgnoreCase("MSD") && flow_id.equalsIgnoreCase("CR")){
				cnt=0;
				System.out.println("Here come");
			ps=null;
			ps=con.prepareStatement("UPDATE  HRM_PAY_OFF_SPECIFIC_CAPTION set Pay_Element_Caption = ?, " +
					"  PAY_ELEMENT_CAPTION_SHORT                             = ?, " +
					"  Updated_By_User_Id                                    = ?, " +
					"  Updated_Date                                          = clock_timestamp(), " +
					"  Process_Flow_Id                                       = ? " +
					"WHERE ACCOUNTING_FOR_OFFICE_ID                          = ? " +
					"AND SALARY_YEAR                                         = ? " +
					"AND SALARY_MONTH                                        = ? " +
					"AND Pay_Element_Id                                      = ? " +
					"AND Pay_Bill_Group_Id                                   = ?");
			ps.setString(1, PAY_ELEMENT_CAPTION);
			ps.setString(2, PAY_ELEMENT_CAPTION_SHORT);
			ps.setString(3, userid);
			ps.setString(4, "FR");
			ps.setInt(5, ACCOUNTING_FOR_OFFICE_ID);
			ps.setInt(6, SALARY_YEAR);
			ps.setInt(7, SALARY_MONTH);
			ps.setString(8, PAY_ELEMENT_ID);
			ps.setString(9, PAY_BILL_GROUP_ID);				
			cnt=ps.executeUpdate();
			}
		System.out.println(cnt);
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
		ps=con.prepareStatement("delete from HRM_PAY_EMP_RECOVERY_TRN  WHERE  SALARY_YEAR = ? " +
"AND SALARY_MONTH             = ? " +
"AND SALARY_PROCESS_ID        = ? " +
"AND PAY_BILL_GROUP_ID        = ? " +
"AND EMPLOYEE_ID              = ? " +
"AND PAY_ELEMENT_ID           = ?" );
		ps.setInt(1,SALARY_YEAR );
		ps.setInt(2,SALARY_MONTH );
		ps.setInt(3,SALARY_PROCESS_ID );
		ps.setString(4,PAY_BILL_GROUP_ID );				
		ps.setInt(5,EMPLOYEE_ID );
		ps.setString(6,PAY_ELEMENT_ID );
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
