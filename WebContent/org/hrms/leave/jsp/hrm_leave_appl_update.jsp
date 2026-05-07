<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"
	import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Update / Delete  Leave Application Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
    <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
 	<script type="text/javascript" src="../../../Library/scripts/checkDate_new.js">  </script>
	
<script type="text/javascript" src="../script/hrm_leave_appl_update.js"></script>


<script>

 function date_validation()
 {
 var appldate1=new Date(document.leave_appl.appldate.value);
    var txt1_date=new Date(document.leave_appl.txt1.value); 
    
    var leave_availed1=document.leave_appl.leave_availed.value;
    if((leave_availed1=="fut") && appldate1< txt1_date)
    
    {
    
    alert("The from_date should be greater than the Application Date");
    }
    return true;
 }
 
 
 
 
  
  </script>
</head>



<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null,statement3=null;
  Statement stt2=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  ResultSet emprs=null;
  int emp_code=0;
  int offid=0;
  String offname="";
  String sql="";
 
    int count=0;
	        try
	            {
	             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                         String ConnectionString="";
	                        
	                         String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
	                         String strdsn=rs.getString("Config.DSN");
	                         String strhostname=rs.getString("Config.HOST_NAME");
	                         String strportno=rs.getString("Config.PORT_NUMBER");
	                         String strsid=rs.getString("Config.SID");
	                         String strdbusername=rs.getString("Config.USER_NAME");
	                         String strdbpassword=rs.getString("Config.PASSWORD");
	                           
	                        // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	                          Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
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
	                
	                
	                
	            statement1=connection.prepareStatement("select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           
	         
	         
	         
	         
	        
	         
	        try
	              {
	                statement1=connection.prepareStatement("SELECT hrm_mst_employees.employee_name,hrm_mst_employees.gpf_no, " +
"  hrm_mst_employees.employee_id , " +
"  HRM_LEAVE_APPLN_MST.LEAVE_APPLN_SLNO, " +
"  HRM_LEAVE_APPLN_MST.LEAVE_APPLN_YEAR " +
"FROM hrm_mst_employees " +
"inner JOIN HRM_LEAVE_APPLN_MST " +
"ON hrm_mst_employees.employee_id=hrm_leave_appln_mst.employee_id  and HRM_LEAVE_APPLN_MST.PROCESS_FLOW_ID<>'FR'" +

"ORDER BY hrm_mst_employees.employee_name");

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
     }
	          catch(Exception e1)
	          {
	             System.out.println("Exception in openeing connection:"+e1);
	          }
       try{
    
     %>
<form id="leave_appl" name="leave_appl" method="get">
<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">
	<tr>
		<th colspan="2" class="tdH" align="center">Update / Delete  Leave
		Application Details</th>
	</tr>
	<tr>
		<th style="background-color: rgb(181, 195, 246);" colspan="2"
			align="left">Office Details</th>
	</tr>
	<tr>
		<td class="table">Office Id</td>
		<td class="table"><input type="text" id="offid" name="offid"
			value="<%=offid%>" disabled="disabled" size="4"><input type="hidden" id="empid" name="empid"
			value="" disabled="disabled" size="4"></td>
	</tr>
	<tr>
		<td class="table">Office Name</td>
		<td style="width: 374px" class="table"><input type="text"
			maxlength="50" name="offname" value="<%=offname%>" id="offname"
			disabled="disabled"></td>
	</tr>

	<tr>
		<th colspan="2" align="left"
			style="background-color: rgb(181, 195, 246);">Employee Details</th>
	</tr>
	<tr>
		<td class="table" style="width: 251px">Leave Application Id</td>
		<td>
		 <select name="department" id="department" onchange="callServer('Get','null')"><option value="0" >--Select--</option>
			
			 <%
			rset=statement1.executeQuery();
			String data="" ,data4="",data5="",data6="",data7="";
			while(rset.next())
			{
			data=rset.getString("employee_id");
			data4=rset.getString("LEAVE_APPLN_SLNO");
			data5=rset.getString("LEAVE_APPLN_YEAR");
			data6=rset.getString("employee_name");
			data7=rset.getString("gpf_no");
			String input=data5+"-"+data4;
			 out.println("<option value="+input+">"+data7+"&nbsp;&nbsp;&nbsp;"+data6+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+data4+"/"+data5+" </option>");
	//	out.println("<option value="+data+">"+data+" </option>");
			
			}
			%>
			
			</select> 
		
	</td>
	</tr>
	
		<tr>
		<td class="table">Employee Id</td>
		<td class="table"><input maxlength="5" name="eid" id="eid" 
			size="5" value="" style="width: 63px"
			onkeypress="return numbersonly1(event,this)" 
			disabled="disabled">
		</td>
	</tr>

	<tr>
		<td style="width: 208px" class="table">Employee Name</td>
		<td class="table"><input maxlength="21" name="ename" id="ename"
			size="21" value="" disabled="disabled"></td>
	</tr>
<tr>
		<td style="width: 208px" class="table">Employee Designation</td>
		<td class="table"><input maxlength="21" name="designation" id="designation"
			size="21" value="" disabled="disabled"></td>
	</tr>

	
	
          
         
         
	<tr>
		<th colspan="2" style="background-color: rgb(181, 195, 246);"
			align="left">Cut-off Details</th>
	</tr>
	
	       
	 <tr>
			 <td style="width: 251px"  class="table">Leave CutOff Date <font color="#e70000"></font></td>
			<td  class="table" style="width: 437px"> 
			 <input maxlength="10"  name="leave_cutoff" id="leave_cutoff" size="10" value=""   disabled="disabled"><input type="button" name="leave_bal" id="leave_bal" value="Show Leave Balance" disabled="disabled" onclick="leaveBalpopup()"  
			  /></td>
			</tr>
	<tr>
		<th colspan="2" style="background-color: rgb(181, 195, 246);"
			align="left">Details Of Leave Application</th>
	</tr>
	<tr>
		<td style="width: 251px">Leave Application Date</td>
		<td class="table" style="width: 437px"><input onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" maxlength="10" onblur="date_compare();"
			name="appldate" id="appldate" ><input type="hidden" id="leave_availed" name="leave_availed"
			value="" disabled="disabled" size="4">
		</td>
	</tr>
	
	<tr>
			 <td style="width: 251px"  class="table">Leave Period pertains to : </td>
			<td  class="table" style="width: 437px"> 
			<input maxlength="4" name="leave_id" type="hidden" id="leave_id" size="4" value="" style="width: 65px" disabled="disabled">   <input maxlength="3" name="slno" id="slno" type="hidden" disabled="disabled" size="3" value="" style="width: 38px">
			 <input name="script_cond" id="script_cond"
			value="alr" type="radio"  >Already Availed &amp; To Be Sanctioned &nbsp;<input name="script_cond" id="script_cond" value="fut" type="radio" 
			>To Be availed</td>
			</tr>
		
		
	
	
	</table>
	
	<div id="req_leave" style="display: none">
	    <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
	    <tr class="tdH">
	    <td colspan="6" align="left" ><strong> Requested Leave Details : </strong></td></tr>
          <tr class="tdH">
            <th>
            Select</th>
            <th>
           Leave Type
            </th>
            <th>
           From Date
            </th>
            <th>
           No.Of Days
            </th>
            <th>
         To Date
            </th>
          </tr>
          <tbody id="tb" class="table">

          </tbody>
          <tr class="table" align="right">
           
           <!-- <input type="button" name="grid_add" value="Correct Entry" id="add_grid" onclick="conform()" /><input type="button" name="grid_add2" value="Edit Entry" id="add_grid2" onclick="Edit_leave()" /> -->
         <td colspan="6" align="left"><input type="button" name="elete" value="Delete" id="elete" onclick="Deleteleave()" style="width: 85px"/></td> 
          </tr>
        </table>
        
        </div>
        <div id="req_leave_new" style="display: none">
         <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
        <tr>
		<th style="background-color: rgb(181, 195, 246);" colspan="2"
			align="left">Request for New  Leave Details :</th>
	</tr>
	</table>
	
<TABLE   cellspacing="3" cellpadding="2" id="dataTable" width="100%" border="1" align="center">
   
  <tr style="background-color: rgb(181,195,246);"><th>Leave Type</th><th>From Date</th><th>No.Of Days</th><th>To Date</th></tr>
       
        <tr class="table">
        
          <!--   <TD><INPUT type="checkbox" name="chk"/></TD>  -->
           
            <TD>
                <SELECT name="leave_type" id="leave_type" onchange="date_compare()"  >
                   <option value="Select">Select</option>
                  
                </SELECT>
                </td>
                
                <TD><INPUT type="text" name="txt1" id="txt1"   disabled="disabled" value=""  maxlength="10" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" onblur="Validate_date_3();"  />
              <!--   <img src="../../../../images/calendr3.gif"  onclick="date_pick_assign()" alt="Show Calendar">  -->
               <br/> Session From :
               <SELECT name="frm_sess" id="frm_sess">
               <option value="FN">FN</option>
               <option value="AN">AN</option>
               </SELECT>
                              </TD>
                 <TD><INPUT type="text" name="txt2" id="txt2"  disabled="disabled" maxlength="3" onkeypress="return numbersonly1(event,this)" onblur="fir_date_new();"  /></TD>
                  <TD><INPUT type="text" name="txt3" id="txt3"  disabled="disabled"   />
                    <br/>Session  To:<SELECT name="to_sess" id="to_sess"><option value="AN">AN</option><option value="FN">FN</option></SELECT>
                  </TD>
                 
          
            
          
            
            
        </tr>
       
    </TABLE>
        <TABLE    width="100%" border="1" align="center">
        <tr class="table">

<td colspan="5" align="left"><INPUT type="button" value="Add Leave"  onclick="process_add_new();" /> 

&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
<!-- <INPUT type="button" value="Delete" onclick="deleteRow('dataTable');" /> -->
</tr>

</table>
</div>
       
          

	
	














<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">

	<tr>
		<td class="table" style="width: 251px">No.Of.Days Prefixed (If
		Any)</td>
		<td class="table" style="width: 437px"><input name="days_prf"
			id="days_prf" size="2" maxlength="1" 
			onkeypress="return numbersonly1(event,this);"></td>
	</tr>

	<tr>
		<td class="table">No.Of.Days Suffixed(If Any)</td>
		<td class="table"><input name="days_suff" id="days_suff" size="2" 
			maxlength="1" onkeypress="return numbersonly1(event,this);" value=""></input>
		</td>
	</tr>

	 
			  <tr>
			 <td class="table">Purpose For Leave Applied<font color="#e70000"></font></td>
			<td class="table">  <select name="leave_purp" id="leave_purp" onchange="purpose_enable()"  ><option>--Select--</option>
			
			 <%
			rset=statement.executeQuery();
			String data2="";
			while(rset.next())
			{
			data2=rset.getString(2);
			
			 out.println("<option value="+rset.getString(1)+">"+data2+" </option>");
	//	out.println("<option value="+data+">"+data+" </option>");
			
			}
	 }catch(Exception e){}		
		  %>
			
			</select> 
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			
			<div id="purpose_oth" style="display: none">
			If Others <input type="text" name="purpose_other" id="purpose_other"  value="" style="width: 376px; "/>
			</div>
			 </td>
			</tr> 
 <tr>
			 <td class="table" style="width: 251px">Medical Certtificate   Required</td>
			 
			<td class="table" style="width: 437px">    <input name="cet" id="cet" value="Y" type="radio" onclick="purpose_enable_new()">Yes<input name="cet" id="cet" value="N" type="radio" onclick="purpose_enable_new()" checked="checked">No
			<br>
			<div id="mc_need"  style="display: none"><hr>
			Medical Certtificate   (M.C)  Attached &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <input name="cert" id="cert" value="Y" type="radio">Yes<input name="cert" value="N" type="radio" checked="checked">No
			</div></td> 
			</tr>
	
	 
	<tr>
		<td class="table" style="width: 251px">Address During Leave
		Period</td>
		<td class="table" style="width: 437px"><input name="add1"
			id="add1" size="40" maxlength="40" value="" ></td>
	</tr>
	<tr>
		<td class="table" style="width: 251px"></td>
		<td class="table" style="width: 437px"><input name="add2"
			id="add2" size="40" maxlength="40" value="" ></td>
	</tr>
	<tr>
		<td class="table" style="width: 251px"></td>
		<td class="table" style="width: 437px"><input name="add3"
			id="add3" size="20" maxlength="20" value="" ></td>
	</tr>
	
	<tr>
		<td class="table" style="width: 251px">Contact No
	</td>
		<td class="table" style="width: 437px"><input name="phno"
			id="phno" size="25" maxlength="20" value="" > </td>
	</tr>
	
		
	<tr style="background-color: rgb(181, 195, 246);"
		style="background-color: rgb(181,195,246);">
		<td align="center" colspan="2">  <input type="button" name="CmdUpdate" value="Submit" id="CmdUpdate"  onclick="callServer('Update','null')" style="width: 85px"> <input type="button" name="CmdDelete" value="Delete" id="CmdDelete"  onclick="callServer('Delete','null')" style="width: 85px"><input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="Exit" id="exit" onclick="self.close()">    <input type="hidden" name="oldno" id="oldno" value="0"><input type="hidden" name="newno" id="newno" value="0"></td>


	</tr></table>
 

</form>

<br>

</body>
</html>

