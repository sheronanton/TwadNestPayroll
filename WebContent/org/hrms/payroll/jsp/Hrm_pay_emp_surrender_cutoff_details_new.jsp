<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
   <title>Last Surrender Date Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="/jquerycalendar/jquery-ui.css" rel="stylesheet" media="screen"/>

<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Surrender_cutoff_details_new.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
  <script type="text/javascript" src="../script/com_payroll_script.js"></script>
  <SCRIPT type="text/javascript" src="/newstyle/jquery.min.js"></SCRIPT>
<SCRIPT type="text/javascript" src="/newstyle/jquery.easing.1.3.js"></SCRIPT>
  <SCRIPT type="text/javascript" src="../script/sorttable.js"></SCRIPT>
  
</head>
<style type="text/css">

table.sortable thead {
    background-color:#eee;
    color:blue;
    font-weight: bold;
    cursor: default;
}
table.sortable {
  background-color: #eee;
  font-size: 12px;
  width: 100%;
}
table.sortable th {
  background: #6E6E6E url("../../../../images/tablesorterbg.png") no-repeat 0 -3px;
  cursor: pointer;
  height: auto;
  padding: 5px 0 5px 30px;
  text-align: left;
}
table.sortable td {
  color: green;
  padding: 5px;
}
table.sortable .headerSortUp {
  background-image: url("../../../../images/tablesorterasc.png");
}
table.sortable .headerSortDown {
  background-image: url("../../../../images/tablesorterdesc.png");
} 
</style>

<script type="text/javascript">
$(document).ready(function() {

  $("#my-table-sorter").tablesorter();
  
});
</script> 
<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}
function Leavecutoffreport()
{

    var yer=document.Leave_cutoff_other_details_Frm.output.value;
	document.Leave_cutoff_other_details_Frm.action="../../../../Leave_cutoff_other_details_serv?output="+yer;
    document.Leave_cutoff_other_details_Frm.method="POST";
    document.Leave_cutoff_other_details_Frm.submit();

}

 
 
</script>

     <script type="text/javascript" src="../script/NewOfficeAttachmentValidation1.js" >    
    </script>
    <script type="text/javascript" src="../script/selectOfficeAttached.js" >    
    </script>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
   

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  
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

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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

   <body id="bodyid" onload="call1('get');">
  
        <table   cellspacing="1"   cellpadding="3" width="100%" class="table">
                    <tr>
                        <td class="tdH">
                            <center>                           
                            <h3>Last Surrender Date Details of Employees</h3>                            
                            </center>
                        </td>
                    </tr>                    
        </table>
        <form name="hrm_pay_emp_surr_date" id="hrm_pay_emp_surr_date">                
                                 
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
                                     <div align="left">Pay Bill Group ID</div>
                                   </td>
                                   <td colspan="2">
                                 <div align="left">
                                  <select size="1" name="pay_group_id" id="pay_group_id" onchange="call1('get')" >
                      
                  <%
                   
                 
                       try
                       {
                        System.out.println(oid);
                   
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
								//	+"  AND ACCOUNTING_UNIT_ID=? " 
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                            ps=con.prepareStatement(sql);
                            ps.setString(1,user_id);
                            ps.setInt(2,oid);
	                        ps.setInt(3,oid);
	                        
	                        rs=ps.executeQuery();
                         while(rs.next())
                        {
                            
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                        
                        
                        }
                        else
                        {                         
                        
                        ps=con.prepareStatement("select PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC from HRM_PAY_BILL_GROUP_MST where OFFICE_ID=? ");
                        ps.setInt(1,oid);
                       
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                       
                            // used to load the bank details for the first office of combo box
                        while(rs.next())
                        {
                            
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                        }
                   }
                   catch(Exception e)
                   {
                   System.out.println("Error on group :"+e);
                   }
                    
               
               
                %>
                    
                    </select>
                              </div>
                            </td>
                                </tr>
           
          <tr class="tdTitle">
            <td colspan="3">
              <div align="left">
                <strong>Employee Details</strong>
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td>
              <div align="left">Employee Id
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="emp_id" id="emp_id"  onblur="getEmployee();"
                        maxlength="5" />                       
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td>
              <div align="left">Employee Name
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="emp_name" id="emp_name" readonly="readonly"
                        maxlength="20" size="20"/>                       
              </div>
            </td>
          </tr>
          
          <tr class="table">
            <td>
              <div align="left">Designation
               </div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" name="desig" id="desig"  readonly="readonly"
                       maxlength="20" size="20"/>                       
              </div>
            </td>
          </tr>
           <tr class="tdTitle">
            <td colspan="3">
              <div align="left">
                <strong>Surrender Date Details</strong>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td >
              <div align="left">
                Newly Joined Employee
              </div>
            </td>
            <td colspan="2" >
              <div align="left">
                <strong><input type="radio" name="newjoin" id="yesj" onclick="Disable_lastSurrender()">Yes <input type="radio" name="newjoin" checked id="noj" onclick="Disable_lastSurrender()" >No </strong>
              </div>
            </td>
          </tr>
        <tr id="sur">
           	<td  class="table">
              <div align="left">Last EL Surrender availed Date</div>
            </td>
            <td colspan="2" class="table">
              <div align="left">
        <input type="text" name="surrender_date"
			id="surrender_date" value="" maxlength="10"
			onfocus="javascript:vDateType='3'; "
			onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>
            <img id="fromimg" src="../../../../images/calendr3.gif" 
            onclick="showCalendarControl(document.hrm_pay_emp_surr_date.surrender_date,0,0);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)   
              </div>
            </td>
          </tr>   <tr  class="table" >
	<td align="left" colspan="" width="45%"> Remarks</td> 
	<td align="left" colspan="2" width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
       
             <tr class="tdTitle">
                  <td colspan="3">
                  <div align="center">
                   <input type="button" name="add" id="add" value="ADD"
                       onclick="call1('Add');"/>

                <input type="button" disabled="disabled" name="update" id="update"
                       onclick="call1('Update')" value="UPDATE"/>

                <input type="button" disabled="disabled" name="delete1" id="delete1" value="DELETE"
                       onclick="call1('Delete')"/>

                <input type="button" disabled="disabled" name="validate" id="validate" value="VALIDATE"
                       onclick="call1('validate')"/>

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="location.reload(true)"
                       />
                       <input type="button" name="exit" id="exit" value="EXIT" onclick="self.close()"
                       />
                  
                  </div>
                  </td>
                  </tr>
                 
                </table>            
       
        <table   cellspacing="3" cellpadding="2" border="1" width="100%"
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


 <table class="sortable" border="1" width="100%">
           
       <thead>
       <tr >
          <th  width="10%" >
            Select
          </th>
          <th  width="15%" >
           Employee Id
          </th>
         <th width="25%" >
                 Employee Name
          </th>  
          <th width="25%" >
            Designation
          </th>  
          <th width="25%" >
           Last Surrender Date
          </th>    
            </tr>
      </thead>
         
          
          <tbody  id="tblList" class="tablesorter" >       
          </tbody>

      </table>
    <table id="Exit"  cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
       
         
      </table>

    </form>
    </body>
</html>