<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>GPF Subscription Details</title>
  
 
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
 <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script> 
 <script type="text/javascript" src="../scripts/GPF_Subscription.js">  </script>

  </head>
 <body id="bodyid"  >
  <form name="Hrm_TransJoinForm" id="Hrm_TransJoinForm">
      <%
  try{
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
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
  
  %>
  
      <!-- OFFICE DETAILS -->
      <% 
    ArrayList unitid=new ArrayList();
    ArrayList unitname=new ArrayList();
    ArrayList fin_year_lst=new ArrayList();
    fin_year_lst=r.getSlipYear();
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
  
  
    <div align="center" id="xxx">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Subscription Details</strong>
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
          <tr class="table">
          
          <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
                <select name="fin_year" id="fin_year" onchange="getAccountUnit()">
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
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" disabled="disabled" />
              <select size="1" name="unit_name" id="unit_name" onchange="call('UnitName','s');" >
          <option value="0">Select Account Unit Id</option>
          </select>
                
              </div>
            </td>
           
          </tr>
          <tr class="table">
           <td>
              <div align="left">
                A/C Month &amp; Year 
                <font color="#ff2121">*</font>
              </div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="ac_year" id="ac_year" onchange="selectActMonthByActYear()">
                <option value="0">Select Year</option>
               
                </select>
                 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="ac_month" id="ac_month" onchange="getGetone()">
                     <option value="0">Select Month</option>
                </select>
                
              </div>
            </td>
          </tr>
          
            </table>
            
            
 <div id="uploaded_data" style="display:none">           
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">
    <tr>
          <td colspan="12" class="tdH" align="center"><b>Uploaded Data</b> </td>
    </tr>
    <tr class="tdH">
    	<th>Select</th>
        <th>GPF.NO</th>
        <th>Name</th>
        <th width="120">Account Month &amp; Year</th>
            <th>Rel. Month &amp; Year</th>
            <th>Type Of Transaction</th>
            <th>Sub. Amount</th>
            <th>Ref. Amount</th>
            <th>Ref. Installment</th>
            <th>Arr. Amount</th>
            <th>Arr. Installment</th>
    </tr>
    <tbody id="tupload" class="table"> </tbody>
    <tbody>
    <tr>
        	<td colspan="6" class="tdH">Total(For GPF DBF File Uploaded)</td>
          	<td class="tdH" align="right"><input type="text" id="ufirstamount" disabled="disabled"></td>
    		<td align="left" class="tdH"><input type="text" id="usecondamount" disabled="disabled" size="17" /></td>
    		<td class="tdH"></td>
    		<td align="right" class="tdH"><input type="text" id="uthirdamount" disabled="disabled" size="15" /> </td>
    </tr>
    <tr class="tdH"><td colspan="4" align="left">Total(SubScription Amount)
     	<td align="right"><input type="text" id="utotsubscription" disabled="disabled"></td></tr>
		<tr class="tdH"><td colspan="4" align="left">Total(Refund Amount)
		<td align="right"><input type="text" id="utotrefund" disabled="disabled"></td>
	</tr>
	</tbody>
</table>
</div>

<div id="data_thru_form" style="display:none">
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">    
   <tr>
          <td colspan="12" class="tdH" align="center"><b>Data  Entered through Form</b></td>
   </tr>
   <tr class="tdH">
   			<th>Select</th>
        	<th>GPF.NO</th>
        	<th>Name</th>
           
            <th>A/C Month &amp; Year</th>
            <th>Relative Month &amp; Year</th>
            <th>Type Of Transaction</th>
            <th>Subscription Amount</th>
            <th>Refund Amount</th>
            <th>Refund Installment</th>
            <th>Arrear Amount</th>
            <th>Arrear Installment</th>
   </tr>
   <tbody id="tlist" class="table"></tbody>
   <tr  class="tdH"><td colspan="6">Total(For Form Entry)</td>
   	  <td align="right"><input type="text" id="firstamount" disabled="disabled"></td>
      <td align="left"><input type="text" id="secondamount" disabled="disabled" size="19" /></td>
      <td> &nbsp;&nbsp; </td>
      <td align="left"><input type="text" id="thirdamount" disabled="disabled" size="15" /></td>
    
    </tr>
    <tr class="tdH">
      <td colspan="4">Total(SubScription Amount)</td>
      <td align="right"><input type="text" id="totsubscription" disabled="disabled"></td>
    </tr>
    <tr  class="tdH">
      <td colspan="4">Total(Refund Amount)</td>
      <td align="left"><input type="text" id="totrefund" disabled="disabled"></td>
    </tr>
    <tr class="tdH">
            <td colspan="12" align="center">              
                <input type="button" name="add" id="add" value="ADD"
                       onclick="subscribepopup('Add')"/>
              <!--   <input type="button" name="clear" id="clear" value="CLEAR ALL"
                       onclick="clearGPF();"/>  -->
            </td>
    </tr>
</table>
</div>
       <br> 
<div id="TB_data" style="display:none" >
<table  cellspacing="2" cellpadding="3" border="1" width="80%"  align="center">
 <tr class="tdH">
           <th> &nbsp; </th>
           <th>Subscription(A/c Headcode:390302)</th>
           <th>Refund(A/c Headcode:390303)</th>
 </tr>
 <tr>
 <td>Total As Per Uploaded Data (a)</td>
 <td><input type="text" id="totalbalancesub" disabled="disabled" size="15" /> </td>
 <td><input type="text" id="totalbalanceref" disabled="disabled" size="15" /> </td></tr>
 <tr>
 	<td>As Per Trial Balance </td>
 	<td>
 		CR<input type="text" id="trial_sub_cr" disabled="disabled" size="15" />
 		DB<input type="text" id="trial_sub_db" disabled="disabled" size="15" />
 	</td>
 	<td>
 		CR<input type="text" id="trial_ref_cr" disabled="disabled" size="15" />
 		DB<input type="text" id="trial_ref_db" disabled="disabled" size="15" />
 	</td>
 </tr>
 <tr>
 <td>Net TrialBalance(b)(CR-DB)</td>	
 	<td>
 		<input type="text" id="trialbalancesub" disabled="disabled" size="15" />
 		<!-- (1%DA Amt):<input type="text" id="trialbalancesub1" disabled="disabled" size="15" /> -->
 	</td>
 	<td><input type="text" id="trialbalanceref" disabled="disabled" size="15" /> </td>
 	
 </tr>
 <tr > 
 <td>Difference (c) Between a & b</td>
 <td><input type="text" id="adjustmentsub" disabled="disabled" size="15" /> </td>
 <td><input type="text" id="adjustmentref" disabled="disabled" size="15" /> </td>
 </tr>
 </table>
</div>

<div id="journal_real" style="display:none">
<br>
 <table width="80%" align="center" border="1">
  <tr class="tdH">
           <th>Excluded Data From the Trialbalance </th>
           <th>Subscription(A/c Headcode:390302)</th>
           <th>Refund(A/c Headcode:390303)</th>
 </tr>
 <tr>
  <td>Total credit/debit as per Journal Entries to be excluded(d)</td>
  <td>
  	CR:<input type="text" id="journal_sub_cr" disabled="disabled" size="8" /> <br>
  	DR:<input type="text" id="journal_sub_dr" disabled="disabled" size="8" /> 
  </td>
  <td>
  	CR:<input type="text" id="journal_ref_cr" disabled="disabled" size="8" /> <br>
  	DR:<input type="text" id="journal_ref_dr" disabled="disabled" size="8" /> 
  </td>
 </tr>
  <tr> 
	  <td>Final Trialbalance (e)</td><td><input type="text" id="netpay_sub" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_ref" disabled="disabled" size="15" /> </td>
  </tr>
  </table>
</div>

<div id="Adj_Jrnl_diff" style="display:none"> 
<br>
<table width="80%" align="center" border="1">
 <tr class="tdH">
           <th>Included Data From the Trialbalance </th>
           <th>Subscription(A/c Headcode:390302)</th>
           <th>Refund(A/c Headcode:390303)</th>
 </tr>
 <tr > 
  <td>Difference (f) Between e & a</td>
  <td><input type="text" id="adjustmentsub1" disabled="disabled" size="15" /> </td>
  <td><input type="text" id="adjustmentref1" disabled="disabled" size="15" /> </td>
 </tr>
 <tr >
  <td>Total credit/debit as per Journal Entries to be included (g)</td>
  <td>
  	CR:<input type="text" id="journal1_sub_cr" disabled="disabled" size="8" /> <br>
  	DR:<input type="text" id="journal1_sub_dr" disabled="disabled" size="8" /> 
  </td>
  <td>
  	CR:<input type="text" id="journal1_ref_cr" disabled="disabled" size="8" /> <br>
  	DR:<input type="text" id="journal1_ref_dr" disabled="disabled" size="8" /> 
  </td>
 </tr>

  <tr> 
	  <td>Final TrialBalance (h)</td>
	  <td><input type="text" id="netpay_sub1" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_ref1" disabled="disabled" size="15" /> </td>
  </tr>
  </table>
  </div>
  <br></br>
<div id="excluded_title" style="display:none"> 
	<font size="5" color="#345678"><b>Journals Excluded</b></font>
</div>
<div id="journal_Adjustment" style="display:none"> 
<br>
	 <table id="journalTable" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">

    	<tr>
          <td colspan="12" class="tdH" align="center"><b>Adjustment Journal Entries excluded from the cashbook month and year</b> </td>
   		</tr>
    	<tr class="tdH">
    	<th>CashBook_Year</th>
    	<th>CashBook_Month</th>
    	<th>Journal Date</th>
			 <th>Voucher Number</th>
			 <th>SL NO</th>
			 <th>Account Head Code</th>
			 <th>Type</th>
			 <th>Amount</th>
		</tr>	 
		<tbody id="journal1" class="table"> </tbody>
	 </table>
</div>
<br></br>

<div id="included_title" style="display:none"> 
	<font size="5" color="#345678"><b>Journals Included</b></font>
</div> 
<div id="journalforMan_Adjustment" style="display:none">
<br>
	 <table id="journalTable1" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">
	   	<tr>
          <td colspan="12" class="tdH1" align="center"><b>Adjustment Journal Entries Included from the Cashbook month and year</b> </td>
   		</tr>
    	<tr class="tdH1">
    	<th>CashBook_Year</th>
    	<th>CashBook_Month</th>
    	<th>Journal Date</th>
			 <th>Voucher Number</th>
			 <th>SL NO</th>
			 <th>Account Head Code</th>
			 <th>Type</th>
			 <th>Amount</th>
		</tr>	 
		<tbody id="journal2" class="table"> </tbody>
	 </table>
</div>

<input type="hidden" name="final_TB_sub" id="final_TB_sub">
<input type="hidden" name="final_TB_ref" id="final_TB_ref">

<table width="100%" align="center">
 <tr>
	 <td colspan="3" align="center">
		 <div align="center">
		  <input type="button" name="errorButton" id="errorButton" value="Error List" disabled
		                       onclick="getErrorpopup()"/>
		                <input type="button" name="Validate" id="Validate" value="Validate" disabled
		                       onclick="setTableValue('s')"/>
		 </div>
	 </td>   
 </tr>
 </table>
           

     <%}catch(Exception e){out.println("The Error"+e);} %>  
   
</div>


    </form>
    </body>
</html>