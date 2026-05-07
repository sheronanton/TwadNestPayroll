<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Journal Entry for GPF Missing credit/Debit</title>
  
 
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<!--   <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
 <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script> 
 <script type="text/javascript" src="../scripts/GPF_Subscription.js">  </script>
 <script type="text/javascript" src="../scripts/GPF_Missing_DB_CR.js">  </script>-->
  <script type="text/javascript" src="../scripts/GPF_Missing_DB_CR_validation.js">  </script>
   <script type="text/javascript"  src="../../../../../Library/scripts/checkDate.js"></script>
        <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
  </head>
 <body id="bodyid" onload="selectMonth()" >
  <form name="GPF_missing_cr_db_validation" id="GPF_missing_cr_db_validation">
  <%Connection con=null; 
  String slipyear="";
 
      
       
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

         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());

  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  System.out.print("Check2---------------");
  %>
  
      <!-- OFFICE DETAILS -->
      <% 
      
    ArrayList unitid=new ArrayList();
    ArrayList unitname=new ArrayList();
    ArrayList fin_year_lst=new ArrayList();
    fin_year_lst=r.getSlipYear_basecuryear();
    HttpSession session=request.getSession(false);
    UserProfile 
empProfile=(UserProfile)session.getAttribute("UserProfile");
      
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
                 PreparedStatement ps1=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED" );
                 
                  results=ps1.executeQuery();
                         if(results.next()) 
                         {
                         slipyear=results.getString("SLIP_ISSUED_FIN_YEAR");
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
    }
   
   
   
   %>
   <!--**************For Show the DBF file Values************-->
<%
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
    <input type="hidden" id="path" value="<%=request.getContextPath()%>" >
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="100%" >
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Journal Entry for GPF Missing Credit/Debit</strong>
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
              <div align="left">Office Level</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOfflevel" id="txtOffLevel"
                       value="<%=olevelname%>" maxlength="30" size="43"
                       class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Address</div>
            </td>
            <td>
              <div align="left">
                <textarea rows="4" cols="40" name="txtOffAddr" id="txtOffAddr"  readonly="readonly" class="disab">
                  <%
                String s=null;
                if(oadd1!=null)
                {
                    s="\n"+oadd1;
                }
                if(oadd2!=null)
                {
                    s+="\n"+oadd2;
                }
                if(ocity!=null)
                {
                    s+="\n"+ocity;
                }
                if(odist!=null)
                {
                    s+="\n"+odist;
                }
                if(s!=null)
                    out.print(s);   
                                
                %>
                </textarea>
              </div>
            </td>
          </tr>
          <!--  
          <tr class="table">
          
          <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
                <select name="fin_year" id="fin_year" onchange="journaldate()" >
                  <option value="0">--Select Financial Year--</option>
              
                </select>
              </div>
            </td>
          </tr>
          -->
          <tr class="table">
          
          <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
                <select name="fin_year" id="fin_year" onchange="journaldate1()" >
                  <option value="0">--Select Financial Year--</option>
                 <%
                 for(int j=0;j<fin_year_lst.size();j++)
              { %>
                  <option value="<%=(String)fin_year_lst.get(j)%>">
                    <%=(String)fin_year_lst.get(j)%>
                  </option>
                  <%  }
 
              %>
                </select>
              </div>
            </td>
          </tr>
          <tr class="table">
          <td>
              <div align="left">Accounting Unit</div>
            </td>
            <td>
              <div align="left">
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" value="3" disabled="disabled" />
                     <input type="text" name="unit_name" id="unit_name" value="Head Office-Treasury Section" size="30" disabled="disabled">        
              </div >
              
             
              
            </td>
            </tr>
            <tr class="tdH">
	<td colspan="2" ><u>Missing Credit/Debit Details</u></td>
</tr>

<tr  class="table">
	<td align="left">HO Journal Id</td> 
	<td align="left"><select id="jid" name="jid" onchange="javascript:getDeatils5();">
	<option value=0>--Select--</option>
	<%ps=con.prepareStatement("select HO_JRNL_MST_ID,GPF_NO from HRM_GPF_MISSING_CR_DB_MST where PROCESS_FLOW_STATUS_ID not in ('FR') order by HO_JRNL_MST_ID");
	rs=ps.executeQuery();
	while(rs.next())
	{
	%><option value="<%=rs.getInt("HO_JRNL_MST_ID") %>"><%=rs.getInt("HO_JRNL_MST_ID") %> (GPF NO:<%=rs.getInt("GPF_NO") %>)</option>
	<%} %>
	</select>
	</td>
</tr>

