<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Office wise cutoff Date</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Leave_orgn_cfgjs.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/CalendarControl_lasttenyears.js"></script>  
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


function officewisecutoff()
{

    var yer=document.officewise_cutooff_frm.output.value;
	document.officewise_cutooff_frm.action="../../../../Leave_orgn_cfgserv?output="+yer;
    document.officewise_cutooff_frm.method="POST";
    document.officewise_cutooff_frm.submit();

}

 
</script>
<body onload="callServer('Get','null')">

 <%
   Connection connection=null;
   Statement statement=null;
   ResultSet results=null;   
   PreparedStatement ps4=null;
   ResultSet rs4=null;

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
      
    //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

     Class.forName(strDriver.trim());
     connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());

       
       try
       {
            statement=connection.createStatement();
            connection.clearWarnings();
       }
       catch(SQLException e)
       {
              System.out.println("Exception in creating statement:"+e);
              return;
       }          
  }
  catch(Exception e)
  {         
         System.out.println("Exception in openeing connection:"+e);
         return;
  }  
 %>  
 <%
          
          PreparedStatement ps=null;
          ResultSet rs1=null;
 
          //HttpSession session=request.getSession(false);
          UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
          
          System.out.println("user id::"+empProfile.getEmployeeId());
          int empid=empProfile.getEmployeeId();
          int  oid=0;
          String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="";
          String olname=""; 
          String ownature="";
          
           try
          {
           
            ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            rs1=ps.executeQuery();
                 if(rs1.next()) 
                 {
                    oid=rs1.getInt("OFFICE_ID");
                 
                 }
            rs1.close();
            ps.close();
            ps=connection.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME from COM_MST_OFFICES a "+
            " left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE where OFFICE_ID=?" );
            ps.setInt(1,oid);
            rs1=ps.executeQuery();
                 if(rs1.next()) 
                 {
                    oname=rs1.getString("OFFICE_NAME");
                    oadd1=rs1.getString("OFFICE_ADDRESS1");
                    oadd2=rs1.getString("OFFICE_ADDRESS2");
                    ocity=rs1.getString("CITY_TOWN_NAME");
                    odist=rs1.getString("DISTRICT_NAME");
                    
                  }
            rs1.close();
            ps.close();
       
                 
           }
           catch(Exception e)
           {
             System.out.println(e);
           }
  
  %>
 <form name="officewise_cutooff_frm" id="officewise_cutooff_frm">
  <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
  <tr><th colspan="2" class="tdH">Officewise Cutoff Date</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
        <td>
        <input type="text" name="txtOffId" id="txtOffId" maxlength="6" size="6"  onblur="officedesig();callServer('Check','null');"  onkeypress="return isNumberKey(event)" />                   
         <div align="left" div name="offimg" id="offimg">
        <img src="../../../../images/c-lovi.gif" onclick="jobpopup();" alt="">
        </img>
        </div>
       
        </td>  
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" name="office_name" size="40" disabled="disabled"/> 
          </tr>
     
     <tr>
  	       <td  class="table">
              <div align="left">Date of Implement</div></td>
              <td>
             <input type="text" id="doimpl"  name="doimpl"  size="10"
             onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);" maxlength="10" /> 
  		     <img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.officewise_cutooff_frm.doimpl);" alt="Show Calendar"/>
  		     (dd/mm/yyyy)	
         </tr> 
   </table>
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center">
<tr>
		<td class="table">Existing Details</td>
		  <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
	</tr>
	
	
		 <tr class="tdH">
            <td colspan="2">
              <div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></div></td>
	</tr>
</table>
<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="70%" align="center">
<tr class="tdH">
		<th>Select</th>
		<th>Office ID </th>
		<th>Office Name</th> 
        <th>Date of Implement</th>
         
</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
	<tr>
         <td colspan="5" class="tdH">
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
		<input type="button" name="CmdPrint" value="PRINT" id="CmdPrint" onclick="officewisecutoff()"/>
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()" align="middle" />
			</div>
		</td>
	</tr>
</table>

</form>
</body>
</html>