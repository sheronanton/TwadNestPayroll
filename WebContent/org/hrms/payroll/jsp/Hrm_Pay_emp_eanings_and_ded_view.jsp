<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<html>
  <head>

            
   <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>

 <script type="text/javascript"
	src="../../../Library/scripts/jquery.superbox-min.js"></script>

	
 <script type="text/javascript"
	src="../../../Library/scripts/jquery.superbox.js	"></script>
	 <link href="../../../../css/jquery.superbox.css" rel="stylesheet" media="screen"/>
 
<script>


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
  
  
  
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>Selection of Employee</title>
   
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
         

             
            
      

   
                   
    <script type="text/javascript" src="../script/EmpSelectionPopupforOffice.js">
    
    </script>
     <script type="text/javascript"
	src="../script/Hrm_Pay_Bill_Employee_View_JS.js"></script>
	
    <link href="../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>


                
          
          
  </head>
  <body onload="loadMonth1();"><form name="HRM_EmpSearch" id="HRM_Empdeduction_updation">
      <p>
        <%
  
   Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  
      Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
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
      <table border="0" width="80%" align="center">
        <tr>
          <td>
            <div align="center">
              <table cellspacing="2" cellpadding="3" border="1" width="100%" style="border-collapse: collapse">
               <tr class="tdH">
	<td colspan="5" >Employee  Details</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2"> Employee Id</td> 
	<td align="left" colspan="3">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5"  onblur="empnameshow();"  ></input>    
            
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Employee Name</td> 
	<td align="left" colspan="3">
		    <input type="text" name="emp_name" id="emp_name" disabled="disabled"></input>        
                        
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Designation</td> 
	<td align="left" colspan="3"><input type="text" id="desg_name" name="desg_name" disabled="disabled" /></td>
</tr>
            <tr  class="table">
	<td align="left" colspan="2"> Salary Year &amp; Month</td> 
	<td align="left" colspan="3">
		   		  <input type="text" size=5 maxlength=4 name="salary_year" id="salary_year"   value="<%=year %>" onblur="loadMonth1()"/> 
		  	  <select name="salary_month" id="salary_month"    onchange="LoadEarnings();">
		  	  <option value="0">--Select Month--</option>
		  	  </select>  
                        
	</td>
</tr>  
              </table>
               
              
               
              <table align="center" cellspacing="3" cellpadding="2" border="1" style="border-collapse: collapse"
                     width="100%">
                <tr class="tdH">
                  <td align="center">
              <input type="button" value="Clear" onclick="javascript:location.reload(true)"></input>
              <input type="button" value="Exit" onclick="window.close()"></input>
                  </td>
                </tr>
                 <div style="display:none" id="showdata">
</div>
              </table>
            </div>
          </td>
        </tr>

      </table>
    </form></body>
</html>