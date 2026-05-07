package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.CallableStatement;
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
import Servlets.Security.classes.UserProfile;

public class LPC_Issued_details extends HttpServlet 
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
                     		" from HRM_PAY_EMP_LPC_ISSUED_MST ) a left outer join (select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST) b" +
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
        String strCommand = "",sql,issue_desig,rel_date,salaryUpto,Remarks,issue_name; 
        String xml="";
        int count=0,processId,amount1,empId,amount2,amount3,period1,period2,period3,Acc_unit_code,txtOffId,recYear,recMonth;
      
        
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
        	xml="<response><command>Add</command>";
        	System.out.println("Enter1 servlet");
        	try{
        		
        		int lpcid=0;
        	String sql1="select max(LPC_ISSUE_SL_NO)  as LPC_ISSUE_SL_NO from HRM_PAY_EMP_LPC_ISSUED_MST ";
        	PreparedStatement st1 = connection.prepareStatement(sql1);
        	ResultSet rs2=st1.executeQuery();
        	if(rs2.next())
        	{
        		lpcid=rs2.getInt("LPC_ISSUE_SL_NO");
        	}
        	lpcid=lpcid+1;
        		//boolean idcheck=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
            	rel_date=request.getParameter("rel_date")!=null?request.getParameter("rel_date"):"";   
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	processId=Integer.parseInt(request.getParameter("processId")!=null?request.getParameter("processId"):"");  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	salaryUpto=request.getParameter("salaryUpto")!=null?request.getParameter("salaryUpto"):"";   
            	issue_desig=request.getParameter("issue_desig")!=null?request.getParameter("issue_desig"):""; 
            	issue_name=request.getParameter("issue_name")!=null?request.getParameter("issue_name"):""; 
            	recYear=Integer.parseInt(request.getParameter("rel_year")!=null?request.getParameter("rel_year"):"");  
            	recMonth=Integer.parseInt(request.getParameter("month")!=null?request.getParameter("month"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
            int	lpcOfiice=Integer.parseInt(request.getParameter("lpcOfiice")!=null?request.getParameter("lpcOfiice"):"");  
            	
            	
        	sql="insert into HRM_PAY_EMP_LPC_ISSUED_MST (EMPLOYEE_ID,ISSUING_OFFICE_ID,ISSUING_ACCOUNTING_UNIT_ID,RELIEVAL_DATE," +
        			"LPC_REL_YEAR,LPC_REL_MONTH,LAST_SALARY_UPTO,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,LPC_ISSUING_AUTHORITY_NAME," +
        			"LPC_ISSUING_AUTHORITY_DESIG,REMARKS,LAST_SALARY_PROCESS_ID,LPC_SENT_TO_OFFICE_ID,LPC_ISSUE_SL_NO)" +
        			"values(?,?,?,to_date(?,'dd-MM-yyyy'),?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?)";
        System.out.println("dd"+sql);
		PreparedStatement st = connection.prepareStatement(sql);
		 st.setInt(1, empId);
		st.setInt(2, txtOffId);
		st.setInt(3, Acc_unit_code);
		st.setString(4, rel_date);
		st.setInt(5, recYear);
		st.setInt(6, recMonth);
		st.setString(7, salaryUpto);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
		st.setString(10, "CR");
		st.setString(11, issue_name);
		st.setString(12, issue_desig);
		st.setString(13, Remarks);
		st.setInt(14, processId);
		st.setInt(15, lpcOfiice);
		st.setInt(16, lpcid);
		
		st.executeQuery();
		
		int eldays=Integer.parseInt(request.getParameter("eldays"));
		int mldays=Integer.parseInt(request.getParameter("mldays"));
		int amteligible=Integer.parseInt(request.getParameter("amteligible"));
		int amtavailed=Integer.parseInt(request.getParameter("amtavailed"));
		int under_proc=Integer.parseInt(request.getParameter("under_proc"));
		
		String sql3="INSERT " +
		"INTO HRM_PAY_EMP_LPC_LEAVE_DETAILS " +
		"  ( " +
		"    EMPLOYEE_ID, " +
		"    LPC_SLNO, " +
		"    EL_BALANCE, " +
		"    ML_BALANCE, " +
		"    AMOUNT_ELIGIBLE, " +
		"    AMOUNT_AVAILED, " +
		"    UNDER_PROCESS_AMOUNT " +
		"  ) " +
		"  VALUES " +
		"  ( " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ?, " +
		"    ? " +
		"  )";
System.out.println("dd"+sql);
PreparedStatement st3 = connection.prepareStatement(sql3);

st3.setInt(1, empId);
st3.setInt(2, lpcid);
st3.setInt(3, eldays);
st3.setInt(4, mldays);
st3.setInt(5, amteligible);
st3.setInt(6, amtavailed);
st3.setInt(7, under_proc);
st3.executeQuery();

	
		 xml=xml+"<flag>success</flag>";
		 
       
			xml=xml+"</response>";
		
		 st.close();
            
        	}
        	catch (Exception e) {
        		xml=xml+"<status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else if(strCommand.equalsIgnoreCase("getEmployee"))
        {
        	xml="";
        	xml="<response><command>getEmployee</command>";
        	  int employee=Integer.parseInt(request.getParameter("emp_id"));
        	  try {
        	String sql2="SELECT MST.EMPLOYEE_ID AS EMPLOYEE_ID, " +
        	"  EMPNAME, " +
        	"  DESIGNATION, " +
        	"  DATE_OF_RELIEVAL, " +
        	"  SALARY_PROCESS_ID, " +
        	"  PAY.SALARY_YEAR  AS SAL_YEAR, " +
        	"  PAY.SALARY_MONTH AS SAL_MONTH, " +
        	"  TO_DATE " +
        	"FROM " +
        	"  (SELECT EMPLOYEE_ID, " +
        	"    MAX(RELIEVAL_SLNO), " +
        	"    to_char(date_of_relieval,'dd/mm/yyyy') as date_of_relieval " +
        	"  FROM HRM_EMP_RELIEVAL_DETAILS " +
        	"  WHERE EMPLOYEE_ID = "+employee+" " +
        	"  GROUP BY EMPLOYEE_ID, " +
        	"    date_of_relieval " +
        	"  )MST " +
        	"JOIN " +
        	"  (SELECT EMPLOYEE_ID, " +
        	"    SALARY_PROCESS_ID, " +
        	"    SALARY_YEAR, " +
        	"    SALARY_MONTH " +
        	"  FROM HRM_PAY_LASTPAY_DRAWN_MST " +
        	"  )PAY " +
        	"ON PAY.EMPLOYEE_ID=MST.EMPLOYEE_ID " +
        	"LEFT OUTER JOIN " +
        	"  (SELECT EMPLOYEE_ID, " +
        	"    SALARY_YEAR, " +
        	"    SALARY_MONTH, " +
        	"    ASSOCIATED_PROCESS_ID, " +
        	"    MAX(REP_PERD_BREAKUP_SLNO) AS PERDSLNO " +
        	"  FROM HRM_PAY_EMP_REP_PERD_BILL_LINK " +
        	"  GROUP BY EMPLOYEE_ID, " +
        	"    SALARY_YEAR, " +
        	"    SALARY_MONTH, " +
        	"    ASSOCIATED_PROCESS_ID " +
        	"  )REP " +
        	"ON REP.EMPLOYEE_ID       =MST.EMPLOYEE_ID " +
        	"AND PAY.SALARY_PROCESS_ID=REP.ASSOCIATED_PROCESS_ID " +
        	"JOIN " +
        	"  (SELECT EMPLOYEE_ID, " +
        	"    to_char(TO_DATE,'dd/mm/yyyy') as TO_DATE, " +
        	"    SALARY_YEAR, " +
        	"    SALARY_MONTH, " +
        	"    REP_PERD_BREAKUP_SLNO " +
        	"  FROM HRM_PAY_EMP_REP_PERD_BREAKUP " +
        	"  )BRK " +
        	"ON BRK.EMPLOYEE_ID           =REP.EMPLOYEE_ID " +
        	"AND BRK.SALARY_YEAR          =REP.SALARY_YEAR " +
        	"AND BRK.SALARY_MONTH         =REP.SALARY_MONTH " +
        	"AND BRK.REP_PERD_BREAKUP_SLNO=REP.PERDSLNO " +
        	"JOIN " +
        	"  (SELECT EMPLOYEE_ID, " +
        	"    EMPLOYEE_NAME " +
        	"    || '. ' " +
        	"    || EMPLOYEE_INITIAL AS EMPNAME, " +
        	"    DESIGNATION " +
        	"  FROM VIEW_EMPLOYEE2 " +
        	"  )EMP " +
        	"ON EMP.EMPLOYEE_ID=MST.EMPLOYEE_ID";
        	
				Statement stmt=connection.createStatement();
				ResultSet rst=stmt.executeQuery(sql2);
				int i=0;
				if(rst.next())
				{
					xml=xml+"<EMPLOYEE_ID>"+rst.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
					xml=xml+"<EMPNAME>"+rst.getString("EMPNAME")+"</EMPNAME>";
					xml=xml+"<DESIGNATION>"+rst.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<DATE_OF_RELIEVAL>"+rst.getString("DATE_OF_RELIEVAL")+"</DATE_OF_RELIEVAL>";
					xml=xml+"<SALARY_PROCESS_ID>"+rst.getInt("SALARY_PROCESS_ID")+"</SALARY_PROCESS_ID>";
					xml=xml+"<SAL_YEAR>"+rst.getInt("SAL_YEAR")+"</SAL_YEAR>";
					xml=xml+"<SAL_MONTH>"+rst.getInt("SAL_MONTH")+"</SAL_MONTH>";
					xml=xml+"<TO_DATE>"+rst.getString("TO_DATE")+"</TO_DATE>";
					i++;
				}
				if(i>0)
					xml=xml+"<status>success</status>";
				else
					xml=xml+"<status>failure</status>";
				xml=xml+"</response>";
				
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml=xml+"<status>failure</status>";
				e.printStackTrace();
			}
        	
        	
        	
        }
        else if(strCommand.equalsIgnoreCase("Detach"))
        {
        	xml="";
        	xml="<response><command>Detach</command>";
        	  int employee=Integer.parseInt(request.getParameter("emp_id"));
        	  try {
        	String sql2="select count(*)as tot from hrm_pay_detached_emp_mst where employee_id="+employee;
        	
				Statement stmt=connection.createStatement();
				ResultSet rst=stmt.executeQuery(sql2);
				while(rst.next())
				{
					xml=xml+"<status>"+rst.getInt("tot")+"</status>";
					
				}
				
				xml=xml+"</response>";
				
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        	
        	
        	
        }
        
        else  if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        			empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");
        			rel_date=request.getParameter("rel_date")!=null?request.getParameter("rel_date"):"";
        	Statement st = connection.createStatement();
        sql="select EMPLOYEE_ID,ISSUING_OFFICE_ID,ISSUING_ACCOUNTING_UNIT_ID,RELIEVAL_DATE," +
        			"LPC_REL_YEAR,LPC_REL_MONTH,LAST_SALARY_UPTO,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,LPC_ISSUING_AUTHORITY_NAME," +
        			"LPC_ISSUING_AUTHORITY_DESIG,REMARKS from HRM_PAY_EMP_LPC_ISSUED_MST where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+rel_date+"'" ;
        				ResultSet result = st.executeQuery(sql);
		xml="<response>";
		
		 
	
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
            	rel_date=request.getParameter("rel_date")!=null?request.getParameter("rel_date"):"";   
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	processId=Integer.parseInt(request.getParameter("processId")!=null?request.getParameter("processId"):"");  
            	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	salaryUpto=request.getParameter("salaryUpto")!=null?request.getParameter("salaryUpto"):"";   
            	issue_desig=request.getParameter("issue_desig")!=null?request.getParameter("issue_desig"):""; 
            	issue_name=request.getParameter("issue_name")!=null?request.getParameter("issue_name"):""; 
            	recYear=Integer.parseInt(request.getParameter("rel_year")!=null?request.getParameter("rel_year"):"");  
            	recMonth=Integer.parseInt(request.getParameter("month")!=null?request.getParameter("month"):"");  
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
        	sql="update HRM_PAY_EMP_LPC_ISSUED_MST set SANC_PROC_NO=?,SANC_PROC_DATE=To_date(?,'dd/mm/yyyy'),OFFICE_ID=?,ACCOUNTING_UNIT_ID=?,LOAN_AMOUNT=?," +
        			"INSTALMENT1_AMOUNT=?,INSTALMENT1_PERIOD=?,INSTALMENT2_AMOUNT=?,INSTALMENT2_PERIOD=?,INSTALMENT3_AMOUNT=?," +
        			"INSTALMENT3_PERIOD=?,RECOVERY_START_YEAR=?,RECOVERY_START_MONTH=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?," +
        			"PROCESS_FLOW_ID=? where EMPLOYEE_ID=? and LOAN_TYPE_ID=?" ;
        System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
       
      
		
        st.setInt(1, empId);
		st.setInt(2, txtOffId);
		st.setInt(3, Acc_unit_code);
		st.setString(4, rel_date);
		st.setInt(5, recYear);
		st.setInt(6, recMonth);
		st.setString(7, salaryUpto);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
		st.setString(10, "CR");
		st.setString(11, issue_name);
		st.setString(12, issue_desig);
		st.setString(13, Remarks);
		
		st.executeUpdate();
		xml="<response><command>Update</command>";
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
              	rel_date=request.getParameter("rel_date")!=null?request.getParameter("rel_date"):"";  
            
        	sql="delete from HRM_PAY_EMP_LPC_ISSUED_MST where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+rel_date+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml="<response>";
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
        		rel_date=request.getParameter("rel_date")!=null?request.getParameter("rel_date"):"";   
            
        	sql="update  HRM_PAY_EMP_LPC_ISSUED_MST set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID='"+empId+"' and LOAN_TYPE_ID='"+rel_date+"'" ;
        	System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml="<response><command>validate</command>";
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
        else  if(strCommand.equalsIgnoreCase("checkProcessId"))
        {

        	try{
        		
        		String paygroup="";
        		
        		int processID=0;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        		
        		String sql1="SELECT   PAY_BILL_GROUP_ID FROM HRM_PAY_BILL_GROUP_EMP_LINK  WHERE EMPLOYEE_ID= "+empId;
        		Statement stmt=connection.createStatement();
        		ResultSet rstm=stmt.executeQuery(sql1);
        		while(rstm.next())
        			paygroup=rstm.getString("PAY_BILL_GROUP_ID");
        		
        	 	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");
        	 	Acc_unit_code=Integer.parseInt(request.getParameter("Acc_unit_code")!=null?request.getParameter("Acc_unit_code"):"");  
            	recYear=Integer.parseInt(request.getParameter("rel_year")!=null?request.getParameter("rel_year"):"");  
            	recMonth=Integer.parseInt(request.getParameter("month")!=null?request.getParameter("month"):"");  
        	 	sql="select PAY_PROCESS_ID as processID from HRM_PAY_REG_BILL_PROCESS_MST  where  " +
        	 			"PAY_BILL_GROUP_ID='"+paygroup+"' and ACCOUNTING_UNIT_ID='"+Acc_unit_code+"' and PAY_PROCESS_YEAR='"+recYear+"' and PAY_PROCESS_MONTH='"+recMonth+"' and " +
        	 					"PROCESS_FLOW_ID='FR'" ;
                System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		while(rs.next())
        		{
        			processID=rs.getInt("processID");
        		}
        		xml="<response><command>checkProcessId</command>";
       		
        		if(processID==0)
        		{
        			xml=xml+"<flag>failure</flag>";
        			
        		}
        		else
        		{
        			 xml=xml+"<flag>success</flag><processID>"+processID+"</processID>"; 
        		}
        		xml=xml+"</response>";
        	}
        	
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("checkemployee"))
        {

        	try{
        		int OFFICE_ID=0,issue_office_id=0;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	 	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
//        	 	sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID='"+empId+"'" ;
//                System.out.println(sql);
//        		Statement st = connection.createStatement();
//        		ResultSet rs= st.executeQuery(sql);
//        		while(rs.next())
//        		{
//        			OFFICE_ID=rs.getInt("OFFICE_ID");
//        		}
        	 	CallableStatement  cs= connection.prepareCall("{ call CHECK_LPC_ISSUE_OFFICEID (?,?,?,?)}");
        	 	cs.setInt(1, empId);
        	 	cs.setInt(2, txtOffId);
        	 	cs.registerOutParameter(3, java.sql.Types.INTEGER);
        		cs.registerOutParameter(4, java.sql.Types.INTEGER);
        	 	cs.execute();
        	 	OFFICE_ID=cs.getInt(3);
        	 	issue_office_id=cs.getInt(4);
        		xml="<response><command>checkemployee</command>";
       		
        		if(OFFICE_ID==1)
        		{
        			 xml=xml+"<status>success</status>"; 
        			 xml=xml+"<issue_office>"+issue_office_id+"</issue_office>"; 
        			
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
