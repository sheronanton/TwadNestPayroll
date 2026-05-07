<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<%@ page import ="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Pay Revision Updation</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>

<link rel="stylesheet" href="../../../../jquerycalendar/jquery-ui.css">
	<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.core.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.widget.js"></script>
	<script src="../../../../jquerycalendar/jquery.ui.datepicker.js"></script>
	<link rel="stylesheet" href="../../../../jquerycalendar/demos.css">


   <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
  <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
   <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
 <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
 
<script type="text/javascript" src="../script/Hrm_pay_emp_revised_pay_JS.js"> </script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

</head>

<script>
	$(function() {
		$( "#new_effdate" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
		});
	});
	$(function() {
		$( "#new_payfix_date" ).datepicker({
			changeMonth: true,
			changeYear: true,
			showOn: "button",
			buttonImage: "../../../../images/calendr3.gif",
			buttonImageOnly: true
		});
	});
	
	
function Loadingevent()
{
  document.getElementById("payrow3").style.display='none';
  document.getElementById("payrow4").style.display='none';
  document.getElementById("payrowda").style.display='none';
  document.getElementById("payele3").style.display='none';
  document.getElementById("payele4").style.display='none';
  document.getElementById("payeleda").style.display='none';
  
}

	
	
	</script>
<script type="text/javascript">
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : evt.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		
          return false;
	}
}

 
 
</script>

