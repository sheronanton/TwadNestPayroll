package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class GPF_Regular_Partial_Interest
 */
public class GPF_Regular_Partial_Interest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Regular_Partial_Interest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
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
//                                    ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
      String interestCheck=request.getParameter("checkInterestRate")!=null?request.getParameter("checkInterestRate"):"";
      if(interestCheck.equalsIgnoreCase("yes"))
      {
    	  PrintWriter out = response.getWriter();
    	String finyear=request.getParameter("finYear")!=null?request.getParameter("finYear"):"";
    	String gpfNo=request.getParameter("gpfNo")!=null?request.getParameter("gpfNo"):"";
    	System.out.println("financial year"+finyear);
      String xml="<response>";
    	 String sql="select interest_rate from HRM_GPF_MST_INT_RATE where FINANCIAL_YEAR=?";
    	 try{
        PreparedStatement  statement=con.prepareStatement(sql);
        statement.setString(1,finyear);
        ResultSet results=statement.executeQuery();
         
           if(results.next())    
           {
           xml=xml+"<flag>Interestsuccess</flag>";
           sql="select * from HRM_GPF_INT_AUTH_TRN where INT_CALCULATED=? and GPF_NO=? and FINANCIAL_YEAR=?";
           PreparedStatement  statement1=con.prepareStatement(sql);
           statement1.setString(1,"Y");
           statement1.setString(2,gpfNo);
           statement1.setString(3,finyear);
           ResultSet results1=statement1.executeQuery();
           if(results1.next())    
           {
        	   xml=xml+"<interest>Calculated</interest>"; 
        	  sql="select * from HRM_GPF_INT_AUTH_TRN where GPF_NO=? and FINANCIAL_YEAR=? and PROC_GENERATED=?";
        		   PreparedStatement  statement2=con.prepareStatement(sql);
               statement2.setString(3,"Y");
               statement2.setString(1,gpfNo);
               statement2.setString(2,finyear);
               ResultSet results2=statement2.executeQuery();
               if(results2.next())    
               {
            	   xml=xml+"<Validated>Validated</Validated>";   
               }
               else
               {
            	   xml=xml+"<Validated>NotValidated</Validated>";   
               }
           }
           else
           {
        	   xml=xml+"<interest>NotCalculated</interest>"; 
           }
           statement1.close();
           results1.close();
           }
           else
           {
        	  xml=xml+"<flag>failure</flag>";
           }
           statement.close();
           results.close();
    	 }
    	 catch(Exception e)
    	 {
    		e.printStackTrace(); 
    	 }
    	 xml=xml+"</response>";
    	 System.out.println(xml);
    	 out.print(xml);
    	 return;
      }
      else{
    	String fin_year="";
		String int_date="";
    	int ac_month=0,ac_year=0,bal=0,sub_amt=0,ref_amt=0,with_amt=0,ob=0,ac_year1=0,ac_year2=0,flag=1,count=1,mul=12,gpf_no=0;
    	double credit=0;
    	double credit1=0;
    	fin_year=request.getParameter("fin_year");
    	int_date=request.getParameter("int_date");
    	gpf_no=Integer.parseInt(request.getParameter("gpf_no"));
    	String fin[]=fin_year.split("-");
    	ac_year1=Integer.parseInt(fin[0]);
    	ac_year2=Integer.parseInt(fin[1]);
    	ac_month=4;
    	ac_year=ac_year1;
    	System.out.println("fin_year----------------"+fin_year);
    	System.out.println("ac_year1----------------"+ac_year1);
    	System.out.println("ac_year2----------------"+ac_year2);
    	System.out.println("procedure call");
    	//gpf_no=4081;
    	try{
    		
              	   
              CallableStatement call=con.prepareCall("{call GPF_PARTIAL_INTEREST_RETIRED(?,?,?,?,to_date(?,'dd-mm-yyyy'),?)}");
             
             
              call.setInt(1, gpf_no);
              call.setInt(2,4);
              call.setInt(3,ac_year);
              call.setString(4,fin_year);
              call.setString(5,int_date);
              call.setString(6,updatedby);
              //call.setTimestamp(5, ts);
              call.execute();
             
              CallableStatement call1=con.prepareCall("{call GPF_IMPOUND_PARTIAL_INTEREST(?,?,?,?,to_date(?,'dd-mm-yyyy'),?)}");
              
              
              call1.setInt(1, gpf_no);
              call1.setInt(2,4);
              call1.setInt(3,ac_year);
              call1.setString(4,fin_year);
              call1.setString(5,int_date);
              call1.setString(6,updatedby);
              //call.setTimestamp(5, ts);
              call1.execute();
             
           
           
            con.close();
          
     
    		
    		
    		
    	}
    	catch(SQLException e)
    	{
    		
    		e.printStackTrace();
    	}
    	System.out.println("BYE BYE----------------C U-------------------------"); 
      }  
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
