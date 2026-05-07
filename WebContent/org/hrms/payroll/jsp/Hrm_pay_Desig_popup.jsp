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
    <script type="text/javascript" src="../scripts/Desigsearch.js">
    </script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
  </head>
  <body>
  <form name="Desigsearch" id="Desigsearch">
      <p>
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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
            Class.forName(strDriver.trim());
            connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
   
  %>
      </p>
   <table align="center"  cellspacing="3" cellpadding="2" border="1" width="80%" style="border-collapse: collapse">
              <tr style=" background-color: rgb(181,195,246);">
         <td align="center" colspan="2" style="width: 139px" class="tdH">
         SELECTION OF AN EMPLOYEE
        </td>
          </tr>
       <tr class="table">
            <td colspan="5" class="tdH">
            Designation Criteria
            </td>
          </tr>
          <tr class="table">
                  <td>
                    <div align="left">Designation</div>
                  </td>
                  <td>
                    <div align="left">
                      <table cellspacing="2" cellpadding="3" border="0"
                             width="100%">
                        <tr>
                          <td>Service Group</td>
                          <td>
                            <div id="divdes" style="visibility:hidden">Designation</div>
                          </td>
                        </tr>
                        <tr>
                          <td>
                            <select name="cmbsgroup" id="cmbsgroup"
                                    onchange="getDesignation()">
                              <option value="0">Select Service Group</option>
                              <%
           ResultSet rs=null;
           try
           {
           ps=connection.prepareStatement("select SERVICE_GROUP_ID,SERVICE_GROUP_NAME from HRM_MST_SERVICE_GROUP  order by SERVICE_GROUP_NAME");
            rs=ps.executeQuery();
              int strcode=0;
            String strname="";          
            while(rs.next())
            {
                strcode=rs.getInt("SERVICE_GROUP_ID");
                strname=rs.getString("SERVICE_GROUP_NAME");
                out.println("<option value='"+strcode+"'>"+strname+"</option>");
            }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
           finally
          {
                rs.close();
                ps.close();
          
          }    
                
        %>
                            </select>
                          </td>
                          <td>
                            <select name="cmbdes" id="cmbdes"
                                    style="visibility:hidden" ></select>
                          </td>
                        </tr>
                      </table>
                    </div>
                  </td>
                </tr>
      </table>
      
               
             
               
              <table align="center"  cellspacing="3" cellpadding="2" border="1" width="80%" style="border-collapse: collapse">
                <tr style=" background-color: rgb(181,195,246);">
                 <td >
          <div align="center">
      <input type="button" name="go" value="Go " id="Go"  onclick="getdesig()"/>
      </div>                      </tr>
                    </table>
                 
               
      
    </form></body>
</html>