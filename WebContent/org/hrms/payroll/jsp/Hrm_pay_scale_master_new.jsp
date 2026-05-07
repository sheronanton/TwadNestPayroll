<%@page contentType="text/html" language="java" pageEncoding="ISO-8859-1"
        import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@ include file="//org/Security/jsps/Check_SessionJSPF.jspf"%>

<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="Cache-Control" content="No-Cache"/>
    <title>Pay Bill Sub Group Details</title>
     <script type="text/javascript" src="../script/NewOfficeAttachmentValidation1.js" >    
    </script>
    <script type="text/javascript" src="../script/selectOfficeAttached.js" >    
    </script>
    <script type="text/javascript"
            src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript" src="../script/Hrm_pay_scale_master_new.js">  </script>

    <link href="../../../../css/Sample3.css" rel="stylesheet" media="screen"/>
    <link href="../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>

    <style type="text/css">
.cal {font-family:verdana; font-size:12px;}
</style>
  </head>
  <script>
  function numbersonly1(e,t)
    {
       var unicode=e.charCode? e.charCode : e.keyCode;
       if(unicode==13)
        {
          try{t.blur();}catch(e){}
          return true;
        }
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
        }
     }
     
     </script>
 <%
  
  Connection con=null;
  PreparedStatement ps=null;
  ResultSet results=null;
  ResultSet results1=null;
  ResultSet results2=null;
  ResultSet rs=null;
  
  
  try
  {
  
            ResourceBundle rss=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";

            String strDriver=rss.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rss.getString("Config.DSN");
            String strhostname=rss.getString("Config.HOST_NAME");
            String strportno=rss.getString("Config.PORT_NUMBER");
            String strsid=rss.getString("Config.SID");
            String strdbusername=rss.getString("Config.USER_NAME");
            String strdbpassword=rss.getString("Config.PASSWORD");

           // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
             Class.forName(strDriver.trim());
             con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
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
           //COM_MST_OFFICES_VIEW
            ps=con.prepareStatement("SELECT aa.OFFICE_ID, " +
"  aa.office_name, " +
"  bb.ACCOUNTING_UNIT_ID " +
"FROM " +
"  (SELECT p.OFFICE_ID, " +
"    v.office_name " +
"  FROM HRM_EMP_CURRENT_POSTING p, " +
"    com_mst_offices_view v " +
"  WHERE EMPLOYEE_ID=? " +
"  AND v.office_id  = p.office_id " +
"  )aa " +
"LEFT OUTER JOIN " +
"  (SELECT * " +
"  FROM FAS_MST_ACCT_UNITS " +
"  WHERE accounting_unit_id NOT IN('999','5','6') " +
"  )bb " +
"ON aa.OFFICE_ID=bb.ACCOUNTING_UNIT_OFFICE_ID");
            ps.setInt(1,empid);
            results=ps.executeQuery();
                 if(results.next()) 
                 {
                    oid=results.getInt("OFFICE_ID");
                    oname=results.getString("office_name");
                    unit_id=results.getInt("ACCOUNTING_UNIT_ID");
                 
                 }
            results.close();
            ps.close();
           }
        catch(SQLException e)
    {
        System.out.println(e);
    }
  %>

   <body id="bodyid" onload="GetDetails()">
  
        <table  cellspacing="1" cellpadding="3" width="100%" class="table">
                    <tr>
                        <td class="tdH">
                            <center>                           
                            <h3>Pay Scale Master</h3>                            
                            </center>
                        </td>
                    </tr>                    
        </table>
        <form name="Hrm_pay_scale_master" id="Hrm_pay_scale_master">                
                                 
                            <table  cellspacing="3" cellpadding="1"  width="100%">
                                  
                                  
                               
           
         
           
                  <tr class="table">
                  <td>
                    <div align="left">
                     Service Group<font color="#e70000">*</font>
                    </div>
                  </td>
                  <td>
                    <div align="left">
                    <select name="cmbsgroup" id="cmbsgroup"  onchange="getDesignation()">
                <option value="">--Select Service Group--</option>
                        <%
          rs=null;
           try
           {
           ps=con.prepareStatement("select SERVICE_GROUP_ID,SERVICE_GROUP_NAME from HRM_MST_SERVICE_GROUP  order by SERVICE_GROUP_NAME");
            rs=ps.executeQuery();
              int strcode=0;
            String strname="";          
            while(rs.next())
            {
              
               
                strcode=rs.getInt("SERVICE_GROUP_ID");
                strname=rs.getString("SERVICE_GROUP_NAME");
                
                out.println("<option value='"+strcode+"'>"+strname+"</option>");
                
             }
          }
          catch(Exception e)
          {
            System.out.println("Exception in grid.."+e);
          }
          
                
        %>
               
               </select> 
                   
                      
                    </div>
                  </td>
                </tr>
               
          
                  <tr class="table">
                  <td>
                    <div align="left">
                      Designation Id<font color="#e70000">*</font>
                    </div>
                  </td>
                  <td>
                  <select id="desig_id" name="desig_id" onchange="getCadreId()">
                  <option value=""> --Select Designation Id--</option>
                  </select>
                  </td>
                  </tr>
         
         
         <tr class="table">
                  <td>
                    <div align="left">
                      Cadre Id<font color="#e70000">*</font>
                    </div>
                  </td>
                  <td>
                  <input type="text" id="cadre_id" name="cadre_id"  readonly="readonly" />
                  </td>
                  </tr>
            <tr>
                                                <td class="table" align="left">
                                                      Grade
                                                      
                                                </td>
                                                <td class="table" align="left">
                                                 <input type="radio"
                                                             checked="CHECKED"
                                                             value="Normal"
                                                             name="Office_Grade" id="Office_Grade1" ></input>
                                                      Normal&nbsp;
                                                      <input type="radio"
                                                             value="Selection"
                                                             name="Office_Grade" id="Office_Grade2"  ></input>
                                                      Selection&nbsp;
                                                      <input type="radio"
                                                             value="Special"
                                                             name="Office_Grade" id="Office_Grade3"  ></input>
                                                      Special
                                                       <input type="radio"
                                                             value="Super Grade"
                                                             name="Office_Grade" id="Office_Grade4" ></input>
                                                      Super Grade
                                                     
                                                </td>
                                          </tr>
         
          <tr>
			 <td>Pay Band</td>
			<td>  
			<select name="new_payband" id="new_payband"  onchange="getgradepay()">
			<option value=""  >--Select Pay Band--</option>
			<%
			   rs=null;
           try
           {
           String sql="select PAY_BAND_CODE,START_BASIC,END_BASIC from HRM_PAY_BAND_MST order by PAY_BAND_CODE";
           ps=con.prepareStatement(sql);
			  
			  rs=ps.executeQuery();
			  while(rs.next())
			  {
			out.println("<option value="+rs.getString("PAY_BAND_CODE")+">"+rs.getString("PAY_BAND_CODE")+":"+rs.getInt("START_BASIC")+"-"+rs.getInt("END_BASIC"));
			out.println("</option>");
			}
			  }
			  catch(Exception e)
			  {
			  System.out.println(e);
			  }
			   %>
			</select>
			 </td>
			</tr> 
			 <tr> 
			 <td>Grade Pay</td>
			<td> <select name="new_gpay"  id="new_gpay">
			<option value="" >--Select Grade Pay--</option>
			</select> <div id="image"> </div></td>
			</tr> 
			 <tr class="table">
          <td> <div align="left">
          Remarks<font color="#e70000"></font></div>
          </td>
          <td> <div align="left">
          <textarea rows="3" cols="30" id="Remarks" name="Remarks"></textarea>
           </div>
          </td>
          </tr>   
             <tr class="tdTitle">
                  <td colspan="3">
                  <div align="center">
                   <input type="button" name="add" id="add" value="ADD"
                       onclick="Add()"/>

                <input type="button" name="update" id="update"
                       onclick="updation()" value="UPDATE"/>

                <input type="button" name="delete1" id="delete1" value="DELETE"
                       onclick="deletion()"/>

                

                <input type="button" name="clear" id="clear" value="CLEAR" onclick="reloadPage()"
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
            Page Size<select name="cmbpagination" id="cmbpagination" onchange="changepagesize()">
                  <option value="5" >5</option>
                  <option value="10" selected="selected">10</option>
                  <option value="15">15</option>
                  <option value="20">20</option>
                </select>
          </td>
          
        </tr>
      </table>


      <table id="mytable" align="center"  cellspacing="3" cellpadding="2" border="1" width="100%">
          <tr class="tdH">
            <th >
              Select 
            </th>
            <th>
           Desigantion Id
            </th>
            <th>
            Grade
            </th>
            <th>
           Pay band
            </th>
            <th>
           Grade Pay
            </th>
           
           <th>
           Remarks
            </th> 
          </tr>
          <tbody id="tb" class="table">

          </tbody>
        </table>
    <table id="Exit" cellspacing="2" cellpadding="3" border="1" width="100%"
             align="center">
              <tr>
         <td style="width: 139px" class="tdH">
         <center>Pages 
          <!-- onchange="changepage()"  -->
          <select name="cmbpage" id="cmbpage" onchange="changepage()" ></select></center>
        </td>
          </tr>
      
      </table>

    </form>
    </body>
</html>