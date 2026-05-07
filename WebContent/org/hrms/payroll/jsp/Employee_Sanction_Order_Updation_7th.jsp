

<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
        <%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>7th Pay Arrear Period Updation</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../script/Employee_Sanction_Order_Updation_7th.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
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

   <script type="text/javascript"
	src="../script/apprise-1.5.full.js"></script>
	 <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>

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
p {

font-family: Comic Sans MS,Verdana,Helvetica,sans-serif;
font-size: 14px;

font-weight: normal;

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
<script>
  var mxDate = new Date();
  var lastDay = new Date(mxDate.getFullYear(), mxDate.getMonth() + 1, 0);
	$(function() {
		$( "#arr_eff_from_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true,
			minDate:'01/05/2018',
			maxDate:new Date()
		});
		
	});
	
	$(function() {
		$( "#arr_eff_to_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true,
			minDate:'01/05/2018',
			maxDate:lastDay
		});
		
	});

	</script>
  </head>
  <%
  String bb="";
  	  Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  ResultSet rs=null;
  LoadDriver ld=new LoadDriver();
 connection= ld.getConnection();
 int unitid1=0;
 int acc_off_id=0;
  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    String user_id="twad"+empid;
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
           ps.close();
            ps=connection.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");       
                 ps.setInt(1,oid);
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
            ps=null;
            rs=null;
            ps=connection.prepareStatement("select max(DA_RATE_SLNO) as DA_RATE_SLNO,to_char(BP_DATE,'dd/mm/yyyy') as  BP_DATE ,rownum from HRM_PAY_DA_RATE_MST where rownum=1 group by to_char(BP_DATE,'dd/mm/yyyy'), rownum order by DA_RATE_SLNO desc");
            rs=ps.executeQuery();
            if(rs.next())
            {
            bb=rs.getString("BP_DATE");
            }
            System.out.println(bb);
  %>
  <body id="bodyid" onload="loadMonthda();">
  <!-- onload="call('get');" -->
  <br/>
  
  <form name="Hrm_Pay_Arrear_Sanction_Updation_7th" id="Hrm_Pay_Arrear_Sanction_Updation_7th" >
<input type="hidden" name="hidd" id="hidd" />
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="80%" align="center" style="border-collapse: collapse">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Employee Sanction Order Upadtion -7th Pay Arrear</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">
                Office Details
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td >
              <div align="left">
               Office ID
              </div>
            </td>
            <td >
              <div align="left">
              <input type="text" readonly="readonly" size="6" name="off_id"  value="<%=oid %>" class="disab" id="off_id" />
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td >
              <div align="left">
              Office Name
              </div>
            </td>
            <td >
              <div align="left">
              <input type="text" readonly="readonly" size="30" name="off_name" class="disab"  value="<%=oname %>" id="off_name" />
              </div>
            </td>
          </tr>
            <tr class="tdH">
            <td colspan="2">
              <div align="left">
              Account Details
              </div>
            </td>
            
          </tr>
            <tr class="table">
            <td >
              <div align="left">
            Account Unit ID
              </div>
            </td>
            <td ><input type="hidden" name="formstat" id="formstat" value="Add"/>
              <div align="left">
            <select size="1" name="unit_id" id="unit_id" tabindex="1"  >
                   
                      <%
                    
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=connection.prepareStatement(getWing);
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
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                rs=ps.executeQuery();
                                 if(rs.next())
                                 unitid1=0;
                                    unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs.close();
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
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
         
              </div>
            </td>
          </tr>
               <tr class="table">
            <td >
              <div align="left">
            Account For Office ID <font color="#e70000">*</font>
              </div>
            </td>
            <td >
              <div align="left">
             <select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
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
                    </select>
              </div>
            </td>
          </tr>
           <tr class="tdH">
            <td colspan="2">
              <div align="left">
            Employee  Details
              </div>
            </td>
            
          </tr>
          <tr class="table">
          <td> <div align="left">
          Employee Id <font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <input type="text"  size="10" name="Emp_id"   id="Emp_id" onblur="met_new();"/>
           </div>
          </td>
          </tr>
          
           <tr class="table">
          <td> <div align="left">
          Employee Name<font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <input type="text"  readonly="readonly" size="30" name="Emp_name"   id="Emp_name" class="disab"/>
           </div>
          </td>
          </tr>
          
           <tr class="table">
          <td> <div align="left">
         Desiganation <font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <input type="text"  readonly="readonly" size="30" name="Emp_Desig"   id="Emp_Desig" class="disab"/>
           </div>
          </td>
          </tr>
          
              
          
