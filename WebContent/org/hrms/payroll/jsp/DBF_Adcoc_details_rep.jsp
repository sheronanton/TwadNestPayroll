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
		 document.DBF_Adcoc_details_rep.submit();
         
         });
        
        
        $("#generate_report_DBF1").click(function(){
        
        
       // Generate_Report();
        
       
         
          document.getElementById("output").value='DBF';
		 document.DBF_Adcoc_details_rep.submit();
         
     
        
        });
        
        
         $("#generate_report_Excel").click(function(){
         
         //Generate_Report();
        
         document.getElementById("output").value='EXCEl';
		 document.DBF_Adcoc_details_rep.submit();
         
         });
        
        
        $("#generate_report_DBF").click(function(){
        //alert("fasdh")
        
        //Generate_Report();
        
       
         
          document.getElementById("output").value='DBF';
		 document.DBF_Adcoc_details_rep.submit();
         
      
        
        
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

 
<form name="DBF_Adcoc_details_rep" method="POST" action="../../../../Hrm_Pay_DBF_Adhoc_Report">


<input type="hidden" name="ecs_date" id="ecs_date" value=<%=ecs_date %> />
<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">  Adhoc Bills - ECS  Report (DBF/Excel) <br>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="DBF" id="generate_report_DBF" src="images.png" width="30" height="30" style="cursor:pointer" class="DBF"  title="Download DBF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>

<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  >
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="3%"> Sl. No </td>
<td width="10%">ECSCODE</td>
<td width="7%">DESTCODE</td>
<td width="5%">MICRCODE</td>
<td width="5%">LEDFOLIO </td>
<td width="14%">DESTACNO</td>
<td width="10%">DESTNAME </td>
<td width="10%">SPONSOR</td>
<td width="10%">USERNO</td>
<td width="10%">USERNAME</td>
<td width="10%">U_CR_REF</td>
<td width="10%">AMTNUM</td>

</tr>
<%
String ename,off_name,desig_name,adhoc_desc,rem="";
int ecs_code=0;
int ecode=0;
int grp_id=0;
int i=0;
int ecs_amt=0;

								  String sql="SELECT ECSCODE, " +
					"  A.EMP_ID          AS EMPID, " +
					"  PAY_BILL_GROUP_ID AS GROUPID , " +
					"  MICR_CODE         AS DESTCODE, " +
					"  MICRCODE, " +
					"  DECODE(LEDFOLIO,NULL,' ' ,LEDFOLIO) AS LEDFOLIO, " +
					"  EMP_BANK_ACCOUNT_NO                 AS DESTACNO, " +
					"  EMPLOYEE_NAME                       AS DESTNAME, " +
					"  SPONSOR, " +
					"  USERNO, " +
					"  USERNAME, " +
					"  PAY_BILL_GROUP_ID " +
					"  ||'/' " +
					"  ||DECODE(LENGTH(A.EMP_ID),4,' ' " +
					"  ||A.EMP_ID,A.EMP_ID) " +
					"  ||DECODE(LENGTH(extract( MONTH FROM ecs_trans_date)),1,'0' " +
					"  ||extract( MONTH FROM ecs_trans_date),extract( MONTH FROM ecs_trans_date)) " +
					"  ||TO_CHAR(ecs_trans_date, 'YY')                          AS U_CR_REF, " +
					"  HRM_PAY_EMP_GET_ECS_AMT(ecs_amount, 0, AMT_FIELD_LENGTH) AS AMTNUM " +
					"FROM " +
					"  (SELECT ecs_trans_date, " +
					"    employee_id AS emp_id, " +
					"    ecs_amount " +
					"  FROM HRM_PAY_ADHOC_BILL_TRN " +
					"  WHERE ecs_trans_date = to_date('"+ecs_date+"','dd/mm,yyyy') " +
					"  AND ecs_amount       > 0 " +
					"  )A " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    ACCOUNTING_FOR_OFFICE_ID, " +
					"    PAY_BILL_GROUP_ID " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  )B " +
					"ON A.EMP_id =B.EMPloyee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT OFFICE_ID, " +
					"    ECSCODE, " +
					"    MICRCODE, " +
					"    LEDFOLIO, " +
					"    SPONSOR, " +
					"    USERNO, " +
					"    USERNAME, " +
					"    FILLER_LENGTH, " +
					"    REF_FIELD_LENGTH, " +
					"    AMT_FIELD_LENGTH " +
					"  FROM HRM_PAY_ECS_REPO_CONF_MST " +
					"  )D " +
					"ON D.OFFICE_ID=B.ACCOUNTING_FOR_OFFICE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    BANK_BRANCH_ID, " +
					"    BANK_ID, " +
					"    EMP_BANK_ACCOUNT_NO " +
					"  FROM HRM_PAY_EMP_BANK_AC_MST " +
					"  )E " +
					"ON E.EMPLOYEE_ID=A.EMP_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT BANK_ID, " +
					"    BANK_BRANCH_ID, " +
					"    MICR_CODE, " +
					"    IFSC_CODE " +
					"  FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
					"  )F " +
					"ON F.BANK_ID        =E.BANK_ID " +
					"AND F.BANK_BRANCH_ID=E.BANK_BRANCH_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    UPPER(EMPLOYEE_NAME) " +
					"    || '.' " +
					"    || UPPER(EMPLOYEE_INITIAL) AS EMPLOYEE_NAME " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )G " +
					"ON G.EMPLOYEE_ID=A.EMP_ID " +
					"ORDER BY GROUPID, " +
					"  EMPID";

                  PreparedStatement ps1=con.prepareStatement(sql);

                  System.out.println("-----"+sql);
                  
                  ResultSet rs1=ps1.executeQuery();
                  while(rs1.next())
                    {
						i++;
						ecs_code=rs1.getInt("ECSCODE");
						//ecode=rs1.getInt("EMPID");
						//grp_id=rs1.getInt("GROUPID");
						int dest_code=rs1.getInt("DESTCODE");
						int mic_code=rs1.getInt("MICRCODE");
						String let_folio =rs1.getString("LEDFOLIO");
						String dest_ac_no=rs1.getString("DESTACNO");
						String dest_name=rs1.getString("DESTNAME");
						int spons_no=rs1.getInt("SPONSOR");
						int user_no=rs1.getInt("USERNO");
						String user_name=rs1.getString("USERNAME");
						String u_cr_ref=rs1.getString("U_CR_REF");
						int amount=rs1.getInt("AMTNUM");
                //out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ecs_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+dest_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+mic_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+let_folio+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+dest_ac_no+"</td></tr>");
                      out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ecs_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+dest_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+mic_code+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+let_folio+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+dest_ac_no+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+dest_name+"</td></td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+spons_no+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+user_no+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+user_name+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+u_cr_ref+"</td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='right'>"+amount+"</td></tr>");
                    }

			if(i==0)
			{
			  out.print("<tr height='30' style ='color: blue;padding-left:5px;font-size:14px;height:60px'><td colspan='12' align='center'>There is No Data to Display</td></tr>");
			}
			 
 %>
	

</table>
<table width="100%" style="border:1px solid #0489B1" >

<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="40%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > </td>
<td width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="DBF" src="images.png" width="30" height="30" style="cursor:pointer" id="generate_report_DBF1" onclick="download('DBF')" title="Download DBF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" style="cursor:pointer" id="generate_report_Excel1"  title="Download Excel"></td>
</tr>

</table>


</form>
</body>
</html>