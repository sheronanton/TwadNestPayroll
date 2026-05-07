<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Updation of account details</title>
 	<script type="text/javascript" src="../script/updation_account_delete.js"> </script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<style type="text/css">

    a:link { color: #002173; }
    
    <!--div.scroll {	
    height: 100px;	
    width: 100%;	
    overflow: auto;	
    border: 1px solid #666;	
    background-color: #fff;	
    padding: 0px;
   visibility: hidden;
   position: relative;
    }-->
    
  </style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/jquery-1.3.2.min.js"></script>


	<script type="text/javascript">
	
function numbersonly1(e, t) {
    var unicode = e.charCode ? e.charCode : e.keyCode;
    if (unicode == 13) {
        try {
            t.blur();
        } catch (e) {
        }

        return true;

    }
   

}

 
	</script>
  </head>
 <body onload="loadMon1(),callinst()">
 <br></br>
  
  <form name="updation_lic_delete" id="updation_lic_delete">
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
    String user_id="twad"+empid;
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
        
        
             
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
ArrayList records=new ArrayList();
Integer no_of_fields=0;
%>
 

        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="10">
              <div align="center">
                <strong>Updation of LIC/PLI/RD Account Details</strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="10" class="tdH">
             Office Details
            </td>
          </tr>
           <tr class="table">
            <td colspan="6">
              <div align="left">Office ID</div>
            </td>
            <td colspan="4">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="6">
              <div align="left">Office Name</div>
            </td>
            <td colspan="4">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
            <tr class="tdH">
	<td colspan="10" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="6">        Accounting Unit Code </td> 
	<td align="left" colspan="4"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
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
                          //  ps.setInt(3,oid);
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
                                  System.out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+" >"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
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
		</td>
</tr>
<tr  class="table">
	<td align="left" colspan="6">Accounting For Office Code</td> 
	<td align="left" colspan="4"><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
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
                           		+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES WHERE OFFICE_STATUS_ID='CR' " 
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
                                  acc_off_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID")  ;
                                    System.out.println("acc_off_id : "+acc_off_id);      
                              
                               }
   }
                    
                
                %>
                    </select></td>
 </tr>


 <tr class="tdH">
	<td colspan="10" >Employee  Details</td>
