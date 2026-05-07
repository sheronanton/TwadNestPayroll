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

public class Hrm_Pay_bill_process_trn extends HttpServlet {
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
			int acc_unit_id = 0,acc_office_code=0,sales_year,sales_month,pay_process_id,employee_id,no_days_present;
			int no_days_with_pay,no_days_without_pay,no_days_half_pay,suspenision_days_five,suspension_days_seven,total_days,office_id;
			String pay_bill_group_id,recovery_code,month_name,employee_name,from_date,to_date,remark;
			 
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
						int sub_group_id=Integer.parseInt(request.getParameter("sub_group_id"));
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
						
						System.out.println(pay_group_id);
						ps=con.prepareStatement("SELECT empid , " 
													+"  employee_id " 
													+"  ||'-' " 
													+"  ||emp_name " 
													+"  ||'-' " 
													+"  ||dob AS emp_name " 
													+"FROM " 
													+"  (SELECT EMPLOYEE_ID " 
													+"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
													+"  WHERE ACCOUNTING_UNIT_ID    =? " 
													+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
													+"  AND PAY_BILL_GROUP_ID       =? " 
													+"  AND PAY_BILL_SUBGROUP_ID    =? " 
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
													+"ON a.employee_id=b.empid");
						ps.setInt(1,unit_code);
						ps.setInt(2,acc_off_id);
						ps.setInt(3,pay_group_id);
						ps.setInt(4,sub_group_id);
						res=ps.executeQuery();
						int exist=0;
						while(res.next()){
							xml=xml+"<emp_id>"+res.getInt("empid")+"</emp_id>";
							xml=xml+"<emp_name>"+res.getInt("emp_name")+"</emp_name>";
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
				
						
			else if(command.equalsIgnoreCase("subgroupload"))
			{
				
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>subgroupload</command>";
				try
				{
				
				
				System.out.println("test5");
				int unit_code=Integer.parseInt(request.getParameter("unit_code"));
				int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
				int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
				System.out.println(unit_code+acc_off_id+acc_off_id);
				
				System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"pay_group_id"+pay_group_id);
				String sql="SELECT OFFICE_ID, " 
						+"  PAY_BILL_GROUP_ID, " 
						+"  PAY_BILL_SUBGROUP_ID, " 
						+"  PAY_BILL_SUB_GROUP_DESC, " 
						+"  PAY_BILL_SUBGROUP_SHORT_DESC, " 
						+"  ACCOUNTING_UNIT_ID " 
						+"FROM HRM_PAY_BILL_SUBGROUP_MST " 
						+"WHERE PAY_BILL_GROUP_ID=? " 
						+"AND ACCOUNTING_UNIT_ID =? and OFFICE_ID=? ";
				PreparedStatement st = con.prepareStatement(sql);  
                
			    st.setInt(2, acc_unit_id);
				st.setInt(1, pay_group_id);
				st.setInt(3, acc_off_id);
				System.out.println("query"+sql);
				result =null;
				 result = st.executeQuery(sql);
				int exist=0;
				while(result.next()) {
					exist=1;
					   xml+="<PAY_BILL_SUBGROUP_ID>"+result.getInt("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>"
					
						+"<PAY_BILL_SUB_GROUP_DESC>"+result.getString("PAY_BILL_SUB_GROUP_DESC")+"</PAY_BILL_SUB_GROUP_DESC>";
				          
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
			command=request.getParameter("command");
			System.out.println(command);

			
		

		
			System.out.println(xml);
			out.println(xml);
			out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	}
	

	  
}