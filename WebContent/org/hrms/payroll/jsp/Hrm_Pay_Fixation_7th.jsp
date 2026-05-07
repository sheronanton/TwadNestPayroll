<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@page import="org.syntax.jedit.InputHandler.document_end"%>
<%@page import="Servlets.HR.HR1.Payroll.Reports.exception_details"%>
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html> 
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Pay Level Details</title>
    <script type="text/javascript"
	src="../script/Calendar.js"></script>
	
  <!--<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>-->
  <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
<script type="text/javascript" src="../script/com_payroll_script.js"></script>




<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<link rel="stylesheet" href="../../../../jquerycalendar/demos.css">



    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

 <script>
  var mxDate = new Date();
	$(function() {
		$( "#payfixDate" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true,
			minDate:'01/01/2016',
			maxDate:'11/10/2017',
			defaultDate: '01/01/2016'
		});
		
	});
	

	</script>
	
	  <script type="text/javascript"
	src="../script/Hrm_Pay_Fixation_7th.js"></script>
	


	<script type="text/javascript">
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
	
	
	
	<style>
.parentDisable
{
z-index:999;
width:100%;
height:100%;
display:none;
position:absolute;
top:0;
left:0;
background-color: #E8F2FC;
color: #E8F2FC;
opacity: .9;
filter: alpha(opacity=50);
}
#popup
{
width:300;
height:200;
position:absolute;
top:50%;
left:50%;
color: #000;
background-color: #E8F2FC;

}
</style>
 <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
	  a
     {
    	border:none;
    	}
    	img
    	{
    	border:none;
    	}
</style>

  </head>
 <body onload="getPayFixDetails();">
 <br></br>
  
  <form name="Hrm_Pay_Fixation_7th" id="Hrm_Pay_Fixation_7th"  >
      <%
            Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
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
  
 
    HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
  
      
      
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_off_id=0;
    String user_id="twad"+empid;
    
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year +con);
  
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
        
        


%>
 
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Initial Fixation of Pay Under 7th Pay Commission </strong>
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
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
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
class="disab" readonly="readonly"/>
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
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                            //ps.setInt(2,empid);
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
                              out.println("<option value="+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+">"+rs.getString("OFFICE_NAME")+"</option>");                           
                              acc_off_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID");
                            }
}
                
                %>
                    </select></td>
</tr>

            <tr class="tdH">
	<td colspan="5" >Employee Details</td>
</tr>


<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Employee Id</div>
            </td>
            <td colspan="3">
             
              
                <input type="text"  name="empId" id="empId"  maxlength="5" size=5  onblur="getEmp()" onkeypress="return numbersonly1(event,this);"/>
                
                <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"></img>
           
              
            </td>
          </tr>
          <tr  class="table">
	<td align="left" colspan="2">Employee Name</td> 
	<td align="left" colspan="3">
	<input type="text"  name="empName" id="empName"  maxlength="40" size=30 readonly="readonly" />&nbsp;&nbsp;&nbsp;
	</td>
</tr>
   <tr  class="table">
   
	<td align="left" colspan="2" id="desgHead"> Designation as on</td> 
	<td align="left" colspan="3">
	<input type="text" name="desigId" id="desigId" />
	<input type="text"  name="empDesig" id="empDesig"  maxlength="40" size=40 />
	 <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="desigpopup();"></img>
	</td>
</tr>

 <tr  class="table">
	<td align="left" colspan="2"> Designation Grade</td> 
	<td align="left" colspan="3">
	<input type="radio"  name="desigGrade" id="desigGradeNormal" />Normal
	<input type="radio"  name="desigGrade" id="desigGradeSelection" /> Selection
	<input type="radio"  name="desigGrade" id="desigGradeSpecial" />  Special
	<input type="radio"  name="desigGrade" id="desigGradeSuperGrade " /> Super Grade 
	</td>
</tr>
<tr  class="table" style="display:none" >
	<td align="left" colspan="2"> Post Status</td> 
	<td align="left" colspan="3">
	<input type="radio"  name="postStatus" id="postStatusSus" />Substantive
	<input type="radio"  name="postStatus" id="desigGradeOff" /> Officiating
	</td>
</tr>


<tr class="tdH">
<td colspan="5" >Details of Pay Revision Date</td>
</tr>
 <tr class="table">
  <td colspan="2">Date from which 7th Pay commission to be effected</td>
 <td colspan="3"> 
 <input type="text" name="payfixDate"
			id="payfixDate" value="01/01/2016" maxlength="10"
			onfocus="javascript:vDateType='3'; " size="10" 
			onkeypress="return dateseparator(event,this);" 
	         onblur="check_dateformat(this);" onchange="getvalue()" 
	   
                     />(<font color="red">DD/MM/YYYY</font>)
	
 </td>
 </tr>

 <tr class="tdH">
	<td colspan="5" >Pre-Revised Pay Band and Grade Pay</td>
</tr>


  

