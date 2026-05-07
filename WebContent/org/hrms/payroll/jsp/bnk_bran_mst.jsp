

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Bank Branch Master Details</title>
    


    <script type="text/javascript" src="../script/bnk_bran_mst.js">  </script>
  <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>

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
                                 //ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
        List dist_name = new ArrayList();
        List dist_code =new ArrayList();
        int auto_no=0;

         try{

                    ps=con.prepareStatement("select bm.bank_id,bm.bank_name from hrm_pay_global_bank_mst bm where bm.process_flow_id='FR' order by bm.bank_name");
                    rs=ps.executeQuery();

                    while(rs.next()){

                    vall.add(rs.getInt(1));
                    payl.add(rs.getString(2));
                    //System.out.println("my output for display ::"+rs.getString(1)+"    value ---- "+rs.getString(2));
                    }
                    
                    pss=con.prepareStatement("select di.district_code,di.district_name from com_mst_districts di order by di.district_name");
                    results=pss.executeQuery();

                    while(results.next()){

                    dist_code.add(results.getInt(1));
                    dist_name.add(results.getString(2));
                    //System.out.println("my output for display ::"+rs.getString(1)+"    value ---- "+rs.getString(2));
                    }


                    }
            catch(SQLException e) {

                e.printStackTrace();
            }


   %>
  <body id="bodyid"  >
  <!-- onload="call('get');" -->
  <form name="instn_bran_form" id="instn_bran_form">

      <div align="center">
        <table cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Bank Branch Master Details</strong>
              </div>
            </td>
          </tr>
			 <tr class="table">
            <td>
              <div align="left">Bank Name:</div>
            </td>
            <td>
              <div align="left">
               <select name="inst_id" id="inst_id" style="width: 224px" onchange="call('get');">
                  <option value="0">---Bank Name---</option>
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
<option value="<%=valu.next()%>"><%=pyls.next() %></option>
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
          <input type="text" name="bran_id" id="bran_id" maxLength="4" size="2" disabled style="width: 106px"/>&nbsp;&nbsp;&nbsp;(System Generated)          		
          
          
              </div>
            </td>
          </tr>
          
          
          <tr class="table">
            <td>
              <div align="left">Branch Name:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="bran_name" id="bran_name" maxLength="50" size="30"  />
              </div>
            </td>
          </tr>
               <tr class="table">
            <td>
              <div align="left">Branch Short Name:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="bran_st_name" id="bran_st_name" maxLength="20" size="30"  />
              </div>
            </td>
          </tr>
         
         <tr class="table">
            <td>
              <div align="left">MICR Code:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="micr" id="micr" maxLength="20" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">IFSC Code:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="ifsc" id="ifsc" maxLength="20" size="30"  />
              </div>
            </td>
          </tr>
          
    <tr class="table">
            <td>
              <div align="left">Address 1:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr1" id="addr1" maxLength="30" size="75"  />
              </div>
            </td>
          </tr>  <tr class="table">
            <td>
              <div align="left">Address 2:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr2" id="addr2" maxLength="30" size="75"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Address 3:</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="addr3" id="addr3" maxLength="30" size="75"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">City:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="city" id="city" maxLength="30" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">Pincode:<font color="#e70000">*</font></div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="pincode" id="pincode" maxLength="10" onkeypress="return isNumberKey(event)" size="30"  />
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">District Code:</div>
            </td>
            <td>
              <div align="left">
                <select name="dist" id="dist" style="width: 224px">
                  <option value="0">---District Name---</option>
                  
                  
<%
try{
int nouse;
int n=1;


nouse = dist_code.size();

Iterator pyl= dist_code.iterator();
Iterator val= dist_name.iterator();
while(pyl.hasNext()){
while(n<=nouse)
{ %>
<option value="<%=pyl.next()%>"><%=val.next() %></option>
<%
n++;
}
}
}
catch(Exception e)
{
e.printStackTrace();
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

              <!--   <input type="button" name="validate" id="validate" value="VALIDATE" disabled="disabled"
                       onclick="call('validate')"/> -->

                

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
           <td class="table" style="width: 193px">
            Record&nbsp;Length&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" selected="selected">5</option>
                  <option value="10" >10</option>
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
            Select
          </th>
          <th>
            Bank Name
          </th>
          <th>
            Branch ID
          </th>
          <th >
           Branch Name
          </th>
          <th >
           Branch Short Name
          </th>
          
          <th >
           MICR Code
          </th>
          <th>
          IFSC Code
          </th>
          <th >
           Address1
          </th>
          <th >
           Address2
          </th>
          <th >
           Address3
          </th>
          <th >
           City
          </th>
           <th >
           Pincode
          </th>
          <th >
           Dist Name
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
                               <option value="HTML">HTML</option>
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