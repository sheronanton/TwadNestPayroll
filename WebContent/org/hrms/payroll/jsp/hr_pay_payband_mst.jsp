<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ taglib uri="/struts-tags" prefix="s" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>PayBand Master Details</title>
<link rel=StyleSheet href="<s:url value="../../../../css/Sample3.css" />" type="text/css" >
<link rel=StyleSheet href="<s:url value="../../../../css/CalendarControl.css" />" type="text/css" >
<script  src="<s:url value="../script/hr_pay_payband_mst.js" />" type="text/javascript"> </script>
<script  src="<s:url value="../../../../comm_scripts/CalendarControl.js" />" type="text/javascript"> </script>
</head>
  <body onload="javascript:PayBandMst();">  

<s:form action="AnyPaybandMst" namespace="/" method="post" enctype="multipart/form-data" >
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">PayBand Master Details</th> </tr>
<s:actionerror/>
<tr><td class="table">Pay Band Id (System Generated) :</td>
<td class="table"><s:textfield name="pmm.payband_id" id="band_id" readonly="true" cssClass="disab">  </s:textfield> </td>
</tr>
<tr><td class="table">Pay Band :</td>
<td class="table"><s:textfield name="pmm.payband" id="band" > </s:textfield> </td>
</tr>
<tr><td class="table">Basic Start :</td>
<td class="table"><s:textfield name="pmm.basic_start" id="start" > </s:textfield> 
<div id="slab_id"> </div></td>
</tr>
<tr><td class="table">Basic End :</td>
<td class="table"><s:textfield name="pmm.basic_end" id="end" > </s:textfield> </td>
</tr>
<tr><td class="table">Increment Percentage :</td>
<td class="table"><s:textfield name="pmm.incr_percentage" id="min" > </s:textfield>%<div id="slab_id"> </div></td>
</tr>


 
        <tr class="table">
		          <td colspan="4" align="center" >
		    <input type="button" id="cmdAdd" name="cmdAdd" value="Add" onclick="javascript:callServer('Add')">
		    <input type="button" id="cmdUpdate" name="update" value="Update" onclick="javascript:callServer('Update')">
		<input type="button" id="cmdDelete" name="cmdDelete" value="Delete" onclick="javascript:callServer('Delete')">
		<input type="button" id="cmdClear" name="cmdClear" value="Clear" onclick="javascript:refresh()">
		
          </td> 
        </tr>
        
    </table>
 
<table cellspacing="3" cellpadding="2" border="1" width="80%"
             align="center" >
  <tr>
          <td class="table">Existing Details</td>
          <td align="right" class="table">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
           </td>
        </tr>
</table>
</s:form>

    <table id="Existing" border="1" width="80%" cellspacing="2" align="center">
<tr class="tdH">
<td  rowspan="2"><strong>Select</strong></td>
<td  rowspan="2"><strong>Pay Band Id</strong></td>
<td  rowspan="2"><strong>Pay Band</strong></td>
<td  rowspan="2"><strong>Basic Start</strong></td>
<td  rowspan="2"><strong>Basic End</strong></td>
<td  rowspan="2"><strong> Incr Percentage</strong></td>



</tr>
 <tbody id="tblList" class="table">
    </tbody>
    <tr>
    <td colspan="17">
      <table align="center"  cellspacing="3" cellpadding="2" border="0" width="100%" class="tdH">
                    <tr >
                        <td width="30%">
                             <div align="left"> <div id="divpre" style="display:none"></div> </div>
                        </td>
                        <td width="40%">
                             <div align="center"><table border="0"><tr><td> <div id="divcmbpage" style="display:none" ><font color="Black" size="2"><strong>
                             Page&nbsp;&nbsp;<select name="cmbpage" id="cmbpage" onchange="changepage()"></select></strong></font></div></td><td>
                             <div id="divpage"></div></td></tr></table> </div>
                        </td>
                        <td width="40%" >
                             <div align="right" > <div id="divnext" style="display:none"></div> </div>
                        </td>
                    </tr>
      </table>
      </td>
    </tr>
    </table>




   
  </body>
</html>