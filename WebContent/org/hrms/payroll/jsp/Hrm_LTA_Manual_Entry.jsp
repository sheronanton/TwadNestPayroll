<%@page import="Servlets.Security.servlets.DBConnection,java.util.*,java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>LTA - Manual Entry</title>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
<script type="text/javascript" src="../script/Hrm_LTA_Manual_Entry.js"></script>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<style type="text/css">
body{
font-family: serif;


}
input{
font-family: serif;


}
textarea{
font-family: serif;


}
tr{
height:30px;
font-family: serif;

}
td{
border-color: green ; 
border-collapse: 0px;
border-spacing: 0px ;
font-family: serif;
}
span{
color: red;
font-size: 1ex;
}
select{
font-family: serif;

height: 30px;

}
</style>
</head>
<body onload="setfocus()">
<%
int acUnit=0,acOffice=0,acYear=0,acMonth=0,empID=0;
String ltaCode="",officeName="",unitName="",EmpID="";
Connection con=null;
PreparedStatement ps=null;
ResultSet rs=null;

int edit_emp_id=0;

String [] monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};

try
{
	acUnit=Integer.parseInt(request.getParameter("acUnit"));
	// acOffice=Integer.parseInt(request.getParameter("acOffice"));
	acYear=Integer.parseInt(request.getParameter("acYear"));
	acMonth=Integer.parseInt(request.getParameter("acMonth"));
	ltaCode=request.getParameter("ltaCode");
	edit_emp_id=Integer.parseInt(request.getParameter("gpf_no"));
	
	con=DBConnection.getConnection();
	
	if(con.isClosed())
		response.sendRedirect(request.getContextPath()+"/index.jsp?message=dbnill");
	
	String sql="SELECT A.ACCOUNTING_UNIT_NAME, " +
			"  A.ACCOUNTING_UNIT_OFFICE_ID, " +
			"  B.OFFICE_NAME " +
			"FROM FAS_MST_ACCT_UNITS A, " +
			"  COM_MST_OFFICES B " +
			"WHERE A.ACCOUNTING_UNIT_ID     =?   " +
			"AND A.ACCOUNTING_UNIT_OFFICE_ID=B.OFFICE_ID " +
			"AND B.OFFICE_STATUS_ID         ='CR'";
	ps=con.prepareStatement(sql);
	ps.setInt(1, acUnit);
//	ps.setInt(2, acOffice);
	rs=ps.executeQuery();
	if(rs.next())
	{
		unitName=rs.getString("ACCOUNTING_UNIT_NAME");
		officeName=rs.getString("OFFICE_NAME");
		acOffice=rs.getInt("ACCOUNTING_UNIT_OFFICE_ID");
	}
}
catch(Exception e)
{
	System.out.println(e);
}
System.out.println(unitName);
System.out.println(officeName);
%>
<script type="text/javascript">

function setfocus()
{

if(document.getElementById("empID").value >0)
{ 

 document.lta_manual.with_emp[0].checked=true;
 document.lta_manual.with_emp[1].checked=false;
 
 
}
else if(document.getElementById("empID").value ==0)
{ 

 document.lta_manual.with_emp[1].checked=true;
 document.lta_manual.with_emp[0].checked=false;
 document.getElementById("loan_pre_id").style.display="";
 checkemp();
}
document.getElementById("empID").focus();
}

</script>
<form action="Hrm_LTA_Manual_Entry.do" method="post" name="lta_manual" >
<table width="80%" border="1" align="center" style="border-color: blue ; border-collapse: 10px;border-spacing: 1px " >
<tr class="tdH" align="center"><td colspan="2">LTA - Manual Entry</td></tr>
<tr class="tdH"><td colspan="2">Accounting Details</td></tr>
<tr><td width="40%" >Accounting Unit ID</td><td width="60%">
<select name="acUnitID" id="acUnitID" style="width:300px" ><option value="<%=acUnit%>"><%=unitName%></option></select>

