<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="true" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>ErrorList</title>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/JavaScript">
<!--
function calexit(){
	
	self.close();
}
-->
</script>
    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
     
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <body id="bodyid">
  <%
      ArrayList emp_avail_arr=new ArrayList();
      emp_avail_arr=(ArrayList)session.getAttribute("emp_avail");
      ArrayList eligible_arr=new ArrayList();
      eligible_arr=(ArrayList)session.getAttribute("eligible");
      ArrayList rel_arr=new ArrayList();
      rel_arr=(ArrayList)session.getAttribute("eligible_relmmyy");
  %>
  <form name="GPF_ErrorForm" id="GPF_ErrorForm">
  <div>
  <table cellspacing="3" cellpadding="2" border="0" width="100%" class="table">
  <tr class="tdB"><th><font size="5">Error List</font></th></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
   <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr> 
   <td align="center">
   	<table cellspacing="3" cellpadding="2" border="1" width="68%" class="table">
    <tr  class="tdH"><th>No Master Entries</th></tr>
    <tr align="left"><th>GPFNo</th></tr>
      <%
      if(emp_avail_arr.size()!=0){
      
      for(int i=0;i<emp_avail_arr.size();i++){
      %>
    <tr>
     <td><%=emp_avail_arr.get(i)%></td>
    </tr>
      <%
      }
      }
      else
      {
      %>
      <tr><td>Nil</td></tr>
      <%
      }
      %>
	</table>
	</td>
  </tr>

 <!--  <tr>
  <td>
 <table cellspacing="3" cellpadding="2" border="0" width="100%" class="table">
 <tr class="tdH"><th>GPF option not Applicable</th></tr>
    <tr  class="tdH1" align="left"><th>GPFNo</th></tr>
      <%
      if(eligible_arr.size()!=0){
      for(int i=0;i<eligible_arr.size();i++){
      %>
      <tr>
      <td width="40%"><%=eligible_arr.get(i)%></td>
      </tr>
      <%
      }}
      else
      {
      %>
      <tr><td>Nil</td></tr>
      <%
      }
      %>
      
</table>
</td>
  </tr> -->
  
   <tr></tr>
  <tr></tr>
   <tr></tr>
  <tr></tr>
  <tr></tr>
  <tr></tr>
<tr>
<td align="center">
<table cellspacing="3" cellpadding="2" border="1" class="table">
 <tr class="tdH"><th colspan="10">Duplicate Entries</th></tr>
    <tr align="left">
    <th>GPFNo</th>
    <th>A/C Month&Year</th>
    <th>Relative Month& Year</th>
    <th>Accounting_Unit_Id</th>
    <th>Accounting Unit Name</th>
    <%int colsize=5;
  
        if(rel_arr.size()!=0){
    	if(rel_arr.get(0).equals("sub")){
    		colsize=colsize+3;%>
    <th>Sub Amount</th>
    <th>Ref Amount</th>
    <th>Arr Amount</th>
    <%} else{
    colsize=colsize+1;%>
    <th>Withdrawal Amount</th>
    <%} %>    
    <th>Updated By</th>
    <th>Row Id</th>
    </tr>
      <%
      int len=(Integer)(rel_arr.get(1));
    	 
      for(int i=2;i<rel_arr.size();i+=len){    	 
      %>
      <tr>
      <% for(int j=i;j<len+i;j++){ %>
      <td><%=rel_arr.get(j)%></td>
     <%} %>
      </tr>
      <%
      }
      }
      else{
      %>
          <tr>
           <% for(int j=0;j<colsize;j++){ %>
          <td>Nil</td>
          <%} %>
          </tr>
      <%
      }
      %>
      </table>
</td>
</tr>
<tr>
<td colspan="5" align="center">
<input type="button" name="exit" id="exit" value="Exit" onclick="javascript:calexit()"/>
</td>
</tr>
</table>
</div>
</form>
</body>
</html>