</tr>
<tr  class="table">
	<td align="left" colspan="6">Pay Bill group Id</td> 
	<td align="left" colspan="4"><select size="1" name="pay_group_id" id="pay_group_id"  >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               ps.close();
               rs.close();
                  System.out.println(acc_off_id);
                     System.out.println(unitid1);
                     
                       if(acc_off_id==5000)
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
									+"  AND ACCOUNTING_UNIT_ID=? " 
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                            ps=con.prepareStatement(sql);
                            ps.setString(1,user_id);
                            ps.setInt(2,acc_off_id);
	                        ps.setInt(3,acc_off_id);
	                        ps.setInt(4,unitid1);
	                        rs=ps.executeQuery();
                         while(rs.next())
                        {
                            
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                        
                        
                        }
                        else
                        {                      
                     
                        ps=con.prepareStatement("select PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC from HRM_PAY_BILL_GROUP_MST where OFFICE_ID=? and ACCOUNTING_UNIT_ID=?");
                        ps.setInt(1,acc_off_id);
                        ps.setInt(2,unitid1);
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        System.out.println("Query Executed");
                            // used to load the bank details for the first office of combo box
                        while(rs.next())
                        {
                            System.out.println(rs.getInt("PAY_BILL_GROUP_ID"));
                              out.println("<option value="+rs.getInt("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                   
                    }
                } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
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
	<td align="left" colspan="6"> Employee Id</td> 
	<td align="left" colspan="4">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" size="10" maxlength="5" onblur="met()" onkeypress="return numbersonly1(event,this);"/><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR_2();"/>                        
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="6"> Employee Name</td> 
	<td align="left" colspan="4">
		    <input type="text" name="emp_name" id="emp_name" disabled="disabled"></input>        
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="6">Designation</td> 
	<td align="left" colspan="4"><input type="text" id="desg_name" name="desg_name" disabled="disabled" /></td>
</tr>
 <tr class="tdH">
	<td colspan="10" >Accounts  Details</td>
</tr>


<tr class="table">
            <td colspan="6">
            
            
            <div align="left" >Account Id</div>
            </td>
            <td colspan="4">
            
            <select id="Accounts_id1" name="Accounts_id1" onchange="loaddetails()" disabled="disabled">
              <option value="">--Account Id--</option>
            </select>
			</td>
</tr>





<tr class="table">
            <td colspan="6">
            
            
            <div align="left" >Institution</div>
            </td>
            <td colspan="4">
            <select id="institution" name="institution" onchange="callDis1()" disabled="disabled" >
              <option value="">--Select Institution--</option>
            </select><br></br>
            <div id="mc_need" name="mc_need" style="display: none">
            
			Policy/Account No: &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="text" id="policy_no" name="policy_no" maxlength="10" onchange="checkpolicy()" onkeypress="return numbersonly1(event,this);">&nbsp;<br>Amount of Deduction&nbsp;&nbsp;<input type="text" id="amt_recovery" name="amt_recovery" maxlength="6" onkeypress="return numbersonly1(event,this);">&nbsp;<br>&nbsp; 
			</div></td>
			
</tr>


<tr class="table">
            <td colspan="6">
            
            
              <div align="left" >Institution Branch</div>
            </td>
            <td colspan="4">
            <select id="institution_branch" name="institution_branch" onchange="societycheck()" >
              <option value="">--Select Institution Branch--</option>
            </select>
			</td>
</tr> 
<tbody id="soc">
  <tr class="table">
            <td colspan="6">
            
            
              <div align="left" >Months in which Deduction to be Effected</div>
            </td>
           <td colspan="4">
                    <div align="left">
                    </div>
                     <div class="scroll" id="diviframestatus" align='left' style='width:27%'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>
                  </td>
</tr> 

<tr  class="table">
	<td align="left" colspan="6">Year upto which Deduction to be Effected</td> 
	<td align="left" colspan="4">
		<input type="text" id="yr_recovery_effect" name="yr_recovery_effect" size="4" maxlength="4" onchange="validate()" onkeypress="return numbersonly1(event,this);"/>
		<select id="eff_month" name="eff_month">
             
               <option value="0">Select</option>
                  <option value="1">JAN</option>
                  <option value="2">FEB</option>
                  <option value="3">MAR</option>
                  <option value="4">APR</option>
                  <option value="5">MAY</option>
                  <option value="6">JUN</option>
                  <option value="7">JUL</option>
                  <option value="8">AUG</option>
                  <option value="9">SEP</option>
                  <option value="10">OCT</option>
                  <option value="11">NOV</option>
                  <option value="12">DEC</option>
                </select>
		<input type="text" id="yr_recovery_effect1" name="yr_recovery_effect1" size="4" onblur="check_year()" />(Retirement Year)
	</td>
</tr>
</tbody>
<tr  class="table">
	<td align="left" colspan="6">Remarks</td> 
	<td align="left" colspan="4"><textarea rows="2" cols="30" name="Remarks" id="Remarks" maxlength="70"></textarea></td>
</tr>      
<tr class="tdH">
  	<td align="center" colspan="10">
  									<input type="button" name="CmdUpdate" value="Update" id="CmdUpdate" onclick="update();"/>
  									<input type="button" name="CmdDelete" value="Delete" id="CmdDelete" onclick="deleteeee();"/>
  									<input type="button" name="Cmdclear" value="Clear All" id="Cmdclear" onclick="clearall();"/>
									<input type="button" name="cancel" value="Cancel" id="cancel" onclick="self.close();"/>
	</td>
			
        

</table>
</form>
</body>
</html>