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

public class Hrm_LTA_pending_details_rep extends HttpServlet {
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
//    	         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
    	         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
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
    		String reg_name="";
    		String month_name="";
    		String fin_year="";
    		
    		int reg_id=0;
    		 
    		
    		fin_year=request.getParameter("fin_year");
    		reg_id=Integer.parseInt(request.getParameter("reg_id"));
    		//unit=Integer.parseInt(request.getParameter("unit"));
    		//lta_type=request.getParameter("lta_type");
    		String[] array = fin_year.split("-"); 


    		int p_yr=Integer.parseInt(array[0]);
    		int p_yr1= Integer.parseInt(array[1]);

    		System.out.println("fin_year-->"+array[0]);
    		System.out.println("fin_year111-->"+array[1]);

    		System.out.println("fin_year-->"+fin_year);
    		System.out.println("reg_id-->"+reg_id);
    		
    		
    		
    		
    	
    		
    		
    		String ss="select office_id,office_name from com_mst_all_offices_view where  office_level_id='RN' and REGION_OFFICE_ID="+reg_id+" order by off_order";
    		 ps=connection.prepareStatement(ss);
    		 rs=ps.executeQuery();
    		 while(rs.next())
    		 {
    			 reg_name=rs.getString("office_name");
    		 }
    		 
