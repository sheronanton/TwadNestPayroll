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

public class Hrm_pay_emp_breakup_earn_ded_details extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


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
	String [] paydrawn;
	String [] breaks;
	String [] dedelement;
	String [] dedamt;
	String [] br;
	String [] curinst;
	String [] totinst;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	@SuppressWarnings("null")
	public void doGet(HttpServletRequest request, HttpServletResponse response)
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
		 if(command.equalsIgnoreCase("getband")){
			int employee_id=Integer.parseInt(request.getParameter("empid"));
			xml="";
			xml="<response><command>getband</command>";
			try{
				String psql="SELECT A.employee_id, " +
						"  empname, " +
						"  DESIGNATION, " +
						"  coalesce(pay_flag,NULL,'N',pay_flag) AS pay_flag, " +
						"  LEVEL_OF_PAY                       AS LEVEL_IN_PAY_MATRIX , " +
						"  BASIC_PAY                          AS REVISED_BASIC_PAY, " +
						"  PAY_BAND_CODE, " +
						"  PAY_BAND, " +
						"  GRADEPAY_CODE, " +
						"  GRADEPAY effyear, " +
						"  effmth " +
						"FROM " +
						"  (SELECT employee_id, " +
						"    EMPLOYEE_NAME " +
						"    ||'.' " +
						"    ||EMPLOYEE_INITIAL AS empname, " +
						"    DESIGNATION " +
						"  FROM VIEW_EMPLOYEE2 " +
						"  WHERE EMPLOYEE_ID ="+employee_id+" " +
						"  )A " +
						"LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    LEVEL_IN_PAY_MATRIX, " +
						"    REVISED_BASIC_PAY, " +
						"    'Y' AS pay_flag " +
						"  FROM HRM_PAY_FIXATION_7TH " +
						"  )B " +
						"ON A.employee_id=B.employee_id " +
						"LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    MAX(PAY_FIXATION_ID) AS fixid, " +
						"    LEVEL_OF_PAY, " +
						"    MAX(BASIC_PAY) AS BASIC_PAY " +
						"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
						"  GROUP BY EMPLOYEE_ID, " +
						"    LEVEL_OF_PAY " +
						"  )C " +
						"ON C.EMPLOYEE_ID=A.EMPLOYEE_ID " +
						"LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_FIXATION_ID, " +
						"    extract (YEAR FROM EFFECTIVE_FROM) effyear, " +
						"    extract (MONTH FROM EFFECTIVE_FROM) effmth " +
						"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
						"  )D " +
						"ON d.EMPLOYEE_ID=c.EMPLOYEE_ID " +
						"AND c.fixid     =d.PAY_FIXATION_ID " +
						"LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BAND_CODE, " +
						"    PAY_BAND, " +
						"    GRADEPAY_CODE, " +
						"    GRADEPAY " +
						"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						"  )E " +
						"ON E.EMPLOYEE_ID=A.EMPLOYEE_ID";
				
				System.out.println("psql====>"+psql);
				
				PreparedStatement pqStatement=con.prepareStatement(psql);
				ResultSet rst=pqStatement.executeQuery();
				while(rst.next()){
					int levlofpay=rst.getInt("LEVEL_IN_PAY_MATRIX");
					int rebasic=rst.getInt("REVISED_BASIC_PAY");
					String payband=rst.getString("PAY_BAND_CODE");
					String gradepay=rst.getString("GRADEPAY_CODE");
					String pay_flag=rst.getString("pay_flag");
					xml=xml+"<cnt><levlofpay>"+levlofpay+"</levlofpay>";
					xml=xml+"<pay_flag>"+pay_flag+"</pay_flag>";
					xml=xml+"<rebasic>"+rebasic+"</rebasic>";
					xml=xml+"<payband>"+payband+"</payband>";
					xml=xml+"<gradepay>"+gradepay+"</gradepay></cnt>";
				}
				xml=xml+"<flag>success</flag>";
			}
			catch(Exception e){
				e.printStackTrace();
				xml=xml+"<flag>error</flag>";
			}
			xml=xml+"</response>";
			System.out.println(xml);
		}
			out.println(xml);
			System.out.println(xml);
			out.close();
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
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			
			try{
				xml+="<response><command>Breakupno</command>";
				String sql="SELECT   REP_PERD_BREAKUP_SLNO ,NO_OF_DAYS,to_char(FROM_DATE,'DD/MM/YYYY') ||  '  -  '  ||to_char(TO_DATE,'DD/MM/YYYY')  AS PERD FROM HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+employee+" and salary_year="+syear +" and salary_month="+smonth;
				Statement stmt=con.createStatement();
				ResultSet rst=stmt.executeQuery(sql);
				while(rst.next()){
					xml+="<breakupdetails>";
					xml+="<breakup>"+rst.getInt("REP_PERD_BREAKUP_SLNO")+"</breakup>";
					xml+="<NO_OF_DAYS>"+rst.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
					xml+="<period>"+rst.getString("PERD")+"</period>";
					xml+="</breakupdetails>";
				}
			
			ResultSet res=null;
			ps=null;
			String type="";
			String sql2="SELECT EMPLOYEE_ID,'GPF' AS EMPLOYEE_TYPE FROM HRM_MST_EMPLOYEES WHERE EMPLOYEE_ID="+employee+" AND GPF_NO IS NOT NULL AND GPF_NO<>0 "+
						"UNION "+
						"SELECT EMPLOYEE_ID,'CPS' AS EMPLOYEE_TYPE FROM HRM_MST_EMP_CPS_LINK WHERE EMPLOYEE_ID="+employee+" ";
			ps=con.prepareStatement(sql2);
			res=ps.executeQuery();
			if(res.next())
				type=res.getString("EMPLOYEE_TYPE");
			else
				type="NO";
			
			String sql1="";
			if(type.equalsIgnoreCase("GPF"))
				sql1="SELECT * FROM HRM_PAY_ELEMENTS_MST WHERE (PAY_ELEMENT_TYPE_ID='E' OR PAY_ELEMENT_TYPE_ID   ='D' ) and ACTIVE_STATUS='Y' and pay_element_id not in ('D05','D06') ORDER BY PAY_ELEMENT_TYPE_ID DESC,  PAY_ELEMENT_ID ";
			else if(type.equalsIgnoreCase("CPS"))
				sql1="SELECT * FROM HRM_PAY_ELEMENTS_MST WHERE (PAY_ELEMENT_TYPE_ID='E' OR PAY_ELEMENT_TYPE_ID   ='D' ) and ACTIVE_STATUS='Y' and pay_element_id not in ('D01','D10') ORDER BY PAY_ELEMENT_TYPE_ID DESC,  PAY_ELEMENT_ID ";
			else if(type.equalsIgnoreCase("NO"))
				sql1="SELECT * FROM HRM_PAY_ELEMENTS_MST WHERE (PAY_ELEMENT_TYPE_ID='E' OR PAY_ELEMENT_TYPE_ID   ='D' ) and ACTIVE_STATUS='Y' and pay_element_id not in ('D01','D10','D05','D06') ORDER BY PAY_ELEMENT_TYPE_ID DESC,  PAY_ELEMENT_ID ";
			
		//	System.out.println(sql1);
//			String sql1="select * from HRM_PAY_ELEMENTS_MST  where  PAY_ELEMENT_TYPE_ID='E' or PAY_ELEMENT_TYPE_ID='D'  order by PAY_ELEMENT_TYPE_ID desc, PAY_ELEMENT_ID";
			Statement stmt1=con.createStatement();
			ResultSet rst1=stmt1.executeQuery(sql1);
			while(rst1.next()){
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
		else if(command.equalsIgnoreCase("getemployee_value"))
		{

			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			//System.out.println("sql emp_id--->"+emp_id);
			//String sql1="select EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID="+emp_id+" and ACCOUNTING_FOR_OFFICE_ID="+office;
			xml="";
			xml = "<response><command>getemployee_value</command>";
			
				int cnt=0;
			
			
			try
			{
				
			String sql=	"SELECT paylev.PAY_FIXATION_ID, " +
					"  levelPay AS PAY, " +
					"  PAY_FIX_PURPOSE_ID, " +
					"  LEVEL_OF_PAY AS GRADE_PAY_ID, " +
					"  basic, " +
					"  coalesce(SPLPAY,0) AS SPLPAY, " +
					"  EFFECTIVE_FROM, " +
					"  pay_flag " +
					"FROM " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_BAND_ID, " +
					"    GRADE_PAY_ID, " +
					//"    TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
					"    ( EFFECTIVE_FROM ,'dd/mm/yyyy')::varchar AS EFFECTIVE_FROM, " +
					"    PAY_FIX_PURPOSE_ID, " +
					"    LEVEL_OF_PAY, " +
					"    'Y' AS pay_flag " +
					"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"  WHERE EMPLOYEE_ID        ="+emp_id+" " +
					"  AND PAY_FIXATION_ID NOT IN " +
					"    (SELECT MAX(PAY_FIXATION_ID) " +
					"    FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"    WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"    ) " +
					"  ORDER BY PAY_FIXATION_ID DESC " +
					"  )paylev " +
					"JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS basic , " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
					"  WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"  AND PAY_ELEMENT_ID='E01' " +
					"  )sub " +
					"ON sub.PAY_FIXATION_ID=paylev.PAY_FIXATION_ID " +
					"AND sub.PAY_ELEMENT_ID='E01' " +
					"AND sub.EMPLOYEE_ID   =paylev.EMPLOYEE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS splpay, " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
					"  WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"  AND PAY_ELEMENT_ID='E03' " +
					"  )sub1 " +
					"ON sub1.PAY_FIXATION_ID=paylev.PAY_FIXATION_ID " +
					"AND sub1.PAY_ELEMENT_ID='E03' " +
					"AND sub1.EMPLOYEE_ID   =paylev.EMPLOYEE_ID " +
					"JOIN " +
					"  (SELECT PAY_LEVEL_ID, " +
					"    PAY_LEVEL_MINIMUM " +
					"    || '-' " +
					"    || PAY_LEVEL_MAXIMUM AS levelPay " +
					"  FROM HRM_PAY_LEVELS_7TH " +
					"  ) GG " +
					"ON GG.PAY_LEVEL_ID=paylev.LEVEL_OF_PAY " +
					"UNION ALL " +
					"SELECT mst.PAY_FIXATION_ID AS PAY_FIXATION_ID, " +
					"  PAY, " +
					"  PAY_FIX_PURPOSE_ID, " +
					"  GRADE_PAY_ID, " +
					"  BASIC, " +
					"  coalesce(SPLPAY,0) AS SPLPAY, " +
					"  EFFECTIVE_FROM, " +
					"  pay_flag " +
					"FROM " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_BAND_ID, " +
					"    GRADE_PAY_ID, " +
				//	"    TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
				"( EFFECTIVE_FROM ,'dd/mm/yyyy')::varchar AS EFFECTIVE_FROM, " +
					"    PAY_FIX_PURPOSE_ID, " +
					"    0   AS LEVEL_OF_PAY, " +
					"    'N' AS pay_flag " +
					"  FROM HRM_PAY_EMP_PAYFIX_MST " +
					"  WHERE EMPLOYEE_ID         ="+emp_id+" " +
					"  AND PAY_FIXATION_ID NOT IN " +
					"    (SELECT MAX(PAY_FIXATION_ID) " +
					"    FROM HRM_PAY_EMP_PAYFIX_MST " +
					"    WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"    ) " +
					"  ORDER BY PAY_FIXATION_ID DESC " +
					"  )mst " +
					"JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS basic , " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN " +
					"  WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"  AND PAY_ELEMENT_ID='E01' " +
					"  )sub " +
					"ON sub.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
					"AND sub.PAY_ELEMENT_ID='E01' " +
					"AND sub.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS splpay, " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN " +
					"  WHERE EMPLOYEE_ID  ="+emp_id+" " +
					"  AND PAY_ELEMENT_ID='E02' " +
					"  )sub1 " +
					"ON sub1.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
					"AND sub1.PAY_ELEMENT_ID='E02' " +
					"AND sub1.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
					"JOIN " +
					"  (SELECT PAY_BAND_CODE, " +
					"    START_BASIC " +
					"    || '-' " +
					"    || END_BASIC AS PAY " +
					"  FROM HRM_PAY_BAND_MST " +
					"  )PP " +
					"ON PP.PAY_BAND_CODE=mst.PAY_BAND_ID " +
					"JOIN " +
					"  ( SELECT GRADEPAY,GRADEPAY_CODE FROM hrm_pay_gradepay_mst " +
					"  ) GG " +
					"ON GG.GRADEPAY_CODE=mst.GRADE_PAY_ID";
			
			  // System.out.println("----------->"+sql);
			
			ps=con.prepareStatement(sql);
            rs=ps.executeQuery();			
		    while (rs.next()){
				xml=xml+"<count><PAY_FIXATION_ID>"+rs.getInt("PAY_FIXATION_ID")+"</PAY_FIXATION_ID>";
				xml=xml+"<pay_flag>"+rs.getString("pay_flag")+"</pay_flag>";
				xml=xml+"<PAY>"+rs.getString("PAY")+"</PAY>";
				xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
				xml=xml+"<GRADEPAY>"+rs.getInt("GRADE_PAY_ID")+"</GRADEPAY>";
				xml=xml+"<basic>"+rs.getInt("basic")+"</basic>";
				xml=xml+"<SPLPAY>"+rs.getInt("SPLPAY")+"</SPLPAY>";
				xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM></count>";
				xml=xml+"<flag>success</flag>";
		    }
				/*
				String sql="SELECT * " +
				"FROM " +
				"  (SELECT PAY_FIXATION_ID, " +
				"    EMPLOYEE_ID, " +
				"    PAY_BAND_ID, " +
				"    GRADE_PAY_ID, " +
				"    TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
				"    PAY_FIX_PURPOSE_ID " +
				"  FROM HRM_PAY_EMP_PAYFIX_MST " +
				"  WHERE EMPLOYEE_ID ="+emp_id+
				"  AND PAY_FIXATION_ID NOT IN " +
				"    (SELECT MAX(PAY_FIXATION_ID) " +
				"    FROM HRM_PAY_EMP_PAYFIX_MST " +
				"    WHERE EMPLOYEE_ID="+emp_id+
				"    ) " +
				"  ORDER BY PAY_FIXATION_ID DESC " +
				"  )mst " +
				"JOIN " +
				"  (SELECT PAY_FIXATION_ID, " +
				"    EMPLOYEE_ID, " +
				"    PAY_ELEMENT_VALUE AS basic , " +
				"    PAY_ELEMENT_ID " +
				"  FROM HRM_PAY_EMP_PAYFIX_TRN " +
				"  WHERE EMPLOYEE_ID="+emp_id+
				"  AND PAY_ELEMENT_ID='E01' " +
				"  )sub " +
				"ON sub.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
				"AND sub.PAY_ELEMENT_ID='E01' " +
				"AND sub.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
				"LEFT OUTER JOIN " +
				"  (SELECT PAY_FIXATION_ID, " +
				"    EMPLOYEE_ID, " +
				"    PAY_ELEMENT_VALUE AS splpay, " +
				"    PAY_ELEMENT_ID " +
				"  FROM HRM_PAY_EMP_PAYFIX_TRN " +
				"  WHERE EMPLOYEE_ID="+emp_id+
				"  AND PAY_ELEMENT_ID='E02' " +
				"  )sub1 " +
				"ON sub1.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
				"AND sub1.PAY_ELEMENT_ID='E02' " +
				"AND sub1.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
				"JOIN " +
				"  (SELECT PAY_BAND_CODE, " +
				"    START_BASIC " +
				"    || '-' " +
				"    || END_BASIC AS PAY " +
				"  FROM HRM_PAY_BAND_MST " +
				"  )PP " +
				" ON PP.PAY_BAND_CODE=mst.PAY_BAND_ID " +
				"  JOIN  " +
				"  ( SELECT GRADEPAY,GRADEPAY_CODE FROM hrm_pay_gradepay_mst " +
				"  ) GG " +
				"ON GG.GRADEPAY_CODE=mst.GRADE_PAY_ID ";
				String pay_flag="N";
	            ps=con.prepareStatement(sql);
	            rs=ps.executeQuery();			
			    while (rs.next()){
					xml=xml+"<count><PAY_FIXATION_ID>"+rs.getInt("PAY_FIXATION_ID")+"</PAY_FIXATION_ID>";					
					xml=xml+"<pay_flag>"+pay_flag+"</pay_flag>";
					xml=xml+"<PAY>"+rs.getString("PAY")+"</PAY>";
					xml=xml+"<GRADEPAY>"+rs.getInt("GRADEPAY")+"</GRADEPAY>";
					xml=xml+"<GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
					xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";			
					xml=xml+"<basic>"+rs.getInt("basic")+"</basic>";
					xml=xml+"<splpay>"+rs.getInt("splpay")+"</splpay>";				
					xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM></count>";				
					xml=xml+"<flag>success</flag>";
			   }
			    
			*/}
			catch(Exception e)
			{
				System.out.println("sql error is--->"+e);
				xml=xml+"<flag>failue</flag>";
			}
			
			xml=xml+"</response>";
			System.out.println(xml);
		}
		
		else if(command.equalsIgnoreCase("getda"))
		{
			//System.out.println("Hello");

			xml="";
			int employee_id=Integer.parseInt(request.getParameter("employee_id"));
			int basic=Integer.parseInt(request.getParameter("basic"));
			String salesdate=request.getParameter("salesdate");
			
			String sadate[]=salesdate.split("/");
			
			String salYear=sadate[2];
			String salMonth=sadate[1];
			
		//	System.out.println("salYear--->"+salYear+"------->"+salMonth);
			
			
			try
			{
//			String dates="01"+"/"+salary_month+"/"+salary_year;
			System.out.println(salesdate);
			xml+="<response><command>GETDA</command>";
			
			
			int count=0;
			 try{
			    String	sqls="select count(*) as cnt from hrm_pay_fixation_7th where employee_id=?";
				ps=con.prepareStatement(sqls);
				ps.setInt(1, employee_id);
				ResultSet res=ps.executeQuery();
				if(res.next()){
					count=res.getInt("cnt");
				}
			 }catch(Exception es){
				// System.out.println("es");
				 es.printStackTrace();
			 }
			 //System.out.println("count===>"+count);
				String sql="";
				if(count > 0){
					
					int comYear=0;
		            int comMonth=0;
		            
		            String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
		     		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
		     		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
		        PreparedStatement psp=con.prepareStatement(sqlqry);
		        ResultSet rest=psp.executeQuery();
		        if(rest.next()){
		     	   comYear=rest.getInt("comYear");
		     	   comMonth=rest.getInt("comMonth");
		        }
		        
		     
		        
		        
		          if( (Integer.parseInt(salYear) <  comYear) || (Integer.parseInt(salYear)==comYear && Integer.parseInt(salMonth)< comMonth) )  
		          {
		        	  sql="select hrm_pay_get_da_amt_joining("+basic+"::numeric, to_date('"+salesdate+"','dd/mm/yyyy') )as da ";
		        	  
		          }
		          else
		          {
		        	  sql="select hrm_pay_get_da_amt_joining_7th("+basic+"::int, to_date('"+salesdate+"','dd/mm/yyyy') )as da ";
		          }
					
					
					
				}
				else{
					 sql="select hrm_pay_get_da_amt_joining("+basic+"::numeric, to_date('"+salesdate+"','dd/mm/yyyy') )as da ";
				}
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			if(rst.next())
			{
			//	System.out.println(rst.getInt("da"));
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
		else if(command.equalsIgnoreCase("getPayLevelMst")){
			xml="";
			xml = "<response><command>getPayLevelMst</command>";
			String sql="";
			String paylvlid="";
			try{
				sql="SELECT PAY_LEVEL_ID,PAY_LEVEL_ID " +
						"  || ' : ' " +
						"  || PAY_LEVEL_MINIMUM " +
						"  || '-' " +
						"  || PAY_LEVEL_MAXIMUM AS LevelOfPay, " +
						"  GRADE_PAY, " +
						"  PAY_BAND_ID, " +
						"  POST_GROUP " +
						" FROM HRM_PAY_LEVELS_7TH " +
						" ORDER BY PAY_LEVEL_ID" ;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				while(rs.next()){
					paylvlid=rs.getString("LevelOfPay");
					xml=xml+"<cnt><PAY_LEVEL_ID>"+rs.getInt("PAY_LEVEL_ID")+"</PAY_LEVEL_ID>";
					xml=xml+"<paylvlid>"+paylvlid+"</paylvlid></cnt>";
				}
				xml=xml+"<flag>success</flag>";

			}catch(Exception es){
				System.out.println("es---->"+es);
				xml=xml+"<flag>failure</flag>";
			}
			xml=xml+"</response>";
		}
		else if(command.equalsIgnoreCase("getemployee_payfix_new"))
		{
			

			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT A.EMPLOYEE_ID AS EMPID, " +
					"  EMPLOYEE_NAME      AS empname , " +
					
					"  DESIGNATION " +
					"FROM " +
					"  (SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUBGROUP_ID " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  WHERE EMPLOYEE_ID           ="+emp_id+" " +
					"  AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
					"  UNION " +
					"  SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUB_GROUP_ID " +
					"  FROM HRM_PAY_DETACHED_EMP_MST " +
					"  WHERE DETACHMENT_ID= " +
					"    (SELECT MAX(DETACHMENT_ID) " +
					"    FROM HRM_PAY_DETACHED_EMP_MST " +
					"    WHERE EMPLOYEE_ID="+emp_id+" " +
					"    ) " +
					"  AND OFFICE_ID="+office+" " +
					"  )A " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    EMPLOYEE_NAME " +
					"    || ' . ' " +
					"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )B " +
					"ON B.EMPLOYEE_ID=A.EMPLOYEE_ID" ;
			
			
			String sql="SELECT empid , " +
					"  empname , " +
					"  designation , " +
					"  fixid , " +
					"  fixid1, " +
					"  PAY_FIX_PURPOSE_ID ,paypurpose, " +
					"  APPLICABLE_PAY_COMMSN , " +
					"  coalesce(PayCommFlag,NULL,APPLICABLE_PAY_COMMSN,PayCommFlag) AS APPLICABLE_PAY_COMMSN1, " +
					"  payband , " +
					"  grad , " +
					"  BASIC_PAY , " +
					"  revisedpay, " +
					"  SPL_PAY ,levelSplPay, " +
					"  DESIGNATION, " +
					"  coalesce(pay_flag,NULL,'N',pay_flag) AS pay_flag, " +
					"  LEVEL_IN_PAY_MATRIX , " +
					"  REVISED_BASIC_PAY, " +
					//"  TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
					"( EFFECTIVE_FROM ,'dd/mm/yyyy')::varchar AS EFFECTIVE_FROM, " +
					"  effdate, " +
					"  PAY_FIX_ORDER_REF_NO, " +
					"  payfixno , " +
					//"  TO_CHAR( PAY_FIX_ORDER_REF_DATE ,'dd/mm/yyyy') AS PAY_FIX_ORDER_REF_DATE, " +
					"  ( PAY_FIX_ORDER_REF_DATE ,'dd/mm/yyyy')::varchar AS PAY_FIX_ORDER_REF_DATE, " +
					"  payfixorder " +
					"FROM " +
					"  (SELECT employee_id, " +
					"    MAX(pay_fixation_id) AS fixid , " +
					"    PAY_FIX_PURPOSE_ID, " +
					"    APPLICABLE_PAY_COMMSN, " +
					"    EFFECTIVE_FROM , " +
					"    PAY_FIX_ORDER_REF_NO , " +
					"    PAY_FIX_ORDER_REF_DATE " +
					"  FROM hrm_pay_emp_payfix_mst " +
					"  WHERE employee_id="+emp_id+" " +
					"  GROUP BY employee_id, " +
					"    PAY_FIX_PURPOSE_ID, " +
					"    APPLICABLE_PAY_COMMSN, " +
					"    EFFECTIVE_FROM, " +
					"    PAY_FIX_ORDER_REF_NO, " +
					"    PAY_FIX_ORDER_REF_DATE " +
					"  )mst " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    PAY_BAND_CODE " +
					"    || '-' " +
					"    || PAY_BAND AS payband, " +
					"    GRADEPAY_CODE " +
					"    || '-' " +
					"    || GRADEPAY AS grad , " +
					"    BASIC_PAY, " +
					"    SPL_PAY " +
					"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
					"  )v " +
					"ON v.employee_id= mst.employee_id " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID AS empid, " +
					"    EMPLOYEE_NAME " +
					"    || '.' " +
					"    || EMPLOYEE_INITIAL AS empname, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )n " +
					"ON n.empid= mst.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    LEVEL_IN_PAY_MATRIX, " +
					"    REVISED_BASIC_PAY, " +
					"    'Y' AS pay_flag " +
					"  FROM HRM_PAY_FIXATION_7TH " +
					"  )B " +
					"ON mst.employee_id=B.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID                            AS eid, " +
					"    MAX(pay_fixation_id)                         AS fixid1 , " +
					"    PAY_FIX_ORDER_REF_NO                         AS payfixno, " +
					//"    TO_CHAR(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') AS payfixorder, " +
					//"    TO_CHAR(EFFECTIVE_FROM,'dd/mm/yyyy')         AS effdate, " +
					"(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy')::varchar AS payfixorder, " +
				    "(EFFECTIVE_FROM,'dd/mm/yyyy') ::varchar        AS effdate, " +
					"    APPLICABLE_PAY_COMMSN                        AS PayCommFlag,PAY_FIX_PURPOSE_ID as paypurpose " +
					"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"  GROUP BY EMPLOYEE_ID, " +
					"    PAY_FIX_ORDER_REF_NO, " +
					//"    TO_CHAR(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy'), " +
					//"    TO_CHAR(EFFECTIVE_FROM,'dd/mm/yyyy'), " +
					"(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy')::varchar, " +
				    "(EFFECTIVE_FROM,'dd/mm/yyyy')::varchar, " +
					"    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
					"  )sub " +
					"ON B.EMPLOYEE_ID=sub.eid " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    BASIC_PAY AS revisedpay,SPL_PAY as levelSplPay, " +
					"    PAYLEVEL, " +
					"    PAY_FIX_PURPOSE_ID " +
					"  FROM HRM_PAY_EMP_BASICPAY_VIEW_7TH " +
					"  )pay " +
					"ON sub.eid=pay.EMPLOYEE_ID " +
					"ORDER BY fixid DESC,fixid1 DESC";

			
			xml="";
			xml = "<response><command>getEmployee</command>";
			int cnt=0;
			try
			{
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				if(rs.next()){
			
					
					xml=xml+"<employee_id>"+rs.getInt("empid")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					
					xml=xml+"<DESIGNATION>"+rs.getString("designation")+"</DESIGNATION>";
					cnt++;
			try{
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				if(rs.next()){

					
//					xml=xml+"<employee_id>"+rs.getInt("empid")+"</employee_id>";					
//					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
//					xml=xml+"<DESIGNATION>"+rs.getString("designation")+"</DESIGNATION>";
					xml=xml+"<fixid>"+rs.getInt("fixid")+"</fixid>";
					xml=xml+"<fixid1>"+rs.getInt("fixid1")+"</fixid1>";
					xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
				    xml=xml+"<paypurpose>"+rs.getString("paypurpose")+"</paypurpose>";
					xml=xml+"<APPLICABLE_PAY_COMMSN>"+rs.getString("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>";
					xml=xml+"<APPLICABLE_PAY_COMMSN1>"+rs.getString("APPLICABLE_PAY_COMMSN1")+"</APPLICABLE_PAY_COMMSN1>";
					
					
					xml=xml+"<effdate>"+rs.getString("effdate")+"</effdate>";
					xml=xml+"<payfixno>"+rs.getString("payfixno")+"</payfixno>";
					xml=xml+"<payfixorder>"+rs.getString("payfixorder")+"</payfixorder>";
					
					
					xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>";
					xml=xml+"<PAY_FIX_ORDER_REF_NO>"+rs.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>";
					xml=xml+"<PAY_FIX_ORDER_REF_DATE>"+rs.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>";
					xml=xml+"<payband>"+rs.getString("payband")+"</payband>";
					xml=xml+"<grad>"+rs.getString("grad")+"</grad>";
					xml=xml+"<BASIC_PAY>"+rs.getInt("BASIC_PAY")+"</BASIC_PAY>";
					xml=xml+"<SPL_PAY>"+rs.getInt("SPL_PAY")+"</SPL_PAY>";
					xml=xml+"<levelSplPay>"+rs.getInt("levelSplPay")+"</levelSplPay>";
					xml=xml+"<levelPay>"+rs.getInt("LEVEL_IN_PAY_MATRIX")+"</levelPay>";
					xml=xml+"<pay_flag>"+rs.getString("pay_flag")+"</pay_flag>";
					xml=xml+"<reBasic>"+rs.getInt("revisedpay")+"</reBasic>";
					cnt++;
				
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag><count>"+cnt+"</count>";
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
		else if(command.equalsIgnoreCase("getemployee_payfix")){
			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT EMPLOYEE_ID, " +
					"  PAY_BILL_GROUP_ID, " +
					"  PAY_BILL_SUBGROUP_ID " +
					"FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"WHERE EMPLOYEE_ID           ="+emp_id+" " +
					"AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
					"UNION " +
					"SELECT EMPLOYEE_ID, " +
					"  PAY_BILL_GROUP_ID, " +
					"  PAY_BILL_SUB_GROUP_ID " +
					"FROM HRM_PAY_DETACHED_EMP_MST " +
					"WHERE DETACHMENT_ID= " +
					"  (SELECT MAX(DETACHMENT_ID) " +
					"  FROM HRM_PAY_DETACHED_EMP_MST " +
					"  WHERE EMPLOYEE_ID="+emp_id+" " +
					"  ) " +
					"AND OFFICE_ID="+office+"" ;
			
			String sql="SELECT empid , " +
			"  empname , " +
			"  designation , " +
			"  fixid , " +
			"  PAY_FIX_PURPOSE_ID , " +
			"  APPLICABLE_PAY_COMMSN , " +
			"  payband , " +
			"  grad , " +
			"  BASIC_PAY , " +
			"  SPL_PAY , " +
		//	"   to_char( EFFECTIVE_FROM ,'dd/mm/yyyy') as EFFECTIVE_FROM, " +
		    "  ( EFFECTIVE_FROM ,'dd/mm/yyyy')::varchar as EFFECTIVE_FROM, " +
			"  PAY_FIX_ORDER_REF_NO , " +
		//	"  to_char( PAY_FIX_ORDER_REF_DATE ,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE " +
		    "( PAY_FIX_ORDER_REF_DATE ,'dd/mm/yyyy')::varchar as PAY_FIX_ORDER_REF_DATE " +
		"FROM " +
			"  (SELECT employee_id, " +
			"    MAX(pay_fixation_id) AS fixid , " +
			"    PAY_FIX_PURPOSE_ID, " +
			"    APPLICABLE_PAY_COMMSN, " +
			"    EFFECTIVE_FROM , " +
			"    PAY_FIX_ORDER_REF_NO , " +
			"    PAY_FIX_ORDER_REF_DATE " +
			"  FROM hrm_pay_emp_payfix_mst " +
			"  WHERE employee_id="+emp_id+" " +
			"  GROUP BY employee_id, " +
			"    PAY_FIX_PURPOSE_ID, " +
			"    APPLICABLE_PAY_COMMSN, " +
			"    EFFECTIVE_FROM, " +
			"    PAY_FIX_ORDER_REF_NO, " +
			"    PAY_FIX_ORDER_REF_DATE " +
			"  )mst " +
			"JOIN " +
			"  (SELECT EMPLOYEE_ID, " +
			"    PAY_BAND_CODE " +
			"    || '-' " +
			"    || PAY_BAND AS payband, " +
			"    GRADEPAY_CODE " +
			"    || '-' " +
			"    || GRADEPAY AS grad , " +
			"    BASIC_PAY, " +
			"    SPL_PAY " +
			"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
			"  )v " +
			"ON v.employee_id= mst.employee_id " +
			"JOIN " +
			"  (SELECT EMPLOYEE_ID AS empid, " +
			"    EMPLOYEE_NAME " +
			"    || '.' " +
			"    || EMPLOYEE_INITIAL AS empname, " +
			"    DESIGNATION " +
			"  FROM VIEW_EMPLOYEE2 " +
			"  )n " +
			"ON n.empid= mst.employee_id " +
			"ORDER BY fixid DESC";

			System.out.println(sql);
			xml="";
			xml = "<response><command>getEmployee</command>";
			int cnt=0;
			try
			{
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				if(rs.next()){
			
			try{
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				if(rs.next()){

					
					xml=xml+"<employee_id>"+rs.getInt("empid")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("designation")+"</DESIGNATION>";
					xml=xml+"<fixid>"+rs.getInt("fixid")+"</fixid>";
					xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
				
					xml=xml+"<APPLICABLE_PAY_COMMSN>"+rs.getString("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>";
					
					xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>";
					xml=xml+"<PAY_FIX_ORDER_REF_NO>"+rs.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>";
					xml=xml+"<PAY_FIX_ORDER_REF_DATE>"+rs.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>";
					xml=xml+"<payband>"+rs.getString("payband")+"</payband>";
					xml=xml+"<grad>"+rs.getString("grad")+"</grad>";
					xml=xml+"<BASIC_PAY>"+rs.getInt("BASIC_PAY")+"</BASIC_PAY>";
					xml=xml+"<SPL_PAY>"+rs.getInt("SPL_PAY")+"</SPL_PAY>";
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
		else if(command.equalsIgnoreCase("getemployee")){
			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT EMPLOYEE_ID, " +
			"  PAY_BILL_GROUP_ID, " +
			"  PAY_BILL_SUBGROUP_ID, " +
			"  0 AS FLAG " +
			"FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
			"WHERE EMPLOYEE_ID           ="+emp_id+" " +
			"AND ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
			"UNION " +
			"SELECT EMPLOYEE_ID, " +
			"  PAY_BILL_GROUP_ID, " +
			"  PAY_BILL_SUB_GROUP_ID, " +
			"  1 AS FLAG " +
			"FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
			"WHERE EMPLOYEE_ID           ="+emp_id+"  " +
			"AND ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
			"AND PAY_PROCESS_ID :: int        IN " +
			"  (SELECT MAX(PAY_PROCESS_ID) " +
			"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
			"  WHERE ACCOUNTING_FOR_OFFICE_ID="+office+"  " +
			"  AND PAY_PROCESS_STATUS_ID :: int    =1 " +
			"  AND BILL_TYPE_ID              ='REG' " +
			"  )";
			
			String sql="SELECT A.employee_id, " +
					"  empname, " +
					"  DESIGNATION, " +
					"  COALESCE(pay_flag,NULL,'N',pay_flag) AS pay_flag, " +
					"  LEVEL_OF_PAY                       AS LEVEL_IN_PAY_MATRIX , " +
					"  BASIC_PAY                          AS REVISED_BASIC_PAY,PAY_BAND_CODE,GRADEPAY_CODE " +
					" FROM " +
					"  (SELECT employee_id, " +
					"    EMPLOYEE_NAME " +
					"    ||'.' " +
					"    ||EMPLOYEE_INITIAL AS empname, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  WHERE EMPLOYEE_ID ="+emp_id+"  " +
					"  )A " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    LEVEL_IN_PAY_MATRIX, " +
					"    REVISED_BASIC_PAY, " +
					"    'Y' AS pay_flag " +
					"  FROM HRM_PAY_FIXATION_7TH " +
					"  )B " +
					"ON A.employee_id=B.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    LEVEL_OF_PAY, " +
					"    MAX(BASIC_PAY) AS BASIC_PAY " +
					"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"  GROUP BY EMPLOYEE_ID, " +
					"    LEVEL_OF_PAY " +
					"  )C " +
					" ON C.EMPLOYEE_ID=A.EMPLOYEE_ID" +
					" LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    PAY_BAND_CODE, " +
					"    PAY_BAND, " +
					"    GRADEPAY_CODE, " +
					"    GRADEPAY " +
					"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
					"  )E " +
					"ON E.EMPLOYEE_ID=A.EMPLOYEE_ID";
			
			  System.out.println("sql===checking"+sql);
			
			xml="";
			xml = "<response><command>getEmployee</command>";
			int cnt=0;
			try{
					ps=con.prepareStatement(sql1);
					rs=ps.executeQuery();
					if(rs.next()){
				  try{
						ps=null;
						rs=null;
						ps=con.prepareStatement(sql);
						rs=ps.executeQuery();
						if(rs.next()){
							xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";		
							xml=xml+"<levelPay>"+rs.getInt("LEVEL_IN_PAY_MATRIX")+"</levelPay>";
							xml=xml+"<pay_flag>"+rs.getString("pay_flag")+"</pay_flag>";
							xml=xml+"<reBasic>"+rs.getInt("REVISED_BASIC_PAY")+"</reBasic>";
							xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
							xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
							xml=xml+"<PAY_BAND_CODE>"+rs.getString("PAY_BAND_CODE")+"</PAY_BAND_CODE>";
							xml=xml+"<GRADEPAY_CODE>"+rs.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
							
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
		else if (command.equalsIgnoreCase("getdetails"))
		{
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			xml="";
			xml = "<response><command>getDetails</command>";
			int cnt=0;
			try{
				ps=con.prepareStatement("SELECT * " +
						"FROM " +
						"  (SELECT * " +
						"  FROM HRM_PAY_EMP_BREAKUP_DETAILS " +
						"  WHERE EMPLOYEE_ID=? " +
						"  AND SALARY_MONTH =? " +
						"  AND SALARY_YEAR  =? " +
						"  )mst " +
						"LEFT OUTER JOIN " +
						"  (SELECT PAY_ELEMENT_TYPE_ID,PAY_ELEMENT_ID FROM HRM_PAY_ELEMENTS_MST " +
						"  )pay " +
						"ON mst.payelement_id=pay.pay_element_id " +
						"ORDER BY PAY_ELEMENT_TYPE_ID DESC, " +
						"  payelement_id, " +
						"  breakup_slno" );
									
									ps.setInt(1, emp_id);
									ps.setInt(2, smonth);
									ps.setInt(3, syear);
									rs=ps.executeQuery();
									while(rs.next()){										
											xml=xml+"<count><payelement>"+rs.getString("payelement_id")+"</payelement>";
											xml=xml+"<breakslno>"+rs.getInt("breakup_slno")+"</breakslno>";
											xml=xml+"<pay_val>"+rs.getInt("pay_amount")+"</pay_val>";
											xml=xml+"<currentinst>"+rs.getInt("CURRENT_INST_NO")+"</currentinst>";
											xml=xml+"<totalinst>"+rs.getInt("TOTAL_NO_INSTALMENTS")+"</totalinst>";
											xml=xml+"<PAY_ELEMENT_TYPE_ID>"+rs.getString("PAY_ELEMENT_TYPE_ID")+"</PAY_ELEMENT_TYPE_ID>";
											xml=xml+"<flow_id>"+rs.getString("process_flow_id")+"</flow_id></count>";
											cnt++;
										}
									cnt++;
										
									
//									else
//									{
//										PreparedStatement ps1=con.prepareStatement("SELECT SALARY_PROCESS_ID, " +
//												"  LAST_PAY_DRAWN_YEAR, " +
//												"  LAST_PAY_DRAWN_MONTH " +
//												"FROM HRM_PAY_LASTPAY_DRAWN_MST " +
//												"WHERE EMPLOYEE_ID=?");
//															
//												ps1.setInt(1, emp_id);														
//												ResultSet rs1=ps1.executeQuery();
//												if(rs1.next())
//												{
//													PreparedStatement ps2=con.prepareStatement("SELECT SALARY_PROCESS_ID, " +
//															"  LAST_PAY_DRAWN_YEAR, " +
//															"  LAST_PAY_DRAWN_MONTH " +
//															"FROM HRM_PAY_LASTPAY_DRAWN_MST " +
//															"WHERE EMPLOYEE_ID=?");
//																		
//															ps1.setInt(1, emp_id);														
//															ResultSet rs2=ps2.executeQuery();
//															if(rs2.next())
//															{
//																
//																
//																
//																
//															}
//												}
//									}
									
									ps=null;
									rs=null;
									ps=con.prepareStatement("SELECT REP_PERD_BREAKUP_SLNO, " +
											"  PAY_DRAWN, " +
											"  EMPLOYEE_ID, " +
											"  SALARY_YEAR, " +
											"  SALARY_MONTH ,PROCESS_FLOW_ID " +
											"FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
											"WHERE EMPLOYEE_ID=? " +
											"AND SALARY_MONTH =? " +
											"AND SALARY_YEAR  =?");
														
														ps.setInt(1, emp_id);
														ps.setInt(2, smonth);
														ps.setInt(3, syear);
														
														rs=ps.executeQuery();
														while(rs.next()){
															
															xml=xml+"<pay><PAY_DRAWN>"+rs.getString("PAY_DRAWN")+"</PAY_DRAWN>";
															xml=xml+"<REP_PERD_BREAKUP_SLNO>"+rs.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
															xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID></pay>";
															
															
															cnt++;
														}
														
														
									ps=null;
									rs=null;
									int cntEmp=0;
									
									try{
										String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
										PreparedStatement pspay=con.prepareStatement(sqlpay);
										ResultSet rese=pspay.executeQuery();
										while(rese.next()){
											cntEmp=rese.getInt("cnt");
										}
									}
									catch(Exception e){
										e.printStackTrace();
									}
									
									
									if(cntEmp>0)
									{
												int comYear=0;
									            int comMonth=0;
									            String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
										     		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
										     		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
										        PreparedStatement psp=con.prepareStatement(sqlqry);
										        ResultSet rest=psp.executeQuery();
										        if(rest.next()){
										     	   comYear=rest.getInt("comYear");
										     	   comMonth=rest.getInt("comMonth");
										        }
									
										       /* System.out.println("comYear-->"+comYear);
										        System.out.println("comMonth-->"+comMonth);
										        System.out.println("syear-->"+syear);
										        System.out.println("smonth-->"+smonth);*/
										     
										    /*    if( syear <  comYear) || (syear==comYear && smonth< comMonth) ){
										        	
										        }*/
										        
										        
										        if ((syear <  comYear) || (syear==comYear && smonth< comMonth) ){
										       System.out.println("if condition");
										        	ps = con.prepareStatement("SELECT * "
															+ "FROM "
															+ "  (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID "
															+ "  FROM HRM_PAY_EMP_PAYFIX_MST "
															+ "  WHERE employee_id=? "
															+ "  )mst "
															+ "JOIN "
															+ "  (SELECT PAY_FIXATION_ID, "
															+ "    PAY_FIX_ORDER_REF_NO, "
															//+ "    to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE , "
															//+ "    to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM , "
															+ "    (PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy')::varchar as PAY_FIX_ORDER_REF_DATE , "
															+ "   (EFFECTIVE_FROM,'dd/mm/yyyy')::varchar as EFFECTIVE_FROM , "
															+ "    PAY_FIX_PURPOSE_ID, "
															+ "    APPLICABLE_PAY_COMMSN ,GRADE_PAY_ID,PAY_BAND_ID  "
															+ "  FROM HRM_PAY_EMP_PAYFIX_MST " + "  )fix "
															+ "ON fix.PAY_FIXATION_ID=mst.PAY_FIXATION_ID");
													ps.setInt(1, emp_id);
													rs = ps.executeQuery();
										        	
										        	
													
										          }
										        else
										        {
										        	  System.out.println("if 7th pay else condition");
										        	ps = con.prepareStatement("SELECT * "
															+ "FROM "
															+ "  (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID "
															+ "  FROM HRM_PAY_EMP_PAYFIX_MST_7TH "
															+ "  WHERE employee_id=? "
															+ "  )mst "
															+ "JOIN "
															+ "  (SELECT PAY_FIXATION_ID, "
															+ "    PAY_FIX_ORDER_REF_NO, "
															+ "    to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE , "
															+ "    to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM , "
															+ "    PAY_FIX_PURPOSE_ID, "
															+ "    APPLICABLE_PAY_COMMSN ,GRADE_PAY_ID,PAY_BAND_ID  "
															+ "  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " + "  )fix "
															+ "ON fix.PAY_FIXATION_ID=mst.PAY_FIXATION_ID");
								
													ps.setInt(1, emp_id);
													rs = ps.executeQuery();
										        	
										        	
										        }
									}
							        else
							        {
							        	System.out.println(" pay else condition");
										ps = con.prepareStatement("SELECT * "
												+ "FROM "
												+ "  (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID "
												+ "  FROM HRM_PAY_EMP_PAYFIX_MST "
												+ "  WHERE employee_id=? "
												+ "  )mst "
												+ "JOIN "
												+ "  (SELECT PAY_FIXATION_ID, "
												+ "    PAY_FIX_ORDER_REF_NO, "
												+ "    to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE , "
												+ "    to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM , "
												+ "    PAY_FIX_PURPOSE_ID, "
												+ "    APPLICABLE_PAY_COMMSN ,GRADE_PAY_ID,PAY_BAND_ID  "
												+ "  FROM HRM_PAY_EMP_PAYFIX_MST " + "  )fix "
												+ "ON fix.PAY_FIXATION_ID=mst.PAY_FIXATION_ID");
										ps.setInt(1, emp_id);
										rs = ps.executeQuery();
							        }
							    	while(rs.next()){
										
							    		
							    		
										xml=xml+"<PAY_FIXATION_ID>"+rs.getInt("PAY_FIXATION_ID")+"</PAY_FIXATION_ID>";
										//xml=xml+"<PAY_FIX_ORDER_REF_NO>"+rs.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>";
										//xml=xml+"<PAY_FIX_ORDER_REF_DATE>"+rs.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>";
										xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>";
										//xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
										xml=xml+"<APPLICABLE_PAY_COMMSN>"+rs.getInt("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>";
										xml=xml+"<GRADE_PAY_ID>"+rs.getString("GRADE_PAY_ID")+"</GRADE_PAY_ID>";
										xml=xml+"<PAY_BAND_ID>"+rs.getString("PAY_BAND_ID")+"</PAY_BAND_ID>";
										System.out.println("Welcome");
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
										e.printStackTrace();
									}
		}
		else if(command.equalsIgnoreCase("grade")){
			String band=request.getParameter("payband");
			xml="";
			xml = "<response><command>grade</command>";
			int cnt=0;
			try{


					ps=con.prepareStatement("select GRADEPAY_CODE,GRADEPAY from HRM_PAY_GRADEPAY_MST where PAY_BAND_CODE=? order by GRADEPAY ");																	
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
		else if (command.equalsIgnoreCase("recentBasic"))
		{
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String date="01/"+smonth+"/"+syear;
			xml="";
			xml = "<response><command>recentBasic</command>";
			int cnt=0;
			try{
				ps=con.prepareStatement("select HRM_PAY_GET_BASIC("+emp_id+",'"+date+"') as basicpay ");
				//ps=con.prepareStatement("select HRM_PAY_GET_BASIC_NEW("+emp_id+") as basicpay from dual");
				           rs=ps.executeQuery();
						   while(rs.next()){
							    xml=xml+"<basicpay>"+rs.getInt("basicpay")+"</basicpay>";						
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
		{
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			xml="";
			xml = "<response><command>lastpaydrawn</command>";
			int cnt=0;
			try{


													 ps=con.prepareStatement("SELECT * " +
															 "FROM " +
															 "  (SELECT salary_year, " +
															 "    salary_month, " +
															 "    SALARY_PROCESS_ID, " +
															 "    EMPLOYEE_ID AS emp_id " +
															 "  FROM HRM_PAY_LASTPAY_DRAWN_MST " +
															 "  WHERE employee_id=? " +
															 "  )l_pay " +
															 "JOIN " +
															 "  (SELECT PAY_ELEMENT_ID AS payid, " +
															 "    PAY_ELEMENT_VALUE    AS payvalue , " +
															 "    0                    AS totalinst, " +
															 "    0                    AS curinst, " +
															 "    0                    AS proc_id, " +
															 "    EMPLOYEE_ID , " +
															 "    SALARY_YEAR , " +
															 "    SALARY_MONTH " +
															 "  FROM HRM_PAY_ELIGIBLE_PAY " +
															 "  WHERE ATTENDANCE_BREAKUP_SLNO=1 " +
															 "  UNION " +
															 "  SELECT PAY_ELEMENT_ID AS payid, " +
															 "    PAY_ELEMENT_VALUE   AS payvalue , " +
															 "    0                   AS totalinst, " +
															 "    0                   AS curinst, " +
															 "    0                   AS proc_id, " +
															 "    EMPLOYEE_ID , " +
															 "    SALARY_YEAR , " +
															 "    SALARY_MONTH " +
															 "  FROM HRM_PAY_ELIGIBLE_ALLOWANCES " +
															 "  WHERE ATTENDANCE_BREAKUP_SLNO=1 " +
															 "  UNION " +
															 "  SELECT PAY_ELEMENT_ID  AS payid, " +
															 "    PAY_ELEMENT_VALUE    AS payvalue, " +
															 "    TOTAL_NO_INSTALMENTS AS totalinst, " +
															 "    CURRENT_INST_NO      AS curinst, " +
															 "    PAY_PROCESS_ID       AS proc_id, " +
															 "    EMPLOYEE_ID , " +
															 "    salary_year, " +
															 "    salary_month " +
															 "  FROM HRM_PAY_EMP_RECOVERY_VIEW " +
															 "  ) mst " +
															 "ON l_pay.salary_year  =mst.salary_year " +
															 "AND l_pay.salary_month=mst.salary_month " +
															 "AND l_pay.emp_id      =mst.employee_id " +
															 "JOIN " +
															 "  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_TYPE_ID FROM HRM_PAY_ELEMENTS_MST " +
															 "  )pay " +
															 "ON pay.PAY_ELEMENT_ID=mst.payid " +
															 "ORDER BY PAY_ELEMENT_TYPE_ID DESC, " +
															 "  PAY_ELEMENT_ID");
																		
															ps.setInt(1, emp_id);														
															 rs=ps.executeQuery();
															while(rs.next()){
																
																xml=xml+"<count><payelement>"+rs.getString("payid")+"</payelement>";
																
																xml=xml+"<pay_val>"+rs.getInt("payvalue")+"</pay_val>";
																xml=xml+"<currentinst>"+rs.getInt("curinst")+"</currentinst>";
																xml=xml+"<totalinst>"+rs.getInt("totalinst")+"</totalinst>";
																xml=xml+"<PAY_ELEMENT_TYPE_ID>"+rs.getString("PAY_ELEMENT_TYPE_ID")+"</PAY_ELEMENT_TYPE_ID></count>";
																cnt++;
																}
												
											
//									}
									
//									ps=null;
//									rs=null;
//									ps=con.prepareStatement("SELECT REP_PERD_BREAKUP_SLNO, " +
//											"  PAY_DRAWN, " +
//											"  EMPLOYEE_ID, " +
//											"  SALARY_YEAR, " +
//											"  SALARY_MONTH ,PROCESS_FLOW_ID " +
//											"FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
//											"WHERE EMPLOYEE_ID=? " +
//											"AND SALARY_MONTH =? " +
//											"AND SALARY_YEAR  =?");
//														
//														ps.setInt(1, emp_id);
//														ps.setInt(2, smonth);
//														ps.setInt(3, syear);
//														
//														rs=ps.executeQuery();
//														while(rs.next()){
//															
//															xml=xml+"<pay><PAY_DRAWN>"+rs.getString("PAY_DRAWN")+"</PAY_DRAWN>";
//															xml=xml+"<REP_PERD_BREAKUP_SLNO>"+rs.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
//															xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID></pay>";
//															
//															
//															cnt++;
//														}
//														
//														
//									ps=null;
//									rs=null;
//									
//									ps=con.prepareStatement("SELECT * " +
//											"FROM " +
//											"  (SELECT MAX(PAY_FIXATION_ID) AS PAY_FIXATION_ID " +
//											"  FROM HRM_PAY_EMP_PAYFIX_MST " +
//											"  WHERE employee_id=? " +
//											"  )mst " +
//											"JOIN " +
//											"  (SELECT PAY_FIXATION_ID, " +
//											"    PAY_FIX_ORDER_REF_NO, " +
//											"    to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE , " +
//											"    to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM , " +
//											"    PAY_FIX_PURPOSE_ID, " +
//											"    APPLICABLE_PAY_COMMSN ,GRADE_PAY_ID,PAY_BAND_ID  " +
//											"  FROM HRM_PAY_EMP_PAYFIX_MST " +
//											"  )fix " +
//											"ON fix.PAY_FIXATION_ID=mst.PAY_FIXATION_ID" );
//														
//														ps.setInt(1, emp_id);
//													
//														
//														rs=ps.executeQuery();
//														if(rs.next()){
//															
//															xml=xml+"<PAY_FIXATION_ID>"+rs.getInt("PAY_FIXATION_ID")+"</PAY_FIXATION_ID>";
//															//xml=xml+"<PAY_FIX_ORDER_REF_NO>"+rs.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>";
//															//xml=xml+"<PAY_FIX_ORDER_REF_DATE>"+rs.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>";
//															xml=xml+"<EFFECTIVE_FROM>"+rs.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>";
//															//xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
//															xml=xml+"<APPLICABLE_PAY_COMMSN>"+rs.getInt("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>";
//															xml=xml+"<GRADE_PAY_ID>"+rs.getString("GRADE_PAY_ID")+"</GRADE_PAY_ID>";
//															xml=xml+"<PAY_BAND_ID>"+rs.getString("PAY_BAND_ID")+"</PAY_BAND_ID>";
//															System.out.println("Welcome");
//															cnt++;
//														}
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
		else if(command.equalsIgnoreCase("Add"))
		{
			xml="";
			xml = "<response><command>ADD</command>";
			int cnt=0;
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int acc_offid=Integer.parseInt(request.getParameter("acc_offid"));
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			String payfix_ref=request.getParameter("payfix_ref");
			String payfix_date=request.getParameter("payfix_date");
			String payband=request.getParameter("payband");
			String grad_pay=request.getParameter("grad_pay");
			String eff_date=request.getParameter("eff_date");
			String purpose=request.getParameter("purpose");
			int type=Integer.parseInt(request.getParameter("type"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			
			int basic=Integer.parseInt(request.getParameter("basic"));
			int special=Integer.parseInt(request.getParameter("special"));
			int personal=Integer.parseInt(request.getParameter("personal"));
			int personal5=Integer.parseInt(request.getParameter("personal5"));
			int fix_id=Integer.parseInt(request.getParameter("fix_id"));
			int lvlpay=Integer.parseInt(request.getParameter("lvlpay"));
			breakup=request.getParameterValues("breakup");
			payelement=request.getParameterValues("payelement");
			payvalue=request.getParameterValues("payvalue");
			paydrawn=request.getParameterValues("paydrawn");
			breaks=request.getParameterValues("breaks");
			
			//System.out.println(payelement);
			
			
			int i=0;
			int len=payelement.length;
			int paylength=payelement.length;
			
			String payold="";
			String remarks="";
			//System.out.println("type : "+type);
			//System.out.println("fix_id : "+fix_id);
             int cntEmp=0;
			
			try{
				String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
				PreparedStatement pspay=con.prepareStatement(sqlpay);
				ResultSet rese=pspay.executeQuery();
				while(rese.next()){
					cntEmp=rese.getInt("cnt");
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			
			if(cntEmp>0){
			 int comYear=0;
	            int comMonth=0;
			try
			{
				  String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
		     		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
		     		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
		        PreparedStatement psp=con.prepareStatement(sqlqry);
		        ResultSet rest=psp.executeQuery();
		        if(rest.next()){
		     	   comYear=rest.getInt("comYear");
		     	   comMonth=rest.getInt("comMonth");
		        }
			}
			catch(Exception e){
				e.printStackTrace();
			}
	        
	       // comYear=2017;
	       // comMonth=5;
	        
			 if((comYear==syear && comMonth<=smonth) || (comYear<syear)) 
	          {
			   try{
				if(fix_id==0){
				ps=con.prepareStatement("select max(PAY_FIXATION_ID) as payid from Hrm_Pay_Emp_Payfix_Mst_7th" );
				rs=ps.executeQuery();
				if(rs.next())
					fix_id=rs.getInt("payid");
				ps=null;
				rs.close();
				
				fix_id=fix_id+1;
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    OFFICE_ID, " +
						"    PAY_BAND_OLD, " +
						"    PAY_FIX_ORDER_REF_NO, " +
						"    PAY_FIX_ORDER_REF_DATE, " +
						"    EFFECTIVE_FROM, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS, " +
						"    LEVEL_OF_PAY, " +
						"    BASIC_PAY, " +
						"    GRADE_PAY_ID, " +
						"    PAY_BAND_ID, " +
						"    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ? " +
						"  )" );
					ps.setInt(1, fix_id);
					ps.setInt(2, emp_id);
					ps.setInt(3, office_id);
					ps.setString(4, payold);
					ps.setString(5,payfix_ref);
					ps.setString(6, payfix_date);
					ps.setObject(7, eff_date,java.sql.Types.DATE);
					ps.setString(8,updatedby);
					ps.setString(9, "CR");
					ps.setString(10, remarks);
					ps.setInt(11, lvlpay);
					//ps.setString(11, purpose);
					ps.setInt(12, basic);
					ps.setString(13, grad_pay);
					ps.setString(14, payband);
					ps.setInt(15, type);
					ps.setString(16, purpose);
					cnt=ps.executeUpdate();
					ps=null;
					rs=null;
					cnt=0;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX MST : "+e);
				}
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E01', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
                );
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, basic);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "CR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				}
				
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN 1: "+e);
				}
				
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E02', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
);
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, special);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "CR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN2 : "+ e);
				}
				
				
				if(type==5){
					try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E03', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
);
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, personal);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "CR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				
				ps=null;
				rs=null;
					}
					catch(Exception e){
						System.out.println("ERROR INSERT FIX TRN3 : "+ e);
					}
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E04', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
);
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, personal5);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "CR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN4 : "+ e);
				}
				}
				
				
				}
				else
				{
				
					ps=null;
				rs=null;
				String sql="select PAY_FIXATION_ID  from HRM_PAY_EMP_PAYFIX_MST_7TH where PAY_FIXATION_ID="+ fix_id+" and employee_id="+emp_id;
				//System.out.println(sql);
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next())
					{
						//System.out.println("*********************************Welcome*******************************");
						
						
						try{
							ps=null;
							rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_MST_7TH " +
								"SET EFFECTIVE_FROM      = ?, " +
								"  UPDATED_BY_USER_ID    = ?, " +
								"  UPDATED_DATE          = clock_timestamp() , " +
								"  PROCESS_FLOW_ID       = ?, " +
								"  BASIC_PAY             = ?, " +
								"  GRADE_PAY_ID          = ?, " +
								"  PAY_BAND_ID           = ?, " +
								"  LEVEL_OF_PAY = ? " +
								"WHERE PAY_FIXATION_ID   = ? "
);
						
						ps.setObject(1, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
					//	ps.setObject(1, eff_date,java.sql.Types.DATE);
						//ps.setString(1, eff_date);
						ps.setString(2,updatedby);
						ps.setString(3, "CR");	
						ps.setInt(4, basic);
						ps.setString(5, grad_pay);
						ps.setString(6, payband);
						//ps.setString(7, purpose);		
						ps.setInt(7, lvlpay);
						ps.setInt(8, fix_id);	
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
						}
						
						catch(Exception e){
							System.out.println("ERROR UPDATE MST: "+e);
						}
						cnt=0;
						
						try{
							ps=null;
							rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E01' "
);
						
						ps.setInt(1, basic);					
						ps.setString(2,updatedby);
						ps.setString(3, "CR");			
						ps.setInt(4, fix_id);		
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
	}
						
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN1: "+e);
						}
						
						try{
							ps=null;
							rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E02' "
                        );
						
						ps.setInt(1, special);					
						ps.setString(2,updatedby);
						ps.setString(3, "CR");			
						ps.setInt(4, fix_id);		
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
						
						
	}
						
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN2: "+e);
						}
						if(type==5){
							
							
							try{
								ps=null;
								rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E03' "
                        );
						
						ps.setInt(1, personal);					
						ps.setString(2,updatedby);
						ps.setString(3, "CR");			
						ps.setInt(4, fix_id);		
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
							}
							
							catch(Exception e){
								System.out.println("ERROR UPDATE TRN3: "+e);
							}
						try{
								ps=null;
								rs=null;
							ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
									"SET PAY_ELEMENT_VALUE = ?, " +
									"  UPDATED_BY_USER_ID  = ?, " +
									"  UPDATED_DATE        = clock_timestamp() , " +
									"  PROCESS_FLOW_ID     = ? " +
									" WHERE PAY_FIXATION_ID = ? " +
									"AND PAY_ELEMENT_ID    = 'E04' "
	                        );
							
							ps.setInt(1, personal5);					
							ps.setString(2,updatedby);
							ps.setString(3, "CR");			
							ps.setInt(4, fix_id);		
					
							cnt=ps.executeUpdate();
							ps=null;
							rs=null;
	                     }
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN4: "+e);
						}
						}
						System.out.println("*********************************end*******************************");
						
						
						
					}
				}
				
				
				try{
					ps=null;
				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAKUP_DETAILS   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
									
									ps.setInt(1, emp_id);
									ps.setInt(2, smonth);
									ps.setInt(3, syear);
									
									 cnt=ps.executeUpdate();
									 
				}
				
				catch(Exception e){
					System.out.println("ERROR DELETE BREAKUP: "+e);
				}
				
				
				try{
					ps=null;
				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
									
									ps.setInt(1, emp_id);
									ps.setInt(2, smonth);
									ps.setInt(3, syear);
									
									 cnt=ps.executeUpdate();
									 
				}
				
				catch(Exception e){
					System.out.println("ERROR DELETE PAYDRAWN: "+e);
				}
				
				
			
				
				for(int m=0;m<paydrawn.length;m++){
					try{
						ps=null;
				
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    SALARY_YEAR, " +
							"    SALARY_MONTH, " +
							"    REP_PERD_BREAKUP_SLNO, " +
							"    PAY_DRAWN,PROCESS_FLOW_ID " +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?,? " +
							"  )" );
										
										ps.setInt(1, emp_id);
										ps.setInt(2, syear);
										ps.setInt(3, smonth);
										ps.setInt(4, Integer.parseInt(breaks[m]));
										ps.setString(5, paydrawn[m]);
										ps.setString(6, "CR");
										 cnt=ps.executeUpdate();
										 
					}
					
					catch(Exception e){
						System.out.println("ERROR INSERT PAYDRAWN: "+e);
					}
				}
				
				
			
				
									}
									catch(Exception e){
										System.out.println("ERROR: "+e);
									}
									ps=null;
									cnt=0; 
									
//			while(i<paylength)
//			{
//				
//				int pay=i;
				for(int j=0;j<len;j++){
					//pay=pay+1;
				//	System.out.println("pay="+pay);
			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
					//System.out.println("i="+i);
					//System.out.println("breakup="+breakup[j]);
					//System.out.println("payelement="+payelement[j]);
					//System.out.println("payvalue="+payvalue[j]);
					try{
						ps=null;
						rs=null;
ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?)" );
					
					ps.setInt(1, emp_id);
					ps.setInt(2, smonth);
					ps.setInt(3, syear);
					ps.setInt(4, Integer.parseInt(breakup[j]));
					ps.setString(5, payelement[j]);
					ps.setInt(6, Integer.parseInt(payvalue[j]));
					ps.setString(7, updatedby);
					ps.setString(8, "CR");
					ps.setInt(9, office_id);
					 cnt=ps.executeUpdate();
				
					}
					catch(Exception e){
						System.out.println("ERROR: "+e);
					}
				}
//			i=i+len+1;	
//				
//			}
				
				
				try
				{
				    dedelement = request.getParameterValues("dedelement");
				    dedamt=request.getParameterValues("dedamt");
					br=request.getParameterValues("br");
					curinst=request.getParameterValues("curinst");
					totinst=request.getParameterValues("totinst");
					
				}
				catch(Exception e)
				{
					
				}
				for(int l=0;l<dedelement.length;l++)
				{

					//pay=pay+1;
				//	System.out.println("pay="+pay);
			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
					//System.out.println("i="+l);
					//System.out.println("breakup="+br[l]);
					//System.out.println("payelement="+dedelement[l]);
					//System.out.println("payvalue="+dedamt[l]);
					if(dedelement[l].equalsIgnoreCase("NO"))
					{
						System.out.println("No Element Found");
					}
					else
					{
					try{
						ps=null;
						rs=null;
                    ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,TOTAL_NO_INSTALMENTS,CURRENT_INST_NO ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?,?,?)" );
					
					ps.setInt(1, emp_id);
					ps.setInt(2, smonth);
					ps.setInt(3, syear);
					ps.setInt(4, Integer.parseInt(br[l]));
					ps.setString(5, dedelement[l]);
					ps.setInt(6, Integer.parseInt(dedamt[l]));
					ps.setString(7, updatedby);
					ps.setString(8, "CR");
					ps.setInt(9, Integer.parseInt(totinst[l]));
					ps.setInt(10, Integer.parseInt(curinst[l]));
					ps.setInt(11, office_id);
					 cnt=ps.executeUpdate();
				
					}
					catch(Exception e){
						System.out.println("ERROR: "+e);
					}
					}
				cnt++;
				}
	          }
			}
	          else
	          {
	  			
	  			try{
	  				if(fix_id==0){
	  				ps=con.prepareStatement("select max(PAY_FIXATION_ID) as payid from HRM_PAY_EMP_PAYFIX_MST" );
	  				rs=ps.executeQuery();
	  				if(rs.next())
	  					fix_id=rs.getInt("payid");
	  				ps=null;
	  				rs.close();
	  				
	  				fix_id=fix_id+1;
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_MST " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    OFFICE_ID, " +
	  						"    PAY_BAND_OLD, " +
	  						"    PAY_FIX_ORDER_REF_NO, " +
	  						"    PAY_FIX_ORDER_REF_DATE, " +
	  						"    EFFECTIVE_FROM, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS, " +
	  						"    PAY_FIX_PURPOSE_ID, " +
	  						"    BASIC_PAY, " +
	  						"    GRADE_PAY_ID, " +
	  						"    PAY_BAND_ID, " +
	  						"    APPLICABLE_PAY_COMMSN " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    to_date(?,'dd/mm/yyyy'), " +
	  						"    to_date(?,'dd/mm/yyyy'), " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )" );
			  				ps.setInt(1, fix_id);
			  				ps.setInt(2, emp_id);
			  				ps.setInt(3, office_id);
			  				ps.setString(4, payold);
			  				ps.setString(5,payfix_ref);
			  				ps.setString(6, payfix_date);
			  				ps.setObject(7, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
			  				//ps.setObject(7, eff_date,java.sql.Types.DATE);
			  				//ps.setString(7, eff_date);
			  				ps.setString(8,updatedby);
			  				ps.setString(9, "CR");
			  				ps.setString(10, remarks);
			  				//ps.setInt(11, Integer.parseInt(purpose));
			  				ps.setString(11, purpose);
			  				ps.setInt(12, basic);
			  				ps.setString(13, grad_pay);
			  				ps.setString(14, payband);
			  				ps.setInt(15, type);
			  				cnt=ps.executeUpdate();
			  				ps=null;
			  				rs=null;
			  				cnt=0;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX MST : "+e);
	  				}
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E01', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"  );
			  				ps.setInt(1, fix_id);
			  				ps.setInt(2, emp_id);
			  				ps.setInt(3, basic);	
			  				ps.setInt(4, office_id);				
			  				ps.setString(5,updatedby);
			  				ps.setString(6, "CR");
			  				ps.setString(7, remarks);		
			  				
			  				cnt=ps.executeUpdate();
			  				ps=null;
			  				rs=null;
	  				 }
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN 1: "+e);
	  				}
	  				
	  				try{
	  				      ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E02', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )" );
			  				ps.setInt(1, fix_id);
			  				ps.setInt(2, emp_id);
			  				ps.setInt(3, special);	
			  				ps.setInt(4, office_id);				
			  				ps.setString(5,updatedby);
			  				ps.setString(6, "CR");
			  				ps.setString(7, remarks);		
			  				cnt=ps.executeUpdate();
			  				ps=null;
			  				rs=null;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN2 : "+ e);
	  				}
	  				
	  				
	  				if(type==5){
	  					try{
	  			        	ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E03', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )" );
			  				ps.setInt(1, fix_id);
			  				ps.setInt(2, emp_id);
			  				ps.setInt(3, personal);	
			  				ps.setInt(4, office_id);				
			  				ps.setString(5,updatedby);
			  				ps.setString(6, "CR");
			  				ps.setString(7, remarks);		
			  				cnt=ps.executeUpdate();		  				
			  				ps=null;
			  				rs=null;
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR INSERT FIX TRN3 : "+ e);
	  					}
	  				 try{
	  				      ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E04', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"  );
			  				ps.setInt(1, fix_id);
			  				ps.setInt(2, emp_id);
			  				ps.setInt(3, personal5);	
			  				ps.setInt(4, office_id);				
			  				ps.setString(5,updatedby);
			  				ps.setString(6, "CR");
			  				ps.setString(7, remarks);		
		  				
			  				cnt=ps.executeUpdate();
			  				ps=null;
			  				rs=null;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN4 : "+ e);
	  				}
	  				}
	  				}
	  				else
	  				{
	  				
	  					ps=null;
	  			    	rs=null;
	  				    String sql="select PAY_FIXATION_ID  from HRM_PAY_EMP_PAYFIX_MST where PAY_FIXATION_ID="+ fix_id+" and employee_id="+emp_id;
	  				    System.out.println(sql);
	  					ps=con.prepareStatement(sql);
	  					rs=ps.executeQuery();
	  					if(rs.next())
	  					{
	  						//System.out.println("*********************************Welcome*******************************");
	  						
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  						    ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_MST " +
	  								"SET EFFECTIVE_FROM      = ?, " +
	  								"  UPDATED_BY_USER_ID    = ?, " +
	  								"  UPDATED_DATE          = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID       = ?, " +
	  								"  BASIC_PAY             = ?, " +
	  								"  GRADE_PAY_ID          = ?, " +
	  								"  PAY_BAND_ID           = ?, " +
	  								"  PAY_FIX_PURPOSE_ID = ? " +
	  								"WHERE PAY_FIXATION_ID   = ? "
			                        );
	  						  ps.setObject(1, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
//	  						  ps.setObject(1, eff_date,java.sql.Types.DATE);
	  						    	//ps.setString(1, eff_date);
			  						ps.setString(2,updatedby);
			  						ps.setString(3, "CR");	
			  						ps.setInt(4, basic);
			  						ps.setString(5, grad_pay);
			  						ps.setString(6, payband);
			  						//ps.setInt(7, Integer.parseInt(purpose));		
			  						ps.setString(7, purpose);
			  						ps.setInt(8, fix_id);	
			  				
			  						cnt=ps.executeUpdate();
			  						ps=null;
			  						rs=null;
	  						  }
	  						  catch(Exception e){
	  							System.out.println("ERROR UPDATE MST: "+e);
	  						}
	  						cnt=0;
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  						    ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E01' " );
	  						
		  						ps.setInt(1, basic);					
		  						ps.setString(2,updatedby);
		  						ps.setString(3, "CR");			
		  						ps.setInt(4, fix_id);		
		  				
		  						cnt=ps.executeUpdate();
		  						ps=null;
		  						rs=null;
	  	                   }	  						
	  					  catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN1: "+e);
	  						}
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  					    	ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E02' "
	                            );
	  						
		  						ps.setInt(1, special);					
		  						ps.setString(2,updatedby);
		  						ps.setString(3, "CR");			
		  						ps.setInt(4, fix_id);			  				
		  						cnt=ps.executeUpdate();
		  						ps=null;
		  						rs=null;  						
	  				        }
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN2: "+e);
	  						}
	  						if(type==5){
	  							
	  							
	  							try{
	  								ps=null;
	  								rs=null;
	  						        ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E03' "
	                               );
	  						
			  						ps.setInt(1, personal);					
			  						ps.setString(2,updatedby);
			  						ps.setString(3, "CR");			
			  						ps.setInt(4, fix_id);					
			  						cnt=ps.executeUpdate();
			  						ps=null;
			  						rs=null;
	  							}
	  							catch(Exception e){
	  								System.out.println("ERROR UPDATE TRN3: "+e);
	  							}
	  						  try{
	  							ps=null;
	  							rs=null;
	  						    ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E04' " );
	  						
		  						ps.setInt(1, personal5);					
		  						ps.setString(2,updatedby);
		  						ps.setString(3, "CR");			
		  						ps.setInt(4, fix_id);		  				
		  						cnt=ps.executeUpdate();
		  						ps=null;
		  						rs=null;
		  						}
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN4: "+e);
	  						}
	  						}
	  						System.out.println("*********************************end*******************************");
	  						
	  					}
	  				}
	  				
	  				
	  				try{
	  					ps=null;
	  				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAKUP_DETAILS   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
	  									
	  									ps.setInt(1, emp_id);
	  									ps.setInt(2, smonth);
	  									ps.setInt(3, syear);
	  									
	  									 cnt=ps.executeUpdate();
	  									 
	  				}
	  				
	  				catch(Exception e){
	  					System.out.println("ERROR DELETE BREAKUP: "+e);
	  				}
	  				
	  				
	  				try{
	  					ps=null;
	  				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
	  									
	  									ps.setInt(1, emp_id);
	  									ps.setInt(2, smonth);
	  									ps.setInt(3, syear);
	  									
	  									 cnt=ps.executeUpdate();
	  									 
	  				}
	  				
	  				catch(Exception e){
	  					System.out.println("ERROR DELETE PAYDRAWN: "+e);
	  				}
	  				
	  				
	  			
	  				
	  				for(int m=0;m<paydrawn.length;m++){
	  					try{
	  						ps=null;
	  				
	  					ps=con.prepareStatement("INSERT " +
	  							"INTO HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
	  							"  ( " +
	  							"    EMPLOYEE_ID, " +
	  							"    SALARY_YEAR, " +
	  							"    SALARY_MONTH, " +
	  							"    REP_PERD_BREAKUP_SLNO, " +
	  							"    PAY_DRAWN,PROCESS_FLOW_ID " +
	  							"  ) " +
	  							"  VALUES " +
	  							"  ( " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?,? " +
	  							"  )"
	                          );
	  										
	  										ps.setInt(1, emp_id);
	  										ps.setInt(2, syear);
	  										ps.setInt(3, smonth);
	  										ps.setInt(4, Integer.parseInt(breaks[m]));
	  										ps.setString(5, paydrawn[m]);
	  										ps.setString(6, "CR");
	  										 cnt=ps.executeUpdate();
	  										 
	  					}
	  					
	  					catch(Exception e){
	  						System.out.println("ERROR INSERT PAYDRAWN: "+e);
	  					}
	  				}
	  									}
	  									catch(Exception e){
	  										System.out.println("ERROR: "+e);
	  									}
	  									ps=null;
	  									cnt=0; 
	  									
