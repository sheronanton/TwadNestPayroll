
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
    <title>Pay Bill Process Details - (ADD)</title>
    
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/Bill_process_script.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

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
function reloadpage()
{
alert("HELLO");
self.location="Hrm_Pay_Bill_Processing_JSP.jsp";
}
</script>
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
  
   String Month=request.getParameter("month");
            
  %>
  <body id="bodyid" onload="loadMonth();">
  <!-- onload="call('get');" -->
  <br/>
  
  <form name="func_as_pay_ele_form" id="func_as_pay_ele_form">
<input type="hidden" name="hidd" id="hidd" />
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="75%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong></strong>
              </div><br></br>
            </td>
          </tr>
         
          
          
          
           
            
          
          
        
       
                
          
              
            
            <tr class="table">
                  <td  colspan=2>
                    <div align="left">Successfully Created Paybill for the Month of <%=Month %> .</div>
                  </td>
                 
                </tr>
                  
                <tr class="tdH">
                  <td  colspan="2">
                   <div align="center">
                    <input type="button" name="cmdsubmit" value="Go To Paybill Processing"
                   id="cmdsubmit" onclick="self.location='Hrm_Pay_Bill_Processing_JSP.jsp'" align="middle" style="display:none"/> 
                 
                   <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
                   </div>
                  </td>
                  
                </tr>
                	
        </table>


        <div id="pop1" class="parentDisable">
<table  id="popup">

<tr><td><a href="#" ><img src="loader.gif"></img></a></td></tr>
</table>
</div> 
     
      </div>
    </form>
        <script type="text/javascript">document.getElementById("supp").style.display='none';</script>
    </body>
</html>