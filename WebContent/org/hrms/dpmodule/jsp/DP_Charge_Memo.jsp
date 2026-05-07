<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Charge Memo Issued - Details</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/> 
	
	  <script type="text/javascript" src="../script/DP_Charge_Memo.js"></script>
	
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>
	</head>
<body>

<form name="chargememo" id="chargememo" >

<%
Connection con=null;
ResultSet rs=null;
Statement st=null;
PreparedStatement ps=null;
try{
HttpSession session1=request.getSession(false);
  if(session1==null)
        {
            System.out.println(request.getContextPath()+"/index.jsp");
            response.sendRedirect(request.getContextPath()+"/index.jsp");
           
        }
}catch(Exception e){out.println(e);}
Connection connection=null;
ResultSet results=null;
ResultSet results1=null;
ResultSet results2=null;

try
{
    LoadDriver driver = new LoadDriver();
	con=driver.getConnection();

}
catch(Exception e)
{
System.out.println("Exception in connection...."+e);
}


 session=request.getSession(false);
UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
  
System.out.println("user id::"+empProfile.getEmployeeId());
int empid=empProfile.getEmployeeId();
int  oid=0,unit_id=0,i=0;
int acc_off_id=0;
int acc_for[]=new int[5];
String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
String olname="",olevelid=""; 
String ownature="",unit_name="";
//ArrayList unit_name=new ArrayList();
Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);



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
                oadd1=results.getString("OFFICE_ADDRESS1");
                oadd2=results.getString("OFFICE_ADDRESS2");
                ocity=results.getString("CITY_TOWN_NAME");
                odist=results.getString("DISTRICT_NAME");
                olevelname=results.getString("OFFICE_LEVEL_NAME");
                olevelid=results.getString("OFFICE_LEVEL_ID");
        }  
        
    }
    catch(SQLException e)
{
    System.out.println(e);
}


%>


<table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Charge Memo Issued - Details</strong> 
              </div>
            </td>
          </tr>
         
          <tr class="table">
            <td colspan="5" class="tdH">
             Office Details
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office ID</div>
            </td>
            <td colspan="3">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office Name</div>
            </td>
            <td colspan="3">
              <div align="left">
                <input type="text" name="txtOffName" value="<%=oname%>"  id="txtOffName" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          

            <tr class="tdH">
	<td colspan="5" >Employee Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2">Employee Id</td> 
	<td align="left" colspan="3"><input type="text" name="txtEmployeeid" id="txtEmployeeid"  maxlength="5" size="5"  onblur="call('empdetails');" /> 
		<img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"></img></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Employee Name</td> 
	<td align="left" colspan="3">
    <input type="text" id="emp_name" name="emp_name" disabled="disabled" size="20" /></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Designation</td> 
	<td align="left" colspan="3"><input type="hidden" id="desg_id" name="desg_id" disabled="disabled" size="20" />
	<input type="hidden" id="empofficeid" name="empofficeid" disabled="disabled" size="20" />
    <input type="text" id="desg_name" name="desg_name" disabled="disabled" size="20" /></td>
</tr>
            <tr class="tdH">
	<td colspan="5" >DP Charge Memo Details</td>
</tr>


<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Charge Memo Id</div>
            </td>
            <td colspan="3">
             
              
                <input type="text" id="leaveSurrenderno" name="leaveSurrenderno" disabled="disabled" size="20" />Auto generated
                
            
            </td>
          </tr>

<tr class="table">
            <td colspan="2">
             Charge Memo No.</td>
            <td colspan="3">
             <div align="left" >
               <input type="text" name="memono" id="memono" maxlength="49" size="20"/>
		</div>
            </td>
          </tr>
         
<tr class="table">
            <td colspan="2">
            Charge Memo Date </td>
            <td colspan="3">
             <div align="left" >
               <input type="text" id="memodate" name="memodate" class="disab" readonly="readonly"  disabled="disabled" size="20" />
                <img id="fromimg" src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.chargememo.memodate);" alt="Show Calendar"/>  
               </div>
               
            </td>
          </tr>
<tr  class="table">
	<td align="left" colspan="2">Charge Memo Gist</td> 
	<td align="left" colspan="3">
		<textarea name="memogist"cols="50" rows="2" id="memogist"
              title="Don't type '&' Character while entering data"
              id="txtSubject" onkeypress="return noEnter(event)" ></textarea>  
                         
	</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2"> Nature of Charge Memo</td> 
		<td align="left"><div align="left"><input type="radio" name="naturememo" checked="checked" value="9a"> 9a
		<input type="radio" name="naturememo" value="9b"> 9b<br>
		</div></td>
</tr>
            <tr class="tdH">
	<td colspan="5" >Charges framed by </td>
</tr>

<tr  class="table">
	<td align="left" colspan="2"> Authority Name </td> 
	<td align="left" colspan="3">
		<input type="text" id="authorityname" name="authorityname"  maxlength="49" size="20" />  
                         
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Authority Designation</td> 
	<td align="left" colspan="3">
		<input type="text" id="authoritydesignation" name="authoritydesignation" maxlength="49" size="20" />  
                         
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Status of Charge Memo </td> 
		<td align="left"><div align="left">
		<select id="memostatus" name="memostatus" >
		<option value="">--Select Memo Status--</option>
		
		<%try{
		ps=con.prepareStatement("select MEMO_STATUS_ID,MEMO_STATUS_DESC from HRM_DP_MEMO_STATUS_MST where PROCESS_FLOW_ID='FR' and MEMO_STATUS_ID=1 " );
		rs=ps.executeQuery();
		while(rs.next()){
		%>
		<option selected="selected" value="<%=rs.getInt("MEMO_STATUS_ID") %>"><%=rs.getString("MEMO_STATUS_DESC") %></option>
		<%}
		}catch(Exception e){out.println(e);}
		%>
		</select>

		</div></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Remarks</td> 
	<td align="left" colspan="3">
		<textarea name="remarks" cols="50" rows="2" id="remarks"
              title="Don't type '&' Character while entering data"
              id="txtSubject" onkeypress="return noEnter(event)" onblur="return chkSubj()" ></textarea>  
                         
	</td>
</tr>

</table>
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="90%" align="center" class="table">    
   
  
  
   
   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Submit" id="CmdAdd" onclick="call('addvalues')" /> 
			<input type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear" onclick="clearAll()" />
			 <input	type="button" name="exit" value="Exit" id="exit" onclick="self.close()" />
			<!--  <input
			type="button" name="validate" value="VALIDATE" id="validate"
			onclick="callServer('Validate','null')" />-->
</td>
</tr>

</table>




          
       




       </form>




</body>
</html>