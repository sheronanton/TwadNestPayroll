package Servlets.HR.HR1.Payroll.Reports;


import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;


public class pay_bill_details_sup extends HttpServlet {
        /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

		private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
   String sub_type="";
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         Statement statement=null;    
         ResultSet result=null;
         ResultSet results3=null;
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
        String paygroupid="",offid="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        	//	System.out.println("enter get");
        		paygroupid=request.getParameter("paygroup");
        		offid=request.getParameter("txtOffId");
        	Statement st = connection.createStatement();
        sql="Select  Pay_Bill_Subgroup_Id, Pay_Bill_Sub_Group_Desc, Pay_Bill_Subgroup_Short_Desc From  " +
        		"Hrm_Pay_Bill_Subgroup_Mst Where Pay_Bill_Group_Id='"+paygroupid+"'  And Office_Id='"+offid+"' ";
        System.out.println("sql "+sql);
		ResultSet result1 = st.executeQuery(sql);
		xml+="<response>";
		while (result1.next()) {
			count++;
			xml+="<Pay_Bill_Subgroups>";
			xml+="<Pay_Bill_Subgroup_Id>"+result1.getString("Pay_Bill_Subgroup_Id")+"</Pay_Bill_Subgroup_Id>"
			+"<Pay_Bill_Sub_Group_Desc>"+result1.getString("Pay_Bill_Sub_Group_Desc")+"</Pay_Bill_Sub_Group_Desc>";
			xml+="</Pay_Bill_Subgroups>";
		}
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
        else if(strCommand.equalsIgnoreCase("pro_status"))
		{
			
			System.out.println("without using details if");
			xml="";
			xml+="<response><command>pro_status</command>";
			try
			{
			
			int processid=Integer.parseInt(request.getParameter("processid"));
						
			
			String sql2="SELECT PAYBILL_PROC_REQUIRED FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE PAY_PROCESS_ID    ="+processid+" " ;
				
				
			Statement st = connection.createStatement();  
			System.out.println("query"+sql2);
			result =null;
			 result = st.executeQuery(sql2);
			int exist=0;
			while(result.next()) {
				exist=1;
				
				
				   xml+="<pay>" +
				   		"<PAYBILL_PROC_REQUIRED>"+result.getString("PAYBILL_PROC_REQUIRED")+"</PAYBILL_PROC_REQUIRED></pay>";
			}
			if(exist==1)
			 xml+="<status>success</status>";
			else
				xml+="<status>notexist</status>";
			result.close();
			st.close();
			}
			catch(Exception e)
			{
				System.out.println("exception"+e);
				xml+="<status>failure</status>";
			}
			xml+="</response>";
		}

        else if(strCommand.equalsIgnoreCase("process"))
		{
			
			System.out.println("without using details if");
			xml="";
			xml+="<response><command>PAY_PROCESS_ID</command>";
			try
			{
			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
			int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String pay_group_id=request.getParameter("pay_group_id");
			System.out.println(unit_code+acc_off_id+acc_off_id);				
			System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
			String sql2="SELECT PAY_PROCESS_ID, " 
				+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
				+" WHERE ACCOUNTING_UNIT_ID    ="+unit_code+" " 
				+"AND ACCOUNTING_FOR_OFFICE_ID="+acc_off_id+" " 
				+"AND PAY_PROCESS_YEAR        ="+syear+" " 
				+"AND PAY_PROCESS_MONTH       ="+smonth+""				
				+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'" +
						" and BILL_TYPE_ID='SUP' and SUPPLEMENT_TYPE_ID='1' ";
				
			Statement st = connection.createStatement();  
			System.out.println("query"+sql2);
			result =null;
			 result = st.executeQuery(sql2);
			int exist=0;
			while(result.next()) {
				exist=1;
				   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
				   		"<PAY_PROCESS_DESC>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
			}
			if(exist==1)
			 xml+="<status>success</status>";
			else
				xml+="<status>notexist</status>";
			result.close();
			st.close();
			}
			catch(Exception e)
			{
				System.out.println("exception"+e);
				xml+="<status>failure</status>";
			}
			xml+="</response>";
		}
        
