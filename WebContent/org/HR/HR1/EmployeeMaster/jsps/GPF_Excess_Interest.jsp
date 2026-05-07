<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>GPF Excess Interest</title>
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
 	<script>
 
 	var http = getHTTPObject();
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

 function viewinterest()
 {
 window.open("../../../../../org/HR/HR1/EmployeeMaster/jsps/View_GPF_Excess_Interest.jsp");
 }
 function LoadData(){


		
	var url = "../../../../../GPF_Excess_Interest?command=calculate";
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
		}

	
	
		function handleHttpResponse() {

	if (http.readyState == 4) {
		
		alert("GPF Excess Interest Calculation completed");
		document.getElementById("interest").disabled='true';
		document.getElementById("Viewinterestbutt").disabled='false';
		//window.location.reload(true);
	}
	}

 
 </script>
</head>
<body>
<form name="" method="post" action="">
 <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    int var=0;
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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  %>
  <br/><br/>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr>
  <th colspan="8" class="tdH">
GPF Excess CR/DB Details
  </th>
  </tr>
  <tr class="tdB"> 
  <td>Serial No</td> 
  <td>GPF NO</td> 
   <td>Relative Month</td> 
   <td>Relative Year</td> 
   <td>Transaction Type</td> 
      <td>Category</td> 
  <td>Amount</td>
  <td>Head Office Journel Master Id</td>
   </tr>

  <%
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	    ps=con.prepareStatement("select * from HRM_GPF_Excess_CR_DB_CON where interest_calculated_status='N'" );
	    rs=ps.executeQuery();
             while(rs.next()) 
             {
            	 System.out.println("inside the loop------------");
            	 var=1;
              %>
 <tr class="table"> 
 <td><%=rs.getInt("serial_no")%> </td>            
 <td><%=rs.getInt("gpf_no")%> </td>            
  <td><%=rs.getInt("rel_month") %> </td>
 <td><%=rs.getInt("rel_year") %> </td>
  <td><%=rs.getString("TRANS_TYPE") %> </td>
    <td><%=rs.getString("CATEGORY") %> </td>
  <td><%=rs.getInt("amount") %> </td>
   <td><%=rs.getString("HO_JRNL_MST_ID") %> </td>
 </tr>
              
              
              <%
              
             
             }
       
        rs.close();
        ps.close();
        System.out.println("completed------------");
  }
  catch(Exception e)
  {
    e.printStackTrace();
  }
  if(var==0)
  {
	  %>
	  	<tr class="table"> 
  	 <td colspan="8" align="center"> There is no Excess CR/DB </td></tr>
  	 <%    
  }
  else
  {
	  %>
	   <tr class="tdH"><td colspan="8" ><center><input type="submit" id="interest" value="Calculate Excess Interest" onclick="LoadData()"/></center></td></tr>
	  <%
  }
  
  %>
  <tr class="tdH"><td colspan="8" align="center"><input type="submit" id="Viewinterestbutt" name="Viewinterestbutt" value="View Excess Interest" onclick="viewinterest()" /></td></tr>
  
    </table>
   </form>
</body>

</html>