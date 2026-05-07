<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252" />
<script type="text/javascript" src="../script/HRM_Pay_Emp_bank_acct_det.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
<script type="text/javascript">
function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
function Report(){
	//alert("Draft");
    var yer=document.CadreForm.output.value;
    //alert(yer);
	document.CadreForm.action="../../../../HRM_Pay_Emp_Element_Cfg?output="+yer;
    document.CadreForm.method="POST";
    document.CadreForm.submit();
}
</script>

<title>Employee Pay Element Configuration Details</title>
</head>
<body >
<%
 int  oid=0,unit_id=0,i=0;
  int acc_for[]=new int[5];
   int acc_off_id=0;
    HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    int empid=empProfile.getEmployeeId();
  String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
  String olname="",olevelid=""; 
  String ownature="",unit_name="";
 String user_id="twad"+empid;
  Connection con=null;
    ResultSet rs=null,results=null;
    PreparedStatement ps=null;
     try
  {
           // System.out.println("hiiiiiiiiiiiiiiiiiiiiiiiiii");
             ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rs1.getString("Config.DSN");
            String strhostname=rs1.getString("Config.HOST_NAME");
            String strportno=rs1.getString("Config.PORT_NUMBER");
            String strsid=rs1.getString("Config.SID");
            String strdbusername=rs1.getString("Config.USER_NAME");
            String strdbpassword=rs1.getString("Config.PASSWORD");
           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
           ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection 
           Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
             System.out.println("connected");
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }

     String dateStr="";
  try{

	// HttpSession session1=request.getSession(false);
	    // UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    DateFormat dateFormat= new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date= new java.util.Date();
       dateStr= dateFormat.format(date);

 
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
  
    }
    catch(Exception e)
    {
    e.printStackTrace();
    }
   
  %>
<form name="CadreForm" id="CadreForm" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="89%"
	align="center">
	<tr>
		<td colspan="7" class="tdH">
		<div align="center"><strong>Employee Bank Account Details</strong></div>
		</td>
	</tr>
	<tr class="table">
            <td colspan="7" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="4">
              Office ID
            </td>
            <td colspan="3">
        
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
         
            </td>
          </tr>
          <tr class="table">
            <td colspan="4">
             Office Name
            </td>
            <td colspan="3">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
           
            </td>
          </tr>
          
          
            <tr class="tdH">
	<td colspan="7">Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="4">        Accounting Unit Code </td> 
	<td align="left" colspan="3"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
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
	<td align="left" colspan="4">Accounting For Office Code</td> 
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



 <tr class="table" >
                  <td colspan="4">
                    <div align="left">
                     Pay Bill Group
                    </div>
                  </td>
                  <td colspan="3">
                    <div align="left">
                      <select name="PAY_BILL_GROUP_ID" id="PAY_BILL_GROUP_ID">
                    
                                   <%
                    
                    try{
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
                       
                            // used to load the bank details for the first office of combo box
                        while(rs.next())
                        {
                            
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                   
                    }
                } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                
%>         
                    </select>
                    </div>
                  </td>
                </tr>
                
                
            <tr class="tdH">
	<td colspan="7" ></td>
</tr>

          
          
          <tr class="table">
            <td colspan="7" class="tdH">
              <div align="left">Employee Details</div>
            </td>
          </tr>
          <tr class="table">
                  <td colspan="4">
                   Employee ID
                  </td>
                  <td colspan="3">
                      <input type="text" name="emp_id" id="emp_id" maxlength="5" size="5" onblur="met();" 
                             onkeypress="return numbersonly1(event,this);"/>
                              <img src="../../../../images/c-lovi.gif" name="em_ids" width="20" height="20" alt="empList" onclick="servicepopupSR();">
                  </td>
                </tr>
                <tr class="table">
                  <td  colspan="4">
                    
                      <font color="#808080">Employee Name</font>
                   
                  </td>
                  <td colspan="3">
                   
                      <input type="text" name="emp_name" id="emp_name"
                             style="background-color: #ffffff"
                             maxlength="60" size="40" disabled="disabled"/>
                   
                  </td>
                </tr>
          <tr class="table">
            <td colspan="4">
              <font color="#808080"> Designation</font>
            </td>
            <td colspan="3">
             
                <input type="text" name="designation" id="designation"
                              size="30" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
              
            </td>
          </tr>
          <tr class="table">
            <td colspan="4">
              <font color="#808080">Pay Band</font>
            </td>
            <td colspan="3">
             
                <input type="text" name="Pay_Band" id="Pay_Band"
                              size="30" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
              
            </td>
          </tr>
          <tr class="table">
            <td colspan="4">
              <font color="#808080">Grade Pay</font>
            </td>
            <td colspan="3">
             
                <input type="text" name="Grade_Pay" id="Grade_Pay"
                              size="30" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
              
            </td>
          </tr>
          <tbody style="display:none">
	<tr >
		<td colspan="7" class="tdH">
		Configuration Details
		</td>
	</tr>
	  <tr class="table">
                  <td colspan="4">
                    <div align="left">Salary Type</div>
                  </td>
                  <td colspan="3">
                    <div align="left">
                    <select name="SALARY_TYPE_CODE" id="SALARY_TYPE_CODE">
                    <option value="0">Select Salary Type</option>
                   <%
                   try{
                     ps=con.prepareStatement("select SALARY_TYPE_CODE,SALARY_TYPE_DESC from HRM_PAY_SALARY_TYPES_MST where PROCESS_FLOW_STATUS_ID='FR'" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 %>
                  <option value="<%=rs.getString("SALARY_TYPE_CODE") %>"><jsp:expression>rs.getString("SALARY_TYPE_DESC") </jsp:expression></option>
                <%
                 }
                 rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    }  %>
                    </select>
                             
                    </div>
                  </td>
                </tr>
                
               
                <tr class="table" style="display:none">
                  <td colspan="4">
                    <div align="left">
                   Vehicle Accounting Applicable
                    </div>
                  </td>
                  <td colspan="3">
                    <div align="left"><input type="radio" value="Y"  name="VEHICLE_ACCT_APPLICABLE" id="VEHICLE_ACCT_APPLICABLE"/>Yes
                     <input type="radio" value="N" name="VEHICLE_ACCT_APPLICABLE" id="VEHICLE_ACCT_APPLICABLE" checked="checked"/>No
                    </div>
                  </td>
                </tr>
                <tr class="table" style="display:none">
                  <td colspan="4">
                    <div align="left">
                     Scheme Accounting Applicable
                    </div>
                  </td>
                  <td colspan="3">
                    <div align="left">
                     <input type="radio" value="Y"  name="SCHEME_ACCT_APPLICABLE" id="SCHEME_ACCT_APPLICABLE"/>Yes
                     <input type="radio" value="N" name="SCHEME_ACCT_APPLICABLE" id="SCHEME_ACCT_APPLICABLE" checked="checked"/>No
                    </div>
                  </td>
                </tr>
                 <tr class="table" style="display:none">
                  <td colspan="4">
                    <div align="left">
                    Date Effective From
                    </div>
                  </td>
                  <td colspan="3">
                    <div align="left">
                     <input type="text" class="cal" name="date" id="date" onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
                     <img src="../../../../images/calendr3.gif" name="cutDate" id="cutDate" onclick="showCalendarControl(document.getElementById('date'));" alt="Show Calendar"/>
                     (<font color="red">DD/MM/YYYY</font>)</div>
                  </td>
                </tr>
                </tbody>
                <tr>
		<td colspan="7" class="tdH">
	Bank Account Details
		</td>
	</tr>
                <tr class="table"><td colspan="4">Bank Name </td>
