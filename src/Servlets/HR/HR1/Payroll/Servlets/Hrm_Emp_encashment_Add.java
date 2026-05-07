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
public class Hrm_Emp_encashment_Add extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		PreparedStatement ps = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
	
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
int i=0;
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
	try{
		if(command.equalsIgnoreCase("getemployee"))
		{
			xml=xml+"<command>getemployee</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));

			int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
			
			ResultSet rs=null;
			
			String sql="SELECT DECODE(flag,1,'normal',2,'releived') AS flag, " +
			"  mst.employee_id, " +
			"  EMPLOYEE_NAME, " +
			"  DESIGNATION , " +
			"  DECODE(PROCESS_FLOW_ID,NULL,'nodata','FR','freezed','unfreezed') AS status " +
			"FROM " +
			"  (SELECT MIN(flag) AS flag , " +
			"    employee_id " +
			"  FROM " +
			"    (SELECT employee_id, " +
			"      1 AS flag " +
			"    FROM hrm_pay_bill_group_emp_link " +
			"    WHERE employee_id           ="+emp_id+" " +
			"    AND accounting_for_office_id="+acc_off_id+"  " +
			"    UNION " +
			"    SELECT employee_id, " +
			"      2 AS flag " +
			"    FROM hrm_pay_detached_emp_mst " +
			"    WHERE employee_id="+emp_id+"  " +
			"    AND office_id    ="+acc_off_id+"  " +
			"    AND detachment_id= " +
			"      (SELECT MAX(detachment_id) " +
			"      FROM hrm_pay_detached_emp_mst " +
			"      WHERE employee_id="+emp_id+"  " +
			"      ) " +
			"    ) " +
			"  GROUP BY employee_id " +
			"  )mst " +
			"LEFT OUTER JOIN " +
			"  (SELECT EMPLOYEE_ID, " +
			"    EMPLOYEE_NAME " +
			"    || ' . ' " +
			"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
			"    DESIGNATION " +
			"  FROM VIEW_EMPLOYEE2 " +
			"  )emp " +
			"ON emp.employee_id=mst.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT EMPLOYEE_ID,PROCESS_FLOW_ID FROM hrm_pay_encash_final_san_mst " +
			"  )encash " +
			"ON encash.employee_id=mst.employee_id"  ;
			
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				
				xml=xml+"<employee_name>"+rs.getString("EMPLOYEE_NAME")+"</employee_name>";
				xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"<remarks>"+rs.getString("flag")+"</remarks>";
				xml=xml+"<exist>"+rs.getString("status")+"</exist>";
				i++;
			}
			
			if(i>0) 
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		if(command.equalsIgnoreCase("Add"))
		{
		
			System.out.println("Add--------------------------");
	
			xml=xml+"<command>Add</command>";
		
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		System.out.println("emp_id--------------------------"+emp_id);
		
		String encash_sanc_date=request.getParameter("encash_sanc_date");
		System.out.println("encash_sanc_date--------------------------"+encash_sanc_date);
		
		String pay_band_id=request.getParameter("pay_band_id");
		System.out.println("pay_band_id--------------------------"+pay_band_id);
		
		String grade_pay_code=request.getParameter("grade_pay_code");
		System.out.println("grade_pay_code--------------------------"+grade_pay_code);
		
		String applieddate=request.getParameter("applieddate");
		System.out.println("applieddate--------------------------"+applieddate);
		
		
		String sanprocno=request.getParameter("sanprocno");
		System.out.println("sanprocno--------------------------"+sanprocno);
		
		String sanprocdate=request.getParameter("sanprocdate");
		System.out.println("sanprocdate--------------------------"+sanprocdate);
		
		String officername=request.getParameter("officername");
		System.out.println("officername--------------------------"+officername);
		
		String officerdesig=request.getParameter("officerdesig");
		System.out.println("officerdesig--------------------------"+officerdesig);
		
		String remarks=request.getParameter("remarks");
		System.out.println("remarks--------------------------"+remarks);
		
		int noofdaysanc=Integer.parseInt(request.getParameter("noofdaysanc"));
		System.out.println("noofdaysanc--------------------------"+noofdaysanc);
		
		int officeid=Integer.parseInt(request.getParameter("officeid"));	
		System.out.println("officeid--------------------------"+officeid);
		
		int unit_id=Integer.parseInt(request.getParameter("unit_id"));
		System.out.println("unit_id--------------------------"+unit_id);
		
		int daysuelencash=Integer.parseInt(request.getParameter("daysuelencash"));
		System.out.println("daysuelencash--------------------------"+daysuelencash);
		
		int elencashamount=Integer.parseInt(request.getParameter("elencashamount"));
		System.out.println("elencashamount--------------------------"+elencashamount);
		
		int uelencashamount=Integer.parseInt(request.getParameter("uelencashamount"));
		System.out.println("uelencashamount--------------------------"+uelencashamount);
		
		int totalencashamt=Integer.parseInt(request.getParameter("totalencashamt"));
		System.out.println("totalencashamt--------------------------"+totalencashamt);
		
		int totalueldeduct=Integer.parseInt(request.getParameter("totalueldeduct"));
		System.out.println("totalueldeduct--------------------------"+totalueldeduct);
		
		int itdeduct=Integer.parseInt(request.getParameter("itdeduct"));
		System.out.println("itdeduct--------------------------"+itdeduct);
		
		int cessdeduct=Integer.parseInt(request.getParameter("cessdeduct"));
		System.out.println("cessdeduct--------------------------"+cessdeduct);
		
		
		int monthbasic=Integer.parseInt(request.getParameter("monthbasic"));
		System.out.println("monthbasic--------------------------"+monthbasic);
		
		int monthda=Integer.parseInt(request.getParameter("monthda"));
		System.out.println("monthda--------------------------"+monthda);
		
		int monthhra=Integer.parseInt(request.getParameter("monthhra"));
		System.out.println("monthhra--------------------------"+monthhra);
		
		int monthcca=Integer.parseInt(request.getParameter("monthcca"));
		System.out.println("monthcca--------------------------"+monthcca);
		
		
		int halfbasic=Integer.parseInt(request.getParameter("halfbasic"));
		System.out.println("halfbasic--------------------------"+halfbasic);
		
		int halfda=Integer.parseInt(request.getParameter("halfda"));
		System.out.println("halfda--------------------------"+halfda);
		
		int halfhra=Integer.parseInt(request.getParameter("halfhra"));
		System.out.println("halfhra--------------------------"+halfhra);
		
		int halfcca=Integer.parseInt(request.getParameter("halfcca"));
		System.out.println("halfcca--------------------------"+halfcca);
		
		int uelbasic=Integer.parseInt(request.getParameter("uelbasic"));
		System.out.println("uelbasic--------------------------"+uelbasic);
		
		int uelda=Integer.parseInt(request.getParameter("uelda"));
		System.out.println("uelda--------------------------"+uelda);
		
		int uelhra=Integer.parseInt(request.getParameter("uelhra"));
		System.out.println("uelhra--------------------------"+uelhra);
		
		int uelcca=Integer.parseInt(request.getParameter("uelcca"));
		System.out.println("uelcca--------------------------"+uelcca);
		
		String flowid=request.getParameter("processflowid");
		System.out.println("flowid--------------------------"+flowid);
		
		
		System.out.println("INSERT--------------------------");
		
		ps=con.prepareStatement("delete from HRM_PAY_ENCASH_FINAL_SAN_MST where employee_id="+emp_id);
		int b=ps.executeUpdate();
		System.out.println("b----"+b);
		ps.close();
		
		
		ps=con.prepareStatement("delete from HRM_PAY_ENCASH_FINAL_DETAILS where employee_id="+emp_id);
		int c=ps.executeUpdate();
		System.out.println("c----"+c);
		ps.close();
		
		ps=con.prepareStatement("delete from HRM_PAY_ENCASH_FINAL_SAN_TRN where employee_id="+emp_id);
		int d=ps.executeUpdate();
		System.out.println("d----"+d);
		ps.close();
		
		System.out.println("INSERT--------123------------------");
		String sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_SAN_MST " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    APPLIED_DATE, " +
		"    SANC_PROC_NO, " +
		"    SANC_PROC_DATE, " +
		"    NO_OF_DAYS_EL_ENCASHED, " +
		"    PRESIDING_OFFICER_NAME, " +
		"    PRESIDING_OFFICER_DESIG, " +
		"    SANC_OFFICE_ID, " +
		"    REMARKS, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    LINKED_TO_PROCESS_ID, " +
		"    ACCOUNTING_UNIT_ID, " +
		"    NO_DAYS_UEL_ENCASHED, " +
		"    EL_ENCASH_AMOUNT, " +
		"    UEL_ENCASH_AMOUNT, " +
		"    TOTAL_ENCASH_SANCTIONED, " +
		"    IT_DEDUCTION, " +
		"    CESS_DEDUCTION, " +
		"    UEL_ENCASH_DEDUCT " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    to_date(?,'dd/mm/yyyy'), " +
		"    ?, " +
		"    to_date(?,'dd/mm/yyyy'), " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ? " +
		"  )"
;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, emp_id);
		ps.setString(2, applieddate);
		ps.setString(3, sanprocno);
		ps.setString(4, sanprocdate);
		ps.setInt(5, noofdaysanc);
		ps.setString(6, officername);
		ps.setString(7, officerdesig);
		ps.setInt(8, officeid);
		ps.setString(9, remarks);
		ps.setString(10, updatedby);
		ps.setString(11, flowid);
		ps.setString(12, "N");
		
		ps.setInt(13, unit_id);
		ps.setInt(14, daysuelencash);
		ps.setInt(15, elencashamount);
		ps.setInt(16, uelencashamount);
		ps.setInt(17, totalencashamt);
		ps.setInt(18, itdeduct);
		ps.setInt(19, cessdeduct);
		ps.setInt(20, totalueldeduct);
		int a=ps.executeUpdate();
		
		System.out.println("a======="+a);
		
		ps.close();
		sql="";
		sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_DETAILS " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    ENCASH_SANC_DATE, " +
		"    PAY_BAND_ID, " +
		"    GRADEPAY_CODE, " +	
		"    DESIGNATION_ID, " +	
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    "+emp_id+", " +
		"    to_date('"+encash_sanc_date+"','dd/mm/yyyy'), " +
		"    '"+pay_band_id+"', " +
		"    '"+grade_pay_code+"', " +
		"    0, " +
		"    '"+updatedby+"', " +
		"    clock_timestamp(), " +
		"    '"+flowid+"' " +
		"  )"
;
		System.out.println(sql);
		ps=null;
		ps=con.prepareStatement(sql);
//		ps.setInt(1, emp_id);
//		ps.setString(2, encash_sanc_date);
//		ps.setString(3, pay_band_id);
//		ps.setString(4, grade_pay_code);
//		ps.setString(5, updatedby);
//		ps.setString(6, flowid);
		ps=con.prepareStatement(sql);
		int abc=ps.executeUpdate();
		
		System.out.println("abc======"+abc);
		
		sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_SAN_TRN " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_EL_ENCASH, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    PAY_ELEMENT_VALUE_UEL_ENCASH " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ?, " +
		"    ? " +
		"  )"
;
		System.out.println(sql);
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, emp_id);
		ps.setString(2, "E01");
		ps.setInt(3, monthbasic);
		ps.setInt(4, halfbasic);
		ps.setString(5, updatedby);
		ps.setString(6, flowid);
		ps.setInt(7, uelbasic);
		int e=ps.executeUpdate();
		System.out.println("e-------"+e);
		
		ps.close();
		
		sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_SAN_TRN " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_EL_ENCASH, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    PAY_ELEMENT_VALUE_UEL_ENCASH " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ?, " +
		"    ? " +
		"  )"
