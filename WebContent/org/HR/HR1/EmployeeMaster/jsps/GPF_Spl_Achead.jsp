<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Special AccountHeadCode Generation</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../scripts/GPF_Spl_AcHead.js">  </script>
</head>

<body onload="call('get')">
 <form name="Hrm_Gpf_Spl_Achead" id="Hrm_Gpf_Spl_Achead">
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Special Account Head Code Creation</th></tr>
  		  <tr>
            <td class="table">SerialNo </td>
            <td><input type="text" id="slno" size="4" disabled="disabled" />(System Generator) </td>
          </tr>
          <tr>
            <td class="table">AccountHeadCode </td>
            <td><input type="text" id="ac_head" size="6" maxlength="6"  onkeyup="headcode()" onblur="headcode()"/>
            <input type="hidden" id="old_ac_head" size="6"/></td>
          </tr>
          
          <tr>
            <td class="table">Type </td>
            <td><input type="text"  name="txtDescription" id="txtDescription"></input></td>
          </tr>
          <tr> 
            <td  class="table" colspan="2" align="center">
            	<input type="button" name="add" id="add" value="Add"  onclick="call('Add')"/>
            	<input type="button" name="update" id="update" value="Update"  onclick="call('Update')" disabled/>
            	<input type="button" name="clear" id="clear" value="Clear"  onclick="clearAll()"/>
            </td>
          </tr>         
  </table>
  
  <br></br>
 <table  cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
	 <tr class="tdH">
	 	<th></th>
	 	<th>SerialNo</th>
	    <th>AccountHeadCode </th>
	    <th>Description </th>
	 </tr>
	  <tbody id="tlist" class="table"></tbody>
 </table>
</form>
</body>
</html>