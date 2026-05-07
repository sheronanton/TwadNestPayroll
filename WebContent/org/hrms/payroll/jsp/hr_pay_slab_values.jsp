<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ taglib uri="/struts-tags" prefix="s" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Slab Value</title>
<link rel=StyleSheet href="<s:url value="../../../../css/Sample3.css" />" type="text/css" >
<script  src="<s:url value="../script/SlabValue.js" />" type="text/javascript"> </script>

</head>
<body onload="javascript:getSlab_Master();">
<s:hidden name="slv.updated_by" id="updatedBy" value="Rahul" /> 
<s:form action="printCCA" namespace="/" method="post" enctype="multipart/form-data">
<table align="center" border="1" width="60%" >
<tr><td align="center" colspan="2" class="tdTitle"><strong>Slab Values</strong></td></tr>
<tr class="table"><td width="50%">Pay Elements</td>

<td><select name="slv.slab_mast_id" id="slabMastId" onchange="javascript:LoadDynaTable();"></select></td>
</tr>
</table>


<div id="dynaTable" >
</div>


</s:form>

</body>
</html>