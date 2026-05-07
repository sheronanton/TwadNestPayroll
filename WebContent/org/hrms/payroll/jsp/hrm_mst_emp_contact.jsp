<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,java.sql.*, Servlets.Security.classes.UserProfile"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Deputation Employee Details</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
  <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
  <script type="text/javascript" src="../script/hrm_mst_emp_contact.js"></script>
</head>

<body  onload="clear()">



<%
  Connection connection=null;
    PreparedStatement statement=null,Pstatement=null;
    
     ResultSet rset=null,rset1=null;
	String empid="";
	String name="",pref="",intial="";
     HttpSession user_session=null;
      int emp_code=0;
	 String present_res_address1="",present_res_address2="",present_res_address3="";
	  int  present_res_pincode=0;
     int present_res_district_code=0;
     String present_res_phone="0";
     String permanent_res_address1="";
                           String permanent_res_address2="";
                           String permanent_res_address3="";
                           int permanent_res_pincode=0;
                          int  permanent_res_district_code=0;
                           String contact_phone_no="";
                         long contact_cell_no=0;
                          String  email_addr="";
  		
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
	                           
	                      //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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

	              statement=connection.prepareStatement("select EMPLOYEE_NAME,EMPLOYEE_INITIAL,EMPLOYEE_PREFIX from HRM_MST_EMPLOYEES where EMPLOYEE_ID="+emp_code);
	              Pstatement=connection.prepareStatement("select ec.present_res_address1,ec.present_res_address2,ec.present_res_address3,ec.present_res_pincode,ec.present_res_district_code,ec.present_res_phone,ec.permanent_res_address1,ec.permanent_res_address2,ec.permanent_res_address3,ec.permanent_res_pincode,ec.permanent_res_district_code,ec.contact_phone_no,ec.contact_cell_no,ec.email_addr from hrm_mst_emp_contact_info ec where ec.employee_id='"+emp_code+"'");
	                //connection.clearWarnings();
	            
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

  
 %>
 
 <form id="hrm_mst_emp_contact" name="hrm_mst_emp_contact" method="get">
 <table cellspacing="3" cellpadding="2" border="1" width="70%" align="center"><tr><th colspan="2" class="tdH"> Employee Contact Information</th></tr>
  		<%
  		try{
  		
  		 rset=statement.executeQuery();
  		 if(rset.next())
  		 {
  		 name= rset.getString("EMPLOYEE_NAME");
  		 intial=rset.getString("EMPLOYEE_INITIAL");
  		 pref=rset.getString("EMPLOYEE_PREFIX");
  		 }
  		 System.out.println(name+""+intial+""+pref);
  		rset1= Pstatement.executeQuery();
  		
  		if(rset1.next())
  		{
  		
  							 present_res_address1=rset1.getString("present_res_address1");      
                            present_res_address2=rset1.getString("present_res_address2");                
                            present_res_address3=rset1.getString("present_res_address3");
                           
                            present_res_pincode=rset1.getInt("present_res_pincode");
                            
                            present_res_district_code=rset1.getInt("present_res_district_code");
                            present_res_phone=rset1.getString("present_res_phone");
                            permanent_res_address1=rset1.getString("permanent_res_address1");
                            permanent_res_address2=rset1.getString("permanent_res_address2");
                            permanent_res_address3=rset1.getString("permanent_res_address3");
                            permanent_res_pincode=rset1.getInt("permanent_res_pincode");
                            permanent_res_district_code=rset1.getInt("permanent_res_district_code");
                            contact_phone_no=rset1.getString("contact_phone_no");
                            contact_cell_no=rset1.getLong("contact_cell_no");
                            email_addr=rset1.getString("email_addr");
  		
  		
  		}
  		 
  		 
  		 
  		 }
  		 catch(Exception e)
  		 {
  		 System.out.println(e);
  		 }
  		 %>
  		 
  		  <tr>
            <td class="table">Employee Id</td>
            <td><input type="text" id="empid" name="empid" value="<%=emp_code%>" name="id" disabled="disabled" size="4"> 
            
            </td>
          </tr>
           <tr>
            <td class="table"> Name</td>
            <td style="width: 374px">  <Input type="text" size="3" disabled="disabled" value="<%=pref%>" name="name_prf" id="name_prf">
            &nbsp;&nbsp;<input type="text" id="name_initial"  value="<%=intial%>" name="name_initial" disabled="disabled" size="6">&nbsp;&nbsp;
            <input type="text" maxlength="50" name="name"  value="<%=name%>" id="name" disabled="disabled"></td>         
          </tr>
          <tr>
          <th colspan="2" class="tdH"> Present Residential Address</th>
          </tr>
          
			<tr>
			 <td>Address 1</td>
			<td>  <input maxlength="30" name="Adrs1" size="30" value="<%=present_res_address1 %>"> </td>
			</tr>
			 
			  
			  <tr> <td>Address 2</td>
			<td>  
			<input maxlength="30" name="Adrs2" size="30" value="<%=present_res_address2 %>"> </td>
			</tr>
		
			  <tr> <td>Address 3</td>
			<td><input maxlength="30" name="Adrs3" size="30" value="<%=present_res_address3 %>"> </td>
			</tr>
			  
			  <tr> <td>Pin code</td>
			<td> 
			
			<input maxlength="7" name="pin" size="7" style="width: 129px" onkeypress="return isNumberKey(event);" value="<%=present_res_pincode %>">
			
			
		
			</td>
			</tr>
			  
			
					 <tr> 
			    <td style="width: 112px">Phone</td>
				<td>  <input maxlength="15" name="phone" id="phone" onkeypress="return isNumberKey(event);" size="15" style="width: 140px" value="<%=present_res_phone %>"> </td>
				</tr>
			    <tr>
          <th colspan="2" class="tdH"> Permanent Residential Address</th>
          </tr>
          
			<tr>
			 <td>Address 1</td>
			<td>  <input maxlength="30" name="PerAdrs1" size="30" value="<%=permanent_res_address1 %>"> </td>
			</tr>
			 
			  
			  <tr> <td>Address 2</td>
			<td>  
			<input maxlength="30" name="PerAdrs2" size="30" value="<%=permanent_res_address2 %>"> </td>
			</tr>
		
			  <tr> <td>Address 3</td>
			<td><input maxlength="30" name="PerAdrs3" size="30" value="<%=permanent_res_address3 %>"> </td>
			</tr>
			  
			  <tr> <td>Pin code</td>
			<td> <input maxlength="7" name="PerPin" size="7" style="width: 129px" onkeypress="return isNumberKey(event);" value="<%=permanent_res_pincode %>"> </td>
			</tr>
			  
			
				
			 <tr> 
			    <td style="width: 112px">Phone</td>
				<td>  <input maxlength="15" name="Perphone" onkeypress="return isNumberKey(event);"  id="Perphone" size="15" style="width: 149px" value="<%=contact_phone_no %>"> </td>
				</tr>
			<tr> 
			    <td style="width: 112px">Mobile</td>
				<td>  <input maxlength="10" name="Mob" onkeypress="return isNumberKey(event);" size="10" style="width: 129px" value="<%=contact_cell_no %>"> </td>
			</tr>
			<tr> <td>Email Id</td>
			<td><input maxlength="60" name="email" size="60" value="<%=email_addr %>"> </td>
			</tr>
			  <tr> 
            <td class="table" colspan="2" align="center"> <input type="hidden" maxlength="7" name="disct" size="7" style="width: 129px" onkeypress="return isNumberKey(event);" value="0"> 
   <input type="button" name="Submit" id="Submit" value="Submit" onclick="return call_insert_server('insert');">
            	<input type="hidden" maxlength="7" name="PerDisct" size="7" style="width: 129px" onkeypress="return isNumberKey(event);" value="0"/> <input type="button" name="Cancel" id="Cancel" value="Cancel" onclick="self.close()">
            </td>
          </tr>         
  </table>
  </form>
  <br>

</body>
</html>