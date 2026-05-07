<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="java.text.DecimalFormat"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View GPF Missing CR/DB Interest Details</title>
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<script>
function getHTTPObject() {
	if (typeof XMLHttpRequest != 'undefined') {
	return new XMLHttpRequest();
	}
	try {
	return new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
	try {
	return new ActiveXObject("Microsoft.XMLHTTP");
	} catch (e) {}
	}
	return false;
	}

	var http = getHTTPObject();

	function handleHttpResponse() {

	if (http.readyState == 4) {
		
		alert("Validated Successfully");
		document.getElementById("validate").disabled='true';
	
	}
	}
	function LoadData(){
	
	var jrnl=document.iii.hid.value;
	//alert(jrnl);
	var url = "../../../../../GPF_Missing_interest_Validate?&Command=validate&jrnl="+jrnl;
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
		
	}
		function LoadReport(){
	
	var jrnl=document.iii.hid.value; var rel_year=document.iii.rel_year.value;
	var fin_years=document.getElementById('fin_years').value;
	//alert(fin_years);
	var rtype=document.iii.cmbReportType.value;
	//alert(jrnl);
	var url = "../../../../../GPF_Missing_interest_Validate?&Command=report&jrnl="+jrnl+"&rel_year="+rel_year+"&report= &rtype="+rtype+"&fin_years="+fin_years;
	document.iii.action=url;
	document.iii.method="post";
	document.iii.submit();
		
	}
	function LoadReport1(){
	
	var jrnl=document.iii.hid.value; var rel_year=document.iii.rel_year.value;
	var fin_years=document.getElementById('fin_years').value;
	var rtype=document.iii.cmbReportType.value;
	//alert(rel_year);
	var url = "../../../../../GPF_Missing_interest_Validate?&Command=report&jrnl="+jrnl+"&rel_year="+rel_year+"&report=  &rtype="+rtype+"&fin_years="+fin_years;
	document.iii.action=url;
	document.iii.method="post";
	document.iii.submit();
		
	}

</script>
 
