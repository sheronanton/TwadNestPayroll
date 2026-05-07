<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">


<link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    
    <script type="text/javascript"	src="../script/com_payroll_script.js"></script>
<title>Cut off Date Entry</title>
</head>
<body>
<table width="90%" border="1" align="center">

<tr class="tdH"><td colspan="2" align="center">Last Surrender Cutoff Date Entry</td></tr>
<tr><td width="50%">Employee Id</td><td width="50%"><input type="text" size="4" name="emp_id" id="emp_id" /></td></tr>
<tr><td>Employee Name</td><td><input type="text" size="30" name="emp_name" id="emp_name" /></td></tr>
<tr><td>Employee Designation</td><td><input type="text" size="30" name="emp_desig" id="emp_desig" /></td></tr>
<tr><td>Last Surrender Date</td><td><input type="text" size="10" name="sur_date" id="sur_date" /></td></tr>
<tr><td>Remarks</td><td><textarea cols="20" rows="2" name="remarks" id="remarks" ></textarea></td></tr>

<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Submit" name="cmdSub" id="cmdSub" >
<input type="button" value="Reload" name="cmdReload" id="cmdReload" onclick="location.reload(true)" >
<input type="button" value="Exit" name="cmdexit" id="cmdexit" onclick="self.close();">
</td></tr>  
</table>
</body>
</html>