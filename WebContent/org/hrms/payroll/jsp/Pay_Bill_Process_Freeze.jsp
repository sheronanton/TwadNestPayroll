
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
        <%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Pay Bill Process Details - (UPDATE)</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/Pay_bill_process_freeze.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <%
  	  Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  LoadDriver ld=new LoadDriver();
 connection= ld.getConnection();
 int unitid1=0;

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
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
           ps.close();
            ps=connection.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");       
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
            
  %>
  <body id="bodyid" >
  <!-- onload="call('get');" -->
  <br/>
  
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">
<input type="hidden" name="hidd" id="hidd" />
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Pay Bill Process ID Freeze </strong>
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">
                Office Details
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td >
              <div align="left">
               Office ID
              </div>
            </td>
            <td >
              <div align="left">
              <input type="text" readonly="true" size="6" name="off_id"  value="<%=oid %>" class="disab" id="off_id" />
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td >
              <div align="left">
              Office Name
              </div>
            </td>
            <td >
              <div align="left">
              <input type="text" readonly="true" size="30" name="off_name" class="disab"  value="<%=oname %>" id="off_name" />
              </div>
            </td>
          </tr>
            <tr class="tdH">
            <td colspan="2">
              <div align="left">
              Account Details
              </div>
            </td>
            
          </tr>
            <tr class="table">
            <td >
              <div align="left">
            Account Unit ID
              </div>
            </td>
            <td ><input type="hidden" name="formstat" value="Add"/>
              <div align="left">
            <select name="unit_id" id="unit_id" >
     
                    <%
                    try{
                 PreparedStatement  ac=connection.prepareStatement("SELECT ACCOUNTING_UNIT_ID, " +
"  ACCOUNTING_UNIT_NAME, " +
"  OFFICE_WING_SINO " +
"FROM FAS_MST_ACCT_UNITS " +
"WHERE ACCOUNTING_UNIT_OFFICE_ID=? " +
"AND OFFICE_WING_SINO           = " +
"  (SELECT OFFICE_WING_SINO " +
"  FROM hrm_emp_current_wing " +
"  WHERE employee_id=? " +
"  AND office_id    =? " +
"  )"
);
                        ac.setInt(1,oid);
                        ac.setInt(2,empid);
                        ac.setInt(3,oid);
                     //ResultSet   rs1=ps1.executeQuery();
                  ResultSet ac_rs=ac.executeQuery();
                 while(ac_rs.next())
                 {
                 
                 unitid1=ac_rs.getInt("ACCOUNTING_UNIT_ID");
                 //unitid1=3;
                %>
                  <option value="<%=ac_rs.getInt("ACCOUNTING_UNIT_ID") %>"><%=ac_rs.getString("ACCOUNTING_UNIT_NAME") %></option>
                 <%
                 }
                 ac_rs.close();
                 ac.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    
                  %>
            </select>
         
              </div>
            </td>
          </tr>
               <tr class="table">
            <td >
              <div align="left">
            Account For Office ID <font color="#e70000">*</font>
              </div>
            </td>
            <td >
              <div align="left">
             <select size="1" name="cmbOffice_code" id="cmbOffice_code"  >
                      
                    <%
                    try{
                   
                  PreparedStatement  off_id=connection.prepareStatement("SELECT * " +
"FROM " +
"  (SELECT ACCOUNTING_UNIT_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID " +
"  FROM FAS_MST_ACCT_UNIT_OFFICES " +
"  WHERE ACCOUNTING_UNIT_ID=? " +
"  )aa " +
"LEFT OUTER JOIN " +
"  ( SELECT * FROM COM_MST_OFFICES " +
"  )bb " +
"ON aa.ACCOUNTING_FOR_OFFICE_ID=bb.office_id"
);
                        off_id.setInt(1,unitid1);
                      ResultSet  off_rs=off_id.executeQuery();
                      if(off_rs.next())
                        {
                        //unitid1=off_rs.getString("ACCOUNTING_FOR_OFFICE_ID");
                            %>
                  <option value="<%=off_rs.getString("ACCOUNTING_FOR_OFFICE_ID") %>"><%=off_rs.getString("OFFICE_NAME") %></option>
                 <%
                        }
                        off_rs.close();
                        off_id.close();
  
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    
                  %>
            
                   
                    </select>
              </div>
            </td>
          </tr>
           <tr class="tdH">
            <td colspan="2">
              <div align="left">
             Pay Bill Details
              </div>
            </td>
            
          </tr>
           <tr class="table">
          <td> <div align="left">
          Pay Bill Group ID <font color="#e70000">*</font></div>
          </td>
          <td> <div align="left">
          <select name="pay_bill_Group_id" id="pay_bill_Group_id" onchange="load_year()">
                    <option value="0">Select Pay Bill Group ID</option>
                    <%
                    try{
                 PreparedStatement  ps1=connection.prepareStatement("SELECT DISTINCT PAY_BILL_GROUP_ID, " +
"  PAY_BILL_GROUP_DESC " +
"FROM " +
"  (SELECT PAY_BILL_GROUP_ID " +
"  FROM HRM_PAY_REG_BILL_PROCESS_MST " +
"  WHERE ACCOUNTING_FOR_OFFICE_ID =5000 " +
"  AND process_flow_id           <>'FR' " +
"  )aa " +
"LEFT OUTER JOIN " +
"  (SELECT PAY_BILL_GROUP_ID AS ids, " +
"    PAY_BILL_GROUP_DESC " +
"  FROM HRM_PAY_BILL_GROUP_MST " +
"  )bb " +
"ON aa.PAY_BILL_GROUP_ID=bb.ids " +
"ORDER BY PAY_BILL_GROUP_DESC");
                       
                      // ps1.setInt(1,vari);
                      
                     //ResultSet   rs1=ps1.executeQuery();
                  ResultSet rss1=ps1.executeQuery();
                 while(rss1.next())
                 {
                %>
                  <option value="<%=rss1.getString("PAY_BILL_GROUP_ID") %>"><%=rss1.getString("PAY_BILL_GROUP_DESC") %></option>
                 <%
                 }
                 rss1.close();
                 ps1.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    }
                    catch(Exception ee)
                    {
                    ee.getMessage();
                    }
                    
                   
    %>
                    </select> </div>
          </td>
          </tr>
                <tr class="table">
            <td >
              <div align="left">
           Process Year &amp; Month <font color="#e70000">*</font>
              </div>
            </td>
            <td >
              <div align="left">
                      <select id="pro_year" name="pro_year" onchange="Load_SubType()" >
              <option value="0">--Select Year--</option>
            </select>
             &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <select id="smonth" name="smonth" onchange="Load_Name()" >
              <option value="0">--Select Month--</option>
            </select>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td >
              <div align="left">
          Pay Bill Process ID <font color="#e70000">*</font>
              </div>
            </td>
            <td >
              <div align="left">
             <input type="text" size="6" name="pro_id" id="pro_id"  class="disab" readonly=true/> (System Generated )
             
              </div>
            </td>
          </tr>
         
                
          
              
            
            <tr class="table">
                  <td  >
                    <div align="left">Pay Process Description</div>
                  </td>
                  <td  >
                    <div align="left">
                    <input type="text" size="30" name="proc_des"  maxLength="50" id="proc_des" />
                    </div>
                  </td>
                </tr>
                  <tr class="table">
                  <td  >
                    <div align="left">Pay Bill Process Type</div>
                  </td>
                  <td  >
                    <div align="left">
                    <select id="pay_bill_type" name="pay_bill_type"  >
              <option value="0">--Select Pay Billl Type--</option>
              <option value="REG">--Regular--</option>
              <option value="SUP">--Supplement--</option>
               <option value="ARR">--Arrear--</option>
            </select>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td  >
                    <div align="left">Process Current Status</div>
                  </td>
                  <td  >
                    <div align="left">
                    <select id="process_status" name="process_status">
              <option value="0">--Select Process Current Status --</option>
             <%
             try {
             String sql="SELECT PAY_BILL_PROCESS_STATUS_ID,  PAY_BILL_PROCESS_ALIAS_ID FROM HRM_PAY_BILLPROCESS_STATUS_MST ";
             
             Statement stmt=connection.createStatement();
             ResultSet rsmt=stmt.executeQuery(sql);
             
             
               while(rsmt.next())
                 {
                %>
                  <option value="<%=rsmt.getInt("PAY_BILL_PROCESS_STATUS_ID") %>"><%=rsmt.getString("PAY_BILL_PROCESS_ALIAS_ID") %></option>
                 <%
                 }
                 rsmt.close();
                 rsmt.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                   
             
             
             
             
             
             
             
              %>
            </select>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td  >
                    <div align="left">Process Entry Date</div>
                  </td>
                  <td  >
                    <div align="left">
                    <input type="text" size="10" name="pro_ent_date" class="disab" readonly="true"  maxLength="30" id="pro_ent_date" />
                    </div>
                  </td>
                </tr>
                <tr class="tdH">
                  <td  colspan="2">
                   <div align="center">
                    <input type="button" name="cmdsubmit" value="UPDATE"
                   id="cmdsubmit" onclick="call('Update')" align="middle"/> 
                   <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="call('Delete')"/>

                <input type="button" name="validate" id="validate" value="VALIDATE"
                       onclick="call('validate')"/>
                   <input type="button" name="clear_n" value="CLEAR"
                   id="clear_n" onclick="clear1()" align="middle"/>
                   <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
                   </div>
                  </td>
                  
                </tr>
                	
        </table>


     
     
      </div>
    </form></body>
</html>