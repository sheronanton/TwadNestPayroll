<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>CCA City Grade</title>
<link rel=StyleSheet href="<s:url value="../../../../css/Sample3.css" />" type="text/css" >
<script  src="<s:url value="../script/Slab.js" />" type="text/javascript"> </script>

</head>
<body onload="javascript:getSlab_Master();getSlab_Model();"> 

<s:form action="printSlab" namespace="/" method="post" enctype="multipart/form-data">
<table align="center" border="1" width="60%" >
<tr><td align="center" colspan="2" class="tdTitle"><strong>Slab</strong></td></tr>
<tr id="gr_id"  class="table"> <td width="50%" >Slab Id</td>
<td><s:textfield name="s.slab_id" id="slabId"   ></s:textfield>

<s:hidden name="s.updated_by" id="updatedBy" value="Rahul" />
</td>
</tr>
<s:fielderror></s:fielderror>
<s:actionerror/>
<tr class="table"><td width="50%">Pay Elements</td>
<td><select name="s.slab_mast_id" id="slabMastId"></select></td>
</tr>
<tr class="table"><td width="50%">Pay From</td>
<td><s:textfield name="s.pay_from" id="payFrom"  ></s:textfield></td>
</tr>
<tr class="table"><td width="50%">Pay To</td>
<td><s:textfield name="s.pay_to" id="payTo"  ></s:textfield></td>
</tr>
<tr class="table"><td width="50%">Is Max value</td>
<td><input type="text" value="0" name="s.user_set_max_val" id="userSetMaxVal"></td> 

</tr>
<tr class="table"><td align="center" colspan="2">
<input type="button" id="cmdAdd" name="cmdAdd" value="add" onclick="javascript:callServer('Add')">
<input type="button" id="cmdDelete" name="cmdDelete" value="delete" onclick="javascript:callServer('Delete')">
<input type="button" id="cmdUpdate" name="update" value="update" onclick="javascript:callServer('Update')"> 
<input type="button" id="cmdClear" name="cmdClear" value="Filter" onclick="javascript:getSlab_Model();">
<!-- <input type="button" id="cmdClear" name="cmdClear" value="Print" onclick="javascript:callServer('Print');"> -->

<input type="button" id="cmdClear" name="cmdClear" value="clear" onclick="javascript:refresh()">
</td>
</tr>

</table>
</s:form>

<table border="1" align="center" id="Existing" width="80%" class="table">
<tr>
<td align="right">
                    <div align="right">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected">5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
                </div>
                </td></tr>
<tr class="tdTitle">
<td align="center" width="20%">Select</td>
<td align="center" width="10%">Slab Id</td>
<td align="center" width="20%">Pay Element</td>
<td align="center" width="20%">Pay From</td>
<td align="center" width="20%">Pay To</td>
<td align="center" width="10%">Is Max</td>


</tr>
<tbody id="tblList">
</tbody>
</table>
 <table align="center" cellspacing="3" cellpadding="2" border="1"
                     width="100%">
                <tr class="tdH">
                  <td>
                    <table align="center" cellspacing="3" cellpadding="2"
                           border="0" width="100%">
                      <tr>
                        <td width="30%">
                          <div align="left">
                            <div id="divpre" style="display:none"></div>
                          </div>
                        </td>
                        <td width="40%">
                          <div align="center">
                            <table border="0">
                              <tr>
                                <td>
                                  <div id="divcmbpage" style="display:none">
                                    Page&nbsp;&nbsp;<select name="cmbpage"
                                                            id="cmbpage"
                                                            onchange="changepage()"></select>
                                  </div>
                                </td>
                                <td>
                                  <div id="divpage"></div>
                                </td>
                              </tr>
                            </table>
                          </div>
                        </td>
                        <td width="30%">
                          <div align="right">
                            <div id="divnext" style="display:none"></div>
                          </div>
                        </td>
                      </tr>
                    </table>
                  </td>
                </tr>
                
              </table>
            
 


</body>
</html>