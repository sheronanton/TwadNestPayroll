<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<%@ page import ="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>SLS UPDATION</title>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
   <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
	<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<link rel="stylesheet" href="../../../../jquerycalendar/demos.css">
 	<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
	<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
	
	      <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
  <script src="../script/com_payroll_script.js"></script>
  <script src="../script/hrm_pay_emp_SLS_Updation.js"></script>
  
 <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
<script>
	$(function() {
		$( "#sur_sanc_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
		});
	});
	$(function() {
		$( "#applied_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
		});
	});
	$(function() {
		$( "#sls_proc_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
		});
	});
	</script>
<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : evt.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		
          return false;
	}
}

 
 
</script>
<script type="text/javascript">

</script>

</head>
<body>
<%
 int  oid=0;
 String oname="";
 String off_date="";
   int acc_off_id=0;
 int year=0;
 int no_days=15;
 
 Calendar now = Calendar.getInstance();
 
 year=now.get(Calendar.YEAR);




       ResultSet rs=null;    
	    Connection con=null;
	    PreparedStatement ps=null;
	    ResultSet results=null;
	  try
	  {
	            LoadDriver driver = new LoadDriver();
		con = driver.getConnection();   
	  }
	  catch(Exception e)
	  {
	    System.out.println("Exception in connection...."+e);
	  }
	  HttpSession session1=request.getSession(false);
	  UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	    String user_id="twad"+empid;
	    try
	    {
	           
	            ps=con.prepareStatement("SELECT " +
	   "  * " +
	   "FROM " +
	   "  ( " +
	   "    SELECT " +
	   "      OFFICE_ID " +
	   "    FROM " +
	   "      HRM_EMP_CURRENT_POSTING " +
	   "    WHERE " +
	   "      EMPLOYEE_ID=? " +
	   "  ) " +
	   "  aa " +
	   "LEFT OUTER JOIN " +
	   "  ( " +
	   "    SELECT " +
	   "      OFFICE_ID, " +
	   "      TO_CHAR(DATE_OF_IMPLEMENT,'dd/mm/yyyy') AS DATE_OF_IMPLEMENT, " +
	   "      UPDATED_BY_USER_ID, " +
	   "      UPDATED_DATE, " +
	   "      PROCESS_FLOW_ID " +
	   "    FROM " +
	   "      HRM_LEAVE_ORGN_CFG " +
	   "    WHERE " +
	   "      process_flow_id='FR' " +
	   "  ) " +
	   "  bb " +
	   "ON " +
	   "  aa.OFFICE_ID=bb.OFFICE_ID"

	    );
	            ps.setInt(1,empid);
	            results=ps.executeQuery();
	                 if(results.next()) 
	                 {
	                    oid=results.getInt("OFFICE_ID");
	                     off_date=results.getString("DATE_OF_IMPLEMENT");
	                 }
	            results.close();
	            ps.close();
	            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
	            results=ps.executeQuery();
	                 if(results.next()) 
	                 {
	                    oname=results.getString("OFFICE_NAME");
	                 }  
	        }
	        catch(SQLException e)
	    {
	        System.out.println(e);
	    }
 
 %>
 
 <form name="sls_details_updation" id="sls_details_updation" action="../../../../hrm_pay_emp_SLS_Office_note" method="post"> 
  <table cellspacing="2" cellpadding="2" width="90%" align="center" border="1" style="border-collapse: collapse">
  <tr><th colspan="2" class="tdH" align="center">SLS - Office Note and Draft Proceeding</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr >
            <td class="table">Office Id </td>
            <td >
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6"  readonly="readonly"/>
           <input type="hidden" name="cmd" id="cmd" maxlength="6" value="O" size="6" />
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" value="<%=oname%>"  readonly="readonly" style="width: 336px"/>
            <input type="hidden" name ="of_date" id="of_date" value="<%=off_date%>"/>
             </td>
          </tr>
          
          
                  <tr class="tdH" >
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" >        Accounting Unit Code </td> 
	<td align="left"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                           // ps.setInt(2,empid);
                           // ps.setInt(3,oid);
                            rs=ps.executeQuery();
                          
                              if(rs.next())
                              {
                              unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                              out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+">"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+unitid1);
                              System.out.println(".."+rs.getString("ACCOUNTING_UNIT_NAME"));
                              System.out.println(".."+rs.getInt("OFFICE_WING_SINO"));
                              }
                          System.out.println(oid+" "+oname);
                          ps.close();
                          rs.close();
                          }
                              else
                              {
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                rs=ps.executeQuery();
                                 if(rs.next())
                                 unitid1=0;
                                    unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs.close();
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
                                ps.setInt(1,unitid1);
                                rs=ps.executeQuery();
                                  if(rs.next())
                                  {
                                  System.out.println(rs.getInt("ACCOUNTING_UNIT_ID"));
                                  unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                  unitname1=rs.getString("ACCOUNTING_UNIT_NAME");
                                  //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                                  out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+" >"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                                  }
                                  
                                  ps.close();
                                  rs.close();
                                  }
                      
                      %>
                      </select> 
		</td>
</tr>
<tr  class="table">
	<td align="left" >Accounting For Office Code</td> 
	<td align="left" ><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                        acc_off_id=oid;
                    }
                    else
                    { ps=con.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
+"  OFFICE_NAME " 
+"FROM " 
+"  (SELECT ACCOUNTING_UNIT_ID, " 
+"    ACCOUNTING_FOR_OFFICE_ID " 
+"  FROM FAS_MST_ACCT_UNIT_OFFICES " 
+"  WHERE ACCOUNTING_UNIT_ID=? " 
+"  ) ACC " 
+"JOIN " 
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='CR'" 
+"  ) OFF " 
+"ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID"
);
                        ps.setInt(1,unitid1);
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(rs.next())
                            {
                              out.println("<option value="+rs.getString("ACCOUNTING_FOR_OFFICE_ID")+">"+rs.getString("OFFICE_NAME")+"</option>");                           
                               acc_off_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID")  ;
                                 System.out.println("acc_off_id : "+acc_off_id);      
                           
                            }
}
                    }    catch(Exception e)
                        {
                            System.out.println(e);
                        }
                
                %>
                    </select></td>
