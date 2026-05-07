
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
	src="../script/apprise-1.5.full.js"></script>
 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/hrm_pay_emp_breakupanother_JS.js">  </script>
<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript" src="../script/Hrm_pay_emp_breakup_earn_ded_JS.js">  </script>


<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
	
	   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
  
  <script>
  $(document).ready(function() {
  
      $("#tabs").tabs();
  
 
  
  });
  </script>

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
	int emp=0;
	String empname="";
	String empdesign="";
	int empyear=0;
	int empmonth=0;
	  PreparedStatement stat=null,Pstatement=null,Pstmt1=null,Pstmt2=null;
	  ResultSet rset=null,rset1=null,rset2=null;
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
	
	
	try
	{
		 emp=Integer.parseInt(request.getParameter("emp"));
		 empname=request.getParameter("empname");
		 empdesign=request.getParameter("empdesign");
		 empyear=Integer.parseInt(request.getParameter("year"));
		 empmonth=Integer.parseInt(request.getParameter("month"));
	}
	catch(Exception e)
	{
		
	}
	%>
<body id="bodyid" onload="loadMonth3()">
<!-- onload="call('get');" -->
<form name="func_as_pay_ele_form" id="func_as_pay_ele_form">
<div align="center">
<table cellspacing="0" cellpadding="0" border="0" class="border1" width="85%">
	<tr class="tdH">
		<th colspan="2">
		<div align="center"><strong>Updation Of Eligible Earnings and Deductions</strong></div>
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES   where OFFICE_STATUS_ID='CR' " 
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
		<td><input type="text" name="txtEmployeeid" id="txtEmployeeid" value=<%=emp %>
			maxlength="5" size="5" onkeypress="return numbersonly1(event)"
			onblur="met_new();" /> <img src="../../../../images/c-lovi.gif"
			width="20" height="20" alt="empList" onclick="servicepopupSR();" ></td>
	</tr>
	<tr>
		<!--  onchange=" doFunction('loadempedit','null');" -->
		<td>Employee Name</td>
		<td><input type="text" name="emp_name" id="emp_name" value=<%=empname %>
			readonly="readonly"></input> <input type="hidden" name="mon" id="mon" value=<%=empmonth %>
			readonly="readonly"></input></td>
	</tr>
	<tr>
		<td>Designation</td>
		<td><input type="text" name="desg" id="desg" value=<%=empdesign %> readonly="readonly"></input></td>
	</tr>
	<tr>
            <td>
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td>
             
              
                <input type="text" value=<%out.println(empyear); %> name="syear" id="syear" onblur="loadMonth3();" maxlength="4" size=5 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth" onchange="getBreakup();"  >
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>
          
          	<tr>
		<th colspan="2"><strong> BreakUp details</strong></th>
		
	</tr>
	<tr><td colspan="2"><table border="2" width="100%" align="center" style="border-collapse: collapse" >
	<tr><td width="20%" align="center">SLNO</td><td width="25%" align="center">Breakup Period</td><td width="25%" align="center">No Of Days</td><td width="30%" align="center">Already Pay Drawn</td></tr>
	<tbody id="brkid">
	
	</tbody>
	<tr><td colspan="3"></td><td width="30%" align="center"><input type="button" value="Click Here to Edit Breakup details" onclick="editperiod()"></input></td></tr>
	</table></td></tr>
	<tr>
		<th colspan="2"><strong> Pay Details</strong></th>
	</tr>
	
	
	<tr><td colspan="2">
	<table cellspacing="3" cellpadding="2" border="2" width="100%" align="center" style="border-collapse: collapse">

        
		
			  <tr id="newpays"> <td width="40%">Pay Revised</td>
			      <td width="60%"> 
			     
			      <input type="radio" name="revised" id="rev_yes"  onclick="clear_fix()" /> YES &nbsp;&nbsp;&nbsp;&nbsp;
			       <input type="radio" name="revised"  id="rev_no"  onclick="clear_fix()" checked="checked"/> NO
			       </td> 
			 </tr>
	
			
			  <tr> <td width="40%">Pay Commission</td>
			      <td width="60%"> 
			     
			      <input type="radio" name="new_comm" id="sixth" value="After" onclick="new_change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="new_comm"  id="fifth" value="Before" onclick="new_change()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<select name="new_payband" id="new_payband"  onchange="newload('grade')">
			<option value="" selected="true" >--Select Pay Band--</option>
			<%
			 try{
			  stat=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
			  rset=stat.executeQuery();
			  while(rset.next())
			  {
			out.println("<option value="+rset.getString("PAY_BAND_CODE")+">"+rset.getString("PAY_BAND_CODE")+":"+rset.getInt("START_BASIC")+"-"+rset.getInt("END_BASIC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			</select>
			 </td>
			</tr> 
			 <tr> 
			 <td>Grade Pay</td>
			<td> <select name="new_gpay"  id="new_gpay">
			<option value="" selected="true" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
			</tr> 
		
			  <tr> <td>Effective From</td>
			<td> <input  name="new_effdate" id="new_effdate" size="10" style="width: 129px" onkeypress="return calins(event,this);" > <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.func_as_pay_ele_form.new_effdate);" alt="Show Calendar"/>
			<input type="hidden" maxlength="6" name="new_payfix_id" id="new_payfix_id" value="" size="6"   >
			</td>
			</tr>
			  
			
		
   </table>
	
	</td></tr>

	<tr><td colspan="2" align="center">
	   <div id="tabs">
   			 <ul>
     		   <li><a href="#fragment-1"><strong>Earnings</strong></a></li>
     		   <li><a href="#fragment-2"><span><strong>Deduction</strong></span></a></li>
     		
   			 </ul>
    <div id="fragment-1">   
	<table width="100%" id="earn" align="center">
	
	
	</table>
	</div>
			 
		  
		
    <div id="fragment-2">
		<table width="100%" id="ded" align="center">

	</table>
	
		<table width="100%" id="" align="center">
		
		<tbody id="list">
		<tr class="tdH" id="row">
		<td align="center">Pay Element Id</td>
		<td align="center">Deduction Type</td>
		<td align="center">Installment Amount</td>
		<td align="center">current Installment No</td>
		<td align="center" colspan="2">Total No.of Installment</td>
		</tr>
<tr id="row_0"><td><select name="paylist_0" id="paylist_0" style="width:300px;margin:5px 0 5px 0;">
<option value="">--Select PayElement Id --</option>
</select></td>

<td><input type="radio" name="instype_0" id="one_0" onclick="inst_type('0','one')">One Time Recovery<input type="radio" name="instype_0" id="multi_0" checked="checked" onclick="inst_type('0','multi')">Installment</td>
<td><input type="text" name="inst_amt_0" id="inst_amt_0" size="15"></input></td>
<td><input type="text" name="inst_cur_0" id="inst_cur_0" size="4" onchange="checkinst('0')"></input></td>
<td><input type="text" name="inst_tot_0" id="inst_tot_0" size="4" onchange="checkinst('0')"></input></td>
<td><input type="button" name="another_0" id="another_0" value="Save" onclick="loadpayelement('0')"></input>
<input type="button" name="delete_0" id="delete_0" value="Delete" onclick="deleteElement('0')" style="display:none"/>
</td>
</tr>
</tbody>
	</table>
	</div></div>
	</td></tr>
	
	



	<tr class="tdH">
		<td colspan="2">
		<div align="center"><input type="button" name="add" id="add"
			value="SUBMIT" onclick="AddPayElement('Add')" style="display:none"/> <input type="button"
			name="validate" id="validate" value="VALIDATE"
			onclick="AddPayElement('validate')" /> <input type="button" name="clear"
			id="clear" value="CLEAR" onclick="javascript:location.reload(true)" /> <input type="button"
			name="CmdExit" value="EXIT" id="CmdExit" onclick="window.close()"
			align="middle" /></div>
		</td>
	</tr>
</table>



</div>
</form>
</body>

</html>