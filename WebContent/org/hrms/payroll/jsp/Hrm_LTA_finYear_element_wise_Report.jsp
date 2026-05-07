<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
 
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>LTA Details</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


 <script type="text/javascript">
 
 
 
function getTransport()
{
 var req = false;
 try 
 {
       req= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) 
 {
       try 
       {
            req = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) 
       {
            req = false;
       }
 }
 if (!req && typeof XMLHttpRequest != 'undefined') 
 {
       req = new XMLHttpRequest();
 }   
 return req;
}
 
 function getAccountUnit(){
	//alert("Account unit");
    var finyear=document.getElementById("fin_year");
    var finyear_val=finyear.options[finyear.selectedIndex].value;
    var finyear_arr=new Array(2);
    var now=new Date();
    finyear_val=finyear_val.split("-");
    if(document.getElementById("process_year")!=null){
    var minorcmb = document.Hrm_LTA_details.process_year;
    document.Hrm_LTA_details.process_year.length=1;
    for(var i=0; i<finyear_val.length; i++){
    if(finyear_val[i]<=now.getFullYear()){
            var opt1 = document.createElement('option');
            opt1.value = finyear_val[i];
            opt1.innerHTML = finyear_val[i];
            minorcmb.appendChild(opt1);
            }
    }}
        var office_lvl=document.getElementById("txtOffLevel").value;
        var office_id=document.getElementById("txtOffId").value;
        var fin_year=document.getElementById("fin_year").value;
        var url="../../../../AccountUnitServlet?office_lvl="+office_lvl+"&fin_year="+fin_year+"&office_id="+office_id;
      //alert(url)
        var req=getTransport();
            req.open("POST",url,true);
            req.onreadystatechange=function(){
                handleResponse(req);
            } 
            req.send(null);
}
function handleResponse(req)
{
//alert("handle response");
   if(req.readyState==4)
    {
	   //alert("readyState=4");
         if(req.status==200)
        {
        	
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
          
            var tagcommand=baseResponse.getElementsByTagName("command")[0];
            var Command=tagcommand.firstChild.nodeValue;
           
            if(Command=="Add")
            {
                addRow(baseResponse);
            }
            else if(Command=="sessionout")
            {
                alert('Session is closed');
                try{
                }catch(e){}
                self.close();
                return;
            }
            else if(Command=="disp")
            {
                dispRow(baseResponse);
            }
            else if(Command=="dispEmp")
            {
                dispEmpRow(baseResponse);
            }
            
            else if(Command=="dispDesign")
            {
                dispDesignRow(baseResponse);
            }
            else if(Command=="Show")
            {
                loadRow(baseResponse);      
            }
         /*   else if(Command=="Validate"){
                var result=baseResponse.getElementsByTagName("result")[0].firstChild.nodeValue;
                if(result=="Fail")
                    alert("The Corresponding Files are already validated");
                else
                    alert("Successfully Validated");
            }*/
        
            else if(Command=="AccountUnit"){
                var minorcmb = document.getElementById("unit_name");
                document.getElementById("unit_name").length=1;
                var acc_unit_id = baseResponse.getElementsByTagName("acc_unit_id"); 
                var acc_unit_name = baseResponse.getElementsByTagName("acc_unit_name");
                for(var i=0; i<acc_unit_id.length; i++){
                             var opt1 = document.createElement('option');
                             opt1.value = acc_unit_id[i].firstChild.nodeValue;
                             opt1.innerHTML = acc_unit_name[i].firstChild.nodeValue;
                             minorcmb.appendChild(opt1);
                } 
                document.getElementById("process_year").selectedIndex=0;
                document.getElementById("process_month").selectedIndex=0;
                document.getElementById("lta_type").selectedIndex=0;
               // getdetails();
            }
            else if(Command=="getsubgroup"){
            	alert("dfsd"+baseresponse);
            	loadsubgroup(baseresponse);
            }
          /*  else if(Command=="Error"){

            	var tagresult=baseResponse.getElementsByTagName("result")[0];
                var result=tagresult.firstChild.nodeValue;
               //	window.open('../../../../../org/HR/HR1/EmployeeMaster/jsps/GPF_ErrorList.jsp','Error List','width=300,height=200,menubar=yes,status=yes,location=yes,toolbar=yes,scrollbars=yes');
               	var winemp= window.open("GPF_ErrorList.jsp","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
                winemp.moveTo(250,250); 
                winemp.focus();
        	               
               	if(result=="Valid" && balValue=="true")
               		document.getElementById("Validate").disabled = false;
               	else
               		document.getElementById("Validate").disabled = true;
            }*/
    }
}
}
function getAccvalue()
{
	 var unit_id=document.getElementById("unit_name").value;
    
    document.getElementById("Acc_unit_code").value=unit_id;	
    document.getElementById("process_year").selectedIndex=0;
    document.getElementById("process_month").selectedIndex=0;
    document.getElementById("lta_type").selectedIndex=0;
  
}

