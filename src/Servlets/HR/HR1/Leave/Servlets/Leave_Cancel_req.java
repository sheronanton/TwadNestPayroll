package Servlets.HR.HR1.Leave.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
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
public class Leave_Cancel_req extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Leave_Cancel_req() {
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
        CommonModel cm=new CommonModel();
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
   				sql="select distinct a.leave_appln_year,a.leave_appln_slno from HRM_LEAVE_APPLN_TRN a, HRM_LEAVE_APPLN_MST b where a.employee_id=? and a.employee_id=b.employee_id";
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
 		if(strCommand.equalsIgnoreCase("list_update")){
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
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME, b.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
					count++;
				}	
				
				sql="SELECT aa.LEAVE_TYPE_ID AS LEAVE_TYPE_ID, " +
				"  bb.LEAVE_TYPE_NAME    AS LEAVE_TYPE_NAME " +
				"FROM " +
				"  (SELECT LEAVE_TYPE_ID " +
				"  FROM HRM_LEAVE_APPLN_TRN " +
				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"  AND process_flow_id   ='FR' " +
				"  UNION " +
				"  SELECT LEAVE_TYPE_ID " +
				"  FROM HRM_LEAVE_APPLN_EXTN " +
				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"  AND process_flow_id   ='FR' " +
				"  )aa " +
				"LEFT OUTER JOIN " +
				"  (SELECT LEAVE_TYPE_CODE, " +
				"    LEAVE_TYPE_NAME, " +
				"    LIST_ORDER_SEQ " +
				"  FROM HRM_LEAVE_TYPES_MST " +
				"  )bb " +
				"ON aa.LEAVE_TYPE_ID=bb.LEAVE_TYPE_CODE " +
				"ORDER BY bb.LIST_ORDER_SEQ"
;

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
					xml+="<ALL_LEAVE_CODE>"+resultSet.getString("LEAVE_TYPE_ID")+"</ALL_LEAVE_CODE>"
					+"<ALL_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</ALL_TYPE_NAME>";
					//+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>";
				}
				if(count == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.NO_OF_DAYS_EXTN as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,a.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID from HRM_LEAVE_APPLN_EXTN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR=? and a.LEAVE_APPLN_SLNO=? and a.EMPLOYEE_ID=? and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
					extend++;
				}
				
				
				
				if(extend == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
					//start other details
					sql="SELECT CANCEL_REQ_ID, " +
					"  TO_CHAR(CANCEL_REQ_DATE,'dd/mm/yyyy') AS CANCEL_REQ_DATE, " +
					"  PARTIAL_FULL_CANCEL, " +
					"  TO_CHAR(CANCEL_FROM,'dd/mm/yyyy') AS CANCEL_FROM, " +
					"  TO_CHAR(CANCEL_TO,'dd/mm/yyyy')   AS CANCEL_TO, " +
					"  NO_OF_DAYS_CANCEL, " +
					"  LEAVE_TYPE_ID, " +
					"  REASON_FOR_CANCEL " +
					"FROM HRM_LEAVE_CANCELLATION " +
					"WHERE LEAVE_APPLN_YEAR=? " +
					"AND LEAVE_APPLN_SLNO  =? " +
					"AND process_flow_id  <>'FR' " +
					"AND CANCEL_APPROVED  <>'Y'"
;
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, appYear);
				preparedStatement.setInt(2, slNo);
				//preparedStatement.setInt(3, employId);
				resultSet = preparedStatement.executeQuery();
				xml +="<response>";
				while(resultSet.next()){
					//String date = resultSet.getString("date_applied");
					 String date1 = resultSet.getString("CANCEL_FROM");
					 String date2 = resultSet.getString("CANCEL_TO");
					// date2 = resultSet.getString("TO_DATE");					 
					xml+="<CANCEL_REQ_ID>"+resultSet.getString("CANCEL_REQ_ID")+"</CANCEL_REQ_ID>"
					+"<CANCEL_REQ_DATE>"+resultSet.getString("CANCEL_REQ_DATE")+"</CANCEL_REQ_DATE>"
					+"<PARTIAL_FULL_CANCEL>"+resultSet.getString("PARTIAL_FULL_CANCEL")+"</PARTIAL_FULL_CANCEL>"
					+"<CANCEL_FROM>"+date1+"</CANCEL_FROM>"
					+"<CANCEL_TO>"+date2+"</CANCEL_TO>"
					+"<NO_OF_DAYS_CANCEL>"+resultSet.getString("NO_OF_DAYS_CANCEL")+"</NO_OF_DAYS_CANCEL>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE_ID><REASON_FOR_CANCEL>"+resultSet.getString("REASON_FOR_CANCEL")+"</REASON_FOR_CANCEL>";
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
 		
		if(strCommand.equalsIgnoreCase("list_approve")){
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
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME, b.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
					count++;
				}	
				
				sql="SELECT aa.LEAVE_TYPE_ID AS LEAVE_TYPE_ID, " +
				"  bb.LEAVE_TYPE_NAME    AS LEAVE_TYPE_NAME " +
				"FROM " +
				"  (SELECT LEAVE_TYPE_ID " +
				"  FROM HRM_LEAVE_APPLN_TRN " +
				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"  AND process_flow_id   ='FR' " +
				"  UNION " +
				"  SELECT LEAVE_TYPE_ID " +
				"  FROM HRM_LEAVE_APPLN_EXTN " +
				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"  AND process_flow_id   ='FR' " +
				"  )aa " +
				"LEFT OUTER JOIN " +
				"  (SELECT LEAVE_TYPE_CODE, " +
				"    LEAVE_TYPE_NAME, " +
				"    LIST_ORDER_SEQ " +
				"  FROM HRM_LEAVE_TYPES_MST " +
				"  )bb " +
				"ON aa.LEAVE_TYPE_ID=bb.LEAVE_TYPE_CODE " +
				"ORDER BY bb.LIST_ORDER_SEQ"
;
//sql="SELECT lt.LEAVE_TYPE_NAME AS LEAVE_TYPE_NAME, " +
//"  mnb.LEAVE_TYPE_ID       AS LEAVE_TYPE_ID, " +
//"  mnb.dt " +
//"FROM " +
//"  (SELECT MAX(TO_DATE) AS dt, " +
//"    LEAVE_TYPE_ID " +
//"  FROM " +
//"    (SELECT LEAVE_TYPE_ID, " +
//"      TO_DATE " +
//"    FROM HRM_LEAVE_APPLN_TRN " +
//"    WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
//"    AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
//"    AND process_flow_id   ='FR' " +
//"    UNION " +
//"    SELECT LEAVE_TYPE_ID, " +
//"      TO_DATE " +
//"    FROM HRM_LEAVE_APPLN_EXTN " +
//"    WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
//"    AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
//"    AND process_flow_id   ='FR' " +
//"    ) " +
//"  WHERE LEAVE_TYPE_ID NOT IN " +
//"    (SELECT bb.LEAVE_TYPE_ID AS LEAVE_TYPE_ID " +
//"    FROM " +
//"      (SELECT * FROM HRM_LEAVE_CANCELLATION " +
//"      )bb " +
//"    LEFT OUTER JOIN " +
//"      (SELECT LEAVE_TYPE_ID, " +
//"        LEAVE_APPLN_SLNO, " +
//"        LEAVE_APPLN_YEAR, " +
//"        FROM_DATE, " +
//"        TO_DATE, " +
//"        NO_OF_DAYS_EXTN_APPROVED " +
//"      FROM HRM_LEAVE_APPLN_EXTN " +
//"      )aa " +
//"    ON aa.LEAVE_APPLN_YEAR         =bb.LEAVE_APPLN_YEAR " +
//"    AND aa.LEAVE_APPLN_SLNO        =bb.LEAVE_APPLN_SLNO " +
//"    AND aa.FROM_DATE               =bb.CANCEL_FROM " +
//"    AND aa.TO_DATE                 =bb.CANCEL_TO " +
//"    AND aa.LEAVE_TYPE_ID           =bb.LEAVE_TYPE_ID " +
//"    AND aa.NO_OF_DAYS_EXTN_APPROVED=bb.NO_OF_DAYS_CANCEL " +
//"    LEFT OUTER JOIN " +
//"      (SELECT LEAVE_TYPE_ID, " +
//"        LEAVE_APPLN_YEAR, " +
//"        LEAVE_APPLN_SLNO, " +
//"        FROM_DATE, " +
//"        TO_DATE, " +
//"        NO_OF_DAYS_APPROVED " +
//"      FROM HRM_LEAVE_APPLN_TRN " +
//"      )cc " +
//"    ON cc.LEAVE_APPLN_YEAR    =bb.LEAVE_APPLN_YEAR " +
//"    AND cc.LEAVE_APPLN_SLNO   =bb.LEAVE_APPLN_SLNO " +
//"    AND cc.FROM_DATE          =bb.CANCEL_FROM " +
//"    AND cc.TO_DATE            =bb.CANCEL_TO " +
//"    AND cc.LEAVE_TYPE_ID      =bb.LEAVE_TYPE_ID " +
//"    AND cc.NO_OF_DAYS_APPROVED=bb.NO_OF_DAYS_CANCEL " +
//"    ) " +
//"  GROUP BY LEAVE_TYPE_ID " +
//"  )mnb " +
//"LEFT OUTER JOIN " +
//"  (SELECT LEAVE_TYPE_CODE, " +
//"    LEAVE_TYPE_NAME, " +
//"    LIST_ORDER_SEQ " +
//"  FROM HRM_LEAVE_TYPES_MST " +
//"  )lt " +
//"ON mnb.LEAVE_TYPE_ID=lt.LEAVE_TYPE_CODE " +
//"ORDER BY mnb.dt DESC , " +
//"  lt.LIST_ORDER_SEQ"
//;

//				if(gender.equalsIgnoreCase("m")){					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR' and LEAVE_TYPE_CODE not in('MTL','LABRN'))a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}else{					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR')a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}
				preparedStatement = connection.prepareStatement(sql);				
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					xml+="<ALL_LEAVE_CODE>"+resultSet.getString("LEAVE_TYPE_ID")+"</ALL_LEAVE_CODE>"
					+"<ALL_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</ALL_TYPE_NAME>";
					//+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>";
				}
				if(count == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.NO_OF_DAYS_EXTN as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,a.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID from HRM_LEAVE_APPLN_EXTN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR=? and a.LEAVE_APPLN_SLNO=? and a.EMPLOYEE_ID=? and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
					extend++;
				}
				
				
				
				if(extend == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
					//start other details
					sql="SELECT CANCEL_REQ_ID, " +
					"  TO_CHAR(CANCEL_REQ_DATE,'dd/mm/yyyy') AS CANCEL_REQ_DATE, " +
					"  PARTIAL_FULL_CANCEL, " +
					"  TO_CHAR(CANCEL_FROM,'dd/mm/yyyy') AS CANCEL_FROM, " +
					"  TO_CHAR(CANCEL_TO,'dd/mm/yyyy')   AS CANCEL_TO, " +
					"  NO_OF_DAYS_CANCEL, " +
					"  LEAVE_TYPE_ID, " +
					"  REASON_FOR_CANCEL " +
					"FROM HRM_LEAVE_CANCELLATION " +
					"WHERE LEAVE_APPLN_YEAR=? " +
					"AND LEAVE_APPLN_SLNO  =? " +
					"AND process_flow_id  ='FR' " +
					"AND CANCEL_APPROVED  <>'Y'"
;
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, appYear);
				preparedStatement.setInt(2, slNo);
				//preparedStatement.setInt(3, employId);
				resultSet = preparedStatement.executeQuery();
				xml +="<response>";
				while(resultSet.next()){
					//String date = resultSet.getString("date_applied");
					 String date1 = resultSet.getString("CANCEL_FROM");
					 String date2 = resultSet.getString("CANCEL_TO");
					// date2 = resultSet.getString("TO_DATE");					 
					xml+="<CANCEL_REQ_ID>"+resultSet.getString("CANCEL_REQ_ID")+"</CANCEL_REQ_ID>"
					+"<CANCEL_REQ_DATE>"+resultSet.getString("CANCEL_REQ_DATE")+"</CANCEL_REQ_DATE>"
					+"<PARTIAL_FULL_CANCEL>"+resultSet.getString("PARTIAL_FULL_CANCEL")+"</PARTIAL_FULL_CANCEL>"
					+"<CANCEL_FROM>"+date1+"</CANCEL_FROM>"
					+"<CANCEL_TO>"+date2+"</CANCEL_TO>"
					+"<NO_OF_DAYS_CANCEL>"+resultSet.getString("NO_OF_DAYS_CANCEL")+"</NO_OF_DAYS_CANCEL>"
					+"<LEAVE_TYPE_ID>"+resultSet.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE_ID><REASON_FOR_CANCEL>"+resultSet.getString("REASON_FOR_CANCEL")+"</REASON_FOR_CANCEL>";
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
				sql ="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.no_of_days as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME, b.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID,b.period_pertains as period_pertains " +
						"from HRM_LEAVE_APPLN_TRN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR='"+appYear+"' and a.LEAVE_APPLN_SLNO='"+slNo+"' and a.EMPLOYEE_ID='"+employId+"' and a.process_flow_id='FR' and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<period_pertains>"+resultSet.getString("period_pertains")+"</period_pertains>"
					+"<NO_OF_DAYS>"+resultSet.getString("NO_OF_DAYS")+"</NO_OF_DAYS>"
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
					count++;
				}	
				
