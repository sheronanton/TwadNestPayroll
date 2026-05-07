
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Supplement purpose details</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/Hrm_pay_supplement_purposejs.js">  </script>
  

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
<script type="text/javascript">
 function paybillprocess()
{

    var yer=document.paybill_process_status.output.value;
	document.paybill_process_status.action="../../../../Hrm_pay_supplement_serv?output="+yer;
    document.paybill_process_status.method="POST";
    document.paybill_process_status.submit();

}


function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}


</script> 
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
                                //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection 
                                Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e);
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

                    }
     



   %>
  <body id="bodyid" onload="call('get')">
  <!-- onload="call('get');" -->
  <form name="paybill_process_status" id="paybill_process_status">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Supplement Purpose Details</strong>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Supplement Purpose ID</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="status_id" id="status_id" onkeypress="return isNumberKey(event)" disabled="disabled" maxLength="3" size="3"  style="width: 56px"/>(System Generated)
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Supplement Purpose Description</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="status_desc" id="status_desc" onBlur="javascript:this.value=this.value.toUpperCase();" maxLength="40" size="40"  />
              </div>
            </td>
          </tr> 
          
           <tr class="table">
            <td>
              <div align="left">Supplement Purpose Short Description</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="alias_id" id="alias_id" onBlur="javascript:this.value=this.value.toUpperCase();" maxLength="40" size="30"  />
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
          <td class="table">Existing Details</td>
           <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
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
            Supplement Purpose ID
          </th>
          <th>
            Supplement Purpose Description
          </th> 
          <th>
            Supplement Purpose Short Name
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
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
          </table>
   <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">
	<tr>
	<td class="tdH">
              <div align="center">
                        <select name="output">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            
                              <option value="HTML">HTML</option>
                           </select>                      
		<input type="button" name="CmdPrint" value="PRINT" id="CmdPrint" onclick="paybillprocess()"/>
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()" align="middle" />
			</div>
		</td>
	</tr>
</table>
      </div>
    </form>
 </body>
</html>