//	  			while(i<paylength)
//	  			{
//	  				
//	  				int pay=i;
	  				for(int j=0;j<len;j++){
	  					//pay=pay+1;
	  				//	System.out.println("pay="+pay);
	  			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
	  					//System.out.println("i="+i);
	  					//System.out.println("breakup="+breakup[j]);
	  					//System.out.println("payelement="+payelement[j]);
	  					//System.out.println("payvalue="+payvalue[j]);
	  					try{
	  						ps=null;
	  						rs=null;
	  ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?)" );
	  					
	  					ps.setInt(1, emp_id);
	  					ps.setInt(2, smonth);
	  					ps.setInt(3, syear);
	  					ps.setInt(4, Integer.parseInt(breakup[j]));
	  					ps.setString(5, payelement[j]);
	  					ps.setInt(6, Integer.parseInt(payvalue[j]));
	  					ps.setString(7, updatedby);
	  					ps.setString(8, "CR");
	  					ps.setInt(9, office_id);
	  					 cnt=ps.executeUpdate();
	  				
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR: "+e);
	  					}
	  				}
//	  			i=i+len+1;	
//	  				
//	  			}
	  				
	  				
	  				try
	  				{
	  				    dedelement = request.getParameterValues("dedelement");
	  				    dedamt=request.getParameterValues("dedamt");
	  					br=request.getParameterValues("br");
	  					curinst=request.getParameterValues("curinst");
	  					totinst=request.getParameterValues("totinst");
	  					
	  				}
	  				catch(Exception e)
	  				{
	  					
	  				}
	  				for(int l=0;l<dedelement.length;l++)
	  				{

	  					//pay=pay+1;
	  				//	System.out.println("pay="+pay);
	  			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
	  					//System.out.println("i="+l);
	  					//System.out.println("breakup="+br[l]);
	  					//System.out.println("payelement="+dedelement[l]);
	  					//System.out.println("payvalue="+dedamt[l]);
	  					if(dedelement[l].equalsIgnoreCase("NO"))
	  					{
	  						System.out.println("No Element Found");
	  					}
	  					else
	  					{
	  					try{
	  						ps=null;
	  						rs=null;
	                   ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,TOTAL_NO_INSTALMENTS,CURRENT_INST_NO ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?,?,?)" );
	  					
	  					ps.setInt(1, emp_id);
	  					ps.setInt(2, smonth);
	  					ps.setInt(3, syear);
	  					ps.setInt(4, Integer.parseInt(br[l]));
	  					ps.setString(5, dedelement[l]);
	  					ps.setInt(6, Integer.parseInt(dedamt[l]));
	  					ps.setString(7, updatedby);
	  					ps.setString(8, "CR");
	  					ps.setInt(9, Integer.parseInt(totinst[l]));
	  					ps.setInt(10, Integer.parseInt(curinst[l]));
	  					ps.setInt(11, office_id);
	  					 cnt=ps.executeUpdate();
	  				
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR: "+e);
	  					}
	  					}
	  				cnt++;
	  				}
	  	          
	          }
			if(cnt>0)
			xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
			xml=xml+"</response>";
		}
	
		else if(command.equalsIgnoreCase("validate"))
		{
			xml="";
			xml = "<response><command>validate</command>";
			int cnt=0;
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int acc_offid=Integer.parseInt(request.getParameter("acc_offid"));
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			String payfix_ref=request.getParameter("payfix_ref");
			String payfix_date=request.getParameter("payfix_date");
			String payband=request.getParameter("payband");
			String grad_pay=request.getParameter("grad_pay");
			String eff_date=request.getParameter("eff_date");
			String purpose=request.getParameter("purpose");
			int type=Integer.parseInt(request.getParameter("type"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			
			int basic=Integer.parseInt(request.getParameter("basic"));
			int special=Integer.parseInt(request.getParameter("special"));
			int personal=Integer.parseInt(request.getParameter("personal"));
			int personal5=Integer.parseInt(request.getParameter("personal5"));
			int fix_id=Integer.parseInt(request.getParameter("fix_id"));
			int lvlpay=Integer.parseInt(request.getParameter("lvlpay"));
			breakup=request.getParameterValues("breakup");
			payelement=request.getParameterValues("payelement");
			payvalue=request.getParameterValues("payvalue");
			paydrawn=request.getParameterValues("paydrawn");
			breaks=request.getParameterValues("breaks");
			
			//System.out.println(payelement);
			
			
			int i=0;
			int len=payelement.length;
			int paylength=payelement.length;
			
			String payold="";
			String remarks="";
			//System.out.println("type : "+type);
			//System.out.println("fix_id : "+fix_id);
			int cntEmp=0;
			
			try{
				String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
				PreparedStatement pspay=con.prepareStatement(sqlpay);
				ResultSet rese=pspay.executeQuery();
				while(rese.next()){
					cntEmp=rese.getInt("cnt");
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			
			if(cntEmp>0){

			 int comYear=0;
	         int comMonth=0;
			 try
			 {
				 String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
		     		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
		     		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
		        PreparedStatement psp=con.prepareStatement(sqlqry);
		        ResultSet rest=psp.executeQuery();
		        if(rest.next()){
		     	   comYear=rest.getInt("comYear");
		     	   comMonth=rest.getInt("comMonth");
		        }
			}
			 catch(Exception e){
				e.printStackTrace();
			}
	        
	       // comYear=2017;
	       // comMonth=5;
	        
			 if((comYear==syear && comMonth<=smonth) || (comYear<syear)) 
	          {
			
			
			try{
				if(fix_id==0){
				ps=con.prepareStatement("select max(PAY_FIXATION_ID) as payid from HRM_PAY_EMP_PAYFIX_MST_7TH" );
				rs=ps.executeQuery();
				if(rs.next())
					fix_id=rs.getInt("payid");
				ps=null;
				rs.close();
				
				fix_id=fix_id+1;
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    OFFICE_ID, " +
						"    PAY_BAND_OLD, " +
						"    PAY_FIX_ORDER_REF_NO, " +
						"    PAY_FIX_ORDER_REF_DATE, " +
						"    EFFECTIVE_FROM, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS, " +
						"    LEVEL_OF_PAY, " +
						"    BASIC_PAY, " +
						"    GRADE_PAY_ID, " +
						"    PAY_BAND_ID, " +
						"    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID" +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ? " +
						"  )"
                 );
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, office_id);
				ps.setString(4, payold);
				ps.setString(5,payfix_ref);
				ps.setString(6, payfix_date);
				ps.setObject(7, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
//				ps.setObject(7, eff_date,java.sql.Types.DATE);
				//ps.setString(7, eff_date);
				ps.setString(8,updatedby);
				ps.setString(9, "FR");
				ps.setString(10, remarks);
				ps.setInt(11, lvlpay);
				//ps.setString(11, purpose);
				ps.setInt(12, basic);
				ps.setString(13, grad_pay);
				ps.setString(14, payband);
				ps.setInt(15, type);
				ps.setString(15, purpose);
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				cnt=0;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX MST : "+e);
				}
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E01', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
                 );
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, basic);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "FR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				}
				
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN 1: "+e);
				}
				
				try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E02', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
                  );
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, special);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "FR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				ps=null;
				rs=null;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN2 : "+ e);
				}
				
				
				if(type==5){
					try{
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E03', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )"
                );
				ps.setInt(1, fix_id);
				ps.setInt(2, emp_id);
				ps.setInt(3, personal);	
				ps.setInt(4, office_id);				
				ps.setString(5,updatedby);
				ps.setString(6, "FR");
				ps.setString(7, remarks);		
				
				cnt=ps.executeUpdate();
				
				ps=null;
				rs=null;
					}
					catch(Exception e){
						System.out.println("ERROR INSERT FIX TRN3 : "+ e);
					}
				try{
				    ps=con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  ( " +
						"    PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_ID, " +
						"    PAY_ELEMENT_VALUE, " +
						"    OFFICE_ID, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REMARKS " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    'E04', " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ? " +
						"  )" );
					ps.setInt(1, fix_id);
					ps.setInt(2, emp_id);
					ps.setInt(3, personal5);	
					ps.setInt(4, office_id);				
					ps.setString(5,updatedby);
					ps.setString(6, "FR");
					ps.setString(7, remarks);		
					
					cnt=ps.executeUpdate();
					ps=null;
					rs=null;
				}
				catch(Exception e){
					System.out.println("ERROR INSERT FIX TRN4 : "+ e);
				}
				}
				
				
				}
				else
				{
					ps=null;
				    rs=null;
				    String sql="select PAY_FIXATION_ID  from HRM_PAY_EMP_PAYFIX_MST_7TH where PAY_FIXATION_ID="+ fix_id+" and employee_id="+emp_id;
				    //System.out.println(sql);
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next())
					{
						//System.out.println("*********************************Welcome*******************************");
						
						
						try{
							ps=null;
							rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_MST_7TH " +
								"SET EFFECTIVE_FROM      = ?, " +
								"  UPDATED_BY_USER_ID    = ?, " +
								"  UPDATED_DATE          = clock_timestamp() , " +
								"  PROCESS_FLOW_ID       = ?, " +
								"  BASIC_PAY             = ?, " +
								"  GRADE_PAY_ID          = ?, " +
								"  PAY_BAND_ID           = ?, " +
								"  LEVEL_OF_PAY = ? " +
								"WHERE PAY_FIXATION_ID   = ? "
                        );
						
						ps.setObject(1, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
//						ps.setObject(1, eff_date,java.sql.Types.DATE);
						//ps.setString(1, eff_date);
						ps.setString(2,updatedby);
						ps.setString(3, "FR");	
						ps.setInt(4, basic);
						ps.setString(5, grad_pay);
						ps.setString(6, payband);
						ps.setInt(7, lvlpay);
						//ps.setString(7, purpose);
						ps.setInt(8, fix_id);				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
						}
						
						catch(Exception e){
							System.out.println("ERROR UPDATE MST: "+e);
						}
						cnt=0;
						
						try{
							ps=null;
							rs=null;
						    ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E01' "
                        );
						
						ps.setInt(1, basic);					
						ps.setString(2,updatedby);
						ps.setString(3, "FR");			
						ps.setInt(4, fix_id);		
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
	                    }
						
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN1: "+e);
						}
						
						try{
							 ps=null;
							 rs=null;
						     ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E02' "
                              );
						
							ps.setInt(1, special);					
							ps.setString(2,updatedby);
							ps.setString(3, "FR");			
							ps.setInt(4, fix_id);							
							cnt=ps.executeUpdate();
							ps=null;
							rs=null;
	                    }
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN2: "+e);
						}
						if(type==5){
							
							
							try{
								ps=null;
								rs=null;
						        ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E03' "
                             );
							
							ps.setInt(1, personal);					
							ps.setString(2,updatedby);
							ps.setString(3, "FR");			
							ps.setInt(4, fix_id);
							cnt=ps.executeUpdate();
							ps=null;
							rs=null;
							}
							
							catch(Exception e){
								System.out.println("ERROR UPDATE TRN3: "+e);
							}
						try{
							ps=null;
							rs=null;
						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
								"SET PAY_ELEMENT_VALUE = ?, " +
								"  UPDATED_BY_USER_ID  = ?, " +
								"  UPDATED_DATE        = clock_timestamp() , " +
								"  PROCESS_FLOW_ID     = ? " +
								" WHERE PAY_FIXATION_ID = ? " +
								"AND PAY_ELEMENT_ID    = 'E04' "
);
						
						ps.setInt(1, personal5);					
						ps.setString(2,updatedby);
						ps.setString(3, "FR");			
						ps.setInt(4, fix_id);		
				
						cnt=ps.executeUpdate();
						ps=null;
						rs=null;
	}
						
						catch(Exception e){
							System.out.println("ERROR UPDATE TRN4: "+e);
						}
						}
						//System.out.println("*********************************end*******************************");
						
						
						
					}
				}
				
				
				try{
					ps=null;
				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAKUP_DETAILS   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
									
									ps.setInt(1, emp_id);
									ps.setInt(2, smonth);
									ps.setInt(3, syear);
									
									 cnt=ps.executeUpdate();
									 
				}
				
				catch(Exception e){
					System.out.println("ERROR DELETE BREAKUP: "+e);
				}
				
				
				try{
					ps=null;
				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
									
									ps.setInt(1, emp_id);
									ps.setInt(2, smonth);
									ps.setInt(3, syear);
									
									 cnt=ps.executeUpdate();
									 
				}
				
				catch(Exception e){
					System.out.println("ERROR DELETE PAYDRAWN: "+e);
				}
				
				
			
				
				for(int m=0;m<paydrawn.length;m++){
					try{
						ps=null;
				
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    SALARY_YEAR, " +
							"    SALARY_MONTH, " +
							"    REP_PERD_BREAKUP_SLNO, " +
							"    PAY_DRAWN ,PROCESS_FLOW_ID" +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?,? " +
							"  )" );
										
							ps.setInt(1, emp_id);
							ps.setInt(2, syear);
							ps.setInt(3, smonth);
							ps.setInt(4, Integer.parseInt(breaks[m]));
							ps.setString(5, paydrawn[m]);
							ps.setString(6, "FR");
							cnt=ps.executeUpdate();
										 
					}
					
					catch(Exception e){
						System.out.println("ERROR INSERT PAYDRAWN: "+e);
					}
				}
				
				
									}
									catch(Exception e){
										System.out.println("ERROR: "+e);
									}
									ps=null;
									cnt=0; 
									
