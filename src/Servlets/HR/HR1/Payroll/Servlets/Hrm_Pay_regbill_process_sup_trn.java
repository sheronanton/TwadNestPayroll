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

public class Hrm_Pay_regbill_process_sup_trn extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	ResultSet result=null;
	ResultSet res=null;
	String xml = "";
	int t_id = 0;
	String t_desc;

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
			PreparedStatement ps=null;
			ResultSet rs=null;
			command = request.getParameter("command");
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
						String sub_group_id=request.getParameter("sub_group_id");
						System.out.println(sub_group_id);
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						System.out.println(unit_code);
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						System.out.println(acc_off_id);
						String pay_group_id=request.getParameter("pay_group_id");
						System.out.println(pay_group_id);
						int syear=Integer.parseInt(request.getParameter("syear"));
						System.out.println(syear);
						int smonth=Integer.parseInt(request.getParameter("smonth"));
						System.out.println(smonth);
						System.out.println(pay_group_id+sub_group_id+unit_code+pay_group_id);
						ps=con.prepareStatement("SELECT empid , " 
								+"  emp_name " 
								+"  ||'-' " 
								+"  ||employee_id " 
								+"  ||'-' " 
								+"  ||dob AS emp_name " 
								+"FROM " 
								+"  (SELECT EMPLOYEE_ID " 
								+"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
								+"  WHERE ACCOUNTING_UNIT_ID    =? " 
								+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
								+"  AND PAY_BILL_GROUP_ID       =? " 
								+"  AND PAY_BILL_SUBGROUP_ID    =? " 
								+"  AND EMPLOYEE_ID NOT        IN " 
								+"    (SELECT employee_id " 
								+"    FROM HRM_PAY_REG_BILL_PROC_EXCLSN " 
								+"    WHERE ACCOUNTING_UNIT_ID    =? " 
								+"    AND ACCOUNTING_FOR_OFFICE_ID=? " 
								+"    AND PAY_BILL_GROUP_ID       =? " 
								+"    AND PAY_BILL_SUB_GROUP_ID    =? " 
								+"    AND PAY_PROCESS_YEAR        =? " 
								+"    AND PAY_PROCESS_MONTH       =? " 
								+"    ) " 
								+"  )a " 
								+"LEFT OUTER JOIN " 
								+"  (SELECT employee_id AS empid, " 
								+"    gpf_no, " 
								+"    (employee_name " 
								+"    ||'.' " 
								+"    ||employee_initial)                 AS EMP_NAME, " 
								+"    TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " 
								+"  FROM hrm_mst_employees " 
								+"  ORDER BY EMP_NAME " 
								+"  )b " 
								+"ON a.employee_id=b.empid");
						ps.setInt(1,unit_code);
						ps.setInt(2,acc_off_id);
						ps.setString(3,pay_group_id);
						ps.setString(4,sub_group_id);
						ps.setInt(5,unit_code);
						ps.setInt(6,acc_off_id);
						ps.setString(7,pay_group_id);
						ps.setString(8,sub_group_id);
						ps.setInt(9,syear);
						ps.setInt(10,smonth);
						System.out.println(ps);
						res=ps.executeQuery();
						int exist=0;
						while(res.next()){
							xml=xml+"<emp>";
							xml=xml+"<emp_id>"+res.getInt("empid")+"</emp_id>";
							xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
							xml=xml+"</emp>";
							exist=1;
						}
						if(exist==1)
							 xml+="<status>success</status>";
							else
								xml+="<status>notexist</status>";
							
						    
						}
					
					catch(Exception e){
						xml=xml+"<status>failure</status>";
						System.out.println("ERROR : "+e);
						
					}
					xml=xml+"</response>";
	}	 
			 else if(command.equalsIgnoreCase("empcheck_select")){
					System.out.println("Employee checking");
					xml="";
					xml+="<response><command>empcheck_select</command>";
					try{
						String sub_group_id=request.getParameter("sub_group_id");
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						String pay_group_id=request.getParameter("pay_group_id");
						int syear=Integer.parseInt(request.getParameter("syear"));
						int smonth=Integer.parseInt(request.getParameter("smonth"));
						System.out.println(pay_group_id+sub_group_id+unit_code+pay_group_id);
						ps=con.prepareStatement("SELECT empid , " 
								+"  emp_name " 
								+"  ||'-' " 
								+"  ||employee_id " 
								+"  ||'-' " 
								+"  ||dob AS emp_name,PROCESS_FLOW_ID " 
								+"FROM " 
								+"  (SELECT EMPLOYEE_ID ,PROCESS_FLOW_ID " 
								+"  FROM HRM_PAY_REG_BILL_PROC_EXCLSN " 
								+"  WHERE ACCOUNTING_UNIT_ID    =? " 
								+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
								+"  AND PAY_BILL_GROUP_ID       =? " 
								+"  AND PAY_BILL_SUB_GROUP_ID   =? " 
								+"  AND PAY_PROCESS_YEAR        =? " 
								+"  AND PAY_PROCESS_MONTH       =? " 
								+"  )a " 
								+"LEFT OUTER JOIN " 
								+"  (SELECT employee_id AS empid, " 
								+"    gpf_no, " 
								+"    (employee_name " 
								+"    ||'.' " 
								+"    ||employee_initial)                 AS EMP_NAME, " 
								+"    TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " 
								+"  FROM hrm_mst_employees " 
								+"  )b " 
								+"ON a.employee_id=b.empid " 
								+"ORDER BY emp_name");
						ps.setInt(1,unit_code);
						ps.setInt(2,acc_off_id);
						ps.setString(3,pay_group_id);
						ps.setString(4,sub_group_id);
						ps.setInt(5,syear);
						ps.setInt(6,smonth);
						System.out.println(ps);
						res=ps.executeQuery();
						int exist=0;
						while(res.next()){
							xml=xml+"<emp>";
							xml=xml+"<emp_id>"+res.getInt("empid")+"</emp_id>";
							xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
							xml=xml+"<processflow>"+res.getString("PROCESS_FLOW_ID")+"</processflow>";
							
							xml=xml+"</emp>";
							exist=1;
						}
						if(exist==1)
							 xml+="<status>success</status>";
							else
								xml+="<status>notexist</status>";
						}
					catch(Exception e){
						xml=xml+"<status>failure</status>";
						System.out.println("ERROR : "+e);
					}
					xml=xml+"</response>";
	}
			 else if(command.equalsIgnoreCase("submitt")){
					System.out.println("Employee submitt");
					xml="";
					xml+="<response><command>submitt</command>";
					try{
						String sub_group_id=request.getParameter("sub_group_id");
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						String pay_group_id=request.getParameter("pay_group_id");
						int syear=Integer.parseInt(request.getParameter("syear"));
						int smonth=Integer.parseInt(request.getParameter("smonth"));
						int proc_id=Integer.parseInt(request.getParameter("proc_id"));
						//String include_list=request.getParameter("include_list");
						//String exclude_list=request.getParameter("exclude_list");
						String include_emp[]=request.getParameterValues("include_list");
						int in_len=include_emp.length;
						  System.out.println("Delete starting");
					     String sql1="DELETE  "
+"FROM HRM_PAY_REG_BILL_PROC_EXCLSN " 
+"WHERE ACCOUNTING_UNIT_ID=? " 
+" AND ACCOUNTING_FOR_OFFICE_ID=? " 
+" AND PAY_BILL_GROUP_ID       =? " 
+" AND PAY_BILL_SUB_GROUP_ID   =? " 
+" AND PAY_PROCESS_YEAR        =? " 
+" AND PAY_PROCESS_MONTH       =? "
+" AND PROCESS_FLOW_ID<>'FR'";
                        System.out.println("sql "+sql1);
					     pss=con.prepareStatement(sql1);
					     
					        pss.setInt(1,unit_code);
							pss.setInt(2,acc_off_id);
							pss.setString(3,pay_group_id);
							pss.setString(4,sub_group_id);
							pss.setInt(5,syear);
							pss.setInt(6,smonth);
							
					     
					     pss.executeUpdate();
					     System.out.println("Delete finished");
					     
					     
						
						ps=con.prepareStatement("INSERT " 
								+"INTO HRM_PAY_REG_BILL_PROC_EXCLSN " 
								+"  ( " 
								+"    ACCOUNTING_UNIT_ID, " 
								+"    ACCOUNTING_FOR_OFFICE_ID, " 
								+"    PAY_BILL_GROUP_ID, " 
								+"    PAY_PROCESS_YEAR, " 
								+"    PAY_PROCESS_MONTH, " 
								+"    PAY_PROCESS_ID, " 
								+"    EMPLOYEE_ID, " 
								+"    PAY_BILL_SUB_GROUP_ID, " 
								+"    UPDATED_BY_USER_ID, " 
								+"    UPDATED_DATE, " 
								+"    PROCESS_FLOW_ID, " 
								+"    UPDATED_BY_OFFICE_ID " 
								+"  ) " 
								+"  VALUES " 
								+"  ( " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ?, " 
								+"    ? " 
								+"  )");
						int exist=0;
						for(int i=0;i<in_len;i++)
						{
							try{
							ps.setInt(1,unit_code);
							ps.setInt(2,acc_off_id);
							ps.setString(3,pay_group_id);
							ps.setInt(4,syear);
							ps.setInt(5,smonth);
							ps.setInt(6, proc_id);
							ps.setInt(7, Integer.parseInt(include_emp[i]));
							ps.setString(8,sub_group_id);
							ps.setString(9,updatedby);
							ps.setTimestamp(10, ts);
							ps.setString(11,"CR");
							ps.setInt(12, 5000);
							ps.executeUpdate();
							exist=1;
							}
							catch(Exception e){
								//	System.out.println("ERROR : "+e);
							}
						}
						if(exist==1)
						{
							 xml+="<status>success</status>";
						}
							else
								xml+="<status>notexist</status>";
						}
					
					catch(Exception e){
						xml=xml+"<status>failure</status>";
						System.out.println("ERROR : "+e);
						
					}
					xml=xml+"</response>";
	}		
			else if(command.equalsIgnoreCase("getdetails"))
			{
				
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>PAY_PROCESS_ID</command>";
				try
				{
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				String pay_group_id=request.getParameter("pay_group_id");
				System.out.println(unit_code+acc_off_id+acc_off_id);				
				System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
				String sql="SELECT PAY_PROCESS_ID, " +
				"  PAY_PROCESS_DESC, " +
				"  PAY_PROCESS_STATUS_DATE " +
				"FROM HRM_PAY_REG_BILL_PROCESS_MST " +
				"WHERE ACCOUNTING_UNIT_ID    ="+unit_code+" " +
				"AND ACCOUNTING_FOR_OFFICE_ID="+acc_off_id+" " +
				"AND PAY_PROCESS_YEAR        ="+syear+" " +
				"AND PAY_PROCESS_MONTH       ="+smonth+" " +
				"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"' " +
				"AND PAY_PROCESS_STATUS_ID  <> 7 " +
				"AND BILL_TYPE_ID            ='SUP' " +
				"AND SUPPLEMENT_TYPE_ID      =1 ";
					
				Statement st = con.createStatement();  
				System.out.println("query"+sql);
				result =null;
				 result = st.executeQuery(sql);
				int exist=0;
				while(result.next()) {
					exist=1;
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
					   		"<PAY_PROCESS_DESC>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
				}
				if(exist==1)
				 xml+="<status>success</status>";
				else
					xml+="<status>notexist</status>";
				result.close();
				st.close();
				}
				catch(Exception e)
				{
					System.out.println("exception"+e);
					xml+="<status>failure</status>";
				}
				xml+="</response>";
			}
			else if(command.equalsIgnoreCase("getall"))
			{
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>getall</command>";
				try
				{
				System.out.println("test5");
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				int pro_id=Integer.parseInt(request.getParameter("pro_id"));
				System.out.println(unit_code+acc_off_id+acc_off_id);				
				System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
				String sql="SELECT * " 
							+"FROM " 
							+"  (SELECT PAY_PROCESS_ID, " 
							+"    PAY_BILL_TYPE_ID, " 
							+"    SALARY_YEAR, " 
							+"    SALARY_MONTH, " 
							+"    PAY_PROCESS_DESC, " 
							+"    PAY_PROCESS_STATUS_ID, " 
							+"    PAY_PROCESS_STATUS_DATE, " 
							+"    SUPPLEMENT_PURPOSE_ID " 
							+"  FROM HRM_PAY_REG_BILL_PROCESS_MST " 
							+"  WHERE ACCOUNTING_UNIT_ID    =? " 
							+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
							+"  AND PAY_PROCESS_YEAR        =? " 
							+"  AND PAY_PROCESS_MONTH       =? " 
							+"  AND pay_process_id          =? " 
							+"  )a " 
							+"LEFT OUTER JOIN " 
							+"  (SELECT BILL_TYPE_ID AS BILL_TYPE_ID,BILL_TYPE_DESC FROM HRM_PAY_BILL_TYPES_MST " 
							+"  )b " 
							+"ON a.PAY_BILL_TYPE_ID=b.BILL_TYPE_ID " 
							+"LEFT OUTER JOIN " 
							+"  (SELECT MONTH_ID,MONTH_FULL FROM MST_MONTH " 
							+"  )c " 
							+"ON c.month_id=a.SALARY_MONTH";
													
				Statement st = con.createStatement();  
                
			 
				System.out.println("query"+sql);
				result =null;
				 result = st.executeQuery(sql);
				int exist=0;
				while(result.next()) {
					exist=1;
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_BILL_TYPE_ID")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getString("BILL_TYPE_DESC")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("SALARY_YEAR")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("SALARY_MONTH")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_STATUS_ID")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_STATUS_DATE")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getString("MONTH_FULL")+"</PAY_PROCESS_ID>";
					   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("SUPPLEMENT_PURPOSE_ID")+"</PAY_PROCESS_ID></pay>";
					
						
				          
				}
				if(exist==1)
				 xml+="<status>success</status>";
				else
					xml+="<status>notexist</status>";
				
				result.close();
				st.close();
				}
				catch(Exception e)
				{
					System.out.println("exception"+e);
					xml+="<status>failure</status>";
				}
				
				xml+="</response>";
				
			}
			
		

		
			System.out.println(xml);
			out.println(xml);
			out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		 

	}

}