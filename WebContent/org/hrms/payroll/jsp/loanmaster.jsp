<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <script type="text/javascript" src="../script/loanmaster.js"></script>
   <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    
    <title>Loans And Advance Master </title>
    <script>
    function inst_select()
    {
    if(document.loanmaster.ltype[1].checked = true)
    {
    document.loanmaster.inst[1].checked = true;
    
    }
    return true;
    }
    
    
    </script>
    
    <script>
 function Report(){
	    var yer=document.loanmaster.output.value;
  
	document.loanmaster.action="../../../../loanmaster?output="+yer;
    document.loanmaster.method="POST";
    document.loanmaster.submit();

}
    
    
    </script>
  </head>
  <body onload="callServer('Get','null')">
  <%
  Connection connection=null;
  Statement statement=null;
  ResultSet results=null;
  ResultSet results1=null;
  int auto_no=0;
  try
          {
               ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                 String ConnectionString="";
                
                 String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
                 String strdsn=rs.getString("Config.DSN");
                 String strhostname=rs.getString("Config.HOST_NAME");
                 String strportno=rs.getString("Config.PORT_NUMBER");
                 String strsid=rs.getString("Config.SID");
                 String strdbusername=rs.getString("Config.USER_NAME");
                 String strdbpassword=rs.getString("Config.PASSWORD");
                   
                // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
                  Class.forName(strDriver.trim());
                  connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());

    try
    {
      statement=connection.createStatement();
    }
    catch(SQLException e)
    {
    }
  }
  catch(Exception e)
  {
  }
  
 
  
  %>
  <form name="loanmaster" id="loanmaster" action="../../../../loanmaster">
      <table cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
        <tr>
          <td colspan="2" class="tdH">
            <div align="center"><strong>Loan And Advance Master</strong> 
            </div></td>
        </tr>
        <tr>
          <td class="table">Loan Code</td>
          <td class="table">
            <input type="text" name="code" maxlength="7"
                   id="code" size="7"   onblur="callServer('Check','null')" onchange="return spl_char(this);"/></td>
        </tr>
        <tr>
          <td class="table">Loan Description</td>
          <td class="table">
            <input type="text" name="name" size="40" maxlength="40"
                   id="name"/>
          </td>
        </tr>
        <tr>
          <td class="table">Loan  Short Description</td>
          <td class="table">
            <input type="text" name="sname" size="40" maxlength="15"
                   id="sname"/>
          </td>
        </tr>
        <tr>
          <td class="table">Type of Loan </td>
          <td><input name="ltype" id="ltype" value="L"
			type="radio" checked="checked">Long Term  <input name="ltype"  id="ltype" value="S" type="radio" onclick="return inst_select();"/>Short Term</td>
          
        </tr>
        <tr>
          <td class="table">Interest Applicable</td><td><input name="inst" id="inst" value="Y"
			type="radio" checked="checked">Yes    <input name="inst"  id="inst" value="N" type="radio" />No</td>
         
        </tr>
         <tr>
          <td class="table">Maximum Amount Allotted</td>
          <td class="table">
            <input type="text" name="maxamt" size="7" maxlength="7"
                   id="maxamt" onkeypress="return numbersonly1(event,this);"/>
          </td>
        </tr>
        
        
        
     
        <tr>
          <td colspan="2" class="table">
            <input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')"/>
            <input type="button" name="CmdUpdate" value="UPDATE"
                   id="CmdUpdate" onclick="callServer('Update','null')" disabled/>
            <input type="button" name="CmdDelete" value="DELETE"
                   id="CmdDelete" onclick="callServer('Delete','null')" disabled/>
             <input type="button" name="CmdValidate" value="VALIDATE"
                   id="CmdValidate" onclick="callServer('Validate','null')" disabled/>
      
            <input type="button" name="CmdClear" value="CLEAR ALL"
                   id="CmdClear" onclick="clearAll()"/>
          </td>
        </tr>
      </table>
      <table cellspacing="3" cellpadding="2" border="1" width="75%"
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
      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>Loan Id
            </th>
          <th> Loan Description</th>
           <th> Loan Short Desc</th>
            <th>Type of Loan </th>
             <th>Interest Applicable</th>
              <th>Max Amt. Allotted</th>
         
                   
          </tr>
          <tbody id="tblList" class="table">
              </tbody>
              <tr>
         <td colspan="7" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
          
      </table>
      <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="75%"
             align="center">
       <tr>
          
          <td class="tdH">
          <div align="center">
             <select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">EXCEL</option>
		<option value="html">HTML</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/>                      
		
          <input type="button" name="Exit" value="CLOSE"
                   id="Exit" onclick="self.close()" align="middle"/>
          </div>                   
          </td>
          </tr>
      </table>
     
    </form></body>
</html>
