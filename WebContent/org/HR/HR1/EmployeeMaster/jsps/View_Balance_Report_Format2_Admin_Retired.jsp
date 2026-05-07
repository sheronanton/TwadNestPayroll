<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Balance Details</title>
            <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
          <script type="text/javascript">
          function views(){
        
          var gpf_no= document.getElementById('gpf_no').value;
          var SLIP_ISSUED_FIN_YEAR= document.getElementById('SLIP_ISSUED_FIN_YEAR').value;
          var CLOSING_BALANCE_REGULAR= document.getElementById('CLOSING_BALANCE_REGULAR').value;
          var IMPREG_OB= document.getElementById('IMPREG_OB').value;
          var IMP2003_OB= document.getElementById('IMP2003_OB').value;
          var Regular_Rs= document.getElementById('Regular_Rs').value;
          var Impound_Rs= document.getElementById('Impound_Rs').value;
          var Impound_2003_Rs= document.getElementById('Impound_2003_Rs').value;
           //alert("Regular_Rs "+Regular_Rs+" Impound_Rs "+Impound_Rs);
          if(gpf_no.length>0){
         
              document.view_balance.action="view_balance_report";//?gpf_no="
             // +gpf_no+"&SLIP_ISSUED_FIN_YEAR="+SLIP_ISSUED_FIN_YEAR
            //  +"&CLOSING_BALANCE_REGULAR="+CLOSING_BALANCE_REGULAR+"&IMPREG_OB="+IMPREG_OB+"&IMP2003_OB="+IMP2003_OB+"&Regular_Rs="+Regular_Rs+
            //  "&Impound_Rs="+Impound_Rs+"&Impound_2003_Rs="+Impound_2003_Rs;
            //  document.view_balance.method="POST";
              alert("Hi23");
             
             // alert(document.view_balance.action);
              document.view_balance.submit();
              alert("Hi33");
               return true;
          }
          else{
          	  alert("Invalid GPF No");
          	   return false;
          }
          }
          </script>
