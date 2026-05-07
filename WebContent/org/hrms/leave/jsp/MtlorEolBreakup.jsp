<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Leave Cutoff Details for MTL/EOL</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/MtlorEolBreakup.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
	<!--   <script type="text/javascript"
	src="../../../Library/scripts/jquery.maskedinput.js"></script>  -->
	

   <script type="text/javascript"
	src="../script/CalendarControl.js"></script>
	 <script type="text/javascript"
	src="../../../../jalert/alertbox.js"></script>
	 <script type="text/javascript"
	src="../../../../jalert/jquery.easing.1.3.js"></script>
		 <script type="text/javascript"
	src="../../../../jalert/jquery.min.js"></script>
		 <script type="text/javascript"
	src="../../../../jalert/style.css"></script>
	
<script type="text/javascript" >
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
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

$(function($){
   $("#fromdate").mask("99/99/9999");
   $("#sanprodate").mask("99/99/9999");
});





function onBeforeUnloadAction()
{  
   
   var currRow = document.getElementById("tlist").rows.length;
        currRow=parseInt(currRow);
        if(currRow>0)
        {
      var flag = false;
        
    var mesg = "If you exit this window without submitting this data, "+
                      "your requested data  will not be saved . "+
                      "Would you like to continue to exit this window?";
   
      if(flag)
      {
          
          window.beforeunload = null;
       } else {
            
               return  mesg;
      }
     }
     else
     {
     }
}
window.onbeforeunload = unloadPage;


function unloadPage() {

 var currRow = document.getElementById("tlist").rows.length;
        currRow=parseInt(currRow);
        if(currRow>0)
        {

 var mesg = "If you exit this window without submitting this data, "+
                      "your requested data  will not be saved . "+
                      "Would you like to continue to exit this window?";
  if (window.event) {
   
    if (window.event.clientX > 0 && window.event.clientY < 0) {
    
     
       return  mesg;
    }
  }
  else
  window.self.close;
  }
  else
  window.self.close;
}

 
</script>



