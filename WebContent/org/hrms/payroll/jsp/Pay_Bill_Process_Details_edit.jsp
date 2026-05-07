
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


    <script type="text/javascript" src="../script/Bill_process_script.js">  </script>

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
  ResultSet rs=null;
  int acc_off_id=0;
  LoadDriver ld=new LoadDriver();
 connection= ld.getConnection();
 int unitid1=0;

  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
        String user_id="twad"+empid;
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
                <strong>Pay Bill Process Details - (UPDATE)</strong>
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
            <td ><input type="hidden" name="formstat" id="formstat" value="Update"/>
              <div align="left">
            <select size="1" name="unit_id" id="unit_id" tabindex="1"  >
                   
                      <%
                    
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=? and OFFICE_WING_SINO=(select OFFICE_WING_SINO from hrm_emp_current_wing where employee_id=? and office_id=?)";
                            ps=connection.prepareStatement(getWing);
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
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                rs=ps.executeQuery();
                                 if(rs.next())
                                 unitid1=0;
                                    unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs.close();
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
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
             <select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                        acc_off_id=oid;
                    }
                    else
                    { ps=connection.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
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
          <select name="pay_bill_Group_id" id="pay_bill_Group_id" onchange="load_year();">
                    <option value="0">Select Pay Bill Group ID</option>
                    <%
                    try{
                    if(oid==5000)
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
                         
                            PreparedStatement ps1=connection.prepareStatement(sql);
                            ps1.setString(1,user_id);
                            ps1.setInt(2,oid);
	                        ps1.setInt(3,oid);
	                        ps1.setInt(4,unitid1);
	                        ResultSet rss1=ps1.executeQuery();
                         while(rss1.next())
                        {
                            
                              out.println("<option value="+rss1.getString("PAY_BILL_GROUP_ID")+">"+rss1.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                    }
                    else
                    {                  
                    
                    
                 PreparedStatement  ps1=connection.prepareStatement("SELECT PAY_BILL_GROUP_ID, " +
									"  PAY_BILL_GROUP_DESC " +
									"FROM HRM_PAY_BILL_GROUP_MST " +
									"WHERE OFFICE_ID        =? " +
									"AND ACCOUNTING_UNIT_ID =? " +
									"AND process_flow_id    ='FR'" );
                        ps1.setInt(1,oid);
                        ps1.setInt(2,unitid1);
                      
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
                   
                   } }
                    catch(Exception e)
                    {
                    e.printStackTrace();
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
        <select id="smonth" name="smonth" onchange="clear_next()">
              <option value="0">--Select Month--</option>
            </select>
              </div>
            </td>
          </tr>
          
           <tr class="table">
                  <td  >
                    <div align="left">Pay Bill Process Type</div>
                  </td>
                  <td  >
                    <div align="left">
                    <select id="pay_bill_type" name="pay_bill_type" onchange="getsuplementTYPE()" >
              <option value="0">--Select Pay Billl Type--</option>
              <option value="REG">--Regular--</option>
              <option value="SUP">--Supplement--</option>
               <option value="ARR">--Arrear--</option>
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
             <select name="pro_id" id="pro_id" onchange="getdetails()" ><option value="">Select Process Id</option> </select>(System Generated )
             
              </div>
            </td>
          </tr>
                     <tr class="table" id="supp"  >
                  <td  >
                    <div align="left">Supplement Type</div>
                  </td>
                  <td  >
                    <div align="left">
                    <select id="supp_type" name="supp_type"  onchange="clear_nexts()">
              <option value="0">--Select supplement Type--</option>
                 <%
                    try{
                 PreparedStatement  ps1=connection.prepareStatement("SELECT Supplement_Purpose_Id, " +
"  Supplement_Purpose " +
"FROM Hrm_Pay_Supplmnt_Purpose_Mst " +
"WHERE PROCESS_FLOW_ID='FR' " +
"ORDER BY Supplement_Purpose_Id" );
                       
                      // ps1.setInt(1,vari);
                      
                     //ResultSet   rs1=ps1.executeQuery();
                  ResultSet rss1=ps1.executeQuery();
                 while(rss1.next())
                 {
                %>
                  <option value="<%=rss1.getInt("Supplement_Purpose_Id") %>"><%=rss1.getString("Supplement_Purpose") %></option>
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
            </select>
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
                    <div align="left">Process Current Status</div>
                  </td>
                  <td  >
                    <div align="left">
                    <input type="text" size="30" name="stat" class="disab" readonly="true" maxLength="30" id="stat" />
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
                       onclick="call('Delete')" style="display:none"/>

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
    </form>
    <script type="text/javascript">document.getElementById("supp").style.display='none';</script>
    </body>
</html>