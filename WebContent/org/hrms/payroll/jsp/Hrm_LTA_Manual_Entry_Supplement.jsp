<%@page import="Servlets.Security.servlets.DBConnection,java.util.*,java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>LTA - Manual Entry Supplement</title>
<script type="text/javascript" src="../script/com_payroll_script.js"></script>
<script type="text/javascript" src="../script/Hrm_LTA_Manual_Entry_Supplement.js"></script>
 <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
<style type="text/css">
body{
font-family: serif;


}
input{
font-family: serif;


}
textarea{
font-family: serif;


}
tr{
height:30px;
font-family: serif;

}
td{
border-color: green ; 
border-collapse: 0px;
border-spacing: 0px ;
font-family: serif;
}
span{
color: red;
font-size: 1ex;
}
select{
font-family: serif;

height: 30px;

}
</style>
<script type="text/javascript">


</script>
</head>
<body >
<%
Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
int acUnit=0,acOffice=0,acYear=0,acMonth=0,empID=0;
String ltaCode="",officeName="",unitName="",EmpID="";
Connection con=null;
PreparedStatement ps=null;
ResultSet rs=null;


    session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
       ArrayList unitid=new ArrayList();
   
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();

int edit_emp_id=0;
 int  oid=0,unit_id=0,i=0;  ResultSet results=null;
String [] monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
 String ownature="",unit_name="";

	try
	{
	
	con=DBConnection.getConnection();
	
	if(con.isClosed())
		response.sendRedirect(request.getContextPath()+"/index.jsp?message=dbnill");
	}
	catch(Exception es)
	{
	 
	}
	
	try
	{
		ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING	 where EMPLOYEE_ID=?" );
	            ps.setInt(1,empid);
	            results=ps.executeQuery();
	                 if(results.next()) 
	                 {
	                    oid=results.getInt("OFFICE_ID");
	                 }
    }
    catch(Exception es)
	{
	 
	}
	try{
                 ps=con.prepareStatement("select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_office_id=?" );        
                 ps.setInt(1,oid);
                 results=ps.executeQuery();
                 while(results.next()) 
                 {
                    unit_id=results.getInt(1);
                   
                    unit_name=results.getString(2);
                
                   
                    
                  }
                 
                  System.out.println("unit_name ::"+unit_name);
            results.close();
            ps.close();
               
            }
    catch(SQLException e)
    {
        System.out.println(e);
    }
   try
   {
   String sql="SELECT A.ACCOUNTING_UNIT_NAME, " +
			"  A.ACCOUNTING_UNIT_OFFICE_ID, " +
			"  B.OFFICE_NAME " +
			"FROM FAS_MST_ACCT_UNITS A, " +
			"  COM_MST_OFFICES B " +
			"WHERE A.ACCOUNTING_UNIT_ID     =?   " +
			"AND A.ACCOUNTING_UNIT_OFFICE_ID=B.OFFICE_ID " +
			"AND B.OFFICE_STATUS_ID         ='CR'";
	ps=con.prepareStatement(sql);
	ps.setInt(1, unit_id);
//	ps.setInt(2, acOffice);
	rs=ps.executeQuery();
	if(rs.next())
	{
		unitName=rs.getString("ACCOUNTING_UNIT_NAME");
		officeName=rs.getString("OFFICE_NAME");
		acOffice=rs.getInt("ACCOUNTING_UNIT_OFFICE_ID");
	}
	}
	catch(Exception es)
	{
	 
	}
	
%>
<script type="text/javascript">


</script>
<form action="Hrm_LTA_Manual_Entry_Sup" method="post" name="Hrm_LTA_Manual_Entry_Sup" >
<table width="80%" border="1" align="center" style="border-color: blue ; border-collapse: 10px;border-spacing: 1px " >
<tr class="tdH" align="center"><td colspan="2">LTA - Manual Entry Supplement</td></tr>
<tr class="tdH"><td colspan="2">Accounting Details</td></tr>
<tr><td width="40%" >Accounting Unit ID</td><td width="60%">
<select name="acUnitID" id="acUnitID" style="width:300px" ><option value="<%=unit_id%>"><%=unit_name%></option></select>

</td></tr>
<tr><td>Accounting for Office ID</td><td>
<select name="acOfficeID" id="acOfficeID" style="width:300px" ><option value="<%=acOffice%>"><%=officeName%></option></select>

</td></tr>
<tr><td>Accounting Year &amp; Month <span>*</span></td><td>

<select name="acYear" id="acYear" style="width:120px" onblur="loadMonth()" onchange="loadMonth()" >
<option value="">--Select Year -- </option>
<%
                int j=2014;
                
                while(j<=Curr_Year)
                {
           
                out.println("<option value="+Curr_Year+">"+Curr_Year+"</option>");
                Curr_Year--;
                }
                 %>

