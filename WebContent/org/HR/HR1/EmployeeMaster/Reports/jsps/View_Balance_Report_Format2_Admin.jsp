<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Balance Details</title>
            <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
</head>
<body>
 <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;

  ResultSet results=null;
  ResultSet rs1=null;
  ResultSet results2=null;
    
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
  
  int ImpReg=0,Imp2003=0,sum_interest=0,total=0,v1=0,v2=0,v3=0,emp_id=0,miss_amt=0;
  String slip_fin_year="",gpf_no="",emp_name="",month_year="";
  int close_bal=0,ac_month=0,ac_year=0,sub_amount=0,ref_amount=0,with_amount=0,sub_total=0,ref_total=0,with_total=0;
  String months[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
  java.util.Date d=new java.util.Date();
  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
  int curr_month=d.getMonth()+1;
  int curr_year=d.getYear()+1900;
  System.out.println("Curr month& year"+curr_month+" "+curr_year);
  gpf_no=request.getParameter("gpf_no");
  System.out.println("gpf_no="+gpf_no);
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	 
        
        ps=con.prepareStatement("select EMPLOYEE_NAME||' '||EMPLOYEE_INITIAL,employee_id from HRM_MST_EMPLOYEES where GPF_NO=?" );
	    ps.setString(1,gpf_no);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               emp_name=rs.getString(1);
               emp_id=rs.getInt(2);
             
             }
        rs.close();
        ps.close();
        System.out.println("emp_name------------"+emp_name);
        
          ps=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED" );
          rs=ps.executeQuery();
               if(rs.next()) 
               {
                  slip_fin_year=rs.getString(1);
               
               }
          rs.close();
          ps.close();
          System.out.println("Fin Year------------"+slip_fin_year);
          
          ps=con.prepareStatement("select CLOSING_BALANCE_REGULAR from HRM_GPF_REGULAR_CB where GPF_NO=? and FINANCIAL_YEAR=?" );
          ps.setString(1,gpf_no);
          ps.setString(2,slip_fin_year);
          rs=ps.executeQuery();
               if(rs.next()) 
               {
            	   close_bal=rs.getInt(1);
               
               }
          rs.close();
          ps.close();
          System.out.println("close_bal------------"+close_bal);
          
          
          ps=con.prepareStatement("select coalesce((IMPREG_OB),0) FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=?" );
  		ps.setString(1,gpf_no);
  		rs=ps.executeQuery();
  		     if(rs.next()) 
  		     {
  		  	   ImpReg=rs.getInt(1);
  		     
  		     }
  		rs.close();
  		ps.close();
  		System.out.println("ImpReg------------"+ImpReg);
  		
  		ps=con.prepareStatement("select coalesce((IMP2003_OB),0) FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=?" );
  		ps.setString(1,gpf_no);
  		rs=ps.executeQuery();
  		     if(rs.next()) 
  		     {
  		  	   Imp2003=rs.getInt(1);
  		     
  		     }
  		rs.close();
  		ps.close();
  		System.out.println("Imp2003------------"+Imp2003);
  	
  
  %>
<table cellspacing="2" cellpadding="3" border="1" width="50%" align="center">
<tr class="tdH">
<th align="center" colspan="6">Balance Details</th> </tr>
<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF No :</div>
                  </td>
                  <td colspan="3">
                    <div align="left"><%=gpf_no%>
                    </div>
                   </td>
 </tr>
 <tr>
                    <td colspan="3">
                    <div align="left">Employee Name :</div>
                  </td>
                  <td colspan="3">
                    <div align="left"><%=emp_name%>
                    </div>
                   </td>
 </tr>
 <tr>
                         <td colspan="3">
                    <div align="left">Employee Id :</div>
                  </td>
                  <td colspan="3">
                    <div align="left"><%=emp_id%>
                    </div>
                   </td>
</tr>

 <tr  class="tdH">
                  <td colspan="3">
                    <div align="left">As per the last Slip Year:</div>
                  </td>
                  <td colspan="3">
                    <div align="left"><%=slip_fin_year%>
                    </div>
                   </td>
</tr>

<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Regular Opening Balance:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=close_bal%>
                    </div>
                   </td>
 </tr>

<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound Regular Balance:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=ImpReg%>
                    </div>
                   </td>
 </tr> 
 
 <tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound 2003 Balance:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=Imp2003%>
                    </div>
                   </td>
 </tr> 
 
<tr class="tdH">
                  <td colspan="3">
                    <div align="left">Month & Year</div>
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
                 
