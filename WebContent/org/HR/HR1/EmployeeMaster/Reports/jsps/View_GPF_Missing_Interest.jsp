<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View GPF Missing CR/DB Interest Details</title>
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

function report1()
{
	document.iii.action="../../../../../GPF_Missing_Interest?command=report1";
	document.iii.submit();
	
	
}

function report2()
{
	 var elmnt=document.iii.elements;

	 var count=0;


	 for(var i=0;i<elmnt.length;i++)
	 {

	        if(elmnt[i].type=="radio" && elmnt[i].name=="inter")
	        {
	                count++;        
	        }
	 }
	
		var flag=0;
		
			
		
		for(var i=0;i<count;i++)
		{
	
	
	if(document.iii.inter[i].checked)
	{
		flag=1;
		var serial=document.iii.inter[i].value;
		
	document.iii.action="../../../../../GPF_Missing_Interest?command=report2&serial_no="+serial;
	document.iii.submit();
	}
	
	
}
if(flag==0)
{
		alert("Choose any one");
}
}

function recalculate()
{
	 var elmnt=document.iii.elements;

	 var count=0;


	 for(var i=0;i<elmnt.length;i++)
	 {

	        if(elmnt[i].type=="radio" && elmnt[i].name=="inter")
	        {
	                count++;        
	        }
	 }
	
		var flag=0;
		
			
		
		for(var i=0;i<count;i++)
		{
	
	
	if(document.iii.inter[i].checked)
	{
		flag=1;
		var serial=document.iii.inter[i].value;
		//alert(serial);
		var url = "../../../../../GPF_Missing_Interest?command=recalculate&serial_no="+serial;
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
	
	}
}
if(flag==0)
{
		alert("Choose any one");
}
}

function handleHttpResponse() {

	if (http.readyState == 4) {
		
		alert("Recalculated Successfully");
		
	
	}
}
 function LoadData(){

	 var elmnt=document.iii.elements;

	 var count=0;


	 for(var i=0;i<elmnt.length;i++)
	 {

	        if(elmnt[i].type=="radio" && elmnt[i].name=="inter")
	        {
	                count++;        
	        }
	 }
	
		var flag=0;
		
			
		
		for(var i=0;i<count;i++)
		{
			
			
			if(document.iii.inter[i].checked)
			{
				flag=1;
				var serial=document.iii.inter[i].value;
				//alert(serial);
				window.open("View_Missing_Interest_Balance.jsp?jrnl="+serial);
			}
			
		}
		if(flag==0)
		{
				alert("Choose any one");
		}
		
	
		}

	
	

 
 </script>
</head>
<body>
<form name="iii" method="post" action="">
 <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;
int count=0,var=1,counter=0;
  ResultSet rs1=null;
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

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
  <th colspan="10" class="tdH">
View GPF Missing CR/DB Interest Details
  </th>
  </tr>
  <tr class="tdB"> 
    <td>Select</td> 
      <td>HO JRNL MST ID</td>

  <td>GPF NO</td> 
   <td>Relative Month</td> 
   <td>Relative Year</td> 
   <td>Transaction Type</td> 
      <td>Category</td> 
  <td>Amount</td>
  <td>Serial No</td> 
    <td>Validate Status</td>
   </tr>

  <%
  try
  {
	
	  	
	    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	    ps=con.prepareStatement("select a.SERIAL_NO,a.GPF_NO,a.REL_MONTH,a.REL_YEAR,AMOUNT,a.TRANS_TYPE,a.INTEREST_CALCULATED_STATUS,a.HO_JRNL_MST_ID,a.CATEGORY,decode(b.PROCESS_FLOW_STATUS_ID,'FR','YES','NO') as status from (select * from HRM_GPF_MISSING_CR_DB_CON where interest_calculated_status='Y')a  left outer join (select distinct SERIAL_NO,PROCESS_FLOW_STATUS_ID from HRM_GPF_MISSING_INTEREST)b on a.SERIAL_NO=b.SERIAL_NO order by SERIAL_NO" );
	    rs=ps.executeQuery();
             while(rs.next()) 
             {
            	 System.out.println("inside the loop------------");
            	 ps=con.prepareStatement("select count(*) from HRM_GPF_MISSING_CR_DB_CON where HO_JRNL_MST_ID="+rs.getString("HO_JRNL_MST_ID"));
         	    rs1=ps.executeQuery();
                      if(rs1.next()) 
                      {
                    	  count=rs1.getInt(1);
                      }
                      
                      
            	 counter++;
            	 if(var!=count)
            	 {
            		 System.out.println("jrnl id="+rs.getString("HO_JRNL_MST_ID"));
              %>
 <tr class="table"> 
  <td rowspan="<%=count %>"><input type="radio" name="inter" id="inter" value="<%=rs.getString("HO_JRNL_MST_ID") %>"/> </td>  
  <td><%=rs.getString("HO_JRNL_MST_ID") %> </td>    
         
 <td><%=rs.getInt("gpf_no")%> </td>            
  <td><%=rs.getInt("rel_month") %> </td>
 <td><%=rs.getInt("rel_year") %></form> </td>
  <td><%=rs.getString("TRANS_TYPE") %> </td>
    <td><%=rs.getString("CATEGORY") %> </td>
  <td><%=rs.getInt("amount") %> </td>
    <td><%=rs.getInt("serial_no")%> </td>   
      <td><%=rs.getString("status") %> </td>
 </tr>
              
              
              <%
              var=count;
            	 }
            	 else
            	 {
            		 %>
            		 <tr class="table"> 
            	    <td><%=rs.getString("HO_JRNL_MST_ID") %> </td>
            		          
            		 <td><%=rs.getInt("gpf_no")%> </td>            
            		  <td><%=rs.getInt("rel_month") %> </td>
            		 <td><%=rs.getInt("rel_year") %></form> </td>
            		  <td><%=rs.getString("TRANS_TYPE") %> </td>
            		    <td><%=rs.getString("CATEGORY") %> </td>
            		  <td><%=rs.getInt("amount") %> </td>
            		    <td><%=rs.getInt("serial_no")%> </td>  
            		      <td><%=rs.getString("status") %> </td>
            		 </tr>
            		              
            		      
            		              <% 
            		              
            	 }
            	 if(counter==count)
            	 {
            		 counter=0;
            		 var=1;
            	 }
             
             }
        rs.close();
        ps.close();
        System.out.println("completed------------");
  }
  catch(Exception e)
  {
    e.printStackTrace();
  }
  
  %>
  <tr class="tdH"><td colspan="3"><center><input type="button" id="interest" value="View GPF Missing Interest" onclick="LoadData()"/></center></td>
  <td colspan="3"><center><input type="button" id="seperate" value="Working Sheet For Selected Record" onclick="report2()"/></center></td>
  <td colspan="2"><center><input type="button" id="report" value="Working Sheet For All" onclick="report1()"/></center></td>
   <td colspan="2"><center><input type="button" id="report" value="Recalculate Missing Interest" onclick="recalculate()"/></center></td>
  </tr>
  
    </table>
    </form>
</body>

</html>