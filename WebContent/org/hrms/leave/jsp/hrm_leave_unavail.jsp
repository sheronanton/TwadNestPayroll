<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"
	import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Conversion Of Unavailed Portion Of Joining Time</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate_new.js"></script>
<script type="text/javascript" src="../script/hrm_leave_unavail.js"></script>
<script>


function diff()
{
var d=parseInt(document.leave_unavail.ejt.value);
var e=parseInt(document.leave_unavail.ajt.value);
//alert(d)
//alert(e)
var r=d-e;
document.leave_unavail.ujt.value=r;
//alert(r);
}

</script>
</head>




<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  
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
	                           
	                       //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
<form id="leave_unavail" name="leave_unavail" method="get">
<table cellspacing="3" cellpadding="2" border="1" width="80%"
	align="center">
	<tr>
		<th colspan="2" class="tdH" align="center">Conversion Of Unavailed Portion Of Joining Time</th>
	</tr>
	<tr>
		<th style="background-color: rgb(181, 195, 246);" colspan="2"
			align="left">Office Details</th>
	</tr>
	<tr>
		<td class="table">Office Id</td>
		<td class="table"><input type="text" id="offid" name="offid"
			value="<%=offid%>" disabled="disabled" size="4"></td>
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
			 <td class="table">Employee Id<font color="#e70000"></font></td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)"  onblur="met();"  ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			
			<tr>
		<th colspan="2" align="left"
			style="background-color: rgb(181, 195, 246);">Details</th>
	</tr>
	<tr>
		<td class="table" style="width: 251px">Conversion Sl.No</td>
		<td class="table" style="width: 437px"><input maxlength="6"
			name="slno" id="slno" size="6" onblur="callServer('Get', 'null');"
			style="width: 38px" disabled="disabled">(System Generated)
		</td>
	</tr>
	<tr>
		<td class="table">Transfer Order No</td>
		<td class="table"><input maxlength="50" name="ton" id="ton"
			size="50" value="" 
			 >
		</td>
	</tr>

	<tr>
		<td style="width: 208px" class="table">Transfer Order Date</td>
		<td class="table"><input maxlength="10" name="tod" id="tod"
			size="10" value="" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" maxlength="10" ><img
			src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.leave_unavail.tod,0,0);"
			alt="Show Calendar"/ ></td>
	</tr>

	<tr>
		<td class="table">Relieval  Order No</td>
		<td class="table"><input maxlength="50" name="ron" id="ron"
			size="50" value="" ></td>
	</tr>
	
	
	
          <tr>
			 <td style="width: 251px"  class="table">  Relieval  Order Date <font color="#e70000"></font></td>
			<td  class="table" style="width: 437px"> 
			 <input maxlength="10"  name="rod" id="rod" size="10" value="" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" maxlength="10"><img
			src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.leave_unavail.rod,0,0);"
			alt="Show Calendar"/ ></td>
			</tr>
			
			<tr>
		<td class="table">Transferred from Office</td>
		<td class="table"><input maxlength="4" name="txtOffice_Id" id="txtOffice_Id"
			size="4"  onchange="loadOffice(document.leave_unavail.txtOffice_Id.value);" onblur="callServer('Get_off_id', 'null');" >  <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="OfficeList" onclick="jobpopup('txtOffice_Id','txtOfficeName')" alt="" id="off_img" name="off_img"></img>  <input type="hidden" name="dept_id" id="dept_id"/> </td>
	</tr>
	
	<tr>
		<td class="table"></td>
		<td class="table"><input maxlength="50" name="txtOfficeName" id="txtOfficeName"
			size="50" value="" disabled="disabled" ></td>
	</tr>
	<tr>
		<td class="table">Joining Office </td>
		<td class="table"><input maxlength="4" name="txtOffice_Id1" id="txtOffice_Id1"
			size="4" value="" onchange="loadOffice1(document.leave_unavail.txtOffice_Id1.value);" onblur="callServer('Get_off_id1', 'null');"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="OfficeList" onclick="jobpopup('txtOffice_Id1','txtOfficeName1')" alt="" id="off_img1" name="off_img1"></img>  <input type="hidden" name="dept_id1" id="dept_id1"/> </td>
	</tr>
	<tr>
		<td class="table"></td>
		<td class="table"><input maxlength="50" name="txtOfficeName1" id="txtOfficeName1"
			size="50" value="" disabled="disabled" ></td>
	</tr>
	<tr>
		<td class="table">Joining Date</td>
		<td class="table"><input maxlength="10" name="jd" id="jd"
			size="10" value="" onblur="check_date()"  onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" maxlength="10"><img
			src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.leave_unavail.jd,0,0);"
			alt="Show Calendar"/ ></td>
	</tr>
	
	
	<tr>
		<td class="table">Eligible Joinig Time(In Days)</td>
		<td class="table"><input maxlength="2" name="ejt" id="ejt"
			size="2" value=""  onblur="check_date()" onkeypress="return numbersonly1(event,this)"></td>
	</tr>
	
	<tr>
		<td class="table">Availed Joinig Time(In Days)</td>
		<td class="table"><input maxlength="2" name="ajt" id="ajt"
			size="2" value="" onblur="diff();grt();" onkeypress="return numbersonly1(event,this)"></td>
	</tr>
	
	<tr>
		<td class="table">Unavailed  Joinig Time(In Days)</td>
		<td class="table"><input maxlength="2" name="ujt" id="ujt"
			size="2" value="" disabled="disabled" onkeypress="return numbersonly1(event,this)"></td>
	</tr>
	<tr>
		<th style="background-color: rgb(181, 195, 246);" colspan="2"
			align="left">Approving Authority </th>
	</tr>
	
	<tr>
		<td style="width: 251px">Name</td>
		<td class="table" style="width: 437px"><input maxlength="40"
			name="app_name" id="app_name" size="40" value="" >
		</td>
	</tr>
	<tr>
		<td class="table" style="width: 251px">Designation</td>
		<td class="table" style="width: 437px"><input maxlength="40"
			name="app_desg" id="app_desg" size="40" value="" 
			></td>
	</tr>


</table>





<table cellspacing="3" cellpadding="2" border="1" width="80%"  align="center">

	
	
	
	

	<tr style="background-color: rgb(181, 195, 246);"
		style="background-color: rgb(181,195,246);">
		<td align="center" colspan="2"><input type="button"
			name="CmdAdd" value="Add" id="CmdAdd"
			onclick="callServer('Add','null')" style="width: 85px">  <input
			type="button" name="CmdClear" value="Clear All" id="CmdClear"
			onclick="clearAll()" style="width: 111px" /><input type="button"
			name="exit" value="Exit" id="exit" onclick="self.close()"></td>


	</tr>

</table>
</form>

<br>

</body>
</html>

