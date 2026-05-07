package Servlets.HR.HR1.Payroll.Reports;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;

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
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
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

public class Hrm_LTA_Trail_balance_det_rep extends HttpServlet 
{
    private static final String CONTENT_TYPE =
        "text/html; charset=windows-1252";
    Connection connection=null;
    PreparedStatement ps=null;
    ResultSet rs=null;
    public void init(ServletConfig config) throws ServletException 
    {
        super.init(config);
    }

    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws ServletException,
                                                            IOException
      {
    	
    	  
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
    	        // ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
    	         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

    	         Class.forName(strDriver.trim());
    	         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
    	     }
    	     catch(Exception e) {
    	         System.out.println("Exception in connection..."+e);
    	     }   
        	
    		String output=request.getParameter("output");
    		
    		//System.out.println("output in output. fff.."+output);
    		
    		
    	//	int off_id=0;
    		int a_code=0;
    		int fromYear=0;
    		int toYear=0;
    	//	int loancode=0;
    		
    		
    //		String query="";
    		String lta_type="";
    //		String acc_name="";
   // 		String month_name="";
    		
    		
//    		off_id=Integer.parseInt(request.getParameter("officeid"));
    		a_code=Integer.parseInt(request.getParameter("a_code"));
    		fromYear=Integer.parseInt(request.getParameter("fromyr"));
    		toYear=Integer.parseInt(request.getParameter("toyr"));
    		lta_type=request.getParameter("lta_type");
    		 
    		lta_type="'"+lta_type+"'";;
    				
    		
    		
    		//System.out.println("---->"+lta_type);
    		
    		
    		
//    		String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
//    		//month_name=monthNames[p_mth-1];
//    		
    		int loancode=0;
    		 String s="SELECT LTA_CODE, " +
    		"  LTA_DESC, " +
    		"  AC_HEAD_CODE " +
    		" FROM HRM_LTA_TYPE_MST " +
    		" WHERE LTA_CODE="+lta_type+"";
    		 PreparedStatement ps1=connection.prepareStatement(s);
    		ResultSet rs1=ps1.executeQuery();
    		//System.out.println("---->"+s);
    		 while(rs1.next())
    		 {
    		     loancode=rs1.getInt("AC_HEAD_CODE");
    		 }
    		
