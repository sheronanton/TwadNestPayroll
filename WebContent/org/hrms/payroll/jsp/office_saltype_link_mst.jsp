
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Salary Types & Offices Association</title>
     <script type="text/javascript" src="../script/NewOfficeAttachmentValidation.js" >    
    </script>
    <script type="text/javascript" src="../script/selectOfficeAttached.js" >    
    </script>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/office_saltype_link_mst.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <%
      Connection con = null;
      String pay="";
         try {

                                 ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                 String ConnectionString="";

                                 String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                 String strdsn=rs1.getString("Config.DSN");
                                 String strhostname=rs1.getString("Config.HOST_NAME");
                                 String strportno=rs1.getString("Config.PORT_NUMBER");
                                 String strsid=rs1.getString("Config.SID");
                                 String strdbusername=rs1.getString("Config.USER_NAME");
                                 String strdbpassword=rs1.getString("Config.PASSWORD");
                                // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection 
                                Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e);
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

                    }
        ResultSet rs=null,results=null;
Statement statement=null;
        PreparedStatement ps=null;
             List salary_code = new ArrayList();
        List vall =new ArrayList();
      

         try{

                    ps=con.prepareStatement("select salary_type_code,salary_type_desc from hrm_pay_salary_types_mst");
                    rs=ps.executeQuery();

                    while(rs.next()){

                    salary_code.add(rs.getString(2));
                    vall.add(rs.getString(1));
                    System.out.println("my output for display ::"+rs.getString(1)+"    value ---- "+rs.getString(2));
                    }

                    }
            catch(SQLException e) {

                e.printStackTrace();
            }
        
       

      


   %>
  <body id="bodyid" onload="call('get');">
  <!-- onload="call('get');" -->
  <form name="office_saltype_link_mst_form" id="office_saltype_link_mst_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong> Salary Types & Offices Association</strong>
              </div>
            </td>
          </tr>

          <tr class="table">
            <td>
              <div align="left">Office ID:</div>
            </td>
            <td>
              <div align="left">
               <!--  <input type="text" name="office_id" id="office_id" onkeypress="return isNumberKey(event)" maxLength="4" size="2"  style="width: 106px"/>  -->
				 <input type="text" name="txtOffice_Id"   maxlength="4" size="6" id="txtOffice_Id" onblur= "call('loadname')"
                                                        onkeypress="return  numbersonly1(event,this)"/>
                        <img src="../../../../images/c-lovi.gif" onclick="jobpopup();" alt=""></img>
                                                                      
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
				 <input type="text" name="txtOffice_name"  id="txtOffice_name" disabled="disabled" style="width: 242px"/>
                        
                                                                      
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Salary Type ID:</div>
            </td>
            <td>
             
                          <div align="left">
               <select name="salary_type_id" id="salary_type_id" >
                  <option value="0">---Salary Type Code---</option>
<%
List userList;
int nouser;
int i=1;

int j=1;
nouser = salary_code.size();
//vall
Iterator pyls= salary_code.iterator();
Iterator valu= vall.iterator();
while(pyls.hasNext()){
while(i<=nouser){%>
<option value="<%=valu.next()%>"><%=pyls.next()%></option>
<%
i++;
}
}
%>
                </select>
              </div>
             
            </td>
          </tr>
       

          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <input type="button" name="add" id="add" value="ADD"
                       onclick="call('Add')"/>

                <input type="button" name="update" id="update"
                       onclick="call('Update')" value="UPDATE"/>

                <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="call('Delete')"/>

                <input type="button" name="validate" id="validate" value="VALIDATE"
                       onclick="call('validate')"/>

                

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="clear1()"
                       />
              </div>
            </td>
          </tr>
        </table>

        <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
         <tr>
          <td class="table">Existing Details</td>
           <td class="table" style="width: 266px">
            No. Records to be Displayed&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>


      <table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
        <tr class="tdH">
          <th>
            Select
          </th>
          <th>
            Office ID
          </th>
          <th>
            Office Name
          </th>
          <th>
            Salary Type 
          </th>
         
         
          
          
         

          
          </tr>
          <tbody id="tblList" class="table">
          
          </tbody>

      </table>
      <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></center>
        </td>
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
          <input type="button" name="CmdExit" value="EXIT"
                   id="CmdExit" onclick="window.close()" align="middle"/>
          </div>
          </td>
         
          
          </tr>
         
      </table>

      </div>
    </form></body>
</html>