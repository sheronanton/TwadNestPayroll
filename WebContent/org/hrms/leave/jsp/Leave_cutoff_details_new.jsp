<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Leave Cutoff Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Leave_cutoff_details_new.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
</head>
<script type="text/javascript">
function isNumberKey(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
           try{t.blur();}catch(e){}
          return true;
        
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false 
        }
}

 
 
</script>
<body id="bodyid">

 <%
 int  oid=0;
 String oname="";
 %>
 <%
        ResultSet rs=null;    
	    Connection con=null;
	    PreparedStatement ps=null;
	    ResultSet results=null;
	  try
	  {
	            ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	            String ConnectionString="";
	            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
	            String strdsn=rb.getString("Config.DSN");
	            String strhostname=rb.getString("Config.HOST_NAME");
	            String strportno=rb.getString("Config.PORT_NUMBER");
	            String strsid=rb.getString("Config.SID");
	            String strdbusername=rb.getString("Config.USER_NAME");
	            String strdbpassword=rb.getString("Config.PASSWORD");

	          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	            Class.forName(strDriver.trim());
	             
	con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
	  }
	  catch(Exception e)
	  {
	    System.out.println("Exception in connection...."+e);
	  }
	  HttpSession session1=request.getSession(false);
	  UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	  
 try
 {
        
         ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
         ps.setInt(1,empid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oid=results.getInt("OFFICE_ID");
              }
         results.close();
         ps.close();
         ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oname=results.getString("OFFICE_NAME");
              }  
     }
     catch(SQLException e)
 {
     System.out.println(e);
 }
 %>
 
 <form name="Leave_cutoff_details_Frm" id="Leave_cutoff_details_Frm">
 
  <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
  <tr><th colspan="2" class="tdH">Leave CutOff Details </th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
            <td>
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" value="<%=oname%>" disabled="disabled" size="60"/> 
          </tr>
          
  <tr> <th class="tdH" colspan="2" align="left">Employee Details</th></tr>
          <tr>
            <td class="table">Employee Id </td>
            <td>  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5" onblur="met();" onkeypress="return isNumberKey(event)"/>  
                  
            <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">
          </tr>
         
          <tr>
            <td class="table">Employee Name </td>
            <td><input type="text" id="emp_name" name="emp_name" disabled="disabled"/>
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td> <input type="text" id="desg_name" name="desg_name" disabled="disabled" size="50" />
          </tr>
          
          <tr>
           	<td  class="table">
              <div align="left">Cut off Date</div>
            </td>
            <td colspan="1">
              <div align="left">
          <input type="text" name="cod"
			id="cod" value="" maxlength="10"   disabled="disabled"/>            
              </div>
            </td>
          </tr> 
        
           <tr> <th class="tdH" colspan="2" align="left">Leave Details</th></tr>
           
             </table>     
<table  id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="90%" align="center">
		<tr class="tdH">
			<td colspan="5">Existing Details</td>
			<td>
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20" selected="selected">20</option>
                </select>
          </td>
		</tr>
		
		<tr class="tdH">
		    <th>Select</th>
            <th>Type of Leave</th>         
            <th>Balance upto Limit</th>
            <th>Balance over Limit</th>           
            <th>Availed so far</th>          
            <th>Remarks</th>
        </tr> 
  		<tbody id="tblList" class="table">
			<!-- 
          	-->
		</tbody>
		<tr>
         	<td colspan="6" class="tdH">
         		<center>Pages          
          		<select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        	</td>
         </tr>
	</table>  
	
	   <table id="Existing4" cellspacing="3" cellpadding="3" border="1" width="90%" align="center">      
    <tr style="background-color: rgb(181,195,246);"style="background-color: rgb(181,195,246);">
	<td align="center" colspan="2"> 
	 <input type="button" name="cmdsubmit" value="SUBMIT" id="cmdsubmit" onclick="call_add()"  style="width: 85px">		  
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll1()"/>
	 <input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close();"/>	
		
	</td>

</tr>
</table>        
</form>
</body>
</html>
          
          