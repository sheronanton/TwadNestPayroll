<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page
	import="java.sql.*,java.text.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View partial Interest Details</title>
<link href="../../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />
</head>
<body>
<form name="partialinterest" method="post"
	action="../../../../../view_partial_interest_serv">
<%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;

  ResultSet results=null;
  ResultSet rs1=null;
  ResultSet rs2=null;
    
   try
  {
  
             ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  %> <%

  
boolean partial_stat=false;
  int ImpReg=0,Imp2003=0,bal=0,rel_month=0,flag=0,rel_year=0,count=0,counter=0;
  double interest,tot_interest=0,roundtotalInterest=0;
  String fin_year="",gpf_no="",emp_name="",month_year="",rel_month_year="";
  fin_year=request.getParameter("fin_year");
  int close_bal=0,ac_month=0,ac_year=0,sub_amount=0,ref_amount=0,with_amount=0,sub_total=0,ref_total=0,with_total=0;
  String months[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
  java.util.Date d=new java.util.Date();
  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
  int curr_month=d.getMonth()+1;
  int curr_year=d.getYear()+1900;
  System.out.println("fin_year="+fin_year);
  gpf_no=request.getParameter("gpf_no");
  System.out.println("gpf_no="+gpf_no);
  DecimalFormat df = new DecimalFormat("#.##");
  String reg_validate_status="";
 // gpf_no="10094";
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	 
        
        ps=con.prepareStatement("select EMPLOYEE_NAME||' '||EMPLOYEE_INITIAL from HRM_MST_EMPLOYEES where GPF_NO=?" );
	    ps.setString(1,gpf_no);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               emp_name=rs.getString(1);
             
             }
        rs.close();
        ps.close();
        
         /*ps=con.prepareStatement("select VALIDATE_REG from HRM_GPF_INT_AUTH_TRN where GPF_NO=?" );
	    ps.setString(1,gpf_no);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               reg_validate_status=rs.getString("VALIDATE_REG");
             
             }
        rs.close();
        ps.close();
        
        
        System.out.println("emp_name------------"+emp_name+reg_validate_status);*/

          
          ps=con.prepareStatement("select coalesce(OPENING_BALANCE_REGULAR,0) from HRM_GPF_REGULAR_OB where GPF_NO=? and FINANCIAL_YEAR=?" );
          ps.setString(1,gpf_no);
          ps.setString(2,fin_year);
          rs=ps.executeQuery();
               if(rs.next()) 
               {
            	   close_bal=rs.getInt(1);
               
               }
          rs.close();
          ps.close();
          System.out.println("close_bal------------"+close_bal);
  
  %>
<table cellspacing="2" cellpadding="3" border="1" width="80%"
	align="center">
	<tr class="tdH">
		<th align="center" colspan="7">Partial Interest Details</th>
	</tr>
	<tr class="table">
		<td colspan="1">
		<div align="left">GPF No :</div>
		</td>
		<td colspan="2">
		<div align="left"><%=gpf_no%> 
		<input type="hidden" id="gpfno"
			value="<%=gpf_no%>"></input></div>
		<input type="hidden" name="gpf_no" value="<%=gpf_no%>"> </input></td>
		<td colspan="2">
		<div align="left">Name :</div>
		</td>
		<td colspan="2">
		<div align="left"><%=emp_name%></div>
		<input type="hidden" name="emp_name" value="<%=emp_name%>"> </input></td>
	</tr>

	<tr class="table">
		<td colspan="3">
		<div align="left">Financial Year:</div>
		</td>
		<td colspan="4"><input type="hidden" id="finyear1"
			value="<%=fin_year%>"></input>
		<div align="left"><%=fin_year%></div>
		<input type="hidden" name="fin_year" id="fin_year" value="<%=fin_year%>"> </input></td>
	</tr>
	<tr class="table">
		<td colspan="3">
		<div align="left">Opening Balance(Rs):</div>
		</td>
		<td colspan="4">
		<div align="left"><%=close_bal%></div>
		<input type="hidden" name="close_bal" value="<%=close_bal%>">
		</td>
	</tr>
	<tr class="tdH">
                  <td colspan="7">
                    <div align="center">Missing Entry Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">GPF No</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Relative Month</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Relative Year</div>
                  </td>
                  
                   <td colspan="1">
                    <div align="left"> Missing Amount(Rs)</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Transaction Type</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Category</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Missing Interest(Rs)</div>
                  </td>
                  
                 
                 
</tr>
<%

                   float totalInterest=0.0f;
                   boolean mis_Int_stat=true;
float part_int=0;

ps=con.prepareStatement("SELECT * " +
		"FROM " +
		"  (SELECT gpf_no,a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"    JOURNAL_REF_NO, " +
		"    REL_MONTH, " +
		"    REL_YEAR, " +
		"    AMOUNT, " +
		"    TRANS_TYPE, " +
		"    CATEGORY, " +
		"    SERIAL_NO " +
		"  FROM " +
		"    (SELECT ho_jrnl_mst_id,gpf_no, " +
		"      REL_MONTH, " +
		"      REL_YEAR, " +
		"      AMOUNT, " +
		"      TRANS_TYPE, " +
		"      CATEGORY, " +
		"      SERIAL_NO " +
		"    FROM hrm_gpf_missing_cr_db_con " +
		"    WHERE gpf_no=? and Category In ('Regular')  " +
		"    AND INTEREST_CALCULATED_STATUS='Y' " +
		"    )a " +
		"  LEFT OUTER JOIN " +
		"    (SELECT ho_jrnl_mst_id, " +
		"      JOURNAL_REF_NO " +
		"    FROM hrm_gpf_missing_cr_db_mst " +
		"    WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"    )b " +
		"  ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"  )aa " +
		"INNER JOIN " +
		"  (SELECT SUM(INTEREST_VALUE) AS miss_interest, " +
		"    serial_no " +
		"  FROM HRM_GPF_MISSING_INTEREST " +
		"  WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"  GROUP BY serial_no " +
		"  )bb " +
		"ON bb.serial_no=aa.serial_no" );
	ps.setString(1,gpf_no);
	rs=ps.executeQuery();
	     while(rs.next()) 
	     {
	    	 
	    	       part_int=rs.getFloat("miss_interest");
      totalInterest=totalInterest+part_int; 
	    	     	
	    	     
	    	
	  	   %>
	  	 <tr class="table" >
                  <td colspan="1">
                  
                    <div align="left"><%=rs.getString("gpf_no") %>
                    </div>
                   </td>
                   <td colspan="1">
                  
                    <div align="left"><%=rs.getString("REL_MONTH") %>
                    </div>
                   </td>
                   
                   <td colspan="1">
                    <div align="left"><%=rs.getString("REL_YEAR")%>
                    </div>
                   </td>
                    
                  
               <td colspan="1">
                    <div align="right"><%=rs.getString("AMOUNT")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="left"><%=rs.getString("TRANS_TYPE")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="left"><%=rs.getString("CATEGORY")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="right"><%=part_int%>
                    </div>
                   </td>
                 
</tr> 
	
<%mis_Int_stat=false;} ps.close();
	rs.close();%>
