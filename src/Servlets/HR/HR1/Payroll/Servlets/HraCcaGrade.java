package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class HraCcaGrade
 */
public class HraCcaGrade extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HraCcaGrade() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session=request.getSession(false);
		Connection connection = null;
		ResultSet resultSet = null;
		LoadDriver load = new LoadDriver();
		connection = load.getConnection();
		response.setContentType(CONTENT_TYPE);
		PrintWriter pw = response.getWriter();
		response.setHeader("Cache-Control","no-cache");			
		String command = request.getParameter("command");
		String userid=(String)session.getAttribute("UserId");
		String xml = "";
		String sql = "";
		int found = 0;
		if(command.equalsIgnoreCase("Load")){
			int Office_Id=Integer.parseInt(request.getParameter("OfficeId"));
			try {				
				sql="select office_id,office_short_name,Office_address1,office_address2,CITY_TOWN_NAME,OFFICE_PIN_CODE,DISTRICT_CODE,OFFICE_PHONE_NO,ADDL_PHONE_NOS,OFFICE_EMAIL_ID,ADDL_EMAIL_IDS,OFFICE_FAX_NO,ADDL_FAX_NOS,OFFICE_STD_CODE from com_mst_offices where Office_Id=?";	        
				PreparedStatement statement = connection.prepareStatement(sql);
				statement.setInt(1,Office_Id);
			    connection.clearWarnings();
			    resultSet = statement.executeQuery();
			    xml="<response><flag>success</flag>";
			    if(resultSet.next()){
			    	 xml=xml+"<options><id>"+resultSet.getInt("OFFICE_ID") + "</id><name>" + resultSet.getString("OFFICE_short_NAME") + "</name><officeAddress1>"+resultSet.getString("OFFICE_ADDRESS1")+ "</officeAddress1><officeAddress2>"+resultSet.getString("OFFICE_ADDRESS2")+"</officeAddress2><officeAddress3>"+resultSet.getString("CITY_TOWN_NAME")+"</officeAddress3><pincode>"+resultSet.getInt("OFFICE_PIN_CODE")+"</pincode><District>"+resultSet.getInt("DISTRICT_CODE")+"</District><PhoneNo>"+resultSet.getString("OFFICE_PHONE_NO")+"</PhoneNo><AddPhone>"+resultSet.getString("ADDL_PHONE_NOS")+"</AddPhone><EmailId>"+resultSet.getString("OFFICE_EMAIL_ID")+"</EmailId><AddEmail>"+resultSet.getString("ADDL_EMAIL_IDS")+"</AddEmail><FaxNo>"+resultSet.getString("OFFICE_FAX_NO")+"</FaxNo><AddFaxNo>"+resultSet.getString("ADDL_FAX_NOS")+"</AddFaxNo><StdCode>"+resultSet.getString("OFFICE_STD_CODE")+"</StdCode></options>";
                     found++;
			    }
			    if(found==0)
                    xml="<response><flag>failure</flag>";                    
                xml=xml+"</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();	
		}
		if(command.equalsIgnoreCase("gethra")){
			//System.out.println("get hra cca");
			xml="";
			boolean hra = false;
			boolean cca = false;
			boolean rent = false;
			try {
				//sql="select CLASS_CODE,CLASS_DESC from HRM_PAY_RANGE_COLUMNS_MST";
				sql="SELECT CLASS_CODE, " +
				"  CLASS_DESC " +				
				"FROM HRM_PAY_RANGE_COLUMNS_MST where APPLICABLE_ELEMENT_ID='E06'";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();				
				xml="<response><falg1>hra";
				while(resultSet.next()){
					xml +="<count><CLASS_CODE>"+resultSet.getString("CLASS_CODE")+"</CLASS_CODE>"
						+"<CLASS_DESC>"+resultSet.getString("CLASS_DESC")+"</CLASS_DESC>"
						+"</count>";
						hra = true;
				}
				xml +="</falg1>";
				sql="SELECT CLASS_CODE, " +
				"  CLASS_DESC " +				
				"FROM HRM_PAY_RANGE_COLUMNS_MST where APPLICABLE_ELEMENT_ID='E07'";
				preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();				
				xml +="<falg2>cca";
				while(resultSet.next()){
					xml +="<ccount><CCLASS_CODE>"+resultSet.getString("CLASS_CODE")+"</CCLASS_CODE>"
						+"<CCLASS_DESC>"+resultSet.getString("CLASS_DESC")+"</CCLASS_DESC>"
						+"</ccount>";
					cca = true;
				}
				xml +="</falg2>";
				sql="SELECT CLASS_CODE, " +
				"  CLASS_DESC " +				
				"FROM HRM_PAY_RANGE_COLUMNS_MST where APPLICABLE_ELEMENT_ID='D09'";
				preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();				
				xml +="<falg3>rent";
				while(resultSet.next()){
					xml +="<rcount><RCLASS_CODE>"+resultSet.getString("CLASS_CODE")+"</RCLASS_CODE>"
						+"<RCLASS_DESC>"+resultSet.getString("CLASS_DESC")+"</RCLASS_DESC>"
						+"</rcount>";
						rent = true;
				}
				xml +="</falg3>";
				if(hra && cca && rent){
					xml +="<command>success</command>";
				}else{
					xml +="<command>fail</command>";
				}
				xml +="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
		}
		if(command.equalsIgnoreCase("already")){
			int officeId = Integer.parseInt(request.getParameter("OfficeId"));
			xml="";			
			try {
				sql="SELECT HRA_CLASS_CODE, " +
				"  CCA_CLASS_CODE, " +
				"  RENT_RECOVERY_CLASS_CODE " +
				"FROM HRM_PAY_OFFICE_HRA_CCA_LINK " +
				"WHERE OFFICE_ID=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, officeId);
				resultSet = preparedStatement.executeQuery();				
				if(resultSet.next()){
					xml="<response><command>already</command><flag>success</flag>"
						+"<HRA_CLASS_CODE>"+resultSet.getString("HRA_CLASS_CODE").trim()+"</HRA_CLASS_CODE>"
						+"<CCA_CLASS_CODE>"+resultSet.getString("CCA_CLASS_CODE").trim()+"</CCA_CLASS_CODE>"
						+"<RENT_RECOVERY_CLASS_CODE>"+resultSet.getString("RENT_RECOVERY_CLASS_CODE").trim()+"</RENT_RECOVERY_CLASS_CODE></response>";
				}else{
					xml="<response><command>fail</command><flag>fail</flag></response>";
				}				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
		}
		if(command.equalsIgnoreCase("update")){
			int officeId = Integer.parseInt(request.getParameter("officeId"));
			String hra = request.getParameter("hra");
			String cca = request.getParameter("cca");
			String rent = request.getParameter("rent");
			xml = "";
			boolean isUpdate = false;
			int change = 0;
			try {
				sql="select * from HRM_PAY_OFFICE_HRA_CCA_LINK where OFFICE_ID=?";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, officeId);
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					isUpdate = true;
				}
				xml="<response><command>update</command>";
				if(isUpdate){					
					sql="UPDATE HRM_PAY_OFFICE_HRA_CCA_LINK " +
					"SET HRA_CLASS_CODE        =?, " +
					"  CCA_CLASS_CODE          =?, " +
					"  RENT_RECOVERY_CLASS_CODE=?, " +
					"  UPDATED_BY_USER_ID      =?, " +
					"  UPDATED_DATE            =clock_timestamp(), " +
					"  PROCESS_FLOW_ID         ='MD' " +
					"WHERE OFFICE_ID           = ?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setString(1, hra);
					preparedStatement.setString(2, cca);
					preparedStatement.setString(3, rent);
					preparedStatement.setString(4, userid);
					preparedStatement.setInt(5, officeId);
					change = preparedStatement.executeUpdate();
				}else{					
					sql="INSERT " +
					"INTO HRM_PAY_OFFICE_HRA_CCA_LINK " +
					"  ( " +
					"    OFFICE_ID, " +
					"    HRA_CLASS_CODE, " +
					"    CCA_CLASS_CODE, " +
					"    RENT_RECOVERY_CLASS_CODE, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID " +
					"  ) " +
					"  VALUES(?,?,?,?,?,clock_timestamp(),'CR')";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, officeId);
					preparedStatement.setString(2, hra);
					preparedStatement.setString(3, cca);
					preparedStatement.setString(4, rent);
					preparedStatement.setString(5, userid);
					change = preparedStatement.executeUpdate();
				}
				if(change == 0){
					xml +="<flag>fail</flag>";
				}else{
					xml +="<flag>success</flag>";
				}
				xml +="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
		}
	}

}
