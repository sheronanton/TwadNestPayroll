<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ taglib uri="/struts-tags"  prefix="s"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Employee Add In Pay Bill </title>
<s:head theme="ajax"/>
<link rel="stylesheet" href="<s:url value="css/Sample3.css"/>" type="text/css" />
<link rel="stylesheet" href="<s:url value="org/hrms/payroll/script/Proceeding_jquery-ui.css"/>" type="text/css" />	
<script src="<s:url value="org/hrms/payroll/script/Proceeding_jquery.min.js"/>"></script>
<script src="<s:url value="org/hrms/payroll/script/Proceeding_jquery-ui.min.js"/>"></script>



<script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  
    $(document).ready(function() {
    $("#tabs1").tabs();
  });
  </script>
  
  

<style type="text/css">
body {
	margin: 0;
	padding: 0;
}

.arial {
	font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
	background-color: rgb(181, 195, 246);
}

.ui-tabs-nav,.ui-tabs-panel {
	font-family: Arial, sans-serif;
	font-size: 13px;
	color: #000000;
	background-color: rgb(247, 247, 247);
}

.ui-tabs-panel a {
	color: #000000;
	cursor: pointer;
	outline: none;
}

.ui-tabs-nav {
	list-style: none;
	margin: 0;
	padding: 0 0 0 3px;
}

.ui-tabs-nav:after {
	/* clearing without presentational markup, IE gets extra treatment */
	display: block;
	clear: both;
	content: " ";
}

.ui-tabs-nav li {
	float: left;
	margin: 0 0 0 2px;
}

.ui-tabs-nav a,.ui-tabs-nav a span {
	color: #FFFFFF;
	float: left; /* fixes dir=ltr problem and other quirks IE */
	padding: 0 12px;
}

.ui-tabs-nav a {
	margin: 5px 0 0;
	/* position: relative makes opacity fail for disabled tab in IE */
	padding-left: 0;
	background-position: 100% 0;
	text-decoration: none;
	white-space: nowrap; /* @ IE 6 */
	outline: 0; /* @ Firefox, prevent dotted border after click */
}

.ui-tabs-nav a:link,.ui-tabs-nav a:visited {
	color: white;
}
</style>




  </head>
<body>
<s:form name="LPCEntry" >
 <table width="100%" border="1" cellspacing="0" cellpadding="0" align="center" style="border-collapse: collapse" >
 <tr class="tdH1">
 <td colspan="2">
 <div align="center"><strong>Employee LPC Details </strong></div>
 </td>
 </tr>
 <tr class="tdH1" >
 <td  colspan="2"><label><fmt:message key="menu.trhead"/></label>  </td>
 </tr>
 <tr class="table">
 <td width="50%"><label><fmt:message key="menu.officeid"/></label></td>
 <td width="50%">  
  <s:textfield name="txtOffId" id="txtOffId"  size="6" cssClass="disab" readonly="true" value="%{office_id}"></s:textfield> 
  
  </td>  
  </tr>
  <tr class="table">
 <td width="50%"><label><fmt:message key="menu.offname"/></label></td>
 <td width="50%">  
  <s:textfield name="txtOffName" id="txtOffName"  size="40" cssClass="disab" readonly="true" value="%{office_name}"></s:textfield> 
  </td>  
  </tr>
 <tr class="tdH1" >
 <td  colspan="2"><label><fmt:message key="menu.acchead"/></label>  </td>
 </tr>
 <tr class="table">
 <td width="50%"><label><fmt:message key="menu.accid"/></label></td>
 <td width="50%">  
  <s:select name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" list="accDetails" listKey="acct_id" listValue="acct_name" cssClass="disab"/> 
  </td>  
  </tr>
  <tr class="table">
 <td width="50%"><label><fmt:message key="menu.accname"/></label></td>
 <td width="50%">  
  <s:select name="cmbOffice_code" id="cmbOffice_code" list="officedetails" listKey="office_id" listValue="office_name" cssClass="disab"/> 
  </td>    </tr>

   <tr class="tdH1" >
 <td  colspan="2"><label><fmt:message key="menu.emptitle"/></label>  </td>
 </tr>

  <tr class="table">
 <td width="50%"><label><fmt:message key="menu.empid"/></label></td>
 <td width="50%">  
 <s:textfield name="empid" id="empid" size="6"></s:textfield>
 </td>  
  </tr>
  
 <tr class="table">
 <td width="50%"><label><fmt:message key="menu.empname"/></label></td>
 <td width="50%">  
 <s:textfield name="empname" id="empname"></s:textfield>
 </td>  
  </tr>
 
  <tr class="table">
 <td width="50%"><label><fmt:message key="menu.desig"/></label></td>
 <td width="50%">  
 <s:textfield name="designation" id="designation"></s:textfield>
 </td>  
  </tr>
   </table>
   <div id="tabs">
  <ul>
	<li><a href="#fragment-1"><span><strong>Pay Band Grade Pay Details</strong></span></a></li>
	<li><a href="#fragment-3"><span><strong> Eligible Earnings  Details</strong></span></a></li>
	
</ul>


<div id="fragment-1">
<table width="100%" border="1" cellspacing="0" cellpadding="0" align="center" style="border-collapse: collapse" >
 
 <tr class="table">
 <td width="50%">Pay Fixation Id</td>
 <td width="50%">  
  <s:textfield name="pay_fix_id" id="pay_fix_id"  ></s:textfield> 
  </td>  
  </tr>
  
   <tr class="table">
 <td width="50%">Pay Fixation Order Reference No.</td>
 <td width="50%">  
  <s:textfield name="payfix_ref" id="payfix_ref"  ></s:textfield> 
  </td>  
  </tr>
  
    <tr class="table">
 <td width="50%">Pay Fixation Order Reference Date</td>
 <td width="50%">  
  <s:textfield name="payfix_date" id="payfix_date"  ></s:textfield> 
  </td>  
  </tr>
  
 <tr class="table">
	 <td width="50%">Pay Commission</td>
	 <td width="50%">  
	 <s:radio list="{'Sixth Pay Commission','Fifth Pay Commission'}" name="pay_comm" id="pay_comm"></s:radio>
	  </td>  
  </tr>
  
   <tr class="table">
	 <td width="50%">Pay Band</td>
	 <td width="50%">  
	 <s:textfield  name="pay_band" id="pay_band" ></s:textfield>
	  </td>  
  </tr>
  
     <tr class="table">
			 <td width="50%">GradePay</td>
			 <td width="50%">  
			 <s:textfield name="gradepay" id="gradepay"  ></s:textfield> 
			  </td>  
      </tr>
  
  
       <tr class="table">
			 <td width="50%">Effect From</td>
			 <td width="50%">  
			 <s:textfield name="effect_from" id="effect_from"  ></s:textfield> 
			  </td>  
       </tr>
  
           <tr class="table">
			 <td width="50%">Pay Fixation Purpose</td>
			 <td width="50%">  
			 <s:textfield name="pay_purpose" id="pay_purpose"  ></s:textfield> 
			  </td>  
       </tr>
  
  
  </table>

</div>



  <div id="fragment-3">
  
  
  <table width="100%" border="1" cellspacing="0" cellpadding="0" align="center" style="border-collapse: collapse" > 
    <tr class="table">

 <td width="100%">  
  <s:checkboxlist name="pay_element_list" id="pay_element_list" list="elements" listKey="payElementId" listValue="payElementName" label="Pay Elements" labelposition="left"></s:checkboxlist>
  
  </td>  
  </tr>
  </table>
  
  
  </div>
  
  
  
  </div>




</s:form>
</body>
</html>