//				sql="SELECT aa.LEAVE_TYPE_ID AS LEAVE_TYPE_ID, " +
//				"  bb.LEAVE_TYPE_NAME    AS LEAVE_TYPE_NAME,aa.TO_DATE  " +
//				"FROM " +
//				"  (SELECT LEAVE_TYPE_ID,TO_DATE   " +
//				"  FROM HRM_LEAVE_APPLN_TRN " +
//				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
//				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
//				"  AND process_flow_id   ='FR' " +
//				"  UNION " +
//				"  SELECT LEAVE_TYPE_ID,TO_DATE   " +
//				"  FROM HRM_LEAVE_APPLN_EXTN " +
//				"  WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
//				"  AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
//				"  AND process_flow_id   ='FR' " +
//				"  )aa " +
//				"LEFT OUTER JOIN " +
//				"  (SELECT LEAVE_TYPE_CODE, " +
//				"    LEAVE_TYPE_NAME, " +
//				"    LIST_ORDER_SEQ " +
//				"  FROM HRM_LEAVE_TYPES_MST " +
//				"  )bb " +
//				"ON aa.LEAVE_TYPE_ID=bb.LEAVE_TYPE_CODE " +
//				"ORDER BY aa.TO_DATE desc,bb.LIST_ORDER_SEQ"
//;
				sql="SELECT lt.LEAVE_TYPE_NAME AS LEAVE_TYPE_NAME, " +
				"  mnb.LEAVE_TYPE_ID       AS LEAVE_TYPE_ID, " +
				"  mnb.dt " +
				"FROM " +
				"  (SELECT MAX(TO_DATE) AS dt, " +
				"    LEAVE_TYPE_ID " +
				"  FROM " +
				"    (SELECT LEAVE_TYPE_ID, " +
				"      TO_DATE " +
				"    FROM HRM_LEAVE_APPLN_TRN " +
				"    WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"    AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"    AND process_flow_id   ='FR' " +
				"    UNION " +
				"    SELECT LEAVE_TYPE_ID, " +
				"      TO_DATE " +
				"    FROM HRM_LEAVE_APPLN_EXTN " +
				"    WHERE LEAVE_APPLN_YEAR='"+appYear+"' " +
				"    AND LEAVE_APPLN_SLNO  ='"+slNo+"' " +
				"    AND process_flow_id   ='FR' " +
				"    ) " +
				"  WHERE LEAVE_TYPE_ID NOT IN " +
				"    (SELECT bb.LEAVE_TYPE_ID AS LEAVE_TYPE_ID " +
				"    FROM " +
				"      (SELECT * FROM HRM_LEAVE_CANCELLATION " +
				"      )bb " +
				"    LEFT OUTER JOIN " +
				"      (SELECT LEAVE_TYPE_ID, " +
				"        LEAVE_APPLN_SLNO, " +
				"        LEAVE_APPLN_YEAR, " +
				"        FROM_DATE, " +
				"        TO_DATE, " +
				"        NO_OF_DAYS_EXTN_APPROVED " +
				"      FROM HRM_LEAVE_APPLN_EXTN " +
				"      )aa " +
				"    ON aa.LEAVE_APPLN_YEAR         =bb.LEAVE_APPLN_YEAR " +
				"    AND aa.LEAVE_APPLN_SLNO        =bb.LEAVE_APPLN_SLNO " +
				"    AND aa.FROM_DATE               =bb.CANCEL_FROM " +
				"    AND aa.TO_DATE                 =bb.CANCEL_TO " +
				"    AND aa.LEAVE_TYPE_ID           =bb.LEAVE_TYPE_ID " +
				"    AND aa.NO_OF_DAYS_EXTN_APPROVED=bb.NO_OF_DAYS_CANCEL " +
				"    LEFT OUTER JOIN " +
				"      (SELECT LEAVE_TYPE_ID, " +
				"        LEAVE_APPLN_YEAR, " +
				"        LEAVE_APPLN_SLNO, " +
				"        FROM_DATE, " +
				"        TO_DATE, " +
				"        NO_OF_DAYS_APPROVED " +
				"      FROM HRM_LEAVE_APPLN_TRN " +
				"      )cc " +
				"    ON cc.LEAVE_APPLN_YEAR    =bb.LEAVE_APPLN_YEAR " +
				"    AND cc.LEAVE_APPLN_SLNO   =bb.LEAVE_APPLN_SLNO " +
				"    AND cc.FROM_DATE          =bb.CANCEL_FROM " +
				"    AND cc.TO_DATE            =bb.CANCEL_TO " +
				"    AND cc.LEAVE_TYPE_ID      =bb.LEAVE_TYPE_ID " +
				"    AND cc.NO_OF_DAYS_APPROVED=bb.NO_OF_DAYS_CANCEL " +
				"    ) " +
				"  GROUP BY LEAVE_TYPE_ID " +
				"  )mnb " +
				"LEFT OUTER JOIN " +
				"  (SELECT LEAVE_TYPE_CODE, " +
				"    LEAVE_TYPE_NAME, " +
				"    LIST_ORDER_SEQ " +
				"  FROM HRM_LEAVE_TYPES_MST " +
				"  )lt " +
				"ON mnb.LEAVE_TYPE_ID=lt.LEAVE_TYPE_CODE " +
				"ORDER BY mnb.dt DESC , " +
				"  lt.LIST_ORDER_SEQ"
				;
