<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>Selection of Employee</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../script/exist_loan.js">
    </script>
    <link href="../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  </head>
  <body onload="bodyload()"><form name="HRM_EmpSearch" id="HRM_EmpSearch">
      
      <p>&nbsp;</p>
      <table border="0" width="80%" align="center">
        <tr>
          <td>
            <div align="center">
              <table cellspacing="2" cellpadding="3" border="1" width="100%">
                <tr class="table">
                  <td align="left">GPF No.</td>
                  <td align="left">
                  <table border="0" width="100%">
                          <tr>
                            
                                    <td align="right">
                                                <div align="right">
                                            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" onchange="changepagesize()">
                                              <option value="5" >5</option>
                                              <option value="10" selected="selected">10</option>
                                              <option value="15">15</option>
                                              <option value="20">20</option>
                                            </select>
                                            </div>
                                     </td>
                        </tr>
                </table>
                    
                  </td>
                </tr>
              </table>
               
              <table id="mytable" align="center" cellspacing="3" cellpadding="2"
                     border="1" width="100%">
                <tr class="tdH">
                  <th>Select</th>
                  <th>LOAN DESC</th>
                  <th>Cut Off Date</th>
                  <th>SANC PROCEEDING NO</th>
                  <th>SANC PROCEEDING DATE</th>
                  <th>LOAN AMOUNT</th>
                  <th>TOTAL INSTALMENTS</th>
                   <th>recover_date</th>
                    <th>LAST_RECOVERED_INST_NO</th>
                     <th>last_recoverd</th>
                      <th>RECOVD_INST1_AMOUNT</th>
                       <th>RECOVD_INST1_PERIOD_MTHS</th>
                        <th>RECOVD_INST2_AMOUNT</th>
                         <th>RECOVD_INST2_PERIOD_MTHS</th>
                           <th>RECOVD_INST3_AMOUNT</th>
                         <th>RECOVD_INST3_PERIOD_MTHS</th>
                          <th>BAL_AMT_TOBE_RECOVERED</th>
                           <th>REMARKS</th>
                            <th>RECOVD_INST3_PERIOD_MTHS</th>
                         
                </tr>
                <tbody id="tb" class="table">
          
         
                </tbody>
              </table>
               
              <table align="center" cellspacing="3" cellpadding="2" border="1"
                     width="100%">
                <tr class="tdH">
                  <td>
                    <table align="center" cellspacing="3" cellpadding="2"
                           border="0" width="100%">
                      <tr>
                        <td width="30%">
                          <div align="left">
                            <div id="divpre" style="display:none"></div>
                          </div>
                        </td>
                        <td width="40%">
                          <div align="center">
                            <table border="0">
                              <tr>
                                <td>
                                  <div id="divcmbpage" style="display:none">
                                    Page&nbsp;&nbsp;<select name="cmbpage"
                                                            id="cmbpage"
                                                            onchange="changepage()"></select>
                                  </div>
                                </td>
                                <td>
                                  <div id="divpage"></div>
                                </td>
                              </tr>
                            </table>
                          </div>
                        </td>
                        <td width="30%">
                          <div align="right">
                            <div id="divnext" style="display:none"></div>
                          </div>
                        </td>
                      </tr>
                    </table>
                  </td>
                </tr>
                <tr class="tdH">
                  <td>
                    <div align="center">
                      <input type="button" id="cmdsubmit" name="Submit"
                             value="Submit" onclick="btnsubmit()"></input>
                       
                      <input type="button" id="cmdcancel" name="cancel"
                             value="Cancel" onclick="btncancel()"></input>
                    </div>
                  </td>
                </tr>
              </table>
            </div>
          </td>
        </tr>
      </table>
    </form></body>
</html>