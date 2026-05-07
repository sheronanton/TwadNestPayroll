<!-- 

Filename:emp_app_pay_ele_mst.jsp

Description

Author:
Sadhasivam.P

General Comments: For Employee Applicable Pay Element List selection

 -->


<%@page contentType="text/html" language="java"
	pageEncoding="ISO-8859-1"
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
<head>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<meta http-equiv="Cache-Control" content="No-Cache" />
<title>Employee Wise Applicable Pay Element Details</title>




<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/Hrm_pay_emp_element.js">  </script>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../script/emp_app_pay_ele_mst_md.js">  </script>

<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<style type="text/css">
.cal {
	font-family: verdana;
	font-size: 12px;
	color: blue;
}
.freeze
{
  
    color:#995C00;
    
}
.freeze2
{
  
    color:#995C00;
    background-color: rgb(230,230,250);
}


</style>
<script>
function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
</script>
</head>
<%
	Connection connection = null;
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet results = null;
	ResultSet rss = null;
	ResultSet results1 = null;
	ResultSet results2 = null;

	try {

		ResourceBundle rs = ResourceBundle
				.getBundle("Servlets.Security.servlets.Config");
		String ConnectionString = "";

		String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
		String strdsn = rs.getString("Config.DSN");
		String strhostname = rs.getString("Config.HOST_NAME");
		String strportno = rs.getString("Config.PORT_NUMBER");
		String strsid = rs.getString("Config.SID");
		String strdbusername = rs.getString("Config.USER_NAME");
		String strdbpassword = rs.getString("Config.PASSWORD");

		//ConnectionString = strdsn.trim() + "@" + strhostname.trim()
			//	+ ":" + strportno.trim() + ":" + strsid.trim();
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
		Class.forName(strDriver.trim());
		connection = DriverManager.getConnection(ConnectionString,
				strdbusername.trim(), strdbpassword.trim());
	} catch (Exception e) {
		System.out.println("Exception in connection...." + e);
	} finally {
	}

	Statement statement = null;

	List payl = new ArrayList();
	List vall = new ArrayList();
	int auto_no = 0;

	try {

		ps = connection
				.prepareStatement("select m.pay_element_type_id,m.pay_element_type_name from hrm_pay_element_types_mst m where m.process_flow_status_id='FR' order by m.pay_element_type_name");
		results = ps.executeQuery();

		while (results.next()) {

			vall.add(results.getString(1));
			payl.add(results.getString(2));
			System.out.println("my output for display ::"
					+ results.getString(1) + "    value ---- "
					+ results.getString(2));
		}

	} catch (Exception e) {
	}

	HttpSession session = request.getSession(false);
	UserProfile empProfile = (UserProfile) session
			.getAttribute("UserProfile");

	System.out.println("user id::" + empProfile.getEmployeeId());
	int empid = empProfile.getEmployeeId();
	int oid = 0, unit_id = 0;

	int acc_for[] = new int[5];
	String oname = "", oadd1 = "", oadd2 = "", ocity = "", odist = "", olid = "", owid = "", olevelname = "", oldcode = "";
	String olname = "", olevelid = "";
	String ownature = "", unit_name = "";
	//ArrayList unit_name=new ArrayList();
	Calendar cal = Calendar.getInstance();
	int year = cal.get(Calendar.YEAR);

	int month = cal.get(Calendar.MONTH) + 1;
	System.out.println("Current month & Year: " + month + " " + year);

	try {
		//COM_MST_OFFICES_VIEW
		ps = connection
				.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
		ps.setInt(1, empid);
		results = ps.executeQuery();
		if (results.next()) {
			oid = results.getInt("OFFICE_ID");
			oname = results.getString("office_name");

		}
		results.close();
		ps.close();
	} catch (SQLException e) {
		System.out.println(e);
	}
%>
<body id="bodyid" onload="loadMonth()">
<!-- onload="call('get');" -->
<form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

