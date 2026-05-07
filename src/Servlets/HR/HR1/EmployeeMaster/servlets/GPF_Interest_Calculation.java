package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

 

import Servlets.Security.classes.UserProfile;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

//import com.sun.xml.internal.messaging.saaj.util.ByteOutputStream;

/**
 * Servlet implementation class ViewBalanceReport
 */
public class GPF_Interest_Calculation extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Interest_Calculation() {
        super();
      
    }
private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
{
	Connection con2=null;
    Connection con=null;
    Connection con1=null;
    ResultSet rs=null;
    ResultSet rs2=null;
    ResultSet rs3=null;
    ResultSet rs4=null;
    ResultSet rs5=null;
    ResultSet rs6=null;
    PreparedStatement ps1=null;
    PreparedStatement ps=null;
    PreparedStatement ps2=null;
	   int empid=0;
	   long l=System.currentTimeMillis();
       java.sql.Timestamp ts=new java.sql.Timestamp(l);
       String ConnectionString="";
       String strDriver="",strdsn="",strhostname="",strportno="",strsid="",strdbusername="",strdbpassword="";
	   String updatedby="";
       try {
                   
                                ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                              

                               strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                 strdsn=rs1.getString("Config.DSN");
                                 strhostname=rs1.getString("Config.HOST_NAME");
                                 strportno=rs1.getString("Config.PORT_NUMBER");
                                 strsid=rs1.getString("Config.SID");
                                 strdbusername=rs1.getString("Config.USER_NAME");
                                 strdbpassword=rs1.getString("Config.PASSWORD");
//                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                 ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                 Class.forName(strDriver.trim());
                                con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                               // con1=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                               // con2=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());    
               }
               catch(Exception e)
                   {
                      System.out.println("Exception in openeing connection :"+e); 
                      //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                      
                   }
                   
                       
                       
                       try
                               {
                                   HttpSession session=request.getSession(false);
                                   UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                           	      
                             	    System.out.println("user id::"+empProfile.getEmployeeId());
                             	    empid=empProfile.getEmployeeId(); 
                             	    updatedby=(String)session.getAttribute("UserId");
                                   System.out.println("user id..."+updatedby);
                                  
                                   
                             	    if(session==null)
                                   {
                                       System.out.println(request.getContextPath()+"/index.jsp");
                                       response.sendRedirect(request.getContextPath()+"/index.jsp");

                                   }
                                   System.out.println(session);

                               }catch(Exception e)
                               {
                               System.out.println("Redirect Error :"+e);
                               }
 // System.out.println("------------My Java called----------------");
 
 
	String fin_year="";
	int ac_month=0,ac_year=0,bal=0,sub_amt=0,ref_amt=0,with_amt=0,ob=0,ac_year1=0,ac_year2=0,flag=1,gpf_no,count=1,mul=12;
	double credit=0;
	double credit1=0;
	fin_year=request.getParameter("fin_year");
	
	String fin[]=fin_year.split("-");
	ac_year1=Integer.parseInt(fin[0]);
	ac_year2=Integer.parseInt(fin[1]);
	ac_month=4;
	ac_year=ac_year1;
	//System.out.println("fin_year----------------"+fin_year);
	//System.out.println("ac_year1----------------"+ac_year1);
	//System.out.println("ac_year2----------------"+ac_year2);
	//gpf_no=4081;
	try{
		
          	if(request.getParameter("type")!=null)   
          	{
          		if(request.getParameter("type").equalsIgnoreCase("group"))
          		{
          			
          			int fromgpf=Integer.parseInt(request.getParameter("fromGpf")),togpf=Integer.parseInt(request.getParameter("toGpf"));
          			String recalculate=request.getParameter("recalculate");
          		//	System.out.println("group"+fromgpf+"-"+togpf+recalculate);
          			CallableStatement call=con.prepareCall("{call GPF_REG_FULL_INTEREST_BYGROUP(?,?,?,?,?,?,?)}");
          	         
          	         
          			call.setInt(1,fromgpf);
          			call.setInt(2,togpf);
                    call.setInt(3,4);
                    call.setInt(4,ac_year);
                    call.setString(5,fin_year);
                    call.setString(6,updatedby);
                    call.setString(7,recalculate);
                    //call.setTimestamp(5, ts);
                   // System.out.println(new java.util.Date());
                    call.execute();
                   // System.out.println(new java.util.Date());
          		}
          		else if(request.getParameter("type").equalsIgnoreCase("validate")) 
          		{
          			
          			
          			//System.out.println("starts"+fromgpf);
          			try{
          				int fromgpf=Integer.parseInt(request.getParameter("fromGpf")),togpf=Integer.parseInt(request.getParameter("toGpf"));
          			System.out.println("starts"+fromgpf+"-"+togpf+"-"+fin_year);
          			System.out.println("update HRM_GPF_INT_CREDITED set PROCESS_FLOW_ID='FR' where FIN_YEAR=? and INTEREST_TYPE='Reg' and PARTIAL_FULL='F' and GPF_NO between ? and ?");
          			 ps=con.prepareStatement("update HRM_GPF_INT_CREDITED set PROCESS_FLOW_ID='FR' where FIN_YEAR=? and INTEREST_TYPE='Reg' and PARTIAL_FULL='F' and GPF_NO between ? and ?");
          			ps.setString(1, fin_year);
          			ps.setInt(2, fromgpf);
          			ps.setInt(3, togpf);
          			ps.executeUpdate();
          			System.out.println("ends");
          			}
          			catch (Exception e) {
						e.printStackTrace();
					}
          			//System.out.println("ends");
          		}
          		else if(request.getParameter("type").equalsIgnoreCase("check")) 
          		{
          			 String CONTENT_TYPE = 
          			    "text/xml; charset=windows-1252";
          			 response.setContentType(CONTENT_TYPE);
          			 String xml="";
          			int count1=0;
          			//System.out.println("starts"+fromgpf);
          			try{
          				int fromgpf=Integer.parseInt(request.getParameter("fromGpf")),togpf=Integer.parseInt(request.getParameter("toGpf"));
          			System.out.println("starts"+fromgpf+"-"+togpf+"-"+fin_year);
          			String query=" select count(*) from HRM_MST_EMPLOYEES e,hrm_emp_current_posting cb " +
          					" where e.EMPLOYEE_ID=cb.EMPLOYEE_ID  and e.IS_CONSOLIDATE='N' and e.gpf_no is not null " +
          					" and e.gpf_no!=0 and cb. employee_status_id is not null and cb.DATE_EFFECTIVE_FROM is not null " +
          					" and cb. employee_status_id not in('VRS','SAN','DTH') and e.gpf_no not in (select gpf_no " +
          					" from hrm_gpf_interest_not_opted where fin_year=?) and e.GPF_NO between  ?  and  ? order by e.GPF_NO";
          		System.out.println(query);
          			 ps=con.prepareStatement(query);
          			ps.setString(1, fin_year);
          			ps.setInt(2, fromgpf);
          			ps.setInt(3, togpf);
          			
          			ResultSet rs1=ps.executeQuery();
          			if(rs1.next())
          			{
          				count1=rs1.getInt(1);
          			}
          			System.out.println("ends");
          			}
          			catch (Exception e) {
						e.printStackTrace();
					}
          		
          			PrintWriter out=response.getWriter();
          			xml="<response><count>"+count1+"</count></response>";
          			System.out.println("xml"+xml);
          			out.write(xml);
          			return;
          		}
          		
          	}
          	else
          	{
          		//System.out.println("full");
          CallableStatement call=con.prepareCall("{call GPF_REGULAR_FULL_INTEREST(?,?,?,?)}");
         
         
          
          call.setInt(1,4);
          call.setInt(2,ac_year);
          call.setString(3,fin_year);
          call.setString(4,updatedby);
          //call.setTimestamp(5, ts);
          call.execute();
         
          	}
          /*	   do{
                 
          		
			          	  if(flag==1)
				             {
				             try{
				            	
			          		ps=con.prepareStatement("select coalesce((OPENING_BALANCE_REGULAR),0) from HRM_GPF_REGULAR_OB  where " +
				          	 		"gpf_no="+gpf_no+ "and FINANCIAL_YEAR='"+fin_year+"'");			     	    
				             rs2=ps.executeQuery();
				                  if(rs2.next()) 
				                  {
				                    ob=rs2.getInt(1);
				                  
				                  }
				             rs2.close();
				             ps.close();
				             }
				             catch(SQLException e)
				             {
				            	 System.out.println("----------------Error in OB");
				            	 e.printStackTrace();
				             }
				             try{
				           
				           
				             ps=con.prepareStatement("select coalesce((WITHDRWAL_AMOUNT),0) from HRM_GPF_WITHDRAWALNEW  where " +
					          	 		"ac_month="+ac_month+" and ac_year="+ac_year+" and gpf_no="+gpf_no);			     	    
					             rs3=ps.executeQuery();
					                  if(rs3.next()) 
					                  {
					                    with_amt=rs3.getInt(1);
					                  
					                  }
					             rs3.close();
					             ps.close();
				             }
				             catch(SQLException e)
				             {
				            	 System.out.println("----------------Error in with_amt");
				            	 e.printStackTrace();
				             }
				             flag=2;
				             bal=(bal+ob)-with_amt;
				         
				             }
				             else
				             {
				            	 try{
				            		 
				            	
						          	 ps=con.prepareStatement("select coalesce((SUB_AMOUNT+arr_amount),0),coalesce(REF_AMOUNT,0) from HRM_GPF_SUBSCRIPTIONNEW  where " +
						          	 		"ac_month="+(ac_month-1)+" and ac_year="+ac_year+" and gpf_no="+gpf_no);			     	    
						             rs4=ps.executeQuery();
						                  if(rs4.next()) 
						                  {
						                    sub_amt=rs4.getInt(1);
						                    ref_amt=rs4.getInt(2);
						                  				                  
						                  }
						             rs4.close();
						             ps.close();
				            	 }
				            	 catch(SQLException e)
					             {
					            	 System.out.println("----------------Error in sub");
					            	 e.printStackTrace();
					             }
				            	 try
				            	 {
						             ps=con.prepareStatement("select coalesce((WITHDRWAL_AMOUNT),0) from HRM_GPF_WITHDRAWALNEW  where " +
							          	 		"ac_month="+ac_month+" and ac_year="+ac_year+" and gpf_no="+gpf_no);			     	    
							             rs5=ps.executeQuery();
							                  if(rs5.next()) 
							                  {
							                    with_amt=rs5.getInt(1);
							                  
							                  }
							             rs5.close();
							             ps.close();
				            	 }
				            	 catch(SQLException e)
					             {
					            	 System.out.println("----------------Error in with_amount");
					            	 e.printStackTrace();
					             }
						             bal=(bal+sub_amt+ref_amt)-with_amt;
						            
				             }
			          	  		try{
			          	  		
					          	ps=con.prepareStatement("select * from HRM_GPF_MONTHLY_BALANCE  where " +
					          	 		"gpf_no="+gpf_no+ "and FIN_YEAR='"+fin_year+"' and ac_month="+ac_month+" and ac_year="+ac_year);			     	    
					             rs6=ps.executeQuery();
			                  if(rs6.next()) 
			                  {
			                	  try{
			                	  
			                	  ps1=con.prepareStatement("update HRM_GPF_MONTHLY_BALANCE set MONTHLY_BALANCE=?,UPDATED_BY=?,UPDATED_DATE=? where gpf_no="+gpf_no+ "and FIN_YEAR='"+fin_year+"' and ac_month="+ac_month+" and ac_year="+ac_year); 
						          	
						          	ps1.setInt(1,bal);
						          	ps1.setString(2,updatedby);
						          	ps1.setTimestamp(3, ts);
						          	ps1.addBatch();
						            
						           
			                	  }
			                	  catch(SQLException e)
						             {
						            	 System.out.println("----------------Error in update");
						            	 e.printStackTrace();
						             }
			                  }
			                  else
			                  {
			                	  try{
			                	
						          	ps1=con.prepareStatement("INSERT INTO HRM_GPF_MONTHLY_BALANCE VALUES(?,?,?,?,?,?,?)"); 
						          	ps1.setInt(1,gpf_no);
						          	ps1.setInt(2,ac_month);
						          	ps1.setInt(3,ac_year);
						          	ps1.setString(4,fin_year);
						          	ps1.setInt(5,bal);
						          	ps1.setString(6,updatedby);
						          	ps1.setTimestamp(7, ts);
						        	ps1.addBatch();
						           
			                	  }
			                	  catch(SQLException e)
						             {
						            	 System.out.println("----------------Error in insert");
						            	 e.printStackTrace();
						             }
			                  }
			                  rs6.close();
			          	  		}
			          	  	catch(SQLException e)
				             {
				            	 System.out.println("----------------Error in checking table");
				            	 e.printStackTrace();
				             }
			          	  	
			          	
			                  System.out.println("ac_month="+ac_month+"----ac_year="+ac_year);   
			                 
			            credit=credit+(bal*mul); 
			           
			           
			            ac_month++;
			            mul--;
			            if(ac_month==13)
			            {
			            	ac_month=1;
			            	ac_year=ac_year2;
			            }
			            else if(ac_month==4)
			            {
			            	bal=0;
			            	ac_month=4;
			            	ac_year=ac_year1;
			            	System.out.println("entered into the last and ac_month="+ac_month);
			                	
			            	  
			            }
			           
			            	
			           
          	   }while(ac_month!=4);
          	   
          	  
          	 System.out.println("BEFORE MUL AFTER WHIILE"+credit);
          	  try{
        	  		credit=credit*(8/1200);
        	  		 System.out.println("AFTER MUL AFTER WHIILE"+credit);
        	  		System.out.println("Credit value now ------------------------------"+credit);
		          	ps=con.prepareStatement("select * from HRM_GPF_INT_CREDITED  where " +
		          	 		"gpf_no="+gpf_no+ "and FIN_YEAR='"+fin_year+"'");			     	    
		             rs6=ps.executeQuery();
                if(rs6.next()) 
                {
              	  try{
              	  
              	  ps2=con.prepareStatement("update HRM_GPF_INT_CREDITED set INTEREST_FULL=?,UPDATED_BY=?,UPDATED_DATE=? where gpf_no="+gpf_no+ "and FIN_YEAR='"+fin_year+"'"); 
			          	
              	ps2.setDouble(1,credit);
              	ps2.setString(2,updatedby);
              	ps2.setTimestamp(3, ts);
              	ps2.addBatch();
			           
              	  }
              	  catch(SQLException e)
			             {
			            	 System.out.println("----------------Error in update CREDITED");
			            	 e.printStackTrace();
			             }
                }
                else
                {
              	  try{
              	
			          	ps2=con.prepareStatement("INSERT INTO HRM_GPF_INT_CREDITED VALUES(?,?,?,?,?,?)"); 
			          	ps2.setInt(1,gpf_no);
			          	ps2.setString(2,fin_year);
			          	ps2.setDouble(3,credit);
			          	ps2.setInt(4,0);
			          	ps2.setString(5,updatedby);
			          	ps2.setTimestamp(6, ts);
			            ps2.addBatch();
			           
              	  }
              	  catch(SQLException e)
			             {
			            	 System.out.println("----------------Error in insert credited");
			            	 e.printStackTrace();
			             }
                }
                rs6.close();
                credit=0;
                mul=12;
        	  		}
        	  	catch(SQLException e)
	             {
	            	 System.out.println("----------------Error in checking table");
	            	 e.printStackTrace();
	             }
          	 
        	  i++;	*/
        //   }
     
    //   ps1.executeUpdate();
      // ps2.executeUpdate();
       
       
        con.close();
      
 
		
		
		
	}
	catch(SQLException e)
	{
		 System.out.println("----------------Error in gpf_no");
		e.printStackTrace();
	}
	//System.out.println("BYE BYE----------------C U-------------------------"); 
    
}
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
			}

}
