<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Closure of Absconding from Duty Validate</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/HRM_leave_absconding_add.js"></script>
</head>
<script type="text/javascript">

</script>


<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null;;
  
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="";
    int count=0;
	        try
	            {
	        	LoadDriver load = new LoadDriver();
             	connection = load.getConnection();
				request.getSession(false);
	              try
	              {
	        user_session=request.getSession(false);

			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();

	              
	              Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
	              connection.clearWarnings();
	            
	              }
	              catch(SQLException e1)
	              {
					 System.out.println("Exception in creating statement:"+e1);
	              }          
	           }
	          catch(Exception e1)
	          {
	             System.out.println("Exception in openeing connection:"+e1);
	          }
	          
	          
	            try
 			   {
            Pstmt2.setInt(1,emp_code);
            results=Pstmt2.executeQuery();
                 if(results.next())
                 {
                    offid=results.getInt("OFFICE_ID");
                    offname=results.getString("office_name");
                
                 }
            results.close();
            Pstmt2.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
<form id="leave_absconding" name="leave_absconding" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH">Closure of Absconding from Duty Validate</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td class="table" style="width: 374px">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
     
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="getEmployee()"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">
		
                              
			
			</td>
			</tr>
			 
			  
			  <tr> <td class="table" style="width: 208px">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Absconding Report Details</th>
          </tr>
            <tr>
			 <td class="table" style="width: 251px">Absconding Report ID</td>
			<td class="table" style="width: 437px">
				<select name="Rep_id" id="Rep_id" style="width: 105px;" onchange="updateAbscondingReportDetail()">
					<option value="select">select</option>
				</select>
			</td>
			</tr>
			<tr>
			 <td class="table" style="width: 251px">Date from Which Employee is on unauthorised Absent</td>
			<td class="table" style="width: 437px">  <input maxlength="10" name="absent_date" id="absent_date" size="10"  disabled="disabled"> </td>
			</tr>
			 <tr>
			 <td class="table" style="width: 251px">Last Working Office </td>
			<td class="table" style="width: 437px">
			  <input maxlength="10" name="last_office" id="last_office" size="10" onblur='getoffice()' onkeypress="return numbersonly1(event,this)" disabled="disabled"> <input type="text" name="officename" id="officename" disabled=disabled size="30">  </td> 
			</tr>
			
			  <tr> <td class="table">Reporting Authority Name</td>
			      <td class="table"> 
			    <input maxlength="21" name="auth_name" id="auth_name" size="15"  disabled="disabled"> 
			       </td> 
			 </tr>

			  <tr>
			 <td class="table">Reporting Authority Designation</td>
			<td class="table">  
			 <input maxlength="21" name="auth_desig" id="auth_desig" size="15" disabled="disabled" > 
			 </td>
			</tr> 
			 <tr> 
			 <td class="table">Reporting Date</td>
			<td class="table"><input maxlength="10" name="rep_date" id="rep_date" size="10" style="width: 129px"  onkeypress="return calins(event,this);" disabled="disabled">  </td>
			</tr> 
		
			  <tr> <td class="table">Remarks</td>
			<td class="table"> <textarea rows=3 cols=50 name="remarks" id="remarks" onkeypress="return noEnter(event)"  disabled="disabled"></textarea></td>
			</tr>
			  <tr>
			    <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Absconding Report Closure Details</th>
			  </tr>  
		   	<tr> <td class="table">Date Reported for duty</td>
			      <td class="table"> 
			    <input maxlength="10" name="duty_rep_date" id="duty_rep_date" size="10" onkeypress="return calins(event,this);"  onblur="if(checkcurdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.duty_rep_date);" alt="Show Calendar" />
			    <input name="joinSession" id="joinSession1" value="fn" type="radio" checked="checked">FN
			    <input name="joinSession" id="joinSession2" value="an" type="radio">AN 
			    </td> 
			 </tr>

			  <tr>
			 <td class="table">No. of days treated as duty</td>
			<td class="table">  
			 <input maxlength="3" name="days_duty" id="days_duty" size="3" maxlength="3" onkeypress="return numbersonly1(event,this)" onblur="days_count()"> 
			  <input maxlength="10" name="DUTY_DATE_FROM" id="DUTY_DATE_FROM" size="10" onkeypress="return calins(event,this);"  onblur="if(checkfromdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.DUTY_DATE_FROM);" alt="Show Calendar" />
			 </td>
			</tr> 
			  <tr>
			 <td class="table">No. of days treated as EL</td>
			<td class="table">  
			 <input maxlength="21" name="EL_days" id="EL_days" size="15" maxlength="3" onkeypress="return numbersonly1(event,this)"> 
			 <input maxlength="10" name="EL_DATE_FROM" id="EL_DATE_FROM" size="10" onkeypress="return calins(event,this);"  onblur="if(checkfromdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.EL_DATE_FROM);" alt="Show Calendar" />
			 </td>
			</tr> 
			  <tr>
			 <td class="table">No. of days treated as EOLPA</td>
			<td class="table">  
			 <input maxlength="21" name="EOLPA_days" id="EOLPA_days" size="15"  maxlength="3" onkeypress="return numbersonly1(event,this)"> 
			  <input maxlength="10" name="EOLPA_DATE_FROM" id="EOLPA_DATE_FROM" size="10" onkeypress="return calins(event,this);"  onblur="if(checkfromdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.EOLPA_DATE_FROM);" alt="Show Calendar" />
			 </td>
			</tr> 
			  <tr>
			 <td class="table">No. of days treated as Loss of pay</td>
			<td class="table">  
			 <input maxlength="21" name="LOP_days" id="LOP_days" size="15"  maxlength="3" onkeypress="return numbersonly1(event,this)"> 
			   <input maxlength="10" name="LOP_DATE_FROM" id="LOP_DATE_FROM" size="10" onkeypress="return calins(event,this);"  onblur="if(checkfromdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.LOP_DATE_FROM);" alt="Show Calendar" />
			 </td>
			</tr> 
			  <tr>
			 <td class="table">Remarks</td>
			<td class="table">  
			 <input maxlength="30" name="clos_remarks" id="clos_remarks" size="15"  maxlength="3" onkeypress="return noEnter(event)"> 
			 </td>
			</tr> 
			  <tr>
			 <td class="table">Approving Authority Name</td>
			<td class="table">  
			 <input maxlength="21" name="app_auth" id="app_auth" size="15" maxlength="3" onkeypress="return noEnter(event)"> 
			 </td>
			</tr> 
			  <tr>
			 <td class="table">Approving Authority Designation</td>
			<td class="table">  
			 <input maxlength="21" name="app_desig" id="app_desig" size="15"  maxlength="3" onkeypress="return noEnter(event)"> 
			 </td>
			</tr> 
			<tr>
            <td class="table" colspan="4" align="center" >  
            	<input type="hidden" name="Add"  id="Add" value="Add" onclick="callServer('Add')">
            <input type="hidden" name="Update"  id="Update" value="Update" onclick="callServer('Update')">
      			<input type="hidden" name="Delete"  id="Delete" value="Delete" onclick="callServer('Delete')">
      			<input type="button" name="validate"  id="validate" value="Validate" onclick="callServer('validate')">      			
       			<input type="button" name="clear" id="clear" value="Clear" onclick="Clear()">      
            	<input type="button" name="Cancel" id="Cancel" value="Cancel" onclick="self.close()">            	
            </td>
          </tr>        
          
          
  </table>
  </form>
  
  <br>

</body>
</html>