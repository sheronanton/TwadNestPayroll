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

import java.util.Date;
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

public class Hrm_Pay_Update_Period_For_Supplement extends HttpServlet {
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
			String transit="";
			int acc_unit_id = 0,acc_office_code=0,sales_year,sales_month,pay_process_id,employee_id,no_days_present,breakupno = 0;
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
				
				try
				{
				xml="";
				xml = "<response><command>Addition</command>";
				System.out.println("under get");
				int slno=0;
			
				sales_year=Integer.parseInt(request.getParameter("sales_year"));
				sales_month=Integer.parseInt(request.getParameter("sales_month"));
				employee_id=Integer.parseInt(request.getParameter("employee_id"));
				String Asso_Bill_type = request.getParameter("Asso_Bill_type");
				from_date=request.getParameter("from_date");
				to_date=request.getParameter("to_date");
				
				total_days=Integer.parseInt(request.getParameter("no_of_days"));
				int unit_code=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				int acc_off_id=Integer.parseInt(request.getParameter("txtOffId"));
				
				
				String sql2="select max(REP_PERD_BREAKUP_SLNO) as slno from HRM_PAY_EMP_REP_PERD_BREAKUP where employee_id="+employee_id+"  and salary_year="+sales_year+" and salary_month="+sales_month;
				Statement stmt=con.createStatement();
				ResultSet rs2= stmt.executeQuery(sql2);
				while (rs2.next())
				            slno=rs2.getInt(1);
				
				slno=slno+1;
				
				String sql="";
				try
				{
				sql="INSERT " 
				+"INTO HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  ( " 
				+"    EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    FROM_DATE, " 
				+"    TO_DATE, " 
				+"    NO_OF_DAYS, " 
				+"    ASSOCIATED_OFFICE_ID, " 
				+"    ACCOUNTING_UNIT_ID, " 
				
				+"    UPDATED_BY_USER_ID, " 
				+"    UPDATED_DATE, " 
				+"    PROCESS_FLOW_ID, " 
				+"    ASSOCIATED_BILL_TYPE, " 

				
				+"    PAY_PROCESS_FREEZED " 
				
				+"  ) " 
				+"  VALUES " 
				+"  ( " 
				+"    ?, " 
				+"    ?, " 
				+"    ?, " 
				+"    ?, " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"   to_date( ?,'dd/mm/yyyy'), " 
				+"    ?, " 
				+"    ?, " 
				+"    ?, " 
				+"    ?, " 

				+"    ?, " 
				+"    ?, " 
				+"    ?, " 
			
				+"    ? " 
				+"  )";

			    ps=con.prepareStatement(sql);
			    ps.setInt(1, employee_id);
				ps.setInt(2, sales_year);
				ps.setInt(3, sales_month);
				ps.setInt(4, slno);
		        ps.setString(5, from_date);
		        ps.setString(6, to_date);
		        ps.setInt(7,total_days);
		        ps.setInt(8, acc_off_id);
		        ps.setInt(9, unit_code);        
				ps.setString(10,updatedby);
				ps.setTimestamp(11, ts);
				ps.setString(12,"CR");
				ps.setString(13,Asso_Bill_type);
				ps.setString(14,"N");
				
			
				
				rs=ps.executeQuery();		
				
				 xml=xml+"<flag>success</flag>";
				 
				 if(Asso_Bill_type.equalsIgnoreCase("SUP"))
				 {
				 
				 ps=con.prepareStatement("delete from HRM_PAY_EMP_ATTENDANCE where employee_id = "+employee_id+" and " +
				 		" salary_year= "+sales_year+" and salary_month= "+sales_month+" and REP_PERD_BREAKUP_SLNO= "+slno+"");
				 
				 ps.executeUpdate();
				 ps=null;
				 
				 
				 ps=con.prepareStatement("delete from HRM_PAY_REP_PERD_ATTEN_BREAKUP where employee_id = "+employee_id+" and " +
					 		" salary_year= "+sales_year+" and salary_month= "+sales_month+" and REP_PERD_BREAKUP_SLNO= "+slno+"");
					 
					 ps.executeUpdate();
					 ps=null;
				 
				 
				 }
				 
				}
				catch(Exception e)
				{
					System.out.println("Exception "+e);
					xml=xml+"<flag>failure</flag>";
				}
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
				String sql="DELETE  FROM HRM_PAY_EMP_REP_PERD_BREAKUP WHERE EMPLOYEE_ID="+employee_id+" AND SALARY_YEAR="+sales_year+" AND SALARY_MONTH="+sales_month+ " AND REP_PERD_BREAKUP_SLNO="+breakupno;

				
				Statement stmt = con.createStatement();    
				
				 result = stmt.executeQuery(sql);
				 xml=xml+"<flag>success</flag>";
				 
				  sql="DELETE  FROM HRM_PAY_EMP_REP_PERD_BILL_LINK WHERE EMPLOYEE_ID="+employee_id+" AND SALARY_YEAR="+sales_year+" AND SALARY_MONTH="+sales_month+ " AND REP_PERD_BREAKUP_SLNO="+breakupno;

					
					 stmt = con.createStatement();    
					
					 stmt.executeUpdate(sql);
					 xml=xml+"<flag>success</flag>";
					 
					  sql="DELETE  FROM HRM_PAY_EMP_ATTENDANCE WHERE EMPLOYEE_ID="+employee_id+" AND SALARY_YEAR="+sales_year+" AND SALARY_MONTH="+sales_month+ " AND REP_PERD_BREAKUP_SLNO="+breakupno;

						
						 stmt = con.createStatement();    
						
						 stmt.executeUpdate(sql);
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
			    	 System.out.println("========>welcome");
			    	    sales_year=Integer.parseInt(request.getParameter("sales_year"));
						sales_month=Integer.parseInt(request.getParameter("sales_month"));
						employee_id=Integer.parseInt(request.getParameter("employee_id"));
						breakupno=Integer.parseInt(request.getParameter("breakupno"));
						from_date=request.getParameter("from_date");
						to_date=request.getParameter("to_date");
					 String Asso_Bill_type = request.getParameter("Asso_Bill_type");
					 System.out.println("=========>"+Asso_Bill_type);    
						total_days=Integer.parseInt(request.getParameter("no_of_days"));
						 
			
				String sql="UPDATE HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"SET FROM_DATE    = to_date(?,'dd/mm/yyyy'), " 
				+"  TO_DATE      = to_date(?,'dd/mm/yyyy'), " 
				+"  NO_OF_DAYS        = ?, " 
				+"  ASSOCIATED_BILL_TYPE           = ?, " 
				+"  UPDATED_BY_USER_ID       = ?, " 
				+"  UPDATED_DATE             = ?, " 
				+"  PROCESS_FLOW_ID          = ?, " 
				+"    PAY_PROCESS_FREEZED ='N' " 
				+"WHERE EMPLOYEE_ID          = ? " 
				+"AND SALARY_YEAR            = ? " 
				+"AND SALARY_MONTH           = ? " 
				
				+"AND REP_PERD_BREAKUP_SLNO  = ?";
				
				//System.out.println("sql "+sql);
				  PreparedStatement st = con.prepareStatement(sql);  
                   
				    
					st.setString(1, from_date);
					st.setString(2, to_date);
					st.setInt(3, total_days);
					st.setString(4, Asso_Bill_type);
					st.setString(5,updatedby);
					st.setTimestamp(6, ts);
					st.setString(7,"MD");
					
					st.setInt(8,employee_id);
					st.setInt(9,sales_year);
					st.setInt(10,sales_month);
					
					st.setInt(11, breakupno);
					
					rs=st.executeQuery();		
					
					 xml=xml+"<flag>success</flag>";
					 if(Asso_Bill_type.equalsIgnoreCase("SUP"))
					 {
					 
					 ps=con.prepareStatement("delete from HRM_PAY_EMP_ATTENDANCE where employee_id = "+employee_id+" and " +
					 		" salary_year= "+sales_year+" and salary_month= "+sales_month+" and REP_PERD_BREAKUP_SLNO= "+breakupno+"");
					 
					 ps.executeUpdate();
					 ps=null;
					 
					 
					 ps=con.prepareStatement("delete from HRM_PAY_REP_PERD_ATTEN_BREAKUP where employee_id = "+employee_id+" and " +
						 		" salary_year= "+sales_year+" and salary_month= "+sales_month+" and REP_PERD_BREAKUP_SLNO= "+breakupno+"");
						 
						 ps.executeUpdate();
						 ps=null;
					 
					 
					 }
					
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
					
						
						total_days=Integer.parseInt(request.getParameter("no_of_days"));
						
					
						
			    	 
			
				String sql="UPDATE HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"SET FROM_DATE    = to_date(?,'dd/mm/yyyy'), " 
				+"  TO_DATE      = to_date(?,'dd/mm/yyyy'), " 
				+"  NO_OF_DAYS        = ?, " 
			
				+"  UPDATED_BY_USER_ID       = ?, " 
				+"  UPDATED_DATE             = ?, " 
				+"  PROCESS_FLOW_ID          = ? " 
			
				+"WHERE EMPLOYEE_ID          = ? " 
				+"AND SALARY_YEAR            = ? " 
				+"AND SALARY_MONTH           = ? " 
				+"AND REP_PERD_BREAKUP_SLNO  = ?";
				
				System.out.println("sql "+sql);
				  PreparedStatement st = con.prepareStatement(sql);  
                   
				    
					st.setString(1, from_date);
					st.setString(2, to_date);
					st.setInt(3, total_days);
					
					st.setString(4,updatedby);
					st.setTimestamp(5, ts);
					st.setString(6,"FR");
					
					st.setInt(7,employee_id);
					st.setInt(8,sales_year);
					st.setInt(9,sales_month);
					st.setInt(10, breakupno);
					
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
					//System.out.println("sales_year"+sales_year+"sales_month"+sales_month+"employee_id"+employee_id);
					
					String sql1="SELECT PAY_PROCESS_STATUS_ID " +
					"FROM " +
					"  (SELECT employee_id, " +
					"    ACCOUNTING_UNIT_ID, " +
					"    PAY_BILL_GROUP_ID " +
					"  FROM hrm_pay_bill_group_emp_link " +
					"  WHERE employee_id="+employee_id +" " +
					"  )mst " +
					"JOIN " +
					"  (SELECT PAY_PROCESS_STATUS_ID, " +
					"    ACCOUNTING_UNIT_ID " +
					"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
					"  WHERE PAY_PROCESS_YEAR="+sales_year +" " +
					"  AND PAY_PROCESS_MONTH ="+sales_month +" " +
					"  AND BILL_TYPE_ID      ='REG' " +
					"  )pro " +
					"ON pro.ACCOUNTING_UNIT_ID=mst.ACCOUNTING_UNIT_ID";
					Statement stm1=con.createStatement();
					res=null;
					int val=0;
					String val1="";
					res=stm1.executeQuery(sql1);
					if(res.next())
					{
						val=res.getInt("PAY_PROCESS_STATUS_ID");
					}
					System.out.println(val);
					if(val==7)
						val1="FR";
					else
						val1="CR";
					
				String sql2="  SELECT EMPLOYEE_ID, " 
				+"    SALARY_YEAR, " 
				+"    SALARY_MONTH, " 
				+"    REP_PERD_BREAKUP_SLNO, " 
				+"    to_char(FROM_DATE, 'dd/mm/yyyy') AS FROM_DATE," 
				+"    to_char(TO_DATE,'dd/mm/yyyy')as TO_DATE, " 
				+"    NO_OF_DAYS, "
				+"    ASSOCIATED_BILL_TYPE, "
				 
			     +"   PAY_PROCESS_FREEZED ,PROCESS_FLOW_ID"
				+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  WHERE EMPLOYEE_ID= "+employee_id 
				+"  AND SALARY_YEAR  =  "+sales_year 
				+"  AND SALARY_MONTH = "+sales_month ;
				
				
				//	System.out.println("query"+sql2);
					Statement stm=con.createStatement();
					res=null;
					res=stm.executeQuery(sql2);
					while(res.next())
					{
						xml+="<grid>";
						xml+="<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
						xml+="<FROM_DATE>"+res.getString("FROM_DATE")+"</FROM_DATE>";
						xml+="<NO_OF_DAYS>"+res.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
						xml+="<TO_DATE>"+res.getString("TO_DATE")+"</TO_DATE>";
						xml+="<ASSOCIATED_BILL_TYPE>"+res.getString("ASSOCIATED_BILL_TYPE")+"</ASSOCIATED_BILL_TYPE>";
						xml+="<PAY_PROCESS_FREEZED>"+res.getString("PAY_PROCESS_FREEZED")+"</PAY_PROCESS_FREEZED>";
						xml+="<PROCESS_FLOW_ID>"+val1+"</PROCESS_FLOW_ID>";
						
						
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
					
					
				String sql2="SELECT REP_PERD_BREAKUP_SLNO, " 
				+"  FROM_DATE, " 
				+"  TO_DATE, " 
				+"  NO_OF_DAYS, " 
			
				+"  ASSOCIATED_BILL_TYPE " 
				+"FROM " 
				+"  (SELECT REP_PERD_BREAKUP_SLNO, " 
				+"    to_char(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, " 
				+"     to_char(TO_DATE,'dd/mm/yyyy') AS TO_DATE, " 
				+"    NO_OF_DAYS, " 
				+"    ASSOCIATED_OFFICE_ID, " 
				+"    ACCOUNTING_UNIT_ID, " 
				+"    DESIGNATION_ID, " 
				+"    UPDATED_BY_USER_ID, " 
				+"    UPDATED_DATE, " 
				+"    PROCESS_FLOW_ID, " 
				+"    ASSOCIATED_BILL_TYPE " 
				+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
				+"  WHERE EMPLOYEE_ID        = " +employee_id
				+"  AND SALARY_YEAR          = " +sales_year
				+"  AND SALARY_MONTH         = " +sales_month
				+"  AND REP_PERD_BREAKUP_SLNO= "+breakupno 
				+"  )BREAK "; 
				 
					System.out.println("query"+sql2);
					Statement stm=con.createStatement();
					res=null;
					res=stm.executeQuery(sql2);
					while(res.next())
					{
					
						
						xml+="<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
						xml+="<FROM_DATE>"+res.getString("FROM_DATE")+"</FROM_DATE>";
						xml+="<TO_DATE>"+res.getString("TO_DATE")+"</TO_DATE>";
						xml+="<NO_OF_DAYS>"+res.getInt("NO_OF_DAYS")+"</NO_OF_DAYS>";
						xml+="<ASSOCIATED_BILL_TYPE>"+res.getString("ASSOCIATED_BILL_TYPE")+"</ASSOCIATED_BILL_TYPE>";
						
						
						
						
						
						
						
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
			else if(command.equalsIgnoreCase("CheckBreakup"))
			{
				try
				{
					
					xml="";
					xml+="<response><command>CheckBreakup</command>";
					sales_year=Integer.parseInt(request.getParameter("sales_year"));
					sales_month=Integer.parseInt(request.getParameter("sales_month"));
					employee_id=Integer.parseInt(request.getParameter("employee_id"));
				    String fromdate=request.getParameter("from_date");
				    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
				   
				    String sql2="";
				    String sql="select to_char(to_date,'yyyy-MM-dd') as to_date from HRM_PAY_EMP_REP_PERD_BREAKUP  where employee_id="+employee_id+" and salary_year="+sales_year+" and salary_month="+sales_month;
	                System.out.println(sql);			  
                    Statement stmts=con.createStatement();
				    ResultSet rst=stmts.executeQuery(sql);
				    while(rst.next())
				    	sql2=rst.getString("to_date");
				    
				    
				    Date d2=df.parse(sql2);
				    
				  	String dateString1= df.format(fromdate).toString();
				    
				  	 Date d1 = df.parse(dateString1);
				   
				  	  if (d1.equals(d2))
				  		xml+="<status>equal</status>";
				  	    else if (d1.before(d2))
				  	  	xml+="<status>before</status>";
				  	    else
				  	  	xml+="<status>after</status>";
				     
				     
				    
				    
				}
				catch(Exception e)
				{
					e.printStackTrace();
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