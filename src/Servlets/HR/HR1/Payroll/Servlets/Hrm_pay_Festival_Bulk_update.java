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

public class Hrm_pay_Festival_Bulk_update extends HttpServlet {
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
	   			int  acc_off_id = Integer.parseInt(request.getParameter("acc_off_id"));
	   			int  unit_code = Integer.parseInt(request.getParameter("unit_code"));
	   			int pro_id=Integer.parseInt(request.getParameter("pro_id"));
	   			String pay_element_id=request.getParameter("pay_element_id");
	   		
	   			System.out.println("values");
	   			System.out.println(pay_group_id);
	   			System.out.println(sub_group_id);
	   			System.out.println(acc_off_id);
	   			System.out.println(unit_code);
		        	 
		        	PreparedStatement st1 = null;
		        String sql = "SELECT aa.pay_bill_group_id, " 
		        +"  aa.pay_bill_subgroup_id, " 
		        +"  aa.EMPLOYEE_ID AS EMPLOYEE_ID, " 
		        +"  aa.ACCOUNTING_UNIT_ID, " 
		        +"  (bb.employee_name " 
		        +"  ||'.' " 
		        +"  ||bb.employee_initial) AS Employee_Name, " 
		        +"  cc.designation         AS Designation " 
		        +"FROM " 
		        +"  (SELECT PAY_BILL_GROUP_ID, " 
		        +"    pay_bill_subgroup_id, " 
		        +"    ACCOUNTING_UNIT_ID, " 
		        +"    EMPLOYEE_ID " 
		        +"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " 
		        +"  WHERE ACCOUNTING_UNIT_ID     = "+unit_code 
		        +"  AND ACCOUNTING_FOR_OFFICE_ID = " +acc_off_id
		        +"  AND PAY_BILL_GROUP_ID        ='"+pay_group_id+"' " 
		        +"  AND PAY_BILL_SUBGROUP_ID     ='"+sub_group_id+"' " 
		        +"  AND EMPLOYEE_ID NOT         IN " 
		        +"    (SELECT employee_id " 
		        +"    FROM HRM_PAY_EMP_RECOVERY_TRN " 
		        +"    WHERE SALARY_PROCESS_ID= "+pro_id 
		        +"    AND pay_element_id     ='"+pay_element_id+"' " 
		        +"    ) " 
		        +"  )aa " 
		        +"LEFT OUTER JOIN " 
		        +"  (SELECT a.employee_id, " 
		        +"    a.employee_name, " 
		        +"    a.employee_initial, " 
		        +"    b.designation_id AS desg " 
		        +"  FROM hrm_mst_employees a, " 
		        +"    hrm_emp_current_posting b " 
		        +"  WHERE a.employee_id=b.employee_id " 
		        +"  )bb " 
		        +"ON aa.employee_id=bb.employee_id " 
		        +"LEFT OUTER JOIN " 
		        +"  (SELECT * FROM hrm_mst_designations " 
		        +"  )cc " 
		        +"ON bb.desg=cc.DESIGNATION_ID " 
		        +"ORDER BY EMPLOYEE_ID ";
		        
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
				+"<Designation>"+result.getString("Designation")+"</Designation>";
				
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
		        {}
			
			    
			  
