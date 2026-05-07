<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Leave Approval Details - update/delete</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_leave_Approval.js"></script>
   <!--  <link href="../../../Library/scripts/tabCtrl_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../Library/scripts/tabCtrl_jquery-ui.min.js"></script>
  <script src="../../../Library/scripts/tabCtrl_jquery.min.js"></script>-->
  <link href="../../../hrms/payroll/script/tab_control_css.css" rel="stylesheet" type="text/css" />
   <link href="../../../hrms/payroll/script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../../../hrms/payroll/script/Proceeding_jquery.min.js"></script>
  <script src="../../../hrms/payroll/script/Proceeding_jquery-ui.min.js"></script>
  
   <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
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
	                           
	                       //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
			 Pstmt2=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
             connection.clearWarnings();
           
	              }
	              catch(Exception e1)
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
<form id="leave_approval_form" name="leave_approval_form" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="100%">
 <tr><th colspan="2" class="tdH" align="center">Leave Approval Details - ( Update/Delete Form )</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td class="table"><input type="text"  id="txtOffId" name="txtOffId" value="<%=offid%>" class="disab"  readonly="readonly" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td  class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" class="disab" readonly="readonly"></td>         
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table"> <input type="hidden" name="formstat" value="update"/> <input maxlength="5" name="txtEmployeeid" id="txtEmployeeid" size="5" value="" style="width: 63px"  onkeypress="return numbersonly1(event,this)" onblur="met();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td  class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="emp_name" id="emp_name" size="21" value="" class="disab" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="desg_name" id="desg_name" size="21" value=""  class="disab" readonly="readonly"> </td>
			</tr> 
			    
			    
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Leave Application Details</th>
          </tr>
          
<tr>
			 <td >Leave approval Id</td>
			<td  class="table" >  <select name="approv_id" id="approv_id"   onchange="getupdateAppId()">
			<option value="0">---Leave Approval Id---</option>
			</select></td>
			</tr>
<tr class="tdH">

			<td  class="table" >Leave Application Id</td>
			<td  class="table" >  
			
			<select name="leaveReq_id" id="leaveReq_id"   onchange="viewOtherDetails1()">
			<option value="0">---Leave Application Id---</option>
			</select>
			 </td> 
			</tr>
          <tr>
			 <td >Date of Applied</td>
			<td  class="table" >  <input maxlength="10"  name="appldate" id="appldate" size="10" value="" ><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.leave_approval_form.appldate);" alt="Show Calendar"> </td>
			</tr>
			 <tr  class="table">
	<td align="left" >Sanctioned Type &nbsp;&nbsp;</td>
	<td >
		<input type="radio" value="M" name="type" checked="checked"  /> Main Application
		<input type="radio" value="E" name="type"   />Extension  Application
		<input type="radio" value="B" name="type"  />Both
		</td>
	
</tr>
			
			</table>
			
	
       <div id="tabs">
    <ul>
        <li><a href="#fragment-1"><span><strong>Leave Sanction Details</strong></span></a></li>
        <li><a href="#fragment-2"><span><strong>Proceeding Details</strong></span></a></li>
        <li><a href="#fragment-3"><span><strong>Other details</strong></span></a></li>
    </ul>
    <div id="fragment-1">
   
			<div id="sanctioned"></div>
		 </div>
		  
		
    <div id="fragment-2">
    <div style="display:none">
