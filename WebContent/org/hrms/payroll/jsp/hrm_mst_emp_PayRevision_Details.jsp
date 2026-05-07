<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Payment Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_mst_emp_Pay_Details.js"></script>
      <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
  <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <script type="text/javascript" src="../script/com_payroll_script.js"></script>
   <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
</head>
<script type="text/javascript">
function Loadingevent()
{
  document.getElementById("payele3").style.display='none';
  document.getElementById("payele4").style.display='none';
  document.getElementById("payrow3").style.display='none';
  document.getElementById("payrow4").style.display='none';
  
}
</script>


<body onload="new_change();">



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
			emp_code=up.getEmployeeId();

	              statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt1=connection.prepareStatement("select * from HRM_PAY_FIX_TYPES_MST order by PAY_FIX_PURPOSE_DESC");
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
<form id="hrm_mst_emp_Pay_Details" name="hrm_mst_emp_Pay_Details" method="get">
 <table  border="1" width="90%" align="center" style="border-collapse: collapse"><tr><th colspan="2" class="tdH" align="center">Employee Pay Revision Details </th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td><input type="text" id="offid" name="offid" value="<%=offid%>"  readonly="readonly" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" readonly="readonly"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td>Employee Id</td>
			<td>  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met_new();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 
			  
			  <tr> <td style="width: 208px">Employee Name</td>
			<td>  
			<input maxlength="21" name="ename" id="ename" size="21" value="" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td>Designation</td>
			<td><input maxlength="21" name="edesg" id="edesg" size="21" value="" readonly="readonly"> </td>
			</tr> 
			<tr><td colspan="2">
			  <div id="tabs" align="center">
    <ul>
        <li><a href="#fragment-1"><span><strong>New Pay Revised Details </strong></span></a></li>
        <li><a href="#fragment-2"><span><strong>Existing Pay Details</strong></span></a></li>
        
    </ul>
    <div id="fragment-1">
   <table  border="1" width="100%" align="center" >
   
    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left" height="30"><font size="" color="#800080"> New Pay Fixation Details</font></th>
          </tr>
          <tr>
			 <td style="width: 251px">Pay Fixation Id.</td>
			<td style="width: 437px">  <input maxlength="6" name="new_payfix_id" id="new_payfix_id" value="" size="6" value="" disabled="disabled" >(System Generated) </td>
			</tr>
			<tr>
			 <td style="width: 251px">Pay Fixation Order Reference No.</td>
			<td style="width: 437px">  <input maxlength="21" name="new_payfix" id="new_payfix" size="21" value=""> </td>
			</tr>
			 <tr>
			 <td style="width: 251px">Pay Fixation Order Reference Date.</td>
			<td style="width: 437px">  <input maxlength="10" name="new_payfix_date" id="new_payfix_date" size="10" value="" onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.new_payfix_date);" alt="Show Calendar"/> (<font color="red">DD/MM/YYYY</font>)</td> 
			</tr>
			
			  <tr> <td>Pay Commission</td>
			      <td> 
			     
			      <input type="radio" name="new_comm" id="new_comm" value="After" onclick="new_change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="new_comm"  id="new_comm1" value="Before" onclick="new_change()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<select name="new_payband" id="new_payband"  onchange="getgradepay()">
			<option value="0"  >--Select Pay Band--</option>
			<%
			 try{
			  
			  rset=statement.executeQuery();
			  while(rset.next())
			  {
			out.println("<option value="+rset.getString("PAY_BAND_CODE")+">"+rset.getString("PAY_BAND_CODE")+":"+rset.getInt("START_BASIC")+"-"+rset.getInt("END_BASIC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			</select>
			 </td>
			</tr> 
			 <tr> 
			 <td>Grade Pay</td>
			<td> <select name="new_gpay"  id="new_gpay">
			<option value="0" selected="true" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
			</tr> 
		
			  <tr> <td>Effective From</td>
			<td> <input  name="new_effdate" id="new_effdate" size="10" style="width: 129px" onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)" > <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.new_effdate);" alt="Show Calendar"/>(<font color="red">DD/MM/YYYY</font>)</td>
			</tr>
			  
			 <tr> 
			    <td style="width: 112px">Pay Fixation Purpose</td>
				<td>  <select name="new_pay_fix" id="new_pay_fix">
				<option value="0" selected >--Select--</option>
				  <%
			 try{
			  rset2=Pstmt1.executeQuery();
			  while(rset2.next())
			  {
			out.println("<option value="+rset2.getString("PAY_FIX_PURPOSE_ID")+">"+rset2.getString("PAY_FIX_PURPOSE_DESC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			 e.printStackTrace();
			  }
			   %>
				
				</select> </td>
				</tr>
		
   </table>
   <table id="payfix_tab" cellspacing="3" cellpadding="2"  width="100%" border="2" align="center"  border="1">
		   <tr>
          <th  class="tdH"  width="10%"> Sl.No</th>
           <th  class="tdH" width="50%"> Pay Element</th>
            <th  class="tdH"  width="40%"> Pay Element value</th>
          </tr>
          	   <tr>
          <td  class="table" align="center">1</td>
           <td  class="table" style="width: 176px"> BASIC PAY (INCLUDING GRADE PAY)</td>
            <td  class="table"><input type="text" maxlength="50" name="basic_pay" value="" id="basic_pay" onkeypress="return numbersonly1(event,this);"/></td>
          </tr>
               	   <tr>
          <td  class="table" align="center">2</td>
           <td  class="table" style="width: 176px"> SPECIAL PAY </td>
            <td  class="table"><input type="text" maxlength="50" name="sp_pay" value="" id="sp_pay" onkeypress="return numbersonly1(event,this);"/></td>
          </tr>
          <tbody id="5pay">
                 
         <tr>           	   
          <td  class="table" align="center">3</td>
           <td  class="table" style="width: 176px">PERSONAL PAY </td>
            <td  class="table"><input type="text" maxlength="50" name="per_pay" value="" id="per_pay" onkeypress="return numbersonly1(event,this);"/></td>
          </tr>
             <tr>           	   
          <td  class="table" align="center">4</td>
           <td  class="table" style="width: 176px">PERSONAL PAY 5%  </td>
            <td  class="table"><input type="text" maxlength="50" name="per_pay_5" value="" id="per_pay_5" onkeypress="return numbersonly1(event,this);"/></td>
          </tr>
          </tbody>
        
			   
			    <tr  class="table" >
	<td align="left" colspan="2" width="45%"> Remarks</td> 
	<td align="left" colspan="" width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
			   
			   </table>
			   
			   </div>
    <div id="fragment-2">
    <table width="100%" align="center" border="1">
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left" height="30"> <font size="" color="#800080"> Existing Pay Fixation Details</font></th>
          </tr>
          <tr>
			 <td style="width: 251px">Pay Fixation Id.</td>
			<td style="width: 437px">  <input maxlength="6" name="payfix_id" id="payfix_id" value="" size="6" value="" readonly="readonly" > </td>
			</tr>
			<tr>
			 <td style="width: 251px">Pay Fixation Order Reference No.</td>
			<td style="width: 437px">  <input maxlength="21" name="payfix" id="payfix" size="21" value="" readonly="readonly"> </td>
			</tr>
			 <tr>
			 <td style="width: 251px">Pay Fixation Order Reference Date.</td>
			<td style="width: 437px">  <input maxlength="10" name="payfix_date" id="payfix_date" size="10" value="" readonly="readonly"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.payfix_date);" alt="Show Calendar"/> </td> 
			</tr>
			
			  <tr> <td>Pay Commission</td>
			      <td> 
			     
			      <input type="radio" name="comm" id="A" value="After" onclick="change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="comm"  id = "B" value="Before" onclick="change1()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<input type="text" name="payband" id="payband" readonly="readonly"  />
			
			
			
			 </td>
			</tr> 
			 <tr> 
			 <td>Grade Pay</td>
			<td> <input type="text" name="gpay"  id="gpay" readonly="readonly" />
			
	 </td>
			</tr> 
		
			  <tr> <td>Effective From</td>
			<td> <input maxlength="6" name="effdate" id="effdate" size="10" style="width: 129px" readonly="readonly"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.effdate);" alt="Show Calendar"/></td>
			</tr>
			  
			 <tr> 
			    <td style="width: 112px">Pay Fixation Purpose</td>
				<td>  <select name="pay_fix" id="pay_fix">
				<option value="0" selected="true" >--Select--</option>
				  <%
			 try{
			  rset2=Pstmt1.executeQuery();
			  while(rset2.next())
			  {
			out.println("<option value="+rset2.getString("PAY_FIX_PURPOSE_ID")+">"+rset2.getString("PAY_FIX_PURPOSE_DESC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			 e.printStackTrace();
			  }
			   %>
					<option value="O" >Others</option>
				</select> </td>
				</tr>
		</table>
		
		<table id="payfix_tab" cellspacing="3" cellpadding="2"  width="100%" border="2" align="center" border="1">
		   <tr>
          <th  class="tdH" width="10%"> Sl.No</th>
           <th  class="tdH" width="50%"> Pay Element</th>
            <th  class="tdH" width="40%"> Pay Element value</th>
          </tr>
           
			<tr><td>1</td><td>Basic Pay</td><td><input type="text" id="basic" readonly="readonly"></input></td></tr>   
			   <tr><td>2</td><td>Special Pay</td><td><input type="text" id="splpay" readonly="readonly"></input></td></tr>   
			
          
          
  </table>
    <table  cellspacing="3" cellpadding="2"  width="100%" border="2" align="center" border="1">
		    <tr>
          <th  class="tdH" width="10%"> Pay Fix Id</th>
           <th  class="tdH" width="20%"> Pay Band</th>
           <th  class="tdH" width="20%"> Grade Pay</th>
           <th  class="tdH" width="20%"> Basci Pay</th>
           <th  class="tdH" width="20%"> Special Pay</th>
            <th  class="tdH" width="25%"> Pay Fixation Purpose</th>
            <th  class="tdH" width="55%">Effective From</th>
          </tr>
		  <tbody id="value">
		
           </tbody>
          
          
  </table>
</div>
		  </div></td></tr>
			   
			  <tr> 
            <td class="table" colspan="4" align="center" >  
      <input type="button" name="Submit"  id="Submit" value="Submit" onclick="insert_cmd();">
      <input type="hidden" name="Validate"  id="Validate" value="Validate" disabled="disabled" onclick="return call_val_server(<%=count%>);">
            	 <input type="button" name="Cancel" id="Cancel" value="Exit" onclick="self.close()">
            	 <input type="button" name="Print" id="Print" value="Print" onclick="Report()">
            	 <select name="output" id="output">
            	 <option value="pdf">PDF</option>
				<option value="excel">Excle</option>
				<option value="html">Html</option>
				</select>
            </td>
          </tr>        
          
          
  </table>
  </form>
  <script type="text/javascript">
  setcounter(<%=count%>);
  </script>
  <br>

</body>
</html>