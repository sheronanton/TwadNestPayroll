<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Leave Approval Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_lnadv_emp_loan_sanDR.js"></script>
   <link href="../script/Proceeding_jquery-ui.css" rel="stylesheet" type="text/css"/>
  <script src="../script/Proceeding_jquery.min.js"></script>
  <script src="../script/Proceeding_jquery-ui.min.js"></script>
  
  <script>
  $(document).ready(function() {
    $("#tabs").tabs();
  });
  </script>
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
<form id="loan_appl" name="loan_appl" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="100%">
 <tr>
 <th colspan="2" class="tdH" align="center">Leave Approval Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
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
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" value="" style="width: 63px"  onkeypress="return numbersonly1(event,this)" onblur="met();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			 			  
			  <tr> <td  class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" class="disab" readonly="readonly"> </td>
			</tr>
		
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value=""  class="disab" readonly="readonly"> </td>
			</tr> 
			    
			    
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"> Leave Application Details</th>
          </tr>
       </table>
           <div id="tabs">
   			 <ul>
     		   <li><a href="#fragment-1"><span><strong>Leave Application  Details</strong></span></a></li>
     		   <li><a href="#fragment-2"><span><strong>Leave Sanction Details</strong></span></a></li>
     		   <li><a href="#fragment-3"><span><strong>Proceeding Details</strong></span></a></li>
   			 </ul>
    <div id="fragment-1">    
 <table cellspacing="3" cellpadding="2" border="1" width="100%">
 <tr class="tdH">
			  <th style=" background-color: rgb(181,195,246);" colspan="5" align="left">Sanction  Details</th>
			</tr>
<tr>

			<td  class="table" >Leave Application Id</td>
			<td  class="table" colspan="4" >  
			
			<select name="ladyr" id="ladyr" class="disab" disabled="disabled">
			<option value="0">---Leave Application Id---</option>
			</select>
			 </td> 
			</tr>
          <tr>
			 <td >Date of Applied</td>
			<td  class="table"  colspan="4">  <input maxlength="10"  name="appldate" id="appldate" size="10" value="" ><img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.loan_appl.appldate);" alt="Show Calendar"> </td>
			</tr>
  <tr style="background-color: rgb(181,195,246);">
  <th colspan="1">Select</th><th>Leave Type</th><th>From Date</th><th>No.Of Days</th><th>To Date</th></tr>
       <tr>
        
            <td><input type="checkbox" name="chk"/></td>
           
            <td>
                <select name="leave_type" id="leave_type">
                   <option>Select</option>
                    
                </select>
            </td>
                <td><INPUT type="text" name="txt1" id="txt1"size="10"/><img src="../../../../images/calendr3.gif"  onclick="showCalendarControl(document.leave_appl.txt1);" alt="Show Calendar"></td>
                 <td><INPUT type="text" name="txt2" id="txt2" size="3"/></td>
                  <td><INPUT type="text" name="txt3" id="txt3" size="10"/></td>
		 </tr>
    	 <tr>
			 <td class="table" >No.Of.Days Prefixed (If Any)</td>
			<td class="table"  colspan="4">    <input  name="days_prf" id="days_prf" size="2" maxlength="1" onkeypress="return numbersonly1(event,this);" value=""></td> 
			</tr>
			
			  <tr> <td class="table">No.Of.Days Suffixed(If Any)</td>
			      <td class="table" colspan="4">  <input name="days_suff" id="days_suff" size="2" maxlength="1"    onkeypress="return numbersonly1(event,this);" value=""></input> 
			      </td> 
			 </tr>
			
			</table>
		 </div>
		  
		
    <div id="fragment-2">
			    <table cellspacing="3" cellpadding="2" border="1" width="100%">
			  <tr class="tdH">
			  <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Leave Sanction  Details</th>
			</tr>
			
			 <tr> 
			 <td  class="table">Leave Approval No.</td>
			<td class="table">  
			<input maxlength="4" name="spn" id="spn" size="4" value="" > </td>
			</tr>
			<tr> 
			 <td  class="table">Leave Type Id</td>
			<td class="table">
			<select name ="leave_type" id="leave_type" >
			<option>--select Leave Type--</option>
			</select>
			</td>
			</tr>
			<tr> 
			 <td  class="table">No _of Days </td>
			<td class="table">
			<input maxlength="10" name="samt" id="samt" size="15" value="" onkeypress="return numbersonly1(event,this)" > </td>
			</tr>
			<tr> 
			 <td  class="table">From Date</td>
			<td class="table">  
			<input maxlength="10" name="saname" id="saname" id="spn" size="10" value=""> </td>
			</tr>
			<tr> 
			 <td  class="table">To Date</td>
			<td class="table" style="width: 414px">  
			<input maxlength="10" name="sadesg" id="sadesg" size="10" value=""> </td>
			</tr>
			
		
 
	<tr>
	<td align="center" colspan="2"> <input type="hidden" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')"  style="width: 85px">
	<input type="hidden" name="CmdUpdate" value="UPDATE" id="CmdUpdate" onclick="callServer('Update','null')" disabled="" style="width: 85px"/> <input type="hidden" name="CmdDelete" value="DELETE" id="CmdDelete" onclick="callServer('Delete','null')" disabled=""/>
	<input type="hidden" name="CmdValidate" value="VALIDATE" id="CmdValidate" onclick="callServer('Validate','null')" disabled="" style="width: 97px"/> 			
	</td>