    		String sql="";
    		
    		
    		sql="SELECT AA.PROCESS_YEAR,(AA.PROCESS_YEAR+1) as FINYAEAR, " +
    				"  AA.PROCESS_MONTH,MONTH_DESC, " +
    				"  LTA_DESC, " +
    				"  AA.LTA_CODE, " +
    				"  coalesce(TB_CREDIT,0)                   AS TB_CREDIT, " +
    				"  coalesce(TB_DEBIT,0)                    AS TB_DEBIT, " +
    				"  coalesce(AMT_REC,0)                     AS AMT_REC, " +
    				"  (coalesce(AMT,0))                       AS AMT, " +
    				"  (coalesce(TB_CREDIT,0) -coalesce(AMT_REC,0)) AS DIF_CREDIT, " +
    				"  (coalesce(TB_DEBIT,0)  -coalesce(AMT,0))     AS DIF_DEBIT, " +
    				"  AC_HEAD_CODE " +
    				"FROM " +
    				"  (SELECT SUM(TOTAL) AS AMT_REC, " +
    				"    LTA_CODE, " +
    				"    PROCESS_YEAR, " +
    				"    PROCESS_MONTH " +
    				"  FROM " +
    				"    (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
    				"      LTA_CODE, " +
    				"      PROCESS_YEAR, " +
    				"      PROCESS_MONTH " +
    				"    FROM HRM_LTA_RECOVERY_TRN " +
    				"    WHERE ( (PROCESS_YEAR ="+fromYear+" " +
    				"    AND PROCESS_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
    				"    OR (PROCESS_YEAR     ="+toYear+" " +
    				"    AND PROCESS_MONTH    IN (1,2,3)) ) " +
    				"    AND LTA_CODE          ="+lta_type+" " +
    				"    GROUP BY LTA_CODE, " +
    				"      PROCESS_YEAR, " +
    				"      PROCESS_MONTH " +
    				"    UNION ALL " +
    				"    SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
    				"      LTA_CODE, " +
    				"      AC_YEAR, " +
    				"      AC_MONTH " +
    				"    FROM HRM_LTA_RECOVERY_OTHERS " +
    				"    WHERE ( (AC_YEAR ="+fromYear+" " +
    				"    AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
    				"    OR (AC_YEAR      ="+toYear+" " +
    				"    AND AC_MONTH    IN (1,2,3)) ) " +
    				"    AND LTA_CODE     ="+lta_type+" " +
    				"    GROUP BY LTA_CODE, " +
    				"      AC_YEAR, " +
    				"      AC_MONTH " +
    				"    UNION ALL " +
    				"    SELECT SUM(JOURNAL_AMOUNT) AS TOTAL , " +
    				"      LTA_CODE, " +
    				"      AC_YEAR, " +
    				"      AC_MONTH " +
    				"    FROM HRM_LTA_JOURNAL_TRN " +
    				"    WHERE ( (AC_YEAR ="+fromYear+" " +
    				"    AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
    				"    OR (AC_YEAR      ="+toYear+" " +
    				"    AND AC_MONTH    IN (1,2,3)) ) " +
    				"    AND LTA_CODE     ="+lta_type+" " +
    				"    GROUP BY LTA_CODE, " +
    				"      AC_YEAR, " +
    				"      AC_MONTH " +
    				"    ) " +
    				"  GROUP BY LTA_CODE, " +
    				"    PROCESS_YEAR, " +
    				"    PROCESS_MONTH " +
    				"  )AA " +
    				"LEFT OUTER JOIN " +
    				"  (SELECT SUM(JOURNAL_AMOUNT) AS amt, " +
    				"    LTA_CODE, " +
    				"    AC_YEAR, " +
    				"    AC_MONTH " +
    				"  FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
    				"  WHERE ( (AC_YEAR ="+fromYear+" " +
    				"  AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
    				"  OR (AC_YEAR      ="+toYear+" " +
    				"  AND AC_MONTH    IN (1,2,3)) ) " +
    				"  AND LTA_CODE     ="+lta_type+" " +
    				"  GROUP BY LTA_CODE, " +
    				"    AC_YEAR, " +
    				"    AC_MONTH " +
    				"  )DD " +
    				"ON AA.PROCESS_YEAR  =DD.AC_YEAR " +
    				"AND AA.PROCESS_MONTH=DD.AC_MONTH " +
    				"LEFT OUTER JOIN " +
    				"  (SELECT SUM(Current_Month_Credit) AS TB_CREDIT, " +
    				"    Cashbook_Month, " +
    				"    Cashbook_Year " +
    				"  FROM Fas_Trial_Balance " +
    				"  WHERE ( ( Cashbook_Year ="+fromYear+" " +
    				"  AND Cashbook_Month     IN (4,5,6,7,8,9,10,11,12)) " +
    				"  OR (Cashbook_Year      ="+toYear+" " +
    				"  AND Cashbook_Month     IN (1,2,3)) ) " +
    				"  AND Account_Head_Code   = "+a_code+" " +
    				"  GROUP BY Cashbook_Month, " +
    				"    Cashbook_Year " +
    				"  )E " +
    				"ON E.Cashbook_Year  =AA.PROCESS_YEAR " +
    				"AND E.Cashbook_Month=AA.PROCESS_MONTH " +
    				"LEFT OUTER JOIN " +
    				"  (SELECT SUM(CURRENT_MONTH_DEBIT) AS TB_DEBIT, " +
    				"    Cashbook_Month, " +
    				"    Cashbook_Year " +
    				"  FROM Fas_Trial_Balance " +
    				"  WHERE ( ( Cashbook_Year ="+fromYear+" " +
    				"  AND Cashbook_Month     IN (4,5,6,7,8,9,10,11,12)) " +
    				"  OR (Cashbook_Year      ="+toYear+" " +
    				"  AND Cashbook_Month     IN (1,2,3)) ) " +
    				"  AND Account_Head_Code    = "+a_code+" " +
    				"  GROUP BY Cashbook_Month, " +
    				"    Cashbook_Year " +
    				"  )F " +
    				"ON F.Cashbook_Year  =AA.PROCESS_YEAR " +
    				"AND F.Cashbook_Month=AA.PROCESS_MONTH " +
    				"LEFT OUTER JOIN " +
    				"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
    				"  )C " +
    				"ON C.LTA_CODE=AA.LTA_CODE " +
    				"LEFT OUTER JOIN " +
    				"  (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
    				"  )D " +
    				"ON AA.PROCESS_MONTH=D.MONTH_ID" ;
    		
    		//System.out.println("sql-->"+sql);
    		
