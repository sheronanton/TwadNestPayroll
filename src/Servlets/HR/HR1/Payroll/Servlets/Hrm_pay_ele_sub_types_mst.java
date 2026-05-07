package Servlets.HR.HR1.Payroll.Servlets;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.sun.java.util.*;

import net.sf.jasperreports.engine.JRExporterParameter;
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
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Hrm_pay_ele_sub_types_mst extends HttpServlet 
{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    Connection connection=null;
    Statement statement=null;         
    ResultSet results3=null;
    PreparedStatement ps=null;
    LoadDriver ld=new LoadDriver();
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    try{

           connection=ld.getConnection();
           }
         catch(Exception e)
         {
            System.out.println("Exception in openeing connection:"+e);
         }
	    }

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	//System.out.println("java");
    	 response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",sql; 
         String xml="";
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
    	try
        {            
            if(session==null)
            {
               // System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
               return;
            }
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
        int count=0;
        String subid="",sub_des="",element_type="",list="";
        String userid=(String)session.getAttribute("UserId");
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
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{
        		subid = request.getParameter("subid").trim();
        		sub_des=request.getParameter("sub_des");
        		element_type=request.getParameter("element_type");
        		list=request.getParameter("List_order");
        			sql="insert into HRM_PAY_ELEMENT_SUB_TYPES_MST(PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC,PAY_ELEMENT_TYPE_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,LIST_ORDER_SEQ)" +
        			"values(?,?,?,?,?,?,?)";
        PreparedStatement st = connection.prepareStatement(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, subid);
		st.setString(2, sub_des);
		st.setString(3, element_type);	
		st.setString(4, updatedby);
		st.setTimestamp(5, ts);
		st.setString(6, "CR");
		st.setString(7, list);
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
		 connection.commit();
		 
		 
        	}
        	catch (Exception e) {
        		xml="<response><status>Notadded</status></response>";
        		e.printStackTrace();
			}
        	
        	//System.out.println(xml);
        }
    if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        	Statement st = connection.createStatement();    
        	CommonModel types_obj=new CommonModel();
        	ArrayList element_types_list=new ArrayList();
        	 element_types_list=types_obj.getElementTypes();
        sql="select * from HRM_PAY_ELEMENT_SUB_TYPES_MST order by pay_element_type_id";
		ResultSet result = st.executeQuery(sql);
		xml+="<response>";
		while (result.next()) {				
		count++;
		xml+="<subid>"+result.getString("PAY_ELEMENT_SUBTYPE_ID")+"</subid>"
		+"<sub_des>"+result.getString("PAY_ELEMENT_SUBTYPE_DESC")+"</sub_des>";
		for(int j=0;j<element_types_list.size();j+=2)
        { 
			String dt=(String)element_types_list.get(j);
		
             if( dt.equals(result.getString("PAY_ELEMENT_TYPE_ID")))
             {
            	 xml+="<element_type>"+(String)element_types_list.get(j+1)+"</element_type>";
             }
           }
           xml+="<LIST_ORDER_SEQ>"+result.getString("LIST_ORDER_SEQ")+"</LIST_ORDER_SEQ>";
		xml+="<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
		}
	if (count == 0) {
	
		xml+="<status>Nodate</status>";
	}
	else{
	xml+="<status>success</status>";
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
        		subid = request.getParameter("subid");
        		sub_des=request.getParameter("sub_des");
        		element_type=request.getParameter("element_type");
        		list=request.getParameter("List_order");
            	
        sql="update HRM_PAY_ELEMENT_SUB_TYPES_MST set " +
        		"PAY_ELEMENT_SUBTYPE_DESC=?,PAY_ELEMENT_TYPE_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD',LIST_ORDER_SEQ=? where PAY_ELEMENT_SUBTYPE_ID=?" ;
    
        PreparedStatement st = connection.prepareStatement(sql);     	
       
        st = connection.prepareStatement(sql);
		st.setString(1, sub_des);
		st.setString(2, element_type);	
		st.setString(3, updatedby);
		st.setTimestamp(4, ts);
		st.setString(5, list);
		st.setString(6, subid);
		st.executeUpdate();
		connection.commit();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure/status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		subid = request.getParameter("subid");    
        	sql="delete from HRM_PAY_ELEMENT_SUB_TYPES_MST where PAY_ELEMENT_SUBTYPE_ID='"+subid+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>Failed</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		
        		subid = request.getParameter("subid");
        		sub_des=request.getParameter("sub_des");
        		element_type=request.getParameter("element_type");
        		list=request.getParameter("List_order");
        		 
        		  sql="update HRM_PAY_ELEMENT_SUB_TYPES_MST set " +
          		"PAY_ELEMENT_SUBTYPE_DESC=?,PAY_ELEMENT_TYPE_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR',LIST_ORDER_SEQ=? where PAY_ELEMENT_SUBTYPE_ID=?" ;
        PreparedStatement st = connection.prepareStatement(sql);    
        st = connection.prepareStatement(sql);
		st.setString(1, sub_des);
		st.setString(2, element_type);	
		st.setString(3, updatedby);
		st.setTimestamp(4, ts);	
		st.setString(5, list);
		st.setString(6, subid);
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>Failed</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        		subid = request.getParameter("subid");       
        	sql="select * from HRM_PAY_ELEMENT_SUB_TYPES_MST where PAY_ELEMENT_SUBTYPE_ID='"+subid+"'" ;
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

    if(strCommand.equalsIgnoreCase("edit"))
        {
        	try{
        		subid = request.getParameter("subid");
        	sql="select * from HRM_PAY_ELEMENT_SUB_TYPES_MST  where PAY_ELEMENT_SUBTYPE_ID='"+subid+"'";
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			xml+="<response><status>success</status><subid>"+result.getString("PAY_ELEMENT_SUBTYPE_ID")+"</subid>"
				+"<sub_des>"+result.getString("PAY_ELEMENT_SUBTYPE_DESC")+"</sub_des>"
				+"<element_type>"+result.getString("PAY_ELEMENT_TYPE_ID")+"</element_type>"
				 +"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
				 +"<LIST_ORDER_SEQ>"+result.getString("LIST_ORDER_SEQ")+"</LIST_ORDER_SEQ> </response>";
		}
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
       // System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
    	 
         try {
             connection=ld.getConnection();
             }
         catch(Exception e) {
             System.out.println("Exception in connection..."+e);
         }   String userid="";
                  try
                 {
                     HttpSession session=request.getSession(false);
                     if(session==null)
                     {
                      //   System.out.println(request.getContextPath()+"/index.jsp");
                         response.sendRedirect(request.getContextPath()+"/index.jsp");
                     }
                     userid=(String)session.getAttribute("UserId");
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
             		String s = "",MyQry="";
             		MyQry="Select Pay_Element_Subtype_Id,Pay_Element_Subtype_Desc,Pay_Element_Type_Name,List_Order_Seq From(Select Pay_Element_Subtype_Id,Pay_Element_Subtype_Desc,Pay_Element_Type_Id,List_Order_Seq From Hrm_Pay_Element_Sub_Types_Mst)A " +
             				" Left Outer Join (Select Pay_Element_Type_Id, Pay_Element_Type_Name " +
             				" From Hrm_Pay_Element_Types_Mst)B On B.Pay_Element_Type_Id=A.Pay_Element_Type_Id order by List_Order_Seq";
             		s=request.getRealPath("/Reports/hrm_pay_ele_sub_mst.jrxml");
             		output=request.getParameter("output");
             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
             //   System.out.println(MyQry);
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Sub_Type_Mst.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Sub_Type_Mst.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Sub_Type_Mst.html\"");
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
             	 else      if (output.equalsIgnoreCase("TXT"))   
                 {
                     response.setContentType("text/plain");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Element_Sub_Type_Mst.txt\"");
                     JRTextExporter exporter = new JRTextExporter();
                     exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                     ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
                     exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,txtReport); 
                     exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Integer(7));
                     exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Integer(11));
                     exporter.exportReport(); 
                     byte []bytes;
                     bytes = txtReport.toByteArray();
                     OutputStream ouputStream = response.getOutputStream();
                  //   System.out.println("bytes.length "+bytes.length);
                     ouputStream.write(bytes, 0, bytes.length);
                     //    ouputStream.flush();
                     ouputStream.close();
                     

                  }
             	}
             	catch(Exception e)
             	{
             		e.printStackTrace();
             	}
    }
}