<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
 
  <script type="text/javascript">
  function Minimize() 
{
window.resizeTo(0,0);
window.screenX = screen.width;
window.screenY = screen.height;
opener.window.focus();
}

function openwind(val)
{
Minimize();
var year=document.getElementById("year").value;
var month=document.getElementById("month").value;
opener.putValue(year,month);
            //opener.focus();
            return true;
}
  </script>
  
  
  
  <script type="text/javascript">
  function check(){
  
  var year=document.getElementById("year").value;
  year=year.trim();
  if((year=="2017") || (year=="2018"))
  {
     getmonth();
  }
  else{
   alert("Invalid Year");
     document.getElementById("year").value="";
     return false;
     }
  
  
  }
  function getmonth(){
  
  
	
	var sales_year=document.getElementById("year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	sales_year=parseInt(sales_year);
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=parseInt(month)+1;
    year=parseInt(year);
    var sales_year=document.getElementById("year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("month");
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
        sales_month.removeChild(child[c]);
    }
    if(sales_year>year)
    {
    	alert("year is should be "+year+" or less than "+year);
    }
    else
    {
    if(sales_year!=year){
    	       month=11;
    	    
    }
       
//    alert(year);
//    alert(month);

   
   if(sales_year=="2017"){
   for(i=month;i>=9;i--)
	    {
	       alert()
	        var opt =document.createElement("option"); 
	        var text=document.createTextNode(monthNames[i]);
	        
	        opt.setAttribute("value",i+1);
	        opt.appendChild(text);
	        sales_month.appendChild(opt);
	       
	    }
   }
   else if(sales_year=="2018"){
    for(i=0;i<4;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }
   
   
   /*if(year==sales_year)
   {
	   month=month-1;
	   for(i=month;i>=0;i--)
	    {
	        var opt =document.createElement("option"); 
	        var text=document.createTextNode(monthNames[i]);
	        
	        opt.setAttribute("value",i+1);
	        opt.appendChild(text);
	        sales_month.appendChild(opt);
	       
	    }
   }
   else
   {
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }*/
    }
    document.getElementById("month").selectedIndex=0;
   
  
  }
  
  </script>
  
  
  
</head>

<body onload="getmonth()">
<form name="hrm_pay_arrear_more_period_7th">
<%
Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;
System.out.println("Current month & Year: "+month + " "+year ); %>
<table border=1 width="80%" align="center">
<tr class="tdH" ><td align="center" colspan="2">Period Details</td></tr>
<tr><td width="30%">Salary year  and month</td><td width="70%"><input type="text" size="5" id="year" name="year" value=<%=year %> onblur="check()" ></input>
<select  id="month" name="month">

</select></td> </tr>
<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Submit" onclick="openwind('0')"/>
<input type="button" value="Close Window" onclick="self.close()"/>
</td></tr>
</table>
</form>
</body>
</html>