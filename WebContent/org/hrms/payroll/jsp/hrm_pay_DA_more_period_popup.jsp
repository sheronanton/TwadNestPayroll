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

var year=document.getElementById("year").value;
var month=document.getElementById("month").value;
var toyear=document.getElementById("toyear").value;
var tomonth=document.getElementById("tomonth").value;
if(document.getElementById("month").selectedIndex==0)
{
	alert("Select From Month");
	}
else if(document.getElementById("tomonth").selectedIndex==0)
{
	alert("Select To Month ");
	}
else
{
Minimize();
opener.putValue(year,month,toyear,tomonth);
            //opener.focus();
            return true;
            }
}
  </script>
</head>
<body>
<%
String [] montharray={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
System.out.println(montharray);
Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;
System.out.println("Current month & Year: "+month + " "+year ); 
int fyear=0,fmonth=0,tmonth=0;
try
{
fyear=Integer.parseInt(request.getParameter("SALYEAR"));
fmonth=Integer.parseInt(request.getParameter("DA_ARREAR_FROM_MONTH"));
tmonth=Integer.parseInt(request.getParameter("DA_ARREAR_TO_MONTH"));

}
catch(Exception e)
{
System.out.println(e);
}

%>
<table border=1 width="80%" align="center">
<tr class="tdH" ><td align="center" colspan="2">Period Details</td></tr>
<tr><td width="30%">From year  and month</td><td width="70%"><input type="text" size="5" id="year" name="year" value="<%=fyear %>" readonly="readonly" ></input>
<select  id="month" name="month">
<option value="0">-select Month--</option>
<%
for(int j=fmonth;j<=tmonth;j++)
{
out.println("<option value="+j+">"+montharray[j-1]+"</option>");
}

 %>


</select></td> </tr>
<tr><td width="30%">TO year  and month</td><td width="70%"><input type="text" size="5" id="toyear" name="toyear" value="<%=fyear %>" readonly="readonly" ></input>
<select  id="tomonth" name="tomonth">
<option value="0">-select Month--</option>
<%
for(int j=fmonth;j<=tmonth;j++)
{
out.println("<option value="+j+">"+montharray[j-1]+"</option>");
}

 %>

</select></td> </tr>

<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Submit" onclick="openwind('0')"/>
<input type="button" value="Close Window" onclick="self.close()"/>
</td></tr>
</table>
</body>
</html>