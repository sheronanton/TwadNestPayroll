<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
 <title>Leave Holidays Master</title>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />


    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
    
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrms_leave_holidays_master_JS.js"></script>

	 <script type="text/javascript">
 

  
  </script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
  </head>
 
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
 			up=(UserProfile)session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();

	          //    statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
			 Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
             connection.clearWarnings();
           
	              }
	              catch(Exception e1)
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
	                statement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           
	         
 try
	              {
	                statement1=connection.prepareStatement("select LOAN_REASON_CODE,LOAN_REASON_DESC from HRM_LNADV_LOAN_REASON_MST");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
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
  
  <body id="bodyid" onload="callServer('Get','null');" >
  <form name="leave_holiday"  id="leave_holiday">
     
      <div align="center">
<table cellspacing="3" cellpadding="2" border="1" width="100%">
<tr><td colspan=2><input type="hidden" id="off_id" name="off_id" value="<%=offid %>"></input></td></tr>
	<tr class="tdH">
		<td colspan="2">
		<div align="center"><strong>Holidays Master</strong></div>
		</td>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Closed Holiday Serial No:<br>(System Generated)</div>
		</td>
		<td>
		<div align="left"><input type="text" name="sno" id="sno" disabled="disabled" class="disab" ></input></div>
		
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Closed Holiday Description :</div>
		</td>
		<td>
		<div align="left"><input type="text" name="holiday_description" id="holiday_description" >
		
		
		
		</div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Closed Holiday Date :</div>
		</td>
		<td align="left"><input maxlength="10" name="holiday_date" id="holiday_date" size="10" value="" readonly="readonly"/> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('holiday_date'));" alt="Show Calendar"/>

		</td>
	</tr>
	<tr class="table"><td align="left">Type Of Holiday :</td><td align="left"><input type="radio" id="ch" name="holiday_type" value="CH" checked="checked" >Closed Holiday &nbsp;&nbsp;&nbsp;&nbsp;<input type="radio" name="holiday_type" id="rh" value="RH">Restricted Holiday</td></tr>

	


	
		<tr class="tdH">
			<td colspan="2">
			<div align="center"><input type="button" name="CmdAdd"
				value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> 
				<input
				type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
				onclick="callServer('Update','null')"  disabled="disabled" /> 
				<input
				type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
				onclick="callServer('Delete','null')" disabled="disabled" /> 
				<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled="disabled" /> 
			<input type="button" name="cmdreport" value="PRINT" id="cmdreport" onclick="print_report()" />
		        <input
				type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
				onclick="clearAll()" /></div>
			</td>
		</tr>
</table>
</div>
     <table cellspacing="3" cellpadding="2" border="1" width="100%"
               align="center">
          <tr>
            <td class="table">Existing Details</td>
              <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5">5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select></td>
          </tr>
        </table>
        
         
        <table id="Existing" cellspacing="2" cellpadding="8" border="1"
               width="100%" align="center">
              
          <tr class="tdH">
            <th align="center">Select</th>
             <th align="center">Holiday Description</th>
             <th align="center"> Holiday Date </th>
             <th align="center">Type Of Holiday</th>
            
             </tr>
             <tbody id="tblList" class="table">
          <!--  
          -->
          </tbody>
   	<tr>
         <td colspan="9" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>
          <input type="button" onclick="self.close()" value="Exit" name="closed" id="closed" /> </center>
        </td>
          </tr>      
        </table>
                    
    </form></body>
</html>                                                   
                                                                                                                                                    