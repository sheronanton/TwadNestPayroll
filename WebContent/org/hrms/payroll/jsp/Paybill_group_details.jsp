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
<title>Pay Bill Main Group Details</title>
<script type="text/javascript"
	src="../script/NewOfficeAttachmentValidation1.js">    
    </script>
<script type="text/javascript" src="../script/selectOfficeAttached.js">    
    </script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../script/Paybill_group_details.js">  </script>

<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<style type="text/css">
.cal {
	font-family: verdana;
	font-size: 12px;
}
</style>
</head>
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

<%
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet results = null;
	ResultSet results1 = null;
	ResultSet results2 = null;
	ResultSet rs = null;

	try {

		ResourceBundle rss = ResourceBundle
				.getBundle("Servlets.Security.servlets.Config");
		String ConnectionString = "";

		String strDriver = rss.getString("Config.DATA_BASE_DRIVER");
		String strdsn = rss.getString("Config.DSN");
		String strhostname = rss.getString("Config.HOST_NAME");
		String strportno = rss.getString("Config.PORT_NUMBER");
		String strsid = rss.getString("Config.SID");
		String strdbusername = rss.getString("Config.USER_NAME");
		String strdbpassword = rss.getString("Config.PASSWORD");

		//ConnectionString = strdsn.trim() + "@" + strhostname.trim()
			//	+ ":" + strportno.trim() + ":" + strsid.trim();
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
		Class.forName(strDriver.trim());
		con = DriverManager.getConnection(ConnectionString,
				strdbusername.trim(), strdbpassword.trim());
	} catch (Exception e) {
		System.out.println("Exception in connection...." + e);
	}

	HttpSession session = request.getSession(false);
	UserProfile empProfile = (UserProfile) session
			.getAttribute("UserProfile");

	System.out.println("user id::" + empProfile.getEmployeeId());
	int empid = empProfile.getEmployeeId();
	int oid = 0, unit_id = 0, i = 0;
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
		ps = con.prepareStatement("SELECT aa.OFFICE_ID, "
				+ "  aa.office_name, " + "  bb.ACCOUNTING_UNIT_ID "
				+ "FROM " + "  (SELECT p.OFFICE_ID, "
				+ "    v.office_name "
				+ "  FROM HRM_EMP_CURRENT_POSTING p, "
				+ "    com_mst_offices_view v "
				+ "  WHERE EMPLOYEE_ID=? "
				+ "  AND v.office_id  = p.office_id " + "  )aa "
				+ "LEFT OUTER JOIN " + "  (SELECT * "
				+ "  FROM FAS_MST_ACCT_UNITS "
				+ "  WHERE accounting_unit_id NOT IN('999','5','6') "
				+ "  )bb "
				+ "ON aa.OFFICE_ID=bb.ACCOUNTING_UNIT_OFFICE_ID");
		ps.setInt(1, empid);
		results = ps.executeQuery();
		if (results.next()) {
			oid = results.getInt("OFFICE_ID");
			oname = results.getString("office_name");
			unit_id = results.getInt("ACCOUNTING_UNIT_ID");

		}
		results.close();
		ps.close();
	} catch (SQLException e) {
		System.out.println(e);
	}
%>
<body id="bodyid" onload="call('get');">

<table cellspacing="1" cellpadding="3" width="100%" class="table">
	<tr>
		<td class="tdH">
		<center>
		<h3>Pay Bill Group Details</h3>
		</center>
		</td>
	</tr>
</table>
<form name="FrmPaybillgroup" id="FrmPaybillgroup">

