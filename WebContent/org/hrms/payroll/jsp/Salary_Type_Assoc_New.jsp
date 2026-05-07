<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<%
  
  Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  
  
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

            //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    <title>Salary Types & Offices Association</title>
      <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

    <script type="text/javascript"
            src="../script/Salary_Type_Assoc_New.js"></script>
               <script type="text/javascript" src="../script/NewOfficeAttachmentValidation.js" >    
    </script>
    <script type="text/javascript" src="../script/selectOfficeAttached.js" >    
    </script>
    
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

      
      
      
    </style>
  </head>
  <!--- action="../../../../../EmployeeDetailReportServ.rep" -->
  <body onload="call('get');"><form   name="frmValidationSummaryRep" id="frmValidationSummaryRep">
  
         
            
            <input type="hidden" name="offlevel">
            <input type="hidden" name="office">
            <input type="hidden" name="officetype">
            <input type="hidden" name="officeselected">
            <input type="hidden" name="designationlevel">
            <input type="hidden" name="designation">
            <input type="hidden" name="outputtype">
            <input type="hidden" name="ordertype">
            
  
      <div align="center">
        <table border='2' width="65%">
          <tr>
            <td  align="left" valign="top" class="table" width="100%">
              <table border="0" width="100%">
             
                <tr>
                  <td  class="tdH" align="center" colspan=3><strong>Salary Types & Offices Association</strong></td>
                </tr>
                
                
                <tr class="table">
            <td>
              <div align="left">Office ID:</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="txtOffice_Id" class="disab" id="txtOffice_Id"  size="6" id="txtOffice_Id" readonly="readonly" value="<%=oid %>"
                                                       />
                       
                                                                      
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Office Name:</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="txtOffice_name"  id="txtOffice_name" class="disab" value="<%=oname %>" readonly="readonly" style="width: 242px"/>
                        
                                                                      
              </div>
            </td>
          </tr>
                
    
      
   
        

              </table>
            </td>
          
          </tr>
          <tr class="tdH">    
         <td><table><tr>     
               
                  <td align="left" valign="top" colspan=2 >Salary Type ID List</td>
                  <td rowspan="2" align="center" >
                  <input type="button" name="Button" value="&gt;" style="width:30px;" onclick="moveSelected(document.getElementById('glo_bnk'),document.getElementById('sel_bnk'))">
                  <br>
                  <input type="button" name="Submit2" value="&gt;&gt;" style="width:30px;" onclick="moveAll(document.getElementById('glo_bnk'),document.getElementById('sel_bnk'))">
                  <br>
                  <input type="button" id="Submit3" name="Submit3" value="&lt;" style="width:30px;" onclick="moveSelected(document.getElementById('sel_bnk'),document.getElementById('glo_bnk'))">
                  <br>
                  <input type="button" id="Submit4" name="Submit4" value="&lt;&lt;" style="width:30px;" onclick="moveAll(document.getElementById('sel_bnk'),document.getElementById('glo_bnk'))">
                 <br></td>
                  <td width="24%" align="left" valign="top" ><label>Selected Salary Type ID List  </label></td>
               </tr>
               <tr class="tdH">
                 <td width="20%" align="left" valign="top" colspan=2><select name="glo_bnk" id="glo_bnk" size="10" multiple style="width: 195px"  onChange="testFunction1(this.selectedIndex)">
                 </select></td>
                 <td align="left" valign="top" ><select name="sel_bnk" id="sel_bnk" size="10" multiple style="width: 196px" onChange="testFunction(this.selectedIndex)">
                 
                 </select><br/><font color="green">(*) Green Color Denotes as Validated</font></td>
               </tr>
                  
            </table></td>    
                  
         <tr>
                 
            <td  class="tdH" align="center" colspan=4><input type="button" name="submit1" value="Submit" onclick="frmrolesubmit()"> <input type="button" name="validate" value="Validate" onclick="frmrolevalidate()">  <input type="button" value="Clear" id="clear" name="clear" onclick="clearall()" >
            <input type="button" id="cmdcancel" name="cancel" value="Close" onclick="self.close();"> </td>
          </tr>
          <tr>

          <td class="tdH">
          <div align="center">
          Report Type  :
          <select name="cmbReportType" id="cmbReportType" style="width: 82px">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                             <option value="TXT">TEXT</option>
                         
                    
                            </select>
          <input type="button" name="print" id="print" value="REPORT" onclick="return call('print')"/>
         
          </div>
          </td>
         
          
          </tr>
        </table>
     
     </div>
    </form></body>
</html>
