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
import java.util.Calendar;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class hrm_pay_emp_SLS_Updation extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
	
	Connection con = null;
	ResultSet result = null,rs=null,rs1=null;
	PreparedStatement ps = null,ps1=null,ps2=null,ps3=null;
	int cnt=0;
	PrintWriter out=response.getWriter();
	String command = "";
	String xml = "";
	int SLNO;
	String [] employee_id; 	String [] lastAvailDate; 	String [] AppliedDate;
	String [] SLSDate; 		String [] nodays; 			String [] paybandcode;
	String [] gradpaycode; 	String [] basicfull; 		String [] dafull;
	String [] hrafull; 		String [] ccafull; 			String [] totperfull;
	
	String [] nodaysfull; 	String [] totalfull; 		String [] basichalf;
	String [] dahalf; 		String [] hrahalf; 			String [] ccahalf;
	String [] totperhalf; 	String [] nodayshalf; 		String [] totalhalf;
	String [] SLSAMT;		String [] hillfull;			String [] hillhalf; 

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
	 command=request.getParameter("command");
try{
int i=0;

	
	int sur_slno =0 ;
	String payelementid = "";
	int payvalue_sls =0 ;
	int payelementvalue = 0;
	
	if(command.equalsIgnoreCase("getemployee")){
		xml=xml+"<command>getemployee</command>";
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		String pay_group_id=request.getParameter("pay_group_id");
		int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
		
		String sql="SELECT emp_name, " +
		"  DESIGNATION, " +
		"  DECODE(LAST_SURRENDER_DATE,NULL,'nodate',TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') )AS last_sur_date , " +
		"  details ,DECODE(IS_NEWLY_JOINED,NULL,'N', IS_NEWLY_JOINED ) as IS_NEWLY_JOINED , " +
		"  DECODE(SURRENDER_DATE,NULL,'nodate',TO_CHAR(SURRENDER_DATE,'dd/mm/yyyy') )AS SURRENDER_DATE ,flag " +
		"FROM " +
		"  (SELECT min(flag)as flag, employee_id " +
		"  FROM " +
		"    (SELECT employee_id ,0 as flag" +
		"    FROM hrm_pay_bill_group_emp_link " +
		"    WHERE accounting_for_office_id="+acc_off_id+" " +
		"    AND pay_bill_group_id         ='"+pay_group_id+"' " +
		"    AND employee_id               ="+emp_id+" " +
		"    UNION " +
		"    SELECT employee_id ,1 as flag" +
		"    FROM hrm_pay_detached_emp_mst " +
		"    WHERE detachment_id= " +
		"      (SELECT MAX(detachment_id) " +
		"      FROM hrm_pay_detached_emp_mst " +
		"      WHERE employee_id="+emp_id+" " +
		"      ) " +
		"    AND office_id="+acc_off_id+" " +
		"    ) GROUP BY employee_id " +
		"  )mst " +
		"LEFT OUTER JOIN " +
		"  (SELECT LAST_SURRENDER_DATE, " +
		"    EMPLOYEE_ID,IS_NEWLY_JOINED " +
		"  FROM HRM_PAY_EL_SUR_MST " +
		"  WHERE employee_id="+emp_id+" " +
		"  )sur " +
		"ON mst.employee_id=mst.employee_id " +
		"LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID, " +
		"    SURRENDER_DATE " +
		"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  WHERE SLS_SANCTION_ID= " +
		"    (SELECT MAX(SLS_SANCTION_ID) " +
		"    FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"    WHERE employee_id ="+emp_id+" " +
		"    ) " +
		"  )surr " +
		"ON surr.employee_id=mst.employee_id " +
		"JOIN " +
		"  (SELECT employee_id, " +
		"    EMPLOYEE_INITIAL " +
		"    || '.' " +
		"    || employee_name AS emp_name , " +
		"    DESIGNATION " +
		"  FROM VIEW_EMPLOYEE2 " +
		"  )emp " +
		"ON emp.employee_id=mst.employee_id " +
		"LEFT OUTER JOIN " +
		"  (SELECT COUNT(*) AS details, " +
		"    1              AS sel " +
		"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  WHERE employee_id    ="+emp_id+" " +
		"  AND PROCESS_FLOW_ID <> 'FR' " +
		"  GROUP BY 1 " +
		"  ) cnt " +
		"ON cnt.sel=1"  ;
		
		System.out.println(sql);
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			String slsdate=rs.getString("SURRENDER_DATE");
			if(slsdate.equalsIgnoreCase("nodate"))
			{
				slsdate=rs.getString("last_sur_date");
				System.out.println(slsdate+"--->");
			}
			xml=xml+"<employee_name>"+rs.getString("emp_name")+"</employee_name>";
			xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
			xml=xml+"<last_sur_date>"+slsdate+"</last_sur_date>";
			xml=xml+"<details>"+rs.getInt("details")+"</details>";
			xml=xml+"<IS_NEWLY_JOINED>"+rs.getString("IS_NEWLY_JOINED")+"</IS_NEWLY_JOINED>";
			
			xml=xml+"<empstatus>"+rs.getInt("flag")+"</empstatus>";
			i++;
		}
		
	}
	
	else if(command.equalsIgnoreCase("getDetails"))
	{
		xml=xml+"<command>getDetails</command>";
		int sls_id=Integer.parseInt(request.getParameter("sls_id"));
		
		int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
		
		String sql="SELECT SLS_SANCTION_ID, " +
		"  SAN_PROCEEDINGS_NO, " +
		"  to_char(SAN_PROCEEDINGS_DATE,'dd/mm/yyyy') as SAN_PROCEEDINGS_DATE , " +
		"  PRESIDING_OFFICER_PRE, " +
		"  PRESIDING_OFFICER_NAME, " +
		"  PRESIDING_OFFICER_SUF, " +
		"  PRESIDING_OFFICER_DESIG, " +
		"  PRESIDING_OFFICER_PLACE, " +
		"  PROCEEDINGS_SUBJECT, " +
		"  PROCEEDINGS_REF, " +
		"  COPY_TO, " +
		"  DRAWING_OFFICER, " +
		"  TREASURY_DETAILS, " +
		"  FWD_AUTH_DESIGNATION, " +
		"  FWD_AUTH_OFFICER_NAME, " +
		"  REMARKS " +
		"FROM HRM_PAY_SLS_SAN_MST_NEW " +
		"WHERE ACCOUNTING_OFFICE_ID="+acc_off_id+" " +
		"AND SLS_SANCTION_ID       ="+sls_id+"";
		
		ps=con.prepareStatement(sql);
		System.out.println("sql is-->"+sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			xml=xml+"<SAN_PROCEEDINGS_NO>"+rs.getString("SAN_PROCEEDINGS_NO")+"</SAN_PROCEEDINGS_NO>";
			xml=xml+"<SAN_PROCEEDINGS_DATE>"+rs.getString("SAN_PROCEEDINGS_DATE")+"</SAN_PROCEEDINGS_DATE>";
			xml=xml+"<PRESIDING_OFFICER_PRE>"+rs.getString("PRESIDING_OFFICER_PRE")+"</PRESIDING_OFFICER_PRE>";
			xml=xml+"<PRESIDING_OFFICER_NAME>"+rs.getString("PRESIDING_OFFICER_NAME")+"</PRESIDING_OFFICER_NAME>";
			xml=xml+"<PRESIDING_OFFICER_SUF>"+rs.getString("PRESIDING_OFFICER_SUF")+"</PRESIDING_OFFICER_SUF>";
			xml=xml+"<PRESIDING_OFFICER_DESIG>"+rs.getString("PRESIDING_OFFICER_DESIG")+"</PRESIDING_OFFICER_DESIG>";
			xml=xml+"<PRESIDING_OFFICER_PLACE>"+rs.getString("PRESIDING_OFFICER_PLACE")+"</PRESIDING_OFFICER_PLACE>";
			xml=xml+"<PROCEEDINGS_SUBJECT>"+rs.getString("PROCEEDINGS_SUBJECT")+"</PROCEEDINGS_SUBJECT>";
			xml=xml+"<PROCEEDINGS_REF>"+rs.getString("PROCEEDINGS_REF")+"</PROCEEDINGS_REF>";
			xml=xml+"<COPY_TO>"+rs.getString("COPY_TO")+"</COPY_TO>";
			xml=xml+"<DRAWING_OFFICER>"+rs.getString("DRAWING_OFFICER")+"</DRAWING_OFFICER>";
			xml=xml+"<TREASURY_DETAILS>"+rs.getString("TREASURY_DETAILS")+"</TREASURY_DETAILS>";
			xml=xml+"<FWD_AUTH_DESIGNATION>"+rs.getString("FWD_AUTH_DESIGNATION")+"</FWD_AUTH_DESIGNATION>";
			xml=xml+"<FWD_AUTH_OFFICER_NAME>"+rs.getString("FWD_AUTH_OFFICER_NAME")+"</FWD_AUTH_OFFICER_NAME>";
			xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
			
			cnt++;
		}
		
		sql="SELECT MST.EMPLOYEE_ID                 AS EMPLOYEE_ID , " +
		"  TO_CHAR(APPLIED_DATE,'dd/mm/yyyy')   AS APPLIED_DATE, " +
		"  TO_CHAR(SURRENDER_DATE,'dd/mm/yyyy') AS SURRENDER_DATE, " +
		"  NO_OF_DAYS_ENCASHED , " +
		"  PAYBAND , " +
		"  PAYBANDNAME, " +
		"  GRADEPAY_CODE , " +
		"  GRADEPAY , " +
		"  BASICFULL , " +
		"  BASICHALF , " +
		"  DAFULL , " +
		"  DAHALF , " +
		"  HRAFULL , " +
		"  HRAHALF, " +
		"  CCAFULL, " +
		"  CCAHALF , " +
		"  HILLFULL, " +
		"  HILLHALF , " +
		"  TOTFULL, " +
		"  TOTHALF , " +
		"  EMPNAME, " +
		"  DESIGNATION , " +
		"  LAST_SURRENDER_DATE " +
		"FROM " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    APPLIED_DATE, " +
		"    SURRENDER_DATE, " +
		"    NO_OF_DAYS_ENCASHED " +
		"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  WHERE SLS_SANCTION_ID="+sls_id+" " +
		"  )MST " +
		"JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    SLS_DATE, " +
		"    PAY_BAND_ID, " +
		"    GRADEPAY_CODE " +
		"  FROM HRM_PAY_SLS_PAY_DETAILS_NEW " +
		"  )PAY " +
		"ON PAY.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND PAY.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT PAY_BAND_CODE AS PAYBAND, " +
		"    START_BASIC " +
		"    || ' - ' " +
		"    || END_BASIC AS PAYBANDNAME " +
		"  FROM HRM_PAY_BAND_MST " +
		"  )BAND " +
		"ON BAND.PAYBAND=PAY.PAY_BAND_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT GRADEPAY_CODE, GRADEPAY FROM HRM_PAY_GRADEPAY_MST " +
		"  )GRAD " +
		"ON GRAD.GRADEPAY_CODE=PAY.GRADEPAY_CODE " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH AS BASICFULL, " +
		"    PAY_ELEMENT_VALUE_SLS   AS BASICHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  WHERE PAY_ELEMENT_ID='E01' " +
		"  )BASIC " +
		"ON BASIC.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND BASIC.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH AS DAFULL, " +
		"    PAY_ELEMENT_VALUE_SLS   AS DAHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  WHERE PAY_ELEMENT_ID='E05' " +
		"  )DA " +
		"ON DA.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND DA.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH AS HRAFULL, " +
		"    PAY_ELEMENT_VALUE_SLS   AS HRAHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  WHERE PAY_ELEMENT_ID='E06' " +
		"  )HRA " +
		"ON HRA.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND HRA.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH AS CCAFULL, " +
		"    PAY_ELEMENT_VALUE_SLS   AS CCAHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  WHERE PAY_ELEMENT_ID='E07' " +
		"  )CCA " +
		"ON CCA.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND CCA.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    PAY_ELEMENT_VALUE_MONTH AS HILLFULL, " +
		"    PAY_ELEMENT_VALUE_SLS   AS HILLHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  WHERE PAY_ELEMENT_ID='E19' " +
		"  )HILL " +
		"ON HILL.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND HILL.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SUM(PAY_ELEMENT_VALUE_MONTH) AS TOTFULL, " +
		"    SUM(PAY_ELEMENT_VALUE_SLS)   AS TOTHALF " +
		"  FROM HRM_PAY_SLS_SAN_TRN_NEW " +
		"  GROUP BY SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID " +
		"  )TOT " +
		"ON TOT.SLS_SANCTION_ID=MST.SLS_SANCTION_ID " +
		"AND TOT.EMPLOYEE_ID   =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID, " +
		"    EMPLOYEE_NAME " +
		"    || ' . ' " +
		"    || EMPLOYEE_INITIAL AS EMPNAME, " +
		"    DESIGNATION " +
		"  FROM VIEW_EMPLOYEE2 " +
		"  )EMP " +
		"ON EMP.EMPLOYEE_ID =MST.EMPLOYEE_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID, " +
		"    TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy') AS LAST_SURRENDER_DATE " +
		"  FROM HRM_PAY_EL_SUR_MST " +
		"  )SUR " +
		"ON SUR.EMPLOYEE_ID =MST.EMPLOYEE_ID " +
		"ORDER BY EMPLOYEE_ID";
		
		ps=con.prepareStatement(sql);
		
		System.out.println("sql 2 is===>"+sql);
		rs=ps.executeQuery();
		while(rs.next())
		{
			xml=xml+"<COUNT>";
			xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
			xml=xml+"<APPLIED_DATE>"+rs.getString("APPLIED_DATE")+"</APPLIED_DATE>";
			xml=xml+"<SURRENDER_DATE>"+rs.getString("SURRENDER_DATE")+"</SURRENDER_DATE>";
			xml=xml+"<NO_OF_DAYS_ENCASHED>"+rs.getInt("NO_OF_DAYS_ENCASHED")+"</NO_OF_DAYS_ENCASHED>";
			xml=xml+"<PAYBAND>"+rs.getString("PAYBAND")+"</PAYBAND>";
			xml=xml+"<PAYBANDNAME>"+rs.getString("PAYBANDNAME")+"</PAYBANDNAME>";
			xml=xml+"<GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
			xml=xml+"<GRADEPAY>"+rs.getString("GRADEPAY")+"</GRADEPAY>";
			xml=xml+"<BASICFULL>"+rs.getInt("BASICFULL")+"</BASICFULL>";
			xml=xml+"<BASICHALF>"+rs.getInt("BASICHALF")+"</BASICHALF>";
			xml=xml+"<DAFULL>"+rs.getInt("DAFULL")+"</DAFULL>";
			xml=xml+"<DAHALF>"+rs.getInt("DAHALF")+"</DAHALF>";
			xml=xml+"<HRAFULL>"+rs.getInt("HRAFULL")+"</HRAFULL>";
			xml=xml+"<HRAHALF>"+rs.getInt("HRAHALF")+"</HRAHALF>";
			xml=xml+"<CCAFULL>"+rs.getInt("CCAFULL")+"</CCAFULL>";
			xml=xml+"<CCAHALF>"+rs.getInt("CCAHALF")+"</CCAHALF>";
			xml=xml+"<HILLFULL>"+rs.getInt("HILLFULL")+"</HILLFULL>";
			xml=xml+"<HILLHALF>"+rs.getInt("HILLHALF")+"</HILLHALF>";
			xml=xml+"<TOTFULL>"+rs.getInt("TOTFULL")+"</TOTFULL>";
			xml=xml+"<TOTHALF>"+rs.getInt("TOTHALF")+"</TOTHALF>";
			xml=xml+"<EMPNAME>"+rs.getString("EMPNAME")+"</EMPNAME>";
			xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
			xml=xml+"<LAST_SURRENDER_DATE>"+rs.getString("LAST_SURRENDER_DATE")+"</LAST_SURRENDER_DATE>";
			String dates=rs.getString("SURRENDER_DATE");
			String[] val;
			val=dates.split("/");
			Calendar calendar = Calendar.getInstance();
			
			calendar.set(Integer.parseInt(val[2]), Integer.parseInt(val[1])-1, Integer.parseInt(val[0]));
			int days = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
			xml=xml+"<DAYSINMONTH>"+days+"</DAYSINMONTH>";
			xml=xml+"</COUNT>";
			i++;
		}
		if(cnt>0)
		{
			xml=xml+"<flag>success</flag>";
			
				
		}
		else
		{
			xml=xml+"<flag>failure</flag>";
		}
	
		
	}
	else if(command.equalsIgnoreCase("addvalues"))
	{
		xml=xml+"<command>addvalues</command>";
		
		int acc_unit_id=Integer.parseInt(request.getParameter("acc_unit_id"));
		int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
		String pay_bill_Group_id=request.getParameter("pay_bill_Group_id");
		String sls_proc_no=request.getParameter("sls_proc_no");
		String sls_proc_date=request.getParameter("sls_proc_date");
		String proc_officer_pre=request.getParameter("proc_officer_pre");
		String proc_officer_name=request.getParameter("proc_officer_name");
		String proc_officer_suf=request.getParameter("proc_officer_suf");
		String proc_officer_desig=request.getParameter("proc_officer_desig");
		String place=request.getParameter("place");
		String subject=request.getParameter("subject");
		String reference=request.getParameter("reference");
		String copy_to=request.getParameter("copy_to");
		String drawing_officer=request.getParameter("drawing_officer");
		String treasury_office=request.getParameter("treasury_office");	
		String fwd_auth_name=request.getParameter("fwd_auth_name");
		String fwd_auth_desig=request.getParameter("fwd_auth_desig");
		String remarks=request.getParameter("remarks");		
		String flowid=request.getParameter("flowid");		
		int SLN=Integer.parseInt(request.getParameter("SLNO"));
		employee_id=request.getParameterValues("employee_id");
		lastAvailDate=request.getParameterValues("lastAvailDate");
		AppliedDate=request.getParameterValues("AppliedDate");
		SLSDate=request.getParameterValues("SLSDate");
		nodays=request.getParameterValues("nodays");
		paybandcode=request.getParameterValues("paybandcode");
		gradpaycode=request.getParameterValues("gradpaycode");
		basicfull=request.getParameterValues("basicfull");
		dafull=request.getParameterValues("dafull");
		hrafull=request.getParameterValues("hrafull");
		ccafull=request.getParameterValues("ccafull");
		totperfull=request.getParameterValues("totperfull");
		nodaysfull=request.getParameterValues("nodaysfull");
		totalfull=request.getParameterValues("totalfull");
		basichalf=request.getParameterValues("basichalf");
		dahalf=request.getParameterValues("dahalf");
		hrahalf=request.getParameterValues("hrahalf");
		
		ccahalf=request.getParameterValues("ccahalf");
		totperhalf=request.getParameterValues("totperhalf");
		nodayshalf=request.getParameterValues("nodayshalf");
		totalhalf=request.getParameterValues("totalhalf");
		SLSAMT=request.getParameterValues("SLSAMT");
		
		hillfull=request.getParameterValues("hillfull");
		hillhalf=request.getParameterValues("hillhalf");
		
		SLNO=0;
		if(SLN==0)
		{
		String sql1=" SELECT MAX(SLS_SANCTION_ID) as SLNO FROM HRM_PAY_SLS_SAN_MST_NEW " ;
		ps=con.prepareStatement(sql1);
		rs=ps.executeQuery();
		if(rs.next())
		{
			SLNO =rs.getInt("SLNO");
		}
		SLNO =SLNO+1;
		
		try
		{
		String  sql="INSERT " +
		"INTO HRM_PAY_SLS_SAN_MST_NEW " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    SAN_PROCEEDINGS_NO, " +
		"    SAN_PROCEEDINGS_DATE, " +
		"    PRESIDING_OFFICER_PRE, " +
		"    PRESIDING_OFFICER_NAME, " +
		"    PRESIDING_OFFICER_SUF, " +
		"    PRESIDING_OFFICER_DESIG, " +
		"    PRESIDING_OFFICER_PLACE, " +
		"    PROCEEDINGS_SUBJECT, " +
		"    PROCEEDINGS_REF, " +
		"    COPY_TO, " +
		"    DRAWING_OFFICER, " +
		"    TREASURY_DETAILS, " +
		"    FWD_AUTH_DESIGNATION, " +
		"    FWD_AUTH_OFFICER_NAME, " +
		"    REMARKS, " +
		"    UPDATED_BY_USER_ID, " +
		"    UPDATED_DATE, " +
		"    PROCESS_FLOW_ID, " +
		"    ACCOUNTING_UNIT_ID, " +
		"    ACCOUNTING_OFFICE_ID " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    to_date(?,'dd/mm/yyyy'), " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		
		"    clock_timestamp(), " +
		"    '"+flowid+"', " +
		"    ?, " +
		"    ? " +
		"  )" ;

		ps=null;
		
		ps=con.prepareStatement(sql);
		ps.setInt(1,SLNO);
		ps.setString(2,sls_proc_no );
		ps.setString(3,sls_proc_date );
		ps.setString(4,proc_officer_pre );
		ps.setString(5,proc_officer_name );
		ps.setString(6,proc_officer_suf );
		ps.setString(7,proc_officer_desig );
		ps.setString(8,place );
		ps.setString(9,subject );
		ps.setString(10,reference );
		ps.setString(11,copy_to );
		ps.setString(12,drawing_officer );
		ps.setString(13,treasury_office );
		ps.setString(14,fwd_auth_desig );
		ps.setString(15,fwd_auth_name );
		ps.setString(16,remarks );
		ps.setString(17,updatedby );
		ps.setInt(18,acc_unit_id);
		ps.setInt(19,acc_off_id);
		i=ps.executeUpdate();
		}
		catch(Exception e)
		{
			
		}
		
		}
		else
		{
			SLNO=SLN;
			String sql1="UPDATE HRM_PAY_SLS_SAN_MST_NEW " +
			"SET SAN_PROCEEDINGS_NO    = ? , " +
			"  SAN_PROCEEDINGS_DATE    = to_date(?,'dd/mm/yyyy') , " +
			"  PRESIDING_OFFICER_PRE   = ? , " +
			"  PRESIDING_OFFICER_NAME  = ? , " +
			"  PRESIDING_OFFICER_SUF   = ? , " +
			"  PRESIDING_OFFICER_DESIG = ? , " +
			"  PRESIDING_OFFICER_PLACE = ? , " +
			"  PROCEEDINGS_SUBJECT     = ? , " +
			"  PROCEEDINGS_REF         = ? , " +
			"  COPY_TO                 = ? , " +
			"  DRAWING_OFFICER         = ? , " +
			"  TREASURY_DETAILS        = ? , " +
			"  FWD_AUTH_DESIGNATION    = ? , " +
			"  FWD_AUTH_OFFICER_NAME   = ? , " +
			"  REMARKS                 = ? , " +
			"  UPDATED_BY_USER_ID      = ? , " +
			"  UPDATED_DATE            = clock_timestamp() , " +
			"  PROCESS_FLOW_ID         = '"+flowid+"' , " +
			"  ACCOUNTING_UNIT_ID      = ? , " +
			"  ACCOUNTING_OFFICE_ID    = ? " +
			"WHERE SLS_SANCTION_ID     = ?";
			ps=con.prepareStatement(sql1);
			
			
			ps.setString(1,sls_proc_no );
			ps.setString(2,sls_proc_date );
			ps.setString(3,proc_officer_pre );
			ps.setString(4,proc_officer_name );
			ps.setString(5,proc_officer_suf );
			ps.setString(6,proc_officer_desig );
			ps.setString(7,place );
			ps.setString(8,subject );
			ps.setString(9,reference );
			ps.setString(10,copy_to );
			ps.setString(11,drawing_officer );
			ps.setString(12,treasury_office );
			ps.setString(13,fwd_auth_desig );
			ps.setString(14,fwd_auth_name );
			ps.setString(15,remarks );
			ps.setString(16,updatedby );
			ps.setInt(17,acc_unit_id);
			ps.setInt(18,acc_off_id);
			ps.setInt(19,SLNO);
			int k=ps.executeUpdate();
			
			sql1="DELETE FROM HRM_PAY_SLS_SAN_EMP_DET_NEW WHERE SLS_SANCTION_ID="+SLNO;
			ps=con.prepareStatement(sql1);
			k=ps.executeUpdate();
			
			sql1="DELETE FROM HRM_PAY_SLS_PAY_DETAILS_NEW WHERE SLS_SANCTION_ID="+SLNO;
			ps=con.prepareStatement(sql1);
			k=ps.executeUpdate();
			
			sql1="DELETE FROM HRM_PAY_SLS_SAN_TRN_NEW WHERE SLS_SANCTION_ID="+SLNO;
			ps=con.prepareStatement(sql1);
			k=ps.executeUpdate();
		}
		String sql="";
	
		
		for(int j=0;j<employee_id.length;j++)
		{
			
			try
			{
			int syear=0;
			try
			{
			String dates [];
			dates=SLSDate[j].split("/");
			syear=Integer.parseInt(dates[2]);
			}
			catch(Exception e)
			{
				System.out.println("syear ERROR:" +e);
			}
			
			try
			{
		sql="INSERT " +
		"INTO HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    APPLIED_DATE, " +
		"    SURRENDER_DATE, " +
		"    NO_OF_DAYS_ENCASHED, " +
		"    REMARKS, " +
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
		"    to_date(?,'dd/mm/yyyy'), " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    clock_timestamp(), " +
		"    '"+flowid+"' " +
		"  )" ;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, AppliedDate[j]);
		ps.setString(5, SLSDate[j]);
		ps.setInt(6, Integer.parseInt(nodays[j]));
		ps.setString(7, "");
		ps.setString(8, updatedby);
		i=ps.executeUpdate();
			}
			catch(Exception e)
			{
				
			}
		
		
		try
		{
		sql="INSERT " +
		"INTO HRM_PAY_SLS_PAY_DETAILS_NEW " +
		"  ( " +
		"    SLS_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    SLS_YEAR, " +
		"    SLS_DATE, " +
		"    PAY_BAND_ID, " +
		"    GRADEPAY_CODE, " +
		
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
		
		"    clock_timestamp(), " +
		"    '"+flowid+"' " +
		"  )" ;
		
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, SLSDate[j]);
		ps.setString(5, paybandcode[j]);
		ps.setString(6, gradpaycode[j]);
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		}
		catch(Exception e)
		{
			
		}
		
		try
		{
		sql="INSERT " +
		"INTO HRM_PAY_SLS_SAN_TRN_NEW " +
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
		"    '"+flowid+"' " +
		"  )" ;
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, "E01");
		ps.setInt(5, Integer.parseInt(basicfull[j]));
		ps.setInt(6, Integer.parseInt(basichalf[j]));
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, "E05");
		ps.setInt(5, Integer.parseInt(dafull[j]));
		ps.setInt(6, Integer.parseInt(dahalf[j]));
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, "E06");
		ps.setInt(5, Integer.parseInt(hrafull[j]));
		ps.setInt(6, Integer.parseInt(hrahalf[j]));
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, "E07");
		ps.setInt(5, Integer.parseInt(ccafull[j]));
		ps.setInt(6, Integer.parseInt(ccahalf[j]));
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		
		ps=null;
		ps=con.prepareStatement(sql);
		ps.setInt(1, SLNO);
		ps.setInt(2, Integer.parseInt(employee_id[j]));
		ps.setInt(3, syear);
		ps.setString(4, "E19");
		ps.setInt(5, Integer.parseInt(hillfull[j]));
		ps.setInt(6, Integer.parseInt(hillhalf[j]));
		ps.setString(7, updatedby);
		i=ps.executeUpdate();
		
		
		}
		catch(Exception e)
		{
			
		}
		
		
		}
		
		catch(Exception e)
		{
			
		}
		}
		
		
	}
	else if(command.equalsIgnoreCase("getbasic"))
	{
		
		xml=xml+"<command>GetBasic</command>";
		int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		int count_days=Integer.parseInt(request.getParameter("count_days"));
		int syear=Integer.parseInt(request.getParameter("syear"));
		int smonth=Integer.parseInt(request.getParameter("smonth"));
		int total_days1=Integer.parseInt(request.getParameter("total_days"));
		String slscod=request.getParameter("slscod");
		System.out.println(slscod);
		int basic=0,dearallow=0,hraamt=0,ccaamt=0,entry=0,hillamt=0;
		int total_days=30;
		String sql="",sql1="",sql2="",sql3="",sql4="";
		
		int yr=syear;
		sql="select SALARY_YEAR,SALARY_MONTH from HRM_PAY_LASTPAY_DRAWN_MST WHERE EMPLOYEE_ID="+emp_id;
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			syear=rs.getInt("SALARY_YEAR");
			smonth=rs.getInt("SALARY_MONTH");
		}
		
		sql=" SELECT hrm_pay_get_basic("+emp_id+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
		System.out.println("Basic : "+sql);
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			basic=rs.getInt("val");
		}
		ps=null;
		rs=null;
		
		sql=   " SELECT hrm_pay_get_da_amt_new_encash ("+emp_id+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
		System.out.println("" + sql);
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			dearallow=rs.getInt("val");
		System.out.println("hrm_pay_get_da_amt_new_encash --------------->"+dearallow);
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
		
		sql=" select coalesce(hrm_pay_get_hill_amt_sls("+emp_id+","+syear+","+smonth+"),0) as hillvalue from dual";
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			hillamt=rs.getInt("hillvalue");
		}
		ps=null;
		rs=null;
		
		
		sql1="select count(*) as cnt from HRM_PAY_SLS_SAN_EMP_DET_NEW where employee_id="+emp_id+" and SLS_YEAR="+yr;
		ps=con.prepareStatement(sql1);
		rs=ps.executeQuery();
		if(rs.next())
		{
			entry=rs.getInt("cnt");
		}
		
		int totalamount=basic+dearallow+hraamt+ccaamt+hillamt;
		float perday=totalamount/total_days;
		float slstot=perday*count_days;
		
		float test=((float)basic* (float)count_days)/(float)total_days;
		System.out.println("the value "+test);
		int halfbasic=(int) Math.round(test);
		
		int halfda=(int) Math.round(((float)dearallow*(float)count_days)/(float)total_days);

		int halfhra=(int) Math.round(((float)hraamt*(float)count_days)/(float)total_days);
		System.out.println("Hra amount =" +halfhra);
		int halfcca=(int) Math.round(((float)ccaamt*(float)count_days)/(float)total_days);
		int halfhill=(int) Math.round(((float)hillamt*(float)count_days)/(float)total_days);
		int halftotal=halfbasic+halfda+halfhra+halfcca+halfhill;
		float halfperday=slstot/count_days;
	    System.out.println("half per day "+halfperday);
	    
//	    xml=xml+"<flag>success</flag>";
		  
        xml=xml+"<entry>" +entry+ "</entry>";
	
	     xml=xml+"<basic>" +basic+ "</basic>";
		 xml=xml+"<da>" +dearallow+ "</da>";
		 xml=xml+"<hra>" +hraamt+ "</hra>";
		 xml=xml+"<cca>" +ccaamt+ "</cca>";
		 xml=xml+"<hill>" +hillamt+ "</hill>";
		 xml=xml+"<totalamt>" +totalamount+ "</totalamt>";
		 xml=xml+"<perday>" +perday+ "</perday>";
		 xml=xml+"<slstot>" +slstot+ "</slstot>";	
		 
		 
		 xml=xml+"<halfbasic>" +halfbasic+ "</halfbasic>";
		 xml=xml+"<halfda>" +halfda+ "</halfda>";
		 xml=xml+"<halfhra>" +halfhra+ "</halfhra>";
		 xml=xml+"<halfcca>" +halfcca+ "</halfcca>";
		 xml=xml+"<halfhill>" +halfhill+ "</halfhill>";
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