</head>
<body>
<form name="view_balance" id="view_balance" action="../../../../../view_balance_report" method="post" >
 <%
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null,ps1=null;
    Statement st=null;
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
          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
          ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
  
          Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  int v1_excess=0,v2_excess=0,v3_excess=0,miss_amt_excess=0,sum_interest_excess=0;
  int ImpReg=0,Imp2003=0,sum_interest=0,total=0,v1=0,v2=0,v3=0,emp_id=0,miss_amt=0,impreg_cr=0,impreg_db=0,imp2003_cr=0,imp2003_db=0,fimpreg=0,fimp2003=0,reg_Par=0,imp_Par=0;
  
  String slip_fin_year="",gpf_no="",emp_name="",month_year="";
  int close_bal=0,ac_month=0,ac_year=0,ref_amount=0,with_amount=0,arr_amount=0,sub_total=0,ref_total=0,with_total=0;
  int[] sub_amount;
  String[] relmonth_year;
  String months[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
  java.util.Date d=new java.util.Date();
  DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
  int curr_month=d.getMonth()+1;
  int curr_year=d.getYear()+1900;
  System.out.println("Curr month& year"+curr_month+" "+curr_year);
  gpf_no=request.getParameter("gpf_no");
 // System.out.println("gpf_no="+gpf_no);
  try
  {  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	   // System.out.println("user id::"+empProfile.getEmployeeId());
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
      //  System.out.println("emp_name------------"+emp_name);
        
          ps=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED" );
          rs=ps.executeQuery();
               if(rs.next()) 
               {
                  slip_fin_year=rs.getString(1);               
               }
          rs.close();
          ps.close();
         // System.out.println("Fin Year------------"+slip_fin_year);
          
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
         // System.out.println("close_bal------------"+close_bal);
          
          
          ps=con.prepareStatement("select coalesce((IMPREG_OB),0) as IMPREG_OB, coalesce(IMPREG_DB,0) as IMPREG_DB,coalesce((IMPREG_CR),0) as IMPREG_CR FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=?" );
    		ps.setString(1,gpf_no);
    		rs=ps.executeQuery();
    		     if(rs.next()) 
    		     {
    		  	   ImpReg=rs.getInt("IMPREG_OB");
    		       impreg_cr=rs.getInt("IMPREG_CR");
    		       impreg_db=rs.getInt("IMPREG_db");
    		     }
    		     fimpreg=(ImpReg-impreg_db)+impreg_cr;
    		rs.close();
    		ps.close();
    	//	System.out.println("ImpReg------------"+ImpReg);
    		
    		ps=con.prepareStatement("select coalesce((imp2003_OB),0) as imp2003_OB, coalesce(imp2003_DB,0) as imp2003_DB,coalesce((imp2003_CR),0) as imp2003_CR FROM HRM_GPF_IMPOUND_BALANCE_VIEW where gpf_no=? " );
    		ps.setString(1,gpf_no);
    		rs=ps.executeQuery();
    		     if(rs.next()) 
    		     {
    		  	   Imp2003=rs.getInt("imp2003_OB");
    		       imp2003_db=rs.getInt("imp2003_DB");
    		       imp2003_cr=rs.getInt("imp2003_CR");    		       
    		     }
    		     fimp2003=(Imp2003-imp2003_db)+imp2003_cr;
    		     ps=con.prepareStatement("select coalesce(sum(MONTHEND_INTEREST),0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and interest_type='Reg'" );
				ps.setString(1,gpf_no); 
				rs=ps.executeQuery();
				if(rs.next()) 
    		     {
    		     reg_Par=rs.getInt(1);
    		     }
    		     ps=con.prepareStatement("select coalesce(sum(MONTHEND_INTEREST),0)FROM HRM_GPF_MONTHLY_BALANCE where gpf_no=? and interest_type='Imp'" );
				ps.setString(1,gpf_no); 
				rs=ps.executeQuery();
				if(rs.next()) 
    		     {
    		     imp_Par=rs.getInt(1);
    		     }
    		rs.close();
    		ps.close();
    		//System.out.println("Imp2003------------"+Imp2003);
    	
    
  %>
<table cellspacing="2" cellpadding="3" border="1" width="50%" align="center">
<tr class="tdH">
<th align="center" colspan="10">Balance Details for Retired Employee</th> </tr>
<tr class="table">
                  <td colspan="2">
                    <div align="left">GPF No :</div>
                  </td>
                  <td colspan="5">
                    <div align="left"><%=gpf_no%>
                    </div>
                    <input type="hidden" name="gpf_no" id="gpf_no" value="<%=gpf_no%>"/>
                     <input type="hidden" name="state" id="state" value="retired"/>
                   </td>
 </tr>
 <tr>
                    <td colspan="2">
                    <div align="left">Employee Name :</div>
                  </td>
                  <td colspan="5">
                    <div align="left"><%=emp_name%>
                    </div>
                   </td>
 </tr>
 <tr>
                  <td colspan="2">
                    <div align="left">Employee Id :</div>
                  </td>
                  <td colspan="5">
                    <div align="left"><%=emp_id%>
                    </div>
                   </td>
</tr>

 <tr  class="tdH">
                  <td colspan="2">
                    <div align="left">As per the last Slip Year:</div>
                  </td>
                  <td colspan="5">
                    <div align="left"><%=slip_fin_year%>
                    </div>
                     <input type="hidden" name="SLIP_ISSUED_FIN_YEAR" id="SLIP_ISSUED_FIN_YEAR" value="<%=slip_fin_year%>"></input>
                   </td>
</tr>

<tr class="table">
                  <td colspan="2">
                    <div align="left">GPF Regular Opening Balance:(Rs)</div>
                  </td>
                  <td colspan="5">
                    <div align="right"><%=close_bal%>
                    </div>
                     <input type="hidden" id="CLOSING_BALANCE_REGULAR" name="CLOSING_BALANCE_REGULAR" value="<%=close_bal%>"></input>
                   </td>
 </tr>

<tr class="table">
                  <td colspan="2">
                    <div align="left">GPF Impound Regular Balance:(Rs)</div>
                  </td>
                  <td colspan="5">
                    <div align="right"><%=ImpReg%>
                    </div>
                     <input type="hidden" name="IMPREG_OB" id="IMPREG_OB" value="<%=ImpReg%>"></input>
                   </td>
 </tr> 
 
 <tr class="table">
                  <td colspan="2">
                    <div align="left">GPF Impound 2003 Balance:(Rs)</div>
                  </td>
                  <td colspan="5">
                    <div align="right"><%=Imp2003%>
                    </div>
                     <input type="hidden" name="IMP2003_OB" id="IMP2003_OB" value="<%=Imp2003%>"></input>
                   </td>
 </tr> 
  <tr class="table">
                  <td colspan="2">
                    <div align="left">GPF Regular Partial Interest:(Rs)</div>
                  </td>
                  <td colspan="5">
                    <div align="right"><%=reg_Par%><%close_bal+=reg_Par; %>
                    </div>
                     <input type="hidden" name="reg_Par" id="reg_Par" value="<%=reg_Par%>"></input>
                   </td>
 </tr> 
  <tr class="table">
                  <td colspan="2">
                    <div align="left">GPF Impound Partial Interest:(Rs)</div>
                  </td>
                  <td colspan="5">
                    <div align="right"><%=imp_Par%><%ImpReg+=imp_Par;%>
                    </div>
                     <input type="hidden" name="imp_Par" id="imp_Par" value="<%=imp_Par%>"></input>
                   </td>
 </tr> 

<tr class="tdH">
                  <td colspan="2">
                    <div align="left">Account Month & Year</div>
                  </td>
                  <td colspan="2">
                    <div align="left">Relating Month & Year</div>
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
	System.out.println("year>>>>>>------------"+ac_year+"    "+ac_month);
	ac_year=Integer.parseInt(slip[1]);
	ac_month=3;
	System.out.println("year>>>>>>------------"+ac_year+"    "+ac_month);
   do
	{
			
			if(ac_month==12)
			{
				ac_month=1;
				ac_year=ac_year+1;
			}
			else
				ac_month++;		
			//st=con.createStatement(ResultSet.SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			ps=con.prepareStatement("select sub_amount,arr_amount,rel_year,rel_month FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=? order by rel_year,rel_month", ResultSet.TYPE_SCROLL_INSENSITIVE ,ResultSet.CONCUR_UPDATABLE);
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			int i=0,size=0;
			if(rs.last())
				size=rs.getRow();
			if(size==0)
				size=1;
			sub_amount=new int[size];
			relmonth_year=new String[size];
		//	System.out.println("count="+size);
			try{
				rs.beforeFirst();
			     while(rs.next()){
			    	int subamt=rs.getInt("sub_amount");
			  	   	sub_amount[i]=subamt+rs.getInt("arr_amount");
			  	  sub_total=sub_total+sub_amount[i];
			  	 /*	if(months[rs.getInt("rel_month")-1]+"-"+rs.getInt("rel_year")==null)
			  			relmonth_year[i]="";
			  	 	else
			  			relmonth_year[i]=months[rs.getInt("rel_month")-1]+"-"+rs.getInt("rel_year");*/
			  	   i++;			     
			     }
			}
			catch(Exception e){
				System.out.println("Error in "+e);
			}
			try{
			ps=con.prepareStatement("select rel_year,rel_month FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=? order by rel_year,rel_month");
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			i=0;
			    while(rs.next()){

	if((months[rs.getInt("rel_month")-1]+"-"+rs.getInt("rel_year")).length()<5)
			  	 {
			  			//relmonth_year[i]="";
			  			System.out.println("Months= ");
			  			ps1=con.prepareStatement("select Rel_Month,Rel_Year FROM HRM_GPF_WITHDRAWALNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
						ps1.setString(1,gpf_no);
						ps1.setInt(2,ac_month);
						ps1.setInt(3,ac_year);
						rs1=ps1.executeQuery();
			    		if(rs1.next()) 
			     		{
			     			if((months[rs1.getInt("rel_month")-1]+"-"+rs1.getInt("rel_year")).length()<5)
			  					relmonth_year[i]="";
			  				else
			  					relmonth_year[i]=months[rs1.getInt("rel_month")-1]+"-"+rs1.getInt("rel_year");
			     		}
			     		else
			  					relmonth_year[i]="";
			  		}
			  	 	else{
			  	 	System.out.println("else Months= ");
			  			relmonth_year[i]=months[rs.getInt("rel_month")-1]+"-"+rs.getInt("rel_year");
			  			}
			  	   i++;			     
			     }
			    if(i==0){
			     ps1=con.prepareStatement("select Rel_Month,Rel_Year FROM HRM_GPF_WITHDRAWALNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
						ps1.setString(1,gpf_no);
						ps1.setInt(2,ac_month);
						ps1.setInt(3,ac_year);
						rs1=ps1.executeQuery();
			    		if(rs1.next()) 
			     		{
			     			if((months[rs1.getInt("rel_month")-1]+"-"+rs1.getInt("rel_year")).length()<5)
			  					relmonth_year[i]="";
			  				else
			  					relmonth_year[i]=months[rs1.getInt("rel_month")-1]+"-"+rs1.getInt("rel_year");
			     		}
			     		else
			  					relmonth_year[i]="";
			  			i++;
			     }
			}
			catch(Exception e){
				System.out.println("Error in "+e);
			}
			rs.close();
			ps.close();
			
			//System.out.println("ref_amount------------"+arr_amount);
			
			ps=con.prepareStatement("select coalesce(SUM(REF_AMOUNT),0) FROM HRM_GPF_SUBSCRIPTIONNEW where gpf_no=? and AC_MONTH=? and AC_YEAR=? " );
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
		//	System.out.println("ref_amount------------"+ref_amount);
			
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
			month_year=months[ac_month-1]+"-"+ac_year;		
			//sub_total=sub_total+sub_amount;
			ref_total=ref_total+ref_amount;
			with_total=with_total+with_amount;
			
		/*	rs.close();
			ps.close();
			ps=con.prepareStatement("select rel_month,rel_year FROM HRM_GPF_subscriptionnew where gpf_no=? and AC_MONTH=? and AC_YEAR=?" );
			ps.setString(1,gpf_no);
			ps.setInt(2,ac_month);
			ps.setInt(3,ac_year);
			rs=ps.executeQuery();
			     if(rs.next()) 
			     {
			  	  relmonth_year=months[rs.getInt("rel_month")-1]+"-"+rs.getInt("rel_year");			     
			     }
			     else
			    	 relmonth_year="";*/
			/*System.out.println("ac_month------------"+ac_month);
			System.out.println("ac_year------------"+ac_year);
			System.out.println(ac_month!=curr_month);
			System.out.println(ac_year!=curr_year);*/
			int j=0;
			
		%>
	
<tr class="table">

                  <td rowspan='<%=size %>' colspan="2" >
                    <div align="left"><%=month_year%>
                    </div>
                  </td>
                
                  <%
                  while(j<size){
                	  if(relmonth_year[j]==null)
                		  relmonth_year[j]="";
                  if(j!=0){%>
                 <tr class="table">
                 <%}
                 %>
                   <td colspan="2">
                    <div align="left"><%=relmonth_year[j]%>
                    </div>
                   </td>
                  <td colspan="1">
                    <div align="right"><%=sub_amount[j]%>
                    </div>
                   </td>
                   <%  if(j!=0){%>
                 </tr>
                 <%}
                 %>
                 
                 <%if(j==0){ %>
                  
                   <td colspan="1" rowspan='<%=size %>'>
                    <div align="right"><%=ref_amount%> </div>
                   </td>
                   <td colspan="1" rowspan='<%=size %>'>
                    <div align="right"><%=with_amount%>
                    </div>
                   </td>
                 
</tr>

<%
                 } j++;        }	
                 System.out.println("year>>>>>>------------"+ac_year+"    "+ac_month);	
                 System.out.println("curr year>>>>>>------------"+curr_year+"    "+curr_month);	
	}while(!(ac_month==curr_month&&ac_year==curr_year));
	
		
%>

<tr class="tdH" >
                  <td colspan="4">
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
-->
<tr class="tdH1">
                  <td colspan="7">
                    <div align="center">GPF Impound Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH">
                  <td colspan="2">
                    <div align="left">Month & Year</div>
                  </td>
                  <td colspan="3">
                    <div align="left">Impound Regular Amount(Rs)</div>
                  </td>
                 
                   <td colspan="3">
                    <div align="left">Impound 2003 Amount(Rs)</div>
                  </td>
                  
                   
                 
</tr>
<%
ArrayList<String> impound=new ArrayList<String>();
//ArrayList<String> imp2003=new ArrayList<String>();
//System.out.println("impound starts-------------------->");	 
String impamt=null;
			ps=con.prepareStatement("select coalesce(impound_amount,0) as impamt,impound_type,type_trans,ac_month,ac_year FROM HRM_GPF_impound_disbnew where gpf_no=?" );
			ps.setString(1,gpf_no);
			
			rs=ps.executeQuery();
			     while(rs.next()) 
			     {
			    	         impound.add(months[rs.getInt("ac_month")-1]+"-"+rs.getInt("ac_year"));
					    	 impamt=rs.getString("impamt");
					       	 if(rs.getString("impound_type").equalsIgnoreCase("ImpReg"))
					    	 {
							    		if(rs.getString("type_trans").equalsIgnoreCase("CR"))
							    			impound.add(impamt);
							    		else
							    		{
							    			impamt="-"+impamt;
							    			impound.add(impamt);
							    		}
							    	//	System.out.println("impreg");
							    		 impound.add("-");
					    	 }
					    	 else
					    	 {
					    		
					    		 if(rs.getString("impound_type").equalsIgnoreCase("Imp2003"))
						    	 {
					    		//	 System.out.println("imp2003");			 
					    			   		if(rs.getString("type_trans").equalsIgnoreCase("CR"))
								    			impound.add(impamt);
								    		else
								    		{
								    			impamt="-"+impamt;
								    			impound.add(impamt);
								    		}
						    				
						    	 
						    	 }
					    		 else
					    			 impound.add("-"); 
					    	 }
					    	 
					     
			     }
			rs.close();
			ps.close();
	int cnt=impound.size();
	//System.out.println("cnt"+cnt);
			for(int i=0;i<cnt;i+=3)
			{
			//	System.out.println("i"+impound.get(i));	
		%>
<tr class="table">
                  <td colspan="2">
                    <div align="left"><%=impound.get(i)%>
                    </div>
                   </td>
                  <td colspan="3">
                    <div align="right"><%=impound.get(i+1)%>
                    </div>
                   </td>
                   <td colspan="2">
                    <div align="right"><%=impound.get(i+2)%>
                    </div>
                   </td>
                  
</tr>
<%} %>
<tr class="tdH1">
                  <td colspan="7">
                    <div align="center">GPF Missing CR/DB Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">HO_JRNL_MST_ID</div>
                  </td>
                   <td colspan="1">
                    <div align="left">JOURNAL_REF_NO</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Rel Month/Rel Year</div>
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
v2=fimpreg;
v3=fimp2003;
System.out.println("v1="+v1);
try
{
ps=con.prepareStatement("SELECT * " +
		"FROM " +
		"  (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"    JOURNAL_REF_NO, " +
		"    REL_MONTH, " +
		"    REL_YEAR, " +
		"    AMOUNT, " +
		"    TRANS_TYPE, " +
		"    CATEGORY, " +
		"    SERIAL_NO " +
		"  FROM " +
		"    (SELECT ho_jrnl_mst_id, " +
		"      REL_MONTH, " +
		"      REL_YEAR, " +
		"      AMOUNT, " +
		"      TRANS_TYPE, " +
		"      CATEGORY, " +
		"      SERIAL_NO " +
		"    FROM hrm_gpf_missing_cr_db_con " +
		"    WHERE gpf_no                  =? " +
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
	    	 
	    	       miss_amt=rs.getInt("AMOUNT");
	    	     	 sum_interest=rs.getInt("miss_interest");
	    	     
	    	  System.out.println("adfdaf"+miss_amt); 
	  	   %>
	  	 <tr class="table" >
                  <td colspan="1">
                  
                    <div align="left"><%=rs.getString("HO_JRNL_MST_ID") %>
                    </div>
                   </td>
                   <td colspan="1">
                  
                    <div align="left"><%=rs.getString("JOURNAL_REF_NO") %>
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
}
catch(Exception e)
{
	 System.out.println("miss"+e); 
}
		 	
	



%>

<tr class="tdH1">
                  <td colspan="7">
                    <div align="center">GPF Excess CR/DB Details
                    </div>
                   </td>
                                  
</tr>
<tr class="tdH" >
                  <td colspan="1">
                    <div align="left">HO_JRNL_MST_ID</div>
                  </td>
                   <td colspan="1">
                    <div align="left">JOURNAL_REF_NO</div>
                  </td>
                  <td colspan="1">
                    <div align="left">Rel Month/Rel Year</div>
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
v1_excess=v1;
v2_excess=v2;
v3_excess=v3;
System.out.println("v1_excess="+v1_excess);
ps.close();
rs.close();

try
{
ps=con.prepareStatement("SELECT * " +
		"FROM " +
		"  (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"    JOURNAL_REF_NO, " +
		"    REL_MONTH, " +
		"    REL_YEAR, " +
		"    AMOUNT, " +
		"    TRANS_TYPE, " +
		"    CATEGORY, " +
		"    SERIAL_NO " +
		"  FROM " +
		"    (SELECT ho_jrnl_mst_id, " +
		"      REL_MONTH, " +
		"      REL_YEAR, " +
		"      AMOUNT, " +
		"      TRANS_TYPE, " +
		"      CATEGORY, " +
		"      SERIAL_NO " +
		"    FROM HRM_GPF_EXCESS_CR_DB_CON " +
		"    WHERE gpf_no=? " +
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
	    	
	    	     	 sum_interest_excess=rs.getInt("excess_int");
	    	      
	    	    miss_amt_excess=rs.getInt("AMOUNT");
	    	    System.out.println("miss_amt_excess"+miss_amt_excess);
%>
	  	 <tr class="table" >
                  <td colspan="1">
                  
                    <div align="left"><%=rs.getString("HO_JRNL_MST_ID") %>
                    </div>
                   </td>
                   <td colspan="1">
                  
                    <div align="left"><%=rs.getString("JOURNAL_REF_NO") %>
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
                    <div align="right"><%=sum_interest_excess%>
                    </div>
                   </td>
                 
</tr>  
	  	   
<%
	     System.out.println(rs.getString("CATEGORY")+":"+rs.getString("TRANS_TYPE"));
	  	   if(rs.getString("CATEGORY").equals("Regular")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v1_excess=v1_excess-miss_amt_excess-sum_interest_excess;
	  	   }
	  	   else if(rs.getString("CATEGORY").equals("Regular")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v1_excess=v1_excess+miss_amt_excess+sum_interest_excess;
	  	   }
	  	 else if(rs.getString("CATEGORY").equals("ImpReg")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v2_excess=v2_excess-miss_amt_excess-sum_interest_excess;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("ImpReg")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v2_excess=v2_excess+miss_amt_excess+sum_interest_excess;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("Imp2003")&&(rs.getString("TRANS_TYPE").equals("CR")))
	  	   {
	  		   v3_excess=v3_excess-miss_amt_excess-sum_interest_excess;
	  	   }
	  	else if(rs.getString("CATEGORY").equals("Imp2003")&&(rs.getString("TRANS_TYPE").equals("DB")))
	  	   {
	  		   v3_excess=v3_excess+miss_amt_excess+sum_interest_excess;
	  	   }
	  	 System.out.println("v1_excess now="+v1_excess);  
	     }
}
catch(Exception e)
{
	 System.out.print("exceptyion in excess"+ e);
}
	rs.close();
	ps.close();
	
	



%>


<tr class="tdH" >
                  <td colspan="7">
                    <div align="center">Current balance:(Rs)
                    </div>
                   </td>
                                  
</tr>
<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Regular:(Rs)</div>
                  </td>
                  <td colspan="4">
                    <div align="right"><%=v1_excess%> </div>
                     <input type="hidden" name="Regular_Rs" id="Regular_Rs" value="<%=v1_excess%>"></input>
                  </td>
</tr>

<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound:(Rs)</div>
                  </td>
                  <td colspan="4">
                    <div align="right"><%=v2_excess%>
                    <input type="hidden" name="Impound_Rs" id="Impound_Rs" value="<%=v2_excess%>"></input>
                    </div>
                  </td>
</tr> 
 
<tr class="table">
                  <td colspan="3">
                    <div align="left">GPF Impound 2003:(Rs)</div>
                  </td>
                  <td colspan="4">
                    <div align="right"><%=v3_excess%>
                    <input type="hidden" name="Impound_2003_Rs" id="Impound_2003_Rs" value="<%=v3_excess%>"></input>
                    </div>
                  </td>
</tr> 
<%
}
catch(Exception e)
{
System.out.println(e);
} %>
<tr class="table">
    <td colspan="7" align="left">
    The GPF details shown here are based on the validated Subscription/Withdrawal/Impound Disbursement details
by the concerened office.
    </td>
    </tr>
<tr class="table">
    <td colspan="3">
                   <center>
	                Select Report Type:
                   </center>
                  </td>
                  <td colspan="4">
                   <center>
	                <select id="cmbReportType" name="cmbReportType">
	                	<option value="PDF">PDF</option>
	                	<option value="HTML">HTML</option>
	                	<option value="EXCEL">EXCEL</option>
	                	
	                </select>
                   </center>
                  </td>
                  
</tr>
<tr class="table">
                  <td colspan="7">
                   <center><input type="submit" name="submit" value="Generate Print"></input></center>
                  </td>
                  
</tr>  
</table>
</form>
</body>
</html>
