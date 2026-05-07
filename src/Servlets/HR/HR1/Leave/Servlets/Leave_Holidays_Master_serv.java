package Servlets.HR.HR1.Leave.Servlets;


import java.io.ByteArrayOutputStream;
import java.io.File;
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
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

public class Leave_Holidays_Master_serv extends HttpServlet 
{  
	int sno=0;
	   String strCommand,sql;
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	System.out.println("java");
    	 Connection connection=null;
         Statement statement=null;         
         ResultSet result=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
     sno=0;
     strCommand="";
     sql="";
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
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
       
    	try
        {
             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
               String ConnectionString="";
              
               String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
               String strdsn=rs.getString("Config.DSN");
               String strhostname=rs.getString("Config.HOST_NAME");
               String strportno=rs.getString("Config.PORT_NUMBER");
               String strsid=rs.getString("Config.SID");
               String strdbusername=rs.getString("Config.USER_NAME");
               String strdbpassword=rs.getString("Config.PASSWORD");
                 
//               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                Class.forName(strDriver.trim());
                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
        }
    	catch (Exception e) {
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
       
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
	//System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {

        	try{
        	        		//leavetypecode = request.getParameter("leavetypecode")!=null?request.getParameter("leavetypecode").trim():""; 
        	        		//leavetypecode=leavetypecode.replaceAll(" ", "");  
        	        		
        	        		System.out.println("Enter into ADD");
        	        		
        	        		String desc=request.getParameter("description");
        	        		String holiday_date=request.getParameter("holiday_date");
        	        		
        	        		
        	        		String h_type=request.getParameter("holiday_type");
        	        		ps=connection.prepareStatement("select max(HOLIDAY_SLNO)as HLNO from HRM_LEAVE_HOLIDAYS_MST");
        	        		result=ps.executeQuery();
        	        		if(result.next()){
        	        			sno=result.getInt("HLNO");
        	        			System.out.println("HLNO : "+sno);
        	        		}
        	        		
        	        		sno=sno+1;
        	        		System.out.println("HLNO : "+sno);
        	        		java.sql.Date f1 = null;
        					System.out.println("before converting date");
        					String dateString1 = holiday_date;
//        					SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
//        					java.util.Date d1;
//        					d1 = dateFormat1.parse(holiday_date.trim());
//        					dateFormat1.applyPattern("yyyy-MM-dd");
//        					dateString1 = dateFormat1.format(d1);
//        					f1 = java.sql.Date.valueOf(dateString1);
//        					System.out.println(f1);
        	        		ps=connection.prepareStatement("insert into HRM_LEAVE_HOLIDAYS_MST(HOLIDAY_SLNO,HOLIDAY_DATE,HOLIDAY_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,HOLIDAY_TYPE)values(?,to_date(?,'dd/MM/yyyy'),?,?,?,?,?)");
        	        		ps.setInt(1, sno);
        	        		//ps.setDate(2, f1);
        	        		ps.setString(2, dateString1);
        	        		ps.setString(3, desc);        		
        	        		ps.setString(4, updatedby);
        	        		ps.setTimestamp(5, ts);
        	        		ps.setString(6, "CR");
        	        		ps.setString(7, h_type);
        	        		ps.executeUpdate();
        	        		xml="<response><status>success</status><value>added</value></response>";
        	        		
        	        	}
        	        	catch (Exception e) {
        	        		xml="<response><status>failure</status></response>";
        	        		e.printStackTrace();
        				}
        }
    if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
       System.out.println("enter get");
       int j=0; 
       result=null;
       ps=null;
      // sno=Integer.parseInt(request.getParameter("sno"));
       	ps=connection.prepareStatement("select HOLIDAY_SLNO,HOLIDAY_DATE,HOLIDAY_DESC,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,HOLIDAY_TYPE from HRM_LEAVE_HOLIDAYS_MST order by HOLIDAY_DATE ");
        	result=ps.executeQuery();
        	xml="";
		xml+="<response>";
		while (result.next()) {

              System.out.println("welcome");
		
			j++;	
			
		count++;
		
		xml+=
		"<HOLIDAY_SLNO>"+result.getInt("HOLIDAY_SLNO")+"</HOLIDAY_SLNO>"
		
		+"<HOLIDAY_DESC>"+result.getString("HOLIDAY_DESC")+"</HOLIDAY_DESC>"
       +"<UPDATED_DATE>"+result.getString("UPDATED_DATE")+"</UPDATED_DATE>"
		+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
		+"<HOLIDAY_TYPE>"+result.getString("HOLIDAY_TYPE")+"</HOLIDAY_TYPE>";
		java.sql.Date h_date=result.getDate("HOLIDAY_DATE");
		SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
	    
	    System.out.println(dateF.format(h_date));
	    xml=xml+"<HOLIDAY_DATE>"+dateF.format(h_date)+"</HOLIDAY_DATE>";

		}
	System.out.println("j value"+j );