//				if(gender.equalsIgnoreCase("m")){					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR' and LEAVE_TYPE_CODE not in('MTL','LABRN'))a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}else{					
//					sql="select * from(select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR')a "
//						+"left outer join(select LEAVE_TYPE_CODE,MAX_DAYS_ALLOWED from HRM_LEAVE_ATTRIBUTES_MST where PROCESS_FLOW_ID='FR')b on a.LEAVE_TYPE_CODE=b.LEAVE_TYPE_CODE";
//				}
				preparedStatement = connection.prepareStatement(sql);				
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					xml+="<ALL_LEAVE_CODE>"+resultSet.getString("LEAVE_TYPE_ID")+"</ALL_LEAVE_CODE>"
					+"<ALL_TYPE_NAME>"+resultSet.getString("LEAVE_TYPE_NAME")+"</ALL_TYPE_NAME>";
					//+"<MAX_DAYS_ALLOWED>"+resultSet.getInt("MAX_DAYS_ALLOWED")+"</MAX_DAYS_ALLOWED>";
				}
				if(count == 0){
					xml +="<status>nodate</status>";
				}else{
					xml +="<status>success</status>";
				}
				xml +="</response>";
				sql="select a.employee_id as employee_id,a.leave_appln_slno as leave_appln_slno,a.leave_type_id as leave_type_id, to_char(a.from_date ,'dd/mm/yyyy') as from_date,to_char(a.to_date ,'dd/mm/yyyy') as to_date,a.NO_OF_DAYS_EXTN as no_of_days,to_char(b.date_applied ,'dd/mm/yyyy') as date_applied, c.LEAVE_TYPE_NAME as LEAVE_TYPE_NAME,a.LEAVE_APPL_STATUS_ID as LEAVE_APPL_STATUS_ID from HRM_LEAVE_APPLN_EXTN a,HRM_LEAVE_APPLN_MST b,HRM_LEAVE_TYPES_MST c where a.LEAVE_APPLN_YEAR=? and a.LEAVE_APPLN_SLNO=? and a.EMPLOYEE_ID=? and a.leave_appln_slno=b.leave_appln_slno and a.leave_appln_year=b.leave_appln_year and a.LEAVE_TYPE_ID=c.LEAVE_TYPE_CODE order by a.from_date";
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
					+"<DATE_APPLIED>"+date+"</DATE_APPLIED><LEAVE_APPL_STATUS_ID>"+resultSet.getString("LEAVE_APPL_STATUS_ID")+"</LEAVE_APPL_STATUS_ID>";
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
   			String remarks = request.getParameter("remarks");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			String extensiondate = request.getParameter("appldate");
   			String leaveType = request.getParameter("leaveType");
   			String fromDate = request.getParameter("daysFrom");
   			String toDate = request.getParameter("todate");
   			
   			String type_sele= request.getParameter("type_sele");
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			boolean isValid = false;
   			String DB_frm_date="";
   			String DB_to_date="";
   			
   			
   			String sql33="SELECT COUNT(CANCEL_REQ_ID)AS cnt " +
   			"FROM HRM_LEAVE_CANCELLATION " +
   			"WHERE LEAVE_APPLN_YEAR='"+year+"' " +
   			"AND LEAVE_APPLN_SLNO  ='"+slno+"'" +
   			"AND PROCESS_FLOW_ID  <>'FR'";

   			sql="SELECT to_char(MAX(FROM_DATE),'dd/mm/yyyy') as FROM_DATE, " +
   			"  to_char(MAX(TO_DATE),'dd/mm/yyyy') as TO_DATE " +
   			"FROM " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO " +
   			"  FROM HRM_LEAVE_APPLN_MST " +
   			"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
   			"  AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
   			"  AND process_flow_id   ='FR' " +
   			"  )aa " +
   			"LEFT OUTER JOIN ( " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    FROM_DATE, " +
   			"    TO_DATE " +
   			"  FROM HRM_LEAVE_APPLN_TRN " +
   			"  ) " +
   			"UNION " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    FROM_DATE, " +
   			"    TO_DATE " +
   			"  FROM HRM_LEAVE_APPLN_EXTN " +
   			"  ) )bb " +
   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
   			"AND bb.LEAVE_TYPE_ID   ='"+leaveType+"'"
