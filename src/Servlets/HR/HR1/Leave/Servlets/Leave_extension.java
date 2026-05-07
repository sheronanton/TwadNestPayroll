package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class Leave_extension
 */
public class Leave_extension extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Leave_extension() {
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
   			int employeeId = Integer.parseInt(request.getParameter("employeeid"));   			
   			xml = "";
   			int change = 0;
   			try {  				
   				//sql="select leave_appln_year,leave_appln_slno from HRM_LEAVE_APPLN_TRN where employee_id=? and employee_id=?";
   				sql="select distinct a.leave_appln_year,a.leave_appln_slno from HRM_LEAVE_APPLN_TRN a, HRM_LEAVE_APPLN_MST b where a.employee_id=? and a.employee_id=b.employee_id  and PERIOD_PERTAINS='fut'";
   				PreparedStatement preparedStatement = connection.prepareStatement(sql);
   				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);				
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
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><flag>failure</flag></response>";
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();	
   			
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
				//sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,to_char(d.EXTENDED_UPTO ,'dd/mm/yyyy') as EXTENDED_UPTO from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c,HRM_LEAVE_EXTN_VIEW d where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE and a.employee_id=d.EMPLOYEE_ID and a.leave_appln_slno=d.LEAVE_APPLN_SLNO and a.leave_appln_year=d.LEAVE_APPLN_YEAR order by a.from_date";
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
				resultSet = statement.executeQuery(sql);				
				xml +="<root><response>";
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
					count++;
				}	
				
				sql="SELECT * " +
				"FROM " +
				"  (SELECT * " +
				"  FROM HRM_LEAVE_CUTOFF_MST " +
				"  WHERE EMPLOYEE_ID   ='"+employId+"' " +
				"  AND PROCESS_FLOW_ID ='FR' " +
				"  AND LEAVE_TYPE_ID  IN " +
				"    (SELECT LEAVE_TYPE_CODE " +
				"    FROM hrm_leave_attributes_mst " +
				"    WHERE applicable_gender IN " +
				"      (SELECT DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
				"      FROM HRM_MST_EMPLOYEES " +
				"      WHERE EMPLOYEE_ID='"+employId+"' " +
				"      ) " +
				"    OR applicable_gender IN " +
				"      (SELECT DECODE(GENDER,'F','F') AS GENDER " +
				"      FROM HRM_MST_EMPLOYEES " +
				"      WHERE EMPLOYEE_ID='"+employId+"' " +
				"      ) " +
				"    ) " +
				"  )AA " +
				"LEFT OUTER JOIN " +
				"  (SELECT LEAVE_TYPE_CODE, " +
				"    LEAVE_TYPE_NAME " +
				"  FROM HRM_LEAVE_TYPES_MST " +
				"  WHERE PROCESS_FLOW_ID ='FR' " +
				"  ORDER BY LIST_ORDER_SEQ " +
				"  )BB " +
				"ON AA.LEAVE_TYPE_ID=BB.LEAVE_TYPE_CODE";