    		 System.out.println("output in output..."+reg_name);
    	
    		 
    		try
    		{
    			query="SELECT Y.office_name, " +
    					"  ACCOUNTING_FOR_OFFICE_ID, " +
    					"  pending_MONTH " +
    					"FROM " +
    					"  (SELECT office_name, " +
    					"    c.ACCOUNTING_FOR_OFFICE_ID, " +
    					"    pending_MONTH " +
    					"  FROM " +
    					"    (SELECT ACCOUNTING_FOR_OFFICE_ID, " +
    					"      ltrim ( extract( xmlagg( xmlelement( \"V\", ',' " +
    					"      || month_desc ) " +
    					"    ORDER BY sno),'/V/text()'),',' ) AS pending_MONTH " +
    					"    FROM " +
    					"      (SELECT * " +
    					"      FROM " +
    					"        (SELECT * " +
    					"        FROM " +
    					"          (SELECT * " +
    					"          FROM " +
    					"            ( SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
    					"              "+p_yr+"                                AS process_year, " +
    					"              OFFICE_ID                           AS ACCOUNTING_FOR_OFFICE_ID " +
    					"            FROM MST_MONTH, " +
    					"              COM_MST_OFFICES " +
    					"            WHERE OFFICE_STATUS_ID='CR' " +
    					"            UNION " +
    					"            SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
    					"              "+p_yr1+"                         AS process_year, " +
    					"              OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
    					"            FROM MST_MONTH, " +
    					"              COM_MST_OFFICES " +
    					"            WHERE OFFICE_STATUS_ID='CR' " +
    					"            ) " +
    					"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
    					"          AND month_list BETWEEN 4 AND 12) " +
    					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
    					"          AND month_list BETWEEN 1 AND 3)) " +
    					"          ) " +
    					"        MINUS " +
    					"          (SELECT month_list, " +
    					"            process_year, " +
    					"            ACCOUNTING_FOR_OFFICE_ID " +
    					"          FROM " +
    					"            ( SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
    					"               "+p_yr+"                                  AS process_year, " +
    					"              OFFICE_ID                           AS ACCOUNTING_FOR_OFFICE_ID " +
    					"            FROM MST_MONTH, " +
    					"              COM_MST_OFFICES " +
    					"            WHERE OFFICE_STATUS_ID='CR' " +
    					"            UNION " +
    					"            SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
    					"               "+p_yr1+"                                AS process_year, " +
    					"              OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
    					"            FROM MST_MONTH, " +
    					"              COM_MST_OFFICES " +
    					"            WHERE OFFICE_STATUS_ID='CR' " +
    					"            ) " +
    					"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
    					"          AND month_list BETWEEN 4 AND 12) " +
    					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
    					"          AND month_list BETWEEN 1 AND 3)) " +
    					"          MINUS " +
    					"          SELECT DISTINCT cashbook_month, " +
    					"            cashbook_year, " +
    					"            OFFICE_ID " +
    					"          FROM " +
    					"            (SELECT cashbook_month, " +
    					"              cashbook_year, " +
    					"              ACCOUNTING_UNIT_ID " +
    					"            FROM fas_trial_balance " +
    					"            WHERE ACCOUNT_HEAD_CODE IN(830601, 120401, 830604, 120404, 830602, 120402) " +
    					"            AND ((CASHBOOK_YEAR      = "+p_yr+"   " +
    					"            AND CASHBOOK_MONTH BETWEEN 4 AND 12) " +
    					"            OR (CASHBOOK_YEAR= "+p_yr1+"   " +
    					"            AND CASHBOOK_MONTH BETWEEN 1 AND 3)) " +
    					"            AND Current_Month_Credit <>0 " +
    					"            )A " +
    					"          LEFT OUTER JOIN " +
    					"            (SELECT ACCOUNTING_UNIT_ID ACC_UNIT_ID, " +
    					"              ACCOUNTING_FOR_OFFICE_ID AS OFFICE_ID " +
    					"            FROM FAS_MST_ACCT_UNIT_OFFICES " +
    					"            )B " +
    					"          ON B.ACC_UNIT_ID=A.ACCOUNTING_UNIT_ID " +
    					"          UNION " +
    					"          SELECT DISTINCT PROCESS_MONTH AS MONTH_ID, " +
    					"            PROCESS_YEAR, " +
    					"            ACCOUNTING_FOR_OFFICE_ID " +
    					"          FROM HRM_LTA_RECOVERY_TRN " +
    					"          WHERE ((PROCESS_YEAR = "+p_yr+"   " +
    					"          AND PROCESS_MONTH BETWEEN 4 AND 12) " +
    					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
    					"          AND PROCESS_MONTH BETWEEN 1 AND 3)) " +
    					"          AND ACCOUNTING_FOR_OFFICE_ID IN " +
    					"            (SELECT office_id " +
    					"            FROM COM_MST_ALL_OFFICES_VIEW " +
    					"            WHERE REGION_OFFICE_ID   ="+reg_id+" " +
    					"            AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
    					"            ) " +
						" UNION " +
						" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
						"  AC_YEAR, " +
						"  ACCOUNTING_FOR_OFFICE_ID " +
						" FROM HRM_LTA_RECOVERY_OTHERS " +
						" WHERE ((AC_YEAR = "+p_yr+"   " +
						" AND AC_MONTH BETWEEN 4 AND 12) " +
						" OR (AC_YEAR ="+p_yr1+"   " +
						" AND AC_MONTH BETWEEN 1 AND 3)) " +
						" AND ACCOUNTING_FOR_OFFICE_ID IN " +
						"  (SELECT office_id " +
						"  FROM COM_MST_ALL_OFFICES_VIEW " +
						"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
						"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
						"  )" +		
						" UNION " +
						" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
						"  AC_YEAR, " +
						"  ACCOUNTING_FOR_OFFICE_ID " +
						" FROM HRM_LTA_JOURNAL_TRN " +
						" WHERE ((AC_YEAR =  "+p_yr+"   " +
						" AND AC_MONTH BETWEEN 4 AND 12) " +
						" OR (AC_YEAR = "+p_yr1+"   " +
						" AND AC_MONTH BETWEEN 1 AND 3)) " +
						" AND ACCOUNTING_FOR_OFFICE_ID IN " +
						"  (SELECT office_id " +
						"  FROM COM_MST_ALL_OFFICES_VIEW " +
						"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
						"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
						"  )" +
    					"          ) " +
    					"        ) " +
    					"      WHERE ((PROCESS_YEAR= "+p_yr+"   " +
    					"      AND month_list BETWEEN 4 AND 12 ) " +
    					"      OR (PROCESS_YEAR= "+p_yr1+"   " +
    					"      AND month_list BETWEEN 1 AND 3)) " +
    					"      AND ACCOUNTING_FOR_OFFICE_ID IN " +
    					"        (SELECT office_id " +
    					"        FROM COM_MST_ALL_OFFICES_VIEW " +
    					"        WHERE REGION_OFFICE_ID   ="+reg_id+" " +
    					"        AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
    					"        ) " +
    					"      AND ( ( PROCESS_YEAR< " +
    					"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
    					"        )) " +
    					"      OR ( month_list<= " +
    					"        (SELECT EXTRACT (MONTH FROM SYSDATE) FROM DUAL " +
    					"        ) " +
    					"      AND PROCESS_YEAR= " +
    					"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
    					"        ))) " +
    					"      ) a " +
    					"    LEFT OUTER JOIN " +
    					"      (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
    					"      )b " +
    					"    ON a.month_list=b.MONTH_ID " +
    					"    GROUP BY ACCOUNTING_FOR_OFFICE_ID " +
    					"    )C " +
    					"  LEFT OUTER JOIN " +
    					"    (SELECT office_id,office_name FROM com_mst_offices " +
    					"    )D " +
    					"  ON C.ACCOUNTING_FOR_OFFICE_ID=d.office_id " +
    					"  )Y " +
    					"LEFT OUTER JOIN " +
    					"  (SELECT OFFICE_ID,OFFICE_NAME,OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
    					"  )Z " +
    					"ON Y.ACCOUNTING_FOR_OFFICE_ID=Z.OFFICE_ID " +
    					"ORDER BY OFF_ORDER";



    					
    		}
    		catch(Exception es)
    		{
    			
    		}
    		
    		
    	System.out.println("output in output..."+query);
    			
    		
    			
    		
    		
