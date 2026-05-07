package Servlets.HR.HR1.Payroll.Reports;



import java.io.File;
import java.io.IOException;
import java.io.OutputStream;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;


import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;

import com.linuxense.javadbf.DBFField;
import com.linuxense.javadbf.DBFWriter;



public class Hrm_LTA_finYear_ECF_Report extends HttpServlet 
{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection=null;
    PreparedStatement ps=null;
    ResultSet rs=null;
    public void init(ServletConfig config) throws ServletException 
    {
        super.init(config);
    }

    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws ServletException,
                                                            IOException
      { 
    	 
    	 
    	try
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
//    	         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
    	         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connections
    	         Class.forName(strDriver.trim());
    	         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
    	     }
    	     catch(Exception e) {
    	         System.out.println("Exception in connection..."+e);
    	     }   
        	
    		String output=request.getParameter("output");
    		
    		System.out.println("output in "+output);
    		
    		
    	//	int off_id=0;
    		int a_code=0;
    		String fromYear="";
    		String toYear="";
    		String lta_type="";

    		
    		

    	   String	fin_year=request.getParameter("fin_year");  	    
    	   String[] finyear= fin_year.split("-");
    	   fromYear=finyear[0];
    	   toYear=finyear[1];
    	   lta_type=request.getParameter("lta_type");
    		 
    		
    		int loancode=0;
    		 String s="SELECT LTA_CODE, " +
    		"  LTA_DESC, " +
    		"  AC_HEAD_CODE " +
    		" FROM HRM_LTA_TYPE_MST " +
    		" WHERE LTA_CODE='"+lta_type+"'";
    		 PreparedStatement ps1=connection.prepareStatement(s);
    		ResultSet rs1=ps1.executeQuery();
    		//System.out.println("---->"+s);
    		 while(rs1.next()){
    		     loancode=rs1.getInt("AC_HEAD_CODE");
    		 }
    		
