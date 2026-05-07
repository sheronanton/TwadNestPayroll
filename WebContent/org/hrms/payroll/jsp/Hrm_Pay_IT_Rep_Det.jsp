<%@page import="java.net.Inet4Address"%>
<%@page import="antlr.collections.impl.IntRange"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title> Pay Bill IT Report Details  </title>
<link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>

<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<link rel="stylesheet" href="../../../../jquerycalendar/demos.css">

<link href="../../../../../../jquerycalendar/jquery.dataTables.css" rel="stylesheet"
          media="screen"/>
          
          <link href="../../../../jquerycalendar/jquery.dataTables.min.css" rel="stylesheet"
          media="screen"/>
          
          
          <link href="../../../../jquerycalendar/jquery.dataTables_themeroller.css" rel="stylesheet"
          media="screen"/>
          
          <link href="../../../../jquerycalendar/jquery.dataTables_themeroller.min.css" rel="stylesheet"
          media="screen"/>

         

<script type="text/javascript" src="jquery.tablesorter.min.js"></script>
    <script src="../../..//..../../jquerycalendar/jquery-latest.js"></script>
	      <script src="../../../../../../jquerycalendar/jquery.tablesorter.js"></script>
	      
	     <script src="../../../../../../jquerycalendar/jquery.tablesorter.pager.js"></script>
	 
	         
	     
	     <script type="text/javascript">
	     	     
	     var arr=new Array();
	     
	    $(document).ready(function() 
    	{ 
       
        
     //  alert("fasdh")
   
        
        
         $("#generate_report_Excel1").click(function(){
         
        // Generate_Report();
         
         document.getElementById("output").value='EXCEl';
		 document.Hrm_Pay_IT_Rep_Det.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
        
       // Generate_Report();
        
        
         
          document.getElementById("output").value='PDF';
		 document.Hrm_Pay_IT_Rep_Det.submit();
         
     
        
        });
        
        
         $("#generate_report_Excel").click(function(){
         
         //Generate_Report();
        
         document.getElementById("output").value='EXCEl';
		 document.Hrm_Pay_IT_Rep_Det.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
        //alert("fasdh")
        
        //Generate_Report();
        
       
         
          document.getElementById("output").value='PDF';
		 document.Hrm_Pay_IT_Rep_Det.submit();
         
      
        
        
        //var xx = document.getElementById("eidvalue1").value;
        ////alert("valus dynamic == "+xx);
        
        
        });
        
        
    } 
); 
	     
	     </script>
	     
	    
	     
	     
</head>
<body>

  <%
  
    Connection con=null;
    ResultSet rs=null;
  
   
    PreparedStatement ps=null;
   
   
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
    e.printStackTrace();
  }
  
  %>

<%
int procyear=0;
 int prcomonth=0;
 int offid=0;
 String chkbill="";
		 
try
{
 
	offid=Integer.parseInt(request.getParameter("officeid"));
	procyear=Integer.parseInt(request.getParameter("pyear"));
	prcomonth=Integer.parseInt(request.getParameter("pmonth"));
	chkbill=request.getParameter("chkbill");
	if (chkbill.endsWith(",")) {
		chkbill = chkbill.substring(0, chkbill.length() - 1);
		}
	System.out.println("------>"+offid+""+prcomonth+"------>"+procyear+""+"chkbill----"+chkbill);
	
  
}
catch(Exception es)
{
System.out.println("Exception in connection...."+es);
//es.printStackTrace();
}
 
 %>
<%
		
	
		String[] monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
		
			
			
			
			
			
		

 %>
 
<form name="Hrm_Pay_IT_Rep_Det" method="POST" action="../../../../Hrm_Pay_IT_Rep_Det">


<input type="hidden" name="year" id="year" value=<%=procyear %> />
<input type="hidden" name="month" id="month" value=<%=prcomonth %> />
<input type="hidden" name="chkbill" id="chkbill" value=<%=chkbill %> />
<input type="hidden" name="offid" id="offid" value=<%=offid %> />

<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">  Pay Bill IT Report Details <%=monthArray[prcomonth-1] %>/<%=procyear %> <br>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>

