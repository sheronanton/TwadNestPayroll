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
public class Hrm_Emp_monthly_earnings_Validation extends HttpServlet {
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
			html="";
			System.out.println("Record Validating Process");
			html="<response>";
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int var=1,counter=0;
		
			html=html+"<command>Existing</command>";
			
			
		
			ps=con.prepareStatement("SELECT EMP_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION ,PROCESS_FLOW_ID  " 
					+"FROM " 
					+"  (SELECT EMP_ID ,PROCESS_FLOW_ID " 
					+"  FROM ( " 
					+"    (SELECT DISTINCT(EMPLOYEE_ID) AS EMP_ID ,PROCESS_FLOW_ID  " 
					+"    FROM HRM_PAY_ELIGIBLE_PAY " 
					+"    WHERE SALARY_YEAR =? " 
					+"    AND SALARY_MONTH  =? " 
					+"    )ALLOWA " 
					+"  JOIN " 
					+"    (SELECT EMPLOYEE_ID " 
					+"    FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
					+"    WHERE PAY_BILL_GROUP_ID =? " 
					+"    AND PAY_BILL_SUBGROUP_ID=? " 
					+"    AND ACCOUNTING_FOR_OFFICE_ID=? "
					+"    )BILL " 
					+"  ON ALLOWA.EMP_ID=BILL.EMPLOYEE_ID) " 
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
					+"ON DESG.DESIGNATION_ID=POST.DESIGNATION_ID"  );
		
		
	
		ps.setInt(1, SALARY_YEAR);
		ps.setInt(2, SALARY_MONTH);
		ps.setString(3,PAY_BILL_GROUP_ID);
		ps.setString(4,PAY_BILL_SUBGROUP_ID);
		ps.setInt(5,OFFICE_ID);
		
		result=ps.executeQuery();
		
