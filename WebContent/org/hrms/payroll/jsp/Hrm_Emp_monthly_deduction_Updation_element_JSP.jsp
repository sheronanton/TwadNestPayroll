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
	src="../script/Hrm_Emp_monthly_deduction_Updation_element_JS.js"></script>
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
 <body id="bodyid" onload="LoadingEvent();" >
 <br></br>
  
  <form name="double_wages" id="double_wages"  >
      <%
       Connection con=null;
    ResultSet rs=null;
    Statement st=null;
    PreparedStatement ps=null;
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
 
 
    //-- OFFICE DETAILS -->
     
    ArrayList unitid=new ArrayList();
    ArrayList unitname=new ArrayList();
    ArrayList fin_year_lst=new ArrayList();
    //fin_year_lst=r.getSlipYear_temp();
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
int Curr_Year=calen.get(Calendar.YEAR);
ArrayList records=new ArrayList();
Integer no_of_fields=0;
%>
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Monthly Deductions Updation </strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="5" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office ID</div>
            </td>
            <td colspan="3">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" disabled="disabled" ="disabled"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office Name</div>
            </td>
            <td colspan="3">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" disabled="disabled" ="disabled="disabled" />
              </div>
            </td>
          </tr>
        
          
          

            <tr class="tdH">
	<td colspan="5" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2">        Accounting Unit Code </td> 
	<td align="left" colspan="3"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=? and OFFICE_WING_SINO=(select OFFICE_WING_SINO from hrm_emp_current_wing where employee_id=? and office_id=?)";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                            ps.setInt(2,empid);
                            ps.setInt(3,oid);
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
	<td align="left" colspan="3"><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " 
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

            <tr class="tdH">
	<td colspan="5" >Element Details</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Deduction Element Sub Type</td> 
	<td align="left" colspan="3"><select size="1" name="deduc_sub_type" id="deduc_sub_type" onchange="getpayelement()" >
	<option value="">---select Deduction Sub Type--</option>
  <%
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
	<td align="left" colspan="3"><select size="1" name="deduc_ele" id="deduc_ele" onchange="element_change()" >
	<option value="">---select Deduction Element--</option>
  
                    </select></td>
</tr>

<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td colspan="3">
             
              
                <input type="text"  name="syear" id="syear" onchange="loadMonth();" maxlength="4" size=5 onkeypress="return  numbersonly1(event,this)"/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth"  onchange="Cleargroups();" >
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>
          <tr class="tdH">
	<td colspan="5" >Employee  Details</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2"> Employee Id</td> 
	<td align="left" colspan="3">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5"  onblur="emp_check();" onkeypress="return  numbersonly1(event,this)"></input> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="check();"></img>                        
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Employee Name</td> 
	<td align="left" colspan="3">
		    <input type="text" name="emp_name" id="emp_name" disabled="disabled" ></input>        
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Designation</td> 
	<td align="left" colspan="3"><input type="text" id="desg_name" name="desg_name" disabled="disabled"  /></td>
</tr>
           <tr class="tdH">
	<td colspan="5" ></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Pay Bill group Id</td> 
	<td align="left" colspan="3"><select size="1" name="pay_group_id" id="pay_group_id" onchange="" disabled="disabled">
                      <option value="">---select Paybill Group Id--</option>
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               ps.close();
               rs.close();
                  System.out.println(acc_off_id);
                     System.out.println(unitid1);
                        ps=con.prepareStatement("select PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC from HRM_PAY_BILL_GROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=?");
                        ps.setInt(1,acc_off_id);
                        ps.setInt(2,unitid1);
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        System.out.println("Query Executed");
                            // used to load the bank details for the first office of combo box
                        while(rs.next())
                        {
                            System.out.println(rs.getString("PAY_BILL_GROUP_ID"));
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                   } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                
                
                %>
                    </select></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Pay bill Process Id</td> 
	<td align="left" colspan="3"><select size="1" name="pay_process_id" id="pay_process_id" >
	<option value="">---select Paybill Process Id--</option>
  
                    </select></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Pay Bill Sub group Id</td> 
	<td align="left" colspan="3"><select size="1" name="pay_subgroup_id" id="pay_subgroup_id"  onchange="" disabled="disabled">
	<option value="">---select Paybill Sub Group Id--</option>
  
                    </select></td>
