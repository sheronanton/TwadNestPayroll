<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<title>Impound Disbursement</title>
		<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>
	    <script type="text/javascript" src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
	    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
	    <!-- <script type="text/javascript"       src="../../../../../org/Library/scripts/CalendarControl.js"></script>-->
	    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
	    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
	    <script type="text/javascript" src="../scripts/CalenderControl_ParticularMnt.js"></script>
	    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
	    <script type="text/javascript" src="../scripts/GPF_Impound_Disb_Popup.js">  </script>  
	    <style type="text/css">
			.cal {font-family:verdana; font-size:12px;}
		</style>
</head>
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

      //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

         Class.forName(strDriver.trim());
         con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
}
catch(Exception e)
{
System.out.println("Exception in connection...."+e);
}



ArrayList impoundTypes=new ArrayList();
ArrayList impoundTypes_desc=new ArrayList();

ps=con.prepareStatement("select Impound_type_id,impound_type_desc from HRM_GPF_MST_IMPOUND_TYPES " );
results=ps.executeQuery();
while(results.next()) 
{
   
   impoundTypes.add(results.getString("Impound_type_id"));
   impoundTypes_desc.add(results.getString("impound_type_desc"));
                  
    
}
results.close();
ps.close();


Calendar cal=Calendar.getInstance();
/*int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;*/
int year=Integer.parseInt(request.getParameter("acyear"));
int month =Integer.parseInt(request.getParameter("acmonth"));

String command=request.getParameter("command");
int officeId=Integer.parseInt(request.getParameter("officeid"));
String finYear=request.getParameter("finyear"); 
String unit=request.getParameter("unit");

String gpfNo=request.getParameter("gpfno");
String acMonth=request.getParameter("acmonth");
String acYear=request.getParameter("acyear");
String relMonth=request.getParameter("relmonth");
String relYear=request.getParameter("relyear");
String date=request.getParameter("date");
String typeTrans=request.getParameter("typetrans");
String typeImpound=request.getParameter("typeimpound");
String impoundDetails=request.getParameter("impounddetails");
String remark=request.getParameter("remark");
String amount=request.getParameter("amount");
String slNo=request.getParameter("slno");
System.out.println(acMonth+acYear);
if(gpfNo==null)
{
	gpfNo="";
}
if(date==null)
{
date="";	
}
if(amount==null)
{
amount="";	
}
if(slNo==null)
{
slNo="";	
}
if(remark==null)
{
	remark="";	
}

