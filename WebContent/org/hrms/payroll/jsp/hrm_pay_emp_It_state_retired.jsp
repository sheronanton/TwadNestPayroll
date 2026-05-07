<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
  
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Pay Slip Sub group wise Report</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../Library/scripts/jquery-1.3.2.min.js"></script>
	

	
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_pay_emp_it_statement_report_retired.js"></script>
<script type="text/javascript" src="../script/Hrm_Emp_monthly_earnings_Updation_JS.js"></script>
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
  </head>
 <body id="bodyid" onload="loadMonth_New()" >
 <br></br>
  
  <form id="loan_appl" name="loan_appl" method="post" action="../../../../hrm_pay_emp_IT_Statement_Report"   >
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
  
    
  
  
   
        <table cellspacing="2" cellpadding="2" border="1" width="60%" align="center">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">IT Statement - Report(RetiredEmployee)<strong> </strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="2" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td width="40%">
              <div align="left">Office ID</div>
            </td>
            <td >
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td >
              <div align="left">Office Name</div>
            </td>
            <td >
              <div align="left">
                <input type="text" name="offname" id="offname"
                       value="<%=oname%>" maxlength="30" size="40" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          
          

            <tr class="tdH">
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" >        Accounting Unit Code </td> 
	<td align="left" ><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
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
                         //   ps.setInt(2,empid);
                         //   ps.setInt(3,oid);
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




 <tr>
    <tbody>
	<tr class="tdH">
		<td  colspan="2"><strong> Financial Year Details</strong></td>
	</tr>
	
	<tr > 
		<td>Financial year for IT Statement </td>
		<td><select name="fin_year" id="fin_year" onchange="check_finyear()">
	
	<%
	System.out.println(year);
	if(month==4)
	{
	year=year+1;
	}
	for(int k=year;k>2011;k--)
	{
	System.out.println(i);
	String fin_yr=(k-1)+"-"+k;
		out.println("<option value="+fin_yr+">"+fin_yr+"</option>");	
	
	
	}
	
	
	 %>
	</select>
		</td>
	</tr>
	</tbody>
	<tr class="tdH">
		<td  colspan="2"><strong> Period Details</strong></td>
	</tr>
	
	
		<tr> 
		<td>From Year &amp; Month </td>
		<td id="frm_prd"> <%=year-1 %> - March 
		</td>
	</tr>
		<tr> 
		<td>TO Year &amp; Month </td>
		<td id="to_prd"><%=year %> - February
		</td>
	</tr>
	
	
	
	
	
          <tr><td >Report Type</td><td ><input type="radio" name="sub" id="group" onclick="hidefunction('subgroup');" checked>Division &nbsp;&nbsp;&nbsp;<input type="radio" name="sub" id="emp"  onclick="hidefunction('employee');">Employee</td></tr>
         <tbody id="tbody_emp" style="display:none">
          <tr class="tdH">
          
	<td colspan="2" >Employee  Details</td>
</tr>

<tr  class="table">
	<td align="left" > Employee Id</td> 
	<td align="left" >
		  <input type="text" name="eid" id="eid" maxlength="5" size="5"  onkeypress="return numbersonly1(event,this)" onblur="met2();"></input> <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="check();"></img>                        
	</td>
</tr>
<tr  class="table">
	<td align="left" > Employee Name</td> 
	<td align="left" >
		    <input type="text" name="ename" id="ename" disabled="disabled"></input>        
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" >Designation</td> 
	<td align="left" ><input type="text" id="edesg" name="edesg" disabled="disabled" /></td>
</tr>
</tbody>
<tbody id="paydetail">
           <tr class="tdH">
	<td  colspan="2"></td>
</tr>

<tr  class="table">
	<td align="left"  >Pay Bill group Id</td> 
	<td align="left" ><select size="1" name="pay_group_id" id="pay_group_id" onchange="getsubgroup();" >
                     
                 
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
                            System.out.println(rs.getString("PAY_BILL_GROUP_ID"));
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                        }
                   } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                
                
                %>
                    </select></td>
</tr>

<tr  class="table"  style="display:none">
	<td align="left" >Pay Bill Sub group Id</td> 
	<td align="left"><select size="1" name="pay_subgroup_id" id="pay_subgroup_id"   >
	<option value="">---select Paybill Sub Group Id--</option>
  
                    </select></td>
</tr>
 </tbody>

<tr>
<td colspan="2" align="center"><select name="output" id="output">
		<option value="EXCEL">Excel</option>
		
		</select>
		<input type="hidden" name="ptype" id="ptype"></input>		<input type="button" name="print" value="Download" onclick="check_values('p');" id="Print"/>
		 <input type="button" name="view" value="View"  onclick="check_values('v');" style="display:none">
		<input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="location.reload(true)" style="width: 111px"/>
		 <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
	</tr>



 

</table>




</form>
          
       




      
       </body>
       </html>   
