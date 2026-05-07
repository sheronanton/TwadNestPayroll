<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Validate Loan Bulk Sanction Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../script/hrm_lnadv_emp_loan_bulksanctionUpdate.js"></script>
   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script  src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/comJS.js"></script>
  <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
   <style type="text/css">
            
            .arial {
       font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
         background-color: rgb(181,195,246);
           
    }
</style >
<style type="text/css">
                body{
                        margin: 0;
                        padding: 0;
                }
            .arial {
       font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
         background-color: rgb(181,195,246);  /* table body color (Gray) */
          
    }          
 
  .ui-tabs-nav, .ui-tabs-panel {
    font-family: Arial, sans-serif;
    font-size: 13px;
        color: #000000; /* text font color  (Black) */
        background-color: rgb(247,247,247);
  }
  .ui-tabs-panel a {
        color: #000000;
        cursor: pointer;
        outline: none;
  }
  .ui-tabs-nav {
    list-style: none;
    margin: 0;
    padding: 0 0 0 3px;
  }
  .ui-tabs-nav:after { /* clearing without presentational markup, IE gets extra treatment */
    display: block;
    clear: both;
    content: " ";
  }
  .ui-tabs-nav li {
    float: left;
    margin: 0 0 0 2px;
  }
  .ui-tabs-nav a, .ui-tabs-nav a span {
        color: #FFFFFF; /* tab caption display color(white) */
    float: left; /* fixes dir=ltr problem and other quirks IE */
    padding: 0 12px;
  }
  .ui-tabs-nav a {
    margin: 5px 0 0; /* position: relative makes opacity fail for disabled tab in IE */
    padding-left: 0;
    background-position: 100% 0;
    text-decoration: none;
    white-space: nowrap; /* @ IE 6 */
    outline: 0; /* @ Firefox, prevent dotted border after click */
  }
  .ui-tabs-nav a:link, .ui-tabs-nav a:visited {
    color: white;
  }
  </style>
   <style type="text/css">
            
            .arial {
       font: 13px "Myriad Pro", "Helvetica", "Arial", "sans-serif";
         background-color: rgb(181,195,246);
           
    }
</style >
 </head>
<script type="text/javascript">

</script>


<body>



