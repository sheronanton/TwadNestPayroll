<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Monthly Deductions Updation</title>
  
   <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
	  <script type="text/javascript"
	src="../script/Hrm_Emp_deduction_Updation_Supplement.js"></script>

	  <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>

	<script type="text/javascript">
	function monthclear(){
	document.getElementById("rec_month").selectedIndex=0;
	}
	function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }
 
	</script>
  </head>
 <body id="bodyid" onload="hide_alldives();LoadingEvent();" class="table">
 <br></br>
  
  <form name="deduction" id="deduction"  >
      <%
       Connection con=null;
    ResultSet rs=null;
    Statement st=null;
    PreparedStatement ps=null;
    int Curr_Year=0;
  try{
   HttpSession session1=request.getSession(false);
	  if(session1==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
    Connection connection=null;
    ResultSet results=null;
    ResultSet results1=null;
    ResultSet results2=null;
  try
  {
        LoadDriver driver = new LoadDriver();
		con=driver.getConnection();

  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  //**************To Show the Impound Types************
 
 

    HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_off_id=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("CurrenloadDetailst month & Year: "+month + " "+year +con);
  
    try
    {
           
            ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
            ps.close();
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oname=results.getString("OFFICE_NAME");
                    oadd1=results.getString("OFFICE_ADDRESS1");
                    oadd2=results.getString("OFFICE_ADDRESS2");
                    ocity=results.getString("CITY_TOWN_NAME");
                    odist=results.getString("DISTRICT_NAME");
                    olevelname=results.getString("OFFICE_LEVEL_NAME");
                    olevelid=results.getString("OFFICE_LEVEL_ID");
            }  
            
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
        
        
             
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
 Curr_Year=calen.get(Calendar.YEAR);

%>
  
    
  
  
   
        <table  border="1"width="90%" align="center">
          <tr class="tdH">
            <td colspan="4">
              <div align="center">
                <strong>Monthly Deductions Updation For Supplement</strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="4" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="2" width="50%">
              <div align="left">Office ID</div>
            </td>
            <td colspan="2" width="50%">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office Name</div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          
          

            <tr class="tdH">
	<td colspan="4" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2">        Accounting Unit Code </td> 
	<td align="left" colspan="2"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  style="width:300px;margin:5px 0 5px 0;">
                   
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
                            //ps.setInt(1,oid);
                            //ps.setInt(2,empid);
                            ps.setInt(1,oid);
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
                          }
                      catch(Exception e)
                        {
                            System.out.println(e);
                        }
                      %>
                      </select> 
	<input type="hidden" name="formstat" value="Add"/>	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Accounting For Office Code</td> 
	<td align="left" colspan="2"><select size="1" name="cmbOffice_code" id="cmbOffice_code"  style="width:300px;margin:5px 0 5px 0">
                      
                 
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='CR' " 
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
                    
                
                %>
                    </select></td>
</tr>

<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Pay Process Year &amp; Month</div>
            </td>
            <td colspan="2">
             
              
                <input type="text"  name="pro_syear" id="pro_syear" value=<%=Curr_Year %> onchange="loadmonthss();" maxlength="4" size=5 onkeypress="return  numbersonly1(event,this)"/>&nbsp;&nbsp;&nbsp;
            <select id="pro_smonth" name="pro_smonth"  onchange="Cleargroups()" >
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>



          <tr class="tdH">
	<td colspan="4" >Employee  Details</td>
</tr>
<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td colspan="2">
             
              
                <input type="text"  name="syear" id="syear" value=<%=Curr_Year %> onchange="loadMonth();" maxlength="4" size=5 onkeypress="return  numbersonly1(event,this)"/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth"  onchange="Cleargroups()" >
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>
<tr  class="table">
	<td align="left" colspan="2"> Employee Id</td> 
	<td align="left" colspan="2">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5"  onblur="emp_check();" onkeypress="return  numbersonly1(event,this)"></input> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="check();"></img>                        
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Employee Name</td> 
	<td align="left" colspan="2">
		    <input type="text" name="emp_name" id="emp_name" readonly="readonly" size="30"></input>        
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Designation</td> 
	<td align="left" colspan="2"><input type="text" id="desg_name" name="desg_name" readonly="readonly" size="30"/></td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Pay Bill group Id</td> 
	<td align="left" colspan="2"><select size="0" name="pay_group_id" id="pay_group_id"  style="width:300px;margin:5px 0 5px 0"></select>
                      
                 
                    </td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Pay bill Process Id</td> 
	<td align="left" colspan="2"><select size="0" name="pay_process_id" id="pay_process_id"  style="width:300px;margin:5px 0 5px 0"></select>

                  </td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Pay Bill Sub group Id</td> 
	<td align="left" colspan="2">
	<select size="0" name="pay_subgroup_id" id="pay_subgroup_id"  style="width:300px;margin:5px 0 5px 0"></select>
</td>
</tr>




 
<tr  class="table">
	<td align="left" colspan="2">Deduction Element Sub Type</td> 
	<td align="left" colspan="2"><select size="1" name="deduc_sub_type" id="deduc_sub_type" onchange="getpayelement()" style="width:300px;margin:5px 0 5px 0">
	<option value="">---select Deduction Sub Type--</option>
  <%
  } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
  try{
  ps=con.prepareStatement("SELECT PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC FROM HRM_PAY_ELEMENT_SUB_TYPES_MST  WHERE PAY_ELEMENT_TYPE_ID='D'");
  rs=ps.executeQuery();
  while(rs.next()){
  System.out.println(rs.getString("PAY_ELEMENT_SUBTYPE_ID"));
                              out.println("<option value="+rs.getString("PAY_ELEMENT_SUBTYPE_ID")+">"+rs.getString("PAY_ELEMENT_SUBTYPE_DESC")+"</option>");                           
  }
  }
  catch(Exception e){
  System.out.println("Error :"+e);
  }
  finally
                {
                rs.close();
                ps.close();
                }  
   %>
                    </select></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Deduction Element</td> 
	<td align="left" colspan="2"><select size="1" name="deduc_ele" id="deduc_ele" onchange="checkgradepay_RentRecovery()" style="width:300px;margin:5px 0 5px 0">
	<option value="">---select Deduction Element--</option>
  
                    </select></td>
</tr>
<tbody id="mis">
<tr><td align="left" colspan="2">Caption</td> 
<td align="left" colspan="2"><input type="text" id="mis_caption" name="mis_caption" /><input type="hidden" id="flow_id"></input></td></tr>
<tr><td align="left" colspan="2">Short Description</td> 
<td align="left" colspan="2"><input type="text" id="mis_des" name="mis_des" /></td></tr>
</tbody>
<tr id="reinitalize"><td align="left" colspan="2">Re Initialized</td> 
<td align="left" colspan="2"><input type="radio" id="rein_yes" name="rein" onclick="Re_Initialized();"/>Yes <input type="radio" id="rein_no" name="rein" onclick="Re_Initialized();"  checked="checked"/>No</td></tr>
<tr id="recovery_type" ><td align="left" colspan="2">Deduction Type</td> 
<td align="left" colspan="2"><input type="radio" id="one_time" name="ded_type" onclick="ded_type_change();" checked="checked"/>One Time Recovery  <input type="radio" id="instal" name="ded_type" onclick="ded_type_change();"/>Installment</td></tr>




<tr id="inst_type"><td align="left" colspan="2">Installment Type</td> 
<td align="left" colspan="2"><input type="radio" id="multi" name="installment_type" onclick="installment_typechange()"/>Multiple Installment <input type="radio" id="Single" name="installment_type" onclick="installment_typechange()"  checked="checked"/>Single Installment</td></tr>
<tr id="sanamt" style="display:none"><td  colspan="2">Sanction Amount</td><td id="sanamt1" colspan="2"><input type="text" id="ins_san_amt" name="ins_san_amt" size="10%" onkeypress="return  numbersonly1(event,this)"  /></td></tr>
<tbody id="installment" align="center">

<tr><td class="tdH" colspan="4" align="left">Installment Details</td></tr>

<tr><td>Installment Amount</td><td>Total No.Of Installment</td><td colspan="2">Current Installment No</td></tr>
<tr>

<td><select id="ins_dur_month" name="ins_dur_month" onchange="cal_recovery_change()"><option value=0>--No Recovery--</option></select>
	
	<input type="text" id="ins_dur_txt" name="ins_dur_txt" size="10%" onkeypress="return numbersonly1(event,this)" onblur="cal_recovery_details()" style="display:none"></td>
	<td><input type="text" id="ins_tot_inst" name="ins_tot_inst" size="10%" onkeypress="return  numbersonly1(event,this)" readonly="readonly" onblur="cal_recovery_details()"/></td>
	<td colspan="2"><input type="text" id="ins_cur_inst" name="ins_cur_inst" size="10%" onkeypress="return numbersonly1(event,this)" readonly="readonly" onblur="cal_recovery_details()"/></td>
	</tr>
	
</tbody>
<tbody id="multiple_ins">

<tr>
<td colspan="4"><table width="100%" align="center" border="1">
<tr><td colspan="4" class="tdH">Multiple Installment</td></tr>
<tr>
	<td align="center" width="20%">S.no</td>
	<td align="center" width="25%">Installment Amount</td>
	<td align="center" width="25%">Installment Period</td>
	<td align="center" width="30%">Total Amount</td>   </tr>
	<tr>
	<td align="center">1</td>  

	<td align="center"  ><input type="text" id="mult_inst_amount1" name="mult_inst_amount1" size="10%" onkeypress="return  numbersonly1(event,this)"  onblur="cal_multipleinst()"/></td>  
	  
	
	<td align="center" ><input type="text" id="multi_inst_period1" name="multi_inst_period1" size="10%"  onkeypress="return filter_real(event,this,12,4)"  onblur="cal_multipleinst()"/></td>  
	<td align="center" ><input type="text" id="multi_tot1" name="multi_tot1" size="10%"  onkeypress="return filter_real(event,this,12,4)" readonly="readonly" /></td>
	
	</tr>
		<tr>
	<td align="center">2</td>  

	<td align="center"  ><input type="text" id="mult_inst_amount2" name="mult_inst_amount2" size="10%" onkeypress="return  numbersonly1(event,this)" onblur="cal_multipleinst()" /></td>  
	  
	
	<td align="center" ><input type="text" id="multi_inst_period2" name="multi_inst_period2" size="10%"  onkeypress="return filter_real(event,this,12,4)" onblur="cal_multipleinst()" /></td>  
	<td align="center" ><input type="text" id="multi_tot2" name="multi_tot2" size="10%"  onkeypress="return filter_real(event,this,12,4)" readonly="readonly" /></td>
	
	</tr>
		<tr>
		<td align="center" >Current Installment No</td>  
	<td align="center" ><input type="text" id="mult_curinst" name="mult_curinst" size="10%"  onkeypress="return filter_real(event,this,12,4)" onblur="cal_multipleinst()" /></td>
	
	<td align="center">Total No.of Installment </td>  

	<td align="center"  ><input type="text" id="mult_tot_inst" name="mult_tot_inst" size="10%" onkeypress="return  numbersonly1(event,this)" readonly="readonly" /></td>  
	  
	
	
	</tr>	
	<tr id="multimonth"> 
	

	
		<td align="left" width="50%" colspan="2"><font size="2"> Recovery Starting from year/month</font></td> 
	
	<td align="left" colspan="2">
	  
	
	<font size="2">year<input type="text" id="multi_year" name="multi_year" value=<%=Curr_Year%> size="3%"onkeypress="return  numbersonly1(event,this)" onblur="monthclear();"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Month<select id="multi_month" name="multi_month" onchange="cal_multipleinst()" ><option value="0">--Select Month--</option>
		<option value="1">January</option>
		<option value="2">February</option>
			<option value="3">March</option>
				<option value="4">April</option>
					<option value="5">May</option>
						<option value="6">June</option>
							<option value="7">July</option>
								<option value="8">August</option>
									<option value="9">September</option>
										<option value="10">October</option>
											<option value="11">November</option>
												<option value="12">December</option></select></font></td>
	   
	</tr>
	
	</table></td></tr>
</tbody>

<tbody id="pli" align="center">
<tr class="tdH">
	<td  colspan="4" align="left">PLI </td>
</tr>
<tr>
<td  align="left" colspan="2">Account</td>
<td  align="left" colspan="2"><input type="text" id="pli_acc_no" name="pli_acc_no" /></td>
</tr>
<tr>
<td align="left" colspan="2">Branch</td>
<td align="left" colspan="2"><input type="text" id="pli_branch" name="pli_branch" /></td>
</tr>

</tbody>







<tbody id="lic">
<tr class="tdH">
	<td  colspan="4" align="left">LIC Recovery </td>
</tr>

<tr><td width="45%" align="left" colspan="2">Policy No</td><td width="45%" align="left" colspan="2"><input type="text" id="lic_policy" name="lic_policy"  /></td></tr>
<tr><td width="45%" align="left" colspan="2">Branch</td><td width="45%" align="left" colspan="2"><input type="text" id="lic_branch" name="lic_branch"  /></td></tr>
</tbody>
<tbody id="onetime" align="center">
<tr><td width="45%" align="left" colspan="2">Amount TO BE  Recovered</td><td width="45%" align="left" colspan="2"><input type="text" id="other_amt_rec" name="other_amt_rec"onkeypress="return filter_real(event,this,12,4)" onblur="" /></td></tr>
</tbody>

<tbody id="arrear" align="center">

<tr  class="table">


	<td align="left" width="50%" colspan="2"><font size="2">Arrear Subscription Amount</font></td> 

 
<td align="left" width="50%" colspan="2"><input type="text" id="arrear_sub_amt" name="arrear_sub_amt" size="" onkeypress="return filter_real(event,this,12,4)" />
	
	</td>


	
</tr>
	<tr>
	

	
		<td align="left" width="50%" colspan="2"><font size="2"> Relating year/month</font></td> 
	
	<td align="left" colspan="2">
	  
	
	<font size="2">year<input type="text" id="rel_year" name="rel_year" size="3%" value=<%=Curr_Year %>  onkeypress="return  numbersonly1(event,this)" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Month<select id="rel_month" name="rel_month" ><option value="">--Select Month--</option>
		<option value="1">January</option>
		<option value="2">February</option>
			<option value="3">March</option>
				<option value="4">April</option>
					<option value="5">May</option>
						<option value="6">June</option>
							<option value="7">July</option>
								<option value="8">August</option>
									<option value="9">September</option>
										<option value="10">October</option>
											<option value="11">November</option>
												<option value="12">December</option></select></font></td>
	   
	</tr>
	</tbody>

 	<tr id="recovery_effect"> 
	

	
		<td align="left" width="50%" colspan="2"><font size="2"> Recovery Starting from year/month</font></td> 
	
	<td align="left" colspan="2">
	  
	
	<font size="2">year<input type="text" id="rec_year" name="rec_year" size="3%" value=<%=Curr_Year %> onkeypress="return  numbersonly1(event,this)" onblur="monthclear();"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Month<select id="rec_month" name="rec_month" onchange="cur_inst2('ins_dur_txt','ins_tot_amt','ins_cur_inst','ins_loan_amt','ins_bal_rec','ins_pre_month');" ><option value="0">--Select Month--</option>
		<option value="1">January</option>
		<option value="2">February</option>
			<option value="3">March</option>
				<option value="4">April</option>
					<option value="5">May</option>
						<option value="6">June</option>
							<option value="7">July</option>
								<option value="8">August</option>
									<option value="9">September</option>
										<option value="10">October</option>
											<option value="11">November</option>
												<option value="12">December</option></select></font></td>
	   
	</tr>
	
	<tbody id="instal_details">
	<tr><td class="tdH" colspan="4" align="left">Recovery Details</td></tr>
<tr  class="table">
	<td align="left" width="12%">Loan Advance Amount</td> 
	 
	<td align="left" width="12%"><input type="text" id="ins_loan_amt" name="ins_loan_amt" size="10%" onkeypress="return filter_real(event,this,12,4)" readonly="readonly"/></td> 

	<td align="left" width="12%">Amount Recovered to end of Previous month </td> 
	<td align="left" width="12%"><input type="text" id="ins_pre_month" name="ins_pre_month" size="10%" onkeypress="return filter_real(event,this,12,4)" readonly="readonly"/></td> 	 
	
	</tr>
	<tr>
	<td align="left" width="12%">Amount Recovered upto the end of Current month</td>  
	  
	<td align="left" width="12%"><input type="text" id="ins_tot_amt" name="ins_tot_amt" size="10%" onkeypress="return filter_real(event,this,12,4)" readonly="readonly"/></td> 
	
	<td align="left" width="12%">Balance to be Recoverd</td>  
	<td align="left" width="12%"><input type="text" id="ins_bal_rec" name="ins_bal_rec" size="10%" onkeypress="return filter_real(event,this,12,4)" readonly="readonly"/></td>  
	  
	</tr>
	
		<tr>
	<td align="left">Balance Installment No1</td>  
	<td align="left" ><input type="text" id="bal_instno1" name="bal_instno1" size="10%" onkeypress="return  numbersonly1(event,this)" readonly="readonly" /></td>  
	  
		<td align="left"  >Balance Installment Amount1</td> 
	<td align="left" ><input type="text" id="bal_amt1" name="bal_amt1" size="10%"  onkeypress="return filter_real(event,this,12,4)" readonly="readonly" /></td>  
	
	</tr>
			<tr>
	<td align="left"  >Balance Installment No2</td>  
	<td align="left"  ><input type="text" id="bal_instno2" name="bal_instno2" size="10%" onkeypress="return  numbersonly1(event,this)" readonly="readonly"/></td>  
	  
		<td align="left" >Balance Installment Amount2</td> 
	<td align="left"  ><input type="text" id="bal_amt2" name="bal_amt2" size="10%"  onkeypress="return filter_real(event,this,12,4)" readonly="readonly" /></td>  
	
	</tr>
	
	
	</tbody>
 <tr  class="table" >
	<td align="left"  colspan="2"> Remarks</td> 
	<td align="left"  colspan="2">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
   <tr class="tdH"><td align="center" colspan="4"><input type="button" name="CmdAdd"
			value="Add" id="CmdAdd" onclick="checkconstraint('add')"/>
			<input type="button" name="CmdUpdate"
			value="Update" id="CmdUpdate" disabled="disabled" onclick="checkconstraint('update')"/>
			
			<input type="button" name="CmdDelete"
			value="Delete" id="CmdDelete" disabled="disabled" onclick="checkconstraint('delete')"/>
			<input type="button" name="CmdValidate" style="display:none"
			value="Validate" id="CmdValidate" disabled="disabled" onclick="checkconstraint('validate')"/>
			 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="javascript:location.reload(true)"/> <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
		
</td>
</tr>
</table>




</form>
          
       




      
       </body>
       </html>   
