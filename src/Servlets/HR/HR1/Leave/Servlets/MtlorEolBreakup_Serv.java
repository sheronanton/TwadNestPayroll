package Servlets.HR.HR1.Leave.Servlets;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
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
public class MtlorEolBreakup_Serv extends HttpServlet 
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
        String payelementid="",saltypecode="",txtSaltypeDesc="",txtRemarks="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        int txtCredithead=0,txtDebithead=0;

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	
   
        
        
        
       if(strCommand.equalsIgnoreCase("loadempid"))
        {
        	
        	//System.out.println("under loadtype");
        	try
        	{
        		
          String typre=request.getParameter("ltype");
          
          System.out.println("LEAVE type is    "+typre);
        //  sql="SELECT EMPLOYEE_ID FROM HRM_LEAVE_CUTOFF_MST  where LEAVE_TYPE_ID='"+typre+"'";    
    
       sql="SELECT EMPLOYEE_ID " +
       "FROM HRM_LEAVE_CUTOFF_MST " +
       "WHERE LEAVE_TYPE_ID  ='"+typre+"' " +
       "AND process_flow_id ='FR' " +
       "AND EMPLOYEE_ID NOT IN " +
       "  (SELECT EMPLOYEE_ID FROM HRM_LEAVE_CUTOFF_TRN WHERE LEAVE_TYPE_ID='"+typre+"' " +
       "  )";
          
          
         System.out.println(sql);
		Statement st = connection.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<EMPLOYEE_ID>"+result1.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;	
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml="<response> <status>failure</status> </response>";
        		e.printStackTrace();
			}
        	
        	System.out.println("my xml is "+xml);
        	
        }else  if(strCommand.equalsIgnoreCase("loadempid_v"))
        {
        	
        	//System.out.println("under loadtype");
        	try
        	{
        		
          String typre=request.getParameter("ltype");
          
          System.out.println("LEAVE type is    "+typre);
        //  sql="SELECT EMPLOYEE_ID FROM HRM_LEAVE_CUTOFF_MST  where LEAVE_TYPE_ID='"+typre+"'";    
    
       sql="SELECT distinct EMPLOYEE_ID " +
       "FROM HRM_LEAVE_CUTOFF_TRN " +
       "WHERE LEAVE_TYPE_ID ='"+typre+"' " +
       "AND process_flow_id<>'FR'"
;
          
          
         System.out.println(sql);
		Statement st = connection.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<EMPLOYEE_ID>"+result1.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>" ;	
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml="<response> <status>failure</status> </response>";
        		e.printStackTrace();
			}
        	
        	System.out.println("my xml is "+xml);
        	
        }
       else if(strCommand.equalsIgnoreCase("getCutoff"))
       {
    	   try
    	   {
    		   
    		   String leavetype=request.getParameter("leavetype_id");
    		   int employeeid=Integer.parseInt(request.getParameter("employee_id"));
    		   sql="SELECT to_char(CUTOFF_DATE,'dd/MM/YYYY')as CUTOFF_DATE,AVAILED_SOFAR FROM HRM_LEAVE_CUTOFF_MST WHERE EMPLOYEE_ID="+employeeid+" AND LEAVE_TYPE_ID='"+leavetype+"'";
    		   Statement st = connection.createStatement();
    			ResultSet result1 = st.executeQuery(sql);
    			xml="";
    			xml="<response> <flag>success</flag><command>cutoffdate</command>" ;
    			int i=0;
    			while(result1.next()) 
    			{
    				
    			
    				
    				xml+="<CUTOFF_DATE>"+result1.getString("CUTOFF_DATE")+"</CUTOFF_DATE>" ;	
    			    xml+="<AVAILED_SOFAR>"+result1.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>";
    				
    				
    			}
    			xml=xml+"</response>";
    			
    		   
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <status>failure</status> </response>";
       		  e.printStackTrace();
    	   }
    	   
       }
       else if(strCommand.equalsIgnoreCase("getCutoff_v"))
       {
    	   try
    	   {
    		   
    		   String leavetype=request.getParameter("leavetype_id");
    		   int employeeid=Integer.parseInt(request.getParameter("employee_id"));
    		  String  sql_s="SELECT aa.CUTOFF_DATE                AS CUTOFF_DATE, " +
    		   "  aa.AVAILED_SOFAR                   AS AVAILED_SOFAR, " +
    		   "  TO_CHAR(bb.FROM_DATE,'dd/mm/yyyy') AS FROM_DATE , " +
    		   "  TO_CHAR(bb.TO_DATE,'dd/mm/yyyy')   AS TO_DATE, " +
    		   "  bb.NO_OF_DAYS                      AS NO_OF_DAYS, " +
    		   "  bb.remarks as remarks" +
    		   " FROM " +
    		   "  (SELECT EMPLOYEE_ID, " +
    		   "    TO_CHAR(CUTOFF_DATE,'dd/MM/YYYY')AS CUTOFF_DATE, " +
    		   "    AVAILED_SOFAR " +
    		   "  FROM HRM_LEAVE_CUTOFF_MST " +
    		   "  WHERE EMPLOYEE_ID= '"+employeeid+"' " +
    		   "  AND LEAVE_TYPE_ID='"+leavetype+"' " +
    		   "  )aa " +
    		   "LEFT OUTER JOIN " +
    		   "  (SELECT LEAVE_TYPE_ID, " +
    		   "    EMPLOYEE_ID, " +
    		   "    FROM_DATE, " +
    		   "    TO_DATE, " +
    		   "    NO_OF_DAYS, " +
    		   "    remarks " +
    		   "  FROM HRM_LEAVE_CUTOFF_TRN " +
    		   "  WHERE process_flow_id<>'FR' " +
    		   "  AND EMPLOYEE_ID       ='"+employeeid+"' " +
    		   "  )bb " +
    		   "ON aa.EMPLOYEE_ID=bb.EMPLOYEE_ID";
System.out.println(sql_s);
    		   Statement st = connection.createStatement();
    			ResultSet result1 = st.executeQuery(sql_s);
    			xml="";
    			xml="<response> <flag>success</flag><command>getCutoff_v</command>" ;
    			int i=0;
    			while(result1.next()) 
    			{
    				
    			
    				
    				xml+="<CUTOFF_DATE>"+result1.getString("CUTOFF_DATE")+"</CUTOFF_DATE>" ;	
    			    xml+="<AVAILED_SOFAR>"+result1.getInt("AVAILED_SOFAR")+"</AVAILED_SOFAR>";
    			    xml+="<FROM_DATE>"+result1.getString("FROM_DATE")+"</FROM_DATE>";
    			    xml+="<TO_DATE>"+result1.getString("TO_DATE")+"</TO_DATE>";
    			    xml+="<NO_OF_DAYS>"+result1.getString("NO_OF_DAYS")+"</NO_OF_DAYS>";
    			    xml+="<remarks>"+result1.getString("remarks")+"</remarks>";
    			 
    				
    				
    			}
    			xml=xml+"</response>";
    			
    		   
    	   }
    	   catch(Exception e)
    	   {
    		   xml="<response> <status>failure</status> </response>";
       		  e.printStackTrace();
    	   }
    	   
       }
       else if(strCommand.equalsIgnoreCase("Addition"))
       {
    	   
    	   System.out.println("Additon command");
    	   String leavetypeid=request.getParameter("leavetype_id");
    	   int emp_id=Integer.parseInt(request.getParameter("employee_id"));
    	   int office_id=Integer.parseInt(request.getParameter("officeid"));
    	   System.out.println("leavetype employee id"+leavetypeid+""+emp_id);
    	   String values=request.getParameter("values");
    	   String[] arr=values.split(",");
    	   
    	   int len=arr.length/8;
    	   System.out.println("array length "+arr.length+""+len);
    	   System.out.println();
    	   for(int i=0;i<arr.length;i++)
    		   System.out.println("Array Value"+arr[i]);
    	   try
    	   {
    	   
    	    String sql1="INSERT INTO HRM_LEAVE_CUTOFF_TRN  (   EMPLOYEE_ID, LEAVE_TYPE_ID, FROM_DATE,TO_DATE,NO_OF_DAYS, REMARKS, SANC_PROC_NO, SANC_PROC_DATE,"
                       +" SANC_OFFICE_ID,      UPDATED_BY_USER_ID,    UPDATED_DATE,    PROCESS_FLOW_ID,    OFFICE_ID )  VALUES"
                       +"(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,to_date(?,'dd/mm/yyyy'),?,?,clock_timestamp(),?,?)";
    	   
    	    PreparedStatement pst=connection.prepareStatement(sql1);
    	   
    	    	
    	    	for(int i=0;i<arr.length ; i=i+8)
    	    	{
    	    		pst.setInt(1, emp_id);
    	    	    pst.setString(2, leavetypeid);
    	    	    pst.setString(3, arr[i]);
    	    	    pst.setString(4, arr[i+2]);
    	    	    pst.setInt(5,Integer.parseInt(arr[i+1]));
    	    	    pst.setString(6, arr[i+3]);
    	    	
   	    	  System.out.println("date"+arr[i+6]);
    	    	    
    	    	    
    	    	    pst.setString(7, arr[i+5]);
    	    	    pst.setString(8, arr[i+6]);
    	    	    pst.setInt(9,Integer.parseInt(arr[i+7]));
    	    	    pst.setString(10, updatedby);
    	    	   // pst.setTimestamp(11, ts);
    	    	    pst.setString(11, "CR");
    	    	    pst.setInt(12, office_id);
    	    	   
    	    	    pst.executeQuery();
    	    	    
    	    	    
    	    	}
    	    	
    	    	 xml=xml+"<response><command>Addition</command>";
    			 xml=xml+"<flag>success</flag>";
    			 xml=xml+"</response>";
    	    	
    	    
    	    
    	   
    	   
    	    
    	   
    	   }
    	   catch(Exception e)
    	   {
    		   System.out.println("Exception "+e);
    		   xml="<response> <status>failure</status> </response>";
    	   }
    	   
       }
       else if(strCommand.equalsIgnoreCase("Addition_v"))
       {
    	   
    	  
    	   String leavetypeid=request.getParameter("leavetype_id");
    	   int emp_id=Integer.parseInt(request.getParameter("employee_id"));
    	  
    	
    	   try
    	   {
    	   
    	    String sql1="UPDATE HRM_LEAVE_CUTOFF_TRN " +
    	    "SET PROCESS_FLOW_ID  = 'FR', " +
    	    "  UPDATED_BY_USER_ID = '"+updatedby+"', " +
    	    "  UPDATED_DATE       = clock_timestamp() " +
    	    "WHERE EMPLOYEE_ID    = '"+emp_id+"' " +
    	    "AND LEAVE_TYPE_ID    = '"+leavetypeid+"'"
;
    	   System.out.println(sql1);
    	    PreparedStatement pst=connection.prepareStatement(sql1);
    	   
    	    	
    	    	
    	    		
    	    	   
    	    	    pst.executeQuery();
    	    	    
    	    	    
    	   
    	    	
    	    	 xml=xml+"<response><command>Addition_v</command>";
    			 xml=xml+"<flag>success</flag>";
    			 xml=xml+"</response>";
    	    	
    	    
    	    
    	   
    	   
    	    
    	   
    	   }
    	   catch(Exception e)
    	   {
    		   System.out.println("Exception "+e);
    		   xml="<response> <status>failure</status> </response>";
    	   }
    	   
       }
       else if(strCommand.equalsIgnoreCase("Office"))
       {
    	  int office_id=Integer.parseInt(request.getParameter("office_id"));
    	  
    	  String sql2="select office_name from com_mst_offices where office_id="+office_id;
    	  try
    	  {
    	  Statement stm = connection.createStatement();
  		
  		  ResultSet result1 = stm.executeQuery(sql2);
  		 xml=xml+"<response><command>Office</command>";
		 xml=xml+"<flag>success</flag>";
		 while(result1.next())
			 xml+="<office_name>"+result1.getString("office_name")+"</office_name>" ;	
		 
		 xml=xml+"</response>";
  		  
    	  }
    	  catch(Exception e)
    	  {
    		  
    	  }
    	  
    	  
       }
   
   
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
}