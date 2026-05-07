<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<%@page import="org.apache.jasper.tagplugins.jstl.core.Remove"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Employee LIC Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
  <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
<script type="text/javascript" src="../script/Hrm_pay_Emp_lic_master.js"></script>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<style type="text/css">

    a:link { color: #002173; }
    
    <!--div.scroll {	
    height: 100px;	
    width: 100%;	
    overflow: auto;	
    border: 1px solid #666;	
    background-color: #fff;	
    padding: 0px;
   visibility: hidden;
   position: relative;
    }-->
    
  </style>
</head>
<body onload="loadMon1()"> 
<%
Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);

int months=calen.get(Calendar.MONTH);
int month=months+1;
int ca=calen.get(Calendar.DAY_OF_WEEK_IN_MONTH);

int days=calen.get(Calendar.DAY_OF_MONTH);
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
    
    
    Random rnd = new Random();
    int n = 100000 + rnd.nextInt(900000);




    String ss=n + ""+ Curr_Year+""+month+""+days+""+ca;
   
                      %>
    
<form id="Emp_pay_Emp_lic_Master" name="Emp_pay_Emp_lic_Master" >
 <table cellspacing="3" cellpadding="2" border="1" width="100%" align="center">
 
 <tr><th colspan="7" class="tdH" align="center">Employee LIC Details</th></tr>
  		 
    <tr class="tdH">
            <td colspan="7" >
              <div align="left">Office Details</div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="4" width="40%">
              <div align="left">Office ID</div>
            </td>
            <td colspan="3" width="60%">
              <div align="left">
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6"
                       value="<%=offid %>" size="6" class="disab"
                       readonly="readonly"/>
                 
                <!--onchange="return callServer1('Load','null')" <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="jobpopup();">-->
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="4">
              <div align="left">Office Name</div>
            </td>
            <td colspan="3">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=offname%>" maxlength="30" size="43" class="disab"
                       readonly="readonly"/>
              </div>
            </td>
          </tr>      
          <tr><th style=" background-color: rgb(181,195,246);" colspan="7" align="left"> Employee  Details</th></tr>
       <tr>
			 <td class="table" colspan="4" >Employee Id</td>
			<td class="table" colspan="3">  <input maxlength="5" name="eid" id="eid"  size="5" style="width: 63px" onkeypress="return numbersonly1(event,this)" onblur="getempl()" >
			<img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR()"/>
			 </td>
			
			</tr>
			
			  <tr> <td style="width: 208px" class="table" colspan="4">Employee Name</td>
			<td class="table" colspan="3">  
			<input maxlength="100" name="ename" id="ename" size="21" disabled="disabled" > </td>
			</tr>
			  <tr> <td class="table" colspan="4"> Designation</td>
			<td class="table" colspan="3"><input maxlength="100" name="edesg" id="edesg" size="21" disabled="disabled"> </td>
			</tr>
			<tr> <td class="table" colspan="4"> Ramarks</td>
			<td class="table" colspan="3"><textarea id="Ramarks" name="Ramarks" rows="3" cols="30"></textarea> </td>
			</tr>
			 <tr>
			 <th style=" background-color: rgb(181,195,246);" colspan="7" align="left"> LIC  Details</th>
			 </tr>
			  <tr class="tdH">
			
       <td  align="center">LIC Branch Id</td>
       <td  align="center">LIC Policy No</td>
       <td  align="center">LIC Amount</td>
        <td width="75%" align="center">Month</td>
       <td  width="35%" align="center">Upto Month</td>
        <td  width="35%" align="center">Upto Year</td>
        
        <td  align="center"></td>
       
       </tr>
       
      <tr>
       
       <td  align="center">
       <select name="lic_branch_id" id="lic_branch_id" >
       <option>---select Btanch---</option>
       <%
       try
       {
       String sql="SELECT LIC_BRANCH_ID, LIC_BRANCH_NAME FROM HRM_PAY_LIC_BRANCH_MST ";
       
       ps=connection.prepareStatement(sql);
       rs=ps.executeQuery();
       while(rs.next())
       {
      int lic_id=rs.getInt("LIC_BRANCH_ID");
      
      String lic_name=rs.getString("LIC_BRANCH_NAME");
      
     out.println("<option value='"+lic_id+"'>"+lic_name+"</option>");
       }
       }
       catch(Exception e)
       {
       
       }
        %>
       </select></td>
       <td  align="center"><input type="text"  id="Policy_no" name="Policy_no" size="10"   ></input></td>
       <td align="center"><input type="text"  id="Amt" name="Amt" size="10" onkeypress="return numbersonly1(event,this)" maxlength="6" ></input></td>
       <td colspan="0">
                    <div align="left" ><select  name="cmbsgroup" id="cmbsgroup" onclick="loadMon1()">
                <option value="0">--------Select Month--------</option>
               </select>
                    </div>
                     <div class="scroll" id="diviframestatus" align='left' style='width:%'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>
                  
                  </td>
                  <td align="center" >
	
		<select id="eff_month" name="eff_month" >
             
               <option value="0">Select Month</option>
                  <option value="1">JAN</option>
                  <option value="2">FEB</option>
                  <option value="3">MAR</option>
                  <option value="4">APR</option>
                  <option value="5">MAY</option>
                  <option value="6">JUN</option>
                  <option value="7">JUL</option>
                  <option value="8">AUG</option>
                  <option value="9">SEP</option>
                  <option value="10">OCT</option>
                  <option value="11">NOV</option>
                  <option value="12">DEC</option>
                </select>
		
	</td>
	<td align="center">
	<input type="text"  id="year" name="year" size="4"  onkeypress="return numbersonly1(event,this)" maxlength="4" ></input>
	</td>
        <td colspan="7" align="center">
		<input type="button" value="ADD" name="add1" id="add1" onclick="addss('0')" >
		
		<input type="button" style="display: none" value="update" name="upd" id="upd" onclick="addss('1')"></td>
		
		
         </tr>
         </table>
         <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
		<tr style=" background-color: rgb(181,195,246);">
          <td class="table">Existing Details</td>
           <td class="table" style="width: 266px">
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>
         <table width="100%" border="1" align="center">    
      <tr height="30" class="tdH">
      <td  align="center">Details</td>
      <td  align="center">LIC Branch Id</td>
      <td  align="center">LIC Policy No</td>
      <td  align="center">Amount</td>
      <td  align="center">Month</td>
      <td  align="center">Upto Month</td>
      <td  align="center">Upto Year</td>
     
       </tr>
       <tbody id="grid">
       
       </tbody>
     
          <tr>


		<td colspan="7" align="center">
		<input type="button" value="submit" disabled="disabled"  name="ins" id="ins" onclick="insert()">
<input type="button" style="display: none" value="Delete" name="del" id="del" onclick="delvalues()"/>
		 <input type="button"  style="display: none"  name="delete"  value="Delete"  id="delete" onclick="deletion()" >
		 <input type="button" name="exit"  value="Exit" id="exit" onclick="self.close()"/></td>
	</tr>
		</table>
		<table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
      
      </table>
  </form>

</body>
</html>