	if (count == 0) {
	
		xml+="<status>Nodate</status>";
	}
	else{
	xml+="<status>sucess</status>";
	}
	xml+="</response>";
    	}
    	catch (Exception e) {
    		e.printStackTrace();
		}

    }
    
     if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		
        		sno=Integer.parseInt(request.getParameter("sno"));
        		String desc=request.getParameter("description");
        		String holiday_date=request.getParameter("holiday_date");        		    		
        		String h_type=request.getParameter("holiday_type");
        		
        		java.sql.Date f1 = null;
				System.out.println("before converting date");
//				String dateString1 = holiday_date;
//				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
//				java.util.Date d1;
//				d1 = dateFormat1.parse(holiday_date.trim());
//				dateFormat1.applyPattern("yyyy-MM-dd");
//				dateString1 = dateFormat1.format(d1);
//				f1 = java.sql.Date.valueOf(dateString1);
//				System.out.println(f1);
        		
        		ps=connection.prepareStatement("update  HRM_LEAVE_HOLIDAYS_MST set HOLIDAY_DATE=to_date(?,'dd/MM/yyyy'),HOLIDAY_DESC=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,HOLIDAY_TYPE=? where HOLIDAY_SLNO=? ");
            	ps.setString(1, holiday_date);
        		ps.setString(2, desc);        		
        		ps.setString(3, updatedby);
        		ps.setTimestamp(4, ts);
        		ps.setString(5, "CR");
        		ps.setString(6, h_type);
        		ps.setInt(7, sno);
        		ps.executeUpdate();        
       
        
      
		
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        	xml=null;
               sno=Integer.parseInt(request.getParameter("sno"));   
               sql=null;
        sql="delete from HRM_LEAVE_HOLIDAYS_MST where HOLIDAY_SLNO="+sno+"" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.executeUpdate(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		sno=Integer.parseInt(request.getParameter("sno"));
        		String desc=request.getParameter("description");
        		String holiday_date=request.getParameter("holiday_date");        		    		
        		String h_type=request.getParameter("holiday_type");
        		java.sql.Date f1 = null;
				System.out.println("before converting date");
//				String dateString1 = holiday_date;
//				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/mm/yyyy");
//				java.util.Date d1;
//				d1 = dateFormat1.parse(holiday_date.trim());
//				dateFormat1.applyPattern("yyyy-MM-dd");
//				dateString1 = dateFormat1.format(d1);
//				f1 = java.sql.Date.valueOf(dateString1);
//				System.out.println(f1);
        		
        		ps=connection.prepareStatement("update  HRM_LEAVE_HOLIDAYS_MST set HOLIDAY_DATE=to_date(?,'dd/MM/yyyy'),HOLIDAY_DESC=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,HOLIDAY_TYPE=? where HOLIDAY_SLNO=? ");
            	ps.setString(1, holiday_date);
        		ps.setString(2, desc);        		
        		ps.setString(3, updatedby);
        		ps.setTimestamp(4, ts);
        		ps.setString(5, "FR");
        		ps.setString(6, h_type);
        		ps.setInt(7, sno);
        		ps.executeUpdate();   

		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
   
    if(strCommand.equalsIgnoreCase("edit"))
        {
        	try{
        		//)!=null?request.getParameter("paycode").trim():""; 
        		//paycode=paycode.replaceAll(" ", "");  
        		
        		sno = Integer.parseInt(request.getParameter("jid"));
        		sql=null;
        	 sql="select * from HRM_LEAVE_HOLIDAYS_MST where HOLIDAY_SLNO="+sno+"";
   System.out.println(sql);
   		result=null;
		ps=connection.prepareStatement("select * from HRM_LEAVE_HOLIDAYS_MST where HOLIDAY_SLNO=?");
		ps.setInt(1, sno);
		result=ps.executeQuery();
		if(result.next())
		{
			 xml="<response><status>success</status><value>no</value><HOLIDAY_SLNO>"+result.getString("HOLIDAY_SLNO")+"</HOLIDAY_SLNO>" +
		"<HOLIDAY_DESC>"+result.getString("HOLIDAY_DESC")+"</HOLIDAY_DESC>"
		       +"<UPDATED_DATE>"+result.getString("UPDATED_DATE")+"</UPDATED_DATE>"
				+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
				+"<HOLIDAY_TYPE>"+result.getString("HOLIDAY_TYPE")+"</HOLIDAY_TYPE>";
			 java.sql.Date h_date=result.getDate("HOLIDAY_DATE");
				SimpleDateFormat dateF = new SimpleDateFormat("dd/MM/yyyy");
			    
			    System.out.println(dateF.format(h_date));
			    xml=xml+"<HOLIDAY_DATE>"+dateF.format(h_date)+"</HOLIDAY_DATE></response>";

		}
		
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
    if(strCommand.equalsIgnoreCase("report")){
        doPost(request,response);
    }
  
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {	System.out.println("java");
	 Connection connection=null;
     Statement statement=null;         
     ResultSet result=null;
     PreparedStatement ps=null;
     response.setContentType("text/xml");
    
 strCommand="";
 sql="";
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
     }
     catch(Exception e)
     {
       e.printStackTrace();
     }
   
	try
    {
         ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
           String ConnectionString="";
          
           String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
           String strdsn=rs.getString("Config.DSN");
           String strhostname=rs.getString("Config.HOST_NAME");
           String strportno=rs.getString("Config.PORT_NUMBER");
           String strsid=rs.getString("Config.SID");
           String strdbusername=rs.getString("Config.USER_NAME");
           String strdbpassword=rs.getString("Config.PASSWORD");
             
//           ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
           ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

            Class.forName(strDriver.trim());
            connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
    }
	catch (Exception e) {
		
	}
	
    int count=0;
   
    String userid=(String)session.getAttribute("UserId");
    System.out.println("session id is:"+userid);

    String updatedby=(String)session.getAttribute("UserId");
    	try{
         	LoadDriver driver=new LoadDriver();
         	connection=driver.getConnection();
                     
         }
         catch(Exception e){
         	System.out.println("Exception in opening connection :"+e); 
         }
         System.out.println("Enter into Post method");
  	 	JasperPrint jasperPrint=null;
  	 	File reportFile=null;
    	try{
    	   
    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Leave_Holiday_Master_report.jasper"));
    	    if (!reportFile.exists())
	 	      {
	 	          System.out.println("does not exsist");
	 	          throw new JRRuntimeException("File J not found. The report design must be compiled first.");
	 	      }
    	      JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
    		  Map map=new HashMap();
  	 	
    	jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
 	      String rtype= request.getParameter("rtype");
 	      System.out.println("report type=" + rtype);
 	       if (rtype.equalsIgnoreCase("HTML"))   
 	       {
 	               response.setContentType("text/html");
 	               response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.html\"");
 	               PrintWriter out = response.getWriter();
 	               JRHtmlExporter exporter = new JRHtmlExporter();
 	               exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
 	               exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
 	               exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
 	               exporter.exportReport();
 	              out.flush();
 	             out.close();
 	       }
 	       else if (rtype.equalsIgnoreCase("PDF"))   
 	       {	System.out.println(rtype);
 	           byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
 	           response.setContentType("application/pdf");
 	           response.setContentLength(buf.length);
 	           response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.pdf\"");
 	           OutputStream out = response.getOutputStream();
 	           out.write(buf, 0, buf.length);
 	           out.close();
 	          
 	       }
 	       else if (rtype.equalsIgnoreCase("EXCEL"))   
 	       {
 	                response.setContentType("application/vnd.ms-excel");
 	                response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_history_details.xls\"");
 	                JRXlsExporter exporterXLS = new JRXlsExporter(); 
 	                exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 
 	                ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
 	                exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
 	                exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
 	                exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE); 
 	                exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
 	                exporterXLS.exportReport(); 
 	                byte []bytes;
 	                bytes = xlsReport.toByteArray();
 	                ServletOutputStream ouputStream = response.getOutputStream();
 	                ouputStream.write(bytes, 0, bytes.length);
 	                ouputStream.flush();
 	                ouputStream.close();
 	                
 	       }
 	     
 	       }
 	    catch (Exception ex) 
 	   {
 	       String connectMsg = 
 	       "Could not create the report " + ex.getMessage() + " " + 
 	       ex.getLocalizedMessage();
 	       System.out.println(connectMsg);
 	  }
    }

}
