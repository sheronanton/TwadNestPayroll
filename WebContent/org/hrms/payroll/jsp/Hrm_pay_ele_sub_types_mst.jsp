<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.*"%>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
   

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Pay Element Sub Type Master Details</title>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
   <script type="text/javascript" src="../script/Hrm_payele_sub_types.js">
   </script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../../../../index.js"></script>

  <script type="text/javascript">
 function Report(){

    var yer=document.Sub_types.output.value;
    //alert(yer);
	document.Sub_types.action="../../../../Hrm_pay_ele_sub_types_mst?output="+yer;
    document.Sub_types.method="POST";
    document.Sub_types.submit();
    
}
</script>
</head>
  <body onload= "callServer('Get','null')">  
 <%
 ArrayList element_types_list=new ArrayList();
 element_types_list=types_obj.getElementTypes();
%>
<form name="Sub_types" id="Sub_types" action="../../../../Hrm_pay_ele_sub_types_mst" >
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">Pay Element Sub Type Master </th> </tr>

<tr><td class="table">Pay Element Sub Type Id</td>
<td class="table"><input type="text" name="subid" id="subid" onblur="killChars(this);stripQuotes(this);"/>  </td>
</tr>
<tr><td class="table">Pay Element Sub Type Description</td>
<td class="table"><input type="text" name="sub_des" id="sub_des"/></td>
</tr>
<tr><td class="table">Associate Pay Element Type</td>
<td class="table">
<select name="element_type" id="element_type">
                  <option value="0">--Select Element Types--</option>
                 <%
                 for(int j=0;j<element_types_list.size();j+=2)
              { %>
                  <option value="<%=(String)element_types_list.get(j)%>">
                    <%=(String)element_types_list.get(j+1)%>
                  </option>
                  <%  }
              %>
                </select></td>
</tr>
<tr><td class="table">List Order Sequence</td>
<td class="table"><input type="text" name="List_order" id="List_order"  onkeypress="return  numbersonly1(event,this)"/></td>
</tr>
  <tr class="tdH">
            <td colspan="2">
              <div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></div></td>
	</tr>
        
    </table>

 
<table cellspacing="3" cellpadding="2" border="1" width="80%"
             align="center" >
  <tr>
          <td class="table">Existing Details</td>
          <td align="right" class="table">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
           </td>
        </tr>
</table>
 <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="80%" align="center">
          <tr class="tdH">
            <th>Select</th>
             <th> Sub Type Id</th>
            <th> Sub Type Description</th>
            <th>Associate Pay Element Type</th>
               <th>List order Seq</th>
             </tr>
             <tbody id="tblList" class="table">
          <!--  
          -->
          </tbody>
   	<tr>
         <td colspan="5" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>      
        </table>
         <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="80%"
             align="center">
       <tr>
          
          <td class="tdH">
          <div align="center">
                                   
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option>
		<option value="TXT">Text</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/>
          <input type="button" name="Exit" value="EXIT"
                   id="Exit" onclick="self.close()" align="middle"/>
          </div>                   
          </td>
          </tr>
      </table>
          </form>
  </body>
</html>
