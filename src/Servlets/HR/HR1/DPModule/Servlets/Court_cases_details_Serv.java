package Servlets.HR.HR1.DPModule.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;;
public class Court_cases_details_Serv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }

    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         Statement statement=null;    
         CommonModel cm=new CommonModel();
       
       
         ResultSet results3=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",sql = null; 
         String xml="";
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
         try
         {            
             if(session==null)
             {
                 System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                 response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
                return;
             }
             System.out.println(session);
                 
         }catch(Exception e)
         {
            System.out.println("Redirect Error :"+e);
         }
         try
         {
           strCommand = request.getParameter("command");
           
           System.out.println(" my last command"+strCommand);
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
       
    	try
        {
    		LoadDriver lb;
    		lb = new LoadDriver();
    		connection=lb.getConnection();
        
        }
    	catch (Exception e)
    	{
    		if(strCommand.equalsIgnoreCase("Get"))
    		{
    			xml="Database Service not Available";
    		}
    		else
    		{
    			 xml="<response><status>success</status><value>databaseError</value></response>";
    		}
    		pw.write(xml);
    		 pw.flush();
    	       pw.close();	
    	       System.out.println("databse connection error");
		return;
		}
    	
         int count=0;
        //String classcode="",txtCellValue="",txtPayCode="";
        String memoDate="",memoGist="",authorityName="",authorityDesignation="",remarks="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        int txtCredithead=0,txtDebithead=0;

        String updatedby=(String)session.getAttribute("UserId");
    System.out.println("updatedby"+updatedby);
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try 
		{
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) 
		{
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	
		  if (strCommand.equalsIgnoreCase("memoid")) 
	        {
					
				int empid = Integer.parseInt(request.getParameter("txtEmployeeid"));
				System.out.print(empid);
				try
				{
				xml = "<response> <command>memoid</command>";
				String mysql = "select CHARGE_MEMO_ID from HRM_DP_CHARGE_MEMO_TRN where PROCESS_FLOW_ID='FR' and employee_id=?";
				//System.out.println("mysql"+mysql);
			PreparedStatement stt = connection.prepareStatement(mysql);
				stt.setInt(1, empid);
				ResultSet ems = stt.executeQuery();
				if (ems.next())
				{
					xml += "<flag>Success</flag><CHARGE_MEMO_ID>"
							+ ems.getString("CHARGE_MEMO_ID")
							+ "</CHARGE_MEMO_ID> ";
					
				}
				else
				{
					xml += "<flag>failure</flag>";
				}
				}
				catch(Exception e)
				{
					e.getMessage();
					System.out.println("Exception"+e);
					xml = "<response> <command>memoid</command><flag>failure</flag>";
					
				}
				xml += "</response>";
				System.out.println("my xml"+xml);
				
			}
   

	    else if(strCommand.equalsIgnoreCase("load_data"))
        {
        	System.out.println("under load_data");
        	try
        	{

        		int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
        		sql="SELECT CHARGE_MEMO_ID, " +
        		"  EMPLOYEE_ID, " +
        		"  DESIGNATION_ID, " +
        		"  OFFICE_ID, " +
        		"  CHARGE_MEMO_NO, " +
        		"  TO_CHAR(CHARGE_MEMO_DATE,'dd/mm/yyyy') AS CHARGE_MEMO_DATE, " +
        		"  CHARGE_MEMO_GIST, " +
        		"  AUTHORITY_NAME, " +
        		"  AUTHORITY_DESIG, " +
        		"  REMARKS, " +
        		"  CHARGE_MEMO_STATUS, " +
        		"  UPDATED_BY_USER_ID, " +
        		"  UPDATED_DATE, " +
        		"  PROCESS_FLOW_ID, " +
        		"  TYPE_OF_CHARGE " +
        		"FROM HRM_DP_CHARGE_MEMO_TRN " +
        		"WHERE employee_id ="+txtEmployeeid+" " +
        		"AND CHARGE_MEMO_ID="+chargememoid+"";

        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        		xml="";
        		xml="<response> <flag>success</flag><command>load_data</command>" ;
        		int i=0;
        		while(result1.next()) 
        		{



        			xml+="<CHARGE_MEMO_NO>"+result1.getInt("CHARGE_MEMO_NO")+"</CHARGE_MEMO_NO>" ;	
        			xml+="<CHARGE_MEMO_DATE>"+result1.getString("CHARGE_MEMO_DATE")+"</CHARGE_MEMO_DATE>" ;	
        			xml+="<CHARGE_MEMO_GIST>"+result1.getString("CHARGE_MEMO_GIST")+"</CHARGE_MEMO_GIST>" ;	
        			xml+="<AUTHORITY_NAME>"+result1.getString("AUTHORITY_NAME")+"</AUTHORITY_NAME>" ;	
        			xml+="<AUTHORITY_DESIG>"+result1.getString("AUTHORITY_DESIG")+"</AUTHORITY_DESIG>" ;	
        			xml+="<REMARKS>"+result1.getString("REMARKS")+"</REMARKS>" ;	
        			xml+="<CHARGE_MEMO_STATUS>"+result1.getInt("CHARGE_MEMO_STATUS")+"</CHARGE_MEMO_STATUS>" ;	
        			xml+="<TYPE_OF_CHARGE>"+result1.getString("TYPE_OF_CHARGE")+"</TYPE_OF_CHARGE>" ;	



        		}
        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>load_data</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
		  
		  
	    else if(strCommand.equalsIgnoreCase("getmemoid"))
        {
        
        	try
        	{

        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

        		//int rank_id=0;

        		sql="SELECT CHARGE_MEMO_ID, " +
        		"  EMPLOYEE_ID, " +
        		"  DESIGNATION_ID, " +
        		"  OFFICE_ID, " +
        		"  CHARGE_MEMO_NO, " +
        		"  CHARGE_MEMO_DATE, " +
        		"  CHARGE_MEMO_GIST, " +
        		"  AUTHORITY_NAME, " +
        		"  AUTHORITY_DESIG, " +
        		"  REMARKS, " +
        		"  CHARGE_MEMO_STATUS, " +
        		"  UPDATED_BY_USER_ID, " +
        		"  UPDATED_DATE, " +
        		"  PROCESS_FLOW_ID, " +
        		"  TYPE_OF_CHARGE " +
        		"FROM HRM_DP_CHARGE_MEMO_TRN " +
        		"WHERE EMPLOYEE_ID     ="+txtEmployeeid+" " +
        		"AND PROCESS_FLOW_ID   ='FR' " +
        		"AND CHARGE_MEMO_STATUS=1";

        		
        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        	
         		xml="";
        		xml="<response> <flag>success</flag><command>getmemoid</command>" ;
        		
        		while(result1.next()) 
        		{
        			

        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
        			xml+="<CHARGE_MEMO_NO>"+result1.getString("CHARGE_MEMO_NO")+"</CHARGE_MEMO_NO>" ;	
        		}
        		
        		result1.close();
        		st.close();

        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>getmemoid</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
		  
		  
	    else if(strCommand.equalsIgnoreCase("getfinalid"))
        {
        
        	try
        	{

        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

        		String sql2="SELECT FINAL_ORDER_ID " +
        		"FROM HRM_DP_PUNISHMENTS_TRN " +
        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
        		"AND process_flow_id='FR'";
        		
         		xml="";
        		xml="<response> <flag>success</flag><command>getfinalid</command>" ;
        		
        
        		Statement ste = connection.createStatement();
        		ResultSet result1e = ste.executeQuery(sql2);
        		while(result1e.next()) 
        		{
        			

        			xml+="<FINAL_ORDER_ID>"+result1e.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
        			
        		}
        		System.out.println("query  "+xml);
        		result1e.close();
        		ste.close();

        		//int i=0;

        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>getfinalid</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
		  
	        if(strCommand.equalsIgnoreCase("getfinalforcase"))
	        {
	        	System.out.println("under getfinalforcase");
	        	try
	        	{

	        		int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
	        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
	        		int final_order_id=Integer.parseInt(request.getParameter("final_order_id"));
	        		sql="SELECT FINAL_ORDER_ID, " +
	        		"  CHARGE_MEMO_ID, " +
	        		"  EMPLOYEE_ID, " +
	        		"  TO_CHAR(FINAL_ORDER_DATE,'dd/mm/yyyy') AS FINAL_ORDER_DATE, " +
	        		"  FINAL_AUTHORITY_NAME, " +
	        		"  FINAL_AUTHORITY_DESIG, " +	        		
	        		"  REMARKS, " +
	        		"  PROCESS_FLOW_ID " +
	      		    "FROM HRM_DP_PUNISHMENTS_TRN " +
	        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
	        		"AND final_order_id  ="+final_order_id+" " +
	        		"AND process_flow_id='FR' " +
	        		"AND CHARGE_MEMO_ID="+chargememoid+"";

	        		Statement st = connection.createStatement();
	        		ResultSet result1 = st.executeQuery(sql);
	        		xml="";
	        		xml="<response> <flag>success</flag><command>getfinalforcase</command>" ;
	        		int i=0;
	        		if(result1.next()) 
	        		{
        			    xml+="<FINAL_ORDER_ID>"+result1.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
	        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
	        			xml+="<EMPLOYEE_ID>"+result1.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;	        			
	        			xml+="<FINAL_ORDER_DATE>"+result1.getString("FINAL_ORDER_DATE")+"</FINAL_ORDER_DATE>" ;	
	        			xml+="<FINAL_AUTHORITY_NAME>"+result1.getString("FINAL_AUTHORITY_NAME")+"</FINAL_AUTHORITY_NAME>" ;	
	        			xml+="<FINAL_AUTHORITY_DESIG>"+result1.getString("FINAL_AUTHORITY_DESIG")+"</FINAL_AUTHORITY_DESIG>" ;
	        			xml+="<REMARKS>"+result1.getString("REMARKS")+"</REMARKS>" ;	
	        			        	
	        		}
	        		
	        		xml=xml+"</response>";


	        	}
	        	catch(Exception e)
	        	{
	        		xml="<response> <command>getfinalforcase</command><flag>failure</flag> </response>";
	        		e.printStackTrace();
	        	}

	        }
	        
	        
	        else if(strCommand.equalsIgnoreCase("submit_data_add"))
	        {
	        	System.out.println("under submit_data_add");
	        	try
	        	{


	        		String Columns="",Values="VALUES ( " ;  

	        		String My_sql="INSERT " +
	        		"INTO HRM_DP_COURT_CASES_TRN " +
	        		"  ( " ;   	
	        		String final_order_id="";
	        		String courtname="",courtlocation="";
	        		String casefiledt="",caseno ="";

	        		String staytdt="",stayorderdtls="",Is_Stay_order_issued_val="";
	        		String Stay_vacated_val ="",stayvacateddt="",reasonfrvacate="";
	        		String lasthearingdt="",nexthearingdt="",lastremark="",casestatus="";


	        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
	        		int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
	        		final_order_id=request.getParameter("final_order_id");
	        		Columns+="EMPLOYEE_ID, CHARGE_MEMO_ID,FINAL_ORDER_ID " ;

	        		Values+= ""+txtEmployeeid+", " +
	        		""+chargememoid+", " +
	        		""+final_order_id+" " ;


	        		courtname=request.getParameter("courtname");
	        		courtlocation=request.getParameter("courtlocation");
	        		casefiledt=request.getParameter("casefiledt");
	        		caseno=request.getParameter("caseno");

	        		Columns+=",COURT_NAME " +
	        		" ,COURT_LOCATION " +
	        		" ,CASE_FILED_ON " +
	        		" ,COURT_CASE_NO " ;

	        		Values+=  "    ,'"+courtname+"' " +
	        		"    ,'"+courtlocation+"' " +   
	        		",to_date('"+casefiledt+"','dd/mm/yyyy') " +
	        		"   , '"+caseno+"' " ;


	        		Is_Stay_order_issued_val=request.getParameter("Is_Stay_order_issued_val");
	        		System.out.println("Is_Stay_order_issued_val"+Is_Stay_order_issued_val);

	        		if(Is_Stay_order_issued_val.length()!=0)
	        		{   			  
	        			Columns+=", IS_STAY_ORDER_ISSUED " ;
	        			Values+=",'"+Is_Stay_order_issued_val+"' " ;
	        		}

	        		staytdt=request.getParameter("staytdt");
	        		System.out.println("staytdt"+staytdt);
	        		if(staytdt.length()!=0)
	        		{
	        			Columns+= ", STAY_ORDER_DATE ";
	        			Values+=  " ,to_date('"+staytdt+"','dd/mm/yyyy') ";
	        		}

	        		stayorderdtls=request.getParameter("stayorderdtls");
	        		if(stayorderdtls.length()!=0)
	        		{
	        			Columns+=", STAY_ORDER_DETAIL " ;
	        			Values+=  ",' "+stayorderdtls+"' " ;      		  
	        		}


	        		Stay_vacated_val=request.getParameter("Stay_vacated_val");
	        		System.out.println("Stay_vacated_val "+Stay_vacated_val);
	        		System.out.println("Stay_vacated_val length "+Stay_vacated_val.length());
	        		if(Stay_vacated_val.length()!=0)
	        		{
	        			Columns+= " ,IS_STAY_VACATED ";
	        			Values+= " ,'"+Stay_vacated_val+"' " ;
	        		}

	        		stayvacateddt=request.getParameter("stayvacateddt");
	        		System.out.println("stayvacateddt "+stayvacateddt);	     	       
	        		if(stayvacateddt.length()!=0)
	        		{
	        			Columns+= " ,STAY_VACATED_DATE ";
	        			Values+=  " ,to_date('"+stayvacateddt+"','dd/mm/yyyy') ";
	        		}


	        		reasonfrvacate=request.getParameter("reasonfrvacate");
	        		System.out.println("reasonfrvacate"+reasonfrvacate);
	        		if(reasonfrvacate.length()!=0)
	        		{
	        			Columns+= ", REASON_FOR_VACATE ";
	        			Values+=  ",'"+reasonfrvacate+"' " ;
	        		}




	        		lasthearingdt=request.getParameter("lasthearingdt");
	        		System.out.println("lasthearingdt"+lasthearingdt); 	   
	        		Columns+=",LAST_HEARING_DATE " ;
	        		Values+= " ,to_date('"+lasthearingdt+"','dd/mm/yyyy') " ;

	        		nexthearingdt=request.getParameter("nexthearingdt");
	        		System.out.println("nexthearingdt"+nexthearingdt); 	   
	        		Columns+=",NEXT_HEARING_DATE " ;
	        		Values+= " ,to_date('"+nexthearingdt+"','dd/mm/yyyy') " ;


	        		lastremark=request.getParameter("lastremark");
	        		System.out.println("lastremark"+lastremark); 	   
	        		Columns+=",REMARKS " ;
	        		Values+=",'"+lastremark+"' " ;

	        		casestatus=request.getParameter("casestatus");
	        		System.out.println("casestatus"+casestatus); 	   
	        		Columns+=",CASE_STATUS " ;
	        		Values+=",'"+casestatus+"' " ;

	        		
	        		Columns+=",UPDATED_BY_USER_ID"+
	        		" ,UPDATED_DATE " +
	        		" ,PROCESS_FLOW_ID ";
	        		Values+= " ,'"+updatedby+"' " +
	        		"  ,  clock_timestamp() " +
	        		"  ,  'CR' "; 



	        		My_sql+=Columns+"  )"+Values+")";


	        		System.out.println("My_sql   "+My_sql);

	        		Statement st = connection.createStatement();
	        		st.execute(My_sql);

	        		xml="";
	        		xml="<response> <flag>success</flag><command>submit_data_add</command>" ;
	        		xml=xml+"</response>";
	        	}
	        	catch(Exception e)
	        	{
	        		xml="<response> <command>submit_data_add</command><flag>failure</flag> </response>";
	        		e.printStackTrace();
	        	}

	        }
	         
        
	        if(strCommand.equalsIgnoreCase("get_courtcaseid"))
	        {
	        	System.out.println("under get_courtcaseid");
	        	try
	        	{

	        		int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
	        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
	        		int court_case_id=Integer.parseInt(request.getParameter("court_case_id"));
	        		
	        		sql="SELECT " +
	        		"  COURT_CASE_ID, " +
	        		"  EMPLOYEE_ID, " +
	        		"  CHARGE_MEMO_ID, " +
	        		"  FINAL_ORDER_ID, " +
	        		"  COURT_NAME, " +
	        		"  COURT_LOCATION, " +
	        		"  TO_CHAR(CASE_FILED_ON,'dd/mm/yyyy') AS CASE_FILED_ON, " +
	        		"  COURT_CASE_NO, " +
	        		"  IS_STAY_ORDER_ISSUED, " +
	        		"  TO_CHAR(STAY_ORDER_DATE,'dd/mm/yyyy') AS STAY_ORDER_DATE, " +
	        		"  STAY_ORDER_DETAIL, " +
	        		"  IS_STAY_VACATED, " +
	        		"  TO_CHAR(STAY_VACATED_DATE,'dd/mm/yyyy') AS STAY_VACATED_DATE, " +
	        		"  REASON_FOR_VACATE, " +
	        		"  TO_CHAR(LAST_HEARING_DATE,'dd/mm/yyyy') AS LAST_HEARING_DATE, " +
	        		"  TO_CHAR(NEXT_HEARING_DATE,'dd/mm/yyyy') AS NEXT_HEARING_DATE, " +
	        		"  REMARKS, " +
	        		"  CASE_STATUS, " +
	        		"  UPDATED_BY_USER_ID, " +
	        		"  UPDATED_DATE, " +
	        		"  PROCESS_FLOW_ID " +
	        		"  FROM " +
	        		"  HRM_DP_COURT_CASES_TRN " +
	        		"  WHERE " +
	        		"  EMPLOYEE_ID        ="+txtEmployeeid+" " +
	        		"AND COURT_CASE_ID    = "+court_case_id+"" +
	        		"AND PROCESS_FLOW_ID <>'FR' " +
	        		"AND CHARGE_MEMO_ID   ="+chargememoid+" ";

	        		Statement st = connection.createStatement();
	        		ResultSet result1 = st.executeQuery(sql);
	        		xml="";
	        		xml="<response> <flag>success</flag><command>get_courtcaseid</command>" ;
	        		int i=0;
	        		if(result1.next()) 
	        		{



	        			xml+="<COURT_CASE_ID>"+result1.getInt("COURT_CASE_ID")+"</COURT_CASE_ID>" ;	
	        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
	        			xml+="<EMPLOYEE_ID>"+result1.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;
	        			xml+="<FINAL_ORDER_ID>"+result1.getString("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;
	        			
	        			xml+="<COURT_NAME>"+result1.getString("COURT_NAME")+"</COURT_NAME>" ;	
	        			xml+="<COURT_LOCATION>"+result1.getString("COURT_LOCATION")+"</COURT_LOCATION>" ;	
	        			xml+="<CASE_FILED_ON>"+result1.getString("CASE_FILED_ON")+"</CASE_FILED_ON>" ;
	        			
	        			xml+="<COURT_CASE_NO>"+result1.getString("COURT_CASE_NO")+"</COURT_CASE_NO>" ;	
	        			
	        			xml+="<IS_STAY_ORDER_ISSUED>"+result1.getString("IS_STAY_ORDER_ISSUED")+"</IS_STAY_ORDER_ISSUED>" ;	
	        			xml+="<STAY_ORDER_DATE>"+result1.getString("STAY_ORDER_DATE")+"</STAY_ORDER_DATE>" ;		
	        			xml+="<STAY_ORDER_DETAIL>"+result1.getString("STAY_ORDER_DETAIL")+"</STAY_ORDER_DETAIL>" ;	
	        			
	        			
	        			xml+="<IS_STAY_VACATED>"+result1.getString("IS_STAY_VACATED")+"</IS_STAY_VACATED>" ;        			
	        			xml+="<REASON_FOR_VACATE>"+result1.getString("REASON_FOR_VACATE")+"</REASON_FOR_VACATE>" ;	
	        			xml+="<STAY_VACATED_DATE>"+result1.getString("STAY_VACATED_DATE")+"</STAY_VACATED_DATE>" ;	
	        			
	        			
	        			xml+="<LAST_HEARING_DATE>"+result1.getString("LAST_HEARING_DATE")+"</LAST_HEARING_DATE>" ;	
	        			xml+="<NEXT_HEARING_DATE>"+result1.getString("NEXT_HEARING_DATE")+"</NEXT_HEARING_DATE>" ;	
	        			xml+="<REMARKS>"+result1.getString("REMARKS")+"</REMARKS>" ;
	        			
	        			
	        			xml+="<CASE_STATUS>"+result1.getString("CASE_STATUS")+"</CASE_STATUS>" ;
	        			xml+="<PROCESS_FLOW_ID>"+result1.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>" ;	
	        				        	
	        		}
	        		
	        		xml=xml+"</response>";


	        	}
	        	catch(Exception e)
	        	{
	        		xml="<response> <command>get_courtcaseid</command><flag>failure</flag> </response>";
	        		e.printStackTrace();
	        	}

	        }

	        
	        
	        else if(strCommand.equalsIgnoreCase("getcourtcaseid"))
	        {
	        
	        	try
	        	{

	        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

	        		String sql2="SELECT COURT_CASE_ID " +
	        		"FROM HRM_DP_COURT_CASES_TRN " +
	        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
	        		"AND process_flow_id<>'FR'";
	        		
	         		xml="";
	        		xml="<response> <flag>success</flag><command>getcourtcaseid</command>" ;
	        		
	        
	        		Statement ste = connection.createStatement();
	        		ResultSet result1e = ste.executeQuery(sql2);
	        		while(result1e.next()) 
	        		{
	        			

	        			xml+="<COURT_CASE_ID>"+result1e.getInt("COURT_CASE_ID")+"</COURT_CASE_ID>" ;	
	        			
	        		}
	        		System.out.println("query  "+xml);
	        		result1e.close();
	        		ste.close();

	      
	        		xml=xml+"</response>";


	        	}
	        	catch(Exception e)
	        	{
	        		xml="<response> <command>getcourtcaseid</command><flag>failure</flag> </response>";
	        		e.printStackTrace();
	        	}

	        }
	        else if(strCommand.equalsIgnoreCase("getfinalid_update"))
	        {
	        
	        	try
	        	{

	        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

	        		String sql2="SELECT FINAL_ORDER_ID " +
	        		"FROM HRM_DP_PUNISHMENTS_TRN " +
	        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
	        		"AND process_flow_id='FR'";
	        		
	         		xml="";
	        		xml="<response> <flag>success</flag><command>getfinalid_update</command>" ;
	        		
	        
	        		Statement ste = connection.createStatement();
	        		ResultSet result1e = ste.executeQuery(sql2);
	        		while(result1e.next()) 
	        		{
	        			

	        			xml+="<FINAL_ORDER_ID>"+result1e.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
	        			
	        		}
	        		System.out.println("query  "+xml);
	        		result1e.close();
	        		ste.close();

	        		//int i=0;

	        		xml=xml+"</response>";


	        	}
	        	catch(Exception e)
	        	{
	        		xml="<response> <command>getfinalid_update</command><flag>failure</flag> </response>";
	        		e.printStackTrace();
	        	}

	        }
	        

   
	        		else if(strCommand.equalsIgnoreCase("submit_data_Update"))
			       {
			    	   System.out.println("under submit_data_Update");
			    	   try
			    	   {
			
			
			    		   String Columns="";  
			
			    		   String My_sql1="UPDATE " +
			    		   "HRM_DP_COURT_CASES_TRN SET " ;
			
			    		   String final_order_id="",court_case_id="";
			    		   String courtname="",courtlocation="";
			    		   String casefiledt="",caseno ="";
			
			    		   String staytdt="",stayorderdtls="",Is_Stay_order_issued_val="";
			    		   String Stay_vacated_val ="",stayvacateddt="",reasonfrvacate="";
			    		   String lasthearingdt="",nexthearingdt="",lastremark="",casestatus="";
			
			
			    		   int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
			    		   int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
			    		   final_order_id=request.getParameter("final_order_id");
			    		   court_case_id=request.getParameter("court_case_id");
			
			    		   courtname=request.getParameter("courtname");
			    		   courtlocation=request.getParameter("courtlocation");
			    		   casefiledt=request.getParameter("casefiledt");
			    		   caseno=request.getParameter("caseno");
			
			
			
			    		   Columns+=     " COURT_NAME='"+courtname+"' " +
			    		   " ,COURT_LOCATION='"+courtlocation+"' " +
			    		   " ,CASE_FILED_ON=to_date('"+casefiledt+"','dd/mm/yyyy')"+
			    		   " ,COURT_CASE_NO='"+caseno+"' " ;
			
			
			    		   Is_Stay_order_issued_val=request.getParameter("Is_Stay_order_issued_val");
			    		   System.out.println("Is_Stay_order_issued_val"+Is_Stay_order_issued_val);
			
			    		   if(Is_Stay_order_issued_val.length()!=0)
			    		   {   			  
			    			   Columns+=", IS_STAY_ORDER_ISSUED ='"+Is_Stay_order_issued_val+"' ";
			
			    		   }
			    		   else 
			    		   {
			    			   Columns+=", IS_STAY_ORDER_ISSUED ='' ";
			    		   }   
			
			
			    		   staytdt=request.getParameter("staytdt");
			    		   System.out.println("staytdt"+staytdt);
			    		   if(staytdt.length()!=0)
			    		   {
			
			    			   Columns+= ",STAY_ORDER_DATE =to_date('"+staytdt+"','dd/mm/yyyy')";
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= ",STAY_ORDER_DATE =''";
			    		   }
			
			    		   stayorderdtls=request.getParameter("stayorderdtls");
			    		   if(stayorderdtls.length()!=0)
			    		   {
			
			    			   Columns+= ",STAY_ORDER_DETAIL ='"+stayorderdtls+"'";
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= ",STAY_ORDER_DETAIL =''";
			    		   }
			
			
			    		   Stay_vacated_val=request.getParameter("Stay_vacated_val");
			    		   System.out.println("Stay_vacated_val"+Stay_vacated_val);
			    		   if(Stay_vacated_val.length()!=0)
			    		   {
			
			    			   Columns+= ",IS_STAY_VACATED ='"+Stay_vacated_val+"'";
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= ",IS_STAY_VACATED =''";
			    		   }
			
			    		   stayvacateddt=request.getParameter("stayvacateddt");
			    		   if(stayvacateddt.length()!=0)
			    		   {
			
			    			   Columns+= ",STAY_VACATED_DATE =to_date('"+stayvacateddt+"','dd/mm/yyyy')";
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= ",STAY_VACATED_DATE =''";
			
			    		   }
			
			    		   reasonfrvacate=request.getParameter("reasonfrvacate");
			    		   if(reasonfrvacate.length()!=0)
			    		   {
			
			    			   Columns+= " ,REASON_FOR_VACATE='"+reasonfrvacate+"'";
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= " ,REASON_FOR_VACATE='' ";
			    		   }
			
			
			    		   lasthearingdt=request.getParameter("lasthearingdt");
			    		   System.out.println("lasthearingdt"+lasthearingdt); 
			    		   if(lasthearingdt.length()!=0)
			    		   {
			
			    			   Columns+= " ,LAST_HEARING_DATE=to_date('"+lasthearingdt+"','dd/mm/yyyy') ";    	
			
			    		   }
			    		   else
			    		   {
			    			   Columns+= ",LAST_HEARING_DATE =''";
			    		   }
			
			    		   nexthearingdt=request.getParameter("nexthearingdt"); 
			    		   if(nexthearingdt.length()!=0)
			    		   {        			     			    
			    			   Columns+= " ,NEXT_HEARING_DATE=to_date('"+nexthearingdt+"','dd/mm/yyyy') ";    			       
			    		   }  
			    		   else
			    		   {
			    			   Columns+= " ,NEXT_HEARING_DATE='' "; 
			    		   }
			
			
			
			    		   lastremark=request.getParameter("lastremark");
			    		   System.out.println("lastremark"+lastremark); 
			
			    		   Columns+= ",REMARKS ='"+lastremark+"'";
			
			    		   casestatus=request.getParameter("casestatus");
			    		   Columns+= ",CASE_STATUS ='"+casestatus+"'";
			
			    		   
			
			    		   Columns+= ",UPDATED_BY_USER_ID ='"+updatedby+"'" +
			    		   ",UPDATED_DATE=clock_timestamp()" +  		              
			    		   " ,PROCESS_FLOW_ID='MD' ";
			
			    		   My_sql1+=Columns+ "where EMPLOYEE_ID="+txtEmployeeid+" and FINAL_ORDER_ID="+final_order_id+" and CHARGE_MEMO_ID='"+chargememoid+"'and COURT_CASE_ID='"+court_case_id+"' " ;
			
			
			
			    		   System.out.println("My_sql1   "+My_sql1);
			
			    		   Statement st = connection.createStatement();
			    		   st.execute(My_sql1);
			
			    		   xml="";
			    		   xml="<response> <flag>success</flag><command>submit_data_Update</command>" ;
			    		   xml=xml+"</response>";
			    	   }
			    	   catch(Exception e)
			    	   {
			    		   xml="<response> <command>submit_data_Update</command><flag>failure</flag> </response>";
			    		   e.printStackTrace();
			    	   }
			
			       }       

	        
	        
	        
	        		else if(strCommand.equalsIgnoreCase("submit_data_Validate"))
				       {
				    	   System.out.println("under submit_data_Validate");
				    	   try
				    	   {
				
				
				    		   String Columns="";  
				
				    		   String My_sql1="UPDATE " +
				    		   "HRM_DP_COURT_CASES_TRN SET " ;
				
				    		   String final_order_id="",court_case_id="";
				    		   String courtname="",courtlocation="";
				    		   String casefiledt="",caseno ="";
				
				    		   String staytdt="",stayorderdtls="",Is_Stay_order_issued_val="";
				    		   String Stay_vacated_val ="",stayvacateddt="",reasonfrvacate="";
				    		   String lasthearingdt="",nexthearingdt="",lastremark="",casestatus="";
				
				
				    		   int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
				    		   int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
				    		   final_order_id=request.getParameter("final_order_id");
				    		   court_case_id=request.getParameter("court_case_id");
				
				    		   courtname=request.getParameter("courtname");
				    		   courtlocation=request.getParameter("courtlocation");
				    		   casefiledt=request.getParameter("casefiledt");
				    		   caseno=request.getParameter("caseno");
				
				
				
				    		   Columns+=     " COURT_NAME='"+courtname+"' " +
				    		   " ,COURT_LOCATION='"+courtlocation+"' " +
				    		   " ,CASE_FILED_ON=to_date('"+casefiledt+"','dd/mm/yyyy')"+
				    		   " ,COURT_CASE_NO='"+caseno+"' " ;
				
				
				    		   Is_Stay_order_issued_val=request.getParameter("Is_Stay_order_issued_val");
				    		   System.out.println("Is_Stay_order_issued_val"+Is_Stay_order_issued_val);
				
				    		   if(Is_Stay_order_issued_val.length()!=0)
				    		   {   			  
				    			   Columns+=", IS_STAY_ORDER_ISSUED ='"+Is_Stay_order_issued_val+"' ";
				
				    		   }
				    		   else 
				    		   {
				    			   Columns+=", IS_STAY_ORDER_ISSUED ='' ";
				    		   }   
				
				
				    		   staytdt=request.getParameter("staytdt");
				    		   System.out.println("staytdt"+staytdt);
				    		   if(staytdt.length()!=0)
				    		   {
				
				    			   Columns+= ",STAY_ORDER_DATE =to_date('"+staytdt+"','dd/mm/yyyy')";
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= ",STAY_ORDER_DATE =''";
				    		   }
				
				    		   stayorderdtls=request.getParameter("stayorderdtls");
				    		   if(stayorderdtls.length()!=0)
				    		   {
				
				    			   Columns+= ",STAY_ORDER_DETAIL ='"+stayorderdtls+"'";
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= ",STAY_ORDER_DETAIL =''";
				    		   }
				
				
				    		   Stay_vacated_val=request.getParameter("Stay_vacated_val");
				    		   System.out.println("Stay_vacated_val"+Stay_vacated_val);
				    		   if(Stay_vacated_val.length()!=0)
				    		   {
				
				    			   Columns+= ",IS_STAY_VACATED ='"+Stay_vacated_val+"'";
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= ",IS_STAY_VACATED =''";
				    		   }
				
				    		   stayvacateddt=request.getParameter("stayvacateddt");
				    		   if(stayvacateddt.length()!=0)
				    		   {
				
				    			   Columns+= ",STAY_VACATED_DATE =to_date('"+stayvacateddt+"','dd/mm/yyyy')";
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= ",STAY_VACATED_DATE =''";
				
				    		   }
				
				    		   reasonfrvacate=request.getParameter("reasonfrvacate");
				    		   if(reasonfrvacate.length()!=0)
				    		   {
				
				    			   Columns+= " ,REASON_FOR_VACATE='"+reasonfrvacate+"'";
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= " ,REASON_FOR_VACATE='' ";
				    		   }
				
				
				    		   lasthearingdt=request.getParameter("lasthearingdt");
				    		   System.out.println("lasthearingdt"+lasthearingdt); 
				    		   if(lasthearingdt.length()!=0)
				    		   {
				
				    			   Columns+= " ,LAST_HEARING_DATE=to_date('"+lasthearingdt+"','dd/mm/yyyy') ";    	
				
				    		   }
				    		   else
				    		   {
				    			   Columns+= ",LAST_HEARING_DATE =''";
				    		   }
				
				    		   nexthearingdt=request.getParameter("nexthearingdt"); 
				    		   if(nexthearingdt.length()!=0)
				    		   {        			     			    
				    			   Columns+= " ,NEXT_HEARING_DATE=to_date('"+nexthearingdt+"','dd/mm/yyyy') ";    			       
				    		   }  
				    		   else
				    		   {
				    			   Columns+= " ,NEXT_HEARING_DATE='' "; 
				    		   }
				
				
				
				    		   lastremark=request.getParameter("lastremark");
				    		   System.out.println("lastremark"+lastremark); 
				
				    		   Columns+= ",REMARKS ='"+lastremark+"'";
				
				    		   casestatus=request.getParameter("casestatus");
				    		   Columns+= ",CASE_STATUS ='"+casestatus+"'";
				
				    		   
				
				    		   Columns+= ",UPDATED_BY_USER_ID ='"+updatedby+"'" +
				    		   ",UPDATED_DATE=clock_timestamp()" +  		              
				    		   " ,PROCESS_FLOW_ID='FR' ";
				
				    		   My_sql1+=Columns+ "where EMPLOYEE_ID="+txtEmployeeid+" and FINAL_ORDER_ID="+final_order_id+" and CHARGE_MEMO_ID="+chargememoid+"and COURT_CASE_ID="+court_case_id+" " ;
				
				
				
				    		   System.out.println("My_sql1   "+My_sql1);
				
				    		   Statement st = connection.createStatement();
				    		   st.execute(My_sql1);
				
				    		   xml="";
				    		   xml="<response> <flag>success</flag><command>submit_data_Validate</command>" ;
				    		   xml=xml+"</response>";
				    	   }
				    	   catch(Exception e)
				    	   {
				    		   xml="<response> <command>submit_data_Validate</command><flag>failure</flag> </response>";
				    		   e.printStackTrace();
				    	   }
				
				       } 
	        
	     
	        
	        
	        
			      if(strCommand.equalsIgnoreCase("delete"))
			        {
			    	  
			        	try
			        	{
			        		System.out.println("deleteinside");
			        		String txtEmployeeid = request.getParameter("txtEmployeeid");
			        		String finalorderid = request.getParameter("finalorderid");
			        		String court_case_id = request.getParameter("court_case_id");
			        		      
			        	sql="delete from HRM_DP_COURT_CASES_TRN  WHERE EMPLOYEE_ID='"+txtEmployeeid+"' " +
							" AND FINAL_ORDER_ID ='"+finalorderid+"'"+ 
							 "AND COURT_CASE_ID ='"+court_case_id+"'"  ;
			        	
			        	System.out.println("sql"+sql);
					    Statement st = connection.createStatement();
					    st.execute(sql);
					    xml="<response><status>success</status><command>delete</command></response>";
			        	}
			        	catch (Exception e) 
			        	{
			        		xml="<response><status>failure</status></response>";
			        		e.printStackTrace();
						}
			        	System.out.println(xml);
				          
			        }
        
        
        
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
}