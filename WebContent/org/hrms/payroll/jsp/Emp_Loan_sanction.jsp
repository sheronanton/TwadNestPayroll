<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Loan Sanctioning and Recovery Details</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

   <script type="text/javascript"
	src="../script/CalendarControl.js"></script>
    
<script type="text/javascript"
	src="../../../Library/scripts/checkDate.js"></script>
	<script type="text/javascript"
	src="../script/Emp_Loan_sanction.js"></script>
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
 <body id="bodyid" >
  <form name="loanSactionForm" id="loanSactionForm" action="../../../../Pay_emp_loan_sanction" method="post">
      <%
       Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
  try{
   
    Connection connection=null;
    ResultSet results=null;
    ResultSet results1=null;
    ResultSet results2=null;
  try
  {
            ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  //**************To Show the Impound Types************
  ArrayList impoundTypes_list=new ArrayList();  
  ArrayList impoundTypes_desc_list=new ArrayList();
 try{
 ps=con.prepareStatement("select impound_type_id,impound_type_desc from HRM_GPF_MST_IMPOUND_TYPES " );
 results=ps.executeQuery();
 while(results.next()) 
 {
	  	impoundTypes_list.add(results.getString("Impound_type_id"));
		impoundTypes_desc_list.add(results.getString("impound_type_desc"));
 }
 results.close();
 ps.close();
 }
 catch(Exception e){
	 System.out.println("Exception in connection...."+e);
 }
 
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
        
        
                try{
                 ps=con.prepareStatement("select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );        
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 while(results.next()) 
                 {
                    unit_id=results.getInt(1);
                    unitid.add(results.getString(1));
                    unit_name=results.getString(2);
                    unitname.add(results.getString(2));
                    System.out.println("unit_name ::"+unit_name);
                    
                  }
            results.close();
            ps.close();
               
            }
    catch(SQLException e)
    {
        System.out.println(e);
        e.printStackTrace();
    }
  finally
	 {
	 }
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
ArrayList records=new ArrayList();
Integer no_of_fields=0;
int accId=0,Ac_mnth=0,Ac_year=0,officeId=0;
String file_type="";

if(request.getParameter("unit_name")!=null)
accId=Integer.parseInt(request.getParameter("unit_name"));
if(request.getParameter("ac_month")!=null)
Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
if(request.getParameter("ac_year")!=null)
Ac_year=Integer.parseInt(request.getParameter("ac_year"));
if(request.getParameter("file_type")!=null)
file_type=request.getParameter("file_type");

if(request.getParameter("ac_month")!=null)
    officeId=Integer.parseInt(request.getParameter("txtOffId"));
System.out.println("accId"+accId+"offId"+officeId+"month"+Ac_mnth+"year"+Ac_year);


String acMonth=(String)session.getAttribute("acmonth");
String acYear=(String)session.getAttribute("acyear");
String unit=(String)session.getAttribute("unit");
if(acMonth!=null){
	%>
	<script type="text/javascript">
	function che(){
	alert(document.getElementById("fin_year").value);
	getAccountUnit();
	selectActMonthByActYear();
	seltest();
	}
	
	
function seltest(){
	
	
	yearlen=document.Hrm_TransJoinForm.ac_year.length;
	monthlen=document.Hrm_TransJoinForm.ac_month.length;
	for(i=0;i<yearlen;i++)
	{
		if(document.Hrm_TransJoinForm.ac_year[i].value=='<%=acYear%>')
		{
			document.Hrm_TransJoinForm.ac_year[i].selected='selected';
		}
	}

	for(i=0;i<monthlen;i++)
	{
		if(document.Hrm_TransJoinForm.ac_month[i].value=='<%=acMonth%>')
		{
			document.Hrm_TransJoinForm.ac_month[i].selected='selected';
		}
	}
	getAccountUnit();
	len=document.Hrm_TransJoinForm.unit_name.length;
	
	for(i=0;i<len;i++)
	{
		if(document.Hrm_TransJoinForm.unit_name[i].value=='<%=unit%>')
		{
			document.Hrm_TransJoinForm.unit_name[i].selected='selected';
		}
	}

	
	
	
}
	
	
	
	</script>
<%}
//session.setAttribute("acmonth",null);
//session.setAttribute("acyear",null);
//session.setAttribute("unit",null);

%>
 
  
    <input type="hidden" id="acm" value="<%=acMonth%>" >
    <input type="hidden" id="acy" value="<%=acYear%>" >
    <input type="hidden" id="uc" value="<%=unit%>" >
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="100%" >
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Loan Sanctioning and Recovery Details</strong>
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="2">
              <div align="left">Office Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office ID</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Name</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          
          
          <tr class="table">
          <td>
              <div align="left">Accounting Unit</div>
            </td>
            <td>
              <div align="left">
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" value="<%=unit_id %>" disabled="disabled" />
                     <input type="text" name="unit_name" id="unit_name" value="<%=unit_name %>" size="30" disabled="disabled">        
              </div >
            </td>
            </tr>
            <tr class="tdH">
	<td colspan="2" ><u>Employee Details</u></td>
</tr>


<tr  class="table">
	<td align="left">Employee Id</td> 
	<td align="left"><input type="text" name="txtEmployeeid" id="txtEmployeeid"  maxlength="5" size="5"  onblur="met();" /> 
	<img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"></img></td>
</tr>
<tr  class="table">
	<td align="left">Employee Name</td> 
	<td align="left"><input type="text" id="emp_name" name="emp_name" disabled="disabled" /></td>
</tr>
<tr  class="table">
	<td align="left">Designation</td> 
	<td align="left"><input type="text" id="desg_name" name="desg_name" disabled="disabled" /></td>
</tr>
            <tr class="tdH">
	<td colspan="2" ><u>Loan Sanction Details</u></td>
</tr>

<tr  class="table">
	<td align="left">Loan Sanction serial No</td> 
	<td align="left"><input type="text" id="sid" size="4" disabled="disabled" />(System Generator) </td>
</tr>
<tr class="table">
            <td>
            
            
              <div align="left">Loan Type ID</div>
            </td>
            <td>
             
              
                <select name="recType" id="recType" onchange="viewDetails()">
                 <option value="">--select--</option>
<%
try{
	Statement st = con.createStatement();

String sql="select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE in ('RCP','RCI')";
 System.out.println("------------"+sql);
ResultSet result = st.executeQuery(sql);
while (result.next()) {
System.out.println("------------");
	 %>
	 <option value="<%=result.getString("PAY_ELEMENT_ID") %>"><%=result.getString("PAY_ELEMENT_NAME") %>
	 <%
	 }
	 }catch(Exception e)
	 {
	 e.printStackTrace();
	 }
	}catch(Exception e)
	 {
	 e.printStackTrace();
	 }%>
                </select>
                
              
            </td>
          </tr>

<tr  class="table">
	<td align="left">Sanctioned Proceedings No</td> 
	<td align="left"><input type="text" id="preceedingNo"  name="preceedingNo" /></td>
</tr>


 <tr class="table">
            <td>
              Sanctioned Proceedings Date
            </td>
            <td>
             <div align="left"><input type="text" name="dateofreq"
			id="dateofreq" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);" 
			
                       />
		<img id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.loanSactionForm.dateofreq);"
			alt="Show Calendar"></img></div>
            </td>
          </tr>


