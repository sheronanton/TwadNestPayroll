<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@  page import="java.sql.*,java.util.*"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%><html>
<head>
<meta http-equiv="Content-Type"	content="text/html; charset=windows-1252" />
<script type="text/javascript"	src="../script/HRM_Pay_Element_Config.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
 <style type="text/css">

      a:link { color: #002173; }
      
      <!--div.scroll {	
      height: 100px;	
      width: 100%;	
      overflow: auto;	
      border: 1px solid #666;	
      background-color: #fff;	
      padding: 0px;
     visibility: hidden;
     position: relative;
      }-->
      
    </style>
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
function Report(){
	//alert("Draft");
    var yer=document.CadreForm.output.value;
    //alert(yer);
	document.CadreForm.action="../../../../HRM_Pay_Element_Config?output="+yer;
    document.CadreForm.method="POST";
    document.CadreForm.submit();
}
</script>
<title> Pay Element Configuration Details </title>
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
<form name="CadreForm" id="CadreForm" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="80%"
	align="center">
	<tr>
		<td colspan="7" class="tdH">
		<div align="center"><strong>Pay Element Configuration Details</strong></div>
		</td>
	</tr>
	
	
		  <tr class="table">
                  <td colspan="3" >
                    <div align="left">Pay Element Type</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                     <select name="txtPayEleType" id="txtPayEleType" onchange="Load_SubType()">
                    <option value="0">Select Pay Element Type</option>
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("select PAY_ELEMENT_TYPE_ID,PAY_ELEMENT_TYPE_NAME from HRM_PAY_ELEMENT_TYPES_MST where PROCESS_FLOW_STATUS_ID='FR'" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
                  <option value="<%=rs.getString("PAY_ELEMENT_TYPE_ID") %>"><jsp:expression>rs.getString("PAY_ELEMENT_TYPE_NAME") </jsp:expression></option>
                 <jsp:scriptlet>
                 }
                 rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>
                    </select>
                    </div>
                  </td>
                </tr>
                	  <tr class="table">
                  <td colspan="3" >
                    <div align="left">Pay Element Sub Type</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                     <select name="txtPayEleSub" id="txtPayEleSub" onchange="Load_Name()">
                    <option value="0">Select Pay Element sub Type</option>
                    </select>
                    </div>
                  </td>
                </tr>
	  <tr class="table">
                  <td colspan="3" >
                    <div align="left">Pay Element Name</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                     <select name="txtPayCode" id="txtPayCode" onchange="callServer('Check','null')">
                    <option value="0">Select Pay Element</option>
                  </select>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                     Category Type
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left">
                      <select name="txtClassCode" id="txtClassCode">
                    <option value="0">Select Category Type</option>
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("select ELEMENT_VAL_CATEG_ID,ELEMENT_VAL_CATEG_DESC from HRM_PAY_ELEMENT_VAL_CATEG_MST " );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
                  <option value="<%=rs.getString("ELEMENT_VAL_CATEG_ID") %>"><jsp:expression>rs.getString("ELEMENT_VAL_CATEG_DESC") </jsp:expression></option>
                 <jsp:scriptlet>
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>
                    </select>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Category Value
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="text"  name="txtCellValue" id="txtCellValue" maxlength="20" size="20"></input>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Restriction Category
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="radio" value="GENDER" checked="checked" name=restrictionifany onclick="loadGender()" id="restrictionifany" size="20" >Gender</input>
                     <input type="radio" value="DESIGNATION"  name=restrictionifany id="restrictionifany" onclick="loadDesg()" size="20" >Designation</input>
                     <input type="radio" value="PHYSICALLYCHALLENGED"  name=restrictionifany id="restrictionifany" onclick="loadNot()" size="20" >Physically Challenged</input>
                    </div>
                    
                    <!--  <hr align="left"> -->

                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Restriction Value Set
                    </div>
                  </td>
                  <td colspan="4">
                  <div id="divGender" style="visibility: visible"> <input type="radio" value="MALE" checked="checked" name=GENDER id="GENDER" size="20" >Male</input>
                     <input type="radio" value="FEMALE"  name=GENDER id="GENDER" size="20" >Female</input>
                     </div>
                     <div id="divDesignation" style="visibility: hidden"> 
                     <select name="DESG" id="DESG" onclick="loadDesignation()" style='width:47%'>
                     <option value="0">Select Designation</option>
                     </select>
                     </div>
                     <div class="scroll" id="diviframestatus" align='left' style='width:47%'>
<table cellpadding=0 cellspacing=0 border=0>
<tr ><td colspan='2'><a name='monthlink' id='monthlink' href='javascript:MonthselectAll()'>Select All</a>
&nbsp;&nbsp;&nbsp;<a href='javascript:Monthclose()'>Close</a>&nbsp;&nbsp;&nbsp;<a href='javascript:UnselectAll()'>Unselect All</a></td></tr>
 <jsp:scriptlet>try{
 int ij=0;
 ps=con.prepareStatement("select DESIGNATION_ID,DESIGNATION from HRM_MST_DESIGNATIONS order by DESIGNATION" );
 rs=ps.executeQuery();
 while(rs.next())
  {
      if(ij%2==0){
   </jsp:scriptlet>
    <tr bgcolor="pink" ><td ><input type='checkbox' name='DESIGNATION' value='<%=rs.getString("DESIGNATION_ID") %>'/></td>
	<td ><%=rs.getString("DESIGNATION") %></td></tr>
   <jsp:scriptlet>
   }
   else{
   </jsp:scriptlet>
   <tr><td ><input type='checkbox' name='DESIGNATION' value='<%=rs.getString("DESIGNATION_ID") %>'/></td>
<td ><%=rs.getString("DESIGNATION") %></td></tr>
   <jsp:scriptlet>
   }
   ij++;
   }
     rs.close();
     ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>

</table>

</div>
  <div id="divPhy" style="visibility: hidden"> <input type="radio" value="YES" checked="checked" name="Phy" id="Phy" size="20" >Yes</input>
                     <input type="radio" value="NO"  name=Phy id="Phy" size="20" >No</input>
                     </div>
                  </td>
                </tr>
             <!--   <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Restriction Value Set
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="text"  name="restrictionvalueset" id="restrictionvalueset" maxlength="40" size="30"></input>
                    </div>
                  </td>
                </tr> -->
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Min. Salary Days
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="text"  name="minsalaryday" id="minsalaryday" maxlength="2" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                   Max. Installments
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="text"  name="maxinstallments" id="maxinstallments" maxlength="3" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Min. Amount
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><img src="../../../../images/rupeessymbol.png" alt="Rupess"/>
                    <input type="text"  name="minamount" id="minamount" maxlength="8" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Max. Amount
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left">
                    <img src="../../../../images/rupeessymbol.png" alt="Rupess"/>
                    <input type="text"  name="maxamount" id="maxamount" maxlength="8" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Applicable Agency
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="radio" value="TWAD" onclick="hidd()" checked="checked" name=APPLICABLE_AGENCY id="APPLICABLE_AGENCY" size="20" >TWAD</input>
                     <input type="radio" value="Other" onclick="viss()"  name=APPLICABLE_AGENCY id="APPLICABLE_AGENCY" size="20" >Other</input>
                    </div>
                  </td>
                </tr>
                <tr class="table" style="visibility: hidden" id="CatgeryCode" >
                  <td colspan="3" >
                    <div align="left">Institution Catgery Code</div>
                  </td>
                  <td colspan="4" >
                    <div align="left">
                     <select name="INSTN_CATGEORY_CODE" id="INSTN_CATGEORY_CODE">
                    <option value="0">Select Institution Catgery Code</option>
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("select INSTN_CATEGORY_CODE,INSTN_CATEGORY from HRM_PAY_INSTN_CATEG_MST where PROCESS_FLOW_STATUS_ID='FR'" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
                  <option value="<%=rs.getString("INSTN_CATEGORY_CODE") %>"><jsp:expression>rs.getString("INSTN_CATEGORY") </jsp:expression></option>
                 <jsp:scriptlet>
                 }
                 rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>
                    </select>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Is Instalment Based
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><input type="radio" value="Y" name=IS_INSTALMENT_BASED id="IS_NSTALMENT_BASED" >Yes</input>
                     <input type="radio" value="N" checked="checked" name=IS_INSTALMENT_BASED id="IS_NSTALMENT_BASED" >No</input>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Remarks
                    </div>
                  </td>
                  <td colspan="4">
                    <div align="left"><textarea  name="remark" id="remark" maxlength="60"></textarea>
                    </div>
                  </td>
                </tr>
	<tr>
		<td colspan="7" class="table">
		<center>
		<input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> 
			<input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update','null')" disabled /> 
			<input type="button" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" disabled /> 
			<input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" />
			<input type="button" name="CmdExit1" value="EXIT" id="CmdExit1" onclick="self.close()"/>
			</center></td>
			
	</tr>
	<tr class="tdH">
		<td colspan="6">Existing Details</td>
		 <td>
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
	</tr>
	<tr class="tdH">
		<th>Select</th>
		<th>Pay&nbsp;Element</th>
                  <th>Category&nbsp;Type</th>
                  <th>Category&nbsp;Value</th>
                  <th>Rest.&nbsp;Category</th>
                 <!-- <th>Rest.&nbsp;Value&nbsp;Set</th>
                   <th>Min.&nbsp;Salary&nbsp;Days</th>
                  <th>Max.&nbsp;Installments</th>
                  <th>Min.&nbsp;Amount</th>
                  <th>Max.&nbsp;Amount</th>-->
                  <th>Applicable&nbsp;Agency</th>   
                  <th>Instalment&nbsp;Based</th>
            <!--       <th>Remarks</th>  --> 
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
	<tr>
		<td  colspan="7"  class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/><input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>
</form>
</body>
</html>