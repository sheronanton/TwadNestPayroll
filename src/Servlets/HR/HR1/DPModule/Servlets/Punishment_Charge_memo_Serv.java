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
public class Punishment_Charge_memo_Serv extends HttpServlet 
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
         //Statement ste=null;
 		//ResultSet result1e=null;
       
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
	
   

        if(strCommand.equalsIgnoreCase("load_data"))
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
        
        
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		String txtEmployeeid = request.getParameter("txtEmployeeid");
        		String finalorderid = request.getParameter("finalorderid");
        		      
        	sql="delete from HRM_DP_PUNISHMENTS_TRN  WHERE EMPLOYEE_ID='"+txtEmployeeid+"' " +
				" AND FINAL_ORDER_ID ='"+finalorderid+"'"  ;
        	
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
        
        if(strCommand.equalsIgnoreCase("load_data_update"))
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
        
        
        
        if(strCommand.equalsIgnoreCase("load_data_validate"))
        {
        	System.out.println("under load_data_validate");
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
        		xml="<response> <flag>success</flag><command>load_data_validate</command>" ;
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
            System.out.println("xml"+xml);

        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>load_data_validate</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
        
        
        if(strCommand.equalsIgnoreCase("update_get"))
        {
        	System.out.println("under update_get");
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
        		"  IS_CENSURE, " +
        		"  IS_FINED, " +
        		"  FINE_RECOVERY_AMT, " +
        		"  IS_INCREMENT_STOP, " +
        		"  TO_CHAR(INCEREMENT_STOP_UPTO,'dd/mm/yyyy') AS INCEREMENT_STOP_UPTO, " +
        		"  IS_SUSPENDED, " +
        		"  TO_CHAR(SUSPENDED_FROM,'dd/mm/yyyy') AS SUSPENDED_FROM, " +
        		"  TO_CHAR(SUSPENDED_UPTO,'dd/mm/yyyy') AS SUSPENDED_UPTO, " +
        		"  IS_PROMOTION_STOP, " +
        		"  TO_CHAR(PROMOTION_STOP_UPTO,'dd/mm/yyyy') AS PROMOTION_STOP_UPTO, " +
        		"  IS_REDUCTION_IN_RANK, " +
        		"  REDUCED_RANK_DESIG_ID, " +
        		"  TO_CHAR(REDUCTION_EFFECT_FROM,'dd/mm/yyyy') AS REDUCTION_EFFECT_FROM, " +
        		"  REMARKS, " +
        		"  PROCESS_FLOW_ID, " +
        		"  IS_COMPLSRY_RETRMNT, " +
        		"  TO_CHAR(RETIREMNT_EFFECT_FROM,'dd/mm/yyyy') AS RETIREMNT_EFFECT_FROM, " +
        		"  IS_DISSMISS_REMOVAL, " +
        		"  TO_CHAR(DISMISS_REMVL_EFFECT_FROM,'dd/mm/yyyy') AS DISMISS_REMVL_EFFECT_FROM " +        		
        		"FROM HRM_DP_PUNISHMENTS_TRN " +
        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
        		"AND final_order_id  ="+final_order_id+" " +
        		"AND process_flow_id<> 'FR' " +
        		"AND CHARGE_MEMO_ID  ="+chargememoid+"";

        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        		xml="";
        		xml="<response> <flag>success</flag><command>update_get</command>" ;
        		int i=0;
        		if(result1.next()) 
        		{



        			xml+="<FINAL_ORDER_ID>"+result1.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
        			xml+="<EMPLOYEE_ID>"+result1.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;
        			
        			xml+="<FINAL_ORDER_DATE>"+result1.getString("FINAL_ORDER_DATE")+"</FINAL_ORDER_DATE>" ;	
        			xml+="<FINAL_AUTHORITY_NAME>"+result1.getString("FINAL_AUTHORITY_NAME")+"</FINAL_AUTHORITY_NAME>" ;	
        			xml+="<FINAL_AUTHORITY_DESIG>"+result1.getString("FINAL_AUTHORITY_DESIG")+"</FINAL_AUTHORITY_DESIG>" ;
        			
        			xml+="<IS_CENSURE>"+result1.getString("IS_CENSURE")+"</IS_CENSURE>" ;	
        			
        			xml+="<IS_FINED>"+result1.getString("IS_FINED")+"</IS_FINED>" ;	
        			xml+="<FINE_RECOVERY_AMT>"+result1.getString("FINE_RECOVERY_AMT")+"</FINE_RECOVERY_AMT>" ;	
        			
        			xml+="<IS_INCREMENT_STOP>"+result1.getString("IS_INCREMENT_STOP")+"</IS_INCREMENT_STOP>" ;	
        			xml+="<INCEREMENT_STOP_UPTO>"+result1.getString("INCEREMENT_STOP_UPTO")+"</INCEREMENT_STOP_UPTO>" ;
        			
        			xml+="<IS_SUSPENDED>"+result1.getString("IS_SUSPENDED")+"</IS_SUSPENDED>" ;	
        			xml+="<SUSPENDED_FROM>"+result1.getString("SUSPENDED_FROM")+"</SUSPENDED_FROM>" ;	
        			xml+="<SUSPENDED_UPTO>"+result1.getString("SUSPENDED_UPTO")+"</SUSPENDED_UPTO>" ;	
        			
        			xml+="<IS_PROMOTION_STOP>"+result1.getString("IS_PROMOTION_STOP")+"</IS_PROMOTION_STOP>" ;	
        			xml+="<PROMOTION_STOP_UPTO>"+result1.getString("PROMOTION_STOP_UPTO")+"</PROMOTION_STOP_UPTO>" ;
        			
        			xml+="<IS_REDUCTION_IN_RANK>"+result1.getString("IS_REDUCTION_IN_RANK")+"</IS_REDUCTION_IN_RANK>" ;	
        			xml+="<REDUCED_RANK_DESIG_ID>"+result1.getString("REDUCED_RANK_DESIG_ID")+"</REDUCED_RANK_DESIG_ID>" ;	
        			xml+="<REDUCTION_EFFECT_FROM>"+result1.getString("REDUCTION_EFFECT_FROM")+"</REDUCTION_EFFECT_FROM>" ;	
        			
        			xml+="<REMARKS>"+result1.getString("REMARKS")+"</REMARKS>" ;	
        			xml+="<PROCESS_FLOW_ID>"+result1.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>" ;	
        			
        			xml+="<IS_COMPLSRY_RETRMNT>"+result1.getString("IS_COMPLSRY_RETRMNT")+"</IS_COMPLSRY_RETRMNT>" ;	
        			xml+="<RETIREMNT_EFFECT_FROM>"+result1.getString("RETIREMNT_EFFECT_FROM")+"</RETIREMNT_EFFECT_FROM>" ;	
        			
        			xml+="<IS_DISSMISS_REMOVAL>"+result1.getString("IS_DISSMISS_REMOVAL")+"</IS_DISSMISS_REMOVAL>" ;
        			xml+="<DISMISS_REMVL_EFFECT_FROM>"+result1.getString("DISMISS_REMVL_EFFECT_FROM")+"</DISMISS_REMVL_EFFECT_FROM>" ;
        	
        		}
        		
        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>update_get</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
        
        
        
        if(strCommand.equalsIgnoreCase("validate_get"))
        {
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
        		"  IS_CENSURE, " +
        		"  IS_FINED, " +
        		"  FINE_RECOVERY_AMT, " +
        		"  IS_INCREMENT_STOP, " +
        		"  TO_CHAR(INCEREMENT_STOP_UPTO,'dd/mm/yyyy') AS INCEREMENT_STOP_UPTO, " +
        		"  IS_SUSPENDED, " +
        		"  TO_CHAR(SUSPENDED_FROM,'dd/mm/yyyy') AS SUSPENDED_FROM, " +
        		"  TO_CHAR(SUSPENDED_UPTO,'dd/mm/yyyy') AS SUSPENDED_UPTO, " +
        		"  IS_PROMOTION_STOP, " +
        		"  TO_CHAR(PROMOTION_STOP_UPTO,'dd/mm/yyyy') AS PROMOTION_STOP_UPTO, " +
        		"  IS_REDUCTION_IN_RANK, " +
        		"  REDUCED_RANK_DESIG_ID, " +
        		"  TO_CHAR(REDUCTION_EFFECT_FROM,'dd/mm/yyyy') AS REDUCTION_EFFECT_FROM, " +
        		"  REMARKS, " +
        		"  PROCESS_FLOW_ID, " +
        		"  IS_COMPLSRY_RETRMNT, " +
        		"  TO_CHAR(RETIREMNT_EFFECT_FROM,'dd/mm/yyyy') AS RETIREMNT_EFFECT_FROM, " +
        		"  IS_DISSMISS_REMOVAL, " +
        		"  TO_CHAR(DISMISS_REMVL_EFFECT_FROM,'dd/mm/yyyy') AS DISMISS_REMVL_EFFECT_FROM " +        		
        		"FROM HRM_DP_PUNISHMENTS_TRN " +
        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
        		"AND final_order_id  ="+final_order_id+" " +
        		"AND process_flow_id<> 'FR' " +
        		"AND CHARGE_MEMO_ID  ="+chargememoid+"";

        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        		xml="";
        		xml="<response> <flag>success</flag><command>validate_get</command>" ;
        		int i=0;
        		if(result1.next()) 
        		{



        			xml+="<FINAL_ORDER_ID>"+result1.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
        			xml+="<EMPLOYEE_ID>"+result1.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;
        			
        			xml+="<FINAL_ORDER_DATE>"+result1.getString("FINAL_ORDER_DATE")+"</FINAL_ORDER_DATE>" ;	
        			xml+="<FINAL_AUTHORITY_NAME>"+result1.getString("FINAL_AUTHORITY_NAME")+"</FINAL_AUTHORITY_NAME>" ;	
        			xml+="<FINAL_AUTHORITY_DESIG>"+result1.getString("FINAL_AUTHORITY_DESIG")+"</FINAL_AUTHORITY_DESIG>" ;
        			
        			xml+="<IS_CENSURE>"+result1.getString("IS_CENSURE")+"</IS_CENSURE>" ;	
        			
        			xml+="<IS_FINED>"+result1.getString("IS_FINED")+"</IS_FINED>" ;	
        			xml+="<FINE_RECOVERY_AMT>"+result1.getString("FINE_RECOVERY_AMT")+"</FINE_RECOVERY_AMT>" ;	
        			
        			xml+="<IS_INCREMENT_STOP>"+result1.getString("IS_INCREMENT_STOP")+"</IS_INCREMENT_STOP>" ;	
        			xml+="<INCEREMENT_STOP_UPTO>"+result1.getString("INCEREMENT_STOP_UPTO")+"</INCEREMENT_STOP_UPTO>" ;
        			
        			xml+="<IS_SUSPENDED>"+result1.getString("IS_SUSPENDED")+"</IS_SUSPENDED>" ;	
        			xml+="<SUSPENDED_FROM>"+result1.getString("SUSPENDED_FROM")+"</SUSPENDED_FROM>" ;	
        			xml+="<SUSPENDED_UPTO>"+result1.getString("SUSPENDED_UPTO")+"</SUSPENDED_UPTO>" ;	
        			
        			xml+="<IS_PROMOTION_STOP>"+result1.getString("IS_PROMOTION_STOP")+"</IS_PROMOTION_STOP>" ;	
        			xml+="<PROMOTION_STOP_UPTO>"+result1.getString("PROMOTION_STOP_UPTO")+"</PROMOTION_STOP_UPTO>" ;
        			
        			xml+="<IS_REDUCTION_IN_RANK>"+result1.getString("IS_REDUCTION_IN_RANK")+"</IS_REDUCTION_IN_RANK>" ;	
        			xml+="<REDUCED_RANK_DESIG_ID>"+result1.getString("REDUCED_RANK_DESIG_ID")+"</REDUCED_RANK_DESIG_ID>" ;	
        			xml+="<REDUCTION_EFFECT_FROM>"+result1.getString("REDUCTION_EFFECT_FROM")+"</REDUCTION_EFFECT_FROM>" ;	
        			
        			xml+="<REMARKS>"+result1.getString("REMARKS")+"</REMARKS>" ;	
        			xml+="<PROCESS_FLOW_ID>"+result1.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>" ;	
        			
        			xml+="<IS_COMPLSRY_RETRMNT>"+result1.getString("IS_COMPLSRY_RETRMNT")+"</IS_COMPLSRY_RETRMNT>" ;	
        			xml+="<RETIREMNT_EFFECT_FROM>"+result1.getString("RETIREMNT_EFFECT_FROM")+"</RETIREMNT_EFFECT_FROM>" ;	
        			
        			xml+="<IS_DISSMISS_REMOVAL>"+result1.getString("IS_DISSMISS_REMOVAL")+"</IS_DISSMISS_REMOVAL>" ;
        			xml+="<DISMISS_REMVL_EFFECT_FROM>"+result1.getString("DISMISS_REMVL_EFFECT_FROM")+"</DISMISS_REMVL_EFFECT_FROM>" ;
        	
        		}
        		
        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>validate_get</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
        
        
        else if(strCommand.equalsIgnoreCase("load_desig"))
        {
        	//System.out.println("under load_data");
        	try
        	{

        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

        		int rank_id=0;

        		sql="SELECT post_rank_id " +
        		"FROM " +
        		"  (SELECT * FROM hrm_emp_current_posting WHERE employee_id="+txtEmployeeid+" " +
        		"  )aa " +
        		"LEFT OUTER JOIN " +
        		"  ( SELECT * FROM hrm_mst_designations " +
        		"  )bb " +
        		"ON aa.designation_id=bb.designation_id"
        		;

        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        		if(result1.next()) 
        		{

        			rank_id=result1.getInt("post_rank_id");
        		}
        		result1.close();
        		st.close();



        		xml="";
        		xml="<response> <flag>success</flag><command>load_desig</command>" ;
        		sql="SELECT designation_id,designation FROM hrm_mst_designations where POST_RANK_ID>"+rank_id+"";
        		int n=0;
        		st = connection.createStatement();
        		result1 = st.executeQuery(sql);
        		while(result1.next()) 
        		{
        			n++;

        			xml+="<designation_id>"+result1.getInt("designation_id")+"</designation_id>" ;	
        			xml+="<designation>"+result1.getString("designation")+"</designation>" ;	
        		}
        		System.out.println("n value "+n);
        		result1.close();
        		st.close();

        		//int i=0;

        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>load_desig</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
        
        else if(strCommand.equalsIgnoreCase("getmemoid"))
        {
        	//System.out.println("under load_data");
        	try
        	{

        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

        		int rank_id=0;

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

        		String sql2="SELECT FINAL_ORDER_ID " +
        		"FROM HRM_DP_PUNISHMENTS_TRN " +
        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
        		"AND process_flow_id<> 'FR'";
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
        		
        		  Statement ste = connection.createStatement();
        		  ResultSet result1e = ste.executeQuery(sql2);
        		while(result1e.next()) 
        		{
        			

        			xml+="<FINAL_ORDER_ID>"+result1e.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
        			
        		}
        		
        		result1e.close();
        		ste.close();

        		//int i=0;

        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>getmemoid</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }
        
        
        
        else if(strCommand.equalsIgnoreCase("getmemoid_validate"))
        {
        	//System.out.println("under load_data");
        	try
        	{

        		int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));

        		int rank_id=0;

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

        		String sql2="SELECT FINAL_ORDER_ID " +
        		"FROM HRM_DP_PUNISHMENTS_TRN " +
        		"WHERE EMPLOYEE_ID   ="+txtEmployeeid+" " +
        		"AND process_flow_id<> 'FR'";
        		Statement st = connection.createStatement();
        		ResultSet result1 = st.executeQuery(sql);
        	



        		xml="";
        		xml="<response> <flag>success</flag><command>getmemoid_validate</command>" ;
        		
        		while(result1.next()) 
        		{
        			

        			xml+="<CHARGE_MEMO_ID>"+result1.getInt("CHARGE_MEMO_ID")+"</CHARGE_MEMO_ID>" ;	
        			xml+="<CHARGE_MEMO_NO>"+result1.getString("CHARGE_MEMO_NO")+"</CHARGE_MEMO_NO>" ;	
        		}
        		
        		result1.close();
        		st.close();
        		
        		 Statement ste = connection.createStatement();
        		 ResultSet result1e = ste.executeQuery(sql2);
        		while(result1e.next()) 
        		{
        			

        			xml+="<FINAL_ORDER_ID>"+result1e.getInt("FINAL_ORDER_ID")+"</FINAL_ORDER_ID>" ;	
        			
        		}
        		
        		result1e.close();
        		ste.close();

        		//int i=0;

        		xml=xml+"</response>";


        	}
        	catch(Exception e)
        	{
        		xml="<response> <command>load_desig</command><flag>failure</flag> </response>";
        		e.printStackTrace();
        	}

        }

       else if(strCommand.equalsIgnoreCase("submit_date"))
       {
    	  System.out.println("under submit_date");
    	   try
    	   {

    
    		   String Columns="",Values="VALUES ( " ;  
    		   
    		   String My_sql="INSERT " +
    		   "INTO HRM_DP_PUNISHMENTS_TRN " +
    		   "  ( " ;   	
    		   String disorremoval_val_eff="",compuretmnt_val_from="",reductionrank_rank_eff_fr="",wtihholdpromo_val_upto="",suspension_val_to_dt="";
    		   String suspension_val_fr_dt="",withholdinginc_val_dt="",finalorderdt="";
    		   String disorremoval_val,issuingauthoname ="",issueauthodesing ="";
    		   String reductionrank_rank_vl ="";
    		   String Recovery_val_amt ="";
    		   int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
    		   int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
    		   Columns+=" CHARGE_MEMO_ID, EMPLOYEE_ID, " ;
    		   Values+=  ""+chargememoid+", " +
    		   "    "+txtEmployeeid+" " ;
    		   
    		   try
    		   {
    		    finalorderdt=request.getParameter("finalorderdt");
    		    issuingauthoname=request.getParameter("issuingauthoname");
    		    issueauthodesing=request.getParameter("issueauthodesing");
    		    Columns+="FINAL_ORDER_DATE, " +
    		    		" FINAL_AUTHORITY_NAME, " +
    		    		" FINAL_AUTHORITY_DESIG " ;
    		   }
    		   catch(Exception s)
    		   {
    			   s.getMessage();
    		   }
    		   Values+=  ",to_date('"+finalorderdt+"','dd/mm/yyyy') " +
    		             "    ,'"+issuingauthoname+"' " +
    		             "   , '"+issueauthodesing+"' " ;
    		   
    		   
    		   String Censure_val=request.getParameter("Censure_val");
    	 System.out.println("Censure_val"+Censure_val);
    		  
    		   if(Censure_val.length()!=0)
    		   {   			  
    			   Columns+=", IS_CENSURE " ;
     		       Values+=",'"+Censure_val+"' " ;
    		   }
    		          		  
    		   String Recovery_val=request.getParameter("Recovery_val");
    System.out.println("Recovery_val"+Recovery_val);
    		   if(Recovery_val.length()!=0)
    		   {
    			   Columns+= ", IS_FINED ";
    			   Values+= " ,'"+Recovery_val+"' " ;
    		   }
    		   
    		 Recovery_val_amt=request.getParameter("Recovery_val_amt");
    		  if(Recovery_val_amt.length()!=0)
    		  {
    		      Columns+=", FINE_RECOVERY_AMT " ;
    		      Values+=  ",' "+Recovery_val_amt+"' " ;      		  
    		   }
    		   
    		   String withholdinginc_val=request.getParameter("withholdinginc_val");
        System.out.println("withholdinginc_val "+withholdinginc_val);
        System.out.println("withholdinginc_val length "+withholdinginc_val.length());
    		   if(withholdinginc_val.length()!=0)
   			   {
        			   Columns+= " ,IS_INCREMENT_STOP ";
        			   Values+= " ,'"+withholdinginc_val+"' " ;
        	   }
    		   
    		    withholdinginc_val_dt=request.getParameter("withholdinginc_val_dt");
    		    System.out.println("withholdinginc_val_dt "+withholdinginc_val_dt);
    	        System.out.println("withholdinginc_val_dt length "+withholdinginc_val_dt.length());
    		    if(withholdinginc_val_dt.length()!=0)
      			{
           			   Columns+= " ,INCEREMENT_STOP_UPTO ";
           			   Values+=  " ,to_date('"+withholdinginc_val_dt+"','dd/mm/yyyy') ";
           	    }
    		    
    		    
     		   String suspension_chk_val=request.getParameter("suspension_chk_val");
        System.out.println("suspension_chk_val"+suspension_chk_val);
    		   if(suspension_chk_val.length()!=0)
    		    {
           			   Columns+= ", IS_SUSPENDED ";
           			   Values+=  ",'"+suspension_chk_val+"' " ;
           	    }
    		   
    		   suspension_val_fr_dt=request.getParameter("suspension_val_fr_dt");
    		   if(suspension_val_fr_dt.length()!=0)
   		        {
          			   Columns+= " ,SUSPENDED_FROM ";
          			   Values+=   " ,to_date('"+suspension_val_fr_dt+"','dd/mm/yyyy') " ;
          	    }
    		   
    		   suspension_val_to_dt=request.getParameter("suspension_val_to_dt");
    		   if(suspension_val_to_dt.length()!=0)
  		        {
         			   Columns+= " ,SUSPENDED_UPTO ";
         			   Values+=  "    ,to_date('"+suspension_val_to_dt+"','dd/mm/yyyy') " ;
         	    }
    		   
    		   
    		   String wtihholdpromo_val=request.getParameter("wtihholdpromo_val");
         System.out.println("wtihholdpromo_val"+wtihholdpromo_val); 
    			   if(wtihholdpromo_val.length()!=0)
      		        {
             			   Columns+= " ,IS_PROMOTION_STOP ";
             			   Values+= "  ,  '"+wtihholdpromo_val+"' " ;
             	    }
       		   
    		   wtihholdpromo_val_upto=request.getParameter("wtihholdpromo_val_upto"); 
    		   if(wtihholdpromo_val_upto.length()!=0)
 		          {
        			   Columns+= " ,PROMOTION_STOP_UPTO ";
        			   Values+= ", to_date('"+wtihholdpromo_val_upto+"','dd/mm/yyyy') " ;
        	      }  
    			   
    		   
    		   String reductionrank_rank_val=request.getParameter("reductionrank_rank_val");
         System.out.println("reductionrank_rank_val"+reductionrank_rank_val); 
    		   if(reductionrank_rank_val.length()!=0)
    		   {
    			      Columns+= " ,IS_REDUCTION_IN_RANK ";
    			       Values+= ",'"+reductionrank_rank_val+"'" ;
    		   }       
    			   
    		   reductionrank_rank_vl=request.getParameter("reductionrank_rank_vl");
     System.out.println("reductionrank_rank_vl"+reductionrank_rank_vl); 		   
    		    if(reductionrank_rank_vl.length()!=0)
     		    {
     			      Columns+= " ,REDUCED_RANK_DESIG_ID ";
     			       Values+=   " ,"+reductionrank_rank_vl+"" ;
     		    }  
    		    
    		    reductionrank_rank_eff_fr=request.getParameter("reductionrank_rank_eff_fr");
    	System.out.println("reductionrank_rank_eff_fr"+reductionrank_rank_eff_fr); 		    
    		    if(reductionrank_rank_eff_fr.length()!=0)
     		    {
     			      Columns+= " ,REDUCTION_EFFECT_FROM ";
     			       Values+=   "   , to_date('"+reductionrank_rank_eff_fr+"','dd/mm/yyyy') " ;
     		    } 
    		    
    		
    		    
    		    
    		   String lastremark=request.getParameter("lastremark");
    System.out.println("lastremark"+lastremark); 	   
    		   Columns+=",REMARKS " ;
    		   Values+=",'"+lastremark+"' " ;
    		   
    		   //updatedby=request.getParameter("updatedby");
    		   Columns+=",UPDTED_BY_USER_ID"+
    		            " ,UPDATED_DATE " +
    		             " ,PROCESS_FLOW_ID ";
    		   Values+= " ,'"+updatedby+"' " +
    		            "  ,  clock_timestamp() " +
    		            "  ,  'CR' "; 
    		   
    		   
    		   String compuretmnt_val=request.getParameter("compuretmnt_val");
     System.out.println("compuretmnt_val"+compuretmnt_val); 
			     if(compuretmnt_val.length()!=0)
				   {
					      Columns+= " ,IS_COMPLSRY_RETRMNT ";
					       Values+= ",'"+compuretmnt_val+"' " ;
				   } 
			     
			   compuretmnt_val_from=request.getParameter("compuretmnt_val_from");
	System.out.println("compuretmnt_val_from"+compuretmnt_val_from); 
			     if(compuretmnt_val_from.length()!=0)
				   {
					      Columns+= " ,RETIREMNT_EFFECT_FROM ";
					       Values+= ",to_date('"+compuretmnt_val_from+"','dd/mm/yyyy') " ;
				   }       
     
			  
    		    disorremoval_val=request.getParameter("disorremoval_val");
     System.out.println("disorremoval_val"+disorremoval_val); 
    		    if(disorremoval_val.length()!=0)
				   {
					      Columns+= " ,IS_DISSMISS_REMOVAL ";
					       Values+="    ,'"+disorremoval_val+"' " ;
				   } 
    		    
    		    disorremoval_val_eff=request.getParameter("disorremoval_val_eff");
     System.out.println("disorremoval_val_eff"+disorremoval_val_eff); 
    		    if(disorremoval_val_eff.length()!=0)
				   {
					      Columns+= " ,DISMISS_REMVL_EFFECT_FROM ";
					       Values+= " ,to_date('"+disorremoval_val_eff+"','dd/mm/yyyy') " ;
				   } 
    		   
    		   My_sql+=Columns+"  )"+Values+")";


System.out.println("My_sql   "+My_sql);

Statement st = connection.createStatement();
st.execute(My_sql);

    		   xml="";
    		   xml="<response> <flag>success</flag><command>submit_date</command>" ;
    		   xml=xml+"</response>";
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <command>submit_date</command><flag>failure</flag> </response>";
    		   e.printStackTrace();
    	   }

       }
        
        
       else if(strCommand.equalsIgnoreCase("submit_data_update"))
       {
    	  System.out.println("under submit_data_update");
    	   try
    	   {

    
    		   String Columns="";  
    		   
    		   String My_sql1="UPDATE " +
    		   "HRM_DP_PUNISHMENTS_TRN SET " ;
    		   	
    		   String final_order_id=request.getParameter("final_order_id");
    		   String disorremoval_val_eff="",compuretmnt_val_from="",reductionrank_rank_eff_fr="",wtihholdpromo_val_upto="",suspension_val_to_dt="";
    		   String suspension_val_fr_dt="",withholdinginc_val_dt="",finalorderdt="";
    		   String disorremoval_val,issuingauthoname ="",issueauthodesing ="";
    		   String reductionrank_rank_vl ="";
    		   String Recovery_val_amt ="";
    		   int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
    		   int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
    		 
    		             
    		    finalorderdt=request.getParameter("finalorderdt");
    		    issuingauthoname=request.getParameter("issuingauthoname");
    		    issueauthodesing=request.getParameter("issueauthodesing");
    		    
    		    Columns+=" FINAL_ORDER_DATE =to_date('"+finalorderdt+"','dd/mm/yyyy')"+
    		    		" ,FINAL_AUTHORITY_NAME='"+issuingauthoname+"' " +
    		    		" ,FINAL_AUTHORITY_DESIG='"+issueauthodesing+"' " ;
    		   
    		   
    		    String Censure_val=request.getParameter("Censure_val");
    	 System.out.println("Censure_val"+Censure_val);
    		  
    		   if(Censure_val.length()!=0)
    		   {   			  
    			   Columns+=", IS_CENSURE ='"+Censure_val+"' ";
     		     
    		   }
    		   else 
    		   {
    			   Columns+=", IS_CENSURE ='' ";
    		   }   
    			   
    		          		  
    		   String Recovery_val=request.getParameter("Recovery_val");
    System.out.println("Recovery_val"+Recovery_val);
    		   if(Recovery_val.length()!=0)
    		   {
    			  
    			   Columns+= ",IS_FINED ='"+Recovery_val+"'";
    			   
    		   }
    		   else
    		   {
    			   Columns+= ",IS_FINED =''";
    		   }
    		   
    		 Recovery_val_amt=request.getParameter("Recovery_val_amt");
    		  if(Recovery_val_amt.length()!=0)
    		  {
    			  
    			  Columns+= ",FINE_RECOVERY_AMT ='"+Recovery_val_amt+"'";
    		     	  
    		  }
    		  else
    		  {
    			  Columns+= ",FINE_RECOVERY_AMT =''";
    		  }
    		   
    		   String withholdinginc_val=request.getParameter("withholdinginc_val");
        System.out.println("withholdinginc_val "+withholdinginc_val);
        System.out.println("withholdinginc_val length "+withholdinginc_val.length());
    		   if(withholdinginc_val.length()!=0)
   			   {
        			   
    			   Columns+= ",IS_INCREMENT_STOP ='"+withholdinginc_val+"'";
    			  
        	   }
    		   else
    		   {
    		   
    			   Columns+= ",IS_INCREMENT_STOP =''";
    		   }
    		   
    		    withholdinginc_val_dt=request.getParameter("withholdinginc_val_dt");
    		    System.out.println("withholdinginc_val_dt "+withholdinginc_val_dt);
    	        System.out.println("withholdinginc_val_dt length "+withholdinginc_val_dt.length());
    		    if(withholdinginc_val_dt.length()!=0)
      			{
    		    	
    		    	 Columns+= ",INCEREMENT_STOP_UPTO =to_date('"+withholdinginc_val_dt+"','dd/mm/yyyy')";
           			   
           	    }
    		    else
    		    {
    		    	 Columns+= ",INCEREMENT_STOP_UPTO =''";
    		    }
    		    
    		    
     		   String suspension_chk_val=request.getParameter("suspension_chk_val");
        System.out.println("suspension_chk_val"+suspension_chk_val);
    		   if(suspension_chk_val.length()!=0)
    		    {
           			   
    			       Columns+= ",IS_SUSPENDED ='"+suspension_chk_val+"'";
    			      
           	    }
    		   else
    		   {
    			   Columns+= ",IS_SUSPENDED =''";
    		   }
    		   
    		   suspension_val_fr_dt=request.getParameter("suspension_val_fr_dt");
    		   if(suspension_val_fr_dt.length()!=0)
   		        {
          			
    			    Columns+= ",SUSPENDED_FROM =to_date('"+suspension_val_fr_dt+"','dd/mm/yyyy')";
    			            
          	    }
    		   else
    		   {
    			   Columns+= ",SUSPENDED_FROM =''";
		                      
    		   }
    		   
    		   suspension_val_to_dt=request.getParameter("suspension_val_to_dt");
    		   if(suspension_val_to_dt.length()!=0)
  		        {
    			   
    			       Columns+= " ,SUSPENDED_UPTO=to_date('"+suspension_val_to_dt+"','dd/mm/yyyy') ";
    			       
         	    }
    		   else
    		    {
    			       Columns+= " ,SUSPENDED_UPTO='' ";
    		    }
    		   
    		   
    		   String wtihholdpromo_val=request.getParameter("wtihholdpromo_val");
         System.out.println("wtihholdpromo_val"+wtihholdpromo_val); 
    			   if(wtihholdpromo_val.length()!=0)
      		        {
    				   
    				       Columns+= ",IS_PROMOTION_STOP ='"+wtihholdpromo_val+"'";
             			   
             	    }
    			   else
    			   {
    				   Columns+= ",IS_PROMOTION_STOP =''";
    			   }
       		   
    		   wtihholdpromo_val_upto=request.getParameter("wtihholdpromo_val_upto"); 
    		   if(wtihholdpromo_val_upto.length()!=0)
 		          {        			     			    
    			       Columns+= " ,PROMOTION_STOP_UPTO=to_date('"+wtihholdpromo_val_upto+"','dd/mm/yyyy') ";    			       
        	      }  
    		      else
    		       {
    			         Columns+= " ,PROMOTION_STOP_UPTO='' "; 
    		        }
    		   
    		   String reductionrank_rank_val=request.getParameter("reductionrank_rank_val");
         System.out.println("reductionrank_rank_val"+reductionrank_rank_val); 
    		   if(reductionrank_rank_val.length()!=0)
    		   {
    			      
    			       Columns+= ",IS_REDUCTION_IN_RANK ='"+reductionrank_rank_val+"'";
    			   
    		   } 
    		   else
    		   {
    			   Columns+= ",IS_REDUCTION_IN_RANK =''";
    		   }
    			   
    		   reductionrank_rank_vl=request.getParameter("reductionrank_rank_vl");
     System.out.println("reductionrank_rank_vl"+reductionrank_rank_vl); 		   
    		    if(reductionrank_rank_vl.length()!=0)
     		    {
     			     
    		    	   Columns+= ",REDUCED_RANK_DESIG_ID ='"+reductionrank_rank_vl+"'";
    		    	   
     		    }  
    		    else
    		    {
    		    	Columns+= ",REDUCED_RANK_DESIG_ID =''";
    		    	
    		    }
    		    
    		    reductionrank_rank_eff_fr=request.getParameter("reductionrank_rank_eff_fr");
    System.out.println("reductionrank_rank_eff_fr"+reductionrank_rank_eff_fr); 		    
    		    if(reductionrank_rank_eff_fr.length()!=0)
     		    {
    		    	
    		    	 Columns+= " ,REDUCTION_EFFECT_FROM=to_date('"+reductionrank_rank_eff_fr+"','dd/mm/yyyy') ";   		    	 		
     		    }  
    		    else
    		    {
    		    	 Columns+= " ,REDUCTION_EFFECT_FROM='' ";
    		    }
    		    
    		   String lastremark=request.getParameter("lastremark");
    System.out.println("lastremark"+lastremark); 
     
                 Columns+= ",REMARKS ='"+lastremark+"'";
            
    		     //updatedby=request.getParameter("updatedby");
    		     
    		      Columns+= ",UPDTED_BY_USER_ID ='"+updatedby+"'" +
    		                ",UPDATED_DATE=clock_timestamp()" +  		              
    		                " ,PROCESS_FLOW_ID='MD' ";
    		
    		   
    		   String compuretmnt_val=request.getParameter("compuretmnt_val");
     System.out.println("compuretmnt_val"+compuretmnt_val); 
			     if(compuretmnt_val.length()!=0)
				   {
			    	 
			    	     Columns+= ",IS_COMPLSRY_RETRMNT ='"+compuretmnt_val+"'";
					     
				   } 
			     else
			     {
			    	 Columns+= ",IS_COMPLSRY_RETRMNT =''";			    	 
			     }
			     
			   compuretmnt_val_from=request.getParameter("compuretmnt_val_from");
	System.out.println("compuretmnt_val_from"+compuretmnt_val_from); 
			     if(compuretmnt_val_from.length()!=0)
				   {
					    
			    	 Columns+= " ,RETIREMNT_EFFECT_FROM=to_date('"+compuretmnt_val_from+"','dd/mm/yyyy') ";
			    	     
			    	      
				   }  
			     else
			     {
			    	 Columns+= " ,RETIREMNT_EFFECT_FROM='' ";
			     }
     
			  
    		    disorremoval_val=request.getParameter("disorremoval_val");
     System.out.println("disorremoval_val"+disorremoval_val); 
    		    if(disorremoval_val.length()!=0)
				   {
    		    	
    		    	    Columns+= ",IS_DISSMISS_REMOVAL ='"+disorremoval_val+"'";
					    
				   } 
    		    else
    		    {
    		    	Columns+= ",IS_DISSMISS_REMOVAL =''";
    		    }
    		    
    		    disorremoval_val_eff=request.getParameter("disorremoval_val_eff");
     System.out.println("disorremoval_val_eff"+disorremoval_val_eff); 
    		    if(disorremoval_val_eff.length()!=0)
				   {
					      Columns+= " ,DISMISS_REMVL_EFFECT_FROM=to_date('"+disorremoval_val_eff+"','dd/mm/yyyy') ";
					      
				   } 
    		    else
    		    {
    		    	 Columns+= " ,DISMISS_REMVL_EFFECT_FROM='' ";
    		    }
    		   
    		   My_sql1+=Columns+ "where EMPLOYEE_ID="+txtEmployeeid+" and FINAL_ORDER_ID="+final_order_id+" and CHARGE_MEMO_ID='"+chargememoid+"' " ;
     	
    		

            System.out.println("My_sql1   "+My_sql1);

              Statement st = connection.createStatement();
              st.execute(My_sql1);

    		   xml="";
    		   xml="<response> <flag>success</flag><command>submit_data_update</command>" ;
    		   xml=xml+"</response>";
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <command>submit_data_update</command><flag>failure</flag> </response>";
    		   e.printStackTrace();
    	   }

       }
        
        
        
       else if(strCommand.equalsIgnoreCase("submit_data_validate"))
       {
    	  System.out.println("under submit_data_update");
    	   try
    	   {

    
    		   String Columns="";  
    		   
    		   String My_sql1="UPDATE " +
    		   "HRM_DP_PUNISHMENTS_TRN SET " ;
    		   	
    		   String final_order_id=request.getParameter("final_order_id");
    		   String disorremoval_val_eff="",compuretmnt_val_from="",reductionrank_rank_eff_fr="",wtihholdpromo_val_upto="",suspension_val_to_dt="";
    		   String suspension_val_fr_dt="",withholdinginc_val_dt="",finalorderdt="";
    		   String disorremoval_val,issuingauthoname ="",issueauthodesing ="";
    		   String reductionrank_rank_vl ="";
    		   String Recovery_val_amt ="";
    		   int txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
    		   int chargememoid=Integer.parseInt(request.getParameter("chargememoid"));
    		 
    		             
    		    finalorderdt=request.getParameter("finalorderdt");
    		    issuingauthoname=request.getParameter("issuingauthoname");
    		    issueauthodesing=request.getParameter("issueauthodesing");
    		    
    		    Columns+=" FINAL_ORDER_DATE =to_date('"+finalorderdt+"','dd/mm/yyyy')"+
    		    		" ,FINAL_AUTHORITY_NAME='"+issuingauthoname+"' " +
    		    		" ,FINAL_AUTHORITY_DESIG='"+issueauthodesing+"' " ;
    		   
    		   
    		    String Censure_val=request.getParameter("Censure_val");
    	 System.out.println("Censure_val"+Censure_val);
    		  
    		   if(Censure_val.length()!=0)
    		   {   			  
    			   Columns+=", IS_CENSURE ='"+Censure_val+"' ";
     		     
    		   }
    		   else 
    		   {
    			   Columns+=", IS_CENSURE ='' ";
    		   }   
    			   
    		          		  
    		   String Recovery_val=request.getParameter("Recovery_val");
    System.out.println("Recovery_val"+Recovery_val);
    		   if(Recovery_val.length()!=0)
    		   {
    			  
    			   Columns+= ",IS_FINED ='"+Recovery_val+"'";
    			   
    		   }
    		   else
    		   {
    			   Columns+= ",IS_FINED =''";
    		   }
    		   
    		 Recovery_val_amt=request.getParameter("Recovery_val_amt");
    		  if(Recovery_val_amt.length()!=0)
    		  {
    			  
    			  Columns+= ",FINE_RECOVERY_AMT ='"+Recovery_val_amt+"'";
    		     	  
    		  }
    		  else
    		  {
    			  Columns+= ",FINE_RECOVERY_AMT =''";
    		  }
    		   
    		   String withholdinginc_val=request.getParameter("withholdinginc_val");
        System.out.println("withholdinginc_val "+withholdinginc_val);
        System.out.println("withholdinginc_val length "+withholdinginc_val.length());
    		   if(withholdinginc_val.length()!=0)
   			   {
        			   
    			   Columns+= ",IS_INCREMENT_STOP ='"+withholdinginc_val+"'";
    			  
        	   }
    		   else
    		   {
    		   
    			   Columns+= ",IS_INCREMENT_STOP =''";
    		   }
    		   
    		    withholdinginc_val_dt=request.getParameter("withholdinginc_val_dt");
    		    System.out.println("withholdinginc_val_dt "+withholdinginc_val_dt);
    	        System.out.println("withholdinginc_val_dt length "+withholdinginc_val_dt.length());
    		    if(withholdinginc_val_dt.length()!=0)
      			{
    		    	
    		    	 Columns+= ",INCEREMENT_STOP_UPTO =to_date('"+withholdinginc_val_dt+"','dd/mm/yyyy')";
           			   
           	    }
    		    else
    		    {
    		    	 Columns+= ",INCEREMENT_STOP_UPTO =''";
    		    }
    		    
    		    
     		   String suspension_chk_val=request.getParameter("suspension_chk_val");
        System.out.println("suspension_chk_val"+suspension_chk_val);
    		   if(suspension_chk_val.length()!=0)
    		    {
           			   
    			       Columns+= ",IS_SUSPENDED ='"+suspension_chk_val+"'";
    			      
           	    }
    		   else
    		   {
    			   Columns+= ",IS_SUSPENDED =''";
    		   }
    		   
    		   suspension_val_fr_dt=request.getParameter("suspension_val_fr_dt");
    		   if(suspension_val_fr_dt.length()!=0)
   		        {
          			
    			    Columns+= ",SUSPENDED_FROM =to_date('"+suspension_val_fr_dt+"','dd/mm/yyyy')";
    			            
          	    }
    		   else
    		   {
    			   Columns+= ",SUSPENDED_FROM =''";
		                      
    		   }
    		   
    		   suspension_val_to_dt=request.getParameter("suspension_val_to_dt");
    		   if(suspension_val_to_dt.length()!=0)
  		        {
    			   
    			       Columns+= " ,SUSPENDED_UPTO=to_date('"+suspension_val_to_dt+"','dd/mm/yyyy') ";
    			       
         	    }
    		   else
    		    {
    			       Columns+= " ,SUSPENDED_UPTO='' ";
    		    }
    		   
    		   
    		   String wtihholdpromo_val=request.getParameter("wtihholdpromo_val");
         System.out.println("wtihholdpromo_val"+wtihholdpromo_val); 
    			   if(wtihholdpromo_val.length()!=0)
      		        {
    				   
    				       Columns+= ",IS_PROMOTION_STOP ='"+wtihholdpromo_val+"'";
             			   
             	    }
    			   else
    			   {
    				   Columns+= ",IS_PROMOTION_STOP =''";
    			   }
       		   
    		   wtihholdpromo_val_upto=request.getParameter("wtihholdpromo_val_upto"); 
    		   if(wtihholdpromo_val_upto.length()!=0)
 		          {        			     			    
    			       Columns+= " ,PROMOTION_STOP_UPTO=to_date('"+wtihholdpromo_val_upto+"','dd/mm/yyyy') ";    			       
        	      }  
    		      else
    		       {
    			         Columns+= " ,PROMOTION_STOP_UPTO='' "; 
    		        }
    		   
    		   String reductionrank_rank_val=request.getParameter("reductionrank_rank_val");
         System.out.println("reductionrank_rank_val"+reductionrank_rank_val); 
    		   if(reductionrank_rank_val.length()!=0)
    		   {
    			      
    			       Columns+= ",IS_REDUCTION_IN_RANK ='"+reductionrank_rank_val+"'";
    			   
    		   } 
    		   else
    		   {
    			   Columns+= ",IS_REDUCTION_IN_RANK =''";
    		   }
    			   
    		   reductionrank_rank_vl=request.getParameter("reductionrank_rank_vl");
     System.out.println("reductionrank_rank_vl"+reductionrank_rank_vl); 		   
    		    if(reductionrank_rank_vl.length()!=0)
     		    {
     			     
    		    	   Columns+= ",REDUCED_RANK_DESIG_ID ='"+reductionrank_rank_vl+"'";
    		    	   
     		    }  
    		    else
    		    {
    		    	Columns+= ",REDUCED_RANK_DESIG_ID =''";
    		    	
    		    }
    		    
    		    reductionrank_rank_eff_fr=request.getParameter("reductionrank_rank_eff_fr");
    System.out.println("reductionrank_rank_eff_fr"+reductionrank_rank_eff_fr); 		    
    		    if(reductionrank_rank_eff_fr.length()!=0)
     		    {
    		    	
    		    	 Columns+= " ,REDUCTION_EFFECT_FROM=to_date('"+reductionrank_rank_eff_fr+"','dd/mm/yyyy') ";   		    	 		
     		    }  
    		    else
    		    {
    		    	 Columns+= " ,REDUCTION_EFFECT_FROM='' ";
    		    }
    		    
    		   String lastremark=request.getParameter("lastremark");
    System.out.println("lastremark"+lastremark); 
     
                 Columns+= ",REMARKS ='"+lastremark+"'";
            
    		     //updatedby=request.getParameter("updatedby");
    		     
    		      Columns+= ",UPDTED_BY_USER_ID ='"+updatedby+"'" +
    		                ",UPDATED_DATE=clock_timestamp()" +  		              
    		                " ,PROCESS_FLOW_ID='FR' ";
    		
    		   
    		   String compuretmnt_val=request.getParameter("compuretmnt_val");
     System.out.println("compuretmnt_val"+compuretmnt_val); 
			     if(compuretmnt_val.length()!=0)
				   {
			    	 
			    	     Columns+= ",IS_COMPLSRY_RETRMNT ='"+compuretmnt_val+"'";
					     
				   } 
			     else
			     {
			    	 Columns+= ",IS_COMPLSRY_RETRMNT =''";			    	 
			     }
			     
			   compuretmnt_val_from=request.getParameter("compuretmnt_val_from");
	System.out.println("compuretmnt_val_from"+compuretmnt_val_from); 
			     if(compuretmnt_val_from.length()!=0)
				   {
					    
			    	 Columns+= " ,RETIREMNT_EFFECT_FROM=to_date('"+compuretmnt_val_from+"','dd/mm/yyyy') ";
			    	     
			    	      
				   }  
			     else
			     {
			    	 Columns+= " ,RETIREMNT_EFFECT_FROM='' ";
			     }
     
			  
    		    disorremoval_val=request.getParameter("disorremoval_val");
     System.out.println("disorremoval_val"+disorremoval_val); 
    		    if(disorremoval_val.length()!=0)
				   {
    		    	
    		    	    Columns+= ",IS_DISSMISS_REMOVAL ='"+disorremoval_val+"'";
					    
				   } 
    		    else
    		    {
    		    	Columns+= ",IS_DISSMISS_REMOVAL =''";
    		    }
    		    
    		    disorremoval_val_eff=request.getParameter("disorremoval_val_eff");
     System.out.println("disorremoval_val_eff"+disorremoval_val_eff); 
    		    if(disorremoval_val_eff.length()!=0)
				   {
					      Columns+= " ,DISMISS_REMVL_EFFECT_FROM=to_date('"+disorremoval_val_eff+"','dd/mm/yyyy') ";
					      
				   } 
    		    else
    		    {
    		    	 Columns+= " ,DISMISS_REMVL_EFFECT_FROM='' ";
    		    }
    		   
    		   My_sql1+=Columns+ "where EMPLOYEE_ID="+txtEmployeeid+" and FINAL_ORDER_ID="+final_order_id+" and CHARGE_MEMO_ID='"+chargememoid+"' " ;
     	
    		

            System.out.println("My_sql1   "+My_sql1);

              Statement st = connection.createStatement();
              st.execute(My_sql1);

    		   xml="";
    		   xml="<response> <flag>success</flag><command>submit_data_validate</command>" ;
    		   xml=xml+"</response>";
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <command>submit_data_validate</command><flag>failure</flag> </response>";
    		   e.printStackTrace();
    	   }

       }
      
      
   
        else if (strCommand.equalsIgnoreCase("memoid")) 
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
        
        
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
}