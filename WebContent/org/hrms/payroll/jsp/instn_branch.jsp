
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Institution Branch Details</title>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>


    <script type="text/javascript" src="../script/instn_branch.js">  </script>
  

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
                               //  ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
        PreparedStatement ps=null,pss=null;
        List payl = new ArrayList();
        List vall =new ArrayList();
        int auto_no=0;

         try{

                    ps=con.prepareStatement("select a1.instn_id,a1.instn_name from hrm_pay_instn_mst a1");
                    rs=ps.executeQuery();

                    while(rs.next()){

                    payl.add(rs.getString(1));
                    vall.add(rs.getString(2));
                    System.out.println("my output for display ::"+rs.getString(1)+"    value ---- "+rs.getString(2));
                    }
//system generated

ps=con.prepareStatement("select max(instn_branch_id) from hrm_pay_instn_branch_mst");
                    rs=ps.executeQuery();

                    while(rs.next()){

                    auto_no=(rs.getInt(1))+1;
                    
                   
                    }

                    }
            catch(SQLException e) {

                e.printStackTrace();
            }


   %>
  <body id="bodyid" >
  <!-- onload="call('get');" -->
  <form name="instn_bran_form" id="instn_bran_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Institution Branch Details</strong>
              </div>
            </td>
          </tr>
          
          
          <tr class="table">
            <td>
              <div align="left">Institution Name:</div>
            </td>
            <td>
              <div align="left">
               <select name="inst_id" id="inst_id" style="width: 224px" onchange="call('get');">
                  <option value="0">---Institution Name---</option>
<%
List userList;
int nouser;
int i=1;

int j=1;
nouser = payl.size();
//vall
Iterator pyls= payl.iterator();
Iterator valu= vall.iterator();
while(pyls.hasNext()){
while(i<=nouser){%>
<option value="<%=pyls.next()%>"><%=valu.next()%></option>
<%
i++;
}
}
%>
                </select>
              </div>
            </td>
          </tr>
          
          
          

          <tr class="table">
            <td>
              <div align="left">Branch ID:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="bran_id" id="bran_id"  maxLength="5" size="2"  disabled="disabled" style="width: 106px"/>
				<input type="hidden" name="sr_no" id="sr_no"  />(System generated)
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Branch Name:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="bran_name" id="bran_name" maxLength="50" size="30"  />
              </div>
            </td>
          </tr>
        
    <tr class="table">
            <td>
              <div align="left">Address 1:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr1" id="addr1" maxLength="30" size="30"  />
              </div>
            </td>
          </tr>  <tr class="table">
            <td>
              <div align="left">Address 2:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr2" id="addr2" maxLength="30" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Address 3:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr3" id="addr3" maxLength="30" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">City:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="city" id="city" maxLength="30" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">District Code:</div>
            </td>
            <td>
              <div align="left">
                <select name="dist_code" id="dist_code" >
                    <option value="0">--Districts--</option>
                    <jsp:scriptlet>try{
                     pss=con.prepareStatement("select district_code,district_name from com_mst_districts order by DISTRICT_NAME" );
                   rs=pss.executeQuery();
                 while(rs.next())
                 {
                 </jsp:scriptlet>
                  <option value="<%=rs.getString("district_code") %>"><jsp:expression>rs.getString("district_name") </jsp:expression></option>
                 <jsp:scriptlet>
                 }
                 rs.close();
                 ps.close();
                    }
                    catch(Exception e)
                    {
                    e.printStackTrace();
                    } </jsp:scriptlet>
                    </select>
              </div>
            </td>
          </tr>
            <tr class="table">
            <td>
              <div align="left">Branch Short Name:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="bran_sh_code" id="bran_sh_code" maxLength="20" size="30"  />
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

                

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="clearall()"
                       />
              </div>
            </td>
          </tr>
        </table>

        <table cellspacing="3" cellpadding="2" border="1" width="100%"
             align="center" >
        <tr>
          <td class="table">Existing Details</td>
           <td class="table" style="width: 193px">
            Record&nbsp;Length&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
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
          <th style="width: 58px">
            SELECT
          </th>
          <th>
            BRANCH ID
          </th>
          <th>
            BRANCH NAME
          </th>
          <th >
           SHORT NAME
          </th>
          <th >
           INSTN NAME
          </th>
          
          <th >
           ADDRESS1
          </th>
          <th >
           ADDRESS2
          </th>
          <th >
           ADDRESS3
          </th>
          <th >
           CITY
          </th>
          <th >
           DIST CODE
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