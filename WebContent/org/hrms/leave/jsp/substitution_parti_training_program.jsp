<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN""http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*, Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
  <head>
  <title>Substitution of Participants for a Training Program</title>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	<script type="text/javascript" src="../script/Leave_Accrual_Emp_Popup1.js">    </script>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../script/hrm_audit_para_details.js"></script>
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
	                        // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
        <tr><th colspan="6" class="tdH" align="center">Substitution of Participants for a Training Program</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="6" align="left"> Office Details</th></tr>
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
          <th colspan="6" align="left" style="background-color: rgb(181,195,246);">Training program Details</th>
          </tr>
          
       <tr>
			 <td class="table">Training Program Id</td>
			<td colspan="5" class="table">  <input  name="eid" id="eid" size="10"/></td>
			</tr>
			  <tr> <td class="table">Training Program Name</td>
			<td colspan="5" class="table"><input maxlength="40" name="Audit_name" id="Audit_name" size="40" /> </td>
			</tr> 
			 <tr> <td  class="table">Scheduled From</td>
			<td colspan="5" class="table"><input maxlength="10"  name="Audit_Period" id="Audit_Period" size="10" value="" maxlength="10"
            onfocus="javascript:vDateType='3'; "
            onkeypress="return calins(event,this);"
            onblur="if(checkcurdt(this)==true)return checkdt(this);"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.OfficeSpecificReport.Audit_Period);" alt="Show Calendar"> To 
            <input maxlength="10"  name="Audit_Period_to" id="Audit_Period_to" size="10" value="" maxlength="10"
            onfocus="javascript:vDateType='3'; "
            onkeypress="return calins(event,this);"
            onblur="if(checkcurdt(this)==true)return checkdt(this);"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.OfficeSpecificReport.Audit_Period_to);" alt="Show Calendar"> 
 </td>
			</tr> 
		
			  <tr> <td class="table">Training Conducted at</td>
			<td colspan="5" class="table"><input maxlength="20" name="Audit_name" id="Audit_name" size="40" /> </td>
			</tr> 
			
			 <tr>
          <th colspan="6" align="left" style="background-color: rgb(181,195,246);">List of Participants Selected</th>
          </tr>

 <tr class="table">
           <td colspan="6" align="right">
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
            <th >
              Select All <input type="checkbox" name="chkall" onclick="sellectall()"></th>
            <th >Employee ID </th>
            <th >Employee&nbsp;Name</th>
            <th >Designation</th>
            <th >Status</th>
            <th >Office</th>
          </tr>
          <tbody id="tb" class="table">
          </tbody>
        </table>
      <table align="center" cellspacing="3" cellpadding="2" border="1" width="100%" >
 
   <tr class="tdH">
      <td colspan="2">
       <table align="center" cellspacing="3" cellpadding="2" border="0" width="100%" >
       <tr >
       <td width="30%">
          <div align="left"> <div id="divpre" style="display:none"></div> </div>
      </td>
       <td width="40%">
          <div align="center"><table border="0"><tr><td> <div id="divcmbpage" style="display:none" >
          Page&nbsp;&nbsp;<select name="cmbpage" id="cmbpage" onchange="changepage()"></select> 
         &nbsp;&nbsp; 
          </div></td><td><div id="divpage"></div></td></tr></table> </div>
      </td>
      <td width="30%">
          <div align="right"> <div id="divnext" style="display:none"></div> </div>
      </td>
      </tr>
      </table>
      </tr>
      <tr class="tdH">
      <td colspan="2">
          <div align="center">
     <input type="button" name="CmdAdd" value="Remove Existing" id="CmdAdd"  />
      
	
        
       <input type="button" name="exit" value="Add Substitute" id="exit" onclick="self.close()"/>  
       
      </div>
      </td>
      </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td  class="table">  <input  name="Employeeid" id="Employeeid" onblur="met()" size="10" /><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"/>
			</td>
			</tr>
			<tr> <td class="table">Employee Name</td>
			<td  class="table"><input name="ename" id="ename" size="30" disabled=true/> </td>
			</tr> 
			<tr> <td class="table">Designation</td>
			<td class="table"><input name="edesg" id="edesg" size="30" disabled=true/> </td>
			</tr> 
      <tr class="tdH">
      <td colspan="2">
          <div align="center">
     <input type="button" name="CmdAdd" value="Substitute" id="CmdAdd"  />
     <input type="hidden" name="CmdUpdate" value="Update" id="CmdUpdate" onclick="callServer('Update','null')" style="width: 85px"/> <input type="hidden" name="CmdDelete" value="Delete" id="CmdDelete" onclick="callServer('Delete','null')"/>
	<input type="hidden" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" style="width: 97px"/>
        <input type="hidden" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearAll()" style="width: 111px"/>
       <input type="button" name="exit" value="Cancel" id="exit" onclick="self.close()"/>  
       <input type="hidden" id="txtOffId" name="txtOffId" value="<%=offid%>" />
      </div>
      </td>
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