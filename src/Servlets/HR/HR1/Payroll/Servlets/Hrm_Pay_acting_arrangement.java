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

public class Hrm_Pay_acting_arrangement extends HttpServlet {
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
			if (command.equalsIgnoreCase("Addition")) {
				xml="";
				xml = "<response><command>Addition</command>";
				System.out.println("under get");
			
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
				total_days=Integer.parseInt(request.getParameter("no_of_days"));
				reason_id=Integer.parseInt(request.getParameter("reason_id"));
				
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

				
				
				
				
				remark=request.getParameter("remark");
				System.out.println("remarks "+remark);
				
				String sql="";
				try
				{
				sql="INSERT " 
				+"INTO HRM_PAY_REP_PERD_ATTEN_BREAKUP " 
				+"  ( " 
				+"    EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    NO_OF_DAYS_FULL_PAY, " 
				+"    NO_OF_DAYS_HALF_PAY, " 
				+"    NO_OF_DAYS_NO_PAY, " 
				+"    NO_OF_DAYS_SUSPENSION_50, " 
				+"    NO_OF_DAYS_SUSPENSION_75, " 
				+"    UPDATED_BY_USER_ID, " 
				+"    UPDATED_DATE, " 
				+"    PROCESS_FLOW_ID, " 
				+"    REMARKS,NOSALARY_REASON_ID, "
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
				+"    ?,?, "
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy')  " 
				+"  )";
			    ps=con.prepareStatement(sql);
			    ps.setInt(1, employee_id);
				ps.setInt(2, sales_year);
				ps.setInt(3, sales_month);
				
				ps.setInt(4, breakupno);
				ps.setInt(5, no_days_with_pay);
				ps.setInt(6, no_days_half_pay);
				ps.setInt(7, no_days_without_pay);
				ps.setInt(8,suspenision_days_five);
				ps.setInt(9,suspension_days_seven);
				
				ps.setString(10,updatedby);
				ps.setTimestamp(11, ts);
				ps.setString(12,"CR");
				ps.setString(13,remark);
				ps.setInt(14, reason_id);
				ps.setString(15,no_days_from);
				ps.setString(16,no_days_to);
				ps.setString(17,no_days_half_from);
				ps.setString(18,no_days_half_to);
				ps.setString(19,no_days_without_from);
				ps.setString(20,no_days_without_to);
				ps.setString(21,no_days_five_from);
				ps.setString(22,no_days_five_to);
				ps.setString(23,no_days_seven_from);
				ps.setString(24,no_days_seven_to);
			
				
				
				
				rs=ps.executeQuery();		
				
				 xml=xml+"<flag>success</flag>";
				
				}
				catch(Exception e)
				{
					System.out.println("Exception "+e);
					xml=xml+"<flag>failure</flag>";
				}
				 xml=xml+"</response>";
			}
			
			else if(command.equalsIgnoreCase("Delete"))
			{
				xml="";
				xml = "<response><command>Delete</command>";
				try
				{
				sales_year=Integer.parseInt(request.getParameter("sales_year"));
				System.out.println("sales year"+sales_year);
				sales_month=Integer.parseInt(request.getParameter("sales_month"));
				employee_id=Integer.parseInt(request.getParameter("employee_id"));
				breakupno=Integer.parseInt(request.getParameter("breakupno"));
				System.out.println("Breakup no "+breakupno);
				String sql="DELETE  FROM HRM_PAY_REP_PERD_ATTEN_BREAKUP WHERE EMPLOYEE_ID="+employee_id+" AND SALARY_YEAR="+sales_year+" AND SALARY_MONTH="+sales_month+ " AND REP_PERD_BREAKUP_SLNO="+breakupno;

				
				Statement stmt = con.createStatement();    
				
				 result = stmt.executeQuery(sql);
				 xml=xml+"<flag>success</flag>";
				 
				 
				}
				catch(Exception e)
				{
					 System.out.println("exception "+e);
			    	 xml=xml+"<flag>failure</flag>";
				}
				 xml=xml+"</response>";
			}
			
			else if(command.equalsIgnoreCase("Update"))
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
		 

	}

}