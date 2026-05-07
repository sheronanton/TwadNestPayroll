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
String ecs_date="";

try
{
    ecs_date=request.getParameter("ecs_trns_dt");
    
    }
    
catch(Exception es)
{
System.out.println("Exception in connection...."+ecs_date);
}
 
 %>

 
<form name="Conveyance_emp_rep" method="POST" action="../../../../Adcoc_details_rep">


<input type="hidden" name="ecs_date" id="ecs_date" value=<%=ecs_date %> />
<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">  <strong>Adhoc Bills -  Report</strong> <br>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>

<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%"> Sl. No </td>
<td width="10%">ECS Date </td>
<td width="7%">E Code  </td>
<td width="20%">Employee Name</td>
<td width="30%">Designation </td>
<td width="14%">Adhoc Bill Describtion</td>
<td width="10%">ECS Amount </td>
<td width="10%">Remarks</td>

</tr>
<%
String ename,off_name,desig_name,ecs_dt,adhoc_desc,rem="";
int ecode;
int i=0;
int tot_ecs_amt=0;
String ecs_amt="";

		  String sql="SELECT A.EMPLOYEE_ID,PAY_BILL_GROUP_ID, " +
					"  empname,DESIGNATION_ID, " +
					"  designation, " +
					"  ECS_TRANS_DATE, " +
					"  ADHOC_BILL_TYPE_DESC, " +
					"  ECS_AMOUNT, " +
					"  DECODE(REMARKS,NULL,' ',REMARKS) AS REMARKS " +
					"FROM " +
					"  (SELECT TO_CHAR(ECS_TRANS_DATE,'dd/mm/yyyy') AS ECS_TRANS_DATE, " +
					"    EMPLOYEE_ID,DESIGNATION_ID, " +
					"    ADHOC_BILL_TYPE_ID, " +
					"    ECS_AMOUNT, " +
					"    REMARKS " +
					"  FROM HRM_PAY_ADHOC_BILL_TRN " +
					"  WHERE ECS_TRANS_DATE=to_date('"+ecs_date+"','dd/mm/yyyy') " +
					"  )A " +
					"LEFT OUTER JOIN " +
					"  (SELECT employee_id, " +
					"    employee_name " +
					"    || '.' " +
					"    || employee_initial AS empname, " +
					"    designation " +
					"  FROM view_employee2 " +
					"  )B " +
					"ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT ADHOC_BILL_TYPE_ID,ADHOC_BILL_TYPE_DESC FROM HRM_PAY_ADHOC_BILL_TYPES " +
					"  )C " +
					"ON A.ADHOC_BILL_TYPE_ID=C.ADHOC_BILL_TYPE_ID " +
					"LEFT OUTER JOIN " +
"(SELECT EMPLOYEE_ID,PAY_BILL_GROUP_ID FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
")D ON A.EMPLOYEE_ID=D.EMPLOYEE_ID ORDER BY PAY_BILL_GROUP_ID , EMPLOYEE_ID";

                  PreparedStatement ps1=con.prepareStatement(sql);

                  System.out.println(sql);
                  
                  ResultSet rs1=ps1.executeQuery();
                  while(rs1.next())
                    {
						i++;
						ecs_dt=rs1.getString("ECS_TRANS_DATE");
						ecode=rs1.getInt("EMPLOYEE_ID");
						ename=rs1.getString("Empname");
						desig_name=rs1.getString("Designation");
						adhoc_desc=rs1.getString("ADHOC_BILL_TYPE_DESC");
						ecs_amt=rs1.getString("ECS_AMOUNT");
						rem=rs1.getString("REMARKS");
                        ecs_amt=ecs_amt+".00";
                        int ecs_amt1=rs1.getInt("ECS_AMOUNT");
                      out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ecs_dt+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ecode+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+ename+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+desig_name+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+adhoc_desc+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+ecs_amt+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+rem+"</td></tr>");
                    tot_ecs_amt=tot_ecs_amt+ecs_amt1;
                    }

			if(i==0)
			{
			  out.print("<tr height='30' style ='color: blue;padding-left:5px;font-size:14px;height:60px'><td colspan='8' align='center'>There is No Data to Display</td></tr>");
			}
			
			
			
			 out.print("<tr height='30' height='30' style='color:#fff'  bgcolor='#002E5C'><td colspan='6' align='center'><strong>Total</strong></td><td colspan='2' align='center'><strong>"+tot_ecs_amt+""+".00"+"</strong></td></tr>");
			 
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