</tr>




 

<tbody id="mis">
<tr><td align="left" colspan="2">Caption</td> 
<td align="left" colspan="3"><input type="text" id="mis_caption" name="mis_caption" /><input type="hidden" id="flow_id"></input></td></tr>
<tr><td align="left" colspan="2">Short Description</td> 
<td align="left" colspan="3"><input type="text" id="mis_des" name="mis_des" /></td></tr>
</tbody>
<tr id="ins_check"><td align="left" colspan="2">Deduction Type</td> 
<td align="left" colspan="3"><input type="radio" id="one_time" name="ded_type" onclick="ded_type_change();" checked="checked"/>One Time Recovery  <input type="radio" id="instal" name="ded_type" onclick="ded_type_change();"/>Instalment</td></tr>
<tr id="gpf_mod"><td align="left" colspan="2">Re Initialized</td> 
<td align="left" colspan="3"><input type="radio" id="rein_yes" name="rein" onclick="re_initial();"/>Yes <input type="radio" id="rein_no" name="rein" onclick="re_initial();"  checked="checked"/>No</td></tr>
</table>


<table border="1" width="90%" align="center" id="hand_group">
<tbody id="installment" align="center">
<tr  class="table">
	<td align="center" width="12%">Loan Advance Amount</td> 
	<td align="center" width="12%" >Total No.Of Instalment</td> 
	<td align="center" width="15%">Amount Recovered to end of Previous month</td> 
	<td align="center" width="15%">Amount TO BE  Recovered  During the month</td>
	<td align="center" width="12%">Amount Recovered upto the end of Current month</td> 
	<td align="center" width="12%">Balance to be Recoverd</td> 	 
	<td align="center" width="12%">Current Instalment No.</td>
	</tr>
	<tr>
	<td align="center" width="12%"><input type="text" id="ins_loan_amt" name="ins_loan_amt" size="10%" onkeypress="return filter_real(event,this,12,4)"  /></td>  
	<td align="center" width="12%"><input type="text" id="ins_tot_inst" name="ins_tot_inst" size="10%" onkeypress="return  numbersonly1(event,this)"  /></td>  
	<td align="center" width="12%"><input type="text" id="ins_pre_month" name="ins_pre_month" size="10%" onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="12%"><select id="ins_dur_month" name="ins_dur_month" onchange="cur_inst('ins_dur_month','ins_tot_amt','ins_cur_inst','ins_pre_month','ins_bal_rec','ins_loan_amt','ins_tot_inst');"><option value=0>--No Recovery--</option></select>
	
	<input type="text" id="ins_dur_txt" name="ins_dur_txt" size="10%" onkeypress="return filter_real(event,this,12,4)" onblur="calculate_intamt('ins_dur_txt','ins_tot_amt','ins_cur_inst','ins_loan_amt','ins_bal_rec','ins_pre_month','ins_tot_inst')"/></td>  
	<td align="center" width="12%"><input type="text" id="ins_tot_amt" name="ins_tot_amt" size="10%"  onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="12%"><input type="text" id="ins_bal_rec" name="ins_bal_rec" size="10%" onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="12%"><input type="text" id="ins_cur_inst" name="ins_cur_inst" size="10%" onkeypress="return  numbersonly1(event,this)"/></td>  
	</tr>
