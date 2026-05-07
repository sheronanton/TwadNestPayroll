<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<% System.out.println("This is my jsp1");%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.servlets.GPF_Authorisation_Interest_Notification"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Authorisation Note For GPF Interest</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript"
            src="../../../../Library/scripts/checkDate.js"></script>
              
    <!-- <script type="text/javascript"       src="../../../../../org/Library/scripts/CalendarControl.js"></script>-->
    <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet"
          media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
    <script type="text/javascript" src="../scripts/GPF_Authorisation_Interest_Notification.js">  </script>
  	
    <style type="text/css">
		.cal {font-family:verdana; font-size:12px;}
	</style>
  </head>
  <body id="bodyid" >
  <form name="Hrm_GpfSettlementForm">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Authorisation Note For GPF Interest</strong>
              </div>
            </td>
          </tr>
          
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Employee Details</div>
            </td>
          </tr>
                   
           <tr class="table">
            <td>
              <div align="left">GPF NO<font color="#ff2121">*</font></div>  <div id="req_no" name="req_no">
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtGpfNo" id="txtGpfNo"  onkeypress="return  numbersonly1(event,this)"
                       maxlength="6" size="6" onchange="call('Get');" />
                       <img src="../../../../../images/c-lovi.gif" width="20"
                     height="20" alt="empList" onclick="servicepopup();"></img>
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td>
              <div align="left">Employee Name</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="comEmpId" id="comEmpId" size="40"
                       readonly="readonly" style="background-color: #ececec"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">
                Employee ID 
               
              </div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtEmpId" id="txtEmpId" style="background-color: #ececec" readonly="readonly"   maxlength="6" size="6"/>
                                
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Designation</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="designation" id="designation" size="40"
                       readonly="readonly" style="background-color: #ececec"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">DOB</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtDOB" id="txtDOB" maxlength="10"
                       readonly="readonly" size="10"
                       style="background-color: #ececec"/><!--<img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_TransJoinForm.txtDOB);" alt="Show Calendar" ></img>-->
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Relieval Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Reason For Relieval
              
              </div>
              
            </td>
            <td>            
              <div align="left">                 
                 <input type="radio" name="radRlv" id="radioRetired" value="SAN" checked="checked" />Super-Annuation
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                 <input type="radio" name="radRlv" id="radioVrs" value="VRS"  />VRS
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                 <input type="radio" name="radRlv" id="radioDied" value="DTH"  />Death
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Relieval  Date
              </div>
              <div align="left">
              <font color="#ff2121"><span id="spanRelieveDate"> </span></font>
              </div>
              
            </td>
            <td colspan="2">
              <div  align="left">
                <input type="text" class="cal" name="date2" id="date2" 
                			maxlength="10" size="10"                			
                            onfocus="javascript:vDateType='3';"
                            onblur="return checkRelieveDate(this);"
                            
                            onkeypress="return calins(event,this);" />
                 
                <img src="../../../../../images/calendr3.gif" id="imgDate2"  onclick="showCalendarControl(document.getElementById('date2'));"  alt="Show Calendar"></img>
                
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Period upto which interest to be calculated
              <font color="#ff2121">*</font>
              </div>
            </td>
            <td colspan="2">
              <div  align="left">
              
              	<select id="listYear"   >
                	<option>Select-Year</option>
                </select>
                <select id="listMonth" >
                	<option>Select-Month</option>
                </select>
                
              </div>
            </td>
          </tr>
         <!--
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Authorisation Note Details</div>
            </td>
          </tr>
          
           <tr class="table">
            <td>
              <div align="left">
                Authorisation Serial Number               
              </div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtAuthSlNo" id="txtAuthSlNo" style="background-color: #ececec" readonly="readonly"   maxlength="10" size="10"/> &nbsp;&nbsp;(System Generated)
                                
              </div>
            </td>
          </tr>
          
          
          <tr class="table">
            <td>
              <div align="left">
                Financial Year               
              </div>
            </td>
            <td>
            
              <div align="left">
              	<select id="listFinanceYear"  >
                	<option>Select-Finance-Year</option>
            	</select>
               
                                
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td>
              <div align="left">Proceeding No:
              <font color="#ff2121">*</font>
              </div>
              
            </td>
            <td>            
              <div align="left">
                 <input type="text" name="txtMDProc" id="txtMDProc"  maxlength="40"   size="40"/>
              </div>
            </td>
          </tr>
           
           <tr class="table">
            <td>
              <div align="left">Proceeding  Date</div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="date1" id="date1" 
                			maxlength="10" size="10"
                            onfocus="javascript:vDateType='3';"
                            onblur="return checkdt(this);"
                            onkeypress="return calins(event,this);"  />
                 
                <img src="../../../../../images/calendr3.gif"  id="imgDate1" onclick="showCalendarControl(document.getElementById('date1'));"  alt="Show Calendar"></img>
              </div>
            </td>
          </tr>
          --> 
          
          <tr class="table">
           <td colspan="2">
           	<div align="center"><font color="#ff2121"><span id="spanFinalErrorStatus" > </span></font></div>
           </td>
          </tr>
        
        </table>
         
        
        
         

         <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
               align="center">
          <tr class="tdH">
            <td >
              <div align="center">
                <input type="button" name="addBtn" id="addBtn" value="ADD"
                       onclick="call('Add');"/>
                 
                <input type="button" name="updateBtn" id="updateBtn" value="UPDATE"
                       onclick="call('Update');" />
                 
                <input type="button" name="validateBtn" id="validateBtn" value="VALIDATE"
                       onclick="call('Validate');"/>
                <input type="button" name="deleteBtn" id="deleteBtn" value="DELETE"
                       onclick="call('Delete');"/>
                 <input type="button" name="clearBtn" id="clearBtn" value="CLEAR"
                       onclick="clearData();"/>
                 <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="Exit()" align="middle"/> 
               
                
              </div>
            </td>
          </tr>          
        </table>
        
        <!-- 
         <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="100%" align="center">
          <tr class="tdH">
            <th>Select</th>
            <th>Auth Sl No</th>      
            <th>Relieve Reason</th>
            <th>Relieve Date</th>
            <th>Interest Date</th>
            <th>Finance Year</th>
            
            <th>Proceeding No</th>
            <th>Proceeding Date</th>
            
                     
          </tr>
             <tbody id="tMasterList" class="table">
          
          </tbody>
         
        </table>
        -->
       
        
        
      </div>
  
    </form></body>
</html>