<tr  class="table">
	<td align="left">Select &nbsp;&nbsp;</td><td><input type="radio" value="CR" name="missing_type" checked="checked"  onclick="show1()"/> Missing Credit
	<input type="radio" value="DB" name="missing_type"  onclick="show1()"/>Missing Debit</td>
	
</tr>
<tr  class="table">
	<td align="left">Select &nbsp;&nbsp;</td>
	<td>
		<input type="radio" value="reg" name="category_type" checked="checked"  onclick="show_category()" disabled/> Regular
		<input type="radio" value="imp" name="category_type"  onclick="show_category()" disabled/>Impound
	    <div align="left" id="imp_types" style="display:none" >
           <select name="impound_type" id="impound_type" disabled>
           <option value="0" >--Select Impound Type--</option>
           <%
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
           int size=impoundTypes_list.size();
              for(int j=0;j<size;j++)
              { 
           %>
          <option value="<%=(String)impoundTypes_list.get(j)%>">  <%=(String)impoundTypes_desc_list.get(j)%>  </option> 
           <%  
           }
              
              }  catch(Exception e)
              {
              System.out.println(e);
              }
              
           %>
           </select>
       </div>
    </td>
	
</tr>
<tr  class="table">
	<td align="left">GPF_No</td> 
	<td align="left"><input type="text" name="txtGpfNo" id="txtGpfNo" onblur="getgpf()"/> <img src="../../../../../images/c-lovi.gif" width="20"
                     height="20" alt="empList" onclick="servicepopup1();"></img></td>
</tr>
<tr  class="table">
	<td align="left">Employee Name</td> 
	<td align="left"><input type="text" id="emp_name" name="emp_name"  /></td>
</tr>
<tr  class="table">
	<td align="left">Amount to be Adjusted</td> 
	<td align="left"><input type="text" id="amount" name="amount" onkeypress="return filter_real(event,this,5,2)" /></td>
</tr>
<% Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;


              String strArr[] = slipyear.split("-");   
             int intyear=Integer.parseInt(strArr[1].replace(" ",""));

%>
 <tr class="table">
            <td>
              <div align="left">Relating Month &amp; Year</div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="rel_year" id="rel_year" onchange="selectMonth()" >
               <%try
               {
            	   for(int i=1971;i<year;i++){ %>
              
               <option value="<%=i%>"><%=i %></option>
               <%} %>
                  <option value="<%=year %>" selected="selected"> <%=year %>     </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="rel_month" id="rel_month" >
                
                </select>
              </div>
            </td>
          </tr>
<tr class="table">
            <td>
             <div align="left" id="intrestDiv1" style="display: none">
            <input type="hidden" name="IntCalDate" id="IntCalDate">
              <div align="left">Interest calculate Month &amp; Year</div></div>
            </td>
            <td>
              <div align="left" id="intrestDiv" style="display: none">
                Year : 
                <select name="int_year" id="int_year" onchange="selectMonth1('<%=intyear %>')">
                 <option value="0">Select</option>
               <%for(int i=1971;i<intyear;i++){ %>
              
               <option value="<%=i%>"><%=i %></option>
               <%} %>
                  <option value="<%=intyear %>" > <%=intyear %>     </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="int_month" id="int_month" >
                
                </select>
              </div>
            </td>
          </tr>

<tr  class="table">
	<td align="left">Journal Ref.No / Date</td> 
	<td align="left">
		<input type="text" id="jno" name="jno" onkeypress="return filter_real(event,this,6,2)" disabled/>  / 
		<input type="text" class="cal" size="10" maxlength="10" name="date" disabled="disabled" id="date"/>
                         
	</td>
</tr>

<tr  class="table">
<td >Remarks</td><td> <textarea id="remarks" name="remarks" cols="30" rows="5" disabled></textarea> </td>
</tr>
<tr><td align="center" colspan="2"><input type="button" value="Update" name="update"   onclick="javascript:updatevalues1('yes')" /></td></tr>



           </table>
           
            <div id="credit" style="display:none">
            <table class="table" width="100%" >
            <tr class="tdH"><td align="center">
          <b>Corresponding Credit Details</b></td>
          </tr>
          </table>
         </div>
  
      <div id="debit" >
         <table class="table" width="100%" >
            <tr class="tdH"><td align="center">
          <b>Corresponding Debit Details</b></td>
          </tr>
          </table>
         </div>
           <div id="tlist"></div>
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" class="table">    
   
     
   <tr>
	<td align="center" colspan="6">
	
		<input type="button" value="validate" name="validate"   onclick="javascript:validatenew()" disabled="disabled"/>
		<input type="button" value="Cancel" onclick="self.close()"/>
	</td>
</tr>
   
   </table>           
        <% }
               catch(Exception e)
               {
               System.out.println(e);
               } %>  
         </form>
         </body>
         </html>
         
