<%@page import="org.springframework.jdbc.core.PreparedStatementCallback"%>
<%@page import="antlr.collections.impl.IntRange"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver,java.sql.*,java.io.*,java.util.*" %>
    <%@ page import="Servlets.Security.classes.UserProfile" %>    
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title> Employee Retirement Projection Report  </title>
<link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>


	     
 	  
	        
	     
	     <script type="text/javascript">
	     	     
	   
	     
	    $(document).ready(function() 
    	{ 
    
         $("#generate_report_Excel1").click(function()
         {
            
             document.getElementById("output").value='EXCEl';
		     document.Hrm_LTA_supplement_det_rep.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_supplement_det_rep.submit();
     
        });
        
        
         $("#generate_report_Excel").click(function(){
        
        
            document.getElementById("output").value='EXCEl';
		    document.Hrm_LTA_supplement_det_rep.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
       
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_supplement_det_rep.submit();
         
        });
        
        
    } 
); 
	     
	     </script>
	    
	     
</head>
<body>
<%

int officeid=0;
int process_month=0;
int process_year=0;
int unit=0;
String lta_type="";

String sql="";
PreparedStatement ps=null;
Connection connection = null;
ResultSet rs=null;

String acc_name="";
String fin_year="";
int fromYear=0,toYear=0;
fin_year=request.getParameter("fin_year");
String[] yearSTR=fin_year.split("-");
	fromYear=Integer.parseInt(yearSTR[0]);
	toYear=Integer.parseInt(yearSTR[1]);


//officeid=Integer.parseInt(request.getParameter("officeid"));
//process_month=Integer.parseInt(request.getParameter("process_month"));
//process_year=Integer.parseInt(request.getParameter("process_year"));
//unit=Integer.parseInt(request.getParameter("unit"));
lta_type=request.getParameter("lta_type");


//System.out.println("process_month-->"+process_month);
//System.out.println("process_year-->"+process_year);
//System.out.println("unit-->"+unit);
System.out.println("lta_type-->"+lta_type);


try {

	LoadDriver driver=new LoadDriver();
	connection=driver.getConnection();
} catch (Exception ex) {
    String connectMsg =
        "Could not create the connection" + ex.getMessage() + " " +
        ex.getLocalizedMessage();
    System.out.println(connectMsg);
}

try {
    session = request.getSession(false);
    if (session == null) {
        System.out.println(request.getContextPath() + "/index.jsp");
        response.sendRedirect(request.getContextPath() + "/index.jsp");

    }
    System.out.println(session);

} catch (Exception e) {
    System.out.println("Redirect Error :" + e);
}

// JasperDesign jasperDesign = null;
File reportFile = null;


Map map = null;

try {
    System.out.println("calling Employee Detail servlet");


    /*************************************************************************/
    /*  to get the office level  */
    session = request.getSession(false);
    UserProfile empProfile =
        (UserProfile)session.getAttribute("UserProfile");

    System.out.println("user id::" + empProfile.getEmployeeId());
    int empid = empProfile.getEmployeeId(); 
    int oid = 0;
    String deptid = "", officelevel = "";

   // PreparedStatement ps = null;
    PreparedStatement ps1 = null;
   }
catch (Exception e) {
    System.out.println("Redirect Error :" + e);
}


/*String ss="select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id="+unit+" and accounting_unit_id not in('999','5','6')order by accounting_unit_name";
 ps=connection.prepareStatement(ss);
 rs=ps.executeQuery();
 while(rs.next())
 {
 acc_name=rs.getString("accounting_unit_name");
 }
 */
 int loancode=0;
 String s="SELECT LTA_CODE, " +
