<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<%@ page contentType="text/html;charset=windows-1252"%>

<html>
  <head>
  
   
    <title>Leave History Details</title>
  
 
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../../Library/scripts/CalendarControl.js"></script>
    
<script type="text/javascript"
	src="../../../../Library/script/checkDate.js"></script>
<script type="text/javascript" src="../scripts/Employee_leave_history_details_JS.js"></script>

 <title>Employee Leave History Details</title>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />

  </head>
  <% 
       Connection con = null;
       Connection connection=null;
       PreparedStatement ps=null,ps2=null;
         try {
                    
                                 ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                 String ConnectionString="";
                                 String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                 String strdsn=rs1.getString("Config.DSN");
                                 String strhostname=rs1.getString("Config.HOST_NAME");
                                 String strportno=rs1.getString("Config.PORT_NUMBER");
                                 String strsid=rs1.getString("Config.SID");
                                 String strdbusername=rs1.getString("Config.USER_NAME");
                                 String strdbpassword=rs1.getString("Config.PASSWORD");
                                // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
 
                                Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e); 
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                       
                    }
   %>
  
  <body id="bodyid" onload="div_close();">
  <form name="emp_leave_history" id="emp_leave_history" method="post" action="../../../../../Employee_Leave_History_Details_Serv"   onsubmit="return nullcheck();" >
     
      
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="4">
              <div align="center">
                <strong>Employee Leave History Details</strong>
              </div>
            </td>
          </tr>
         <tr class="table" >
            <td colspan='2' width="40%">
              <div align="left">Select Employee Id</div>
            </td>
           <td colspan='2' width="60%">
                <input maxlength="5" name="emp_id" id="emp_id" size="5" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met();"><img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">
               </td>   
               </tr>      
          <tr class="table">
            <td colspan='2'>
              <div align="left">Name</div>
            </td>
            <td colspan='2'>
              <div align="left">
                <input type="text" name="emp_name" id="emp_name"  disabled="disabled" />                 
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan='2'>
              <div align="left">Designation</div>
            </td>
            <td colspan='2'>
              <div align="left">
                <input type="text" name="designation" id="designation" maxLength="5" size="30" onkeypress="return  numbersonly1(event,this)" disabled="disabled"/>
              </div>
</td>
</tr>
<tr class="table">
            <td colspan='2'> 
              <div align="left">Leave History</div>
            </td>
            <td colspan='2' >
              <div align="left">
               <select name="leave_his" id="leave_his" onchange="div_close()">
                              <option value="all">ALL</option>
                              <option value="period">Leave History Period</option>
                            
                </select>
              </div>
            </td>
          </tr>
<tr class="table">
            <td colspan='2'> 
              <div align="left">Report Output</div>
            </td>
            <td colspan='2' >
              <div align="left">
               <select name="report" id="report">
                              <option value="PDF">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                              <option value="HTML">HTML</option>
                </select>
              </div>
            </td>
          </tr>
       
           <tr id="tbody">
           <td class="table">From Date</td>
           <td class="table"> <input maxlength="10" name="from_date" id="from_date" size="10" value="" readonly="readonly"> <img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('from_date'));" alt="Show Calendar"/> </td>
           <td class="table">To Date</td>
           <td class="table"> <input maxlength="10" name="to_date" id="to_date" size="10" value="" readonly="readonly"> <img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('to_date'));" alt="Show Calendar"/> </td>
           
           </tr>
     
    
          <tr>
            <td colspan=4 align="center" class="tdH">
               <input type="submit" value="Submit" />
               <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close()" align="middle"/>
             
            </td>
          </tr>          
        </table>   
    </form></body>
</html>                                                   
                                                                                                                                                    