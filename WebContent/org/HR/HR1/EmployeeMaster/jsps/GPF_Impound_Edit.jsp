<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags"  prefix="s" %>

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
     
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>GPF Subscription/Withdrawal File Upload</title>
      <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
            <script type="text/javascript" src="../scripts/GPF_Withdrawal_Details.js">  </script>
    <script type="text/javascript"
            src="../../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript"
            src="../scripts/New_Trans_Joinedit_Script_New.js"></script>
    <script type="text/javascript" src="../scripts/GPF_Upload.js"></script>
    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
    <script type="text/javascript"><!--

    function callfun1() 
    {
           var unit_id=document.getElementById("unit_name").value;
           document.getElementById("Acc_unit_code").value=unit_id;                
    } 
    function dispAlert()
    {
    	 if(document.Hrm_GPF_Impound_New.fin_year[0].selected==true)
         {
         alert("Select Financial year");
         return false;
         }
    	 else
        	 return true;        
    }
    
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

      
    var valid_extensions = /(.dbf|.DBF)$/i;
        
        function getxmlhttpObject()
        {
            if(window.XMLHttpRequest)
            {
                return new XMLHttpRequest();
            }
            else if(window.ActiveXObject)
            {
                return new ActiveXObject(Microsoft.XMLHTTP);
            }
            return null;
        }
        function loadyear_month()
            {
                     var currentTime = new Date()
                     var month = currentTime.getMonth() + 1
                     var day = currentTime.getDate()
                     var year = currentTime.getFullYear()       
                     fin_year_from="",fin_year_to="";
                     var itemcombo=document.getElementById("fin_year");
                     if(month<4)
                            year=year-1;
                     i=0;
                     while(i<2)
                     {
                            fin_year_from=year;fin_year_to=year+1;
                            var option=document.createElement("option");
                            var text=document.createTextNode(fin_year_from+"-"+fin_year_to);
                            option.setAttribute("value",fin_year_from+"-"+fin_year_to);
                            if(i==0)
                                option.setAttribute("selected","true");
                            option.appendChild(text);
                            itemcombo.appendChild(option);
                            year=year-1;i++;
                    }
            }

        function readSubDetail(tagId)
        {
       //alert(document.Hrm_GPF_Impound_New.Acc_unit_code.value);
        var months=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
        var k= document.Hrm_GPF_Impound_New.fileSubscriber.value;
        //alert(k);
        if(tagId=="with")
            k=document.Hrm_GPF_Impound_New.fileWithDraw.value;
        var pos=k.lastIndexOf("\\");
       
        var file_name=k.substring(pos+1);
        var firstLetter=file_name.charAt(0);
       
        var div_code=parseInt(file_name.substring(1,4),10);
        var typ="";
        var off_div_code=document.Hrm_GPF_Impound_New.Acc_unit_code.value;
        
        off_div_code=parseInt(off_div_code.substring(0,3),10);    
       
        var year=document.Hrm_GPF_Impound_New.fin_year.value;
        var selectYear1=year.substring(2,4);
       
         var selectYear2=year.substring(7,9);
         
        var givenYear=file_name.substring(6,8);//C0410409.DBF
        var givenMonth=file_name.substring(4,6);

        var givenYear=file_name.substring(6,8);
        var intMonth=parseInt(givenMonth,10);
       
        if(givenYear==selectYear1 && intMonth>=4 )
            innerFunc();
        else if(givenYear==selectYear2 && intMonth<=3)
            innerFunc();
          
        else
        {
        alert("Select Valid File");
         var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
         if(rowCount==11)
                       document.getElementById('tblList').deleteRow(6);
          document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
        }
        
 
                         function innerFunc()
                        {
                            if(tagId=="uploadFile_div")
                            {
                     		if((firstLetter=='C'|| firstLetter=='c') && (div_code==off_div_code) && (givenYear==selectYear1 || givenYear==selectYear2))
                        		{
                    	   	var subfile =k;
                    	   	//alert("inner k="+k);
                    	   	//alert("Inner subfile="+subfile);
                    	    var xmlhttp=getTransport();
                    	    if (xmlhttp==null)
                    	     {
                    	     alert ("Your browser does not support AJAX!");
                    	     return;
                    	     }
                    	   var url="../../../../../GPFCheckUploaded";
                    	   url=url+"?&q="+k;
                    	   typ="sub";
                    	   url=url+"&filetype="+typ;
                    	   url=url+"&sid="+Math.random();
                    	   var ch;
                    	  xmlhttp.onreadystatechange=function()
                          {
                          processResponse(xmlhttp);
                          }
                    	   xmlhttp.open("GET",url,true);
                    	   xmlhttp.send(null);
                    	   
                    	
                       }
                       else
                       {
                       alert("Select Valid Subscribe File");
                        var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
                        if(rowCount==11)
                       document.getElementById('tblList').deleteRow(6);
                       document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
                       }
                       }
                            else if(tagId=="with")
                            {
                            	if((firstLetter=='D'|| firstLetter=='D') && (div_code==off_div_code) && (givenYear==selectYear1 || givenYear==selectYear2))
                        		{
                    	   	var subfile =k;
                    	    var xmlhttp=getTransport();
                    	    if (xmlhttp==null)
                    	     {
                    	     alert ("Your browser does not support AJAX!");
                    	     return;
                    	     }
                    	   var url="../../../../../GPFCheckUploaded";
                    	   url=url+"?&q="+k;
                    	   typ="with"
                    	   url=url+"&filetype="+typ;
                    	   url=url+"&sid="+Math.random();
                    	   var ch;
                    	  xmlhttp.onreadystatechange=function()
                          {
                          processResponse(xmlhttp);
                          }
                    	   xmlhttp.open("GET",url,true);
                    	   xmlhttp.send(null);
                    	   
                    	
                       }
                       else
                       {
                       alert("Select Valid Withdraw File");
                        var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
                        if(rowCount==11)
                       document.getElementById('tblList').deleteRow(6);
                       document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
                       }
                            }
                     		
                       }

                         
                         function processResponse(xmlhttp)
                         {
                         if(xmlhttp.readyState==4)
                           {
                         	 var response=xmlhttp.responseXML.getElementsByTagName("response")[0];
                              var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                              var flag1=response.getElementsByTagName("validate")[0].firstChild.nodeValue;
                             //return flag; 
                             if(flag=="true")
                        	 {
                            	var str="";
								if(typ=="sub")
									str="This subscribe file has been already uploaded. Do u want to overwrite?";
								else
									str="This withdraw file has been already uploaded. Do u want to overwrite?"
								
                        		 var answer = confirm(str);
                        		 if (answer)
                        		 {
                        			 var month=file_name.substring(4,6);
                                     month=months[parseInt(month,10)-1];
                                     var year=file_name.substring(6,8);
                                     year="20"+year;
                                    
                                     var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
                                    if(rowCount==11)
                                    document.getElementById('tblList').deleteRow(6);
                                                 var tbody=document.getElementById("tblList");
                                                 var mycurrent_row=tbody.insertRow(6);
                                                 var cell=document.createElement("TD");
                                                 var node=document.createTextNode("Acc. Month & Year");
                                                                 cell.align="Left";
                                                                  cell.appendChild(node);
                                                                  mycurrent_row.appendChild(cell);
                                                                   mycurrent_row.style.backgroundColor="#FFFFE1";
                                                 var cell1=document.createElement("TD");
                                                 var node1=document.createTextNode(month+ " "+year);
                                                                 cell1.align="Left";
                                                                  cell1.appendChild(node1);
                                                                  mycurrent_row.appendChild(cell1)	 
                            	 }
                        		 else
                        		 {
                        			 if(typ=="sub")
                        			 document.Hrm_GPF_Impound_New.fileSubscriber.value="";
                        			 else
                        		      document.Hrm_GPF_Impound_New.fileWithDraw.value="";
                        		 }
                           	 }
                             else if(flag1=="true")
                             {
                                 if(typ=="sub")
                                 {
                                 alert("This subscribe file has been already uploaded and validated.\n Try to upload withdrawal file");
                                 document.Hrm_GPF_Impound_New.fileSubscriber.value="";
                                 }
                                 else
                                 { 
                                     alert("This withdrawal file has been already uploaded and validated");
                                	 document.Hrm_GPF_Impound_New.fileWithDraw.value="";
                                 }   
                                 
                             }
                        	 else
                        	 {
                        		 var month=file_name.substring(4,6);
                                 month=months[parseInt(month,10)-1];
                                 var year=file_name.substring(6,8);
                                 year="20"+year;
                                
                                 var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
                                if(rowCount==11)
                                document.getElementById('tblList').deleteRow(6);
                                             var tbody=document.getElementById("tblList");
                                             var mycurrent_row=tbody.insertRow(6);
                                             var cell=document.createElement("TD");
                                             var node=document.createTextNode("Acc. Month & Year");
                                                             cell.align="Left";
                                                              cell.appendChild(node);
                                                              mycurrent_row.appendChild(cell);
                                                               mycurrent_row.style.backgroundColor="#FFFFE1";
                                             var cell1=document.createElement("TD");
                                             var node1=document.createTextNode(month+ " "+year);
                                                             cell1.align="Left";
                                                              cell1.appendChild(node1);
                                                              mycurrent_row.appendChild(cell1)
                        	 }
                             
                           }                                               	
                       
                         }
        } 
      

        function validate()
        {
        if(document.Hrm_GPF_Impound_New.fin_year[0].selected==true)
        {
        alert("Select Financial year");
        document.Hrm_GPF_Impound_New.fileSubscriber.value="";
        return false;
        }
        else if(document.Hrm_GPF_Impound_New.unit_name[0].selected==true)
        {
        alert("Select Accounting Unit");
        document.Hrm_GPF_Impound_New.fileSubscriber.value="";
        return false;
        }
        else
            return true;
        }

       
         function clear_form()
            {
            document.Hrm_GPF_Impound_New.fin_year[0].selected = true;
            document.Hrm_GPF_Impound_New.unit_name[0].selected = true;
            document.Hrm_GPF_Impound_New.fileSubscriber.value=="";
            document.Hrm_GPF_Impound_New.Acc_unit_code.value="";
            document.Hrm_GPF_Impound_New.fileWithDraw.value="";
             }
        function readWithDetail(tagId)
        {
            var k= document.Hrm_GPF_Impound_New.fileSubscriber.value;
            var pos=k.lastIndexOf("\\");
            var file_name=k.substring(pos+1);
            var ch=file_name.substring(1);
           
           var wit=document.Hrm_GPF_Impound_New.fileWithDraw.value;
           var pos1=wit.lastIndexOf("\\");
            var file_name1=wit.substring(pos1+1);
            var ch1=file_name1.substring(1);
            if(ch!=ch1)
            {
            alert("Select Valid Withdraw File");
             document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
            }
            
        }
        function processDetails()
        {
         
            var txtOffId=document.Hrm_GPF_Impound_New.txtOffId.value;
           // alert(document.Hrm_GPF_Impound_New.subscribeRadio.checked);
           var oldcode=document.Hrm_GPF_Impound_New.Acc_unit_code.value;
           
            if(document.Hrm_GPF_Impound_New.unit_name.value=="000")
            {
            alert("Select Account Unit");
            }
              else if(document.Hrm_GPF_Impound_New.fileSubscriber.disabled==true && document.Hrm_GPF_Impound_New.fileWithDraw.disabled==true)
              {
              alert("Choose the file(s) to upload");
              }
           
                 else if (!valid_extensions.test(document.Hrm_GPF_Impound_New.fileSubscriber.value) && !valid_extensions.test(document.Hrm_GPF_Impound_New.fileWithDraw.value))
                {
                	 var x=document.Hrm_GPF_Impound_New.fileSubscriber.value;
                     var y=document.Hrm_GPF_Impound_New.fileWithDraw.value;
                     if(x=="" && y=="")
                     {
                         alert("No Files selected to upload");
                         document.Hrm_GPF_Impound_New.fileSubscriber.focus();
                     }
                     else
                     {
                 alert('The selected file is of the wrong type. Select DBF File..');
                document.Hrm_GPF_Impound_New.fileSubscriber.select();
                document.Hrm_GPF_Impound_New.fileSubscriber.focus();
                     }
               
                }
                         
                else
                {
                	 var x=document.Hrm_GPF_Impound_New.fileSubscriber.value;
                     var y=document.Hrm_GPF_Impound_New.fileWithDraw.value;
                     var mon1=x.substring(x.length-8,x.length-6);
                     var mon2=y.substring(y.length-8,y.length-6);
                     if(x=="" || y=="")
                     {
                      if(x=="" && y=="")
                      {
                          alert("No Files to Upload");
                      }
                      else
                      {
                    	 document.Hrm_GPF_Impound_New.action="../../../../../fileUpload.html";
	               	  	 document.Hrm_GPF_Impound_New.submit();
                      }
                     }
                     else
                     {
		                     if(mon1==mon2)
		                     {
		               	 	 document.Hrm_GPF_Impound_New.action="../../../../../fileUpload.html";
		               	  	 document.Hrm_GPF_Impound_New.submit();
		                     }
		                     else
		                     {
		                     alert("Check both the files for the same month & Year");
		                     document.Hrm_GPF_Impound_New.fileSubscriber.value="";
		                     document.Hrm_GPF_Impound_New.fileWithDraw.value="";
		                     document.Hrm_GPF_Impound_New.fileSubscriber.focus();
		                     var rowCount = document.getElementById("tblList").getElementsByTagName("TR").length;
		                     if(rowCount==11)
		                    document.getElementById('tblList').deleteRow(6);
		                     }    
                     }             	  	
                }            
        }
   
        function stateChanged()
        {
        if(xmlhttp.readyState==4)
        {
           if(xmlhttp.status==200)
            {
                alert("File Uploaded");
            }
        }
        }
        
        function displayMsg()
        {
        alert("File Uploaded");
        }
        
        function radioDisabled()
        {
        var tagId="uploadFile_div";
        document.Hrm_GPF_Impound_New.fin_year[0].selected = true;
        document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
        tagId="with";
        document.getElementById(tagId).innerHTML = document.getElementById(tagId).innerHTML; 
        document.Hrm_GPF_Impound_New.Acc_unit_code.value="";
        document.Hrm_GPF_Impound_New.withdrawradio[1].checked=true;
         var currentTime = new Date()
                  /*   var month = currentTime.getMonth() + 1
                     var day = currentTime.getDate()
                     var year = currentTime.getFullYear()       
                     fin_year_from="",fin_year_to="";
                     var itemcombo=document.getElementById("fin_year");
                     if(month<4)
                            year=year-1;
                     i=0;
                     while(i<2)
                     {
                            fin_year_from=year;fin_year_to=year+1;
                            var option=document.createElement("option");
                            var text=document.createTextNode(fin_year_from+"-"+fin_year_to);
                            option.setAttribute("value",fin_year_from+"-"+fin_year_to);
                           
                            option.appendChild(text);
                            itemcombo.appendChild(option);
                            year=year-1;i++;
                    }*/
      //  document.Hrm_GPF_Impound_New.fileSubscriber.disabled=true;
        document.Hrm_GPF_Impound_New.fileWithDraw.disabled=true;    
        }
        
        function radioEnable1(val)
        {
        if(val=="1")
         document.Hrm_GPF_Impound_New.fileSubscriber.disabled=false;
         else if(val=="2")
          document.Hrm_GPF_Impound_New.fileSubscriber.disabled=true;
          else if(val=="3")
             document.Hrm_GPF_Impound_New.fileWithDraw.disabled=false;
            else
              document.Hrm_GPF_Impound_New.fileWithDraw.disabled=true;    
        }
    function displayMont()
    {
            v=new Date();
    	 mn=v.getMonth();
    	 yr=v.getFullYear();
             var list =  document.getElementById('ac_month');
            var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
           var newListItem = document.getElementById('ac_month').appendChild(document.createElement('option'));
                newListItem.text = month[mn-1];
               newListItem.value = mn;  
            var newListItem1 = document.getElementById('ac_month').appendChild(document.createElement('option'));
                newListItem1.text = month[mn];
               newListItem1.value = mn+1;
    }

        
    --></script>
    <!-- <script type="text/javascript"       src="../../../../../org/Library/scripts/CalendarControl.js"></script>-->
    <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet"
          media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
    <script type="text/javascript" src="../scripts/GPF_Impound_Disb.js">  </script>
    <script type="text/javascript" src="../scripts/GPF_Impound.js">  </script>
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <body id="bodyid" onload="radioDisabled()">
<%
 HttpSession session=request.getSession(true);
