package Servlets.HR.HR1.Payroll.Servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.ResourceBundle;
import javax.servlet.*;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class Hrm_Pay_Bill_Employee_View_serv extends HttpServlet {
	String command = "";
	String xml = "";
	int totearn=0;
	int totded=0;
	
	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}


	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		
	}
public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		
		Connection con = null;
		ResultSet result = null;
		ResultSet result2 = null;
		
		PreparedStatement ps = null;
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
	
		
	try{
		
		//int emp_id=Integer.parseInt(request.getParameter("Employee_Id"));
		
		if(command.equalsIgnoreCase("View")){
			html="";
			System.out.println("Record Validating Process");
			html="<response>";
			
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			String PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
			String PAY_BILL_SUBGROUP_ID=request.getParameter("PAY_BILL_SUBGROUP_ID");
			int var=1,counter=0;
		
			html=html+"<command>Existing</command>";

			ps=con.prepareStatement("SELECT EMP_ID, " 
					+"  EMPLOYEE_NAME " 
					+"  ||'.' " 
					+"  ||EMPLOYEE_INITIAL AS EMP_NAME, " 
					+"  DESIGNATION ,PROCESS_FLOW_ID  " 
					+"FROM " 
					+"  (SELECT EMP_ID ,PROCESS_FLOW_ID " 
					+"  FROM ( " 
					+"    (SELECT DISTINCT(EMPLOYEE_ID) AS EMP_ID ,PROCESS_FLOW_ID  " 
					+"    FROM HRM_PAY_ELIGIBLE_ALLOWANCES " 
					+"    WHERE SALARY_YEAR =? " 
					+"    AND SALARY_MONTH  =? " 
					+"    )ALLOWA " 
					+"  JOIN " 
					+"    (SELECT EMPLOYEE_ID " 
					+"    FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
					+"    WHERE PAY_BILL_GROUP_ID =? " 
					+"    AND PAY_BILL_SUBGROUP_ID=? " 
					+"    AND ACCOUNTING_FOR_OFFICE_ID=? "
					+"    )BILL " 
					+"  ON ALLOWA.EMP_ID=BILL.EMPLOYEE_ID) " 
					+"  ) ELE " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,EMPLOYEE_NAME,EMPLOYEE_INITIAL FROM HRM_MST_EMPLOYEES " 
					+"  )EMP " 
					+"ON ELE.EMP_ID=EMP.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  ( SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " 
					+"  ) POST " 
					+"ON ELE.EMP_ID=POST.EMPLOYEE_ID " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " 
					+"  )DESG " 
					+"ON DESG.DESIGNATION_ID=POST.DESIGNATION_ID"  ) ;
		
		
	
		ps.setInt(1, SALARY_YEAR);
		ps.setInt(2, SALARY_MONTH);
		ps.setString(3,PAY_BILL_GROUP_ID);
		ps.setString(4,PAY_BILL_SUBGROUP_ID);
		ps.setInt(5, OFFICE_ID);
		result=ps.executeQuery();
		
		while(result.next())
		{
			count++;
			
		 html=html+"<count>";
	     html=html+"<SINO>"+count+"</SINO>";
		 html=html+"<EMP_ID>"+result.getInt("EMP_ID")+" </EMP_ID><EMP_NAME>"+result.getString("EMP_NAME")+ "</EMP_NAME> ";
		 html=html+"<DESIG>"+result.getString("DESIGNATION") +"</DESIG>";
		 html=html+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
		 html=html+"</count>";
		 
		}
		html=html+"<flag>success</flag>";
		result.close();
		ps.close();
		html=html+"</response>";
		
		}
		else if(command.equalsIgnoreCase("Loadingdata"))
		{
			System.out.println("comamnd"+command);
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int salary_year=Integer.parseInt(request.getParameter("salary_year"));
			int salary_month=Integer.parseInt(request.getParameter("salary_month"));
			
			System.out.println("salary year and month"+salary_year+", "+salary_month);
			
			
			int var=1,counter=0,maximum=0,sumvalue=0,tdcount=3,dedsumvalue=0;
			int counting = 0;
			String curinst="";
			html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center>";
			html=html+"<tr><td class='table'>Existing Details</td><</tr>";	
			String max="select max(ATTENDANCE_BREAKUP_SLNO) from HRM_PAY_ELIGIBLE_ALLOWANCES where EMPLOYEE_ID="+emp_id +"  AND SALARY_YEAR= "+salary_year+" AND SALARY_MONTH="+salary_month;
			Statement st1 = con.createStatement();
			ResultSet rst1=st1.executeQuery(max);
			if(rst1.next())
				maximum=rst1.getInt(1);
			
			System.out.println("maximum"+maximum);
			if(maximum==2)
       			tdcount=5;
	else if(maximum==3)
	           tdcount=7;
			
			
			
			String sql1="select distinct ATTENDANCE_BREAKUP_SLNO from HRM_PAY_ELIGIBLE_ALLOWANCES where EMPLOYEE_ID="+emp_id +"  AND SALARY_YEAR= "+salary_year+" AND SALARY_MONTH="+salary_month+" ORDER BY ATTENDANCE_BREAKUP_SLNO";
			System.out.println(sql1);
			html=html+"<tr class='tdB' ><td>SI. No</td>";
			Statement stm = con.createStatement();
			ResultSet rstmt=stm.executeQuery(sql1);
			while(rstmt.next())
			{
				        
	
						html=html+"<td align='center'> Breakup-"+rstmt.getInt("ATTENDANCE_BREAKUP_SLNO")+ "</td>";
						html=html+"<td align='center'> Amount</td>";
						
			}
			html=html+"<td>Installment</td></tr>";
			
			html=html+"<tr class='caption' ><td colspan='"+tdcount+1+"'>Eligible Pay & Allowances</td></tr>";
			
			
			String sql="select count(*) as count from HRM_PAY_ELIGIBLE_ALLOWANCES where EMPLOYEE_ID="+emp_id +"  AND SALARY_YEAR= "+salary_year+" AND SALARY_MONTH="+salary_month;
			System.out.println(html);
			Statement stmt=con.createStatement();
			  ResultSet rst=stmt.executeQuery(sql);
			  if(rst.next())
				  counting=rst.getInt("count");
			 
			  ArrayList<String> arrayList = new ArrayList<String>();
			  ArrayList<String> arrayList1 = new ArrayList<String>();
			  ArrayList<String> arrayList2= new ArrayList<String>();
			  ArrayList<String> arrayList3= new ArrayList<String>();
			  ArrayList<String> arrayList4 = new ArrayList<String>();
			  ArrayList<String> arrayList5 = new ArrayList<String>();
			  ArrayList<String> arrayList6= new ArrayList<String>();
			  ArrayList<String> arrayList7= new ArrayList<String>();
			  ArrayList<String> arrayList8= new ArrayList<String>();
			  
			  
			  
			  Object[] objArray = null,objArray1 = null,objArray2=null,objArray3=null,objArray4=null,objArray5=null,objArray6=null,objArray7=null;
			
			  
			  for(int i=1;i<=maximum;i++)
			  {
			String sql2="SELECT REC.EMPLOYEE_ID, " 
			+"  REC.PAY_ELEMENT_ID " 
			+"  ||'-' " 
			+"  ||PAY_ELEMENT_NAME AS PAY_ELEMENT, " 
			+"  PAY_ELEMENT_VALUE, " 
			+"  TOTAL " 
			+"FROM " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    SALARY_YEAR, " 
			+"    SALARY_MONTH, " 
			+"    ATTENDANCE_BREAKUP_SLNO, " 
			+"    PAY_ELEMENT_ID, " 
			+"    Pay_Element_Value, " 
			+"    PROCESS_FLOW_ID " 
			+"  FROM " 
			+"    (SELECT EMPLOYEE_ID, " 
			+"      SALARY_YEAR, " 
			+"      SALARY_MONTH, " 
			+"      ATTENDANCE_BREAKUP_SLNO, " 
			+"      PAY_ELEMENT_ID, " 
			+"      PAY_ELEMENT_VALUE, " 
			+"      PROCESS_FLOW_ID " 
			+"    FROM Hrm_Pay_Eligible_Allowances " 
			+"    WHERE Employee_Id           =? " 
			+"    AND Salary_Year             =? " 
			+"    AND Salary_Month            =? " 
			+"    AND Attendance_Breakup_Slno = "+i 
			+"    ) as v1" 
			+"  UNION " 
			+"    (SELECT EMPLOYEE_ID, " 
			+"      SALARY_YEAR, " 
			+"      SALARY_MONTH, " 
			+"      ATTENDANCE_BREAKUP_SLNO, " 
			+"      PAY_ELEMENT_ID, " 
			+"      PAY_ELEMENT_VALUE, " 
			+"      PROCESS_FLOW_ID " 
			+"    FROM HRM_PAY_ELIGIBLE_PAY " 
			+"    WHERE Employee_Id           =? " 
			+"    AND Salary_Year             =? " 
			+"    AND Salary_Month            =? " 
			+"    AND Attendance_Breakup_Slno ="+i 
			+"    ) " 
			+"  )REC " 
			+"LEFT OUTER JOIN " 
			+"  ( SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " 
			+"  )ELE " 
			+"ON REC.PAY_ELEMENT_ID=ELE.PAY_ELEMENT_ID " 
			+"JOIN " 
			+"  (SELECT EMPLOYEE_ID, " 
			+"    SUM(Pay_Element_Value)AS Total " 
			+"  FROM HRM_PAY_EMP_EARNINGS_BREAKUP " 
			+"  WHERE EMPLOYEE_ID=? " 
			+"  AND SALARY_YEAR  =? " 
			+"  AND SALARY_MONTH =? " 
			+"  AND REP_PERD_BREAKUP_SLNO  = "+i 
			+"  GROUP BY EMPLOYEE_ID " 
			+"  ) SUM1 " 
			+"ON SUM1.EMPLOYEE_ID=REC.EMPLOYEE_ID " 
			+"ORDER BY REC.PAY_ELEMENT_ID";
			
		
			System.out.println("sql "+sql2);
			ps=con.prepareStatement(sql2 );
			
						
			ps.setInt(1, emp_id);
			ps.setInt(2, salary_year);
			ps.setInt(3,salary_month);
			ps.setInt(4, emp_id);
			ps.setInt(5, salary_year);
			ps.setInt(6,salary_month);
			ps.setInt(7, emp_id);
			ps.setInt(8, salary_year);
			ps.setInt(9,salary_month);
			
			result=ps.executeQuery();
			if(i==1)
			{
			while (result.next())
			    {
				arrayList.add(result.getString("PAY_ELEMENT"));
			    arrayList5.add(result.getString("PAY_ELEMENT_VALUE"));
			    sumvalue=result.getInt("TOTAL");
			    totearn=sumvalue;
			    }
			  objArray=arrayList.toArray();
			  objArray4=arrayList5.toArray();
			   
			}
			else if(i==2)
			{
				while (result.next())
				{
					arrayList1.add(result.getString("PAY_ELEMENT"));
				    arrayList6.add(result.getString("PAY_ELEMENT_VALUE"));
				    
				}
				   objArray1=arrayList1.toArray();
				   objArray5=arrayList6.toArray();
			}
			else if(i==3)
			{
				while (result.next())
				{
					arrayList2.add(result.getString("PAY_ELEMENT"));
				    arrayList7.add(result.getString("PAY_ELEMENT_VALUE"));
				}
				   objArray2=arrayList2.toArray();
				   objArray6=arrayList7.toArray();
			}
			else if(i==4)
			{
				while (result.next())
				{
					arrayList3.add(result.getString("PAY_ELEMENT"));
				    arrayList8.add(result.getString("PAY_ELEMENT_VALUE"));
				}
				   objArray3=arrayList3.toArray();
				   objArray7=arrayList8.toArray();
			}
			
			}
			  
		  System.out.println("print"+arrayList.size());
		  int four=0;
			 int first=arrayList.size();
			 
			 int second=arrayList1.size();
			 int third=arrayList2.size();
			 if(maximum>3)
			  four=arrayList3.size();
			 int[] nums={first,second,third,four};
			 Arrays.sort(nums);
			 int check=nums[nums.length-1];
			 System.out.println("check"+check+" Array list size :"+first);
		
			for(int j=0;j<check;j++)
			{
				count++;
				 html=html+"<tr class=table>"; 
				 html=html+"<td>"+count +"</td>";
				 if(first>j)
				 {
				 html=html+"<td>"+objArray[j]+" </td> ";
				 html=html+"<td align='right'>"+objArray4[j]+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp </td> ";
				 
				 }
				 else
				 {
					 html=html+"<td>"+"-"+" </td> ";
					 html=html+"<td>"+"-"+" </td> ";
					 
				 }
				 if(maximum>1)
				 {
				     if(second>j)
				     {
				    	 html=html+"<td>"+objArray1[j]+" </td> ";
				    	 html=html+"<td align='right'>"+objArray5[j]+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp </td> ";
				    	 
				     }
				     else
				     {
						 html=html+"<td>"+"-"+" </td> ";
						 html=html+"<td align='right'>"+"-"+" </td> ";
				     }
				 }
				 if(maximum>2)
				 {
							if(third>j)
							{
						    	 html=html+"<td>"+objArray2[j]+" </td> ";
						    	 html=html+"<td align='right'>"+objArray6[j]+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp </td> ";
						    	 
							}
							 else
							 {
								 html=html+"<td>"+"-"+" </td> ";
								 html=html+"<td align='right'>"+"-"+" </td> ";
							 }
				 }
				 if(maximum>3)
				 {
							if(four>j)
							{
						    	 html=html+"<td>"+objArray3[j]+" </td> ";
						    	 html=html+"<td align='right'>"+objArray7[j]+" &nbsp&nbsp&nbsp&nbsp&nbsp&nbsp</td> ";
						    	 
							}
							 else
							 {
								 html=html+"<td>"+"-"+" </td> ";
								 html=html+"<td align='right'>"+"-"+" </td> ";
							 }
				 }
				html=html+"<td></td></tr>";
			}
		
			
//			html=html+"<tr class='caption' ><td colspan='"+(tdcount-1)+"' align='right'>Total </td><td align='right'> "+sumvalue+"&nbsp&nbsp</td><td></td></tr>";
			
			//html=html+"</table>";
			//html=html+"<table cellspacing=2 cellpadding=3 border=1 width=100% align=center>";
			
			String recsql="SELECT REC.EMPLOYEE_ID, " 
							+"  REC.PAY_ELEMENT_ID " 
							+"  ||'-' " 
							+"  ||PAY_ELEMENT_NAME AS PAY_ELEMENT, " 
							+"  PAY_ELEMENT_VALUE, " 
							+"  TOTAL , " 
							+"  case when (inst='0/0') THEN '0' ELSE inst END as inst " 
							+"FROM " 
							+"  (SELECT EMPLOYEE_ID, " 
							+"    SALARY_YEAR, " 
							+"    SALARY_MONTH, " 
							+"    PAY_ELEMENT_ID, " 
							+"     COALESCE(CURRENT_INST_NO,null,'0',CURRENT_INST_NO)  || '/' ||  " 
							+"     COALESCE(TOTAL_NO_INSTALMENTS,null,'0',TOTAL_NO_INSTALMENTS) as inst,  " 
							+"    PAY_ELEMENT_VALUE " 
							+"  FROM Hrm_Pay_Emp_Recovery_View " 
							+"  WHERE Employee_Id     =? " 
							+"  AND Salary_Year       =? " 
							+"  AND Salary_Month      =? " 
							+"  AND pay_element_value<>0 " 
							+"  )REC " 
							+"LEFT OUTER JOIN " 
							+"  ( SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " 
							+"  )ELE " 
							+"ON REC.PAY_ELEMENT_ID=ELE.PAY_ELEMENT_ID " 
							+"JOIN " 
							+"  (SELECT EMPLOYEE_ID, " 
							+"    SUM(Pay_Element_Value)AS Total " 
							+"  FROM hrm_pay_emp_recovery_view " 
							+"  WHERE EMPLOYEE_ID=? " 
							+"  AND SALARY_YEAR  =? " 
							+"  AND SALARY_MONTH =? " 
							+"  GROUP BY Employee_Id " 
							+"  ) Sum1 " 
							+"ON SUM1.EMPLOYEE_ID=REC.EMPLOYEE_ID " 
							+"ORDER BY REC.PAY_ELEMENT_ID";
							
			 html=html+"<tr class='caption' ><td colspan='"+tdcount+1+"'>Eligible Deductions</td></tr>";
			ps2=con.prepareStatement(recsql);
			
			ps2.setInt(1, emp_id);
			ps2.setInt(2, salary_year);
			ps2.setInt(3,salary_month);
			ps2.setInt(4, emp_id);
			ps2.setInt(5, salary_year);
			ps2.setInt(6,salary_month);
//			String values="";
		    result2=ps2.executeQuery();		   
			while(result2.next())
			{
				count++;
				curinst=result2.getString("inst");
				if(curinst.equalsIgnoreCase("0"))
					curinst="";
				System.out.println("Curinst="+curinst);
				 html=html+"<tr class=table>"; 
				 html=html+"<td >"+count +"</td>";
				 html=html+"<td colspan='"+maximum+"'>"+result2.getString("PAY_ELEMENT")+" </td> ";
				 html=html+"<td align='right' colspan='"+maximum+"'>"+result2.getString("PAY_ELEMENT_VALUE")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  </td> ";
				 html=html+"<td colspan='"+maximum+"'>"+curinst+"</td> ";
				 dedsumvalue=result2.getInt("TOTAL");
				 totded=dedsumvalue;
				 html=html+"</tr>";
			}
//			html=html+"<tr class='caption' ><td colspan='"+(tdcount-1)+"' align='right'>Total </td><td align='right'> "+dedsumvalue+"&nbsp&nbsp</td><td></td></tr>";
//			html=html+"<tr class='caption' ><td colspan='"+(tdcount-1)+"' align='right'>Net Amount </td><td align='right'> "+(totearn-totded)+"&nbsp&nbsp</td><td></td></tr>";
//			
			
			
			
			
			
			
			
			
			 result.close();
				ps.close();
				html=html+"</table>";
		}
		else if(command.equalsIgnoreCase("ValidateRecord"))
		{
			html="";
			System.out.println("Record Validating Process");
			html="<response>";
			html=html+"<command>ValidateRecord</command>";
			int OFFICE_ID=Integer.parseInt(request.getParameter("OFFICE_ID"));
			int ACCOUNTING_UNIT_ID=Integer.parseInt(request.getParameter("ACCOUNTING_UNIT_ID"));
			int ACCOUNTING_FOR_OFFICE_ID=Integer.parseInt(request.getParameter("ACCOUNTING_FOR_OFFICE_ID"));
			int SALARY_YEAR=Integer.parseInt(request.getParameter("SALARY_YEAR"));
			int SALARY_MONTH=Integer.parseInt(request.getParameter("SALARY_MONTH"));
			int SALARY_PROCESS_ID=Integer.parseInt(request.getParameter("SALARY_PROCESS_ID"));
			int PAY_BILL_GROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_GROUP_ID"));
			int PAY_BILL_SUBGROUP_ID=Integer.parseInt(request.getParameter("PAY_BILL_SUBGROUP_ID"));
			System.out.println("test2");
			try
			{
				PreparedStatement pts=null;
				
				 pts=con.prepareStatement("UPDATE HRM_PAY_EMP_RECOVERY_TRN " 
						+" SET PROCESS_FLOW_ID        ='FR' " 
						+" WHERE ACCOUNTING_UNIT_ID    =? " 
						+" AND ACCOUNTING_FOR_OFFICE_ID=? " 
						+" AND SALARY_YEAR             =? " 
						+" AND SALARY_MONTH            =? " 
						+" AND SALARY_PROCESS_ID       =? " 
						+" AND PAY_BILL_GROUP_ID       =? " 
						+" AND PAY_BILL_SUBGROUP_ID    =?");
				pts.setInt(1,ACCOUNTING_UNIT_ID);
				pts.setInt(2, ACCOUNTING_FOR_OFFICE_ID);
				pts.setInt(3,SALARY_YEAR);
				pts.setInt(4, SALARY_MONTH);
				pts.setInt(5, SALARY_PROCESS_ID);
				pts.setInt(6, PAY_BILL_GROUP_ID);
				pts.setInt(7, PAY_BILL_SUBGROUP_ID);
				pts.executeUpdate();
				System.out.println("Test4");
              
				html=html+"<flag>success</flag>";
			}
			catch(Exception e)
			{
				html=html+"<flag>failure</flag>";	
			}
			//ps.close();
			html=html+"</response>";
		}
		
		out.print(html);
		System.out.println("Html  "+html);
	   }
	catch(Exception e){
		
		System.out.println("ERROR : "+e);
		
	}
		out.close();
}
}