<div align="center">
<table cellspacing="3" cellpadding="2" border="1" width="75%">
	<tr class="tdH">
		<td colspan="2">
		<div align="center"><strong>Employee Wise Applicable
		Pay Element Details</strong></div>
		</td>
	</tr>
	<tr>
		<td colspan="2" class="tdH"><strong> Office Details</strong></td>
	</tr>
	<tr>
		<td>Office ID</td>
		<td><input type="text" name="off_id" id="off_id"
			value="<%=oid%>" disabled="disabled"></td>
	</tr>
	<tr>
		<td>Office Name</td>
		<td><input type="text" name="off_name" id="off_name"
			value="<%=oname%>" disabled="disabled" size="40"></td>
	</tr>

	<tr>
		<td colspan="2" class="tdH"><strong> Employee Details</strong></td>
	</tr>
	<tr>
		<td>Employee ID</td>
		<td><input type="text" name="txtEmployeeid" id="txtEmployeeid"
			maxlength="5" size="5" onkeypress="return numbersonly1(event)"
			onblur="met();" /> <img src="../../../../images/c-lovi.gif"
			width="20" height="20" alt="empList" onclick="servicepopupSR();"></td>
	</tr>
	<tr>
		<!--  onchange=" doFunction('loadempedit','null');" -->
		<td>Employee Name</td>
		<td><input type="text" name="emp_name" id="emp_name"
			disabled="disabled"></input></td>
	</tr>
	<tr>
		<td>Designation</td>
		<td><input type="text" name="desg" id="desg" disabled="disabled"></input></td>
	</tr>
	<tr>
		<td colspan="2" class="tdH"><strong> Pay Details</strong></td>
	</tr>
	<tr>
		<td>Pay Band</td>
		<td><input type="text" name="pay_band" id="pay_band"
			disabled="disabled"></input></td>
	</tr>
	<tr>
		<td>Grade Pay</td>
		<td><input type="text" name="grade_pay" id="grade_pay"
			disabled="disabled"></input></td>
	</tr>
	
	
	
<tr class="table">
            <td >
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td >
             
              
                <input type="text" value=<%out.println(year); %> name="syear" id="syear" onblur="loadMonth();" maxlength="4" size=5 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth"  onchange="getBreakup();">
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>
	<tr class="table">
		<td>
		<div align="left">Reporting Period Breakup</div>
		</td>
		<td>
		<div align="left"><select name="pay_breakup" id="pay_breakup"
			onchange="Load_Name()">
			<option value="0">Select Reporting Breakup</option>
		</select></div>
		</td>
	</tr>
	<tr>
		<td>Pay Element Type</td>
		<td><select name="txtPayEleType" id="txtPayEleType"
			style="width: 224px" onchange="Load_SubType()">
			<option value="0">Pay Element Type</option>
			<%
				List userList;
				int nouser;
				int i = 1;

				int j = 1;
				nouser = payl.size();
				//vall
				Iterator pyls = payl.iterator();
				Iterator valu = vall.iterator();
				while (pyls.hasNext()) {
					while (i <= nouser) {
			%>
			<option value="<%=valu.next()%>"><%=pyls.next()%></option>
			<%
				i++;
					}
				}
			%>
		</select></td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Pay Element Sub Type</div>
		</td>
		<td>
		<div align="left"><select name="txtPayEleSub" id="txtPayEleSub"
			onchange="Load_Name()">
			<option value="0">Select Pay Element sub Type</option>
		</select></div>
		</td>
	</tr>





	<tr>
		<td colspan="2">
		<center>
		<div id="tablevalues" style="overflow: hidden; display: none">
		<div id="listbox" style="overflow: auto; height: 300px;">

		<table>
			<tr class="tdH">
				<th>Pay Element</th>
				<th colspan="3">Value Type</th>
				<tbody id="tblload" class="table">

				</tbody>
		</table>

		</div>
		</div>

		</center>
		</td>
	</tr>





	<tr class="tdH">
		<td colspan="2">
		<div align="center"><input type="button" name="add" id="add"
			value="SUBMIT" onclick="call('Add')" /> <input type="button"
			name="validate" id="validate" value="VALIDATE"
			onclick="call('validate')" /> <input type="button" name="clear"
			id="clear" value="CLEAR" onclick="clear1()" /> <input type="button"
			name="CmdExit" value="EXIT" id="CmdExit" onclick="window.close()"
			align="middle" /></div>
		</td>
	</tr>
</table>



</div>
</form>
</body>
</html>