<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
  <head>
    <title>View GPF Slip Details<</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../scripts/GPF_Slip_Details.js"></script>
    <script>
    
    </script>
    <link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
   </head>
  <body id="bodyid"><!--form name="frmEmployeeProfile" id="frmEmployeeProfile"
                  action="../../../../../../EmployeeProfileServSR" method="POST"-->
      <form name="frmEmployeeProfile" id="frmEmployeeProfile">
      <p>&nbsp;</p>
       <%
  
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    
    
    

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

          //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
      ArrayList fin_year_lst=new ArrayList();
      fin_year_lst=r.getSlipYear();
      Calendar cal=Calendar.getInstance();
      int year=cal.get(Calendar.YEAR);
      int month = cal.get(Calendar.MONTH) + 1;
      System.out.println("Current month & Year: "+month + " "+year );
      %>
      <div align="center">
        <table width="100%">
          <tr>
            <td>
              <table cellspacing="2" cellpadding="3" border="1" width="100%">
                <tr class="tdH">
                  <th align="center" colspan="2">
                    <b>View GPF Slip Details</b>
                  </th>
                </tr>
                  <tr class="table">
          
          <td> <div align="left">Financial Year</div>
            </td>
            <td>
               <div align="left">
                <select name="fin_year" id="fin_year" >
                  <option >--Select Financial Year--</option>
                  
               <% try{ ps=con.prepareStatement("select (substr(SLIP_ISSUED_FIN_YEAR,0,4)-1||'-' ||substr(SLIP_ISSUED_FIN_YEAR,0,4)) as last_slip , SLIP_ISSUED_FIN_YEAR   from HRM_GPF_LAST_SLIP_ISSUED " );
               rs=ps.executeQuery();
               if(rs.next())
            	   {%>
            	     <option value="<%=rs.getString("last_slip") %>"><%=rs.getString("last_slip")  %></option>  
            	   <option value="<%=rs.getString("SLIP_ISSUED_FIN_YEAR") %>"><%=rs.getString("SLIP_ISSUED_FIN_YEAR")  %></option>  
            	   <%}
               }catch(Exception e){out.println(e);}
               %>
               
                </select>
              </div>
            </td>
          </tr>
                <tr class="table">
                  <td>
                    <div align="left">GPF No</div>
                  </td>
                  <td>
                    <div align="left">
                    <input tabindex="1" type="text" name="txtEmpId1" maxlength=5
                           id="txtEmpId1" onchange="callServer('Existg','null')"
                           onkeypress="return  numbersonly1(event,this)"/><input tabindex="1"
                                                                                 type="HIDDEN"
                                                                                 name="EmpId"
                                                                                 id="EmpId"/>
                      <img src="../../../../../../images/c-lovi.gif" width="20"
                           height="20" alt="empList"
                           onclick="servicepopup();"></img>
                   </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                      <font color="#808080">Employee Name</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtEmployee" id="txtEmployee"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"
                             maxlength="60" size="40" disabled="disabled"/>
                    </div>
                  </td>
                </tr>
                <tr class="table">
                  <td>
                    <div align="left">
                      <font color="#808080">Employee Id</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                      <input type="text" name="txtGpf" id="txtGpf"
                             maxlength="10" size="10" disabled="disabled"
                             style="TEXT-TRANSFORM:UPPERCASE; background-color: #ffffff"/>
                             <input type="hidden" name ="gpf">
                    </div>
                  </td>
                </tr>
                   <tr class="table">
                       <td align="left">Report&nbsp;Type</td>
                       <td align="left"><select name="cmbReportType">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            <!--  <option value="TXT">TXT</option>-->
                              <option value="HTML">HTML</option>
                            </select> 
                        </td>
                </tr>      
                <tr class="tdH">
                  <td colspan="2">
                    <div align="center">
                    <!--input type="hidden" id="photoPath" name="photoPath"></input-->
                      <input type="button" id="cmdsubmit" name="Submit"
                             value="Submit" onclick="return btnsubmit()"></input>
                       
                      <input type="reset" value="Clear"></input>
                       
                      <input type="button" value="Exit" onclick="self.close()"></input>
                    </div>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
      </div>
    </form></body>
</html>