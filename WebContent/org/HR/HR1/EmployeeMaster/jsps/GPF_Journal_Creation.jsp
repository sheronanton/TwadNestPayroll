<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page session="false"  contentType="text/html;charset=windows-1252"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
	<title>GPF Journal Creation</title>
	<link href="../../../../../css/Sample3.css" rel="stylesheet"  media="screen"/>
    <link href="../../../../../css/CalendarControl.css" rel="stylesheet" media="screen"/>
    <link href='../../../../../css/Fas_Account.css' rel='stylesheet' media='screen'/>
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <script type="text/javascript"  src="../../../../../org/Library/scripts/checkDate.js"></script>
    <script type="text/javascript" src="../scripts/GPF_Journal_Creation_js.js"></script>
  
    <script type="text/javascript" src="../../../../../org/FAS/FAS1/CalendarCtrl.js"></script>
    <script type="text/javascript"   src="../../../../Security/scripts/tabpane.js"></script> 
    <script type="text/javascript" src="<%=request.getContextPath()%>/org/FAS/FAS1/CommonControls/scripts/Cheque_Number_Check_forPAY.js"></script>
 	<script type="text/javascript" src="../../../../../org/FAS/FAS1/ReceiptSystem/scripts/Com_Popup_XMLreq_SL.js"></script> 
    <script type="text/javascript" src="../../../../../org/FAS/FAS1/ReceiptSystem/scripts/Com_Function_SL_Case.js"></script> 
     <script type="text/javascript" src="../../../../../org/FAS/FAS1/CommonControls/scripts/Sub_Ledger_Type_Applicable.js"></script>
     <script type="text/javascript" src="../../../../../org/FAS/FAS1/ReceiptSystem/scripts/Common_ReceiptType.js"></script> 
     	
 
</head>
  
