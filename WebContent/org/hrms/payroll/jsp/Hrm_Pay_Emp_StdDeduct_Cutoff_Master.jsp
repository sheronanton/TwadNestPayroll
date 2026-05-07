<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Employee Standard Deduction Cutoff</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
<script type="text/javascript" src="../script/Hrm_Pay_Emp_StdDeduct_Cutoff_Master.js">  </script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
</head>

<body onload="call('get')">
 <form name="Hrm_Pay_Emp_StdDeduct_CutoffMaster" id="Hrm_Pay_Emp_StdDeduct_CutoffMaster">
 <%
 ArrayList std_deductions_list=new ArrayList();
 std_deductions_list=types_obj.getStdDeductions();
 %>
 <%
 int  oid=0;
 String oname="";
 %>
 <%
 
	    Connection con=null;
	    PreparedStatement ps=null;
	    ResultSet results=null;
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
	  HttpSession session1=request.getSession(false);
	  UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	  
 try
 {
        
         ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
         ps.setInt(1,empid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oid=results.getInt("OFFICE_ID");
              }
         results.close();
         ps.close();
         ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oname=results.getString("OFFICE_NAME");
              }  
     }
     catch(SQLException e)
 {
     System.out.println(e);
 }
 %>
  <table cellspacing="3" cellpadding="2" border="1" width="80%" align="center">
  <tr><th colspan="2" class="tdH">Employee Standard Deductions</th></tr>
  <tr><th class="tdH" colspan="2">Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id </td>
            <td><input type="text" class="disab" readonly="readonly" id="office_id" value="<%=oid%>" size="6"/> 
          </tr>
         
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" class="disab" readonly="readonly" id="office_name" value="<%=oname%>" size="60"/> 
          </tr>
          
  <tr> <th class="tdH" colspan="2">Employee Details</th></tr>
          <tr>
            <td class="table">Employee Id </td>
            <td><input type="text" id="emp_id" size="6" 
                             onkeypress="return numbersonly1(event,this);" onblur="met();"/> 
            <img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();">
          </tr>
         
          <tr>
            <td class="table">Employee Name </td>
            <td><input type="text" class="disab" readonly="readonly" id="emp_name" size="15"/> 
          </tr>
          <tr>
            <td class="table">Designation</td>
            <td><input type="text" class="disab" readonly="readonly" id="designation" size="20"/> 
          </tr>
 <tr> <th class="tdH" colspan="2">Cut off Details for Standard Deductions </th></tr>
          <tr>
           	<td  class="table">
              <div align="left">Cut off Date</div>
            </td>
            <td colspan="2">
              <div align="left">
                <input type="text" class="cal" name="date" id="date" onblur="dateset()" disabled="disabled" onkeypress="return calins(event,this);"/>
                <img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.getElementById('date'));"  alt="Show Calendar"></img>
              </div>
            </td>
          </tr>     
          <tr>
           <td class="table">Standard Deduction</td>
            <td><select name="std_deduction" id="std_deduction" onchange="call('check')">
                  <option value="0">--Select Standard Deduction--</option>
                 <%
                 for(int j=0;j<std_deductions_list.size();j+=2)
              { %>
                  <option value="<%=(String)std_deductions_list.get(j)%>">
                    <%=(String)std_deductions_list.get(j+1)%>
                  </option>
              <%  
              }
              %>
                </select>    </td>
                 
          </tr>  
          <tbody id="checkblock" style="display:block" > 
          <tr>  
          
          	<td class="table">Deduction Amount</td>
            <td><input type="text" id="ded_amt" size="7"/></td>
          </tr> 
          <tr>   
          	<td class="table">Total Installments</td>
            <td><input type="text" id="tot_inst" size="7"/></td>
          </tr>  
          <tr>   
          	<td class="table">Last Recovered Installment No</td>
            <td><input type="text" id=last_recovered_inst_no size="7"/></td>
          </tr>  
          <tr>   
          	<td class="table">Last Recovered Installment Year</td>
            <td><input type="text" id="last_recovered_year" size="7"/></td>
          </tr>  
           <tr>   
          	 <td class="table">Last Recovered Installment Month</td>
          	 <td>
          	 <select name="last_recovered_month" id="last_recovered_month" >
          	 <option value="0">Select Month</option>
          	 <%
                String[] shortMonths = new DateFormatSymbols().getShortMonths();
                for(int i1=0;i1<12;i1++){
             %>
             <option value="<%=i1+1 %>"><%=shortMonths[i1] %></option>
             <%
             }%>
             </select>
             </td>
          </tr> 
          </tbody>         
  		 <tr>
   			<td class="table">Remarks</td> 
   			<td class="table">
   			<textarea rows="2" cols="25" id="remarks" name="remarks"></textarea>
   			</td>
   		</tr>
   <tr> 
            <td  class="table" colspan="2" align="center">
            	<input type="button" name="add" id="add" value="Add"  onclick="call('Add')"/>
            	<input type="button" name="update" id="update" value="Update"  onclick="call('Update')" disabled/>
            	<input type="button" name="delete" id="delete" value="Delete"  onclick="call('Delete')" disabled/>
            	<input type="button" name="validate" id="validate" value="Validate"  onclick="call('Validate')" disabled/>
            	<input type="button" name="clear" id="clear" value="Clear"  onclick="clearAll()"/>
            </td>
   </tr> 
          
   </table>
  <br></br>
 <table  cellspacing="2" cellpadding="3" border="1" width="80%"  align="center">
	 <tr class="tdH">
	 	<th>Select</th>
	 	<th>Employee Name</th>
	 	<th>Account Unit Name</th>
	 	<th>Standard Deduction</th>
	 	<th>Cutoff Date</th>
	 	<th>Deduction Amount</th>
	 	<th>Total Installments</th>
	 	<th>Installment No</th>
	   	<th>Year</th>
	 	<th>Month</th>
		<th>Remarks</th>
	 </tr>
	  <tbody id="tlist" class="table"></tbody>
</table>
<table cellspacing="2" cellpadding="3" border="1" width="70%"  align="center">
 <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="TXT">TEXT</option>
                         
                    
         </select>
          <input type="button" name="print" id="print" value="REPORT" onclick="return call('print')"/>
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
          </table>
</form>
</body>
</html>