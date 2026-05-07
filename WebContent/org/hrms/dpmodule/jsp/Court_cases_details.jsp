<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252" />

<title>Court Case Details</title>


<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<style type="text/css">
.cal {
	font-family: verdana;
	font-size: 12px;
}
</style>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript"
	src="../script/Court_cases_details_js.js"></script>
<link href="../script/Proceeding_jquery-ui.css" rel="stylesheet"
	type="text/css" />
<script src="../script/Proceeding_jquery.min.js"></script>
<script src="../script/Proceeding_jquery-ui.min.js"></script>


<script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  
    $(document).ready(function() {
    $("#tabs1").tabs();
  });
</script>


<style type="text/css">
body {
	margin: 0;
	padding: 0;
}

.arial {
	font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
	background-color: rgb(181, 195, 246);
}

.ui-tabs-nav,.ui-tabs-panel {
	font-family: Arial, sans-serif;
	font-size: 13px;
	color: #000000;
	background-color: rgb(247, 247, 247);
}

.ui-tabs-panel a {
	color: #000000;
	cursor: pointer;
	outline: none;
}

.ui-tabs-nav {
	list-style: none;
	margin: 0;
	padding: 0 0 0 3px;
}

.ui-tabs-nav:after {
	/* clearing without presentational markup, IE gets extra treatment */
	display: block;
	clear: both;
	content: " ";
}

.ui-tabs-nav li {
	float: left;
	margin: 0 0 0 2px;
}

.ui-tabs-nav a,.ui-tabs-nav a span {
	color: #FFFFFF;
	float: left; /* fixes dir=ltr problem and other quirks IE */
	padding: 0 12px;
}

.ui-tabs-nav a {
	margin: 5px 0 0;
	/* position: relative makes opacity fail for disabled tab in IE */
	padding-left: 0;
	background-position: 100% 0;
	text-decoration: none;
	white-space: nowrap; /* @ IE 6 */
	outline: 0; /* @ Firefox, prevent dotted border after click */
}

.ui-tabs-nav a:link,.ui-tabs-nav a:visited {
	color: white;
}
</style>

</head>

<script type="text/javascript">  
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}
</script>
<body id="bodyid">
<br></br>
<form name="Punishmentchargememo" id="Punishmentchargememo">
<%
	Connection con = null;
	ResultSet rs = null;
	PreparedStatement ps = null;
	try {
		HttpSession session1 = request.getSession(false);
		if (session1 == null) {
			System.out.println(request.getContextPath() + "/index.jsp");
			response.sendRedirect(request.getContextPath()
					+ "/index.jsp");

		}
		Connection connection = null;
		ResultSet results = null;
		ResultSet results1 = null;
		ResultSet results2 = null;
		try {

			LoadDriver ln = new LoadDriver();
			con = ln.getConnection();

		} catch (Exception e) {
			System.out.println("Exception in connection...." + e);
		}

		//**************To Show the Impound Types************

		//-- OFFICE DETAILS -->

		ArrayList unitid = new ArrayList();
		ArrayList unitname = new ArrayList();
		ArrayList fin_year_lst = new ArrayList();
		//fin_year_lst=r.getSlipYear_temp();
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
		System.out.println("Current month & Year: " + month + " "
				+ year + con);

		try {

			ps = con
					.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
			ps.setInt(1, empid);
			results = ps.executeQuery();
			if (results.next()) {
				oid = results.getInt("OFFICE_ID");

			}
			results.close();
			ps.close();
			ps = con
					.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "
							+ " left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "
							+ " inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "
							+ " where OFFICE_ID=?");
			ps.setInt(1, oid);
			results = ps.executeQuery();
			if (results.next()) {
				oname = results.getString("OFFICE_NAME");
				oadd1 = results.getString("OFFICE_ADDRESS1");
				oadd2 = results.getString("OFFICE_ADDRESS2");
				ocity = results.getString("CITY_TOWN_NAME");
				odist = results.getString("DISTRICT_NAME");
				olevelname = results.getString("OFFICE_LEVEL_NAME");
				olevelid = results.getString("OFFICE_LEVEL_ID");
			}
		} catch (SQLException e) {
			System.out.println(e);
		}

		//**************For Show the DBF file Values************-->

		//Integer Curr_Year=new Date().getYear();

		Calendar calen = Calendar.getInstance();
		int Curr_Year = calen.get(Calendar.YEAR);
		ArrayList records = new ArrayList();
		Integer no_of_fields = 0;
