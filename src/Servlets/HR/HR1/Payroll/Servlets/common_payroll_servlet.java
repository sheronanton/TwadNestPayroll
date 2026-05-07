package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class common_payroll_servlet
 */
public class common_payroll_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con = null;
	ResultSet result = null;
	ResultSet rs = null;
	PreparedStatement ps = null;
	PreparedStatement ps1 = null;
	String xml="";
	String command="";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public common_payroll_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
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
		xml="";
xml="<response>";
System.out.println("Hello");
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		command=request.getParameter("command");
		System.out.println(command);
		if(command.equalsIgnoreCase("getEmployeeDetails"))
		{
			xml=xml+"<command>getEmployee</command>";
			int empid=Integer.parseInt(request.getParameter("employee_id"));
			int offid=Integer.parseInt(request.getParameter("office_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String sql="SELECT MST.PAY_BILL_GROUP_ID AS PAY_BILL_GROUP_ID, " +
			"  MST.PAY_BILL_SUB_GROUP_ID  AS PAY_BILL_SUB_GROUP_ID, " +
			"  PROC.PAY_PROCESS_ID        AS PAY_PROCESS_ID, " +
			"  PAY_PROCESS_DESC, " +
			"  PAY_PROCESS_STATUS_ID, " +
			"  EMPNAME, " +
			"  DESIGNATION, " +
			"  PAY_BILL_GROUP_DESC, " +
			"  PAY_BILL_SUB_GROUP_DESC " +
			"FROM " +
			"  (SELECT ACCOUNTING_FOR_OFFICE_ID, " +
			"    PAY_PROCESS_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_SUB_GROUP_ID, " +
			"    EMPLOYEE_ID " +
			"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
			"  WHERE EMPLOYEE_ID           ="+empid+" " +
			"  AND ACCOUNTING_FOR_OFFICE_ID="+offid+"  " +
			"  AND PAY_PROCESS_YEAR        ="+syear+"  " +
			"  AND PAY_PROCESS_MONTH       ="+smonth+"  " +
		
			"  )MST " +
			"JOIN " +
			"  (SELECT ACCOUNTING_FOR_OFFICE_ID,PAY_PROCESS_ID, " +
			"    PAY_PROCESS_DESC, " +
			"    PAY_PROCESS_STATUS_ID " +
			"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
			"  WHERE BILL_TYPE_ID='REG' " +
			"  )PROC " +
			"ON PROC.PAY_PROCESS_ID=MST.PAY_PROCESS_ID AND PROC.ACCOUNTING_FOR_OFFICE_ID=MST.ACCOUNTING_FOR_OFFICE_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT EMPLOYEE_ID, " +
			"    EMPLOYEE_NAME " +
			"    || ' . ' " +
			"    || EMPLOYEE_INITIAL AS EMPNAME, " +
			"    DESIGNATION " +
			"  FROM VIEW_EMPLOYEE2 " +
			"  )EMP " +
			"ON EMP.EMPLOYEE_ID=MST.EMPLOYEE_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT OFFICE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_GROUP_DESC " +
			"  FROM HRM_PAY_BILL_GROUP_MST " +
			"  )GRP " +
			"ON GRP.PAY_BILL_GROUP_ID=MST.PAY_BILL_GROUP_ID " +
			"AND GRP.OFFICE_ID       =MST.ACCOUNTING_FOR_OFFICE_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT OFFICE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_SUBGROUP_ID, " +
			"    PAY_BILL_SUB_GROUP_DESC " +
			"  FROM HRM_PAY_BILL_SUBGROUP_MST " +
			"  )SUB " +
			"ON SUB.PAY_BILL_GROUP_ID    =MST.PAY_BILL_GROUP_ID " +
			"AND SUB.OFFICE_ID           =MST.ACCOUNTING_FOR_OFFICE_ID " +
			"AND SUB.PAY_BILL_SUBGROUP_ID=MST.PAY_BILL_SUB_GROUP_ID" ;
			
			try
			{
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				xml=xml+"<EMPNAME>"+rs.getString("EMPNAME")+"</EMPNAME>";
				xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"<PAY_BILL_GROUP_ID>"+rs.getString("PAY_BILL_GROUP_ID")+"</PAY_BILL_GROUP_ID>";
				xml=xml+"<PAY_BILL_SUB_GROUP_ID>"+rs.getString("PAY_BILL_SUB_GROUP_ID")+"</PAY_BILL_SUB_GROUP_ID>";
				xml=xml+"<PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
				xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
				xml=xml+"<PAY_PROCESS_STATUS_ID>"+rs.getInt("PAY_PROCESS_STATUS_ID")+"</PAY_PROCESS_STATUS_ID>";
				xml=xml+"<PAY_BILL_GROUP_DESC>"+rs.getString("PAY_BILL_GROUP_DESC")+"</PAY_BILL_GROUP_DESC>";
				xml=xml+"<PAY_BILL_SUB_GROUP_DESC>"+rs.getString("PAY_BILL_SUB_GROUP_DESC")+"</PAY_BILL_SUB_GROUP_DESC>";
				cnt++;
				String sql1="SELECT REP_PERD_BREAKUP_SLNO, " +
				"  SALARY_YEAR, " +
				"  SALARY_MONTH, " +
				"  OFFICE_NAME, " +
				"  FROM_DATE, " +
				"  TO_DATE, " +
				"  NO_OF_DAYS " +
				"FROM " +
				"  (SELECT REP_PERD_BREAKUP_SLNO, " +
				"    SALARY_YEAR, " +
				"    SALARY_MONTH, " +
				"    ASSOCIATED_OFFICE_ID, " +
				"    TO_CHAR(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, " +
				"    TO_CHAR(TO_DATE,'dd/mm/yyyy')   AS TO_DATE, " +
				"    NO_OF_DAYS " +
				"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
				"  WHERE EMPLOYEE_ID="+empid+"  " +
				"  AND SALARY_YEAR  ="+syear+"  " +
				"  AND SALARY_MONTH ="+smonth+"  " +
				"  )MST " +
				"LEFT OUTER JOIN " +
				"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " +
				"  )OFFICE " +
				"ON OFFICE.OFFICE_ID=MST.ASSOCIATED_OFFICE_ID";
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				if(rs.next())
				{
					xml=xml+"<count><REP_PERD_BREAKUP_SLNO>"+rs.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
					xml=xml+"<OFFICE_NAME>"+rs.getString("OFFICE_NAME")+"</OFFICE_NAME>";
					xml=xml+"<FROM_DATE>"+rs.getString("FROM_DATE")+"</FROM_DATE>";
					xml=xml+"<TO_DATE>"+rs.getString("TO_DATE")+"</TO_DATE>";
					xml=xml+"<NO_OF_DAYS>"+rs.getInt("NO_OF_DAYS")+"</NO_OF_DAYS></count>";
					
					
				}
			}
			
			
			
			
			
			}
			catch(Exception e)
			{
				System.out.println("ERROR  : "+e);
			}
		}
		
		
		
		if(cnt>0)
			xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>failure</flag>";
		
		
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
		
		
		}
		
	}


