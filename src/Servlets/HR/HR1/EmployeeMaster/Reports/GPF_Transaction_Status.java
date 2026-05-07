package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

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
public class GPF_Transaction_Status extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Transaction_Status() {
        super();
      
    }
private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
{
	   Connection con=null;
	   ResultSet rs=null;
	    PreparedStatement ps=null;
	    int office_id=0;
	   int empid=0;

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
                                ConnectionString = strdsn.trim() + "://" + strhostname.trim() + ":" + strportno.trim() + "/" +strsid.trim() ;// Postgres DB  Connection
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
    String ac_month=request.getParameter("ac_month");
    String ac_year=request.getParameter("ac_year");
    String month_year="";
   String output=request.getParameter("optoutputtype");
   String mnth[]={"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
   String sel_month=mnth[Integer.parseInt(ac_month)-1];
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
       
       
       if(level.equals("RN"))
       {
       	var="REGION_OFFICE_ID="+office_id;
       }
       else if(level.equals("CL"))
       {
       	var="CIRCLE_OFFICE_ID="+office_id;
       }
       else if(level.equals("DN"))
       {
       	var="DIVISION_OFFICE_ID="+office_id;
       }
       else if(level.equals("SD"))
       {
       	var="SUBDIVISION_OFFICE_ID="+office_id;
       }
       else if(level.equals("AW"))
       {
       	var="AUDITWING_OFFICE_ID="+office_id;
       }
       else if(level.equals("LB"))
       {
       	var="LAB_OFFICE_ID="+office_id;
       }
        System.out.println("emp_name------------"+office_id);
		
    month_year="for "+sel_month+"-"+ac_year;
   // System.out.println("month_year"+month_year);
	Map parameters = new HashMap();
	parameters.put("month_year", "GPF Transaction Status "+month_year);
	//parameters.put("ac_year", ac_year);

	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");
	String s=	request.getRealPath("/Reports/GPF_Transaction_Status.jrxml");
	//System.out.println("The Servlet Path---> "+s);
	//System.out.println("Before");
	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
	//System.out.println("After");
	String MyQry="";
	//office_id=5000;
	if(office_id==5000)
	{
	 MyQry="Select Distinct U.Accounting_Unit_Id,Accounting_Unit_Name,coalesce(Sub_Amount+Arr_Amount,0) As Sub_Asperform,coalesce(Sub_Trial,0)As Sub_Trial ,coalesce(Sub_Adj,0)As Sub_Adj,coalesce(Sub_Exclsn,0) As Sub_Exclsn,coalesce(Sub_Inclsn,0)As Sub_Inclsn,\n" +
	 		" coalesce(Ref_Amount,0)As Ref_Amount_Asperform,coalesce(Ref_Trial,0)As Ref_Trial,coalesce(Ref_Adj,0)As Ref_Adj,coalesce(Ref_Exclsn,0)As Ref_Exclsn,coalesce(Ref_Inclsn,0) As Ref_Inclsn,\n" +
	 		" coalesce(Withdrwal_Amount,0)As Withdrwal_Amount_Asperform,coalesce(Withdrawal_Trial,0)As Withdrawal_Trial,coalesce(Withdrawal_Adj,0)As Withdrawal_Adj,coalesce(With_Da_Debit,0) As With_Da_Debit,coalesce(Withdrawal_Exclsn,0) As Withdrawal_Exclsn,coalesce(Withdrawal_Inclsn,0) As Withdrawal_Inclsn,\n" +
	 		"coalesce(Cr_Impreg,0)As Cr_Impreg_Asperform, coalesce(Impreg_Credit_Trial,0)As Impreg_Credit_Trial,coalesce(Impreg_Credit_Adj,0)As Impreg_Credit_Adj,coalesce(Impreg_Credit_Exclsn,0) As Impreg_Credit_Exclsn,coalesce(Impreg_Credit_Inclsn,0) As Impreg_Credit_Inclsn, \n" +
	 		"coalesce(Db_Impreg,0)As Db_Impreg_Asperform, coalesce(Impreg_Debit_Trial,0)As Impreg_Debit_Trial,coalesce(Impreg_Debit_Adj,0)As Impreg_Debit_Adj,coalesce(Impreg_Debit_Exclsn,0) As Impreg_Debit_Exclsn,coalesce(Impreg_Debit_Inclsn,0) As Impreg_Debit_Inclsn, \n" +
	 		"coalesce(Cr_Imp2003,0)As Cr_Imp2003_Asperform,coalesce(Imp2003_Credit_Trial,0)As Imp2003_Credit_Trial,coalesce(Imp2003_Credit_Adj,0)As Imp2003_Credit_Adj,coalesce(Imp2003_Credit_Exclsn,0) as Imp2003_Credit_Exclsn,coalesce(Imp2003_Credit_Inclsn,0) as Imp2003_Credit_Inclsn, \n" +
	 		"coalesce(Db_Imp2003,0)As Db_Imp2003_Asperform,coalesce(Imp2003_Debit_Trial,0)As Imp2003_Debit_Trial, " +
	 		"coalesce(Imp2003_Debit_Adj,0) As Imp2003_Debit_Adj,coalesce(Imp2003_Debit_Exclsn,0) as Imp2003_Debit_Exclsn,coalesce(Imp2003_Debit_Inclsn,0) as Imp2003_Debit_Inclsn,coalesce(Vali,'NO') As Status, \n" +
	 		"" +
	 		"coalesce(A_Sub,0) As A_Sub,coalesce(Sub_Exclsn_Cr,0) As Sub_Exclsn_Cr,coalesce(Sub_Exclsn_Dr,0) As Sub_Exclsn_Dr,coalesce(Sub_Inclsn_Cr,0) As Sub_Inclsn_Cr,coalesce(Sub_Inclsn_Dr,0) As Sub_Inclsn_Dr, \n" +
	 		"coalesce(A_Ref,0) As A_Ref,coalesce(Ref_Exclsn_Cr,0) As Ref_Exclsn_Cr,coalesce(Ref_Exclsn_Dr,0) As Ref_Exclsn_Dr,coalesce(Ref_Inclsn_Cr,0) As Ref_Inclsn_Cr,coalesce(Ref_Inclsn_Dr,0) As Ref_Inclsn_Dr, \n" +
	 		"coalesce(A_Withdrawal,0) As A_Withdrawal,coalesce(Withdrawal_Exclsn_Cr,0) As Withdrawal_Exclsn_Cr,coalesce(Withdrawal_Exclsn_Dr,0) As Withdrawal_Exclsn_Dr,coalesce(Withdrawal_Inclsn_Cr,0) As Withdrawal_Inclsn_Cr,coalesce(Withdrawal_Inclsn_Dr,0) As Withdrawal_Inclsn_Dr, \n" +
	 		"coalesce(A_Impreg_Credit,0) As A_Impreg_Credit,coalesce(Impreg_Credit_Exclsn_Cr,0) As Impreg_Credit_Exclsn_Cr,coalesce(Impreg_Credit_Exclsn_Dr,0) As Impreg_Credit_Exclsn_Dr,coalesce(Impreg_Credit_Inclsn_Cr,0) As Impreg_Credit_Inclsn_Cr,coalesce(Impreg_Credit_Inclsn_Dr,0) As Impreg_Credit_Inclsn_Dr, \n" +
	 		"coalesce(A_Impreg_Debit,0) As A_Impreg_Debit,coalesce(Impreg_Debit_Exclsn_Cr,0) As Impreg_Debit_Exclsn_Cr,coalesce(Impreg_Debit_Exclsn_Dr,0) As Impreg_Debit_Exclsn_Dr,coalesce(Impreg_Debit_Inclsn_Cr,0) As Impreg_Debit_Inclsn_Cr,coalesce(Impreg_Debit_Inclsn_Dr,0) As Impreg_Debit_Inclsn_Dr, \n" +
	 		"coalesce(A_Imp2003_Credit,0) As A_Imp2003_Credit,coalesce(Imp2003_Credit_Exclsn_Cr,0) As Imp2003_Credit_Exclsn_Cr,coalesce(Imp2003_Credit_Exclsn_Dr,0) As Imp2003_Credit_Exclsn_Dr,coalesce(Imp2003_Credit_Inclsn_Cr,0) As Imp2003_Credit_Inclsn_Cr,coalesce(Imp2003_Credit_Inclsn_Dr,0) As Imp2003_Credit_Inclsn_Dr, \n" +
	 		"coalesce(A_Imp2003_Debit,0) As A_Imp2003_Debit,coalesce(Imp2003_Debit_Exclsn_Cr,0) as Imp2003_Debit_Exclsn_Cr,coalesce(Imp2003_Debit_Exclsn_Dr,0) as Imp2003_Debit_Exclsn_Dr,coalesce(Imp2003_Debit_Inclsn_Cr,0) as Imp2003_Debit_Inclsn_Cr,coalesce(Imp2003_Debit_Inclsn_Dr,0) as Imp2003_Debit_Inclsn_Dr \n" +
	 		"" +
	 		"" +
	 		"from(SELECT accounting_unit_id, accounting_unit_name FROM fas_mst_acct_units  WHERE accounting_unit_id \n" +
	 		" Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In \n" +
	 		"(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1) \n" +
	 		" union " +
	 		" select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)  and to_char(date_of_formation,'MM')<=3 \n" +
	 		" union " +
	 		" select office_id from com_mst_offices where  date_of_formation is   null) and accounting_unit_id in (select distinct accounting_unit_id  FROM fas_trial_balance \n"+
	         "   WHERE account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503)\n"+
	          "  AND (current_month_credit  <> 0 OR current_month_debit <> 0 ) and cashbook_year="+ac_year+" and cashbook_month="+ac_month+")) U Left Outer Join \n" +
	 		" (select accounting_Unit_Id, coalesce((CREDIT-DEBIT),0) as Sub_Trial,coalesce((EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR,0) as Sub_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Sub_Exclsn,(INCLSN_CR-INCLSN_DR)as Sub_Inclsn,(CREDIT-DEBIT) as A_Sub,EXCLSN_CR as Sub_EXCLSN_CR,EXCLSN_DR as Sub_EXCLSN_DR,INCLSN_CR as Sub_INCLSN_CR,INCLSN_DR as Sub_INCLSN_DR from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('390302'))) )T On U.Accounting_Unit_Id = T.Accounting_Unit_Id Left Outer Join \n" +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Ref_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Ref_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Ref_Exclsn,(INCLSN_CR-INCLSN_DR)as Ref_Inclsn,(CREDIT-DEBIT) as A_Ref,EXCLSN_CR as Ref_EXCLSN_CR,EXCLSN_DR as Ref_EXCLSN_DR,INCLSN_CR as Ref_INCLSN_CR,INCLSN_DR as Ref_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('390303'))) )b On U.Accounting_Unit_Id = b.Accounting_Unit_Id Left Outer Join \n" +
	 		"(select accounting_Unit_Id, (DEBIT-CREDIT) as Withdrawal_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Withdrawal_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Withdrawal_Exclsn,(INCLSN_CR+INCLSN_DR)as Withdrawal_Inclsn,(DEBIT-CREDIT) as A_Withdrawal,EXCLSN_CR as Withdrawal_EXCLSN_CR,EXCLSN_DR as Withdrawal_EXCLSN_DR,INCLSN_CR as Withdrawal_INCLSN_CR,INCLSN_DR as Withdrawal_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('390305'))) )c On U.Accounting_Unit_Id = c.Accounting_Unit_Id Left Outer Join \n" +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Impreg_Credit_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Impreg_Credit_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Impreg_Credit_Exclsn,(INCLSN_CR-INCLSN_DR)as Impreg_Credit_Inclsn,(CREDIT-DEBIT) as A_Impreg_Credit,EXCLSN_CR as Impreg_Credit_EXCLSN_CR,EXCLSN_DR as Impreg_Credit_EXCLSN_DR,INCLSN_CR as Impreg_Credit_INCLSN_CR,INCLSN_DR as Impreg_Credit_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('391002'))) )d On U.Accounting_Unit_Id = d.Accounting_Unit_Id Left Outer Join \n" +
	 		" (select accounting_Unit_Id, (DEBIT-CREDIT) as Impreg_Debit_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Impreg_Debit_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Impreg_Debit_Exclsn,(INCLSN_CR+INCLSN_DR)as Impreg_Debit_Inclsn,(DEBIT-CREDIT) as A_Impreg_Debit,EXCLSN_CR as Impreg_Debit_EXCLSN_CR,EXCLSN_DR as Impreg_Debit_EXCLSN_DR,INCLSN_CR as Impreg_Debit_INCLSN_CR,INCLSN_DR as Impreg_Debit_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('391003'))) )e On U.Accounting_Unit_Id = e.Accounting_Unit_Id Left Outer Join \n" +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Imp2003_Credit_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Imp2003_Credit_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Imp2003_Credit_Exclsn,(INCLSN_CR-INCLSN_DR)as Imp2003_Credit_Inclsn,(CREDIT-DEBIT) as A_Imp2003_Credit,EXCLSN_CR as Imp2003_Credit_EXCLSN_CR,EXCLSN_DR as Imp2003_Credit_EXCLSN_DR,INCLSN_CR as Imp2003_Credit_INCLSN_CR,INCLSN_DR as Imp2003_Credit_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, \n" +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('391302'))) )f On U.Accounting_Unit_Id = f.Accounting_Unit_Id Left Outer Join \n" +
	 		"(select accounting_Unit_Id, (DEBIT-CREDIT) as Imp2003_Debit_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Imp2003_Debit_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Imp2003_Debit_Exclsn,(INCLSN_CR+INCLSN_DR)as Imp2003_Debit_Inclsn,(DEBIT-CREDIT) as A_Imp2003_Debit,EXCLSN_CR as Imp2003_Debit_EXCLSN_CR,EXCLSN_DR as Imp2003_Debit_EXCLSN_DR,INCLSN_CR as Imp2003_Debit_INCLSN_CR,INCLSN_DR as Imp2003_Debit_INCLSN_DR  from( \n" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, \n" +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" \n" +
	 		"And Account_Head_Code In('391303'))) )g On U.Accounting_Unit_Id = g.Accounting_Unit_Id Left Outer Join \n" +
	 		"( Select Accounting_Unit_Id,Decode(Current_Month_Debit,Null,0,Current_Month_Debit)as with_DA_Debit From Fas_Trial_Balance Where Cashbook_Year="+ac_year+" \n" +
	 		" And Cashbook_Month="+ac_month+" And Account_Head_Code In('391503') )Deb On U.Accounting_Unit_Id = Deb.Accounting_Unit_Id \n" +
	 				"" +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Decode(Sum(Sub_Amount),Null,0,Sum(Sub_Amount)) As Sub_Amount,decode(sum(arr_amount),null,0,sum(arr_amount)) As Arr_Amount, \n" +
	 		"Decode(Sum(Ref_Amount),Null,0,Sum(Ref_Amount)) AS ref_amount \n" +
	 		"From Hrm_Gpf_Subscriptionnew_temp  Where Ac_Month = "+ac_month+" And PROCESS_FLOW_ID='FR' And Ac_Year = "+ac_year+" Group By Accounting_Unit_Id ) Ss On U.Accounting_Unit_Id = Ss.Accounting_Unit_Id \n" +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT acc_unit_id, SUM(withdrwal_amount) AS withdrwal_amount FROM hrm_gpf_withdrawalnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" \n" +
	 		"GROUP BY acc_unit_id) W On U.Accounting_Unit_Id = W.Acc_Unit_Id \n" +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT accounting_unit_id, SUM(impound_amount) AS cr_impreg FROM hrm_gpf_impound_disbnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" \n" +
	 		"AND impound_type = 'ImpReg' AND type_trans = 'CR' GROUP BY accounting_unit_id) \n" +
	 		"D1 On U.Accounting_Unit_Id = D1.Accounting_Unit_Id \n" +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT accounting_unit_id, SUM(impound_amount) AS db_impreg FROM hrm_gpf_impound_disbnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" \n" +
	 		"AND impound_type = 'ImpReg' And Type_Trans = 'DB' GROUP BY accounting_unit_id) \n" +
	 		"D2 On U.Accounting_Unit_Id = D2.Accounting_Unit_Id \n" +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Sum(Impound_Amount) As Cr_Imp2003 From Hrm_Gpf_Impound_Disbnew Where Ac_Month = "+ac_month+" And Ac_Year = "+ac_year+" \n" +
	 		"And Impound_Type = 'Imp2003' And Type_Trans = 'CR' Group By Accounting_Unit_Id) \n" +
	 		"D3 On U.Accounting_Unit_Id = D3.Accounting_Unit_Id \n" +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Sum(Impound_Amount) As Db_Imp2003 From Hrm_Gpf_Impound_Disbnew Where Ac_Month = "+ac_month+" And Ac_Year = "+ac_year+" \n" +
	 		"AND impound_type = 'Imp2003' AND type_trans = 'DB' Group By Accounting_Unit_Id) \n" +
	 		"D4 On U.Accounting_Unit_Id = D4.Accounting_Unit_Id \n" +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id,decode(Validation,'N','NO','Y','YES') As Vali From Hrm_Gpf_Data_Validate Where Ac_Year="+ac_year+" And Ac_Month="+ac_month+") \n" +
	 		"Stat On U.Accounting_Unit_Id = Stat.Accounting_Unit_Id Order By U.Accounting_Unit_Id \n" ;
	 
	}
	else
	{
		MyQry="Select Distinct U.Accounting_Unit_Id,Accounting_Unit_Name,coalesce(Sub_Amount+Arr_Amount,0) As Sub_Asperform,coalesce(Sub_Trial,0)As Sub_Trial ,coalesce(Sub_Adj,0)As Sub_Adj,coalesce(Sub_Exclsn,0) As Sub_Exclsn,coalesce(Sub_Inclsn,0)As Sub_Inclsn," +
	 		" coalesce(Ref_Amount,0)As Ref_Amount_Asperform,coalesce(Ref_Trial,0)As Ref_Trial,coalesce(Ref_Adj,0)As Ref_Adj,coalesce(Ref_Exclsn,0)As Ref_Exclsn,coalesce(Ref_Inclsn,0) As Ref_Inclsn," +
	 		" coalesce(Withdrwal_Amount,0)As Withdrwal_Amount_Asperform,coalesce(Withdrawal_Trial,0)As Withdrawal_Trial,coalesce(Withdrawal_Adj,0)As Withdrawal_Adj,coalesce(With_Da_Debit,0) As With_Da_Debit,coalesce(Withdrawal_Exclsn,0) As Withdrawal_Exclsn,coalesce(Withdrawal_Inclsn,0) As Withdrawal_Inclsn," +
	 		"coalesce(Cr_Impreg,0)As Cr_Impreg_Asperform, coalesce(Impreg_Credit_Trial,0)As Impreg_Credit_Trial,coalesce(Impreg_Credit_Adj,0)As Impreg_Credit_Adj,coalesce(Impreg_Credit_Exclsn,0) As Impreg_Credit_Exclsn,coalesce(Impreg_Credit_Inclsn,0) As Impreg_Credit_Inclsn, " +
	 		"coalesce(Db_Impreg,0)As Db_Impreg_Asperform, coalesce(Impreg_Debit_Trial,0)As Impreg_Debit_Trial,coalesce(Impreg_Debit_Adj,0)As Impreg_Debit_Adj,coalesce(Impreg_Debit_Exclsn,0) As Impreg_Debit_Exclsn,coalesce(Impreg_Debit_Inclsn,0) As Impreg_Debit_Inclsn, " +
	 		"coalesce(Cr_Imp2003,0)As Cr_Imp2003_Asperform,coalesce(Imp2003_Credit_Trial,0)As Imp2003_Credit_Trial,coalesce(Imp2003_Credit_Adj,0)As Imp2003_Credit_Adj,coalesce(Imp2003_Credit_Exclsn,0) as Imp2003_Credit_Exclsn,coalesce(Imp2003_Credit_Inclsn,0) as Imp2003_Credit_Inclsn, " +
	 		"coalesce(Db_Imp2003,0)As Db_Imp2003_Asperform,coalesce(Imp2003_Debit_Trial,0)As Imp2003_Debit_Trial, " +
	 		"coalesce(Imp2003_Debit_Adj,0) As Imp2003_Debit_Adj,coalesce(Imp2003_Debit_Exclsn,0) as Imp2003_Debit_Exclsn,coalesce(Imp2003_Debit_Inclsn,0) as Imp2003_Debit_Inclsn,coalesce(Vali,'NO') As Status, " +
	 		"" +
	 		"coalesce(A_Sub,0) As A_Sub,coalesce(Sub_Exclsn_Cr,0) As Sub_Exclsn_Cr,coalesce(Sub_Exclsn_Dr,0) As Sub_Exclsn_Dr,coalesce(Sub_Inclsn_Cr,0) As Sub_Inclsn_Cr,coalesce(Sub_Inclsn_Dr,0) As Sub_Inclsn_Dr, " +
	 		"coalesce(A_Ref,0) As A_Ref,coalesce(Ref_Exclsn_Cr,0) As Ref_Exclsn_Cr,coalesce(Ref_Exclsn_Dr,0) As Ref_Exclsn_Dr,coalesce(Ref_Inclsn_Cr,0) As Ref_Inclsn_Cr,coalesce(Ref_Inclsn_Dr,0) As Ref_Inclsn_Dr, " +
	 		"coalesce(A_Withdrawal,0) As A_Withdrawal,coalesce(Withdrawal_Exclsn_Cr,0) As Withdrawal_Exclsn_Cr,coalesce(Withdrawal_Exclsn_Dr,0) As Withdrawal_Exclsn_Dr,coalesce(Withdrawal_Inclsn_Cr,0) As Withdrawal_Inclsn_Cr,coalesce(Withdrawal_Inclsn_Dr,0) As Withdrawal_Inclsn_Dr, " +
	 		"coalesce(A_Impreg_Credit,0) As A_Impreg_Credit,coalesce(Impreg_Credit_Exclsn_Cr,0) As Impreg_Credit_Exclsn_Cr,coalesce(Impreg_Credit_Exclsn_Dr,0) As Impreg_Credit_Exclsn_Dr,coalesce(Impreg_Credit_Inclsn_Cr,0) As Impreg_Credit_Inclsn_Cr,coalesce(Impreg_Credit_Inclsn_Dr,0) As Impreg_Credit_Inclsn_Dr, " +
	 		"coalesce(A_Impreg_Debit,0) As A_Impreg_Debit,coalesce(Impreg_Debit_Exclsn_Cr,0) As Impreg_Debit_Exclsn_Cr,coalesce(Impreg_Debit_Exclsn_Dr,0) As Impreg_Debit_Exclsn_Dr,coalesce(Impreg_Debit_Inclsn_Cr,0) As Impreg_Debit_Inclsn_Cr,coalesce(Impreg_Debit_Inclsn_Dr,0) As Impreg_Debit_Inclsn_Dr, " +
	 		"coalesce(A_Imp2003_Credit,0) As A_Imp2003_Credit,coalesce(Imp2003_Credit_Exclsn_Cr,0) As Imp2003_Credit_Exclsn_Cr,coalesce(Imp2003_Credit_Exclsn_Dr,0) As Imp2003_Credit_Exclsn_Dr,coalesce(Imp2003_Credit_Inclsn_Cr,0) As Imp2003_Credit_Inclsn_Cr,coalesce(Imp2003_Credit_Inclsn_Dr,0) As Imp2003_Credit_Inclsn_Dr, " +
	 		"coalesce(A_Imp2003_Debit,0) As A_Imp2003_Debit,coalesce(Imp2003_Debit_Exclsn_Cr,0) as Imp2003_Debit_Exclsn_Cr,coalesce(Imp2003_Debit_Exclsn_Dr,0) as Imp2003_Debit_Exclsn_Dr,coalesce(Imp2003_Debit_Inclsn_Cr,0) as Imp2003_Debit_Inclsn_Cr,coalesce(Imp2003_Debit_Inclsn_Dr,0) as Imp2003_Debit_Inclsn_Dr " +
	 		"" +
	 		"" +
	 		"from(SELECT fas.accounting_unit_id as accounting_unit_id,fas.accounting_unit_name as accounting_unit_name FROM fas_mst_acct_units fas,FAS_MST_ACCT_UNIT_OFFICES f WHERE fas.accounting_unit_id NOT IN(5,    6,    999) " +
	    " and f.accounting_unit_id=fas.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN (SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+")" +
	    "  and fas.ACCOUNTING_UNIT_OFFICE_ID in " +
        "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  " +
        "union " +
        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)  and to_char(date_of_formation,'MM')<=3  " +
        "union " +
        "select office_id from com_mst_offices where  date_of_formation is   null) and fas.accounting_unit_id in (select distinct accounting_unit_id  FROM fas_trial_balance \n"+
	         "   WHERE account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503)\n"+
	          "  AND (current_month_credit  <> 0 OR current_month_debit <> 0 ) and cashbook_year="+ac_year+" and cashbook_month="+ac_month+") ) U Left Outer Join " +
	 		" (select accounting_Unit_Id, coalesce((CREDIT-DEBIT),0) as Sub_Trial,coalesce((EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR,0) as Sub_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Sub_Exclsn,(INCLSN_CR-INCLSN_DR)as Sub_Inclsn,(CREDIT-DEBIT) as A_Sub,EXCLSN_CR as Sub_EXCLSN_CR,EXCLSN_DR as Sub_EXCLSN_DR,INCLSN_CR as Sub_INCLSN_CR,INCLSN_DR as Sub_INCLSN_DR from(" +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('390302'))) )T On U.Accounting_Unit_Id = T.Accounting_Unit_Id Left Outer Join " +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Ref_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Ref_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Ref_Exclsn,(INCLSN_CR-INCLSN_DR)as Ref_Inclsn,(CREDIT-DEBIT) as A_Ref,EXCLSN_CR as Ref_EXCLSN_CR,EXCLSN_DR as Ref_EXCLSN_DR,INCLSN_CR as Ref_INCLSN_CR,INCLSN_DR as Ref_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('390303'))) )b On U.Accounting_Unit_Id = b.Accounting_Unit_Id Left Outer Join " +
	 		"(select accounting_Unit_Id, (DEBIT-CREDIT) as Withdrawal_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Withdrawal_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Withdrawal_Exclsn,(INCLSN_CR+INCLSN_DR)as Withdrawal_Inclsn,(DEBIT-CREDIT) as A_Withdrawal,EXCLSN_CR as Withdrawal_EXCLSN_CR,EXCLSN_DR as Withdrawal_EXCLSN_DR,INCLSN_CR as Withdrawal_INCLSN_CR,INCLSN_DR as Withdrawal_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('390305'))) )c On U.Accounting_Unit_Id = c.Accounting_Unit_Id Left Outer Join " +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Impreg_Credit_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Impreg_Credit_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Impreg_Credit_Exclsn,(INCLSN_CR-INCLSN_DR)as Impreg_Credit_Inclsn,(CREDIT-DEBIT) as A_Impreg_Credit,EXCLSN_CR as Impreg_Credit_EXCLSN_CR,EXCLSN_DR as Impreg_Credit_EXCLSN_DR,INCLSN_CR as Impreg_Credit_INCLSN_CR,INCLSN_DR as Impreg_Credit_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('391002'))) )d On U.Accounting_Unit_Id = d.Accounting_Unit_Id Left Outer Join " +
	 		" (select accounting_Unit_Id, (DEBIT-CREDIT) as Impreg_Debit_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Impreg_Debit_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Impreg_Debit_Exclsn,(INCLSN_CR+INCLSN_DR)as Impreg_Debit_Inclsn,(DEBIT-CREDIT) as A_Impreg_Debit,EXCLSN_CR as Impreg_Debit_EXCLSN_CR,EXCLSN_DR as Impreg_Debit_EXCLSN_DR,INCLSN_CR as Impreg_Debit_INCLSN_CR,INCLSN_DR as Impreg_Debit_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('391003'))) )e On U.Accounting_Unit_Id = e.Accounting_Unit_Id Left Outer Join " +
	 		"(select accounting_Unit_Id, (CREDIT-DEBIT) as Imp2003_Credit_Trial,(EXCLSN_CR+EXCLSN_DR)+INCLSN_CR-INCLSN_DR as Imp2003_Credit_Adj,(((CREDIT-DEBIT)-EXCLSN_CR)+EXCLSN_DR) as Imp2003_Credit_Exclsn,(INCLSN_CR-INCLSN_DR)as Imp2003_Credit_Inclsn,(CREDIT-DEBIT) as A_Imp2003_Credit,EXCLSN_CR as Imp2003_Credit_EXCLSN_CR,EXCLSN_DR as Imp2003_Credit_EXCLSN_DR,INCLSN_CR as Imp2003_Credit_INCLSN_CR,INCLSN_DR as Imp2003_Credit_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, " +
	 		"coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('391302'))) )f On U.Accounting_Unit_Id = f.Accounting_Unit_Id Left Outer Join " +
	 		"(select accounting_Unit_Id, (DEBIT-CREDIT) as Imp2003_Debit_Trial,(EXCLSN_CR-EXCLSN_DR)+INCLSN_CR+INCLSN_DR as Imp2003_Debit_Adj,((DEBIT-CREDIT)+EXCLSN_CR-EXCLSN_DR) as Imp2003_Debit_Exclsn,(INCLSN_CR+INCLSN_DR)as Imp2003_Debit_Inclsn,(DEBIT-CREDIT) as A_Imp2003_Debit,EXCLSN_CR as Imp2003_Debit_EXCLSN_CR,EXCLSN_DR as Imp2003_Debit_EXCLSN_DR,INCLSN_CR as Imp2003_Debit_INCLSN_CR,INCLSN_DR as Imp2003_Debit_INCLSN_DR  from( " +
	 		"(Select Accounting_Unit_Id, coalesce(Total_Credit_As_Per_Tb,0) As Credit,coalesce(Total_Debit_As_Per_Tb,0) As Debit, coalesce(Total_Exclsn_Cr,0) As Exclsn_Cr,coalesce(Total_Exclsn_Dr,0) As Exclsn_Dr,coalesce(Total_Inclsn_Cr,0) As Inclsn_Cr, " +
	 		"coalesce(Total_Inclsn_Dr,0) As Inclsn_Dr From Hrm_Gpf_Tb_With_Excl_Incl_View Where Cashbook_Year="+ac_year+" And Cashbook_Month="+ac_month+" " +
	 		"And Account_Head_Code In('391303'))) )g On U.Accounting_Unit_Id = g.Accounting_Unit_Id Left Outer Join " +
	 		"( Select Accounting_Unit_Id,Decode(Current_Month_Debit,Null,0,Current_Month_Debit)as with_DA_Debit From Fas_Trial_Balance Where Cashbook_Year="+ac_year+" " +
	 		" And Cashbook_Month="+ac_month+" And Account_Head_Code In('391503') )Deb On U.Accounting_Unit_Id = Deb.Accounting_Unit_Id " +
	 			""+
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Decode(Sum(Sub_Amount),Null,0,Sum(Sub_Amount)) As Sub_Amount,decode(sum(arr_amount),null,0,sum(arr_amount)) As Arr_Amount, " +
	 		"Decode(Sum(Ref_Amount),Null,0,Sum(Ref_Amount)) AS ref_amount " +
	 		"From Hrm_Gpf_Subscriptionnew_temp Where Ac_Month = "+ac_month+" And PROCESS_FLOW_ID='FR' And Ac_Year = "+ac_year+" Group By Accounting_Unit_Id ) Ss On U.Accounting_Unit_Id = Ss.Accounting_Unit_Id " +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT acc_unit_id, SUM(withdrwal_amount) AS withdrwal_amount FROM hrm_gpf_withdrawalnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" " +
	 		"GROUP BY acc_unit_id) W On U.Accounting_Unit_Id = W.Acc_Unit_Id " +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT accounting_unit_id, SUM(impound_amount) AS cr_impreg FROM hrm_gpf_impound_disbnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" " +
	 		"AND impound_type = 'ImpReg' AND type_trans = 'CR' GROUP BY accounting_unit_id) " +
	 		"D1 On U.Accounting_Unit_Id = D1.Accounting_Unit_Id " +
	 		"LEFT OUTER JOIN " +
	 		"(SELECT accounting_unit_id, SUM(impound_amount) AS db_impreg FROM hrm_gpf_impound_disbnew WHERE ac_month = "+ac_month+" AND ac_year = "+ac_year+" " +
	 		"AND impound_type = 'ImpReg' And Type_Trans = 'DB' GROUP BY accounting_unit_id) " +
	 		"D2 On U.Accounting_Unit_Id = D2.Accounting_Unit_Id " +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Sum(Impound_Amount) As Cr_Imp2003 From Hrm_Gpf_Impound_Disbnew Where Ac_Month = "+ac_month+" And Ac_Year = "+ac_year+" " +
	 		"And Impound_Type = 'Imp2003' And Type_Trans = 'CR' Group By Accounting_Unit_Id) " +
	 		"D3 On U.Accounting_Unit_Id = D3.Accounting_Unit_Id " +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id, Sum(Impound_Amount) As Db_Imp2003 From Hrm_Gpf_Impound_Disbnew Where Ac_Month = "+ac_month+" And Ac_Year = "+ac_year+" " +
	 		"AND impound_type = 'Imp2003' AND type_trans = 'DB' Group By Accounting_Unit_Id) " +
	 		"D4 On U.Accounting_Unit_Id = D4.Accounting_Unit_Id " +
	 		"Left Outer Join " +
	 		"(Select Accounting_Unit_Id,decode(Validation,'N','NO','Y','YES') As Vali From Hrm_Gpf_Data_Validate Where Ac_Year="+ac_year+" And Ac_Month="+ac_month+") " +
	 		"Stat On U.Accounting_Unit_Id = Stat.Accounting_Unit_Id Order By U.Accounting_Unit_Id ";
		/*
		 * +
	 		"" +
	 		"" +
	 		"" +
	 		"" +
	 		"" +
	 		"" +
	 		"SELECT DISTINCT aa.*,\n" + 
	    "decode(vali,null,'NO','YES') AS status\n" + 
	    "FROM\n" + 
	    "  (SELECT u.accounting_unit_id,\n" + 
	    "     u.accounting_unit_name,\n" + 
	    "     coalesce(t.sub_amount,    0),\n" + 
	    "     coalesce(t.arr_amount,    0),\n" + 
	    "     coalesce((tb1.subarr_trial),    0) as subarr_trial,\n" + 
	    "     coalesce((t.ref_amount),    0),\n" + 
	    "     coalesce((refund_trial),    0) as refund_trial,\n" + 
	    "     coalesce(w.withdrwal_amount,    0),\n" + 
	    "     coalesce((withdrawal_trial),    0) as withdrawal_trial,\n" + 
	    "     coalesce((d1.cr_impreg),    0),\n" + 
	    "     coalesce((impreg_cr_trial),    0) as impreg_cr_trial,\n" + 
	    "     coalesce((d2.db_impreg),    0),\n" + 
	    "     coalesce((impreg_db_trial),    0)as impreg_db_trial,\n" + 
	    "     coalesce((d3.cr_imp2003),    0),\n" + 
	    "     coalesce((imp2003_cr_trial),    0) as imp2003_cr_trial,\n" + 
	    "     coalesce((d4.db_imp2003),    0),\n" + 
	    "     coalesce((imp2003_db_trial),    0)as imp2003_db_trial\n" + 
	    "   FROM\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       accounting_unit_name\n" + 
	    "     FROM fas_mst_acct_units,com_mst_offices cmo \n" + 
	    "     WHERE accounting_unit_id NOT IN(5,    6,    999) " +
	    "  and cmo.office_id in " +
        "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  " +
        "union " +
        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)  and to_char(date_of_formation,'MM')<=3  " +
        "union " +
        "select office_id from com_mst_offices where  date_of_formation is   null) " +
	    ")\n" + 
	    "  u LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(sub_amount) AS\n" + 
	    "    sub_amount,\n" + 
	    "       SUM(arr_amount) AS\n" + 
	    "    arr_amount,\n" + 
	    "       SUM(ref_amount) AS\n" + 
	    "    ref_amount\n" + 
	    "     FROM hrm_gpf_subscriptionnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  t ON u.accounting_unit_id = t.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT acc_unit_id,\n" + 
	    "       SUM(withdrwal_amount) AS\n" + 
	    "    withdrwal_amount\n" + 
	    "     FROM hrm_gpf_withdrawalnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     GROUP BY acc_unit_id)\n" + 
	    "  w ON u.accounting_unit_id = w.acc_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    cr_impreg\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'ImpReg'\n" + 
	    "     AND type_trans = 'CR'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d1 ON u.accounting_unit_id = d1.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    db_impreg\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'ImpReg'\n" + 
	    "     AND type_trans = 'DB'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d2 ON u.accounting_unit_id = d2.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    cr_imp2003\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'Imp2003'\n" + 
	    "     AND type_trans = 'CR'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d3 ON u.accounting_unit_id = d3.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    db_imp2003\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'Imp2003'\n" + 
	    "     AND type_trans = 'DB'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d4 ON u.accounting_unit_id = d4.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS subarr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390302)\n" + 
	    "  tb1 ON u.accounting_unit_id = tb1.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS refund_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390303)\n" + 
	    "  tb2 ON u.accounting_unit_id = tb2.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS withdrawal_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390305)\n" + 
	    "  tb3 ON u.accounting_unit_id = tb3.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS impreg_cr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391002)\n" + 
	    "  tb4 ON u.accounting_unit_id = tb4.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS impreg_db_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391003)\n" + 
	    "  tb5 ON u.accounting_unit_id = tb5.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS imp2003_cr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391302)\n" + 
	    "  tb6 ON u.accounting_unit_id = tb6.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS imp2003_db_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391303)\n" + 
	    "  tb7 ON u.accounting_unit_id = tb7.accounting_unit_id\n" + 
	    "   GROUP BY u.accounting_unit_id,\n" + 
	    "     u.accounting_unit_name,\n" + 
	    "     subarr_trial,\n" + 
	    "     refund_trial,\n" + 
	    "     withdrawal_trial,\n" + 
	    "     impreg_cr_trial,\n" + 
	    "     sub_amount,\n" + 
	    "     impreg_db_trial,\n" + 
	    "     imp2003_cr_trial,\n" + 
	    "     imp2003_db_trial,\n" + 
	    "     arr_amount,\n" + 
	    "     ref_amount,\n" + 
	    "     withdrwal_amount,\n" + 
	    "     cr_impreg,\n" + 
	    "     db_impreg,\n" + 
	    "     cr_imp2003,\n" + 
	    "     db_imp2003)\n" + 
	    "aa LEFT\n" + 
	    "OUTER JOIN\n" + 
	    "  (select accounting_unit_id,VALIDATION as vali from HRM_GPF_DATA_VALIDATE where AC_YEAR="+ac_year+" and AC_MONTH="+ac_month+")\n" + 
	    "stat ON aa.accounting_unit_id = stat.accounting_unit_id\n" + 
	    "ORDER BY aa.accounting_unit_id"
		 * 
		 * 
		 * 
		 * 
		 * " +
				"" +
				"" +
				"" +
				"SELECT DISTINCT aa.*,\n" + 
	    "decode(vali,null,'NO','YES') AS status\n" + 
	    "FROM\n" + 
	    "  (SELECT u.accounting_unit_id,\n" + 
	    "     u.accounting_unit_name,\n" + 
	    "     coalesce(t.sub_amount,    0),\n" + 
	    "     coalesce(t.arr_amount,    0),\n" + 
	    "     coalesce((tb1.subarr_trial),    0) as subarr_trial,\n" + 
	    "     coalesce((t.ref_amount),    0),\n" + 
	    "     coalesce((refund_trial),    0) as refund_trial,\n" + 
	    "     coalesce(w.withdrwal_amount,    0),\n" + 
	    "     coalesce((withdrawal_trial),    0) as withdrawal_trial,\n" + 
	    "     coalesce((d1.cr_impreg),    0),\n" + 
	    "     coalesce((impreg_cr_trial),    0) as impreg_cr_trial,\n" + 
	    "     coalesce((d2.db_impreg),    0),\n" + 
	    "     coalesce((impreg_db_trial),    0)as impreg_db_trial,\n" + 
	    "     coalesce((d3.cr_imp2003),    0),\n" + 
	    "     coalesce((imp2003_cr_trial),    0) as imp2003_cr_trial,\n" + 
	    "     coalesce((d4.db_imp2003),    0),\n" + 
	    "     coalesce((imp2003_db_trial),    0)as imp2003_db_trial\n" + 
	    "   FROM\n" + 
	    "    (SELECT fas.accounting_unit_id,fas.accounting_unit_name FROM fas_mst_acct_units fas,FAS_MST_ACCT_UNIT_OFFICES f ,com_mst_offices cmo WHERE fas.accounting_unit_id NOT IN(5,    6,    999) " +
	    " and f.accounting_unit_id=fas.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN (SELECT office_id FROM COM_OFFICE_CONTROL WHERE CONTROLLING_OFFICE_ID="+office_id+" OR office_id="+office_id+")" +
	    "  and cmo.office_id in " +
        "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  " +
        "union " +
        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)  and to_char(date_of_formation,'MM')<=3  " +
        "union " +
        "select office_id from com_mst_offices where  date_of_formation is   null) " +
	    		" )\n" +
	    "  u LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(sub_amount) AS\n" + 
	    "    sub_amount,\n" + 
	    "       SUM(arr_amount) AS\n" + 
	    "    arr_amount,\n" + 
	    "       SUM(ref_amount) AS\n" + 
	    "    ref_amount\n" + 
	    "     FROM hrm_gpf_subscriptionnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  t ON u.accounting_unit_id = t.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT acc_unit_id,\n" + 
	    "       SUM(withdrwal_amount) AS\n" + 
	    "    withdrwal_amount\n" + 
	    "     FROM hrm_gpf_withdrawalnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     GROUP BY acc_unit_id)\n" + 
	    "  w ON u.accounting_unit_id = w.acc_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    cr_impreg\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'ImpReg'\n" + 
	    "     AND type_trans = 'CR'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d1 ON u.accounting_unit_id = d1.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    db_impreg\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'ImpReg'\n" + 
	    "     AND type_trans = 'DB'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d2 ON u.accounting_unit_id = d2.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    cr_imp2003\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'Imp2003'\n" + 
	    "     AND type_trans = 'CR'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d3 ON u.accounting_unit_id = d3.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       SUM(impound_amount) AS\n" + 
	    "    db_imp2003\n" + 
	    "     FROM hrm_gpf_impound_disbnew\n" + 
	    "     WHERE ac_month = "+ac_month+"\n" + 
	    "     AND ac_year = "+ac_year+"\n" + 
	    "     AND impound_type = 'Imp2003'\n" + 
	    "     AND type_trans = 'DB'\n" + 
	    "     GROUP BY accounting_unit_id)\n" + 
	    "  d4 ON u.accounting_unit_id = d4.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS subarr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390302)\n" + 
	    "  tb1 ON u.accounting_unit_id = tb1.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS refund_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390303)\n" + 
	    "  tb2 ON u.accounting_unit_id = tb2.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS withdrawal_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 390305)\n" + 
	    "  tb3 ON u.accounting_unit_id = tb3.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS impreg_cr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391002)\n" + 
	    "  tb4 ON u.accounting_unit_id = tb4.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS impreg_db_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391003)\n" + 
	    "  tb5 ON u.accounting_unit_id = tb5.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_credit AS imp2003_cr_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391302)\n" + 
	    "  tb6 ON u.accounting_unit_id = tb6.accounting_unit_id LEFT\n" + 
	    "   OUTER JOIN\n" + 
	    "    (SELECT accounting_unit_id,\n" + 
	    "       current_month_debit AS imp2003_db_trial\n" + 
	    "     FROM fas_trial_balance\n" + 
	    "     WHERE cashbook_month = "+ac_month+"\n" + 
	    "     AND cashbook_year = "+ac_year+"\n" + 
	    "     AND account_head_code = 391303)\n" + 
	    "  tb7 ON u.accounting_unit_id = tb7.accounting_unit_id\n" + 
	    "   GROUP BY u.accounting_unit_id,\n" + 
	    "     u.accounting_unit_name,\n" + 
	    "     subarr_trial,\n" + 
	    "     refund_trial,\n" + 
	    "     withdrawal_trial,\n" + 
	    "     impreg_cr_trial,\n" + 
	    "     sub_amount,\n" + 
	    "     impreg_db_trial,\n" + 
	    "     imp2003_cr_trial,\n" + 
	    "     imp2003_db_trial,\n" + 
	    "     arr_amount,\n" + 
	    "     ref_amount,\n" + 
	    "     withdrwal_amount,\n" + 
	    "     cr_impreg,\n" + 
	    "     db_impreg,\n" + 
	    "     cr_imp2003,\n" + 
	    "     db_imp2003)\n" + 
	    "aa LEFT\n" + 
	    "OUTER JOIN\n" + 
	    "  (select accounting_unit_id,VALIDATION as vali from HRM_GPF_DATA_VALIDATE where AC_YEAR="+ac_year+" and AC_MONTH="+ac_month+")\n" + 
	    "stat ON aa.accounting_unit_id = stat.accounting_unit_id\n" + 
	    "ORDER BY aa.accounting_unit_id
		 */
	}
	 
	 
       // System.out.println(MyQry);
	JRDesignQuery query=new JRDesignQuery();
	query.setText(MyQry);
	jasperDesign.setQuery(query);
	
	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	
	//
	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
	OutputStream os=response.getOutputStream();
	//ByteOutputStream bout=new ByteOutputStream();
        ByteArrayOutputStream bout=new ByteArrayOutputStream();
      
	//response.setContentType("application/vnd.ms-excel");
	if(output.equalsIgnoreCase("pdf"))
	{
	response.setContentType("application/pdf");
	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Transaction_Status.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Transaction_Status.xls\"");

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
		/*response.setContentType("text/html");
		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.html\"");
        JRHtmlExporter exporter = new JRHtmlExporter();
        
        exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
        exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
       exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
        exporter.exportReport();
		    byte[] buf=bout.toByteArray();
		    os.write(buf);
      //  byte[] buf=bout.getBytes();
	//	os.write(buf);
		//os.write(JasperManager.p(jasperPrint)); */
		 response.setContentType("text/html");
		 response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.html\"");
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
	
	
	/*//Code used for Excel report
	*/
	//;
	
	//os.write(Jaspe)
	//os.write(buf);
	
	os.close();
	
//	System.out.println("Written print");
	//JasperViewer.viewReport(jasperPrint);
	//JasperManager.printReportToPdfFile(jasperPrint, "C:\\sample.pdf");
	//System.out.println("jasp compltd");
	 // request.setAttribute("res", "res");
	 // response.sendRedirect(request.getContextPath()+"/org/HR/HR1/EmployeeMaster/Reports/jsps/GPF_Transaction_Status.jsp");
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	request.setAttribute("res", "res");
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
