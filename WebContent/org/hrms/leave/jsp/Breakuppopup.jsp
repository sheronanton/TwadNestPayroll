<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Leave Break up Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Breakuppopup.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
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
 <table id="Existing" cellspacing="3" cellpadding="3" border="1" width="70%" align="center">     
    <tr> <td class="tdH" colspan="6" align="left" width="70%"><b>MTL/EOL Breakup Details</b></td></tr> 
    
      <tr>
  	       <td  class="table">
              <div align="left">Trancsaction SLNO</div></td>
              <td>
              <input type="text" id="slno" onkeypress="return isNumberKey(event)" name="slno"  disabled="disabled" size="7"/>(System Generated)</td>
         </tr>  
       <tr>
  	       <td  class="table">
              <div align="left">No of Days Availed</div></td>
              <td>
              <input type="text" id="noofdaysavail" onkeypress="return isNumberKey(event)" name="noofdaysavail" size="7"/></td>
         </tr>  
         
        
         
         <tr>
  	       <td  class="table">
              <div align="left">From Date</div></td>
              <td>
             <input type="text" id="fromdate"  name="fromdate"  size="10" /> 
  		     <img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Leave_cutoff_details_Frm_popup.fromdate);" alt="Show Calendar"/>	
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">No of Days</div></td>
              <td>
             	<input type="text" id="noofdays"  name="noofdays" onkeypress="return isNumberKey(event)" size="5" onblur="todatechecked()"/> 	    
         </tr>  
        <tr>
  	       <td  class="table">
              <div align="left">To Date</div></td>
              <td>
             <input type="text" id="todate"  name="todate" size="10" disabled="disabled" /> 
  		      
         </tr>  
         
        
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding No</div></td>
              <td>
              <input type="text" id="sanprono"  name="sanprono" size="7"/></td>
         </tr>  
         <tr>
  	       <td  class="table">
              <div align="left">Sanction Proceeding Date</div></td>
              <td>
              <input type="text" id="sanprodate" onkeypress="return isNumberKey(event)" name="sanprodate">
              <img id="fromimg" src="../../../../images/calendr3.gif" 
                   onclick="showCalendarControl(document.Leave_cutoff_details_Frm_popup.sanprodate);" alt="Show Calendar"/>  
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
         
         <tr>
  	       <td  class="table">
              <div align="left">Remarks</div></td>
              <td>
              <textarea name="remarks1" id="remarks1" rows="3" cols="30"></textarea>
              </td>
              
         </tr>    
     </table>  
           

<table  cellspacing="3" cellpadding="2" width="70%" border="1" align="center">
  <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="ADD"
                       onclick="stateChanged();"/> </div>
  </td>
          </tr>
</table>
<table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="70%" align="center">
          <tr class="tdH">
            <th>Select</th>
             <th>No of Days Availed</th>
            <th>From Date</th>
            <th>No of Days</th>
            <th>To Date</th>
            <th>Remarks</th>
             </tr>
             <tbody id="tlist" class="table">
          <!--  
          -->
          </tbody>
</table>
<table  cellspacing="3" cellpadding="2" width="70%" border="1" align="center">
  <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="Submit" id="Submit" value="Submit" onclick="callparentwin()"/> 
               
                <input type="button" name="Delete" id="Delete" value="Delete" onclick="deleteRow('tlist')" /> </div>
  </td>
          </tr>
</table>
</form>
</body>
</html>
