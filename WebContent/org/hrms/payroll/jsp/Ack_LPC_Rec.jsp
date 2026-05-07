
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
       
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Acknowledgement Of LPC Received</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 	
 	
   <script type="text/javascript"  src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

    <script type="text/javascript" src="../script/Ack_LPC_Rec.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}

.green
{
	background-color: rgb(193,255,193);
}

</style>
  </head>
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
  finally
  {
  }
             
             
           
Statement statement=null;
       
        
        int auto_no=0;

        
  
  
  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0;
    
   
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           //COM_MST_OFFICES_VIEW
            ps=connection.prepareStatement("SELECT aa.OFFICE_ID, " +
"  aa.office_name, " +
"  bb.ACCOUNTING_UNIT_ID " +
"FROM " +
"  (SELECT p.OFFICE_ID, " +
"    v.office_name " +
"  FROM HRM_EMP_CURRENT_POSTING p, " +
"    com_mst_offices_view v " +
"  WHERE EMPLOYEE_ID=? " +
"  AND v.office_id  = p.office_id " +
"  )aa " +
"LEFT OUTER JOIN " +
"  (SELECT * " +
"  FROM FAS_MST_ACCT_UNITS " +
"  WHERE accounting_unit_id NOT IN('999','5','6') " +
"  )bb " +
"ON aa.OFFICE_ID=bb.ACCOUNTING_UNIT_OFFICE_ID");
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                    oname=results.getString("office_name");
                    unit_id=results.getInt("ACCOUNTING_UNIT_ID");
                 
                 }
            results.close();
            ps.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
  <body id="bodyid" >
  <!-- onload="call('get');" -->
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Acknowledgement Of LPC Received</strong>
              </div>
            </td>
          </tr>
          <tr>
          <td colspan="2" class="tdH"><strong>
          Office Details</strong>
          </td>
          </tr>
          <tr>
          <td>Office ID</td><td> <input type="text" name="off_id" id="off_id" value="<%=oid %>" readonly="readonly"  ></td></tr>
           <tr>
          <td>Office Name</td>
          <td> <input type="text" name="off_name" id="off_name"   value="<%=oname %>"  readonly="readonly"  size="40">
          </td></tr>
           <tr>
          <td>Account Unit </td>
          <td> <input type="text" name="ac_unit" id="ac_unit"   value="<%=unit_id %>" readonly="readonly"   size="8">
          </td></tr>

          <tr>
          <td colspan="2" class="tdH"><strong>
          Employee Details</strong>
          </td>
          </tr>
          <tr>
          <td>Employee ID</td><td> <input type="text" name="txtEmployeeid" id="txtEmployeeid"  maxlength="5" size="5" onkeypress="return isNumberKey(event)" onblur="met();" /> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR23();"></td></tr>
           <tr>
           <!--  onchange=" doFunction('loadempedit','null');" -->
          <td>Employee Name</td><td> <input type="text" name="emp_name" id="emp_name" disabled="disabled" ></input></td></tr>
          <tr>
          <td>Designation</td><td> <input type="text" name="desg" id="desg" disabled="disabled" ></input></td></tr>
          <tr>
          <td colspan="2" class="tdH"><strong>
         LPC Details</strong>
          </td>
          </tr>
           <tr>
           <td>LPC Issued Sl.No</td><td> <input type="text" name="lpc_slno" id="lpc_slno" disabled="disabled" size="6"></input></td></tr>
            <tr>
           <td>LPC Issued Office ID, Name</td><td> <input type="text" name="issued_off_id" id="issued_off_id" disabled="disabled" size="6"></input>
           <input type="text" name="issued_off_name" id="issued_off_name" disabled="disabled" size="30"></input>
           </td></tr>
        
            <tr>
           <td>LPC Received Date</td><td>  <input type="text" name="doj" id="doj" maxlength="10" size="11" />
			<img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.func_as_pay_ele_form.doj);" alt="Show Calendar"/ >
            </td></tr>
             
                  
           
         
    

          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="CREATE"
                       onclick="call('Add')"/>

                <input type="button" name="update" id="update"
                       onclick="call('Update')" value="UPDATE"/>

                

                <input type="button" name="validate" id="validate" value="VALIDATE"
                       onclick="call('validate')"/>

                

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="clear1()"
                       />
                        <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
              </div>
            </td>
          </tr>
        </table>

        
    

      </div>
    </form></body>
</html>