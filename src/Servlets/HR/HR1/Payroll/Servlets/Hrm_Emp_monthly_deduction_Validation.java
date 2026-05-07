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
public class Hrm_Emp_monthly_deduction_Validation extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		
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
        String html="";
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
		
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
	
		
	try{
		
		//int emp_id=Integer.parseInt(request.getParameter("Employee_Id"));
		
		if(command.equalsIgnoreCase("View")){
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			int PAY_BILL_GROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_GROUP_ID"));
			int PAY_BILL_SUBGROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_SUBGROUP_ID"));
			int var=1,counter=0;
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=90% align=center >";
			html=html+"<tr><td class='table'>Existing Details</td></tr>";
			
			
			html=html+"<tr class='tdB'><td>SI. No</td><td>Employee Id</td><td>Employee Name</td><td>Designation</td><td>View</td></tr>";
			ps=con.prepareStatement("SELECT EMP_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION " 
					+"FROM " 
					+"  (SELECT DISTINCT(EMPLOYEE_ID) AS EMP_ID  " 
					+"  FROM HRM_PAY_EMP_RECOVERY_TRN " 
					+"  WHERE ACCOUNTING_UNIT_ID    =? " 
					+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
					+"  AND SALARY_YEAR             =? " 
					+"  AND SALARY_MONTH            =? " 
					+"  AND SALARY_PROCESS_ID       =? " 
					+"  AND PAY_BILL_GROUP_ID       =? " 
					+"  AND PAY_BILL_SUBGROUP_ID    =? " 
					+"  AND PROCESS_FLOW_ID<>'FR'"
					+"  ) ELE " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,EMPLOYEE_NAME,EMPLOYEE_INITIAL FROM HRM_MST_EMPLOYEES " 
					+"  )EMP " 
					+"ON ELE.EMP_ID=EMP.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " 
					+"  ) POST " 
					+"ON ELE.EMP_ID=POST.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " 
					+"  )DESG " 
					+"ON DESG.DESIGNATION_ID=POST.DESIGNATION_ID" );
		
		
		ps.setInt(1, ACCOUNTING_UNIT_ID);
		ps.setInt(2, ACCOUNTING_FOR_OFFICE_ID);
		ps.setInt(3, SALARY_YEAR);
		ps.setInt(4, SALARY_MONTH);
		ps.setInt(5, SALARY_PROCESS_ID);
		ps.setInt(6,PAY_BILL_GROUP_ID);
		ps.setInt(7,PAY_BILL_SUBGROUP_ID);
		
		result=ps.executeQuery();
		
		while(result.next())
		{
			count++;
			
		 html=html+"<tr class=table>"; 
		 html=html+"<td>"+count +"</td>";
		 html=html+"<td>"+result.getInt("EMP_ID")+" </td><td>"+result.getString("EMP_NAME")+ "</td> ";
		 html=html+"<td>"+result.getString("DESIGNATION") +"</td>";
		
		 html=html+"<td><center><input type=button id=view value='View Deductions' onclick='LoadData("+result.getInt("EMP_ID")+","+SALARY_YEAR+","+SALARY_MONTH+")'/></center></td></tr>";
		 
		}
		result.close();
		ps.close();
		html=html+"</table>";
		
		}
		else if(command.equalsIgnoreCase("Process"))
		{
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			int PAY_BILL_GROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_GROUP_ID"));
			int PAY_BILL_SUBGROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_SUBGROUP_ID"));
			int var=1,counter=0;
			html="<response><command>Process</command>";
		    ps=con.prepareStatement("SELECT EMP_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, PROCESS_FLOW_ID ," 
					+"  DESIGNATION " 
					+"FROM " 
					+"  (SELECT DISTINCT(EMPLOYEE_ID) AS EMP_ID,PROCESS_FLOW_ID  " 
					+"  FROM HRM_PAY_EMP_RECOVERY_TRN " 
					+"  WHERE ACCOUNTING_UNIT_ID    =? " 
					+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
					+"  AND SALARY_YEAR             =? " 
					+"  AND SALARY_MONTH            =? " 
					+"  AND SALARY_PROCESS_ID       =? " 
					+"  AND PAY_BILL_GROUP_ID       =? " 
					+"  AND PAY_BILL_SUBGROUP_ID    =? " 
					+"  ) ELE " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,EMPLOYEE_NAME,EMPLOYEE_INITIAL FROM HRM_MST_EMPLOYEES " 
					+"  )EMP " 
					+"ON ELE.EMP_ID=EMP.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " 
					+"  ) POST " 
					+"ON ELE.EMP_ID=POST.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " 
					+"  )DESG " 
					+"ON DESG.DESIGNATION_ID=POST.DESIGNATION_ID" );
		
		
		ps.setInt(1, ACCOUNTING_UNIT_ID);
		ps.setInt(2, ACCOUNTING_FOR_OFFICE_ID);
		ps.setInt(3, SALARY_YEAR);
		ps.setInt(4, SALARY_MONTH);
		ps.setInt(5, SALARY_PROCESS_ID);
		ps.setInt(6,PAY_BILL_GROUP_ID);
		ps.setInt(7,PAY_BILL_SUBGROUP_ID);
		
		result=ps.executeQuery();
		if(result.next())
		{
			html=html+"<processflow>"+result.getString("PROCESS_FLOW_ID")+"</processflow>";
		}
			
			html=html+"</response>";
			
		}
		
		
		else if(command.equalsIgnoreCase("Loadingdata"))
		{
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			System.out.println(salary_year+","+salary_month);
			int var=1,counter=0;
			int counting = 0;
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center>";
			html=html+"<tr><td class='table'>Existing Details</td></tr>";			
			html=html+"<tr class='tdB'><td>SI. No</td><td align='center'>Deduction</td><td align='center'>Amount</td></tr>";
			String sql="select count(*) as count from HRM_PAY_EMP_RECOVERY_TRN where EMPLOYEE_ID="+emp_id+" AND SALARY_YEAR="+salary_year+"  AND SALARY_MONTH="+salary_month;
			Statement stmt=con.createStatement();
			  ResultSet rst=stmt.executeQuery(sql);
			  if(rst.next())
				  counting=rst.getInt("count");
			
			System.out.println("Counting "+counting);
			ps=con.prepareStatement("SELECT EMPLOYEE_ID, " 
					+"  REC.PAY_ELEMENT_ID " 
					+"  ||'-' " 
					+"  ||PAY_ELEMENT_NAME AS PAY_ELEMENT, " 
					+" PAY_ELEMENT_VALUE AS  AMT_TOBE_RECOVD_DUR_MONTH, " 
					+"  TOTAL " 
					+"FROM " 
					+"  (SELECT EMPLOYEE_ID,SALARY_YEAR,SALARY_MONTH, " 
					+"    PAY_ELEMENT_ID, " 
					+"    PAY_ELEMENT_VALUE " 
					+"  FROM HRM_PAY_EMP_RECOVERY_TRN_VIEW " 
					+"  WHERE  " 
				
					+"   EMPLOYEE_ID             =? " 
					+"   AND SALARY_YEAR         =?"
					+"   AND SALARY_MONTH        =?"
					+"  )REC " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " 
					+"  )ELE " 
					+"ON REC.PAY_ELEMENT_ID=ELE.PAY_ELEMENT_ID " 
					+"JOIN " 
					+"  (SELECT EMPLOYEE_ID,SALARY_YEAR,SALARY_MONTH, " 
					+"    SUM(PAY_ELEMENT_VALUE)AS TOTAL " 
					+"  FROM HRM_PAY_EMP_RECOVERY_TRN_VIEW " 
					+"  GROUP BY EMPLOYEE_ID,SALARY_YEAR,SALARY_MONTH " 
					+"  ) SUM " 
					+"ON SUM.EMPLOYEE_ID=REC.EMPLOYEE_ID AND SUM.SALARY_YEAR=REC.SALARY_YEAR AND SUM.SALARY_MONTH=REC.SALARY_MONTH " );
			
			ps.setInt(1, emp_id);
			ps.setInt(2, salary_year);
			ps.setInt(3,salary_month);
			
			result=ps.executeQuery();
			while(result.next())
			{
				count++;
			 html=html+"<tr class=table>"; 
			 html=html+"<td>"+count +"</td>";
			 html=html+"<td>"+result.getString("PAY_ELEMENT")+" </td><td align='right'>"+result.getInt("AMT_TOBE_RECOVD_DUR_MONTH")+ "&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td></tr> ";
				System.out.println("Count "+count);
			 if(counting==count)
				 html=html+" <tr class=tdH><td colspan=2 align='right'>Total :</td><td align='right'>"+result.getInt("TOTAL")+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td></tr>";
			}
			
			 result.close();
				ps.close();
				html=html+"</table>";
		}
		else if(command.equalsIgnoreCase("ValidateRecord"))
		{
			html="";
			System.out.println("Record Validating Process");
			html="<response>";
			html=html+"<command>ValidateRecord</command>";
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			int PAY_BILL_GROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_GROUP_ID"));
			int PAY_BILL_SUBGROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_SUBGROUP_ID"));
			System.out.println("test2");
			try
			{
				PreparedStatement pts=null;
				
				 pts=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " 
						+" SET PROCESS_FLOW_ID        ='FR' " 
						+" WHERE ACCOUNTING_UNIT_ID    =? " 
						+" AND ACCOUNTING_FOR_OFFICE_ID=? " 
						+" AND SALARY_YEAR             =? " 
						+" AND SALARY_MONTH            =? " 
						+" AND SALARY_PROCESS_ID       =? " 
						+" AND PAY_BILL_GROUP_ID       =? " 
						+" AND PAY_BILL_SUBGROUP_ID    =?");
				pts.setInt(1,ACCOUNTING_UNIT_ID);
				pts.setInt(2, ACCOUNTING_FOR_OFFICE_ID);
				pts.setInt(3,SALARY_YEAR);
				pts.setInt(4, SALARY_MONTH);
				pts.setInt(5, SALARY_PROCESS_ID);
				pts.setInt(6, PAY_BILL_GROUP_ID);
				pts.setInt(7, PAY_BILL_SUBGROUP_ID);
				pts.executeUpdate();
				System.out.println("Test4");
              
				html=html+"<flag>success</flag>";
			}
			catch(Exception e)
			{
				html=html+"<flag>failure</flag>";	
			}
			//ps.close();
			html=html+"</response>";
		}
		
		out.print(html);
		System.out.println("Html  "+html);
	   }
	catch(Exception e){
		
		System.out.println("ERROR : "+e);
		
	}
		out.close();
}
}
