<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Application for Leave Cancel</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/Leave_Cancel_Req_JS.js"></script>
<script type="text/javascript" src="../script/mydatJS.js"></script>  
</head>



<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  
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

	          //    statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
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
	                statement=connection.prepareStatement("select LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC from HRM_LEAVE_PURPOSE_MST where PROCESS_FLOW_ID='MD'");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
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
<form id="leave_extend" name="leave_extend" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH" align="center">Application for Leave Cancel</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4">             
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>
          	<tr>
          		<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          	</tr>
       		<tr>
			 	<td class="table">Employee Id</td>
				<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="empdetail();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>			
			</tr>			 			  
			<tr> <td style="width: 208px" class="table">Employee Name</td>
				<td class="table">  
					<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> 
				</td>
			</tr>		
			<tr> <td class="table">Designation</td>
				<td class="table"><input maxlength="50" name="edesg" id="edesg" size="50" value="" disabled="disabled"> </td>
			</tr> 
			<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left">  Details Of Leave Extension</th>
          	</tr>
          	<tr>
			 <td style="width: 251px">Leave Request Id </td>
				<td class="table" style="width: 437px">
				<select id="leaveReqId" name="leaveReqId" style="width: 185px;" onchange="leaveDetails()">
					<option value="select">select</option>
				</select> 
			 <!-- 	<input maxlength="10"  name="appldate" id="appldate" size="10" value=""   disabled="disabled"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.leave_appl.appldate);" alt="Show Calendar"> -->
			  </td>
			</tr>
			<tr>
  				<td>
  					Date of Leave Application
  				</td>
  				<td class="table" style="width: 437px">
  					<input name="dolApp" id="dolApp" type="text" disabled="disabled">
  				</td>
  			</tr>
  			
			 <tr>
			 <td style="width: 251px"  class="table">Leave Period pertains on : </div></td>
			<td  class="table" style="width: 437px"> 
			 <input name="script_cond" id="script_cond" disabled="disabled"
			value="alr" type="radio"  >Already Availed  &amp; To Be Sanctioned &nbsp;&nbsp;&nbsp;<input name="script_cond" id="script_cond" value="fut" type="radio" checked="checked" 
			disabled="disabled" >To Be availed</td>
			</tr>			
		</table>		
	<table id="mytable" cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
		<tr class="tdH">
			<td colspan="5">Existing Details</td>
			<td colspan="2">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
		</tr>
		
		<tr style="background-color: rgb(181,195,246);" >
  			<th colspan="1">Select</th>
  			<th>Leave Type Id</th>
  			<th>Leave Type Name</th>
  			<th>From Date</th>
  			<th>To Date</th>
  			<th>No.Of Days</th>
  				<th>Status</th>
  		</tr> 
  		<tbody id="tblList" class="table">
			<!-- 
          	-->
		</tbody>				
	</table>
	<table id="extntable" cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
		<tr class="tdH">
			<td colspan="7">Extension Details</td>			
		</tr>		
		<tr style="background-color: rgb(181,195,246);" >
  			<th colspan="1">Select</th>
  			<th>Leave Type Id</th>
  			<th>Leave Type Name</th>
  			<th>From Date</th>
  			<th>To Date</th>
  			<th>No.Of Days Extn</th>
  			<th>Status</th>
  		</tr> 
  		<tbody id="tblExt" class="table">
			<!-- 
          	-->
		</tbody>
		<tr>
         	<td colspan="7" class="tdH">
         		<center>Pages          
          		<select name="cmbpage" id="cmbpage" onchange="changepagesize()" ></select></center>
        	</td>
         </tr>
	</table> 		
		<table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
		
			 <tr>
			 <td class="table" style="width: 251px">Leave Cancel Request Id</td>
			<td class="table" style="width: 437px"> 
				<select name="leaveExtension" id="leaveExtension" style="width: 185px;" disabled="disabled">
					<option value="select">select</option>
				</select>(System Generated)
			</td> 
			</tr>						 
			 <tr>
			 	<td class="table">
			 		Leave Type
			 	</td>
				<td class="table">
				  <select name="leave_purp" id="leave_purp" style="width: 330px;" onchange="cleardata();">
				  	<option value="select">select</option>			
				 </select>		
			 	</td>
			</tr>
			  <tr> 
			  	<td class="table">
			  			Leave Cancel applied date
			  			<input name="fromdathidd" id="fromdathidd" type="hidden">
			  			<input name="dathid" id="dathid" type="hidden">
			  		</td>
			  		<td  class="table">
			     		<input maxlength="10" style="width: 160px;"  name="appldate" id="appldate" size="10" value="" onkeypress="return calins(event,this);" ><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.leave_extend.appldate);" alt="Show Calendar"> 
			      </td> 
			 </tr>
			<tr>
			 	<td class="table">
			 		From Date
			 	</td>
				<td class="table">				
				  	<!--<input maxlength="10"  name="extendFromdate" id="extendFromdate" size="10" value=""  style="width: 160px;"  onkeypress="return calins(event,this);" onblur="if(checkcurdt(this)==true)return checkdt(this);"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.leave_extend.extendFromdate);" alt="Show Calendar">	
			 	-->
			 	<input name="extendFromdate" id="extendFromdate" style="width: 180px;" size="10" value="" onkeypress="return calins(event,this);"   /><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_extend.extendFromdate);" alt="Show Calendar"/>
			 	</td>
			</tr>
			<tr>
			 	<td class="table">
			 		No of days to Cancel
			 	</td>
				<td class="table">
				  	<input name="no_of_days" id="no_of_days" type="text" onkeypress="return numbersonly1(event,this)" onblur="totaldaysRemain()">	
			 	</td>
			</tr>
		
			<tr>
			 	<td class="table">
			 		To Date
			 	</td>
				<td class="table">
				  	<input name="todate" id="todate" type="text" disabled="disabled">	
			 	</td>
			</tr>
			 <tr align="left" colspan="2" class="table">
	<td align="left" >Type of Cancellation &nbsp;&nbsp;</td>
	<td >
		<input type="radio" value="P" name="type" checked="checked"  /> Partial
		<input type="radio" value="F" name="type"  />Full
		</td>
	
</tr>
<tr  align="left" colspan="2" class="table">
	<td align="left" >Reason for cancellation</td> 
	<td align="left" >
		<textarea id="remarks" name="remarks"  cols="26"  rows="4" > </textarea> 
                         
	</td>
</tr>
		
		
 
	<tr>
	<td align="center" colspan="2"> <input type="button" name="CmdAdd" value="SUBMIT" id="CmdAdd" onclick="callServer('Add','null')"  style="width: 85px">
	 
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" style="width: 111px"/>			
	</td>
	

</tr>
<tr>
<td colspan="2" align="center">  <input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></td>
	</tr>
		</table>
  </form>
  
  <br>

</body>
</html>