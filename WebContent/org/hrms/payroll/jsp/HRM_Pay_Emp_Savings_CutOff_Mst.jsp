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
	 
<script type="text/javascript" src="../script/HRM_Pay_Emp_Savings_CutOff_Mst.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	 <script type="text/javascript" src="../../../../../org/Library/scripts/checkDate.js"></script>
	 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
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
    var txtOffId=document.CadreForm.txtOffId.value;
    //alert(yer);
	document.CadreForm.action="../../../../HRM_Pay_Emp_Savings_CutOff_Mst?output="+yer+"&txtOffId="+txtOffId;
    document.CadreForm.method="POST";
    document.CadreForm.submit();
}
</script>

<title>Savings Details</title>
</head>
<body >
<%
 Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    Connection connection=null;
   ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;//onload="callServer('Get','null')"
  session=request.getSession(false);
  UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
    
  System.out.println("user id::"+empProfile.getEmployeeId());
  int empid=empProfile.getEmployeeId();
  int  oid=0,unit_id=0,i=0;
  int acc_for[]=new int[5];
  String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
  String olname="",olevelid=""; 
  String ownature="",unit_name="";
  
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
  
  
  %>
<form name="CadreForm" id="CadreForm" method="post">
<table cellspacing="2" cellpadding="3" border="1" width="589%"
	align="center">
	<tr>
		<td colspan="11" class="tdH">
		<div align="center"><strong>Savings Details</strong></div>
		</td>
	</tr>
	<tr class="table">
            <td colspan="11" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="3">
              Office ID
            </td>
            <td colspan="8">
        
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
         
            </td>
          </tr>
          <tr class="table">
            <td colspan="3">
             Office Name
            </td>
            <td colspan="8">
             
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
           
            </td>
          </tr>
          <tr class="table">
            <td colspan="11" class="tdH">
              <div align="left">Employee Details</div>
            </td>
          </tr>
          <tr class="table">
                  <td colspan="3">
                   Employee ID
                  </td>
                  <td colspan="8">
                      <input type="text" name="emp_id" id="emp_id" maxlength="5" size="5" onblur="met();" onchange=" doFunction('loadempedit','null');"
                             onkeypress="return numbersonly1(event,this);"/>
                              <img src="../../../../images/c-lovi.gif" name="em_ids" width="20" height="20" alt="empList" onclick="servicepopupSR();">
                  </td>
                </tr>
                <tr class="table">
                  <td  colspan="3">
                    
                      <font color="#808080">Employee Name</font>
                   
                  </td>
                  <td colspan="8">
                   
                      <input type="text" name="emp_name" id="emp_name"
                             style="background-color: #ffffff"
                             maxlength="60" size="40" disabled="disabled"/>
                   
                  </td>
                </tr>
          <tr class="table">
            <td colspan="3">
              <font color="#808080"> Designation</font>
            </td>
            <td colspan="8">
             
                <input type="text" name="designation" id="designation"
                              size="50" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
              
            </td>
          </tr>
	<tr>
		<td colspan="11" class="tdH">
		Savings Details
		</td>
	</tr>
	<tr>
            <td  colspan="3" class="table">
              <div align="left">Cutoff Date</div>
            </td>
              <td colspan="8">
              <div align="left">
                <input type="text" class="cal" name="date" id="date" onblur="dateset()" disabled="disabled" onkeypress="return calins(event,this);"/>
                <img src="../../../../images/calendr3.gif"  name="cutDate" onclick="showCalendarControl(document.getElementById('date'));"  alt="Show Calendar"></img>
              </div>
            </td>
   </tr>
	  <tr class="table">
                  <td colspan="3" >
                    <div align="left">Savings Code</div>
                  </td>
                  <td colspan="8" >
                    <div align="left"><select name="DEDUCTION_CODE"
			id="DEDUCTION_CODE">
			<option value="0">Select Pay Element</option>
			<jsp:scriptlet>try{
                     ps=con.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where PROCESS_FLOW_ID='FR' and ELEMENT_SUB_TYPE='SAV'" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
			<option value="<%=rs.getString("PAY_ELEMENT_ID") %>"><jsp:expression>rs.getString("PAY_ELEMENT_NAME") </jsp:expression></option>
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
                    Institution Category
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left">
                      <select name="InstitutionCategory" id="InstitutionCategory" onchange="Load_InsName();callServer('Check','null');">
                    <option value="0">Select Category Type</option>
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("select INSTN_CATEGORY_CODE,INSTN_CATEGORY from HRM_PAY_INSTN_CATEG_MST " );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
                  <option value="<%=rs.getString("INSTN_CATEGORY_CODE") %>"><jsp:expression>rs.getString("INSTN_CATEGORY") </jsp:expression></option>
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
                    Institution Name
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left">
                      <select name="InstitutionName" id="InstitutionName" onchange="Load_InsBranch()">
                    <option value="0">Select Institution Name</option>
                    </select>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Institution Branch
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left">
                      <select name="InstitutionBranch" id="InstitutionBranch">
                    <option value="0">Select Institution Branch</option>
                    </select>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td colspan="3">
                    <div align="left">
                   Account Holder's Name
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left"><input type="text"  name="AC_HOLDER_NAME" id="AC_HOLDER_NAME" maxlength="50" size="52"></input>
                     
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                   Account No. / Policy No.
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left"><input type="text"  name=AC_NO id="AC_NO" maxlength="40" size="42" ></input>
                     
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Commencement Date
                    </div>
                  </td>
                  <td colspan="8">
                     <div align="left">
                <input type="text" class="cal" name="COMMENCEMENT_DATE" id="COMMENCEMENT_DATE" onblur="dateset()" disabled="disabled" onkeypress="return calins(event,this);"/>
                <img src="../../../../images/calendr3.gif" name="COMMENCEMENT_img"  onclick="showCalendarControl(document.getElementById('COMMENCEMENT_DATE'));"  alt="Show Calendar"></img>
              </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Maturity Date
                    </div>
                  </td>
                  <td colspan="8">
                  
                    <div align="left"> <input type="text" class="cal" name="MATURITY_DATE" id="MATURITY_DATE" onblur="dateset()" disabled="disabled" onkeypress="return calins(event,this);"/>
                <img src="../../../../images/calendr3.gif" name="MATURITY_Img"  onclick="showCalendarControl(document.getElementById('MATURITY_DATE'));"  alt="Show Calendar"></img>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                   Sum Assured
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left">
                    <img src="../../../../images/rupeessymbol.png" alt="Rupess"/>
                    <input type="text"  name="SUM_ASSURED" id="SUM_ASSURED" maxlength="8" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left" id="prim1">
                    Premium Amount / Deposit Amount
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left" id="prim2">
                    <img src="../../../../images/rupeessymbol.png" alt="Rupess"/>
                    <input type="text"  name="PREMIUM_AMOUNT" id="PREMIUM_AMOUNT" maxlength="7" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                    </div>
                  </td>
                </tr>
                 <tr class="table" >
                  <td colspan="3">
                    <div align="left">
                    Applicable Months
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left"><select name="cmbsgroup" id="cmbsgroup" onclick="loadMon()">
                <option value="0">Select Month</option>
               </select>
                    </div>
                     <div class="scroll" id="diviframestatus" align='left' style='width:27%'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>
                  </td>
                  
                </tr>
                 <tr class="table">
                  <td colspan="3">
                    <div align="left">
                    Remarks
                    </div>
                  </td>
                  <td colspan="8">
                    <div align="left"><textarea cols="25" rows="2" name="remark" id="remark"></textarea>
                    </div>
                  </td>
                </tr>
	<tr>
		<td colspan="11" class="table"><center>
		<input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> 
		<input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update','null')" disabled />
		<input	type="button" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete','null')" disabled /> 
		<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" disabled /> 
		<input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" />
		</center></td>
	</tr>
	<tr>
		<td  colspan="11"  class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excle</option>
		<option value="html">Html</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/><input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>

</form>
</body>
</html>