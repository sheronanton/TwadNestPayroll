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
	src="../script/HRM_Pay_Range_Rows_7th.js"></script>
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
function Report(){
	//alert("Draft");

    var yer=document.HRM_Pay_Range_Rows_7th.output.value;
    //alert(yer);
	document.HRM_Pay_Range_Rows_7th.action="../../../../HRM_Pay_Range_Rows_7th?output="+yer;
    document.HRM_Pay_Range_Rows_7th.method="POST";
    document.HRM_Pay_Range_Rows_7th.submit();

}
</script>

<title>Pay Range Rows 7th Pay Commission</title>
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
<form name="HRM_Pay_Range_Rows_7th" id="HRM_Pay_Range_Rows_7th" moehod="post"  >
<table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>Pay Range Rows 7th Pay Commission </strong></div>
		</td>
	</tr>
<tr class="table">
                  <td  >
                    <div align="left">Pay Element Type</div>
                  </td>
                  <td >
                    <div align="left">
                     <select name="txtPayEleType" id="txtPayEleType" onchange="Load_SubType()">
                  
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("select PAY_ELEMENT_TYPE_ID,PAY_ELEMENT_TYPE_NAME from HRM_PAY_ELEMENT_TYPES_MST where PROCESS_FLOW_STATUS_ID='FR' and pay_element_type_id='E' " );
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
                  <td >
                    <div align="left">Pay Element Sub Type</div>
                  </td>
                  <td >
                    <div align="left">
                     <select name="txtPayEleSub" id="txtPayEleSub"  onchange="Load_Name()">
                   
                    </select>
                    </div>
                  </td>
                </tr>
	<tr class="table">
                  <td>
                    <div align="left">
                     Applicable Element
                    </div>
                  </td>
                  <td>
                    <div align="left"><select name="ApplicableElement" id="ApplicableElement">
                    <option value="0">Select Applicable Element Name</option>
                    <%/*try{
                    /*
                    Select Pay_Element_Name,Aa.Pay_Element_Id From("+
                     "Select Pay_Element_Id From Hrm_Pay_Element_Config_Mst Where Category_Type='RB' And Process_Flow_Id='FR')Aa Left Outer Join"+
                     "(Select Pay_Element_Name,Pay_Element_Id From Hrm_Pay_Elements_Mst"+
                     ")Bb On Bb.Pay_Element_Id=Aa.Pay_Element_Id
                    */
                   /*  ps=con.prepareStatement("Select Pay_Element_Name,Pay_Element_Id From Hrm_Pay_Elements_Mst where ELEMENT_SUB_TYPE='ALW' and PROCESS_FLOW_ID='FR' order by Pay_Element_Name" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {*/
                 %>
               <!--   <option value="<%//=rs.getString("PAY_ELEMENT_ID") %>"><%//=rs.getString("PAY_ELEMENT_NAME") %></option>
                 -->  <%
               /*  }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    }*/ %>
                    </select>
                     
                    </div>
                  </td>
                </tr>
	  <tr class="table">
                  <td>
                    <div align="left">Pay Range Code</div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtClassCode" id="txtClassCode"
                             maxlength="6" size="6" onblur="callServer('Check','null')"
                            />
                             
                    </div>
                  </td>
                </tr>
                
                <tr class="table">
                  <td>
                    <div align="left">
                     Pay Range Start
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtPayRangeStart" id="txtPayRangeStart" maxlength="6" size="10" onkeypress="return  numbersonly1(event,this)"/>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                    Pay Range End
                    </div>
                  </td>
                  <td>
                    <div align="left"><input type="text"  name="txtPayRangeEnd" id="txtPayRangeEnd" maxlength="6" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                     
                    </div>
                  </td>
                </tr>
                
                <tr class="table">
                  <td>
                    <div align="left">
                  Order Sequence No 
                    </div>
                  </td>
                  <td>
                    <div align="left"><input type="text"  name="orderSeqNo" id="orderSeqNo" maxlength="6" size="10" onkeypress="return  numbersonly1(event,this)"></input>
                     
                    </div>
                  </td>
                </tr>
                
               
	<tr>
		<td colspan="2" class="table"><center><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /></center></td>
	</tr>
</table>
 <table cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
		<td class="tdH">Existing Details</td>
		 <td class="tdH" style="width: 220px">
		Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>
            Page&nbsp;Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
	</tr>
</table>
 <table cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
		<th>Select</th>
		<th>Applicable&nbsp;Element</th>
		<th>Pay&nbsp;Range&nbsp;Code </th>
                  <th>Pay&nbsp;Range&nbsp;Start</th>
                  <th>Pay&nbsp;Range&nbsp;End</th>
                  <th>Order&nbsp;Sequence&nbsp;No</th>
                  
	</tr>
	<tbody id="tblList" class="table">
		<!-- 
          -->
	</tbody>
<tr>
         
          </tr>
</table>

	 <table id="Exit" cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
	

		<td class="tdH">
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