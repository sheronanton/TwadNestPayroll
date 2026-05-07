<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Recasting of EL</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../script/hrm_leave_El_RecastingEdit.js"></script>
 </head>
<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  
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
	                           
	                      //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    
    
    
     %>
<form id="el_leave" name="el_leave" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" style="width: 979px; ">
 <tr><th colspan="2" class="tdH" align="center">Recasting of EL</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text"  id="offid" name="offid" value="<%=offid%>" class="disab"  readonly="readonly" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" class="disab" readonly="readonly"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px"  onkeypress="return numbersonly1(event,this)" onblur="met();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" class="disab" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value=""  class="disab" readonly="readonly"> </td>
			</tr> 
			    
			    
			    <tr>
			    <td class="table">Date of Entry into Service</td>
			    <td class="table"><input maxlength="10" name="entry" id="entry" size="10" value="" disabled="disabled"/></td>
			    </tr>
			    <tr>
			    <td class="table">Probation Clearence Date</td>
			    <td class="table">
			    
			    <input maxlength="10" name="prob" id="prob" size="10" value="" disabled="disabled"/><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.el_leave.prob);" alt="Show Calendar"/>
			    </td>
			    
			    </tr>
			    <tr >
			    <td  align="center" class="table" colspan="2">

		<table border="1" id="recast" style="width: 684px;">
			<tr>
				<th align="left" style="background-color: rgb(181, 195, 246); width: 41px">
				Sl.no</th>

				<th align="left"
					style="background-color: rgb(181, 195, 246); width: 250px">
				Service Entered Year</th>
				<th align="left"
					style="background-color: rgb(181, 195, 246); width: 309px">EL
				to be Credited on Recasting</th>
		 	</tr>
			<tr>
			<td class="table" colspan="2" align="right">Total EL to recredited</td>
			<td><input maxlength="2" name="total" id="total"  disabled="disabled"/> </td>
			</tr>
			
		</table>
		</td>
			    </tr>
			    <tr> 
			    <td class="table">Recasting Sanction No.</td>
			    <td class="table"> <input maxlength="21" name="sanno" id="sanno" size="21" value="" ></td>
			    
			    </tr>
			    
			    
			    
			    <tr> 
			    <td class="table">Recasting Sanction Date.</td>
			    <td class="table"> <input maxlength="10" name="sandt" id="sandt" size="10" value="" disabled="disabled"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.el_leave.sandt);" alt="Show Calendar"></td>
			    
			    </tr>
			    <tr>
			    <td align="left" colspan="2" style="background-color: rgb(181, 195, 246); width: 250px">
				Recasting Approving Authority</td>
				</tr>
				<tr>
				<td class="table"> Name</td>
				<td class="table"><input maxlength="21" name="authnm" id="authnm" size="21" value=""/> </td>
				</tr>
				<tr>
				<td class="table"> Designation</td>
				<td class="table"> <input maxlength="21" name="authdsg" id="authdsg" size="21" value=""/></td>
				</tr>
			    <tr>
<td colspan="2" align="center" style="width: 1076px; ">  <input type="hidden" name="CmdValidate" value="Validate" id="CmdValidate" onclick="callServer('Validate','null')" style="width: 85px"><input type="button" name="CmdUpdate" value="Update" id="CmdUpdate" onclick="callServer('Update','null')" style="width: 85px"><input type="button" name="CmdDelete" value="Delete" id="CmdDelete" onclick="callServer('Delete','null')" style="width: 85px"> <input type="button" name="DCmdClear" value="Clear All" id="DCmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="Close" id="exit" onclick="self.close()"></td>
	</tr>
          
</table>
  </form>
  
  <br>

</body>
</html>