<tr  class="table">
	<td align="left">Loan Amount</td> 
	<td align="left">
		<input type="text" id="loanAmount" name="loanAmount" onkeypress="return numbersonly1(event,this);" maxlength="7" />  
                         
	</td>
</tr>
<tr class="tdH">
	<td colspan="2" ><u>Recovery Details</u></td>
</tr>
<tr>
<td colspan="2">Installment</td></tr>
<tr class="table">
<td colspan="2" ><table border="1" width="100%"><tr class="table" align="center"><th>NO</th><th>Amount</th><th>Period</th></tr>
<tr align="center"><td align="left">
		1
                         
	</td><td align="left">
		<input type="text" name="amount1" onkeypress="return numbersonly1(event,this);" maxlength="7"/>  
                         
	</td><td align="left">
		<input type="text" name="period1" onkeypress="return numbersonly1(event,this);" maxlength="3"/>  
                         
	</td></tr>
	<tr align="center"><td align="left">
		2
                         
	</td><td align="left">
		<input type="text" name="amount2" onkeypress="return numbersonly1(event,this);" maxlength="7"/>  
                         
	</td><td align="left">
		<input type="text" name="period2" onkeypress="return numbersonly1(event,this);" maxlength="3"/>  
                         
	</td></tr>
	<tr align="center"><td align="left">
		3
                         
	</td><td align="left">
		<input type="text" name="amount3" onkeypress="return numbersonly1(event,this);" maxlength="7"/>  
                         
	</td><td align="left">
		<input type="text" name="period3" onkeypress="return numbersonly1(event,this);" maxlength="3"/>  
                         
	</td></tr>
	</table> </td></tr>
	<tr  class="table">
	<td align="left">Recovery Starting Year & Month</td> 
	<td align="left">
		<input type="text" id="recYear" name="recYear" onkeypress="return numbersonly1(event,this);" maxlength="4"/>&nbsp;&nbsp;
                Month : 
                <select name="recMonth" id="recMonth" >
                <% String month []= {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Nov","Dec"};
                for(int i=0;i< month.length;i++){%>
                <option value="<%=i %>"><%=month [i] %></option>
                <%} %>
                </select>
                         
	</td>
</tr>


<tr  class="table">
<td >Remarks</td><td> <textarea id="remarks" name="remarks" cols="30" rows="5" ></textarea> </td>
</tr>


           </table>
           
           
  
    
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" class="table">    
   
  
  
   
   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled />
			<input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('validate','null')" disabled/> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" />
			<!--  <input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('Validate','null')" />-->
</td>
</tr>

</table>
<table border="1" width="100%">
                  <tr>
                    <td colspan="2" class="tdH">Report Output Format</td>
                  </tr>
                  <tr>
                    <td colspan="2" class="table" align="left">
                      <div onclick="document.frmEmployeeDetailRep.optoutputtype[0].checked=true;"
                           style="cursor:hand">
                        <input type="radio" name="optoutputtype" value="pdf" checked ></input>PDF
                                                                         Format
                      </div>
                    </td>
                  </tr>
                  <tr>
                    <td colspan="2" class="table" align="left">
                      <div onclick="document.frmEmployeeDetailRep.optoutputtype[1].checked=true;"
                           style="cursor:hand">
                        <input type="radio" name="optoutputtype" value="excel"></input>EXCEL
                                                                         Format
                      </div>
                    </td>
                  </tr>
                  <tr>
                    <td colspan="2" class="table" align="left">
                      <div onclick="document.frmEmployeeDetailRep.optoutputtype[2].checked=true;"
                           style="cursor:hand">
                        <input type="radio" name="optoutputtype" value="html"></input>HTML
                                                                         Format
                      </div>
                    </td>
                  </tr>
                  <tr>
            <td colspan="2" class="tdH" align="center"><input type="submit" value="Submit" >
            <input type="button" id="cmdcancel" name="cancel" value="Cancel" onclick="self.close();"> </td>
          </tr>
                </table>
             
          
       




       </form>
       </body>
       </html>   
