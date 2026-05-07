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
import Servlets.Security.classes.UserProfile;

import java.util.*;

public class hrm_lnadv_emp_loan_appl extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			LoadDriver driver = new LoadDriver();
			connection=driver.getConnection();
			empstmt = connection.prepareStatement("select * from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_YEAR=? and LOAN_APPL_ID=?");						
		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	//	System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String ACCOUNTING_UNIT_ID = "";
		String xml = "";
		int found = 0;
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()+ "/index.jsp?message=sessionout");
				return;
			}
		//	System.out.println(session);
		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}
		int count = 0;
		String offid = "";
		int loan_amt = 0;
		int auto_no = 0;
		String loancode = "", eid1 = "", laid = "",lperiod="", spn = "", appldate = "", loan_reason = "", remark = "";
		String userid = (String) session.getAttribute("UserId");
	//	System.out.println("session id is:" + userid);
		String updatedby = (String) session.getAttribute("UserId");
		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	//	System.out.println(strCommand);
		if (strCommand.equalsIgnoreCase("Add")) {
			try {
				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				laid = request.getParameter("laid");
				lperiod=request.getParameter("lperiod");
				appldate = request.getParameter("appldate");
				loan_amt = Integer.parseInt(request.getParameter("loan_amt"));
				loan_reason = request.getParameter("loan_reason");
				remark = request.getParameter("Remarks1");
				java.sql.Date f1 = null;
			//	System.out.println("before converting date");
				String dateString1 = appldate;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(appldate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
			//	System.out.println(f1);
			//	System.out.println(appldate);
				try {
					sql = "select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNITS where ACCOUNTING_UNIT_ID not in(999,5,6) and ACCOUNTING_UNIT_OFFICE_ID=?";
					PreparedStatement ppst = connection.prepareStatement(sql);
					ppst.setString(1, offid);
					results3 = ppst.executeQuery();
					if (results3.next()) {
						ACCOUNTING_UNIT_ID = results3.getString("ACCOUNTING_UNIT_ID");
					}
					ppst.close();
					results3.close();
				} catch (Exception e) {
				}
				PreparedStatement pstmt1 = connection.prepareStatement("select coalesce(max(LOAN_APPL_ID),0) from HRM_LNADV_EMP_LOAN_APPL_TRN");
				results3 = pstmt1.executeQuery();
				String laid_pos = "";
				while (results3.next()) {
					laid = results3.getString(1);
//					System.out.println(laid);
//					String laid_prf = laid.substring(4);
//					System.out.println(laid.substring(4));
//					laid_pos = laid.substring(0, 4);
//					System.out.println(laid.substring(0, 4));
//					System.out.println(laid_prf);
						int laid_prf1 =  results3.getInt(1);
						laid_prf1 = laid_prf1 + 1;
						System.out.println("year alone" + laid_prf1);
						System.out.println(laid_prf1);
						if (laid_prf1 < 10) {
							laid_pos += "00" + laid_prf1;
						} else if (laid_prf1 < 100) {
							laid_pos += "0" + laid_prf1;
						} else
							laid_pos += laid_prf1;
						// laid = laid_pos + laid;
						System.out.println(laid_pos);
					}
				sql = "insert into HRM_LNADV_EMP_LOAN_APPL_TRN (LOAN_APPL_ID,LOAN_APPL_YEAR, EMPLOYEE_ID,LOAN_CODE,APPLIED_DATE,OFFICE_ID,APPLIED_LOAN_AMOUNT,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,ACCOUNTING_UNIT_ID,REASON,REASON_CODE) values(?,?,?,?,?,?,?,?,?,?,?,?,?,00)";
				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setString(1, laid_pos);
				st.setString(2, lperiod);
				st.setString(3, eid1);
				st.setString(4, loancode);
				st.setDate(5, f1);
				st.setString(6, offid);
				st.setInt(7, loan_amt);
				st.setString(8, remark);
				st.setString(9, updatedby);
				st.setTimestamp(10, ts);
				st.setString(11, "CR");
				st.setString(12, ACCOUNTING_UNIT_ID);
				st.setString(13, loan_reason);
				st.executeQuery();
				xml = "<response><status>success</status><command>Add</command></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("Get")) {
			try {
				String eid = request.getParameter("laid");
				String[] loanId = eid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				//System.out.println("year "+year+" loanApp "+loanApp);
			//	System.out.println(eid);
				xml += "<response>";
				empstmt.setInt(1, year);
				empstmt.setInt(2, loanApp);
				ResultSet emprs = empstmt.executeQuery();
				if (emprs.next())
				{
					laid = emprs.getString("LOAN_APPL_ID");
//					System.out.println(laid.substring(4));
//					System.out.println(laid.substring(0, 4));
					xml += "<Suf_LOAN_APPL_ID>" + laid+ "</Suf_LOAN_APPL_ID> ";
					xml += "<Pre_LOAN_APPL_ID>" +emprs.getString("LOAN_APPL_YEAR")+ "</Pre_LOAN_APPL_ID> ";
					xml += "<EMPLOYEE_ID>" + emprs.getString("EMPLOYEE_ID")+ "</EMPLOYEE_ID> ";
					java.sql.Date DateOfFormation4 = emprs.getDate("APPLIED_DATE");
					java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat("dd/MM/yyyy");
					String date14 = sdf4.format(DateOfFormation4);
					xml += "<APPLIED_DATE>" + date14 + "</APPLIED_DATE> ";
					xml += "<OFFICE_ID>" + emprs.getString("OFFICE_ID")+ "</OFFICE_ID> ";
					xml += "<APPLIED_LOAN_AMOUNT>"+ emprs.getInt("APPLIED_LOAN_AMOUNT")+ "</APPLIED_LOAN_AMOUNT> ";
					xml += "<REASON_CODE>" + emprs.getString("REASON")+ "</REASON_CODE> ";
					xml += "<REMARKS>" + emprs.getString("REMARKS")+ "</REMARKS> ";
					xml += "<LOAN_CODE>" + emprs.getString("LOAN_CODE")+ "</LOAN_CODE> ";
					xml += "<PROCESS_FLOW_ID>"+ emprs.getString("PROCESS_FLOW_ID")+ "</PROCESS_FLOW_ID> ";
					xml += "<status>success</status> ";
				} else {
					xml += "<status>Nodate</status> ";
				}
				xml += "</response>";
				//System.out.println(xml);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("update")) {
			try {
				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid");
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				lperiod=request.getParameter("lperiod");
				loan_amt = Integer.parseInt(request.getParameter("loan_amt"));
				loan_reason = request.getParameter("loan_reason");
				remark = request.getParameter("Remarks1");
				appldate = request.getParameter("appldate");
		//		System.out.println(appldate);
		//		System.out.println(laid);
				java.sql.Date f1 = null;
			//	System.out.println("before converting date");
				String dateString1 = appldate;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(appldate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
			//	System.out.println(f1);
				String sql1 = "update  HRM_LNADV_EMP_LOAN_APPL_TRN set LOAN_CODE=?,LOAN_APPL_YEAR='"+lperiod+"',APPLIED_DATE=?,APPLIED_LOAN_AMOUNT=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?, REASON=?  where LOAN_APPL_YEAR ='"+year+"' and LOAN_APPL_ID='"
						+ loanApp + "'";
				PreparedStatement st = connection.prepareStatement(sql1);
		//		System.out.println(sql1);
				st.setString(1, loancode);
				st.setDate(2, f1);
				st.setInt(3, loan_amt);
				st.setString(4, remark);
				st.setString(5, updatedby);
				st.setTimestamp(6, ts);
				st.setString(7, "CR");
				st.setString(8, loan_reason);
				// st.setString(9, laid);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Update</command></response>";
			} catch (Exception e) {
				xml = "<response><status>failure</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("delete")) {
			try {				
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);				
				sql = "delete from HRM_LNADV_EMP_LOAN_APPL_TRN where LOAN_APPL_ID='"
						+ loanApp + "' and LOAN_APPL_YEAR='"+year+"'";
				Statement st = connection.createStatement();
				st.execute(sql);
				xml = "<response> <status>success</status> <command>delete</command> </response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		if (strCommand.equalsIgnoreCase("Validate")) {
			try {
				loancode = request.getParameter("loan_code");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid");				
				laid = request.getParameter("laid");				
				String[] loanId = laid.split("/");
				int year = Integer.parseInt(loanId[0]);
				String[] appl = loanId[1].split("-");
				int loanApp = Integer.parseInt(appl[0]);
				lperiod=request.getParameter("lperiod");
				appldate = request.getParameter("appldate");
				loan_amt = Integer.parseInt(request.getParameter("loan_amt"));
				loan_reason = request.getParameter("loan_reason");
				remark = request.getParameter("Remarks1");
				java.sql.Date f1 = null;
			//	System.out.println("before converting date");
				String dateString1 = appldate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(appldate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				String sql2 = "update  HRM_LNADV_EMP_LOAN_APPL_TRN  set LOAN_CODE=?, LOAN_APPL_YEAR='"+lperiod+"', APPLIED_DATE=?,APPLIED_LOAN_AMOUNT=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?, REASON=?  where LOAN_APPL_YEAR='"+year+"' and LOAN_APPL_ID='"
						+ loanApp + "'";
				PreparedStatement st = connection.prepareStatement(sql2);
			//	System.out.println(sql2);
				st = connection.prepareStatement(sql2);
				// st.setString(1, ass_pay_id);
				st.setString(1, loancode);
				st.setDate(2, f1);
				st.setInt(3, loan_amt);
				st.setString(4, remark);
				st.setString(5, updatedby);
				st.setTimestamp(6, ts);
				st.setString(7, "FR");
				st.setString(8, loan_reason);
				st.executeUpdate();
				connection.commit();
				xml = "<response><status>success</status><command>Validated</command></response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
	     if(strCommand.equalsIgnoreCase("LoadLoanID")) 
	     { 
	             xml="<response>";
	            
	              try
	             {
   
	         count=0;
	                        
	             UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
	                  
	             System.out.println("user id::"+empProfile.getEmployeeId());
	             int empid=empProfile.getEmployeeId();
	             int  oid=0;
	             try{
	             ps=connection.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
	             ps.setInt(1,empid);
	             results3=ps.executeQuery();
	             if(results3.next()) 
	             {
	                  oid=results3.getInt("OFFICE_ID");
	             }
	             
	             }catch(Exception e) {
		             System.out.println("catch"+e);
		            // e.printStackTrace();
		         }
	             
	            sql="select Sss.Employee_Id as Employee_Id,Employee_Name,Designation,Loan_Appl_Id,Loan_Appl_Year from (Select Offid,Employee_Id,Employee_Name,Employee_Initial,Gpf_No,Designation,Employee_Status_Id,Dob " +
	            		" From(Select Office_Id As Offid,Office_Name From Com_Mst_Offices Where Office_Id=? )Aa Left Outer Join " +
	            		"(Select A.Employee_Id,A.Employee_Name,A.Employee_Initial,A.Gpf_No,Employee_Status_Id,A.Dob,Date_Effective_From, " +
	            		"Designation,B.Office_Id From (Select Employee_Id As Empid,Designation_Id,Office_Id,Employee_Status_Id, " +
	            		"To_Char(Date_Effective_From,'dd/mm/yyyy')As Date_Effective_From From Hrm_Emp_Current_Posting )b Left Outer Join (SELECT Employee_Id,Employee_Name,Employee_Initial,Gpf_No,To_Char(Date_Of_Birth,'dd/mm/yyyy')As dob " +
	            		"FROM Hrm_Mst_Employees)A ON A.Employee_Id=B.Empid " +
	            		" Left Outer Join (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations )F " +
	            		"On F.Desig=B.Designation_Id )Bb On Bb.Office_Id=Aa.Offid)Sss inner Join ( " +
	            		"Select Loan_Appl_Id,Employee_Id,Loan_Appl_Year From Hrm_Lnadv_Emp_Loan_Appl_Trn )Ddd On Ddd.Employee_Id=Sss.Employee_Id " +
	            		" order by Loan_Appl_Id,Loan_Appl_Year";
 	                   System.out.println(sql);
 	                  PreparedStatement st1 = connection.prepareStatement(sql);
 	                 st1.setInt(1,oid);
 	                ResultSet results=st1.executeQuery();
	                       while(results.next())           
	                       {
	                         // xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
	                         xml=xml+"<employee>";
	                         xml=xml+"<empid>"+results.getString("Employee_Id")+"</empid>";
	                         xml=xml+"<empname>" +results.getString("Employee_Name")+"</empname>";
	                        // xml=xml+"<initial>" +results3.getString("EMPLOYEE_INITIAL")+"</initial>";
	                         xml=xml+"<designation>" +results.getString("Designation")+"</designation>";
	                      //   xml=xml+"<dob>" +results3.getString("dob")+"</dob>"; 
	                        /* if( rs.getDate("DATE_OF_BIRTH")!=null)
	                         {
	                           String[]  sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
	                            String od=sd[2]+"/"+sd[1]+"/"+sd[0];
	                         xml=xml+"<dob>" +od+"</dob>";
	                         }
	                         else {
	                             xml=xml+"<dob>" +rs.getDate("DATE_OF_BIRTH")+"</dob>"; 
	                         }*/
	                       //  xml=xml+"<gpf>" +results3.getString("GPF_NO")+"</gpf>";
	                         xml=xml+"<Loan_Appl_Id>" +results.getString("Loan_Appl_Id")+"</Loan_Appl_Id>";
	                         xml=xml+"<Loan_Appl_Year>" +results.getString("Loan_Appl_Year")+"</Loan_Appl_Year>";
	                         xml=xml+"</employee>";
	                          // System.out.println("ok");
	                          count++;
	                       }
	                // System.out.println("count::"+count);
	                     if(count==0)
	                         xml="<response><flag>failure</flag>";
	                    else
	                        xml=xml+"<flag>success</flag>";
	                     System.out.println(xml);   
	                     results3.close();
	    	             ps.close();
	         }
	       
	         catch(Exception e) {
	        	 System.out.println(xml);
	             System.out.println("catch........"+e);
	             e.printStackTrace();
	             
	            xml="<response><flag>failure</flag>";
	         }
	             
	         xml=xml+"</response>";    
	         
	    
	     }
	     if(strCommand.equalsIgnoreCase("loadloan")){	    	 
	    	 int employeeId = Integer.parseInt(request.getParameter("empName"));
	    	 int officeId = Integer.parseInt(request.getParameter("officeId"));
	    	 xml = "";
	    	 sql = "";
	    	 String reason = "";
	    	 count = 0;
	    	 try {
	    		 xml = "<response><command>getloanid</command>";
	    		 //sql = "select loan_appl_year,loan_appl_id,reason from HRM_LNADV_EMP_LOAN_APPL_TRN where EMPLOYEE_ID=? and OFFICE_ID=? order by loan_appl_id";
	    		 sql = "SELECT * " +
	 					"FROM " +
						"  (SELECT * " +
						"  FROM HRM_LNADV_EMP_LOAN_APPL_TRN " +
						"  WHERE EMPLOYEE_ID=? " +
						"  AND OFFICE_ID    =? " +
						"  order by loan_appl_id "+
						"  )aa " +
						"LEFT OUTER JOIN " +
						"  ( SELECT loan_code,loan_desc FROM HRM_LNADV_LOANS_MST " +
						"  )bb " +
						"ON aa.LOAN_CODE=bb.loan_code";
	    		 ps = connection.prepareStatement(sql);
	    		 ps.setInt(1, employeeId);
	    		 ps.setInt(2, officeId);
				 results3 = ps.executeQuery();				 
				 while(results3.next()){					 
					 xml +="<loan_appl_year>"+results3.getInt("loan_appl_year")+
					 		"/"+results3.getInt("loan_appl_id")+"-"+results3.getString("loan_desc")+"</loan_appl_year>";
					 count++;
				 }
				 if(count==0){
					 xml +="<status>fail</status>";
				 }else{
					 xml +="<status>success</status>";
				 }
				 xml += "</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml = "<response><command>fail</command></response>";
				e.printStackTrace();
			}
	     }
	//	System.out.println(xml);
		pw.write(xml);
	}
	 public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
	    {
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
	                	 txtOffId=request.getParameter("txtOffId");
	                     output=request.getParameter("output");
	                 }                
	                 catch(Exception e) {
	                     System.out.println("Exception in assigning..."+e);
	                 }
	                 System.out.println("offid "+txtOffId);
	                 System.out.println("output "+output);
	                 try{
	             	//	Map parameters = new HashMap();
	             		String s = "",MyQry="";
	             		MyQry="Select * From(" +
	             				"Select Empid, Employee_Name ||' ' ||Employee_Initial As Employee_Name,Designation,Office_Id,Office_Name From" +
	             				"(Select Employee_Id As Empid,Designation_Id,Office_Id  From " +
	             				" hrm_emp_current_posting where Office_Id='"+txtOffId+"')b Left Outer Join " +
	             						"(Select Employee_Id,Employee_Name,Employee_Initial From Hrm_Mst_Employees)A On A.Employee_Id=B.Empid  left outer join" +
	             						"(Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F On F.Desig=B.Designation_Id Left Outer Join " +
	             						"(Select Office_Id,Office_Name From Com_Mst_Offices)E On E.Office_Id=B.Office_Id )Ddd Inner Join" +
	             						"( Select * From( Select Loan_Appl_Id,Loan_Appl_Year,Employee_Id,Loan_Code,To_Char(Applied_Date,'dd-Mon-yyyy') As Applied_Date, " +
	             						"Office_Id,Accounting_Unit_Id,Applied_Loan_Amount,Reason_Code,Remarks From Hrm_Lnadv_Emp_Loan_Appl_Trn " +
	             						")Ss Left Outer Join (Select Loan_Code,Loan_Desc From Hrm_Lnadv_Loans_Mst " +
	             						")Aa On Aa.Loan_Code=Ss.Loan_Code Left Outer Join (Select Loan_Reason_Code,Loan_Reason_Desc From Hrm_Lnadv_Loan_Reason_Mst " +
	             						")Bb On Bb.Loan_Reason_Code=Ss.Reason_Code)Ss1 on Ss1.Employee_Id=Ddd.Empid order by Empid";
	             		s=request.getRealPath("/Reports/hrm_lnadv_emp_loan_appl.jrxml");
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
	             	response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_Application_Details.pdf\"");
	             	os.write(JasperManager.printReportToPdf(jasperPrint));
	             	os.close();
	             	}
	             	else if(output.equalsIgnoreCase("excel"))
	             	{
	             		response.setContentType("application/vnd.ms-excel");
	             		response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_Application_Details.xls\"");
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
	             		 response.setHeader ("Content-Disposition", "attachment;filename=\"Loan_Application_Details.html\"");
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

