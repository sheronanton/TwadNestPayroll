<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*, Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<html>
  <head>
  <title>Validation of  Quarters Allotment option  for employees</title>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
	
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <script type="text/javascript" src="../../../Library/scripts/before_calendar.js"></script>
    <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../script/Hrm_pay_quarters_allotment_validate.js"></script>
    
   <script>
   
       function Report(){
	//alert("Draft");

    var yer=document.OfficeSpecificReport.output.value;
    //alert(yer);
	document.OfficeSpecificReport.action="../../../../Hrm_pay_quarters_allotment_update?output="+yer;
    document.OfficeSpecificReport.method="POST";
    document.OfficeSpecificReport.submit();

}
   </script>
   
  
  </head>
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
    int acc_off_id=0;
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
        
        
             
//**************For Show the DBF file Values************-->

//Integer Curr_Year=new Date().getYear();

Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
ArrayList records=new ArrayList();
Integer no_of_fields=0;
%>
 
  <body onload="callServer('Get','null')">
  
  <form name="OfficeSpecificReport" id="OfficeSpecificReport"  >
      <div align="left">
        <table cellspacing="2" cellpadding="3" border="1" width="100%">
        <tr><th colspan="6" class="tdH" align="center">Validation of  Quarters Allotment option  for employees</th></tr><tr><th style=" background-color: rgb(181,195,246);" colspan="6" align="left"> Office Details</th></tr>
  		  <tr>
            <td class="table">Office Id</td>
            <td colspan="5" class="table"><input type="text" id="offid" name="offid" value="<%=oid%>"  disabled="disabled" size="4"> <input type="hidden" id="offids" name="offids" value="<%=oid%>"size="4"> 
            </td>
          </tr>
           <tr>
            <td class="table"> Office Name</td>
            <td colspan="5" class="table">
            <input type="text" maxlength="50" name="offname"  value="<%=oname%>" id="offname" disabled="disabled"></td>         
          </tr>
         
    <%   }catch(Exception e)
                        {
                            System.out.println(e);
                        }
                      %>
          


 
 <tr class="table">
           <td align="center"></td>
           <td align="right">
                Page&nbsp;Size&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" onchange="changepagesize()">
                  <option value="5">5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
           </td>
          </tr>
        </table>
         <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th >
              Select All <input type="checkbox" name="chkall" onclick="sellectall()"><br/>
              <a href="javascript:inverseselect()">Inverse Select</a>
            </th>
            <th>
            Employee ID
            </th>
            <th>
            Employee&nbsp;Name
            </th>
            <th>
            Designation
            </th>
          
           
          </tr>
          <tbody id="tb" class="table">

          </tbody>
        </table>
     
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="100%" >
 
   <tr class="tdH">
      <td>
       <table align="center"  cellspacing="3" cellpadding="2" border="0" width="100%" >
       <tr >
       <td width="30%">
          <div align="left"> <div id="divpre" style="display:none"></div> </div>
      </td>
       <td width="40%">
          <div align="center"><table border="0"><tr><td> <div id="divcmbpage" style="display:none" >
          Page&nbsp;&nbsp;<select name="cmbpage" id="cmbpage" onchange="changepage()"></select> <br></br><br>&nbsp;</br>
         &nbsp;&nbsp; 
          </div></td><td><div id="divpage"></div></td></tr></table> </div>
      </td>
      <td width="30%">
          <div align="right"> <div id="divnext" style="display:none"></div> </div>
      </td>
      </tr>
      </table>
      </tr>
      <tr class="tdH">
      <td >
          <div align="center">
     <input type="button" name="CmdValidate" value="Validate" id="CmdValidate"  onclick="callServer('Validate','null')" style="width: 85px"/>
        <input type="button" name="CmdClear" value="Clear All" id="CmdClear" onclick="clearAll()" style="width: 111px"/><input type="button" name="exit" value="Exit" id="exit" onclick="self.close()"><select name="output" id="output"><option value="pdf">PDF</option>
		<option value="excel">Excel</option>
		<option value="html">Html</option></select><input type="submit" name="Print" value="Report" id="Print" onclick="Report()">
         
      </div>
      </td>
      </tr>
     
      </table>
      </div>
    
    </form>
    
  </body>
</html>