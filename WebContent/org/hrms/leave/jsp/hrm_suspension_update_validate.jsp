<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ page import="Servlets.HR.HR1.Leave.Servlets.LeaveCommonBean" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Details of Suspended from Duty - Update/Validate</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
<jsp:useBean id="suspension" scope="request" class="Servlets.HR.HR1.Leave.Servlets.LeaveCommonImpl" />
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script> 
<script type="text/javascript" src="../script/comJS.js"></script> 
<script type="text/javascript" src="../script/hrm_suspension.js"></script>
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
<form id="suspension" name="suspension" method="get">
		<table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH">Details of Suspended from Duty - Update/Validate</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr> 
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4">            
            </td>
          </tr>
          <tr>
            <td class="table"> Office Name</td>
            <td class="table" style="width: 374px">
	            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled">
	        </td>         
          </tr>
          <tr>
          		<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Accounting Details</th>
          </tr>
       		<tr>     
				<td class="table">Accounting unit</td>				
				<td class="table">				
					<select name="accountUnit" id="accountUnit" style="width: 32%;" onchange="getAccountingOffice()">
						<option value="select">Select</option>
						<%List<LeaveCommonBean> list=suspension.list(offid);
							for(LeaveCommonBean d:list){%>
							<option value="<%=d.getId()%>"><%=d.getName()%></option>
						<%} %>
					</select>
				</td>
			</tr>		  
			<tr> 
				<td class="table" style="width: 208px">Accounting for office</td>
				<td class="table">
					<select name="accountingOffice" id="accountingOffice" style="width: 32%;" onchange="getPaybillgroup()">
						<option value="select">Select</option>
					</select>  
				</td>
			</tr>
			<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Salary Bill Details</th>
          	</tr>            
			<tr>
				<td class="table" style="width: 251px">
					Pay Bill Group
				</td>
				<td class="table" style="width: 437px">					
					<select name="billGroups" id="billGroups" style="width: 32%;" onchange="listUser()">
						<option value="select">Select</option>
					</select> 
				</td>
			</tr>
          	<tr>
          		<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          	</tr>          	
       		<tr>
			 	<td class="table">Employee Name</td>
				<td class="table">
					<select name="eid" id="eid" style="width: 32%;" onchange="getSuspensionId()">
						<option value="select">Select</option>
					</select>
				</td>  
			</tr>				
			<tr>
				<td class="table">Designation</td>
				<td class="table">
					<input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> 
				</td>
			</tr>				    
			<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Suspension Report Details</th>
          	</tr>
          	<tr>
          		<td class="table">Suspension Report Id</td>
          		<td class="table">
          			<select name="suspensionReportId" id="suspensionReportId" style="width: 32%;" onchange="suspensionDetails()">
          			<option value="select">Select</option>
          			</select>          			
          		</td>
          	</tr>			
			<tr> 
				<td class="table" style="width: 251px">Date from Which Employee is on suspended</td>
			    <td class="table"> 
			    	<!--<input maxlength="10" name="absent_date" id="absent_date" size="10"   onkeypress="return calins(event,this);"  onblur="if(mycheckcurdt(this)==true) return mycheckdt(this);"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.suspension.absent_date);" alt="Show Calendar"/> 
			    -->
			    <input maxlength="10" name="fromdathidd" id="fromdathidd" size="10"   onkeypress="return calins(event,this);"  onblur="if(mycheckcurdt(this)==true) return mycheckdt(this);"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.suspension.fromdathidd);" alt="Show Calendar"/>
			    </td> 
			 </tr>
			 <tr> 
				<td class="table" style="width: 251px">Suspended to date</td>
			    <td class="table"> 
			    	<input maxlength="10" name="suspen_date" id="suspen_date" size="10"   onkeypress="return calins(event,this);"  onblur="if(checkfromdt(this)==true) return checkdt(this);"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.suspension.suspen_date);" alt="Show Calendar"/> 
			    </td> 
			 </tr>
			 <tr>
			 	<td class="table">Last Working Office </td>
				<td class="table">  
			 		<input maxlength="10" name="last_office" id="last_office" value="<%=offid%>" size="10" onkeypress="return numbersonly1(event,this)" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();"> <input name="officename" id=officename" value="<%=offname%>" disabled=disabled size=30>
			 	</td>
			</tr>
			<tr> 
			 	<td class="table">Reporting Authority Name</td>
				<td class="table">
					<input maxlength="21" name="auth_name" id="auth_name" size="15" >
				</td>
			</tr> 
			 <tr> 
			 	<td class="table">Reporting Authority Designation</td>
				<td class="table">
					<input maxlength="21" name="auth_desig" id="auth_desig" size="15" >
				</td>
			</tr>
			<tr> 
			 	<td class="table">SUBSISTENCE ALLOWANCE</td>
				<td class="table">
					<input type="radio" name="subAllow" id="subAllow1" value="50" checked="checked">50%
					<input type="radio" name="subAllow" id="subAllow2" value="75">75%
				</td>
			</tr>
			<tr> 
			 	<td class="table">Reporting Date</td>
				<td class="table">
					<input maxlength="10" name="rep_date" id="rep_date" size="10" style="width: 129px"  onkeypress="return calins(event,this);"  onblur="if(mycheckcurdt(this)==true)return mycheckdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.suspension.rep_date);" alt="Show Calendar" />
				</td>
			</tr>						 		
			<tr> 
				<td class="table">Remarks</td>
				<td class="table">					
					<textarea rows=3 cols=50 name="remarks" id="remarks" onkeypress="return noEnter(event)"></textarea>
				</td>
			</tr>		 
			<tr>
            <td class="table" colspan="4" align="center" >  
      			<input type="button" name="update"  id="update" value="Update" onclick="callServer('Update','')">
      			<input type="button" name="delete"  id="delete" value="Delete" onclick="callServer('Delete','')">
      			<input type="button" name="validate"  id="validate" value="Validate" onclick="callServer('Validate','')">
       			<input type="reset" name="clear" id="clear" value="Clear">      
            	<input type="button" name="Cancel" id="Cancel" value="Exit" onclick="self.close()">			
            </td>
          </tr>          
          
  </table>
  </form>
  
  <br>

</body>
</html>