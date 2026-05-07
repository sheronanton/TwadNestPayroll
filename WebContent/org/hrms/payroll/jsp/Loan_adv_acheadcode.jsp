<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>


<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
	
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
<script type="text/javascript" src="../script/Loan_adv_acheadcodejs.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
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
function Report()
{
	//alert("Draft");

    var yer=document.FrmAcheadcode.output.value;
	document.FrmAcheadcode.action="../../../../Loan_adv_acheadcode_servlet?output="+yer;
    document.FrmAcheadcode.method="POST";
    document.FrmAcheadcode.submit();

}
</script>

<title>Loan types and FAS Head of A/c limits </title>
</head>

<!-- onload="callServer('Get','null')" -->
<body onload="callServer('Get')"; >
<%
  
  Connection con=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  ResultSet rs=null;
  
  
  try
  {
  
            ResourceBundle rss=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rss.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rss.getString("Config.DSN");
            String strhostname=rss.getString("Config.HOST_NAME");
            String strportno=rss.getString("Config.PORT_NUMBER");
            String strsid=rss.getString("Config.SID");
            String strdbusername=rss.getString("Config.USER_NAME");
            String strdbpassword=rss.getString("Config.PASSWORD");

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
    //HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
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
           //COM_MST_OFFICES_VIEW
            ps=con.prepareStatement("SELECT aa.OFFICE_ID, " +
"  aa.office_name, " +
"  bb.ACCOUNTING_UNIT_ID " +
"FROM " +
"  (SELECT p.OFFICE_ID, " +
"    v.office_name " +
"  FROM HRM_EMP_CURRENT_POSTING p, " +
"    com_mst_offices_view v " +
"  WHERE EMPLOYEE_ID=? " +
"  AND v.office_id  = p.office_id " +
"  )aa " +
"LEFT OUTER JOIN " +
"  (SELECT * " +
"  FROM FAS_MST_ACCT_UNITS " +
"  WHERE accounting_unit_id NOT IN('999','5','6') " +
"  )bb " +
"ON aa.OFFICE_ID=bb.ACCOUNTING_UNIT_OFFICE_ID");
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                    oname=results.getString("office_name");
                    unit_id=results.getInt("ACCOUNTING_UNIT_ID");
                 
                 }
            results.close();
            ps.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>
<form name="FrmAcheadcode" id="FrmAcheadcode" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="90%"
	align="center">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>Loan Types and FAS Head of A/c Limits </strong></div>
		</td>
	</tr>
	
	 <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
            <td>
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" name="txtOffice_name" id="txtOffice_name" value="<%=oname%>" class="disab" readonly="readonly" style="width: 242px"> 
          </tr>   
          
           <tr>
            <td class="table">Accounting Unit ID </td>
            <td>
             <input type="text" name="ac_unit" id="ac_unit"   value="<%=unit_id %>"  class="disab" readonly="readonly" style="width: 242px">
          </tr>        
                  <tr><th class="tdH" colspan="2" align="left">Loan Details</th></tr>                 
      <tr class="table">
                  <td>
                    <div align="left">
                  Loan Type
                    </div>
                  </td>
                  <td>
                    <div align="left">
                    <select name="loantype" id="loantype">
                    <option value="0">---Select loan Type---</option>
                    <%try
                    {
                   ps=con.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR'");
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 %>
                  <option value="<%=rs.getString("LOAN_CODE") %>"><%=rs.getString("LOAN_DESC") %></option>
                 <%
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } %>
                    </select>    
                 </div>
                 </td>   
         </tr>  
          <tr class="table">
                  <td>
                    <div align="left">
                     Associated Credit  A/C
                    Head Code</div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtCredithead"  maxLength="6" onkeypress="return isNumberKey(event)" id="txtCredithead"  onblur="hesc()" size="" />
                      <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup();">
                    </div>
                  </td>
           </tr>
             <tr class="table">
                  <td>
                    <div align="left">
                     <div align="left">
                     Credit Head of A/C Description
                    </div></div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtCreditdesc"  id="txtCreditdesc" disabled="disabled" size="40"/>
                    </div>
                  </td>
           </tr>
           
            <tr class="table">
                  <td>
                    <div align="left">
                    Associated Debit  A/C
                    Head Code</div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtDebithead" id="txtDebithead" onkeypress="return isNumberKey(event)" maxLength="6" size="" onblur="hesc1()"/> 
                      <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup1();">
                    </div>
                  </td>
           </tr>
             <tr class="table">
                  <td>
                    <div align="left">
                    Debit Head of A/C Description
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtDebitdesc" id="txtDebitdesc" disabled="disabled" size="40"/>
                    </div>
                  </td>
           </tr>
           
             <tr>
           	<td  class="table">
              <div align="left">Effective From </div>
              
            </td>
            <td colspan="1">
              <div align="left">
                <input type="text" name="effectivefrom"
			id="effectivefrom" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);"
			onblur="check_dateformat(this)"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.FrmAcheadcode.effectivefrom);" alt="Show Calendar"/> 
            (<font color="red">DD/MM/YYYY</font>)   
              </div>
            </td>
          </tr>  
              <tr class="table">
                  <td>
                    <div align="left">
                     Remarks
                    </div>
                  </td>
                  <td>
                    <div align="left">
                    <textarea  name="txtRemarks" id="txtRemarks" maxLength="100" rows="3" cols="40" onkeypress="return noEnter(event)" ></textarea>                    
                    </div>
                  </td>
                </tr>    
                
	<tr>
		<td colspan="2" class="table"><center>
		<input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add')" />
			 
			<input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update')" disabled /> 
			
			<input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete')" disabled /> 
			
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></center></td>
	</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="90%"
	align="center">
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
<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="90%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Loan&nbsp;Type&nbsp;Description </th>
                 <th>Credit head of A/C</th>
                  <th>Debit head of A/C</th>
                  <th>Effective From</th>
                  <th>Remarks</th>
	</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
<tr>
         <td colspan="6" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
</tr>
</table>
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="90%"
	align="center">
	<tr>

		<td class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excle</option>
		<option value="html">Html</option></select> <input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/> 
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>

</form>
</body>
</html>