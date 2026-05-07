package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import org.apache.commons.lang.text.StrTokenizer;
import org.hibernate.hql.classic.PreprocessingParser;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class HRM_loan_bulkSanction
 */
public class HRM_loan_bulkSanction extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HRM_loan_bulkSanction() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection connection=null;
        ResultSet resultSet=null;
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();
        String strCommand = "";
        String sql = ""; 
        String xml="";        
        response.setHeader("Cache-Control","no-cache");
        HttpSession session=request.getSession(false);
        String userid=(String)session.getAttribute("UserId");
        try{            
            if(session==null){
                //System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
               return;
            }
            //System.out.println(session);                
        }catch(Exception e){
           System.out.println("Redirect Error :"+e);
        }
        try{
          strCommand = request.getParameter("command");
          //System.out.println("command "+strCommand);
        }catch(Exception e){
          e.printStackTrace();
        }
        try{            
   			  LoadDriver driver = new LoadDriver();
   			  connection = driver.getConnection();
   		}catch (Exception e){
   			if(strCommand.equalsIgnoreCase("loadleavereqid")){
   				xml="Database Service not Available";
   			}else{
   				xml="<response><status>success</status><value>databaseError</value></response>";
   			}
   			pw.write(xml);
   			pw.flush();
   			pw.close();	
   			System.out.println("databse connection error");
   			return;
		}
   		if(strCommand.equalsIgnoreCase("GetLoan")){
   			int employeeId = Integer.parseInt(request.getParameter("eid"));
   			xml="";
   			int row = 0;   			
   			try {
   				sql="select LOAN_APPL_ID,LOAN_APPL_YEAR,APPLIED_DATE,REASON_CODE,REMARKS from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID=? and LOAN_CODE='FESAD' and PROCESS_FLOW_ID='FR'";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, employeeId);
				resultSet = preparedStatement.executeQuery();
				xml+="<response>";
				while(resultSet.next()){					
					xml+="<LOAN_CODE>"+resultSet.getInt("LOAN_APPL_YEAR")+"/"+resultSet.getInt("LOAN_APPL_ID")+"</LOAN_CODE>";										
					row++;
				}
				if(row == 0){
					xml+="<status>fail</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status</response>";					
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   			
   		}
   		if(strCommand.equalsIgnoreCase("checkLoan")){   			
   			String loanId = request.getParameter("loantype");
   			int change = 0;
   			xml="";
   			SimpleDateFormat sdfInput =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdfOutput = new SimpleDateFormat("dd/MM/yyyy");   			
   			try {			
				sql="select a.LOAN_APPL_ID as LOAN_APPL_ID,a.LOAN_APPL_YEAR as LOAN_APPL_YEAR,b.EMPLOYEE_NAME as EMPLOYEE_NAME,a.EMPLOYEE_ID as EMPLOYEE_ID,a.OFFICE_ID as OFFICE_ID, d.DESIGNATION as DESIGNATION, a.APPLIED_DATE as APPLIED_DATE,a.REASON_CODE as REASON_CODE,a.REMARKS as REMARKS,a.PROCESS_FLOW_ID as PROCESS_FLOW_ID from HRM_LNADV_EMP_LOAN_APPL_TRN a,HRM_MST_EMPLOYEES b,HRM_EMP_CURRENT_POSTING c,HRM_MST_DESIGNATIONS d where a.LOAN_CODE=? and a.PROCESS_FLOW_ID='FR' and a.EMPLOYEE_ID=b.EMPLOYEE_ID and c.DESIGNATION_ID=d.DESIGNATION_ID and a.EMPLOYEE_ID=c.EMPLOYEE_ID";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, loanId);				
				resultSet = preparedStatement.executeQuery();
				xml+="<response>";
				while(resultSet.next()){
					Date date = (Date) sdfInput.parse(resultSet.getString("APPLIED_DATE"));
					xml+="<LOAN_ID>"+resultSet.getInt("LOAN_APPL_YEAR")+"/"+resultSet.getInt("LOAN_APPL_ID")+"</LOAN_ID>"					
					+"<EMPLOYEE_NAME>"+resultSet.getString("EMPLOYEE_NAME")+"</EMPLOYEE_NAME>"
					+"<EMPLOYEE_ID>"+resultSet.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>"
					+"<OFFICE_ID>"+resultSet.getInt("OFFICE_ID")+"</OFFICE_ID>"
					+"<DESIGNATION>"+resultSet.getString("DESIGNATION")+"</DESIGNATION>"
					+"<APPLIED_DATE>"+sdfOutput.format(date)+"</APPLIED_DATE>"
					+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"
					+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
					change++;
				}
				if(change == 0){
					xml+="<status>fail</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>fail</status></response>";
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			pw.write(xml);
   			pw.flush();
   			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("RAdd")){
   			PreparedStatement preparedStatement = null;
   			boolean isSanc = false;
   			int count = 0;
   			int changeTrn = 0;
   			int changeMst = 0;
   			int changeRec = 0;
   			CommonModel common = new CommonModel();
   			String eventName1 = request.getParameter("eventName");
   			java.sql.Date eventDate1 = common.date_convertion(request.getParameter("eventDate"));
   			String loanType = request.getParameter("loanType");
   			String sancproceedno = request.getParameter("sancproceedno");
   			java.sql.Date sancprocessdate = common.date_convertion(request.getParameter("sancprocessdate"));
   			String remarks = "";
   			//String comd = "";   			     			   			   			
   			int amountSanc = Integer.parseInt(request.getParameter("samt"));
   			String saname = request.getParameter("saname");
   			String sadesg = request.getParameter("sadesg");   			
   			String preoffname = request.getParameter("preoffname");
   			String presuf = request.getParameter("presuf");
   			String preoffdesg = request.getParameter("preoffdesg");
   			String prd_Sub = request.getParameter("prd_Sub");
   			String prd_ref1 = request.getParameter("prd_ref1");
   			String prd_ref2 = request.getParameter("prd_ref2");
   			String cpy2 = request.getParameter("cpy2");
   			java.sql.Date evtdt = common.date_convertion(request.getParameter("evtdt"));
   			String prd_ref = request.getParameter("prd_ref");
   			String doffdsg = request.getParameter("doffdsg");
   			int hoa = Integer.parseInt(request.getParameter("hoa"));
   			int doffid = Integer.parseInt(request.getParameter("doffid"));
   			String doffname = request.getParameter("dofnm");
   			int amount1 = Integer.parseInt(request.getParameter("amount1"));
   			int amount2 = Integer.parseInt(request.getParameter("amount2"));
   			int amount3 = 0;//Integer.parseInt(request.getParameter("amount3"));
   			int prd1 = Integer.parseInt(request.getParameter("prd1"));
   			int prd2 = Integer.parseInt(request.getParameter("prd2"));
   			int prd3 = 0;//Integer.parseInt(request.getParameter("prd3"));
   			int recyr = Integer.parseInt(request.getParameter("recyr"));
   			int recmonth = Integer.parseInt(request.getParameter("recmonth"));
   			String rremarks = request.getParameter("rremarks");   			
   			int amountLoan = Integer.parseInt(request.getParameter("amountLoan"));
   			xml = "";
   			String[] row = null;
   			int employeId = 0, appYear = 0, slNo = 0, officeId = 0, accuntingId = 0;;
   			long total = 0;
   			java.sql.Date eventDate = null;   			
   			String eventName="",amount ="";
   			String strTable = request.getParameter("array");
   			String[] rowArray = strTable.split("\\|");
   			System.out.println("array len "+rowArray.length);
   			total = amountLoan*rowArray.length;
   			int loanSancId = 0;
   			try {
   				sql="select max(LOAN_BULK_SANCTION_ID) as max from HRM_LNADV_EMP_SANC_BULK_TRN";
   				preparedStatement = connection.prepareStatement(sql);
   				resultSet = preparedStatement.executeQuery();
   				if(resultSet.next()){
   					loanSancId = resultSet.getInt("max");
   					loanSancId+=1;
   				}
   				connection.setAutoCommit(false);
				Savepoint savepoint = connection.setSavepoint();
   				xml+="<response><command>add</command>";
   				for(int i=0; i<rowArray.length; i++){   				
   		   			System.out.println("array "+rowArray[i]);
   		   			int len=rowArray[i].length();   		   			
   		   			String sub = rowArray[i].substring(0, len-1);   		   			
   		   			row = sub.split("\\_");   		   			
   		   			for(int j=0; j<row.length; j++){   		   				
   		   	   			String[] loan= row[0].split("/");
   		   	   			appYear = Integer.parseInt(loan[0]);
   		   	   			slNo = Integer.parseInt(loan[1]);
   		   				employeId= Integer.parseInt(row[2]);
   		   				eventName = row[4];
   		   				/*remarks = row[5];
   		   				if(remarks.equals("0r")){
   		   					remarks="";
   		   				}*/
   		   			}   		   								
					//sql="select EMPLOYEE_ID from HRM_LNADV_EMP_SANC_BULK_TRN where EMPLOYEE_ID=? and LOAN_APPL_ID=? and LOAN_APPL_YEAR=?";
					sql="select b.EMPLOYEE_NAME as EMPLOYEE_NAME from HRM_LNADV_EMP_SANC_BULK_TRN a, HRM_MST_EMPLOYEES b where a.EMPLOYEE_ID=? and a.LOAN_APPL_ID=? and a.LOAN_APPL_YEAR=? and a.EMPLOYEE_ID=b.EMPLOYEE_ID";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, employeId);
					preparedStatement.setInt(2, slNo);
					preparedStatement.setInt(3, appYear);
					resultSet = preparedStatement.executeQuery();
					if(resultSet.next()){						
						xml+="<name>"+resultSet.getString("EMPLOYEE_NAME")+"</name>";
						count++;
						isSanc = false;
					}else{
						isSanc = true;
					}
					if(isSanc){
						sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?";
						preparedStatement = connection.prepareStatement(sql);
						preparedStatement.setInt(1, employeId);
						resultSet = preparedStatement.executeQuery();
						if(resultSet.next()){
							officeId = resultSet.getInt("OFFICE_ID");							
						}
						sql="select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
						preparedStatement = connection.prepareStatement(sql);
						preparedStatement.setInt(1, officeId);
						resultSet = preparedStatement.executeQuery();
						if(resultSet.next()){
							accuntingId = resultSet.getInt("ACCOUNTING_UNIT_ID");							
						}						
						sql="insert into HRM_LNADV_EMP_SANC_BULK_TRN(LOAN_BULK_SANCTION_ID,EMPLOYEE_ID,LOAN_CODE,LOAN_APPL_ID,LOAN_APPL_YEAR,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID,ACCOUNTING_UNIT_ID,SANCTIONED_LOAN_AMOUNT,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)values(?,?,?,?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR')";
						preparedStatement = connection.prepareStatement(sql);
						preparedStatement.setInt(1, loanSancId);
						preparedStatement.setInt(2, employeId);
						preparedStatement.setString(3, loanType);
						preparedStatement.setInt(4, slNo);
						preparedStatement.setInt(5, appYear);
						preparedStatement.setString(6, sancproceedno);
						preparedStatement.setDate(7, sancprocessdate);
						preparedStatement.setInt(8, officeId);
						preparedStatement.setInt(9, accuntingId);
						preparedStatement.setInt(10, amountLoan);
						preparedStatement.setString(11, remarks);
						preparedStatement.setString(12, userid);
						changeTrn = preparedStatement.executeUpdate();						
					}
   				}
   				sql="insert into HRM_LNADV_EMP_SANC_BULK_MST(LOAN_BULK_SANCTION_ID,LOAN_CODE,PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,PRE_OFFICER_DESIG,SANC_PROC_NO,SANC_PROC_DATE,PROCEED_SUBJECT,PROCEED_REFERENCE,REF_ADDL_PARA_1,REF_ADDL_PARA_2,COPY_TO,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,OFFICE_ID,ACCOUNTING_UNIT_ID,TOTAL_SANC_AMOUNT,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,EVENT_DATE,HEAD_OF_ACCT,DRAW_OFFICER_DESIG,DRAW_OFFICE_ID,EVENT_NAME,DRAW_OFFICER_NAME)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR',?,?,?,?,?,?)";   				
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setInt(1, loanSancId);
   				preparedStatement.setString(2, loanType);
   				preparedStatement.setString(3, preoffname);
   				preparedStatement.setString(4, presuf);
   				preparedStatement.setString(5, preoffdesg);
   				preparedStatement.setString(6, sancproceedno);
   				preparedStatement.setDate(7, sancprocessdate);
   				preparedStatement.setString(8, prd_Sub);
   				preparedStatement.setString(9, prd_ref);
   				preparedStatement.setString(10, prd_ref1);
   				preparedStatement.setString(11, prd_ref2);
   				preparedStatement.setString(12, cpy2);
   				preparedStatement.setString(13, saname);
   				preparedStatement.setString(14, sadesg);
   				preparedStatement.setInt(15, officeId);
   				preparedStatement.setInt(16, accuntingId);
   				preparedStatement.setDouble(17, total);
   				preparedStatement.setString(18, rremarks);
   				preparedStatement.setString(19, userid);
   				preparedStatement.setDate(20, evtdt);
   				preparedStatement.setInt(21, hoa);
   				preparedStatement.setString(22, doffdsg);
   				preparedStatement.setInt(23, doffid);
   				preparedStatement.setString(24, eventName1);
   				preparedStatement.setString(25, doffname);
   				changeMst = preparedStatement.executeUpdate();
   				sql="insert into HRM_LNADV_EMP_BULK_RECOVERY(LOAN_BULK_SANCTION_ID,LOAN_CODE,OFFICE_ID,INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD_IN_MTHS,INSTALMENT2_AMOUNT,INSTALMENT2_PERIOD_IN_MTHS,INSTALMENT3_AMOUNT,INSTALMENT3_PERIOD_IN_MTHS,RECOVERY_STARTING_YEAR,RECOVERY_STARTING_MONTH,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,REMARKS)values(?,?,?,?,?,?,?,?,?,?,?,?,clock_timestamp(),'CR',?)";
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setInt(1, loanSancId);
   				preparedStatement.setString(2, loanType);
   				preparedStatement.setInt(3, officeId);
   				preparedStatement.setInt(4, amount1);
   				preparedStatement.setInt(5, prd1);
   				preparedStatement.setInt(6, amount2);
   				preparedStatement.setInt(7, prd2);
   				preparedStatement.setInt(8, amount3);
   				preparedStatement.setInt(9, prd3);
   				preparedStatement.setInt(10, recyr);
   				preparedStatement.setInt(11, recmonth);
   				preparedStatement.setString(12, userid);
   				preparedStatement.setString(13, rremarks);
   				changeRec = preparedStatement.executeUpdate();
   				if(count == 0){
   					xml+="<flag>new</flag>";
   				}else{
   					xml+="<flag>already</flag>";   					
   				}
   				if((changeTrn == 0)||(changeMst == 0)||(changeRec == 0)){
   					xml+="<status>success</status>";
   					connection.rollback(savepoint);
   				}else{
   					connection.commit();
   					xml+="<status>success</status>";
   				}
   				xml+="</response>";
			} catch (SQLException e) {
				xml+="<response><command>add</command><status>fail</status></response>";
				try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				// TODO Auto-generated catch block
				e.printStackTrace();
			}finally{
				try {
					//preparedStatement.close();
					connection.setAutoCommit(true);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			pw.write(xml);
			pw.flush();
			pw.close();	
   			  			
   		}
   		if(strCommand.equalsIgnoreCase("getLoanUpdate")){
   			int bulkLoan = Integer.parseInt(request.getParameter("loanId"));
   			SimpleDateFormat input =  new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat output = new SimpleDateFormat("dd/MM/yyyy");
   			xml="";   			
   			int change = 0;
   			try {   				
   				sql="select * from(Select EMPLOYEE_ID,LOAN_CODE,Loan_Bulk_Sanction_Id,LOAN_APPL_ID,LOAN_APPL_YEAR,SANC_PROC_NO,SANC_PROC_DATE,OFFICE_ID,SANCTIONED_LOAN_AMOUNT,REMARKS,PROCESS_FLOW_ID "
   				  	+"From Hrm_Lnadv_Emp_Sanc_Bulk_Trn Where Loan_Bulk_Sanction_Id=?"
   						+")Aa Left Outer Join ("
   						+"Select Loan_Bulk_Sanction_Id,LOAN_CODE,PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,PRE_OFFICER_DESIG,SANC_PROC_NO,SANC_PROC_DATE,PROCEED_SUBJECT,PROCEED_REFERENCE,"
   						+"REF_ADDL_PARA_1,REF_ADDL_PARA_2,COPY_TO,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,TOTAL_SANC_AMOUNT,EVENT_DATE,HEAD_OF_ACCT,"
   						+"DRAW_OFFICER_DESIG,EVENT_NAME,DRAW_OFFICER_NAME,DRAW_OFFICE_ID From Hrm_Lnadv_Emp_Sanc_Bulk_Mst "
   						+")Bb On Bb.Loan_Bulk_Sanction_Id=Aa.Loan_Bulk_Sanction_Id Left Outer Join"
   						+"("
   						+"Select Loan_Bulk_Sanction_Id,INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD_IN_MTHS,INSTALMENT2_AMOUNT,INSTALMENT2_PERIOD_IN_MTHS,INSTALMENT3_AMOUNT,INSTALMENT3_PERIOD_IN_MTHS,"
   						+"RECOVERY_STARTING_YEAR,RECOVERY_STARTING_MONTH,REMARKS as RECREMARKS from HRM_LNADV_EMP_BULK_RECOVERY " 
   						+")Ff on Ff.Loan_Bulk_Sanction_Id=Aa.Loan_Bulk_Sanction_Id Left Outer Join"
   						+"("
   						+"Select Employee_Id,Employee_Name From Hrm_Mst_Employees "
   						+")cc on cc.Employee_Id=aa.Employee_Id Left Outer Join"
   						+"("
   						+"Select EMPLOYEE_ID,DESIGNATION_ID From HRM_EMP_CURRENT_POSTING "
   						+")dd on dd.EMPLOYEE_ID=Aa.Employee_Id Left Outer Join"
   						+"("
   						+"Select DESIGNATION_ID,DESIGNATION from HRM_MST_DESIGNATIONS "
   						+")ee on dd.DESIGNATION_ID=ee.DESIGNATION_ID Left Outer Join"
   						+"("
   						+"Select ACCOUNT_HEAD_CODE,ACCOUNT_HEAD_DESC From COM_MST_ACCOUNT_HEADS "
   						+")Gg on Gg.ACCOUNT_HEAD_CODE=Bb.HEAD_OF_ACCT";   				
   				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, bulkLoan);
				resultSet = preparedStatement.executeQuery();				
				xml+="<response><command>listEmployees</command>";
				while(resultSet.next()){
					Date date = (Date)input.parse(resultSet.getString("EVENT_DATE"));
					Date date1 = (Date)input.parse(resultSet.getString("SANC_PROC_DATE"));
					Date date2 = (Date)input.parse(resultSet.getString("EVENT_DATE"));
					xml+="<EMPLOYEE_ID>"+resultSet.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>"
					+"<EMPLOYEE_NAME>"+resultSet.getString("EMPLOYEE_NAME")+"</EMPLOYEE_NAME>"
					+"<LOAN_TYPE>"+resultSet.getString("LOAN_CODE")+"</LOAN_TYPE>"
					+"<LOAN_CODE>"+resultSet.getInt("LOAN_APPL_ID")+"/"+resultSet.getInt("LOAN_APPL_YEAR")+"</LOAN_CODE>"
					+"<EVENT_NAME>"+resultSet.getString("EVENT_NAME")+"</EVENT_NAME>"
					+"<EVENT_DATE>"+output.format(date)+"</EVENT_DATE>"
					+"<SANCTIONED_LOAN_AMOUNT>"+resultSet.getInt("SANCTIONED_LOAN_AMOUNT")+"</SANCTIONED_LOAN_AMOUNT>"
					+"<OFFICE_ID>"+resultSet.getInt("OFFICE_ID")+"</OFFICE_ID>"
					+"<PROCESS_FLOW_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>"
					+"<REMARKS>"+resultSet.getString("REMARKS")+"</REMARKS>"
					+"<RECREMARKS>"+resultSet.getString("RECREMARKS")+"</RECREMARKS>"					
					+"<PRE_OFFICER_NAME>"+resultSet.getString("PRE_OFFICER_NAME")+"</PRE_OFFICER_NAME>"
					+"<PRE_OFFICER_SUFFIX>"+resultSet.getString("PRE_OFFICER_SUFFIX")+"</PRE_OFFICER_SUFFIX>"
					+"<PRE_OFFICER_DESIG>"+resultSet.getString("PRE_OFFICER_DESIG")+"</PRE_OFFICER_DESIG>"
					+"<SANC_PROC_NO>"+resultSet.getString("SANC_PROC_NO")+"</SANC_PROC_NO>"
					+"<SANC_PROC_DATE>"+output.format(date1)+"</SANC_PROC_DATE>"
					+"<PROCEED_SUBJECT>"+resultSet.getString("PROCEED_SUBJECT")+"</PROCEED_SUBJECT>"
					+"<PROCEED_REFERENCE>"+resultSet.getString("PROCEED_REFERENCE")+"</PROCEED_REFERENCE>"
					+"<REF_ADDL_PARA_1>"+resultSet.getString("REF_ADDL_PARA_1")+"</REF_ADDL_PARA_1>"
					+"<REF_ADDL_PARA_2>"+resultSet.getString("REF_ADDL_PARA_2")+"</REF_ADDL_PARA_2>"
					+"<ACCOUNT_HEAD_DESC>"+resultSet.getString("ACCOUNT_HEAD_DESC")+"</ACCOUNT_HEAD_DESC>"
					+"<COPY_TO>"+resultSet.getString("COPY_TO")+"</COPY_TO>"
					+"<TOTAL_SANC_AMOUNT>"+resultSet.getInt("TOTAL_SANC_AMOUNT")+"</TOTAL_SANC_AMOUNT>"
					+"<SIGN_AUTHORITY_NAME>"+resultSet.getString("SIGN_AUTHORITY_NAME")+"</SIGN_AUTHORITY_NAME>"
					+"<SIGN_AUTHORITY_DESIG>"+resultSet.getString("SIGN_AUTHORITY_DESIG")+"</SIGN_AUTHORITY_DESIG>"
					+"<SANC_PROC_DATE>"+output.format(date2)+"</SANC_PROC_DATE>"
					+"<HEAD_OF_ACCT>"+resultSet.getInt("HEAD_OF_ACCT")+"</HEAD_OF_ACCT>"
					+"<DRAW_OFFICER_DESIG>"+resultSet.getString("DRAW_OFFICER_DESIG")+"</DRAW_OFFICER_DESIG>"
					+"<DRAW_OFFICE_ID>"+resultSet.getInt("DRAW_OFFICE_ID")+"</DRAW_OFFICE_ID>"
					+"<DRAW_OFFICER_NAME>"+resultSet.getString("DRAW_OFFICER_NAME")+"</DRAW_OFFICER_NAME>"
					+"<INSTALMENT1_AMOUNT>"+resultSet.getInt("INSTALMENT1_AMOUNT")+"</INSTALMENT1_AMOUNT>"
					+"<INSTALMENT1_PERIOD_IN_MTHS>"+resultSet.getInt("INSTALMENT1_PERIOD_IN_MTHS")+"</INSTALMENT1_PERIOD_IN_MTHS>"
					+"<INSTALMENT2_AMOUNT>"+resultSet.getInt("INSTALMENT2_AMOUNT")+"</INSTALMENT2_AMOUNT>"
					+"<INSTALMENT2_PERIOD_IN_MTHS>"+resultSet.getInt("INSTALMENT2_PERIOD_IN_MTHS")+"</INSTALMENT2_PERIOD_IN_MTHS>"
					+"<INSTALMENT3_AMOUNT>"+resultSet.getInt("INSTALMENT3_AMOUNT")+"</INSTALMENT3_AMOUNT>"
					+"<INSTALMENT3_PERIOD_IN_MTHS>"+resultSet.getInt("INSTALMENT3_PERIOD_IN_MTHS")+"</INSTALMENT3_PERIOD_IN_MTHS>"
					+"<RECOVERY_STARTING_YEAR>"+resultSet.getInt("RECOVERY_STARTING_YEAR")+"</RECOVERY_STARTING_YEAR>"
					+"<DESIGNATION>"+resultSet.getString("DESIGNATION")+"</DESIGNATION>"
					+"<RECOVERY_STARTING_MONTH>"+resultSet.getInt("RECOVERY_STARTING_MONTH")+"</RECOVERY_STARTING_MONTH>";					
					change++;					
				}				
				if(change == 0){
					xml+="<status>empty</status>";
				} else {
					xml+="<status>success</status>";					
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><command>listEmployees</command><status>fail</status></response>";
				e.printStackTrace();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				xml+="<response><command>listEmployees</command><status>fail</status></response>";
				e.printStackTrace();
			}
   			pw.write(xml);
			pw.flush();
			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("edit")){
   			PreparedStatement preparedStatement = null;
   			boolean isSanc = false;
   			int count = 0;
   			int mycount = 0;
   			int changeTrn = 0;
   			int changeMst = 0;
   			int changeRec = 0;
   			CommonModel common = new CommonModel();
   			int bulkSanctionNo = Integer.parseInt(request.getParameter("bulkslNO"));
   			String eventName1 = request.getParameter("eventName");
   			java.sql.Date eventDate1 = common.date_convertion(request.getParameter("eventDate"));
   			String loanType = request.getParameter("loanType");
   			String sancproceedno = request.getParameter("sancproceedno");
   			String dat = request.getParameter("sancprocessdate");
   			SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
   			java.sql.Date sancprocessdate = null;
   			String dateString1 = dat;
   			java.util.Date d1 = null;
   			try {
				d1 = dateFormat1.parse(dat.trim());
			} catch (ParseException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			dateFormat1.applyPattern("yyyy-MM-dd");
			dateString1 = dateFormat1.format(d1);
			sancprocessdate = java.sql.Date.valueOf(dateString1);
   			//java.sql.Date sancprocessdate = common.date_convertion(request.getParameter("sancprocessdate"));
   			System.out.println("sancprocessdate"+sancprocessdate);
   			String remarks = "";   			   			     			   			   			
   			int amountSanc = Integer.parseInt(request.getParameter("samt"));
   			String saname = request.getParameter("saname");
   			String sadesg = request.getParameter("sadesg");   			
   			String preoffname = request.getParameter("preoffname");
   			String presuf = request.getParameter("presuf");
   			String preoffdesg = request.getParameter("preoffdesg");
   			String prd_Sub = request.getParameter("prd_Sub");
   			String prd_ref1 = request.getParameter("prd_ref1");
   			String prd_ref2 = request.getParameter("prd_ref2");
   			String cpy2 = request.getParameter("cpy2");   			
   			java.sql.Date evtdt = common.date_convertion(request.getParameter("evtdt"));
   			String prd_ref = request.getParameter("prd_ref");
   			String doffdsg = request.getParameter("doffdsg");
   			int hoa = Integer.parseInt(request.getParameter("hoa"));
   			int doffid = Integer.parseInt(request.getParameter("doffid"));
   			String doffname = request.getParameter("dofnm");
   			int amount1 = Integer.parseInt(request.getParameter("amount1"));
   			int amount2 = Integer.parseInt(request.getParameter("amount2"));
   			int amount3 = 0;//Integer.parseInt(request.getParameter("amount3"));
   			int prd1 = Integer.parseInt(request.getParameter("prd1"));
   			int prd2 = Integer.parseInt(request.getParameter("prd2"));
   			int prd3 = 0;//Integer.parseInt(request.getParameter("prd3"));
   			int recyr = Integer.parseInt(request.getParameter("recyr"));
   			int recmonth = Integer.parseInt(request.getParameter("recmonth"));
   			String rremarks = request.getParameter("rremarks");   			
   			int amountLoan = Integer.parseInt(request.getParameter("amountLoan"));
   			xml = "";
   			String[] row = null;
   			int employeId = 0, appYear = 0, slNo = 0, officeId = 0, accuntingId = 0;;
   			long total = 0;
   			java.sql.Date eventDate = null;   			
   			String eventName="",amount ="";
   			String strTable = request.getParameter("array");   			   			
   			 try {
   				connection.setAutoCommit(false);
				Savepoint savepoint = connection.setSavepoint();
   				xml+="<response><command>update</command>";
   				if(!strTable.equals("")){
   					String[] rowArray = strTable.split("\\|");
   		   			System.out.println("array len "+rowArray.length);
   		   			total = amountLoan*rowArray.length;
	   				for(int i=0; i<rowArray.length; i++){   		   			
	   		   			int len=rowArray[i].length();
	   		   			System.out.println("row len "+len);
	   		   			String sub = rowArray[i].substring(0, len-1);   		   			
	   		   			row = sub.split("\\_");   		   			
	   		   			for(int j=0; j<row.length; j++){   		   				
	   		   	   			String[] loan= row[0].split("/");
	   		   	   			appYear = Integer.parseInt(loan[0]);
	   		   	   			slNo = Integer.parseInt(loan[1]);
	   		   				employeId= Integer.parseInt(row[2]);
	   		   				eventName = row[4];
	   		   				/*remarks = row[5];
	   		   				if(remarks.equals("0r")){
	   		   					remarks="";
	   		   				}*/
	   		   			}
	   		   			sql="delete from HRM_LNADV_EMP_SANC_BULK_TRN where LOAN_BULK_SANCTION_ID=? and EMPLOYEE_ID=?";   				
	   		   			preparedStatement = connection.prepareStatement(sql);
	   		   			preparedStatement.setInt(1, bulkSanctionNo);
	   		   			preparedStatement.setInt(2, employeId);
	   		   			count = preparedStatement.executeUpdate();
	   				}	
   				}   				
   				sql="update HRM_LNADV_EMP_SANC_BULK_TRN set LOAN_CODE=?, SANC_PROC_NO=?,SANC_PROC_DATE=?,SANCTIONED_LOAN_AMOUNT=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where LOAN_BULK_SANCTION_ID=?";
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setString(1, loanType);
   				preparedStatement.setString(2, sancproceedno);
   				preparedStatement.setDate(3, sancprocessdate);
   				preparedStatement.setInt(4, amountLoan);
   				preparedStatement.setString(5, userid);
   				preparedStatement.setInt(6, bulkSanctionNo);			
   				mycount = preparedStatement.executeUpdate();   				
   				sql="update HRM_LNADV_EMP_SANC_BULK_MST set LOAN_CODE=?,PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,PRE_OFFICER_DESIG=?,SANC_PROC_NO=?,SANC_PROC_DATE=?,PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,COPY_TO=?,SIGN_AUTHORITY_NAME=?,SIGN_AUTHORITY_DESIG=?,TOTAL_SANC_AMOUNT=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',EVENT_DATE=?,HEAD_OF_ACCT=?,DRAW_OFFICER_DESIG=?,DRAW_OFFICE_ID=?,EVENT_NAME=?,DRAW_OFFICER_NAME=? where LOAN_BULK_SANCTION_ID=?";
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setString(1, loanType);
   				preparedStatement.setString(2, preoffname);
   				preparedStatement.setString(3, presuf);
   				preparedStatement.setString(4, preoffdesg);
   				preparedStatement.setString(5, sancproceedno);
   				preparedStatement.setDate(6, sancprocessdate);
   				preparedStatement.setString(7, prd_Sub);
   				preparedStatement.setString(8, prd_ref);
   				preparedStatement.setString(9, prd_ref1);
   				preparedStatement.setString(10, prd_ref2);
   				preparedStatement.setString(11, cpy2);
   				preparedStatement.setString(12, saname);
   				preparedStatement.setString(13, sadesg);
   				if(total > 0){
   					preparedStatement.setDouble(14, total);
   				}else{
   					preparedStatement.setDouble(14, amountSanc);
   				}
   				preparedStatement.setString(15, rremarks);
   				preparedStatement.setString(16, userid);
   				preparedStatement.setDate(17, evtdt);
   				preparedStatement.setInt(18, hoa);
   				preparedStatement.setString(19, doffdsg);
   				preparedStatement.setInt(20, doffid);
   				preparedStatement.setString(21, eventName1);
   				preparedStatement.setString(22, doffname);
   				preparedStatement.setInt(23, bulkSanctionNo);
   				changeMst = preparedStatement.executeUpdate();
   				sql="update HRM_LNADV_EMP_BULK_RECOVERY set LOAN_CODE=?,INSTALMENT1_AMOUNT=?,INSTALMENT1_PERIOD_IN_MTHS=?,INSTALMENT2_AMOUNT=?,INSTALMENT2_PERIOD_IN_MTHS=?,INSTALMENT3_AMOUNT=?,INSTALMENT3_PERIOD_IN_MTHS=?,RECOVERY_STARTING_YEAR=?,RECOVERY_STARTING_MONTH=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD',REMARKS=? where LOAN_BULK_SANCTION_ID=?";
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setString(1, loanType);
   				preparedStatement.setInt(2, amount1);
   				preparedStatement.setInt(3, prd1);
   				preparedStatement.setInt(4, amount2);
   				preparedStatement.setInt(5, prd2);
   				preparedStatement.setInt(6, amount3);
   				preparedStatement.setInt(7, prd3);
   				preparedStatement.setInt(8, recyr);
   				preparedStatement.setInt(9, recmonth);
   				preparedStatement.setString(10, userid);
   				preparedStatement.setString(11, rremarks);
   				preparedStatement.setInt(12, bulkSanctionNo);
   				changeRec = preparedStatement.executeUpdate();   				
   				if((mycount == 0)||(changeMst == 0)||(changeRec == 0)){
   					xml+="<status>success</status><flag>notupdate</flag>";
   					connection.rollback(savepoint);
   				}else{
   					connection.commit();
   					xml+="<status>success</status><flag>update</flag>";
   				}
   				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				try {					
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				xml+="<response><command>update</command><status>fail</status></response>";
				e.printStackTrace();
			}finally{
				try {
					preparedStatement.close();
					connection.setAutoCommit(true);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			pw.write(xml);
			pw.flush();
			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("Delete")){
   			int bulkslNO = Integer.parseInt(request.getParameter("bulkslNO"));
   			int delete = 0;
   			PreparedStatement preparedStatement = null;
   			try {
   				connection.setAutoCommit(false);
				Savepoint savepoint = connection.setSavepoint();
   				sql="delete from HRM_LNADV_EMP_SANC_BULK_TRN where LOAN_BULK_SANCTION_ID=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, bulkslNO);
				delete = preparedStatement.executeUpdate();
				sql="delete from HRM_LNADV_EMP_SANC_BULK_MST where LOAN_BULK_SANCTION_ID=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, bulkslNO);
				delete = preparedStatement.executeUpdate();
				sql="delete from HRM_LNADV_EMP_BULK_RECOVERY where LOAN_BULK_SANCTION_ID=?";
				preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setInt(1, bulkslNO);
				delete = preparedStatement.executeUpdate();
				xml+="<response><command>delete</command>";
				if(delete == 0){
					xml+="<status>success</status><flag>notdelete</flag>";
					connection.rollback(savepoint);
				}else {
					connection.commit();
					xml+="<status>success</status><flag>yesdelete</flag>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				xml+="<response><command>delete</command><status>fail</status></response>";
				e.printStackTrace();
			}finally{
				try {
					//preparedStatement.close();
					connection.setAutoCommit(true);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			pw.write(xml);
			pw.flush();
			pw.close();
   		}
   		if(strCommand.equalsIgnoreCase("validate")){
   			int bulkslNO = Integer.parseInt(request.getParameter("bulkslNO"));
   			String loanType = request.getParameter("loanType");
   			int delete = 0;
   			int validate = 0;
   			String strTable = request.getParameter("array");
   			String[] rowArray = strTable.split("\\|");
   			PreparedStatement preparedStatement = null;
   			String[] row = null;
   			int employeId = 0, appYear = 0, slNo = 0;
   			try {
   				connection.setAutoCommit(false);
				Savepoint savepoint = connection.setSavepoint();
				for(int i=0; i<rowArray.length; i++){   				
   		   			System.out.println("array "+rowArray[i]);
   		   			int len=rowArray[i].length();   		   			
   		   			String sub = rowArray[i].substring(0, len-1);   		   			
   		   			row = sub.split("\\_");   		   			
   		   			for(int j=0; j<row.length; j++){   		   				
   		   	   			String[] loan= row[0].split("/");
   		   	   			appYear = Integer.parseInt(loan[0]);
   		   	   			slNo = Integer.parseInt(loan[1]);
   		   				employeId= Integer.parseInt(row[2]);   		   				
   		   				/*remarks = row[5];
   		   				if(remarks.equals("0r")){
   		   					remarks="";
   		   				}*/
   		   			}
   		   			sql="update HRM_LNADV_EMP_LOAN_APPL_TRN set APPL_STATUS_CODE='SAN' where LOAN_APPL_ID=? and LOAN_APPL_YEAR=? and EMPLOYEE_ID=? and LOAN_CODE=?";   				
   		   			preparedStatement = connection.prepareStatement(sql);
   		   			preparedStatement.setInt(1, appYear);
   		   			preparedStatement.setInt(2, slNo);
   		   			preparedStatement.setInt(3, employeId);
   		   			preparedStatement.setString(4, loanType);
   		   			validate = preparedStatement.executeUpdate();
   		   			System.out.println("validate "+validate);
   				}
				if(validate != 0){
	   				sql="update HRM_LNADV_EMP_SANC_BULK_TRN set PROCESS_FLOW_ID='FR' where LOAN_BULK_SANCTION_ID=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, bulkslNO);
					delete = preparedStatement.executeUpdate();
					sql="update HRM_LNADV_EMP_SANC_BULK_MST set PROCESS_FLOW_ID='FR' where LOAN_BULK_SANCTION_ID=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, bulkslNO);
					delete = preparedStatement.executeUpdate();
					sql="update HRM_LNADV_EMP_BULK_RECOVERY set PROCESS_FLOW_ID='FR' where LOAN_BULK_SANCTION_ID=?";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, bulkslNO);
					delete = preparedStatement.executeUpdate();
				}
				xml+="<response><command>validate</command>";
				if(delete == 0){
					xml+="<status>success</status><flag>notvalidate</flag>";
					connection.rollback(savepoint);
				}else {
					connection.commit();
					xml+="<status>success</status><flag>yesvalidate</flag>";
				}
				xml+="</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				xml+="<response><command>delete</command><status>fail</status></response>";
				e.printStackTrace();
			}finally{
				try {
					//preparedStatement.close();
					connection.setAutoCommit(true);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			pw.write(xml);
			pw.flush();
			pw.close();
   		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//System.out.println("fileType "+request.getParameter("fileType"));		
		Connection connection = null;		
		HttpSession session=request.getSession(false);		
		String loantype = request.getParameter("loantype");
		int bulkSanSlNO = Integer.parseInt(request.getParameter("bulkSanSlNO"));
		String eventName = request.getParameter("eventName");
		long amountLoan = Long.parseLong(request.getParameter("amountLoan"));
		long totalAmount = Long.parseLong(request.getParameter("totalAmount"));
		String eventDate = request.getParameter("eventDate");
		long amount1 = Long.parseLong(request.getParameter("amount1"));
		int period1 = Integer.parseInt(request.getParameter("period1"));
		String drawoffName = request.getParameter("dofnm");
		String drawoId = request.getParameter("dofid");
		String proceedName = request.getParameter("proceedName");
		String proceedDesign = request.getParameter("proceedDesign");
		String proceedNo = request.getParameter("proceedNo");
		String proceedDate = request.getParameter("proceedDate");
		String subject = request.getParameter("subject");
		String reference = request.getParameter("reference");
		String proceedsufix = request.getParameter("proceedsufix");
		String sign=proceedName+"."+proceedsufix;		
        try{
        	LoadDriver driver = new LoadDriver();
  			connection = driver.getConnection();                           
        }catch(Exception e){
            System.out.println("Exception in connection..."+e);
        }   
        try{       	
            if(session==null){
            	response.sendRedirect(request.getContextPath()+"/index.jsp");
              }                  
            }catch(Exception e){
                System.out.println("Redirect Error :"+e);
             }                
                String output="";               
                try {
                    output=request.getParameter("output");                    
                }catch(Exception e) {
                    System.out.println("Exception in assigning..."+e);
                }
                //String para1_User = "\t\t\t\t\t\t\t\t\tUnder the rule Governed in G.O.Ms.No.1081/Finance/dt.2.8.69 subsequent orders issued in the G.O. & B.P cited sanction is accorded to the payment of an " ;
        			
        		String para_he_should = "\t\t\t\t\t\t\t\t\tHe should produce the utilization certificate at on endorsement within one month from the date of drawl of her advance.";        		        		      		
        		        		
        		String loan_desc=null;
        		
        		String recover_mnt=null;
        		
        		String addr=null;
        		String DRAW_OFFICER_DESIG=null;
        		String deb_code=null;        			   		
        		
        	String present="Present : Thiru/Tmt "+proceedName+" "+proceedsufix+", "+proceedDesign;      	        	
    		
    		String coverted_eng=EnglishNumberToWords.convert(amountLoan);
    		String instal = EnglishNumberToWords.convert(amount1);
    		
    		System.out.println("English word   :"+coverted_eng);
    		
    		String para1_User = "An Amount of Rs."+amountLoan+"/-(Rupees "+coverted_eng+" Only ) is hereby sanctioned as "+loantype+" For the purpose employees of TWAD Board is listed in Annexure.";
    		para1_User+="The total sanctioning amount for all the employees as in the Annexure is RS."+totalAmount+"During the year,"+eventName+" is to be";
    		para1_User+="celeberated on "+eventDate+". The details like Employee Name, Designation and the Advance Amount sanctioned are mentioned";
    		para1_User+="in the Annexure Table";
    		
    		String para2_User="The "+loantype+" will be recovered in "+period1+" equated instalements of RS."+amount1+"/-(Rupees "+instal+" Only )";
    		 
    		String para3_User="It is certified that no "+loantype+" was sanctioned earlies for the above employees during this year";
    		
    		String para4_User="The "+drawoffName+","+drawoId+" is authorised to draw and make the payment.";
    		
    		String para5_User="The expendure will be booked under head of account 830605 - Loans and Advances";
    		
    		
    		//String the_amt="\t\t\t\t\t\t\t\t\tThe amount of Rs. "+loan_amt+"/- now sanctioned will be recoverd  as mentioned below. The Recovery will be effected from the month of "+recover_mnt+".";
    		
    		String The_int="\t\t\t\t\t\tThe interest will be recovered from her on completion of priciple amount under rules 5 � of G.O.Ms.No.1061/Finance/Department dt.2.8.69 (i.e) number of instalment x Amount of Advance /500.";
    		
    		String the_admini="\t\t\t\t\t\t\t\t\tThe "+DRAW_OFFICER_DESIG +", "+addr+". is authorized to draw the amount sanction in para 1 and above to make the payment to the individual. "+"\n\n"+"\t\t\t\t\t\t\t\t\tThe advance now sanctioned is debitable t the Head of Account � "+deb_code+" .";
    		
    		//String summary_tab="To\n"+gendr +" "+employee_name+", "+designation+" on "+emp_status+" "+office_name+".\nCopy to "+COPY_TO+".";

    		File reportFile = null;    		
    		try {
    			// Load_Proceeding_Draft.jrxml
    			reportFile = new File(getServletContext().getRealPath(
    					"/WEB-INF/ReportSrc/HRM_Loan_Sanction_Festival.jasper"));

    			String path = getServletContext().getRealPath(
    					"/WEB-INF/ReportSrc/HRM_Loan_Sanction_Festival.jasper")
    					+ File.separator;

    			if (!reportFile.exists())
    				throw new JRRuntimeException(
    						"File J not found. The report design must be compiled first.");
    			JasperReport jasperReport = (JasperReport) JRLoader
    					.loadObject(reportFile.getPath());
    			Map map = new HashMap();
    			map.put("proceedNo", proceedNo);
    			map.put("proceedDate", proceedDate);
    			map.put("subject", subject);
    			map.put("reference", reference);
    			map.put("para1_User", para1_User);
    			map.put("para2_User", para2_User);
    			map.put("para3_User", para3_User);
    			map.put("para4_User", para4_User);
    			map.put("para5_User", para5_User);
    			map.put("present", present);
    			map.put("bulkSanSlNO", bulkSanSlNO);
    			//map.put("amountLoan", amountLoan);
    			//map.put("eventName", eventName);
    			//map.put("totalAmount", totalAmount);
    			//map.put("eventDate", eventDate);
    			//map.put("amount1", amount1);
    			//map.put("period1", period1);		
    			//map.put("drawoffName", drawoffName);
    			//map.put("drawoId", drawoId);
    			map.put("proceedName", proceedName);
    			map.put("proceedDesign", proceedDesign);
    			map.put("sign",sign);
    			JasperPrint jasperPrint = JasperFillManager.fillReport(
    					jasperReport, map, connection);

    			String rtype = request.getParameter("output");
    			if (rtype.equalsIgnoreCase("HTML")) {
    				response.setContentType("text/html");
    				response.setHeader("Content-Disposition",
    						"attachment;filename=\"HRM_Loan_Sanction_Festival.html\"");
    				PrintWriter out = response.getWriter();
    				JRHtmlExporter exporter = new JRHtmlExporter();
    				exporter.setParameter(
    						JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN, false);
    				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
    						jasperPrint);
    				exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
    				exporter.exportReport();
    				out.flush();
    				out.close();
    			} else if (rtype.equalsIgnoreCase("PDF")) {
    				byte buf[] = JasperExportManager.exportReportToPdf(jasperPrint);
    				response.setContentType("application/pdf");
    				response.setContentLength(buf.length);
    				response.setHeader("Content-Disposition",
    						"attachment;filename=\"HRM_Loan_Sanction_Festival.pdf\"");
    				OutputStream out = response.getOutputStream();
    				out.write(buf, 0, buf.length);
    				out.close();
    			} else if (rtype.equalsIgnoreCase("EXCEL")) {

    				response.setContentType("application/vnd.ms-excel");
    				response.setHeader("Content-Disposition",
    						"attachment;filename=\"HRM_Loan_Sanction_Festival.xls\"");
    				JRXlsExporter exporterXLS = new JRXlsExporter();
    				exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT,
    						jasperPrint);
    				ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
    				exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,
    						xlsReport);
    				exporterXLS.setParameter(
    						JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET,
    						Boolean.FALSE);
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
    				byte[] bytes;
    				bytes = xlsReport.toByteArray();
    				ServletOutputStream ouputStream = response.getOutputStream();
    				ouputStream.write(bytes, 0, bytes.length);
    				ouputStream.flush();
    				ouputStream.close();

    			} else if (rtype.equalsIgnoreCase("TXT")) {

    				response.setContentType("text/plain");
    				response.setHeader("Content-Disposition",
    						"attachment;filename=\"HRM_Loan_Sanction_Festival.txt\"");

    				JRTextExporter exporter = new JRTextExporter();
    				exporter.setParameter(JRExporterParameter.JASPER_PRINT,
    						jasperPrint);
    				ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
    				exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,
    						txtReport);
    				exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH,
    						new Integer(200));
    				exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT,
    						new Integer(50));
    				exporter.exportReport();

    				byte[] bytes;
    				bytes = txtReport.toByteArray();
    				ServletOutputStream ouputStream = response.getOutputStream();
    				ouputStream.write(bytes, 0, bytes.length);
    				ouputStream.flush();
    				ouputStream.close();

    			}

    		} catch (Exception ex) {
    			String connectMsg = "Could not create the report "
    					+ ex.getMessage() + " " + ex.getLocalizedMessage();
    			System.out.println(connectMsg);
    		}
	}
	

}
