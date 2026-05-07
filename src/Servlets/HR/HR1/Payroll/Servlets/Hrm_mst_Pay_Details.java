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
public class Hrm_mst_Pay_Details extends HttpServlet {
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
			 String xml="";
			 xml="<response><command>Add</command>";
			 PreparedStatement ps=null;
			 ResultSet rs=null;
			int officeid=Integer.parseInt(request.getParameter("offid")); 
			int emp_id=Integer.parseInt(request.getParameter("eid")); 
			String payband_old=request.getParameter("payband_old");
			String gpay_old=request.getParameter("gpay_old");
			String new_payfix_ref=request.getParameter("new_payfix_ref");
			String new_payfix_date=request.getParameter("new_payfix_date");
			String new_payband=request.getParameter("new_payband");
			String new_gpay=request.getParameter("new_gpay");
			String paycom=request.getParameter("paycom");
			String new_pay_fix_purpose=request.getParameter("new_pay_fix_purpose");
			String new_effdate=request.getParameter("new_effdate");
			int per_pay=Integer.parseInt(request.getParameter("per_pay")); 
			int per_pay_5=Integer.parseInt(request.getParameter("per_pay_5")); 
			int basic_pay=Integer.parseInt(request.getParameter("basic_pay")); 
			int sp_pay=Integer.parseInt(request.getParameter("sp_pay")); 
			String remarks=request.getParameter("remark");
			int payfix=0;
			String sql="";
			sql="select max(PAY_FIXATION_ID) as payfix from  HRM_PAY_EMP_PAYFIX_MST";
			try{
				 ps=connection.prepareStatement(sql);
				 rs=ps.executeQuery();
				 if(rs.next()){
					 payfix=rs.getInt("payfix");
				 }
				 payfix=payfix+1;
			 
			 sql="";
			 ps=null;
			 sql="INSERT " +
			 "INTO HRM_PAY_EMP_PAYFIX_MST " +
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
			 "    PAY_FIX_PURPOSE_ID, " +
			 "    BASIC_PAY, " +
			 "    GRADE_PAY_ID, " +
			 "    PAY_BAND_ID, " +
			 "    APPLICABLE_PAY_COMMSN " +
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
			 "    ? " +
			 "  )" ;
			 ps=connection.prepareStatement(sql);
			 ps.setInt(1,payfix);
			 ps.setInt(2,emp_id);
			 ps.setInt(3,officeid);
			 ps.setString(4, payband_old);			 
			 ps.setString(5, new_payfix_ref);
			 ps.setString(6, new_payfix_date);
			 ps.setString(7, new_effdate);
			 ps.setString(8, update_user);
			 ps.setString(9, "CR");
			 ps.setString(10, remarks);
			 ps.setString(11, new_pay_fix_purpose);
			 ps.setInt(12, basic_pay);
			 ps.setString(13, new_gpay);
			 ps.setString(14, new_payband);
			 ps.setInt(15, Integer.parseInt(paycom));
			 ps.executeUpdate();
			 
			 String payid="";
			 int payvalue=0;
			
			 for(int i=0;i<4;i++){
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
				 if(i==2)
				 {	 payid="E03";
					 payvalue=per_pay;					 
				 }
				 if(i==3)
				 {	 payid="E04";
					 payvalue=per_pay_5;					 
				 }
				 
				 if(payvalue !=0)
				 {
				 sql="INSERT " +
				 "INTO HRM_PAY_EMP_PAYFIX_TRN " +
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
				 ps.setString(8, "");
				 ps.executeQuery();
				 }
				 
			 }
			 
			 j++;
			 
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			 if(j>0)
				 xml=xml+"<flag>success</flag>";
			 else
				 xml=xml+"<flag>failure</flag>";
			 
			 xml=xml+"</response>";
			 System.out.println(xml);
			 out.println(xml);
		 }
		 else if(serv.equalsIgnoreCase("getPayID"))
		 {
			 int employee=Integer.parseInt(request.getParameter("emp_id"));
			 try {
				Statement stmt=connection.createStatement();
				 String sql="SELECT PAY_FIXATION_ID FROM  HRM_PAY_EMP_PAYFIX_MST WHERE EMPLOYEE_ID="+employee+"  ORDER BY PAY_FIXATION_ID DESC";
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

			 if(serv.equals("check"))
			 {
				 
				 try{
					 
					 
			     pstmt2=connection.prepareStatement("select PAY_FIXATION_ID,PAY_FIX_ORDER_REF_NO,to_char(PAY_FIX_ORDER_REF_DATE,'dd/mm/yyyy') as PAY_FIX_ORDER_REF_DATE,PAY_BAND_ID,GRADE_PAY_ID,to_char(EFFECTIVE_FROM,'dd/mm/yyyy')  as EFFECTIVE_FROM,PAY_FIX_PURPOSE_ID,PROCESS_FLOW_ID,APPLICABLE_PAY_COMMSN from HRM_PAY_EMP_PAYFIX_MST where EMPLOYEE_ID=?   order by PAY_FIXATION_ID DESC");
		               	 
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
				     pstmt3=connection.prepareStatement("select PAY_ELEMENT_ID, PAY_ELEMENT_VALUE from HRM_PAY_EMP_PAYFIX_TRN where PAY_FIXATION_ID=?");
		               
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
