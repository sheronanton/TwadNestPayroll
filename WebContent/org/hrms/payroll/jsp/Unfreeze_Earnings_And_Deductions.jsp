<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"></link>
<script type="text/javascript" src="../script/Unfreeze_Earnings_And_Deductions_New.js"></script>
</head>
<body onload="loadMonth()">
<%
Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR); %>
<form name="test" action="" method="post">
<table border="1" cellpadding="2" cellspacing="3" width="90%" align="center">
<tr><th class="tdH" colspan=2>OFFICE DETAILS</th></tr>
<tr><td class="table">OFFICE ID</td><td class="table"><input type="text" name="office_id" id="office_id" onblur=" off_details()"></input>
<img src="../../../../images/c-lovi.gif" onclick="jobpopup()" alt="" id="off_img" name="off_img"/><input type="hidden" name="dept_id" id="dept_id"/></td></tr>
<tr><td class="table">OFFICE NAME</td><td class="table"><input type="text" name="office_name" id="office_name" readonly="readonly" class="disab"></input></td></tr>
<tr><th colspan="2"  class="tdH">Accounting Unit Details</th></tr>
<tr><td class="table">Accounting unit Id</td><td class="table"><select name="accid" id="accid"  style="width:300px"></select></td></tr>
<tr><td class="table">Accounting For Office Id</td><td class="table"><select name="accofid" id="accofid" onchange="" style="width:300px"></select></td></tr>
<tr><th class="tdH" colspan=2>PAYBILL DETAILS</th></tr>
<tr><td class="table">PAY PROCESS YEAR AND MONTH</td><td class="table"><input type="text" name="year" id="year" value="<%=Curr_Year %>" size="2" onchange="loadMonth()"><select name="month" id="month" onchange="fetchPid();clr()"  style="width:100px"></select></td></tr>
<tr><td class="table">PAYBILL GROUP ID</td><td class="table"><select name="paybill_group_id" id="paybill_group_id"  onchange="fetchPid()"  style="width:300px">
</select></td></tr>
<tr><td class="table">PAYBILL PROCESS ID</td><td class="table"><select name="paybill_process_id" id="paybill_process_id"  style="width:250px"></select></td></tr>
<tr><td class="table">UNFREEZED RECORD FOR</td><td class="table"><input type="radio" name="unfreeze" id="div" onclick="hide()"></input>DIVISION<input type="radio" name="unfreeze" id="emp" onclick="show()"></input>EMPLOYEE</td></tr>
<tbody id="rowhidding">
<tr><td class="tdH" colspan=2>EMPLOYEE DETAILS</td></tr>
<tr><td class="table">EMPLOYEE IDD</td><td class="table"><input type="text" name="employee_id" id="employee_id" onblur="empdetails()"></input></td></tr>
<tr><td class="table">EMPLOYEE NAME</td><td class="table"><input type="text" name="employee_name" id="employee_name" readonly="readonly" class="disab"></input></td></tr>
<tr><td class="table">DESIGNATION</td><td class="table"><input type="text" name="design" id="design" readonly="readonly" class="disab"></input></td></tr>
</tbody>
<tr><td colspan="2" class="tdH" align="center"><input type="button" value="UNFREEZE" onclick="unfree()"></input><input type="button" value="CLEAR" onclick="location.reload(true)"></input><input type="button" value="EXIT" onclick="self.close()"></input></td></tr>
</table>
</form>
</body>
</html>