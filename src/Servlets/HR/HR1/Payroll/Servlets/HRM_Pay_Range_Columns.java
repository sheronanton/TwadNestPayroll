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

public class HRM_Pay_Range_Columns extends HttpServlet 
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
        String classcode="",classdes="",remarks="",elementid="",SHORT_NAME="";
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
	//	System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");  
        		classdes=request.getParameter("txtClassDescription");
        		remarks=request.getParameter("txtRemarks");
        		elementid=request.getParameter("ApplicableElement");
            	sql="select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where element_sub_type='ALW' and PAY_ELEMENT_ID=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, elementid);
        //		System.out.println("-------------");
        		results3=st.executeQuery();
        		while(results3.next())
        		{
        			SHORT_NAME=results3.getString("PAY_ELEMENT_SHORT_NAME");
        		}
        		st.close();
        	sql="insert into HRM_PAY_RANGE_COLUMNS_MST (CLASS_CODE,CLASS_DESC,CLASS_REMARKS,APPLICABLE_ELEMENT_ID,APPLICABLE_ELEMENT_ALIAS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_STATUS_ID)" +
        			"values(?,?,?,?,?,?,?,?)";
     //   System.out.println("dd"+sql);
		 st = connection.prepareStatement(sql);
		st.setString(1, classcode);
		st.setString(2, classdes);
		st.setString(3, remarks);
		st.setString(4, elementid);
		st.setString(5, SHORT_NAME);
		st.setString(6, updatedby);
		st.setTimestamp(7, ts);
		st.setString(8, "CR");
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        	//	System.out.println("enter get");
        	int j=0;String elementName="";
        	Statement st = connection.createStatement();
        	PreparedStatement st1 = null;
        sql="select * from HRM_PAY_RANGE_COLUMNS_MST order by Class_Code";
		ResultSet result = st.executeQuery(sql);
		xml+="<response>";
		while (result.next()) {
try{
	sql="select PAY_ELEMENT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
//	 System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	st1.setString(1, result.getString("APPLICABLE_ELEMENT_ID"));
	ResultSet result1 = st1.executeQuery();
	if(result1.next()) {
		elementName=result1.getString("PAY_ELEMENT_NAME");
	}
}catch (Exception e) {
	e.printStackTrace();
}
				j++;
				// html=html+"<tr ><td ><a HREF='javascript:void(0)' " +
				// "onclick='javascript:window.open('status_report_popup.jsp?&"+s1.replace("'","")+"')'>"+result.getString("designation")+"</a></td>";
//				if(result.getString("PROCESS_FLOW_STATUS_ID")=="FR"){
//					xml = xml
//					+ "<tr><td align=left></td>";			
//				}
//				else{
//				xml = xml
//						+ "<tr><td align=left><a href='javascript:viewDetails("+j+ ");'>Edit"
//						
//						+ "</a><input type=hidden id=id"+j
//						+ " name=name" + j + " value=txtClassCode=" + result.getString("CLASS_CODE")+"&txtClassDescription="
//						+ result.getString("CLASS_DESC")+"&txtRemarks="+result.getString("CLASS_REMARKS")+"&ApplicableElement="+result.getString("APPLICABLE_ELEMENT_ID")+" /></td><td align=left>"+result.getString("CLASS_CODE") +"</td>";
//				}
//				xml = xml + "<td align=left>"
//						+ result.getString("CLASS_DESC") + "</td>" +
//								"<td align=left>"
//						+ result.getString("CLASS_REMARKS") + "</td>" +
//								"<td align=left>"
//						+ elementName + "</td></tr>";
//			
			count++;
			
			xml+="<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_STATUS_ID")+"</PROCESS_FLOW_STATUS_ID>"
			+"<CLASS_CODE>"+result.getString("CLASS_CODE")+"</CLASS_CODE>"
			+"<CLASS_DESC>"+result.getString("CLASS_DESC")+"</CLASS_DESC>"
			+"<CLASS_REMARKS>"+result.getString("CLASS_REMARKS")+"</CLASS_REMARKS>"
			+"<elementName>"+elementName+"</elementName>";
		}
		System.out.println("j value"+j +sql);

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
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");  
        		classdes=request.getParameter("txtClassDescription");
        		remarks=request.getParameter("txtRemarks");
        		elementid=request.getParameter("ApplicableElement");
            	sql="select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, elementid);
        	//	System.out.println("-------------");
        		results3=st.executeQuery();
        		while(results3.next())
        		{
        			SHORT_NAME=results3.getString("PAY_ELEMENT_SHORT_NAME");
        		}
        		st.close();
        sql="update HRM_PAY_RANGE_COLUMNS_MST set CLASS_DESC=?,CLASS_REMARKS=?,APPLICABLE_ELEMENT_ID=?,APPLICABLE_ELEMENT_ALIAS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='MD' where CLASS_CODE=?" ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, classdes);
		st.setString(2, remarks);
		st.setString(3, elementid);
		st.setString(4, SHORT_NAME);
		st.setString(5, updatedby);
		st.setTimestamp(6, ts);
		st.setString(7, classcode);
		st.executeQuery();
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
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");            
        	sql="delete from HRM_PAY_RANGE_COLUMNS_MST where CLASS_CODE='"+classcode+"'" ;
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
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");            
        	sql="select * from HRM_PAY_RANGE_COLUMNS_MST where CLASS_CODE='"+classcode+"'" ;
   //     System.out.println(sql);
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
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");  
        		classdes=request.getParameter("txtClassDescription");
        		remarks=request.getParameter("txtRemarks");
        		elementid=request.getParameter("ApplicableElement");
            	sql="select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, elementid);
        //		System.out.println("-------------");
        		results3=st.executeQuery();
        		while(results3.next())
        		{
        			SHORT_NAME=results3.getString("PAY_ELEMENT_SHORT_NAME");
        		}
        		st.close();
        sql="update HRM_PAY_RANGE_COLUMNS_MST set CLASS_DESC=?,CLASS_REMARKS=?,APPLICABLE_ELEMENT_ID=?,APPLICABLE_ELEMENT_ALIAS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='FR' where CLASS_CODE=?" ;
     //   System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, classdes);
		st.setString(2, remarks);
		st.setString(3, elementid);
		st.setString(4, SHORT_NAME);
		st.setString(5, updatedby);
		st.setTimestamp(6, ts);
		st.setString(7, classcode);
		st.executeQuery();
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
        		classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        		classcode=classcode.replaceAll(" ", "");  
        	sql="Select Class_Code,Class_Desc,Class_Remarks,Applicable_Element_Id,Process_Flow_Status_Id,Element_Sub_Type,Pay_Element_Type_Id From" +
        			"(Select * From Hrm_Pay_Range_Columns_Mst where CLASS_CODE='"+classcode+"' )A Left Outer Join (Select Pay_Element_Id,Pay_Element_Type_Id,Element_Sub_Type From Hrm_Pay_Elements_Mst)B On B.Pay_Element_Id=A.Applicable_Element_Id";
     //   System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			 xml="<response><status>success</status><value>no</value><txtClassCode>"+result.getString("CLASS_CODE")+"</txtClassCode>" +
			 		"<txtClassDescription>"+result.getString("CLASS_DESC")+"</txtClassDescription>" +
			 				"<txtRemarks>"+result.getString("CLASS_REMARKS")+"</txtRemarks>" +
			 				"<ApplicableElement>"+result.getString("APPLICABLE_ELEMENT_ID")+"</ApplicableElement>" +
			 				"<Pay_Element_Id>"+result.getString("Element_Sub_Type")+"</Pay_Element_Id>" +
			 				"<Pay_Element_Type_Id>"+result.getString("Pay_Element_Type_Id")+"</Pay_Element_Type_Id>" +
			 				"<ProcessFlow>"+result.getString("PROCESS_FLOW_STATUS_ID")+"</ProcessFlow></response>";
		}
		
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
    if(strCommand.equalsIgnoreCase("EleName"))
    {
    	 System.out.println("EleName ?????????????");
    try{
    String txtPayEleType=request.getParameter("txtPayEleType");
    sql="Select Bbb.Pay_Element_Id as Pay_Element_Id,Bbb.Pay_Element_Name as Pay_Element_Name from( Select Pay_Element_Name,Aa.Pay_Element_Id From(" +
    		"Select Pay_Element_Id From Hrm_Pay_Element_Config_Mst Where Category_Type='RB' And Process_Flow_Id='FR')Aa Left Outer Join" +
    		"(Select Pay_Element_Name,Pay_Element_Id From Hrm_Pay_Elements_Mst" +
    		")Bb On Bb.Pay_Element_Id=Aa.Pay_Element_Id)Aaa Inner Join( " +
    		"Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst Where Element_Sub_Type='"+txtPayEleType+"' And Process_Flow_Id='FR' " +
    				")Bbb On Bbb.Pay_Element_Id=Aaa.Pay_Element_Id" ;
    
    System.out.println(sql);
    ResultSet rs=null;
	Statement st = connection.createStatement();
	rs=st.executeQuery(sql);
	xml="<response><status>success</status>";
	while(rs.next())
	{
	 xml+="<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID><PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
	}
	xml+="</response>";
}
    	catch (Exception e) {
    		xml="<response><status>failure</status></response>";
    		e.printStackTrace();
		}
    }
    /*     if(strCommand.equalsIgnoreCase("checkvalidGPF"))
        {
        	int count1=0;
        	try{
        	gpfno = request.getParameter("gpfno")!=null?request.getParameter("gpfno").trim():""; 
        gpfno=gpfno.replaceAll(" ", "");
        	sql="select designation,OFFICE_NAME from (select OFFICE_ID,designation from (select DESIGNATION_ID,OFFICE_ID from HRM_EMP_CURRENT_POSTING " +
        			"where EMPLOYEE_ID='"+gpfno+"' and EMPLOYEE_STATUS_ID not in ('SAN','DTH','VRS','DIS')) a left outer join " +
        					"( select DESIGNATION_ID as id1, designation from hrm_mst_designations) b on a.DESIGNATION_ID=b.id1) c " +
        					"left outer join (select OFFICE_ID,OFFICE_NAME from COM_MST_OFFICES) d on c.OFFICE_ID=d.OFFICE_ID " ;
            System.out.println("enter validgpf check"+sql);
    		Statement st = connection.createStatement();
    		ResultSet result=st.executeQuery(sql);
    		while(result.next())
    		{
    			 xml="<response><status>success</status><value>checkvalidGPF</value><gpfno>"+gpfno+"</gpfno>" +
    			 		"<designation>"+result.getString("designation")+"</designation>" +
    			 				"<OFFICE_NAME>"+result.getString("OFFICE_NAME")+"</OFFICE_NAME></response>";
    			 count1++;
    		}
    		if(count1==0)
    		{
    			xml="<response><status>success</status><value>checkvalidGPFFailure</value></response>";
    		}
            	}
            	catch (Exception e) {
            		xml="<response><status>failure</status></response>";
            		e.printStackTrace();
    			}
        }*/
    
 /*   if(strCommand.equalsIgnoreCase("report")){
    	try{
    		Map parameters = new HashMap();
    		String s = "",MyQry="",output="";
    		MyQry="Select Class_Code,Class_Desc,Class_Remarks,Pay_Element_Name From (Select Class_Code,Class_Desc,Class_Remarks,Applicable_Element_Id,Applicable_Element_Alias From Hrm_Pay_Range_Columns_Mst " +
    				")A Left Outer Join " +
    				"( " +
    				"Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst " +
    				")B On A.Applicable_Element_Id=B.Pay_Element_Id ";
    		s=request.getRealPath("/Reports/HRM_Pay_Range_Columns.jrxml");
    		output=request.getParameter("output");
    	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
    	 xml="<response><status>success</status><value>report</value></response>";
    	
    	//System.out.println("After");
            System.out.println(MyQry);
    	JRDesignQuery query=new JRDesignQuery();
    	query.setText(MyQry);
    	jasperDesign.setQuery(query);
    	
    	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
    	
    	//
    	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
    	// OutputStream os=response.getOutputStream();
    	//ByteOutputStream bout=new ByteOutputStream();
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
    	//response.setContentType("application/vnd.ms-excel");
    	if(output.equalsIgnoreCase("pdf"))
    	{
    		OutputStream os=response.getOutputStream();
    	response.setContentType("application/pdf");
    	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Columns.pdf\"");
    	os.write(JasperManager.printReportToPdf(jasperPrint));
    	os.close();
    	}
    	else if(output.equalsIgnoreCase("excel"))
    	{
    		response.setContentType("application/vnd.ms-excel");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Columns.xls\"");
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
    			//byte[] buf=bout.getBytes();
    			//os.write(buf);
    		    os.close();
    		}
    	}
    	catch(Exception e)
    	{
    		xml="<response><status>failure</status></response>";
    		e.printStackTrace();
    	}
    }*/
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
             		MyQry="Select Class_Code,Class_Desc,Class_Remarks,Pay_Element_Name From (Select Class_Code,Class_Desc,Class_Remarks,Applicable_Element_Id,Applicable_Element_Alias From Hrm_Pay_Range_Columns_Mst " +
             				")A Left Outer Join " +
             				"( " +
             				"Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst " +
             				")B On A.Applicable_Element_Id=B.Pay_Element_Id order by Class_Code ";
             		s=request.getRealPath("/Reports/HRM_Pay_Range_Columns.jrxml");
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Columns.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Columns.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Columns.html\"");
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
