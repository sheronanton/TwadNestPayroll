<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page session="false" contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile,Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver"%>
<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf" %>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <title>Pay Matrix Data 7th</title>
     <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
      <script type="text/javascript" src="../../Library/scripts/checkDate.js"></script>
      <script type="text/javascript" src="../../Library/scripts/CalendarControl.js"></script>
        <script type="text/javascript" src="../../../../Security/scripts/tabpane.js"></script>
       <script type="text/javascript" src="../script/pay_matrix_data_7th.js"></script>
        <script type="text/javascript" src="../../../../../../org/Library/scripts/comJS.js"></script>
     
            <link href="../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />
    <link href="../../../css/CalendarControl.css" rel="stylesheet" media="screen"/> 
          
          <style type="text/css">
                .divClass{display: none;  }                                
          </style>
          <script type="text/javascript">
function generatepdf(){
	
	   var reportType=document.getElementById("output").value;
       url="../../../../pay_matrix_data_7th?reportType="+ reportType;
       document.pay_matrix_data_7th.action=url;
       document.pay_matrix_data_7th.method="POST";
       document.pay_matrix_data_7th.submit();
}
</script>
  </head>
  <body onload="getvalue()">
   <%
   Connection connection=null;
   Statement statement=null;
   ResultSet results=null;   
   PreparedStatement ps4=null;
   ResultSet rs4=null;

  try
  {
	  LoadDriver driver=new LoadDriver();
  	connection=driver.getConnection();

       
       try
       {
            statement=connection.createStatement();
            connection.clearWarnings();
       }
       catch(SQLException e)
       {
              System.out.println("Exception in creating statement:"+e);
              return;
       }          
  }
  catch(Exception e)
  {         
         System.out.println("Exception in openeing connection:"+e);
         return;
  }  
 %>  
 <%
          
          PreparedStatement ps=null;
          ResultSet rs1=null;
 
          HttpSession session=request.getSession(false);
          UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
          
          System.out.println("user id::"+empProfile.getEmployeeId());
          int empid=empProfile.getEmployeeId();
        
  
  %>
        <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
                    <tr>
                        <td class="tdH">
                            <center>                           
                            <h3>Pay Matrix Data 7th</h3>                           
                            </center>
                        </td>
                    </tr>                    
        </table>
        
        
       


        
        
        <form name="pay_matrix_data_7th" id="pay_matrix_data_7th">                
              
                      
         <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">

          <tr class="tdTitle">
            <td colspan="2">
              <div align="left">
                <strong>Pay Matrix Data 7th</strong>
              </div>
            </td>
          </tr>
           <tr class="table">
            <td>
              <div align="left">
              Pay Level Id<font color="#ff2121">*</font>
            </div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="pay_lvl_id" id="pay_lvl_id" size="6" maxlength="6"  onkeypress="return numbersonly1(event,this);">
              </div>
            </td>
          </tr>
          
          
           <tr class="table">
            <td>
              <div align="left">
              List Serial Number<font color="#ff2121">*</font>
            </div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="list_srl_no" id="list_srl_no" size="6" maxlength="6"  onkeypress="return numbersonly1(event,this);" onblur="getAvailable()">
              </div>
            </td>
          </tr>
          
          
           <tr class="table">
            <td>
              <div align="left">
              Pay Fixation Amount<font color="#ff2121">*</font>
            </div>
            </td>
            <td>
              <div align="left">
               <input type="text" name="pay_fix_amt" id="pay_fix_amt" size="6" maxlength="6"  onkeypress="return numbersonly1(event,this);" >
              </div>
            </td>
          </tr>
          
           <tr class="table">
            <td>
              <div align="left">Old Grade Pay</div>
            </td>
            <td>
              <div align="left">
                               <input type="text" name="old_grd_pay" id="old_grd_pay" size="6" maxlength="6"  onkeypress="return numbersonly1(event,this);" >
                  
              </div>
            </td>
          </tr>
          
              <tr class="table">
            <td>
              <div align="left">Old Pay Band Id</div>
            </td>
            <td>
              <div align="left">
                <input type="text" name="old_pay_bnd_id" id="old_pay_bnd_id" 
                        maxlength="30" size="30"/>                       
              </div>
            </td>
          </tr>
          
     
          
          <!--  >tr class="tdTitle">
            <td colspan="2"><strong>CPS No. Details</strong>
            </td>
          </tr-->
          
    
     
           <tr class="table" >
        <td align="center" class="tdH" colspan="2">
            <input type="button" value="Add" name="Addbtn" id="Addbtn" onclick="Insertion();" >
            <input type="button" style="display: none" value="Update" name="Upbtn" id="Upbtn" onclick="Updation();"/>
            <input type="button" style="display: none" value="Validate" name="valbtn" id="valbtn" onclick="Validation();"/>
            <input type="button" style="display: none" value="Delete" name="delbtn" id="delbtn" onclick="Deletion();"/>
            <input type="button" value="Clear" name="Clear" id="Clear" onclick="clearAll();" >
            <input type="button" value="Exit" onclick="self.close();">
        </td>
        </tr>
        </table>
              <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
		<tr style=" background-color: rgb(181,195,246);">
          <td class="tdH"><b>Existing Details</b></td>
           <td class="tdH" style="width: 266px"><b>
           Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select>
            Page Size</b><select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5"  >5</option>
                  <option value="10" >10</option>
                  <option value="15">15</option>
                  <option value="20"  >20</option>
                   <option value="40" selected="selected">40</option>
                </select>
          </td>
          
        </tr>
      </table>
      
    <table cellspacing="3" cellpadding="2" border="1" width="90%" align="center" style="border-collapse: collapse">
      <tr height="30" class="tdH">
      <td  align="center">Select </td>
      <td  align="center">Pay Level Id</td>
      <td  align="center">List Serial Number</td>   
      <td  align="center">Pay Fixation Amount</td>
      <td  align="center">Old Grade Pay</td>
      <td  align="center">Old Pay Band Id</td>
    
     
       </tr>
       <tbody id="grid">
       
       </tbody>
     
         </table>
           
     <table align="center"  cellspacing="3" cellpadding="2" border="1" width="90%" style="border-collapse: collapse">
              <tr style=" background-color: rgb(181,195,246);">
         <td style="width: 139px" class="tdH">
         
        <div align="center">
         <select name="output" id="output"><option value="PDF">PDF</option></select>
         <input type="button" name="print" id="print" value="Print" onclick="generatepdf()"></div>
         </td>
         </tr>
         </table>
        
                        </form>
                    </body>
</html>