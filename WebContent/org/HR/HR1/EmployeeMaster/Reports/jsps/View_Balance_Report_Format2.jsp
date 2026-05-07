<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
</head>
<body>
 <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;

  ResultSet results=null;
  ResultSet results1=null;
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

         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
  int ImpReg=0,Imp2003=0;
  String slip_fin_year="",gpf_no="",emp_name="",month_year="";
  int close_bal=0,ac_month=0,ac_year=0,sub_amount=0,ref_amount=0,with_amount=0,sub_total=0,ref_total=0,with_total=0;
  String months[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
  java.util.Date d=new java.util.Date();
  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
  int curr_month=d.getMonth()+1;
  int curr_year=d.getYear()+1900;
  System.out.println("Curr month& year"+curr_month+" "+curr_year);
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	    ps=con.prepareStatement("select GPF_NO from HRM_MST_EMPLOYEES where EMPLOYEE_ID=?" );
	    ps.setInt(1,empid);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               gpf_no=rs.getString(1);
             
             }
        rs.close();
        ps.close();
        System.out.println("gpf_no------------"+gpf_no);
        
        ps=con.prepareStatement("select EMPLOYEE_NAME||' '||EMPLOYEE_INITIAL from HRM_MST_EMPLOYEES where GPF_NO=?" );
	    ps.setString(1,gpf_no);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               emp_name=rs.getString(1);
             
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
  
  %>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="4">Balance Details</th> </tr>
<tr class="table">
                  <td>
                    <div align="left">GPF No :</div>
                  </td>
                  <td>
                    <div align="left"><%=gpf_no%>
                    </div>
                   </td>
                    <td>
                    <div align="left">Name :</div>
                  </td>
                  <td>
                    <div align="left"><%=emp_name%>
                    </div>
                   </td>
</tr>
<tr class="table">
                  <td colspan="2">
                    <div align="left">Opening Balance:</div>
                  </td>
                  <td colspan="2">
                    <div align="left"><%=close_bal%>
                    </div>
                   </td>
 </tr>
 <tr class="table">
                  <td colspan="2">
                    <div align="left">As per the last Slip Year:</div>
                  </td>
                  <td colspan="2">
                    <div align="left"><%=slip_fin_year%>
                    </div>
                   </td>
</tr>
<tr class="tdH">
                  <td colspan="1">
                    <div align="left">Month & Year</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Subscription Amount</div>
                  </td>
                 
                   <td colspan="1">
                    <div align="left">Refund Amount</div>
                  </td>
                  
                   <td colspan="1">
                    <div align="left">Withdrawal Amount</div>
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
			if(ac_month==12)
			{
				ac_month=1;
				ac_year=ac_year+1;
			}
			else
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
			
			System.out.println("ac_month------------"+ac_month);
			System.out.println("ac_year------------"+ac_year);
			System.out.println(ac_month!=curr_month);
			System.out.println(ac_year!=curr_year);
		%>
<tr class="table">
                  <td colspan="1">
                    <div align="left"><%=month_year%>
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="left"><%=sub_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="left"><%=ref_amount%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="left"><%=with_amount%>
                    </div>
                   </td>
                 
</tr>

<%

	}while(!(ac_month==curr_month&&ac_year==curr_year));
	
		ps=con.prepareStatement("select coalesce(((IMPREG_OB+IMPREG_CR)-IMPREG_DB),0) FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=?" );
		ps.setString(1,gpf_no);
		rs=ps.executeQuery();
		     if(rs.next()) 
		     {
		  	   ImpReg=rs.getInt(1);
		     
		     }
		rs.close();
		ps.close();
		System.out.println("ImpReg------------"+ImpReg);
		
		ps=con.prepareStatement("select coalesce(((IMP2003_OB+IMP2003_CR)-IMP2003_DB),0) FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=?" );
		ps.setString(1,gpf_no);
		rs=ps.executeQuery();
		     if(rs.next()) 
		     {
		  	   Imp2003=rs.getInt(1);
		     
		     }
		rs.close();
		ps.close();
		System.out.println("Imp2003------------"+Imp2003);
	
	
	
	
	
  }
  catch(SQLException e)
  {
      System.out.println(e);
  }
%>

<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">Total :
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="left"><%=sub_total%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="left"><%=ref_total%>
                    </div>
                   </td>
                   <td colspan="1">
                    <div align="left"><%=with_total%>
                    </div>
                   </td>
                 
</tr>
<tr class="table" >
                  <td colspan="2">
                    <div align="left">Balance on <%=dateFormat.format(d)%>  :
                    </div>
                   </td>
                  <td colspan="2">
                    <div align="left"><%=(close_bal+sub_total+ref_total)-with_total%>
                    </div>
                   </td>
</tr>
<tr class="table" >
                  <td colspan="2">
                    <div align="left">Impound Regular Balance :
                    </div>
                   </td>
                  <td colspan="2">
                    <div align="left"><%=ImpReg%>
                    </div>
                   </td>
</tr>

<tr class="table" >
                  <td colspan="2">
                    <div align="left">Impound 2003 Balance :
                    </div>
                   </td>
                  <td colspan="2">
                    <div align="left"><%=Imp2003%>
                    </div>
                   </td>
</tr>


</table>

</body>
</html>
