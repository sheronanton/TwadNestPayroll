<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html> 
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
     <title>Recover_Schedule_generation for closed office</title>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <style type="text/css">
    
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../HR/HR1/EmployeeMaster/scripts/CalendarControl.js"></script>
	  <script type="text/javascript"
	src="../script/Recovery_Schedule_generate_closed_off.js"></script>
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>
	<script type="text/javascript">
	function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }
 
	</script>
  </head>
 <body id="bodyid" onload="loadMonth();">
 <br></br> 
  <form name="recovery_schedule_cl_off" id="recovery_schedule_cl_off" action="../../../../Recovery_Schedule_Generation_closed_off">
      <%
      int Curr_Year=0;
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
  
  //**************To Show the Impound Types************
      //-- OFFICE DETAILS -->  
    ArrayList unitid=new ArrayList();
    ArrayList unitname=new ArrayList();
    ArrayList fin_year_lst=new ArrayList();
    //fin_year_lst=r.getSlipYear_temp();
    HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
  
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year +con);
  
    try
    {
           
          String sqls ="SELECT A.OFFICE_ID, " +
				"  OFFICE_OLD_CODE " +
				" FROM " +
				"  (SELECT OFFICE_ID FROM HRM_EMP_CURRENT_POSTING WHERE EMPLOYEE_ID="+empid+" " +
				"  )A " +
				" LEFT OUTER JOIN " +
				"  (SELECT OFFICE_ID,OFFICE_OLD_CODE FROM com_mst_offices " +
				"  )B " +
				" ON A.OFFICE_ID=B.OFFICE_ID";
            ps=con.prepareStatement(sqls);
            //ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_OLD_CODE");
                 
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
        
        
             
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
 Curr_Year=calen.get(Calendar.YEAR);
ArrayList records=new ArrayList();
Integer no_of_fields=0;
%>
 
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Recovery Schedule Generation for Closed Office</strong>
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
              <div align="left">Closed Office ID</div>
            </td>
            <td colspan="3">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Closed Office Name</div>
            </td>
            <td colspan="3">
              <div align="left">
                <input type="text" name="txtOffName" id="txtOffName"
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
        
          
          

            <tr class="tdH">
	<td colspan="5" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2">        Accounting Unit Code </td> 
	<td align="left" colspan="3"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                           System.out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=? and ACCOUNTING_UNIT_ID=3";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                         //   ps.setInt(2,empid);
                   //         ps.setInt(3,oid);
                            rs=ps.executeQuery();
                          
                              if(rs.next())
                              {
                              System.out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+">"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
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
	<input type="hidden" name="formstat" value="Add"/>	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Accounting For Office Code</td> 
	<td align="left" colspan="3"><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                    }
                    else
                    {
                        ps=con.prepareStatement("SELECT ACCOUNTING_FOR_OFFICE_ID, " 
+"  OFFICE_NAME " 
+"FROM " 
+"  (SELECT ACCOUNTING_UNIT_ID, " 
+"    ACCOUNTING_FOR_OFFICE_ID " 
+"  FROM FAS_MST_ACCT_UNIT_OFFICES " 
+"  WHERE ACCOUNTING_UNIT_ID=? " 
+"  ) ACC " 
+"JOIN " 
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES  WHERE OFFICE_STATUS_ID='NC'" 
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
                rs.close();
                ps.close();
                }  
                %>
                    </select></td>
</tr>

            <tr class="tdH">
	<td colspan="5" ></td>
</tr>


<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Salary Year &amp; Month</div>
            </td>
            <td colspan="3">
             
              
                <input type="text"  name="syear" id="syear" onchange="loadMonth();" value="<% out.println(Curr_Year); %>" maxlength="4" size=5/>&nbsp;&nbsp;&nbsp;
            <select id="smonth" name="smonth"   onchange=" payprocessid1();">
              <option value="">--Select Month--</option>
            </select>
                
              
            </td>
          </tr>






 <tr class="tdH">
	<td colspan="5" >Pay Bill Details</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Pay Bill Group ID</td> 
	<td align="left" colspan="3">
		<select id="pay_bill_group_id" name="pay_bill_group_id" onchange=" payprocessid1()">
            
                <%
                 System.out.println("here");
                  HttpSession session=request.getSession(false);
                   UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    Statement stmt=con.createStatement();
    int empid=empProfile.getEmployeeId();
    String user_id="twad"+empid;
    int  officeid=0,unit_id=0,i=0;
                
    try
    {
             
              ResultSet results=null;
           
            ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    officeid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
            ps.close();
          
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
                 System.out.println("Office_id"+officeid);
              try
              {
              
                  if(officeid==5000)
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
                         
                            ps=con.prepareStatement(sql);
                            ps.setString(1,user_id);
                            ps.setInt(2,officeid);
	                        ps.setInt(3,officeid);
	                      
	                        rs=ps.executeQuery();
                         while(rs.next())
                        {
                            
                              out.println("<option value="+rs.getString("PAY_BILL_GROUP_ID")+">"+rs.getString("PAY_BILL_GROUP_DESC")+"</option>");                           
                            
                        }
                  
                  
                  }
                  else
                  {
              
              
                 rs=stmt.executeQuery("SELECT OFFICE_ID,  PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST where office_id="+officeid);
                 while(rs.next())
                 {
                    String pay_bill_group=rs.getString("PAY_BILL_GROUP_ID");
                    String desc=rs.getString("PAY_BILL_GROUP_DESC");
                    
                          
                         out.println("<option value='"+pay_bill_group+"' selected>"+desc+"</option>");
                       
                  
                        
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
<tr  class="table">
	<td align="left" colspan="2"> Pay Process ID</td> 
	<td align="left" colspan="3">
		<select id="pay_process_id" name="pay_process_id"  >
       
            </select>  
                         
	</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2">Recovery Code</td> 
	<td align="left" colspan="3">
		<select id="recovery_code" name="recovery_code"  >
              <option value="">--Select Recovery Code--</option>
              <%
                try
              {
              
               //Statement stmt=con.createStatement();
                 rs=stmt.executeQuery("SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_TYPE_ID='D'");
                 while(rs.next())
                 {
                    String pay_element_id=rs.getString("PAY_ELEMENT_ID");
                    String pay_element_name=rs.getString("PAY_ELEMENT_NAME");
                   
                        out.println("<option value='"+pay_element_id+"'>"+pay_element_name+"</option>");
                  
                        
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
<tr  class="table">
	<td align="left" colspan="2"> Report Type</td> 
	<td align="left" colspan="3">
		<select id="cmbreporttype" name="cmbreporttype"  >
              <option value="PDF">Pdf</option>  
               <option value="Excel">Excel</option>  
                <option value="HTML">Html</option>  
            </select>  
                         
	</td>
</tr>
<tr><td colspan="6">
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" class="table">    
   
  
  
   
   <tr class="tdH"><td align="center" colspan="2"><input type="submit" name="CmdAdd"
			value="Generate" id="CmdAdd" onclick="return nullcheck()"> <input
			type="reset" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="" > <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" >
		
</td>
</tr>

</table>
</td>
</tr>
</table>
<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="90%" align="center" class="table">    
</table>
</form>
  
       <%
       try{
    	   String msg=request.getParameter("msg");
    	   System.out.println("msg="+msg);
    	   if(msg.equalsIgnoreCase("niljasper")){
    		   out.println("<script language='javascript'>alert('Report not found the Source');</script>");
    	   }
    	   else if(msg.equalsIgnoreCase("server")){
    		   out.println("<script language='javascript'>alert('Server not Response');</script>");
    	   }
       }
       catch(Exception e){
    	   
       }
       
       %>




      
       </body>
       </html>   