			  if (command.equalsIgnoreCase("Add")) {
					try {
						
						System.out.println("In Add");
						
				  empids=request.getParameterValues("empids");
				  int offid=Integer.parseInt(request.getParameter("offid"));
				  int cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
				  int syear=Integer.parseInt(request.getParameter("syear"));
				  int smonth=Integer.parseInt(request.getParameter("smonth"));
				  String pay_group_id=request.getParameter("pay_group_id");
				  String pay_bill_subgroup_id=request.getParameter("pay_bill_subgroup_id");
				  String proc_no=request.getParameter("proc_no");
				  String proc_date=request.getParameter("proc_date");
				 
				  int effect_year=Integer.parseInt(request.getParameter("effect_year"));
				  int eff_month=Integer.parseInt(request.getParameter("eff_month"));
				  
				  int pro_id=Integer.parseInt(request.getParameter("pro_id"));
				  String pay_element_id=request.getParameter("pay_element_id");
				  int loan_advance=Integer.parseInt(request.getParameter("loan_advance"));
				  int total_inst=Integer.parseInt(request.getParameter("total_inst"));
				  int advance_amt=loan_advance*total_inst;
				  int curr_inst=Integer.parseInt(request.getParameter("curr_inst"));
				  int bal_amt=advance_amt-loan_advance;
					int bal_inst = total_inst - curr_inst;	
					int bal_amt2=0;
						int j=0;
					
						
						for(int i=0;i<empids.length;i++,j++){
						sql="INSERT " 
						+"INTO HRM_PAY_EMP_RECOVERY_TRN " 
						+"  ( " 
						+"    ACCOUNTING_UNIT_ID, " 
						+"    ACCOUNTING_FOR_OFFICE_ID, " 
						+"    SALARY_YEAR, " 
						+"    SALARY_MONTH, " 
						+"    SALARY_PROCESS_ID, " 
						+"    PAY_BILL_GROUP_ID, " 
						+"    PAY_BILL_SUBGROUP_ID, " 
						+"    EMPLOYEE_ID, " 
						+"    PAY_ELEMENT_ID, " 
						+"    LOAN_ADVANCE_AMOUNT, " 
						+"    TOTAL_NO_INSTALMENTS, " 
						+"    AMT_TOBE_RECOVD_DUR_MONTH, " 
						+"    AMT_RECOVD_DUR_MONTH, " 
						+"    CURRENT_INST_NO, " 
						+"    UPDATED_BY_USER_ID, " 
						+"    UPDATED_DATE, " 
						+"    OFFICE_ID, " 
						+"    PROCESS_FLOW_ID, " 
						+"    IS_RECOVERY_EFFECTED, "
						+"    BAL_TO_BE_RECOVERED, "
						+"    BAL_INST_NO1 ,"
						+"    BAL_INST_REC_AMT1, "
						+"    BAL_INST_NO2 ,"
						+"    BAL_INST_REC_AMT2, "
						+"    REF_DOC_NO, "
						
						+"    EFFECTIVE_FROM_YEAR, "
						+"    EFFECTIVE_FROM_MONTH "
						
						+"  ) " 
						+"  VALUES " 
						+"  ( " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, " 
						+"    ?, "
						+"    ?, " 
						+"    ?, "
						+"    ?, " 
						+"    ?, "
						+"    ?, "
						
						+"    ?, "
						+"    ? "
						
						+"  )";
		
							
					ps = con.prepareStatement(sql);
					
					ps.setInt(1, cmbAcc_UnitCode);
					ps.setInt(2, offid);
					ps.setInt(3, syear);
					ps.setInt(4,smonth);
					ps.setInt(5, pro_id);
					ps.setString(6,pay_group_id);
					ps.setString(7, pay_bill_subgroup_id);
					ps.setString(8, empids[i]);
					ps.setString(9,pay_element_id);
					ps.setInt(10,advance_amt);
					ps.setInt(11, total_inst);
					ps.setInt(12, loan_advance);
					ps.setInt(13,loan_advance);
					ps.setInt(14,curr_inst);
					ps.setString(15, updatedby);
					ps.setTimestamp(16, ts);
					ps.setInt(17,offid);
					ps.setString(18,"CR");
					ps.setString(19,"Y");
					ps.setInt(20,bal_amt);
					ps.setInt(21,bal_inst);
					ps.setInt(22, loan_advance);
					ps.setInt (23,bal_amt2);
					ps.setInt(24,bal_amt2);
					ps.setString(25,proc_no);
					
					ps.setInt (26,effect_year);
					ps.setInt (27,eff_month);
					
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
			  
			  if (command.equalsIgnoreCase("Validate")) {}
			  
			  if (command.equalsIgnoreCase("Delete")) {}
	
			System.out.println(xml);
			out.println(xml);
			out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {}

}