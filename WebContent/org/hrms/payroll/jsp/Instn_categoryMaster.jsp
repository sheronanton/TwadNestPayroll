<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="Servlets.Security.classes.UserProfile"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Institution Category Master</title>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Instn_categoryMaster.js" /></script>

</head>
<body onload="callServer('Get','null')">
<%
   String dateStr="";
  try{
	 
	   
	  HttpSession session1=request.getSession(false);
	  if(session1==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
            else
            {
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    DateFormat dateFormat= new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date= new java.util.Date();
       dateStr= dateFormat.format(date);
       }
    }
    catch(Exception e)
    {
    e.printStackTrace();
    }
   
  %>
<form  method="post" name="Instn_CategoryMaster" action="../../../../Pay_Instn_categoryMaster">
<table align="center" border="1" width="80%" >
<tr><td align="center" colspan="2" class="tdTitle"><strong>Institution Category Master</strong></td></tr>
<tr   class="table"> <td width="50%" >Category Code </td>
<td>
<input type="text" name="code" id="code"   maxlength="4"   onblur="callServer('Check','null')" style="width: 94px"/>
</td>
</tr>

<tr class="table"><td width="50%">Category Name </td>
<td><input type="text" name="name" id="name"  maxlength="20"/></td>
</tr>

<tr class="table"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /><input
			type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" />
</td>
</tr>

</table>


 <table cellspacing="3" cellpadding="2" border="1" width="80%"
             align="center" >
        <tr>
          <td class="table">Existing Details</td>
        
         <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          </tr>
      </table>
      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="80%"
             align="center">
<tr class="tdTitle">
<td align="center" width="20%"><strong>Select</strong></td>
<td align="center" width="20%"><strong>Category Code</strong></td>
<td align="center" width="40%"><strong>Category Name</strong></td>

</tr>
<tbody id="tblList">
</tbody>
 <tr>
         <td colspan="4" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
</table>
<table align="center" cellspacing="3" cellpadding="2" border="1"
                     width="80%">
                <tr class="tdH">
                  <td align="center">
                  <select name="output">
                  <option value="pdf">PDF</option>
                   <option value="excel">Excel</option>
                    <option value="html">HTML</option>
                  </select>
                  <input type="submit" name="print"
			value="Print" id="print"  />
			  <input type="button" name="exit"
			value="Close" id="exit" onclick="self.close()" />
                  </td>
                  </tr>
                  </table>
                  
 
</form>

</body>
</html>
