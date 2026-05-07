<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>

<html>
<head>
<script type="text/javascript" src="../scripts/GPF_Loan_Reason.js"> </script>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>GPF Withdrawal Reason</title>
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
</head>

<body id="bodyid" onload="call('get');"><form name="Hrm_TransJoinForm" id="Hrm_TransJoinForm">
    <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;

  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
    
   try
  {
  
             ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

            ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;

             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  try{
	  
  ps=con.prepareStatement("select WITHDRAW_TYPE,WITHDRAW_TYPE_DESC from HRM_GPF_WITHDRAWAL_TYPE" );
  results=ps.executeQuery();
 
     
     
                    
      
 
 
  %>
   
   
   
   <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Withdrawal Reasons</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">GPF Withdrawal Reasons Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Withdrawal Reason Id</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="reasonid" id="reasonid" maxlength="10"  size="15"  />
                   
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Withdrawal Reason Description</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="loanreason" id="loanreason" maxlength="50" size="30"  />
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td>
              <div align="left">Withdrawal Types</div>
            </td>
            <td>
              <div align="left">
              <% while(results.next()) 
              { %>
               <input type="checkbox" name="withdrawtype" id="withdrawtype" value="<%=results.getString(1) %>"><%=results.getString(2) %><br>
               <%  }
  results.close();
  ps.close();%>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Applicable Rule</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="rule" id="rule" maxlength="100" size="30"  />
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
             <th>Withdrawal Reason Id</th>
            <th>Reason Description</th>
            <th>Applicable Rule</th>
              <th>Withdrawal Types</th>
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
    </form>
    <%}catch(Exception e){out.println(e);} %>
    
    </body>
</body>
</html>