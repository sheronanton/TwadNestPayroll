<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="java.text.DateFormat,java.text.SimpleDateFormat"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252" />
<script type="text/javascript" src="../script/HRM_Pay_Emp_Element_Cfg.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
<script type="text/javascript">
function fetchBranches(bankId, unitId) {
    const xhr = new XMLHttpRequest();
    const url = "HRM_Pay_Emp_Element_Cfg.jsp?bank_id=" + encodeURIComponent(bankId) + "&unit_id=" + encodeURIComponent(unitId);
    xhr.open("GET", url, true);
    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                document.getElementById("branch_name").innerHTML = xhr.responseText;
            } else {
                console.error("Error fetching branches: " + xhr.status);
                document.getElementById("branch_name").innerHTML = "<option value=''>Error loading branches</option>";
            }
        }
    };
    xhr.onerror = function () {
        console.error("Network error while fetching branches");
        document.getElementById("branch_name").innerHTML = "<option value=''>Network error</option>";
    };
    xhr.send();
}

function fetchBranches1(bankId, unitId) {
    const xhr = new XMLHttpRequest();
    const url = "HRM_Pay_Emp_Element_Cfg.jsp?bank_id=" + encodeURIComponent(bankId) + "&unit_id=" + encodeURIComponent(unitId);
    xhr.open("GET", url, true);

    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                // Parse the XML response
                const responseXML = xhr.responseXML;
                const bankIdFromResponse = responseXML.getElementsByTagName("bankId")[0].firstChild.nodeValue;
                const bankBranchIdFromResponse = responseXML.getElementsByTagName("bankBranchId")[0].firstChild.nodeValue;
                const bankNameFromResponse = responseXML.getElementsByTagName("bankName")[0].firstChild.nodeValue;
                const bankBranchNameFromResponse = responseXML.getElementsByTagName("bankBranchName")[0].firstChild.nodeValue;

                // Set the selected bank in the dropdown
                const bankSelect = document.getElementById("bank_name");
                for (let i = 0; i < bankSelect.options.length; i++) {
                    if (bankSelect.options[i].value == bankIdFromResponse) {
                        bankSelect.selectedIndex = i;
                        break;
                    }
                }

                // Set the selected branch in the branch dropdown
                const branchSelect = document.getElementById("branch_name");
                for (let i = 0; i < branchSelect.options.length; i++) {
                    if (branchSelect.options[i].value == bankBranchIdFromResponse) {
                        branchSelect.selectedIndex = i;
                        break;
                    }
                }

                // Optionally, you can also set the displayed values (if needed):
                document.getElementById("bank_name").value = bankNameFromResponse;
                document.getElementById("branch_name").value = bankBranchNameFromResponse;
            } else {
                console.error("Error fetching branches: " + xhr.status);
                document.getElementById("branch_name").innerHTML = "<option value=''>Error loading branches</option>";
            }
        }
    };

    xhr.onerror = function () {
        console.error("Network error while fetching branches");
        document.getElementById("branch_name").innerHTML = "<option value=''>Network error</option>";
    };

    xhr.send();
}




