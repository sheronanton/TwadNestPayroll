<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
 <script type="text/javascript" src="../scripts/GPF_Missing_DB_CR_Popup.js">  </script>
<title>Insert title here</title>
<script type="text/javascript">
function setvalue(splachead,uachead,ugpfno,relyear,relmonth,intyear,intmonth)
{

document.getElementById("spl_ac_head_code").value=splachead;
document.getElementById("ac_head_code").value=uachead;
document.getElementById("other_gpf_no").value=ugpfno;
//startwaiting(document.Hrm_TransJoinForm) ; 	 

	
 
if( document.getElementById("ac_head_code").value!="" && document.getElementById("ac_head_code").value!='No')
{
	document.Hrm_TransJoinForm.typecredit[0].checked=true;
	document.getElementById("AC_Head").style.display='block';
    document.getElementById("Other_gpfno").style.display='none';
    document.getElementById("SPL_AC_Head").style.display='none';
    acheadcode();
}
if(document.getElementById("other_gpf_no").value!="" && document.getElementById("other_gpf_no").value!='No'){
	document.Hrm_TransJoinForm.typecredit[0].checked=true;
	 document.getElementById("Other_gpfno").style.display='block';
	 document.getElementById("AC_Head").style.display='none';
	 document.getElementById("SPL_AC_Head").style.display='none';
	 getgpf1(); 
	}

 if (document.getElementById("spl_ac_head_code").value!=0 && document.getElementById("spl_ac_head_code").value!='No')
{
	document.Hrm_TransJoinForm.typecredit[1].checked=true;
	document.getElementById("SPL_AC_Head").style.display="block";     
	document.getElementById("Other_gpfno").style.display='none';
	document.getElementById("AC_Head").style.display='none';	
	document.getElementById("other_gpf_no").value="";
	document.getElementById("other_name").value="";
	document.getElementById("spl_ac_head_code").value="";
}
if(splachead.length>0 || uachead.length>0 || ugpfno){
document.Hrm_TransJoinForm.add.disabled=true;
document.Hrm_TransJoinForm.update.disabled=false;
document.Hrm_TransJoinForm.delete1.disabled=false;
}



var len=document.Hrm_TransJoinForm.rel_year.length;
for(i=0;i<len;i++)
{
	if(document.Hrm_TransJoinForm.rel_year.options[i].value==relyear)
	{
		document.Hrm_TransJoinForm.rel_year.options[i].selected='selected';
		
		}	
}

selectMonth();

  var month=new Array('1','2','3','4','5','6','7','8','9','10','11','12');
  var k;
for(i=0;i<12;i++)
{
	
	if(month[i]==relmonth)
    {
	  //  alert(month[i]);
        k=i;
    
    }

		
}
document.Hrm_TransJoinForm.rel_month.options[k].selected='selected';


//alert(intyear);
if(parseInt(intyear)>0){
	document.getElementById("intrestDiv").style.display='block';
	   document.getElementById("intrestDiv1").style.display='block';
var len=document.Hrm_TransJoinForm.int_year.length;
for(i=0;i<len;i++)
{
	if(document.Hrm_TransJoinForm.int_year.options[i].value==intyear)
	{
		document.Hrm_TransJoinForm.int_year.options[i].selected='selected';
		
		}	
}

selectMonth1();

  var month=new Array('1','2','3','4','5','6','7','8','9','10','11','12');
  var k1;
for(i=0;i<12;i++)
{
	
	if(month[i]==intmonth)
    {
	  //  alert(month[i]);
        k1=i;
    
    }

		
}
document.Hrm_TransJoinForm.int_month.options[k1].selected='selected';
}


}
</script>
</head>
<body onload="setvalue('<%=request.getParameter("splachead")!=null?request.getParameter("splachead"):"" %>','<%=request.getParameter("uachead")!=null?request.getParameter("uachead"):""  %>'
,'<%=request.getParameter("ugpfno")!=null?request.getParameter("ugpfno"):""  %>','<%=request.getParameter("relyear")!=null?request.getParameter("relyear"):""  %>','<%=request.getParameter("relmonth")!=null?request.getParameter("relmonth"):""  %>','<%=request.getParameter("intyear")!=null?request.getParameter("intyear"):""  %>','<%=request.getParameter("intmonth")!=null?request.getParameter("intmonth"):""  %>')">
     <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    Connection connection=null;
    ResultSet results=null;
    ResultSet results1=null;
    ResultSet results2=null;
    String type=null;
    String spl_hcode=null;
    ArrayList spl_achead=new ArrayList();
    ArrayList atype=new ArrayList();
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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
 
  try
  {
	  ps=con.prepareStatement("select type,ac_head from HRM_GPF_SPL_ACHEAD");
	  results=ps.executeQuery();
	  while(results.next())
	  {
		  type=results.getString("type");
		  spl_hcode=results.getString("ac_head");
		  spl_achead.add(spl_hcode);
		  atype.add(type);
	  }
  }
  catch(Exception e)
  {
	System.out.println("Exception in "+e);  
  }



String missingType=request.getParameter("missingtype");

String gpfNo=request.getParameter("gpfno");
String amount=request.getParameter("amount");
String relMonth=request.getParameter("relmonth");
String relYear=request.getParameter("relyear");

if(missingType.equalsIgnoreCase("CR"))
{
	missingType="Debit";
	}else{
		missingType="Credit";
	}


String uGpfNo=request.getParameter("ugpfno");
String uAmount=request.getParameter("uamount");
String uRemark=request.getParameter("uremark");
String uAcHead=request.getParameter("uachead");
//String uRelMonth=request.getParameter("urelmonth");
String uRelYear=request.getParameter("urelyear");
String seqNo=request.getParameter("seqno");
String spl_uAcHead=request.getParameter("splachead");