</tbody>
<tbody id="common_rec" align="center">
<tr  class="table">
	<td align="center" width="12%">Total Amount of Recovery</td> 
	<td align="center" width="12%" >Total No.Of Instalment</td> 
	<td align="center" width="15%">Amount Recovered to end of Previous month</td> 
	<td align="center" width="15%">Amount TO BE  Recovered  During the month</td>
	<td align="center" width="12%">Amount Recovered upto the end of Current month</td> 
	<td align="center" width="12%">Balance to be Recoverd</td> 	 
	<td align="center" width="12%">Current Instalment No.</td>
	</tr>
	<tr>
	<td align="center" width="12%"><input type="text" id="com_rec_amt" name="com_rec_amt" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="com_tot_inst" name="com_tot_inst" size="10%" onkeypress="return  numbersonly1(event,this)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="com_pre_month" name="com_pre_month" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><select id="com_dur_month" name="com_dur_month" onchange="cur_inst('com_dur_month','com_tot_amt','com_cur_inst','com_pre_month','com_bal_rec','com_rec_amt','com_tot_inst');"><option value=0>--No Recovery--</option></select>
	<input type="text" id="com_dur_txt" name="com_dur_txt" size="10%" onkeypress="return filter_real(event,this,12,4)" onblur="calculate_intamt('com_dur_txt','com_tot_amt','com_cur_inst','com_rec_amt','com_bal_rec','com_pre_month','com_tot_inst')"/></td>
	<td align="center" width="12%"><input type="text" id="com_tot_amt" name="com_tot_amt" size="10%"  onkeypress="return filter_real(event,this,12,4)" disabled="disabled" /></td>  
	<td align="center" width="12%"><input type="text" id="com_bal_rec" name="com_bal_rec" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="com_cur_inst" name="com_cur_inst" size="10%" onkeypress="return  numbersonly1(event,this)" disabled="disabled" /></td>  
	</tr>
</tbody>
</table>
<table border="1" align="center" width="90%" id="hba_group">
<tbody id="hba" align="center">
 <tr class="tdH">
	<td  colspan="9" align="left">HBA</td>
</tr>
<tr  class="table">
	
	<td align="center" width="10%" colspan="2">Amount of Advance</td> 
	<td align="center" width="10%" colspan="2">Total No.Of Instalment</td> 
	<td align="center" width="10%">Amount Recovered to end of Previous month</td> 
	<td align="center" width="10%">Amount Recovered TO BE  During the month</td>
	<td align="center" width="10%">Amount Recovered upto the end of Current month</td> 
	<td align="center" width="10%">Balance to be Recoverd</td> 	 
	<td align="center" width="10%">Current Instalment No.</td>

	</tr>
	<tr>
	<td align="center" width="10%" colspan="2"><input type="text" id="hba_amt_advance" name="hba_amt_advance" size="7%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled""/>
	<input type="hidden" id="hba_type" name="hba_type" value="nil" size="6%" disabled="disabled"/></td>  
	<td align="center" width="10%" colspan="2"><input type="text" id="hba_tot_inst" name="hba_tot_inst" size="7%"disabled="disabled"  onkeypress="return  numbersonly1(event,this)" />
	<input type="hidden" id="hba_ac_head_code" name="hba_ac_head_code" value="0" size="7%" onkeypress="return  numbersonly1(event,this)" disabled="disabled" maxlength="6"/></td>  
	<td align="center" width="10%"><input type="text" id="hba_amt_rec_pre_month" name="hba_amt_rec_pre_month" size="7%"onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="10%"><select id="hba_amt_rec_dur_month" name="hba_amt_rec_dur_month" onchange="cur_inst('hba_amt_rec_dur_month','hba_total_amt','hba_current_inst','hba_amt_rec_pre_month','hba_bal_recovered','hba_amt_advance','hba_tot_inst');"><option value=0>--No Recovery--</option></select>
	<input type="text" id="hba_dur_txt" name="hba_dur_txt" size="10%" onkeypress="return filter_real(event,this,12,4)" onblur="cur_inst2('hba_dur_txt','hba_total_amt','hba_current_inst','hba_amt_advance','hba_bal_recovered','hba_amt_rec_pre_month');"/></td>  
	<td align="center" width="10%"><input type="text" id="hba_total_amt" name="hba_total_amt" size="7%" onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="10%"><input type="text" id="hba_bal_recovered" name="hba_bal_recovered" size="7%" onkeypress="return filter_real(event,this,12,4)" /></td>  
	<td align="center" width="10%"><input type="text" id="hba_current_inst" name="hba_current_inst" size="7%"  onkeypress="return  numbersonly1(event,this)" /></td>  
	
	</tr>
