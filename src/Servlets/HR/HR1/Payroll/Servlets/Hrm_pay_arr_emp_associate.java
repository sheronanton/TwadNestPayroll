package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.Payroll.Reports.exception_details;

/**
 * Servlet implementation class Hrm_pay_arr_emp_associate
 */
public class Hrm_pay_arr_emp_associate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_pay_arr_emp_associate() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		{
			Connection con = null;
	try 
	{

		ResourceBundle rs1 = ResourceBundle
				.getBundle("Servlets.Security.servlets.Config");
		String ConnectionString = "";

		String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
		String strdsn = rs1.getString("Config.DSN");
		String strhostname = rs1.getString("Config.HOST_NAME");
		String strportno = rs1.getString("Config.PORT_NUMBER");
		String strsid = rs1.getString("Config.SID");
		String strdbusername = rs1.getString("Config.USER_NAME");
		String strdbpassword = rs1.getString("Config.PASSWORD");
//		ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//				+ strportno.trim() + ":" + strsid.trim();
		ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

		Class.forName(strDriver.trim());
		
		con = DriverManager.getConnection(ConnectionString, strdbusername
				.trim(), strdbpassword.trim());
		
		if(con.isClosed())
		{
			System.out.println("CLosed");
			
		}
		else
			System.out.println("Connected");
	} 
	catch (Exception e) 
	{
		e.printStackTrace();
		
	}
	
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	String xml = "";
	int t_id = 0;
	int	val1 =0;
	String status_id,status_desc,alias_id;

	response.setContentType(CONTENT_TYPE);
	PrintWriter out = response.getWriter();
	response.setHeader("Cache-Control", "no-cache");
	HttpSession session=request.getSession(false);
	long k=System.currentTimeMillis();
	session =request.getSession(false);
	 String updatedby=(String)session.getAttribute("UserId");
	Timestamp ts=new Timestamp(k);
	//System.out.println("java");

