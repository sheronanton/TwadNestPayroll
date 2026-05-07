package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

import Servlets.Security.classes.UserProfile;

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

//import com.sun.xml.internal.messaging.saaj.util.ByteOutputStream;

/**
 * Servlet implementation class ViewBalanceReport
 */
public class GPF_Interest_OB extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Interest_OB() {
        super();
      
    }
private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
{
	   Connection con=null;
	   ResultSet rs=null;
	    PreparedStatement ps=null;
	    int office_id=0;
	   int empid=0;
	   String xml="";
	   long l=0;
	  
	   l=System.currentTimeMillis();
	   Timestamp     ts=new Timestamp(l);
	   String updatedby=null;
	   
	  
       try {
    	     
                                ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                String ConnectionString="";
                                String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                String strdsn=rs1.getString("Config.DSN");
                                String strhostname=rs1.getString("Config.HOST_NAME");
                                String strportno=rs1.getString("Config.PORT_NUMBER");
                                String strsid=rs1.getString("Config.SID");
                                String strdbusername=rs1.getString("Config.USER_NAME");
                                String strdbpassword=rs1.getString("Config.PASSWORD");
                                /*String strhostname="164.100.167.14";
                                String strportno="1521";
                                String strsid="twaddb";
                                String strdbusername="twadlive";
                                String strdbpassword="twadliveaeiou";*/
//                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                Class.forName(strDriver.trim());
                                con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
               }
               catch(Exception e)
                   {
                      System.out.println("Exception in openeing connection :"+e); 
                      //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                      
                   }
                       try
                               {
                    	   HttpSession session=request.getSession(false);
                           UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                            updatedby=(String)session.getAttribute("UserId");
            		       
                           
               	        
                   	//    System.out.println("user id::"+empProfile.getEmployeeId());
                   	    empid=empProfile.getEmployeeId();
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
                               
 // System.out.println("My Java called");
    String fin_year=request.getParameter("fin_year");
    String form=request.getParameter("form");
    String output="";
    String level=null,var=null;
//    System.out.println("ac_month-----------------="+ac_month); 
//    System.out.println("ac_year-----------------="+ac_year); 
//    System.out.println("first-----------------="+fin_year); 
//    System.out.println("first-----------------="+sel_month); 
 
	try
	{
		
		
		
		ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
	    ps.setInt(1,empid);
       rs=ps.executeQuery();
            if(rs.next()) 
            {
              office_id=rs.getInt(1);
            
            }
       rs.close();
       ps.close();
       //office_id=5000;
       System.out.println("office_id------------"+office_id);
       
       ps=con.prepareStatement("select OFFICE_LEVEL_ID from com_mst_offices where OFFICE_ID=?" );
	    ps.setInt(1,office_id);
       rs=ps.executeQuery();
            if(rs.next()) 
            {
              level=rs.getString(1);
            
            }
       rs.close();
       ps.close();
       System.out.println("level------------"+level);
       String MyQry="";
	//office_id=5000;
	if(form.equalsIgnoreCase("Not_Opted"))
	{
		 output=request.getParameter("optoutputtype");
		MyQry="" +
				"Select E.Employee_Id,E.Employee_Name||' '||E.Employee_Initial As Employee_Name,E.Gpf_No,Employee_Status_Desc,Decode(E.Dob,Null,'',E.Dob) As Dob,Date_Effective_From,E.Offid,E.Office_Name,Decode(F.Designation,Null,'',F.Designation) As Designation From " +
				"(Select C.Employee_Id,C.Employee_Name,C.Employee_Initial,C.Gpf_No,Employee_Status_Id,C.Dob,DATE_EFFECTIVE_FROM,C.Designation_Id,D.Offid,D.Office_Name From" +
				" (Select A.Employee_Id,A.Employee_Name,A.Employee_Initial,A.Gpf_No,Employee_Status_Id,A.Dob,Date_Effective_From,B.Designation_Id,B.Office_Id From " +
				" (select employee_id as empid,designation_id ,office_id,EMPLOYEE_STATUS_ID,to_char(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') as DATE_EFFECTIVE_FROM from hrm_emp_current_posting where EMPLOYEE_STATUS_ID in ('SAN','RES','VRS','DTH') and DATE_EFFECTIVE_FROM between to_date('01-APR-'||Substr($P{financial_year},1,Instr($P{financial_year},'-')-1),'dd-MON-yyyy') and to_date('31-MAR-'||Substr($P{financial_year},6,7),'dd-MON-yyyy'))b  " +
				"Left Outer Join " +
				"(select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees)a" +
				"	on a.employee_id=b.empid)c" +
				" left outer join" +
				"  (select office_id as offid,office_name from com_mst_offices)d" +
				" on c.office_id=d.offid)e" +
				" left outer join " +
				" (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F " +
				"	 On F.Desig=E.Designation_Id " +
				" Left Outer Join" +
				"   (" +
				"  Select Employee_Status_Id,Employee_Status_Desc From Hrm_Mst_Employee_Status " +
				"  )ee on ee.Employee_Status_Id=e.Employee_Status_Id order by E.Gpf_No";
		Map parameters = new HashMap();
		parameters.put("financial_year",fin_year);
		String s=	request.getRealPath("/Reports/Interest_Not_Opted.jrxml");
		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
		JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
	OutputStream os=response.getOutputStream();
    ByteArrayOutputStream bout=new ByteArrayOutputStream();
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Not_Opted.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Not_Opted.xls\"");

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
			//byte[] buf=bout.getBytes();
			//os.write(buf);
		}
/*	else if(output.equalsIgnoreCase("html"))
	{
		
		 response.setContentType("text/html");
		 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Not_Opted.html\"");
	//	 out = response.getWriter();
		 JRHtmlExporter exporter = new JRHtmlExporter();
		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
		 exporter.exportReport();
		  out.flush();
		 out.close();
		}*/
	os.close();
	}
	else if(form.equalsIgnoreCase("Opted"))
	{
		 output=request.getParameter("optoutputtype");
		MyQry="" +
		"Select E.Employee_Id,E.Employee_Name||' '||E.Employee_Initial As Employee_Name,E.Gpf_No,Employee_Status_Desc,Decode(E.Dob,Null,'',E.Dob) As Dob,Date_Effective_From,E.Offid,E.Office_Name,Decode(F.Designation,Null,'',F.Designation) As Designation From" +
		" (Select C.Employee_Id,C.Employee_Name,C.Employee_Initial,C.Gpf_No,Employee_Status_Id,C.Dob,DATE_EFFECTIVE_FROM,C.Designation_Id,D.Offid,D.Office_Name From " +
		" (Select A.Employee_Id,A.Employee_Name,A.Employee_Initial,A.Gpf_No,Employee_Status_Id,A.Dob,Date_Effective_From,B.Designation_Id,B.Office_Id From " +
		" (select employee_id as empid,designation_id ,office_id,EMPLOYEE_STATUS_ID,to_char(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') as DATE_EFFECTIVE_FROM from hrm_emp_current_posting where EMPLOYEE_STATUS_ID not in ('SAN','RES','VRS','DTH') and DATE_EFFECTIVE_FROM between to_date('01-APR-'||Substr($P{financial_year},1,Instr($P{financial_year},'-')-1),'dd-MON-yyyy') and to_date('31-MAR-'||Substr($P{financial_year},6,7),'dd-MON-yyyy'))b " +
		" Left Outer Join " +
		" (select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees)a " +
		" on a.employee_id=b.empid)c " +
		" left outer join " +
		" (select office_id as offid,office_name from com_mst_offices)d " +
		" on c.office_id=d.offid)e " +
		" left outer join " +
		" (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F " +
		" On F.Desig=E.Designation_Id " +
		" Left Outer Join " +
		" (" +
		" Select Employee_Status_Id,Employee_Status_Desc From Hrm_Mst_Employee_Status" +
		" )ee on ee.Employee_Status_Id=e.Employee_Status_Id order by E.Gpf_No";
Map parameters = new HashMap();
parameters.put("financial_year",fin_year);
String s=	request.getRealPath("/Reports/Interest_Opted.jrxml");
JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
JRDesignQuery query=new JRDesignQuery();
query.setText(MyQry);
jasperDesign.setQuery(query);
JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
OutputStream os=response.getOutputStream();
ByteArrayOutputStream bout=new ByteArrayOutputStream();
if(output.equalsIgnoreCase("pdf"))
{
response.setContentType("application/pdf");
response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Opted.pdf\"");
os.write(JasperManager.printReportToPdf(jasperPrint));
}
else if(output.equalsIgnoreCase("excel"))
{
response.setContentType("application/vnd.ms-excel");
response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Opted.xls\"");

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
	//byte[] buf=bout.getBytes();
	//os.write(buf);
}
/*else if(output.equalsIgnoreCase("html"))
{

 response.setContentType("text/html");
 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Interest_Opted.html\"");
 //out = response.getWriter();
 JRHtmlExporter exporter = new JRHtmlExporter();
 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
 exporter.exportReport();
  out.flush();
 out.close();
}*/
os.close();
}
	else if(form.equalsIgnoreCase("Reg_OB")){
		
		 output=request.getParameter("optoutputtype");
		MyQry="" +
		"Select E.Employee_Id,E.Employee_Name||' '||E.Employee_Initial As Employee_Name,ff.Gpf_No,Employee_Status_Desc,Opening_Balance_Regular,Decode(E.Dob,Null,'',E.Dob) As Dob,Date_Effective_From,E.Offid,E.Office_Name,Decode(F.Designation,Null,'',F.Designation) As Designation From" +
		"	( " +
		"Select Gpf_No,Opening_Balance_Regular From Hrm_Gpf_Regular_Ob Where Financial_Year=$P{financial_year} And Opening_Balance_Regular<0 " +
		")ff " +
		" inner Join " +
		"(Select C.Employee_Id,C.Employee_Name,C.Employee_Initial,C.Gpf_No,Employee_Status_Id,C.Dob,DATE_EFFECTIVE_FROM,C.Designation_Id,D.Offid,D.Office_Name From " +
		"		(Select A.Employee_Id,A.Employee_Name,A.Employee_Initial,A.Gpf_No,Employee_Status_Id,A.Dob,Date_Effective_From,B.Designation_Id,B.Office_Id From " +
		"		(select employee_id as empid,designation_id ,office_id,EMPLOYEE_STATUS_ID,to_char(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') as DATE_EFFECTIVE_FROM from hrm_emp_current_posting where employee_status_id in ('SAN','VRS','DTH','DIS','RES'))b" +
		"		Left Outer Join" +
		"		(Select Employee_Id,Employee_Name,Employee_Initial,Gpf_No,To_Char(Date_Of_Birth,'dd/mm/yyyy') As Dob From Hrm_Mst_Employees)A " +
		"		on a.employee_id=b.empid)c" +
		"		left outer join" +
		"		(Select Office_Id As Offid,Office_Name From Com_Mst_Offices)D" +
		"		on c.office_id=d.offid)e on ff.Gpf_No=e.Gpf_No left outer join" +
		"	(Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F " +
		"	On F.Desig=E.Designation_Id " +
		"Left Outer Join " +
		"( " +
		"Select Employee_Status_Id,Employee_Status_Desc From Hrm_Mst_Employee_Status " +
		")Ee On Ee.Employee_Status_Id=E.Employee_Status_Id order by ff.Gpf_No";
		Map parameters = new HashMap();
		parameters.put("financial_year",fin_year);
		String s=	request.getRealPath("/Reports/Negative_Regular_OB.jrxml");
		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
		JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
	OutputStream os=response.getOutputStream();
    ByteArrayOutputStream bout=new ByteArrayOutputStream();
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.xls\"");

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
			//byte[] buf=bout.getBytes();
			//os.write(buf);
		}
	/*else if(output.equalsIgnoreCase("html"))
	{
		
		 response.setContentType("text/html");
		 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.html\"");
	// out = response.getWriter();
		 JRHtmlExporter exporter = new JRHtmlExporter();
		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
		 exporter.exportReport();
		  out.flush();
		 out.close();
		}*/
	os.close();
	
	}
	else if(form.equalsIgnoreCase("slip"))
	{

		 String gpf_no=request.getParameter("txtEmpId1");
         fin_year=request.getParameter("fin_year");
		 output=request.getParameter("cmbReportType");
		MyQry="SELECT Month_Year, " 
+"  Employee_Id, " 
+"  Gpf_No, " 
+"  Emp_Name, " 
+"  Dob, " 
+"  Office_Id, " 
+"  Office_Name, " 
+"  Designation, " 
+"  Open_Bal, " 
+"  Imp_Bal_2003, " 
+"  Ref_Inst, " 
+"  Arr_Inst, " 
+"  Withdraw_Type, " 
+"  Imp_Open_Bal, " 
+"  With_Inst, " 
+"  ((coalesce(Interest,0)+coalesce(Excess_Interest_Db,0)+coalesce(Missing_Interest_Cr,0))-(coalesce(Excess_Interest_Cr,0)+coalesce(Missing_Interest_Db,0))) AS Interest, " 
+"  Accounting_Unit_Name, " 
+"  ACCOUNTING_UNIT_OFFICE_ID, " 
+"  accounting_unit_id, " 
+"  ((coalesce(imp_interest,0)+coalesce(missing_interest_imp_CR,0)+coalesce(excess_interest_imp_DB,0))-(coalesce(excess_interest_imp_CR,0)+coalesce(missing_interest_imp_DB,0))) AS imp_interest, " 
+"  miss_amt, " 
+"  ac_month, " 
+"  ac_year, " 
+"  Rel_Month_Year, " 
+"  sum_sub, " 
+"  sum_ref, " 
+"  sum_arr, " 
+"  Withdrwal_Amount, " 
+"  Imp_Amt_Cr, " 
+"  Imp_Amt_Db, " 
+"  Imp_Amt2003_Cr, " 
+"  Imp_Amt2003_Db, " 
+"  Excess_Interest_Cr, " 
+"  Excess_Interest_Db, " 
+"  Missing_Interest_Cr, " 
+"  Missing_Interest_Db, " 
+"  Excess_Interest_Imp_Cr, " 
+"  Missing_Interest_Imp_Cr, " 
+"  Missing_Interest_Imp_Db , " 
+"  Miss_Cr_Amt, " 
+"  Miss_Db_Amt, " 
+"  Miss_Imp_Cr_Amt, " 
+"  Miss_Imp_Db_Amount, " 
+"  Excess_Cr_Amt, " 
+"  Excess_Db_Amt, " 
+"  Excess_Imp_Cr_Amt, " 
+"  Excess_Imp_Db_Amount, " 
+"  Excess_Interest_Imp_Db, " 
+"  Tot_Ms_S_Cr_Amt, " 
+"  Tot_Ms_R_Cr_Amt, " 
+"  Tot_Ms_A_Cr_Amt, " 
+"  Tot_Ex_S_Cr_Amt, " 
+"  Tot_Ex_R_Cr_Amt, " 
+"  Tot_Ex_A_Cr_Amt, " 
+"  Tot_Ref, " 
+"  Tot_Sub, " 
+"  Tot_Arr, " 
+"  (coalesce(Tot_Sub,0)+coalesce(Tot_Ms_S_Cr_Amt,0)+coalesce(Tot_Ex_S_Cr_Amt,0)) AS Tot_Subs, " 
+"  (coalesce(tot_ref,0)+coalesce(tot_ex_r_cr_amt,0)+coalesce(tot_ms_r_cr_amt,0)) AS tot_refu, " 
+"  (coalesce(tot_arr,0)+coalesce(tot_ms_a_cr_amt,0)+coalesce(tot_ex_a_cr_amt,0)) AS tot_arr, " 
+"  tot_impound_CR, " 
+"  tot_impound_db, " 
+"  tot_imp2003_db, " 
+"  (coalesce(tot_impound_CR,0)+coalesce(missing_interest_imp_CR,0)+coalesce(excess_interest_imp_DB,0)) AS TOTIMPREG_CR, " 
+"  (coalesce(tot_impound_DB,0)+coalesce(missing_interest_imp_DB,0)+coalesce(excess_interest_imp_CR,0)) AS TOTIMPREG_DB, " 
+"  Excess_Int_Imp2003_Cr, " 
+"  Excess_Int_Imp2003_Db, " 
+"  Miss_Interest_Imp2003_Cr, " 
+"  Miss_Interest_Imp2003_Db, " 
+"  (coalesce(Tot_Imp2003_Cr,0)            +coalesce(Miss_Interest_Imp2003_Cr,0)+coalesce(Excess_Int_Imp2003_Db,0))                                                                                                                                                                                  AS Tot_Imp2003_Cr, " 
+"  (coalesce(Tot_Imp2003_Db,0)            +coalesce(Miss_Interest_Imp2003_Db,0)+coalesce(Excess_Int_Imp2003_Cr,0))                                                                                                                                                                                  AS Ttot_Imp2003_Db, " 
+"  (coalesce(Tot_With_Amount,0)           +coalesce(Miss_Db_Amt,0)+coalesce(Excess_Cr_Amt,0))                                                                                                                                                                                                       AS Tot_With_Amount, " 
+"  ((coalesce(Open_Bal,0)                 +coalesce(Tot_Sub,0)+coalesce(Tot_Ms_S_Cr_Amt,0)+coalesce(Tot_Ex_S_Cr_Amt,0)+coalesce(Tot_Arr,0)+coalesce(Tot_Ref,0)+coalesce(Interest,0))-coalesce(Tot_With_Amount,0))                                                                                                            AS Cb_Reg, " 
+"  (coalesce(Open_Bal,0)                  +coalesce(Tot_Sub,0)+coalesce(Tot_Ms_S_Cr_Amt,0)+coalesce(Tot_Ex_S_Cr_Amt,0)+coalesce(Tot_Arr,0)+coalesce(Tot_Ref,0)+coalesce(Interest,0))                                                                                                                                    AS Total_Reg, " 
+"  ((coalesce(Imp_Open_Bal,0)             +coalesce(Tot_Impound_Cr,0)+coalesce(Missing_Interest_Imp_Cr,0)+coalesce(Excess_Interest_Imp_Db,0)+coalesce(Imp_Interest,0))-(coalesce(Tot_Impound_Db,0)+coalesce(Missing_Interest_Imp_Db,0)+coalesce(Excess_Interest_Imp_Cr,0)))                                                  AS Cb_Impreg, " 
+"  (coalesce(Imp_Open_Bal,0)              +coalesce(Tot_Impound_Cr,0)+coalesce(Missing_Interest_Imp_Cr,0)+coalesce(Excess_Interest_Imp_Db,0)+coalesce(Imp_Interest,0))                                                                                                                                        AS Total_Impreg, " 
+"  ((coalesce(Imp_Bal_2003,0)             +coalesce(Tot_Imp2003_Cr,0)+((coalesce(Miss_Interest_Imp2003_Cr,0) +coalesce(Excess_Int_Imp2003_Db,0))-(coalesce(Miss_Interest_Imp2003_Db,0) -coalesce(Excess_Int_Imp2003_Cr,0))))-(coalesce(Tot_Imp2003_Db,0)+coalesce(Miss_Interest_Imp2003_Db,0)+coalesce(Excess_Int_Imp2003_Cr,0))) AS Cb_Imp2003, " 
+"  (coalesce(Imp_Bal_2003,0)              +coalesce(tot_imp2003_CR,0)+((coalesce(Miss_Interest_Imp2003_Cr,0) +coalesce(Excess_Int_Imp2003_Db,0))-(coalesce(Miss_Interest_Imp2003_Db,0) -coalesce(Excess_Int_Imp2003_Cr,0))))                                                                                       AS Tot_Imp2003, " 
+"  ((coalesce(Miss_Interest_Imp2003_Cr,0) +coalesce(Excess_Int_Imp2003_Db,0))-(coalesce(Miss_Interest_Imp2003_Db,0) -coalesce(Excess_Int_Imp2003_Cr,0)))  AS Tot_Int_Imp2003 " 
+"FROM "+
		"  (SELECT Month_Year, " +
		"    employee_id, " +
		"    gpf_no, " +
		"    EMP_NAME, " +
		"    dob, " +
		"    office_id, " +
		"    office_name, " +
		"    DESIGNATION, " +
		"    open_bal, " +
		"    ref_inst, " +
		"    imp_bal_2003, " +
		"    arr_inst, " +
		"    withdraw_type, " +
		"    imp_open_bal, " +
		"    with_inst, " +
		"    interest, " +
		"    ACCOUNTING_UNIT_NAME, " +
		"    ACCOUNTING_UNIT_OFFICE_ID, " +
		"    accounting_unit_id, " +
		"    imp_interest, " +
		"    miss_amt, " +
		"    aa.ac_month, " +
		"    aa.ac_year, " +
		"    CASE " +
		"      WHEN Rel_Month IS NOT NULL " +
		"      AND Rel_Year   IS NOT NULL " +
		"      THEN TO_CHAR(to_date(Rel_Month,'mm'),'mm') " +
		"        ||'/' " +
		"        ||Rel_Year " +
		"      WHEN (Rel_Month    IS NULL " +
		"      AND Rel_Year       IS NULL) " +
		"      AND (with_rel_year IS NOT NULL " +
		"      AND with_rel_month IS NOT NULL) " +
		"      THEN TO_CHAR(to_date(with_rel_month,'mm'),'mm') " +
		"        ||'/' " +
		"        ||with_rel_year " +
		"      WHEN (with_rel_year IS NULL " +
		"      AND with_rel_year   IS NULL) " +
		"      AND (imp_rel_year   IS NOT NULL " +
		"      AND imp_rel_month   IS NOT NULL) " +
		"      THEN TO_CHAR(to_date(imp_rel_month,'mm'),'mm') " +
		"        ||'/' " +
		"        ||imp_rel_year " +
		"    END              AS Rel_Month_Year , " +
		"    Sub_Amount       AS sum_sub, " +
		"    Ref_Amount       AS sum_ref, " +
		"    arr_amount       AS sum_arr, " +
		"    Withdrwal_Amount AS Withdrwal_Amount, " +
		"    CASE " +
		"      WHEN type_trans ='CR' " +
		"      AND impound_type='ImpReg' " +
		"      THEN sumIMPOUND_AMOUNT " +
		"    END AS imp_amt_cr, " +
		"    CASE " +
		"      WHEN type_trans ='DB' " +
		"      AND impound_type='ImpReg' " +
		"      THEN sumIMPOUND_AMOUNT " +
		"    END AS imp_amt_DB, " +
		"    CASE " +
		"      WHEN type_trans ='CR' " +
		"      AND impound_type='Imp2003' " +
		"      THEN sumIMPOUND_AMOUNT " +
		"    END AS imp_amt2003_cr, " +
		"    CASE " +
		"      WHEN type_trans ='DB' " +
		"      AND impound_type='Imp2003' " +
		"      THEN sumIMPOUND_AMOUNT " +
		"    END AS Imp_Amt2003_Db, " +
		"    Excess_Interest_CR, " +
		"    Excess_Interest_DB, " +
		"    missing_interest_CR, " +
		"    missing_interest_DB, " +
		"    excess_interest_imp_CR, " +
		"    excess_interest_imp_DB, " +
		"    coalesce(missing_interest_imp_CR,0)missing_interest_imp_CR, " +
		"    coalesce(miss_cr_amt,0)miss_cr_amt, " +
		"    coalesce(miss_db_amt,0)miss_db_amt, " +
		"    coalesce(miss_imp_cr_amt,0)miss_imp_cr_amt, " +
		"    coalesce(miss_imp_db_amount,0)miss_imp_db_amount, " +
		"    coalesce(excess_cr_amt,0)excess_cr_amt, " +
		"    coalesce(excess_db_amt,0)excess_db_amt, " +
		"    coalesce(excess_imp_cr_amt,0)excess_imp_cr_amt, " +
		"    coalesce(excess_imp_db_amount,0)excess_imp_db_amount, " +
		"    coalesce(missing_interest_imp_DB,0)missing_interest_imp_DB, " +
		"    tot_ms_s_cr_amt, " +
		"    tot_ms_r_cr_amt, " +
		"    tot_ms_a_cr_amt, " +
		"    tot_ex_s_cr_amt, " +
		"    tot_ex_r_cr_amt, " +
		"    tot_ex_a_cr_amt, " +
		"    excess_int_imp2003_CR, " +
		"    excess_int_imp2003_DB, " +
		"    miss_interest_imp2003_CR, " +
		"    miss_interest_imp2003_DB " +
		"  FROM " +
		"    (SELECT TO_CHAR(Dat,'mm') AS ac_month, " +
		"      TO_CHAR(Dat,'yyyy')     AS ac_year, " +
		"      TO_CHAR(Dat,'mm/yyyy')  AS Month_Year " +
		"    FROM " +
		"      (SELECT To_Date(TO_CHAR(Add_Months(To_Date('01-04-' " +
		"        || " +
		"        (SELECT TO_CHAR(SUBSTR('2008-2009',Instr('2008-2009','-')+1)) AS Slip_Year " +
		"        FROM Hrm_Gpf_Last_Slip_Issued " +
		"        ), 'DD-MM-YYYY'),Rownum-1),'dd-Mon-yyyy'),'dd-MON-yyyy') AS Dat " +
		"      FROM All_Objects " +
		"      ) " +
		"    WHERE Dat<= ('31-MAR-2010') " +
		"    )Aa " +
		"  LEFT OUTER JOIN " +
		"    (SELECT " +
		"      CASE " +
		"        WHEN Sub_Amount>0 " +
		"        THEN Sub_Amount " +
		"      END AS Sub_Amount, " +
		"      CASE " +
		"        WHEN arr_amount>0 " +
		"        THEN arr_amount " +
		"      END       AS arr_amount, " +
		"      Rel_Year  AS rel_year, " +
		"      Rel_Month AS Rel_Month, " +
		"      CASE " +
		"        WHEN Ref_Amount>0 " +
		"        THEN Ref_Amount " +
		"      END AS Ref_Amount, " +
		"      CASE " +
		"        WHEN REF_TOT_INST>0 " +
		"        THEN REF_INST_NO " +
		"          ||'/' " +
		"          ||Ref_Tot_Inst " +
		"        ELSE ' ' " +
		"      END AS Ref_Inst, " +
		"      CASE " +
		"        WHEN ARR_TOT_INST>0 " +
		"        THEN ARR_INST_NO " +
		"          ||'/' " +
		"          ||ARR_TOT_INST " +
		"        ELSE ' ' " +
		"      END AS arr_inst, " +
		"      TO_CHAR(to_date(ac_month,'mm'),'mm') " +
		"      ||'/' " +
		"      ||Ac_year AS Ac_Month_Year, " +
		"      gpf_no " +
		"    FROM Hrm_Gpf_Subscriptionnew_temp " +
		"    WHERE Gpf_No       =$P{gpf_no} " +
		"    AND PROCESS_FLOW_ID='FR' " +
		"    AND ((Ac_year      = 2009 " +
		"    AND ac_month      >=4) " +
		"    OR (ac_year        =2010 " +
		"    AND ac_month       <4)) " +
		"    AND Ac_Year BETWEEN " +
		"      (SELECT to_number (SUBSTR('2008-2009',Instr('2008-2009','-')+1)) AS Slip_Year " +
		"      FROM Hrm_Gpf_Last_Slip_Issued " +
		"      ) " +
		"    AND (SELECT (TO_CHAR(now(), 'YYYY'))::numeric AS Current_Year) " +
		"    ORDER BY Rel_Year, " +
		"      Rel_Month " +
		"    )bb " +
		"  ON bb.Ac_Month_Year=aa.Month_Year " +
		"  LEFT OUTER JOIN " +
		"    (SELECT Withdrwal_Amount, " +
		"      Rel_Year  AS with_rel_year, " +
		"      Rel_Month AS with_rel_month, " +
		"      gpf_no, " +
		"      TO_CHAR(to_date(w_ac_month,'mm'),'mm') " +
		"      ||'/' " +
		"      ||w_Ac_year AS Ac_Month_Year, " +
		"      with_inst, " +
		"      withdraw_type, " +
		"      miss_cr_amt, " +
		"      miss_db_amt, " +
		"      miss_imp_cr_amt, " +
		"      miss_imp_db_amount, " +
		"      excess_cr_amt, " +
		"      excess_db_amt, " +
		"      excess_imp_cr_amt, " +
		"      excess_imp_db_amount , " +
		"      tot_ms_s_cr_amt, " +
		"      tot_ms_r_cr_amt, " +
		"      tot_ms_a_cr_amt, " +
		"      tot_ex_s_cr_amt, " +
		"      tot_ex_r_cr_amt, " +
		"      tot_ex_a_cr_amt " +
		"    FROM " +
		"      (SELECT Withdrwal_Amount AS Withdrwal_Amount, " +
		"        withd_inst_no " +
		"        ||'/' " +
		"        ||withd_tot_inst AS with_inst, " +
		"        Ac_Month         AS w_ac_month, " +
		"        Ac_Year          AS w_ac_year, " +
		"        rel_year, " +
		"        rel_month, " +
		"        gpf_no, " +
		"        withdraw_type " +
		"      FROM Hrm_Gpf_Withdrawalnew " +
		"      WHERE ((Ac_year = 2009 " +
		"      AND ac_month   >=4) " +
		"      OR (ac_year     =2010 " +
		"      AND ac_month    <4)) " +
		"      AND Gpf_No      =$P{gpf_no} " +
		"      )hj " +
		"    LEFT OUTER JOIN " +
		"      (SELECT ggpf_nos, " +
		"        SUM(miss_imp_cr_amt)miss_imp_cr_amt, " +
		"        SUM(miss_imp_db_amount)miss_imp_db_amount, " +
		"        SUM(miss_cr_amt)miss_cr_amt, " +
		"        SUM(miss_db_amt)miss_db_amt, " +
		"        SUM(ms_s_cr_amt)tot_ms_s_cr_amt, " +
		"        SUM(ms_r_cr_amt)tot_ms_r_cr_amt, " +
		"        SUM(ms_a_cr_amt)AS tot_ms_a_cr_amt " +
		"      FROM " +
		"        (SELECT rel_mm_yyyy, " +
		"          gpf_no AS ggpf_nos, " +
		"          aa.serial_no , " +
		"          ac_mm_yyyy, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='CR' " +
		"            AND CATEGORY    ='Regular') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS miss_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='DB' " +
		"            AND CATEGORY    ='Regular') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS miss_db_amt , " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='CR' " +
		"            AND CATEGORY    ='ImpReg') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS miss_imp_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='DB' " +
		"            AND CATEGORY    ='ImpReg') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS miss_imp_db_amount , " +
		"          missing_interest, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='CR' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='S') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ms_s_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='CR' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='R') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ms_r_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='CR' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='A') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ms_a_cr_amt " +
		"        FROM " +
		"          (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"            JOURNAL_REF_NO, " +
		"            rel_mm_yyyy, " +
		"            coalesce(amount,0) AS amount, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SLIP_PRINT_UNDER, " +
		"            SERIAL_NO, " +
		"            gpf_no, " +
		"            ac_mm_yyyy " +
		"          FROM " +
		"            (SELECT ho_jrnl_mst_id, " +
		"              ( TO_CHAR(to_date(REL_MONTH,'mm'),'mm') " +
		"              ||'/' " +
		"              ||REL_YEAR) AS rel_mm_yyyy, " +
		"              AMOUNT, " +
		"              TRANS_TYPE, " +
		"              CATEGORY, " +
		"              SERIAL_NO, " +
		"              gpf_no, " +
		"              SLIP_PRINT_UNDER " +
		"            FROM HRM_GPF_missing_CR_DB_CON " +
		"            WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"            )a " +
		"          LEFT OUTER JOIN " +
		"            (SELECT ho_jrnl_mst_id, " +
		"              JOURNAL_REF_NO , " +
		"              TO_CHAR(JOURNAL_REF_DATE,'mm/yyyy') AS ac_mm_yyyy " +
		"            FROM HRM_GPF_missing_CR_DB_MST " +
		"            WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"            )b " +
		"          ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"          )aa " +
		"        INNER JOIN " +
		"          (SELECT SUM(INTEREST_VALUE) AS missing_interest, " +
		"            serial_no " +
		"          FROM HRM_GPF_missing_INTEREST " +
		"          WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"          GROUP BY serial_no " +
		"          )bb " +
		"        ON bb.serial_no=aa.serial_no " +
		"        ) " +
		"      GROUP BY ggpf_nos " +
		"      )jk ON jk.ggpf_nos=hj.gpf_no " +
		"    LEFT OUTER JOIN " +
		"      (SELECT ppgpfno, " +
		"        SUM(excess_imp_cr_amt)excess_imp_cr_amt, " +
		"        SUM(excess_imp_db_amount)excess_imp_db_amount, " +
		"        SUM(excess_cr_amt)excess_cr_amt, " +
		"        SUM(excess_db_amt)excess_db_amt, " +
		"        SUM(ex_s_cr_amt)tot_ex_s_cr_amt, " +
		"        SUM(ex_r_cr_amt)tot_ex_r_cr_amt, " +
		"        SUM(ex_a_cr_amt)tot_ex_a_cr_amt " +
		"      FROM " +
		"        (SELECT rel_mm_yyyy, " +
		"          gpf_no AS ppgpfno, " +
		"          aa.serial_no , " +
		"          ac_mm_yyyy, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='CR' " +
		"            AND CATEGORY    ='Regular') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS excess_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='DB' " +
		"            AND CATEGORY    ='Regular') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS excess_db_amt , " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='CR' " +
		"            AND CATEGORY    ='ImpReg') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS excess_imp_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE='DB' " +
		"            AND CATEGORY    ='ImpReg') " +
		"            THEN (coalesce(amount,0)) " +
		"          END AS excess_imp_db_amount , " +
		"          excess_interest, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='DB' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='S') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ex_s_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='DB' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='R') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ex_r_cr_amt, " +
		"          CASE " +
		"            WHEN (TRANS_TYPE    ='DB' " +
		"            AND CATEGORY        ='Regular' " +
		"            AND SLIP_PRINT_UNDER='A') " +
		"            THEN coalesce(amount,0) " +
		"          END AS ex_a_cr_amt " +
		"        FROM " +
		"          (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"            JOURNAL_REF_NO, " +
		"            rel_mm_yyyy, " +
		"            coalesce(amount,0) AS amount, " +
		"            SLIP_PRINT_UNDER, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SERIAL_NO, " +
		"            gpf_no, " +
		"            ac_mm_yyyy " +
		"          FROM " +
		"            (SELECT ho_jrnl_mst_id, " +
		"              ( TO_CHAR(to_date(REL_MONTH,'mm'),'mm') " +
		"              ||'/' " +
		"              ||REL_YEAR) AS rel_mm_yyyy, " +
		"              AMOUNT, " +
		"              TRANS_TYPE, " +
		"              CATEGORY, " +
		"              SERIAL_NO, " +
		"              gpf_no, " +
		"              SLIP_PRINT_UNDER " +
		"            FROM HRM_GPF_excess_CR_DB_CON " +
		"            WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"            )a " +
		"          LEFT OUTER JOIN " +
		"            (SELECT ho_jrnl_mst_id, " +
		"              JOURNAL_REF_NO , " +
		"              TO_CHAR(JOURNAL_REF_DATE,'mm/yyyy') AS ac_mm_yyyy " +
		"            FROM HRM_GPF_excess_CR_DB_MST " +
		"            WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"            )b " +
		"          ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"          )aa " +
		"        INNER JOIN " +
		"          (SELECT SUM(INTEREST_VALUE) AS excess_interest, " +
		"            serial_no " +
		"          FROM HRM_GPF_excess_INTEREST " +
		"          WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"          GROUP BY serial_no " +
		"          )bb " +
		"        ON bb.serial_no=aa.serial_no " +
		"        ) " +
		"      GROUP BY ppgpfno " +
		"      ) klj ON klj.ppgpfno=hj.gpf_no " +
		"    )dd ON (aa.Month_Year =dd.Ac_Month_Year) " +
		"  LEFT OUTER JOIN " +
		"    (SELECT sumIMPOUND_AMOUNT, " +
		"      rel_year  AS imp_rel_year, " +
		"      rel_month AS imp_rel_month, " +
		"      impound_type, " +
		"      type_trans, " +
		"      TO_CHAR(to_date(ac_month,'mm'),'mm') " +
		"      ||'/' " +
		"      ||Ac_year AS Ac_Month_Year, " +
		"      gpf_no " +
		"    FROM " +
		"      (SELECT IMPOUND_AMOUNT AS sumIMPOUND_AMOUNT, " +
		"        Ac_Month, " +
		"        Ac_Year, " +
		"        rel_year, " +
		"        rel_month, " +
		"        gpf_no, " +
		"        impound_type, " +
		"        type_trans " +
		"      FROM HRM_GPF_IMPOUND_DISBNEW " +
		"      WHERE ((Ac_year = 2009 " +
		"      AND ac_month   >=4) " +
		"      OR (ac_year     =2010 " +
		"      AND ac_month    <4)) " +
		"      AND Gpf_No      =$P{gpf_no} " +
		"      ) " +
		"    )ee " +
		"  ON (aa.Month_Year=ee.Ac_Month_Year) " +
		"  LEFT OUTER JOIN " +
		"    (SELECT gpf_no            AS gpfno1 , " +
		"      OPENING_BALANCE_REGULAR AS open_bal " +
		"    FROM hrm_gpf_regular_ob " +
		"    WHERE FINANCIAL_YEAR='2009-2010' " +
		"    )h " +
		"  ON bb.gpf_no=h.gpfno1 " +
		"  LEFT OUTER JOIN " +
		"    (SELECT GPF_NO AS GPF_NO4, " +
		"      IMPOUND_TYPE_ID, " +
		"      OPENING_BALANCE AS imp_open_bal " +
		"    FROM HRM_GPF_IMPOUND_OB " +
		"    WHERE FINANCIAL_YEAR='2009-2010' " +
		"    AND IMPOUND_TYPE_ID ='ImpReg' " +
		"    )p " +
		"  ON p.GPF_NO4=bb.gpf_no " +
		"  LEFT OUTER JOIN " +
		"    (SELECT GPF_NO AS iGPF_NO, " +
		"      IMPOUND_TYPE_ID, " +
		"      OPENING_BALANCE AS imp_bal_2003 " +
		"    FROM HRM_GPF_IMPOUND_OB " +
		"    WHERE FINANCIAL_YEAR='2009-2010' " +
		"    AND IMPOUND_TYPE_ID ='Imp2003' " +
		"    )p1 " +
		"  ON p1.iGPF_NO=bb.gpf_no " +
		"  LEFT OUTER JOIN " +
		"    (SELECT gpf_no    AS gpf_no5, " +
		"      interest_amount AS interest " +
		"    FROM hrm_gpf_int_credited " +
		"    WHERE FIN_YEAR   ='2009-2010' " +
		"    AND INTEREST_TYPE='Reg' " +
		"    )q " +
		"  ON bb.gpf_no=q.gpf_no5 " +
		"  LEFT OUTER JOIN " +
		"    (SELECT gpf_no AS gpf_no6, " +
		"      trans_type, " +
		"      amount AS miss_amt, " +
		"      INTEREST_CALCULATED_STATUS " +
		"    FROM HRM_GPF_MISSING_CR_DB_CON " +
		"    WHERE ((rel_year = 2009 " +
		"    AND rel_month   >=4) " +
		"    OR (rel_year     =2010 " +
		"    AND rel_month    <4)) " +
		"    )v " +
		"  ON v.gpf_no6=bb.gpf_no " +
		"  LEFT OUTER JOIN " +
		"    (SELECT gpf_no    AS gpf_no5, " +
		"      interest_amount AS imp_interest " +
		"    FROM hrm_gpf_int_credited " +
		"    WHERE FIN_YEAR   ='2009-2010' " +
		"    AND INTEREST_TYPE='Imp' " +
		"    )q1 " +
		"  ON bb.gpf_no=q1.gpf_no5 " +
		"  LEFT OUTER JOIN " +
		"    (SELECT Egpf_No, " +
		"      SUM(excess_interest_CR) AS excess_interest_CR, " +
		"      SUM(excess_interest_DB) AS excess_interest_DB " +
		"    FROM " +
		"      (SELECT gpf_no AS Egpf_no, " +
		"        CASE " +
		"          WHEN TRANS_TYPE='CR' " +
		"          THEN excess_interest " +
		"        END AS excess_interest_CR, " +
		"        CASE " +
		"          WHEN TRANS_TYPE='DB' " +
		"          THEN excess_interest " +
		"        END AS excess_interest_DB " +
		"      FROM " +
		"        (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"          JOURNAL_REF_NO, " +
		"          REL_MONTH, " +
		"          REL_YEAR, " +
		"          AMOUNT, " +
		"          TRANS_TYPE, " +
		"          Category, " +
		"          SERIAL_NO, " +
		"          gpf_no, " +
		"          journal_ref_date " +
		"        FROM " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            REL_MONTH, " +
		"            REL_YEAR, " +
		"            AMOUNT, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SERIAL_NO, " +
		"            gpf_no " +
		"          FROM HRM_GPF_EXCESS_CR_DB_CON " +
		"          WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"          )a " +
		"        LEFT OUTER JOIN " +
		"          (SELECT Ho_Jrnl_Mst_Id, " +
		"            JOURNAL_REF_NO , " +
		"            journal_ref_date " +
		"          FROM HRM_GPF_EXCESS_CR_DB_MST " +
		"          WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"          )B " +
		"        ON a.ho_jrnl_mst_id                       =b.ho_jrnl_mst_id " +
		"        WHERE TO_CHAR(journal_ref_date,'mm/yyyy' )='03/2010' " +
		"        )oo " +
		"      INNER JOIN " +
		"        (SELECT SUM(INTEREST_VALUE) AS excess_interest, " +
		"          serial_no " +
		"        FROM HRM_GPF_EXCESS_INTEREST " +
		"        WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"        AND CATEGORY               IN ('Regular') " +
		"        GROUP BY serial_no " +
		"        )vv " +
		"      ON vv.serial_no=oo.serial_no " +
		"      ) " +
		"    GROUP BY Egpf_no " +
		"    )q3 ON q3.Egpf_no=bb.gpf_no " +
		"  LEFT OUTER JOIN " +
		"    (SELECT SUM(missing_interest_CR) AS missing_interest_CR, " +
		"      SUM(missing_interest_DB)       AS missing_interest_DB, " +
		"      mgpf_no " +
		"    FROM " +
		"      (SELECT gpf_no AS mgpf_no, " +
		"        CASE " +
		"          WHEN trans_type='CR' " +
		"          THEN missing_interest " +
		"        END AS missing_interest_CR, " +
		"        CASE " +
		"          WHEN trans_type='DB' " +
		"          THEN missing_interest " +
		"        END        AS missing_interest_DB, " +
		"        trans_type AS missing_trans_type " +
		"      FROM " +
		"        (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"          JOURNAL_REF_NO, " +
		"          AMOUNT, " +
		"          TRANS_TYPE, " +
		"          CATEGORY, " +
		"          SERIAL_NO, " +
		"          gpf_no " +
		"        FROM " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            AMOUNT, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SERIAL_NO, " +
		"            gpf_no " +
		"          FROM HRM_GPF_missing_CR_DB_CON " +
		"          WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"          )a " +
		"        LEFT OUTER JOIN " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            JOURNAL_REF_NO " +
		"          FROM HRM_GPF_missing_CR_DB_MST " +
		"          WHERE PROCESS_FLOW_STATUS_ID            ='FR' " +
		"          AND TO_CHAR(journal_ref_date,'mm/yyyy' )='03/2010' " +
		"          )b " +
		"        ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"        )oo " +
		"      INNER JOIN " +
		"        (SELECT SUM(INTEREST_VALUE) AS missing_interest, " +
		"          serial_no " +
		"        FROM HRM_GPF_missing_INTEREST " +
		"        WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"        AND CATEGORY               IN ('Regular') " +
		"        GROUP BY serial_no " +
		"        )Vv " +
		"      ON Vv.Serial_No=Oo.Serial_No " +
		"      ) " +
		"    GROUP BY Mgpf_no " +
		"    )Q4 ON Q4.Mgpf_No=Bb.Gpf_No " +
		"  LEFT OUTER JOIN " +
		"    (SELECT SUM(excess_interest_imp_CR)AS excess_interest_imp_CR, " +
		"      SUM(excess_interest_imp_DB)      AS excess_interest_imp_DB, " +
		"      SUM(excess_interest_imp2003_CR)  AS excess_int_imp2003_CR, " +
		"      SUM(excess_interest_imp2003_DB)  AS excess_int_imp2003_DB, " +
		"      Egpf_No1 " +
		"    FROM " +
		"      (SELECT gpf_no AS Egpf_no1, " +
		"        CASE " +
		"          WHEN trans_type='CR' " +
		"          AND oo.CATEGORY='Impound' " +
		"          THEN excess_interest " +
		"        END AS excess_interest_imp_CR, " +
		"        CASE " +
		"          WHEN trans_type='DB' " +
		"          AND oo.CATEGORY='Impound' " +
		"          THEN excess_interest " +
		"        END AS excess_interest_imp_DB, " +
		"        CASE " +
		"          WHEN trans_type='CR' " +
		"          AND oo.CATEGORY='Imp2003' " +
		"          THEN excess_interest " +
		"        END AS excess_interest_imp2003_CR, " +
		"        CASE " +
		"          WHEN trans_type='DB' " +
		"          AND oo.CATEGORY='Imp2003' " +
		"          THEN excess_interest " +
		"        END        AS excess_interest_imp2003_DB, " +
		"        TRANS_TYPE AS excess_TRANS_TYPE1 " +
		"      FROM " +
		"        (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"          JOURNAL_REF_NO, " +
		"          REL_MONTH, " +
		"          REL_YEAR, " +
		"          AMOUNT, " +
		"          TRANS_TYPE, " +
		"          CATEGORY, " +
		"          SERIAL_NO, " +
		"          gpf_no " +
		"        FROM " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            REL_MONTH, " +
		"            REL_YEAR, " +
		"            AMOUNT, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SERIAL_NO, " +
		"            gpf_no " +
		"          FROM HRM_GPF_EXCESS_CR_DB_CON " +
		"          WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"          )a " +
		"        LEFT OUTER JOIN " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            JOURNAL_REF_NO " +
		"          FROM HRM_GPF_EXCESS_CR_DB_MST " +
		"          WHERE PROCESS_FLOW_STATUS_ID            ='FR' " +
		"          AND TO_CHAR(journal_ref_date,'mm/yyyy' )='03/2010' " +
		"          )b " +
		"        ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"        )oo " +
		"      INNER JOIN " +
		"        (SELECT SUM(INTEREST_VALUE) AS excess_interest, " +
		"          CATEGORY, " +
		"          serial_no " +
		"        FROM HRM_GPF_EXCESS_INTEREST " +
		"        WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"        AND CATEGORY               IN ('Impound','Imp2003') " +
		"        GROUP BY Serial_No , " +
		"          CATEGORY " +
		"        )vv " +
		"      ON vv.serial_no=oo.serial_no " +
		"      ) " +
		"    GROUP BY Egpf_No1 " +
		"    )Qq ON Qq.Egpf_No1=Bb.Gpf_No " +
		"  LEFT OUTER JOIN " +
		"    (SELECT SUM(missing_interest_imp_CR)AS missing_interest_imp_CR, " +
		"      SUM(missing_interest_imp_DB)      AS missing_interest_imp_DB, " +
		"      SUM(miss_interest_imp2003_CR)     AS miss_interest_imp2003_CR, " +
		"      SUM(miss_interest_imp2003_DB)     AS miss_interest_imp2003_DB, " +
		"      mgpf_no1 " +
		"    FROM " +
		"      (SELECT gpf_no AS mgpf_no1, " +
		"        CASE " +
		"          WHEN (trans_type='CR' " +
		"          AND oo.CATEGORY ='Impound' ) " +
		"          THEN missing_interest_imp " +
		"        END AS missing_interest_imp_CR, " +
		"        CASE " +
		"          WHEN (trans_type='DB' " +
		"          AND oo.CATEGORY ='Impound') " +
		"          THEN missing_interest_imp " +
		"        END AS missing_interest_imp_DB, " +
		"        CASE " +
		"          WHEN (trans_type='CR' " +
		"          AND oo.CATEGORY ='Imp2003') " +
		"          THEN missing_interest_imp " +
		"        END AS miss_interest_imp2003_CR, " +
		"        CASE " +
		"          WHEN (trans_type='DB' " +
		"          AND oo.CATEGORY ='Imp2003') " +
		"          THEN missing_interest_imp " +
		"        END        AS miss_interest_imp2003_DB, " +
		"        TRANS_TYPE AS miss_TRANS_TYPE_imp " +
		"      FROM " +
		"        (SELECT a.ho_jrnl_mst_id AS HO_JRNL_MST_ID, " +
		"          JOURNAL_REF_NO, " +
		"          REL_MONTH, " +
		"          REL_YEAR, " +
		"          AMOUNT, " +
		"          TRANS_TYPE, " +
		"          CATEGORY, " +
		"          SERIAL_NO, " +
		"          gpf_no " +
		"        FROM " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            REL_MONTH, " +
		"            REL_YEAR, " +
		"            AMOUNT, " +
		"            TRANS_TYPE, " +
		"            CATEGORY, " +
		"            SERIAL_NO, " +
		"            gpf_no " +
		"          FROM HRM_GPF_missing_CR_DB_CON " +
		"          WHERE INTEREST_CALCULATED_STATUS='Y' " +
		"          )a " +
		"        LEFT OUTER JOIN " +
		"          (SELECT ho_jrnl_mst_id, " +
		"            JOURNAL_REF_NO " +
		"          FROM HRM_GPF_missing_CR_DB_MST " +
		"          WHERE PROCESS_FLOW_STATUS_ID            ='FR' " +
		"          AND TO_CHAR(journal_ref_date,'mm/yyyy' )='03/2010' " +
		"          )B " +
		"        ON a.ho_jrnl_mst_id=b.ho_jrnl_mst_id " +
		"        )oo " +
		"      INNER JOIN " +
		"        (SELECT SUM(INTEREST_VALUE) AS missing_interest_imp, " +
		"          CATEGORY, " +
		"          serial_no " +
		"        FROM HRM_GPF_missing_INTEREST " +
		"        WHERE PROCESS_FLOW_STATUS_ID='FR' " +
		"        AND CATEGORY               IN ('Impound','Imp2003') " +
		"        GROUP BY Serial_No , " +
		"          CATEGORY " +
		"        )Vv " +
		"      ON Vv.Serial_No=Oo.Serial_No " +
		"      ) " +
		"    GROUP BY mgpf_no1 " +
		"    )Q6 ON Q6.Mgpf_No1=Bb.Gpf_No " +
		"  LEFT OUTER JOIN " +
		"    (SELECT employee_id, " +
		"      gpf_no, " +
		"      (employee_name " +
		"      ||'.' " +
		"      ||employee_initial)                 AS EMP_NAME, " +
		"      TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " +
		"    FROM hrm_mst_employees " +
		"    WHERE gpf_no=$P{gpf_no} " +
		"    )a " +
		"  ON (a.gpf_no=bb.gpf_no) " +
		"  OR (a.gpf_no=dd.gpf_no) " +
		"  LEFT OUTER JOIN " +
		"    (SELECT employee_id AS empid, " +
		"      designation_id , " +
		"      office_id " +
		"    FROM hrm_emp_current_posting " +
		"    )b " +
		"  ON a.employee_id=b.empid " +
		"  LEFT OUTER JOIN " +
		"    ( SELECT office_id AS offid,office_name FROM com_mst_offices " +
		"    )c " +
		"  ON c.offid=b.office_id " +
		"  LEFT OUTER JOIN " +
		"    ( SELECT designation_id AS desig,DESIGNATION FROM hrm_mst_designations " +
		"    )d " +
		"  ON d.desig=b.designation_id " +
		"  LEFT OUTER JOIN " +
		"    (SELECT accounting_unit_id, " +
		"      ACCOUNTING_UNIT_NAME, " +
		"      ACCOUNTING_UNIT_OFFICE_ID " +
		"    FROM FAS_MST_ACCT_UNITS " +
		"    WHERE accounting_unit_id NOT IN (999,5,6) " +
		"    )r " +
		"  ON r.ACCOUNTING_UNIT_OFFICE_ID=b.office_id " +
		"  WHERE (sub_amount            <>0 " +
		"  OR ref_amount                <>0 " +
		"  OR Withdrwal_Amount          <>0) " +
		"  ORDER BY Ac_Year, " +
		"    Ac_Month, " +
		"    Rel_Year, " +
		"    Rel_Month " +
		"  )fin " +
		"LEFT OUTER JOIN " +
		"  (SELECT SUM(SUB_AMOUNT) tot_sub, " +
		"    SUM(ref_amount)tot_ref, " +
		"    SUM(ARR_AMOUNT) tot_arr, " +
		"    gpf_no AS sum_gpf " +
		"  FROM HRM_GPF_SUBSCRIPTIONNEW_TEMP " +
		"  WHERE PROCESS_FLOW_ID='FR' " +
		"  AND ((Ac_year        = 2009 " +
		"  AND ac_month        >=4) " +
		"  OR (ac_year          =2010 " +
		"  AND ac_month         <4)) " +
		"  GROUP BY gpf_no " +
		"  )sum_subscription " +
		"ON fin.gpf_no=sum_subscription.sum_gpf " +
		"LEFT OUTER JOIN " +
		"  (SELECT " +
		"    CASE " +
		"      WHEN (TYPE_TRANS='CR' " +
		"      AND IMPOUND_TYPE='ImpReg') " +
		"      THEN (coalesce(tot_impound,0)) " +
		"    END AS tot_impound_CR, " +
		"    CASE " +
		"      WHEN (TYPE_TRANS='DB' " +
		"      AND IMPOUND_TYPE='ImpReg') " +
		"      THEN (coalesce(tot_impound,0)) " +
		"    END AS tot_impound_db, " +
		"    CASE " +
		"      WHEN (TYPE_TRANS='CR' " +
		"      AND IMPOUND_TYPE='Imp2003') " +
		"      THEN (coalesce(tot_impound,0)) " +
		"    END AS tot_imp2003_CR, " +
		"    CASE " +
		"      WHEN (TYPE_TRANS='DB' " +
		"      AND IMPOUND_TYPE='Imp2003') " +
		"      THEN (coalesce(tot_impound,0)) " +
		"    END AS tot_imp2003_db, " +
		"    sumimpgpf " +
		"  FROM " +
		"    (SELECT SUM(IMPOUND_AMOUNT) AS tot_impound, " +
		"      gpf_no                    AS sumimpgpf, " +
		"      TYPE_TRANS, " +
		"      IMPOUND_TYPE " +
		"    FROM HRM_GPF_IMPOUND_DISBNEW " +
		"    WHERE PROCESS_FLOW_ID='FR' " +
		"    AND ( (Ac_year       = 2009 " +
		"    AND ac_month        >=4) " +
		"    OR (ac_year          =2010 " +
		"    AND ac_month         <4)) " +
		"    GROUP BY gpf_no, " +
		"      IMPOUND_TYPE, " +
		"      TYPE_TRANS " +
		"    ) " +
		"  )imp " +
		"ON imp.sumimpgpf=fin.gpf_no " +
		"LEFT OUTER JOIN " +
		"  (SELECT SUM(Withdrwal_Amount) AS tot_With_Amount, " +
		"    gpf_no                      AS with_gpfno " +
		"  FROM Hrm_Gpf_Withdrawalnew " +
		"  WHERE ((Ac_year = 2009 " +
		"  AND ac_month   >=4) " +
		"  OR (ac_year     =2010 " +
		"  AND ac_month    <4)) " +
		"  GROUP BY gpf_no " +
		"  )withd " +
		"ON withd.with_gpfno=fin.gpf_no";
		String nominee1="",nominee2="",nominee3="";
		 try
         {
			 PreparedStatement ps1=con.prepareStatement("select GPFNO ,trim(NOMENEE1) as NOMENEE1,trim(RELA1) as RELA1,case when NOMENEE1 is null and RELA1 is null then '' \n" + 
          "     else  initcap(NOMENEE1)||' - '|| initcap(RELA1) end as NOMENEE_1, trim(NOMENEE2) as NOMENEE2,trim(RELA2) as RELA2,\n" + 
          "     case when NOMENEE2 is null and RELA2 is null then '' \n" + 
          "     else  initcap(NOMENEE2)||' - '|| initcap(RELA2) end as NOMENEE_2,\n" + 
          "     trim(NOMENEE3) as NOMENEE3,trim(RELA3) as RELA3,\n" + 
          "     case when NOMENEE3 is null and RELA3 is null then '' \n" + 
          "     else initcap(NOMENEE3)||' - '|| initcap(RELA3) end as NOMENEE_3\n" + 
          "     from NOMINEE where gpfno=? and fin_year=?");                              
                         
                         
                        ps1.setString(1,gpf_no);
                        ps1.setString(2, fin_year);
                        rs=ps1.executeQuery(); 
                        while(rs.next()) {
                            nominee1=rs.getString("NOMENEE_1");
                            nominee2=rs.getString("NOMENEE_2");
                            nominee3=rs.getString("NOMENEE_3");
                        }
                        System.out.println("nominee1 "+nominee1+" nominee2 "+nominee3+" nominee3 "+nominee3);
                        if(!nominee2.equals(null)||!nominee2.equals("null"))
                        {
                        if(!nominee3.equals(null)||!nominee3.equals("null"))
                        	 nominee1=nominee1+", "+nominee2+", "+nominee3;
                        }
                             System.out.println("nominee3"+nominee3);
                              
         }
         catch(Exception e) {
             System.out.println("Exception"+ e);
         }
        
        /* if(ppath!=)
         {}*/
        // System.out.print(MyQry);
         String path=request.getRealPath("/WEB-INF/ReportSrc/")+File.separator;
		Map parameters = new HashMap();
		  String title ="GENERAL PROVIDENT FUND STATEMENT OF ACCOUNTS FOR THE YEAR "+fin_year;
	      String opening="OPENING BALANCE AS ON 1-4-"+fin_year.substring(0,4);
	      String closing="CLOSING BALANCE OF 31-3-"+fin_year.substring(5);
	      parameters.put("gpf_no",gpf_no);
	      parameters.put("title",title);
	      parameters.put("opening",opening );
	      parameters.put("closing", closing);
		parameters.put("financial_year",fin_year);
		parameters.put("nominee",nominee1);
		parameters.put("SUBREPORT_DIR",path);
		String s=	request.getRealPath("/Reports/Gpf_slip_new_.jrxml");
		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
		JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
	OutputStream os=response.getOutputStream();
   ByteArrayOutputStream bout=new ByteArrayOutputStream();
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.xls\"");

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
			//byte[] buf=bout.getBytes();
			//os.write(buf);
		}
	/*else if(output.equalsIgnoreCase("html"))
	{
		
		 response.setContentType("text/html");
		 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Negative_Regular_Opening_Balance.html\"");
	// out = response.getWriter();
		 JRHtmlExporter exporter = new JRHtmlExporter();
		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
		 exporter.exportReport();
		  out.flush();
		 out.close();
		}*/
	os.close();
	
	
	}
	else if(form.equalsIgnoreCase("No_Trn_Rep")){
		 output=request.getParameter("optoutputtype");
		 fin_year=request.getParameter("fin_year");
		MyQry="SELECT e.employee_id, " 
		+"  e.employee_name " 
		+"  ||' ' " 
		+"  ||e.EMPLOYEE_INITIAL AS employee_name, " 
		+"  e.gpf_no, " 
		+"  DECODE(e.dob,NULL,'',e.dob) AS dob, " 
		+"  e.designation_id, " 
		+"  e.offid, " 
		+"  e.office_name, " 
		+"  e.employee_status_id, " 
		+"  DECODE(f.designation,NULL,'',f.designation) AS designation, " 
		+"  Employee_Status_Desc " 
		+"FROM " 
		+"  (SELECT c.employee_id, " 
		+"    c.employee_name, " 
		+"    c.employee_initial, " 
		+"    c.gpf_no, " 
		+"    c.dob, " 
		+"    c.designation_id, " 
		+"    d.offid, " 
		+"    d.office_name, " 
		+"    c.employee_status_id " 
		+"  FROM " 
		+"    (SELECT a.employee_id, " 
		+"      a.employee_name, " 
		+"      a.employee_initial, " 
		+"      a.gpf_no, " 
		+"      a.dob, " 
		+"      b.designation_id, " 
		+"      b.office_id , " 
		+"      b.employee_status_id " 
		+"    FROM " 
		+"      (SELECT employee_id, " 
		+"        employee_name, " 
		+"        employee_initial, " 
		+"        gpf_no, " 
		+"        TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " 
		+"      FROM hrm_mst_employees " 
		+"      WHERE employee_id <=12646 " 
		+"      AND gpf_no NOT    IN " 
		+"        (SELECT gpf_no AS sgpfno " 
		+"        FROM HRM_GPF_SUBSCRIPTIONNEW_TEMP " 
		+"        WHERE (SUB_AMOUNT>0 " 
		+"        OR ARR_AMOUNT    >0 " 
		+"        OR REF_AMOUNT    >0) " 
		+"        AND ((Ac_year    = 2009 " 
		+"        AND ac_month    >=4) " 
		+"        OR (ac_year      =2010) " 
		+"        AND ac_month     <4) " 
		+"        UNION ALL " 
		+"        SELECT gpf_no AS sgpfno " 
		+"        FROM HRM_GPF_WITHDRAWALNEW_TEMP " 
		+"        WHERE (WITHDRWAL_AMOUNT>0) " 
		+"        AND ((Ac_year          = 2009 " 
		+"        AND ac_month          >=4) " 
		+"        OR (ac_year            =2010) " 
		+"        AND ac_month           <4) " 
		+"        ) " 
		+"      )a " 
		+"    INNER JOIN " 
		+"      (SELECT employee_id AS empid, " 
		+"        designation_id , " 
		+"        office_id, " 
		+"        employee_status_id " 
		+"      FROM hrm_emp_current_posting " 
		+"      WHERE employee_status_id NOT IN ('SAN','VRS','DTH','DIS','RES') " 
		+"      )b " 
		+"    ON a.employee_id=b.empid " 
		+"    )c " 
		+"  LEFT OUTER JOIN " 
		+"    (SELECT office_id AS offid,office_name FROM com_mst_offices " 
		+"    )d " 
		+"  ON c.office_id=d.offid " 
		+"  )e " 
		+"LEFT OUTER JOIN " 
		+"  (SELECT designation_id AS desig,DESIGNATION FROM hrm_mst_designations " 
		+"  )f " 
		+"ON f.desig=e.designation_id " 
		+"LEFT OUTER JOIN " 
		+"  (SELECT Employee_Status_Id, " 
		+"    Employee_Status_Desc " 
		+"  FROM Hrm_Mst_Employee_Status " 
		+"  )Ee " 
		+"ON Ee.Employee_Status_Id=e.employee_status_id"
;
		Map parameters = new HashMap();
		String rep="No Transaction Employee List of "+fin_year;
		parameters.put("fin_year",rep);
		String s=	request.getRealPath("/Reports/No_Transaction_report.jrxml");
		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
		JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
	OutputStream os=response.getOutputStream();
   ByteArrayOutputStream bout=new ByteArrayOutputStream();
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"No_Transaction_report.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
/*	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"No_Transaction_report.xls\"");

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
			//byte[] buf=bout.getBytes();
			//os.write(buf);
		}
	else if(output.equalsIgnoreCase("html"))
	{
		
		 response.setContentType("text/html");
		 response.setHeader ("Content-Disposition", "attachment;filename=\"No_Transaction_report.html\"");
	   //  out = response.getWriter();
		 JRHtmlExporter exporter = new JRHtmlExporter();
		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
		 exporter.exportReport();
		  out.flush();
		 out.close();
		}*/
	os.close();
	
	}

	else if(form.equalsIgnoreCase("No_trn_list")){
		 PrintWriter out = response.getWriter();   
		try
		{
			
			 fin_year=request.getParameter("fin_year");
			 System.out.println("fin_year No_trn_list"+fin_year);
		      ps=con.prepareStatement( " SELECT e.employee_id, " 
		    		  +"  e.employee_name " 
		    		  +"  ||' ' " 
		    		  +"  ||e.EMPLOYEE_INITIAL AS employee_name, " 
		    		  +"  e.gpf_no, " 
		    		  +"  DECODE(e.dob,NULL,'',e.dob) AS dob, " 
		    		  +"  e.designation_id, " 
		    		  +"  e.offid, " 
		    		  +"  e.office_name, " 
		    		  +"  e.employee_status_id, " 
		    		  +"  DECODE(f.designation,NULL,'',f.designation) AS designation, " 
		    		  +"  exist, " 
		    		  +"  Employee_Status_Desc " 
		    		  +" FROM " 
		    		  +"  (SELECT c.employee_id, " 
		    		  +"    c.employee_name, " 
		    		  +"    c.employee_initial, " 
		    		  +"    c.gpf_no, " 
		    		  +"    c.dob, " 
		    		  +"    c.designation_id, " 
		    		  +"    d.offid, " 
		    		  +"    d.office_name, " 
		    		  +"    c.employee_status_id " 
		    		  +"  FROM " 
		    		  +"    (SELECT a.employee_id, " 
		    		  +"      a.employee_name, " 
		    		  +"      a.employee_initial, " 
		    		  +"      a.gpf_no, " 
		    		  +"      a.dob, " 
		    		  +"      b.designation_id, " 
		    		  +"      b.office_id , " 
		    		  +"      b.employee_status_id " 
		    		  +"    FROM " 
		    		  +"      (SELECT employee_id, " 
		    		  +"        employee_name, " 
		    		  +"        employee_initial, " 
		    		  +"        gpf_no, " 
		    		  +"        TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " 
		    		  +"      FROM hrm_mst_employees " 
		    		  +"      WHERE employee_id <=12646 and gpf_no NOT IN " 
		    		  +"        (SELECT gpf_no AS sgpfno " 
		    		  +"        FROM HRM_GPF_SUBSCRIPTIONNEW_TEMP " 
		    		  +"        WHERE (SUB_AMOUNT>0 " 
		    		  +"        OR ARR_AMOUNT    >0 " 
		    		  +"        OR REF_AMOUNT    >0) " 
		    		  +"        AND ((Ac_year    = 2009 " 
		    		  +"        AND ac_month    >=4) " 
		    		  +"        OR (ac_year      =2010) " 
		    		  +"        AND ac_month     <4) " 
		    		  +"        UNION ALL " 
		    		  +"        SELECT gpf_no AS sgpfno " 
		    		  +"        FROM HRM_GPF_WITHDRAWALNEW_TEMP " 
		    		  +"        WHERE (WITHDRWAL_AMOUNT>0) " 
		    		  +"        AND ((Ac_year          = 2009 " 
		    		  +"        AND ac_month          >=4) " 
		    		  +"        OR (ac_year            =2010) " 
		    		  +"        AND ac_month           <4) " 
		    		  +"        ) " 
		    		  +"      )a " 
		    		  +"    INNER JOIN " 
		    		  +"      (SELECT employee_id AS empid, " 
		    		  +"        designation_id , " 
		    		  +"        office_id, " 
		    		  +"        employee_status_id " 
		    		  +"      FROM hrm_emp_current_posting " 
		    		  +"      WHERE employee_status_id NOT IN ('SAN','VRS','DTH','DIS','RES') " 
		    		  +"      )b " 
		    		  +"    ON a.employee_id=b.empid " 
		    		  +"    )c " 
		    		  +"  LEFT OUTER JOIN " 
		    		  +"    (SELECT office_id AS offid,office_name FROM com_mst_offices " 
		    		  +"    )d " 
		    		  +"  ON c.office_id=d.offid " 
		    		  +"  )e " 
		    		  +"LEFT OUTER JOIN " 
		    		  +"  (SELECT designation_id AS desig,DESIGNATION FROM hrm_mst_designations " 
		    		  +"  )f " 
		    		  +"ON f.desig=e.designation_id " 
		    		  +"LEFT OUTER JOIN " 
		    		  +"  (SELECT gpf_no AS exl_gpf, " 
		    		  +"    'True'       AS exist  " 
		    		  +"  FROM HRM_GPF_INT_EXCUDE  " 
		    		  +"  WHERE fin_year='2009-2010'  " 
		    		  +"  )ff " 
		    		  +"ON ff.exl_gpf=e.gpf_no " 
		    		  +"LEFT OUTER JOIN " 
		    		  +"  (SELECT Employee_Status_Id, " 
		    		  +"    Employee_Status_Desc " 
		    		  +"  FROM Hrm_Mst_Employee_Status " 
		    		  +"  )Ee " 
		    		  +"ON Ee.Employee_Status_Id=e.employee_status_id"    );
       
          rs=ps.executeQuery();
          xml="<response>";
          int f=0;
          while(rs.next()) {
          		xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
              	xml=xml+"<Opening_Balance_Regular>"+rs.getString("office_name")+" </Opening_Balance_Regular>";
                  xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
                  xml=xml+"<Employee_Status_Desc>"+rs.getString("Employee_Status_Desc")+" </Employee_Status_Desc>";
                  xml=xml+"<designation>"+rs.getString("designation")+" </designation>";
                  xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
                  xml=xml+"<exist>"+rs.getString("exist")+" </exist>";
                  f=1;
          }
if(f==1)
	xml=xml+"<flag>success</flag></response>";
			
		}
		catch(Exception e)
		{
			xml=xml+"<flag>failure</flag></response>";
			System.out.println("Exception"+e);
		}
		System.out.print(xml);
		out.println(xml);
		
	}
	else if(form.equalsIgnoreCase("Neg_OB_list")){
		 PrintWriter out = response.getWriter();   
		try
		{
			 fin_year=request.getParameter("fin_year");
			 System.out.println("fin_year"+fin_year);
		      ps=con.prepareStatement(  "SELECT * " 
+"FROM " 
+"  (SELECT E.Employee_Id, " 
+"    E.Employee_Name " 
+"    ||' ' " 
+"    ||E.Employee_Initial AS Employee_Name, " 
+"    ff.Gpf_No, " 
+"    Employee_Status_Desc, " 
+"    Opening_Balance_Regular, " 
+"    DECODE(E.Dob,NULL,'',E.Dob) AS Dob, " 
+"    Date_Effective_From, " 
+"    E.Offid, " 
+"    E.Office_Name, " 
+"    DECODE(F.Designation,NULL,'',F.Designation) AS Designation " 
+"  FROM " 
+"    (SELECT Gpf_No, " 
+"      Opening_Balance_Regular " 
+"    FROM Hrm_Gpf_Regular_Ob " 
+"    WHERE Financial_Year       =? " 
+"    AND Opening_Balance_Regular<0 " 
+"    )ff " 
+"  INNER JOIN " 
+"    (SELECT C.Employee_Id, " 
+"      C.Employee_Name, " 
+"      C.Employee_Initial, " 
+"      C.Gpf_No, " 
+"      Employee_Status_Id, " 
+"      C.Dob, " 
+"      DATE_EFFECTIVE_FROM, " 
+"      C.Designation_Id, " 
+"      D.Offid, " 
+"      D.Office_Name " 
+"    FROM " 
+"      (SELECT A.Employee_Id, " 
+"        A.Employee_Name, " 
+"        A.Employee_Initial, " 
+"        A.Gpf_No, " 
+"        Employee_Status_Id, " 
+"        A.Dob, " 
+"        Date_Effective_From, " 
+"        B.Designation_Id, " 
+"        B.Office_Id " 
+"      FROM " 
+"        (SELECT employee_id AS empid, " 
+"          designation_id , " 
+"          office_id, " 
+"          EMPLOYEE_STATUS_ID, " 
+"          TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS DATE_EFFECTIVE_FROM " 
+"        FROM hrm_emp_current_posting " 
+"        WHERE employee_status_id IN ('SAN','VRS','DTH','DIS','RES') " 
+"        )b " 
+"      LEFT OUTER JOIN " 
+"        (SELECT Employee_Id, " 
+"          Employee_Name, " 
+"          Employee_Initial, " 
+"          Gpf_No, " 
+"          TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " 
+"        FROM Hrm_Mst_Employees " 
+"        )A " 
+"      ON a.employee_id=b.empid " 
+"      )c " 
+"    LEFT OUTER JOIN " 
+"      (SELECT Office_Id AS Offid,Office_Name FROM Com_Mst_Offices " 
+"      )D " 
+"    ON c.office_id =d.offid " 
+"    )e ON ff.Gpf_No=e.Gpf_No " 
+"  LEFT OUTER JOIN " 
+"    (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " 
+"    )F " 
+"  ON F.Desig=E.Designation_Id " 
+"  LEFT OUTER JOIN " 
+"    (SELECT Employee_Status_Id, " 
+"      Employee_Status_Desc " 
+"    FROM Hrm_Mst_Employee_Status " 
+"    )Ee " 
+"  ON Ee.Employee_Status_Id=E.Employee_Status_Id " 
+"  ORDER BY ff.Gpf_No " 
+"  )ss " 
+"LEFT OUTER JOIN " 
+"  (SELECT gpf_no AS inc_gpf, " 
+"    'True'       AS exist " 
+"  FROM HRM_GPF_INT_INCLUDE " 
+"  WHERE fin_year='2009-2010' " 
+"  )ff " 
+"ON ff.inc_gpf=ss.gpf_no ");
          ps.setString(1,fin_year);
          rs=ps.executeQuery();
          xml="<response>";
          int f=0;
          while(rs.next()) {
          		xml=xml+"<emp_name>"+rs.getString("Employee_Name")+" </emp_name>";
              	xml=xml+"<Opening_Balance_Regular>"+rs.getString("Opening_Balance_Regular")+" </Opening_Balance_Regular>";
                  xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
                  xml=xml+"<Employee_Status_Desc>"+rs.getString("Employee_Status_Desc")+" </Employee_Status_Desc>";
                  xml=xml+"<designation>"+rs.getString("Designation")+" </designation>";
                  xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
                  xml=xml+"<exist>"+rs.getString("exist")+" </exist>";
                  f=1;
          }
if(f==1)
	xml=xml+"<flag>success</flag></response>";
			
		}
		catch(Exception e)
		{
			xml=xml+"<flag>failure</flag></response>";
			System.out.println("Exception"+e);
		}
		System.out.print(xml);
		out.println(xml);
		
	}
	else if(form.equalsIgnoreCase("Add")){
		 PrintWriter out = response.getWriter();   
		   try
		   {
			   int len=0;
				 fin_year=request.getParameter("fin_year");
				 System.out.println("fin_year Add"+fin_year);
				 String empids=null;
				 String empid_arr[];
				 empids=request.getParameter("empids");
				 System.out.print("empids"+empids);
				 empid_arr=empids.split(",");
				
				 len=empid_arr.length;
				 System.out.print("empids_len"+empid_arr.length);
				 ps=con.prepareStatement("delete from HRM_GPF_INT_INCLUDE where fin_year=?");
				 ps.setString(1,fin_year);
				 ps.executeUpdate();
				   int f=0;
		 for(int i=0;i<len;i++)
		 {
			 System.out.print(Integer.parseInt(empid_arr[i])); 
			 ps=con.prepareStatement("INSERT " 
		 +"INTO HRM_GPF_INT_INCLUDE " 
		 +"  ( " 
		 +"    FIN_YEAR, " 
		 +"    GPF_NO, " 
		 +"    UPDATED_DATE, " 
		 +"    UPDATED_BY " 
		 +"  ) " 
		 +"  VALUES " 
		 +"  ( " 
		 +"    ?, " 
		 +"    ?, " 
		 +"    ?, " 
		 +"    ? " 
		 +"  )");
			 ps.setInt(2, Integer.parseInt(empid_arr[i]));
			 ps.setString(1, fin_year);
			 ps.setTimestamp(3, ts);
			 ps.setString(4, updatedby);
			 ps.executeUpdate();
			 
		        f=1; 
		        System.out.print(Integer.parseInt(empid_arr[i]));
		 }
		 xml="<response><command>Add</command>";
		 if(f==1)
			 xml=xml+"<flag>success</flag></response>";
		 else
			 xml=xml+"<flag>failure</flag></response>";
		   }
	
		   catch(Exception e)
			{
				xml=xml+"<flag>failure</flag></response>";
				System.out.println("Exception"+e);
			}
		   System.out.print(xml);
			out.println(xml);
		 }
	else if(form.equalsIgnoreCase("AddNotrn")){
		 PrintWriter out = response.getWriter();   
		   try
		   {
			   int len=0;
				 fin_year=request.getParameter("fin_year");
				 System.out.println("fin_year Add"+fin_year);
				 String empids=null;
				 String empid_arr[];
				 empids=request.getParameter("empids");
				 System.out.print("empids"+empids);
				 empid_arr=empids.split(",");
				
				 len=empid_arr.length;
				 System.out.print("empids_len"+empid_arr.length);
				 ps=con.prepareStatement("delete from HRM_GPF_INT_EXCUDE where fin_year=?");
				 ps.setString(1,fin_year);
				 ps.executeUpdate();
				   int f=0;
		 for(int i=0;i<len;i++)
		 {
			 System.out.print(Integer.parseInt(empid_arr[i])); 
			 ps=con.prepareStatement("INSERT " 
		 +"INTO HRM_GPF_INT_EXCUDE " 
		 +"  ( " 
		 +"    FIN_YEAR, " 
		 +"    GPF_NO, " 
		 +"    UPDATED_DATE, " 
		 +"    UPDATED_BY " 
		 +"  ) " 
		 +"  VALUES " 
		 +"  ( " 
		 +"    ?, " 
		 +"    ?, " 
		 +"    ?, " 
		 +"    ? " 
		 +"  )");
			 ps.setInt(2, Integer.parseInt(empid_arr[i]));
			 ps.setString(1, fin_year);
			 ps.setTimestamp(3, ts);
			 ps.setString(4, updatedby);
			 ps.executeUpdate();
			 
		        f=1; 
		        System.out.print(Integer.parseInt(empid_arr[i]));
		 }
		 xml="<response><command>AddNotrn</command>";
		 if(f==1)
			 xml=xml+"<flag>success</flag></response>";
		 else
			 xml=xml+"<flag>failure</flag></response>";
		   }
	
		   catch(Exception e)
			{
				xml=xml+"<flag>failure</flag></response>";
				System.out.println("Exception"+e);
			}
		   System.out.print(xml);
			out.println(xml);
		 }
	
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}

}
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
			}

}
