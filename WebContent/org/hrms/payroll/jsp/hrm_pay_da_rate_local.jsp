<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <script type="text/javascript" src="../script/hrm_pay_da_rate_local.js"></script>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
     <script type="text/javascript"  src="../script/CalendarControl_deput.js"></script>
   <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
   
    
    <title>DA Rate Details</title>
    <script>
    
    
   function Report(){
	//alert("Draft");

    var yer=document.hrm_pay_da_rate.output.value;
    //alert(yer);
	document.hrm_pay_da_rate.action="../../../../hrm_pay_da_rate?output="+yer;
    document.hrm_pay_da_rate.method="POST";
    document.hrm_pay_da_rate.submit();

}
    
    </script>
  </head>
  <body  onload= "callServer('Get','null')">
  <%
   Connection connection=null;
  Connection con=null;
    PreparedStatement statement=null;
    PreparedStatement ps=null;
    Statement stmt=null;
    ResultSet  rs1=null;
        ResultSet  rs=null;
     ResultSet rset=null;
     ResultSet rset1=null;
      ResultSet results=null;
                 String bp_no="",bp_date="",effect_from="",effect_to="";
                 int daslno=0,darate=0;
     int auto_no=0;
	 
	        try
	                  {
	        	 LoadDriver driver = new LoadDriver();
	     		con=driver.getConnection();
	              try
	              {
	                statement=con.prepareStatement("select OTHER_DEPT_ID from HRM_MST_OTHER_DEPTS");
	                //connection.clearWarnings();
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           }
	          catch(Exception e1)
	          {
	             System.out.println("Exception in openeing connection:"+e1);
	          }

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
            ps.close();
            ps=con.prepareStatement("SELECT mst.DA_RATE_SLNO, " 
+"  BP_NO, " 
+"  BP_DATE, " 
+"  DA_RATE, " 
+"  effect_from, " 
+"  effect_to " 
+"FROM " 
+"  (SELECT MAX(DA_RATE_SLNO) AS DA_RATE_SLNO FROM HRM_PAY_DA_RATE_MST " 
+"  )mst " 
+"JOIN " 
+"  (SELECT DA_RATE_SLNO, " 
+"    BP_NO, " 
+"    TO_CHAR(BP_DATE,'dd/MM/YYYY') as BP_DATE, " 
+"    DA_RATE, " 
+"    TO_CHAR(DATE_EFFECTIVE_FROM,'dd/MM/YYYY') AS effect_from, " 
+"    TO_CHAR(DATE_EFFECTIVE_TO,'dd/MM/YYYY')   AS effect_to " 
+"  FROM HRM_PAY_DA_RATE_MST " 
+"  )det " 
+"ON det.DA_RATE_SLNO=mst.DA_RATE_SLNO");         
            rset=ps.executeQuery();
                 if(rset.next()) 
                 {
      
                    daslno=rset.getInt("DA_RATE_SLNO");
                    bp_no=rset.getString("BP_NO");
                    bp_date=rset.getString("BP_DATE");
                    effect_from=rset.getString("effect_from");
                    effect_to=rset.getString("effect_to");
                    darate=rset.getInt("DA_RATE");
                    System.out.println("daslno:"+daslno);
                       System.out.println("bp_no:"+bp_no);
                    System.out.println("bp_date:"+bp_date);
                    System.out.println("effect_from:"+effect_from);
                    System.out.println("effect_to:"+effect_to);
                    System.out.println("darate:"+darate);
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
  <form name="hrm_pay_da_rate" id="hrm_pay_da_rate">
      <table cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
        <tr>
          <td colspan="2" class="tdH">
            <div align="center">
              <strong>DA Rate Details</strong>
            </div></td>
        </tr>
        <tr class="table">
            <td >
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
	<td colspan="5" >DA Details</td>
</tr>
        <tr>
          <td class="table">DA Rate Sl.No</td>
          <td class="table">
            <input type="text" name="da_slno" maxlength="3" 
                   id="da_slno"  size="4"  readonly="readonly" value=<%=daslno%>></input> 
                    
                   
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding No</td>
          <td class="table">
            <input type="text" name="board_pro" size="50" maxlength="50" value=<%=bp_no %>
                   id="board_pro" readonly="readonly""/>
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding Date</td>
          <td class="table">
           <input type="text" name="board_pro_date" id="board_pro_date" maxlength="10" size="11" value=<%=bp_date%> readonly="readonly"/>
			
          </td>
        </tr>
         <tr>
          <td class="table">DA Rate</td>
          <td class="table">
            <input type="text" name="da_rate" size="3" maxlength="2" value=<%=darate %>
                   id="da_rate"  readonly="readonly""/>    %
          </td>
        </tr>
        
        
         <tr>
          <td class="table">Date Effective From</td>
          <td class="table">
           <input type="text" name="date_from" id="date_from" maxlength="10" size="11" readonly="readonly" value=<%=effect_from%> ></input>
			
          </td>
        </tr>
        
        
        
         <tr>
          <td class="table">Date Effective To</td>
          <td class="table">
            <input type="text" name="date_to" id="date_to" maxlength="10" size="11" readonly="readonly" value=<%=effect_to%>></input>
			
          </td>
        </tr>
       
                 <tr>
          <td class="table">Regular Bill Effect</td>
          <td class="table">Year 
              <input type="text" name="billyear" size="6" maxlength="4" value=<%=Curr_Year %>
                   id="billyear"  onkeypress="return numbersonly1(event,this);"/> &nbsp; &nbsp; &nbsp; Month
          <select name="billmonth" id="billmonth"><option value="0">--Select--</option>
        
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
												<option value="12">December</option></select>
          
          </td>
        </tr>
                 <tr>
          <td class="table">Remarks</td>
          <td class="table">
            <textarea name="remarks"   cols="40" rows="3"    id="remarks" "></textarea>    
          </td>
        </tr>
        <tr>
          <td  class="table" colspan="2" align="center">
            <input type="button" name="Add" value="ADD" id="Add" onclick="callServer('Add','null')" style="width: 82px"/>
            <input type="button" name="Update" value="UPDATE"
                   id="Update" onclick="callServer('Update','null')" disabled/>
            <input type="button" name="Delete" value="DELETE"
                   id="Delete" onclick="callServer('Delete','null')" disabled/>
             <input type="button" name="Validate" value="VALIDATE"
                   id="Validate" onclick="callServer('Validate','null')" disabled style="width: 84px"/>
      
            <input type="button" name="clear" value="CLEAR"
                   id="clear" onclick="clearAll()" style="width: 99px"/>
          </td>
        </tr>
      </table>
      <table cellspacing="3" cellpadding="2" border="1" width="75%"
             align="center" >
        <tr>
          <td class="table">Existing Details</td>
        
         <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          </tr>
      </table>
      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>DA Rate<br>Sl.No</th>
          <th>
            B.P <br>No</th>
          <th>B.P <br>Date
            </th>
               
          <th>DA Rate</th>    
           <th>Date From</th>    
            <th>Date To</th>    
              <th>REG Bill Year</th>    
                <th>REG Bill Month</th>    
          </tr>
          <tbody id="tblList" class="table">
     
            </tbody>
            <tr>
         <td colspan="9" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>	 
          
      </table>
      <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
       
      </table>
     
    </form></body>
</html>