    		 String qrys="SELECT AC_YEAR, " +
    				 "  AC_MONTH, " +
    				 "  MONTH_DESC, " +
    				 "  tot_supamt, " +
    				 "  TRANS_TYPE, " +
    				 "  SUM( " +
    				 "  CASE " +
    				 "    WHEN TRANS_TYPE='CR' " +
    				 "    THEN tot_supamt " +
    				 "    ELSE 0 " +
    				 "  END) AS TRANS_TYPE_CR, " +
    				 "  SUM( " +
    				 "  CASE " +
    				 "    WHEN TRANS_TYPE='DB' " +
    				 "    THEN tot_supamt " +
    				 "    ELSE 0 " +
    				 "  END) AS TRANS_TYPE_DB " +
    				 "FROM " +
    				 "  (SELECT ACCOUNTING_UNIT_ID, " +
    				 "    ACCOUNTING_FOR_OFFICE_ID, " +
    				 "    AC_YEAR, " +
    				 "    AC_MONTH, " +
    				 "    TRANS_TYPE, " +
    				 "    PAY_ELEMENT_ID, " +
    				 "    SUM(JOURNAL_AMOUNT) AS tot_supamt " +
    				 "  FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
    				 "  WHERE ( (AC_YEAR ="+fromYear+" " +
    				 "  AND AC_MONTH    IN (4,5,6,7,8,9,10,11,12)) " +
    				 "  OR (AC_YEAR      ="+toYear+" " +
    				 "  AND AC_MONTH    IN (1,2,3)) ) " +
    				 "  AND TRANS_TYPE  IN('DB','CR') " +
    				 "  AND lta_code     ="+lta_type+" " +
    				 "  GROUP BY ACCOUNTING_UNIT_ID, " +
    				 "    ACCOUNTING_FOR_OFFICE_ID, " +
    				 "    AC_YEAR, " +
    				 "    AC_MONTH, " +
    				 "    TRANS_TYPE, " +
    				 "    PAY_ELEMENT_ID " +
    				 "  )A " +
    				 "LEFT OUTER JOIN " +
    				 "  (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
    				 "  )D " +
    				 "ON A.AC_MONTH=D.MONTH_ID " +
    				 "GROUP BY AC_YEAR, " +
    				 "  AC_MONTH, " +
    				 "  MONTH_DESC, " +
    				 "  tot_supamt, " +
    				 "  TRANS_TYPE";
    		 
    		 
    		 System.out.println("qrys===>"+qrys);
    		 
    		 BigDecimal sup_tb_cr = new BigDecimal(122);
    		 BigDecimal sup_tb_db = new BigDecimal(123);
    		 
    		 
    		  String qrysql=" select hrm_lta_supplement_amt("+toYear+",3,"+loancode+") as sup_amt,HRM_LTA_SUPPLEMENT_AMT_DB("+toYear+",3,"+loancode+") as tot_sup_db from dual";
    		  
    		  System.out.println("qrysql===>"+qrysql);
    		  
    		  PreparedStatement pes=connection.prepareStatement(qrysql);
    		  ResultSet  res=pes.executeQuery();
    		  while(res.next())
    		  {
    			  sup_tb_cr=res.getBigDecimal("sup_amt");
    			  sup_tb_db=res.getBigDecimal("tot_sup_db");
    		  }
    		  
