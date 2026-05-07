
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
<title>Updation of Employee DA Arrear Bill</title>



<script type="text/javascript"
	src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript" src="../script/hrm_pay_DA_Arrear_details_updation_new.js">  </script>


<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />
	
	   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
     <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
  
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
	int DA_RATE=0;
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
String user_id="twad"+empid;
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
		
		
		String sq="select max(DA_RATE_SLNO) as DA from HRM_PAY_DA_RATE_MST_7TH";
           ps=connection.prepareStatement(sq);
           rss=ps.executeQuery();
           if(rss.next())
           {
           DA_RATE=rss.getInt("DA");
           }
           
	} catch (SQLException e) {
		System.out.println(e);
	}
%>
<body onload="loadMonth();">
<!-- onload="call('get');" -->
<form name="func_as_pay_ele_form" id="func_as_pay_ele_form">

<table align="center" border="1" class="border1" width="85%">
	<tr class="tdH">
		<td  colspan="2">
		<div align="center"><strong>Updation of Employee DA Arrear Bill</strong></div>
		</td>
	</tr>
	<tr class="tdH">
		<td  colspan="2"><strong> Office Details</strong></td>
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
    <tr class="tdH">
	<td  colspan="2">Accounting Details</td>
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
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                           PreparedStatement ps1=connection.prepareStatement(getWing);
                            ps1.setInt(1,oid);
                           // ps1.setInt(2,empid);
                          //  ps1.setInt(3,oid);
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES WHERE OFFICE_STATUS_ID='CR' " 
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
<tr class="tdH">
		<td  colspan="2"><strong> Process Id Details</strong></td>
	</tr>
	 <tr>
          <td class="table">DA Rate Sl.No</td>
          <td class="table">
            <input type="text" name="da_slno" maxlength="3" 
                   id="da_slno"  size="4"  value="<%=DA_RATE %>" readonly="readonly"/>
             
                   
          </td>
          </tr>
          <tr class="table">
            <td align="left">DA Arrear Process Year &amp; Month
            </td>
            <td align="left">
              
                 <input type="text" name="eff_year" id="eff_year" value="<%=year %>" maxlength="4" size="5" onblur="loadMonth();"/>
                <select name="eff_month" id="eff_month" onchange="getPayProcess()">
           
                </select>
            </td>
          </tr>
           <tr  class="table">
	<td align="left" > Pay Bill Group</td> 
	<td align="left">
		<select id="pay_bill_group_id" name="pay_bill_group_id"   style="width:300px;margin:5px 0 5px 0" onchange="getPayProcess()">
              
                <%
              try
              {
              
               if(oid==5000)
                {
                 String sql="SELECT a.pay_bill_group_id, " 
									+"  pay_bill_group_desc " 
									+"FROM " 
									+"  (SELECT Pay_Bill_Group_Id, " 
									+"    Office_Id, " 
									+"    User_Id " 
									+"  FROM Hrm_Pay_User_Auth_Mst " 
									+"  WHERE User_Id=? " 
									+"  AND Office_Id=? " 
									+"  )a " 
									+"LEFT OUTER JOIN " 
									+"  (SELECT PAY_BILL_GROUP_ID, " 
									+"    PAY_BILL_GROUP_DESC " 
									+"  FROM HRM_PAY_BILL_GROUP_MST " 
									+"  WHERE OFFICE_ID       =? " 
									
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                         PreparedStatement   pss1=connection.prepareStatement(sql);
                            pss1.setString(1,user_id);
                            pss1.setInt(2,oid);
	                        pss1.setInt(3,oid);
	                       
	                       ResultSet rs1=pss1.executeQuery();
                         while(rs1.next())
                        {
                              System.out.println(" pay bill group "+rs1.getString("PAY_BILL_GROUP_DESC"));
                              out.println("<option value="+rs1.getString("PAY_BILL_GROUP_ID")+">"+rs1.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                
                }
                else{        
              
              
              
              
              
           Statement   st=connection.createStatement();
           String sql="SELECT OFFICE_ID,  PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST where office_id="+oid;
            ResultSet     rs=st.executeQuery(sql);
                 while(rs.next())
                 {
                   String pay_bill_group=rs.getString("PAY_BILL_GROUP_ID");
                    
                          
                         out.println("<option value='"+pay_bill_group+"'>"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");
                       
                  
                        
                 }
                 rs.close();
              }
              }
              catch(Exception e)
              {
                    System.out.println("Err2:"+e.getMessage());
              }              
            %>
              
              
            </select>  
                         
	</td>
</tr>
          <tr>
	<td >DA Pay Process Id</td> 
	<td><select size="1" name="process_id" id="process_id" tabindex="2" onchange="getBreakup()" style="width:200px">
                      
               
                     
                    </select></td>
</tr>
	<tr class="tdH">
		<td  colspan="2"><strong> Employee Details</strong></td>
	</tr>
	<tr>
		<td>Employee ID</td>
		<td><input type="text" name="txtEmployeeid" id="txtEmployeeid"
			maxlength="5" size="5" onkeypress="return numbersonly1(event)"
			onblur="met_new();" /> <img src="../../../../images/c-lovi.gif"
			width="20" height="20" alt="empList" onclick="servicepopupSR();"></td>
	</tr>
	<tr>
		<!--  onchange=" doFunction('loadempedit','null');" -->
		<td>Employee Name</td>
		<td><input type="text" name="emp_name" id="emp_name"
			readonly="readonly"></input>
			<input type="hidden" id="cps_no" value="0">
			</td>
	</tr>
	<tr> 
		<td>Designation</td>
		<td><input type="text" name="desg" id="desg" readonly="readonly"></input></td>
	</tr>
<tr class="tdH">
		<td  colspan="2"><strong> BreakUp details</strong></td>
		
	</tr>

	<tr class="tdH"><td colspan="2">
	<table width="100%"  align="center">
	<tr style="color:#5A0000"><td width="10%">DA Arrear Month</td>
	<td width="10%">Rep. Perd</td><td width="10%">Atten. Days</td><td width="10%">Basic</td><td width="10%">DA Due</td><td width="10%">DA Drawn </td><td width="10%">Diff. AMt </td><td width="10%">Net. AMt </td><td width="10%">Remarks </td><td width="10%">Action</td></tr>
	<tr style="color:#5A0000">
	<td ><input type="text" size="2" name="arr_year" id="arr_year" value="<%=year %>" style="color:#2E5CE6" readonly="readonly"><select name="arr_month" id="arr_month" style="width:60px;color:#2E5CE6" onchange="getDays()" style="color:#2E5CE6" ><option value="0">Month</option></select> </td>
	<td><input type="text" size="2" name="rep_perd" id="rep_perd" value="1" style="color:#2E5CE6" maxlength="1"></input>
	<select name="type" id="type" style="color:#2E5CE6">
	<option value="REG">REG</option>
	<option value="INC">INC Arrear</option>
	<option value="SLS">SLS</option>
	</select>
	</td>
	<td><input type="text" size="2" name="atten_days" id="atten_days" onblur="callc_amount()" style="color:#2E5CE6" ></input></td>
	<td><input type="text" size="4" name="basic" id="basic" onblur="callc_amount()" style="color:#2E5CE6"></input></td>
	<td><input type="text" size="4" name="da_due" id="da_due" onblur="callc_amount()" style="color:#2E5CE6"></input></td>
	<td><input type="text" size="4" name="da_drawn" id="da_drawn" onblur="callc_amount()" style="color:#2E5CE6"></input></td>
	<td><input type="text" size="4" name="diff_amt" id="diff_amt" readonly="readonly" style="color:green"></input></td>
	<td><input type="text" size="4" name="net_amt" id="net_amt" readonly="readonly" style="color:red"></input></td>
	<td><input type="text" size="10" name="remarks" id="remarks" style="color:#2E5CE6"></input></td>
	<td><input type="button" value="Update" size="4" name="cmdUp" id="cmdUp" onclick="loadGrid()" style="color:#2E5CE6"></input></td>
	</tr>
	<tbody id="earn">
	
	</tbody>
	
	<tbody id="pay">
	
	</tbody>
	<tr><td colspan="4" style="color:#610B0B">Summary Total :</td><td></td>
	<td><input type="text" size="6" name="drawn_tot" id="drawn_tot" style="color:green"  readonly="readonly"  /></td>
	<td></td>
	<td><input type="text" size="6" name="net_tot" id="net_tot" style="color:red" readonly="readonly" /></td>
	<td><input type="text" size="6" name="cps_tot" id="cps_tot" style="color:red" readonly="readonly" /></td>
	<td><input type="text" size="6" name="fin_tot" id="fin_tot" style="color:red" readonly="readonly" /></td>
	 </tr>
	</table>
	
	
	
	
	</td></tr>
	
	



	<tr class="tdH">
		<td colspan="2">
		<div align="center"><input type="button" name="add" id="add"
			value="Update Pay Details" onclick="saveFunction()" />  <input type="button" name="clear"
			id="clear" value="CLEAR" onclick="javascript:location.reload(true)" /> <input type="button"
			name="CmdExit" value="EXIT" id="CmdExit" onclick="window.close()"
			align="middle" /></div>
		</td>
	</tr>
</table>



</form>
</body>
</html>