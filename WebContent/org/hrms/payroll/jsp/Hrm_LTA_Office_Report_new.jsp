<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,java.text.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>
<html>
<head>
<style type="text/css">

select { 
border:0; 
color:black; 
background:#BBBBBB;
font-family:serif;
font-size:14px; 
font-weight:bold; 
padding:2px 10px; 

*background:#006699; 
-webkit-appearance: none; }
#mainselection { overflow:hidden; width:150px;
-moz-border-radius: 9px 9px 9px 9px;
-webkit-border-radius: 9px 9px 9px 9px;
border-radius: 9px 9px 9px 9px;

background: url(arrow.gif) no-repeat scroll 120px 5px #006699; 
}
#mainselection1 { overflow:hidden; width:210px;
-moz-border-radius: 9px 9px 9px 9px;
-webkit-border-radius: 9px 9px 9px 9px;
border-radius: 9px 9px 9px 9px;

background: url(arrow.gif) no-repeat scroll 180px 5px #006699; 
}
</style>
</head>
<body>
<%
int pYear=0,pMonth=0;
String finYear="";
String ltaCode="HBA";
Calendar now = Calendar.getInstance();
int curr_year=now.get(Calendar.YEAR);
int curr_mnth=now.get(Calendar.MONTH);
curr_mnth=curr_mnth+1;

PreparedStatement ps=null;
ResultSet rs=null;
Connection con=null;
LoadDriver driver = new LoadDriver();
Map<String , Integer> map=new HashMap<String , Integer>();
		map.put("TBDEBIT", 0);
		map.put("TBCREDIT", 0);
		map.put("LTADEBIT", 0);
		map.put("LTACREDIT", 0);
		map.put("DIFDEBIT", 0);
		map.put("DIFCREDIT", 0);
try
{
	con = driver.getConnection();
	ltaCode=request.getParameter("ltaCode");
	pYear=Integer.parseInt(request.getParameter("pYear"));
	pMonth=Integer.parseInt(request.getParameter("pMonth"));
	
	
	
}
catch(Exception e)
{
	

pYear=0;
pMonth=0;
}
System.out.println(finYear);
 %>
<form action="Hrm_LTA_Office_Report_new.jsp" name="ltaReport" method="post">
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="20%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="60%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
<table width="100%" ><tr><td>LTA - </td> 
<td  >

<div id="mainselection3">
<select name="ltaCode" id="ltaCode" style="width:230px" onchange="changeDetails()" >
<option value="" style="height:22px"  >-- Select LTA Type --</option>
<%
String query="SELECT LTA_CODE,LTA_DESC FROM HRM_LTA_TYPE_MST" ;
ps=con.prepareStatement(query);
rs=ps.executeQuery();
while(rs.next())
{
	
	out.println("<option style='height:22px' value='"+rs.getString("LTA_CODE")+"' > "+rs.getString("LTA_DESC")+"</option>");
}
System.out.println(ltaCode);
 %>

</select>
</div>
</td>
 <td>

<div id="mainselection3">
<select name="pYear" id="pYear" style="width:180px" onchange="changeDetails()" >
<option value="0" style="height:22px"  >-- Select Year --</option>
<%
		int year=curr_year;
		for(int i=0;i<7;i++)
		{
			
			
			out.println("<option style='height:22px' value='"+year+"' > "+year+"</option>");
			year=year-1;
			
		}

 %>
</select></div></td><td><div id="mainselection3">
<select name="pMonth" id="pMonth" style="width:180px" onchange="changeDetails()" >
<option value="0" style="height:22px"  >-- Select Month --</option>
<%
		
		int len=0;
		if(pYear==curr_year)
			len=curr_mnth;
		else
			len=12;
		String[] monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
		for(int i=0;i<len;i++)
		{
			
			
			out.println("<option style='height:22px' value='"+(i+1)+"' > "+monthArray[i]+"</option>");
			
			
		}

 %>
</select></div></td></table> </td>
<td width="20%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF"  onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; </td>
</tr>
</table>
<table width="100%" style="border:2px solid #0489B1"  border="1" bordercolor="#fffddd" >
<tr  height="40px"      bgcolor="#006699" >
<td width="10%" style="color: #fff;padding-left:5px;" rowspan="2" align="center" ><font size="2">Unit Id </font> </td>
<td width="30%" style="color: #fff;padding-left:5px;" rowspan="2" align="center" ><font size="2">Office Name</font>  </td>
<td width="20%" style="color: #fff;padding-left:5px;" colspan="2" align="center" ><font size="2">Trial Balance Details </font> </td>
<td width="20%" style="color: #fff;padding-left:5px;" colspan="2" align="center" ><font size="2">LTA Details </font>  </td>
<td width="20%" style="color: #fff;padding-left:5px;" colspan="2" align="center" ><font size="2">Differents </font></td>


</tr>
<tr  height="40px"      bgcolor="#006699" >

<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Debit </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Credit </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Debit </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Credit </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Debit </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Credit </font>  </td>

</tr>
<%
 DecimalFormat formatter = new DecimalFormat("#0.00");