</td></tr>
<tr><td>Accounting for Office ID</td><td>
<select name="acOfficeID" id="acOfficeID" style="width:300px" ><option value="<%=acOffice%>"><%=officeName%></option></select>

</td></tr>
<tr><td>Accounting Year &amp; Month </td><td>
<select name="acYear" id="acYear" style="width:80px" ><option value="<%=acYear%>"><%=acYear%></option></select>
<select name="acMonth" id="acMonth" style="width:120px" ><option value="<%=acMonth%>"><%=monthArray[acMonth-1]%></option></select>
</td></tr>
<tr class="tdH"><td colspan="2">Employee  Details</td></tr> 
<tr><td>Employee Id with</td><td><input type="radio" name="with_emp" id="withemp1" value='Y' onclick="checkemp()" checked="checked" >Yes<input type="radio" id="withemp2" name="with_emp" value="N" onclick="checkemp()" >No</td></tr>
<tr id="emprow_id" ><td  >Employee ID <span>*</span></td>
<td ><input type="text" name="empID" id="empID" value="<%=edit_emp_id %>" onkeypress="return numbersonly1(event,this)" onfocus="getEmployeeDetails()"  onblur="getEmployeeDetails()" maxlength="5" size="5" /></td>
</tr>
<tr id="emprow_name"><td  >Employee Name</td>
<td ><input type="text" name="empName" id="empName" disabled="disabled"  size="40" /></td>
</tr>
<tr id="emprow_des"><td  >Designation</td>
<td ><input type="text" name="designation" id="designation" disabled="disabled"  size="40" /></td>
</tr>
<tr><td colspan="2">LTA  Details <span>*</span> </td></tr>
<tr><td>LTA Code </td><td>
<select name="ltaCode" id="ltaCode" style="width:300px" ><option value="<%=ltaCode%>"><%=ltaCode%></option></select>

</td></tr>
<tr><td>Pay Element ID  <span>*</span></td><td>
<select name="elementID" id="elementID" style="width:300px" >
<option value="">--Select Pay Element ID -- </option>
<%
String query="SELECT A.PAY_ELEMENT_ID,B.PAY_ELEMENT_NAME,B.LIST_SEQ_NO FROM HRM_LTA_PAYELEMENT_LINK A,HRM_PAY_ELEMENTS_MST B WHERE LTA_CODE=? AND A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID";
ps=con.prepareStatement(query);
ps.setString(1, ltaCode);
rs=ps.executeQuery();
while(rs.next())
	out.println("<option value='"+rs.getString("PAY_ELEMENT_ID")+"'>"+rs.getString("PAY_ELEMENT_NAME")+" </option>");

%>
</select>

</td></tr>


<tr id="loan_pre_id"><td>Loan Pre-Closure</td><td><input type="radio" name="loan_pre" id="loan_pre1" value='Y' onclick="loancheck()" >Yes<input type="radio" id="loan_pre2" name="loan_pre" value="N" onclick="loancheck()" checked="checked" >No</td></tr>



<tr id="jour_id" style="display:none" ><td  >Journal Amount</td>
<td >
<input type="text" name="journal_amt" id="journal_amt" size="10" onkeypress="return numbersonly1(event,this)"  />
<input type="radio" name="trans_type" id="trans_type_cr" value='CR'  checked="checked" >Credit<input type="radio" id="trans_type_db" name="trans_type" value="DB"  >Debit

</td>

</tr>
<tr id="rec_row" ><td  >Recovery Details <span>*</span></td>
<td >
<table border="1"><tr align="center" ><td>Amt.Of.Recovery</td><td>Inst.No</td><td>Total Inst.No</td></tr>
<tr align="center"><td><input type="text" name="amtOfRecovery" id="amtOfRecovery" onkeypress="return numbersonly1(event,this)" maxlength="6" size="6" /></td>
<td><input type="text" name="instNo" id="instNo" onkeypress="return numbersonly1(event,this)" maxlength="3" size="5" /></td>
<td><input type="text" name="totalInstNo" id="totalInstNo" onkeypress="return numbersonly1(event,this)" maxlength="3" size="5" /></td></tr>
</table></td></tr>