<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%"> Sl. No </td>
<td width="5%">Emp.Id </td>
<td width="20%">Employee Name </td>
<td width="20%">Designaiton </td>
<td width="10%">Pan No </td>
<td width="7%">Total </td>
<td width="7%">IT Amount </td>
<td width="7%">NHIS Amount </td>
<td width="7%">Bill Type</td>
</tr>
<%
int Emp_Id=0;
String empName="";
String Designation="";
int Total=0;
int itAmount=0;
int count=0;
int i=0;
int grd_tot=0;
int nhisAmt=0;

String subqry="";
String billtype="";
if(chkbill.equalsIgnoreCase("REG")){
	subqry=  " AND BILL_TYPE_ID ='REG' AND SUPPLEMENT_TYPE_ID=0";
}
else if(chkbill.equalsIgnoreCase("SUP")){
	subqry = "AND BILL_TYPE_ID ='SUP' AND SUPPLEMENT_TYPE_ID=1" ;
}
else{
	subqry="AND ((BILL_TYPE_ID ='REG' AND SUPPLEMENT_TYPE_ID=0) OR (BILL_TYPE_ID ='SUP' AND SUPPLEMENT_TYPE_ID=1))";
}

String sql=" SELECT * " +
		"FROM " +
		"  (SELECT A.EMPLOYEE_ID, " +
		"    EMPLOYEE_NAME, " +
		"    DESIGNATION,DESIGNATION_ID, " +
		"    DECODE(PAN_NO,NULL,' ',PAN_NO) AS PAN_NO, " +
		"    TOTAL, " +
		"    DECODE(IT_AMOUNT,NULL,0,IT_AMOUNT) AS IT_AMOUNT, " +
		"    DECODE(NHISAMT,NULL,0,NHISAMT)     AS NHISAMT , " +
		"    BILL_TYPE_ID, " +
		"    OFFICE_NAME " +
		"  FROM " +
		"    (SELECT EMPLOYEE_ID, " +
		"      DESIGNATION_ID " +
		"    FROM HRM_EMP_CURRENT_POSTING " +
		"    WHERE office_id             ="+offid+" " +
		"    AND EMPLOYEE_STATUS_ID NOT IN ('SAN', 'VRS', 'DTH', 'DIS', 'MEV', 'CMR', 'RES') " +
		"    ) A " +
		"  JOIN " +
		"    (SELECT PAY_PROCESS_ID, " +
		"      ACCOUNTING_FOR_OFFICE_ID, " +
		"      EMPLOYEE_ID " +
		"    FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
		"    WHERE PAY_PROCESS_ID IN " +
		"      (SELECT PAY_PROCESS_ID " +
		"      FROM HRM_PAY_REG_BILL_PROCESS_MST " +
		"    WHERE PAY_PROCESS_MONTH="+prcomonth+" " +
		"    AND PAY_PROCESS_YEAR   ="+procyear+" " +
		" "+subqry+" " +
		"    ) " +
		"  )B " +
		"  ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT PAY_PROCESS_ID, " +
		"      BILL_TYPE_ID " +
		"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
		"    ORDER BY BILL_TYPE_ID " +
		"    )BILL_TYPE " +
		"  ON B.PAY_PROCESS_ID=BILL_TYPE.PAY_PROCESS_ID " +
		"  JOIN " +
		"    (SELECT EMPLOYEE_ID, BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW " +
		"    )D " +
		"  ON D.EMPLOYEE_ID=A.EMPLOYEE_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT EMPLOYEE_ID, BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW_7TH " +
		"    )seventh " +
		"  ON D.EMPLOYEE_ID=seventh.EMPLOYEE_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT EMPLOYEE_ID, " +
		"      EMPLOYEE_INITIAL " +
		"      || ' . ' " +
		"      || EMPLOYEE_NAME AS EMPLOYEE_NAME, " +
		"      DESIGNATION " +
		"    FROM VIEW_EMPLOYEE2 " +
		"    )C " +
		"  ON C.EMPLOYEE_ID=A.EMPLOYEE_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT SUM(PAY_ELEMENT_VALUE) AS TOTAL , " +
		"      EMPLOYEE_ID, " +
		"      SALARY_PROCESS_ID " +
		"    FROM HRM_PAY_EMP_EARNINGS_TRN " +
		"    GROUP BY EMPLOYEE_ID, " +
		"      SALARY_PROCESS_ID " +
		"    ) I " +
		"  ON I.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
		"  AND I.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT EMPLOYEE_ID, " +
		"      PAY_ELEMENT_ID, " +
		"      SALARY_PROCESS_ID, " +
		"      AMT_RECOVD_DUR_MONTH AS IT_AMOUNT " +
		"    FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
		"    WHERE PAY_ELEMENT_ID      ='D43' " +
		"    AND AMT_RECOVD_DUR_MONTH <> 0 " +
		"    )J " +
		"  ON J.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
		"  AND J.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT EMPLOYEE_ID, " +
		"      PAY_ELEMENT_ID, " +
		"      SALARY_PROCESS_ID, " +
		"      AMT_RECOVD_DUR_MONTH AS NHISAMT " +
		"    FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
		"    WHERE PAY_ELEMENT_ID      ='D44' " +
		"    AND AMT_RECOVD_DUR_MONTH <> 0 " +
		"    AND IS_RECOVERY_EFFECTED  ='Y' " +
		"    )K " +
		"  ON K.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
		"  AND K.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT EMPLOYEE_ID,PAN_NO FROM HRM_PAY_EMP_BANK_AC_MST " +
		"    )pan " +
		"  ON A.EMPLOYEE_ID=pan.EMPLOYEE_ID " +
		"  LEFT OUTER JOIN " +
		"    (SELECT OFFICE_ID, " +
		"      OFFICE_NAME " +
		"    FROM COM_MST_OFFICES " +
		"    WHERE OFFICE_STATUS_ID ='CR' " +
		"    )OFFI " +
		"  ON B.ACCOUNTING_FOR_OFFICE_ID=OFFI.OFFICE_ID " +
		"  ORDER BY ACCOUNTING_FOR_OFFICE_ID , " +
		"    DESIGNATION_ID, " +
		"    EMPLOYEE_ID " +
		"  ) " +
		"WHERE TOTAL >0 " +
		"ORDER BY BILL_TYPE_ID,DESIGNATION_ID";