<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null,preparedStatement=null,preparedStatement1=null;
  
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
	                preparedStatement=connection.prepareStatement("select distinct LOAN_BULK_SANCTION_ID from HRM_LNADV_EMP_SANC_BULK_TRN");
	                preparedStatement1=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR' and IS_BULK_SANC='Y'");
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
<form id="bulkSanctionUpdate" name="bulkSanctionUpdate" method="get">
	<table cellspacing="3" cellpadding="2" border="1" width="100%">
 		<tr><th colspan="2" class="tdH" align="center">Validate Loan Bulk Sanction Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
    </table>
	<div id="tabs">
    	<ul>
    	<li><a href="#fragment-1"><span><strong>Bulk Sanction Details</strong></span></a></li>
        <li><a href="#fragment-2"><span><strong>Sanction  Details</strong></span></a></li>      	
        <li><a href="#fragment-3"><span><strong>Proposed Recovery Details</strong></span></a></li>
    	</ul>    
    <div id="fragment-1">
    	<table cellspacing="3" cellpadding="2" border="1" width="100%">
    		<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Event Details</th>
          	</tr>
          	<tr>
          		<td class="table">
          			Sanction Sl No
          		</td>
          		<td class="table">
          			<select name="bulkSanSlNO" id="bulkSanSlNO" onchange="vgetLoanUpdate()">
          				<option value="select">Select</option>
          				<%          					
							rset=preparedStatement.executeQuery();
							int data=0;
							while(rset.next()){
								data=rset.getInt("LOAN_BULK_SANCTION_ID");											
								// out.println("<option>"+data+" </option>");
								out.println("<option value="+data+">"+data+" </option>");			
							}			
		  				%>
          			</select>          			
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Loan type
          		</td>
          		<td class="table">
          			<select name="loantype" id="loantype" onchange="checkLoan()" disabled="disabled">
          				<option value="select">select</option>
          				<%          					
							rset=preparedStatement1.executeQuery();
          					String data1="";
							String data2="";							
							while(rset.next()){
								data1=rset.getString("LOAN_CODE");
								data2=rset.getString("LOAN_DESC");
								// out.println("<option>"+data+" </option>");
								out.println("<option value="+data1+">"+data2+" </option>");			
							}			
		  				%>
          			</select>          			
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Event Name
          		</td>
          		<td class="table">
          			<input name="eventName" id="eventName" type="text" disabled="disabled">
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Event Date
          		</td>
          		<td class="table">
          			<input name="eventDate" id="eventDate" type="text" disabled="disabled"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.bulkSanctionUpdate.eventDate);" alt="Show Calendar">
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Amount of Loan
          		</td>
          		<td class="table">
          			<img src="../../../../images/rupeessymbol.png" alt="Rs."/><input name="amountLoan" id="amountLoan" type="text" style="width: 160px;" disabled="disabled">
          		</td>
          	</tr>   								
			<tr>
 				<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> List of Employees</th>
 			</tr>			
    	</table>
    	<table id="mytable" cellspacing="3" cellpadding="2" border="1"  width="100%">
    		<tr class="tdH">
				<td colspan="6">Existing Details</td>
				<td>
            		Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  	<option value="5" >5</option>
                  	<option value="10" selected="selected">10</option>
                  	<option value="15">15</option>
                  	<option value="20">20</option>
                	</select>
          		</td>
			</tr>
			<tr style="background-color: rgb(181,195,246);">
  				<th colspan="1">Select</th>
  				<th>Loan Id</th>
  				<th>Employee Name</th>
  				<th>Employee Id</th>
  				<th>Designation</th>
  				<th>Office Id</th>
  				<th>Remarks</th>
  			</tr> 			
 			<tbody id="tblList" class="table"> 
 					
			</tbody>	
			<tr>
         		<td colspan="7" class="tdH">
         			<center>Pages          
          			<select name="cmbpage" id="cmbpage" onchange="changepage()"></select></center>
        		</td>
         	</tr>		
 		</table> 		
    </div>
    <div id="fragment-2">
			    <table cellspacing="3" cellpadding="2" border="1" width="100%">
			    
			    
			    <tr class="tdH">
			  <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Sanction  Details</th>
			</tr>
			<tr>
			<td style="width: 208px" class="table">Proceeding Officer Name</td>
			<td class="table">  
			<input maxlength="40" name="poff" id="poff" size="40" value="" disabled="disabled"> </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Proceeding Officer Suffix</td>
			<td class="table">  
			<input maxlength="15" name="poffsuf" id="poffsuf" size="15" value="" disabled="disabled"> </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Proceeding Officer Designation</td>
			<td class="table">  
			<input maxlength="50" name="poffdsg" id="poffdsg" size="40" value="" disabled="disabled"> 
			</td>
			</tr>
			 <tr> 
			 <td style="width: 208px" class="table">Sanction Proceeding No.</td>
			<td class="table">  
			<input maxlength="40" name="spn" id="spn" size="40" value="" disabled="disabled"> </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Sanction Proceeding Date.</td>
			<td class="table">  
			<input maxlength="10" name="sandate" id="sandate" size="10" value="" onkeypress="return calins(event,this);" disabled="disabled"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.bulkSanctionUpdate.sandate);" alt="Show Calendar"> </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table"> Subject</td>
			<td class="table">  
			<textarea  id="prd_sub" name="prd_sub" rows="5" cols=50" style="width: 548px" disabled="disabled"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table"> Reference</td>
			<td class="table">  
			<textarea  id="prd_ref" name="prd_ref" rows="5" cols=50" style="width: 548px" disabled="disabled"></textarea>
			</td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table"> Reference Addtional</td>
			<td class="table">  
			<textarea  id="prd_ref1" name="prd_ref1" rows="5" cols=50" style="width: 548px" disabled="disabled"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Reference Addtional</td>
			<td class="table">  
			<textarea  id="prd_ref2" name="prd_ref2" rows="5" cols=50" style="width: 548px" disabled="disabled"></textarea>
			</td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Copy TO</td>
			<td class="table">  
			<textarea  id="cpy2" name="cpy2" rows="5" cols=50" style="width: 548px" disabled="disabled"></textarea>
			</td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Amount Sanction</td>
			<td class="table">
			<img src="../../../../images/rupeessymbol.png" alt="Rs."/>  
			<input maxlength="7" name="samt" id="samt" size="15" value="" onkeypress="return numbersonly1(event,this)" disabled="disabled"> </td>
			</tr>
			<tr> 
			 <td style="width: 208px" class="table">Sanction Authority Name</td>
			<td class="table">  
			<input maxlength="50" name="saname" id="saname" id="spn" size="40" value="" disabled="disabled"> </td>
			</tr>
			<tr> 
			 <td style="width: 259px" class="table">Sanction Authority  Designation</td>
			<td class="table" style="width: 414px">  
			<input maxlength="50" name="sadesg" id="sadesg" size="40" value="" disabled="disabled"> </td>
			</tr>
		<tr> 
			 <td style="width: 208px" class="table">Event Date</td>
			<td class="table">  
			<input maxlength="10" name="evtdate" id="evtdate" size="10" value="" onkeypress="return calins(event,this);" disabled="disabled"><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.bulkSanctionUpdate.evtdate);" alt="Show Calendar"> </td>
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Head of Account.</td>
			<td class="table">  
			<input maxlength="6" name="hoacc" id="hoacc" size="15" value="" onkeypress="return numbersonly1(event,this)" disabled="disabled"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="AccHeadpopup();"><input maxlength="21" name="hoaccnm" id="hoaccnm" size="15" value="" disabled="disabled" style="width: 372px"></td>
			
			</tr>
			
			<tr> 
			 <td style="width: 208px" class="table">Draw Officer Designation</td>
			<td class="table">  
			<input maxlength="50" name="drwoffdsg" id="drwoffdsg" size="40" value="" disabled="disabled"> 
			</td>
			</tr>
			 <tr> 
			 <td style="width: 208px" class="table">Draw Office Id</td>
			<td class="table">  
				<input maxlength="4" name="dofid" id="dofid" size="4" value="" onkeypress="return numbersonly1(event,this)" style="width: 108px" disabled="disabled"><img src="../../../../images/c-lovi.gif" width="20" height="20"  onclick="jobpopup()" alt=""/><input maxlength="21" name="dofnm" id="dofnm" size="15" value="" disabled="disabled" style="width: 267px"> 
			</td>
			</tr>
			
			  </table></div>
