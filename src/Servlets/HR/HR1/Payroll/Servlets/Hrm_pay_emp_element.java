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

public class Hrm_pay_emp_element extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	

	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	@SuppressWarnings("null")
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		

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
			String sql="SELECT   REP_PERD_BREAKUP_SLNO ,to_char(FROM_DATE,'DD/MM/YYYY') ||  '  -  '  ||to_char(TO_DATE,'DD/MM/YYYY')  AS PERD FROM HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+employee+" and salary_year="+syear +" and salary_month="+smonth;
			Statement stmt=con.createStatement();
			ResultSet rst=stmt.executeQuery(sql);
			while(rst.next())
			{
				xml+="<record>";
				xml+="<breakup>"+rst.getInt("REP_PERD_BREAKUP_SLNO")+"</breakup>";
				xml+="<period>"+rst.getString("PERD")+"</period>";
				xml+="</record>";
			}
			xml+="</response>";
			
			
			}
			catch(SQLException e)
			{
				System.out.println(e);
			}
			
			
			
		}
		else if(command.equalsIgnoreCase("Add"))
		{

			String[] elements = null;
			ArrayList<String> elemid = new ArrayList<String>();
			ArrayList<String> eletypeid = new ArrayList<String>();
			ArrayList<Integer> elevalue=new ArrayList<Integer>();
			xml = "<response><command>Add</command>";
			int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); 
			String txtPayEleType = request.getParameter("txtPayEleType"); 
			String txtPayEleSub = request.getParameter("txtPayEleSub"); 
			int pay_breakup=Integer.parseInt(request.getParameter("pay_breakup"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String Strtotal = request.getParameter("Strtotal"); 
			int acc_unit_id=Integer.parseInt(request.getParameter("acc_unit_id"));
			int acc_office_code=Integer.parseInt(request.getParameter("office_id"));
			
		//	System.out.println("Strtotal" + Strtotal);
			if (Strtotal.equalsIgnoreCase("dataempty"))
			{
				
				try {
					ps = con.prepareStatement("DELETE " 
							+"FROM HRM_PAY_EMP_APPLICABLE_ELEMENT " 
							+"WHERE EMPLOYEE_ID        =? " 
							+"AND SALARY_YEAR          =? " 
							+"AND SALARY_MONTH         =? " 
							+"AND REP_PERD_BREAKUP_SLNO=?"
							+"AND PROCESS_FLOW_ID <>'FR' "
							+"AND PAY_ELEMENT_ID   IN " +
							"  (SELECT PAY_ELEMENT_ID " +
							"  FROM HRM_PAY_ELEMENTS_MST " +
							"  WHERE ELEMENT_SUB_TYPE=? " +
							"  )");
							
					ps.setInt(1, txtEmployeeid);
					ps.setInt(2, syear);
					ps.setInt(3,smonth);
					ps.setInt(4,pay_breakup);
					ps.setString(5, txtPayEleSub);
					ps.executeUpdate();
					ps.close();
				
					if(txtPayEleType.equalsIgnoreCase("E"))
						 
					 {
					 try
					 {
					 if(txtPayEleSub.equalsIgnoreCase("PAY"))
					 {
						 String sql1="DELETE  " 
			                   +"FROM HRM_PAY_ELIGIBLE_PAY " 
			                   +" WHERE employee_id          = "+txtEmployeeid 
			                   +" AND salary_year            = "+syear 
			                   +" AND salary_month           = "+smonth 
			                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
						 +"AND PROCESS_FLOW_ID <>'FR' ";
						 
						// System.out.println("SQL "+sql1);
						 Statement stmtt=con.createStatement();
						 stmtt.executeQuery(sql1);
					 }
					 else if(txtPayEleSub.equalsIgnoreCase("ALW"))
					 {
						 String sql1="DELETE  " 
			                   +"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
			                   +" WHERE employee_id          = "+txtEmployeeid 
			                   +" AND salary_year            = "+syear 
			                   +" AND salary_month           = "+smonth 
			                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
						 +"AND PROCESS_FLOW_ID <>'FR' ";
						 
						// System.out.println("SQL "+sql1);
						 Statement stmtt=con.createStatement();
						 stmtt.executeQuery(sql1);
						 
					 
					 
					 }
					 
					 
					 }
					 catch(Exception e)
					 {
						 System.out.println(e);
					 }
					 
					 
					 
					 
					 }
					
					
					
					
					xml = xml + "<flag>success</flag>";

				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					xml = xml + "<flag>failure</flag>";
				}
				xml = xml + "</response>";
			} 
			else {
				elements = Strtotal.split(",");
			
			int nn = elements.length;
		

			try {
				ps = con.prepareStatement("DELETE " 
						+"FROM HRM_PAY_EMP_APPLICABLE_ELEMENT " 
						+"WHERE EMPLOYEE_ID        =? " 
						+"AND SALARY_YEAR          =? " 
						+"AND SALARY_MONTH         =? " 
						+"AND REP_PERD_BREAKUP_SLNO=?"
						+"AND PROCESS_FLOW_ID <>'FR' "
						+"AND PAY_ELEMENT_ID   IN " +
						"  (SELECT PAY_ELEMENT_ID " +
						"  FROM HRM_PAY_ELEMENTS_MST " +
						"  WHERE ELEMENT_SUB_TYPE=? " +
						"  )");
				ps.setInt(1, txtEmployeeid);
				ps.setInt(2, syear);
				ps.setInt(3,smonth);
				ps.setInt(4,pay_breakup);
				ps.setString(5, txtPayEleSub);
				ps.executeUpdate();
				ps.close();
				

			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			 if(txtPayEleType.equalsIgnoreCase("E"))
				 
			 {
			 try
			 {
			 if(txtPayEleSub.equalsIgnoreCase("PAY"))
			 {
				 String sql1="DELETE  " 
	                   +"FROM HRM_PAY_ELIGIBLE_PAY " 
	                   +" WHERE employee_id          = "+txtEmployeeid 
	                   +" AND salary_year            = "+syear 
	                   +" AND salary_month           = "+smonth 
	                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
				       +"AND PROCESS_FLOW_ID <>'FR' ";
				 
				// System.out.println("SQL "+sql1);
				 Statement stmtt=con.createStatement();
				 stmtt.executeQuery(sql1);
			 }
			 else if(txtPayEleSub.equalsIgnoreCase("ALW"))
			 {
				 String sql1="DELETE  " 
	                   +"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
	                   +" WHERE employee_id          = "+txtEmployeeid 
	                   +" AND salary_year            = "+syear 
	                   +" AND salary_month           = "+smonth 
	                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
				       +"AND PROCESS_FLOW_ID <>'FR' ";
				  
				// System.out.println("SQL "+sql1);
				 Statement stmtt=con.createStatement();
				 stmtt.executeQuery(sql1);
				 
			 
			 
			 }
			 
			 
			 }
			 catch(Exception e)
			 {
				 System.out.println(e);
			 }
			 
			 
			 
			 
			 }
			
			
			
			
			
			
			
			
			
			
			
			
			for (int i = 0; i < nn; i++) {
		
				String tempstri = elements[i].toString();
				String[] e = tempstri.split("-");
				elemid.add(e[0].substring(0, 3));
				eletypeid.add(e[1]);
				elevalue.add(Integer.parseInt(e[2]));
				
			}

		

			int val = 0;
			Iterator elemid_i = elemid.iterator();
			Iterator eletypeid_i = eletypeid.iterator();
            Iterator payelevalue=elevalue.iterator();
          
			try {
				while (elemid_i.hasNext()) {
					String id = (String) elemid_i.next();
					String id_val = (String) eletypeid_i.next();
					int  payvalue=(Integer)payelevalue.next();

					pss = con.prepareStatement("select count(EMPLOYEE_ID) as cnt from HRM_PAY_EMP_APPLICABLE_ELEMENT where EMPLOYEE_ID="+txtEmployeeid+" AND SALARY_YEAR="+syear+" AND SALARY_MONTH="+smonth+" AND  PAY_ELEMENT_ID='"
									+ id + "'  and REP_PERD_BREAKUP_SLNO="+pay_breakup);
					rss = pss.executeQuery();
					
					int vall = 0;
					if (rss.next()) {

						vall = rss.getInt(1);
					

					}
					String fromdate="";
					Statement stmt1=con.createStatement();
					 String datesql="SELECT employee_id,  salary_year,  salary_month,  rep_perd_breakup_slno,  to_char(from_date,   'dd/mm/yyyy') AS from_date, "+
                  "associated_pay_process_id FROM hrm_pay_emp_rep_perd_breakup WHERE salary_year = "+syear+"  AND salary_month = "+smonth+"  AND rep_perd_breakup_slno = "+pay_breakup;
					ResultSet rst=stmt1.executeQuery(datesql);
					if(rst.next())
						 fromdate=rst.getString("from_date");
					
					//System.out.println("from date "+fromdate);
					
					if (vall == 0) {
						
						String sql="insert into HRM_PAY_EMP_APPLICABLE_ELEMENT(employee_id,pay_element_id,  PAY_ELEMENT_VALUE_TYPE,SALARY_YEAR,  SALARY_MONTH,  REP_PERD_BREAKUP_SLNO, ACCOUNTING_UNIT_ID,  ACCOUNTING_FOR_OFFICE_ID,  DATE_EFFECT_FROM, PAY_ELEMENT_VALUE,updated_by_user_id,updated_date,process_flow_id) values "
							+ "('"
							+ txtEmployeeid
							+ "','"
							+ id
							+ "','"
							+ id_val
							+ "','"
							+syear
							+ "','"
							+smonth
							+ "','"
							+pay_breakup
							+ "','"
							+acc_unit_id
							+ "','"
							+acc_office_code
							+ "',to_date('"
							+fromdate
							+ "','dd/mm/yyyy'),'"
							+payvalue
							+ "','"
							+ updatedby
							+ "',clock_timestamp(),'CR')";
						
						System.out.println("sql statement "+sql);
						
						ps = con.prepareStatement(sql);
						
						ps.executeUpdate();
					} else {
						
					}
					int mslno=0;
					Statement stm=null,stmt=null;
					ResultSet set=null,set1=null;
					 stmt=con.createStatement();
					 if(txtPayEleType.equalsIgnoreCase("E"))
					 
					 {
					 
					 if(txtPayEleSub.equalsIgnoreCase("PAY"))
					 {
						
						 
						 
						 
						 
					String sql="SELECT COUNT(*) AS total " 
                   +"FROM HRM_PAY_ELIGIBLE_PAY " 
                   +" WHERE employee_id          = "+txtEmployeeid 
                   +" AND salary_year            = "+syear 
                   +" AND salary_month           = "+smonth 
                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
                   +" AND PAY_ELEMENT_ID='"+id+"'";
					System.out.println(sql);
					 set=stmt.executeQuery(sql);
					 
					
					while(set.next())
					         mslno=set.getInt("total");
					 }
					 else if(txtPayEleSub.equalsIgnoreCase("ALW"))
					 {
						 
						 
						 
						 
						 
						 String sql="SELECT COUNT(*) AS total " 
			                   +"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
			                   +" WHERE employee_id          = "+txtEmployeeid 
			                   +" AND salary_year            = "+syear 
			                   +" AND salary_month           = "+smonth 
			                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
			                   +" AND PAY_ELEMENT_ID='"+id+"'";
								 set=stmt.executeQuery(sql);
								 System.out.println(sql);
								
								while(set.next())
								         mslno=set.getInt("total");
					 }
					 
					 
					 System.out.println("number"+mslno);
					 
				if(mslno>0){
					
				   
					
				
						
					}
				else
				{
					
					
					
					if(txtPayEleSub.equalsIgnoreCase("PAY"))
					{
					 stm = con.createStatement();
					String sql2="INSERT " 
					+"INTO HRM_PAY_ELIGIBLE_PAY " 
					+"  ( " 
					+"    EMPLOYEE_ID, " 
					+"    SALARY_YEAR, " 
					+"    SALARY_MONTH, " 
					+"    ATTENDANCE_BREAKUP_SLNO, " 
					+"    PAY_ELEMENT_ID, " 
					+"    PAY_ELEMENT_VALUE, " 
					+"    UPDATED_BY_USER_ID, " 
					+"    UPDATED_DATE, " 
					+"    PROCESS_FLOW_ID " 
					+"  ) " 
					+"  VALUES " 
					+"  ( " 
					+"    "+txtEmployeeid+", " 
					+"   "+syear+", " 
					+"    "+smonth+", " 
					+"    "+pay_breakup+", " 
					+"    '"+id+"', " 
					+"    "+payvalue+", " 
					+"    '"+updatedby+"', " 
					+"    clock_timestamp(), " 
					+"    'CR' " 
					+"  )";
					
					
					System.out.println(sql2);
                  set1=stm.executeQuery(sql2);
				  }
					else if(txtPayEleSub.equalsIgnoreCase("ALW"))
					{
						stm=con.createStatement();
						String sql2="INSERT " 
						+"INTO HRM_PAY_ELIGIBLE_ALLOWANCES " 
						+"  ( " 
						+"    EMPLOYEE_ID, " 
						+"    SALARY_YEAR, " 
						+"    SALARY_MONTH, " 
						+"    ATTENDANCE_BREAKUP_SLNO, " 
						+"    PAY_ELEMENT_ID, " 
						+"    PAY_ELEMENT_VALUE, " 
						+"    UPDATED_BY_USER_ID, " 
						+"    UPDATED_DATE, " 
						+"    PROCESS_FLOW_ID, " 
						+"    REMARKS " 
						+"  ) " 
						+"  VALUES " 
						+"  ( " 
						+"    "+txtEmployeeid+", " 
						+"   "+syear+", " 
						+"    "+smonth+", " 
						+"    "+pay_breakup+", " 
						+"    '"+id+"', " 
						+"    "+payvalue+", " 
						+"    '"+updatedby+"', " 
						+"    clock_timestamp(), " 
						+"    'CR', " 
						+"     'test'"
						+"  )";
						System.out.println(sql2);
						  set1=stm.executeQuery(sql2);
						
					}
					
					
				}
					
					 }
					 else if(txtPayEleType.equalsIgnoreCase("D"))
					 {
						 
						 
						 
					
						String sql="SELECT COUNT(*) AS total " 
	                   +"FROM HRM_PAY_ELIGIBLE_DEDUCTIONS " 
	                   +" WHERE employee_id          = "+txtEmployeeid 
	                   +" AND salary_year            = "+syear 
	                   +" AND salary_month           = "+smonth 
	                   +" AND ATTENDANCE_BREAKUP_SLNO= "+pay_breakup
	                   +" AND PAY_ELEMENT_ID='"+id+"'";
						System.out.println(sql);
						 set=stmt.executeQuery(sql);
						 
						
						while(set.next())
						         mslno=set.getInt("total");
						
						if(mslno>0)
						{
						
						}
						else
						{
							stm=con.createStatement();
							String sql2="INSERT " 
							+"INTO HRM_PAY_ELIGIBLE_DEDUCTIONS " 
							+"  ( " 
							+"    EMPLOYEE_ID, " 
							+"    SALARY_YEAR, " 
							+"    SALARY_MONTH, " 
							+"    ATTENDANCE_BREAKUP_SLNO, " 
							+"    PAY_ELEMENT_ID, " 
							+"    PAY_ELEMENT_VALUE, " 
							+"    UPDATED_BY_USER_ID, " 
							+"    UPDATED_DATE, " 
							+"    PROCESS_FLOW_ID " 
							 
							+"  ) " 
							+"  VALUES " 
							+"  ( " 
							+"    "+txtEmployeeid+", " 
							+"   "+syear+", " 
							+"    "+smonth+", " 
							+"    "+pay_breakup+", " 
							+"    '"+id+"', " 
							+"    "+payvalue+", " 
							+"    '"+updatedby+"', " 
							+"    clock_timestamp(), " 
							+"    'CR' " 
						
							+"  )";
							  set1=stm.executeQuery(sql2);
						}
						 
					 }
						 
						 
						 
						 
					
					
					
					

				}

			
				xml = xml + "<flag>success</flag>";

			}
				
				
			catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
		
			xml = xml + "</response>";
			

		
		
		
			}
		}
	
		else if(command.equalsIgnoreCase("validate"))
		{

			String[] elements = null;
			ArrayList<String> elemid = new ArrayList<String>();
			ArrayList<String> eletypeid = new ArrayList<String>();
			ArrayList<Integer> elevalue=new ArrayList<Integer>();
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String txtPayEleType = request.getParameter("txtPayEleType"); // 1
			String txtPayEleSub = request.getParameter("txtPayEleSub"); // 1
			String Strtotal = request.getParameter("Strtotal"); // 1
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			int breakup=Integer.parseInt(request.getParameter("breakup"));
			if (Strtotal == "dataempty") {

			} else {
				elements = Strtotal.split(",");
			}
			int nn = elements.length;
	
			for (int i = 0; i < nn; i++) {
				
				String tempstri = elements[i].toString();

				String[] e = tempstri.split("-");

		
				elemid.add(e[0].substring(0, 3));
				eletypeid.add(e[1]);
				elevalue.add(Integer.parseInt(e[2]));
			}
			xml = "<response><command>validate</command>";
			int val = 0;
			Iterator elemid_i = elemid.iterator();
			Iterator eletypeid_i = eletypeid.iterator();
			

			
            Iterator payelevalue=elevalue.iterator();
			
			
			
			
			
			
			
			
			
			
			try {

				while (elemid_i.hasNext()) {
					//System.out.print("loop exe");
					String id = (String) elemid_i.next();
					String id_val = (String) eletypeid_i.next();
					
					
					
				
					int  payvalue=(Integer)payelevalue.next();

					ps = con
							.prepareStatement("update HRM_PAY_EMP_APPLICABLE_ELEMENT set  process_flow_id='FR',updated_date=clock_timestamp(),updated_by_user_id='"
									+ updatedby
									+ "' where EMPLOYEE_ID='"
									+ txtEmployeeid
									+" '   AND  SALARY_YEAR='"
									+ syear
									+" '   AND SALARY_MONTH='"
									+ smonth
									+" '    AND REP_PERD_BREAKUP_SLNO= '"
									+ breakup
									+ "' and PAY_ELEMENT_ID='"
									+ id + "' ");
					
					ps.executeUpdate();
					
					
					
					int mslno=0;
					Statement stm=null,stmt=null;
					ResultSet set=null,set1=null;
					 stmt=con.createStatement();
					 if(txtPayEleType.equalsIgnoreCase("E"))
					 
					 {
					 
					 if(txtPayEleSub.equalsIgnoreCase("PAY"))
					 {
						
						 
						 
						 
						 
					String sql="SELECT COUNT(*) AS total " 
                   +"FROM HRM_PAY_ELIGIBLE_PAY " 
                   +" WHERE employee_id          = "+txtEmployeeid 
                   +" AND salary_year            = "+syear 
                   +" AND salary_month           = "+smonth 
                   +" AND ATTENDANCE_BREAKUP_SLNO= "+breakup
                   +" AND PAY_ELEMENT_ID='"+id+"'";
					System.out.println(sql);
					 set=stmt.executeQuery(sql);
					 
					
					while(set.next())
					         mslno=set.getInt("total");
					 }
					 else if(txtPayEleSub.equalsIgnoreCase("ALW"))
					 {
						 
						 
						 
						 
						 
						 String sql="SELECT COUNT(*) AS total " 
			                   +"FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
			                   +" WHERE employee_id          = "+txtEmployeeid 
			                   +" AND salary_year            = "+syear 
			                   +" AND salary_month           = "+smonth 
			                   +" AND ATTENDANCE_BREAKUP_SLNO= "+breakup
			                   +" AND PAY_ELEMENT_ID='"+id+"'";
								 set=stmt.executeQuery(sql);
								 System.out.println(sql);
								
								while(set.next())
								         mslno=set.getInt("total");
					 }
					 
					 
					 System.out.println("number"+mslno);
					 
				if(mslno>0){
					
				    if(txtPayEleSub.equalsIgnoreCase("PAY"))
					{
				    	stm=con.createStatement();
				    	String sql3="UPDATE HRM_PAY_ELIGIBLE_PAY " 
				    	+"SET  " 
				    	+"  PAY_ELEMENT_VALUE         = "+payvalue+", " 
				    	+"  UPDATED_BY_USER_ID        ='"+updatedby+"', " 
				    	+"  UPDATED_DATE              = clock_timestamp(), " 
				    	+"  PROCESS_FLOW_ID           = 'FR' " 
				    	+" WHERE EMPLOYEE_ID           =  "+ txtEmployeeid
				    	+" AND SALARY_YEAR             =  " +syear
				    	+" AND SALARY_MONTH            =  " +smonth
				    	+" AND ATTENDANCE_BREAKUP_SLNO = "+breakup
				    	+" AND PAY_ELEMENT_ID          = '"+id+"'";;
				    	System.out.println(sql3);
				    	  set1=stm.executeQuery(sql3);
				    	
					}
				    else if(txtPayEleSub.equalsIgnoreCase("ALW"))
					{
				    	stm=con.createStatement();
				    	String sql3="UPDATE HRM_PAY_ELIGIBLE_ALLOWANCES " 
				    	+"SET  " 
				    	+"  PAY_ELEMENT_VALUE         = "+payvalue+", " 
				    	+"  UPDATED_BY_USER_ID        ='"+updatedby+"', " 
				    	+"  UPDATED_DATE              = clock_timestamp(), " 
				    	+"  PROCESS_FLOW_ID           = 'FR' " 
				    	+" WHERE EMPLOYEE_ID           =  "+ txtEmployeeid
				    	+" AND SALARY_YEAR             =  " +syear
				    	+" AND SALARY_MONTH            =  " +smonth
				    	+" AND ATTENDANCE_BREAKUP_SLNO = "+breakup
				    	+" AND PAY_ELEMENT_ID          = '"+id+"'";
				    	  set1=stm.executeQuery(sql3);
					}
					
					
					
					
				
						
					}
				
					
					
				}
					
					
					 else if(txtPayEleType.equalsIgnoreCase("D"))
					 {
						 
						 
						 
					
						String sql="SELECT COUNT(*) AS total " 
	                   +"FROM HRM_PAY_ELIGIBLE_DEDUCTIONS " 
	                   +" WHERE employee_id          = "+txtEmployeeid 
	                   +" AND salary_year            = "+syear 
	                   +" AND salary_month           = "+smonth 
	                   +" AND ATTENDANCE_BREAKUP_SLNO= "+breakup
	                   +" AND PAY_ELEMENT_ID='"+id+"'";
						System.out.println(sql);
						 set=stmt.executeQuery(sql);
						 
						
						while(set.next())
						         mslno=set.getInt("total");
						
						if(mslno>0)
						{
							stm=con.createStatement();
					    	String sql3="UPDATE HRM_PAY_ELIGIBLE_DEDUCTIONS " 
					    	+" SET  " 
					    	+"  PAY_ELEMENT_VALUE         = "+payvalue+", " 
					    	+"  UPDATED_BY_USER_ID        ='"+updatedby+"', " 
					    	+"  UPDATED_DATE              = clock_timestamp(), " 
					    	+"  PROCESS_FLOW_ID           = 'FR' " 
					    	+"  WHERE EMPLOYEE_ID           =  "+ txtEmployeeid
					    	+"  AND SALARY_YEAR             =  " +syear
					    	+"  AND SALARY_MONTH            =  " +smonth
					    	+"  AND ATTENDANCE_BREAKUP_SLNO = "+breakup
                            +"  AND PAY_ELEMENT_ID          = '"+id+"'";
					    	  set1=stm.executeQuery(sql3);
						}
				
						 
					 }

				}	

				//System.out.println("validated");
				xml = xml + "<flag>success</flag>";
				// String typ = request.getParameter("typee");
				// datas(con, txtEmployeeid, typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.print(xml);
		
		}
		else if (command.equalsIgnoreCase("Delete")) {
			int txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid")); 
			String txtPayEleType = request.getParameter("txtPayEleType"); 
			String txtPayEleSub = request.getParameter("txtPayEleSub");
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			int breakup=Integer.parseInt(request.getParameter("breakup"));
			
			xml = "<response><command>selected</command>";
			try {

				ps = con.prepareStatement("SELECT nn.pay_element_id, " 
						+"  mm.PAY_ELEMENT_NAME, " 
						+"  nn.PAY_ELEMENT_VALUE_TYPE, " 
						+"  nn.PAY_ELEMENT_VALUE, " 
						+"  nn.PROCESS_FLOW_ID " 
						+"FROM " 
						+"  (SELECT pay_element_id, " 
						+"    PAY_ELEMENT_VALUE, " 
						+"    PAY_ELEMENT_VALUE_TYPE, " 
						+"    PROCESS_FLOW_ID " 
						+"  FROM HRM_PAY_EMP_APPLICABLE_ELEMENT " 
						+"  WHERE employee_id        = ?" 
						+"  AND salary_year          = ?" 
						+"  AND salary_month         = ?" 
						+"  AND rep_perd_breakup_slno= ?"  
						+"  AND pay_element_id      IN " 
						+"    (SELECT PAY_ELEMENT_ID " 
						+"    FROM HRM_PAY_ELEMENTS_MST " 
						+"    WHERE ELEMENT_SUB_TYPE= ?" 
						+"    ) " 
						+"  )nn " 
						+"LEFT OUTER JOIN " 
						+"  (SELECT * FROM HRM_PAY_ELEMENTS_MST " 
						+"  )mm " 
						+"ON nn.pay_element_id=mm.pay_element_id");
				ps.setInt(1, txtEmployeeid);
				ps.setInt(2, syear);
				ps.setInt(3, smonth);
				ps.setInt(4, breakup);
				ps.setString(5, txtPayEleSub);
				
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<pay_element_id>"
							+ rs.getString("pay_element_id")
							+ "</pay_element_id>";
					
					xml = xml + "<pay_element_value>"
					+ rs.getString("PAY_ELEMENT_VALUE")
					+ "</pay_element_value>";
			
					xml = xml + "<element_value_type>"
							+ rs.getString("PAY_ELEMENT_VALUE_TYPE")
							+ "</element_value_type>";
				

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) {
						xml = xml + "<vali>DISABLE</vali>";
					} else {
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			
		}

		out.println(xml);
		out.close();

	}

	
}