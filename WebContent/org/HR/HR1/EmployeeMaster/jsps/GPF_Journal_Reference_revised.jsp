<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>     <meta http-equiv="cache-control" content="no-cache">
    <title>Revised GPF Journal Reference Details</title>

    <script type="text/javascript" src="../scripts/Hrm_TransJoinJS_New.js"></script>
 
  <script type="text/javascript" src="../scripts/GPF_Transaction_Validation.js"></script>  
    
    <script language="javascript" type="text/javascript" src="../scripts/GPF_Journal_Reference_revised.js"></script>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
   
   
</head>
 <body class="table" >
  
  <form name="gpfupdateform">
  <%
  Connection con=null;
  ResultSet rs=null,rs2=null;
  PreparedStatement ps=null,ps2=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
   try
  {
  
             ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rs1.getString("Config.DSN");
            String strhostname=rs1.getString("Config.HOST_NAME");
            String strportno=rs1.getString("Config.PORT_NUMBER");
            String strsid=rs1.getString("Config.SID");
            String strdbusername=rs1.getString("Config.USER_NAME");
            String strdbpassword=rs1.getString("Config.PASSWORD");

         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  %>
  
   <% 


   
   HttpSession session=request.getSession(false);
   UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");      
   System.out.println("user id::"+empProfile.getEmployeeId());
   int empid=empProfile.getEmployeeId();
   String emp_id="";
   emp_id="twad"+empid;
   int oid=0,unit_id=0,i=0;
   int acc_for[]=new int[5];
   String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
   String olname="",olevelid=""; 
   String ownature="",unit_name="";
   //ArrayList unit_name=new ArrayList();
   Calendar cal=Calendar.getInstance();
   int year=cal.get(Calendar.YEAR);
   int month = cal.get(Calendar.MONTH) + 1;
      
    System.out.println("user id::"+empProfile.getEmployeeId());
  
    //int empid=9315;
    
    String FAS_SU="";
   
    if(session.getAttribute("FAS_SU")!=null && ((String)session.getAttribute("FAS_SU")).equalsIgnoreCase("YES"))
         FAS_SU="YES";
    else
         FAS_SU="NO";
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
            ps=con.prepareStatement("select OFFICE_NAME from COM_MST_OFFICES where OFFICE_ID=?" );
            ps.setInt(1,oid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oname=results.getString("OFFICE_NAME");
                  }
            results.close();
            ps.close();
     /* */      
                 
    }
    catch(Exception e)
    {
        System.out.println(e);
    }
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
                 
                 System.out.println("emp_id="+emp_id);
                
                
                 
                 
        }
        catch(SQLException e)
    {
        System.out.println(e);
    }
       
        

   %>
   
  <table cellspacing="2" cellpadding="3" width="100%" >
      <tr class="tdH">
        <td colspan="2">
          <div align="center">
            <strong>Revised GPF Journal Reference Details Update</strong>
          </div>
        </td>
      </tr>
    </table>
     <div align="center">
            <table cellspacing="1" cellpadding="2" border="1" width="100%">
              <tr class="table">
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
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid %>" size="6" class="disab" readonly="readonly"/>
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
                       value="<%=oname%>" maxlength="30" size="43" 
class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Level</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOfflevel" id="txtOffLevel"
                       value="<%=olevelname%>" maxlength="30" size="43"
                       class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Address</div>
            </td>
            <td>
              <div align="left">
                <textarea rows="4" cols="40" name="txtOffAddr" id="txtOffAddr"  readonly="readonly" class="disab">
                  <%
                String s=null;
                if(oadd1!=null)
                {
                    s=oadd1;
                }
                if(oadd2!=null)
                {
                    s+="\n"+oadd2;
                }
                if(ocity!=null)
                {
                    s+="\n"+ocity;
                }
                if(odist!=null)
                {
                    s+="\n"+odist;
                }
                if(s!=null)
                    out.print(s);   
                                
                %>
                </textarea>
              </div>
            </td>
          </tr>
                 <tr class="table">
          <td>
              <div align="left">Account Unit</div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="Acc_unit_code" id="Acc_unit_code" maxlength="5" size="6" disabled="disabled" />
              <select size="1" name="unit_name" id="unit_name" onchange="getunit();" >
          <option value="Select Account Unit Id">Select Account Unit Id</option>
          <%
          ArrayList al=new ArrayList();
          al=r.getAccountUnits("2009-2010",oid,olevelid,emp_id);
          Iterator it=al.iterator();
          while(it.hasNext())
          {
        	 %>
        	 	 <option value="<%=it.next() %>"><%=it.next() %></option> 
        	 <% 
         	 
          }
          
          
          %>
          </select>
               
              </div>
            </td>
           
          </tr>         

          
           <tr align="left">
          <td class="table">
          <div align="left">
              Cash Book Year &amp; Month&nbsp;&nbsp; 
              </div>
              </td>
            <td>             <input type="text" name="txtCB_Year" id="txtCB_Year"   maxlength="4" size="5">
         
          <select name="txtCB_Month"  id="txtCB_Month" >
           <option value="">-Select--</option>
           <option value="1">January</option>
          <option value="2">February</option>
          <option value="3">March</option>
          <option value="4">April</option>
          <option value="5">May</option>
          <option value="6">June</option>
          <option value="7">July</option>
          <option value="8">August</option>
          <option value="9">September</option>
          <option value="10">October</option>
          <option value="11">November</option>
          <option value="12">December</option>
          </select>
           
          </td>
        </tr>
         <tr align="left">
          <td class="table">
          <div align="left">
             Account Head Code
              </div>
              </td>
              <td>
              <select name="acchead" id ="acchead">
              <option value="">--Select--</option>
              <option value='390302'>Subscription -390302</option>
              <option value='390305'>Withdrawal -390305</option>
              <option value='390303'> Refund-390303</option>
              <option value='391002'>Impound Regular CR-391002</option>
              <option value='391003'>Impound Regular DB-391003</option>
              <option value='391302'>Impound 2003 CR-391302</option>
              <option value='391303'>Impound 2003 DB-391303</option>
              <option value='391503'>GPF DA Impounded- Payment-391503</option>
              </select>
              </td>
        
          <tr>
        <td colspan="2" align="center"><input type="BUTTON" value="GO" name="ByMonth" id="ByMonth"  onclick="call()"/></td>
          </tr>
        
        
         </table>
         </div>
         
         
          <br>
     <div id="soome" style="display:none">
      <input type="checkbox" name="gpfchecking[]" value="test">
      </div>
     <br>
     <table id="mytable" align="center"  cellspacing="3" 
         cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th>
              Voucher Number
            </th>
            <th>
              Voucher Date
            </th>
            
            <th>
            A/C Head Code 
            </th>
            <th>
          SI No
            </th>
           <th>
            CR/DR
            </th>
            
            <th>
           Amount
            </th>
           
            <th>
         ADJ.Year
            </th>
             <th>
           ADJ.Month
            </th>
            
           
            
          </tr>
          <tbody id="tbody"  class="table">
          
         
          </tbody>
        </table>
         <table align="center"  cellspacing="3" cellpadding="2" border="1" width="100%" >
        
        <tr>
  <td align="center">
    <input type="button" value="Submit" id="submit1" name="submit1" style="display:none" onclick="validatevalues()"/>
    </td>
  </tr>
        
        
      <tr class="tdH">
      <td>
          <div align="center">
         <input type="button" id="cmdcancel" name="cancel" value="EXIT" onclick="self.close();" >
      </div>
      </td>
      </tr>
      
      </table>
         
         
         </form>
         

</body>
</html>