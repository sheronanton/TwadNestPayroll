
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


    <script type="text/javascript" src="../script/Pay_Bill_Process_Status_Updation_closed_off.js">  </script>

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
  
		   try
			 {
				   String sqls="SELECT A.OFFICE_ID, " +
				"  OFFICE_OLD_CODE " +
				" FROM " +
				"  (SELECT OFFICE_ID FROM HRM_EMP_CURRENT_POSTING WHERE EMPLOYEE_ID="+empid+" " +
				"  )A " +
				" LEFT OUTER JOIN " +
				"  (SELECT OFFICE_ID,OFFICE_OLD_CODE FROM com_mst_offices " +
				"  )B " +
				" ON A.OFFICE_ID=B.OFFICE_ID";
				//System.out.println("sqls------>"+sqls);
            ps=connection.prepareStatement(sqls);
          //  ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_OLD_CODE");
                 
                 }
                // System.out.println("oid------>"+oid);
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
  <body id="bodyid" onload="loadMonth();">
  <!-- onload="call('get');" -->
  <br/>
  
  <form name="pay_bill_status_updation_cl_off" id="pay_bill_status_updation_cl_off">
<input type="hidden" name="hidd" id="hidd" />
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Pay Bill Process Status Updation for Closed Office</strong> 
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
              Closed Office ID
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
             Closed Office Name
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='NC'" 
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
          <select name="pay_bill_Group_id" id="pay_bill_Group_id">
                   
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
                    else{                   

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
                    }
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
             <input type="text" size="5" name="pro_year" maxLength="4" value="<%= year %>"  id="pro_year" onchange="loadMonth();" /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <select id="smonth" name="smonth" onchange="process_id(); take_year();" >
              <option value="">--Select Month--</option>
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
                  <td  >
                    <div align="left">
                    <select  name="supp_type"  id="supp_type">
              <option value="">--Select Pay Process Status ID--</option>
                 <%
                    try{
                    String sql="";
                    if(oid==5000)
                    sql="select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC from HRM_PAY_BILLPROCESS_STATUS_MST" ;
                    else
                    sql="select PAY_BILL_PROCESS_STATUS_ID,PAY_BILL_PROCESS_STATUS_DESC from HRM_PAY_BILLPROCESS_STATUS_MST where PAY_BILL_PROCESS_STATUS_ID=7" ;
                 PreparedStatement  ps1=connection.prepareStatement(sql);
                       
                      // ps1.setInt(1,vari);
                      
                     //ResultSet   rs1=ps1.executeQuery();
                  ResultSet rss1=ps1.executeQuery();
                 while(rss1.next())
                 {
                %>
                  <option value="<%=rss1.getInt("PAY_BILL_PROCESS_STATUS_ID") %>"><%=rss1.getInt("PAY_BILL_PROCESS_STATUS_ID")+"-"+rss1.getString("PAY_BILL_PROCESS_STATUS_DESC") %></option>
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
                <tr class="tdH">
                  <td  colspan="2">
                   <div align="center">
                    <input type="button" name="cmdsubmit" value="Update"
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