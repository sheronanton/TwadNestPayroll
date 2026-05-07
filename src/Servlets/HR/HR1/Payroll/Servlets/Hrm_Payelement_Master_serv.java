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

public class Hrm_Payelement_Master_serv extends HttpServlet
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
    	     //  System.out.println("databse connection error");
		return;
		}
    	
        int count=0;
        //String classcode="",txtCellValue="",txtPayCode="";
        String txtPayeleid="",txtPayelename="",txtPayeleshortname="",txtPayeleoldcode="";
        String payelementtype="",element_sub_type="",payelement="",Category_Type="";
        String userid=(String)session.getAttribute("UserId");
     //   System.out.println("session id is:"+userid);
        int txtCredithead=0,txtDebithead=0;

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
        	try
        	{
        		txtPayeleid = request.getParameter("txtPayeleid");      	
        		txtPayelename=request.getParameter("txtPayelename");
        		txtPayeleshortname=request.getParameter("txtPayeleshortname");
        		txtPayeleoldcode=request.getParameter("txtPayeleoldcode");       		
        		payelementtype=request.getParameter("payelementtype");
        		element_sub_type=request.getParameter("element_sub_type"); 
        		payelement=request.getParameter("payelement"); 
        		Category_Type=request.getParameter("Category_Type"); 
            	sql="select count(PAY_ELEMENT_ID) as cnt from HRM_PAY_ELEMENTS_MST where pay_element_id=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, txtPayeleid);
        //		System.out.println("-------------");
        		results3=st.executeQuery();
        		count=0;
        		if(results3.next())
        		{
        			count=results3.getInt("cnt");
        		}
        		st.close();
        		results3.close();
        		if(count==0){
        	sql="insert into HRM_PAY_ELEMENTS_MST(" +
        			"PAY_ELEMENT_ID," +
        			"PAY_ELEMENT_NAME," +
        			"PAY_ELEMENT_SHORT_NAME," +
        			"PAY_ELEMENT_OLD_CODE," +
        			"PAY_ELEMENT_TYPE_ID," +
        			"ELEMENT_SUB_TYPE,PAY_ELEMENT_VAL_CATGE_ID," +
        			"PROCESS_FLOW_ID)" +
        			"values(?,?,?,?,?,?,?,?)";
     //   System.out.println("dd"+sql);
		st = connection.prepareStatement(sql);
		st.setString(1, txtPayeleid);
		st.setString(2, txtPayelename);
		st.setString(3, txtPayeleshortname);
		st.setString(4, txtPayeleoldcode);
		st.setString(5, payelementtype);
		st.setString(6, element_sub_type);
		st.setString(7, Category_Type);
		st.setString(8, "CR");
		
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
		 }
        		else{
        			 xml="<response><status>success</status><value>Notadded</value></response>";
        		}
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("Get"))
        {
        	try
        	{
        	//	System.out.println("enter get");
				int j = 0;
				String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				sql = "SELECT * " +
    			"FROM( " +
    			"  (SELECT * FROM HRM_PAY_ELEMENTS_MST ORDER BY PAY_ELEMENT_TYPE_ID desc " +
    			"  ) mst " +
    			"LEFT OUTER JOIN " +
    			"  (SELECT PAY_ELEMENT_TYPE_ID, " +
    			"    PAY_ELEMENT_TYPE_NAME " +
    			"  FROM HRM_PAY_ELEMENT_TYPES_MST " +
    			"  ) mst1 " +
    			"ON mst.PAY_ELEMENT_TYPE_ID=mst1.PAY_ELEMENT_TYPE_ID) " +
    			"LEFT OUTER JOIN " +
    			"  (SELECT PAY_ELEMENT_SUBTYPE_ID, " +
    			"    PAY_ELEMENT_SUBTYPE_DESC " +
    			"  FROM HRM_PAY_ELEMENT_SUB_TYPES_MST " +
    			"  )a " +
    			"ON mst.ELEMENT_SUB_TYPE=a.PAY_ELEMENT_SUBTYPE_ID";
				ResultSet result = st.executeQuery(sql);
				xml += "<response>";
				
				
				while (result.next())
				{
					String PAY_ELEMENT_OLD_CODE = result.getString("PAY_ELEMENT_OLD_CODE");
					xml += "<PROCESS_FLOW_ID>"+ result.getString("PROCESS_FLOW_ID")+ "</PROCESS_FLOW_ID>" 
					       + "<PAY_ELEMENT_SHORT_NAME>"+ result.getString("PAY_ELEMENT_SHORT_NAME")+ "</PAY_ELEMENT_SHORT_NAME>" 
					       + "<PAY_ELEMENT_OLD_CODE>"+ PAY_ELEMENT_OLD_CODE + "</PAY_ELEMENT_OLD_CODE>" 
							+ "<PAY_ELEMENT_ID>"+ result.getString("PAY_ELEMENT_ID")+ "</PAY_ELEMENT_ID>" 
							+ "<PAY_ELEMENT_NAME>"+ result.getString("PAY_ELEMENT_NAME")+ "</PAY_ELEMENT_NAME>"
				            + "<pay_element_type_id>"+ result.getString("pay_element_type_id") + "</pay_element_type_id>"
				            + "<PAY_ELEMENT_TYPE_NAME>"+ result.getString("PAY_ELEMENT_TYPE_NAME") + "</PAY_ELEMENT_TYPE_NAME>"
					        + "<PAY_ELEMENT_SUBTYPE_ID>"+ result.getString("PAY_ELEMENT_SUBTYPE_ID") + "</PAY_ELEMENT_SUBTYPE_ID>"
					        + "<Category_Type>"+result.getString("PAY_ELEMENT_VAL_CATGE_ID")+"</Category_Type>"
					        + "<PAY_ELEMENT_SUBTYPE_DESC>"+ result.getString("PAY_ELEMENT_SUBTYPE_DESC") + "</PAY_ELEMENT_SUBTYPE_DESC>";
		       	}
	

	
			xml+="<status>sucess</status>";
			
		xml+="</response>";
		//System.out.println(xml);
        	}
        	catch (Exception e) 
        	{
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}

        }
                  
        
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
          		 
        		txtPayeleid = request.getParameter("txtPayeleid");      	
        		txtPayelename=request.getParameter("txtPayelename");
        		txtPayeleshortname=request.getParameter("txtPayeleshortname");
        		txtPayeleoldcode=request.getParameter("txtPayeleoldcode");       		
        		payelementtype=request.getParameter("payelementtype");
        		element_sub_type=request.getParameter("element_sub_type"); 
        		payelement=request.getParameter("payelement"); 
        		Category_Type=request.getParameter("Category_Type"); 
            	PreparedStatement st =null;
        sql="update HRM_PAY_ELEMENTS_MST set " +
                "PAY_ELEMENT_ID=?,"+
        		"PAY_ELEMENT_NAME=?," +
        		"PAY_ELEMENT_SHORT_NAME=?," +
        		"PAY_ELEMENT_OLD_CODE=?," +
        		"PAY_ELEMENT_TYPE_ID=?," +
        		"ELEMENT_SUB_TYPE=?,PAY_ELEMENT_VAL_CATGE_ID=?," +
        		"PROCESS_FLOW_ID='MD'" +
        		" where PAY_ELEMENT_ID=?" ;
  //      System.out.println(sql);
      
        st = connection.prepareStatement(sql);
		st.setString(1, txtPayeleid);
		st.setString(2, txtPayelename);
		st.setString(3, txtPayeleshortname);
		st.setString(4, txtPayeleoldcode);
		st.setString(5, payelementtype);
		st.setString(6, element_sub_type);	
		st.setString(7, Category_Type);
		//st.setString(8, "MD");
		st.setString(8, txtPayeleid);
		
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
        	try
        	{
        		txtPayeleid = request.getParameter("txtPayeleid"); 
        sql="delete from HRM_PAY_ELEMENTS_MST where  PAY_ELEMENT_ID='"+txtPayeleid+"'" ;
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
        
        
        
       if(strCommand.equalsIgnoreCase("loadtype"))
        {
        	
        	//System.out.println("under loadtype");
        	try
        	{
        		
          String typre=request.getParameter("etype");
          
         // System.out.println("type is    "+typre);
          sql="select PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC from HRM_PAY_ELEMENT_SUB_TYPES_MST where PAY_ELEMENT_TYPE_ID='"+typre+"' and PROCESS_FLOW_ID='FR'" ;    
     //sql="select em.pay_element_id,em.pay_element_name from hrm_pay_elements_mst em where em.pay_element_type_id='"+typre+"'";
     System.out.println(sql);
		Statement st = connection.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<PAY_ELEMENT_SUBTYPE_ID>"+result1.getString("PAY_ELEMENT_SUBTYPE_ID")+"</PAY_ELEMENT_SUBTYPE_ID>" +
     		"<PAY_ELEMENT_SUBTYPE_DESC>"+result1.getString("PAY_ELEMENT_SUBTYPE_DESC")+"</PAY_ELEMENT_SUBTYPE_DESC>";		
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml="<response> <status>failure</status> </response>";
        		e.printStackTrace();
			}
        	
        //	System.out.println("my xml is "+xml);
        	
        }
        
       if(strCommand.equalsIgnoreCase("loadtype1"))
       {
       	
       	//System.out.println("under loadtype");
       	try
       	{
       		
         String typre=request.getParameter("etype");
         
      //   System.out.println("type is    "+typre);
         sql="select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='"+typre+"' and PROCESS_FLOW_ID='FR'" ;        
  //  System.out.println(sql);
		Statement st = connection.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<PAY_ELEMENT_ID>"+result1.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>" +
				"<PAY_ELEMENT_NAME>"+result1.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
			
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
     	}
       	catch (Exception e) 
       	{
       		xml="<response> <status>failure</status> </response>";
       		e.printStackTrace();
			}
       	
    //   	System.out.println("my xml is "+xml);
       	
       }
     
        
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try
        	{
        		txtPayeleid = request.getParameter("txtPayeleid");      	
        		txtPayelename=request.getParameter("txtPayelename");
        		txtPayeleshortname=request.getParameter("txtPayeleshortname");
        		txtPayeleoldcode=request.getParameter("txtPayeleoldcode");       		
        		payelementtype=request.getParameter("payelementtype");
        		element_sub_type=request.getParameter("element_sub_type"); 
        		payelement=request.getParameter("payelement"); 
        		Category_Type=request.getParameter("Category_Type"); 
            	PreparedStatement st = null;
            	sql="update HRM_PAY_ELEMENTS_MST set " +
                "PAY_ELEMENT_ID=?,"+
        		"PAY_ELEMENT_NAME=?," +
        		"PAY_ELEMENT_SHORT_NAME=?," +
        		"PAY_ELEMENT_OLD_CODE=?," +
        		"PAY_ELEMENT_TYPE_ID=?," +
        		"ELEMENT_SUB_TYPE=?,PAY_ELEMENT_VAL_CATGE_ID=?," +
        		"PROCESS_FLOW_ID=?" +
        		" where PAY_ELEMENT_ID=?" ;
   //     System.out.println(sql);
      
        st = connection.prepareStatement(sql);
		st.setString(1, txtPayeleid);
		st.setString(2, txtPayelename);
		st.setString(3, txtPayeleshortname);
		st.setString(4, txtPayeleoldcode);
		st.setString(5, payelementtype);
		st.setString(6, element_sub_type);	
		st.setString(7, Category_Type);
		st.setString(8, "FR");
		st.setString(9, txtPayeleid);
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
        	try
        	{
        		txtPayeleid = request.getParameter("txtPayeleid");      	
        		txtPayelename=request.getParameter("txtPayelename");
        		txtPayeleshortname=request.getParameter("txtPayeleshortname");
        		txtPayeleoldcode=request.getParameter("txtPayeleoldcode");       		
        		payelementtype=request.getParameter("payelementtype");
        		element_sub_type=request.getParameter("element_sub_type"); 
        		payelement=request.getParameter("payelement"); 
        sql="select * from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID='"+txtPayeleid+"'";
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		String elementName="";
		while(result.next())
		{
			try
			{
				sql="select PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID=?";
//				 System.out.println(">>>>>>>>>... "+sql);
				PreparedStatement st1 = connection.prepareStatement(sql);
				st1.setString(1, result.getString("PAY_ELEMENT_ID"));
				ResultSet result1 = st1.executeQuery();
				if(result1.next()) {
					elementName = result1.getString("PAY_ELEMENT_NAME");
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
			    xml="<response><status>success</status><value>no</value>" +
			 		"<saltypecode>"+result.getString("SALARY_TYPE_DESC")+"</saltypecode>" +
			 		"<payelement>"+result.getString("PAY_ELEMENT_ID")+"</payelement>" +
			 		"<txtCredithead>"+result.getString("CREDIT_AC_HEAD_CODE")+"</txtCredithead>" +
			 		"<txtDebithead>"+result.getString("DEBIT_AC_HEAD_CODE")+"</txtDebithead>" +
			 		"<txtRemarks>"+result.getString("REMARKS")+"</txtRemarks>" +
			 		"<PAY_ELEMENT_NAME>"+elementName+"</PAY_ELEMENT_NAME>"+
			 		"<Category_Type>"+result.getString("PAY_ELEMENT_VAL_CATGE_ID")+"</Category_Type>"+
			 		"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow></response>";
		}
		
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
   
   
     //   System.out.println(xml);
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
             		MyQry="Select Pay_Element_Id,Pay_Element_Name,Pay_Element_Short_Name,Pay_Element_Old_Code,Pay_Element_Type_Name, " +
             				"Pay_Element_Subtype_Desc,ELEMENT_VAL_CATEG_DESC From( Select * From Hrm_Pay_Elements_Mst " +
             				")Aa Left Outer Join ( Select Pay_Element_Type_Id,Pay_Element_Type_Name From Hrm_Pay_Element_Types_Mst " +
             				")Bb On Bb.Pay_Element_Type_Id=Aa.Pay_Element_Type_Id Left Outer Join ( " +
             				"Select Element_Val_Categ_Desc,ELEMENT_VAL_CATEG_ID From Hrm_Pay_Element_Val_Categ_Mst )Cc On Cc.Element_Val_Categ_Id=Aa.PAY_ELEMENT_VAL_CATGE_ID Left Outer Join " +
             				" (Select Pay_Element_Subtype_Id,Pay_Element_Subtype_Desc From Hrm_Pay_Element_Sub_Types_Mst )Dd On Dd.Pay_Element_Subtype_Id=Aa.Element_Sub_Type Order By Pay_Element_Type_Name desc";
             		s=request.getRealPath("/Reports/Hrm_Payelement_Master.jrxml");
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"Hrm_Payelement_Master.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"Hrm_Payelement_Master.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"Hrm_Payelement_Master.html\"");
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