String sql="SELECT A.ACCOUNTING_UNIT_ID, " +
"  OFFICE_NAME, " +
"  Hrm_Lta_Get_Tb_Debit_data (A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)   AS TB_DEBIT  , " +
"  Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)           AS TB_CREDIT, " +
"  amt                                                                                          AS LONG_DEBIT, " +
"  AMT_REC                                                                                    AS LONG_CREDIT, " +
"  (Hrm_Lta_Get_Tb_Debit_data (A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-amt)     AS DIF_DEBIT, " +
"  (Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-AMT_REC) AS DIF_CREDIT, " +
"  OLD_LOAN_CODE, " +
"  LTA_DESC, " +
"  AC_HEAD_CODE , " +
"  PROCESS_YEAR, " +
"  PROCESS_MONTH " +
"FROM " +
"  (SELECT SUM(TOTAL) AS AMT_REC, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    ACCOUNTING_UNIT_ID, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH " +
"  FROM " +
"    (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"      ACCOUNTING_FOR_OFFICE_ID, " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    FROM HRM_LTA_RECOVERY_TRN " +
"    WHERE PROCESS_YEAR="+pYear+" " +
"    AND PROCESS_MONTH ="+pMonth+" " +
"    AND LTA_CODE      ='"+ltaCode+"' " +
"    GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    UNION ALL " +
"    SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"      ACCOUNTING_FOR_OFFICE_ID, " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +
"    FROM HRM_LTA_RECOVERY_OTHERS " +
"    WHERE AC_YEAR="+pYear+" " +
"    AND AC_MONTH ="+pMonth+" " +
"    AND LTA_CODE    ='"+ltaCode+"' " +
"    GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +

 
      "UNION ALL " +
"SELECT SUM(journal_amount) AS total, " +
"  ACCOUNTING_FOR_OFFICE_ID, " +
"  ACCOUNTING_UNIT_ID, " +
"  LTA_CODE, " +
"  AC_YEAR, " +
"  AC_MONTH " +
"FROM HRM_LTA_JOURNAL_TRN " +
"WHERE AC_YEAR="+pYear+" " +
"AND AC_MONTH  ="+pMonth+" " +
"AND LTA_CODE   ='"+ltaCode+"' " +
"GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
"  ACCOUNTING_UNIT_ID, " +
"  LTA_CODE, " +
"  AC_YEAR, " +
"  AC_MONTH" +


"    ) " +
"  GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
"    ACCOUNTING_UNIT_ID, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH " +
"  ) A " +
" LEFT OUTER JOIN " +
" (SELECT ACCOUNTING_UNIT_ID, " +
"  SUM(JOURNAL_AMOUNT) AS amt " +
" FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
" GROUP BY ACCOUNTING_UNIT_ID " +
" )DD ON A.ACCOUNTING_UNIT_ID=DD.ACCOUNTING_UNIT_ID " +
" LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
"  )C " +
"ON C.LTA_CODE=A.LTA_CODE " +
"LEFT OUTER JOIN " +
"  (SELECT OFFICE_ID , OFFICE_NAME FROM COM_MST_OFFICES " +
"  )D " +
"ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
"ORDER BY OFFICE_NAME" ;
   System.out.println(sql);
ps=con.prepareStatement(sql);
rs=ps.executeQuery();
while(rs.next())
{
	
		map.put("TBDEBIT", (map.get("TBDEBIT")+rs.getInt("TB_DEBIT")));
		map.put("TBCREDIT",(map.get("TBCREDIT")+rs.getInt("TB_CREDIT")));
		map.put("LTADEBIT",(map.get("LTADEBIT")+rs.getInt("LONG_DEBIT")));
		map.put("LTACREDIT",(map.get("LTACREDIT")+rs.getInt("LONG_CREDIT")));
		map.put("DIFDEBIT", (map.get("DIFDEBIT")+rs.getInt("DIF_DEBIT")));
		map.put("DIFCREDIT",(map.get("DIFCREDIT")+rs.getInt("DIF_CREDIT")));
	
	%>

<tr  height="40px"    onmouseover="ChangeColor(this, true);"    onmouseout="ChangeColor(this, false);"  >
<td style="color: blue;padding-left:5px;" align="center" ><font size="2"><%=rs.getInt("ACCOUNTING_UNIT_ID") %> </font> </td>
<td style="color: blue;padding-left:5px;" align="left" 	 ><font size="2">&nbsp;&nbsp;&nbsp;<%=rs.getString("OFFICE_NAME") %></font>  </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("TB_DEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("TB_CREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font>  </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("LONG_DEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font></td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("LONG_CREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("DIF_DEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("DIF_CREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font> </td>

</tr>
	<%
}

 %>
<tr height="40px" bgcolor="#006699">
<td width="10%" style="color: #fff;padding-left:5px;" align="center" colspan="2"><font size="2">Total </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("TBDEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("TBCREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("LTADEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("LTACREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("DIFDEBIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("DIFCREDIT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font>  </td>

</tr>
</table>
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="25%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="50%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
 </td>
<td width="25%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF" onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; 
<input type="hidden" id="outputType" name="outputType"/>
</td>
</tr>
</table>
</form>
</body>

<script type="text/javascript">


	document.getElementById("pYear").value="<%=pYear%>";
	document.getElementById("pMonth").value="<%=pMonth%>";
	document.getElementById("ltaCode").value="<%=ltaCode%>";

function changeDetails()
{
	
	document.getElementById("outputType").value="";
	document.ltaReport.action="Hrm_LTA_Office_Report_new.jsp";
	document.ltaReport.method="POST";
	document.ltaReport.submit();
}
function getPdf()
{
	
	document.getElementById("outputType").value="PDF";
	document.ltaReport.action="../../../../Hrm_LTA_Office_Report.rep";
	document.ltaReport.method="POST";
	document.ltaReport.submit();
}
function getExcel()
{
	document.getElementById("outputType").value="EXCEL";
	document.ltaReport.action="../../../../Hrm_LTA_Office_Report.rep";
	document.ltaReport.method="POST";
	document.ltaReport.submit();
}
</script>
</html>