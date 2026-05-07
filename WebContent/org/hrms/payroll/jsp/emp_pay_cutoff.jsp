
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
       
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Employee Pay Details as on Cutoff Date</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 	
 	
   <script type="text/javascript"  src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

    <script type="text/javascript" src="../script/emp_pay_cutoff.js">  </script>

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

         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
       
        List payl = new ArrayList();
        List vall =new ArrayList();
        int auto_no=0;

         try{

                    ps=connection.prepareStatement("select m.pay_element_type_id,m.pay_element_type_name from hrm_pay_element_types_mst m where m.process_flow_status_id='FR' order by m.pay_element_type_name");
                    results=ps.executeQuery();

                    while(results.next()){

                    vall.add(results.getString(1));
                    payl.add(results.getString(2));
                    System.out.println("my output for display ::"+results.getString(1)+"    value ---- "+results.getString(2));
                    }

                    }
                    catch(Exception e)
                    {
                    }
  
  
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
  <body id="bodyid" >
  <!-- onload="call('get');" -->
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Employee Pay Details as on Cutoff Date</strong>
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
          <td>Employee ID</td><td> <input type="text" name="txtEmployeeid" id="txtEmployeeid"  maxlength="5" size="5" onkeypress="return isNumberKey(event)" onblur="met();" /> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"></td></tr>
           <tr>
           <!--  onchange=" doFunction('loadempedit','null');" -->
          <td>Employee Name</td><td> <input type="text" name="emp_name" id="emp_name" disabled="disabled" ></input></td></tr>
          <tr>
          <td>Designation</td><td> <input type="text" name="desg" id="desg" disabled="disabled" ></input></td></tr>
          <tr>
          <td colspan="2"><strong>
          Pay Details</strong>
          </td>
          </tr>
           <tr>
           <td>Pay Band</td><td> <input type="text" name="pay_band" id="pay_band" disabled="disabled" ></input></td></tr>
            <tr>
           <td>Grade Pay</td><td> <input type="text" name="grade_pay" id="grade_pay" disabled="disabled" ></input></td></tr>
            <tr>
           <td>Pay Element Type</td><td> <select name="pay_type" id="pay_type" style="width: 224px" onchange="loadele()">
                  <option value="0">Pay Element Type</option>
<%
List userList;
int nouser;
int i=1;

int j=1;
nouser = payl.size();
//vall
Iterator pyls= payl.iterator();
Iterator valu= vall.iterator();
while(pyls.hasNext()){
while(i<=nouser){%>
<option value="<%=valu.next()%>"><%=pyls.next()%></option>
<%
i++;
}
}
%>
                </select></td></tr>
            <tr>
           <td>Pay Element</td><td> <select name="pay_ele" id="pay_ele" style="width: 224px" onchange="testele()">
                  <option value="0">Pay Element</option> </select></td></tr>
                  <tr>
           <td>Cut Off Year</td><td> <input type="text" name="year" id="year"  ></input></td></tr>
                  <tr>
           <td>Cut Off Month</td><td> <select name="last_recovered_month" id="last_recovered_month" >
               <option value="0">Select Month</option>
               <%
                String[] shortMonths = new DateFormatSymbols().getShortMonths();
                for(int i1=0;i1<12;i1++){
             %>
             <option value="<%=i1+1 %>"><%=shortMonths[i1] %></option>
             <%
             }%>
             </select></td></tr>
           
          <tr>
           <td>Value </td><td><img src="../../../../images/rupeessymbol.png" width="20" height="20"  > <input type="text" name="val" id="val"  ></input> </td></tr>
       
    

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
                        <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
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
         Pay Element Type
          </th>
          <th>
         Pay Element
          </th>
          <th>
          Cut Off Month & Year
          </th>
          
           <th>
          Value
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
       
         
      </table>

      </div>
    </form></body>
</html>     