<body onload="loadDate();callCrDr('CR');calling();" bgcolor="rgb(255,255,225)">
<table cellspacing="1" cellpadding="3" width="100%" >
      <tr class="tdH">
        <td colspan="2">
          <div align="center">
            <font size="4">GPF Journal</font>
          </div>
        </td>
      </tr>
    </table>
 <form name="GPF_Journal" id="GPF_Journal" method="post" action="../../../../../GPF_Journal_Creation?Command=Add" onsubmit="return checkNull()">
     <%
              Connection con=null;
              ResultSet rs=null,rs2=null;
              PreparedStatement ps=null,ps2=null;
              ResultSet results=null;
              ResultSet results1=null;
              ResultSet results2=null;
              try
                  {
                 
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
                    System.out.println("Exception in connection...."+e);
                  }
          %>
          <%
            HttpSession session=request.getSession(false);
            UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
             
            System.out.println("user id::"+empProfile.getEmployeeId());
            int empid=empProfile.getEmployeeId();
            int  oid=0;
            String oname="";
  
            try
            {
                    ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
                    ps.setInt(1,empid);
                    results=ps.executeQuery();
                         if(results.next())
                         {
                            oid=results.getInt("OFFICE_ID");
                         }
                    results.close();
                    ps.close();
                    ps=con.prepareStatement("select OFFICE_NAME from COM_MST_OFFICES where OFFICE_ID=?" );
                    ps.setInt(1,oid);
                    results=ps.executeQuery();
                         if(results.next())
                         {
                            oname=results.getString("OFFICE_NAME");
                          }
                    results.close();
                    ps.close();
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
  
         %>
      <div class="tab-pane" id="tab-pane-1">
        <div class="tab-page">
          <h2 class="tab" > General </h2>
         <div align="center">
      <table cellspacing="1" cellpadding="2" border="1" width="100%">
             <tr class="table">
                 <td>
                          <div align="left">
                            Accounting Unit Id
                            <font color="#ff2121">*</font>
                          </div>
                       </td>
                       <td>
                        <div align="left">
                          <select size="1" name="cmbAcc_UnitCode" id="cmbAcc_UnitCode" tabindex="1">
           
                        <%
                          int unitid=0;
                          String unitname="";
                          System.out.println("office id::::::::::::::::::;"+oid);
                          try
                          {
                            if(oid==5000)
                            {
                            String getWing="select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id not in('999','5','6')order by accounting_unit_name";
                            ps=con.prepareStatement(getWing);
                           
                            rs=ps.executeQuery();
                                     
                            while(rs.next())
                               {
                                   out.println("<option value="+rs.getInt("accounting_unit_id")+">"+rs.getString("accounting_unit_name")+"</option>");
                                   unitid=rs.getInt("ACCOUNTING_UNIT_ID");
                                 
                                  System.out.println("..accounting_unit_id"+rs.getInt("accounting_unit_id"));
                                  System.out.println(".."+rs.getString("accounting_unit_name"));
                               
                              }
                              System.out.println(oid+" "+oname);
                              ps.close();
                              rs.close();
                             }
                                  else
                                  {
                                    ps=con.prepareStatement("select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID=(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID=?)");
                                    ps.setInt(1,oid);
                                    rs=ps.executeQuery();
                                      if(rs.next())
                                      {
                                      System.out.println(rs.getInt("ACCOUNTING_UNIT_ID"));
                                      System.out.println(rs.getString("ACCOUNTING_UNIT_NAME"));
                                      out.println("<option value="+rs.getInt("ACCOUNTING_UNIT_ID")+" >"+rs.getString("ACCOUNTING_UNIT_NAME")+"</option>");
                                      unitid=rs.getInt("ACCOUNTING_UNIT_ID");
                                      }
                                      ps.close();
                                      rs.close();
                                  }
                              }
                              catch(Exception e)
                                {
                                System.out.println("here");
                                    System.out.println(e);
                                }
                                 %>
                        </select>
                        </div>
                        </td>
                </tr>
              <tr class="table">
                <td>
                  <div align="left">
                    Accounting For Office Id
                    <font color="#ff2121">*</font>
                  </div>
                </td>
                <td>
                  <div align="left">
                    <select size="1" name="cmbOffice_code" id="cmbOffice_code" tabindex="2">
                     
                      <%
                   System.out.println("here");
                   System.out.println(oid+"  " +oname);
                try
                {
                   if(oid==5000)
                    {
                        out.println("<option value="+oid+">"+"HEAD OFFICE"+"</option>");
                    }
                    else
                    {
                        ps=con.prepareStatement("select ACCOUNTING_UNIT_ID, ACCOUNTING_FOR_OFFICE_ID  from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_UNIT_ID=?");
                        ps.setInt(1,unitid);
                        rs=ps.executeQuery();
                        while(rs.next())
                        {
                        ps2=con.prepareStatement("select OFFICE_NAME from COM_MST_OFFICES where OFFICE_ID=?");
                        ps2.setInt(1,rs.getInt("ACCOUNTING_FOR_OFFICE_ID"));
                        rs2=ps2.executeQuery();
                        if(rs2.next())
                        out.println("<option value="+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+">"+rs2.getString("OFFICE_NAME")+"</option>");
                        }
                    }
                }
                catch(Exception e)
                {
                System.out.println("Exception in Office combo..."+e);
                }
                finally
                {
                rs.close();
                ps.close();
                } 
                %>
                </select>
                </div>
                </td>
                </tr>             
              <tr class="table">
	              	<td>
	                      <div align="left">
	                        Journal Type
	                        <font color="#ff2121">*</font>
	                      </div>
	                </td>
	                <td align="left">
	               		 <input type="hidden" name="journal_type_code" id="journal_type_code" value=72 />
                                 <input type="text" name="journal_type_desc" id="journal_type_desc"  maxlength="24" size="21" value="GPF Adjustment Journal"/>
                                
	                </td>
              </tr>
               <tr class="table">
                    <td>
                      <div align="left">
                        Date
                        <font color="#ff2121">*</font>
                      </div>
                    </td>
                    <td>
                      <div align="left">
                        <input type="text" name="txtCrea_date" id="txtCrea_date" 
                               maxlength="10" size="11"
                               onfocus="javascript:vDateType='3';"
                               onkeypress="return calins(event,this);"
                               onblur="return call_date(this);"/>
                         
                        <img src="../../../../../images/calendr3.gif"
                             onclick="showCalendarControl(document.GPF_Journal.txtCrea_date,1);"
                             alt="Show Calendar"></img>                        
                      </div> 
                    </td>
              </tr>
              <tr class="table">
	              	<td>
	                      <div align="left">
	                        Cash Book Year
                              </div>
	                </td>
	                <td align="left">
	               		 <input type="text" name="cashbookyear" id="cashbookyear" readonly="readonly"/>
	                </td>
              </tr>
              <tr class="table">
	              	<td>
	                      <div align="left">
	                        Cash Book Month
                              </div>
	                </td>
                        <td align="left">
                          <input type="text" name="cashbookmonth" id="cashbookmonth" readonly="readonly"/>
                        </td>
              </tr>
              <tr class="table">
                    <td>
                      <div align="left">Account Head Code</div>
                    </td>
                    <td>
                      <div align="left">
                      <input type="text" name="acc_head_code" id="acc_head_code" >
                           <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="AccountNumberList" onclick="changeAccCode();"></img>
                        </div>
                    </td>
              </tr> 
               <tr class="table">
                    <td>
                      <div align="left">
                      CR DR Indicator<font color="#ff2121">*</font> 
                      </div>
                    </td>
                    <td>
                      <div align="left">
                        <input type="radio" name=crdrIndicator id=crdrIndicator value="CR" checked onclick="callCrDr(this.value)"></input> Credit
                        <input type="radio" name=crdrIndicator id=crdrIndicator value="DR" onclick="callCrDr(this.value)"></input> Debit
                      </div>
                    </td>
              </tr>
              <tr class="table">
                    <td>
	                 <div align="left">Adjusted for Year & Month</div>
	            </td>
                    <td align="left">
                      <input type="text" name="ACYear" id="ACYear" readonly="readonly" />
                      <input type="text" name="ACMonth" id="ACMonth" readonly="readonly"/>
                    </td>      
              </tr>
              <tr class="table">
                    <td>
                      <div align="left">
                         Total Amount  
                      </div>
                    </td>
                    <td>
                      <div align="left">
                        <input type="text" name="general_amount" id="general_amount" onkeypress="return limit_amt(this,event);" size="16" onblur="valid_amt(this);" readonly="readonly"></input>
                      </div>
                    </td>
              </tr> 
              <tr class="table">
                    <td>
                      <div align="left">Particulars</div>
                    </td>
                    <td>
                      <div align="left">
                        <textarea name="txtRemarks" id="txtRemarks" cols="70" onkeypress="return check_leng(this.value);"
                                  rows="3" ></textarea>
                      </div>
                    </td>
              </tr> 
       </table>
    </div>
    </div>
    
     <div class="tab-page" id="gd" >
      <h2 class="tab" > Details</h2>
      <div align="center">
               <table cellspacing="1" cellpadding="2" border="1" width="100%">
            
              <tr>
                <td colspan="2">
                  <div id="sub_ledge_dis" >
                    <table cellspacing="1" cellpadding="2" border="1"
                           width="100%">
                        <tr class="table">
                                <td>
                                  <div align="left">
                                    Account Head Code 
                                    <font color="#ff2121">*</font>
                                  </div>
                                </td>
                                <td>
                                  <div align="left">
                                    <input type="text" name="txtAcc_HeadCode" 
                                           id="txtAcc_HeadCode" maxlength="6" 
                                            onkeypress="return numbersonly(event)"
                                            onchange="sixdigit();" 
                                            onblur="doFunction('checkCode','null')"   
                                            size="9"/>  
                                    <img src="../../../../../images/c-lovi.gif" width="20" 
                                             height="20" alt="AccountHeadList"
                                             onclick="AccHeadpopup();"></img>
                                    <input type="text" name="txtAcc_HeadDesc" readonly="readonly" 
                                           id="txtAcc_HeadDesc" style="background-color: #ececec"  maxlength="125" size="70"/>
                                  </div>
                                </td>
                         </tr>
             
                        <tr class="table">
                                   <td>
                                     <div align="left">
                                       CR/DR
                                       <font color="#ff2121">*</font>
                                     </div>
                                   </td>
                                   <td>
                                     <div align="left">
                                       <input type="radio" name="rad_sub_CR_DR" id="rad_sub_CR_DR" 
                                               value="CR"/>Credit
                                                                           &nbsp;&nbsp;&nbsp;&nbsp; 
                                       <input type="radio" name="rad_sub_CR_DR" id="rad_sub_CR_DR" 
                                              value="DR"/>Debit &nbsp;&nbsp;&nbsp;&nbsp; 
                                       
                                     </div>
                                   </td>
		              </tr>
                                  <tr class="table">
                                    <td width="40%">
                                      <div align="left">Sub-Ledger Type <font color="#ff2121">*</font> </div>
                                    </td>
                                    <td width="60%">
                                      <div align="left">
                                       <select size="1" name="cmbSL_type" id="cmbSL_type" onchange="doFunction('Load_SL_Code',this.value);">
                                          <option value="">--Select Type--</option>
                                        </select>
                                        <input type="hidden" name="cmbMas_SL_type" id="cmbMas_SL_type"/>
                                        <input type="hidden" name="cmbMas_SL_Code" id="cmbMas_SL_Code"/>
                                      </div>
                                    </td>
                           </tr>
                           <tr class="table">
                                    <td width="40%">
                                      <div align="left">Sub-Ledger Code <font color="#ff2121">*</font> </div>
                                    </td>
                                  <td width="60%">
                                <table align="left">
                                 <tr align="left">
                                 <td>
                                      <div align="left">
                                            <select size="1" name="cmbSL_Code" id="cmbSL_Code" >
                                                    
                                              <option value="">--Select Code--</option>
                                            </select>
                                      </div>
                                  </td>
                                  <td>
                                      <div align="left" id="offlist_div_trans"  style="display:none">
                                        <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="OfficeList" onclick="jobpopup_trans();"></img>
                                        <input type="text" name="txtOfficeID_trs" id="txtOfficeID_trs" maxlength="4" size="5"    onblur="trs_office(this.value);" />
                                      </div>
                                      <div align="left" id="emplist_div_trans"  style="display:none">
                                                <img src="../../../../../images/c-lovi.gif" width="20" height="20" alt="empList" onclick="employee_popup_trans();"></img>
                                                <input type="text" name="txtEmpID_trs" id="txtEmpID_trs" maxlength="5" size="5"  onblur="trs_employee(this.value);" />
                                     </div>
                                   </td>
                                 
                                </tr>
                               </table>
                            </td>
                          </tr>
                                
                           <tr class="table">
                                    <td>
                                      <div align="left">
                                         Bill No 
                                      </div>
                                    </td>
                                    <td>
                                      <div align="left">
                                        <input type="text" name="bill_no" id="bill_no" />
                                      </div>
                                    </td>
                         </tr>
                         <tr class="table">
                                    <td>
                                      <div align="left">
                                         Bill Type 
                                       
                                      </div>
                                    </td>
                                    <td>
                                      <div align="left">
                                        <input type="text" name="bill_type" id="bill_type" maxlength="17" size="18" />
                                      </div>
                                    </td>
                         </tr>
                         <tr class="table">
                                    <td>
                                      <div align="left">
                                         Bill Date 
                                       
                                      </div>
                                    </td>
                                  <td>
                                  <div align="left">
                                    <input type="text" name="bill_date" id="bill_date" maxlength="10" size="11"
                                           onfocus="javascript:vDateType='3';"
                                           onkeypress="return calins(event,this);"
                                           onblur="return call_date(this);"/>
                                    <img src="../../../../../images/calendr3.gif"
                                         onclick="showCalendarControl(document.GPF_Journal.bill_date,1);"
                                         alt="Show Calendar"></img>                        
                                  </div> 
                                </td>
                         </tr>
                          <tr class="table">
                                    <td>
                                      <div align="left">
                                         Amount 
                                        <font color="#ff2121">*</font>
                                      </div>
                                    </td>
                                    <td>
                                      <div align="left">
                                        <input type="text" name="detail_amount" id="detail_amount" maxlength="17" onkeypress="return limit_amt(this,event);" size="18" onblur="valid_amt(this);" />
                                      </div>
                                    </td>
                         </tr>
                         <tr class="table">
                                 <td>
			                  <div align="left">
			                     Adjusted Against Year 
			                    <font color="#ff2121">*</font>
			                  </div>
			         </td>
			         <td>
			                  <div align="left">
			                    <input type="text" name="against_year" id="against_year" onchange="checkYr();" maxlength="17" size="18" />
			                  </div>
			          </td>
                                                  
                         </tr>
                          <tr class="table">
                                <td>
			                  <div align="left">
			                     Adjusted Against Month 
			                    <font color="#ff2121">*</font>
			                  </div>
			         </td>
			         <td>
			                  <div align="left">
			                    <input type="text" name="against_month" id="against_month" onchange="checkMn();" maxlength="17" size="18" />
			                  </div>
			          </td>
                                                  
                         </tr>
		              
                         <tr class="table">
			                <td>
			                  <div align="left"> Particulars</div>
			                </td>
			                <td>
			                  <div align="left">
			                     <textarea rows="4"  cols="50" id="txtParticular" name="txtParticular" ></textarea>
			                  </div>
			                </td>
			           </tr>   
			           
			          		              
	                   <tr class="tdH">
	                         <td colspan="2" height="23">
	                              <div align="center">
	                                 <table border="0">
	                                   <tr><td>
	                                       <input type="button" name="cmdadd" id="cmdadd"
	                                              value="ADD" onclick="load_grid('ADD_GRID')" style="display:block" /></td>
	                                       <td>
	                                       <input type="button" name="cmdupdate" value="UPDATE"
	                                              id="cmdupdate" onclick="load_grid('update_GRID')"
	                                              style="display:none" /></td>
	                                       <td><input type="button" name="cmddelete" value="DELETE"
	                                              id="cmddelete" onclick="delete_GRID()"
	                                              disabled="disabled" /></td>
	                                       <td><input type="button" name="cmdclear" value="CLEAR ALL"
	                                              id="cmdclear" onclick="clearall()" /></td>
	                                 </tr>
	                             </table>
	                             </div>
	                         </td>
	                   </tr>
                    </table>
                  </div>
                  
                  <div id="grid" style="display:block">
                    <table id="mytable" cellspacing="3" cellpadding="2"
                           border="1" width="100%">
                      
                          <tr class="tdH">
                            <th>select</th>
                            <th>Account Head Code & Desc</th>
                            <th >CR/DR</th> 
                            <th >SL Type</th> 
                            <th >SL Code</th>
                            <th >Amount</th> 
                            <th >Adjusted Against Year</th>     
                            <th >Adjusted Against Month</th>
                            <th >Particulars </th>
                          </tr>
                      
                       <tbody id="grid_body" class="table" align="left" >
                       </tbody>
                    </table>
                  </div>
                </td>
              </tr>
            </table>
      </div>
      </div>
      </div>
   
        <br>
      <div align="center">
        <table cellspacing="1" cellpadding="3" width="100%">
          <tr class="tdH">
            <td>
              <div align="center">
                <input type="submit" name="butSub" id="butSub" value="SUBMIT"/>
                 &nbsp;&nbsp;&nbsp; 
               <input type="button" name="butCan" id="butCan" value="CANCEL"
                       onclick="clrForm('cancel');"/>
                 &nbsp;&nbsp;&nbsp; 
                <input type="button" name="butCan" id="butCan" value="EXIT"
                       onclick="javascript:self.close();"/>
              </div>
            </td>
          </tr>
        </table>
      </div>
  </form>
	<script type="text/javascript" language="javascript">

	    function loadDate()
                {
	   	 var today= new Date(); 
         var day=today.getDate();
          var month=today.getMonth();
          month=month+1;
          
          if(day<=9 && day>=1)
          day="0"+day;
          if(month<=9 && month>=1)
          month="0"+month;
          var year=today.getFullYear(); 
          if(year < 1900) year += 1900;                
          document.GPF_Journal.txtCrea_date.value=day+"/"+month+"/"+year; 
          document.getElementById("cashbookyear").value= year; 
       //  document.GPF_Journal.cashbookyear.value=year;
          
           var month1;
           if(month==01){month1="Jan"}
           else if(month==02){month1="Feb"}
           else if(month==03){month1="Mar"}
           else if(month==04){month1="Apr"}
           else if(month==05){month1="May"}
           else if(month==06){month1="Jun"}
           else if(month==07){month1="Jul"}
           else if(month==08){month1="Aug"}
           else if(month==09){month1="Sep"}
           else if(month==10){month1="Oct"}
           else if(month==11){month1="Nov"}
           else if(month==12){month1="Dec"}
           document.getElementById("cashbookmonth").value= month1;
          
     //      document.GPF_Journal.cashbookmonth.value=month1;                         
                } 
</script>
</body>
</html>