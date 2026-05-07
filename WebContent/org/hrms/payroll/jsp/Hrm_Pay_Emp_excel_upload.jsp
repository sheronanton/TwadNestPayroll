<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>


 
<html>
  <head>
    
   
    <title>Excel file Upload</title>
  

   <link href="../../../../css/apprise.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>


	
	    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
	
	    <script type="text/javascript">
	    function check()
	    {
	   // alert("HELLO");
	    var arr=new Array();
	    var file=document.getElementById('F1').value;
	    arr=file.split('.');
	   // alert(arr);
	    if(arr.length>=2)
	    {
	    var len=parseInt(arr.length)-1;
	    if(arr[len]=="xls" || arr[len]=="xlsx")
	    return true;
	    else
	    {
	    alert("File type not support, kindly choose xls or xlsx format");
	    return false;
	    }
	    }
	    else
	    {
	    alert("Please choose Your file ");
	    return false;
	    }
	    
	    
	    }
	    
	    
	    </script>
  </head>


  
     <BODY> 
     <%
     try
     {
        HttpSession session1=request.getSession(false);
	  if(session1==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
     }
     catch(Exception e)
     {
     }
     
      %>
     
     <form  ENCTYPE="multipart/form-data" ACTION="../../../../Hrm_pay_soc_upload" METHOD="POST" onsubmit="return check()" >
          
<table border="2" align="center" width="70%">
                    <tr><td colspan="2" align="center" class="tdH" height="30px"><B>Co-operative Society Data Upload</B></td></tr>
                    <tr><td width="30%">Choose the file To Upload: <p></p>(<font color="red">file type should be .xls or .xlsx</font>)
</td>
                    <td align="left" align="left" width="70"> <INPUT NAME="F1" ID="F1" TYPE="file" size="40"></td></tr>
                                        <tr><td colspan="2" align="center" class="tdH" height="30px"><INPUT TYPE="submit" VALUE="Upload File"  >&nbsp;<INPUT TYPE="button" VALUE="Exit" onclick="self.close();" ></td></tr>
             </table>
    
     </form>
</BODY>
</html>
        