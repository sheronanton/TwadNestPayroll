package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.Security.classes.UserProfile;

import java.sql.*;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;
/**
 * Servlet implementation class ListOfEmp_YearExp_Office
 */
public class GPF_Schedule_Report extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Schedule_Report() {
        super();
        // TODO Auto-generated constructor stub
    }

    
    private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
    	
    	Connection connection=null;
        PreparedStatement ps,ps1,ps2=null;
        ResultSet rs1,rs,rs2,rs3=null;
        String FinOp="";
        String output="";
        Map map=null;
        File reportFile=null;
        try
        {
        	LoadDriver load = new LoadDriver();
    		connection = load.getConnection();

        }
        catch(Exception e)
        {
          System.out.println(e.getMessage());
        }
        
        try
        {
           HttpSession session=request.getSession(false);
           
           if(session==null)
           {
             System.out.println(request.getContextPath()+"/index.jsp");
             response.sendRedirect(request.getContextPath()+"/index.jsp");
           }
           String userid = (String) session.getAttribute("UserId");
       	//	System.out.println("session id is:" + userid);
       		String updatedby = (String) session.getAttribute("UserId");
           System.out.println(session);
        }
        catch(Exception e)
        {
          System.out.println(e.getMessage());
        }
        
       
       
        String gpfYear="";
        String gpfMonth="";
        String gpfShedule="";
        String type="";
        String imp_type="";
        String title="",mon="";
        String office_id="";
        String office_id_all="";
        String office_id_final="";
        String DATE_ALLOWED_UPTO="";
        String office_id_close="";

        String sql1="",sql2="",sql3="",office_id_grant="";
        gpfYear=request.getParameter("txtYear").trim();
        gpfMonth=request.getParameter("cmbMonth").trim();
        gpfShedule=request.getParameter("selectShedule").trim();
        if(gpfMonth.equals("1")) mon="January";
        if(gpfMonth.equals("2")) mon="February";
        if(gpfMonth.equals("3")) mon="March";
        if(gpfMonth.equals("4")) mon="April";
        if(gpfMonth.equals("5")) mon="May";
        if(gpfMonth.equals("6")) mon="June";
        if(gpfMonth.equals("7")) mon="July";
        if(gpfMonth.equals("8")) mon="August";
        if(gpfMonth.equals("9")) mon="September";
        if(gpfMonth.equals("10")) mon="October";
        if(gpfMonth.equals("11")) mon="November";
        if(gpfMonth.equals("12")) mon="December";
        
        Calendar now = Calendar.getInstance();
        int  curr_year=now.get(Calendar.YEAR);
     int  curr_mnth=now.get(Calendar.MONTH);
     curr_mnth=curr_mnth+1;
     int  curr_date=now.get(Calendar.DATE);   
     int calender_date=curr_date+'/'+curr_mnth+'/'+curr_year;
    int DATE_ALLOWED=0;
     System.out.println("calender...............curr_year"+curr_year+"curr_mnth"+curr_mnth+"curr_date"+curr_date);
     System.out.println("calender_date"+calender_date);
        
        JasperReport jasperReport=null;
        String offlevel="";
        String office="";
        String officeselected="";
       
        System.out.println("level------------");
        try
        {
        HttpSession session=request.getSession(false);
        
        if(session==null)
        {
          System.out.println(request.getContextPath()+"/index.jsp");
          response.sendRedirect(request.getContextPath()+"/index.jsp");
        }
        String userid = (String) session.getAttribute("UserId");
    	//	System.out.println("session id is:" + userid);
    		String updatedby = (String) session.getAttribute("UserId");
        System.out.println(session);
        
        sql1="SELECT a.employee_id AS employee_id, " +
      "  b.office_id        AS office_id " +
      "FROM sec_mst_users a, " +
      "  hrm_emp_current_posting b " +
      "WHERE a.user_id  ='"+updatedby+"' " +
      "AND a.employee_id=b.employee_id";
      
        
      ps=connection.prepareStatement(sql1);
	
      rs=ps.executeQuery();
           while(rs.next()) 
           {
        	   office_id=rs.getString("office_id");
           
           }
           
           
      rs.close();
      ps.close();
      System.out.println("level----------"+office_id);
     
      
      
      sql2="select office_id   as  office_id_all from COM_OFFICE_CONTROL  where controlling_office_id='"+office_id+"' ";
      
      sql3="SELECT office_id  AS office_id_grant  FROM HRM_MST_GRANT_CLOSED_OFFICE WHERE USER_ID='"+updatedby+"' AND ENABLED='y'";
      
      ps1=connection.prepareStatement(sql2);
 	   rs2=ps1.executeQuery();
            while(rs2.next()) 
            {
            	office_id_all+=rs2.getString("office_id_all")+',';
            
            }
            	office_id_all=office_id_all+office_id;
            
       rs2.close();
       ps1.close();
       System.out.println("level--office_id_all----------"+office_id_all);
         
       
       ps2=connection.prepareStatement(sql3);
   	 //   ps.setInt(1,office_id);
         rs3=ps2.executeQuery();
         int l=0;
              while(rs3.next()) 
              {
              	office_id_grant+=rs3.getString("office_id_grant")+',';
              	System.out.println("office_id_grant"+office_id_grant);
                l++;
              }
             
              l=office_id_grant.length()-1;
              office_id_grant=office_id_grant.substring(0,l);
            
              System.out.println("level--office_id_grant-"+office_id_grant);
              
         rs3.close();
         ps2.close();
         
      
         
         if(office_id_grant.equals(""))
         {
        	 office_id_final=office_id_all;
         }
         
         else
         {
        	 office_id_final=office_id_all+','+office_id_grant;
        	 System.out.println("office_id_grant"+office_id_grant);
         }
       
         System.out.println("level--office_id_final----------"+office_id_final);
       
      
        
        
   

        if(office_id_grant.equals(""))
        {
        	office_id_close=office_id;
        }
        
        else
        {
        	office_id_close=office_id+','+office_id_grant;
        }
        }
        catch(Exception e)
        {
          System.out.println(e.getMessage());
        }
        
      
