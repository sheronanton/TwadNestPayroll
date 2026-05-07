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
</head>
<body>
<%
Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;
System.out.println("Current month & Year: "+month + " "+year ); %>
<table border=1 width="80%" align="center">
<tr class="tdH" ><td align="center" colspan="2">Period Details</td></tr>
<tr><td width="30%">Salary year  and month</td><td width="70%"><input type="text" size="5" id="year" name="year" value=<%=year %> ></input>
<select  id="month" name="month">
<option value="0">-select Month--</option>
<option value="1">JAN</option>
<option value="2">FEB</option>
<option value="3">MAR</option>
<option value="4">APR</option>
<option value="5">MAY</option>
<option value="6">JUN</option>
<option value="7">JUL</option>
<option value="8">AUG</option>
<option value="9">SEP</option>
<option value="10">OCT</option>
<option value="11">NOV</option>
<option value="12">DEC</option>

</select></td> </tr>
<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Submit" onclick="openwind('0')"/>
<input type="button" value="Close Window" onclick="self.close()"/>
</td></tr>
</table>
</body>
</html>