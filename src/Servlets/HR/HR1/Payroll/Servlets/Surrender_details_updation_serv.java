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
public class Surrender_details_updation_serv extends HttpServlet {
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

			 LoadDriver driver = new LoadDriver();
			 con=driver.getConnection();

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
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

xml="";
xml="<response>";
		int sgroup = 0;
		try {
			command = request.getParameter("command");
		
			// sgroup=Integer.parseInt(request.getParameter("cmbsgroup"));
			// System.out.println("sgroup is"+sgroup);
		}

		catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		System.out.println("assign....." + command);
		if(command.equalsIgnoreCase("details")){}
		else if(command.equalsIgnoreCase("getcaption")){}
		if(command.equalsIgnoreCase("getsupgroup")){}

		else if(command.equalsIgnoreCase("empcheck")){}
		else if(command.equalsIgnoreCase("process_id")){}


		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
	System.out.println("Welcome to Double Wages Servlet");
	Connection con = null;
	ResultSet result = null,rs=null,rs1=null;
	PreparedStatement ps = null,ps1=null,ps2=null,ps3=null;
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
	response.setContentType("text/xml");
	response.setHeader("Cache-Control", "no-cache");
	String command=request.getParameter("command");
try{
int i=0;

	
	int sur_slno =0 ;
	String payelementid = "";
	int payvalue_sls =0 ;
	int payelementvalue = 0;
	if(command.equalsIgnoreCase("add")){
		
		String sql="";
		xml=xml+"<command>Add</command>";
		try
		{
			System.out.println("hai");
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		int slsyear=Integer.parseInt(request.getParameter("slsyear"));
		System.out.println("hai1");
		String slsdate=request.getParameter("slsdate");
		String paybandid=request.getParameter("paybandid");
		int gradepaycode=Integer.parseInt(request.getParameter("gradepaycode"));
		System.out.println("hai2");
		String applieddate=request.getParameter("applieddate");
		String sanprocno=request.getParameter("sanprocno");
		String sanprocdate=request.getParameter("sanprocdate");
		int noofdaysencashed=Integer.parseInt(request.getParameter("noofdaysencashed"));
		String officername=request.getParameter("officername");
		String officerdesig=request.getParameter("officerdesig");
		int officeid=Integer.parseInt(request.getParameter("officeid"));
		String remarks=request.getParameter("remarks");
		int acct_unitid=Integer.parseInt(request.getParameter("acct_unitid"));
		
		System.out.println("hai3");
		int monthbasic=Integer.parseInt(request.getParameter("monthbasic"));
		int monthda=Integer.parseInt(request.getParameter("monthda"));
		int monthhra=Integer.parseInt(request.getParameter("monthhra"));
		int monthcca=Integer.parseInt(request.getParameter("monthcca"));
		System.out.println("ha4");
		int halfbasic=Integer.parseInt(request.getParameter("halfbasic"));
		int halfda=Integer.parseInt(request.getParameter("halfda"));
		int halfhra=Integer.parseInt(request.getParameter("halfhra"));
		int halfcca=Integer.parseInt(request.getParameter("halfcca"));
		System.out.println("hai6");
		ps=con.prepareStatement("select max(SLS_SANCTION_ID) as sls_san_id from HRM_PAY_EL_SUR_SAN_MST");
		rs=ps.executeQuery();
		if(rs.next())
		sur_slno=rs.getInt("sls_san_id")+1;
		else
			sur_slno=1;
		System.out.println("sur_slno :"+ sur_slno);
		try
		{
	
	
		 sql="INSERT " +
		"INTO HRM_PAY_EL_SUR_SAN_MST " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    APPLIED_DATE, " +
		"    SANC_PROC_NO, " +
		"    SANC_PROC_DATE, " +
		"    NO_OF_DAYS_ENCASHED, " +
		"    PRESIDING_OFFICER_NAME, " +
		"    PRESIDING_OFFICER_DESIG, " +
		"    SANC_OFFICE_ID, " +
		"    REMARKS, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    LINKED_TO_PROCESS_ID, " +
		"    ACCOUNTING_UNIT_ID " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    to_date(?,'dd/mm/yyyy') , " +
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
		"    ? " +
		"  )" ;

		ps=con.prepareStatement(sql);
		ps.setInt(1,sur_slno);
		ps.setInt(2,emp_id);
		ps.setInt(3,slsyear);
		ps.setString(4, applieddate);
		ps.setString(5, sanprocno);
		ps.setString(6, sanprocdate);
		ps.setInt(7,noofdaysencashed);
		ps.setString(8, officername);
		ps.setString(9, officerdesig);
		ps.setInt(10,officeid);
		ps.setString(11, remarks);
		ps.setString(12, updatedby);
		ps.setString(13, "CR");
		ps.setInt(14,0);
		ps.setInt(15,acct_unitid);
		ps.executeUpdate();
		}
		catch(Exception e)
		{
			System.out.println("Insert IN MST : "+e);
		}
		try
		{
		sql="";
		sql="INSERT " +
		"INTO HRM_PAY_EL_SUR_PAY_DETAILS " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    SLS_DATE, " +
		"    PAY_BAND_ID, " +
		"    GRADEPAY_CODE, " +
		"    DESIGNATION_ID, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    to_date(?,'dd/mm/yyyy'), " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    ? " +
		"  )"  ;
		
		
		ps1=con.prepareStatement(sql);
		ps1.setInt(1, sur_slno);
		ps1.setInt(2, emp_id);
		ps1.setInt(3, slsyear);
		ps1.setString(4,slsdate);
		ps1.setString(5, paybandid);
		ps1.setInt(6, gradepaycode);
		ps1.setInt(7,0);
		ps1.setString(8, updatedby);
		ps1.setString(9, "CR");
		ps1.executeUpdate();
		
		}
		catch(Exception e)
		{
			System.out.println("Insert IN pay details : "+e);
		}
		try
		{
		sql="";
		for(int j=0;j<4;j++)
		{
			sql="";
			
			if(j==0)
			{
				payelementid="E01";
				payelementvalue=monthbasic;
				payvalue_sls=halfbasic;
			}
			else if(j ==1 )
			{
				payelementid="E05";
				payelementvalue=monthda;
				payvalue_sls=halfda;
			}
			else if(j ==2)
			{
				payelementid="E06";
				payelementvalue=monthhra;
				payvalue_sls=halfhra;
				
			}
			else if ( j ==3)
			{
				payelementid="E07";
				payelementvalue=monthcca;
				payvalue_sls=halfcca;
			}
			
			
			ps3=null;
			sql="INSERT " +
			"INTO HRM_PAY_EL_SUR_SAN_TRN " +
			"  ( " +
			"    SLS_SANCTION_ID, " +
			"    EMPLOYEE_ID, " +
			"    SLS_YEAR, " +
			"    PAY_ELEMENT_ID, " +
			"    PAY_ELEMENT_VALUE_MONTH, " +
			"    PAY_ELEMENT_VALUE_SLS, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID " +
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
			"    clock_timestamp(), " +
			"    ? " +
			"  )" ;
			ps3=con.prepareStatement(sql);
			ps3.setInt(1, sur_slno);
			ps3.setInt(2, emp_id);
			ps3.setInt(3, slsyear);		
			ps3.setString(4, payelementid);			
			ps3.setInt(5, payelementvalue);		
			ps3.setInt(6, payvalue_sls);
			ps3.setString(7, updatedby);
			ps3.setString(8, "CR");
			ps3.executeUpdate();

			
		}
		}
		catch(Exception e)
		{
			System.out.println("Insert IN TRN : "+e);
		}
		i++;
		}
		catch(Exception e)
		{
			System.out.println("Value Getting Error : "+e);
		}
		
	}
	
	else if(command.equalsIgnoreCase("getbasic"))
	{
		
		xml=xml+"<command>GetBasic</command>";
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		int count_days=Integer.parseInt(request.getParameter("count_days"));
//		int syear=Integer.parseInt(request.getParameter("syear"));
//		int smonth=Integer.parseInt(request.getParameter("smonth"));
		
		int syear=0;
		int smonth=0;
		int total_days1=Integer.parseInt(request.getParameter("total_days"));
//		String slscod=request.getParameter("slscod");
		int basic=0,dearallow=0,hraamt=0,ccaamt=0,entry=0;
		int total_days=30;
		String sql="",sql1="",sql2="",sql3="",sql4="";
		sql=" select salary_month,salary_year from HRM_PAY_LASTPAY_DRAWN_MST where employee_id="+emp_id ;
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			syear=rs.getInt("salary_year");
			smonth=rs.getInt("salary_month");
		}
		ps=null;
		rs=null;
		
	String	slscod="01/"+smonth+"/"+syear;
		
		
		sql=" SELECT hrm_pay_get_basic("+emp_id+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			basic=rs.getInt("val");
		}
		ps=null;
		rs=null;
		
