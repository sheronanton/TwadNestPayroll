<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
   <jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="java.util.Date"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
  <script type="text/javascript" src="../scripts/GPF_Slip_Details.js"></script>
  <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
   
             <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
             
    
         

            <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
 
<script>
function fun()
{
	
	var gpf_no=document.frmEmployeeProfile.txtEmpId1.value;
	var fin_year=document.frmEmployeeProfile.fin_year.value;
	
	if(gpf_no=="")
	{
		alert("Enter GPF No");
	}
	else if(fin_year==0)
	{
		alert("Select Financial Year");
	}
	else
	{
	window.open("View_Interest_Balance.jsp?gpf_no="+gpf_no+"&fin_year="+fin_year);
	}
}
function check(){
var gpf_no=document.frmEmployeeProfile.txtEmpId1.value;
var gpf_no2=document.frmEmployeeProfile.txtEmpId2.value;
	var fin_year=document.frmEmployeeProfile.fin_year.value;
	if(gpf_no=="")
	{
		alert("Enter Range From(GPF No)");
		document.frmEmployeeProfile.txtEmpId1.focus();
		return false;
	}
	else if(gpf_no2=="")
	{
		alert("Enter Range To(GPF No)");
		document.frmEmployeeProfile.txtEmpId2.focus();
		return false;
	}
	else if(parseInt(gpf_no2)<parseInt(gpf_no)){
	alert("Range TO(GPF No) Should be Greater than or Equal to Range From(GPF No)");
	document.frmEmployeeProfile.txtEmpId2.focus();
	return false;
	}
	else if((parseInt(gpf_no2)-parseInt(gpf_no))>200){
	alert("Range Should not exceed 200 - Speed Process");
	document.frmEmployeeProfile.txtEmpId2.focus();
	return false;
	}
	else if(fin_year==0)
	{
		alert("Select Financial Year");
		document.frmEmployeeProfile.fin_year.focus();
		return false;
	}
	return true;
}
</script>

  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  
<title>View Regular(Full) Interest Details</title>
</head>
<body >  

<form name="frmEmployeeProfile" id="frmEmployeeProfile" action="../../../../../view_regular_interest_serv" method="post" onsubmit="return check()" >
<%

ArrayList fin_year_lst=new ArrayList();
fin_year_lst=r.getSlipYear_temp();
/*HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());*/
String emp_id="11263";
%>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">View Regular(Full) Interest Details</th> </tr>

 <tr class="table">
                  <td>
                    <div align="left">Range From (GPF No) </div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId1" maxlength=5
                           id="txtEmpId1"
                           onkeypress="return  numbersonly1(event,this)"/><input tabindex="1"
                                                                                 type="HIDDEN"
                                                                                 name="EmpId"
                                                                                 id="EmpId"/>
                      
                   </div>
                  </td>
                </tr>
                
        <tr class="table">
                  <td>
                    <div align="left">Range To (GPF No)</div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId2" maxlength=5
                           id="txtEmpId2"
                           onkeypress="return  numbersonly1(event,this)"/><input tabindex="1"
                                                                                 type="HIDDEN"
                                                                                 name="EmpId2"
                                                                                 id="EmpId2"/>
                      
                   </div>
                  </td>
                </tr>        

<tr class="table">
          
          <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
                <select name="fin_year" id="fin_year" onchange="getAccountUnit()">
                  <option value=0>--Select Financial Year--</option>
                 <%
                 for(int j=0;j<fin_year_lst.size();j++)
              { %>
                  <option value="<%=(String)fin_year_lst.get(j)%>">
                    <%=(String)fin_year_lst.get(j)%>
                  </option>
                  <%  }
              %>
                </select>
              </div>
            </td>
          </tr>
<tr class="table">
		<td align="center">Report&nbsp;Type</td>
		<td align="left"><select name="cmbReportType">
			<option value="PDF" selected="selected">PDF</option>
			<option value="EXCEL">EXCEL</option>
			<!--  <option value="TXT">TXT</option>-->
			<option value="HTML">HTML</option>
		</select></td>
	</tr>
<tr class="table" >
<td colspan="2" align="center">

<input type="submit" value="Submit"/>
</td ></tr>

</table>
</form>
</body>
</html>