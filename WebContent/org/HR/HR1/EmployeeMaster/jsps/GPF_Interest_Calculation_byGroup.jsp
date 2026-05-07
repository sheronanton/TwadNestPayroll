<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; 
charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>GPF Regular Interest Calculation-(Full)</title>
    <script type="text/javascript"
            
src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
     <script type="text/javascript" src="../scripts/GPF_Withdrawal_Details.js">  </script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<style>
.preContentcheck {
 position:absolute;
 width:300px;
 height:100px;
 border:#333 1px solid;
 text-align:center;
 z-index:9999;
 /*margin:230px auto 0px auto;*/
 background-color:#fff;

}
</style>
<script>
function numbersonly1(e,t)
    {
        var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          //document.HRE_EmployeeServiceDetails.txtSNo.focus();
          return true;
        
        }
        if ( unicode!=8 && unicode !=9  )
        {
            if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
                return false ;
        }
     }
function getHTTPObject() {
	if (typeof XMLHttpRequest != 'undefined') {
	return new XMLHttpRequest();
	}
	try {
	return new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
	try {
	return new ActiveXObject("Microsoft.XMLHTTP");
	} catch (e) {}
	}
	return false;
	}

	var http = getHTTPObject();



	
	function handleHttpResponse() {

	if (http.readyState == 4) {
		document.body.style.cursor = "default";
		
		document.getElementById("PHPDATA").innerHTML="";
		alert("GPF Regular Interest Calculation completed");
		document.Hrm_TransJoinForm.show.disabled=true;
		document.Hrm_TransJoinForm.Viewinterestbutt.disabled=false;
	//var temp ="I am stephan";
	
	}else{
		document.body.style.cursor = "wait";
		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../../images/loading_bar.gif /></td></tr></table>";
		document.getElementById("PHPDATA").innerHTML=temp;
		}
	}

function checkrange()
{
	var fin_year=document.getElementById("fin_year").value;
	var fromGpf=document.getElementById("fromGpf").value;
		var toGpf=document.getElementById("toGpf").value;
		if(fin_year==0)
		{
			alert("Select Financial Year");
		}
		else if(fromGpf.length==0)
		{
		alert("enter From GpF No");
		}
		else if(toGpf.length==0)
		{
		alert("enter To GpF No");
		}
		else
		{
		
		//alert(fin_year);
		
	var url = "../../../../../GPF_Interest_Calculation?type=check&fin_year="+fin_year+"&fromGpf="+fromGpf+"&toGpf="+toGpf;
	http.open("GET", url, true);
	http.onreadystatechange = function()
                                        {
                                            //requesthandle(req);
                                            if(http.readyState==4)
                                            { 
                                                  if(http.status==200)
                                                  { 
                                                     var baseResponse=http.responseXML.getElementsByTagName("response")[0];
                                                     var count = baseResponse.getElementsByTagName("count")[0].firstChild.nodeValue;
                                                     if(parseInt(count)>200)
                                                     {
                                                     alert("Range should not be exceed 200 - Speed Process ");
														return false;
                                                     }
                                                     else
                                                     {
                                                     LoadData();
                                                     }
                                                  }
                                                  }
                                                  }
	http.send(null);
		}
		
		
		
}
	function LoadData(){
	var fromGpf=document.getElementById("fromGpf").value;
		var toGpf=document.getElementById("toGpf").value;
		
	   var stat = confirm("Full Interest already calculated,Do u want to Recalculate");
	   var recalculate='';
	if (stat == true)
      {
      recalculate='yes';
	}
	else
	{
	recalculate='no';
	}
		var fin_year=document.getElementById("fin_year").value;
		
		if(fin_year==0)
		{
			alert("Select Financial Year");
		}
		else if(fromGpf.length==0)
		{
		alert("enter From GpF No");
		}
		else if(toGpf.length==0)
		{
		alert("enter To GpF No");
		}
		else
		{
		document.Hrm_TransJoinForm.show.disabled=true;
		//alert(fin_year);
		
	var url = "../../../../../GPF_Interest_Calculation?type=group&fin_year="+fin_year+"&fromGpf="+fromGpf+"&toGpf="+toGpf+"&recalculate="+recalculate;
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
		}
	}
function viewinterest()
 {
 window.open("../../../../../org/HR/HR1/EmployeeMaster/jsps/View_Interest.jsp");
 }
</script>




  </head>
  <body id="bodyid" >
  <form name="Hrm_TransJoinForm" method="Post" id="Hrm_TransJoinForm" action="../../../../../GPF_Interest_Calculation" >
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
    fin_year_lst=r.getSlipYear_basecuryear();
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
%>
<br></br><br></br>
      <div align="center" id="xxx">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Regular Interest Calculation-(Full)</strong>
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
                <select name="fin_year" id="fin_year" >
                  <option value=0>--Select Financial Year--</option>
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
          <tr>
           <td>
              <div align="left">GPF NO</div>
            </td>
            <td>
              <div align="left"> From:&nbsp; <input type="text" name="fromGpf" id="fromGpf"   onkeypress="return numbersonly1(event,this);" />
            &nbsp;  To:&nbsp; <input type="text" name="toGpf" id="toGpf"  onkeypress="return numbersonly1(event,this);" />
              </div>
              </td>
              </tr>
        
     
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="show" id="show" value="Submit" onclick="checkrange()"  />
                &nbsp;&nbsp;&nbsp;&nbsp;<input type="submit" id="Viewinterestbutt" name="Viewinterestbutt" value="View Interest" onclick="viewinterest()" disabled />
                    </div>
            </td>
          </tr>
        </table>
    

      </div>      
   

    </form>
    <div id="PHPDATA" > </div>
    </body>
</html>