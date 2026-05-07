<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>Training Program Master</title>
  
 
    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

  <script type="text/javascript"
	src="../../../HR/HR1/EmployeeMaster/scripts/CalendarControl.js"></script>
	
	
	
    
<script type="text/javascript"
	src="../../../Library/script/checkDate.js"></script>
	<script type="text/javascript"
	src="../script/Leave_Surrender_Details_JS.js"></script>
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
 <body id="bodyid" >
 <br></br>
  
  <form name="Leave_surrender" id="Leave_surrender" >
      <%
       Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
  
   
    Connection connection=null;
    ResultSet results=null;
    ResultSet results1=null;
    ResultSet results2=null;
  try
  {
	  HttpSession session1=request.getSession(false);
	  if(session1==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
            ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             
con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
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


%>
 
  
    
  
  
   
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
          <tr class="tdH">
            <td colspan="5">
              <div align="center">
                <strong>Training Programs</strong> 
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
	<td colspan="5" >Training Program Details</td>
</tr>


<tr  class="table">
	<td align="left" colspan="2">Training Program Id</td> 
	<td align="left" colspan="3"><input type="text" name="trainingid" id="trainingid"    /> (Auto Generated)
	
</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Training Program Title</td> 
	<td align="left" colspan="3"><input type="text" id="emp_name" name="emp_name" disabled="disabled" /></td>
</tr>
<tr  class="table">
	<td align="left" colspan="2">Training Scheduled From </td> 
	<td align="left" colspan="3"><input type="text" id="desg_name" name="desg_name" disabled="disabled" /><img id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.Leave_surrender.proceedingdate);"
			alt="Show Calendar"></img> &nbsp; &nbsp; &nbsp;to &nbsp; &nbsp; &nbsp;<input type="text" id="desg_name" name="desg_name" disabled="disabled" /><img id="fromimg" src="../../../../images/calendr3.gif"
			onclick="showCalendarControl(document.Leave_surrender.proceedingdate);"
			alt="Show Calendar"></img> </td>
</tr>







<tr class="table">
            <td colspan="2">
            
            
              <div align="left" >Source/Sponsor for the Training </div>
            </td>
            <td colspan="3">
             
              
                <select name="memoid" id="memoid" >
			<option value="0">Select</option>
             <option value="">TWAD</option>   
              <option value="">CPHEEO</option>   
             </select>
 
            </td>
          </tr>







<tr class="table">
            <td colspan="2">
             Training Conducted by </td>
            <td colspan="3">
             <div align="left" ><input type="radio" name="countedforservice" value="Y">Twad
		<input type="radio" name="countedforservice" value="N"> Other Institutions<br>
		Others Specify <input type="text" id="elbalanceover" name="elbalanceover"  />
		</div>
            </td>
          </tr>
      
<tr class="table">
            <td colspan="2">
            Training Participants</td>
            <td colspan="3">
             <div align="left" ><input type="radio" name="countedforservice" value="Y">Twad
		<input type="radio" name="countedforservice" value="N"> Externel</div>
		
            </td>
          </tr>
<tr  class="table">
	<td align="left" colspan="2">Training Conducted at</td> 
	<td align="left" colspan="3">
		<input type="radio" name="countedforservice" value="Y"> With in Twad <select name="memoid" id="memoid" >
			<option value="0">Select</option>
             <option value="">HOTC</option>   
              <option value="">RSTC1</option>   
              <option value="">RSTC2</option>  
             </select><BR>
           <input type="radio" name="countedforservice" value="Y"> With in State  <br>
                <input type="radio" name="countedforservice" value="Y"> With in Country  <br>  
                  <input type="radio" name="countedforservice" value="Y"> Outside the Country <br>   
                    Specify the Location: <textarea name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              id="txtSubject" ></textarea>    
	</td>
</tr>

     
<tr class="table">
            <td colspan="2">
            Mode of Selection of Participants</td>
            <td colspan="3">
             <div align="left" ><input type="radio" name="countedforservice" value="Y">Office Nominations<br>
		<input type="radio" name="countedforservice" value="N"> Employee Nominations<br>
			<input type="radio" name="countedforservice" value="N"> HOTC Nominations<br>
		
		
		</div>
		
            </td>
          </tr>


 <tr class="tdH">
	<td colspan="5" >Topics Covered</td>
</tr>

<tr  class="table">
	<td align="left" colspan="2"> Major Topic Id</td> 
	<td align="left" colspan="3">
		<select name="memoid" id="memoid" >
			<option value="0">Select Major Topic Id</option>
           
             </select>  
                         
	</td>
</tr>
<tr  class="table">
	<td align="left" colspan="2"> Sub Topic Id</td> 
	<td align="left" colspan="3">
		<select name="memoid" id="memoid" >
			<option value="0">Select Sub Topic Id</option>
           
             </select>  
                         
	</td>
</tr>

 <tr class="tdH" align="center">
	<td align="center" colspan="5"><input type="button" name="CmdAdd"
			value="ADD" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdClear" value="Delete" id="CmdClear"
			onclick="clearAll()" />
		
</td>
</tr>

    <tr class="tdH" align="center">      
        <table id="Existing" border="1" cellpadding="2" border="1" width="90%"
              align="center">
          <tr class="tdH">
            <th>Select</th>
             <th>Major Topic</th>
             <th>Sub Topic</th>
            
             </tr>
             <tbody id="tblList" class="table">
          <!--  
          -->
          </tbody>
      
        </table>
</tr>
</table>
<table cellspacing="3" cellpadding="2" border="1" width="90%" align="center">
 <tr  class="table" colspan="5">
	<td align="left" colspan="2"> Remarks </td> 
	<td align="left" colspan="3">
		<textarea name="remark"cols="50" rows="2" id="remark"
              title="Don't type '&' Character while entering data"
              id="txtSubject" ></textarea>  
                         
	</td>
</tr>

<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" class="table">    
   
  
  
   
   <tr class="tdH"><td align="center" colspan="2"><input type="button" name="CmdAdd"
			value="Submit" id="CmdAdd" onclick="callServer('Add','null')" /> <input
			type="button" name="CmdClear" value="CLEAR ALL" id="CmdClear"
			onclick="clearAll()" /> <input
			type="button" name="exit" value="Exit" id="exit"
			onclick="self.close()" />
		
</td>
</tr>

</table>
 <br></br>
  <br></br>

          
       




       </form>
       </body>
       </html>   
