package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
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

public class HRM_Pay_Emp_Savings_CutOff_Mst extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }

    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         Statement statement=null;    
       
         ResultSet results3=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",sql = null; 
         String xml="";
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
         try
         {            
             if(session==null)
             {
                 System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                 response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
                return;
             }
             System.out.println(session);
                 
         }catch(Exception e)
         {
            System.out.println("Redirect Error :"+e);
         }
         try
         {
           strCommand = request.getParameter("command");      
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
       
    	try
        {
             ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
               String ConnectionString="";
              
               String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
               String strdsn=rs.getString("Config.DSN");
               String strhostname=rs.getString("Config.HOST_NAME");
               String strportno=rs.getString("Config.PORT_NUMBER");
               String strsid=rs.getString("Config.SID");
               String strdbusername=rs.getString("Config.USER_NAME");
               String strdbpassword=rs.getString("Config.PASSWORD");
                 
//               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                Class.forName(strDriver.trim());
                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
        }
    	catch (Exception e) {
    		if(strCommand.equalsIgnoreCase("Get"))
    		{
    			xml="Database Service not Available";
    		}
    		else
    		{
    			 xml="<response><status>success</status><value>databaseError</value></response>";
    		}
    		pw.write(xml);
    		 pw.flush();
    	       pw.close();	
    	       System.out.println("databse connection error");
		return;
		}
    	
        int count=0;
        String txtOffId="",emp_id="",datess="",ACCOUNTING_UNIT_ID="",DEDUCTION_CODE="",InstitutionBranch="",SUM_ASSURED="",PREMIUM_AMOUNT="",
        APPLICABLE_MONTHS="",AC_HOLDER_NAME="",AC_NO="",COMMENCEMENT_DATE="",MATURITY_DATE="",remark="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);

        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	//	System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{ 
        	    txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        	    emp_id=request.getParameter("emp_id");
        		datess=request.getParameter("date");
        		DEDUCTION_CODE=request.getParameter("DEDUCTION_CODE");
        		InstitutionBranch=request.getParameter("InstitutionBranch");
        		AC_HOLDER_NAME=request.getParameter("AC_HOLDER_NAME");
        		AC_NO=request.getParameter("AC_NO");
        		COMMENCEMENT_DATE=request.getParameter("COMMENCEMENT_DATE");
        		MATURITY_DATE=request.getParameter("MATURITY_DATE");
        		SUM_ASSURED=request.getParameter("SUM_ASSURED");
        		PREMIUM_AMOUNT=request.getParameter("PREMIUM_AMOUNT");
        		APPLICABLE_MONTHS=request.getParameter("APPLICABLE_MONTHS");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():""; 
        		try{
        			sql="select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
        			PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, txtOffId);
        		results3=st.executeQuery();
        		if(results3.next())
        		{
        			ACCOUNTING_UNIT_ID=results3.getString("ACCOUNTING_UNIT_ID");
        		}
        		st.close();
        		results3.close(); 			
        		        		}catch (Exception e) {

        		        		}
            	sql="select * from HRM_PAY_EMP_SAVINGS_CUTOFF_MST where EMPLOYEE_ID=? and DEDUCTION_CODE=?";
            	PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, emp_id);
        		st.setString(2, DEDUCTION_CODE);
        	    results3=st.executeQuery();
        		if(results3.next())
        		{
        			count++;
        		}
        		st.close();
        		results3.close();
        		if(count==0){
        	sql="insert into HRM_PAY_EMP_SAVINGS_CUTOFF_MST (EMPLOYEE_ID,OFFICE_ID,ACCOUNTING_UNIT_ID,CUTOFF_DATE,DEDUCTION_CODE,INSTITUTION_BRANCH_ID,AC_HOLDER_NAME,AC_NO,COMMENCEMENT_DATE,MATURITY_DATE," +
        			"SUM_ASSURED,PREMIUM_AMOUNT,APPLICABLE_MONTHS,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)" +
        			"values(?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,clock_timestamp(),?)";
     //   System.out.println("dd"+sql);
		 st = connection.prepareStatement(sql);
		st.setString(1, emp_id);
		st.setString(2, txtOffId);
		st.setString(3, "");
		st.setString(4, datess);
		st.setString(5, DEDUCTION_CODE);
		st.setString(6, InstitutionBranch);
		st.setString(7, AC_HOLDER_NAME);
		st.setString(8, AC_NO);
		st.setString(9, COMMENCEMENT_DATE);        		
		st.setString(10, MATURITY_DATE);
		st.setString(11, SUM_ASSURED);
		st.setString(12, PREMIUM_AMOUNT);
		st.setString(13, APPLICABLE_MONTHS);
		st.setString(14, remark);
		st.setString(15, updatedby);
		//st.setTimestamp(5, ts);
		st.setString(16, "CR");
		st.executeQuery();
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
		 }
        		else{
        			 xml="<response><status>success</status><value>Notadded</value></response>";
        		}
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }

        if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        	    emp_id=request.getParameter("emp_id");
        		datess=request.getParameter("date");
        		DEDUCTION_CODE=request.getParameter("DEDUCTION_CODE");
        		InstitutionBranch=request.getParameter("InstitutionBranch");
        		AC_HOLDER_NAME=request.getParameter("AC_HOLDER_NAME");
        		AC_NO=request.getParameter("AC_NO");
        		COMMENCEMENT_DATE=request.getParameter("COMMENCEMENT_DATE");
        		MATURITY_DATE=request.getParameter("MATURITY_DATE");
        		SUM_ASSURED=request.getParameter("SUM_ASSURED");
        		PREMIUM_AMOUNT=request.getParameter("PREMIUM_AMOUNT");
        		APPLICABLE_MONTHS=request.getParameter("APPLICABLE_MONTHS");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():"";
        		try{
        			sql="select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
        			PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, txtOffId);
        		results3=st.executeQuery();
        		if(results3.next())
        		{
        			ACCOUNTING_UNIT_ID=results3.getString("ACCOUNTING_UNIT_ID");
        		}
        		st.close();
        		results3.close(); 			
        		        		}catch (Exception e) {

        		        		}
            	PreparedStatement st =null;

        sql="update HRM_PAY_EMP_SAVINGS_CUTOFF_MST set OFFICE_ID=?,ACCOUNTING_UNIT_ID=?,CUTOFF_DATE=to_date(?,'dd/mm/yyyy')," +
        		"INSTITUTION_BRANCH_ID=?,AC_HOLDER_NAME=?,AC_NO=?,COMMENCEMENT_DATE=to_date(?,'dd/mm/yyyy'),MATURITY_DATE=to_date(?,'dd/mm/yyyy')," +
        		"SUM_ASSURED=?,PREMIUM_AMOUNT=?,APPLICABLE_MONTHS=?," +
        		"REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=? and DEDUCTION_CODE=?" ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
       	st.setString(1, txtOffId);
		st.setString(2, ACCOUNTING_UNIT_ID);
		st.setString(3, datess);
		st.setString(4, InstitutionBranch);
		st.setString(5, AC_HOLDER_NAME);
		st.setString(6, AC_NO);
		st.setString(7, COMMENCEMENT_DATE);        		
		st.setString(8, MATURITY_DATE);
		st.setString(9, SUM_ASSURED);
		st.setString(10, PREMIUM_AMOUNT);
		st.setString(11, APPLICABLE_MONTHS);
		st.setString(12, remark);
		st.setString(13, updatedby);
		//st.setTimestamp(5, ts);
		st.setString(14, emp_id);
		st.setString(15, DEDUCTION_CODE);
		st.executeQuery();
		 xml="<response><status>success</status><value>update</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		emp_id=request.getParameter("emp_id");
        		DEDUCTION_CODE=request.getParameter("DEDUCTION_CODE");
        	sql="delete from HRM_PAY_EMP_SAVINGS_CUTOFF_MST where EMPLOYEE_ID='"+emp_id+"' and DEDUCTION_CODE='"+DEDUCTION_CODE+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        	//	classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
        	//	classcode=classcode.replaceAll(" ", "");       
        		emp_id=request.getParameter("emp_id");
        		DEDUCTION_CODE=request.getParameter("DEDUCTION_CODE");
        	sql="Select * From(Select PROCESS_FLOW_ID,to_char(CUTOFF_DATE,'dd/mm/yyyy') as CUTOFF_DATE,DEDUCTION_CODE,INSTITUTION_BRANCH_ID,AC_HOLDER_NAME," +
        			"AC_NO,to_char(COMMENCEMENT_DATE,'dd/mm/yyyy') as COMMENCEMENT_DATE,to_char(MATURITY_DATE,'dd/mm/yyyy') as MATURITY_DATE," +
        			"SUM_ASSURED, PREMIUM_AMOUNT, APPLICABLE_MONTHS, REMARKS From Hrm_Pay_Emp_Savings_Cutoff_Mst Where Employee_Id='"+emp_id+"' and DEDUCTION_CODE='"+DEDUCTION_CODE+"')Aa " +
        			"Left Outer Join" +
        			"(Select Instn_Branch_Id,Instn_Branch_Name,Instn_Id From Hrm_Pay_Instn_Branch_Mst " +
        			")Bb On Bb.Instn_Branch_Id=Aa.Institution_Branch_Id " +
        			"Left Outer Join " +
        			"( Select Instn_Id,Instn_Name,Instn_Category From Hrm_Pay_Instn_Mst " +
        			")Cc On Cc.Instn_Id=Bb.Instn_Id " +
        			"Left Outer Join " +
        			"( Select Instn_Category_Code,Instn_Category From Hrm_Pay_Instn_Categ_Mst " +
        			")Dd On Dd.Instn_Category_Code=Cc.Instn_Category" ;
   //     System.out.println(sql);
        	ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		 xml="<response><status>success</status><value>existing</value>" +
		    "<PROCESS_FLOW_STATUS_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_STATUS_ID>"
			+"<CUTOFF_DATE>"+rs.getString("CUTOFF_DATE")+"</CUTOFF_DATE>"
			+"<DEDUCTION_CODE>"+rs.getString("DEDUCTION_CODE")+"</DEDUCTION_CODE>"
			+"<INSTITUTION_BRANCH_ID>"+rs.getString("INSTITUTION_BRANCH_ID")+"</INSTITUTION_BRANCH_ID>"
			+"<AC_HOLDER_NAME>"+rs.getString("AC_HOLDER_NAME")+"</AC_HOLDER_NAME>"
			+"<AC_NO>"+rs.getString("AC_NO")+"</AC_NO>"
			+"<COMMENCEMENT_DATE>"+rs.getString("COMMENCEMENT_DATE")+"</COMMENCEMENT_DATE>"
			+"<MATURITY_DATE>"+rs.getString("MATURITY_DATE")+"</MATURITY_DATE>"
			+"<SUM_ASSURED>"+rs.getString("SUM_ASSURED")+"</SUM_ASSURED>"
			+"<PREMIUM_AMOUNT>"+rs.getString("PREMIUM_AMOUNT")+"</PREMIUM_AMOUNT>"
			
			+"<APPLICABLE_MONTHS>"+rs.getString("APPLICABLE_MONTHS")+"</APPLICABLE_MONTHS>"
			+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>"
			+"<Instn_Id>"+rs.getString("Instn_Id")+"</Instn_Id>"
			+"<Instn_Category_Code>"+rs.getString("Instn_Category_Code")+"</Instn_Category_Code></response>";
		}
		else{
			xml="<response><status>success</status><value>Notexisting</value></response>";
		}
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        	    emp_id=request.getParameter("emp_id");
        		datess=request.getParameter("date");
        		DEDUCTION_CODE=request.getParameter("DEDUCTION_CODE");
        		InstitutionBranch=request.getParameter("InstitutionBranch");
        		AC_HOLDER_NAME=request.getParameter("AC_HOLDER_NAME");
        		AC_NO=request.getParameter("AC_NO");
        		COMMENCEMENT_DATE=request.getParameter("COMMENCEMENT_DATE");
        		MATURITY_DATE=request.getParameter("MATURITY_DATE");
        		SUM_ASSURED=request.getParameter("SUM_ASSURED");
        		PREMIUM_AMOUNT=request.getParameter("PREMIUM_AMOUNT");
        		APPLICABLE_MONTHS=request.getParameter("APPLICABLE_MONTHS");
        		remark=request.getParameter("remark")!=null?request.getParameter("remark").trim():""; 
        		try{
        			sql="select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
        			PreparedStatement st = connection.prepareStatement(sql);
        		st.setString(1, txtOffId);
        		results3=st.executeQuery();
        		if(results3.next())
        		{
        			ACCOUNTING_UNIT_ID=results3.getString("ACCOUNTING_UNIT_ID");
        		}
        		st.close();
        		results3.close(); 			
        		        		}catch (Exception e) {

        		        		}
            	PreparedStatement st = null;
        sql="update HRM_PAY_EMP_SAVINGS_CUTOFF_MST set OFFICE_ID=?,ACCOUNTING_UNIT_ID=?,CUTOFF_DATE=to_date(?,'dd/mm/yyyy')," +
        		"INSTITUTION_BRANCH_ID=?,AC_HOLDER_NAME=?,AC_NO=?,COMMENCEMENT_DATE=to_date(?,'dd/mm/yyyy'),MATURITY_DATE=to_date(?,'dd/mm/yyyy')," +
        		"SUM_ASSURED=?,PREMIUM_AMOUNT=?,APPLICABLE_MONTHS=?," +
        		"REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where EMPLOYEE_ID=? and DEDUCTION_CODE=?" ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
    	st.setString(1, txtOffId);
		st.setString(2, ACCOUNTING_UNIT_ID);
		st.setString(3, datess);
		st.setString(4, InstitutionBranch);
		st.setString(5, AC_HOLDER_NAME);
		st.setString(6, AC_NO);
		st.setString(7, COMMENCEMENT_DATE);        		
		st.setString(8, MATURITY_DATE);
		st.setString(9, SUM_ASSURED);
		st.setString(10, PREMIUM_AMOUNT);
		st.setString(11, APPLICABLE_MONTHS);
		st.setString(12, remark);
		st.setString(13, updatedby);
		//st.setTimestamp(5, ts);
		st.setString(14, emp_id);
		st.setString(15, DEDUCTION_CODE);
		st.executeQuery();
		 xml="<response><status>success</status><value>validate</value></response>";
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }

    if(strCommand.equalsIgnoreCase("Load_InsName"))
    {
    	try{
    	//	System.out.println("enter get");
    	int j=0;String elementName=request.getParameter("Name");
    	Statement st = connection.createStatement();
    	PreparedStatement st1 = null;
    sql="select INSTN_ID,INSTN_NAME from HRM_PAY_INSTN_MST where INSTN_CATEGORY='"+elementName+"' and PROCESS_FLOW_STATUS_ID='FR'";
	ResultSet result = st.executeQuery(sql);
	xml+="<response>";
	while (result.next()) {
		count++;
		xml+="<INSTN_ID>"+result.getString("INSTN_ID")+"</INSTN_ID>"
		+"<INSTN_NAME>"+result.getString("INSTN_NAME")+"</INSTN_NAME>"
		;
		}
	if (count == 0) {
	
		xml+="<status>Nodate</status>";
	}
	else{
		xml+="<status>sucess</status>";
		}
	xml+="</response>";
    	}
    	catch (Exception e) {
    		e.printStackTrace();
		}

    }
    if(strCommand.equalsIgnoreCase("Load_InsBranch"))
    {
    	try{
    	//	System.out.println("enter get");
    	int j=0;String elementName=request.getParameter("Branch");
    	Statement st = connection.createStatement();
    	PreparedStatement st1 = null;
    sql="select INSTN_BRANCH_ID,INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST where INSTN_ID='"+elementName+"' and PROCESS_FLOW_STATUS_ID='FR'";
	ResultSet result = st.executeQuery(sql);
	xml+="<response>";
	while (result.next()) {
		count++;
		xml+="<INSTN_BRANCH_ID>"+result.getString("INSTN_BRANCH_ID")+"</INSTN_BRANCH_ID>"
		+"<INSTN_BRANCH_NAME>"+result.getString("INSTN_BRANCH_NAME")+"</INSTN_BRANCH_NAME>"
		;
		}
	if (count == 0) {
	
		xml+="<status>Nodate</status>";
	}
	else{
		xml+="<status>sucess</status>";
		}
	xml+="</response>";
    	}
    	catch (Exception e) {
    		e.printStackTrace();
		}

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
//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
           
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
                 String output="",txtOffId="";                
                 try {
                     output=request.getParameter("output");
                     txtOffId=request.getParameter("txtOffId");
                 }                
                 catch(Exception e) {
                     System.out.println("Exception in assigning..."+e);
                 }
                 try{
             		Map parameters = new HashMap();
             		String s = "",MyQry="";
             		MyQry="select * from (Select A.Employee_Id as emp_id From " +
             				"(Select Employee_Id As Empid,Designation_Id ,Office_Id,Employee_Status_Id,To_Char(Date_Effective_From,'dd/mm/yyyy') As Date_Effective_From From " +
             				"hrm_emp_current_posting where Office_Id='"+txtOffId+"')b " +
             				"Left Outer Join " +
             				"(Select Employee_Id,Employee_Name,Employee_Initial,Gpf_No,To_Char(Date_Of_Birth,'dd/mm/yyyy') As Dob From Hrm_Mst_Employees)A " +
             				"On A.Employee_Id=B.Empid " +
             				"left outer join " +
             				"(Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F " +
             				"On F.Desig=B.Designation_Id " +
             				")H Inner Join " +
             				"(Select Employee_Id,To_Char(Cutoff_Date,'dd/mm/yyyy') As Cutoff_Date,Pay_Element_Name,Instn_Branch_Name,Ac_Holder_Name, " +
             				"Ac_No,To_Char(Commencement_Date,'dd/mm/yyyy') Commencement_Date,To_Char(Maturity_Date,'dd/mm/yyyy') Maturity_Date, " +
             				"Sum_Assured,Premium_Amount,Applicable_Months, case When PROCESS_FLOW_ID='FR' then 'Yes' Else 'No' End as Validates " +
             				"From(Select * From Hrm_Pay_Emp_Savings_Cutoff_Mst)Aa " +
             				"Left Outer Join " +
             				"( " +
             				"Select Instn_Branch_Name,Instn_Branch_Id From Hrm_Pay_Instn_Branch_Mst " +
             				")Bb On Bb.Instn_Branch_Id=Aa.Institution_Branch_Id " +
             				"Left Outer Join " +
             				"( " +
             				"Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst " +
             				")Cc On Cc.Pay_Element_Id=Aa.Deduction_Code " +
             				")J on J.EMPLOYEE_ID=H.emp_id order by EMPLOYEE_ID";
             		s=request.getRealPath("/Reports/HRM_Pay_Emp_Savings_CutOff_Mst.jrxml");
             		output=request.getParameter("output");
             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
                System.out.println(MyQry);
             	JRDesignQuery query=new JRDesignQuery();
             	query.setText(MyQry);
             	jasperDesign.setQuery(query);
             	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
             	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
                ByteArrayOutputStream bout=new ByteArrayOutputStream();
             	if(output.equalsIgnoreCase("pdf"))
             	{
             	OutputStream os=response.getOutputStream();
             	response.setContentType("application/pdf");
             	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Savings_CutOff_Mst.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Savings_CutOff_Mst.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Savings_CutOff_Mst.html\"");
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
