package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Surrender_Process_loadDetails
 */
public class Surrender_Process_loadDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	//private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null;
	Connection con = null;
	String xml = "";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Surrender_Process_loadDetails() {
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
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}
		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");
		String update_user=(String)session.getAttribute("UserId");
		System.out.println("user is=>"+update_user);
		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println("sql is======>"+e1);
		}
		if(command.equalsIgnoreCase("LoadProcessId"))
		{
			System.out.println("inside Load Process id");
			int i=0;
			try
			{
				xml="<response><command>LoadProcessId</command>";
				int office_id=Integer.parseInt(request.getParameter("txtOffId"));
				int acct_unitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				String syear=request.getParameter("syear");
				String smonth=request.getParameter("smonth");
				
				String sql="SELECT pay_process_id, " 
			 +"  pay_process_desc, " 
			 +"  pay_process_id " 
			 +"  ||'-' " 
			 +"  ||pay_process_desc  as description " 
			 +"FROM hrm_pay_reg_bill_process_mst " 
			 +"WHERE accounting_unit_id    = "+acct_unitid 
			 +"AND accounting_for_office_id= "+office_id 
			 +"AND pay_process_year        = "+syear 
			 +"AND pay_process_month       = "+smonth 
			 +"AND pay_process_status_id!  =7 " 
			 +"AND supplement_type_id      =2" +
			 "ORDER BY pay_process_id ";
				
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				while(rs.next())
				{
					xml=xml+"<count><pay_process_id>"+rs.getInt("pay_process_id")+"</pay_process_id>";
					xml=xml+"<pay_process_desc>"+rs.getString("pay_process_desc")+"</pay_process_desc>";
					xml=xml+"<description>"+rs.getString("description")+"</description></count>";
					i++;
				}
				
				if(i>0)
					xml=xml+"<flag>success</flag></response>";
				else
					xml=xml+"<flag>noprocessid</flag></response>";
				
			}
			catch(Exception e)
			{
				System.out.println("error is here--->"+e);
			}
		}
		else if(command.equalsIgnoreCase("getEmployees"))
		{
			try
			{
				xml="<response><command>getEmployees</command>";
				
				int office_id=Integer.parseInt(request.getParameter("txtOffId"));
				int acct_unitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				String syear=request.getParameter("syear");
				String smonth=request.getParameter("smonth");
				
				 String sql  =   "SELECT A.EMPLOYEE_ID, " +
						 "  TO_CHAR( MAX(A.SURRENDER_DATE),'dd/mm/yyyy') AS SURRENDER_DATE , " +
						 "  A.EMPLOYEE_ID, " +
						 "  C.EMPLOYEE_NAME " +
						 "  ||' . ' " +
						 "  || C.EMPLOYEE_INITIAL AS EMPNAME, " +
						 "  C.DESIGNATION " +
						 "FROM HRM_PAY_SLS_SAN_EMP_DET_NEW A, " +
						 "  HRM_PAY_SLS_SAN_MST_NEW B, " +
						 "  VIEW_EMPLOYEE2 C " +
						 "WHERE B.ACCOUNTING_OFFICE_ID="+office_id+" " +
						 "AND A.SLS_SANCTION_ID       =B.SLS_SANCTION_ID " +
						 "AND A.IS_PROCESSLINKED     IS NULL " +
						 "AND A.EMPLOYEE_ID           =C.EMPLOYEE_ID " +
						 "GROUP BY A.EMPLOYEE_ID, " +
						 "  A.EMPLOYEE_ID, " +
						 "  C.EMPLOYEE_NAME " +
						 "  ||' . ' " +
						 "  || C.EMPLOYEE_INITIAL, " +
						 "  C.DESIGNATION" ;
				 
				 ps=con.prepareStatement(sql);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					    xml=xml+"<count><employee>"+rs.getInt("EMPLOYEE_ID")+"</employee>";
						xml=xml+"<empname>"+rs.getString("EMPNAME")+"-"+rs.getString("SURRENDER_DATE")+"</empname>";
						xml=xml+"<SURRENDER_DATE>"+rs.getString("SURRENDER_DATE")+"</SURRENDER_DATE></count>";
				 }
				xml=xml+"<flag>success</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println("error is->"+e);
			}
		}
		else if(command.equalsIgnoreCase("Add"))
		{
			System.out.println("inside add function");
			String [] employee;
	          employee=request.getParameterValues("employee");
	          String ss="";
	          String sss="";
					int office_id=Integer.parseInt(request.getParameter("office_id"));
					int acct_unitid=Integer.parseInt(request.getParameter("acct_id"));
					String syear=request.getParameter("syear");
					String smonth=request.getParameter("smonth");
					//String employee=request.getParameter("employee");
					int process_id=Integer.parseInt(request.getParameter("process_id"));
					System.out.println("employee is->"+employee);
					System.out.println("office_id is->"+office_id);
					System.out.println("acct_unitid is->"+acct_unitid);
					System.out.println("syear is->"+syear);
					System.out.println("smonth is->"+smonth);
					System.out.println("process_id is->"+process_id);
					for(int i=0;i<employee.length;i++)
			    	{
			try
			{
				
          xml="<response><command>Add</command>";
          
				String sql="select PAY_BILL_SUBGROUP_ID,PAY_BILL_GROUP_ID from HRM_PAY_BILL_GROUP_EMP_LINK where employee_id="+Integer.parseInt(employee[i]);
				ps=con.prepareStatement(sql);
			    rs=ps.executeQuery();
			    while(rs.next())
			    {
			    	 ss=rs.getString("PAY_BILL_SUBGROUP_ID");
			    	 sss=rs.getString("PAY_BILL_GROUP_ID");
			    	
			    }
			    
			     sql="INSERT " 
			    		 
+"INTO HRM_PAY_REG_BILL_PROC_INCLSN " 
+"  ( " 
+"    ACCOUNTING_UNIT_ID, " 
+"    ACCOUNTING_FOR_OFFICE_ID, " 
+"    PAY_BILL_GROUP_ID, " 
+"    PAY_PROCESS_YEAR, " 
+"    PAY_PROCESS_MONTH, " 
+"    PAY_PROCESS_ID, " 
+"    EMPLOYEE_ID, " 
+"    PAY_BILL_SUB_GROUP_ID, " 
+"    UPDATED_BY_USER_ID, " 
+"    UPDATED_DATE, " 
+"    PROCESS_FLOW_ID, " 
+"    UPDATED_BY_OFFICE_ID " 
//+"    LIST_SEQ_NO " 
+"  ) " 
+"  VALUES " 
+"  ( " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
//+"    ?, " 
+"    ? " 
+"  )";
ps=con.prepareStatement(sql);
ps.setInt(1, acct_unitid);
ps.setInt(2, office_id);
ps.setString(3, sss);
ps.setString(4, syear);
ps.setString(5, smonth);
ps.setInt(6, process_id);
ps.setInt(7, Integer.parseInt(employee[i]));
ps.setString(8, ss);
ps.setString(9,update_user );
ps.setTimestamp(10, ts);
ps.setString(11,"FR");
ps.setInt(12,office_id);
//ps.setInt(13,0);
ps.executeUpdate();


String qry="UPDATE HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"SET IS_PROCESSLINKED  ='Y' , " +
		"  LINKED_PROCESS_ID   ="+process_id+" " +
		"WHERE EMPLOYEE_ID     ="+Integer.parseInt(employee[i])+" " +
		"AND IS_PROCESSLINKED IS NULL " +
		"AND SURRENDER_DATE    = " +
		"  (SELECT MAX(SURRENDER_DATE) " +
		"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  WHERE EMPLOYEE_ID="+Integer.parseInt(employee[i])+" " +
		"  )" ;

ps=con.prepareStatement(qry);
ps.executeUpdate();

			}
			
			catch(Exception s)
			{
				System.out.println("sql error is=>"+s);
				xml=xml+"<flag>fail</flag></response>";
			}
			 
		}
					xml=xml+"<flag>success</flag></response>";
					
					try
					{
						
						  CallableStatement call1=con.prepareCall("{call hrm_pay_emp_last_sls_date(?,?)}");
					      call1.setInt(1,office_id);
					      call1.setInt(2,process_id);					        
					      call1.execute();
						
					}
					catch(Exception e)
					{
						System.out.println("Error");
					}
					
					
		}
		else if(command.equalsIgnoreCase("getDetails"))
		{
			try
			{
				 xml="<response><command>getDetails</command>";
				    int office_id=Integer.parseInt(request.getParameter("txtOffId"));
					int acct_unitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
					String syear=request.getParameter("syear");
					String smonth=request.getParameter("smonth");
					
					//System.out.println("employee is->"+employee);
					System.out.println("office_id is->"+office_id);
					System.out.println("acct_unitid is->"+acct_unitid);
					System.out.println("syear is->"+syear);
					System.out.println("smonth is->"+smonth);
					
					String sql=         "SELECT employee, " +
					"  empname, " +
					"  flag, " +
					"  PAY_PROCESS_ID " +
					"FROM " +
					"  (SELECT EMPLOYEE_ID AS EMPLOYEE " +
					"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
					"  WHERE SLS_SANCTION_ID IN " +
					"    (SELECT SLS_SANCTION_ID " +
					"    FROM HRM_PAY_SLS_SAN_MST_NEW " +
					"    WHERE ACCOUNTING_OFFICE_ID=" +office_id+" " +
					"    ) " +
					"  AND sls_year = " +syear +" " +
					"  )sur " +
					"JOIN " +
					"  (SELECT employee_id, " +
					"    employee_name " +
					"    ||'.' " +
					"    ||employee_initial AS empname " +
					"  FROM hrm_mst_employees " +
					"  ) emp " +
					"ON emp.employee_id=sur.employee " +
					"JOIN " +
					"  (SELECT employee_id, " +
					"    PAY_PROCESS_ID, " +
					"    'y' AS flag " +
					"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
					"  WHERE PAY_PROCESS_ID IN " +
					"    (SELECT PAY_PROCESS_ID " +
					"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
					"    WHERE pay_process_year=" +syear +" " +
					"    AND PAY_PROCESS_MONTH = " +smonth +"" +
					"    AND BILL_TYPE_ID      ='SUP' " +
					"    AND SUPPLEMENT_TYPE_ID=2 " +
					"    ) " +
					"  )sub1 " +
					"ON sub1.employee_id=sur.employee"; 
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					while(rs.next())
					{
						 xml=xml+"<count><employee>"+rs.getInt("employee")+"</employee>";
							xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
//							xml=xml+"<flag>"+rs.getString("flag")+"</flag>";
							xml=xml+"<PAY_PROCESS_ID>"+rs.getString("PAY_PROCESS_ID")+"</PAY_PROCESS_ID></count>";
						
					}
				 
			}
			catch(Exception e)
			{
				System.out.println(e);
				xml=xml+"<flags>fail</flag>s</response>";
			}
			xml=xml+"<flags>success</flags></response>";
		}
		else if(command.equalsIgnoreCase("PayEmpDetails"))
		{
			try
			{
				int i=0;
				 xml="<response><command>PayEmpDetails</command>";
			    int office_id=Integer.parseInt(request.getParameter("txtOffId"));
				int acct_unitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				String syear=request.getParameter("syear");
				String smonth=request.getParameter("smonth");
				String Process_id=request.getParameter("Process_id");
				System.out.println("Process_id--->"+Process_id);
				
			
			String sql=  "SELECT TO_CHAR( A.SURRENDER_DATE,'dd/mm/yyyy') AS SURRENDER_DATE , " +
					"  A.EMPLOYEE_ID, " +
					"  A.LINKED_PROCESS_ID, " +
					"  D.EMPLOYEE_NAME " +
					"  ||' . ' " +
					"  || D.EMPLOYEE_INITIAL AS EMPNAME, " +
					"  D.DESIGNATION " +
					"FROM HRM_PAY_SLS_SAN_EMP_DET_NEW A, " +
					"  HRM_PAY_SLS_SAN_MST_NEW B , " +
					"  VIEW_EMPLOYEE2 D " +
					"WHERE B.ACCOUNTING_OFFICE_ID="+office_id+" " +
					"AND A.SLS_SANCTION_ID       =B.SLS_SANCTION_ID " +
					"AND A.IS_PROCESSLINKED      ='Y' " +
					"AND A.LINKED_PROCESS_ID    IN " +
					"  (SELECT C.PAY_PROCESS_ID " +
					"  FROM HRM_PAY_REG_BILL_PROCESS_MST C " +
					"  WHERE C.ACCOUNTING_FOR_OFFICE_ID="+office_id+" " +
					"  AND C.PAY_PROCESS_YEAR          ="+syear+" " +
					"  AND C.PAY_PROCESS_MONTH         ="+smonth+" " +
					"  AND C.SUPPLEMENT_TYPE_ID        =2 " +
					"  ) " +
					"AND A.EMPLOYEE_ID=D.EMPLOYEE_ID";
			System.out.println("sql is--->"+sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next())
			{
				 xml=xml+"<count><employee>"+rs.getInt("EMPLOYEE_ID")+"</employee>";
					xml=xml+"<empname>"+rs.getString("EMPNAME")+" - "+rs.getString("SURRENDER_DATE")+"</empname>";
//					xml=xml+"<flag>"+rs.getString("SURRENDER_DATE")+"</flag>";
					xml=xml+"<PAY_PROCESS_ID>"+rs.getInt("LINKED_PROCESS_ID")+"</PAY_PROCESS_ID></count>";
					//xml=xml+"<flags>success</flags></response>";
					i++;
			}
			if(i>0)
			{
				xml=xml+"<flag>success</flag></response>";
			}
			else
			xml=xml+"<flag>NoLink</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println(e);
				//xml=xml+"<flags>fail</flag>s</response>";
			}
			
		}
		
		System.out.println(xml);
		out.println(xml);
		out.close();
	}

}
