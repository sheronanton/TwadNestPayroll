<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
 
  <script type="text/javascript" src="../scripts/GPF_Transaction_Validation.js"></script>   
    <link href="../../../../../css/Sample3.css" rel="stylesheet"     media="screen"/>
<title>GPF Transaction Validation</title>
</head>
<body>
<form name="Hrm_TransJoinForm"  id="Hrm_TransJoinForm">
  <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;

  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  session=request.getSession(false);
  UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
    
  System.out.println("user id::"+empProfile.getEmployeeId());
  int empid=empProfile.getEmployeeId();
  int  oid=0,unit_id=0,i=0;
  int acc_for[]=new int[5];
  String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
  String olname="",olevelid=""; 
  String ownature="",unit_name="";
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
  ArrayList unitid=new ArrayList();
  ArrayList unitname=new ArrayList();
  ArrayList fin_year_lst=new ArrayList();
  fin_year_lst=r.getSlipYear_temp();
  
  
  %>
  
  
    <table cellspacing="3" cellpadding="2" border="1" width="100%">
   <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Transaction Validation</strong>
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
                  <option value="--Select Financial Year--">--Select Financial Year--</option>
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
              <div align="left">Account Unit</div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" disabled="disabled" />
              <select size="1" name="unit_name" id="unit_name" onchange="call('UnitName');" >
          <option value="Select Account Unit Id">Select Account Unit Id</option>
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
                <select name="ac_month" id="ac_month" onchange="call('trialbalance')">
                     <option value="0">Select Month</option>
                </select>
              </div>
            </td>
          </tr>
  
  </table>
  <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="80%" align="center">    
   <tr>
          <td colspan="12" class="tdH" align="center"><b>GPF Transaction</b></td>
   </tr>
   <tr class="tdH">
   			<th>Transaction Type</th>
   			<th>ACC Head Code</th>
        	<th>Trial Balance</th>
        	<th>(+)</th>
        	<th>As Per Form</th>
        	<th>Difference</th>
        	
   </tr>
    <tr  class="tdH"><td colspan="6" >Regular Subscription</td></tr>
    <tr><td>Subscription </td><td>390302 </td><td><input type="text" id="arrear" size="12" disabled="disabled"></td><td rowspan="2"></td><td rowspan="2"><input type="text" id="r_sub" size="12" disabled="disabled"></td><td rowspan="2"><input type="text" id="diff_subscription" size="12" disabled="disabled"></td></tr>
     <tr></tr>
   <tr><td>Refund</td><td>390303</td><td><input type="text" id="refund" size="12" disabled="disabled"></td><td></td><td><input type="text" id="r_ref" size="12" disabled="disabled"></td> <td><input type="text" id="diff_refund" size="12" disabled="disabled"></td></tr>
   
   
    <tr  class="tdH"><td colspan="6" >Regular Withdrawal</td></tr>
   <tr><td>Withdrawal</td><td>390305</td><td><input type="text" id="withdrawal" size="12" disabled="disabled"></td><td rowspan="2"><input type="text" id="with_debit" size="12" disabled="disabled"></td><td rowspan="2"><input type="text" id="withdrawal_debit" size="12" disabled="disabled"></td><td rowspan="2"><input type="text" id="diff_withdrawal" size="12" disabled="disabled"></td></tr>
  
   <tr><td>1 Percentage DA Debit</td><td>391503</td><td><input type="text" id="w_debit" size="12" disabled="disabled"></td></tr>
   
    <tr  class="tdH"><td colspan="6" >Impound Regular</td></tr>
   <tr><td>ImpoundRegular Credit</td><td>391002</td><td><input type="text" id="impreg_credit" size="12" disabled="disabled"></td><td></td><td><input type="text" id="impoundreg_credit" size="12" disabled="disabled"></td><td><input type="text" id="diff_impregcredit" size="12" disabled="disabled"></td></tr>
   <tr><td>ImpoundRegular Debit</td><td>391003</td><td><input type="text" id="impreg_debit" size="12" disabled="disabled"></td><td></td> <td><input type="text" id="impoundreg_debit" size="12" disabled="disabled"></td><td><input type="text" id="diff_impregdebit" size="12" disabled="disabled"></td></tr>
   
    <tr  class="tdH"><td colspan="6" >Impound 2003</td></tr>
    <tr><td>Impound2003 Credit</td><td>391302</td><td><input type="text" id="imp2003_credit" size="12" disabled="disabled"></td><td></td><td><input type="text" id="impound2003_credit" size="12" disabled="disabled"></td><td><input type="text" id="diff_imp2003credit" size="12" disabled="disabled"></td></tr>
   <tr><td>Impound2003 Debit</td><td>391303</td><td><input type="text" id="imp2003_debit" size="12" disabled="disabled"></td><td></td><td><input type="text" id="impound2003_debit" size="12" disabled="disabled"></td><td><input type="text" id="diff_imp2003debit" size="12" disabled="disabled"></td></tr>
         
</table>
 <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center">   
  <tr  class="tdH"><td align="center" ><input type="button" id="validate" value="Validate" onclick="call('Add')" disabled="disabled"></td></tr>
 </table>
   
</form>
</body>
</html>