<body onload="Loadingevent();">

 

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
	      LoadDriver driver=new LoadDriver();
	       connection= driver.getConnection();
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
 
 <form name="hrm_mst_emp_Pay_Details" id="hrm_mst_emp_Pay_Details"> 
  <table cellspacing="2" cellpadding="3" width="100%" align="center" border="1" style="border-collapse: collapse">
  <tr><th colspan="2" class="tdH" align="center">Employee Pay Revision Details </th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr >
            <td class="table">Office Id </td>
            <td >
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=offid%>" size="6"  readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" value="<%=offname%>"  readonly="readonly" style="width: 336px"/>
           
             </td>
          </tr>
          
          
          

          
          
          
          
          
          
          
          
    <tr> <th class="tdH" colspan="2" align="left">Employee Details</th></tr>
          <tr>
            <td class="table">Employee Id </td>
            <td><input type="text" name="txtEmployeeid" id="txtEmployeeid" maxlength="5" size="5" onblur="metnew();" onkeypress="return numbersonly1(event,this);"/>                  
            <img id="offimg"  src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">        
          </tr>
          <tr>
            <td class="table">Employee Name </td>
            <td><input type="text" id="emp_name" name="emp_name" readonly="readonly"/>
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td> <input type="text" id="desg_name" name="desg_name" readonly="readonly" size="40"/>
          </tr>
                  
          
         </table>
         
              <div id="tabs" width="50%" >
    <ul>
        <li><a href="#fragment-1"><span><strong>New Pay Revised Details </strong></span></a></li>
        <li><a href="#fragment-2"><span><strong>Existing Pay Details</strong></span></a></li>
        
    </ul>
    
    	<div id="fragment-1">
   
		   <table cellspacing="3" cellpadding="2" border="2" width="100%" align="center" style="border-collapse: collapse">
   
   
          <tr>
			 <td  class="table"> Pay Fixation Id.</td>
			<td style="width: 437px">  <b>(System Generated)</b> </td>
			</tr>
			<tr>
			 <td style="width: 251px" class="table">Pay Fixation Order Reference No.</td>
			<td style="width: 437px">  <input maxlength="21" name="new_payfix" id="new_payfix" size="21" value=""> </td>
			</tr>
			 <tr>
			 <td style="width: 251px" class="table">Pay Fixation Order Reference Date.</td>
			<td style="width: 437px">  <input maxlength="10" name="new_payfix_date" id="new_payfix_date" size="10" value="" onkeypress="return calins(event,this);"><b>(dd/mm/yyyy)</b>  </td> 
			</tr>
			
			  <tr> <td class="table">Pay Commission</td>
			      <td> 
			     
			      <input type="radio" name="new_comm" id="new_comm" value="After" onclick="new_change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="new_comm"  id="new_comm"  value="Before" onclick="new_change1()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td class="table">Pay Band</td>
			<td>  
			<select name="new_payband" id="new_payband"  onchange="Loadgpay();">
			<option value="0" selected="true" >--Select Pay Band--</option>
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
			 <td class="table">Grade Pay</td>
			<td> <select name="new_gpay"  id="new_gpay">
			<option value="0" selected="true" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
			</tr> 
		
			  <tr> <td class="table">Effective From</td>
			<td> <input  name="new_effdate" id="new_effdate" size="10" style="width: 129px" onkeypress="return calins(event,this);" ><b>(dd/mm/yyyy)</b></td>
			</tr>
			  
			 <tr> 
			    <td style="width: 112px" class="table">Pay Fixation Purpose</td>
				<td>  <select name="new_pay_fix_purpose" id="new_pay_fix_purpose">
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
				
				</select> </td>
				</tr>
		
   </table>
		<table id="payfix_tab" cellspacing="3" cellpadding="2"  width="90%" border="2" align="center" style="border-collapse: collapse">
		   <tr>
          <th  class="tdH"> Sl.No</th>
           <th  class="tdH" style="width: 176px"> Pay Element</th>
            <th  class="tdH"> Pay Element value</th>
          </tr>
           <%
			 try{
			
			  rset1=Pstatement.executeQuery();
			  while(rset1.next())
			  {
			  count++;
			  %>
			   <tr id="payrow<%=count%>">
          		<td align="center" class="table"> <%=count%></td>
           <td align="left"> 
           <% 
			out.println(rset1.getString("PAY_ELEMENT_NAME"));
			out.println("<input type=\"hidden\" value=\""+rset1.getString("PAY_ELEMENT_ID")+"\" name=\"payelement"+count+"\" id=\"payelement"+count+"\">");
			%>
		  </td>
		   <td align="center"> <input type="text" maxlength="50" name="<%="pay_ele_val"+count%>" value="" id="<%="pay_ele_val"+count%>" onkeypress="return numbersonly1(event,this);"  ></input> &nbsp;&nbsp; </td>
		   
           
          </tr>
			<% 
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			   
			
			   
			   
			
          
          
  </table>

<table cellspacing="3" cellpadding="2" border="2" width="100%" align="center" style="border-collapse: collapse">

   
			 <tr id="payrowda"> <td style="width: 400px" class="table">DA Amount</td>
			<td> <input  name="new_da" id="new_da" size="10" style="width: 129px" onkeypress="return calins(event,this);" > </td>
			</tr>
			  
		


  <tr>
			 <td style="width: 400px " class="table">Remarks</td>
			<td>
			<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea></td>
  
   </table>
   



		 </div>
 
    <div id="fragment-2">
   
		 		 <table cellspacing="3" cellpadding="3" width="100%" align="center" border="1" style="border-collapse: collapse">
  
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
			<td style="width: 437px">  <input maxlength="10" name="payfix_date" id="payfix_date" size="10" value="" readonly="readonly">  </td> 
			</tr>
			
			  <tr> <td>Pay Commission</td>
			      <td> 
			     
			      <input type="radio" name="comm" id="sixthcomm" value="After" onclick="change()" checked="checked" disabled="disabled"/> Sixth Pay Commission
			       <input type="radio" name="comm"  id="fifthcomm" value="Before" onclick="change1()" disabled="disabled"/> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<input type="text" name="payband" id="payband" readonly="readonly"/>
			 </td>
			</tr> 
			 <tr> 
			 <td>Grade Pay</td>
			<td> <input type="text" name="gpay" id="gpay"  readonly="readonly"/> </td>
			</tr> 
		
			  <tr> <td>Effective From</td>
			<td> <input maxlength="6" name="effdate" id="effdate" size="10" style="width: 129px" readonly="readonly"> </td>
			</tr>
			  
			 <tr> 
			    <td style="width: 112px">Pay Fixation Purpose</td>
				<td>  <select name="pay_fix_purpose" id="pay_fix_purpose" disabled="disabled">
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
		<table id="payfix_tab" cellspacing="3" cellpadding="2"  width="90%" border="2" align="center" style="border-collapse: collapse">
		   <tr>
          <th  class="tdH"> Sl.No</th>
           <th  class="tdH" style="width: 176px"> Pay Element</th>
            <th  class="tdH"> Pay Element value</th>
          </tr>
           <%
			 try{
			
			  rset1=Pstatement.executeQuery();
			    count=0;
			  while(rset1.next())
			  {
			  count++;
			  %>
			   <tr id="payele<%=count%>">
          		<td align="center"> <%=count%></td>
           <td align="left"> 
           <% 
			out.println(rset1.getString("PAY_ELEMENT_NAME"));
			out.println("<input type=\"hidden\" value=\""+rset1.getString("PAY_ELEMENT_ID")+"\" name=\"payelement"+count+"\" id=\"payelement"+count+"\">");
			%>
		  </td>
		   <td align="center"> <input type="text" maxlength="50" name="<%="pay_ele_val_old"+count%>" value="" id="<%="pay_ele_val_old"+count%>" onkeypress="return numbersonly1(event,this);" readonly="readonly" ></input> &nbsp;&nbsp; </td>
		   
           
          </tr>
			<% 
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			   
			   
			   
			   
			   
			
          
          
  </table>
<table cellspacing="3" cellpadding="2" border="2" width="100%" align="center" style="border-collapse: collapse">

   
			 <tr id="payeleda"> <td style="width: 400px">DA Amount</td>
			<td> <input  name="old_da" id="old_da" size="10" style="width: 129px" onkeypress="return calins(event,this);" > </td>
			</tr>
			  
		


   </table>
		 </div>
    
    
    
         
         </div>
         

       <table id="Existing" cellspacing="2" cellpadding="3" border="1"	width="100%" align="center" style="border-collapse: collapse">
	
 <tr class="tdH">
    <td colspan="2">
           <div align="center"><input type="button" name="CmdAdd"
			value="Save Data" id="CmdAdd" onclick="Add()" /> 
               

			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" />
			
			<input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
			
			</div>
		</td>
	</tr>
</table>
</form>
</body>
</html>