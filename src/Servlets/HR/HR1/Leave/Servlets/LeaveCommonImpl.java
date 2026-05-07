package Servlets.HR.HR1.Leave.Servlets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;


public class LeaveCommonImpl {
	String sql = "";
	Connection connection = null;
	ResultSet resultSet = null;		
	public List<LeaveCommonBean> list(int officeId){
		List<LeaveCommonBean> account = new ArrayList<LeaveCommonBean>();
		LeaveCommonBean bean = null;
		LoadDriver driver = new LoadDriver();
		connection = driver.getConnection();
		try {
			if(officeId == -161){				
				sql="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS";
			}else{
				sql="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID='"+officeId+"'";
			}						
			PreparedStatement preparedStatement = connection.prepareStatement(sql);			
			//preparedStatement.setInt(1, officeId);
			resultSet = preparedStatement.executeQuery();			
			while(resultSet.next()){
				bean = new LeaveCommonBean();
				bean.setId(resultSet.getInt("ACCOUNTING_UNIT_ID"));
				bean.setName(resultSet.getString("ACCOUNTING_UNIT_NAME"));
				account.add(bean);
			}
			/*for(DeductionStandardBean a: account){
				System.out.println("name "+a.getName());
			}*/
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return account;
	}
}
