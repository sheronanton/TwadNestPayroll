<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>DA Arrear Bill Report</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>

        <script type="text/javascript" src="../script/hrm_pay_da_arrear_month_updation.js">  </script>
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
 <script type="text/javascript">
function gosubmit(com)
{
//alert("hai");
	if(com=='C')
	{
		var al=document.getElementById("color").value='C';
		//alert("cc===>"+al);
		document.getElementById("pop1").style.display='';
	document.getElementById("popup").style.display='';
		}
		else
		{	
		var es=	document.getElementById("color").value='B';
		document.getElementById("pop1").style.display='';
	document.getElementById("popup").style.display='';
		//alert("ddd==>"+es);
			}
	//document.getElementById("pop1").style.display='';
	//document.getElementById("popup").style.display='';
	//var val=nullCheck();
	//alert(val);
	//if(val==true)
		document.salary_details.submit();
}
	

	

 </script>
  </head>
  <body id="bodyid" onload="loadMonth();"><form name="salary_details" method="post" action="../../../../hrm_pay_DA_Arrear_Report" onsubmit="return nullCheck();">

       <%
  
    Connection con=null;
    ResultSet rs=null;
    Statement st=null;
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

       //     ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
               <strong>DA Arrear Bill Report </strong></center>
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
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left">Accounting Unit Code </td> 
	<td align="left" ><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                            //ps.setInt(2,empid);
                            //ps.setInt(3,oid);
                            rs=ps.executeQuery();
                          
                              if(rs.next())
                              {
                              out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+">"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+rs.getInt("ACCOUNTING_UNIT_ID"));
                              System.out.println(".."+rs.getString("ACCOUNTING_UNIT_NAME"));
                              System.out.println(".."+rs.getInt("OFFICE_WING_SINO"));
                              }
                          System.out.println(oid+" "+oname);
                          ps.close();
                          rs.close();
                          }
                              else
                              {
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                rs=ps.executeQuery();
                                 if(rs.next())
                                    unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs.close();
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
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
		</td>
</tr>
<tr  class="table">
	<td align="left" >Accounting For Office Code</td> 
	<td align="left"><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
	
                      <%
                    try{
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                    }
                    else
                    { ps=con.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
+"  OFFICE_NAME " 
+"FROM " 
+"  (SELECT ACCOUNTING_UNIT_ID, " 
+"    ACCOUNTING_FOR_OFFICE_ID " 
+"  FROM FAS_MST_ACCT_UNIT_OFFICES " 
+"  WHERE ACCOUNTING_UNIT_ID=? " 
+"  ) ACC " 
+"JOIN " 
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='CR'" 
+"  ) OFF " 
+"ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID"
);
                        ps.setInt(1,unitid1);
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(rs.next())
                            {
                              out.println("<option value="+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+">"+rs.getString("OFFICE_NAME")+"</option>");                           
                              
                           
                           
                            }
}
                    
                } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                finally
                {
                
                }  
                %>
                    </select></td>