	String command;
	command = request.getParameter("command");
	if(command.equals("getvalue"))
		
	
	{
		System.out.println("welcome to get valaue servlet");
		String txtOffId=request.getParameter("txtOffId");
		String cmbAcc_UnitCode=request.getParameter("cmbAcc_UnitCode");
		String syear=request.getParameter("syear");
		String smonth=request.getParameter("smonth");
		
		  xml = "<response><command>processid</command>";
		  
		  String sql=
"SELECT PAY_PROCESS_ID, " +
"  PAY_PROCESS_DESC " +
"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
"WHERE ACCOUNTING_UNIT_ID    =? " +
"AND accounting_for_office_id=? " +
"AND PAY_PROCESS_YEAR        =? " +
"AND PAY_PROCESS_MONTH       =? " +
"AND BILL_TYPE_ID            ='SUP' " +
"AND SUPPLEMENT_TYPE_ID      = 4 " +
"AND PAY_PROCESS_STATUS_ID   <> 7";
		  try
		  {
			  ps=con.prepareStatement(sql);
			  ps.setInt(2, Integer.parseInt(txtOffId));
			  ps.setInt(1, Integer.parseInt(cmbAcc_UnitCode));
			  ps.setString(3, syear);
			  ps.setString(4, smonth);
			  rs=ps.executeQuery();
			  
			  
			  while(rs.next())
			  {
				  xml=xml+"<PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
				  xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC>";
				   
			  }
			  xml=xml+"<flag>success</flag></response>";
			  
		  }
		  catch (Exception e)
		  {
			  e.printStackTrace();
		  }
	}
	else if(command.equals("gemethod")){
		System.out.println("==========> get method");
		String txtOffId=request.getParameter("txtOffId");
//		String cmbAcc_UnitCode=request.getParameter("cmbAcc_UnitCode");
//		String syear=request.getParameter("syear");
//		String smonth=request.getParameter("smonth");
		
		  xml = "<response><command>processid</command>";
		String sql="SELECT A.Employee_Id AS Employee_Id, " +
				"  Emp_Name, " +
				"  A.Pay_Arrear_Sanction_Id   AS Pay_Arrear_Sanction_Id, " +
				"  DECODE(Flag,NULL,'N',Flag) AS Flag, " +
				"  sanction_date " +
				"FROM " +
				"  (SELECT Mst.Pay_Arrear_Sanction_Id AS Pay_Arrear_Sanction_Id, " +
				"    Mst.Employee_Id                  AS Employee_Id, " +
				"    SAN_PROCEEDING_NO " +
				"    ||' - ' " +
				"    || TO_CHAR(SAN_PROCEEDING_DATE,'dd/mm/yyyy') AS sanction_date, " +
				"    Flag " +
				"  FROM " +
				"    (SELECT * FROM Hrm_Pay_Arrear_Sanction_Mst WHERE Updated_By_Office_Id =? " +
				"    )Mst " +
				"  LEFT OUTER JOIN " +
				"    (SELECT Pay_Arrear_Sanction_Id , " +
				"      Employee_Id , " +
				"      'Y' AS Flag " +
				"    FROM Hrm_Pay_Arrear_Process_Link " +
				"    ) Li " +
				"  ON Li.Employee_Id             =Mst.Employee_Id " +
				"  AND Li.Pay_Arrear_Sanction_Id =Mst.Pay_Arrear_Sanction_Id " +
				"  )A " +
				"LEFT OUTER JOIN " +
				"  (SELECT Employee_Id, " +
				"    Employee_Name " +
				"    || '.' " +
				"    ||Employee_Initial AS Emp_Name, " +
				"    Designation " +
				"  FROM View_Employee2 " +
				"  )Emp " +
				"ON Emp.Employee_Id=A.Employee_Id";
		
		System.out.println(sql);
		try
		{
			ps=con.prepareStatement(sql);
			  ps.setInt(1, Integer.parseInt(txtOffId));
//			  ps.setInt(2, Integer.parseInt(txtOffId));
			 // ps.setInt(1, Integer.parseInt(cmbAcc_UnitCode));
			  //ps.setString(3, syear);
			  //ps.setString(4, smonth);
			  rs=ps.executeQuery();
			  while(rs.next())
			  {
				  String flag=rs.getString("flag");
//				System.out.println(flag);
				if(flag.equalsIgnoreCase("N"))
				{
				  xml=xml+"<count><employee_id>"+rs.getInt("employee_id")+"</employee_id>";
				  xml=xml+"<emp_name>"+rs.getString("emp_name")+" / "+rs.getString("sanction_date")+"</emp_name>";
				  xml=xml+"<PAY_ARREAR_SANCTION_ID>"+rs.getInt("PAY_ARREAR_SANCTION_ID")+"</PAY_ARREAR_SANCTION_ID></count>";
				}	  
			  }
			  
			  xml=xml+"<flag>success</flag></response>";
		}
		catch(Exception es)
		{
			System.out.println("ERROR : " +es);
		}
	}
	else if(command.equals("Add"))
	{
		String [] employee_id;
	String [] sanction_id ;
	xml="<response><command>Add</command>";
		System.out.println("=====>welocme to add");
		String office_id=request.getParameter("office_id");
		String syear=request.getParameter("syear");
		String smonth=request.getParameter("smonth");
		employee_id=request.getParameterValues("employee_id");
		sanction_id=request.getParameterValues("sanction_id");
		// employee_id=request.getParameter("employee_id");
		//String sanction_id=request.getParameter("sanction_id");
		int pay_process_id=Integer.parseInt(request.getParameter("pay_process_id"));
		String Remarks=request.getParameter("Remarks");
		for(int i=0;i<employee_id.length;i++)
			
		{
		try
		{
		String sql="INSERT " +
		"INTO HRM_PAY_ARREAR_PROCESS_LINK " +
		"  ( " +
		"    PAY_PROCESS_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ARREAR_SANCTION_ID, " +
		"    PAY_PROCESS_YEAR, " +
		"    PAY_PROCESS_MONTH, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    UPDATED_BY_OFFICE_ID, " +
		"REMARKS "+
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ? " +
		"  )";
		
		ps=con.prepareStatement(sql);
		ps.setInt(1, pay_process_id);
		ps.setInt(2, Integer.parseInt (employee_id[i]));
		ps.setInt(3, Integer.parseInt (sanction_id[i]));
		ps.setInt(4, Integer.parseInt(syear));
		ps.setInt(5, Integer.parseInt(smonth));
		ps.setString(6, updatedby);
		 ps.setTimestamp(7,ts);
		 ps.setInt(8, Integer.parseInt(office_id));
		 ps.setString(9, Remarks);
		 ps.executeUpdate();
		
		}
		catch(Exception es)
		{
			es.printStackTrace();
		}
		
	}
		xml=xml+"<flag>success</flag></response>";
	}
	System.out.println(xml);
	out.println(xml);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
