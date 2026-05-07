<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<jsp:useBean id="bean" class="Servlets.HR.HR1.EmployeeMaster.Model.GPFModel" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; 
charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>GPF FAS Journal Adjustment</title>
    <script type="text/javascript"          
src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
     <script type="text/javascript" src="../scripts/GPF_Withdrawal_Details.js">  </script>
       <script type="text/javascript" src="../scripts/GPF_FAS_Journal_Adjustment.js">  </script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <body id="bodyid" onload="loadMonth()">
  <%

  %>
  <form name="Hrm_TransJoinForm" method="Post" id="Hrm_TransJoinForm">
      <%
  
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

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int oid=0,unit_id=0,i=0;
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
/*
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
*/%>

      <div align="center" id="xxx">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>FAS JOURNAL ADJUSTMENT DETAILS</strong>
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
                    s=oadd1;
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
              <div align="left">Accounting Unit     <font color="#ff2121">*</font></div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" class="disab" readonly="readonly"/>
              <select size="1" name="unit_name" id="unit_name" onchange="callfun1();" onclick="giveAlert()">
          <option>Select Account Unit Id</option>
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
               <select name="ac_year" id="ac_year" onchange="selectActMonthByActYear1();">
                <option value="0">Select Year</option>
                </select>
                
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                 Month : 
                <select name="ac_month" id="ac_month" onchange="loadAccHeadCodes()">
                    <option value="0">Select Month</option>
                </select>
              </div>
            </td>
          </tr>
         <tr class="table">
          <td>
              <div align="left">Account Head Code     <font color="#ff2121">*</font></div>
            </td>
            <td>
              <div align="left">
             <select name="Acc_Head_Code" id="Acc_Head_Code" onchange="loadData()" onclick="check()">
                    <option value="0">Select Acc. Head Code</option>
                </select>
                  <input type="text" name="headCodeDesc" id="headCodeDesc" maxlength="70" size="50" class="disab"/>
              </div>
            </td>
           
          </tr>
           </tr>
         <tr class="table">
          <td>
              <div align="left">Total Value as per Uploaded Data</div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Total_Up_Data" id="Total_Up_Data" maxlength="10" size="6" class="disab" readonly/>
              </div>
            </td>
           
          </tr>
          
          <tr class="table">
          <td>
              <div align="left">Total Value as per Trial Balance</div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Total_Trial_Balance" id="Total_Trial_Balance" maxlength="10" size="10" class="disab" readonly/>
              </div>
            </td>
           
          </tr>
          
          <tr class="table">
          <td>
              <div align="left">Difference</div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Total_Diff" id="Total_Diff" maxlength="10" size="10" class="disab" readonly/>
              </div>
            </td>
           
          </tr>
	  <tr class="table">
          <td>
              <div align="left">Month & Year of Adjustment Journal To be made</div>
            </td>
            <td>
              <div align="left">
               Month : 
                <select name="ToBeMadeMonth" id="ToBeMadeMonth" onchange="clearYear()">
                  <option value="0">Month</option>
                </select>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
               Year : 
                <select name="ToBeMadeYear" id="ToBeMadeYear" onchange="datefun()">
                  <option value="0">Year</option>
                </select>
              </div>
              <div id="toBeMonthYear"></div>
            </td>
           
          </tr>
       
          
          <tr class="table">
          <td>
              <div align="left">Journal Ref. No.   </div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="JournalRef" id="JournalRef" maxlength="10" size="10" class="disab"/>
              </div>
            </td>
           
          </tr>
          
           <tr class="table">
          <td>
              <div align="left">Remarks</div>
            </td>
            <td>
              <div align="left">
               <textarea rows="4" cols="40" name="txtRemarks" id="txtRemarks" class="disab">
               </textarea>
              </div>
            </td>
           
          </tr>
</table>
<table id="subm" cellspacing="3" cellpadding="2" border="1" width="100%" class="table">
    <tbody id="tblList" class="table" style="border-color:rgb(49,49,255);" ></tbody>
    <tr class="tdH">
    <td colspan="15">
    <div align="center">
                <input type="button" name="Adj_Update" id="Adj_Update" value="Update" onclick="updateAdjustment()"/>
            </div>
    </td>
    </tr>
</table>
</div>
</div>
    </form>
    </body>
</html>