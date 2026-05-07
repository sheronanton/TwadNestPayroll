<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Leave Application Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <!--  <script type="text/javascript" src="../../../Library/scripts/before_calendar.js"></script>  --> 
 <!--   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script> -->
 <!--    <script type="text/javascript" src="../../../Library/scripts/CalendarControl_after.js"></script> --> 
   	<script type="text/javascript" src="../../../Library/scripts/checkDate_new.js">  </script>

  <style type="text/css">
  .ajaxdiv{
	width:270px;
	height:150px;
	position:absolute;
	left:50%;
	top:50%;
	margin:-75px 0 0 -135px;
}
  
  </style>
<script type="text/javascript" src="../script/hrm_leave_appl.js"></script>
  

 
  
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
	            LoadDriver driver = new LoadDriver();
			connection = driver.getConnection();
	                          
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
	                statement=connection.prepareStatement("select PURPOSE_ALIAS_CODE,LEAVE_PURPOSE_DESC from HRM_LEAVE_PURPOSE_MST where PROCESS_FLOW_ID='FR' order by LEAVE_PURPOSE_ID");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           
	          try
	              {
	                statement1=connection.prepareStatement("select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR'");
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
     <!-- class="ajaxdiv" -->
     <div  class="ajaxdiv" id="PHPDATA" style="display:none">

</div>
<form id="leave_appl" name="leave_appl" method="get" >

 <table cellspacing="3" cellpadding="2" border="1" width="100%" align="center"><tr><th colspan="2" class="tdH" align="center">Leave  Application Form</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
			 <td class="table">Employee Id<font color="#e70000">*</font></div></td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)"  onblur="met();"  ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			
			<tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left">  Details Of Leave CutOff</th>
          </tr>
           <tr>
			 <td style="width: 251px"  class="table">Leave CutOff Date <font color="#e70000">*</font></div></td>
			<td  class="table" style="width: 437px"> 
			 <input maxlength="10"  name="lev_cutof" id="lev_cutof" size="10" value=""   disabled="disabled"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			 <input type="button"  name="leave_bal" id="leave_bal" value="Show Leave Balance" disabled="disabled" onclick="leaveBalpopup()"/></td>
			</tr>
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left">  Details Of Leave Application</th>
          </tr>
          <tr>
			 <td style="width: 251px"  class="table">Leave Application Date <font color="#e70000">*</font></div></td>
			<td  class="table" style="width: 437px"> 
			<!--  <input type="text" name="cod"
			id="cod" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);"/>    if(checkcurdt(this)==true)return checkdt(this);-->
			 <input maxlength="10"  name="appldate" id="appldate" size="10" value="" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" maxlength="10" onblur="date_compare('byappl_ent');"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.leave_appl.appldate);" alt="Show Calendar"> <br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font></td>
			</tr>
			
			 <tr>
			 <td style="width: 251px"  class="table">Leave Period pertains to : <font color="#e70000">*</font></div></td>
			<td  class="table" style="width: 437px"> 
			 <input name="script_cond" id="script_cond"
			value="Y" type="radio" onclick="script_cond_avail()"  >Already Availed  &amp; To Be Sanctioned &nbsp;&nbsp;&nbsp;<input name="script_cond" id="script_cond" value="N" type="radio" checked="checked" onclick="script_cond_to_be()"
			>To Be availed</td>
			</tr>
			<tr>
			<td  class="table" style="width: 251px">Leave Application Id</td>
			<td  class="table" style="width: 437px">    <input maxlength="4" name="leave_id" id="leave_id" size="4" value="" style="width: 65px" disabled="disabled"> /  <input maxlength="3" name="laid" id="laid"  disabled="disabled" size="3" value="" style="width: 38px">(System Generated)</td> 
			</tr>
			
			
		</table>
		<div id="PHPDATA"></div>
		<table cellspacing="3" cellpadding="2" border="1" width="80%" align="center">


   
        


<TABLE   cellspacing="3" cellpadding="2" id="dataTable" width="100%" border="1" align="center">
   
  <tr style="background-color: rgb(181,195,246);"><th colspan="1">Select</th><th>Leave Type</th><th>From Date</th><th>No.Of Days</th><th>To Date</th></tr>
       
        <tr >
        
            <TD><INPUT type="radio" name="chk"/></TD>
           
            <TD>
                <SELECT name="leave_type" id="leave_type" onchange="date_compare('bychangeevt')"  >
                   <option value="Select">Select</option>
                  
                </SELECT>
                
                <TD><INPUT type="text" name="txt1" id="txt1"   disabled="disabled" value=""  maxlength="10" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" onblur="Validate_date_3();"  />
                 <img src="../../../../images/calendr3.gif"  onclick="date_pick_assign()" alt="Show Calendar"> 
               <br/> Session From :
               <SELECT name="frm_sess" id="frm_sess">
               <option value="FN">FN</option>
               <option value="AN">AN</option>
               </SELECT>
                              </TD>
                 <TD><INPUT type="text" name="txt2" id="txt2"  disabled="disabled" maxlength="3" onkeypress="return numbersonly1(event,this)" onblur="fir_date();total(this);"  /></TD>
                  <TD><INPUT type="text" name="txt3" id="txt3"  disabled="disabled"   />
                    <br/>Session  To:<SELECT name="to_sess" id="to_sess"><option value="AN">AN</option><option value="FN">FN</option></SELECT>
                  </TD>
                 
            </TD>
            
          
            
            
        </tr>
       
    </TABLE>
    <TABLE    width="100%" border="1" align="center">
        <tr >