//			while(i<paylength)
//			{
//				
//				int pay=i;
				for(int j=0;j<len;j++){
					//pay=pay+1;
				//	System.out.println("pay="+pay);
			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
					//System.out.println("i="+i);
					//System.out.println("breakup="+breakup[j]);
					//System.out.println("payelement="+payelement[j]);
					//System.out.println("payvalue="+payvalue[j]);
					try{
						ps=null;
						rs=null;
ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,OFFICE_ID  )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?)" );
					
					ps.setInt(1, emp_id);
					ps.setInt(2, smonth);
					ps.setInt(3, syear);
					ps.setInt(4, Integer.parseInt(breakup[j]));
					ps.setString(5, payelement[j]);
					ps.setInt(6, Integer.parseInt(payvalue[j]));
					ps.setString(7, updatedby);
					ps.setString(8, "FR");
					ps.setInt(9, office_id);
					 cnt=ps.executeUpdate();
				
					}
					catch(Exception e){
						System.out.println("ERROR: "+e);
					}
				}
//			i=i+len+1;	
//				
//			}
				
				
				try
				{
				    dedelement = request.getParameterValues("dedelement");
				    dedamt=request.getParameterValues("dedamt");
					br=request.getParameterValues("br");
					curinst=request.getParameterValues("curinst");
					totinst=request.getParameterValues("totinst");
					
				}
				catch(Exception e)
				{
					
				}
				for(int l=0;l<dedelement.length;l++)
				{

					//pay=pay+1;
				//	System.out.println("pay="+pay);
			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
					//System.out.println("i="+l);
					//System.out.println("breakup="+br[l]);
					//System.out.println("payelement="+dedelement[l]);
					//System.out.println("payvalue="+dedamt[l]);
					if(dedelement[l].equalsIgnoreCase("NO"))
					{
						System.out.println("No Element Found");
					}
					else
					{
					try{
						ps=null;
						rs=null;
                        ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,TOTAL_NO_INSTALMENTS,CURRENT_INST_NO ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?,?,?)" );
					
						ps.setInt(1, emp_id);
						ps.setInt(2, smonth);
						ps.setInt(3, syear);
						ps.setInt(4, Integer.parseInt(br[l]));
						ps.setString(5, dedelement[l]);
						ps.setInt(6, Integer.parseInt(dedamt[l]));
						ps.setString(7, updatedby);
						ps.setString(8, "FR");
						ps.setInt(9, Integer.parseInt(totinst[l]));
						ps.setInt(10, Integer.parseInt(curinst[l]));
						ps.setInt(11, office_id);
					    cnt=ps.executeUpdate();
				
					}
					catch(Exception e){
						System.out.println("ERROR: "+e);
					}
					}
				cnt++;
				}
	          }
			}
	         
	          else{

	  			
	  			
	  			try{
	  				if(fix_id==0){
	  				ps=con.prepareStatement("select max(PAY_FIXATION_ID) as payid from HRM_PAY_EMP_PAYFIX_MST" );
	  				rs=ps.executeQuery();
	  				if(rs.next())
	  					fix_id=rs.getInt("payid");
	  				ps=null;
	  				rs.close();
	  				
	  				fix_id=fix_id+1;
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_MST " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    OFFICE_ID, " +
	  						"    PAY_BAND_OLD, " +
	  						"    PAY_FIX_ORDER_REF_NO, " +
	  						"    PAY_FIX_ORDER_REF_DATE, " +
	  						"    EFFECTIVE_FROM, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS, " +
	  						"    PAY_FIX_PURPOSE_ID, " +
	  						"    BASIC_PAY, " +
	  						"    GRADE_PAY_ID, " +
	  						"    PAY_BAND_ID, " +
	  						"    APPLICABLE_PAY_COMMSN " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    to_date(?,'dd/mm/yyyy'), " +
	  						"    to_date(?,'dd/mm/yyyy'), " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"
	  );
	  				ps.setInt(1, fix_id);
	  				ps.setInt(2, emp_id);
	  				ps.setInt(3, office_id);
	  				ps.setString(4, payold);
	  				ps.setString(5,payfix_ref);
	  				ps.setString(6, payfix_date);
	  				ps.setObject(7, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
//	  				ps.setObject(7, eff_date,java.sql.Types.DATE);
	  				//ps.setString(7, eff_date);
	  				ps.setString(8,updatedby);
	  				ps.setString(9, "FR");
	  				ps.setString(10, remarks);
	  				//ps.setInt(11, Integer.parseInt(purpose));
	  				ps.setString(11, purpose);
	  				ps.setInt(12, basic);
	  				ps.setString(13, grad_pay);
	  				ps.setString(14, payband);
	  				ps.setInt(15, type);
	  				cnt=ps.executeUpdate();
	  				ps=null;
	  				rs=null;
	  				cnt=0;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX MST : "+e);
	  				}
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E01', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"
	  );
	  				ps.setInt(1, fix_id);
	  				ps.setInt(2, emp_id);
	  				ps.setInt(3, basic);	
	  				ps.setInt(4, office_id);				
	  				ps.setString(5,updatedby);
	  				ps.setString(6, "FR");
	  				ps.setString(7, remarks);		
	  				
	  				cnt=ps.executeUpdate();
	  				ps=null;
	  				rs=null;
	  				}
	  				
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN 1: "+e);
	  				}
	  				
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E02', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"
	  );
	  				ps.setInt(1, fix_id);
	  				ps.setInt(2, emp_id);
	  				ps.setInt(3, special);	
	  				ps.setInt(4, office_id);				
	  				ps.setString(5,updatedby);
	  				ps.setString(6, "FR");
	  				ps.setString(7, remarks);		
	  				
	  				cnt=ps.executeUpdate();
	  				ps=null;
	  				rs=null;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN2 : "+ e);
	  				}
	  				
	  				
	  				if(type==5){
	  					try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E03', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"
	  );
	  				ps.setInt(1, fix_id);
	  				ps.setInt(2, emp_id);
	  				ps.setInt(3, personal);	
	  				ps.setInt(4, office_id);				
	  				ps.setString(5,updatedby);
	  				ps.setString(6, "FR");
	  				ps.setString(7, remarks);		
	  				
	  				cnt=ps.executeUpdate();
	  				
	  				ps=null;
	  				rs=null;
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR INSERT FIX TRN3 : "+ e);
	  					}
	  				try{
	  				ps=con.prepareStatement("INSERT " +
	  						"INTO HRM_PAY_EMP_PAYFIX_TRN " +
	  						"  ( " +
	  						"    PAY_FIXATION_ID, " +
	  						"    EMPLOYEE_ID, " +
	  						"    PAY_ELEMENT_ID, " +
	  						"    PAY_ELEMENT_VALUE, " +
	  						"    OFFICE_ID, " +
	  						"    UPDATED_BY_USER_ID, " +
	  						"    UPDATED_DATE, " +
	  						"    PROCESS_FLOW_ID, " +
	  						"    REMARKS " +
	  						"  ) " +
	  						"  VALUES " +
	  						"  ( " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    'E04', " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    ?, " +
	  						"    clock_timestamp(), " +
	  						"    ?, " +
	  						"    ? " +
	  						"  )"
	  );
	  				ps.setInt(1, fix_id);
	  				ps.setInt(2, emp_id);
	  				ps.setInt(3, personal5);	
	  				ps.setInt(4, office_id);				
	  				ps.setString(5,updatedby);
	  				ps.setString(6, "FR");
	  				ps.setString(7, remarks);		
	  				
	  				cnt=ps.executeUpdate();
	  				ps=null;
	  				rs=null;
	  				}
	  				catch(Exception e){
	  					System.out.println("ERROR INSERT FIX TRN4 : "+ e);
	  				}
	  				}
	  				
	  				
	  				}
	  				else
	  				{
	  				
	  					ps=null;
	  				rs=null;
	  				String sql="select PAY_FIXATION_ID  from HRM_PAY_EMP_PAYFIX_MST where PAY_FIXATION_ID="+ fix_id+" and employee_id="+emp_id;
	  				//System.out.println(sql);
	  					ps=con.prepareStatement(sql);
	  					rs=ps.executeQuery();
	  					if(rs.next())
	  					{
	  						//System.out.println("*********************************Welcome*******************************");
	  						
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_MST " +
	  								"SET EFFECTIVE_FROM      = ?, " +
	  								"  UPDATED_BY_USER_ID    = ?, " +
	  								"  UPDATED_DATE          = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID       = ?, " +
	  								"  BASIC_PAY             = ?, " +
	  								"  GRADE_PAY_ID          = ?, " +
	  								"  PAY_BAND_ID           = ?, " +
	  								"  PAY_FIX_PURPOSE_ID = ? " +
	  								"WHERE PAY_FIXATION_ID   = ? "
	                         );
	  						ps.setObject(1, new SimpleDateFormat("dd/MM/yyyy").parse(eff_date),java.sql.Types.DATE);
	  						//ps.setObject(1, eff_date,java.sql.Types.DATE);
	  						//ps.setString(1, eff_date);
	  						ps.setString(2,updatedby);
	  						ps.setString(3, "FR");	
	  						ps.setInt(4, basic);
	  						ps.setString(5, grad_pay);
	  						ps.setString(6, payband);
	  						//ps.setInt(7, Integer.parseInt(purpose));		
	  						ps.setString(7, purpose);
	  						ps.setInt(8, fix_id);	
	  				
	  						cnt=ps.executeUpdate();
	  						ps=null;
	  						rs=null;
	  						}
	  						
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE MST: "+e);
	  						}
	  						cnt=0;
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E01' "
	  );
	  						
	  						ps.setInt(1, basic);					
	  						ps.setString(2,updatedby);
	  						ps.setString(3, "FR");			
	  						ps.setInt(4, fix_id);		
	  				
	  						cnt=ps.executeUpdate();
	  						ps=null;
	  						rs=null;
	  	}
	  						
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN1: "+e);
	  						}
	  						
	  						try{
	  							ps=null;
	  							rs=null;
	  						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E02' "
	  );
	  						
	  						ps.setInt(1, special);					
	  						ps.setString(2,updatedby);
	  						ps.setString(3, "FR");			
	  						ps.setInt(4, fix_id);		
	  				
	  						cnt=ps.executeUpdate();
	  						ps=null;
	  						rs=null;
	  						
	  						
	  	}
	  						
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN2: "+e);
	  						}
	  						if(type==5){
	  							
	  							
	  							try{
	  								ps=null;
	  								rs=null;
	  						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E03' "
	                        );
	  						
	  						ps.setInt(1, personal);					
	  						ps.setString(2,updatedby);
	  						ps.setString(3, "FR");			
	  						ps.setInt(4, fix_id);		
	  				
	  						cnt=ps.executeUpdate();
	  						ps=null;
	  						rs=null;
	  							}
	  							
	  							catch(Exception e){
	  								System.out.println("ERROR UPDATE TRN3: "+e);
	  							}
	  						try{
	  							ps=null;
	  							rs=null;
	  						ps=con.prepareStatement("UPDATE HRM_PAY_EMP_PAYFIX_TRN " +
	  								"SET PAY_ELEMENT_VALUE = ?, " +
	  								"  UPDATED_BY_USER_ID  = ?, " +
	  								"  UPDATED_DATE        = clock_timestamp() , " +
	  								"  PROCESS_FLOW_ID     = ? " +
	  								" WHERE PAY_FIXATION_ID = ? " +
	  								"AND PAY_ELEMENT_ID    = 'E04' "
	  );
	  						
	  						ps.setInt(1, personal5);					
	  						ps.setString(2,updatedby);
	  						ps.setString(3, "FR");			
	  						ps.setInt(4, fix_id);		
	  				
	  						cnt=ps.executeUpdate();
	  						ps=null;
	  						rs=null;
	  	}
	  						
	  						catch(Exception e){
	  							System.out.println("ERROR UPDATE TRN4: "+e);
	  						}
	  						}
	  						System.out.println("*********************************end*******************************");
	  						
	  						
	  						
	  					}
	  				}
	  				
	  				
	  				try{
	  					ps=null;
	  				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_BREAKUP_DETAILS   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
	  									
	  									ps.setInt(1, emp_id);
	  									ps.setInt(2, smonth);
	  									ps.setInt(3, syear);
	  									
	  									 cnt=ps.executeUpdate();
	  									 
	  				}
	  				
	  				catch(Exception e){
	  					System.out.println("ERROR DELETE BREAKUP: "+e);
	  				}
	  				
	  				
	  				try{
	  					ps=null;
	  				ps=con.prepareStatement("DELETE FROM HRM_PAY_EMP_REP_PERD_PAYDRAWN   where   EMPLOYEE_ID=? and SALARY_MONTH=?  and SALARY_YEAR=?" );
	  									
	  									ps.setInt(1, emp_id);
	  									ps.setInt(2, smonth);
	  									ps.setInt(3, syear);
	  									
	  									 cnt=ps.executeUpdate();
	  									 
	  				}
	  				
	  				catch(Exception e){
	  					System.out.println("ERROR DELETE PAYDRAWN: "+e);
	  				}
	  				
	  				
	  			
	  				
	  				for(int m=0;m<paydrawn.length;m++){
	  					try{
	  						ps=null;
	  				
	  					ps=con.prepareStatement("INSERT " +
	  							"INTO HRM_PAY_EMP_REP_PERD_PAYDRAWN " +
	  							"  ( " +
	  							"    EMPLOYEE_ID, " +
	  							"    SALARY_YEAR, " +
	  							"    SALARY_MONTH, " +
	  							"    REP_PERD_BREAKUP_SLNO, " +
	  							"    PAY_DRAWN ,PROCESS_FLOW_ID" +
	  							"  ) " +
	  							"  VALUES " +
	  							"  ( " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?, " +
	  							"    ?,? " +
	  							"  )"
	  );
	  										
	  										ps.setInt(1, emp_id);
	  										ps.setInt(2, syear);
	  										ps.setInt(3, smonth);
	  										ps.setInt(4, Integer.parseInt(breaks[m]));
	  										ps.setString(5, paydrawn[m]);
	  										ps.setString(6, "FR");
	  										 cnt=ps.executeUpdate();
	  										 
	  					}
	  					
	  					catch(Exception e){
	  						System.out.println("ERROR INSERT PAYDRAWN: "+e);
	  					}
	  				}
	  				
	  				
	  									}
	  									catch(Exception e){
	  										System.out.println("ERROR: "+e);
	  									}
	  									ps=null;
	  									cnt=0; 
	  									
