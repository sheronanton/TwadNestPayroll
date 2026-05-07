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

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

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

public class HRM_Pay_Element_Config extends HttpServlet 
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
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
    	try
        {
    		 LoadDriver driver = new LoadDriver();
 			connection=driver.getConnection();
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
        String classcode="",txtCellValue="",txtPayCode="",restrictionifany="",restrictionvalueset="",
        minsalaryday="",maxinstallments="",minamount="",maxamount="",remark="",APPLICABLE_AGENCY="",INSTN_CATGEORY_CODE="",IS_INSTALMENT_BASED="";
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
        		txtPayCode=request.getParameter("txtPayCode");
        		txtCellValue=request.getParameter("txtCellValue");
        		restrictionifany=request.getParameter("restrictionifany");
        		restrictionvalueset=request.getParameter("restrictionvalueset");
        		minsalaryday=request.getParameter("minsalaryday");
        		maxinstallments=request.getParameter("maxinstallments");
        		minamount=request.getParameter("minamount");
        		maxamount=request.getParameter("maxamount");
        		APPLICABLE_AGENCY=request.getParameter("APPLICABLE_AGENCY");
        		INSTN_CATGEORY_CODE=request.getParameter("INSTN_CATGEORY_CODE");
        		IS_INSTALMENT_BASED=request.getParameter("IS_INSTALMENT_BASED");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():""; 
            	sql="select * from HRM_PAY_ELEMENT_CONFIG_MST where PAY_ELEMENT_ID=? and CATEGORY_TYPE=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, txtPayCode);
        		st.setString(2, classcode);
        //		System.out.println("-------------");
        		results3=st.executeQuery();
        		if(results3.next())
        		{
        			count++;
        		}
        		st.close();
        		results3.close();
        		if(count==0){
        	sql="insert into HRM_PAY_ELEMENT_CONFIG_MST (PAY_ELEMENT_ID,CATEGORY_TYPE,CATEGORY_VALUE,RESTRICTION_CATEGORY,RESTRICTION_VAL_VIEW,MIN_SALARY_DAYS,MAX_INSTALMENTS,MIN_AMOUNT,MAX_AMOUNT,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,APPLICABLE_AGENCY,INSTN_CATGEORY_CODE,IS_INSTALMENT_BASED)" +
        			"values(?,?,?,?,?,?,?,?,?,?,?,clock_timestamp(),?,?,?,?)";
     //   System.out.println("dd"+sql);
		st = connection.prepareStatement(sql);
		st.setString(1, txtPayCode);
		st.setString(2, classcode);
		st.setString(3, txtCellValue);
		st.setString(4, restrictionifany);
		st.setString(5, restrictionvalueset);
		st.setString(6, minsalaryday);
		st.setString(7, maxinstallments);
		st.setString(8, minamount);
		st.setString(9, maxamount);
		st.setString(10, remark);
		st.setString(11, updatedby);
		//st.setTimestamp(5, ts);
		st.setString(12, "CR");
		st.setString(13, APPLICABLE_AGENCY);
		st.setString(14, INSTN_CATGEORY_CODE);
		st.setString(15, IS_INSTALMENT_BASED);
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
        	try{
        	//	System.out.println("enter get");
        	int j=0;String elementName=null,category=null,INSTN_CATEGORY=null;
        	Statement st = connection.createStatement();
        	PreparedStatement st1 = null;
        sql="select * from HRM_PAY_ELEMENT_CONFIG_MST order by PAY_ELEMENT_ID,CATEGORY_TYPE";
		ResultSet result = st.executeQuery(sql);
		xml+="<response>";
		while (result.next()) {
			INSTN_CATEGORY=null;
try{
	sql="select PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID=?";
//	 System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	st1.setString(1, result.getString("PAY_ELEMENT_ID"));
	ResultSet result1 = st1.executeQuery();
	if(result1.next()) {
		elementName=result1.getString("PAY_ELEMENT_NAME");
	}
}catch (Exception e) {
	e.printStackTrace();
}
try{
	sql="select INSTN_CATEGORY from HRM_PAY_INSTN_CATEG_MST where INSTN_CATEGORY_CODE=?";
//	 System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	st1.setString(1, result.getString("INSTN_CATGEORY_CODE"));
	ResultSet result1 = st1.executeQuery();
	if(result1.next()) {
		INSTN_CATEGORY=result1.getString("INSTN_CATEGORY");
	}
}catch (Exception e) {
	e.printStackTrace();
}
try{
	sql="select ELEMENT_VAL_CATEG_DESC from HRM_PAY_ELEMENT_VAL_CATEG_MST where ELEMENT_VAL_CATEG_ID=?";
//	 System.out.println(">>>>>>>>>... "+sql);
	st1 = connection.prepareStatement(sql);
	st1.setString(1, result.getString("CATEGORY_TYPE"));
	ResultSet result1 = st1.executeQuery();
	if(result1.next()) {
		category=result1.getString("ELEMENT_VAL_CATEG_DESC");
	}
}catch (Exception e) {
	e.printStackTrace();
}
			count++;
			xml+="<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_STATUS_ID>"
			+"<PAY_ELEMENT_ID>"+result.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>"
			+"<CATEGORY_TYPE_ID>"+result.getString("CATEGORY_TYPE")+"</CATEGORY_TYPE_ID>"
			+"<CATEGORY_NAME>"+category+"</CATEGORY_NAME>"
			+"<CATEGORY_VALUE>"+result.getString("CATEGORY_VALUE")+"</CATEGORY_VALUE>"
			+"<RESTRICTION_DESC>"+result.getString("RESTRICTION_CATEGORY")+"</RESTRICTION_DESC>"
			+"<RESTRICTION_VAL_VIEW>"+result.getString("RESTRICTION_VAL_VIEW")+"</RESTRICTION_VAL_VIEW>"
			+"<MIN_SALARY_DAYS>"+result.getString("MIN_SALARY_DAYS")+"</MIN_SALARY_DAYS>"
			+"<MAX_INSTALMENTS>"+result.getString("MAX_INSTALMENTS")+"</MAX_INSTALMENTS>"
			+"<MIN_AMOUNT>"+result.getString("MIN_AMOUNT")+"</MIN_AMOUNT>"
			+"<MAX_AMOUNT>"+result.getString("MAX_AMOUNT")+"</MAX_AMOUNT>"
			+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>"
			+"<APPLICABLE_AGENCY>"+result.getString("APPLICABLE_AGENCY")+"</APPLICABLE_AGENCY>"
			+"<INSTN_CATGEORY_CODE>"+INSTN_CATEGORY+"</INSTN_CATGEORY_CODE>"
			+"<IS_INSTALMENT_BASED>"+result.getString("IS_INSTALMENT_BASED")+"</IS_INSTALMENT_BASED>"
			+"<PAY_ELEMENT_NAME>"+elementName+"</PAY_ELEMENT_NAME>";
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
        		txtPayCode=request.getParameter("txtPayCode");
        		txtCellValue=request.getParameter("txtCellValue");
        		restrictionifany=request.getParameter("restrictionifany");
        		restrictionvalueset=request.getParameter("restrictionvalueset");
        		minsalaryday=request.getParameter("minsalaryday");
        		maxinstallments=request.getParameter("maxinstallments");
        		minamount=request.getParameter("minamount");
        		maxamount=request.getParameter("maxamount");
        		APPLICABLE_AGENCY=request.getParameter("APPLICABLE_AGENCY");
        		INSTN_CATGEORY_CODE=request.getParameter("INSTN_CATGEORY_CODE");
        		IS_INSTALMENT_BASED=request.getParameter("IS_INSTALMENT_BASED");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():""; 
            	PreparedStatement st =null;
        sql="update HRM_PAY_ELEMENT_CONFIG_MST set CATEGORY_VALUE=?,RESTRICTION_CATEGORY=?,RESTRICTION_VAL_VIEW=?," +
        		"MIN_SALARY_DAYS=?,MAX_INSTALMENTS=?,MIN_AMOUNT=?,MAX_AMOUNT=?,REMARKS=?,UPDATED_BY_USER_ID=?," +
        		"UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',CATEGORY_TYPE=?,APPLICABLE_AGENCY=?,INSTN_CATGEORY_CODE=?,IS_INSTALMENT_BASED=? where PAY_ELEMENT_ID=?" ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, txtCellValue);
		st.setString(2, restrictionifany);
		st.setString(3, restrictionvalueset);
		st.setString(4, minsalaryday);
		st.setString(5, maxinstallments);
		st.setString(6, minamount);
		st.setString(7, maxamount);
		st.setString(8, remark);
		st.setString(9, updatedby);
		st.setString(10, classcode);
		st.setString(11, APPLICABLE_AGENCY);
		st.setString(12, INSTN_CATGEORY_CODE);
		st.setString(13, IS_INSTALMENT_BASED);
		st.setString(14, txtPayCode);
		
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
        		txtPayCode=request.getParameter("txtPayCode");
        	sql="delete from HRM_PAY_ELEMENT_CONFIG_MST where PAY_ELEMENT_ID='"+txtPayCode+"'" ;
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
        if(strCommand.equalsIgnoreCase("SubType"))
        {
        	try{
       		String txtPayEleType=request.getParameter("txtPayEleType");
        	sql="select PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC,LIST_ORDER_SEQ from HRM_PAY_ELEMENT_SUB_TYPES_MST where PAY_ELEMENT_TYPE_ID='"+txtPayEleType+"' and PROCESS_FLOW_ID='FR' ORDER BY LIST_ORDER_SEQ  " ;
        	ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		xml="<response><status>success</status>";
		while(rs.next())
		{
		 xml+="<PAY_ELEMENT_SUBTYPE_ID>"+rs.getString("PAY_ELEMENT_SUBTYPE_ID")+"</PAY_ELEMENT_SUBTYPE_ID><PAY_ELEMENT_SUBTYPE_DESC>"+rs.getString("PAY_ELEMENT_SUBTYPE_DESC")+"</PAY_ELEMENT_SUBTYPE_DESC>";
		}
		xml+="</response>";
	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("EleName"))
        {
        try{
        String txtPayEleType=request.getParameter("txtPayEleType");
        sql="select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='"+txtPayEleType+"'  order by PAY_ELEMENT_ID" ;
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
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        	//	classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        	//	classcode=classcode.replaceAll(" ", "");       
        		txtPayCode=request.getParameter("txtPayCode");
        	sql="select * from HRM_PAY_ELEMENT_CONFIG_MST where PAY_ELEMENT_ID='"+txtPayCode+"'" ;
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
        		txtPayCode=request.getParameter("txtPayCode");
        		txtCellValue=request.getParameter("txtCellValue");
        		restrictionifany=request.getParameter("restrictionifany");
        		restrictionvalueset=request.getParameter("restrictionvalueset");
        		minsalaryday=request.getParameter("minsalaryday");
        		maxinstallments=request.getParameter("maxinstallments");
        		minamount=request.getParameter("minamount");
        		maxamount=request.getParameter("maxamount");
        		APPLICABLE_AGENCY=request.getParameter("APPLICABLE_AGENCY");
        		INSTN_CATGEORY_CODE=request.getParameter("INSTN_CATGEORY_CODE");
        		IS_INSTALMENT_BASED=request.getParameter("IS_INSTALMENT_BASED");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():""; 
            	PreparedStatement st = null;
        sql="update HRM_PAY_ELEMENT_CONFIG_MST set CATEGORY_VALUE=?,RESTRICTION_CATEGORY=?,RESTRICTION_VAL_VIEW=?," +
        		"MIN_SALARY_DAYS=?,MAX_INSTALMENTS=?,MIN_AMOUNT=?,MAX_AMOUNT=?,REMARKS=?," +
        		"UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR',CATEGORY_TYPE=?,APPLICABLE_AGENCY=?,INSTN_CATGEORY_CODE=?,IS_INSTALMENT_BASED=? where PAY_ELEMENT_ID=? " ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, txtCellValue);
		st.setString(2, restrictionifany);
		st.setString(3, restrictionvalueset);
		st.setString(4, minsalaryday);
		st.setString(5, maxinstallments);
		st.setString(6, minamount);
		st.setString(7, maxamount);
		st.setString(8, remark);
		st.setString(9, updatedby);
		st.setString(10, classcode);
		st.setString(11, APPLICABLE_AGENCY);
		st.setString(12, INSTN_CATGEORY_CODE);
		st.setString(13, IS_INSTALMENT_BASED);
		st.setString(14, txtPayCode);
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
        txtPayCode=request.getParameter("txtPayCode");
        sql="select * from HRM_PAY_ELEMENT_CONFIG_MST where PAY_ELEMENT_ID='"+txtPayCode+"'";
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		String elementName="",category="",PAY_ELEMENT_ID="",Element_Sub_Type="",Pay_Element_Subtype_Desc="",Pay_Element_Type_Id="",Pay_Element_Type_Name="";
		PreparedStatement st1;
		while(result.next())
		{
			try{
				sql="Select PAY_ELEMENT_ID,Pay_Element_Name,Element_Sub_Type,Pay_Element_Subtype_Desc,Pay_Element_Type_Id,Pay_Element_Type_Name From (" +
						"Select PAY_ELEMENT_ID,Pay_Element_Name,Element_Sub_Type From Hrm_Pay_Elements_Mst Where Pay_Element_Id=? " +
						")Aa Left Outer Join " +
						"(Select Pay_Element_Subtype_Desc,Pay_Element_Subtype_Id,Pay_Element_Type_Id From Hrm_Pay_Element_Sub_Types_Mst " +
						")Bb On Bb.Pay_Element_Subtype_Id=Aa.Element_Sub_Type Left Outer Join " +
						"(Select Pay_Element_Type_Name,Pay_Element_Type_Id From Hrm_Pay_Element_Types_Mst " +
						")cc on cc.PAY_ELEMENT_TYPE_ID=bb.PAY_ELEMENT_TYPE_ID";
//				 System.out.println(">>>>>>>>>... "+sql);
				st1 = connection.prepareStatement(sql);
				st1.setString(1, result.getString("PAY_ELEMENT_ID"));
				ResultSet result1 = st1.executeQuery();
				if(result1.next()) {
					elementName=result1.getString("PAY_ELEMENT_NAME");
					PAY_ELEMENT_ID=result1.getString("PAY_ELEMENT_ID");
					Element_Sub_Type=result1.getString("Element_Sub_Type");
					Pay_Element_Subtype_Desc=result1.getString("Pay_Element_Subtype_Desc");
					Pay_Element_Type_Id=result1.getString("Pay_Element_Type_Id");
					Pay_Element_Type_Name=result1.getString("Pay_Element_Type_Name");
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
			try{
				sql="select ELEMENT_VAL_CATEG_DESC from HRM_PAY_ELEMENT_VAL_CATEG_MST where ELEMENT_VAL_CATEG_ID=?";
//				 System.out.println(">>>>>>>>>... "+sql);
				st1 = connection.prepareStatement(sql);
				st1.setString(1, result.getString("CATEGORY_TYPE"));
				ResultSet result1 = st1.executeQuery();
				if(result1.next()) {
					category=result1.getString("ELEMENT_VAL_CATEG_DESC");
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
			xml="<response><status>success</status><value>no</value>";
						xml+="<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_STATUS_ID>"
						+"<PAY_ELEMENT_ID>"+result.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>"
						+"<CATEGORY_TYPE_ID>"+result.getString("CATEGORY_TYPE")+"</CATEGORY_TYPE_ID>"
						+"<CATEGORY_NAME>"+category+"</CATEGORY_NAME>"
						+"<CATEGORY_VALUE>"+result.getString("CATEGORY_VALUE")+"</CATEGORY_VALUE>"
						+"<RESTRICTION_DESC>"+result.getString("RESTRICTION_CATEGORY")+"</RESTRICTION_DESC>"
						+"<RESTRICTION_VAL_VIEW>"+result.getString("RESTRICTION_VAL_VIEW")+"</RESTRICTION_VAL_VIEW>"
						+"<MIN_SALARY_DAYS>"+result.getString("MIN_SALARY_DAYS")+"</MIN_SALARY_DAYS>"
						+"<MAX_INSTALMENTS>"+result.getString("MAX_INSTALMENTS")+"</MAX_INSTALMENTS>"
						+"<MIN_AMOUNT>"+result.getString("MIN_AMOUNT")+"</MIN_AMOUNT>"
						+"<MAX_AMOUNT>"+result.getString("MAX_AMOUNT")+"</MAX_AMOUNT>"
						+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>"
						+"<APPLICABLE_AGENCY>"+result.getString("APPLICABLE_AGENCY")+"</APPLICABLE_AGENCY>"
						+"<INSTN_CATGEORY_CODE>"+result.getString("INSTN_CATGEORY_CODE")+"</INSTN_CATGEORY_CODE>"
						+"<IS_INSTALMENT_BASED>"+result.getString("IS_INSTALMENT_BASED")+"</IS_INSTALMENT_BASED>"
						+"<PAY_ELEMENT_ID>"+PAY_ELEMENT_ID+"</PAY_ELEMENT_ID>"
						+"<Element_Sub_Type>"+Element_Sub_Type+"</Element_Sub_Type>"
						+"<Pay_Element_Subtype_Desc>"+Pay_Element_Subtype_Desc+"</Pay_Element_Subtype_Desc>"
						+"<Pay_Element_Type_Id>"+Pay_Element_Type_Id+"</Pay_Element_Type_Id>"
						+"<Pay_Element_Type_Name>"+Pay_Element_Type_Name+"</Pay_Element_Type_Name>"
						+"<PAY_ELEMENT_NAME>"+elementName+"</PAY_ELEMENT_NAME></response>";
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
             		MyQry="Select PAY_ELEMENT_NAME,ELEMENT_VAL_CATEG_DESC,CATEGORY_TYPE,CATEGORY_VALUE,RESTRICTION_CATEGORY as RESTRICTION_DESC,RESTRICTION_VAL_VIEW,coalesce(MIN_SALARY_DAYS,0)as MIN_SALARY_DAYS,coalesce(MAX_INSTALMENTS,0)as MAX_INSTALMENTS,coalesce(MIN_AMOUNT,0)as MIN_AMOUNT,coalesce(MAX_AMOUNT,0)as MAX_AMOUNT, REMARKS From( " +
             				"Select * From Hrm_Pay_Element_Config_Mst " +
             				")Aa " +
             				"Left Outer Join " +
             				"( " +
             				"Select Pay_Element_Name,Pay_Element_Id From Hrm_Pay_Elements_Mst " +
             				")Bb On Bb.Pay_Element_Id=Aa.Pay_Element_Id " +
             				"Left Outer Join " +
             				"( " +
             				"Select Element_Val_Categ_Desc,ELEMENT_VAL_CATEG_ID From Hrm_Pay_Element_Val_Categ_Mst " +
             				")cc on cc.ELEMENT_VAL_CATEG_ID=aa.CATEGORY_TYPE";
             		s=request.getRealPath("/Reports/HRM_Pay_Element_Config.jrxml");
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Config.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Config.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Config.html\"");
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