    		String sql="";
    		
    		
    		sql="SELECT A.LTA_CODE, " +
    				"  LTA_DESC, " +
    				"  EMPNAME, " +
    				"  OLD_LOAN_CODE, " +
    				"  AC_HEAD_CODE, " +
    				"  A.ACCOUNTING_UNIT_ID, " +
    				"  A.ACCOUNTING_FOR_OFFICE_ID, " +
    				"  OFFICE_NAME, " +
    				"  A.EMPLOYEE_ID, " +
    				"  DESIGNATION, " +
    				"  TB_DATA, " +
    				"  CASE " +
    				"    WHEN A.PROCESS_MONTH=1 " +
    				"    THEN 'January' " +
    				"    WHEN A.PROCESS_MONTH=2 " +
    				"    THEN 'February' " +
    				"    WHEN A.PROCESS_MONTH=3 " +
    				"    THEN 'March' " +
    				"    WHEN A.PROCESS_MONTH=4 " +
    				"    THEN 'April' " +
    				"    WHEN A.PROCESS_MONTH=5 " +
    				"    THEN 'May' " +
    				"    WHEN A.PROCESS_MONTH=6 " +
    				"    THEN 'June' " +
    				"    WHEN A.PROCESS_MONTH=7 " +
    				"    THEN 'July' " +
    				"    WHEN A.PROCESS_MONTH=8 " +
    				"    THEN 'August' " +
    				"    WHEN A.PROCESS_MONTH=9 " +
    				"    THEN 'September' " +
    				"    WHEN A.PROCESS_MONTH=10 " +
    				"    THEN 'October' " +
    				"    WHEN A.PROCESS_MONTH=11 " +
    				"    THEN 'November' " +
    				"    WHEN A.PROCESS_MONTH=12 " +
    				"    THEN 'December' " +
    				"  END AS MONTH_NAME, " +
    				"  A.PROCESS_YEAR, " +
    				"  A.PROCESS_MONTH, " +
    				"  PAY_PROCESS_ID, " +
    				"  LOAN_ADVANCE_AMOUNT, " +
    				"  TOTAL_NO_INSTALMENTS , " +
    				"  (AMT_RECOVD_UPTO_PRV_MONTH+AMT_RECOVD_DUR_MONTH) AS AMTREC, " +
    				"  AMT_RECOVD_DUR_MONTH, " +
    				"  BAL_TO_BE_RECOVERED, " +
    				"  CURRENT_INST_NO, " +
    				"  (TOTAL_NO_INSTALMENTS-CURRENT_INST_NO)                                  AS BAL_INST, " +
    				"  (LOAN_ADVANCE_AMOUNT -(AMT_RECOVD_UPTO_PRV_MONTH+AMT_RECOVD_DUR_MONTH)) AS BAL_AMT, " +
    				"  CNT " +
    				" FROM " +
    				"  (SELECT LTA_CODE, " +
    				"    ACCOUNTING_UNIT_ID, " +
    				"    ACCOUNTING_FOR_OFFICE_ID, " +
    				"    EMPLOYEE_ID, " +
    				"    PROCESS_YEAR, " +
    				"    PROCESS_MONTH, " +
    				"    PAY_PROCESS_ID, " +
    				"    AMOUNT_RECOVERED, " +
    				"    PAY_ELEMENT_ID, " +
    				"    Hrm_Lta_Get_Tb_Data(ACCOUNTING_UNIT_ID,PROCESS_YEAR, PROCESS_MONTH,LTA_CODE) AS TB_DATA " +
    				"  FROM HRM_LTA_RECOVERY_TRN " +
    				"  WHERE AMOUNT_RECOVERED IS NOT NULL " +
    				"  AND LTA_CODE            ='"+lta_type+"' " +
    				"  AND ( (PROCESS_YEAR     ="+fromYear+" " +
    				"  AND PROCESS_MONTH      IN (4,5,6,7,8,9,10,11,12)) " +
    				"  OR (PROCESS_YEAR        ="+toYear+" " +
    				"  AND PROCESS_MONTH      IN (1,2,3)) ) " +
    				"  ) A " +
    				" LEFT OUTER JOIN " +
    				"  (SELECT EMPLOYEE_ID, " +
    				"    LTA_CODE, " +
    				"    PROCESS_YEAR, " +
    				"    PROCESS_MONTH, " +
    				"    COUNT(*) AS CNT " +
    				"  FROM HRM_LTA_RECOVERY_TRN " +
    				"  WHERE AMOUNT_RECOVERED IS NOT NULL " +
    				"  GROUP BY EMPLOYEE_ID, " +
    				"    LTA_CODE, " +
    				"    PROCESS_YEAR, " +
    				"    PROCESS_MONTH " +
    				"  )F " +
    				" ON A.EMPLOYEE_ID   =F.EMPLOYEE_ID " +
    				" AND A.LTA_CODE     =F.LTA_CODE " +
    				" AND A.PROCESS_YEAR =F.PROCESS_YEAR " +
    				" AND A.PROCESS_MONTH=F.PROCESS_MONTH " +
    				" LEFT OUTER JOIN " +
    				"  (SELECT EMPLOYEE_ID, " +
    				"    EMPLOYEE_NAME " +
    				"    || '.' " +
    				"    || EMPLOYEE_INITIAL AS EMPNAME, " +
    				"    DESIGNATION " +
    				"  FROM VIEW_EMPLOYEE2 " +
    				"  ) B " +
    				" ON A.EMPLOYEE_ID=B.EMPLOYEE_ID " +
    				" LEFT OUTER JOIN " +
    				"  (SELECT LTA_CODE,OLD_LOAN_CODE,LTA_DESC,AC_HEAD_CODE FROM HRM_LTA_TYPE_MST " +
    				"  )C " +
    				" ON C.LTA_CODE=A.LTA_CODE " +
    				" LEFT OUTER JOIN " +
    				" (SELECT EMPLOYEE_ID, designation_id FROM hrm_emp_current_posting " +
    				" )cur ON A.EMPLOYEE_ID=cur.EMPLOYEE_ID " +
    				" LEFT OUTER JOIN " +
    				"  (SELECT OFFICE_ID , OFFICE_NAME FROM COM_MST_OFFICES " +
    				"  )D " +
    				" ON D.OFFICE_ID=A.ACCOUNTING_FOR_OFFICE_ID " +
    				" LEFT OUTER JOIN " +
    				"  (SELECT EMPLOYEE_ID, " +
    				"    SALARY_PROCESS_ID, " +
    				"    PAY_ELEMENT_ID, " +
    				"    LOAN_ADVANCE_AMOUNT, " +
    				"    TOTAL_NO_INSTALMENTS , " +
    				"    AMT_RECOVD_UPTO_PRV_MONTH, " +
    				"    AMT_RECOVD_DUR_MONTH, " +
    				"    BAL_TO_BE_RECOVERED, " +
    				"    CURRENT_INST_NO " +
    				"  FROM HRM_PAY_EMP_RECOVERY_TRN " +
    				"  WHERE IS_RECOVERY_EFFECTED !='N' " +
    				"  )E " +
    				" ON E.EMPLOYEE_ID          =A.EMPLOYEE_ID " +
    				" AND A.PAY_PROCESS_ID      =E.SALARY_PROCESS_ID " +
    				" AND A.PAY_ELEMENT_ID      =E.PAY_ELEMENT_ID " +
    				" WHERE CURRENT_INST_NO    IS NOT NULL " +
    				" AND AMT_RECOVD_DUR_MONTH IS NOT NULL " +
    				" ORDER BY A.ACCOUNTING_FOR_OFFICE_ID,designation_id,A.EMPLOYEE_ID,A.PROCESS_YEAR, A.PROCESS_MONTH" ;
    		Statement st = connection.createStatement();  
		    ResultSet 	result =null;
			result = st.executeQuery(sql);
    		System.out.println("sql----->"+sql);
    		if(output.equalsIgnoreCase("EXCEl")){
				generateExcelReport(request,response,sql,connection,fromYear,toYear);           	
			}
    		
    		
    		 try{
    		      	File reportFile=null;
    		      	reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/excelReport.jasper"));
    		      	 if (!reportFile.exists())
    	              {
    	                  
    	                  throw new JRRuntimeException("File J not found. The report design must be compiled first.");
    	              }
    		      	JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
    		      	  Map map=new HashMap();
    		      	  map.put("qry",sql);
    	              /*map.put("lta_type",lta_type);
    	              map.put("fromYear",fromYear);
    	              map.put("toYear",toYear);*/
    	              JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
    	              
    	              if (output.equalsIgnoreCase("PDF")){           	  
    	             	  byte buf[] =
    	                         	JasperExportManager.exportReportToPdf(jasperPrint);                                   
    	                         response.setContentType("application/pdf");
    	                         response.setContentLength(buf.length);
    	                         response.setHeader ("Content-Disposition", "attachment;filename=\"LTA ECS Report.pdf\"");
    	                         OutputStream out = response.getOutputStream();
    	                         out.write(buf, 0, buf.length);
    	                         out.close();
    	              }
    	              else if(output.equalsIgnoreCase("DBF")){
    	  		        
    	  		        DBFField fields[] = new DBFField[19];
    	  		        fields[0] = new DBFField();
    	  			    fields[0].setName( "Sl.No");
    	  			    fields[0].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[0].setFieldLength(3);
    	  			    
    	  			    fields[1] = new DBFField();
    	  			    fields[1].setName( "Emp Code");
    	  			    fields[1].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[1].setFieldLength(5);
    	  			    
    	  			    fields[2] = new DBFField();
    	  			    fields[2].setName( "Emp Name");
    	  			    fields[2].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[2].setFieldLength(40);
    	  			    
    	  			    fields[3] = new DBFField();
    	  			    fields[3].setName( "Desig");
    	  			    fields[3].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[3].setFieldLength(70);
    	  			    
    	  			    fields[4] = new DBFField();
    	  			    fields[4].setName( "OffName");
    	  			    fields[4].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[4].setFieldLength(70);
    	  			    
    	  			    fields[5] = new DBFField();
    	  			    fields[5].setName( "LTA Code");
    	  			    fields[5].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[5].setFieldLength(10);
    	  			    
    	  			    fields[6] = new DBFField();
    	  			    fields[6].setName( "LTA Desc");
    	  			    fields[6].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[6].setFieldLength(30);
    	  			    
    	  			    fields[7] = new DBFField();
    	  			    fields[7].setName( "OldLoan ");
    	  			    fields[7].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[7].setFieldLength(3);
    	  			    
    	  			    fields[8] = new DBFField();
    	  			    fields[8].setName( "Unit Id");
    	  			    fields[8].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[8].setFieldLength(3);
    	  			    
    	  			    fields[9] = new DBFField();
    	  			    fields[9].setName( "LoanAd Amt");
    	  			    fields[9].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[9].setFieldLength(10);
    	  			    
    	  			    fields[10] = new DBFField();
    	  			    fields[10].setName( "Amt Recov");
    	  			    fields[10].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[10].setFieldLength(10);
    	  			    
    	  			    fields[11] = new DBFField();
    	  			    fields[11].setName( "AmtRec Mth");
    	  			    fields[11].setDataType( DBFField.FIELD_TYPE_C);
    	  			    fields[11].setFieldLength(10);
    	  			    
	    	  			fields[12] = new DBFField();
	  	  			    fields[12].setName( "Bal Amt");
	  	  			    fields[12].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[12].setFieldLength(10);
	  	  			      
		  	  			fields[13] = new DBFField();
	  	  			    fields[13].setName( "Total Inst");
	  	  			    fields[13].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[13].setFieldLength(3);
	  	  			    
		  	  			fields[14] = new DBFField();
	  	  			    fields[14].setName( "Cur Inst");
	  	  			    fields[14].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[14].setFieldLength(3);
		  	  			    
		  	  			fields[15] = new DBFField();
	  	  			    fields[15].setName( "Bal Inst");
	  	  			    fields[15].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[15].setFieldLength(3);
	  	  			    
		  	  			fields[16] = new DBFField();
	  	  			    fields[16].setName( "Bal Amt");
	  	  			    fields[16].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[16].setFieldLength(10);
	  	  			    
		  	  			fields[17] = new DBFField();
	  	  			    fields[17].setName( "Pro Year");
	  	  			    fields[17].setDataType( DBFField.FIELD_TYPE_C);
	  	  			    fields[17].setFieldLength(4);
	  	  			    
	  	  		     	fields[18] = new DBFField();
		  			    fields[18].setName( "Proc Month");
		  			    fields[18].setDataType( DBFField.FIELD_TYPE_C);
		  			    fields[18].setFieldLength(15);
	  	  			    
	    	  			    
//    	  		        JDBField[] fields = {
//    	  			            new JDBField("ECSCODE", 'C', 2, 0),
//    	  			            new JDBField("DESTCODE", 'C', 9, 0),
//    	  			            new JDBField("MICRCODE", 'C', 2, 0),
//    	  			            new JDBField("LEDFOLIO", 'C', 3, 0),
//    	  			            new JDBField("DESTACNO", 'C', 15, 0),
//    	  			            new JDBField("DESTNAME", 'C', 40, 0),
//    	  			            new JDBField("SPONSOR", 'C', 9, 0),
//    	  			            new JDBField("USERNO", 'C', 7, 0),
//    	  			            new JDBField("USERNAME", 'C', 20, 0),
//    	  			            new JDBField("U_CR_REF", 'C', 13, 0),
//    	  			            new JDBField("AMTNUM", 'C', 13, 0),
//    	  			            new JDBField("FILLER", 'C', 23, 0)
//    	  			        };
		  			    String ltacode="";
						String ltadesc="";
						String empname="";
						String desig="";
						String oldloancode="";
						String ac_uid="";
						String offname="";
						String empcode="";
						String loanamt="";
						String totins="";
						String amtrec="";
						String amtdurmth="";
						String balrecmth="";
						String crtins="";
						String balins="";
						String balamt="";
						String proYear="";
						String mthname="";
						String slno="";
						int i=0;
    	  			    DBFWriter writer = new DBFWriter();
    	  			    writer.setFields( fields);
    	  		        while(result.next()) {
    	  					i++;
    	  		        	Object rows[] = new Object[19];
    	  		        	slno=""+i;
    	  		        	ltacode=result.getString("LTA_CODE");
    						ltadesc=result.getString("LTA_DESC");
    						empname=result.getString("EMPNAME");
    						desig=result.getString("DESIGNATION");
    						oldloancode=result.getString("OLD_LOAN_CODE");
    						ac_uid=result.getString("ACCOUNTING_UNIT_ID");
    						offname=result.getString("OFFICE_NAME");
    						empcode=result.getString("EMPLOYEE_ID");
    						loanamt=result.getString("LOAN_ADVANCE_AMOUNT");
    						totins=result.getString("TOTAL_NO_INSTALMENTS");
    						amtrec=result.getString("AMTREC");
    						amtdurmth=result.getString("AMT_RECOVD_DUR_MONTH");
    						balrecmth=result.getString("BAL_TO_BE_RECOVERED");
    						crtins=result.getString("CURRENT_INST_NO");
    						balins=result.getString("BAL_INST");
    						balamt=result.getString("BAL_AMT");
    						proYear =result.getString("PROCESS_YEAR");
    						mthname=result.getString("MONTH_NAME");		
    	  					
    	  					rows[0]=slno;
    	  					rows[1]=empcode;
    	  					rows[2]=empname;
    	  					rows[3]=desig;
    	  					rows[4]=offname;
    	  					rows[5]=ltacode;
    	  					rows[6]=ltadesc;
    	  					rows[7]=oldloancode;
    	  					rows[8]=ac_uid;
    	  					rows[9]=loanamt;
    	  					rows[10]=amtrec;
    	  					rows[11]=amtdurmth;
    	  					rows[12]=balamt;
    	  					rows[13]=totins;
    	  					rows[14]=crtins;
    	  					rows[15]=balins;
    	  					rows[16]=balrecmth;
    	  					rows[17]=proYear;
    	  					rows[18]=mthname;
    	  					
    	  					
    	  					try{
    	  					
    	  						writer.addRecord(rows);
    	  					}
    	  					catch(Exception e){
    	  						System.out.println("Exception addrecords :"+e);
    	  						e.printStackTrace();
    	  					}
    	  					
    	  				}
    	  		        response.setHeader ("Content-Disposition", "attachment;filename=\"LTA ECS.dbf\"");   
    	  			    writer.write( response.getOutputStream());
    	  			    response.getOutputStream().close();
    	  			       

    	  			
    	              }
    		 }
    		 catch(Exception e){
    			 System.out.println("--->"+e);
    			 e.printStackTrace();
    		 }
    		
    				
    	}
    	catch(Exception e){
    		e.printStackTrace();
    	}
    	
    }


    

	@SuppressWarnings("deprecation")
	private void generateExcelReport(HttpServletRequest request,
			HttpServletResponse response, String sql,
			Connection connection2,String fromYear,String toYear) {
		// TODO Auto-generated method stub
		 Connection con=connection2;
		 try{
			// String montharray[]={"Jan","Feb","Mar","Apr","May","June","July","Aug","Sep","Oct","Nov","Dec"};
			 

			 int RowNo=0;
			 HSSFWorkbook hwb=new HSSFWorkbook();
			 HSSFCellStyle style = hwb.createCellStyle();
		     style.setFillBackgroundColor(HSSFColor.GREY_25_PERCENT.index);
			 HSSFSheet sheet =  hwb.createSheet("ServiceRecord");		
			 HSSFRow rowhead=  null;
			 HSSFFont font = hwb.createFont();
			 font.setColor(HSSFColor.BLUE.index);
			 font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			 style.setAlignment(style.ALIGN_CENTER);
		     style.setFont(font);
		     
		 	HSSFCellStyle style1 = hwb.createCellStyle();
			HSSFFont font1 = hwb.createFont();
			font1.setColor(HSSFColor.BROWN.index);
			font1.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style1.setAlignment(style1.ALIGN_CENTER);
			style1.setFont(font1);
		     
			HSSFCellStyle style2 = hwb.createCellStyle();
			HSSFFont font2 = hwb.createFont();
			font2.setColor(HSSFColor.BROWN.index);
			font2.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style2.setAlignment(style2.ALIGN_CENTER);
			style2.setFont(font2);
			
			HSSFCellStyle style3 = hwb.createCellStyle();
			HSSFFont font3 = hwb.createFont();
			font3.setColor(HSSFColor.BROWN.index);
			font3.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style3.setAlignment(style3.ALIGN_CENTER);
			style3.setFont(font3);
			
			HSSFCellStyle style4 = hwb.createCellStyle();
			HSSFFont font4 = hwb.createFont();
			font4.setColor(HSSFColor.BROWN.index);
			font4.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style4.setAlignment(style4.ALIGN_CENTER);
			style4.setFont(font4);
			
			HSSFCellStyle style5 = hwb.createCellStyle();
			HSSFFont font5 = hwb.createFont();
			font5.setColor(HSSFColor.BROWN.index);
			font5.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style5.setAlignment(style5.ALIGN_CENTER);
			style5.setFont(font5);
			
			HSSFCellStyle style6 = hwb.createCellStyle();
			HSSFFont font6 = hwb.createFont();
			font6.setColor(HSSFColor.BROWN.index);
			font6.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style6.setAlignment(style6.ALIGN_CENTER);
			style6.setFont(font6);
		     
			
			HSSFCellStyle style7 = hwb.createCellStyle();
			HSSFFont font7 = hwb.createFont();
			font7.setColor(HSSFColor.BROWN.index);
			font7.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style7.setAlignment(style7.ALIGN_CENTER);
			style7.setFont(font7);


			HSSFCellStyle style8 = hwb.createCellStyle();
			HSSFFont font8 = hwb.createFont();
			font8.setColor(HSSFColor.BROWN.index);
			font8.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style8.setFont(font8);
		     
			
			HSSFCellStyle style9 = hwb.createCellStyle();
			HSSFFont font9 = hwb.createFont();
			font9.setColor(HSSFColor.BROWN.index);
			font9.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style9.setFont(font9);
			
			
			HSSFCellStyle style10 = hwb.createCellStyle();
			HSSFFont font10 = hwb.createFont();
			font10.setColor(HSSFColor.BROWN.index);
			font10.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style10.setFont(font10);
			
			
			HSSFCellStyle style11 = hwb.createCellStyle();
			HSSFFont font11 = hwb.createFont();
			font11.setColor(HSSFColor.BROWN.index);
			font11.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style11.setFont(font11);
			
			HSSFCellStyle style12 = hwb.createCellStyle();
			HSSFFont font12 = hwb.createFont();
			font12.setColor(HSSFColor.BROWN.index);
			font12.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style12.setFont(font12);
			
			HSSFCellStyle style13 = hwb.createCellStyle();
			HSSFFont font13 = hwb.createFont();
			font13.setColor(HSSFColor.BROWN.index);
			font13.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style13.setFont(font13);
			
			HSSFCellStyle style14 = hwb.createCellStyle();
			HSSFFont font14 = hwb.createFont();
			font14.setColor(HSSFColor.BROWN.index);
			font14.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style14.setFont(font14);
			
			HSSFCellStyle style15 = hwb.createCellStyle();
			HSSFFont font15 = hwb.createFont();
			font15.setColor(HSSFColor.BROWN.index);
			font15.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style15.setFont(font15);
			
			
			HSSFCellStyle style16 = hwb.createCellStyle();
			HSSFFont font16 = hwb.createFont();
			font16.setColor(HSSFColor.BROWN.index);
			font16.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style16.setFont(font16);
			
			HSSFCellStyle style17 = hwb.createCellStyle();
			HSSFFont font17 = hwb.createFont();
			font17.setColor(HSSFColor.BROWN.index);
			font17.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style17.setFont(font17);
			
			
			HSSFCellStyle style18 = hwb.createCellStyle();
			HSSFFont font18 = hwb.createFont();
			font18.setColor(HSSFColor.BROWN.index);
			font18.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			//style8.setAlignment(style8.ALIGN_CENTER);
			style18.setFont(font18);
			
			
			
			 rowhead=   sheet.createRow((short)RowNo);
			 sheet.addMergedRegion(new Region(RowNo,(short)0,RowNo,(short)16));
			 HSSFCell cell=rowhead.createCell((short) 0);
			 cell.setCellValue("Long Term Advance ECS Report  "+fromYear+"-"+toYear+"");
			 cell.setCellStyle(style);
			 RowNo++;
			 rowhead=   sheet.createRow((short)RowNo);
			
			 HSSFCell cell1=rowhead.createCell((short) 0);
			 cell1.setCellValue("Sl.No");
			 cell1.setCellStyle(style1);
			 
			 HSSFCell cell2=rowhead.createCell((short) 1);
			 cell2.setCellValue("Employee Id");
			 cell2.setCellStyle(style2);
			 
			 HSSFCell cell3=rowhead.createCell((short) 2);
			 cell3.setCellValue("Employee Name");
			 cell3.setCellStyle(style3);
			 
			 HSSFCell cell4=rowhead.createCell((short) 3);
			 cell4.setCellValue("Designation");
			 cell4.setCellStyle(style4);
			 
			 HSSFCell cell5=rowhead.createCell((short) 4);
			 cell5.setCellValue("Office Name");
			 cell5.setCellStyle(style5);
			 
			 HSSFCell cell6=rowhead.createCell((short) 5);
			 cell6.setCellValue("LTA Code");
			 cell6.setCellStyle(style6);
			 
			 HSSFCell cell7=rowhead.createCell((short) 6);
			 cell7.setCellValue("LTA Description");
			 cell7.setCellStyle(style7);
			 
			 HSSFCell cell8=rowhead.createCell((short) 7);
     		 cell8.setCellValue("Old Loan Code");
			 cell8.setCellStyle(style7);
			 
			 
			 HSSFCell cell9=rowhead.createCell((short) 8);
			 cell9.setCellValue("ACCOUNTING UNIT ID");
			 cell9.setCellStyle(style8);
			 
			 HSSFCell cell10=rowhead.createCell((short) 9);
			 cell10.setCellValue("Loan Advance Amount");
			 cell10.setCellStyle(style9);
			 
			 HSSFCell cell11=rowhead.createCell((short) 10);
			 cell11.setCellValue("Amount Recoverd ");
			 cell11.setCellStyle(style10);
			 
			 HSSFCell cell12=rowhead.createCell((short) 11);
			 cell12.setCellValue("Amount Recoverd Duration Month ");
			 cell12.setCellStyle(style11);
			 
			 HSSFCell cell13=rowhead.createCell((short) 12);
			 cell13.setCellValue("Balance Amount to be Recoverd ");
			 cell13.setCellStyle(style12);
			 
			 HSSFCell cell14=rowhead.createCell((short) 13);
			 cell14.setCellValue("Total No Installment  ");
			 cell14.setCellStyle(style13);
			 
			 HSSFCell cell15=rowhead.createCell((short) 14);
			 cell15.setCellValue("Current Installment  ");
			 cell15.setCellStyle(style14);
			 
			 HSSFCell cell16=rowhead.createCell((short) 15);
			 cell16.setCellValue("Balance Installment  ");
			 cell16.setCellStyle(style15);
			 
			 
			 HSSFCell cell17=rowhead.createCell((short) 16);
			 cell17.setCellValue("Balance Amount  ");
			 cell17.setCellStyle(style16);		
			 
			 HSSFCell cell18=rowhead.createCell((short) 16);
			 cell18.setCellValue("Balance Amount  ");
			 cell18.setCellStyle(style16);	
			 
			 HSSFCell cell19=rowhead.createCell((short) 17);
			 cell19.setCellValue("Process Year   ");
			 cell19.setCellStyle(style16);	
			 
			 HSSFCell cell20=rowhead.createCell((short) 18);
			 cell20.setCellValue("Process Month   ");
			 cell20.setCellStyle(style16);	


				String ltacode="";
				String ltadesc="";
				String empname="";
				String desig="";
				int oldloancode=0;
				int ac_uid=0;
				String offname="";
				int empcode=0;
				int loanamt=0;
				int totins=0;
				int amtrec=0;
				int amtdurmth=0;
				int balrecmth=0;
				int crtins=0;
				int balins=0;
				int balamt=0;
				int proYear=0;
				String mthname="";
				int i=0;
				 ps=con.prepareStatement(sql);
				 rs=ps.executeQuery();
				 while(rs.next()){
					 	i++;
					 	RowNo++;			 
						rowhead=   sheet.createRow((short)RowNo);					
						ltacode=rs.getString("LTA_CODE");
						ltadesc=rs.getString("LTA_DESC");
						empname=rs.getString("EMPNAME");
						desig=rs.getString("DESIGNATION");
						oldloancode=rs.getInt("OLD_LOAN_CODE");
						ac_uid=rs.getInt("ACCOUNTING_UNIT_ID");
						offname=rs.getString("OFFICE_NAME");
						empcode=rs.getInt("EMPLOYEE_ID");
						loanamt=rs.getInt("LOAN_ADVANCE_AMOUNT");
						totins=rs.getInt("TOTAL_NO_INSTALMENTS");
						amtrec=rs.getInt("AMTREC");
						amtdurmth=rs.getInt("AMT_RECOVD_DUR_MONTH");
						balrecmth=rs.getInt("BAL_TO_BE_RECOVERED");
						crtins=rs.getInt("CURRENT_INST_NO");
						balins=rs.getInt("BAL_INST");
						balamt=rs.getInt("BAL_AMT");
						proYear =rs.getInt("PROCESS_YEAR");
						mthname=rs.getString("MONTH_NAME");
						
						
						rowhead.createCell((short) 0).setCellValue(i);
						rowhead.createCell((short) 1).setCellValue(empcode);
						rowhead.createCell((short) 2).setCellValue(empname);
						rowhead.createCell((short) 3).setCellValue(desig);
						rowhead.createCell((short) 4).setCellValue(offname);						
						rowhead.createCell((short) 5).setCellValue(ltacode);	
						rowhead.createCell((short) 6).setCellValue(ltadesc);
						rowhead.createCell((short) 7).setCellValue(oldloancode);											
						rowhead.createCell((short) 8).setCellValue(ac_uid);
						rowhead.createCell((short) 9).setCellValue(loanamt);
						rowhead.createCell((short) 10).setCellValue(amtrec);
						rowhead.createCell((short) 11).setCellValue(amtdurmth);
						rowhead.createCell((short) 12).setCellValue(balrecmth);
	  				    rowhead.createCell((short) 13).setCellValue(totins);
	  				    rowhead.createCell((short) 14).setCellValue(crtins);
	  				    rowhead.createCell((short) 15).setCellValue(balins);
	  				    rowhead.createCell((short) 16).setCellValue(balamt); 
	  				    rowhead.createCell((short) 17).setCellValue(proYear); 
	  				    rowhead.createCell((short) 18).setCellValue(mthname); 
				 }
						 
			 response.setContentType("application/vnd.ms-excel");
		     response.setHeader ("Content-Disposition", "attachment;filename=\"Long Term Advance ECS.xls\"");
		     ServletOutputStream fileOut = response.getOutputStream();
		     hwb.write(fileOut);
		     fileOut.close();
			
		 }
		 catch(Exception e){
			 System.out.println(e);
		 }
	
	}


}