//				if(gender.equalsIgnoreCase("m")){					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR' and LEAVE_TYPE_CODE not in('MTL','LABRN'))a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}else{					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR')a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}
				preparedStatement = connection.prepareStatement(sql);				
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					xml+="<ALL_LEAVE_CODE>"+resultSet.getString("LEAVE_TYPE_CODE")+"</ALL_LEAVE_CODE>"
					+"<ALL_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</ALL_TYPE_NAME>";
					//+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>";
				}
				if(count == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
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
				xml +="</response></root>";				
			} catch (SQLException e) {
				xml = "<response><status>fail</status></response>";
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("Add")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			java.sql.Date extensiondate = common.date_convertion(request.getParameter("appldate"));
   			String leaveType = request.getParameter("leaveType");
   			java.sql.Date fromDate = common.date_convertion(request.getParameter("daysFrom"));
   			java.sql.Date toDate = common.date_convertion(request.getParameter("todate"));
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
   			//int taken = Integer.parseInt(request.getParameter("taken"));
   			String mcattach = request.getParameter("mcattach");
   			boolean isValid = false;
   			//total +=taken;
   			String previousExtenProcess = "";
   			int change = -1;
   			int count = 0;
   			xml = "";   			
   			try {
   				sql="select PROCESS_FLOW_ID from HRM_LEAVE_APPLN_EXTN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=? and EMPLOYEE_ID=?";
   				PreparedStatement preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setInt(1, year);
   				preparedStatement.setInt(2, slno);   				
   				preparedStatement.setInt(3, employeeId);
   				resultSet = preparedStatement.executeQuery();
   				while(resultSet.next()){
   					if(!resultSet.getString("PROCESS_FLOW_ID").equals("FR")){
   						previousExtenProcess="";
   					}else{
   						previousExtenProcess = resultSet.getString("PROCESS_FLOW_ID");
   					}   					
   					count++;
   				}   				
   				if(count == 0){   					
   					previousExtenProcess = "FR";
   				}
   				if(previousExtenProcess.equals("FR")){   					
	   				sql="select max(EXTENSION_SLNO) as max from HRM_LEAVE_APPLN_EXTN where LEAVE_APPLN_YEAR=? and LEAVE_APPLN_SLNO=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, year);
					preparedStatement.setInt(2, slno);				
					resultSet = preparedStatement.executeQuery();
					if(resultSet.next()){
						extensionSlno = resultSet.getInt("max");					 
						extensionSlno = extensionSlno + 1;
					}				
					sql="insert into HRM_LEAVE_APPLN_EXTN(LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO,EXTENSION_SLNO,LEAVE_TYPE_ID,EMPLOYEE_ID,OFFICE_ID,FROM_DATE,TO_DATE,NO_OF_DAYS_EXTN,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,EXTN_REQUEST_DATE,SUFFIX_NO_DAYS,TOTAL_NO_DAYS_INCL_EXTN,MC_ATTACHED,LEAVE_APPL_STATUS_ID)values(?,?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR',?,?,?,?,'APL')";
					System.out.println("Sql "+sql);
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, year);
					preparedStatement.setInt(2, slno);
					preparedStatement.setInt(3, extensionSlno);
					preparedStatement.setString(4, leaveType);
					preparedStatement.setInt(5, employeeId);
					preparedStatement.setInt(6, officeId);
					preparedStatement.setDate(7, fromDate);
					preparedStatement.setDate(8, toDate);
					preparedStatement.setInt(9, nodays);
					preparedStatement.setString(10, userid);
					preparedStatement.setDate(11, extensiondate);
					preparedStatement.setInt(12, sufixDays);
					preparedStatement.setInt(13, totalnodays);								
					preparedStatement.setString(14, mcattach);
					change = preparedStatement.executeUpdate();
					isValid = true;
   				}
				xml+="<response>";
				if(change > 0){
					xml+="<status>success</status>"
						+"<command>Add</command>";
				}else if(!isValid){
					xml+="<status>success</status>"
						+"<command>previous</command>";
				}else{
					xml+="<status>success</status>"
						+"<command>Notadded</command>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Notadded</command></response>";
				e.printStackTrace();
			}			
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("dayscount")){
   			int employeeId = Integer.parseInt(request.getParameter("employeeId"));
   			String leaveType = request.getParameter("leaveType");
   			PreparedStatement preparedStatement = null;
   			int maxDays = 0;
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
   				/*if(leaveType.equalsIgnoreCase("EL")){
   					sql="select MAX_BAL_DAYS_ALLOWED as MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where LEAVE_TYPE_CODE=?";
   				}else{
   					sql="select MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where LEAVE_TYPE_CODE=?";
   				}   				   				
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, leaveType);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					maxDays = resultSet.getInt("MAX_DAYS_ALLOWED");						
				}*/
   				/*if(leaveType.equalsIgnoreCase("EL")){
   					sql ="select (sum(BALANCE_UPTO_LIMIT)+sum(BALANCE_OVER_LIMIT)) as balance from HRM_LEAVE_BALANCE_TRN where EMPLOYEE_ID=? and LEAVE_TYPE_ID=? and PROCESS_FLOW_ID='FR'";
   				}else{
   					sql ="select sum(AVAILED_SOFAR) as balance from HRM_LEAVE_BALANCE_TRN where EMPLOYEE_ID=? and LEAVE_TYPE_ID=? and PROCESS_FLOW_ID='FR'";
   				}
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setInt(1, employeeId);
   				preparedStatement.setString(2, leaveType);
   				resultSet = preparedStatement.executeQuery();
   				while(resultSet.next()){
   					leaveBalance = resultSet.getInt("balance");   					
   				}*/	   			   				
				sql="select SUM(NO_OF_DAYS) as NO_OF_DAYS from HRM_LEAVE_APPLN_TRN where LEAVE_TYPE_ID=? and EMPLOYEE_ID=? and process_flow_id='FR'";
				preparedStatement = connection.prepareStatement(sql);
	   			preparedStatement.setString(1, leaveType);
	   			preparedStatement.setInt(2, employeeId);
	   			resultSet = preparedStatement.executeQuery();
	   			if(resultSet.next()){	   				
	   				takenDays = resultSet.getInt("NO_OF_DAYS");
	   			}
				//sql ="select SUM(a.TOTAL_NO_DAYS_INCL_EXTN) as TOTAL_NO_DAYS_INCL_EXTN,SUM(b.NO_OF_DAYS) as NO_OF_DAYS from HRM_LEAVE_APPLN_EXTN a,HRM_LEAVE_APPLN_TRN b where a.LEAVE_TYPE_ID=? and a.EMPLOYEE_ID=? and a.employee_id=b.employee_id and a.leave_type_id=b.leave_type_id and b.process_flow_id='FR'";
				sql = "select SUM(NO_OF_DAYS_EXTN) as NO_OF_DAYS_EXTN from HRM_LEAVE_APPLN_EXTN  where LEAVE_TYPE_ID=? and EMPLOYEE_ID=?";
	   			preparedStatement = connection.prepareStatement(sql);
	   			preparedStatement.setString(1, leaveType);
	   			preparedStatement.setInt(2, employeeId);
	   			resultSet = preparedStatement.executeQuery();
	   			if(resultSet.next()){	   				
	   				extnDays = resultSet.getInt("NO_OF_DAYS_EXTN");
	   				//isEntry = true;
	   			}
	   			taken = takenDays+extnDays;
	   			/*if(leaveType.equalsIgnoreCase("EL")){
	   				//totalRemainingDays =maxDays -leaveBalance-(takenDays+extnDays);
	   				taken = takenDays+extnDays;
	   			}else{
	   				//totalRemainingDays = maxDays-(leaveBalance+takenDays+extnDays);
	   				taken = leaveBalance+takenDays+extnDays;
	   			}*/
	   			
	   			/*if(isEntry){
	   				remainingDays = maxDays - takenDaysExtn;
	   				taken = takenDaysExtn - takenDays;
	   			}else{
	   				remainingDays = maxDays - takenDays;
	   				taken = 0;
	   			}*/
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