        else if(strCommand.equalsIgnoreCase("ex_gratia"))
  		{
  			
  			System.out.println("without using details if");
  			xml="";
  			xml+="<response><command>PAY_PROCESS_ID</command>";
  			try
  			{
  			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
  			int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
  			int syear=Integer.parseInt(request.getParameter("syear"));
  			int smonth=Integer.parseInt(request.getParameter("smonth"));
  			String pay_group_id=request.getParameter("pay_group_id");
  			System.out.println(unit_code+acc_off_id+acc_off_id);				
  			System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
  			String sql2="SELECT PAY_PROCESS_ID, " 
  				+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
  				+" WHERE ACCOUNTING_UNIT_ID    ="+unit_code+" " 
  				+"AND ACCOUNTING_FOR_OFFICE_ID="+acc_off_id+" " 
  				+"AND PAY_PROCESS_YEAR        ="+syear+" " 
  				+"AND PAY_PROCESS_MONTH       ="+smonth+""				
  				+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'" +
  						" and BILL_TYPE_ID='SUP' and SUPPLEMENT_TYPE_ID='7' ";
  				
  			Statement st = connection.createStatement();  
  			System.out.println("query"+sql2);
  			result =null;
  			 result = st.executeQuery(sql2);
  			int exist=0;
  			while(result.next()) {
  				exist=1;
  				   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
  				   		"<PAY_PROCESS_DESC>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
  			}
  			if(exist==1)
  			 xml+="<status>success</status>";
  			else
  				xml+="<status>notexist</status>";
  			result.close();
  			st.close();
  			}
  			catch(Exception e)
  			{
  				System.out.println("exception"+e);
  				xml+="<status>failure</status>";
  			}
  			xml+="</response>";
  		}
        else if(strCommand.equalsIgnoreCase("process_bonus"))
  		{
  			
  			System.out.println("without using details if");
  			xml="";
  			xml+="<response><command>PAY_PROCESS_ID</command>";
  			try
  			{
  			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
  			int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
  			int syear=Integer.parseInt(request.getParameter("syear"));
  			int smonth=Integer.parseInt(request.getParameter("smonth"));
  			String pay_group_id=request.getParameter("pay_group_id");
  			System.out.println(unit_code+acc_off_id+acc_off_id);				
  			System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
  			String sql2="SELECT PAY_PROCESS_ID, " 
  				+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
  				+" WHERE ACCOUNTING_UNIT_ID    ="+unit_code+" " 
  				+"AND ACCOUNTING_FOR_OFFICE_ID="+acc_off_id+" " 
  				+"AND PAY_PROCESS_YEAR        ="+syear+" " 
  				+"AND PAY_PROCESS_MONTH       ="+smonth+""				
  				+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'" +
  						" and BILL_TYPE_ID='SUP' and SUPPLEMENT_TYPE_ID='6' ";
  				
  			Statement st = connection.createStatement();  
  			System.out.println("query"+sql2);
  			result =null;
  			 result = st.executeQuery(sql2);
  			int exist=0;
  			while(result.next()) {
  				exist=1;
  				   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
  				   		"<PAY_PROCESS_DESC>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
  			}
  			if(exist==1)
  			 xml+="<status>success</status>";
  			else
  				xml+="<status>notexist</status>";
  			result.close();
  			st.close();
  			}
  			catch(Exception e)
  			{
  				System.out.println("exception"+e);
  				xml+="<status>failure</status>";
  			}
  			xml+="</response>";
  		}
          
        else if(strCommand.equalsIgnoreCase("emp"))
		{
			
			System.out.println("without using details if");
			xml="";
			xml+="<response><command>employee</command>";
			try
			{
			
			int pro_id=Integer.parseInt(request.getParameter("pro_id"));
			
		
			String sql2="select employee_id from HRM_PAY_REG_BILL_PROC_INCLSN where PAY_PROCESS_ID="+pro_id;
				
			Statement st = connection.createStatement();  
			System.out.println("query"+sql2);
			result =null;
			 result = st.executeQuery(sql2);
			int exist=0;
			while(result.next()) {
				exist=1;
				   xml+="<pay><employee_id>"+result.getInt("employee_id")+"</employee_id></pay>";
			}
			if(exist==1)
			 xml+="<status>success</status>";
			else
				xml+="<status>notexist</status>";
			result.close();
			st.close();
			}
			catch(Exception e)
			{
				System.out.println("exception"+e);
				xml+="<status>failure</status>";
			}
			xml+="</response>";
		}
        
