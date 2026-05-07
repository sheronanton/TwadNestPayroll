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

public class Hrm_pay_inclusion_process_trn extends HttpServlet {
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
						
						int pro_id=Integer.parseInt(request.getParameter("pro_id"));
						
						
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
								+"  FROM Hrm_Pay_Detached_Emp_Mst " 
								+"  WHERE OFFICE_ID=? " 
								+"  AND PAY_BILL_GROUP_ID       =? " 
								+"  AND PAY_BILL_SUB_GROUP_ID    =? " 
								+"  AND EMPLOYEE_ID NOT        IN " 
								+"    (SELECT employee_id " 
								+"    FROM HRM_PAY_REG_BILL_PROC_INCLSN " 
								+"    WHERE ACCOUNTING_UNIT_ID    =? " 
								+"    AND ACCOUNTING_FOR_OFFICE_ID=? " 
								+"    AND PAY_BILL_GROUP_ID       =? " 
								+"    AND PAY_BILL_SUB_GROUP_ID    =? " 
								+"    AND PAY_PROCESS_YEAR        =? " 
								+"    AND PAY_PROCESS_MONTH       =? " 
								+"    ) " 
								 +" UNION " 
								 +" SELECT Employee_Id " 
								 +" FROM Hrm_Pay_Bill_Group_Emp_Link " 
								 +" WHERE ACCOUNTING_FOR_OFFICE_ID=? " 
								 +" AND Pay_Bill_Group_Id         =? " 
								 +" AND PAY_BILL_SUBGROUP_ID      =? " 
								 +" AND EMPLOYEE_ID NOT          IN " 
								 +"  (SELECT employee_id " 
								 +"  FROM Hrm_Pay_Reg_Bill_Proc_Inclsn " 
								 +"  WHERE Accounting_Unit_Id    =? " 
								 +"  AND Accounting_For_Office_Id=? " 
								 +"  AND Pay_Bill_Group_Id       =? " 
								 +"  AND Pay_Bill_Sub_Group_Id   =? " 
								 +"  AND Pay_Process_Year        =? " 
								 +"  AND Pay_Process_Month       =? " 
								 +"  )" 

								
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
					//	ps.setInt(1,unit_code);
						ps.setInt(1,acc_off_id);
						ps.setString(2,pay_group_id);
						ps.setString(3,sub_group_id);
						ps.setInt(4,unit_code);
						ps.setInt(5,acc_off_id);
						ps.setString(6,pay_group_id);
						ps.setString(7,sub_group_id);
						ps.setInt(8,syear);
						ps.setInt(9,smonth);
						ps.setInt(10,acc_off_id);
						ps.setString(11,pay_group_id);
						ps.setString(12,sub_group_id);
						ps.setInt(13,unit_code);
						ps.setInt(14,acc_off_id);
						ps.setString(15,pay_group_id);
						ps.setString(16,sub_group_id);
						ps.setInt(17,syear);
						ps.setInt(18,smonth);
						
						
						
						
						
						
						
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
						int pro_id=Integer.parseInt(request.getParameter("pro_id"));
						
