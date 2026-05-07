<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<%@ page import="Servlets.HR.HR1.Leave.Servlets.LeaveCommonBean" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>GPF Part Final Withdrawal - Application Details (Update / Delete)</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<jsp:useBean id="profession" scope="request" class="Servlets.HR.HR1.Payroll.Servlets.PayProfessionImpl" />
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script  src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
  <script src="../script/gpf_part_final_sanction_update.js"></script>   
  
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
<body>
<%
  Connection connection=null;
    Connection con=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null,preparedStatement=null,ps=null;
  
  ResultSet rset=null,rset1=null,rset2=null,results=null,rs=null;
  HttpSession user_session=null;
  int emp_code=0;
  int offid=0;
  int acc_off_id=0;
  String offname="";
    int count=0;
	        try
	            {
	        		LoadDriver driver = new LoadDriver();
		con=driver.getConnection();
	        		request.getSession(false);	
	        		
	        		try
    {
           
            ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,emp_code);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    offid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
            ps.close();
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?"); 
                       ps.setInt(1,offid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    offname=results.getString("OFFICE_NAME");
                   
            }  
            
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
        					
	              try
	              {
	        user_session=request.getSession(false);

			//empid=(String)user_session.getAttribute("empid");
			UserProfile up=null;
 			up=(UserProfile)session.getAttribute("UserProfile");
			emp_code=up.getEmployeeId();

	          //    statement=connection.prepareStatement("select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE");
	              Pstatement=con.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='PAY' order by PAY_ELEMENT_ID");
	              Pstmt2=con.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
	              con.clearWarnings();
	            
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
	                statement=con.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST");
	                //connection.clearWarnings();
	         
	                preparedStatement=con.prepareStatement("select WITHDRAWAL_STATUS_ID,WITHDRAWAL_STATUS_DESC from HRM_GPF_MST_WITHDRAWAL_STATUS");
	                System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
	           
	         
 try
	              {
	                statement1=con.prepareStatement("select WITHDRAWAL_REASON_ID,WITHDRAWAL_REASON_DESC from HRM_GPF_MST_WITHDRAWAL_REASONS");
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
<form id="gpf_part_final" name="gpf_part_final" method="post">
<div  class="ajaxdiv" id="PHPDATA" style="display:none"></div>
	<table cellspacing="3" cellpadding="2" border="1" width="100%">		
 		<tr><th colspan="2" class="tdH" align="center">GPF Part Final Withdrawal - Sanction  Details(Update / Delete)</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
					<select name="accountUnit" id="accountUnit" style="width: 32%;" onchange="getAccountingOffice()">
						<option value="select">Select</option>
						<%List<LeaveCommonBean> list=profession.list(offid,emp_code);
							for(LeaveCommonBean d:list){%>
							<option value="<%=d.getId()%>"><%=d.getName()%></option>
						<%} %>														
					</select>
				</td>
			</tr>		  
			<tr> 
				<td class="table" style="width: 208px;">Accounting for office</td>
				<td class="table">
					<select name="accountingOffice" id="accountingOffice" style="width: 32%;">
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
				<input maxlength="21" name="ename" id="ename" size="21" value="" class="disab" disabled="disabled"> 
			</td>
		</tr>		
		<tr> 
			<td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value=""  class="disab" disabled="disabled"> </td>
		</tr>
		
		
		<tr> 
			<td class="table">Employee Id</td>
			<td class="table"><input maxlength="21" name="eid" id="eid" size="21" value=""  class="disab" disabled="disabled"  ></input> </td>
		</tr>
		<tr>
        	<th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Pay Details</th>
        </tr>
       	<tr>
			<td class="table">Pay Band</td>
			<td class="table">  
				<input name="payband" id="payband" size="5" value="" style="width: 63px" disabled="disabled"  class="disab">
				<input name="payband1" id="payband1" size="5" value="" style="width: 63px" disabled="disabled"  class="disab">
				<input name="payband2" id="payband2" size="5" value="" style="width: 63px" disabled="disabled"  class="disab"> 
			</td>			
		</tr>
		<tr> 
			<td style="width: 208px" class="table">Grade Pay</td>
			<td class="table">  
				<input maxlength="21" name="gradepay" id="gradepay" size="21" value="" class="disab" disabled="disabled"> 
			</td>
		</tr> 			 			  
		<tr> 
			<td style="width: 208px" class="table">Basic Pay</td>
			<td class="table">  
				<input maxlength="21" name="basicpay" id="basicpay" size="21" value=""  class="disab" disabled="disabled" > 
			</td>
		</tr> 
       
    
    
   
			  		    
			    	<tr class="tdH">			    	
			  			<th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Sanction Details</th>
					</tr>
							
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Sanction order Id
			 			</td>
						<td class="table">  
							<select name="sanction_id" id="sanction_id" onchange="get_sanction_id()"><option value="select">Select</option>
          			
          			
          			</select>
          			<input type="hidden" name="appl_date" id="appl_date"></input>
						</td>
					</tr>			
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Sanction proceedings No </td>
						<td class="table">  
							<input name="proceeding_no" id="proceeding_no" value=""  >
						</td>
					</tr>
			 		<tr> 
			 			<td style="width: 208px" class="table">
			 				Sanction proceeding date </td>
						<td class="table">  
							<input name="proceeding_date" id="proceeding_date" value="" size="10" onblur="appl_date();" ><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.gpf_part_final.proceeding_date);" alt="Show Calendar"> 
						</td>
					</tr>
					<tr> 
			 			<td style="width: 208px" class="table">
			 				Amount Sanctioned
			 			</td>
						<td class="table">  
							<input name="Amt_sanctioned" id="Amt_sanctioned" value="" onblur="with_amt()"><input type="hidden" name="amount_applied" id="amount_applied"></input> 
						</td>
					</tr>
					<tr> 
			 			<td style="width: 208px" class="table"> 
			 				Remarks</td>
						<td class="table">  
							<input name="sanction_remarks" id="sanction_remarks" value="" >
						</td>
					</tr>								
		</table>
 
<table cellspacing="3" cellpadding="2" border="1" width="100%" align="center" >
 <tr class="arial">
<td colspan="2" align="center"><input type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate" style="width: 85px" onclick="callServer('Update')"><input type="button" name="CmdDelete" value="DELETE" id="CmdDelete" style="width: 85px" onclick="callServer('Delete')"/> <input type="button" name="DCmdClear" value="CLEAR ALL" id="DCmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></td>
	</tr>
	</table>
  </form>
  
  <br>

</body>
</html>
