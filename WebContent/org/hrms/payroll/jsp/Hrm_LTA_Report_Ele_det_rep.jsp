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
            alert("hi")
             document.getElementById("output").value='EXCEl';
		     document.Hrm_LTA_Report_Ele_det_rep.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_Report_Ele_det_rep.submit();
     
        });
        
        
         $("#generate_report_Excel").click(function(){
        
        
            document.getElementById("output").value='EXCEl';
		    document.Hrm_LTA_Report_Ele_det_rep.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
       
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_Report_Ele_det_rep.submit();
         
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

officeid=Integer.parseInt(request.getParameter("officeid"));
process_month=Integer.parseInt(request.getParameter("process_month"));
process_year=Integer.parseInt(request.getParameter("process_year"));
unit=Integer.parseInt(request.getParameter("unit"));
lta_type=request.getParameter("lta_type");


System.out.println("process_month-->"+process_month);
System.out.println("process_year-->"+process_year);
System.out.println("unit-->"+unit);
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


String ss="select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id="+unit+" and accounting_unit_id not in('999','5','6')order by accounting_unit_name";
 ps=connection.prepareStatement(ss);
 rs=ps.executeQuery();
 while(rs.next())
 {
 acc_name=rs.getString("accounting_unit_name");
 }
 
 int loancode=0;
 String s="SELECT LTA_CODE, " +
"  LTA_DESC, " +
"  OLD_LOAN_CODE " +
" FROM HRM_LTA_TYPE_MST " +
" WHERE LTA_CODE='"+lta_type+"'";
  ps=connection.prepareStatement(s);
 rs=ps.executeQuery();
 while(rs.next())
 {
 loancode=rs.getInt("OLD_LOAN_CODE");
 }
 %>

<form name="Hrm_LTA_Report_Ele_det_rep" method="POST" action="../../../../Hrm_LTA_Report_Ele_det_rep">
 <script type="text/javascript">
	         
	         function gettable()
	         {
	         var url="../../../../../../Hrm_Emp_App_Retire_details_rep?OLevel=submit" ;
	         
	         var test=document.getElementById("test").innerHTML;
	          document.getElementById("test11").value=test;
	          /*url=url+"&test="+test;
	           alert(test);*/
	         document.EmployeeRetire_pro_rep.submit();
	        
	         
	         }
	         </script>
	



<input type="hidden" name="output" id="output" value="PDF" />
<input type="hidden" name="officeid" id="officeid" value="<%=officeid %>" />
<input type="hidden" name="process_month" id="process_month" value="<%=process_month %>" />
<input type="hidden" name="process_year" id="process_year" value="<%=process_year %>" />
<input type="hidden" name="unit" id="unit" value="<%=unit %>" />
<input type="hidden" name="lta_type" id="lta_type" value="<%=lta_type %>" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">Long Term Advance Schedule Month <%=process_month %>/<%=process_year %> <br>Div name: <%=acc_name %><br> Loan Code : <%=loancode %>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>
<div id="test"> 
<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="5%">Sl.No</td>
<td width="5%"> Ecode</td>
<td width="20%">Ename </td>
<td width="20%">Designaiton </td>
<td width="15%">LTA Name </td>
<td width="5%">Loan Amount </td>
<td width="3%">Toatl Ins </td>
<td width="10%">Amt Rec Upto Previous Month</td>
<td width="10%">Balance to be Rec</td>
<td width="10%">Amount to be rec</td>
<td width="10%">This Month Recovery</td>
<td width="3%">Current Inst</td>
<td width="3%">Balance Inst</td>
<td width="10%">Remarks</td>
</tr>
<%
int i=0;
 int emp_id=0;
 String ecode_ename="";
 String desig_name="";
 String ename="";
 String loan_code="";
 String lta_name="";
 int loan_amt=0;
 int tot_inst=0;
 int amt_rec_up_mth=0;
 int amt_rec_cur_mth=0;
 int bal=0;
 int inst_recor=0;
 int bal_inst=0;
 int month_rec=0;
 String remarks="";
String amt_rec_upto_mth="";
int bal_amt=0;
 int amt_rec_dur_mth=0;
 int cur_mth_recov=0; 
int cur_inst_no=0;
int bal_inst_no=0;		                       
  /*sql="SELECT ACCOUNTING_UNIT_ID, " +
			            		"  ACCOUNTING_FOR_OFFICE_ID, " +
			            		"  mst.EMPLOYEE_ID as EMPLOYEE_ID, " +
			            		"  decode(empname,null,' ',empname) as empname, " +
			            		"  decode(designation,null,' ',designation) as designation, " +
			            		"  PROCESS_YEAR, " +
			            		"  PROCESS_MONTH, " +
			            		"  LTA_CODE, " +
			            		"  AMOUNT_RECOVERED, " +
			            		
			            		"  PROCESS_FLOW_ID, " +
			            		"  PAY_PROCESS_ID, " +
			            		"  Hrm_Lta_Get_Tb_Data(ACCOUNTING_UNIT_ID,PROCESS_YEAR,PROCESS_MONTH,LTA_CODE) AS fastot, " +
			            		"  DATA_FROM " +
			            		"FROM " +
			            		"  (SELECT ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID , " +
			            		"    PROCESS_YEAR, " +
			            		"    PROCESS_MONTH, " +
			            		"    LTA_CODE, " +
			            		"    SUM(AMOUNT_RECOVERED) AS AMOUNT_RECOVERED , " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    PAY_PROCESS_ID, " +
			            		"    DATA_FROM " +
			            		"  FROM HRM_LTA_RECOVERY_TRN " +
			            		"  WHERE PROCESS_YEAR    ="+process_year+" " +
			            		"  AND PROCESS_MONTH    ="+process_month+" " +
			            		"  AND ACCOUNTING_UNIT_ID="+unit+" " +
			                    "  AND LTA_CODE          ='"+lta_type+"' " +
			            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID, " +
			            		"    PROCESS_YEAR, " +
			            		"    PROCESS_MONTH, " +
			            		"    LTA_CODE, " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    PAY_PROCESS_ID, " +
			            		"    DATA_FROM " +
			            		"  UNION " +
			            		"  SELECT ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID , " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		"    SUM(AMOUNT_RECOVERED) AS AMOUNT_RECOVERED , " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0        AS PAY_PROCESS_ID, " +
			            		"    'MANUAL' AS DATA_FROM " +
			            		"  FROM HRM_LTA_RECOVERY_OTHERS " +
			            		"  WHERE AC_YEAR          ="+process_year+" " +
			            		"  AND AC_MONTH          ="+process_month+" " +
			            		"  AND ACCOUNTING_UNIT_ID="+unit+" " +
			            		"  AND LTA_CODE          ='"+lta_type+"' " +
			            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID, " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0, " +
			            		"    'MANUAL' " +
			            		"  UNION " +
			            		"  SELECT ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    0 AS EMPLOYEE_ID , " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		"    SUM(JOURNAL_AMOUNT) AS AMOUNT_RECOVERED , " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0        AS PAY_PROCESS_ID, " +
			            		"    'MANUAL' AS DATA_FROM " +
			            		"  FROM HRM_LTA_JOURNAL_TRN " +
			            		"  WHERE AC_YEAR         ="+process_year+" " +
			            		"  AND AC_MONTH         ="+process_month+" " +
			            		"  AND ACCOUNTING_UNIT_ID="+unit+" " +
			            		"  AND LTA_CODE          ='"+lta_type+"' " +
			            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    0, " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0, " +
			            		"    'MANUAL' " +
			            		"  )mst " +
			            		"LEFT OUTER JOIN " +
			            		"  (SELECT employee_id, " +
			            		"    employee_name " +
			            		"    || '.' " +
			            		"    || employee_initial AS empname, " +
			            		"    designation " +
			            		"  FROM view_employee2 " +
			            		"  )sub " +
			            		"ON mst.EMPLOYEE_ID=sub.EMPLOYEE_ID";*/
			         
			         
			         
			         /*sql="SELECT A.EMPLOYEE_ID, " +
"  empname, " +
"  AC_YEAR, " +
"  AC_MONTH, " +
"  LTA_CODE, " +
"  PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME, " +
"  SANCTIONED_AMOUNT, " +
"  AMOUNT_RECOVERED, " +
"  CURRENT_INST_NO, " +
"  TOTAL_INST_NO " +
"FROM " +
"  (SELECT ACCOUNTING_UNIT_ID, " +
"    EMPLOYEE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    AMOUNT_RECOVERED, " +
"    CURRENT_INST_NO, " +
"    TOTAL_INST_NO " +
"  FROM HRM_LTA_RECOVERY_OTHERS " +
"  WHERE AC_YEAR          ="+process_year+" " +
"  AND AC_MONTH        ="+process_month+" " +
"  AND ACCOUNTING_UNIT_ID="+unit+" " +
"  UNION " +
"  SELECT ACCOUNTING_UNIT_ID, " +
"    0 AS EMPLOYEE_ID, " +
"    AC_YEAR, " +
"    AC_MONTH, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    JOURNAL_AMOUNT, " +
"    0 AS CURRENT_INST_NO, " +
"    0 AS TOTAL_INST_NO " +
"  FROM HRM_LTA_JOURNAL_TRN " +
"  WHERE AC_YEAR         ="+process_year+" " +
"  AND AC_MONTH          ="+process_month+" " +
"  AND ACCOUNTING_UNIT_ID="+unit+" " +
"  UNION " +
"  SELECT ACCOUNTING_UNIT_ID, " +
"    EMPLOYEE_ID, " +
"    PROCESS_YEAR, " +
"    PROCESS_MONTH, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    AMOUNT_RECOVERED, " +
"    0 AS CURRENT_INST_NO, " +
"    0 AS TOTAL_INST_NO " +
"  FROM HRM_LTA_RECOVERY_TRN " +
"  WHERE PROCESS_YEAR     ="+process_year+" " +
"  AND PROCESS_MONTH     ="+process_month+" " +
"  AND ACCOUNTING_UNIT_ID="+unit+" " +
"  )A " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID,SANCTIONED_AMOUNT FROM HRM_LTA_SANCTION_MST " +
"  )B " +
"ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
"LEFT OUTER JOIN " +
"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
"  )C " +
"ON C.PAY_ELEMENT_ID=A.PAY_ELEMENT_ID " +
"LEFT OUTER JOIN " +
"  (SELECT employee_id, " +
"    employee_name " +
"    || '.' " +
"    || employee_initial AS empname, " +
"    designation " +
"  FROM view_employee2 " +
"  )D " +
"ON A.EMPLOYEE_ID=D.EMPLOYEE_ID";*/
			         
			         
			         
			         sql="SELECT decode(A.EMPLOYEE_ID,0,VOUCHER_NO,A.EMPLOYEE_ID) as EMPLOYEE_ID, " +
"   decode(empname,null,' ',empname) as empname, " +
"   decode(designation,null,' ' ,designation) as designation, " +
"  PAY_ELEMENT_NAME, " +
"  SANCTIONED_AMOUNT, " +
"  TOTAL_NO_INSTALMENTS, " +
"  decode(AMT_RECOVD_UPTO_PRV_MONTH,null,' ',AMT_RECOVD_UPTO_PRV_MONTH) as AMT_RECOVD_UPTO_PRV_MONTH, " +
"  BAL_TO_BE_RECOVERED, " +
"  AMT_TOBE_RECOVD_DUR_MONTH, " +
"  AMOUNT_RECOVERED, " +
"  CURRENT_INST_NO, " +
"  BAL_INST_NO1, " +
"  OLD_LOAN_CODE,decode(REMARKS,null,' ',REMARKS) as REMARKS, " +
"  LTA_DESC, " +
"  PAY_ELEMENT_ID " +
"FROM " +
"  (SELECT EMPLOYEE_ID, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    AMOUNT_RECOVERED, " +
"    TOTAL_NO_INSTALMENTS, " +
"    AMT_RECOVD_UPTO_PRV_MONTH, " +
"    AMT_TOBE_RECOVD_DUR_MONTH, " +
"    BAL_TO_BE_RECOVERED, " +
"    CURRENT_INST_NO, " +
"    BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
"  FROM HRM_LTA_RECOVERY_TRN " +
"  WHERE ACCOUNTING_UNIT_ID    ="+unit+" " +
//"  AND ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"  AND PROCESS_YEAR            ="+process_year+" " +
"  AND PROCESS_MONTH           ="+process_month+" " +
"  AND LTA_CODE                ='"+lta_type+"' " +
"  UNION " +
"  SELECT EMPLOYEE_ID, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    AMOUNT_RECOVERED, " +
"    TOTAL_INST_NO   AS TOTAL_NO_INSTALMENTS, " +
"    0               AS AMT_RECOVD_UPTO_PRV_MONTH, " +
"    0               AS AMT_TOBE_RECOVD_DUR_MONTH, " +
"    0               AS BAL_TO_BE_RECOVERED, " +
"    CURRENT_INST_NO AS CURRENT_INST_NO, " +
"    0               AS BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
"  FROM HRM_LTA_RECOVERY_OTHERS " +
"  WHERE ACCOUNTING_UNIT_ID     ="+unit+" " +
//"  AND ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"  AND AC_YEAR                ="+process_year+" " +
"  AND AC_MONTH              ="+process_month+" " +
"  AND LTA_CODE                ='"+lta_type+"' " +
"  UNION " +
"  SELECT 0 AS EMPLOYEE_ID, " +
"    LTA_CODE, " +
"    PAY_ELEMENT_ID, " +
"    JOURNAL_AMOUNT AS AMOUNT_RECOVERED, " +
"    0              AS TOTAL_NO_INSTALMENTS, " +
"    0              AS AMT_RECOVD_UPTO_PRV_MONTH, " +
"    0              AS AMT_TOBE_RECOVD_DUR_MONTH, " +
"    0              AS BAL_TO_BE_RECOVERED, " +
"    0              AS CURRENT_INST_NO, " +
"    0              AS BAL_INST_NO1,VOUCHER_NO,'JOURNAL' as REMARKS " +
"  FROM HRM_LTA_JOURNAL_TRN " +
"  WHERE ACCOUNTING_UNIT_ID     ="+unit+" " +
//"  AND ACCOUNTING_FOR_OFFICE_ID="+officeid+" " +
"  AND AC_YEAR                 ="+process_year+" " +
"  AND AC_MONTH                ="+process_month+" " +
"  AND LTA_CODE                ='"+lta_type+"' " +
"  )A " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID,LTA_CODE,SANCTIONED_AMOUNT,PAY_ELEMENT_ID FROM HRM_LTA_SANCTION_MST " +
"  )b " +
"ON a.EMPLOYEE_ID=b.EMPLOYEE_ID and a.PAY_ELEMENT_ID=b.PAY_ELEMENT_ID " +
"LEFT OUTER JOIN " +
"  (SELECT LTA_CODE,LTA_DESC,OLD_LOAN_CODE FROM HRM_LTA_TYPE_MST " +
"  )c " +
"ON a.LTA_CODE=c.LTA_CODE " +
"LEFT OUTER JOIN " +
"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
"  )d " +
"ON a.PAY_ELEMENT_ID=d.PAY_ELEMENT_ID " +
"LEFT OUTER JOIN " +
"  (SELECT employee_id, " +
"    employee_name " +
"    || '.' " +
"    || employee_initial AS empname, " +
"    designation " +
"  FROM view_employee2 " +
"  ) e " +
"ON a.EMPLOYEE_ID=e.EMPLOYEE_ID";
			         
			         
			         
			         
			         System.out.println("sql is--->"+sql);
			         
		                        ps=connection.prepareStatement(sql);
		                        //ps.setInt(1,process_year);
		                       // ps.setInt(2,process_month);
		                        //ps.setInt(3,unit);
		                       //ps.setString(4,lta_type);
		                       // ps.setInt(4,process_year);
		                        //ps.setInt(5,process_month);
		                        //ps.setInt(6,unit);
		                        //ps.setString(7,lta_type);
		                        rs=ps.executeQuery(); 
		                     
		                     while(rs.next())
		                     {    
		                     i++;
		                        emp_id=rs.getInt("EMPLOYEE_ID");		                        
		                        ename=rs.getString("empname");
		                        desig_name=rs.getString("designation");
		                        String pay_ele_name =rs.getString("PAY_ELEMENT_NAME");
		                        loan_amt=rs.getInt("SANCTIONED_AMOUNT");
		                        tot_inst=rs.getInt("TOTAL_NO_INSTALMENTS");
		                         amt_rec_upto_mth=rs.getString("AMT_RECOVD_UPTO_PRV_MONTH");
		                         bal_amt=rs.getInt("BAL_TO_BE_RECOVERED");
		                         amt_rec_dur_mth=rs.getInt("AMT_TOBE_RECOVD_DUR_MONTH"); 
		                         cur_mth_recov=rs.getInt("AMOUNT_RECOVERED"); 
		                         cur_inst_no=rs.getInt("CURRENT_INST_NO"); 
		                         bal_inst_no=rs.getInt("BAL_INST_NO1"); 
		                         remarks=rs.getString("REMARKS");
		                         //out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+i+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+emp_id+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+ename+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+pay_ele_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+loan_amt+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+tot_inst+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+amt_rec_upto_mth+"</td></tr>");
		                       out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+i+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+emp_id+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+ename+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+pay_ele_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+loan_amt+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+tot_inst+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+amt_rec_upto_mth+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+bal_amt+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+amt_rec_dur_mth+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+cur_mth_recov+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+cur_inst_no+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+bal_inst_no+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+remarks+"</td></tr>");                 
                             }
                             if(i==0)
                             {
                               out.print("<tr><td colspan='14' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>There is No Data </td></tr>");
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