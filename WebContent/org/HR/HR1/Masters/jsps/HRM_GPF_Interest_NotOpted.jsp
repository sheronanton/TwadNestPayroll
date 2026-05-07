<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>


<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<link href="../../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
<script type="text/javascript"
	src="../../EmployeeMaster/scripts/CalendarControl.js"></script>
    <script type="text/javascript"
           src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript"
	src="../../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"
	src="../scripts/HRM_GPF_Interest_NotOpted.js"></script>
<link href="../../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />


<title>PF INTEREST NOT OPTED
		DETAILS</title>
</head>
<body onload="callServer('Get','null')">
<%
   ArrayList fin_year_lst=new ArrayList();
     String dateStr="";
  try{
	  FileRead_Bean r=new FileRead_Bean();
	  
	    fin_year_lst=r.getSlipYear_temp();
	   
	  HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    DateFormat dateFormat= new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date= new java.util.Date();
       dateStr= dateFormat.format(date);
    }
    catch(Exception e)
    {
    e.printStackTrace();
    }
   
  %>
<form name="CadreForm" id="CadreForm">
<table cellspacing="2" cellpadding="3" border="1" width="75%"
	align="center">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>GPF INTEREST NOT OPTED
		DETAILS</strong></div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">GPF No</div>
		</td>
		<td>
		<div align="left"><input type="text" name="gpfname" id="gpfname"
			 onblur="getgpf()" /><img
			src="../../../../../images/c-lovi.gif" width="20" height="20"
			alt="empList" onclick="servicepopup1();"></img></div>
		</td>
	</tr>
	<tr class="table">
		<td align="left">Employee Name</td>
		<td align="left"><input type="text" name="emp_name" id="emp_name"
			disabled="disabled" /></td>
	</tr>
	<tr class="table">
		<td align="left">Designation</td>
		<td align="left"><input type="text" name="designame" id="designame"
			disabled="disabled" /></td>
	</tr>
	<tr class="table">
		<td align="left">Office Name</td>
		<td align="left"><input type="text" name="off_name" id="off_name"
			disabled="disabled" /></td>
	</tr>
	<tr class="table">

		<td>
		<div align="left">Financial Year</div>
		</td>
		<td>
		<div align="left"><select name="fin_year" id="fin_year">
			<option value="0">--Select Financial Year--</option>
			<%try
                 {
                 for(int j=0;j<fin_year_lst.size();j++)
              { %>
			<option value="<%=(String)fin_year_lst.get(j)%>"><%=(String)fin_year_lst.get(j)%>
			</option>
			<%  }
                 
  }
catch(Exception e)
{
System.out.println(e);
}

                 
              %>
		</select></div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Date Of Request <font color="#e70000"> </font>(dd/mm/yyyy)
		<font color="#e70000">*</font></div>
		</td>
		<td>
		<div align="left"><input type="text" name="dateofreq"
			id="dateofreq" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);" 
			
                       />
		<img id="fromimg" src="../../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.CadreForm.dateofreq);"
			alt="Show Calendar"></img></div>
		</td>
	</tr>


	<tr>
		<td colspan="2" class="table"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></td>
	</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="75%"
	align="center">
	<tr>
		<td class="table">Existing Details</td>
	</tr>
</table>

	<div id="tblList" >
		<!-- 
          -->
	</div>



</form>
</body>
</html>