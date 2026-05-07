<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
   

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
  <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../scripts/GPF_Slip_Details.js"></script>
             <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript"
            src="../../../../../../org/Library/scripts/checkDate.js"></script>
             
           <link href="../../../../../../css/CalendarControl.css" rel="stylesheet"
          media="screen"/>
        
    <script type="text/javascript" src="../../scripts/CalendarControl.js"></script>
<script>
function checkNow()
{
	
	var dt=document.getElementById("date").value;
	var browser=navigator.appName;
	  
    var dd1=dt.split('/');
	  dt=dd1[1]+"/"+dd1[0]+"/"+dd1[2];
   	 var sel=new Date(dt);
    var from=new Date("04/01/2009");
	var to=new Date("03/31/2010");
	
	if((sel>=from)&&(sel<=to))
	{
		
		return true;
	}
	else
	{
		alert("Choose the date between '01/04/2009' and '31/03/2010'");
		return false;
	}
}
</script>
  
  <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  
<title>View Balance Details</title>
</head>
<body >  

<form name="frmEmployeeProfile" id="frmEmployeeProfile" action="../../../../../../ViewBalanceReport"  >
<%
java.util.Date d=new java.util.Date();

System.out.println("Current MM-->"+d.getMonth()+"Current Year-->"+(d.getYear()+1900));
int mth=d.getMonth()+1;
int year=(d.getYear()+1900);
/*HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());*/
String emp_id="11263";
%>
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">View Balance Details</th> </tr>
<!-- <tr class="table"> <td > Employee Id:</td> <td >  <input type="text" value="<%=emp_id%>" disabled="disabled"></input></td></tr> -->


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
                      <img src="../../../../../../images/c-lovi.gif" width="20"
                           height="20" alt="empList"
                           onclick="servicepopup();"></img>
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
<tr class="table"> <td >Date:(01/04/2009 to 31/03/2010)</td> 
<td >
 <input type="text" name="date" id="date"
                             maxlength="10" size="10"
                             onfocus="javascript:vDateType='3';"
                             onblur="return checkdt(this);"
                             onkeypress="return calins(event,this);"/>
                       
                      <img id="fromimg" src="../../../../../../images/calendr3.gif"
                           onclick=" showCalendarControl(document.frmEmployeeProfile.date);"
                           alt="Show Calendar"></img>

 </td></tr>
 <tr>
                    <td colspan="2" class="tdH">Report Output Format</td>
                  </tr>
                  <tr>
                    <td colspan="2" class="table" align="left">
                      
                        <input type="radio" name="optoutputtype" checked value="pdf"></input>PDF
                                                                         Format
                      
                    </td>
                  </tr>
                  <tr>
                    <td colspan="2" class="table" align="left">
                      
                        <input type="radio" name="optoutputtype" value="excel"></input>EXCEL
                                                                         Format
                      
                    </td>
                  </tr>
     
<tr class="table"><td colspan="2" align="center" >

<input type="submit" value="Submit" onclick="return checkNow();"></td ></tr>

</table>
</form>
</body>
</html>