</tbody>
<tbody id="hba_interest" align="center">
 <tr class="tdH">
	<td  colspan="9" align="left">HBA Interest</td>
</tr>
<tr  class="table">
	
	<td align="center" width="10%" colspan="2">Amount of Advance</td> 
	<td align="center" width="10%" colspan="2">Total No.Of Instalment</td> 
	<td align="center" width="10%">Amount Recovered to end of Previous month</td> 
	<td align="center" width="10%">Amount Recovered TO BE  During the month</td>
	<td align="center" width="10%">Amount Recovered upto the end of Current month</td> 
	<td align="center" width="10%">Balance to be Recoverd</td> 	 
	<td align="center" width="10%">Current Instalment No.</td>

	</tr>
	<tr>
		<td align="center" width="10%"  colspan="2"><input type="text" id="hba_int_amt_advance" name="hba_int_amt_advance" size="7%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  />
	<input type="hidden" id="hba_int_type" value="nil" name="hba_int_type" size="6%" disabled="disabled"/></td>  
	<td align="center" width="10%"  colspan="2"><input type="text" id="hba_int_tot_inst" name="hba_int_tot_inst" size="7%"  onkeypress="return  numbersonly1(event,this)" />
	<input type="hidden" id="hba_int_ac_head_code" value="0" name="hba_int_ac_head_code" size="7%" onkeypress="return  numbersonly1(event,this)" disabled="disabled"/></td>  
	<td align="center" width="10%"><input type="text" id="hba_int_amt_rec_pre_month" name="hba_int_amt_rec_pre_month" size="7%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled" /></td>  
	<td align="center" width="10%"><select id="hba_int_amt_rec_dur_month" name="hba_int_amt_rec_dur_month" onchange="cur_inst('hba_int_amt_rec_dur_month','hba_int_total_amt','hba_int_current_inst','hba_int_amt_rec_pre_month','hba_int_bal_recovered','hba_int_amt_advance','hba_int_tot_inst');"><option value=0>--No Recovery--</option></select>
	<input type="text" id="hba_int_dur_txt" name="hba_int_dur_txt" size="10%" onkeypress="return filter_real(event,this,12,4)"  onchange="cur_inst2('hba_int_dur_txt','hba_int_total_amt','hba_int_current_inst','hba_int_amt_advance','hba_int_bal_recovered','hba_int_amt_rec_pre_month');"/></td>  
	<td align="center" width="10%"><input type="text" id="hba_int_total_amt" name="hba_int_total_amt" size="7%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled" /></td>  
	<td align="center" width="10%"><input type="text" id="hba_int_bal_recovered" name="hba_int_bal_recovered" size="7%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled" /></td>  
	<td align="center" width="10%"><input type="text" id="hba_int_current_inst" name="hba_int_current_inst" size="7%" onkeypress="return  numbersonly1(event,this)" disabled="disabled" /></td>  
	</tr>
</tbody>
</table>
<table border="1" width="90%" align="center" id="festival_group">
<tbody id="festival" align="center">
 <tr class="tdH">
	<td  colspan="7" align="left">Festival Advance</td>
