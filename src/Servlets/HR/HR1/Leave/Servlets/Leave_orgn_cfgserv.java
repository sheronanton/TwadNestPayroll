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

public class Leave_orgn_cfgserv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException 
    {
	    super.init(config);
	    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	System.out.println("java");
    	 Connection connection=null;
         Statement statement=null;         
         ResultSet results3=null;
         ResultSet rs1=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",year,dateofRequest,sql; 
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
    		  /*Connection con=null;
    		   LoadDriver ld;
    		   ld = new LoadDriver();
    		   con=ld.getConnection();*/
    		
    		
    		
    		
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
        String txtOffId="",office_name="",doimpl="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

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
	//System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	//System.out.println("inside Add");
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		doimpl=request.getParameter("doimpl");
        	        		 
        	sql="insert into HRM_LEAVE_ORGN_CFG (OFFICE_ID,DATE_OF_IMPLEMENT,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)" +
        			"values(?,to_date(?,'dd-MM-yyyy'),?,clock_timestamp(),?)";
      //System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, txtOffId);
		st.setString(2, doimpl);
		st.setString(3, updatedby);	
		st.setString(4, "CR");
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }

  
    if(strCommand.equalsIgnoreCase("Get"))
    {
    	try
    	{
    		
    		//System.out.println("enter 98get");
    		
    		int j=0; 
    		Statement st = connection.createStatement();    
    		PreparedStatement st1 = null;
    		sql=  "SELECT a.OFFICE_ID, " +
    		"  office_name, " +
    		"  DATE_OF_IMPLEMENT, " +
    		"  PROCESS_FLOW_ID " +
    		"FROM " +
    		"  (SELECT OFFICE_ID, " +
    		"    TO_CHAR(DATE_OF_IMPLEMENT,'dd/mm/yyyy') AS DATE_OF_IMPLEMENT, " +
    		"    PROCESS_FLOW_ID " +
    		"  FROM HRM_LEAVE_ORGN_CFG " +
    		"  ) a " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT office_id AS office_id,office_name FROM com_mst_offices " +
    		"  )b " +
    		"ON a.office_id=b.office_id";
    		//System.out.println(sql);
    		ResultSet result = st.executeQuery(sql);
    		xml+="<response>";
    		while (result.next()) 
    		{

    			count++;

    			xml+=
    				"<OFFICE_ID>"+result.getString("OFFICE_ID")+"</OFFICE_ID>"
    				+"<OFFICE_NAME>"+result.getString("OFFICE_NAME")+"</OFFICE_NAME>"
    				+"<DATE_OF_IMPLEMENT>"+result.getString("DATE_OF_IMPLEMENT")+"</DATE_OF_IMPLEMENT>"
    				+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
    		}
    		//System.out.println("j value"+j +sql);

    		if (count == 0) 
    		{

    			xml+="<status>Nodata</status>";
    		}
    		else
    		{
    			xml+="<status>success</status>";
    		}
    		xml+="</response>";
    	}
	catch (Exception e) 
	{
		e.printStackTrace();
	}

}
    
       
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		doimpl=request.getParameter("doimpl");
            	
        sql="update HRM_LEAVE_ORGN_CFG set DATE_OF_IMPLEMENT=To_date(?,'dd/mm/yyyy'),UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where OFFICE_ID=?";
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, doimpl);
		st.setString(2, updatedby);
		st.setString(3, txtOffId);	
		
		st.executeQuery();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");           
        	sql="delete from HRM_LEAVE_ORGN_CFG where OFFICE_ID='"+txtOffId+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		doimpl=request.getParameter("doimpl");
            	
        sql="update HRM_LEAVE_ORGN_CFG set DATE_OF_IMPLEMENT=To_date(?,'dd/mm/yyyy'),UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where OFFICE_ID=?";
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
        st.setString(1, doimpl);
		st.setString(2, updatedby);
		st.setString(3, txtOffId);	
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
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
   		  {
 			 
   			  		xml+="<office_name>"+result1.getString("office_name")+"</office_name>" ;	
   		  }
 		 
 		 xml=xml+"</response>";
   		  
     	  }
     	  catch(Exception e)
     	  {
     		  
     	  }
     	  
     	  
        }
    
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        
         sql="select * from HRM_LEAVE_ORGN_CFG where OFFICE_ID='"+txtOffId+"'" ;
   // System.out.println(sql);
        ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		 xml="<response><status>success</status><value>existing</value></response>";
		}
		else{
			xml="<response><status>success</status><value>Notexisting</value></response>";
		}
        	}
        	catch (Exception e)
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
     if(strCommand.equalsIgnoreCase("edit"))
     {
    	 
    	 
        	try
        	{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", ""); 
        		     		
        		
      sql="select * from HRM_LEAVE_ORGN_CFG where OFFICE_ID='"+txtOffId+"'";
   
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			
			java.sql.Date DateOfFormation1 = result.getDate("DATE_OF_IMPLEMENT");
			java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
			doimpl = sdf1.format(DateOfFormation1);
			
			
			   xml="<response><status>success</status><value>no</value>" +
			   		"<txtOffId>"+result.getString("OFFICE_ID")+"</txtOffId>" +
			 		"<doimpl>"+doimpl+"</doimpl>" +	
			 		"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow></response>";
		}
		
         }
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
  
     
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         try {
             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
             String ConnectionString="";
             String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
             String strdsn=rs.getString("Config.DSN");
             String strhostname=rs.getString("Config.HOST_NAME");
             String strportno=rs.getString("Config.PORT_NUMBER");
             String strsid=rs.getString("Config.SID");
             String strdbusername=rs.getString("Config.USER_NAME");
             String strdbpassword=rs.getString("Config.PASSWORD");
//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
         }
         catch(Exception e) {
             System.out.println("Exception in connection..."+e);
         }   
                  try
                 {
                     HttpSession session=request.getSession(false);
                     if(session==null)
                     {
                      //   System.out.println(request.getContextPath()+"/index.jsp");
                         response.sendRedirect(request.getContextPath()+"/index.jsp");
                     }
                   //  System.out.println(session);
                 }catch(Exception e)
                 {
                 System.out.println("Redirect Error :"+e);
                 }                
                 String output="";                
                 try {
                     output=request.getParameter("output");
                 }                
                 catch(Exception e) {
                     System.out.println("Exception in assigning..."+e);
                 }
                 try{
             		Map parameters = new HashMap();
             		String s = "",MyQry="";
             		MyQry="SELECT a.OFFICE_ID, " +
								"  office_name, " +
								"  DATE_OF_IMPLEMENT, " +
								"  PROCESS_FLOW_ID " +
								"FROM " +
								"  (SELECT OFFICE_ID, " +
								"    TO_CHAR(DATE_OF_IMPLEMENT,'dd/mm/yyyy') AS DATE_OF_IMPLEMENT, " +
								"    PROCESS_FLOW_ID " +
								"  FROM HRM_LEAVE_ORGN_CFG " +
								"  ) a " +
								"LEFT OUTER JOIN " +
								"  (SELECT office_id AS office_id,office_name FROM com_mst_offices " +
								"  )b " +
								"ON a.office_id=b.office_id" ;
             		
             		s=request.getRealPath("/WEB-INF/ReportSrc/officewisecutoffdate.jrxml");
             		output=request.getParameter("output");
             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
                System.out.println(MyQry);
             	JRDesignQuery query=new JRDesignQuery();
             	query.setText(MyQry);
             	jasperDesign.setQuery(query);
             	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
             	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
                ByteArrayOutputStream bout=new ByteArrayOutputStream();
             	if(output.equalsIgnoreCase("pdf"))
             	{
             	OutputStream os=response.getOutputStream();
             	response.setContentType("application/pdf");
             	response.setHeader ("Content-Disposition", "attachment;filename=\"officewisecutoffdate.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"officewisecutoffdate.xls\"");
             		OutputStream os=response.getOutputStream();
             			JRXlsExporter exporterXLS = new JRXlsExporter(); 
             			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
             			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
             			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
             			exporterXLS.exportReport();
             		    byte[] buf=bout.toByteArray();
             		    os.write(buf);
             			os.close();
             		}
             	else if(output.equalsIgnoreCase("html"))
             	{
             		/*response.setContentType("text/html");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.html\"");
                     JRHtmlExporter exporter = new JRHtmlExporter();
                     
                     exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                     exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
                     exporter.exportReport();
             		    byte[] buf=bout.toByteArray();
             		    os.write(buf);
                   //  byte[] buf=bout.getBytes();
             	//	os.write(buf);
             		//os.write(JasperManager.p(jasperPrint)); */
             		 response.setContentType("text/html");
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"officewisecutoffdate.html\"");
             		 PrintWriter out = response.getWriter();
             		 JRHtmlExporter exporter = new JRHtmlExporter();
             		 // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
             		 //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
             		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
             		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
             		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
             		 exporter.exportReport();
             		  out.flush();
             		 out.close();
             		}
             	}
             	catch(Exception e)
             	{
             		e.printStackTrace();
             	}
    }
}  
