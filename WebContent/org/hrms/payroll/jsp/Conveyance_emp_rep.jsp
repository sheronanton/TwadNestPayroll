<%@page import="antlr.collections.impl.IntRange"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> 
   
    <%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title> Conveyance Report  </title>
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
		 document.Conveyance_emp_rep.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
        
       // Generate_Report();
        
       
         
          document.getElementById("output").value='PDF';
		 document.Conveyance_emp_rep.submit();
         
     
        
        });
        
        
         $("#generate_report_Excel").click(function(){
         
         //Generate_Report();
        
         document.getElementById("output").value='EXCEl';
		 document.Conveyance_emp_rep.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
        //alert("fasdh")
        
        //Generate_Report();
        
       
         
          document.getElementById("output").value='PDF';
		 document.Conveyance_emp_rep.submit();
         
      
        
        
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
  }
  
  %>

<%
int year=0;
 int month=0;
try
{
 
    year=Integer.parseInt(request.getParameter("eff_year"));
    month=Integer.parseInt(request.getParameter("eff_month"));
  
}
catch(Exception es)
{
System.out.println("Exception in connection...."+es);
}
 System.out.println("Exception in connection...."+year);
    System.out.println("Exception in connection...."+month);
 %>
<%
		
		int len=0;
		if(year==year)
			len=month;
		else
			len=12;
		String[] monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
		
			
			
			
			
			
		

 %>
 
<form name="Conveyance_emp_rep" method="POST" action="../../../../Conveyance_emp_rep">


<input type="hidden" name="year" id="year" value=<%=year %> />
<input type="hidden" name="month" id="month" value=<%=month %> />
<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">  Conveyance Employee Details Report <%=monthArray[month-1] %>/<%=year %> <br>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>

<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%"> Sl. No </td>
<td width="5%">Eocde </td>
<td width="10%">Emp Name </td>
<td width="20%">Designation</td>
<td width="20%">Office Name </td>
<td width="10%">Pay Band</td>
<td width="10%">Grade Pay </td>
<td width="10%">Basic Pay</td>
<td width="10%">Conveyance Amount</td>

</tr>
<%
String ename,off_name,desig_name,pay_band,grade_pay,basic_pay="";
int ecode,pay_ele_value=0;
int i=0;
int grd_tot=0;

String sql="SELECT ACCOUNTING_FOR_OFFICE_ID, " +
"  Office_Short_Name, " +
"  A.EMPLOYEE_ID, " +
"  Empname, " +
"  Designation, " +
"  Pay_Band, " +
"  Gradepay, " +
"  Basic_Pay_EL, " +
"  PAY_ELEMENT_VALUE " +
"FROM " +
"  (SELECT EMPLOYEE_ID, " +
"    PAY_ELEMENT_VALUE, " +
"    ACCOUNTING_FOR_OFFICE_ID " +
"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
"  WHERE SALARY_YEAR ="+year+"" +
"  AND SALARY_MONTH  ="+month+" " +
"  AND PAY_ELEMENT_ID='E10' " +
"  )A " +
"LEFT OUTER JOIN " +
"  (SELECT Employee_Id, " +
"    Employee_Name " +
"    || '.' " +
"    || Employee_Initial AS Empname , " +
"    Office_Short_Name, " +
"    Designation " +
"  FROM View_Employee2 " +
"  ) B " +
"ON A.Employee_Id=B.Employee_Id " +
"LEFT OUTER JOIN " +
"  (SELECT Employee_Id, " +
"    Pay_Band, " +
"    Gradepay, " +
"    BASIC_PAY AS Basic_Pay_EL " +
"  FROM Hrm_Pay_Emp_Basicpay_View " +
"  )C " +
"ON C.Employee_Id=A.Employee_Id " +
"LEFT OUTER JOIN " +
"  (SELECT Office_Id,Off_Order FROM Com_Mst_All_Offices_View " +
"  ) I " +
"ON I.Office_Id=A.ACCOUNTING_FOR_OFFICE_ID " +
"left outer join " +
"(SELECT employee_id,designation_id FROM hrm_emp_current_posting " +
")k ON a.EMPLOYEE_ID=k.EMPLOYEE_ID "+

"ORDER BY Off_Order,designation_id, " +
"  Empname";

PreparedStatement ps1=con.prepareStatement(sql);

System.out.println(sql);


  ResultSet rs1=ps1.executeQuery();
       while(rs1.next())
                        {
                       

i++;
ecode=rs1.getInt("EMPLOYEE_ID");
ename=rs1.getString("Empname");
desig_name=rs1.getString("Designation");
off_name=rs1.getString("Office_Short_Name");
pay_band=rs1.getString("Pay_Band");
basic_pay=rs1.getString("Basic_Pay_EL");
grade_pay=rs1.getString("Gradepay");
pay_ele_value=rs1.getInt("PAY_ELEMENT_VALUE");

  
  out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ecode+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+ename+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+off_name+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+pay_band+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+grade_pay+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+basic_pay+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+pay_ele_value+"</td></tr>");
}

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