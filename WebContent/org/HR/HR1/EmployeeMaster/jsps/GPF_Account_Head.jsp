<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="java.sql.*,java.util.*,Servlets.Security.classes.UserProfile"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>
    <title>GPF_Account_Head</title>
    <script type="text/javascript"
          src="<%=request.getContextPath()%>/org/Library/scripts/comJS.js"></script>
    <link href="../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
      <script type="text/javascript">
          function exit()
          {
          		self.close();
          }
          function moveToParent()
          {
                 var rowlength=document.getElementsByName("radchoice").length;
                 var rId='',Acc_Head_Code='',acYear='',acMonth='',amount='',particulars='',accHeadDesc='';
                  if(rowlength>0)
                     {
                     if(rowlength==1)
                        {
                           if(document.gpfAccHead.radchoice.checked==true)
                            {
                             rId=document.gpfAccHead.radchoice.value;
                             r=document.getElementById(rId);
                             rcells=r.cells;
                          
                             code=rcells.item(1).firstChild.nodeValue;
                                  
                             tempvar=code.indexOf("-",1);
                             templen=code.length;
                               
                             Acc_Head_Code=code.substr(0,tempvar);
                             accHeadDesc=code.substr(tempvar+1,templen );
                                             
                             acYear=rcells.item(2).firstChild.nodeValue;
                             acMonth=rcells.item(3).firstChild.nodeValue;
                             amount=rcells.item(4).firstChild.nodeValue;
                             particulars=rcells.item(5).firstChild.nodeValue;
                             
                            }
                        }
                        else
                        {     
                        for(i=0;i<rowlength;i++)
                        { 
                            if(document.gpfAccHead.radchoice[i].checked==true)
                            {
                            
                                 rId=document.gpfAccHead.radchoice[i].value;
                                 r=document.getElementById(rId);
                                 rcells=r.cells;
                                 code=rcells.item(1).firstChild.nodeValue;
                                 tempvar=code.indexOf("-",1);
                                 templen=code.length;
                                 Acc_Head_Code=code.substr(0,tempvar);
                                 accHeadDesc=code.substr(tempvar+1,templen );
                                 acYear=rcells.item(2).firstChild.nodeValue;
                                 acMonth=rcells.item(3).firstChild.nodeValue;
                                 amount=rcells.item(4).firstChild.nodeValue;
                                 particulars=rcells.item(5).firstChild.nodeValue;
                                 break;
                            }
                        }
                        }
                 }
                    
                Minimize();
                opener.doParentGPF_Code(Acc_Head_Code,acYear,acMonth,amount,particulars,accHeadDesc);
                self.close();
                return true;
                  }
                 function Minimize() 
                {
                window.resizeTo(0,0);
                window.screenX = screen.width;
                window.screenY = screen.height;
                opener.window.focus();
                }
            
       </script>
  </head>
  <body class="table">
    <form name="gpfAccHead" method="Get">
        <%
		  Connection con=null;
		  ResultSet rs=null;
		  PreparedStatement ps=null,ps3=null;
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
		
		         //   ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
		ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

		            Class.forName(strDriver.trim());
		            con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
		  }
		  catch(Exception e)
		  {
		    	System.out.println("Exception in connection...."+e);
		  }
  		  int  accunitid=0,officeid=0,cashbookyear=0,cashbookmonth=0,schemeId=0;
                      Calendar c;
               //     Date gpfdate=null;
                  try{
                          accunitid=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
                  }catch(Exception e){System.out.println("Exception in getting req:"+e);}
                  try{
                          officeid=Integer.parseInt(request.getParameter("cmbOffice_code"));
                  }catch(Exception e){System.out.println("Exception in getting req:"+e);}
                     
                    String[] sd1=request.getParameter("vdate").split("/");
                    c=new GregorianCalendar(Integer.parseInt(sd1[2]),Integer.parseInt(sd1[1])-1,Integer.parseInt(sd1[0]));
                    java.util.Date d1=c.getTime();
              //      gpfdate=new Date(d1.getTime());
                
                    try{cashbookyear=Integer.parseInt(sd1[2]);}
                    catch(Exception e){System.out.println("exception"+e );}
                    System.out.println("cashbookyear "+cashbookyear);
                    
                    try{cashbookmonth=Integer.parseInt(sd1[1]);}
                    catch(Exception e){System.out.println("exception"+e );}
                    System.out.println("cashbookmonth "+cashbookmonth);
                    System.out.println("cmbAcc_UnitCode===>"+accunitid+" cmbOffice_code====>"+officeid);
         %>
    	
		<table id="Existing" cellspacing="2" cellpadding="3" border="1" width="100%" align="center" >
                      <tr class="tdH">
                            <th>Select</th>  
                            <th>Account Head Code</th>
                            <th>Ac Year</th>
                            <th>Ac Month</th>
                            <th>Amount</th>  
                            <th>Particulars</th>
                      </tr>  
                      <tbody id="tbody" class="table">
                        <%
                            try{
                                String sql=null;
                            //select AC_HEAD_CODE,AC_YEAR,AC_MONTH,DIFFERENCE_VALUE,REMARKS from hrm_gpf_jrnl_adj_trn where VOUCHER_NO is null or VOUCHER_NO=0 and ACCOUNTING_UNIT_ID=3 and ACCOUNTING_FOR_OFFICE_ID=5000 and JRNL_TOBE_YEAR=2010 
                                sql="select AC_HEAD_CODE,AC_YEAR,AC_MONTH,DIFFERENCE_VALUE,REMARKS from hrm_gpf_jrnl_adj_trn where VOUCHER_NO is null or VOUCHER_NO=0 and ACCOUNTING_UNIT_ID="+accunitid+" and ACCOUNTING_FOR_OFFICE_ID="+officeid+" and JRNL_TOBE_YEAR="+cashbookyear;
                           //     sql="select AC_HEAD_CODE,AC_YEAR,AC_MONTH,DIFFERENCE_VALUE,REMARKS from hrm_gpf_jrnl_adj_trn where ACCOUNTING_UNIT_ID="+accunitid+" and ACCOUNTING_FOR_OFFICE_ID="+officeid+" and JRNL_TOBE_YEAR="+cashbookyear+" and VOUCHER_NO=0";
                                System.out.println(" SQL :: "+sql);
                                ps=con.prepareStatement(sql);
                                
                                results=ps.executeQuery();
                                int rowid=0; 
                                int flag=0;
                                while(results.next())
                                {
                                
                                     flag++;
                                    rowid++;
                                    out.println("<tr id="+rowid+">");   
                                    out.println("<td><input type='radio' id='radchoice' name='radchoice' checked value='"+rowid+"'/></td>");
                                    
                                    ps3=con.prepareStatement("select ACCOUNT_HEAD_DESC from COM_MST_ACCOUNT_HEADS where ACCOUNT_HEAD_CODE=?");
                                    ps3.setInt(1,results.getInt("AC_HEAD_CODE"));
                                    results1=ps3.executeQuery();
                                    if(results1.next())
                                    out.println("<td align='left'>"+results.getInt("AC_HEAD_CODE")+"-"+results1.getString("ACCOUNT_HEAD_DESC")+"</td>");
                       
                                    out.println("<td align='left'>"+results.getInt("AC_YEAR")+"</td>");
                                    out.println("<td align='left'>"+results.getInt("AC_MONTH")+"</td>");
                                    out.println("<td align='left'>"+results.getInt("DIFFERENCE_VALUE")+"</td>");
                                    out.println("<td align='left'>"+results.getString("REMARKS")+"</td>");
                                    out.println("</tr>");
                                }
                                if(flag==0)
                                {
                                       out.println("<tr id="+rowid+">"); 
                                      out.println("<td align='center'>"+"No Data Found"+"</td>");
                                     out.println("</tr>");
                                }
                                
                            }
                            catch(Exception e)
                              {
                                    System.out.println("Exception in grid.."+e.getMessage());
                              }
                            
                        %>
                      </tbody>
                </table>
                <table align="center" cellspacing="3" cellpadding="2" border="1" width="100%">
                    <tr class="tdH">
                      <td>
                        <div align="center">
                            <input type="button" id="submitbtn" name="submitbtn" value="SUBMIT" onclick="moveToParent()"></input>
                            <input type="button" id="cmdcancel" name="cancel" value="Exit" onclick="exit()"></input>
                        </div>
                      </td>
                    </tr>
               </table>
    </form>
  </body>
</html>