</head>
<body>
<form name="iii" method="post" action="" onload="">
<table cellspacing="2" cellpadding="3" border="1" width="90%" align="center">

 <%
 DecimalFormat twoDForm = new DecimalFormat("#.##");
   String Fin_year="";
    Connection con=null;
    ResultSet rs=null;
    String s="",flag="";
    String mon[]={"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
   
   // System.out.print("ggg");
    String rate[]={"3","2","1","12","11","10","9","8","7","6","5","4","3"};
    PreparedStatement ps=null;
     Statement sts=null;
    int interest=0;
     Connection connection=null;

  ResultSet rs1=null;
  ResultSet rs2=null;
  ResultSet rs3=null;
    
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
  
int gpf_no=0,rel_month=0,rel_year=0,amount=0,count=0,seq=0,int_month=0,serial_no=0,jrnl_id=0,monthcount=0,intmnth=0,intyear=0,dispalymonth=0;
float tot=0.0f;
  String trans_type="",emp_name="",desig="",rest_type="",month="0",lastslipyear="",CATEGORY="";
  
  int jrnl=Integer.parseInt(request.getParameter("jrnl"));
  //System.out.println("journel="+jrnl);
  /* sts=con.createStatement();
  rs2=sts.executeQuery("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED");
  if(rs2.next()){
  lastslipyear=rs2.getString("SLIP_ISSUED_FIN_YEAR");
  }*/
  ps=con.prepareStatement("select * from HRM_GPF_MISSING_CR_DB_CON where HO_JRNL_MST_ID="+jrnl+" order by serial_no");
  rs2=ps.executeQuery();
  boolean checkCR=false;
  while(rs2.next())
  {
	  if(rs2.isFirst())
	  {
		  gpf_no=rs2.getInt("gpf_no");
		  	trans_type=rs2.getString("TRANS_TYPE");
		  	rel_month=rs2.getInt("rel_month");
		 // 	System.out.println("rel month"+rel_month);
		 CATEGORY=rs2.getString("CATEGORY");
		  	rel_year=rs2.getInt("rel_year");
		  	amount=rs2.getInt("amount");
		  	serial_no=rs2.getInt("SERIAL_NO");
		  	jrnl_id=rs2.getInt("HO_JRNL_MST_ID");
		  	intmnth=rs2.getInt("int_calculated_month");
		  	intyear=rs2.getInt("int_calculated_Year");
		  	if(intmnth>0){if(intmnth>=4){
		  	lastslipyear=intyear+"-"+(intyear+1);
		  	if(rel_year==intyear){
		  	dispalymonth=(intmnth+1)-rel_month;
		  	}
		  	else
		  	dispalymonth=(intmnth+1)-4;
		  	}
		  	if(intmnth<4){
		  	lastslipyear=(intyear-1)+"-"+intyear;
		  	if(rel_year==intyear){
		  	dispalymonth=(intmnth+13)-rel_month;
		  	}
		  	else
		  	dispalymonth=(intmnth+1)-4;
		  	}
		  	}
		  
		  	if(trans_type.equalsIgnoreCase("CR"))
		  	{
		  		checkCR=true;
		  	}
	  }
	  else
	  {
  	gpf_no=rs2.getInt("gpf_no");
  	trans_type=rs2.getString("TRANS_TYPE");
  	rel_month=rs2.getInt("rel_month");
  //	System.out.println("rel month"+rel_month);
  	rel_year=rs2.getInt("rel_year");
  	 CATEGORY=rs2.getString("CATEGORY");
  	amount=rs2.getInt("amount");
  	serial_no=rs2.getInt("SERIAL_NO");
  	jrnl_id=rs2.getInt("HO_JRNL_MST_ID");
  	intmnth=rs2.getInt("int_calculated_month");
  	intyear=rs2.getInt("int_calculated_Year");
  	if(intmnth>0){if(intmnth>=4){
		  	lastslipyear=intyear+"-"+(intyear+1);
		  	if(rel_year==intyear){
		  	dispalymonth=(intmnth+1)-rel_month;
		  	}
		  	else
		  	dispalymonth=(intmnth+1)-4;
		  	}
		  	if(intmnth<4){
		  	lastslipyear=(intyear-1)+"-"+intyear;
		  	if(rel_year==intyear){
		  	dispalymonth=(intmnth+13)-rel_month;
		  	}
		  	else
		  	dispalymonth=(intmnth+1)-4;
		  	}
		  	}
  	  
	  }
	// System.out.println("-------------"+checkCR);
	 if(dispalymonth==0)dispalymonth=12;
  ps=con.prepareStatement("select e.EMPLOYEE_NAME,d.designation from HRM_EMP_CURRENT_POSTING c,HRM_MST_DESIGNATIONS d,HRM_MST_EMPLOYEES e where e.employee_id=c.employee_id and c.DESIGNATION_ID=d.DESIGNATION_ID and e.gpf_no="+gpf_no);
  rs3=ps.executeQuery();
  if(rs3.next())
  {
  	emp_name=rs3.getString(1);
  	desig=rs3.getString(2);
  }
  
  %>
  <tr>
  <td colspan="4" class="tdH1"><center>
GPF Missing CR/DB Interest Details for <%=CATEGORY %></center>
  </td>
  </tr>
    <tr class="shade"> 
   <td colspan="1"> GPF_NO</td> <td colspan="1"><%= gpf_no%></td>
      <td colspan="1">HO Journal MST ID</td> <td colspan="1"><%=jrnl_id%></td>
  
   </tr>
    <tr class="shade"> 
    <td colspan="1"> Employee Name</td> <td colspan="1"><%= emp_name%></td>
 <td colspan="1">Transaction Type</td>  <td colspan="1"><%=trans_type %></td>
  
   </tr>
    <tr class="shade"> 
 <td colspan="1"> Designation</td> <td colspan="1"><%= desig%></td>

    <td colspan="1">Missing Amount : (Rs)</td>  <td colspan="1"><%=amount %></td>
   </tr>
    <tr class="shade"> 
 <td colspan="1"> Relating Month</td> <td colspan="1"><%= rel_month%></td>

    <td colspan="1">Relating Year</td>  <td colspan="1"><%=rel_year %></td>
   </tr>
   
  <tr class="tdH1"> 
   <td colspan="1" align="center">Financial Year/ Ac Year& Month</td> 
      <td colspan="1" align="center">Opening Balance (Rs)</td> 
   <td colspan="1" align="center">Interest Rate:(%)</td>
 <td colspan="1" align="center">Interest Amount:(RS)</td>

   </tr>

  <%
  try
  {

	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	 //   System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();

	    ps=con.prepareStatement("select m.INTEREST_VALUE,r.INTEREST_RATE,r.INT_CALCULATION_TYPE,m.FIN_YEAR,m.TOTAL_CR_DB_VALUE,m.PROCESS_FLOW_STATUS_ID,m.SERIAL_NO  from HRM_GPF_MISSING_INTEREST m,HRM_GPF_MST_INT_RATE r where r.FINANCIAL_YEAR=m.FIN_YEAR and m.SERIAL_NO="+serial_no);
	    rs=ps.executeQuery();
             while(rs.next()) 
			 {
            	 interest=interest+rs.getInt("INTEREST_VALUE");
            	 s=rs.getString("FIN_YEAR");
            	 rest_type=rs.getString("INT_CALCULATION_TYPE");
        	
            	 flag=rs.getString("PROCESS_FLOW_STATUS_ID");
            	 serial_no=rs.getInt("SERIAL_NO");
            	 if (rs.isFirst())
            	 {
            		 if(checkCR){
                		 if(rest_type.equals("Annual"))
                		 { seq=0;
                		 %>
                		 
                		 <tr class="table"> 
                		 <%if((rel_month)==1 || (rel_month)==2 )
                		 {%>
                		 <td colspan="1"><%=rs.getString("FIN_YEAR")%><%Fin_year+="'"+rs.getString("FIN_YEAR")+"',";%> =>(<%=mon[rel_month] %><%System.out.println("rel_month>>>>>>>>"+rel_month+">>>><<<<<<"+mon[rel_month-1]); %>-<%=s.substring(5,9)%> to <%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=mon[intmnth-1]%>-<%=intyear %><%}else{%>Mar-<%=s.substring(5,9)%><%}}else{%>Mar-<%=s.substring(5,9)%><%}%>)</td>
                		 <% }else if(rel_month==12){%>
                		  <td colspan="1"><%=rs.getString("FIN_YEAR")%><%Fin_year+="'"+rs.getString("FIN_YEAR")+"',"; %> =>(<%=mon[0] %><%System.out.println("rel_month>>>>>>>>"+rel_month+">>>><<<<<<"+mon[0]); %>-<%=s.substring(5,9)%> to <%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=mon[intmnth-1]%>-<%=intyear %><%}else{%>Mar-<%=s.substring(5,9)%><%}}else{%>Mar-<%=s.substring(5,9)%><%}%>)</td>
                		<%  }else
                		 { %>
     <td colspan="1"><%=rs.getString("FIN_YEAR")%><%Fin_year+="'"+rs.getString("FIN_YEAR")+"',"; %> =>(<%=mon[rel_month] %><%System.out.println("rel_month>>>>>>>>"+rel_month+">>>><<<<<<"+mon[rel_month-1]); %>-<%=s.substring(0,4)%> to <%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=mon[intmnth-1]%>-<%=intyear %><%}else{%>Mar-<%=s.substring(5,9)%><%}}else{%>Mar-<%=s.substring(5,9)%><%}%>)</td>        
     <%} %><td colspan="1" align="right"><%=rs.getString("TOTAL_CR_DB_VALUE") %> </td>    
      <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
     <td colspan="1" align="right">  ((<%=rs.getString("TOTAL_CR_DB_VALUE") %>*<%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=dispalymonth%><%}else{%><%= rate[rel_month]%><%}}else{%><%= rate[rel_month]%><%}//System.out.println("rel_month@@@@@@@22222222>>>>>>>>"+rel_month+">>>><<<<<<"+rate[rel_month]); %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs.getString("INTEREST_VALUE")%></td>
     </tr>

                		 <%
                		 }
                		 else
                		 {
                			 if(seq!=1)
                			 {
                				// System.out.println("SEQUENCE"+seq);
                			 ps=con.prepareStatement("select * from HRM_GPF_Missing_INT_MNTH_WISE where gpf_no="+gpf_no+" and SERIAL_NO="+serial_no+" order by int_year,int_month");
                			  rs1=ps.executeQuery();
                			  while(rs1.next())
                			  {
                				seq=1;
                			  int_month=rs1.getInt("INT_MONTH");%>

               		  <tr class="light"> 
     <td colspan="1"><%=mon[int_month-1]%>-<%=rs1.getInt("INT_YEAR")%><%monthcount=1; %>  </td>        
     <td colspan="1" align="right"><%=rs1.getString("TOTAL_CR_DB_VALUE") %> </td>    
      <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
     <td colspan="1" align="right">  ((<%=rs1.getString("TOTAL_CR_DB_VALUE") %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs1.getString("INTEREST_VALUE")%></td>
     </tr>
     <%
    // System.out.println("ffdfdfdfdf"+rs1.getString("INTEREST_VALUE"));
                 			  tot+=Float.parseFloat(rs1.getString("INTEREST_VALUE"));
                			 if(int_month==3){
                			%>
                				<%tot= Math.round(tot) ;%>
                			 <tr class="table"> 
                			  <td colspan="3" align="right">Total:</td> 
                			   <td align="right"><%=Math.round(tot) %> </td> 
                			 </tr>
                			 <%tot=0;} %>
                			 <% 
                			  }
                			  seq=1;
                		 
                		 }
                		 s="";
                	 }
                		 }
                		 else
                		 {
                			 

                    		 if(rest_type.equals("Annual"))
                    		 { seq=0;
                    		 %>
                    		 
                    		 <tr class="table"> 
                    		
         <td colspan="1"><%=rs.getString("FIN_YEAR")%><%Fin_year+="'"+rs.getString("FIN_YEAR")+"',"; %> =>(<%=mon[rel_month-1] %><%//System.out.println("rel_month>>>>>>>>"+rel_month+">>>><<<<<<"+mon[rel_month-1]); %>-<%=s.substring(0,4)%> to <%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=mon[intmnth-1]%>-<%=intyear %><%}else{%>Mar-<%=s.substring(5,9)%><%}}else{%>Mar-<%=s.substring(5,9)%><%}%>)</td>        
         <td colspan="1" align="right"><%=rs.getString("TOTAL_CR_DB_VALUE") %> </td>    
          <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
         <td colspan="1" align="right">  ((<%=rs.getString("TOTAL_CR_DB_VALUE") %>*<%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=dispalymonth%><%}else{%><%= rate[rel_month-1]%><%}}else{%><%= rate[rel_month-1]%><%}//System.out.println("rel_month@@@@@@@22222222>>>>>>>>"+rel_month+">>>><<<<<<"+rate[rel_month]); %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs.getString("INTEREST_VALUE")%></td>
         </tr>

                    		 <%
                    		 }
                    		 else
                    		 {
                    			 if(seq!=1)
                    			 {
                    			//	 System.out.println("SEQUENCE"+seq);
                    			 ps=con.prepareStatement("select * from HRM_GPF_Missing_INT_MNTH_WISE where gpf_no="+gpf_no+" and SERIAL_NO="+serial_no+" order by int_year,int_month");
                    			  rs1=ps.executeQuery();
                    			  while(rs1.next())
                    			  {
                    				seq=1;
                    			  int_month=rs1.getInt("INT_MONTH");%>

                   		  <tr class="light"> 
         <td colspan="1"><%=mon[int_month-1]%>-<%=rs1.getInt("INT_YEAR")%><%monthcount=1; %>  </td>        
         <td colspan="1" align="right"><%=rs1.getString("TOTAL_CR_DB_VALUE") %> </td>    
          <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
         <td colspan="1" align="right">  ((<%=rs1.getString("TOTAL_CR_DB_VALUE") %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs1.getString("INTEREST_VALUE")%></td>
         </tr>
         <%
       //  System.out.println("ffdfdfdfdf"+rs1.getString("INTEREST_VALUE"));
                     			  tot+=Float.parseFloat(rs1.getString("INTEREST_VALUE"));
                    			 if(int_month==3){
                    			%>
                    				<%tot= Math.round(tot) ;%>
                    			 <tr class="table"> 
                    			  <td colspan="3" align="right">Total:</td> 
                    			   <td align="right"><%=Math.round(tot) %> </td> 
                    			 </tr>
                    			 <%tot=0;} %>
                    			 <% 
                    			  }
                    			  seq=1;
                    		 
                    		 }
                    		 s="";
                    	 }
                    		 
                			 
                			 
                			 
                		 }
                	 }
            	
            	 else
            	 {
            		 String intfin="";
            		 int dispMonth=0,relmonth=0;
            		 if(intyear==rel_year)
            		 {
            			 relmonth=rel_month;
            		 }
            		 else
            		 {
            			 relmonth=4; 
            		 }
            		 if(intmnth>4)
            		 {
            			 intfin=intyear+"-"+(intyear+1);
            			 dispMonth=intmnth+1-relmonth;
            		 }
            		 else if(intmnth<4)
            		 {
            			 intfin=(intyear-1)+"-"+intyear; 
            			 dispMonth=intmnth+12-(relmonth-1); 
            		 }
            		
            		 else
            		 {
            			 intfin=(intyear-1)+"-"+intyear; 
            			 dispMonth=intmnth+1-relmonth;
            		 }
            		 s=rs.getString("FIN_YEAR");
            		if(s.equalsIgnoreCase(intfin))
            		{

               		
               		 rest_type=rs.getString("INT_CALCULATION_TYPE");
               		 flag=rs.getString("PROCESS_FLOW_STATUS_ID");
               		 if(rest_type.equals("Annual"))
               		 { seq=0;
               		
               		 %>
               		 
               		  <tr class="table"> 
    <td colspan="1"><%=rs.getString("FIN_YEAR")%><%if(monthcount==0)Fin_year+="'"+rs.getString("FIN_YEAR")+"',"; %> =>(Apr-<%=s.substring(0,4)%> to <%=mon[intmnth-1] %>-<%=intyear%>) </td>        
    <td colspan="1" align="right"><%=rs.getInt("TOTAL_CR_DB_VALUE") %> </td>    
     <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
    <td colspan="1" align="right">  ((<%=rs.getInt("TOTAL_CR_DB_VALUE") %>*<%=(dispMonth) %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs.getString("INTEREST_VALUE")%></td>
    </tr>
               		 <%
               		 }
               		 else
               		 {
               			 if(seq!=1)
               			 {
               			//	 System.out.println("SEQUENCE"+seq);
               			 ps=con.prepareStatement("select * from HRM_GPF_MISSING_INT_MNTH_WISE where gpf_no="+gpf_no+" and SERIAL_NO="+serial_no+" order by int_year,int_month");
               			  rs1=ps.executeQuery();
               			  while(rs1.next())
               			  {
               				seq=1;
               			  int_month=rs1.getInt("INT_MONTH");
               			  %>
    <tr class="light"> 
    <td colspan="1"><%=mon[int_month-1]%>-<%=rs1.getInt("INT_YEAR")%><%monthcount=1; %>  </td>        
    <td colspan="1" align="right"><%=rs1.getString("TOTAL_CR_DB_VALUE") %> </td>    
     <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
    <td colspan="1" align="right">  ((<%=rs1.getFloat("TOTAL_CR_DB_VALUE") %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs1.getString("INTEREST_VALUE")%></td>
    </tr>
     <%
                			  tot+=Float.parseFloat(rs1.getString("INTEREST_VALUE"));
               			 if(int_month==3){
               			%>
               			<%tot= Math.round(tot) ;%>
               			 <tr class="table"> 
               			  <td colspan="3" align="right">Total:</td> 
               			   <td align="right"><%=Math.round(tot) %>  </td> 
               			 </tr>
               			 <%tot=0;} %>
               			 <% 
               			  }
               			  seq=1;
               		 
               		 }
               		 s="";
               	 }
                         
                
            			
            			
            			
            		}
            		else
            		{

               		 s=rs.getString("FIN_YEAR");
               		 rest_type=rs.getString("INT_CALCULATION_TYPE");
               		 flag=rs.getString("PROCESS_FLOW_STATUS_ID");
               		 if(rest_type.equals("Annual"))
               		 { seq=0;
               		
               		 %>
               		 
               		  <tr class="table"> 
    <td colspan="1"><%=rs.getString("FIN_YEAR")%><%if(monthcount==0)Fin_year+="'"+rs.getString("FIN_YEAR")+"',"; %> =>aa(Apr-<%=s.substring(0,4)%> to <%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=mon[intmnth-1]%>-<%=intyear %><%}else{%>Mar-<%=s.substring(5,9)%><%}}else{%>Mar-<%=s.substring(5,9)%><%}%>) </td>        
    <td colspan="1" align="right"><%=rs.getInt("TOTAL_CR_DB_VALUE") %> </td>    
     <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
    <td colspan="1" align="right">  ((<%=rs.getInt("TOTAL_CR_DB_VALUE") %>*<%if(lastslipyear.equals(rs.getString("FIN_YEAR"))){ if(intmnth!=0){%><%=dispalymonth%><%}else{ %>12<%}}else{%>12<%}%>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs.getString("INTEREST_VALUE")%></td>
    </tr>
               		 <%
               		 }
               		 else
               		 {
               			 if(seq!=1)
               			 {
               				// System.out.println("SEQUENCE"+seq);
               			 ps=con.prepareStatement("select * from HRM_GPF_MISSING_INT_MNTH_WISE where gpf_no="+gpf_no+" and SERIAL_NO="+serial_no+" order by int_year,int_month");
               			  rs1=ps.executeQuery();
               			  while(rs1.next())
               			  {
               				seq=1;
               			  int_month=rs1.getInt("INT_MONTH");
               			  %>
    <tr class="light"> 
    <td colspan="1"><%=mon[int_month-1]%>-<%=rs1.getInt("INT_YEAR")%><%monthcount=1; %>  </td>        
    <td colspan="1" align="right"><%=rs1.getString("TOTAL_CR_DB_VALUE") %> </td>    
     <td colspan="1" align="right">    <%=rs.getFloat("INTEREST_RATE") %>        (<%=rs.getString("INT_CALCULATION_TYPE") %>) </td>  
    <td colspan="1" align="right">  ((<%=rs1.getFloat("TOTAL_CR_DB_VALUE") %>)*(<%=rs.getFloat("INTEREST_RATE") %>/1200))=<%=rs1.getString("INTEREST_VALUE")%></td>
    </tr>
     <%
                			  tot+=Float.parseFloat(rs1.getString("INTEREST_VALUE"));
               			 if(int_month==3){
               			%>
               			<%tot= Math.round(tot) ;%>
               			 <tr class="table"> 
               			  <td colspan="3" align="right">Total:</td> 
               			   <td align="right"><%=Math.round(tot) %>  </td> 
               			 </tr>
               			 <%tot=0;} %>
               			 <% 
               			  }
               			  seq=1;
               		 
               		 }
               		 s="";
               	 }
                         
                
            			
            		}
            		 
            		 
            	 }
  
  }
             rs.close();
             ps.close();
  }
  catch(Exception e)
  {
    e.printStackTrace();
  }
  
  %>
  
  <tr class="green"> 
<td colspan="3" align="right">Total Missing Interest(Rs) :</td> <td colspan="2" align="right"> <%=interest %></td>
</tr>
 <%
 interest=0;
  }
 if(flag.equals("FR"))
     {
    	 %>
    	  <tr class="table">
   <td colspan="2" align="left">Report&nbsp;Type <input type="hidden" id="fin_years" name="fin_years" value="<%=Fin_year %>"></input> 
   </td>
   <td colspan="2">
   <select name="cmbReportType">
   <option value="PDF" selected="selected">PDF</option>
   <option value="EXCEL">EXCEL</option>
   <option value="HTML">HTML</option>
   </select></td>
   </tr>
    	   <tr class="tdH"> 
   <td colspan="2" align="center">  <input type="button" name="report" id="report" onclick="LoadReport1()" value="Generate Print"/>
   <input type="hidden" name="hid" value="<%=jrnl%>"></input> 
   <input type="hidden" name="hcheckCR" value="<%=checkCR%>"></input> 
   <input type="hidden" name="rel_year" value="<%=rel_year%>"></input> </td> 
   <td colspan="2" align="center"> <input type="button" name="exit" id="exit" value="Exit" onclick="javascript:self.close();"></input>    </td>     </tr>
    	 <%
     }
     else
     {
    	 %>
    	     	  <tr class="table">
   <td colspan="2" align="left">Report&nbsp;Type  <input type="hidden" id="fin_years" name="fin_years" value="<%=Fin_year %>"></input>
   </td>
   <td colspan="2">
   <select name="cmbReportType">
   <option value="PDF" selected="selected">PDF</option>
   <option value="EXCEL">EXCEL</option>
   <option value="HTML">HTML</option>
   </select></td>
   </tr>
    	      <tr class="tdH"> 
   <td colspan="2" align="center">  <input type="button" name="report1" id="report1" onclick="LoadReport()" value="Generate Print"/>
    <input type="hidden" name="hid" value="<%=jrnl%>"></input>
    <input type="hidden" name="hcheckCR" value="<%=checkCR%>"></input> 
    <input type="hidden" name="rel_year" value="<%=rel_year%>"></input> </td> 
    <td colspan="2" align="center"> <input type="button" name="exit" id="exit" value="Exit" onclick="javascript:self.close();"></input>    </td>     
    </tr>
    	 <%  	 
    	 
     }

     %>
 </table>
  </form>
</body>
</html>
