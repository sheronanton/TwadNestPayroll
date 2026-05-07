package Servlets.HR.HR1.Payroll.Reports;



import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;



import javax.servlet.*;
import javax.servlet.http.*;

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



public class HRM_Element_Report extends HttpServlet {
        /**
	 * 
	 */
	private static final long serialVersionUID = 2956361741861565797L;
		//private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
   
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
  
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {                
    	System.out.println("fileType "+request.getParameter("fileType"));
		Connection connection=null;
        try{
        	LoadDriver driver = new LoadDriver();
  			connection = driver.getConnection();                           
        }catch(Exception e){
            System.out.println("Exception in connection..."+e);
        }   
        try{
        	HttpSession session=request.getSession(false);
            if(session==null){
            	response.sendRedirect(request.getContextPath()+"/index.jsp");
              }                  
            }catch(Exception e){
                System.out.println("Redirect Error :"+e);
             }                
                String output="";                
                String payType="";
                String paySubType="";
                try {
                    output=request.getParameter("output");
                    payType=request.getParameter("payType");
                    paySubType=request.getParameter("paySubType");
                }catch(Exception e) {
                    System.out.println("Exception in assigning..."+e);
                }
                try{
            		//Map parameters = new HashMap();
            		String s = "",MyQry="";            		
            		MyQry="SELECT mst.PAY_ELEMENT_ID    AS PAY_ELEMENT_ID, " +
            		"  mst.PAY_ELEMENT_NAME       AS PAY_ELEMENT_NAME, " +
            		"  mst.PAY_ELEMENT_SHORT_NAME AS PAY_ELEMENT_SHORT_NAME, " +
            		"  mst.PAY_ELEMENT_OLD_CODE, " +
            		"  mst.PAY_ELEMENT_TYPE_ID, " +
            		"  mst.ELEMENT_SUB_TYPE, " +
            		"  mst.LIST_SEQ_NO, " +
            		"  mst.PAY_ELEMENT_VAL_CATGE_ID, " +
            		"  mst1.PAY_ELEMENT_TYPE_NAME AS PAY_ELEMENT_TYPE_NAME, " +
            		"  a.PAY_ELEMENT_SUBTYPE_DESC AS PAY_ELEMENT_SUBTYPE_DESC " +
            		"FROM " +
            		"  (SELECT * " +
            		"  FROM HRM_PAY_ELEMENTS_MST " +
            		"  WHERE PAY_ELEMENT_TYPE_ID='"+payType+"'" +
            		"  AND ELEMENT_SUB_TYPE     ='"+paySubType+"'"+
            		"  ORDER BY pay_element_id " +
            		"  )mst " +
            		"LEFT OUTER JOIN " +
            		"  (SELECT PAY_ELEMENT_TYPE_ID, " +
            		"    PAY_ELEMENT_TYPE_NAME " +
            		"  FROM HRM_PAY_ELEMENT_TYPES_MST " +
            		"  )mst1 " +
            		"ON mst.PAY_ELEMENT_TYPE_ID=mst1.PAY_ELEMENT_TYPE_ID " +
            		"LEFT OUTER JOIN " +
            		"  (SELECT PAY_ELEMENT_SUBTYPE_ID, " +
            		"    PAY_ELEMENT_SUBTYPE_DESC " +
            		"  FROM HRM_PAY_ELEMENT_SUB_TYPES_MST " +
            		"  )a " +
            		"ON mst.ELEMENT_SUB_TYPE=a.PAY_ELEMENT_SUBTYPE_ID";
            		s=request.getRealPath("WEB-INF/ReportSrc/pay_element_mst.jrxml");
            		output=request.getParameter("output");
            		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
            		System.out.println(MyQry);
            		JRDesignQuery query=new JRDesignQuery();
            		query.setText(MyQry);
            		jasperDesign.setQuery(query);
            		JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
            		JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
            		ByteArrayOutputStream bout=new ByteArrayOutputStream();
	            	if(output.equalsIgnoreCase("pdf")){
			            	OutputStream os=response.getOutputStream();
			            	response.setContentType("application/pdf");
			            	response.setHeader ("Content-Disposition", "attachment;filename=\"pay_element_mst.pdf\"");
			            	os.write(JasperManager.printReportToPdf(jasperPrint));
			            	os.close();
	            	}else if(output.equalsIgnoreCase("excel")){
	            			response.setContentType("application/vnd.ms-excel");
	            			response.setHeader ("Content-Disposition", "attachment;filename=\"pay_element_mst.xls\"");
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
	            		}else if(output.equalsIgnoreCase("html")){            		
		            		 response.setContentType("text/html");
		            		 response.setHeader ("Content-Disposition", "attachment;filename=\"pay_element_mst.html\"");
		            		 PrintWriter out = response.getWriter();
		            		 JRHtmlExporter exporter = new JRHtmlExporter();            		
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