<%if(!mis_Int_stat){ %>

	<tr class="tdH">

		<td colspan="6">
		<div align="right">Total Missing Interest:(Rs)</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Double.valueOf(df.format(totalInterest)) %>
		<input type="hidden" name="total_missing" id="total_missing" value="<%=Double.valueOf(df.format(totalInterest))%>"/>
		</div>
		</td>
	</tr> 
	<tr class="tdH">

		<td colspan="6">
		<div align="right">Round(Total Missing Interest:(Rs))</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Math.round(totalInterest) %>
		<input type="hidden" name="rounded_missing" id="rounded_missing" value="<%=Math.round(totalInterest)%>"/>
		</div>
		</td>
	</tr>
	<%
}
	ps=con.prepareStatement("select SERIAL_NO,REL_MONTH,REL_YEAR,AMOUNT,TRANS_TYPE,CATEGORY,GPF_NO from HRM_GPF_MISSING_CR_DB_CON where GPF_NO=?  and CATEGORY=? and INTEREST_CALCULATED_STATUS not in ('Y')" );
	    ps.setString(1,gpf_no);
	    ps.setString(2,"Regular");
        rs=ps.executeQuery(); 
        while(rs.next())
        { mis_Int_stat=false;%>
	<tr class="table">
		<td align="center" colspan="7">
		<div align="center">Missing Interest not yet Calculated</div>
		</td>
	</tr>
	<%	
			}if(mis_Int_stat){%>
			<tr class="table">
		<td align="center" colspan="7">
		<div align="center">No data to display</div>
		</td>
	</tr>
			<%} %>
			
