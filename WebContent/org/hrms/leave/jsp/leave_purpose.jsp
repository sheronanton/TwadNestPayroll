<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<html>
<head>
<meta http-equiv="Content-Type"	content="text/html; charset=windows-1252" />
<script type="text/javascript"	src="../script/HRM_leave_purpose_master.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
 <style type="text/css">

      a:link { color: #002173; }
      
      <!--div.scroll {	
      height: 100px;	
      width: 100%;	
      overflow: auto;	
      border: 1px solid #666;	
      background-color: #fff;	
      padding: 0px;
     visibility: hidden;
     position: relative;
      }-->
      
    </style>
<script type="text/javascript">
function Report(){	
    var file_type=document.leavepurpose.output.value;    
	document.leavepurpose.action="../../../../Purpose_Leave?fileType="+file_type;
    document.leavepurpose.method="POST";
    document.leavepurpose.submit();
}
</script>
<title> Purpose of Leave </title>
</head>
<body onload="callServer('Get','null')">
<form name="leavepurpose" id="leavepurpose" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="80%"
	align="center">
		<tr class="tdH">
            <td colspan="6">
              <div align="center">
                <strong>Purpose of Leave</strong>
              </div>
            </td>
          </tr>		  		
		  <tr class="table">
                  <td colspan="1" >
                    <div align="left">Leave Purpose Id</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                    	<input name="leavePurposeCode" id="leavePurposeCode" size="20" disabled="disabled">    (System Generated)                 
                    </div>
                  </td>
           </tr>
           <tr class="table">
                  <td colspan="1" >
                    <div align="left">Leave Purpose Description</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                    <input name="leavePurposeDesc" id="leavePurposeDesc" style="width: 340px;">                     
                    </div>                    
                  </td>
           </tr>                 
	<tr>
		<td colspan="7" class="table">
		<center>
		<input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> 
			<input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update','null')" disabled /> 
			<input type="button" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" disabled /> 
			<input type="reset" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()"/>
			<input type="button" name="CmdExit1" value="EXIT" id="CmdExit1" onclick="self.close()"/>
			</center></td>
			
	</tr>
	<tr class="tdH">
		<td colspan="2">Existing Details</td>
		 <td>
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
	</tr>
	<tr class="tdH">
		<th>Select</th>
		<th>Leave Type Code</th>
		<th>Leave Type Name</th>                     
 	</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
 <tr>
         <td colspan="7" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
	<tr>
		<td  colspan="7"  class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/><input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>
</form>
</body>
</html>