<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.*,java.sql.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
   

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Pay Element Sub Type Master Details</title>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
   <script type="text/javascript" src="../script/Hrm_Lnadv_payele_link_mst.js">
   </script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
  
</head>
  <body onload="callServer('Get','null');">  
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

	          statement=connection.prepareStatement("select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST order by LOAN_CODE");
	              Pstatement=connection.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='RCP' or ELEMENT_SUB_TYPE='RCI' AND PAY_ELEMENT_TYPE_ID='D' order by PAY_ELEMENT_ID");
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
<form name="Hrm_Lnadv_payele_link_mst" id="Sub_types" method="post" >
<table cellspacing="2" cellpadding="3" border="1" width="80%" align="center">
<tr class="tdH">
<th align="center" colspan="2">Loan Recovery and Applicable Pay Element Codes</th> </tr>

<tr><td class="table">Loan Code</td>
<td class="table"><select name="loancode" id="loancode">
<option value="0">---Select---</option>
<%
try{
rset1=statement.executeQuery();
while(rset1.next())
{
out.println("<option value="+rset1.getString("LOAN_CODE")+">"+rset1.getString("LOAN_DESC"));
			out.println("</option>");
} 
}
catch(Exception e)
{
System.out.println(e);
}
%>
</select>  </td>
</tr>
<tr><td class="table">Associated Pay Element Id</td>
<td class="table">
<select name="ass_pay_id" id="ass_pay_id">
<option value="0">---Select---</option>
<%
try{
rset=Pstatement.executeQuery();
while(rset.next())
{
out.println("<option value="+rset.getString("PAY_ELEMENT_ID")+">"+rset.getString("PAY_ELEMENT_NAME"));
			out.println("</option>");
} 
}
catch(Exception e)
{

}%>
</select>

</td>
</tr>
<tr>
<td class="table">Recovery Towards</td>
<td class="table ">
<input name="recovery" value="Pri" type="radio"/>Principal  <input name="recovery" value="Int" type="radio"/>Interest</td>
</tr>
  <tr class="tdH">
            <td colspan="2">
              <div align="center">
              <input type="button" name="CmdAdd" value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdUpdate" value="UPDATE" id="CmdUpdate"
			onclick="callServer('Update','null')" disabled /> <input
			type="button" name="CmdDelete" value="DELETE" id="CmdDelete"
			onclick="callServer('Delete','null')" disabled /> 
			<input type="button" name="CmdValidate" value="VALIDATE" id="CmdValidate"
			onclick="callServer('Validate','null')" disabled /> 
			 
			<input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /><input type="button" name="exit" value="CLOSE" id="exit" onclick="self.close()"/></div></td>
	</tr>
        
    </table>
    </form>
 
<table cellspacing="3" cellpadding="2" border="1" width="80%"
             align="center" >
  <tr>
          <td class="table">Existing Details</td>
          <td align="right" class="table">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
           </td>
        </tr>
</table>
 <table id="Existing" cellspacing="2" cellpadding="3" border="1"
               width="81%" align="center">
          <tr class="tdH">
            <th>Select</th>
             <th> Loan Code</th>
            <th> Associate Pay Element Id</th>
            <th>Recovery Towards</th>
             </tr>
             <tbody id="tblList" class="table">
          <!--  
          -->
          </tbody>
   	<tr>
         <td colspan="5" class="tdH">
         <center>Pages          
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>
           <input type="button" name="Print" id="Print"  valign="center" value="Print" onclick="Report()" >
            	 <select name="output" id="output">
            	 <option value="pdf">PDF</option>
				<option value="excel">Excle</option>
				<option value="html">Html</option>
				</select>
				</center>
        </td>
          </tr>      
        </table>
  </body>
</html>
