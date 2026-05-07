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
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;

public class Hrm_Lnadv_payele_link_mst extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	PreparedStatement ps = null, lstatement, Pstatement;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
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

			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
					+ strportno.trim() + ":" + strsid.trim();

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			lstatement = connection
					.prepareStatement("select LOAN_DESC from HRM_LNADV_LOANS_MST where LOAN_CODE=?");
			Pstatement = connection
					.prepareStatement("select pay_element_name from (select PAY_ELEMENT_ID,pay_element_name from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='RCP' or ELEMENT_SUB_TYPE='RCI' AND PAY_ELEMENT_TYPE_ID='D')e where  e.PAY_ELEMENT_ID=?");

		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("java");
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
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		int count = 0;
		String loancode = "", ass_pay_id = "", recovery = "";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				loancode = request.getParameter("loancode").trim();
				ass_pay_id = request.getParameter("ass_pay_id");
				recovery = request.getParameter("recovery");

				sql = "insert into HRM_LNADV_PAYELEMENT_LINK_MST(LOAN_CODE,PAY_ELEMENT_CODE,RECOVERY_OF_PRN_INT,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)"
						+ "values(?,?,?,?,?,?)";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setString(1, loancode);
				st.setString(2, ass_pay_id);
				st.setString(3, recovery);
				st.setString(4, updatedby);
				st.setTimestamp(5, ts);
				st.setString(6, "CR");
				st.executeQuery();
				xml = "<response><status>success</status><value>added</value></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		if (strCommand.equalsIgnoreCase("Get")) {
			try {

				Statement st = connection.createStatement();
				// CommonModel types_obj=new CommonModel();
				// ArrayList element_types_list=new ArrayList();
				// element_types_list=types_obj.getElementTypes();

				sql = "select * from HRM_LNADV_PAYELEMENT_LINK_MST order by LOAN_CODE";
				ResultSet result = st.executeQuery(sql);
				xml += "<response>";
				while (result.next()) {
					count++;
					ass_pay_id = request.getParameter("ass_pay_id");
					recovery = request.getParameter("recovery");

					lstatement.setString(1, result.getString("LOAN_CODE"));
					ResultSet strs = lstatement.executeQuery();
					if(strs.next())
					{
					xml += "<loancode>" + strs.getString("LOAN_DESC") + "</loancode>";
					xml += "<loancodeid>" + result.getString("LOAN_CODE")
							+ "</loancodeid>";
					
					
					Pstatement.setString(1, result
							.getString("PAY_ELEMENT_CODE"));
					ResultSet strs1 = Pstatement.executeQuery();
					if(strs1.next())
					{
					xml += "<ass_pay_id>" + strs1.getString(1)
							+ "</ass_pay_id>";
					xml += "<ass_pay_id_id>" + result
					.getString("PAY_ELEMENT_CODE")
					+ "</ass_pay_id_id>";
					String snn = "";
					if (result.getString("RECOVERY_OF_PRN_INT").equals("Pri")) {
						snn = "Principle";
					} else {
						snn = "Interest";
					}
					xml += "<recovery>" + snn + "</recovery>";
					xml += "<PROCESS_FLOW_ID>"
							+ result.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>";
					}
				}

				}
				System.out.println(xml);
				if (count == 0) {

					xml += "<status>Nodate</status>";
				} else {
					xml += "<status>success</status>";
				}
				xml += "</response>";
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

		if (strCommand.equalsIgnoreCase("update")) {
			try {
				loancode = request.getParameter("loancode");
				ass_pay_id = request.getParameter("ass_pay_id");
				recovery = request.getParameter("recovery");

				sql = "update HRM_LNADV_PAYELEMENT_LINK_MST set "
						+ "RECOVERY_OF_PRN_INT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD' where LOAN_CODE=? AND PAY_ELEMENT_CODE=?";

				PreparedStatement st = connection.prepareStatement(sql);
				System.out.println(sql);
				st = connection.prepareStatement(sql);
				// st.setString(1, ass_pay_id);
				st.setString(1, recovery);
				st.setString(2, updatedby);
				st.setTimestamp(3, ts);
				st.setString(4, loancode);
				st.setString(5, ass_pay_id);
				st.executeUpdate();

				connection.commit();
				xml = "<response><status>success</status><value>update</value></response>";
			} catch (Exception e) {
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("delete")) {
			try {
				loancode = request.getParameter("loancode");
				ass_pay_id = request.getParameter("ass_pay_id");
				
				sql = "delete from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"
						+ loancode + "' AND PAY_ELEMENT_CODE='"+ass_pay_id+"'";
				// System.out.println(sql);
				Statement st = connection.createStatement();
				st.execute(sql);
				xml = "<response><status>success</status><value>delete</value></response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("validate")) {
			try {

				loancode = request.getParameter("loancode");
				ass_pay_id = request.getParameter("ass_pay_id");
				recovery = request.getParameter("recovery");
				// LOAN_CODE,PAY_ELEMENT_CODE,RECOVERY_OF_PRN_INT,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID
				sql = "update HRM_LNADV_PAYELEMENT_LINK_MST set "
						+ "RECOVERY_OF_PRN_INT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='FR' where LOAN_CODE=?"+"AND PAY_ELEMENT_CODE=?";
						
				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);

				st.setString(1, recovery);
				st.setString(2, updatedby);
				st.setTimestamp(3, ts);
				st.setString(4, loancode);
				st.setString(5, ass_pay_id);
				st.executeUpdate();

				xml = "<response><status>success</status><value>validate</value></response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("check")) {
			try {
				loancode = request.getParameter("loancode");
				ass_pay_id = request.getParameter("ass_pay_id");
				sql = "select * from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"
						+ loancode
						+ "'AND PAY_ELEMENT_CODE='"
						+ ass_pay_id
						+ "'";
				// System.out.println(sql);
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
		//        
		//       
		if (strCommand.equalsIgnoreCase("edit")) {
			System.out.println("edit call");
			try {
				loancode = request.getParameter("loancode");
				ass_pay_id = request.getParameter("ass_pay_id_id");
				sql = "select * from HRM_LNADV_PAYELEMENT_LINK_MST where LOAN_CODE='"
						+ loancode + "' AND PAY_ELEMENT_CODE='"+ass_pay_id+"'";
				
				System.out.println(sql);
				Statement st = connection.createStatement();
				ResultSet result1 = st.executeQuery(sql);
				xml = "<response><status>success</status>";
				while (result1.next()) {

					xml += "<loancode>" + result1.getString("LOAN_CODE")
							+ "</loancode>" + "<ass_pay_id>"
							+ result1.getString("PAY_ELEMENT_CODE")
							+ "</ass_pay_id>";
					xml += "<recovery>"
							+ result1.getString("RECOVERY_OF_PRN_INT")
							+ "</recovery>";
					xml += "<PROCESS_FLOW_ID>"
							+ result1.getString("PROCESS_FLOW_ID")
							+ "</PROCESS_FLOW_ID>";

				}
				xml += "</response>";
				System.out.println(xml);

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
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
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
    		Map<String, String> parameters = new HashMap<String, String>();
    		String s = "",MyQry="";
    		MyQry="select case when RECOVERY_OF_PRN_INT='Pri' then 'Principle' else 'Interest' end rec,LOAN_DESC,pay_element_name  from"
    		+ " (select * from(select * from HRM_LNADV_PAYELEMENT_LINK_MST)tb1"
    		+		" left outer join  (SELECT PAY_ELEMENT_ID,pay_element_name FROM HRM_PAY_ELEMENTS_MST WHERE ELEMENT_SUB_TYPE ='RCP'"
    		+		  " OR ELEMENT_SUB_TYPE ='RCI'"
    		+		 " AND PAY_ELEMENT_TYPE_ID='D'"
    		+		 ")e "
    		+		"on e.PAY_ELEMENT_ID=tb1.PAY_ELEMENT_CODE)tb2"
    		+		" left outer join (select LOAN_DESC,LOAN_CODE from HRM_LNADV_LOANS_MST)tb3 on tb3.LOAN_CODE=tb2.LOAN_CODE";

    		 System.out.println(MyQry);
    		s=request.getRealPath("/WEB-INF/ReportSrc/payelement_link_mst.jrxml");
    		output=request.getParameter("output");
    		System.out.println("output"+output);
    	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
       System.out.println(MyQry);
    	JRDesignQuery query=new JRDesignQuery();
    	query.setText(MyQry);
    	jasperDesign.setQuery(query);
    	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
    	String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/")+File.separator;
    	parameters.put("SUBREPORT_DIR",path);
    	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, connection);
       ByteArrayOutputStream bout=new ByteArrayOutputStream();
    	if(output.equalsIgnoreCase("pdf"))
    	{
    	OutputStream os=response.getOutputStream();
    	response.setContentType("application/pdf");
    	response.setHeader ("Content-Disposition", "attachment;filename=\"payelement_link_master.pdf\"");
    	os.write(JasperManager.printReportToPdf(jasperPrint));
    	os.close();
    	}
    	else if(output.equalsIgnoreCase("excel"))
    	{
    		response.setContentType("application/vnd.ms-excel");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"payelement_link_master.xls\"");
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
    		
    		 response.setContentType("text/html");
    		 response.setHeader ("Content-Disposition", "attachment;filename=\"payelement_link_master.html\"");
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
