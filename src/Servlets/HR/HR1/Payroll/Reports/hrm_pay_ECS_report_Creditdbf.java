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
public class hrm_pay_ECS_report_Creditdbf extends HttpServlet {
	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	   
	   String sub_type="";
	   String acc_no="",netpay="",name="",employee_id="",bname="",braname="";
		
	/**
     * @see HttpServlet#HttpServlet()
     */
    public hrm_pay_ECS_report_Creditdbf() {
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
			int cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
			int eff_year=Integer.parseInt(request.getParameter("eff_year"));
			int eff_month=Integer.parseInt(request.getParameter("eff_month"));
			String output=request.getParameter("output");
		
	
			String sql2="SELECT ECSCODE,A.EMPLOYEE_ID as EMPID,PAY_BILL_GROUP_ID AS GROUPID , " +
					"  MICR_CODE AS DESTCODE, " +
					"  MICRCODE, " +
					"  LEDFOLIO,PAY_BILL_SUB_GROUP_ID, " +
					
					" CASE " +
					" WHEN ECSEMPID IS NOT NULL THEN " +
					"  '0'|| CAST( EMP_BANK_ACCOUNT_NO AS VARCHAR ) " +
					" ELSE " +
					"  CAST( EMP_BANK_ACCOUNT_NO AS VARCHAR ) " +
					" END " +
					" AS " +
					"  DESTACNO," +
					
					//"  EMP_BAN_ACCOUNT_NO_STRING AS DESTACNO, " +
					"  EMPLOYEE_NAME       AS DESTNAME, " +
					"  SPONSOR, " +
					"  USERNO, " +
					"  USERNAME, " +
					"  PAY_BILL_GROUP_ID " +
					"  ||'/'|| " +
			"case when (LENGTH(A.EMPLOYEE_ID::varchar)=4) then ' '||A.EMPLOYEE_ID::varchar "
			+ " else A.EMPLOYEE_ID::varchar end "
			+ "" +
					
					"  ||TRIM(PAY_PROCESS_MONTH) " +
					"  ||PAY_PROCESS_YEAR                                                       AS U_CR_REF, " +
					"  HRM_PAY_EMP_GET_ECS_AMT(EARNINGS_TOTAL::int,DEDUCTION_TOTAL::int,AMT_FIELD_LENGTH::int) AS AMTNUM " +
					"FROM " +
					"  (SELECT EMPLOYEE_ID, " +
					"    ACCOUNTING_FOR_OFFICE_ID, " +
					"    PAY_BILL_GROUP_ID,PAY_BILL_SUB_GROUP_ID, " +
					"    TO_CHAR(PAY_PROCESS_MONTH,'00') AS PAY_PROCESS_MONTH, " +
					"    SUBSTR(PAY_PROCESS_YEAR::varchar,3,4)    AS PAY_PROCESS_YEAR , " +
					"    PAY_PROCESS_ID " +
					"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
					"  WHERE PAY_PROCESS_ID IN " +
					"    (SELECT PAY_PROCESS_ID " +
					"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
					"    WHERE PAY_PROCESS_YEAR      ="+eff_year+ 
					"    AND PAY_PROCESS_MONTH       ="+eff_month+ 
					"    AND ACCOUNTING_FOR_OFFICE_ID="+cmbOffice_code+ 
					"    AND BILL_TYPE_ID            ='REG' " +
					"    )   AND PAY_BILL_SUB_GROUP_ID is NOT NULL " +
					"  )A " +
					"JOIN " +
					"  (SELECT SUM(PAY_ELEMENT_VALUE) AS EARNINGS_TOTAL, " +
					"    EMPLOYEE_ID, " +
					"    SALARY_PROCESS_ID " +
					"  FROM HRM_PAY_EMP_EARNINGS_TRN " +
					"  GROUP BY EMPLOYEE_ID, " +
					"    SALARY_PROCESS_ID " +
					"  )B " +
					"ON A.EMPLOYEE_ID       =B.EMPLOYEE_ID " +
					"AND B.SALARY_PROCESS_ID=A.PAY_PROCESS_ID " +
					"AND EARNINGS_TOTAL    <>0 " +
					"LEFT OUTER JOIN " +
					"  (SELECT SUM(PAY_ELEMENT_VALUE) AS DEDUCTION_TOTAL, " +
					"    EMPLOYEE_ID, " +
					"    PAY_PROCESS_ID " +
					"  FROM HRM_PAY_EMP_RECOVERY_VIEW " +
					"  GROUP BY EMPLOYEE_ID, " +
					"    PAY_PROCESS_ID " +
					"  )C " +
					"ON A.EMPLOYEE_ID    =C.EMPLOYEE_ID " +
					"AND C.PAY_PROCESS_ID=A.PAY_PROCESS_ID " +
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
					"ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    BANK_BRANCH_ID, " +
					"    BANK_ID, " +
					"    EMP_BANK_ACCOUNT_NO " +
					"  FROM HRM_PAY_EMP_BANK_AC_MST " +
					"  )E " +
					"ON E.EMPLOYEE_ID=A.EMPLOYEE_ID " +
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
					" ON G.EMPLOYEE_ID=A.EMPLOYEE_ID " +
					" LEFT OUTER JOIN " +
					 " (SELECT employee_id as ECSEMPID FROM HRM_PAY_ECS_SPL_EMP " +
					 " )ECS ON A.employee_id=ECS.ECSEMPID " +
					" ORDER BY GROUPID,EMPID ";
			
			
			//Test da arrear dbf [17-10-2025]//
//			String	sql2="		SELECT\n"
//					+ "						'22' AS ECSCODE,\n"
//					+ "DA_ARR.EMPLOYEE_ID as   EMPID,\n"
//					+ "	BRN.MICR_CODE AS DESTCODE,\n"
//					+ "	CONF.MICRCODE::TEXT MICRCODE,\n"
//					+ "	CONF.LEDFOLIO::TEXT \"LEDFOLIO\" ,\n"
//					+ "	DA_ARR.PAYBILL_GROUP_ID as PAY_BILL_SUB_GROUP_ID,\n"
//					+ "		CASE\n"
//					+ "		\n"
//					+ "		WHEN ECSEMPID IS NOT NULL THEN\n"
//					+ "		'0' || CAST ( EMP_BANK_ACCOUNT_NO AS VARCHAR ) ELSE CAST ( EMP_BANK_ACCOUNT_NO AS VARCHAR ) \n"
//					+ "	END AS \"DESTACNO\",\n"
//					+ "		EMPLOYEE_NAME::TEXT AS \"DESTNAME\",\n"
//					+ "			CONF.SPONSOR::TEXT AS \"SPONSOR\",\n"
//					+ "	USERNO::TEXT AS \"USERNO\",\n"
//					+ "USERNAME::TEXT AS \"USERNAME\",\n"
//					+ "	'0'||DA_ARR.PAYBILL_GROUP_ID || '/' ||\n"
//					+ "CASE\n"
//					+ "		\n"
//					+ "		WHEN ( LENGTH ( DA_ARR.EMPLOYEE_ID :: VARCHAR ) = 4 ) THEN\n"
//					+ "		' ' || DA_ARR.EMPLOYEE_ID :: VARCHAR ELSE DA_ARR.EMPLOYEE_ID :: VARCHAR \n"
//					+ "	END || TRIM ( '10' ) || '2025' AS \"U_CR_REF\",\n"
//					+ "	HRM_PAY_EMP_GET_ECS_AMT ( DA_ARR.NET :: INT, 0 :: INT, 13 :: INT )::VARCHAR  AS \"AMTNUM\" ,\n"
//					+ "	NULL AS \"FILLER\" \n"
//					+ "	\n"
//					+ "FROM\n"
//					+ "	TEMP_DA_ARREAR_55 DA_ARR\n"
//					+ "	LEFT JOIN HRM_PAY_EMP_BANK_AC_MST BNK ON BNK.employee_id = DA_ARR.employee_id\n"
//					+ "	LEFT JOIN HRM_PAY_GLOBAL_BANK_BRANCH_MST BRN ON BRN.BANK_ID = BNK.BANK_ID AND  BRN.BANK_BRANCH_ID = BNK.BANK_BRANCH_ID\n"
//					+ "	LEFT JOIN HRM_PAY_ECS_REPO_CONF_MST CONF ON CONF.OFFICE_ID = DA_ARR.OFFICE_ID \n"
//					+ "	LEFT OUTER JOIN ( SELECT employee_id AS ECSEMPID FROM HRM_PAY_ECS_SPL_EMP ) ECS ON ECS.ECSEMPID  = DA_ARR.employee_id \n"
//					+ "	LEFT OUTER JOIN ( SELECT EMPLOYEE_ID, UPPER ( EMPLOYEE_NAME ) || '.' || UPPER ( EMPLOYEE_INITIAL ) AS EMPLOYEE_NAME FROM VIEW_EMPLOYEE2 ) G ON G.EMPLOYEE_ID = DA_ARR.EMPLOYEE_ID\n";
			
			
			System.out.println("----"+sql2);				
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
