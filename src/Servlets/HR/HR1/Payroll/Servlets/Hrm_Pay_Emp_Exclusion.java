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

public class Hrm_Pay_Emp_Exclusion extends HttpServlet {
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
			
			
			  if(command.equalsIgnoreCase("Add")){
					System.out.println("Employee baala");
					xml="";
					xml+="<response><command>Add</command>";
					try{
						int employee=Integer.parseInt(request.getParameter("employee"));
						String sub_group_id=request.getParameter("sub_group_id");
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						String pay_group_id=request.getParameter("pay_group_id");
						int syear=Integer.parseInt(request.getParameter("syear"));
						int smonth=Integer.parseInt(request.getParameter("smonth"));
						int proc_id=Integer.parseInt(request.getParameter("pay_process_id"));
				        String reason=request.getParameter("reason");
		
						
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
								+"    UPDATED_BY_OFFICE_ID ," 
                                +"    REASON_FOR_EXCLUSION "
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
								+"    ?, " 
								+"    ?"
								+"  )");
						int exist=0;
						
							try{
							ps.setInt(1,unit_code);
							ps.setInt(2,acc_off_id);
							ps.setString(3,pay_group_id);
							ps.setInt(4,syear);
							ps.setInt(5,smonth);
							ps.setInt(6, proc_id);
							ps.setInt(7, employee);
							ps.setString(8,sub_group_id);
							ps.setString(9,updatedby);
							ps.setTimestamp(10, ts);
							ps.setString(11,"CR");
							ps.setInt(12, acc_off_id);
							ps.setString(13, reason);
							ps.executeUpdate();
							exist=1;
							}
							catch(Exception e){
								//	System.out.println("ERROR : "+e);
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
			  
			  else  if(command.equalsIgnoreCase("validate")){
					System.out.println("Employee validate");
					xml="";
					xml+="<response><command>validate</command>";
					try{
						int employee=Integer.parseInt(request.getParameter("employee"));
						String sub_group_id=request.getParameter("sub_group_id");
						int unit_code=Integer.parseInt(request.getParameter("unit_code"));
						int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
						String pay_group_id=request.getParameter("pay_group_id");
						int syear=Integer.parseInt(request.getParameter("syear"));
						int smonth=Integer.parseInt(request.getParameter("smonth"));
						int proc_id=Integer.parseInt(request.getParameter("pay_process_id"));
				        String reason=request.getParameter("reason");
		
						
						ps=con.prepareStatement("update  " 
								+" HRM_PAY_REG_BILL_PROC_EXCLSN  set " 
							
								
								+"    UPDATED_BY_USER_ID=? ," 
								+"    UPDATED_DATE=? , " 
								+"    PROCESS_FLOW_ID=? , " 
								+"    UPDATED_BY_OFFICE_ID =? , " 
                              +"    REASON_FOR_EXCLUSION=?   " 
                              +"   where      PAY_PROCESS_YEAR=? and " 
								+"    PAY_PROCESS_MONTH=? and " 
								
								+"    EMPLOYEE_ID=? " );
						int exist=0;
						
							try{
				
			
							ps.setString(1,updatedby);
							ps.setTimestamp(2, ts);
							ps.setString(3,"FR");
							ps.setInt(4, acc_off_id);
							ps.setString(5, reason);
					
							
							
							ps.setInt(6,syear);
							ps.setInt(7,smonth);
		
							ps.setInt(8, employee);
							exist=ps.executeUpdate();
					System.out.println("Success");
							}
							catch(Exception e){
								//	System.out.println("ERROR : "+e);
							}
						
						if(exist>0)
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
			else if(command.equalsIgnoreCase("Details"))
			{
				
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>Details</command>";
				try
				{
					int employee=Integer.parseInt(request.getParameter("employee"));
					String sub_group_id=request.getParameter("sub_group_id");
					int unit_code=Integer.parseInt(request.getParameter("unit_code"));
					int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
					String pay_group_id=request.getParameter("pay_group_id");
					int syear=Integer.parseInt(request.getParameter("syear"));
					int smonth=Integer.parseInt(request.getParameter("smonth"));
					int proc_id=Integer.parseInt(request.getParameter("pay_process_id"));
				
				String sql= "SELECT REASON_FOR_EXCLUSION,PROCESS_FLOW_ID " 
							+"FROM hrm_pay_reg_bill_proc_exclsn " 
							+"WHERE employee_id = "+employee 
							+"AND pay_process_id="+proc_id;
					
				Statement st = con.createStatement();  
				System.out.println("query"+sql);
				result =null;
				 result = st.executeQuery(sql);
				int exist=0;
				while(result.next()) {
					exist=1;
					   xml+="<reason>"+result.getString("REASON_FOR_EXCLUSION")+"</reason>" ;
					   xml+="<flow_id>"+result.getString("PROCESS_FLOW_ID")+"</flow_id>";	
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
			
			else if(command.equalsIgnoreCase("Delete"))
			{
				
				System.out.println("without using details if");
				xml="";
				xml+="<response><command>Delete</command>";
				try
				{
					int employee=Integer.parseInt(request.getParameter("employee"));
					String sub_group_id=request.getParameter("sub_group_id");
					int unit_code=Integer.parseInt(request.getParameter("unit_code"));
					int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
					String pay_group_id=request.getParameter("pay_group_id");
					int syear=Integer.parseInt(request.getParameter("syear"));
					int smonth=Integer.parseInt(request.getParameter("smonth"));
					int proc_id=Integer.parseInt(request.getParameter("pay_process_id"));
				  int exist=0;
				String sql= "DELETE  "
						       +"FROM HRM_PAY_REG_BILL_PROC_EXCLSN " 
						       +"WHERE pay_process_id= "+proc_id 
							+" AND employee_id= "+employee 						
							+" AND PROCESS_FLOW_ID<>'FR'";
					
				   Statement st = con.createStatement();  
			     	System.out.println("query"+sql);
				
			     	exist=st.executeUpdate(sql);
				
	
				  if(exist==0)
					  xml+="<status>notexist</status>";
				  else							
				     xml+="<status>success</status>";
				
				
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