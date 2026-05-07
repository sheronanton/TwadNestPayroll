
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Pay BreakUp Types</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/pay_breakup_type.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <%
      Connection con = null;
      String pay="";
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
                               //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection  
                               Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e);
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

                    }
        ResultSet rs=null,results=null;
Statement statement=null;
        PreparedStatement ps=null;
     


      


   %>
  <body id="bodyid" onload="call('get');">
  <!-- onload="call('get');" -->
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong> Pay BreakUp Types</strong>
              </div>
            </td>
          </tr>
        
          <tr class="table">
            <td>
              <div align="left">Pay BreakUp Code</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="code"   maxlength="8" size="6" id="code" 
                                                        style="width: 107px"/>
                        
                                                                      
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left" style="width: 423px">Pay BreakUp Description</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="desc"  maxlength="40" id="desc"  style="width: 242px"/>
                        
                                                                      
              </div>
            </td>
          </tr>
      <tr class="table">
            <td>
              <div align="left">Pay BreakUp Short Description</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="sh_desc"  id="sh_desc" maxlength="20" style="width: 242px"/>
                        
                                                                      
              </div>
            </td>
          </tr>     <tr class="table">
            <td>
              <div align="left">Applicable Percentage</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="percent"  id="percent" maxlength="3" style="width: 109px" onkeypress="return isNumberKey(event)"/>(%)
                        
                                                                      
              </div>
            </td>
          </tr>
       <tr class="table">
            <td>
              <div align="left">Remarks</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="remark"  id="remark" maxlength="100" style="width: 242px"/>
                        
                                                                      
              </div>
            </td>
          </tr>

          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="ADD"
                       onclick="call('Add')"/>

                <input type="button" name="update" id="update"
                       onclick="call('Update')" value="UPDATE"/>

                <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="call('Delete')"/>

                <input type="button" name="validate" id="validate" value="VALIDATE"
                       onclick="call('validate')"/>

                

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="clear1()"
                       />
              </div>
            </td>
          </tr>
        </table>

        <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
         <tr>
          <td class="table" style="width: 506px">Existing Details</td>
           <td class="table" style="width: 266px">
            No. Records to be Displayed&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>


      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>
          Pay BreakUp Code
          </th>
          <th>
          Pay BreakUp Description
          </th>
          <th>
           Pay BreakUp Short Description
          </th>
          <th>
           Applicable Percentage
          </th>
          
         
          </tr>
          <tbody id="tblList" class="table">
          
          </tbody>

      </table>
      <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></center>
        </td>
          </tr>
        <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="TXT">TEXT</option>
                         
                    
                            </select>
          <input type="button" name="print" id="print" value="REPORT" onclick="return call('print')"/>
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
         
      </table>

      </div>
    </form></body>
</html>