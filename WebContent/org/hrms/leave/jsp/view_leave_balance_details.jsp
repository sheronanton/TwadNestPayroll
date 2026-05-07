<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.* ,java.text.SimpleDateFormat,java.text.DateFormat,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>View Leave Balance Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/view_leave_balance.js"></script>
<script type="text/javascript" src="../script/mydatJS.js"></script>  
</head>



<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  LoadDriver ld;
  ld = new LoadDriver();
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="";
    int count=0;
	        try
	            {
	           /*  ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                         String ConnectionString="";
	                        
	                        // String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
	                        // String strdsn=rs.getString("Config.DSN");
	                        // String strhostname=rs.getString("Config.HOST_NAME");
	                        // String strportno=rs.getString("Config.PORT_NUMBER");
	                        // String strsid=rs.getString("Config.SID");
	                         //String strdbusername=rs.getString("Config.USER_NAME");
	                         //String strdbpassword=rs.getString("Config.PASSWORD");
	                           
	                       //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;

	                       //   Class.forName(strDriver.trim());
	                       //   connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());*/
	                          connection=ld.getConnection();
								request.getSession(false);
								
								
								
								
	              try
	              {
	        user_session=request.getSession(false);

			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();

	          //    statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	             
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
    
    
  
     
java.util.Date d=new java.util.Date();
DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

System.out.println("currnt date----->"+dateFormat.format(d));
int mth=d.getMonth()+1;
int year=(d.getYear()+1900);
/*HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());*/
//String emp_id="11263";
%>
<form id="leave_balance" name="leave_balance" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH" align="center">View Leave Balance Details</th><tr></tr>
  		
          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       		<tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="empdetail();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>			
			</tr>
			 			  
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="50" name="ename" id="ename" size="50" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="50" name="edesg" id="edesg" size="50" value="" disabled="disabled"> </td>
			</tr> 
			    <tr>
          
          </tr>
         <tr class="table"> <td>Balance as per Date:</td> 
<td >
 <input type="text" name="date" id="date" class="disab" size="20" readonly="readonly" value=<%=dateFormat.format(d)%>></input>
                          

 </td></tr>
						
		</table>		
	<table id="mytable" cellspacing="4" cellpadding="2" border="1" width="70%" align="center">
		<tr class="tdH">
			<td colspan="4">Existing Details</td>
			<td>
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20" selected="selected">20</option>
                </select>
          </td>
		</tr>
		<tr style="background-color: rgb(181,195,246);">
  			
  			<th rowspan=2>Leave Type</th>
  			<th colspan=2>Balance</th>
  			<th rowspan=2>Availed so far</th>
  			<th rowspan=2>Yet To Be Approved</th>
  			<tr  style="background-color: rgb(181,195,246);"><th align="center">upto </th>
  			<th align="center" >
  			Over </th></tr>
  			
  			
  		</tr> 
  		<tbody id="tblList" class="table">
			<!-- 
          	-->
		</tbody>
		<tr>
         	<td colspan="7" class="tdH">
         		<center>Pages          
          		<select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        	</td>
         </tr>
	</table>
 <!--    <table cellspacing="3" cellpadding="2" width="70%" border="1" align="center">
        <tr>
        <td>
        </td>
	<td><INPUT type="button" value="Add Row" onclick="addRow('dataTable')" /></td> 
</tr>
</table> -->
       

		


    <table cellspacing="3" cellpadding="2" width="70%" border="1" align="center">
		 
<!-- 	<tr>
	<td align="center" colspan="2"> <input type="button" name="CmdAdd" value="SUBMIT" id="OK"   style="width: 85px">
	 
	 <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" style="width: 111px"/>			
	</td>
	

</tr> -->
<tr>
<td colspan="2" align="center">  <input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></td>
	</tr>
		</table>
  </form>
  
  <br>

</body>
</html>