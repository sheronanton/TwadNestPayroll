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
<script type="text/javascript" src="../script/DeputPopup.js">

</script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  </head>
  <body>
  

<%
  Connection connection=null;
    PreparedStatement statement=null;
 
     ResultSet rset=null;
  
	 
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
	                           
	                      //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
	                          Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());

	              try
	              {
	                statement=connection.prepareStatement("select OTHER_DEPT_ID,OTHER_DEPT_NAME from HRM_MST_OTHER_DEPTS ORDER BY OTHER_DEPT_NAME");
	                //connection.clearWarnings();
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           }
	          catch(Exception e1)
	          {
	             System.out.println("Exception in openeing connection:"+e1);
	          }

  
 %>
  
  
  <form name="Deput_EmpSearch" id="Deput_EmpSearch">
      <p>&nbsp;</p>
      <table border="0" width="80%" align="center">
        <tr>
          <td>
            <div align="center">
              <table cellspacing="2" cellpadding="3" border="1" width="100%">
                <tr class="tdH">
                  <th align="center" colspan="2">SELECTION OF DEPUTATION EMPLOYEE </th>
                </tr>
                <tr class="tdH">
                  <th align="left" colspan="2">Employee Search Criteria Page</th>
                </tr>
                <tr class="table">
                  <td>
                      Department From Which Deputed</td>
                  <td>
                    
                      <select name="department" id="department">
          <option value="0" selected="true">Select Department</option>
		 <%
			rset=statement.executeQuery();
			String data="";
			while(rset.next())
			{
			data=rset.getString(1);
		 out.println("<option value="+data+">"+rset.getString(2)+" </option>");
			
			}
			
		  %>
                     </select>  
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="2">
                    <div align="center">
                      <input type="button" name="submit" value="Go" id="submit"
                             onclick="load()"/>
                    </div>
                  </td>
                </tr>
               
              </table>
               
              
               
              
            </div>
          </td>
        </tr>
      </table>
            
      <div id="search">
      <table border="0" width="80%" align="center">
        <tr>
          <td>
   
            <div id="table_content" align="center" style="display:none;">
            
              <table cellspacing="2" id="load_row" name="load_row" cellpadding="3" border="1" width="100%">
                <tr class="tdH">
                  <th align="center">Select </th>
                   <th align="center" style="height: 46px"> Deputationist Name </th>
                   <th align="center" style="height: 34px"> Designation in TWAD Board  </th>
                   <th align="center"> Posting Order Date </th>
                </tr>
                
                <tr class="table">
                  <td colspan="4">
                    <div align="center">
                      <input type="button" name="submit" value="Submit" id="submit"
                             onclick="return submit_btn()"/>
                             <input type="button" name="cancel" value="Close" id="cancel"
                             onclick="self.close()"/>
                          &nbsp; <font size="4">Page   <select name="cmbpage" id="cmbpage" style="height: 33px" onchange="changepage();"></select></font> 
                    </div>
                  </td>
                </tr>
                </table>
          
                </div>
                     
                </td>
                </tr>
                </table>
                <div style="display:none">
                <input type="radio" name="empid" id="empid"></input> </div>
                
                </div>
                 </form>
                
  </body>
</html>