%>
<jsp:useBean id="bea" class="Servlets.HR.HR1.EmployeeMaster.Model.GPFModel"/>
<%
ArrayList details=new ArrayList();
details=bea.getGPFImpoundDetails();

ArrayList fin_year_lst=new ArrayList();
fin_year_lst=r.getSlipYear();

String flag=request.getParameter("flag");
System.out.println("The Flag=:"+flag);
if(flag==null)
{
flag="";

}
else if(flag.equals("Inserted"))
{
%>
<script language="javascript" type="text/javascript">
alert("File Uploaded");
</script>
<%
}
else
{
%>
<script language="javascript" type="text/javascript">
alert("Files are already Uploaded");
</script>
<%
}
%>

    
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
           System.out.println("config before");
            LoadDriver ld=new LoadDriver();
            con=ld.getConnection();
           System.out.println("config finished");
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String off_old_code="";
    String ownature="";
    ArrayList unit_name=new ArrayList();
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
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_OLD_CODE,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+
            " left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+
            " inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+
            " where OFFICE_ID=?");
            ps.setInt(1,oid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oname=results.getString("OFFICE_NAME");
                    off_old_code=results.getString("OFFICE_OLD_CODE");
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
                 ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 if(results.next())
                 {
                 ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 while(results.next()) 
                 {
                     unit_name.add(results.getString(1));
                     unit_name.add(results.getString(2));
                 }
                 }
                 else
                 {
                    out.println("<script language='javascript'>");
                    out.println("alert('You Dont Have a privilage to access this page')");
                    out.println("window.close()");
                    out.println("</script>");
                 }
                 System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%"+unit_name);
                
            results.close();
            ps.close();
               
            }
    catch(SQLException e)
    {
        System.out.println(e);
    }
   %>
   <s:form enctype="multipart/form-data" name="Hrm_GPF_Impound_New" method="POST"  >
      <div align="center">
      <input type="hidden" value="<%=off_old_code%>" name="hideField">
      
        <table cellspacing="3" cellpadding="2" border="1" width="100%" id="tblList">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>SUBSCRIPTION / WITHDRAWAL FILE UPLOADING</strong>
              </div>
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
                <input type="text" name="txtOffName" id="txtOffName" maxlength="30"
                       value="<%=oname%>" size="30" class="disab"
                       readonly="readonly"/>
                                 <!--onchange="return callServer1('Load','null')" <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();">-->
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Financial Year</div>
            </td>
            <td>
              <div align="left">
              
                <select name="fin_year" id="fin_year" onchange="getAccountUnit1('<%=olevelname%>')">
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
              <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" class="disab" readonly="readonly"/>
                <select name="unit_name" id="unit_name" onchange="callfun1()" onclick="return dispAlert()">
                 <option value="">--Select Accounting Unit--</option>
              </select>
               
              
              </div>
            </td>
          </tr>
         
          <tr class="tdH">
            <td colspan="2">
              <div align="left">Subscription / Withdrawal File Upload</div>
            </td>
          </tr>
          <tr class="table">
            <td>
               <div align="left">Subscriber File &nbsp;
              
             <!-- Does it exist? If Yes <input type="radio" name="subscribeRadio" onclick="radioEnable1(1)" value="yes"/> 
              No <input type="radio" name="subscribeRadio" onclick="radioEnable1(2)" value="no"/>-->
              </div>
            </td>
            <td>
              <div align="left" id="uploadFile_div">
                <s:file name="fileSubscriber" id="fileSubscriber" onchange="readSubDetail('uploadFile_div')" onclick="return validate()"/>
              </div>
            </td>
          </tr>
        
           <tr class="table">
            <td>
              <div align="left">
                Withdrawal File &nbsp;
             If exist? 
                <input type="radio" name="withdrawradio" onclick="radioEnable1(3)"/> Yes
               <input type="radio" name="withdrawradio" onclick="radioEnable1(4)"> No
              </div>
            </td>
            <td>
              <div align="left" id="with">
                <label>
                   <s:file name="fileWithDraw" id="fileWithDraw" onchange="readSubDetail('with')" onclick="return validate()"/>
                    
                </label>
                 
              </div>
            </td>
          </tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="UPLOAD" onclick="processDetails()"/>
                 
               <input type="button" name="clear" id="clear" value="CLEAR ALL"
                       onclick="clear_form();"/>
              </div>
            </td>
          </tr>
        </table>
      </div>
    </s:form>

</body>
</html>
