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
var http = getHTTPObject();
function getHTTPObject() {
	if (typeof XMLHttpRequest != 'undefined') {
	return new XMLHttpRequest();
	}
	try {
	return new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
	try {
	return new ActiveXObject("Microsoft.XMLHTTP");
	} catch (e) {}
	}
	return false;
	}

function handleHttpResponse() {

	if (http.readyState == 4) {
		
		alert("GPF Interest ReCalculated Successfully");
		
	
	
	}
	}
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
		//alert('calling');
		var url = "../../../../../GPF_Interest_Recalculation?fin_year="+fin_year+"&gpf_no="+gpf_no;
		http.open("GET", url, true);
		http.onreadystatechange = handleHttpResponse;
		http.send(null);
	}
}
</script>

  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  
<title>GPF Interest Recalculation(Full)</title>
</head>
<body >  

<form name="frmEmployeeProfile" id="frmEmployeeProfile" action=""  >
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
<th align="center" colspan="2">GPF Interest Recalculation(Full)</th> </tr>

 <tr class="table">
                  <td>
                    <div align="left">GPF No</div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId1" maxlength=5
                           id="txtEmpId1" onchange="callServer('Existg','null')"
                           onkeypress="return  numbersonly1(event,this)"/><input tabindex="1"
                                                                                 type="HIDDEN"
                                                                                 name="EmpId"
                                                                                 id="EmpId"/>
                      <img src="../../../../../images/c-lovi.gif" width="20" height="20" onclick="servicepopup();"></img>
                   </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                      <font color="#808080">Employee Name</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtEmployee" id="txtEmployee"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"
                             maxlength="60" size="40" disabled="disabled"/>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                      <font color="#808080">Employee Id</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtGpf" id="txtGpf"
                             maxlength="10" size="10" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
                             <input type="hidden" name ="gpf">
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

<tr class="table" ><td align="center" >
<td colspan="3">

<input type="button" value="Submit" onclick="fun();"/>
</td ></tr>

</table>
</form>
</body>
</html>