</script>
<title>Employee Pay Element Configuration Details</title>
</head>
<body>
<%
    // AJAX handling for branch dropdown
    String bankIdParam = request.getParameter("bank_id");
    String unitIdParam = request.getParameter("unit_id");

    if (bankIdParam != null && unitIdParam != null) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ResourceBundle rs1 = ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
            String strdsn = rs1.getString("Config.DSN");
            String strhostname = rs1.getString("Config.HOST_NAME");
            String strportno = rs1.getString("Config.PORT_NUMBER");
            String strsid = rs1.getString("Config.SID");
            String strdbusername = rs1.getString("Config.USER_NAME");
            String strdbpassword = rs1.getString("Config.PASSWORD");
            String ConnectionString = strdsn.trim() + "://" + strhostname.trim() + ":" + strportno.trim() + "/" + strsid.trim();
            Class.forName(strDriver.trim());
            con = DriverManager.getConnection(ConnectionString, strdbusername.trim(), strdbpassword.trim());

           
            
            
            String sql = "SELECT " +
            "	a.bank_branch_id, a.bank_branch_name  " +
            " FROM " +
            "	HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
            "	A INNER JOIN HRM_PAY_LOCAL_BANK_BRANCH_MST b ON b.bank_id = A.bank_id  " +
            "	AND b.BANK_BRANCH_ID = A.BANK_BRANCH_ID  " +
            " WHERE " +
            "	b.bank_id = ?  " +
            "	AND b.accounting_unit_id = ?  " +
            " ORDER BY " +
            "	A.BANK_BRANCH_NAME";
            
            ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(bankIdParam));
            ps.setInt(2, Integer.parseInt(unitIdParam));
            rs = ps.executeQuery();

            out.println("<option value=''>--Select Branch--</option>");
            while (rs.next()) {
                out.println("<option value='" + rs.getInt("bank_branch_id") + "'>" + rs.getString("bank_branch_name") + "</option>");
            }
        } catch (Exception e) {
            out.println("<option value=''>Error loading branches</option>");
            e.printStackTrace();
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (ps != null) try { ps.close(); } catch (SQLException e) { e.printStackTrace(); }
            if (con != null) try { con.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        return;
    }
%>

<%
    int oid = 0, unit_id = 0, i = 0;
    int acc_for[] = new int[5];
    int acc_off_id = 0;
    HttpSession session1 = request.getSession(false);
    UserProfile empProfile = (UserProfile) session1.getAttribute("UserProfile");
    int empid = empProfile.getEmployeeId();
    String oname = "", oadd1 = "", oadd2 = "", ocity = "", odist = "", olid = "", owid = "", olevelname = "", oldcode = "";
    String olname = "", olevelid = "";
    String ownature = "", unit_name = "";
    String user_id = "twad" + empid;
    int bankId = 0;
    int unitId = 0;
    int bank_branch_id = 0;
    Connection con = null;
    ResultSet rs = null, results = null;
    PreparedStatement ps = null;

    try {
        ResourceBundle rs1 = ResourceBundle.getBundle("Servlets.Security.servlets.Config");
        String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
        String strdsn = rs1.getString("Config.DSN");
        String strhostname = rs1.getString("Config.HOST_NAME");
        String strportno = rs1.getString("Config.PORT_NUMBER");
        String strsid = rs1.getString("Config.SID");
        String strdbusername = rs1.getString("Config.USER_NAME");
        String strdbpassword = rs1.getString("Config.PASSWORD");
        String ConnectionString = strdsn.trim() + "://" + strhostname.trim() + ":" + strportno.trim() + "/" + strsid.trim();
        Class.forName(strDriver.trim());
        con = DriverManager.getConnection(ConnectionString, strdbusername.trim(), strdbpassword.trim());
        System.out.println("Connected to database");
    } catch (Exception e) {
        System.out.println("Exception in connection: " + e);
        e.printStackTrace();
    }

    String dateStr = "";
    try {
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date = new java.util.Date();
        dateStr = dateFormat.format(date);

        try {
            ps = con.prepareStatement("SELECT OFFICE_ID FROM HRM_EMP_CURRENT_POSTING WHERE EMPLOYEE_ID=?");
            ps.setInt(1, empid);
            results = ps.executeQuery();
            if (results.next()) {
                oid = results.getInt("OFFICE_ID");
            }
            results.close();
            ps.close();

            ps = con.prepareStatement("SELECT a.OFFICE_NAME, a.OFFICE_ADDRESS1, a.OFFICE_ADDRESS2, a.DISTRICT_CODE, a.CITY_TOWN_NAME, " +
                                     "a.OFFICE_LEVEL_ID, a.PRIMARY_WORK_ID, b.DISTRICT_NAME, c.OFFICE_LEVEL_NAME " +
                                     "FROM COM_MST_OFFICES a " +
                                     "LEFT OUTER JOIN com_mst_districts b ON b.DISTRICT_CODE = a.DISTRICT_CODE " +
                                     "INNER JOIN com_mst_office_levels c ON c.office_level_id = a.office_level_id " +
                                     "WHERE OFFICE_ID=?");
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
            results.close();
            ps.close();
        } catch (SQLException e) {
            System.out.println("SQL Exception in office details: " + e);
            e.printStackTrace();
        }
    } catch (Exception e) {
        System.out.println("Exception in date or session handling: " + e);
        e.printStackTrace();
    }
%>

<table cellspacing="2" cellpadding="3" border="1" width="89%" align="center">
    <tr>
        <td colspan="7" class="tdH">
            <div align="center"><strong>Employee Bank Account Details</strong></div>
        </td>
    </tr>
    <tr class="table">
        <td colspan="7" class="tdH">Office Details</td>
    </tr>
    <tr class="table">
        <td colspan="4">Office ID</td>
        <td colspan="3">
            <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
        </td>
    </tr>
    <tr class="table">
        <td colspan="4">Office Name</td>
        <td colspan="3">
            <input type="text" name="txtOffName" id="txtOffName" value="<%=oname%>" maxlength="30" size="43" class="disab" readonly="readonly"/>
        </td>
    </tr>
    <tr class="tdH">
        <td colspan="7">Accounting Details</td>
    </tr>
    <tr class="table">
        <td align="left" colspan="4">Accounting Unit Code</td>
        <td align="left" colspan="3">
            <select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1">
                <%
                    int unitid1 = 0;
                    String unitname1 = "";
                    try {
                        if (oid == 5000) {
                            String getWing = "SELECT ACCOUNTING_UNIT_ID, ACCOUNTING_UNIT_NAME, OFFICE_WING_SINO " +
                                            "FROM FAS_MST_ACCT_UNITS WHERE ACCOUNTING_UNIT_ID=3 AND ACCOUNTING_UNIT_OFFICE_ID=?";
                            ps = con.prepareStatement(getWing);
                            ps.setInt(1, oid);
                            rs = ps.executeQuery();
                            if (rs.next()) {
                                unitid1 = rs.getInt("ACCOUNTING_UNIT_ID");
                                out.println("<option value='" + unitid1 + "'>" + rs.getString("ACCOUNTING_UNIT_NAME") + "</option>");
                                System.out.println("unitid1: " + unitid1 + ", Unit Name: " + rs.getString("ACCOUNTING_UNIT_NAME"));
                            }
                            rs.close();
                            ps.close();
                        } else {
                            ps = con.prepareStatement("SELECT ACCOUNTING_UNIT_ID FROM FAS_MST_ACCT_UNIT_OFFICES WHERE ACCOUNTING_FOR_OFFICE_ID=?");
                            ps.setInt(1, oid);
                            rs = ps.executeQuery();
                            if (rs.next()) {
                                unitid1 = rs.getInt("ACCOUNTING_UNIT_ID");
                            }
                            rs.close();
                            ps.close();

                            ps = con.prepareStatement("SELECT ACCOUNTING_UNIT_ID, ACCOUNTING_UNIT_NAME FROM FAS_MST_ACCT_UNITS WHERE ACCOUNTING_UNIT_ID=?");
                            ps.setInt(1, unitid1);
                            rs = ps.executeQuery();
                            if (rs.next()) {
                                unitid1 = rs.getInt("ACCOUNTING_UNIT_ID");
                                unitname1 = rs.getString("ACCOUNTING_UNIT_NAME");
                                out.println("<option value='" + unitid1 + "'>" + unitname1 + "</option>");
                            }
                            rs.close();
                            ps.close();
                        }
                        System.out.println("unitid1 final: " + unitid1);
                    } catch (Exception e) {
                        System.out.println("Exception in Accounting Unit: " + e);
                        e.printStackTrace();
                    }
                %>
            </select>
            <input type="hidden" name="formstat" value="Add"/>
        </td>
    </tr>
    <tr class="table">
        <td align="left" colspan="4">Accounting For Office Code</td>
        <td align="left" colspan="3">
            <select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2">
                <%
                    try {
                        if (oid == 5000) {
                            out.println("<option value='" + oid + "'>HEAD OFFICE</option>");
                            acc_off_id = oid;
                        } else {
                            ps = con.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, OFFICE_NAME " +
                                                     "FROM (SELECT ACCOUNTING_UNIT_ID, ACCOUNTING_FOR_OFFICE_ID " +
                                                     "FROM FAS_MST_ACCT_UNIT_OFFICES WHERE ACCOUNTING_UNIT_ID=?) ACC " +
                                                     "JOIN (SELECT OFFICE_ID, OFFICE_NAME FROM COM_MST_OFFICES WHERE OFFICE_STATUS_ID='CR') OFF " +
                                                     "ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID");
                            ps.setInt(1, unitid1);
                            rs = ps.executeQuery();
                            if (rs.next()) {
                                out.println("<option value='" + rs.getInt("ACCOUNTING_FOR_OFFICE_ID") + "'>" + rs.getString("OFFICE_NAME") + "</option>");
                                acc_off_id = rs.getInt("ACCOUNTING_FOR_OFFICE_ID");
                                System.out.println("acc_off_id: " + acc_off_id);
                            }
                            rs.close();
                            ps.close();
                        }
                    } catch (Exception e) {
                        System.out.println("Exception in Office Code: " + e);
                        e.printStackTrace();
                    }
                %>
            </select>
        </td>
    </tr>
    <tr class="table">
        <td colspan="4"><div align="left">Pay Bill Group</div></td>
        <td colspan="3">
            <div align="left">
                <select name="PAY_BILL_GROUP_ID" id="PAY_BILL_GROUP_ID">
                    <%
                        try {
                            if (acc_off_id == 5000) {
                                String sql = "SELECT a.pay_bill_group_id, pay_bill_group_desc " +
                                             "FROM (SELECT Pay_Bill_Group_Id, Office_Id, User_Id " +
                                             "FROM Hrm_Pay_User_Auth_Mst WHERE User_Id=? AND Office_Id=?) a " +
                                             "LEFT OUTER JOIN (SELECT PAY_BILL_GROUP_ID, PAY_BILL_GROUP_DESC " +
                                             "FROM HRM_PAY_BILL_GROUP_MST WHERE OFFICE_ID=? AND ACCOUNTING_UNIT_ID=?) b " +
                                             "ON a.pay_bill_group_id=b.pay_bill_group_id";
                                ps = con.prepareStatement(sql);
                                ps.setString(1, user_id);
                                ps.setInt(2, acc_off_id);
                                ps.setInt(3, acc_off_id);
                                ps.setInt(4, unitid1);
                                rs = ps.executeQuery();
                                while (rs.next()) {
                                    out.println("<option value='" + rs.getString("PAY_BILL_GROUP_ID") + "'>" + rs.getString("PAY_BILL_GROUP_DESC") + "</option>");
                                }
                                rs.close();
                                ps.close();
                            } else {
                                ps = con.prepareStatement("SELECT PAY_BILL_GROUP_ID, PAY_BILL_GROUP_DESC " +
                                                         "FROM HRM_PAY_BILL_GROUP_MST WHERE OFFICE_ID=? AND ACCOUNTING_UNIT_ID=?");
                                ps.setInt(1, acc_off_id);
                                ps.setInt(2, unitid1);
                                rs = ps.executeQuery();
                                while (rs.next()) {
                                    out.println("<option value='" + rs.getString("PAY_BILL_GROUP_ID") + "'>" + rs.getString("PAY_BILL_GROUP_DESC") + "</option>");
                                }
                                rs.close();
                                ps.close();
                            }
                        } catch (Exception e) {
                            System.out.println("Exception in Pay Bill Group: " + e);
                            e.printStackTrace();
                        }
                    %>
                </select>
            </div>
        </td>
    </tr>
    <tr class="table">
        <td colspan="7" class="tdH"><div align="left">Employee Details</div></td>
    </tr>
    <tr class="table">
        <td colspan="4">Employee ID</td>
        <td colspan="3">
            <input type="text" name="emp_id" id="emp_id" maxlength="5" size="5" onblur="met();" onkeypress="return numbersonly1(event,this);"/>
            <img src="../../../../images/c-lovi.gif" name="em_ids" width="20" height="20" alt="empList" onclick="servicepopupSR();">
        </td>
    </tr>
    <tr class="table">
        <td colspan="4"><font color="#808080">Employee Name</font></td>
        <td colspan="3">
            <input type="text" name="emp_name" id="emp_name" style="background-color: #ffffff" maxlength="60" size="40" disabled="disabled"/>
        </td>
    </tr>
    <tr class="table">
        <td colspan="4"><font color="#808080">Designation</font></td>
        <td colspan="3">
            <%
                String empId = request.getParameter("emp_id");
                String designation = "";
                if (empId != null && !empId.isEmpty()) {
                    try {
                        ps = con.prepareStatement("SELECT designation_name FROM hrm_mst_designations WHERE designation_id IN " +
                                                 "(SELECT designation_id FROM hrm_emp_current_posting WHERE employee_id=?)");
                        ps.setString(1, empId);
                        rs = ps.executeQuery();
                        if (rs.next()) {
                            designation = rs.getString("designation_name");
                        }
                        rs.close();
                        ps.close();
                    } catch (Exception e) {
                        System.out.println("Exception in Designation: " + e);
                        e.printStackTrace();
                    }
                }
            %>
            <input type="text" name="designation" id="designation" size="30" disabled="disabled" value="<%=designation%>"
                   style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
        </td>
    </tr>
    <tr class="table">
        <td colspan="4"><font color="#808080">Pay Band</font></td>
        <td colspan="3">
            <input type="text" name="payband" id="payband" size="30" disabled="disabled"
                   style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
        </td>
    </tr>
    <tr class="table">
        <td colspan="4"><font color="#808080">Grade Pay</font></td>
        <td colspan="3">
            <input type="text" name="gradepay" id="gradepay" size="30" disabled="disabled"
                   style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
        </td>
    </tr>
    <tr>
        <td colspan="7" class="tdH">Bank Account Details</td>
    </tr>
    <tr class="table">
        <td align="left" colspan="4">Bank Name</td>
        <td colspan="3">
            <select name="bank_name" id="bank_name" onchange="fetchBranches(this.value, '<%=unitid1%>')">
                <%
                    try {
                        String sql = "SELECT mst.bank_id AS bankid, bank_name " +
                                     "FROM (SELECT bank_id FROM hrm_pay_local_bank_mst WHERE accounting_unit_id=? AND PROCESS_FLOW_ID='FR') mst " +
                                     "JOIN (SELECT bank_id, bank_name FROM hrm_pay_global_bank_mst) bank ON mst.bank_id=bank.bank_id " +
                                     "ORDER BY bank_name";
                        ps = con.prepareStatement(sql);
                        ps.setInt(1, unitid1);
                        rs = ps.executeQuery();
                        while (rs.next()) {
                            bankId = rs.getInt("bankid");
                            String bankName = rs.getString("bank_name");
                            out.println("<option value='" + bankId + "'>" + bankName + "</option>");
                        }
                        rs.close();
                        ps.close();
                    } catch (Exception e) {
                        out.println("<option value=''>Error loading banks</option>");
                        System.out.println("Exception in Bank Name: " + e);
                        e.printStackTrace();
                    }
                %>
            </select>
        </td>
    </tr>
    <tr class="table">
        <td align="left" colspan="4">Branch Name</td>
        <td colspan="3">
            <select name="branch_name" id="branch_name">
                <option value="">--Select Branch--</option>
            </select>
        </td>
    </tr>
    <tr><td colspan="4">Account Type</td><td colspan="3"><input type="radio" name="accType" value="Savings Account" checked>Savings Account &nbsp;
