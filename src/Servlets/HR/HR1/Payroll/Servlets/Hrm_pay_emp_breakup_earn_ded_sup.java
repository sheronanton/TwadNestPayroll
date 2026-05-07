package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.lang.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Hrm_pay_emp_breakup_earn_ded_sup extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	

	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;
	String [] payelement;
	String [] breakup;
	String [] payvalue;
	String [] salary_year;
	String [] salary_month;
	String [] curinst;
	String [] totinst;
	int  balinstno1=0;
	int  balinstno2=0;
	int  balinstamt1=0;
	int  balinstamt2=0;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	@SuppressWarnings("null")
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		int empid = 0;
		
		command = request.getParameter("command");
		
		HttpSession session = request.getSession(false);
	
		String updatedby = (String) session.getAttribute("UserId");

		
		
		if (command.equalsIgnoreCase("Breakup"))
		{
			xml="";
			int employee=Integer.parseInt(request.getParameter("employee"));
//			int syear=Integer.parseInt(request.getParameter("syear"));
//			int smonth=Integer.parseInt(request.getParameter("smonth"));
//			int process_id=Integer.parseInt(request.getParameter("process_id"));
			
			try
			{
			
			xml+="<response><command>Breakupno</command>";
			String sql="SELECT REP_PERD_BREAKUP_SLNO , " +
			"  SALARY_YEAR , " +
			"  SALARY_MONTH , " +
			"  EMPLOYEE_ID , " +
			"  NO_OF_DAYS, " +
			"  TO_CHAR(FROM_DATE,'DD/MM/YYYY') " +
			"  || '  -  ' " +
			"  ||TO_CHAR(TO_DATE,'DD/MM/YYYY') AS PERD " +
			"FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
			"WHERE EMPLOYEE_ID        ="+employee+" " +
			"AND ASSOCIATED_BILL_TYPE ='SUP' " +
			"AND PAY_PROCESS_FREEZED not in ('Y','P') " +
			"ORDER BY SALARY_YEAR,SALARY_MONTH, REP_PERD_BREAKUP_SLNO";
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			while(rst.next())
			{
				xml+="<breakupdetails>";
				xml+="<breakup>"+rst.getInt("REP_PERD_BREAKUP_SLNO")+"</breakup>";
				xml+="<SALARY_YEAR>"+rst.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
				xml+="<SALARY_MONTH>"+rst.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
				xml+="<NO_OF_DAYS>"+rst.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
				xml+="<period>"+rst.getString("PERD")+"</period>";
				xml+="</breakupdetails>";
			}
			
			
			String sql1="select * from HRM_PAY_ELEMENTS_MST  where  PAY_ELEMENT_TYPE_ID='E' or PAY_ELEMENT_TYPE_ID='D'  order by PAY_ELEMENT_TYPE_ID desc, PAY_ELEMENT_ID";
			Statement stmt1=con.createStatement();
			ResultSet rst1=stmt1.executeQuery(sql1);
			while(rst1.next())
			{
				xml+="<payelement>";
				xml+="<payelemtn_id>"+rst1.getString("PAY_ELEMENT_ID")+"</payelemtn_id>";
				xml+="<payelement_desc>"+rst1.getString("PAY_ELEMENT_NAME")+"</payelement_desc>";
				xml+="<payelement_type>"+rst1.getString("PAY_ELEMENT_TYPE_ID")+"</payelement_type>";
				xml+="</payelement>";
			}
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		}
		else if(command.equalsIgnoreCase("Breakup1"))
		{
			xml="";
			int employee=Integer.parseInt(request.getParameter("employee"));
//			int syear=Integer.parseInt(request.getParameter("syear"));
//			int smonth=Integer.parseInt(request.getParameter("smonth"));
			int process_id=Integer.parseInt(request.getParameter("process_id"));
			
			try
			{
			
			xml+="<response><command>Breakupno</command>";
			String sql="SELECT mst.EMPLOYEE_ID AS EMPLOYEE_ID, " +
			"  mst.SALARY_YEAR      AS SALARY_YEAR, " +
			"  mst.SALARY_MONTH     AS SALARY_MONTH, " +
			"  mst.BREAKUP_SLNO     AS REP_PERD_BREAKUP_SLNO, " +
			"  NO_OF_DAYS, " +
			"  PERD " +
			"FROM " +
			"  (SELECT EMPLOYEE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    BREAKUP_SLNO " +
			"  FROM HRM_PAY_EMP_BREAK_DETAILS_SUP " +
			"  WHERE employee_id ="+employee+" " +
			"  AND PAY_PROCESS_ID="+process_id+" " +
			"  GROUP BY EMPLOYEE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    BREAKUP_SLNO " +
			"  )mst " +
			"JOIN " +
			"  (SELECT REP_PERD_BREAKUP_SLNO , " +
			"    SALARY_YEAR , " +
			"    SALARY_MONTH , " +
			"    EMPLOYEE_ID , " +
			"    NO_OF_DAYS, " +
			"    TO_CHAR(FROM_DATE,'DD/MM/YYYY') " +
			"    || '  -  ' " +
			"    ||TO_CHAR(TO_DATE,'DD/MM/YYYY') AS PERD " +
			"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
			"  WHERE ASSOCIATED_BILL_TYPE ='SUP' " +
			"  AND PAY_PROCESS_FREEZED   <>'Y' " +
			"  )br " +
			"ON br.EMPLOYEE_ID           =mst.EMPLOYEE_ID " +
			"AND br.SALARY_YEAR          =mst.SALARY_YEAR " +
			"AND br.SALARY_MONTH         =mst.SALARY_MONTH " +
			"AND br.REP_PERD_BREAKUP_SLNO=mst.BREAKUP_SLNO " +
			"ORDER BY SALARY_YEAR, " +
			"  SALARY_MONTH, " +
			"  REP_PERD_BREAKUP_SLNO" ;
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			while(rst.next())
			{
				xml+="<breakupdetails>";
				xml+="<breakup>"+rst.getInt("REP_PERD_BREAKUP_SLNO")+"</breakup>";
				xml+="<SALARY_YEAR>"+rst.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
				xml+="<SALARY_MONTH>"+rst.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
				xml+="<NO_OF_DAYS>"+rst.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
				xml+="<period>"+rst.getString("PERD")+"</period>";
				xml+="</breakupdetails>";
			}
			
			
			String sql1="select * from HRM_PAY_ELEMENTS_MST  where  PAY_ELEMENT_TYPE_ID='E' or PAY_ELEMENT_TYPE_ID='D'  order by PAY_ELEMENT_TYPE_ID desc, PAY_ELEMENT_ID";
			Statement stmt1=con.createStatement();
			ResultSet rst1=stmt1.executeQuery(sql1);
			while(rst1.next())
			{
				xml+="<payelement>";
				xml+="<payelemtn_id>"+rst1.getString("PAY_ELEMENT_ID")+"</payelemtn_id>";
				xml+="<payelement_desc>"+rst1.getString("PAY_ELEMENT_NAME")+"</payelement_desc>";
				xml+="<payelement_type>"+rst1.getString("PAY_ELEMENT_TYPE_ID")+"</payelement_type>";
				xml+="</payelement>";
			}
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		}
		else if(command.equalsIgnoreCase("getda"))
		{
			System.out.println("Hello");

			xml="";
			int employee_id=Integer.parseInt(request.getParameter("employee_id"));
			String salesdate=request.getParameter("salesdate");
			
			
			try
			{
//			String dates="01"+"/"+salary_month+"/"+salary_year;
			System.out.println(salesdate);
			xml+="<response><command>GETDA</command>";
			String sql="select hrm_pay_get_da_amt("+employee_id+", to_date('"+salesdate+"','dd/mm/yyyy') )as da";
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			if(rst.next())
			{
				System.out.println(rst.getInt("da"));
				xml+="<amount>"+rst.getInt("da")+"</amount>";
				
				
			}

			xml+="</response>";
			System.out.println(xml);
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		
		}
		else if(command.equalsIgnoreCase("getemployee")){
			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT EMPLOYEE_ID, " +
			"  MIN(flag) AS flag " +
			"FROM " +
			"  (SELECT EMPLOYEE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_SUBGROUP_ID, " +
			"    0 AS flag " +
			"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
			"  WHERE EMPLOYEE_ID           ="+emp_id+" " +
			"  AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
			"  UNION " +
			"  SELECT EMPLOYEE_ID, " +
			"    PAY_BILL_GROUP_ID, " +
			"    PAY_BILL_SUB_GROUP_ID, " +
			"    1 AS flag " +
			"  FROM HRM_PAY_DETACHED_EMP_MST " +
			"  WHERE EMPLOYEE_ID ="+emp_id+" " +
			"  AND OFFICE_ID     ="+office+" " +
			"  AND DETACHMENT_ID = " +
			"    (SELECT MAX(DETACHMENT_ID) " +
			"    FROM HRM_PAY_DETACHED_EMP_MST " +
			"    WHERE employee_id ="+emp_id+" " +
			"    ) " +
			"  ) " +
			"GROUP BY EMPLOYEE_ID";
			
			String sql="SELECT mst.employee_id, " +
					"  empname, " +
					"  DESIGNATION, " +
					"  PAY_BAND, " +
					"  GRADEPAY, " +
					"  DECODE(cps_no,NULL,'NO','YES') AS is_cps " +
					"FROM " +
					"  (SELECT employee_id, " +
					"    EMPLOYEE_NAME " +
					"    ||'.' " +
					"    ||EMPLOYEE_INITIAL AS empname, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  WHERE EMPLOYEE_ID="+emp_id+" " +
					"  )mst " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID,PAY_BAND , GRADEPAY FROM HRM_PAY_EMP_BASICPAY_VIEW " +
					"  )pay " +
					"ON mst.employee_id=pay.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT employee_id,cps_no FROM hrm_mst_emp_cps_link " +
					"  ) cps " +
					"ON cps.employee_id=mst.employee_id";
			xml="";
			xml = "<response><command>getEmployee</command>";
			int cnt=0;
			try
			{
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				if(rs.next()){
					xml=xml+"<status>"+rs.getInt("flag")+"</status>";			
			try{
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				if(rs.next()){

					
					xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<PAY_BAND>"+rs.getString("PAY_BAND").trim()+"</PAY_BAND>";
					xml=xml+"<GRADEPAY>"+rs.getInt("GRADEPAY")+"</GRADEPAY>";
					xml=xml+"<CPS>"+rs.getString("is_cps")+"</CPS>";
					cnt++;
				
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
					
					xml=xml+"</response>";
					
					System.out.println(xml);
				
			}
			catch(Exception e){
			
			}
				}
				else
				{
					xml=xml+"<flag>failure</flag><data>paybill</data>";
				xml=xml+"</response>";
				}
			}
			catch(Exception e){
				
			}
		}
		else if(command.equalsIgnoreCase("getprocessid")){
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			String sql="SELECT PAY_PROCESS_ID, " +
			"  PAY_PROCESS_DESC " +
			"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
			"WHERE PAY_PROCESS_MONTH     ="+smonth + "" +
			"AND PAY_PROCESS_YEAR        ="+syear + " " +
			"AND BILL_TYPE_ID            ='SUP' " +
			"AND SUPPLEMENT_TYPE_ID      ='1' " +
			"AND PAY_PROCESS_STATUS_ID   !=7 " +
			"AND ACCOUNTING_FOR_OFFICE_ID="+off_id + " AND PAY_BILL_GROUP_ID ='"+group_id+"' " +
			"ORDER BY PAY_PROCESS_ID" ;
			
		
			xml="";
			xml = "<response><command>getprocessid</command>";
			int cnt=0;
			try
			{
			
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				while(rs.next()){

					
					xml=xml+"<count><PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";					
					xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></count>";
			
					
					cnt++;
				
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
					
					xml=xml+"</response>";
					
					System.out.println(xml);
				
			}
			catch(Exception e){
			
			}
				
			
			
			
	}
		else if(command.equalsIgnoreCase("getduplicate"))
		{
			xml="";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));			
			int proc_id=Integer.parseInt(request.getParameter("proc_id"));
			

			
		
			
			try
			{
			
			xml+="<response><command>getduplicate</command>";
			String sql="SELECT * " +
			"FROM " +
			"  (SELECT salary_year, " +
			"    salary_month, " +
			"    breakup_slno, " +
			"    process_flow_id " +
			"  FROM HRM_PAY_EMP_BREAK_DETAILS_SUP " +
			"  WHERE employee_id ="+emp_id+" " +
			"  AND pay_process_id="+proc_id+" " +
			"  GROUP BY salary_year, " +
			"    salary_month, " +
			"    breakup_slno, " +
			"    process_flow_id " +
			"  ORDER BY salary_year, " +
			"    salary_month, " +
			"    breakup_slno, " +
			"    process_flow_id " +
			"  )";
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			int cnt=0;
			while(rst.next())
			{
				xml+="<count>";
				xml+="<salary_year>"+rst.getInt("salary_year")+"</salary_year>";
				xml+="<salary_month>"+rst.getInt("salary_month")+"</salary_month>";
				xml+="<process_flow_id>"+rst.getString("process_flow_id")+"</process_flow_id>";			
				xml+="</count>";
				cnt++;
			}
			
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
			
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		
		}
		else if (command.equalsIgnoreCase("getdetails1"))
		{
			String [] sal_year;
			String [] sal_month;
			String [] break_slno;
			String [] no_days;
			
			xml="";
			xml = "<response><command>getDetails</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int proc_year=Integer.parseInt(request.getParameter("proc_year"));
			int proc_month=Integer.parseInt(request.getParameter("proc_month"));
			int proc_id=Integer.parseInt(request.getParameter("proc_id"));
			sal_year=request.getParameterValues("salary_year");
			sal_month=request.getParameterValues("salary_month");
			break_slno=request.getParameterValues("break_slno");
			int lastpay_year=0,lastpay_month=0,lastpay_id=0;
			no_days=request.getParameterValues("no_days");
			try
			{
				int cnt=0;
				String sq="select SALARY_PROCESS_ID,SALARY_YEAR,SALARY_MONTH from HRM_PAY_LASTPAY_DRAWN_MST where employee_id="+emp_id;
				System.out.println(sq);
				ps=con.prepareStatement(sq);
				rs=ps.executeQuery();
				if(rs.next())
				{
					
					lastpay_id=rs.getInt("SALARY_PROCESS_ID");
					lastpay_year=rs.getInt("SALARY_YEAR");
					lastpay_month=rs.getInt("SALARY_MONTH");
				
				}
				
				ps=null;
				rs=null;
				
				String sq1="delete from HRM_PAY_EMP_SALARY_SUP_TEMP where employee_id="+emp_id+" and PAY_PROCESS_ID="+proc_id;
				System.out.println(sq);
				ps=con.prepareStatement(sq1);
				ps.executeUpdate();
				System.out.println(sq1);
				ps=null;
				rs=null;
				
				for(int i=0;i<break_slno.length;i++)
				{
					try
					{
					CallableStatement call1=con.prepareCall("{call  hrm_pay_emp_sup_temp(?,?,?,?,?,?,?,?,?,?,?)}");
			         
					call1.setInt(1, emp_id);
					call1.setInt(2, Integer.parseInt(sal_year[i]));
					call1.setInt(3, Integer.parseInt(sal_month[i]));
					call1.setInt(4, lastpay_year);
					call1.setInt(5, lastpay_month);
					call1.setInt(6, lastpay_id);
					call1.setInt(7, proc_id);
					call1.setInt(8, proc_year);
					call1.setInt(9, proc_month);
					call1.setInt(10, Integer.parseInt(no_days[i]));
					call1.setInt(11, Integer.parseInt(break_slno[i]));
			        call1.execute();
					}
					catch(Exception e)
					{
						System.out.println("ERROR  IN PROCEDURE : "+e);
					}
			 
					
				}
				
				try
				{
				ps=con.prepareStatement("SELECT EMPLOYEE_ID, " +
						"  SALARY_YEAR, " +
						"  SALARY_MONTH, " +
						"  PROCESS_YEAR, " +
						"  PROCESS_MONTH, " +
						"  PAY_PROCESS_ID, " +
						"  mst.PAY_ELEMENT_ID AS PAY_ELEMENT_ID, " +
						"  PAY_ELEMENT_VALUE, " +
						"  TOTAL_NO_OF_INSTALLMENT, " +
						"  CURRENT_INSTALLMENT, " +
						"  pay_element_name, " +
						"  REP_PERD_SLNO , " +
						"  pay_element_type_id , " +
						"  BAL_INST_NO1, " +
						"  BAL_AMT1, " +
						"  BAL_INST_NO2, " +
						"  BAL_AMT2,PROCESS_FLOW_ID " +
						"FROM " +
						"  (SELECT EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    PAY_PROCESS_YEAR  AS PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH AS PROCESS_MONTH, " +
						"    PAY_PROCESS_ID, " +
						"    PROCESS_FLOW_ID, " +
						"    PAYELEMENT_ID        AS PAY_ELEMENT_ID, " +
						"    PAY_AMOUNT           AS PAY_ELEMENT_VALUE, " +
						"    TOTAL_NO_INSTALMENTS AS TOTAL_NO_OF_INSTALLMENT, " +
						"    CURRENT_INST_NO      AS CURRENT_INSTALLMENT, " +
						"    BREAKUP_SLNO         AS REP_PERD_SLNO , " +
						"    BAL_INST_NO1         AS BAL_INST_NO1, " +
						"    BAL_INST_NO2         AS BAL_INST_NO2, " +
						"    BAL_INST_AMT1        AS BAL_AMT1, " +
						"    BAL_INST_AMT2        AS BAL_AMT2 " +
						"  FROM HRM_PAY_EMP_BREAK_DETAILS_SUP " +
						"  WHERE PAY_PROCESS_ID=? " +
						"  AND employee_id     =? " +
						"  )mst " +
						"JOIN " +
						"  (SELECT pay_element_id, " +
						"    pay_element_name, " +
						"    pay_element_type_id " +
						"  FROM hrm_pay_elements_mst " +
						"  )ele " +
						"ON ele.pay_element_id=mst.pay_element_id " +
						"ORDER BY pay_element_type_id DESC, " +
						"  pay_element_id, " +
						"  SALARY_YEAR, " +
						"  SALARY_MONTH");
				ps.setInt(1, proc_id);
				ps.setInt(2, emp_id);
				rs=ps.executeQuery();
				while(rs.next()){
					
					xml=xml+"<count><payelement>"+rs.getString("PAY_ELEMENT_ID")+"</payelement>";
					xml=xml+"<breakslno>"+rs.getInt("REP_PERD_SLNO")+"</breakslno>";
					xml=xml+"<pay_val>"+rs.getInt("PAY_ELEMENT_VALUE")+"</pay_val>";
					xml=xml+"<currentinst>"+rs.getInt("CURRENT_INSTALLMENT")+"</currentinst>";
					xml=xml+"<totalinst>"+rs.getInt("TOTAL_NO_OF_INSTALLMENT")+"</totalinst>";
					xml=xml+"<PAY_ELEMENT_TYPE_ID>"+rs.getString("pay_element_type_id")+"</PAY_ELEMENT_TYPE_ID>";
					
					xml=xml+"<SALARY_MONTH>"+rs.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
					xml=xml+"<SALARY_YEAR>"+rs.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
//					xml=xml+"<BAL_INST_NO1>"+rs.getInt("BAL_INST_NO1")+"</BAL_INST_NO1>";
//					xml=xml+"<BAL_AMT1>"+rs.getInt("BAL_AMT1")+"</BAL_AMT1>";
//					xml=xml+"<BAL_INST_NO2>"+rs.getInt("BAL_INST_NO2")+"</BAL_INST_NO2>";
//					xml=xml+"<BAL_AMT2>"+rs.getInt("BAL_AMT2")+"</BAL_AMT2>";
					xml=xml+"<flow_id>"+rs.getString("PROCESS_FLOW_ID")+"</flow_id></count>";
					
						
						cnt++;
					}
				}
				catch(Exception e)
				{
					System.out.println("ERROR IN SELECT DETAILS : "+e);
				}
					if(cnt>0)
						xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
										
					xml=xml+"</response>";
			}
			catch(Exception e)
			{
				System.out.println("ERROR :"+e);
			}
			
			
			
			
			
			
			
	
	
								
		}
		else if (command.equalsIgnoreCase("getdetails"))
		{
			String [] sal_year;
			String [] sal_month;
			String [] break_slno;
			String [] no_days;
			
			xml="";
			xml = "<response><command>getDetails</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int proc_year=Integer.parseInt(request.getParameter("proc_year"));
			int proc_month=Integer.parseInt(request.getParameter("proc_month"));
			int proc_id=Integer.parseInt(request.getParameter("proc_id"));
			sal_year=request.getParameterValues("salary_year");
			sal_month=request.getParameterValues("salary_month");
			break_slno=request.getParameterValues("break_slno");
			int lastpay_year=0,lastpay_month=0,lastpay_id=0;
			no_days=request.getParameterValues("no_days");
			try
			{
				int cnt=0;
				String sq="select SALARY_PROCESS_ID,SALARY_YEAR,SALARY_MONTH from HRM_PAY_LASTPAY_DRAWN_MST where employee_id="+emp_id;
				System.out.println(sq);
				ps=con.prepareStatement(sq);
				rs=ps.executeQuery();
				if(rs.next())
				{
					
					lastpay_id=rs.getInt("SALARY_PROCESS_ID");
					lastpay_year=rs.getInt("SALARY_YEAR");
					lastpay_month=rs.getInt("SALARY_MONTH");
				
				}
				
				ps=null;
				rs=null;
				
				String sq1="delete from HRM_PAY_EMP_SALARY_SUP_TEMP where employee_id="+emp_id+" and PAY_PROCESS_ID="+proc_id;
				System.out.println(sq);
				ps=con.prepareStatement(sq1);
				ps.executeUpdate();
				System.out.println(sq1);
				ps=null;
				rs=null;
				
				for(int i=0;i<break_slno.length;i++)
				{
					try
					{
					CallableStatement call1=con.prepareCall("{call  hrm_pay_emp_sup_temp(?,?,?,?,?,?,?,?,?,?,?)}");
			         
					call1.setInt(1, emp_id);
					call1.setInt(2, Integer.parseInt(sal_year[i]));
					call1.setInt(3, Integer.parseInt(sal_month[i]));
					call1.setInt(4, lastpay_year);
					call1.setInt(5, lastpay_month);
					call1.setInt(6, lastpay_id);
					call1.setInt(7, proc_id);
					call1.setInt(8, proc_year);
					call1.setInt(9, proc_month);
					call1.setInt(10, Integer.parseInt(no_days[i]));
					call1.setInt(11, Integer.parseInt(break_slno[i]));
			        call1.execute();
					}
					catch(Exception e)
					{
						System.out.println("ERROR  IN PROCEDURE : "+e);
					}
			 
					
				}
				
				try
				{
				ps=con.prepareStatement("SELECT EMPLOYEE_ID, " +
						"  SALARY_YEAR, " +
						"  SALARY_MONTH, " +
						"  PROCESS_YEAR, " +
						"  PROCESS_MONTH, " +
						"  PAY_PROCESS_ID, " +
						"  mst.PAY_ELEMENT_ID AS PAY_ELEMENT_ID, " +
						"  PAY_ELEMENT_VALUE, " +
						"  TOTAL_NO_OF_INSTALLMENT, " +
						"  CURRENT_INSTALLMENT, " +
						"  pay_element_name, " +
						"  REP_PERD_SLNO , " +
						"  pay_element_type_id , " +
						"  BAL_INST_NO1, " +
						"  BAL_AMT1, " +
						"  BAL_INST_NO2, " +
						"  BAL_AMT2 " +
						"FROM " +
						"  (SELECT EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    PROCESS_YEAR, " +
						"    PROCESS_MONTH, " +
						"    PAY_PROCESS_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    TOTAL_NO_OF_INSTALLMENT, " +
						"    CURRENT_INSTALLMENT, " +
						"    REP_PERD_SLNO , " +
						"    BAL_INST_NO1, " +
						"    BAL_AMT1, " +
						"    BAL_INST_NO2, " +
						"    BAL_AMT2 " +
						"  FROM HRM_PAY_EMP_SALARY_SUP_TEMP " +
						"  WHERE PAY_PROCESS_ID=? " +
						"  AND employee_id     =? " +
						"  )mst " +
						"JOIN " +
						"  (SELECT pay_element_id, " +
						"    pay_element_name, " +
						"    pay_element_type_id " +
						"  FROM hrm_pay_elements_mst " +
						"  )ele " +
						"ON ele.pay_element_id=mst.pay_element_id " +
						"ORDER BY pay_element_type_id DESC, " +
						"  pay_element_id, " +
						"  SALARY_YEAR, " +
						"  SALARY_MONTH");
				ps.setInt(1, proc_id);
				ps.setInt(2, emp_id);
				rs=ps.executeQuery();
				while(rs.next()){
					
					xml=xml+"<count><payelement>"+rs.getString("PAY_ELEMENT_ID")+"</payelement>";
					xml=xml+"<breakslno>"+rs.getInt("REP_PERD_SLNO")+"</breakslno>";
					xml=xml+"<pay_val>"+rs.getInt("PAY_ELEMENT_VALUE")+"</pay_val>";
					xml=xml+"<currentinst>"+rs.getInt("CURRENT_INSTALLMENT")+"</currentinst>";
					xml=xml+"<totalinst>"+rs.getInt("TOTAL_NO_OF_INSTALLMENT")+"</totalinst>";
					xml=xml+"<PAY_ELEMENT_TYPE_ID>"+rs.getString("pay_element_type_id")+"</PAY_ELEMENT_TYPE_ID>";
					
					xml=xml+"<SALARY_MONTH>"+rs.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
					xml=xml+"<SALARY_YEAR>"+rs.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
//					xml=xml+"<BAL_INST_NO1>"+rs.getInt("BAL_INST_NO1")+"</BAL_INST_NO1>";
//					xml=xml+"<BAL_AMT1>"+rs.getInt("BAL_AMT1")+"</BAL_AMT1>";
//					xml=xml+"<BAL_INST_NO2>"+rs.getInt("BAL_INST_NO2")+"</BAL_INST_NO2>";
//					xml=xml+"<BAL_AMT2>"+rs.getInt("BAL_AMT2")+"</BAL_AMT2>";
					xml=xml+"<flow_id>CR</flow_id></count>";
					
						
						cnt++;
					}
				}
				catch(Exception e)
				{
					System.out.println("ERROR IN SELECT DETAILS : "+e);
				}
					if(cnt>0)
						xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
										
					xml=xml+"</response>";
			}
			catch(Exception e)
			{
				System.out.println("ERROR :"+e);
			}
			
			
			
			
			
			
			
	
	
								
		}
		else if(command.equalsIgnoreCase("grade"))
		{

			
			String band=request.getParameter("payband");
			xml="";
			xml = "<response><command>grade</command>";
			int cnt=0;
			try{


													 ps=con.prepareStatement("select GRADEPAY_CODE,GRADEPAY from HRM_PAY_GRADEPAY_MST where PAY_BAND_CODE=?");
																		
															ps.setString(1, band);														
															 rs=ps.executeQuery();
															while(rs.next()){
																
																xml=xml+"<grade><GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
																
																xml=xml+"<GRADEPAY>"+rs.getInt("GRADEPAY")+"</GRADEPAY></grade>";
																cnt++;
																}
												

									if(cnt>0)
										xml=xml+"<flag>success</flag>";
										else
											xml=xml+"<flag>failure</flag>";
										
										xml=xml+"</response>";
									
									}
									catch(Exception e){
										System.out.println("ERROR: "+e);
									}
		
		}
		else if (command.equalsIgnoreCase("lastpaydrawn"))
		{}
		else if(command.equalsIgnoreCase("Add"))
		{
			System.out.println("HAI");
			xml="";
			xml = "<response><command>ADD</command>";
			int cnt=0;
			try
			{

			int office_id=Integer.parseInt(request.getParameter("office_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int acc_offid=Integer.parseInt(request.getParameter("acc_offid"));
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));

			int proc_year=Integer.parseInt(request.getParameter("proc_year"));
			int proc_month=Integer.parseInt(request.getParameter("proc_month"));
			int proc_id=Integer.parseInt(request.getParameter("proc_id"));
			

			breakup=request.getParameterValues("breakup");
			payelement=request.getParameterValues("payelement");
			payvalue=request.getParameterValues("payvalue");
			salary_year=request.getParameterValues("salary_year");
			salary_month=request.getParameterValues("salary_month");
			curinst=request.getParameterValues("curinst");
			totinst=request.getParameterValues("totinst");
//			balinstno1=request.getParameterValues("balinstno1");
//			balinstno2=request.getParameterValues("balinstno2");
//			balinstamt1=request.getParameterValues("balinstamt1");
//			balinstamt2=request.getParameterValues("balinstamt2");
			
			
			try{
				
			ps=null;
			ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAK_DETAILS_SUP   where   EMPLOYEE_ID=? and PAY_PROCESS_ID=?" );
							
							ps.setInt(1, emp_id);
							ps.setInt(2, proc_id);				
							cnt=ps.executeUpdate();
							 
		}
		
		catch(Exception e){
			System.out.println("ERROR DELETE BREAKUP: "+e);
		}
			
			
			
			for(int i=0;i<breakup.length;i++)
			{
				ps=null;
				try{
					
//					ps=con.prepareStatement("");
					
					System.out.println("balinstno1 : "+balinstno1);
					System.out.println("balinstno2 : "+balinstno2);
					System.out.println("balinstamt1 : "+balinstamt1);
					System.out.println("balinstamt2 : "+balinstamt2);
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_BREAK_DETAILS_SUP " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    BREAKUP_SLNO, " +
						"    PAYELEMENT_ID, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH, " +
						"    PAY_PROCESS_ID, " +
						"    PAY_AMOUNT, " +
						"    TOTAL_NO_INSTALMENTS, " +
						"    CURRENT_INST_NO, " +
						"    BAL_INST_NO1  , " +
						"    BAL_INST_NO2 , " +
						"    BAL_INST_AMT1 , " +
						"    BAL_INST_AMT2 , " +
						"    PROCESS_FLOW_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    OFFICE_ID " +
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
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ? " +
						"  )");
				
				ps.setInt(1, emp_id);
				ps.setInt(2, Integer.parseInt(salary_year[i]));
				ps.setInt(3, Integer.parseInt(salary_month[i]));
				ps.setInt(4, Integer.parseInt(breakup[i]));
				ps.setString(5, payelement[i]);
				ps.setInt(6, proc_year);
				ps.setInt(7, proc_month);
				ps.setInt(8, proc_id);
				ps.setInt(9, Integer.parseInt(payvalue[i]));
				ps.setInt(10, Integer.parseInt(totinst[i]));
				ps.setInt(11, Integer.parseInt(curinst[i]));
				ps.setInt(12, balinstno1);
				ps.setInt(13, balinstno2);
				ps.setInt(14, balinstamt1);
				ps.setInt(15, balinstamt2);
				ps.setString(16, "CR");
				ps.setString(17, updatedby);
				ps.setInt(18, acc_offid);
				ps.executeUpdate();
				
				cnt++;
				
				
				}
				
				catch(Exception e){
					System.out.println("ERROR INSERT BREAKUP: "+e);
				}
				
			}
			
			
			
			
		}
			catch(Exception e){
				System.out.println("ERROR GET VALUES BREAKUP: "+e);
			}



			if(cnt>0)
			xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
			xml=xml+"</response>";

			
			
		}
	
		else if(command.equalsIgnoreCase("validate"))
		{
			System.out.println("HAI");
			xml="";
			xml = "<response><command>validate</command>";
			int cnt=0;
			try
			{

			int office_id=Integer.parseInt(request.getParameter("office_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int acc_offid=Integer.parseInt(request.getParameter("acc_offid"));
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));

			int proc_year=Integer.parseInt(request.getParameter("proc_year"));
			int proc_month=Integer.parseInt(request.getParameter("proc_month"));
			int proc_id=Integer.parseInt(request.getParameter("proc_id"));
			

			breakup=request.getParameterValues("breakup");
			payelement=request.getParameterValues("payelement");
			payvalue=request.getParameterValues("payvalue");
			salary_year=request.getParameterValues("salary_year");
			salary_month=request.getParameterValues("salary_month");
			curinst=request.getParameterValues("curinst");
			totinst=request.getParameterValues("totinst");
//			balinstno1=request.getParameterValues("balinstno1");
//			balinstno2=request.getParameterValues("balinstno2");
//			balinstamt1=request.getParameterValues("balinstamt1");
//			balinstamt2=request.getParameterValues("balinstamt2");
			
			
			try{
				
			ps=null;
			ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAK_DETAILS_SUP   where   EMPLOYEE_ID=? and PAY_PROCESS_ID=?" );
							
							ps.setInt(1, emp_id);
							ps.setInt(2, proc_id);				
							cnt=ps.executeUpdate();
							 
		}
		
		catch(Exception e){
			System.out.println("ERROR DELETE BREAKUP: "+e);
		}
			
			
			
			for(int i=0;i<breakup.length;i++)
			{
				ps=null;
				try{
					
//					ps=con.prepareStatement("");
					
					System.out.println("balinstno1 : "+balinstno1);
					System.out.println("balinstno2 : "+balinstno2);
					System.out.println("balinstamt1 : "+balinstamt1);
					System.out.println("balinstamt2 : "+balinstamt2);
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_BREAK_DETAILS_SUP " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    BREAKUP_SLNO, " +
						"    PAYELEMENT_ID, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH, " +
						"    PAY_PROCESS_ID, " +
						"    PAY_AMOUNT, " +
						"    TOTAL_NO_INSTALMENTS, " +
						"    CURRENT_INST_NO, " +
						"    BAL_INST_NO1  , " +
						"    BAL_INST_NO2 , " +
						"    BAL_INST_AMT1 , " +
						"    BAL_INST_AMT2 , " +
						"    PROCESS_FLOW_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    OFFICE_ID " +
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
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ? " +
						"  )");
				
				ps.setInt(1, emp_id);
				ps.setInt(2, Integer.parseInt(salary_year[i]));
				ps.setInt(3, Integer.parseInt(salary_month[i]));
				ps.setInt(4, Integer.parseInt(breakup[i]));
				ps.setString(5, payelement[i]);
				ps.setInt(6, proc_year);
				ps.setInt(7, proc_month);
				ps.setInt(8, proc_id);
				ps.setInt(9, Integer.parseInt(payvalue[i]));
				ps.setInt(10, Integer.parseInt(totinst[i]));
				ps.setInt(11, Integer.parseInt(curinst[i]));
				ps.setInt(12, balinstno1);
				ps.setInt(13, balinstno2);
				ps.setInt(14, balinstamt1);
				ps.setInt(15, balinstamt2);
				ps.setString(16, "FR");
				ps.setString(17, updatedby);
				ps.setInt(18, acc_offid);
				ps.executeUpdate();
				
				cnt++;
				
				
				}
				
				catch(Exception e){
					System.out.println("ERROR INSERT BREAKUP: "+e);
				}
				
			}
			
			
			
			
		}
			catch(Exception e){
				System.out.println("ERROR GET VALUES BREAKUP: "+e);
			}



			if(cnt>0)
			xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
			xml=xml+"</response>";

			
			
		}
		

		out.println(xml);
		out.close();

	}

	
}