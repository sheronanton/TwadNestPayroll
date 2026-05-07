package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class Hrm_Emp_Increment_Master_Updation extends HttpServlet {
	String command = "";
	String xml = "";
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		System.out.println("Welcome to Double Wages Servlet");
		Connection con = null;
		ResultSet result = null;
		ResultSet res=null;
		PreparedStatement ps = null;
		int cnt=0;
		PrintWriter out=response.getWriter();
	
		try {

			 LoadDriver driver = new LoadDriver();
			con=driver.getConnection();

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}

	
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
        int count=0;
        System.out.println("welcome");
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        String html="";
        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String command=request.getParameter("command");
	
		 System.out.println("welcome"+command);
	try{
		
			
	 if(command.equalsIgnoreCase("getsubgroup"))
		{

			xml="<response><command>getsubgroup</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=(request.getParameter("group_id"));
			System.out.println(group_id);
			try{
			ps=con.prepareStatement("select  PAY_BILL_SUBGROUP_ID,PAY_BILL_SUB_GROUP_DESC from HRM_PAY_BILL_SUBGROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and  PAY_BILL_GROUP_ID=?::varchar");
			ps.setInt(1,off_id );
			ps.setInt(2,unit_id );
			ps.setString(3,group_id );
			res=ps.executeQuery();
			System.out.println();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<sub_id>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</sub_id>";
				xml=xml+"<sub_desc>"+res.getString("PAY_BILL_SUB_GROUP_DESC")+"</sub_desc>";
				xml=xml+"</count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			xml=xml+"</response>";
			}

			catch(Exception e){
				xml=xml+"<flag>failure</flag>";
			}
	
	
			
			
			
		}
	 
	 else if(command.equalsIgnoreCase("getEmployee")){
		 xml="";
		 
		 xml="<response>";
			System.out.println("Enter into getEmployee");
			xml=xml+"<command>getEmployee</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			System.out.println(unit_id);
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			System.out.println(off_id);
			String group_id=request.getParameter("group_id");
			System.out.println(group_id);
			String pay_subgroup_id=request.getParameter("pay_subgroup_id");
			System.out.println(pay_subgroup_id);
			
		
			//System.out.println(group_id);
			try{
			ps=con.prepareStatement("SELECT EMP.EMPLOYEE_ID AS EMPLOYEE_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION, " 
					+"  INCREMENT_QTR, " 
					+"  PROCESS_FLOW_ID, " 

					+"  SANC_PROC_NO, " 
					+"  SAN_PROC_DATE " 
					
					+" FROM " 
					+"  (SELECT EMPLOYEE_ID " 
					+"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
					+"  WHERE ACCOUNTING_UNIT_ID    =? " 
					+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
					+"  AND PAY_BILL_GROUP_ID       =? " 
					+"  AND PAY_BILL_SUBGROUP_ID    =? " 
					+"  )emp " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,INCREMENT_QTR,PROCESS_FLOW_ID,SANC_PROC_NO,to_char(SAN_PROC_DATE,'dd/mm/yyyy') as SAN_PROC_DATE FROM HRM_PAY_EMP_INCREMENT_MST " 
					+"  )qtr " 
					+"ON qtr.EMPLOYEE_ID=emp.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,EMPLOYEE_NAME,EMPLOYEE_INITIAL FROM HRM_MST_EMPLOYEES " 
					+"  )MSTE " 
					+"ON MSTE.EMPLOYEE_ID=EMP.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " 
					+"  ) POST " 
					+"ON EMP.EMPLOYEE_ID=POST.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " 
					+"  )DESG " 
					+"ON DESG.DESIGNATION_ID=POST.DESIGNATION_ID");
			ps.setInt(1,unit_id );
			ps.setInt(2,off_id );
			ps.setString(3,group_id );
			ps.setString(4,pay_subgroup_id );
			
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<emp_name>"+res.getString("EMP_NAME")+"</emp_name>";
				xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";
				xml=xml+"<INCREMENTQTR>"+res.getInt("INCREMENT_QTR")+"</INCREMENTQTR>";
				xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				xml=xml+"<SANC_PROC_NO>"+res.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
				xml=xml+"<SAN_PROC_DATE>"+res.getString("SAN_PROC_DATE")+"</SAN_PROC_DATE>";
				
				
				xml=xml+"</count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
			}
			catch(Exception e){
				
				System.out.println("Exception "+e);
				
				xml=xml+"<flag>failure</flag>";
			}
			xml=xml+"</response>";
			ps.close();
			res.close();
	}
	 else if(command.equalsIgnoreCase("Update"))
	 {
		 PreparedStatement ps1=null;
		 xml="";
		   String values=request.getParameter("value");
		   String sancno=request.getParameter("sancprocno");
		   String sancdate=request.getParameter("sancdate");
		   int acc_unit_id=Integer.parseInt(request.getParameter("unit_code"));
		   int acc_office_id=Integer.parseInt(request.getParameter("off_id"));
		   System.out.println("get value from sanction "+sancno+""+sancdate);
		   String[] arr=values.split(",");
		   int len=arr.length/2;
    	   System.out.println("array length "+arr.length+""+len);
    	   System.out.println();
    	   for(int i=0;i<arr.length;i++)
    		   System.out.println("Array Value"+arr[i]);
		   
		  try
		  {
		 

				for(int i=0;i<arr.length ; i=i+2)
		    	{
					
					ps1=null;
					ps=null;
					ps1=con.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_EMP_INCREMENT_MST where EMPLOYEE_ID=?");			
					ps1.setInt(1, Integer.parseInt(arr[i]));
					res=ps1.executeQuery();
					if(res.next()){
						System.out.println("update   "+Integer.parseInt(arr[i+1]));
		 ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INCREMENT_MST " 
+"SET INCREMENT_QTR   = ?, " 
+"  SANC_PROC_NO= ?, " 
+"  SAN_PROC_DATE= to_date(?,'dd/mm/yyyy'), " 
+"  UPDATED_BY_USER_ID= ?, " 
+"  UPDATED_DATE      = ?, " 
+"  PROCESS_FLOW_ID   = 'MD' " 
+"WHERE EMPLOYEE_ID   =?");
		 
		       ps.setInt(1, Integer.parseInt(arr[i+1]));
		       ps.setString(2,sancno);
		       ps.setString(3,sancdate);
		       ps.setString(4,updatedby );
		       ps.setTimestamp(5, ts);
		       ps.setInt(6, Integer.parseInt(arr[i]));
		       ps.executeQuery();
					}
					else
					{
						System.out.println("insert   "+Integer.parseInt(arr[i+1]));
						ps=con.prepareStatement("INSERT " +
								"INTO HRM_PAY_EMP_INCREMENT_MST " +
								"  ( " +
								"    EMPLOYEE_ID, " +
								"    INCREMENT_QTR, " +
								"    SAN_PROC_DATE, " +
								"    ACCOUNTING_UNIT_ID, " +
								"    ACCOUNTING_FOR_OFFICE_ID, " +
								"    UPDATED_BY_USER_ID, " +
								"    UPDATED_DATE, " +
								"    PROCESS_FLOW_ID, " +
								"    SANC_PROC_NO " +
								"  ) " +
								"  VALUES " +
								"  ( " +
								"    ?, " +
								"    ?, " +
								"    to_date(?,'dd/mm/yyyy'), " +
								"    ?, " +
								"    ?, " +
								"    ?, " +
								"    ?, " +
								"    ?, " +
								"    ? " +
								"  )");
						
						  ps.setInt(1, Integer.parseInt(arr[i]));
						  ps.setInt(2, Integer.parseInt(arr[i+1]));
						  ps.setString(3,sancdate);
						  ps.setInt(4,acc_unit_id);
						  ps.setInt(5,acc_office_id);
						   ps.setString(6,updatedby );
					       ps.setTimestamp(7, ts);
					       ps.setString(8,"CR");
					       ps.setString(9,sancno);
					       ps.executeUpdate();
					}
		       
	    	}
			 xml=xml+"<response><command>Update</command>";
			 xml=xml+"<flag>success</flag>";
			 xml=xml+"</response>";
		 
		 
		 
		 
		  }
		  catch(Exception e)
		  {
			  System.out.println("Exception thrown" +e);
			  xml=xml+"<response><command>Update</command>";
				 xml=xml+"<flag>failure</flag>";
				 xml=xml+"</response>";
		  }
		 ps.close();
		 
	 }
	 else if(command.equalsIgnoreCase("Validate"))
	 {
		 xml="";
		 PreparedStatement ps1=null;
		   String values=request.getParameter("value");
		   String sancno=request.getParameter("sancprocno");
		   String sancdate=request.getParameter("sancdate");
		   int acc_unit_id=Integer.parseInt(request.getParameter("unit_code"));
		   int acc_office_id=Integer.parseInt(request.getParameter("off_id"));
		   String[] arr=values.split(",");
		   int len=arr.length/2;
  	   System.out.println("array length "+arr.length+""+len);
  	   System.out.println();
  	   for(int i=0;i<arr.length;i++)
  		   System.out.println("Array Value"+arr[i]);
		   
		  try
		  {
		 
		 
		 
//		 ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INCREMENT_MST " 
//+"SET INCREMENT_QTR   = ?, " 
//+"  SANC_PROC_NO= ?, " 
//+"  SAN_PROC_DATE= to_date(?,'dd/mm/yyyy'), " 
//+"  UPDATED_BY_USER_ID= ?, " 
//+"  UPDATED_DATE      = ?, " 
//+"  PROCESS_FLOW_ID   = 'FR' " 
//+"WHERE EMPLOYEE_ID   =?");
		 
			for(int i=0;i<arr.length ; i=i+2)
	    	{
				 
				ps1=null;
				ps=null;
				ps1=con.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_EMP_INCREMENT_MST where EMPLOYEE_ID=?");			
				ps1.setInt(1, Integer.parseInt(arr[i]));
				res=ps1.executeQuery();
				if(res.next()){
	 ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INCREMENT_MST " 
+"SET INCREMENT_QTR   = ?, " 
+"  SANC_PROC_NO= ?, " 
+"  SAN_PROC_DATE= to_date(?,'dd/mm/yyyy'), " 
+"  UPDATED_BY_USER_ID= ?, " 
+"  UPDATED_DATE      = ?, " 
+"  PROCESS_FLOW_ID   = 'FR' " 
+"WHERE EMPLOYEE_ID   =?");
	 
	       ps.setInt(1, Integer.parseInt(arr[i+1]));
	       ps.setString(2,sancno);
	       ps.setString(3,sancdate);
	       ps.setString(4,updatedby );
	       ps.setTimestamp(5, ts);
	       ps.setInt(6, Integer.parseInt(arr[i]));
	       ps.executeQuery();
				}
				else
				{
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_EMP_INCREMENT_MST " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    INCREMENT_QTR, " +
							"    SAN_PROC_DATE, " +
							"    ACCOUNTING_UNIT_ID, " +
							"    ACCOUNTING_FOR_OFFICE_ID, " +
							"    UPDATED_BY_USER_ID, " +
							"    UPDATED_DATE, " +
							"    PROCESS_FLOW_ID, " +
							"    SANC_PROC_NO " +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    ?, " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ? " +
							"  )");
					
					  ps.setInt(1, Integer.parseInt(arr[i]));
					  ps.setInt(2, Integer.parseInt(arr[i+1]));
					  ps.setString(3,sancdate);
					  ps.setInt(4,acc_unit_id);
					  ps.setInt(5,acc_office_id);
					   ps.setString(6,updatedby );
				       ps.setTimestamp(7, ts);
				       ps.setString(8,"FR");
				       ps.setString(9,sancno);
				       ps.executeUpdate();
				}
	       
    	}
			 xml=xml+"<response><command>Validate</command>";
			 xml=xml+"<flag>success</flag>";
			 xml=xml+"</response>";
		 
		 
		 
		 
		  }
		  catch(Exception e)
		  {
			  System.out.println("Exception thrown" +e);
			  xml=xml+"<response><command>Validate</command>";
				 xml=xml+"<flag>failure</flag>";
				 xml=xml+"</response>";
		  }
	
		 ps.close();
	 
	 }
	 else if(command.equalsIgnoreCase("getQuarter"))
	 {
		xml="";
		xml=xml+"<response><command>getQuarter</command>";
		int employee=Integer.parseInt(request.getParameter("emp_id"));
		String sql="SELECT INCREMENT_QTR,SANC_PROC_NO,to_char(SAN_PROC_DATE,'dd/mm/yyyy')as SAN_PROC_DATE,PROCESS_FLOW_ID  FROM HRM_PAY_EMP_INCREMENT_MST WHERE EMPLOYEE_ID="+employee;
	    Statement stmt=con.createStatement();
	    ResultSet rest=stmt.executeQuery(sql);
	    if (rest.next()){
	    	xml=xml+"<flag>success</flag>";
	    	xml=xml+"<quarterNo>"+rest.getInt("INCREMENT_QTR")+"</quarterNo>";
	    xml=xml+"<SANC_PROC_NO>"+rest.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
	    xml=xml+"<SAN_PROC_DATE>"+rest.getString("SAN_PROC_DATE")+"</SAN_PROC_DATE>";
	    xml=xml+"<PROCESS_FLOW_ID>"+rest.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
	    }
	    else{
	    	xml=xml+"<flag>falilure</flag>";
	    }
	     xml=xml+"</response>";
	     stmt.close();
	     rest.close();
		 
	 }

	 else if(command.equalsIgnoreCase("UpdateQuarter"))
	 {
		 xml="";
			xml=xml+"<response><command>UpdateQuarter</command>";
			int max=0,coutn = 0;
			int employee=Integer.parseInt(request.getParameter("Employeeid"));
			  String sancno=request.getParameter("sancprocno");
			   String sancdate=request.getParameter("sancdate");
			   int increment_qtr=Integer.parseInt(request.getParameter("increment_qtr"));
			   System.out.println("Increment quarter"+increment_qtr);
			//int change_increment_qtr=Integer.parseInt(request.getParameter("change_increment_qtr"));
			int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			java.util.Date date1 = Calendar.getInstance().getTime();
			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		      String today = formatter.format(date1);
		      PreparedStatement ps1=null;
		      try{
		      ps1=null;
				ps=null;
				ps1=con.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_EMP_INCREMENT_MST where EMPLOYEE_ID=?");			
				ps1.setInt(1, employee);
				res=ps1.executeQuery();
				if(res.next()){
	 ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INCREMENT_MST " 
+"SET INCREMENT_QTR   = ?, " 
+"  SANC_PROC_NO= ?, " 
+"  SAN_PROC_DATE= to_date(?,'dd/mm/yyyy'), " 
+"  UPDATED_BY_USER_ID= ?, " 
+"  UPDATED_DATE      = ?, " 
+"  PROCESS_FLOW_ID   = 'CR' " 
+"WHERE EMPLOYEE_ID   =?");
	 
	       ps.setInt(1, increment_qtr);
	       ps.setString(2,sancno);
	       ps.setString(3,sancdate);
	       ps.setString(4,updatedby );
	       ps.setTimestamp(5, ts);
	       ps.setInt(6,employee);
	       ps.executeQuery();
				}
				else
				{
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_EMP_INCREMENT_MST " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    INCREMENT_QTR, " +
							"    SAN_PROC_DATE, " +
							"    ACCOUNTING_UNIT_ID, " +
							"    ACCOUNTING_FOR_OFFICE_ID, " +
							"    UPDATED_BY_USER_ID, " +
							"    UPDATED_DATE, " +
							"    PROCESS_FLOW_ID, " +
							"    SANC_PROC_NO " +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    ?, " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ? " +
							"  )");
					
					  ps.setInt(1, employee);
					  ps.setInt(2, increment_qtr);
					  ps.setString(3,sancdate);
					  ps.setInt(4,cmbAcc_UnitCode);
					  ps.setInt(5,cmbOffice_code);
					   ps.setString(6,updatedby );
				       ps.setTimestamp(7, ts);
				       ps.setString(8,"CR");
				       ps.setString(9,sancno);
				       ps.executeUpdate();
				}
			
			 xml=xml+"<flag>success</flag>";
			 xml=xml+"</response>";
		 
				
		}
		catch(Exception e)
		{
			 System.out.println("Exception thrown" +e);
			  xml=xml+"<response><command>UpdateQuarter</command>";
				 xml=xml+"<flag>failure</flag>";
				 xml=xml+"</response>";
		}
		      }
			
			
	 
	 else if(command.equalsIgnoreCase("ValidateQuarter"))
	 {
		 xml="";
			xml=xml+"<response><command>ValidateQuarter</command>";
			int max=0,coutn=0;
			int employee=Integer.parseInt(request.getParameter("Employeeid"));
			String sancno=request.getParameter("sancprocno");
			String sancdate=request.getParameter("sancdate");
			int increment_qtr=Integer.parseInt(request.getParameter("increment_qtr"));
		//	int change_increment_qtr=Integer.parseInt(request.getParameter("change_increment_qtr"));
			int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			java.util.Date date1 = Calendar.getInstance().getTime();
			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		      String today = formatter.format(date1);
		      PreparedStatement ps1=null;
		      try{
		      ps1=null;
				ps=null;
				ps1=con.prepareStatement("select PROCESS_FLOW_ID from HRM_PAY_EMP_INCREMENT_MST where EMPLOYEE_ID=?");			
				ps1.setInt(1, employee);
				res=ps1.executeQuery();
				if(res.next()){
	 ps=con.prepareStatement("UPDATE HRM_PAY_EMP_INCREMENT_MST " 
+"SET INCREMENT_QTR   = ?, " 
+"  SANC_PROC_NO= ?, " 
+"  SAN_PROC_DATE= to_date(?,'dd/mm/yyyy'), " 
+"  UPDATED_BY_USER_ID= ?, " 
+"  UPDATED_DATE      = ?, " 
+"  PROCESS_FLOW_ID   = 'FR' " 
+"WHERE EMPLOYEE_ID   =?");
	 
	       ps.setInt(1, increment_qtr);
	       ps.setString(2,sancno);
	       ps.setString(3,sancdate);
	       ps.setString(4,updatedby );
	       ps.setTimestamp(5, ts);
	       ps.setInt(6,employee);
	       ps.executeQuery();
				}
				else
				{
					ps=con.prepareStatement("INSERT " +
							"INTO HRM_PAY_EMP_INCREMENT_MST " +
							"  ( " +
							"    EMPLOYEE_ID, " +
							"    INCREMENT_QTR, " +
							"    SAN_PROC_DATE, " +
							"    ACCOUNTING_UNIT_ID, " +
							"    ACCOUNTING_FOR_OFFICE_ID, " +
							"    UPDATED_BY_USER_ID, " +
							"    UPDATED_DATE, " +
							"    PROCESS_FLOW_ID, " +
							"    SANC_PROC_NO " +
							"  ) " +
							"  VALUES " +
							"  ( " +
							"    ?, " +
							"    ?, " +
							"    to_date(?,'dd/mm/yyyy'), " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ?, " +
							"    ? " +
							"  )");
					
					  ps.setInt(1, employee);
					  ps.setInt(2, increment_qtr);
					  ps.setString(3,sancdate);
					  ps.setInt(4,cmbAcc_UnitCode);
					  ps.setInt(5,cmbOffice_code);
					   ps.setString(6,updatedby );
				       ps.setTimestamp(7, ts);
				       ps.setString(8,"FR");
				       ps.setString(9,sancno);
				       ps.executeUpdate();
				}
			
			 xml=xml+"<flag>success</flag>";
			 xml=xml+"</response>";
		 
				
		}
		catch(Exception e)
		{
			 System.out.println("Exception thrown" +e);
			  xml=xml+"<response><command>UpdateQuarter</command>";
				 xml=xml+"<flag>failure</flag>";
				 xml=xml+"</response>";
		}
			
			
			
	 
		      }	 
	
		
		out.print(xml);
		System.out.println("Html  " +xml);
	   }
	catch(Exception e){
		
		System.out.println("ERROR : "+e);
		
	}
		out.close();
}
}
