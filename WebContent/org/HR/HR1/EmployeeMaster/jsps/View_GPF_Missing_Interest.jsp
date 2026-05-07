<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
  <%@ page import="java.sql.*,java.util.*,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="java.util.Date"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View GPF Missing CR/DB Interest Details</title>
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
 	<script>
 function VisibleOfficeType()
{
var iframe=document.getElementById("SpecificOffType");
iframe.style.display='inline';
iframe.style.visibility='visible';
var iframe1=document.getElementById("show");
iframe1.style.display='none';
iframe1.style.visibility='hidden';

}
function clearbydesg()
{
var iframe1=document.getElementById("show");
iframe1.style.display='none';
iframe1.style.visibility='hidden';
}
function HideOfficeType()
{
var iframe1=document.getElementById("SpecificOffType");
iframe1.style.display='none';
iframe1.style.visibility='hidden';
var iframe2=document.getElementById("show");
iframe2.style.display='none';
iframe2.style.visibility='hidden';

}
 	var http = getHTTPObject();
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

function report3()
{
//alert("");
	document.iii.action="../../../../../GPF_Missing_Interest?command=report1";
	document.iii.submit();
	
	
}

function report2()
{
var flag=0;
	 for(var i=0;i<document.iii.inter.length;i++)
		{
		if(document.iii.inter[i].checked)
			{
		flag=1;
		var serial=document.iii.inter[i].value;
		
	document.iii.action="../../../../../GPF_Missing_Interest?command=report2&serial_no="+serial;
	document.iii.submit();
	      }
	
	
        }
if(flag==0)
{
		alert("Choose any one");
}
}

function recalculate1()
{
	//alert("");
		var flag=0;
		
			
		
	for(var i=0;i<document.iii.inter.length;i++)
		{
			
			
			if(document.iii.inter[i].checked)
			{
		flag=1;
		var serial=document.iii.inter[i].value;
		//alert(serial);
		var url = "../../../../../GPF_Missing_Interest?command=recalculate&serial_no="+serial;
		//alert(url);
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpResponse;
	http.send(null);
	
	}
}
if(flag==0)
{
		alert("Choose any one");
}
}

function handleHttpResponse() {

	if (http.readyState == 4) {
		
		alert("Recalculated Successfully");
		
	
	}
}
 function LoadData(){

	// var elmnt=document.iii.elements;

	// var count=0;


	// for(var i=0;i<elmnt.length;i++)
	// {

	//        if(elmnt[i].type=="radio" && elmnt[i].name=="inter")
	//        {
	//                count++;        
	 //       }
	// }
	
		var flag=0;
		
			
		
		for(var i=0;i<document.iii.inter.length;i++)
		{
			
			
			if(document.iii.inter[i].checked)
			{
				flag=1;
				var serial=document.iii.inter[i].value;
				//alert(serial);
				window.open("View_Missing_Interest_Balance.jsp?jrnl="+serial);
			}
			
			
		}
		if(flag==0)
		{
			alert("Choose any one");	
		}
		
	
		}
function checkrecalculate()
{
var flag=0;
		//alert("");
			
		
		for(var i=0;i<document.iii.inter.length;i++)
		{
			
			
			if(document.iii.inter[i].checked)
			{
				flag=1;
				var serial=document.iii.status[i].value;
				
				if(serial=="YES")
				{
				
				document.iii.recalculate.disabled=true;
				
				}
				else
				{
				
					document.iii.recalculate.disabled=false;
				}
			}
			
			
		}
}
	function getDetails()
	{
	var type="";
	if(document.iii.OffType[0].checked==false && document.iii.OffType[1].checked==false)
	{
	alert("Select Journal ref Date");
	}
	if(document.iii.OffType[0].checked==true)
		{
		type="type=all";
		}
		else
		{
		if(document.iii.cmbsgroup.value.length>0){
		type="type=specific&date="+document.iii.cmbsgroup.value;
		}
		else
		{
		alert("Select Journal ref Date");
		return false;
		}
		}
	var url = "../../../../../ViewGPF_Missing_Interest?"+type;
	http.open("GET", url, true);
	http.onreadystatechange = handleHttpres;
	http.send(null);
	}
	function handleHttpres()
	{
	 if(http.readyState==4)
			        { 
			            if(http.status==200)
			            {  
			                var iframe=document.getElementById("show");
			                 iframe.style.display='inline';
			                 iframe.style.visibility='visible';
			                 iframe.focus();
			                
			               
			               
			                // alert(navigator.appName);
			                // alert(navigator.appName.indexOf('Microsoft'));
			             //  alert( http.responseText);
			                
			                if(navigator.appName.indexOf('Microsoft')!=-1)
			                iframe.innerHTML=http.responseText;
			                else
			                iframe.innerText=http.responseText;
			                iframe.innerHTML=http.responseText;
			               
			            }
			        }
	}

 
 </script>
</head>
<body>
<form name="iii" method="post" >
 <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
     Connection connection=null;
int count=0,var=1,counter=0;
  ResultSet rs1=null;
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

  <table align="center" width="100%">
   <tr>
                  <td colspan='2' class="tdH" align="center"><strong>View GPF Missing CR/DB Interest Details</strong> </td>
                </tr>
                
        <tr class="table" id="divselect" style="display:block">                  
                 <td colspan="3" ><input type="radio" name="OffType" value="All" id="OffType" onclick="HideOfficeType();"  >All&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				    <input type="radio" name="OffType" id="OffType" value="Specific" onclick="VisibleOfficeType()">Specific	

                         
        </tr>
         <tr><td>
        <div style="display:none" id="SpecificOffType" >
        <table border="0" cellpadding="0" cellspacing="0"
                                   width="100%">
       <tr class="table" id="divselect" style="display:block">                  
                <td> 
              
                       Select Financial Year :&nbsp;&nbsp;                  
                </td>               
        
                  <td>
                    <div align="left">
                  
                   <select name="cmbsgroup" id="cmbsgroup" onchange="clearbydesg()">
                <option value="">Select </option>
                        <%
          
           try
           {
           ps=con.prepareStatement("select distinct(to_char(JOURNAL_REF_DATE,'dd/mm/yyyy')) as ref_date from HRM_GPF_MISSING_CR_DB_MST");
            rs=ps.executeQuery();
              int strcode=0;
               
            while(rs.next())
            {       
            String date= rs.getString("ref_date");
           String fin []= date.split("/") ; 
           date=(Integer.parseInt(fin [2])-1)+"-"+ (Integer.parseInt(fin [2])) ;   
                out.println("<option value='"+rs.getString("ref_date")+"'>"+date+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
           finally
          {
                rs.close();
                ps.close();
          
          }    
                
        %>
               
               </select> 
               </div>
                  </td>
                  
           </tr>
           
           </table>
                       </div>   </td></tr>
                       <tr class="table"><td align="center"><input type="button" value="Submit" onclick="getDetails()">
           </td></tr>
        </table>
        <br>
        <br>
        <div style="display:none" id="show">
</div>
    </form>
</body>

</html>