package Servlets.HR.HR1.Payroll.Reports;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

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

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.lang.text.StrSubstitutor;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.Region;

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

public class Hrm_LTA_Report_Ele_det_rep extends HttpServlet {
    private static final String CONTENT_TYPE =
        "text/html; charset=windows-1252";
    Connection connection=null;
    PreparedStatement ps=null;
    ResultSet rs=null;
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws ServletException,
                                                            IOException {
    	
    	
    	try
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
    	         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
//    	         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
    	         Class.forName(strDriver.trim());
    	         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
    	     }
    	     catch(Exception e) {
    	         System.out.println("Exception in connection..."+e);
    	     }   
        	
    		String output=request.getParameter("output");
    		
    		System.out.println("output in output..."+output);
    		
    		
    		int off_id=0;
    		int unit_id=0;
    		int p_year=0;
    		int p_mth=0;
    		int loancode=0;
    		
    		
    		String query="";
    		String lta_type="";
    		String acc_name="";
    		String month_name="";
    		
    		
    		off_id=Integer.parseInt(request.getParameter("officeid"));
    		unit_id=Integer.parseInt(request.getParameter("unit"));
    		p_year=Integer.parseInt(request.getParameter("process_year"));
    		p_mth=Integer.parseInt(request.getParameter("process_month"));
    		lta_type=request.getParameter("lta_type");
    		 
    		
    		
    		
    		
    		
    		
    		
    		String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
    		month_name=monthNames[p_mth-1];
    		
    		
    		
    		
    		
    		String ss="select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id="+unit_id+" and accounting_unit_id not in('999','5','6')order by accounting_unit_name";
    		 ps=connection.prepareStatement(ss);
    		 rs=ps.executeQuery();
    		 while(rs.next())
    		 {
    		 acc_name=rs.getString("accounting_unit_name");
    		 }
    		 
    		 System.out.println("output in output..."+acc_name);
    		 
    		 
    		 String s="SELECT LTA_CODE, " +
    		"  LTA_DESC, " +
    		"  OLD_LOAN_CODE " +
    		" FROM HRM_LTA_TYPE_MST " +
    		" WHERE LTA_CODE='"+lta_type+"'";
    		  ps=connection.prepareStatement(s);
    		 rs=ps.executeQuery();
    		 while(rs.next())
    		 {
    		 loancode=rs.getInt("OLD_LOAN_CODE");
    		 }
    		 
