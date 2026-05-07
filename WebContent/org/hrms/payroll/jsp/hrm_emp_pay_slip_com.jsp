<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Pay Slip Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
  <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
 <script type="text/javascript" src="../script/hrm_emp_pay_slip.js"></script>
<script type="text/javascript">
	function getOffice_id()
	{
		var eid=document.getElementById("eid").value;
		javascript:location.href="../../../../org/hrms/payroll/jsp/hrm_emp_pay_slip_com.jsp?empid="+eid+"";
	}
	</script>
</head>
<body onload="loadMonth()"> 
<%
Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  String ecode="";
   String emp_name="";
   String  DESIGNATION="";
  int offid=0;
  String offname="";
    int count=0;
    
    
    try
    {
    emp_code=Integer.parseInt(request.getParameter("empid"));
    }
    catch(Exception e)
    {
    emp_code=0;
    }
    
    
	        try
	            {
	             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                         String ConnectionString="";
	                         String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
	                         String strdsn=rs.getString("Config.DSN");
	                         String strhostname=rs.getString("Config.HOST_NAME");
	                         String strportno=rs.getString("Config.PORT_NUMBER");
	                         String strsid=rs.getString("Config.SID");
	                         String strdbusername=rs.getString("Config.USER_NAME");
	                         String strdbpassword=rs.getString("Config.PASSWORD");
	                        // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                        ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection  
	                        Class.forName(strDriver.trim());
	                          connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
								request.getSession(false);
	              try
	              {
	        user_session=request.getSession(false);
			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)session.getAttribute("UserProfile");
			if(emp_code==0)
			emp_code=up.getEmployeeId();
	          //    statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
	              connection.clearWarnings();
	              }
	              catch(SQLException e1)
	              {
					 System.out.println("Exception in creating statement:"+e1);
	              }          
	           }
	          catch(Exception e1)
	          {
	             System.out.println("Exception in openeing connection:"+e1);
	          }
	           try
	              {
	                statement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR'");
	                //connection.clearWarnings();
	     //           System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
 try
	              {
	                statement1=connection.prepareStatement("select LOAN_REASON_CODE,LOAN_REASON_DESC from HRM_LNADV_LOAN_REASON_MST where PROCESS_FLOW_ID='FR'");
	                //connection.clearWarnings();
	        //        System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	            try
 			   {
            Pstmt2.setInt(1,emp_code);
            results=Pstmt2.executeQuery();
                 if(results.next())
                 {
                    offid=results.getInt("OFFICE_ID");
                    offname=results.getString("office_name");
                 }
            results.close();
            Pstmt2.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
    
    PreparedStatement ps=null;
    ResultSet rs=null;
                  
     %>
    
<form id="Emp_pay_slip" name="Emp_pay_slip" method="get" action="../../../../hrm_emp_pay_slip" >
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH" align="center">Pay Slip Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Employee  Details</th></tr>
  		 
          
          
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" value=<%= emp_code%> size="5" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="getOffice_id()" > </td>
			</tr>
			<%
			
			 
     try
     {
    
			
     String sql="SELECT EMPLOYEE_ID, " +
                               "  EMPLOYEE_INITIAL " +
                               "  || '.' " +
                               "  || EMPLOYEE_NAME AS empname, " +
                               "  DESIGNATION " +
                               "FROM VIEW_EMPLOYEE2 " +
                               "WHERE EMPLOYEE_ID="+emp_code+"";
	
                         ps=connection.prepareStatement(sql);
                      
                         rs=ps.executeQuery();
                        
                         while(rs.next())
                         {
                          emp_name=rs.getString("empname");
                           DESIGNATION=rs.getString("DESIGNATION");
                    
                         }
     }
     catch(Exception e)
     {
     System.out.println("Error is--->"+e);
     }
      %>
			
			
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" disabled="disabled" value=<%= emp_name%>> </td>
			</tr>
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="<%=DESIGNATION %>" disabled="disabled"> </td>
			</tr> 
			   
 <tr class="table">
            <td>Salary Year &amp; Month
            </td>
            
            <td>
                             
                <select name="year" id="year" onchange="loadMonth()">
                <option>--Select Year--</option>
                <%
                int i=2012;
                
                while(i<=Curr_Year)
                {
           
                out.println("<option value="+Curr_Year+">"+Curr_Year+"</option>");
                Curr_Year--;
                }
                 %>
                
                </select>
                <select name="eff_month" id="eff_month">
                <option>--Select Month--</option>
                  
                </select>
            </td>
          </tr>
          <tr>
<td colspan="2" align="center"><input type="hidden" value="PDF" name="output" id="output">
		
		
		 <input type="button" name="Print" value="Generate Employee Pay Slip"  id="Print" onclick="processid();">
		 <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
	</tr>
		</table>
  </form>

</body>
</html>