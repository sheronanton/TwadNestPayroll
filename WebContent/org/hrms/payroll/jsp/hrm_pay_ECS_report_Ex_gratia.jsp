<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
  <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Pay Bill Details</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../../../../Library/scripts/checkDate.js"></script>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
    <script type="text/javascript" src="../scripts/selectOfficeAttached.js">  </script>
    <script type="text/javascript" src="../script/hrm_pay_ECS_report_Ex_gratia.js">  </script>
    <script type="text/javascript" src="../script/com_payroll_script.js"></script>
    <script>
function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
</script>
    <jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
    
  
    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>

	
	

 <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
	  a
     {
    	border:none;
    	}
    	img
    	{
    	border:none;
    	}
</style>







<script type="text/javascript">


function check()
{

	if(document.getElementById("pro_id").value=="")
	{
	alert("select process id");
	return false;
	}
	else if(document.getElementById("pay_bill_subgroup_id").selectedIndex==0)
	{
	alert("select Bank");
	return false;
	}
	else if(document.getElementById("empaccno_length").value=="")
	{
	alert("Enter Employee A/C No length " );
	return false;
	}
	else if(document.getElementById("empaccno_order").value=="")
	{
	alert("Select Employee A/C No Order " );
	return false;
	}
	else if(document.getElementById("empname_length").value=="")
	{
	alert("Enter Employee Name length " );
	return false;
	}
	else if(document.getElementById("empname_order").value=="")
	{
	alert("Select Employee Name Order " );
	return false;
	}
	else if(document.getElementById("empamount_length").value=="")
	{
	alert("Enter Employee ECS Amount length " );
	return false;
	}
	else if(document.getElementById("empamount_order").value=="")
	{
	alert("Select Employee A/C No Order " );
	return false;
	}
	else 
	{
	var i=0;
	i=Integer.parseInt(i);
		
			if(document.getElementById("empcode").checked==true)
			{
				if(document.getElementById("empcode_length").value=="")
				{
					alert("Enter Employee Code length " );
					i=0;
					return false;
				}
				else if(document.getElementById("empcode_order").value=="")
				{
					alert("Select Employee Code Order " );
					i=0;
					return false;
				}
				else
				{
					i=i+1;
				}
				
			}
					
			if(document.getElementById("bankname").checked==true)
			{
				if(document.getElementById("bankname_length").value=="")
				{
					alert("Enter Bank Name length " );
					i=0;
					return false;
				}
				else if(document.getElementById("bankname_order").value=="")
				{
					alert("Select Bank Name Order " );
					i=0;
					return false;
				}
				else
				{
					i=i+1;
				}
				
			
			}
			else if(document.getElementById("branchname").checked==true)
			{
				if(document.getElementById("branchname_length").value=="")
				{
					alert("Enter Branch Name length " );
					i=0;
					return false;
				}
				else if(document.getElementById("branchname_order").value=="")
				{
					alert("Select Branch Name Order " );
					i=0;
					return false;
				}
				else
				{
					i=i+1;
				}
							
			}
				
		
		if(i==0)
		{
			return false;
		}
		else
		{		
		return true;
		}
	}
}

	

 </script>
  </head>
  <body id="bodyid" onload="loadMonth();">
  <form name="salary_details" method="POST" action="../../../../hrm_pay_ECS_report_Ex_gratia" onsubmit="return check();">

       <%
  
    Connection con=null;
    ResultSet rs=null;
    ResultSet rs2=null;
    
    Statement st=null;
    PreparedStatement ps=null;
    PreparedStatement ps1=null;
    
    Connection connection=null;
    ResultSet results=null;
    ResultSet results1=null;
    ResultSet results2=null;
  try
  {
            ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
            Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  %>
  
      <!-- OFFICE DETAILS -->
      <% 


    HttpSession session=request.getSession(false);
    UserProfile 
empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    String user_id="twad"+empid;
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oname1="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid="",ounitname=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=con.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
			oname1=results.getString("OFFICE_NAME");
                 
                 }
            results.close();
            ps.close();
            ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");   
                     ps.setInt(1,oid);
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
            
             ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where accounting_unit_id not in('999','5','6') and ACCOUNTING_UNIT_OFFICE_ID=?" );
            ps.setInt(1,oid);
            results=ps.executeQuery();
                 if(results.next())
                 {
                    oname=results.getString("ACCOUNTING_UNIT_ID");
               ounitname=results.getString("ACCOUNTING_UNIT_NAME");
                   
                   
                  }
            results.close();
            ps.close();
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
        
        
               
   
   %>
   <!--**************For Show the DBF file Values************-->
