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
public class Hrm_Pay_Emp_HRA_CCA_Updation_Serv extends HttpServlet {
	String command = "";
	String xml = "";
	String [] break_slno;
	String [] hra_grade;
	String [] cca_grade;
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
			xml=xml+"<command>getEmployee</command>";
			int unit_id=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			System.out.println(unit_id);
			int off_id=Integer.parseInt(request.getParameter("cmbOffice_code"));
			System.out.println(off_id);
			String group_id=request.getParameter("pay_group_id");
			System.out.println(group_id);
			int pay_subgroup_id=Integer.parseInt(request.getParameter("pay_subgroup_id"));
			System.out.println(pay_subgroup_id);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			
			
		
			//System.out.println(group_id);
			try{
			ps=con.prepareStatement("SELECT EMP.EMPLOYEE_ID AS EMPLOYEE_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION, " 
					+"  INCREMENT_QTR, " 
					+"  PROCESS_FLOW_ID " 
					
					+" FROM " 
					+"  (SELECT EMPLOYEE_ID " 
					+"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
					+"  WHERE ACCOUNTING_UNIT_ID    =? " 
					+"  AND ACCOUNTING_FOR_OFFICE_ID=? " 
					+"  AND PAY_BILL_GROUP_ID       =? " 
					+"  AND PAY_BILL_SUBGROUP_ID    =? " +
							"AND EMPLOYEE_ID=?" 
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
			ps.setString(3,group_id );
			ps.setInt(4,pay_subgroup_id );
			ps.setInt(5,emp_id );
			res=ps.executeQuery();
			if(res.next()){
				xml=xml+"<count>";
				xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<emp_name>"+res.getString("EMP_NAME")+"</emp_name>";
				xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";				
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

	
	 else if(command.equalsIgnoreCase("breakupdetails"))
	 {
         xml="";
		 
		 xml="<response>";
			//System.out.println("Enter into getBreakupdetails");
			xml=xml+"<command>breakupdetails</command>";
			
			int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			//System.out.println(cmbAcc_UnitCode);
			int syear=Integer.parseInt(request.getParameter("syear"));
			//System.out.println(syear);
			int smonth=Integer.parseInt(request.getParameter("smonth"));
		
			int comYear=0;
            int comMonth=0;
		
			System.out.println("apsk"+smonth);
			try{
		//		ps=con.prepareStatement("SELECT brk.Employee_id, " 
				ps=con.prepareStatement("SELECT emp.Employee_id, " 
					+"  employee_name, " 
					+"  designation, " 
					+"  REP_PERD_BREAKUP_SLNO, " 
					+"  FROM_DATE, " 
					+"  TO_DATE, " 
					+"  OFFICE_NAME , " 
					+"  ELIGIBLE_HRA_CLASS_CODE, " 
					+"  ELIGIBLE_CCA_CLASS_CODE ,ELIGIBLE_HRA_VALUE,ELIGIBLE_CCA_VALUE " 
					+"FROM " 
					+"  (SELECT Employee_id, " 
					+"    REP_PERD_BREAKUP_SLNO, " 
					+"    FROM_DATE, " 
					+"    TO_DATE, " 
					+"    OFFICE_NAME , " 
					+"    ELIGIBLE_HRA_CLASS_CODE, " 
					+"    ELIGIBLE_CCA_CLASS_CODE ,ELIGIBLE_HRA_VALUE,ELIGIBLE_CCA_VALUE " 
					+"  FROM " 
					+"    (SELECT brk. Employee_id, " 
					+"      REP_PERD_BREAKUP_SLNO, " 
					+"      FROM_DATE, " 
					+"      TO_DATE, " 
					+"      ASSOCIATED_OFFICE_ID , " 
					+"      ELIGIBLE_HRA_CLASS_CODE, " 
					+"      ELIGIBLE_CCA_CLASS_CODE ,ELIGIBLE_HRA_VALUE,ELIGIBLE_CCA_VALUE" 
					+"    FROM " 
					+"      (SELECT Employee_id, " 
					+"        REP_PERD_BREAKUP_SLNO, " 
					+"        FROM_DATE, " 
					+"        TO_DATE, " 
					+"        ASSOCIATED_OFFICE_ID " 
					+"      FROM HRM_PAY_EMP_REP_PERD_BREAKUP " 
					+"      WHERE ACCOUNTING_UNIT_ID=? "
					+"      AND SALARY_YEAR         = ?" 
					+"      AND SALARY_MONTH        = ?" 
					+"      ) brk " 
					+"    LEFT OUTER JOIN " 
					+"      (SELECT EMPLOYEE_ID, " 
					+"        SALARY_YEAR, " 
					+"        SALARY_MONTH, " 
					+"        ATTENDANCE_BREAKUP_SLNO, " 
					+"        ELIGIBLE_HRA_CLASS_CODE, " 
					+"        ELIGIBLE_CCA_CLASS_CODE ,ELIGIBLE_HRA_VALUE,ELIGIBLE_CCA_VALUE" 
					+"      FROM HRM_PAY_ELIGIBLE_HRA_CCA " 
					+"      WHERE salary_year=? "
					+"      AND salary_month =? "
					+"      )hracca " 
					+"    ON hracca.employee_id         =brk.employee_id " 
					+"    AND brk. REP_PERD_BREAKUP_SLNO=hracca.ATTENDANCE_BREAKUP_SLNO " 
					+"    )BREAK " 
					+"  LEFT OUTER JOIN " 
					+"    (SELECT OFFICE_NAME, OFFICE_ID FROM COM_MST_OFFICES " 
					+"    )office " 
					+"  ON office.OFFICE_ID=break.ASSOCIATED_OFFICE_ID " 
					+"  ORDER BY REP_PERD_BREAKUP_SLNO " 
					+"  )breakup " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT employee_id,employee_name FROM hrm_mst_employees " 
					+"  ) emp " 
					+"ON emp.employee_id=breakup.employee_id " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT employee_id,DESIGNATION_ID FROM hrm_emp_current_posting " 
					+"  )post " 
					+"ON post.employee_id=breakup.employee_id " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT designation_id,designation FROM hrm_mst_designations " 
					+"  )desig " 
					+"ON desig.designation_id=post.designation_id");
					ps.setInt(1,cmbAcc_UnitCode );
					ps.setInt(2,syear );
					ps.setInt(3,smonth );	
					ps.setInt(4,syear);
					ps.setInt(5,smonth);
					res=ps.executeQuery();
					while(res.next()){
						xml=xml+"<count>";
						java.sql.Date from_date=res.getDate("FROM_DATE");
						SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
					    
					   
					    xml=xml+"<FROM_DATE>"+dateF.format(from_date)+"</FROM_DATE>";	
						java.sql.Date to_date=res.getDate("TO_DATE");
						//SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
					    
					   
					 xml=xml+"<TO_DATE>"+dateF.format(to_date)+"</TO_DATE>";	
					 xml=xml+"<OFFICE_NAME>"+res.getString("OFFICE_NAME")+"</OFFICE_NAME>";
					 xml=xml+"<REP_PERD_BREAKUP_SLNO>"+res.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
					 xml=xml+"<Employee_id>"+res.getInt("Employee_id")+"</Employee_id>";
					 xml=xml+"<employee_name>"+res.getString("employee_name")+"</employee_name>";
					 xml=xml+"<designation>"+res.getString("designation")+"</designation>";
					 xml=xml+"<ELIGIBLE_HRA_CLASS_CODE>"+res.getString("ELIGIBLE_HRA_CLASS_CODE")+"</ELIGIBLE_HRA_CLASS_CODE>";
					 xml=xml+"<ELIGIBLE_CCA_CLASS_CODE>"+res.getString("ELIGIBLE_CCA_CLASS_CODE")+"</ELIGIBLE_CCA_CLASS_CODE>";
					 xml=xml+"<HRA_CLASS_VALUE>"+res.getInt("ELIGIBLE_HRA_VALUE")+"</HRA_CLASS_VALUE>";
					 xml=xml+"<CCA_CLASS_VALUE>"+res.getInt("ELIGIBLE_CCA_VALUE")+"</CCA_CLASS_VALUE>";
					 
						xml=xml+"</count>";
						cnt++;
					}
					 
					 String sqlqry="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE) AS comYear, " +
			       		       "  Extract(MONTH FROM REGULAR_EFFECT_DATE)     AS comMonth " +
			       		       " FROM HRM_PAY_COMMISSION_CONFIG " ;
			        PreparedStatement psp=con.prepareStatement(sqlqry);
			        ResultSet rest=psp.executeQuery();
			        if(rest.next()){
			     	   comYear=rest.getInt("comYear");
			     	   comMonth=rest.getInt("comMonth");
			        }	
					
			        if((syear <  comYear) || (syear==comYear && smonth< comMonth) ){			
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
			        }
			        else{


				        
			  			ps1=con.prepareStatement("SELECT CLASS_CODE, " +
			  					"  CLASS_DESC " +
			  					"FROM HRM_PAY_RANGE_COLUMNS_MST_7TH " +
			  					"WHERE APPLICABLE_ELEMENT_ID='E06' order by CLASS_CODE ");
			  					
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
			  						"FROM HRM_PAY_RANGE_COLUMNS_MST_7TH " +
			  						"WHERE APPLICABLE_ELEMENT_ID='E07' order by CLASS_CODE");
			  						
			  				res2=ps2.executeQuery();
			  				while(res2.next()){
			  					xml=xml+"<cca_count>";	
			  				    xml=xml+"<cca_CLASS_CODE>"+res2.getString("CLASS_CODE")+"</cca_CLASS_CODE>";
			  				    xml=xml+"<cca_CLASS_DESC>"+res2.getString("CLASS_DESC")+"</cca_CLASS_DESC>";
			  					xml=xml+"</cca_count>";
			  					cnt++;
			  				  }
		          
	        	  
	          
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

		   xml="";
		   String hravalues=request.getParameter("hravalue");
		   String ccavalues=request.getParameter("ccavalue");
		   String breakupno=request.getParameter("breakup");
		   String hraslabvalues=request.getParameter("hraslabvalue");
		   String ccaslabvalues=request.getParameter("ccaslabvalue");
		   int syear=Integer.parseInt(request.getParameter("salary_year"));
		   int smonth=Integer.parseInt(request.getParameter("salary_month"));
		  
		   String[] hraarr=hravalues.split(",");
		   String[] ccarr=ccavalues.split(",");
		   String[] breakno=breakupno.split(",");
		   String[] hraclassvalue=hraslabvalues.split(",");
		   String[] ccaclassvalue=ccaslabvalues.split(",");
		   
		   
		   
		   int len=hraarr.length/2;
    	   System.out.println("array length "+hraarr.length+""+len);
    	   System.out.println();
    	   for(int i=0;i<hraarr.length;i++)
    		   System.out.println("Array Value"+hraarr[i]);
		   
		  try
		  {
		 
		 
		 
		 ps=con.prepareStatement("UPDATE HRM_PAY_ELIGIBLE_HRA_CCA " 
									 +"SET ELIGIBLE_HRA_CLASS_CODE = ?, " 
									 +"  ELIGIBLE_CCA_CLASS_CODE   = ?, " 
									 +"  UPDATED_BY_USER_ID        = ?, " 
									 +"  UPDATED_DATE              = ?, " 
									 +"  ELIGIBLE_HRA_VALUE        = ?, " 
									 +"  ELIGIBLE_CCA_VALUE        = ?, " 
									 +"  PROCESS_FLOW_ID           = ? " 
									 +"WHERE EMPLOYEE_ID           = ? " 
									 +"AND SALARY_YEAR             = ? " 
									 +"AND SALARY_MONTH            = ? " 
									 +"AND ATTENDANCE_BREAKUP_SLNO = ?");
											 
			for(int i=0;i<hraarr.length ; i=i+2)
	    	{
		       ps.setString(1, hraarr[i+1]);
		       ps.setString(2,ccarr[i+1]);
		       ps.setString(3,updatedby );
		       ps.setTimestamp(4, ts);
		       ps.setInt(5, Integer.parseInt(hraclassvalue[i+1]));
		       ps.setInt(6,Integer.parseInt(ccaclassvalue[i+1]));
		       ps.setString(7, "MD");
		       ps.setInt(8,Integer.parseInt(hraarr[i]));
		       ps.setInt(9, syear);
		       ps.setInt(10, smonth);
		       ps.setInt(11,Integer.parseInt(breakno[i+1]));
		       ps.executeQuery();
		       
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
	 else if(command.equalsIgnoreCase("GetHra"))
	 {
		 xml="";
		 xml=xml+"<response><command>GetHraValue</command>";
		
		  int syear=Integer.parseInt(request.getParameter("salary_year"));
		  int smonth=Integer.parseInt(request.getParameter("salary_month"));
		  int breakupno=Integer.parseInt(request.getParameter("breakup"));
		  String hracode=request.getParameter("hravalue");
		  String from_date=request.getParameter("from_date");
		  int empid=Integer.parseInt(request.getParameter("empid"));
		   
		  String sql="Select Hrm_Pay_Get_Hra_Amt_New(?,?,?,?,to_date(?,'dd/mm/yyyy'),?)";
		   ps=con.prepareStatement(sql);
		   ps.setInt(1, empid);
		   ps.setInt(2, syear);
		   ps.setInt(3,smonth);
		   ps.setInt(4,breakupno);
		   ps.setString(5,from_date);
		   ps.setString(6,hracode);
		  ResultSet rs3= ps.executeQuery();
		  if(rs3.next())
			  xml=xml+"<hra_value>"+rs3.getInt(1)+"</hra_value>";
		  
		  xml=xml+"<flag>success</flag>";
		  xml=xml+"</response>";
	 }
	 else if(command.equalsIgnoreCase("GetCca"))
	 {
		 xml="";
		 xml=xml+"<response><command>GetCca</command>";
		
		  int syear=Integer.parseInt(request.getParameter("salary_year"));
		  int smonth=Integer.parseInt(request.getParameter("salary_month"));
		  int breakupno=Integer.parseInt(request.getParameter("breakup"));
		  String ccacode=request.getParameter("ccavalue");
		  String from_date=request.getParameter("from_date");
		  int empid=Integer.parseInt(request.getParameter("empid"));
		   
		  String sql="Select hrm_pay_get_cca_amt_new(?,?,?,?,to_date(?,'dd/mm/yyyy'),?)";
		   ps=con.prepareStatement(sql);
		   ps.setInt(1, empid);
		   ps.setInt(2, syear);
		   ps.setInt(3,smonth);
		   ps.setInt(4,breakupno);
		   ps.setString(5,from_date);
		   ps.setString(6,ccacode);
		  ResultSet rs3= ps.executeQuery();
		  if(rs3.next())
			  xml=xml+"<cca_value>"+rs3.getInt(1)+"</cca_value>";
		  
		  xml=xml+"<flag>success</flag>";
		  xml=xml+"</response>";
	 }
	 else if(command.equalsIgnoreCase("Validate"))
	 {
		   xml="";
		 
		   String hravalues=request.getParameter("hravalue");
		   String ccavalues=request.getParameter("ccavalue");
		   String breakupno=request.getParameter("breakup");
		   int syear=Integer.parseInt(request.getParameter("salary_year"));
		   int smonth=Integer.parseInt(request.getParameter("salary_month"));
		   String hraslabvalues=request.getParameter("hraslabvalue");
		   String ccaslabvalues=request.getParameter("ccaslabvalue");
		   
		   
		   
		   String[] hraarr=hravalues.split(",");
		   String[] ccarr=ccavalues.split(",");
		   String[] breakno=breakupno.split(",");
		   String[] hraclassvalue=hraslabvalues.split(",");
		   String[] ccaclassvalue=ccaslabvalues.split(",");
		   
		   
		   
		   int len=hraarr.length/2;
    	   System.out.println("array length "+hraarr.length+""+len);
    	   System.out.println();
    	   for(int i=0;i<hraarr.length;i++)
    		   System.out.println("Array Value"+hraarr[i]);
		   
		  try
		  {
		     ps=con.prepareStatement("UPDATE HRM_PAY_ELIGIBLE_HRA_CCA " 
									 +"SET ELIGIBLE_HRA_CLASS_CODE = ?, " 
									 +"  ELIGIBLE_CCA_CLASS_CODE   = ?, " 
									 +"  UPDATED_BY_USER_ID        = ?, " 
									 +"  UPDATED_DATE              = ?, " 
									 +"  ELIGIBLE_HRA_VALUE        = ?, " 
									 +"  ELIGIBLE_CCA_VALUE        = ?, " 
									 +"  PROCESS_FLOW_ID           = ? " 
									 +"WHERE EMPLOYEE_ID           = ? " 
									 +"AND SALARY_YEAR             = ? " 
									 +"AND SALARY_MONTH            = ? " 
									 +"AND ATTENDANCE_BREAKUP_SLNO = ?");
											 
			for(int i=0;i<hraarr.length ; i=i+2)
	    	{
				 ps.setString(1, hraarr[i+1]);
			       ps.setString(2,ccarr[i+1]);
			       ps.setString(3,updatedby );
			       ps.setTimestamp(4, ts);
			       ps.setInt(5, Integer.parseInt(hraclassvalue[i+1]));
			       ps.setInt(6,Integer.parseInt(ccaclassvalue[i+1]));
			       ps.setString(7, "FR");
			       ps.setInt(8,Integer.parseInt(hraarr[i]));
			       ps.setInt(9, syear);
			       ps.setInt(10, smonth);
			       ps.setInt(11,Integer.parseInt(breakno[i+1]));
			       ps.executeQuery();
		       
	    	}
			 xml=xml+"<response><command>Validate</command>";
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
		
		out.print(xml);
		System.out.println("Html  " +xml);
	   }
	catch(Exception e){
		
		System.out.println("ERROR : "+e);
		
	}
		out.close();
}
}