function selActMonthByActYear_with(){
	
	 v=new Date();
     curr_mn=v.getMonth();
     curr_yr=v.getFullYear();
    var acyear=document.getElementById("process_year");
    var year_combo_len=acyear.length;
    var year1=acyear.options[1].value;  
    var year2;
    if(year_combo_len>2)
    	year2=acyear.options[2].value;
    else
    	year2=0;
    var sel_year=acyear.options[acyear.selectedIndex].value;
    var start_months = new Array('APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
    var start_months_val = new Array(4,5,6,7,8,9,10,11,12);
    var end_months = new Array('JAN','FEB','MAR');
    var end_months_val = new Array(1,2,3);
    var minorcmb = document.Hrm_LTA_details.process_month;
     document.Hrm_LTA_details.process_month.length=1;
   
    if(parseInt(sel_year)==parseInt(year1)){
    	if(parseInt(sel_year)==parseInt(curr_yr)){
    		for(var i=0; i<parseInt(curr_mn-2); i++)
    	    {
    	         var opt1 = document.createElement('option');
    	         opt1.value = start_months_val[i];
    	         opt1.innerHTML = start_months[i];
    	         minorcmb.appendChild(opt1);
    	    }
    	}
    	else{
        for(var i=0; i<start_months.length; i++){
            var opt1 = document.createElement('option');
            opt1.value = start_months_val[i];
            opt1.innerHTML = start_months[i];
            minorcmb.appendChild(opt1);
        }
    	}
    }
    else if(parseInt(sel_year)==parseInt(year2)){
    for(var i=0; i<end_months.length; i++){
            var opt1 = document.createElement('option');
            opt1.value = end_months_val[i];
            opt1.innerHTML = end_months[i];
            minorcmb.appendChild(opt1);
        }
    }
    else if(parseInt(sel_year)==0){
    	alert("select");
    }
    
    document.getElementById("process_month").selectedIndex=0;
    document.getElementById("lta_type").selectedIndex=0;
    //getdetails();
}

function getdetails()
{
var val=checknull();
if(val==true)
{

	   var officeid=document.getElementById("txtOffId").value;
	   var process_month=document.forms[0].process_month.value;
	   var process_year=document.forms[0].process_year.value;
	   var unit=document.forms[0].Acc_unit_code.value;
	   var lta_type=document.forms[0].lta_type.value;
   
       var url="process_month="+process_month+"&process_year="+process_year+"&unit="+unit+"&lta_type="+lta_type+"&officeid="+officeid;
//var url="process_month="+process_month+"&process_year="+process_year+"&unit="+unit;
//alert(url)
	    document.Hrm_LTA_details.action="Hrm_LTA_Report_Ele_det_rep.jsp?"+url;
		document.Hrm_LTA_details.method="POST";
		document.Hrm_LTA_details.submit();
	}

}
function checknull()
{
  
   if(document.getElementById("fin_year").selectedIndex==0)
   {
       alert("Please Select Financial Year ");
       document.getElementById("fin_year").focus();
       return false;
   }
  else if(document.getElementById("unit_name").selectedIndex==0)
   {
       alert("Please Select Accounting Unit Name ");
       document.getElementById("unit_name").focus();
       return false;
   }
   else if(document.getElementById("process_year").selectedIndex==0)
   {
       alert("Please Select Process Year ");
       document.getElementById("process_year").focus();
       return false;
   }
   else if(document.getElementById("process_month").selectedIndex==0)
   {
        alert("Please Select Process Month ");
        document.getElementById("process_month").focus();
        return false;
   }
  else if(document.getElementById("lta_type").selectedIndex==0)
   {
       alert("Please Select LTA Type ");
        document.getElementById("lta_type").focus();
       return false;
   }

 return true;

}

 </script>
 

  </head>
 <body id="bodyid"  >
  <form name="Hrm_LTA_details" id="Hrm_LTA_details">
      <%
  try{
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
    fin_year_lst=r.getFinancialYear();
    
   // System.out.println("fin_year_lst      now"+fin_year_lst);
    HttpSession session=request.getSession(false);
    UserProfile 
empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    int month = cal.get(Calendar.MONTH) + 1;
  //  System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING	 where EMPLOYEE_ID=?" );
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
               //     System.out.println("unit_name ::"+unit_name);
                    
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
//System.out.println("accId"+accId+"offId"+officeId+"month"+Ac_mnth+"year"+Ac_year);


String acMonth=(String)session.getAttribute("acmonth");
String acYear=(String)session.getAttribute("acyear");
String unit=(String)session.getAttribute("unit");
if(acMonth!=null){
	%>
	<script type="text/javascript">
	function che(){
	alert(document.getElementById("fin_year").value);
	getAccountUnit();
	selectActMonthByActYear();
	seltest();
	}
	
	
function seltest(){
	
	
	yearlen=document.Hrm_TransJoinForm.ac_year.length;
	monthlen=document.Hrm_TransJoinForm.ac_month.length;
	for(i=0;i<yearlen;i++)
	{
		if(document.Hrm_TransJoinForm.ac_year[i].value=='<%=acYear%>')
		{
			document.Hrm_TransJoinForm.ac_year[i].selected='selected';
		}
	}

	for(i=0;i<monthlen;i++)
	{
		if(document.Hrm_TransJoinForm.ac_month[i].value=='<%=acMonth%>')
		{
			document.Hrm_TransJoinForm.ac_month[i].selected='selected';
		}
	}
	getAccountUnit();
	len=document.Hrm_TransJoinForm.unit_name.length;
	
	for(i=0;i<len;i++)
	{
		if(document.Hrm_TransJoinForm.unit_name[i].value=='<%=unit%>')
		{
			document.Hrm_TransJoinForm.unit_name[i].selected='selected';
		}
	}

	
	
	
}
	
	
	
	</script>
<%}
//session.setAttribute("acmonth",null);
//session.setAttribute("acyear",null);
//session.setAttribute("unit",null);
%>
 
  
    <input type="hidden" id="acm" value="<%=acMonth%>" >
    <input type="hidden" id="acy" value="<%=acYear%>" >
    <input type="hidden" id="uc" value="<%=unit%>" >
  
  
    <div align="center" id="xxx">
        <table width="100%" style="border:1px solid #0489B1">
          <tr style="height:30px">
            <td style="color: #fff;padding-left:5px;" bgcolor="#006699" colspan="8" >
              <div align="center">
                <strong>Long Term Advance Element wise Report</strong>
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
          <tr class="table" style="display:none">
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
          <tr class="table" style="display:none">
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
                    s="\n"+oadd1;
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
              <div align="left">Accounting Unit</div>
            </td>
            <td>
              <div align="left">
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" disabled="disabled" />
              <select size="1" name="unit_name" id="unit_name" onchange="getAccvalue();" >
          <option value="0">Select Account Unit Id</option>
          </select>
                
              </div>
            </td>
           
          </tr>
          <tr class="table">
           <td>
              <div align="left">
                Process Month &amp; Year 
                <font color="#ff2121">*</font>
              </div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="process_year" id=process_year onchange="selActMonthByActYear_with()">
                <option value="0">Select Year</option>
               
                </select>
                 

                Month : 
                <select name="process_month" id="process_month" onchange="">
                     <option value="0">Select Month</option>
                </select>
                
              </div>
            </td>
          </tr>
          
          <tr >
          <td>LTA Type</td>
          <td>
         <select name="lta_type" id=lta_type onchange="clearPage();">
         <option>---Select LTA Type---</option>
               <%
               String sql="SELECT LTA_CODE, LTA_DESC, OLD_LOAN_CODE, AC_HEAD_CODE FROM HRM_LTA_TYPE_MST ";
               ps=con.prepareStatement(sql);
               rs=ps.executeQuery();
               while(rs.next())
               {
               out.print("<option value='"+rs.getString("LTA_CODE")+"'>"+rs.getString("LTA_DESC")+" ");
               
               }

               
               
                %>
               
                </select>
                 
          
          
          
          </tr>
          <tr  align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699">
          <td colspan='2' align="center"><input type="button" value="Submit" onclick="getdetails();" >
       <input type="button" value="Exit" onclick="self.close();" ></td>
          </tr>
            </table>
   
 









     <%}catch(Exception e){out.println("The Error"+e);} %>  
   
</div>


    </form>
    </body>
</html>