%>
 <body id="bodyid"  onload="assignyear(<%=acYear%>,<%=acMonth%>)">
 <form name="Hrm_TransJoinFormpop" id="Hrm_TransJoinFormpop"  >
 <input type="hidden" id="command" name="command"/>
 <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
        <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>GPF Impound Disbursement Details</strong>
              </div>
            </td>
          </tr>
         <tr class="tdH">
            <td colspan="2">
              <div align="left">Employee Details</div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Type of Impound</div>
            </td>
            <td>
             
              <div align="left">
                <select name="impound_type" id="impound_type" onchange="activatediv()" >
                <option value="0" >--Select Impound Type--</option>
                
                  <%
              for(int j=0;j<impoundTypes.size();j++)
              { %>
                  <option value="<%=(String)impoundTypes.get(j)%>">  <%=(String)impoundTypes_desc.get(j)%>    </option>
                  <%  }
              %>
                </select>
               
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">GPF NO<font color="#ff2121">*</font></div> 
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtGpfNo" id="txtGpfNo" maxlength="5" value="<%=gpfNo %>"  onkeypress="return  numbersonly1(event,this)"
                        onchange="call('get');"
                         size="5"/>
                       <img src="../../../../../images/c-lovi.gif" width="20"  height="20" alt="empList" onclick="servicepopup();"></img>
              </div>
            </td>
          </tr>
          
           
          <tr class="table">
            <td>
              <div align="left">Employee Name</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="comEmpId" id="comEmpId" size="40"
                       readonly="readonly" style="background-color: #ececec"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Designation</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="designation" id="designation" size="40"
                       readonly="readonly" style="background-color: #ececec"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">DOB</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtDOB" id="txtDOB" maxlength="10"
                       readonly="readonly" size="10"
                       style="background-color: #ececec"/><!--<img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.Hrm_TransJoinForm.txtDOB);" alt="Show Calendar" ></img>-->
              </div>
            </td>
          </tr>
         <tr class="table">
            <td>
              <div align="left">
                Employee ID 
               
              </div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtEmpId" id="txtEmpId" style="background-color: #ececec" readonly="readonly"   maxlength="6" size="6"/>
                                
              </div>
            </td>
          </tr>
           <tr class="table" style="display:block" id="balancediv">
            <td>
              <div align="left" >
               Balance
               
              </div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="Balance" id="Balance" style="background-color: #ececec" readonly="readonly"   maxlength="6" size="6"/>
                                
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Impound Transaction Details</div>
            </td>
          </tr>
           <tr class="table">
             <td align="left">
              <div align="left"> Transaction Sl No</div>
            </td>
            <td align="left">
            <input type="text" class="cal" name="Dis_sl_no" id="Dis_sl_no" size="2" value="<%=slNo%>" readonly/>System Genarated
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Type Of Transaction</div>
            </td>
            <td>
              <div align="left">
                <input type="radio" name="trans" id="trans" value="CR" onclick="enablefun();"/>CR
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
                <input type="radio" name="trans" id="trans" checked="checked" value="DB" onclick="disablefun();" />DB
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Account Head Code</div>
            </td>
            <td align="left">
            <input type="text" class="cal" name="acchead" id="acchead" disabled/>
            </td>
          </tr>
          <!--  <tr class="table">
           <td>
              <div align="left">
                A/C Month &amp; Year 
                <font color="#ff2121">*</font>
              </div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="ac_year1" id="ac_year1" onchange="selectActMonthByActYear()">
                <option value="Select Year">Select Year</option>
               
                </select>
                 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="ac_month1" id="ac_month1" >
                     <option value="Select Month">Select Month</option>
                </select>
              </div>
            </td>
          </tr> --> 
          
          <tr class="table">
            <td>
              <div align="left">Relative Month &amp; Year</div>
            </td>
			<td>
             <div align="left"> 
                Year : 
                <select name="rel_year" id="rel_year" onchange="getRelMonth('<%=year%>','<%=month%>')" >
                 <option value="<%=year %>" selected="selected"> <%=year %>     </option>
                 <option value="<%=(year-1)%>">   <%=(year-1)%>  </option>
                 <option value="<%=(year-2)%>">   <%=(year-2)%>  </option>
                 <option value="<%=(year-3)%>">   <%=(year-3)%>  </option>
                 <option value="<%=(year-4)%>">   <%=(year-4)%>  </option>
                 <option value="<%=(year-5)%>">   <%=(year-5)%>  </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="rel_month" id="rel_month" >
                <%
                String[] shortMonths = new DateFormatSymbols().getShortMonths();
                for(int i1=0;i1<month;i1++){
                %>
                <%
                if(i1==month){%>
                <option value="<%=month %>" selected="selected"><%=shortMonths[i1] %></option>
                <%}
                else{
                %>
                  <option value="<%=month %>"><%=shortMonths[i1] %></option>
                <%
                }}
                %>
                </select>
              </div>
            </td>
          </tr>
           <tr class="table" id="impound" style="display:none">
            <td>
              <div align="left">Impound Details</div>
            </td>
            <td align="left">
            <div align="left" id="impreg"  style="display:none">
               <input type="radio" name="install_type" id="install_type"  value='90 percentage Settlement'>90% Settlement<br>
                <input type="radio" name="install_type" id="install_type" value='Final Settlement'>Final Settlement<br>
              </div>
             
               <div align="left" id='imp2003' style="display:none">
                <input type="checkbox" name="install_type" id="install_type" value='First Settlement'>First Settlement<br>
                <input type="checkbox" name="install_type" id="install_type" value='Second Settlement'>Second Settlement<br>
                <input type="checkbox" name="install_type" id="install_type" value='Third Settlement'>Third Settlement<br>
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">Date Of Payment</div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="date" id="date" onblur="dateset()" value="<%=date %>" onkeypress="return calins(event,this);"/>
                 
                <img src="../../../../../images/calendr3.gif"  onclick="showCalendarControl(document.getElementById('date'));"  alt="Show Calendar"></img>
              </div>
            </td>
          </tr>
       
          <!---
          -->
         
          <tr class="table">
            <td>
              <div align="left">Amount</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="amount" id="amount" maxlength="10"  value="<%=amount %>" onkeypress="return filter_real(event,this,7,2)" >
                <input type="hidden" name="old_amount" id="old_amount" maxlength="10"  value="<%=amount %>" onkeypress="return filter_real(event,this,7,2)" >  
              </div>
            </td>
          </tr>
          
         
          <tr class="table">
            <td>
              <div align="left">Remarks</div>
            </td>
            <td>
              <div align="left">
                <textarea id="remarks" name="remarks" rows="4" cols="20"
                          style="algin:left;"><%=remark %></textarea>
              </div>
            </td>
          </tr>
          
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
              
              
              <input type="button" name="add" id="add" value="ADD" disabled="disabled" onclick="call('Add');chk();"/>
             
                   
                <input type="button" name="update" id="update" onclick="call('Update');" value="UPDATE"/>
                 
                <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="call('Delete')"/>
                                
              </div>
            </td>
          </tr>
          </table>
          
      </div>
        <input type="hidden" id="officeid" value="<%=officeId%>" >
        <input type="hidden" id="finyear" value="<%=finYear%>" >
        <input type="hidden" id="oldcode" value="<%=unit%>" >
        <input type="hidden" id="ac_month" value="<%=acMonth%>" >
        <input type="hidden" id="ac_year" value="<%=acYear%>" >
        <input type="hidden" id="acmonth_cal" value="<%=acMonth%>" >
        <input type="hidden" id="acyear_cal" value="<%=acYear%>" >
          
      

  <script type="text/javascript">

 /* var finyear=document.getElementById("finyear");
  //var finyear_val=finyear.options[finyear.selectedIndex].value;
  var finyear_val=document.getElementById("finyear").value;
 //var finyear_val;
  var finyear_arr=new Array(2);
  var now=new Date();
  finyear_val=finyear_val.split("-");
  var minorcmb = document.Hrm_TransJoinFormpop.ac_year;
  document.Hrm_TransJoinFormpop.ac_year.length=1;
  for(var i=0; i<finyear_val.length; i++){
  if(finyear_val[i]<=now.getFullYear()){
          var opt1 = document.createElement('option');
          opt1.value = finyear_val[i];
          opt1.innerHTML = finyear_val[i];
          minorcmb.appendChild(opt1);
          }
  }*/

 //alert(document.getElementById("txtGpfNo").value)  ;      
		if( document.getElementById("txtGpfNo").value!=""){
		//	call('get'); 
		 document.getElementById("txtGpfNo").disabled=true;
			var imlen=document.Hrm_TransJoinFormpop.impound_type.length;
		
			for(i=0;i<imlen;i++)
			{
				if(document.Hrm_TransJoinFormpop.impound_type.options[i].value=='<%=typeImpound%>')
				{
					document.Hrm_TransJoinFormpop.impound_type.options[i].selected='selected';
					document.Hrm_TransJoinFormpop.impound_type.disabled=true;
					activatediv1();
					
					}	
			}
			call('get'); 
			
			var detlen=document.Hrm_TransJoinFormpop.install_type.length;
			
			 var types='<%=impoundDetails%>'.split(",");
			 
	       
	          
	          for(j=0;j<types.length;j++){
						for(k=0;k<detlen;k++)
							{
							
					if(document.Hrm_TransJoinFormpop.install_type[k].value==types[j])
					{
					document.Hrm_TransJoinFormpop.install_type[k].checked='checked';
															
					}	
			}
	          }
			
			
			
			 var len=document.Hrm_TransJoinFormpop.rel_year.length;
			for(i=0;i<len;i++)
			{
				if(document.Hrm_TransJoinFormpop.rel_year.options[i].value=='<%=relYear%>')
				{
					document.Hrm_TransJoinFormpop.rel_year.options[i].selected='selected';
					
					}	
			}

			

			  var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
			  var k;
			for(i=0;i<12;i++)
			{
				
				if(month[i]=='<%=relMonth%>')
	            {
	                k=i;
	            
	            }

					
			}
			
			document.Hrm_TransJoinFormpop.rel_month.options[k].selected='selected';
			if('<%=typeTrans%>'=="CR"){
				document.Hrm_TransJoinFormpop.trans[0].checked=true;								
			}
			else if('<%=typeTrans%>'=="DB"){				
				document.Hrm_TransJoinFormpop.trans[1].checked=true;								
			}
			
			document.Hrm_TransJoinFormpop.add.disabled=true;
			document.Hrm_TransJoinFormpop.update.disabled=false;
			document.Hrm_TransJoinFormpop.delete1.disabled=false;
			}
		    else{
				document.Hrm_TransJoinFormpop.impound_type.disabled=false;
				 document.getElementById("txtGpfNo").disabled=false;
				document.Hrm_TransJoinFormpop.add.disabled=false;
				document.Hrm_TransJoinFormpop.update.disabled=true;
				document.Hrm_TransJoinFormpop.delete1.disabled=true;
				
		    }
        </script>        
</form>
</body>

</html>