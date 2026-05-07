package Servlets.HR.HR1.Payroll.Reports;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Hrm_LTA_Office_Report
 */
public class Hrm_LTA_Coope_all_details_rep extends HttpServlet {
	private static final long serialVersionUID = 1L;
      Connection con=null;
      PreparedStatement ps=null;
      ResultSet rs=null;
      File reportFile=null;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Coope_all_details_rep() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		// TODO Auto-generated method stub
		
		
		try
		{
			ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
            String ConnectionString="";
            String strDriver=rb.getString("Config.DATA_BASE_DRIVER");
            String strdsn=rb.getString("Config.DSN");
            String strhostname=rb.getString("Config.HOST_NAME");
            String strportno=rb.getString("Config.PORT_NUMBER");
            String strsid=rb.getString("Config.SID");
            String strdbusername=rb.getString("Config.USER_NAME");
            String strdbpassword=rb.getString("Config.PASSWORD");

//            ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
            ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
             Class.forName(strDriver.trim());
             
        con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
			
			String	[]monthArray={"January","February","March","April","May","June","July","August","September","October","November","December"};
			String 	output=request.getParameter("output");
			String 	ltaCode=request.getParameter("ltaCode");
			int 	pYear=Integer.parseInt(request.getParameter("pYear"));
			int 	pMonth=Integer.parseInt(request.getParameter("pMonth"));
			//int		accUnit=Integer.parseInt(request.getParameter("accUnit"));
			
			
			        String query="";
			        String sql="";
			        String lta_desc="";
			        String ac_code="";
			        
			        try
			        {
			         sql="SELECT LTA_CODE, " +
						"  OLD_LOAN_CODE, " +
						"  LTA_DESC, " +
						"  AC_HEAD_CODE " +
						" FROM HRM_LTA_TYPE_MST " +
						" WHERE LTA_CODE='"+ltaCode+"'";
			         ps=con.prepareStatement(sql);
			         rs=ps.executeQuery();
			         if(rs.next())
			         {
			        	 lta_desc=rs.getString("LTA_DESC");
			        	 ac_code=rs.getString("AC_HEAD_CODE");
			         }
			        /* System.out.println(lta_desc);
			         System.out.println(ac_code);
			         System.out.println(sql);*/
			          
			         query="SELECT A.ACCOUNTING_UNIT_ID, " +
			        		 "  ACCOUNTING_UNIT_NAME, " +
			        		 "  OFFICE_NAME," +
			        		 "  Hrm_Lta_Get_Tb_Debit_data (A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)                                                                                         AS TB_DEBIT , " +
			        		 "  Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)           AS TB_CREDIT, " +
			        		 "   Decode(LTADEBIT,null,0,LTADEBIT)                                                          AS LONG_DEBIT, " +
			        		 "  decode(AMT_REC,null,0.00, AMT_REC)                                                         AS LONG_CREDIT, " +
			        		 "   DECODE((Hrm_Lta_Get_Tb_Debit_data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE) - LTADEBIT),NULL,0.00,(Hrm_Lta_Get_Tb_Debit_data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE) - LTADEBIT))    AS DIF_DEBIT, " +
			        		 "  decode((Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-AMT_REC),null,0.00,(Hrm_Lta_Get_Tb_Data(A.ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,A.LTA_CODE)-AMT_REC)) AS DIF_CREDIT, " +
			        		 "  OLD_LOAN_CODE, " +
			        		 "  LTA_DESC, " +
			        		 "  AC_HEAD_CODE , " +
			        		 "  PROCESS_YEAR, " +
			        		 "  PROCESS_MONTH " +
			        		 "FROM " +
			        		 "  (SELECT JJ.ACCOUNTING_UNIT_ID, " +
			        		 "    AA.ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "    AMT_REC, " +
			        		 "    LTA_CODE, " +
			        		 "    PROCESS_YEAR, " +
			        		 "    PROCESS_MONTH, " +
			        		 "    ACCOUNTING_UNIT_NAME " +
			        		 "  FROM " +
			        		 "    (SELECT ACCOUNTING_UNIT_ID, " +
			        		 "      ACCOUNTING_UNIT_NAME, " +
			        		 "      ACCOUNTING_UNIT_OFFICE_ID " +
			        		 "    FROM FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID in(select ACCOUNTING_UNIT_ID from FAS_TRIAL_BALANCE " +
			        		 " where CASHBOOK_YEAR="+pYear+" and CASHBOOK_MONTH="+pMonth+" and ACCOUNT_HEAD_CODE="+ac_code+" ) " +
			        		 "    )JJ " +
			        		 "  LEFT OUTER JOIN " +
			        		 "    (SELECT SUM(TOTAL) AS AMT_REC, " +
			        		 "      ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "      ACCOUNTING_UNIT_ID, " +
			        		 "      LTA_CODE, " +
			        		 "      PROCESS_YEAR, " +
			        		 "      PROCESS_MONTH " +
			        		 "    FROM " +
			        		 "      (SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
			        		 "        ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "        ACCOUNTING_UNIT_ID, " +
			        		 "        LTA_CODE, " +
			        		 "        PROCESS_YEAR, " +
			        		 "        PROCESS_MONTH " +
			        		 "      FROM HRM_LTA_RECOVERY_TRN " +
			        		 "      WHERE PROCESS_YEAR="+pYear+" " +
			        		 "      AND PROCESS_MONTH ="+pMonth+" " +
			        		 "      AND LTA_CODE      ='"+ltaCode+"' " +
			        		 "      GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "        ACCOUNTING_UNIT_ID, " +
			        		 "        LTA_CODE, " +
			        		 "        PROCESS_YEAR, " +
			        		 "        PROCESS_MONTH " +
			        		 "      UNION " +
			        		 "      SELECT SUM(AMOUNT_RECOVERED) AS TOTAL , " +
			        		 "        ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "        ACCOUNTING_UNIT_ID, " +
			        		 "        LTA_CODE, " +
			        		 "        AC_YEAR, " +
			        		 "        AC_MONTH " +
			        		 "      FROM HRM_LTA_RECOVERY_OTHERS " +
			        		 "      WHERE AC_YEAR="+pYear+" " +
			        		 "      AND AC_MONTH  ="+pMonth+" " +
			        		 "      AND LTA_CODE ='"+ltaCode+"' " +
			        		 "      GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
			        		 "        ACCOUNTING_UNIT_ID, " +
			        		 "        LTA_CODE, " +
			        		 "        AC_YEAR, " +
			        		 "        AC_MONTH " +
			        		 " UNION ALL " +
			        		 "SELECT SUM(JOURNAL_AMOUNT) AS TOTAL , " +
			        		 "  ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "  ACCOUNTING_UNIT_ID, " +
			        		 "  LTA_CODE, " +
			        		 "  AC_YEAR, " +
			        		 "  AC_MONTH " +
			        		 "FROM HRM_LTA_JOURNAL_TRN " +
			        		 "WHERE AC_YEAR="+pYear+" " +
			        		 "AND AC_MONTH ="+pMonth+" " +
			        		 "AND LTA_CODE ='"+ltaCode+"' " +
			        		 "GROUP BY ACCOUNTING_FOR_OFFICE_ID , " +
			        		 "  ACCOUNTING_UNIT_ID, " +
			        		 "  LTA_CODE, " +
			        		 "  AC_YEAR, " +
			        		 "  AC_MONTH" +      
			        		 "      ) " +
			        		 "    GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
			        		 "      ACCOUNTING_UNIT_ID, " +
			        		 "      LTA_CODE, " +
			        		 "      PROCESS_YEAR, " +
			        		 "      PROCESS_MONTH " +
			        		 "    ) AA " +
			        		 "  ON jj.ACCOUNTING_UNIT_ID=AA.ACCOUNTING_UNIT_ID " +
			        		 "  ) A " +
			        		 "LEFT OUTER JOIN " +
			        		 "  (SELECT ACCOUNTING_UNIT_ID, " +
			        		 "    sum(JOURNAL_AMOUNT) AS LTADEBIT " +
			        		 "  FROM HRM_LTA_JOURNAL_DEBIT_TRN GROUP BY ACCOUNTING_UNIT_ID " +
			        		 "  )kk " +
			        		 "ON KK.ACCOUNTING_UNIT_ID=A.ACCOUNTING_UNIT_ID " +
			        		 "LEFT OUTER JOIN " +
			        		 "  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
			        		 "  )C " +
			        		 "ON C.LTA_CODE=A.LTA_CODE " +
			        		 "LEFT OUTER JOIN " +
			        		 "  (SELECT OFFICE_ID , OFFICE_NAME FROM COM_MST_OFFICES " +
			        		 "  )D " +
			        		 "ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
			        		 "ORDER BY ACCOUNTING_UNIT_ID ";
			        // System.out.println("query is---"+query);
			        }
			        catch(Exception es)
			        {
			        	
			        	System.out.println("err"+es);
			        }
			        reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_LTA_Coope_all_details_rep.jasper"));
			       
		     				
		     		
			
			        if (!reportFile.exists())
		             {
		                 System.out.println("does not exsist");
		                 throw new JRRuntimeException("File J not found. The report design must be compiled first.");
		             }
		             System.out.println(JRLoader.loadObject(reportFile.getPath()));
		             JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		             String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
		             String month_name=monthNames[pMonth-1];
		             Map map=new HashMap();
		             map.put("query",query);
		             map.put("pYear",pYear);
		             map.put("month",pMonth);
		             map.put("lta_desc", lta_desc);
		             map.put("ac_code", ac_code);
		             map.put("month_word", month_name);
		             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
		             if (output.equalsIgnoreCase("PDF"))   
		             {           	  
		            	  byte buf[] =
		                        	JasperExportManager.exportReportToPdf(jasperPrint);                                   
		                        response.setContentType("application/pdf");
		                        response.setContentLength(buf.length);
		                        response.setHeader ("Content-Disposition", "attachment;filename=\"All offices LTA Report.pdf\"");
		                        OutputStream out = response.getOutputStream();
		                        out.write(buf, 0, buf.length);
		                        out.close();
		             }
			
		}
		catch(Exception e)
		{
			System.out.println("ERROR :"+e);
		}
	
	}

	
}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	