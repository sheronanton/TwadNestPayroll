<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Deputation Employee Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../script/CalendarControl_deput.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
 <script type="text/javascript" src="../script/deput.js"> </script>
 <script type="text/javascript" src="../script/com_payroll_script.js"></script>
</head>

<body>



<%
  Connection connection=null;
    PreparedStatement statement=null;
    Statement stmt=null;
     ResultSet rset=null;
     ResultSet rset1=null;
	 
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

	              try
	              {
	                statement=connection.prepareStatement("select OTHER_DEPT_ID,OTHER_DEPT_NAME from HRM_MST_OTHER_DEPTS ORDER BY OTHER_DEPT_NAME");
	                //connection.clearWarnings();
	                System.out.println("done");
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

  
 %>
 <form name="Hrm_mst_deptn_emp" id="Hrm_mst_deptn_emp" action="../../../../Hrm_mst_deput_employees_edit">
 
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Deputation Employees Details</th></tr>
  		  <tr>
            <td class="table">Deputation Id</td>
            <td><input type="text" id="element_id" name="element_id" disabled="disabled" size="4"/> 
            <input type="hidden" id="old_element_id" size="4"/>
            <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="Editpopup();"/></td>
          </tr>
           <tr>
            <td class="table">Deputationist Name</td>
            <td>  <select name="name_prf" id="name_prf">
            <option selected="true">Mr</option> <option>Mrs</option> <option>Thiru</option><option>Selvi</option>
            </select>&nbsp;&nbsp;<input type="text" id="name_initial" name="name_initial" size="6">&nbsp;&nbsp;
            <input type="text" maxlength="50" name="name" id="name"></td>         
          </tr>
          <tr>
          <td style="width: 330px"> Department From Which Deputed</td><td style="width: 289px">
          <select name="department" id="department" onChange="load('dept') ">
          <option value="0" selected="true">Select Department</option>
		 <%
			rset=statement.executeQuery();
			String data="";
			while(rset.next())
			{
			data=rset.getString(1);
		 out.println("<option value="+data+">"+rset.getString(2)+" </option>");
			
			}
			
		  %>
		  
			</select> </td> </tr>
			<tr> <td>Office From Which Deputed</td>
			<td>  <select name="off_deput" id="off_deput"> <option value="0">Select office</option> </select> </td></tr>
			<tr><td>Designation in Parent Department</td><td><input
			name="desg_prnt" size="20"></td></tr>
			<tr><td>Designation in TWAD Board </td><td>  
			<select name="desg_service" id="desg_service" onChange="load('desg')">
			<option value="0">Select Service Group</option>
			<%
			stmt=connection.createStatement();
			rset1=stmt.executeQuery("select SERVICE_GROUP_ID,SERVICE_GROUP_NAME from HRM_MST_SERVICE_GROUP ORDER BY SERVICE_GROUP_NAME");
			String data1="";
			while(rset1.next())
			{
			data1=rset1.getString(2);
		 out.println("<option value="+rset1.getString(1)+">"+data1+" </option>");
			System.out.println(rset1.getString(1)+" "+data1);
			}
			
			 %>
		
			
			 </select><select name="desg_twad" id="desg_twad"> <option value="0">Select designation</option></select></td></tr>
			<tr> <td>Date of Joining </td> <td> <input type="text" name="doj" id="doj"  maxlength="10" size="11" onfocus="javascript:vDateType='3';  " onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_mst_deptn_emp.doj,'0','0');" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)</td></tr>
			
			<tr> <td> Posting Order No.</td><td><input name="post_or_no"
			size="40"/></td></tr>
			<tr> <td> Posting Order Date</td><td><input type="text" name="pod" id="pod"  maxlength="10" size="11" onfocus="javascript:vDateType='3';  " onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_mst_deptn_emp.pod,'0','0');" alt="Show Calendar"> (<font color="red">DD/MM/YYYY</font>)</td></tr>
			<tr><td>Initial Period of Deputation</td><td><input
			name="int_perio_dept" id="int_perio_dept" size="3" onkeypress="return numbersonly1(event,this);"></td></tr>
			
			<tr>
            <td class="table">Gender</td>
            <td>    <input name="gender" id="gender" value="M" type="radio">Male&nbsp;&nbsp;<input
			name="gender" id="gender" value="F" type="radio">Female</td>       
          </tr>
          <tr><td>Is Handicapped</td><td><input name="hadicapped" id="hadicapped" value="Y"
			type="radio">Yes    <input name="hadicapped" id="hadicapped" value="N" type="radio"/>No</td></tr>
			<tr>
            <td class="table">Date of Birth</td>
            <td>
            <div align="left">
               <input type="text" name="dob" id="dob" 
                       maxlength="10" size="11"
                       onfocus="javascript:vDateType='3';  "
                      onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
                 
                <img src="../../../../images/calendr3.gif"
                     onclick="showCalendarControl(document.Hrm_mst_deptn_emp.dob,1,1);"
                     alt="Show Calendar"></img> (<font color="red">DD/MM/YYYY</font>)
                     </div></td>
          </tr>
			<tr>
            <td class="table">PAN No</td>
            <td><input type="text" id="pan_no" name="pan_no"  size="10" maxlength="10" /> </td>
          </tr>
          <tr>
            <td class="table">GPF No</td>
            <td><input type="text" id="gpf" name="gpf" size=5 maxlength="5" /></td>
          </tr>
           
          <tr>
            <td class="table">Remarks</td>
   
       <td> <textarea name="remark" id="remark" rows="5" style="height: 66px; width: 215px"></textarea></td>
          </tr>
          
         
          <tr> 
            <td  class="table" colspan="2" align="center">
            	
            	
            	
            	<input type="button" name="Submit" id="Submit" value="Update"  onclick="call_update_server();
" />
            	<input type="button" name="Cancel" id="Cancel" value="Cancel" onclick="self.close()"/>
            </td>
          </tr>         
  </table>
  
  <br></br>
 

</form>
</body>
</html>