</head>
<body id="bodyid" >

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

	            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
 
 <form name="Leave_cutoff_details_Frm_popup" id="Leave_cutoff_details_Frm_popup">
 
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center" style="border-collapse: collapse">
  <tr><th colspan="2" class="tdH">Leave CutOff Details (MTL/EOL Breakup Details)</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
            <td class="table">
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td class="table"><input type="text" id="office_name" value="<%=oname%>" disabled="disabled" size="60"/> 
          </tr>
          
          
  <tr> <th class="tdH" colspan="2" align="left">Employee Leave Details</th></tr>
  
   <tr>
           	<td  class="table">
              <div align="left">Leave Type ID</div></td>
            <td class="table">
           <select name="leavetypeid" id="leavetypeid" onchange="callServer('loadempid')">
                    <option value="0">---Select Leave type--- </option>
                    <%try
                    {
                   ps=con.prepareStatement("select LEAVE_TYPE_CODE,LEAVE_TYPE_NAME from HRM_LEAVE_TYPES_MST where LEAVE_TYPE_CODE in ('EOLMC','EOLWM','MTL')" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 %>
                  <option value="<%=rs.getString("LEAVE_TYPE_CODE") %>"><%=rs.getString("LEAVE_TYPE_NAME") %></option>
                 <%
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } %>
                    </select>
                     
            </td>
            </tr>
          <tr>
            <td class="table">Employee Id </td>
             <td class="table">
                    <div align="left">                                             
                <select name="txtEmployeeid" id="txtEmployeeid" onchange="met();">
                <option value="0">---Select Employee ID---</option>
                </select>
                    </div>
                  </td> 
          </tr>
         
          <tr>
            <td class="table">Employee Name </td>
            <td class="table"><input type="text" id="emp_name" name="emp_name" disabled="disabled"/>
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td class="table"> <input type="text" id="desg_name" name="desg_name" disabled="disabled" size="50"/>
          </tr>          
            <tr>
           	<td  class="table">
              <div align="left">Cut off Date</div>
            </td>
            <td colspan="1" class="table">
              <div align="left">
          <input type="text" name="cod"
			id="cod" value="" maxlength="10" disabled="disabled"/>            
              </div>
            </td>
          </tr>  
           
          
          <tr>
           	<td  class="table">
              <div align="left">No of Days Availed</div>
            </td>
            <td colspan="1" class="table">
              <div align="left">
          <input type="text" name="noofdaysavailed"
			id="noofdaysavailed" value="" maxlength="3" size="7" disabled="disabled"/>            
              </div>
            </td>
          </tr> 
    <tr> <td class="tdH" colspan="2" align="left" width="70%"><b>MTL/EOL Breakup Details</b></td></tr> 
    
      <tr>
  	       <td  class="table">
              <div align="left">Transaction SLNO</div></td>
              <td class="table">
              <input type="text" id="slno" onkeypress="return numbersonly1(event,this)" name="slno"  disabled="disabled" size="7"/>(System Generated)</td>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">From Date</div></td>
              <td class="table">
             <input type="text" id="fromdate"  name="fromdate"  size="10"
             onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="datecheck();" maxlength="10" /> 
  		     <img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Leave_cutoff_details_Frm_popup.fromdate);" alt="Show Calendar"/>
  		    <br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">No of Days</div></td>
              <td class="table">
             	<input type="text" id="noofdays"  name="noofdays" onkeypress="return numbersonly1(event,this);" size="5" onblur="todatechecked()" maxlength="3"/> 	    
         </tr>  
        <tr>
  	       <td  class="table">
              <div align="left">To Date</div></td>
              <td class="table">
             <input type="text" id="todate"  name="todate" size="10" disabled="disabled" /> 
  		      
         </tr>  
         
        
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding No</div></td>
              <td class="table">
              <input type="text" id="sanprono"  name="sanprono" size="40"/></td>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding Date</div></td>
              <td class="table">
              <input type="text" id="sanprodate" size="10" name="sanprodate"
              onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);datecheck2();" maxlength="10" >
              <img id="fromimg" src="../../../../images/calendr3.gif" 
               onclick="showCalendarControl(document.Leave_cutoff_details_Frm_popup.sanprodate);" alt="Show Calendar"/>  
                   (dd/mm/yyyy)
             </td>
         </tr>   
          <tr>
  	       <td  class="table">
              <div align="left">Sanction office id</div>
           </td>
              <td class="table">
              <input type="text" id="sanofficeid" onkeypress="return numbersonly1(event,this)"  value="<%=oid%>"  onblur="officedesig();" name="sanofficeid"  size="5">
              <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();"/>
              </td>
         </tr> 
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Office Name</div>
           </td>
              <td class="table">
              <input type="text" id="sanofficename" onkeypress="return isNumberKey(event)" size=40  value="<%=oname%>"  name="sanofficename" disabled="disabled">
              </td>
         </tr>   
         
         <tr>
  	       <td  class="table">
              <div align="left">Remarks</div></td>
              <td class="table">
              <textarea name="remarks1" id="remarks1" rows="4" cols="40" onkeypress="return noEnter(event)"></textarea>
              </td>              
         </tr>    
     </table>  
     
      <table id="Existing4" cellspacing="3" cellpadding="3" border="1" width="70%" align="center" style="border-collapse: collapse">      
    <tr style="background-color: rgb(181,195,246);"style="background-color: rgb(181,195,246);">
	<td align="center" colspan="2"> 
	<input type="hidden" id="hid_value"  name="hid_value"></input>
	 <input type="button" name="cmdAdd" value="ADD" id="cmdAdd" onclick="stateChanged();"  style="width: 85px">
	 <input type="button" name="cmdUpdate" value="UPDATE" id="cmdUpdate" onclick="update()"  style="width: 85px" disabled="disabled">
	 <input type="button" name="cmdDelete" value="DELETE" id="cmdDelete" onclick="del()"  style="width: 85px" disabled="disabled">
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()"/>
	 <input type="button" name="exit" value="EXIT" id="exit" onclick="self.close();"/>	
	</td>
</tr>
</table><br>   
<table id="Existing" cellspacing="2" cellpadding="3" border="1" style="border-collapse: collapse"
               width="70%" align="center">
          <tr class="tdH">
            <th>Select</th>    
          
            <th>From Date</th>
            <th>No of Days</th>
            <th>To Date</th>
            <th>Remarks</th>
             </tr>
             <tbody id="tlist" class="table">
          </tbody>
</table> 

<table id="Existing5" cellspacing="3" cellpadding="3" border="1" width="70%" align="center" style="border-collapse: collapse">

 <tr style="background-color: rgb(181,195,246);"style="background-color: rgb(181,195,246);">
 
<td align="center" colspan="2"> 

 <input type="button" name="submit" value="Submit" id="submit" onclick="Additon();"  style="width: 85px">

</td>
 </tr>



</table>


</form>
</body>
</html>
          