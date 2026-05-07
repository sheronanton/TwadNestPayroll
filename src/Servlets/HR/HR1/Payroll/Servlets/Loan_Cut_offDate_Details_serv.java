package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

public class Loan_Cut_offDate_Details_serv extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection=null;
    private Statement statement=null;    
    private ResultSet results3=null;
    private PreparedStatement ps=null;
   
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
        
        
        /**
         * Variables Declaration 
         */
        String strCommand = "",sql,refno="",cmbLoantypecode="",refdate="",loancode="",remark="";
		String cod; 
        String xml="";	
        int bal_recov=0,total_no_instal=0;
        int count=0,loan_amount=0,txtInsamount1,empId,txtInsamount2,txtInsamount3,txtMonthsperiod1,
			txtMonthsperiod2,txtOffId,txtRecovery_year,recovery_last_month,txtInstalmentno,
			txtMonthsperiod3,recovery_start_month,txtInstalmentyear;
      
        
        /**
         * Set Content Type
         */
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();    
        response.setHeader("Cache-Control","no-cache");
        
        
        /**
         * Session Checking 
         */
        HttpSession session=request.getSession(false);
        try
        {            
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
        try{
        	LoadDriver driver=new LoadDriver();
        	connection=driver.getConnection();
                    
        }
        catch(Exception e){
        	System.out.println("Exception in opening connection :"+e); 
        }
        
        	CommonModel cm=new CommonModel();
        	
       
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        
        
        /**
         * Command Parameter 
         */
        try
        {
          strCommand = request.getParameter("command");      
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try 
		{
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println("Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	System.out.println("Enter1 servlet");
        	try
        	{
        		
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
            	cmbLoantypecode=request.getParameter("cmbLoantypecode")!=null?request.getParameter("cmbLoantypecode"):"";
            	
            	loancode=request.getParameter("cmbLoantypedesc")!=null?request.getParameter("cmbLoantypedesc"):""; 
            	sql="select Loan_code,loan_desc from hrm_lnadv_loans_mst where loan_code='"+loancode+"'";
                System.out.println(sql);
         		Statement st2 = connection.createStatement();
         		
         		ResultSet result2 = st2.executeQuery(sql);
         	
         	    String type1="";
         		if(result2.next()) 
         		{
         			
         			type1=result2.getString("Loan_code");
         		}
            	
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");
            	cod=request.getParameter("cod")!=null?request.getParameter("cod"):""; 
           Date mm=cm.date_convertion(cod);
            	sql="select ELEMENT_SUB_TYPE from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID='"+cmbLoantypecode+"'";
            	String sql2="select LOAN_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where PAY_ELEMENT_CODE='"+cmbLoantypecode+"'";
                System.out.println(sql);
         		Statement st1 = connection.createStatement();
         		Statement st12 = connection.createStatement();
         		ResultSet result1 = st1.executeQuery(sql);
         		ResultSet result12 = st12.executeQuery(sql2);
         	    String type="",detect_code="";
         		if(result1.next()) 
         		{
         			
         			type=result1.getString("ELEMENT_SUB_TYPE");
         		}
         		if(result12.next()) 
         		{
         			
         			detect_code=result12.getString("LOAN_CODE");
         		}
         	         String tep=request.getParameter("txtInsamount1");
         	         if(tep=="")
         	         {
         	        	txtInsamount1=0;
         	         }else
         	         {
         	        	txtInsamount1=Integer.parseInt(tep); 
         	         }
         		
         		String per1=request.getParameter("txtMonthsperiod1");
         		if(per1=="")
         		{
         			txtMonthsperiod1=0;
         		}else
         		{
         			txtMonthsperiod1=Integer.parseInt(per1);  
         		}
            	
            	String tep1=request.getParameter("txtInsamount2");
            	if(tep1=="")
            	{
            		txtInsamount2=0;
            	}else
            	{
            		txtInsamount2=Integer.parseInt(tep1);  
            	}
            	String per2=request.getParameter("txtMonthsperiod2");
            	if(per2=="")
            	{
            		txtMonthsperiod2=0;
            	}else
            	{
            		txtMonthsperiod2=Integer.parseInt(per2);  
            	}
            	String amt3=request.getParameter("txtInsamount3");
            	if(amt3=="")
            	{
            		txtInsamount3=0;
            	}else
            	{
            		txtInsamount3=Integer.parseInt(amt3);  
            	}
            	String per3=request.getParameter("txtMonthsperiod3");
            	if(per3=="")
            	{
            		txtMonthsperiod3=0;
            	}else
            	{
            		txtMonthsperiod3=Integer.parseInt(per3);  
            	}
            	

            	txtRecovery_year=Integer.parseInt(request.getParameter("txtRecovery_year"));  
            	recovery_start_month=Integer.parseInt(request.getParameter("recovery_start_month")); 
				
				txtInstalmentno=Integer.parseInt(request.getParameter("txtInstalmentno"));  
            	txtInstalmentyear=Integer.parseInt(request.getParameter("txtInstalmentyear")); 
				recovery_last_month=Integer.parseInt(request.getParameter("recovery_last_month")!=null?(request.getParameter("recovery_last_month")):" "); 
				remark=request.getParameter("remark"); 
				bal_recov=Integer.parseInt(request.getParameter("bal_recov")); 
				total_no_instal=Integer.parseInt(request.getParameter("tot_no_instal")!=null?(request.getParameter("tot_no_instal")):" "); 
            	
        	/*sql="insert into HRM_PAY_EMP_LOAN_CUTOFF_MST (EMPLOYEE_ID,OFFICE_ID,CUTOFF_DATE,DEDUCTION_CODE," +
        			"INSTALMENT1_AMOUNT,INSTALMENT1_PERIOD_IN_MTHS,INSTALMENT2_AMOUNT,INSTALMENT2_PEROD_IN_MTHS,INSTALMENT3_AMOUNT," +
        			"INSTALMENT3_PERIOD_IN_MTHS,RECOVERY_STARTING_YEAR,RECOVERY_STARTING_MONTH,LAST_RECOVERED_INST_NO,LAST_RECOVERED_YEAR,LAST_RECOVERED_MONTH,UPDATED_BY_USER_ID,UPDATED_DATE," +
        			"PROCESS_FLOW_ID)" +
        			"values(?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";*/
				//if(type.equalsIgnoreCase("RCP"))
         		//{
				Date nm = null;
				try
				{
         			refno=request.getParameter("refno")!=null?request.getParameter("refno"):"";  
                	refdate=request.getParameter("refdate")!=null?request.getParameter("refdate"):"";            		
                	loan_amount=Integer.parseInt(request.getParameter("loan_amount")!=null?request.getParameter("loan_amount"):"");
                	 nm=cm.date_convertion(refdate);
				}
				catch(Exception e)
				{
					e.getMessage();
					refno="";
					refdate="";
					loan_amount=0;
				}
                	sql="INSERT " +
                	"INTO " +
                	"  HRM_LNADV_EMP_LOAN_CUTOFF_MST " +
                	"  ( " +
                	"    EMPLOYEE_ID, " +
                	"    OFFICE_ID, " +
                	"    DEDUCTION_CODE, " +
                	"    CUTOFF_DATE, " +
                	"    SANC_PROC_NO, " +
                	"    SANC_PROC_DATE, " +
                	"    LOAN_CODE , " +
                	"    LOAN_AMOUNT , " +
                	"    TOTAL_INSTALMENTS , " +
                	"    RECOVERY_STARTING_YEAR , " +
                	"    RECOVERY_STARTING_MONTH , " +
                	"    LAST_RECOVERED_INST_NO , " +
                	"    LAST_RECOVERED_YEAR , " +
                	"    LAST_RECOVERED_MONTH , " +
                	"    RECOVD_INST1_AMOUNT , " +
                	"    RECOVD_INST1_PERIOD_MTHS , " +
                	"    RECOVD_INST2_AMOUNT , " +
                	"    RECOVD_INST2_PERIOD_MTHS , " +
                	"    RECOVD_INST3_AMOUNT , " +
                	"    RECOVD_INST3_PERIOD_MTHS , " +
                	"    BAL_AMT_TOBE_RECOVERED , " +
                	"    UPDATED_BY_USER_ID , " +
                	"    UPDATED_DATE , " +
                	"    PROCESS_FLOW_ID , " +
                	"    REMARKS " +
                	"  ) " +
                	"  VALUES " +
                	"  ( " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"   ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	"    ?, " +
                	
                	"    clock_timestamp(), " +
                	"    'CR', " +
                	"    ? " +
                	"  )";
                
				PreparedStatement st = connection.prepareStatement(sql);
				st.setInt(1, empId);
				st.setInt(2, txtOffId);
				st.setString(3, cmbLoantypecode);
				st.setDate(4, mm);

				st.setString(5, refno);
				st.setDate(6, nm);
				st.setString(7, detect_code);
				st.setInt(8, loan_amount);
				st.setInt(9, total_no_instal);
				st.setInt(10, txtRecovery_year);
				st.setInt(11, recovery_start_month);
				st.setInt(12, txtInstalmentno);
				st.setInt(13, txtInstalmentyear);
				st.setInt(14, recovery_last_month);
				st.setInt(15, txtInsamount1);
				st.setInt(16, txtMonthsperiod1);
				st.setInt(17, txtInsamount2);
				st.setInt(18, txtMonthsperiod2);
				st.setInt(19, txtInsamount3);
				st.setInt(20, txtMonthsperiod3);
				st.setInt(21, bal_recov);
				st.setString(22, updatedby);
				st.setString(23, remark);
                		
                		System.out.println(st);
            			
            		
            	
            		
            		
            		
            	
            		
            		
            		st.executeQuery();
            		 st.close();
        		
            	
				
        		
        System.out.println("dd"+sql);
	
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
			xml=xml+"</response>";
         }  
        	
        	catch(Exception e)
        	{
        		e.printStackTrace();
        		
        	}
        	
        }
        else  if(strCommand.equalsIgnoreCase("existingloan"))
        {
        	try{
        		
        		xml="";
        		System.out.println("enter existingloan");
        		 response.setContentType("text/xml");
        		 String lon_types=request.getParameter("codddd");
        			empId = Integer.parseInt(request.getParameter("txtEmployeeid")!=null?request.getParameter("txtEmployeeid"):"");
        			//cmbLoantypecode=request.getParameter("cmbLoantypecode")!=null?request.getParameter("cmbLoantypecode"):"";
        	        Statement st = connection.createStatement();
        sql="SELECT aa.pay_element_id, " +
        "  aa.pay_element_name " +
        "FROM " +
        "  (SELECT * " +
        "  FROM hrm_pay_elements_mst " +
        "  WHERE PAY_ELEMENT_ID IN " +
        "    (SELECT DEDUCTION_CODE " +
        "    FROM HRM_LNADV_EMP_LOAN_CUTOFF_MST " +
        "    WHERE employee_id='"+empId+"' " +
        "    ) " +
        "  )aa " +
        "INNER JOIN " +
        "  (SELECT * FROM hrm_lnadv_payelement_link_mst WHERE loan_code='"+lon_types+"' " +
        "  )bb " +
        "ON bb.pay_element_code=aa.pay_element_id"
 ;
   //System.out.println("getquery"+sql);
        ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
    //xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		while (result.next()) 
		{
			
			xml=xml+"<loan_code>"+result.getString("pay_element_id")+"</loan_code>";
			xml=xml+"<LOAN_DESC>"+result.getString("pay_element_name")+"</LOAN_DESC>";
			
			
		}
		System.out.println(sql);
		xml=xml+"</response>";
		System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		e.printStackTrace();
        		xml="<response> <flag>failure</flag> </response>";
			}

        }
        else  if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        			empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");
        			cmbLoantypecode=request.getParameter("loan_type_id")!=null?request.getParameter("loan_type_id"):"";
        	        Statement st = connection.createStatement();
        sql="SELECT TO_CHAR(aa.CUTOFF_DATE,'DD/MM/YYYY') AS cut_off, " +
        "  aa.SANC_PROC_NO, " +
        "  TO_CHAR(aa.SANC_PROC_DATE,'DD/MM/YYYY') AS SANC_PROC_DATE, " +
        "  aa.LOAN_AMOUNT, " +
        "  aa.TOTAL_INSTALMENTS, " +
        "  RECOVERY_STARTING_MONTH , " +
        "  RECOVERY_STARTING_YEAR, " +
        "  aa.LAST_RECOVERED_INST_NO, " +
        "  aa.LAST_RECOVERED_MONTH , " +
        "  aa.LAST_RECOVERED_YEAR, " +
        "  aa.RECOVD_INST1_AMOUNT, " +
        "  aa.RECOVD_INST1_PERIOD_MTHS, " +
        "  aa.RECOVD_INST2_AMOUNT, " +
        "  aa.RECOVD_INST2_PERIOD_MTHS, " +
        "  aa.RECOVD_INST3_AMOUNT, " +
        "  aa.RECOVD_INST3_PERIOD_MTHS, " +
        "  aa.BAL_AMT_TOBE_RECOVERED, " +
        "  aa.REMARKS, " +
        "  aa.PROCESS_FLOW_ID " +
        "FROM " +
        "  (SELECT DEDUCTION_CODE, " +
        "    CUTOFF_DATE, " +
        "    SANC_PROC_NO, " +
        "    SANC_PROC_DATE, " +
        "    LOAN_CODE, " +
        "    LOAN_AMOUNT, " +
        "    TOTAL_INSTALMENTS, " +
        "    RECOVERY_STARTING_MONTH , " +
        "    RECOVERY_STARTING_YEAR, " +
        "    LAST_RECOVERED_INST_NO, " +
        "    LAST_RECOVERED_MONTH, " +
        "    LAST_RECOVERED_YEAR, " +
        "    RECOVD_INST1_AMOUNT, " +
        "    RECOVD_INST1_PERIOD_MTHS, " +
        "    RECOVD_INST2_AMOUNT, " +
        "    RECOVD_INST2_PERIOD_MTHS, " +
        "    RECOVD_INST3_AMOUNT, " +
        "    RECOVD_INST3_PERIOD_MTHS, " +
        "    BAL_AMT_TOBE_RECOVERED, " +
        "    REMARKS, " +
        "    PROCESS_FLOW_ID " +
        "  FROM HRM_LNADV_EMP_LOAN_CUTOFF_MST " +
        "  WHERE employee_id ='"+empId+"' " +
        "  AND DEDUCTION_CODE='"+cmbLoantypecode+"' " +
        "  )aa " +
        "LEFT OUTER JOIN " +
        "  (SELECT loan_code,pay_element_code FROM hrm_lnadv_payelement_link_mst " +
        "  )bb " +
        "ON aa.DEDUCTION_CODE=bb.pay_element_code " +
        "LEFT OUTER JOIN " +
        "  (SELECT * FROM HRM_LNADV_LOANS_MST " +
        "  )cc " +
        "ON bb.loan_code=cc.loan_code"  ;
   //System.out.println("getquery"+sql);
        ResultSet result = st.executeQuery(sql);
		xml=xml+"<response>";
		
    //xml=xml+"<command>Get</command>";
		 xml=xml+"<flag>success</flag>";
		
		while (result.next()) 
		{
			
			xml=xml+"<cut_off>"+result.getString("cut_off")+"</cut_off>";
			xml=xml+"<SANC_PROC_NO>"+result.getString("SANC_PROC_NO")+"</SANC_PROC_NO>";
			xml=xml+"<SANC_PROC_DATE>"+result.getString("SANC_PROC_DATE")+"</SANC_PROC_DATE>";
			
			xml=xml+"<LOAN_AMOUNT>"+result.getInt("LOAN_AMOUNT")+"</LOAN_AMOUNT>";
			xml=xml+"<TOTAL_INSTALMENTS>"+result.getInt("TOTAL_INSTALMENTS")+"</TOTAL_INSTALMENTS>";
			xml=xml+"<RECOVERY_STARTING_MONTH>"+result.getInt("RECOVERY_STARTING_MONTH")+"</RECOVERY_STARTING_MONTH>";
			
			xml=xml+"<RECOVERY_STARTING_YEAR>"+result.getInt("RECOVERY_STARTING_YEAR")+"</RECOVERY_STARTING_YEAR>";
			xml=xml+"<LAST_RECOVERED_INST_NO>"+result.getInt("LAST_RECOVERED_INST_NO")+"</LAST_RECOVERED_INST_NO>";			
			xml=xml+"<LAST_RECOVERED_MONTH>"+result.getInt("LAST_RECOVERED_MONTH")+"</LAST_RECOVERED_MONTH>";
			xml=xml+"<LAST_RECOVERED_YEAR>"+result.getInt("LAST_RECOVERED_YEAR")+"</LAST_RECOVERED_YEAR>";	
			xml=xml+"<RECOVD_INST1_AMOUNT>"+result.getInt("RECOVD_INST1_AMOUNT")+"</RECOVD_INST1_AMOUNT>";
			xml=xml+"<RECOVD_INST1_PERIOD_MTHS>"+result.getInt("RECOVD_INST1_PERIOD_MTHS")+"</RECOVD_INST1_PERIOD_MTHS>";
			
			xml=xml+"<RECOVD_INST2_AMOUNT>"+result.getInt("RECOVD_INST2_AMOUNT")+"</RECOVD_INST2_AMOUNT>";
			xml=xml+"<RECOVD_INST2_PERIOD_MTHS>"+result.getInt("RECOVD_INST2_PERIOD_MTHS")+"</RECOVD_INST2_PERIOD_MTHS>";
		
			xml=xml+"<RECOVD_INST3_AMOUNT>"+result.getInt("RECOVD_INST3_AMOUNT")+"</RECOVD_INST3_AMOUNT>";
			xml=xml+"<RECOVD_INST3_PERIOD_MTHS>"+result.getInt("RECOVD_INST3_PERIOD_MTHS")+"</RECOVD_INST3_PERIOD_MTHS>";
			xml=xml+"<BAL_AMT_TOBE_RECOVERED>"+result.getInt("BAL_AMT_TOBE_RECOVERED")+"</BAL_AMT_TOBE_RECOVERED>";
			xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			xml=xml+"<REMARKS>"+result.getString("REMARKS")+"</REMARKS>";
			
		}
		System.out.println(sql);
		xml=xml+"</response>";
		
        	}
        	catch (Exception e) {
        		e.printStackTrace();
        		 xml=xml+"<flag>failure</flag></response>";
			}
        	System.out.println("-"+xml+"-");
        }
        else   if(strCommand.equalsIgnoreCase("update"))
        {
        	try
        	{
        		cmbLoantypecode=request.getParameter("cmbLoantypedesc")!=null?request.getParameter("cmbLoantypedesc"):"";
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
                //cmbLoantypecode=request.getParameter("cmbLoantypecode")!=null?request.getParameter("cmbLoantypecode"):"";   
            	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");
            	cod=request.getParameter("cod")!=null?request.getParameter("cod"):""; 		
            	 Date mm=null;
            	 
            		try
                	{
            			mm=cm.date_convertion(cod);
                	}
                	catch(Exception e)
                	{
                		
                	}
            	
            	 sql="select ELEMENT_SUB_TYPE from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID='"+cmbLoantypecode+"'";
             	String sql2="select LOAN_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where PAY_ELEMENT_CODE='"+cmbLoantypecode+"'";
                 System.out.println(sql);
          		Statement st1 = connection.createStatement();
          		Statement st12 = connection.createStatement();
          		ResultSet result1 = st1.executeQuery(sql);
          		ResultSet result12 = st12.executeQuery(sql2);
          	    String type="",detect_code="";
          		if(result1.next()) 
          		{
          			
          			type=result1.getString("ELEMENT_SUB_TYPE");
          		}
          		if(result12.next()) 
          		{
          			
          			detect_code=result12.getString("LOAN_CODE");
          		}
         		
         		//txtInsamount1=Integer.parseInt(request.getParameter("txtInsamount1")!=null?request.getParameter("txtInsamount1"):"");  
            	//txtMonthsperiod1=Integer.parseInt(request.getParameter("txtMonthsperiod1")!=null?request.getParameter("txtMonthsperiod1"):"");  
            	//txtInsamount2=Integer.parseInt(request.getParameter("txtInsamount2")!=null?request.getParameter("txtInsamount2"):"");  
            	//txtMonthsperiod2=Integer.parseInt(request.getParameter("txtMonthsperiod2")!=null?request.getParameter("txtMonthsperiod2"):"");  
            	//txtInsamount3=Integer.parseInt(request.getParameter("txtInsamount3")!=null?request.getParameter("txtInsamount3"):"");  
            	//txtMonthsperiod3=Integer.parseInt(request.getParameter("txtMonthsperiod3")!=null?request.getParameter("txtMonthsperiod3"):"");  
          	  String tep=request.getParameter("txtInsamount1");
  	         if(tep=="")
  	         {
  	        	txtInsamount1=0;
  	         }else
  	         {
  	        	txtInsamount1=Integer.parseInt(tep); 
  	         }
  		
  		String per1=request.getParameter("txtMonthsperiod1");
  		if(per1=="")
  		{
  			txtMonthsperiod1=0;
  		}else
  		{
  			txtMonthsperiod1=Integer.parseInt(per1);  
  		}
     	
     	String tep1=request.getParameter("txtInsamount2");
     	if(tep1=="")
     	{
     		txtInsamount2=0;
     	}else
     	{
     		txtInsamount2=Integer.parseInt(tep1);  
     	}
     	String per2=request.getParameter("txtMonthsperiod2");
     	if(per2=="")
     	{
     		txtMonthsperiod2=0;
     	}else
     	{
     		txtMonthsperiod2=Integer.parseInt(per2);  
     	}
     	String amt3=request.getParameter("txtInsamount3");
     	if(amt3=="")
     	{
     		txtInsamount3=0;
     	}else
     	{
     		txtInsamount3=Integer.parseInt(amt3);  
     	}
     	String per3=request.getParameter("txtMonthsperiod3");
     	if(per3=="")
     	{
     		txtMonthsperiod3=0;
     	}else
     	{
     		txtMonthsperiod3=Integer.parseInt(per3);  
     	}
     	
            	txtRecovery_year=Integer.parseInt(request.getParameter("txtRecovery_year")!=null?request.getParameter("txtRecovery_year"):"");  
            	recovery_start_month=Integer.parseInt(request.getParameter("recovery_start_month")!=null?request.getParameter("recovery_start_month"):""); 
				
				txtInstalmentno=Integer.parseInt(request.getParameter("txtInstalmentno")!=null?request.getParameter("txtInstalmentno"):"");  
            	txtInstalmentyear=Integer.parseInt(request.getParameter("txtInstalmentyear")!=null?request.getParameter("txtInstalmentyear"):""); 
				recovery_last_month=Integer.parseInt(request.getParameter("recovery_last_month")!=null?request.getParameter("recovery_last_month"):"");
				remark=request.getParameter("remark"); 
				bal_recov=Integer.parseInt(request.getParameter("bal_recov")); 
				total_no_instal=Integer.parseInt(request.getParameter("tot_no_instal")!=null?(request.getParameter("tot_no_instal")):" "); 
				
         		//if(type.equalsIgnoreCase("RCP"))
         		//{
         			refno=request.getParameter("refno")!=null?request.getParameter("refno"):"";  
                	refdate=request.getParameter("refdate")!=null?request.getParameter("refdate"):"";            		
                	loan_amount=Integer.parseInt(request.getParameter("loan_amount")!=null?request.getParameter("loan_amount"):""); 
                	Date ref = null;
                	try
                	{
                		 ref=cm.date_convertion(refdate);
                	}
                	catch(Exception e)
                	{
                		
                	}
                	System.out.println("values  refno"+refno);
                	
                	sql="UPDATE HRM_LNADV_EMP_LOAN_CUTOFF_MST " +
                	"SET CUTOFF_DATE           =?, " +
                	"  SANC_PROC_NO            =?, " +
                	"  SANC_PROC_DATE          =?, " +
                	"  LOAN_CODE               =?, " +
                	"  LOAN_AMOUNT             =?, " +
                	"  TOTAL_INSTALMENTS       =?, " +
                	"  RECOVERY_STARTING_MONTH =?, " +
                	"  RECOVERY_STARTING_YEAR  =?, " +
                	"  LAST_RECOVERED_INST_NO  =?, " +
                	"  LAST_RECOVERED_MONTH    =?, " +
                	"  LAST_RECOVERED_YEAR     =?, " +
                	"  RECOVD_INST1_AMOUNT     =?, " +
                	"  RECOVD_INST1_PERIOD_MTHS=?, " +
                	"  RECOVD_INST2_AMOUNT     =?, " +
                	"  RECOVD_INST2_PERIOD_MTHS=?, " +
                	"  RECOVD_INST3_AMOUNT     =?, " +
                	"  RECOVD_INST3_PERIOD_MTHS=?, " +
                	"  BAL_AMT_TOBE_RECOVERED  =?, " +
                	"  REMARKS                 =?, " +
                	"  PROCESS_FLOW_ID         ='MD', " +
                	"  UPDATED_DATE            =clock_timestamp(), " +
                	"  UPDATED_BY_USER_ID      =? " +
                	"WHERE employee_id         =? " +
                	"AND DEDUCTION_CODE        =?" ;
                	
                	 PreparedStatement pst = connection.prepareStatement(sql);
                     
				pst.setDate(1, mm);
				pst.setString(2, refno);
				pst.setDate(3, ref);
				pst.setString(4, detect_code);
				pst.setInt(5, loan_amount);
				pst.setInt(6, total_no_instal);
				pst.setInt(7, recovery_start_month);
				pst.setInt(8, txtRecovery_year);
				pst.setInt(9, txtInstalmentno);
				pst.setInt(10, recovery_last_month);
				pst.setInt(11, txtInstalmentyear);
				pst.setInt(12, txtInsamount1);
				pst.setInt(13, txtMonthsperiod1);
				pst.setInt(14, txtInsamount2);
				pst.setInt(15, txtMonthsperiod2);
				pst.setInt(16, txtInsamount3);
				pst.setInt(17, txtMonthsperiod3);
				pst.setInt(18, bal_recov);
				pst.setString(19, remark);
				pst.setString(20, updatedby);
				pst.setInt(21, empId);
				pst.setString(22, cmbLoantypecode);
                     

             		pst.executeUpdate();
                	pst.close();
                	
         		
         		
					
         		     xml=xml+"<response><command>Update</command>";
					 xml=xml+"<flag>success</flag>";
					 xml=xml+"</response>";
        	     
        	}	
        	catch (Exception e) 
        	{
        		xml=xml+"<response><flag>failure</flag></response>";
        		e.printStackTrace();
			}
        		
        }
        
        else  if(strCommand.equalsIgnoreCase("delete"))
        {
        	try
        	{
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		cmbLoantypecode=request.getParameter("cmbLoantypecode")!=null?request.getParameter("cmbLoantypecode"):"";  
            
        	sql="delete from HRM_LNADV_EMP_LOAN_CUTOFF_MST where EMPLOYEE_ID='"+empId+"' and DEDUCTION_CODE='"+cmbLoantypecode+"'" ;
        System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>Delete</command>";
		xml=xml+"<flag>success</flag>";
		 
		xml=xml+"<record>";
		xml=xml+"<empId>" +empId+ "</empId>";
			
			xml=xml+"</record>";
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("Validate"))
        {
        	try
        	{
        		
        	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        	cmbLoantypecode=request.getParameter("cmbLoantypecode")!=null?request.getParameter("cmbLoantypecode"):"";   
            
        	sql="update  HRM_LNADV_EMP_LOAN_CUTOFF_MST set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID='"+empId+"' and DEDUCTION_CODE='"+cmbLoantypecode+"'" ;
        	System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml=xml+"<response><command>validate</command>";
		 xml=xml+"<flag>success</flag>";
		 
		     xml=xml+"<record>";
			xml=xml+"<empId>" +empId+ "</empId>";
			
			xml=xml+"</record>";
			xml=xml+"</response>";
       	}
       	catch (Exception e) 
       	{
       		xml=xml+"<response><status>failure</status></response>";
       		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("checkOffice"))
        {

        	try
        	{
        		int offid=0;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	 	txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
        	 	sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID='"+empId+"'" ;
                System.out.println(sql);
        	    Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		while(rs.next())
        		{
        			offid=rs.getInt("OFFICE_ID");
        		}
        		xml=xml+"<response><command>checkOffice</command>";
       		
        		if(txtOffId==offid)
        		{
        			 xml=xml+"<flag>success</flag>";
        		}
        		else
        		{
        			 xml=xml+"<status>failure</status>";
        		}
        		xml=xml+"</response>";
        	}
        	catch (Exception e) 
        	{
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("loadrcp"))
        {
        	
        	try
        	{
        		
          String typre=request.getParameter("rcptype");
          int empno=Integer.parseInt(request.getParameter("empno"));
          
          System.out.println("type is    "+typre);
        
      sql="select ELEMENT_SUB_TYPE from HRM_PAY_ELEMENTS_MST where PAY_ELEMENT_ID='"+typre+"'";
      
      String sql22="select count(DEDUCTION_CODE) as len from HRM_LNADV_EMP_LOAN_CUTOFF_MST where EMPLOYEE_ID='"+empno+"' and DEDUCTION_CODE='"+typre+"'";
        System.out.println(sql +" and "+sql22);
		Statement st = connection.createStatement();
		Statement stnew = connection.createStatement();
		ResultSet result1 = st.executeQuery(sql);
		ResultSet result1new = stnew.executeQuery(sql22);
		
		int lens=0;
		if(result1new.next()) 
		{
			
			lens=result1new.getInt("len");
		}
		if(lens==0)
		{
			xml="";
			xml="<response><command>loadrcp</command> <flag>success</flag>" ;
		    String type="";
			if(result1.next()) 
			{
				
				type=result1.getString("ELEMENT_SUB_TYPE");
			}
			if(type.equalsIgnoreCase("RCP"))
			{
				xml=xml+"<status>show</status>";
			}
			else
			{
				xml=xml+"<status>hide</status>";
			}
		}
		else
			{
			xml="<response><command>loadrcp</command> <flag>alreadyavail</flag><status>hide</status>" ;
			}
		
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml=xml+"<response><flag>failure</flag><status>hide</status></response>";
        		e.printStackTrace();
			}
        	
        }
        
        
        if(strCommand.equalsIgnoreCase("loantype"))
        {
        	
        	//System.out.println("under loantype");
        	try
        	{
        		
          String typre=request.getParameter("etype");
          
          System.out.println("type is    "+typre);
          
         sql= "select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST "
             + "where PROCESS_FLOW_ID='FR' and PAY_ELEMENT_ID in(select PAY_ELEMENT_CODE from HRM_LNADV_PAYELEMENT_LINK_MST where PROCESS_FLOW_ID='FR' and LOAN_CODE='"+typre+"')";
         
        System.out.println(sql);
		Statement st = connection.createStatement();
		
		ResultSet result1 = st.executeQuery(sql);
		xml="";
		xml="<response> <status>success</status>" ;
		int i=0;
		while(result1.next()) 
		{
			
			xml=xml+"<count>";
			
			xml+="<PAY_ELEMENT_ID>"+result1.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>" +
     		     "<PAY_ELEMENT_NAME>"+result1.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";		
			xml=xml+"</count>";	 
			
			i++;
		}
		 
		 xml=xml+"</response>";
      	}
        	catch (Exception e) 
        	{
        		xml="<response> <status>failure</status> </response>";
        		e.printStackTrace();
			}
        	
        	System.out.println("my xml is "+xml);
        	
        }
        
       
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }



public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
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
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

         Class.forName(strDriver.trim());
         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
     }
     catch(Exception e) {
         System.out.println("Exception in connection..."+e);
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
             try{
         		Map parameters = new HashMap();
         		String s = "",MyQry="";
         		MyQry="SELECT EMPLOYEE_ID, " +
         		"  office_name                       AS office_id, " +
         		"  TO_CHAR(CUTOFF_DATE,'dd/mm/yyyy') AS CUTOFF_DATE, " +
         		"  PAY_ELEMENT_NAME, " +
         		"  SANC_PROC_NO, " +
         		"  TO_CHAR(SANC_REF_DATE,'dd/mm/yyyy')SANC_REF_DATE, " +
         		"  LOAN_AMOUNT, " +
         		"  INSTALMENT1_AMOUNT, " +
         		"  INSTALMENT1_PERIOD_IN_MTHS, " +
         		"  INSTALMENT2_AMOUNT, " +
         		"  INSTALMENT2_PEROD_IN_MTHS, " +
         		"  INSTALMENT3_AMOUNT, " +
         		"  INSTALMENT3_PERIOD_IN_MTHS, " +
         		"  RECOVERY_STARTING_YEAR, " +
         		"  TO_CHAR(to_date(RECOVERY_STARTING_MONTH,'mm'),'MONTH') AS RECOVERY_STARTING_MONTH, " +
         		"  LAST_RECOVERED_INST_NO, " +
         		"  LAST_RECOVERED_YEAR, " +
         		"  TO_CHAR(to_date(LAST_RECOVERED_MONTH,'mm'),'MONTH') AS LAST_RECOVERED_MONTH " +
         		"FROM " +
         		"  (SELECT EMPLOYEE_ID, " +
         		"    OFFICE_ID, " +
         		"    CUTOFF_DATE, " +
         		"    DEDUCTION_CODE, " +
         		"    SANC_PROC_NO, " +
         		"    SANC_PROC_DATE, " +
         		"    LOAN_AMOUNT, " +
         		"    INSTALMENT1_AMOUNT, " +
         		"    INSTALMENT1_PERIOD_IN_MTHS, " +
         		"    INSTALMENT2_AMOUNT, " +
         		"    INSTALMENT2_PEROD_IN_MTHS, " +
         		"    INSTALMENT3_AMOUNT, " +
         		"    INSTALMENT3_PERIOD_IN_MTHS, " +
         		"    RECOVERY_STARTING_YEAR, " +
         		"    RECOVERY_STARTING_MONTH, " +
         		"    LAST_RECOVERED_INST_NO, " +
         		"    LAST_RECOVERED_YEAR, " +
         		"    LAST_RECOVERED_MONTH " +
         		"  FROM HRM_LNADV_EMP_LOAN_CUTOFF_MST " +
         		"  ) aa " +
         		"LEFT OUTER JOIN " +
         		"  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
         		"  ) bb " +
         		"ON aa.DEDUCTION_CODE=bb.PAY_ELEMENT_ID " +
         		"LEFT OUTER JOIN " +
         		"  (SELECT office_id,office_name FROM com_mst_offices " +
         		"  ) cc " +
         		"ON cc.office_id=aa.office_id";
         		
         		s=request.getRealPath("/WEB-INF/ReportSrc/loan_coutoff_new.jrxml");
         		output=request.getParameter("output");
         	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
            //System.out.println(MyQry);
         	//JRDesignQuery query=new JRDesignQuery();
         	//query.setText(MyQry);
         	//jasperDesign.setQuery(query);
         	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
         	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
         	if(output.equalsIgnoreCase("pdf"))
         	{
         	OutputStream os=response.getOutputStream();
         	response.setContentType("application/pdf");
         	response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.pdf\"");
         	os.write(JasperManager.printReportToPdf(jasperPrint));
         	os.close();
         	}
         	else if(output.equalsIgnoreCase("excel"))
         	{
         		response.setContentType("application/vnd.ms-excel");
         		response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.xls\"");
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
         		 response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_cutoffdate_details.html\"");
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
         	}
         	catch(Exception e)
         	{
         		e.printStackTrace();
         	}
}
}
