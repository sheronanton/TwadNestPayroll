package Servlets.HR.HR1.Payroll.Servlets;
import java.io.*;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ResourceBundle;
import java.sql.*;
import java.text.SimpleDateFormat;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.syntax.jedit.InputHandler.document_end;
import org.syntax.jedit.InputHandler.prev_char;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;
import Servlets.Security.classes.UserProfile;


import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

/**
 * Servlet implementation class Hrm_mst_deput_employees
 */
@SuppressWarnings("deprecation")
public class hrm_emp_7th_pay_revision extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	
	private Connection connection=null;
    private PreparedStatement statement=null,pstmt=null,pstmt1=null,pstmt2=null,pstmt3=null,pstmt4=null,pstmt5=null,pstmt6=null;
    private ResultSet rset=null,rset1=null,rset2=null;
    PreparedStatement pstmt7=null,pstmt8=null,pstmt9=null,pstmt10=null;
    String grad_pay="";
 
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/xml");
		
		HttpSession session=request.getSession(false);
		int pid=0;
	      try{
	        	 LoadDriver driver = new LoadDriver();
	     		 connection=driver.getConnection();    

	           }
	          catch(Exception e)
	          {
	             System.out.println("Exception in openeing connection:"+e);
	          }
  	 
       try{            
           if(session==null){
               System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
               response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
              return;
           }
           System.out.println(session);
               
         }catch(Exception e){
          System.out.println("Redirect Error :"+e);
       }
 
      PrintWriter out = response.getWriter();
      response.setHeader("Cache-Control","no-cache");  
      UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
	      
 	    //System.out.println("user id::"+empProfile.getEmployeeId());
 	int empid=empProfile.getEmployeeId(); 
 	String update_user=(String)session.getAttribute("UserId");
      //System.out.println("java"+update_user);
		
	String	xml="";
		String serv=request.getParameter("service");
		 String Par=request.getParameter("key");
		 
	 String[] payele;
	 String[] payeleval;
	 //String payele2="",payele3="",payele4="",payeleval1="",payeleval2="",payeleval3="",payeleval4="";
	 String offid="",Pay_fix_ref="",pay_fix_ord="",payband="",gpay="",effdate="",pay_fix="",eid="",remark="";
		 int paycomm=0;
		 System.out.println(Par+""+serv);
		 if(serv.equals("grade")){
		 try{
			  statement=connection.prepareStatement("select GRADEPAY_CODE,GRADEPAY from HRM_PAY_GRADEPAY_MST where PAY_BAND_CODE=? ORDER BY GRADEPAY");		         	
		      statement.setString(1,Par);
			  rset=statement.executeQuery();
		
			  out.write("<result>");
			  String res="";
			  String grad_id="";	 
			  while(rset.next()){
					 grad_id=rset.getString("GRADEPAY_CODE");
					 res=rset.getString("GRADEPAY");
					 out.write("<pay> <grade id=\""+grad_id+"\""+"> "+res+"</grade> </pay> ");
			     }
         	 out.write("</result>");
		 }
		 catch(Exception e)
		 {
			 System.out.println(e);
		 }
	}
		 else if(serv.equals("Add")){
			 int j=0;
			  xml="";
			 xml="<response><command>Add</command>";
			 PreparedStatement ps=null;
			 ResultSet rs=null;
			int officeid=Integer.parseInt(request.getParameter("offid")); 
			int emp_id=Integer.parseInt(request.getParameter("eid")); 
			String new_payfix_ref=request.getParameter("new_payfix_ref");
			String new_payfix_date=request.getParameter("new_payfix_date");
			String paycom=request.getParameter("paycom");
			String new_pay_fix_purpose=request.getParameter("new_pay_fix_purpose");
			String new_effdate=request.getParameter("new_effdate");
			int basic_pay=Integer.parseInt(request.getParameter("basic_pay")); 
			int sp_pay=Integer.parseInt(request.getParameter("sp_pay")); 
			String remarks=request.getParameter("remark");
			String levelofPay=request.getParameter("levelofpay");
			int payfix=0;
			String sql="";
			int cntEmp=0;
			
			Calendar c = Calendar.getInstance();
			int year = c.get(Calendar.YEAR);
			int month = c.get(Calendar.MONTH);
			String oldpayband="";
			String oldgradepay="";
			try{
				String s="SELECT PAYBAND_ADDL, " +
						"  GRADE_PAY_CODEADDL " +
						"FROM " +
						"  (SELECT employee_id, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH, " +
						"    DESIGNATION_ID, " +
						"    EMPLOYEE_GRADE, " +
						"    PAY_BAND_ID    AS PAYBAND_ADDL, " +
						"    GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
						"  FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						"  ORDER BY PAY_PROCESS_YEAR DESC, " +
						"    PAY_PROCESS_MONTH DESC " +
						"  ) as emp  " +
						"WHERE PAY_PROCESS_YEAR<="+year+" " +
						"AND PAY_PROCESS_MONTH <="+month+" " +
						"AND employee_id       ="+emp_id+"" +
						" limit 1";
				 ps=connection.prepareStatement(s);
				 rs=ps.executeQuery();
				 if(rs.next()){
					 oldpayband=rs.getString("PAYBAND_ADDL");
					 oldgradepay=rs.getString("GRADE_PAY_CODEADDL");
				 }
			}
			catch(Exception e){
				e.printStackTrace();
			}
			try{
				String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
				PreparedStatement pspay=connection.prepareStatement(sqlpay);
				ResultSet rese=pspay.executeQuery();
				while(rese.next()){
					cntEmp=rese.getInt("cnt");
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			System.out.println("oldpayband-->"+oldpayband);
			System.out.println("oldgradepay-->"+oldgradepay);
			

			if(cntEmp>0){

				sql="select max(PAY_FIXATION_ID) as payfix from  HRM_PAY_EMP_PAYFIX_MST_7TH";
				try{
					 ps=connection.prepareStatement(sql);
					 rs=ps.executeQuery();
					 if(rs.next()){
						 payfix=rs.getInt("payfix");
					 }
					 payfix=payfix+1;
					 System.out.println("---------->"+payfix);
					 /* sql="";
				 ps=null;
				 sql="INSERT " +
				 "INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
				 "  ( " +
				 "    PAY_FIXATION_ID, " +
				 "    EMPLOYEE_ID, " +
				 "    OFFICE_ID, " +
				 "    PAY_BAND_OLD, " +
				 "    PAY_FIX_ORDER_REF_NO, " +
				 "    PAY_FIX_ORDER_REF_DATE, " +
				 "    EFFECTIVE_FROM, " +
				 "    UPDATED_BY_USER_ID, " +
				 "    UPDATED_DATE, " +
				 "    PROCESS_FLOW_ID, " +
				 "    REMARKS, " +
				 "    LEVEL_OF_PAY, " +
				 "    BASIC_PAY, " +
				 "    GRADE_PAY_ID, " +
				 "    PAY_BAND_ID, " +
				 "    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
				 "  ) " +
				 "  VALUES " +
				 "  ( " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    ?, " +
				 "    clock_timestamp(), " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?,? " +
				 "  )" ;
				 ps=connection.prepareStatement(sql);
				 ps.setInt(1,payfix);
				 ps.setInt(2,emp_id);
				 ps.setInt(3,officeid);
				 ps.setString(4, oldpayband);			 
				 ps.setString(5, new_payfix_ref);
				 ps.setString(6, new_payfix_date);
				 ps.setString(7, new_effdate);
				 ps.setString(8, update_user);
				 ps.setString(9, "CR");
				 ps.setString(10, remarks);
				 ps.setString(11, levelofPay);
				 ps.setInt(12, basic_pay);
				 ps.setString(13, oldgradepay);
				 ps.setString(14, oldpayband);
				 ps.setInt(15, Integer.parseInt(paycom));
				 ps.setString(16, new_pay_fix_purpose);
				 
				 ps.executeUpdate();
				 */
				 
				 
				 
				 
				 
				 String sqlinsert=	"INSERT " +
						 "INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
						 "  ( " +
						 "    PAY_FIXATION_ID, " +
						 "    EMPLOYEE_ID, " +
						 "    OFFICE_ID, " +
						 "    PAY_BAND_OLD, " +
						 "    PAY_FIX_ORDER_REF_NO, " +
						 "    PAY_FIX_ORDER_REF_DATE, " +
						 "    EFFECTIVE_FROM, " +
						 "    UPDATED_BY_USER_ID, " +
						 "    UPDATED_DATE, " +
						 "    PROCESS_FLOW_ID, " +
						 "    REMARKS, " +
						 "    LEVEL_OF_PAY, " +
						 "    BASIC_PAY, " +
						 "    GRADE_PAY_ID, " +
						 "    PAY_BAND_ID, " +
						 "    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
						 "  ) " +
						 "  VALUES " +
						 "  ( " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    to_date(? ,'dd/mm/yyyy') , " +
						 "    to_date(? ,'dd/mm/yyyy') , " +
						 "    ?, " +
						 "    clock_timestamp(), " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?,? " +
						 "  )" ;
				
				    PreparedStatement pqs=connection.prepareStatement(sqlinsert);
				    pqs.setInt(1, payfix);
				    pqs.setInt(2, emp_id);
				    pqs.setInt(3,officeid );
				    pqs.setString(4, oldpayband);
				    pqs.setString(5, new_payfix_ref);
				    pqs.setString(6, new_payfix_date);
				    pqs.setString(7, new_effdate);
				    pqs.setString(8, update_user);
				    pqs.setString(9, "CR");
				    pqs.setString(10, remarks);
				    pqs.setString(11, levelofPay);
				    pqs.setInt(12, basic_pay);	
				    pqs.setString(13,oldgradepay);
				    pqs.setString(14, oldpayband);
				    pqs.setInt(15, Integer.parseInt(paycom));
				    pqs.setString(16, new_pay_fix_purpose);
				    pqs.executeUpdate();	
				    
				 
				 
				 
				 
				 String payid="";
				 int payvalue=0;
				
				 for(int i=0;i<2;i++){
					 
					 System.out.println("-------->"+i);
					 
					 sql="";
					 ps=null;
					 if(i==0)
					 {	 payid="E01";
						 payvalue=basic_pay;					 
					 }
					 if(i==1)
					 {	 payid="E02";
						 payvalue=sp_pay;					 
					 }
					/* if(i==2)
					 {	 payid="E03";
						 payvalue=per_pay;					 
					 }
					 if(i==3)
					 {	 payid="E04";
						 payvalue=per_pay_5;					 
					 }*/
					 
					 if(payvalue !=0)
					 {
					 sql="INSERT " +
					 "INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
					 "  ( " +
					 "    PAY_FIXATION_ID, " +
					 "    EMPLOYEE_ID, " +
					 "    PAY_ELEMENT_ID, " +
					 "    PAY_ELEMENT_VALUE, " +
					 "    OFFICE_ID, " +
					 "    UPDATED_BY_USER_ID, " +
					 "    UPDATED_DATE, " +
					 "    PROCESS_FLOW_ID, " +
					 "    REMARKS " +
					 "  ) " +
					 "  VALUES " +
					 "  ( " +
					 "    ?, " +
					 "    ?, " +
					 "    ?, " +
					 "    ?, " +
					 "    ?, " +
					 "    ?, " +
					 "    clock_timestamp(), " +
					 "    ?, " +
					 "    ? " +
					 "  )" ;
					 ps=connection.prepareStatement(sql);
					 ps.setInt(1, payfix);
					 ps.setInt(2, emp_id);
					 ps.setString(3, payid);
					 ps.setInt(4, payvalue);
					 ps.setInt(5, officeid);
					 ps.setString(6, update_user);
					 ps.setString(7, "CR");
					 ps.setString(8, remarks);
					 //ps.executeQuery();
					 ps.executeUpdate();
					 }
					 
				 }
				 
				 j++;
				 
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
								
			}
			
			if(j>0)
				 xml=xml+"<flag>success</flag>";
			 else
				 xml=xml+"<flag>failure</flag>";
			 xml=xml+"</response>";
			// System.out.println(xml);
			//out.println(xml);
		 }
		 else if(serv.equals("update")){

			 int j=0;
			  xml="";
			 xml="<response><command>update</command>";
			 PreparedStatement ps=null;
			 ResultSet rs=null;
			int officeid=Integer.parseInt(request.getParameter("offid")); 
			int payfixid=Integer.parseInt(request.getParameter("payfixid")); 
			int emp_id=Integer.parseInt(request.getParameter("eid")); 
			String new_payfix_ref=request.getParameter("new_payfix_ref");
			String new_payfix_date=request.getParameter("new_payfix_date");
			String paycom=request.getParameter("paycom");
			String new_pay_fix_purpose=request.getParameter("new_pay_fix_purpose");
			String new_effdate=request.getParameter("new_effdate");
			int basic_pay=Integer.parseInt(request.getParameter("basic_pay")); 
			int sp_pay=Integer.parseInt(request.getParameter("sp_pay")); 
			String remarks=request.getParameter("remark");
			String levelofPay=request.getParameter("levelofpay");
			int payfix=0;
			String sql="";
			int cntEmp=0;
			
			Calendar c = Calendar.getInstance();
			int year = c.get(Calendar.YEAR);
			int month = c.get(Calendar.MONTH);
			String oldpayband="";
			String oldgradepay="";
			try{
				String s="SELECT PAYBAND_ADDL, " +
						"  GRADE_PAY_CODEADDL " +
						"FROM " +
						"  (SELECT employee_id, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH, " +
						"    DESIGNATION_ID, " +
						"    EMPLOYEE_GRADE, " +
						"    PAY_BAND_ID    AS PAYBAND_ADDL, " +
						"    GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
						"  FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						"  ORDER BY PAY_PROCESS_YEAR DESC, " +
						"    PAY_PROCESS_MONTH DESC " +
						"  ) AS PAY_BAND " +
						"WHERE PAY_PROCESS_YEAR<="+year+" " +
						"AND PAY_PROCESS_MONTH <="+month+" " +
						"AND employee_id       ="+emp_id+"" +
						" limit 1";
				 ps=connection.prepareStatement(s);
				 rs=ps.executeQuery();
				 if(rs.next()){
					 oldpayband=rs.getString("PAYBAND_ADDL");
					 oldgradepay=rs.getString("GRADE_PAY_CODEADDL");
				 }
			}
			catch(Exception e){
				e.printStackTrace();
			}
			try{
				String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
				PreparedStatement pspay=connection.prepareStatement(sqlpay);
				ResultSet rese=pspay.executeQuery();
				while(rese.next()){
					cntEmp=rese.getInt("cnt");
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			System.out.println("oldpayband-->"+oldpayband);
			System.out.println("oldgradepay-->"+oldgradepay);
			

			if(cntEmp>0){

				
				try{
					 
					 /* sql="";
				 ps=null;
				 sql="INSERT " +
				 "INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
				 "  ( " +
				 "    PAY_FIXATION_ID, " +
				 "    EMPLOYEE_ID, " +
				 "    OFFICE_ID, " +
				 "    PAY_BAND_OLD, " +
				 "    PAY_FIX_ORDER_REF_NO, " +
				 "    PAY_FIX_ORDER_REF_DATE, " +
				 "    EFFECTIVE_FROM, " +
				 "    UPDATED_BY_USER_ID, " +
				 "    UPDATED_DATE, " +
				 "    PROCESS_FLOW_ID, " +
				 "    REMARKS, " +
				 "    LEVEL_OF_PAY, " +
				 "    BASIC_PAY, " +
				 "    GRADE_PAY_ID, " +
				 "    PAY_BAND_ID, " +
				 "    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
				 "  ) " +
				 "  VALUES " +
				 "  ( " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    ?, " +
				 "    clock_timestamp(), " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?,? " +
				 "  )" ;
				 ps=connection.prepareStatement(sql);
				 ps.setInt(1,payfix);
				 ps.setInt(2,emp_id);
				 ps.setInt(3,officeid);
				 ps.setString(4, oldpayband);			 
				 ps.setString(5, new_payfix_ref);
				 ps.setString(6, new_payfix_date);
				 ps.setString(7, new_effdate);
				 ps.setString(8, update_user);
				 ps.setString(9, "CR");
				 ps.setString(10, remarks);
				 ps.setString(11, levelofPay);
				 ps.setInt(12, basic_pay);
				 ps.setString(13, oldgradepay);
				 ps.setString(14, oldpayband);
				 ps.setInt(15, Integer.parseInt(paycom));
				 ps.setString(16, new_pay_fix_purpose);
				 
				 ps.executeUpdate();
				 */
				 
				 
				 
				 
				 
				 String sqlinsert=	" UPDATE HRM_PAY_EMP_PAYFIX_MST_7TH " +
						  "  SET  PAY_BAND_OLD              = ?, " +
						 "  PAY_FIX_ORDER_REF_NO   = ?, " +
						 "  PAY_FIX_ORDER_REF_DATE = to_date(?,'dd/mm/yyyy'), " +
						 "  EFFECTIVE_FROM        = to_date(?,'dd/mm/yyyy'), " +
						 "  UPDATED_BY_USER_ID     = ?, " +
						 "  UPDATED_DATE           = clock_timestamp(), " +
						 "  PROCESS_FLOW_ID        = ?, " +
						 "  REMARKS                = ?, " +
						 "  LEVEL_OF_PAY           = ?, " +
						 "  BASIC_PAY              = ?, " +
						 "  GRADE_PAY_ID           = ?, " +
						 "  PAY_BAND_ID               = ?, " +
						 "  APPLICABLE_PAY_COMMSN  = ?, " +
						 "  PAY_FIX_PURPOSE_ID     = ? " +
						 " WHERE PAY_FIXATION_ID    =? and EMPLOYEE_ID= ? and OFFICE_ID=? " ; 

				
				    PreparedStatement pqs=connection.prepareStatement(sqlinsert);
				   
				    pqs.setString(1, oldpayband);
				    pqs.setString(2, new_payfix_ref);
				    pqs.setString(3, new_payfix_date);
				    pqs.setString(4, new_effdate);
				    pqs.setString(5, update_user);
				    pqs.setString(6, "CR");
				    pqs.setString(7, remarks);
				    pqs.setString(8, levelofPay);
				    pqs.setInt(9, basic_pay);	
				    pqs.setString(10,oldgradepay);
				    pqs.setString(11, oldpayband);
				    pqs.setInt(12, Integer.parseInt(paycom));
				    pqs.setString(13, new_pay_fix_purpose);
				    pqs.setInt(14, payfixid);
				    pqs.setInt(15, emp_id);
				    pqs.setInt(16,officeid );
				    pqs.executeUpdate();	
				    
				 
				 
				 
				 
				
				
				
				 /*for(int i=0;i<2;i++){
					 
					 System.out.println("-------->"+i);
					 
					 sql="";
					 ps=null;
					 if(i==0)
					 {	 payid="E01";
						 payvalue=basic_pay;					 
					 }
					 if(i==1)
					 {	 payid="E02";
						 payvalue=sp_pay;					 
					 }*/
					 /*if(i==2)
					 {	 payid="E03";
						 payvalue=per_pay;					 
					 }
					 if(i==3)
					 {	 payid="E04";
						 payvalue=per_pay_5;					 
					 }*/
					 
					 if(basic_pay !=0)
					 {
						String payid="E01";
					  sql="UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
							 "SET PAY_ELEMENT_VALUE =?, " +
							 "  UPDATED_BY_USER_ID  =?, " +
							 "  UPDATED_DATE  =clock_timestamp(), " +
							 "  PROCESS_FLOW_ID     =?, " +
							 "  REMARKS             =? " +
							 " WHERE PAY_FIXATION_ID = ? " +
							 " AND EMPLOYEE_ID       = ? " +
							 " AND PAY_ELEMENT_ID    = '"+payid+"' " +
							 " AND OFFICE_ID         = ? " ;

					 ps=connection.prepareStatement(sql);
					
					 ps.setInt(1, basic_pay);
					 ps.setString(2, update_user);
					 ps.setString(3, "CR");
					 ps.setString(4, remarks);
					 ps.setInt(5, payfixid);
					 ps.setInt(6, emp_id);
					// ps.setString(7, payid);
					 ps.setInt(7, officeid);
					 ps.executeUpdate();
					 }
					 
					 if(sp_pay !=0)
					 {
						 String payid="E02";
					  sql="UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
							 "SET PAY_ELEMENT_VALUE =?, " +
							 "  UPDATED_BY_USER_ID  =?, " +
							 "  UPDATED_DATE  =clock_timestamp(), " +
							 "  PROCESS_FLOW_ID     =?, " +
							 "  REMARKS             =? " +
							 " WHERE PAY_FIXATION_ID = ? " +
							 " AND EMPLOYEE_ID       = ? " +
							 " AND PAY_ELEMENT_ID    = '"+payid+"' " +
							 " AND OFFICE_ID         = ? " ;

					 ps=connection.prepareStatement(sql);
					
					 ps.setInt(1, sp_pay);
					 ps.setString(2, update_user);
					 ps.setString(3, "CR");
					 ps.setString(4, remarks);
					 ps.setInt(5, payfixid);
					 ps.setInt(6, emp_id);
					// ps.setString(7, payid);
					 ps.setInt(7, officeid);
					 ps.executeUpdate();
					 }
					 j++;
				/* }
				 
				 j++;*/
				 
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
								
			}
			
			if(j>0)
				 xml=xml+"<flag>success</flag>";
			 else
				 xml=xml+"<flag>failure</flag>";
			 xml=xml+"</response>";
			// System.out.println(xml);
			//out.println(xml);
		 
		 }
		 else if(serv.equals("validate")){


			 int j=0;
			  xml="";
			 xml="<response><command>validate</command>";
			 PreparedStatement ps=null;
			 ResultSet rs=null;
			int officeid=Integer.parseInt(request.getParameter("offid")); 
			int payfixid=Integer.parseInt(request.getParameter("payfixid")); 
			int emp_id=Integer.parseInt(request.getParameter("eid")); 
			String new_payfix_ref=request.getParameter("new_payfix_ref");
			String new_payfix_date=request.getParameter("new_payfix_date");
			String paycom=request.getParameter("paycom");
			String new_pay_fix_purpose=request.getParameter("new_pay_fix_purpose");
			String new_effdate=request.getParameter("new_effdate");
			int basic_pay=Integer.parseInt(request.getParameter("basic_pay")); 
			int sp_pay=Integer.parseInt(request.getParameter("sp_pay")); 
			String remarks=request.getParameter("remark");
			String levelofPay=request.getParameter("levelofpay");
			int payfix=0;
			String sql="";
			int cntEmp=0;
			
			Calendar c = Calendar.getInstance();
			int year = c.get(Calendar.YEAR);
			int month = c.get(Calendar.MONTH);
			String oldpayband="";
			String oldgradepay="";
			try{
				String s="SELECT PAYBAND_ADDL, " +
						"  GRADE_PAY_CODEADDL " +
						"FROM " +
						"  (SELECT employee_id, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH, " +
						"    DESIGNATION_ID, " +
						"    EMPLOYEE_GRADE, " +
						"    PAY_BAND_ID    AS PAYBAND_ADDL, " +
						"    GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
						"  FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						"  ORDER BY PAY_PROCESS_YEAR DESC, " +
						"    PAY_PROCESS_MONTH DESC " +
						"  ) as pay_band " +
						"WHERE PAY_PROCESS_YEAR<="+year+" " +
						"AND PAY_PROCESS_MONTH <="+month+" " +
						"AND employee_id       ="+emp_id+"" +
//						"AND ROWNUM            <= 1";
						" limit 1";            
				 ps=connection.prepareStatement(s);
				 rs=ps.executeQuery();
				 if(rs.next()){
					 oldpayband=rs.getString("PAYBAND_ADDL");
					 oldgradepay=rs.getString("GRADE_PAY_CODEADDL");
				 }
			}
			catch(Exception e){
				e.printStackTrace();
			}
			try{
				String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
				PreparedStatement pspay=connection.prepareStatement(sqlpay);
				ResultSet rese=pspay.executeQuery();
				while(rese.next()){
					cntEmp=rese.getInt("cnt");
				}
			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			System.out.println("oldpayband-->"+oldpayband);
			System.out.println("oldgradepay-->"+oldgradepay);
			

			if(cntEmp>0){

				
				try{
					 
					 /* sql="";
				 ps=null;
				 sql="INSERT " +
				 "INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
				 "  ( " +
				 "    PAY_FIXATION_ID, " +
				 "    EMPLOYEE_ID, " +
				 "    OFFICE_ID, " +
				 "    PAY_BAND_OLD, " +
				 "    PAY_FIX_ORDER_REF_NO, " +
				 "    PAY_FIX_ORDER_REF_DATE, " +
				 "    EFFECTIVE_FROM, " +
				 "    UPDATED_BY_USER_ID, " +
				 "    UPDATED_DATE, " +
				 "    PROCESS_FLOW_ID, " +
				 "    REMARKS, " +
				 "    LEVEL_OF_PAY, " +
				 "    BASIC_PAY, " +
				 "    GRADE_PAY_ID, " +
				 "    PAY_BAND_ID, " +
				 "    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
				 "  ) " +
				 "  VALUES " +
				 "  ( " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    to_date(? ,'dd/mm/yyyy') , " +
				 "    ?, " +
				 "    clock_timestamp(), " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?,? " +
				 "  )" ;
				 ps=connection.prepareStatement(sql);
				 ps.setInt(1,payfix);
				 ps.setInt(2,emp_id);
				 ps.setInt(3,officeid);
				 ps.setString(4, oldpayband);			 
				 ps.setString(5, new_payfix_ref);
				 ps.setString(6, new_payfix_date);
				 ps.setString(7, new_effdate);
				 ps.setString(8, update_user);
				 ps.setString(9, "CR");
				 ps.setString(10, remarks);
				 ps.setString(11, levelofPay);
				 ps.setInt(12, basic_pay);
				 ps.setString(13, oldgradepay);
				 ps.setString(14, oldpayband);
				 ps.setInt(15, Integer.parseInt(paycom));
				 ps.setString(16, new_pay_fix_purpose);
				 
				 ps.executeUpdate();
				 */
				 
				 
				 
				 
				 
				 String sqlinsert=	" UPDATE HRM_PAY_EMP_PAYFIX_MST_7TH " +
						  "  SET  PAY_BAND_OLD              = ?, " +
						 "  PAY_FIX_ORDER_REF_NO   = ?, " +
						 "  PAY_FIX_ORDER_REF_DATE = to_date(?,'dd/mm/yyyy'), " +
						 "  EFFECTIVE_FROM        = to_date(?,'dd/mm/yyyy'), " +
						 "  UPDATED_BY_USER_ID     = ?, " +
						 "  UPDATED_DATE           = clock_timestamp(), " +
						 "  PROCESS_FLOW_ID        = ?, " +
						 "  REMARKS                = ?, " +
						 "  LEVEL_OF_PAY           = ?, " +
						 "  BASIC_PAY              = ?, " +
						 "  GRADE_PAY_ID           = ?, " +
						 "  PAY_BAND_ID               = ?, " +
						 "  APPLICABLE_PAY_COMMSN  = ?, " +
						 "  PAY_FIX_PURPOSE_ID     = ? " +
						 " WHERE PAY_FIXATION_ID    =? and EMPLOYEE_ID= ? and OFFICE_ID=? " ; 

				
				    PreparedStatement pqs=connection.prepareStatement(sqlinsert);
				   
				    pqs.setString(1, oldpayband);
				    pqs.setString(2, new_payfix_ref);
				    pqs.setString(3, new_payfix_date);
				    pqs.setString(4, new_effdate);
				    pqs.setString(5, update_user);
				    pqs.setString(6, "FR");
				    pqs.setString(7, remarks);
				    pqs.setString(8, levelofPay);
				    pqs.setInt(9, basic_pay);	
				    pqs.setString(10,oldgradepay);
				    pqs.setString(11, oldpayband);
				    pqs.setInt(12, Integer.parseInt(paycom));
				    pqs.setString(13, new_pay_fix_purpose);
				    pqs.setInt(14, payfixid);
				    pqs.setInt(15, emp_id);
				    pqs.setInt(16,officeid );
				    pqs.executeUpdate();	
				    
				 
				 
				 
				 
				
				
				
				 /*for(int i=0;i<2;i++){
					 
					 System.out.println("-------->"+i);
					 
					 sql="";
					 ps=null;
					 if(i==0)
					 {	 payid="E01";
						 payvalue=basic_pay;					 
					 }
					 if(i==1)
					 {	 payid="E02";
						 payvalue=sp_pay;					 
					 }*/
					 /*if(i==2)
					 {	 payid="E03";
						 payvalue=per_pay;					 
					 }
					 if(i==3)
					 {	 payid="E04";
						 payvalue=per_pay_5;					 
					 }*/
					 
					 if(basic_pay !=0)
					 {
						String payid="E01";
					  sql="UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
							 "SET PAY_ELEMENT_VALUE =?, " +
							 "  UPDATED_BY_USER_ID  =?, " +
							 "  UPDATED_DATE  =clock_timestamp(), " +
							 "  PROCESS_FLOW_ID     =?, " +
							 "  REMARKS             =? " +
							 " WHERE PAY_FIXATION_ID = ? " +
							 " AND EMPLOYEE_ID       = ? " +
							 " AND PAY_ELEMENT_ID    = '"+payid+"' " +
							 " AND OFFICE_ID         = ? " ;

					 ps=connection.prepareStatement(sql);
					
					 ps.setInt(1, basic_pay);
					 ps.setString(2, update_user);
					 ps.setString(3, "FR");
					 ps.setString(4, remarks);
					 ps.setInt(5, payfixid);
					 ps.setInt(6, emp_id);
					// ps.setString(7, payid);
					 ps.setInt(7, officeid);
					 ps.executeUpdate();
					 }
					 
					 if(sp_pay !=0)
					 {
						 String payid="E02";
					  sql="UPDATE HRM_PAY_EMP_PAYFIX_TRN_7TH " +
							 "SET PAY_ELEMENT_VALUE =?, " +
							 "  UPDATED_BY_USER_ID  =?, " +
							 "  UPDATED_DATE  =clock_timestamp(), " +
							 "  PROCESS_FLOW_ID     =?, " +
							 "  REMARKS             =? " +
							 " WHERE PAY_FIXATION_ID = ? " +
							 " AND EMPLOYEE_ID       = ? " +
							 " AND PAY_ELEMENT_ID    = '"+payid+"' " +
							 " AND OFFICE_ID         = ? " ;

					 ps=connection.prepareStatement(sql);
					
					 ps.setInt(1, sp_pay);
					 ps.setString(2, update_user);
					 ps.setString(3, "FR");
					 ps.setString(4, remarks);
					 ps.setInt(5, payfixid);
					 ps.setInt(6, emp_id);
					// ps.setString(7, payid);
					 ps.setInt(7, officeid);
					 ps.executeUpdate();
					 }
					 j++;
				/* }
				 
				 j++;*/
				 
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
								
			}
			
			if(j>0)
				 xml=xml+"<flag>success</flag>";
			 else
				 xml=xml+"<flag>failure</flag>";
			 xml=xml+"</response>";
			// System.out.println(xml);
			//out.println(xml);
		 
		 
		 }
		 else if(serv.equalsIgnoreCase("getlevelamt")){
			 xml = "<response><command>getlevelamt</command>";
			 String cmdValue=null;
				int revisedPay=0;
				revisedPay=Integer.parseInt(request.getParameter("amt"));
				int firstDigit = Integer.parseInt(Integer.toString(revisedPay).substring(0, 1));

				cmdValue=request.getParameter("levelId");
			 try{
				 String sql="SELECT PAY_LEVEL_ID, " +
							"  LIST_SLNO, " +
							"  PAY_FIXATION_AMT " +
							"FROM " +
							"  (SELECT PAY_LEVEL_ID, " +
							"    LIST_SLNO, " +
							"    PAY_FIXATION_AMT " +
							"  FROM HRM_PAY_MATRIX_DATA_7TH " +
							"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
							"    (SELECT PAY_LEVEL_ID, " +
							"      LIST_SLNO " +
							"    FROM HRM_PAY_MATRIX_DATA_7TH " +
							"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
							"    UNION ALL " +
							"    SELECT PAY_LEVEL_ID, " +
							"      LIST_SLNO+1 " +
							"    FROM HRM_PAY_MATRIX_DATA_7TH " +
							"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
							
							"    UNION ALL " +
							"    SELECT PAY_LEVEL_ID, " +
							"      LIST_SLNO+2 " +
							"    FROM HRM_PAY_MATRIX_DATA_7TH " +
							"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
							"    ) " +
							"  AND PAY_LEVEL_ID='"+cmdValue+"' " +
							"  ORDER BY ABS(PAY_FIXATION_AMT - "+revisedPay+") ASC " +
							"  ) as pay_level " +
							"ORDER BY PAY_FIXATION_AMT ASC" ;
				 System.out.println("sql=========>"+sql);
				 System.out.println("The value cmdValue"+cmdValue);
				 
				   int cnt=0;
				  PreparedStatement   ps=connection.prepareStatement(sql);
				  ResultSet  res=ps.executeQuery();
				    while(res.next()){
				    	cnt++;
				    	xml=xml+"<cnt><payLevelId>"+res.getInt("PAY_LEVEL_ID")+"</payLevelId>";	
				    	xml=xml+"<payListNo>"+res.getInt("LIST_SLNO")+"</payListNo>";	
				    	xml=xml+"<payFixAmt>"+res.getInt("PAY_FIXATION_AMT")+"</payFixAmt></cnt>";	
				    }
 if(cnt == 0){
				    	
				    	
				    	
				    	/*sql="SELECT PAY_LEVEL_ID, " +
				    			"  LIST_SLNO, " +
				    			"  PAY_FIXATION_AMT " +
				    			"FROM " +
				    			"  (SELECT PAY_LEVEL_ID, " +
				    			"    LIST_SLNO, " +
				    			"    PAY_FIXATION_AMT " +
				    			"  FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
				    			"    (SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID ="+cmdValue+") " +
				    			"    UNION ALL " +
				    			"    SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO+1 " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID ="+cmdValue+")  " +
				    			"    UNION ALL " +
				    			"    SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO+2 " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID= "+cmdValue+")) " +
				    			"    ) " +
				    			"  ) " +
				    			"WHERE ROWNUM <=3 " +
				    			"ORDER BY PAY_FIXATION_AMT ASC" ;*/
				    	sql="SELECT PAY_LEVEL_ID, " +
				    			"  LIST_SLNO, " +
				    			"  PAY_FIXATION_AMT " +
				    			"FROM " +
				    			"  (SELECT PAY_LEVEL_ID, " +
				    			"    LIST_SLNO, " +
				    			"    PAY_FIXATION_AMT " +
				    			"  FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
				    			"    (SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID= "+cmdValue+") " +
				    			"    ) and PAY_FIXATION_AMT like '"+firstDigit+"%' " +
				    			"  ) as pay_level  " +
				    			"ORDER BY PAY_FIXATION_AMT ASC" ;
				    	
				    	// System.out.println("inside----->"+sql);
				    	
				    	ps=connection.prepareStatement(sql);
					    res=ps.executeQuery();
					    while(res.next()){
					    	cnt++;
					    	xml=xml+"<cnt><payLevelId>"+res.getInt("PAY_LEVEL_ID")+"</payLevelId>";	
					    	xml=xml+"<payListNo>"+res.getInt("LIST_SLNO")+"</payListNo>";	
					    	xml=xml+"<payFixAmt>"+res.getInt("PAY_FIXATION_AMT")+"</payFixAmt></cnt>";	
					    }
				    }
				    
				    xml=xml+"<flag>success</flag></response>";

			 }catch(Exception e){
				 
			 }
		 }
		 else if(serv.equalsIgnoreCase("getPayID"))
		 {
			 int employee=Integer.parseInt(request.getParameter("emp_id"));
			 try {
				Statement stmt=connection.createStatement();
				 int cntEmp=0;
				try{
					String sqlpay="select count(*) as cnt from hrm_pay_fixation_7th where employee_id="+employee+"";
					PreparedStatement pspay=connection.prepareStatement(sqlpay);
					ResultSet rese=pspay.executeQuery();
					while(rese.next()){
						cntEmp=rese.getInt("cnt");
					}
				}
				catch(Exception e){
					e.printStackTrace();
				}
				 String sql="";

				if(cntEmp>0){
				
				  sql="SELECT PAY_FIXATION_ID FROM  HRM_PAY_EMP_PAYFIX_MST_7TH WHERE EMPLOYEE_ID="+employee+"  ORDER BY PAY_FIXATION_ID DESC";
				
				}else{
					  sql="SELECT PAY_FIXATION_ID FROM  HRM_PAY_EMP_PAYFIX_MST WHERE EMPLOYEE_ID="+employee+"  ORDER BY PAY_FIXATION_ID DESC";
				}
				out.println("<response>");
				 ResultSet rst=stmt.executeQuery(sql);
				 while(rst.next())
					 out.println("<payfixid>"+rst.getInt("PAY_FIXATION_ID")+"</payfixid>");
				
				out.println("</response>");
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 
		 }
		 else if(serv.equalsIgnoreCase("getPayLevelMst")){
		      int levl=Integer.parseInt(request.getParameter("levl"));
		      System.out.println("levl----->"+levl);
		      int emp_id=Integer.parseInt(request.getParameter("emp_id"));
		  //    int emp_id=11263;
		      System.out.println("emp_id----->"+emp_id);
				xml = "<response><command>getPayLevelMst</command>";
				
				int count=0;
				try{
					String sql1="SELECT COUNT(*) as cnt FROM HRM_PAY_REVERSE_PAFIX_7TH WHERE employee_id="+emp_id+"";
					//String sql1="select count(*) as cnt from HRM_PAY_REVERSE_PAFIX_7TH where employee_id="+emp_id+"";
					System.out.println("sql123----->"+sql1);
					PreparedStatement ps1=connection.prepareStatement(sql1);
					ResultSet res1=ps1.executeQuery();
					while(res1.next()){
						System.out.println("while----->");
						count=res1.getInt("cnt");
						System.out.println("count----->"+count);
						
					}
					System.out.println("count----->"+count);
					if(count>0)
					{
						System.out.println("if loop");
						int levl_from=levl-4;
						int levl_to=levl+6;
						String sql="";
						String paylvlid="";
						try{
							/*sql="SELECT * " +
									"FROM " +
									"  (SELECT PAY_LEVEL_ID, " +
									"    PAY_LEVEL_ID " +
									"    || ' : ' " +
									"    || PAY_LEVEL_MINIMUM " +
									"    || '-' " +
									"    || PAY_LEVEL_MAXIMUM AS LevelOfPay, " +
									"    GRADE_PAY, " +
									"    PAY_BAND_ID, " +
									"    POST_GROUP " +
									"  FROM HRM_PAY_LEVELS_7TH " +
									"  WHERE PAY_LEVEL_ID>="+levl+" " +
									"  ORDER BY PAY_LEVEL_ID " +
									"  ) " ;*/
							sql="SELECT * " 
							+"FROM " 
							+"  (SELECT PAY_LEVEL_ID, " 
							+"    PAY_LEVEL_ID " 
							+"    || ' : ' " 
							+"    || PAY_LEVEL_MINIMUM " 
							+"    || '-' " 
							+"    || PAY_LEVEL_MAXIMUM AS LevelOfPay, " 
							+"    GRADE_PAY, " 
							+"    PAY_BAND_ID, " 
							+"    POST_GROUP " 
							+"  FROM HRM_PAY_LEVELS_7TH " 
							+"  WHERE PAY_LEVEL_ID BETWEEN "+levl_from+" AND "+levl_to+" " 
							+"  ORDER BY PAY_LEVEL_ID " 
							+"  )ab " ;
									
					PreparedStatement		ps=connection.prepareStatement(sql);
					ResultSet		rs=ps.executeQuery();
							while(rs.next()){
								paylvlid=rs.getString("LevelOfPay");
								xml=xml+"<cnt><PAY_LEVEL_ID>"+rs.getInt("PAY_LEVEL_ID")+"</PAY_LEVEL_ID>";
								xml=xml+"<paylvlid>"+paylvlid+"</paylvlid></cnt>";
							}
							xml=xml+"<flag>success</flag>";

						}catch(Exception es){
							System.out.println("es---->"+es);
							xml=xml+"<flag>failure</flag>";
						}
					}
						else{
							
						System.out.println("else loop");
							String sql="";
							String paylvlid="";
							try{
								sql="SELECT * " +
										"FROM " +
										"  (SELECT PAY_LEVEL_ID, " +
										"    PAY_LEVEL_ID " +
										"    || ' : ' " +
										"    || PAY_LEVEL_MINIMUM " +
										"    || '-' " +
										"    || PAY_LEVEL_MAXIMUM AS LevelOfPay, " +
										"    GRADE_PAY, " +
										"    PAY_BAND_ID, " +
										"    POST_GROUP " +
										"  FROM HRM_PAY_LEVELS_7TH " +
										"  WHERE PAY_LEVEL_ID>="+levl+" " +
										"  ORDER BY PAY_LEVEL_ID " +
										"  ) as level_pay" ;
										
						PreparedStatement		ps=connection.prepareStatement(sql);
						ResultSet		rs=ps.executeQuery();
						System.out.println("es---->"+sql);
								while(rs.next()){
									paylvlid=rs.getString("LevelOfPay");
									xml=xml+"<cnt><PAY_LEVEL_ID>"+rs.getInt("PAY_LEVEL_ID")+"</PAY_LEVEL_ID>";
									xml=xml+"<paylvlid>"+paylvlid+"</paylvlid></cnt>";
								}
								xml=xml+"<flag>success</flag>";

							}catch(Exception es){
								System.out.println("es---->"+es);
								xml=xml+"<flag>failure</flag>";
							}
						}
						
					}
				
				catch(Exception e){
					e.printStackTrace();
				}
				
				
				xml=xml+"</response>";
			}
		 else if(serv.equalsIgnoreCase("getinc")){
			 xml="";
				xml = "<response><command>getinc</command>";
				int emp_id=Integer.parseInt(request.getParameter("eid"));
				String maxeffdate="";
				String Previous_basic_pay="";
				int cnt=0;
				try{
					/*String qry="SELECT MAX(pay_fixation_id), " +
							"  TO_CHAR(effective_from,'dd/mm/yyyy') AS effdate " +
							"FROM hrm_pay_emp_payfix_mst_7th " +
							"WHERE employee_id="+emp_id+" " +
							"GROUP BY TO_CHAR(effective_from,'dd/mm/yyyy')" ; */
					
					
					String qry="SELECT effdate " 
							+"FROM " 
							+"  (SELECT MAX(pay_fixation_id), " 
							+"    TO_CHAR(effective_from,'dd/mm/yyyy') AS effdate " 
							+"  FROM hrm_pay_emp_payfix_mst_7th " 
							+"  WHERE employee_id="+emp_id+" "
							+"  GROUP BY TO_CHAR(effective_from,'dd/mm/yyyy') " 
							+"  ) as fixation " 
							+"ORDER BY effdate DESC";
					   PreparedStatement psq=connection.prepareStatement(qry);
					   ResultSet rest=psq.executeQuery();
					   if(rest.next()){
						   maxeffdate=rest.getString("effdate");
						   xml=xml+"<maxeffdate>"+maxeffdate+"</maxeffdate>";
					   }
					   
					   String qry1="SELECT basic_pay " 
							   +"FROM " 
							   +"  (SELECT MAX(pay_fixation_id), " 
							   +"    basic_pay, " 
							   +"    TO_CHAR(effective_from,'dd/mm/yyyy') AS effdate " 
							   +"  FROM hrm_pay_emp_payfix_mst_7th " 
							   +"  WHERE employee_id        ="+emp_id+" " 
							   +"  AND pay_fixation_id NOT IN " 
							   +"    (SELECT MAX(pay_fixation_id) " 
							   +"    FROM hrm_pay_emp_payfix_mst_7th " 
							   +"    WHERE employee_id="+emp_id+" " 
							   +"    ) " 
							   +"  GROUP BY basic_pay, " 
							   +"    TO_CHAR(effective_from,'dd/mm/yyyy') " 
							   +"  ) as fixation " 
							   +"ORDER BY effdate DESC" ;
					   
					   PreparedStatement ps1=connection.prepareStatement(qry1);
					   ResultSet res1=ps1.executeQuery();
					   if(res1.next()){
						   Previous_basic_pay=res1.getString("basic_pay");
						   xml=xml+"<Previous_basic_pay>"+Previous_basic_pay+"</Previous_basic_pay>";
						  
					   }
					   xml=xml+"<flag>success</flag>";
				}
				catch(Exception es){
				   es.printStackTrace();
				   xml=xml+"<flag>failure</flag>";
				}
				xml=xml+"</response>";
		 }
		 else if(serv.equalsIgnoreCase("getpaydetailsemp")){
			    xml="";
				xml = "<response><command>getpaydetailsemp</command>";
				int emp_id=Integer.parseInt(request.getParameter("eid"));
				String prveffdate=request.getParameter("eff_from");
				try
				{
					String sqry="SELECT PAY_FIXATION_ID, " +
							"  EMPLOYEE_ID, " +
							"  LEVEL_OF_PAY, " +
							"  BASIC_PAY " +
							" FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
							" WHERE  employee_id="+emp_id+" " +
							"AND EFFECTIVE_FROM<=to_date('"+prveffdate+"','dd/mm/yyyy')";
					 PreparedStatement psqt=connection.prepareStatement(sqry);
					 ResultSet rstt=psqt.executeQuery();
					 while(rstt.next()){
						    xml=xml+"<cnt><BASIC_PAY>"+rstt.getInt("BASIC_PAY")+"</BASIC_PAY>";					
							xml=xml+"<LEVEL_OF_PAY>"+rstt.getInt("LEVEL_OF_PAY")+"</LEVEL_OF_PAY></cnt>";
							
					 }
					 xml=xml+"<flag>success</flag>";
				}catch(Exception e){
					e.printStackTrace();
					xml=xml+"<flag>failure</flag>";
				}
				xml=xml+"</response>";
		 }
		 else if(serv.equalsIgnoreCase("getemployee_payfix_new")){

				

				int emp_id=Integer.parseInt(request.getParameter("employee"));
				int office=Integer.parseInt(request.getParameter("office"));
				
				int mknt=0;
				
				try{
					String ss="select count(1) as mcnt from hrm_pay_fixation_7th where employee_id="+emp_id+"";
					PreparedStatement psq=connection.prepareStatement(ss);
					ResultSet rst=psq.executeQuery();
					if(rst.next()){
						mknt=rst.getInt("mcnt");
					}
				}catch(Exception es){
					
				}
				
				if(mknt> 0){
				
				String sql1="SELECT A.EMPLOYEE_ID AS EMPID, " +
						"  EMPLOYEE_NAME      AS empname , " +
						"  coalesce(sPayFlag,NULL,'N',sPayFlag)                      AS splpayflag, " +
						"  DESIGNATION,c.DESIGNATION_ID " +
						"FROM " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUBGROUP_ID " +
						"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
						"  WHERE EMPLOYEE_ID           ="+emp_id+" " +
						"  AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
						"  UNION " +
						"  SELECT EMPLOYEE_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUB_GROUP_ID " +
						"  FROM HRM_PAY_DETACHED_EMP_MST " +
						"  WHERE DETACHMENT_ID= " +
						"    (SELECT MAX(DETACHMENT_ID) " +
						"    FROM HRM_PAY_DETACHED_EMP_MST " +
						"    WHERE EMPLOYEE_ID="+emp_id+" " +
						"    ) " +
						"  AND OFFICE_ID="+office+" " +
						"  )A " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    EMPLOYEE_NAME " +
						"    || ' . ' " +
						"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
						"    DESIGNATION " +
						"  FROM VIEW_EMPLOYEE2 " +
						"  )B " +
						" ON B.EMPLOYEE_ID=A.EMPLOYEE_ID" +
						" LEFT OUTER JOIN " +
						" (SELECT EMPLOYEE_ID,DESIGNATION_ID FROM HRM_EMP_CURRENT_POSTING " +
						" )c ON A.EMPLOYEE_ID=C.EMPLOYEE_ID" +
						" LEFT OUTER JOIN " +
						"  (SELECT designation_id, " +
						"    Designation AS dd, " +
						"    'Y'         AS sPayFlag " +
						"  FROM HRM_SPL_PAY_DESIG_VIEW " +
						"  )sp " +
						" ON c.DESIGNATION_ID=sp.DESIGNATION_ID " ;
				System.out.println("sql1--------------->"+sql1);
				
				String sql="SELECT empid ,LIST_SLNO,coalesce(payflag,null,'N',payflag) as payflag, " +
						"  row_number() OVER (ORDER BY mst.fixid) AS slno, " +
						"  empname , " +
						"  designation , " +
						"  fixid , " +
						"  mst.PAY_FIX_PURPOSE_ID , " +
						" coalesce(PAY_FIX_PURPOSE_DESC,null,'Initial Fixation',PAY_FIX_PURPOSE_DESC) as paypurdesc, "+
						"  PROCESS_FLOW_ID, " +
						"  APPLICABLE_PAY_COMMSN , " +
						"  PAYLEVEL , pay_level, " +
						"  LEVEL_IN_PAY_MATRIX, " +
						"  LEVEL_OF_PAY, " +
						"  basicpayvalue,REVISED_BASIC_PAY, " +
						"  basic, " +
						"  BASIC_PAY , " +
						"  coalesce(splpayvalue,NULL,0,splpayvalue) AS splpayvalue, " +
						"  SPL_PAY , " +
						"  TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
						"  PAY_FIX_ORDER_REF_NO , " +
						"  TO_CHAR( PAY_FIX_ORDER_REF_DATE ,'dd/mm/yyyy') AS PAY_FIX_ORDER_REF_DATE " +
						"FROM " +
						"  (SELECT employee_id, " +
						"    pay_fixation_id AS fixid , " +
						"    PAY_FIX_PURPOSE_ID, " +
						"    LEVEL_OF_PAY, " +
						"    APPLICABLE_PAY_COMMSN, " +
						"    PROCESS_FLOW_ID, " +
						"    BASIC_PAY AS basic, " +
						"    EFFECTIVE_FROM , " +
						"    PAY_FIX_ORDER_REF_NO ,  'Y' as payflag," +
						"    PAY_FIX_ORDER_REF_DATE " +
						"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
						"  WHERE employee_id ="+emp_id+" " +
						"  )mst " +
						"JOIN " +
						"  (SELECT PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_VALUE AS basicpayvalue " +
						"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  WHERE PAY_ELEMENT_ID='E01' " +
						"  )pay " +
						"ON mst.fixid        =pay.PAY_FIXATION_ID " +
						"AND mst.EMPLOYEE_ID =pay.EMPLOYEE_ID " +
						"LEFT OUTER JOIN " +
						"  (SELECT PAY_FIXATION_ID, " +
						"    EMPLOYEE_ID, " +
						"    PAY_ELEMENT_VALUE AS splpayvalue " +
						"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
						"  WHERE PAY_ELEMENT_ID='E02' " +
						"  )pay1 " +
						"ON mst.fixid        =pay1.PAY_FIXATION_ID " +
						"AND mst.EMPLOYEE_ID =pay1.EMPLOYEE_ID " +
						"JOIN " +
						"  (SELECT employee_id,LEVEL_IN_PAY_MATRIX,REVISED_BASIC_PAY FROM hrm_pay_fixation_7th " +
						"  )a " +
						"ON mst.employee_id=a.employee_id " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAYLEVEL, " +
						"    PAY_FIX_PURPOSE_ID , " +
						"    BASIC_PAY, " +
						"    SPL_PAY " +
						"  FROM HRM_PAY_EMP_BASICPAY_VIEW_7TH " +
						"  )v " +
						" ON v.employee_id= mst.employee_id " +

                       " LEFT OUTER JOIN " +
						" ( SELECT PAY_LEVEL_ID, " +
						"  PAY_LEVEL_MINIMUM " +
						"  || '-' " +
						"  || PAY_LEVEL_MAXIMUM AS pay_level " +
						" FROM HRM_PAY_LEVELS_7TH " +
						") y ON y.PAY_LEVEL_ID=mst.LEVEL_OF_PAY ::numeric " +
						
						" JOIN " +
						"  (SELECT EMPLOYEE_ID AS empid, " +
						"    EMPLOYEE_NAME " +
						"    || '.' " +
						"    || EMPLOYEE_INITIAL AS empname, " +
						"    DESIGNATION " +
						"  FROM VIEW_EMPLOYEE2 " +
						"  )n " +
						" ON n.empid= mst.employee_id " +
						" LEFT OUTER JOIN " +
						" (SELECT PAY_FIX_PURPOSE_ID, " +
						"  PAY_FIX_PURPOSE_DESC " +
						" FROM HRM_PAY_FIX_TYPES_MST " +
						" ORDER BY PAY_FIX_PURPOSE_DESC " +
						" )k ON k.PAY_FIX_PURPOSE_ID=mst.PAY_FIX_PURPOSE_ID" +
						" LEFT OUTER JOIN " +
						" (SELECT PAY_LEVEL_ID,LIST_SLNO,PAY_FIXATION_AMT FROM HRM_PAY_MATRIX_DATA_7TH " +
						" )l ON l.PAY_LEVEL_ID =mst.LEVEL_OF_PAY::numeric AND l.PAY_FIXATION_AMT=mst.basic" +
						" ORDER BY slno DESC "  ;

				System.out.println("sql--------------->"+sql);
				
				String sql2="SELECT basic_pay " 
						   +"FROM " 
						   +"  (SELECT MAX(pay_fixation_id), " 
						   +"    basic_pay, " 
						   +"    TO_CHAR(effective_from,'dd/mm/yyyy') AS effdate " 
						   +"  FROM hrm_pay_emp_payfix_mst_7th " 
						   +"  WHERE employee_id        ="+emp_id+" " 
						   +"  AND pay_fixation_id NOT IN " 
						   +"    (SELECT MAX(pay_fixation_id) " 
						   +"    FROM hrm_pay_emp_payfix_mst_7th " 
						   +"    WHERE employee_id="+emp_id+" " 
						   +"    ) " 
						   +"  GROUP BY basic_pay, " 
						   +"    TO_CHAR(effective_from,'dd/mm/yyyy') " 
						   +"  ) as basic_pay " 
						   +"ORDER BY effdate DESC" ;
				
				
				
				System.out.println("sql--------------->"+sql2);
				xml="";
				xml = "<response><command>getEmployee</command>";
				int cnt=0;
				try
				{
					PreparedStatement	pss=connection.prepareStatement(sql2);
					ResultSet 	rss=pss.executeQuery();
					if(rss.next()){
						xml=xml+"<Previous_basic_pay>"+rss.getString("basic_pay")+"</Previous_basic_pay>";
					}
					else{
						xml=xml+"<Previous_basic_pay>"+"0"+"</Previous_basic_pay>";
					}
					
				 PreparedStatement	ps=connection.prepareStatement(sql1);
				ResultSet 	rs=ps.executeQuery();
					if(rs.next()){
				
						
						xml=xml+"<employee_id>"+rs.getInt("empid")+"</employee_id>";					
						xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
						xml=xml+"<DESIGNATION_ID>"+rs.getInt("DESIGNATION_ID")+"</DESIGNATION_ID>";
						xml=xml+"<DESIGNATION>"+rs.getString("designation")+"</DESIGNATION>";
						xml=xml+"<splpayflag>"+rs.getString("splpayflag")+"</splpayflag>";
						
						cnt++;
				try{
					ps=null;
					rs=null;
				PreparedStatement	ps1=connection.prepareStatement(sql);
				ResultSet	rst1=ps1.executeQuery();
					while(rst1.next()){xml=xml+"<len><fixid>"+rst1.getInt("fixid")+"</fixid>";
					xml=xml+"<PAY_FIX_PURPOSE_ID>"+rst1.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
					xml=xml+"<payflag>"+rst1.getString("payflag")+"</payflag>";
					xml=xml+"<LIST_SLNO>"+rst1.getInt("LIST_SLNO")+"</LIST_SLNO>";
					xml=xml+"<APPLICABLE_PAY_COMMSN>"+rst1.getString("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>";
					xml=xml+"<LEVEL_OF_PAY>"+rst1.getString("LEVEL_OF_PAY")+"</LEVEL_OF_PAY>";
					xml=xml+"<LEVEL_IN_PAY_MATRIX>"+rst1.getString("LEVEL_IN_PAY_MATRIX")+"</LEVEL_IN_PAY_MATRIX>";
					xml=xml+"<slno>"+rst1.getString("slno")+"</slno>";
					xml=xml+"<EFFECTIVE_FROM>"+rst1.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>";
					xml=xml+"<PAY_FIX_ORDER_REF_NO>"+rst1.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>";
					xml=xml+"<PAY_FIX_ORDER_REF_DATE>"+rst1.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>";
					xml=xml+"<PAYLEVEL>"+rst1.getString("pay_level")+"</PAYLEVEL>";
					xml=xml+"<PROCESS_FLOW_ID>"+rst1.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					xml=xml+"<REVISED_BASIC_PAY>"+rst1.getInt("REVISED_BASIC_PAY")+"</REVISED_BASIC_PAY>";
					xml=xml+"<paypurdesc>"+rst1.getString("paypurdesc")+"</paypurdesc>";
					xml=xml+"<BASIC_PAY>"+rst1.getInt("basicpayvalue")+"</BASIC_PAY>";
					xml=xml+"<SPL_PAY>"+rst1.getInt("splpayvalue")+"</SPL_PAY></len>";
					cnt++;
					}
					if(cnt>0)
						xml=xml+"<flag>success</flag><count>"+cnt+"</count>";
						else
							xml=xml+"<flag>failure</flag>";
						
						xml=xml+"</response>";
						
						System.out.println(xml);
					
				}
				catch(Exception e){
				e.printStackTrace();
				}
					}
					else
					{
						xml=xml+"<flag>failure</flag><data>paybill</data>";
					    xml=xml+"</response>";
					}
				}
				catch(Exception e){
					e.printStackTrace();
				}
				}
				else{
					xml=xml+"<response><command>getEmployee</command><flag>exist</flag>";
					
					xml=xml+"</response>";
				}
				
			
		 }
		 else if(serv.equalsIgnoreCase("getemployee_value")){

			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			System.out.println("sql emp_id--->"+emp_id);
			//String sql1="select EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID="+emp_id+" and ACCOUNTING_FOR_OFFICE_ID="+office;
			xml="";
			xml = "<response><command>getemployee_value</command>";
			try
			{
				
			
			String sql="SELECT row_number() OVER (ORDER BY mst.PAY_FIXATION_ID) AS slno, " +
					"  mst.PAY_FIXATION_ID as PAY_FIXATION_ID, " +
					"  PAYLEVEL, " +
					"  EFFECTIVE_FROM, " +
					"  splpay, basic," +
					"  LEVEL_OF_PAY, " +
					"  PAY_FIX_PURPOSE_ID " +
					" FROM " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_BAND_ID, " +
					"    LEVEL_OF_PAY, " +
					"    TO_CHAR( EFFECTIVE_FROM ,'dd/mm/yyyy') AS EFFECTIVE_FROM, " +
					"    PAY_FIX_PURPOSE_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"  WHERE EMPLOYEE_ID        = "+emp_id+"  " +
					"  AND PAY_FIXATION_ID NOT IN " +
					"    (SELECT MAX(PAY_FIXATION_ID) " +
					"    FROM HRM_PAY_EMP_PAYFIX_MST_7TH " +
					"    WHERE EMPLOYEE_ID = "+emp_id+"  " +
					"    ) " +
					"  ORDER BY PAY_FIXATION_ID DESC " +
					"  )mst " +
					"JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS basic , " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
					"  WHERE EMPLOYEE_ID = "+emp_id+"  " +
					"  AND PAY_ELEMENT_ID='E01' " +
					"  )sub " +
					"ON sub.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
					"AND sub.PAY_ELEMENT_ID='E01' " +
					"AND sub.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT PAY_FIXATION_ID, " +
					"    EMPLOYEE_ID, " +
					"    PAY_ELEMENT_VALUE AS splpay, " +
					"    PAY_ELEMENT_ID " +
					"  FROM HRM_PAY_EMP_PAYFIX_TRN_7TH " +
					"  WHERE EMPLOYEE_ID = "+emp_id+"  " +
					"  AND PAY_ELEMENT_ID='E02' " +
					"  )sub1 " +
					"ON sub1.PAY_FIXATION_ID=mst.PAY_FIXATION_ID " +
					"AND sub1.PAY_ELEMENT_ID='E02' " +
					"AND sub1.EMPLOYEE_ID   =mst.EMPLOYEE_ID " +
					"JOIN " +
					"  (SELECT PAY_LEVEL_ID, " +
					"    TO_CHAR(PAY_LEVEL_MINIMUM,'9,99,999') " +
					"    || ' - ' " +
					"    || ltrim(TO_CHAR(PAY_LEVEL_MAXIMUM,'9,99,999')) AS PAYLEVEL " +
					"  FROM HRM_PAY_LEVELS_7TH " +
					"  ) GG " +
					"ON GG.PAY_LEVEL_ID=mst.LEVEL_OF_PAY::numeric  order by  slno desc " ;

			System.out.println("=========>"+sql);
			

           PreparedStatement   ps1=connection.prepareStatement(sql);
           ResultSet   rs1=ps1.executeQuery();
			
			while (rs1.next())
			{
				
				xml=xml+"<count><PAY_FIXATION_ID>"+rs1.getInt("PAY_FIXATION_ID")+"</PAY_FIXATION_ID>";					
				//xml=xml+"<PAY>"+rs1.getString("LEVEL_OF_PAY")+"</PAY>";
				xml=xml+"<slno>"+rs1.getString("slno")+"</slno>";
				xml=xml+"<PAYLEVEL>"+rs1.getString("PAYLEVEL")+"</PAYLEVEL>";
				xml=xml+"<LEVEL_OF_PAY>"+rs1.getString("LEVEL_OF_PAY")+"</LEVEL_OF_PAY>";
				xml=xml+"<PAY_FIX_PURPOSE_ID>"+rs1.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>";
			
				xml=xml+"<basic>"+rs1.getInt("basic")+"</basic>";
				xml=xml+"<splpay>"+rs1.getInt("splpay")+"</splpay>";
				
				xml=xml+"<EFFECTIVE_FROM>"+rs1.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM></count>";
				
				xml=xml+"<flag>success</flag>";
			}
			}
			catch(Exception e)
			{
				System.out.println("sql error is--->"+e);
				xml=xml+"<flag>failue</flag>";
			}
			xml=xml+"</response>";
			System.out.println(xml);
		 }
		 else if(serv.equalsIgnoreCase("GetPayDetails"))
		 {
			 int employee=Integer.parseInt(request.getParameter("emp_id"));
			 int payid=Integer.parseInt(request.getParameter("payid"));
			 try {
				Statement stmt=connection.createStatement();
				 String sql="SELECT PAY_FIX_ORDER_REF_NO, " 
				 +"  to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE,  " 
				 +"  to_char(EFFECTIVE_FROM ,'dd/mm/yyyy')  as EFFECTIVE_FROM," 
				 +"  PROCESS_FLOW_ID, " 
				 +"  REMARKS, " 
				 +"  PAY_FIX_PURPOSE_ID, " 
				 +"  BASIC_PAY, " 
				 +"  GRADE_PAY_ID, " 
				 +"  PAY_BAND_ID, " 
				 +"  APPLICABLE_PAY_COMMSN " 
				 +"FROM HRM_PAY_EMP_PAYFIX_MST " 
				 +"WHERE EMPLOYEE_ID  = " +employee
				 +"AND PAY_FIXATION_ID="+payid ;
				 out.println("<response>");
				 ResultSet rst=stmt.executeQuery(sql);
				 while(rst.next())
				 {
					 out.println("<PAY_FIX_ORDER_REF_NO>"+rst.getString("PAY_FIX_ORDER_REF_NO")+"</PAY_FIX_ORDER_REF_NO>");
					 out.println("<PAY_FIX_ORDER_REF_DATE>"+rst.getString("PAY_FIX_ORDER_REF_DATE")+"</PAY_FIX_ORDER_REF_DATE>");
					 out.println("<EFFECTIVE_FROM>"+rst.getString("EFFECTIVE_FROM")+"</EFFECTIVE_FROM>");
					 out.println("<PROCESS_FLOW_ID>"+rst.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>");
					 out.println("<REMARKS>"+rst.getString("REMARKS")+"</REMARKS>");
					 out.println("<BASIC_PAY>"+rst.getInt("BASIC_PAY")+"</BASIC_PAY>");
					 out.println("<GRADE_PAY_ID>"+rst.getString("GRADE_PAY_ID")+"</GRADE_PAY_ID>");
					 out.println("<PAY_BAND_ID>"+rst.getString("PAY_BAND_ID")+"</PAY_BAND_ID>");
					 out.println("<APPLICABLE_PAY_COMMSN>"+rst.getInt("APPLICABLE_PAY_COMMSN")+"</APPLICABLE_PAY_COMMSN>");
					 out.println("<PAY_FIX_PURPOSE_ID>"+rst.getString("PAY_FIX_PURPOSE_ID")+"</PAY_FIX_PURPOSE_ID>");
					 
					 
					 
				 }
				 
				 String sql2="SELECT PAY_FIXATION_ID, " 
				 +"  EMPLOYEE_ID, " 
				 +"  PAY_ELEMENT_ID, " 
				 +"  PAY_ELEMENT_VALUE " 
				 +"FROM HRM_PAY_EMP_PAYFIX_TRN " 
				 +"WHERE EMPLOYEE_ID  = "+ employee
				 +"AND PAY_FIXATION_ID="+payid+" ORDER BY PAY_ELEMENT_ID";
				 Statement stm=connection.createStatement();
				 ResultSet rsmt=stm.executeQuery(sql2);
				  int coun=0;
				 while(rsmt.next())
				 {
					 coun++;
					 out.println("<payelement"+coun+">"+rsmt.getInt("PAY_ELEMENT_VALUE")+"</payelement"+coun+">");
				 }
				 
				 
				out.println("</response>");
				
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 }
		 else{	
			 int employee=Integer.parseInt(request.getParameter("emp_id"));
			int  cnt =0;
			 if(serv.equals("check"))
			 {
				 
				 try{
					 
					 try{
							String s="select count(1) as cnt from hrm_pay_fixation_7th  WHERE EMPLOYEE_ID        ="+employee+" ";
						PreparedStatement	ps=connection.prepareStatement(s);
				          ResultSet  rs=ps.executeQuery();			
						    if (rs.next()){
						    	cnt=rs.getInt("cnt");
						    }
						}catch(Exception e){
							e.printStackTrace();
						}
						
						if(cnt>0){
							pstmt2=connection.prepareStatement("select PAY_FIXATION_ID,PAY_FIX_ORDER_REF_NO,to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE,PAY_BAND_ID,GRADE_PAY_ID,to_char(EFFECTIVE_FROM,'dd/mm/yyyy')  as EFFECTIVE_FROM,PAY_FIX_PURPOSE_ID,PROCESS_FLOW_ID,APPLICABLE_PAY_COMMSN from HRM_PAY_EMP_PAYFIX_MST_7TH where EMPLOYEE_ID=?   order by PAY_FIXATION_ID DESC");
						}else{
						pstmt2=connection.prepareStatement("select PAY_FIXATION_ID,PAY_FIX_ORDER_REF_NO,to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE,PAY_BAND_ID,GRADE_PAY_ID,to_char(EFFECTIVE_FROM,'dd/mm/yyyy')  as EFFECTIVE_FROM,PAY_FIX_PURPOSE_ID,PROCESS_FLOW_ID,APPLICABLE_PAY_COMMSN from HRM_PAY_EMP_PAYFIX_MST where EMPLOYEE_ID=?   order by PAY_FIXATION_ID DESC");
						}
				 pstmt2.setInt(1, Integer.parseInt(Par));
				 rset1=pstmt2.executeQuery();
	
				 int pay_id=0,pay_comm=0;
				 String ref_no="";
				 String date_ref="",pay_band="",eff="",pay_prop="",prst="";

				 
				 if(rset1.next()){
					 pay_id=rset1.getInt(1);
					 ref_no=rset1.getString(2);
					 date_ref=rset1.getString(3);
					 pay_band=rset1.getString(4);
					
					 grad_pay=rset1.getString(5);
					 eff=rset1.getString(6);
					 pay_prop=rset1.getString(7);
					 prst=rset1.getString(8);
					 pay_comm=rset1.getInt(9);
					
					 
//					 SimpleDateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
//				     java.util.Date d2= dateFormat2.parse(date_ref.trim());
//				     dateFormat2.applyPattern("dd/MM/yyyy");
//				     String dateString2 = dateFormat2.format(d2);
				     String dateString2=date_ref;
				     System.out.println(dateString2);
				  
				     
//				     SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//				     java.util.Date d1= dateFormat.parse(eff.trim());
//				     dateFormat.applyPattern("dd/MM/yyyy");
//				     String dateString = dateFormat.format(d1);
//				     System.out.println(dateString);
				     String dateString=eff;
				     if(cnt>0){
				     pstmt3=connection.prepareStatement("select PAY_ELEMENT_ID, PAY_ELEMENT_VALUE from HRM_PAY_EMP_PAYFIX_MST_7TH where PAY_FIXATION_ID=?");
				     }else{
				    	 pstmt3=connection.prepareStatement("select PAY_ELEMENT_ID, PAY_ELEMENT_VALUE from HRM_PAY_EMP_PAYFIX_TRN where PAY_FIXATION_ID=?");
				     }
				     pstmt3.setInt(1, pay_id);
				     rset2=pstmt3.executeQuery();
				     
				     out.println("<response><status>success</status>");
				     
				     while(rset2.next())
				     {
			    	      out.println("<trans id=\""+rset2.getString(1)+"\">"+rset2.getString(2)+"</trans>"); 
			    	     // System.out.println("<trans id=\""+rset2.getString(1)+"\">"+rset2.getString(2)+"</trans>"); 
				     }

					 out.println("<payid>"+pay_id+"</payid>");
					 out.println("<ref_no>"+ref_no+"</ref_no>");
					 out.println("<date_ref>"+dateString2+"</date_ref>");
					 out.println("<pay_band>"+pay_band+"</pay_band>");
					 out.println("<grad_pay>"+grad_pay+"</grad_pay>");
					 out.println("<eff>"+dateString+"</eff>");
					 out.println("<pay_prop>"+pay_prop+"</pay_prop>");	
					 out.println("<prst>"+prst+"</prst>");	
					 out.println("<paycomm>"+pay_comm+"</paycomm>");
					 //out.println("<status>fail</status>");
					 out.println("</response>");
					 
				 }
				 else
				 {
					 out.println("<response> <status>fail</status>");
					 out.println("</response>");
				 }
				 
				 
				 }
				 catch(Exception e)
				 {
					 System.out.println("error:"+e);
				 }
				 
				 
			 }
			 
			 else{
		 
				int count=Integer.parseInt(request.getParameter("count"));
				String var="payele",var_val="payeleval";
				payeleval=new String[count];
				payele=new String[count];
				
				String bpay="";
				for(int rd=1;rd<=count;rd++)
				{
					payele[rd-1]=request.getParameter(var+rd);
					payeleval[rd-1]=request.getParameter(var_val+rd);
					if(payele[rd-1].equals("E01"))
					bpay=payeleval[rd-1];				
				}
				
				
				 offid= request.getParameter("offid");
				 eid=request.getParameter("eid");
				 Pay_fix_ref=request.getParameter("Pay_fix_ref");
				 pay_fix_ord=request.getParameter("pay_fix_ord");
				 payband= request.getParameter("payband");
				 gpay=request.getParameter("gpay");
				 effdate=request.getParameter("effdate");
				 pay_fix=request.getParameter("pay_fix");
				 paycomm=Integer.parseInt(request.getParameter("pay_comm"));
				 remark=request.getParameter("remark");
				 
				 
				if(payband.equals("0")){
					payband="";
				}
				if(gpay.equals("0")){
					gpay="";
				}
				 
				 if(serv.equals("update")){
					 try{
						 pid=Integer.parseInt(request.getParameter("pid"));
						 paycomm=Integer.parseInt(request.getParameter("pay_comm"));
						 remark=request.getParameter("remark");
						 
						 pstmt5=connection.prepareStatement("Update HRM_PAY_EMP_PAYFIX_MST set EMPLOYEE_ID=?,OFFICE_ID=?," +
						 		"PAY_BAND_ID=?,GRADE_PAY_ID=?,PAY_FIX_ORDER_REF_NO=?,PAY_FIX_ORDER_REF_DATE=?,EFFECTIVE_FROM=?," +
						 		"UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PAY_FIX_PURPOSE_ID=?,PROCESS_FLOW_ID=?,BASIC_PAY=?,REMARKS=?," +
						 		"APPLICABLE_PAY_COMMSN=? where PAY_FIXATION_ID=?");
					 
					  	 pstmt5.setInt(1,Integer.parseInt(eid));
						 pstmt5.setInt(2,Integer.parseInt(offid));
					
						 pstmt5.setString(3,payband);
						 pstmt5.setString(4,gpay);
						 pstmt5.setString(5,Pay_fix_ref);
						
						 SimpleDateFormat dateFormat21 = new SimpleDateFormat("dd/MM/yyyy");
					     java.util.Date d21= dateFormat21.parse(pay_fix_ord.trim());
					     dateFormat21.applyPattern("yyyy-MM-dd");
					     String dateString21 = dateFormat21.format(d21);
					     java.sql.Date f21=java.sql.Date.valueOf(dateString21);
					     pstmt5.setDate(6, f21);
					     
					     
					     SimpleDateFormat dateFormat11 = new SimpleDateFormat("dd/MM/yyyy");
					     java.util.Date d11= dateFormat11.parse(effdate.trim());
					     dateFormat11.applyPattern("yyyy-MM-dd");
					     String dateString11 = dateFormat11.format(d11);
					     java.sql.Date f11 =java.sql.Date.valueOf(dateString11);
					     
					     pstmt5.setDate(7, f11);
					     pstmt5.setString(8, update_user);
					     pstmt5.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
					     pstmt5.setString(10,pay_fix);
					     pstmt5.setString(11,"MD");
					     pstmt5.setString(12,bpay); 
					     pstmt5.setString(13, remark);
					     pstmt5.setInt(14, paycomm);
					     pstmt5.setInt(15,pid);					
					     pstmt5.executeUpdate();
					     
					     pstmt8=connection.prepareStatement("delete from HRM_PAY_EMP_PAYFIX_TRN where PAY_FIXATION_ID=?");
						 pstmt9=connection.prepareStatement("insert into HRM_PAY_EMP_PAYFIX_TRN(PAY_FIXATION_ID,EMPLOYEE_ID,PAY_ELEMENT_ID,PAY_ELEMENT_VALUE,OFFICE_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,REMARKS) values("+pid+","+Integer.parseInt(eid)+",?,?,"+Integer.parseInt(offid)+",'"+update_user+"',?,?,?)");
					
						 pstmt8.setInt(1, pid);
						 pstmt8.execute();
						
						 
						 pstmt9.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
						 pstmt9.setString(4,"MD");
						 pstmt9.setString(5,null);
						for(int ctr=0;ctr<count;ctr++)
						{
							 if(!payeleval[ctr].equals(""))
							 {
								 pstmt9.setString(1, payele[ctr]);
								 pstmt9.setInt(2, Integer.parseInt(payeleval[ctr]));
								 pstmt9.execute();
							 }
						}
					     out.println("<response>");
					     out.println("<status>Updated successfully</status>");
					     out.println("</response>");
					  
					 }
					 catch(Exception e)
					 {
						 out.println("<response>");
					     out.println("<status>Updation Failed</status>");
					     out.println("</response>");
						 System.out.println(e);
					 }
		
				
				 }
		
				 
				 else{
					 if(serv.equals("validate")){
						 try{
							 //master update
							 pid=Integer.parseInt(request.getParameter("pid"));
							 
							 pstmt5=connection.prepareStatement("Update HRM_PAY_EMP_PAYFIX_MST set EMPLOYEE_ID=?,OFFICE_ID=?,PAY_BAND_ID=?,GRADE_PAY_ID=?,PAY_FIX_ORDER_REF_NO=?,PAY_FIX_ORDER_REF_DATE=?,EFFECTIVE_FROM=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PAY_FIX_PURPOSE_ID=?,PROCESS_FLOW_ID=?,BASIC_PAY=?,REMARKS=?,APPLICABLE_PAY_COMMSN=? where PAY_FIXATION_ID=?");
						 
						  	 pstmt5.setInt(1,Integer.parseInt(eid));
							 pstmt5.setInt(2,Integer.parseInt(offid));
						
							 pstmt5.setString(3,payband);
							 pstmt5.setString(4,gpay);
							 pstmt5.setString(5,Pay_fix_ref);
							
							 SimpleDateFormat dateFormat21 = new SimpleDateFormat("dd/MM/yyyy");
						     java.util.Date d21= dateFormat21.parse(pay_fix_ord.trim());
						     dateFormat21.applyPattern("yyyy-MM-dd");
						     String dateString21 = dateFormat21.format(d21);
						     java.sql.Date f21=java.sql.Date.valueOf(dateString21);
						     pstmt5.setDate(6, f21);
						     
						     
						     SimpleDateFormat dateFormat11 = new SimpleDateFormat("dd/MM/yyyy");
						     java.util.Date d11= dateFormat11.parse(effdate.trim());
						     dateFormat11.applyPattern("yyyy-MM-dd");
						     String dateString11 = dateFormat11.format(d11);
						     java.sql.Date f11 =java.sql.Date.valueOf(dateString11);
						     
						     pstmt5.setDate(7, f11);
						     pstmt5.setString(8, update_user);
						     pstmt5.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
						     pstmt5.setString(10,pay_fix);
						     pstmt5.setString(11,"FR");
						     pstmt5.setString(12,bpay) ;
						     pstmt5.setString(13, remark);
					         pstmt5.setInt(14, paycomm);
					         pstmt5.setInt(15,pid);
						     pstmt5.executeUpdate();
						     
						     pstmt8=connection.prepareStatement("delete from HRM_PAY_EMP_PAYFIX_TRN where PAY_FIXATION_ID=?");
							 pstmt9=connection.prepareStatement("insert into HRM_PAY_EMP_PAYFIX_TRN(PAY_FIXATION_ID,EMPLOYEE_ID,PAY_ELEMENT_ID,PAY_ELEMENT_VALUE,OFFICE_ID,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,REMARKS) values("+pid+","+Integer.parseInt(eid)+",?,?,"+Integer.parseInt(offid)+",'"+update_user+"',?,?,?)");
						
							 pstmt8.setInt(1, pid);
							 pstmt8.execute();
							 pstmt9.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
							 pstmt9.setString(4,"MD");
							 pstmt9.setString(5,null);
							for(int ctr=0;ctr<count;ctr++)
							{
								 if(!payeleval[ctr].equals(""))
								 {
									 pstmt9.setString(1, payele[ctr]);
									 pstmt9.setInt(2, Integer.parseInt(payeleval[ctr]));
									 pstmt9.execute();
								
								 }
							}
						

						     
						     out.println("<response>");
						     out.println("<status>Validate successfully</status>");
						     out.println("</response>");
						  
						 }
						 catch(Exception e){
							 out.println("<response>");
						     out.println("<status>Validation Failed</status>");
						     out.println("</response>");
							 System.out.println(e);
						 }
			
					
					  }
				   }
				 
			 }
		 }
		 out.println(xml);
			System.out.println(xml);
			
		 out.close();
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@SuppressWarnings("deprecation")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	      try{
	        	 LoadDriver driver = new LoadDriver();
	     		 connection=driver.getConnection();    

	           }
	          catch(Exception e)
	          {
	             System.out.println("Exception in openeing connection:"+e);
	          }
	          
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
        
        String txtOffId="",salmonth="",salyear="",acc_office_code="",
        numtoword="",acc_unit_id="",month_name="",emp_id=""; 
        String monthNames[] = {"January","February","March","April","May","June","July","August","September","October","November","December"};
        
        try{
        	File reportFile=null;
            System.out.println(output);
            txtOffId=request.getParameter("offid");
          
      
 		    
 		    
 		    
 		    
 		    
 		    
  
        System.out.println("calling servlet");
        String path1 = getServletContext().getRealPath("/images/")+File.separator;
        reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/emp_payfix_master.jasper"));
        System.out.println("Report File:"+reportFile);                                      
       
        if (!reportFile.exists())
        {
            System.out.println("does not exsist");
            throw new JRRuntimeException("File J not found. The report design must be compiled first.");
        }
        System.out.println(JRLoader.loadObject(reportFile.getPath()));
        JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
        String redir=getServletContext().getRealPath("WEB-INF/ReportSrc/");
        String repdir=redir+"/";
        System.out.println(repdir);
       

        Map map=new HashMap();
        map.put("office_id",Integer.parseInt(txtOffId));
        map.put("SUBREPORT_DIR",repdir);
     
      
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
        
    	if (output.equalsIgnoreCase("HTML"))   
       {
               response.setContentType("text/html");
               response.setHeader ("Content-Disposition", "attachment;filename=\"emp_pay_fix_master.html\"");
               PrintWriter out = response.getWriter();
               JRHtmlExporter exporter = new JRHtmlExporter();
               exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
               exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
               exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
               exporter.exportReport();
               out.flush();
               out.close();
       }
       else if (output.equalsIgnoreCase("PDF"))   
       {           	  
      	  byte buf[] =
                  	JasperExportManager.exportReportToPdf(jasperPrint);                                   
                  response.setContentType("application/pdf");
                  response.setContentLength(buf.length);
                  response.setHeader ("Content-Disposition", "attachment;filename=\"emp_pay_fix_master.pdf\"");
                  OutputStream out = response.getOutputStream();
                  out.write(buf, 0, buf.length);
                  out.close();
       }
       else if (output.equalsIgnoreCase("EXCEL"))   
       {
                
                response.setContentType("application/vnd.ms-excel");
                response.setHeader ("Content-Disposition", "attachment;filename=\"emp_pay_fix_master.xls\"");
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

    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
	}

}
