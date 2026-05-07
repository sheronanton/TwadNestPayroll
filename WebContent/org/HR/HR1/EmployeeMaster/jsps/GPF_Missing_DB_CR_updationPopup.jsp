<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>

<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<jsp:useBean id="r" class="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean" />
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html;charset=windows-1252"/>
   
    <title>GPF Missing credit/Debit Updation</title>
  
 
    <link href="../../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
<script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
 <script type="text/javascript" src="../scripts/GPF_Missing_DB_CR_validation.js">  </script>
   <script type="text/javascript"  src="../../../../../Library/scripts/checkDate.js"></script>
        <script type="text/javascript" src="../scripts/CalendarControl.js"></script>
        
  </head>
 <body  onload="subDetails('<%=request.getParameter("select")!=null?request.getParameter("select"):""%>','<%=request.getParameter("year")!=null?request.getParameter("year"):""%>',
 '<%=request.getParameter("month")!=null?request.getParameter("month"):""%>','<%=request.getParameter("type")!=null?request.getParameter("type"):""%>','<%=request.getParameter("fin_year")!=null?request.getParameter("fin_year"):""%>',
 '<%=request.getParameter("category")!=null?request.getParameter("category"):""%>','<%=request.getParameter("intyear")!=null?request.getParameter("intyear"):""  %>','<%=request.getParameter("intmonth")!=null?request.getParameter("intmonth"):""  %>'
 ,'<%=request.getParameter("head")!=null?request.getParameter("head"):"" %>','<%=request.getParameter("gpf")!=null?request.getParameter("gpf"):"" %>')">
  <form  name="GPF_missing_cr_db_validation">
      <%
      System.out.print("Check1---------------");
       Connection con=null;
    ResultSet rs=null;
    PreparedStatement ps=null;
    String type=null;
    String spl_hcode=null;
    ArrayList spl_achead=new ArrayList();
    ArrayList atype=new ArrayList();
  try{
   
   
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
  try
  {
	  ps=con.prepareStatement("select type,ac_head from HRM_GPF_SPL_ACHEAD");
	  results=ps.executeQuery();
	  while(results.next())
	  {
		  type=results.getString("type");
		  spl_hcode=results.getString("ac_head");
		  spl_achead.add(spl_hcode);
		  atype.add(type);
	  }
  }
  catch(Exception e)
  {
	System.out.println("Exception in "+e);  
  }
  System.out.print("Check2---------------");
  %>
   
        <table cellspacing="3" cellpadding="2" border="1" width="100%" >
          <tr class="tdH">
            <td colspan="2">
              <div align="center">
                <strong>Updataion Form  for GPF Missing Credit/Debit</strong>
              </div>
            </td>
          </tr>
         
          <tr class="tdH">
            <td colspan="2">
              <div align="center"><b>HO Journal Details</b></div>
            </td>
          </tr>
          <tr class="table">
            <td>
              <div align="left">HO Journal Id</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="jid" id="jid" maxlength="10" value="<%=request.getParameter("journalId")!=null?request.getParameter("journalId"):"" %>" size="8" class="disab" readonly="readonly"/>
              </div>
            </td>
          </tr>
          <tr  class="table">
	<td align="left">Select &nbsp;&nbsp;</td>
	<td>
		<input type="radio" value="reg" name="category_type" checked="checked"  onclick="show_category()" disabled/> Regular
		<input type="radio" value="imp" name="category_type"  onclick="show_category()" disabled/>Impound
	    <div align="left" id="imp_types" style="display:none" >
           <select name="impound_type" id="impound_type" disabled>
           <option value="0" >--Select Impound Type--</option>
           <%
           ArrayList impoundTypes_list=new ArrayList();  
           ArrayList impoundTypes_desc_list=new ArrayList();
          try{
          ps=con.prepareStatement("select impound_type_id,impound_type_desc from HRM_GPF_MST_IMPOUND_TYPES " );
        ResultSet  result=ps.executeQuery();
          while(result.next()) 
          {
         	  	impoundTypes_list.add(result.getString("Impound_type_id"));
         		impoundTypes_desc_list.add(result.getString("impound_type_desc"));
          }
          result.close();
          ps.close();
          }
          catch(Exception e){
         	 System.out.println("Exception in connection...."+e);
          }
           int size=impoundTypes_list.size();
              for(int j=0;j<size;j++)
              { 
           %>
          <option value="<%=(String)impoundTypes_list.get(j)%>">  <%=(String)impoundTypes_desc_list.get(j)%>  </option> 
           <%  
           }
              
              }  catch(Exception e)
              {
              System.out.println(e);
              }
              
           %>
           </select>
       </div>
    </td>
	
</tr>
          <tr>
	<td>Select</td><td><input type="radio" name="typecredit" onchange="show()" value="AC_Head"  />SPL A/C Head
	<input type="radio" name="typecredit" value="Other_gpfno" onchange="show()" class="disab"  />Other GPF_NO</td>
