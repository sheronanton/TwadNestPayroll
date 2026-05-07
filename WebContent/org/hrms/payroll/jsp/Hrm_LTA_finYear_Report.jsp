<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<%@ page import="java.sql.*,java.util.*,java.text.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
<head>
<style type="text/css">

select { 
border:0; 
color:black; 
background:#BBBBBB;
font-family:serif;
vertical-align: middle;
font-size:12px; 
font-weight:bold; 
padding:2px 10px; 
height:25px;
valign:middle;
*background:#006699; 
-webkit-appearance: none; }
#mainselection { overflow:hidden; width:150px;
-moz-border-radius: 9px 9px 9px 9px;
-webkit-border-radius: 9px 9px 9px 9px;
border-radius: 9px 9px 9px 9px;

background: url(arrow.gif) no-repeat scroll 100px 5px #006699; 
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
int accUnit=0,officeID=0,fromYear=0,toYear=0;
String finYear="",officeLevel="",userID="";
String ltaCode="HBA";
Calendar now = Calendar.getInstance();
int curr_year=now.get(Calendar.YEAR);
int curr_mnth=now.get(Calendar.MONTH);
curr_mnth=curr_mnth+1;
String	[]monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
		
if(curr_mnth>=4)
	curr_year=curr_year+1;

PreparedStatement ps=null;
ResultSet rs=null;
Connection con=null;
LoadDriver driver = new LoadDriver();
Map<String , Integer> map=new HashMap<String , Integer>();
		map.put("AMTREC", 0);
		map.put("CURREC", 0);
		
HttpSession session=request.getSession(false);
UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");      
System.out.println("user id::"+empProfile.getEmployeeId());
int empid=empProfile.getEmployeeId();
userID="twad"+empid;
try
{
	con = driver.getConnection();
	if(con.isClosed())
		System.out.println("Failure");
	
	ltaCode=request.getParameter("ltaCode");	
	accUnit=Integer.parseInt(request.getParameter("accUnit"));
	finYear=request.getParameter("finYear");
	String[] yearSTR=finYear.split("-");
	fromYear=Integer.parseInt(yearSTR[0]);
	toYear=Integer.parseInt(yearSTR[1]);
	
	
	
}
catch(Exception e)
{
if(con.isClosed())
		System.out.println("Failure");
System.out.println(e);
accUnit=0;
fromYear=(curr_year-1);
toYear=curr_year;
finYear=fromYear+"-"+toYear;

}
System.out.println(finYear);
 %>
<form action="Hrm_LTA_finYear_Report.jsp" name="ltaReport" method="post">
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="10%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="80%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
<table width="100%"  ><tr>
<td align="left" width="40%" >

<div id="mainselection3">
<select name="accUnit"  id="accUnit" style="width:400px" onchange="changeDetails()" >
<option value="0" style="height:22px"  >-- Select Accounting Unit --</option>
<%
String querySTR="SELECT A.OFFICE_ID,A.OFFICE_LEVEL_ID FROM COM_MST_OFFICES A WHERE A.OFFICE_ID=(select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID="+empid+")" ;
ps=con.prepareStatement(querySTR);
rs=ps.executeQuery();
if(rs.next())
{
officeID=rs.getInt("OFFICE_ID");
officeLevel=rs.getString("OFFICE_LEVEL_ID");
}
System.out.println("finYear 	: "+finYear);
System.out.println("officeID 	: "+officeID);
System.out.println("officeLevel : "+officeLevel);
System.out.println("userID 		: "+userID);

ArrayList account_units=r.getAccountUnits(finYear,officeID,officeLevel,userID);
for (int i = 0; i < account_units.size(); i += 2) 
{
	
	out.println("<option style='height:22px' value='"+account_units.get(i)+"' > "+account_units.get(i + 1)+"</option>");
}
System.out.println(ltaCode);
 %>

</select>
</div>
</td>
 <td align="center" width="40%" >

<div id="mainselection3">
<select name="ltaCode" id="ltaCode" style="width:250px" onchange="changeDetails()" >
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