String command=request.getParameter("command");

if(command.equalsIgnoreCase("update"))
{%>

<%}

if(uGpfNo==null||uGpfNo.equalsIgnoreCase("No"))
{
	uGpfNo="";	
}
if(uAcHead==null||uAcHead.equalsIgnoreCase("No"))
{
	uAcHead="";	
}
if(spl_uAcHead==null||spl_uAcHead.equalsIgnoreCase("No"))
{
	spl_uAcHead="";	
}
if(uAmount==null)
{
	uAmount="";	
}
if(uRemark==null||uRemark.equalsIgnoreCase("noRemark"))
{
	uRemark="";	
}


%>
 <form name="Hrm_TransJoinForm" id="Hrm_TransJoinForm">
 <table cellspacing="3" cellpadding="2" border="1" width="100%" class="table">
<tr class="tdH"> 
	<td colspan="2"><u>Corresponding <%=missingType %> Details</u></td>
	
</tr>
<tr>
	<td>Select</td>
	<td>
	<!-- <input type="radio" name="typecredit" onclick="show()" />A/C Head -->
	<input type="radio" name="typecredit" onclick="show()" />Other GPF_NO
	<input type="radio" name="typecredit" onclick="show()" />Spl A/C Head
	</td>
</tr>
<tr>
<td colspan="2" >
<table id="AC_Head" style="display:none">
<tr>

	<td>AC Head code</td> 
	<td><input type="text" id="ac_head_code" onblur="acheadcode()" value="<%=uAcHead %>" />
	<img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup();"></img>
	</td>
</tr>
<tr>
	<td>Description</td> 
	<td><input type="text" id="descr" disabled="disabled" size="40" ></input></td>
	
	
</tr>

</table>
<input type="hidden" id="missingType" value="<%=missingType %>">
</td>
</tr>
<tr>
<td colspan="2">
<table id="Other_gpfno"  style="display:none" >

<tr>
	<td>GPF_No</td> 
	<td><input type="text" id="other_gpf_no" value="<%=uGpfNo %>" onblur="getgpf1()"/><img src="../../../../../images/c-lovi.gif" width="20"
                     height="20" alt="empList" onclick="servicepopup11();"></img>
    </td>
    </tr>
    <tr>
	<td>Employee Name</td> 
	<td><input type="text" id="other_name" disabled="disabled"/></td>
</tr>


</table>
</td>
</tr>
<tr>
<td colspan="2" >
<table id="SPL_AC_Head" style="display:none">
<tr>

	<td>SPL AC Head code</td>
	</tr>
	<tr> 
	<td><select id="spl_ac_head_code" onchange="splacheadcode()"  >
	<option value='0'>--Select Spl Head Code-- </option>
	<%
	for (int i=0;i<spl_achead.size();i++){
		%>
	
	<option value='<%=spl_achead.get(i)%>'><%=spl_achead.get(i)%></option>
	<%} %>
	</select>
	</td>
	
</tr>
</table>
</td>
</tr>
<tr><td>Amount </td> <td><input type="text" id="amount" value="<%=uAmount %>" onkeypress="return filter_real(event,this,5,2)"></input></td></tr>
<tr class="tdH"><td colspan="2"> </td>
</tr>
<% Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
String slipyear="";
try{
     ps=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED" );
           
          results=ps.executeQuery();
                 if(results.next()) 
                 {
                 slipyear=results.getString("SLIP_ISSUED_FIN_YEAR");
                 }
     }
  catch(Exception e)
                 {
                 e.printStackTrace();
                 }
              String strArr[] = slipyear.split("-");   
              int intyear=Integer.parseInt(strArr[1].replace(" ",""));
int month = cal.get(Calendar.MONTH) + 1;
%>
 <tr class="table">
           <td>
              <div align="left">Relating Month &amp; Year</div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="rel_year" id="rel_year" onchange="selectMonth('<%=year %>')" disabled>
               <%for(int i=1971;i<year;i++){ %>
               <option value="<%=i%>"><%=i %></option>
               <%} %>
                  <option value="<%=year %>" selected="selected"> <%=year %>     </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="rel_month" id="rel_month" disabled>
                
                </select>
              </div>
            </td>
          </tr>
<tr class="table">
            <td>
             <div align="left" id="intrestDiv1" style="display: none">
            <input type="hidden" name="IntCalDate" id="IntCalDate">
              <div align="left">Interest calculate Month &amp; Year</div></div>
            </td>
            <td>
              <div align="left" id="intrestDiv" style="display: none">
                Year : 
                <select name="int_year" id="int_year" onchange="selectMonth1('<%=intyear %>')">
                 <option value="0">Select</option>
               <%for(int i=1971;i<intyear;i++){ %>
              
               <option value="<%=i%>"><%=i %></option>
               <%} %>
                  <option value="<%=intyear %>" > <%=intyear %>     </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="int_month" id="int_month" >
                
                </select>
              </div>
            </td>
          </tr>
<tr>
<td>Remarks</td><td> <textarea id="remarks" cols="20" rows="5" ><%=uRemark %></textarea> </td>
</tr>

<tr>
	<td align="center" colspan="2">
		<input type="button" value="Add" id="add" name="add" onclick="add1()" />
		<input type="button" value="Update" id="update" name="update" onclick="update1()" disabled="disabled"/>
		<input type="button" value="Delete" id="delete1" name="delete1" onclick="delete111()" disabled="disabled" />
	</td>
</tr>

</table>

<input type="hidden" id="missamount" value="<%=amount %>" ></input>
<input type="hidden" id="seqno" value="<%=seqNo %>" ></input>


</form>

<script type="text/javascript">





</script>


</body>
</html>