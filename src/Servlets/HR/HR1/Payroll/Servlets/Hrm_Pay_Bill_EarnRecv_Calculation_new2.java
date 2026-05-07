package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class Hrm_Pay_Bill_Process_Validation
 */
public class Hrm_Pay_Bill_EarnRecv_Calculation_new2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  /** Session Checking */               
   
                           
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServlResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType(CONTENT_TYPE);
		   PrintWriter out=response.getWriter(); 
	        
	        /* Variables Declaration */ 
	       
		   Connection con=null;
	        String xml="";
	        boolean yes=false;
	        /* Session Checking */
	        HttpSession session = request.getSession(false);       
	    	try {
				if (session == null) {
					xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
					out.println(xml);
					System.out.println(xml);
					out.close();
					return;

				}
				System.out.println(session);

			} catch (Exception e) {
				System.out.println("Redirect Error :" + e);
			}   
	     
	        /* Database Connection */
	        try {
	        	LoadDriver driver = new LoadDriver();
				con=driver.getConnection();
				CommonModel cm=new CommonModel();
	        } catch (Exception e) {
	            System.out.println("Exception in opening connection :" + e);
	           

	        }
	        int count=0;
	        
	        String userid=(String)session.getAttribute("UserId");
	        System.out.println("session id is:"+userid);
	        String html="";
	        String updatedby=(String)session.getAttribute("UserId");
	       
	        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
	        java.sql.Timestamp ts=null;
	        int i=0;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			response.setContentType("text/xml");
			response.setHeader("Cache-Control", "no-cache");
	     
			try
			{
				xml="";
	        /* Variables Declaration */ 	
	        String command=request.getParameter("command");
	        int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("acc_off_id"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("syear"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("smonth"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("pay_process_id"));
			String PAY_BILL_GROUP_ID=request.getParameter("pay_group_id");
			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
			System.out.println("pay bill group id  "+PAY_BILL_GROUP_ID );
	        
			xml="<response>";
			System.out.println("Command"+command);
			
			if(command.equalsIgnoreCase("Earnings"))
			{  xml=xml+"<command>Earnings</command>";
				System.out.println("unit_code "+unit_code );
				System.out.println("ACCOUNTING_FOR_OFFICE_ID  "+ACCOUNTING_FOR_OFFICE_ID );
				System.out.println("PAY_BILL_GROUP_ID  "+PAY_BILL_GROUP_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
				System.out.println("SALARY_PROCESS_ID  "+SALARY_PROCESS_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
	
		         
		          CallableStatement call1=con.prepareCall("{call  hrm_pay_calc_earn(?,?,?,?,?,?,?,?)}");
		         
		          
		          call1.setInt(1, unit_code);
		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call1.setString(3,PAY_BILL_GROUP_ID);
		          call1.setInt(4,SALARY_YEAR);
		          call1.setInt(5,SALARY_MONTH);	
		          call1.setInt(6,SALARY_PROCESS_ID);
		          call1.setInt(7, SALARY_YEAR);
		          call1.setInt(8, SALARY_MONTH);
		          call1.execute();
		         
		        
				
			}
			else if(command.equalsIgnoreCase("PayBill_Process"))
			{
				 xml=xml+"<command>PayBill_Process</command>";	
				System.out.println("unit_code "+unit_code );
				System.out.println("ACCOUNTING_FOR_OFFICE_ID  "+ACCOUNTING_FOR_OFFICE_ID );
				System.out.println("PAY_BILL_GROUP_ID  "+PAY_BILL_GROUP_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
				System.out.println("SALARY_PROCESS_ID  "+SALARY_PROCESS_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
	
		         try{
		          CallableStatement call1=con.prepareCall("{call  hrm_pay_calc_earn(?,?,?,?,?,?,?,?)}");
		         
		          
		          call1.setInt(1, unit_code);
		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call1.setString(3,PAY_BILL_GROUP_ID);
		          call1.setInt(4,SALARY_YEAR);
		          call1.setInt(5,SALARY_MONTH);	
		          call1.setInt(6,SALARY_PROCESS_ID);
		          call1.setInt(7, SALARY_YEAR);
		          call1.setInt(8, SALARY_MONTH);
		          call1.execute();
		         }catch(Exception e){System.out.println("Exception in calc_earn  "+e );}
		         try
		         {
		          CallableStatement call=con.prepareCall("call hrm_pay_calc_deductions(?,?,?,?,?)");
		          call.setInt(1,SALARY_PROCESS_ID);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setString(3,PAY_BILL_GROUP_ID);
		          call.setInt(4,SALARY_YEAR);
		          call.setInt(5,SALARY_MONTH);		          
		          call.execute();
		         }catch(Exception e){System.out.println("Exception in calc_deductions "+e );}
		         try{
		         PreparedStatement ps=null;
		         ps=con.prepareStatement("update HRM_PAY_REG_BILL_PROCESS_MST set PAYBILL_PROC_REQUIRED='N' where PAY_PROCESS_ID="+SALARY_PROCESS_ID);
		          i=0;
		         i=ps.executeUpdate();
		         }catch(Exception e){System.out.println("Exception in update  "+e );}
		          
		         
			
			}
			else if(command.equalsIgnoreCase("PayBill_Process_ind"))
			{
				 xml=xml+"<command>PayBill_Process</command>";	
				System.out.println("unit_code "+unit_code );
				System.out.println("ACCOUNTING_FOR_OFFICE_ID  "+ACCOUNTING_FOR_OFFICE_ID );
				System.out.println("PAY_BILL_GROUP_ID  "+PAY_BILL_GROUP_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
				System.out.println("SALARY_PROCESS_ID  "+SALARY_PROCESS_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
				int emp=Integer.parseInt(request.getParameter("employee_id"));
		         
		          CallableStatement call1=con.prepareCall("call  hrm_pay_calc_earn_indiv(?,?,?,?,?,?,?,?,?)");
		         
		          
		          call1.setInt(1, unit_code);
		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call1.setString(3,PAY_BILL_GROUP_ID);
		          call1.setInt(4,SALARY_YEAR);
		          call1.setInt(5,SALARY_MONTH);	
		          call1.setInt(6,SALARY_PROCESS_ID);
		          call1.setInt(7, SALARY_YEAR);
		          call1.setInt(8, SALARY_MONTH);
		          call1.setInt(9, emp);
		          call1.execute();
		         
		          CallableStatement call=con.prepareCall("call hrm_pay_calc_deductns_indiv(?,?,?,?,?,?)");
		          call.setInt(1,SALARY_PROCESS_ID);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setString(3,PAY_BILL_GROUP_ID);
		          call.setInt(4,SALARY_YEAR);
		          call.setInt(5,SALARY_MONTH);	
		          call.setInt(6, emp);
		          call.execute();
		          
		         PreparedStatement ps=null;
		         ps=con.prepareStatement("update HRM_PAY_REG_BILL_PROCESS_MST set PAYBILL_PROC_REQUIRED='N' where PAY_PROCESS_ID="+SALARY_PROCESS_ID);
		          i=0;
		         i=ps.executeUpdate();
		          
		         
			
			}
			else if(command.equalsIgnoreCase("PayBill_Process_sup"))
			{
				System.out.println("Come to Supplement Processing");
				 xml=xml+"<command>PayBill_Process</command>";	
				System.out.println("unit_code "+unit_code );
				System.out.println("ACCOUNTING_FOR_OFFICE_ID  "+ACCOUNTING_FOR_OFFICE_ID );
				System.out.println("PAY_BILL_GROUP_ID  "+PAY_BILL_GROUP_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
				System.out.println("SALARY_PROCESS_ID  "+SALARY_PROCESS_ID );
				System.out.println("SALARY_YEAR  "+SALARY_YEAR );
				System.out.println("SALARY_MONTH  "+SALARY_MONTH );
	
		         
		          CallableStatement call1=con.prepareCall("call hrm_pay_calc_earn_sup(?,?,?,?,?,?)");
		         
		          
		          call1.setInt(1, unit_code);
		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call1.setString(3,PAY_BILL_GROUP_ID);
		          call1.setInt(4,SALARY_YEAR);
		          call1.setInt(5,SALARY_MONTH);	
		          call1.setInt(6,SALARY_PROCESS_ID);
		          call1.execute();
		         
		          CallableStatement call=con.prepareCall("call hrm_pay_calc_dedn_sup(?,?,?,?,?,?)");
		          
		          call.setInt(1, unit_code);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setInt(3,SALARY_PROCESS_ID);
		          call.setString(4,PAY_BILL_GROUP_ID);
		          call.setInt(5,SALARY_YEAR);
		          call.setInt(6,SALARY_MONTH);		          
		          call.execute();
		          
//		         PreparedStatement ps=null;
//		         ps=con.prepareStatement("update HRM_PAY_REG_BILL_PROCESS_MST set PAYBILL_PROC_REQUIRED='N' where PAY_PROCESS_ID="+SALARY_PROCESS_ID);
//		          i=0;
//		         i=ps.executeUpdate();
		          
		         
			
			}
			else if(command.equalsIgnoreCase("Deductions"))
			{
			      CallableStatement call=con.prepareCall("call hrm_pay_calc_deductions(?,?,?,?,?)");
		          call.setInt(1,SALARY_PROCESS_ID);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setString(3,PAY_BILL_GROUP_ID);
		          call.setInt(4,SALARY_YEAR);
		          call.setInt(5,SALARY_MONTH);		          
		          call.execute();
		          
		          
		         
		         
		          xml=xml+"<command>Deductions</command>";
				
			}
			else if(command.equalsIgnoreCase("Recovery"))
			{
				System.out.println("This is recovery");
				
			      CallableStatement call=con.prepareCall("call hrm_pay_pre_proc_recov(?,?,?,?,?)");
		          call.setInt(1,SALARY_PROCESS_ID);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setString(3,PAY_BILL_GROUP_ID);
		          call.setInt(4,SALARY_YEAR);
		          call.setInt(5,SALARY_MONTH);		          
		          call.execute();
		          
		          
		       
		          
		          xml=xml+"<command>Recovery</command>";
			}
			
			else if(command.equalsIgnoreCase("PreprocessEarn"))
			{
				  xml=xml+"<command>EarningsPreprocess</command>";
				  try
				  {
			      CallableStatement call3=con.prepareCall("call hrm_pay_pre_proc_inclsn(?,?,?,?,?)");
		          call3.setInt(1,SALARY_PROCESS_ID);
		          call3.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call3.setString(3,PAY_BILL_GROUP_ID);
		          call3.setInt(4,SALARY_YEAR);
		          call3.setInt(5,SALARY_MONTH);		          
		          call3.execute();
		          
				  }
				  catch(Exception e)
				  {
					  System.out.println("Error :"+e);
				  }
				
				
				
		          CallableStatement call1=con.prepareCall("{call hrm_pay_pre_proc_earn(?,?,?,?,?)}");
		          call1.setInt(1,SALARY_PROCESS_ID);
		          call1.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call1.setString(3,PAY_BILL_GROUP_ID);
		          call1.setInt(4,SALARY_YEAR);
		          call1.setInt(5,SALARY_MONTH);		          
		          call1.execute();
		          
		          CallableStatement call2=con.prepareCall("{call hrm_pay_pre_proc_revoke(?,?,?,?,?)}");
		          call2.setInt(1,SALARY_PROCESS_ID);
		          call2.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call2.setString(3,PAY_BILL_GROUP_ID);
		          call2.setInt(4,SALARY_YEAR);
		          call2.setInt(5,SALARY_MONTH);		          
		          call2.execute();
//		          
		          CallableStatement call3=con.prepareCall("{call  hrm_pay_calc_earn(?,?,?,?,?,?,?,?)}");
		          call3.setInt(1, unit_code);
		          call3.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call3.setString(3,PAY_BILL_GROUP_ID);
		          call3.setInt(4,SALARY_YEAR);
		          call3.setInt(5,SALARY_MONTH);	
		          call3.setInt(6,SALARY_PROCESS_ID);
		          call3.setInt(7, SALARY_YEAR);
		          call3.setInt(8, SALARY_MONTH);
		          call3.execute();
//		         
		          CallableStatement call=con.prepareCall("call hrm_pay_calc_deductions(?,?,?,?,?)");
		          call.setInt(1,SALARY_PROCESS_ID);
		          call.setInt(2,ACCOUNTING_FOR_OFFICE_ID);
		          call.setString(3,PAY_BILL_GROUP_ID);
		          call.setInt(4,SALARY_YEAR);
		          call.setInt(5,SALARY_MONTH);		          
		          call.execute();
//		          
		         PreparedStatement ps=null;
		         ps=con.prepareStatement("update HRM_PAY_REG_BILL_PROCESS_MST set PAYBILL_PROC_REQUIRED='N' where PAY_PROCESS_ID="+SALARY_PROCESS_ID);
		          i=0;
		         i=ps.executeUpdate();
		          
		        
		          
		          
			}
			else if(command.equalsIgnoreCase("Reprocess"))
			{
				System.out.println("This is Reprocess");
				xml=xml+"<command>Reprocess</command>";
				try{
					ResultSet rs = null;
				PreparedStatement ps = null;
					
					 		String sql="SELECT employee_id " 
							 +"FROM HRM_PAY_REG_BILL_PROC_INCLSN " 
							 +"WHERE accounting_for_office_id="+ACCOUNTING_FOR_OFFICE_ID+" " 
							 +"AND pay_process_month         ="+SALARY_MONTH+" " 
							 +"AND pay_process_year          ="+SALARY_YEAR+" " 
							 +"AND PAY_PROCESS_ID            ="+SALARY_PROCESS_ID+" " 
							 +"AND PAY_BILL_GROUP_ID            ="+PAY_BILL_GROUP_ID+" " 
							 +"AND employee_id NOT          IN " 
							 +"  (SELECT employee_id " 
							 +"  FROM hrm_pay_emp_earnings_trn " 
							 +"  WHERE accounting_for_office_id="+ACCOUNTING_FOR_OFFICE_ID+" "  
							 +"  AND pay_element_id            ='E01' " 
							 +"  AND SALARY_MONTH              ="+SALARY_MONTH+" " 
							 +"  AND PAY_BILL_GROUP_ID              ="+PAY_BILL_GROUP_ID+" " 
							 +"  AND salary_year               ="+SALARY_YEAR+""
							 +"  AND salary_process_id         ="+SALARY_PROCESS_ID+" " 
							 +"  )" ;
					 		 ps=con.prepareStatement(sql);
			          rs=ps.executeQuery();
			         // int count=0;
			            //  xml=xml+"<flag>success</flag>";
			           // html="<table cellspacing=0 cellpadding=0 border=0 width=100%>";
			          //  boolean bool=false;
			          System.out.println("******"+sql);
			            while (rs.next()) {
							xml = xml + "<reprocess>";
							xml = xml + "<empid>" + rs.getInt("EMPLOYEE_ID")
									+ "</empid>";
							/*xml = xml + "<empname>" + rs.getString("EMPLOYEE_NAME")
									+ "</empname>";
							xml = xml + "<initial>" + rs.getString("EMPLOYEE_INITIAL")
									+ "</initial>";
							xml = xml + "<designation>" + rs.getString("DESIGNATION")
									+ "</designation>";
							xml = xml + "<dob>" + rs.getString("dob") + "</dob>";
							xml = xml + "<gpf>" + rs.getString("GPF_NO") + "</gpf>";*/
							xml = xml + "</reprocess>";
							System.out.println("ok-"+xml);
						//	count++;
						}
				}
			              catch(Exception e)
			  			{
			  				xml=xml+"<flag>failure</flag></response>";
			  				System.out.println("exception thrown "+ e);
			  				
			  			}
		          
		          
		       
		          
		          xml=xml+"<command>Reprocess</command>";
			}
			
			xml=xml+"<flag>success</flag></response>";
					
			
			}
			
			catch(Exception e)
			{
				xml=xml+"<flag>failure</flag></response>";
				System.out.println("exception thrown "+ e);
				
			}
		    
			out.print(xml);
			System.out.println("xml  "+xml);
	        
	        out.close();
	        }
}