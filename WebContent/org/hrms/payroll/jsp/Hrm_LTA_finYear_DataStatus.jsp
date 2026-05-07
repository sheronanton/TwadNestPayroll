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
String ltaCode="";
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
<form action="Hrm_LTA_finYear_DataStatus.jsp" name="ltaReport" method="post">
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="10%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; </td>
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
System.out.println(query);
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

<%
		 
		
		for(int i=0;i<3;i++)
		{
			String finyr=(curr_year-(i+1))+"-"+(curr_year-i);
			
			out.println("<option style='height:22px' value='"+finyr+"' > "+finyr+"</option>");
			
			
		}

 %>
</select></div></td></table> </td>
<td width="10%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close"> &nbsp; &nbsp; </td>
</tr>
</table>





<table width="100%" style="border:2px solid #0489B1"  border="1" bordercolor="#fffddd" >
<tr  height="40px"      bgcolor="#006699" >
<td width="15%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Year & Month </font> </td>
<td width="25%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">LTA Type </font>  </td>
<td width="15%" style="color: #fff;padding-left:5px;" align="center"><font size="2">Account Head Code </font>  </td>
<td width="15%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Trail Balance Amount </font>  </td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">LTA Amount </font></td>
<td width="10%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Differents  </font> </td>
<td width="15%" style="color: #fff;padding-left:5px;" align="center" ><font size="2">Status </font>  </td>

</tr>