    	else if(strCommand.equalsIgnoreCase("getdetails"))
		{
			
			System.out.println("without using details if");
			xml="";
			xml+="<response><command>PAY_PROCESS_ID</command>";
			try
			{
			int unit_code=Integer.parseInt(request.getParameter("unit_code"));
			int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
			int syear=Integer.parseInt(request.getParameter("syear"));
			int smonth=Integer.parseInt(request.getParameter("smonth"));
			String pay_group_id=request.getParameter("pay_group_id");
			System.out.println(unit_code+acc_off_id+acc_off_id);				
			System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
			String sql2="SELECT PAY_PROCESS_ID, " 
				+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
				+" WHERE ACCOUNTING_UNIT_ID    ='"+unit_code+"' " 
				+"AND ACCOUNTING_FOR_OFFICE_ID='"+acc_off_id+"' " 
				+"AND PAY_PROCESS_YEAR        ='"+syear+"' " 
				+"AND PAY_PROCESS_MONTH       ='"+smonth+"'"
				+"AND PAY_PROCESS_MONTH       ='"+smonth+"'"
				+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'";
				
			Statement st = connection.createStatement();  
			System.out.println("query"+sql2);
			result =null;
			 result = st.executeQuery(sql2);
			int exist=0;
			while(result.next()) {
				exist=1;
				   xml+="<pay><PAY_PROCESS_ID>"+result.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
				   		"<PAY_PROCESS_DESC>"+result.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
			}
			if(exist==1)
			 xml+="<status>success</status>";
			else
				xml+="<status>notexist</status>";
			result.close();
			st.close();
			}
			catch(Exception e)
			{
				System.out.println("exception"+e);
				xml+="<status>failure</status>";
			}
			xml+="</response>";
		}
        
        
        
        

        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
   	 Connection connection=null;
   	 PreparedStatement ps=null;
   	 ResultSet res=null;
   	 String col="";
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
     File reportFile=null,path=null,path1=null,path2=null;
     String rtype= request.getParameter("cmbReportType");
   try 
     { 
	   String output="",txtOffId="",
       month_name="",
       paygroup="",paysubgroup=""; 
	   int salmonth = 0,salyear=0,acc_unit_id=0,acc_office_code=0,pay_process_id=0;
       String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		
       try {
    	   rtype=request.getParameter("output");
           txtOffId=request.getParameter("txtOffId");
           salmonth=Integer.parseInt(request.getParameter("eff_month"));
           salyear=Integer.parseInt(request.getParameter("eff_year"));
           acc_office_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			acc_unit_id = Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			paygroup=request.getParameter("pay_bill_group_id");
			paysubgroup=request.getParameter("pay_bill_subgroup_id");
		    month_name=monthNames[salmonth-1];
		    pay_process_id=Integer.parseInt(request.getParameter("pro_id"));
		    col=request.getParameter("color");
		    System.out.println(paysubgroup);
		    if(paysubgroup.equalsIgnoreCase("null")){
		    	ps=connection.prepareStatement("Select  Pay_Bill_Subgroup_Id, Pay_Bill_Sub_Group_Desc, Pay_Bill_Subgroup_Short_Desc From  " +
        		" Hrm_Pay_Bill_Subgroup_Mst Where Pay_Bill_Group_Id=?  And Office_Id=?");
		    	ps.setString(1, paygroup);
		    	ps.setInt(2, Integer.parseInt(txtOffId));
		    	res=ps.executeQuery();
		    	paysubgroup="";
		    	while(res.next()){
		    		paysubgroup=paysubgroup+"'"+res.getString("Pay_Bill_Subgroup_Id")+"',";
		    		
		    	}
		    	paysubgroup=paysubgroup.substring(0,paysubgroup.length()-1);
		    	System.out.println(paysubgroup);
		    }
		    else
		    {
		    	paysubgroup="'"+paysubgroup+"'";
		    }
       }                
       catch(Exception e) {
           System.out.println("Exception in assigning..."+e);	
       }
       
			String reportsDirPath = request.getRealPath("/WEB-INF/ReportSrc/");
			
            System.out.println("report path"+ reportsDirPath);
            String s1=reportsDirPath+"/";

            System.out.println("Color type= "+col);
          // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/pay_bill_rep_home.jasper"));
       if(col.equalsIgnoreCase("C"))
            reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/pay_bill_rep_subgroup_wise_mst_sup_col.jasper"));
       else
    	   reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/pay_bill_rep_subgroup_wise_mst_sup.jasper"));
           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           if (!reportFile.exists())
           {
               System.out.println("does not exsist");
               throw new JRRuntimeException("File J not found. The report design must be compiled first.");
           }
           System.out.println(JRLoader.loadObject(reportFile.getPath()));
           JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
           Map map=new HashMap();
           map.put("month",salmonth);
           map.put("year",salyear);
           map.put("unit_id",acc_unit_id);
           map.put("office_id",acc_office_code);
           map.put("SUBREPORT_DIR",s1);
           map.put("pay_group", paygroup);
           map.put("pay_bill_sub",paysubgroup);
          // map.put("pay_sub",paysubgroup);
           map.put("month_word", month_name);
           map.put("pay_process_id", pay_process_id);
                         
          
           JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);    
           if (rtype.equalsIgnoreCase("HTML"))   
            {
                    response.setContentType("text/html");
                    response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillReport.html\"");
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
            {           	  
           	  byte buf[] =
                       	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                       response.setContentType("application/pdf");
                       response.setContentLength(buf.length);
                       response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillReport.pdf\"");
                       OutputStream out = response.getOutputStream();
                       out.write(buf, 0, buf.length);
                       out.close();
            }
            else if (rtype.equalsIgnoreCase("EXCEL"))   
            {
                     
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"PayBillReport.xls\"");
                     JRXlsExporter exporterXLS = new JRXlsExporter(); 
                     exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint); 
                     ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
                     exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
                     exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE); 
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
       
        } catch (Exception ex) 
        {
            String connectMsg = 
            "Could not create the report " + ex.getMessage() + " " + 
            ex.getLocalizedMessage();
            System.out.println(connectMsg);
       }
}
}
