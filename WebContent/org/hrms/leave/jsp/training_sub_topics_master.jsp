<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN""http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*, Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
  <head>
  <title>Training Sub Topics Master</title>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	<script type="text/javascript" src="../script/Leave_Accrual_Emp_Popup1.js">    </script>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../script/hrm_audit_para_details.js"></script>
  </head>
  <%

  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="",imp_date="",sysdates="";
    int count=0;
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
	                        // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                        ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
  
	                        Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
								request.getSession(false);
	              try
	              {
	        user_session=request.getSession(false);
			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)user_session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();
	              statement=connection.prepareStatement("Select Office_Id,To_Char(Date_Of_Implement,'dd/mm/yyyy')As Date_Of_Implement From Hrm_Leave_Orgn_Cfg");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
	              connection.clearWarnings();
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
        
	            try
 			   {
            Pstmt2.setInt(1,emp_code);
            results=Pstmt2.executeQuery();
                 if(results.next())
                 {
                    offid=results.getInt("OFFICE_ID");
                    offname=results.getString("office_name");
                 }
            results.close();
            Pstmt2.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
    	    try
 			{
            results=statement.executeQuery();
                 if(results.next())
                 {
                    imp_date=results.getString("Date_Of_Implement");
                 }
            results.close();
            statement.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
            try
 			{
 			statement=connection.prepareStatement("Select to_char(sysdate,'dd/mm/yyyy') as dates from dual");
            results=statement.executeQuery();
                 if(results.next())
                 {
                    sysdates=results.getString("dates");
                 }
            results.close();
            statement.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
  <body >
  
  <form name="OfficeSpecificReport" action="../../../../hrm_leave_el_accrual_sanc"  method="POST">
      <div align="left">
        <table cellspacing="2" cellpadding="3" border="1" width="100%">
        <tr><th colspan="6" class="tdH" align="center">Training Sub Topics Master</th></tr>
                 
       <tr>
			 <td class="table">Training Sub Topic Id</td>
			<td colspan="5" class="table">  <input maxlength="10" disabled=true name="Reply" id="Reply" size="10" value="" maxlength="10"
            >(Auto Generated) </td>
			</tr>
			<tr> <td class="table">Training Sub Major Topic Description</td>
			<td colspan="5" class="table"><input maxlength="10" name="Reply" id="Reply" size="30" value="" maxlength="30"/></td>
			</tr> 
			<tr> <td class="table">Associated Major Topic</td>
			<td colspan="5" class="table"><select><option value="1">Computer Programming</option>
			<option value="2">Water Conservation</option>
			 </select>			</tr> 
        </table>

      <table align="center" cellspacing="3" cellpadding="2" border="1" width="100%" >

      <tr class="tdH">
      <td >
          <div align="center">
     <input type="button" name="CmdAdd" value="Add" id="CmdAdd"  style="width: 85px"/>
     <input type="button" name="CmdUpdate" value="Update" id="CmdUpdate" style="width: 85px"/> 
     <input type="button" name="CmdDelete" value="Delete" id="CmdDelete" />
	<input type="button" name="CmdValidate" value="Validate" id="CmdValidate" style="width: 97px"/>
        <input type="button" name="CmdClear" value="Clear All" id="CmdClear"  style="width: 111px"/>
       <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/>  
       <input type="hidden" id="txtOffId" name="txtOffId" value="<%=offid%>" />
      </div>
      </td>
      </tr>
      </table>
      <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th >
              Select </th>
            <th >Sub Topic Id</th>
            <th >Sub Topic Description</th>
            <th >Major Topic</th>
          </tr>
          <tr>
          <td><a href="">Edit</a></td>
          <td>1</td>
          <td>Database</td>
          <td>Computer Programming</td>
          </tr>
           <tr>
          <td><a href="">Edit</a></td>
          <td>2</td>
          <td>Java</td>
          <td>Computer Programming</td>
          </tr>
          <tr>
          <td><a href="">Edit</a></td>
          <td>1</td>
          <td>Desalination</td>
          <td>Water Conservation</td>
          </tr>
          <tbody id="tb" class="table">
          </tbody>
        </table>
      </div>
      <input type="hidden" name="txtseloff">
      <input type="hidden" name="offids" value="<%=request.getAttribute("offid") %>">
      <input type="hidden" name="empids" value="<%=request.getAttribute("empids") %>">
      <input type="hidden" name="oldno" id="oldno" value="0"><input type="hidden" name="newno" id="newno" value="0">
    </form>
    
  </body>
</html>