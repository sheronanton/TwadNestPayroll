
<%@page contentType="text/html" language="java"
	pageEncoding="ISO-8859-1"
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd"> 

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
<head>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<meta http-equiv="Cache-Control" content="No-Cache" />
<title>Log Result</title>

<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<style type="text/css">
.cal {
	font-family: verdana;
	font-size: 12px;
	color: blue;
}
.freeze
{
  
    color:#995C00;
    
}
.freeze2
{
  
    color:#995C00;
    background-color: rgb(230,230,250);
}
table.border1{
border-left:1px solid #cccccc;
border-bottom:0px solid #cccccc;
border-right:0px solid #cccccc;
border-top:1px solid #cccccc;
}
table.border1 td{
border-left:0px solid #cccccc;
border-bottom:1px solid #cccccc;
border-right:1px solid #cccccc;
border-top:0px solid #cccccc;
height:30px;
text-align:left !important;
padding:5px;
}
table.border1 th{
border-left:0px solid #cccccc;
border-bottom:1px solid #ffffff;
border-right:1px solid #ffffff;
border-top:0px solid #cccccc;
height:30px;
text-align:left !important;
padding:5px;
font-weight:2px bold;
font-size:16px;
background-color: rgb(181,195,246);
}

input{
border:1px solid #cccccc;

}

</style>

</head>
<%
try
	{
int process_year=Integer.parseInt(request.getParameter("syear"));
int process_month=Integer.parseInt(request.getParameter("smonth"));
int office_id=Integer.parseInt(request.getParameter("cmbOffice_code"));
int empid=Integer.parseInt(request.getParameter("txtEmployeeid"));
String empname=request.getParameter("emp_name");
String designation=request.getParameter("desg");

	Connection con = null;
	PreparedStatement ps = null,ps1=null,ps2=null,ps3=null,ps4=null;
	ResultSet rs = null,rs1=null,rs2=null,rs3=null,rs4=null;
	
	try {

		LoadDriver con1=new LoadDriver();
		con=con1.getConnection();
		
	} catch (Exception e) {
		System.out.println("Exception in connection...." + e);
	} finally {
	}

	

	

	HttpSession session = request.getSession(false);
	UserProfile empProfile = (UserProfile) session.getAttribute("UserProfile");

	System.out.println("user id::" + empProfile.getEmployeeId());

	int oid = 0, unit_id = 0;

	Calendar cal = Calendar.getInstance();
	int year = cal.get(Calendar.YEAR);

	int month = cal.get(Calendar.MONTH) + 1;
	System.out.println("Current month & Year: " + month + " " + year);

	
%>
<body>
<!-- onload="call('get');" -->
<table width="90%" border="1" align="center">


<%
String [] months={"January","February","March","April","May","June","July","August","September","October","November","December"};
System.out.println(months[0]);
String sql=" SELECT PAY_PROCESS_ID,PAY_PROCESS_DESC FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE ACCOUNTING_FOR_OFFICE_ID="+office_id+" AND "+
" PAY_PROCESS_YEAR="+process_year+" AND PAY_PROCESS_MONTH="+process_month+" AND BILL_TYPE_ID='REG' AND PAY_PROCESS_STATUS_ID=1 ";

System.out.println(sql);
ps=con.prepareStatement(sql);
rs=ps.executeQuery();
if(rs.next())
{
int process_id=rs.getInt("PAY_PROCESS_ID");
String process_desc=rs.getString("PAY_PROCESS_DESC");
%>
<tr class="tdH" height="30"><td colspan="4" ></td></tr>
<tr class="" ><td colspan="2" align="left"><font color="BLUE">Salary Year & Month : </font><font color="Green"> <%=months[process_month-1] +" "+process_year  %></font> </th>
<td colspan="2" align="left"><font color="BLUE">Process ID : </font><font color="Green"><%=process_id +" - "+process_desc%> </font></td></tr>
<tr class="" ><td colspan="2" align="left"><font color="BLUE">Employee ID & Name : </font><font color="Green"><%=empid+" - "+empname  %></font> </th>
<td colspan="2" align="left"><font color="BLUE">Designation : </font><font color="Green"><%=designation%> </font></td></tr>
<tr class="tdH"><th width="3%">Sl.No</th><th width="47%">Problems</th><th width="50%" colspan="2" >Solution</th></tr>

<%
}


}
catch(Exception e)
{
	System.out.println("Error : "+e);
}
 %>
 </table>
 </body>
</html>