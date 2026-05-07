<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.text.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Regular(Full) Interest Details</title>
  <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
</head>
<body>
<form name="interest" method="post"
	action="../../../../../view_regular_interest_serv">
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

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  %>
  <%

  
	float rate=8;
  int ImpReg=0,Imp2003=0,bal=0,rel_month=0,flag=0,rel_year=0,count=0;
  double interest,tot_interest=0;
  String fin_year="",gpf_no="",emp_name="",month_year="",rel_month_year="",design="";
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
 
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	 
        
        ps=con.prepareStatement("select e.EMPLOYEE_NAME||' '||e.EMPLOYEE_INITIAL,d.designation from HRM_EMP_CURRENT_POSTING c,HRM_MST_DESIGNATIONS d,HRM_MST_EMPLOYEES e where e.employee_id=c.employee_id and c.DESIGNATION_ID=d.DESIGNATION_ID and e.gpf_no=?");
	    ps.setString(1,gpf_no);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               emp_name=rs.getString(1);
               design=rs.getString(2);
             
             }
        rs.close();
        ps.close();
        System.out.println("emp_name------------"+emp_name);

          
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
          
          ps=con.prepareStatement("select INTEREST_RATE from HRM_GPF_MST_INT_RATE where FINANCIAL_YEAR=?" );
          ps.setString(1,fin_year);
          rs=ps.executeQuery();
               if(rs.next()) 
               {
            	   rate=rs.getFloat(1);
               
               }
          rs.close();
          ps.close();
          System.out.println("close_bal------------"+close_bal);
  
  %>
  <br><br></br>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="7">Regular(Full) Interest Details</th> </tr>
<tr class="table">
                  <td colspan="2">
                    <div align="left">GPF No :</div>
                  </td>
                  <td colspan="1">
                    <div align="left"><%=gpf_no%><input type="hidden" name="gpf_no" value="<%=gpf_no%>"/>
                    </div>
                   </td >
                  <td colspan="2">
                    <div align="left">Financial Year:</div>
                  </td>
                  <td colspan="2">
                    <div align="right"><%=fin_year%><input type="hidden" name="fin_year" id="fin_year" value="<%=fin_year%>"/>
                    </div>
                   </td>
               
</tr>

 <tr class="table">
 				     <td colspan="2">
                    <div align="left">Name :</div>
                  </td>
                  <td colspan="1">
                    <div align="left"><%=emp_name%><input type="hidden" name="emp_name" value="<%=emp_name%>"/>
                    </div>
                   </td>
                   
                  <td colspan="2">
                    <div align="left">Opening Balance:(Rs)</div>
                  </td>
                  <td colspan="2">
                    <div align="right"><%=close_bal%><input type="hidden" name="close_bal" value="<%=close_bal%>"/>
                    </div>
                   </td>
</tr>
<tr class="table">
                  <td colspan="2">
                    <div align="left">Designation :</div>
                  </td>
                  <td colspan="1">
                    <div align="left"><%=design%><input type="hidden" name="design" value="<%=design%>"/>
                    </div>
                   </td >
                    <td colspan="2">
                    <div align="left">Interest Rate (%) :</div>
                  </td>
                  <td colspan="2">
                    <div align="right"><%=rate%><input type="hidden" name="rate" value="<%=rate%>"/>
                    </div>
                   </td >
               
</tr>

<tr class="tdH">
                  <td colspan="1">
                    <div align="left">A/C Month & Year</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Relative Month & Year</div>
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
	//System.out.println("curr_month------------"+curr_month);
	//System.out.println("first::  "+(ac_month!=curr_month));
	//for(;!(ac_month==curr_month&&ac_year==curr_year);ac_month++)
		do
	{
			ac_month++;
			flag=0;
			System.out.println("ac_month------------"+ac_month);
			System.out.println("ac_year------------"+ac_year);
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
						ps=con.prepareStatement("select coalesce(MONTHLY_BALANCE,0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and AC_MONTH=? and AC_YEAR=? and fin_year=? and INTEREST_TYPE='Reg' and partial_full='F'" );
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
						interest=(bal*(rate/1200));
						tot_interest=tot_interest+Math.round(interest);
						month_year=months[ac_month-1]+"-"+ac_year;
						System.out.println("month_year------------"+month_year);
						rel_month_year=months[rel_month-1]+"-"+rel_year;
						System.out.println("rel_month_year------------"+rel_month_year);
						%>
						 <tr class="table">
                  <td colspan="1">
                    <div align="left"><%=month_year%><% count++; %>
                    </div>
                   </td>
                    <td colspan="1">
                    <div align="left"><%=rel_month_year%>
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="right"><%=sub_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=ref_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=with_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=bal%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=Math.round(interest) %>
                    </div>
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
                    <div align="left"><%=month_year%><% count++; %>
                    </div>
                   </td>
                    <td colspan="1">
                    <div align="left"><%=rel_month_year%>
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="right"><%=sub_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=ref_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right">-
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right">-
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right">-
                    </div>
                   </td>
                  </tr>
			  	   <%
			  	   }
			  	 sub_total=sub_total+sub_amount;
					ref_total=ref_total+ref_amount;
					with_total=with_total+with_amount;
					
					
			     }
			     
			rs.close();
			ps.close();
			if(flag==0)
			{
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
				ps=con.prepareStatement("select coalesce(MONTHLY_BALANCE,0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and AC_MONTH=? and AC_YEAR=? and fin_year=? and INTEREST_TYPE='Reg' and partial_full='F'" );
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
				interest=(bal*(rate/1200));
				tot_interest=tot_interest+Math.round(interest);
				 month_year=months[ac_month-1]+"-"+ac_year;
					System.out.println("month_year------------"+month_year);
					
				%>
				 <tr class="table">
                 <td colspan="1">
                   <div align="left"><%=month_year%><% count++; %>
                   </div>
                  </td>
                   <td colspan="1">
                   <div align="left"> -
                   </div>
                  </td>
                 <td colspan="1">
                   <div align="right"> -
                   </div>
                  </td>
                  <td colspan="1">
                   <div align="right"> -
                   </div>
                  </td>
                  <td colspan="1">
                   <div align="right"> <%=with_amount%>
                   </div>
                  </td>
                  <td colspan="1">
                   <div align="right"><%=bal%>
                   </div>
                  </td>
                  <td colspan="1">
                   <div align="right"><%=Math.round(interest) %>
                   </div>
                  </td>
                 </tr>
                 <%
			}
			
			
			
			
			
			if(ac_month==12)
			{
				ac_month=0;
				ac_year=ac_year+1;
			}
			
			//System.out.println(ac_month!=curr_month);
			//System.out.println(ac_year!=curr_year);
System.out.println("one iteration finish");
	interest=0;
	}while(ac_month!=3);
	
	
	
	
	
  }
  catch(SQLException e)
  {
      System.out.println(e);
  }
%>

<tr class="tdH" >

                   <td colspan="6">
                    <div align="right">Total Interest(Rs)
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=Math.round(tot_interest)%><input type="hidden" name="total_interest" id="total_interest" value="<%=Math.round(tot_interest)%>"/>
                    </div>
                   </td>
                 
</tr>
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