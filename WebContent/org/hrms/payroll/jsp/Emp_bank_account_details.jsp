<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="Servlets.Security.classes.UserProfile"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.util.ResourceBundle"%>
<%@page import="java.sql.DriverManager"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Employee Bank Account Details</title>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Emp_bank_account_details.js" /> </script>
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
<script type="text/javascript"
	src="../script/CalendarControl.js"></script>
    <script type="text/javascript"
           src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
</head>
<body onload="getCCa_city_grade();">
<%
   String dateStr="";
  try{
	 
	   
	  HttpSession session1=request.getSession(false);
	  if(session1==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
            else
            {
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    DateFormat dateFormat= new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date= new java.util.Date();
       dateStr= dateFormat.format(date);
       }
    }
    catch(Exception e)
    {
    e.printStackTrace();
    }
    Connection connection=null;
    try {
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
    catch(Exception e) {
        System.out.println("Exception in connection..."+e);
    }  
   
  %>
<form  method="post" name="Emp_bank_details" action="../../../../pay_emp_bankDetails">
<table align="center" border="1" width="80%" >
<tr><td align="center" colspan="2" class="tdTitle"><strong>Employee Bank Account Details</strong></td></tr>
<tr   class="table"> <td width="50%" >Employee Id </td>
<td>
<input type="text" name="empId" id="empId" onblur="getgpf()" onkeypress="return numbersonly1(event,this);"/> <img src="../../../../images/c-lovi.gif" width="20"
                     height="20" alt="empList" onclick="servicepopup1('<%=request.getContextPath() %>');"></img>
</td>
</tr>
<tr  class="table">
	<td align="left">Employee Name</td> 
	<td align="left"><input type="text" id="emp_name" name="emp_name" disabled/></td>
</tr>
<tr class="table"><td width="50%">Bank Name </td>
<td><select name="bankName" id="bankName"  onchange="getSlab_Master();">
<option value="">--select--</option>
<%
try{
	Statement st = connection.createStatement();

String sql="select BANK_ID,BANK_NAME from (select BANK_ID,BANK_NAME from HRM_PAY_GLOBAL_BANK_MST) a"+
" left outer join (select BANK_ID as bid from hrm_pay_local_bank_mst where PROCESS_FLOW_ID='FR') b "+
 "on a.BANK_ID=b.bid ";
 System.out.println("------------"+sql);
ResultSet result = st.executeQuery(sql);
while (result.next()) {
System.out.println("------------");
	 %>
	 <option value="<%=result.getString("BANK_ID") %>"><%=result.getString("BANK_NAME") %>
	 <%}}catch(Exception e)
	 {
	 }%>
</select></td>
</tr>

<tr class="table"><td width="50%">Branch Name </td>
<td><select name="branchName" id="branchName" >
<option value="">--select--</option>

</select></td>
</tr>
<tr><td>Account Type</td><td><input type="radio" name="accType" value="Savings Account" checked>Savings Account &nbsp;
<input type="radio" name="accType" value="current Account">Current Account</td></tr>
<tr class="table"><td width="50%">Account No </td>
<td><input type="text" name="accountNo" id="accountNo" onkeypress="return numbersonly1(event,this);"/></td>
</tr>
<tr><td>Payment Mode</td><td><input type="radio" name="payMode" value="ECS" checked>ECS &nbsp;
<input type="radio" name="payMode" value="Non ECS">Non ECS</td></tr>
<tr class="table">
		<td>
		<div align="left">Date effective from <font color="#e70000"> </font>(dd/mm/yyyy)
		<font color="#e70000">*</font></div>
		</td>
		<td>
		<div align="left"><input type="text" name="dateofreq"
			id="dateofreq" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);" 
			
                       />
		<img id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.Emp_bank_details.dateofreq);"
			alt="Show Calendar"></img></div>
		</td>
	</tr>
<tr class="table"><td align="center" colspan="2"><input type="button" name="cmdAdd"
			value="ADD" id="cmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="cmdUpdate" value="UPDATE" id="cmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="cmdDelete" value="DELETE" id="cmdDelete"
			onclick="callServer('Delete','null')" disabled />
			<input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('validate','null')" disabled/> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" />
			<!--  <input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('Validate','null')" />-->
</td>
</tr>

</table>


<table border="1" align="center" id="Existing" width="80%" class="table">
<!--  <tr>
<td align="right" colspan="3">
                    <div align="right">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected">5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
                </div>
                </tr>-->
                <tr class="tdTitle"><td colspan="7">Existing Details</td><td><div align="right">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected">5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
                </div></td></tr>
<tr class="tdTitle">
<td align="center" >Select</td>
<td align="center" >Employee Id</td>
<td align="center" >Bank Name</td>
<td align="center" >Branch Name</td>
<td align="center" >Account Type</td>

<td align="center" >Account No</td>

<td align="center" >Payment Mode</td>

<td align="center" >Date Effective</td>


</tr>
<tbody id="tblList">
</tbody>
</table>
  <table align="center" cellspacing="3" cellpadding="2"
                           border="1" width="80%">
                      <tr class="tdTitle">
                        <td width="30%">
                          <div align="left">
                            <div id="divpre" style="display:none"></div>
                          </div>
                        </td>
                        <td width="40%">
                          <div align="center">
                            <table border="0">
                              <tr>
                                <td>
                                  <div id="divcmbpage" style="display:none">
                                    Page&nbsp;&nbsp;<select name="cmbpage"
                                                            id="cmbpage"
                                                            onchange="changepage()"></select>
                                  </div>
                                </td>
                                <td>
                                  <div id="divpage"></div>
                                </td>
                              </tr>
                            </table>
                          </div>
                        </td>
                        <td width="30%">
                          <div align="right">
                            <div id="divnext" style="display:none"></div>
                          </div>
                        </td>
                      </tr>
                    </table>
<table align="center" cellspacing="3" cellpadding="2" border="1"
                     width="80%">
                <tr class="tdH">
                  <td align="center">
                  <select name="output">
                  <option value="pdf">PDF</option>
                   <option value="excel">Excel</option>
                    <option value="html">HTML</option>
                  </select>
                  <input type="submit" name="print"
			value="Print" id="print"  />
			  <input type="button" name="exit"
			value="Close" id="exit" onclick="javascript:self.close()" />
                  </td>
                  </tr>
                  </table>
                  
 
            
 
</form>

</body>
</html>