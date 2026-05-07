package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
 * Servlet implementation class Joining_report
 */
public class Joining_report extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Joining_report() {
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
		if(strCommand.equalsIgnoreCase("list")){
   			int employId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] year = leaveReqId.split("/");
   			int appYear = Integer.parseInt(year[0]);
   			int slNo = Integer.parseInt(year[1]);
   			int count = 0;
   			//System.out.println("appYear "+appYear+" slNo "+slNo);
   			xml = "";
   			try {
   				PreparedStatement preparedStatement = null;
   				Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
   				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,c.leave_type_name as leave_type_name, a.from_date as from_date,a.to_date as to_date,a.no_of_days as no_of_days,b.date_applied as date_applied,b.suffix_no_days as suffix_no_days,d.EXTENDED_UPTO as EXTENDED_UPTO from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c,HRM_LEAVE_EXTN_VIEW d where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.leave_type_id=c.leave_type_code  and a.leave_appln_slno=d.LEAVE_APPLN_SLNO and a.leave_appln_year=d.LEAVE_APPLN_YEAR";				
				resultSet = statement.executeQuery(sql);
				resultSet.last();
				int row = resultSet.getRow();
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,c.leave_type_name as leave_type_name, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, b.suffix_no_days as suffix_no_days,to_char(d.EXTENDED_UPTO ,'dd/mm/yyyy') as EXTENDED_UPTO from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c,HRM_LEAVE_EXTN_VIEW d where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.leave_type_id=c.leave_type_code  and a.leave_appln_slno=d.LEAVE_APPLN_SLNO and a.leave_appln_year=d.LEAVE_APPLN_YEAR";
				resultSet = statement.executeQuery(sql);				
				xml +="<response>";
				while(resultSet.next()){
					String date2 = "";
					date2 = resultSet.getString("to_date");										 
					 if(resultSet.getRow()==row){
						 if(resultSet.getString("EXTENDED_UPTO")!=null){						 
							 date2 = resultSet.getString("EXTENDED_UPTO");
						 }
					}					
					xml+="<LEAVE_APPLN_SLNO>"+resultSet.getString("LEAVE_APPLN_SLNO")+"</LEAVE_APPLN_SLNO>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("leave_type_name")+"</LEAVE_TYPE_ID>"
					+"<FROM_DATE>"+resultSet.getString("FROM_DATE")+"</FROM_DATE>"
					+"<TO_DATE>"+date2+"</TO_DATE>"
					+"<NO_OF_DAYS>"+resultSet.getString("NO_OF_DAYS")+"</NO_OF_DAYS>"
					+"<DATE_APPLIED>"+resultSet.getString("date_applied")+"</DATE_APPLIED>"
					+"<SUFFIX_NO_DAYS>"+resultSet.getInt("suffix_no_days")+"</SUFFIX_NO_DAYS>";
					count++;
				}				
				if(count == 0){					
					xml +="<status>nodate</status>";
					sql="delete from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EMPLOYEE_ID=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, appYear);
					preparedStatement.setInt(2, slNo);
					preparedStatement.setInt(3, employId);
					preparedStatement.executeUpdate();
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
		if(strCommand.equalsIgnoreCase("Add")){
			CommonModel common = new CommonModel();
			int change = 0;
			int employeeId = Integer.parseInt(request.getParameter("employId"));
			int officeId = Integer.parseInt(request.getParameter("officeId"));
			String leaveAppId = request.getParameter("leaveAppId");
			String[] application = leaveAppId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			String remark = request.getParameter("remark");
   			java.sql.Date dateJoinDuty = common.date_convertion(request.getParameter("dateJoinDuty"));
   			java.sql.Date fitnessdate = common.date_convertion(request.getParameter("fitnessdate"));
   			String doctorCertificate = request.getParameter("doctorCertificate");
   			String medicalBound = request.getParameter("medicalBound");
   			String joinSession = request.getParameter("joinSession");   			
   			int extensionSlno = 1;
   			xml="";			
			try {
				sql="select max(LEAVE_JOIN_REP_SLNO) as max from HRM_LEAVE_JOIN_REP_TRN";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);				
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					extensionSlno = resultSet.getInt("max");
					extensionSlno = extensionSlno + 1;
				}
				sql="insert into HRM_LEAVE_JOIN_REP_TRN(LEAVE_JOIN_REP_SLNO,EMPLOYEE_ID,OFFICE_ID,LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO,DATE_OF_JOIN_DUTY,JOIN_SESSION,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,DOCTOR_CERT_PRODUCED,MED_BOARD_CERT_PRODUCED,FITNESS_DATE)values(?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR',?,?,?)";				
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, extensionSlno);
				preparedStatement.setInt(2, employeeId);
				preparedStatement.setInt(3, officeId);
				preparedStatement.setInt(4, year);
				preparedStatement.setInt(5,slno);
				preparedStatement.setDate(6, dateJoinDuty);
				preparedStatement.setString(7, joinSession);
				preparedStatement.setString(8, remark);
				preparedStatement.setString(9, userid);
				preparedStatement.setString(10, doctorCertificate);
				preparedStatement.setString(11, medicalBound);
				preparedStatement.setDate(12, fitnessdate);
				change = preparedStatement.executeUpdate();
				xml+="<response>";
				if(change > 0){
					xml+="<status>success</status>"
						+"<command>Add</command>";
				}else{
					xml+="<status>fail</status>"
						+"<command>Notadded</command>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status>"
					+"<command>Notadded</command></response>";
				e.printStackTrace();
			}
			
			pw.write(xml);
   			pw.flush();
   			pw.close();
			
		}
		if(strCommand.equalsIgnoreCase("leaveDetail")){
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveApplId = request.getParameter("leaveApplId");
   			String[] application = leaveApplId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("joinReportslNo"));
   			xml = "";   			
   			SimpleDateFormat sdfInput =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");
   			try {
   				sql="select DATE_OF_JOIN_DUTY,FITNESS_DATE,JOIN_SESSION,REMARKS,DOCTOR_CERT_PRODUCED,MED_BOARD_CERT_PRODUCED,PROCESS_FLOW_ID from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EMPLOYEE_ID=? and LEAVE_JOIN_REP_SLNO=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, year);
				preparedStatement.setInt(2, slno);
				preparedStatement.setInt(3, employeeId);
				preparedStatement.setInt(4, extensionSlno);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					Date date = (Date) sdfInput.parse(resultSet.getString("DATE_OF_JOIN_DUTY"));
					Date date1 = (Date) sdfInput.parse(resultSet.getString("FITNESS_DATE"));					
					xml +="<response><status>success</status>"
						+"<DATE_OF_JOIN_DUTY>"+sdfOutput.format(date)+"</DATE_OF_JOIN_DUTY>"
						+"<JOIN_SESSION>"+resultSet.getString("JOIN_SESSION")+"</JOIN_SESSION>"						
						+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"
						+"<FITNESS_DATE>"+sdfOutput.format(date1)+"</FITNESS_DATE>"						
						+"<DOCTOR_CERT_PRODUCED>"+resultSet.getString("DOCTOR_CERT_PRODUCED")+"</DOCTOR_CERT_PRODUCED>"						
						+"<MED_BOARD_CERT_PRODUCED>"+resultSet.getString("MED_BOARD_CERT_PRODUCED")+"</MED_BOARD_CERT_PRODUCED>" 
						+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID></response>";
				}else{
					xml +="<response><status>fail</status></response>";
				}
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
   			
   		}
		if(strCommand.equalsIgnoreCase("Update")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveAppId = request.getParameter("leaveAppId");
   			String[] application = leaveAppId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int joinReportSlNo = Integer.parseInt(request.getParameter("joinReportSlNo"));   			
   			String remark = request.getParameter("remark");
   			java.sql.Date dateJoinDuty = common.date_convertion(request.getParameter("dateJoinDuty"));
   			java.sql.Date fitnessdate = common.date_convertion(request.getParameter("fitnessdate"));   			   			
   			String doctorCertificate = request.getParameter("doctorCertificate");
   			String medicalBound = request.getParameter("medicalBound");
   			String joinSession = request.getParameter("joinSession");
   			int change = -1;
   			xml = "";
   			try {   				
				sql="update HRM_LEAVE_JOIN_REP_TRN set DATE_OF_JOIN_DUTY=?,JOIN_SESSION=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',DOCTOR_CERT_PRODUCED=?,MED_BOARD_CERT_PRODUCED=?,FITNESS_DATE=? where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and LEAVE_JOIN_REP_SLNO=? and EMPLOYEE_ID=? and OFFICE_ID=?";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setDate(1, dateJoinDuty);
				preparedStatement.setString(2, joinSession);
				preparedStatement.setString(3, remark);
				preparedStatement.setString(4, userid);
				preparedStatement.setString(5, doctorCertificate);
				preparedStatement.setString(6, medicalBound);
				preparedStatement.setDate(7, fitnessdate);
				preparedStatement.setInt(8, year);
				preparedStatement.setInt(9, slno);
				preparedStatement.setInt(10, joinReportSlNo);
				preparedStatement.setInt(11, employeeId);
				preparedStatement.setInt(12, officeId);
				change = preparedStatement.executeUpdate();
				xml+="<response>";
				if(change > 0){
					xml+="<status>success</status>"
						+"<command>update</command>";
				}else{
					xml+="<status>fail</status>"
						+"<command>Notupdate</command>";
				}
				xml+="</response>";				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status>"
					+"<command>Notadded</command></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
		if(strCommand.equalsIgnoreCase("Delete")){   			   			
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveAppId = request.getParameter("leaveAppId");
   			String[] application = leaveAppId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("joinReportSlNo"));   			   
   			int change = -1;
   			xml = "";
   			try {   				
				sql="delete from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and LEAVE_JOIN_REP_SLNO=? and EMPLOYEE_ID=?";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, year);
				preparedStatement.setInt(2, slno);
				preparedStatement.setInt(3, extensionSlno);
				preparedStatement.setInt(4, employeeId);								
				change = preparedStatement.executeUpdate();
				xml+="<response>";
				if(change > 0){
					xml+="<status>success</status>"
						+"<command>del</command>";
				}else{
					xml+="<status>fail</status>"
						+"<command>Notdel</command>";
				}
				xml+="</response>";				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
		if(strCommand.equalsIgnoreCase("validate")){
   			CommonModel common = new CommonModel();   			
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			String leaveAppId = request.getParameter("leaveAppId");
   			String[] application = leaveAppId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("joinReportSlNo"));   			
   			java.sql.Date dateJoinDuty = common.date_convertion(request.getParameter("dateJoinDuty"));
   			String remark = request.getParameter("remark");
   			java.sql.Date fitnessdate = common.date_convertion(request.getParameter("fitnessdate"));   			   			  			
   			String joinSession = request.getParameter("joinSession");
   			String doctorCertificate = request.getParameter("doctorCertificate");
   			String medicalBound = request.getParameter("medicalBound");
   			int change = -1;
   			xml = "";
   			try {   				
				sql="update HRM_LEAVE_JOIN_REP_TRN set DATE_OF_JOIN_DUTY=?,JOIN_SESSION=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR',DOCTOR_CERT_PRODUCED=?,MED_BOARD_CERT_PRODUCED=?,FITNESS_DATE=? where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and LEAVE_JOIN_REP_SLNO=? and EMPLOYEE_ID=? and OFFICE_ID=?";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setDate(1, dateJoinDuty);
				preparedStatement.setString(2, joinSession);
				preparedStatement.setString(3, remark);
				preparedStatement.setString(4, userid);
				preparedStatement.setString(5, doctorCertificate);
				preparedStatement.setString(6, medicalBound);
				preparedStatement.setDate(7, fitnessdate);				
				preparedStatement.setInt(8, year);
				preparedStatement.setInt(9, slno);
				preparedStatement.setInt(10, extensionSlno);				
				preparedStatement.setInt(11, employeeId);
				preparedStatement.setInt(12, officeId);				
				change = preparedStatement.executeUpdate();
				xml+="<response>";
				if(change > 0){
					xml+="<status>success</status>"
						+"<command>validate</command>";
				}else{
					xml+="<status>fail</status>"
						+"<command>Notvalidate</command>";
				}
				xml+="</response>";				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status>"
					+"<command>Notvalidate</command></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
		if(strCommand.equalsIgnoreCase("updatelist")){
   			int employId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] year = leaveReqId.split("/");
   			int appYear = Integer.parseInt(year[0]);
   			int slNo = Integer.parseInt(year[1]);
   			int count = 0;
   			System.out.println("appYear "+appYear+" slNo "+slNo);
   			xml = "";
   			try {   				
   				PreparedStatement preparedStatement = null;
   				Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
   				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,c.leave_type_name as leave_type_name, a.from_date as from_date,a.to_date as to_date,a.no_of_days as no_of_days,b.date_applied as date_applied,b.suffix_no_days as suffix_no_days,d.EXTENDED_UPTO as EXTENDED_UPTO from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c,HRM_LEAVE_EXTN_VIEW d where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.leave_type_id=c.leave_type_code  and a.leave_appln_slno=d.LEAVE_APPLN_SLNO and a.leave_appln_year=d.LEAVE_APPLN_YEAR";				
				resultSet = statement.executeQuery(sql);
				resultSet.last();
				int row = resultSet.getRow();
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,c.leave_type_name as leave_type_name, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, b.suffix_no_days as suffix_no_days,to_char(d.EXTENDED_UPTO ,'dd/mm/yyyy') as EXTENDED_UPTO from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c,HRM_LEAVE_EXTN_VIEW d where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.leave_type_id=c.leave_type_code  and a.leave_appln_slno=d.LEAVE_APPLN_SLNO and a.leave_appln_year=d.LEAVE_APPLN_YEAR";
				resultSet = statement.executeQuery(sql);				
				xml +="<root><response>";
				while(resultSet.next()){
					String date2 = "";
					date2 = resultSet.getString("to_date");										 
					 if(resultSet.getRow()==row){
						 if(resultSet.getString("EXTENDED_UPTO")!=null){						 
							 date2 = resultSet.getString("EXTENDED_UPTO");
						 }
					}					
					xml+="<LEAVE_APPLN_SLNO>"+resultSet.getString("LEAVE_APPLN_SLNO")+"</LEAVE_APPLN_SLNO>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("leave_type_name")+"</LEAVE_TYPE_ID>"
					+"<FROM_DATE>"+resultSet.getString("FROM_DATE")+"</FROM_DATE>"
					+"<TO_DATE>"+date2+"</TO_DATE>"
					+"<NO_OF_DAYS>"+resultSet.getString("NO_OF_DAYS")+"</NO_OF_DAYS>"
					+"<DATE_APPLIED>"+resultSet.getString("date_applied")+"</DATE_APPLIED>"
					+"<SUFFIX_NO_DAYS>"+resultSet.getInt("suffix_no_days")+"</SUFFIX_NO_DAYS>";
					count++;
				}			
				if(count == 0){
					xml +="<status>nodate</status>";
					sql="delete from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EMPLOYEE_ID=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, appYear);
					preparedStatement.setInt(2, slNo);
					preparedStatement.setInt(3, employId);
					preparedStatement.executeUpdate();
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				int exid = 0;
				xml +="<response>";
				sql="select LEAVE_JOIN_REP_SLNO from HRM_LEAVE_JOIN_REP_TRN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EMPLOYEE_ID=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, appYear);
				preparedStatement.setInt(2, slNo);
				preparedStatement.setInt(3, employId);
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					xml +="<LEAVE_EXTENSION_ID>"+resultSet.getInt("LEAVE_JOIN_REP_SLNO")+"</LEAVE_EXTENSION_ID>";
					exid++;
				}
				if(exid == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				xml +="</root>";				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<root><response><status>nodate</status>"
					+"</response></root>";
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