<input type="radio" name="accType" value="current Account">Current Account</td></tr>
<tr class="table"><td colspan="4">Account No </td>
<td colspan="3"><input type="text" name="accountNo" id="accountNo" onkeypress="return numbersonly1(event,this);" size="25%" maxlength="16"/></td>
</tr>
<tr class="table"><td colspan="4">Pan No</td>
<td colspan=3><input type="text" name="panNo" id="panNo" size="25%" maxlength="10"/></td></tr>
<tr class="table">
		<td colspan="4">
		<div align="left">Date effective from <font color="#e70000"> </font>(dd/mm/yyyy)
		<font color="#e70000">*</font></div>
		</td>
		<td colspan="3">
    <div align="left">
        <input type="text" name="dateofreq" id="dateofreq" value="" maxlength="10"
               onfocus="javascript:vDateType='3';"
               onkeypress="return dateseparator(event, this);"
               onblur="check_dateformat(this)"/>
        <img id="fromimg" src="<%=request.getContextPath()%>/images/calendr3.gif"
             onclick="showCalendarControl(document.getElementById('dateofreq'));"
             alt="Show Calendar"/>
        (<font color="red">DD/MM/YYYY</font>)
    </div>
</td>
	</tr>
	<tr>
		<td colspan="7" class="tdH"><center><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<!-- <input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled />  -->
			 
<input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" />
			<input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close()"/></center></td>
	</tr>
</table>

<%
// Clean up database resources
try {
    if (rs != null) rs.close();
    if (results != null) results.close();
    if (ps != null) ps.close();
    if (con != null) con.close();
} catch (SQLException e) {
    System.out.println("Exception in closing resources: " + e);
    e.printStackTrace();
}
%>
</body>
</html>