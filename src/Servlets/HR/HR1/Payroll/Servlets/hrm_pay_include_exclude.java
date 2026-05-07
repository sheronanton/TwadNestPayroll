package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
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
public class hrm_pay_include_exclude extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		ResultSet res;
		int cnt=0;
		try {

			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		 DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
         java.util.Date date= new java.util.Date();
         String dateString= dateFormat.format(date);
    		
    	
    		java.sql.Timestamp ts=null;
    			try {
    				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
    			} catch (ParseException e1) {
    			
    				e1.printStackTrace();
    			}
		
		ResultSet rs = null;
		PreparedStatement ps = null;
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

    String xml="";

	
		try {
			command = request.getParameter("command");
		
			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		System.out.println("assign....." + command);
		
		
		
		 if(command.equalsIgnoreCase("getemployee"))
		{
			 System.out.println("inside getemployee");
		xml=xml+"<response><command>getemployee</command>";
		int off_id=Integer.parseInt(request.getParameter("off_id"));
	
		int emp_code=Integer.parseInt(request.getParameter("txtEmployeeid"));
		int process_id=Integer.parseInt(request.getParameter("process_id"));
	
		System.out.println("off_id is--->"+off_id);
		System.out.println("emp_code is--->"+emp_code);
		
		System.out.println("process_id is--->"+process_id);
		try
		{
			String sql="SELECT EMPLOYEE_ID, " +
			"  emp_name, " +
			"  DESIGNATION, " +
			"  Pay_Bill_Group_Id, " +
			"  DECODE(INCLUDE_IN_BILL,NULL,'N',INCLUDE_IN_BILL) AS INCLUDE_IN_BILL, " +
			"  MIN(FLAG)                                        AS FLAG " +
			"FROM ( " +
			"  (SELECT Employee_Id , " +
			"    Pay_Bill_Group_Id, " +
			"    INCLUDE_IN_BILL, " +
			"    0 AS FLAG " +
			"  FROM HRM_PAY_DA_EMP_INCLSN " +
			"  WHERE EMPLOYEE_ID          ='" +emp_code+"' "+
			"  AND ACCOUNTING_FOR_OFFICE_ID='" +off_id+"' "+
			"  AND PAY_PROCESS_ID         ='" +process_id+"' "+
			"  UNION " +
			"  SELECT EMPLOYEE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    'N' AS INCLUDE_IN_BILL, " +
			"    1   AS FLAG " +
			"  FROM HRM_PAY_DETACHED_EMP_MST " +
			"  WHERE EMPLOYEE_ID='" +emp_code+"' "+
			"  AND OFFICE_ID   ='" +off_id+"' "+
			"  AND DETACHMENT_ID= " +
			"    (SELECT MAX(DETACHMENT_ID) " +
			"    FROM HRM_PAY_DETACHED_EMP_MST " +
			"    WHERE EMPLOYEE_ID ='" +emp_code+"' "+
			"    ) " +
			"  )emp " +
			"JOIN " +
			"  (SELECT employee_id AS emp_id, " +
			"    employee_prefix " +
			"    ||' ' " +
			"    ||employee_initial " +
			"    ||'.' " +
			"    ||employee_name AS emp_name " +
			"  FROM hrm_mst_employees " +
			"  ) ename " +
			"ON emp.EMPLOYEE_ID=ename.emp_id " +
			"JOIN " +
			"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
			"  )d_id " +
			"ON emp.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
			"JOIN " +
			"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
			"  )des " +
			"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) " +
			"GROUP BY EMPLOYEE_ID, " +
			"  emp_name, " +
			"  DESIGNATION, " +
			"  Pay_Bill_Group_Id, " +
			"  DECODE(INCLUDE_IN_BILL,NULL,'N',INCLUDE_IN_BILL) " +
			"ORDER BY EMPLOYEE_ID";
			
			
			/*String sql="SELECT EMPLOYEE_ID, " +
			"  emp_name, " +
			"  DESIGNATION, " +
			"  Pay_Bill_Group_Id, " +
			"  DECODE(INCLUDE_IN_BILL,NULL,'N',INCLUDE_IN_BILL) AS INCLUDE_IN_BILL, " +
			"  MIN(FLAG)                                        AS FLAG " +
			"FROM ( " +
			"  (SELECT Employee_Id , " +
			"    Pay_Bill_Group_Id, " +
			"    INCLUDE_IN_BILL, " +
			"    0 AS FLAG " +
			"  FROM HRM_PAY_DA_EMP_INCLSN " +
			"  WHERE EMPLOYEE_ID           ='" +emp_code+"' "+
			"  AND ACCOUNTING_FOR_OFFICE_ID='" +off_id+"' "+
			"  AND PAY_PROCESS_ID          ='" +process_id+"' "+
			"  UNION " +
			"  SELECT EMPLOYEE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_SUB_GROUP_ID, " +
			"    'N' AS INCLUDE_IN_BILL, " +
			"    1   AS FLAG " +
			"  FROM HRM_PAY_DETACHED_EMP_MST " +
			"  WHERE EMPLOYEE_ID='" +emp_code+"' "+
			"  AND OFFICE_ID    ='" +off_id+"' "+
			"  AND DETACHMENT_ID= " +
			"    (SELECT MAX(DETACHMENT_ID) " +
			"    FROM HRM_PAY_DETACHED_EMP_MST " +
			"    WHERE EMPLOYEE_ID='" +emp_code+"' "+
			"    ) " +
			"  )emp " +
			"JOIN " +
			"  (SELECT employee_id AS emp_id, " +
			"    employee_prefix " +
			"    ||' ' " +
			"    ||employee_initial " +
			"    ||'.' " +
			"    ||employee_name AS emp_name " +
			"  FROM hrm_mst_employees " +
			"  ) ename " +
			"ON emp.EMPLOYEE_ID=ename.emp_id " +
			"JOIN " +
			"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
			"  )d_id " +
			"ON emp.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
			"JOIN " +
			"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
			"  )des " +
			"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) " +
			"GROUP BY EMPLOYEE_ID, " +
			"  emp_name, " +
			"  DESIGNATION, " +
			"  Pay_Bill_Group_Id, " +
			"  DECODE(INCLUDE_IN_BILL,NULL,'N',INCLUDE_IN_BILL) " +
			"ORDER BY EMPLOYEE_ID";*/
			System.out.println("after sql  : "+sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			
		if(rs.next())
			{
				xml=xml+"<emp_name>"+rs.getString("emp_name")+"</emp_name>";
				xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"<FLAG>"+rs.getString("FLAG")+"</FLAG>";
				xml=xml+"<flag>success</flag></response>";
			}
		else
			xml=xml+"<flag>failure</flag></response>";
			

		}
		catch(Exception e)
		{
			xml=xml+"<flag>fail</flag></response>";
			System.out.println("ERROR is--->"+e);
		}
		}
		 
		else if(command.equalsIgnoreCase("procid"))
		{
			System.out.println("inside process");
			xml=xml+"<response><command>procid</command>";
			int off_id=Integer.parseInt(request.getParameter("acc_off_id"));
			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
			String pay_group_id=request.getParameter("PAY_BILL_GROUP_ID");
		String 	eff_month =request.getParameter("eff_month");
		String eff_year =request.getParameter("eff_year");
			
			System.out.println("off_id is--->"+off_id);
			System.out.println("unit_code is--->"+unit_code);
			System.out.println("pay_group_id is--->"+pay_group_id);
			
			try
			{
				
			
			String sql="SELECT PAY_PROCESS_ID, " 
			+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
			+" WHERE ACCOUNTING_UNIT_ID    ='"+unit_code+"' " 
			+"AND ACCOUNTING_FOR_OFFICE_ID='"+off_id+"' " 
			+"AND PAY_PROCESS_YEAR        ='"+eff_year+"' " 
			+"	AND PAY_PROCESS_MONTH       ='"+eff_month+"'"				
			+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'"
			+"AND BILL_TYPE_ID            ='SUP' " 
			+"AND SUPPLEMENT_TYPE_ID      =3";
			
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			System.out.println("after");
			
			while(rs.next())
			{
				xml=xml+"<count><PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
				xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></count>";

				
				
				
			}
			xml=xml+"<flag>success</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println("Error is----->"+e);
			}
		}
		else if(command.equalsIgnoreCase("Add"))
		{
			System.out.println("inside Add");
			xml=xml+"<response><command>Add</command>";
			
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int da_slno=Integer.parseInt(request.getParameter("da_slno"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String cmbAcc_UnitCode=request.getParameter("cmbAcc_UnitCode");
			String pay_bill_group_id=request.getParameter("pay_bill_group_id");
			int process_id=Integer.parseInt(request.getParameter("process_id"));
			int eff_year=Integer.parseInt(request.getParameter("eff_year"));
			int eff_month=Integer.parseInt(request.getParameter("eff_month"));
			String stastus=request.getParameter("stastus");
			
			System.out.println("emp_id--->"+emp_id);
			System.out.println("da_slno--->"+da_slno);
			System.out.println("off_id--->"+off_id);
			System.out.println("cmbAcc_UnitCode--->"+cmbAcc_UnitCode);
			System.out.println("pay_bill_group_id--->"+pay_bill_group_id);
			System.out.println("process_id--->"+process_id);
			System.out.println("stastus--->"+stastus);
			try
			{
			String sql="INSERT " +
			"INTO HRM_PAY_DA_EMP_INCLSN " +
			"  ( " +
			"    DA_RATE_SLNO, " +
			"    ACCOUNTING_FOR_OFFICE_ID, " +
			"    ACCOUNTING_UNIT_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    EMPLOYEE_ID, " +
			"    PAY_PROCESS_ID, " +
			"    INCLUDE_IN_BILL, " +
			"    UPDATED_BY_USERID, " +
			"    UPDATED_DATE " +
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
			ps.setInt(1, da_slno);
			ps.setInt(2, off_id);
			ps.setString(3, cmbAcc_UnitCode);
			ps.setString(4, pay_bill_group_id);
			ps.setInt(5, emp_id);
			ps.setInt(6, process_id);
			ps.setString(7, stastus);
			ps.setInt(8, emp_id);
			 ps.setTimestamp(9, ts);
			ps.executeUpdate();
			}
			
			catch(Exception e)
			{
				System.out.println("Exception is-->"+e);
			}
			
			try
			{
								
			  CallableStatement call3=con.prepareCall("{call hrm_pay_calc_da_arr_individual(?,?,?,?,?,?,?,?,?)}");
		      call3.setInt(1,Integer.parseInt(cmbAcc_UnitCode));
		      call3.setInt(2,off_id);
		      call3.setString(3,pay_bill_group_id);
		      call3.setInt(4,eff_year);
		      call3.setInt(5,eff_month);	
		      call3.setInt(6,process_id);
		      call3.setInt(7,da_slno);
		      call3.setInt(8,emp_id);
		      call3.setString(9,stastus);
		      call3.execute();
			}
			catch(Exception e)
			{
				System.out.println("ERROR at Procedure calling ;" +e);
				xml=xml+"<flag>error</flag></response>";
			}
		      
			 xml=xml+"<flag>success</flag></response>";
		}
		
		else if(command.equalsIgnoreCase("Updation"))
		 {
			 System.out.println("inside Updation");
				xml=xml+"<response><command>Updation</command>";
				int eff_year=Integer.parseInt(request.getParameter("eff_year"));
				int eff_month=Integer.parseInt(request.getParameter("eff_month"));
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int da_slno=Integer.parseInt(request.getParameter("da_slno"));
				int off_id=Integer.parseInt(request.getParameter("off_id"));
				String cmbAcc_UnitCode=request.getParameter("cmbAcc_UnitCode");
				String pay_bill_group_id=request.getParameter("pay_bill_group_id");
				int process_id=Integer.parseInt(request.getParameter("process_id"));
				String stastus=request.getParameter("stastus");
				System.out.println(stastus);
				try
				{
					String sql="UPDATE HRM_PAY_DA_EMP_INCLSN " +
					"SET INCLUDE_IN_BILL         = '"+stastus+"' " +
					"WHERE DA_RATE_SLNO          ="+da_slno+" " +
					"AND ACCOUNTING_FOR_OFFICE_ID ="+off_id+" " +
					"AND EMPLOYEE_ID              ="+emp_id+" " +
					"AND PAY_PROCESS_ID           ="+process_id+" ";
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					ps.executeUpdate();

				}
				catch(Exception e)
				{
					System.out.println("Excetion error is--->"+e);
				}
			
				try
				{
									
				  CallableStatement call3=con.prepareCall("{call hrm_pay_calc_da_arr_individual(?,?,?,?,?,?,?,?,?)}");
			      call3.setInt(1,Integer.parseInt(cmbAcc_UnitCode));
			      call3.setInt(2,off_id);
			      call3.setString(3,pay_bill_group_id);
			      call3.setInt(4,eff_year);
			      call3.setInt(5,eff_month);	
			      call3.setInt(6,process_id);
			      call3.setInt(7,da_slno);
			      call3.setInt(8,emp_id);
			      call3.setString(9,stastus);
			      call3.execute();
				}
				catch(Exception e)
				{
					System.out.println("ERROR at Procedure calling ;" +e);
					xml=xml+"<flag>error</flag></response>";
				}
				xml=xml+"<flag>success</flag></response>";
		 }
		else if(command.equalsIgnoreCase("getIncdetails"))
		{
			System.out.println("inside Updation");
			xml=xml+"<response><command>getIncdetails</command>";
			
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			int da_slno=Integer.parseInt(request.getParameter("da_slno"));
			
			try
			{
				String sql="SELECT DA_RATE_SLNO, " +
				"  PAY_BILL_GROUP_ID, " +
				"  PAY_PROCESS_ID, " +
				"  INCLUDE_IN_BILL " +
				"FROM HRM_PAY_DA_EMP_INCLSN " +
				"WHERE EMPLOYEE_ID     ='"+emp_id+"' " +
				"AND ACCOUNTING_FOR_OFFICE_ID   ='"+off_id+"' and DA_RATE_SLNO="+da_slno+" ";
               
				 ps=con.prepareStatement(sql);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					 xml=xml+"<DA_RATE_SLNO>"+rs.getInt("DA_RATE_SLNO")+"</DA_RATE_SLNO>";
						xml=xml+"<PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
						xml=xml+"<INCLUDE_IN_BILL>"+rs.getString("INCLUDE_IN_BILL")+"</INCLUDE_IN_BILL>";
				 }
					xml=xml+"<flag>success</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println("Excetion error is--->"+e);
			}
			//xml=xml+"<flag>success</flag></response>";
		}

		
		

		
	
		System.out.println(xml);
		out.println(xml);
		out.close();
	}

}
