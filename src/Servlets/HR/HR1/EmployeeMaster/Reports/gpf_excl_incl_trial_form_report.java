package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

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
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;


public class gpf_excl_incl_trial_form_report extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public gpf_excl_incl_trial_form_report() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 Connection connection=null;
         int acc_head_code=0,ac_month=0,ac_year=0;
         String months[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
         String ac_month_name="";
         try {
             LoadDriver driver=new LoadDriver();
             connection=driver.getConnection();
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
                  }
                 catch(Exception e)
                 {
                 System.out.println("Redirect Error :"+e);
                 }               
                 String output="";               
                 try {
                	 System.out.println("input---->new");
                     output=request.getParameter("output");
                     acc_head_code=Integer.parseInt(request.getParameter("acc_head_code"));
                     ac_month=Integer.parseInt(request.getParameter("ac_month"));
                     ac_year=Integer.parseInt(request.getParameter("ac_year"));
                     ac_month_name=months[ac_month-1];
                 }               
                 catch(Exception e) {
                     System.out.println("Exception in assigning..."+e);
                 }
                 try{
                     Map parameters = new HashMap();
                     String title="";
                     title="Journal Status for Account Head Code: "+acc_head_code+"\n"+"Month/Year "+ac_month_name+"/"+ac_year;
                     parameters.put("title_param", title);
                     String s = "",MyQry="",sub_query="";
                     String valid_query="";
                     
                     if(acc_head_code==390302){
                    	 sub_query="SELECT accounting_unit_id AS acc_unit_id ,ac_month AS acc_mnth, ac_year AS acc_year , (SUM(sub_amount) + SUM(arr_amount))AS form_val FROM hrm_gpf_subscriptionnew_temp GROUP BY accounting_unit_id, ac_month, ac_year \n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  accounting_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM hrm_gpf_subscriptionnew_temp where process_flow_id='FR'" ;
                         
                     }
                     else if(acc_head_code==390303){
                    	 sub_query="SELECT accounting_unit_id AS acc_unit_id ,ac_month AS acc_mnth, ac_year AS acc_year , (SUM(ref_amount))AS form_val FROM hrm_gpf_subscriptionnew_temp GROUP BY accounting_unit_id, ac_month, ac_year \n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  accounting_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM hrm_gpf_subscriptionnew_temp where process_flow_id='FR'" ;
                     }
                     else if(acc_head_code==390305){
                    	 sub_query="SELECT acc_unit_id AS acc_unit_id ,ac_month AS acc_mnth, ac_year AS acc_year , (SUM(WITHDRWAL_AMOUNT))AS form_val FROM hrm_gpf_withdrawalnew_temp GROUP BY acc_unit_id, ac_month, ac_year \n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  acc_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM HRM_GPF_WITHDRAWALNEW_TEMP where process_flow_id='FR'" ;
                     }
                     else if(acc_head_code==391002){
                    	 sub_query="select accounting_unit_id as acc_unit_id,ac_month AS acc_mnth, ac_year AS acc_year,sum(impound_amount)as form_val from hrm_gpf_impound_disbnew where type_trans='CR' and IMPOUND_TYPE='ImpReg' GROUP BY accounting_unit_id, ac_month, ac_year \n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  accounting_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM hrm_gpf_impound_disbnew where process_flow_id='FR'" ;
                     }
                     else if(acc_head_code==391003){
                    	 sub_query="select accounting_unit_id as acc_unit_id,ac_month AS acc_mnth, ac_year AS acc_year,sum(impound_amount)as form_val from hrm_gpf_impound_disbnew where type_trans='DB' and IMPOUND_TYPE='ImpReg' GROUP BY accounting_unit_id, ac_month, ac_year\n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  accounting_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM hrm_gpf_impound_disbnew where process_flow_id='FR'" ;
                     }
                     else if(acc_head_code==391302)
                     { sub_query="select accounting_unit_id as acc_unit_id,ac_month AS acc_mnth, ac_year AS acc_year,sum(impound_amount)as form_val from hrm_gpf_impound_disbnew where type_trans='CR' and IMPOUND_TYPE='Imp2003' GROUP BY accounting_unit_id, ac_month, ac_year\n";
                     valid_query= "SELECT DISTINCT process_flow_id, " +
                     "  accounting_unit_id AS acc_unit_id1 , " +
                     "  ac_month           AS acc_mnth1, " +
                     "  ac_year            AS acc_year1 " +
                     "FROM hrm_gpf_impound_disbnew where process_flow_id='FR'" ;
                     }
                    
                     else if(acc_head_code==391303){
                    	 sub_query="select accounting_unit_id as acc_unit_id,ac_month AS acc_mnth, ac_year AS acc_year,sum(impound_amount)as form_val from hrm_gpf_impound_disbnew where type_trans='DB' and IMPOUND_TYPE='ImpReg' GROUP BY accounting_unit_id, ac_month, ac_year\n";
                    	 valid_query= "SELECT DISTINCT process_flow_id, " +
                         "  accounting_unit_id AS acc_unit_id1 , " +
                         "  ac_month           AS acc_mnth1, " +
                         "  ac_year            AS acc_year1 " +
                         "FROM hrm_gpf_impound_disbnew where process_flow_id='FR'" ;
                    	 
                     }
                     
                     String trial_query="";
                     if(acc_head_code==390302 || acc_head_code==390303 || acc_head_code==391002 || acc_head_code==391302)
                    	 trial_query="   (to_number(t_current_month_credit)-to_number(t_current_month_debit))as trial_bal,";
                     else 
                    	 trial_query="   (to_number(t_current_month_debit)-to_number(t_current_month_credit))as trial_bal,";
                     
                     
                    	 
                     MyQry="SELECT t_accounting_unit_id, " +
                     "  t_cashbook_year, " +
                     "  t_cashbook_month, " +
                     "  t_account_head_code, " +
                     "  t_current_month_credit, " +
                     "  t_current_month_debit, " +
                     "  trial_bal, " +
                     "  voucher_no1, " +
                     "  exclusion_cr, " +
                     "  exclusion_dr, " +
                     "  exclusion, " +
                     "  inclusion_cr, " +
                     "  inclusion_dr, " +
                     "  inclusion, " +
                     "  incl_cr_dr_indicator, " +
                     "  excl_cr_dr_indicator, " +
                     "  inc_cashbook_year, " +
                     "  inc_cashbook_month, " +
                     "  CASE " +
                     "    WHEN process_flow_id='FR' " +
                     "    THEN 'Y' " +
                     "    ELSE 'N' " +
                     "  END AS validate_state, " +
                     "  accounting_unit_name, " +
                     "  coalesce(form_val,0) AS form_val , " +
                     "  TOTAL_EXCLSN_CR AS sum_excr, " +
                     "  TOTAL_EXCLSN_DR AS sum_exdr, " +
                     "  TOTAL_INCLSN_CR AS sum_incr, " +
                     "  TOTAL_INCLSN_DR AS sum_indr " +
                     "FROM " +
                     "  (SELECT DECODE(t_accounting_unit_id,NULL,accounting_unit_id1,t_accounting_unit_id) AS t_accounting_unit_id, " +
                     "    t_cashbook_year, " +
                     "    t_cashbook_month, " +
                     "    t_account_head_code, " +
                     "    t_current_month_credit, " +
                     "    t_current_month_debit, " +
                     trial_query+
                     "    voucher_no1, " +
                     "    coalesce(exclusion_cr,0)                                                                                                                                           AS exclusion_cr , " +
                     "    coalesce(exclusion_dr,0)                                                                                                                                           AS exclusion_dr, " +
                     "    coalesce(exclusion,0)                                                                                                                                              AS exclusion, " +
                     "    coalesce(inclusion_cr,0)                                                                                                                                           AS inclusion_cr, " +
                     "    coalesce(inclusion_dr,0)                                                                                                                                           AS inclusion_dr, " +
                     "    coalesce(inclusion,0)                                                                                                                                              AS inclusion , " +
                     "    DECODE(incl_cr_dr_indicator,NULL,' ',incl_cr_dr_indicator)                                                                                                    AS incl_cr_dr_indicator, " +
                     "    DECODE(excl_cr_dr_indicator,NULL,' ',excl_cr_dr_indicator)                                                                                                    AS excl_cr_dr_indicator, " +
                     "    DECODE(inc_cashbook_year,NULL,' ',inc_cashbook_year)                                                                                                          AS inc_cashbook_year , " +
                     "    DECODE(inc_cashbook_month,'1','Jan','2','Feb','3','Mar','4','Apr','5','May','6','Jun','7','Jul','8','Aug','9','Sep','10','Oct','11','Nov','12','Dec',NULL,' ')AS inc_cashbook_month " +
                     "  FROM " +
                     "    (SELECT accounting_unit_id AS t_accounting_unit_id, " +
                     "      cashbook_year            AS t_cashbook_year, " +
                     "      cashbook_month           AS t_cashbook_month, " +
                     "      account_head_code        AS t_account_head_code, " +
                     "      current_month_credit     AS t_current_month_credit, " +
                     "      current_month_debit      AS t_current_month_debit " +
                     "    FROM fas_trial_balance " +
                     "    WHERE account_head_code   ="+acc_head_code+" " +
                     "    AND cashbook_year         ="+ac_year+" " +
                     "    AND cashbook_month        ="+ac_month+" " +
                     "    AND (current_month_credit<>0 " +
                     "    OR current_month_debit   <>0) " +
                     "    )xxx " +
                     "  FULL JOIN " +
                     "    (SELECT accounting_unit_id, " +
                     "      ac_year, " +
                     "      ac_month, " +
                     "      ac_head_code, " +
                     "      cashbook_year   AS inc_cashbook_year, " +
                     "      cashbook_month  AS inc_cashbook_month, " +
                     "      cr_dr_indicator AS incl_cr_dr_indicator, " +
                     "      jrnl_trn_slno, " +
                     "      journal_status, " +
                     "      voucher_no AS inc_voucher_no, " +
                     "      CASE " +
                     "        WHEN cr_dr_indicator='CR' " +
                     "        THEN amount " +
                     "      END AS inclusion_cr, " +
                     "      CASE " +
                     "        WHEN cr_dr_indicator='DR' " +
                     "        THEN amount " +
                     "      END    AS inclusion_dr , " +
                     "      amount AS inclusion " +
                     "    FROM hrm_gpf_jrnl_adj_trn1 " +
                     "    WHERE ac_head_code ="+acc_head_code+" " +
                     "    AND ac_year        ="+ac_year+" " +
                     "    AND ac_month       ="+ac_month+" " +
                     "    ORDER BY incl_cr_dr_indicator " +
                     "    )nnn " +
                     "  ON xxx.t_accounting_unit_id = nnn.accounting_unit_id " +
                     "  AND xxx.t_cashbook_year     = nnn.ac_year " +
                     "  AND xxx.t_cashbook_month    = nnn.ac_month " +
                     "  FULL JOIN " +
                     "    (SELECT a.accounting_unit_id AS accounting_unit_id1, " +
                     "      a.cashbook_year            AS cashbook_year1, " +
                     "      a.cashbook_month           AS cashbook_month1, " +
                     "      b.account_head_code        AS account_head_code1, " +
                     "      b.cr_dr_indicator          AS excl_cr_dr_indicator, " +
                     "      a.voucher_no               AS voucher_no1, " +
                     "      exclusion_cr, " +
                     "      exclusion_dr, " +
                     "      exclusion, " +
                     "      a.journal_status " +
                     "    FROM " +
                     "      (SELECT accounting_unit_id, " +
                     "        cashbook_year, " +
                     "        cashbook_month, " +
                     "        voucher_no, " +
                     "        journal_status " +
                     "      FROM fas_journal_master " +
                     "      WHERE journal_type_code=53 " +
                     "      AND journal_status     ='L' " +
                     "      AND cashbook_year      ="+ac_year+" " +
                     "      AND cashbook_month     ="+ac_month+" " +
                     "      ) a " +
                     "    INNER JOIN " +
                     "      (SELECT accounting_unit_id, " +
                     "        cashbook_year, " +
                     "        cashbook_month, " +
                     "        voucher_no, " +
                     "        sl_no, " +
                     "        account_head_code, " +
                     "        cr_dr_indicator , " +
                     "        CASE " +
                     "          WHEN cr_dr_indicator='CR' " +
                     "          THEN amount " +
                     "        END AS exclusion_cr, " +
                     "        CASE " +
                     "          WHEN cr_dr_indicator='DR' " +
                     "          THEN amount " +
                     "        END    AS exclusion_dr, " +
                     "        amount AS exclusion " +
                     "      FROM fas_journal_transaction " +
                     "      WHERE account_head_code ="+acc_head_code+" " +
                     "      AND cashbook_year       ="+ac_year+" " +
                     "      AND cashbook_month      ="+ac_month+" " +
                     "      ) b " +
                     "    ON a.accounting_unit_id= b.accounting_unit_id " +
                     "    AND a.cashbook_year    = b.cashbook_year " +
                     "    AND a.cashbook_month   = b.cashbook_month " +
                     "    AND a.voucher_no       = b.voucher_no " +
                     "    ORDER BY excl_cr_dr_indicator " +
                     "    ) yyy ON xxx.t_accounting_unit_id = yyy.accounting_unit_id1 " +
                     "  AND xxx.t_cashbook_year             = yyy.cashbook_year1 " +
                     "  AND xxx.t_cashbook_month            = yyy.cashbook_month1 " +
                     "  AND ((yyy.cashbook_month1           =nnn.inc_cashbook_month " +
                     "  AND yyy.cashbook_year1              =nnn.inc_cashbook_year " +
                     "  AND yyy.voucher_no1                 =nnn.inc_voucher_no) " +
                     "  OR((yyy.cashbook_month1            <>nnn.inc_cashbook_month " +
                     "  OR yyy.cashbook_year1              <>nnn.inc_cashbook_year) " +
                     "  AND yyy.voucher_no1                <>nnn.inc_voucher_no ) " +
                     "  OR (nnn.inc_cashbook_month         IS NULL " +
                     "  AND nnn.inc_cashbook_year          IS NULL) ) " +
                     "  ) zzz " +
                     "LEFT OUTER JOIN " +
                     "  (SELECT ACCOUNTing_unit_id,accounting_unit_name FROM FAS_MST_ACCT_UNITS " +
                     "  )b " +
                     "ON b.ACCOUNTing_unit_id=zzz.t_ACCOUNTing_unit_id " +
                     "LEFT OUTER JOIN " +
                     "  ("+
                     sub_query+
                     "  )aaa " +
                     "ON aaa.acc_unit_id=zzz.T_accounting_unit_id " +
                     "AND aaa.acc_year  ="+ac_year+" " +
                     "AND aaa.acc_mnth  ="+ac_month+" " +
                     "LEFT OUTER JOIN " +
                     "  (SELECT ACCOUNTING_UNIT_ID, " +
                     "    TOTAL_EXCLSN_CR, " +
                     "    TOTAL_EXCLSN_DR, " +
                     "    TOTAL_INCLSN_CR, " +
                     "    TOTAL_INCLSN_DR " +
                     "  FROM HRM_GPF_TB_WITH_EXCL_INCL_VIEW " +
                     "  WHERE CASHBOOK_YEAR  ="+ac_year+" " +
                     "  AND CASHBOOK_MONTH   ="+ac_month+" " +
                     "  AND ACCOUNT_HEAD_CODE="+acc_head_code+" " +
                     "  )sum_val " +
                     "ON sum_val.ACCOUNTING_UNIT_ID=zzz.T_accounting_unit_id " +
                     "LEFT OUTER JOIN " +
                     "  ( "+
                     valid_query+
                     "  )valid " +
                     "ON valid.acc_unit_id1=zzz.T_accounting_unit_id " +
                     "AND valid.acc_year1  ="+ac_year+" " +
                     "AND valid.acc_mnth1  ="+ac_month+" " +
                     "ORDER BY accounting_unit_name";

                         
                     s=request.getRealPath("/Reports/trial_excl_incl_report.jrxml");
                     output=request.getParameter("output");
                 JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
                System.out.println(MyQry);
                 JRDesignQuery query=new JRDesignQuery();
                 query.setText(MyQry);
                 jasperDesign.setQuery(query);
                 JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
                 JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, connection);
                ByteArrayOutputStream bout=new ByteArrayOutputStream();
                 if(output.equalsIgnoreCase("pdf"))
                 {
                 OutputStream os=response.getOutputStream();
                 response.setContentType("application/pdf");
                 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Journal_Report.pdf\"");
                 os.write(JasperManager.printReportToPdf(jasperPrint));
                 os.close();
                 }
                 else if(output.equalsIgnoreCase("excel"))
                 {
                     response.setContentType("application/vnd.ms-excel");
                     response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Journal_Report.xls\"");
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
                      response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Journal_Report.html\"");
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