<tr class="table">
            <td colspan="2">
              <div align="left">
         Pay Band
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="payBand" id="payBand"  maxlength="20" size=20 readonly="readonly" />
	<select name="new_payband" id="new_payband" onchange="getgradepay();getpayband()" >
	<option value="">---Select Pay Band---
	<%
	
	  String sql="";
	    
	    sql="select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE";
	   ps=con.prepareStatement(sql);
	   rs=ps.executeQuery();
	   while(rs.next()){
	   out.println("<option value="+rs.getString("PAY_BAND_CODE")+">"+rs.getString("PAY_BAND_CODE")+":"+rs.getInt("START_BASIC")+"-"+rs.getInt("END_BASIC"));
			out.println("</option>");
	   }
	 %>
	</option>
	</select>
	</td>
          </tr>

<tr class="table">
            <td colspan="2">
              <div align="left">
         Grade Pay
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="gradeBand" id="gradeBand"  maxlength="5" size=10 readonly="readonly" />
	 <select name="new_gpay"  id="new_gpay" onchange="getgrade()">
			<option value="0" selected="true" >--Select Grade Pay--</option>
			</select>
	</td>
          </tr>
          
          <tr class="tdH">
	<td colspan="5" id="existhead" >Existing Pay Details under 6th Pay Commission </td>
</tr>
<tr class="table">
            <td colspan="2" id="preHead" >
              <div align="left">
        Basic Pay (Pay in the Pay Band + Grade Pay)<br> in the Pre-Revised Structure as on
              </div>
            </td>
            <td align="left" colspan="3">
       
	<input type="text"  name="basisPay" id="basisPay"  maxlength="10" size=10 onchange="getsubtotal()" /> If there is a change in Basic Pay, please  enter the correct Basic pay here.
	</td>
          </tr>
          
          
          <tr class="table">
            <td colspan="2">
              <div align="left">
       Pay in the Applicable Pay Band
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="basicE01" id="basicE01"  maxlength="7" size=10 />
	</td>
          </tr>
          
             <tr class="table">
            <td colspan="2">
              <div align="left">
       Grade Pay
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="gradepayonly" id="gradepayonly"  maxlength="6" size=10 />
	</td>
          </tr>
          
           <tr class="table">
            <td colspan="2" id="prvdaHead">
              <div align="left">
     Dearness Allowance Sanctioned as on
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="dearnessallo" id="dearnessallo"  maxlength="7" size=10 onblur="getsubtotal()" onchange="getsubtotal()" />
	</td>
          </tr>
          
          
           <tr class="table">
            <td colspan="2" id="emlHead">
              <div align="left">
    Emoluments as On 
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="finalBaasic" id="finalBaasic"  maxlength="10" size=10 readonly="readonly" />
	</td>
          </tr>
          
         <tr class="tdH">
	<td colspan="5" id="reviHead" >Revised Pay Details as per 7th Pay Commission as on </td>
</tr>  
          
          
        
          
          <tr class="table">
            <td colspan="2">
              <div align="left">
       Amount Arived Revised Basic Pay * 2.57
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="revisedPay" id="revisedPay"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);" />&nbsp;&nbsp;&nbsp;
	</td>
          </tr>
          
          
<tr class="table">
            <td colspan="2">
              <div align="left">
        Applicable Level of Pay in the Pay Matrix
              </div>
            </td>
            <td align="left" colspan="3">
                 
	<input type="text"  name="applicablePay" id="applicablePay"  maxlength="20" size=20 onkeypress="return numbersonly1(event,this);" />&nbsp;&nbsp;&nbsp;
	</td>
          </tr>
          
           <tr class="table">
            <td colspan="2">
              <div align="left">
      <b>Applicable Cell in the Level either equal to or just above the Amount taking into account any increment applicable
             </b> </div>
            </td>
            <td align="left" colspan="3">
	<!--  <input type="text"  name="sugApplicableAmt" id="sugApplicableAmt"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);" />&nbsp;&nbsp;&nbsp;-->
	<select name="sugApplicableAmt" id="sugApplicableAmt" onchange="getRevise()" >
	<option value=0>---Select Applicable Pay Cell----</option>
	
	  

	 
	 </select>
	
	</td>
          </tr>
          
             
           <tr class="table">
            <td colspan="2">
              <div align="left">
      Revised Basic Pay
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="finalRevisedBasicPay" id="finalRevisedBasicPay"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);" readonly="readonly" />&nbsp;&nbsp;&nbsp;
	</td>
          </tr>
          
           <tr class="table">
            <td colspan="2">
              <div align="left">
      Special Pay,if Any 
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text" disabled="disabled"  name="personalPay" id="personalPay"  maxlength="4" size=10 onkeypress="return numbersonly1(event,this);" />&nbsp;&nbsp;&nbsp;
	</td>
          </tr>

<tr class="tdH">
	<td colspan="5" >Other Details</td>
</tr>  