%>
<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">
	<tr class="tdH">
		<td colspan="5">
		<div align="center"><strong>Court Case Details (Add)
		</strong></div>
		</td>
	</tr>

	<tr class="table">
		<td colspan="5" class="tdH">Office Details</td>
	</tr>
	<tr class="table">
		<td colspan="2">
		<div align="left">Office ID</div>
		</td>
		<td colspan="3">
		<div align="left"><input type="text" name="txtOffId"
			id="txtOffId" value="<%=oid%>" maxlength="6" size="6" class="disab"
			readonly="readonly" /></div>
		</td>
	</tr>
	<tr class="table">
		<td colspan="2">
		<div align="left">Office Name</div>
		</td>
		<td colspan="3">
		<div align="left"><input type="text" name="txtOffName"
			id="txtOffName" value="<%=oname%>" maxlength="30" size="43"
			class="disab" readonly="readonly" /></div>
		</td>
	</tr>



	<!--          <tr class="table">-->
	<!--          <td>-->
	<!--              <div align="left">Accounting Unit</div>-->
	<!--            </td>-->
	<!--            <td>-->
	<!--              <div align="left">-->
	<!--              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" value="<%=unit_id%>" disabled="disabled" />-->
	<!--                     <input type="text" name="unit_name" id="unit_name" value="<%=unit_name%>" size="30" disabled="disabled">        -->
	<!--              </div >-->
	<!--            </td>-->
	<!--            </tr>-->
	<tr class="tdH">
		<td colspan="5">Employee Details</td>
	</tr>


	<tr class="table">
		<td align="left" colspan="2">Employee Id</td>
		<td align="left" colspan="3"><input type="text"
			name="txtEmployeeid" id="txtEmployeeid"
			onkeypress="return isNumberKey(event)" maxlength="5" size="5"
			onblur="met();" /> <img src="../../../../images/c-lovi.gif"
			width="20" height="20" alt="empList" onclick="servicepopupSR();"></img></td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Employee Name</td>
		<td align="left" colspan="3"><input type="text" id="emp_name"
			name="emp_name" disabled="disabled" size="20" /></td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Designation</td>
		<td align="left" colspan="3"><input type="text" id="desg_name"
			name="desg_name" disabled="disabled" size="20" /></td>
	</tr>

</table>

<div id="tabs">
<ul>
	<li><a href="#fragment-1"><span><strong>Existing
	Charge Memo Details</strong></span></a></li>
	<li><a href="#fragment-2"><span><strong>Award
	of Punishment Details</strong></span></a></li>
	<li><a href="#fragment-3"><span><strong>Court
	Case Details</strong></span></a></li>
	
</ul>
<div id="fragment-1">

<table border="1" width="100%">
	<tr class="tdH">
		<td colspan="5">Charges Memo Details</td>
	</tr>
	<tr class="table">
		<td colspan="2">


		<div align="left">Charge Memo Id</div>
		</td>
		<td colspan="3">
		<div align="left"><select name="chargememoid" id="chargememoid"
			onchange="getchargememono()">
			<option value="0" selected="selected">---Select Charge memo ID---</option>		
		</select></div>
		
		</td>
	</tr>

	<tr class="table">
		<td colspan="2">Charge Memo No.</td>
		<td colspan="3">
		<div align="left"><input type="text" id="memono" name="memono"
			readonly=true class="disab" maxlength="4" size="20" /></div>
		</td>
	</tr>

	<tr class="table">
		<td colspan="2">Charge Memo Date</td>
		<td colspan="3">
		<div align="left"><input type="text" id="memodate"
			name="memodate" class="disab" readonly="readonly" disabled="disabled"
			size="20" /></div>
		</td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Charge Memo Gist</td>
		<td align="left" colspan="3"><textarea name="chrgmemogist"
			cols="50" rows="2" readonly="true" class="disab"
			title="Don't type '&' Character while entering data"
			id="chrgmemogist" onkeypress="return noEnter(event)"
			disabled="disabled"></textarea></td>
	</tr>

	<tr class="table">
		<td align="left" colspan="2">Nature of Charge Memo</td>
		
		<td align="left"><div align="left"><input type="radio" disabled="disabled"
			name="natureofchargememo" value="9a" id="natureofchargememo_9a"> 9a <input type="radio"
			disabled="disabled" name="natureofchargememo" id="natureofchargememo_9b" value="9b"> 9b<br>
		</td>
		
	</tr>
	<tr class="tdH">
		<td colspan="5">Charges framed by</td>
	</tr>

	<tr class="table">
		<td align="left" colspan="2">Authority Name</td>
		<td align="left" colspan="3"><input type="text" id="authrtyname"
			name="authrtyname" readonly="true" class="disab" maxlength="4"
			size="20" /></td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Authority Designation</td>
		<td align="left" colspan="3"><input type="text" id="authdesign"
			name="authdesign" readonly="true" class="disab" size="20" /></td>
	</tr>

	<tr class="table">
		<td colspan="2">
		<div align="left">Status of Charge Memo</div>
		</td>
		<td colspan="3">
	<div align="left"><select name="statuscharge" id="statuscharge"
			disabled="disabled">
			<option value="0">---Select Status---</option>
			<%
                    	try {
                    		ps = con
                    				.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC from HRM_DP_MEMO_STATUS_MST where PROCESS_FLOW_ID='FR'");
                    		rs = ps.executeQuery();
                    		while (rs.next()) {
                    %>
			<option value="<%=rs.getString("MEMO_STATUS_ID")%>"><%=rs.getString("MEMO_STATUS_DESC")%></option>
			<%
                 	}
                 		rs.close();
                 		ps.close();
                 	} catch (Exception e) {
                 		e.printStackTrace();
                 	}
                 %>
		</select></div>
		</td>
	</tr>

	<tr class="table">
		<td align="left" colspan="2">Remarks</td>
		<td align="left" colspan="3"><textarea name="chargeremarks"
			cols="50" rows="2" id="chargeremarks" readonly="true" class="disab"
			title="Don't type '&' Character while entering data"
			id="chargeremarks" onkeypress="return noEnter(event)"
			onblur="return chkSubj()"></textarea></td>
	</tr>


