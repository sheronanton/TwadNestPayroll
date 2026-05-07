<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html> 
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Payment Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
 <script type="text/javascript"
	src="../script/Calendar.js"></script>
	
  <!--<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
  <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
 

      <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
 
  <script type="text/javascript" src="../script/com_payroll_script.js"></script>-->
  
  
  
  <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
 <script type="text/javascript" src="../script/hrm_emp_7th_pay_revision.js"></script>
	<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<link rel="stylesheet" href="../../../../jquerycalendar/demos.css">
 	<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
	<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
	
	      <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
  <script src="../script/com_payroll_script.js"></script>

   <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
  <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
   <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
  <script>
  var mxDate = new Date();
	$(function() {
		$( "#new_effdate" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true,
			minDate:'01/01/2016',
			maxDate:new Date()
		});
		
	});
	

	</script>
</head>
<script type="text/javascript">
function Loadingevent(){
  document.getElementById("payele3").style.display='none';
  document.getElementById("payele4").style.display='none';
  document.getElementById("payrow3").style.display='none';
  document.getElementById("payrow4").style.display='none';
  
}
</script>


<body >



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

	              statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt1=connection.prepareStatement("select * from HRM_PAY_FIX_TYPES_MST order by PAY_FIX_PURPOSE_DESC");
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
<form id="hrm_emp_7th_pay_revision" name="hrm_emp_7th_pay_revision" method="get">
 <table  border="1" width="90%" align="center" style="border-collapse: collapse"><tr><th colspan="2" class="tdH" align="center"> Pay Revision Details </th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td><input type="text" id="offid" name="offid" value="<%=offid%>"  readonly="readonly" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px">
            <input type="text" maxlength="50" size="50" name="offname"  value="<%=offname%>" id="offname" readonly="readonly"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td>Employee Id</td>
			<td>  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met_new();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 
			  
			  <tr> <td style="width: 208px">Employee Name</td>
			<td>  
			<input maxlength="30" name="ename" id="ename" size="30" value="" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td>Designation</td>
			<td><input maxlength="50" name="edesg" id="edesg" size="50" value="" readonly="readonly">
			<input type="hidden" name="desid" id="">
			 </td>
			</tr> 
			  <tr> <td>Pay Commission Status</td>
			<td id="payComm"> </td>
			</tr> 
			 <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Pay Fixation Details </th>
          </tr>
           <tr>
			 <td style="width: 251px">Pay Fixation Id.</td>
			<td style="width: 437px">  <input maxlength="6" name="new_payfix_id" id="new_payfix_id" value="" size="6" value="" disabled="disabled" >(System Generated) </td>
			</tr>
			
			
			  <tr> <td>Effective From</td>
			<td> <input type="hidden" name="lastefftfrom" id="lastefftfrom" /><input  name="new_effdate" id="new_effdate" size="10" style="width: 129px" onchange="" onclick="getpaydetailsemp();"  onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this);" > (<font color="red">DD/MM/YYYY</font>)</td>
			</tr>
			
			
			<tr>
			 <td style="width: 251px">Pay Fixation Order Reference No.</td>
			<td style="width: 437px">  <input maxlength="21" name="new_payfix" id="new_payfix" size="21" value=""> </td>
			</tr>
			 <tr>
			 <td style="width: 251px">Pay Fixation Order Reference Date.</td>
			<td style="width: 437px">  <input maxlength="10" name="new_payfix_date" id="new_payfix_date" size="10" value="" onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_emp_7th_pay_revision.new_payfix_date);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)</td> 
			</tr>
			
			  
			 <tr id="levelOFPay" >
			 <td>Level Of Pay</td>
			 <td>
			 <select id="levelId" name="levelId" onchange="getlevelamt()">
			  <option value=0>---Select Level Of Pay--- </option>
			 </select>
			 </td>
			 </tr>
			 
		
			  
			 <tr> 
			    <td style="width: 112px">Pay Fixation Purpose</td>
				<td>  <select name="new_pay_fix" id="new_pay_fix" onchange="getinc()" >
				<option value="0" selected >--Select--</option>
				  <%
			 try{
			  rset2=Pstmt1.executeQuery();
			  while(rset2.next())
			  {
			out.println("<option value="+rset2.getString("PAY_FIX_PURPOSE_ID")+">"+rset2.getString("PAY_FIX_PURPOSE_DESC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			 e.printStackTrace();
			  }
			   %>
				
				</select> </td>
				</tr></table>
		  
		  
		  
		  
		  
		  
		  
		  
		  <table id="payfix_tab" cellspacing="3" cellpadding="2"  width="90%" border="2" align="center"  border="1">
		   <tr>
          <th  class="tdH"  width="10%"> Sl.No</th>
           <th  class="tdH" width="50%"> Pay Element</th>
            <th  class="tdH"  width="40%"> Pay Element value</th>
          </tr>
          	   <tr>
          <td  class="table" align="center">1</td>
           <td  class="table" style="width: 176px"> BASIC PAY </td>
            <td  class="table">
            <input type="hidden" name="lastBasic" id="lastBasic" />
             <input type="hidden" name="hiddenBasic" id="hiddenBasic" />
             <input type="hidden" name="Previous_basic_pay" id="Previous_basic_pay" />
            <!-- <input type="text" maxlength="50" name="basic_pay" value="" id="basic_pay" onkeypress="return numbersonly1(event,this);"/>
             -->
            <select name="basic_pay" id="basic_pay" >
            <option value=0>---Select Applicable Basic Pay</option>
            </select>
            
            <input type="hidden" name="existPay" id="existPay">
            </td>
          </tr>
               	   <tr>
          <td  class="table" align="center">2</td>
           <td  class="table" style="width: 176px"> SPECIAL PAY </td>
            <td  class="table"><input type="text" maxlength="50" disabled="disabled" name="sp_pay" value="" id="sp_pay" onkeypress="return numbersonly1(event,this);"/></td>
          </tr>
          <tbody id="5pay">
                 
         
          </tbody>
        
			   
			    <tr  class="table" >
	<td align="left" colspan="2" width="45%"> Remarks</td> 
	<td align="left" colspan="" width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
			   
			   </table>
		  
		  <table cellspacing="3" cellpadding="2"  width="90%" border="2" align="center"  border="1">
		   <tr class="tdH">
            <td colspan="2">
              <div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="insert_cmd()" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="update_cmd()" disabled /> 
			
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="validate_cmd()" disabled /> 
			
			
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="location.reload(true)" />
			<input type="button" name="cmdexit" value="Exit" id="cmdexit"
			onclick="self.close()"  /> 
			</div></td>
	</tr>
		  </table>
		  
			<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="90%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Sl No </th>
        <th>Pay Fix Id</th>
         <th>Level of Pay</th>
         <th>Level Id</th>         
         <th>Basic Pay</th>         
         <th>Special Pay</th>     
         <th>Pay Fixation Purpose</th> 
         <th>Effective From</th>         
	</tr>
	<tbody id="tbodyval" class="table">
		
	</tbody>
	
</table>
  </form>
  <script type="text/javascript">
  setcounter(<%=count%>);
  </script>
  <br>

</body>
</html>