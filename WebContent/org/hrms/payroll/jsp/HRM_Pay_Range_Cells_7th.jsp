<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%>
<%@ page import="java.text.DateFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
<script type="text/javascript" src="../script/HRM_Pay_Range_Cells_7th.js"></script>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen" />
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
	var ApplicableElement=document.HRM_Pay_Range_Cells_7th.ApplicableElement.value;   
	if(ApplicableElement!=0){   
    var yer=document.HRM_Pay_Range_Cells_7th.output.value;
    //alert(yer);
	document.HRM_Pay_Range_Cells_7th.action="../../../../HRM_Pay_Range_Cells_7th?output="+yer;
    document.HRM_Pay_Range_Cells_7th.method="POST";
    document.HRM_Pay_Range_Cells_7th.submit();
    }
    else{
    alert("Select Pay Element");
    }
}
/*function SubmitAdd(){
var ApplicableElement=document.CadreForm.ApplicableElement.value; 
var currRow = document.getElementById("tblList").rows.length; 
var currColumns=document.getElementById("tblList").rows[0].cells.length; 
var RowName,ColumnsName,CellValue,RowValue,ColumnsValue,StartValue=0,StartValue1="",EndValue=0,EndValue1="",urlValues="";
var si="",jk=0,j=0,k=0,i=0,count=0,check=0;
for(i=1;i<currRow;i++){
if(check==0){
	RowName=document.getElementById("td"+i).value;
	RowValue=document.getElementById("tblList").rows[i].cells.item(0).firstChild.nodeValue;
   	  for ( k = 0; k < RowValue.length; k++ ) {
    	if(RowValue.substring(k,k+1)!='-'){
    		StartValue1+=RowValue.substring(k,k+1);
    	}else{
    		EndValue1=RowValue.substring(k+1,RowValue.length);
    	 break;
    	}
     }StartValue=parseInt(StartValue1);EndValue=parseInt(EndValue1);
	for(j=1;j<currColumns;j++){
		ColumnsValue=document.getElementById("tblList").rows[0].cells.item(j).firstChild.nodeValue;
		ColumnsName=document.getElementById("th"+j).value;
		CellValue=document.getElementById(RowName+ColumnsName).value;
		urlValues+=RowName+ColumnsName+"="+CellValue+"&";
		CellValue=parseInt(CellValue);
		if(CellValue<StartValue || CellValue>EndValue)
		{
		count++;check++;
		    alert("Pay Range Value should be in "+RowValue+" for "+ColumnsValue);	
		    document.getElementById(RowName+ColumnsName).focus();	    
		    break;
		}
		else{
		check=0;
		}
	}StartValue1="";
	}
}alert(urlValues);
      if(count==0){
		if(ApplicableElement!=0){   
			document.CadreForm.action="../../../../HRM_Pay_Range_Cells?output=update";
    		document.CadreForm.method="POST";
    		document.CadreForm.submit();
    	}else{
    		alert("Select Pay Element");
    	}
    }
}*/
</script>
<title> Pay Range Values 7th Pay Commission </title>
</head>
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
   ArrayList columnsList=new ArrayList();
   ArrayList columnsIDList=new ArrayList();
   ArrayList rowsList=new ArrayList();
   ArrayList rowsIDList=new ArrayList();
   String dateStr="",values="",Myqry="";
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
   try{
           ps=con.prepareStatement("select PAY_RANGE_START||'-'||PAY_RANGE_END as pay_range, PAY_RANGE_CODE from HRM_PAY_RANGE_ROWS_MST where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='E06' order by PAY_RANGE_START" );
           rs=ps.executeQuery();
           while(rs.next())
           {
                 rowsList.add(rs.getString("pay_range"));
                 rowsIDList.add(rs.getString("PAY_RANGE_CODE"));
           }rs.close();
            ps.close();
        }catch(Exception e)
        {
                    e.printStackTrace();
        }
        try{
                ps=con.prepareStatement("select CLASS_DESC,CLASS_CODE from HRM_PAY_RANGE_COLUMNS_MST  where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='E06' order by CLASS_DESC" );
                rs=ps.executeQuery();
                while(rs.next())
                {
                 columnsList.add(rs.getString("CLASS_DESC"));
                 columnsIDList.add(rs.getString("CLASS_CODE"));
                }rs.close();
                 ps.close();
        }catch(Exception e)
        {
                    e.printStackTrace();
        }
  %>
<form name="HRM_Pay_Range_Cells_7th" id="HRM_Pay_Range_Cells_7th" >
<table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>Pay Range Values 7th Pay Commission</strong></div>
		</td>
	</tr>
	<tr class="tdH">
	<td>Pay Element</td>
	<td><select name="ApplicableElement" id="ApplicableElement" onchange="callServer('Get','null')">
                    <option value="0">Select Pay Element</option>
                    <jsp:scriptlet>try{
                     ps=con.prepareStatement("Select Distinct Pay_Element_Id,Pay_Element_Name From("+
"Select Applicable_Element_Id From Hrm_Pay_Range_Rows_Mst where Applicable_Element_Id in('E06','E07') )Aa Inner Join "+ 
"(Select Applicable_Element_Id From Hrm_Pay_Range_Columns_Mst)Bb On Bb.Applicable_Element_Id=Aa.Applicable_Element_Id "+
" Left Outer Join "+ 
" (Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst)Cc On Cc.Pay_Element_Id=Aa.Applicable_Element_Id" );
                   rs=ps.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet> 
                  <option value="<%=rs.getString("Pay_Element_Id") %>"><jsp:expression>rs.getString("Pay_Element_Name") </jsp:expression></option>
                 <jsp:scriptlet>
                 }rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>
                    </select></td>
	</tr></table>
	<div id="tblList" >
		<!-- 
        -->
	
	</div>
<table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
	<tr>
		<td class="table"><center>
		<input type="button" name="CmdAdd1" value="Submit" id="CmdAdd1" onclick="callServer('Update','null')" disabled="disabled"/>
		<input type="button" name="sa" value="Clear" id="sa" onclick="clearAll()"/>
		 </center></td>
	</tr>
	<tr>
		<td class="tdH">
		<div align="center"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option></select><input type="button" name="CmdPrint" value="PRINT" onclick="Report()" id="CmdPrint"/><input type="button" name="CmdExit"
			value="EXIT" id="CmdExit" onclick="self.close()"/></div>
		</td>
	</tr>
</table>
<%
if(request.getParameter("SS")!=null)
{
%>
<script type="text/javascript">alert("Updated Succesfully");</script>
<%response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/HRM_Pay_Range_Cells_7th.jsp");
}
%>
</form>
</body>
</html>