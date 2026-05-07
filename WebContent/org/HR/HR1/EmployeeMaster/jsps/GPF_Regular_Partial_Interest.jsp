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
             
    <script type="text/javascript" src="../scripts/GPF_Transaction_Validation.js">  </script>
         

            <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
 
<script>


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

	var http = getHTTPObject();



	
	function handleHttpResponse() {

	
	if (http.readyState == 4) {
		document.body.style.cursor = "default";
		
		document.getElementById("PHPDATA").innerHTML="";
		alert("GPF Partial Interest Calculation completed");
			//document.Hrm_TransJoinForm.show.disabled=false;
			document.frmEmployeeProfile.pa.disabled=true;
			document.frmEmployeeProfile.ViewReginterest.disabled=false;
			document.frmEmployeeProfile.ViewImpinterest.disabled=false;
	//var temp ="I am stephan";
	
	}else{
		document.body.style.cursor = "wait";
		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../../images/loading_bar.gif /></td></tr></table>";
		document.getElementById("PHPDATA").innerHTML=temp;
		document.frmEmployeeProfile.ViewReginterest.disabled=true;
			document.frmEmployeeProfile.ViewImpinterest.disabled=true;
			document.frmEmployeeProfile.pa.disabled=true;
		}
	}


	function LoadData(){
		//alert('load data');
		var gpf_no=document.frmEmployeeProfile.txtEmpId1.value;
		var fin_year=document.frmEmployeeProfile.fin_year.value;
		var int_date=document.frmEmployeeProfile.int_date.value;
		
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
		document.frmEmployeeProfile.pa.disabled=true;
		//alert('going to java');
		//enablesubmit();
	//	if(stat=="failure");
		//{
		//return;
		//}
	var url = "../../../../../GPF_Regular_Partial_Interest?fin_year="+fin_year+"&gpf_no="+gpf_no+"&int_date="+int_date;
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
		}
	}
</script>

  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  
<title>GPF Partial Interest- Retired</title>
</head>
<body >  

<form name="frmEmployeeProfile" id="frmEmployeeProfile" action=""  >
<%

ArrayList fin_year_lst=new ArrayList();
fin_year_lst=r.getSlipYear();
/*HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());*/
String emp_id="11263";
%>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">GPF Partial Interest- Retired</th> </tr>

 <tr class="table">
                  <td>
                    <div align="left">GPF No</div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId1" maxlength=5
                           id="txtEmpId1" onblur="partial();"
                           onkeypress="return  numbersonly1(event,this)"/><input tabindex="1"
                                                                                 type="HIDDEN"
                                                                                 name="EmpId"
                                                                                 id="EmpId"/>
                     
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
                    <div align="left">
                      <font color="#808080">Interest to be Calculate Date</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="int_date" id="int_date"
                             maxlength="10" size="10" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
                             
                    </div>
                  </td>
                </tr>
<tr class="table">
                  <td>
                    <div align="left">
                      <font color="#808080">Financial Year</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                    <select name="fin_year" id="fin_year" onchange="enablesubmit()">
                    <option value="0">--Select--</option>
                    </select>
                <!--       <input type="text" name="fin_year" id="fin_year"
                             maxlength="10" size="10" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>--> 
                             
                    </div>
                  </td>
                </tr>


<tr class="table" >
<td colspan="3" align="center">

<input type="button" id="pa" name="pa" value="Submit" onclick="LoadData();"/>
<input type="button" id="ViewReginterest" name="ViewReginterest" value="View Regular Interest" onclick="viewReginterest()" disabled/>
<input type="button" id="ViewImpinterest" name="ViewImpinterest" value="View Impound Interest" onclick="viewImpinterest()" disabled/>
</td ></tr>

</table>
 <div id="PHPDATA" > </div>
</form>

</body>
<script>
 var stat,interest;
function enablesubmit()
{

var fin_year=document.frmEmployeeProfile.fin_year.value;
var gpfNo=document.frmEmployeeProfile.txtEmpId1.value;
var url = "../../../../../GPF_Regular_Partial_Interest?checkInterestRate=yes&finYear="+fin_year+"&gpfNo="+gpfNo;
	http.open("GET", url, true);
	http.onreadystatechange = InterestResponse;
	http.send(null);

}
function InterestResponse()
{

 if(http.readyState==4)
        { 
        	
            if(http.status==200)
            {  
           // alert(http);
            	   var baseResponse=http.responseXML.getElementsByTagName("response")[0];
            	    stat=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	   
            	   if(stat=="Interestsuccess")
            	   {
            	   document.getElementById("pa").disabled=false;
            	   interest=baseResponse.getElementsByTagName("interest")[0].firstChild.nodeValue;
            	    if(interest=="Calculated")
            	   {
            	    document.getElementById("ViewReginterest").disabled=false;
            	     document.getElementById("ViewImpinterest").disabled=false;
            	      interest=baseResponse.getElementsByTagName("Validated")[0].firstChild.nodeValue;
            	      if(interest=="Validated")
            	   {
            	   alert("Proceeding process Completed for Particular GpfNo & Financial Year");
            	    document.getElementById("pa").disabled=true;
            	   }
            	   }
            	   }
            	   else 
            	   {
            	   alert("Interest rate not found for Particular Financial year");
            	   document.getElementById("pa").disabled=true;
            	   return;
            	   }
            	   }
            	   }
}
function viewReginterest()
{
var fin_year=document.frmEmployeeProfile.fin_year.value;
var gpfNo=document.frmEmployeeProfile.txtEmpId1.value;
 window.open("../../../../../org/HR/HR1/EmployeeMaster/jsps/View_Partial_Interest_Balance.jsp?gpf_no="+gpfNo+"&fin_year="+fin_year);
  document.getElementById("ViewReginterest").disabled=false;
  document.getElementById("ViewImpinterest").disabled=false;
}
function viewImpinterest()
{
var fin_year=document.frmEmployeeProfile.fin_year.value;
var gpfNo=document.frmEmployeeProfile.txtEmpId1.value;
 window.open("../../../../../org/HR/HR1/EmployeeMaster/jsps/View_Impound_Partial_Interest_Bal.jsp?gpf_no="+gpfNo+"&fin_year="+fin_year);
  document.getElementById("ViewReginterest").disabled=false;
  document.getElementById("ViewImpinterest").disabled=false;
}
</script>
</html>