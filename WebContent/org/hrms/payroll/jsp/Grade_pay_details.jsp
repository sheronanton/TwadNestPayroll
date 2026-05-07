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
 <title>Grade Pay Details</title>
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet"
	media="screen" />

<script type="text/javascript"
	src="../../../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript"
	src="../script/Grade_pay_details_js.js"></script>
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
 function gradepayreport()
	{
	
	var gp=document.Grade_paydetails_Form.output.value;
    document.Grade_paydetails_Form.action="../../../../grade_pay_details_serv?output="+gp;
    document.Grade_paydetails_Form.method="POST";
    document.Grade_paydetails_Form.submit();
	
	}
  
  </script>
<link href="../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />
  </head>
  <% 
       Connection con = null;
       Connection connection=null;
       PreparedStatement ps=null,ps2=null;
         try {
                    
                                 ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                 String ConnectionString="";
                                 String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                 String strdsn=rs1.getString("Config.DSN");
                                 String strhostname=rs1.getString("Config.HOST_NAME");
                                 String strportno=rs1.getString("Config.PORT_NUMBER");
                                 String strsid=rs1.getString("Config.SID");
                                 String strdbusername=rs1.getString("Config.USER_NAME");
                                 String strdbpassword=rs1.getString("Config.PASSWORD");
                               //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection  
                               Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e); 
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                       
                    }
   %>
  
  <body id="bodyid" >
  <form name="Grade_paydetails_Form"
                                                   id="Grade_paydetails_Form">
     
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Grade Pay Details</strong>
              </div>
            </td>
          </tr>
         <tr class="table">
            <td>
              <div align="left">Pay Band Associated</div>
            </td>
           <td align="left">
                <select name="payband" id="payband" onchange="callServer('Get','null')">
                        <option value="0">Select Pay Band</option>
  <% 
           ResultSet rs=null;
           try
           {
            ps=connection.prepareStatement("select pay_band_code from HRM_PAY_BAND_MST where PROCESS_FLOW_STATUS_ID='FR' order by pay_band_code");
            rs=ps.executeQuery();          
            String payband="";          
            while(rs.next())
            {
               
                payband=rs.getString("PAY_BAND_CODE");
               %><option value=<%=payband%>><%=payband%></option><%
            
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in status2.."+e);
          }
           finally
          {
                rs.close();
                ps.close();
          
          }    
   %>
              </select>
               </td>   
               </tr>      
          <tr class="table">
            <td>
              <div align="left">Grade Pay Code</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="pay_code" id="pay_code" onblur="callServer('Check','null')"onkeypress="return  numbersonly1(event,this)" />                 
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Grade Pay</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="grade_pay" id="grade_pay" maxLength="5" size="30" onkeypress="return  numbersonly1(event,this)"/>
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">List Order Number</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="listorderno" id="listorderno" maxLength="2" size="5" onkeypress="return  numbersonly1(event,this)"/>
              </div>
            </td>
          </tr>
           
        <tr>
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
     </div>
     <table cellspacing="3" cellpadding="2" border="1" width="100%"
               align="center">
          <tr>
            <td class="table">Existing Details</td>
              <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5">5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select></td>
          </tr>
        </table>
        
         
        <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="100%" align="center">
          <tr class="tdH">
            <th>Select</th>
             <th>Grade Pay Code</th>
            <th>Grade Pay</th>
            <th>Pay Band Associated</th>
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
                 <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
               align="center">
          <tr>
            <td class="tdH">
              <div align="center">
               <select name="output">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                              <option value="HTML">HTML</option>
                </select>
               <input type="button" name="print" id="print" value="PRINT" onclick="gradepayreport()"/>
               <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close()" align="middle"/>
              </div>
            </td>
          </tr>          
        </table>   
    </form></body>
</html>                                                   
                                                                                                                                                    