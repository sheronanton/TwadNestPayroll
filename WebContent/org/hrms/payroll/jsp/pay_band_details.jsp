<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page
	import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
 <title>Pay Band Details</title>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<script type="text/javascript"
	src="../../../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"
	src="../script/pay_band_details_js.js"></script>
	 <script type="text/javascript">
	 function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
 function paybanddetailsreport()
	{
	
	var paybandrep=document.PaybandForm.output.value;
    document.PaybandForm.action="../../../../pay_band_details_reportserv?output="+paybandrep;
    document.PaybandForm.method="POST";
    document.PaybandForm.submit();	
	}
  
  </script>
<link href="../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />


<title> HRM Pay Range Columns </title>
</head>
<body onload="callServer('Get','null')">
<%
  Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
     try
  {
           // System.out.println("hiiiiiiiiiiiiiiiiiiiiiiiiii");
             ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rs1.getString("Config.DSN");
            String strhostname=rs1.getString("Config.HOST_NAME");
            String strportno=rs1.getString("Config.PORT_NUMBER");
            String strsid=rs1.getString("Config.SID");
            String strdbusername=rs1.getString("Config.USER_NAME");
            String strdbpassword=rs1.getString("Config.PASSWORD");

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
       ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
             System.out.println("connected");
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
     String dateStr="";
  try{
	  FileRead_Bean r=new FileRead_Bean();
  	  HttpSession session1=request.getSession(false);
	    UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	    DateFormat dateFormat= new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date date= new java.util.Date();
       dateStr= dateFormat.format(date);
    }
    catch(Exception e)
    {
    e.printStackTrace();
    }
   
  %>
<form name="PaybandForm" id="PaybandForm">
<table cellspacing="2" cellpadding="3" border="1" width="89%"
	align="center">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>Pay Band Details </strong></div>
		</td>
	</tr>
	  <tr class="table">
                  <td>
                    <div align="left">Pay Band Code</div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="paybandcode" id="paybandcode"
                              size="" onblur="callServer('Check','null')"
                       />                           
                    </div>
                  </td>
                </tr>
                
                <tr class="table">
                  <td>
                    <div align="left">
                     Start Basic Pay
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="startpay" id="startpay" maxlength="6" size="10" onkeypress="return  numbersonly1(event,this)"/>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                     End Basic Pay
                    </div>
                  </td>
                  <td>
                    <div align="left"><input type="text" name="endpay" id="endpay" maxlength="6" size="10" onkeypress="return  numbersonly1(event,this)">                   
                    </div>
                  </td>
                </tr>  
                <tr class="table">
                  <td>
                    <div align="left">
                     List Order Number
                    </div>
                  </td>
                  <td>
                    <div align="left"><input type="text" name="listorderno" id="listorderno" maxlength="2" size="5" onkeypress="return  numbersonly1(event,this)">                   
                    </div>
                  </td>
                </tr>                          

		 <tr class="tdH">
            <td colspan="2">
              <div align="center"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></div></td>
	</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="89%"
	align="center">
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
<table id="Existing" cellspacing="2" cellpadding="3" border="1"
	width="89%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Pay Band Code </th>
        <th>Start Pay</th>
         <th>End pay</th>
         <th>List Order No</th>             
	</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
	<tr>
         <td colspan="5" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
</table>
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="89%"
	align="center">
	<tr>
	<td class="tdH">
              <div align="center">
                        <select name="output">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            
                              <option value="HTML">HTML</option>
                           </select>                      
		<input type="button" name="CmdPrint" value="PRINT" id="CmdPrint" onclick="paybanddetailsreport()"/>
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()" align="middle" />
			</div>
		</td>
	</tr>
</table>

</form>
</body>
</html>