<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
  
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Pay Bill Earnings Calculation</title>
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
   <style type="text/css">
    <style> 




  .table tr:nth-child(odd) {
   background-color: #0B615E;
}

.table tr:nth-child(even) {
   background-color: #A9E2F3;
}

</style>
	  <script type="text/javascript"
	src="../script/Hrm_Pay_adhoc_bills_trn.js"></script>
	
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>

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
	
	 <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
<script>
	
	
	$(function() {
		$( "#ecs_trns_dt" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			maxDate: '+0d',
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
			
		});
	});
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
<script type="text/javascript">
function pop(div)
{
document.getElementById(div).style.display='block';
return false;
}
function hide(div)
{
document.getElementById(div).style.display='none';
return false;
}
</script>
  </head>
 <body >
 <br></br>
  
  <form name="Hrm_Pay_adhoc_bills_trn" id="Hrm_Pay_adhoc_bills_trn"  >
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
        
        
             
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();


ArrayList records=new ArrayList();
Integer no_of_fields=0;
%>
 
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Adhoc Bills - ECS Data Updation</strong>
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





            <tr class="tdH">
	<td colspan="5" > ECS Date Details</td>
</tr>

<tr>
			 <td class="table" colspan="2">ECS Transaction Date </td>
			<td class="table" colspan="3">  <input maxlength="10" name="ecs_trns_dt" id="ecs_trns_dt" size="10" style="width: 100px"  onkeypress="return dateseparator(event,this)" onchange="getdetails();" onblur="check_dateformat(this)"> 
			
			<!--  <img id="fromimg" src="../../../../images/calendr3.gif"
			 onclick="showCalendarControl(document.Hrm_Pay_adhoc_bills_trn.ecs_trns_dt);"  
			alt="Show Calendar"></img>(dd/mm/yyyy)-->
			</td>
			</tr>
 <tr> <td style="width: 208px" class="table" colspan="2">Adhoc bill Type Name</td>
			<td class="table" colspan="3">  
			<select name="bill_type_id" id="bill_type_id" onchange="data_clr()">
			<option>Select Bill Type</option>
			<%
			
			String sql="SELECT ADHOC_BILL_TYPE_ID, ADHOC_BILL_TYPE_DESC FROM HRM_PAY_ADHOC_BILL_TYPES ";
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next())
			{
			out.print("<option value="+rs.getInt("ADHOC_BILL_TYPE_ID")+">"+rs.getString("ADHOC_BILL_TYPE_DESC")+"</option>");
			}
			
			 %>
			</select>
			
			</td>
			</tr>


            <tr class="tdH">
	<td colspan="5" > Employee Details</td>
</tr>


       <tr>
			 <td class="table" colspan="2">Employee Id</td>
			<td class="table" colspan="3">  <input maxlength="5" name="eid" id="eid" size="5" style="width: 63px" onkeypress="return numbersonly1(event,this)"  onblur="checkEmp();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="getemp();"> </td>
			</tr>
			  <tr> <td style="width: 208px" class="table" colspan="2">Employee Name</td>
			<td class="table" colspan="3">  
			<input maxlength="30" name="ename" id="ename" size="30" value="" disabled="disabled"> </td>
			</tr>
			  <tr> <td colspan="2" class="table">Designation</td>
			<td class="table" colspan="3"><input maxlength="30" name="edesg" id="edesg" size="30" value="" disabled="disabled"> </td>
			</tr> 
			<tr> <td colspan="2" class="table">Place of posting</td>
			<td class="table" colspan="3"><input maxlength="30" name="posting_pl" id="posting_pl" size="30" value="" disabled="disabled"> </td>
			</tr> 
			
			
            <tr class="tdH">
	<td colspan="5" > ECS Details</td>
</tr>
			
			
			 <tr>
			 <td class="table" colspan="2">ECS Amount</td>
			<td class="table" colspan="3">  <input maxlength="10" name="ecs_amt" id="ecs_amt" size="10" style="width: 100px" onkeypress="return numbersonly1(event,this);" > </td>
			</tr>
			
			 <tr>
			 <td class="table" colspan="2">Remarks</td>
			 <td>
			 <textarea rows="3" cols="30" name="remarks" id="remarks"></textarea>
			 </td>
			 </tr>
			
			
			</tbody>
              <tr class="tdH">
	<td colspan="10" >&nbsp;</td>
</tr>                          
         
 <tr class="tdH" height="30" >
       <td align="center" colspan="9">
       <input type="button" id="ADD" value="ADD" onclick="add('0')" />
       <input type="button" id="Update" value="Update" disabled="disabled"  onclick="add('1')"/>
       <input type="button" id="Delete" value="Delete" disabled="disabled"  onclick="delvalues()" />       
       </td>

       </tr>

  </table>
          
     <table width="90%" border="1" align="center">    
      <tr height="30" class="tdH">
       <td width="10%" align="center">Select</td>
      <td width="20%" align="center">ECS Trans Date</td>
      <td width="10%" align="center">Employee Id</td>
      <td width="20%" align="center">Adhoc bill Type Name</td>
      <td width="10%" align="center">ECS Amount</td>
      <td width="10%" align="center">Remarks</td>
      
       </tr>
       <tbody id="grid" class="table">
       
       </tbody>
      </table>
   
     
      
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">


      <tr class="tdH">
      <td >
          <div align="center">
      <input type="button" name="CmdAdd" value="Submit " id="CmdAdd"  onclick="callserver('addvalues')"/>
        <input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearAll()" style="width: 111px"/>
         <input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/>
      </div>
      </td>
      </tr>
     
      </table>
    
     
    </form></body>
</html>
        