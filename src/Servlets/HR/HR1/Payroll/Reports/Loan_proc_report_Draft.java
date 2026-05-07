package Servlets.HR.HR1.Payroll.Reports;

import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;

import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import oracle.jdbc.driver.*;
import oracle.sql.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

public class Loan_proc_report_Draft extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType(CONTENT_TYPE);

	}

	public String StrToAscii(String str) {
		String test = "";
		System.out.println(str);
		for (int i = 0; i < str.length(); ++i) {
			char c = str.charAt(i);
			int j = (int) c;
			test += Integer.toString(j) + ",";
		}
		return test;
	}

	public static String AsciiToString(String str) {
		String test = "", si = "";
		int jk = 0, i = 0;
		for (int j = 0; j < str.length(); ++j) {
			for (jk = j; jk < str.length(); ++jk) {
				if (!str.substring(jk, jk + 1).equals(",")) {
					si += str.substring(jk, jk + 1);
				} else
					break;
			}
			i = Integer.parseInt(si);
			test += new Character((char) i).toString();

			si = "";
			j = jk;
		}
		return test;
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// System.out.println("hello");
		Connection connection = null;
		ResultSet rs1 = null;
		
		PreparedStatement ps1 = null;
		PreparedStatement ps = null;
		String pro_noo = null;
		int eid = Integer.parseInt(request.getParameter("eid"));
		int laid = Integer.parseInt(request.getParameter("laid"));
		int ladyr = Integer.parseInt(request.getParameter("ladyr"));
		int appro_empId=0;
		

		System.out.print("employee id " + eid + "   leave appl id  " + laid
				+ "  year  " + ladyr);

		//
		// "../../../../office_saltype_link_mst_report?type="
		// + cmbReportType+"&eid="+eid+"&laid="+laid+"&ladyr="+ladyr;
		try {
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";
			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}

		HttpSession session = request.getSession(false);
		UserProfile up = null;
		up = (UserProfile) session.getAttribute("UserProfile");
		String empId = "twad" + Integer.toString(up.getEmployeeId());
		String UserName = up.getEmpInitial() + "." + up.getEmployeeName();
		String UsOff = up.getDesignation();
		Statement st = null;
		ResultSet rss2 = null;
		String ddd = null;
		String auth = "", interest_Date = "";

		String para1_User = "\t\t\t\t\t\t\t\t\tUnder the rule Governed in G.O.Ms.No.1081/Finance/dt.2.8.69 subsequent orders issued in the G.O. & B.P cited sanction is accorded to the payment of an " ;
			//	"marriage Advance of Rs. 10,000/, (Rupees ten thousand only) " +
			//	"to " +
				//"Thiru j,kalyanasundaram, office-Assistant on deputation o cma, chepauk, for the celebration of his daughter�s marriage held on 27.08.09. This amount will be disbursed to her in one lump sum.";
		String para_he_should = "\t\t\t\t\t\t\t\t\tHe should produce the utilization certificate at on endorsement within one month from the date of drawl of her advance.";
		//String Title = "PROCEEDING OF THE JOINT CHIEF ENGINEER(GL) TWAD BOARD,HEAD OFFICE, CHENNAI-5.Present:  Thiru M.B. GOPINATH, B.E., Joint Chief Engineer,(GL) I/CProc.No.	Sub:	Ref:";
		
		
		// auth = request.getParameter("notice");
		// String Proceeding_reference_no=request.getParameter("txtref");

		// System.out.println("para1_User   :"+para1_User);

		// System.out.println("para_he_should   :"+para_he_should);

		// System.out.println("Title   :"+Title);
		
		String proceeding_ref=null;
		String proceeding_ref1=null;
		String proceeding_ref2=null;
		String PROCEED_SUBJECT=null;
		String	PRE_OFFICER_NAME=null;
		String PRE_OFFICER_SUFFIX=null;
		String PRE_OFFICER_DESIG=null;
		int loan_amt=0;
		String evnt=null;
		String loan_desc=null;
		
		String recover_mnt=null;
		
		String addr=null;
		String DRAW_OFFICER_DESIG=null;
		String deb_code=null;
		String COPY_TO=null;
		

		try {

			ps = connection
					.prepareStatement("SELECT TO_CHAR('Proc.No.' " +
							"  ||aa.SANC_PROC_NO " +
							"  ||'/dt.' " +
							"  ||TO_CHAR(aa.SANC_PROC_DATE,'dd-mm-yyyy')) AS proc_no, " +
							"  PROCEED_REFERENCE, " +
							"  REF_ADDL_PARA_1, " +
							"  REF_ADDL_PARA_2, " +
							"  PROCEED_SUBJECT, " +
							"  dd.LOAN_DESC, " +
							"  aa.SANCTIONED_LOAN_AMOUNT, " +
							"  TO_CHAR(aa.EVENT_DATE,'dd-mm-yyyy') as evnt, " +
							"  TO_CHAR(DECODE(bb.RECOVERY_STARTING_MONTH,'0','JAN','1','FEB','2','MAR','3','APR','4','MAY','5','JUN','6','JUL','7','AUG','8','SEP','9','OCT','10','NOV','11','DEC') "+
							"  ||'/' " +
							"  || bb.RECOVERY_STARTING_YEAR) AS mnt, " +
							"  aa.DRAW_OFFICER_DESIG, " +
							"  ee.addr, " +
							"  TO_CHAR(ff.DEBIT_AC_HEAD_CODE) AS deb_code, " +
							"  aa.PRE_OFFICER_NAME, " +
							"  aa.PRE_OFFICER_SUFFIX, " +
							"  aa.PRE_OFFICER_DESIG, " +
							"  aa.COPY_TO " +
							"FROM " +
							"  (SELECT * " +
							"  FROM hrm_lnadv_emp_loan_sanc_new " +
							"  WHERE employee_id =? " +
							"  AND loan_appl_id  =? " +
							"  AND loan_appl_year=? " +
							"  )aa " +
							"LEFT OUTER JOIN " +
							"  (SELECT * " +
							"  FROM hrm_lnadv_emp_loan_recovery " +
							"  WHERE employee_id =? " +
							"  AND loan_appl_id  =? " +
							"  AND loan_appl_year=? " +
							"  )bb " +
							"ON aa.employee_id=bb.employee_id " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM HRM_LNADV_EMP_LOANS_DISBURSED " +
							"  )cc " +
							"ON bb.employee_id=cc.employee_id " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM hrm_lnadv_loans_mst " +
							"  )dd " +
							"ON cc.LOAN_CODE=dd.LOAN_CODE " +
							"LEFT OUTER JOIN " +
							"  (SELECT OFFICE_ID, " +
							"    (office_name " +
							"    ||',' " +
							"    ||OFFICE_ADDRESS1 " +
							"    ||',' " +
							"    ||OFFICE_ADDRESS2 " +
							"    ||',' " +
							"    ||CITY_TOWN_NAME " +
							"    ||'-' " +
							"    ||OFFICE_PIN_CODE) AS addr " +
							"  FROM com_mst_offices " +
							"  )ee " +
							"ON aa.DRAW_OFFICE_ID=ee.OFFICE_ID " +
							"LEFT OUTER JOIN " +
							"  (SELECT * FROM HRM_LNADV_LOANS_AC_HEAD " +
							"  )ff " +
							"ON aa.LOAN_CODE=ff.LOAN_CODE");

			ps.setInt(1, eid);
			ps.setInt(2, laid);
			ps.setInt(3, ladyr);
			ps.setInt(4, eid);
			ps.setInt(5, laid);
			ps.setInt(6, ladyr);
			// ps.setInt(1,eid);

			// Statement sst=connection.createStatement();
			
			
			ResultSet rss = ps.executeQuery();
			
			if (rss.next()) {

				
				pro_noo = rss.getString("proc_no");
				proceeding_ref= rss.getString("PROCEED_REFERENCE");
				proceeding_ref1= rss.getString("REF_ADDL_PARA_1");
				proceeding_ref2= rss.getString("REF_ADDL_PARA_2");
				PROCEED_SUBJECT= rss.getString("PROCEED_SUBJECT");
				loan_amt=rss.getInt("SANCTIONED_LOAN_AMOUNT");
				evnt=rss.getString("evnt");
				loan_desc=rss.getString("LOAN_DESC");
				recover_mnt=rss.getString("mnt");
				DRAW_OFFICER_DESIG=rss.getString("DRAW_OFFICER_DESIG");
				addr=rss.getString("addr");
				deb_code=rss.getString("deb_code");
				PRE_OFFICER_NAME=rss.getString("PRE_OFFICER_NAME");
				PRE_OFFICER_SUFFIX=rss.getString("PRE_OFFICER_SUFFIX");
				PRE_OFFICER_DESIG=rss.getString("PRE_OFFICER_DESIG");
				COPY_TO=rss.getString("COPY_TO");
				
				
				
				// ddd=rss.getString("pd");
				// System.out.println("#############%%%%%%%%%%%%%%%^^^^^^^^^^^^^^^@@@@@@@ my pro_no is"+pro_noo+" assssssssssdate"+ddd);
			}
			rss.close();
		} catch (SQLException e) {

			System.out.println("query problem" + e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		String present="Present : Thiru/Tmt "+PRE_OFFICER_NAME+" "+PRE_OFFICER_SUFFIX+" "+PRE_OFFICER_DESIG;
		String sign="Sd/"+PRE_OFFICER_SUFFIX+" "+PRE_OFFICER_NAME+" \n"+PRE_OFFICER_DESIG;
	String	employee_name=null;
	String	designation =null;
	String emp_status =null;
	String	office_name=null; 
	String	gendr=null; 
	
		
		try {

			PreparedStatement psss = connection
					.prepareStatement("SELECT employee_id, " +
							"  emp_name AS employee_name, " +
							"  designation, " +
							"  qualifications, " +
							"  emp_status, " +
							"  office_name, " +
							"  office_id, " +
							"  dept_id, " +
							"  gender " +
							"FROM " +
							"  (SELECT employee_id, " +
							"    designation_id, " +
							"    employee_status_id, " +
							"    office_id, " +
							"    department_id , " +
							"    date_effective_from " +
							"  FROM hrm_emp_current_posting " +
							"  WHERE employee_status_id NOT IN ( 'SAN', 'VRS', 'DTH', 'DIS', 'RES' ) " +
							"  AND employee_id               =? " +
							"  ) a " +
							"LEFT OUTER JOIN " +
							"  (SELECT employee_id AS emp_id1, " +
							"    employee_name " +
							"    || ' ' " +
							"    || employee_initial AS emp_name , " +
							"    qualifications, " +
							"    DECODE(gender ,'M','Thiru','F','TMT') AS gender " +
							"  FROM hrm_mst_employees " +
							"  ) b " +
							"ON a.employee_id = b.emp_id1 " +
							"LEFT OUTER JOIN " +
							"  ( SELECT designation_id AS desig_id, designation FROM hrm_mst_designations " +
							"  ) c " +
							"ON a.designation_id = c.desig_id " +
							"LEFT OUTER JOIN " +
							"  (SELECT employee_status_id AS empstatid , " +
							"    employee_status_desc     AS emp_status " +
							"  FROM hrm_mst_employee_status " +
							"  ) d " +
							"ON a.employee_status_id = d.empstatid " +
							"LEFT OUTER JOIN " +
							"  ( SELECT 'TWAD' AS dept_id, office_id, office_name FROM com_mst_offices " +
							"  UNION " +
							"  SELECT other_dept_id     AS dept_id, " +
							"    other_dept_office_id   AS office_id, " +
							"    other_dept_office_name AS office_name " +
							"  FROM hrm_mst_other_dept_offices " +
							"  ) e " +
							"ON a.department_id = e.dept_id " +
							"AND a.office_id    = e.office_id " +
							"ORDER BY employee_id"
);

			
			psss.setInt(1, eid);
			

			// Statement sst=connection.createStatement();
			
			
			ResultSet rsss = psss.executeQuery();
			
			if (rsss.next()) {

				
				employee_name = rsss.getString("employee_name");
				designation = rsss.getString("designation");
				emp_status = rsss.getString("emp_status");
				office_name = rsss.getString("office_name");
				gendr= rsss.getString("gender");
				
				
			}
			rsss.close();
		} catch (SQLException e) {

			System.out.println("query problem" + e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String coverted_eng=EnglishNumberToWords.convert(loan_amt);
		
		System.out.println("English word   :"+coverted_eng);
		
		para1_User+=loan_desc+" of Rs."+loan_amt+"/-(Rupees "+coverted_eng+" Only ) to "+gendr +" "+employee_name+", "+designation+" on "+emp_status+" "+office_name+". For the purpose of incurring expenditure towards the loan sanctioned.";
		
		 
		
		
		String the_amt="\t\t\t\t\t\t\t\t\tThe amount of Rs. "+loan_amt+"/- now sanctioned will be recoverd  as mentioned below. The Recovery will be effected from the month of "+recover_mnt+".";
		
		String The_int="\t\t\t\t\t\tThe interest will be recovered from her on completion of priciple amount under rules 5 � of G.O.Ms.No.1061/Finance/Department dt.2.8.69 (i.e) number of instalment x Amount of Advance /500.";
		
		String the_admini="\t\t\t\t\t\t\t\t\tThe "+DRAW_OFFICER_DESIG +", "+addr+". is authorized to draw the amount sanction in para 1 and above to make the payment to the individual. "+"\n\n"+"\t\t\t\t\t\t\t\t\tThe advance now sanctioned is debitable t the Head of Account � "+deb_code+" .";
		
		String summary_tab="To\n"+gendr +" "+employee_name+", "+designation+" on "+emp_status+" "+office_name+".\nCopy to "+COPY_TO+".";
		
		int jj=0;
		String ref_comp=null;
		if(PROCEED_SUBJECT=="null")
		{
			PROCEED_SUBJECT="";
		}
		if(proceeding_ref!="")
		{
			jj++;
			ref_comp=jj+". "+proceeding_ref+"\n";
		}
		if(proceeding_ref1!="")
		{
			jj++;
			ref_comp+=jj+". "+proceeding_ref1+"\n";
		}
		if(proceeding_ref2!="")
		{
			jj++;
			ref_comp+=jj+". "+proceeding_ref2+"\n";
		}
		
		System.out.println("ref_comp  :"+ref_comp);

		File reportFile = null;
		String optbase = request.getParameter("cmbReportType");

		try {
			// Load_Proceeding_Draft.jrxml
			reportFile = new File(getServletContext().getRealPath(
					"/WEB-INF/ReportSrc/Load_Proceeding_Draft_new.jasper"));

			String path = getServletContext().getRealPath(
					"/WEB-INF/ReportSrc/Load_Proceeding_Draft_new.jasper")
					+ File.separator;

			if (!reportFile.exists())
				throw new JRRuntimeException(
						"File J not found. The report design must be compiled first.");
			JasperReport jasperReport = (JasperReport) JRLoader
					.loadObject(reportFile.getPath());
			Map map = new HashMap();
			map.put("para1_Under", para1_User);
			map.put("para_he_should", para_he_should);
			map.put("Title", ref_comp);
			map.put("empid", eid);
			map.put("Proc_no", pro_noo);
			map.put("Sub", PROCEED_SUBJECT);
			map.put("The_amt", the_amt);
			
			map.put("The_int", The_int);
			map.put("The_admin", the_admini);
			map.put("Summary", summary_tab);
			map.put("DISP_NEW", present);
			map.put("sign",sign);
			map.put("leave_id", laid);
			map.put("leave_year", ladyr);
			JasperPrint jasperPrint = JasperFillManager.fillReport(
					jasperReport, map, connection);

			String rtype = request.getParameter("cmbReportType");
			if (rtype.equalsIgnoreCase("HTML")) {
				response.setContentType("text/html");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"Load_Proceeding_Draft.html\"");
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
						"attachment;filename=\"Load_Proceeding_Draft.pdf\"");
				OutputStream out = response.getOutputStream();
				out.write(buf, 0, buf.length);
				out.close();
			} else if (rtype.equalsIgnoreCase("EXCEL")) {

				response.setContentType("application/vnd.ms-excel");
				response.setHeader("Content-Disposition",
						"attachment;filename=\"Load_Proceeding_Draft.xls\"");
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
						"attachment;filename=\"Load_Proceeding_Draft.txt\"");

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