<tr id="rec_yr_mth_id" ><td  >Relavtive Year & Month <span>*</span></td>
<td >
<table border="1"><tr align="center" ><td>Relative Year</td><td>Relative Month</td></tr>
<tr align="center"><td><input type="text" name="rel_year" id="rel_year" onkeypress="return numbersonly1(event,this)" maxlength="4" size="4" /></td>
<td><select name="rel_Month" id="rel_Month" style="width:120px" >
<option value="0">---Please select Month---</option>
<option value="1">Jan</option>
<option value="2">Feb</option>
<option value="3">Mar</option>
<option value="4">Apr</option>
<option value="5">May</option>
<option value="6">June</option>
<option value="7">July</option>
<option value="8">Aug</option>
<option value="9">Sep</option>
<option value="10">Oct</option>
<option value="11">Nov</option>
<option value="12">Dec</option>
</select></td>
</tr>
</table></td></tr>



<tr id="mode_rec_row"><td>Mode Of Recovery <span>*</span></td><td>
<select name="modeOfRecovery" id="modeOfRecovery" style="width:300px" >
<option value="">--Select Mode of Recovery -- </option>
<option value="Bill">Entry of off-line bill data</option>
<option value="FAS">Entry of Receipt from FAS</option></select>

</td></tr>
<tr><td>Details Of Recovery <span>*</span> </td><td>
<textarea name="detailsOfRecovery" id="detailsOfRecovery"  rows="3" cols="40" ></textarea>
</td></tr>
<tr><td  >Voucher No (if any)</td>
<td ><input type="text" name="voucherNo" id="voucherNo" onkeypress="return numbersonly1(event,this)" maxlength="5" size="5" /></td>
</tr>
<tr><td  >Voucher Date (dd/mm/yyyy)</td>
<td ><input type="text" name="voucherDate" id="voucherDate" onblur="check_dateformat(this)" onkeypress="return dateseparator(event,this)" maxlength="10" size="10" /></td>
</tr>
<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Add" id="cmdAdd" name="submit" onclick="saveData('Add')" />
<input type="button" value="Update" id="cmdUpdate"  name="update" onclick="saveData('Update')" disabled="disabled" />
<input type="button" value="Delete" id="cmdDelete"  name="delete" onclick="saveData('Delete')" disabled="disabled" />
<input type="button" value="Reset" name="clear" onclick="location.reload(true)" />
<input type="button" value="Close" name="close" onclick="Minimize(); opener.showdetails();" />
 </td></tr> 
<tr><td colspan="2">Existing Details </td></tr> 
<tr><td colspan="2">
<table  width="100%" border="1" id="withepmid" >
<tr class="tdH"><td width="10%" >Select</td><td width="15%">Pay Element</td><td width="15%">Amt.Of. Recovery</td><td width="10%">Inst.No</td><td width="10%">Total. No.Inst</td><td width="10%">Mode of Recovery</td><td width="15%">Details of Recovery</td><td width="15%">Voucher </td></tr>
<tbody id="grid"></tbody>
</table>
<table id="withoutepmid" style="display:none" ><tr>
<td>
<tr class="tdH">
<td width="10%" >Select</td>
<td width="15%">Pay Element</td>
<td width="15%">Journal Amount</td>
<td width="15%">Details of Recovery</td><td width="15%">Voucher </td>
<td width="15%">Trans type </td>
</tr><tbody id="grid1"></tbody></table>
</td></tr> 
</table>

</form>
<%
if(request.getParameter("Command").equals("Edit"))
{
	empID=Integer.parseInt(request.getParameter("empID"));
%>
<script type="text/javascript">

document.getElementById("empID").value="<%=empID%>";
getEmployeeDetails();
</script>
<%
}


 %>
</body>
</html>