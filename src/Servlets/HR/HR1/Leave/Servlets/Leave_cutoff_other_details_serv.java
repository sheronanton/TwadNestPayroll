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

import Servlets.HR.HR1.Payroll.Model.CommonModel;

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

public class Leave_cutoff_other_details_serv extends HttpServlet 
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
    	System.out.println("java");
    	 Connection connection=null;
         Statement statement=null;         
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
        String txtEmployeeid="",cod="",last_surrender_dt="",last_date_of_el_credit="",last_service_verified_dt="";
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
        	try
        	{
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");  
        		cod=request.getParameter("cod");
        		last_surrender_dt=request.getParameter("last_surrender_dt");
        		last_date_of_el_credit=request.getParameter("last_date_of_el_credit");
        		last_service_verified_dt=request.getParameter("last_service_verified_dt");
        		
        		 
        			sql="insert into HRM_LEAVE_CUTOFF_CFG(EMPLOYEE_ID,CUTOFF_DATE,LAST_SURRENDER_DATE,LAST_EL_CREDITED_DATE,LAST_SR_VERIFIED_DATE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)" +
        			"values(?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),?)";
           
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, txtEmployeeid);
		st.setString(2, cod);
		st.setString(3, last_surrender_dt);
		st.setString(4, last_date_of_el_credit);
		st.setString(5, last_service_verified_dt);
		st.setString(6, updatedby);		
		st.setString(7, "CR");
	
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
        
        
        if (strCommand.equalsIgnoreCase("Get")) 
        {
			try 
			{
				System.out.println("enter get");
				int j = 0;
				Statement st = connection.createStatement();    
	        	PreparedStatement st1 = null;
			sql="select employee_id,to_char(CUTOFF_DATE,'dd/mm/yyyy')as CUTOFF_DATE,to_char(LAST_SURRENDER_DATE,'dd/mm/yyyy')as LAST_SURRENDER_DATE,to_char(LAST_EL_CREDITED_DATE,'dd/mm/yyyy')as LAST_EL_CREDITED_DATE,to_char(LAST_SR_VERIFIED_DATE,'dd/mm/yyyy')as LAST_SR_VERIFIED_DATE,PROCESS_FLOW_ID from HRM_LEAVE_CUTOFF_CFG order by EMPLOYEE_ID";



				 ResultSet result = st.executeQuery(sql);
				xml += "<response>";
				while (result.next()) 
				{
					try {

						cod  = result.getString("CUTOFF_DATE");
					

						last_surrender_dt = result
								.getString("LAST_SURRENDER_DATE");
					
						
						last_date_of_el_credit = result
								.getString("LAST_EL_CREDITED_DATE");
						
						  last_service_verified_dt= result
						 .getString("LAST_SR_VERIFIED_DATE");
				        
					
						

					} catch (Exception e) 
					{
						e.printStackTrace();
					}

					j++;
					
					count++;

					xml += 	"<EMPLOYEE_ID>"+result.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>" +
			 		"<CUTOFF_DATE>"+cod+"</CUTOFF_DATE>" +
			 		"<LAST_SURRENDER_DATE>"+last_surrender_dt+"</LAST_SURRENDER_DATE>" +
			 		"<LAST_EL_CREDITED_DATE>"+last_date_of_el_credit+"</LAST_EL_CREDITED_DATE>" +	
			 		"<LAST_SR_VERIFIED_DATE>"+last_service_verified_dt+"</LAST_SR_VERIFIED_DATE>" +	
			 		"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				}
				System.out.println("j value" + j + sql);

				if (count == 0) 
				{

					xml += "<status>Nodata</status>";
				} else 
				{
					xml += "<status>success</status>";
				}
				xml += "</response>";
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
  
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try
        	{
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");  
        		cod=request.getParameter("cod");
        		last_surrender_dt=request.getParameter("last_surrender_dt");
        		last_date_of_el_credit=request.getParameter("last_date_of_el_credit");
        		last_service_verified_dt=request.getParameter("last_service_verified_dt");
        		
        		
        		/*java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = cod;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(cod.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = last_surrender_dt;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(last_surrender_dt.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = last_date_of_el_credit;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(last_date_of_el_credit.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);
				
				java.sql.Date f4 = null;
				System.out.println("before converting date");
				String dateString4 = last_service_verified_dt;
				SimpleDateFormat dateFormat4 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d4;
				d4 = dateFormat4.parse(last_service_verified_dt.trim());
				dateFormat4.applyPattern("yyyy-MM-dd");
				dateString4 = dateFormat4.format(d4);
				f4 = java.sql.Date.valueOf(dateString4);
				System.out.println(f4);*/
        		System.out.println("builddd");
            	
        sql="update HRM_LEAVE_CUTOFF_CFG set CUTOFF_DATE=to_date(?,'dd/mm/yyyy'),LAST_SURRENDER_DATE=to_date(?,'dd/mm/yyyy'),LAST_EL_CREDITED_DATE=to_date(?,'dd/mm/yyyy'),LAST_SR_VERIFIED_DATE=to_date(?,'dd/mm/yyyy'),UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=?" ;
        PreparedStatement st = connection.prepareStatement(sql);     	
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, cod);
		st.setString(2, last_surrender_dt);
		st.setString(3, last_date_of_el_credit);
		st.setString(4, last_service_verified_dt);
		st.setString(5, updatedby);		
		st.setString(6, txtEmployeeid);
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
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");           
        	sql="delete from HRM_LEAVE_CUTOFF_CFG where EMPLOYEE_ID='"+txtEmployeeid+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try
        	{
        		//CommonModel commonModel = new CommonModel();
        		//java.sql.Date dat = commonModel.date_convertion(request.getParameter("cod"));
        		//System.out.println("dat check "+dat);
        		
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");  
        		cod=request.getParameter("cod");
        		last_surrender_dt=request.getParameter("last_surrender_dt");
        		last_date_of_el_credit=request.getParameter("last_date_of_el_credit");
        		last_service_verified_dt=request.getParameter("last_service_verified_dt");
        		
        		
        		java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = cod;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(cod.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = last_surrender_dt;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d2;
				d2 = dateFormat2.parse(last_surrender_dt.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);

				System.out.println(f2);

				java.sql.Date f3 = null;
				System.out.println("before converting date");
				String dateString3 = last_date_of_el_credit;
				SimpleDateFormat dateFormat3 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d3;
				d3 = dateFormat3.parse(last_date_of_el_credit.trim());
				dateFormat3.applyPattern("yyyy-MM-dd");
				dateString3 = dateFormat3.format(d3);
				f3 = java.sql.Date.valueOf(dateString3);
				System.out.println(f3);
				
				java.sql.Date f4 = null;
				System.out.println("before converting date");
				String dateString4 = last_service_verified_dt;
				SimpleDateFormat dateFormat4 = new SimpleDateFormat(
						"dd/MM/yyyy");
				java.util.Date d4;
				d4 = dateFormat4.parse(last_service_verified_dt.trim());
				dateFormat4.applyPattern("yyyy-MM-dd");
				dateString4 = dateFormat4.format(d4);
				f4 = java.sql.Date.valueOf(dateString4);
				System.out.println(f4);
            	
        sql="update HRM_LEAVE_CUTOFF_CFG set CUTOFF_DATE=?,LAST_SURRENDER_DATE=?,LAST_EL_CREDITED_DATE=?,LAST_SR_VERIFIED_DATE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where EMPLOYEE_ID=?" ;
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
       
		st.setDate(1, f1);
		st.setDate(2, f2);
		st.setDate(3, f3);
		st.setDate(4, f4);
		st.setString(5, updatedby);		
		st.setString(6, txtEmployeeid);
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("Check"))
        {
        	try
        	{
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");  
        	sql="select * from HRM_LEAVE_CUTOFF_CFG where EMPLOYEE_ID='"+txtEmployeeid+"'" ;
   //     System.out.println(sql);
         ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		 xml="<response><status>success</status><value>existing</value></response>";
		}
		else
		{
			xml="<response><status>success</status><value>Notexisting</value></response>";
		}
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        
 
        
        
      /*else if (strCommand.equalsIgnoreCase("getofficedate"))
		{
    		
			String office_cutoff = request.getParameter("office_cutoff");
			sql="select DATE_OF_IMPLEMENT from HRM_LEAVE_ORGN_CFG where OFFICE_ID='"+office_cutoff+"'";
    System.out.println("getofficedate");
			try
			{
				Statement sttt2 = connection.createStatement();
				ResultSet emprsss = sttt2.executeQuery(sql);

				//stt2.executeQuery(sql);
				xml = "<response><command>getofficedate</command>";
				xml=xml+"<status>success</status>";

				if (emprsss.next()) 
				{

					xml += "<DATE_OF_IMPLEMENT>" + emprsss.getString("DATE_OF_IMPLEMENT")+ "</DATE_OF_IMPLEMENT> ";

				}
				//xml=xml+"</response>";
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response><command>getofficedate</command><status>failure</status></response>";
			}
		

		xml=xml+"</response>";
		System.out.println(xml);
		}*/
       
        
        
    if(strCommand.equalsIgnoreCase("edit"))
        {
        	try
        	{
        		txtEmployeeid = request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid").trim():""; 
        		txtEmployeeid=txtEmployeeid.replaceAll(" ", "");  
        	sql="select * from HRM_LEAVE_CUTOFF_CFG where EMPLOYEE_ID='"+txtEmployeeid+"'";
        System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			
			java.sql.Date DateOfFormation1 = result.getDate("CUTOFF_DATE");
			java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
			cod = sdf1.format(DateOfFormation1);
			

			java.sql.Date DateOfFormation2 = result
					.getDate("LAST_SURRENDER_DATE");
			java.text.SimpleDateFormat sdf2 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
			last_surrender_dt = sdf2.format(DateOfFormation2);

			
			java.sql.Date DateOfFormation3 = result
					.getDate("LAST_EL_CREDITED_DATE");
			java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
			last_date_of_el_credit = sdf3.format(DateOfFormation3);
			
			  java.sql.Date DateOfFormation4 = result
			 .getDate("LAST_SR_VERIFIED_DATE");
	          java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
			"dd/MM/yyyy");
	         last_service_verified_dt = sdf4.format(DateOfFormation4);
			
			
			 xml="<response><status>success</status><value>no</value>" +
			 		"<txtEmployeeid>"+result.getString("EMPLOYEE_ID")+"</txtEmployeeid>" +
			 		"<cod>"+cod+"</cod>" +
			 		"<last_surrender_dt>"+last_surrender_dt+"</last_surrender_dt>" +
			 		"<last_date_of_el_credit>"+last_date_of_el_credit+"</last_date_of_el_credit>" +	
			 		"<last_service_verified_dt>"+last_service_verified_dt+"</last_service_verified_dt>" +	
			 		"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow></response>";
		}
		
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
             		MyQry="SELECT * " +
								"FROM " +
								"  (SELECT EMPLOYEE_ID, " +
								"    TO_CHAR(CUTOFF_DATE,'dd/mm/yyyy')           AS CUTOFF_DATE, " +
								"    TO_CHAR(LAST_SURRENDER_DATE,'dd/mm/yyyy')   AS last_surrender_date, " +
								"    TO_CHAR(LAST_EL_CREDITED_DATE,'dd/mm/yyyy') AS last_el_credited_date, " +
								"    TO_CHAR(LAST_SR_VERIFIED_DATE,'dd/mm/yyyy') AS last_sr_verified_date " +
								"  FROM HRM_LEAVE_CUTOFF_CFG " +
								"  ) aa " +
								"LEFT OUTER JOIN " +
								"  ( SELECT employee_id,employee_name||'.'||employee_initial as emp_name FROM hrm_mst_employees " +
								"  ) bb " +
								"ON aa.EMPLOYEE_ID=bb.EMPLOYEE_ID " +
								"LEFT OUTER JOIN " +
								"  (SELECT employee_id AS emp_id, " +
								"    designation_id, " +
								"    office_id " +
								"  FROM HRM_EMP_CURRENT_POSTING " +
								"  ) cc " +
								"ON bb.employee_id=cc.emp_id " +
								"LEFT OUTER JOIN " +
								"  (SELECT designation_id AS des_id ,designation FROM hrm_mst_designations " +
								"  ) d " +
								"ON d.des_id=cc.designation_id order by aa.employee_id";
             		
             		s=request.getRealPath("/WEB-INF/ReportSrc/Leave_cutoff_other.jrxml");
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.html\"");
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
