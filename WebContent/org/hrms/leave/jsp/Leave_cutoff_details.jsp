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
<script type="text/javascript" src="../script/Leave_cutoff_details.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
</head>
<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}
function Report()
{
	//alert("Draft");

    var yer=document.Loan_cutoffdate_details_Frm.output.value;
	document.Loan_cutoffdate_details_Frm.action="../../../../Loan_Cut_offDate_Details_serv?output="+yer;
    document.Loan_cutoffdate_details_Frm.method="POST";
    document.Loan_cutoffdate_details_Frm.submit();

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

	           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
 
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Leave CutOff Details (ADD)</th></tr>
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
           <tr> <th class="tdH" colspan="2" align="left">Leave Details</th></tr>
          <tr>
           	<td  class="table">
              <div align="left">Cut off Date</div>
            </td>
            <td colspan="1">
              <div align="left">
          <input type="text" name="cod"
			id="cod" value="" maxlength="10" disabled="disabled"/>            
              </div>
            </td>
          </tr>  
          <tr>
           	<td  class="table">
              <div align="left">Leave Type ID</div></td>
            <td>
            <select size="1" name="leavetypeid" id="leavetypeid" onchange="divon()">
             <option value="">--Select Leave Type--</option>           
            </select>
            </td>
            </tr>
  <tr ><td rowspan="7" colspan="2">  
<div id="mtleolbreakup" style="display:none">
 <table id="Existing" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">     
    <tr> <td class="tdH" colspan="6" align="left" width="70%"><b>MTL/EOL Breakup Details</b></td></tr> 
       <tr>
  	       <td  class="table">
              <div align="left">No of Days Availed</div></td>
              <td>
              <input type="text" id="noofdaysavail" onkeypress="return isNumberKey(event)" name="noofdaysavail" size="7"/></td>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding No</div></td>
              <td>
              <input type="text" id="sanprono" onkeypress="return isNumberKey(event)" name="sanprono" size="7"/></td>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding Date</div></td>
              <td>
              <input type="text" id="sanprodate" onkeypress="return isNumberKey(event)" name="sanprodate">
              <img id="fromimg" src="../../../../images/calendr3.gif" 
                   onclick="showCalendarControl(document.Leave_cutoff_details_Frm.sanprodate);" alt="Show Calendar"/>  
             </td>
         </tr>   
          <tr>
  	       <td  class="table">
              <div align="left">Sanction office id</div>
           </td>
              <td>
              <input type="text" id="sanofficeid" onkeypress="return isNumberKey(event)" name="sanofficeid">
              </td>
         </tr>      
     </table>  
           
   <table id="dataTable" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">       
 	<tr class="tdH">
 	    <td align="left">Select</td>
      	<td align="left">slno</td>
      	<td  align="left">Type of Leave</td>
      	<td align="left">From Date</td>
      	<td align="left">No of Days</td>
      	<td align="left">To Date</td>
      	
    </tr>
  <tr>
       <td align="left">
  	   <input type="checkbox"  name="chk"/> 
  	   </td>
  	   <td align="left">
  	   <input type="text" id="slno" name="slno" onkeypress="return isNumberKey(event)" size="3" /> 
  	   </td>
  	   <td align="left"> 
  	     <select size="1" name="leavetypeid1" id="leavetypeid1">
             <option value="">--Select Leave Type--</option>
              <%
                try
                {
                ps=con.prepareStatement("select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where PROCESS_FLOW_ID='FR'");
                rs=ps.executeQuery();
                while(rs.next())
                {
                out.println("<option value="+rs.getString("LEAVE_TYPE_CODE")+">"+rs.getString("LEAVE_TYPE_NAME")+"</option>");
                }
                }
                catch(Exception e)
                {
                System.out.println("Exception in Reason combo..."+e);
                }
                  finally
                 {
                rs.close();
                ps.close();
          
                 }   
                  %>
            </select>
       </td>
       <td align="left">
  		<input type="text" id="fromdate"  name="fromdate"  size="10" /> 
  		<img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Leave_cutoff_details_Frm.fromdate);" alt="Show Calendar"/>	
  	   </td> 
  	  
  	   <td align="left">
  		<input type="text" id="noofdays"  name="noofdays" onkeypress="return isNumberKey(event)" size="5" onblur="todatechecked()"/> 	
  	   </td> 
  	   
  	    <td align="left">
  		<input type="text" id="todate"  name="todate" size="10" /> 
  		<img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Leave_cutoff_details_Frm.todate);" alt="Show Calendar"/>		
  	   </td> 			
  </tr>
  </table>
  
