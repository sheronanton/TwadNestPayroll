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
 <table cellspacing="3" cellpadding="2" border="2" width="70%" align="center" style="border-collapse: collapse"><tr><th colspan="2" class="tdH">Employee Payfix Master Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
			<td>  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 
			  
			  <tr> <td style="width: 208px">Employee Name</td>
			<td>  
			<input maxlength="21" name="ename" id="ename" size="21" value="" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td>Designation</td>
			<td><input maxlength="21" name="edesg" id="edesg" size="21" value="" readonly="readonly"> </td>
			</tr> 
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> <font size="" color="#800080"> Existing Pay Fixation Details</font></th>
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
			     
			      <input type="radio" name="comm"  value="After" onclick="change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="comm"  value="Before" onclick="change1()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<select name="payband" id="payband"  onchange="load('grade')" >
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
			 <td>Grade Pay</td>
			<td> <select name="gpay"  id="gpay" >
			<option value="0" selected="true" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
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
		<table id="payfix_tab" cellspacing="3" cellpadding="2"  width="70%" border="2" align="center" style="border-collapse: collapse">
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
			   <tr id="payele<%=count%>">
          		<td align="center"> <%=count%></td>
           <td align="left"> 
           <% 
			out.println(rset1.getString("PAY_ELEMENT_NAME"));
			out.println("<input type=\"hidden\" value=\""+rset1.getString("PAY_ELEMENT_ID")+"\" name=\"payelement"+count+"\" id=\"payelement"+count+"\">");
			%>
		  </td>
		   <td align="center"> <input type="text" maxlength="50" name="<%="pay_ele_val"+count%>" value="" id="<%="pay_ele_val"+count%>" onkeypress="return numbersonly1(event,this);" readonly="readonly" ></input> &nbsp;&nbsp; </td>
		   
           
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
   <table cellspacing="3" cellpadding="2" border="2" width="70%" align="center" style="border-collapse: collapse">
   
    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"><font size="" color="#800080"> New Pay Fixation Details</font></th>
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
			<td style="width: 437px">  <input maxlength="10" name="new_payfix_date" id="new_payfix_date" size="10" value="" onkeypress="return calins(event,this);"> <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.new_payfix_date);" alt="Show Calendar"/> </td> 
			</tr>
			
			  <tr> <td>Pay Commission</td>
			      <td> 
			     
			      <input type="radio" name="new_comm" id="new_comm" value="After" onclick="new_change()" checked="checked"/> Sixth Pay Commission
			       <input type="radio" name="new_comm"  id="new_comm" value="Before" onclick="new_change1()" /> Fifth Pay Commission 
			       </td> 
			 </tr>
			 
			  <tr>
			 <td>Pay Band</td>
			<td>  
			<select name="new_payband" id="new_payband"  onchange="newload('grade')">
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
			 <td>Grade Pay</td>
			<td> <select name="new_gpay"  id="new_gpay">
			<option value="0" selected="true" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
			</tr> 
		
			  <tr> <td>Effective From</td>
			<td> <input  name="new_effdate" id="new_effdate" size="10" style="width: 129px" onkeypress="return calins(event,this);" > <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_mst_emp_Pay_Details.new_effdate);" alt="Show Calendar"/></td>
			</tr>
			  
			 <tr> 
			    <td style="width: 112px">Pay Fixation Purpose</td>
				<td>  <select name="new_pay_fix" id="new_pay_fix">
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
   <table id="payfix_tab" cellspacing="3" cellpadding="2"  width="70%" border="2" align="center" style="border-collapse: collapse">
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
			   <tr id="payrow<%=count%>">
          		<td align="center"> <%=count%></td>
           <td align="left"> 
           <% 
			out.println(rset1.getString("PAY_ELEMENT_NAME"));
			out.println("<input type=\"hidden\" value=\""+rset1.getString("PAY_ELEMENT_ID")+"\" name=\"payelemen"+count+"\" id=\"payelemen"+count+"\">");
			%>
		  </td>
		   <td align="center"> <input type="text" maxlength="50" name="<%="pay_val"+count%>" value="" id="<%="pay_val"+count%>" onkeypress="return numbersonly1(event,this);" ></input> &nbsp;&nbsp; </td>
		   
           
          </tr>
			<% 
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			   
			    <tr  class="table" >
	<td align="left" colspan="2" width="45%"> Remarks</td> 
	<td align="left" colspan="" width="45%">
		<textarea  name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              ></textarea>  
                         
	</td>
</tr>  
			   
			   
			   
			  <tr> 
            <td class="table" colspan="4" align="center" >  
      <input type="button" name="Submit"  id="Submit" value="Submit" onclick="return call_insert_server_new(<%=count%>);">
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