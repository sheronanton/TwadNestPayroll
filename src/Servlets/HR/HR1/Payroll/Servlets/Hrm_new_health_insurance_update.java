package Servlets.HR.HR1.Payroll.Servlets;
//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

public class Hrm_new_health_insurance_update extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	ResultSet result=null;
	ResultSet res=null;
	String xml = "";
	int t_id = 0;
	String t_desc;
	String[] empids,noEL,remarks;
	String effect_from;
	String sql;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
	 
		
		
		LoadDriver driver = new LoadDriver();
			con=driver.getConnection();
			CommonModel cm=new CommonModel();
			response.setContentType(CONTENT_TYPE);
			PrintWriter out = response.getWriter();
			response.setHeader("Cache-Control", "no-cache");
			String command;
			PreparedStatement ps=null,ps1=null;
			ResultSet rs=null;
			command = request.getParameter("command");
			int count=0;
			 
	        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
  
			
			java.sql.Timestamp ts=null;
				try {
					ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
				} catch (ParseException e1) {
					
					e1.printStackTrace();
				}
			
			
			
			HttpSession session = request.getSession(false);
			
			System.out.println("command :" + command);
			String updatedby = (String) session.getAttribute("UserId");
			
			
	    	
						
			
			  if(command.equalsIgnoreCase("get_details"))
		        {
		        	try{
		       System.out.println("enter getLoanUpdate");
		       Statement st = con.createStatement();
		       String  pay_group_id = request.getParameter("pay_group_id");
	   			String  sub_group_id = request.getParameter("sub_group_id");
	   			String  acc_off_id = request.getParameter("acc_off_id");
	   			String  unit_code = request.getParameter("unit_code");
	   		
	   			System.out.println("values");
	   			System.out.println(pay_group_id);
	   			System.out.println(sub_group_id);
	   			System.out.println(acc_off_id);
	   			System.out.println(unit_code);
		        	 
		        	PreparedStatement st1 = null;
		       /* String sql = "SELECT aa.pay_bill_group_id, " +
		        "  aa.pay_bill_subgroup_id, " +
		        "  aa.EMPLOYEE_ID AS EMPLOYEE_ID, " +
		        "  aa.ACCOUNTING_UNIT_ID, " +
		        "  (bb.employee_name " +
		        "  ||'.' " +
		        "  ||bb.employee_initial) AS Employee_Name, " +
		        "  cc.designation         AS Designation " +
		        "FROM " +
		        "  (SELECT PAY_BILL_GROUP_ID, " +
		        "    pay_bill_subgroup_id, " +
		        "    ACCOUNTING_UNIT_ID, " +
		        "    EMPLOYEE_ID " +
		        "  FROM hrm_pay_bill_group_emp_link " +
		        "  WHERE accounting_unit_id     ='"+unit_code+ "'" +
		        "  AND accounting_for_office_id ='"+acc_off_id+"' " +
		        "  AND pay_bill_group_id        ='"+pay_group_id+"' " +
		        "  AND PAY_BILL_SUBGROUP_ID     ='"+sub_group_id+"' " +
		        "  AND employee_id NOT        IN " +
		        "    ( SELECT employee_id FROM hrm_pay_nhis_option_mst " +
		        "    ) " +
		        "  )aa " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT a.employee_id, " +
		        "    a.employee_name, " +
		        "    a.employee_initial, " +
		        "    b.designation_id AS desg " +
		        "  FROM hrm_mst_employees a, " +
		        "    hrm_emp_current_posting b " +
		        "  WHERE a.employee_id=b.employee_id " +
		        "  )bb " +
		        "ON aa.employee_id=bb.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT * FROM hrm_mst_designations " +
		        "  )cc " +
		        "ON bb.desg=cc.DESIGNATION_ID " +
		        "ORDER BY EMPLOYEE_ID" ;*/
		        
		        
		        
		        
		        
		        
		        
		        	String sql= "SELECT aa.pay_bill_group_id, " +
		        "  aa.pay_bill_subgroup_id, " +
		        "  aa.EMPLOYEE_ID AS EMPLOYEE_ID, " +
		        "  aa.ACCOUNTING_UNIT_ID, " +
		        "  (bb.employee_name " +
		        "  ||'.' " +
		        "  ||bb.employee_initial)                    AS Employee_Name, " +
		        "  cc.designation                            AS Designation , " +
		        "  DECODE(NHIS_OPTION,NULL,'Y', NHIS_OPTION) AS NHIS_OPTION " +
		        "FROM " +
		        "  (SELECT PAY_BILL_GROUP_ID, " +
		        "    pay_bill_subgroup_id, " +
		        "    ACCOUNTING_UNIT_ID, " +
		        "    EMPLOYEE_ID " +
		        "  FROM hrm_pay_bill_group_emp_link " +
		        "  WHERE accounting_unit_id     ='"+unit_code+ "'" +
		        "  AND accounting_for_office_id ='"+acc_off_id+"' " +
		        "  AND pay_bill_group_id        ='"+pay_group_id+"' " +
		        "  AND PAY_BILL_SUBGROUP_ID     ='"+sub_group_id+"' " +
		        "  )aa " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT employee_id, " +
		        "    NHIS_OPTION " +
		        "  FROM hrm_pay_nhis_option_mst " +
		        "  WHERE NHIS_OPTION='N' " +
		        "  )nh " +
		        "ON nh.employee_id=aa.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT a.employee_id, " +
		        "    a.employee_name, " +
		        "    a.employee_initial, " +
		        "    b.designation_id AS desg " +
		        "  FROM hrm_mst_employees a, " +
		        "    hrm_emp_current_posting b " +
		        "  WHERE a.employee_id=b.employee_id " +
		        "  )bb " +
		        "ON aa.employee_id=bb.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT * FROM hrm_mst_designations " +
		        "  )cc " +
		        "ON bb.desg=cc.DESIGNATION_ID " +
		        "ORDER BY EMPLOYEE_ID";
		        
		        
		        
		        
		        
		        
		        
		        System.out.println(sql);
		        ResultSet result=null;
				 result = st.executeQuery(sql);
				 xml="";
				xml+="<response>";
				
				while (result.next()) 
				{

				count++;
				
				xml+=
				"<Employee_Id>"+result.getString("Employee_Id")+"</Employee_Id>"
				+"<Employee_Name>"+result.getString("Employee_Name")+"</Employee_Name>"
				+"<Designation>"+result.getString("Designation")+"</Designation>"
				+"<NHIS_OPTION>"+result.getString("NHIS_OPTION")+"</NHIS_OPTION>";
				
				}
			

			if (count == 0) 
			{
			
				xml+="<status>Nodata</status>";
			}
			else{
			xml+="<status>success</status>";
			}
			xml+="</response>";
			st.close();
		    	}
		    	catch (Exception e) {
		    		e.printStackTrace();
				}

		    }
			  if(command.equalsIgnoreCase("get_details_Delete"))
					  {

		        	try{
		       System.out.println("enter getLoanUpdate_for delete");
		       Statement st = con.createStatement();
		       String  pay_group_id = request.getParameter("pay_group_id");
	   			String  sub_group_id = request.getParameter("sub_group_id");
	   			String  acc_off_id = request.getParameter("acc_off_id");
	   			String  unit_code = request.getParameter("unit_code");
	   		
	   			System.out.println("values");
	   			System.out.println(pay_group_id);
	   			System.out.println(sub_group_id);
	   			System.out.println(acc_off_id);
	   			System.out.println(unit_code);
		        	 
		        	PreparedStatement st1 = null;
		       /* String sql = "SELECT aa.pay_bill_group_id, " +
		        "  aa.pay_bill_subgroup_id, " +
		        "  aa.EMPLOYEE_ID AS EMPLOYEE_ID, " +
		        "  aa.ACCOUNTING_UNIT_ID, " +
		        "  (bb.employee_name " +
		        "  ||'.' " +
		        "  ||bb.employee_initial) AS Employee_Name, " +
		        "  cc.designation         AS Designation " +
		        "FROM " +
		        "  (SELECT PAY_BILL_GROUP_ID, " +
		        "    pay_bill_subgroup_id, " +
		        "    ACCOUNTING_UNIT_ID, " +
		        "    EMPLOYEE_ID " +
		        "  FROM hrm_pay_bill_group_emp_link " +
		        "  WHERE accounting_unit_id     ='"+unit_code+ "'" +
		        "  AND accounting_for_office_id ='"+acc_off_id+"' " +
		        "  AND pay_bill_group_id        ='"+pay_group_id+"' " +
		        "  AND PAY_BILL_SUBGROUP_ID     ='"+sub_group_id+"' " +
		        "  AND employee_id NOT        IN " +
		        "    ( SELECT employee_id FROM hrm_pay_nhis_option_mst " +
		        "    ) " +
		        "  )aa " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT a.employee_id, " +
		        "    a.employee_name, " +
		        "    a.employee_initial, " +
		        "    b.designation_id AS desg " +
		        "  FROM hrm_mst_employees a, " +
		        "    hrm_emp_current_posting b " +
		        "  WHERE a.employee_id=b.employee_id " +
		        "  )bb " +
		        "ON aa.employee_id=bb.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT * FROM hrm_mst_designations " +
		        "  )cc " +
		        "ON bb.desg=cc.DESIGNATION_ID " +
		        "ORDER BY EMPLOYEE_ID" ;*/
		        
		        
		        
		        
		        
		        
		        
		        	String sql= "SELECT aa.pay_bill_group_id, " +
		        "  aa.pay_bill_subgroup_id, " +
		        "  aa.EMPLOYEE_ID AS EMPLOYEE_ID, " +
		        "  aa.ACCOUNTING_UNIT_ID, " +
		        "  (bb.employee_name " +
		        "  ||'.' " +
		        "  ||bb.employee_initial)                    AS Employee_Name, " +
		        "  cc.designation                            AS Designation , " +
		        "  DECODE(NHIS_OPTION,NULL,'Y', NHIS_OPTION) AS NHIS_OPTION " +
		        "FROM " +
		        "  (SELECT PAY_BILL_GROUP_ID, " +
		        "    pay_bill_subgroup_id, " +
		        "    ACCOUNTING_UNIT_ID, " +
		        "    EMPLOYEE_ID " +
		        "  FROM hrm_pay_bill_group_emp_link " +
		        "  WHERE accounting_unit_id     ='"+unit_code+ "'" +
		        "  AND accounting_for_office_id ='"+acc_off_id+"' " +
		        "  AND pay_bill_group_id        ='"+pay_group_id+"' " +
		        "  AND PAY_BILL_SUBGROUP_ID     ='"+sub_group_id+"' " +
		        "  )aa " +
		        "JOIN " +
		        "  (SELECT employee_id, " +
		        "    NHIS_OPTION " +
		        "  FROM hrm_pay_nhis_option_mst " +
		        "  WHERE NHIS_OPTION='N' " +
		        "  )nh " +
		        "ON nh.employee_id=aa.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT a.employee_id, " +
		        "    a.employee_name, " +
		        "    a.employee_initial, " +
		        "    b.designation_id AS desg " +
		        "  FROM hrm_mst_employees a, " +
		        "    hrm_emp_current_posting b " +
		        "  WHERE a.employee_id=b.employee_id " +
		        "  )bb " +
		        "ON aa.employee_id=bb.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT * FROM hrm_mst_designations " +
		        "  )cc " +
		        "ON bb.desg=cc.DESIGNATION_ID " +
		        "ORDER BY EMPLOYEE_ID";
		        
		        
		        
		        
		        
		        
		        
		        System.out.println(sql);
		        ResultSet result=null;
				 result = st.executeQuery(sql);
				 xml="";
				xml+="<response>";
				
				while (result.next()) 
				{

				count++;
				
				xml+=
				"<Employee_Id>"+result.getString("Employee_Id")+"</Employee_Id>"
				+"<Employee_Name>"+result.getString("Employee_Name")+"</Employee_Name>"
				+"<Designation>"+result.getString("Designation")+"</Designation>"
				+"<NHIS_OPTION>"+result.getString("NHIS_OPTION")+"</NHIS_OPTION>";
				
				}
			

			if (count == 0) 
			{
			
				xml+="<status>Nodata</status>";
			}
			else{
			xml+="<status>success</status>";
			}
			xml+="</response>";
			st.close();
		    	}
		    	catch (Exception e) {
		    		e.printStackTrace();
				}

		    
					  }
			  		
			
			  if(command.equalsIgnoreCase("get_details_validated"))
		        {
		        	try{
		       System.out.println("enter get_details_validated");
		       Statement st = con.createStatement();
		     
	   		
	   			System.out.println("values");
	   			
		        	 
		        	PreparedStatement st1 = null;
		        String sql = "SELECT bb.employee_id AS Employee_Id , " +
		        "  (bb.employee_name " +
		        "  ||'.' " +
		        "  ||bb.employee_initial) AS Employee_Name, " +
		        "  cc.designation         AS designation , " +
		        "  aa.effect_from, " +
		        "  aa.NHIS_OPTION " +
		        "FROM " +
		        "  (SELECT effect_from, " +
		        "    CASE " +
		        "      WHEN NHIS_OPTION='Y' " +
		        "      THEN 'Yes' " +
		        "      ELSE 'No' " +
		        "    END NHIS_OPTION , " +
		        "    EMPLOYEE_ID " +
		        "  FROM HRM_PAY_NHIS_OPTION_MST  where PROCESS_FLOW_ID<>'FR'" +
		        "  )aa " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT a.employee_id, " +
		        "    a.employee_name, " +
		        "    a.employee_initial, " +
		        "    b.designation_id AS desg " +
		        "  FROM hrm_mst_employees a, " +
		        "    hrm_emp_current_posting b " +
		        "  WHERE a.employee_id=b.employee_id " +
		        "  )bb " +
		        "ON aa.employee_id=bb.employee_id " +
		        "LEFT OUTER JOIN " +
		        "  (SELECT * FROM hrm_mst_designations " +
		        "  )cc " +
		        "ON bb.desg=cc.DESIGNATION_ID   order by Employee_Id" ;
		        System.out.println(sql);
		        ResultSet result=null;
				 result = st.executeQuery(sql);
				 
				
				 xml="";
				xml+="<response>";
				
				while (result.next()) 
				{
					 java.sql.Date DateOfFormation4 = result.getDate("effect_from");
						java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
								"dd/MM/yyyy");
						String date14 = sdf4.format(DateOfFormation4);
				count++;
				
				xml+=
				"<Employee_Id>"+result.getString("Employee_Id")+"</Employee_Id>"
				+"<Employee_Name>"+result.getString("Employee_Name")+"</Employee_Name>"
				+"<Designation>"+result.getString("Designation")+"</Designation>"
				+"<effect_from>"+date14+"</effect_from>";
				}
			

			if (count == 0) 
			{
			
				xml+="<status>Nodata</status>";
			}
			else{
			xml+="<status>success</status>";
			}
			xml+="</response>";
			st.close();
		    	}
		    	catch (Exception e) {
		    		e.printStackTrace();
				}

		    }
			
			    
			  
			  if (command.equalsIgnoreCase("Add")) {
					try {
						
						System.out.println("In Add");
						
						empids=request.getParameterValues("empids");
						effect_from=request.getParameter("effect_from");
						System.out.println(effect_from);
						
						
						int j=0;
					
						
						for(int i=0;i<empids.length;i++,j++){
						sql = "insert into HRM_PAY_NHIS_OPTION_MST(EMPLOYEE_ID,EFFECT_FROM,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,NHIS_OPTION)"
							+ "values(?,to_date(?,'dd/mm/yyyy'),?,clock_timestamp(),?,?)";
					ps = con.prepareStatement(sql);
					
					ps.setString(1, empids[i]);
					ps.setString(2, effect_from);
					ps.setString(3, updatedby);
					ps.setString(4, "CR");
					ps.setString(5, "N");
					ps.executeQuery();
						}
						xml = "<response><status>success</status><command>Add</command></response>";
						ps.close();
						con.commit();
					} catch (Exception e) {
						xml = "<response><status>Notadded</status></response>";
						e.printStackTrace();
					}

				}
			  
			  if (command.equalsIgnoreCase("Validate")) {
					try {
						
						System.out.println("In Validate");
						
						empids=request.getParameterValues("empids");
					
						
						
						
						
						for(int i=0;i<empids.length;i++){
						sql = "update HRM_PAY_NHIS_OPTION_MST set UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID=?,NHIS_OPTION=?"
							+ "where EMPLOYEE_ID=?";
					ps = con.prepareStatement(sql);
					
					
					
					ps.setString(1, updatedby);
					ps.setString(2, "FR");
					ps.setString(3, "Y");
					ps.setString(4, empids[i]);
					ps.executeUpdate();
						}
						xml = "<response><status>success</status><command>Validate</command></response>";
						ps.close();
						con.commit();
					} catch (Exception e) {
						xml = "<response><status>Notadded</status></response>";
						e.printStackTrace();
					}

				}
			  
			  if (command.equalsIgnoreCase("Delete")) {
					try {
						
						System.out.println("In Delete");
						
						empids=request.getParameterValues("empids");
					
						
						
						
						
						for(int i=0;i<empids.length;i++){
						sql = "delete from  HRM_PAY_NHIS_OPTION_MST where EMPLOYEE_ID=?";
					ps = con.prepareStatement(sql);
							
					
					ps.setString(1, empids[i]);
					ps.executeUpdate();
						}
						xml = "<response><status>success</status><command>Delete</command></response>";
						ps.close();
						con.commit();
					} catch (Exception e) {
						xml = "<response><status>Notadded</status></response>";
						e.printStackTrace();
					}

				}
	
			System.out.println(xml);
			out.println(xml);
			out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		 
		try {
			HttpSession session = request.getSession(false);
			if (session == null) {
				// System.out.println(request.getContextPath()+"/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");
			}
			// System.out.println(session);
		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		String output = "";
		try {
			output = request.getParameter("output");
		} catch (Exception e) {
			System.out.println("Exception in assigning..." + e);
		}
		try {
			Map parameters = new HashMap();
			String s = "", MyQry = "";
			MyQry = "SELECT bb.employee_id AS Employee_Id , " +
			"  (bb.employee_name " +
			"  ||'.' " +
			"  ||bb.employee_initial) AS Employee_Name, " +
			"  cc.designation         AS designation , " +
			"  aa.effect_from, " +
			"  aa.NHIS_OPTION , " +
			"  aa.PROCESS_FLOW_ID AS Status " +
			"FROM " +
			"  (SELECT effect_from, " +
			"    CASE " +
			"      WHEN NHIS_OPTION='Y' " +
			"      THEN 'Yes' " +
			"      ELSE 'No' " +
			"    END NHIS_OPTION , " +
			"    CASE " +
			"      WHEN PROCESS_FLOW_ID='FR' " +
			"      THEN 'Validated' " +
			"      ELSE 'Not Validated' " +
			"    END PROCESS_FLOW_ID , " +
			"    EMPLOYEE_ID " +
			"  FROM HRM_PAY_NHIS_OPTION_MST " +
			"  )aa " +
			"LEFT OUTER JOIN " +
			"  (SELECT a.employee_id, " +
			"    a.employee_name, " +
			"    a.employee_initial, " +
			"    b.designation_id AS desg " +
			"  FROM hrm_mst_employees a, " +
			"    hrm_emp_current_posting b " +
			"  WHERE a.employee_id=b.employee_id " +
			"  )bb " +
			"ON aa.employee_id=bb.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT * FROM hrm_mst_designations " +
			"  )cc " +
			"ON bb.desg=cc.DESIGNATION_ID";
			s = request.getRealPath("/WEB-INF/ReportSrc/nhis_report.jrxml");
			output = request.getParameter("output");
			JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
			System.out.println(MyQry);
			JRDesignQuery query = new JRDesignQuery();
			query.setText(MyQry);
			jasperDesign.setQuery(query);
			JasperReport jasperReport = JasperManager
					.compileReport(jasperDesign);
			JasperPrint jasperPrint = JasperManager.fillReport(jasperReport,
					null, con);
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			if (output.equalsIgnoreCase("pdf")) {
				OutputStream os = response.getOutputStream();
				response.setContentType("application/pdf");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"nhis_report.pdf\"");
				os.write(JasperManager.printReportToPdf(jasperPrint));
				os.close();
			} else if (output.equalsIgnoreCase("excel")) {
				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"nhis_report.xls\"");
				OutputStream os = response.getOutputStream();
				JRXlsExporter exporterXLS = new JRXlsExporter();
				exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT,
						jasperPrint);
				exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,
						bout);
				exporterXLS.setParameter(
						JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET,
						Boolean.TRUE);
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
				byte[] buf = bout.toByteArray();
				os.write(buf);
				os.close();
			} else if (output.equalsIgnoreCase("html")) {

				response.setContentType("text/html");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"nhis_report.html\"");
				PrintWriter out = response.getWriter();
				JRHtmlExporter exporter = new JRHtmlExporter();
				// File f=new
				// File(getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
				// exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
				exporter
						.setParameter(
								JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,
								false);
				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
						jasperPrint);
				exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
				exporter.exportReport();
				out.flush();
				out.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}