<table cellspacing="3" cellpadding="1" width="100%">

	<tr class="tdTitle">
		<td colspan="3">
		<div align="left"><strong>Office Details</strong></div>
		</td>
	</tr>

	<tr class="table">
		<td style="width: 193px">Office ID</td>
		<td style="width: 3px"><input type="text" name="txtOffice_Id"
			maxlength="4" size="6" id="txtOffice_Id" value="<%=oid%>"
			class="disab" readonly="readonly"
			onkeypress="return  numbersonly1(event,this)"
			onblur="call('loadname');" /></td>

		<!--<td style="width: 423px">
                                    <div align="left" div name="offimg" id="offimg"> 
                                   <img src="../../../../images/c-lovi.gif" onclick="jobpopup();" alt=""></img>
                                </div>            
                                </td>-->
	</tr>


	<tr class="table">
		<td>
		<div align="left">Office Name</div>
		</td>
		<td colspan="2">
		<div align="left"><input type="text" name="txtOffice_name"
			id="txtOffice_name" value="<%=oname%>" class="disab"
			readonly="readonly" style="width: 242px" /></div>
		</td>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Accounting Unit ID</div>
		</td>
		<td colspan="2">
		<div align="left"><input type="text" name="ac_unit" id="ac_unit"
			value="<%=unit_id%>" class="disab" readonly="readonly"
			style="width: 242px"></div>
		</td>
	</tr>



	<tr class="tdTitle">
		<td colspan="3">
		<div align="left"><strong>Pay Bill Group Details</strong></div>
		</td>
	</tr>
	<tr class="table">
		<td>
		<div align="left">Pay Bill Main Group ID</div>
		</td>
		<td colspan="2">
		<div align="left"><input type="text" name="txtgroupid"
			id="txtgroupid" maxlength="5" size="2"
			onkeypress="return  numbersonly1(event,this)" style="width: 106px" />

		</div>
		</td>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Pay Bill Main Group Description</div>
		</td>
		<td colspan="2">
		<div align="left"><input type="text" name="txtgrpdesc"
			id="txtgrpdesc" maxlength="60" size="60" /></div>
		</td>
	</tr>

	<tr class="table">
		<td>
		<div align="left">Pay Bill Main Group Short Description</div>
		</td>
		<td colspan="2">
		<div align="left"><input type="text" name="txtgrpshortdesc"
			id="txtgrpshortdesc" maxlength="60" size="60" /></div>
		</td>
	</tr>

	<tr class="tdTitle">
		<td colspan="3">
		<div align="center"><input type="button" name="add" id="add"
			value="ADD" onclick="call('Add')" /> <input type="button"
			name="update" id="update" onclick="call('Update')" value="UPDATE" />

		<input type="button" name="delete1" id="delete1" value="DELETE"
			onclick="call('Delete')" style="display: none" /> <input
			type="button" name="validate" id="validate" value="VALIDATE"
			onclick="call('validate')" /> <input type="button" name="clear"
			id="clear" value="CLEAR" onclick="clear1()" />

		</div>
		</td>
	</tr>

</table>

<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">
	<tr>
		<td class="table">Existing Details</td>
		<td class="table" style="width: 266px">Page Size<select
			name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
			<option value="5">5</option>
			<option value="10" selected="selected">10</option>
			<option value="15">15</option>
			<option value="20">20</option>
		</select></td>

	</tr>
</table>


<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="100%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Office ID</th>
		<th>Office Name</th>
		<th>Pay Bill Group ID</th>
		<th>Pay Bill Group Description</th>
		<th>Pay Bill Short Description</th>
	</tr>

	<tbody id="tblList" class="table">
	</tbody>

</table>
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
	align="center">
	<tr>
		<td style="width: 139px" class="tdH">
		<center>Pages <select
			name="cmbpage" id="cmbpage" onchange="changepage()"></select></center>
		</td>
	</tr>
	<tr>

		<td class="tdH">
		<div align="center">Report Type : <select name="cmbReportType"
			id="cmbReportType" style="width: 82px">
			<option value="PDF" selected="selected">PDF</option>
			<option value="EXCEL">EXCEL</option>
			<option value="TXT">TEXT</option>
		</select> <input type="button" name="print" id="print" value="REPORT"
			onclick="return call('print')" /> <input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="window.close()" align="middle" />
		</div>
		</td>


	</tr>

</table>

</form>
</body>
</html>