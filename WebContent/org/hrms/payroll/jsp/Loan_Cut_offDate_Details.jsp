<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" session="true"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
<jsp:useBean id="types_obj"
	class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Loan Details as on Cut off Date</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
<script type="text/javascript"
	src="../script/Loan_Cut_offDate_Details.js">  </script>
	<script type="text/javascript"
	src="../script/checkDate_new.js">  </script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<link href="../script/Proceeding_jquery-ui.css" rel="stylesheet"
	type="text/css" />
<script src="../script/Proceeding_jquery.min.js"></script>
<script src="../script/Proceeding_jquery-ui.min.js"></script>
<script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
  
   <style type="text/css">
                body{
                        margin: 0;
                        padding: 0;
                }
            .arial {
       font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
         background-color: rgb(181,195,246);
           
    }
            
 
  .ui-tabs-nav, .ui-tabs-panel {
    font-family: Arial, sans-serif;
    font-size: 13px;
        color: #000000;
        background-color: rgb(247,247,247);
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
  .ui-tabs-nav:after { /* clearing without presentational markup, IE gets extra treatment */
    display: block;
    clear: both;
    content: " ";
  }
  .ui-tabs-nav li {
    float: left;
    margin: 0 0 0 2px;
  }
  .ui-tabs-nav a, .ui-tabs-nav a span {
        color: #FFFFFF;
    float: left; /* fixes dir=ltr problem and other quirks IE */
    padding: 0 12px;
  }
  .ui-tabs-nav a {
    margin: 5px 0 0; /* position: relative makes opacity fail for disabled tab in IE */
    padding-left: 0;
    background-position: 100% 0;
    text-decoration: none;
    white-space: nowrap; /* @ IE 6 */
    outline: 0; /* @ Firefox, prevent dotted border after click */
  }
  .ui-tabs-nav a:link, .ui-tabs-nav a:visited {
    color: white;
  }
  


  </style>
  
</head>

<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode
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
function Report()
{
	//alert("Draft");

    var yer=document.Loan_cutoffdate_details_Frm.output.value;
	document.Loan_cutoffdate_details_Frm.action="../../../../Loan_Cut_offDate_Details_serv?output="+yer;
    document.Loan_cutoffdate_details_Frm.method="POST";
    document.Loan_cutoffdate_details_Frm.submit();

}
</script>
<body id="bodyid">
<form name="Loan_cutoffdate_details_Frm"
	id="Loan_cutoffdate_details_Frm">
<%
	int oid = 0;
	String oname = "";
%> <%
 	ResultSet rs = null;
 	Connection con = null;
 	PreparedStatement ps = null;
 	ResultSet results = null;
 	try {
 		ResourceBundle rb = ResourceBundle
 				.getBundle("Servlets.Security.servlets.Config");
 		String ConnectionString = "";
 		String strDriver = rb.getString("Config.DATA_BASE_DRIVER");
 		String strdsn = rb.getString("Config.DSN");
 		String strhostname = rb.getString("Config.HOST_NAME");
 		String strportno = rb.getString("Config.PORT_NUMBER");
 		String strsid = rb.getString("Config.SID");
 		String strdbusername = rb.getString("Config.USER_NAME");
 		String strdbpassword = rb.getString("Config.PASSWORD");

 		//ConnectionString = strdsn.trim() + "@" + strhostname.trim()
 			//	+ ":" + strportno.trim() + ":" + strsid.trim();
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
 		Class.forName(strDriver.trim());

 		con = DriverManager.getConnection(ConnectionString,
 				strdbusername.trim(), strdbpassword.trim());
 	} catch (Exception e) {
 		System.out.println("Exception in connection...." + e);
 	}
 	HttpSession session1 = request.getSession(false);
 	UserProfile empProfile = (UserProfile) session1
 			.getAttribute("UserProfile");

 	System.out.println("user id::" + empProfile.getEmployeeId());
 	int empid = empProfile.getEmployeeId();

 	try {

 		ps = con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
 		ps.setInt(1, empid);
 		results = ps.executeQuery();
 		if (results.next()) {
 			oid = results.getInt("OFFICE_ID");
 		}
 		results.close();
 		ps.close();
 		ps = con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "
 				+ " left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "
 				+ " inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "
 				+ " where OFFICE_ID=?");
 		ps.setInt(1, oid);
 		results = ps.executeQuery();
 		if (results.next()) {
 			oname = results.getString("OFFICE_NAME");
 		}
 	} catch (SQLException e) {
 		System.out.println(e);
 	}
 %>