</select></div></td><td align="right" width="20%" >
<div id="mainselection3">
<select name="finYear" id="finYear" style="width:150px" onchange="changeDetails()" >
<option value="" style="height:22px"  >-- Select Financial Year --</option>
<%
		 
		
		for(int i=0;i<3;i++)
		{
			String finyr=(curr_year-(i+1))+"-"+(curr_year-i);
			
			out.println("<option style='height:22px' value='"+finyr+"' > "+finyr+"</option>");
			
			
		}

 %>
</select></div></td></table> </td>
<td width="10%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF"  onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel" ></td>
</tr>
</table>
<table width="100%" style="border:2px solid #0489B1"  border="1" bordercolor="#fffddd" >
<tr  height="40px"      bgcolor="#006699" >
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Ecode </font> </td>
<td width="20%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Employee Name</font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Loan Amt </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Total Inst </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Amt Rec </font></td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Inst Rec </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Inst Bal </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Bal Amount </font> </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Current Recovery </font>  </td>


</tr>

<%
 DecimalFormat formatter = new DecimalFormat("#0.00");
String sql="SELECT A.LTA_CODE, " +
"  LTA_DESC, " +
"  EMPNAME, " +
"  OLD_LOAN_CODE, " +
"  AC_HEAD_CODE, " +
"  A.ACCOUNTING_UNIT_ID, " +
"  A.ACCOUNTING_FOR_OFFICE_ID, " +
"  OFFICE_NAME, " +
"  A.EMPLOYEE_ID, " +
"  DESIGNATION, " +
"  TB_DATA, " +
"  CASE " +
"    WHEN A.PROCESS_MONTH=1 " +
"    THEN 'January' " +
"    WHEN A.PROCESS_MONTH=2 " +
"    THEN 'February' " +
"    WHEN A.PROCESS_MONTH=3 " +
"    THEN 'March' " +
"    WHEN A.PROCESS_MONTH=4 " +
"    THEN 'April' " +
"    WHEN A.PROCESS_MONTH=5 " +
"    THEN 'May' " +
"    WHEN A.PROCESS_MONTH=6 " +
"    THEN 'June' " +
"    WHEN A.PROCESS_MONTH=7 " +
"    THEN 'July' " +
"    WHEN A.PROCESS_MONTH=8 " +
"    THEN 'August' " +
"    WHEN A.PROCESS_MONTH=9 " +
"    THEN 'September' " +
"    WHEN A.PROCESS_MONTH=10 " +
"    THEN 'October' " +
"    WHEN A.PROCESS_MONTH=11 " +
"    THEN 'November' " +
"    WHEN A.PROCESS_MONTH=12 " +
"    THEN 'December' " +
"  END AS MONTH_NAME, " +
"  A.PROCESS_YEAR, " +
"  A.PROCESS_MONTH, " +
"  PAY_PROCESS_ID, " +
"  LOAN_ADVANCE_AMOUNT, " +
"  TOTAL_NO_INSTALMENTS , " +
"  (AMT_RECOVD_UPTO_PRV_MONTH+AMT_RECOVD_DUR_MONTH) AS AMTREC, " +
"  AMT_RECOVD_DUR_MONTH, " +
"  BAL_TO_BE_RECOVERED, " +
"  CURRENT_INST_NO, " +
"  (TOTAL_NO_INSTALMENTS-CURRENT_INST_NO)                                  AS BAL_INST, " +
"  (LOAN_ADVANCE_AMOUNT -(AMT_RECOVD_UPTO_PRV_MONTH+AMT_RECOVD_DUR_MONTH)) AS BAL_AMT, " +
"  CNT " +
"FROM " +
"  (SELECT LTA_CODE, " +
"    ACCOUNTING_UNIT_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    EMPLOYEE_ID, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH, " +
"    PAY_PROCESS_ID, " +
"    AMOUNT_RECOVERED, " +
"    PAY_ELEMENT_ID, " +
"    Hrm_Lta_Get_Tb_Data(ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,LTA_CODE) AS TB_DATA " +
"  FROM HRM_LTA_RECOVERY_TRN " +
"  WHERE ACCOUNTING_UNIT_ID="+accUnit+" AND AMOUNT_RECOVERED IS NOT NULL  " +
"  AND LTA_CODE                  ='"+ltaCode+"' " +
"  AND ( (PROCESS_YEAR           ="+fromYear+" " +
"  AND PROCESS_MONTH            IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (PROCESS_YEAR              ="+toYear+" " +
"  AND PROCESS_MONTH            IN (1,2,3)) ) " +
"  ) A " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH, " +
"    COUNT(*) AS CNT " +
"  FROM HRM_LTA_RECOVERY_TRN  WHERE AMOUNT_RECOVERED IS NOT NULL  " +
"  GROUP BY EMPLOYEE_ID, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH " +
"  )F " +
"ON A.EMPLOYEE_ID   =F.EMPLOYEE_ID " +
"AND A.LTA_CODE     =F.LTA_CODE " +
"AND A.PROCESS_YEAR =F.PROCESS_YEAR " +
"AND A.PROCESS_MONTH=F.PROCESS_MONTH " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID, " +
"    EMPLOYEE_NAME " +
"    || '.' " +
"    || EMPLOYEE_INITIAL AS EMPNAME, " +
"    DESIGNATION " +
"  FROM VIEW_EMPLOYEE2 " +
"  ) B " +
"ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
"LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
"  )C " +
"ON C.LTA_CODE=A.LTA_CODE " +
"LEFT OUTER JOIN " +
"  (SELECT OFFICE_ID , OFFICE_NAME FROM COM_MST_OFFICES " +
"  )D " +
"ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID, " +
"    SALARY_PROCESS_ID, " +
"    PAY_ELEMENT_ID, " +
"    LOAN_ADVANCE_AMOUNT, " +
"    TOTAL_NO_INSTALMENTS , " +
"    AMT_RECOVD_UPTO_PRV_MONTH, " +
"    AMT_RECOVD_DUR_MONTH, " +
"    BAL_TO_BE_RECOVERED, " +
"    CURRENT_INST_NO " +
"  FROM HRM_PAY_EMP_RECOVERY_TRN " +
"  WHERE IS_RECOVERY_EFFECTED !='N' " +
"  AND ACCOUNTING_UNIT_ID="+accUnit+" " +
"  )E " +
"ON E.EMPLOYEE_ID          =A.EMPLOYEE_ID " +
"AND A.PAY_PROCESS_ID      =E.SALARY_PROCESS_ID " +
"AND A.PAY_ELEMENT_ID      =E.PAY_ELEMENT_ID " +
"WHERE CURRENT_INST_NO    IS NOT NULL " +
"AND AMT_RECOVD_DUR_MONTH IS NOT NULL " +
"ORDER BY A.PROCESS_YEAR, " +
"  A.PROCESS_MONTH, " +
"  A.EMPLOYEE_ID" ;
System.out.println(sql);  
ps=con.prepareStatement(sql);
rs=ps.executeQuery();
int previousEmpID=0;
int previousMonth=0;
int previousYear=0;
int currentYear=0;
int currentMonth=0;
int currentEmpID=0;
while(rs.next())
{
		currentEmpID=rs.getInt("EMPLOYEE_ID");
		currentYear=rs.getInt("PROCESS_YEAR");
		currentMonth=rs.getInt("PROCESS_MONTH");
		
		map.put("AMTREC", (map.get("AMTREC")+rs.getInt("AMTREC")));
		map.put("CURREC",(map.get("CURREC")+rs.getInt("AMT_RECOVD_DUR_MONTH")));
		if(currentMonth!=previousMonth)
		{
			
			if(!rs.isFirst())
			{
			%>
			<tr height="40px" bgcolor="#006699">
			<td style="color: #fff;padding-left:5px;" align="center" colspan="4"><font size="2">TrialBalance for the Month of : <%=monthArray[previousMonth-1]+" / "+previousYear %> </font> </td>
			<td style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("AMTREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
			<td style="color: #fff;padding-left:5px;" align="center" colspan="3"><font size="2"> </font> </td>
			<td style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("CURREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font>  </td>

			</tr>
			<%
			map.put("AMTREC", 0);
			map.put("CURREC", 0);
			}
			%>
			<tr height="40px" bgcolor="#006699">
			<td width="10%" style="color: #fff;padding-left:5px;" align="left" colspan="9"><font size="2">Accounting Month : <%=rs.getString("MONTH_NAME")+" / "+rs.getInt("PROCESS_YEAR") %> </font> </td>

			</tr> 
			<%
			
		}
		%>
	<tr  height="40px"    onmouseover="ChangeColor(this, true);"    onmouseout="ChangeColor(this, false);"  >	
		<%
	if(previousEmpID!=currentEmpID || previousMonth!=currentMonth)
	{
	%>
<td style="color: blue;padding-left:5px;" align="center" rowspan="<%=rs.getInt("CNT") %>" ><font size="2"><%=rs.getInt("EMPLOYEE_ID") %> </font> </td>
<td style="color: blue;padding-left:5px;" align="left" rowspan="<%=rs.getInt("CNT") %>" ><font size="2"><%=rs.getString("EMPNAME") %></font>  </td>
<%} %>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("LOAN_ADVANCE_AMOUNT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=rs.getInt("TOTAL_NO_INSTALMENTS") %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font>  </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("AMTREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font></td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=rs.getInt("CURRENT_INST_NO") %>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%= rs.getInt("BAL_INST") %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("BAL_TO_BE_RECOVERED")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("AMT_RECOVD_DUR_MONTH")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font> </td>

</tr>
	<%
	
	previousMonth=currentMonth;
	previousYear=currentYear;
	previousEmpID=currentEmpID;		
			
			
}
if(previousMonth>0)
{
 %>
			<tr height="40px" bgcolor="#006699">
			<td style="color: #fff;padding-left:5px;" align="center" colspan="4"><font size="2">TrialBalance for the Month of : <%=monthArray[previousMonth-1]+" / "+currentYear %> </font> </td>
			<td style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("AMTREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
			<td style="color: #fff;padding-left:5px;" align="center" colspan="3"><font size="2"> </font> </td>
			<td style="color: #fff;padding-left:5px;" align="right"><font size="2"><%=formatter.format(map.get("CURREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font>  </td>

			</tr>
			<%} %>
</table>
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="25%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="50%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
 </td>
<td width="25%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF" onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel" >
<input type="hidden" id="outputType" name="outputType"/>
<input type="hidden" id="fromYear" name="fromYear"	/>
<input type="hidden" id="toYear" name="toYear"/>
</td>
</tr>
</table>
</form>
</body>
<!--	document.getElementById("pYear").value="";
	document.getElementById("pMonth").value="";
	document.getElementById("ltaCode").value=""; 
	-->
<script type="text/javascript">


	document.getElementById("accUnit").value="<%=accUnit%>";
	document.getElementById("ltaCode").value="<%=ltaCode%>";
	document.getElementById("finYear").value="<%=finYear%>";
	document.getElementById("fromYear").value="<%=fromYear%>";
	document.getElementById("toYear").value="<%=toYear%>";
	


function changeDetails()
{
	
	document.getElementById("outputType").value="";
	document.ltaReport.action="Hrm_LTA_finYear_Report.jsp";
	document.ltaReport.method="POST";
	document.ltaReport.submit();
}
function getPdf()
{
	
	document.getElementById("outputType").value="PDF";
	document.ltaReport.action="../../../../Hrm_LTA_Office_Report.rep";
	document.ltaReport.method="GET";
	document.ltaReport.submit();
}
function getExcel()
{
	document.getElementById("outputType").value="EXCEL";
	document.ltaReport.action="../../../../Hrm_LTA_Office_Report.rep";
	document.ltaReport.method="GET";
	document.ltaReport.submit();
}
</script>
</html>