//	  			while(i<paylength)
//	  			{
//	  				
//	  				int pay=i;
	  				for(int j=0;j<len;j++){
	  					//pay=pay+1;
	  				//	System.out.println("pay="+pay);
	  			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
	  					//System.out.println("i="+i);
	  					//System.out.println("breakup="+breakup[j]);
	  					//System.out.println("payelement="+payelement[j]);
	  					//System.out.println("payvalue="+payvalue[j]);
	  					try{
	  						ps=null;
	  						rs=null;
	  ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,OFFICE_ID  )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?)" );
	  					
	  					ps.setInt(1, emp_id);
	  					ps.setInt(2, smonth);
	  					ps.setInt(3, syear);
	  					ps.setInt(4, Integer.parseInt(breakup[j]));
	  					ps.setString(5, payelement[j]);
	  					ps.setInt(6, Integer.parseInt(payvalue[j]));
	  					ps.setString(7, updatedby);
	  					ps.setString(8, "FR");
	  					ps.setInt(9, office_id);
	  					 cnt=ps.executeUpdate();
	  				
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR: "+e);
	  					}
	  				}
//	  			i=i+len+1;	
//	  				
//	  			}
	  				
	  				
	  				try
	  				{
	  				    dedelement = request.getParameterValues("dedelement");
	  				    dedamt=request.getParameterValues("dedamt");
	  					br=request.getParameterValues("br");
	  					curinst=request.getParameterValues("curinst");
	  					totinst=request.getParameterValues("totinst");
	  					
	  				}
	  				catch(Exception e)
	  				{
	  					
	  				}
	  				for(int l=0;l<dedelement.length;l++)
	  				{

	  					//pay=pay+1;
	  				//	System.out.println("pay="+pay);
	  			//		System.out.println("payelement="+payelement[i] + "        "+"break="+breakup[j]+ "        "+ "payvalue="+payelement[i+j+1]);
	  					//System.out.println("i="+l);
	  					//System.out.println("breakup="+br[l]);
	  					//System.out.println("payelement="+dedelement[l]);
	  					//System.out.println("payvalue="+dedamt[l]);
	  					if(dedelement[l].equalsIgnoreCase("NO"))
	  					{
	  						System.out.println("No Element Found");
	  					}
	  					else
	  					{
	  					try{
	  						ps=null;
	  						rs=null;
	  ps=con.prepareStatement("INSERT  INTO HRM_PAY_EMP_BREAKUP_DETAILS   (     EMPLOYEE_ID,     SALARY_MONTH,     SALARY_YEAR,     BREAKUP_SLNO,     PAYELEMENT_ID,     PAY_AMOUNT, UPDATED_BY_USER_ID , UPDATED_DATE ,  PROCESS_FLOW_ID,TOTAL_NO_INSTALMENTS,CURRENT_INST_NO ,OFFICE_ID )   VALUES   (     ?,     ?,     ?,     ?,     ?,     ? ,  ?, clock_timestamp() ,?,?,?,?)" );
	  					
	  					ps.setInt(1, emp_id);
	  					ps.setInt(2, smonth);
	  					ps.setInt(3, syear);
	  					ps.setInt(4, Integer.parseInt(br[l]));
	  					ps.setString(5, dedelement[l]);
	  					ps.setInt(6, Integer.parseInt(dedamt[l]));
	  					ps.setString(7, updatedby);
	  					ps.setString(8, "FR");
	  					ps.setInt(9, Integer.parseInt(totinst[l]));
	  					ps.setInt(10, Integer.parseInt(curinst[l]));
	  					ps.setInt(11, office_id);
	  					 cnt=ps.executeUpdate();
	  				
	  					}
	  					catch(Exception e){
	  						System.out.println("ERROR: "+e);
	  					}
	  					}
	  				cnt++;
	  				}
	  	          
	          }
	        	  
				
			if(cnt>0)
			    xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
			xml=xml+"</response>";
		}
		

		out.println(xml);
		System.out.println(xml);
		out.close();

	}

	
}