</tr>
          <tr class="tdH">
            <td colspan="2">
            DA Arrear Details
            </td>
          </tr>
           <tr>
          <td class="table">DA Rate Sl.No</td>
          <td class="table">
            <input type="text" name="da_slno" maxlength="3" 
                   id="da_slno"  size="4"  value="" readonly="readonly"/>
             
                   
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding No</td>
          <td class="table">
            <input type="text" name="board_pro" size="50" maxlength="50"
                   id="board_pro"  readonly="readonly"/>
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding Date</td>
          <td class="table">
           <input type="text" name="board_pro_date" id="board_pro_date" maxlength="10" size="11" readonly="readonly"/>
			
          </td>
        </tr>
         <tr>
          <td class="table">DA Arrear DUE Percent</td>
          <td class="table">
            <input type="text" name="da_rate" size="3" maxlength="2"
                   id="da_rate"   readonly="readonly"/>    %
          </td>
        </tr>
           <tr>
          <td class="table">DA Arrear DRAWN Percent</td>
          <td class="table">
            <input type="text" name="da_drawn_rate" size="3" maxlength="2"
                   id="da_drawn_rate"   readonly="readonly"/>    %
          </td>
        </tr>
        
        <tbody id="bo">
         <tr>
          <td class="table">Date Effective From</td>
          <td class="table">
           <input type="text" name="date_from" id="date_from" maxlength="10" size="11" readonly="readonly"/>
			
          </td>
        </tr>
        
        
        
         <tr>
          <td class="table">Date Effective To</td>
          <td class="table">
            <input type="text" name="date_to" id="date_to" maxlength="10" size="11" readonly="readonly"/>
			
          </td>
        </tr>
             </tbody> 
         <tr >
          <td class="table">Date Arrear Processing Months</td>
          <td class="table" id="damonth">
            

          </td>
        </tr>
          
          <tr class="tdH">
            <td colspan="2">
            
            </td>
          </tr>
            <tr class="table">
            <td align="left">DA Arrear Process Year &amp; Month
            </td>
            <td align="left">
              
                 <input type="text" name="eff_year" id="eff_year" value="<%=Curr_Year %>" maxlength="4" size="5" onblur="loadMonth();"/>
                <select name="eff_month" id="eff_month" onchange="getPayProcess()">
           
                </select>
            </td>
          </tr>
           <tr  class="table">
	<td align="left" > Pay Bill Group</td> 
	<td align="left">
		<select id="pay_bill_group_id" name="pay_bill_group_id"   style="width:300px;margin:5px 0 5px 0" onchange="getPayProcess()">
              
                <%
              try
              {
              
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
									
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                         PreparedStatement   pss1=con.prepareStatement(sql);
                            pss1.setString(1,user_id);
                            pss1.setInt(2,oid);
	                        pss1.setInt(3,oid);
	                       
	                       ResultSet rs1=pss1.executeQuery();
                         while(rs1.next())
                        {
                              System.out.println(" pay bill group "+rs1.getString("PAY_BILL_GROUP_DESC"));
                              out.println("<option value="+rs1.getString("PAY_BILL_GROUP_ID")+">"+rs1.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                
                }
                else{        
              
              
              
              
              
              st=con.createStatement();
                 rs=st.executeQuery("SELECT OFFICE_ID,  PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST where office_id="+oid);
                 while(rs.next())
                 {
                   String pay_bill_group=rs.getString("PAY_BILL_GROUP_ID");
                    
                          
                         out.println("<option value='"+pay_bill_group+"'>"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");
                       
                  
                        
                 }
                 rs.close();
              }
              }
              catch(Exception e)
              {
                    System.out.println("Err2:"+e.getMessage());
              }              
            %>
              
              
            </select>  
                         
	</td>
</tr>
<tr class="table">
            <td >
              <div align="left">
          Pay Bill Process ID
              </div>
            </td>
            <td >
              <div align="left">
            
             <select id="pro_id" name="pro_id"  style="width:300px;margin:5px 0 5px 0">
             
            </select>
              </div>
            </td>
          </tr>

<tr  class="table"  style="display:none">
	<td align="left" >Report Color Format</td> 
	<td align="left">
		<select id="color" name="color" >
         <option value="C">Color</option>
          <option value="B">Without Color</option>
        </select>  
	</td>
</tr>


          
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <select  name="output" id="output" >
                <option value="PDF">PDF</option><option value="EXCEL">EXCEL</option></select>
       <input type="button" name="print" id="print" value="PRINT" onclick="gosubmit('B')"/>
         <input type="button" name="view" id="view" value="View" onclick="gosubmit('C')"/>
          <input type="submit" style="display: none" name="Processing" id="Processing" value="Download Report" />
         <input type="button" name="clear" id="clear" value="CLEAR ALL" onclick="location.reload(true);"/>
         <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close()" align="middle">
              </div>
            </td>
          </tr>
        </table>
      </div>
  <div id="pop1" style="z-index:999;width:100%;height:100%;display:none;position:absolute;top:0;left:0;background-color: #E8F2FC;color: #E8F2FC;opacity: .9;filter: alpha(opacity=50);">
<table  id="popup" style="width:300;height:200;position:absolute;top:50%;left:50%;color: #000;background-color: #E8F2FC;">

<tr><td><a href="#" ><img src="loader.gif"></img></a></td></tr>

<tr><td><p>Report is to be generated ...............</p>
</td></tr>
</table>
</div>
    </form></body>
</html>