    		 System.out.println("output in output..."+loancode);
    		 
    		 
    		try
    		{
    			query="SELECT decode(A.EMPLOYEE_ID,0,VOUCHER_NO,A.EMPLOYEE_ID) as EMPLOYEE_ID, " +
    					"   decode(empname,null,' ',empname) as empname, " +
    					"   decode(designation,null,' ' ,designation) as designation, " +
    					"  PAY_ELEMENT_NAME, " +
    					"  SANCTIONED_AMOUNT, " +
    					"  TOTAL_NO_INSTALMENTS, " +
    					"  decode(AMT_RECOVD_UPTO_PRV_MONTH,null,' ',AMT_RECOVD_UPTO_PRV_MONTH) as AMT_RECOVD_UPTO_PRV_MONTH, " +
    					"  BAL_TO_BE_RECOVERED, " +
    					"  AMT_TOBE_RECOVD_DUR_MONTH, " +
    					"  AMOUNT_RECOVERED, " +
    					"  CURRENT_INST_NO, " +
    					"  BAL_INST_NO1, " +
    					"  OLD_LOAN_CODE,decode(REMARKS,null,' ',REMARKS) as REMARKS, " +
    					"  LTA_DESC, " +
    					"  PAY_ELEMENT_ID " +
    					"FROM " +
    					"  (SELECT EMPLOYEE_ID, " +
    					"    LTA_CODE, " +
    					"    PAY_ELEMENT_ID, " +
    					"    AMOUNT_RECOVERED, " +
    					"    TOTAL_NO_INSTALMENTS, " +
    					"    AMT_RECOVD_UPTO_PRV_MONTH, " +
    					"    AMT_TOBE_RECOVD_DUR_MONTH, " +
    					"    BAL_TO_BE_RECOVERED, " +
    					"    CURRENT_INST_NO, " +
    					"    BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
    					"  FROM HRM_LTA_RECOVERY_TRN " +
    					"  WHERE ACCOUNTING_UNIT_ID    ="+unit_id+" " +
    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
    					"  AND PROCESS_YEAR            ="+p_year+" " +
    					"  AND PROCESS_MONTH           ="+p_mth+" " +
    					"  AND LTA_CODE                ='"+lta_type+"' " +
    					"  UNION " +
    					"  SELECT EMPLOYEE_ID, " +
    					"    LTA_CODE, " +
    					"    PAY_ELEMENT_ID, " +
    					"    AMOUNT_RECOVERED, " +
    					"    TOTAL_INST_NO   AS TOTAL_NO_INSTALMENTS, " +
    					"    0               AS AMT_RECOVD_UPTO_PRV_MONTH, " +
    					"    0               AS AMT_TOBE_RECOVD_DUR_MONTH, " +
    					"    0               AS BAL_TO_BE_RECOVERED, " +
    					"    CURRENT_INST_NO AS CURRENT_INST_NO, " +
    					"    0               AS BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
    					"  FROM HRM_LTA_RECOVERY_OTHERS " +
    					"  WHERE ACCOUNTING_UNIT_ID     ="+unit_id+" " +
    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
    					"  AND AC_YEAR                ="+p_year+" " +
    					"  AND AC_MONTH              ="+p_mth+" " +
    					"  AND LTA_CODE                ='"+lta_type+"' " +
    					"  UNION " +
    					"  SELECT 0 AS EMPLOYEE_ID, " +
    					"    LTA_CODE, " +
    					"    PAY_ELEMENT_ID, " +
    					"    JOURNAL_AMOUNT AS AMOUNT_RECOVERED, " +
    					"    0              AS TOTAL_NO_INSTALMENTS, " +
    					"    0              AS AMT_RECOVD_UPTO_PRV_MONTH, " +
    					"    0              AS AMT_TOBE_RECOVD_DUR_MONTH, " +
    					"    0              AS BAL_TO_BE_RECOVERED, " +
    					"    0              AS CURRENT_INST_NO, " +
    					"    0              AS BAL_INST_NO1,VOUCHER_NO,'JOURNAL' as REMARKS " +
    					"  FROM HRM_LTA_JOURNAL_TRN " +
    					"  WHERE ACCOUNTING_UNIT_ID     ="+unit_id+" " +
    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
    					"  AND AC_YEAR                 ="+p_year+" " +
    					"  AND AC_MONTH                ="+p_mth+" " +
    					"  AND LTA_CODE                ='"+lta_type+"' " +
    					"  )A " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT EMPLOYEE_ID,LTA_CODE,SANCTIONED_AMOUNT,PAY_ELEMENT_ID FROM HRM_LTA_SANCTION_MST " +
    					"  )b " +
    					"ON a.EMPLOYEE_ID=b.EMPLOYEE_ID and a.PAY_ELEMENT_ID=b.PAY_ELEMENT_ID " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT LTA_CODE,LTA_DESC,OLD_LOAN_CODE FROM HRM_LTA_TYPE_MST " +
    					"  )c " +
    					"ON a.LTA_CODE=c.LTA_CODE " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
    					"  )d " +
    					"ON a.PAY_ELEMENT_ID=d.PAY_ELEMENT_ID " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT employee_id, " +
    					"    employee_name " +
    					"    || '.' " +
    					"    || employee_initial AS empname, " +
    					"    designation " +
    					"  FROM view_employee2 " +
    					"  ) e " +
    					"ON a.EMPLOYEE_ID=e.EMPLOYEE_ID";
    					         
    					
    		}
    		catch(Exception es)
    		{
    			
    		}
    		
    		
    		//System.out.println("output in output..."+output);
    			
    		
    			
    		
    		
    		System.out.println(query);
    		File	reportFile=null;
    		if(output.equalsIgnoreCase("EXCEl"))
			{
				System.out.println("EXCEL");
				
				generateExcelReport(request,response,query,connection);
            	
			}
    		else
    		{
    				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_LTA_Report_Ele_det_rep.jasper"));
    			
    			
    			}
    			
    			if (!reportFile.exists()) {
                     System.out.println("does not exsist");
                     throw new JRRuntimeException("File J not found. The report design must be compiled first.");
                 }
                 JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                 Map map = null;
                 map = new HashMap();
                 map.put("acc_name", acc_name);
                 map.put("loancode", loancode);
                 map.put("p_year", p_year);
                 map.put("p_mth", p_mth);
                 map.put("query", query);
                 map.put("month_words",month_name);
                // map.put("ranks", rank_id);
               //  map.put("nyear", nyear);
               //  map.put("title", tilte);
                // map.put("orderby", orderBy);
                // map.put("printservice", printService);
                 