<%
//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);

Integer no_of_fields=0;
int accId=0,Ac_mnth=0,Ac_year=0,officeId=0;
String file_type="";

if(request.getParameter("unit_name")!=null)
accId=Integer.parseInt(request.getParameter("unit_name"));
if(request.getParameter("ac_month")!=null)
Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
if(request.getParameter("ac_year")!=null)
Ac_year=Integer.parseInt(request.getParameter("ac_year"));
if(request.getParameter("file_type")!=null)
file_type=request.getParameter("file_type");

if(request.getParameter("ac_month")!=null)
    officeId=Integer.parseInt(request.getParameter("txtOffId"));
System.out.println("accId"+accId+"offId"+officeId+"month"+Ac_mnth+"year"+Ac_year);


String acMonth=(String)session.getAttribute("acmonth");
String acYear=(String)session.getAttribute("acyear");
String unit=(String)session.getAttribute("unit");
if(acMonth!=null){
	%>
	<script type="text/javascript">

	
function seltest(){
	
	
	yearlen=document.salary_details.ac_year.length;
	monthlen=document.salary_details.ac_month.length;
	for(i=0;i<yearlen;i++)
	{
		if(document.salary_details.ac_year[i].value=='<%=acYear%>')
		{
			document.salary_details.ac_year[i].selected='selected';
		}
	}

	for(i=0;i<monthlen;i++)
	{
		if(document.salary_details.ac_month[i].value=='<%=acMonth%>')
		{
			document.salary_details.ac_month[i].selected='selected';
		}
	}
	getAccountUnit();
	len=document.salary_details.unit_name.length;
	alert(len);
	for(i=0;i<len;i++)
	{
		if(document.salary_details.unit_name[i].value=='<%=unit%>')
		{
			document.salary_details.unit_name[i].selected='selected';
		}
	}

	
	
	
}
	
	
	
	</script>
<%}
//session.setAttribute("acmonth",null);
//session.setAttribute("acyear",null);
//session.setAttribute("unit",null);
%>
    
     
        <table cellspacing="3" cellpadding="2" border="1" width="80%" align="center">
          <tr class="tdH">
            <td colspan="2">
              <center>
               <strong>Ex Gratia - ECS Report Generation </strong></center>
            </td>
          </tr>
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
                       value="<%=oid%>" size="6" class="disab"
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
                       value="<%=oname1%>" maxlength="30" size="43" class="disab"
                       readonly="readonly"/>
              </div>
            </td>
          </tr>
           <tr class="tdH">
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left">Accounting Unit Code </td> 
	<td align="left" ><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                 
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=3 and  ACCOUNTING_UNIT_OFFICE_ID=? ";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                            //ps.setInt(2,empid);
                           // ps.setInt(3,oid);
                            rs=ps.executeQuery();
                          
                              if(rs.next())
                              {
                              out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+">"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+rs.getInt("ACCOUNTING_UNIT_ID"));
                              System.out.println(".."+rs.getString("ACCOUNTING_UNIT_NAME"));
                              System.out.println(".."+rs.getInt("OFFICE_WING_SINO"));
                              }
                          System.out.println(oid+" "+oname);
                          ps.close();
                          rs.close();
                          }
                              else
                              {
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?");
                                ps.setInt(1,oid);
                                rs=ps.executeQuery();
                                 if(rs.next())
                                    unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                ps.close();
                                rs.close();
                                ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=?");
                                ps.setInt(1,unitid1);
                                rs=ps.executeQuery();
                                  if(rs.next())
                                  {
                                  System.out.println(rs.getInt("ACCOUNTING_UNIT_ID"));
                                  unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                                  unitname1=rs.getString("ACCOUNTING_UNIT_NAME");
                                  //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                                  out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+" >"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                                  }
                                  
                                  ps.close();
                                  rs.close();
                                  }
                          }
                      catch(Exception e)
                        {
                            System.out.println(e);
                        }
                      %>
                      </select> 
		</td>