<div id="fragment-3">
			    <table cellspacing="3" cellpadding="2" border="1"  width="100%">
<tr class="tdH">
 <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Proposed Recovery Details</th>
</tr>
<tr class="table">
<td colspan="2" >
<table border="1" width="100%">
<tr class="table" align="center"><th style="width: 75px">Inst No.</th><th style="width: 382px; ">Installment Amount</th> <th style="width: 216px; ">Period in Month</th> <th>Sub Total</th> </tr>

			<tr align="center">
                <td class="table" align="center">1</td>
                <td class="table" align="center" style="width: 422px; "><img src="../../../../images/rupeessymbol.png" alt="Rs."/> 
                	<input type="text" maxlength="7" id="amount1" name="amount1" onkeypress="return numbersonly1(event,this)" size="" onblur="caltotl1()" disabled="disabled"/>
                </td>
                <td align="center" class="table">
                	<input type="text" id="period1" name="period1" onkeypress="return numbersonly1(event,this)" maxlength="3" size="" onblur="caltotl1()" disabled="disabled" />
                </td>
                <td align="right" class="table">
                    <input type="text" id="subtotal1" name="subtotal1" readonly="readonly" size="" disabled="disabled" />
                </td>
            </tr>
            <tr>
                <td align="center" class="table">2</td>
                <td align="center" class="table"><img src="../../../../images/rupeessymbol.png" alt="Rs."/> <input
                    type="text" maxlength="7" id="amount2" name="amount2"
                    onkeypress="return numbersonly1(event,this)" size="" onblur="caltotl2()" disabled="disabled"/></td>
                <td class="table" align="center"><input type="text"
                    id="period2" name="period2" maxlength="3"
                    onkeypress="return numbersonly1(event,this)" size="" onblur="caltotl2()" disabled="disabled"/></td>
                    <td align="right" class="table"><input type="text"
                    id="subtotal2" name="subtotal2" readonly="readonly"
                      size="" disabled="disabled"/></td>
            </tr>
            <tr>
                <td class="table" align="center">3</td>
                <td class="table" align="center"><img src="../../../../images/rupeessymbol.png" alt="Rs."/> <input
                    type="text" id="amount3" name="amount3" maxlength="7"
                    onkeypress="return numbersonly1(event,this)" size="" onblur="caltotl3()" disabled="disabled"/></td>
                <td class="table" align="center"><input type="text"
                    id="period3" maxlength="3" name="period3"
                   onkeypress="return numbersonly1(event,this)" size="" onblur="caltotl3()" disabled="disabled"/></td>
                    <td align="right" class="table"><input type="text"
                    id="subtotal3" name="subtotal3" readonly="readonly" 
                      size="" disabled="disabled"/></td>
            </tr>
            <tr>
            <td align="right" class="table" colspan="4">
             Total    : <input type="text" id="totally" name="totally" readonly="readonly" size="" disabled="disabled"/>
            </td>
            </tr>
	</table> </td></tr>
	
	
	<tr  class="table">
	<td align="left">Recovery Starting Year & Month</td> 
	<td align="left">
		<input type="text" id="recYear" name="recYear" onkeypress="return numbersonly1(event,this);" maxlength="4" disabled="disabled"/>&nbsp;&nbsp;
                Month : 
                <select name="recMonth" id="recMonth" disabled="disabled">
                <% String month []= {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Nov","Dec"};
                for(int i=0;i< month.length;i++){%>
                <option value="<%=i %>"><%=month [i] %></option>
                <%} %>
                </select>
                         
	</td>
</tr>


<tr  class="table">
<td >Remarks</td><td> <textarea id="rremarks" name="rremarks" cols="30" rows="4" disabled="disabled"></textarea> </td>
</tr>
<!-- 
<tr>
<td align="center" colspan="2"> 
	<input type="hidden" name="RCCmdUpdate" value="UPDATE" id="RCCmdUpdate" onclick="callRServer('Update','null')" disabled="disabled" style="width: 85px"/> <input type="hidden" name="RCmdDelete" value="DELETE" id="RCmdDelete" onclick="callServer('Delete','null')" disabled=""/>
	<input type="hidden" name="RCCmdValidate" value="VALIDATE" id="RCCmdValidate" onclick="callRServer('Validate','null')" disabled="" style="width: 97px"/> 			
	</td>	

</tr>  -->
 </table> 
 </div>
 </div>
<table cellspacing="3" cellpadding="2" border="1" width="100%" align="center" >
 <tr class="arial">
<td colspan="2" align="center">
	<input type="button" name="RCmdValidate" value="Validate" id="RCmdValidate" onclick="callRServer('Validate','null')" style="width: 85px">	
	<input type="button" name="DCmdClear" value="CLEAR ALL" id="DCmdClear" onclick="clearAll()" style="width: 111px">
	<input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/>
	<input id="RCmdUpdate" name="RCmdUpdate" type="hidden"><input id="RCmdDelete" name="RCmdDelete" type="hidden">
</td>
	</tr>
	</table>
  </form>
  
  <br>

</body>
</html>