<td colspan="5" align="center"><INPUT type="button" value="Add"  onclick="process_add();" /> 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
 <INPUT type="button" value="Delete" onclick="deleteRow('dataTable');" /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total:<INPUT type="text" name="txt4" id="txt4" size="3" maxlength="3" disabled="disabled"  /></td>

</tr>
</table>
       
</table><table cellspacing="3" cellpadding="2" border="1" width="100%" align="center">
		
			 <tr>
			 <td class="table" style="width: 251px">No.Of.Days Prefixed (If Any)</td>
			<td class="table" style="width: 437px">    <input name="days_prf" id="days_prf" size="2" maxlength="1" onkeypress="return numbersonly1(event,this);" onblur="max_limit(this)"></td> 
			</tr>
			
			  <tr> <td class="table">No.Of.Days Suffixed(If Any)</td>
			      <td class="table">  <input name="days_suff" id="days_suff" size="2" maxlength="1" onkeypress="return numbersonly1(event,this);" onblur="max_limit(this)" value=""> 
			      </td> 
			 </tr>
			 
			  <tr>
			 <td class="table">Purpose For Leave Applied<font color="#e70000">*</font><div></div></td>
			<td class="table">   <select name="leave_purp" id="leave_purp" onchange="purpose_enable()"><option>--Select--</option>
			
			 <%
			 try{
			rset=statement.executeQuery();
			String data="";
			while(rset.next())
			{
			data=rset.getString(2);
			
			 out.println("<option value="+rset.getString(1)+">"+data+" </option>");
	//	out.println("<option value="+data+">"+data+" </option>");
			
			}
			}catch(SQLException  e)
			{
			e.getMessage();
			}
		  %>
			
			</select> 
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
			<div id="purpose_oth" style="display: none">
			If Others <input type="text" name="purpose_other" id="purpose_other" disabled value="" style="width: 376px; ">
			</div>
			 </td>
			</tr> 
			 
		 <tr>
			 <td class="table" style="width: 251px">Medical Certtificate   Required</td>
			 
			<td class="table" style="width: 437px">    <input name="cet" id="cet" value="Y" type="radio" onclick="purpose_enable_new()">Yes<input name="cet" id="cet" value="N" type="radio" onclick="purpose_enable_new()" checked="checked">No
			<br>
			<div id="mc_need" name="mc_need" style="display: none"><hr>
			Medical Certtificate   (M.C)  Attached &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input name="cert" id="cert" value="Y" type="radio">Yes<input name="cert" value="N" type="radio" checked="checked">No
			</div></td> 
			</tr>
			<!-- <div id="purpose_mc" style="display: none">
			 <table>
			
			 <tr>
			 <td class="table" style="width: 251px">Medical Certtificate   (M.C)  Attached</td>
			<td class="table" style="width: 437px">    <input name="cert" id="cert"
			value="Y" type="radio" >Yes<input name="cert" value="N" type="radio" 
			checked="checked">No</td> 
			</tr></table></div>
			 onClick="MyLTC()" 
			 <tr>
			 <td class="table" style="width: 251px">Whether proposed to avail LTC during this Leave period </td>
			<td class="table" style="width: 437px">    <input name="ltc" id="ltc"
			value="Y" type="radio" >Yes<input name="ltc" id="ltc" value="N" onClick="MyLTC()" checked="checked" type="radio"
			>No</td> 
			</tr> -->	 <tr>  
			 <td class="table" style="width: 251px">Address During Leave Period</td>
			<td class="table" style="width: 437px">    <input name="add1" id="add1" size="40" maxlength="40" value=""><br><input name="add2" id="add2" size="40" maxlength="40" value=""><br><input name="add3" id="add3" size="20" maxlength="20" value=""></td> 
			</tr>	
			<tr>
		<td class="table" style="width: 251px">Contact No
	</td>
		<td class="table" style="width: 437px"><input name="phno" id="phno" size="25" maxlength="20" value=""></td>
	</tr>
	<!-- 
		<tr>
		<td class="table" style="width: 251px">Recommend Officer Name
	</td>
		<td class="table" style="width: 437px"><input name="rname"
			id="rname" size="40" maxlength="40" value=""></td>
	</tr>
	
		<tr>
		<td class="table" style="width: 251px">Recommend Officer Designation
	</td>
		<td class="table" style="width: 437px"><input name="rdesig"
			id="rdesig" size="40" maxlength="40" value=""></td>
	</tr> -->
 
	<tr style="background-color: rgb(181,195,246);" style="background-color: rgb(181,195,246);">
	<td align="center" colspan="2"> <input type="button" name="CmdAdd" value="SUBMIT" id="CmdAdd" onclick="callServer('Add','null')" style="width: 85px">
	 
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()">			
	</td>
	

</tr>

		</table>
		


		 		
		
  </form>
  
  <br>

</body>
</html>
