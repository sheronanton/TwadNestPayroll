package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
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
public class hrm_pay_arrear_emp_earn_upd_7th extends HttpServlet {
	String command = "";
	String xml = "";
	
	String [] syear;
	String [] smonth;
	String [] prd_slno;
	String [] element_id;
	String [] pay_due;
	String [] pay_drawn;
	String [] pay_diff; 
	String [] monthly_pay;
	String [] type;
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
		ResultSet res=null;
		ResultSet rs=null;
		PreparedStatement ps = null,pss=null,psss=null;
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
        System.out.println("welcome");
        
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
	
		 System.out.println("welcome"+command);
	try{
		xml="";
		xml="<response>";
		
		if(command.equalsIgnoreCase("getEmployee_details"))
		{
			xml=xml+"<command>getEmployee_details</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int knt=0;
			cnt=0;
			int cnt1=0;
			try{
				String s="select count(1) as cnt from hrm_pay_fixation_7th where employee_id=?";
				ps=con.prepareStatement(s);
				ps.setInt(1, emp_id);
				rs=ps.executeQuery();
				if(rs.next()){
					cnt1=rs.getInt("cnt");
					  
				}
				if(cnt1==0)
					 xml=xml+"<flag>noteligible</flag>";
			}
			catch(Exception es){
				  xml=xml+"<flag>noteligible</flag>";
			}
			
			if(cnt1 > 0){
			String sql="SELECT employee_id, " +
			"  emp_name, " +
			"  designation, " +
			"  DECODE(emp,NULL,'N','Y') AS flag " +
			"FROM " +
			"  (SELECT employee_id, " +
			"    employee_initial " +
			"    || '.' " +
			"    || employee_name AS emp_name, " +
			"    designation " +
			"  FROM view_employee2 " +
			"  WHERE employee_id="+emp_id+" " +
			"  )mst " +
			"LEFT OUTER JOIN " +
			"  (SELECT employee_id AS emp FROM hrm_mst_emp_cps_link " +
			"  )cps " +
			"ON cps.emp=mst.employee_id";
			System.out.println(sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				xml=xml+"<emp_name>"+rs.getString("emp_name")+"</emp_name>";
				xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
				xml=xml+"<emptype>"+rs.getString("flag")+"</emptype>";
				cnt++;
			}
			
			sql="";
			
			sql="  SELECT Max(PAY_ARREAR_SANCTION_ID) as aaa FROM HRM_PAY_ARREAR_SANC_MST_7TH WHERE EMPLOYEE_ID  ="+emp_id+" AND PROCESS_FLOW_ID='FR' " ;
			
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				System.out.println("the output that comes in the middle--->"+rs.getInt("aaa")+"---emp_id---"+emp_id);
			}
			
			sql="";
			
			sql="SELECT EMPLOYEE_ID, " +
			"  PAY_ARREAR_SANCTION_ID, " +
			"  SAN_PROCEEDING_NO, " +
			"  to_char(SAN_PROCEEDING_DATE,'dd/mm/yyyy') as SAN_PROCEEDING_DATE, " +
			"  SAN_PROCEEDING_OFFICE_ID, " +
			"  ARREAR_DESCRIPTION, " +
			"  to_char(ARREAR_EFFECT_FROM_DATE,'dd/mm/yyyy') as ARREAR_EFFECT_FROM_DATE, " +
			"  to_char(ARREAR_EFFECT_TO_DATE,'dd/mm/yyyy') as ARREAR_EFFECT_TO_DATE " +
			"FROM HRM_PAY_ARREAR_SANC_MST_7TH " +
			"WHERE EMPLOYEE_ID         ="+emp_id+" " +
			"AND PROCESS_FLOW_ID       ='FR' " +
			"AND PAY_ARREAR_SANCTION_ID in  " +
			"  (SELECT MAX(PAY_ARREAR_SANCTION_ID)  " +
			"  FROM HRM_PAY_ARREAR_SANC_MST_7TH  " +
			"  WHERE EMPLOYEE_ID  ="+emp_id+"  " +
			"  AND PROCESS_FLOW_ID='FR' " +
			"  )";
			ps=null;
			System.out.println(sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				xml=xml+"<PAY_ARREAR_SANCTION_ID>"+rs.getInt("PAY_ARREAR_SANCTION_ID")+"</PAY_ARREAR_SANCTION_ID>";
				xml=xml+"<SAN_PROCEEDING_NO>"+rs.getString("SAN_PROCEEDING_NO")+"</SAN_PROCEEDING_NO>";
				xml=xml+"<SAN_PROCEEDING_DATE>"+rs.getString("SAN_PROCEEDING_DATE")+"</SAN_PROCEEDING_DATE>";
				xml=xml+"<SAN_PROCEEDING_OFFICE_ID>"+rs.getInt("SAN_PROCEEDING_OFFICE_ID")+"</SAN_PROCEEDING_OFFICE_ID>";
				xml=xml+"<ARREAR_DESCRIPTION>"+rs.getString("ARREAR_DESCRIPTION")+"</ARREAR_DESCRIPTION>";
				xml=xml+"<ARREAR_EFFECT_FROM_DATE>"+rs.getString("ARREAR_EFFECT_FROM_DATE")+"</ARREAR_EFFECT_FROM_DATE>";
				xml=xml+"<ARREAR_EFFECT_TO_DATE>"+rs.getString("ARREAR_EFFECT_TO_DATE")+"</ARREAR_EFFECT_TO_DATE>";
				knt++;
			}
			
			
			if(cnt>0 && knt >0)
				xml=xml+"<flag>success</flag>";
			else if(cnt>0 && knt==0)
				xml=xml+"<flag>entry</flag>";
			else if(cnt==0)
				xml=xml+"<flag>emp</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			}
			
		}
		else if(command.equalsIgnoreCase("getPeriod"))
		{
			xml=xml+"<command>getPeriod</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int san_id=Integer.parseInt(request.getParameter("san_id"));
			int knt=0;
			cnt=0;
			
			String sql="";
			try{
			sql="SELECT Mst.Salary_Year AS Sal_Yr, " +
					"  Mst.Salary_Month     AS Sal_Mnth , " +
					"  Knt , " +
					"  Mst.Rep_Perd_Slno AS Prd, " +
					"  Mst.Salary_Month, " +
					"  DECODE(Mst.Salary_Month,1,'JAN',2,'FEB',3,'MAR',4,'APR',5,'MAY',6,'JUN',7,'JUL',8,'AUG',9,'SEP',10,'OCT',11,'NOV',12,'DEC') " +
					"  || ' - ' " +
					"  || Mst.Salary_Year AS Sal_Yr_Month , " +
					"  Mst.Rep_Perd_Slno " +
					"  || ' - ' " +
					"  || Rep_Perd_From_Date " +
					"  || ' - ' " +
					"  || Rep_Perd_To_Date AS Rep_Prd, " +
					"  No_Of_Days , " +
					"  Basic_Value, " +
					"  Spl_Value, " +
					"  Da_Value, " +
					"  Hra_Value, " +
					"  Cca_Value, " +
					"  ma_Value, " +
					"  Comp_Value, " +
					"  revised_spl_amt, " +
					"  Period_Type, " +
					"  ROUND( ( hrm_pay_get_basic_arr( Employee_Id,TO_DATE(Rep_Perd_From_Date, 'dd/mm/yy'))/ DECODE(Mst.Salary_Month,1,31,2,28,3,31,4,30,5,31,6,30,7,31,8,31,9,30,10,31,11,30,12,31) * No_Of_Days)) AS propamt, " +
					"  hrm_pay_get_basic_arr( Employee_Id,TO_DATE(Rep_Perd_From_Date, 'dd/mm/yy'))                                                                                                                  AS REVISED_BASIC_PAY, " +
					"  CASE " +
					"    WHEN Mst.Salary_Month IS NOT NULL " +
					"    THEN ROUND( ( hrm_pay_get_da_amt_7tharrar(Employee_Id,TO_DATE(Rep_Perd_From_Date, 'dd/mm/yy')) / DECODE(Mst.Salary_Month,1,31,2,28,3,31,4,30,5,31,6,30,7,31,8,31,9,30,10,31,11,30,12,31) * No_Of_Days)) " +
					"    ELSE 0 " +
					"  END AS revised_da_amt, " +
					"  CASE " +
					"    WHEN Mst.Salary_Month IS NOT NULL " +
					"    THEN ROUND( ( Hrm_Pay_Get_Hra_7tharrear(Employee_Id,Mst.Salary_Year,Mst.Salary_Month,TO_DATE(Rep_Perd_From_Date, 'dd/mm/yy')) / DECODE(Mst.Salary_Month,1,31,2,28,3,31,4,30,5,31,6,30,7,31,8,31,9,30,10,31,11,30,12,31) * No_Of_Days)) " +
					"    ELSE 0 " +
					"  END AS revised_hra_amt, " +
					"  CASE " +
					"    WHEN Mst.Salary_Month IS NOT NULL " +
					"    THEN ROUND( ( Hrm_Pay_Get_cca_on_7tharrear(Employee_Id,Mst.Salary_Year,Mst.Salary_Month,TO_DATE(Rep_Perd_From_Date, 'dd/mm/yy')) / DECODE(Mst.Salary_Month,1,31,2,28,3,31,4,30,5,31,6,30,7,31,8,31,9,30,10,31,11,30,12,31) * No_Of_Days)) " +
					"    ELSE 0 " +
					"  END AS revised_cca_amt, " +
					"  CASE " +
					"    WHEN Mst.Salary_Month IS NOT NULL " +
					"    THEN ROUND( ( HRM_PAY_GET_MA_7THPAY(Employee_Id,Mst.Salary_Year,Mst.Salary_Month) / DECODE(Mst.Salary_Month,1,31,2,28,3,31,4,30,5,31,6,30,7,31,8,31,9,30,10,31,11,30,12,31) * No_Of_Days)) " +
					"    ELSE 0 " +
					"  END AS revised_ma_amt " +
					"FROM " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    TO_CHAR(Rep_Perd_From_Date,'dd/mm/yyyy') AS Rep_Perd_From_Date, " +
					"    TO_CHAR(Rep_Perd_To_Date,'dd/mm/yyyy')   AS Rep_Perd_To_Date, " +
					"    No_Of_Days " +
					"  FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					/*"  WHERE Employee_Id         = "+emp_id+" " +
					"  AND Pay_Arrear_Sanction_Id = " +san_id+" " +*/
					"  WHERE Employee_Id         = ? " +
					"  AND Pay_Arrear_Sanction_Id =  ? " +
					"  )Mst " +
					"JOIN " +
					"  (SELECT COUNT(*) AS Knt, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Employee_Id, " +
					"    Pay_Arrear_Sanction_Id " +
					"  FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"  GROUP BY Salary_Year, " +
					"    Salary_Month, " +
					"    Employee_Id, " +
					"    Pay_Arrear_Sanction_Id " +
					"  )Cnt " +
					"ON Cnt.Employee_Id            =Mst.Employee_Id " +
					"AND Cnt.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Mst.Salary_Year           =Cnt.Salary_Year " +
					"AND Cnt.Salary_Month          =Mst.Salary_Month " +
					"LEFT OUTER JOIN " +
					"  (SELECT Mst1.Employee_Id AS Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Mst1.Salary_Year  AS Salyear, " +
					"    Mst1.Salary_Month AS Salmonth, " +
					"    Rep_Perd_Slno, " +
					"    Basic_Value, " +
					"    Spl_Value, " +
					"    Da_Value, " +
					"    Hra_Value, " +
					"    Cca_Value, " +
					"    ma_Value, " +
					"    Comp_Value, " +
					"    revised_spl_amt, " +
					"    Period_Type " +
					"  FROM " +
					"    (SELECT Employee_Id , " +
					"      Pay_Arrear_Sanction_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Slno, " +
					"      Period_Type " +
					"    FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					/*"    WHERE Employee_Id         = "+emp_id+" " +
					"    AND Pay_Arrear_Sanction_Id = " +san_id+" " +*/
					"    WHERE Employee_Id         = ? " +
					"    AND Pay_Arrear_Sanction_Id =  ? " +
					"    )Mst1 " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Basic_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E01' " +
					"    )Brk " +
					"  ON Brk.Employee_Id           =Mst1.Employee_Id " +
					"  AND Brk.Salary_Year          =Mst1.Salary_Year " +
					"  AND Brk.Salary_Month         =Mst1.Salary_Month " +
					"  AND Brk.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Spl_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E02' " +
					"    )Spl " +
					"  ON Spl.Employee_Id           =Mst1.Employee_Id " +
					"  AND Spl.Salary_Year          =Mst1.Salary_Year " +
					"  AND Spl.Salary_Month         =Mst1.Salary_Month " +
					"  AND Spl.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Da_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E05' " +
					"    )Da " +
					"  ON Da.Employee_Id           =Mst1.Employee_Id " +
					"  AND Da.Salary_Year          =Mst1.Salary_Year " +
					"  AND Da.Salary_Month         =Mst1.Salary_Month " +
					"  AND Da.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Hra_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E06' " +
					"    )Hra " +
					"  ON Hra.Employee_Id           =Mst1.Employee_Id " +
					"  AND Hra.Salary_Year          =Mst1.Salary_Year " +
					"  AND Hra.Salary_Month         =Mst1.Salary_Month " +
					"  AND Hra.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Cca_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E07' " +
					"    )Cca " +
					"  ON Cca.Employee_Id           =Mst1.Employee_Id " +
					"  AND Cca.Salary_Year          =Mst1.Salary_Year " +
					"  AND Cca.Salary_Month         =Mst1.Salary_Month " +
					"  AND Cca.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS ma_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E09' " +
					"    )ma " +
					"  ON ma.Employee_Id           =Mst1.Employee_Id " +
					"  AND ma.Salary_Year          =Mst1.Salary_Year " +
					"  AND ma.Salary_Month         =Mst1.Salary_Month " +
					"  AND ma.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Comp_Value, " +
					"      HRM_PAY_GET_SPL_COMP_7THARR(Employee_Id,Salary_Year,Salary_Month) revised_spl_amt " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E14' " +
					"    )Comp " +
					"  ON Comp.Employee_Id           =Mst1.Employee_Id " +
					"  AND Comp.Salary_Year          =Mst1.Salary_Year " +
					"  AND Comp.Salary_Month         =Mst1.Salary_Month " +
					"  AND Comp.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  ORDER BY Salyear, " +
					"    Salmonth, " +
					"    Rep_Perd_Slno " +
					"  )Details ON Details.Employee_Id =Mst.Employee_Id " +
					"AND Details.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Details.Salyear               =Mst.Salary_Year " +
					"AND Details.Salmonth              =Mst.Salary_Month " +
					"AND Details.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"ORDER BY Sal_Yr, " +
					"  Sal_Mnth, " +
					"  Prd"  ;
					
			
			/*sql="SELECT Mst.Salary_Year AS Sal_Yr, " +
					"  Mst.Salary_Month     AS Sal_Mnth , " +
					"  Knt , " +
					"  Mst.Rep_Perd_Slno AS Prd, " +
					"  Mst.Salary_Month, " +
					"  DECODE(Mst.Salary_Month,1,'JAN',2,'FEB',3,'MAR',4,'APR',5,'MAY',6,'JUN',7,'JUL',8,'AUG',9,'SEP',10,'OCT',11,'NOV',12,'DEC') " +
					"  || ' - ' " +
					"  || Mst.Salary_Year AS Sal_Yr_Month , " +
					"  Mst.Rep_Perd_Slno " +
					"  || ' - ' " +
					"  || Rep_Perd_From_Date " +
					"  || ' - ' " +
					"  || Rep_Perd_To_Date AS Rep_Prd, " +
					"  No_Of_Days ,REVISED_BASIC_PAY, " +
					"  Basic_Value, " +
					"  Spl_Value, " +
					"  Da_Value, " +
					"  Hra_Value, " +
					"  Cca_Value,ma_Value, " +
					"  Comp_Value, " +
					"  Period_Type " +
					"FROM " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    TO_CHAR(Rep_Perd_From_Date,'dd/mm/yyyy') AS Rep_Perd_From_Date, " +
					"    TO_CHAR(Rep_Perd_To_Date,'dd/mm/yyyy')   AS Rep_Perd_To_Date, " +
					"    No_Of_Days " +
					"  FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"  WHERE Employee_Id         ="+emp_id+" " +
					"  AND Pay_Arrear_Sanction_Id="+san_id+" " +
					"  )Mst " +
					" JOIN " +
					" (SELECT Employee_Id,REVISED_BASIC_PAY FROM hrm_pay_fixation_7th " +
					" )pay ON pay.Employee_Id=mst.Employee_Id " +
					" JOIN " +
					"  (SELECT COUNT(*) AS Knt, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Employee_Id, " +
					"    Pay_Arrear_Sanction_Id " +
					"  FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"  GROUP BY Salary_Year, " +
					"    Salary_Month, " +
					"    Employee_Id, " +
					"    Pay_Arrear_Sanction_Id " +
					"  )Cnt " +
					"ON Cnt.Employee_Id            =Mst.Employee_Id " +
					"AND Cnt.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Mst.Salary_Year           =Cnt.Salary_Year " +
					"AND Cnt.Salary_Month          =Mst.Salary_Month " +
					"LEFT OUTER JOIN " +
					"  (SELECT Mst1.Employee_Id AS Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Mst1.Salary_Year  AS Salyear, " +
					"    Mst1.Salary_Month AS Salmonth, " +
					"    Rep_Perd_Slno, " +
					"    Basic_Value, " +
					"    Spl_Value, " +
					"    Da_Value, " +
					"    Hra_Value, " +
					"    Cca_Value, ma_Value, " +
					"    Comp_Value, " +
					"    Period_Type " +
					"  FROM " +
					"    (SELECT Employee_Id , " +
					"      Pay_Arrear_Sanction_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Slno, " +
					"      Period_Type " +
					"    FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"    WHERE Employee_Id         ="+emp_id+" " +
					"    AND Pay_Arrear_Sanction_Id="+san_id+" " +
					"    )Mst1 " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Basic_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E01' " +
					"    )Brk " +
					"  ON Brk.Employee_Id           =Mst1.Employee_Id " +
					"  AND Brk.Salary_Year          =Mst1.Salary_Year " +
					"  AND Brk.Salary_Month         =Mst1.Salary_Month " +
					"  AND Brk.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Spl_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E02' " +
					"    )Spl " +
					"  ON Spl.Employee_Id           =Mst1.Employee_Id " +
					"  AND Spl.Salary_Year          =Mst1.Salary_Year " +
					"  AND Spl.Salary_Month         =Mst1.Salary_Month " +
					"  AND Spl.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Da_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E05' " +
					"    )Da " +
					"  ON Da.Employee_Id           =Mst1.Employee_Id " +
					"  AND Da.Salary_Year          =Mst1.Salary_Year " +
					"  AND Da.Salary_Month         =Mst1.Salary_Month " +
					"  AND Da.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Hra_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E06' " +
					"    )Hra " +
					"  ON Hra.Employee_Id           =Mst1.Employee_Id " +
					"  AND Hra.Salary_Year          =Mst1.Salary_Year " +
					"  AND Hra.Salary_Month         =Mst1.Salary_Month " +
					"  AND Hra.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Cca_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E07' " +
					"    )Cca " +
					"  ON Cca.Employee_Id           =Mst1.Employee_Id " +
					"  AND Cca.Salary_Year          =Mst1.Salary_Year " +
					"  AND Cca.Salary_Month         =Mst1.Salary_Month " +
					"  AND Cca.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS ma_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E09' " +
					"    )ma " +
					"  ON ma.Employee_Id           =Mst1.Employee_Id " +
					"  AND ma.Salary_Year          =Mst1.Salary_Year " +
					"  AND ma.Salary_Month         =Mst1.Salary_Month " +
					"  AND ma.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  LEFT OUTER JOIN " +
					"    (SELECT Employee_Id, " +
					"      Salary_Year, " +
					"      Salary_Month, " +
					"      Rep_Perd_Breakup_Slno, " +
					"      Pay_Element_Id, " +
					"      Pay_Element_Value AS Comp_Value " +
					"    FROM Hrm_Pay_Emp_Earnings_Breakup " +
					"    WHERE Pay_Element_Id='E14' " +
					"    )Comp " +
					"  ON Comp.Employee_Id           =Mst1.Employee_Id " +
					"  AND Comp.Salary_Year          =Mst1.Salary_Year " +
					"  AND Comp.Salary_Month         =Mst1.Salary_Month " +
					"  AND Comp.Rep_Perd_Breakup_Slno=Mst1.Rep_Perd_Slno " +
					"  ORDER BY Salyear, " +
					"    Salmonth, " +
					"    Rep_Perd_Slno " +
					"  )Details ON Details.Employee_Id =Mst.Employee_Id " +
					"AND Details.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Details.Salyear               =Mst.Salary_Year " +
					"AND Details.Salmonth              =Mst.Salary_Month " +
					"AND Details.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"ORDER BY Sal_Yr, " +
					"  Sal_Mnth, " +
					"  Prd";*/
			ps=null;
			System.out.println("period-------"+sql);
			ps=con.prepareStatement(sql);
			ps.setInt(1, emp_id);
			ps.setInt(2, san_id);
			ps.setInt(3, emp_id);
			ps.setInt(4, san_id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				xml=xml+"<count>";
				xml=xml+"<knt>"+rs.getInt("knt")+"</knt>";
				xml=xml+"<sal_yr_month>"+rs.getString("sal_yr_month")+"</sal_yr_month>";
				xml=xml+"<NO_OF_DAYS>"+rs.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
				xml=xml+"<rep_prd>"+rs.getString("rep_prd")+"</rep_prd>";
				xml=xml+"<sal_yr>"+rs.getInt("sal_yr")+"</sal_yr>";
				xml=xml+"<sal_mnth>"+rs.getInt("sal_mnth")+"</sal_mnth>";
				xml=xml+"<prd>"+rs.getInt("prd")+"</prd>";
				
				xml=xml+"<reBasic>"+rs.getInt("REVISED_BASIC_PAY")+"</reBasic>";
				xml=xml+"<propamt>"+rs.getInt("propamt")+"</propamt>";
				xml=xml+"<basic_value>"+rs.getInt("basic_value")+"</basic_value>";
				xml=xml+"<spl_value>"+rs.getInt("spl_value")+"</spl_value>";
				xml=xml+"<da_value>"+rs.getInt("da_value")+"</da_value>";
				xml=xml+"<hra_value>"+rs.getInt("hra_value")+"</hra_value>";
				xml=xml+"<cca_value>"+rs.getInt("cca_value")+"</cca_value>";
				xml=xml+"<ma_Value>"+rs.getInt("ma_Value")+"</ma_Value>";
				xml=xml+"<comp_value>"+rs.getInt("Comp_Value")+"</comp_value>";
				
				
				
				xml=xml+"<revised_hra_amt>"+rs.getInt("revised_hra_amt")+"</revised_hra_amt>";
				xml=xml+"<revised_cca_amt>"+rs.getInt("revised_cca_amt")+"</revised_cca_amt>";
				xml=xml+"<revised_ma_amt>"+rs.getInt("revised_ma_amt")+"</revised_ma_amt>";
				xml=xml+"<revised_spl_amt>"+rs.getInt("revised_spl_amt")+"</revised_spl_amt>";
				xml=xml+"<revised_da_amt>"+rs.getInt("revised_da_amt")+"</revised_da_amt>";
				
				
				xml=xml+"<PERIOD_TYPE>"+rs.getString("PERIOD_TYPE")+"</PERIOD_TYPE>";
				
				xml=xml+"</count>";
				
				knt++;
			}
			}
			catch(Exception es){
				es.printStackTrace();
			}
			
			
			
			
			if(knt >0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		else if(command.equalsIgnoreCase("existvalue"))
		{
			xml=xml+"<command>existvalue</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int san_id=Integer.parseInt(request.getParameter("san_id"));
			int knt=0;
			cnt=0;
			
			String sql="";
			sql="SELECT Mst.Employee_Id       AS Employee_Id, " +
					"  Mst.Pay_Arrear_Sanction_Id AS Pay_Arrear_Sanction_Id, " +
					"  Mst.Salary_Year            AS Salary_Year, " +
					"  Mst.Salary_Month           AS Salary_Month, " +
					"  Mst.Rep_Perd_Slno          AS Rep_Perd_Slno, " +
					"  Basic_Drawn, " +
					"  Basic_Due, " +
					"  Basic_Diff, " +
					"  Da_Drawn, " +
					"  Da_Due, " +
					"  Da_Diff, " +
					"  Hra_Drawn, " +
					"  Hra_Due, " +
					"  Hra_Diff, " +
					"  Cca_Drawn, " +
					"  Cca_Due, " +
					"  Cca_Diff, " +
					"  ma_drawn, " +
					"  ma_Due, " +
					"  ma_Diff, " +
					"  Comp_Drawn, " +
					"  Comp_Due, " +
					"  Comp_Diff, " +
					"  D06_Due, " +
					"  Spl_Drawn, " +
					"  Spl_Due, " +
					"  Spl_Diff, " +
					"  Basic.Monthly_Pay " +
					"FROM " +
					"  (SELECT Employee_Id , " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno " +
					"  FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"  WHERE Employee_Id         ="+emp_id+" " +
					"  AND Pay_Arrear_Sanction_Id="+san_id+" " +
					"  )Mst " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS Basic_Drawn, " +
					"    Pay_Element_Value_Due   AS Basic_Due, " +
					"    Pay_Element_Value_Diff  AS Basic_Diff, " +
					"    Monthly_Pay " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E01' " +
					"  )Basic " +
					"ON Basic.Employee_Id            =Mst.Employee_Id " +
					"AND Basic.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Basic.Salary_Year           =Mst.Salary_Year " +
					"AND Basic.Salary_Month          =Mst.Salary_Month " +
					"AND Basic.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS Spl_Drawn, " +
					"    Pay_Element_Value_Due   AS Spl_Due, " +
					"    Pay_Element_Value_Diff  AS Spl_Diff, " +
					"    Monthly_Pay " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E02' " +
					"  )Spl " +
					"ON Spl.Employee_Id            =Mst.Employee_Id " +
					"AND Spl.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Spl.Salary_Year           =Mst.Salary_Year " +
					"AND Spl.Salary_Month          =Mst.Salary_Month " +
					"AND Spl.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS Da_Drawn, " +
					"    Pay_Element_Value_Due   AS Da_Due, " +
					"    Pay_Element_Value_Diff  AS Da_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E05' " +
					"  )Da " +
					"ON Da.Employee_Id            =Mst.Employee_Id " +
					"AND Da.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Da.Salary_Year           =Mst.Salary_Year " +
					"AND Da.Salary_Month          =Mst.Salary_Month " +
					"AND Da.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS Hra_Drawn, " +
					"    Pay_Element_Value_Due   AS Hra_Due, " +
					"    Pay_Element_Value_Diff  AS Hra_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E06' " +
					"  )Hra " +
					"ON Hra.Employee_Id            =Mst.Employee_Id " +
					"AND Hra.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Hra.Salary_Year           =Mst.Salary_Year " +
					"AND Hra.Salary_Month          =Mst.Salary_Month " +
					"AND Hra.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS Cca_Drawn, " +
					"    Pay_Element_Value_Due   AS Cca_Due, " +
					"    Pay_Element_Value_Diff  AS Cca_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E07' " +
					"  )Cca " +
					"ON Cca.Employee_Id            =Mst.Employee_Id " +
					"AND Cca.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Cca.Salary_Year           =Mst.Salary_Year " +
					"AND Cca.Salary_Month          =Mst.Salary_Month " +
					"AND Cca.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS ma_drawn, " +
					"    Pay_Element_Value_Due   AS ma_Due, " +
					"    Pay_Element_Value_Diff  AS ma_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E09' " +
					"  )ma " +
					"ON ma.Employee_Id            =Mst.Employee_Id " +
					"AND ma.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND ma.Salary_Year           =Mst.Salary_Year " +
					"AND ma.Salary_Month          =Mst.Salary_Month " +
					"AND ma.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS comp_drawn, " +
					"    Pay_Element_Value_Due   AS comp_Due, " +
					"    Pay_Element_Value_Diff  AS comp_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='E14' " +
					"  )Com " +
					"ON Com.Employee_Id            =Mst.Employee_Id " +
					"AND Com.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Com.Salary_Year           =Mst.Salary_Year " +
					"AND Com.Salary_Month          =Mst.Salary_Month " +
					"AND Com.Rep_Perd_Slno         =Mst.Rep_Perd_Slno " +
					"LEFT OUTER JOIN " +
					"  (SELECT Employee_Id, " +
					"    Pay_Arrear_Sanction_Id, " +
					"    Salary_Year, " +
					"    Salary_Month, " +
					"    Rep_Perd_Slno, " +
					"    Pay_Element_Id, " +
					"    Pay_Element_Value_Drawn AS D06_Drawn, " +
					"    Pay_Element_Value_Due   AS D06_Due, " +
					"    Pay_Element_Value_Diff  AS D06_Diff " +
					"  FROM HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
					"  WHERE Pay_Element_Id='D06' " +
					"  )Cps " +
					"ON Cps.Employee_Id            =Mst.Employee_Id " +
					"AND Cps.Pay_Arrear_Sanction_Id=Mst.Pay_Arrear_Sanction_Id " +
					"AND Cps.Salary_Year           =Mst.Salary_Year " +
					"AND Cps.Salary_Month          =Mst.Salary_Month " +
					"AND Cps.Rep_Perd_Slno         =Mst.Rep_Perd_Slno";
			ps=null;
			System.out.println("existing====="+sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next())
			{
				xml=xml+"<count>";
				xml=xml+"<SALARY_YEAR>"+rs.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
				xml=xml+"<SALARY_MONTH>"+rs.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
				xml=xml+"<REP_PERD_SLNO>"+rs.getInt("REP_PERD_SLNO")+"</REP_PERD_SLNO>";
				
				xml=xml+"<basic_drawn>"+rs.getInt("basic_drawn")+"</basic_drawn>";
				xml=xml+"<basic_due>"+rs.getInt("basic_due")+"</basic_due>";
				xml=xml+"<basic_diff>"+rs.getInt("basic_diff")+"</basic_diff>";
				
				xml=xml+"<spl_drawn>"+rs.getInt("spl_drawn")+"</spl_drawn>";
				xml=xml+"<spl_due>"+rs.getInt("spl_due")+"</spl_due>";
				xml=xml+"<spl_diff>"+rs.getInt("spl_diff")+"</spl_diff>";
				
				xml=xml+"<da_drawn>"+rs.getInt("da_drawn")+"</da_drawn>";
				xml=xml+"<da_due>"+rs.getInt("da_due")+"</da_due>";
				xml=xml+"<da_diff>"+rs.getInt("da_diff")+"</da_diff>";
				
				xml=xml+"<hra_drawn>"+rs.getInt("hra_drawn")+"</hra_drawn>";
				xml=xml+"<hra_due>"+rs.getInt("hra_due")+"</hra_due>";
				xml=xml+"<hra_diff>"+rs.getInt("hra_diff")+"</hra_diff>";
				
				xml=xml+"<ma_drawn>"+rs.getInt("ma_drawn")+"</ma_drawn>";
				xml=xml+"<cca_due>"+rs.getInt("cca_due")+"</cca_due>";
				xml=xml+"<cca_diff>"+rs.getInt("cca_diff")+"</cca_diff>";
				
				xml=xml+"<cca_drawn>"+rs.getInt("cca_drawn")+"</cca_drawn>";
				xml=xml+"<ma_Due>"+rs.getInt("ma_Due")+"</ma_Due>";
				xml=xml+"<ma_Diff>"+rs.getInt("ma_Diff")+"</ma_Diff>";
				
				xml=xml+"<comp_drawn>"+rs.getInt("comp_drawn")+"</comp_drawn>";
				xml=xml+"<comp_due>"+rs.getInt("comp_due")+"</comp_due>";
				xml=xml+"<comp_diff>"+rs.getInt("comp_diff")+"</comp_diff>";
				
				
				xml=xml+"<cpsamt>"+rs.getInt("d06_due")+"</cpsamt>";
				
				xml=xml+"<MONTHLY_PAY>"+rs.getInt("MONTHLY_PAY")+"</MONTHLY_PAY>";
				
				
				xml=xml+"</count>";
				if(rs.getInt("MONTHLY_PAY") >0)
				knt++;
			}
			
			
			
			
			if(knt >0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		
		else if(command.equalsIgnoreCase("get_da"))
		{
			xml=xml+"<command>get_da</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int eligible_pay=Integer.parseInt(request.getParameter("eligible_pay"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			int perd=Integer.parseInt(request.getParameter("perd"));
			int sanc_id=Integer.parseInt(request.getParameter("san_id"));
			int knt=0;
			cnt=0;
			

			
			System.out.println("eligible :"+eligible_pay);
			System.out.println("emp_id :"+emp_id);
			System.out.println("perd :"+perd);
			System.out.println("syear :"+syear);
			System.out.println("smonth :"+smonth);
			System.out.println("sanc_id :"+sanc_id);
			
			knt=0;
				try
				{
					
			    CallableStatement call1=con.prepareCall("{call hrm_pay_arrear_calc_basic_7th(?,?,?,?,?,?)}");
				//CallableStatement call1=con.prepareCall("{call hrm_pay_arrear_calc_basic(?,?,?,?,?,?)}");
		        call1.setInt(1,eligible_pay);
		        call1.setInt(2,emp_id);
		        call1.setInt(3,perd);
		        call1.setInt(4,syear);
		        call1.setInt(5,smonth);
		        call1.setInt(6,sanc_id);	          
		        call1.execute();
		      knt++;
				}
				catch(Exception e)
				{
					System.out.println("ERROR IN CALL PROCEDURE : "+e);
					knt=0;
				}
			
			if(knt >0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		if(command.equalsIgnoreCase("save"))
		{
			
			System.out.println("inside else===>");
			
			xml=xml+"<command>save</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int sanc_id=Integer.parseInt(request.getParameter("san_id"));
			
			syear=request.getParameterValues("syear");
			smonth=request.getParameterValues("smonth");
			prd_slno=request.getParameterValues("rep_perd");
			element_id=request.getParameterValues("pay_element_id");
			pay_due=request.getParameterValues("pay_due");
			pay_drawn=request.getParameterValues("pay_drawn");
			pay_diff=request.getParameterValues("pay_diff");
			monthly_pay=request.getParameterValues("monthly_pay");
			type=request.getParameterValues("type");
			String sql1="delete from HRM_PAY_ARREAR_EARN_BRKUP_7TH where employee_id="+emp_id+" and PAY_ARREAR_SANCTION_ID="+sanc_id;
			ps=con.prepareStatement(sql1);
			ps.executeUpdate();
			
			int j=0;
			for(int i=0;i<prd_slno.length;i++)
			{
				System.out.println(i);
				if(type[i].equalsIgnoreCase("SLS"))
				{
					int knt=0;
					String sql="SELECT COUNT(*) AS KNT FROM HRM_PAY_ARREAR_PERD_DETAIL_7TH WHERE EMPLOYEE_ID="+emp_id+" AND " +
							" PAY_ARREAR_SANCTION_ID="+sanc_id+" AND PERIOD_TYPE='SLS' AND SALARY_YEAR="+Integer.parseInt(syear[i])+ " AND SALARY_MONTH="+Integer.parseInt(smonth[i]) ;
					System.out.println(sql);
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next())
					{
						knt=rs.getInt("KNT");
						
					}
					if(knt==0)
					{
					sql="INSERT " +
					"INTO HRM_PAY_ARREAR_PERD_DETAIL_7TH " +
					"  ( " +
					"    EMPLOYEE_ID, " +
					"    PAY_ARREAR_SANCTION_ID, " +
					"    SALARY_YEAR, " +
					"    SALARY_MONTH, " +
					"    REP_PERD_SLNO, " +
					
					"    NO_OF_DAYS, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID , " +
					"    PERIOD_TYPE " +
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
					"    ?, " +
					"    'SLS' " +
					"  )" ;
					ps=con.prepareStatement(sql);
					ps.setInt(1, emp_id);
					ps.setInt(2, sanc_id);
					ps.setInt(3, Integer.parseInt(syear[i]));
					ps.setInt(4, Integer.parseInt(smonth[i]));
					ps.setInt(5, Integer.parseInt(prd_slno[i]));
					ps.setInt(6, 15);
					ps.setString(7,updatedby);
					ps.setString(8,"CR");			
					ps.executeUpdate();
					}
					
				}
				
				System.out.println("----------->"+Integer.parseInt(monthly_pay[i]));
				
				
				ps=null;
				String sql="INSERT " +
				"INTO HRM_PAY_ARREAR_EARN_BRKUP_7TH " +
				"  ( " +
				"    EMPLOYEE_ID, " +
				"    PAY_ARREAR_SANCTION_ID, " +
				"    SALARY_YEAR, " +
				"    SALARY_MONTH, " +
				"    REP_PERD_SLNO, " +
				"    PAY_ELEMENT_ID, " +
				"    PAY_ELEMENT_VALUE_DRAWN, " +
				"    PAY_ELEMENT_VALUE_DUE, " +
				"    PAY_ELEMENT_VALUE_DIFF, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID, " +
				"    MONTHLY_PAY " +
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
				"    ?, " +
				"    ?, " +
				"    clock_timestamp(), " +
				"    ?, " +
				"    ?  " +
				"  )" ;
				
				ps=con.prepareStatement(sql);
				ps.setInt(1, emp_id);
				ps.setInt(2, sanc_id);
				ps.setInt(3, Integer.parseInt(syear[i]));
				ps.setInt(4, Integer.parseInt(smonth[i]));
				ps.setInt(5, Integer.parseInt(prd_slno[i]));
				ps.setString(6, element_id[i]);
				ps.setInt(7, Integer.parseInt(pay_drawn[i]));
				ps.setInt(8, Integer.parseInt(pay_due[i]));
				ps.setInt(9, Integer.parseInt(pay_diff[i]));
				ps.setString(10,updatedby);
				ps.setString(11,"CR");
				ps.setInt(12, Integer.parseInt(monthly_pay[i]));
				ps.executeUpdate();
				
			j++;	
			}
			
			if(j >0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
			
			try
			{
			CallableStatement call1=con.prepareCall("{call hrm_pay_arrear_summary_7th(?,?)}");
	      
	        call1.setInt(1,emp_id);
	      
	        call1.setInt(2,sanc_id);	          
	        call1.execute();
	     
			}
			catch(Exception e)
			{
				
			}
			
		}
		xml=xml+"</response>";
		out.print(xml);
		System.out.println("Html  " +xml);
	   }
	catch(Exception e){
		
		System.out.println("ERROR : "+e);
		e.printStackTrace();
		
	}
		out.close();
}
}
