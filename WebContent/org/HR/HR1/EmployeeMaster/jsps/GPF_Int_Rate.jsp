<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>   
      <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/CalendarControl.js"></script>
          <script type="text/javascript" src="../scripts/GPF_Int_Rate.js">  </script>
             <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/checkDate.js"></script>
             <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<title>GPF Interest Rate</title>
</head>
<body id="bodyid" onload="call('get');"><form name="Hrm_TransJoinForm"  id="Hrm_TransJoinForm">
     <%
     try{
     Calendar cal=Calendar.getInstance();
     int year=cal.get(Calendar.YEAR);
     %>
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Interest Rate</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">GPF Interest Rate Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
              
                <select name="year" id="year">
                        <option value="<%=""+(year-1)+"-"+(year) %>" selected="selected">
                   <%=""+(year-1)+"-"+(year)  %>
                  </option>
                        <% 
                        int ye=year;
                        for(int i=1;i<10;i++)
                        {
						ye=year-i;
						
                              %>
                  <option value="<%=""+(ye-1)+"-"+(ye)%>"><%=""+(ye-1)+"-"+(ye)%>
                  </option> 
                  <%} %>
                  
                </select>
                   
              </div>
            </td>
          </tr>
     
           <tr class="table">
            <td>
              <div align="left">Rate Of Interest</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="rateofinterest" id="rateofinterest" maxlength="6" size="10" onkeypress="return filter_real(event,this,2,2)"   />
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Interest Calculation Type</div>
            </td>
            <td>
              <div align="left">
                 <input type="radio" name="caltype" id="caltype" value="Annual" checked="checked" />Annual
                 
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
              
                 <input type="radio" name="caltype"  value="Monthly" />Monthly Rest
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Date Effective from</div>
            </td>
             <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="edate" id="edate" onfocus="javascript:vDateType='3';" onkeypress="return calins(event,this);" onblur="return checkdt(this);"/>
                 
                <img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('edate'));" alt="Show Calendar"></img>
              </div>
            </td>
          </tr>
            <tr class="table">
            <td>
              <div align="left">Proceedings Date</div>
            </td>
             <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="prodate" id="prodate" onfocus="javascript:vDateType='3';" onkeypress="return calins(event,this);" onblur="return checkdt(this);"/>
                 
                <img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.getElementById('prodate'));" alt="Show Calendar"></img>
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Proceedings No</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="prono" id="prono" maxlength="42" size="20" onblur="lengthcheck()"  />
              </div>
            </td>
          </tr>
         
           <tr class="table">
            <td>
              <div align="left">Remarks</div>
            </td>
            <td>
              <div align="left">
                <textarea id="remarks" name="remarks" rows="5" cols="40"
                          style="algin:left;"></textarea>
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
             <th>Financial Year</th>
           
            <th>Rate Of Interest % </th>
           <th>Interest Calculation Type</th>
            <th>Date Effective From</th>
             <th>Proceedings Date</th>
             <th>Proceedings No</th>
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
    <%}catch(Exception e){out.println(e);
    System.out.println(e);} %>
</html>
