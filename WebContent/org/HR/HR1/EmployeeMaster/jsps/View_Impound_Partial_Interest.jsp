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
var gpf_no;
function view_partial(){
	xmlhttp=getxmlhttpObject();
	    gpf_no=document.getElementById("txtEmpId1").value;
	   
	   if(gpf_no==""){
		 alert('Enter GPF No');  
	   }else{
	   
       url="../../../../../GPF_Subscription.view?command=get&gpf_no="+gpf_no;
       url=url+"&sid="+Math.random();
       xmlhttp.open("GET",url,true);
      xmlhttp.onreadystatechange=stateChan;
       xmlhttp.send(null); 
	   }
}
function stateChan()
{
 if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
	response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;

            if(command=="get")
            {
            	if(flag=='success')
                {
                  
                    var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                    var d_id=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
                    var dob=response.getElementsByTagName("date_of_birth")[0].firstChild.nodeValue;
                    var gpfno=response.getElementsByTagName("gpf_no")[0].firstChild.nodeValue;
                    var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                    document.getElementById("txtEmployee").value=empname;
                  //  document.getElementById("txtDOB").value=dob;
                    document.getElementById("txtGpf").value=gpfno;
                  //  document.getElementById("designation").value=d_id;
                   // document.getElementById("txtEmpId").value=emp_id;
 getFinancialYear(gpf_no);
                    //checkgpf();   
                }
                else
                    {
                	alert('GPF No Does not Exist');
                	document.getElementById("txtGpfNo").value="";
                    }
            }
            }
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
	window.open("View_Impound_Partial_Interest_Bal.jsp?gpf_no="+gpf_no+"&fin_year="+fin_year);
	}
}
function getFinancialYear(par_gpfno)
{
	
	var url="../../../../../GPF_Transaction_Validation?command=FinancialYear_partial&gpf_no="+par_gpfno;
	 url=url+"&sid="+Math.random();
	 //alert(url);
    xmlhttp.open("GET",url,true);
    xmlhttp.onreadystatechange=showFinancial;
    xmlhttp.send(null); 
}
function showFinancial()
{
	 if(xmlhttp.readyState==4)
	    {
	    	
	       if(xmlhttp.status==200)
	       {	
	    	   response=xmlhttp.responseXML.getElementsByTagName("response")[0];
	           
	            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
	          
	            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            if(flag=='success')
                {
	            	 document.getElementById('fin_year').length = 1;
	            	var loadedMasterForm=response.getElementsByTagName("record")[0];
	            	
	            	var recordLength=loadedMasterForm.childNodes.length;
	            	
	            	for ( var y = 0; y <recordLength; y++) {
	            		var financialyear=loadedMasterForm.getElementsByTagName("year")[y].firstChild.nodeValue;
	            		var opt = document.createElement("option");
	            		 opt.setAttribute('value',financialyear);
	            		 opt.innerHTML =financialyear;
	            		 document.forms["frmEmployeeProfile"].elements["fin_year"].appendChild(opt);
	            	}
                }
                else if(flag=='noData'){
               alert("Data Not Found");
               document.getElementById("txtEmpId1").value=""; 
               document.getElementById("txtEmployee").value="";
               document.getElementById("txtGpf").value="";
               document.getElementById('fin_year').length = 1;
               document.getElementById("txtGpfNo").value="";
              }
               else if(flag=='failure'){
               document.getElementById("txtEmpId1").value=""; 
               document.getElementById("txtEmployee").value="";
               document.getElementById("txtGpf").value="";
               document.getElementById('fin_year').length = 1;
               alert("Process Failed");
               document.getElementById("txtGpfNo").value="";
                }
	    	   
	       }
	    }
}
</script>

  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  
<title>View Impound Partial Interest Details</title>
</head>
<body >  

<form name="frmEmployeeProfile" id="frmEmployeeProfile" action=""  >
<%


/*HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());*/
%>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">Impound Partial Interest Details</th> </tr>

 <tr class="table">
                  <td>
                    <div align="left">GPF No</div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId1" maxlength=5
                           id="txtEmpId1" onblur="view_partial();"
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
               <select name="fin_year" id="fin_year">
                    <option value="0">--Select--</option>
                    </select>
              </div>
            </td>
          </tr>

<tr class="table" >
<td colspan="3" align="center">

<input type="button" id="pa" value="Submit" onclick="fun();"/>
</td ></tr>

</table>
</form>
</body>
</html>