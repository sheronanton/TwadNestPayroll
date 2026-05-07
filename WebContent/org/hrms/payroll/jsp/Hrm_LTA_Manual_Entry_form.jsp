<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="org.syntax.jedit.InputHandler.insert_break"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>LIC Branch Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
  <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/Hrm_LTA_Manual_Entry_form.js"></script>

</head>
<body > 
<%
int unit=Integer.parseInt(request.getParameter("unit"));
int process_year=Integer.parseInt(request.getParameter("process_year"));
int process_month=Integer.parseInt(request.getParameter("process_month"));
int gpf_no=0;
String gps="";
String amts="";
String empname="";
String desig="";
empname=request.getParameter("empname");
desig=request.getParameter("desig");
gpf_no=Integer.parseInt(request.getParameter("gpf_no"));
int amt_receive=0;
amt_receive=Integer.parseInt(request.getParameter("amt_receive"));
String finyear=request.getParameter("fin_year");
String lta_code=request.getParameter("lta_type");
String ss="";
String REMARKS="";
REMARKS=request.getParameter("REMARKS");
String pay_el_id=request.getParameter("pay_el_id");
String command=request.getParameter("command");
System.out.println("command"+command);

if(amt_receive>0)
{
amts=amt_receive+"";
}

if(gpf_no>0)
{
gps=gpf_no+"";
}
if(lta_code.equalsIgnoreCase("HBA"))
{
ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D11','D13','D15','D18','D20','D22') ";
}
else if(lta_code.equalsIgnoreCase("HBA_INT"))
{

ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D12','D14','D16','D21','D23') ";
}
else if(lta_code.equalsIgnoreCase("MCA"))
{

ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D24','D26') ";
}
else if(lta_code.equalsIgnoreCase("MCA_INT"))
{

ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D25','D27') ";
}
else if(lta_code.equalsIgnoreCase("MA"))
{

ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D28','D30') ";
}
else if(lta_code.equalsIgnoreCase("MA_INT"))
{

ss="SELECT PAY_ELEMENT_ID, " +
"  PAY_ELEMENT_NAME " +
"FROM HRM_PAY_ELEMENTS_MST " +
"WHERE PAY_ELEMENT_ID IN('D29','D31') ";
}

Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
  Connection connection=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;
  HttpSession user_session=null;
  int emp_code=0;
   String emp_name="";
   String  DESIGNATION="";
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
	                statement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST where PROCESS_FLOW_ID='FR'");
	                //connection.clearWarnings();
	     //           System.out.println("done");
	              }
	              catch(SQLException e1)
	              {
	                  System.out.println("Exception in creating statement:"+e1);
	              }          
 try
	              {
	                statement1=connection.prepareStatement("select LOAN_REASON_CODE,LOAN_REASON_DESC from HRM_LNADV_LOAN_REASON_MST where PROCESS_FLOW_ID='FR'");
	                //connection.clearWarnings();
	        //        System.out.println("done");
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
    
    PreparedStatement ps=null;
    ResultSet rs=null;
                  
     %>
    <input type="hidden" name="Acc_id" id="Acc_id" value="<%=unit%>">
    <input type="hidden" name="p_year" id="p_year" value="<%=process_year%>"/>
    <input type="hidden" name="p_month" id="p_month" value="<%=process_month%>"/>
    <input type="hidden" name="lta_cod" id="lta_cod" value="<%=lta_code%>"/>
<form id="Emp_pay_Lic_Branch_Master" name="Emp_pay_Lic_Branch_Master"  >
 <table cellspacing="3" cellpadding="2" border="1" width="100%" align="center">
 <tr><th colspan="2" class="tdH" align="center">LTA Manual Entry Details</th></tr>
 <tr class="tdH">
            <td colspan="2">
              <div align="left">Office Details</div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office ID</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6"
                       value="<%=offid%>" size="6" class="disab"
                       readonly="readonly"/>
                 
                <!--onchange="return callServer1('Load','null')" <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();">-->
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Name</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=offname%>" maxlength="30" size="43" class="disab"
                       readonly="readonly"/>
              </div>
            </td>
          </tr>
 <tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Employee LIC  Details</th></tr>
  		 
          
          
       <tr>
			<td>
			Employee Id
			</td>
			<td>
			<input type="text" name="emp_id" id="emp_id" value="<%=gps %>" size="5" onblur="getemp()"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"/>
			</td>
			</tr>
			<tr>
			<td>
			Employee Name
			</td>
			<td>
			<input type="text" name="emp_name" id="emp_name" value="<%=empname %>" size="30" disabled="disabled" >
			</td>
			</tr>
			
			<tr>
			<td>
			Designation
			</td>
			<td>
			<input type="text" name="desig" id="desig" size="30" value="<%=desig %>" disabled="disabled" >
			</td>
			</tr>
			<tr>
			<td>Pay Element Id</td>
			<td>
			<select  name="pay_ele_id" id="pay_ele_id" onchange="" >
	<option>---select PayElement Id--</option>
 <%
 ps=connection.prepareStatement(ss);
 rs=ps.executeQuery();
 while(rs.next())
 {
  out.print("<option value='"+rs.getString("PAY_ELEMENT_ID")+"'>"+rs.getString("PAY_ELEMENT_NAME")+" ");
 }
  %>
                    </select></td>
			
			
			
			</tr>
			<tr>
			<td>Amount Received</td>
			<td>
			<input type="text" name="amt_receive" id="amt_receive" value="<%=amts %>"  >
	</td>
			
			
			
			</tr>
			<tr>
			<td>Remarks</td>
			<td>
			<textarea rows="3" cols="30" name="remarks" id="remarks"  ><%= REMARKS%></textarea>
	</td>
			
			
			
			</tr>
          <tr style=" background-color: rgb(181,195,246);">
<td colspan="2" align="center">

		
		
		 <input type="button" name="add" value="Add"  id="add" onclick="Add();">
		 <input type="button" style="display: none" name="update" value="Update"  id="update" onclick="Update();">
		 <input type="button" style="display: none" name="valid" value="Validate" id="valida" onclick="validate();"/>
		 <input type="button" style="display: none" name="delete" value="Delete"   id="delete" onclick="Delete();">
		 <input type="button" name="clear" value="Clear All"  id="clear" onclick="clearAll();">
		 <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
		 
	</tr>
		</table>
		 
  </form>
 <script type="text/javascript">
var kk='<%=command%>'

if(kk=="update")
 {
 
 document.getElementById("update").style.display="";
 document.getElementById("valida").style.display="";
  document.getElementById("add").style.display="none";
   document.getElementById("pay_ele_id").value='<%=pay_el_id%>';
 }
 if(kk=="Add")
 {
 
 document.getElementById("add").style.display="";
  document.getElementById("update").style.display="none";
  document.getElementById("valida").style.display="none";
 }    
    
     
      </script>
</body>
</html>