</tr>
<tr  class="table">
	<td align="center" width="12%">Amount of Advance</td> 
	<td align="center" width="12%" >Total No.Of Instalment</td> 
	<td align="center" width="15%">Amount Recovered to end of Previous month</td> 
	<td align="center" width="15%">Amount Recovered TO BE  During the month</td>
	<td align="center" width="12%">Amount Recovered upto the end of Current month</td> 
	<td align="center" width="12%">Balance to be Recoverd</td> 	 
	<td align="center" width="12%">Current Instalment No.</td>
	</tr>
	<tr>
	<td align="center" width="12%"><input type="text" id="fest_amt_advance" name="fest_amt_advance" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="fest_tot_inst" name="fest_tot_inst" size="10%" onkeypress="return numbersonly1(event,this)" disabled="disabled"   /></td>  
	<td align="center" width="12%"><input type="text" id="fest_amt_rec_pre_month" name="fest_amt_rec_pre_month" size="10%" onkeypress="return filter_real(event,this,12,4)"  /></td>  
	<td align="center" width="12%"><select id="fest_amt_rec_dur_month" name="fest_amt_rec_dur_month" onchange="cur_inst('fest_amt_rec_dur_month','fest_total_amt','fest_current_inst','fest_amt_rec_pre_month','fest_bal_recovered','fest_amt_advance','fest_tot_inst');"><option value=0>--No Recovery--</option></select><input type="text" id="fest_dur_txt" name="fest_dur_txt" size="10%" onkeypress="return filter_real(event,this,12,4)" onblur="cur_inst2('fest_dur_txt','fest_total_amt','fest_current_inst','fest_amt_advance','fest_bal_recovered','fest_amt_rec_pre_month');"/></td>  
	<td align="center" width="12%"><input type="text" id="fest_total_amt" name="fest_total_amt" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="fest_bal_recovered" name="fest_bal_recovered" size="10%" onkeypress="return filter_real(event,this,12,4)" disabled="disabled"  /></td>  
	<td align="center" width="12%"><input type="text" id="fest_current_inst" name="fest_current_inst" size="10%" onkeypress="return  numbersonly1(event,this)" disabled="disabled" /></td>  
	</tr>
</tbody>
</table>



<table border="1" width="90%" align="center" id="spl_group">
<tbody id="spl_pf" align="center">
 <tr class="tdH">
	<td  colspan="10" align="left">SPL PF </td>
</tr>
<tr  class="table">

	 
	<td align="center" width="10%"><font size="2">Regular Subscription Amount</font></td> 
	<td align="center" width="10%"><font size="2">Arrear Subscription Amount</font></td> 
	<td align="center" width="9%"><font size="2">Arrear Instalment No</font></td> 
	<td align="center" width="9%"><font size="2">Arrear Total Instalments</font></td> 
	<td align="center" width="10%"><font size="2">Refund of Widthdrawal</font></td> 
	<td align="center" width="5%" ><font size="2">Installment No</font></td>
		<td align="center" width="5%"><font size="2"> Total Instalment</font></td> 
	<td align="center" width="9%"><font size="2">Total Amount of GPF</font></td> 
	<td align="center" width="10%"><font size="2">GPF Relating year/month</font></td> 
	<td align="center" width="6%"><font size="2">GPF impound    1% DA</font></td> 

</tr>
	<tr>
	  
	 
	<td align="center" width="10%"><input type="text" id="spl_reg_sub_amt" name="spl_reg_sub_amt" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="10%"><input type="text" id="spl_arrear_sub_amt" name="spl_arrear_sub_amt" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="9%"><input type="text" id="spl_arrear_inst_no" name="spl_arrear_inst_no" size="6%" onkeypress="return  numbersonly1(event,this)" /></td>
	<td align="center" width="9%"><input type="text" id="spl_arrear_tot_inst_no" name="spl_arrear_tot_inst_no" onkeypress="return  numbersonly1(event,this)" size="6%"/></td>
	<td align="center" width="10%"><input type="text" id="spl_refund_width" name="spl_refund_width" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="6%"><input type="text" id="spl_curent_inst" name="spl_curent_inst" size="6%" onkeypress="return  numbersonly1(event,this)" /></td>
	<td align="center" width="6%"><input type="text" id="spl_tot_inst" name="spl_tot_inst" size="6%" onkeypress="return  numbersonly1(event,this)" /></td>
	<td align="center" width="6%"><input type="text" id="spl_tot_amt_gpf" name="spl_tot_amt_gpf" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="13%"><font size="2">year<input type="text" id="spl_gpf_rel_year" name="spl_gpf_rel_year" size="3%"onkeypress="return  numbersonly1(event,this)" /><br>Month<select id="spl_gpf_rel_month" name="spl_gpf_rel_month" ><option value="">--select month--</option>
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
												<option value="12">December</option>
	</select></font></td>
	<td align="center" width="6%"><input type="text" id="spl_gpf_da" name="spl_gpf_da" size="6%" onkeypress="return filter_real(event,this,12,4)"/></td> 
	</tr>
	</tbody>
	<tbody id="gpf" align="center">
 <tr class="tdH">
	<td  colspan="10" align="left">GPF </td>