</select>
<select name="acMonth" id="acMonth" style="width:120px" onblur="get_fas_data()" onchange="get_fas_data()" >
<option value="">--Select Month -- </option>
<%

 out.print("<option value='3'>March</option>");

 %>

</select>
</td></tr>


<tr><td colspan="2">LTA  Details <span>*</span> </td></tr>

<tr><td >Trans Type </td>

<td><input type="radio" name="trans_tp" id="trans_tp_cr" Value="CR">Credit
<input type="radio" name="trans_tp" id="trans_tp_db" Value="DB" checked="checked">Debit</td>
</tr>

<tr><td  >Voucher No / Journal No <span>*</span></td>
<td ><input type="text" name="voucherNo" id="voucherNo" onkeypress="return numbersonly1(event,this)" maxlength="5" size="5" /></td>
</tr>
<tr><td  >Voucher /Journal Date (dd/mm/yyyy) <span>*</span></td>
<td ><input type="text" name="voucherDate" id="voucherDate" onblur="check_dateformat(this)" onkeypress="return dateseparator(event,this)" maxlength="10" size="10" /></td>
</tr>
<tr><td>LTA Code  <span>*</span></td><td>
<select name="ltaCode" id="ltaCode" style="width:300px" onchange="get_pay_ele();">
<option value="">---Select LTA Code---</option>
<%
String query="SELECT LTA_CODE,LTA_DESC FROM HRM_LTA_TYPE_MST" ;
ps=con.prepareStatement(query);
rs=ps.executeQuery();
while(rs.next())
{
	
	out.println("<option style='height:22px' value='"+rs.getString("LTA_CODE")+"' > "+rs.getString("LTA_DESC")+"</option>");
}
 %>
</select>

</td></tr>
<tr><td>Pay Element ID  <span>*</span></td><td>
<select name="elementID" id="elementID" style="width:300px" >

</select>

</td></tr>



<tr  ><td  >Journal Amount <span>*</span></td>
<td ><input type="text" name="journal_amt" id="journal_amt" size="10" onkeypress="return numbersonly1(event,this)" maxlength="6" /></td>
</tr>





<tr id="mode_rec_row"><td>Mode Of Recovery <span>*</span></td><td>
<select name="modeOfRecovery" id="modeOfRecovery" style="width:300px" >
<option value="">--Select Mode of Recovery -- </option>
<option value="Bill">Entry of off-line bill data</option>
<option value="FAS">Entry of Receipt from FAS</option></select>

</td></tr>
<tr><td>Details Of Recovery  </td><td>
<textarea name="detailsOfRecovery" id="detailsOfRecovery"  rows="3" cols="40" ></textarea>
</td></tr>

 
     <tr  class="tdH" ><td align="right" >FAS Total Amount
   	 
   	  <input  class="rightJustified" style="color:#DF01D7" type="text" id="tota__fas_db" value="0" disabled="disabled" size="15">
   	  </td>
   	 
      <td align="right"   > LTA Total Amount<input  class="rightJustified" style="color:#DF01D7" value="0" align="right" type="text" id="lta_tot" disabled="disabled" size="15">
      </td>
 
    </tr>
 
<tr class="tdH"><td colspan="2" align="center">
<input type="button" value="Add" id="cmdAdd" name="submit" onclick="saveData('Add')" />
<input type="button" value="Update" id="cmdUpdate"  name="update" onclick="saveData('Update')" disabled="disabled" />
<input type="button" value="Validate" id="cmdvalidate" name="validate" onclick="saveData('Validate')" disabled="disabled"/>
<input type="button" value="Delete" id="cmdDelete"  name="delete" onclick="saveData('Delete')" disabled="disabled" />
<input type="button" value="Reset" name="clear" onclick="location.reload(true)" />
<input type="button" value="Close" name="close" onclick="self.close()" />
 </td></tr> 
<tr><td colspan="">Existing Details </td>
				<td class="table" style="width: 300Px" align="right">Page Size<select
					name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
						<option value="5" selected="selected">5</option>
						<option value="10">10</option>
						<option value="15">15</option>
						<option value="20">20</option>
				</select>
				</td>
			</tr> 
<tr><td colspan="2">

<table   >
<tr class="tdH" >
<td width="10%" >Select</td>
<td width="11%">Transaction Type</td>
<td width="11%">Accounting Year & Month</td>
<td width="20%">Voucher No / Journal No </td>
<td width="30%">Pay Element</td>
<td width="10%">Journal Amount</td>
<td width="7%">Mode of Recovery</td>
<td width="15%">Details of Recovery</td>

</tr>
<tbody id="grid1" ></tbody>
</table>
<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
      
      </table>

</form>

</body>
</html>