<td colspan="3"><select name="bankName" id="bankName"  onchange="getdistrict();">
<option value="">--select--</option>
<%
try{
	Statement st = con.createStatement();

/* String sql=" select distinct  BANK_ID,BANK_NAME from (select BANK_ID,BANK_NAME from HRM_PAY_GLOBAL_BANK_MST) a "+
" left outer join (select BANK_ID as bid from hrm_pay_local_bank_mst where PROCESS_FLOW_ID='FR'and accounting_unit_id=?) b  on a.BANK_ID=b.bid ";*/
String sql="SELECT mst.bank_id as bankid,bank_name  " 
+"FROM " 
+"  (SELECT bank_id FROM hrm_pay_local_bank_mst WHERE accounting_unit_id="+unitid1+" and PROCESS_FLOW_ID='FR'" 
+"  )mst " 
+"JOIN " 
+"  (SELECT bank_id,bank_name FROM hrm_pay_global_bank_mst " 
+"  ) bank " 
+"ON mst.bank_id=bank.bank_id";

 System.out.println("------------"+sql);
ResultSet result = st.executeQuery(sql);
while (result.next()) {
System.out.println("------------");
	 %>
	 <option value="<%=result.getString("bankid") %>"><%=result.getString("bank_name") %>
	 <%
	 }}catch(Exception e)
	 {
	 }%>
</select></td>
</tr>
<tr class="table"><td colspan="4">District </td>
<td colspan="3"><select name="district" id="district" onchange="getSlab_Master()" >
<option value="">--select--</option>

</select></td>
</tr>
<tr class="table"><td colspan="4">Branch Name </td>
<td colspan="3"><select name="branchName" id="branchName" >
<option value="">--select--</option>

</select></td>
</tr>
<tr><td colspan="4">Account Type</td><td colspan="3"><input type="radio" name="accType" value="Savings Account" checked>Savings Account &nbsp;
<input type="radio" name="accType" value="current Account">Current Account</td></tr>
<tr class="table"><td colspan="4">Account No </td>
<td colspan="3"><input type="text" name="accountNo" id="accountNo" onkeypress="return numbersonly1(event,this);" size="25%" maxlength="16"/></td>
</tr>
<tr class="table"><td colspan="4">Pan No</td>
<td colspan=3><input type="text" name="panNo" id="panNo" size="25%" maxlength="10"/></td></tr>

<tr class="table">
		<td colspan="4">
		<div align="left">Date effective from <font color="#e70000"> </font>(dd/mm/yyyy)
		<font color="#e70000">*</font></div>
		</td>
		<td colspan="3">
		<div align="left"><input type="text" name="dateofreq"
			id="dateofreq" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "			
onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"
			
                       />
		<img id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.CadreForm.dateofreq);"
			alt="Show1 Calendar"></img> (<font color="red">DD/MM/YYYY</font>)</div>
		</td>
	</tr>
	<tr>
		<td colspan="7" class="tdH"><center><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<!-- <input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled />  -->
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /><input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close()"/></center></td>
	</tr>

	
	<tr style="display:none">

		<td class="tdH" colspan="7">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excle</option>
		<option value="html">Html</option></select>&nbsp;&nbsp;&nbsp;<input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/>&nbsp;&nbsp;&nbsp;</div>
		</td>
	</tr>
</table>

</form>
</body>
</html>