</tr>
<tr>
<td colspan="2" >
<table id="AC_Head" style="display:none">
<tr>

	<td>AC Head code</td> 
	<td>
	<!--  <input type="text" name="ac_head_code" id="ac_head_code" onblur="acheadcode()" value="<%=request.getParameter("head")!=null?request.getParameter("head"):"" %>" />
	--><select name="ac_head_code" id="ac_head_code" onchange="splacheadcode()" onblur="acheadcode()" >
	<option value='0'>--Select Spl Head Code-- </option>
	<%
	for (int i=0;i<spl_achead.size();i++){
		%>
	
	<option value='<%=spl_achead.get(i)%>' 
	><%=spl_achead.get(i)%></option>
	<%} %>
	</select>
	</td>
	
</tr>
<tr>
	<td>Description</td> 
	<td><input type="text" id="descr"  size="40" ></input></td>
	
	
</tr>

</table>
</td>
</tr>
<tr>
<td colspan="2">
<table id="Other_gpfno"  style="display:none" >
          <tr class="table">
            <td>
              <div align="left">GPF No</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="txtGpfNo" id="txtGpfNo"
                         onblur="getgpf()"
/><img src="../../../../../images/c-lovi.gif" width="20"
                     height="20" alt="empList" onclick="servicepopup1();"></img>
              </div>
            </td>
          </tr>
          <tr  class="table">
	<td align="left">Employee Name</td> 
	<td align="left"><input type="text" id="emp_name" disabled="disabled" /></td>
</tr>
    </table>  </td></tr>    <tr class="table">
            <td>
              <div align="left">Amount</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="amt" id="amt"
                       value="<%=request.getParameter("amt")!=null?request.getParameter("amt"):"" %>" 
                       />
              </div>
            </td>
          </tr>
         <% Calendar cal=Calendar.getInstance();
int year=cal.get(Calendar.YEAR);
int month = cal.get(Calendar.MONTH) + 1;

String slipyear="";
try{
     ps=con.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED" );
           
         ResultSet results=ps.executeQuery();
                 if(results.next()) 
                 {
                 slipyear=results.getString("SLIP_ISSUED_FIN_YEAR");
                 }
     }
  catch(Exception e)
                 {
                 e.printStackTrace();
                 }
              String strArr[] = slipyear.split("-");   
             int intyear=Integer.parseInt(strArr[1].replace(" ",""));

%>
 <tr class="table">
            <td>
              <div align="left">Relating Month &amp; Year</div>
            </td>
            <td>
              <div align="left">
                Year : 
                <select name="rel_year" id="rel_year" onchange="selectMonth()" >
               <% for(int i=year;i>=1971;i--) { %>
               <option value="<%=i%>"  ><%=i %></option>
               <%} %>
                                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="rel_month" id="rel_month" >
                
                </select>
              </div>
            </td>
          </tr>
          <tr class="table">
            <td>
             <div align="left" id="intrestDiv1" style="display: none">
            <input type="hidden" name="IntCalDate" id="IntCalDate">
              <div align="left">Interest calculate Month &amp; Year</div></div>
            </td>
            <td>
              <div align="left" id="intrestDiv" style="display: none">
                Year : 
                <select name="int_year" id="int_year" onchange="selectMonth1('<%=intyear %>')">
                 <option value="0">Select</option>
               <%for(int i=1971;i<intyear;i++){ %>
              
               <option value="<%=i%>"><%=i %></option>
               <%} %>
                  <option value="<%=intyear %>" > <%=intyear %>     </option>
                </select>
                 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                Month : 
                <select name="int_month" id="int_month" >
                
                </select>
              </div>
            </td>
          </tr>
         <tr  class="table">
	<td align="left">Select &nbsp;&nbsp;</td><td><input type="radio" value="CR" name="missing_type"   onclick="show1()"/> Missing Credit
	<input type="radio" value="DB" name="missing_type"  onclick="show1()"/>Missing Debit</td>
	
</tr>
          
       
             
             
               <input type="hidden" name="oldamt" value="<%=request.getParameter("amt")!=null?request.getParameter("amt"):"" %>"> 
                <input type="hidden" name="oldtype" value="<%=request.getParameter("type")!=null?request.getParameter("type"):""%>"> 
                 <input type="hidden" name="oldgpf" value="<%=request.getParameter("gpf")!=null?request.getParameter("gpf"):"" %>">
                  <input type="hidden" name="oldhead" value="<%=request.getParameter("head")!=null?request.getParameter("head"):"" %>">
            
           
<tr  class="table">
	<td align="center" colspan="2">
		
		<input type="button" value="Update" onclick="javascript:update()"/>
		<input type="button" value="close" onclick="window.close();"/>
	</td>
</tr>


          </table>
         
          </form></body></html>