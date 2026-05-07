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
 * Servlet implementation class Leave_extension_update
 */
public class Leave_extension_update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Leave_extension_update() {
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
   		if(strCommand.equalsIgnoreCase("loadleavereqid")){
   			String employeeId = request.getParameter("employeeid");
   			xml = "";
   			int change = 0;
   			try {
   				System.out.println("employeeId "+employeeId);
   				//sql="select leave_type_id from HRM_LEAVE_APPLN_TRN where employee_id=?";
   				sql="SELECT LEAVE_APPLN_YEAR, " +
   				"  LEAVE_APPLN_SLNO " +
   				"FROM HRM_LEAVE_APPLN_EXTN " +
   				"WHERE PROCESS_FLOW_ID   <>'FR' " +
   				"AND LEAVE_APPL_STATUS_ID<>'SAN' and EMPLOYEE_ID=?"
;
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, employeeId);
				resultSet = preparedStatement.executeQuery();
				xml += "<response>";
				while(resultSet.next()){
					xml += "<LEAVE_REQUEST_ID>"+resultSet.getString("leave_appln_year")+"/"+resultSet.getString("leave_appln_slno")+"</LEAVE_REQUEST_ID>";
					change++;
				}				
				if(change>0){
					xml +="<flag>Success</flag>";
				}else{
					xml +="<flag>failure</flag>";
				}
				xml += "</response>";
				pw.write(xml);
	   			pw.flush();
	   			pw.close();	
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
   			
   		}
   		if(strCommand.equalsIgnoreCase("list")){
   			int employId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] year = leaveReqId.split("/");
   			int appYear = Integer.parseInt(year[0]);
   			int slNo = Integer.parseInt(year[1]);
   			int count = 0;
   			int extend = 0;
   			System.out.println("appYear "+appYear+" slNo "+slNo);
   			xml = "";
   			String gender="";
   			try {
   				sql="select gender from hrm_mst_employees where employee_id=?";   				
   				PreparedStatement preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setInt(1, employId);
   				resultSet = preparedStatement.executeQuery();
   				if(resultSet.next()){
   					gender = resultSet.getString("gender");
   				}
   				Statement statement = connection.createStatement();   								
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,a.process_flow_id as process_flow_id from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
				resultSet = statement.executeQuery(sql);
				xml +="<root><response>";
				while(resultSet.next()){
					 String date = resultSet.getString("date_applied");
					 String date1 = resultSet.getString("FROM_DATE");
					 String date2 = null;
					 date2 = resultSet.getString("TO_DATE");					 					
					xml+="<LEAVE_APPLN_SLNO>"+resultSet.getString("LEAVE_APPLN_SLNO")+"</LEAVE_APPLN_SLNO>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE_ID>"
					+"<LEAVE_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</LEAVE_TYPE_NAME>"
					+"<FROM_DATE>"+date1+"</FROM_DATE>"
					+"<TO_DATE>"+date2+"</TO_DATE>"
					+"<NO_OF_DAYS>"+resultSet.getString("NO_OF_DAYS")+"</NO_OF_DAYS>"
					+"<PROCESS_FLOW_ID>"+resultSet.getString("process_flow_id")+"</PROCESS_FLOW_ID>"
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED>";
					count++;
				}
				if(gender.equalsIgnoreCase("m")){
					sql="select a.LEAVE_TYPE_CODE as LEAVE_TYPE_CODE,a.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,b.MAX_DAYS_ALLOWED as MAX_DAYS_ALLOWED from HRM_LEAVE_TYPES_MST a, HRM_LEAVE_ATTRIBUTES_MST b where a.PROCESS_FLOW_ID='FR' and b.PROCESS_FLOW_ID='FR' and a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE and a.LEAVE_TYPE_CODE not in('LADPN','LABRN')";
				}else{
					sql="select a.LEAVE_TYPE_CODE as LEAVE_TYPE_CODE,a.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,b.MAX_DAYS_ALLOWED as MAX_DAYS_ALLOWED from HRM_LEAVE_TYPES_MST a, HRM_LEAVE_ATTRIBUTES_MST b where a.PROCESS_FLOW_ID='FR' and b.PROCESS_FLOW_ID='FR' and a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
				}
				preparedStatement = connection.prepareStatement(sql);				
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					xml+="<ALL_LEAVE_CODE>"+resultSet.getString("LEAVE_TYPE_CODE")+"</ALL_LEAVE_CODE>"
					+"<ALL_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</ALL_TYPE_NAME>"
					+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>";
				}
				if(count == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				int exid = 0;				
				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.NO_OF_DAYS_EXTN as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME from HRM_LEAVE_APPLN_EXTN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR=? and a.LEAVE_APPLN_SLNO=? and a.EMPLOYEE_ID=? and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, appYear);
				preparedStatement.setInt(2, slNo);
				preparedStatement.setInt(3, employId);
				resultSet = preparedStatement.executeQuery();
				xml +="<response>";
				while(resultSet.next()){
					String date = resultSet.getString("date_applied");
					 String date1 = resultSet.getString("FROM_DATE");
					 String date2 = "";
					 date2 = resultSet.getString("TO_DATE");					 
					xml+="<LEAVE_APPLN_SLNO>"+resultSet.getString("leave_appln_slno")+"</LEAVE_APPLN_SLNO>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE_ID>"
					+"<LEAVE_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</LEAVE_TYPE_NAME>"
					+"<FROM_DATE>"+date1+"</FROM_DATE>"
					+"<TO_DATE>"+date2+"</TO_DATE>"
					+"<NO_OF_DAYS>"+resultSet.getString("NO_OF_DAYS")+"</NO_OF_DAYS>"
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED>";
					extend++;
				}
				if(extend == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				sql="select EXTENSION_SLNO from HRM_LEAVE_APPLN_EXTN where leave_appln_year=? and leave_appln_slno=? and employee_id=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, appYear);
				preparedStatement.setInt(2, slNo);
				preparedStatement.setInt(3, employId);
				resultSet = preparedStatement.executeQuery();
				xml +="<response>";
				while(resultSet.next()){
					xml +="<LEAVE_EXTENSION_ID>"+resultSet.getInt("EXTENSION_SLNO")+"</LEAVE_EXTENSION_ID>";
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
				xml ="<root><response><status>fail</status></response><response><status>fail</status></response></root>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("leaveDetail")){
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("leaveExt"));
   			xml = ""; 
   			String leavetype = "";
   			boolean exten = false;
   			SimpleDateFormat sdfInput =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");
   			try {
   				sql="select LEAVE_TYPE_ID,FROM_DATE,TO_DATE,NO_OF_DAYS_EXTN,EXTN_REQUEST_DATE,SUFFIX_NO_DAYS,TOTAL_NO_DAYS_INCL_EXTN,MC_ATTACHED,PROCESS_FLOW_ID from HRM_LEAVE_APPLN_EXTN where leave_appln_year=? and leave_appln_slno=? and employee_id=? and EXTENSION_SLNO=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, year);
				preparedStatement.setInt(2, slno);
				preparedStatement.setInt(3, employeeId);
				preparedStatement.setInt(4, extensionSlno);
				resultSet = preparedStatement.executeQuery();
				xml +="<response>";
				if(resultSet.next()){
					Date date = (Date) sdfInput.parse(resultSet.getString("FROM_DATE"));
					Date date1 = (Date) sdfInput.parse(resultSet.getString("TO_DATE"));
					Date date2 = (Date) sdfInput.parse(resultSet.getString("EXTN_REQUEST_DATE"));
					xml +="<DATE_EXTENSION_PERIOD>"+sdfOutput.format(date2)+"</DATE_EXTENSION_PERIOD>"
						+"<LEAVE_TYPE>"+resultSet.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE>"
						+"<FROM_DATE>"+sdfOutput.format(date)+"</FROM_DATE>"
						+"<NO_DAYS>"+resultSet.getInt("NO_OF_DAYS_EXTN")+"</NO_DAYS>"
						+"<EXTN_REQ_DATE>"+sdfOutput.format(date1)+"</EXTN_REQ_DATE>"
						+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
						+"<SUFFIX_DAYS>"+resultSet.getInt("SUFFIX_NO_DAYS")+"</SUFFIX_DAYS>"						
						+"<MC_ATTACHED>"+resultSet.getString("MC_ATTACHED")+"</MC_ATTACHED>";
					leavetype = resultSet.getString("LEAVE_TYPE_ID");
					exten = true;
				}
				sql="select MAX(TOTAL_NO_DAYS_INCL_EXTN) as TOTAL_NO_DAYS_INCL_EXTN from HRM_LEAVE_APPLN_EXTN where leave_appln_year=? and leave_appln_slno=? and employee_id=? and leave_type_id=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, year);
				preparedStatement.setInt(2, slno);
				preparedStatement.setInt(3, employeeId);
				preparedStatement.setString(4, leavetype);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					xml+="<TOTAL_NO_DAYS_INCL_EXTN>"+resultSet.getInt("TOTAL_NO_DAYS_INCL_EXTN")+"</TOTAL_NO_DAYS_INCL_EXTN>";
					exten = true;
				}
				if(exten){
					xml +="<status>success</status>";
				}else{
					xml +="<status>fail</status>";
				}
				xml+="</response>";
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
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("leaveExtension"));   			
   			java.sql.Date extensiondate = common.date_convertion(request.getParameter("appldate"));
   			String leaveType = request.getParameter("leaveType");
   			java.sql.Date fromDate = common.date_convertion(request.getParameter("daysFrom"));
   			java.sql.Date toDate = common.date_convertion(request.getParameter("todate"));
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays"));
   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));   			
   			String mcattach = request.getParameter("mcattach");
   			int change = -1;
   			xml = "";
   			try {   				
				sql="update HRM_LEAVE_APPLN_EXTN set LEAVE_TYPE_ID=?,FROM_DATE=?,TO_DATE=?,NO_OF_DAYS_EXTN=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',EXTN_REQUEST_DATE=?,SUFFIX_NO_DAYS=?,TOTAL_NO_DAYS_INCL_EXTN=?,MC_ATTACHED=? where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EXTENSION_SLNO=? and EMPLOYEE_ID=? and OFFICE_ID=?";
				System.out.println("Sql "+sql);
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, leaveType);
				preparedStatement.setDate(2, fromDate);
				preparedStatement.setDate(3, toDate);
				preparedStatement.setInt(4, nodays);
				preparedStatement.setString(5, userid);
				preparedStatement.setDate(6, extensiondate);
				preparedStatement.setInt(7, sufixDays);
				preparedStatement.setInt(8, totalnodays);
				preparedStatement.setString(9, mcattach);
				preparedStatement.setInt(10, year);
				preparedStatement.setInt(11, slno);
				preparedStatement.setInt(12, extensionSlno);				
				preparedStatement.setInt(13, employeeId);
				preparedStatement.setInt(14, officeId);				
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
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("Validate")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("leaveExtension"));   			
   			java.sql.Date extensiondate = common.date_convertion(request.getParameter("appldate"));
   			String leaveType = request.getParameter("leaveType");
   			java.sql.Date fromDate = common.date_convertion(request.getParameter("daysFrom"));
   			java.sql.Date toDate = common.date_convertion(request.getParameter("todate"));
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays"));
   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));   			
   			String mcattach = request.getParameter("mcattach");
   			int change = -1;
   			xml = "";
   			try {   				
				sql="update HRM_LEAVE_APPLN_EXTN set LEAVE_TYPE_ID=?,FROM_DATE=?,TO_DATE=?,NO_OF_DAYS_EXTN=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR',EXTN_REQUEST_DATE=?,SUFFIX_NO_DAYS=?,TOTAL_NO_DAYS_INCL_EXTN=?,MC_ATTACHED=? where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EXTENSION_SLNO=? and EMPLOYEE_ID=? and OFFICE_ID=?";				
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, leaveType);
				preparedStatement.setDate(2, fromDate);
				preparedStatement.setDate(3, toDate);
				preparedStatement.setInt(4, nodays);
				preparedStatement.setString(5, userid);
				preparedStatement.setDate(6, extensiondate);
				preparedStatement.setInt(7, sufixDays);
				preparedStatement.setInt(8, totalnodays);
				preparedStatement.setString(9, mcattach);
				preparedStatement.setInt(10, year);
				preparedStatement.setInt(11, slno);
				preparedStatement.setInt(12, extensionSlno);				
				preparedStatement.setInt(13, employeeId);
				preparedStatement.setInt(14, officeId);				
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
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("Delete")){   			   			
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = Integer.parseInt(request.getParameter("leaveExtension"));   			   
   			int change = -1;
   			xml = "";
   			try {   				
				sql="delete from HRM_LEAVE_APPLN_EXTN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EXTENSION_SLNO=? and EMPLOYEE_ID=?";
				//System.out.println("Sql "+sql);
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
						+"<command>Notadded</command>";
				}
				xml+="</response>";
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
   			
   		}
   		if(strCommand.equalsIgnoreCase("dayscount")){
   			int employeeId = Integer.parseInt(request.getParameter("employeeId"));
   			String leaveType = request.getParameter("leaveType");
   			PreparedStatement preparedStatement = null;   			
   			int takenDays = 0;
   			int extnDays = 0;
   			int taken = 0;  			
   			int balance = 0;   			
   			xml = "";   			
   			try {
   				if(leaveType.equalsIgnoreCase("EL")){
   					sql="SELECT BALANCE_UPTO_LIMIT FROM HRM_LEAVE_BALANCE_TRN where LEAVE_TYPE_ID=? and EMPLOYEE_ID=?";
   					preparedStatement = connection.prepareStatement(sql);
   					preparedStatement.setString(1, leaveType);
   					preparedStatement.setInt(2, employeeId);
   					resultSet = preparedStatement.executeQuery();
   					if(resultSet.next()){
   						balance = resultSet.getInt("BALANCE_UPTO_LIMIT");						
   					}
   				}   				 			   				
				sql="select SUM(NO_OF_DAYS) as NO_OF_DAYS from HRM_LEAVE_APPLN_TRN where LEAVE_TYPE_ID=? and EMPLOYEE_ID=? and process_flow_id='FR'";
				preparedStatement = connection.prepareStatement(sql);
	   			preparedStatement.setString(1, leaveType);
	   			preparedStatement.setInt(2, employeeId);
	   			resultSet = preparedStatement.executeQuery();
	   			if(resultSet.next()){	   				
	   				takenDays = resultSet.getInt("NO_OF_DAYS");
	   			}				
				sql = "select SUM(NO_OF_DAYS_EXTN) as NO_OF_DAYS_EXTN from HRM_LEAVE_APPLN_EXTN  where LEAVE_TYPE_ID=? and EMPLOYEE_ID=? and PROCESS_FLOW_ID='FR'";
	   			preparedStatement = connection.prepareStatement(sql);
	   			preparedStatement.setString(1, leaveType);
	   			preparedStatement.setInt(2, employeeId);
	   			resultSet = preparedStatement.executeQuery();
	   			if(resultSet.next()){	   				
	   				extnDays = resultSet.getInt("NO_OF_DAYS_EXTN");	   				
	   			}
	   			taken = takenDays+extnDays;	   			
	   			xml+="<response>";				
				xml+="<status>success</status>"
				+"<command>remainDays</command>"
				+"<remainingDays>"+balance+"</remainingDays>"
				+"<maxDays>"+taken+"</maxDays>";;				
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>remainDays</command></response>";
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
