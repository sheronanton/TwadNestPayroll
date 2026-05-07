<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Local Institution Branch Master</title>
  
 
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
	src="../script/local_institution_branch.js"></script>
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
  <form name="lpc_issued_details" id="lpc_issued_details" action="../../../../Pay_LPC_issued_details" method="post">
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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
                 ps=con.prepareStatement("select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=? and accounting_unit_id not in (5,6,999)" );        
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
                <strong>Local Institution Branch Master</strong>
              </div>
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
	<td colspan="2" ><u>Local Institution Branch  Details</u></td>
</tr>



<tr  class="table">
	<td align="left">Institution category</td> 
	<td align="left"><select id="categoryname" name="categoryname"  onchange="getInstitution()" >
	<option value="" >--Select--</option>
	<%String query="select INSTN_CATEGORY_CODE,INSTN_CATEGORY from HRM_PAY_INSTN_CATEG_MST where PROCESS_FLOW_STATUS_ID='FR' ";
	try
	{ 
	ps=con.prepareStatement(query);
 results=ps.executeQuery();
 while(results.next()) 
 {%>
	<option value="<%=results.getString("INSTN_CATEGORY_CODE") %>"><%=results.getString("INSTN_CATEGORY") %></option><%}}
	catch(Exception e)
	{
	e.printStackTrace();
	}
	 %> </select></td>
</tr>
<tr  class="table">
	<td align="left">Institution Name</td> 
	<td align="left"><select id="institutionName" name="institutionName" onchange="getInst_branches()">	 <option value="0">--Select </option></select></td>
</tr>
 
          <tr><td colspan="3"><table width="100%" border="1"> <tr class="tdH">              
               
                  <td width="20%" align="left" valign="top" colspan=2 >Available Branches </td>
                  <td width="9%" rowspan="2" align="center" >
                  <input type="button" name="Button" value="&gt;" style="width:30px;" onclick="moveSelected(document.getElementById('available_branches'),document.getElementById('select_branches'))">
                  <br>
                  <input type="button" name="Submit2" value="&gt;&gt;" style="width:30px;" onclick="moveAll(document.getElementById('available_branches'),document.getElementById('select_branches'))">
                  <br>
                  <input type="button" name="Submit3" value="&lt;" style="width:30px;" onclick="moveSelected(document.getElementById('select_branches'),document.getElementById('available_branches'))">
                  <br>
                  <input type="button" name="Submit4" value="&lt;&lt;" style="width:30px;" onclick="moveAll(document.getElementById('select_branches'),document.getElementById('available_branches'))">
                 <br></td>
                  <td width="24%" align="left" valign="top" ><label>Selected Branches </label></td>
               </tr>
               <tr class="tdH">
                 <td width="20%" align="center" valign="top" colspan=2>&nbsp;&nbsp;<select style="width: 250px" onChange="testFunction1(this.selectedIndex)" name="available_branches" id="available_branches" size="10" multiple >
                 </select>&nbsp;&nbsp;</td>
                 <td align="center" valign="top" >&nbsp;&nbsp;<select name="select_branches" id="select_branches" size="10" multiple style="width: 250px" onChange="testFunction(this.selectedIndex)">
                 </select>&nbsp;&nbsp;</td>
               </tr></table></td></tr>
 

           </table>
           
           
  
    
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" class="table">    
   
  
  
   
   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Submit" id="CmdAdd" onclick="frmrolesubmit()" /> <input type="button" name="validate" value="Validate" id="validate" onclick="frmrolevalidate()"/> <input
			type="button" name="CmdClear" value="Clear" id="CmdClear"
			onclick="clearAll()" />  <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
			<!--  <input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('Validate','null')" />-->
</td>
</tr>

</table>
<!--  <table border="1" width="100%">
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
            <td colspan="2" class="tdH" align="center"><input type="submit" value="Report" >
            <input type="button" id="cmdcancel" name="cancel" value="Cancel" onclick="self.close();"> </td>
          </tr>
                </table>--> 
             
          
       <%}
       catch(Exception e)
       {
       e.printStackTrace();
       } %>




       </form>
       </body>
       </html>   