<tr class="tdH">
                  <td colspan="7">
                    <div align="center">Excess Entry Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">GPF No</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Relative Month</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Relative Year</div>
                  </td>
                  
                   <td colspan="1">
                    <div align="left"> Excess Amount(Rs)</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Transaction Type</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Category</div>
                  </td>
                   <td colspan="1">
                    <div align="left">Excess Interest(Rs)</div>
                  </td>
</tr>
<%
 float total_excessInterest=0.0f;
                   boolean excess_Int_stat=true;
                   part_int=0;
ps=con.prepareStatement("SELECT * " +
		"FROM " +
		"  (SELECT gpf_no,a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"    JOURNAL_REF_NO, " +
		"    REL_MONTH, " +
		"    REL_YEAR, " +
		"    AMOUNT, " +
		"    TRANS_TYPE, " +
		"    CATEGORY, " +
		"    SERIAL_NO " +
		"  FROM " +
		"    (SELECT ho_jrnl_mst_id,gpf_no, " +
		"      REL_MONTH, " +
		"      REL_YEAR, " +
		"      AMOUNT, " +
		"      TRANS_TYPE, " +
		"      CATEGORY, " +
		"      SERIAL_NO " +
		"    FROM HRM_GPF_EXCESS_CR_DB_CON " +
		"    WHERE gpf_no=? and Category In ('Regular')  " +
		"    )a " +
		"  LEFT OUTER JOIN " +
		"    (SELECT ho_jrnl_mst_id, " +
		"      JOURNAL_REF_NO " +
		"    FROM HRM_GPF_EXCESS_CR_DB_MST " +
		"    WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"    )b " +
		"  ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"  )aa " +
		"INNER JOIN " +
		"  (SELECT SUM(INTEREST_VALUE) as excess_int, " +
		"    SERIAL_NO " +
		"  FROM HRM_GPF_excess_INTEREST " +
		"  WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"  GROUP BY SERIAL_NO " +
		"  )bb " +
		"ON aa.SERIAL_NO=bb.SERIAL_NO" );
	ps.setString(1,gpf_no);
	rs=ps.executeQuery();
	     while(rs.next()) 
	     {	    	 
      part_int=rs.getFloat("excess_int");
      total_excessInterest=total_excessInterest+part_int;
%>
	  	 <tr class="table" >
                  <td colspan="1">
                  
                    <div align="left"><%=rs.getString("gpf_no") %>
                    </div>
                   </td>
                   <td colspan="1">
                  
                    <div align="left"><%=rs.getString("REL_MONTH")%>
                    </div>
                   </td>
                   
                   <td colspan="1">
                    <div align="left"><%=rs.getString("REL_YEAR")%>
                    </div>
                   </td>
                    
                  
               <td colspan="1">
                    <div align="right"><%=rs.getString("AMOUNT")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="left"><%=rs.getString("TRANS_TYPE")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="left"><%=rs.getString("CATEGORY")%>
                    </div>
                   </td>
                      <td colspan="1">
                    <div align="right"><%=part_int%>
                    </div>
                   </td>
                 
</tr>  	

<%excess_Int_stat=false;} 
	ps.close();
	rs.close();%>	
	<%if(!excess_Int_stat){ %>		
	<tr class="tdH">
		<td colspan="6">
		<div align="right">Total Excess Interest:(Rs)</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Double.valueOf(df.format(total_excessInterest)) %>
		<input type="hidden" name="tot_excess" id="tot_excess" value="<%=Double.valueOf(df.format(total_excessInterest))%>"/>
		</div>
		</td>
	</tr>
	<tr class="tdH">
		<td colspan="6">
		<div align="right">Round(Total Excess Interest:(Rs))</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Math.round(total_excessInterest) %>
		<input type="hidden" name="roundtotal_excess" id="roundtotal_excess" value="<%=Math.round(total_excessInterest)%>"/>
		</div>
		</td>
	</tr>	
	<%
	}
	ps=con.prepareStatement("select SERIAL_NO,REL_MONTH,REL_YEAR,AMOUNT,TRANS_TYPE,CATEGORY,GPF_NO from HRM_GPF_EXCESS_CR_DB_CON where GPF_NO=?  and CATEGORY=? and INTEREST_CALCULATED_STATUS not in ('Y')" );
	    ps.setString(1,gpf_no);
	    ps.setString(2,"Regular");
        rs=ps.executeQuery(); 
        while(rs.next())
        { excess_Int_stat=false;%>
	<tr class="table">
		<td align="center" colspan="7">
		<div align="center">Excess Interest not yet Calculated</div>
		</td>
	</tr>
	<%	
			}if(excess_Int_stat){%>
			<tr class="table">
		<td align="center" colspan="7">
		<div align="center">No data to display</div>
		</td>
	</tr>
			<%} %>
			
	<tr class="tdH">
	<td colspan="7"><center><b>Partial Interest Details</b></center></td>
	</tr>
	<tr class="tdH">
		<td colspan="1">
		<div align="left">A/C Month & Year</div>
		</td>
		<td colspan="1">
		<div align="left">Relative Month</div>
		</td>
		<td colspan="1">
		<div align="left">Subscription Amount(Rs)</div>
		</td>

		<td colspan="1">
		<div align="left">Refund Amount(Rs)</div>
		</td>

		<td colspan="1">
		<div align="left">Withdrawal Amount(Rs)</div>
		</td>
		<td colspan="1">
		<div align="left">Month End Balance(Rs)</div>
		</td>
		<td colspan="1">
		<div align="left">Interest Amount(Rs)</div>
		</td>
	</tr>
	<%

