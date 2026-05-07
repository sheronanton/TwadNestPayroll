<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<%
  
  Connection connection=null;
  PreparedStatement ps=null;
  PreparedStatement ps2=null;
  
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  
  ResultSet results3=null;
  
  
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
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  HttpSession session=request.getSession(false);
    UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
      
    System.out.println("user id::"+empProfile.getEmployeeId());
    int empid=empProfile.getEmployeeId();
    int  oid=0,unit_id=0,i=0;
    int strcode=0;
    int strcode1=0;
    int acc_for[]=new int[5];
    String oname="",oadd1="",oadd2="",ocity="",odist="",olid="",owid="",olevelname="",oldcode="";
    String olname="",olevelid=""; 
    String ownature="",unit_name="";
    //ArrayList unit_name=new ArrayList();
    Calendar cal=Calendar.getInstance();
    int year=cal.get(Calendar.YEAR);
    
    int month = cal.get(Calendar.MONTH) + 1;
    System.out.println("Current month & Year: "+month + " "+year );
  
    try
    {
           
            ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                 
                 }
            results.close();
            ps.close();
            ps=connection.prepareStatement("select a.OFFICE_NAME,a.OFFICE_ADDRESS1,a.OFFICE_ADDRESS2,a.DISTRICT_CODE,a.CITY_TOWN_NAME,a.OFFICE_LEVEL_ID,a.PRIMARY_WORK_ID,b.DISTRICT_NAME,c.OFFICE_LEVEL_NAME from COM_MST_OFFICES a "+" left outer join com_mst_districts b on b.DISTRICT_CODE= a.DISTRICT_CODE "+" inner join com_mst_office_levels c on  c.office_level_id=a.office_level_id "+" where OFFICE_ID=?");            ps.setInt(1,oid);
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
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>Local Bank Branch Master Details</title>
       <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script> 

    <script type="text/javascript"
            src="../script/Local_bnk_bran_mst_detail.js"></script>
             <link href="../../../../css/CalendarControl.css" rel="stylesheet"        media="screen"/>
 <script type="text/javascript" src="../../../Library/scripts/CalendarControl.js"></script>
   <script type="text/javascript" src="../../../Library/scripts/checkDate.js"></script>
            <script type="text/javascript" src="../script/com_payroll_script.js"></script>
            
    
    <link href="../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
    <style type="text/css">
      body {
      background-color: #ffffff; 
}
      a:link { color: #002173; }
      
    .navigation {
  height:100px; width:283px; 
  border-style:1px solid #666;
  border-width:1px; 
  background-color: #fff;
  float:left; 
  overflow: auto;
}

      
       <!-- div.scroll {	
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
  <!--- action="../../../../../EmployeeDetailReportServ.rep" -->
  <body  ><form   name="frmValidationSummaryRep" >
  
         
            
            <input type="hidden" name="offlevel">
            <input type="hidden" name="office">
            <input type="hidden" name="officetype">
            <input type="hidden" name="officeselected">
            <input type="hidden" name="designationlevel">
            <input type="hidden" name="designation">
            <input type="hidden" name="outputtype">
            <input type="hidden" name="ordertype">
            
  
      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="80%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Local Bank Branch Master Details</strong>
              </div>
            </td>
          </tr>

          <tr class="table">
            <td>
              <div align="left">Account Unit :</div>
            </td>
            <td>
                <div align="left"  id='divrankwhole'>
                    <select name="cmbsgroup1" id="cmbsgroup1" disabled="disabled" onblur="call('loadbank')" >
                <option value="0">Account Unit </option>
                        <%
                         ResultSet rs=null;
           
           try
           {
           ps=connection.prepareStatement(  
"SELECT acu.accounting_unit_id, " +
"  acu.accounting_unit_name " +
"FROM fas_mst_acct_units acu " +
"WHERE accounting_unit_office_id =? " +
"AND ACU.ACCOUNTING_UNIT_ID NOT IN (999,5,6) " +
"ORDER BY acu.accounting_unit_name"
           );
            ps.setInt(1,oid);
            rs=ps.executeQuery();
              
            String strname="";          
            while(rs.next())
            {
              
               
                strcode1=rs.getInt("accounting_unit_id");
                strname=rs.getString("accounting_unit_name");
                
                out.println("<option value='"+strcode1+"' selected='selected'>"+strname+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
            
              
        %>
               </select> </div> 
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office ID</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtOffId" id="txtOffId" maxlength="6" value="<%=oid%>" size="6" class="disab" readonly="readonly"/>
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
              <div align="left"> Bank :</div>
            </td>
            <td>
                  <div align="left"  id='divrankwhole'>
					<select name="bank" id="bank" onchange="loadbankaddr()">
                <option value="0">Bank List </option>
                
                
                  <%
      
           try
           {
           System.out.println("test 123 14");
           ps2=connection.prepareStatement(  
					"SELECT A.BANK_ID, " 
					+"  BANK_NAME " 
					+"FROM " 
					+"  (SELECT BANK_ID FROM hrm_pay_local_bank_mst WHERE accounting_unit_id=? " 
					+"  ) A " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT bank_id,bank_name FROM hrm_pay_global_bank_mst " 
					+"  ) B " 
					+"ON A.BANK_ID=B.BANK_ID"
           );
            ps2.setInt(1,strcode1);
            results3=ps2.executeQuery();
             
            String strname="";          
            while(results3.next())
            {
              
               
                strcode=results3.getInt("BANK_ID");
                strname=results3.getString("BANK_NAME");
                System.out.println(strcode+" values "+strname);
                out.println("<option value='"+results3.getInt("BANK_ID")+"' >"+results3.getString("BANK_NAME")+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
            
                 
                 
                  %>      
                       
               </select> 	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	
          <!--     IFSC Code: <input type="text" id="ifsc" class="disab" name="ifsc" size=20 readonly="readonly" /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;   MICR Code: <input type="text" class="disab" id="micr" size=20 name="micr" readonly="readonly"/>  </div>--> 
            </td>
          </tr>
         
          <tr class="table">
            <td>
              <div align="left"> District :</div>
            </td>
            <td>
                  <div align="left"  id='divrankwhole'>
                  
                  <!-- onchange="call('loadbank')" -->
					 <select name="dist" id="dist" onchange="getDesignation1()" >
                <option value="0">District </option>
                        <%
                         ResultSet rsss=null;
           
           try
           {
           ps=connection.prepareStatement("select district_code,district_name from com_mst_districts order by district_name");
            rsss=ps.executeQuery();
            
            String strname="";          
            while(rsss.next())
            {
              
               
                strcode=rsss.getInt("district_code");
                strname=rsss.getString("district_name");
                
                out.println("<option value='"+strcode+"'>"+strname+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
            
              
        %>
               </select></div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left"> Date Effective From  :</div>
            </td>
            <td>
                  <div><input type="text" name="doj" id="doj" maxlength="10" size="11" onfocus="javascript:vDateType='3';  " onkeypress="return dateseparator(event,this);" onblur="check_dateformat(this)"/>  <img src="../../../../images/calendr3.gif" onclick="showCalendarControl(document.frmValidationSummaryRep.doj);" alt="Show Calendar"/>(<font color="red">DD/MM/YYYY</font>)</div>
            </td>
          </tr>
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
       
          
           
            
            
             
             
                
               
                
    
    
   
        

             
            
          
          
         
          <tr class="tdH">    
         <td colspan="2">
         <table><tr>     
               
                  <td align="left" valign="top" colspan=2 >Global Bank List</td>
                  <td rowspan="2" align="center" >
                  <input type="button" name="Button" value="&gt;" style="width:30px;" onclick="moveSelected(document.getElementById('glo_bnk'),document.getElementById('sel_bnk'))">
                  <br>
                  <input type="button" name="Submit2" value="&gt;&gt;" style="width:30px;" onclick="moveAll(document.getElementById('glo_bnk'),document.getElementById('sel_bnk'))">
                  <br>
                  <input type="button" name="Submit3" value="&lt;" style="width:30px;" onclick="moveSelected(document.getElementById('sel_bnk'),document.getElementById('glo_bnk'))">
                  <br>
                  <input type="button" name="Submit4" value="&lt;&lt;" style="width:30px;" onclick="moveAll(document.getElementById('sel_bnk'),document.getElementById('glo_bnk'))">
                 <br></td>
                  <td width="24%" align="left" valign="top" ><label>Selected  List  </label></td>
               </tr>
               <tr class="tdH">
                 <td width="20%" align="left" valign="top" colspan=2><select name="glo_bnk" id="glo_bnk" size="10" multiple style="width: 443px" onChange="testFunction1(this.selectedIndex)">
                 </select></td>
                 <td align="left" valign="top" ><select name="sel_bnk" id="sel_bnk" size="10" multiple style="width: 443px"  onChange="testFunction(this.selectedIndex)">
                 </select><br/><font color="green">(*) Green Color Denotes as Validated</font></td>
               </tr>
                  
            </table></td>    
                  
         <tr>
                 
           <td  class="tdH" align="center" colspan=4><input type="button" name="submit" value="Submit" onclick="frmrolesubmit()"> <input type="button" name="validate" value="Validate" onclick="frmrolevalidate()"> <input type="button" value="Clear" id="clear" name="clear" onclick="clearall()" >
            <input type="button" id="cmdcancel" name="cancel" value="Close" onclick="self.close();"> </td>
          </tr>
        </table>
     
     </div>
    </form></body>
</html>
        