<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Leave Cutoff Other Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
 <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
 
<script type="text/javascript" src="../script/Leave_cutoff_other_detailsjs.js"> </script>
<script type="text/javascript" src="../script/before_calendar_1971.js"></script>   
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

</head>
<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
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
function Leavecutoffreport()
{

    var yer=document.Leave_cutoff_other_details_Frm.output.value;
	document.Leave_cutoff_other_details_Frm.action="../../../../Leave_cutoff_other_details_serv?output="+yer;
    document.Leave_cutoff_other_details_Frm.method="POST";
    document.Leave_cutoff_other_details_Frm.submit();

}

 
 
</script>

<body onload="callServer('Get','null')">

 <%
 int  oid=0;
 String oname="";
 String off_date="";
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

	         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
        
         ps=con.prepareStatement("SELECT " +
"  * " +
"FROM " +
"  ( " +
"    SELECT " +
"      OFFICE_ID " +
"    FROM " +
"      HRM_EMP_CURRENT_POSTING " +
"    WHERE " +
"      EMPLOYEE_ID=? " +
"  ) " +
"  aa " +
"LEFT OUTER JOIN " +
"  ( " +
"    SELECT " +
"      OFFICE_ID, " +
"      TO_CHAR(DATE_OF_IMPLEMENT,'dd/mm/yyyy') AS DATE_OF_IMPLEMENT, " +
"      UPDATED_BY_USER_ID, " +
"      UPDATED_DATE, " +
"      PROCESS_FLOW_ID " +
"    FROM " +
"      HRM_LEAVE_ORGN_CFG " +
"    WHERE " +
"      process_flow_id='FR' " +
"  ) " +
"  bb " +
"ON " +
"  aa.OFFICE_ID=bb.OFFICE_ID"

 );
         ps.setInt(1,empid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oid=results.getInt("OFFICE_ID");
                  off_date=results.getString("DATE_OF_IMPLEMENT");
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
 
 <form name="Leave_cutoff_other_details_Frm" id="Leave_cutoff_other_details_Frm"> 
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Leave CutOff Other Details</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
            <td colspan="2">
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" value="<%=oname%>" disabled="disabled" size="60"/>
            <input type="hidden" name ="of_date" id="of_date" value="<%=off_date%>"/>
             </td>
          </tr>
          
    <tr> <th class="tdH" colspan="2" align="left">Employee Details</th></tr>
          <tr>
            <td class="table">Employee Id </td>
            <td><input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5" onblur="met();callServer('Check','null')" onkeypress="return isNumberKey(event)"/>                  
            <img id="offimg" style="display:block"; src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">        
          </tr>
          <tr>
            <td class="table">Employee Name </td>
            <td><input type="text" id="emp_name" name="emp_name" disabled="disabled"/>
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td> <input type="text" id="desg_name" name="desg_name" disabled="disabled" size="40"/>
          </tr>
           <tr> <th class="tdH" colspan="2" align="left">Leave Details</th></tr>
         <tr>
           	<td  class="table">
              <div align="left">Office Cut-off Date</div>
            </td>
            <td colspan="1">
              <div align="left">
        <input type="text" name="of_date4" 	id="of_date4"  readonly="readonly" maxlength="10" value="<%=off_date%>" class="disab" />
               
              </div>
            </td>
          </tr>  
          <tr>
           	<td  class="table">
              <div align="left">Cut off Date</div>
            </td>
            <td colspan="1">
              <div align="left">
        <input type="text" name="cod"
			id="cod" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="new_dt_cmpr();if(checkcurdt(this)==true)return checkdt(this);"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Leave_cutoff_other_details_Frm.cod,0,0);" alt="Show Calendar"/>(dd/mm/yyyy)    
              </div>
            </td>
          </tr>  
       
        <tr>
           	<td  class="table">
              <div align="left">Last Surrender Date</div>
            </td>
            <td colspan="1">
              <div align="left">
                <input type="text" name="last_surrender_dt"
			id="last_surrender_dt" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="dt_cmr1_blur(this);if(checkcurdt(this)==true)return checkdt(this);"/>
            <img id="2" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Leave_cutoff_other_details_Frm.last_surrender_dt,0,0);" alt="Show Calendar" />(dd/mm/yyyy)    
              </div>
            </td>
          </tr>  
          
           <tr>
           	<td  class="table">
              <div align="left">Last Date of EL Credit</div>
            </td>
            <td colspan="1">
              <div align="left">
                <input type="text" name="last_date_of_el_credit"
			id="last_date_of_el_credit" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="dt_cmr1_blur(this);if(checkcurdt(this)==true)return checkdt(this);"/>
            <img id="3" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Leave_cutoff_other_details_Frm.last_date_of_el_credit,0,0);" alt="Show Calendar" />(dd/mm/yyyy)   
              </div>
            </td>
          </tr>  
          
           <tr>
           	<td  class="table">
              <div align="left">Last Service Verified Date</div>
            </td>
            <td colspan="1">
              <div align="left">
                <input type="text" name="last_service_verified_dt"
			id="last_service_verified_dt" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="dt_cmr1_blur(this);if(checkcurdt(this)==true)return checkdt(this);"/>
            <img id="4" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Leave_cutoff_other_details_Frm.last_service_verified_dt,0,0);" alt="Show Calendar" />(dd/mm/yyyy)   
              </div>
            </td>
          </tr>  
            

	 <tr class="tdH">
    <td colspan="2">
           <div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> 
			
			<input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> 
			
			<input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></div>
		</td>
	</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="70%"
	align="center">
<tr>
		<td class="table">Existing Details</td>
		  <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20" selected="selected">20</option>
                </select>
          </td>
	</tr>
</table>
<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="70%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Employee ID</th>
		<th>Cut off Date</th>
        <th>Last Surrender Date</th>
         <th>Last Date of EL Credit</th>
         <th>Last Service Verified Date</th>             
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
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="70%" align="center">
	<tr>
	<td class="tdH">
              <div align="center">
                        <select name="output">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            
                              <option value="HTML">HTML</option>
                           </select>                      
		<input type="button" name="CmdPrint" value="PRINT" id="CmdPrint" onclick="Leavecutoffreport()"/>
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()" align="middle" />
			</div>
		</td>
	</tr>
</table>

</form>
</body>
</html>