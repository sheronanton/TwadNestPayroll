package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

public class HRM_Pay_Range_Rows_7th extends HttpServlet 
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
		Connection connection = null;

		ResultSet results3 = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			if (strCommand.equalsIgnoreCase("Get")) {
				xml = "Database Service not Available";
			} else {
				xml = "<response><status>success</status><value>databaseError</value></response>";
			}
			pw.write(xml);
			pw.flush();
			pw.close();
			return;
		}

		int count = 0;
		String classcode = "", txtPayRangeStart = "", txtPayRangeEnd = "", elementid = "", SHORT_NAME = "";
	//	String userid = (String) session.getAttribute("UserId");
       int orderSeqNo=0;

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				txtPayRangeStart = request.getParameter("txtPayRangeStart");
				txtPayRangeEnd = request.getParameter("txtPayRangeEnd");
				elementid = request.getParameter("ApplicableElement");
				orderSeqNo=Integer.parseInt(request.getParameter("orderSeqNo"));
				sql = "select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where element_sub_type='ALW' and PAY_ELEMENT_ID=?";
				PreparedStatement st = connection.prepareStatement(sql);
				st.setString(1, elementid);
				results3 = st.executeQuery();
				while (results3.next()) {
					SHORT_NAME = results3.getString("PAY_ELEMENT_SHORT_NAME");
				}
				st.close();
				results3.close();
				sql = "insert into HRM_PAY_RANGE_ROWS_MST_7TH (PAY_RANGE_CODE,PAY_RANGE_START,PAY_RANGE_END,APPLICABLE_ELEMENT_ID,APPLICABLE_ELEMENT_ALIAS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_STATUS_ID,ORDER_SEQ_NO)"
						+ "values(?,?,?,?,?,?,?,?,?)";
				st = connection.prepareStatement(sql);
				st.setString(1, classcode);
				st.setString(2, txtPayRangeStart);
				st.setString(3, txtPayRangeEnd);
				st.setString(4, elementid);
				st.setString(5, SHORT_NAME);
				st.setString(6, updatedby);
				st.setTimestamp(7, ts);
				st.setString(8, "CR");
				st.setInt(9, orderSeqNo);
				
				st.executeQuery();
				xml = "<response><status>success</status><value>added</value></response>";
				st.close();
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("Get")) {
			try {
				int j = 0;
				String elementName = "";
				Statement st = connection.createStatement();
				PreparedStatement st1 = null;
				sql = "select * from HRM_PAY_RANGE_ROWS_MST_7TH order by REGEXP_SUBSTR(PAY_RANGE_CODE,'[A-Za-z]{0,}'),TO_NUMBER(REGEXP_SUBSTR(PAY_RANGE_CODE,'[0-9]+'))";
				xml += "<response>";
				ResultSet result = st.executeQuery(sql);
				while (result.next()) {
					try {
						sql = "select PAY_ELEMENT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
						st1 = connection.prepareStatement(sql);
						st1.setString(1,
								result.getString("APPLICABLE_ELEMENT_ID"));

						ResultSet result1 = st1.executeQuery();
						if (result1.next()) {
							elementName = result1.getString("PAY_ELEMENT_NAME");
						}
					} catch (Exception e) {
						e.printStackTrace();
					}

					count++;
					xml += "<PROCESS_FLOW_STATUS_ID>"
							+ result.getString("PROCESS_FLOW_STATUS_ID")
							+ "</PROCESS_FLOW_STATUS_ID>" + "<PAY_RANGE_CODE>"
							+ result.getString("PAY_RANGE_CODE")
							+ "</PAY_RANGE_CODE>" + "<PAY_RANGE_START>"
							+ result.getString("PAY_RANGE_START")
							+ "</PAY_RANGE_START>" + "<PAY_RANGE_END>"
							+ result.getString("PAY_RANGE_END")
							+ "</PAY_RANGE_END>" + "<elementName>"
							+ elementName + "</elementName>"
							+ "<orderSeq>"
							+ result.getInt("ORDER_SEQ_NO") + "</orderSeq>";
							
							
				}
		
				if (count == 0) {
					xml += "<status>Nodate</status>";
				} else {
					xml += "<status>sucess</status>";
				}
				xml += "</response>";
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("update")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				txtPayRangeStart = request.getParameter("txtPayRangeStart");
				txtPayRangeEnd = request.getParameter("txtPayRangeEnd");
				elementid = request.getParameter("ApplicableElement");
				orderSeqNo=Integer.parseInt(request.getParameter("orderSeqNo"));
				sql = "select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
				PreparedStatement st = connection.prepareStatement(sql);
				st.setString(1, elementid);
				results3 = st.executeQuery();
				while (results3.next()) {
					SHORT_NAME = results3.getString("PAY_ELEMENT_SHORT_NAME");
				}
				st.close();
				sql = "update HRM_PAY_RANGE_ROWS_MST_7TH set PAY_RANGE_START=?,PAY_RANGE_END=?,APPLICABLE_ELEMENT_ID=?,APPLICABLE_ELEMENT_ALIAS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,ORDER_SEQ_NO=?,PROCESS_FLOW_STATUS_ID='MD' where PAY_RANGE_CODE=?";
				st = connection.prepareStatement(sql);
				st.setString(1, txtPayRangeStart);
				st.setString(2, txtPayRangeEnd);
				st.setString(3, elementid);
				st.setString(4, SHORT_NAME);
				st.setString(5, updatedby);
				st.setTimestamp(6, ts);
				st.setInt(7, orderSeqNo);
				st.setString(8, classcode);
				st.executeQuery();
				xml = "<response><status>success</status><value>update</value></response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("delete")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				sql = "delete from HRM_PAY_RANGE_ROWS_MST_7TH where PAY_RANGE_CODE='"
						+ classcode + "'";
				Statement st = connection.createStatement();
				st.execute(sql);
				xml = "<response><status>success</status><value>delete</value></response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("check")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				sql = "select * from HRM_PAY_RANGE_ROWS_MST_7TH where PAY_RANGE_CODE='"
						+ classcode + "'";
				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				if (rs.next()) {
					xml = "<response><status>success</status><value>existing</value></response>";
				} else {
					xml = "<response><status>success</status><value>Notexisting</value></response>";
				}
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("validate")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				txtPayRangeStart = request.getParameter("txtPayRangeStart");
				txtPayRangeEnd = request.getParameter("txtPayRangeEnd");
				elementid = request.getParameter("ApplicableElement");
				orderSeqNo=Integer.parseInt(request.getParameter("orderSeqNo"));
				sql = "select PAY_ELEMENT_SHORT_NAME from hrm_pay_elements_mst where PAY_ELEMENT_ID=?";
				PreparedStatement st = connection.prepareStatement(sql);
				st.setString(1, elementid);
				results3 = st.executeQuery();
				while (results3.next()) {
					SHORT_NAME = results3.getString("PAY_ELEMENT_SHORT_NAME");
				}
				st.close();
				sql = "update HRM_PAY_RANGE_ROWS_MST_7TH set PAY_RANGE_START=?,PAY_RANGE_END=?,APPLICABLE_ELEMENT_ID=?,APPLICABLE_ELEMENT_ALIAS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID='FR',ORDER_SEQ_NO=? where PAY_RANGE_CODE=?";
				st = connection.prepareStatement(sql);
				st.setString(1, txtPayRangeStart);
				st.setString(2, txtPayRangeEnd);
				st.setString(3, elementid);
				st.setString(4, SHORT_NAME);
				st.setString(5, updatedby);
				st.setTimestamp(6, ts);
				st.setString(8, classcode);
				st.setInt(7, orderSeqNo);
				st.executeQuery();
				xml = "<response><status>success</status><value>validate</value></response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("edit")) {
			try {
				classcode = request.getParameter("txtClassCode") != null ? request
						.getParameter("txtClassCode").trim() : "";
				classcode = classcode.replaceAll(" ", "");
				sql = "Select Pay_Range_Code,ORDER_SEQ_NO,PAY_RANGE_START,PAY_RANGE_END,Applicable_Element_Id,Process_Flow_Status_Id,Element_Sub_Type,Pay_Element_Type_Id From "
						+ " (Select * From HRM_PAY_RANGE_ROWS_MST_7TH Where Pay_Range_Code='"
						+ classcode
						+ "' )A Left Outer Join (Select Pay_Element_Id,Pay_Element_Type_Id,Element_Sub_Type From Hrm_Pay_Elements_Mst)B On B.Pay_Element_Id=A.Applicable_Element_Id";
				Statement st = connection.createStatement();
				ResultSet result = st.executeQuery(sql);
				while (result.next()) {
					xml = "<response><status>success</status><value>no</value><txtClassCode>"
							+ result.getString("PAY_RANGE_CODE")
							+ "</txtClassCode>"
							+ "<txtPayRangeStart>"
							+ result.getString("PAY_RANGE_START")
							+ "</txtPayRangeStart>"
							+ "<txtPayRangeEnd>"
							+ result.getString("PAY_RANGE_END")
							+ "</txtPayRangeEnd>"
							+ "<Pay_Element_Id>"
							+ result.getString("Element_Sub_Type")
							+ "</Pay_Element_Id>"
							+ "<Pay_Element_Type_Id>"
							+ result.getString("Pay_Element_Type_Id")
							+ "</Pay_Element_Type_Id>"
							+ "<ApplicableElement>"
							+ result.getString("APPLICABLE_ELEMENT_ID")
							+ "</ApplicableElement>"
							+ "<ordseq>"
							+ result.getInt("ORDER_SEQ_NO")
							+ "</ordseq>"
							+ "<ProcessFlow>"
							+ result.getString("PROCESS_FLOW_STATUS_ID")
							+ "</ProcessFlow></response>";
				}

			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("SubType")) {
			try {
				String txtPayEleType = request.getParameter("txtPayEleType");
				sql = "select PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC,LIST_ORDER_SEQ from HRM_PAY_ELEMENT_SUB_TYPES_MST where PAY_ELEMENT_TYPE_ID='"
						+ txtPayEleType
						+ "' and PROCESS_FLOW_ID='FR' AND PAY_ELEMENT_SUBTYPE_ID not in('PAY','MSE') ORDER BY LIST_ORDER_SEQ  ";
				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				xml = "<response><status>success</status>";
				while (rs.next()) {
					xml += "<PAY_ELEMENT_SUBTYPE_ID>"
							+ rs.getString("PAY_ELEMENT_SUBTYPE_ID")
							+ "</PAY_ELEMENT_SUBTYPE_ID><PAY_ELEMENT_SUBTYPE_DESC>"
							+ rs.getString("PAY_ELEMENT_SUBTYPE_DESC")
							+ "</PAY_ELEMENT_SUBTYPE_DESC>";
				}
				xml += "</response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("EleName")) {

			try {
				String txtPayEleType = request.getParameter("txtPayEleType");
					sql = "SELECT Pay_Element_Id, " +
						"  Pay_Element_Name " +
						"FROM Hrm_Pay_Elements_Mst " +
						"WHERE Element_Sub_Type='"+txtPayEleType+"' " +
						"AND Process_Flow_Id   ='CR' and pay_element_id in('E06','E07') ";

				
				System.out.println("sql----->"+sql);

				ResultSet rs = null;
				Statement st = connection.createStatement();
				rs = st.executeQuery(sql);
				xml = "<response><status>success</status>";
				while (rs.next()) {
					xml += "<PAY_ELEMENT_ID>" + rs.getString("PAY_ELEMENT_ID")
							+ "</PAY_ELEMENT_ID><PAY_ELEMENT_NAME>"
							+ rs.getString("PAY_ELEMENT_NAME")
							+ "</PAY_ELEMENT_NAME>";
				}
				xml += "</response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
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
                         response.sendRedirect(request.getContextPath()+"/index.jsp");
                     }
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
                 File reportFile=null;
                 try{

         			reportFile = new File(getServletContext().getRealPath(
         					"/Reports/HRM_Pay_Range_Rows_7th.jasper"));

         			if (!reportFile.exists())
         				throw new JRRuntimeException(
         						"File J not found. The report design must be compiled first.");

         			JasperReport jasperReport = (JasperReport) JRLoader
         					.loadObject(reportFile.getPath());
         			JasperPrint jasperPrint = JasperFillManager.fillReport(
         					jasperReport, null, connection);
         			if (output.equalsIgnoreCase("HTML")) {
         				response.setContentType("text/html");
         				response.setHeader("Content-Disposition",
         						"attachment;filename=\"Pay Range Rows.html\"");
         				PrintWriter out = response.getWriter();
         				JRHtmlExporter exporter = new JRHtmlExporter();
         				exporter.setParameter(
         						JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN, false);
         				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
         						jasperPrint);
         				exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
         				exporter.exportReport();
         				out.flush();
         				out.close();
         			} else if (output.equalsIgnoreCase("PDF")) {
         				byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
         				response.setContentType("application/pdf");
         				response.setContentLength(buf.length);
         				response.setHeader("Content-Disposition",
         						"attachment;filename=\"Pay Range Rows.pdf\"");
         				OutputStream out = response.getOutputStream();
         				out.write(buf, 0, buf.length);
         				out.close();
         			} else if (output.equalsIgnoreCase("EXCEL")) {

         				response.setContentType("application/vnd.ms-excel");
         				response.setHeader("Content-Disposition",
         						"attachment;filename=\"Pay Range Rows.xls\"");
         				JRXlsExporter exporterXLS = new JRXlsExporter();
         				exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT,
         						jasperPrint);

         				ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
         				exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,
         						xlsReport);
         				exporterXLS.setParameter(
         						JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET,
         						Boolean.FALSE);
         				exporterXLS.setParameter(
         						JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE,
         						Boolean.TRUE);
         				exporterXLS.setParameter(
         						JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND,
         						Boolean.FALSE);
         				exporterXLS
         						.setParameter(
         								JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS,
         								Boolean.TRUE);
         				exporterXLS.exportReport();
         				byte[] bytes;
         				bytes = xlsReport.toByteArray();
         				ServletOutputStream ouputStream = response.getOutputStream();
         				ouputStream.write(bytes, 0, bytes.length);
         				ouputStream.flush();
         				ouputStream.close();

         			} else if (output.equalsIgnoreCase("TXT")) {

         				response.setContentType("text/plain");
         				response.setHeader("Content-Disposition",
         						"attachment;filename=\"Pay Range Rows.txt\"");

         				JRTextExporter exporter = new JRTextExporter();
         				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
         						jasperPrint);
         				ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
         				exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,
         						txtReport);
         				exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH,
         						new Integer(200));
         				exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT,
         						new Integer(50));
         				exporter.exportReport();

         				byte[] bytes;
         				bytes = txtReport.toByteArray();
         				ServletOutputStream ouputStream = response.getOutputStream();
         				ouputStream.write(bytes, 0, bytes.length);
         				ouputStream.flush();
         				ouputStream.close();

         			}

         		}
             	catch(Exception e)
             	{
             		e.printStackTrace();
             	}
    }
}
