<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <script type="text/javascript" src="../scripts/Limit_UserID_Create.js"></script>
  <link href="../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<title>User Account Creation By Range</title>
</head>
<body>
<form name="frmValidationSummaryRep">
<%
  
  Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  
  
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

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  
  %>
  
    <table cellspacing="3" cellpadding="2" border="1" width="100%">
             
                <tr>
                  <td  class="tdH" align="center" colspan=2><strong>User Account Creation By Range</strong></td>
             </tr>
             <tr>
             <td colspan="2">
             Enter Employee ID
             </td></tr>
                <tr class="table">
    
                  <td>
                   From </td>
                  <td>
                    <div align="left"  id='divrankwhole'>
                    <input type="text" name="fromtxt" id="fromtxt" onkeypress="return isNumberKey(event)"/></div>          </td>
               </tr> 
               <tr class="table">  
                  <td>To  </td>
     
        <td><input type="text" name="totxt" id="totxt" onkeypress="return isNumberKey(event)" onblur="loademployee()"/></td>
        </tr>  
  
  </table>
  
  <table cellspacing="3" cellpadding="2" border="1" width="100%">
  <tr>
          <td colspan="4" class="tdH" align="center"><b>Employee Details</b></td>
   </tr>
   <tr class="tdH">
   			<th>Employee Id</th>
   			<th>Employee Name</th>
        	<th>Designation</th>
        	<th>Office Name</th>
   </tr>
   
   <tbody id="tlist" >
   </tbody>
   
   
  </table>
  <table cellspacing="3" cellpadding="2" border="1" width="100%">
  <tr><td class="tdH" align="center">  <input type="button" id="subconfirm" name="subconfirm" value="Create" onclick="confirmlogin()"> 
  <input type="button" id="Clear" name="Clear" value="Clear" onclick="clearAll()" > <input type="button" name="CmdExit" value="Exit" id="CmdExit" onclick="self.close()" align="middle" style="width: 65px"/></td></tr>
 
  </table>
  </form>
   <div id="PHPDATA" > </div>
</body>
</html>