<table cellspacing="3" cellpadding="2" border="1" width="100%"
	align="center">
	<tr>
		<th colspan="2" class="tdH">Loan Details as on CutOff Date</th>
	</tr>
	<tr>
		<th class="tdH" colspan="2" align="left">Office Details</th>
	</tr>
	<tr>
		<td class="table">Office Id</td>
		<td class="table"><input type="text" name="txtOffId"
			id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab"
			readonly="readonly" />
	</tr>
	<tr>
		<td class="table">Office Name</td>
		<td class="table"><input type="text" id="office_name"
			value="<%=oname%>" class="disab" readonly="readonly" size="60" />
	</tr>

	<tr>
		<th class="tdH" colspan="2" align="left">Employee Details</th>
	</tr>
	<tr>
		<td class="table">Employee Id</td>
		<td class="table"><input type="text" name="txtEmployeeid"
			id="txtEmployeeid" maxlength="5" size="5" onblur="met();" /> <img
			src="../../../../images/c-lovi.gif" width="20" height="20"
			alt="empList" onclick="servicepopupSR();">
	</tr>

	<tr>
		<td class="table">Employee Name</td>
		<td class="table"><input type="text" id="emp_name"
			name="emp_name" class="disab" readonly="readonly" />
	</tr>
	<tr>
		<td class="table">Designation</td>
		<td class="table"><input type="text" id="desg_name"
			name="desg_name" class="disab" readonly="readonly" />
	</tr>
</table>
<!-- started -->
<div id="tabs">
<ul>
	<li><a href="#fragment-1"><span><strong>New
	Loan Entry</strong></span></a></li>
	<li><a href="#fragment-2"><span><strong>Existing
	Loan Details</strong></span></a></li>