</tr>
<tr  class="table">

	<td align="center" width="10%"><font size="2">Regular Subscription Amount</font></td> 
	<td align="center" width="10%"><font size="2">Arrear Subscription Amount</font></td> 
	<td align="center" width="9%"><font size="2">Arrear Instalment No</font></td> 
	<td align="center" width="9%"><font size="2">Arrear Total Instalments</font></td> 
	<td align="center" width="10%"><font size="2">Refund of Widthdrawal</font></td>
	<td align="center" width="6%" ><font size="2">Current Installment</font></td>  
	<td align="center" width="6%"><font size="2">Total No.Of Instalment</font></td> 	
	<td align="center" width="9%"><font size="2">Total Amount of GPF</font></td> 
	<td align="center" width="10%"><font size="2">GPF Relating year/month</font></td> 
	<td align="center" width="6%"><font size="2">GPF impound    1% DA</font></td> 
	
</tr>
	<tr>
	

	<td align="center" width="10%"><input type="text" id="gpf_reg_sub_amt" name="gpf_reg_sub_amt" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="10%"><input type="text" id="gpf_arrear_sub_amt" name="gpf_arrear_sub_amt" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="9%"><input type="text" id="gpf_arrear_inst_no" name="gpf_arrear_inst_no" size="6%" onkeypress="return  numbersonly1(event,this)" /></td>
	<td align="center" width="9%"><input type="text" id="gpf_arrear_tot_inst_no" name="gpf_arrear_tot_inst_no" size="6%" onkeypress="return  numbersonly1(event,this)"/></td>
	<td align="center" width="10%"><input type="text" id="gpf_refund_width" name="gpf_refund_width" size="6%"onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="6%"><input type="text" id="gpf_curent_inst" name="gpf_curent_inst" size="6%" onkeypress="return  numbersonly1(event,this)"/></td>
	<td align="center" width="6%"><input type="text" id="gpf_tot_inst" name="gpf_tot_inst"  size="6%" onkeypress="return  numbersonly1(event,this)" /></td>  
	<td align="center" width="6%"><input type="text" id="gpf_tot_amt_gpf" name="gpf_tot_amt_gpf" size="6%"onkeypress="return filter_real(event,this,12,4)" /></td>
	<td align="center" width="13%"><font size="2">year<input type="text" id="gpf_rel_year" name="gpf_rel_year" size="3%"onkeypress="return  numbersonly1(event,this)" /><br></br>Month<select id="gpf_rel_month" name="gpf_rel_month" ><option value="">--Select Month--</option>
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
	<td align="center" width="6%"><input type="text" id="gpf_gpf_da" name="gpf_gpf_da" size="6%" onkeypress="return filter_real(event,this,12,4)" /></td>   
	</tr>
	</tbody>
	</table>
<table border="1" width="90%" align="center" id="prof_tax">
<tbody id="prof" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">Prof Tax </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE Recovered</td><td width="45%" align="left"><input type="text" id="prof_amt_rec" name="prof_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>
</table>
<table border="1" width="90%" align="center" id="fbf_group">
<tbody id="fbf" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">FBF Recovery </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="fbf_amt_rec" name="fbf_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>
<tbody id="ewf" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">EWF Recovery </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="ewf_amt_rec" name="ewf_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>
<tbody id="co_chennai" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">COOP SOC CHENNAI </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="co_che_amt_rec" name="co_che_amt_rec" onkeypress="return filter_real(event,this,12,4)"/></td></tr>
</tbody>
<tbody id="co_other" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">COOP SOC Other </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="co_other_amt_rec" name="co_other_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>
</table>

<table border="1" width="90%" align="center" id="pli_group">
<tbody id="pli" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">PLI </td>
</tr>
<tr>
<td width="45%" align="left">Amount  TO BE  Recovered</td>
<td width="45%" align="left"><input type="text" id="pli_amt_tobe_rec" name="pli_amt_tobe_rec" onkeypress="return filter_real(event,this,12,4)"/></td>
</tr>
<tr>
<td width="45%" align="left">Account</td>
<td width="45%" align="left"><input type="text" id="pli_acc_no" name="pli_acc_no" disabled="disabled" /></td>
</tr>
<tr>
<td width="45%" align="left">Branch</td>
<td width="45%" align="left"><input type="text" id="pli_branch" name="pli_branch" disabled="disabled" /></td>
</tr>

