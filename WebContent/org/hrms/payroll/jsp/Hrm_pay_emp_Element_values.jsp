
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
<title>Eligible Earnings and Deductions Updation</title>




<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../script/emp_app_pay_ele_mst_md.js">  </script>
<script type="text/javascript" src="../script/Hrm_pay_emp_element.js">  </script>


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
table.border1{
border-left:1px solid #cccccc;
border-bottom:0px solid #cccccc;
border-right:0px solid #cccccc;
border-top:1px solid #cccccc;
}
table.border1 td{
border-left:0px solid #cccccc;
border-bottom:1px solid #cccccc;
border-right:1px solid #cccccc;
border-top:0px solid #cccccc;
height:30px;
text-align:left !important;
padding:5px;
}
table.border1 th{
border-left:0px solid #cccccc;
border-bottom:1px solid #ffffff;
border-right:1px solid #ffffff;
border-top:0px solid #cccccc;
height:30px;
text-align:left !important;
padding:5px;
font-weight:2px bold;
font-size:16px;
background-color: rgb(181,195,246);
}

input{
border:1px solid #cccccc;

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
 int acc_off_id=0;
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
				.prepareStatement("select m.pay_element_type_id,m.pay_element_type_name from hrm_pay_element_types_mst m where m.process_flow_status_id='FR' and PAY_ELEMENT_TYPE_ID='E' order by m.pay_element_type_name");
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
<table cellspacing="0" cellpadding="0" border="0" class="border1" width="75%">
	<tr class="tdH">
		<th colspan="2">
		<div align="center"><strong>Updation Of Eligible Earnings </strong></div>
		</th>
	</tr>
	<tr>
		<th colspan="2"><strong> Office Details</strong></th>
	</tr>
	<tr>
		<td>Office ID</td>
		<td><input type="text" name="off_id" id="off_id"
			value="<%=oid%>" readonly="readonly"></td>
	</tr>
	<tr>
		<td>Office Name</td>
		<td><input type="text" name="off_name" id="off_name"
			value="<%=oname%>" readonly="readonly" size="40"></td>
	</tr>
    <tr>
	<th colspan="2">Accounting Details</th>
</tr>


<tr>
	<td>        Accounting Unit Code </td> 
	<td><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                      
                        if(oid==5000)
                        { System.out.println(" office "+oid+" employee "+empid);
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=? and OFFICE_WING_SINO=(select OFFICE_WING_SINO from hrm_emp_current_wing where employee_id=? and office_id=?)";
                           PreparedStatement ps1=connection.prepareStatement(getWing);
                            ps1.setInt(1,oid);
                            ps1.setInt(2,empid);
                            ps1.setInt(3,oid);
                           ResultSet result=ps1.executeQuery();
                          System.out.println(getWing+" office "+oid+" employee "+empid+""+oid);
                              if(result.next())
                              {
                              unitid1=result.getInt("ACCOUNTING_UNIT_ID");
                              out.println("<option value="+result.getInt("ACCOUNTING_UNIT_ID")+">"+result.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+unitid1);
                              System.out.println(".."+result.getString("ACCOUNTING_UNIT_NAME"));
                              System.out.println(".."+result.getInt("OFFICE_WING_SINO"));
                              }
                          System.out.println(oid+" "+oname);
                          ps1.close();
                          result.close();
                          }
                              else
                              {
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                results=ps.executeQuery();
                                 if(results.next())
                                 unitid1=0;
                                    unitid1=results.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                results.close();
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
                                ps.setInt(1,unitid1);
                                results=ps.executeQuery();
                                  if(results.next())
                                  {
                                  System.out.println(results.getInt("ACCOUNTING_UNIT_ID"));
                                  unitid1=results.getInt("ACCOUNTING_UNIT_ID");
                                  unitname1=results.getString("ACCOUNTING_UNIT_NAME");
                                  //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                                  out.println("<option value="+results.getInt("ACCOUNTING_UNIT_ID")+" >"+results.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                                  }
                                  
                                  ps.close();
                                  results.close();
                                  }
                          }
                      catch(Exception e)
                        {
                            System.out.println("exception thr "+e);
                        }
                      %>
                      </select> 
	<input type="hidden" name="formstat" value="Add"/>	</td>
</tr>
<tr>
	<td>Accounting For Office Code</td> 
	<td><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                        acc_off_id=oid;
                    }
                    else
                    { ps=connection.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
+"  OFFICE_NAME " 
+"FROM " 
+"  (SELECT ACCOUNTING_UNIT_ID, " 
+"    ACCOUNTING_FOR_OFFICE_ID " 
+"  FROM FAS_MST_ACCT_UNIT_OFFICES " 
+"  WHERE ACCOUNTING_UNIT_ID=? " 
+"  ) ACC " 
+"JOIN " 
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " 
+"  ) OFF " 
+"ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID"
);
                        ps.setInt(1,unitid1);
                        results=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(results.next())
                            {
                              out.println("<option value="+results.getInt("ACCOUNTING_FOR_OFFICE_ID")+">"+results.getString("OFFICE_NAME")+"</option>");                           
                              acc_off_id=results.getInt("ACCOUNTING_FOR_OFFICE_ID")  ;
                                 System.out.println("acc_off_id : "+acc_off_id);      
                           
                           
                            }
}
                    
                
                %>
                    </select></td>
</tr>

	<tr>
		<th colspan="2"><strong> Employee Details</strong></th>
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
			readonly="readonly"></input></td>
	</tr>
	<tr>
		<td>Designation</td>
		<td><input type="text" name="desg" id="desg" readonly="readonly"></input></td>
	</tr>
	<tr>
		<th colspan="2"><strong> Pay Details</strong></th>
	</tr>
	
	
	
<tr>
            <td>
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td>
             
              
                <input type="text" value=<%out.println(year); %> name="syear" id="syear" onblur="loadMonth();" maxlength="4" size=5 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth" onchange="getBreakup();" >
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>
	<tr>
		<td>
		<div align="left">Reporting Period Breakup</div>
		</td>
		<td>
		<div align="left"><select name="pay_breakup" id="pay_breakup" onchange="Load_Name()">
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
	<tr>
		<td>
		<div align="left">Pay Element Sub Type</div>
		</td>
		<td>
		<div align="left"><select name="txtPayEleSub" id="txtPayEleSub"
			onchange="gettingpayElement();">
			<option value="0">Select Pay Element sub Type</option>
		</select></div>
		</td>
	</tr>





	<tr>
		<td colspan="2">
		<center>
		<div id="tablevalues" style="overflow: hidden; display: none">
		<div id="listbox" style="overflow: auto; height: 300px;">

		<table align="center">
			<tr class="tdH">
				<th>Pay Element</th>
				<th >Value Type</th>
				<th colspan="2"> Pay Element Value</th></tr>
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
			value="SUBMIT" onclick="AddPayElement('Add')" /> <input type="button"
			name="validate" id="validate" value="VALIDATE"
			onclick="AddPayElement('validate')" /> <input type="button" name="clear"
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