</tr>
<%
String slip[]=slip_fin_year.split("-");
	System.out.println("slip------------"+slip[0]+"    "+slip[1]);
	ac_year=Integer.parseInt(slip[1]);
	ac_month=3;
	System.out.println("ac_month------------"+ac_month);
	System.out.println("curr_month------------"+curr_month);
	System.out.println("first::  "+(ac_month!=curr_month));
	//for(;!(ac_month==curr_month&&ac_year==curr_year);ac_month++)
		do
	{
			ac_month++;
			ps=con.prepareStatement("select coalesce(SUM(sub_amount + arr_amount),0) FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			     if(rs.next()) 
			     {
			  	   sub_amount=rs.getInt(1);
			     
			     }
			rs.close();
			ps.close();
			System.out.println("sub_amount------------"+sub_amount);
			
			ps=con.prepareStatement("select coalesce(SUM(REF_AMOUNT),0) FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			     if(rs.next()) 
			     {
			  	   ref_amount=rs.getInt(1);
			     
			     }
			rs.close();
			ps.close();
			System.out.println("ref_amount------------"+ref_amount);
			
			ps=con.prepareStatement("select coalesce(SUM(withdrwal_amount),0)FROM HRM_GPF_WITHDRAWALNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			     if(rs.next()) 
			     {
			  	   with_amount=rs.getInt(1);
			     
			     }
			rs.close();
			ps.close();
			System.out.println("with_amount------------"+with_amount);
			
			month_year=months[ac_month-1]+"-"+ac_year;
			System.out.println("month_year------------"+month_year);
			sub_total=sub_total+sub_amount;
			ref_total=ref_total+ref_amount;
			with_total=with_total+with_amount;
			if(ac_month==12)
			{
				ac_month=0;
				ac_year=ac_year+1;
			}
			System.out.println("ac_month------------"+ac_month);
			System.out.println("ac_year------------"+ac_year);
			System.out.println(ac_month!=curr_month);
			System.out.println(ac_year!=curr_year);
		%>
<tr class="table">
                  <td colspan="3">
                    <div align="left"><%=month_year%>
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
                 
</tr>

<%

	}while(!(ac_month==curr_month&&ac_year==curr_year));
	
		
%>

<tr class="tdH" >
                  <td colspan="3">
                    <div align="right">Total(Rs) :
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="right"><%=sub_total%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=ref_total%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="right"><%=with_total%>
                    </div>
                   </td>
                 
</tr>
<!--<tr class="table" >
                  <td colspan="2">
                    <div align="left">GPF Balance on <%=dateFormat.format(d)%> (Rs) :
                    </div>
                   </td>
                  <td colspan="2">
                    <div align="right"><%=(close_bal+sub_total+ref_total)-with_total%>
                    </div>
                   </td>
</tr>
--><tr class="tdH1">
                  <td colspan="6">
                    <div align="center">GPF Missing CR/DB Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">HO_JRNL_MST_ID</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Rel month/Rel Year</div>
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

v1=(close_bal+sub_total+ref_total)-with_total;
v2=ImpReg;
v3=Imp2003;
System.out.println("v1="+v1); 
ps=con.prepareStatement("select * from HRM_GPF_MISSING_CR_DB_CON where gpf_no=?" );
	ps.setString(1,gpf_no);
	rs=ps.executeQuery();
	     while(rs.next()) 
	     {
	    	 
	    	 ps=con.prepareStatement("select sum(INTEREST_VALUE) from HRM_GPF_MISSING_INTEREST where SERIAL_NO=?" );
	    	 ps.setInt(1,rs.getInt("SERIAL_NO"));
	    	 rs1=ps.executeQuery();
	    	      if(rs1.next()) 
	    	      {
	    	     	 sum_interest=rs1.getInt(1);
	    	      }
	    	      rs1.close();
	    	    miss_amt=rs.getInt("AMOUNT");
	  	   %>
	  	 <tr class="table" >
                  <td colspan="1">
                    <div align="left"><%=rs.getString("HO_JRNL_MST_ID") %>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="left"><%=rs.getString("REL_MONTH")%>/<%=rs.getString("REL_YEAR")%>
                    </div>
                   </td>
                    
                  
               <td colspan="1">
                    <div align="right"><%=rs.getInt("AMOUNT")%>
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
                    <div align="right"><%=sum_interest%>
                    </div>
                   </td>
                 
</tr>  
	  	   
	  	   <%
	     
	  	   if(rs.getString("CATEGORY").equals("Regular")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v1=v1+miss_amt+sum_interest;
	  	   }
	  	   else if(rs.getString("CATEGORY").equals("Regular")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v1=v1-miss_amt-sum_interest;
	  	   }
	  	 else if(rs.getString("CATEGORY").equals("ImpReg")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v2=v2+miss_amt+sum_interest;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("ImpReg")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v2=v2-miss_amt-sum_interest;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("Imp2003")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v3=v3+miss_amt+sum_interest;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("Imp2003")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v3=v3-miss_amt-sum_interest;
	  	   }
	  	 System.out.println("v1 now="+v1);  
	     }
	rs.close();
	ps.close();
	
	


}
catch(SQLException e)
{
System.out.println(e);
}





%>
<tr class="tdH" >
                  <td colspan="6">
                    <div align="center">Current balance:(Rs)
                    </div>
                   </td>
                                  
</tr>
<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Regular:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=v1%>
                    </div>
                   </td>
 </tr>

<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=v2%>
                    </div>
                   </td>
 </tr> 
 
 <tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound 2003:(Rs)</div>
                  </td>
                  <td colspan="3">
                    <div align="right"><%=v3%>
                    </div>
                   </td>
 </tr> 
</table>

</body>
</html>
