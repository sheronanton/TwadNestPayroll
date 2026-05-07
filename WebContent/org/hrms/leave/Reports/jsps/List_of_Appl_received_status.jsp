<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
      <link href="../../../../../css/CalendarControl.css" rel="stylesheet"  media="screen"/>
    <title>List Of Applications Received And Status</title>
 
   <!--  =request.getContextPath()%><script type="text/javascript" src="/org/Library/scripts/comJS.js"></script>  -->
    <script type="text/javascript" src="../scripts/list_of_Appl_received_status.js"></script>
    
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>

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
  <%
  
  Connection connection=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
 
  
  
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

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
  }
  catch(Exception e)
  {
    System.out.println("Exception in connection...."+e);
  }
  
  
  %>
  
  <body>
  <form name="frmlist_service" id="frmlist_service">
   
      
        <input type="hidden" name="allofficeid" id="allofficeid">
       <input type="hidden" name="offlevel">
            <input type="hidden" name="office">
            <input type="hidden" name="officetype">
            <input type="hidden" name="officeselected">
            <input type="hidden" name="outputtype">
            <input type="hidden" name="ordertype">
             <input type="hidden" name="selected_office">
             
      
      
  <!--action="ListofEmp_YearExp_Serv" method="post"-->
  <table cellpadding="3" cellspacing="2" border="1" width="100%"> 
  
  <tr class="tdH">
  <th colspan="3" align="center">List Of Applications Received And Status</th>
  </tr>
  
  
   <tr>
            <td colspan="3" ><input type="radio" name="OffType" value="All" id="OffType" onclick="HideOfficeType()" checked="checked" >All Office &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				    <input type="radio" name="OffType" id="OffType" value="Specific" onclick="VisibleOfficeType()">Specific Office	

            
        </tr>
      
      <tr>
            <td  colspan="4">
                <div style="display:none" id="SpecificOffType" >
                        <table  border='1' width="100%">
                            <tr>
                                      <td  colspan="3" class="tdH">Selection of Office Jurisdiction</td>
                                    </tr>
                                    <tr>
                                      <td  colspan="3" class="table" align="left">
                                                                
                                                  <%
                                          HttpSession session=request.getSession(false);
                                          UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                                          
                                        System.out.println("user id::"+empProfile.getEmployeeId());
                                        int empid=empProfile.getEmployeeId();
                                        int oid=0;
                                        String deptid="",offlevel="";
                                        
                                             try
                                            {
                                                   
                                                    ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,b.office_id from hrm_emp_current_posting a "+
                                                            " inner join com_mst_offices b on b.office_id=a.office_id "+
                                                            " where a.employee_id=?" );
                                                    ps.setInt(1,empid);
                                                    results=ps.executeQuery();
                                                         if(results.next()) 
                                                         {
                                                            offlevel=results.getString("OFFICE_LEVEL_ID");
                                                            oid=results.getInt("office_id");
                                                         }
                                                    results.close();
                                                    ps.close();
                                                    System.out.println("office id:"+oid);
                                                    System.out.println("dept id:"+deptid);
                                                    
                                                    }
                                                     catch(Exception e)
                                            {
                                                System.out.println(e);
                                            }
                                            
                                            
                       
                                        
                                        %>
                                             
                                                <%   
                                                String  profile=(String)session.getAttribute("profile");%>
                                              
                                         <%  if(offlevel.equalsIgnoreCase("HO") || profile.equalsIgnoreCase("other"))
                                           {%>
                                         
                                         <div id="divallofficelevel" style="cursor:hand">                          
                                          <input type="radio" name="rad_off" id="rad_ho" value="ho" checked="checked" onclick="selectoption2()"></input>HO
                                          <input type="radio" name="rad_off" id="rad_reg" value="rg" onclick="selectoption2()"></input>Region
                                          <input type="radio" name="rad_off" id="rad_cir" value="cr" onclick="selectoption2()"></input>Circle
                                          <input type="radio" name="rad_off" id="rad_div" value="dv" onclick="selectoption2()"></input>Division                    </div>
                                        
                                        <% }
                                        
                                          else if(offlevel.equalsIgnoreCase("RN")) { %>
                                          
                                          <div id="divallofficelevel" style="cursor:hand">                          
                                          <input type="radio" name="rad_off" id="rad_ho" value="ho" onclick="selectoption2()" disabled="disabled"></input>HO
                                          <input type="radio" name="rad_off" id="rad_reg" value="rg" onclick="selectoption2()"></input>Region
                                          <input type="radio" name="rad_off" id="rad_cir" value="cr" onclick="selectoption2()"></input>Circle
                                          <input type="radio" name="rad_off" id="rad_div" value="dv" onclick="selectoption2()"></input>Division                    </div>
                                        
                                        <%}
                                           else if(offlevel.equalsIgnoreCase("CL")) {%>
                                           
                                          <div id="divallofficelevel" style="cursor:hand">                          
                                          <input type="radio" name="rad_off" id="rad_ho" value="ho" checked="checked" onclick="selectoption2()" disabled="disabled"></input>HO
                                          <input type="radio" name="rad_off" id="rad_reg" value="rg" onclick="selectoption2()" disabled="disabled"></input>Region
                                          <input type="radio" name="rad_off" id="rad_cir" value="cr" onclick="selectoption2()"></input>Circle
                                          <input type="radio" name="rad_off" id="rad_div" value="dv" onclick="selectoption2()"></input>Division                      </div>
                       
                                        <%}
                                            else if(offlevel.equalsIgnoreCase("DN")) {%>
                                            
                                            <div id="divallofficelevel" style="cursor:hand">                          
                                          <input type="radio" name="rad_off" id="rad_ho" value="ho" checked="checked" onclick="selectoption2()" disabled="disabled"></input>HO
                                          <input type="radio" name="rad_off" id="rad_reg" value="rg" onclick="selectoption2()" disabled="disabled"></input>Region
                                          <input type="radio" name="rad_off" id="rad_cir" value="cr" onclick="selectoption2()" disabled="disabled"></input>Circle
                                          <input type="radio" name="rad_off" id="rad_div" value="dv" onclick="selectoption2()"></input>Division                      </div>
                                            
                                            <%}
                                            
                                               else
                                               {
                                                 System.out.println("No Office id");
                                               }%>                    </td>
                                    </tr>
                                
                                     
                                    <tr class="table" id="trofficeselection1" style="display:none">
                                      <td colspan="5" class="tdH" style="width: 1025px">Selection of Office</td>
                                    </tr>
                                    <tr class="table" id="trofficeselection" style="display:none" VALIGN="TOP">
                                      <td colspan="5">
                                        <div align="left">
                                          <table  border="0" width="100%">
                                            <tr>
                                              <td>
                                                <div id="divregion" style="display:none">Region</div>                          </td>
                                              <td>
                                                <div id="divcircle" style="display:none">Circle</div>                          </td>
                                              <td>
                                                <div id="divofftype" style="display:none">Office Type</div>                          </td>
                                              <td>
                                                <div id="divdivision" style="display:none">Division</div>                          </td>
                                            </tr>
                                            <tr VALIGN="TOP">
                                              <td>
                                                <table border="0" cellpadding="0" cellspacing="0"  width="100%">
                                                  <tr VALIGN="TOP">
                                                    <td>
                                                      <select name="cmbregion" id="cmbregion"
                                                              style="display:none;width:100%"
                                                              onclick="getRegion()">
                                                        <option>Select the Regions</option>
                                                      </select>                                </td>
                                                  </tr>
                                                  <tr>
                                                    <td>
                             <div class="scroll" id="diviframeregion">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>                                </td>
                                                  </tr>
                                                </table>                          </td>
                                              <td>
                                                <table border="0" cellpadding="0" cellspacing="0" width="100%" >
                                                  <tr VALIGN="TOP">
                                                    <td>
                                                      <select name="cmbcircle" id="cmbcircle"
                                                              style="display:none;width:100%"
                                                              onclick="getCircle('null')">
                                                        <option>Select the Circle</option>
                                                      </select>                                </td>
                                                  </tr>
                                                  <tr>
                                                    <td>
                                                      <div class="scroll" id="diviframecircle">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>                                </td>
                                                  </tr>
                                                </table>                          </td>
                                              
                                                <td>
                                                <table border="0" cellpadding="0" cellspacing="0"   width="100%">
                                                  <tr VALIGN="TOP">
                                                    <td>
                                                      <select name="cmbofftype" id="cmbofftype"
                                                              style="display:none;width:100%"
                                                              onclick="getofftype('null')">
                                                        <option>Select the Office Type</option>
                                                      </select>                                </td>
                                                  </tr>
                                                  <tr>
                                                    <td>
                                                      <div class="scroll" id="diviframeofftype">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>                                </td>
                                                  </tr>
                                                </table>                          </td>
                                              
                                              <td>
                                                <table border="0" cellpadding="0" cellspacing="0"
                                                       width="100%">
                                                  <tr VALIGN="TOP">
                                                    <td>
                                                      <select name="cmbdivision" id="cmbdivision"
                                                              style="display:none;width:100%"
                                                              onclick="getDivision('null')">
                                                        <option>Select the Division</option>
                                                      </select>       </td>
                                                  </tr>
                                                  <tr>
                                                    <td>
                                                      <div class="scroll" id="diviframedivision">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</div>                                </td>
                                                  </tr>
                                                </table>    </td>
                                            </tr>
                                          </table>
                                        </div>         </td>
                                    </tr>
                                </table>
                         </div>                        
                    </td>
                </tr>
            <tr class="table" >
   <td align="left">
   Leave Application Status  
   </td>
  			<td class="table" colspan="3" style="width: 437px">
  				 <input name="script_cond" id="script_cond" value="san" checked="checked"
			value="Y" type="radio"   >Leave Sanctioned  &nbsp;&nbsp;&nbsp;<input name="script_cond" value="Yet_san" id="script_cond" value="N" type="radio"  
			>Leave Application Yet to be Sanctioned
  			</td>
  			  
   </tr>  
   <tr class="table">
   <td align="left">
   Application Claims Receipt Period   
   </td>
  			<td class="table" style="width: 437px">
  				From Date <input name="from_date" id="from_date" type="text" maxlength="10" onfocus="javascript:vDateType='3'; "
			onkeypress="return calins(event,this);"
			onblur="if(checkcurdt(this)==true)return checkdt(this);">
  				<img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.frmlist_service.from_date);" alt="Show Calendar"/> (dd/mm/yyyy)
  			</td>
  			  <td class="table" style="width: 437px">
  				To Date <input name="to_date" id="to_date" type="text" maxlength="10" onfocus="javascript:vDateType='3'; "	onkeypress="return calins(event,this);"
			onblur="cond(this);">
  				<img src="../../../../../images/calendr3.gif" onclick="showCalendarControl(document.frmlist_service.to_date);" alt="Show Calendar"/> (dd/mm/yyyy)
  			</td>
   </tr>
   
   <tr class="table">
   <td align="left">Report&nbsp;Type   
   </td>
   <td colspan="3">
   <select name="type">
   <option value="PDF" selected="selected">PDF</option>
   <option value="EXCEL">EXCEL</option>
   <option value="HTML">HTML</option>
   </select>
   </td>
   </tr>
   
   
   <tr class="tdH">
   <td colspan="3">
     <div align="center">
       <input type="button" name="submit123" id="submit123" value="Submit" onclick="return frmrolesubmit1()" />
       <input type="button" value="Clear" onclick="clearall()"/>
       <input type="button" value="Exit" onclick="self.close()"/>       
     </div>
   </td>
   </tr>
  
  </table>
  </form>
  </body>
</html>