</ul>
<div id="fragment-1">
<table border="1" width="100%">


	<tr>
		<td class="table">Loan Type Code</td>
		<td class="table"><select size="1" name="cmbLoantypedesc"
			id="cmbLoantypedesc" onchange="callServer('loantype',null)">
			<option value="">--Select Loan Description--</option>
			<%
				try {
					ps = con.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR'");
					rs = ps.executeQuery();
					while (rs.next()) {
						out.println("<option value=" + rs.getString("LOAN_CODE")
								+ ">" + rs.getString("LOAN_DESC") + "</option>");
					}
				} catch (Exception e) {
					System.out.println("Exception in Reason combo..." + e);
				} finally {
					rs.close();
					ps.close();

				}
			%>
		</select> <select size="1" name="cmbLoantypecode" id="cmbLoantypecode"
			onchange="callServer('loadrcp',null)">
			<option value="">--Select Loan Type--</option>
		</select></td>

	</tr>
	<tr>
		<td class="table">
		<div align="left">Cut off Date</div>
		</td>
		<td colspan="1" class="table">
		<div align="left"><input type="text" name="cod" id="cod"
			value="" maxlength="10" onblur="Validate_date_1()" /> <img
			id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.Loan_cutoffdate_details_Frm.cod);"
			alt="Show Calendar" /><br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font> </div>
		</td>
	</tr>
	<tr>
		<td class="table">
		<div align="left">Total No. of Instalments</div>
		</td>
		<td colspan="1" class="table">
		<div align="left"><input type="text" name="tot_no_instal"
			id="tot_no_instal" value="" maxlength="3"
			onkeypress="return isNumberKey(event)" /></div>
		</td>
	</tr>
	<tr>
		<td rowspan="3" colspan="2" class="table">
		<div id="comboselect" style="display: none">
		<table cellspacing="3" cellpadding="2" border="1" width="100%"
			align="center">
			<tr>
				<td class="table">Sanction Proceeding No</td>
				<td class="table"><input type="text" id="refno" maxlength="40"
					name="refno" size="7" /></td>
			</tr>
			<tr>
				<td class="table">Sanction Proceeding Date</td>
				<td class="table"><input type="text" name="refdate"
					id="refdate" value="" maxlength="10"
					onblur="Validate_date_2()" /> <img
					id="fromimg" src="../../../../images/calendr3.gif"
					onclick="showCalendarControl(document.Loan_cutoffdate_details_Frm.refdate);"
					alt="Show Calendar" /><br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font> </td>
			</tr>
			<tr>
				<td class="table">
				<div align="left">Loan Sanctioned Amount</div>
				</td>
				<td class="table"><img
					src="../../../../images/rupeessymbol.png" width="" height="" /> <input
					type="text" id="loan_amount" maxlength="8" name="loan_amount"
					onkeypress="return isNumberKey(event)" size="7" /></td>
			</tr>

		</table>
		</div>
		</td>
		</tr>
		<table id="Existing" cellspacing="3" cellpadding="3" border="1"
			width="100%" align="center">
			<tr>
				<td class="tdH" colspan="4" align="left" width="70%"><b>Details
				of Recovery Made So Far</b></td>
			</tr>
			<tr class="tdH">
				<td align="center">No</td>
				<td align="center">Amount</td>
				<td align="center">Period in Months</td>
				<td align="center">Sub Total</td>
			</tr>
			<tr>
				<td class="table" align="center">1</td>
				<td class="table" align="left"><img
					src="../../../../images/rupeessymbol.png" width="" height="" /> <input
					type="text" maxlength="7" id="txtInsamount1" name="txtInsamount1"
					onkeypress="return isNumberKey(event)" size="" onblur="caltotl1()" /></td>
				<td align="left" class="table"><input type="text"
					id="txtMonthsperiod1" name="txtMonthsperiod1"
					onkeypress="return isNumberKey(event)" maxlength="3" size="" onblur="caltotl1()"/></td>
					<td align="right" class="table"><input type="text"
					id="subtotal1" name="subtotal1" readonly="readonly"
					  size="" /></td>
			</tr>
			<tr>
				<td align="center" class="table">2</td>
				<td align="left" class="table"><img
					src="../../../../images/rupeessymbol.png" width="" height="" /> <input
					type="text" maxlength="7" id="txtInsamount2" name="txtInsamount2"
					onkeypress="return isNumberKey(event)" size="" onblur="caltotl2()"/></td>
				<td class="table" align="left"><input type="text"
					id="txtMonthsperiod2" name="txtMonthsperiod2" maxlength="3"
					onkeypress="return isNumberKey(event)" size="" onblur="caltotl2()"/></td>
					<td align="right" class="table"><input type="text"
					id="subtotal2" name="subtotal2" readonly="readonly"
					  size="" /></td>
			</tr>
			<tr>
				<td class="table" align="center">3</td>
				<td class="table" align="left"><img
					src="../../../../images/rupeessymbol.png" width="" height="" /> <input
					type="text" id="txtInsamount3" name="txtInsamount3" maxlength="7"
					onkeypress="return isNumberKey(event)" size="" onblur="caltotl3()"/></td>
				<td class="table" align="left"><input type="text"
					id="txtMonthsperiod3" maxlength="3" name="txtMonthsperiod3"
					onkeypress="return isNumberKey(event)" size="" onblur="caltotl3()"/></td>
					<td align="right" class="table"><input type="text"
					id="subtotal3" name="subtotal3" readonly="readonly" 
					  size="" /></td>
			</tr>
			<tr>
			<td align="right" class="table" colspan="4">
			 Total    : <input type="text"
					id="totally" name="totally" readonly="readonly"
					  size="" />
			</td>
			</tr>
		</table>
		<table id="Existing" cellspacing="3" cellpadding="3" border="1"
			width="100%" align="center">
			<tr>
				<td class="table">Recovery Starting Year</td>
				<td class="table"><input type="text" id="txtRecovery_year"
					name="txtRecovery_year" maxlength="4"
					onkeypress="return isNumberKey(event)" size="7" /></td>
			</tr>
			<tr>
				<td class="table">Recovery Starting Month</td>
				<td class="table"><select name="recovery_start_month"
					id="recovery_start_month">
					<option value="0">Select Month</option>
					<%
						String[] shortMonths = new DateFormatSymbols().getShortMonths();
						for (int i1 = 0; i1 < 12; i1++) {
					%>
					<option value="<%=i1 + 1%>"><%=shortMonths[i1]%></option>
					<%
						}
					%>
				</select></td>
			</tr>
			<tr>
				<td class="table">Balance Amount To Be Recovered</td>
				<td class="table"><img
					src="../../../../images/rupeessymbol.png" width="" height="" /> <input
					type="text" id="bal_recov" name="bal_recov" onblur="checkamt()"
					onkeypress="return isNumberKey(event)" maxlength="7" /></td>
			</tr>
			<tr>
				<td class="table" colspan="2">Remarks<br />
				<textarea name="remark" id="remark" rows="5" maxlength="150"
					style="height: 66px; width: 500px"></textarea></td>

			</tr>
			<tr>
				<th class="tdH" colspan="2" align="left">Last Recoverd</th>
			</tr>
		</table>
		<table id="Existing" cellspacing="3" cellpadding="3" border="1"
			width="100%" align="center">
			<tr class="tdH">
				<td align="center">Instalment No</td>
				<td align="center">Year</td>
				<td align="center">Month</td>
			</tr>
			<tr>
				<td class="table" align="center"><input type="text"
					id="txtInstalmentno" name="txtInstalmentno" maxlength="3"
					onkeypress="return isNumberKey(event)" size="" /></td>
				<td class="table" align="center"><input type="text"
					id="txtInstalmentyear" name="txtInstalmentyear" maxlength="4"
					onkeypress="return isNumberKey(event)" size="" /></td>
				<td class="table" align="center"><select
					name="recovery_last_month" id="recovery_last_month">
					<option value="0">Select Month</option>
					<%
						String[] shortMonths2 = new DateFormatSymbols().getShortMonths();
						for (int i1 = 0; i1 < 12; i1++) {
					%>
					<option value="<%=i1 + 1%>"><%=shortMonths2[i1]%></option>
					<%
						}
					%>
				</select></td>
			</tr>



			<tr>
				<td class="table" colspan="3" align="center">
				<input type="button" name="CmdAdd" value="SUBMIT" id="CmdAdd" onclick="callServer('Add','null')" />  
				<input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" />
					</td>
			</tr>
		</table>
		</div>
		<div id="fragment-2">
	<table cellspacing="2" cellpadding="3" border="1" width="100%">
		<tr class="table">
			<td>
			<div align="left">Existing Loans <font color="#ff2121">
			</font></div>



			</td>
			<td>
			<div align="left"><select size="1" name="cmbedesc"
				id="cmbedesc" onchange="existingloan()">
				<option value="">--Select Loan Description--</option>
				<%
					try {
						ps = con.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR'");
						rs = ps.executeQuery();
						while (rs.next()) {
							out.println("<option value=" + rs.getString("LOAN_CODE")
									+ ">" + rs.getString("LOAN_DESC") + "</option>");
						}
					} catch (Exception e) {
						System.out.println("Exception in Reason combo..." + e);
					} finally {
						rs.close();
						ps.close();

					}
				%>
			</select>
			<select size="1" name="existloan" onchange="loadvalues()"
				id="existloan">
				<option value="">--Select Loan Type--</option></div>

			</td>
		</tr>
		<tr class="table">
			<td colspan="2">
			<div id="colect" name="colect" style="display: none">
			<table border="1" width="100%">
				<tr>
					<td class="table">
					<div align="left">Cut off Date</div>
					</td>
					<td colspan="1" class="table">
					<div align="left"><input type="text" name="cod_1" id="cod_1"
						value="" maxlength="10" 
						onblur="Validate_date_3();" /> <img
						id="fromimg" src="../../../../images/calendr3.gif"
						onclick="showCalendarControl(document.Loan_cutoffdate_details_Frm.cod_1);"
						alt="Show Calendar" /><br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font> </td></div>
					</td>
				</tr>
				<tr>
					<td class="table">
					<div align="left">Total No. of Instalments</div>
					</td>
					<td colspan="1" class="table">
					<div align="left"><input type="text" name="tot_no_instal_1"
						id="tot_no_instal_1" value="" maxlength="3"
						onkeypress="return isNumberKey(event)" /></div>
					</td>
				</tr>
				<tr>
					<td rowspan="3" colspan="2" class="table">
					<div id="divnew" style="display: none">
					<table cellspacing="3" cellpadding="2" border="1" width="100%"
						align="center">
						<tr>
							<td class="table">Sanction Proceeding No</td>
							<td class="table"><input type="text" id="refno_1" 
								maxlength="40" name="refno_1" size="7" /></td>
						</tr>
						<tr>
							<td class="table">Sanction Proceeding Date</td>
							<td class="table"><input type="text" name="refdate_1"
								id="refdate_1" value="" maxlength="10"
								
								onblur="Validate_date_4();" /> <img
								id="fromimg" src="../../../../images/calendr3.gif"
								onclick="showCalendarControl(document.Loan_cutoffdate_details_Frm.refdate_1);"
								alt="Show Calendar" /><br/><font color="#CC0000"><b>(dd/mm/yyyy)</b></font> </td></td>
						</tr>
						<tr>
							<td class="table">
							<div align="left">Loan Sanctioned Amount</div>
							</td>
							<td class="table"><img
								src="../../../../images/rupeessymbol.png" width="" height="" />
							<input type="text" id="loan_amount_1" maxlength="8"
								name="loan_amount_1" onkeypress="return isNumberKey(event)"
								size="7" /></td>
						</tr>

					</table>
					</div>
					</td>
				</tr>
			</table>
			<table id="Existing" cellspacing="3" cellpadding="3" border="1"
				width="100%" align="center">
				<tr>
					<td class="tdH" colspan="4" align="left" width="70%"><b>Details
					of Recovery Made So Far</b></td>
				</tr>
				<tr class="tdH">
					<td align="center">No</td>
					<td align="center">Amount</td>
					<td align="center">Period in Months</td>
					<td align="center">Sub Total</td>
				</tr>
				<tr>
					<td class="table" align="center">1</td>
					<td class="table" align="left"><img
						src="../../../../images/rupeessymbol.png" width="" height="" /> <input
						type="text" maxlength="7" id="txtInsamount1_1" name="txtInsamount1_1" onblur="caltotl1_1()"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td align="left" class="table"><input type="text"
						id="txtMonthsperiod1_1" name="txtMonthsperiod1_1"
						onkeypress="return isNumberKey(event)" maxlength="3" size=""  onblur="caltotl1_1()"/></td>
					<td align="right" class="table"><input type="text"
					id="subtotal1_1" name="subtotal1_1" readonly="readonly"
					  size="" /></td>
				</tr>
				<tr>
					<td align="center" class="table">2</td>
					<td align="left" class="table"><img
						src="../../../../images/rupeessymbol.png" width="" height="" /> <input
						type="text" maxlength="7" id="txtInsamount2_1" name="txtInsamount2_1" onblur="caltotl2_1()"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td class="table" align="left"><input type="text"
						id="txtMonthsperiod2_1" name="txtMonthsperiod2_1" maxlength="3"
						onkeypress="return isNumberKey(event)" size=""  onblur="caltotl2_1()"/></td>
					<td align="right" class="table"><input type="text"
					id="subtotal2_1" name="subtotal2_1" readonly="readonly"
					  size="" /></td>
				</tr>
				<tr>
					<td class="table" align="center">3</td>
					<td class="table" align="left"><img
						src="../../../../images/rupeessymbol.png" width="" height="" /> <input
						type="text" id="txtInsamount3_1" name="txtInsamount3_1" maxlength="7" onblur="caltotl3_1()"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td class="table" align="left"><input type="text"
						id="txtMonthsperiod3_1" maxlength="3" name="txtMonthsperiod3_1" onblur="caltotl3_1()"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td align="right" class="table"><input type="text"
					id="subtotal3_1" name="subtotal3_1" readonly="readonly" 
					  size="" /></td>
				</tr>
				<tr>
			<td align="right" class="table" colspan="4">
			 Total    : <input type="text"
					id="totally_1" name="totally_1" readonly="readonly"
					  size="" />
			</td>
			</tr>
			</table>
			<table id="Existing" cellspacing="3" cellpadding="3" border="1"
				width="100%" align="center">
				<tr>
					<td class="table">Recovery Starting Year</td>
					<td class="table"><input type="text" id="txtRecovery_year_1"
						name="txtRecovery_year_1" maxlength="4"
						onkeypress="return isNumberKey(event)" size="7" /></td>
				</tr>
				<tr>
					<td class="table">Recovery Starting Month</td>
					<td class="table"><select name="recovery_start_month_1"
						id="recovery_start_month_1">
						<option value="0">Select Month</option>
						<%
							for (int i1 = 0; i1 < 12; i1++) {
						%>
						<option value="<%=i1 + 1%>"><%=shortMonths[i1]%></option>
						<%
							}
						%>
					</select></td>
				</tr>
				<tr>
					<td class="table">Balance Amount To Be Recovered</td>
					<td class="table"><img
						src="../../../../images/rupeessymbol.png" width="" height="" /> <input
						type="text" id="bal_recov_1" name="bal_recov_1"
						onkeypress="return isNumberKey(event)" maxlength="7" /></td>
				</tr>
				<tr>
					<td class="table" colspan="2">Remarks<br />
					<textarea name="remark_1" id="remark_1" rows="5" maxlength="150"
						style="height: 66px; width: 500px"></textarea></td>

				</tr>
				<tr>
					<th class="tdH" colspan="2" align="left">Last Recoverd</th>
				</tr>
			</table>
			<table id="Existing" cellspacing="3" cellpadding="3" border="1"
				width="100%" align="center">
				<tr class="tdH">
					<td align="center">Instalment No</td>
					<td align="center">Year</td>
					<td align="center">Month</td>
				</tr>
				<tr>
					<td class="table" align="center"><input type="text"
						id="txtInstalmentno_1" name="txtInstalmentno_1" maxlength="3"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td class="table" align="center"><input type="text"
						id="txtInstalmentyear_1" name="txtInstalmentyear_1" maxlength="4"
						onkeypress="return isNumberKey(event)" size="" /></td>
					<td class="table" align="center"><select
						name="recovery_last_month_1" id="recovery_last_month_1">
						<option value="0">Select Month</option>
						<%
							for (int i1 = 0; i1 < 12; i1++) {
						%>
						<option value="<%=i1 + 1%>"><%=shortMonths2[i1]%></option>
						<%
							}
						%>
					</select></td>
				</tr>



				<tr>
					<td class="table" colspan="3" align="center"><input
						type="button" name="update" value="UPDATE" id="update"
						onclick="callServer('Update','null')" /> <input type="button"
						name="dete" value="DELETE" id="dete"
						onclick="callServer('Delete','null')" /> <input type="button"
						name="validate" value="VALIDATE" id="CmdValidate"
						onclick="callServer('validate','null')" /> <input type="button"
						name="CmdClear" value="CLEAR ALL" id="CmdClear"
						onclick="clearAll()" /></td>
				</tr>
			</table>
			</div>
			</td>
		</tr>
	</table>

	</div>








<table cellspacing="2" cellpadding="3" border="1" width="100%"
	align="center">
	<tr>
		<td class="arial">
		<div align="center">Report Type : <select name="ouput"
			id="output" style="width: 82px">
			<option value="PDF" selected="selected">PDF</option>
			<option value="EXCEL">EXCEL</option>
			<option value="TXT">TEXT</option>
		</select> <input type="button" name="print" id="print" value="REPORT"
			onclick="Report()" /> <input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="window.close()" align="middle" />
		</div>
		</td>
	</tr>
</table>
</form>
</body>
</html>