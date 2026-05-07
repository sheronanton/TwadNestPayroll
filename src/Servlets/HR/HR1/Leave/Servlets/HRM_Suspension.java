package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class HRM_Suspension
 */
public class HRM_Suspension extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HRM_Suspension() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection connection=null;
        ResultSet resultSet=null;
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();
        String strCommand = "";
        String sql = ""; 
        String xml="";        
        response.setHeader("Cache-Control","no-cache");
        HttpSession session=request.getSession(false);
        String userid=(String)session.getAttribute("UserId");
        try{            
            if(session==null){
                //System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
               return;
            }
            //System.out.println(session);                
        }catch(Exception e){
           System.out.println("Redirect Error :"+e);
        }
        try{
          strCommand = request.getParameter("command");
          //System.out.println("command "+strCommand);
        }catch(Exception e){
          e.printStackTrace();
        }
        try{            
   			  LoadDriver driver = new LoadDriver();
   			  connection = driver.getConnection();
   		}catch (Exception e){
   			if(strCommand.equalsIgnoreCase("loadleavereqid")){
   				xml="Database Service not Available";
   			}else{
   				xml="<response><status>success</status><value>databaseError</value></response>";
   			}
   			pw.write(xml);
   			pw.flush();
   			pw.close();	
   			System.out.println("databse connection error");
   			return;
		}
   		if(strCommand.equalsIgnoreCase("accoffid")){
   			int accountId = Integer.parseInt(request.getParameter("accountId"));   
   			int change = 0;
   			try {
   				xml = "";
   				//sql="select ACCOUNTING_FOR_OFFICE_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_UNIT_ID=?";
   				sql="SELECT a.ACCOUNTING_FOR_OFFICE_ID AS ACCOUNTING_FOR_OFFICE_ID, " +
   				"  b.OFFICE_NAME                   AS OFFICE_NAME " +
   				"FROM " +
   				"  (SELECT ACCOUNTING_FOR_OFFICE_ID " +
   				"  FROM FAS_MST_ACCT_UNIT_OFFICES " +
   				"  WHERE ACCOUNTING_UNIT_ID=? " +
   				"  )a " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " +
   				"  )b " +
   				"ON a.ACCOUNTING_FOR_OFFICE_ID=b.OFFICE_ID";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, accountId);
				resultSet = preparedStatement.executeQuery();
				xml+="<response><command>account</command>";
				while(resultSet.next()){
					xml+="<ACCOUNTING_OFFICE_ID>"+resultSet.getInt("ACCOUNTING_FOR_OFFICE_ID")+"</ACCOUNTING_OFFICE_ID>"
					+"<OFFICE_NAME>"+resultSet.getString("OFFICE_NAME")+"</OFFICE_NAME>";
					change++;
				}
				if(change == 0){
					xml+="<status>nodata</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();	
   		}
   		if(strCommand.equalsIgnoreCase("paybill")){
   			int accountingOffice = Integer.parseInt(request.getParameter("accountingOffice"));
   			xml = "";
   			int change = 0;
			try {
				sql="select pay_bill_group_id,pay_bill_group_desc from HRM_PAY_BILL_GROUP_MST where OFFICE_ID=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, accountingOffice);
				resultSet = preparedStatement.executeQuery();
				xml+="<response><command>paybill</command>";
				while(resultSet.next()){
					xml+="<pay_bill_group_id>"+resultSet.getString("pay_bill_group_id")+"</pay_bill_group_id>"
					+"<pay_bill_group_desc>"+resultSet.getString("pay_bill_group_desc")+"</pay_bill_group_desc>";
					change++;
				}
				if(change == 0){
					xml+="<status>nodata</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("checkEmploy")){
   			int accountId = Integer.parseInt(request.getParameter("accountId"));
   			int accountingOffice = Integer.parseInt(request.getParameter("accountingOffice"));
   			String billGroups = request.getParameter("billGroups");
   			int employeeId = Integer.parseInt(request.getParameter("employeeId"));
   			xml = "";
   			int change = 0;
   			try {
   				sql="SELECT e.EMPLOYEE_NAME AS EMPLOYEE_NAME,c.DESIGNATION as DESIGNATION " +
   				"FROM " +
   				"  (SELECT EMPLOYEE_ID " +
   				"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
   				"  WHERE EMPLOYEE_ID           =? " +
   				"  AND ACCOUNTING_UNIT_ID      =? " +
   				"  AND ACCOUNTING_FOR_OFFICE_ID=? " +
   				"  AND PAY_BILL_GROUP_ID =? " +
   				"  )a " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT EMPLOYEE_ID AS emp_curr, " +
   				"    OFFICE_ID, " +
   				"    DESIGNATION_ID " +
   				"  FROM HRM_EMP_CURRENT_POSTING " +
   				"  )b " +
   				"ON b.emp_curr=a.employee_id " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT DESIGNATION_ID AS des_id,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
   				"  )c " +
   				"ON c.des_id=b.DESIGNATION_ID " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT office_id AS off_id,office_name FROM com_mst_offices " +
   				"  )d " +
   				"ON d.off_id=b.office_id " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT EMPLOYEE_ID,EMPLOYEE_NAME FROM HRM_MST_EMPLOYEES " +
   				"  )e " +
   				"ON e.EMPLOYEE_ID=b.emp_curr";   				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);
				preparedStatement.setInt(2, accountId);
				preparedStatement.setInt(3, accountingOffice);
				preparedStatement.setString(4, billGroups);
				resultSet = preparedStatement.executeQuery();
				xml+="<response><command>empdetail</command>";
				if(resultSet.next()){					
					xml+="<EMPLOYEE_NAME>"+resultSet.getString("EMPLOYEE_NAME")+"</EMPLOYEE_NAME>"
						+"<DESIGNATION>"+resultSet.getString("DESIGNATION")+"</DESIGNATION>";
					change++;
				}
				if(change == 0){
					xml+="<status>nodata</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("Add")){
   			CommonModel common = new CommonModel();
   			int isInsert = 0;
   			int subsenceId = 0;
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			int accountingId = Integer.parseInt(request.getParameter("accountUnit"));
   			int reportingOffId = Integer.parseInt(request.getParameter("officeId"));
   			java.sql.Date dat_report = common.date_convertion(request.getParameter("rep_date"));
   			String paybill = request.getParameter("billGroups");
   			java.sql.Date dat_suspen = common.date_convertion(request.getParameter("suspension_date"));
   			java.sql.Date dat_to_suspen = common.date_convertion(request.getParameter("todate"));
   			int subsistAllow = Integer.parseInt(request.getParameter("subAllow"));
   			int lastOfficeId = Integer.parseInt(request.getParameter("last_office"));
   			boolean susbsenceStatus = false;
   			String remarks = request.getParameter("remarks");
   			String authName = request.getParameter("auth_name");
   			String authDesign = request.getParameter("auth_desig");   			
   			xml = "";
   			try {
   				sql="select max(SUSPEND_REPORT_ID) as max from HRM_DP_EMP_SUSPENDED_MST";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					if(resultSet.getString("max") != null){
						subsenceId = resultSet.getInt("max");
						subsenceId += 1;
					}else{
						subsenceId += 1;
					}
					
				}else{
					subsenceId += 1;
					isInsert++;
				}				
				//System.out.println("subsenceId "+subsenceId+" employeeId "+employeeId);
				sql="select * from HRM_DP_EMP_SUSPENDED_MST where EMPLOYEE_ID=? and SUSPENSION_STATUS IN ('open')";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					susbsenceStatus = true;
					
				}
				if(!susbsenceStatus){
					//Statement statement = connection.createStatement();
					sql="insert into HRM_DP_EMP_SUSPENDED_MST(SUSPEND_REPORT_ID,EMPLOYEE_ID,ACCOUNTING_UNIT_ID,REPORTING_OFFICE_ID,REPORT_DATE,PAY_BILL_GROUP_ID,SUSPENDED_FROM_DATE,SUSPENDED_TO_DATE,SUBSISTENCE_ALLOWANCE,SUSPENSION_STATUS,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,LAST_WORKING_OFFICE_ID,REPORTING_AUTH_NAME,REPORTING_AUTH_DESIG)values" +
															"(?,?,?,?,?,?,?,?,?,'open',?,?,clock_timestamp(),'CR',?,?,?)";
					//System.out.println("sql "+sql);
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, subsenceId);
					preparedStatement.setInt(2, employeeId);
					preparedStatement.setInt(3, accountingId);
					preparedStatement.setInt(4, reportingOffId);
					preparedStatement.setDate(5, dat_report);
					preparedStatement.setString(6, paybill);
					preparedStatement.setDate(7, dat_suspen);
					preparedStatement.setDate(8, dat_to_suspen);
					preparedStatement.setInt(9, subsistAllow);
					preparedStatement.setString(10, remarks);
					preparedStatement.setString(11, userid);
					preparedStatement.setInt(12, lastOfficeId);
					preparedStatement.setString(13, authName);
					preparedStatement.setString(14, authDesign);
					isInsert = preparedStatement.executeUpdate();
					//isInsert = statement.executeUpdate(sql);
					System.out.println("isInsert within if"+isInsert);
				}
				System.out.println("isInsert after if"+isInsert);
					if(isInsert == 0){
						xml ="<response><command>Notadded</command><status>success</status></response>";
					}else{
						xml ="<response><command>Add</command><status>success</status></response>";
					}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equals("listUser")){
   			int accountUnit = Integer.parseInt(request.getParameter("accountUnit"));
   			int accountOff = Integer.parseInt(request.getParameter("accountOff"));
   			String paybill = request.getParameter("paybill");   			
   			boolean isEmpty = true;
   			xml = "";
			try {
				sql="SELECT distinct a.EMPLOYEE_ID AS EMPLOYEE_ID, " +
				"  d.EMPLOYEE_NAME||'.'||d.EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
				"  b.ACCOUNTING_UNIT_ID, " +
				"  b.ACCOUNTING_UNIT_OFFICE_ID " +
				"FROM " +
				"  (SELECT EMPLOYEE_ID, " +
				"    ACCOUNTING_UNIT_ID " +
				"  FROM HRM_DP_EMP_SUSPENDED_MST " +
				"  WHERE ACCOUNTING_UNIT_ID=? " +
				"  AND PAY_BILL_GROUP_ID   =? " +
				"  )a " +
				"LEFT OUTER JOIN " +
				"  (SELECT ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_OFFICE_ID FROM FAS_MST_ACCT_UNITS " +
				"  )b " +
				"ON a.ACCOUNTING_UNIT_ID=b.ACCOUNTING_UNIT_ID " +
				"LEFT OUTER JOIN " +
				"  (SELECT ACCOUNTING_UNIT_ID, " +
				"    ACCOUNTING_FOR_OFFICE_ID " +
				"  FROM fas_mst_acct_unit_offices " +
				"  WHERE ACCOUNTING_FOR_OFFICE_ID=?" +
				"  )c " +
				"ON a.ACCOUNTING_UNIT_ID=c.ACCOUNTING_UNIT_ID " +
				"LEFT OUTER JOIN " +
				"  (SELECT EMPLOYEE_ID,EMPLOYEE_NAME,EMPLOYEE_INITIAL FROM HRM_MST_EMPLOYEES " +
				"  )d " +
				"ON a.EMPLOYEE_ID=d.EMPLOYEE_ID";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, accountUnit);
				preparedStatement.setString(2, paybill);
				preparedStatement.setInt(3, accountOff);
				resultSet = preparedStatement.executeQuery();
				xml +="<response><command>listuser</command>"; 
				while(resultSet.next()){					
					xml +="<EMPLOYEE_ID>"+resultSet.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>"
						+"<EMPLOYEE_NAME>"+resultSet.getString("EMPLOYEE_NAME")+"</EMPLOYEE_NAME>";
					isEmpty = false;
				}
				if(isEmpty){					
					xml +="<status>nodata</status>";
				}else{					
					xml +="<status>success</status>";
				}
				xml +="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();

   		}
   		if(strCommand.equalsIgnoreCase("suspension")){
   			int employeeId = Integer.parseInt(request.getParameter("employeeId"));
   			xml = "";
   			boolean isEmpty = true;
   			try {
   				sql="SELECT b.DESIGNATION AS DESIGNATION " +
   				"FROM " +
   				"  (SELECT EMPLOYEE_ID, " +
   				"    OFFICE_ID, " +
   				"    DESIGNATION_ID " +
   				"  FROM HRM_EMP_CURRENT_POSTING " +
   				"  WHERE EMPLOYEE_ID=? " +
   				"  )a " +
   				"LEFT OUTER JOIN " +
   				"  (SELECT DESIGNATION_ID AS des_id,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
   				"  )b " +
   				"ON b.des_id=a.DESIGNATION_ID" ;
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);
				resultSet = preparedStatement.executeQuery();
				xml += "<response><command>suspension</command>";
				if(resultSet.next()){
					xml +="<DESIGNATION>"+resultSet.getString("DESIGNATION")+"</DESIGNATION>";
				}
				sql="SELECT SUSPEND_REPORT_ID FROM HRM_DP_EMP_SUSPENDED_MST WHERE EMPLOYEE_ID=? AND SUSPENSION_STATUS IN 'open' AND PROCESS_FLOW_ID<>'FR'";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);
				resultSet = preparedStatement.executeQuery();				
				while(resultSet.next()){
					xml +="<SUSPEND_REPORT_ID>"+resultSet.getInt("SUSPEND_REPORT_ID")+"</SUSPEND_REPORT_ID>";
					isEmpty = false;
				}
				if(isEmpty){
					xml +="<status>nodata</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml += "</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
   			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("suspensionDetails")){
   			int suspensionId = Integer.parseInt(request.getParameter("suspensionId"));
   			SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd");
   			SimpleDateFormat output = new SimpleDateFormat("dd/MM/yyyy");
   			boolean isEmpty = true;
   			xml = "";
   			try {
   				sql="select * from HRM_DP_EMP_SUSPENDED_MST where SUSPEND_REPORT_ID=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, suspensionId);
				resultSet = preparedStatement.executeQuery();
				xml +="<response><command>suspensiondetail</command>";
				while(resultSet.next()){
					Date date1 =(Date) input.parse(resultSet.getString("SUSPENDED_FROM_DATE"));
					Date date2 =(Date) input.parse(resultSet.getString("SUSPENDED_TO_DATE"));
					Date date3 =(Date) input.parse(resultSet.getString("REPORT_DATE"));
					xml +="<SUSPENDED_FROM_DATE>"+output.format(date1)+"</SUSPENDED_FROM_DATE>"
						+"<SUSPENDED_TO_DATE>"+output.format(date2)+"</SUSPENDED_TO_DATE>"
						+"<LAST_WORKING_OFFICE_ID>"+resultSet.getInt("LAST_WORKING_OFFICE_ID")+"</LAST_WORKING_OFFICE_ID>"
						+"<SUBSISTENCE_ALLOWANCE>"+resultSet.getInt("SUBSISTENCE_ALLOWANCE")+"</SUBSISTENCE_ALLOWANCE>"
						+"<REPORTING_AUTH_NAME>"+resultSet.getString("REPORTING_AUTH_NAME")+"</REPORTING_AUTH_NAME>"
						+"<REPORTING_AUTH_DESIG>"+resultSet.getString("REPORTING_AUTH_DESIG")+"</REPORTING_AUTH_DESIG>"
						+"<REPORT_DATE>"+output.format(date3)+"</REPORT_DATE>"
						+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>";
						isEmpty = false;
				}
				if(isEmpty){
					xml +="<status>nodata</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
   			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("Update")){
   			CommonModel common = new CommonModel();
   			int suspensionId = Integer.parseInt(request.getParameter("suspensionId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			int accountingId = Integer.parseInt(request.getParameter("accountUnit"));
   			int reportingOffId = Integer.parseInt(request.getParameter("officeId"));
   			java.sql.Date dat_report = common.date_convertion(request.getParameter("rep_date"));
   			String paybill = request.getParameter("billGroups");
   			java.sql.Date dat_suspen = common.date_convertion(request.getParameter("suspension_date"));
   			java.sql.Date dat_to_suspen = common.date_convertion(request.getParameter("todate"));
   			int subsistAllow = Integer.parseInt(request.getParameter("subAllow"));
   			int lastOfficeId = Integer.parseInt(request.getParameter("last_office"));   			
   			String remarks = request.getParameter("remarks");
   			String authName = request.getParameter("auth_name");
   			String authDesign = request.getParameter("auth_desig");
   			xml = "";
   			int change = 0;
   			try {
   				sql="update HRM_DP_EMP_SUSPENDED_MST set REPORT_DATE=?,SUSPENDED_FROM_DATE=?,SUSPENDED_TO_DATE=?,SUBSISTENCE_ALLOWANCE=?," +
   						"SUSPENSION_STATUS='open',REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD'," +
   						"LAST_WORKING_OFFICE_ID=?,REPORTING_AUTH_NAME=?,REPORTING_AUTH_DESIG=? where SUSPEND_REPORT_ID=?" ;   				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setDate(1, dat_report);
				preparedStatement.setDate(2, dat_suspen);
				preparedStatement.setDate(3, dat_to_suspen);
				preparedStatement.setInt(4, subsistAllow);
				preparedStatement.setString(5, remarks);
				preparedStatement.setString(6, userid);
				preparedStatement.setInt(7, lastOfficeId);
				preparedStatement.setString(8, authName);
				preparedStatement.setString(9, authDesign);
				preparedStatement.setInt(10, suspensionId);
				change = preparedStatement.executeUpdate();
				if(change == 0){
					xml = "<response><command>update</command><status>fail</status></response>";
				}else{
					xml = "<response><command>update</command><status>success</status></response>";
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("Delete")){
   			int suspensionId = Integer.parseInt(request.getParameter("suspensionId"));
   			int change = 0;
   			try {
   				sql = "delete from HRM_DP_EMP_SUSPENDED_MST where SUSPEND_REPORT_ID=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, suspensionId);
				change = preparedStatement.executeUpdate();
				if(change == 0){
					xml = "<response><command>delete</command><status>fail</status></response>";
				}else{
					xml = "<response><command>delete</command><status>success</status></response>";
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("Validate")){
   			CommonModel common = new CommonModel();
   			int suspensionId = Integer.parseInt(request.getParameter("suspensionId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			int accountingId = Integer.parseInt(request.getParameter("accountUnit"));
   			int reportingOffId = Integer.parseInt(request.getParameter("officeId"));
   			java.sql.Date dat_report = common.date_convertion(request.getParameter("rep_date"));
   			String paybill = request.getParameter("billGroups");
   			java.sql.Date dat_suspen = common.date_convertion(request.getParameter("suspension_date"));
   			java.sql.Date dat_to_suspen = common.date_convertion(request.getParameter("todate"));
   			int subsistAllow = Integer.parseInt(request.getParameter("subAllow"));
   			int lastOfficeId = Integer.parseInt(request.getParameter("last_office"));   			
   			String remarks = request.getParameter("remarks");
   			String authName = request.getParameter("auth_name");
   			String authDesign = request.getParameter("auth_desig");
   			xml = "";
   			int change = 0;
   			try {
   				sql="update HRM_DP_EMP_SUSPENDED_MST set REPORT_DATE=?,SUSPENDED_FROM_DATE=?,SUSPENDED_TO_DATE=?,SUBSISTENCE_ALLOWANCE=?," +
   						"SUSPENSION_STATUS='open',REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR'," +
   						"LAST_WORKING_OFFICE_ID=?,REPORTING_AUTH_NAME=?,REPORTING_AUTH_DESIG=? where SUSPEND_REPORT_ID=?" ;   				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setDate(1, dat_report);
				preparedStatement.setDate(2, dat_suspen);
				preparedStatement.setDate(3, dat_to_suspen);
				preparedStatement.setInt(4, subsistAllow);
				preparedStatement.setString(5, remarks);
				preparedStatement.setString(6, userid);
				preparedStatement.setInt(7, lastOfficeId);
				preparedStatement.setString(8, authName);
				preparedStatement.setString(9, authDesign);
				preparedStatement.setInt(10, suspensionId);
				change = preparedStatement.executeUpdate();
				if(change == 0){
					xml = "<response><command>validate</command><status>fail</status></response>";
				}else{
					xml = "<response><command>validate</command><status>success</status></response>";
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
