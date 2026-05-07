<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
 
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html> 
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title> Conveyance Employee Report Details</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
  
    <script type="text/javascript" src="../script/rm_conveyance_details_emp.js">  </script>
    <jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
  
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>

	
	
	<style>
.parentDisable
{
z-index:999;
width:100%;
height:100%;
display:none;
position:absolute;
top:0;
left:0;
background-color: #E8F2FC;
color: #E8F2FC;
opacity: .9;
filter: alpha(opacity=50);
}
#popup
{
width:300;
height:200;
position:absolute;
top:50%;
left:50%;
color: #000;
background-color: #E8F2FC;

}
p {

font-family: Comic Sans MS,Verdana,Helvetica,sans-serif;
font-size: 14px;
color: red;
font-weight: normal;

}
</style>
 <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
	  a
     {
    	border:none;
    	}
    	img
    	{
    	border:none;
    	}
</style>







<script type="text/javascript">



 </script>
  </head>
  <body id="bodyid" onload="loadMonth();"><form name="hrm_conveyance_emp_details" >
  <%
  
    Connection con=null;
    ResultSet rs=null;
    ResultSet rs2=null;
    
    Statement st=null;
    PreparedStatement ps=null;
    PreparedStatement ps1=null;
    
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
    UserProfile 
empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    String user_id="twad"+empid;
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oname1="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid="",ounitname=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=con.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
			oname1=results.getString("OFFICE_NAME");
                 
                 }
            results.close();
            ps.close();
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");   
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
            
             ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where accounting_unit_id not in('999','5','6') and ACCOUNTING_UNIT_OFFICE_ID=?" );
            ps.setInt(1,oid);
            results=ps.executeQuery();
                 if(results.next())
                 {
                    oname=results.getString("ACCOUNTING_UNIT_ID");
               ounitname=results.getString("ACCOUNTING_UNIT_NAME");
                   
                   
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


String acMonth=(String)session.getAttribute("acmonth");
String acYear=(String)session.getAttribute("acyear");
String unit=(String)session.getAttribute("unit");
if(acMonth!=null){
	%>
	<script type="text/javascript">

	
function seltest(){
	
	
	yearlen=document.salary_details.ac_year.length;
	monthlen=document.salary_details.ac_month.length;
	for(i=0;i<yearlen;i++)
	{
		if(document.salary_details.ac_year[i].value=='<%=acYear%>')
		{
			document.salary_details.ac_year[i].selected='selected';
		}
	}

	for(i=0;i<monthlen;i++)
	{
		if(document.salary_details.ac_month[i].value=='<%=acMonth%>')
		{
			document.salary_details.ac_month[i].selected='selected';
		}
	}
	getAccountUnit();
	len=document.salary_details.unit_name.length;
	alert(len);
	for(i=0;i<len;i++)
	{
		if(document.salary_details.unit_name[i].value=='<%=unit%>')
		{
			document.salary_details.unit_name[i].selected='selected';
		}
	}

	
	
	
}
	
	
	
	</script>
<%}
//session.setAttribute("acmonth",null);
//session.setAttribute("acyear",null);
//session.setAttribute("unit",null);
%>
    
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <center>
               <strong>Conveyance Employee  Details Report</strong></center>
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
                       value="<%=oname1%>" maxlength="30" size="43" class="disab"
                       readonly="readonly"/>
              </div>
            </td>
          </tr>
           <tr class="tdH">
	<td colspan="2" >Report Details</td>
</tr>


         
            <tr class="table">
            <td align="left">Salary Year &amp; Month
            </td>
            <td align="left">
              
                 <input type="text" name="eff_year" id="eff_year" value="<%=Curr_Year %>" maxlength="4" size="5" onchange="loadMonth()"/>
                <select name="eff_month" id="eff_month" onchange="changegroup();">
             
              
                </select>
            </td>
          </tr>
         
          <tr class="tdH">
					<td colspan="2" align="center"><input type="button" name="cli_sub" value="Submit"
						id="cli_sub" onclick="cli_submit()" align="middle">
						<input type="button" name="exit" value="Exit"
						id="exit" onclick="self.close()" align="middle"></td>
				</tr>
        </table>
        

        
        
        
        
        
        
 
  
    </form></body>
</html>