    		 // System.out.println("sup_tb_cr-->"+sup_tb_cr);
    		 // System.out.println("sup_tb_db-->"+sup_tb_db);
    		  
    		  
    		  
//    		String ss="select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id="+unit_id+" and accounting_unit_id not in('999','5','6')order by accounting_unit_name";
//    		 ps=connection.prepareStatement(ss);
//    		 rs=ps.executeQuery();
//    		 while(rs.next())
//    		 {
//    		 acc_name=rs.getString("accounting_unit_name");
//    		 }
//    		 
//    		 System.out.println("output in output..."+acc_name);
//    		 
//    		 
//    		 String s="SELECT LTA_CODE, " +
//    		"  LTA_DESC, " +
//    		"  OLD_LOAN_CODE " +
//    		" FROM HRM_LTA_TYPE_MST " +
//    		" WHERE LTA_CODE='"+lta_type+"'";
//    		  ps=connection.prepareStatement(s);
//    		 rs=ps.executeQuery();
//    		 while(rs.next())
//    		 {
//    		 loancode=rs.getInt("OLD_LOAN_CODE");
//    		 }
//    		 
//    		 System.out.println("output in output..."+loancode);
//    		 
//    		 
//    		try
//    		{
//    			query="SELECT decode(A.EMPLOYEE_ID,0,VOUCHER_NO,A.EMPLOYEE_ID) as EMPLOYEE_ID, " +
//    					"   decode(empname,null,' ',empname) as empname, " +
//    					"   decode(designation,null,' ' ,designation) as designation, " +
//    					"  PAY_ELEMENT_NAME, " +
//    					"  SANCTIONED_AMOUNT, " +
//    					"  TOTAL_NO_INSTALMENTS, " +
//    					"  decode(AMT_RECOVD_UPTO_PRV_MONTH,null,' ',AMT_RECOVD_UPTO_PRV_MONTH) as AMT_RECOVD_UPTO_PRV_MONTH, " +
//    					"  BAL_TO_BE_RECOVERED, " +
//    					"  AMT_TOBE_RECOVD_DUR_MONTH, " +
//    					"  AMOUNT_RECOVERED, " +
//    					"  CURRENT_INST_NO, " +
//    					"  BAL_INST_NO1, " +
//    					"  OLD_LOAN_CODE,decode(REMARKS,null,' ',REMARKS) as REMARKS, " +
//    					"  LTA_DESC, " +
//    					"  PAY_ELEMENT_ID " +
//    					"FROM " +
//    					"  (SELECT EMPLOYEE_ID, " +
//    					"    LTA_CODE, " +
//    					"    PAY_ELEMENT_ID, " +
//    					"    AMOUNT_RECOVERED, " +
//    					"    TOTAL_NO_INSTALMENTS, " +
//    					"    AMT_RECOVD_UPTO_PRV_MONTH, " +
//    					"    AMT_TOBE_RECOVD_DUR_MONTH, " +
//    					"    BAL_TO_BE_RECOVERED, " +
//    					"    CURRENT_INST_NO, " +
//    					"    BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
//    					"  FROM HRM_LTA_RECOVERY_TRN " +
//    					"  WHERE ACCOUNTING_UNIT_ID    ="+unit_id+" " +
//    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
//    					"  AND PROCESS_YEAR            ="+p_year+" " +
//    					"  AND PROCESS_MONTH           ="+p_mth+" " +
//    					"  AND LTA_CODE                ='"+lta_type+"' " +
//    					"  UNION " +
//    					"  SELECT EMPLOYEE_ID, " +
//    					"    LTA_CODE, " +
//    					"    PAY_ELEMENT_ID, " +
//    					"    AMOUNT_RECOVERED, " +
//    					"    TOTAL_INST_NO   AS TOTAL_NO_INSTALMENTS, " +
//    					"    0               AS AMT_RECOVD_UPTO_PRV_MONTH, " +
//    					"    0               AS AMT_TOBE_RECOVD_DUR_MONTH, " +
//    					"    0               AS BAL_TO_BE_RECOVERED, " +
//    					"    CURRENT_INST_NO AS CURRENT_INST_NO, " +
//    					"    0               AS BAL_INST_NO1, 0 as VOUCHER_NO,REMARKS " +
//    					"  FROM HRM_LTA_RECOVERY_OTHERS " +
//    					"  WHERE ACCOUNTING_UNIT_ID     ="+unit_id+" " +
//    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
//    					"  AND AC_YEAR                ="+p_year+" " +
//    					"  AND AC_MONTH              ="+p_mth+" " +
//    					"  AND LTA_CODE                ='"+lta_type+"' " +
//    					"  UNION " +
//    					"  SELECT 0 AS EMPLOYEE_ID, " +
//    					"    LTA_CODE, " +
//    					"    PAY_ELEMENT_ID, " +
//    					"    JOURNAL_AMOUNT AS AMOUNT_RECOVERED, " +
//    					"    0              AS TOTAL_NO_INSTALMENTS, " +
//    					"    0              AS AMT_RECOVD_UPTO_PRV_MONTH, " +
//    					"    0              AS AMT_TOBE_RECOVD_DUR_MONTH, " +
//    					"    0              AS BAL_TO_BE_RECOVERED, " +
//    					"    0              AS CURRENT_INST_NO, " +
//    					"    0              AS BAL_INST_NO1,VOUCHER_NO,'JOURNAL' as REMARKS " +
//    					"  FROM HRM_LTA_JOURNAL_TRN " +
//    					"  WHERE ACCOUNTING_UNIT_ID     ="+unit_id+" " +
//    					//"  AND ACCOUNTING_FOR_OFFICE_ID="+off_id+" " +
//    					"  AND AC_YEAR                 ="+p_year+" " +
//    					"  AND AC_MONTH                ="+p_mth+" " +
//    					"  AND LTA_CODE                ='"+lta_type+"' " +
//    					"  )A " +
//    					"LEFT OUTER JOIN " +
//    					"  (SELECT EMPLOYEE_ID,LTA_CODE,SANCTIONED_AMOUNT,PAY_ELEMENT_ID FROM HRM_LTA_SANCTION_MST " +
//    					"  )b " +
//    					"ON a.EMPLOYEE_ID=b.EMPLOYEE_ID and a.PAY_ELEMENT_ID=b.PAY_ELEMENT_ID " +
//    					"LEFT OUTER JOIN " +
//    					"  (SELECT LTA_CODE,LTA_DESC,OLD_LOAN_CODE FROM HRM_LTA_TYPE_MST " +
//    					"  )c " +
//    					"ON a.LTA_CODE=c.LTA_CODE " +
//    					"LEFT OUTER JOIN " +
//    					"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
//    					"  )d " +
//    					"ON a.PAY_ELEMENT_ID=d.PAY_ELEMENT_ID " +
//    					"LEFT OUTER JOIN " +
//    					"  (SELECT employee_id, " +
//    					"    employee_name " +
//    					"    || '.' " +
//    					"    || employee_initial AS empname, " +
//    					"    designation " +
//    					"  FROM view_employee2 " +
//    					"  ) e " +
//    					"ON a.EMPLOYEE_ID=e.EMPLOYEE_ID";
//    					         
//    					
//    		}
//    		catch(Exception es)
//    		{
//    			
//    		}
//    		
//    		
//    		//System.out.println("output in output..."+output);
//    			
    		
    			
    		
    		
    		System.out.println("sql----->"+sql);
    		File	reportFile=null;
    		if(output.equalsIgnoreCase("EXCEl"))
			{
				generateExcelReport(request,response,sql,connection,qrys,fromYear,toYear,qrysql);           	
			}
    		else
    		{
    			
    				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_LTA_Trail_balance_det_rep.jasper"));
    		}

			String reportsDirPath = request.getRealPath("/WEB-INF/ReportSrc/");
            String s1=reportsDirPath+"/";
            
