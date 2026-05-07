package Servlets.HR.HR1.Payroll.Servlets;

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

public class Pay_InstitutionMaster extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection=null;
    private Statement statement=null;    
   
    private ResultSet results3=null;
    private PreparedStatement ps=null;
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
                     parameters.put("title", "Institution Master");
                     String s = "",MyQry="";
                     MyQry="select INSTN_ID,INSTN_NAME,categoryName from( select INSTN_ID,INSTN_NAME,INSTN_CATEGORY from HRM_PAY_INSTN_MST ) a" +
                     		" left outer join (select INSTN_CATEGORY as categoryName,INSTN_CATEGORY_CODE from HRM_PAY_INSTN_CATEG_MST ) b " +
                     		" on a.INSTN_CATEGORY=b.INSTN_CATEGORY_CODE";
                      s=	request.getRealPath("/Reports/Pay_institutionMaster.jrxml");
                     output=request.getParameter("output");
                 JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
                System.out.println(MyQry);
                 JRDesignQuery query=new JRDesignQuery();
                 query.setText(MyQry);
                 jasperDesign.setQuery(query);
                 JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
                 JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, connection);
                ByteArrayOutputStream bout=new ByteArrayOutputStream();
                 if(output.equalsIgnoreCase("pdf"))
                 {
                 OutputStream os=response.getOutputStream();
                 response.setContentType("application/pdf");
                 response.setHeader ("Content-Disposition", "attachment;filename=\"Pay_institutionMaster.pdf\"");
                 os.write(JasperManager.printReportToPdf(jasperPrint));
                 os.close();
                 }
                 else if(output.equalsIgnoreCase("excel"))
                 {
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Pay_institutionMaster.xls\"");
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
                 //    os.write(buf);
                     //os.write(JasperManager.p(jasperPrint)); */
                      response.setContentType("text/html");
                      response.setHeader ("Content-Disposition", "attachment;filename=\"Pay_institutionMaster.html\"");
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

    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
        
        
        /**
         * Variables Declaration 
         */
        String strCommand = "",instituteName,sql,instituteId,categoryName; 
        String xml="";
        int count=0;
      
        
        /**
         * Set Content Type
         */
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();    
        response.setHeader("Cache-Control","no-cache");
        
        
        /**
         * Session Checking 
         */
        HttpSession session=request.getSession(false);
        try
        {            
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
        try{
        	LoadDriver driver=new LoadDriver();
        	connection=driver.getConnection();
                    
        }
        catch(Exception e){
        	System.out.println("Exception in opening connection :"+e); 
        }
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        
        
        /**
         * Command Parameter 
         */
        try
        {
          strCommand = request.getParameter("command");      
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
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
		System.out.println("Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{
        		boolean idcheck=true;
        		instituteId = request.getParameter("instituteId")!=null?request.getParameter("instituteId"):"";   
            	instituteName=request.getParameter("instituteName")!=null?request.getParameter("instituteName"):"";   
            	categoryName=request.getParameter("categoryName")!=null?request.getParameter("categoryName"):"";   
            	sql="select INSTN_ID from HRM_PAY_INSTN_MST where INSTN_ID=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, instituteId);
        	ResultSet rs=st.executeQuery();
        	if (rs.next()) {
        		idcheck=false;
			}
            if(idcheck)	{
            	
        	sql="insert into HRM_PAY_INSTN_MST (INSTN_ID,INSTN_NAME,INSTN_CATEGORY,UPDATED_BY_USER_ID,UPDATED_DATE)" +
        			"values(?,?,?,?,?)";
        System.out.println("dd"+sql);
		 st = connection.prepareStatement(sql);
		st.setString(1, instituteId);
		st.setString(2, instituteName);
		st.setString(3, categoryName);
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);
		st.executeQuery();
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 xml=xml+"<record>";
			xml=xml+"<instituteId>" +instituteId+ "</instituteId>";
			xml=xml+"<instituteName>" +instituteName+ "</instituteName>";
			xml=xml+"<categoryName>" +categoryName+ "</categoryName>";
			xml=xml+"</record>";
			xml=xml+"</response>";
		
		 st.close();
            }
            else
            {
            	xml=xml+"<response><command>Add</command>";
            	 xml=xml+"<flag>Alreadyadded</flag></response>";
            }
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		
        		categoryName=request.getParameter("categoryName")!=null?request.getParameter("categoryName"):"";   
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        	Statement st = connection.createStatement();
        /*sql="SELECT INSTN_ID, " +
        "  INSTN_NAME, " +
        "  categoryName, " +
        "  PROCESS_FLOW_STATUS_ID " +
        "FROM " +
        "  (SELECT INSTN_ID, " +
        "    INSTN_NAME, " +
        "    INSTN_CATEGORY, " +
        "    PROCESS_FLOW_STATUS_ID " +
        "  FROM HRM_PAY_INSTN_MST " +
        "  ) a " +
        "LEFT OUTER JOIN " +
        "  (SELECT INSTN_CATEGORY AS categoryName, " +
        "    INSTN_CATEGORY_CODE " +
        "  FROM HRM_PAY_INSTN_CATEG_MST " +
        "  ) b " +
        "ON  b.INSTN_CATEGORY_CODE='"+categoryName+"'";*/
        	
            
        	sql="SELECT " +
        	"  INSTN_ID, " +
        	"  INSTN_NAME, " +
        	"  bb.INSTN_CATEGORY, " +
        	"  INSTN_CATEGORY_CODE , "+
        	"  PROCESS_FLOW_STATUS_ID "+
        	"FROM " +
        	"  ( " +
        	"    SELECT " +
        	"      INSTN_ID, " +
        	"      INSTN_NAME, " +
        	"      INSTN_CATEGORY, " +
        	"      PROCESS_FLOW_STATUS_ID " +
        	"    FROM " +
        	"      HRM_PAY_INSTN_MST " +
        	"  ) " +
        	"  aa " +
        	"LEFT OUTER JOIN " +
        	"  ( " +
        	"    SELECT " +
        	"      INSTN_CATEGORY_CODE, " +
        	"      INSTN_CATEGORY" +
        	"    FROM " +
        	"      HRM_PAY_INSTN_CATEG_MST " +
        	"  ) " +
        	"  bb " +
        	"ON " +
        	"  aa.INSTN_CATEGORY=bb.INSTN_CATEGORY_CODE " +
        	"WHERE " +
        	"  INSTN_CATEGORY_CODE='"+categoryName+"'";
    
        	//System.out.println(sql);

		ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
	
		 xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		while (result.next()) 
		{
			
			xml=xml+"<record>";
			xml=xml+"<instituteId>"+result.getString("INSTN_ID")+"</instituteId>";
			xml=xml+"<instituteName>"+result.getString("INSTN_NAME")+"</instituteName>";
			//xml=xml+"<INSTN_CATEGORY>"+result.getString("INSTN_CATEGORY")+"</INSTN_CATEGORY>";
			//xml=xml+"<INSTN_CATEGORY_CODE>"+result.getString("INSTN_CATEGORY_CODE")+"</INSTN_CATEGORY_CODE>";	
			
			xml=xml+"<categoryName>"+result.getString("INSTN_CATEGORY")+"</categoryName>";
			//xml=xml+"<categoryName>"+result.getString("INSTN_CATEGORY_CODE")+"</categoryName>";
			xml=xml+"<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_STATUS_ID")+"</PROCESS_FLOW_STATUS_ID>";
			xml=xml+"</record>";
		}
	  System.out.println(sql);
		xml=xml+"</response>";
		System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}

        }
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		  dateFormat= new SimpleDateFormat("dd-MMM-yyyy");
        			instituteId = request.getParameter("instituteId")!=null?request.getParameter("instituteId"):"";   
        	instituteName=request.getParameter("instituteName")!=null?request.getParameter("instituteName"):"";
        	categoryName=request.getParameter("categoryName")!=null?request.getParameter("categoryName"):"";   
        	sql="update HRM_PAY_INSTN_MST set INSTN_NAME=?,INSTN_CATEGORY=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? where INSTN_ID=? " ;
        System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
		st.setString(1, instituteName);
		st.setString(2, categoryName);
		st.setString(3, updatedby);
		st.setTimestamp(4, ts);
		st.setString(5, instituteId);
		
		st.executeUpdate();
		xml=xml+"<response><command>Update</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 xml=xml+"<record>";
			xml=xml+"<instituteId>" +instituteId+ "</instituteId>";
			xml=xml+"<instituteName>" +instituteName+ "</instituteName>";
			xml=xml+"<categoryName>" +categoryName+ "</categoryName>";
			xml=xml+"</record>";
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		instituteId = request.getParameter("instituteId")!=null?request.getParameter("instituteId"):"";   
            	instituteName=request.getParameter("instituteName")!=null?request.getParameter("instituteName"):"";
            
        	sql="delete from HRM_PAY_INSTN_MST where INSTN_ID='"+instituteId+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>Delete</command>";
		xml=xml+"<flag>success</flag>";
		 
		xml=xml+"<record>";
		xml=xml+"<instituteId>" +instituteId+ "</instituteId>";
			
			xml=xml+"</record>";
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("Validate"))
        {
        	try{
        		instituteId = request.getParameter("instituteId")!=null?request.getParameter("instituteId"):"";   
            	instituteName=request.getParameter("instituteName")!=null?request.getParameter("instituteName"):"";
            
        	sql="update HRM_PAY_INSTN_MST set PROCESS_FLOW_STATUS_ID='FR' where INSTN_ID='"+instituteId+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>validate</command>";
		xml=xml+"<flag>success</flag>";
		 
		xml=xml+"<record>";
		xml=xml+"<instituteId>" +instituteId+ "</instituteId>";
			
			xml=xml+"</record>";
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
       
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}
