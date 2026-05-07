<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*"%>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Pay Elements Master</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Hrm_Pay_Elements_MST.js">  </script>
<script type="text/javascript" src="../script/Hrm_Pay_Elements_Get_Details.js">  </script>
</head>

<body>
 <form name="Hrm_Pay_elemnts" id="Hrm_Pay_elemnts" method="post">
 <%
 ArrayList element_types_list=new ArrayList();
 element_types_list=types_obj.getElementTypes();

 %>
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Pay Elements Master</th></tr>
  		<tr>
            <td class="table">Pay Element Type</td>
            <td>
            <select name="element_type" id="element_type" onchange="getElementSubTypes('Hrm_Pay_elemnts')" >
                  <option value="0">--Select Element Types--</option>
                 <%
                 for(int j=0;j<element_types_list.size();j+=2)
              { %>
                  <option value="<%=(String)element_types_list.get(j)%>">
                    <%=(String)element_types_list.get(j+1)%>
                  </option>
                  <%  }
              %>
                </select>    </td>       
          </tr>
  		  <tr>
            <td class="table">Element Sub Type</td>
            <td>
           		<select name="element_sub_type" id="element_sub_type" onchange="call('getpay')">
                  <option value="0">--Select Element Sub Types--</option>
                 
                </select> 
            </td>
          </tr>	
  		  <tr>
            <td class="table">PayElement Id </td>
            <td><input type="text" id="element_id" size="4"/> 
            <input type="hidden" id="old_element_id" size="4"/></td>
          </tr>
           <tr>
            <td class="table">Pay Element Name </td>
            <td><input type="text" id="element_name" />  </td>         
          </tr>
          <tr>
            <td class="table">Pay Element Short Name </td>
            <td><input type="text" id="element_short_name" /></td>
          </tr>
          <tr>
            <td class="table">Pay Element Old Code </td>
            <td><input type="text" id="element_old_code" size="6" maxlength="4"  /></td>
          </tr>          
          <tr>
          	<td class="table">
          		Print order sequence
          	</td>
          	<td>
          		<input type="text" name="printOrder" id="printOrder">
          	</td>
          </tr>
          <tr>
          	<td class="table">
          		Element Status
          	</td>
          	<td>
          		<input type="radio" name="element_status" id="element_status1" value="Y" checked="checked">Active
          		<input type="radio" name="element_status" id="element_status2" value="N">Inactive
          	</td>
          </tr>
          <tr>
          	<td class="table">
          		Applicability
          	</td>
          	<td>
          		<input type="radio" name="applicability" id="applicability1" value="a" checked="checked">All Employees
          		<input type="radio" name="applicability" id="applicability2" value="d">Only for Deputation Employees 
          	</td>
          </tr>
          <tr>
          	<td class="table">
          		Pay Commission Applicability
          	</td>
          	<td>
          		<input type="radio" name="payapplicability" id="payapplicability1" value="6pay" checked="checked">6th pay only
          		<input type="radio" name="payapplicability" id="payapplicability2" value="5pay">5th pay only 
          		<input type="radio" name="payapplicability" id="payapplicability3" value="both">Both
          	</td>
          </tr>          
          <tr> 
            <td  class="table" colspan="2" align="center">
            	<input type="button" name="add" id="add" value="Add"  onclick="call('Add')"/>
            	<input type="button" name="update" id="update" value="Update"  onclick="call('Update')" disabled/>
            	<input type="button" name="delete" id="delete" value="Delete"  onclick="call('Delete')" disabled/>
            	<input type="button" name="validate" id="validate" value="Validate"  onclick="call('Validate')" disabled/>
            	<input type="button" name="clear" id="clear" value="Clear"  onclick="clearlist()"/>
            </td>
          </tr>         
  </table>
  
  <br></br>
 <!--<table  cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
	 <tr class="tdH">
	 	<th>Select</th>
	 	<th>Element Id</th>
	    <th>Element Name </th>
	    <th>Element Short Name </th>
	    <th>Pay Element Old Code</th>
	    <th>Pay Element Type</th>
	    <th>Element Sub Type</th>
	    
	 </tr>
	  <tbody id="tlist" class="table"></tbody>
</table>
--><table id="mytable" cellspacing="2" cellpadding="3" border="1" width="70%" align="center">
		<tr class="tdH">
			<td colspan="6">Existing Details</td>
			<td>
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
		</tr>
		
		<tr style="background-color: rgb(181,195,246);" >
  			<th>Select</th>
	 		<th>Element Id</th>
	    	<th>Element Name </th>
	    	<th>Element Short Name </th>
	   	 	<th>Pay Element Old Code</th>
	    	<th>Pay Element Type</th>
	    	<th>Element Sub Type</th>
  		</tr> 
  		<tbody id="tlist" class="table">
			<!-- 
          	-->
		</tbody>
		<tr>
         	<td colspan="7" class="tdH">
         		<center>Pages          
          		<select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        	</td>
         </tr>
	</table>
<table cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
 <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="HTML">HTML</option>
                         
                    
         </select>
          <input type="button" name="print" id="print" value="REPORT" onclick="call('print')"/>
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
          </table>
</form>
</body>
</html>