<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="Servlets.Security.classes.UserProfile"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Loan Reason Master</title>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/loan_reason.js" /></script>
<script>
 function Report(){
	    var yer=document.loan_reason.output.value;
  
	document.loan_reason.action="../../../../loan_reason?output="+yer;
    document.loan_reason.method="POST";
    document.loan_reason.submit();

}
    
    
    </script>
</head>
<body onload="callServer('Get','null')">

<form  method="post" name="loan_reason" action="../../../../loan_reason">
<table align="center" border="1" width="80%" >
<tr><td align="center" colspan="2" class="tdTitle"><strong>Loan  Reason Master</strong></td></tr>
<tr   class="table"> <td width="50%" >Loan Reason  Code </td>
<td>
<input type="text" name="code" id="code"   maxlength="7"   onblur="callServer('Check','null')" onchange="return spl_char(this);" style="width: 87px"/>
</td>
</tr>

<tr class="table"><td width="50%">Loan Reason Description </td>
<td><input type="text" name="name" id="name"  maxlength="50"/></td>
</tr>

<tr class="table"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /><input
			type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" />
</td>
</tr>

</table>


 <table cellspacing="3" cellpadding="2" border="1" width="80%"
             align="center" >
        <tr>
          <td class="table">Existing Details</td>
        
         <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          </tr>
      </table>
      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="80%"
             align="center">
<tr class="tdTitle">
<td align="center" width="20%"><strong>Select</strong></td>
<td align="center" width="20%"><strong>Loan Reason Code</strong></td>
<td align="center" width="40%"><strong>Loan Reason Description</strong></td>

</tr>
<tbody id="tblList">
</tbody>
 <tr>
         <td colspan="4" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
</table>
<table align="center" cellspacing="3" cellpadding="2" border="1"
                     width="80%">
                <tr class="tdH">
                  <td align="center">
                  
                 <select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">EXCEL</option>
		<option value="html">HTML</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/> 
			  <input type="button" name="exit"
			value="Close" id="exit" onclick="self.close()" />
                  </td>
                  </tr>
                  </table>
                  
 
</form>

</body>
</html>
