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

public class Account_headcodedetails_Serv extends HttpServlet 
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
    	       System.out.println("databse connection error");
		return;
		}
    	
        int count=0;
        //String classcode="",txtCellValue="",txtPayCode="";
        String payelementid="",saltypecode="",txtSaltypeDesc="",txtRemarks="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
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
        	try{
        		payelementid = request.getParameter("payelement");      	
        		saltypecode=request.getParameter("saltypecode");
        		txtSaltypeDesc=request.getParameter("txtSaltypeDesc");
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		//txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		txtRemarks=request.getParameter("txtRemarks");
        		
        		
            	sql="select count(pay_element_id) as cnt from hrm_pay_ac_code_saltype_mst where pay_element_id=? and salary_type_code=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(2, saltypecode);
        		st.setString(1, payelementid);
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
        	sql="insert into HRM_PAY_AC_CODE_SALTYPE_MST(" +
        			"SALARY_TYPE_code," +
        			"PAY_ELEMENT_ID," +
        			"CREDIT_AC_HEAD_CODE," +
        			"DEBIT_AC_HEAD_CODE," +
        			"UPDATED_BY_USER_ID," +
        			"UPDATED_DATE," +
        			"PROCESS_FLOW_ID," +
        			"REMARKS)" +
        			"values(?,?,?,?,?,clock_timestamp(),?,?)";
     //   System.out.println("dd"+sql);
		 st = connection.prepareStatement(sql);
		st.setString(1, saltypecode);
		st.setString(2, payelementid);
		st.setInt(3, txtCredithead);
		st.setString(4, "");
		st.setString(5, updatedby);
		
		st.setString(6, "CR");
		st.setString(7, txtRemarks);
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
        		
        		saltypecode=request.getParameter("saltypecode");
        		
				int j = 0;
				String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				sql = "SELECT " +
				"  a.salary_type_code, " +
				"  a.salary_type_desc, " +
				"  a.pay_element_id, " +
				"  a.PAY_ELEMENT_NAME, " +
				"  a.credit_ac_head_code, " +
				"  a.process_flow_id, " +
				"  a.remarks, " +
				"  a.PAY_ELEMENT_TYPE_ID, " +
				"  b.credit_des, " +
				"  a.pay_element_subtype_id " +
				"FROM " +
				"  ( " +
				"    SELECT " +
				"      tm.salary_type_desc, " +
				"      sc.salary_type_code, " +
				"      sc.pay_element_id, " +
				"      pm.PAY_ELEMENT_NAME, " +
				"      sc.credit_ac_head_code, " +
				"      sc.process_flow_id, " +
				"      sc.remarks, " +
				"      pt.PAY_ELEMENT_TYPE_ID, " +
				"      ps.PAY_ELEMENT_SUBTYPE_ID " +
				"    FROM " +
				"      hrm_pay_ac_code_saltype_mst sc, " +
				"      hrm_pay_salary_types_mst tm, " +
				"      HRM_PAY_ELEMENTS_MST pm, " +
				"      HRM_PAY_ELEMENT_TYPES_MST pt, " +
				"      HRM_PAY_ELEMENT_SUB_TYPES_MST ps " +
				"    WHERE " +
				"      tm.salary_type_code     = sc.salary_type_code " +
				"    AND sc.pay_element_id     =pm.pay_element_id " +
				"    AND pt.PAY_ELEMENT_TYPE_ID=pm.PAY_ELEMENT_TYPE_ID " +
				"    AND pm.ELEMENT_SUB_TYPE   =ps.PAY_ELEMENT_SUBTYPE_ID " +
				"    ORDER BY " +
				"      sc.salary_type_code " +
				"  ) " +
				"  a " +
				"LEFT OUTER JOIN " +
				"  ( " +
				"    SELECT " +
				"      ACCOUNT_HEAD_CODE, " +
				"      ACCOUNT_HEAD_DESC AS credit_des " +
				"    FROM " +
				"      COM_MST_ACCOUNT_HEADS " +
				"  ) " +
				"  b " +
				"ON " +
				"  a.credit_ac_head_code=b.ACCOUNT_HEAD_CODE where salary_type_code='"+saltypecode+"' order by a.credit_ac_head_code " ;   

				ResultSet result = st.executeQuery(sql);
				xml += "<response>";
				while (result.next())
				{

					xml += "<PROCESS_FLOW_ID>"
							+ result.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>" 
							+ "<PAY_ELEMENT_ID>"+ result.getString("PAY_ELEMENT_ID")+ "</PAY_ELEMENT_ID>" 
							+ "<PAY_ELEMENT_NAME>"+ result.getString("PAY_ELEMENT_NAME")+ "</PAY_ELEMENT_NAME>"
							+ "<SALARY_TYPE_DESC>"+ result.getString("salary_type_code")+ "</SALARY_TYPE_DESC>" 
							+ "<SALARY_TYPE_CODE>"+ result.getString("salary_type_desc")+ "</SALARY_TYPE_CODE>"
							+ "<credit_headcode>"+ result.getString("CREDIT_AC_HEAD_CODE")+ "</credit_headcode>" 
							//+ "<debit_headcode>"+ result.getString("DEBIT_AC_HEAD_CODE")+ "</debit_headcode>" 
							+ "<remarks>"+ result.getString("REMARKS") + "</remarks>"
							//+ "<debit_des>"+ result.getString("debit_des") + "</debit_des>"
							+ "<credit_des>"+ result.getString("credit_des") + "</credit_des>"
					        + "<pay_element_type_id>"+ result.getString("pay_element_type_id") + "</pay_element_type_id>"
					        + "<PAY_ELEMENT_SUBTYPE_ID>"+ result.getString("PAY_ELEMENT_SUBTYPE_ID") + "</PAY_ELEMENT_SUBTYPE_ID>";
		       	}
	

	
			xml+="<status>sucess</status>";
			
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
        	catch (Exception e) {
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
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	System.out.println("xml is"+xml);

        }
        
        
        
        if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
          		 
        		payelementid = request.getParameter("payelement"); 
        System.out.println("payelementid"+payelementid);
        		saltypecode=request.getParameter("saltypecode");
       System.out.println("saltypecode"+saltypecode);
        		txtSaltypeDesc=request.getParameter("txtSaltypeDesc");
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		//txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		txtRemarks=request.getParameter("txtRemarks");
            	PreparedStatement st =null;
        sql="update HRM_PAY_AC_CODE_SALTYPE_MST set " +
                "PAY_ELEMENT_ID=?,"+
        		"CREDIT_AC_HEAD_CODE=?," +
        		"DEBIT_AC_HEAD_CODE=?," +
        		"UPDATED_BY_USER_ID=?," +
        		"UPDATED_DATE=clock_timestamp()," +
        		"PROCESS_FLOW_ID='MD'," +
        		"REMARKS=?" +
        		" where SALARY_TYPE_CODE=? and PAY_ELEMENT_ID=?" ;
   System.out.println(sql);
        st = connection.prepareStatement(sql);
        st.setString(1, payelementid);
		st.setInt(2, txtCredithead);
		st.setString(3,"");	
		st.setString(4, updatedby);
		st.setString(5, txtRemarks);	
	//	st.setTimestamp(3, ts);
		st.setString(6, saltypecode);
	    st.setString(7, payelementid);	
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
        		payelementid = request.getParameter("payelement"); 

        		saltypecode=request.getParameter("saltypecode");
        sql="delete from HRM_PAY_AC_CODE_SALTYPE_MST where SALARY_TYPE_CODE='"+saltypecode+"' and PAY_ELEMENT_ID='"+payelementid+"'" ;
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
          
          System.out.println("type is    "+typre);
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
        	
        	System.out.println("my xml is "+xml);
        	
        }
        
       /*third cobo---if(strCommand.equalsIgnoreCase("loadtype1"))
       {
       	
       	//System.out.println("under loadtype");
       	try
       	{
       		
         String typre=request.getParameter("etype");
         
         System.out.println("type is    "+typre);
         sql="select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='"+typre+"' and PROCESS_FLOW_ID='FR'" ;        
    System.out.println(sql);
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
       	
       	System.out.println("my xml is "+xml);
       	
       }*/
       
       
       
       if(strCommand.equalsIgnoreCase("loadtype1"))
       {
       	
       	//System.out.println("under loadtype");
       	try
       	{
       		
       		 saltypecode=request.getParameter("saltypecode"); 
            System.out.println("Saltypecode="+saltypecode);
       
    		 String typre=request.getParameter("etype");
    		    System.out.println("type is    "+typre);
    		 
    		 payelementid = request.getParameter("payelement"); 
    		 System.out.println("payelementid="+payelementid);
    		 
     
         
         sql="SELECT " +
        		"  PAY_ELEMENT_ID, " +
        		"  PAY_ELEMENT_NAME " +
        		"FROM " +
        		"  HRM_PAY_ELEMENTS_MST " +
        		"WHERE " +
        		"  ELEMENT_SUB_TYPE      ='"+typre+"' " +
        	    " AND PAY_ELEMENT_ID NOT IN " +
        		"  ( " +
        		"    SELECT " +
        		"      PAY_ELEMENT_ID " +
        		"    FROM " +
        		"      HRM_PAY_AC_CODE_SALTYPE_MST " +
        		"    WHERE " +
        		"      SALARY_TYPE_CODE='"+saltypecode+"' " +
        		"  ) or PAY_ELEMENT_ID IN ('"+payelementid+"') ";        
    System.out.println(sql);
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
       	
       	System.out.println("my xml is "+xml);
       	
       }
     
        
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try
        	{
        		payelementid = request.getParameter("payelement"); 
        		saltypecode=request.getParameter("saltypecode");
        		txtSaltypeDesc=request.getParameter("txtSaltypeDesc");
        		txtCredithead=Integer.parseInt(request.getParameter("txtCredithead"));
        		//txtDebithead=Integer.parseInt(request.getParameter("txtDebithead"));
        		txtRemarks=request.getParameter("txtRemarks");
            	PreparedStatement st = null;
           sql="update HRM_PAY_AC_CODE_SALTYPE_MST set " +
        		"CREDIT_AC_HEAD_CODE=?," +
        		"DEBIT_AC_HEAD_CODE=?," +
        		"UPDATED_BY_USER_ID=?," +
        		"UPDATED_DATE=clock_timestamp()," +
        		"PROCESS_FLOW_ID='FR'" +
        		" where SALARY_TYPE_CODE=? and PAY_ELEMENT_ID=?";
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setInt(1, txtCredithead);
		st.setString(2, "");
	
		st.setString(3, updatedby);
	//	st.setTimestamp(3, ts);
		st.setString(4, saltypecode);
		st.setString(5, payelementid);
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
        		payelementid = request.getParameter("payelement")!=null?request.getParameter("payelement").trim():""; 
        		payelementid=payelementid.replaceAll(" ", "");  
        		payelementid=request.getParameter("payelement");
        		saltypecode=request.getParameter("saltypecode");
        sql="select * from HRM_PAY_AC_CODE_SALTYPE_MST where SALARY_TYPE_CODE='"+saltypecode+"' and PAY_ELEMENT_ID='"+payelementid+"'";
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
			 		//"<txtDebithead>"+result.getString("DEBIT_AC_HEAD_CODE")+"</txtDebithead>" +
			 		"<txtRemarks>"+result.getString("REMARKS")+"</txtRemarks>" +
			 		"<PAY_ELEMENT_NAME>"+elementName+"</PAY_ELEMENT_NAME>"+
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
             		MyQry="SELECT " +
             		"  SALARY_TYPE_CODE, " +
             		"  SALARY_TYPE_DESC, " +
             		"  PAY_ELEMENT_NAME, " +
             		"  CREDIT_AC_HEAD_CODE, " +
             		"  REMARKS " +
             		"FROM " +
             		"  ( " +
             		"    SELECT " +
             		"      SALARY_TYPE_CODE, " +
             		"      PAY_ELEMENT_ID, " +
             		"      CREDIT_AC_HEAD_CODE, " +
             		"      REMARKS " +
             		"    FROM " +
             		"      HRM_PAY_AC_CODE_SALTYPE_MST " +
             		"  ) " +
             		"  A " +
             		"LEFT OUTER JOIN " +
             		"  ( " +
             		"    SELECT " +
             		"      PAY_ELEMENT_ID, " +
             		"      PAY_ELEMENT_NAME " +
             		"    FROM " +
             		"      HRM_PAY_ELEMENTS_MST " +
             		"  ) " +
             		"  B " +
             		"ON " +
             		"  A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID " +
             		"LEFT OUTER JOIN " +
             		"  ( " +
             		"    SELECT " +
             		"      SALARY_TYPE_DESC, " +
             		"      SALARY_TYPE_CODE " +
             		"    FROM " +
             		"      HRM_PAY_SALARY_TYPES_MST " +
             		"  ) " +
             		"  C " +
             		"ON " +
             		"  A.SALARY_TYPE_CODE=C.SALARY_TYPE_CODE " +
             		"ORDER BY " +
             		"  CREDIT_AC_HEAD_CODE";
             		s=request.getRealPath("/WEB-INF/ReportSrc/Accountheadcodedetails.jrxml");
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"Account_headcode_details_report.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"Account_headcode_details_report.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"Account_headcode_details_report.html\"");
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
