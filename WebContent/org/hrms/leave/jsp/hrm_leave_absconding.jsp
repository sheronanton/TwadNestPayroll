<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Absconding from Duty</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_leave_absconding.js"></script>
</head>
<script type="text/javascript">

</script>


<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null;;
  
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="";
    int count=0;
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
	                           
	                       //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
			emp_code=up.getEmployeeId();

	              
	              Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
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
  %>
<form id="leave_absconding" name="leave_absconding" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH">Details of Unauthorised Absent/Absconding from Duty </th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
        <tr>
			 <td style="width: 251px">Absconding Report ID</td>
			<td style="width: 437px">  <input maxlength="3" name="Rep_id" id="Rep_id" value="" size="6" value="" disabled="disabled" > </td>
			</tr>
			 <td>Employee Id</td>
			<td>  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="getEmployee()">
			 <%
                              session=request.getSession(false);
                             if(session.getAttribute("Admin")!=null && ((String)session.getAttribute("Admin")).equalsIgnoreCase("YES"))
                             {
                             %>
                            <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopup();">
                             <%}else{%>
                             
                              <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">
                             <%}%>
                              
			
			</td>
			</tr>
			 
			  
			  <tr> <td style="width: 208px">Employee Name</td>
			<td>  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td>Designation</td>
			<td><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Absconding Report Details</th>
          </tr>
         
			<tr>
			 <td style="width: 251px">Date from Which Employee is on unauthorised Absent</td>
			<td style="width: 437px">  <input maxlength="10" name="absent_date" id="absent_date" size="10"   onkeypress="return calins(event,this);"  onblur="if(checkcurdt(this)==true) return checkdt(this);"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.absent_date);" alt="Show Calendar"/> </td>
			</tr>
			 <tr>
			 <td style="width: 251px">Last Working Office </td>
			<td style="width: 437px">  <input maxlength="10" name="last_office" id="last_office" size="10" onblur='getoffice()' onkeypress="return numbersonly1(event,this)" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();"> <input name="officename" id=officename" disabled=disabled size=30>  </td> 
			</tr>
			
			  <tr> <td>Reporting Authority Name</td>
			      <td> 
			    <input maxlength="21" name="auth_name" id="auth_name" size="15" > 
			       </td> 
			 </tr>

			  <tr>
			 <td>Reporting Authority Designation</td>
			<td>  
			 <input maxlength="21" name="auth_desig" id="auth_desig" size="15" > 
			 </td>
			</tr> 
			 <tr> 
			 <td>Reporting Date</td>
			<td><input maxlength="10" name="rep_date" id="rep_date" size="10" style="width: 129px"  onkeypress="return calins(event,this);"  onblur="if(checkcurdt(this)==true)return checkdt(this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_absconding.rep_date);" alt="Show Calendar" /> </td>
			</tr> 
		
			  <tr> <td>Remarks</td>
			<td> <textarea rows=3 cols=50 name="remarks" id="remarks" onkeypress="return noEnter(event)" ></textarea></td>
			</tr>
			  
			
		
			  <tr> 
            <td class="table" colspan="4" align="center" >  
      <input type="button" name="Submit"  id="Submit" value="Submit" onclick="callServer('Add')">
      
            	 <input type="button" name="Cancel" id="Cancel" value="Cancel" onclick="self.close()">
            	
				
            </td>
          </tr>        
          
          
  </table>
  </form>
  
  <br>

</body>
</html>