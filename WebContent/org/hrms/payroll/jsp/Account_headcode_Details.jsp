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
<meta http-equiv="Content-Type"
	content="text/html; charset=windows-1252" />

<script type="text/javascript"
	src="../script/Account_headcode_Details.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />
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
function Report()
{
	//alert("Draft");

    var yer=document.FrmAcheadcode.output.value;
	document.FrmAcheadcode.action="../../../../Account_headcodedetails_Serv?output="+yer;
    document.FrmAcheadcode.method="POST";
    document.FrmAcheadcode.submit();

}
</script>

<title>Account Head code Details </title>
</head>

<!-- onload="callServer('Get','null')" -->
<body>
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

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
       ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
             System.out.println("connected");
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
   ArrayList fin_year_lst=new ArrayList();
     String dateStr="";
  try{
	  FileRead_Bean r=new FileRead_Bean();
	  
	    fin_year_lst=r.getSlipYear();
	   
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
<form name="FrmAcheadcode" id="FrmAcheadcode" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="90%"
	align="center">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>Account Head Code Details for Salary Types </strong></div>
		</td>
	</tr>
	
	     <tr class="table">
                  <td>
                    <div align="left">
                   Salary Type Description
                    </div>
                  </td>
                  <td>
                    <div align="left"><select name="saltypecode" id="saltypecode" onchange="loading();">
                    <option value="0">---Select Salary type--- </option>
                    <%try
                    {
                   ps=con.prepareStatement("select SALARY_TYPE_CODE,SALARY_TYPE_DESC from HRM_PAY_SALARY_TYPES_MST where PROCESS_FLOW_STATUS_ID='FR'" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 %>
                  <option value="<%=rs.getString("SALARY_TYPE_CODE") %>"><%=rs.getString("SALARY_TYPE_DESC") %></option>
                 <%
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } %>
                    </select>
                     
                    </div>
                  </td>
                </tr>
          
           <tr class="table">
                  <td>
                    <div align="left">
                   Salary Type Code
                    </div>
                  </td>
                 <td>
                    <div align="left">
                      <input type="text" name="txtSaltypeDesc" id="txtSaltypeDesc" disabled="disabled" readonly="readonly" size=""/>
                    </div>
                  </td>
                </tr>
                              
   <tr class="table">
                  <td>
                    <div align="left">
                  Pay Element Type
                    </div>
                  </td>
                  <td>
                    <div align="left">
                    <select name="payelementtype" id="payelementtype" onchange="callServer('loadtype')">
                    <option value="0">---Select Pay Element Type---</option>
                    <%try
                    {
                   ps=con.prepareStatement("select pay_element_type_id,PAY_ELEMENT_TYPE_NAME from hrm_pay_element_types_mst where PROCESS_FLOW_STATUS_ID='FR'");
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 %>
                  <option value="<%=rs.getString("pay_element_type_id") %>"><%=rs.getString("PAY_ELEMENT_TYPE_NAME") %></option>
                 <%
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } %>
                    </select>    
                 </div>
                 </td>   
       </tr>  
<tr class="table">
                  <td>
                    <div align="left">
                  Pay Element Sub Type
                    </div>
                  </td>
                  <td>
                    <div align="left">                                             
                <select name="element_sub_type" id="element_sub_type" onchange="callServer('loadtype1')">
                <option value="0">---Select Pay Element Sub type---</option>
                    </select>
                    </div>
                  </td>
</tr>     
                                 
         <tr class="table">
                  <td>
                    <div align="left">
                  Pay Element Name
                </div>
                  </td>
                  <td>
                    <div align="left">                                             
                    <select name="payelement" id="payelement">
                    <option value="0">---Select Pay Element---</option>
                    </select>
                </div>
                </td>
          </tr>     
                          
           <tr class="table">
                  <td>
                    <div align="left">
                     Head of A/C
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtCredithead"  maxLength="6" onkeypress="return isNumberKey(event)" id="txtCredithead"  onblur="hesc()" size="" />
                      <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup();">
                    </div>
                  </td>
           </tr>
             <tr class="table">
                  <td>
                    <div align="left">
                     Head of A/C Description
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtCreditdesc"  id="txtCreditdesc" disabled="disabled" size="40"/>
                    </div>
                  </td>
           </tr>
           
           <!--  <tr class="table">
                  <td>
                    <div align="left">
                     Debit Head of A/C
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtDebithead" id="txtDebithead" onkeypress="return isNumberKey(event)" maxLength="6" size="" onblur="hesc1()"/> 
                      <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup1();">
                    </div>
                  </td>
           </tr>
             <tr class="table">
                  <td>
                    <div align="left">
                    Debit Head of A/C Description
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtDebitdesc" id="txtDebitdesc" disabled="disabled" size="40"/>
                    </div>
                  </td>
           </tr>-->
              <tr class="table">
                  <td>
                    <div align="left">
                     Remarks
                    </div>
                  </td>
                  <td>
                    <div align="left"><textarea  name="txtRemarks" id="txtRemarks" maxLength="100" rows="3" cols="40"></textarea>                    
                    </div>
                  </td>
                </tr>    
                
	<tr>
		<td colspan="2" class="table"><center>
		<input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add')" />
			 
			<input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update')" disabled /> 
			
			<input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete')" disabled /> 
			
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></center></td>
	</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="90%"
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
	width="90%" align="center">
	<tr class="tdH">
		<th>Select</th>
		<th>Salary&nbsp;Type&nbsp;Description </th>
                  <th>Salary&nbsp;Type&nbsp;Code</th>
                  <th>Pay&nbsp;Element&nbsp;</th>
                  <th>Head of A/C</th>                         
                  <th>&nbsp;Remarks&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
                  
                     <!--  <th>Debit head of A/C</th> -->
	</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
<tr>
         <td colspan="7" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
</tr>
</table>
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="90%"
	align="center">
	<tr>

		<td class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excle</option>
		<option value="html">Html</option></select> <input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/> 
		<input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>

</form>
</body>
</html>