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

public class Emp_Bank_Acc_Details extends HttpServlet 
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
                     parameters.put("title", "EMPLOYEE BANK ACCOUNT DETAILS");
                     String s = "",MyQry="";
                     MyQry="select EMPLOYEE_ID,BANK_NAME,BANK_BRANCH_NAME,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE,Empname"+
                     " from(select EMPLOYEE_ID,BANK_NAME,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE," +
                     "Empname  from (select EMPLOYEE_ID,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE," +
                     "Empname  from (select EMPLOYEE_ID,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE" +
                     " from HRM_PAY_EMP_BANK_AC_MST) a left outer join (select EMPLOYEE_ID as empid,EMPLOYEE_INITIAL ||'.'|| EMPLOYEE_NAME as Empname " +
                     " from HRM_MST_EMPLOYEES) b on a.EMPLOYEE_ID=b.empid) c left outer join (select BANK_ID as bid,BANK_NAME from " +
                     "HRM_PAY_GLOBAL_BANK_MST) d on d.bid=c.BANK_ID) e left outer join (select BANK_BRANCH_NAME,BANK_BRANCH_ID as br_id," +
                     "BANK_ID from HRM_PAY_GLOBAL_BANK_BRANCH_MST) f on  f.br_id=e.BANK_BRANCH_ID and f.BANK_ID=e.BANK_ID";
                      s=	request.getRealPath("/Reports/EMP_BANK_ACC_DETAILS.jrxml");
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
                 response.setHeader ("Content-Disposition", "attachment;filename=\"Employee bank details.pdf\"");
                 os.write(JasperManager.printReportToPdf(jasperPrint));
                 os.close();
                 }
                 else if(output.equalsIgnoreCase("excel"))
                 {
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"Employee bank details.xls\"");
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
                      response.setHeader ("Content-Disposition", "attachment;filename=\"Employee bank details.html\"");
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
        String strCommand = "",sql,accType,payMode,dateofreq; 
        String xml="";
        int count=0,accountNo,bankName,empId,branchName;
      
        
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
        		//boolean idcheck=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
            	bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"");   
            	branchName=Integer.parseInt(request.getParameter("branchName")!=null?request.getParameter("branchName"):"");   
            	accType=request.getParameter("accType")!=null?request.getParameter("accType"):"";  
            	accountNo=Integer.parseInt(request.getParameter("accountNo")!=null?request.getParameter("accountNo"):"");  
            	payMode=request.getParameter("payMode")!=null?request.getParameter("payMode"):"";  
            	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
            	
          
            	
        	sql="insert into HRM_PAY_EMP_BANK_AC_MST (EMPLOYEE_ID,"+
    "BANK_ID,"+
    "BANK_BRANCH_ID,"     +
    "EMP_BANK_ACCOUNT_NO,"+
    "ACCOUNT_TYPE," +
    "PAYMENT_MODE,EFFECTIVE_FROM_DATE,"+   
    "UPDATED_BY_USER_ID," +
    "UPDATED_DATE," +
    "PROCESS_FLOW_ID)" +
        			"values(?,?,?,?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?)";
        System.out.println("dd"+sql);
		PreparedStatement st = connection.prepareStatement(sql);
		 st.setInt(1, empId);
		st.setInt(2, bankName);
		st.setInt(3, branchName);
		st.setInt(4, accountNo);
		st.setString(5, accType);
		st.setString(6, payMode);
		st.setString(7, dateofreq);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
		st.setString(10, "CR");
		st.executeQuery();
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 xml=xml+"<record>";
			xml=xml+"<empId>" +empId+ "</empId>";
			xml=xml+"<bankName>" +bankName+ "</bankName>";
			xml=xml+"<branchName>" +branchName+ "</branchName>";
			xml=xml+"<accountNo>" +accountNo+ "</accountNo>";
			xml=xml+"<accType>" +accType+ "</accType>";
			xml=xml+"<payMode>" +payMode+ "</payMode>";
			xml=xml+"<dateofreq>" +dateofreq+ "</dateofreq>";
			xml=xml+"</record>";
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
        	Statement st = connection.createStatement();
        sql="select EMPLOYEE_ID,BANK_NAME,BANK_BRANCH_NAME,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE,Empname,PROCESS_FLOW_ID"+
                     " from(select EMPLOYEE_ID,BANK_NAME,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE,PROCESS_FLOW_ID," +
                     "Empname  from (select EMPLOYEE_ID,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PAYMENT_MODE,EFFECTIVE_FROM_DATE,PROCESS_FLOW_ID," +
                     "Empname  from (select EMPLOYEE_ID,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PROCESS_FLOW_ID,PAYMENT_MODE,TO_CHAR(EFFECTIVE_FROM_DATE,'DD/MM/YYYY') as EFFECTIVE_FROM_DATE" +
                     " from HRM_PAY_EMP_BANK_AC_MST) a left outer join (select EMPLOYEE_ID as empid,EMPLOYEE_INITIAL ||'.'|| EMPLOYEE_NAME as Empname " +
                     " from HRM_MST_EMPLOYEES) b on a.EMPLOYEE_ID=b.empid) c left outer join (select BANK_ID as bid,BANK_NAME from " +
                     "HRM_PAY_GLOBAL_BANK_MST) d on d.bid=c.BANK_ID) e left outer join (select BANK_BRANCH_NAME,BANK_BRANCH_ID as br_id," +
                     "BANK_ID from HRM_PAY_GLOBAL_BANK_BRANCH_MST) f on  f.br_id=e.BANK_BRANCH_ID and f.BANK_ID=e.BANK_ID" ;
        				ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
		 
	
		 xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		while (result.next()) {
			
			xml=xml+"<record>";
			xml=xml+"<empId>"+result.getString("EMPLOYEE_ID")+"</empId>";
			xml=xml+"<bankName>"+result.getString("BANK_NAME")+"</bankName>";
				
			xml=xml+"<branchName>"+result.getString("BANK_BRANCH_NAME")+"</branchName>";
			xml=xml+"<accountNo>"+result.getString("EMP_BANK_ACCOUNT_NO")+"</accountNo>";
			xml=xml+"<accType>"+result.getString("ACCOUNT_TYPE")+"</accType>";
			xml=xml+"<payMode>"+result.getString("PAYMENT_MODE")+"</payMode>";
			xml=xml+"<dateofreq>"+result.getString("EFFECTIVE_FROM_DATE")+"</dateofreq>";
			xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			xml=xml+"</record>";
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
        		  dateFormat= new SimpleDateFormat("dd-MMM-yyyy");
        		  empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
              	bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"");   
              	branchName=Integer.parseInt(request.getParameter("branchName")!=null?request.getParameter("branchName"):"");   
              	accType=request.getParameter("accType")!=null?request.getParameter("accType"):"";  
              	accountNo=Integer.parseInt(request.getParameter("accountNo")!=null?request.getParameter("accountNo"):"");  
              	payMode=request.getParameter("payMode")!=null?request.getParameter("payMode"):"";  
              	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
        	sql="update HRM_PAY_EMP_BANK_AC_MST set BANK_ID=?,"+
    "BANK_BRANCH_ID=?,"     +
    "EMP_BANK_ACCOUNT_NO=?,"+
    "ACCOUNT_TYPE=?," +
    "PAYMENT_MODE=?,EFFECTIVE_FROM_DATE=to_date(?,'dd-MM-yyyy'),"+   
    "UPDATED_BY_USER_ID=?," +
    "UPDATED_DATE=?," +
    "PROCESS_FLOW_ID=? where EMPLOYEE_ID=? " ;
        System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
       
		st.setInt(1, bankName);
		st.setInt(2, branchName);
		st.setInt(3, accountNo);
		st.setString(4, accType);
		st.setString(5, payMode);
		st.setString(6, dateofreq);
		st.setString(7, updatedby);
		st.setTimestamp(8, ts);
		st.setString(9, "MD");
		 st.setInt(10, empId);
		st.executeUpdate();
		xml=xml+"<response><command>Update</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 xml=xml+"<record>";
			xml=xml+"<empId>" +empId+ "</empId>";
			xml=xml+"<bankName>" +bankName+ "</bankName>";
			xml=xml+"<branchName>" +branchName+ "</branchName>";
			xml=xml+"<accountNo>" +accountNo+ "</accountNo>";
			xml=xml+"<accType>" +accType+ "</accType>";
			xml=xml+"<payMode>" +payMode+ "</payMode>";
			xml=xml+"<dateofreq>" +dateofreq+ "</dateofreq>";
			xml=xml+"</record>";
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
              //	bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"");  
            
        	sql="delete from HRM_PAY_EMP_BANK_AC_MST where EMPLOYEE_ID='"+empId+"'" ;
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
              //	bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):""); 
            
        	sql="update  HRM_PAY_EMP_BANK_AC_MST set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID='"+empId+"'" ;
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
        else  if(strCommand.equalsIgnoreCase("branchName"))
        {

        	try{
        	 
        		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"0"); 
            
        	sql=" select BANK_BRANCH_ID,BANK_BRANCH_NAME from (select BANK_BRANCH_ID as bid,BANK_BRANCH_NAME from HRM_PAY_GLOBAL_BANK_BRANCH_MST) a"+
 " inner join (select BANK_BRANCH_ID from  HRM_PAY_LOCAL_BANK_BRANCH_MST  where BANK_ID='"+bankName+"' and PROCESS_FLOW_ID='FR') b"+
 " on a.bid=b.BANK_BRANCH_ID" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		xml=xml+"<response>";
		
		ResultSet rs=st.executeQuery(sql);
		//System.out.println( "8888"+rs.next());
		
		while(rs.next())
		{
			xml=xml+"<record>";
		//	System.out.println(sql);
		xml=xml+"<branchId>" +rs.getString("BANK_BRANCH_ID")+ "</branchId>";
		xml=xml+"<BANK_BRANCH_NAME>" +rs.getString("BANK_BRANCH_NAME")+ "</BANK_BRANCH_NAME>";
		xml=xml+"</record>";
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
