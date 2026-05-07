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
		 document.Conveyance_abs_rep.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
        
       // Generate_Report();
        
       
         
          document.getElementById("output").value='PDF';
		 document.Conveyance_abs_rep.submit();
         
     
        
        });
        
        
         $("#generate_report_Excel").click(function(){
         
         //Generate_Report();
        
         document.getElementById("output").value='EXCEl';
		 document.Conveyance_abs_rep.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
        //alert("fasdh")
        
        //Generate_Report();
        
       
         
          document.getElementById("output").value='PDF';
		 document.Conveyance_abs_rep.submit();
         
      
        
        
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

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
 
<form name="Conveyance_abs_rep" method="POST" action="../../../../Conveyance_abs_rep">


<input type="hidden" name="year" id="year" value=<%=year %> />
<input type="hidden" name="month" id="month" value=<%=month %> />
<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">  Conveyance Abstract Report <%=monthArray[month-1] %>/<%=year %> <br>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>

<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%"> Sl. No </td>
<td width="10%">Designaiton </td>
<td width="10%">Count </td>

</tr>
<%
String desig_name="";
int count=0;
int i=0;
int grd_tot=0;

String sql="SELECT designation_id, " +
"  designation, " +
"  COUNT(employee_id) AS cnt " +
"FROM " +
"  (SELECT employee_id FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
"  )A " +
"LEFT JOIN " +
"  (SELECT DISTINCT(EMPLOYEE_ID) AS emp_id " +
"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
"  WHERE PAY_ELEMENT_ID='E10' " +
"  AND SALARY_YEAR    IN ("+year+") " +
"  AND SALARY_MONTH   IN ("+month+") " +
"  )B " +
"ON a.employee_id=b.emp_id " +
"LEFT JOIN " +
"  ( SELECT employee_id,designation_id FROM hrm_emp_current_posting " +
"  )C " +
"ON a.employee_id=c.employee_id " +
"LEFT JOIN " +
"  (SELECT designation_id,designation FROM HRM_MST_DESIGNATIONS " +
"  )d " +
"ON c.designation_id=d.designation_id " +
"WHERE B.emp_id    IS NOT NULL " +
"GROUP BY designation_id, " +
"  designation " +
"ORDER BY designation_id";
PreparedStatement ps1=con.prepareStatement(sql);

System.out.println(sql);


  ResultSet rs1=ps1.executeQuery();
       while(rs1.next())
                        {
i++;
desig_name=rs1.getString("DESIGNATION");
  count=rs1.getInt("cnt");
  grd_tot=grd_tot+count;
  System.out.println(desig_name);
  
  out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td colspan='' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'><a href='Details_Conveyance_Emp_rep.jsp?desig_id="+rs1.getString("DESIGNATION_ID")+"&year="+year+"&month="+month+"'>"+count+"</td></tr>");
}

out.print("<tr height='30' style='color:#fff'  bgcolor='#002E5C'><td colspan='2' align='right'><strong>Grand Total</strong></td></td><td colspan='' align='center'><strong>"+grd_tot+"</strong></td></tr>");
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