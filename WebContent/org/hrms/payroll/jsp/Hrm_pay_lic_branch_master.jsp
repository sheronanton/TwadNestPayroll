<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
<script type="text/javascript" src="../script/hrm_pay_lic_branch_master.js"></script>

</head>
<body onload="getvalue()"> 
<%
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
    
<form id="Emp_pay_Lic_Branch_Master" name="Emp_pay_Lic_Branch_Master"  >
 <table cellspacing="3" cellpadding="2" border="1" width="100%" align="center">
 <tr><th colspan="2" class="tdH" align="center">LIC Branch Details</th></tr>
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
			 <td class="table">Branch Id</td>
			<td class="table">  <input maxlength="5" name="branch_id" id="branch_id" size="5" style="width: 63px" disabled="disabled" onkeypress="return numbersonly1(event,this)"  >(System Generated) </td>
			</tr>
			
			
			
			  <tr> <td style="width: 208px" class="table">Branch  Name</td>
			<td class="table">  
			<input maxlength="21" name="Branch_name" id="Branch_name" size="21"  > </td>
			</tr>
			  <tr> <td class="table">Address 1</td>
			<td class="table"><input maxlength="100" name="Add_1" id="Add_1" size="21" > </td>
			</tr> 
			
			  <tr> <td class="table">Address 2</td>
			<td class="table"><input maxlength="100" name="Add_2" id="Add_2" size="21" > </td>
			</tr> 
			
			  <tr> <td class="table">Address 3</td>
			<td class="table"><input maxlength="100" name="Add_3" id="Add_3" size="21" > </td>
			</tr> 
			   
         <tr class="table"><td>District</td>
            
            <td>
                             
                <select name="dist" id="dist" >
                <option>---Select District---</option>
               <%
                        // ResultSet rsss=null;
           
           try
           {
           ps=connection.prepareStatement("select district_code,district_name from com_mst_districts order by district_name");
            rs=ps.executeQuery();
            
            String strname="";          
            while(rs.next())
            {
              
               
                int strcode=rs.getInt("district_code");
                 strname=rs.getString("district_name");
                
                out.println("<option value='"+strcode+"'>"+strname+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
            
              
        %>
                
                </select>
                
            </td>
          </tr>
           <tr> <td class="table">Pincode</td>
			<td class="table"><input maxlength="6" name="Pincode" id="Pincode"  onkeypress="return numbersonly1(event,this)"  onchange ="checkcode(this.value)"> </td>
			</tr> 
			<tr> <td class="table">Remarks</td>
			<td class="table"><textarea name="Remarks" id="Remarks" rows="3" cols="30"></textarea>
			</td>
			</tr>
          <tr style=" background-color: rgb(181,195,246);">
<td colspan="2" align="center">

		
		
		 <input type="button" name="add" value="Add"  id="add" onclick="Add();">
		 <input type="button" style="display: none" name="update" value="Update"  id="update" onclick="Update();">
		 <input type="button" style="display: none" name="delete" value="Delete"   id="delete" onclick="Delete();">
		 <input type="button" name="clear" value="Clear All"  id="clear" onclick="clearAll();">
		 <input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"/></td>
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


      <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th >
              Select 
            </th>
           
            <th>
            Branch Name
            </th>
            <th>
          Address 1
            </th>
            <th>
          Address 2
            </th>
            <th>
          Address 3
            </th>
            <th>
           District
            </th>
           
           <th>
        Pincode
            </th> 
             <th>
        Remarks
            </th> 
          </tr>
          <tbody id="tb" class="table">

          </tbody>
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