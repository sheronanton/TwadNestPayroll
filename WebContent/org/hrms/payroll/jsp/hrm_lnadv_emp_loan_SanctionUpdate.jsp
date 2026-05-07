<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Loan Sanction Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_lnadv_emp_loan_san.js"></script>
   <script type="text/javascript" src="../script/user_date_checker.js"></script>
</head>
<script type="text/javascript">

</script>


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
	                statement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           
	         
 try
	              {
	                statement1=connection.prepareStatement("select LOAN_REASON_CODE,LOAN_REASON_DESC from HRM_LNADV_LOAN_REASON_MST");
	                //connection.clearWarnings();
	         
	                
	                System.out.println("done");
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
    
    
    
     %>
<form id="loan_appl" name="loan_appl" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH" align="center">Loan Sanction Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text" id="offid" name="offid" value="<%=offid%>"  disabled="disabled" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Loan Application Details</th>
          </tr>
          <tr>
			<td  class="table" style="width: 251px">Loan Application Id</td>
			<td  class="table" style="width: 437px">  
			
			<select name="ladyr" id="ladyr" class="disab" disabled="disabled">
			<option value="0">---Year---</option>
			</select>
			   <select name="laid" id="laid" onchange="callServer('Get','null');">
			<option value="0">---Select---</option>
			
			</select></td> 
			
			</tr>
          <tr>
			 <td style="width: 251px">Date of Application</td>
			<td  class="table" style="width: 437px">  <input maxlength="10"  name="appldate" id="appldate" size="10" value="" disabled="disabled"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.loan_appl.appldate);" alt="Show Calendar"> </td>
			</tr>
			
			
			<tr>
			 <td class="table" style="width: 251px">Loan Applied for</td>
			<td  class="table" style="width: 437px">  
			<select name="loan_apl" id="loan_apl" disabled="disabled">
			<option value="0">-----Select-----</option>
			 <%
			rset=statement.executeQuery();
			String data="";
			while(rset.next())
			{
			data=rset.getString(1);
			String data1=rset.getString(2);
			
			// out.println("<option>"+data+" </option>");
	out.println("<option value="+data+">"+data1+" </option>");
			
			}
			
		  %>
		  
			</select> </td>
			</tr>
			 <tr>
			 <td class="table" style="width: 251px">Amount of loan</td>
			<td class="table" style="width: 437px">    <input maxlength="7" name="loan_amt" id="loan_amt" size="13" disabled="disabled" value=""></td> 
			</tr>
			
			  <tr> <td class="table">Reason for Availing Loan</td>
			      <td class="table">  
			      <select name="c" id="loan_reason" disabled="disabled">
			<option value="0">-----Select-----</option>
			
			 <%
			rset=statement1.executeQuery();
			
			while(rset.next())
			{
			String data1="";
			data1=rset.getString(2);
			
	out.println("<option value="+rset.getString(1)+">"+data1+" </option>");
			
			}
			
		  %>
		  
			</select></td> 
			 </tr>
			 
			  <tr>
			 <td class="table">Remarks</td>
			<td class="table"><textarea name="Remarks" id ="Remarks" rows="5" style="height: 80px; width: 224px"></textarea>  
			
			 </td>
			</tr> 
			 <tr class="tdH">
			  <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Sanction  Details</th>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Pre Officer Name</td>
			<td class="table">  
			<input maxlength="40" name="poff" id="poff" size="40" value="" > </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Pre Officer Suffix</td>
			<td class="table">  
			<input maxlength="15" name="poffsuf" id="poffsuf" size="15" value="" > </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Pre Officer Designation</td>
			<td class="table">  
			<input maxlength="50" name="poffdsg" id="poffdsg" size="40" value="" > 
			</td>
			</tr>
			 <tr> 
			 <td style="width: 208px" class="table">Sanction Proceeding No.</td>
			<td class="table">  
			<input maxlength="40" name="spn" id="spn" size="40" value="" > </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Sanction Proceeding Date.</td>
			<td class="table">  
			<input maxlength="10" name="sandate" id="sandate" size="10" value="" onblur="return ValidateForm('sandate')"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.loan_appl.sandate);" alt="Show Calendar"> </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Proceed Subject</td>
			<td class="table">  
			<textarea  id="prd_sub" name="prd_sub" rows="5" cols=50" style="width: 548px"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Proceed Reference</td>
			<td class="table">  
			<textarea  id="prd_ref" name="prd_ref" rows="5" cols=50" style="width: 548px"></textarea>
			</td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Proceed Reference Addtional</td>
			<td class="table">  
			<textarea  id="prd_ref1" name="prd_ref1" rows="5" cols=50" style="width: 548px"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Proceed Reference Addtional</td>
			<td class="table">  
			<textarea  id="prd_ref2" name="prd_ref2" rows="5" cols=50" style="width: 548px"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Copy TO</td>
			<td class="table">  
			<textarea  id="cpy2" name="cpy2" rows="5" cols=50" style="width: 548px"></textarea>
			</td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Amount Sanction</td>
			<td class="table">
			<img src="../../../../images/rupeessymbol.png" alt="Rs."/>  
			<input maxlength="7" name="samt" id="samt" size="15" value="" onkeypress="return numbersonly1(event,this)" > </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Sanction Authority Name</td>
			<td class="table">  
			<input maxlength="50" name="saname" id="saname" id="spn" size="40" value=""> </td>
			</tr>
			<tr> 
			 <td style="width: 259px" class="table">Sanction Authority  Designation</td>
			<td class="table" style="width: 414px">  
			<input maxlength="50" name="sadesg" id="sadesg" size="40" value=""> </td>
			</tr>
		<tr> 
			 <td style="width: 208px" class="table">Event Date.</td>
			<td class="table">  
			<input maxlength="10" name="evtdate" id="evtdate" size="10" value="" onblur="return ValidateForm('evtdate')"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.loan_appl.evtdate);" alt="Show Calendar"> </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Head of Account.</td>
			<td class="table">  
			<input maxlength="6" name="hoacc" id="hoacc" size="15" value=""> </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Draw Officer Designation</td>
			<td class="table">  
			<input maxlength="50" name="drwoffdsg" id="drwoffdsg" size="40" value="" > 
			</td>
			</tr>
			 <tr> 
			 <td style="width: 208px" class="table">Draw Office Id</td>
			<td class="table">  
			<input maxlength="4" name="dofid" id="dofid" size="4" value="" style="width: 108px"> </td>
			</tr>
 
	<tr>
	<td align="center" colspan="2"> <input type="hidden" name="CmdAdd" value="Submit" id="CmdAdd" onclick="callServer('Add','null')"  style="width: 85px">
	<input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update','null')" disabled="" style="width: 85px"/> <input type="button" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete','null')" disabled=""/>
	<input type="hidden" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" disabled="" style="width: 97px"/> 			
	</td>
	

</tr>
<tr>
<td colspan="2" align="center">  <input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></td>
	</tr>
		</table>
  </form>
  
  <br>

</body>
</html>