<%
                 
                    }catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    
                    
                    %>
            </select>
                    </div>
                  </td>
                </tr>
                 
                    
          <tr class="tdH">
            <td colspan="2">
              <div align="left">
            Sanction Order   Details
              </div>
            </td>
            
          </tr>
           <tr class="table">
          <td> <div align="left">
         7th Pay Arrear Sanction Id<font color="#e70000"></font></div>
          </td>
          <td> <div align="left">
          <%
       
           
           
           %>
          <input type="text"  size="10"  readonly="readonly"  name="apy_arr_sanc_id"   id="apy_arr_sanc_id" class="disab"/>(<font color="red">System Generated</font>)
           </div>
          </td>
          </tr>
        
       
            <tr class="table">
          <td> <div align="left">
          Sanction Proceding No<font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <input type="text"  size="25" name="sanc_procng_no"   id="sanc_procng_no" />
           </div>
          </td>
          </tr>     
          
            
            <tr>
           	<td  class="table">
              <div align="left">Arrear Sanction Proceding date</div>
            </td>
            <td colspan="1">
              <div align="left">
        <input type="text" name="arr_sanc_procng_date"
			id="arr_sanc_procng_date" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Hrm_Pay_Arrear_Sanction_Updation_7th.arr_sanc_procng_date,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)     
              </div>
            </td>
          </tr>  
          
           
           
           
           <tr class="table">
          <td> <div align="left">
          Purpose of Arrear pay<font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <input type="text"  size="30" name="purpose_arr_pay"   id="purpose_arr_pay" />
           </div>
          </td>
          </tr>    
          
            
            <tr>
           	<td  class="table">
              <div align="left">7th Pay Arrear Effective From Date</div>
            </td>
            <td colspan="1">
              <div align="left">
        <input type="text" name="arr_eff_from_date"
			id="arr_eff_from_date"  maxlength="10" readonly="readonly"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
             <!-- <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Hrm_Pay_Arrear_Sanction_Updation_7th.arr_eff_from_date,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)   
             -->  </div>
            </td>
          </tr>  
          
           
           <tr>
           	<td  class="table">
              <div align="left">7th Pay Arrear Effective To Date</div>
            </td>
            <td colspan="1">
              <div align="left">
        <input type="text" name="arr_eff_to_date"
			id="arr_eff_to_date" value="" maxlength="10" readonly="readonly"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
            <!-- <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.Hrm_Pay_Arrear_Sanction_Updation_7th.arr_eff_to_date,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)     
              --> </div>
            </td>
          </tr>  
           <tr class="table">
          <td> <div align="left">
          Report Title<font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <textarea   cols="40" rows="2" name="Remarks"   id="Remarks" ></textarea>
          
           </div>
          </td>
          </tr>   
                 
                <tr class="tdH">
                  <td  colspan="2">
                   <div align="center">
                    <input type="button" name="cmdsubmit" value="Submit"
                   id="cmdsubmit" onclick="Insert();" align="middle"/> 
                   <input type="button"  name="cmdupdate" value="Update"
                   id="cmdupdate" onclick="updation1();" align="middle"/> 
                   <input type="button" name="clear_n" value="Clear"
                   id="clear_n" onclick="clear1()" align="middle"/>
                   <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
                   </div>
                  </td>
                  
                </tr>
                	
        </table>


             <div id="pop1" class="parentDisable">
<table  id="popup">
<tr><td><a href="#" ><img src="loader.gif"></img></a></td></tr>
<tr><td><p><font color="red">Paybill pre-processing is being done now........ </font></p></td></tr>
</table>
</div>
             <div id="pop2" class="parentDisable">
<table  id="popup">
<tr><td><a href="#" ><img src="loader.gif"></img></a></td></tr>
<tr><td><p><font color="Green">Paybill processing is being done now........ </font></p></td></tr>
</table>
</div>
     
      </div>
    </form>
        
    </body>
</html>