		sql=   " SELECT hrm_pay_get_da_amt_new("+emp_id+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			dearallow=rs.getInt("val");
		}
		ps=null;
		rs=null;
		
		
		
		sql="select coalesce(hrm_pay_get_hra_amt("+emp_id+","+syear+","+smonth+",1,to_date('"+slscod+"','dd/mm/yyyy')),0) as hravalue from dual";
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			hraamt=rs.getInt("hravalue");
		}
		ps=null;
		rs=null;
		
		
		
		sql=" select coalesce(hrm_pay_get_cca_amt_sls("+emp_id+","+syear+","+smonth+",1,to_date('"+slscod+"','dd/mm/yyyy')),0) as ccavalue from dual";
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			ccaamt=rs.getInt("ccavalue");
		}
		ps=null;
		rs=null;
		
		sql1="select count(*) as cnt from HRM_PAY_EL_SUR_SAN_MST where employee_id="+emp_id+" and SLS_YEAR="+syear;
		ps=con.prepareStatement(sql1);
		rs=ps.executeQuery();
		if(rs.next())
		{
			entry=rs.getInt("cnt");
		}
		
		int totalamount=basic+dearallow+hraamt+ccaamt;
		float perday=totalamount/total_days;
		float slstot=perday*count_days;
		
		float test=((float)basic* (float)count_days)/(float)total_days;
		System.out.println("the value "+test);
		int halfbasic=(int) Math.round(test);
		
		int halfda=(int) Math.round(((float)dearallow*(float)count_days)/(float)total_days);

		int halfhra=(int) Math.round(((float)hraamt*(float)count_days)/(float)total_days);
		System.out.println("Hra amount =" +halfhra);
		int halfcca=(int) Math.round(((float)ccaamt*(float)count_days)/(float)total_days);
		int halftotal=halfbasic+halfda+halfhra+halfcca;
		float halfperday=slstot/count_days;
	    System.out.println("half per day "+halfperday);
	    