<!--<tr class="table">
            <td colspan="2">
              <div align="left">
     Date of Next Increment Pay after Grant of Increment
              </div>
            </td>
            <td align="left" colspan="3">
             <input type="text" name="dobIncrement"
			id="dobIncrement" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; " size="10"
			onkeypress="return dateseparator(event,this);" 
	        onblur="check_dateformat(this)"
                     /><img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_Pay_Fixation_7th.dobIncrement);" alt="Show Calendar"/>(<font color="red">DD/MM/YYYY</font>)
	
	</td>
          </tr>-->
          

         
          <tr class="table">
            <td colspan="2">
              <div align="left">
   Office Order No 
              </div>
            </td>
            <td align="left" colspan="3">
	<input type="text"  name="offOrderNo" id="offOrderNo"  maxlength="30" size=30 />&nbsp;&nbsp;&nbsp;
	
	</td>
          </tr>
          
          <tr class="table">
            <td colspan="2">
              <div align="left">
   Office Order Date 
              </div>
            </td>
            <td align="left" colspan="3">
             <input type="text" name="offOrderDate"
			id="offOrderDate" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; " size="10"
			onkeypress="return dateseparator(event,this);" 
	         onblur="check_dateformat(this)"
                     /><img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_Pay_Fixation_7th.offOrderDate);" alt="Show Calendar"/>(<font color="red">DD/MM/YYYY</font>)
	
	</td>
          </tr>
           <tr class="table">
            <td colspan="2">
              <div align="left">
    Sanction Authority</div>
            </td>
            <td align="left" colspan="3">
	 <input type="text"  name="desigHead" id="desigHead"  maxlength="30" size=30 />&nbsp;&nbsp;&nbsp; 
	<!--<select name="desigHead" id="desigHead">
	<option value=0>---Select Designation ----
	<%
	
	  sql="SELECT A.OFFICE_LEVEL_ID, " +
			"  OFFICE_LEVEL_NAME, " +
			"  A.OFFICE_HEAD_CADRE_ID, " +
			"  DESIGNATION_ID, " +
			"  DESIGNATION " +
			"FROM " +
			"  (SELECT OFFICE_ID, " +
			"    OFFICE_LEVEL_ID, " +
			"    OFFICE_HEAD_CADRE_ID " +
			"  FROM com_mst_offices " +
			"  WHERE office_id     ="+oid+" " +
			"  AND office_status_id='CR' " +
			"  )A " +
			"LEFT OUTER JOIN " +
			"  (SELECT OFFICE_LEVEL_ID, " +
			"    OFFICE_HEAD_CADRE_ID, " +
			"    OFFICE_LEVEL_NAME " +
			"  FROM com_mst_office_levels " +
			"  )B " +
			"ON A.OFFICE_LEVEL_ID=B.OFFICE_LEVEL_ID " +
			"LEFT OUTER JOIN " +
			"  (SELECT DESIGNATION_ID,DESIGNATION,CADRE_ID FROM HRM_MST_DESIGNATIONS " +
			"  )C " +
			"ON A.OFFICE_HEAD_CADRE_ID=C.CADRE_ID";
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next()){
			  out.print("<option value="+rs.getInt("DESIGNATION_ID")+">"+rs.getString("DESIGNATION")+"</option>");
			}
	 }   
                 catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
	 %>
	
	</option>
	</select>
	-->
	</td>
          </tr>
          
          
          <tr class="table">
            <td colspan="2">
              <div align="left">
     Any Other Relevant Information
              </div>
            </td>
            <td align="left" colspan="3">
	<textarea rows="3" cols="40" maxlength="220" id="otherInfo" name="otherInfo"  >Initial Fixation in 7th Pay Commission</textarea>
	</td>
          </tr>
          
          
           
         
          
          
  </table>
          

      
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">


      <tr style=" background-color: rgb(181,195,246);" >
      <td >
          <div align="center">
      <input type="button" name="CmdAdd" value="Add " id="CmdAdd"  onclick="callServer('Add')"/>
    
      <input type="button" name="CmdUpd" value="Update " id="CmdUpd" style="display:none"  onclick="callServer('Update')"/>
      <input type="button" name="CmdVal" value="Validate " id="CmdVal" style="display:none" onclick="callServer('Validate')"/>
      <input type="button" name="CmdDel" value="Delete " id="CmdDel" style="display:none"  onclick="callServer('Delete')"/>
        <input type="button" name="CmdClear" value="Clear" id="CmdClear" onclick="clearall()" style="width: 111px"/>
         <input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/>
      </div>
      </td>
      </tr>
     
      </table>
      
      
           
    <table cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
          <td class="tdH">Existing Details</td>
           <td class="tdH" style="width: 266px">
         Pages <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>   Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>
      
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">
      <tr  style=" background-color: rgb(181,195,246);">
      <tr class="tdH">
            <th >
              Select 
            </th>
             <th >
              EmpId 
            </th>
            <th >
              EmpName 
            </th>
            <th >
              Designation 
            </th>
             <th >
              Applicable Level of Pay  
            </th>
         <!--  
            <th >
              Round Off Amount  
            </th>
            -->
            <th >
              Revised Pay  
            </th>
             <th >
              Special  Pay  
            </th>
            <th >
             Date Effect from
            </th>
       </tr>
       <tbody id="grid">
       
       </tbody>
     
         
      </table>
      

     
    </form></body>
</html>
        