"  LTA_DESC, " +
"  AC_HEAD_CODE " +
" FROM HRM_LTA_TYPE_MST " +
" WHERE LTA_CODE='"+lta_type+"'";
  ps=connection.prepareStatement(s);
 rs=ps.executeQuery();
 while(rs.next())
 {
 loancode=rs.getInt("AC_HEAD_CODE");
 }
 
 String pay_elemnt="";
 String ss=null;
 String sss="SELECT PAY_ELEMENT_ID FROM HRM_LTA_PAYELEMENT_LINK WHERE LTA_CODE='"+lta_type+"'";
 PreparedStatement pssss =connection.prepareStatement(sss);
 ResultSet rssss=pssss.executeQuery();
 while(rssss.next())
 {
 ss="'"+rssss.getString("PAY_ELEMENT_ID")+"',";
 pay_elemnt=pay_elemnt+ss;
  
 }
 pay_elemnt=pay_elemnt.substring(0, pay_elemnt.length()-1);
System.out.println("pay_elemnt-->"+pay_elemnt);
 
 String montharray[]={"Jan","Feb","Mar","Apr","May","June","July","Aug","Sep","Oct","Nov","Dec"};
 
  int a_code=0;
  String sl=null;      
          sl="SELECT ac_head_code " +
					"as M_Acct_Code " +
					"FROM Hrm_Lta_Type_Mst " +
					"WHERE Lta_Code ='"+lta_type+"' " ;
					PreparedStatement sq=connection.prepareStatement(sl);
					ResultSet r=sq.executeQuery();
					while(r.next())
					{
					 a_code=r.getInt("M_Acct_Code");
					}
         System.out.print("a_code----->"+a_code);
         
 
 %>

<form name="Hrm_LTA_supplement_det_rep" method="POST" action="../../../../Hrm_LTA_supplement_det_rep">
 <script type="text/javascript">
	         
	        
	         </script>
	



<input type="hidden" name="output" id="output" value="PDF" />

<input type="hidden" name="fromyr" id="fromyr" value="<%=fromYear %>" />
<input type="hidden" name="toyr" id="toyr" value="<%=toYear %>" />
<input type="hidden" name="lta_type" id="lta_type" value="<%=lta_type %>" />
<input type="hidden" name="a_code" id="a_code" value="<%=a_code %>" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">Long Term Advance Supplement Report <%=fromYear %>-<%=toYear %> <br>  Loan Code : <%=loancode %>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>
<div id="test"> 
<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%">Sl.No</td>
<td width="5%">Ac Year/month</td>
<td width="5%">Trail Balance Debit</td>
<td width="5%">Trail Balance Credit</td>
<td width="5%">LTA Debit</td>
<td width="5%">LTA Credit</td>
<td width="5%">Difference Debit</td>
<td width="5%">Difference Credit</td>


</tr>
<%
int i=0;

 String off_name="";
 String year_mth="";
 int amt=0;
int cnt=0;
 String sqlsqry=null;
   String sqls="";
   
   
   sqls="SELECT COUNT(*) AS cnt " +
"FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
"WHERE ( (AC_YEAR ="+fromYear+" " +
"    AND AC_MONTH   IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (AC_YEAR     ="+toYear+" " +
"    AND AC_MONTH   IN (1,2,3)) ) " +
"    AND LTA_CODE   ='"+lta_type+"' " ;
   PreparedStatement   psts=connection.prepareStatement(sqls);		                       
		                       ResultSet result=psts.executeQuery(); 
		                    
		                     if(result.next())
		                     {
		                      cnt=result.getInt("cnt");
		                     }
   
   if(cnt>0)
   {
   
         sqlsqry="SELECT A.PROCESS_YEAR, " +
"  A.PROCESS_MONTH, " +
"  AMT_REC, " +
"  LTA_DESC, " +
"  AC_HEAD_CODE, " +
"  DECODE(AMT,NULL,0,AMT) AS AMT, " +
"  TB_CREDIT, " +
"  TB_DEBIT, " +
"  (coalesce(TB_CREDIT,0) -coalesce(AMT_REC,0)) AS DIF_CREDIT, " +
"   (coalesce(TB_DEBIT,0)  -coalesce(AMT,0))     AS DIF_DEBIT " +

" FROM " +
"  (SELECT SUM(TOTAL) AS AMT_REC, " +
"    LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH " +
"  FROM " +
"    (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"      LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    FROM HRM_LTA_RECOVERY_TRN " +
"    WHERE( (PROCESS_YEAR ="+fromYear+" " +
"    AND PROCESS_MONTH   IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (PROCESS_YEAR     ="+toYear+" " +
"    AND PROCESS_MONTH   IN (1,2,3)) ) " +
"    AND LTA_CODE        ='"+lta_type+"' " +
"    GROUP BY LTA_CODE, " +
"      PROCESS_YEAR, " +
"      PROCESS_MONTH " +
"    UNION ALL " +
"    SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
"      LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +
"    FROM HRM_LTA_RECOVERY_OTHERS " +
"    WHERE( (AC_YEAR ="+fromYear+" " +
"    AND AC_MONTH   IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (AC_YEAR     ="+toYear+" " +
"    AND AC_MONTH   IN (1,2,3)) ) " +
"    AND LTA_CODE   ='"+lta_type+"' " +
"    GROUP BY LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +
"    UNION ALL " +
"    SELECT SUM(journal_amount) AS total, " +
"      LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +
"    FROM HRM_LTA_JOURNAL_TRN " +
"    WHERE ( (AC_YEAR ="+fromYear+" " +
"    AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (AC_YEAR     ="+toYear+" " +
"    AND AC_MONTH    IN (1,2,3)) ) " +
"    AND LTA_CODE    ='"+lta_type+"' " +
"    GROUP BY LTA_CODE, " +
"      AC_YEAR, " +
"      AC_MONTH " +
"    ) " +
"  GROUP BY LTA_CODE, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH " +
"  ) A " +
"LEFT OUTER JOIN " +
"  (SELECT SUM(JOURNAL_AMOUNT) AS amt, " +
"    LTA_CODE, " +
"    AC_YEAR, " +
"    AC_MONTH " +
"  FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
"  WHERE ( (AC_YEAR ="+fromYear+" " +
"  AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (AC_YEAR      ="+toYear+" " +
"  AND AC_MONTH    IN (1,2,3)) ) " +
"  AND LTA_CODE    ='"+lta_type+"' " +
"  GROUP BY LTA_CODE, " +
"    AC_YEAR, " +
"    AC_MONTH " +
"  )DD " +
"ON A.PROCESS_YEAR  =DD.AC_YEAR " +
"AND A.PROCESS_MONTH=DD.AC_MONTH " +
"LEFT OUTER JOIN " +
"  (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
"  )D " +
"ON A.PROCESS_MONTH=D.MONTH_ID " +
"LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
"  )C " +
"ON C.LTA_CODE=A.LTA_CODE " +
"LEFT OUTER JOIN " +
"  (SELECT SUM(Current_Month_Credit) AS TB_CREDIT, " +
"    Cashbook_Month, " +
"    Cashbook_Year " +
"  FROM Fas_Trial_Balance " +
"  WHERE ( ( Cashbook_Year ="+fromYear+" " +
"  AND Cashbook_Month     IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (Cashbook_Year       ="+toYear+" " +
"  AND Cashbook_Month     IN (1,2,3)) ) " +
"  AND Account_Head_Code   = "+a_code+" " +
"  GROUP BY Cashbook_Month, " +
"    Cashbook_Year " +
"  )E " +
"ON E.Cashbook_Year  =A.PROCESS_YEAR " +
"AND E.Cashbook_Month=A.PROCESS_MONTH " +
"LEFT OUTER JOIN " +
"  (SELECT SUM(CURRENT_MONTH_DEBIT) AS TB_DEBIT, " +
"    Cashbook_Month, " +
"    Cashbook_Year " +
"  FROM Fas_Trial_Balance " +
"  WHERE ( ( Cashbook_Year ="+fromYear+" " +
"  AND Cashbook_Month     IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (Cashbook_Year      ="+toYear+" " +
"  AND Cashbook_Month     IN (1,2,3)) ) " +
"  AND Account_Head_Code   = "+a_code+" " +
"  GROUP BY Cashbook_Month, " +
"    Cashbook_Year " +
"  )F " +
"ON F.Cashbook_Year  =A.PROCESS_YEAR " +
"AND F.Cashbook_Month=A.PROCESS_MONTH";
         
         
         /*sqlsqry="SELECT A.PROCESS_YEAR, " +
					"  A.PROCESS_MONTH, " +
					"  AMT_REC, " +
					"  LTA_DESC, " +
					"  AC_HEAD_CODE, " +
					"    decode(AMT,null,0,AMT) AS AMT, " +
					"  Hrm_Lta_All_Tb_Debit_data ("+fromYear+", "+toYear+",A.LTA_CODE)           AS TB_DEBIT , " +
					"  Hrm_Lta_All_CR_Tb_Data("+fromYear+", "+toYear+",A.LTA_CODE)               AS TB_CREDIT, " +
					"  (Hrm_Lta_All_Tb_Debit_data ("+fromYear+", "+toYear+",A.LTA_CODE)-decode(AMT,null,0,AMT))      AS DIF_DEBIT, " +
					"  (Hrm_Lta_All_CR_Tb_Data("+fromYear+", "+toYear+",A.LTA_CODE)    - decode(AMT_REC,null,0,AMT_REC)) AS DIF_CREDIT " +
					"FROM " +
					"  (SELECT SUM(TOTAL) AS AMT_REC, " +
					"    LTA_CODE, " +
					"    PROCESS_YEAR, " +
					"    PROCESS_MONTH " +
					"  FROM " +
					"    (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
					"      LTA_CODE, " +
					"      PROCESS_YEAR, " +
					"      PROCESS_MONTH " +
					"    FROM HRM_LTA_RECOVERY_TRN " +
					"    WHERE( (PROCESS_YEAR ="+fromYear+" " +
					"    AND PROCESS_MONTH   IN (4,5,6,7,8,9,10,11,12)) " +
					"    OR (PROCESS_YEAR     ="+toYear+" " +
					"    AND PROCESS_MONTH   IN (1,2,3)) ) " +
					"    AND LTA_CODE         ='"+lta_type+"' " +
					"    GROUP BY LTA_CODE, " +
					"      PROCESS_YEAR, " +
					"      PROCESS_MONTH " +
					"    UNION ALL " +
					"    SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
					"      LTA_CODE, " +
					"      AC_YEAR, " +
					"      AC_MONTH " +
					"    FROM HRM_LTA_RECOVERY_OTHERS " +
					"    WHERE( (AC_YEAR ="+fromYear+" " +
					"    AND AC_MONTH   IN (4,5,6,7,8,9,10,11,12)) " +
					"    OR (AC_YEAR     ="+toYear+" " +
					"    AND AC_MONTH   IN (1,2,3)) ) " +
					"    AND LTA_CODE    ='"+lta_type+"' " +
					"    GROUP BY LTA_CODE, " +
					"      AC_YEAR, " +
					"      AC_MONTH " +
					"    UNION ALL " +
					"    SELECT SUM(journal_amount) AS total, " +
					"      LTA_CODE, " +
					"      AC_YEAR, " +
					"      AC_MONTH " +
					"    FROM HRM_LTA_JOURNAL_TRN " +
					"    WHERE ( (AC_YEAR ="+fromYear+" " +
					"    AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
					"    OR (AC_YEAR      ="+toYear+" " +
					"    AND AC_MONTH    IN (1,2,3)) ) " +
					"    AND LTA_CODE     ='"+lta_type+"' " +
					"    GROUP BY LTA_CODE, " +
					"      AC_YEAR, " +
					"      AC_MONTH " +
					"    ) " +
					"  GROUP BY LTA_CODE, " +
					"    PROCESS_YEAR, " +
					"    PROCESS_MONTH " +
					"  ) A " +
					"LEFT OUTER JOIN " +
					"  (SELECT SUM(JOURNAL_AMOUNT) AS amt, " +
					"    LTA_CODE, " +
					"    AC_YEAR, " +
					"    AC_MONTH " +
					"  FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
					"  WHERE ( (AC_YEAR ="+fromYear+" " +
					"  AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
					"  OR (AC_YEAR      ="+toYear+" " +
					"  AND AC_MONTH    IN (1,2,3)) ) " +
					"  AND LTA_CODE     ='"+lta_type+"' " +
					"  GROUP BY LTA_CODE, " +
					"    AC_YEAR, " +
					"    AC_MONTH " +
					"  )DD " +
					"ON A.PROCESS_YEAR  =DD.AC_YEAR " +
					"AND A.PROCESS_MONTH=DD.AC_MONTH " +
					"LEFT OUTER JOIN " +
					"  (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
					"  )D " +
					"ON A.PROCESS_MONTH=D.MONTH_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
					"  )C " +
					"ON C.LTA_CODE=A.LTA_CODE";
 */

/*String sqlsqry="SELECT A.ACCOUNTING_FOR_OFFICE_ID, " +
"  AMOUNT,office_name, " +
"  SALARY_YEAR, " +
"  SALARY_MONTH " +
"FROM " +
"  (SELECT PAY_PROCESS_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    EMPLOYEE_ID " +
"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
"  WHERE PAY_PROCESS_ID IN " +
"    (SELECT PAY_PROCESS_ID " +
"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
"    WHERE ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"    AND BILL_TYPE_ID              ='SUP' " +
"    AND SUPPLEMENT_TYPE_ID        =1 " +
"    AND ( (PAY_PROCESS_YEAR       ="+fromYear+" " +
"    AND PAY_PROCESS_MONTH        IN (4,5,6,7,8,9,10,11,12)) " +
"    OR (PAY_PROCESS_YEAR          ="+toYear+" " +
"    AND PAY_PROCESS_MONTH        IN (1,2,3)) ) " +
"    ) " +
"  )A " +
"JOIN " +
"  (SELECT SUM(AMT_RECOVD_DUR_MONTH) AS AMOUNT , " +
"    SALARY_PROCESS_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    SALARY_YEAR, " +
"    SALARY_MONTH " +
"  FROM HRM_PAY_EMP_RECOVERY_TRN " +
"  WHERE PAY_ELEMENT_ID       IN ("+pay_elemnt+") " +
"  AND ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"  AND ( (SALARY_YEAR         ="+fromYear+" " +
"  AND SALARY_MONTH           IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (SALARY_YEAR             ="+toYear+" " +
"  AND SALARY_MONTH           IN (1,2,3)) ) " +
"  GROUP BY SALARY_PROCESS_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    SALARY_YEAR, " +
"    SALARY_MONTH " +
"  UNION " +
"  SELECT SUM(JOURNAL_AMOUNT ) AS AMOUNT, " +
"    0                         AS SALARY_PROCESS_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH " +
"  FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
"  WHERE ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"  AND ( (AC_YEAR               ="+fromYear+" " +
"  AND AC_MONTH                 IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (AC_YEAR                   ="+toYear+" " +
"  AND AC_MONTH                 IN (1,2,3)) ) " +
"  GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH " +
"  )B " +
"ON A.PAY_PROCESS_ID           =B.SALARY_PROCESS_ID " +
"AND A.ACCOUNTING_FOR_OFFICE_ID=B.ACCOUNTING_FOR_OFFICE_ID" +
" left outer join " +
" (SELECT office_id,office_name FROM com_mst_offices " +
" )C ON A.ACCOUNTING_FOR_OFFICE_ID=C.office_id " +
"LEFT OUTER JOIN " +
"(SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
")D ON B.SALARY_MONTH=D.MONTH_ID";*/


System.out.println("sqlsqry----->"+sqlsqry);
                   
  String trans_type="";
			         
			         int tb_debit=0;
			         int tb_credit=0;
			         int lta_debit=0;
			         int lta_credit=0;
			         int diff_debit=0;
			         int diff_credit=0;
			         int tot_tb_debit=0;
			         int tot_tb_credit=0;
			         int tot_lta_debit=0;
			         int tot_lta_credit=0;
			         int tot_diff_debit=0;
			         int tot_diff_credit=0;
			         
		                     PreparedStatement   prest=connection.prepareStatement(sqlsqry);		                       
		                       ResultSet resset=prest.executeQuery(); 
		                     int yr=0;
		                     int mth=0;
		                     while(resset.next())
		                     {    
		                     //System.out.println("inside--");
		                     
		                      i++;		                   		                      		                                         
		                      yr  =resset.getInt("PROCESS_YEAR");
		                      mth =resset.getInt("PROCESS_MONTH");
		                      tb_debit=resset.getInt("TB_DEBIT");
		                      tb_credit=resset.getInt("TB_CREDIT");
		                      lta_debit=resset.getInt("AMT");
		                      lta_credit=resset.getInt("AMT_REC");
		                      diff_debit=resset.getInt("DIF_DEBIT");
		                      diff_credit=resset.getInt("DIF_CREDIT");
		                      String mth_name=montharray[mth-1];
		                     
		                      String sal_yr_mth=mth_name+" / "+yr;
		                    
		                    tot_tb_debit=tot_tb_debit+tb_debit;
		                    tot_tb_credit=tot_tb_credit+tb_credit;
		                    tot_lta_debit=tot_lta_debit+lta_debit;
		                    tot_lta_credit=tot_lta_credit+lta_credit;
		                    tot_diff_debit =tot_tb_debit-tot_lta_debit;
		                    tot_diff_credit=tot_tb_credit-tot_lta_credit;
		                         //out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+i+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+emp_id+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+ename+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+pay_ele_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+loan_amt+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+tot_inst+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+amt_rec_upto_mth+"</td></tr>");
		                       out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+sal_yr_mth+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+tb_debit+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+tb_credit+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+lta_debit+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+lta_credit+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+diff_debit+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+diff_credit+"</td></tr>");                 
                             }
                             
                             out.print("<tr bgcolor='#d3e8fe'><td colspan='2' style ='blue;padding-left:5px;font-size:14px;height:60px' align='center'> Regular Sub Total </td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_tb_debit+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_tb_credit+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_lta_debit+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_lta_credit+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_diff_debit+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+tot_diff_credit+"</td></tr>");
                                                          
                             if(i==0)
                             {
                               out.print("<tr><td colspan='14' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>There is No Data </td></tr>");
                             }
                       out.print("<tr><td colspan='14' bgcolor='#006699'  style ='color: #fff;padding-left:5px;font-size:14px;height:60px' align='center'>Supplement Data </td></tr>");       
                       int sp_yr=0;
                       int sp_mth=0;
                       int j=0;
                       int sp_db=0;
                       int sp_cr=0;
			String qrys="SELECT AC_YEAR, " +
"  AC_MONTH, " +
"  MONTH_DESC, " +
"  tot_supamt, " +
"  TRANS_TYPE, " +
"  SUM( " +
"  CASE " +
"    WHEN TRANS_TYPE='CR' " +
"    THEN tot_supamt " +
"    ELSE 0 " +
"  END) AS TRANS_TYPE_CR, " +
"  SUM( " +
"  CASE " +
"    WHEN TRANS_TYPE='DB' " +
"    THEN tot_supamt " +
"    ELSE 0 " +
"  END) AS TRANS_TYPE_DB " +
"FROM " +
"  (SELECT ACCOUNTING_UNIT_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH, " +
"    TRANS_TYPE, " +
"    PAY_ELEMENT_ID, " +
"    SUM(JOURNAL_AMOUNT) AS tot_supamt " +
"  FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
"  WHERE ( (AC_YEAR ="+fromYear+" " +
"  AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
"  OR (AC_YEAR      ="+toYear+" " +
"  AND AC_MONTH    IN (1,2,3)) ) " +
"  AND TRANS_TYPE  IN('DB','CR') " +
"  AND lta_code     ='"+lta_type+"' " +
"  GROUP BY ACCOUNTING_UNIT_ID, " +
"    ACCOUNTING_FOR_OFFICE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH, " +
"    TRANS_TYPE, " +
"    PAY_ELEMENT_ID " +
"  )A " +
"LEFT OUTER JOIN " +
"  (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
"  )D " +
"ON A.AC_MONTH=D.MONTH_ID " +
"GROUP BY AC_YEAR, " +
"  AC_MONTH, " +
"  MONTH_DESC, " +
"  tot_supamt, " +
"  TRANS_TYPE";
int sub_lta_tot_db=0;
int sub_lta_tot_cr=0;
int sup_fas_db=0;
int sup_fas_cr=0;
int sup_diff_db=0;
int sup_diff_cr=0;
System.out.println("qrys----->"+qrys);
                      PreparedStatement psmst=connection.prepareStatement(qrys);
                      ResultSet resst=psmst.executeQuery(); 
                       while(resst.next())
                       {
                         
                         j++;		                   		                      		                                         
		                      sp_yr  =resst.getInt("AC_YEAR");
		                      sp_mth =resst.getInt("AC_MONTH");
		                      sp_cr  =resst.getInt("TRANS_TYPE_CR");
		                      sp_db  =resst.getInt("TRANS_TYPE_DB");
		                      trans_type=resst.getString("TRANS_TYPE");
		                      
		                      
		                      
                      
                       }   
                       String mth_names=montharray[sp_mth-1];
		                 String sal_yr_mths=mth_names+" / "+sp_yr;     
		                     
		                    String qrysql=" select hrm_lta_supplement_amt("+toYear+",3,"+loancode+") as sup_amt,HRM_LTA_SUPPLEMENT_AMT_DB("+toYear+",3,"+loancode+") as tot_sup_db from dual";
		                     PreparedStatement psst=connection.prepareStatement(qrysql);
                      ResultSet rest=psst.executeQuery(); 
        
                       while(rest.next())
                       {
                         sup_fas_cr=rest.getInt("sup_amt");
                         sup_fas_db=rest.getInt("tot_sup_db");
                       }   
                       sup_diff_db=sup_fas_db-sp_db;
                       sup_diff_cr=sup_fas_cr-sp_cr;
                         
                         out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+j+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+sal_yr_mths+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_fas_db+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_fas_cr+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sp_db+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sp_cr+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_diff_db+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_diff_cr+"</td></tr>");
                        sub_lta_tot_db=sup_fas_db;
                       sub_lta_tot_cr=sup_fas_cr;
                       out.print("<tr bgcolor='#d3e8fe'><td colspan='2' style ='blue;padding-left:5px;font-size:14px;height:60px' align='center'> Supplemet Sub Total </td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sub_lta_tot_db+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sub_lta_tot_cr+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sp_db+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sp_cr+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_diff_db+"</td><td style ='color: black;padding-left:5px;font-size:14px;height:60px' align='right'>"+sup_diff_cr+"</td></tr>");   
                       }
                       else
                       {
                          out.print("<tr><td style ='color: blue;padding-left:5px;font-size:20px;height:60px' align='center' colspan='8'>There is No Record to Display</td></tr>");
                       }
 %>

</table>
</div>
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="40%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > </td>
<td width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" id="generate_report_PDF1" onclick="download('PDF')" title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" style="cursor:pointer" id="generate_report_Excel1"  title="Download Excel"></td>

</tr>

</table>


</form>
</body>
</html>