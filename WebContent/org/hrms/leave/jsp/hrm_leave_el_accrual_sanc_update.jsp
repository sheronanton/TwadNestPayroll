<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*, Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
  <head>
  <title>Update Earned Leave Accrual Sanction Details</title>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	<script type="text/javascript" src="../script/Leave_Accrual_Emp_Popup1.js">    </script>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
  <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script> 
         <!--   	<script type="text/javascript" src="../../../Library/scripts/checkDate_new.js">  </script>-->
    <script type="text/javascript" src="../script/hrm_leave_el_accrual_sanc.js"></script>
  </head>
  <%

  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="",imp_date="",sysdates="";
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
	                      //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                      ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
  
	                      Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
								request.getSession(false);
	              try
	              {
	        user_session=request.getSession(false);
			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)user_session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();
	              statement=connection.prepareStatement("Select Office_Id,To_Char(Date_Of_Implement,'dd/mm/yyyy')As Date_Of_Implement From Hrm_Leave_Orgn_Cfg");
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
    try
 			{
            results=statement.executeQuery();
                 if(results.next())
                 {
                    imp_date=results.getString("Date_Of_Implement");
                 }
            results.close();
            statement.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
     try
 			{
 			statement=connection.prepareStatement("Select to_char(sysdate,'dd/mm/yyyy') as dates from dual");
            results=statement.executeQuery();
                 if(results.next())
                 {
                    sysdates=results.getString("dates");
                 }
            results.close();
            statement.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
  <body >
  
  <form name="OfficeSpecificReport" action="../../../../hrm_leave_el_accrual_sanc"  method="POST">
      <div align="left">
        <table cellspacing="2" cellpadding="3" border="1" width="100%">
        <tr><th colspan="6" class="tdH" align="center">Earned Leave Accrual Sanction Details - Update/Delete</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="6" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td colspan="5" class="table"><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4"> <input type="hidden" id="offids" name="offids" value="<%=offid%>"size="4">
            <input type="hidden" id="sysdates" name="sysdates" value="<%=sysdates%>"/>  
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td colspan="5" style="width: 374px" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>
          <tr>
          <th colspan="6" align="left" style="background-color: rgb(181,195,246);">Accrual Sanction Details</th>
          </tr>
          <tr>
			 <td class="table">Implementation Date</td>
			<td colspan="5" class="table"><input type="text" id="impdate" name="impdate" value="<%=imp_date%>" disabled="true" size="10"/> <input type="hidden" id="update_form" name="update_form" value="update_form" /></td>
			</tr>
       <tr>
			 <td class="table">Accrual Sanction Id</td>
			<td colspan="5" class="table">  <input  name="eid" id="eid" size="10"  onblur="callServer('Get', 'null');" /><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupLoanID();"/></td>
			</tr>
			  <tr> <td style="width: 208px" class="table">Year & Month of Accrual</td>
			<td colspan="5" class="table">  
			<input maxlength="4" name="year" id="year" size="6" onblur="year_val(this)" onkeypress="return numbersonly1(event,this)"/>/ <select name="month" id="month" onchange="mon_val(this)">
			<option value="0">Select Month</option>
			<option value="1">January</option>
			<option value="7">July</option>
			</select></td>
			</tr>
			  <tr> <td class="table">Sanction Proceedings No.</td>
			<td colspan="5" class="table"><input maxlength="40" name="prono" id="prono" size="40" /> </td>
			</tr> 
			      <tr>
			 <td class="table" style="width: 251px">Sanction Proceedings Date</td>
			<td  colspan="5" class="table" style="width: 437px"> 
			 <input maxlength="10"  name="prodate" id="prodate" size="10" value="" maxlength="10"
            onfocus="javascript:vDateType='3'; "
            onkeypress="return calins(event,this);"
            onblur="if(checkcurdt(this)==true)return checkdt(this);"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.OfficeSpecificReport.prodate);" alt="Show Calendar"> </td>
			</tr>
			 <tr> <td class="table">Sanction Authority Name</td>
			<td colspan="5" class="table"><input maxlength="40" name="AuthName" id="AuthName" size="40" /> </td>
			</tr> 
			 <tr> <td  class="table">Sanction Authority Designation</td>
			<td colspan="5" class="table"><input maxlength="40" name="AuthDesg" id="AuthDesg" size="40" /> </td>
			</tr> 
 <tr class="table">
           <td align="center"><input type="button" name="empl" id="empl" onclick="servicepopup()" value="Select Employees"/></td>
           <td align="right">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" onchange="changepagesize()">
                  <option value="5">5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
           </td>
          </tr>
        </table>
<table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th rowspan="2" >
              Select All <input type="checkbox" name="chkall" onclick="sellectall()"></th>
            <th rowspan="2">Employee ID </th>
            <th rowspan="2">Employee&nbsp;Name</th>
            <th rowspan="2">Designation</th>
            <th rowspan="2">Last SR Verified Date</th>
             <th colspan="2" align="center">EL Balance as on Date</th>
            <th rowspan="2">No. of Days EL Accrual</th>
            <th colspan="2" align="center">Net EL Balance as on Date </th>
            <th rowspan="2">Reason For Credit</th>
            <th rowspan="2">Remarks</th>
          </tr>
          <tr class="tdH">
            <th> EL Credit</th>
            <th> EL Credit </th>
            <th>Net EL Credit </th>
            <th>Net EL Credit</th>
          </tr>
          <tbody id="tb" class="table">
          </tbody>
        </table>
     
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="100%" >
 
   <tr class="tdH">
      <td>
       <table align="center"  cellspacing="3" cellpadding="2" border="0" width="100%" >
       <tr >
       <td width="30%">
          <div align="left"> <div id="divpre" style="display:none"></div> </div>
      </td>
       <td width="40%">
          <div align="center"><table border="0"><tr><td> <div id="divcmbpage" style="display:none" >
          Page&nbsp;&nbsp;<select name="cmbpage" id="cmbpage" onchange="changepage()"></select> <br></br><br>&nbsp;</br>
         &nbsp;&nbsp; <input type="button" name="empl" id="empl" onclick="DeleteEmp()" value="Delete Employee(s) from Grid"/>
          </div></td><td><div id="divpage"></div></td></tr></table> </div>
      </td>
      <td width="30%">
          <div align="right"> <div id="divnext" style="display:none"></div> </div>
      </td>
      </tr>
      </table>
      </tr>
      <tr class="tdH">
      <td >
          <div align="center">
	<input type="hidden" name="CmdAdd" value="Submit" id="CmdAdd" onclick="callServer('Add','null')"  style="width: 85px">
	 <input type="button" name="CmdUpdate" value="Update" id="CmdUpdate" onclick="callServer('Update','null')" style="width: 85px"/> <input type="button" name="CmdDelete" value="Delete" id="CmdDelete" onclick="callServer('Delete','null')"/>
	<input type="hidden" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" style="width: 97px"/>
	 <input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearUpdate()" style="width: 111px"/>			

      </div>
      </td>
      </tr>
      <tr>
<td align="center"><input type="hidden" id="txtOffId" name="txtOffId" value="<%=offid%>" /><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option></select> <input type="submit" name="Print" value="Report" id="Print"> <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
	</tr>
      </table>
      </div>
      <input type="hidden" name="txtseloff">
      <input type="hidden" name="offids" value="<%=request.getAttribute("offid") %>">
      <input type="hidden" name="empids" value="<%=request.getAttribute("empids") %>">
       <input type="hidden" name="oldno" id="oldno" value="0"><input type="hidden" name="newno" id="newno" value="0">
    </form>
    
  </body>
</html>