;
   			
   			try
   			{
   				
   				
   				PreparedStatement preparedStatement_check = connection.prepareStatement(sql33);
//   				preparedStatement.setInt(1, year);
//   				preparedStatement.setInt(2, slno);				
   				resultSet = preparedStatement_check.executeQuery();
   				int cnt=0;
   				if(resultSet.next()){
   					cnt = Integer.parseInt(resultSet.getString("cnt"));	
   					
   					
   				}
   				System.out.println("cnt "+cnt);
   				if(cnt==0){
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
//			preparedStatement.setInt(1, year);
//			preparedStatement.setInt(2, slno);				
			resultSet = preparedStatement.executeQuery();
			if(resultSet.next()){
				DB_frm_date = resultSet.getString("FROM_DATE");	
				DB_to_date=resultSet.getString("TO_DATE");	
				
			}
			
			Date DBfrm_date=cm.date_convertion(DB_frm_date);
			Date DB_TO_date=cm.date_convertion(DB_to_date);
			Date loc_fromDate=cm.date_convertion(fromDate);
			Date loc_toDate=cm.date_convertion(toDate);
			
			
			//String State="";
			
			//System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
			if((DBfrm_date.before(loc_fromDate))|| (DBfrm_date.equals(loc_fromDate)))
			
			{
				System.out.println(DBfrm_date.after(loc_fromDate)+"    do   "+(DBfrm_date.equals(loc_fromDate)));
				if(DB_TO_date.equals(loc_toDate))
				{
				System.out.println("ok stat");
				isValid=true;
				}else
				{
					System.out.println("problem");
					isValid=false;
				}
				
			}
			else
			{
				//State="prob";
				//xml+="<state>prob</state>";
				isValid=false;
			}
   				}
   			
   			
//   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
//   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
//   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
//   			//int taken = Integer.parseInt(request.getParameter("taken"));
//   			String mcattach = request.getParameter("mcattach");
   			
   			//total +=taken;
   				
   				
   				sql="SELECT EXTENSION_SLNO " +
   				"FROM HRM_LEAVE_APPLN_EXTN " +
   				"WHERE LEAVE_APPLN_YEAR='"+year+"' " +
   				"AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
   				"AND FROM_DATE         =to_date('"+DB_frm_date+"','dd/mm/yyyy') " +
   				"AND TO_DATE           =to_date('"+DB_to_date+"','dd/mm/yyyy')";
   				
   				PreparedStatement psssd = connection.prepareStatement(sql);
   				ResultSet result = psssd.executeQuery();
   				int Extn_slno=0;
   				if(result.next()){
   					Extn_slno = result.getInt("EXTENSION_SLNO");	
   					
   					
   				}

   			String previousExtenProcess = "";
   			int change = -1;
   			int count = 0;
   			xml = "";   			
   			
   				sql="INSERT " +
   				"INTO HRM_LEAVE_CANCELLATION " +
   				"  ( " +
   				"    CANCEL_REQ_DATE, " +
   				"    LEAVE_APPLN_YEAR, " +
   				"    LEAVE_APPLN_SLNO, " +
   				"    EXTENSION_SLNO, " +
   				"    PARTIAL_FULL_CANCEL, " +
   				"    CANCEL_FROM, " +
   				"    CANCEL_TO, " +
   				"    NO_OF_DAYS_CANCEL, " +
   				"    LEAVE_TYPE_ID, " +
   				"    REASON_FOR_CANCEL, " +
   				"    UPDATED_BY_USER_ID, " +
   				"    UPDATED_DATE, " +
   				"    PROCESS_FLOW_ID, " +
   				"    CANCEL_APPROVED " +
   				"  ) " +
   				"  VALUES " +
   				"  ( " +
   				"    to_date('"+extensiondate+"','dd/mm/yyyy'), " +
   				"    '"+year+"', " +
   				"    '"+slno+"', " +
   				"    '"+Extn_slno+"', " +
   				"    '"+type_sele+"', " +
   				"    to_date('"+fromDate+"','dd/mm/yyyy'), " +
   				"    to_date('"+toDate+"','dd/mm/yyyy'), " +
   				"    '"+nodays+"', " +
   				"    '"+leaveType+"', " +
   				"    '"+remarks+"', " +
   				"    '"+userid+"', " +
   				"    clock_timestamp(), " +
   				"    'CR', " +
   				"    'N' " +
   				"  )"
;
   				System.out.println(sql);
   				PreparedStatement psd = connection.prepareStatement(sql);

   				if(isValid==true)
   				{
   				psd.executeQuery();
   				xml+="<response>";
				
				xml+="<status>success</status>"
					+"<command>Add</command>";
			
			xml+="</response>";
   				}else if(cnt!=0)
   				{
   					xml="<response>";
   					
   					xml+="<status>already</status>"
   						+"<command>Add</command>";
   					xml+="</response>";
   				}else
   				{
   					xml="<response>";
   					
   					xml+="<status>DATE_PROB</status>"
   						+"<command>Add</command>";
   					xml+="</response>";
   				}

				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Notadded</command></response>";
				e.printStackTrace();
			}			
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}else if(strCommand.equalsIgnoreCase("Cancel_Update")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String remarks = request.getParameter("remarks");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			String extensiondate = request.getParameter("appldate");
   			String leaveType = request.getParameter("leaveType");
   			String fromDate = request.getParameter("daysFrom");
   			String toDate = request.getParameter("todate");
   			
   			String type_sele= request.getParameter("type_sele");
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int req_id = Integer.parseInt(request.getParameter("req_id"));
   			boolean isValid = false;
   			String DB_frm_date="";
   			String DB_to_date="";
   			sql="SELECT to_char(MAX(FROM_DATE),'dd/mm/yyyy') as FROM_DATE, " +
   			"  to_char(MAX(TO_DATE),'dd/mm/yyyy') as TO_DATE " +
   			"FROM " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO " +
   			"  FROM HRM_LEAVE_APPLN_MST " +
   			"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
   			"  AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
   			"  AND process_flow_id   ='FR' " +
   			"  )aa " +
   			"LEFT OUTER JOIN ( " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    FROM_DATE, " +
   			"    TO_DATE " +
   			"  FROM HRM_LEAVE_APPLN_TRN " +
   			"  ) " +
   			"UNION " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    FROM_DATE, " +
   			"    TO_DATE " +
   			"  FROM HRM_LEAVE_APPLN_EXTN " +
   			"  ) )bb " +
   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
   			"AND bb.LEAVE_TYPE_ID   ='"+leaveType+"'"
;
   			
   			try
   			{
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
//			preparedStatement.setInt(1, year);
//			preparedStatement.setInt(2, slno);				
			resultSet = preparedStatement.executeQuery();
			if(resultSet.next()){
				DB_frm_date = resultSet.getString("FROM_DATE");	
				DB_to_date=resultSet.getString("TO_DATE");	
				
			}
			
			Date DBfrm_date=cm.date_convertion(DB_frm_date);
			Date DB_TO_date=cm.date_convertion(DB_to_date);
			Date loc_fromDate=cm.date_convertion(fromDate);
			Date loc_toDate=cm.date_convertion(toDate);
			
			
			//String State="";
			System.out.println((DBfrm_date.before(loc_fromDate))+"    do   "+(DBfrm_date.equals(loc_fromDate)));
			//System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
			if((DBfrm_date.before(loc_fromDate))|| (DBfrm_date.equals(loc_fromDate)))
			{
				System.out.println("first condition ok");
				if(DB_TO_date.equals(loc_toDate))
				{
				System.out.println("ok stat");
				isValid=true;
				}else
				{
					System.out.println("problem");
					isValid=false;
				}
				
			}
			else
			{
				//State="prob";
				//xml+="<state>prob</state>";
				isValid=false;
			}
   			
   			
//   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
//   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
//   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
//   			//int taken = Integer.parseInt(request.getParameter("taken"));
//   			String mcattach = request.getParameter("mcattach");
   			
   			//total +=taken;
			sql="SELECT EXTENSION_SLNO " +
				"FROM HRM_LEAVE_APPLN_EXTN " +
				"WHERE LEAVE_APPLN_YEAR='"+year+"' " +
				"AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
				"AND FROM_DATE         =to_date('"+DB_frm_date+"','dd/mm/yyyy') " +
				"AND TO_DATE           =to_date('"+DB_to_date+"','dd/mm/yyyy')";
				
				PreparedStatement psssd = connection.prepareStatement(sql);
				ResultSet result = psssd.executeQuery();
				int Extn_slno=0;
				if(result.next()){
					Extn_slno = result.getInt("EXTENSION_SLNO");	
					
					
				}

   			String previousExtenProcess = "";
   			int change = -1;
   			int count = 0;
   			xml = "";   			
   			
   			
   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
   			"SET CANCEL_REQ_DATE   = to_date('"+extensiondate+"','dd/mm/yyyy'), " +
   			"  PARTIAL_FULL_CANCEL = '"+type_sele+"', " +
   			"  CANCEL_FROM         = to_date('"+fromDate+"','dd/mm/yyyy'), " +
   			"  CANCEL_TO           = to_date('"+toDate+"','dd/mm/yyyy'), " +
   			"  NO_OF_DAYS_CANCEL   = '"+nodays+"', " +
   			"  EXTENSION_SLNO   = '"+Extn_slno+"', " +
   			"  LEAVE_TYPE_ID       = '"+leaveType+"', " +
   			"  REASON_FOR_CANCEL   = '"+remarks+"', " +
   			"  UPDATED_BY_USER_ID  = '"+userid+"', " +
   			"  UPDATED_DATE        = clock_timestamp(), " +
   			"  PROCESS_FLOW_ID     = 'MD' " +
   			"WHERE CANCEL_REQ_ID   = '"+req_id+"' " +
   			"AND LEAVE_APPLN_YEAR  = '"+year+"' " +
   			"AND LEAVE_APPLN_SLNO  = '"+slno+"' " ;
   			

   				
   				System.out.println(sql);
   				PreparedStatement psd = connection.prepareStatement(sql);

   				if(isValid==true)
   				{
   				psd.executeQuery();
   				xml+="<response>";
				
				xml+="<status>success</status>"
					+"<command>Update</command>";
			
			xml+="</response>";
   				}else
   				{
   					xml="<response>";
   					
   					xml+="<status>DATE_PROB</status>"
   						+"<command>Update</command>";
   					xml+="</response>";
   				}

				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Update</command></response>";
				e.printStackTrace();
			}			
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		} else if(strCommand.equalsIgnoreCase("Cancel_Delete")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String remarks = request.getParameter("remarks");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			String extensiondate = request.getParameter("appldate");
   			String leaveType = request.getParameter("leaveType");
   			String fromDate = request.getParameter("daysFrom");
   			String toDate = request.getParameter("todate");
   			
   			String type_sele= request.getParameter("type_sele");
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int req_id = Integer.parseInt(request.getParameter("req_id"));
   			boolean isValid = false;
   			String DB_frm_date="";
   			String DB_to_date="";
//   			sql="SELECT to_char(MAX(FROM_DATE),'dd/mm/yyyy') as FROM_DATE, " +
//   			"  to_char(MAX(TO_DATE),'dd/mm/yyyy') as TO_DATE " +
//   			"FROM " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO " +
//   			"  FROM HRM_LEAVE_APPLN_MST " +
//   			"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
//   			"  AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
//   			"  AND process_flow_id   ='FR' " +
//   			"  )aa " +
//   			"LEFT OUTER JOIN ( " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_TRN " +
//   			"  ) " +
//   			"UNION " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_EXTN " +
//   			"  ) )bb " +
//   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
//   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
//   			"AND bb.LEAVE_TYPE_ID   ='"+leaveType+"'"
//;
//   			
   			try
   			{
//			PreparedStatement preparedStatement = connection.prepareStatement(sql);
////			preparedStatement.setInt(1, year);
////			preparedStatement.setInt(2, slno);				
//			resultSet = preparedStatement.executeQuery();
//			if(resultSet.next()){
//				DB_frm_date = resultSet.getString("FROM_DATE");	
//				DB_to_date=resultSet.getString("TO_DATE");	
//				
//			}
//			
//			Date DBfrm_date=cm.date_convertion(DB_frm_date);
//			Date DB_TO_date=cm.date_convertion(DB_to_date);
//			Date loc_fromDate=cm.date_convertion(fromDate);
//			Date loc_toDate=cm.date_convertion(toDate);
//			
//			
//			//String State="";
//			
//			//System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
//			if(DBfrm_date.after(loc_fromDate) || DBfrm_date.equals(loc_fromDate))
//			{
//				//State="ok";
//				if(DB_TO_date.equals(loc_toDate))
//				{
//				System.out.println("ok stat");
//				isValid=true;
//				}else
//				{
//					System.out.println("problem");
//					isValid=false;
//				}
//				
//			}
//			else
//			{
//				//State="prob";
//				//xml+="<state>prob</state>";
//				isValid=false;
//			}
//   			
//   			
////   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
////   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
////   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
////   			//int taken = Integer.parseInt(request.getParameter("taken"));
////   			String mcattach = request.getParameter("mcattach");
//   			
//   			//total +=taken;
//   			String previousExtenProcess = "";
//   			int change = -1;
//   			int count = 0;
   			xml = "";   			
   			
   			sql="DELETE " +
   			"FROM HRM_LEAVE_CANCELLATION " +
   			"WHERE CANCEL_REQ_ID  = '"+req_id+"' " +
   			"AND LEAVE_APPLN_YEAR = '"+year+"' " +
   			"AND LEAVE_APPLN_SLNO = '"+slno+"'";

//   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
//   			"SET CANCEL_REQ_DATE   = to_date('"+extensiondate+"','dd/mm/yyyy'), " +
//   			"  PARTIAL_FULL_CANCEL = '"+type_sele+"', " +
//   			"  CANCEL_FROM         = to_date('"+fromDate+"','dd/mm/yyyy'), " +
//   			"  CANCEL_TO           = to_date('"+toDate+"','dd/mm/yyyy'), " +
//   			"  NO_OF_DAYS_CANCEL   = '"+nodays+"', " +
//   			"  LEAVE_TYPE_ID       = '"+leaveType+"', " +
//   			"  REASON_FOR_CANCEL   = '"+remarks+"', " +
//   			"  UPDATED_BY_USER_ID  = '"+userid+"', " +
//   			"  UPDATED_DATE        = clock_timestamp(), " +
//   			"  PROCESS_FLOW_ID     = 'MD' " +
//   			"WHERE CANCEL_REQ_ID   = '"+req_id+"' " +
//   			"AND LEAVE_APPLN_YEAR  = '"+year+"' " +
//   			"AND LEAVE_APPLN_SLNO  = '"+slno+"' " ;
   			

   				
   				System.out.println(sql);
   				PreparedStatement psd = connection.prepareStatement(sql);

//   				if(isValid==true)
//   				{
   				psd.executeQuery();
   				xml+="<response>";
				
				xml+="<status>success</status>"
					+"<command>Delete</command>";
			
			xml+="</response>";
//   				}else
//   				{
//   					xml="<response>";
//   					
//   					xml+="<status>DATE_PROB</status>"
//   						+"<command>Update</command>";
//   					xml+="</response>";
//   				}

				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Delete</command></response>";
				e.printStackTrace();
			}			
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}else if(strCommand.equalsIgnoreCase("Cancel_Validate")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String remarks = request.getParameter("remarks");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			String extensiondate = request.getParameter("appldate");
   			String leaveType = request.getParameter("leaveType");
   			String fromDate = request.getParameter("daysFrom");
   			String toDate = request.getParameter("todate");
   			
   			String type_sele= request.getParameter("type_sele");
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int req_id = Integer.parseInt(request.getParameter("req_id"));
   			boolean isValid = false;
   			String DB_frm_date="";
   			String DB_to_date="";
//   			sql="SELECT to_char(MAX(FROM_DATE),'dd/mm/yyyy') as FROM_DATE, " +
//   			"  to_char(MAX(TO_DATE),'dd/mm/yyyy') as TO_DATE " +
//   			"FROM " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO " +
//   			"  FROM HRM_LEAVE_APPLN_MST " +
//   			"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
//   			"  AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
//   			"  AND process_flow_id   ='FR' " +
//   			"  )aa " +
//   			"LEFT OUTER JOIN ( " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_TRN " +
//   			"  ) " +
//   			"UNION " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_EXTN " +
//   			"  ) )bb " +
//   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
//   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
//   			"AND bb.LEAVE_TYPE_ID   ='"+leaveType+"'"
//;
//   			
   			try
   			{
//			PreparedStatement preparedStatement = connection.prepareStatement(sql);
////			preparedStatement.setInt(1, year);
////			preparedStatement.setInt(2, slno);				
//			resultSet = preparedStatement.executeQuery();
//			if(resultSet.next()){
//				DB_frm_date = resultSet.getString("FROM_DATE");	
//				DB_to_date=resultSet.getString("TO_DATE");	
//				
//			}
//			
//			Date DBfrm_date=cm.date_convertion(DB_frm_date);
//			Date DB_TO_date=cm.date_convertion(DB_to_date);
//			Date loc_fromDate=cm.date_convertion(fromDate);
//			Date loc_toDate=cm.date_convertion(toDate);
//			
//			
//			//String State="";
//			
//			//System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
//			if(DBfrm_date.after(loc_fromDate) || DBfrm_date.equals(loc_fromDate))
//			{
//				//State="ok";
//				if(DB_TO_date.equals(loc_toDate))
//				{
//				System.out.println("ok stat");
//				isValid=true;
//				}else
//				{
//					System.out.println("problem");
//					isValid=false;
//				}
//				
//			}
//			else
//			{
//				//State="prob";
//				//xml+="<state>prob</state>";
//				isValid=false;
//			}
//   			
//   			
////   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
////   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
////   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
////   			//int taken = Integer.parseInt(request.getParameter("taken"));
////   			String mcattach = request.getParameter("mcattach");
//   			
//   			//total +=taken;
//   			String previousExtenProcess = "";
//   			int change = -1;
//   			int count = 0;
   			xml = "";   			
   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
   			"SET PROCESS_FLOW_ID  ='FR', " +
   			"  UPDATED_BY_USER_ID ='"+userid+"', " +
   			"  UPDATED_DATE       =clock_timestamp() " +
   			"WHERE CANCEL_REQ_ID  = '"+req_id+"'" +
   			"AND LEAVE_APPLN_YEAR = '"+year+"' " +
   			"AND LEAVE_APPLN_SLNO = '"+slno+"'";

//   			sql="DELETE " +
//   			"FROM HRM_LEAVE_CANCELLATION " +
//   			"WHERE CANCEL_REQ_ID  = '"+req_id+"' " +
//   			"AND LEAVE_APPLN_YEAR = '"+year+"' " +
//   			"AND LEAVE_APPLN_SLNO = '"+slno+"'";

//   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
//   			"SET CANCEL_REQ_DATE   = to_date('"+extensiondate+"','dd/mm/yyyy'), " +
//   			"  PARTIAL_FULL_CANCEL = '"+type_sele+"', " +
//   			"  CANCEL_FROM         = to_date('"+fromDate+"','dd/mm/yyyy'), " +
//   			"  CANCEL_TO           = to_date('"+toDate+"','dd/mm/yyyy'), " +
//   			"  NO_OF_DAYS_CANCEL   = '"+nodays+"', " +
//   			"  LEAVE_TYPE_ID       = '"+leaveType+"', " +
//   			"  REASON_FOR_CANCEL   = '"+remarks+"', " +
//   			"  UPDATED_BY_USER_ID  = '"+userid+"', " +
//   			"  UPDATED_DATE        = clock_timestamp(), " +
//   			"  PROCESS_FLOW_ID     = 'MD' " +
//   			"WHERE CANCEL_REQ_ID   = '"+req_id+"' " +
//   			"AND LEAVE_APPLN_YEAR  = '"+year+"' " +
//   			"AND LEAVE_APPLN_SLNO  = '"+slno+"' " ;
   			

   				
   				System.out.println(sql);
   				PreparedStatement psd = connection.prepareStatement(sql);

//   				if(isValid==true)
//   				{
   				psd.executeQuery();
   				xml+="<response>";
				
				xml+="<status>success</status>"
					+"<command>Validate</command>";
			
			xml+="</response>";
//   				}else
//   				{
//   					xml="<response>";
//   					
//   					xml+="<status>DATE_PROB</status>"
//   						+"<command>Update</command>";
//   					xml+="</response>";
//   				}

				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Validate</command></response>";
				e.printStackTrace();
			}			
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}else if(strCommand.equalsIgnoreCase("Cancel_Approve")){
   			CommonModel common = new CommonModel();
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int employeeId = Integer.parseInt(request.getParameter("employId"));
   			String leaveReqId = request.getParameter("leaveReqId");
   			String remarks = request.getParameter("remarks");
   			String[] application = leaveReqId.split("/");
   			int year = Integer.parseInt(application[0]);
   			int slno = Integer.parseInt(application[1]);
   			int extensionSlno = 1;   			
   			String extensiondate = request.getParameter("appldate");
   			String leaveType = request.getParameter("leaveType");
   			String fromDate = request.getParameter("daysFrom");
   			String toDate = request.getParameter("todate");
   			
   			String type_sele= request.getParameter("type_sele");
   			int nodays = Integer.parseInt(request.getParameter("nodays"));
   			int req_id = Integer.parseInt(request.getParameter("req_id"));
   			boolean isValid = false;
   			String DB_frm_date="";
   			String DB_to_date="";
//   			sql="SELECT to_char(MAX(FROM_DATE),'dd/mm/yyyy') as FROM_DATE, " +
//   			"  to_char(MAX(TO_DATE),'dd/mm/yyyy') as TO_DATE " +
//   			"FROM " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO " +
//   			"  FROM HRM_LEAVE_APPLN_MST " +
//   			"  WHERE LEAVE_APPLN_YEAR='"+year+"' " +
//   			"  AND LEAVE_APPLN_SLNO  ='"+slno+"' " +
//   			"  AND process_flow_id   ='FR' " +
//   			"  )aa " +
//   			"LEFT OUTER JOIN ( " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_TRN " +
//   			"  ) " +
//   			"UNION " +
//   			"  (SELECT LEAVE_APPLN_YEAR, " +
//   			"    LEAVE_APPLN_SLNO, " +
//   			"    LEAVE_TYPE_ID, " +
//   			"    FROM_DATE, " +
//   			"    TO_DATE " +
//   			"  FROM HRM_LEAVE_APPLN_EXTN " +
//   			"  ) )bb " +
//   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
//   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
//   			"AND bb.LEAVE_TYPE_ID   ='"+leaveType+"'"
//;
//   			
   			try
   			{
//			PreparedStatement preparedStatement = connection.prepareStatement(sql);
////			preparedStatement.setInt(1, year);
////			preparedStatement.setInt(2, slno);				
//			resultSet = preparedStatement.executeQuery();
//			if(resultSet.next()){
//				DB_frm_date = resultSet.getString("FROM_DATE");	
//				DB_to_date=resultSet.getString("TO_DATE");	
//				
//			}
//			
//			Date DBfrm_date=cm.date_convertion(DB_frm_date);
//			Date DB_TO_date=cm.date_convertion(DB_to_date);
//			Date loc_fromDate=cm.date_convertion(fromDate);
//			Date loc_toDate=cm.date_convertion(toDate);
//			
//			
//			//String State="";
//			
//			//System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
//			if(DBfrm_date.after(loc_fromDate) || DBfrm_date.equals(loc_fromDate))
//			{
//				//State="ok";
//				if(DB_TO_date.equals(loc_toDate))
//				{
//				System.out.println("ok stat");
//				isValid=true;
//				}else
//				{
//					System.out.println("problem");
//					isValid=false;
//				}
//				
//			}
//			else
//			{
//				//State="prob";
//				//xml+="<state>prob</state>";
//				isValid=false;
//			}
//   			
//   			
////   			int sufixDays = Integer.parseInt(request.getParameter("sufixdays")); 
////   			int totalnodays = Integer.parseInt(request.getParameter("total_no_of_days"));
////   			//int first_total = Integer.parseInt(request.getParameter("first_total"));
////   			//int taken = Integer.parseInt(request.getParameter("taken"));
////   			String mcattach = request.getParameter("mcattach");
//   			
//   			//total +=taken;
//   			String previousExtenProcess = "";
//   			int change = -1;
//   			int count = 0;
   			xml = "";   			
   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
   			" SET PROCESS_FLOW_ID  ='FR',CANCEL_APPROVED='Y', " +
   			"  UPDATED_BY_USER_ID ='"+userid+"', " +
   			"  UPDATED_DATE       =clock_timestamp() " +
   			"WHERE CANCEL_REQ_ID  = '"+req_id+"'" +
   			"AND LEAVE_APPLN_YEAR = '"+year+"' " +
   			"AND LEAVE_APPLN_SLNO = '"+slno+"'";
   			
   			String condition="SELECT aa.LEAVE_APPLN_YEAR               AS LEAVE_APPLN_YEAR, " +
   			"  aa.LEAVE_APPLN_SLNO                    AS LEAVE_APPLN_SLNO, " +
   			"  coalesce(bb.LEAVE_TYPE_ID,'NO_ENTRY')       AS LEAVE_TYPE_ID_trn, " +
   			"  coalesce(cc.LEAVE_TYPE_ID,'NO_ENTRY')       AS LEAVE_TYPE_ID_extn, " +
   			"  cc.EXTENSION_SLNO                      AS EXTENSION_SLNO, " +
   			"  TO_CHAR(aa.new_from_date,'dd/mm/yyyy') AS new_from_date, " +
   			"  aa.NO_OF_DAYS_CANCEL                   AS NO_OF_DAYS_CANCEL, " +
   			"  bb.NO_OF_DAYS                          AS NO_OF_DAYS, " +
   			"  cc.NO_OF_DAYS_EXTN                     AS NO_OF_DAYS_EXTN " +
   			"FROM " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    CANCEL_FROM, " +
   			"    CANCEL_TO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    (CANCEL_FROM-1) AS new_from_date, " +
   			"    NO_OF_DAYS_CANCEL " +
   			"  FROM HRM_LEAVE_CANCELLATION " +
   			"  WHERE PROCESS_FLOW_ID='FR' " +
   			"  AND CANCEL_APPROVED  ='N' " +
   			"  AND LEAVE_APPLN_YEAR ='"+year+"' " +
   			"  AND LEAVE_APPLN_SLNO ='"+slno+"' " +
   			"  )aa " +
   			"LEFT OUTER JOIN " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    TO_DATE, " +
   			"    NO_OF_DAYS " +
   			"  FROM HRM_LEAVE_APPLN_TRN " +
   			"  WHERE PROCESS_FLOW_ID='FR' " +
   			"  )bb " +
   			"ON aa.LEAVE_APPLN_YEAR =bb.LEAVE_APPLN_YEAR " +
   			"AND bb.LEAVE_APPLN_SLNO=aa.LEAVE_APPLN_SLNO " +
   			"AND aa.LEAVE_TYPE_ID   =bb.LEAVE_TYPE_ID " +
   			"AND aa.CANCEL_TO       =bb.TO_DATE " +
   			"LEFT OUTER JOIN " +
   			"  (SELECT LEAVE_APPLN_YEAR, " +
   			"    LEAVE_APPLN_SLNO, " +
   			"    LEAVE_TYPE_ID, " +
   			"    TO_DATE, " +
   			"    EXTENSION_SLNO, " +
   			"    NO_OF_DAYS_EXTN " +
   			"  FROM HRM_LEAVE_APPLN_EXTN " +
   			"  )cc " +
   			"ON aa.LEAVE_APPLN_SLNO =cc.LEAVE_APPLN_SLNO " +
   			"AND aa.LEAVE_APPLN_YEAR=cc.LEAVE_APPLN_YEAR " +
   			"AND aa.LEAVE_TYPE_ID   =cc.LEAVE_TYPE_ID " +
   			"AND aa.CANCEL_TO       =cc.TO_DATE"

;
   			PreparedStatement preparedt = connection.prepareStatement(condition);
   			ResultSet set_cal = preparedt.executeQuery();
   			String where_is_trn="",where_is_extn="";
   			String new_date=null;
   			int Extn_sl_no=0;
   			int cancel_no_of_day=0,cancel_extn_no_of_days=0,cancel_trn=0;
   			
   			if(set_cal.next())
   			{
   				where_is_trn = set_cal.getString("LEAVE_TYPE_ID_trn");	
   				where_is_extn=set_cal.getString("LEAVE_TYPE_ID_extn");	
   				Extn_sl_no=set_cal.getInt("EXTENSION_SLNO");
   				new_date=set_cal.getString("new_from_date");
   				cancel_no_of_day=set_cal.getInt("NO_OF_DAYS_CANCEL");
   				cancel_extn_no_of_days=set_cal.getInt("NO_OF_DAYS_EXTN");
   				cancel_trn=set_cal.getInt("NO_OF_DAYS");
   			}
   			String exc_query=null;
   			//String delete_data=null;
   			
   				
   			if(where_is_extn.equalsIgnoreCase("NO_ENTRY"))
   			{
   				System.out.println("in trn process "+cancel_no_of_day+"=="+cancel_trn);
   				if(cancel_no_of_day==cancel_trn){
//   					exc_query="DELETE " +
//   	   				"FROM HRM_LEAVE_APPLN_TRN " +
//   	   				"WHERE LEAVE_APPLN_YEAR = '"+year+"' " +
//   	   				"AND LEAVE_APPLN_SLNO   = '"+slno+"' " +
//   	   				
//   	   				"AND LEAVE_TYPE_ID      ='"+leaveType+"' " +
//   	   				"AND FROM_DATE          = to_date('"+fromDate+"','dd/mm/yyyy') " +
//   	   				"AND TO_DATE            = to_date('"+toDate+"','dd/mm/yyyy') " +
//   	   				"AND NO_OF_DAYS    = '"+cancel_extn_no_of_days+"' " +
//   	   				"AND PROCESS_FLOW_ID    = 'FR'";
//
   	   			}else {
   				exc_query="UPDATE HRM_LEAVE_APPLN_TRN " +
   				"SET TO_DATE            =to_date('"+new_date+"','dd/mm/yyyy') , " +
   				"  UPDATED_BY_USER_ID   ='"+userid+"', " +
   				"  UPDATED_DATE         =clock_timestamp(),NO_OF_DAYS=("+cancel_trn+ "-"+nodays+")" +
   				"WHERE LEAVE_APPLN_YEAR = '"+year+"' " +
   				"AND LEAVE_APPLN_SLNO   = '"+slno+"' " +
   				"AND LEAVE_TYPE_ID      = '"+leaveType+"'";
   	   			}

   			}else
   			{
   				System.out.println("extn process "+cancel_no_of_day+"=="+cancel_extn_no_of_days);
   				if(cancel_no_of_day==cancel_extn_no_of_days){
//   					exc_query="DELETE " +
//   	   				"FROM HRM_LEAVE_APPLN_EXTN " +
//   	   				"WHERE LEAVE_APPLN_YEAR = '"+year+"' " +
//   	   				"AND LEAVE_APPLN_SLNO   = '"+slno+"' " +
//   	   				"AND EXTENSION_SLNO     = '"+Extn_sl_no+"' " +
//   	   				"AND LEAVE_TYPE_ID      ='"+leaveType+"' " +
//   	   				"AND FROM_DATE          = to_date('"+fromDate+"','dd/mm/yyyy') " +
//   	   				"AND TO_DATE            = to_date('"+toDate+"','dd/mm/yyyy') " +
//   	   				"AND NO_OF_DAYS_EXTN    = '"+cancel_extn_no_of_days+"' " +
//   	   				"AND PROCESS_FLOW_ID    = 'FR'";
//
   	   			}else {
   	   				
   	   			
   				exc_query="UPDATE HRM_LEAVE_APPLN_EXTN " +
   				"SET TO_DATE            =to_date('"+new_date+"','dd/mm/yyyy') , " +
   				"  UPDATED_BY_USER_ID   ='"+userid+"', " +
   				"  UPDATED_DATE         =clock_timestamp(),NO_OF_DAYS_EXTN=("+cancel_extn_no_of_days+ "-"+nodays+") " +
   				"WHERE LEAVE_APPLN_YEAR = '"+year+"' " +
   				"AND LEAVE_APPLN_SLNO   = '"+slno+"' " +
   				"AND LEAVE_TYPE_ID      = '"+leaveType+"' "+
   				"AND EXTENSION_SLNO     = '"+Extn_sl_no+"'";
   	   			}
   			}
   			
//   			sql="DELETE " +
//   			"FROM HRM_LEAVE_CANCELLATION " +
//   			"WHERE CANCEL_REQ_ID  = '"+req_id+"' " +
//   			"AND LEAVE_APPLN_YEAR = '"+year+"' " +
//   			"AND LEAVE_APPLN_SLNO = '"+slno+"'";

//   			sql="UPDATE HRM_LEAVE_CANCELLATION " +
//   			"SET CANCEL_REQ_DATE   = to_date('"+extensiondate+"','dd/mm/yyyy'), " +
//   			"  PARTIAL_FULL_CANCEL = '"+type_sele+"', " +
//   			"  CANCEL_FROM         = to_date('"+fromDate+"','dd/mm/yyyy'), " +
//   			"  CANCEL_TO           = to_date('"+toDate+"','dd/mm/yyyy'), " +
//   			"  NO_OF_DAYS_CANCEL   = '"+nodays+"', " +
//   			"  LEAVE_TYPE_ID       = '"+leaveType+"', " +
//   			"  REASON_FOR_CANCEL   = '"+remarks+"', " +
//   			"  UPDATED_BY_USER_ID  = '"+userid+"', " +
//   			"  UPDATED_DATE        = clock_timestamp(), " +
//   			"  PROCESS_FLOW_ID     = 'MD' " +
//   			"WHERE CANCEL_REQ_ID   = '"+req_id+"' " +
//   			"AND LEAVE_APPLN_YEAR  = '"+year+"' " +
//   			"AND LEAVE_APPLN_SLNO  = '"+slno+"' " ;
   			

   				
   				System.out.println(sql);
   				PreparedStatement psd = connection.prepareStatement(sql);

//   				if(isValid==true)
//   				{
   				psd.executeQuery();
   				System.out.println("exc_query  "+exc_query);
   				
   				if(exc_query!=null)
   				{
   					PreparedStatement pssssd = connection.prepareStatement(exc_query);
   				pssssd.executeQuery();
   				}
   				xml+="<response>";
				
				xml+="<status>success</status>"
					+"<command>Approve</command>";
			
			xml+="</response>";
//   				}else
//   				{
//   					xml="<response>";
//   					
//   					xml+="<status>DATE_PROB</status>"
//   						+"<command>Update</command>";
//   					xml+="</response>";
//   				}

				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status>"
					+"<command>Approve</command></response>";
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