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
public class Hrm_Emp_monthly_loansrecov_Updation extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}



public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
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
		xml="";
xml="<response>";	
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
		
		System.out.println("command :"+command);
		
		
		
		
		
		
		
		
	try{
	
	
		if(command.equalsIgnoreCase("add")){
			
			
			
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String deduc_sub_type=request.getParameter("deduc_sub_type");

			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			int LOAN_ADVANCE_AMOUNT=Integer.parseInt(request.getParameter("LOAN_ADVANCE_AMOUNT"));
			int TOTAL_NO_INSTALMENTS=Integer.parseInt(request.getParameter("TOTAL_NO_INSTALMENTS"));
			int AMT_RECOVD_UPTO_PRV_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
			int AMT_TOBE_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
			int AMT_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_DUR_MONTH"));
			int BAL_TO_BE_RECOVERED=Integer.parseInt(request.getParameter("BAL_TO_BE_RECOVERED"));
			
			int EFFECTIVE_FROM_YEAR=Integer.parseInt(request.getParameter("REL_YEAR"));
			int EFFECTIVE_FROM_MONTH=Integer.parseInt(request.getParameter("REL_MONTH"));
			int BAL_INST_NO1=Integer.parseInt(request.getParameter("BAL_INST_NO1"));
			int BAL_INST_REC_AMT1=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT1"));
			int BAL_INST_NO2=Integer.parseInt(request.getParameter("BAL_INST_NO2"));
			int BAL_INST_REC_AMT2=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT2"));		
			String REMARKS=request.getParameter("REMARKS");

			int CURRENT_INST_NO=1;

			
			
			
			
			
			
			
			
			
			
			
			cnt=0;
			System.out.println("ADD");
			xml=xml+"<command>add</command>";
			try{
				String CR="CR";
				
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
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    OFFICE_ID, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS, " +						
						"    EFFECTIVE_FROM_YEAR, " +
						"    EFFECTIVE_FROM_MONTH, " +
						"    BAL_INST_NO1, " +
						"    BAL_INST_REC_AMT1, " +
						"    BAL_INST_NO2, " +
						"    BAL_INST_REC_AMT2 " +
						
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
						"    ? )"  );	
										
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
																			
										ps.setString(17,userid );
										ps.setTimestamp(18,ts );
										ps.setInt(19,OFFICE_ID );
										ps.setString(20,"CR" );
												
										ps.setString(21,REMARKS );
										
										
										ps.setInt(22,EFFECTIVE_FROM_YEAR );
										ps.setInt(23,EFFECTIVE_FROM_MONTH );
										ps.setInt(24,BAL_INST_NO1 );
										ps.setInt(25,BAL_INST_REC_AMT1 );
										ps.setInt(26,BAL_INST_NO2 );
										ps.setInt(27,BAL_INST_REC_AMT2 );
										
										
										System.out.println("Query Executed");
										
										cnt=ps.executeUpdate();	
									
										
									System.out.println(cnt);
									if(cnt>0)
										xml=xml+"<flag>success</flag>";
									else
										xml=xml+"<flag>failure</flag>";
				

				
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		else if(command.equalsIgnoreCase("update"))
		{
			
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String deduc_sub_type=request.getParameter("deduc_sub_type");

			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			int LOAN_ADVANCE_AMOUNT=Integer.parseInt(request.getParameter("LOAN_ADVANCE_AMOUNT"));
			int TOTAL_NO_INSTALMENTS=Integer.parseInt(request.getParameter("TOTAL_NO_INSTALMENTS"));
			int AMT_RECOVD_UPTO_PRV_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
			int AMT_TOBE_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
			int AMT_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_DUR_MONTH"));
			int BAL_TO_BE_RECOVERED=Integer.parseInt(request.getParameter("BAL_TO_BE_RECOVERED"));
			
			int EFFECTIVE_FROM_YEAR=Integer.parseInt(request.getParameter("REL_YEAR"));
			int EFFECTIVE_FROM_MONTH=Integer.parseInt(request.getParameter("REL_MONTH"));
			int BAL_INST_NO1=Integer.parseInt(request.getParameter("BAL_INST_NO1"));
			int BAL_INST_REC_AMT1=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT1"));
			int BAL_INST_NO2=Integer.parseInt(request.getParameter("BAL_INST_NO2"));
			int BAL_INST_REC_AMT2=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT2"));		
			String REMARKS=request.getParameter("REMARKS");

			int CURRENT_INST_NO=1;

			
			
			
			
			
			
			cnt=0;
			System.out.println("update");
			xml=xml+"<command>update</command>";
			try{
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH  = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"  BAL_INST_NO1               = ?, " +
						"  BAL_INST_REC_AMT1          = ?, " +
						"  BAL_INST_NO2               = ?, " +
						"  BAL_INST_REC_AMT2          = ?, " +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               = ?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?, " +
						"  REMARKS                    = ?, " +
						"  BAL_TO_BE_RECOVERED        = ? " +
						" WHERE  SALARY_YEAR           = ?" +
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
				ps.setString(14,"MD" );
				ps.setString(15,REMARKS );		
				ps.setLong(16,BAL_TO_BE_RECOVERED);
				ps.setInt(17,SALARY_YEAR );
				ps.setInt(18,SALARY_MONTH );
				ps.setInt(19,SALARY_PROCESS_ID );
				ps.setString(20,PAY_BILL_GROUP_ID );				
				ps.setInt(21,EMPLOYEE_ID );
				ps.setString(22,PAY_ELEMENT_ID );
				cnt=ps.executeUpdate();
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
				
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
		}
		else if(command.equalsIgnoreCase("validate"))
		{
			
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String deduc_sub_type=request.getParameter("deduc_sub_type");

			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			int LOAN_ADVANCE_AMOUNT=Integer.parseInt(request.getParameter("LOAN_ADVANCE_AMOUNT"));
			int TOTAL_NO_INSTALMENTS=Integer.parseInt(request.getParameter("TOTAL_NO_INSTALMENTS"));
			int AMT_RECOVD_UPTO_PRV_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
			int AMT_TOBE_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
			int AMT_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_DUR_MONTH"));
			int BAL_TO_BE_RECOVERED=Integer.parseInt(request.getParameter("BAL_TO_BE_RECOVERED"));
			
			int EFFECTIVE_FROM_YEAR=Integer.parseInt(request.getParameter("REL_YEAR"));
			int EFFECTIVE_FROM_MONTH=Integer.parseInt(request.getParameter("REL_MONTH"));
			int BAL_INST_NO1=Integer.parseInt(request.getParameter("BAL_INST_NO1"));
			int BAL_INST_REC_AMT1=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT1"));
			int BAL_INST_NO2=Integer.parseInt(request.getParameter("BAL_INST_NO2"));
			int BAL_INST_REC_AMT2=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT2"));		
			String REMARKS=request.getParameter("REMARKS");

			int CURRENT_INST_NO=1;

			
			
			
			
			
			
			
			
			cnt=0;
			System.out.println("validate");
			xml=xml+"<command>validate</command>";
			try{
				ps=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " +
						"SET LOAN_ADVANCE_AMOUNT      = ?, " +
						"  TOTAL_NO_INSTALMENTS       = ?, " +
						"  AMT_RECOVD_UPTO_PRV_MONTH  = ?, " +						
						"  AMT_RECOVD_DUR_MONTH       = ?, " +
						"  AMT_TOBE_RECOVD_DUR_MONTH  = ?, " +
						"  CURRENT_INST_NO            = ?, " +
						"  BAL_INST_NO1               = ?, " +
						"  BAL_INST_REC_AMT1          = ?, " +
						"  BAL_INST_NO2               = ?, " +
						"  BAL_INST_REC_AMT2          = ?, " +
						"  UPDATED_BY_USER_ID         = ?, " +
						"  UPDATED_DATE               = ?, " +
						"  OFFICE_ID                  = ?, " +
						"  PROCESS_FLOW_ID            = ?, " +
						"  REMARKS                    = ?, " +
						"  BAL_TO_BE_RECOVERED        = ? " +
						" WHERE  SALARY_YEAR           = ?" +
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
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
				
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
		}
		
	
		else if(command.equalsIgnoreCase("delete")){
			
			
			
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String deduc_sub_type=request.getParameter("deduc_sub_type");

			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
			int LOAN_ADVANCE_AMOUNT=Integer.parseInt(request.getParameter("LOAN_ADVANCE_AMOUNT"));
			int TOTAL_NO_INSTALMENTS=Integer.parseInt(request.getParameter("TOTAL_NO_INSTALMENTS"));
			int AMT_RECOVD_UPTO_PRV_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_UPTO_PRV_MONTH"));
			int AMT_TOBE_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_TOBE_RECOVD_DUR_MONTH"));
			int AMT_RECOVD_DUR_MONTH=Integer.parseInt(request.getParameter("AMT_RECOVD_DUR_MONTH"));
			int BAL_TO_BE_RECOVERED=Integer.parseInt(request.getParameter("BAL_TO_BE_RECOVERED"));
			
			int EFFECTIVE_FROM_YEAR=Integer.parseInt(request.getParameter("REL_YEAR"));
			int EFFECTIVE_FROM_MONTH=Integer.parseInt(request.getParameter("REL_MONTH"));
			int BAL_INST_NO1=Integer.parseInt(request.getParameter("BAL_INST_NO1"));
			int BAL_INST_REC_AMT1=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT1"));
			int BAL_INST_NO2=Integer.parseInt(request.getParameter("BAL_INST_NO2"));
			int BAL_INST_REC_AMT2=Integer.parseInt(request.getParameter("BAL_INST_REC_AMT2"));		
			String REMARKS=request.getParameter("REMARKS");

			int CURRENT_INST_NO=1;

			
			
			
			
			
			
			
			
			
			
			
			
			
			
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
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
		
		else if(command.equalsIgnoreCase("getData"))
		{
			System.out.println("Come on ");
			
			
		
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			System.out.println("Come on " +SALARY_YEAR);
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String deduc_sub_type=request.getParameter("deduc_sub_type");
			System.out.println("Come on " +deduc_sub_type);
			
			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int EMPLOYEE_ID=Integer.parseInt(request.getParameter("EMPLOYEE_ID"));
			String PAY_ELEMENT_ID=request.getParameter("PAY_ELEMENT_ID");
		

		
			
			
			System.out.println("getdata");
			xml=xml+"<command>getData</command>";
			try
			{
				String sql ="SELECT LOAN_ADVANCE_AMOUNT, " 
							+"  BAL_INST_NO1, " 
							+"  BAL_INST_REC_AMT1, " 
							+"  BAL_INST_NO2, " 
							+"  BAL_INST_REC_AMT2, " 
							+"  EFFECTIVE_FROM_YEAR, " 
							+"  EFFECTIVE_FROM_MONTH, " 
							+"  REMARKS ,PROCESS_FLOW_ID " 
							+"FROM HRM_PAY_EMP_RECOVERY_TRN " 
							+"WHERE EMPLOYEE_ID    =? " 
							+"AND SALARY_YEAR      =? " 
							+"AND SALARY_MONTH     =? " 
							+"AND PAY_ELEMENT_ID   =? " 
							+"AND SALARY_PROCESS_ID=?";
				
				ps=con.prepareStatement(sql);
				ps.setInt(1,EMPLOYEE_ID );
				ps.setInt(2,SALARY_YEAR );
				ps.setInt(3,SALARY_MONTH );
				ps.setString(4,PAY_ELEMENT_ID );
				ps.setInt(5,SALARY_PROCESS_ID );
			
			  ResultSet rs= ps.executeQuery();			
			
			  while(rs.next())
			  {
				  xml=xml+"<LOAN_ADVANCE_AMOUNT>"+rs.getInt("LOAN_ADVANCE_AMOUNT")+"</LOAN_ADVANCE_AMOUNT>";
				  xml=xml+"<BAL_INST_NO1>"+rs.getInt("BAL_INST_NO1")+"</BAL_INST_NO1>";
				  xml=xml+"<BAL_INST_REC_AMT1>"+rs.getInt("BAL_INST_REC_AMT1")+"</BAL_INST_REC_AMT1>";
				  xml=xml+"<BAL_INST_NO2>"+rs.getInt("BAL_INST_NO2")+"</BAL_INST_NO2>";
				  xml=xml+"<BAL_INST_REC_AMT2>"+rs.getInt("BAL_INST_REC_AMT2")+"</BAL_INST_REC_AMT2>";
				  xml=xml+"<EFFECTIVE_FROM_YEAR>"+rs.getInt("EFFECTIVE_FROM_YEAR")+"</EFFECTIVE_FROM_YEAR>";
				  xml=xml+"<EFFECTIVE_FROM_MONTH>"+rs.getInt("EFFECTIVE_FROM_MONTH")+"</EFFECTIVE_FROM_MONTH>";
				  xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				  xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				  
				  
				  
			  }
			  xml=xml+"<flag>success</flag>";
				
			}
			catch(Exception e)
			{
				xml=xml+"<flag>failure</flag>";
				e.printStackTrace();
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