/* String sql="SELECT * FROM  " +
        " ( SELECT A.EMPLOYEE_ID, " +
		"  EMPLOYEE_NAME, " +
		"  DESIGNATION, " +
		"  DECODE(PAN_NO,NULL,' ',PAN_NO) AS PAN_NO, " +
		"  TOTAL, " +
		"  DECODE(IT_AMOUNT,NULL,0,IT_AMOUNT) AS IT_AMOUNT,DECODE(NHISAMT,NULL,0,NHISAMT) AS NHISAMT " +
		" FROM " +
		"  (SELECT EMPLOYEE_ID, " +
		"    DESIGNATION_ID " +
		"  FROM HRM_EMP_CURRENT_POSTING " +
		"  WHERE office_id             ="+offid+" " +
		"  AND EMPLOYEE_STATUS_ID NOT IN ('SAN', 'VRS', 'DTH', 'DIS', 'MEV', 'CMR', 'RES') " +
		"  ) A " +
		" JOIN " +
		"  (SELECT PAY_PROCESS_ID, " +
		"    ACCOUNTING_FOR_OFFICE_ID, " +
		"    EMPLOYEE_ID " +
		"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
		"  WHERE PAY_PROCESS_ID IN " +
		"    (SELECT PAY_PROCESS_ID " +
		"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
		"    WHERE PAY_PROCESS_MONTH="+prcomonth+" " +
		"    AND PAY_PROCESS_YEAR   ="+procyear+" " +
		" "+subqry+" " +
		"    ) " +
		"  )B " +
		" ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
		" JOIN " +
		"  (SELECT EMPLOYEE_ID, BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW_7TH " +
		"  )D " +
		" ON D.EMPLOYEE_ID=A.EMPLOYEE_ID " +
		" LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID, " +
		"    EMPLOYEE_INITIAL " +
		"    || ' . ' " +
		"    || EMPLOYEE_NAME AS EMPLOYEE_NAME, " +
		"    DESIGNATION " +
		"  FROM VIEW_EMPLOYEE2 " +
		"  )C " +
		" ON C.EMPLOYEE_ID=A.EMPLOYEE_ID " +
		" LEFT OUTER JOIN " +
		"  (SELECT SUM(PAY_ELEMENT_VALUE) AS TOTAL , " +
		"    EMPLOYEE_ID, " +
		"    SALARY_PROCESS_ID " +
		"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
		"  GROUP BY EMPLOYEE_ID, " +
		"    SALARY_PROCESS_ID " +
		"  ) I " +
		" ON I.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
		" AND I.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
		" LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID, " +
		"    PAY_ELEMENT_ID, " +
		"    SALARY_PROCESS_ID, " +
		"    AMT_RECOVD_DUR_MONTH AS IT_AMOUNT " +
		"  FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
		"  WHERE PAY_ELEMENT_ID      ='D43' " +
		"  AND AMT_RECOVD_DUR_MONTH <> 0 " +
		"  )J " +
		" ON J.EMPLOYEE_ID       =A.EMPLOYEE_ID " +
		" AND J.SALARY_PROCESS_ID=B.PAY_PROCESS_ID " +
		" LEFT OUTER JOIN " +
		"(SELECT EMPLOYEE_ID, " +
		" PAY_ELEMENT_ID, " +
		" SALARY_PROCESS_ID, " +
		" AMT_RECOVD_DUR_MONTH AS NHISAMT " +
		" FROM HRM_PAY_EMP_RECOVERY_SCHEDULE " +
		" WHERE PAY_ELEMENT_ID      ='D44' " +
		" AND AMT_RECOVD_DUR_MONTH <> 0  AND IS_RECOVERY_EFFECTED ='Y' " +
		")K ON K.EMPLOYEE_ID       =A.EMPLOYEE_ID AND K.SALARY_PROCESS_ID=B.PAY_PROCESS_ID" +
		" LEFT OUTER JOIN " +
		"  (SELECT EMPLOYEE_ID,PAN_NO FROM HRM_PAY_EMP_BANK_AC_MST " +
		"  )pan " +
		" ON A.EMPLOYEE_ID=pan.EMPLOYEE_ID " +
		" LEFT OUTER JOIN " +
		" (SELECT OFFICE_ID, " +
		"  OFFICE_NAME " +
		" FROM COM_MST_OFFICES " +
		" WHERE OFFICE_STATUS_ID             ='CR' " +
		" )OFFI ON B.ACCOUNTING_FOR_OFFICE_ID=OFFI.OFFICE_ID" +
		" ORDER BY ACCOUNTING_FOR_OFFICE_ID , " +
		"  DESIGNATION_ID, " +
		"  EMPLOYEE_ID ) where TOTAL >0 "; */


System.out.println("---->"+sql);

ps=con.prepareStatement(sql);
rs=ps.executeQuery();

while(rs.next())
{
	i++;

 Emp_Id=rs.getInt("EMPLOYEE_ID");
 empName=rs.getString("EMPLOYEE_NAME");
 Designation=rs.getString("DESIGNATION");
 String panNo=rs.getString("PAN_NO");
 Total=rs.getInt("TOTAL");
 itAmount=rs.getInt("IT_AMOUNT");
 nhisAmt=rs.getInt("NHISAMT");
 billtype=rs.getString("BILL_TYPE_ID");
 out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+Emp_Id+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+empName+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+Designation+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+panNo+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+Total+".00</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+itAmount+".00</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+nhisAmt+".00</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+billtype+"</td></tr>");
 
}

  
 
//}

//out.print("<tr height='30' style='color:#fff'  bgcolor='#002E5C'><td colspan='2' align='right'><strong>Grand Total</strong></td></td><td colspan='' align='center'><strong>"+grd_tot+"</strong></td></tr>");
 %>
	

</table>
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