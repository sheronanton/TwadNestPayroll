package  Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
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
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class hrm_lta_import_payroll_data extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection = null;
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		/**
		 * Variables Declaration
		 */
		String strCommand = "", sql, type, pre_off_name, presid_suffix, prceed_No = "", preceed_date = "", txtSubject = "", txtRef = "", page1 = "", page2 = "", auth_name = "", auth_Desig = "";
		String xml = "";
		int count = 0, empId, leaveReq_id, year, txtOffId;
int sl=0;
String sanc_type="",process_id="";
		/**
		 * Set Content Type
		 */
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		/**
		 * Session Checking
		 */
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath() + "/index.jsp");
				response.sendRedirect(request.getContextPath() + "/index.jsp");

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			LoadDriver driver = new LoadDriver();
			connection = driver.getConnection();

		} catch (Exception e) {
			System.out.println("Exception in opening connection :" + e);
		}

		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		/**
		 * Command Parameter
		 */
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}
		String updatedby = (String) session.getAttribute("UserId");

		long l = System.currentTimeMillis();
		java.sql.Timestamp ts = new java.sql.Timestamp(l);

		// System.out.println("Enter servlet");
		
 
	if (strCommand.equalsIgnoreCase("getPayrollData")) {

		Statement st =null;
		ResultSet rs=null;
			// System.out.println("getPayrollData............");
			try {
					
					xml = xml + "<response>";
	
					xml = xml + "<command>getPayrollData</command>";
				boolean flag = true;
			    int	 OffId=0;
			    int    accId=0;
			    int    pay_process_month=0;
			    int    pay_process_year=0;
			       OffId=Integer.parseInt(request.getParameter("txtOffId"));
                    accId=Integer.parseInt(request.getParameter("unit_name"));
                    pay_process_month=Integer.parseInt(request.getParameter("pay_process_month"));
                    pay_process_year=Integer.parseInt(request.getParameter("pay_process_year"));
              
                    
                   /* System.out.println("OffId-->"+OffId);
                    System.out.println("accId-->"+accId);
                    System.out.println("pay_process_month-->"+pay_process_month);
                    System.out.println("pay_process_year-->"+pay_process_year);*/
                    
						 String sql0="SELECT * " +
						 "FROM Hrm_Pay_Reg_Bill_Process_Mst " +
						 "WHERE Accounting_Unit_Id ="+accId+" " +
						 "AND pay_process_month    ="+pay_process_month+" " +
						 "AND pay_process_year     ="+pay_process_year+" " +
						 "AND PAY_PROCESS_STATUS_ID=1 " +
						 "AND bill_type_id         ='REG'";
					
						// System.out.println("sql0-->/"+sql0);
						 
						 
						 PreparedStatement ps0=connection.prepareStatement(sql0);
						 ResultSet rs0=ps0.executeQuery();
						 if(rs0.next())
						 {		
							// System.out.println("inside");
							 xml = xml + "<flag>nodata</flag>";
						 }
						 else
						 {
							 
						  String sql2="SELECT * " +
									"FROM Hrm_Pay_Reg_Bill_Process_Mst " +
									"WHERE Accounting_Unit_Id ="+accId+" " +
									"AND pay_process_month    ="+pay_process_month+" " +
									"AND pay_process_year     ="+pay_process_year+" " +
									"AND PAY_PROCESS_STATUS_ID=7 " +
									"AND bill_type_id         ='REG'";
						  
						  //System.out.println("sql2-->"+sql2);
						  
						 PreparedStatement  sts = connection.prepareStatement(sql2);
							 rs = sts.executeQuery();
							 if(rs.next())
							 {
								 int pre_pay_process_month=0;
								 String query="SELECT * FROM HRM_LTA_RECOVERY_TRN WHERE DATA_FROM='PAYROLL' AND ACCOUNTING_UNIT_ID="+accId+" AND PROCESS_YEAR="+pay_process_year+" AND PROCESS_MONTH="+pay_process_month+"";
								PreparedStatement ps=connection.prepareStatement(query);
								ResultSet rss=ps.executeQuery();
								if(rss.next())
								{
									xml = xml + "<flag>exists</flag>";
								}
								else
								{
									if(pay_process_month==4)
									{
									   pre_pay_process_month=pay_process_month;
									   CallableStatement callableStatement = null;
							          	String	sql3 = "{call hrm_lta_import_from_payroll (?,?,?)}";
							          			callableStatement = connection.prepareCall(sql3);          
							                    callableStatement.setInt(1,accId);
							                 //  callableStatement.setInt(2,accId);
							                    callableStatement.setInt(3,pre_pay_process_month);
							                    callableStatement.setInt(2,pay_process_year);
							                    callableStatement.execute();
							                     xml = xml + "<flag>updated</flag>";
								
								   }
								   else if(pay_process_month==1)
								    {
									
										int pre_pay_process_year=0;
										pre_pay_process_year=pay_process_year-1;
										pre_pay_process_month=13-pay_process_month;
			
										String pay_element_id="";
										int total=0;
										String	sqs="SELECT count(*) as tot " +
												"FROM HRM_LTA_RECOVERY_TRN " +
												"WHERE ACCOUNTING_UNIT_ID ="+accId+" " +
												"AND PROCESS_MONTH    ="+pre_pay_process_month+" " +
												"AND PROCESS_YEAR     ="+pre_pay_process_year+"";
										PreparedStatement ps3=connection.prepareStatement(sqs);
										System.out.println("sql------------->"+sqs);
										ResultSet rs3=ps3.executeQuery();
									    while(rs3.next())
									    {
									    	total=rs3.getInt("tot");
									    }
										if(total>0)
										{
										String	sqls="SELECT DISTINCT(PAY_ELEMENT_ID) as PAY_ELEMENT_ID " +
													"FROM HRM_LTA_RECOVERY_TRN " +
													"WHERE ACCOUNTING_UNIT_ID ="+accId+" " +
													"AND PROCESS_MONTH    ="+pre_pay_process_month+" " +
													"AND PROCESS_YEAR     ="+pre_pay_process_year+"";
											PreparedStatement ps2=connection.prepareStatement(sqls);
											System.out.println("sql------------->"+sqls);
											ResultSet rs2=ps2.executeQuery();
										    while(rs2.next())
										    {
											   pay_element_id+="'"+rs2.getString("PAY_ELEMENT_ID")+"'"+",";
										    }
										    
										      pay_element_id = pay_element_id.substring(0, pay_element_id.length() - 1);
									
									
										sql="SELECT ACCOUNTING_UNIT_ID, " +
												"  ACCOUNTING_FOR_OFFICE_ID, " +
												"  EMPLOYEE_ID, " +
												"  PROCESS_YEAR, " +
												"  PROCESS_MONTH, " +
												"  LTA_CODE, " +
												"  PAY_ELEMENT_ID, " +
												"  AMOUNT_RECOVERED, " +
												"  REMARKS, " +
												"  UPDATED_BY_USER_ID, " +
												"  UPDATED_DATE, " +
												"  PROCESS_FLOW_ID, " +
												"  PAY_PROCESS_ID, " +
												"  DATA_FROM, " +
												"  TOTAL_NO_INSTALMENTS, " +
												"  AMT_RECOVD_UPTO_PRV_MONTH, " +
												"  AMT_TOBE_RECOVD_DUR_MONTH, " +
												"  BAL_TO_BE_RECOVERED, " +
												"  CURRENT_INST_NO, " +
												"  BAL_INST_NO1, " +
												"  BAL_INST_NO2, " +
												"  BAL_INST_REC_AMT2 " +
												"FROM HRM_LTA_RECOVERY_TRN " +
												"WHERE ACCOUNTING_UNIT_ID ="+accId+" " +
												"AND PROCESS_MONTH    ="+pre_pay_process_month+" " +
												"AND PROCESS_YEAR     ="+pre_pay_process_year+" " +
												"AND PAY_ELEMENT_ID in ("+pay_element_id+") " +
												"AND PROCESS_FLOW_ID       ='CR'";
										
										
										System.out.println("sql000000--->"+sql);
										
										int cnt=0;
										PreparedStatement ps1=connection.prepareStatement(sql);
										ResultSet rs1=ps1.executeQuery();
										while(rs1.next())
										{
											cnt++;
																		 
										}
										if(cnt==0)
										{
											CallableStatement callableStatement = null;
								          	String  sql3 = "{call hrm_lta_import_from_payroll (?,?,?)}";
								          			callableStatement = connection.prepareCall(sql3);          
								                    callableStatement.setInt(1,accId);
								                 //  callableStatement.setInt(2,accId);
								                    callableStatement.setInt(3,pay_process_month);
								                    callableStatement.setInt(2,pay_process_year);
								                    callableStatement.execute();
								                     xml = xml + "<flag>updated</flag>";
										}
										else
										{
											xml = xml + "<flag>previous_month</flag>";
										}
										}
										else
										{

											   pre_pay_process_month=pay_process_month;
											   CallableStatement callableStatement = null;
									          	String	sql3 = "{call hrm_lta_import_from_payroll (?,?,?)}";
									          			callableStatement = connection.prepareCall(sql3);          
									                    callableStatement.setInt(1,accId);
									                 //  callableStatement.setInt(2,accId);
									                    callableStatement.setInt(3,pre_pay_process_month);
									                    callableStatement.setInt(2,pay_process_year);
									                    callableStatement.execute();
									                     xml = xml + "<flag>updated</flag>";
										
										   
										}
								}
								else
								{
									pre_pay_process_month=pay_process_month-1;
									
									System.out.println("pre_pay_process_month--->"+pre_pay_process_month);
									
								    String pay_element_id="";
								
								    
								    
								    String	sq="SELECT SUM(Current_Month_Credit) AS tot " +
								    		"FROM " +
								    		"  (SELECT Current_Month_Credit " +
								    		"  FROM " +
								    		"    (SELECT AC_HEAD_CODE " +
								    		"    FROM hrm_lta_type_mst " +
								    		"    WHERE LTA_CODE IN('HBA','HBA_INT','MA','MA_INT','MCA','MCA_INT') " +
								    		"    )A " +
								    		"  JOIN " +
								    		"    (SELECT ACCOUNT_HEAD_CODE, " +
								    		"      Current_Month_Credit " +
								    		"    FROM FAS_TRIAL_BALANCE " +
								    		"    WHERE ACCOUNTING_UNIT_ID="+accId+" " +
								    		"    AND CASHBOOK_YEAR       ="+pay_process_year+" " +
								    		"    AND CASHBOOK_MONTH      ="+pre_pay_process_month+" " +
								    		"    )b " +
								    		"  ON a.AC_HEAD_CODE=b.ACCOUNT_HEAD_CODE " +
								    		"  )";
								            
                                    PreparedStatement ps3=connection.prepareStatement(sq);
									
									System.out.println("sq----->"+sq);
									
									ResultSet rs3=ps3.executeQuery();
									int cnts=0;
									int tot=0;
									while(rs3.next())
									{
										tot=rs3.getInt("tot");
									}
								    if(tot==0)
								    {
                                        System.out.println("inside -->if");
										CallableStatement callableStatement = null;
							          	String		sql3 = "{call hrm_lta_import_from_payroll (?,?,?)}";
							          			callableStatement = connection.prepareCall(sql3);          
							                    callableStatement.setInt(1,accId);
							                 //  callableStatement.setInt(2,accId);
							                    callableStatement.setInt(3,pay_process_month);
							                   callableStatement.setInt(2,pay_process_year);
							                     callableStatement.execute();
							                     xml = xml + "<flag>updated</flag>";
									
								    }
								    else
								    {
								    	 System.out.println("inside -->else");
								String	sqls="SELECT DISTINCT(PAY_ELEMENT_ID) as PAY_ELEMENT_ID " +
											"FROM HRM_LTA_RECOVERY_TRN " +
											"WHERE ACCOUNTING_UNIT_ID ="+accId+" " +
											"AND PROCESS_MONTH    ="+pre_pay_process_month+" " +
											"AND PROCESS_YEAR     ="+pay_process_year+"";
								
									PreparedStatement ps2=connection.prepareStatement(sqls);
									
									//System.out.println("sqls----->"+sqls);
									
									ResultSet rs2=ps2.executeQuery();
									while(rs2.next())
									{
										pay_element_id+="'"+rs2.getString("PAY_ELEMENT_ID")+"'"+",";
									}
									//System.out.println("pay222_element_id----->"+pay_element_id);
									
									//System.out.println("afte----->"+pay_element_id);
									if(pay_element_id=="" || pay_element_id.equalsIgnoreCase(""))
									{
										
										xml = xml + "<flag>previous_month</flag>";
									}
									else
									{
										pay_element_id = pay_element_id.substring(0, pay_element_id.length() - 1);
										//System.out.println("else");

										sql="SELECT ACCOUNTING_UNIT_ID, " +
											"  ACCOUNTING_FOR_OFFICE_ID, " +
											"  EMPLOYEE_ID, " +
											"  PROCESS_YEAR, " +
											"  PROCESS_MONTH, " +
											"  LTA_CODE, " +
											"  PAY_ELEMENT_ID, " +
											"  AMOUNT_RECOVERED, " +
											"  REMARKS, " +
											"  UPDATED_BY_USER_ID, " +
											"  UPDATED_DATE, " +
											"  PROCESS_FLOW_ID, " +
											"  PAY_PROCESS_ID, " +
											"  DATA_FROM, " +
											"  TOTAL_NO_INSTALMENTS, " +
											"  AMT_RECOVD_UPTO_PRV_MONTH, " +
											"  AMT_TOBE_RECOVD_DUR_MONTH, " +
											"  BAL_TO_BE_RECOVERED, " +
											"  CURRENT_INST_NO, " +
											"  BAL_INST_NO1, " +
											"  BAL_INST_NO2, " +
											"  BAL_INST_REC_AMT2 " +
											"FROM HRM_LTA_RECOVERY_TRN " +
											"WHERE ACCOUNTING_UNIT_ID ="+accId+" " +
											"AND PROCESS_MONTH    ="+pre_pay_process_month+" " +
											"AND PROCESS_YEAR     ="+pay_process_year+" " +
											"AND PAY_ELEMENT_ID in ("+pay_element_id+") " +
											"AND PROCESS_FLOW_ID       ='CR'";
									
									//System.out.println("sql-----"+sql);
									int cnt=0;
									PreparedStatement ps1=connection.prepareStatement(sql);
									ResultSet rs1=ps1.executeQuery();
									while(rs1.next())
									{
										cnt++;
										
									}
									if(cnt==0)
									{
										CallableStatement callableStatement = null;
							          	String		sql3 = "{call hrm_lta_import_from_payroll (?,?,?)}";
							          			callableStatement = connection.prepareCall(sql3);          
							                    callableStatement.setInt(1,accId);
							                 //  callableStatement.setInt(2,accId);
							                    callableStatement.setInt(3,pay_process_month);
							                   callableStatement.setInt(2,pay_process_year);
							                     callableStatement.execute();
							                     xml = xml + "<flag>updated</flag>";
									}
									else
									{
										xml = xml + "<flag>previous_month</flag>";
									}
									
										
										
									}
									//System.out.println("pay_element_id--->"+pay_element_id);
									
						
						
						}
								}
					
					}
				/*}
				 else
				 {
					 xml = xml + "<flag>nodata</flag>";
				 }*/
						 }
				 else
				 {
					 xml = xml + "<flag>nodata</flag>";
				 }
				 
				 
			}
				xml = xml + "</response>";

			} catch (Exception e) {
				
				System.out.println("Error 7 is---->"+e);
				
				xml="";
				xml = xml + "<response><command>getPayrollData</command><flag>failure</flag></response>";
//				e.printStackTrace();
			}

		}
		
	
	
	
	if (strCommand.equalsIgnoreCase("getPayrollData_withdet")) {

		
		 System.out.println("getPayrollData...for withdrawal.........");
		try {
			boolean flag = true;
		int	 OffId=0;
       int    accId=Integer.parseInt(request.getParameter("unit_name"));
       int    Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
         int  Ac_year=Integer.parseInt(request.getParameter("ac_year"));
         System.out.println("OffId....."+OffId+"accId..."+accId+"Ac_mnth...."+Ac_mnth+"Ac_year...."+Ac_year);
           
         String sqll="select ACCOUNTING_FOR_OFFICE_ID from  HRM_PAY_REG_BILL_PROCESS_MST  where accounting_unit_id="+accId+" and pay_process_month    ="+Ac_mnth+"  and pay_process_year     ="+Ac_year+" ";
			 System.out.println(sqll);
			Statement st1 = connection.createStatement();
			ResultSet rs1 = st1.executeQuery(sqll);
			

			while (rs1.next()) {
				
				OffId=rs1.getInt("ACCOUNTING_FOR_OFFICE_ID");

				
			}
			 System.out.println("OffId......."+OffId);
         
          	 String sql1="select * from  HRM_GPF_WITHDRAWALNEW_TEMP  where ACC_UNIT_ID="+accId+"  and ac_month="+Ac_mnth+"  and ac_year="+Ac_year+" and GPF_FILE_TYPE='D' ";
			 System.out.println(sql1);
			Statement st = connection.createStatement();
			ResultSet rs = st.executeQuery(sql1);
			xml = xml + "<response>";

			xml = xml + "<command>getPayrollData_withdet</command>";

			while (rs.next()) {
				if (flag) {
					xml = xml + "<flag>exists</flag>";
					flag = false;
				}
				

				
			}

			if (flag) {
				 String sql2="SELECT * " +
"FROM Hrm_Pay_Reg_Bill_Process_Mst " +
"WHERE Accounting_Unit_Id ="+accId+" " +
"AND pay_process_month    ="+Ac_mnth+" " +
"AND pay_process_year     ="+Ac_year+" " +
"AND PAY_PROCESS_STATUS_ID=7 " +
"AND bill_type_id         ='REG'";
				 System.out.println("sql2..........."+sql2);
			 st = connection.createStatement();
			 rs = st.executeQuery(sql2);
			
			 if(rs.next())
			 {
				 
			 
				
				 CallableStatement callableStatement = null;
		          	String		sql3 = "{call HRM_GPF_IMPORT_WITHDRAW_DATA (?,?,?,?)}";
		          			callableStatement = connection.prepareCall(sql3);          
		                    callableStatement.setInt(1,OffId);
		                   callableStatement.setInt(2,accId);
		                    callableStatement.setInt(3,Ac_year);
		                   callableStatement.setInt(4,Ac_mnth);
		                     callableStatement.execute();
		                    System.out.println("after execution..........");
				xml = xml + "<flag>updated</flag>";
			}
			 else
			 {
				 xml = xml + "<flag>nodata</flag>";
			 }
		}
			xml = xml + "</response>";

		} catch (Exception e) {
			xml = xml + "<response><status>failure</status></response>";
			e.printStackTrace();
		}

	}
		
		System.out.println(xml);
		pw.write(xml);
		pw.flush();
		pw.close();
	}
	 public void doPost(HttpServletRequest request, 
	            HttpServletResponse response) throws ServletException, IOException 
	            {
		 
	  	     
	}
}
