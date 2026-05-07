<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,java.text.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />


<html>
<head>
<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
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




 <script type="text/javascript">
	     	     
	   
	     
	    $(document).ready(function() 
    	{ 
      
        $("#generate_report_PDF1").click(function(){
         
          document.getElementById("output").value='PDF';
		 document.Hrm_LTA_Coope_all_details_rep.submit();
        
        });
        
        
        
        $("#generate_report_PDF").click(function(){
            
          document.getElementById("output").value='PDF';
		 document.Hrm_LTA_Coope_all_details_rep.submit();
         
        
        });
        
        
    } 
); 
	     
	     </script>




</head>
<body>
<%
int pYear=0,pMonth=0;
String finYear="";
String ltaCode=" ";

    ltaCode=request.getParameter("ltacode");
	pYear=Integer.parseInt(request.getParameter("pp_year"));
	pMonth=Integer.parseInt(request.getParameter("pp_month"));


Map<String , Integer> map=new HashMap<String , Integer>();
		map.put("TBDEBIT", 0);
		map.put("TBCREDIT", 0);
		map.put("LTADEBIT", 0);
		map.put("LTACREDIT", 0);
		map.put("DIFDEBIT", 0);
		map.put("DIFCREDIT", 0);

PreparedStatement ps=null;
ResultSet rs=null;
Connection con=null;
 try
  {
            ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
//System.out.println(finYear);
 String sql="";
			        String lta_desc="";
			        String ac_code="";
try
			        {
			         sql="SELECT LTA_CODE, " +
						"  OLD_LOAN_CODE, " +
						"  LTA_DESC, " +
						"  AC_HEAD_CODE " +
						" FROM HRM_LTA_TYPE_MST " +
						" WHERE LTA_CODE='"+ltaCode+"'";
			         ps=con.prepareStatement(sql);
			         System.out.println("sql_LTA_CODE:"+sql);
			         rs=ps.executeQuery();
			         if(rs.next())
			         {
			        	 lta_desc=rs.getString("LTA_DESC");
			        	 ac_code=rs.getString("AC_HEAD_CODE");
			        	 System.out.println("lta_desc:"+lta_desc+"ac_code:"+ac_code);
			         }
			         }
			         catch(Exception es)
			        {
			        	
			        	System.out.println("err"+es);
			        }

String	[]monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
 String month_name=monthArray[pMonth-1];
 %>
<form action="../../../../Hrm_LTA_Coope_all_details_rep" name="Hrm_LTA_Coope_all_details_rep" method="post">
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >
<td width="20%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Close" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="60%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
LTA All Office Comparative Statement Report<br>
(<%=lta_desc %>   :     Ac Code:<%=ac_code %>)<br>
(<%=pYear%> -  <%=month_name %>)
<td width="20%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF"  onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; </td>
</tr>
</table>
<table width="100%" border="1"  bordercolor="#fffddd" >
<tr  height="40px"     bgcolor="#006699" >
<td width="5%" style="color: #fff;padding-left:5px;" rowspan="2" align="center" ><font size="2">S No </font> </td>
<td width="5%" style="color: #fff;padding-left:5px;" rowspan="2" align="center" ><font size="2">Unit Id </font> </td>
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
  sql="SELECT A.ACCOUNTING_UNIT_ID, " +
"  ACCOUNTING_UNIT_NAME, " +
"  OFFICE_NAME," +
"  Hrm_Lta_Get_Tb_Debit_data (A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)                                                                                  AS TB_DEBIT , " +
"  Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)           AS TB_CREDIT, " +
"   Decode(LTADEBIT,null,0,LTADEBIT)                                               AS LONG_DEBIT, " +
"  AMT_REC                                                                                    AS LONG_CREDIT, " +
"   DECODE((Hrm_Lta_Get_Tb_Debit_data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE) - LTADEBIT),NULL,0.00,(Hrm_Lta_Get_Tb_Debit_data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE) - LTADEBIT))                                                                                                   AS DIF_DEBIT, " +
"  (Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-AMT_REC) AS DIF_CREDIT, " +
"  OLD_LOAN_CODE, " +
"  LTA_DESC, " +
"  AC_HEAD_CODE , " +
"  PROCESS_YEAR, " +
"  PROCESS_MONTH " +
"FROM " +
"  (SELECT JJ.ACCOUNTING_UNIT_ID, " +
"    AA.ACCOUNTING_FOR_OFFICE_ID, " +
"    AMT_REC, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH, " +
"    ACCOUNTING_UNIT_NAME " +
"  FROM " +
"    (SELECT ACCOUNTING_UNIT_ID, " +
"      ACCOUNTING_UNIT_NAME, " +
"      ACCOUNTING_UNIT_OFFICE_ID " +
"    FROM FAS_MST_ACCT_UNITS  where ACCOUNTING_UNIT_ID in(select ACCOUNTING_UNIT_ID from FAS_TRIAL_BALANCE " +
"  where CASHBOOK_YEAR="+pYear+" and CASHBOOK_MONTH="+pMonth+" and ACCOUNT_HEAD_CODE="+ac_code+") "+
"    )JJ " +
"  LEFT OUTER JOIN " +
"    (SELECT SUM(TOTAL) AS AMT_REC, " +
"      ACCOUNTING_FOR_OFFICE_ID, " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    FROM " +
"      (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"        ACCOUNTING_FOR_OFFICE_ID, " +
"        ACCOUNTING_UNIT_ID, " +
"        LTA_CODE, " +
"        PROCESS_YEAR, " +
"        PROCESS_MONTH " +
"      FROM HRM_LTA_RECOVERY_TRN " +
"      WHERE PROCESS_YEAR="+pYear+" " +
"      AND PROCESS_MONTH ="+pMonth+" " +
"      AND LTA_CODE      ='"+ltaCode+"' " +
"      GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
"        ACCOUNTING_UNIT_ID, " +
"        LTA_CODE, " +
"        PROCESS_YEAR, " +
"        PROCESS_MONTH " +
"      UNION ALL " +
"      SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"        ACCOUNTING_FOR_OFFICE_ID, " +
"        ACCOUNTING_UNIT_ID, " +
"        LTA_CODE, " +
"        AC_YEAR, " +
"        AC_MONTH " +
"      FROM HRM_LTA_RECOVERY_OTHERS " +
"      WHERE AC_YEAR="+pYear+" " +
"      AND AC_MONTH  ="+pMonth+" " +
"      AND LTA_CODE ='"+ltaCode+"' " +
"      GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
"        ACCOUNTING_UNIT_ID, " +
"        LTA_CODE, " +
"        AC_YEAR, " +
"        AC_MONTH " +

" UNION ALL " +
"SELECT SUM(JOURNAL_AMOUNT) AS TOTAL , " +
"  ACCOUNTING_FOR_OFFICE_ID, " +
"  ACCOUNTING_UNIT_ID, " +
"  LTA_CODE, " +
"  AC_YEAR, " +
"  AC_MONTH " +
"FROM HRM_LTA_JOURNAL_TRN " +
"WHERE AC_YEAR="+pYear+" " +
"AND AC_MONTH ="+pMonth+" " +
"AND LTA_CODE ='"+ltaCode+"' " +
"GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
"  ACCOUNTING_UNIT_ID, " +
"  LTA_CODE, " +
"  AC_YEAR, " +
"  AC_MONTH" +      
"      ) " +
"    GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
"      ACCOUNTING_UNIT_ID, " +
"      LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    ) AA " +
"  ON jj.ACCOUNTING_UNIT_ID=AA.ACCOUNTING_UNIT_ID " +
"  ) A " +
"LEFT OUTER JOIN " +
"  (SELECT ACCOUNTING_UNIT_ID, " +
"    sum(JOURNAL_AMOUNT) AS LTADEBIT " +
"  FROM HRM_LTA_JOURNAL_DEBIT_TRN "+
"  WHERE AC_YEAR="+pYear+" " +
"  AND AC_MONTH ="+pMonth+" " +
"  AND LTA_CODE ='"+ltaCode+"' " +
"  GROUP BY ACCOUNTING_UNIT_ID " +

"  )kk " +
"ON KK.ACCOUNTING_UNIT_ID=A.ACCOUNTING_UNIT_ID " +
"LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
"  )C " +
"ON C.LTA_CODE=A.LTA_CODE " +
"LEFT OUTER JOIN " +
"  (SELECT OFFICE_ID , OFFICE_NAME FROM COM_MST_OFFICES " +
"  )D " +
"ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
"ORDER BY ACCOUNTING_UNIT_ID ";
System.out.print("sql-->"+sql);
ps=con.prepareStatement(sql);
rs=ps.executeQuery();
int i=0;
while(rs.next())
{
	i++;
		map.put("TBDEBIT", (map.get("TBDEBIT")+rs.getInt("TB_DEBIT")));
		map.put("TBCREDIT",(map.get("TBCREDIT")+rs.getInt("TB_CREDIT")));
		map.put("LTADEBIT",(map.get("LTADEBIT")+rs.getInt("LONG_DEBIT")));
		map.put("LTACREDIT",(map.get("LTACREDIT")+rs.getInt("LONG_CREDIT")));
		map.put("DIFDEBIT", (map.get("DIFDEBIT")+rs.getInt("DIF_DEBIT")));
		map.put("DIFCREDIT",(map.get("DIFCREDIT")+rs.getInt("DIF_CREDIT")));
	
	%>


<td style="color: blue;padding-left:5px;" align="center" ><font size="2"><%=i %></font> </td>
<td style="color: blue;padding-left:5px;" align="center" ><font size="2"><%=rs.getInt("ACCOUNTING_UNIT_ID") %> </font> </td>
<td style="color: blue;padding-left:5px;" align="left" 	 ><font size="2">&nbsp;&nbsp;&nbsp;<%=rs.getString("ACCOUNTING_UNIT_NAME") %></font>  </td>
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
<td width="10%" style="color: #fff;padding-left:5px;" align="center" colspan="3"><font size="2">Total </font> </td>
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
<td width="25%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Close" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="50%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > 
 </td>
<td width="25%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" id="generate_report_PDF1" onclick="getPdf()"  src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF" > &nbsp; &nbsp; 
<input type="hidden" name="output" id="output" value="PDF" />
<input type="hidden" id="ltaCode" name="ltaCode" value="<%=ltaCode%>"/>
<input type="hidden" id="pYear" name="pYear" value="<%=pYear%>" />
<input type="hidden" id="pMonth" name="pMonth" value="<%=pMonth%>"/>
</td>
</tr>
</table>
</form>
</body>

</html>