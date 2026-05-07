<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ page import="Servlets.HR.HR1.Leave.Servlets.LeaveCommonBean" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>GPF Temporary Advance Sanction Details Updation</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<jsp:useBean id="sanction" scope="request" class="Servlets.HR.HR1.Payroll.Servlets.PayProfessionImpl" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script  src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
  <script src="../script/gpf_temp_adv_sanction.js"></script>      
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
<style type="text/css">
  .ajaxdiv{
    width:270px;
    height:150px;
    position:absolute;
    left:50%;
    top:50%;
    margin:-75px 0 0 -135px;
}
 
  </style>
 </head>
<body onload="year_cal();">
<%
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null,preparedStatement=null;
  
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  String offname="";
    int count=0;
	        try
	            {
	        		LoadDriver load = new LoadDriver();
	        		connection = load.getConnection();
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
	         
	                preparedStatement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR' and IS_BULK_SANC='Y'");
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
     <div  class="ajaxdiv" id="PHPDATA" style="display:none">
</div>
<form id="gpf_temp_advance_sanction" name="gpf_temp_advance_sanction" method="post">
	<table cellspacing="3" cellpadding="2" border="1" width="100%">		
 		<tr><th colspan="2" class="tdH" align="center">GPF Temporary Advance Sanction Details Updation</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
          		<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Accounting Details</th>
          </tr>
       		<tr>     
				<td class="table">Accounting unit</td>				
				<td class="table">				
					<select name="accountUnit" id="accountUnit" style="width: 185px;" onchange="getAccountingOffice()">
						<option value="select">Select</option>
						<%List<LeaveCommonBean> list=sanction.list(offid,emp_code);
							for(LeaveCommonBean d:list){%>
							<option value="<%=d.getId()%>"><%=d.getName()%></option>
						<%} %>														
					</select>					
				</td>
			</tr>		  
			<tr> 
				<td class="table" style="width: 208px;">Accounting for office</td>
				<td class="table">
					<select name="accountingOffice" id="accountingOffice" style="width: 185px;">
						<option value="select">Select</option>
					</select>  
				</td>
			</tr>
        <tr>
        	<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
        </tr>
       	<tr>
			<td class="table">GPF No</td>
			<td class="table">  
				<input maxlength="5" name="gpfNo" id="gpfNo" size="5" value="" style="width: 63px"  onkeypress="return numbersonly1(event,this)" onblur="getGPFdetail();"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> 
			</td>
		</tr>			 			  
		<tr> 
			<td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
				<input maxlength="21" name="ename" id="ename" size="21" value="" class="disab" readonly="readonly"> 
			</td>
		</tr>		
		<tr> 
			<td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value=""  class="disab" readonly="readonly"> </td>
		</tr>
		<tr> 
			<td class="table">Employee Id</td>
			<td class="table"><input maxlength="21" name="eid" id="eid" size="21" value=""  class="disab" readonly="readonly"> </td>
		</tr>
		<tr>
        	<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Pay Details</th>
        </tr>
       	<tr>
			<td class="table">Pay Band</td>
			<td class="table">  
				<input name="payband" id="payband" size="5" value="" style="width: 63px" disabled="disabled">
				<input name="payband1" id="payband1" size="5" value="" style="width: 63px" disabled="disabled">
				<input name="payband2" id="payband2" size="5" value="" style="width: 63px" disabled="disabled"> 
			</td>			
		</tr>
		<tr> 
			<td style="width: 208px" class="table">Grade Pay</td>
			<td class="table">  
				<input maxlength="21" name="gradepay" id="gradepay" size="21" value="" class="disab" readonly="readonly"> 
			</td>
		</tr>			 			  
		<tr> 
			<td style="width: 208px" class="table">Basic Pay</td>
			<td class="table">  
				<input maxlength="21" name="basicpay" id="basicpay" size="21" value="" class="disab" readonly="readonly"> 
			</td>
		</tr>
		<!--<tr> 
			<td style="width: 208px" class="table">Last advance sanctioned date</td>
			<td class="table">  
				<input name="lastSancDate" id="lastSancDate" type="text" disabled="disabled"> 
			</td>
		</tr> 
    --></table>
	<div id="tabs">
    	<ul>
    	<li><a href="#fragment-1"><span><strong>Loan Application Details</strong></span></a></li><!--
        <li><a href="#fragment-2"><span><strong>Exiting Loan Details</strong></span></a></li>
        --><li><a href="#fragment-3"><span><strong>Sanction Details of current appliction</strong></span></a></li>
        <li><a href="#fragment-4"><span><strong>Recovery Particulars</strong></span></a></li>        
    	</ul>    
    <div id="fragment-1">
    	<table cellspacing="3" cellpadding="2" border="1" width="100%">
    		<tr>
          		<th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Temporary Advance Application Details</th>
          	</tr>
          	<tr>
          		<td class="table">
          			Temporary Advance Application Id
          		</td>
          		<td class="table">          			
          			<select name="tempAdvanceAppl" id="tempAdvanceAppl" style="width: 185px;" onchange="tempApplicationDetail()">
          				<option value="select">Select</option>
          			</select>
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Date of Submission
          		</td>
          		<td class="table">
          			<input name="subDate" id="subDate" type="text" disabled="disabled">          			
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Outstanding Amount
          		</td>
          		<td class="table">
          			<img src="../../../../images/rupeessymbol.png" alt="Rs."/><input name="amountOutstand" id="amountOutstand" type="text" style="width: 170px;" disabled="disabled">
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Loan Amount Applied
          		</td>
          		<td class="table">
          			<img src="../../../../images/rupeessymbol.png" alt="Rs."/><input name="amountAppl" id="amountAppl" type="text" style="width: 170px;" disabled="disabled">
          		</td>
          	</tr>
          	<tr>
          		<td class="table">
          			Reason purpose Id
          		</td>
          		<td class="table">
          			<input type="text" name="reason" id="reason" disabled="disabled">          			
          		</td>
          	</tr>
          	<tr> 
				<td class="table">
					Remarks
				</td>
				<td class="table">
					<textarea name="remarks" id="remarks" rows="2" cols="20" disabled="disabled"></textarea>										  
				</td>
			</tr>								
    	</table>   			
    </div>
    <!--<div id="fragment-2">
			    <table cellspacing="3" cellpadding="2" border="1" width="100%">			    
			    	<tr class="tdH">			    	
			  			<th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Exiting Loan Details</th>
					</tr>
					<tr>
						<td style="width: 208px" class="table">
							Amount of  Loan
						</td>
						<td class="table">  
							<input name="amtLoan" id="amtLoan" value="" disabled="disabled"> 
						</td>
					</tr>			
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Amount Recovered so far
			 			</td>
						<td class="table">  
							<input name="amtRecovered" id="amtRecovered" value="" disabled="disabled"> 
						</td>
					</tr>			
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Last Instalment No
			 			</td>
						<td class="table">  
							<input name="lastInstal" id="lastInstal" value="" disabled="disabled">
						</td>
					</tr>
			 		<tr> 
			 			<td style="width: 208px" class="table">
			 				Total Instalment No
			 			</td>
						<td class="table">  
							<input name="totalInstalNo" id="totalInstalNo" value="" disabled="disabled"> 
						</td>
					</tr>
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Last Recovery effected year and Month
			 			</td>
						<td class="table">  
							<input name="lastRecoveryYear" id="lastRecoveryYear"  style="width: 8%;" disabled="disabled">
							<select name="lastRecoveryMonth" id="lastRecoveryMonth" style="width: 8%;" disabled="disabled">
							</select>							
						</td>
					</tr>
					<tr> 
			 			<td style="width: 208px" class="table"> 
			 				Amount of outstanding
			 			</td>
						<td class="table">  
							<input name="amtOutstanding" id="amtOutstanding" value="" disabled="disabled">
						</td>
					</tr>								
		</table>
	</div>
	--><div id="fragment-3">
			    <table cellspacing="3" cellpadding="2" border="1" width="100%">			    
			    	<tr class="tdH">			    	
			  			<th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Sanction Details of current appliction</th>
					</tr>
					<tr>
						<td style="width: 208px" class="table">
							Temporary Advance Sanction Id 
						</td>
						<td class="table">  
							<input name="tempAdvanceSancAppl" id="tempAdvanceSancAppl" type="text" disabled="disabled"> (System generated)
						</td>
					</tr>
					<tr>
						<td style="width: 208px" class="table">
							Sanction Proceedings No
						</td>
						<td class="table">  
							<input name="proceedingNo" id="proceedingNo" type="text">
						</td>
					</tr>			
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Sanction date
			 			</td>
						<td class="table">  
							<input name="sancDate" id="sancDate" type="text" onkeypress="return calins(event,this);"><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.gpf_temp_advance_sanction.sancDate);" alt="Show Calendar"> 
						</td>
					</tr>			
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Sanction Amount
			 			</td>
						<td class="table">  
							<input type="text" name="sanctionAmount" id="sanctionAmount" onkeypress="return numbersonly1(event,this)" onblur="aggregateCalc()">
						</td>
					</tr>
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Aggregate Amount outstanding
			 			</td>
						<td class="table">  
							<input type="text" name="aggregateAmount" id="aggregateAmount" onkeypress="return numbersonly1(event,this)">
						</td>
					</tr>													
			</table>
		</div>
		<div id="fragment-4">
			    <table cellspacing="3" cellpadding="2" border="1" width="100%">			    
			    	<tr class="tdH">			    	
			  			<th style=" background-color: rgb(181,195,246);" colspan="4" align="left">Recovery Particulars</th>
					</tr>
					<tr>
						<th style=" background-color: rgb(181,195,246);" colspan="1" align="left">Sp No</th>
						<th style=" background-color: rgb(181,195,246);" colspan="1" align="left">Instalments No</th>
						<th style=" background-color: rgb(181,195,246);" colspan="1" align="left">Instalments Amount</th>
						<th style=" background-color: rgb(181,195,246);" colspan="1" align="left">Total</th>
					</tr>			
					<tr> 
			 			<td class="table">
			 				1
			 			</td>
						<td class="table">  
							<input type="text" name="instalNo1" id="instalNo1" onkeypress="return numbersonly1(event,this)" onblur="caltotl1()"> 
						</td>
						<td class="table">  
							<input type="text" name="instalAmount1" id="instalAmount1" onkeypress="return numbersonly1(event,this)" onblur="caltotl1()"> 
						</td>
						<td class="table">  
							<input type="text" name="instalTotal1" id="instalTotal1" disabled="disabled"> 
						</td>
					</tr>
					<tr> 
			 			<td class="table">
			 				2
			 			</td>
						<td class="table">  
							<input type="text" name="instalNo2" id="instalNo2" onkeypress="return numbersonly1(event,this)" onblur="caltotl2()"> 
						</td>
						<td class="table">  
							<input type="text" name="instalAmount2" id="instalAmount2" onkeypress="return numbersonly1(event,this)" onblur="caltotl2()"> 
						</td>
						<td class="table">  
							<input type="text" name="instalTotal2" id="instalTotal2" disabled="disabled"> 
						</td>
					</tr>
					<tr>
						<th class="table" colspan="3" align="left"></th>
						<th class="table" colspan="1" align="left">
							<input type="text" name="fulltotal" id="fulltotal" disabled="disabled">
						</th>
					</tr>			
					<tr> 
			 			<th class="table" colspan="3" align="left">
			 				Recovery to be effected from
			 			</th>
						<th class="table" colspan="1" align="left">  
							<input name="recoverYear" id="recoverYear" onblur="loadMonth();" style="width: 21%;" onkeypress="return numbersonly1(event,this)">
							<select name="month" id="month" style="width: 15%;" onclick="check_field()">																
							</select>
						</th>
					</tr>													
			</table>
		</div>
 </div>
<table cellspacing="3" cellpadding="2" border="1" width="100%" align="center" >
 <tr class="arial">
<td colspan="2" align="center"><input type="button" name="RCmdAdd" value="ADD" id="RCmdAdd" style="width: 85px" onclick="callServer('Add')"> <input type="button" name="DCmdClear" value="CLEAR ALL" id="DCmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/>
	<input type="hidden" name="RCmdUpdate" value="ADD" id="RCmdUpdate" /><input type="hidden" name="RCmdDelete" value="ADD" id="RCmdDelete" />
	<input type="hidden" name="RCmdValidate" value="ADD" id="RCmdValidate" />
	</tr>
	</table>
  </form>
  
  <br>

</body>
</html>