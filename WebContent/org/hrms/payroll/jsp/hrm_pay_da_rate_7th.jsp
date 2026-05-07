<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html> 
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <script type="text/javascript" src="../script/hrm_pay_da_rate_7th.js"></script>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
     <script type="text/javascript"  src="../script/CalendarControl_deput.js"></script>
   <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
   <script type="text/javascript" src="../script/com_payroll_script.js"></script>
    
    <title>DA Rate uodation 7th </title>
    <script>
    
    
   function Report(){
	//alert("Draft");

    var yer=document.hrm_pay_da_rate_7th.output.value;
    //alert(yer);
	document.hrm_pay_da_rate_7th.action="../../../../hrm_pay_da_rate_7th?output="+yer;
    document.hrm_pay_da_rate_7th.method="POST";
    document.hrm_pay_da_rate_7th.submit();

}
    
    </script>
  </head>
  <body  onload= "callServer('Get','null')">
  <%
   Connection connection=null;
  Connection con=null;
    PreparedStatement statement=null;
    PreparedStatement ps=null;
    Statement stmt=null;
    ResultSet  rs1=null;
     ResultSet rset=null;
     ResultSet rset1=null;
      ResultSet results=null;
     int auto_no=0;
	 
	        try
	                  {
	        	 LoadDriver driver = new LoadDriver();
	     		con=driver.getConnection();
	              try
	              {
	                statement=con.prepareStatement("select OTHER_DEPT_ID from HRM_MST_OTHER_DEPTS");
	                //connection.clearWarnings();
	                System.out.println("done");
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



  %>
  <form name="hrm_pay_da_rate_7th" id="hrm_pay_da_rate_7th">
     <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
       <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>DA Rate Updation - 7th </strong>
              </div>
            </td>
          </tr>
        <tr>
          <td class="table">DA Rate Sl.No</td>
          <td class="table">
            <input type="text" name="da_slno1" maxlength="3" 
                   id="da_slno1"  size="4"  value="" disabled="disabled"/> System Generated
                    <input type="hidden" name="da_slno" maxlength="3" 
                   id="da_slno" value="<%=auto_no%>"  size="4" /> 
                   
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding No</td>
          <td class="table">
            <input type="text" name="board_pro" size="50" maxlength="50"
                   id="board_pro" onblur="return spl_char(this);"/>
          </td>
        </tr>
        <tr>
          <td class="table">Board Proceeding Date</td>
          <td class="table">
           <input type="text" name="board_pro_date" id="board_pro_date" maxlength="10" size="11" onkeypress="return dateseparator(event,this);"
			onblur="check_dateformat(this)" />
			<img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_pay_da_rate_7th.board_pro_date,0,0);" alt="Show Calendar"/ >
          </td>
        </tr>
         <tr>
          <td class="table">DA Rate</td>
          <td class="table">
            <input type="text" name="da_rate" size="3" maxlength="2"
                   id="da_rate"  onkeypress="return numbersonly1(event,this);"/>    %
          </td>
        </tr>
        
        
         <tr>
          <td class="table">Date Effective From</td>
          <td class="table">
           <input type="text" name="date_from" id="date_from" maxlength="10" size="11" onkeypress="return dateseparator(event,this);"
			onblur="check_dateformat(this)"/>
			<img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_pay_da_rate_7th.date_from,0,0);" alt="Show Calendar"/ >
          </td>
        </tr>
        
        
        
         <tr>
          <td class="table">Date Effective To</td>
          <td class="table">
            <input type="text" name="date_to" id="date_to" maxlength="10" size="11" onkeypress="return dateseparator(event,this);"
			onblur="check_dateformat(this)"/>
			<img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.hrm_pay_da_rate_7th.date_to,0,0);" alt="Show Calendar"/ >
          </td>
        </tr>
       
         <tr>
          <td class="table">DA Arrear Bill Effect</td>
          <td class="table">
            <input type="radio" name="arrEffect" id="arrEffectYes" checked="checked" />  Yes
            <input type="radio" name="arrEffect" id="arrEffectNo" />  No 
          </td>
        </tr>
        
        
         <tr>
          <td class="table">Salary Supplement Bill Effect</td>
          <td class="table">
            <input type="radio" name="supEffect" id="supEffectYes"  />  Yes
            <input type="radio" name="supEffect" id="supEffectNo" checked="checked" />  No 
          </td>
        </tr>
        
        
        
         <tr style=" background-color: rgb(181,195,246);" >
      <td colspan="2">
          <div align="center">
      <input type="button" name="Add" value="Add " id="Add"  onclick="callServer('Add','null')" />
      <input type="button" name="Update" value="Update " id="Update"   onclick="callServer('Update','null')" disabled/>
      <input type="button" name="Delete" value="Delete " id="Delete"   onclick="callServer('Delete','null')"  disabled />
      <input type="button" name="Validate" value="Validate " id="Validate"   onclick="callServer('Validate','null')" disabled />
        <input type="button" name="clear" value="Clear" id="clear" onclick="clearAll()" />
         <input type="button" name="CmdExit"
			value="Exit" id="CmdExit" onclick="self.close()"/>
			
      </div>
      </td>
      </tr>
        
        
       <!--  <tr>
          <td colspan="2" class="table">
            <input type="button" name="Add" value="ADD" id="Add" onclick="callServer('Add','null')" style="width: 82px"/>
            <input type="button" name="Update" value="UPDATE"
                   id="Update" onclick="callServer('Update','null')" disabled/>
            <input type="button" name="Delete" value="DELETE"
                   id="Delete" onclick="callServer('Delete','null')" disabled/>
             <input type="button" name="Validate" value="VALIDATE"
                   id="Validate" onclick="callServer('Validate','null')" disabled style="width: 84px"/>
      
            <input type="button" name="clear" value="CLEAR"
                   id="clear" onclick="clearAll()" style="width: 99px"/>
          </td>
        </tr> -->
      </table>
      
      
      <table cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
          <td class="tdH">Existing Details</td>
           <td class="tdH" style="width: 266px">
           Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>
      
      
     <!--  <table cellspacing="3" cellpadding="2" border="1" width="75%"
             align="center" >
        <tr>
          <td class="table">Existing Details</td>
        
         <td class="table" style="width: 193px">
            Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          </tr>
      </table> -->
      <table id="Existing" cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>DA Rate<br>Sl.No</th>
          <th>
            B.P <br>No</th>
          <th>B.P <br>Date
            </th>
               
          <th>DA Rate</th>    
           <th>Date From</th>    
            <th>Date To</th>    
          </tr>
          <tbody id="tblList" class="table">
     
            </tbody>
          
          
      </table>
      <table id="Exit" cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse">
        <tr>
          
          <td class="tdH">
          <div align="center">
            <select name="output" id="output">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            
                              <option value="HTML">HTML</option>
                           </select>                      
		<input type="button" name="Print" value="PRINT" id="Print" onclick="Report()"/>
          <input type="button" name="Exit" value="EXIT"
                   id="Exit" onclick="self.close()" align="middle"/>
          </div>                   
          </td>
          </tr>
      </table>
     
    </form></body>
</html>