System.out.println("Entered here ------------");
String slip[]=fin_year.split("-");
	System.out.println("slip------------"+slip[0]+"    "+slip[1]);
	ac_year=Integer.parseInt(slip[0]);
	ac_month=3;
	//System.out.println("ac_month------------"+ac_month);
			ps=con.prepareStatement("select count(*) from HRM_GPF_MONTHLY_BALANCE where gpf_no=? and fin_year=? and interest_type='Reg' and PARTIAL_FULL='P'");
			ps.setString(1,gpf_no);
			ps.setString(2,fin_year);
			rs=ps.executeQuery();
			if(rs.next())
			{
				count=rs.getInt(1);
			}
			rs.close();
			if(count==0)
			{
			partial_stat=true;
			%>

	<tr class="table">
		<td align="center" colspan="7">
		<div align="center">Partial Interest not yet Calculated</div>
		</td>
	</tr>
	<%	
			}
			else
			{
		do
			{
			ac_month++;
			flag=0;
			System.out.println("ac_month------------"+ac_month);
			System.out.println("ac_year------------"+ac_year);
			try{
			ps=con.prepareStatement("select coalesce((sub_amount + arr_amount),0),coalesce(ref_amount,0),rel_month,rel_year FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=? order by rel_month",ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE );
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			//stmt = con.prepareStatement(sql,ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			
			rs=ps.executeQuery();
			//boolean b=rs.next();
			     while(rs.next()) 
			     {
			    	 flag=1;
			  	 System.out.println("first sub_amount::--------------  "+sub_amount);
			  	   if(rs.isLast())
			  	   {
			  		 
				  	   sub_amount=rs.getInt(1);
				  	 ref_amount=rs.getInt(2);
				  	   rel_month=rs.getInt(3);
				  	 rel_year=rs.getInt(4);
			  		 System.out.println("last ----------------");
			  		 ps=con.prepareStatement("select coalesce(SUM(withdrwal_amount),0)FROM HRM_GPF_WITHDRAWALNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
						ps.setString(1,gpf_no);
						ps.setInt(2,ac_month);
						ps.setInt(3,ac_year);
						rs1=ps.executeQuery();
						     if(rs1.next()) 
						     {
						  	   with_amount=rs1.getInt(1);
						     
						     }
						rs1.close();
						
						System.out.println("with_amount------------"+with_amount);
						ps=con.prepareStatement("select coalesce(MONTHLY_BALANCE,0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and AC_MONTH=? and AC_YEAR=? and fin_year=? and interest_type='Reg'" );
						ps.setString(1,gpf_no);
						ps.setInt(2,ac_month);
						ps.setInt(3,ac_year);
						ps.setString(4,fin_year);
						rs2=ps.executeQuery();
						     if(rs2.next()) 
						     {
						  	   bal=rs2.getInt(1);
						     
						     }
						
						rs2.close();
						System.out.println("bal------------"+bal);
						interest=(bal*(0.006666667));
						tot_interest=tot_interest+interest;
						roundtotalInterest=roundtotalInterest+Math.round(interest);
						month_year=months[ac_month-1]+"-"+ac_year;
						System.out.println("month_year------------"+month_year);
						rel_month_year=months[rel_month-1]+"-"+rel_year;
						System.out.println("rel_month_year------------"+rel_month_year);
						%>
	<tr class="table">
		<td colspan="1">
		<div align="left"><%=month_year%></div>
		</td>
		<td colspan="1">
		<div align="left"><%=rel_month_year%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=sub_amount%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=ref_amount%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=with_amount%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=bal%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=Double.valueOf(df.format(interest))%></div>
		</td>
		
	</tr>
	<%
			  	   }
			  	   else
			  	   {
			  		
			  		 sub_amount=rs.getInt(1);
				  	 ref_amount=rs.getInt(2);
				  	   rel_month=rs.getInt(3);
				  	 rel_year=rs.getInt(4);
			  		 System.out.println("this is else ----------");
			  		 month_year=months[ac_month-1]+"-"+ac_year;
						System.out.println("month_year------------"+month_year);
						rel_month_year=months[rel_month-1]+"-"+rel_year;
						System.out.println("rel_month_year------------"+rel_month_year);
			  	  %>
	<tr class="table">
		<td colspan="1">
		<div align="left"><%=month_year%></div>
		</td>
		<td colspan="1">
		<div align="left"><%=rel_month_year%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=sub_amount%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=ref_amount%></div>
		</td>
		<td colspan="1">
		<div align="right">-</div>
		</td>
		<td colspan="1">
		<div align="right">-</div>
		</td>
		<td colspan="1">
		<div align="right">-</div>
		</td>
		
	</tr>
	<%
			  	   }
			  	 sub_total=sub_total+sub_amount;
					ref_total=ref_total+ref_amount;
					with_total=with_total+with_amount;
					
					
			     }
			     }
			     catch(Exception e)
			     {
			      System.out.println("gpppp"+e);
			     }
			rs.close();
			ps.close();
			if(flag==0)
			{
			try{
				 ps=con.prepareStatement("select coalesce(SUM(withdrwal_amount),0)FROM HRM_GPF_WITHDRAWALNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
					ps.setString(1,gpf_no);
					ps.setInt(2,ac_month);
					ps.setInt(3,ac_year);
					rs1=ps.executeQuery();
					     if(rs1.next()) 
					     {
					  	   with_amount=rs1.getInt(1);
					     
					     }
					rs1.close();
					
					System.out.println("with_amount------------"+with_amount);
				ps=con.prepareStatement("select coalesce(MONTHLY_BALANCE,0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and AC_MONTH=? and AC_YEAR=? and fin_year=? and interest_type='Reg'" );
				ps.setString(1,gpf_no);
				ps.setInt(2,ac_month);
				ps.setInt(3,ac_year);
				ps.setString(4,fin_year);
				rs2=ps.executeQuery();
				     if(rs2.next()) 
				     {
				  	   bal=rs2.getInt(1);
				     
				     }
				
				rs2.close();
				System.out.println("bal------------"+bal);
				interest=(bal*(0.006666667));
				tot_interest=tot_interest+interest;
				roundtotalInterest=roundtotalInterest+Math.round(interest);
				 month_year=months[ac_month-1]+"-"+ac_year;
					System.out.println("month_year------------"+month_year);
					
				%>
	<tr class="table">
		<td colspan="1">
		<div align="left"><%=month_year%></div>
		</td>
		<td colspan="1">
		<div align="left">-</div>
		</td>
		<td colspan="1">
		<div align="right">-</div>
		</td>
		<td colspan="1">
		<div align="right">-</div>
		</td>
		<td colspan="1">
		<div align="right"><%=with_amount%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=bal%></div>
		</td>
		<td colspan="1">
		<div align="right"><%=Double.valueOf(df.format(interest)) %></div>
		</td>
		
	</tr>
	<%
                 }
                 catch(Exception e)
			{
			 System.out.println("gpppp"+e);
			 e.printStackTrace();
			}
			}
			
			
			
			
			
			if(ac_month==12)
			{
				ac_month=0;
				ac_year=ac_year+1;
			}
			counter++;
			//System.out.println(ac_month!=curr_month);
			//System.out.println(ac_year!=curr_year);
System.out.println("one iteration finish");
	interest=0;
	}while(!(counter==count));
			}
	
	
	
	
	
  }
  catch(SQLException e)
  {
      System.out.println("last"+e);
      e.printStackTrace();
  }
 
%>
<%if(!partial_stat){ %>
<tr class="tdH">

		<td colspan="6">
		<div align="right">Total Partial Interest:(Rs)</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Double.valueOf(df.format(tot_interest)) %>
		</div>
		<input type="hidden" name="tot_interest" id="tot_interest" value="<%=Double.valueOf(df.format(tot_interest))%>"/>
		</td>

	</tr>
	<tr class="tdH">

		<td colspan="6">
		<div align="right">Round(Total Partial Interest:(Rs))</div>
		</td>
		<td colspan="1">
		<div align="right"><%=Math.round(tot_interest) %>
		</div>
		<input type="hidden" name="round_interest" id="round_interest" value="<%=Math.round(tot_interest)%>"/>
		</td>

	
		

	</tr>
	<%} %>
	<tr class="table">
		<td colspan="3" align="center">Report&nbsp;Type</td>
		<td colspan="4" align="left"><select name="cmbReportType">
			<option value="PDF" selected="selected">PDF</option>
			<option value="EXCEL">EXCEL</option>
			<!--  <option value="TXT">TXT</option>-->
			<option value="HTML">HTML</option>
		</select></td>
	</tr>
	<tr>
		<td colspan="7" class="tdH" align="center">
		<% if(count==0)
			{%> <input type="button" disabled="disabled" value="Generate Report" />
		<%}else{ %> <input type="submit" value="Generate Report" /> <%} %>
		</td>
	</tr>
</table>
</form>
</body>
</html>