<table  cellspacing="3" cellpadding="2" width="70%" border="1" align="center">
 <tr >
 <td colspan="2" align="center">
 <INPUT type="button" id="CmdAdd" name="CmdAdd" value="Add" onclick="addRow('dataTable')" /> 
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
 <input type="button" value="Delete" onclick="deleteRow('dataTable')" /> 

 </td>
</tr>
</table>
</div>
</td>
</tr>
</table>

 <tr >
<td rowspan="2" colspan="2">  
<div id="nodaysavaildiv" style="display:none">         
 <table id="Existing3" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">   
          <tr> <th class="tdH" colspan="2" align="left">MTL/EOL Balance Details</th></tr>  
           <tr>
  	       <td  class="table">
              <div align="left">No of Days availed</div></td>
              <td>
              <input type="text" name="noofdaysavd" id="noofdaysavd"  onkeypress="return isNumberKey(event)" onblur="my_func(this.id)" maxlength="4">
              </td>        
         </tr>
   </table>

   </div> 
   </td>
   </tr>
<tr >
<td rowspan="2" colspan="3">  
<div id="elbalance" style="display:none">
      <table id="Existing2" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">   
          <tr> <th class="tdH" colspan="3" align="left">EL Balance Details</th></tr>  
           <tr>
  	       <td  class="table">
              <div align="left">No of EL Balance</div></td>
              <td>
              upto 240<input type="text" id="upto" onkeypress="return isNumberKey(event)" maxlength="3" name="upto" size="7" onblur="callupto()" />
              </td>
              <td>
              Current Credit<input type="text" id="over" onkeypress="return isNumberKey(event)" maxlength="3" name="over" size="7" disabled="disabled" onblur="callover()"/>
              </td>
         </tr>
        
      </table>  
         </div>
 </td>
</tr>            
       
<tr >
<td rowspan="2" colspan="2">  
<div id="mlothertypes" style="display:none">  
        <table id="Existing3" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">   
          <tr> <th class="tdH" colspan="2" align="left">ML and Other types of Leave</th></tr>  
           <tr>
  	       <td  class="table">
              <div align="left">No of Days availed so far</div></td>
              <td>
              <input type="text" id="noofdaysavailed" onkeypress="return isNumberKey(event)" maxlength="4" name="noofdaysavailed" size="7" onblur="my_func(this.id)"/>
              </td>
              
         </tr>
         </table>
  </div>
 </td>
</tr>  
        
<tr >
<td rowspan="1" colspan="1">  
<div id="remarksdiv" style="display:block">         
     <table id="Existing3" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">         
         <tr>
  	       <td  class="table">
              <div align="left">Remarks</div></td>
              <td>
              <textarea name="remarks" id="remarks" rows="3" cols="60" onkeypress="return noEnter(event)" ></textarea>
              </td>        
         </tr>
   </table>

   </div> 
   </td>
</tr>
    <table id="Existing4" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">      
    <tr style="background-color: rgb(181,195,246);"style="background-color: rgb(181,195,246);">
	<td align="center" colspan="2"> 
	 <input type="button" name="cmdsubmit" value="SUBMIT" id="cmdsubmit" onclick="callServer('Add','null')"  style="width: 85px">	 
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll1()"/>
	 <input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close();"/>	
		
	</td>

</tr>
</table>   
      
      <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="70%" align="center">
          <tr class="tdH">
            <th>Type of Leave</th>         
            <th>Balance upto Limit</th>
            <th>Balance over Limit</th>           
            <th>Availed so far</th>          
            <th>Remarks</th>
             </tr>
             <tbody id="tlist" class="table">
          <!--  
          -->
          </tbody>
</table>         
</form>
</body>
</html>