    		//System.out.println(query);
    		File	reportFile=null;
    		if(output.equalsIgnoreCase("EXCEl"))
			{
				System.out.println("EXCEL");
				
				generateExcelReport(request,response,query,connection,fin_year);
            	
			}
    		else
    		{
    				reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/Hrm_LTA_Report_pending_rep.jasper"));
    			
    			
    			}
    			
    			if (!reportFile.exists()) {
                     System.out.println("does not exsist");
                     throw new JRRuntimeException("File J not found. The report design must be compiled first.");
                 }
                 JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                 Map map = null;
                 map = new HashMap();
                 map.put("fin_yr", fin_year);
                
                 map.put("query", query);
                 
                map.put("reg_name", reg_name);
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
			Connection connection2,String fin_year) {
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 try
		 {
			 int cols=0;
			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFSheet sheet =  hwb.createSheet("Long Term Advance Pending Rep");		
			 HSSFRow rowhead=  null;
			 rowhead=   sheet.createRow((short)RowNo);
			 sheet.addMergedRegion(new Region(RowNo,(short)0,RowNo,(short)10));
			 rowhead.createCell((short) 0).setCellValue("Long Term Advance Pending Rep "+fin_year+"");
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			
			 
			 rowhead.createCell((short) 0).setCellValue("S.No");
			 rowhead.createCell((short) 1).setCellValue("Office Name");
			 rowhead.createCell((short) 2).setCellValue("Pending Months");	
			 
			
			 int i=0;
			
			 String office_ename="";
			 String pending_mth="";
			 
			 ps=con.prepareStatement(query);
			 rs=ps.executeQuery();
			 while(rs.next())
			 {
				 	i++;
				 	RowNo++;
				 	                     
				 	office_ename=rs.getString("office_name");
				 	pending_mth=rs.getString("pending_MONTH");
                    
                     
					rowhead=   sheet.createRow((short)RowNo);
					rowhead.createCell((short) 0).setCellValue(i);
					rowhead.createCell((short) 1).setCellValue(office_ename);
					rowhead.createCell((short) 2).setCellValue(pending_mth);	
					
					
				 
			 }
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Long Term Advance pending.xls\"");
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
