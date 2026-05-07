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
public class Hrm_Emp_HRA_CCA_grade_Updation_Serv extends HttpServlet {
	String command = "";
	String xml = "";
	String [] break_slno;
	String [] hra_grade;
	String [] cca_grade;
	String [] hravalue;
	String [] ccavalue;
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
		ResultSet res1=null;
		ResultSet res2=null;
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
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
	
		 System.out.println("welcome "+command);
	try{
		xml="";
			
	 if(command.equalsIgnoreCase("getsubgroup"))
		{

			xml="<response><command>getsubgroup</command>";
			int unit_id=Integer.parseInt(request.getParameter("unit_code"));
			int off_id=Integer.parseInt(request.getParameter("off_id"));
			String group_id=request.getParameter("group_id");
			System.out.println(group_id);
			try{
			ps=con.prepareStatement("select  PAY_BILL_SUBGROUP_ID,PAY_BILL_SUB_GROUP_DESC from HRM_PAY_BILL_SUBGROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=? and  PAY_BILL_GROUP_ID=?");
			ps.setInt(1,off_id );
			ps.setInt(2,unit_id );
			ps.setString(3,group_id );
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				xml=xml+"<sub_id>"+res.getInt("PAY_BILL_SUBGROUP_ID")+"</sub_id>";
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
			int unit_id=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			System.out.println(unit_id);
			int off_id=Integer.parseInt(request.getParameter("cmbOffice_code"));
			System.out.println(off_id);
//			String group_id=request.getParameter("pay_group_id");
//			System.out.println(group_id);
//			int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));
//			System.out.println(pay_subgroup_id);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			
			
		
			//System.out.println(group_id);
			try{
			ps=con.prepareStatement("SELECT EMP.EMPLOYEE_ID AS EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION, " 
					+"  INCREMENT_QTR, " 
					+"  PROCESS_FLOW_ID " 
					
					+" FROM " 
					+"  (SELECT EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID " 
					+"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
					+"  WHERE ACCOUNTING_UNIT_ID    =? " 
					+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
				
			        +"	AND EMPLOYEE_ID=?" 
					+"  )emp " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,INCREMENT_QTR,PROCESS_FLOW_ID FROM HRM_PAY_EMP_INCREMENT_MST " 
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
//			ps.setString(3,group_id );
//			ps.setInt(4,pay_subgroup_id );
			ps.setInt(3,emp_id );
			res=ps.executeQuery();
			if(res.next()){
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<emp_name>"+res.getString("EMP_NAME")+"</emp_name>";
				xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";	
				xml=xml+"<PAY_BILL_GROUP_ID>"+res.getString("PAY_BILL_GROUP_ID")+"</PAY_BILL_GROUP_ID>";	
				xml=xml+"<PAY_BILL_SUBGROUP_ID>"+res.getString("PAY_BILL_SUBGROUP_ID")+"</PAY_BILL_SUBGROUP_ID>";	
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
	 if (command.equalsIgnoreCase("add")) {
		 xml="<response>";
	        xml = xml+"<command>add</command>";
		    try {
		  
		    
		        break_slno=request.getParameterValues("break_slno");
		     hra_grade=request.getParameterValues("hra_grade");
		     cca_grade=request.getParameterValues("cca_grade");
		     hravalue=request.getParameterValues("hravalue");
		     ccavalue=request.getParameterValues("ccavalue");
//		        int unit_id=Integer.parseInt(request.getParameter("unit_code"));
//				int off_id=Integer.parseInt(request.getParameter("off_id"));			
//				int group_id=Integer.parseInt(request.getParameter("group_id"));			
//				int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));				
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
				
				for(int i=0;i<break_slno.length;i++){
					System.out.println(break_slno[i]);
					System.out.println(Integer.parseInt(hravalue[i]));
					System.out.println(Integer.parseInt(ccavalue[i]));
				}
		        for(int i=0;i<break_slno.length;i++){
		        	//System.out.println(inc_quarter);
		        	System.out.println(i);
		        	System.out.println(break_slno[i]);
		        	//String employee_id=emp_id[i];
		    ps1=con.prepareStatement("SELECT   PROCESS_FLOW_ID FROM HRM_PAY_ELIGIBLE_HRA_CCA where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=? and ATTENDANCE_BREAKUP_SLNO=?");
	    	ps1.setInt(1,emp_id);
	    	ps1.setInt(2, syear);
	    	ps1.setInt(3,smonth);
	    	ps1.setInt(4,Integer.parseInt(break_slno[i]));
	    	result=ps1.executeQuery();
	    	if(result.next()){
	    		System.out.println("Come Here");
	    		
	    		if(!result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR") ){
	    			System.out.println("Process");
	    			PreparedStatement ps3=null;
	    			try{
	    			ps3=con.prepareStatement("UPDATE HRM_PAY_ELIGIBLE_HRA_CCA " +
	    					"SET ELIGIBLE_HRA_CLASS_CODE = ?, " +
	    					"  ELIGIBLE_CCA_CLASS_CODE   = ?, " +
	    					"  UPDATED_BY_USER_ID        = ?, " +
	    					"  UPDATED_DATE              = now(), " +
	    					"  PROCESS_FLOW_ID           = ?, " +
	    					"  ELIGIBLE_HRA_VALUE           = ?, " +
	    					"  ELIGIBLE_CCA_VALUE           = ? " +
	    					"WHERE EMPLOYEE_ID           =? " +
	    					"AND SALARY_YEAR             =? " +
	    					"AND SALARY_MONTH            =? " +
	    					"AND ATTENDANCE_BREAKUP_SLNO =?");
	    			
	    			ps3.setString(1, hra_grade[i]);	    		
	    			ps3.setString(2, cca_grade[i]);
	    			ps3.setString(3, updatedby);	
	    			ps3.setString(4, "CR");	
	    			ps3.setInt(5,Integer.parseInt(hravalue[i]));
	    			ps3.setInt(6,Integer.parseInt(ccavalue[i]));
	    			ps3.setInt(7,emp_id);
	    			ps3.setInt(8, syear);
	    			ps3.setInt(9,smonth);
	    			ps3.setInt(10,Integer.parseInt(break_slno[i]));
	    			ps3.executeUpdate();	
	    		//   con.commit();
	    		  cnt++;
	    			}
	    			catch(Exception e){
	    				System.out.println("ERROR "+e);
	    			}
//	    		}
	    		System.out.println("Record already in db");
	    	}
	    	}
	    	else{
	    		ps=null;
	    		ps = con.prepareStatement("INSERT " +
	    				"INTO HRM_PAY_ELIGIBLE_HRA_CCA " +
	    				"  ( " +
	    				"    EMPLOYEE_ID, " +
	    				"    SALARY_YEAR, " +
	    				"    SALARY_MONTH, " +
	    				"    ATTENDANCE_BREAKUP_SLNO, " +
	    				"    ELIGIBLE_HRA_CLASS_CODE, " +
	    				"    ELIGIBLE_CCA_CLASS_CODE, " +
	    				"    UPDATED_BY_USER_ID, " +
	    				"    UPDATED_DATE, " +
	    				"    PROCESS_FLOW_ID, " +
	    				"    ELIGIBLE_HRA_VALUE, " +
	    				"    ELIGIBLE_CCA_VALUE " +
	    				"  ) " +
	    				"  VALUES " +
	    				"  ( " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    now(), " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?  " +
	    				"  )");
	    	ps.setInt(1, emp_id);
	      	ps.setInt(2, syear);
	      	ps.setInt(3, smonth);
	    	ps.setInt(4, Integer.parseInt(break_slno[i]));
	    	ps.setString(5, hra_grade[i]);
	    	ps.setString(6, cca_grade[i]);
		    ps.setString(7, updatedby);	
		    ps.setString(8, "CR");	
			ps.setInt(9,Integer.parseInt(hravalue[i]));
			ps.setInt(10,Integer.parseInt(ccavalue[i]));
		    ps.executeUpdate();	
//		   con.commit();
		  cnt++;
	    	}
		        }
		        System.out.println(cnt);
		        if(cnt>0)
		        xml=xml+"<flag>success</flag>";
		        else
		        	xml=xml+"<flag>failure</flag>";
//		        ps.close();
//		        con.commit();
		    } catch (Exception e) {
		    	xml=xml+"<flag>failure</flag>";
		        e.printStackTrace();
		    }
		    xml=xml+"</response>";
		}
	 else if(command.equalsIgnoreCase("Validate"))
	 {
		 xml="<response>";
	        xml = xml+"<command>validate</command>";
		    try {
		  
		    
		        break_slno=request.getParameterValues("break_slno");
		     hra_grade=request.getParameterValues("hra_grade");
		     cca_grade=request.getParameterValues("cca_grade");
		     hravalue=request.getParameterValues("hravalue");
		     ccavalue=request.getParameterValues("ccavalue");
//		        int unit_id=Integer.parseInt(request.getParameter("unit_code"));
//				int off_id=Integer.parseInt(request.getParameter("off_id"));			
//				int group_id=Integer.parseInt(request.getParameter("group_id"));			
//				int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));				
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				int syear=Integer.parseInt(request.getParameter("syear"));
				int smonth=Integer.parseInt(request.getParameter("smonth"));
		
//				for(int i=0;i<break_slno.length;i++){
//					System.out.println(break_slno[i]);
//				}
		        for(int i=0;i<break_slno.length;i++){
		        	//System.out.println(inc_quarter);
		        	System.out.println(i);
		        	System.out.println(break_slno[i]);
		        	//String employee_id=emp_id[i];
		    ps1=con.prepareStatement("SELECT   PROCESS_FLOW_ID FROM HRM_PAY_ELIGIBLE_HRA_CCA where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=? and ATTENDANCE_BREAKUP_SLNO=?");
	    	ps1.setInt(1,emp_id);
	    	ps1.setInt(2, syear);
	    	ps1.setInt(3,smonth);
	    	ps1.setInt(4,Integer.parseInt(break_slno[i]));
	    	result=ps1.executeQuery();
	    	if(result.next()){
	    		System.out.println("Come Here");
	    		
	    		if(result.getString("PROCESS_FLOW_ID").equalsIgnoreCase("CR") ){
	    			System.out.println("Process");
	    			PreparedStatement ps3=null;
	    			try{
	    			ps3=con.prepareStatement("UPDATE HRM_PAY_ELIGIBLE_HRA_CCA " +
	    					"SET ELIGIBLE_HRA_CLASS_CODE = ?, " +
	    					"  ELIGIBLE_CCA_CLASS_CODE   = ?, " +
	    					"  UPDATED_BY_USER_ID        = ?, " +
	    					"  UPDATED_DATE              = now(), " +
	    					"  PROCESS_FLOW_ID           = ?, " +
	    					"  ELIGIBLE_HRA_VALUE           = ?, " +
	    					"  ELIGIBLE_CCA_VALUE           = ? " +
	    					"WHERE EMPLOYEE_ID           =? " +
	    					"AND SALARY_YEAR             =? " +
	    					"AND SALARY_MONTH            =? " +
	    					"AND ATTENDANCE_BREAKUP_SLNO =?");
	    			
	    			ps3.setString(1, hra_grade[i]);	    		
	    			ps3.setString(2, cca_grade[i]);
	    			ps3.setString(3, updatedby);	
	    			ps3.setString(4, "FR");	
	    			ps3.setInt(5,Integer.parseInt(hravalue[i]));
	    			ps3.setInt(6,Integer.parseInt(ccavalue[i]));
	    			ps3.setInt(7,emp_id);
	    			ps3.setInt(8, syear);
	    			ps3.setInt(9,smonth);
	    			ps3.setInt(10,Integer.parseInt(break_slno[i]));
	    			ps3.executeUpdate();	
	    		   con.commit();
	    		  cnt++;
	    			}
	    			catch(Exception e){
	    				System.out.println("ERROR "+e);
	    			}
//	    		}
	    		System.out.println("Record already in db");
	    	}
	    	}
	    	else{
	    		ps=null;
	    		ps = con.prepareStatement("INSERT " +
	    				"INTO HRM_PAY_ELIGIBLE_HRA_CCA " +
	    				"  ( " +
	    				"    EMPLOYEE_ID, " +
	    				"    SALARY_YEAR, " +
	    				"    SALARY_MONTH, " +
	    				"    ATTENDANCE_BREAKUP_SLNO, " +
	    				"    ELIGIBLE_HRA_CLASS_CODE, " +
	    				"    ELIGIBLE_CCA_CLASS_CODE, " +
	    				"    UPDATED_BY_USER_ID, " +
	    				"    UPDATED_DATE, " +
	    				"    PROCESS_FLOW_ID, " +
	    				"    ELIGIBLE_HRA_VALUE, " +
	    				"    ELIGIBLE_CCA_VALUE " +
	    				"  ) " +
	    				"  VALUES " +
	    				"  ( " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    now(), " +
	    				"    ?, " +
	    				"    ?, " +
	    				"    ?  " +
	    				"  )");
	    	ps.setInt(1, emp_id);
	      	ps.setInt(2, syear);
	      	ps.setInt(3, smonth);
	    	ps.setInt(4, Integer.parseInt(break_slno[i]));
	    	ps.setString(5, hra_grade[i]);
	    	ps.setString(6, cca_grade[i]);
		    ps.setString(7, updatedby);	
		    ps.setString(8, "FR");	
			ps.setInt(9,Integer.parseInt(hravalue[i]));
			ps.setInt(10,Integer.parseInt(ccavalue[i]));
		    ps.executeUpdate();	
		   con.commit();
		  cnt++;
	    	}
		        }
		        System.out.println(cnt);
		        if(cnt>0)
		        xml=xml+"<flag>success</flag>";
		        else
		        	xml=xml+"<flag>failure</flag>";
//		        ps.close();
//		        con.commit();
		    } catch (Exception e) {
		    	xml=xml+"<flag>failure</flag>";
		        e.printStackTrace();
		    }
		    xml=xml+"</response>";
		}
	 else if(command.equalsIgnoreCase("breakupdetails"))
	 {
 xml="";
		 
		 xml="<response>";
			System.out.println("Enter into getBreakupdetails");
			xml=xml+"<command>breakupdetails</command>";
			
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			System.out.println(emp_id);
			int syear=Integer.parseInt(request.getParameter("syear"));
			System.out.println(syear);
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			
			
		
			System.out.println(smonth);
			try{
			ps=con.prepareStatement("SELECT REP_PERD_BREAKUP_SLNO,FROM_DATE, " 
					+"  TO_DATE, " 
					+"  OFFICE_NAME " 
					+"FROM " 
					+"  (SELECT REP_PERD_BREAKUP_SLNO,FROM_DATE, " 
					+"    TO_DATE, " 
					+"    ASSOCIATED_OFFICE_ID " 
					+"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
					+"  WHERE EMPLOYEE_ID=? " 
					+"  AND SALARY_YEAR  =? " 
					+"  AND SALARY_MONTH =? " 
					+"  )BREAK " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT OFFICE_NAME, OFFICE_ID FROM COM_MST_OFFICES " 
					+"  )office " 
					+"ON office.OFFICE_ID=break.ASSOCIATED_OFFICE_ID  order by REP_PERD_BREAKUP_SLNO");
			ps.setInt(1,emp_id );
			ps.setInt(2,syear );
			ps.setInt(3,smonth );			
			res=ps.executeQuery();
			while(res.next()){
				xml=xml+"<count>";
				java.sql.Date from_date=res.getDate("FROM_DATE");
				SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
			    
			    System.out.println(dateF.format(from_date));
			 xml=xml+"<FROM_DATE>"+dateF.format(from_date)+"</FROM_DATE>";	
				java.sql.Date to_date=res.getDate("TO_DATE");
				//SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
			    
			    System.out.println(dateF.format(to_date));
			 xml=xml+"<TO_DATE>"+dateF.format(to_date)+"</TO_DATE>";	
			 xml=xml+"<OFFICE_NAME>"+res.getString("OFFICE_NAME")+"</OFFICE_NAME>";
			 xml=xml+"<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
				xml=xml+"</count>";
				cnt++;
			}
			ps1=con.prepareStatement("SELECT CLASS_CODE, " +
					"  CLASS_DESC " +
					"FROM HRM_PAY_RANGE_COLUMNS_MST " +
					"WHERE APPLICABLE_ELEMENT_ID='E06'");
					
			res1=ps1.executeQuery();
			while(res1.next()){
				xml=xml+"<hra_count>";
				
			 xml=xml+"<CLASS_CODE>"+res1.getString("CLASS_CODE")+"</CLASS_CODE>";
			 xml=xml+"<CLASS_DESC>"+res1.getString("CLASS_DESC")+"</CLASS_DESC>";
				xml=xml+"</hra_count>";
				cnt++;
			}
			
			ps2=con.prepareStatement("SELECT CLASS_CODE, " +
					"  CLASS_DESC " +
					"FROM HRM_PAY_RANGE_COLUMNS_MST " +
					"WHERE APPLICABLE_ELEMENT_ID='E07'");
					
			res2=ps2.executeQuery();
			while(res2.next()){
				xml=xml+"<cca_count>";
				
			 xml=xml+"<cca_CLASS_CODE>"+res2.getString("CLASS_CODE")+"</cca_CLASS_CODE>";
			 xml=xml+"<cca_CLASS_DESC>"+res2.getString("CLASS_DESC")+"</cca_CLASS_DESC>";
				xml=xml+"</cca_count>";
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

	 else if(command.equalsIgnoreCase("checkdetail"))
	 { 
		 xml="";
	 
	 xml="<response>";
		System.out.println("Enter into checkDetails");
		xml=xml+"<command>checkdetail</command>";
		 res=null;
		 int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			 ps1=con.prepareStatement("SELECT   ATTENDANCE_BREAKUP_SLNO,PROCESS_FLOW_ID,ELIGIBLE_HRA_CLASS_CODE,ELIGIBLE_CCA_CLASS_CODE,ELIGIBLE_HRA_VALUE,ELIGIBLE_CCA_VALUE FROM HRM_PAY_ELIGIBLE_HRA_CCA where EMPLOYEE_ID=? and SALARY_YEAR=? and SALARY_MONTH=? order by ATTENDANCE_BREAKUP_SLNO");
		    	ps1.setInt(1,emp_id);
		    	ps1.setInt(2, syear);
		    	ps1.setInt(3,smonth);
		    res=ps1.executeQuery();
		    while(res.next()){
		    	xml=xml+"<count>";
		    	xml=xml+"<ATTENDANCE_BREAKUP_SLNO>"+res.getInt("ATTENDANCE_BREAKUP_SLNO")+"</ATTENDANCE_BREAKUP_SLNO>";
				 xml=xml+"<ELIGIBLE_HRA_CLASS_CODE>"+res.getString("ELIGIBLE_HRA_CLASS_CODE")+"</ELIGIBLE_HRA_CLASS_CODE>";
				 xml=xml+"<ELIGIBLE_CCA_CLASS_CODE>"+res.getString("ELIGIBLE_CCA_CLASS_CODE")+"</ELIGIBLE_CCA_CLASS_CODE>";
				 xml=xml+"<ELIGIBLE_HRA_VALUE>"+res.getInt("ELIGIBLE_HRA_VALUE")+"</ELIGIBLE_HRA_VALUE>";
				 xml=xml+"<ELIGIBLE_CCA_VALUE>"+res.getInt("ELIGIBLE_CCA_VALUE")+"</ELIGIBLE_CCA_VALUE>";
				 xml=xml+"<PROCESS_FLOW_ID>"+res.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"</count>";
					cnt++;
		    }
		    if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";	
		    xml=xml+"</response>";
	 }
	 else if(command.equalsIgnoreCase("ValidateQuarter"))
	 {
		 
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
