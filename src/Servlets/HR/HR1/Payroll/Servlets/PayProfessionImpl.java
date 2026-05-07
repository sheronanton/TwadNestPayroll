package Servlets.HR.HR1.Payroll.Servlets;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Leave.Servlets.LeaveCommonBean;

public class PayProfessionImpl {
	Connection connection = null;
	ResultSet resultSet = null;
	LoadDriver load = new LoadDriver();	
	String sql = "";
	String xml = "";
	int errorCode = 0;
	public String accountOffice(int accountId) throws SQLException{
		connection = load.getConnection();
		int change = 0;
		xml = "";   				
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
		return xml;
	}
	
	public String viewExistingDetails(int accountId, int accountOffice) throws SQLException{
		int change = 0;
		connection = load.getConnection();
		xml = "";
		sql="SELECT OFFICE_ID, " +
		"  PAY_RANGE_SLNO, " +
		"  STARTING_PAY, " +
		"  ENDING_PAY, " +
		"  APPLICABLE_TAX, " +
		"  ACCOUNTING_FOR_OFFICE_ID, " +
		"  PROCESS_FLOW_ID, " +
		"  REMARKS, " +
		"  to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM " +
		"FROM HRM_PAY_PROF_TAX_MST where ACCOUNTING_UNIT_ID=? and ACCOUNTING_FOR_OFFICE_ID=? order by ENDING_PAY";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, accountId);
		preparedStatement.setInt(2, accountOffice);
		resultSet = preparedStatement.executeQuery();
		xml = "<response>";
		while(resultSet.next()){
			xml +="<PAY_RANGE_SLNO>"+resultSet.getInt("PAY_RANGE_SLNO")+"</PAY_RANGE_SLNO>"
				+"<STARTING_PAY>"+resultSet.getInt("STARTING_PAY")+"</STARTING_PAY>"
				+"<ENDING_PAY>"+resultSet.getInt("ENDING_PAY")+"</ENDING_PAY>"
				+"<APPLICABLE_TAX>"+resultSet.getInt("APPLICABLE_TAX")+"</APPLICABLE_TAX>"
				+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
				+"<EFFECTIVE_FROM>"+resultSet.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>"
				+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"
				+"<ACCOUNTING_FOR_OFFICE_ID>"+resultSet.getInt("ACCOUNTING_FOR_OFFICE_ID")+"</ACCOUNTING_FOR_OFFICE_ID>";
			change++;
		}
		if(change == 0){
			xml += "<status>fail</status>";
		}else{
			xml += "<status>success</status>";
		}
		xml += "</response>";
		return xml;
	}
	
	public String addPayTax(int officeId, int startSalary, int endSalary, int taxAmount, Date effectiveFrom, int accountId, int accountOffice, String userid, String remarks) throws SQLException{
		connection = load.getConnection();
		xml = "";
		int paySlNo = 1;
		boolean flag = true;
		xml="<response><command>added</command>";		
		PreparedStatement preparedStatement = null;
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE '"+startSalary+"' >= STARTING_PAY " +
			"AND '"+startSalary+"' <= ENDING_PAY " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml += "<flag>failure1</flag>";
			flag = false;
		}
		
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE '"+endSalary+"' >= STARTING_PAY " +
			"AND '"+endSalary+"'  <= ENDING_PAY " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml +="<flag>failure2</flag>";
			flag = false;
		}
		
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE (('"+startSalary+"'            <= STARTING_PAY " +
			"AND '"+endSalary+"'                >= STARTING_PAY) " +
			"OR ('"+startSalary+"'                <= ENDING_PAY " +
			"AND '"+endSalary+"'                >= ENDING_PAY)) " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml +="<flag>failure3</flag>";
			flag = false;
		}
		if(flag){
			sql="select MAX(PAY_RANGE_SLNO) AS max FROM HRM_PAY_PROF_TAX_MST where ACCOUNTING_FOR_OFFICE_ID=?";
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, accountOffice);
			resultSet = preparedStatement.executeQuery();
			if(resultSet.next()){
				if(resultSet.getString("max") != null){
					paySlNo = resultSet.getInt("max");
					paySlNo = paySlNo + 1;
				}
			}		
			CallableStatement callableStatement = null; 
			sql="{call HRM_PROFESSION_TAX(?,?,?,?,?,?,?,?,?,?,?,?)}";
			callableStatement = connection.prepareCall(sql);
			callableStatement.setInt(1, accountOffice);
			callableStatement.setInt(2, paySlNo);
			callableStatement.setInt(3, startSalary);
			callableStatement.setInt(4, endSalary);
			callableStatement.setInt(5, taxAmount);
			callableStatement.setDate(6, effectiveFrom);
			callableStatement.setInt(7, accountId);
			callableStatement.setInt(8, officeId);
			callableStatement.setString(9, userid);
			callableStatement.setString(10, remarks);
			callableStatement.setString(11, "insert");
			callableStatement.registerOutParameter(12, Types.INTEGER);
			callableStatement.executeUpdate();
			errorCode = callableStatement.getInt(12);		
	 	 	if(errorCode!=0){
	 	 		xml +="<flag>not</flag>";	
	 	 	}else{
	 	 		xml +="<flag>success</flag>";
	 	 	}	 	 	
		}
		xml +="<status>success</status></response>";
		return xml;
	}
	
	public String editPayTax(int accountOfficeId, int paySlNo) throws SQLException{
		xml = "";
		connection = load.getConnection();
		sql="SELECT PAY_RANGE_SLNO, " +		
		"  STARTING_PAY, " +
		"  ENDING_PAY, " +
		"  PROCESS_FLOW_ID, " +
		"  REMARKS, " +
		"  APPLICABLE_TAX " +		
		"FROM HRM_PAY_PROF_TAX_MST where ACCOUNTING_FOR_OFFICE_ID=? and PAY_RANGE_SLNO=?";
		PreparedStatement preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, accountOfficeId);
		preparedStatement.setInt(2, paySlNo);
		resultSet = preparedStatement.executeQuery();
		xml="<response>";
		if(resultSet.next()){
			xml += "<status>success</status>"
				+"<PAY_RANGE_SLNO>"+resultSet.getInt("PAY_RANGE_SLNO")+"</PAY_RANGE_SLNO>"
				+"<STARTING_PAY>"+resultSet.getInt("STARTING_PAY")+"</STARTING_PAY>"
				+"<ENDING_PAY>"+resultSet.getInt("ENDING_PAY")+"</ENDING_PAY>"
				+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
				+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"
				+"<APPLICABLE_TAX>"+resultSet.getInt("APPLICABLE_TAX")+"</APPLICABLE_TAX>";
		}else{
			xml += "<status>fail</status>";
		}
		xml += "</response>";
		return xml;
	}
	
	public String updatePayTax(int officeId, int startSalary, int endSalary, int taxAmount, Date effectiveFrom, int accountId, int accountOffice, String userid, int payNo, String check, String remarks) throws SQLException{
		connection = load.getConnection();
		xml = "";		
		boolean flag = true;
		if(check.equals("update")){
			xml="<response><command>update</command>";
		}else{
			xml="<response><command>validate</command>";
		}
		PreparedStatement preparedStatement = null;
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE '"+startSalary+"' >= STARTING_PAY " +
			"AND '"+startSalary+"' <= ENDING_PAY " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"' AND PAY_RANGE_SLNO<>'"+payNo+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml += "<flag>failure1</flag>";
			flag = false;
		}
		
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE '"+endSalary+"' >= STARTING_PAY " +
			"AND '"+endSalary+"'  <= ENDING_PAY " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"' AND PAY_RANGE_SLNO<>'"+payNo+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml +="<flag>failure2</flag>";
			flag = false;
		}
		
		sql="SELECT ACCOUNTING_FOR_OFFICE_ID " +
			"FROM HRM_PAY_PROF_TAX_MST " +
			"WHERE (('"+startSalary+"'            <= STARTING_PAY " +
			"AND '"+endSalary+"'                >= STARTING_PAY) " +
			"OR ('"+startSalary+"'                <= ENDING_PAY " +
			"AND '"+endSalary+"'                >= ENDING_PAY)) " +
			"AND ACCOUNTING_FOR_OFFICE_ID='"+accountOffice+"' AND PAY_RANGE_SLNO<>'"+payNo+"'";//ACCOUNTING_UNIT_ID='"+accountId+"'
		preparedStatement = connection.prepareStatement(sql);
		resultSet = preparedStatement.executeQuery();
		if(resultSet.next()){
			xml +="<flag>failure3</flag>";
			flag = false;
		}
		if(flag){
			CallableStatement callableStatement = null; 
			sql="{call HRM_PROFESSION_TAX(?,?,?,?,?,?,?,?,?,?,?,?)}";			
			callableStatement = connection.prepareCall(sql);
			callableStatement.setInt(1, accountOffice);
			callableStatement.setInt(2, payNo);
			callableStatement.setInt(3, startSalary);
			callableStatement.setInt(4, endSalary);
			callableStatement.setInt(5, taxAmount);
			callableStatement.setDate(6, effectiveFrom);
			callableStatement.setInt(7, accountId);
			callableStatement.setInt(8, officeId);
			callableStatement.setString(9, userid);
			callableStatement.setString(10, remarks);
			if(check.equals("update")){
				callableStatement.setString(11, "update");				
			}else{			
				callableStatement.setString(11, "validate");				
			}		
			callableStatement.registerOutParameter(12, Types.INTEGER);
			callableStatement.executeUpdate();
			errorCode = callableStatement.getInt(12);		
	 	 	if(errorCode!=0){
	 	 		xml +="<flag>not</flag>";	
	 	 	}else{
	 	 		xml +="<flag>success</flag>";
	 	 	}	 	 	
		}
		xml +="<status>success</status></response>";
		return xml;
	}
	
	public String deletePayTax(int accountOffice, int payNo) throws SQLException{
		xml = "";		
		connection = load.getConnection();
		sql="{call HRM_PROFESSION_TAX(?,?,?,?,?,?,?,?,?,?,?,?)}";
		CallableStatement callableStatement = null;
		callableStatement = connection.prepareCall(sql);
		callableStatement.setInt(1, accountOffice);
		callableStatement.setInt(2, payNo);
		callableStatement.setInt(3, 0);
		callableStatement.setInt(4, 0);
		callableStatement.setInt(5, 0);
		callableStatement.setString(6, "");
		callableStatement.setInt(7, 0);
		callableStatement.setInt(8, 5000);
		callableStatement.setString(9, "");
		callableStatement.setString(10, "");
		callableStatement.setString(11, "delete");
		callableStatement.registerOutParameter(12, Types.INTEGER);
		callableStatement.executeUpdate();
		errorCode = callableStatement.getInt(12);
		xml="<response><command>delete</command>";
 	 	if(errorCode!=0){
 	 		xml +="<status>failure</status>";	
 	 	}else{
 	 		xml +="<status>success</status>";
 	 	}
 	 	xml +="</response>";
		return xml;
	}
	
	public List<LeaveCommonBean> list(int officeId,int employeeId){
		List<LeaveCommonBean> account = new ArrayList<LeaveCommonBean>();
		LeaveCommonBean bean = null;
		LoadDriver driver = new LoadDriver();
		connection = driver.getConnection();
		PreparedStatement preparedStatement = null;
		int unitid1 = 0;
		try {
			if(officeId==5000){
				//sql="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID='"+officeId+"'";
				sql="SELECT ACCOUNTING_UNIT_ID, " +
				"  ACCOUNTING_UNIT_NAME, " +
				"  OFFICE_WING_SINO " +
				"FROM FAS_MST_ACCT_UNITS " +
				"WHERE ACCOUNTING_UNIT_OFFICE_ID=? " +
				"AND OFFICE_WING_SINO           = " +
				"  (SELECT OFFICE_WING_SINO " +
				"  FROM hrm_emp_current_wing " +
				"  WHERE employee_id=? " +
				"  AND office_id    =? " +
				"  )";			
				preparedStatement = connection.prepareStatement(sql);			
				preparedStatement.setInt(1, officeId);
				preparedStatement.setInt(2, employeeId);
				preparedStatement.setInt(3, officeId);
				resultSet = preparedStatement.executeQuery();			
				while(resultSet.next()){
					bean = new LeaveCommonBean();
					unitid1=resultSet.getInt("ACCOUNTING_UNIT_ID");
					bean.setId(resultSet.getInt("ACCOUNTING_UNIT_ID"));
					bean.setName(resultSet.getString("ACCOUNTING_UNIT_NAME"));
					account.add(bean);
				}
			}else{
				preparedStatement=connection.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
				preparedStatement.setInt(1, officeId);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					unitid1=0;
					unitid1=resultSet.getInt("ACCOUNTING_UNIT_ID");
				}					
				preparedStatement=connection.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
                preparedStatement.setInt(1,unitid1);
                resultSet=preparedStatement.executeQuery();
                if(resultSet.next()){
                	bean = new LeaveCommonBean();
					unitid1=resultSet.getInt("ACCOUNTING_UNIT_ID");
					bean.setId(resultSet.getInt("ACCOUNTING_UNIT_ID"));
					bean.setName(resultSet.getString("ACCOUNTING_UNIT_NAME"));
					account.add(bean);
                }
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return account;
	}
}