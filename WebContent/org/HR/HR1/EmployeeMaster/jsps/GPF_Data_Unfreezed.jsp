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
    <title>GPF Data Unfreeze Details 
    </title>
    
    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>

    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
    <script type="text/javascript" src="../scripts/GPF_Data_Unfreezed.js">  </script>
    
   <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <body id="bodyid">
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
                <strong>GPF Data Unfreeze</strong>
              </div>
            </td>
          </tr>           
                      <input type="hidden" name="txtOffId" id="txtOffId" maxlength="6"
                       value="<%=oid%>" size="6" class="disab"
                       readonly="readonly"/>
                 
                <!--onchange="return callServer1('Load','null')" <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();">-->
                                
               <input type="hidden" name="txtOfflevel" id="txtOffLevel"
                       value="<%=olevelname%>" maxlength="30" size="43"
                       class="disab" readonly="readonly"/>           
                        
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
                Month &amp; Year 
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
           <tr class="table">
          	<td>
              <div align="left">
               Select
              </div>
            </td>
            <td>
              <div align="left">
             
              <input type="radio" name="withdrawradio"  value="subscription" />Subscription
                                      &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
             <input type="radio" name="withdrawradio"  value="withdrawl" />Withdrawl&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input type="radio" name="withdrawradio"  value="Impound" />Impound           
              </div>
            </td>
          </tr>
         
        </table>
         
         <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
               align="center">
          <tr>
            <td class="tdH">
              <div align="center">
              <input type="button" name="unfreeze" id="unfreeze" value="UNFREEZE" onclick="unfreezegpf();"/> 
              </div>
            </td>
       </table>
      </div>
    </form></body>
</html>