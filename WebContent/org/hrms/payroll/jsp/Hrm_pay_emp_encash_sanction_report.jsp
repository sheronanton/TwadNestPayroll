<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,java.text.DateFormatSymbols" %>
<%@ page import ="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
<jsp:useBean id="types_obj" class="Servlets.HR.HR1.Payroll.Model.CommonModel" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
 <title>Surrender Sanction Details Updation</title>
<meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
<link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>

 <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
 

<script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
<script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>

</head>
<script type="text/javascript">
function getTransport() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;
}

function check(){
if(document.getElementById("eid").value=="" ||  document.getElementById("eid").length==0){
alert("Enter Employee Id");
return false;
}
if(document.getElementById("ename").value==0 ||  document.getElementById("ename").length==0)
{
alert("Enter Valid Employee Id");
return false;
}
else
return true;

}
function clearAll(){
document.getElementById("eid").value="";
document.getElementById("ename").value="";
document.getElementById("edesg").value="";
}

function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;
	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}
}
 function met2()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("eid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../Hrm_pay_emp_encash_sanction_report?cmd=employee&eid="+empn+"&txtOffId="+offid;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
              
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                                 
                if(flag=="failure")
                {
                 alert("Sorry! Employee ID Not Found");
                    clearAll();
                   
                   
                }
                else if(flag=="success")
                {
 
                   
                    document.getElementById("ename").value=responsee.getElementsByTagName("ename")[0].firstChild.nodeValue;
                   
                    document.getElementById("edesg").value=responsee.getElementsByTagName("edesg")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);                
                    //ExistDetails();
                   
                    
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}
 
</script>

<body>

 <%
 int  oid=0;
 String oname="";
 String off_date="";
   int acc_off_id=0;
 int year=0;
 int no_days=15;
 %>
 <%
   Calendar now = Calendar.getInstance();
  
  year=now.get(Calendar.YEAR);
 
 
 
 
        ResultSet rs=null;    
	    Connection con=null;
	    PreparedStatement ps=null;
	    ResultSet results=null;
	  try
	  {
	            LoadDriver driver = new LoadDriver();
 		con = driver.getConnection();   
	  }
	  catch(Exception e)
	  {
	    System.out.println("Exception in connection...."+e);
	  }
	  HttpSession session1=request.getSession(false);
	  UserProfile empProfile=(UserProfile)session1.getAttribute("UserProfile");
	      
	    System.out.println("user id::"+empProfile.getEmployeeId());
	    int empid=empProfile.getEmployeeId();
	  
 try
 {
        
         ps=con.prepareStatement("SELECT " +
"  * " +
"FROM " +
"  ( " +
"    SELECT " +
"      OFFICE_ID " +
"    FROM " +
"      HRM_EMP_CURRENT_POSTING " +
"    WHERE " +
"      EMPLOYEE_ID=? " +
"  ) " +
"  aa " +
"LEFT OUTER JOIN " +
"  ( " +
"    SELECT " +
"      OFFICE_ID, " +
"      TO_CHAR(DATE_OF_IMPLEMENT,'dd/mm/yyyy') AS DATE_OF_IMPLEMENT, " +
"      UPDATED_BY_USER_ID, " +
"      UPDATED_DATE, " +
"      PROCESS_FLOW_ID " +
"    FROM " +
"      HRM_LEAVE_ORGN_CFG " +
"    WHERE " +
"      process_flow_id='FR' " +
"  ) " +
"  bb " +
"ON " +
"  aa.OFFICE_ID=bb.OFFICE_ID"

 );
         ps.setInt(1,empid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oid=results.getInt("OFFICE_ID");
                  off_date=results.getString("DATE_OF_IMPLEMENT");
              }
         results.close();
         ps.close();
         ps=con.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
         results=ps.executeQuery();
              if(results.next()) 
              {
                 oname=results.getString("OFFICE_NAME");
              }  
     }
     catch(SQLException e)
 {
     System.out.println(e);
 }
 %>
 
 <form name="sls_details_updation" onsubmit="return check();" method="post" action="../../../../Hrm_pay_emp_encash_sanction_report">  
  <table cellspacing="2" cellpadding="2" width="70%" align="center" border="1" style="border-collapse: collapse">
  <tr><th colspan="2" class="tdH" align="center">Encashment Sanction Details Report</th></tr>
  <tr><th class="tdH" colspan="2" align="left">Office Details</th></tr>
  		  <tr >
            <td class="table">Office Id </td>
            <td >
           <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6"  readonly="readonly"/>
            
          </tr>
           <tr>
            <td class="table">Office Name </td>
            <td><input type="text" id="office_name" value="<%=oname%>"  readonly="readonly" style="width: 336px"/>
            <input type="hidden" name ="of_date" id="of_date" value="<%=off_date%>"/>
             </td>
          </tr>
          
          
                  <tr class="tdH" >
	<td colspan="2" >Accounting Details</td>
