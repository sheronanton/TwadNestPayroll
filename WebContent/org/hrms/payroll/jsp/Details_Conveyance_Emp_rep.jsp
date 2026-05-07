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



<link href="../../../../../../jquerycalendar/jquery.dataTables.css" rel="stylesheet"
          media="screen"/>
          
          <link href="../../../../../../jquerycalendar/jquery.dataTables.min.css" rel="stylesheet"
          media="screen"/>
          
          
          <link href="../../../../../../jquerycalendar/jquery.dataTables_themeroller.css" rel="stylesheet"
          media="screen"/>
          
          <link href="../../../../../../jquerycalendar/jquery.dataTables_themeroller.min.css" rel="stylesheet"
          media="screen"/>

    <script type="text/javascript"
            src="../scripts/EmployeeDPReport.js"></script>
            
          <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
      
      <script src="<%=request.getContextPath()%>/jquerycalendar/jquery-latest_3.6.0.js"></script>
  <script src="<%=request.getContextPath()%>/script/Proceeding_jquery-ui.min.js"></script>
 <script src="<%=request.getContextPath()%>/script/Proceeding_jquery-ui.min.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/common/jquery.magnifier.js"></script>

<script type="text/javascript" src="jquery.tablesorter.min.js"></script>
    <script src="../../../../../../jquerycalendar/jquery-latest.js"></script>
	      <script src="../../../../../../jquerycalendar/jquery.tablesorter.js"></script>
	      
	     <script src="../../../../../../jquerycalendar/jquery.tablesorter.pager.js"></script>
	 
	         
	     
	    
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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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

int desig_id=0,year,month;
desig_id=Integer.parseInt(request.getParameter("desig_id"));
year=Integer.parseInt(request.getParameter("year"));
month=Integer.parseInt(request.getParameter("month"));
System.out.println("desig_id--->"+desig_id);

 %>

 
<form name="EmployeeRetire_pro_rep" method="POST" action="../../../../../../hrmp_emp_cadre_comm_rep">




<input type="hidden" name="output" id="output" value="PDF" />

<table width="100%" style="border:1px solid #0489B1" >
<tr style="color:#fff" bgcolor="#4D94B8" align="center">
          	<td style="color: #fff;padding-left:5px;" bgcolor="#006699">Conveyance Employee Details -Report</td>
        </tr>
</table>

<table id='myTable' style='border:1px solid #0489B1' width="100%"   border='1' bordercolor='#fffddd'  >
<tr  style="color:#fff" bgcolor="#4D94B8" align="center">
        <td width="25">
        Sl. No
        </td>
       <td width="30">
        Image
        </td>
         <td width="30">
        E.code
        </td>
         <td width="35">
        Employee Name
        </td>
        <td align="center">
        Designation
        </td>
       <td align="center">
        Office Name
        </td>
      
         </tr>

<%
String desig_name="";
int ecode=0;
String empname="";
String off_name="";

String sql="SELECT a.emp_id, " +
"  Empname, " +
"  Designation, " +
"  Office_Short_Name " +
"FROM " +
"  (SELECT DISTINCT(EMPLOYEE_ID) AS emp_id, " +
"    ACCOUNTING_FOR_OFFICE_ID " +
"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
"  WHERE PAY_ELEMENT_ID='E10' " +
"  AND SALARY_YEAR    IN ("+year+") " +
"  AND SALARY_MONTH   IN ("+month+") " +
"  ) a " +
"JOIN " +
"  (SELECT employee_id, " +
"    designation_id " +
"  FROM hrm_emp_current_posting " +
"  WHERE designation_id       IN("+desig_id+") " +
"  AND EMPLOYEE_STATUS_ID NOT IN ('SAN','VRS','DIS','DTH','RES','CMR','MEV') " +
"  )b " +
"ON a.emp_id=b.employee_id " +
"LEFT OUTER JOIN " +
"  (SELECT Employee_Id, " +
"    Employee_Name " +
"    || '.' " +
"    || Employee_Initial AS Empname , " +
"    Office_Short_Name, " +
"    Designation " +
"  FROM View_Employee2 " +
"  ) d " +
"ON A.emp_id=d.Employee_Id " +
"LEFT OUTER JOIN " +
"  (SELECT Office_Id,Off_Order FROM Com_Mst_All_Offices_View " +
"  ) I " +
"ON I.Office_Id=A.ACCOUNTING_FOR_OFFICE_ID " +
"ORDER BY Off_Order, " +
"  Empname";

PreparedStatement ps1=con.prepareStatement(sql);

  ResultSet rs1=ps1.executeQuery();
   int i=0;
                       
       while(rs1.next())
       {
            i++;
     
           ecode=rs1.getInt("emp_id");
           empname=rs1.getString("Empname");
           off_name=rs1.getString("Office_Short_Name");
           desig_name=rs1.getString("DESIGNATION");
  
  
  out.print("<tr ><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'><strong>"+i+"</strong><td><img  src=ShowImageProfile.jsp?empid="+rs1.getString("emp_id")+" alt='image' height='55' width='70' class='magnify' ></img></td></td><td  style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'><strong><a href='viewServiceParticular.jsp?txtEmpId="+ecode+"'>"+ecode+"</strong></td><td colspan='' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'><strong>"+empname+"</strong></td><td colspan='' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'><strong>"+desig_name+"</strong></td><td colspan='' style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'><strong>"+off_name+"</strong></td></tr>");
}


 %>
	

</table>
<table width="100%" style="border:1px solid #0489B1" >

<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="40%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > </td>
<td width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699">  &nbsp; &nbsp;<img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)" title="Go Back"/> <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close"/></td>
</tr>

</table>


</form>
</body>
</html>