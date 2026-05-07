<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<title>Leave Attributes Details</title>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<script type="text/javascript"
	src="../../../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"
	src="../script/Leave_attributes_details_js.js"></script>
<script type="text/javascript">
 

  
  </script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
</head>
<% 
       Connection con = null;
       Connection connection=null;
       PreparedStatement ps=null,ps2=null;
         try {
                    
                                 ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                 String ConnectionString="";
                                 String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                 String strdsn=rs1.getString("Config.DSN");
                                 String strhostname=rs1.getString("Config.HOST_NAME");
                                 String strportno=rs1.getString("Config.PORT_NUMBER");
                                 String strsid=rs1.getString("Config.SID");
                                 String strdbusername=rs1.getString("Config.USER_NAME");
                                 String strdbpassword=rs1.getString("Config.PASSWORD");
                              //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                              ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
  
                              Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e); 
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                       
                    }
   %>

<body id="bodyid" onload="callServer('Get','null');">
<form name="Leave_attributes_Form" id="Leave_attributes_Form">

<div align="center">
<table cellspacing="3" cellpadding="2" border="1" width="100%">
	<tr class="tdH">
		<td colspan="2">
		<div align="center"><strong>Leave Attributes</strong></div>
		</td>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Leave Type</div>
		</td>
		<td>
		<div align="left"><select name="leavetypecode"
			id="leavetypecode">
			<option value="0">Select Leave Type</option>
			<% 
           ResultSet rs=null;
           try
           {
            ps=connection.prepareStatement("select leave_type_code,leave_type_name from hrm_leave_types_mst where leave_type_code not in (select leave_type_code from hrm_leave_attributes_mst )");

            		
            rs=ps.executeQuery();          
            String leavetypecode="",leavetypename="";    
                  
            while(rs.next())
            {
               System.out.println("leavetype");
                leavetypecode=rs.getString("LEAVE_TYPE_CODE");
                 leavetypename=rs.getString("LEAVE_TYPE_NAME");
                
                
                
               %><option value=<%=leavetypecode%>><%=leavetypecode%></option>
			<%
            
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in status2.."+e);
          }
           finally
          {
                rs.close();
                ps.close();
          
          }    
   %>
		</select></div>
		<div align="left"><input type="text" name="leave" id="leave" /></div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Associated Pay Percentage Applicable :</div>
		</td>
		<td>
		<div align="left"><select name="paybreakupcode"
			id="paybreakupcode">
			<option value="0">Select Pay Break Up Type</option>

			<% 
			String val="";
         try
           {
            ps=connection.prepareStatement("select PAY_BREAKUP_CODE,PAY_BREAKUP_DESC from hrm_pay_breakup_types_mst where PROCESS_FLOW_ID='FR'");
            rs=ps.executeQuery();          
            String paybreakupcode="";    
                  
            while(rs.next())
            {
               
                //paybreakupcode=rs.getString("PAY_BREAKUP_CODE");
               // val=rs.getString("PAY_BREAKUP_DESC");
                
                
                
               %><option value=<%=rs.getString("PAY_BREAKUP_CODE")%>><%=rs.getString("PAY_BREAKUP_DESC")%></option>
			<%
            
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in status2.."+e);
          }
           finally
          {
                 rs.close();
                ps.close();
          
          }    
   %>
		</select></div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Whether the leave is counted for service</div>
		</td>
		<div align="left">
		<td align="left"><input type="radio" name="countedforservice"
			value="Y" checked="checked"> Yes<br>
		<input type="radio" name="countedforservice" value="N"> No<br>



		</td>
		</div>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Leave Count Calculation</div>
		</td>
		<td align="left">
		
			<input type="radio" name="balance" value="B" checked="checked">
			Balance days based


			<input type="radio" name="balance" value="A">
			Availed so far based
			<br>

		
		</td>
		</tr>
	<tr class="table">
		<td>
		<div align="left">Leave Count Resetting</div>
		</td>
		<td align="left">
	

			<input type="radio" name="yearlyorservice" value="Y">
			Yearly based

			<input type="radio" name="yearlyorservice" value="S" checked="checked">
			Service based
			<br>
		


		</td>
	</tr>






	<tr class="table">
		<div align="left">
		<td align="left">Maximum days allowed</td>
		</div>
		<div align="left">
		<td align="left"><input type="text" name="maximum" id="maximum"
			maxlength="3" /></td>
		</div>
	</tr>
	<tr class="table">
		<div align="left">
		<td align="left">Maximum Balance days allowed</td>
		</div>
		<div align="left">
		<td align="left"><input type="text" name="balance_days"
			id="balance_days" maxlength="3" /></td>
		</div>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Applicable Gender</div>
		</td>
		<div align="left">
		<td align="left"><input type="radio" name="gender" value="M">
		Male<br>
		<input type="radio" name="gender" value="F"> Female<br>
		<input type="radio" name="gender" value="B" checked="checked">
		Both<br>



		</td>
		</div>
	</tr>

	<tr class="table">
		<div align="left">
		<td align="left">First or second spell logic applicable : </td><td align="left"><input
			type="radio" name="spell" checked="checked" value="Y">Yes <input type="radio"
			name="spell" value="N">No
			</td>
		</div>

	</tr>



	<tr class="tdH">
		<td colspan="2">
		<div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> <input
			type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></div>
		</td>
	</tr>
</table>
</div>
<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">
	<tr>
		<td class="table">Existing Details</td>
		<td class="table" style="width: 193px">
		Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <select
			name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
			<option value="5">5</option>
			<option value="10" >10</option>
			<option value="15">15</option>
			<option value="20" selected="selected">20</option>
		</select></td>
	</tr>
</table>


<table id="Existing" cellspacing="2" cellpadding="8" border="1"
	width="100%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Leave Type</th>
		<th>Leave Type Name</th>
		<th>Pay Break Up Code</th>
		<th>Leave is counted</th>
		<th>Maximum days</th>
		<th>Maximum Balance Days</th>
		<th>Applicable Gender</th>
		<th>First or Second Spell</th>
	</tr>
	<tbody id="tblList" class="table">
		<!--  
          -->
	</tbody>
	<tr>
		<td colspan="9" class="tdH">
		<center>Pages <select name="cmbpage" id="cmbpage"
			onchange="changepage()"></select><input type="button" onclick="self.close()" name="closed" id="closed" value="Exit"/></center> 
		</td>
	</tr>
</table>

</form>
</body>
</html>