</tr>


<tr  class="table">
	<td align="left" >        Accounting Unit Code </td> 
	<td align="left"><select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1"  >
                   
                      <%
                      int unitid1=0;
                      String unitname1="";
                      try{
                        if(oid==5000)
                        {
                             //out.println("<option value="+0+">"+"-- Select Account Unit --"+"</option>");
                            //ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=?");
                            String getWing="select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,OFFICE_WING_SINO from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_OFFICE_ID=? and OFFICE_WING_SINO=(select OFFICE_WING_SINO from hrm_emp_current_wing where employee_id=? and office_id=?)";
                            ps=con.prepareStatement(getWing);
                            ps.setInt(1,oid);
                            ps.setInt(2,empid);
                            ps.setInt(3,oid);
                            rs=ps.executeQuery();
                          
                              if(rs.next())
                              {
                              unitid1=rs.getInt("ACCOUNTING_UNIT_ID");
                              out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+">"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                              System.out.println(".."+unitid1);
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
                                 unitid1=0;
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
                      
                      %>
                      </select> 
	<input type="hidden" name="formstat" value="Add"/>	</td>
</tr>
<tr  class="table">
	<td align="left" >Accounting For Office Code</td> 
	<td align="left" ><select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2" >
                      
                 
                      <%
                   
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
               
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                        acc_off_id=oid;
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
+"  (SELECT OFFICE_ID,OFFICE_NAME FROM COM_MST_OFFICES " 
+"  ) OFF " 
+"ON OFF.OFFICE_ID=ACC.ACCOUNTING_FOR_OFFICE_ID"
);
                        ps.setInt(1,unitid1);
                        rs=ps.executeQuery();
                        //out.println("<option value="+oid+">"+oname+"</option>");
                        int countoffice=0;      // used to load the bank details for the first office of combo box
                       
                            if(rs.next())
                            {
                              out.println("<option value="+rs.getString("ACCOUNTING_FOR_OFFICE_ID")+">"+rs.getString("OFFICE_NAME")+"</option>");                           
                               acc_off_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID")  ;
                                 System.out.println("acc_off_id : "+acc_off_id);      
                           
                            }
}
                    }    catch(Exception e)
                        {
                            System.out.println(e);
                        }
                
                %>
                    </select></td>
</tr>
          
<tr>
          <th colspan="2" align="left" style="background-color: rgb(181,195,246);"> Employee Details</th>
          </tr>
       <tr>
			 <td class="table">Employee Id</td>
			<td class="table">  <input maxlength="5" name="eid" id="eid" size="5" style="width: 63px"  onblur="met2();"  onkeypress="return  numbersonly1(event,this)"><img src="../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="servicepopupSR();"> </td>
			</tr>
			  <tr> <td style="width: 208px" class="table">Employee Name</td>
			<td class="table">  
			<input maxlength="21" name="ename" id="ename" size="21" value="" disabled="disabled"> </td>
			</tr>
			  <tr> <td class="table">Designation</td>
			<td class="table"><input maxlength="21" name="edesg" id="edesg" size="21" value="" disabled="disabled"> </td>
			</tr> 
         
	
 <tr class="tdH">
    <td  colspan="2">
           <div align="center"> 
               
             <select name="rtype" id="rtype" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                              <option value="html">HTML</option>
                             <option value="TXT">TEXT</option>
         </select> 
             
			<input type="submit" name="print" id="print" value="PRINT" />
         <input type="button" name="clear" id="clear" value="CLEAR ALL" onclick="clearAll();"/>
         <input type="button" name="CmdExit" value="EXIT" id="CmdExit" onclick="self.close();" align="middle">
			
			</div>
		</td>
	</tr>
</table>
</form>
</body>
</html>