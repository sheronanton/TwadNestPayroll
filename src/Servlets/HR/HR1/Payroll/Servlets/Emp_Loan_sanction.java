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

public class Emp_Loan_sanction extends HttpServlet 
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
        String strCommand = "",sql,preceedingNo,recType,dateofreq,Remarks; 
        String xml="";
        int count=0,loanAmount,amount1,empId,amount2,amount3,period1,period2,period3,Acc_unit_code,txtOffId,recYear,recMonth;
      
        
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
            	recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";   
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	preceedingNo=request.getParameter("preceedingNo")!=null?request.getParameter("preceedingNo"):"";  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";  
            	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
            	loanAmount=Integer.parseInt(request.getParameter("loanAmount")!=null?request.getParameter("loanAmount"):"");  
            	
            	amount1=Integer.parseInt(request.getParameter("amount1")!=null?request.getParameter("amount1"):"");  
            	amount2=Integer.parseInt(request.getParameter("amount2")!=null?request.getParameter("amount2"):"");  
            	amount3=Integer.parseInt(request.getParameter("amount3")!=null?request.getParameter("amount3"):"");  
            	period1=Integer.parseInt(request.getParameter("period1")!=null?request.getParameter("period1"):"");  
            	period2=Integer.parseInt(request.getParameter("period2")!=null?request.getParameter("period2"):"");  
            	period3=Integer.parseInt(request.getParameter("period3")!=null?request.getParameter("period3"):"");  
            	recYear=Integer.parseInt(request.getParameter("recYear")!=null?request.getParameter("recYear"):"");  
            	recMonth=Integer.parseInt(request.getParameter("recMonth")!=null?request.getParameter("recMonth"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
          
            	sql="select * from HRM_PAY_EMP_LOAN_SANCTIONS where EMPLOYEE_ID=? and LOAN_TYPE_ID=?" ;
            	PreparedStatement st = connection.prepareStatement(sql);
       		 st.setInt(1, empId);
       		st.setString(2, recType);
       	ResultSet rs=	st.executeQuery();	
       	if(rs.next())
       	{
       		xml=xml+"<response><command>Added</command>";
   		 xml=xml+"<flag>success</flag>";
       	}
       	else
       	{
        	sql="insert into HRM_PAY_EMP_LOAN_SANCTIONS (EMPLOYEE_ID,LOAN_TYPE_ID,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,LOAN_AMOUNT," +
        			"INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD,INSTALMENT2_AMOUNT,INSTALMENT2_PERIOD,INSTALMENT3_AMOUNT," +
        			"INSTALMENT3_PERIOD,RECOVERY_START_YEAR,RECOVERY_START_MONTH,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE," +
        			"PROCESS_FLOW_ID)" +
        			"values(?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        System.out.println("dd"+sql);
		 st = connection.prepareStatement(sql);
		 st.setInt(1, empId);
		st.setString(2, recType);
		st.setString(3, preceedingNo);
		st.setString(4, dateofreq);
		st.setInt(5, txtOffId);
		st.setInt(6, Acc_unit_code);
		st.setInt(7, loanAmount);
		st.setInt(8, amount1);
		st.setInt(9, period1);
		st.setInt(10, amount2);
		st.setInt(11, period2);
		st.setInt(12, amount3);
		st.setInt(13, period3);
		st.setInt(14, recYear);
		st.setInt(15, recMonth);
		st.setString(16, Remarks);
		st.setString(17, updatedby);
		st.setTimestamp(18, ts);
		st.setString(19, "CR");
		st.executeQuery();
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
		 
       	}
			xml=xml+"</response>";
		
		 st.close();
            
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        			empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");
        			recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";
        	Statement st = connection.createStatement();
        sql="select EMPLOYEE_ID,LOAN_TYPE_ID,SANC_PROC_NO,to_char(SANC_PROC_DATE,'dd/MM/yyyy') as SANC_PROC_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,LOAN_AMOUNT," +
        			"INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD,INSTALMENT2_AMOUNT,INSTALMENT2_PERIOD,INSTALMENT3_AMOUNT," +
        			"INSTALMENT3_PERIOD,RECOVERY_START_YEAR,RECOVERY_START_MONTH,REMARKS," +
        			"PROCESS_FLOW_ID from HRM_PAY_EMP_LOAN_SANCTIONS where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+recType+"'" ;
        				ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
		 
	
		// xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		while (result.next()) 
		{
			
		
			xml=xml+"<LOAN_TYPE_ID>"+result.getString("LOAN_TYPE_ID")+"</LOAN_TYPE_ID>";
			xml=xml+"<SANC_PROC_NO>"+result.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
				
			xml=xml+"<SANC_PROC_DATE>"+result.getString("SANC_PROC_DATE")+"</SANC_PROC_DATE>";
			xml=xml+"<OFFICE_ID>"+result.getString("OFFICE_ID")+"</OFFICE_ID>";
			xml=xml+"<ACCOUNTING_UNIT_ID>"+result.getString("ACCOUNTING_UNIT_ID")+"</ACCOUNTING_UNIT_ID>";
			xml=xml+"<LOAN_AMOUNT>"+result.getString("LOAN_AMOUNT")+"</LOAN_AMOUNT>";
			xml=xml+"<INSTALMENT1_AMOUNT>"+result.getString("INSTALMENT1_AMOUNT")+"</INSTALMENT1_AMOUNT>";
			xml=xml+"<INSTALMENT1_PERIOD>"+result.getString("INSTALMENT1_PERIOD")+"</INSTALMENT1_PERIOD>";
			
			xml=xml+"<INSTALMENT2_AMOUNT>"+result.getString("INSTALMENT2_AMOUNT")+"</INSTALMENT2_AMOUNT>";
			xml=xml+"<INSTALMENT2_PERIOD>"+result.getString("INSTALMENT2_PERIOD")+"</INSTALMENT2_PERIOD>";
			xml=xml+"<INSTALMENT3_AMOUNT>"+result.getString("INSTALMENT3_AMOUNT")+"</INSTALMENT3_AMOUNT>";
			xml=xml+"<INSTALMENT3_PERIOD>"+result.getString("INSTALMENT3_PERIOD")+"</INSTALMENT3_PERIOD>";
			xml=xml+"<RECOVERY_START_YEAR>"+result.getString("RECOVERY_START_YEAR")+"</RECOVERY_START_YEAR>";
			xml=xml+"<RECOVERY_START_MONTH>"+result.getString("RECOVERY_START_MONTH")+"</RECOVERY_START_MONTH>";
			xml=xml+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>";
			xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			xml=xml+"<EMPLOYEE_ID>"+result.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
			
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
            	recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";   
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	preceedingNo=request.getParameter("preceedingNo")!=null?request.getParameter("preceedingNo"):"";  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	//recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";  
            	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
            	loanAmount=Integer.parseInt(request.getParameter("loanAmount")!=null?request.getParameter("loanAmount"):"");  
            	
            	amount1=Integer.parseInt(request.getParameter("amount1")!=null?request.getParameter("amount1"):"");  
            	amount2=Integer.parseInt(request.getParameter("amount2")!=null?request.getParameter("amount2"):"");  
            	amount3=Integer.parseInt(request.getParameter("amount3")!=null?request.getParameter("amount3"):"");  
            	period1=Integer.parseInt(request.getParameter("period1")!=null?request.getParameter("period1"):"");  
            	period2=Integer.parseInt(request.getParameter("period2")!=null?request.getParameter("period2"):"");  
            	period3=Integer.parseInt(request.getParameter("period3")!=null?request.getParameter("period3"):"");  
            	recYear=Integer.parseInt(request.getParameter("recYear")!=null?request.getParameter("recYear"):"");  
            	recMonth=Integer.parseInt(request.getParameter("recMonth")!=null?request.getParameter("recMonth"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
        	sql="update HRM_PAY_EMP_LOAN_SANCTIONS set SANC_PROC_NO=?,SANC_PROC_DATE=To_date(?,'dd/mm/yyyy'),OFFICE_ID=?,ACCOUNTING_UNIT_ID=?,LOAN_AMOUNT=?," +
        			"INSTALMENT1_AMOUNT=?,INSTALMENT1_PERIOD=?,INSTALMENT2_AMOUNT=?,INSTALMENT2_PERIOD=?,INSTALMENT3_AMOUNT=?," +
        			"INSTALMENT3_PERIOD=?,RECOVERY_START_YEAR=?,RECOVERY_START_MONTH=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?," +
        			"PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and LOAN_TYPE_ID=?" ;
        System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
       
      
		
		st.setString(1, preceedingNo);
		st.setString(2, dateofreq);
		st.setInt(3, txtOffId);
		st.setInt(4, Acc_unit_code);
		st.setInt(5, loanAmount);
		st.setInt(6, amount1);
		st.setInt(7, period1);
		st.setInt(8, amount2);
		st.setInt(9, period2);
		st.setInt(10, amount3);
		st.setInt(11, period3);
		st.setInt(12, recYear);
		st.setInt(13, recMonth);
		st.setString(14, Remarks);
		st.setString(15, updatedby);
		st.setTimestamp(16, ts);
		st.setString(17, "MD");
		  st.setInt(18, empId);
		  st.setString(19, recType);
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
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
              	recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";  
            
        	sql="delete from HRM_PAY_EMP_LOAN_SANCTIONS where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+recType+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>Delete</command>";
		xml=xml+"<flag>success</flag>";
		 
		xml=xml+"<record>";
		xml=xml+"<empId>" +empId+ "</empId>";
			
			xml=xml+"</record>";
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
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		recType=request.getParameter("recType")!=null?request.getParameter("recType"):"";   
            
        	sql="update  HRM_PAY_EMP_LOAN_SANCTIONS set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+recType+"'" ;
        	System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response><command>validate</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 xml=xml+"<record>";
			xml=xml+"<empId>" +empId+ "</empId>";
			
			xml=xml+"</record>";
			xml=xml+"</response>";
       	}
       	catch (Exception e) {
       		xml=xml+"<response><status>failure</status></response>";
       		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("checkOffice"))
        {

        	try{
        		int offid=0;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	 	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
        	 	sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID='"+empId+"'" ;
                System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		while(rs.next())
        		{
        			offid=rs.getInt("OFFICE_ID");
        		}
        		xml=xml+"<response><command>checkOffice</command>";
       		
        		if(txtOffId==offid)
        		{
        			 xml=xml+"<flag>success</flag>";
        		}
        		else
        		{
        			 xml=xml+"<status>failure</status>";
        		}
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