<table> <tr class="table">
          <td>
            <div align="left">
              Presiding Officer name
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="pre_off_name"  id="pre_off_name"  />  
            </div>
          </td>
        </tr>
         <tr class="table">
          <td>
            <div align="left">
              Presiding Officer Suffix
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
            <input type="text" name="presid_suffix"  id="presid_suffix" size="12"  />
            </div>
          </td>
        </tr>
		
		
		  <tr class="table">
          <td>
            <div align="left">
              Subject
            </div>
          </td>
          <td>
            <div align="left">
              <textarea name="txtSubject"cols="50" rows="2" id="txtSubject"
              title="Don't type '&' Character while entering data"
              id="txtSubject" onkeypress="return noEnter(event)" onblur="return chkSubj()" ></textarea>
            </div>
          </td>
        </tr>
        <tr class="table">
          <td style="width: 411px">
            <div align="left">
              Reference
            </div>
          </td>
          <td>
            <div align="left">
              <textarea cols="50" rows="2" id="txtRef" name="txtRef" 
              title="Don't type '&' Character while entering data"
               onkeypress="return noEnter(event)"  ></textarea>
            </div>
          </td>
        </tr>
   <tr class="table">
          <td>
            <div align="left">
             Additional Para 1
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="page1" id="page1" size="50"  />
            </div>
          </td>
        </tr>
         <tr class="table">
          <td>
            <div align="left">
            Additional Para 2
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="page2" id="page2" size="50"  />
            </div>
          </td>
        </tr>

         <tr class="table">
          <td>
            <div align="left">
              Signing Authority Name
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="auth_name" id="auth_name" size="50"  />
            </div>
          </td>
        </tr>
         <tr class="table">
          <td>
            <div align="left">
              Signing Authority Designation
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="auth_Desig" id="auth_Desig" size="50"  />
            </div>
          </td>
        </tr>
		
		
</table></div >
			      <table cellspacing="3" cellpadding="2" border="1" width="100%">
<tr class="tdH">
 <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Proceeding Details</th>
</tr>

 
       
       <tr class="table">
            <td>
              <div align="left">Proceedings No.<font color="#ff2121">
                
              </font></div>
            </td>
            <td>
              <div align="left">
                               
                       
                           <input type="text" name="prceed_No" id="prceed_No" style="background-color: #ffffff"  onkeypress="return noEnter(event)"
                        maxlength="50"  />  
                      
                       
              </div>
            </td>
          </tr>
        <tr class="table">
          <td style="width: 460px">
            <div align="left">
              Proceedings Date
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
         <input type="text" name="preceed_date" id="preceed_date" maxlength="10" size="11" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" onblur="if(checkcurdt(this)==true)return checkdt(this);" readonly="readonly" class="disab"/>
            <img src="../../../../images/calendr3.gif" id="cals" onclick="showCalendarControl(document.leave_approval_form.preceed_date);" alt="Show Calendar"/>
       
            </div>
          </td>
        </tr>
        
     
      
        
        </table>
       
		
 
	

</div>
<div id="fragment-3">
 <table cellspacing="3" cellpadding="2" border="1" width="100%">
<tr class="tdH">
 <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Other Details</th>
</tr>
<tr class="table">
          <td>
            No of Holidays Prefixed
              <font color="#ff2121">
                
              </font>
            
          </td>
          <td>
            <div align="left">
              <input type="text" name="holi_prefix" id="holi_prefix" size="50"  disabled/>
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
             No of Holidays Suffixed
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="holi_suffix" id="holi_suffix" size="50"  disabled/>
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
             Purpose of Leave
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="purpose" id="purpose" size="50" disabled />
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
             M.C Attached
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            
		<input type="radio" value="Y" name="mc_acttach" disabled  /> Yes
		<input type="radio" value="N" name="mc_acttach" disabled />No
		
		
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
             Address during leave Period
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="address1" id="address1" size="50"  disabled/>
              <br></br><br></br>
               <input type="text" name="address2" id="address2" size="50" disabled />
               <br></br><br></br>
               <input type="text" name="address3" id="address3" size="50" disabled />
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
            Contact Phone No
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="contactPhone" id="contactPhone" size="50" disabled />
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
            Recomanding Officer Name
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="recoman_off_name" id="recoman_off_name" size="50" disabled />
            </div>
          </td>
        </tr>
         <tr class="table">
          <td>
            <div align="left">
             Recomanding Officer Designation
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="recoman_off_desg" id="recoman_off_desg" size="50" disabled />
            </div>
          </td>
        </tr>
		
</table>	 
        
    </div>
    
</div>
<table cellspacing="3" cellpadding="2" border="1" width="100%" align="center" >
  <tr class="tdH"><td align="center" colspan="2"><input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled />
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /> <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
			<!--  <input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('Validate','null')" />-->
</td>
</tr>
	</table>
 
  
 
 </form>
</body>
</html>