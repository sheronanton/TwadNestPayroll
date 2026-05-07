package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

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

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

public class Hrm_pay_emp_rep_period_attend_updation extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	int rs = 0;
	ResultSet rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	ResultSet result=null;
	ResultSet res=null;
	String xml = "";
	int t_id = 0;
	int cnt=0;
	String t_desc;
	String [] ndayspresent;
	String [] ndaysfullpay;
	String [] ndayshalfpay;
	String [] ndaysnopay;
	String [] ndayslosspay;
	String [] ndayssus50;
	String [] ndayssus75;
	
	String [] breakupslno;
	
	String [] fdatepresent;
	String [] fdatefullpay;
	String [] fdatehalfpay;
	String [] fdatenopay;
	String [] fdatelosspay;
	String [] fdatesus50;
	String [] fdatesus75;
	
	String [] tdatepresent;
	String [] tdatefullpay;
	String [] tdatehalfpay;
	String [] tdatenopay;
	String [] tdatelosspay;
	String [] tdatesus50;
	String [] tdatesus75;
	
	String [] todate;
	String [] periodtotdays;
	String [] nosal_reasonid;
	
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		     LoadDriver driver = new LoadDriver();
			con=driver.getConnection();
			CommonModel cm=new CommonModel();
			response.setContentType(CONTENT_TYPE);
			PrintWriter out = response.getWriter();
			response.setHeader("Cache-Control", "no-cache");
			String command;
			PreparedStatement ps=null,ps1=null,ps2=null;
			ResultSet rs=null,rs1=null,rs2=null;
			int rs4=0;
			command = request.getParameter("command");
			int acc_unit_id = 0,acc_office_code=0,sales_year,sales_month,pay_process_id,employee_id,no_days_present,breakupno = 0;
			int no_days_with_pay,no_days_without_pay,no_days_half_pay,suspenision_days_five,suspension_days_seven,total_days,office_id,reason_id=0;
			String pay_bill_group_id,recovery_code,month_name,employee_name,from_date,to_date,remark;
			String no_days_from="",no_days_to="",no_days_half_from="",no_days_half_to="",no_days_without_from="",no_days_without_to="",no_days_five_from="",no_days_five_to="",no_days_seven_from="",no_days_seven_to="";
			 
	        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
			
			
			java.sql.Timestamp ts=null;
				try {
					ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			
			
			
			HttpSession session = request.getSession(false);
			
			System.out.println("command :" + command);
			String updatedby = (String) session.getAttribute("UserId");
			 if(command.equalsIgnoreCase("empcheck")){
					
					System.out.println("Employee checking");
					xml="";
					xml+="<response><command>empcheck</command>";
					try{
						int emp_id=Integer.parseInt(request.getParameter("emp_id"));
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
						
						ps=con.prepareStatement("select EMPLOYEE_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID=? and ACCOUNTING_UNIT_ID=? and ACCOUNTING_FOR_OFFICE_ID=? and PAY_BILL_GROUP_ID=?");
						ps.setInt(1,emp_id);
						ps.setInt(2,unit_code);
						ps.setInt(3,acc_off_id);
						ps.setInt(4,pay_group_id);
						res=ps.executeQuery();
						if(res.next()){
							xml=xml+"<flag>success</flag>";
						}
						else{
							xml=xml+"<flag>failure</flag>";
						}
					}
					catch(Exception e){
						xml=xml+"<flag>failure</flag>";
						System.out.println("ERROR : "+e);
						
					}
					xml=xml+"</response>";
						 
				}
			if (command.equalsIgnoreCase("Add")) {
				xml="";
				xml = "<response><command>Addition</command>";
				System.out.println("under addition");
			
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				int totaldays=Integer.parseInt(request.getParameter("totaldays"));
				
				int fulpay=0;
				String fulfromdate="";
				String fultodate="";
				
				breakupslno=request.getParameterValues("breakupslno");
				ndayspresent=request.getParameterValues("ndayspresent");
				ndaysfullpay=request.getParameterValues("ndaysfullpay");
				ndayshalfpay=request.getParameterValues("ndayshalfpay");
				ndaysnopay=request.getParameterValues("ndaysnopay");
				ndayslosspay=request.getParameterValues("ndayslosspay");
				ndayssus50=request.getParameterValues("ndayssus50");
				ndayssus75=request.getParameterValues("ndayssus75");
				fdatepresent=request.getParameterValues("fdatepresent");
				fdatefullpay=request.getParameterValues("fdatefullpay");
				fdatehalfpay=request.getParameterValues("fdatehalfpay");
				fdatenopay=request.getParameterValues("fdatenopay");
				fdatelosspay=request.getParameterValues("fdatelosspay");
				fdatesus50=request.getParameterValues("fdatesus50");
				fdatesus75=request.getParameterValues("fdatesus75");
				tdatepresent=request.getParameterValues("tdatepresent");
				tdatefullpay=request.getParameterValues("tdatefullpay");
				tdatehalfpay=request.getParameterValues("tdatehalfpay");
				tdatenopay=request.getParameterValues("tdatenopay");
				tdatelosspay=request.getParameterValues("tdatelosspay");
				tdatesus50=request.getParameterValues("tdatesus50");
				tdatesus75=request.getParameterValues("tdatesus75");
				periodtotdays=request.getParameterValues("periodtotdays");
				nosal_reasonid=request.getParameterValues("nosal_reasonid");

				int breakuplength=breakupslno.length;
				
				for(int m=0;m<breakuplength;m++){
					System.out.println("m value:"+m);
					try{
						ps=null;
				
						
						fulpay=Integer.parseInt(ndayspresent[m])+Integer.parseInt(ndaysfullpay[m]);
						String val [];
						val=fdatepresent[m].split("/");
						String val1 [];
						val1=fdatefullpay[m].split("/");
						
						System.out.println("values...............................................");
						System.out.println("val.......:"+val[0]+"val1......."+val1[0]);
						if(!val1[0].equals(""))
						{
							System.out.println("in if loop......for from date......");
						if(Integer.parseInt(val[0])<Integer.parseInt(val1[0]))
							fulfromdate=fdatepresent[m];
						else
							fulfromdate=fdatefullpay[m];
						}
						
						else
						{
							System.out.println("in else  loop......for from date......");
							fulfromdate=fdatepresent[m];
						}
						val=null;
						val1=null;
						val=tdatepresent[m].split("/");
						val1=tdatefullpay[m].split("/");
						
						System.out.println("in 2 nd val.......:"+val[0]+"val1......."+val1[0]);
						
						if(!val1[0].equals(""))
						{
							System.out.println("in if loop......for to date......");
						if(Integer.parseInt(val[0])>Integer.parseInt(val1[0]))
							fultodate=tdatepresent[m];
						else
							fultodate=tdatefullpay[m];
						}
						else
						{
							System.out.println("in else  loop......for to date......");
							fultodate=tdatepresent[m];
						}
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    SALARY_YEAR, " +
							"    SALARY_MONTH, " +
							"    REP_PERD_BREAKUP_SLNO, " +
							"    NO_OF_DAYS_FULL_PAY, " +
							"    NO_OF_DAYS_HALF_PAY, " +
							"    NO_OF_DAYS_NO_PAY, " +
							"    NO_OF_DAYS_SUSPENSION_50, " +
							"    NO_OF_DAYS_SUSPENSION_75, " +
							"    UPDATED_BY_USER_ID, " +
							"    UPDATED_DATE, " +
							"    PROCESS_FLOW_ID, " +
							"    REMARKS, " +							
							"    NOSALARY_REASON_ID, " +
							"    FULL_PAY_FROM, " +
							"    FULL_PAY_TO, " +
							"    HALF_PAY_FROM, " +
							"    HALF_PAY_TO, " +
							"    NO_PAY_FROM, " +
							"    NO_PAY_TO, " +
							"    SUS_PAY_50_FROM, " +
							"    SUS_PAY_50_TO, " +
							"    SUS_PAY_75_FROM, " +
							"    SUS_PAY_75_TO, " +
							"    NO_OF_DAYS_LOSS_OF_PAY, " +
							"    LOSS_OF_PAY_FROM, " +
							"    LOSS_OF_PAY_TO, " +
							"    NO_OF_LEAVE_FULL_PAY, " +
							"    LEAVE_FULL_PAY_FROM, " +
							"    LEAVE_FULL_PAY_TO," +
							" 	 NO_OF_DAYS_PRESENT, " +
							"	 PRESENT_DAY_FROM," +
							"	 PRESENT_DAY_TO " +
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
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    to_date(?,'dd/mm/yyyy') " +
							"  )"
);
										
										ps.setInt(1, emp_id);										
										ps.setInt(2, syear);										
										ps.setInt(3, smonth);										
										ps.setInt(4, Integer.parseInt(breakupslno[m]));										
										ps.setInt(5, fulpay);										
										ps.setInt(6, Integer.parseInt(ndayshalfpay[m]));										
										ps.setInt(7, Integer.parseInt(ndaysnopay[m]));									
										ps.setInt(8, Integer.parseInt(ndayssus50[m]));										
										ps.setInt(9, Integer.parseInt(ndayssus75[m]));	
										ps.setString(10,updatedby);							
										ps.setTimestamp(11, ts);
										ps.setString(12, "CR");
										ps.setString(13, "");
										
										ps.setInt(14, Integer.parseInt(nosal_reasonid[m]));
										
										ps.setString(15, fulfromdate);
										
										ps.setString(16, fultodate);
										
										ps.setString(17, fdatehalfpay[m]);
										
										ps.setString(18, tdatehalfpay[m]);
										
										ps.setString(19, fdatenopay[m]);
										
										ps.setString(20, tdatenopay[m]);
										
										ps.setString(21, fdatesus50[m]);
										
										ps.setString(22, tdatesus50[m]);
										
										ps.setString(23, fdatesus75[m]);
										
										ps.setString(24, tdatesus75[m]);
										
										ps.setInt(25, Integer.parseInt(ndayslosspay[m]));
										
										ps.setString(26, fdatelosspay[m]);
										
										ps.setString(27, tdatelosspay[m]);
										
										ps.setInt(28, Integer.parseInt(ndaysfullpay[m]));
										
										ps.setString(29, fdatefullpay[m]);
										
										ps.setString(30, tdatefullpay[m]);
										ps.setInt(31, Integer.parseInt(ndayspresent[m]));		
										ps.setString(32, fdatepresent[m]);
										
										ps.setString(33, tdatepresent[m]);
										
										 cnt=ps.executeUpdate();
										 if(cnt>0)
												xml=xml+"<flag>success</flag>";
										else
												xml=xml+"<flag>failure</flag>";
										 
										 System.out.println("xml ......... "+xml); 
										 
					}
					
					catch(Exception e){
						System.out.println("ERROR INSERT ATTENDENCE: "+e);
					}
				}
				
				 xml=xml+"</response>";
				 try
				 {
				 String sql1="select * from HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+emp_id+" and salary_year="+syear+" and salary_month="+smonth+" and ASSOCIATED_BILL_TYPE !='SUP'";
				 System.out.println(sql1);
				 ps=con.prepareStatement(sql1);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					 
					 int rep_perd=rs.getInt("REP_PERD_BREAKUP_SLNO");
					 String sql="select count(*) as count from HRM_PAY_ELIGIBLE_PAY where employee_id="+emp_id+" and SALARY_YEAR="+syear+" and SALARY_MONTH="+smonth+" and attendance_breakup_slno="+rep_perd;
					 System.out.println(sql);
					 ps1=con.prepareStatement(sql);
					 rs1=ps1.executeQuery();
					 if(rs1.next())
					 {
						 if(rs1.getInt("count")==0)
						 {
							 try
							 {
							 String sql3="INSERT INTO HRM_PAY_ELIGIBLE_PAY " +
							 "SELECT EMPLOYEE_ID, " +
							 "  SALARY_YEAR, " +
							 "  SALARY_MONTH, " +
							 "  "+rep_perd+", " +
							 "  PAY_ELEMENT_ID, " +
							 "  PAY_ELEMENT_VALUE, " +
							 "  'system', " +
							 "  clock_timestamp(), " +
							 "  'CR', " +
							 "  'REG' " +
							 "FROM HRM_PAY_ELIGIBLE_PAY " +
							 "WHERE EMPLOYEE_ID          ="+emp_id+" " +
							 "AND SALARY_YEAR            ="+syear+" " +
							 "AND SALARY_MONTH           ="+smonth+" " +
							 "AND attendance_breakup_slno= " +
							 "  (SELECT MAX(attendance_breakup_slno) " +
							 "  FROM HRM_PAY_ELIGIBLE_PAY " +
							 "  WHERE EMPLOYEE_ID="+emp_id+" " +
							 "  AND SALARY_YEAR  ="+syear+" " +
							 "  AND SALARY_MONTH ="+smonth+" " +
							 "  )";
							 System.out.println(sql3);
							 ps2=con.prepareStatement(sql3);
							 ps2.executeUpdate();
							 }
							 catch(Exception e)
							 {
								 System.out.println("ERROR in INSERT : "+e);
							 }
							 
							 
							 
						 }
					 }
					 
					 ps1=null;
					 ps=null;
					 ps2=null;
					 
					  sql="select count(*) as count from HRM_PAY_ELIGIBLE_ALLOWANCES where employee_id="+emp_id+" and SALARY_YEAR="+syear+" and SALARY_MONTH="+smonth+" and attendance_breakup_slno="+rep_perd;
					  System.out.println(sql);
					 ps1=con.prepareStatement(sql);
					 rs1=ps1.executeQuery();
					 if(rs1.next())
					 {
						 if(rs1.getInt("count")==0)
						 {
							 try
							 {
							 String sql3="INSERT INTO HRM_PAY_ELIGIBLE_ALLOWANCES " +
							 "SELECT EMPLOYEE_ID, " +
							 "  SALARY_YEAR, " +
							 "  SALARY_MONTH, " +
							 "  "+rep_perd+", " +
							 "  PAY_ELEMENT_ID, " +
							 "  PAY_ELEMENT_VALUE, " +
							 "  'system', " +
							 "  clock_timestamp(), " +
							 "  'CR', " +
							 "  'REG', " +
							 "  '' " +
							 "FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
							 "WHERE EMPLOYEE_ID          ="+emp_id+" " +
							 "AND SALARY_YEAR            ="+syear+" " +
							 "AND SALARY_MONTH           ="+smonth+" " +
							 "AND attendance_breakup_slno= " +
							 "  (SELECT MAX(attendance_breakup_slno) " +
							 "  FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
							 "  WHERE EMPLOYEE_ID="+emp_id+" " +
							 "  AND SALARY_YEAR  ="+syear+" " +
							 "  AND SALARY_MONTH ="+smonth+" " +
							 "  )";
							 System.out.println(sql3);
							 ps2=con.prepareStatement(sql3);
							 ps2.executeUpdate();
							 }
							 catch(Exception e)
							 {
								 System.out.println("ERROR in INSERT : "+e);
							 }
							 
							 
							 
						 }
					 }
					 
					 
					 
					 
					 
				 }
				 
				 ps=null;
				  sql1="select * from HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+emp_id+" and salary_year="+syear+" and salary_month="+smonth+" and ASSOCIATED_BILL_TYPE ='SUP'";
				 System.out.println(sql1);
				 ps=con.prepareStatement(sql1);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {	ps2=null;
					 sql1="DELETE " +
					 "FROM HRM_PAY_EMP_REP_PERD_BILL_LINK " +
					 "WHERE EMPLOYEE_ID         = "+emp_id+" " +
					 "AND SALARY_YEAR           = "+syear+" " +
					 "AND SALARY_MONTH          = "+smonth+" " +
					 "AND REP_PERD_BREAKUP_SLNO = "+rs.getInt("REP_PERD_BREAKUP_SLNO")+"";
					 System.out.println(sql1);
					 ps2=con.prepareStatement(sql1);
					 ps2.executeUpdate();
				 }
				 
				 
				 ps2=null;
				 sql1="DELETE " +
				 "FROM HRM_PAY_EMP_ATTENDANCE " +
				 "WHERE " +
				 " SALARY_YEAR  = "+syear+" " +
				 "AND SALARY_MONTH = "+smonth+" " +
				 "AND EMPLOYEE_ID  = "+emp_id+"";
				 System.out.println(sql1);
				 ps2=con.prepareStatement(sql1);
				 ps2.executeUpdate();
				 
				 ps2=null;
				 sql1="";
				 sql1="SELECT MAX(NO_OF_DAYS) AS ndays, " +
				 "  REP_PERD_BREAKUP_SLNO " +
				 "FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
				 "WHERE employee_id       ="+emp_id+" " +
				 "AND salary_year         ="+syear+"  " +
				 "AND salary_month        ="+smonth+" " +
				 "AND associated_bill_type='REG' " +
				 "GROUP BY REP_PERD_BREAKUP_SLNO";
				 System.out.println(sql1);
				 ps2=con.prepareStatement(sql1);
				 rs=ps2.executeQuery();
				 if(rs.next())
				 {
					 ps=null;
					 String sql4="UPDATE HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
					 "SET REP_PERD_BREAKUP_SLNO="+rs.getInt("REP_PERD_BREAKUP_SLNO")+", " +
					 "  NO_OF_DAYS_NO_PAY      =0 " +
					 "WHERE employee_id       ="+emp_id+" " +
					 "AND salary_year         ="+syear+"  " +
					 "AND salary_month        ="+smonth+" " +
					 "AND REP_PERD_BREAKUP_SLNO= " +
					 "  (SELECT MAX(REP_PERD_BREAKUP_SLNO) " +
					 "  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
					 "WHERE employee_id       ="+emp_id+" " +
					 "AND salary_year         ="+syear+"  " +
					 "AND salary_month        ="+smonth+" " +
					 "  )";
					 
					 System.out.println(sql4);
					 ps=con.prepareStatement(sql4);
					 ps.executeUpdate();
					 
					 
				 }
				 
				 
				 
				 }
				 catch(Exception e)
				 {
					 System.out.println("ERROR : "+e);
				 }
				 
				 
				 
				 
				 
				 
				 
				 
				 
				 
				 
				 
				 
			}
			else if (command.equalsIgnoreCase("check")) {
				System.out.println("inside check");
				xml="";
				xml=xml+"<response><command>Check</command>";
				try {
					int emp_id=Integer.parseInt(request.getParameter("emp_id"));
					int syear=Integer.parseInt(request.getParameter("syear"));
					int smonth=Integer.parseInt(request.getParameter("smonth"));
					int breakup=Integer.parseInt(request.getParameter("breakup"));
				
					String sql = "SELECT EMPLOYEE_ID, " +
					"  SALARY_YEAR, " +
					"  SALARY_MONTH, " +
					"  REP_PERD_BREAKUP_SLNO, " +
					"  NO_OF_DAYS_PRESENT, " +
					"  NO_OF_DAYS_HALF_PAY, " +
					"  NO_OF_DAYS_NO_PAY, " +
					"  NO_OF_DAYS_SUSPENSION_50, " +
					"  NO_OF_DAYS_SUSPENSION_75, " +
					"  UPDATED_BY_USER_ID, " +
					"  UPDATED_DATE, " +
					"  PROCESS_FLOW_ID, " +
					"  REMARKS, " +
					"  PAY_PROCESS_ID, " +
					"  NOSALARY_REASON_ID, " +
					"  to_char(PRESENT_DAY_FROM,'dd/mm/yyyy') as PRESENT_DAY_FROM , " +
					"  to_char(PRESENT_DAY_TO,'dd/mm/yyyy') as PRESENT_DAY_TO, " +
					"  to_char(HALF_PAY_FROM,'dd/mm/yyyy') as HALF_PAY_FROM, " +
					"  to_char(HALF_PAY_TO,'dd/mm/yyyy') as HALF_PAY_TO, " +
					"  to_char(NO_PAY_FROM,'dd/mm/yyyy') as NO_PAY_FROM, " +
					"  to_char(NO_PAY_TO,'dd/mm/yyyy') as NO_PAY_TO, " +
					"  to_char(SUS_PAY_50_FROM,'dd/mm/yyyy') as SUS_PAY_50_FROM, " +
					"  to_char(SUS_PAY_50_TO,'dd/mm/yyyy') as SUS_PAY_50_TO, " +
					"  to_char(SUS_PAY_75_FROM,'dd/mm/yyyy') as SUS_PAY_75_FROM, " +
					"  to_char(SUS_PAY_75_TO,'dd/mm/yyyy') as SUS_PAY_75_TO, " +
					"  NO_OF_DAYS_LOSS_OF_PAY, " +
					"  to_char(LOSS_OF_PAY_FROM,'dd/mm/yyyy') as LOSS_OF_PAY_FROM, " +
					"  to_char(LOSS_OF_PAY_TO,'dd/mm/yyyy') as LOSS_OF_PAY_TO, " +
					"  NO_OF_LEAVE_FULL_PAY, " +
					"  to_char(LEAVE_FULL_PAY_FROM,'dd/mm/yyyy') as LEAVE_FULL_PAY_FROM, " +
					"  to_char(LEAVE_FULL_PAY_TO,'dd/mm/yyyy') as LEAVE_FULL_PAY_TO " +
					"FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
					"WHERE EMPLOYEE_ID='"+emp_id+"' " +
					"AND SALARY_YEAR  ='"+syear+"' " +
					"AND SALARY_MONTH ='"+smonth+"'";
					System.out.println(sql);
					
					Statement st = con.createStatement();
					
					rs = st.executeQuery(sql);
					int count=0;
				
					while (rs.next()) {
						xml = xml+"<flag>success</flag>" ;
						xml = xml+"<breakupslno>"+rs.getInt("REP_PERD_BREAKUP_SLNO")+"</breakupslno>";
						xml = xml+"<nosalid>"+rs.getInt("NOSALARY_REASON_ID")+"</nosalid>";
						xml=xml+"<ndaysfullpay>"+rs.getInt("NO_OF_DAYS_PRESENT")+"</ndaysfullpay>";
						xml=xml+"<ndayshalfpay>"+rs.getInt("NO_OF_DAYS_HALF_PAY")+"</ndayshalfpay>";
						xml=xml+"<ndaysnopay>"+rs.getInt("NO_OF_DAYS_NO_PAY")+"</ndaysnopay>";
						xml=xml+"<ndayssus50>"+rs.getInt("NO_OF_DAYS_SUSPENSION_50")+"</ndayssus50>";
						xml=xml+"<ndayssus75>"+rs.getInt("NO_OF_DAYS_SUSPENSION_75")+"</ndayssus75>";
						xml=xml+"<ndayslosspay>"+rs.getInt("NO_OF_DAYS_LOSS_OF_PAY")+"</ndayslosspay>";
						xml=xml+"<ndayspresent>"+rs.getInt("NO_OF_LEAVE_FULL_PAY")+"</ndayspresent>";
					    xml=xml+"<fdatefullpay>"+rs.getString("PRESENT_DAY_FROM")+"</fdatefullpay>";
						xml=xml+"<tdatefullpay>"+rs.getString("PRESENT_DAY_TO")+"</tdatefullpay>";
						xml=xml+"<fdatehalfpay>"+rs.getString("HALF_PAY_FROM")+"</fdatehalfpay>";
						xml=xml+"<tdatehalfpay>"+rs.getString("HALF_PAY_TO")+"</tdatehalfpay>";
						xml=xml+"<fdatenopay>"+rs.getString("NO_PAY_FROM")+"</fdatenopay>";
						xml=xml+"<tdatenopay>"+rs.getString("NO_PAY_TO")+"</tdatenopay>";
						xml=xml+"<fdatesus50>"+rs.getString("SUS_PAY_50_FROM")+"</fdatesus50>";
						xml=xml+"<tdatesus50>"+rs.getString("SUS_PAY_50_TO")+"</tdatesus50>";
						xml=xml+"<fdatesus75>"+rs.getString("SUS_PAY_75_FROM")+"</fdatesus75>";
						xml=xml+"<tdatesus75>"+rs.getString("SUS_PAY_75_TO")+"</tdatesus75>";
						xml=xml+"<fdatelosspay>"+rs.getString("LOSS_OF_PAY_FROM")+"</fdatelosspay>";
						xml=xml+"<tdatelosspay>"+rs.getString("LOSS_OF_PAY_TO")+"</tdatelosspay>";
						xml=xml+"<fdatepresent>"+rs.getString("LEAVE_FULL_PAY_FROM")+"</fdatepresent>";
						xml=xml+"<tdatepresent>"+rs.getString("LEAVE_FULL_PAY_TO")+"</tdatepresent><count>"+count+"</count>";
					
	
						count++;
					} 
					
				} catch (Exception e) {
					xml = xml+"<flag>failure</flag>";
					e.printStackTrace();
				}
				xml=xml+"</response>";
			} 
			else if (command.equalsIgnoreCase("Update")) {
				xml="";
				xml = "<response><command>Updation</command>";
				System.out.println("under addition");
			
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				//int totaldays=Integer.parseInt(request.getParameter("totaldays"));
				
				breakupslno=request.getParameterValues("breakupslno");
				ndayspresent=request.getParameterValues("ndayspresent");
				ndaysfullpay=request.getParameterValues("ndaysfullpay");
				ndayshalfpay=request.getParameterValues("ndayshalfpay");
				ndaysnopay=request.getParameterValues("ndaysnopay");
				ndayslosspay=request.getParameterValues("ndayslosspay");
				ndayssus50=request.getParameterValues("ndayssus50");
				ndayssus75=request.getParameterValues("ndayssus75");
				fdatepresent=request.getParameterValues("fdatepresent");
				fdatefullpay=request.getParameterValues("fdatefullpay");
				fdatehalfpay=request.getParameterValues("fdatehalfpay");
				fdatenopay=request.getParameterValues("fdatenopay");
				fdatelosspay=request.getParameterValues("fdatelosspay");
				fdatesus50=request.getParameterValues("fdatesus50");
				fdatesus75=request.getParameterValues("fdatesus75");
				tdatepresent=request.getParameterValues("tdatepresent");
				tdatefullpay=request.getParameterValues("tdatefullpay");
				tdatehalfpay=request.getParameterValues("tdatehalfpay");
				tdatenopay=request.getParameterValues("tdatenopay");
				tdatelosspay=request.getParameterValues("tdatelosspay");
				tdatesus50=request.getParameterValues("tdatesus50");
				tdatesus75=request.getParameterValues("tdatesus75");
				periodtotdays=request.getParameterValues("periodtotdays");
				nosal_reasonid=request.getParameterValues("nosal_reasonid");

				int breakuplength=breakupslno.length;
				int fulpay=0;
				String fulfromdate="";
				String fultodate="";
				for(int m=0;m<breakuplength;m++){
					try{
					System.out.println("m value:"+m);
					
					
					fulpay=Integer.parseInt(ndayspresent[m])+Integer.parseInt(ndaysfullpay[m]);
					String val [];
					val=fdatepresent[m].split("/");
					String val1 [];
					val1=fdatefullpay[m].split("/");
					if(Integer.parseInt(val[0])<Integer.parseInt(val1[0]))
						fulfromdate=fdatepresent[m];
					else
						fulfromdate=fdatefullpay[m];
					val=null;
					val1=null;
					val=tdatepresent[m].split("/");
					val1=tdatefullpay[m].split("/");
					if(Integer.parseInt(val[0])>Integer.parseInt(val1[0]))
						fultodate=tdatepresent[m];
					else
						fultodate=tdatefullpay[m];
					
					String sql1="select count(*) as cnt from HRM_PAY_REP_PERD_ATTEN_BREAKUP WHERE EMPLOYEE_ID = ? AND SALARY_YEAR = ? AND SALARY_MONTH = ?	AND REP_PERD_BREAKUP_SLNO  = ?";
						
					ps=con.prepareStatement(sql1);
					ps.setInt(1, emp_id);										
					ps.setInt(2, syear);										
					ps.setInt(3, smonth);										
					ps.setInt(4, Integer.parseInt(breakupslno[m]));		
					rs=ps.executeQuery();
					if(rs.next())
					{
					
						if(rs.getInt("cnt")>0)
						{
					String sql="UPDATE HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
					"SET NO_OF_DAYS_FULL_PAY    = ?, " +
					"  NO_OF_DAYS_HALF_PAY      = ?, " +
					"  NO_OF_DAYS_NO_PAY        = ?, " +
					"  NO_OF_DAYS_SUSPENSION_50 = ?, " +
					"  NO_OF_DAYS_SUSPENSION_75 = ?, " +
					"  UPDATED_BY_USER_ID       = ?, " +
					"  UPDATED_DATE             = ?, " +
					"  PROCESS_FLOW_ID          = ?, " +
					"  REMARKS                  = ?, " +
					"  NOSALARY_REASON_ID       = ?, " +
					"  FULL_PAY_FROM            = to_date(?, 'dd/mm/yyyy') , " +
					"  FULL_PAY_TO              = to_date(?, 'dd/mm/yyyy'), " +
					"  HALF_PAY_FROM            = to_date(?, 'dd/mm/yyyy'), " +
					"  HALF_PAY_TO              = to_date(?, 'dd/mm/yyyy'), " +
					"  NO_PAY_FROM              = to_date(?, 'dd/mm/yyyy'), " +
					"  NO_PAY_TO                = to_date(?, 'dd/mm/yyyy'), " +
					"  SUS_PAY_50_FROM          = to_date(?, 'dd/mm/yyyy'), " +
					"  SUS_PAY_50_TO            = to_date(?, 'dd/mm/yyyy'), " +
					"  SUS_PAY_75_FROM          = to_date(?, 'dd/mm/yyyy'), " +
					"  SUS_PAY_75_TO            = to_date(?, 'dd/mm/yyyy'), " +
					"  NO_OF_DAYS_LOSS_OF_PAY   = ?, " +
					"  LOSS_OF_PAY_FROM         = to_date(?, 'dd/mm/yyyy'), " +
					"  LOSS_OF_PAY_TO           = to_date(?, 'dd/mm/yyyy'), " +
					"  NO_OF_LEAVE_FULL_PAY     = ?, " +
					"  LEAVE_FULL_PAY_FROM      = to_date(?, 'dd/mm/yyyy'), " +
					"  LEAVE_FULL_PAY_TO        = to_date(?, 'dd/mm/yyyy'), " +
					"  NO_OF_DAYS_PRESENT     = ?, " +
					"  PRESENT_DAY_FROM      = to_date(?, 'dd/mm/yyyy'), " +
					"  PRESENT_DAY_TO        = to_date(?, 'dd/mm/yyyy') " +
					
					"WHERE EMPLOYEE_ID          = ? " +
					"AND SALARY_YEAR            = ? " +
					"AND SALARY_MONTH           = ? " +
					"AND REP_PERD_BREAKUP_SLNO  = ?";
					System.out.println("sql "+sql);
					
					  ps1 = con.prepareStatement(sql);  
	                   
					  
					  									
						ps1.setInt(1, fulpay);										
						ps1.setInt(2, Integer.parseInt(ndayshalfpay[m]));										
						ps1.setInt(3, Integer.parseInt(ndaysnopay[m]));									
						ps1.setInt(4, Integer.parseInt(ndayssus50[m]));										
						ps1.setInt(5, Integer.parseInt(ndayssus75[m]));	
						ps1.setString(6,updatedby);							
						ps1.setTimestamp(7, ts);
						ps1.setString(8, "CR");
						ps1.setString(9, "");
						
						ps1.setInt(10, Integer.parseInt(nosal_reasonid[m]));
						
						ps1.setString(11, fulfromdate);
						
						ps1.setString(12, fultodate);
						
						ps1.setString(13, fdatehalfpay[m]);
						
						ps1.setString(14, tdatehalfpay[m]);
						
						ps1.setString(15, fdatenopay[m]);
						
						ps1.setString(16, tdatenopay[m]);
						
						ps1.setString(17, fdatesus50[m]);
						
						ps1.setString(18, tdatesus50[m]);
						
						ps1.setString(19, fdatesus75[m]);
						
						ps1.setString(20, tdatesus75[m]);
						
						ps1.setInt(21, Integer.parseInt(ndayslosspay[m]));
						
						ps1.setString(22, fdatelosspay[m]);
						
						ps1.setString(23, tdatelosspay[m]);
						
						ps1.setInt(24, Integer.parseInt(ndaysfullpay[m]));
						
						ps1.setString(25, fdatefullpay[m]);
						
						ps1.setString(26, tdatefullpay[m]);
			//new code--
						ps1.setInt(27, Integer.parseInt(ndayspresent[m]));					
						ps1.setString(28, fdatepresent[m]);						
						ps1.setString(29, tdatepresent[m]);
						ps1.setInt(30, emp_id);	
						ps1.setInt(31, syear);	
						ps1.setInt(32, smonth);
						ps1.setInt(33, Integer.parseInt(breakupslno[m]));	
						
			//old code--
						
						/*
//						ps1.setInt(27, emp_id);										
//						ps1.setInt(28, syear);										
//						ps1.setInt(29, smonth);										
//						ps1.setInt(30, Integer.parseInt(breakupslno[m]));	
//						ps1.setInt(31, Integer.parseInt(ndayspresent[m]));
						
//--						ps1.setString(32, fdatepresent[m]);
//						ps1.setInt(32,Integer.parseInt(fdatepresent[m]));
//	--					ps1.setString(33, tdatepresent[m]);
//						ps1.setInt(33,Integer.parseInt(tdatepresent[m]));
 * 
 * commented by sheron[29/09/2023]*/
						
 
						rs4=ps1.executeUpdate();	
						}
						else
						{
							try
							{

								ps=null;
						
								ps=con.prepareStatement("INSERT " +
										"INTO HRM_PAY_REP_PERD_ATTEN_BREAKUP " +
										"  ( " +
										"    EMPLOYEE_ID, " +
										"    SALARY_YEAR, " +
										"    SALARY_MONTH, " +
										"    REP_PERD_BREAKUP_SLNO, " +
										"    NO_OF_DAYS_FULL_PAY, " +
										"    NO_OF_DAYS_HALF_PAY, " +
										"    NO_OF_DAYS_NO_PAY, " +
										"    NO_OF_DAYS_SUSPENSION_50, " +
										"    NO_OF_DAYS_SUSPENSION_75, " +
										"    UPDATED_BY_USER_ID, " +
										"    UPDATED_DATE, " +
										"    PROCESS_FLOW_ID, " +
										"    REMARKS, " +							
										"    NOSALARY_REASON_ID, " +
										"    FULL_PAY_FROM, " +
										"    FULL_PAY_TO, " +
										"    HALF_PAY_FROM, " +
										"    HALF_PAY_TO, " +
										"    NO_PAY_FROM, " +
										"    NO_PAY_TO, " +
										"    SUS_PAY_50_FROM, " +
										"    SUS_PAY_50_TO, " +
										"    SUS_PAY_75_FROM, " +
										"    SUS_PAY_75_TO, " +
										"    NO_OF_DAYS_LOSS_OF_PAY, " +
										"    LOSS_OF_PAY_FROM, " +
										"    LOSS_OF_PAY_TO, " +
										"    NO_OF_LEAVE_FULL_PAY, " +
										"    LEAVE_FULL_PAY_FROM, " +
										"    LEAVE_FULL_PAY_TO," +
										" 	 NO_OF_DAYS_PRESENT, " +
										"	 PRESENT_DAY_FROM," +
										"	 PRESENT_DAY_TO " +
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
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    ?, " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    ?, " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    ?, " +
										"    to_date(?,'dd/mm/yyyy'), " +
										"    to_date(?,'dd/mm/yyyy') " +
										"  )"
			);
													
													ps.setInt(1, emp_id);										
													ps.setInt(2, syear);										
													ps.setInt(3, smonth);										
													ps.setInt(4, Integer.parseInt(breakupslno[m]));										
													ps.setInt(5, fulpay);										
													ps.setInt(6, Integer.parseInt(ndayshalfpay[m]));										
													ps.setInt(7, Integer.parseInt(ndaysnopay[m]));									
													ps.setInt(8, Integer.parseInt(ndayssus50[m]));										
													ps.setInt(9, Integer.parseInt(ndayssus75[m]));	
													ps.setString(10,updatedby);							
													ps.setTimestamp(11, ts);
													ps.setString(12, "CR");
													ps.setString(13, "");
													
													ps.setInt(14, Integer.parseInt(nosal_reasonid[m]));
													
													ps.setString(15, fulfromdate);
													
													ps.setString(16, fultodate);
													
													ps.setString(17, fdatehalfpay[m]);
													
													ps.setString(18, tdatehalfpay[m]);
													
													ps.setString(19, fdatenopay[m]);
													
													ps.setString(20, tdatenopay[m]);
													
													ps.setString(21, fdatesus50[m]);
													
													ps.setString(22, tdatesus50[m]);
													
													ps.setString(23, fdatesus75[m]);
													
													ps.setString(24, tdatesus75[m]);
													
													ps.setInt(25, Integer.parseInt(ndayslosspay[m]));
													
													ps.setString(26, fdatelosspay[m]);
													
													ps.setString(27, tdatelosspay[m]);
													
													ps.setInt(28, Integer.parseInt(ndaysfullpay[m]));
													
													ps.setString(29, fdatefullpay[m]);
													
													ps.setString(30, tdatefullpay[m]);
													ps.setInt(31, Integer.parseInt(ndayspresent[m]));		
													ps.setString(32, fdatepresent[m]);
													
													ps.setString(33, tdatepresent[m]);
													
													 cnt=ps.executeUpdate();
												 if(cnt>0)
														xml=xml+"<flag>success</flag>";
												else
														xml=xml+"<flag>failure</flag>";
												 
							
							}
							catch(Exception e)
							{
								
							}
						}
					}
					
						xml=xml+"<flag>success</flag>";
				
				
				}
			     catch(Exception e)
			     {
			    	 System.out.println("exception "+e);
			    	 xml=xml+"<flag>failure</flag>";
			     }
				}
			     xml=xml+"</response>";

			}
			else if(command.equalsIgnoreCase("Delete"))
			{
				System.out.println("inside delete");
				xml="";
				xml = "<response><command>Delete</command>";
				try
				{
				sales_year=Integer.parseInt(request.getParameter("syear"));
				System.out.println("sales year"+sales_year);
				sales_month=Integer.parseInt(request.getParameter("smonth"));
				employee_id=Integer.parseInt(request.getParameter("emp_id"));
				breakupno=Integer.parseInt(request.getParameter("breakup"));
				System.out.println("Breakup no "+breakupno);
				String sql="DELETE  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP WHERE EMPLOYEE_ID="+employee_id+" AND SALARY_YEAR="+sales_year+" AND SALARY_MONTH="+sales_month;

				
				Statement stmt = con.createStatement();    
				
//				 result = stmt.executeQuery(sql);
				int result1 = stmt.executeUpdate(sql);
				 xml=xml+"<flag>success</flag>";
				 
				 
				}
				catch(Exception e)
				{
					 System.out.println("exception "+e);
			    	 xml=xml+"<flag>failure</flag>";
				}
				 xml=xml+"</response>";
			}
			
			else if(command.equalsIgnoreCase("Updat"))
			{
				xml="";
				xml = "<response><command>Update</command>";
			     try
			     {
			    	    sales_year=Integer.parseInt(request.getParameter("sales_year"));
						sales_month=Integer.parseInt(request.getParameter("sales_month"));
						employee_id=Integer.parseInt(request.getParameter("employee_id"));
						breakupno=Integer.parseInt(request.getParameter("breakupno"));
						from_date=request.getParameter("from_date");
						to_date=request.getParameter("to_date");
					
						no_days_with_pay=Integer.parseInt(request.getParameter("no_days_with_pay"));
						no_days_half_pay=Integer.parseInt(request.getParameter("no_days_half_pay"));
						no_days_without_pay=Integer.parseInt(request.getParameter("no_days_without_pay"));
						suspenision_days_five=Integer.parseInt(request.getParameter("suspenision_days_five"));
						suspension_days_seven=Integer.parseInt(request.getParameter("suspension_days_seven"));
						reason_id=Integer.parseInt(request.getParameter("reason_id"));
						
						total_days=Integer.parseInt(request.getParameter("no_of_days"));
						remark=request.getParameter("remark");
						System.out.println("remarks "+remark);
						
						 no_days_from=request.getParameter("no_days_from");
						 no_days_to=request.getParameter("no_days_to");
						
						 no_days_half_from=request.getParameter("no_days_half_from");
						 no_days_half_to=request.getParameter("no_days_half_to");
						 
						 no_days_without_from=request.getParameter("no_days_without_from");
						 no_days_without_to=request.getParameter("no_days_without_to");
						 
						 no_days_five_from=request.getParameter("no_days_five_from");
						 no_days_five_to=request.getParameter("no_days_five_to");
						 
						 no_days_seven_from=request.getParameter("no_days_seven_from");
						 no_days_seven_to=request.getParameter("no_days_seven_to");

			
				String sql="UPDATE HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
				+"SET NO_OF_DAYS_FULL_PAY    = ?, " 
				+"  NO_OF_DAYS_HALF_PAY      = ?, " 
				+"  NO_OF_DAYS_NO_PAY        = ?, " 
				+"  NO_OF_DAYS_SUSPENSION_50 = ?, " 
				+"  NO_OF_DAYS_SUSPENSION_75 = ?, " 
				+"  UPDATED_BY_USER_ID       = ?, " 
				+"  UPDATED_DATE             = ?, " 
				+"  PROCESS_FLOW_ID          = ?, " 
				+"  REMARKS                  = ?, " 
				+"  NOSALARY_REASON_ID       = ?, "
				+"  FULL_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
				+"  FULL_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
				+"  HALF_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
				+"  HALF_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
				+"  NO_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
				+"  NO_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
				+"  SUS_PAY_50_FROM       =  to_date( ?,'dd/mm/yyyy'), "
				+"  SUS_PAY_50_TO       =  to_date( ?,'dd/mm/yyyy'), "
				+"  SUS_PAY_75_FROM       =  to_date( ?,'dd/mm/yyyy'), "
				+"  SUS_PAY_75_TO       =  to_date( ?,'dd/mm/yyyy') "
				+"  WHERE EMPLOYEE_ID          = ? " 
				+"  AND SALARY_YEAR            = ? " 
				+"  AND SALARY_MONTH           = ? " 
				+"  AND REP_PERD_BREAKUP_SLNO  = ? ";
				
				System.out.println("sql "+sql);
				  PreparedStatement st = con.prepareStatement(sql);  
                   
				    
					st.setInt(1, no_days_with_pay);
					st.setInt(2, no_days_half_pay);
					st.setInt(3, no_days_without_pay);
					st.setInt(4,suspenision_days_five);
					st.setInt(5,suspension_days_seven);
					st.setString(6,updatedby);
					st.setTimestamp(7, ts);
					st.setString(8,"MD");
					st.setString(9,remark);
					st.setInt(10,reason_id);
					st.setString(11,no_days_from);
					st.setString(12,no_days_to);
					st.setString(13,no_days_half_from);
					st.setString(14,no_days_half_to);
					st.setString(15,no_days_without_from);
					st.setString(16,no_days_without_to);
					st.setString(17,no_days_five_from);
					st.setString(18,no_days_five_to);
					st.setString(19,no_days_seven_from);
					st.setString(20,no_days_seven_to);
					st.setInt(21,employee_id);
					st.setInt(22,sales_year);
					st.setInt(23,sales_month);
					st.setInt(24, breakupno);
					
					rs=st.executeQuery();		
					
					 xml=xml+"<flag>success</flag>";
					
					
			     }
			     catch(Exception e)
			     {
			    	 System.out.println("exception "+e);
			    	 xml=xml+"<flag>failure</flag>";
			     }
			     xml=xml+"</response>";
			}
			else if(command.equalsIgnoreCase("Validate"))
			{
				xml="";

				xml = "<response><command>Validate</command>";
			     try
			     {
			    	    sales_year=Integer.parseInt(request.getParameter("sales_year"));
						sales_month=Integer.parseInt(request.getParameter("sales_month"));
						employee_id=Integer.parseInt(request.getParameter("employee_id"));
						breakupno=Integer.parseInt(request.getParameter("breakupno"));
						from_date=request.getParameter("from_date");
						to_date=request.getParameter("to_date");
						reason_id=Integer.parseInt(request.getParameter("reason_id"));
						
						no_days_with_pay=Integer.parseInt(request.getParameter("no_days_with_pay"));
						no_days_half_pay=Integer.parseInt(request.getParameter("no_days_half_pay"));
						no_days_without_pay=Integer.parseInt(request.getParameter("no_days_without_pay"));
						suspenision_days_five=Integer.parseInt(request.getParameter("suspenision_days_five"));
						suspension_days_seven=Integer.parseInt(request.getParameter("suspension_days_seven"));
						
						total_days=Integer.parseInt(request.getParameter("no_of_days"));
						remark=request.getParameter("remark");
						System.out.println("remarks "+remark);
						

						 no_days_from=request.getParameter("no_days_from");
						 no_days_to=request.getParameter("no_days_to");
						
						 no_days_half_from=request.getParameter("no_days_half_from");
						 no_days_half_to=request.getParameter("no_days_half_to");
						 
						 no_days_without_from=request.getParameter("no_days_without_from");
						 no_days_without_to=request.getParameter("no_days_without_to");
						 
						 no_days_five_from=request.getParameter("no_days_five_from");
						 no_days_five_to=request.getParameter("no_days_five_to");
						 
						 no_days_seven_from=request.getParameter("no_days_seven_from");
						 no_days_seven_to=request.getParameter("no_days_seven_to");

						String sql="UPDATE HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
						+"SET NO_OF_DAYS_FULL_PAY    = ?, " 
						+"  NO_OF_DAYS_HALF_PAY      = ?, " 
						+"  NO_OF_DAYS_NO_PAY        = ?, " 
						+"  NO_OF_DAYS_SUSPENSION_50 = ?, " 
						+"  NO_OF_DAYS_SUSPENSION_75 = ?, " 
						+"  UPDATED_BY_USER_ID       = ?, " 
						+"  UPDATED_DATE             = ?, " 
						+"  PROCESS_FLOW_ID          = ?, " 
						+"  REMARKS                  = ?, " 
						+"  NOSALARY_REASON_ID       = ?, "
						+"  FULL_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
						+"  FULL_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
						+"  HALF_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
						+"  HALF_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
						+"  NO_PAY_FROM       =  to_date( ?,'dd/mm/yyyy'), "
						+"  NO_PAY_TO       =  to_date( ?,'dd/mm/yyyy'), "
						+"  SUS_PAY_50_FROM       =  to_date( ?,'dd/mm/yyyy'), "
						+"  SUS_PAY_50_TO       =  to_date( ?,'dd/mm/yyyy'), "
						+"  SUS_PAY_75_FROM       =  to_date( ?,'dd/mm/yyyy'), "
						+"  SUS_PAY_75_TO       =  to_date( ?,'dd/mm/yyyy') "
						+" WHERE EMPLOYEE_ID          = ? " 
						+" AND SALARY_YEAR            = ? " 
						+" AND SALARY_MONTH           = ? " 
						+" AND REP_PERD_BREAKUP_SLNO  = ? ";
						
						System.out.println("sql 2344 "+sql);
						  PreparedStatement st = con.prepareStatement(sql);  
		                   
						    
							st.setInt(1, no_days_with_pay);
							st.setInt(2, no_days_half_pay);
							st.setInt(3, no_days_without_pay);
							st.setInt(4,suspenision_days_five);
							st.setInt(5,suspension_days_seven);
							st.setString(6,updatedby);
							st.setTimestamp(7, ts);
							st.setString(8,"FR");
							st.setString(9,remark);
							st.setInt(10,reason_id);
							st.setString(11,no_days_from);
							st.setString(12,no_days_to);
							st.setString(13,no_days_half_from);
							st.setString(14,no_days_half_to);
							st.setString(15,no_days_without_from);
							st.setString(16,no_days_without_to);
							st.setString(17,no_days_five_from);
							st.setString(18,no_days_five_to);
							st.setString(19,no_days_seven_from);
							st.setString(20,no_days_seven_to);
							st.setInt(21,employee_id);
							st.setInt(22,sales_year);
							st.setInt(23,sales_month);
							st.setInt(24, breakupno);
							
							rs=st.executeQuery();		
							
							 xml=xml+"<flag>success</flag>";
					System.out.println("validate finish");
			     }
			     catch(Exception e)
			     {
			    	 System.out.println("exception "+e);
			    	 xml=xml+"<flag>failure</flag>";
			     }
			     xml=xml+"</response>";
			
			}
		
			
			
			else if(command.equalsIgnoreCase("Details"))
			{
				
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>Details</command>";
				try
				{
				
				
				System.out.println("test5");
				sales_year=Integer.parseInt(request.getParameter("salary_year"));
				sales_month=Integer.parseInt(request.getParameter("salary_month"));
				employee_id=Integer.parseInt(request.getParameter("emp_id"));
				System.out.println("sales_year"+sales_year+"sales_month"+sales_month+"employee_id"+employee_id);
				
				
				String sql="SELECT REP_PERD_BREAKUP_SLNO,to_char(FROM_DATE,'dd/MM/YYYY')as FROM_DATE,to_char(TO_DATE,'dd/MM/YYYY')as TO_DATE, " 
				+"  IS_TRANSIT_PERIOD " 
				+"FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"WHERE REP_PERD_BREAKUP_SLNO NOT IN " 
				+"  (SELECT REP_PERD_BREAKUP_SLNO " 
				+"  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
				+"  WHERE SALARY_YEAR= "+sales_year 
				+"  AND SALARY_MONTH =" +sales_month
				+"  AND EMPLOYEE_ID  = " +employee_id
				+"  ) " 
				+"AND SALARY_YEAR=" +sales_year
				+"AND SALARY_MONTH= " +sales_month
				+"AND EMPLOYEE_ID ="+employee_id;
				System.out.println("query"+sql);
				Statement stmt = con.createStatement();    
				result =null;
				 result = stmt.executeQuery(sql);
				
				while(result.next()) {
					
					    xml+="<count>";
					   xml+="<breakupno>"+result.getInt("REP_PERD_BREAKUP_SLNO")+"</breakupno>"
					   +"<from_date>"+result.getString("FROM_DATE")+"</from_date><to_date>"+result.getString("TO_DATE")+"</to_date>"
					   +"<transit>"+result.getString("IS_TRANSIT_PERIOD")+"</transit>";
					   xml+="</count>";			   
				}
				
			
				xml+="<status>success</status>";
				
				result.close();
				stmt.close();
				}
				catch(Exception e)
				{
					System.out.println("exception"+e);
					xml+="<status>failure</status>";
				}
				
				xml+="</response>";
				
			}
			
			else if(command.equalsIgnoreCase("Grid"))
			{
				
				xml="";
				xml+="<response><command>GridDetails</command>";
				try
				{
					sales_year=Integer.parseInt(request.getParameter("salary_year"));
					sales_month=Integer.parseInt(request.getParameter("salary_month"));
					employee_id=Integer.parseInt(request.getParameter("emp_id"));
					System.out.println("sales_year"+sales_year+"sales_month"+sales_month+"employee_id"+employee_id);
					
					
				String sql2="SELECT att.REP_PERD_BREAKUP_SLNO AS REP_PERD_BREAKUP_SLNO , " 
				+"  NO_OF_DAYS_FULL_PAY, " 
				+"  NO_OF_DAYS_HALF_PAY, " 
				+"  NO_OF_DAYS_NO_PAY, " 
				+"  NO_OF_DAYS_SUSPENSION_50, " 
				+"  NO_OF_DAYS_SUSPENSION_75, " 
				+"  PROCESS_FLOW_ID , " 
				+" to_char(FROM_DATE,'dd/MM/YYYY')as FROM_DATE, " 
				+"  to_char(TO_DATE,'dd/MM/YYYY')as TO_DATE, " 
				+"  NO_OF_DAYS " 
				+"FROM " 
				+"  (SELECT REP_PERD_BREAKUP_SLNO, " 
				+"    NO_OF_DAYS_FULL_PAY, " 
				+"    NO_OF_DAYS_HALF_PAY, " 
				+"    NO_OF_DAYS_NO_PAY, " 
				+"    NO_OF_DAYS_SUSPENSION_50, " 
				+"    NO_OF_DAYS_SUSPENSION_75, " 
				+"    PROCESS_FLOW_ID " 
				+"  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
				+"  WHERE EMPLOYEE_ID= "+employee_id 
				+"  AND SALARY_YEAR  =  "+sales_year 
				+"  AND SALARY_MONTH = "+sales_month 
				+"  )att " 
				+"JOIN " 
				+"  (SELECT EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    FROM_DATE, " 
				+"    TO_DATE, " 
				+"    NO_OF_DAYS " 
				+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  WHERE EMPLOYEE_ID= "+employee_id 
				+"  AND SALARY_YEAR  =  "+sales_year 
				+"  AND SALARY_MONTH = "+sales_month 
				+"  )BREAK " 
				+"ON att.REP_PERD_BREAKUP_SLNO=break. REP_PERD_BREAKUP_SLNO";
					System.out.println("query"+sql2);
					Statement stm=con.createStatement();
					res=null;
					res=stm.executeQuery(sql2);
					while(res.next())
					{
						xml+="<grid>";
						xml+="<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
						xml+="<NO_OF_DAYS_FULL_PAY>"+res.getInt("NO_OF_DAYS_FULL_PAY")+"</NO_OF_DAYS_FULL_PAY>";
						xml+="<NO_OF_DAYS_HALF_PAY>"+res.getInt("NO_OF_DAYS_HALF_PAY")+"</NO_OF_DAYS_HALF_PAY>";
						xml+="<NO_OF_DAYS_NO_PAY>"+res.getInt("NO_OF_DAYS_NO_PAY")+"</NO_OF_DAYS_NO_PAY>";
						xml+="<NO_OF_DAYS_SUSPENSION_50>"+res.getInt("NO_OF_DAYS_SUSPENSION_50")+"</NO_OF_DAYS_SUSPENSION_50>";
						xml+="<NO_OF_DAYS_SUSPENSION_75>"+res.getInt("NO_OF_DAYS_SUSPENSION_75")+"</NO_OF_DAYS_SUSPENSION_75>";
						xml+="<FROM_DATE>"+res.getString("FROM_DATE")+"</FROM_DATE>";
						xml+="<NO_OF_DAYS>"+res.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
						
						xml+="<TO_DATE>"+res.getString("TO_DATE")+"</TO_DATE>";
						
						xml+="<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
						xml+="</grid>";
						
					}
					xml+="<status>success</status>";
				}
				catch(Exception e)
				{
					System.out.println(e);
					xml+="<status>failure</status>";
				}
				xml+="</response>";
			}
			else if(command.equalsIgnoreCase("edit"))
			{

				
				xml="";
				xml+="<response><command>Edit</command>";
				try
				{
					  breakupno=Integer.parseInt(request.getParameter("REP_PERD_BREAKUP_SLNO"));
					 System.out.println("break "+breakupno);
					sales_year=Integer.parseInt(request.getParameter("sales_year"));
					sales_month=Integer.parseInt(request.getParameter("sales_month"));
					employee_id=Integer.parseInt(request.getParameter("employee_id"));
					System.out.println("sales_year"+sales_year+"sales_month"+sales_month+"employee_id"+employee_id);
					
					
				String sql2="SELECT ATTEN.EMPLOYEE_ID      AS EMPLOYEE_ID, " 
				+"  ATTEN.SALARY_YEAR           AS SALARY_YEAR, " 
				+"  ATTEN.SALARY_MONTH          AS SALARY_MONTH , " 
				+"  ATTEN.REP_PERD_BREAKUP_SLNO AS REP_PERD_BREAKUP_SLNO, " 
				+"  NO_OF_DAYS_FULL_PAY, " 
				+"  NO_OF_DAYS_HALF_PAY, " 
				+"  NO_OF_DAYS_NO_PAY, " 
				+"  NO_OF_DAYS_SUSPENSION_50, " 
				+"  NO_OF_DAYS_SUSPENSION_75, " 
				+"  ATTEN. PROCESS_FLOW_ID AS PROCESS_FLOW_ID, " 
				+"  OFFICE_NAME, " 
				+"  ACCOUNTING_UNIT_NAME, " 
				+"  REMARKS, " 
				+"  to_char(FROM_DATE,'dd/MM/YYYY')as FROM_DATE, " 
				+"  to_char(TO_DATE,'dd/MM/YYYY')as TO_DATE, " 
				+"  NO_OF_DAYS ,NOSALARY_REASON_ID ," 
				+"  to_char(FULL_PAY_FROM,'dd/MM/YYYY')as FULL_PAY_FROM, " 
				+"  to_char(FULL_PAY_TO,'dd/MM/YYYY')as FULL_PAY_TO, " 
				+"  to_char(HALF_PAY_FROM,'dd/MM/YYYY')as HALF_PAY_FROM, " 
				+"  to_char(HALF_PAY_TO,'dd/MM/YYYY')as HALF_PAY_TO, " 
				+"  to_char(NO_PAY_FROM,'dd/MM/YYYY')as NO_PAY_FROM, " 
				+"  to_char(NO_PAY_TO,'dd/MM/YYYY')as NO_PAY_TO, " 
				+"  to_char(SUS_PAY_50_FROM,'dd/MM/YYYY')as SUS_PAY_50_FROM, " 
				+"  to_char(SUS_PAY_50_TO,'dd/MM/YYYY')as SUS_PAY_50_TO, " 
				+"  to_char(SUS_PAY_75_FROM,'dd/MM/YYYY')as SUS_PAY_75_FROM, " 
				+"  to_char(SUS_PAY_75_TO,'dd/MM/YYYY')as SUS_PAY_75_TO " 
				+"FROM " 
				+"  (SELECT EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    NO_OF_DAYS_FULL_PAY, " 
				+"    NO_OF_DAYS_HALF_PAY, " 
				+"    NO_OF_DAYS_NO_PAY, " 
				+"    NO_OF_DAYS_SUSPENSION_50, " 
				+"    NO_OF_DAYS_SUSPENSION_75, " 
				+"    PROCESS_FLOW_ID, " 
				+"    REMARKS, " 
				+"    NOSALARY_REASON_ID, " 
				+"    FULL_PAY_FROM, " 
				+"    FULL_PAY_TO, " 
				+"    HALF_PAY_FROM, " 
				+"    HALF_PAY_TO, " 
				+"    NO_PAY_FROM, " 
				+"    NO_PAY_TO, " 
				+"    SUS_PAY_50_FROM, " 
				+"    SUS_PAY_50_TO, " 
				+"    SUS_PAY_75_FROM, " 
				+"    SUS_PAY_75_TO " 
				+"  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
				+"  WHERE EMPLOYEE_ID        = " +employee_id
				+"  AND SALARY_YEAR          = " +sales_year
				+"  AND SALARY_MONTH         = " +sales_month
				+"  AND REP_PERD_BREAKUP_SLNO= "+breakupno 
				+"  )ATTEN " 
				+"JOIN " 
				+"  (SELECT REP_PERD_BREAKUP_SLNO, " 
				+"    FROM_DATE, " 
				+"    TO_DATE, " 
				+"    NO_OF_DAYS, " 
				+"    ASSOCIATED_OFFICE_ID, " 
				+"    ACCOUNTING_UNIT_ID, " 
				+"    DESIGNATION_ID, " 
				+"    UPDATED_BY_USER_ID, " 
				+"    UPDATED_DATE, " 
				+"    PROCESS_FLOW_ID, " 
				+"    IS_TRANSIT_PERIOD " 
				+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  WHERE EMPLOYEE_ID        = " +employee_id
				+"  AND SALARY_YEAR          = "+sales_year 
				+"  AND SALARY_MONTH         = " +sales_month
				+"  AND REP_PERD_BREAKUP_SLNO= " +breakupno
				+"  )BREAK " 
				+"ON ATTEN.REP_PERD_BREAKUP_SLNO=BREAK.REP_PERD_BREAKUP_SLNO " 
				+"JOIN " 
				+"  ( SELECT OFFICE_ID, OFFICE_NAME FROM COM_MST_OFFICES " 
				+"  ) OFF " 
				+"ON OFF.OFFICE_ID=BREAK.ASSOCIATED_OFFICE_ID " 
				+"JOIN " 
				+"  ( SELECT ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME FROM FAS_MST_ACCT_UNITS " 
				+"  )ACC " 
				+"ON ACC.ACCOUNTING_UNIT_ID=BREAK.ACCOUNTING_UNIT_ID";
					System.out.println("query"+sql2);
					Statement stm=con.createStatement();
					res=null;
					res=stm.executeQuery(sql2);
					while(res.next())
					{
					
						
						xml+="<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
						xml+="<NO_OF_DAYS_FULL_PAY>"+res.getInt("NO_OF_DAYS_FULL_PAY")+"</NO_OF_DAYS_FULL_PAY>";
						xml+="<NO_OF_DAYS_HALF_PAY>"+res.getInt("NO_OF_DAYS_HALF_PAY")+"</NO_OF_DAYS_HALF_PAY>";
						xml+="<NO_OF_DAYS_NO_PAY>"+res.getInt("NO_OF_DAYS_NO_PAY")+"</NO_OF_DAYS_NO_PAY>";
						xml+="<NO_OF_DAYS_SUSPENSION_50>"+res.getInt("NO_OF_DAYS_SUSPENSION_50")+"</NO_OF_DAYS_SUSPENSION_50>";
						xml+="<NO_OF_DAYS_SUSPENSION_75>"+res.getInt("NO_OF_DAYS_SUSPENSION_75")+"</NO_OF_DAYS_SUSPENSION_75>";
						xml+="<FROM_DATE>"+res.getString("FROM_DATE")+"</FROM_DATE>";
						xml+="<NO_OF_DAYS>"+res.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
						xml+="<TO_DATE>"+res.getString("TO_DATE")+"</TO_DATE>";
						xml+="<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
						xml+="<OFFICE_NAME>"+res.getString("OFFICE_NAME")+"</OFFICE_NAME>";
						xml+="<ACCOUNTING_UNIT_NAME>"+res.getString("ACCOUNTING_UNIT_NAME")+"</ACCOUNTING_UNIT_NAME>";
						xml+="<REMARKS>"+res.getString("REMARKS")+"</REMARKS>";						
						xml+="<NOSALARY_REASON_ID>"+res.getString("NOSALARY_REASON_ID")+"</NOSALARY_REASON_ID>";
						
						xml+="<FULL_PAY_FROM>"+res.getString("FULL_PAY_FROM")+"</FULL_PAY_FROM>";
						xml+="<FULL_PAY_TO>"+res.getString("FULL_PAY_TO")+"</FULL_PAY_TO>";
						xml+="<HALF_PAY_FROM>"+res.getString("HALF_PAY_FROM")+"</HALF_PAY_FROM>";
						xml+="<HALF_PAY_TO>"+res.getString("HALF_PAY_TO")+"</HALF_PAY_TO>";
						xml+="<NO_PAY_FROM>"+res.getString("NO_PAY_FROM")+"</NO_PAY_FROM>";
						xml+="<NO_PAY_TO>"+res.getString("NO_PAY_TO")+"</NO_PAY_TO>";
						xml+="<SUS_PAY_50_FROM>"+res.getString("SUS_PAY_50_FROM")+"</SUS_PAY_50_FROM>";
						xml+="<SUS_PAY_50_TO>"+res.getString("SUS_PAY_50_TO")+"</SUS_PAY_50_TO>";
						xml+="<SUS_PAY_75_FROM>"+res.getString("SUS_PAY_75_FROM")+"</SUS_PAY_75_FROM>";
						xml+="<SUS_PAY_75_TO>"+res.getString("SUS_PAY_75_TO")+"</SUS_PAY_75_TO>";
						
						
						
					}
					xml+="<status>success</status>";
				}
				catch(Exception e)
				{
					System.out.println(e);
					xml+="<status>failure</status>";
				}
				xml+="</response>";
			
			}
			else if(command.equalsIgnoreCase("Gettingdate"))
			{
				xml="";
				xml+="<response><command>Gettingdate</command>";
				try
				{
				 breakupno=Integer.parseInt(request.getParameter("breakupno"));
				 System.out.println("break "+breakupno);
				sales_year=Integer.parseInt(request.getParameter("sales_year"));
				sales_month=Integer.parseInt(request.getParameter("sales_month"));
				employee_id=Integer.parseInt(request.getParameter("employee_id"));
				System.out.println("sales_year"+sales_year+"sales_month"+sales_month+"employee_id"+employee_id);
				
				String sql="SELECT EMPLOYEE_ID, " 
				+"  SALARY_YEAR, " 
				+"  SALARY_MONTH, " 
				+"  REP_PERD_BREAKUP_SLNO, " 
				+"  to_char(FROM_DATE,'dd/MM/YYYY')as FROM_DATE, " 
				+"   to_char(TO_DATE,'dd/MM/YYYY')as TO_DATE, " 
				+"  NO_OF_DAYS, " 
				+"  OFFICE_NAME, " 
				+"    IS_TRANSIT_PERIOD, "
				+"  ACCOUNTING_UNIT_NAME " 
				+"FROM " 
				+"  (SELECT EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    FROM_DATE, " 
				+"    TO_DATE, " 
				+"    NO_OF_DAYS, " 
				+"    ASSOCIATED_OFFICE_ID, "
				+"    IS_TRANSIT_PERIOD, "
				+"    ACCOUNTING_UNIT_ID " 
				+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  WHERE EMPLOYEE_ID        = "+employee_id 
				+"  AND SALARY_YEAR          = " +sales_year
				+"  AND SALARY_MONTH         = " +sales_month
				+"  AND REP_PERD_BREAKUP_SLNO= " +breakupno
				+"  )BREAK " 
				+"JOIN " 
				+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " 
				+"  ) OFF " 
				+"ON OFF.OFFICE_ID=BREAK.ASSOCIATED_OFFICE_ID " 
				+"JOIN " 
				+"  (SELECT ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME FROM FAS_MST_ACCT_UNITS " 
				+"  )ACC " 
				+"ON ACC.ACCOUNTING_UNIT_ID=BREAK.ACCOUNTING_UNIT_ID"
;
				System.out.println("query"+sql);
				Statement stm=con.createStatement();
				res=null;
				res=stm.executeQuery(sql);
				while(res.next())
				{
				
					
					
					xml+="<FROM_DATE>"+res.getString("FROM_DATE")+"</FROM_DATE>";
					xml+="<NO_OF_DAYS>"+res.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
					xml+="<TO_DATE>"+res.getString("TO_DATE")+"</TO_DATE>";
					xml+="<OFFICE_NAME>"+res.getString("OFFICE_NAME")+"</OFFICE_NAME>";
					xml+="<ACCOUNTING_UNIT_NAME>"+res.getString("ACCOUNTING_UNIT_NAME")+"</ACCOUNTING_UNIT_NAME>";
					xml+="<IS_TRANSIT_PERIOD>"+res.getString("IS_TRANSIT_PERIOD")+"</IS_TRANSIT_PERIOD>";
				    
					
					
					
				}
				xml+="<status>success</status>";
			}
			catch(Exception e)
			{
				System.out.println(e);
				xml+="<status>failure</status>";
			}
			xml+="</response>";
		
				
				
			}
			command=request.getParameter("command");
			System.out.println(command);

			
		

		
			System.out.println(xml);
			out.println(xml);
			out.close();

	}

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
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			
			try
			{
			
			xml+="<response><command>Breakupno</command>";
			String sql="SELECT   REP_PERD_BREAKUP_SLNO ,NO_OF_DAYS,to_char(FROM_DATE,'DD/MM/YYYY') ||  '  -  '  ||to_char(TO_DATE,'DD/MM/YYYY')  AS PERD FROM HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+employee+" and salary_year="+syear +" and salary_month="+smonth;
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			while(rst.next())
			{
				xml+="<breakupdetails>";
				xml+="<breakup>"+rst.getInt("REP_PERD_BREAKUP_SLNO")+"</breakup>";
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
			String sql2="select NOSALARY_REASON_ID,NOSALARY_REASON_DESC from HRM_PAY_NOSALARY_REASONS_MST where NOSALARY_REASON_ID!=1 order by NOSALARY_REASON_ID ";
			Statement stmt2=con.createStatement();
			ResultSet rst2=stmt2.executeQuery(sql2);
			while(rst2.next())
			{
				xml+="<nosalary>";
				xml+="<nosalary_id>"+rst2.getString("NOSALARY_REASON_ID")+"</nosalary_id>";
				xml+="<nosalary_desc>"+rst2.getString("NOSALARY_REASON_DESC")+"</nosalary_desc>";
				xml+="</nosalary>";
			}
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		}
		System.out.println(xml);
		out.println(xml);
		out.close();


	}

}