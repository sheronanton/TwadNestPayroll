<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ page import="Servlets.HR.HR1.Leave.Servlets.LeaveCommonBean" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type"	content="text/html; charset=windows-1252" />
<jsp:useBean id="profession" scope="request" class="Servlets.HR.HR1.Payroll.Servlets.PayProfessionImpl" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"	src="../script/hrm_profession_tax.js"></script>
<title>Profession Tax - Master Details </title>
</head>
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
<form name="professionTax" id="professionTax" method="post">
	<table cellspacing="2" cellpadding="3" border="1" width="75%" align="center">
		<tr>
			<th colspan="2" class="tdH">Profession Tax - Master Details</th>
		</tr>
		<tr>
			<th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th>
		</tr>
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
						<%List<LeaveCommonBean> list=profession.list(offid,emp_code);
							for(LeaveCommonBean d:list){%>
							<option value="<%=d.getId()%>"><%=d.getName()%></option>
						<%} %>						
					</select>
				</td>
			</tr>		  
			<tr> 
				<td class="table" style="width: 208px">Accounting for office</td>
				<td class="table">
					<select name="accountingOffice" id="accountingOffice" style="width: 32%;" onchange="callServer('Get')">
						<option value="select">Select</option>
					</select>  
				</td>
			</tr>
			<tr> 
				<td class="table" style="width: 208px">Profession tax date effective from</td>
				<td class="table">
					<input maxlength="10" name="dateEffectiveFrom" id="dateEffectiveFrom"  onkeypress="return calins(event,this);" style="width: 160px;"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.professionTax.dateEffectiveFrom);" alt="Show Calendar"/>					  
				</td>
			</tr>
			<tr> 
				<td class="table" style="width: 208px">Remarks</td>
				<td class="table">
					<textarea name="remarks" id="remarks" rows="2" cols="20"></textarea>										  
				</td>
			</tr>
			<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Profession Tax Details</th>
          	</tr>					  		
		  	<tr>
                  <td class="table" style="width: 251px">
                    Pay Range SL No
                  </td>
                  <td class="table" style="width: 437px">                   
                    <select name="paySlNo" id="paySlNo"  style="width: 185px;" disabled="disabled">
                    	<option value="select">Select</option>
                    </select><label>(System Generate)</label>
                    <input type="hidden" name="payNo" id="payNo">
                  </td>
           	</tr>
            <tr>
                 <td class="table" style="width: 251px">
                  	Starting Pay                  	 
                 </td>
                 <td class="table" style="width: 437px">                    
                    <input name="startPay" id="startPay" style="width: 185px;" onkeypress="return numbersonly1(event,this)">                                       
                 </td>
            </tr>
            <tr>
                 <td class="table" style="width: 251px">
                  	Ending Pay
                 </td>
                 <td class="table" style="width: 437px">                    
                    <input name="endPay" id="endPay" style="width: 185px;" onkeypress="return numbersonly1(event,this)">                                       
                 </td>
            </tr>
            <tr>
                 <td class="table" style="width: 251px">
                  	Profession Tax Applicable
                 </td>
                 <td class="table" style="width: 437px">                    
                    <input name="professionTaxAvail" id="professionTaxAvail" style="width: 185px;" onkeypress="return numbersonly1(event,this)">                                       
                 </td>
            </tr>                 
			<tr>
				<td colspan="4" class="table">
				<center>
				<input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add')" /> 
				<input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update')" disabled /> 
				<input type="button" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete')" disabled /> 
				<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate')" disabled /> 
				<input type="reset" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()"/>
				<input type="button" name="CmdExit1" value="EXIT" id="CmdExit1" onclick="self.close()"/>
				</center></td>			
			</tr>		
	</table>
	<table id="mytable" cellspacing="3" cellpadding="2" border="1" width="75%" align="center">
		<tr class="tdH">
			<td colspan="3">Existing Details</td>
			<td colspan="2">
            	Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          	</td>
		</tr>
		<tr class="tdH">
			<th>Select</th>
			<th>Pay Range SL No</th>			
			<th>Start pay</th>
			<th>End pay</th>
			<th>Profession Tax Applicable</th>                     
 		</tr>
		<tbody id="tblList" class="table">
			<!-- 
          	-->
		</tbody>
 		<tr>
         	<td colspan="5" class="tdH">
         	<center>Pages          
          	<select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        	</td>
     	</tr>
	</table>
</form>
</body>
</html>