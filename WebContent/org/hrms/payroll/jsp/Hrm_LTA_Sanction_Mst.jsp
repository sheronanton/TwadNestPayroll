<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>LTA Sanction Application</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
	
	<link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<script type="text/javascript" src="../../../../jquerycalendar/jquery.min1.js"></script>
<script type="text/javascript"  src="../../../../jquerycalendar/jquery-ui.min.js"></script>
	  <script type="text/javascript"
	src="../script/Hrm_LTA_Sanction_Mst.js"></script>
	 <script type="text/javascript"
	src="../script/com_payroll_script.js"></script>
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
	
	<script type="text/javascript">
	
	$(document).ready(function(){


		var datenew = new Date();
		datenew.setDate(datenew.getDate()-1);
		
		$( "#proceeding_Date" ).datepicker({
		    showOn: 'button',
	        buttonText: 'Show Date',
	        buttonImageOnly: true,
	        buttonImage: '../../../../images/calendr3.gif',
	        dateFormat: 'dd/mm/yy',
		        
		        beforeShow: function(){
			var dobDate='10/10/1900';
			  bD = dobDate.split('/');
			  if (bD.length == 3) {
			      var born = new Date(bD[2], bD[1] * 1 - 1, bD[0]);
			  }
			  $("#proceeding_Date").datepicker('option', 'minDate', born);
			},
			
			    changeMonth: true,
			    changeYear: true,
			    yearRange: "-100:+0",
			    selectWeek: true,
			    minDate:  $("#dob").val(),
			    maxDate: datenew,
			    
			    inline: true,
			    dateFormat: 'dd/mm/yy'

    
		

		});

	});
	
	</script>
  </head>
 <body id="bodyid" onload="show_grid();"  >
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
  
    
  
  
   
        <table border="1" width="80%" align="center">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Long Term Advance  Sanction Application </strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="2" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="">
              <div align="left">Office ID</div>
            </td>
            <td colspan="">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="">
              <div align="left">Office Name</div>
            </td>
            <td colspan="">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          
          

            <tr class="tdH">
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="">        Accounting Unit Code </td> 
	<td align="left" colspan=""><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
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
	<td align="left" colspan="">Accounting For Office Code</td> 
	<td align="left" colspan=""><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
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
   +"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES where OFFICE_STATUS_ID='CR' " 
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
	<td colspan="2" ></td>
</tr>






 <tr class="tdH">
	<td colspan="2" >Employee  Details</td>
</tr>

<tr  class="table">
	<td align="left" colspan=""> Employee Id</td> 
	<td align="left" colspan="">
		  <input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5"  onblur="emp_check();"></input> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="check();"></img>                        
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan=""> Employee Name</td> 
	<td align="left" colspan="">
		    <input type="text" name="emp_name" id="emp_name" readonly="readonly" size=40></input>        
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="">Designation</td> 
	<td align="left" colspan=""><input type="text" id="desg_name" name="desg_name" readonly="readonly" size=40/></td>
</tr>



<tr  class="table">
	<td align="left" colspan="">LTA Type</td> 
	<td align="left" colspan=""><select id="lta_type" name="lta_type" onchange="Load_pay_element(this.value)"><option value="">--Select Lta Type--</option>
	<%
	String sql="SELECT lta_code,lta_desc FROM hrm_lta_type_mst order by lta_desc";
	ps=con.prepareStatement(sql);
	rs=ps.executeQuery();
	while(rs.next())
	{
		%>
		<option value="<%=rs.getString("lta_code") %>"><%=rs.getString("lta_desc") %></option>
		<%
	}
	%>
	</select></td>
</tr>
<tr  class="table">
	<td align="left" colspan="">Pay Element </td> 
	<td align="left" colspan=""><select  name="pay_elements" id="pay_elements" >
	<option value="">---select Pay Element--</option>
  <%
  }
  catch(Exception e){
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
	<td align="left" colspan="">Sanction Proceeding No</td> 
	<td align="left" colspan=""><input type="text" id="proceeding_no" name="proceeding_no"  size=40/></td>
</tr>
<tr  class="table">
	<td align="left" colspan="">Sanction Proceeding Date </td> 
	<td align="left" colspan=""><input type="text" onkeypress="return dateseparator(event,this);"  id="proceeding_Date" name="proceeding_Date" maxlength="10"  size=10/></td>
</tr>
<tr  class="table">
	<td align="left" colspan="">Sanction Amount</td> 
	<td align="left" colspan=""><input type="text" id="sanction_amt" name="sanction_amt"  size=15/></td>
</tr>
<tr  class="table">
	<td align="left" colspan="">Sanction Office Id</td> 
	<td align="left" colspan=""><input type="text" id="sanction_office_id" name="sanction_office_id"  onblur="doFunction_office('office',this.value)" maxlength="5"  size=5/>
<img src="../../../../images/c-lovi.gif" onclick="jobpopup()" alt="" id="off_img" name="off_img"/></td>
</tr>

<tr  class="table">
	<td align="left" colspan="">Sanction Office Name</td> 
	<td align="left" colspan=""><input type="text" id="sanction_office_name" name="sanction_office_name" readonly="readonly" size=40/></td>
</tr>



   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Add" id="CmdAdd" onclick="callserver_action('add')"/>
			<input type="button" name="CmdUpdate"
			value="Update" id="CmdUpdate" disabled="disabled" onclick="callserver_action('update')"/>
			
			<input type="button" name="CmdDelete"
			value="Delete" id="CmdDelete" disabled="disabled" onclick="callserver_action('delete')"/>
			<input type="button" name="CmdValidate" style="display:none"
			value="Validate" id="CmdValidate" disabled="disabled" onclick="callserver_action('validate')"/>
			 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clear_one()"/> <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
		
</td>
</tr>

 <tr class="tdH">
      <td colspan="6" align="center"> <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
         <tr>
          <td class="table">Existing Para Details</td>
           <td class="table" style="width: 266px">
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>
      </td></tr>

<tr>
<td colspan="14">

<table width="100%">
          <tr class="tdH">
            <th id="select">
              Select 
            </th>
            <th>
           Emp ID
            </th>
            <th colspan="3">
           Emp Name
            </th>
            <th colspan="3">
           LTA Desc
            </th>
             <th>
           Sanc. Proc No
            </th>
            <th >
           Sanc. Proc Date</th>
            <th>
          Sanc. Amt
            </th>
            
            <th>
       Sanc. Office name
            </th>
            <th>
        Pay Element Name
            </th>
           
          </tr>
          <tbody id="grid"  class="table">

          </tbody>
          
          
        </table>

</td>

</tr>

 <tr>
         <td  class="tdH" colspan="6">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
</table>








</form>
          
       




      
       </body>
       </html>   
