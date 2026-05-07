<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Pay Bill Sub Group Details</title>
     <script type="text/javascript" src="../script/NewOfficeAttachmentValidation1.js" >    
    </script>
    <script type="text/javascript" src="../script/selectOfficeAttached.js" >    
    </script>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../script/Hrm_PayBill_SubGroupjs.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <script>
  function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
     
     </script>
 <%
  
  Connection con=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  ResultSet rs=null;
  
  
  try
  {
  
            ResourceBundle rss=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rss.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rss.getString("Config.DSN");
            String strhostname=rss.getString("Config.HOST_NAME");
            String strportno=rss.getString("Config.PORT_NUMBER");
            String strsid=rss.getString("Config.SID");
            String strdbusername=rss.getString("Config.USER_NAME");
            String strdbpassword=rss.getString("Config.PASSWORD");

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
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
           //COM_MST_OFFICES_VIEW
            ps=con.prepareStatement("SELECT aa.OFFICE_ID, " +
"  aa.office_name, " +
"  bb.ACCOUNTING_UNIT_ID " +
"FROM " +
"  (SELECT p.OFFICE_ID, " +
"    v.office_name " +
"  FROM HRM_EMP_CURRENT_POSTING p, " +
"    com_mst_offices_view v " +
"  WHERE EMPLOYEE_ID=? " +
"  AND v.office_id  = p.office_id " +
"  )aa " +
"LEFT OUTER JOIN " +
"  (SELECT * " +
"  FROM FAS_MST_ACCT_UNITS " +
"  WHERE accounting_unit_id NOT IN('999','5','6') " +
"  )bb " +
"ON aa.OFFICE_ID=bb.ACCOUNTING_UNIT_OFFICE_ID");
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                    oname=results.getString("office_name");
                    unit_id=results.getInt("ACCOUNTING_UNIT_ID");
                 
                 }
            results.close();
            ps.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>

   <body id="bodyid">
  
        <table  cellspacing="1" cellpadding="3" width="100%" class="table">
                    <tr>
                        <td class="tdH">
                            <center>                           
                            <h3>Pay Bill Sub Group Details</h3>                            
                            </center>
                        </td>
                    </tr>                    
        </table>
        <form name="FrmPaybillsubgroup" id="FrmPaybillsubgroup">                
                                 
                            <table  cellspacing="3" cellpadding="1"  width="100%">
                                  
                                  <tr class="tdTitle">
                                    <td colspan="3">
                                     <div align="left">
                                       <strong>Office Details</strong>
                                     </div>
                                    </td>
                                   </tr>
                             
                                   <tr class="table">
                                     <td style="width: 193px">
                               
                                             Office ID                                        
                                       </td>
                                     <td style="width: 3px">                          
                                   <input type="text" name="txtOffice_Id" maxlength="4" size="6" id="txtOffice_Id" value="<%=oid%>" class="disab" readonly="readonly" onkeypress="return  numbersonly1(event,this)" onblur="call('loadname');"/>
                                   </td>
                              </tr>
                                      <tr class="table">
                                   <td>
                                     <div align="left">Office Name</div>
                                   </td>
                                   <td colspan="2">
                                 <div align="left">
                                  <input type="text" name="txtOffice_name" id="txtOffice_name" value="<%=oname%>" class="disab" readonly="readonly" style="width: 400px"/>
                              </div>
                            </td>
                                </tr>
                                <tr class="table">
                                   <td>
                                     <div align="left">Accounting Unit ID</div>
                                   </td>
                                   <td colspan="2">
                                 <div align="left">
                                 <input type="text" name="ac_unit" id="ac_unit"   value="<%=unit_id %>"  class="disab" readonly="readonly" style="width: 242px">
                                 
                              </div>
                            </td>
                                </tr>
                        
           
          <tr class="tdTitle">
            <td colspan="3">
              <div align="left">
                <strong>Pay Bill Group Details</strong>
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">
             Pay Bill Main Group ID
            </div>
            </td>
            <td colspan="2">
              <div align="left">
             <select name="paybillgroupid" id="paybillgroupid" onchange="call('get')">
                    <option value="0">---Select Pay Bill--- </option>
                   <% try
                    {
                   ps=con.prepareStatement("select PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC from HRM_PAY_BILL_GROUP_MST where office_id="+oid +" order by PAY_BILL_GROUP_ID" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                %>
                  <option value="<%=rs.getString("PAY_BILL_GROUP_ID") %>"><%=rs.getString("PAY_BILL_GROUP_ID") %>-<%=rs.getString("PAY_BILL_GROUP_DESC") %>
                  
                  </option>
                 <%
                }rs.close();
                 ps.close();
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
            <td>
              <div align="left">Pay Bill Sub Group ID
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="txtsubgrpid" id="txtsubgrpid" 
                        maxlength="3" />                       
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td>
              <div align="left">Pay Bill Sub Group Description
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="txtsubgrpdesc" id="txtsubgrpdesc" 
                        maxlength="60" size="60"/>                       
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td>
              <div align="left">Pay Bill Sub Group Short Description
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="txtsubgrpshortdesc" id="txtsubgrpshortdesc" 
                        maxlength="60" size="60"/>                       
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Order Sequence No
               </div>
            </td>
             <td>
              <input type="text" name="order_seq_no" id="order_seq_no" onkeypress="return isNumberKey(event)" ></input>
            </td>
            </tr>
       
             <tr class="tdTitle">
                  <td colspan="3">
                  <div align="center">
                   <input type="button" name="add" id="add" value="ADD"
                       onclick="call('Add')"/>

                <input type="button" name="update" id="update"
                       onclick="call('Update')" value="UPDATE"/>

                <input type="button" name="delete1" id="delete1" value="DELETE"  style = "display:none" 
                       onclick="call('Delete')"/>
                
                <input type="button" name="validate" id="validate" value="VALIDATE"
                       onclick="call('validate')"/>

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="clearall()"
                       />
                  
                  </div>
                  </td>
                  </tr>
                 
                </table>            
       
        <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
         <tr>
          <td class="table">Existing Details</td>
           <td class="table" style="width: 266px">
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>


      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>
            Pay Bill Main Group ID
          </th>
         <th>
            Pay Bill Sub Group ID
          </th>  
          <th>
            Pay Bill Sub Group Description
          </th>  
          <th>
            Pay Bill Sub Group Short Description
          </th>    
          <th>
            Order Sequence No
          </th>    
      </tr>
         
          <tbody id="tblList" class="table">       
          </tbody>

      </table>
    <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></center>
        </td>
          </tr>
        <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="TXT">TEXT</option>
                            </select>
          <input type="button" name="print" id="print" value="REPORT" onclick= "return call('print')"/>
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
         
      </table>

    </form>
    </body>
</html>