</table>
</div>

<div id="fragment-2">
<table border="1" width="100%">
	<tr class="tdH">
		<td colspan="5">Award of Punishment Details</td>
	</tr>


	<tr class="table">
		<td align="left" colspan="2">Final Order Id</td>
		<td align="left" colspan="3">
		<select name="final_order_id" id="final_order_id" onchange="finalid_get_forcasedtls()">
			<option value="0">---Select Final Order Id---</option>		
		</select></td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Final Order Date</td>
		<td align="left" colspan="3"><input type="text"
			name="finalorderdt" id="finalorderdt" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);"
			 size="20" readonly="true" class="disab" /> 
		
		</td>
		
	</tr>

	<tr class="table">
		<td align="left" colspan="2">Issuing Authority Name</td>
		<td align="left" colspan="3"><input type="text"
			id="issuingauthoname" name="issuingauthoname" maxlength="25" size="25" readonly="true" class="disab" />

		</td>
	</tr>
	<tr class="table">
		<td align="left" colspan="2">Issuing Authority Designation</td>
		<td align="left" colspan="3"><input type="text"
			id="issueauthodesing" name="issueauthodesing" size="35" maxlength="20" readonly="true" class="disab"/></td>
	</tr>
	
	<tr class="table">
		<td align="left" colspan="2">Punishment Details</td>
		<td align="left" colspan="3"><textarea name="punishdetails" id="punishdetails"
			cols="50" rows="2" id="chargeremarks" disabled="disabled"
			title="Don't type '&' Character while entering data"
			 onkeypress="return noEnter(event)"
			onblur="return chkSubj()"></textarea></td>
	</tr>
</table>
</div>	
	
<div id="fragment-3">
<table border="1" width="100%">
	<tr class="tdH">
	
		<td colspan="5">Court Case Details</td>
	</tr>
	
	
	<tr class="table">
		<td align="left" colspan="2">Court Case ID</td>
		<td align="left" colspan="3"><input type="text" id="courtcaseid"
			name="courtcaseid" disabled="disabled" class="disab" maxlength="4"
			size="20" />(Auto Generated)</td>
	</tr>
	
	
	<tr class="table">
		<td align="left" colspan="2">Court Name</td>
		<td align="left" colspan="3"><input type="text"
			id="courtname" name="courtname" maxlength="40" size="40" />

		</td>
	</tr>
	
	<tr class="table">
		<td align="left" colspan="2">Court Location</td>
		<td align="left" colspan="3"><input type="text"
			id="courtlocation" name="courtlocation" maxlength="40" size="40" />

		</td>
	</tr>
	
	
	<tr class="table">
		<td align="left" colspan="2">Case Filed on</td>
		<td align="left" colspan="3"><input type="text"
			name="casefiledt" id="casefiledt" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);"
			 size="20" /> <img id="fromimg"
			src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.Punishmentchargememo.casefiledt);"
			alt="Show Calendar"></img>
		
		</td>
		
	</tr>

	<tr class="table">
		<td align="left" colspan="2">Case No</td>
		<td align="left" colspan="3"><input type="text"
			id="caseno" name="caseno" maxlength="25" size="25" />
		</td>
	</tr>
	
	
	<tr class="tdH">
		<td colspan="5">Stay Order Details(if any)</td>
	</tr>
	
	
	
	<tr><td colspan="5">
		<div>
		<table border="1" width="100%">
    <tr><td >