</tbody>
</table>


<table border="1" width="90%" align="center" id="phf_group">
<tbody id="phf" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">PHF </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="phf_amt_rec" name="phf_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>
<tbody id="inc_tax" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">Income Tax </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="inc_tax_amt_rec" name="inc_tax_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
</tbody>

<tbody id="lic" align="center">
<tr class="tdH">
	<td  colspan="2" align="left">LIC Recovery </td>
</tr>
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="lic_amt_rec" name="lic_amt_rec" onkeypress="return filter_real(event,this,12,4)" /></td></tr>
<tr><td width="45%" align="left">Policy No</td><td width="45%" align="left"><input type="text" id="lic_policy" name="lic_policy" disabled="disabled"  /></td></tr>
<tr><td width="45%" align="left">Branch</td><td width="45%" align="left"><input type="text" id="lic_branch" name="lic_branch" disabled="disabled"  /></td></tr>
</tbody>
<tbody id="others" align="center">
<tr><td width="45%" align="left">Amount TO BE  Recovered</td><td width="45%" align="left"><input type="text" id="other_amt_rec" name="other_amt_rec"onkeypress="return filter_real(event,this,12,4)" onblur=Checkconstraint(); /></td></tr>
</tbody>
</table>
<table id="spf_standared" width="90%" align="center" border="1">
<tbody id="arrear" align="center">

<tr  class="table">


	<td align="left" width="50%"><font size="2">Arrear Subscription Amount</font></td> 

 
<td align="left" width="50%"><input type="text" id="arrear_sub_amt" name="arrear_sub_amt" size="6%" onkeypress="return filter_real(event,this,12,4)" />
	
	<input type="hidden" id="arrear_tot_inst_no" name="arrear_tot_inst_no" size="6%" onkeypress="return  numbersonly1(event,this)"/></td>


	
</tr>
	<tr>
	

	
		<td align="left" width="50%"><font size="2"> Relating year/month</font></td> 
	
	<td align="left"><input type="hidden" id="curent_inst" name="curent_inst" size="6%" onkeypress="return  numbersonly1(event,this)"/>
	  
	
	<font size="2">year<input type="text" id="rel_year" name="rel_year" size="3%"onkeypress="return  numbersonly1(event,this)" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Month<select id="rel_month" name="rel_month" ><option value="">--Select Month--</option>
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
</table>

 <table border="1" width="90%" align="center">
 	<tr id="rec"> 
	

	
		<td align="left" width="50%"><font size="2"> Recovery Starting from year/month</font></td> 
	
	<td align="left">
	  
	
	<font size="2">year<input type="text" id="rec_year" name="rec_year" size="3%"onkeypress="return  numbersonly1(event,this)" onblur="monthclear();"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Month<select id="rec_month" name="rec_month" onchange="cur_inst2('ins_dur_txt','ins_tot_amt','ins_cur_inst','ins_loan_amt','ins_bal_rec','ins_pre_month');" ><option value="0">--Select Month--</option>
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
 <tr  class="table" >
	<td align="left" colspan="" width="45%"> Remarks</td> 
	<td align="left" colspan="" width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Add" id="CmdAdd" onclick="callserver('add')"/>
			<input type="button" name="CmdUpdate"
			value="Update" id="CmdUpdate" disabled="disabled"  onclick="callserver('update')"/>
			
			<input type="button" name="CmdDelete"
			value="Delete" id="CmdDelete" disabled="disabled"  onclick="callserver('delete')"/>
			<input type="button" name="CmdValidate"
			value="Validate" id="CmdValidate" disabled="disabled"  onclick="callserver('validate')"/>
			 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearone()"/> <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
		
</td>
</tr>
</table>

<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="90%" align="center" class="table">    
   

</table>


</form>
          
       




      
       </body>
       </html>   