                 JasperPrint jasperPrint =JasperFillManager.fillReport(jasperReport, map,connection);
                 System.out.println("pdf generated");
                 byte buf[] =JasperExportManager.exportReportToPdf(jasperPrint);
                 response.setContentType("application/pdf");
                 response.setContentLength(buf.length);
                 response.setHeader("Content-Disposition","attachment;filename=\"Long Term Advance Schedule.pdf\"");
                 OutputStream out = response.getOutputStream();
                 out.write(buf, 0, buf.length);
                 out.close();
    		}
    		
    	
    	catch(Exception e)
    	{
    		
    	}
    	
    }


    

	private void generateExcelReport(HttpServletRequest request,
			HttpServletResponse response, String query,
			Connection connection2) {
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 try
		 {
			 int cols=0;
			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFSheet sheet =  hwb.createSheet("ServiceRecord");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 sheet.addMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 rowhead.createCell((short) 0).setCellValue("Long Term Advance Schedule");
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			
			 
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("Ecode");
			 rowhead.createCell((short) 2).setCellValue("Employee Name");	
			 rowhead.createCell((short) 3).setCellValue("Designation");
			 rowhead.createCell((short) 4).setCellValue("LTA Name");		
			 rowhead.createCell((short) 5).setCellValue("Loan Amount");	
			 rowhead.createCell((short) 6).setCellValue("Toatl Ins");
			 rowhead.createCell((short) 7).setCellValue("Amt Rec Upto Previous Month");
			 rowhead.createCell((short) 8).setCellValue("Balance to be Rec");
			 rowhead.createCell((short) 9).setCellValue("Amount to be rec");	
			 rowhead.createCell((short) 10).setCellValue("This Month Recovery");
			 rowhead.createCell((short) 11).setCellValue("Current Inst");
			 rowhead.createCell((short) 12).setCellValue("Balance Inst");
			 rowhead.createCell((short) 13).setCellValue("Remarks");
			 //rowhead.createCell((short) 9).setCellValue("Amount to be rec");
			
			
			 int i=0;
			 int emp_id=0;
			 String ecode_ename="";
			 String desig_name="";
			 String ename="";
			 String loan_code="";
			 String lta_name="";
			 int loan_amt=0;
			 int tot_inst=0;
			 int amt_rec_up_mth=0;
			 int amt_rec_cur_mth=0;
			 int bal=0;
			 int inst_recor=0;
			 int bal_inst=0;
			 int month_rec=0;
			 String remarks="";
			String amt_rec_upto_mth="";
			int bal_amt=0;
			 int amt_rec_dur_mth=0;
			 int cur_mth_recov=0; 
			int cur_inst_no=0;
			int bal_inst_no=0;		         
			 ps=con.prepareStatement(query);
			 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	i++;
				 	RowNo++;
				 	emp_id=rs.getInt("EMPLOYEE_ID");		                        
                    ename=rs.getString("empname");
                    desig_name=rs.getString("designation");
                    String pay_ele_name =rs.getString("PAY_ELEMENT_NAME");
                    loan_amt=rs.getInt("SANCTIONED_AMOUNT");
                    tot_inst=rs.getInt("TOTAL_NO_INSTALMENTS");
                     amt_rec_upto_mth=rs.getString("AMT_RECOVD_UPTO_PRV_MONTH");
                     bal_amt=rs.getInt("BAL_TO_BE_RECOVERED");
                     amt_rec_dur_mth=rs.getInt("AMT_TOBE_RECOVD_DUR_MONTH"); 
                     cur_mth_recov=rs.getInt("AMOUNT_RECOVERED"); 
                     cur_inst_no=rs.getInt("CURRENT_INST_NO"); 
                     bal_inst_no=rs.getInt("BAL_INST_NO1"); 
                     remarks=rs.getString("REMARKS");
                     
					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(emp_id);
					rowhead.createCell((short) 2).setCellValue(ename);	
					rowhead.createCell((short) 3).setCellValue(desig_name);
					rowhead.createCell((short) 4).setCellValue(pay_ele_name);	
					rowhead.createCell((short) 5).setCellValue(loan_amt);
					rowhead.createCell((short) 6).setCellValue(tot_inst);
					rowhead.createCell((short) 7).setCellValue(amt_rec_upto_mth);
					rowhead.createCell((short) 8).setCellValue(bal_amt);
					rowhead.createCell((short) 9).setCellValue(amt_rec_dur_mth);
					rowhead.createCell((short) 10).setCellValue(cur_mth_recov);
					rowhead.createCell((short) 11).setCellValue(cur_inst_no);
					rowhead.createCell((short) 12).setCellValue(bal_inst_no);
					rowhead.createCell((short) 13).setCellValue(remarks);
					//rowhead.createCell((short) 8).setCellValue(Join_Date_Design);
					//rowhead.createCell((short) 9).setCellValue(date_of_join_office);
					////rowhead.createCell((short) 10).setCellValue(Retire_Date);	
					
				 
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Long Term Advance Schedule.xls\"");
		     ServletOutputStream fileOut = response.getOutputStream();
		     hwb.write(fileOut);
		     fileOut.close();
			
		 }
		 catch(Exception e)
		 {
			 System.out.println(e);
		 }
		
		
	}

	public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws ServletException,
                                                           IOException {}


}
