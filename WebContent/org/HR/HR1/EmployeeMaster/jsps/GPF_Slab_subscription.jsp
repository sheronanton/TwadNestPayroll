<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <script type="text/javascript" src="../scripts/GPF_Slab_Subscription.js">  </script>
   
      <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/CalendarControl.js"></script>
<title>Slab SubScription</title>
</head>
<body id="bodyid" onload="call('get');"><form name="Hrm_TransJoinForm"  id="Hrm_TransJoinForm">
     
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Slab Subscription</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Slab Subscription Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Slab Subscription Id</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="slabid" id="slabid" maxlength="10"   onkeypress="return  numbersonly1(event,this)" size="10"  />
                   
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Salary From</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="salaryfrom" id="salaryfrom" maxlength="8" size="10"  onkeypress="return  numbersonly1(event,this)" />
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Salary To</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="salaryto" id="salaryto" maxlength="8" size="10"  onkeypress="return  numbersonly1(event,this)"  />
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Minimum Subscription Amount</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="subamount" id="subamount" maxlength="8" size="10" onblur="subamount1()"  onkeypress="return  numbersonly1(event,this)" />
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Date Effective from</div>
            </td>
             <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="date" id="date"/>
                 
                <img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('date'));" alt="Show Calendar"></img>
              </div>
            </td>
          </tr>
          
          
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="ADD"
                       onclick="call('Add')"/>
                 
                <input type="button" name="update" id="update"
                       onclick="call('Update');" value="UPDATE"/>
                 
                <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="call('Delete')"/>
                 
                <input type="button" name="clear" id="clear" value="CLEAR ALL"
                       onclick="clear1();"/>
              </div>
            </td>
          </tr>
        </table>
         
        <table cellspacing="3" cellpadding="2" border="1" width="100%"
               align="center">
          <tr>
            <td class="table">Existing Details</td>
            
          </tr>
        </table>
        
         
        <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="100%" align="center">
          <tr class="tdH">
            <th>Select</th>
             <th>Slab Id</th>
            <th>Salary From</th>
            <th>Salary To</th>
            <th>Min.Subscription Amount</th>
            <th>Date Effective From</th>
             </tr>
             <tbody id="tlist" class="table">
          
          </tbody>
         
        </table>
                 <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
               align="center">
          <tr>
            <td class="tdH">
              <div align="center">
                <input type="button" name="CmdExit" value="EXIT" id="CmdExit"
                       onclick="Exit()" align="middle"/>
              </div>
            </td>
          </tr>
        </table>
      </div>
    </form></body>
</html>