//	    xml=xml+"<flag>success</flag>";
		  
        xml=xml+"<entry>" +entry+ "</entry>";
	
	     xml=xml+"<basic>" +basic+ "</basic>";
		 xml=xml+"<da>" +dearallow+ "</da>";
		 xml=xml+"<hra>" +hraamt+ "</hra>";
		 xml=xml+"<cca>" +ccaamt+ "</cca>";
		 xml=xml+"<totalamt>" +totalamount+ "</totalamt>";
		 xml=xml+"<perday>" +perday+ "</perday>";
		 xml=xml+"<slstot>" +slstot+ "</slstot>";	
		 
		 
		 xml=xml+"<halfbasic>" +halfbasic+ "</halfbasic>";
		 xml=xml+"<halfda>" +halfda+ "</halfda>";
		 xml=xml+"<halfhra>" +halfhra+ "</halfhra>";
		 xml=xml+"<halfcca>" +halfcca+ "</halfcca>";
		 xml=xml+"<halftotal>" +halftotal+ "</halftotal>";
		 xml=xml+"<halfperday>" +halfperday+ "</halfperday>";
		 xml=xml+"<total_days>" +total_days1+ "</total_days>";
		 xml=xml+"<count_days>" +count_days+ "</count_days>";

	    sql="SELECT EMPLOYEE_ID, PAY_BAND_CODE ||'  -'||PAY_BAND as payband,   GRADEPAY,  BASIC_PAY,PAY_BAND_CODE,GRADEPAY_CODE  FROM HRM_PAY_EMP_BASICPAY_VIEW  where employee_id="+emp_id;
	    ps=con.prepareStatement(sql);
	    rs=ps.executeQuery();
	    if(rs.next())
	    {
	    	 xml=xml+"<record>";
				
			 xml=xml+"<payband>" +rs.getString("payband")+ "</payband>";
			 xml=xml+"<gradepay>" +rs.getInt("GRADEPAY")+ "</gradepay>";
			 xml=xml+"<basicpay>" +rs.getInt("BASIC_PAY")+ "</basicpay>";
			 xml=xml+"<bandcode>" +rs.getString("PAY_BAND_CODE")+ "</bandcode>";
			 xml=xml+"<gradecode>" +rs.getString("GRADEPAY_CODE")+ "</gradecode>";
			 
			 
			 
			 
			 xml=xml+"</record>";		
	    }
	    i++;
	}
	else if(command.equalsIgnoreCase("update")){

		System.out.println("hai");
		xml=xml+"<command>Update</command>";
	int emp_id=Integer.parseInt(request.getParameter("emp_id"));
	int slsyear=Integer.parseInt(request.getParameter("slsyear"));
	System.out.println("hai1");
	String slsdate=request.getParameter("slsdate");
	String paybandid=request.getParameter("paybandid");
	int gradepaycode=Integer.parseInt(request.getParameter("gradepaycode"));
	System.out.println("hai2");
	String applieddate=request.getParameter("applieddate");
	String sanprocno=request.getParameter("sanprocno");
	String sanprocdate=request.getParameter("sanprocdate");
	int noofdaysencashed=Integer.parseInt(request.getParameter("noofdaysencashed"));
	String officername=request.getParameter("officername");
	String officerdesig=request.getParameter("officerdesig");
	int officeid=Integer.parseInt(request.getParameter("officeid"));
	String remarks=request.getParameter("remarks");
	int acct_unitid=Integer.parseInt(request.getParameter("acct_unitid"));
	
	System.out.println("hai3");
	int monthbasic=Integer.parseInt(request.getParameter("monthbasic"));
	int monthda=Integer.parseInt(request.getParameter("monthda"));
	int monthhra=Integer.parseInt(request.getParameter("monthhra"));
	int monthcca=Integer.parseInt(request.getParameter("monthcca"));
	System.out.println("ha4");
	int halfbasic=Integer.parseInt(request.getParameter("halfbasic"));
	int halfda=Integer.parseInt(request.getParameter("halfda"));
	int halfhra=Integer.parseInt(request.getParameter("halfhra"));
	int halfcca=Integer.parseInt(request.getParameter("halfcca"));
	int slsid=Integer.parseInt(request.getParameter("slsid"));
	System.out.println("hai6");
//	ps=con.prepareStatement("select max(SLS_SANCTION_ID) as sls_san_id from HRM_PAY_EL_SUR_SAN_MST");
//	rs=ps.executeQuery();
//	if(rs.next())
//	sur_slno=rs.getInt("sls_san_id")+1;
//	else
//		sur_slno=1;
	
	sur_slno=slsid;
	System.out.println("sur_slno :"+ sur_slno);
	String sql="";
	try
	{
		
		sql="delete from HRM_PAY_EL_SUR_SAN_MST where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();
		
		sql="delete from HRM_PAY_EL_SUR_PAY_DETAILS where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();

		sql="delete from HRM_PAY_EL_SUR_SAN_TRN where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();
	

		


	 sql="INSERT " +
	"INTO HRM_PAY_EL_SUR_SAN_MST " +
	"  ( " +
	"    SLS_SANCTION_ID, " +
	"    EMPLOYEE_ID, " +
	"    SLS_YEAR, " +
	"    APPLIED_DATE, " +
	"    SANC_PROC_NO, " +
	"    SANC_PROC_DATE, " +
	"    NO_OF_DAYS_ENCASHED, " +
	"    PRESIDING_OFFICER_NAME, " +
	"    PRESIDING_OFFICER_DESIG, " +
	"    SANC_OFFICE_ID, " +
	"    REMARKS, " +
	"    UPDATED_BY_USER_ID, " +
	"    UPDATED_DATE, " +
	"    PROCESS_FLOW_ID, " +
	"    LINKED_TO_PROCESS_ID, " +
	"    ACCOUNTING_UNIT_ID " +
	"  ) " +
	"  VALUES " +
	"  ( " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    to_date(?,'dd/mm/yyyy') , " +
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
	"    ? " +
	"  )" ;

	ps=con.prepareStatement(sql);
	ps.setInt(1,sur_slno);
	ps.setInt(2,emp_id);
	ps.setInt(3,slsyear);
	ps.setString(4, applieddate);
	ps.setString(5, sanprocno);
	ps.setString(6, sanprocdate);
	ps.setInt(7,noofdaysencashed);
	ps.setString(8, officername);
	ps.setString(9, officerdesig);
	ps.setInt(10,officeid);
	ps.setString(11, remarks);
	ps.setString(12, updatedby);
	ps.setString(13, "CR");
	ps.setInt(14,0);
	ps.setInt(15,acct_unitid);
	ps.executeUpdate();
	}
	catch(Exception e)
	{
		System.out.println("Insert IN MST : "+e);
	}
	try
	{
	sql="";
	sql="INSERT " +
	"INTO HRM_PAY_EL_SUR_PAY_DETAILS " +
	"  ( " +
	"    SLS_SANCTION_ID, " +
	"    EMPLOYEE_ID, " +
	"    SLS_YEAR, " +
	"    SLS_DATE, " +
	"    PAY_BAND_ID, " +
	"    GRADEPAY_CODE, " +
	"    DESIGNATION_ID, " +
	"    UPDATED_BY_USER_ID, " +
	"    UPDATED_DATE, " +
	"    PROCESS_FLOW_ID " +
	"  ) " +
	"  VALUES " +
	"  ( " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    to_date(?,'dd/mm/yyyy'), " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    clock_timestamp(), " +
	"    ? " +
	"  )"  ;
	
	
	ps1=con.prepareStatement(sql);
	ps1.setInt(1, sur_slno);
	ps1.setInt(2, emp_id);
	ps1.setInt(3, slsyear);
	ps1.setString(4,slsdate);
	ps1.setString(5, paybandid);
	ps1.setInt(6, gradepaycode);
	ps1.setInt(7,0);
	ps1.setString(8, updatedby);
	ps1.setString(9, "CR");
	ps1.executeUpdate();
	
	}
	catch(Exception e)
	{
		System.out.println("Insert IN pay details : "+e);
	}
	try
	{
	sql="";
	for(int j=0;j<4;j++)
	{
		sql="";
		
		if(j==0)
		{
			payelementid="E01";
			payelementvalue=monthbasic;
			payvalue_sls=halfbasic;
		}
		else if(j ==1 )
		{
			payelementid="E05";
			payelementvalue=monthda;
			payvalue_sls=halfda;
		}
		else if(j ==2)
		{
			payelementid="E06";
			payelementvalue=monthhra;
			payvalue_sls=halfhra;
			
		}
		else if ( j ==3)
		{
			payelementid="E07";
			payelementvalue=monthcca;
			payvalue_sls=halfcca;
		}
		
		
		ps3=null;
		sql="INSERT " +
		"INTO HRM_PAY_EL_SUR_SAN_TRN " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_SLS, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID " +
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
		"    clock_timestamp(), " +
		"    ? " +
		"  )" ;
		ps3=con.prepareStatement(sql);
		ps3.setInt(1, sur_slno);
		ps3.setInt(2, emp_id);
		ps3.setInt(3, slsyear);		
		ps3.setString(4, payelementid);			
		ps3.setInt(5, payelementvalue);		
		ps3.setInt(6, payvalue_sls);
		ps3.setString(7, updatedby);
		ps3.setString(8, "CR");
		ps3.executeUpdate();

		
	}
	}
	catch(Exception e)
	{
		System.out.println("Insert IN TRN : "+e);
	}
	i++;
	
		
	}
	
	else if(command.equalsIgnoreCase("val")){

		System.out.println("hai");
		xml=xml+"<command>Validate</command>";
	int emp_id=Integer.parseInt(request.getParameter("emp_id"));
	int slsyear=Integer.parseInt(request.getParameter("slsyear"));
	System.out.println("hai1");
	String slsdate=request.getParameter("slsdate");
	String paybandid=request.getParameter("paybandid");
	int gradepaycode=Integer.parseInt(request.getParameter("gradepaycode"));
	System.out.println("hai2");
	String applieddate=request.getParameter("applieddate");
	String sanprocno=request.getParameter("sanprocno");
	String sanprocdate=request.getParameter("sanprocdate");
	int noofdaysencashed=Integer.parseInt(request.getParameter("noofdaysencashed"));
	String officername=request.getParameter("officername");
	String officerdesig=request.getParameter("officerdesig");
	int officeid=Integer.parseInt(request.getParameter("officeid"));
	String remarks=request.getParameter("remarks");
	int acct_unitid=Integer.parseInt(request.getParameter("acct_unitid"));
	
	System.out.println("hai3");
	int monthbasic=Integer.parseInt(request.getParameter("monthbasic"));
	int monthda=Integer.parseInt(request.getParameter("monthda"));
	int monthhra=Integer.parseInt(request.getParameter("monthhra"));
	int monthcca=Integer.parseInt(request.getParameter("monthcca"));
	System.out.println("ha4");
	int halfbasic=Integer.parseInt(request.getParameter("halfbasic"));
	int halfda=Integer.parseInt(request.getParameter("halfda"));
	int halfhra=Integer.parseInt(request.getParameter("halfhra"));
	int halfcca=Integer.parseInt(request.getParameter("halfcca"));
	int slsid=Integer.parseInt(request.getParameter("slsid"));
	System.out.println("hai6");
//	ps=con.prepareStatement("select max(SLS_SANCTION_ID) as sls_san_id from HRM_PAY_EL_SUR_SAN_MST");
//	rs=ps.executeQuery();
//	if(rs.next())
//	sur_slno=rs.getInt("sls_san_id")+1;
//	else
//		sur_slno=1;
	
	sur_slno=slsid;
	System.out.println("sur_slno :"+ sur_slno);
	String sql="";
	try
	{
		
		sql="delete from HRM_PAY_EL_SUR_SAN_MST where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();
		
		sql="delete from HRM_PAY_EL_SUR_PAY_DETAILS where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();

		sql="delete from HRM_PAY_EL_SUR_SAN_TRN where SLS_SANCTION_ID="+sur_slno;
		ps=con.prepareStatement(sql);
		ps.executeUpdate();
	

		


	 sql="INSERT " +
	"INTO HRM_PAY_EL_SUR_SAN_MST " +
	"  ( " +
	"    SLS_SANCTION_ID, " +
	"    EMPLOYEE_ID, " +
	"    SLS_YEAR, " +
	"    APPLIED_DATE, " +
	"    SANC_PROC_NO, " +
	"    SANC_PROC_DATE, " +
	"    NO_OF_DAYS_ENCASHED, " +
	"    PRESIDING_OFFICER_NAME, " +
	"    PRESIDING_OFFICER_DESIG, " +
	"    SANC_OFFICE_ID, " +
	"    REMARKS, " +
	"    UPDATED_BY_USER_ID, " +
	"    UPDATED_DATE, " +
	"    PROCESS_FLOW_ID, " +
	"    LINKED_TO_PROCESS_ID, " +
	"    ACCOUNTING_UNIT_ID " +
	"  ) " +
	"  VALUES " +
	"  ( " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    to_date(?,'dd/mm/yyyy') , " +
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
	"    ? " +
	"  )" ;

	ps=con.prepareStatement(sql);
	ps.setInt(1,sur_slno);
	ps.setInt(2,emp_id);
	ps.setInt(3,slsyear);
	ps.setString(4, applieddate);
	ps.setString(5, sanprocno);
	ps.setString(6, sanprocdate);
	ps.setInt(7,noofdaysencashed);
	ps.setString(8, officername);
	ps.setString(9, officerdesig);
	ps.setInt(10,officeid);
	ps.setString(11, remarks);
	ps.setString(12, updatedby);
	ps.setString(13, "FR");
	ps.setInt(14,0);
	ps.setInt(15,acct_unitid);
	ps.executeUpdate();
	}
	catch(Exception e)
	{
		System.out.println("Insert IN MST : "+e);
	}
	try
	{
	sql="";
	sql="INSERT " +
	"INTO HRM_PAY_EL_SUR_PAY_DETAILS " +
	"  ( " +
	"    SLS_SANCTION_ID, " +
	"    EMPLOYEE_ID, " +
	"    SLS_YEAR, " +
	"    SLS_DATE, " +
	"    PAY_BAND_ID, " +
	"    GRADEPAY_CODE, " +
	"    DESIGNATION_ID, " +
	"    UPDATED_BY_USER_ID, " +
	"    UPDATED_DATE, " +
	"    PROCESS_FLOW_ID " +
	"  ) " +
	"  VALUES " +
	"  ( " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    to_date(?,'dd/mm/yyyy'), " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    ?, " +
	"    clock_timestamp(), " +
	"    ? " +
	"  )"  ;
	
	
	ps1=con.prepareStatement(sql);
	ps1.setInt(1, sur_slno);
	ps1.setInt(2, emp_id);
	ps1.setInt(3, slsyear);
	ps1.setString(4,slsdate);
	ps1.setString(5, paybandid);
	ps1.setInt(6, gradepaycode);
	ps1.setInt(7,0);
	ps1.setString(8, updatedby);
	ps1.setString(9, "FR");
	ps1.executeUpdate();
	
	}
	catch(Exception e)
	{
		System.out.println("Insert IN pay details : "+e);
	}
	try
	{
	sql="";
	for(int j=0;j<4;j++)
	{
		sql="";
		
		if(j==0)
		{
			payelementid="E01";
			payelementvalue=monthbasic;
			payvalue_sls=halfbasic;
		}
		else if(j ==1 )
		{
			payelementid="E05";
			payelementvalue=monthda;
			payvalue_sls=halfda;
		}
		else if(j ==2)
		{
			payelementid="E06";
			payelementvalue=monthhra;
			payvalue_sls=halfhra;
			
		}
		else if ( j ==3)
		{
			payelementid="E07";
			payelementvalue=monthcca;
			payvalue_sls=halfcca;
		}
		
		
		ps3=null;
		sql="INSERT " +
		"INTO HRM_PAY_EL_SUR_SAN_TRN " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    PAY_ELEMENT_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH, " +
		"    PAY_ELEMENT_VALUE_SLS, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID " +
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
		"    clock_timestamp(), " +
		"    ? " +
		"  )" ;
		ps3=con.prepareStatement(sql);
		ps3.setInt(1, sur_slno);
		ps3.setInt(2, emp_id);
		ps3.setInt(3, slsyear);		
		ps3.setString(4, payelementid);			
		ps3.setInt(5, payelementvalue);		
		ps3.setInt(6, payvalue_sls);
		ps3.setString(7, updatedby);
		ps3.setString(8, "FR");
		ps3.executeUpdate();

		
	}
	}
	catch(Exception e)
	{
		System.out.println("Insert IN TRN : "+e);
	}
	i++;
	
		
	}
	if(i>0)
		xml=xml+"<flag>success</flag>";
	else
		xml=xml+"<flag>failure</flag>";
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