;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, emp_id);
		ps.setString(2, "E05");
		ps.setInt(3, monthda);
		ps.setInt(4, halfda);
		ps.setString(5, updatedby);
		ps.setString(6, flowid);
		ps.setInt(7, uelda);
		ps.executeUpdate();
		
		ps.close();
		
		sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_SAN_TRN " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_EL_ENCASH, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    PAY_ELEMENT_VALUE_UEL_ENCASH " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ?, " +
		"    ? " +
		"  )"
;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, emp_id);
		ps.setString(2, "E06");
		ps.setInt(3, monthhra);
		ps.setInt(4, halfhra);
		ps.setString(5, updatedby);
		ps.setString(6, flowid);
		ps.setInt(7, uelhra);
		ps.executeUpdate();
		
		ps.close();
		sql="INSERT " +
		"INTO HRM_PAY_ENCASH_FINAL_SAN_TRN " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_EL_ENCASH, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    PAY_ELEMENT_VALUE_UEL_ENCASH " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ?, " +
		"    ? " +
		"  )"
;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, emp_id);
		ps.setString(2, "E07");
		ps.setInt(3, monthcca);
		ps.setInt(4, halfcca);
		ps.setString(5, updatedby);
		ps.setString(6, flowid);
		ps.setInt(7, uelcca);
		ps.executeUpdate();
		
		xml=xml+"<flag>success</flag>";
		}
		
	}
	catch(Exception e){
		xml=xml+"<flag>failure</flag>";
		System.out.println("ERROR : "+e);
		
	}
	
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
}
}
