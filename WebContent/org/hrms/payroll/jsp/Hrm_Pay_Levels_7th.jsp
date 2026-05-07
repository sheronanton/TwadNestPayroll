<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver" %>
 
<html> 
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Level of Pay Master</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

 
	
	  <script type="text/javascript"
	src="../script/Hrm_Pay_Levels_7th.js"></script>
	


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
	
	
	
	<style>
.parentDisable
{
z-index:999;
width:100%;
height:100%;
display:none;
position:absolute;
top:0;
left:0;
background-color: #E8F2FC;
color: #E8F2FC;
opacity: .9;
filter: alpha(opacity=50);
}
#popup
{
width:300;
height:200;
position:absolute;
top:50%;
left:50%;
color: #000;
background-color: #E8F2FC;

}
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
function generatepdf(){
	
	   var reportType=document.getElementById("output").value;
       url="../../../../Hrm_Pay_Levels_7th?reportType="+ reportType;
       document.Hrm_Pay_Levels_7th.action=url;
       document.Hrm_Pay_Levels_7th.method="POST";
       document.Hrm_Pay_Levels_7th.submit();
}
</script>
  </head>
 <body onload="getPayLevelDet()">
 <br></br>
  
  <form name="Hrm_Pay_Levels_7th" id="Hrm_Pay_Levels_7th" method="get" >
      <%
            Calendar calen=Calendar.getInstance();
int Curr_Year=calen.get(Calendar.YEAR);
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
  
 
    HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int acc_off_id=0;
    String user_id="twad"+empid;
    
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
        
        


%>
 
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Level of Pay Master</strong>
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
              <div align="left">Office ID</div>
            </td>
            <td colspan="3">
              <div align="left" >
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td colspan="2">
              <div align="left">Office Name</div>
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
                              acc_off_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID");
                            }
}
                 }   
                 catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
                %>
                    </select></td>
</tr>

            <tr class="tdH">
	<td colspan="5" > Pay Level Details</td>
</tr>


<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Pay Level Id</div>
            </td>
            <td colspan="3">
             
              
                <input type="text"  name="pay_level_id" id="pay_level_id"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
           
              
            </td>
          </tr>
          <tr  class="table">
	<td align="left" colspan="2">Pay Level Minimum</td> 
	<td align="left" colspan="3">
	<input type="text"  name="pay_level_min" id="pay_level_min"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
	</td>
</tr>
   <tr  class="table">
	<td align="left" colspan="2">Pay Level Maximum</td> 
	<td align="left" colspan="3">
	<input type="text"  name="pay_level_max" id="pay_level_max"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
	</td>
</tr>
 <tr  class="table">
	<td align="left" colspan="2">Grade Pay</td> 
	<td align="left" colspan="3">
	<input type="text"  name="Ex_grade_pay" id="Ex_grade_pay"  maxlength="10" size=10 onkeypress="return numbersonly1(event,this);"/>&nbsp;&nbsp;&nbsp;
	</td>
</tr>

<tr class="table">
            <td colspan="2">
              <div align="left">
          Pay Band Details
              </div>
            </td>
            <td colspan="3">
              <div align="left">
            
             <select id="pay_band" name="pay_band"  >
             <option value="0"  >--Select Pay Band--</option>
              <%
              
              String sql="";
              String payCode=null;
              String payBand=null;
               
                sql="select pay_band_code,start_basic || '-' || end_basic as pay_deatils  from hrm_pay_band_mst order by pay_band_code";
                ps=con.prepareStatement(sql);
                rs=ps.executeQuery();
                while(rs.next()){
	                payCode=rs.getString("pay_band_code");
	                payBand=rs.getString("pay_deatils");
	                out.print("<option value="+payCode+">"+payBand+"</option>");
                }
                
               %>
            </select>
              </div>
            </td>
          </tr>
          
<tr class="table">
            <td colspan="2">
              <div align="left">
          Post Group
              </div>
            </td>
            <td colspan="3">
              <div align="left">
            
             <select id="post_group" name="post_group"  >
             <option value="0"  >--Select Post Group--</option>
             <option value="D">D</option>
             <option value="C">C</option>
             <option value="B">B</option>
             <option value="A">A</option>
             </select>
             </div>
             </td>
             
            </tr>

  </table>
          

      
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">


      <tr style=" background-color: rgb(181,195,246);" >
      <td >
          <div align="center">
      <input type="button" name="CmdAdd" value="Add " id="CmdAdd"  onclick="callServer('Add')"/>
      <input type="button" name="CmdUpd" value="Update " id="CmdUpd" style="display:none"  onclick="callServer('Update')"/>
      <input type="button" name="CmdVal" value="Validate " id="CmdVal" style="display:none"  onclick="callServer('Validate')"/>
      <input type="button" name="CmdDel" value="Delete " id="CmdDel" style="display:none"  onclick="callServer('Delete')"/>
        <input type="button" name="CmdClear" value="Clear" id="CmdClear" onclick="clearall()" />
         <input type="button" name="CmdExit"
			value="Exit" id="CmdExit" onclick="self.close()"/>
			
      </div>
      </td>
      </tr>
     
      </table>
      
      
           
    <table cellspacing="3" cellpadding="2" border="1" width="90%" 
             align="center" style="border-collapse: collapse" >
		<tr style=" background-color: rgb(181,195,246);">
          <td class="tdH">Existing Details</td>
           <td class="tdH" style="width: 266px">
          
          Pages<select name="cmbpage" id="cmbpage" onchange="changepage()" ></select> 
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected" >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>
      
      <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">
      <tr  style=" background-color: rgb(181,195,246);">
      <td  align="center">Details</td>
      <td  align="center">Pay Level Id</td>
      <td  align="center">Pay Level Minimum</td>
      <td  align="center">Pay Level Maximum</td>
      <td  align="center">Grade Pay</td>
      <td  align="center">Pay Band Details</td>
      <td  align="center">Post Group Details</td>
       </tr>
       <tbody id="grid">
       
       </tbody>
     
          <tr>
      </table>
      
 
      
     <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">
              <tr style=" background-color: rgb(181,195,246);">
         <td style="width: 139px" class="tdH">
         
        <div align="center">
         <select name="output" id="output"><option value="PDF">PDF</option></select>
         <input type="button" name="print" id="print" value="Print" onclick="generatepdf()"></div>
         </td>
         </tr>
         </table>
    </form></body>
</html>
        