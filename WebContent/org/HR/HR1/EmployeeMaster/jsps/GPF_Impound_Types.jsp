<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <script type="text/javascript" src="../scripts/GPF_Impound_Types.js">  </script>
   
      <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/CalendarControl.js"></script>
<title>Impound Types</title>
</head>
 <body id="bodyid" onload="call('get');"><form name="Hrm_TransJoinForm"  id="Hrm_TransJoinForm">
     
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Impound Types</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Impound Type Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Impound Type Id</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="impoundid" id="impoundid" maxlength="10"  size="12"  />
                   
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Impound Description</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="impounddesc" id="impounddesc" maxlength="30" size="30"  />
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
             <th>Impound Type Id</th>
            <th>Impound Type Description</th>
           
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