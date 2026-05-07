package Servlets.HR.HR1.Payroll.Reports;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.linuxense.javadbf.DBFField;
import com.linuxense.javadbf.DBFWriter;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;



/**
 * Servlet implementation class hrm_pay_ECS_report_Creditdbf
 */
public class Hrm_Pay_DBF_Adhoc_Report extends HttpServlet {
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	   
	   String sub_type="";
	   String acc_no="",netpay="",name="",employee_id="",bname="",braname="";
		
	/**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_Pay_DBF_Adhoc_Report() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

    	

	   	 Connection connection=null;
	        Statement statement=null;    
	        ResultSet result=null;
	        ResultSet results3=null;
	        PreparedStatement ps=null;
	
	   
	        String strCommand = "",year,dateofRequest,sql; 
	        String xml="";
	        response.setHeader("Cache-Control","no-cache");
	        
	        HttpSession session=request.getSession(false);
	        try
	        {            
	            if(session==null)
	            {
//	                System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
	                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
	               return;
	            }
//	            System.out.println(session);
	                
	        }catch(Exception e)
	        {
	           System.out.println("Redirect Error :"+e);
	        }
	        
	   	try
	       {
	           LoadDriver con=new LoadDriver();
	               connection=con.getConnection();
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
	   		
//	   	       System.out.println("databse connection error");
			return;
			}
	   	
	       int count=0;
	       String paygroupid="",offid="";
	       String userid=(String)session.getAttribute("UserId");

	       try
			{
			String ecs_trns_dt=request.getParameter("ecs_date");
			
			System.out.println("---->"+ecs_trns_dt);
			
			//int eff_year=Integer.parseInt(request.getParameter("eff_year"));
			//int eff_month=Integer.parseInt(request.getParameter("eff_month"));
			String output=request.getParameter("output");
		
			String sql2="";
									 /*sql2="SELECT ECSCODE, " +
												"  A.EMP_ID          AS EMPID, " +
												"  PAY_BILL_GROUP_ID AS GROUPID , " +
												"  MICR_CODE         AS DESTCODE, " +
												"  MICRCODE, " +
												"   decode(LEDFOLIO,null,' ' ,LEDFOLIO) as LEDFOLIO," +
												"  EMP_BANK_ACCOUNT_NO AS DESTACNO, " +
												"  EMPLOYEE_NAME       AS DESTNAME, " +
												"  SPONSOR, " +
												"  USERNO, " +
												"  USERNAME, " +
												"  PAY_BILL_GROUP_ID " +
												"  ||'/' " +
												"  ||DECODE(LENGTH(A.EMP_ID),4,' ' " +
												"  ||A.EMP_ID,A.EMP_ID) " +
												"  ||extract( MONTH FROM ecs_trans_date) " +
												"  ||TO_CHAR(ecs_trans_date, 'YY')                          AS U_CR_REF, " +
												"  HRM_PAY_EMP_GET_ECS_AMT(ecs_amount, 0, AMT_FIELD_LENGTH) AS AMTNUM " +
												"FROM " +
												"  (SELECT ecs_trans_date, " +
												"    employee_id AS emp_id, " +
												"    ecs_amount " +
												"  FROM HRM_PAY_ADHOC_BILL_TRN " +
												"  WHERE ecs_trans_date = to_date('"+ecs_trns_dt+"','dd/mm,yyyy') " +
												"  AND ecs_amount       > 0 " +
												"  )A " +
												"JOIN " +
												"  (SELECT EMPLOYEE_ID, " +
												"    ACCOUNTING_FOR_OFFICE_ID, " +
												"    PAY_BILL_GROUP_ID " +
												"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
												"  )B " +
												"ON A.EMP_id =B.EMPloyee_id " +
												"LEFT OUTER JOIN " +
												"  (SELECT OFFICE_ID, " +
												"    ECSCODE, " +
												"    MICRCODE, " +
												"    LEDFOLIO, " +
												"    SPONSOR, " +
												"    USERNO, " +
												"    USERNAME, " +
												"    FILLER_LENGTH, " +
												"    REF_FIELD_LENGTH, " +
												"    AMT_FIELD_LENGTH " +
												"  FROM HRM_PAY_ECS_REPO_CONF_MST " +
												"  )D " +
												"ON D.OFFICE_ID=B.ACCOUNTING_FOR_OFFICE_ID " +
												"LEFT OUTER JOIN " +
												"  (SELECT EMPLOYEE_ID, " +
												"    BANK_BRANCH_ID, " +
												"    BANK_ID, " +
												"    EMP_BANK_ACCOUNT_NO " +
												"  FROM HRM_PAY_EMP_BANK_AC_MST " +
												"  )E " +
												"ON E.EMPLOYEE_ID=A.EMP_ID " +
												"LEFT OUTER JOIN " +
												"  (SELECT BANK_ID, " +
												"    BANK_BRANCH_ID, " +
												"    MICR_CODE, " +
												"    IFSC_CODE " +
												"  FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
												"  )F " +
												"ON F.BANK_ID        =E.BANK_ID " +
												"AND F.BANK_BRANCH_ID=E.BANK_BRANCH_ID " +
												"LEFT OUTER JOIN " +
												"  (SELECT EMPLOYEE_ID, " +
												"    UPPER(EMPLOYEE_NAME) " +
												"    || '.' " +
												"    || UPPER(EMPLOYEE_INITIAL) AS EMPLOYEE_NAME " +
												"  FROM VIEW_EMPLOYEE2 " +
												"  )G " +
												"ON G.EMPLOYEE_ID=A.EMP_ID ORDER BY GROUPID,EMPID";*/
			
			
			sql2="SELECT ECSCODE, " +
					"  A.EMP_ID          AS EMPID, " +
					"  PAY_BILL_GROUP_ID AS GROUPID , " +
					"  MICR_CODE         AS DESTCODE, " +
					"  MICRCODE, " +
					"  DECODE(LEDFOLIO,NULL,' ' ,LEDFOLIO) AS LEDFOLIO, " +
					"  EMP_BANK_ACCOUNT_NO                 AS DESTACNO, " +
					"  EMPLOYEE_NAME                       AS DESTNAME, " +
					"  SPONSOR, " +
					"  USERNO, " +
					"  USERNAME, " +
					"  PAY_BILL_GROUP_ID " +
					"  ||'/' " +
					"  ||DECODE(LENGTH(A.EMP_ID),4,' ' " +
					"  ||A.EMP_ID,A.EMP_ID) " +
					"  ||DECODE(LENGTH(extract( MONTH FROM ecs_trans_date)),1,'0' " +
					"  ||extract( MONTH FROM ecs_trans_date),extract( MONTH FROM ecs_trans_date)) " +
					"  ||TO_CHAR(ecs_trans_date, 'YY')                          AS U_CR_REF, " +
					"  HRM_PAY_EMP_GET_ECS_AMT(ecs_amount, 0, AMT_FIELD_LENGTH) AS AMTNUM " +
					"FROM " +
					"  (SELECT ecs_trans_date, " +
					"    employee_id AS emp_id, " +
					"    ecs_amount " +
					"  FROM HRM_PAY_ADHOC_BILL_TRN " +
					"  WHERE ecs_trans_date = to_date('"+ecs_trns_dt+"','dd/mm,yyyy') " +
					"  AND ecs_amount       > 0 " +
					"  )A " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    ACCOUNTING_FOR_OFFICE_ID, " +
					"    PAY_BILL_GROUP_ID " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  )B " +
					"ON A.EMP_id =B.EMPloyee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT OFFICE_ID, " +
					"    ECSCODE, " +
					"    MICRCODE, " +
					"    LEDFOLIO, " +
					"    SPONSOR, " +
					"    USERNO, " +
					"    USERNAME, " +
					"    FILLER_LENGTH, " +
					"    REF_FIELD_LENGTH, " +
					"    AMT_FIELD_LENGTH " +
					"  FROM HRM_PAY_ECS_REPO_CONF_MST " +
					"  )D " +
					"ON D.OFFICE_ID=B.ACCOUNTING_FOR_OFFICE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    BANK_BRANCH_ID, " +
					"    BANK_ID, " +
					"    EMP_BANK_ACCOUNT_NO " +
					"  FROM HRM_PAY_EMP_BANK_AC_MST " +
					"  )E " +
					"ON E.EMPLOYEE_ID=A.EMP_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT BANK_ID, " +
					"    BANK_BRANCH_ID, " +
					"    MICR_CODE, " +
					"    IFSC_CODE " +
					"  FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
					"  )F " +
					"ON F.BANK_ID        =E.BANK_ID " +
					"AND F.BANK_BRANCH_ID=E.BANK_BRANCH_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    UPPER(EMPLOYEE_NAME) " +
					"    || '.' " +
					"    || UPPER(EMPLOYEE_INITIAL) AS EMPLOYEE_NAME " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )G " +
					"ON G.EMPLOYEE_ID=A.EMP_ID " +
					"ORDER BY GROUPID, " +
					"  EMPID";

			
			System.out.println(sql2);				
			Statement st = connection.createStatement();  
			result =null;
			result = st.executeQuery(sql2);

		
			
	
			
			
			
			

			
		

			
			
			if(output.equalsIgnoreCase("EXCEL"))
			{
			response.setContentType("application/vnd.ms-excel");
	        response.setHeader ("Content-Disposition", "attachment;filename=\"ECS.xls\"");
	        ServletOutputStream fileOut = response.getOutputStream();
	        HSSFRow row=null;
			
			
			HSSFWorkbook hwb   =    new HSSFWorkbook();
			HSSFSheet    sheet =    hwb.createSheet("new sheet");

			HSSFRow rowhead=   sheet.createRow((short)0);
			int j=0;
			rowhead.createCell((short) 0).setCellValue("ECSCODE");
			rowhead.createCell((short) 1).setCellValue("DESTCODE");
			rowhead.createCell((short) 2).setCellValue("MICRCODE");
			rowhead.createCell((short) 3).setCellValue("LEDFOLIO");
			rowhead.createCell((short) 4).setCellValue("DESTACNO");
			rowhead.createCell((short) 5).setCellValue("DESTNAME");
			rowhead.createCell((short) 6).setCellValue("SPONSOR");
			rowhead.createCell((short) 7).setCellValue("USERNO");
			rowhead.createCell((short) 8).setCellValue("USERNAME");
			rowhead.createCell((short) 9).setCellValue("U_CR_REF");
			rowhead.createCell((short) 10).setCellValue("AMTNUM");
			rowhead.createCell((short) 11).setCellValue("FILLER");		
			
			j++;
	        while(result.next()) {
				row=   sheet.createRow((short)j);
				
				String ECSCODE=result.getString("ECSCODE");
				String DESTCODE=result.getString("DESTCODE");
				String MICRCODE=result.getString("MICRCODE");
				String LEDFOLIO=result.getString("LEDFOLIO");
				String DESTACNO=result.getString("DESTACNO");
				String DESTNAME=result.getString("DESTNAME");
				String SPONSOR=result.getString("SPONSOR");
				String USERNO=result.getString("USERNO");
				String USERNAME=result.getString("USERNAME");
				String U_CR_REF=result.getString("U_CR_REF");
				String AMTNUM=result.getString("AMTNUM");
				
			
				
				row.createCell((short) 0).setCellValue(ECSCODE);
				row.createCell((short) 1).setCellValue(DESTCODE);
				row.createCell((short) 2).setCellValue(MICRCODE);
				row.createCell((short) 3).setCellValue(LEDFOLIO);
				row.createCell((short) 4).setCellValue(DESTACNO);
				row.createCell((short) 5).setCellValue(DESTNAME);
				row.createCell((short) 6).setCellValue(SPONSOR);
				row.createCell((short) 7).setCellValue(USERNO);
				row.createCell((short) 8).setCellValue(USERNAME);
				row.createCell((short) 9).setCellValue(U_CR_REF);
				row.createCell((short) 10).setCellValue(AMTNUM);
				row.createCell((short) 11).setCellValue("");
				
				
				
				
				j++;
			}
	        
			hwb.write(fileOut);
			fileOut.close();
			}
			else if(output.equalsIgnoreCase("DBF"))
			{
//				response.setContentType("application/dbf");
//		        response.setHeader ("Content-Disposition", "attachment;filename=\"ECS.dbf\"");
//		        ServletOutputStream fileOut = response.getOutputStream();
		        
		        DBFField fields[] = new DBFField[12];
		        fields[0] = new DBFField();
			    fields[0].setName( "ECSCODE");
			    fields[0].setDataType( DBFField.FIELD_TYPE_C);
			    fields[0].setFieldLength(2);
			    
			    fields[1] = new DBFField();
			    fields[1].setName( "DESTCODE");
			    fields[1].setDataType( DBFField.FIELD_TYPE_C);
			    fields[1].setFieldLength(9);
			    
			    fields[2] = new DBFField();
			    fields[2].setName( "MICRCODE");
			    fields[2].setDataType( DBFField.FIELD_TYPE_C);
			    fields[2].setFieldLength(2);
			    
			    fields[3] = new DBFField();
			    fields[3].setName( "LEDFOLIO");
			    fields[3].setDataType( DBFField.FIELD_TYPE_C);
			    fields[3].setFieldLength(3);
			    
			    fields[4] = new DBFField();
			    fields[4].setName( "DESTACNO");
			    fields[4].setDataType( DBFField.FIELD_TYPE_C);
			    fields[4].setFieldLength(15);
			    
			    fields[5] = new DBFField();
			    fields[5].setName( "DESTNAME");
			    fields[5].setDataType( DBFField.FIELD_TYPE_C);
			    fields[5].setFieldLength(40);
			    
			    fields[6] = new DBFField();
			    fields[6].setName( "SPONSOR");
			    fields[6].setDataType( DBFField.FIELD_TYPE_C);
			    fields[6].setFieldLength(9);
			    
			    fields[7] = new DBFField();
			    fields[7].setName( "USERNO");
			    fields[7].setDataType( DBFField.FIELD_TYPE_C);
			    fields[7].setFieldLength(7);
			    
			    fields[8] = new DBFField();
			    fields[8].setName( "USERNAME");
			    fields[8].setDataType( DBFField.FIELD_TYPE_C);
			    fields[8].setFieldLength(20);
			    
			    fields[9] = new DBFField();
			    fields[9].setName( "U_CR_REF");
			    fields[9].setDataType( DBFField.FIELD_TYPE_C);
			    fields[9].setFieldLength(13);
			    
			    fields[10] = new DBFField();
			    fields[10].setName( "AMTNUM");
			    fields[10].setDataType( DBFField.FIELD_TYPE_C);
			    fields[10].setFieldLength(13);
			    
			    fields[11] = new DBFField();
			    fields[11].setName( "FILLER");
			    fields[11].setDataType( DBFField.FIELD_TYPE_C);
			    fields[11].setFieldLength(23);
			    
//		        JDBField[] fields = {
//			            new JDBField("ECSCODE", 'C', 2, 0),
//			            new JDBField("DESTCODE", 'C', 9, 0),
//			            new JDBField("MICRCODE", 'C', 2, 0),
//			            new JDBField("LEDFOLIO", 'C', 3, 0),
//			            new JDBField("DESTACNO", 'C', 15, 0),
//			            new JDBField("DESTNAME", 'C', 40, 0),
//			            new JDBField("SPONSOR", 'C', 9, 0),
//			            new JDBField("USERNO", 'C', 7, 0),
//			            new JDBField("USERNAME", 'C', 20, 0),
//			            new JDBField("U_CR_REF", 'C', 13, 0),
//			            new JDBField("AMTNUM", 'C', 13, 0),
//			            new JDBField("FILLER", 'C', 23, 0)
//			        };

			    DBFWriter writer = new DBFWriter();
			    writer.setFields( fields);
		        while(result.next()) {
					
		        	Object rows[] = new Object[12];
					String ECSCODE=result.getString("ECSCODE");
					String DESTCODE=result.getString("DESTCODE");
					String MICRCODE=result.getString("MICRCODE");
					String LEDFOLIO=result.getString("LEDFOLIO");
					String DESTACNO=result.getString("DESTACNO");
					String DESTNAME=result.getString("DESTNAME");
					String SPONSOR=result.getString("SPONSOR");
					String USERNO=result.getString("USERNO");
					String USERNAME=result.getString("USERNAME");
					String U_CR_REF=result.getString("U_CR_REF");
					String AMTNUM=result.getString("AMTNUM");			
					
					rows[0]=ECSCODE;
					rows[1]=DESTCODE;
					rows[2]=MICRCODE;
					rows[3]=LEDFOLIO;
					rows[4]=DESTACNO;
					rows[5]=DESTNAME;
					rows[6]=SPONSOR;
					rows[7]=USERNO;
					rows[8]=USERNAME;
					rows[9]=U_CR_REF;
					rows[10]=AMTNUM;
					rows[11]="";
					
					try
					{
					
						writer.addRecord( rows);
					}
					catch(Exception e)
					{
						System.out.println("Exception addrecords :"+e);
					}
					
				}

		        
		        response.setHeader ("Content-Disposition", "attachment;filename=\"ECS.dbf\"");
			       
			    writer.write( response.getOutputStream());
			    response.getOutputStream().close();
			       

			}
			else
			{
				 ServletOutputStream fileOut = response.getOutputStream();
				response.setContentType("application/text");
		        response.setHeader ("Content-Disposition", "attachment;filename=\"ECS.txt\"");
		        String [] text=new String[1000];
		       int j=0;
		        while(result.next()) {
					
					
					String ECSCODE=result.getString("ECSCODE");
					String DESTCODE=result.getString("DESTCODE");
					String MICRCODE=result.getString("MICRCODE");
					String LEDFOLIO=result.getString("LEDFOLIO");
					String DESTACNO=result.getString("DESTACNO");
					String DESTNAME=result.getString("DESTNAME");
					String SPONSOR=result.getString("SPONSOR");
					String USERNO=result.getString("USERNO");
					String USERNAME=result.getString("USERNAME");
					String U_CR_REF=result.getString("U_CR_REF");
					String AMTNUM=result.getString("AMTNUM");
					
					text[j]=text[j]+ECSCODE+DESTCODE+MICRCODE+LEDFOLIO+DESTACNO+DESTNAME;
					text[j]=text[j]+SPONSOR+USERNO+USERNAME+U_CR_REF+AMTNUM;
					
					j++;
				}
			      
			      
			
		        PrintWriter out=response.getWriter();
				for(int m=0;m<j;m++)
					out.println(text[m]);
				
				out.close();
			}
			}
			catch(Exception e)
			{
				
			}
	    
	}

}