</tr>
<tr  class="table">
	<td align="left" >Accounting For Office Code</td> 
	<td align="left"><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
	            
                      <%
                    try{
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                    }
                    else
                    { ps=con.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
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
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(rs.next())
                            {
                              out.println("<option value="+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+">"+rs.getString("OFFICE_NAME")+"</option>");                           
                              
                           
                           
                            }
}
                    
                } 
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                finally
                {
                
                }  
                %>
                    </select></td>
</tr>
          
          <tr class="tdH">
            <td colspan="2">
            </td>
          </tr>
            <tr class="table">
            <td align="left">Salary Year &amp; Month
            </td>
            <td align="left">
              
                 <input type="text" name="eff_year" id="eff_year" value="<%=Curr_Year %>" maxlength="4" size="5" onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" onchange="loadMonth()"/>
                <select name="eff_month" id="eff_month" onchange="getPayProcess();">
             
              
                </select>
            </td>
          </tr>
           <tr  class="table">
	<td align="left" > Pay Bill Group</td> 
	<td align="left">
		<select id="pay_bill_group_id" name="pay_bill_group_id"   >
             
                <%
              try
              {
              
                if(oid==5000)
                {
                 String sql="SELECT a.pay_bill_group_id, " 
									+"  pay_bill_group_desc " 
									+"FROM " 
									+"  (SELECT Pay_Bill_Group_Id, " 
									+"    Office_Id, " 
									+"    User_Id " 
									+"  FROM Hrm_Pay_User_Auth_Mst " 
									+"  WHERE User_Id=? " 
									+"  AND Office_Id=? " 
									+"  )a " 
									+"LEFT OUTER JOIN " 
									+"  (SELECT PAY_BILL_GROUP_ID, " 
									+"    PAY_BILL_GROUP_DESC " 
									+"  FROM HRM_PAY_BILL_GROUP_MST " 
									+"  WHERE OFFICE_ID       =? " 
									
									+"  )b " 
									+"ON a. pay_bill_group_id=b.pay_bill_group_id";
                         
                         PreparedStatement   pss1=con.prepareStatement(sql);
                            pss1.setString(1,user_id);
                            pss1.setInt(2,oid);
	                        pss1.setInt(3,oid);
	                       
	                       ResultSet rs1=pss1.executeQuery();
                         while(rs1.next())
                        {
                              System.out.println(" pay bill group "+rs1.getString("PAY_BILL_GROUP_DESC"));
                              out.println("<option value="+rs1.getString("PAY_BILL_GROUP_ID")+">"+rs1.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                
                }
                else{        

                 st=con.createStatement();
                 rs=st.executeQuery("SELECT OFFICE_ID,  PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST where office_id="+oid);
                 while(rs.next())
                 {
                   String pay_bill_group=rs.getString("PAY_BILL_GROUP_ID");
                    
                          
                         out.println("<option value='"+pay_bill_group+"'>"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");
           
                            }
                 rs.close();
              }
              }
              catch(Exception e)
              {
                    System.out.println("Err2:"+e.getMessage());
              }              
            %>
              
              
            </select>  
                         
	</td>
</tr>
<tr class="table">
            <td >
              <div align="left">
          Pay Bill Process ID
              </div>
            </td>
            <td >
              <div align="left">
            
             <select id="pro_id" name="pro_id"  >
             
            </select>
              </div>
            </td>
          </tr>



          <tr  class="table" >
	<td align="left" >Bank</td> 
	<td align="left">
		<select id="pay_bill_subgroup_id" name="pay_bill_subgroup_id" >
         <option value="null">-- Select Bank --</option>
             
                <%
              try
              {
              
               
                 String sql="SELECT mst.bank_id AS bank_id, " +
"  BANK_NAME " +
"FROM " +
"  (SELECT BANK_ID FROM HRM_PAY_LOCAL_BANK_MST WHERE accounting_unit_id="+unitid1+" " +
"  )mst " +
"LEFT OUTER JOIN " +
"  (SELECT bank_id,BANK_NAME FROM HRM_PAY_GLOBAL_BANK_MST " +
"  )bank " +
"ON bank.bank_id = mst.bank_id";
                         
                         PreparedStatement   pss1=con.prepareStatement(sql);
                        
	                       
	                       ResultSet rs1=pss1.executeQuery();
                         while(rs1.next())
                        {
                              System.out.println(" pay bill group "+rs1.getString("BANK_NAME"));
                              out.println("<option value="+rs1.getInt("bank_id")+">"+rs1.getString("BANK_NAME")+"</option>");                           
                            
                        }
                
                  

               
                 rs.close();
  
              }
              catch(Exception e)
              {
                    System.out.println("Err2:"+e.getMessage());
              }              
            %>
              
              
        </select>  
	</td>
</tr>
<tr class="tdH">
<td colspan="2">ECS Format</td>
</tr>
<tr><td colspan="2"><table width="100%" border="1"> 
<tr class="tdH">
<td width="60%" align="center" >Column Details</td>
<td width="20%" align="center" >Column Length</td>
<td width="20%" align="center" >Column Order No</td>


</tr>
<tr class="table">
            <td><input value="empaccno" type="checkbox" name="columndetails"  id="empaccno" onclick="enable('empaccno')" checked disabled="disabled" >Employee Bank A/C No</td>
            <td align="center"><input type="text" name="empaccno_length"  id="empaccno_length" size="4" maxlength="2"  onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="empaccno_order" name="empaccno_order"  >
            	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          
          <tr class="table">
            <td><input type="checkbox" value="empname" type="checkbox" name="columndetails" id="empname" onclick="enable('empname')" checked disabled="disabled"  >Employee Name</td>
            <td align="center"><input type="text" name="empname_length"  id="empname_length" size="4" maxlength="2"  onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="empname_order" name="empname_order"  >
             	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          <tr class="table">
            <td><input type="checkbox" value="empamount" type="checkbox" name="columndetails" id="empamount" onclick="enable('empamount')" checked disabled="disabled" >Employee ECS Amount</td>
            <td align="center"><input type="text" name="empamount_length"  id="empamount_length" size="4" maxlength="2"  onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="empamount_order" name="empamount_order" >
             	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          <tr class="table">
            <td><input type="checkbox" value="empcode" type="checkbox" name="columndetails" id="empcode" onclick="enable('empcode')" >Employee Code</td>
            <td align="center"><input type="text" name="empcode_length"  id="empcode_length" size="4" maxlength="2" readonly="readonly" onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="empcode_order" name="empcode_order"  disabled="disabled">
             	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          <tr class="table">
            <td><input type="checkbox" value="bankname" type="checkbox" name="columndetails" id="bankname" onclick="enable('bankname')" >Bank Name</td>
            <td align="center"><input type="text" name="bankname_length"  id="bankname_length" size="4" maxlength="2" readonly="readonly" onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="bankname_order" name="bankname_order"  disabled="disabled">
             	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          <tr class="table">
            <td><input type="checkbox" value="branchname" type="checkbox" name="columndetails" id="branchname" onclick="enable('branchname')" >Branch Name</td>
            <td align="center"><input type="text" name="branchname_length"  id="branchname_length" size="4" maxlength="2" readonly="readonly" onkeypress="return numbersonly1(event,this)" onblur="killChars(this);stripQuotes(this);" /></td>
            <td align="center"><select id="branchname_order" name="branchname_order"  disabled="disabled">
             	<option value="">Order No</option>
             	<option value="1">1</option>
             	<option value="2">2</option>
             	<option value="3">3</option>
             	<option value="4">4</option>
             	<option value="5">5</option>
             	<option value="6">6</option>
            </select>        
            </td>
          </tr>
          </table></td></tr>
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
               <select name="output" id="output" style="width: 100px">
                            
                              <option value="EXCEL">EXCEL</option>                             
                             <option value="TXT">TEXT - Format-I</option>
                             <option value="TXTB">TEXT - Format-II</option>
         </select> 
         <input type="submit" name="view" id="view" value="Download" />
         <input type="button" name="clear" id="clear" value="CLEAR ALL" onclick="location.reload(true);"/>
         <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="Exit()" align="middle">
              </div>
            </td>
          </tr>
        </table>
        

        
        
        
        
        
        
 
  
    </form></body>
</html>
