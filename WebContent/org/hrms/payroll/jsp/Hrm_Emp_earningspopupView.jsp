<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<html>
  <head>
    <script type="text/javascript"
            src="../../../Library/scripts/jquery.js"></script>
                                      <script type="text/javascript">
                          
$(function(){

   $.superbox.settings = {
    closeTxt: "Close",
    loadTxt: "Loading...",
    nextTxt: "Next",
    prevTxt: "Previous"
   };
   $.superbox();
  });
  
</script>
            <link href="../../../../css/jquery.superbox.css" rel="stylesheet"
         media="all"/>
                 <script type="text/javascript"
            src="../../../Library/scripts/jquery.superbox.js"></script>
  
  
  
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>Selection of Employee</title>
   
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
         

             
            
      

   
                   
    <script type="text/javascript" src="../script/EmpSelectionPopupforOffice.js">
    
    </script>
     <script type="text/javascript"
	src="../script/Hrm_Emp_monthly_earnings_Validation_JS.js"></script>
	
    <link href="../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>


                
          
          
  </head>
  <body onload="LoadEarningsView();"><form name="HRM_EmpSearch" id="HRM_Empdeduction_updation">
      <p>
        <%
  
   Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  
  
  try
  {
  
           LoadDriver driver = new LoadDriver();
			connection=driver.getConnection();
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  
  %>
      </p>
      <p>&nbsp;</p>
      <table border="0" width="80%" align="center" style="border-collapse: collapse">
       <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Monthly Earnings  View </strong>
              </div>
            </td>
          </tr>
      
        <tr>
          <td>
            <div align="center">
              <table cellspacing="2" cellpadding="3" border="1" width="100%"  style="border-collapse: collapse">
               <tr class="tdH">
	<td colspan="5" >Employee  Details</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2"> Employee Id</td> 
	<td align="left" colspan="3">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5"  onblur="emp_check();" value="<%=request.getParameter("empId") %>" readonly="readonly"></input>    
		  <input type="hidden" name="salary_year" id="salary_year"   value="<%=request.getParameter("salary_year") %>" /> 
		  	  <input type="hidden" name="salary_month" id="salary_month"   value="<%=request.getParameter("salary_month") %>" /> 
		  	  <input type="hidden" name="breakupno" id="breakupno"   value="<%=request.getParameter("breakupno") %>" /> 
		  	              
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Employee Name</td> 
	<td align="left" colspan="3">
		    <input type="text" name="emp_name" id="emp_name" readonly="readonly"></input>        
                        
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Designation</td> 
	<td align="left" colspan="3"><input type="text" id="desg_name" name="desg_name" readonly="readonly" /></td>
</tr>
     <tr  class="table">
	<td align="left" colspan="2">Pay Band</td> 
	<td align="left" colspan="3"><input type="text" id="pay_band" name="pay_band" readonly="readonly" /></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Grade Pay</td> 
	<td align="left" colspan="3"><input type="text" id="grade_pay" name="grade_pay" readonly="readonly" /></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">HRA Code</td> 
	<td align="left" colspan="3"><input type="text" id="hra_code" name="hra_code" readonly="readonly" /></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">CCA Code</td> 
	<td align="left" colspan="3"><input type="text" id="cca_code" name="cca_code" readonly="readonly" /></td>
</tr>         
              </table>
               
              
               
              <table align="center" cellspacing="3" cellpadding="2" border="1" style="border-collapse: collapse"
                     width="100%">
                <tr class="tdH">
                  <td>
                   <br>
                   <br></br>
                  </td>
                </tr>
                 <div style="display:none" id="showearningsdata">
</div>
              </table>
            </div>
          </td>
        </tr>
      </table>
    </form></body>
</html>