<%
try
{
 DecimalFormat formatter = new DecimalFormat("#0.00");
String sql="SELECT PROCESS_YEAR, " +
"  PROCESS_MONTH, " +
"  A.LTA_CODE, " +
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
"  LTA_DESC, " +
"  AC_HEAD_CODE, " +
"  AMTREC, " +
"  (Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-AMTREC) AS DIFFAMOUNT, " +
"  Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)          AS TBAMOUNT , " +
"  CASE " +
"    WHEN PROCESS_FLOW_ID='FR' " +
"    THEN 'FREEZED' " +
"    ELSE 'UNFREEZED' " +
"  END AS STATUS " +
"FROM " +
"  (SELECT SUM(AMTREC) AS AMTREC, " +
"    PROCESS_YEAR, " +
"    ACCOUNTING_UNIT_ID, " +
"    PROCESS_MONTH, " +
"    PROCESS_FLOW_ID, " +
"    LTA_CODE " +
"  FROM " +
"    (SELECT PROCESS_YEAR, " +
"      ACCOUNTING_UNIT_ID, " +
"      PROCESS_MONTH, " +
"      PROCESS_FLOW_ID, " +
"      LTA_CODE, " +
"      SUM(AMOUNT_RECOVERED) AS AMTREC " +
"    FROM HRM_LTA_RECOVERY_TRN " +
"    WHERE ACCOUNTING_UNIT_ID="+accUnit+" " +
"    AND LTA_CODE            ='"+ltaCode+"' " +
"    AND AMOUNT_RECOVERED   IS NOT NULL " +
"    AND ( (PROCESS_YEAR     ="+fromYear+" " +
"    AND PROCESS_MONTH      IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (PROCESS_YEAR        ="+toYear+" " +
"    AND PROCESS_MONTH      IN (1,2,3)) ) " +
"    GROUP BY PROCESS_YEAR, " +
"      PROCESS_MONTH, " +
"      ACCOUNTING_UNIT_ID, " +
"      PROCESS_FLOW_ID, " +
"      LTA_CODE " +
"    UNION " +
"    SELECT AC_YEAR, " +
"      ACCOUNTING_UNIT_ID, " +
"      AC_MONTH, " +
"      PROCESS_FLOW_ID, " +
"      LTA_CODE, " +
"      SUM(AMOUNT_RECOVERED) AS AMTREC " +
"    FROM HRM_LTA_RECOVERY_OTHERS " +
"    WHERE ACCOUNTING_UNIT_ID="+accUnit+" " +
"    AND LTA_CODE            ='"+ltaCode+"' " +
"    AND AMOUNT_RECOVERED   IS NOT NULL " +
"    AND ( (AC_YEAR          ="+fromYear+" " +
"    AND AC_MONTH           IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (AC_YEAR             ="+toYear+" " +
"    AND AC_MONTH           IN (1,2,3)) ) " +
"    GROUP BY AC_YEAR, " +
"      AC_MONTH, " +
"      ACCOUNTING_UNIT_ID, " +
"      PROCESS_FLOW_ID, " +
"      LTA_CODE " +

"UNION " +
"SELECT AC_YEAR, " +
"  ACCOUNTING_UNIT_ID, " +
"  AC_MONTH, " +
"  PROCESS_FLOW_ID, " +
"  LTA_CODE, " +
"  SUM(JOURNAL_AMOUNT) AS AMTREC " +
"FROM HRM_LTA_JOURNAL_TRN " +
"WHERE ACCOUNTING_UNIT_ID="+accUnit+" " +
"    AND TRANS_TYPE NOT IN('DB') AND LTA_CODE            ='"+ltaCode+"' " +
"AND JOURNAL_AMOUNT     IS NOT NULL " +
"AND ( (AC_YEAR          ="+fromYear+" " +
"AND AC_MONTH           IN (4,5,6,7,8,9,10,11,12)) " +
"OR (AC_YEAR              ="+toYear+" " +
"AND AC_MONTH           IN (1,2,3)) ) " +
"GROUP BY AC_YEAR, " +
"  AC_MONTH, " +
"  ACCOUNTING_UNIT_ID, " +
"  PROCESS_FLOW_ID, " +
"  LTA_CODE" +




"    ) GG " +
"  GROUP BY PROCESS_YEAR, " +
"    ACCOUNTING_UNIT_ID, " +
"    PROCESS_MONTH, " +
"    PROCESS_FLOW_ID, " +
"    LTA_CODE " +
"  )A " +
"LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
"  )C " +
"ON C.LTA_CODE=A.LTA_CODE " +
"ORDER BY PROCESS_YEAR, " +
"  PROCESS_MONTH, " +
"  A.LTA_CODE";
System.out.println(sql);  
ps=con.prepareStatement(sql);
rs=ps.executeQuery();
int previousEmpID=0;
int previousMonth=0;
int previousYear=0;
int currentYear=0;
int currentMonth=0;
int currentEmpID=0;
int i=0;
while(rs.next())
{
	
		i++;
		
		%>
	<tr  height="40px"    onmouseover="ChangeColor(this, true);"    onmouseout="ChangeColor(this, false);"  >	
	

<td style="color: blue;padding-left:5px;" align="left"  ><font size="2">&nbsp;&nbsp;&nbsp; <%= rs.getInt("PROCESS_YEAR")+" - "+rs.getString("MONTH_NAME") %> </font> </td>
<td style="color: blue;padding-left:5px;" align="left"  ><font size="2">&nbsp;&nbsp;&nbsp;<%=rs.getString("LTA_DESC") %> </font>  </td>
<td style="color: blue;padding-left:5px;" align="center"  ><font size="2"><%=rs.getString("AC_HEAD_CODE")%>  </font></td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("TBAMOUNT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%= formatter.format(rs.getDouble("AMTREC")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font> </td>
<td style="color: blue;padding-left:5px;" align="right"  ><font size="2"><%=formatter.format(rs.getDouble("DIFFAMOUNT")) %> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font> </td>
<td style="color: blue;padding-left:5px;" align="center"  ><%{ if(rs.getString("STATUS").equalsIgnoreCase("FREEZED")) %><font size="2" color="red" > <%}  if(rs.getString("STATUS").equalsIgnoreCase("UNFREEZED"))%> <font size="2" color="green" > <%=rs.getString("STATUS") %> </font> </td>

</tr>
	<%
			
			
}
if(i==0)
{ 
  out.print("<tr><td colspan='7' style='color: blue;padding-left:5px;' align='center'>There is no data </td></tr>");
}

}
catch(Exception e)
{
}
 %>
			
</table>














<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="25%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; </td>
<td width="50%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
 </td>
<td width="25%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close"> &nbsp; &nbsp; 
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
	document.ltaReport.action="Hrm_LTA_finYear_DataStatus.jsp";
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