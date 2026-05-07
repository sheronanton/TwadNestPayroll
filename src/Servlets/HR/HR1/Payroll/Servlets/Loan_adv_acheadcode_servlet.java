package Servlets.HR.HR1.Payroll.Servlets;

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

public class Loan_adv_acheadcode_servlet extends HttpServlet 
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
        String loantype="",effectivefrom="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        int txtCredithead=0,txtDebithead=0;
        int ac_unit=0;
        int txtOffId=0;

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
	//	System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	
        	// System.out.println("Add inside");
        	try
        	{
        		loantype = request.getParameter("loantype");      	
        		effectivefrom=request.getParameter("effectivefrom");
        		ac_unit=Integer.parseInt(request.getParameter("ac_unit"));
        		
        		 System.out.println("Ac unit is "+ac_unit);
        		
        		txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
        		System.out.println(" txtOffId is "+txtOffId);
        		
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		System.out.println("crhead "+txtCredithead);
        		txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		System.out.println("dbhead "+txtDebithead);
        		txtRemarks=request.getParameter("txtRemarks");
        		System.out.println("remarks "+txtRemarks);
        		
            	sql="insert into HRM_LNADV_LOANS_AC_HEAD(LOAN_CODE,CREDIT_AC_HEAD_CODE,DEBIT_AC_HEAD_CODE,EFFECTIVE_FROM,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,OFFICE_ID,ACCOUNTING_UNIT_ID)" +
    			"values(?,?,?,to_date(?,'dd/mm/yyyy'),?,?,clock_timestamp(),?,?,?)";
            	
            //	System.out.println("Query is   "+sql); 	
            	
            	PreparedStatement st = connection.prepareStatement(sql);
            	st = connection.prepareStatement(sql);
            	
        		st.setString(1, loantype);
        		st.setInt(2, txtCredithead);
        		st.setInt(3, txtDebithead);
        		st.setString(4,effectivefrom);
        		st.setString(5,txtRemarks);
        		st.setString(6,updatedby);
        		st.setString(7, "CR");
        		st.setInt(8,txtOffId);
        		st.setInt(9,ac_unit);  
        		results3=st.executeQuery();	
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
     	       // System.out.println("enter get");
				//int j = 0;
				//String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				sql ="SELECT a.LOAN_CODE, " +
				"  LOAN_DESC, " +
				"  CREDIT_AC_HEAD_CODE, " +
				"  DEBIT_AC_HEAD_CODE, " +
				"  to_char(EFFECTIVE_FROM,'dd/mm/yyyy') as EFFECTIVE_FROM, " +
				"  REMARKS, " +
				"  OFFICE_ID, " +
				"  ACCOUNTING_UNIT_ID, " +
				"  credit_des, " +
				"  debit_des, " +
				"  PROCESS_FLOW_ID " +
				"FROM " +
				"  (SELECT LOAN_CODE, " +
				"    CREDIT_AC_HEAD_CODE, " +
				"    DEBIT_AC_HEAD_CODE, " +
				"    REMARKS, " +
				"    EFFECTIVE_FROM, " +
				"    OFFICE_ID, " +
				"    ACCOUNTING_UNIT_ID, " +
				"    PROCESS_FLOW_ID " +
				"  FROM HRM_LNADV_LOANS_AC_HEAD " +
				"  )A " +
				"LEFT OUTER JOIN " +
				"  (SELECT LOAN_CODE, LOAN_DESC FROM HRM_LNADV_LOANS_MST " +
				"  )dd " +
				"ON dd.LOAN_CODE=a.LOAN_CODE " +
				"LEFT OUTER JOIN " +
				"  (SELECT ACCOUNT_HEAD_CODE, " +
				"    ACCOUNT_HEAD_DESC AS credit_des " +
				"  FROM COM_MST_ACCOUNT_HEADS " +
				"  )b " +
				"ON a.credit_ac_head_code=b.ACCOUNT_HEAD_CODE " +
				"LEFT OUTER JOIN " +
				"  (SELECT ACCOUNT_HEAD_CODE, " +
				"    ACCOUNT_HEAD_DESC AS debit_des " +
				"  FROM COM_MST_ACCOUNT_HEADS " +
				"  )c " +
				"ON a.debit_ac_head_code=c.ACCOUNT_HEAD_CODE";
				
				ResultSet result = st.executeQuery(sql);
				xml = "<response>";
				while (result.next())
				{
//System.out.println("test xml");
					xml +=   "<PROCESS_FLOW_ID>"+ result.getString("PROCESS_FLOW_ID")+ "</PROCESS_FLOW_ID>" 
							+ "<LOAN_CODE>"+ result.getString("LOAN_CODE")+ "</LOAN_CODE>" 
							+ "<LOAN_DESC>"+ result.getString("LOAN_DESC")+ "</LOAN_DESC>"
							+ "<credit_headcode>"+ result.getString("CREDIT_AC_HEAD_CODE")+ "</credit_headcode>" 
							+ "<debit_headcode>"+ result.getString("DEBIT_AC_HEAD_CODE")+ "</debit_headcode>" 
							+ "<remarks>"+ result.getString("REMARKS") + "</remarks>"
							+ "<debit_des>"+ result.getString("debit_des") + "</debit_des>"
							+ "<credit_des>"+ result.getString("credit_des") + "</credit_des>"
					        + "<EFFECTIVE_FROM>"+ result.getString("EFFECTIVE_FROM") + "</EFFECTIVE_FROM>";					   

		       	}
	

	
			  xml+="<status>success</status>";
			
		      xml+="</response>";
		 System.out.println(xml);
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}

        }
        
        
        if(strCommand.equalsIgnoreCase("loadachead"))
        {
        	try
        	{
        		System.out.println("enter loadachead");
				int j = 0;
				//String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				int codeis=Integer.parseInt(request.getParameter("accode"));
				sql = "select account_head_desc from COM_MST_ACCOUNT_HEADS where account_head_code='"+codeis+"'";
				ResultSet result = st.executeQuery(sql);
				xml ="";
				if (result.next())
				{

				xml="<response><headcode>"+result.getString("account_head_desc")+"</headcode>";
					      
		       	}
			xml+="<status>success</status>";
			
		xml+="</response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	System.out.println("xml is"+xml);

        }
        
        
   if(strCommand.equalsIgnoreCase("loadachead1"))
        {
        	try
        	{
        		System.out.println("enter loadachead");
				int j = 0;
				//String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				int codeis=Integer.parseInt(request.getParameter("accode1"));
				sql = "select account_head_desc from COM_MST_ACCOUNT_HEADS where account_head_code='"+codeis+"'";
				ResultSet result = st.executeQuery(sql);
				xml ="";
				if (result.next())
				{

				xml="<response><headcode>"+result.getString("account_head_desc")+"</headcode>";
					      
		       	}
			xml+="<status>sucess</status>";
			
		xml+="</response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	System.out.println("xml is"+xml);

        }
        
        
        
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try
        	{
          		 
        		loantype = request.getParameter("loantype");      	
        		effectivefrom=request.getParameter("effectivefrom");
        		ac_unit=Integer.parseInt(request.getParameter("ac_unit"));
        		
        		txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		txtRemarks=request.getParameter("txtRemarks");
            	PreparedStatement st =null;
        sql="UPDATE HRM_LNADV_LOANS_AC_HEAD SET CREDIT_AC_HEAD_CODE=?,DEBIT_AC_HEAD_CODE=?,EFFECTIVE_FROM=to_date(?,'dd/mm/yyyy'),REMARKS=?,UPDATED_BY_USER_ID=?, UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',ACCOUNTING_UNIT_ID=? WHERE LOAN_CODE=? AND OFFICE_ID=?";
        //System.out.println(sql);
        
        st = connection.prepareStatement(sql);       
       
		st.setInt(1, txtCredithead);
		st.setInt(2, txtDebithead);
		 st.setString(3, effectivefrom);
		st.setString(4, txtRemarks);			
		st.setString(5, updatedby);				
	    st.setInt(6,ac_unit);		    
	    st.setString(7, loantype);
	    st.setInt(8, txtOffId);
	    
		st.executeUpdate();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		loantype = request.getParameter("loantype");      
        		txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
        		
        sql="delete from HRM_LNADV_LOANS_AC_HEAD where LOAN_CODE='"+loantype+"' and OFFICE_ID='"+txtOffId+"'" ;
     System.out.println(sql);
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
        		loantype = request.getParameter("loantype");      	
        		effectivefrom=request.getParameter("effectivefrom");
        		ac_unit=Integer.parseInt(request.getParameter("ac_unit"));
        		
        		txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		txtRemarks=request.getParameter("txtRemarks");
        		
            	PreparedStatement st = null;
            	
            	 sql=    "update HRM_LNADV_LOANS_AC_HEAD set " +
         				 "CREDIT_AC_HEAD_CODE=?," +
         				 "DEBIT_AC_HEAD_CODE=?," +
         				 "EFFECTIVE_FROM=to_date(?,'dd/mm/yyyy'),"+
         				 "REMARKS=?," +
         				 "UPDATED_BY_USER_ID=?," +
         				 "UPDATED_DATE=clock_timestamp()," +
         				 "PROCESS_FLOW_ID='FR'," +
         				 "ACCOUNTING_UNIT_ID=? "+          		
         				 "where LOAN_CODE=? and OFFICE_ID=?" ;
         
           
        System.out.println(sql);
        st = connection.prepareStatement(sql);
        
   
        st.setInt(1, txtCredithead);
		st.setInt(2, txtDebithead);
		 st.setString(3, effectivefrom);
		st.setString(4, txtRemarks);			
		st.setString(5, updatedby);				
	    st.setInt(6,ac_unit);		    
	    st.setString(7, loantype);
	    st.setInt(8, txtOffId);
	    
		st.executeUpdate();
		
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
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
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
         		MyQry="SELECT a.LOAN_CODE, " +
         		"  LOAN_DESC, " +
         		"  CREDIT_AC_HEAD_CODE, " +
         		"  DEBIT_AC_HEAD_CODE, " +
         		"  TO_CHAR(EFFECTIVE_FROM,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
         		"  REMARKS, " +
         		"  OFFICE_ID, " +
         		"  ACCOUNTING_UNIT_ID, " +
         		"  credit_des, " +
         		"  debit_des, " +
         		"  PROCESS_FLOW_ID " +
         		"FROM " +
         		"  (SELECT LOAN_CODE, " +
         		"    CREDIT_AC_HEAD_CODE, " +
         		"    DEBIT_AC_HEAD_CODE, " +
         		"    REMARKS, " +
         		"    EFFECTIVE_FROM, " +
         		"    OFFICE_ID, " +
         		"    ACCOUNTING_UNIT_ID, " +
         		"    PROCESS_FLOW_ID " +
         		"  FROM HRM_LNADV_LOANS_AC_HEAD " +
         		"  )A " +
         		"LEFT OUTER JOIN " +
         		"  (SELECT LOAN_CODE, LOAN_DESC FROM HRM_LNADV_LOANS_MST " +
         		"  )dd " +
         		"ON dd.LOAN_CODE=a.LOAN_CODE " +
         		"LEFT OUTER JOIN " +
         		"  (SELECT ACCOUNT_HEAD_CODE, " +
         		"    ACCOUNT_HEAD_DESC AS credit_des " +
         		"  FROM COM_MST_ACCOUNT_HEADS " +
         		"  )b " +
         		"ON a.credit_ac_head_code=b.ACCOUNT_HEAD_CODE " +
         		"LEFT OUTER JOIN " +
         		"  (SELECT ACCOUNT_HEAD_CODE, " +
         		"    ACCOUNT_HEAD_DESC AS debit_des " +
         		"  FROM COM_MST_ACCOUNT_HEADS " +
         		"  )c " +
         		"ON a.debit_ac_head_code=c.ACCOUNT_HEAD_CODE";
         		s=request.getRealPath("/WEB-INF/ReportSrc/Loanacheadcode.jrxml");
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
         	response.setHeader ("Content-Disposition", "attachment;filename=\"Loan Types and FAS Head of A/C Limits .pdf\"");
         	os.write(JasperManager.printReportToPdf(jasperPrint));
         	os.close();
         	}
         	else if(output.equalsIgnoreCase("excel"))
         	{
         		response.setContentType("application/vnd.ms-excel");
         		response.setHeader ("Content-Disposition", "attachment;filename=\"Loan Types and FAS Head of A/C Limits.xls\"");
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
         		 response.setHeader ("Content-Disposition", "attachment;filename=\"Loan Types and FAS Head of A/C Limits.html\"");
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