try {
            offlevel=request.getParameter("offlevel");
                      
        
            office=request.getParameter("OffType");
            output=request.getParameter("cmbReportType");
            
         
           
            officeselected=request.getParameter("officeselected");
            if(office_id_grant.equals(""))
            {
            	 officeselected=officeselected;
            }
            else
            {
            	 officeselected=officeselected+','+"'"+office_id_grant+"'";
            }
            officeselected=officeselected+','+"'"+office_id_grant+"'";
            System.out.println("Office Selected:"+officeselected);
            
            
            
        }
        catch(Exception e) {
            System.out.println("Assigning Error:"+e);
        }
        
        System.out.println("level------------"+office_id);
        System.out.println("sql1------------"+sql1);
        
        System.out.println("sql2------------"+sql2);
        System.out.println("sql3------------"+sql3);
        
        int office_id1=Integer.parseInt(office_id);
        
        if(office.equals("All")){
        	if(office_id1==5000)
        	{
        		if(gpfShedule.equals("GPFRC")){
            		System.out.println("query first");
                	title="GPF Regular Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                	        String Query="select coalesce(GPF_NO, '')as gpf_no,coalesce(a.ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,b.employee_id,sub_amount,arr_amount,REF_AMOUNT, " +
                	        		"REF_INST,ARR_INST,EMPLOYEE_NAME,DESIGNATION_ID,EMP_ID,DES_ID,DESIGNATION from " +
                	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,sub_amount,arr_amount,REF_AMOUNT, " +
                	        		"REF_INST_NO||'/'||REF_TOT_INST as REF_INST,ARR_INST_NO||'/'||ARR_TOT_INST as ARR_INST,accounting_unit_id from hrm_gpf_subscriptionnew where ac_year="+gpfYear +" and ac_month="+gpfMonth +" order by gpf_no,ac_year,ac_month " +
                	        		")a left outer join " +
                	        		"(select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name " +
                	        		"from  hrm_mst_employees " +
                	        		")b on a.gpf_no=b.gpfno left outer join " +
                	        		"( select designation_id,employee_id as emp_id,OFFICE_ID from hrm_emp_current_posting   " +
                	        		")c on b.employee_id=c.emp_id left outer join " +
                	        		"( select designation_id as des_id,designation from hrm_mst_designations " +
                	        		")d on d.des_id=c.designation_id left outer join " +
                	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)  " +
                	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
                	        		"order by a.ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

        	 
        	    System.out.println(Query);
        	    	try {
        	    		 map = new HashMap();
        	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_CR.jasper"));
        	    	
        	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
        	    	       map.put("Title",title);
        	    	       map.put("query",Query);
        	    	      } catch (Exception e) {
        				// TODO Auto-generated catch block
        				e.printStackTrace();
        			}
        
                
                }
                	
                	 if(gpfShedule.equals("GPFRD")){
                	System.out.print("GPF DEBIT>>>>>>>>>>> All ");
                	title="GPF Regular Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                	        String Query="SELECT coalesce(gpf_no,'')AS gpf_no, " 
                	        +"  coalesce(ACCOUNTING_UNIT_ID,''), " 
                	        +"  coalesce(ACCOUNTING_UNIT_NAME,''), " 
                	        +"  rel_year_month, " 
                	        +"  ac_year, " 
                	        +"  ac_month, " 
                	        +"  WITHDRAW_TYPE, " 
                	        +"  WITH_CR, " 
                	        +"  vWITH_CR, " 
                	        +"  with_db, " 
                	        +"  vwith_db, " 
                	        +"  WITHD_INST_NO, " 
                	        +"  WITHD_TOT_INST, " 
                	        +"  CON_TOTAL, " 
                	        +"  DESIGNATION_ID, " 
                	        +"  EMPLOYEE_NAME, " 
                	        +"  DESIGNATION " 
                	        +"FROM " 
                	        +"  (SELECT GPF_NO, " 
                	        +"    REL_MONTH " 
                	        +"    ||'/' " 
                	        +"    ||REL_YEAR AS REL_YEAR_MONTH, " 
                	        +"    AC_YEAR, " 
                	        +"    AC_MONTH, " 
                	        +"    EMPLOYEE_ID, " 
                	        +"    WITHDRAW_TYPE, " 
                	        +"    CASE " 
                	        +"      WHEN TYPE_TRANS='CR' " 
                	        +"      THEN WITHDRWAL_AMOUNT " 
                	        +"      ELSE NULL " 
                	        +"    END AS WITH_CR, " 
                	        +"    CASE " 
                	        +"      WHEN (type_trans='DB' " 
                	        +"      OR type_trans  IS NULL) " 
                	        +"      THEN WITHDRWAL_AMOUNT " 
                	        +"      ELSE NULL " 
                	        +"    END AS WITH_DB, " 
                	        +"    CASE " 
                	        +"      WHEN TYPE_TRANS='CR' " 
                	        +"      THEN WITHDRWAL_AMOUNT " 
                	        +"      ELSE 0 " 
                	        +"    END AS vWITH_CR, " 
                	        +"    CASE " 
                	        +"      WHEN (type_trans='DB' " 
                	        +"      OR type_trans  IS NULL) " 
                	        +"      THEN WITHDRWAL_AMOUNT " 
                	        +"      ELSE 0 " 
                	        +"    END AS vWITH_DB, " 
                	        +"    WITHD_INST_NO, " 
                	        +"    WITHD_TOT_INST, " 
                	        +"    WITHD_TOT_INST*WITHD_INST_NO AS CON_TOTAL, " 
                	        +"    ACC_UNIT_ID " 
                	        +"  FROM HRM_GPF_WITHDRAWALNEW_TEMP " 
                	        +"  WHERE ac_year= "+ gpfYear
                	        +"   and  ac_month = "+ gpfMonth 
                	        +"  )a " 
                	        +"LEFT OUTER JOIN " 
                	        +"  (SELECT gpf_no AS gpfno, " 
                	        +"    employee_id, " 
                	        +"    REGEXP_REPLACE(employee_name,'\\s*', '') " 
                	        +"    ||'.' " 
                	        +"    ||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') AS employee_name " 
                	        +"  FROM hrm_mst_employees " 
                	        +"  )b " 
                	        +"ON a.gpf_no=b.gpfno " 
                	        +"LEFT OUTER JOIN " 
                	        +"  (SELECT designation_id, " 
                	        +"    employee_id AS emp_id, " 
                	        +"    OFFICE_ID " 
                	        +"  FROM hrm_emp_current_posting  " 
                	        +"  )c " 
                	        +"ON b.employee_id=c.emp_id " 
                	        +"LEFT OUTER JOIN " 
                	        +"  ( SELECT designation_id AS des_id,designation FROM hrm_mst_designations " 
                	        +"  )d " 
                	        +"ON d.des_id=c.designation_id " 
                	        +"LEFT OUTER JOIN " 
                	        +"  (SELECT ACCOUNTING_UNIT_ID, " 
                	        +"    ACCOUNTING_UNIT_NAME, " 
                	        +"    ACCOUNTING_UNIT_OFFICE_ID " 
                	        +"  FROM FAS_MST_ACCT_UNITS " 
                	        +"  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999)  " 
                	        +"  )f " 
                	        +"ON F.ACCOUNTING_UNIT_ID=a.ACC_UNIT_ID " 
                	        +"ORDER BY ACCOUNTING_UNIT_ID, " 
                	        +"  gpf_no, " 
                	        +"  ac_year, " 
                	        +"  AC_MONTH";



        	    	System.out.println("GPF Regular Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear);
        	    	System.out.println(Query);
        	    	try {
        	    		 map = new HashMap();
        	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_DB.jasper"));
        	    	 //    System.out.println("reportFile"+ reportFile);
        	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
        	    	       map.put("Title",title);
        	    	       map.put("query",Query);
        	    	      } catch (Exception e) {
        				// TODO Auto-generated catch block
        				e.printStackTrace();
        			}
        	    //	System.out.println("After");
                	}
                	 if(gpfShedule.equals("GPFI2C")){
                   
                    	type="'Imp2003'";
                    	imp_type="'CR'";
                    	title="GPF-Impound(2003) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                    	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
                    	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
                    	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  impound_type="+type+" " +
                    	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees  " +
                    	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting  " +
                    	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
                    	        		")d on d.des_id=c.designation_id left outer join " +
                    	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
                    	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
                    	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

            	    	System.out.println("Before");
            	    	System.out.println(Query);
            	    	try {
            	    		 map = new HashMap();
            	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
            	    	  //   System.out.println("reportFile"+ reportFile);
            	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
            	    	       map.put("Title",title);
            	    	       map.put("query",Query);
            	    	       map.put("column_Amount","Credit");
            	    	      } catch (Exception e) {
            				// TODO Auto-generated catch block
            				e.printStackTrace();
            			}
            	    	System.out.println("After");
                    	}
                	 if(gpfShedule.equals("GPFI2D")){
                    //	System.out.print("GPF-Impound(2003)Debit>>>>>>>>>>> All ");
                    	type="'Imp2003'";
                    	imp_type="'DB'";
                    	title="GPF-Impound(2003) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                    	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
                    	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
                    	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  impound_type="+type+" " +
                    	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
                    	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
                    	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
                    	        		")d on d.des_id=c.designation_id left outer join " +
                    	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
                    	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
                    	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

            	    	System.out.println("Before");
            	    	System.out.println(Query);
            	    	try {
            	    		 map = new HashMap();
            	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
            	    	   //  System.out.println("reportFile"+ reportFile);
            	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
            	    	       map.put("Title",title);
            	    	       map.put("query",Query);
            	    	       
            	    	       map.put("column_Amount","Debit");
            	    	      } catch (Exception e) {
            				// TODO Auto-generated catch block
            				e.printStackTrace();
            			}
            	    	System.out.println("After");
                    	}
                	 if(gpfShedule.equals("GPFIRC")){
                    	//System.out.print("GPF-Impound(Regular)Credit>>>>>>>>>>> All ");
                    	type="'ImpReg'";
                    	imp_type="'CR'";
                    	title="GPF-Impound(Regular) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                    	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
                    	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
                    	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+"  and impound_type="+type+" " +
                    	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
                    	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
                    	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
                    	        		")d on d.des_id=c.designation_id left outer join " +
                    	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999) " +
                    	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
                    	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

            	    	System.out.println("Before");
            	    	System.out.println(Query);
            	    	try {
            	    		 map = new HashMap();
            	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
            	    	   //  System.out.println("reportFile"+ reportFile);
            	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
            	    	       map.put("Title",title);
            	    	       map.put("query",Query);
            	    	       map.put("column_Amount","Credit");
            	    	      } catch (Exception e) {
            				// TODO Auto-generated catch block
            				e.printStackTrace();
            			}
            	    	System.out.println("After");
                    	}
                	 if(gpfShedule.equals("GPFIRD")){
                    //	System.out.print("GPF-Impound(Regular)Debit>>>>>>>>>>> All ");
                    	type="'ImpReg'";
                    	imp_type="'DB'";
                    	title="GPF-Impound(Regular) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
                    	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
                    	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
                    	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  impound_type="+type+" " +
                    	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
                    	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting  " +
                    	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
                    	        		")d on d.des_id=c.designation_id left outer join " +
                    	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)  " +   
                    	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
                    	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

            	    	System.out.println("Before");
            	    	System.out.println(Query);
            	    	try {
            	    		 map = new HashMap();
            	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
            	    	//     System.out.println("reportFile"+ reportFile);
            	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
            	    	       map.put("Title",title);
            	    	       map.put("query",Query);
            	    	       map.put("column_Amount","Debit");
            	    	      } catch (Exception e) {
            				// TODO Auto-generated catch block
            				e.printStackTrace();
            			}
            	    	System.out.println("After");
                    	}
        	}
        	else if(office_id1!=5000)
        	{	
        		System.out.println("Other office ");
        	if(gpfShedule.equals("GPFRC")){
        		System.out.println("Second Query");
        	title="GPF Regular Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
        	        String Query="select coalesce(GPF_NO, '')as gpf_no,coalesce(a.ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,b.employee_id,sub_amount,arr_amount,REF_AMOUNT, " +
        	        		"REF_INST,ARR_INST,EMPLOYEE_NAME,DESIGNATION_ID,EMP_ID,DES_ID,DESIGNATION from " +
        	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,sub_amount,arr_amount,REF_AMOUNT, " +
        	        		"REF_INST_NO||'/'||REF_TOT_INST as REF_INST,ARR_INST_NO||'/'||ARR_TOT_INST as ARR_INST,accounting_unit_id from hrm_gpf_subscriptionnew where ac_year="+gpfYear +" and ac_month="+gpfMonth +" and office_id in ("+office_id_final+") order by gpf_no,ac_year,ac_month " +
        	        		")a left outer join " +
        	        		"(select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name " +
        	        		"from  hrm_mst_employees " +
        	        		")b on a.gpf_no=b.gpfno left outer join " +
        	        		"( select designation_id,employee_id as emp_id,OFFICE_ID from hrm_emp_current_posting   " +
        	        		")c on b.employee_id=c.emp_id left outer join " +
        	        		"( select designation_id as des_id,designation from hrm_mst_designations " +
        	        		")d on d.des_id=c.designation_id left outer join " +
        	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)   " +
        	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
        	        		"order by a.ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

	    //	System.out.println("GPF Regular Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear);
	    System.out.println(Query);
	    	try {
	    		 map = new HashMap();
	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_CR.jasper"));
	    	  //   System.out.println("reportFile"+ reportFile);
	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
	    	       map.put("Title",title);
	    	       map.put("query",Query);
	    	      } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    //	System.out.println("After");
        
        }
        	
        	 if(gpfShedule.equals("GPFRD")){
        	System.out.print("GPF DEBIT>>>>>>>>>>> All ");
        	title="GPF Regular Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
        	        String Query="SELECT coalesce(gpf_no,'')AS gpf_no, " 
        	        +"  coalesce(ACCOUNTING_UNIT_ID,''), " 
        	        +"  coalesce(ACCOUNTING_UNIT_NAME,''), " 
        	        +"  rel_year_month, " 
        	        +"  ac_year, " 
        	        +"  ac_month, " 
        	        +"  WITHDRAW_TYPE, " 
        	        +"  WITH_CR, " 
        	        +"  vWITH_CR, " 
        	        +"  with_db, " 
        	        +"  vwith_db, " 
        	        +"  WITHD_INST_NO, " 
        	        +"  WITHD_TOT_INST, " 
        	        +"  CON_TOTAL, " 
        	        +"  DESIGNATION_ID, " 
        	        +"  EMPLOYEE_NAME, " 
        	        +"  DESIGNATION " 
        	        +"FROM " 
        	        +"  (SELECT GPF_NO, " 
        	        +"    REL_MONTH " 
        	        +"    ||'/' " 
        	        +"    ||REL_YEAR AS REL_YEAR_MONTH, " 
        	        +"    AC_YEAR, " 
        	        +"    AC_MONTH, " 
        	        +"    EMPLOYEE_ID, " 
        	        +"    WITHDRAW_TYPE, " 
        	        +"    CASE " 
        	        +"      WHEN TYPE_TRANS='CR' " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE NULL " 
        	        +"    END AS WITH_CR, " 
        	        +"    CASE " 
        	        +"      WHEN (type_trans='DB' " 
        	        +"      OR type_trans  IS NULL) " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE NULL " 
        	        +"    END AS WITH_DB, " 
        	        +"    CASE " 
        	        +"      WHEN TYPE_TRANS='CR' " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE 0 " 
        	        +"    END AS vWITH_CR, " 
        	        +"    CASE " 
        	        +"      WHEN (type_trans='DB' " 
        	        +"      OR type_trans  IS NULL) " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE 0 " 
        	        +"    END AS vWITH_DB, " 
        	        +"    WITHD_INST_NO, " 
        	        +"    WITHD_TOT_INST, " 
        	        +"    WITHD_TOT_INST*WITHD_INST_NO AS CON_TOTAL, " 
        	        +"    ACC_UNIT_ID " 
        	        +"  FROM HRM_GPF_WITHDRAWALNEW_TEMP " 
        	        +"  WHERE ac_year= "+ gpfYear
        	        +"  and   office_id in ("+office_id_final+") and  ac_month = "+ gpfMonth 
        	        +"  )a " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT gpf_no AS gpfno, " 
        	        +"    employee_id, " 
        	        +"    REGEXP_REPLACE(employee_name,'\\s*', '') " 
        	        +"    ||'.' " 
        	        +"    ||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') AS employee_name " 
        	        +"  FROM hrm_mst_employees " 
        	        +"  )b " 
        	        +"ON a.gpf_no=b.gpfno " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT designation_id, " 
        	        +"    employee_id AS emp_id, " 
        	        +"    OFFICE_ID " 
        	        +"  FROM hrm_emp_current_posting   where    office_id in ("+office_id_final+")" 
        	        +"  )c " 
        	        +"ON b.employee_id=c.emp_id " 
        	        +"LEFT OUTER JOIN " 
        	        +"  ( SELECT designation_id AS des_id,designation FROM hrm_mst_designations " 
        	        +"  )d " 
        	        +"ON d.des_id=c.designation_id " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT ACCOUNTING_UNIT_ID, " 
        	        +"    ACCOUNTING_UNIT_NAME, " 
        	        +"    ACCOUNTING_UNIT_OFFICE_ID " 
        	        +"  FROM FAS_MST_ACCT_UNITS " 
        	        +"  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999)  "
        	        +"  )f " 
        	        +"ON F.ACCOUNTING_UNIT_ID=a.ACC_UNIT_ID " 
        	        +"ORDER BY ACCOUNTING_UNIT_ID, " 
        	        +"  gpf_no, " 
        	        +"  ac_year, " 
        	        +"  AC_MONTH";



	    	System.out.println("GPF Regular Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear);
	    	System.out.println(Query);
	    	try {
	    		 map = new HashMap();
	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_DB.jasper"));
	    	 //    System.out.println("reportFile"+ reportFile);
	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
	    	       map.put("Title",title);
	    	       map.put("query",Query);
	    	      } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    //	System.out.println("After");
        	}
        	 if(gpfShedule.equals("GPFI2C")){
           
            	type="'Imp2003'";
            	imp_type="'CR'";
            	title="GPF-Impound(2003) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  office_id in ("+office_id_final+") and  impound_type="+type+" " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees  " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting   where  office_id in ("+office_id_final+")" +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)   " +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	  //   System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Credit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	 if(gpfShedule.equals("GPFI2D")){
            //	System.out.print("GPF-Impound(2003)Debit>>>>>>>>>>> All ");
            	type="'Imp2003'";
            	imp_type="'DB'";
            	title="GPF-Impound(2003) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  office_id in ("+office_id_final+") and  impound_type="+type+" " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting  where  office_id in ("+office_id_final+")" +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999) " +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	   	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	   //  System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       
    	    	       map.put("column_Amount","Debit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	 if(gpfShedule.equals("GPFIRC")){
            	//System.out.print("GPF-Impound(Regular)Credit>>>>>>>>>>> All ");
            	type="'ImpReg'";
            	imp_type="'CR'";
            	title="GPF-Impound(Regular) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  office_id in ("+office_id_final+") and impound_type="+type+" " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting  where  office_id in ("+office_id_final+")" +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999) " +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	   //  System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Credit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	 if(gpfShedule.equals("GPFIRD")){
            //	System.out.print("GPF-Impound(Regular)Debit>>>>>>>>>>> All ");
            	type="'ImpReg'";
            	imp_type="'DB'";
            	title="GPF-Impound(Regular) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and  office_id in ("+office_id_final+") and  impound_type="+type+" " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting   where   office_id in ("+office_id_final+")" +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999) " +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	//     System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Debit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        }
        }
        //   Specific office begins here 
        else{
        	if(gpfShedule.equals("GPFRC")){
        	
        	        String alloffice=request.getParameter("allofficeid");
	           
	       //   System.out.println("Region selected.."+alloffice);
	      //    System.out.println("Office selected1.."+officeselected);
	        	if(gpfShedule.equals("GPFRC")){
	        		System.out.println("third");
	        	title="GPF Regular Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
	        	        String Query="select coalesce(GPF_NO, '')as gpf_no,coalesce(a.ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,b.employee_id,sub_amount,arr_amount,REF_AMOUNT, " +
        	        		"REF_INST,ARR_INST,EMPLOYEE_NAME,DESIGNATION_ID,EMP_ID,DES_ID,DESIGNATION from " +
        	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,sub_amount,arr_amount,REF_AMOUNT, " +
        	        		"REF_INST_NO||'/'||REF_TOT_INST as REF_INST,ARR_INST_NO||'/'||ARR_TOT_INST as ARR_INST,accounting_unit_id from hrm_gpf_subscriptionnew where ac_year="+gpfYear +" and ac_month="+gpfMonth +" and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) order by gpf_no,ac_year,ac_month " +
        	        		")a left outer join " +
        	        		"(select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name " +
        	        		"from  hrm_mst_employees " +
        	        		")b on a.gpf_no=b.gpfno left outer join " +
        	        		"( select designation_id,employee_id as emp_id,OFFICE_ID from hrm_emp_current_posting   " +
        	        		")c on b.employee_id=c.emp_id left outer join " +
        	        		"( select designation_id as des_id,designation from hrm_mst_designations " +
        	        		")d on d.des_id=c.designation_id left outer join " +
        	        		"(select OFFICE_ID,OFFICE_NAME,OFFICE_LEVEL_ID from COM_MST_OFFICES " +
        	        		")e on e.OFFICE_ID=c.OFFICE_ID left outer join " +
        	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999) " +
        	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
        	        		"order by a.ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

		    	System.out.println("Before");
		    	System.out.println(Query);
		    	try {
		    		 map = new HashMap();
		    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_CR.jasper"));
		    	 //    System.out.println("reportFile"+ reportFile);
		    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
		    	       map.put("Title",title);
		    	       map.put("query",Query);
		    	     	    	      
	        	}
	        	
	            catch(Exception e) {
	                System.out.println("Assigning Error:"+e);
	            }
	        	}
        }
        	else if(gpfShedule.equals("GPFRD")){
        	//	System.out.print("GPF DEBIT>>>>>>>>>>>");
        		 String alloffice=request.getParameter("allofficeid");
  	           /*
  	            * 
  	            * select coalesce(gpf_no,'')as gpf_no,rel_year_month,ac_year,ac_month,WITHDRAW_TYPE,WITHDRWAL_AMOUNT,WITHD_INST_NO,WITHD_TOT_INST,designation_id,employee_name,designation from" +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,WITHDRAW_TYPE,WITHDRWAL_AMOUNT,WITHD_INST_NO,WITHD_TOT_INST from hrm_gpf_withdrawalnew " +
            	        		"where ac_year="+gpfYear +" and ac_month="+gpfMonth +" and ACC_UNIT_ID in " +
            	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+"))" +
            	        		" )a " +
            	        		"left outer join " +
            	        		"(select gpf_no as gpfno,employee_id,employee_name ||'.'|| EMPLOYEE_INITIAL as employee_name  from  hrm_mst_employees)b " +
            	        		"on a.gpf_no=b.gpfno " +
            	        		"left outer join " +
            	        		"( " +
            	        		"select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
            	        		")c " +
            	        		"on b.employee_id=c.emp_id " +
            	        		"left outer join " +
            	        		"( " +
            	        		"select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id order by gpf_no" +
            	        		"" +
            	        		"" +
            	        		"
  	            */
   	        //  System.out.println("Region selected.."+alloffice);
   	          System.out.println("Office selected1.."+officeselected);
            	title="GPF Regular Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="SELECT coalesce(gpf_no,'')AS gpf_no, " 
        	        +"  coalesce(ACCOUNTING_UNIT_ID,''), " 
        	        +"  coalesce(ACCOUNTING_UNIT_NAME,''), " 
        	        +"  rel_year_month, " 
        	        +"  ac_year, " 
        	        +"  ac_month, " 
        	        +"  WITHDRAW_TYPE, " 
        	        +"  WITH_CR, " 
        	        +"  vWITH_CR, " 
        	        +"  with_db, " 
        	        +"  vwith_db, " 
        	        +"  WITHD_INST_NO, " 
        	        +"  WITHD_TOT_INST, " 
        	        +"  CON_TOTAL, " 
        	        +"  DESIGNATION_ID, " 
        	        +"  EMPLOYEE_NAME, " 
        	        +"  DESIGNATION " 
        	        +"FROM " 
        	        +"  (SELECT GPF_NO, " 
        	        +"    REL_MONTH " 
        	        +"    ||'/' " 
        	        +"    ||REL_YEAR AS REL_YEAR_MONTH, " 
        	        +"    AC_YEAR, " 
        	        +"    AC_MONTH, " 
        	        +"    EMPLOYEE_ID, " 
        	        +"    WITHDRAW_TYPE, " 
        	        +"    CASE " 
        	        +"      WHEN TYPE_TRANS='CR' " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE NULL " 
        	        +"    END AS WITH_CR, " 
        	        +"    CASE " 
        	        +"      WHEN (type_trans='DB' " 
        	        +"      OR type_trans  IS NULL) " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE NULL " 
        	        +"    END AS WITH_DB, " 
        	        +"    CASE " 
        	        +"      WHEN TYPE_TRANS='CR' " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE 0 " 
        	        +"    END AS vWITH_CR, " 
        	        +"    CASE " 
        	        +"      WHEN (type_trans='DB' " 
        	        +"      OR type_trans  IS NULL) " 
        	        +"      THEN WITHDRWAL_AMOUNT " 
        	        +"      ELSE 0 " 
        	        +"    END AS vWITH_DB, " 
        	        +"    WITHD_INST_NO, " 
        	        +"    WITHD_TOT_INST, " 
        	        +"    WITHD_TOT_INST*WITHD_INST_NO AS CON_TOTAL, " 
        	        +"    ACC_UNIT_ID " 
        	        +"  FROM HRM_GPF_WITHDRAWALNEW_TEMP " 
        	        +"  WHERE ac_year= "+ gpfYear
        	        +"  AND ac_month = "+ gpfMonth
        	        +"  and ACC_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS )"
        	        +"  )a " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT gpf_no AS gpfno, " 
        	        +"    employee_id, " 
        	        +"    REGEXP_REPLACE(employee_name,'\\s*', '') " 
        	        +"    ||'.' " 
        	        +"    ||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') AS employee_name " 
        	        +"  FROM hrm_mst_employees " 
        	        +"  )b " 
        	        +"ON a.gpf_no=b.gpfno " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT designation_id, " 
        	        +"    employee_id AS emp_id, " 
        	        +"    OFFICE_ID " 
        	        +"  FROM hrm_emp_current_posting " 
        	        +"  )c " 
        	        +"ON b.employee_id=c.emp_id " 
        	        +"LEFT OUTER JOIN " 
        	        +"  ( SELECT designation_id AS des_id,designation FROM hrm_mst_designations " 
        	        +"  )d " 
        	        +"ON d.des_id=c.designation_id " 
        	        +"LEFT OUTER JOIN " 
        	        +"  (SELECT ACCOUNTING_UNIT_ID, " 
        	        +"    ACCOUNTING_UNIT_NAME, " 
        	        +"    ACCOUNTING_UNIT_OFFICE_ID " 
        	        +"  FROM FAS_MST_ACCT_UNITS " 
        	        +"  WHERE ACCOUNTING_UNIT_ID NOT IN (5,6,999) " 
        	        +"  )f " 
        	        +"ON F.ACCOUNTING_UNIT_ID=a.ACC_UNIT_ID " 
        	        +"ORDER BY ACCOUNTING_UNIT_ID, " 
        	        +"  gpf_no, " 
        	        +"  ac_year, " 
        	        +"  AC_MONTH ";


    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_regular_DB.jasper"));
    	    	//     System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	     } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	else if(gpfShedule.equals("GPFI2C")){
            //	System.out.print("GPF-Impound(2003)Credit>>>>>>>>>>> ");
            	 String alloffice=request.getParameter("allofficeid");
    	           /*
    	            * 
    	            * select coalesce(gpf_no,'')as gpf_no,rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans from hrm_gpf_impound_disbnew where ac_year="+gpfYear +" and ac_month="+gpfMonth +
            	        		"and type_trans="+imp_type+" and impound_type="+type+" and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) )a " +
            	        		"left outer join " +
            	        		"(select gpf_no as gpfno,employee_id,employee_name ||'.'|| EMPLOYEE_INITIAL as employee_name  from  hrm_mst_employees)b " +
            	        		"on a.gpf_no=b.gpfno " +
            	        		"left outer join " +
            	        		"( " +
            	        		"select designation_id,employee_id as emp_id from hrm_emp_current_posting" +
            	        		" )c " +
            	        		"on b.employee_id=c.emp_id " +
            	        		"left outer join " +
            	        		"( " +
            	        		"select designation_id as des_id,designation from hrm_mst_designations )d " +
            	        		"on d.des_id=c.designation_id order by gpf_no" +
            	        		"" +
            	        		"" +
            	        		"
    	            */
      	      //    System.out.println("Region selected.."+alloffice);
      	       //   System.out.println("Office selected1.."+officeselected);
            	type="'Imp2003'";
            	imp_type="'CR'";
            	title="GPF-Impound(2003) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and impound_type="+type+"  and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	  //   System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Credit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	else if(gpfShedule.equals("GPFI2D")){
            //	System.out.print("GPF-Impound(2003)Debit>>>>>>>>>>> ");
            	 String alloffice=request.getParameter("allofficeid");
    	           
      	     //     System.out.println("Region selected.."+alloffice);
      	      //    System.out.println("Office selected1.."+officeselected);
            	type="'Imp2003'";
            	imp_type="'DB'";
            	title="GPF-Impound(2003) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and impound_type="+type+"  and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	   	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	//     System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Debit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	else if(gpfShedule.equals("GPFIRC")){
            	//System.out.print("GPF-Impound(Regular)Credit>>>>>>>>>>> ");
            	 String alloffice=request.getParameter("allofficeid");
    	           
      	       //   System.out.println("Region selected.."+alloffice);
      	       //   System.out.println("Office selected1.."+officeselected);
            	type="'ImpReg'";
            	imp_type="'CR'";
            	title="GPF-Impound(Regular) Credit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and impound_type="+type+"  and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	 //    System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Credit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        	else if(gpfShedule.equals("GPFIRD")){
            	//System.out.print("GPF-Impound(Regular)Debit>>>>>>>>>>> ");
            	 String alloffice=request.getParameter("allofficeid");
    	           
      	       //   System.out.println("Region selected.."+alloffice);
      	       //   System.out.println("Office selected1.."+officeselected);
            	type="'ImpReg'";
            	imp_type="'DB'";
            	title="GPF-Impound(Regular) Debit Schedule for the Month of "+gpfMonth+"/"+gpfYear;
            	        String Query="select coalesce(gpf_no,'')as gpf_no,coalesce(ACCOUNTING_UNIT_ID,''),coalesce(ACCOUNTING_UNIT_NAME,''),rel_year_month,ac_year,ac_month,employee_name,impound_amount,type_trans,designation from " +
            	        		"(select gpf_no,rel_month||'/'||rel_year as rel_year_month,ac_year,ac_month,employee_id,impound_amount,type_trans,ACCOUNTING_UNIT_ID " +
            	        		"from hrm_gpf_impound_disbnew where ac_year="+gpfYear +"  and ac_month="+gpfMonth +" and type_trans="+imp_type+" and impound_type="+type+"  and ACCOUNTING_UNIT_ID in " +
	        	        		"(select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where  ACCOUNTING_UNIT_OFFICE_ID in ("+officeselected+")) " +
            	        		")a left outer join (select gpf_no as gpfno,employee_id,REGEXP_REPLACE(employee_name,'\\s*', '')||'.'||REGEXP_REPLACE(EMPLOYEE_INITIAL,'\\s*', '') as employee_name  from  hrm_mst_employees " +
            	        		")b on a.gpf_no=b.gpfno left outer join ( select designation_id,employee_id as emp_id from hrm_emp_current_posting " +
            	        		")c on b.employee_id=c.emp_id left outer join ( select designation_id as des_id,designation from hrm_mst_designations " +
            	        		")d on d.des_id=c.designation_id left outer join " +
            	        		"(select ACCOUNTING_UNIT_ID,ACCOUNTING_UNIT_NAME,ACCOUNTING_UNIT_OFFICE_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in (5,6,999)" +
            	        		")f on f.ACCOUNTING_UNIT_ID=a.accounting_unit_id " +
            	        		"order by ACCOUNTING_UNIT_ID,gpf_no,ac_year,ac_month";

    	    	System.out.println("Before");
    	    	System.out.println(Query);
    	    	try {
    	    		 map = new HashMap();
    	    		reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/gpf_schedule_impound.jasper"));
    	    	  //   System.out.println("reportFile"+ reportFile);
    	    	       jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());	    	   
    	    	       map.put("Title",title);
    	    	       map.put("query",Query);
    	    	       map.put("column_Amount","Debit");
    	    	      } catch (Exception e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
    	    	System.out.println("After");
            	}
        }
        
        JasperPrint jasperPrint;
		try {
			jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
		
	       
	       
	       if (!reportFile.exists())
	       throw new JRRuntimeException("File J not found. The report design must be compiled first.");

	       if (output.equalsIgnoreCase("HTML"))   
	       {
	                   response.setContentType("text/html");
	                   response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Schedule_Report.html\"");
	                   PrintWriter out = response.getWriter();
	                   JRHtmlExporter exporter = new JRHtmlExporter();
	                   // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
	                   //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
	                   //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
	                   //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
	                   exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
	                   exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
	                   exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
	                   exporter.exportReport();
	                    out.flush();
	                   out.close();
	       }
	       else      if (output.equalsIgnoreCase("PDF"))   
	       {
	                  System.out.println("pdf generated");
	              
	                   byte buf[] = 
	                     JasperExportManager.exportReportToPdf(jasperPrint);
	                   response.setContentType("application/pdf");
	                   response.setContentLength(buf.length);
	                  // response.setHeader("content-disposition", "inline;filename=OpenActionItems.pdf");
	                  //response.setContentType("application/force-download");
	               
	                   response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Schedule_Report.pdf\"");
	                   OutputStream out = response.getOutputStream();
	                   out.write(buf, 0, buf.length);
	                   out.close();
	       }
	       else      if (output.equalsIgnoreCase("EXCEL"))   
	       {
	  
	                response.setContentType("application/vnd.ms-excel");
	                response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Schedule_Report.xls\"");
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
	       else      if (output.equalsIgnoreCase("TXT"))   
	       {
	       
	               response.setContentType("text/plain");
	                response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Schedule_Report.txt\"");
	                
	           JRTextExporter exporter = new JRTextExporter();
	           exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
	           ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
	           exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,txtReport); 
	           exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Integer(200));
	           exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Integer(50));
	           exporter.exportReport(); 
	           
	                byte []bytes;
	               bytes = txtReport.toByteArray();
	               ServletOutputStream ouputStream = response.getOutputStream();
	               ouputStream.write(bytes, 0, bytes.length);
	               ouputStream.flush();
	               ouputStream.close();

		
	}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
     
}
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


        
        
		  
        
        Connection connection = null;
            PreparedStatement ps1=null;
            Statement s=null;
            ResultSet result1=null;
        try {


        ResourceBundle rs =
        ResourceBundle.getBundle("Servlets.Security.servlets.Config");
        String ConnectionString = "";

        String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
        String strdsn = rs.getString("Config.DSN");
        String strhostname = rs.getString("Config.HOST_NAME");
        String strportno = rs.getString("Config.PORT_NUMBER");
        String strsid = rs.getString("Config.SID");
        String strdbusername = rs.getString("Config.USER_NAME");
        String strdbpassword = rs.getString("Config.PASSWORD");

//        ConnectionString =
//            strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + 
//            ":" + strsid.trim();
        ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

        Class.forName(strDriver.trim());
        connection =
            DriverManager.getConnection(ConnectionString, strdbusername.trim(), 
                                        strdbpassword.trim());
        } catch (Exception ex) {
        String connectMsg =
        "Could not create the connection" + ex.getMessage() + " " + 
        ex.getLocalizedMessage();
        System.out.println(connectMsg);
        }
        try
        {
            HttpSession session=request.getSession(false);
            if(session==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");

            }
            System.out.println(session);

        }catch(Exception e)
        {
        System.out.println("Redirect Error :"+e);
        }
             ResultSet result=null;
             PreparedStatement ps=null;
                            
            System.out.println("Employee Detail Report GET");
            response.setContentType("text/html");
            response.setHeader("Cache-Control","no-cache");
            PrintWriter out = response.getWriter();
            String strCommand="",optview="";
            
            try {
                strCommand=request.getParameter("OLevel");
                System.out.println("Command....."+strCommand);
                optview=request.getParameter("optview");
                System.out.println("optview....."+optview);
               
            }
            
            catch(Exception e) {
                System.out.println("Exception in assigning..."+e);
            }
        String html="";
        if(strCommand.equalsIgnoreCase("region"))
        {
        
        
        /*  to get the office level  */
                        HttpSession session=request.getSession(false);
                        UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                         
                       System.out.println("user id::"+empProfile.getEmployeeId());
                       int empid=empProfile.getEmployeeId();
                       int oid=0;
                       String deptid="",offlevel="";
                       
                            try
                           {
                                  
                                   ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                           " inner join com_mst_offices b on b.office_id=a.office_id "+
                                           " where a.employee_id=?" );
                                   ps.setInt(1,empid);
                                   ResultSet results=ps.executeQuery();
                                        if(results.next()) 
                                        {
                                           offlevel=results.getString("OFFICE_LEVEL_ID");
                                           oid=results.getInt("office_id");
                                        }
                                   results.close();
                                   ps.close();
                                       /* other office  */ 
                                       String  profile=(String)session.getAttribute("profile");
                                       if(profile.equalsIgnoreCase("other")) {
                                          offlevel="HO";
                                          ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                          ps.setString(1,offlevel);
                                          results=ps.executeQuery();
                                               if(results.next()) 
                                               {
                                                   oid=results.getInt("office_id");
                                               }
                                       }
                                            /* other office  */ 
                                   System.out.println("office id:"+oid);
                                   System.out.println("dept id:"+deptid);
                                   
                                   }
                                    catch(Exception e)
                           {
                               System.out.println(e);
                           }
                           
        /*  to get the office level  */
        
        /* find the specific Office */
        
        
        try
        {
             if(offlevel.equalsIgnoreCase("CL")){
                PreparedStatement psc=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                psc.setInt(1,oid);
                ResultSet rsc=psc.executeQuery();
                if(rsc.next()) {
                    oid=rsc.getInt("CONTROLLING_OFFICE_ID");
                }
            }
            else  if(offlevel.equalsIgnoreCase("DN")){
                PreparedStatement psd=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                psd.setInt(1,oid);
                ResultSet rsd=psd.executeQuery();
                if(rsd.next()) {
                   int officecl=rsd.getInt("CONTROLLING_OFFICE_ID");
                    PreparedStatement psc=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                    psc.setInt(1,officecl);
                    ResultSet rsc=psc.executeQuery();
                    if(rsc.next()) {
                       oid=rsc.getInt("CONTROLLING_OFFICE_ID");
                    }
                }
            }
        }
        catch(Exception e){
            System.out.println("error in find specific region :"+e);
        }
                
                       
        System.out.println("region office Id:"+oid);
        
        /* end of find the specific office  region*/
        
        
        
        
        System.out.println("region");
        System.out.println("Command::"+strCommand);
        try
        {
        //String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW  ";
        if(offlevel.equalsIgnoreCase("HO")){
          String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW ";
          ps=connection.prepareStatement(sql );
          result=ps.executeQuery();
        }
        else
        {
          String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW where REGION_OFFICE_ID=? ";
          ps=connection.prepareStatement(sql );
          ps.setInt(1,oid);
          result=ps.executeQuery();
        }
        
        int count=0;
        html="<table cellpadding=0 cellspacing=0 border=0 width='100%'>";
        html=html+"<tr ><td colspan='2'><a href='javascript:regionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:regionclose()'>Close</a></td></tr>";
        boolean bool=false;
        while(result.next()) {
            if(bool=!bool)
            {
                
                html=html+"<tr bgcolor=\"pink\"><td><input type='checkbox' name='chkregion' value='"+result.getInt("REGION_OFFICE_ID")+"'  ></td>";
                html=html+"<td>"+result.getString("REGION_OFFICE_NAME")+"</td></tr>";
            }
            else 
            {
                
                html=html+"<tr ><td><input type='checkbox' name='chkregion' value='"+result.getInt("REGION_OFFICE_ID")+"' ></td>";
                html=html+"<td>"+result.getString("REGION_OFFICE_NAME")+"</td></tr>";
            }
            count++;
        }
        
        if(count==0)
        {
        html="There is no Region";
        }
        /*
        else {
        if(offlevel.equalsIgnoreCase("HO")){
        html=html+"<tr ><td colspan='2'><a href='javascript:regionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:regionclose()'>Close</a></td></tr>";
        }
        else {
            html=html+"<tr ><td colspan='2'><a href='javascript:regionclose()'>Close</a></td></tr>";
        }
        //html=html+"</table>"; 
        
        }*/
         html=html+"</table>"; 
        
        }
        catch(Exception e) {
        System.out.println("Region selection error "+e);
        html="There is no Region";
        
        }
        
        }
        else if(strCommand.equalsIgnoreCase("circle"))
        {
        
        System.out.println("circle");
        System.out.println("Command::"+strCommand);
        
        
        /*  to get the office level  */
                            HttpSession session=request.getSession(false);
                            UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                             
                           System.out.println("user id::"+empProfile.getEmployeeId());
                           int empid=empProfile.getEmployeeId();
                           int oid=0;
                           String deptid="",offlevel="";
                           
                                try
                               {
                                      
                                       ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                               " inner join com_mst_offices b on b.office_id=a.office_id "+
                                               " where a.employee_id=?" );
                                       ps.setInt(1,empid);
                                       ResultSet results=ps.executeQuery();
                                            if(results.next()) 
                                            {
                                               offlevel=results.getString("OFFICE_LEVEL_ID");
                                               oid=results.getInt("office_id");
                                            }
                                       results.close();
                                       ps.close();
                                           /* other office  */ 
                                           String  profile=(String)session.getAttribute("profile");
                                           if(profile.equalsIgnoreCase("other")) {
                                              offlevel="HO";
                                              ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                              ps.setString(1,offlevel);
                                              results=ps.executeQuery();
                                                   if(results.next()) 
                                                   {
                                                       oid=results.getInt("office_id");
                                                   }
                                           }
                                                /* other office  */ 
                                       System.out.println("office id:"+oid);
                                       System.out.println("dept id:"+deptid);
                                       
                                       }
                                        catch(Exception e)
                               {
                                   System.out.println(e);
                               }
                               
        /*  to get the office level  */       
        
        /* find the specific Office */
        
        
        try
        {
                 if(offlevel.equalsIgnoreCase("DN")){
                    PreparedStatement psd=connection.prepareStatement("select CONTROLLING_OFFICE_ID from COM_OFFICE_CONTROL where OFFICE_ID=?");
                    psd.setInt(1,oid);
                    ResultSet rsd=psd.executeQuery();
                    if(rsd.next()) {
                      oid=rsd.getInt("CONTROLLING_OFFICE_ID");
                        
                    }
                }
            }
            catch(Exception e){
                System.out.println("error in find specific region :"+e);
            }
                    
                           
        System.out.println("circle office Id:"+oid);
        
        /* end of find the specific office  region*/
        
        
        
        
        
        
        
        try
        {
        String options=request.getParameter("regions");
        System.out.println("Region selected:"+options);
        if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
                
                String sql="select  CIRCLE_OFFICE_ID,CIRCLE_OFFICE_NAME from COM_MST_CIRCLES_HVIEW where REGION_OFFICE_ID in ("+options+")";
            System.out.println(sql);
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
        }
        else {
            String sql="select  CIRCLE_OFFICE_ID,CIRCLE_OFFICE_NAME from COM_MST_CIRCLES_HVIEW where CIRCLE_OFFICE_ID ="+oid;
            System.out.println(sql);
            Statement st=connection.createStatement( );
            result=st.executeQuery(sql);
            
        }
        int count=0;
        html="<table cellpadding=0 cellspacing=0 border=0  width='100%'>";
            html=html+"<tr ><td colspan='2'><a href='javascript:circleselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:circleclose()'>Close</a></td></tr>";
        boolean bool=false;
        while(result.next()) {
            if(bool=!bool)
            {
            html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='chkcircle' value='"+result.getInt("CIRCLE_OFFICE_ID")+"'  ></td>";
            html=html+"<td >"+result.getString("CIRCLE_OFFICE_NAME")+"</td></tr>";
            }
            else
            {
            html=html+"<tr ><td ><input type='checkbox' name='chkcircle' value='"+result.getInt("CIRCLE_OFFICE_ID")+"' ></td>";
            html=html+"<td >"+result.getString("CIRCLE_OFFICE_NAME")+"</td></tr>";
            }
            count++;
        }
        html=html+"</table>";
        
        if(count==0)
        {
            html="There is no Circle";
        }
        /*
        else {
            if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")){
                    html=html+"<tr ><td colspan='2'><a href='javascript:circleselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:circleclose()'>Close</a></td></tr>";
            }
            else {
                html=html+"<tr ><td colspan='2'><a href='javascript:circleclose()'>Close</a></td></tr>";
            }
            html=html+"</tbody></table>"; 
            
        }*/
        
         html=html+"</tbody></table>"; 
        
        }
        catch(Exception e) {
        System.out.println("Circle selection error "+e);
        html="There is no Circle";
        
        }
        }
        
        else if(strCommand.equalsIgnoreCase("division"))
        {
        
        System.out.println("division");
        System.out.println("Command::"+strCommand);
        /*  to get the office level  */
                                HttpSession session=request.getSession(false);
                                UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                                 
                               System.out.println("user id::"+empProfile.getEmployeeId());
                               int empid=empProfile.getEmployeeId();
                               int oid=0;
                               String deptid="",offlevel="";
                               
                                    try
                                   {
                                          
                                           ps=connection.prepareStatement("select b.OFFICE_LEVEL_ID,a.office_id from hrm_emp_current_posting a "+
                                                   " inner join com_mst_offices b on b.office_id=a.office_id "+
                                                   " where a.employee_id=?" );
                                           ps.setInt(1,empid);
                                           ResultSet results=ps.executeQuery();
                                                if(results.next()) 
                                                {
                                                   offlevel=results.getString("OFFICE_LEVEL_ID");
                                                   oid=results.getInt("office_id");
                                                }
                                           results.close();
                                           ps.close();
                                               /* other office  */ 
                                               String  profile=(String)session.getAttribute("profile");
                                               if(profile.equalsIgnoreCase("other")) {
                                                  offlevel="HO";
                                                  ps=connection.prepareStatement("select office_id from com_mst_offices where  office_level_id=? ");
                                                  ps.setString(1,offlevel);
                                                  results=ps.executeQuery();
                                                       if(results.next()) 
                                                       {
                                                           oid=results.getInt("office_id");
                                                       }
                                               }
                                                    /* other office  */ 
                                           System.out.println("office id:"+oid);
                                           System.out.println("dept id:"+deptid);
                                           
                                           }
                                            catch(Exception e)
                                   {
                                       System.out.println(e);
                                   }
                                   
            /*  to get the office level  */       
            
            /* find the specific Office */
            
          
                                           
            System.out.println("division office Id:"+oid);
            
            /* end of find the specific office  region*/
        
        
        
        
        
        
        try
        {
            String options=request.getParameter("circles");
            String oftyp=request.getParameter("offtype");
            String reg=request.getParameter("regions");
            
            System.out.println("circle selected:"+options);
            System.out.println("office type selected..."+oftyp);
            System.out.println("region selected...."+reg);
            if(offlevel.equalsIgnoreCase("HO")){
                 //   String   sql="select  DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME from COM_MST_DIVISIONS_HVIEW where  CIRCLE_OFFICE_ID in ("+options+")";
                   
                   
                   String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                               " (" +
                               " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                               " where REGION_OFFICE_ID in ("+reg+") and CIRCLE_OFFICE_ID in ("+options+") "+
                               " ) a" +
                               " left outer join" +
                               " (" +
                               " select office_id ,primary_work_id from com_mst_offices" +
                               " ) b" +
                               " on a.division_office_id=b.office_id" +
                               " where primary_work_id in ("+oftyp+")";
                     
                     System.out.println(sql); 
                      /*     
                  ps1=connection.prepareStatement(sql);      
                  ps1.setString(1,options);
                  ps1.setString(2,oftyp);
                  result=ps1.executeQuery();
                  */
                  
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
                
            }
            else if(offlevel.equalsIgnoreCase("RN"))
            {
                
                
                String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                            " (" +
                            " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                            " where REGION_OFFICE_ID in ("+oid+") and CIRCLE_OFFICE_ID in ("+options+") "+
                            " ) a" +
                            " left outer join" +
                            " (" +
                            " select office_id ,primary_work_id from com_mst_offices" +
                            " ) b" +
                            " on a.division_office_id=b.office_id" +
                            " where primary_work_id in ("+oftyp+")";
                  
                  System.out.println(sql); 
                   /*     
                ps1=connection.prepareStatement(sql);
                ps1.setString(1,options);
                ps1.setString(2,oftyp);
                result=ps1.executeQuery();
                */
                
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
            }
            else if(offlevel.equalsIgnoreCase("CL"))
            {
                String sql=" select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,primary_work_id from " +
                            " (" +
                            " select DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME,circle_office_id,REGION_OFFICE_ID from COM_MST_DIVISIONS_HVIEW" +
                            " where REGION_OFFICE_ID in ("+oid+") and CIRCLE_OFFICE_ID in ("+options+") "+
                            " ) a" +
                            " left outer join" +
                            " (" +
                            " select office_id ,primary_work_id from com_mst_offices" +
                            " ) b" +
                            " on a.division_office_id=b.office_id" +
                            " where primary_work_id in ("+oftyp+")";
                  
                  System.out.println(sql); 
                   /*     
                ps1=connection.prepareStatement(sql);
                ps1.setString(1,options);
                ps1.setString(2,oftyp);
                result=ps1.executeQuery();
                */
                
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
            }

            else {
                String   sql="select  DIVISION_OFFICE_ID,DIVISION_OFFICE_NAME from COM_MST_DIVISIONS_HVIEW where  DIVISION_OFFICE_ID ="+oid;
                Statement st=connection.createStatement( );
                result=st.executeQuery(sql);
            }
        
          
         int count=0;
         html="<table cellpadding=0 cellspacing=0 border=0  width='100%'>";
         html=html+"<tr ><td colspan='2'><a href='javascript:divisionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:divisionclose()'>Close</a></td></tr>";
         boolean bool=false;
            while(result.next()) {
                if(bool=!bool)
                {
                html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='chkdivision' value='"+result.getInt("DIVISION_OFFICE_ID")+"' ></td>";
                html=html+"<td >"+result.getString("DIVISION_OFFICE_NAME")+"</td></tr>";
                }
                else
                {
                html=html+"<tr ><td ><input type='checkbox' name='chkdivision' value='"+result.getInt("DIVISION_OFFICE_ID")+"' ></td>";
                html=html+"<td >"+result.getString("DIVISION_OFFICE_NAME")+"</td></tr>";
                }
                count++;
            }
            html=html+"</table>";
        
            if(count==0)
            {
                html="There is no Division";
            }
            /*
            else {
                if(offlevel.equalsIgnoreCase("HO") || offlevel.equalsIgnoreCase("RN")  || offlevel.equalsIgnoreCase("CL")){
                html=html+"<tr ><td colspan='2'><a href='javascript:divisionselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:divisionclose()'>Close</a></td></tr>";
                }
                else{
                    html=html+"<tr ><td colspan='2'><a href='javascript:divisionclose()'>Close</a></td></tr>";
                }
                html=html+"</tbody></table>"; 
                
            }*/
            
             html=html+"</tbody></table>"; 
            
        }
        catch(Exception e) {
            System.out.println("Division selection error "+e);
            html="There is no Division";
            
        }
        
        }
        
        else if(strCommand.equalsIgnoreCase("offtype"))
        {
            
                  
           
            
            
            System.out.println("office type.......");
            System.out.println("Command::"+strCommand);
            try
            {
            //String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW  ";
            System.out.println("before select statement");
            /*
            if(strCommand.equalsIgnoreCase("offtype"))
            {*/
              System.out.println("inside offtype");
              String sql="select * from COM_MST_WORK_NATURE";
              System.out.println(sql);
              ps1=connection.prepareStatement(sql);
              //s=connection.createStatement();
              result1=ps1.executeQuery(sql);
              System.out.println(result1);
              
                 
           // }
            /*
            else
            {
              String sql="select  REGION_OFFICE_ID,REGION_OFFICE_NAME from COM_MST_REGIONS_HVIEW where REGION_OFFICE_ID=? ";
              ps=connection.prepareStatement(sql );
              ps.setInt(1,oid);
              result=ps.executeQuery();
            }
            */
            int count=0;
            System.out.println(count);
            html="<table cellpadding=0 cellspacing=0 border=0 width='100%'>";
            html=html+"<tr ><td colspan='2'><a href='javascript:offtypeselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:offtypeclose()'>Close</a></td></tr>";
            System.out.println(html);
            
            boolean bool=false;
            System.out.println(bool);
            System.out.println(result1);
            while(result1.next()) 
            {
              
                if(bool=!bool)
                {
                             
                    html=html+"<tr bgcolor=\"pink\"><td><input type='checkbox' name='chkofftype' value='"+result1.getString("WORK_NATURE_ID")+"' onclick='oftypeonchange()' ></td>";
                    html=html+"<td>"+result1.getString("WORK_NATURE_DESC")+"</td></tr>";
                    System.out.println(html);      
                    
                 }
               
                else 
                {
                    System.out.println("inside else part");
                    html=html+"<tr ><td><input type='checkbox' name='chkofftype' value='"+result1.getString("WORK_NATURE_ID")+"' onclick='oftypeonchange()'></td>";
                    html=html+"<td>"+result1.getString("WORK_NATURE_DESC")+"</td></tr>";
                }
               count++;
            }
               // html=html+"</table>";
            
            if(count==0)
            {
            html="There is no Office Type";
            }
            /*
            else {
            if(strCommand.equalsIgnoreCase("offtype"))
            {
            html=html+"<tr ><td colspan='2'><a href='javascript:offtypeselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:offtypeclose()'>Close</a></td></tr>";
            }
            else {
                html=html+"<tr ><td colspan='2'><a href='javascript:offtypeclose()'>Close</a></td></tr>";
            }
            html=html+"</tbody></table>"; 
            
            }*/
            
             html=html+"</tbody></table>";
            }
            
            
            
            catch(Exception e) {
            System.out.println("Office Type selection error "+e.getMessage());
            html="There is no Office Type";
            
            }
            
            }
        
        
        System.out.println("Html:"+html);
        out.println(html);
        
            
            
        
        
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doProcess(request, response);
	}    

}