            System.out.println("s1--->"+s1);
            
            
    			if (!reportFile.exists()) 
    			{
                     throw new JRRuntimeException("File J not found. The report design must be compiled first.");
                 }
                 JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                
                 Map map = null;
                 map = new HashMap();
                 map.put("query", sql);
                 map.put("fromyear", fromYear);
                 map.put("toyear", toYear);
                 map.put("lta_type", lta_type);
                 map.put("SUBREPORT_DIR", s1);
                 map.put("sup_tb_cr", sup_tb_cr);
                 map.put("sup_tb_db", sup_tb_db);
                 
                 JasperPrint jasperPrint =JasperFillManager.fillReport(jasperReport, map,connection);
                 byte buf[] =JasperExportManager.exportReportToPdf(jasperPrint);
                 response.setContentType("application/pdf");
                 response.setContentLength(buf.length);
                 response.setHeader("Content-Disposition","attachment;filename=\"Long Term Advance Schedule.pdf\"");
                 OutputStream out = response.getOutputStream();
                 out.write(buf, 0, buf.length);
                 out.close();
    		  
    		/*if(output.equalsIgnoreCase("EXCEl"))
  			{
  				generateExcelReport(request,response,sql,connection,qrys,fromYear,toYear,qrysql);           	
  			}*/
    		}
    		
    	
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	
    }


    

	@SuppressWarnings("deprecation")
	private void generateExcelReport(HttpServletRequest request,
			HttpServletResponse response, String sql,
			Connection connection2,String qrys,int fromYear,int toYear,String qrysql) 
	{
		
		
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 PreparedStatement pss=null;
		 ResultSet resr=null;
		 try
		 {
			 String montharray[]={"Jan","Feb","Mar","Apr","May","June","July","Aug","Sep","Oct","Nov","Dec"};
			 
			 int cols=0;
			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFCellStyle style = hwb.createCellStyle();
		     style.setFillBackgroundColor(HSSFColor.GREY_25_PERCENT.index);
			 HSSFSheet sheet =  hwb.createSheet("ServiceRecord");		
			 HSSFRow rowhead=  null;
			 HSSFFont font = hwb.createFont();
			 font.setColor(HSSFColor.BLUE.index);
			 font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			 style.setAlignment(style.ALIGN_CENTER);
		     style.setFont(font);
		     
		 	HSSFCellStyle style1 = hwb.createCellStyle();
			HSSFFont font1 = hwb.createFont();
			font1.setColor(HSSFColor.BROWN.index);
			font1.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style1.setAlignment(style1.ALIGN_CENTER);
			style1.setFont(font1);
		     
			HSSFCellStyle style2 = hwb.createCellStyle();
			HSSFFont font2 = hwb.createFont();
			font2.setColor(HSSFColor.BROWN.index);
			font2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style2.setAlignment(style2.ALIGN_CENTER);
			style2.setFont(font2);
			
			HSSFCellStyle style3 = hwb.createCellStyle();
			HSSFFont font3 = hwb.createFont();
			font3.setColor(HSSFColor.BROWN.index);
			font3.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style3.setAlignment(style3.ALIGN_CENTER);
			style3.setFont(font3);
			
			HSSFCellStyle style4 = hwb.createCellStyle();
			HSSFFont font4 = hwb.createFont();
			font4.setColor(HSSFColor.BROWN.index);
			font4.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style4.setAlignment(style4.ALIGN_CENTER);
			style4.setFont(font4);
			
			HSSFCellStyle style5 = hwb.createCellStyle();
			HSSFFont font5 = hwb.createFont();
			font5.setColor(HSSFColor.BROWN.index);
			font5.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style5.setAlignment(style5.ALIGN_CENTER);
			style5.setFont(font5);
			
			HSSFCellStyle style6 = hwb.createCellStyle();
			HSSFFont font6 = hwb.createFont();
			font6.setColor(HSSFColor.BROWN.index);
			font6.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style6.setAlignment(style6.ALIGN_CENTER);
			style6.setFont(font6);
		     
			
			HSSFCellStyle style7 = hwb.createCellStyle();
			HSSFFont font7 = hwb.createFont();
			font7.setColor(HSSFColor.BROWN.index);
			font7.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style7.setAlignment(style7.ALIGN_CENTER);
			style7.setFont(font7);


			HSSFCellStyle style8 = hwb.createCellStyle();
			HSSFFont font8 = hwb.createFont();
			font8.setColor(HSSFColor.PINK.index);
			font8.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style8.setFont(font8);
		     
			
			HSSFCellStyle style9 = hwb.createCellStyle();
			HSSFFont font9 = hwb.createFont();
			font9.setColor(HSSFColor.GREEN.index);
			font9.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style9.setFont(font9);
			
			
			HSSFCellStyle style10 = hwb.createCellStyle();
			HSSFFont font10 = hwb.createFont();
			font10.setColor(HSSFColor.GREY_80_PERCENT.index);
			font10.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style10.setFont(font10);
			
			
			
			 rowhead=   sheet.createRow((short)RowNo);
			 sheet.addMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 HSSFCell cell=rowhead.createCell((short) 0);
			 cell.setCellValue("Long Term Advance Trial balance "+fromYear+"-"+toYear+"");
			 cell.setCellStyle(style);
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			
			 HSSFCell cell1=rowhead.createCell((short) 0);
			 cell1.setCellValue("Sl.No");
			 cell1.setCellStyle(style1);
			 
			 HSSFCell cell2=rowhead.createCell((short) 1);
			 cell2.setCellValue("Ac Year/month");
			 cell2.setCellStyle(style2);
			 
			 HSSFCell cell3=rowhead.createCell((short) 2);
			 cell3.setCellValue("Trail Balance Debit");
			 cell3.setCellStyle(style3);
			 
			 HSSFCell cell4=rowhead.createCell((short) 3);
			 cell4.setCellValue("Trail Balance Credit");
			 cell4.setCellStyle(style4);
			 
			 HSSFCell cell5=rowhead.createCell((short) 4);
			 cell5.setCellValue("LTA Debit");
			 cell5.setCellStyle(style5);
			 
			 HSSFCell cell6=rowhead.createCell((short) 5);
			 cell6.setCellValue("LTA Credit");
			 cell6.setCellStyle(style6);
			 
			 HSSFCell cell7=rowhead.createCell((short) 6);
			 cell7.setCellValue("Diff Debit");
			 cell7.setCellStyle(style7);
			 
			 HSSFCell cell8=rowhead.createCell((short) 7);
     		 cell8.setCellValue("Diff Credit");
			 cell8.setCellStyle(style7);
			 
//			 rowhead.createCell((short) 0).setCellValue("S.No");
//			 rowhead.createCell((short) 1).setCellValue("Ac Year/month");
//			 rowhead.createCell((short) 2).setCellValue("Trail Balance Debit");	
//			 rowhead.createCell((short) 3).setCellValue("Trail Balance Credit");
//			 rowhead.createCell((short) 4).setCellValue("LTA Debit");		
//			 rowhead.createCell((short) 5).setCellValue("LTA Credit");	
//			 rowhead.createCell((short) 6).setCellValue("Diff Debit");
//			 rowhead.createCell((short) 7).setCellValue("Diff Credit");

			
				 int yr=0;
	             int mth=0;
				 int i=0;
				 int emp_id=0;
			     int tb_debit=0;
		         int tb_credit=0;
		         int lta_debit=0;
		         int lta_credit=0;
		         int diff_debit=0;
		         int diff_credit=0;
		         int tot_tb_debit=0;
		         int tot_tb_credit=0;
		         int tot_lta_debit=0;
		         int tot_lta_credit=0;
		         int tot_diff_debit=0;
		         int tot_diff_credit=0;
		         
			 ps=con.prepareStatement(sql);
			 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	  i++;
				 	  RowNo++;
				 	  yr  =rs.getInt("PROCESS_YEAR");
                      mth =rs.getInt("PROCESS_MONTH");
                      tb_debit=rs.getInt("TB_DEBIT");
                      tb_credit=rs.getInt("TB_CREDIT");
                      lta_debit=rs.getInt("AMT");
                      lta_credit=rs.getInt("AMT_REC");
                      diff_debit=rs.getInt("DIF_DEBIT");
                      diff_credit=rs.getInt("DIF_CREDIT");
                      String mth_name=montharray[mth-1];
                   
                      String sal_yr_mth=mth_name+" / "+yr;
                  
	                  tot_tb_debit=tot_tb_debit+tb_debit;
	                  tot_tb_credit=tot_tb_credit+tb_credit;
	                  tot_lta_debit=tot_lta_debit+lta_debit;
	                  tot_lta_credit=tot_lta_credit+lta_credit;
	                  tot_diff_debit=tot_tb_debit-tot_lta_debit;
	                  tot_diff_credit=tot_tb_credit-tot_lta_credit;
//                  
//                  System.out.println("tot_tb_debit-->"+tot_tb_debit);
//                  System.out.println("tot_tb_credit-->"+tot_tb_credit);
//                  System.out.println("tot_lta_debit-->"+tot_lta_debit);
//                  System.out.println("tot_lta_credit-->"+tot_lta_credit);
//                  System.out.println("tot_diff_debit-->"+tot_diff_debit);
//                  System.out.println("tot_diff_credit-->"+tot_diff_credit);
                
                  
					  rowhead=   sheet.createRow((short)RowNo);
					
					  
	                  HSSFCell cell9=rowhead.createCell((short) 0);
	                  cell9.setCellValue(i);
	                  cell9.setCellStyle(style8);
	                  
	                  HSSFCell cell10=rowhead.createCell((short) 1);
	                  cell10.setCellValue(sal_yr_mth);
	                  cell10.setCellStyle(style8);
	                  
	                  HSSFCell cell11=rowhead.createCell((short) 2);
	                  cell11.setCellValue(tb_debit);
	                  cell11.setCellStyle(style8);

	                  HSSFCell cell12=rowhead.createCell((short) 3);
	                  cell12.setCellValue(tb_credit);
	                  cell12.setCellStyle(style8);
	                  
	                  HSSFCell cell13=rowhead.createCell((short) 4);
	                  cell13.setCellValue(lta_debit);
	                  cell13.setCellStyle(style8);
	                  
	                  HSSFCell cell14=rowhead.createCell((short) 5);
	                  cell14.setCellValue(lta_credit);
	                  cell14.setCellStyle(style8);
	                  
	                  HSSFCell cell15=rowhead.createCell((short) 6);
	                  cell15.setCellValue(diff_debit);
	                  cell15.setCellStyle(style8);
	                  
	                  HSSFCell cell16=rowhead.createCell((short) 7);
	                  cell16.setCellValue(diff_credit);
	                  cell16.setCellStyle(style8);
					
					//rowhead.createCell((short) 0).setCellValue(i);
//					rowhead.createCell((short) 1).setCellValue(sal_yr_mth);
//					rowhead.createCell((short) 2).setCellValue(tb_debit);	
//					rowhead.createCell((short) 3).setCellValue(tb_credit);
//					rowhead.createCell((short) 4).setCellValue(lta_debit);	
//					rowhead.createCell((short) 5).setCellValue(lta_credit);
//					rowhead.createCell((short) 6).setCellValue(diff_debit);
//					rowhead.createCell((short) 7).setCellValue(diff_credit);
					
					
					
					
//					rowhead.createCell((short) 8).setCellValue(bal_amt);
//					rowhead.createCell((short) 9).setCellValue(amt_rec_dur_mth);
//					rowhead.createCell((short) 10).setCellValue(cur_mth_recov);
//					rowhead.createCell((short) 11).setCellValue(cur_inst_no);
//					rowhead.createCell((short) 12).setCellValue(bal_inst_no);
//					rowhead.createCell((short) 13).setCellValue(remarks);
					//rowhead.createCell((short) 8).setCellValue(Join_Date_Design);
					//rowhead.createCell((short) 9).setCellValue(date_of_join_office);
					////rowhead.createCell((short) 10).setCellValue(Retire_Date);	
					
				 
			 }
			 rowhead=sheet.createRow((short)RowNo+1);
			 sheet.addMergedRegion(new Region(RowNo+1,(short)0,RowNo,(short)1));
			 
			 
			 HSSFCell cell16=rowhead.createCell((short) 0);
			 cell16.setCellValue("Regular Sub Total");
			 cell16.setCellStyle(style1);
			 
			 HSSFCell cell17=rowhead.createCell((short) 2);
			 cell17.setCellValue(tot_tb_debit);
			 cell17.setCellStyle(style9);
			 
			 HSSFCell cell18=rowhead.createCell((short) 3);
			 cell18.setCellValue(tot_tb_credit);
			 cell18.setCellStyle(style9);
			 
			 
			 HSSFCell cell19=rowhead.createCell((short) 4);
			 cell19.setCellValue(tot_lta_debit);
			 cell19.setCellStyle(style9);
			 
			 HSSFCell cell20=rowhead.createCell((short) 5);
			 cell20.setCellValue(tot_lta_credit);
			 cell20.setCellStyle(style9);
			 
			 HSSFCell cell29=rowhead.createCell((short) 6);
			 cell29.setCellValue(tot_diff_debit);
			 cell29.setCellStyle(style9);
			 
			 
			 HSSFCell cell35=rowhead.createCell((short) 7);
			 cell35.setCellValue(tot_diff_credit);
			 cell35.setCellStyle(style9);
			 
			 RowNo++;
			// rowhead.createCell((short) 0).setCellValue("Sub Total");
			 
			 
			 
//			 sheet.addMergedRegion(new Region(15,(short)0,RowNo,(short)1));
//			 rowhead.createCell((short) 0).setCellValue("Sub Total");
//			 rowhead.createCell((short) 2).setCellValue(tot_tb_debit);
//			 rowhead.createCell((short) 3).setCellValue(tot_tb_credit);
//			 rowhead.createCell((short) 4).setCellValue(tot_lta_debit);
//			 rowhead.createCell((short) 5).setCellValue(tot_lta_credit);
			 
			 rowhead=   sheet.createRow((short)RowNo+2);
			 sheet.addMergedRegion(new Region(RowNo+2,(short)0,RowNo,(short)8));
			 HSSFCell cell21=rowhead.createCell((short) 0);
			 cell21.setCellValue("Supplement Data");
			 cell21.setCellStyle(style);
             
		//	 rowhead.createCell((short) 0).setCellValue("Supplement Data");
     		 int sup_fas_db=0;
			 int sup_fas_cr=0;
			 int sub_lta_tot=0;
			 int k=0;
			 int sp_yr=0;
             int sp_mth=0;
             int j=0;
             int sp_db=0;
             int sp_cr=0;
             int sup_tot_db=0;
             int sup_tot_cr=0;
             System.out.println("qrys---->"+qrys);
             String mth_names="";
             String sal_yr_mths="";
			 ps=con.prepareStatement(qrys);
			 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 k++;
				 RowNo++;
				 sp_yr  =rs.getInt("AC_YEAR");
                 sp_mth =rs.getInt("AC_MONTH");
                 sp_db=rs.getInt("TRANS_TYPE_DB");
                 sp_cr=rs.getInt("TRANS_TYPE_CR");
                 
                  mth_names=montharray[sp_mth-1];
                
                  sal_yr_mths=mth_names+" / "+sp_yr;
                 
                 rowhead=   sheet.createRow((short)RowNo+2);
                 
               
                 
//                    rowhead.createCell((short) 0).setCellValue(k);
//					rowhead.createCell((short) 1).setCellValue(sal_yr_mths);
//					rowhead.createCell((short) 2).setCellValue(sp_db);	
					//rowhead.createCell((short) 3).setCellValue(tb_credit);
                 
                 //sub_lta_tot=sub_lta_tot+sp_db;
			 }
			 
			 int sup_tot_db_fas=0;
			 int sup_tot_cr_fas=0;
			 int diff_cr=0;
			 int diff_db=0;
   		
			 ps=con.prepareStatement(qrysql);
			 rs=ps.executeQuery();
			 while(rs.next())			 
			 {
				 sup_tot_cr_fas=rs.getInt("sup_amt");
				 sup_tot_db_fas=rs.getInt("tot_sup_db");
			 }
			 System.out.println("sup_tot_db_fas--<"+sup_tot_db_fas);
			 System.out.println("sup_tot_db_fas--<"+sup_tot_cr_fas);
			
			 sup_tot_db=sup_tot_db+sp_db;
 			 sup_tot_cr=sup_tot_cr+sp_cr;
 			 
 			 
 			 diff_cr=sup_tot_cr_fas-sp_cr;
 			 diff_db=sup_tot_db_fas-sp_db;
			 
			  HSSFCell cell22=rowhead.createCell((short) 0);
              cell22.setCellValue(k);
              cell22.setCellStyle(style10);
 			 
 			 HSSFCell cell23=rowhead.createCell((short) 1);
 			 cell23.setCellValue(sal_yr_mths);
 			 cell23.setCellStyle(style10);
 			 
 			 HSSFCell cell30=rowhead.createCell((short) 2);
 			 cell30.setCellValue(sup_tot_db_fas);
 			 cell30.setCellStyle(style10);
 			 
 			 HSSFCell cell31=rowhead.createCell((short) 3);
 			 cell31.setCellValue(sup_tot_cr_fas);
 			 cell31.setCellStyle(style10);
 			 
 			 
 			 HSSFCell cell24=rowhead.createCell((short) 4);
 			 cell24.setCellValue(sp_db);
 			 cell24.setCellStyle(style10);
 			 
 			 HSSFCell cell25=rowhead.createCell((short) 5);
 			 cell25.setCellValue(sp_cr);
 			 cell25.setCellStyle(style10);
 			 
 			 HSSFCell cell42=rowhead.createCell((short) 6);
 			 cell42.setCellValue(diff_db);
 			 cell42.setCellStyle(style10);
 			 
 			 HSSFCell cell43=rowhead.createCell((short) 7);
 			 cell43.setCellValue(diff_cr);
 			 cell43.setCellStyle(style10);
 			 
 			
 			 
			 
			 rowhead=sheet.createRow((short)RowNo+3);
			 sheet.addMergedRegion(new Region(RowNo+3,(short)0,RowNo,(short)1));
			 
			 
			 HSSFCell cell26=rowhead.createCell((short) 0);
			 cell26.setCellValue("Supplement Sub Total");
			 cell26.setCellStyle(style1);
			 
			 HSSFCell cell32=rowhead.createCell((short) 2);
			 cell32.setCellValue(sup_tot_db_fas);
			 cell32.setCellStyle(style9);
			 
			 HSSFCell cell33=rowhead.createCell((short) 3);
			 cell33.setCellValue(sup_tot_cr_fas);
			 cell33.setCellStyle(style9);
			 
			 
			 HSSFCell cell27=rowhead.createCell((short) 4);
			 cell27.setCellValue(sup_tot_db);
			 cell27.setCellStyle(style9);
			 
			 HSSFCell cell28=rowhead.createCell((short) 5);
			 cell28.setCellValue(sup_tot_cr);
			 cell28.setCellStyle(style9);
			 
			 HSSFCell cell40=rowhead.createCell((short) 6);
			 cell40.setCellValue(diff_db);
			 cell40.setCellStyle(style9);
			 
			 HSSFCell cell41=rowhead.createCell((short) 7);
			 cell41.setCellValue(diff_cr);
			 cell41.setCellStyle(style9);
			 
			 
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Long Term Advance Trial.xls\"");
		     ServletOutputStream fileOut = response.getOutputStream();
		     hwb.write(fileOut);
		     fileOut.close();
			
		 }
		 catch(Exception e)
		 {
			 System.out.println(e);
			 e.printStackTrace();
		 }
		
		
	}


}
