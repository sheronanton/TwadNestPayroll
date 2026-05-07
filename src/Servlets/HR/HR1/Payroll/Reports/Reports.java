package Servlets.HR.HR1.Payroll.Reports;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

public class Reports {

	public void downloadReports(JasperPrint jasperPrint, String rtype,
			HttpServletResponse response) {
		// TODO Auto-generated method stub

		// TODO Auto-generated method stub
		try
		{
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
        	
        	System.out.println("inside PDF");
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
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
		}
	
	}

	
	
	
	
}
