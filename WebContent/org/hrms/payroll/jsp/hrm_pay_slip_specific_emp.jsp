<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Pay Slip Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
  <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/hrm_pay_slip_specific_emp.js"></script>
</head>
<body onload="loadMonth1()">
<%
Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
  Connection connection=null;
    Connection con=null;
    ResultSet rs1=null;
    Statement st=null;
  PreparedStatement statement=null,Pstatement=null,Pstmt1=null,Pstmt2=null,statement1=null;
  ResultSet rset=null,rset1=null,rset2=null,results=null;PreparedStatement ps=null;
  HttpSession user_session=null;
  int emp_code=0; int acc_off_id=0;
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
     %>
<form id="loan_appl1" name="loan_appl1" method="post" action="../../../../hrm_pay_slip_specific_emp" onsubmit="return nullCheck();">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH" align="center">Pay Slip Details</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="2" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td> 
            <td class="table"><input type="text" id="txtOffId" name="txtOffId" value="<%=offid%>" readonly="readonly" size="4"> 
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td style="width: 374px" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=offname%>" id="offname" disabled="disabled"></td>         
          </tr>
           <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Accounting Details</th>
          </tr>
          <tr  class="table">
	<td align="left" >        Accounting Unit Code </td> 
	<td align="left" ><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(offid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            
                             System.out.println(getWing+" "+getWing);
                          PreparedStatement  ps1=connection.prepareStatement(getWing);
                            ps1.setInt(1,offid);
                         //   ps.setInt(2,empid);
                         //   ps.setInt(3,oid);
                            rs1=ps1.executeQuery();
                          
                              if(rs1.next())
                              {
                              unitid1=rs1.getInt("ACCOUNTING_UNIT_ID");
                              System.out.println(unitid1+" "+unitid1);
                              out.println("<option value="+rs1.getInt("ACCOUNTING_UNIT_ID")+">"+rs1.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+unitid1);
                              System.out.println(".."+rs1.getString("ACCOUNTING_UNIT_NAME"));
                              System.out.println(".."+rs1.getInt("OFFICE_WING_SINO"));
                              }
                          System.out.println(offid+" "+offid);
                          ps.close();
                          rs1.close();
                          }
                              else
                              {
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,offid);
                                rs1=ps.executeQuery();
                                 if(rs1.next())
                                 unitid1=0;
                                    unitid1=rs1.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs1.close();
                                ps=connection.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
                                ps.setInt(1,unitid1);
                                rs1=ps.executeQuery();
                                  if(rs1.next())
                                  {
                                  System.out.println(rs1.getInt("ACCOUNTING_UNIT_ID"));
                                  unitid1=rs1.getInt("ACCOUNTING_UNIT_ID");
                                  unitname1=rs1.getString("ACCOUNTING_UNIT_NAME");
                                  //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                                  out.println("<option value="+rs1.getInt("ACCOUNTING_UNIT_ID")+" >"+rs1.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                                  }
                                  
                                  ps.close();
                                  rs1.close();
                                  }
                          }
                      catch(Exception e)
                        {
                            System.out.println(e);
                        }
                      %>
                      </select> 
	<input type="hidden" name="formstat" value="Add"/>	</td>
</tr>

<tr  class="table">
	<td align="left" >Accounting For Office Code</td> 
	<td align="left" ><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   try
                   {
                  
                   if(offid==5000)
                    {
                        out.println("<option value="+offid+">"+"HEAD OFFICE"+"</option>");
                        acc_off_id=offid;
                    }
                    else
                    { ps=connection.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
						+"  OFFICE_NAME " 
						+"FROM " 
						+"  (SELECT ACCOUNTING_UNIT_ID, " 
						+"    ACCOUNTING_FOR_OFFICE_ID " 
						+"  FROM FAS_MST_ACCT_UNIT_OFFICES " 
						+"  WHERE ACCOUNTING_UNIT_ID=? " 
						+"  ) ACC " 
						+"JOIN " 
						+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='CR' " 
						+"  ) OFF " 
						+"ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID"
						);
                        ps.setInt(1,unitid1);
                        rs1=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(rs1.next())
                            {
                              out.println("<option value="+rs1.getString("ACCOUNTING_FOR_OFFICE_ID")+">"+rs1.getString("OFFICE_NAME")+"</option>");                           
                               acc_off_id=rs1.getInt("ACCOUNTING_FOR_OFFICE_ID")  ;
                                 System.out.println("acc_off_id : "+acc_off_id);      
                           
                            }
}
                    
                 }
                      catch(Exception e)
                        {
                            System.out.println(e);
                        }
                %>
                    </select></td>
</tr>



<tr class="table">
            <td>Salary Year &amp; Month
            </td>
            <td>
                 <input type="text" name="eff_year" id="eff_year" maxlength="4" value="<%=Curr_Year %>" onblur="loadMonth1()" size="5"/>
                <select name="eff_month" id="eff_month">
                <option>Select</option>
                  
                </select>
            </td>
          </tr>

          <tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="met2();" ><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
			    <tr>
          <th colspan="2" style="background-color: rgb(181,195,246);" align="left"></th>
          </tr>
 <tr>
<td colspan="2" align="center"><select name="output" id="output"><option value="PDF">PDF</option>
	
		</select>
		<input type="hidden" name="ptype1" id="ptype1"></input>		<input type="button" name="print" value="Print" onclick="check_values('p');" id="Print"/>
		 <input type="button" name="view" value="View"  onclick="check_values('v');">
		<input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearfunction()" style="width: 111px"/>
		 <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
	</tr>
 
		</table>
  </form>

</body>
</html>