</tr>
<tr class="table">
          <td> <div align="left">
          Pay Bill Group ID <font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <select name="pay_bill_Group_id" id="pay_bill_Group_id" onchange="clear_data()">
                 
                    <%
                    try{
                    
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
									+ "  WHERE OFFICE_ID       =? " 
									+"  AND ACCOUNTING_UNIT_ID=? " 
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                            PreparedStatement ps1=con.prepareStatement(sql);
                            ps1.setString(1,user_id);
                            ps1.setInt(2,oid);
	                        ps1.setInt(3,oid);
	                        ps1.setInt(4,unitid1);
	                        ResultSet rss1=ps1.executeQuery();
                         while(rss1.next())
                        {
                            
                              out.println("<option value="+rss1.getString("PAY_BILL_GROUP_ID")+">"+rss1.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                    }
                    else
                    {                   
                    
                 PreparedStatement  ps1=con.prepareStatement("SELECT PAY_BILL_GROUP_ID, " +
						"  PAY_BILL_GROUP_DESC " +
						"FROM HRM_PAY_BILL_GROUP_MST " +
						"WHERE OFFICE_ID        =? " +
						"AND ACCOUNTING_UNIT_ID =? " +
						"AND process_flow_id    ='FR'" );
                        ps1.setInt(1,oid);
                        ps1.setInt(2,unitid1);
                      
                     //ResultSet   rs1=ps1.executeQuery();
                  ResultSet rss1=ps1.executeQuery();
                 while(rss1.next())
                 {
                %>
                  <option value="<%=rss1.getString("PAY_BILL_GROUP_ID") %>"><%=rss1.getString("PAY_BILL_GROUP_DESC") %></option>
                 <%
                 }
                 
                 rss1.close();
                 ps1.close();
                    }
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    
                   
    %>
                    </select> </div>
          </td>
          </tr>
<tr><td colspan="2">
           <div id="tabs" align="center">
    <ul>
        <li><a href="#fragment-1"><span><strong>SLS Sanction Details </strong></span></a></li>
        <li><a href="#fragment-2"><span><strong>Employee SLS Details</strong></span></a></li>
        
    </ul>
      <div id="fragment-1">
      <table border="1" width="100%" align="center" >
      <tr class="table" ><td width="40%" >SLS Sanction Order Id </td><td width="60%" ><select  id="sls_id" name="sls_id" onchange="getDetails()" style="width:400px" ><option>--Select Sanction Order Id --</option>
      <%
      try
      {
      String sql="SELECT SLS_SANCTION_ID, " +
"  SAN_PROCEEDINGS_NO " +
"  || ' / ' " +
"  || SAN_PROCEEDINGS_DATE as PROC_NO " +
"FROM HRM_PAY_SLS_SAN_MST_NEW " +
"WHERE ACCOUNTING_OFFICE_ID="+oid+" " +
"AND PROCESS_FLOW_ID      <> 'FR' " +
"ORDER BY SLS_SANCTION_ID desc " ;
System.out.println(sql);
ps=con.prepareStatement(sql);
ResultSet rss1=ps.executeQuery();
                 while(rss1.next())
                 {
                %>
                  <option value="<%=rss1.getInt("SLS_SANCTION_ID") %>"><%=rss1.getInt("SLS_SANCTION_ID")+ " - "  + rss1.getString("PROC_NO")%></option>
                 <%
                 }
                 
                 rss1.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    System.out.println("ERROR IN GETTING SLS ID : "+ e);
                    }

       %>
      
      </select>   </td></tr>
      <tr class="table" ><td>Sanction Proceeding No </td><td width="60%" ><input type="text" id="sls_proc_no" name="sls_proc_no" size="30" maxlength="100" ></input></td></tr>
      <tr class="table" ><td>Sanction Proceeding Date</td><td width="60%" ><input type="text" id="sls_proc_date" name="sls_proc_date" onkeypress="return dateseparator(event,this)" onblur="check_dateformat(this)"></input>  ( <font color="red"> DD/MM/YYYY </font> )   </td></tr>
      <tr class="table" ><td>Proceeding Officer name</td><td width="60%" >Prefix<input type="text" id="proc_officer_pre" name="proc_officer_pre" size="5"  maxlength="100" />&nbsp;&nbsp;Name<input type="text" id="proc_officer_name" name="proc_officer_name" size="30"  maxlength="100" />&nbsp;&nbsp;Suffix<input type="text" id="proc_officer_suf" name="proc_officer_suf"  size="5"  maxlength="100"   ></input></td></tr>
      <tr class="table" ><td>Proceeding Officer Designation </td><td width="60%" ><input type="text" id="proc_officer_desig" name="proc_officer_desig"  size="30"  maxlength="100"  ></input></td></tr>
      <tr class="table" ><td>Place</td><td width="60%" ><textarea rows="3" cols="40" id="place" name="place"   onkeypress="return TextCount(this,400);"></textarea> </td></tr>
      <tr class="table" ><td>Subject</td><td width="60%" ><textarea rows="3" cols="40" id="subject" name="subject"   onkeypress="return TextCount(this,400);"></textarea> </td></tr>
      <tr class="table" ><td>Reference</td><td width="60%" ><textarea rows="3" cols="40" id="reference" name="reference"  onkeypress="return TextCount(this,400);" ></textarea> </td></tr>
      <tr class="table" ><td>Copy TO </td><td width="60%" ><textarea rows="3" cols="40" id="copy_to" name="copy_to"  onkeypress="return TextCount(this,400);" ></textarea> </td></tr>
      <tr class="table" ><td>Drawing Officer </td><td width="60%" ><input type="text" id="drawing_officer" name="drawing_officer"  size="30"  maxlength="100"  ></input></td></tr>
      <tr class="table" ><td>Treasury Office </td><td width="60%" ><input type="text" id="treasury_office" name="treasury_office"  size="30"  maxlength="100"  ></input></td></tr>
      <tr class="table" ><td>Forward by Authority Name </td><td width="60%" ><input type="text" id="fwd_auth_name" name="fwd_auth_name"  size="30" maxlength="100"   ></input></td></tr>
      <tr class="table" ><td>Forward by Authority Designation </td><td width="60%" ><input type="text" id="fwd_auth_desig" name="fwd_auth_desig"  size="30"   maxlength="100" ></input></td></tr>
      <tr class="table" ><td>Remarks </td><td width="60%" ><textarea rows="3" cols="40" id="remarks" name="remarks"  onkeypress="return TextCount(this,200);"></textarea> </td></tr>
      </table>
      
      </div>
     <div id="fragment-2">
      <table border="1" width="100%" align="center" style="display:none">
      <tr><td colspan="2" class="tdH" height="30" >Employee Details</td></tr>
      <tr class="table"><td width="40%">Employee Id</td><td width="50%"><input type="text" id="emp_id" name="emp_id" onkeypress="return numbersonly1(event,this)" maxlength="5" onblur="getEmployee()" /> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"/> </td></tr>
      <tr class="table"><td>Employee Name</td><td width="50%"><input type="text" id="emp_name" name="emp_name" readonly="readonly" /></td></tr>
      <tr class="table"><td>Employee Designation</td><td width="50%"><input type="text" id="emp_designation" name="emp_designation" readonly="readonly" /></td></tr>
      <tr class="table"><td>Last EL Surrender availed Date</td><td width="50%"><input type="text" id="last_avail_date" name="last_avail_date" readonly="readonly" />   </td></tr>
      <tr class="table"><td>Applied Date</td><td width="50%"><input type="text" id="applied_date" name="applied_date" onkeypress="return dateseparator(event,this)" onblur="check_dateformat(this)" /> ( <font color="red"> DD/MM/YYYY </font> )   </td></tr>
      <tr class="table"><td>Surrender Date</td><td width="50%"><input type="text" id="sur_sanc_date" name="sur_sanc_date" onkeypress="return dateseparator(event,this)" onchange="GetBasicPayDetails();" /> ( <font color="red"> DD/MM/YYYY </font> )   </td></tr>
      <tr class="table"><td>No.of Days Encashment</td><td width="50%"><input type="text" id="no_of_days_sls" name="no_of_days_sls" value="15" onkeypress="return numbersonly1(event,this)" maxlength="2" /></td></tr>
      <tr><td colspan="2" class="tdH" height="30" >SLS Pay Details</td></tr>
      <tr class="table"><td>Pay Band</td><td width="50%"><select id="payband" name="payband" style="width:170px;"></select> </td></tr>
      <tr class="table"><td>Grad Pay</td><td width="50%"><select id="gradpay" name="gradpay" style="width:70px;"></select> </td></tr>
       <tr class="table"><td colspan="2">
       <table width="100%" border="1" align="center" >
       <tr class="tdH">
       <td width="12%" align="center">Pay Details</td>
       <td width="11%" align="center">Basic Pay</td>
       <td width="11%" align="center">DA</td>
       <td width="11%" align="center">HRA</td>
       <td width="11%" align="center">CCA</td>
       <td width="11%" align="center">HILL. Allw</td>
       <td width="12%" align="center">Total Per Month</td>
       <td width="11%" align="center">No.of Days</td>
       <td width="11%" align="center">Total</td>
       </tr>
       <tr>
       <td  align="center"><font color="#800080"> Full Pay</font></td>
       <td  align="center"><input type="text"  id="basic_full" name="basic_full" size="10" onblur="sumallvalues()" onkeypress="return numbersonly1(event,this)" maxlength="5"></input></td>
       <td  align="center"><input type="text"  id="da_full" name="da_full" size="10" onblur="sumallvalues()" onkeypress="return numbersonly1(event,this)" maxlength="5"></input></td>
       <td  align="center"><input type="text"  id="hra_full" name="hra_full" size="10"  onblur="sumallvalues()" onkeypress="return numbersonly1(event,this)" maxlength="4"></input></td>
       <td  align="center"><input type="text"  id="cca_full" name="cca_full" size="10"  onblur="sumallvalues()" onkeypress="return numbersonly1(event,this)" maxlength="4"></input></td>
       <td  align="center"><input type="text"  id="hill_full" name="hill_full" size="10"  onblur="sumallvalues()" onkeypress="return numbersonly1(event,this)" maxlength="4"></input></td>
       
       <td  align="center"><input type="text" readonly="readonly" id="total_per_full" name="total_per_full" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="no_days_full" name="no_days_full" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="total_full" name="total_full" size="10" ></input></td>
       </tr>
       <tr>
       <td  align="center"><font color="#800080"> SLS Pay (50%)</font></td>
       <td  align="center"><input type="text" readonly="readonly" id="basic_half" name="basic_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="da_half" name="da_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="hra_half" name="hra_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="cca_half" name="cca_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="hill_half" name="hill_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="total_per_half" name="total_per_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="no_days_half" name="no_days_half" size="10" ></input></td>
       <td  align="center"><input type="text" readonly="readonly" id="total_half" name="total_half" size="10" ></input></td>
       </tr>
       <tr>
       <td align="center" colspan="8"><font color="#800080"> Total Amount of SLS Sanctioned</font></td>
       <td align="center"><input type="text" readonly="readonly" id="sanc_total" name="sanc_total" size="10" ></input></td>
       </tr>
       
       <tr class="tdH" height="30" >
       <td align="center" colspan="9">
       <input type="button" id="ADD" value="ADD" onclick="add('0')" />
       <input type="button" id="Update" value="Update" disabled="disabled"  onclick="add('1')"/>
       <input type="button" id="Delete" value="Delete" disabled="disabled"  onclick="delvalues()" />       
       </td>

       </tr>
       </table>
       </td></tr>
      </table>
      <table width="100%" border="1" align="center">    
      <tr height="30" class="tdH">
      <td width="10%" align="center">Details</td>
      <td width="10%" align="center">Employee Id</td>
      <td width="20%" align="center">Employee Name</td>
      <td width="20%" align="center">Designation</td>
      <td width="10%" align="center">Surrender Date</td>
      <td width="10%" align="center">No.of Days Sanctioned</td>
      <td width="10%" align="center">Total SLS Sanctioned</td>
      <td width="10%" align="center">More Details</td>
       </tr>
       <tbody id="grid">
       
       </tbody>
      </table>
      </div> 
    
    
    </div>
    </td>
    </tr>
    <tr class="tdH"><td colspan="2" align="center">
    <input type="submit" value="Generate Office Note " id="submit2" disabled="disabled" onclick="callSer('O')"/>
    <input type="submit" value="Generate Draft Proceeding" id="submit" disabled="disabled" onclick="callSer('D')" />
    <input type="button" value="Clear" id="clear" onclick="location.reload(true)" />
    <input type="button" value="Exit" id="close" onclick="self.close()" />
    </td></tr>
    </table>
    </form>
</body>
</html>