package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Array;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//import org.apache.naming.java.javaURLContextFactory;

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
import Servlets.HR.HR1.Payroll.Model.CommonModel;

import Servlets.Security.classes.UserProfile;

import java.util.*;

public class hrm_leave_appl_updations extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement1 = null;
	ResultSet results3 = null;
	ResultSet results4 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt,pstmt;
	Statement stmt=null,stmt2=null;
	private ResultSet rset=null,rset1=null,rset_up=null,rset2=null;

	//  private Connection connection=null;
	private PreparedStatement statement=null;

	CommonModel model=new CommonModel();
	private char[] rs31;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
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
//
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//			+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());





		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		//System.out.println("java");
		//String leave_purp = "", eid1 = "", laid = "", add1 = "", appldate = "", add2 = "", add3 = "", cert = "", leave_type = "", txt1 = "", sql1 = "";
		//		String offid = "";
		//		int days_prf = 0;
		//		int days_suff = 0;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql = null;
		CommonModel cm=new CommonModel();
		String xml = "";
		int found = 0;
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);


		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			//System.out.println(session);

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
		int days_prf = 0;
		int days_suff = 0;
		int auto_no = 0;
		int auto_no1 = 0;
		int txt4 = 0;
		int txt2 = 0;
		int department=0;
		String leave_purp = "", eid1 = "", frm_sess="",to_sess="",laid = "", add1 = "", appldate = "", add2 = "", add3 = "", cert = "",ltc="", off_deput = "", txt1 = "", sql1 = "",phno="",rname="",rdesig="";
		String userid = (String) session.getAttribute("UserId");
		//System.out.println("session id is:" + userid);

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
		//System.out.println(strCommand);



		////   updations

		if(strCommand.equalsIgnoreCase("load_added_date"))
		{
			int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
			int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));
			String sqls="SELECT TO_CHAR( MAX(TO_DATE)+1,'dd/mm/yyyy') AS new_dt " +
			"FROM HRM_LEAVE_APPLN_TRN " +
			"WHERE LEAVE_APPLN_YEAR="+leave_year+"" +
			"AND LEAVE_APPLN_SLNO  ="+sl_nos+""
			;
			System.out.println(sqls);
			try{
				PreparedStatement pss=connection.prepareStatement(sqls);
				ResultSet sss=pss.executeQuery();
				if(sss.next())
				{
					xml="<response><status>success</status><command>load_added_date</command><new_date>"+sss.getString("new_dt")+"</new_date></response>";
				}
			}
			catch(SQLException  ss)
			{
				xml="<response><status>fail</status><command>load_added_date</command></response>";
			}
			//xml+="</response>";
			//System.out.println("xml "+xml);
		}

		if(strCommand.equalsIgnoreCase("get_details"))
		{
			try{
				//System.out.println("enter get_details");

				//department = Integer.parseInt(request.getParameter("department"));
				int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
				int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));

				System.out.println("values");
				//String xml="";


				String app_entry="SELECT COUNT(LEAVE_APPLN_SLNO) AS cnt " +
				"FROM hrm_leave_appln_trn " +
				"WHERE LEAVE_APPLN_YEAR   ="+leave_year+" " +
				"AND LEAVE_APPLN_SLNO     ="+sl_nos+"" +
				"AND PROCESS_FLOW_ID NOT IN ('CF','FR')"

				;
				//System.out.println("app_entry   "+app_entry);

				PreparedStatement ent_str = connection.prepareStatement(app_entry);
				int cnt_val=0;
				ResultSet ent_rs = ent_str.executeQuery();
				if (ent_rs.next()) {

					cnt_val= ent_rs.getInt("cnt");


				}
				if(cnt_val!=0){
					sql ="SELECT a.EMPLOYEE_ID, " +
					"  TO_CHAR(DATE_APPLIED,'dd/mm/yyyy') AS DATE_APPLIED, " +
					"  PREFIX_NO_DAYS, " +
					"  SUFFIX_NO_DAYS, " +
					"  LEAVE_PURPOSE_ID, " +
					"  MC_ATTACHED, " +
					"  ADDRESS1_DUR_LEAVE, " +
					"  ADDRESS2_DUR_LEAVE, " +
					"  ADDRESS3_DUR_LEAVE, " +
					"  CONTACT_PHONE_NO, " +
					"  RECOMMEND_OFFICER_NAME, " +
					"  RECOMMEND_OFFICER_DESIG, " +
					"  PURPOSE_ALIAS_CODE, " +
					"  PURPOSE_OTHERS, " +
					"  PERIOD_PERTAINS, " +
					"  LEAVE_TYPE_ID, " +
					"  TO_CHAR(FROM_DATE,'dd/mm/yyyy')  AS trn_frm_date, " +
					"  TO_CHAR(bb.TO_DATE,'dd/mm/yyyy') AS trn_to_date, " +
					"  bb.TO_DATE                       AS for_order, " +
					"  NO_OF_DAYS, " +
					"  FROM_SESSION, " +
					"  TO_SESSION, " +
					"  be.emp_name    AS Employee_Name, " +
					"  cc.designation AS designation, " +
					"  ct.CUTOFF_DATE, " +
					"  lt.LEAVE_TYPE_NAME, " +
					"  a.PROCESS_FLOW_ID " +
					"FROM " +
					"  (SELECT LEAVE_APPLN_YEAR, " +
					"    LEAVE_APPLN_SLNO, " +
					"    EMPLOYEE_ID, " +
					"    OFFICE_ID, " +
					"    DATE_APPLIED, " +
					"    LEAVE_FROM, " +
					"    TOTAL_NO_OF_DAYS, " +
					"    PREFIX_NO_DAYS, " +
					"    SUFFIX_NO_DAYS, " +
					"    LEAVE_PURPOSE_ID, " +
					"    MC_ATTACHED, " +
					"    ADDRESS1_DUR_LEAVE, " +
					"    ADDRESS2_DUR_LEAVE, " +
					"    ADDRESS3_DUR_LEAVE, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID, " +
					"    CONTACT_PHONE_NO, " +
					"    RECOMMEND_OFFICER_NAME, " +
					"    RECOMMEND_OFFICER_DESIG, " +
					"    LEAVE_APPL_STATUS_ID, " +
					"    PURPOSE_ALIAS_CODE, " +
					"    PURPOSE_OTHERS, " +
					"    TO_DATE, " +
					"    PERIOD_PERTAINS" +

					"  FROM hrm_leave_appln_mst " +
					"  WHERE leave_appln_year  = "+leave_year+" " +
					"  AND LEAVE_APPLN_SLNO    ="+sl_nos+" " +
					"  AND PROCESS_FLOW_ID <>   'FR' " +
					"  AND LEAVE_APPL_STATUS_ID='APL' " +
					"  )a " +
					"RIGHT OUTER JOIN " +
					"  (SELECT LEAVE_APPLN_YEAR, " +
					"    LEAVE_APPLN_SLNO, " +
					"    LEAVE_TYPE_ID, " +
					"    EMPLOYEE_ID, " +
					"    OFFICE_ID, " +
					"    FROM_DATE, " +
					"    TO_DATE, " +
					"    NO_OF_DAYS, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID, " +
					"    FROM_SESSION, " +
					"    TO_SESSION " +
					"  FROM HRM_LEAVE_APPLN_TRN " +
					"  WHERE PROCESS_FLOW_ID not in ( 'FR','CF') " +
					"  AND leave_appln_year       = "+leave_year+" " +
					"  AND LEAVE_APPLN_SLNO       = "+sl_nos+" " +
					"  )bb " +
					"ON a.LEAVE_APPLN_SLNO =bb.LEAVE_APPLN_SLNO " +
					"AND a.LEAVE_APPLN_YEAR=bb.LEAVE_APPLN_YEAR " +
					"LEFT OUTER JOIN " +
					"  (SELECT f.employee_id, " +
					"    ( f.employee_name " +
					"    ||'.' " +
					"    || f.employee_initial )AS emp_name, " +
					"    b.designation_id       AS desg " +
					"  FROM hrm_mst_employees f, " +
					"    hrm_emp_current_posting b " +
					"  WHERE f.employee_id=b.employee_id " +
					"  )be " +
					"ON a.employee_id=be.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT * FROM hrm_mst_designations " +
					"  )cc " +
					"ON be.desg=cc.DESIGNATION_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT TO_CHAR(CUTOFF_DATE,'dd/mm/yyyy') AS CUTOFF_DATE, " +
					"    employee_id " +
					"  FROM hrm_leave_cutoff_cfg " +
					"  )ct " +
					"ON a.employee_id=ct.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT * FROM hrm_leave_types_mst " +
					"  )lt " +
					"ON bb.LEAVE_TYPE_ID=lt.LEAVE_TYPE_CODE order by for_order";
				}
				else
				{
					sql="SELECT a.EMPLOYEE_ID, " +
					"  TO_CHAR(DATE_APPLIED,'dd/mm/yyyy') AS DATE_APPLIED, " +
					"  PREFIX_NO_DAYS, " +
					"  SUFFIX_NO_DAYS, " +
					"  LEAVE_PURPOSE_ID, " +
					"  MC_ATTACHED, " +
					"  ADDRESS1_DUR_LEAVE, " +
					"  ADDRESS2_DUR_LEAVE, " +
					"  ADDRESS3_DUR_LEAVE, " +
					"  CONTACT_PHONE_NO, " +
					"  RECOMMEND_OFFICER_NAME, " +
					"  RECOMMEND_OFFICER_DESIG, " +
					"  PURPOSE_ALIAS_CODE, " +
					"  PURPOSE_OTHERS, " +
					"  PERIOD_PERTAINS, " +
					"  be.emp_name    AS Employee_Name, " +
					"  cc.designation AS designation, " +
					"  ct.CUTOFF_DATE, " +
					"  a.PROCESS_FLOW_ID " +
					"FROM " +
					"  (SELECT LEAVE_APPLN_YEAR, " +
					"    LEAVE_APPLN_SLNO, " +
					"    EMPLOYEE_ID, " +
					"    OFFICE_ID, " +
					"    DATE_APPLIED, " +
					"    LEAVE_FROM, " +
					"    TOTAL_NO_OF_DAYS, " +
					"    PREFIX_NO_DAYS, " +
					"    SUFFIX_NO_DAYS, " +
					"    LEAVE_PURPOSE_ID, " +
					"    MC_ATTACHED, " +
					"    ADDRESS1_DUR_LEAVE, " +
					"    ADDRESS2_DUR_LEAVE, " +
					"    ADDRESS3_DUR_LEAVE, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID, " +
					"    CONTACT_PHONE_NO, " +
					"    RECOMMEND_OFFICER_NAME, " +
					"    RECOMMEND_OFFICER_DESIG, " +
					"    LEAVE_APPL_STATUS_ID, " +
					"    PURPOSE_ALIAS_CODE, " +
					"    PURPOSE_OTHERS, " +
					"    TO_DATE, " +
					"    PERIOD_PERTAINS " +
					"  FROM hrm_leave_appln_mst " +
					"  WHERE leave_appln_year  = "+leave_year+" " +
					"  AND LEAVE_APPLN_SLNO    = "+sl_nos+" " +
					"  AND PROCESS_FLOW_ID    <> 'FR' " +
					"  AND LEAVE_APPL_STATUS_ID='APL' " +
					"  )a " +
					"LEFT OUTER JOIN " +
					"  (SELECT f.employee_id, " +
					"    ( f.employee_name " +
					"    ||'.' " +
					"    || f.employee_initial )AS emp_name, " +
					"    b.designation_id       AS desg " +
					"  FROM hrm_mst_employees f, " +
					"    hrm_emp_current_posting b " +
					"  WHERE f.employee_id=b.employee_id " +
					"  )be " +
					"ON a.employee_id=be.employee_id " +
					"LEFT OUTER JOIN " +
					"  (SELECT * FROM hrm_mst_designations " +
					"  )cc " +
					"ON be.desg=cc.DESIGNATION_ID " +
					"LEFT OUTER JOIN " +
					"  (SELECT TO_CHAR(CUTOFF_DATE,'dd/mm/yyyy') AS CUTOFF_DATE, " +
					"    employee_id " +
					"  FROM hrm_leave_cutoff_cfg " +
					"  )ct " +
					"ON a.employee_id=ct.employee_id";

				}
				try{
					PreparedStatement st = connection.prepareStatement(sql);
					ResultSet rs=st.executeQuery();
					xml="";

					xml="<response><status>success</status><command>get_details</command><cnt_val>"+cnt_val+"</cnt_val>";
					if(cnt_val!=0)
					{
						while(rs.next()){

							//java.sql.Date DateOfFormation3 = rs
							//.getDate("DATE_APPLIED");
							//java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
							//"dd/MM/yyyy");
							//String date13 = sdf3.format(DateOfFormation3);

						//	System.out.println("here have a values");

							xml+="<EMPLOYEE_ID>"+rs.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
							xml+="<DATE_APPLIED>"+rs.getString("DATE_APPLIED")+"</DATE_APPLIED>";
							xml+="<PREFIX_NO_DAYS>"+rs.getString("PREFIX_NO_DAYS")+"</PREFIX_NO_DAYS>";
							xml+="<SUFFIX_NO_DAYS>"+rs.getString("SUFFIX_NO_DAYS")+"</SUFFIX_NO_DAYS>";
							xml+="<LEAVE_PURPOSE_ID>"+rs.getString("LEAVE_PURPOSE_ID")+"</LEAVE_PURPOSE_ID>";
							xml+="<ADDRESS1_DUR_LEAVE>"+rs.getString("ADDRESS1_DUR_LEAVE")+"</ADDRESS1_DUR_LEAVE>";
							xml+="<ADDRESS2_DUR_LEAVE>"+rs.getString("ADDRESS2_DUR_LEAVE")+"</ADDRESS2_DUR_LEAVE>";
							xml+="<ADDRESS3_DUR_LEAVE>"+rs.getString("ADDRESS3_DUR_LEAVE")+"</ADDRESS3_DUR_LEAVE>";
							xml+="<CONTACT_PHONE_NO>"+rs.getString("CONTACT_PHONE_NO")+"</CONTACT_PHONE_NO>";
							xml+="<PURPOSE_ALIAS_CODE>"+rs.getString("PURPOSE_ALIAS_CODE")+"</PURPOSE_ALIAS_CODE>";
							xml+="<PURPOSE_OTHERS>"+rs.getString("PURPOSE_OTHERS")+"</PURPOSE_OTHERS>";
							xml+="<PERIOD_PERTAINS>"+rs.getString("PERIOD_PERTAINS")+"</PERIOD_PERTAINS>";
							xml+="<trn_frm_date>"+rs.getString("trn_frm_date")+"</trn_frm_date>";
							xml+="<trn_to_date>"+rs.getString("trn_to_date")+"</trn_to_date>";

							xml+="<NO_OF_DAYS>"+rs.getString("NO_OF_DAYS")+"</NO_OF_DAYS>";

							xml+="<FROM_SESSION>"+rs.getString("FROM_SESSION")+"</FROM_SESSION>";
							xml+="<TO_SESSION>"+rs.getString("TO_SESSION")+"</TO_SESSION>";

							xml+="<Employee_Name>"+rs.getString("Employee_Name")+"</Employee_Name>";
							xml+="<designation>"+rs.getString("designation")+"</designation>";
							xml+="<CUTOFF_DATE>"+rs.getString("CUTOFF_DATE")+"</CUTOFF_DATE>";
							xml+="<MC_ATTACHED>"+rs.getString("MC_ATTACHED")+"</MC_ATTACHED>";
							xml+="<LEAVE_TYPE_ID>"+rs.getString("LEAVE_TYPE_ID")+"</LEAVE_TYPE_ID>";
							xml+="<LEAVE_TYPE_NAME>"+rs.getString("LEAVE_TYPE_NAME")+"</LEAVE_TYPE_NAME>";
							xml+="<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";





							//System.out.println(xml);

						}
					}
					else
					{
						while(rs.next()){

							//java.sql.Date DateOfFormation3 = rs
							//.getDate("DATE_APPLIED");
							//java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
							//"dd/MM/yyyy");
							//String date13 = sdf3.format(DateOfFormation3);

						//	System.out.println("here have a values");

							xml+="<EMPLOYEE_ID>"+rs.getString("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
							xml+="<DATE_APPLIED>"+rs.getString("DATE_APPLIED")+"</DATE_APPLIED>";
							xml+="<PREFIX_NO_DAYS>"+rs.getString("PREFIX_NO_DAYS")+"</PREFIX_NO_DAYS>";
							xml+="<SUFFIX_NO_DAYS>"+rs.getString("SUFFIX_NO_DAYS")+"</SUFFIX_NO_DAYS>";
							xml+="<LEAVE_PURPOSE_ID>"+rs.getString("LEAVE_PURPOSE_ID")+"</LEAVE_PURPOSE_ID>";
							xml+="<ADDRESS1_DUR_LEAVE>"+rs.getString("ADDRESS1_DUR_LEAVE")+"</ADDRESS1_DUR_LEAVE>";
							xml+="<ADDRESS2_DUR_LEAVE>"+rs.getString("ADDRESS2_DUR_LEAVE")+"</ADDRESS2_DUR_LEAVE>";
							xml+="<ADDRESS3_DUR_LEAVE>"+rs.getString("ADDRESS3_DUR_LEAVE")+"</ADDRESS3_DUR_LEAVE>";
							xml+="<CONTACT_PHONE_NO>"+rs.getString("CONTACT_PHONE_NO")+"</CONTACT_PHONE_NO>";
							xml+="<PURPOSE_ALIAS_CODE>"+rs.getString("PURPOSE_ALIAS_CODE")+"</PURPOSE_ALIAS_CODE>";
							xml+="<PURPOSE_OTHERS>"+rs.getString("PURPOSE_OTHERS")+"</PURPOSE_OTHERS>";
							xml+="<PERIOD_PERTAINS>"+rs.getString("PERIOD_PERTAINS")+"</PERIOD_PERTAINS>";

							xml+="<Employee_Name>"+rs.getString("Employee_Name")+"</Employee_Name>";
							xml+="<designation>"+rs.getString("designation")+"</designation>";
							xml+="<CUTOFF_DATE>"+rs.getString("CUTOFF_DATE")+"</CUTOFF_DATE>";
							xml+="<MC_ATTACHED>"+rs.getString("MC_ATTACHED")+"</MC_ATTACHED>";

							xml+="<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";





							//System.out.println(xml);

						}
					}
					xml+="</response>";
				}catch(SQLException ee)
				{
					ee.getMessage();
					xml="<response><status>failure</status><command>get_details</command></response>";
				}
			}catch(Exception e)
			{
				e.getMessage();
			}

		}

		if(strCommand.equalsIgnoreCase("conform"))
		{
			//System.out.println("conform ");
			//leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec;
			int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
			int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));
			String leave_id_selec=request.getParameter("leave_id_selec");

			String edited_done=request.getParameter("edited_done");
			String from_datte="";
			String no_of_days="";
			String to_dates="";
			String my_conform="";
			String frm_sess_new="";
			String to_sess_new="";
			if(edited_done.equalsIgnoreCase("yes"))
			{
				from_datte=request.getParameter("frm_dt");
				no_of_days=request.getParameter("no_of_days");
				to_dates=request.getParameter("to_date");
				frm_sess_new=request.getParameter("frm_sess");
				to_sess_new=request.getParameter("to_sess");


				my_conform="UPDATE HRM_LEAVE_APPLN_TRN " +
				"SET updated_by_user_id ='"+updatedby+"', " +
				"  updated_date         = clock_timestamp(), " +
				"  PROCESS_FLOW_ID      = 'CF' , " +
				"  FROM_DATE            = to_date('"+from_datte+"','dd/mm/yyyy'), " +
				"  TO_DATE              = to_date('"+to_dates+"','dd/mm/yyyy'), " +
				"  NO_OF_DAYS           = "+no_of_days+", " +
				"  FROM_SESSION         = '"+frm_sess_new+"', " +
				"  TO_SESSION           = '"+to_sess_new+"' " +
				"WHERE leave_appln_year = "+leave_year+" " +
				"AND leave_appln_slno   = "+sl_nos+" " +
				"AND LEAVE_TYPE_ID      = '"+leave_id_selec+"'" ;



			}else
			{

				my_conform="UPDATE hrm_leave_appln_trn " +
				"SET updated_by_user_id = '"+updatedby+"', " +
				"  updated_date         = clock_timestamp(), " +
				"  PROCESS_FLOW_ID      = 'CF' " +
				"WHERE leave_appln_year = "+leave_year+" " +
				"AND leave_appln_slno   = "+sl_nos+" " +
				"AND LEAVE_TYPE_ID      = '"+leave_id_selec+"'";
			}
			System.out.println(my_conform);
			try{
				PreparedStatement conf=connection.prepareStatement(my_conform);
				conf.executeQuery();
				xml="<response><status>success</status><command>conform</command></response>";
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml="<response><status>failure</status><command>conform</command></response>";
			}



		}

		if(strCommand.equalsIgnoreCase("new_leave_req"))
		{
			//System.out.println("new_leave_req ");
			//leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec;
			int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
			int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));
			String leave_id_selec=request.getParameter("leave_id_selec");
			int emp_code=Integer.parseInt(request.getParameter("eid1"));
			int offid1=Integer.parseInt(request.getParameter("offid1"));
			//url = "../../../../hrm_leave_appl_updations?command=new_leave_req&leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_type+"&frm_dt="+val_base+"&frm_sess="+frm_sess+"&to_sess="+to_sess+"&no_of_days="+no_val_sa+"&to_date="+val_base;
			//String edited_done=request.getParameter("edited_done");
			String from_datte="";
			String no_of_days="";
			String to_dates="";
			String my_conform="";
			String frm_sess_new="";
			String to_sess_new="";
			from_datte=request.getParameter("frm_dt");
			no_of_days=request.getParameter("no_of_days");
			to_dates=request.getParameter("to_date");
			frm_sess_new=request.getParameter("frm_sess");
			to_sess_new=request.getParameter("to_sess");


			my_conform="INSERT " +
			"INTO HRM_LEAVE_APPLN_TRN " +
			"  ( " +
			"    LEAVE_APPLN_YEAR, " +
			"    LEAVE_APPLN_SLNO, " +
			"    LEAVE_TYPE_ID, " +
			"    EMPLOYEE_ID, " +
			"    OFFICE_ID, " +
			"    FROM_DATE, " +
			"    TO_DATE, " +
			"    NO_OF_DAYS, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID, " +
			"    FROM_SESSION, " +
			"    TO_SESSION " +
			"  ) " +
			"  VALUES " +
			"  ( " +
			"    "+leave_year+", " +
			"    "+sl_nos+", " +
			"    '"+leave_id_selec+"', " +
			"    "+emp_code+", " +
			"    "+offid1+", " +
			"    to_date('"+from_datte+"','dd/mm/yyyy'), " +
			"    to_date('"+to_dates+"','dd/mm/yyyy'), " +
			"    "+no_of_days+", " +
			"    '"+updatedby+"', " +
			"    clock_timestamp(), " +
			"    'CR', " +
			"    '"+frm_sess_new+"', " +
			"    '"+to_sess_new+"' " +
			"  )"
			;

			//System.out.println(my_conform);
			try{
				PreparedStatement conf=connection.prepareStatement(my_conform);
				conf.executeQuery();
				xml="<response><status>success</status><command>new_leave_req</command></response>";
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml="<response><status>failure</status><command>new_leave_req</command></response>";
			}



		}
		if(strCommand.equalsIgnoreCase("delete_ext"))
		{
			//System.out.println("delete_ext ");
			//leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec;
			int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
			int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));
			String leave_id_selec=request.getParameter("leave_id_selec");


			String my_conform="DELETE " +
			"FROM HRM_LEAVE_APPLN_TRN " +
			"WHERE leave_appln_year = "+leave_year+" " +
			"AND LEAVE_APPLN_SLNO   = "+sl_nos+"" +
			"AND LEAVE_TYPE_ID      ='"+leave_id_selec+"'";
			try{

				//start
				String find_frm_date="SELECT COUNT(LEAVE_TYPE_ID) AS cnt " +
				"FROM HRM_LEAVE_APPLN_TRN " +
				"WHERE (SELECT TO_CHAR( MIN(from_date),'dd/mm/yyyy') AS frm_dt_min " +
				"  FROM HRM_LEAVE_APPLN_TRN " +
				"  WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
				"  AND LEAVE_APPLN_SLNO  ="+sl_nos+")= " +
				"  (SELECT TO_CHAR(from_date,'dd/mm/yyyy') AS frm_dt " +
				"  FROM HRM_LEAVE_APPLN_TRN " +
				"  WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
				"  AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
				"  AND LEAVE_TYPE_ID     ='"+leave_id_selec+"' " +
				"  )" ;



				//System.out.println(find_frm_date);

				PreparedStatement befor1=connection.prepareStatement(find_frm_date);
				ResultSet befor_rs1=befor1.executeQuery();
				String date_of_before_for_from="";
				int no_of_days=0;
				String Leave_type_for_update="";
				int have_val=0;
				if(befor_rs1.next())
				{
					have_val=befor_rs1.getInt("cnt");
					//System.out.println("callingg");
				}
				//System.out.println(date_of_before_for_from+"  date_of_before_for_from");
				//end

				if(have_val==0){


//
//					String cont="SELECT COUNT(to_date) AS cnt " +
//					"FROM HRM_LEAVE_APPLN_TRN " +
//					"WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
//					"AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
//					"AND TO_DATE           > " +
//					"  (SELECT TO_DATE " +
//					"  FROM HRM_LEAVE_APPLN_TRN " +
//					"  WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
//					"  AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
//					"  AND LEAVE_TYPE_ID     ='"+leave_id_selec+"' " +
//					"  ) " +
//					"ORDER BY to_date";
//
//				//	System.out.println(cont);
//
//					PreparedStatement cooonf=connection.prepareStatement(cont);
//					ResultSet sss=cooonf.executeQuery();
//					int cnt=0;
//					if(sss.next())
//					{
//						cnt=sss.getInt("cnt");
//					}

					ArrayList<Integer> no_of_arr=new ArrayList<Integer>();
					ArrayList<String> leave_type_arr=new ArrayList<String>();

					String getvalue="SELECT to_date, " +
					"  leave_type_id, " +
					"  no_of_days " +
					"FROM HRM_LEAVE_APPLN_TRN " +
					"WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
					"AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
					"AND TO_DATE           > " +
					"  (SELECT TO_DATE " +
					"  FROM HRM_LEAVE_APPLN_TRN " +
					"  WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
					"  AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
					"  AND LEAVE_TYPE_ID     ='"+leave_id_selec+"' " +
					"  ) " +
					"ORDER BY to_date";
					//System.out.println(getvalue);
					PreparedStatement cooonfdd=connection.prepareStatement(getvalue);
					ResultSet sssh=cooonfdd.executeQuery();
					while(sssh.next())
					{
						no_of_days=sssh.getInt("no_of_days");
						no_of_arr.add(no_of_days);
						//System.out.println(no_of_days +"   no_of_days");
						Leave_type_for_update=sssh.getString("leave_type_id");
						leave_type_arr.add(Leave_type_for_update);
						//System.out.println("Leave_type_for_update   "+Leave_type_for_update);
					}
//					Iterator leave_type_arr_iter = leave_type_arr.iterator();
//					Iterator no_of_arr_iter = no_of_arr.iterator();
//					System.out.println("-------------------------------------------------");
//					while(no_of_arr_iter.hasNext())
//					{
//						System.out.println("no_of_arr_iter.next() --> "+no_of_arr_iter.next()   +"    leave_type_arr_iter.next()  --> "+leave_type_arr_iter.next());
//					}
//					System.out.println("-------------------------------------------------");
					
				
				int ns=leave_type_arr.size();
				System.out.println(" ns  "+ns);
				for(int g=0;g<ns;g++){
					System.out.println("no_of_arr.get(i)  "+no_of_arr.get(g)+"   leave_type_arr.get(i)   "+leave_type_arr.get(g));
				}
					for(int i=0;i<ns;i++)
					{

						if(i==0)
						{
							String find_befre_dt="SELECT to_char(to_date+1,'dd/mm/yyyy') as to_date, " +
							"  leave_type_id, " +
							"  no_of_days " +
							"FROM HRM_LEAVE_APPLN_TRN " +
							"WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
							"AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
							"AND TO_DATE           < " +
							"  (SELECT TO_DATE " +
							"  FROM HRM_LEAVE_APPLN_TRN " +
							"  WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
							"  AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
							"  AND LEAVE_TYPE_ID     ='"+leave_id_selec+"' " +
							"  ) " +
							"ORDER BY to_date";
						//System.out.println(find_befre_dt);

						PreparedStatement befor=connection.prepareStatement(find_befre_dt);
						ResultSet befor_rs=befor.executeQuery();


						while(befor_rs.next())
						{
							date_of_before_for_from=befor_rs.getString("to_date");
							//System.out.println("callingg");
						}
						//System.out.println(date_of_before_for_from+"  date_of_before_for_from");

						String Update_query_for_new="UPDATE HRM_LEAVE_APPLN_TRN " +
						"SET FROM_DATE          = to_date('"+date_of_before_for_from+"','dd/mm/yyyy'), " +
						"  TO_DATE              = to_date('"+date_of_before_for_from+"','dd/mm/yyyy')+"+(no_of_arr.get(i)-1)+", " +
						"  NO_OF_DAYS           = "+no_of_arr.get(i)+" " +
						"WHERE LEAVE_APPLN_YEAR = "+leave_year+" " +
						"AND LEAVE_APPLN_SLNO   = "+sl_nos+" " +
						"AND LEAVE_TYPE_ID      ='"+leave_type_arr.get(i)+"'" ;


						System.out.println("first Update  \n\n ---------\n"+Update_query_for_new);
						PreparedStatement condsssf=connection.prepareStatement(Update_query_for_new);
						condsssf.executeQuery();
						}else
						{
							String find_befre_dt="SELECT TO_CHAR((TO_DATE+1),'dd/mm/yyyy') AS TO_DATE " +
							"FROM HRM_LEAVE_APPLN_TRN " +
							"WHERE LEAVE_APPLN_YEAR="+leave_year+" " +
							"AND LEAVE_APPLN_SLNO  ="+sl_nos+" " +
							"AND LEAVE_TYPE_ID     ='"+leave_type_arr.get(i-1)+"'"
;
							//System.out.println(find_befre_dt);

							PreparedStatement beforrr=connection.prepareStatement(find_befre_dt);
							ResultSet befor_rrss=beforrr.executeQuery();
							date_of_before_for_from="";

							if(befor_rrss.next())
							{
								date_of_before_for_from=befor_rrss.getString("TO_DATE");
								//System.out.println("callingg");
							}
							//System.out.println(date_of_before_for_from+"  date_of_before_for_from");


							String	 Update_query_for_new="UPDATE HRM_LEAVE_APPLN_TRN " +
							"SET FROM_DATE          = to_date('"+date_of_before_for_from+"','dd/mm/yyyy'), " +
							"  TO_DATE              = to_date('"+date_of_before_for_from+"','dd/mm/yyyy')+"+(no_of_arr.get(i)-1)+", " +
							"  NO_OF_DAYS           = "+ no_of_arr.get(i)+" " +
							"WHERE LEAVE_APPLN_YEAR = "+leave_year+" " +
							"AND LEAVE_APPLN_SLNO   = "+sl_nos+" " +
							"AND LEAVE_TYPE_ID      ='"+leave_type_arr.get(i)+"'" ;

							System.out.println("------------------------------------------------------------");
							System.out.println(Update_query_for_new);
							PreparedStatement condsssfgf=connection.prepareStatement(Update_query_for_new);
							condsssfgf.executeQuery();
						}
					}
					//}
					//catch(SQLException f)
					//{
					//	f.getMessage();
					//	
					//}
					//System.out.println(my_conform);
					//try{
					PreparedStatement conf=connection.prepareStatement(my_conform);
					conf.executeQuery();
				}else
				{
					//System.out.println(my_conform);
					//	try{
					PreparedStatement conf=connection.prepareStatement(my_conform);
					conf.executeQuery();
				}
				xml="<response><status>success</status><command>delete_ext</command></response>";
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml="<response><status>failure</status><command>delete_ext</command></response>";
			}



		}
		if(strCommand.equalsIgnoreCase("get_details_v"))
		{
			try{
				//System.out.println("enter get_details");
				Statement st = connection.createStatement();
				department = Integer.parseInt(request.getParameter("department"));
int leave_id=Integer.parseInt(request.getParameter("leave_id"));
int slno=Integer.parseInt(request.getParameter("slno"));

				//System.out.println("values");

				//System.out.println(department);
				sql = "SELECT a.LEAVE_TYPE_ID , " +
				"  TO_CHAR(a.FROM_DATE,'dd/mm/yyyy')AS FROM_DATE, " +
				"  a.NO_OF_DAYS                     AS NO_OF_DAYS, " +
				"  TO_CHAR(a.TO_DATE,'dd/mm/yyyy')  AS TO_DATE, " +
				"  b.contact_phone_no               AS contact_phone_no, " +
				"  b.LEAVE_APPLN_YEAR               AS LEAVE_APPLN_YEAR, " +
				"  b.LEAVE_APPLN_SLNO               AS LEAVE_APPLN_SLNO, " +
				"  a.employee_id , " +
				"  b.address1_dur_leave AS address1_dur_leave, " +
				"  b.address2_dur_leave AS address2_dur_leave, " +
				"  b.address3_dur_leave AS address3_dur_leave, " +
				"  b.leave_purpose_id   AS leave_purpose_id, " +
				"  b.mc_attached        AS mc_attached, " +
				"  b.period_pertains    AS period_pertains, " +
				"  b.prefix_no_days     AS prefix_no_days, " +
				"  b.suffix_no_days     AS suffix_no_days , " +
				"  b.DATE_APPLIED       AS DATE_APPLIED , " +
				"  a.FROM_SESSION       AS FROM_SESSION, " +
				"  a.TO_SESSION         AS TO_SESSION , " +
				"  b.PURPOSE_ALIAS_CODE AS PURPOSE_ALIAS_CODE , " +
				"  b.PURPOSE_OTHERS     AS PURPOSE_OTHERS , " +
				"  b.PROCESS_FLOW_ID    AS PROCESS_FLOW_ID " +
				"FROM HRM_LEAVE_APPLN_TRN a, " +
				"  HRM_LEAVE_APPLN_MST b " +
				"WHERE a.employee_id        ='"+department+"' " +
				"AND a.leave_appln_slno     ='"+slno+"' " +
				"AND a.LEAVE_APPLN_YEAR     ='"+leave_id+"' " +
				"AND b.LEAVE_APPL_STATUS_ID<>'SAN'" ;
				//System.out.println(sql);
				ResultSet result=null;
				result = st.executeQuery(sql);
				xml="";
				xml+="<response>";

				while (result.next()) 
				{

//					java.sql.Date DateOfFormation4 = result.getDate("FROM_DATE");
//					java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
//					"dd/MM/yyyy");
//					String date14 = sdf4.format(DateOfFormation4);
//
//					java.sql.Date DateOfFormation5 = result.getDate("TO_DATE");
//					java.text.SimpleDateFormat sdf5 = new java.text.SimpleDateFormat(
//					"dd/MM/yyyy");
//					String date15 = sdf5.format(DateOfFormation5);

					count++;

					xml+=
						"<Designation_id>"+result.getString("LEAVE_TYPE_ID")+"</Designation_id>"
						+"<frm_date>"+result.getString("FROM_DATE")+"</frm_date>"
						+"<Designation>"+result.getString("NO_OF_DAYS")+"</Designation>"
						+"<effect_from>"+result.getString("TO_DATE")+"</effect_from>";


					xml += "<no>" + result.getString("contact_phone_no")
					+ "</no> ";
					xml += "<days_prf>" + result.getInt("PREFIX_NO_DAYS")
					+ "</days_prf> ";
					xml += "<days_suff>" + result.getInt("SUFFIX_NO_DAYS")
					+ "</days_suff> ";
					xml += "<cert>" + result.getString("MC_ATTACHED") + "</cert> ";
					xml += "<add1>" + result.getString("ADDRESS1_DUR_LEAVE")
					+ "</add1> ";
					xml += "<add2>" + result.getString("ADDRESS2_DUR_LEAVE")
					+ "</add2> ";
					xml += "<add3>" + result.getString("ADDRESS3_DUR_LEAVE")
					+ "</add3> ";

					xml += "<leave_purp>" + result.getString("PURPOSE_OTHERS")
					+ "</leave_purp> ";
					xml += "<may_purpose>" + result.getString("PURPOSE_ALIAS_CODE")
					+ "</may_purpose> ";

					java.sql.Date DateOfFormation3 = result
					.getDate("DATE_APPLIED");
					java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
					String date13 = sdf3.format(DateOfFormation3);

					xml += "<appldate>" + date13 + "</appldate> ";

					xml += "<leave_status>"
						+ result.getString("PERIOD_PERTAINS")
						+ "</leave_status> ";

					xml += "<frm_sess>" + result.getString("FROM_SESSION")
					+ "</frm_sess> ";


					xml += "<to_sess>" + result.getString("TO_SESSION")
					+ "</to_sess> ";



					xml += "<leave_id>" + result.getString("LEAVE_APPLN_YEAR")
					+ "</leave_id> ";

					xml += "<slno>" + result.getString("LEAVE_APPLN_SLNO")
					+ "</slno> ";

					xml += "<PROCESS_FLOW_ID>" + result.getString("PROCESS_FLOW_ID")
					+ "</PROCESS_FLOW_ID> ";
				}


				//====================


				String sql3 = "SELECT aa.LEAVE_APPLN_SLNO, " +
				"  aa.Employee_Id, " +
				"  aa.LEAVE_APPLN_YEAR, " +
				"  aa.leave_type_id, " +
				"  (bb.employee_name " +
				"  ||'.' " +
				"  ||bb.employee_initial) AS Employee_Name, " +
				"  cc.DESIGNATION as Designation " +
				"FROM " +
				"  (SELECT LEAVE_APPLN_SLNO, " +
				"    Employee_Id, " +
				"    LEAVE_APPLN_YEAR, " +
				"    leave_type_id " +
				"  FROM hrm_leave_appln_trn " +
				"  WHERE employee_id=? and LEAVE_APPLN_YEAR='"+leave_id+"' and LEAVE_APPLN_SLNO='"+slno+"' " +
				"  )aa " +
				"LEFT OUTER JOIN " +
				"  (SELECT a.employee_id, " +
				"    a.employee_name, " +
				"    a.employee_initial, " +
				"    b.designation_id AS desg " +
				"  FROM hrm_mst_employees a, " +
				"    hrm_emp_current_posting b " +
				"  WHERE a.employee_id=b.employee_id " +
				"  )bb " +
				"ON aa.employee_id=bb.employee_id " +
				"LEFT OUTER JOIN " +
				"  (SELECT * FROM hrm_mst_designations " +
				"  )cc " +
				"ON bb.desg=cc.DESIGNATION_ID" ;

				//System.out.println(sql3);
				PreparedStatement st3 = connection.prepareStatement(sql3);
				st3.setInt(1, department);
				//st3.setInt(1, oid);
				ResultSet results5 = st3.executeQuery();
				while (results5.next()) {
					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";

					xml = xml + "<eid1>" + results5.getString("Employee_Id")
					+ "</eid1>";
					xml = xml + "<ename>"
					+ results5.getString("Employee_Name")
					+ "</ename>";

					xml = xml + "<designation>"
					+ results5.getString("Designation")
					+ "</designation>";


				}

				String mysql = "select to_char(CUTOFF_DATE,'dd/mm/yyyy') as  CUTOFF_DATE from hrm_leave_cutoff_cfg where employee_id=?";
				PreparedStatement stt = connection.prepareStatement(mysql);
				stt.setInt(1, department);
				ResultSet ems = stt.executeQuery();
				while(ems.next()) {


					xml = xml + "<leave_cutoff>"
					+ ems.getString("CUTOFF_DATE")
					+ "</leave_cutoff>";



				}

				String mysql1 = "SELECT a.leave_type_code, " +
				"  a.leave_type_name AS leave_type_name , " +
				"  b.employee_id " +
				"FROM hrm_leave_types_mst a, " +
				"  hrm_leave_appln_trn b " +
				"WHERE b.employee_id  =? " +
				"AND a.leave_type_code=b.leave_type_id";

				System.out.println(mysql1);
				PreparedStatement stt1 = connection.prepareStatement(mysql1);
				stt1.setInt(1, department);
				ResultSet ems1 = stt1.executeQuery();
				while(ems1.next()) {


					xml = xml + "<Employee_Id>"
					+ ems1.getString("leave_type_name")
					+ "</Employee_Id>";



				}


				if (count == 0) 
				{

					xml+="<status>Nodata</status>";
				}
				else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
				st.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}

		}



		if (strCommand.equalsIgnoreCase("load_leave_new")) {
			try {
				//System.out.println("load_leave");
				//String inputs = request.getParameter("selectedval");

				int empid=Integer.parseInt(request.getParameter("empid"));
				int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
				int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));
				String  alreadyloaded=request.getParameter("alreadyloaded");
				//System.out.println("inputs           " + inputs);
				xml = "<response> <command>load_leave</command><flag>Success</flag>";

				String app_entry="SELECT count(LEAVE_APPL_STATUS_ID) as cnt " +
				"FROM HRM_LEAVE_APPLN_MST " +
				"WHERE employee_id                           =? " +
				"AND HRM_LEAVE_APPLN_MST.LEAVE_APPL_STATUS_ID='APL'";

				PreparedStatement ent_str = connection.prepareStatement(app_entry);
				ent_str.setInt(1, empid);
				ResultSet ent_rs = ent_str.executeQuery();
				if (ent_rs.next()) {
					xml += "<cnt>"
						+ ent_rs.getInt("cnt")
						+ "</cnt> ";

				}

				String sqlstr="";
				if(alreadyloaded.equalsIgnoreCase(""))
				{
					sqlstr = "SELECT * " +
					"FROM " +
					"  (SELECT * " +
					"  FROM HRM_LEAVE_CUTOFF_MST " +
					"  WHERE EMPLOYEE_ID   =? " +
					"  AND PROCESS_FLOW_ID ='FR' " +
					"  AND LEAVE_TYPE_ID  IN " +
					"    (SELECT LEAVE_TYPE_CODE " +
					"    FROM hrm_leave_attributes_mst " +
					"    WHERE applicable_gender IN " +
					"      (SELECT DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
					"      FROM HRM_MST_EMPLOYEES " +
					"      WHERE EMPLOYEE_ID=? " +
					"      ) " +
					"    OR applicable_gender IN " +
					"      (SELECT DECODE(GENDER,'F','F') AS GENDER " +
					"      FROM HRM_MST_EMPLOYEES " +
					"      WHERE EMPLOYEE_ID=? " +
					"      ) " +
					"    ) " +
					"  AND LEAVE_TYPE_ID NOT IN " +
					"    (SELECT LEAVE_TYPE_ID " +
					"    FROM HRM_LEAVE_APPLN_TRN " +
					"    WHERE PROCESS_FLOW_ID='CF' " +
					"    AND LEAVE_APPLN_YEAR ="+leave_year+" " +
					"    AND LEAVE_APPLN_SLNO ="+sl_nos+" " +
					"    ) " +
					"  )AA " +
					"LEFT OUTER JOIN " +
					"  (SELECT LEAVE_TYPE_CODE, " +
					"    LEAVE_TYPE_NAME " +
					"  FROM HRM_LEAVE_TYPES_MST " +
					"  WHERE PROCESS_FLOW_ID ='FR' " +
					"  ORDER BY LIST_ORDER_SEQ " +
					"  )BB " +
					"ON AA.LEAVE_TYPE_ID=BB.LEAVE_TYPE_CODE" 
					;
				}
				else
				{
					sqlstr = "SELECT * " +
					"FROM " +
					"  (SELECT * " +
					"  FROM HRM_LEAVE_CUTOFF_MST " +
					"  WHERE EMPLOYEE_ID   =? " +
					"  AND PROCESS_FLOW_ID ='FR' " +
					"  AND LEAVE_TYPE_ID NOT IN ("+alreadyloaded+") " +
					"  AND LEAVE_TYPE_ID  IN " +
					"    (SELECT LEAVE_TYPE_CODE " +
					"    FROM hrm_leave_attributes_mst " +
					"    WHERE applicable_gender IN " +
					"      (SELECT DECODE(GENDER,'M', 'B','F','B') AS GENDER " +
					"      FROM HRM_MST_EMPLOYEES " +
					"      WHERE EMPLOYEE_ID=? " +
					"      ) " +
					"    OR applicable_gender IN " +
					"      (SELECT DECODE(GENDER,'F','F') AS GENDER " +
					"      FROM HRM_MST_EMPLOYEES " +
					"      WHERE EMPLOYEE_ID=? " +
					"      ) " +
					"    ) " +
					"  )AA " +
					"LEFT OUTER JOIN " +
					"  (SELECT LEAVE_TYPE_CODE, " +
					"    LEAVE_TYPE_NAME " +
					"  FROM HRM_LEAVE_TYPES_MST " +
					"  WHERE PROCESS_FLOW_ID ='FR' " +
					"  ORDER BY LIST_ORDER_SEQ " +
					"  )BB " +
					"ON AA.LEAVE_TYPE_ID=BB.LEAVE_TYPE_CODE"
					;
				}

				//System.out.println("my query           " + sqlstr);
				PreparedStatement sttrrr = connection.prepareStatement(sqlstr);
				sttrrr.setInt(1, empid);
				sttrrr.setInt(2, empid);
				sttrrr.setInt(3, empid);
				ResultSet emrs = sttrrr.executeQuery();
				while (emrs.next()) {
					xml += "<LEAVE_TYPE_CODE>"
						+ emrs.getString("LEAVE_TYPE_CODE")
						+ "</LEAVE_TYPE_CODE> ";
					xml += "<LEAVE_TYPE_NAME>"
						+ emrs.getString("LEAVE_TYPE_NAME")
						+ "</LEAVE_TYPE_NAME> ";
				}

			} catch (Exception e) {
				xml = "<response> <command>load_leave</command><flag>failure</flag>";
				e.getMessage();
			}
			xml += "</response>";


		}

		if (strCommand.equalsIgnoreCase("Delete")) {
			try {

				//System.out.println("In Delete");


				int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
				int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));








				sql = "delete from  HRM_LEAVE_APPLN_TRN where LEAVE_APPLN_SLNO="+sl_nos+"  and LEAVE_APPLN_YEAR="+leave_year+"";
				ps = connection.prepareStatement(sql);


				//ps.setString(1, desg_id[i]);
				ps.executeUpdate();


				sql1 = "delete from  HRM_LEAVE_APPLN_MST where LEAVE_APPLN_SLNO="+sl_nos+"  and LEAVE_APPLN_YEAR="+leave_year+"" ;

				Statement sttt = connection.createStatement();
				sttt.execute(sql1);



				xml = "<response><status>success</status><command>Delete</command><slno>"+leave_year+"-"+auto_no+" </slno></response>";




				ps.close();
				connection.commit();

			} catch (Exception e) {
				xml = "<response><status>fail</status><command>Delete</command></response>";
				e.printStackTrace();
			}

		}

		//====================================



		if (strCommand.equalsIgnoreCase("Delete_grid")) {
			try {

				//System.out.println("In Delete");

			//	System.out.println("In Add");
				String[] desg_id;
				desg_id=request.getParameterValues("desg_id");
				department = Integer.parseInt(request.getParameter("department"));
				int	slno = Integer.parseInt(request.getParameter("slno"));
				int	leave_id = Integer.parseInt(request.getParameter("leave_id"));






				for(int i=0;i<desg_id.length;i++){
					sql = "delete from  HRM_LEAVE_APPLN_TRN where LEAVE_APPLN_SLNO='"+slno+"'  and LEAVE_APPLN_YEAR='"+leave_id+"'  and LEAVE_TYPE_ID=?";
					ps = connection.prepareStatement(sql);


					ps.setString(1, desg_id[i]);
					ps.executeUpdate();
					xml = "<response><status>success</status><command>Delete_grid</command></response>";
				}


				ps.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}





		if (strCommand.equalsIgnoreCase("Validation")) {
			try {

				//System.out.println("In Add");
				String[] desg_id;
				int	slno = Integer.parseInt(request.getParameter("sl_nos"));
				int	leave_id = Integer.parseInt(request.getParameter("leave_ids"));
			
					sql = "update  HRM_LEAVE_APPLN_TRN set UPDATED_BY_USER_ID='"+updatedby+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR'  where  LEAVE_APPLN_SLNO='"+slno+"'  and LEAVE_APPLN_YEAR='"+leave_id+"'";	
					ps = connection.prepareStatement(sql);
					ps.executeQuery();				
				sql1 = "update  HRM_LEAVE_APPLN_MST set UPDATED_BY_USER_ID='"+updatedby+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR'  where  LEAVE_APPLN_SLNO='"+slno+"'  and LEAVE_APPLN_YEAR='"+leave_id+"' ";
				ps = connection.prepareStatement(sql1);
				ps.executeQuery();
				xml = "<response><status>success</status><command>Add</command></response>";				
				ps.close();
				connection.commit();
				xml = "<response><status>success</status><command>Validation</command></response>";
			} catch (Exception e) {
				xml = "<response><status>fail</status><command>Validation</command></response>";
				e.printStackTrace();
			}

		}



		//===============================================================


		if (strCommand.equalsIgnoreCase("Update")) {
			try {

				leave_purp = request.getParameter("leave_purp");
				cert = request.getParameter("cert");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				appldate = request.getParameter("appldate");
				days_prf = Integer.parseInt(request.getParameter("days_prf"));
				days_suff = Integer.parseInt(request.getParameter("days_suff"));
				add1 = request.getParameter("add1");
				add2 = request.getParameter("add2");
				add3 = request.getParameter("add3");
				String pertain=	 request.getParameter("pertain");
				int leave_year=Integer.parseInt(request.getParameter("leave_ids"));
				int sl_nos=Integer.parseInt(request.getParameter("sl_nos"));

				java.sql.Date f1 = null;
				//System.out.println("before converting date");
				String dateString1 = appldate;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
				"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(appldate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				//System.out.println(appldate);
				phno=request.getParameter("phno");
				//String off_name=request.getParameter("rname");
				//String off_desg=request.getParameter("rdesig");
				String may_purpose=request.getParameter("may_purpose");
				String frm_dt="", to_dt="";


				///sql1 = "update  HRM_LEAVE_APPLN_MST set UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID=?  where  LEAVE_APPLN_SLNO='"+slno+"'  and LEAVE_APPLN_YEAR='"+leave_id+"' ";

				sql = "SELECT TO_CHAR(MIN(FROM_DATE),'dd/mm/yyyy')AS frm_date , " +
				"  TO_CHAR(MAX(TO_DATE),'dd/mm/yyyy')       AS to_dt, " +
				"  SUM(NO_OF_DAYS)                          AS total_day " +
				"FROM TWADPHASE2.HRM_LEAVE_APPLN_TRN " +
				"WHERE LEAVE_APPLN_SLNO="+sl_nos+" " +
				"AND LEAVE_APPLN_YEAR  ="+leave_year+""
				;


				Statement stt5 = connection.createStatement();
				stt5.executeQuery(sql);

				results3 = stt5.executeQuery(sql);

				//System.out.println("inside adding total no off days===========");
				int rs31=0;
				if(results3.next())

				{
					rs31 = Integer.parseInt(results3.getString("total_day"));
					frm_dt=results3.getString("frm_date");
					to_dt=results3.getString("to_dt");
					//System.out.println(department);

					//System.out.println(rs31);
				}


				sql1 = "UPDATE HRM_LEAVE_APPLN_MST " +
				"SET " +
				"  DATE_APPLIED         = to_date('"+appldate+"','dd/mm/yyyy'), " +
				"  LEAVE_FROM           = to_date('"+frm_dt+"','dd/mm/yyyy'), " +
				"  TOTAL_NO_OF_DAYS     = "+rs31+", " +
				"  PREFIX_NO_DAYS       = "+days_prf+", " +
				"  SUFFIX_NO_DAYS       = "+days_suff+", " +
				"  MC_ATTACHED          = '"+cert+"', " +
				"  ADDRESS1_DUR_LEAVE   = '"+add1+"', " +
				"  ADDRESS2_DUR_LEAVE   = '"+add2+"', " +
				"  ADDRESS3_DUR_LEAVE   = '"+add3+"', " +
				"  UPDATED_BY_USER_ID   = '"+updatedby+"', " +
				"  UPDATED_DATE         = clock_timestamp(), " +
				"  PROCESS_FLOW_ID      = 'MD', " +
				"  CONTACT_PHONE_NO     = '"+phno+"', " +
				"  LEAVE_APPL_STATUS_ID = 'APL', " +
				"  PURPOSE_ALIAS_CODE   = '"+may_purpose+"', " +
				"  PURPOSE_OTHERS       = '"+leave_purp+"', " +
				"  TO_DATE              = to_date('"+to_dt+"','dd/mm/yyyy'), " +
				"  PERIOD_PERTAINS      = '"+pertain+"' " +
				"WHERE LEAVE_APPLN_YEAR   = "+leave_year+" " +
				"AND LEAVE_APPLN_SLNO     = "+sl_nos+"";

			//	System.out.println(sql1);

				ps = connection.prepareStatement(sql1);

				ps.executeQuery();

				xml = "<response><status>success</status><command>Update</command><slno>"+leave_year+"-"+sl_nos+" </slno></response>";

				//System.out.println(xml);
				ps.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}


		//========================================================================
		if (strCommand.equalsIgnoreCase("db_verify"))
		{

		//	System.out.println("Inside from date _ to date check");
			int eid=Integer.parseInt(request.getParameter("eid1"));	

			String date_frm=request.getParameter("date_frm");	

			off_deput=request.getParameter("off_deput");	
			String date_to=request.getParameter("date_to");		
			Date tmp_frm=cm.date_convertion(date_frm);
			Date tmp_to=cm.date_convertion(date_to);
			String mysql_his = "SELECT TO_CHAR(from_date,'dd/mm/yyyy') AS from_date, " +
			"  TO_CHAR(to_date,'dd/mm/yyyy')        AS to_date " +
			"FROM hrm_leave_appln_trn " +
			"WHERE employee_id=? and LEAVE_TYPE_ID<>'"+off_deput+"'";

			System.out.println(mysql_his); 
			ArrayList frm_dts=new ArrayList<Date>();
			ArrayList to_dts=new ArrayList<Date>();
			try {

				PreparedStatement stt_his = connection.prepareStatement(mysql_his);
				stt_his.setInt(1, eid);
				ResultSet ems_his = stt_his.executeQuery();
				while (ems_his.next())
				{

					Date fr=cm.date_convertion(ems_his.getString("from_date"));
					frm_dts.add(fr);
					Date td=cm.date_convertion(ems_his.getString("to_date"));
					to_dts.add(td);
					System.out.println("db_from   "+fr+"                     db_to "+td);


				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				e.getMessage();
			}

			Iterator fr_check= frm_dts.iterator();	
			Iterator to_check= to_dts.iterator();

			int local_flag=0;
			String flg="truee";
			String data;
			//if(local_flag==0)
			//mass:
			while(fr_check.hasNext()&&to_check.hasNext())
			{								
				if(local_flag==0)
				{
					Date db_to=(Date) to_check.next();
					Date db_frm=(Date) fr_check.next();

					if(db_to!=tmp_to || db_frm!=tmp_frm)
					{
						if((tmp_frm.after(db_to))&& (tmp_frm.after(db_frm)))
						{
							if(local_flag==0 )
								if((tmp_to.after(db_to))&& (tmp_to.after(db_frm)))
								{
									local_flag=0;
								}
								else
								{
									local_flag=1;
									break;
								}
						}
						else if((tmp_frm.before(db_to))&& (tmp_frm.before(db_frm)))
						{
							if(local_flag==0 )
								if((tmp_to.before(db_to))&& (tmp_to.before(db_frm)))
								{
									local_flag=0;
								}
								else
								{
									local_flag=1;
									break;
								}
						}
						else
						{
							local_flag=1;
							break;
						}
					}
					else
					{
					//	System.out.println("problem occur by equal");
						local_flag=1;
						break;
					}
				}						
			}





			try {
				if(local_flag==0)
				{
					data="valid";
					xml = "<response><command>db_verify_valid</command><status>success</status></response>";
				}else
				{
					data="fail";
					xml = "<response><command>db_verify</command><status>success</status></response>";
				}
				//System.out.println("data   "+data);


			//	System.out.println("my xml"+xml);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				e.getMessage();
			}

		}



		//============================================================

	//	System.out.println(xml);
		pw.write(xml);

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {

		//System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;

	}
}