<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>EMPLOYEE SLS DETAILS</title>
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
opener.putValue(val);
            //opener.focus();
            return true;
}
  </script>
</head>
<body>
<%

String empid=request.getParameter("emp_id");
String employeename=request.getParameter("employeename");
String employeedesign=request.getParameter("employeedesign");
String lastAvailDate=request.getParameter("lastAvailDate");
String AppliedDate=request.getParameter("AppliedDate");
String SLSDate=request.getParameter("SLSDate");
String nodays=request.getParameter("nodays");
String basicfull=request.getParameter("basicfull");
String dafull=request.getParameter("dafull");
String hrafull=request.getParameter("hrafull");
String ccafull=request.getParameter("ccafull");
String totperfull=request.getParameter("totperfull");
String nodaysfull=request.getParameter("nodaysfull");
String totalfull=request.getParameter("totalfull");
String basichalf=request.getParameter("basichalf");
String dahalf=request.getParameter("dahalf");
String hrahalf=request.getParameter("hrahalf");
String ccahalf=request.getParameter("ccahalf");
String totperhalf=request.getParameter("totperhalf");
String nodayshalf=request.getParameter("nodayshalf");
String totalhalf=request.getParameter("totalhalf");
String SLSAMT=request.getParameter("SLSAMT");
String paybandname=request.getParameter("paybandname");
String gradepayname=request.getParameter("gradepayname");
String i=request.getParameter("value");

String hillfull=request.getParameter("hillfull");
String hillhalf=request.getParameter("hillhalf");

 %>
<table width="90%" align="center" border="1">
<tr class="tdH"><td colspan="4" align="center">Employee SLS Details</td></tr>
<tr class="tdH"><td colspan="4" align="left">Employee  Details</td></tr>
<tr ><td align="left"><font color="Green">Employee ID and Name</font></td><td align="left"><font color="Blue"><%= empid +" - " + employeename %></font></td>
<td align="left"><font color="Green">Employee Designation</font></td><td align="left"><font color="Blue"><%=employeedesign %></font></td></tr>

<tr ><td align="left"><font color="Green">Last Availed Date</font></td><td align="left"><font color="Blue"><%= lastAvailDate %></font></td>
<td align="left"><font color="Green">Applied Date</font></td><td align="left"><font color="Blue"><%=AppliedDate %></font></td></tr>

<tr ><td align="left"><font color="Green">Surrender Sanction Date</font></td><td align="left"><font color="Blue"><%= SLSDate %></font></td>
<td align="left"><font color="Green">No.of Days Encashment</font></td><td align="left"><font color="Blue"><%=nodays %></font></td></tr>

<tr ><td align="left"><font color="Green">Pay Band</font></td><td align="left"><font color="Blue"><%= paybandname %></font></td>
<td align="left"><font color="Green">Grad Pay</font></td><td align="left"><font color="Blue"><%=gradepayname %></font></td></tr>
<tr class="tdH"><td colspan="4" align="left">Pay  Details</td></tr>
<tr><td colspan="4" align="center">
<table width="100%" align="center" border="1">
 <tr class="tdH">
       <td width="12%" align="center">Pay Details</td>
       <td width="11%" align="center">Basic Pay</td>
       <td width="11%" align="center">DA</td>
       <td width="11%" align="center">HRA</td>
       <td width="11%" align="center">CCA</td>
       <td width="11%" align="center">HILL.ALW</td>
       <td width="12%" align="center">Total Per Month</td>
       <td width="11%" align="center">No.of Days</td>
       <td width="11%" align="center">Total</td>
       </tr>
       <tr>
       <td  align="center"><font color="#800080"> Full Pay</font></td>
       <td  align="center"><font color="Blue"><%=basicfull %></font></td>
       <td  align="center"><font color="Blue"><%=dafull %></font></td>
       <td  align="center"><font color="Blue"><%=hrafull %></font></td>
       <td  align="center"><font color="Blue"><%=ccafull %></font></td>
       <td  align="center"><font color="Blue"><%=hillfull %></font></td>
       <td  align="center"><font color="Blue"><%=totperfull %></font></td>
       <td  align="center"><font color="Blue"><%=nodaysfull %></font></td>
       <td  align="center"><font color="Blue"><%=totalfull %></font></td>
       </tr>
       <tr>
       <td  align="center"><font color="#800080"> SLS Pay (50%)</font></td>
       <td  align="center"><font color="Blue"><%=basichalf %></font></td>
       <td  align="center"><font color="Blue"><%=dahalf %></font></td>
       <td  align="center"><font color="Blue"><%=hrahalf %></font></td>
       <td  align="center"><font color="Blue"><%=ccahalf %></font></td>
       <td  align="center"><font color="Blue"><%=hillhalf %></font></td>
       <td  align="center"><font color="Blue"><%=totperhalf %></font></td>
       <td  align="center"><font color="Blue"><%=nodayshalf %></font></td>
       <td  align="center"><font color="Blue"><%=totalhalf %></font></td>
       </tr>
       <tr>
       <td align="center" colspan="7"><font color="#800080"> Total Amount of SLS Sanctioned</font></td>
       <td align="center"><font color="RED"><%=SLSAMT %></font></td>
       </tr>
       
</table>
</td></tr>
<tr class="tdH"><td colspan="4" align="center">
<input type="button" value="Edit Details" onclick="openwind('<%=i %>')"/>
<input type="button" value="Close Window" onclick="self.close()"/>
</td></tr>
</table>
</body>
</html>