
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Vehicle Allotment to Drivers</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 	
 	<script type="text/javascript" src="../script/com_payroll_script.js"></script>
   <script type="text/javascript"  src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

    <script type="text/javascript" src="../script/vehicle_allotment.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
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

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
   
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
            ps=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                    oname=results.getString("office_name");
                 
                 }
            results.close();
            ps.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
  <body id="bodyid" onload="call('get');">
  <!-- onload="call('get');" -->
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Vehicle Allotment to Drivers</strong>
              </div>
            </td>
          </tr>
          <tr>
          <td colspan="2"><strong>
          Office Details</strong>
          </td>
          </tr>
          <tr>
          <td>Office ID</td><td> <input type="text" name="off_id" id="off_id" value="<%=oid %>" disabled="disabled" ></td></tr>
           <tr>
          <td>Office Name</td>
          <td> <input type="text" name="off_name" id="off_name"   value="<%=oname %>"  disabled="disabled" size="40">
          </td></tr>

          <tr>
          <td colspan="2"><strong>
          Employee Details</strong>
          </td>
          </tr>
          <tr>
          <td>Employee ID</td><td> <input type="text" name="txtEmployeeid" id="txtEmployeeid"  maxlength="5" size="5" onkeypress="return isNumberKey(event)" onblur="met();" /> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR()"></td></tr>
           <tr>
           <!--  onchange=" doFunction('loadempedit','null');" -->
          <td>Employee Name</td><td> <input type="text" name="emp_name" id="emp_name" disabled="disabled" ></input></td></tr>
          <tr>
          <td>Designation</td><td> <input type="text" name="desg" id="desg" disabled="disabled" ></input></td></tr>
        <tr>
          <td colspan="2"><strong>
          Vehicle Allotment Details</strong>
          </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Vehicle Allotment Sl.No</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="code"  disabled="disabled" size="6" id="code" 
                                                        style="width: 107px"/> 
                        
                                                                      
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left" style="width: 423px">Vehicle No.</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="desc"  maxlength="6" id="desc" onkeypress="return isNumberKey(event)" style="width: 112px" onblur="checkk();"/> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList">
                        
                                                                      
              </div>
            </td>
          </tr>
      <tr class="table">
            <td>
              <div align="left">Date Alloted</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 
                        <input type="text" name="doj" id="doj"  size="11" onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
			<img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.func_as_pay_ele_form.doj);" alt="Show Calendar"/ > (<font color="red">DD/MM/YYYY</font>)
                                                                      
              </div>
            </td>
          </tr>     <tr class="table">
            <td>
              <div align="left">Remark</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <textarea  name="txtRemarks" id="txtRemarks"  maxLength="60" rows="3" cols="40"></textarea>
                        
                                                                      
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

        <table cellspacing="3" cellpadding="2" border="1" width="75%"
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


      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>
          Vehicle Alloted Sl.No
          </th>
          <th>
         Employee ID
          </th>
          <th>
          Vehicle No
          </th>
          <th>
          Date Alloted
          </th>
          
         
          </tr>
          <tbody id="tblList" class="table">
          
          </tbody>

      </table>
      <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="75%"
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
                             <option value="HTML">HTML</option>
                         
                    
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