<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<%@ page import ="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Encashment  Sanction Details Entry</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>

 <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	
	<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	
	 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Hrm_pay_emp_encash_sanction.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>

</head>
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
		alert("Enter Only Numbers");
          return false;
	}
}

 
 
</script>

<body>

 <%
 int  oid=0;
 String oname="";
 String off_date="";
   int acc_off_id=0;
 int year=0;
 int no_days=15;
 %>
 <%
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
 
 <form name="sls_details_updation" id="sls_details_updation"> 
  <table cellspacing="2" cellpadding="2" width="70%" align="center" border="1" style="border-collapse: collapse">
  <tr><th colspan="2" class="tdH" align="center"> Encashment Sanction Details Add Entry</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr >
            <td class="table">Office Id </td>
            <td >
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6"  readonly="readonly"/>
            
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
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and ACCOUNTING_UNIT_OFFICE_ID=? ";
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
	<input type="hidden" name="formstat" value="Add"/>	</td>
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
          
          
          
          
          
          
          
          
          
    <tr> <th class="tdH" colspan="2" align="left">Employee Details</th></tr>
          <tr>
            <td class="table">Employee Id </td>
            <td><input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5" onblur="metnew();" onkeypress="return numbersonly1(event,this)"/>                  
            <img id="offimg"  src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">        
          </tr>
          <tr>
            <td class="table">Employee Name </td>
            <td><input type="text" id="emp_name" name="emp_name" readonly="readonly"/>
            <input type="hidden" id="formvalue" name="formvalue" value="Add" readonly="readonly"/>
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td> <input type="text" id="desg_name" name="desg_name" readonly="readonly" size="40"/>
          </tr>
      
          
          
          
           <tr> <th class="tdH" colspan="2" align="left">Encashment Sanction   Details</th></tr>
         
       
            
               <tr>
           	<td  class="table">
              <div align="left">Presiding Officer Name</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="presid_officer"
			id="presid_officer" value="" maxlength="20" 	/>
            
              </div>
            </td></tr>  
            
                           <tr>
           	<td  class="table">
              <div align="left">Presiding Officer Designation</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="presid_desig"
			id="presid_desig" value="" maxlength="20" 	/>
            
              </div>
            </td></tr>           <tr>

           	<td  class="table">
              <div align="left">Application Date</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="applieddate"
			id="applieddate" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.sls_details_updation.applieddate,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)      
              </div>
            </td>
          </tr>  
                           <tr>
           	<td  class="table">
              <div align="left">Encashment Sanction Proceeding No.</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="sancprocno"
			id="sancprocno" value="" maxlength="10" 	/>
            
              </div>
            </td></tr>
       
            
             <tr>

           	<td  class="table">
              <div align="left">Encashment Sanction Proceeding Date</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="slsprocdate"
			id="slsprocdate" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.sls_details_updation.slsprocdate,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)     
              </div>
            </td>
          </tr>  
                <tr>
           	<td  class="table">
              <div align="left">No of Days of EL Encashment</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="encash_days"	id="encash_days" onchange="getEncashmentDetails()"  maxlength="10" value="240" onkeypress="return numbersonly1(event,this)"/>
            
              </div>
            </td></tr>  
                  
            
                  <tr>
           	<td  class="table">
              <div align="left">No of Days of UEL Encashment</div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="uel_encash_days"	id="uel_encash_days" onchange="getEncashmentDetails();"  maxlength="10" value="90" onkeypress="return numbersonly1(event,this)"/>
            
              </div>
            </td></tr>  
          
          
           <tr  class="table" >
	<td align="left" width="45%"> Remarks</td> 
	<td align="left"  width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              style="width: 299px"></textarea>  
                         
	</td>
</tr>  
    <tr> <th class="tdH" colspan="2" align="left">Pay Details </th></tr>    
 
          
 
             <tr>
            <td class="table">Pay Band </td>
            <td> <input type="text" id="payband" name="payband" readonly="readonly" size="40"/><input type="hidden" id="bandcode" name="bandcode">
                 
          </tr>
          
             <tr>
           	<td  class="table">
              <div align="left">Grade Pay </div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="gradepay"
			id="gradepay" value="" maxlength="10"  readonly="readonly"/><input type="hidden" id="gradecode" name="gradecode"/>
            
              </div>
            </td></tr>  
            <tr>
            <td colspan=2>
          <table id="Existing" cellspacing="2" cellpadding="2" border="1"	width="100%" align="center" style="border-collapse: collapse">
	<tr class="tdH">
		<th>Pay Details</th>
		<th>E01-Basic Pay</th>
		<th>E05-DA </th>
        <th>E06-HRA </th>
         <th>E07-CCA</th>
         
          <th>Total</th>
       
          <th>No. of Days</th>
            <th>Total</th>
                 
	</tr>
	<tr>
	<td style="font-weight: bold" ><font color="#800080"> Monthly Pay</font></td>
	<td align="center"> <input type="text" id="monthbasic" style="text-align: right" onblur="Sum_MonthlyPay()" name="monthbasic" size="6"  onkeypress="return numbersonly1(event,this)"/></td>
	<td> <input type="text" id="monthda" name="monthda" onblur="Sum_MonthlyPay()"  style="text-align: right" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="monthhra" name="monthhra" onblur="Sum_MonthlyPay()" style="text-align: right" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="monthcca" name="monthcca" onblur="Sum_MonthlyPay()" style="text-align: right" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td align="center"> <input type="text" id="permonthtotal" style="text-align: right" name="permonthtotal"  size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	
	<td align="center"> <input type="text" id="totaldays" style="text-align: right" name="totaldays" onblur="Sum_MonthlyPay()" value="30" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	