<div id="tabs1">
			  <ul>
			
				<li><a href="#fragment-15"><span><strong>Stay order Issued </strong></span></a></li>
				
				<li><a href="#fragment-16"><span><strong>Stay Vacated</strong></span></a></li>
			</ul>		
			
			<div id="fragment-15">
			<table border="1" width="100%">
				<tr>
					<td><input type="checkbox" name="Stay_order_issued"
						id="Stay_order_issued">Stay order Issued <br>
					</td>
					<td style="width:800px">Stay Order Date:  <input type="text" id="staytdt"
						name="staytdt" maxlength="10" size="20" onkeypress="checkselection();return calins(event,this);"
			            onblur="if(checkcurdt(this)==true)return checkdt(this);"/> <img
						id="fromimg" src="../../../../images/calendr3.gif"
						onclick="showCalendarControl(document.Punishmentchargememo.staytdt);"
						alt="Show Calendar"></img><br><br>Stay Order Details  :  
				<textarea name="stayorderdtls" cols="50" rows="2" id="stayorderdtls" title="Don't type '&' Character while entering data" id="stayorderdtls" onkeypress="return noEnter(event)" onblur="return chkSubj()"/> 					
						</textarea> </td>
				       </tr>
			</table>
			</div>
			<div id="fragment-16">
			<table border="1" width="100%">
				<tr>
					<td><input type="checkbox" name="Stay_vacated"
						id="Stay_vacated">Stay Vacated<br><br>
					</td>
					<td style="width:800px" >Stay Vacated  Date:       <input type="text" id="stayvacateddt"
						name="stayvacateddt" maxlength="10" size="20"
						value="" maxlength="10"
						onfocus="javascript:vDateType='3'; "
						onkeypress="checkselection2();return calins(event,this);"
						onblur="if(checkcurdt(this)==true)return checkdt(this);" /> <img
						id="fromimg" src="../../../../images/calendr3.gif"
						onclick="showCalendarControl(document.Punishmentchargememo.stayvacateddt);"
						alt="Show Calendar"></img><br><br>Reason for Vacated   : <textarea name="reasonfrvacate" cols="50" rows="2"
			id="reasonfrvacate" title="Don't type '&' Character while entering data"
			id="reasonfrvacate" onkeypress="return noEnter(event)"
			onblur="return chkSubj()"></textarea>  					
						</td>
				</tr>
			</table>
			</div>			
</div>

<table border="1" width="100%">
		<tr>
		<td>Last Hearing Date</td>
		<td style="width:800px"><input type="text" id="lasthearingdt"
						name="lasthearingdt"  size="20" value="" maxlength="10"
						onfocus="javascript:vDateType='3'; "
						onkeypress="return calins(event,this);"
						onblur="if(checkcurdt(this)==true)return checkdt(this);"
						 /> <img
						id="fromimg" src="../../../../images/calendr3.gif"
						onclick="showCalendarControl(document.Punishmentchargememo.lasthearingdt);"
						alt="Show Calendar"></img></td>
	</tr>
	
	<tr>
		<td>Next Hearing Date</td>
		<td><input type="text" id="nexthearingdt"
			name="nexthearingdt"  size="20" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="check_date();if(checkcurdt(this)==true)return checkdt(this);"/> <img
						id="fromimg" src="../../../../images/calendr3.gif"
						onclick="showCalendarControl(document.Punishmentchargememo.nexthearingdt);"
						alt="Show Calendar"></img></td>
	</tr>
	<tr>
		<td>Remarks</td>
		<td><textarea name="lastremark" cols="50" rows="2"
			id="lastremark" title="Don't type '&' Character while entering data"
			id="lastremark" onkeypress="return noEnter(event)"
			onblur="return chkSubj()"></textarea></td>
	</tr>
	
	<tr>
		<td>Case Status</td>
		<td><input type="text" name="casestatus" 
			id="casestatus" size="30" maxlength="10"></td>
	</tr>
</table>
			</td></tr>
		</table>
		</div></td>
	</tr>




</table>

</div>


</div>


<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="100%" align="center" class="table">

	<tr class="tdH">
		<td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Submit" id="CmdAdd" onclick="submit_data_add()" /> <input
			type="button" name="CmdClear" value="Clear All" id="CmdClear"
			onclick="clearAll()" /> <input type="button" name="exit"
			value="Exit" id="exit" onclick="self.close();" /></td>
	</tr>
</table>
<%
}
catch(Exception e)
{

} %>
</form>
</body>
</html>