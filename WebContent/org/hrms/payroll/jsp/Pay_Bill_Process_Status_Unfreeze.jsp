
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
    <title>Pay Bill Process Status Updation</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

<script type="text/javascript">

function reloadpage(id)
{


javascript:location.href='Pay_Bill_Process_Status_Unfreeze.jsp?officeID='+id.value;
}
</script>
    <script type="text/javascript" src="../script/Pay_Bill_Process_Status_Unfreeze.js">  </script>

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
  String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
      
  LoadDriver ld=new LoadDriver();
 connection= ld.getConnection();
 int unitid1=0;
 int acc_off_id=0;
  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    String user_id="twad"+empid;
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
  
    int process_year=0,process_month=0;
    
    try
    {
           
           /** ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
           ps.close();**/
           
           try
           {
           	oid=Integer.parseInt(request.getParameter("officeID"));
           }
           catch(Exception e)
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
           }
           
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
  <body id="bodyid">
  <!-- onload="call('get');" -->
  <br/>
  
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">
<input type="hidden" name="hidd" id="hidd" />
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Unfreeze Paybill Process ID Status</strong>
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
              <input type="text"  size="6" name="off_id"  value="<%=oid %>"  id="off_id" onblur="reloadpage(this)" />
               <img src="../../../../images/c-lovi.gif" onclick="jobpopup()" alt="" id="off_img" name="off_img"></img>  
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
            <select size="1" name="unit_id" id="unit_id" tabindex="1"  >
                   
                      <%
                    
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=connection.prepareStatement(getWing);
                            ps.setInt(1,oid);
                          //  ps.setInt(2,empid);
                          //  ps.setInt(3,oid);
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
          <select name="pay_bill_Group_id" id="pay_bill_Group_id" onchange="clear_details()">
                   
                    <%
                    try{
                                     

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
                    
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } 
                    
           
    %>
                    </select> </div>
          </td>
          </tr>
          <%
        String sq="SELECT PAY_PROCESS_YEAR,PAY_PROCESS_MONTH FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE PAY_PROCESS_ID=(SELECT MAX(PAY_PROCESS_ID) FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE ACCOUNTING_FOR_OFFICE_ID="+oid+")";
        ps=connection.prepareStatement(sq);
        rs=ps.executeQuery();
        if(rs.next())
        {
     	process_year=rs.getInt("PAY_PROCESS_YEAR");
     	process_month=rs.getInt("PAY_PROCESS_MONTH");
        }
         %>
                <tr class="table">
            <td >
              <div align="left">
           Process Year &amp; Month <font color="#e70000">*</font>
              </div>
            </td>
            <td >
              <div align="left">
             <input type="text" size="5" name="pro_year" maxLength="4" value="<%= process_year %>"  id="pro_year" readonly="readonly" onchange="loadMonth();" /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <select id="smonth" name="smonth" onchange=" process_id(); take_year();" >
        	<option value="">-Select Month-</option>
              <option value="<%=process_month %>"><%=monthNames[process_month-1] %></option>
              <% if(process_month!=1) {%>
              <option value="<%=process_month-1 %>"><%=monthNames[process_month-2] %></option>
              <%}%>
            </select>
              </div>
            </td>
          </tr>
          
                
          
              
            
           
                  <tr class="table">
                  <td  >
                    <div align="left">Pay Bill Process ID</div>
                  </td>
                  <td  >
                    <div align="left">
                    <select id="pay_bill_type" name="pay_bill_type"   onchange="getStatusId()" >
              <option value="">--Select Pay Process Id--</option>
          
            </select>
                    </div>
                  </td>
                </tr>
                
                     <tr class="table" >
                  <td  >
                    <div align="left">Pay Bill Process Status</div>
                  </td>
                  <td  id="supp_type" style="color:blue">
                    
                 <%
            
                    }
                    catch(Exception ee)
                    {
                    ee.getMessage();
                    }
                    %>
           
                  </td>
                </tr>
                <tr class="tdH">
                  <td  colspan="2">
                   <div align="center">
                    <input type="button" name="cmdsubmit" value="Unfreeze"
                   id="cmdsubmit" onclick="call('Add')" align="middle"/> 
                   <input type="button" name="clear_n" value="Clear"
                   id="clear_n" onclick="clear1()" align="middle"/>
                   <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
                   </div>
                  </td>
                  
                </tr>
                	
        </table>


     
     
      </div>
    </form>
        
    </body>
</html>