<td > <input   style="text-align: right"  type="text" id="totalamount" name="totalamount"  size="6" onkeypress="return numbersonly1(event,this)"/></td>

	
	
	
	</tr>
	<tr>
	<td style="font-weight: bold; width: 156px"> <font color="#800080">Final EL Encashment </font></td>
	<td align="center"> <input type="text" id="encashbasic"style="text-align: right"  onblur="Sum_MonthlyPay()" name="encashbasic" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	<td> <input type="text" id="encashda" name="encashda" style="text-align: right"  onblur="Sum_MonthlyPay()" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="encashhra" name="encashhra" style="text-align: right" onblur="Sum_MonthlyPay()" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="encashcca" name="encashcca" style="text-align: right"  onblur="Sum_MonthlyPay()"size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td align="center"> <input type="text" id="encashtotal" style="text-align: right" name="encashtotal"  size="6" onkeypress="return numbersonly1(event,this)"/></td>

	
	<td align="center"> <input type="text" id="encashdays" style="text-align: right"  onblur="Sum_MonthlyPay()" name="encashdays"  size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	
<td> <input type="text" style="text-align: right"  id="encashtotalamount" name="encashtotalamount"   size="6" onkeypress="return numbersonly1(event,this)"/></td>

	
	
	
	</tr>
	
	
	
	
</div>
	
</table></tr>
        
    
	
</table>
   <table cellspacing="2" cellpadding="2" width="70%" align="center" border="1" style="border-collapse: collapse; width: px">
	   
	   <tr>
	<td style="font-weight: bold; width: 156px"> <font color="#0B6121">Final UEL Encashment </font></td>
	<td align="center"> <input type="text" style="text-align: right" id="uelencashbasic"  onblur="Sum_MonthlyPay()" name="uelencashbasic" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	<td> <input type="text" id="uelencashda"  style="text-align: right" name="uelencashda"  onblur="Sum_MonthlyPay()"  size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="uelencashhra" style="text-align: right" name="uelencashhra" onblur="Sum_MonthlyPay()" size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td> <input type="text" id="uelencashcca" style="text-align: right" name="uelencashcca" onblur="Sum_MonthlyPay()"  size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	<td align="center"> <input type="text"  style="text-align: right" id="uelencashtotal" name="uelencashtotal"  size="6" onkeypress="return numbersonly1(event,this)"/></td>

	
	<td align="center"> <input type="text" style="text-align: right" id="uelencashdays" onblur="Sum_MonthlyPay()" name="uelencashdays"  size="6" onkeypress="return numbersonly1(event,this)"/></td>
	
	
<td> <input type="text"   style="text-align: right" id="uelencashtotalamount" name="uelencashtotalamount"   size="6" onkeypress="return numbersonly1(event,this)"/></td>

	
	
	
	</tr>
	
	
	   
	   
	   <tr >
           	<td  class="table" colspan="7">
              <div align="left"><font color="#0B6121">Income Tax @ 10%</font></div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="it_amt" style="text-align: right"
			id="it_amt" value="" maxlength="10" size="6" readonly="readonly"/>
            
              </div>
            </td></tr> 
             <tr >
           	<td  class="table" colspan="7">
              <div align="left"><font color="#0B6121">Edu.cess @ 3% on Income Tax</font></div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="cess_value" style="text-align: right"
			id="cess_value" value="" maxlength="10" size="6" readonly="readonly"/>
            
              </div>
            </td></tr> 
            <tr >
           	<td  class="table" colspan="7">
              <div align="left" style="font-weight: bold;"><font color="#800080">Total Amount of UEL Encashment After Deductions</font> </div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="uel_final_encash" style="text-align: right"
			id="uel_final_encash" value="" maxlength="10" size="6" readonly="readonly"/>
            
              </div>
            </td></tr> 
            
            
            
            
 <tr >
           	<td  class="table" colspan="7">
              <div align="left">Total Amount of Encashment  Sanctioned </div>
            </td>
            <td >
              <div align="left">
        <input type="text" name="sls_sanc_amt" style="text-align: right"
			id="sls_sanc_amt" value="" maxlength="10" size="6" readonly="readonly"/>
            
              </div>
            </td></tr> 
            

  
</table>

       <table id="Existing" cellspacing="2" cellpadding="3" border="1"	width="70%" align="center" style="border-collapse: collapse">
	
 <tr class="tdH">
    <td colspan="2">
           <div align="center"><input type="button" name="CmdAdd"
			value="Submit" id="CmdAdd" onclick="Add()" /> 
               

			<input
			type="button" name="CmdClear" value="Reset" id="CmdClear"
			onclick="clearAll()" />
			
			<input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
			
			</div>
		</td>
	</tr>
</table>
</form>
</body>
</html>