		while(result.next())
		{
			count++;
			
		 html=html+"<count>";
	     html=html+"<SINO>"+count+"</SINO>";
		 html=html+"<EMP_ID>"+result.getInt("EMP_ID")+" </EMP_ID><EMP_NAME>"+result.getString("EMP_NAME")+ "</EMP_NAME> ";
		 html=html+"<DESIG>"+result.getString("DESIGNATION") +"</DESIG>";
		 html=html+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
		 html=html+"</count>";
		 
		}
		html=html+"<flag>success</flag>";
		result.close();
		ps.close();
		html=html+"</response>";
		
		}
		else if(command.equalsIgnoreCase("ValidateData"))
		{
			html="";
			System.out.println("Record Validating Process");
			html="<response>";
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			int PAY_BILL_GROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_GROUP_ID"));
			int PAY_BILL_SUBGROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_SUBGROUP_ID"));
			int var=1,counter=0;
		
			html=html+"<command>Existing</command>";
			
			
			
		}
		else if(command.equalsIgnoreCase("Loadingdata"))
		{
			System.out.println("comamnd"+command);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			
			int var=1,counter=0;
			int counting = 0;
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center>";
			html=html+"<tr><td class='table'>Existing Details</td></tr>";			
			html=html+"<tr class='tdB'><td>SI. No</td><td align='center'>Earnings Breakup </td></tr>";
			String sql="select count(*) as count from HRM_PAY_ELIGIBLE_ALLOWANCES where EMPLOYEE_ID="+emp_id +"  AND SALARY_YEAR= "+salary_year+" AND SALARY_MONTH="+salary_month;
			System.out.println(sql);
			Statement stmt=con.createStatement();
			  ResultSet rst=stmt.executeQuery(sql);
			  if(rst.next())
				  counting=rst.getInt("count");
			  String sql2="SELECT DISTINCT ATTENDANCE_BREAKUP_SLNO " +
				"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
				"WHERE EMPLOYEE_ID= " +emp_id+
				"AND SALARY_YEAR  =  " +salary_year+
				"AND SALARY_MONTH = " +salary_month+
				"UNION " +
				"SELECT DISTINCT ATTENDANCE_BREAKUP_SLNO " +
				"FROM HRM_PAY_ELIGIBLE_PAY " +
				"WHERE EMPLOYEE_ID= " +emp_id+
				"AND SALARY_YEAR  = " +salary_year+
				"AND SALARY_MONTH = " +salary_month+
				"ORDER BY ATTENDANCE_BREAKUP_SLNO";Statement stm=con.createStatement();
			
			System.out.println("sql "+sql2);
			
			result=stm.executeQuery(sql2);
			while(result.next())
			{
				count++;
			 html=html+"<tr class=table>"; 
			 html=html+"<td>"+count +"</td>";
			 html=html+"<td><a href='#'  class='text-links' onclick='LoadingBreakupDetails("+result.getInt("ATTENDANCE_BREAKUP_SLNO")+","+emp_id+");' > Breakup - "+result.getInt("ATTENDANCE_BREAKUP_SLNO")+" </a></td></tr> ";
		
			}
			
			
				html=html+"</table>";
		}
		
		else if(command.equalsIgnoreCase("LoadingView"))
		{
			System.out.println("comamnd"+command);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			int breakupno=Integer.parseInt(request.getParameter("breakupno"));
			
			int var=1,counter=0;
			int counting = 0;
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center>";
			html=html+"<tr><td class='table'>Existing Details</td></tr>";			
			html=html+"<tr class='tdB'><td>SI. No</td><td align='center'>Earnings Breakup </td></tr>";
			String sql="select count(*) as count from HRM_PAY_ELIGIBLE_ALLOWANCES where EMPLOYEE_ID="+emp_id +"  AND SALARY_YEAR= "+salary_year+" AND SALARY_MONTH="+salary_month;
			System.out.println(sql);
			Statement stmt=con.createStatement();
			  ResultSet rst=stmt.executeQuery(sql);
			  if(rst.next())
				  counting=rst.getInt("count");
			  
			String sql2="SELECT DISTINCT ATTENDANCE_BREAKUP_SLNO " +
			"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
			"WHERE EMPLOYEE_ID= " +emp_id+
			"AND SALARY_YEAR  =  " +salary_year+
			"AND SALARY_MONTH = " +salary_month+
			"UNION " +
			"SELECT DISTINCT ATTENDANCE_BREAKUP_SLNO " +
			"FROM HRM_PAY_ELIGIBLE_PAY " +
			"WHERE EMPLOYEE_ID= " +emp_id+
			"AND SALARY_YEAR  = " +salary_year+
			"AND SALARY_MONTH = " +salary_month+
			"ORDER BY ATTENDANCE_BREAKUP_SLNO";
			Statement stm=con.createStatement();
			
			System.out.println("sql "+sql2);
			
			result=stm.executeQuery(sql2);
			while(result.next())
			{
				count++;
			 html=html+"<tr class=table>"; 
			 html=html+"<td>"+count +"</td>";
			 html=html+"<td><a href='http://www.google.com'  class='text-links'  > Breakup - "+result.getInt("ATTENDANCE_BREAKUP_SLNO")+" </a></td></tr> ";
		
			}
			
			
				html=html+"</table>";
		}
		else if(command.equalsIgnoreCase("LoadingBasicHRA"))
		{
			count=0;
			System.out.println("comamnd"+command);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			int breakupno=Integer.parseInt(request.getParameter("breakupno"));
			html="<response>";
			Statement stmt=con.createStatement();
			String sql ="SELECT PAYBAND, " 
			+"  GRADEPAY, " 
			+"  ELIGIBLE_HRA_CLASS_CODE, " 
			+"  ELIGIBLE_CCA_CLASS_CODE " 
			+"FROM " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    PAY_BAND_CODE " 
			+"    ||'   -' " 
			+"    ||PAY_BAND AS PAYBAND, " 
			+"    GRADEPAY " 
			+"  FROM HRM_PAY_EMP_BASICPAY_VIEW " 
			+"  WHERE employee_id=  " +emp_id
			+"  ) PAY " 
			+"LEFT OUTER JOIN " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    ELIGIBLE_HRA_CLASS_CODE " 
			+"    ||' - ' " 
			+"    || B.CLASS_DESC AS ELIGIBLE_HRA_CLASS_CODE, " 
			+"    ELIGIBLE_CCA_CLASS_CODE " 
			+"    ||' - ' " 
			+"    || C.CLASS_DESC AS ELIGIBLE_CCA_CLASS_CODE " 
			+"  FROM " 
			+"    (SELECT EMPLOYEE_ID, " 
			+"      ELIGIBLE_HRA_CLASS_CODE, " 
			+"      ELIGIBLE_CCA_CLASS_CODE " 
			+"    FROM HRM_PAY_ELIGIBLE_HRA_CCA " 
			+"    WHERE EMPLOYEE_ID          = "+emp_id 
			+"    AND SALARY_YEAR            = "+salary_year 
			+"    AND SALARY_MONTH           =  "+salary_month 
			+"    AND ATTENDANCE_BREAKUP_SLNO=  "+breakupno 
			+"    )A " 
			+"  JOIN " 
			+"    ( SELECT CLASS_CODE,CLASS_DESC FROM HRM_PAY_RANGE_COLUMNS_MST " 
			+"    )B " 
			+"  ON B.CLASS_CODE=A. ELIGIBLE_HRA_CLASS_CODE " 
			+"  JOIN " 
			+"    ( SELECT CLASS_CODE,CLASS_DESC FROM HRM_PAY_RANGE_COLUMNS_MST " 
			+"    )C " 
			+"  ON C.CLASS_CODE         =A. ELIGIBLE_CCA_CLASS_CODE " 
			+"  ) HRA ON PAY.EMPLOYEE_ID=HRA.EMPLOYEE_ID";
		 result=stmt.executeQuery(sql);
			while(result.next())
			{
				html=html+"<payband>"+result.getString("PAYBAND")+"</payband>";
				html=html+"<gradepay>"+result.getInt("GRADEPAY")+"</gradepay>";
				html=html+"<hra>"+result.getString("ELIGIBLE_HRA_CLASS_CODE")+"</hra>";
				html=html+"<cca>"+result.getString("ELIGIBLE_CCA_CLASS_CODE")+"</cca>";
			}
			html=html+"<flag>success</flag></response>";
			
		}
		else if(command.equalsIgnoreCase("LoadingEarnings"))
		{
			try
			{
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			int breakupno=Integer.parseInt(request.getParameter("breakupno"));
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center style='border-collapse: collapse'>";
			html=html+"<tr><td class='table'colspan='3' align='center' ><strong><font color='#FF00FF'>Earnings Details</strong></td></tr>";			
			Statement stm1=con.createStatement();
			String sql2="SELECT to_char(FROM_DATE,'dd/mm/yyyy') " 
			+"  || ' - ' " 
			+"  || to_char(TO_DATE,'dd/mm/yyyy') AS PERIOD, " 
			+"  NO_OF_DAYS " 
			+"FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
			+"WHERE EMPLOYEE_ID        = "+emp_id 
			+"AND SALARY_YEAR          = "+salary_year 
			+"AND SALARY_MONTH         = "+salary_month 
			+"AND REP_PERD_BREAKUP_SLNO= "+breakupno;
			
			ResultSet rst1=stm1.executeQuery(sql2);
			while (rst1.next())
	html=html+"<tr bgcolor='#808080' ><td><font color='#00FF00'>Earnings Breakup -"+breakupno+"</td><td align='center'><font color='#00FF00'>Period -  "+rst1.getString("PERIOD")+" </td><td><font color='#00FF00'> No. Of Days - "+rst1.getInt("NO_OF_DAYS")+"</td></tr>";	
			
			
			html=html+"</table>";
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center style='border-collapse: collapse'>";
			html=html+"<tr class='tdB'><td align='center'>SI. No</td><td align='center'>Earnings </td><td align='center'>Amount</td></tr>";
			html=html+"<tr><td colspan='3'> <div align='left' > <strong><font color='#800080'>&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp Eligible Pay</strong></div></td></tr>";
			
			
			Statement stmt=con.createStatement();
			
			
			
			String sql="SELECT REP_PERD_BREAKUP_SLNO, " 
			+"  PAYNAME, " 
			+"  PAY.PAY_ELEMENT_VALUE AS PAYVALUE, " 
			+"  FROM_DATE " 
			+"  ||' - ' " 
			+"  ||TO_DATE AS PERIOD, " 
			+"  NO_OF_DAYS " 
			+"FROM " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO, " 
			+"    C.PAY_ELEMENT_ID " 
			+"    || '-' " 
			+"    || PAY_ELEMENT_NAME AS PAYNAME, " 
			+"    PAY_ELEMENT_VALUE " 
			+"  FROM " 
			+"    (SELECT EMPLOYEE_ID, " 
			+"      SALARY_YEAR, " 
			+"      SALARY_MONTH, " 
			+"      ATTENDANCE_BREAKUP_SLNO, " 
			+"      PAY_ELEMENT_ID, " 
			+"      PAY_ELEMENT_VALUE, " 
			+"      UPDATED_BY_USER_ID, " 
			+"      UPDATED_DATE, " 
			+"      PROCESS_FLOW_ID " 
			+"    FROM HRM_PAY_ELIGIBLE_PAY " 
			+"    WHERE EMPLOYEE_ID          = " +emp_id
			+"    AND SALARY_YEAR            = " +salary_year 
			+"    AND SALARY_MONTH           = " +salary_month 
			+"    AND ATTENDANCE_BREAKUP_SLNO= " +breakupno
			+"    )C " 
			+"  JOIN " 
			+"    ( SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " 
			+"    )D " 
			+"  ON C.PAY_ELEMENT_ID=D.PAY_ELEMENT_ID " 
			+"  )PAY " 
			+"JOIN " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    REP_PERD_BREAKUP_SLNO, " 
			+"    FROM_DATE, " 
			+"    TO_DATE, " 
			+"    NO_OF_DAYS, " 
			+"    ASSOCIATED_OFFICE_ID, " 
			+"    ACCOUNTING_UNIT_ID, " 
			+"    DESIGNATION_ID, " 
			+"    PROCESS_FLOW_ID, " 
			+"    IS_TRANSIT_PERIOD, " 
			+"    REF_SLNO, " 
			+"    EMP_STATUS_ID " 
			+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
			+"  )BREAK " 
			+"ON BREAK.EMPLOYEE_ID           =PAY.EMPLOYEE_ID " 
			+"AND PAY.SALARY_YEAR            =BREAK.SALARY_YEAR " 
			+"AND PAY.SALARY_MONTH           =BREAK.SALARY_MONTH " 
			+"AND PAY.ATTENDANCE_BREAKUP_SLNO=BREAK.REP_PERD_BREAKUP_SLNO";
			 result=stmt.executeQuery(sql);
			
			 while(result.next())
			 {
					count++;
					 html=html+"<tr class=table>"; 
					 html=html+"<td align='center'>"+count +"</td>";
					 html=html+"<td>"+result.getString("PAYNAME")+"</td><td align='right'>"+result.getString("PAYVALUE")+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td></tr> ";
				
			 }
			
			 Statement stmt2=con.createStatement();
			 html=html+"<tr><td colspan='3'> <div align='left'> <strong><font color='#800080'>&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp Eligible Allowances</strong></div></td></tr>";
			 String sql3="SELECT A.PAY_ELEMENT_ID " 
			 +"  || '-' " 
			 +"  || PAY_ELEMENT_NAME AS ALLOWPAY, " 
			 +"  PAY_ELEMENT_VALUE " 
			 +"FROM " 
			 +"  (SELECT EMPLOYEE_ID, " 
			 +"    SALARY_YEAR, " 
			 +"    SALARY_MONTH, " 
			 +"    ATTENDANCE_BREAKUP_SLNO, " 
			 +"    PAY_ELEMENT_ID, " 
			 +"    PAY_ELEMENT_VALUE, " 
			 +"    UPDATED_BY_USER_ID, " 
			 +"    UPDATED_DATE, " 
			 +"    PROCESS_FLOW_ID, " 
			 +"    REMARKS " 
			 +"  FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
			 +"  WHERE EMPLOYEE_ID          = " +emp_id
			 +"  AND SALARY_YEAR            = " +salary_year 
			 +"  AND SALARY_MONTH           = " +salary_month 
			 +"  AND ATTENDANCE_BREAKUP_SLNO= " +breakupno
			 +"  ) A " 
			 +"JOIN " 
			 +"  ( SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " 
			 +"  )B " 
			 +"ON A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID";
			 
			ResultSet result1=stmt.executeQuery(sql3);
			while(result1.next())
			{
				count++;
				 html=html+"<tr class=table>"; 
				 html=html+"<td align='center'>"+count +"</td>";
				 html=html+"<td>"+result1.getString("ALLOWPAY")+"</td><td align='right'>"+result1.getString("PAY_ELEMENT_VALUE")+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td></tr> ";
			
			}
			Statement stm4=con.createStatement();
			String sql4="SELECT SUM(PAY) AS TOT " 
			+"FROM " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO, " 
			+"    SUM( PAY_ELEMENT_VALUE) AS PAY " 
			+"  FROM HRM_PAY_ELIGIBLE_PAY " 
			+"  WHERE EMPLOYEE_ID          =  " +emp_id
			+"  AND SALARY_YEAR            =  " +salary_year
			
			+"  AND SALARY_MONTH           =  " +salary_month
			+"  AND ATTENDANCE_BREAKUP_SLNO=  " +breakupno
			+"  GROUP BY EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO " 
			+"  UNION " 
			+"  SELECT EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO, " 
			+"    SUM(PAY_ELEMENT_VALUE) AS PAY " 
			+"  FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
			+"  WHERE EMPLOYEE_ID          =  " +emp_id
			+"  AND SALARY_YEAR            =  " +salary_year
			+"  AND SALARY_MONTH           =  " +salary_month
			+"  AND ATTENDANCE_BREAKUP_SLNO=  " +breakupno
			+"  GROUP BY EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO " 
			+"  )" ;
			
			ResultSet result2=stm4.executeQuery(sql4);
			while(result2.next())
			{
				 html=html+"<tr  bgcolor='#00FFFF'>"; 
				
				 html=html+"<td colspan='2' align='right'>TOTAL  :</td><td align='right'>"+result2.getInt("TOT")+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td></tr> ";
			
			}
			
			
			
			html=html+"</table>";
			}
			catch(Exception e)
			{
				System.out.println("exception "+e);
			}
			 
			 
			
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
