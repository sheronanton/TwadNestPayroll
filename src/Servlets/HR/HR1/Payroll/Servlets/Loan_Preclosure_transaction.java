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

public class Loan_Preclosure_transaction extends HttpServlet 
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
                     parameters.put("title", "EMPLOYEE LOAN SANCTION DETAILS");
                     String s = "",MyQry="";
                     MyQry="select EMPLOYEE_ID, LOAN_SANC_SL_NO,PAY_ELEMENT_NAME,SANC_PROC_NO,TO_CHAR(SANC_PROC_DATE,'dd/mm/yyyy') " +
                     		"as SANC_PROC_DATE,OFFICE_NAME as OFFICE_ID,ACCOUNTING_UNIT_ID,LOAN_AMOUNT,INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD,INSTALMENT2_AMOUNT," +
                     		"INSTALMENT2_PERIOD,INSTALMENT3_AMOUNT,INSTALMENT3_PERIOD,RECOVERY_START_YEAR,to_char(to_date(RECOVERY_START_MONTH,'mm'),'MONTH') as RECOVERY_START_MONTH from (" +
                     		"select EMPLOYEE_ID, LOAN_SANC_SL_NO,LOAN_TYPE_ID,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID," +
                     		"ACCOUNTING_UNIT_ID,LOAN_AMOUNT,INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD,INSTALMENT2_AMOUNT,INSTALMENT2_PERIOD,INSTALMENT3_AMOUNT,INSTALMENT3_PERIOD,RECOVERY_START_YEAR,RECOVERY_START_MONTH" +
                     		" from HRM_PAY_EMP_LOAN_SANCTIONS ) a left outer join (select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST) b" +
                     		" on a.LOAN_TYPE_ID=b.PAY_ELEMENT_ID LEFT OUTER JOIN (SELECT OFFICE_ID,OFFICE_NAME from COM_MST_OFFICES) c on c.OFFICE_ID=a.OFFICE_ID" +
                     		" group by OFFICE_NAME,ACCOUNTING_UNIT_ID,EMPLOYEE_ID, LOAN_SANC_SL_NO,PAY_ELEMENT_NAME,SANC_PROC_NO,SANC_PROC_DATE,LOAN_AMOUNT,INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD,INSTALMENT2_AMOUNT," +
                     		"INSTALMENT2_PERIOD,INSTALMENT3_AMOUNT,INSTALMENT3_PERIOD,RECOVERY_START_YEAR,RECOVERY_START_MONTH";
                    // parameters.put("query", MyQry);
                      s=	request.getRealPath("/Reports/Pay_Emp_Loan_Sanction.jrxml");
                     output=request.getParameter("optoutputtype");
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
                 response.setHeader ("Content-Disposition", "attachment;filename=\"Employee Loan Sanction details.pdf\"");
                 os.write(JasperManager.printReportToPdf(jasperPrint));
                 os.close();
                 System.out.println("PDF end");
                 }
                 else if(output.equalsIgnoreCase("excel"))
                 {
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Employee Loan Sanction details.xls\"");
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
                      response.setHeader ("Content-Disposition", "attachment;filename=\"Employee Loan Sanction details.html\"");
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
        String strCommand = "",sql,preceedingNo,appliedDate,Remarks,dateofPreclosure,loanCode; 
        String xml="";
        int count=0,paidAmount,receiptNo,loanAmount,stopYear,stopMonth,
        empId,loanApp_id,loan_year,Acc_unit_code,txtOffId,recYear,recMonth,receiptYear;
      
        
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
        	System.out.println("Enter1 servlet");
        	try{
        		//boolean idcheck=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		/*String loan []=null;
        		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
        		loanApp_id=Integer.parseInt(loan [0]);
                loan_year=Integer.parseInt(loan [1]);*/
                String laid = request.getParameter("loanApp_id");				
 				String[] loanId = laid.split("/");
 				int year = Integer.parseInt(loanId[0]);
 				String[] appl = loanId[1].split("-");
 				int loanApp = Integer.parseInt(appl[0]);
                txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	loanCode=request.getParameter("loanCode")!=null?request.getParameter("loanCode"):"";  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	dateofPreclosure=request.getParameter("dateofPreclosure")!=null?request.getParameter("dateofPreclosure"):"";  
            	appliedDate=request.getParameter("appliedDate")!=null?request.getParameter("appliedDate"):"";  
            	loanAmount=Integer.parseInt(request.getParameter("loanAmount")!=null?request.getParameter("loanAmount"):"");  
            	
            	receiptYear=Integer.parseInt(request.getParameter("receiptYear")!=null?request.getParameter("receiptYear"):"");  
            	receiptNo=Integer.parseInt(request.getParameter("receiptNo")!=null?request.getParameter("receiptNo"):"");  
            	paidAmount=Integer.parseInt(request.getParameter("paidAmount")!=null?request.getParameter("paidAmount"):"");  
            	stopYear=Integer.parseInt(request.getParameter("stopYear")!=null?request.getParameter("stopYear"):"");  
            	stopMonth=Integer.parseInt(request.getParameter("stopMonth")!=null?request.getParameter("stopMonth"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
          
            	
        	sql="insert into HRM_LNADV_LOAN_PRECLOSURE_TRN (LOAN_APPL_ID,EMPLOYEE_ID,LOAN_CODE,OFFICE_ID,ACCOUNTING_UNIT_ID,DATE_OF_PRECLOSURE" +
        			",RECEIPT_YEAR,RECEIPT_NO,AMOUNT_PAID,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE," +
        			"PROCESS_FLOW_ID,LOAN_APPL_YEAR,RECOV_TOBE_STOP_YEAR,RECOV_TOBE_STOP_MONTH) " +
        			"values(?,?,?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?)";
        System.out.println("dd"+sql);
	PreparedStatement	 st = connection.prepareStatement(sql);
		 st.setInt(1, loanApp);
		st.setInt(2, empId);
		st.setString(3, loanCode);
		st.setInt(4, txtOffId);
		st.setInt(5, Acc_unit_code);
		st.setString(6, dateofPreclosure);
		st.setInt(7, receiptYear);
		st.setInt(8, receiptNo);
		st.setInt(9, paidAmount);
		st.setString(10, Remarks);
		st.setString(11, updatedby);
		st.setTimestamp(12, ts);
		st.setString(13, "CR");
		st.setInt(14, year);
		st.setInt(15, stopYear);
		st.setInt(16, stopMonth);
		st.executeQuery();
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
		 
      
			xml=xml+"</response>";
		
		 st.close();
            
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("Get1"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        		/* String loan []=null;
         		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
         		loanApp_id=Integer.parseInt(loan [0]);
                 loan_year=Integer.parseInt(loan [1]);*/
                String laid = request.getParameter("loanApp_id");				
 				String[] loanId = laid.split("/");
 				int year = Integer.parseInt(loanId[0]);
 				String[] appl = loanId[1].split("-");
 				int loanApp = Integer.parseInt(appl[0]);
        	Statement st = connection.createStatement();
        sql="select LOAN_APPL_ID,loan_code,to_char(applied_date,'dd/mm/yyyy') as applied_date,sanctioned_loan_amount,instalment1_amount,instalment1_period_in_mths,instalment2_amount,INSTALMENT2_PERIOD_IN_MTHS,instalment3_amount," +
        		"instalment3_period_in_mths,recovery_starting_year,recovery_starting_month from ( select loan_code,applied_date,LOAN_APPL_ID " +
        		"from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_ID='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"') a inner join (select SANCTIONED_LOAN_AMOUNT,LOAN_APPL_ID " +
        		"as appid from HRM_LNADV_EMP_LOAN_SANC_NEW where loan_appl_id='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"')b on a.LOAN_APPL_ID=b.appid inner join " +
        		"(select instalment1_amount,instalment1_period_in_mths,instalment2_amount,INSTALMENT2_PERIOD_IN_MTHS,instalment3_amount," +
        		"instalment3_period_in_mths,recovery_starting_year,recovery_starting_month,loan_appl_id as appid1 from " +
        		"HRM_LNADV_EMP_LOAN_RECOVERY where loan_appl_id='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"') c on  b.appid=c.appid1" ;
        System.out.println(sql);
        				ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
		 
	boolean flag=true;
		// xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		if (result.next()) 
		{
			
		
			xml=xml+"<LOAN_APPL_ID>"+result.getString("LOAN_APPL_ID")+"</LOAN_APPL_ID>";
			xml=xml+"<loan_code>"+result.getString("loan_code")+"</loan_code>";
				
			xml=xml+"<applied_date>"+result.getString("applied_date")+"</applied_date>";
			xml=xml+"<sanctioned_loan_amount>"+result.getString("sanctioned_loan_amount")+"</sanctioned_loan_amount>";
			
			xml=xml+"<INSTALMENT1_AMOUNT>"+result.getString("INSTALMENT1_AMOUNT")+"</INSTALMENT1_AMOUNT>";
			xml=xml+"<INSTALMENT1_PERIOD>"+result.getString("instalment1_period_in_mths")+"</INSTALMENT1_PERIOD>";
			
			xml=xml+"<INSTALMENT2_AMOUNT>"+result.getString("instalment2_amount")+"</INSTALMENT2_AMOUNT>";
			xml=xml+"<INSTALMENT2_PERIOD>"+result.getString("INSTALMENT2_PERIOD_IN_MTHS")+"</INSTALMENT2_PERIOD>";			
			xml=xml+"<RECOVERY_START_YEAR>"+result.getString("recovery_starting_year")+"</RECOVERY_START_YEAR>";
			xml=xml+"<RECOVERY_START_MONTH>"+result.getString("recovery_starting_month")+"</RECOVERY_START_MONTH>";
			//xml=xml+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>";
			//xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			//xml=xml+"<EMPLOYEE_ID>"+result.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
			
		}
		else
		{
			flag=false;
//			xml=xml+"<LOAN_APPL_ID></LOAN_APPL_ID>";
//			xml=xml+"<loan_code></loan_code>";
//				
//			xml=xml+"<applied_date></applied_date>";
//			xml=xml+"<sanctioned_loan_amount></sanctioned_loan_amount>";
//			
//			xml=xml+"<INSTALMENT1_AMOUNT></INSTALMENT1_AMOUNT>";
//			xml=xml+"<INSTALMENT1_PERIOD></INSTALMENT1_PERIOD>";
//			
//			xml=xml+"<INSTALMENT2_AMOUNT></INSTALMENT2_AMOUNT>";
//			xml=xml+"<INSTALMENT2_PERIOD></INSTALMENT2_PERIOD>";
//			xml=xml+"<INSTALMENT3_AMOUNT></INSTALMENT3_AMOUNT>";
//			xml=xml+"<INSTALMENT3_PERIOD></INSTALMENT3_PERIOD>";
//			xml=xml+"<RECOVERY_START_YEAR></RECOVERY_START_YEAR>";
//			xml=xml+"<RECOVERY_START_MONTH></RECOVERY_START_MONTH>";
			
		}
		
		System.out.println(sql);
		xml=xml+"</response>";
		System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		e.printStackTrace();
			}

        }
        else  if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        		 /*String loan []=null;
         		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
         		loanApp_id=Integer.parseInt(loan [0]);
                 loan_year=Integer.parseInt(loan [1]);*/
                 String laid = request.getParameter("loanApp_id");				
  				String[] loanId = laid.split("/");
  				int year = Integer.parseInt(loanId[0]);
  				String[] appl = loanId[1].split("-");
  				int loanApp = Integer.parseInt(appl[0]);
        	Statement st = connection.createStatement();
        sql="select LOAN_APPL_ID,loan_code,to_char(applied_date,'dd/mm/yyyy') as applied_date,sanctioned_loan_amount,instalment1_amount,instalment1_period_in_mths,instalment2_amount,INSTALMENT2_PERIOD_IN_MTHS,instalment3_amount," +
        		"instalment3_period_in_mths,recovery_starting_year,recovery_starting_month from ( select loan_code,applied_date,LOAN_APPL_ID " +
        		"from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_ID='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"') a inner join (select SANCTIONED_LOAN_AMOUNT,LOAN_APPL_ID " +
        		"as appid from HRM_LNADV_EMP_LOAN_SANC_NEW where loan_appl_id='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"')b on a.LOAN_APPL_ID=b.appid inner join " +
        		"(select instalment1_amount,instalment1_period_in_mths,instalment2_amount,INSTALMENT2_PERIOD_IN_MTHS,instalment3_amount," +
        		"instalment3_period_in_mths,recovery_starting_year,recovery_starting_month,loan_appl_id as appid1 from " +
        		"HRM_LNADV_EMP_LOAN_RECOVERY where loan_appl_id='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"') c on  b.appid=c.appid1" ;
        System.out.println(sql);
        				ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
		 
	boolean flag=true;
		// xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		if (result.next()) 
		{
			
		
			xml=xml+"<LOAN_APPL_ID>"+result.getString("LOAN_APPL_ID")+"</LOAN_APPL_ID>";
			xml=xml+"<loan_code>"+result.getString("loan_code")+"</loan_code>";
				
			xml=xml+"<applied_date>"+result.getString("applied_date")+"</applied_date>";
			xml=xml+"<sanctioned_loan_amount>"+result.getString("sanctioned_loan_amount")+"</sanctioned_loan_amount>";
			
			xml=xml+"<INSTALMENT1_AMOUNT>"+result.getString("INSTALMENT1_AMOUNT")+"</INSTALMENT1_AMOUNT>";
			xml=xml+"<INSTALMENT1_PERIOD>"+result.getString("instalment1_period_in_mths")+"</INSTALMENT1_PERIOD>";
			
			xml=xml+"<INSTALMENT2_AMOUNT>"+result.getString("instalment2_amount")+"</INSTALMENT2_AMOUNT>";
			xml=xml+"<INSTALMENT2_PERIOD>"+result.getString("INSTALMENT2_PERIOD_IN_MTHS")+"</INSTALMENT2_PERIOD>";
			xml=xml+"<INSTALMENT3_AMOUNT>"+result.getString("instalment3_amount")+"</INSTALMENT3_AMOUNT>";
			xml=xml+"<INSTALMENT3_PERIOD>"+result.getString("instalment3_period_in_mths")+"</INSTALMENT3_PERIOD>";
			xml=xml+"<RECOVERY_START_YEAR>"+result.getString("recovery_starting_year")+"</RECOVERY_START_YEAR>";
			xml=xml+"<RECOVERY_START_MONTH>"+result.getString("recovery_starting_month")+"</RECOVERY_START_MONTH>";
			//xml=xml+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>";
			//xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			//xml=xml+"<EMPLOYEE_ID>"+result.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
			
		}
		else
		{
			flag=false;
//			xml=xml+"<LOAN_APPL_ID></LOAN_APPL_ID>";
//			xml=xml+"<loan_code></loan_code>";
//				
//			xml=xml+"<applied_date></applied_date>";
//			xml=xml+"<sanctioned_loan_amount></sanctioned_loan_amount>";
//			
//			xml=xml+"<INSTALMENT1_AMOUNT></INSTALMENT1_AMOUNT>";
//			xml=xml+"<INSTALMENT1_PERIOD></INSTALMENT1_PERIOD>";
//			
//			xml=xml+"<INSTALMENT2_AMOUNT></INSTALMENT2_AMOUNT>";
//			xml=xml+"<INSTALMENT2_PERIOD></INSTALMENT2_PERIOD>";
//			xml=xml+"<INSTALMENT3_AMOUNT></INSTALMENT3_AMOUNT>";
//			xml=xml+"<INSTALMENT3_PERIOD></INSTALMENT3_PERIOD>";
//			xml=xml+"<RECOVERY_START_YEAR></RECOVERY_START_YEAR>";
//			xml=xml+"<RECOVERY_START_MONTH></RECOVERY_START_MONTH>";
			
		}
		if(flag)
		{
		sql="select to_char(DATE_OF_PRECLOSURE,'dd/mm/yyyy') as DATE_OF_PRECLOSURE" +
        			",RECEIPT_YEAR,RECEIPT_NO,AMOUNT_PAID,REMARKS," +
        			"PROCESS_FLOW_ID,RECOV_TOBE_STOP_YEAR,RECOV_TOBE_STOP_MONTH from HRM_LNADV_LOAN_PRECLOSURE_TRN  where LOAN_APPL_ID='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"'";
		System.out.println(sql);
		result = st.executeQuery(sql);
		if (result.next()) 
		{
			xml=xml+"<DATE_OF_PRECLOSURE>"+result.getString("DATE_OF_PRECLOSURE")+"</DATE_OF_PRECLOSURE>";
			xml=xml+"<RECEIPT_YEAR>"+result.getString("RECEIPT_YEAR")+"</RECEIPT_YEAR>";
			xml=xml+"<RECEIPT_NO>"+result.getString("RECEIPT_NO")+"</RECEIPT_NO>";
			xml=xml+"<AMOUNT_PAID>"+result.getString("AMOUNT_PAID")+"</AMOUNT_PAID>";
			xml=xml+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>";
			xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			xml=xml+"<RECOV_TOBE_STOP_YEAR>"+result.getString("RECOV_TOBE_STOP_YEAR")+"</RECOV_TOBE_STOP_YEAR>";
			xml=xml+"<RECOV_TOBE_STOP_MONTH>"+result.getString("RECOV_TOBE_STOP_MONTH")+"</RECOV_TOBE_STOP_MONTH>";
		}
		else
		{
//			xml=xml+"<DATE_OF_PRECLOSURE></DATE_OF_PRECLOSURE>";
//			xml=xml+"<RECEIPT_YEAR></RECEIPT_YEAR>";
//			xml=xml+"<RECEIPT_NO></RECEIPT_NO>";
//			xml=xml+"<AMOUNT_PAID></AMOUNT_PAID>";
//			xml=xml+"<REMARKS></REMARKS>";
//			xml=xml+"<PROCESS_FLOW_ID></PROCESS_FLOW_ID>";
//			xml=xml+"<RECOV_TOBE_STOP_YEAR></RECOV_TOBE_STOP_YEAR>";
//			xml=xml+"<RECOV_TOBE_STOP_MONTH></RECOV_TOBE_STOP_MONTH>";
		}
		}
		System.out.println(sql);
		xml=xml+"</response>";
		System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		e.printStackTrace();
			}

        }
        else   if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		/*String loan []=null;
        		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
        		loanApp_id=Integer.parseInt(loan [0]);
                loan_year=Integer.parseInt(loan [1]);*/
                String laid = request.getParameter("loanApp_id");				
 				String[] loanId = laid.split("/");
 				int year = Integer.parseInt(loanId[0]);
 				String[] appl = loanId[1].split("-");
 				int loanApp = Integer.parseInt(appl[0]);
                txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	loanCode=request.getParameter("loanCode")!=null?request.getParameter("loanCode"):"";  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	dateofPreclosure=request.getParameter("dateofPreclosure")!=null?request.getParameter("dateofPreclosure"):"";  
            	appliedDate=request.getParameter("appliedDate")!=null?request.getParameter("appliedDate"):"";  
            	loanAmount=Integer.parseInt(request.getParameter("loanAmount")!=null?request.getParameter("loanAmount"):"");  
            	
            	receiptYear=Integer.parseInt(request.getParameter("receiptYear")!=null?request.getParameter("receiptYear"):"");  
            	receiptNo=Integer.parseInt(request.getParameter("receiptNo")!=null?request.getParameter("receiptNo"):"");  
            	paidAmount=Integer.parseInt(request.getParameter("paidAmount")!=null?request.getParameter("paidAmount"):"");  
            	stopYear=Integer.parseInt(request.getParameter("stopYear")!=null?request.getParameter("stopYear"):"");  
            	stopMonth=Integer.parseInt(request.getParameter("stopMonth")!=null?request.getParameter("stopMonth"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
        	sql="update HRM_LNADV_LOAN_PRECLOSURE_TRN set RECEIPT_YEAR=?,DATE_OF_PRECLOSURE=To_date(?,'dd/mm/yyyy')" +
        			",RECEIPT_NO=?,AMOUNT_PAID=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?," +
        			"PROCESS_FLOW_ID=?,RECOV_TOBE_STOP_YEAR=?,RECOV_TOBE_STOP_MONTH=? where LOAN_APPL_ID=? and LOAN_APPL_YEAR='"+year+"'" ;
        System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
       
      
		
		st.setInt(1, receiptYear);
		st.setString(2, dateofPreclosure);
		st.setInt(3, receiptNo);
		st.setInt(4, paidAmount);
	
		st.setString(5, Remarks);
		st.setString(6, updatedby);
		st.setTimestamp(7, ts);
		st.setString(8, "MD");
		 st.setInt(9, stopYear);
		 st.setInt(10, stopMonth);
		 st.setInt(11, loanApp);
		st.executeUpdate();
		xml=xml+"<response><command>Update</command>";
		 xml=xml+"<flag>success</flag>";
		 
		
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><flag>failure</flag></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		/*String loan []=null;
        		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
        		loanApp_id=Integer.parseInt(loan [0]);
                loan_year=Integer.parseInt(loan [1]);*/
                String laid = request.getParameter("loanApp_id");				
 				String[] loanId = laid.split("/");
 				int year = Integer.parseInt(loanId[0]);
 				String[] appl = loanId[1].split("-");
 				int loanApp = Integer.parseInt(appl[0]);
        	sql="delete from HRM_LNADV_LOAN_PRECLOSURE_TRN where LOAN_APPL_ID='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>Delete</command>";
		xml=xml+"<flag>success</flag>";
		 
		
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("Validate"))
        {
        	try{
        		/*String loan []=null;
        		loan=(request.getParameter("loanApp_id")!=null?request.getParameter("loanApp_id"):"").split("-");
        		loanApp_id=Integer.parseInt(loan [0]);
                loan_year=Integer.parseInt(loan [1]);*/
                String laid = request.getParameter("loanApp_id");				
 				String[] loanId = laid.split("/");
 				int year = Integer.parseInt(loanId[0]);
 				String[] appl = loanId[1].split("-");
 				int loanApp = Integer.parseInt(appl[0]);
        	sql="update  HRM_LNADV_LOAN_PRECLOSURE_TRN set PROCESS_FLOW_ID='FR' where LOAN_APPL_ID='"+loanApp+"' and LOAN_APPL_YEAR='"+year+"'" ;
        	System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response><command>validate</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 
			xml=xml+"</response>";
       	}
       	catch (Exception e) {
       		xml=xml+"<response><status>failure</status></response>";
       		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("getApp_Id"))
        {

        	try{
        		String offid="";
        		boolean flag=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	
        	 	sql="select LOAN_APPL_ID,LOAN_APPL_YEAR from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID='"+empId+"'" +
        	 			" minus select LOAN_APPL_ID as lid,LOAN_APPL_YEAR as Lyear from HRM_LNADV_LOAN_PRECLOSURE_TRN" ;
                System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		xml=xml+"<response>";
        		
       		 
        		
       		 xml=xml+"<command>getApp_Id</command>";
       		
        		while(rs.next())
        		{
        			if(flag)
        			{
        				 xml=xml+"<flag>success</flag>";
        				 flag=false;
        			}
        			xml=xml+"<record>";
        			offid="LoanId: "+rs.getInt("LOAN_APPL_ID")+" - Year: "+rs.getInt("LOAN_APPL_YEAR");
        			xml=xml+"<appid>"+rs.getInt("LOAN_APPL_ID")+"-"+rs.getInt("LOAN_APPL_YEAR")+"</appid>";
        			xml=xml+"<appvalue>"+offid+"</appvalue>";
        			xml=xml+"</record>";
        		}
        		if(flag)
        		{
        			 xml=xml+"<flag>nodata</flag>";
        		}
       		
        		
        		xml=xml+"</response>";
        		
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("getupdateApp_Id"))
        {

        	try{
        		String offid="";
        		boolean flag=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	
        	 	sql="select LOAN_APPL_ID,LOAN_APPL_YEAR from (select LOAN_APPL_ID,LOAN_APPL_YEAR from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID='"+empId+"') " +
        	 			"a inner join (select LOAN_APPL_ID as lid,LOAN_APPL_YEAR as Lyear from HRM_LNADV_LOAN_PRECLOSURE_TRN where PROCESS_FLOW_ID not in ('FR')) b " +
        	 			"on a.LOAN_APPL_ID=b.lid and a.LOAN_APPL_YEAR=b.Lyear" ;
                System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		xml=xml+"<response>";
        		
       		 
        		
       		 xml=xml+"<command>getApp_Id</command>";
       		 xml=xml+"<flag>success</flag>";
        		while(rs.next())
        		{
        			if(flag)
        			{
        				 xml=xml+"<flag>success</flag>";
        				 flag=false;
        			}
        			xml=xml+"<record>";
        			offid="LoanId: "+rs.getInt("LOAN_APPL_ID")+" - Year: "+rs.getInt("LOAN_APPL_YEAR");
        			
        			xml=xml+"<appid>"+rs.getInt("LOAN_APPL_ID")+"-"+rs.getInt("LOAN_APPL_YEAR")+"</appid>";
        			xml=xml+"<appvalue>"+offid+"</appvalue>";
        			xml=xml+"</record>";
        		}
        		
       		
        		if(flag)
        		{
        			 xml=xml+"<flag>nodata</flag>";
        		}
        		xml=xml+"</response>";
        		
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("loadloan")){	    	 
	    	 int employeeId = Integer.parseInt(request.getParameter("empName"));	    	 
	    	 xml = "";
	    	 sql = "";
	    	 String reason = "";
	    	 count = 0;
	    	 try {
	    		 xml = "<response><command>getloanid</command>";
	    		 /*sql="select LOAN_APPL_ID,LOAN_APPL_YEAR from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID='"+empId+"'" +
 	 			" minus select LOAN_APPL_ID as lid,LOAN_APPL_YEAR as Lyear from HRM_LNADV_LOAN_PRECLOSURE_TRN" ;*/
	    		 sql = "SELECT * " +
	 					"FROM " +
						"  (SELECT * " +
						"  FROM HRM_LNADV_EMP_LOAN_APPL_TRN " +
						"  WHERE EMPLOYEE_ID=? " +						
						"  order by loan_appl_id "+
						"  )aa " +
						"LEFT OUTER JOIN " +
						"  ( SELECT loan_code,loan_desc FROM HRM_LNADV_LOANS_MST " +
						"  )bb " +
						"ON aa.LOAN_CODE=bb.loan_code";
	    		 ps = connection.prepareStatement(sql);
	    		 ps.setInt(1, employeeId);	    		 
				 results3 = ps.executeQuery();				 
				 while(results3.next()){					 
					 xml +="<loan_appl_year>"+results3.getInt("loan_appl_year")+
					 		"/"+results3.getInt("loan_appl_id")+"-"+results3.getString("loan_desc")+"</loan_appl_year>";
					 count++;
				 }
				 if(count==0){
					 xml +="<status>fail</status>";
				 }else{
					 xml +="<status>success</status>";
				 }
				 xml += "</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
			}
	     }
        
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}
