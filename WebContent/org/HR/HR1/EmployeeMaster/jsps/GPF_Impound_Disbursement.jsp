<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Creation Of Impound Transaction Details
    </title>
    
    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
    <script type="text/javascript" src="../scripts/GPF_Impound_Disb.js">  </script>
    

  
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <body id="bodyid" >
  <form name="Hrm_TransJoinForm" id="Hrm_TransJoinForm">
      <%
      ArrayList unitid=new ArrayList();
      ArrayList unitname=new ArrayList();
      ArrayList fin_year_lst=new ArrayList();
      fin_year_lst=r.getSlipYear();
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

        //    ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="";
    ArrayList unit_name=new ArrayList();
    ArrayList impoundTypes=new ArrayList();
    ArrayList impoundTypes_desc=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    int month = cal.get(Calendar.MONTH) + 1;
  //System.out.println("Current month & Year: "+month + " "+year );
  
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
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+
            " left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+
            " inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+
            " where OFFICE_ID=?");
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
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
        
        try{
                  
    
                 ps=con.prepareStatement("select accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 if(results.next())
                 {
                 ps=con.prepareStatement("select accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 while(results.next()) 
                 {
                    
                    unit_name.add(results.getString(1));
                                   
                     
                 }
                 }
                 else
                 {
                        out.println("<script language='javascript'>");
                        out.println("alert('You Dont Have a privilage to access this page')");
                        out.println("window.close()");
                        out.println("</script>");
                 }
                 
                
            results.close();
            ps.close();
             ps=con.prepareStatement("select Impound_type_id,impound_type_desc from HRM_GPF_MST_IMPOUND_TYPES " );
             results=ps.executeQuery();
             while(results.next()) 
             {
                
                impoundTypes.add(results.getString("Impound_type_id"));
                impoundTypes_desc.add(results.getString("impound_type_desc"));
                               
                 
             }
             results.close();
             ps.close();
            }
    catch(SQLException e)
    {
        System.out.println(e);
    }
   
   %>
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Impound Disbursement Transaction</strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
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
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6"
                       value="<%=oid%>" size="6" class="disab"
                       readonly="readonly"/>
                 
                <!--onchange="return callServer1('Load','null')" <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();">-->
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
                       value="<%=oname%>" maxlength="30" size="43" class="disab"
                       readonly="readonly"/>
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
                <textarea rows="4" cols="40" name="txtOffAddr" id="txtOffAddr"
                          readonly="readonly" class="disab">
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
                  <option>--Select Financial Year--</option>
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
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" class="disab" readonly="readonly" />
                <select name="unit_name" id="unit_name" onchange="call('UnitName');">
                <option>--Select Accounting Unit--</option>
                 
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
                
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
                <option value="Select Year">Select Year</option></select>
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="ac_month" id="ac_month" onchange="call('getone');">
                     <option value="Select Month">Select Month</option>
                </select>
              </div>
            </td>
          </tr>
         
         
        </table>
         
   
        
        <div id="form_data" style="display:none"> 
        <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="100%" align="center">
         <tr>
          <td colspan="11" class="tdH" align="center"><b>Existing Details</b></td>
  		 </tr>
         <tr class="tdH">
            <th>Select</th>
            <th>GPF.No</th>
              <th>Name</th>
            <th>Financial Year</th>
            <th>A/C Month &amp; Year</th>
            <th>Relative Month &amp; Year</th>
            <th>Type Of Transaction</th>
            <th>Amount</th>
            <th>Date Of Payment</th>
            <th>Type Of Impound</th>
            <th>Impound Details</th>
          </tr>
             <tbody id="tlist" class="table"></tbody>
       <!--   <tr>
        	<td colspan="7" class="tdH" align="right">Total As Per form for ImpoundRegular</td>
          	<td class="tdH" align="right"><input type="text" id="ufirstamount" disabled="disabled"></td>
          	<td colspan="3" class="tdH"></td>
    	  </tr>
    	  <tr>
        	<td colspan="7" class="tdH"  align="right">Total As Per form for Impound2003</td>
          	<td class="tdH" align="right"><input type="text" id="usecondamount" disabled="disabled"></td>
          	<td colspan="3" class="tdH"></td>
    	  </tr>-->
    	  <tr>
    	  <td colspan="10" align="center">
    	  <input type="button" name="add" id="add" value="ADD" onclick="impoundpopup('Add')"/>
    	  </td>
    	  </tr>
    </table>
    </div>
    <br></br>
    
    <div id="TB_data" style="display:none">    
    <table id="Existing" cellspacing="3" cellpadding="3" border="1" width="80%" align="center">
       	
       	  <tr class="tdH">
       	  	<td></td>
       	  	<td colspan="2" align="center">Impound Regular</td>
       	  	<td colspan="3" align="center">Impound 2003</td>
       	  </tr>
       	  <tr>
       	  <td></td>
       	  	<td align="center">Debit (391003)</td>
       	  	<td align="center">Credit (391002)</td>
       	  	<td align="center">Debit (391303)</td>
       	  	<td align="center">Credit (391302)</td>
       	  <tr>
       	  <td>From the Form (a)</td>
       	  	<td align="center"><input type="text" id="dtotal" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="ctotal" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="dtotal1" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="ctotal1" disabled="disabled" size="15"/> </td>
       	  </tr>
       	  <tr>
		 	<td>As Per Trial Balance </td>
		 	<td>
		 		CR<input type="text" id="trial_impreg_debit_cr" disabled="disabled" size="9" /><br>
		 		DB<input type="text" id="trial_impreg_debit_db" disabled="disabled" size="9" />
		 	</td>
		 	<td>
		 		CR<input type="text" id="trial_impreg_credit_cr" disabled="disabled" size="9" /><br>
		 		DB<input type="text" id="trial_impreg_credit_db" disabled="disabled" size="9" />
		 	</td>
		 	<td>
		 		CR<input type="text" id="trial_imp2003_debit_cr" disabled="disabled" size="9" /><br>
		 		DB<input type="text" id="trial_imp2003_debit_db" disabled="disabled" size="9" />
		 	</td>
		 	<td>
		 		CR<input type="text" id="trial_imp2003_credit_cr" disabled="disabled" size="9" /><br>
		 		DB<input type="text" id="trial_imp2003_credit_db" disabled="disabled" size="9" />
		 	</td>
 		  </tr>
       	  <tr>
       	  	<td>Net TrialBalance (b)										</td>
       	  	<td align="center"><input type="text" id="TBimpreg_db" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="TBimpreg_cr" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="TBimp03_db" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="TBimp03_cr" disabled="disabled" size="15"/> </td>
       	  </tr>
       	  <tr>
	    	<td>Difference (c)</td>
       	  	<td align="center"><input type="text" id="ddiff" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="cdiff" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="ddiff1" disabled="disabled" size="15"/> </td>
       	    <td align="center"><input type="text" id="cdiff1" disabled="disabled" size="15"/> </td>
       	  </tr>
       	  </table>
      </div>
   <div id="journal_real" style="display:none">
       	 <br> 	 
 <table id="Existing" cellspacing="3" cellpadding="3" border="1" width="80%" align="center">
 	<tr class="tdH">
      	<td>Excluded Data </td>
      	<td colspan="2" align="center">Impound Regular</td>
      	<td colspan="3" align="center">Impound 2003</td>
    </tr>
 	<tr>
  		<td>Total credit/debit as per <br></br>Journal Entries<br></br> to be excluded(d)</td>
  	<td>
  		CR:<input type="text" id="imp_reg_DB__cr" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_reg_DB__dr" disabled="disabled" size="8" /> 
  	</td>
  	<td>
  		CR:<input type="text" id="imp_reg_CR__cr" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_reg_CR__dr" disabled="disabled" size="8" /> 
  	</td>
  	<td>
 	 	CR:<input type="text" id="imp_2003_DB__cr" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_2003_DB__dr" disabled="disabled" size="8" /> 
  	</td>
  	<td>
  		CR:<input type="text" id="imp_2003_CR__cr" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_2003_CR__dr" disabled="disabled" size="8" /> 
  	</td>
 </tr>
 <tr > 
	  <td>Final Trialbalance (e)</td>
	  <td><input type="text" id="netpay_imp_reg_db" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_reg_cr" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_2003_db" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_2003_cr" disabled="disabled" size="15" /> </td>
 </tr>
</table>
</div>

<div id="Adj_Jrnl_diff" style="display:none"> 
<br>
<table id="Existing" cellspacing="3" cellpadding="3" border="1" width="80%" align="center">
 <tr class="tdH">
   	<td>Included Data  </td>
   	<td colspan="2" align="center">Impound Regular</td>
   	<td colspan="3" align="center">Impound 2003</td>
 </tr>
 <tr> 
	<td>Difference(f)Between e & a</td>
	<td><input type="text" id="diff_imp_reg_db" disabled="disabled" size="15" /> </td>
  	<td><input type="text" id="diff_imp_reg_cr" disabled="disabled" size="15" /> </td>
  	<td><input type="text" id="diff_imp_2003_db" disabled="disabled" size="15" /> </td>
  	<td><input type="text" id="diff_imp_2003_cr" disabled="disabled" size="15" /> </td>
 </tr>
 <tr>
 	<td>Total credit/debit as per <br></br>Journal Entries to be<br></br> included (g)</td>
   	<td>
  		CR:<input type="text" id="imp_reg_DB__cr1" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_reg_DB__dr1" disabled="disabled" size="8" /> 
  	</td>
  	<td>
  		CR:<input type="text" id="imp_reg_CR__cr1" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_reg_CR__dr1" disabled="disabled" size="8" /> 
  	</td>
  	<td>
  		CR:<input type="text" id="imp_2003_DB__cr1" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_2003_DB__dr1" disabled="disabled" size="8" /> 
  	</td>
  	<td>
	  	CR:<input type="text" id="imp_2003_CR__cr1" disabled="disabled" size="8" /> <br>
 		DR:<input type="text" id="imp_2003_CR__dr1" disabled="disabled" size="8" /> 
  	</td>
 </tr>

  <tr> 
	  <td>Final Trialbalance (h)</td>
	  <td><input type="text" id="netpay_imp_reg_db1" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_reg_cr1" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_2003_db1" disabled="disabled" size="15" /> </td>
	  <td><input type="text" id="netpay_imp_2003_cr1" disabled="disabled" size="15" /> </td>
  </tr>
  </table>
  </div>

<div id="excluded_title" style="display:none"> 
	<font size="5" color="#345678"><b>Journals Excluded</b></font>
</div>
  
<div id="journal_Adjustment" style="display:none"> 
	 <table id="journalTable" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">
	 <br>
    	<tr>
          <td colspan="12" class="tdH" align="center"><b>Adjustment Journal Entries excluded from the Cashbook month and year</b> </td>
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

<input type="hidden" name="final_TB_impreg_DB" id="final_TB_impreg_DB">
<input type="hidden" name="final_TB_impreg_CR" id="final_TB_impreg_CR">
<input type="hidden" name="final_TB_imp2003_DB" id="final_TB_imp2003_DB">
<input type="hidden" name="final_TB_imp2003_CR" id="final_TB_imp2003_CR">
        
         <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
               align="center">
          <tr>
            <td class="tdH">
              <div align="center">
              <input type="button" name="validate" id="validate" value="VALIDATE" onclick="validate1()"/>
              <input type="button" name="CmdExit" value="EXIT" id="CmdExit"  onclick="Exit()" align="middle"/>
              </div>
            </td>
       </table>
      </div>
    </form></body>
</html>