						System.out.println(pay_group_id+sub_group_id+unit_code+pay_group_id);
						ps=con.prepareStatement("SELECT empid , " 
								+"  emp_name " 
								+"  ||'-' " 
								+"  ||employee_id " 
								+"  ||'-' " 
								+"  ||dob AS emp_name,PROCESS_FLOW_ID " 
								+"FROM " 
								+"  (SELECT EMPLOYEE_ID,PROCESS_FLOW_ID " 
								+"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " 
								+"  WHERE ACCOUNTING_UNIT_ID    =? " 
								+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
								+"  AND PAY_BILL_GROUP_ID       =? " 
								+"  AND PAY_BILL_SUB_GROUP_ID   =? " 
								+"  AND PAY_PROCESS_YEAR        =? " 
								+"  AND PAY_PROCESS_MONTH       =? " 
								+"  AND PAY_PROCESS_ID          =? "
								+" AND EMPLOYEE_ID NOT IN (SELECT EMPLOYEE_ID FROM HRM_PAY_REG_BILL_PROC_EXCLSN WHERE PAY_PROCESS_YEAR=? AND PAY_PROCESS_MONTH=? AND PAY_PROCESS_ID =?)"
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
						ps.setInt(7,pro_id);
						ps.setInt(8,syear);
						ps.setInt(9,smonth);
						ps.setInt(10,pro_id);
						
						
						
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
						String exclude_emp[]=request.getParameterValues("exclude_list");
						String include_emp[]=request.getParameterValues("include_list");
						PreparedStatement ps1=null,ps2=null;
						int ex_len=exclude_emp.length;
						int in_len=include_emp.length;
						System.out.println("subgroup id "+sub_group_id+" "+ex_len+" "+in_len);
					
						
					/*	ps1=con.prepareStatement("DELETE FROM Hrm_Pay_Detached_Emp_Mst WHERE " +
								"Office_Id= ? And  Pay_Bill_Group_Id=? And " +
								"Pay_Bill_Sub_Group_Id=? And EMPLOYEE_ID=? ");*/
						
						String sql2="  DELETE " 
										+" FROM Hrm_Pay_Reg_Bill_Proc_Inclsn " 
										+" WHERE Pay_Process_Id     =? " 
										+" AND Pay_Process_Year     =? " 
										+" AND Pay_Process_Month    =? " 
										+" AND PAY_BILL_GROUP_ID    =? " 
										+" AND PAY_BILL_SUB_GROUP_ID=? " 
										+" AND ACCOUNTING_UNIT_ID   =? AND PROCESS_FLOW_ID<>'FR'";
						
						ps2=con.prepareStatement(sql2);
						
						ps2.setInt(1,proc_id);
						ps2.setInt(2,syear);
						ps2.setInt(3,smonth);
						ps2.setString(4,pay_group_id);
						ps2.setString(5,sub_group_id);
						ps2.setInt(6,unit_code);
						ps2.executeUpdate();
						
						System.out.println("pay_group_id "+pay_group_id+" "+ex_len+" "+in_len);
						
						
						String sql3="Select count(*) from Hrm_Pay_Reg_Bill_Proc_Inclsn "
												+" WHERE Pay_Process_Id     =? " 
												+" AND Pay_Process_Year     =? " 
												+" AND Pay_Process_Month    =? " 
												+" AND PAY_BILL_GROUP_ID    =? " 
												+" AND PAY_BILL_SUB_GROUP_ID=? " 
												+" AND ACCOUNTING_UNIT_ID   =? AND EMPLOYEE_ID=?";
											
						
						ps1=con.prepareStatement(sql3);
						
						
						ps=con.prepareStatement("INSERT " 
								+"INTO HRM_PAY_REG_BILL_PROC_INCLSN " 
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
						int exist=0,checkcount=0;
						for(int i=0;i<in_len;i++)
						{
						   
							
							ps1.setInt(1,proc_id);
							ps1.setInt(2,syear);
							ps1.setInt(3,smonth);
							ps1.setString(4,pay_group_id);
							ps1.setString(5,sub_group_id);
							ps1.setInt(6,unit_code);
							ps1.setInt(7, Integer.parseInt(include_emp[i]));
						   ResultSet rst=ps1.executeQuery();
							
							if(rst.next())
								checkcount=rst.getInt(1);
							
							if(checkcount==0)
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
							ps.setInt(12, acc_off_id);
							ps.executeUpdate();
							
							/*ps1.setInt(1,acc_off_id);
							ps1.setString(2,pay_group_id);
							ps1.setString(3,sub_group_id);
							ps1.setInt(4,Integer.parseInt(include_emp[i]));
							ps1.executeUpdate();*/
							exist=1;
							}
							catch(Exception e){
								//	System.out.println("ERROR : "+e);
							}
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
				
				
				System.out.println("test5");
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				String pay_group_id=request.getParameter("pay_group_id");
				System.out.println(unit_code+acc_off_id+acc_off_id);				
				System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
				String sql="SELECT PAY_PROCESS_ID, " 
					+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
					+" WHERE ACCOUNTING_UNIT_ID    ='"+unit_code+"' " 
					+"AND ACCOUNTING_FOR_OFFICE_ID='"+acc_off_id+"' " 
					+"AND PAY_PROCESS_YEAR        ='"+syear+"' " 
					+"AND PAY_PROCESS_MONTH       ='"+smonth+"'"
					+"AND PAY_PROCESS_MONTH       ='"+smonth+"'"
					+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'" 
					+"AND PAY_PROCESS_STATUS_ID ::int      !=7";
				
													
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