</tr>
</table>
</div>
<div id="fragment-3">
<table cellspacing="3" cellpadding="2" border="1" width="100%">
<tr class="tdH">
 <th style=" background-color: rgb(181,195,246);" colspan="2" align="left">Proceeding Details</th>
</tr>
<tr>
<td>
   <table cellspacing="2" cellpadding="3" border="1" width="100%">
       <tr class="table">
            <td>
              <div align="left">Proceedings Reference No.
              <font color="#ff2121">
                
              </font>
              </div>
            </td>
            <td>
              <div align="left">
                               
                       
                           <input type="text" name="txtref" id="txtref" style="background-color: #ffffff" onkeypress="return noEnter(event)" maxlength="50"/>  
                      
                       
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
         <input type="text" name="txtPDat" id="txtPDat" maxlength="10" size="11" onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);" onblur="if(checkcurdt(this)==true)return checkdt(this);" readonly="readonly" class="disab"/>
            <img src="../../../../../../images/calendr3.gif" id="cals" onclick="showCalendarControl(document.frmEmployeeProfile.txtPDat);" alt="Show Calendar"/>
       
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
              Presiding Officer
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
             Prefix <input type="text" name="prefix" id="prefix" size="7"/> <input type="text" name="txtPO" id="txtPO" size="50"/>  <br/>Suffix <input type="text" name="suffix" id="suffix" size="12"/>
            </div>
          </td>
        </tr>
        <tr class="table">
          <td>
            <div align="left">
              Presiding Officer Designation
              <font color="#ff2121">
                
              </font>
            </div>
          </td>
          <td>
            <div align="left">
              <input type="text" name="txtPODesig" id="txtPODesig" size="50"/>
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
              <textarea name="txtSubject" cols="50" rows="2" id="txtSubject" title="Don't type '&' Character while entering data" id="txtSubject" onkeypress="return noEnter(event)" onblur="return chkSubj()"></textarea>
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
              <textarea cols="50" rows="2" id="txtRef" name="txtRef" title="Don't type '&' Character while entering data" onkeypress="return noEnter(event)"></textarea>
            </div>
          </td>
        </tr>
  

        <tr class="table">
          <td>
            <div align="left">
              Copy To
              
            </div>
          </td>
          <td>
            <div align="left">
              <textarea name="txtCopy" id="txtCopy" cols="40" rows="3" onkeypress="return noEnter(event)" onblur="return chkCopy()"></textarea>
<input type="hidden" name="Cpy"/>                           
            </div>
            </td>
            </tr>
            </table>
            </td>
            </tr>
            </table>
</div>
</div>

<table cellspacing="3" cellpadding="2" border="1" width="100%" align="center" >
 <tr>
<td colspan="2" align="center">  <input type="button" name="DCmdClear" value="CLEAR ALL" id="DCmdClear" onclick="clearAll()" style="width: 111px"><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></td>
	</tr>
	</table>
  </form>
  
  <br>

</body>
</html>