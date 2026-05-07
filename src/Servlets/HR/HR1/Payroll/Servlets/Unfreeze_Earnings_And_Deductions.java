package Servlets.HR.HR1.Payroll.Servlets;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JasperPrint;
import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class Unfreeze_Earnings_And_Deductions
 */
public class Unfreeze_Earnings_And_Deductions extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Unfreeze_Earnings_And_Deductions() {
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

	 	try {
	 		ResultSet rs = null;
		 	Connection con = null;
		 	PreparedStatement ps = null;
		 	ResultSet results = null;
		 	String xml="";
		 	JasperPrint jasperPrint=null;
    	 	File reportFile=null;
    	 	int[] emp_id1=new int[300];
    	 	
	 		ResourceBundle rb = ResourceBundle
	 		
	 				.getBundle("Servlets.Security.servlets.Config");
	 		String ConnectionString = "";
	 		String strDriver = rb.getString("Config.DATA_BASE_DRIVER");
	 		String strdsn = rb.getString("Config.DSN");
	 		String strhostname = rb.getString("Config.HOST_NAME");
	 		String strportno = rb.getString("Config.PORT_NUMBER");
	 		String strsid = rb.getString("Config.SID");
	 		String strdbusername = rb.getString("Config.USER_NAME");
	 		String strdbpassword = rb.getString("Config.PASSWORD");
//
//	 		ConnectionString = strdsn.trim() + "@" + strhostname.trim()
//	 				+ ":" + strportno.trim() + ":" + strsid.trim();
	 		ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	 		Class.forName(strDriver.trim());

	 		con = DriverManager.getConnection(ConnectionString,
	 				strdbusername.trim(), strdbpassword.trim());
	 		HttpSession session1 = request.getSession(false);
		 	UserProfile empProfile = (UserProfile) session1
		 			.getAttribute("UserProfile");

		 	System.out.println("user id::" + empProfile.getEmployeeId());
		 	String command=request.getParameter("CmdAdd");
		 	String process=request.getParameter("process");
		 	int salary_year=Integer.parseInt(request.getParameter("syear"));
		 	int salary_month=Integer.parseInt(request.getParameter("smonth"));
		 	int process_id=Integer.parseInt(request.getParameter("pro_id"));
		 	
		 	xml=xml+"<response>";
		 	
		 	System.out.println("command : " + command);
		 	System.out.println("process : " + process);
		 	System.out.println("salary_year : " + salary_year);
		 	System.out.println("salary_month : " + salary_month);
		 	System.out.println("process_id : " + process_id);
		 	
		 	if(command.equalsIgnoreCase("Unfreeze"))
		 	{
		 		
		 		
		 		
		 	
		 		if(process.equalsIgnoreCase("ind"))
		 		{
		 			int employee_id=Integer.parseInt(request.getParameter("eid"));
		 			System.out.println("employee_id : " + employee_id);
		 			ps=null;
		 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_PAY set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
		 		ps.setString(1,"CR");
		 		ps.setInt(2,employee_id);
		 		ps.setInt(3,salary_year);
		 		ps.setInt(4,salary_month);
		 		int k=ps.executeUpdate();
		 		ps=null;
		 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_ALLOWANCES set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
		 		ps.setString(1,"CR");
		 		ps.setInt(2,employee_id);
		 		ps.setInt(3,salary_year);
		 		ps.setInt(4,salary_month);
		 		int k1=ps.executeUpdate();
		 		ps=null;
		 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_HRA_CCA set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
		 		ps.setString(1,"CR");
		 		ps.setInt(2,employee_id);
		 		ps.setInt(3,salary_year);
		 		ps.setInt(4,salary_month);
		 		int k2=ps.executeUpdate();
		 		ps=null;
		 		ps=con.prepareStatement("update HRM_PAY_EMP_BREAKUP_DETAILS set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
		 		ps.setString(1,"CR");
		 		ps.setInt(2,employee_id);
		 		ps.setInt(3,salary_year);
		 		ps.setInt(4,salary_month);
		 		int k3=ps.executeUpdate();
		 		ps=null;
		 		ps=con.prepareStatement("update HRM_PAY_EMP_RECOVERY_TRN set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
		 		ps.setString(1,"CR");
		 		ps.setInt(2,employee_id);
		 		ps.setInt(3,salary_year);
		 		ps.setInt(4,salary_month);
		 		int k4=ps.executeUpdate();
		 		response.sendRedirect("org/hrms/payroll/jsp/Hrm_pay_Unfreeze_details.jsp?office_id=0&msg=success");
		 		
		 		}
		 		else
		 		{
		 			
		 			ps=con.prepareStatement("select EMPLOYEE_ID from HRM_PAY_REG_BILL_PROC_INCLSN where PAY_PROCESS_ID=?");
		 			ps.setInt(1,process_id);
		 			rs=ps.executeQuery();
		 			int i=0;
		 			while(rs.next())
		 			{
		 				emp_id1[i]=rs.getInt("EMPLOYEE_ID");
		 				
		 				i++;
		 			}
		 			int m=0;
		 			for(int j=0;j<i;j++)
		 			{
			 			int employee_id=emp_id1[j];
			 			System.out.println("emp_id1 : " + employee_id);
			 			ps=null;
			 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_PAY set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
			 		ps.setString(1,"CR");
			 		ps.setInt(2,employee_id);
			 		ps.setInt(3,salary_year);
			 		ps.setInt(4,salary_month);
			 		int k=ps.executeUpdate();
			 		ps=null;
			 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_ALLOWANCES set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
			 		ps.setString(1,"CR");
			 		ps.setInt(2,employee_id);
			 		ps.setInt(3,salary_year);
			 		ps.setInt(4,salary_month);
			 		int k1=ps.executeUpdate();
			 		ps=null;
			 		ps=con.prepareStatement("update HRM_PAY_ELIGIBLE_HRA_CCA set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
			 		ps.setString(1,"CR");
			 		ps.setInt(2,employee_id);
			 		ps.setInt(3,salary_year);
			 		ps.setInt(4,salary_month);
			 		int k2=ps.executeUpdate();
			 		ps=null;
			 		ps=con.prepareStatement("update HRM_PAY_EMP_BREAKUP_DETAILS set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
			 		ps.setString(1,"CR");
			 		ps.setInt(2,employee_id);
			 		ps.setInt(3,salary_year);
			 		ps.setInt(4,salary_month);
			 		int k3=ps.executeUpdate();
			 		ps=null;
			 		ps=con.prepareStatement("update HRM_PAY_EMP_RECOVERY_TRN set PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=?");
			 		ps.setString(1,"CR");
			 		ps.setInt(2,employee_id);
			 		ps.setInt(3,salary_year);
			 		ps.setInt(4,salary_month);
			 		int k4=ps.executeUpdate();
			 		m++;
			 		}
		 			
		 			
		 			if(m>0)
			 		{
		 				response.sendRedirect("org/hrms/payroll/jsp/Hrm_pay_Unfreeze_details.jsp?office_id=0&msg=success");
			 		}
			 		else
			 		{
			 			response.sendRedirect("org/hrms/payroll/jsp/Hrm_pay_Unfreeze_details.jsp?office_id=0&msg=fail");
			 		}
		 		}
		 		
		 	}
		 	
		 	
		 
	 		
  	 	
  	 	       
	 	
	 	
	 	
	 
		 	
	 	}
	 	catch(Exception e)
	 	{
	 		response.sendRedirect("org/hrms/payroll/jsp/Hrm_pay_Unfreeze_details.jsp?office_id=0&msg=fail");
	 	}
	 	
	}
}

