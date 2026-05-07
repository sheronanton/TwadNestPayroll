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
<script type="text/javascript" src="../script/Hrm_Pay_Elements_Attr_MST.js">  </script>
<script type="text/javascript" src="../script/Hrm_Pay_Elements_Get_Details.js">  </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript">
function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
 function changevalue()
 {
 document.getElementById("pay_fix").style.display='';
 }    
 function changeHide()
 {
 document.getElementById("pay_fix").style.display='none';
  }    
     
     
     
</script>
</head>

<body >
 <form name="Hrm_Pay_elemnts_Attr" id="Hrm_Pay_elemnts_Attr">
 <%

 ArrayList element_types_list=new ArrayList();
 element_types_list=types_obj.getElementTypes();
 %>
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Pay Elements Attribute</th></tr>
  <tr>
            <td class="table">Pay Element Type</td>
            <td>
            <select name="element_type" id="element_type" onchange="getElementSubTypes('Hrm_Pay_elemnts_Attr')">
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
           		<select name="element_sub_type" id="element_sub_type" onchange="getElementNames('Hrm_Pay_elemnts_Attr'); call('get');">
                  <option value="0">--Select Element Sub Types--</option>
                 
                </select> 
            </td>
          </tr>
  		  <tr>
            <td class="table">Pay Element Name</td>
            <td><select name="element_name" id="element_name" onchange="call('Check')">
                  <option value="0">--Select Element Name--</option>
                
                </select>    </td>
                 <input type="hidden" id="old_element_id" size="6"  /></td>       
          </tr>
         
           <tr>
            <td class="table">Element Value Type</td>
            <td>
             	<input type="radio" id="entry" name="element_value_type" checked="checked" value="DIRECT" onclick="changeHide();">Entry</input>
            	<input type="radio" id="function" name="element_value_type" value="FUNCTION" onclick="changeHide();">Function</input>
            	<input type="radio" id="fixed" name="element_value_type" value="FIXED" onclick="changevalue();">Fixed</input>
            </td>           
          </tr>
            <tr id="pay_fix">
            <td class="table">Pay Element Fixed Value</td>
            <td><input type="text" name="pay_fix_value" id="pay_fix_value"  maxlength="4" size="10"  onkeypress="return  numbersonly1(event,this)" /> </td>
          </tr>
          
          
           <tr>
            <td class="table">List Order Number</td>
            <td><input type="text" name="list_order_no" id="list_order_no"  maxlength="4" size="5"  onkeypress="return  numbersonly1(event,this)" /> </td>
          </tr>
  <tr> <th class="tdH" colspan="2">&nbsp;</th></tr>
          <tr>
            <td class="table">Show in Payslip</td>
            <td>
             	<input type="radio" id="payslip_yes" name="show_payslip" checked="checked" value="Y" >Yes</input>
            	<input type="radio" id="payslip_no" name="show_payslip" value="N">No</input>
            </td>           
          </tr>
          <tr>
            <td class="table">Recurring for next month</td>
            <td>
             	<input type="radio" id="recur_yes" name="recurring_nextmonth" checked="checked" value="Y" >Yes</input>
            	<input type="radio" id="recur_no" name="recurring_nextmonth" value="N">No</input>
            </td>           
          </tr>
           <tr>
            <td class="table">Applicable for Suspension</td>
            <td>
             	<input type="radio" id="susp_yes" name="appl_suspension"  value="Y" >Yes</input>
            	<input type="radio" id="susp_no" name="appl_suspension" checked="checked" value="N">No</input>
            </td>           
          </tr> 
           <tr>
            <td class="table">Applicable for Minimum GPF</td>
            <td>
            	<input type="radio" id="min_gpf_yes" name="min_gpf" value="Y" >Yes</input>
            	<input type="radio" id="min_gpf_no" name="min_gpf" checked="checked" value="N">No</input>
            </td>
          </tr>       
 <tr> <th class="tdH" colspan="2">&nbsp;</th></tr>
          <tr>
            <td class="table">Applicable for Income Tax</td>
            <td>
             	<input type="radio" id="appl_income_yes" name="applicable_income_tax" value="Y" >Yes</input>
            	<input type="radio" id="appl_income_no" name="applicable_income_tax" checked="checked" value="N">No</input>
            </td>           
          </tr>
          <tr>
            <td class="table">Applicable for Prof. Tax</td>
            <td>
             	<input type="radio" id="appl_prof_yes" name="applicable_prof_tax" value="Y" >Yes</input>
            	<input type="radio" id="appl_prof_no" name="applicable_prof_tax" checked="checked" value="N">No</input>
            </td>           
          </tr>
         
           <tr>
            <td class="table">Applicable for Pension</td>
            <td>
            	<input type="radio" id="pension_yes" name="pension" value="Y" >Yes</input>
            	<input type="radio" id="pension_no" name="pension" checked="checked" value="N">No</input>
            </td>
          </tr>
           <tr>
            <td class="table">Applicable for DCRG</td>
             <td>
             	<input type="radio" id="dcrg_yes" name="dcrg" value="Y" >Yes</input>
            	<input type="radio" id="dcrg_no" name="dcrg" checked="checked" value="N">No</input>
            </td>
          </tr>
           <tr>
            <td class="table">Applicable for Loss of Pay(Prorata calculation)</td>
             <td>
             	<input type="radio" id="loss_pay_yes" name="loss_pay" value="Y" >Yes</input>
            	<input type="radio" id="loss_pay_no" name="loss_pay" checked="checked" value="N">No</input>
            </td>
          </tr> 
          
           <tr>
            <td class="table">Office Specific </td>
             <td>
             	<input type="radio" id="off_spec_yes" name="officespec" value="Y" >Yes</input>
            	<input type="radio" id="off_spec_no" name="officespec" checked="checked" value="N">No</input>
            </td>
          </tr>     
          
          
                         
 <tr> <th class="tdH" colspan="2">&nbsp;</th></tr>
   <tr>
            <td  class="table">
              <div align="left">Effective From</div>
            </td>
              <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="date" id="date" onblur="dateset()" disabled="disabled" onkeypress="return calins(event,this);"/>
                <img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.getElementById('date'));"  alt="Show Calendar"></img>
              </div>
            </td>
   </tr>
   <tr>
   <td class="table">Remarks</td> 
   <td class="table">
   <textarea rows="2" cols="25" id="remarks" name="remarks"></textarea>
   </td>
   </tr>
   <tr> 
            <td  class="table" colspan="2" align="center">
            	<input type="button" name="add" id="add" value="Add"  onclick="call('Add')"/>
            	<input type="button" name="update" id="update" value="Update"  onclick="call('Update')" disabled/>
            	<input type="button" name="delete" id="delete" value="Delete"  onclick="call('Delete')" disabled/>
            	<input type="button" name="validate" id="validate" value="Validate"  onclick="call('Validate')" disabled/>
            	<input type="button" name="clear" id="clear" value="Clear"  onclick="clearAll()"/>
            </td>
   </tr> 
          
   </table>
  <br></br>
 <table  cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
	 <tr class="tdH">
	 	<th>Select</th>
	 	<th>Element Name </th>
	 <th>Element Value Type </th> 
	 	
	 <th>Pay Fixed Value</th>
	 
	 	<th>Recurring SubMonth</th>
	 	
	   	
	   	<th>Office Specfic</th>
	   	
	   
	   	<th>List Order Number</th>
	 </tr>
	  <tbody id="tlist" class="table"></tbody>
</table>
<table cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
 <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="TXT">TEXT</option>
                         
                    
         </select>
          <input type="button" name="print" id="print" value="REPORT" onclick="return call('print')"/>
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
          </table>
</form>
</body>
</html>