package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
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
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//import org.apache.naming.java.javaURLContextFactory;

import rex.utils.S;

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

public class hrm_leave_appl extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	ResultSet results4 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			LoadDriver driver = new LoadDriver();
			connection = driver.getConnection();
			

		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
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
			System.out.println(session);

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
		String leave_purp = "", eid1 = "", laid = "", add1 = "", appldate = "", add2 = "", add3 = "", cert = "", leave_type = "", txt1 = "", sql1 = "";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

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
		System.out.println(strCommand);

		if (strCommand.equalsIgnoreCase("Add")) {
			try {

				
				String from_date_val=request.getParameter("fromdate");
				String[] frm_dt_ele = null;
				frm_dt_ele = from_date_val.split(",");				
				int from_dt_len = frm_dt_ele.length;
				String mst_req_dt=frm_dt_ele[from_dt_len-1];
				
				String to_date_val=request.getParameter("todate");
				String[] to_date_ele = null;
				to_date_ele = to_date_val.split(",");
				int to_dt_len = to_date_ele.length;
				
				//System.out.println("to_dt_len "+to_dt_len);
				String mst_req_to_dt="";
				if(to_dt_len==1)
				 mst_req_to_dt=to_date_ele[to_dt_len-1];
				else
					mst_req_to_dt=to_date_ele[to_dt_len-2];
				String no_of_days_val=request.getParameter("noofdays");
				String[] no_of_days_ele = null;
				no_of_days_ele = no_of_days_val.split(",");	
				
				String leave_type_val=request.getParameter("leave_type");
				String[] leave_type_ele = null;
				leave_type_ele = leave_type_val.split(",");
				
				String frm_session_arr=request.getParameter("f_sess");
				String[] frm_session_ele = null;
				frm_session_ele = frm_session_arr.split(",");	
				
				String to_session_arr=request.getParameter("t_sess");
				String[] to_session_ele = null;
				to_session_ele = to_session_arr.split(",");	
				
				leave_purp = request.getParameter("leave_purp");
				cert = request.getParameter("cert");
				eid1 = request.getParameter("eid1");
				offid = request.getParameter("offid1");
				int leave_id = Integer.parseInt(request
						.getParameter("leave_id"));

				appldate = request.getParameter("appldate");
				days_prf = Integer.parseInt(request.getParameter("days_prf"));
				days_suff = Integer.parseInt(request.getParameter("days_suff"));
				int tot_no_of_days = Integer.parseInt(request.getParameter("txt4"));
				add1 = request.getParameter("add1");
				add2 = request.getParameter("add2");
				add3 = request.getParameter("add3");
				String pertain=	 request.getParameter("pertain");
			
				
				
				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = appldate;
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d1;
				d1 = dateFormat1.parse(appldate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				System.out.println(appldate);

				PreparedStatement ps = connection
						.prepareStatement("select max(LEAVE_APPLN_SLNO) from HRM_LEAVE_APPLN_MST");
				results3 = ps.executeQuery();

				while (results3.next()) {

					auto_no = (results3.getInt(1)) + 1;

				}

				String[] ItemNames;
				String[] ItemNames1;
				String[] ItemNames2;
				String[] ItemNames3;

				ItemNames = request.getParameterValues("leave_type");
				ItemNames1 = request.getParameterValues("txt2");
				ItemNames2 = request.getParameterValues("txt1");
				ItemNames3 = request.getParameterValues("txt3");
				String phno=request.getParameter("phno");
				//String off_name=request.getParameter("rname");
				//String off_desg=request.getParameter("rdesig");
				String may_purpose=request.getParameter("may_purpose");
				//PURPOSE_ALIAS_CODE,PURPOSE_OTHERS
				

				//String txt11 = ItemNames2[0];
				//System.out.println(txt11);&phno="+phno+"&rname="+rname+"&rdesig="+rdesig

				java.sql.Date f2 = null;
				System.out.println("before converting date");
				String dateString2 = mst_req_dt;
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(
						"dd/MM/yyyy");

				java.util.Date d2;
				d2 = dateFormat2.parse(mst_req_dt.trim());
				dateFormat2.applyPattern("yyyy-MM-dd");
				dateString2 = dateFormat2.format(d2);
				f2 = java.sql.Date.valueOf(dateString2);
				System.out.println(f2);
				
				Date to_dtt=cm.date_convertion(mst_req_to_dt);

				sql = "INSERT " +
				"INTO HRM_LEAVE_APPLN_MST " +
				"  ( " +
				"    LEAVE_APPLN_SLNO, " +
				"    EMPLOYEE_ID, " +
				"    PREFIX_NO_DAYS, " +
				"    DATE_APPLIED, " +
				"    SUFFIX_NO_DAYS, " +
				"    OFFICE_ID, " +
				//"    LEAVE_PURPOSE_ID, " +
				"    MC_ATTACHED, " +
				"    ADDRESS1_DUR_LEAVE, " +
				"    ADDRESS2_DUR_LEAVE, " +
				"    ADDRESS3_DUR_LEAVE, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID, " +
				"    LEAVE_APPLN_YEAR, " +
				"    TOTAL_NO_OF_DAYS, " +
				"    LEAVE_FROM, " +
				"    LEAVE_APPL_STATUS_ID, " +
				"    CONTACT_PHONE_NO, " +
				"    PURPOSE_ALIAS_CODE, " +
				"    PURPOSE_OTHERS," +
				"    TO_DATE, " +
				"    Period_pertains  " +
				
				//"    RECOMMEND_OFFICER_NAME, " +
				//"    RECOMMEND_OFFICER_DESIG " +
				
				//"    LTC_PROPOSED " +
				"  ) " +
				"  VALUES " +
				"  ( " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				//"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    clock_timestamp(), " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				//"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?"+
				"  )";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setInt(1, auto_no);
				st.setString(2, eid1);
				st.setInt(3, days_prf);
				st.setDate(4, f1);

				st.setInt(5, days_suff);
				st.setString(6, offid);

				//st.setInt(7, 0);
				st.setString(7, cert);
				st.setString(8, add1);
				st.setString(9, add2);
				st.setString(10, add3);
				st.setString(11, updatedby);
				//st.setDate(12, clock_timestamp());
				st.setString(12, "CR");

				st.setInt(13, leave_id);

				st.setInt(14, tot_no_of_days);
				st.setDate(15, f2);
				st.setString(16, "APL");
				st.setString(17, phno);
				st.setString(18,may_purpose);
				st.setString(19, leave_purp);
				st.setDate(20, to_dtt);
				st.setString(21, pertain);
				

				st.executeQuery();

				st.close();
				connection.commit();

				for (int i = 0, j = 0, k = 0, l = 0; i < leave_type_ele.length && j < no_of_days_ele.length	&&  k < frm_dt_ele.length && l < to_date_ele.length; i++, j++, k++, l++)

			{

					sql1 = "INSERT " +
					"INTO HRM_LEAVE_APPLN_TRN " +
					"  ( " +
					"    LEAVE_APPLN_SLNO, " +
					"    LEAVE_APPLN_YEAR, " +
					"    EMPLOYEE_ID, " +
					"    OFFICE_ID, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID, " +
					"    LEAVE_TYPE_ID, " +
					"    NO_OF_DAYS, " +
					"    FROM_DATE, " +
					"    TO_DATE, " +
					"    FROM_SESSION, " +
					"    TO_SESSION " +
				
					"  ) " +
					"  VALUES " +
					"  ( " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    clock_timestamp(), " +
					"    ?, " +					
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ? " +
					"  )";

					System.out.println(sql1);

					PreparedStatement st1 = connection.prepareStatement(sql1);
					st1 = connection.prepareStatement(sql1);
					st1.setInt(1, auto_no);
					st1.setInt(2, leave_id);

					st1.setString(3, eid1);

					st1.setString(4, offid); // st1.setDate(5,f2);

					st1.setString(5, updatedby);
					//st1.setTimestamp(6, ts);
					st1.setString(6, "CR");
					st1.setString(7, leave_type_ele[i]);
					st1.setString(8, no_of_days_ele[j]);
					Date fn=cm.date_convertion(frm_dt_ele[k]);
					//String frm_cvn_dt=
					st1.setDate(9, fn);
					Date tdn=cm.date_convertion(to_date_ele[l]);
					st1.setDate(10,tdn );
					st1.setString(11,frm_session_ele[l] );
					st1.setString(12,to_session_ele[l] );
					

					st1.executeQuery();
					
					st1.close();
				}
				xml = "<response><status>success</status><command>Add</command><slno>"+leave_id+"-"+auto_no+" </slno></response>";
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		
		if (strCommand.equalsIgnoreCase("db_verify"))
		{
			int eid=Integer.parseInt(request.getParameter("eid1"));	
			String date_frm=request.getParameter("date_frm");	
			String date_to=request.getParameter("date_to");	
			Date tmp_frm=cm.date_convertion(date_frm);
			Date tmp_to=cm.date_convertion(date_to);
			String mysql_his = "SELECT TO_CHAR(from_date,'dd/mm/yyyy') AS from_date, " +
			"  TO_CHAR(to_date,'dd/mm/yyyy')        AS to_date " +
			"FROM hrm_leave_appln_trn " +
			"WHERE employee_id=? and process_flow_id in ('CF','FR')";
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
				stt_his.close();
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
						System.out.println("problem occur by equal");
						local_flag=1;
						break;
					}
				}						
			}
			
			try {
				if(local_flag==0)
				{
					data="valid";
				}else
				{
					data="fail";
				}
				System.out.println("data   "+data);
				xml = "<response><command>db_verify</command><flag>Success</flag><reply>"+data+"</reply></response>";

				System.out.println("my xml"+xml);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				e.getMessage();
			}

		}
	if (strCommand.equalsIgnoreCase("chk")) {
		
			
		
		int eid=Integer.parseInt(request.getParameter("eid1"));	
		System.out.println("   eid  "+eid);

		String myinput=request.getParameter("date_strs");		
		System.out.println("myinput    "+myinput  );
		String[] inputdt_ar=myinput.split(",");
		int my_len_code=inputdt_ar.length;
		String temp_fir=null;
		String temp_to=null;		
		Date lastfrm=null,last_to=null;
		ArrayList frn_dt=new ArrayList<Date>();
		ArrayList to_dt=new ArrayList<Date>();
		System.out.println("------------------------------------------------------------------------------------------------");
		for(int n=0;n<my_len_code;n++)
		{

			try{
				String datess=inputdt_ar[n].toString();
				String[] dt_ar=datess.split("-");
				//System.out.println("from   :  "+  dt_ar[0]+"     and  To  :    "+dt_ar[1]);
				Date tmp_frm=cm.date_convertion(dt_ar[0]);
				Date tmp_to=cm.date_convertion(dt_ar[1]);
				frn_dt.add(tmp_frm);
				to_dt.add(tmp_to);			
				lastfrm=tmp_frm;
				last_to=tmp_to;
				int sizee=frn_dt.size();		
			}
			catch(Exception ee)
			{
				ee.getMessage();
			}			
		}
		Iterator from_itr= frn_dt.iterator();
		Iterator too_itr= to_dt.iterator();	
	
		int flag=0;
		int local_flag=0;
		int i=0;
		

		String mysql_his = "SELECT TO_CHAR(from_date,'dd/mm/yyyy') AS from_date, " +
		"  TO_CHAR(to_date,'dd/mm/yyyy')        AS to_date " +
		"FROM hrm_leave_appln_trn " +
		"WHERE employee_id=? and process_flow_id = 'FR'";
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
			stt_his.close();
			ems_his.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			e.getMessage();
		}

		Iterator fr_check= frm_dts.iterator();	
		Iterator to_check= to_dts.iterator();

		//int local_flag=0;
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

				if(db_to!=last_to || db_frm!=lastfrm)
				{
					if((lastfrm.after(db_to))&& (lastfrm.after(db_frm)))
					{
						if(local_flag==0 )
							if((last_to.after(db_to))&& (last_to.after(db_frm)))
							{
								local_flag=0;
							}
							else
							{
								local_flag=1;
								break;
							}
					}
					else if((lastfrm.before(db_to))&& (lastfrm.before(db_frm)))
					{
						if(local_flag==0 )
							if((last_to.before(db_to))&& (last_to.before(db_frm)))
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
					System.out.println("problem occur by equal");
					local_flag=1;
					break;
				}
			}						
		}
		String data_new;
		
			if(local_flag==0)
			{
				data_new="db_ok";
			}else
			{
				data_new="db_prob";
			}
		while(from_itr.hasNext()&&too_itr.hasNext())
		{
			i++;
			Date to=(Date) too_itr.next();
			Date frm=(Date) from_itr.next();
			if(flag==0)
				if(frm!=lastfrm&&to!=last_to)
				{					
					if(flag==0)
						if((lastfrm.after(to))&& (lastfrm.after(frm)))
						{
							if(flag==0 )
								if((last_to.after(to))&& (last_to.after(frm)))
								{

									flag=0;
								}
								else
								{
									flag=1;
									
								}
						}
						else if((lastfrm.before(to))&& (lastfrm.before(frm)))
						{
							if((last_to.before(to))&& (last_to.before(frm)))
							{
								flag=0;
							}
							else
							{								flag=1;
								
							}
						}
						else
						{
							flag=1;
						
						}
					System.out.println(flag);			
				}

		}
	
		String new_date="";
		if(flag==0)
		{
			data="Valid";
		}else
		{
			data="fail";
		}

		System.out.println("------------------------------------"+   i  +" value------------------------------------------------------------");
		xml = "<response> <command>chk</command><flag>Success</flag><reply>"+data+"</reply><reply_db>"+data_new+"</reply_db></response>";

		System.out.println("my xml"+xml);

	}
	else 	if (strCommand.equalsIgnoreCase("chk_new")) {
		
			
		
		int eid=Integer.parseInt(request.getParameter("eid1"));	
		System.out.println("   eid  "+eid);

		String myinput=request.getParameter("date_strs");		
		System.out.println("myinput    "+myinput  );
		String[] inputdt_ar=myinput.split(",");
		int my_len_code=inputdt_ar.length;
		String temp_fir=null;
		String temp_to=null;		
		Date lastfrm=null,last_to=null;
		ArrayList frn_dt=new ArrayList<Date>();
		ArrayList to_dt=new ArrayList<Date>();
		System.out.println("------------------------------------------------------------------------------------------------");
		for(int n=0;n<my_len_code;n++)
		{

			try{
				String datess=inputdt_ar[n].toString();
				String[] dt_ar=datess.split("-");
				//System.out.println("from   :  "+  dt_ar[0]+"     and  To  :    "+dt_ar[1]);
				Date tmp_frm=cm.date_convertion(dt_ar[0]);
				Date tmp_to=cm.date_convertion(dt_ar[1]);
				frn_dt.add(tmp_frm);
				to_dt.add(tmp_to);			
				lastfrm=tmp_frm;
				last_to=tmp_to;
				int sizee=frn_dt.size();		
			}
			catch(Exception ee)
			{
				ee.getMessage();
			}			
		}
		Iterator from_itr= frn_dt.iterator();
		Iterator too_itr= to_dt.iterator();	
	
		int flag=0;
		int local_flag=0;
		int i=0;
		

		String mysql_his = "SELECT TO_CHAR(from_date,'dd/mm/yyyy') AS from_date, " +
		"  TO_CHAR(to_date,'dd/mm/yyyy')        AS to_date " +
		"FROM hrm_leave_appln_trn " +
		"WHERE employee_id=? and process_flow_id  in( 'FR','CF')";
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
			stt_his.close();
			ems_his.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			e.getMessage();
		}

		Iterator fr_check= frm_dts.iterator();	
		Iterator to_check= to_dts.iterator();

		//int local_flag=0;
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

				if(db_to!=last_to || db_frm!=lastfrm)
				{
					if((lastfrm.after(db_to))&& (lastfrm.after(db_frm)))
					{
						if(local_flag==0 )
							if((last_to.after(db_to))&& (last_to.after(db_frm)))
							{
								local_flag=0;
							}
							else
							{
								local_flag=1;
								break;
							}
					}
					else if((lastfrm.before(db_to))&& (lastfrm.before(db_frm)))
					{
						if(local_flag==0 )
							if((last_to.before(db_to))&& (last_to.before(db_frm)))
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
					System.out.println("problem occur by equal");
					local_flag=1;
					break;
				}
			}						
		}
		String data_new;
		
			if(local_flag==0)
			{
				data_new="db_ok";
			}else
			{
				data_new="db_prob";
			}
		while(from_itr.hasNext()&&too_itr.hasNext())
		{
			i++;
			Date to=(Date) too_itr.next();
			Date frm=(Date) from_itr.next();
			if(flag==0)
				if(frm!=lastfrm&&to!=last_to)
				{					
					if(flag==0)
						if((lastfrm.after(to))&& (lastfrm.after(frm)))
						{
							if(flag==0 )
								if((last_to.after(to))&& (last_to.after(frm)))
								{

									flag=0;
								}
								else
								{
									flag=1;
									
								}
						}
						else if((lastfrm.before(to))&& (lastfrm.before(frm)))
						{
							if((last_to.before(to))&& (last_to.before(frm)))
							{
								flag=0;
							}
							else
							{								flag=1;
								
							}
						}
						else
						{
							flag=1;
						
						}
					System.out.println(flag);			
				}

		}
	
		String new_date="";
		if(flag==0)
		{
			data="Valid";
		}else
		{
			data="fail";
		}

		System.out.println("------------------------------------"+   i  +" value------------------------------------------------------------");
		xml = "<response> <command>chk</command><flag>Success</flag><reply>"+data+"</reply><reply_db>"+data_new+"</reply_db></response>";

		System.out.println("my xml"+xml);

	}

	
		if (strCommand.equalsIgnoreCase("cutoff")) 
		{
		
			
			int empid = Integer.parseInt(request.getParameter("empid"));
			System.out.print(empid);
			try
			{
			xml = "<response> <command>cutoff</command>";
			String mysql = "SELECT * " +
			"FROM " +
			"  (SELECT * " +
			"  FROM HRM_LEAVE_BALANCE_TRN " +
			"  WHERE employee_id  =? " +
			"  AND process_flow_id='FR' " +
			"  )aa " +
			"LEFT OUTER JOIN " +
			"  (SELECT employee_id, " +
			"    TO_CHAR(CUTOFF_DATE,'dd/mm/yyyy') AS CUTOFF_DATE " +
			"  FROM hrm_leave_cutoff_cfg " +
			"  WHERE process_flow_id='FR' " +
			"  )bb " +
			"ON aa.employee_id=bb.employee_id"
;
			PreparedStatement stt = connection.prepareStatement(mysql);
			stt.setInt(1, empid);
			ResultSet ems = stt.executeQuery();
			if (ems.next())
			{
				xml += "<flag>Success</flag><CUTOFF_DATE>"
						+ ems.getString("CUTOFF_DATE")
						+ "</CUTOFF_DATE> ";
				
			}
			else
			{
				xml += "<flag>failure</flag>";
			}
			stt.close();
			ems.close();
			}
			catch(SQLException e)
			{
				e.getMessage();
				xml = "<response> <command>cutoff</command><flag>failure</flag>";
				
			}
			xml += "</response>";
			System.out.println("my xml"+xml);
			
		}
		if (strCommand.equalsIgnoreCase("compare")) {
			//cut_off_dt="+cut_off_dt +"&appl_date="+appl_date;
			xml = "<response> <command>compare</command><flag>Success</flag>";
			try{
			String app_dt=request.getParameter("appl_date");
			String cut_off_dt=request.getParameter("cut_off_dt");
			Date app_date=cm.date_convertion(app_dt);
			Date cut_off_date=cm.date_convertion(cut_off_dt);
			
			
			//String State="";
			
			System.out.println("app_date   :"+app_date+ "   cut_off_date    "+cut_off_date);
			if(app_date.after(cut_off_date))
			{
				//State="ok";
				xml+="<state>ok</state>";
			}
			else
			{
				//State="prob";
				xml+="<state>prob</state>";
			}
			
			}
			catch(Exception ee)
			{
				ee.getMessage();
				xml+="<state>prob</state>";
			}
			xml+="</response>";

			System.out.println("date comparion "+xml);
		}
		
		if (strCommand.equalsIgnoreCase("load_leave")) {
			try {
				System.out.println("load_leave");
				//String inputs = request.getParameter("selectedval");
				
				int empid=Integer.parseInt(request.getParameter("empid"));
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
					ent_str.close();
					ent_rs.close();
				
				String sqlstr = "SELECT * " +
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
				sttrrr.close();
				emrs.close();

			} catch (Exception e) {
				xml = "<response> <command>load_leave</command><flag>failure</flag>";
				e.getMessage();
			}
			xml += "</response>";

			
		}
		if (strCommand.equalsIgnoreCase("domcall")) 
		{
			try 
			{
				//System.out.println("domcall");
				String inputs = request.getParameter("selectedval");
				int last_no_of = Integer.parseInt(request.getParameter("last_no_of_day"));
				//System.out.println("last_no_of   "+last_no_of);
				int empid=Integer.parseInt(request.getParameter("eid1"));
				//System.out.println("inputs           " + inputs);
				xml = "<response> <command>domcall</command><flag>Success</flag>";
				String[] elements = null;
				elements = inputs.split(",");
				int nn = elements.length;
				String lev_typ = "";
				for (int i = 0; i < nn; i++) {

					lev_typ += "'" + elements[i].toString() + "',";
				}
				int temp = lev_typ.length();
				lev_typ = lev_typ.substring(0, temp - 1);

				// int nn = elements.length;
				String last_sele=elements[nn-1].toString();
				
				//System.out.println("last_sele   "+last_sele);
				String app_entry="SELECT count(LEAVE_APPL_STATUS_ID) as cnt " +
				"FROM HRM_LEAVE_APPLN_MST " +
				"WHERE employee_id                           =? " +
				"AND HRM_LEAVE_APPLN_MST.LEAVE_APPL_STATUS_ID='APL'";
				
				int balance_upto = 0;
				int balance_over = 0;
				int avail_sofar=0;
				int max_day_allowed=0;
				
				int MAX_BAL_DAYS_ALLOWED=0;
				
				try {
					PreparedStatement ent_str = connection.prepareStatement(app_entry);
					ent_str.setInt(1, empid);
					 ResultSet ent_rs = ent_str.executeQuery();
						if (ent_rs.next()) {
							xml += "<cnt>"
									+ ent_rs.getInt("cnt")
									+ "</cnt> ";
							
						}
						ent_str.close();
						ent_rs.close();
//						String app_availbility="SELECT LEAVE_TYPE_ID, " +
//						"  BALANCE_UPTO_LIMIT, " +
//						"  BALANCE_OVER_LIMIT, " +
//						"  AVAILED_SOFAR, " +
//						"  MAX_DAYS_ALLOWED " +
//						"FROM " +
//						"  (SELECT * FROM HRM_LEAVE_ATTRIBUTES_MST WHERE leave_type_code=? " +
//						"  )cc " +
//						"LEFT OUTER JOIN " +
//						"  (SELECT * " +
//						"  FROM HRM_LEAVE_BALANCE_TRN " +
//						"  WHERE employee_id=? " +
//						"  AND leave_type_id=? " +
//						"  )bb " +
//						"ON bb.LEAVE_TYPE_ID=cc.LEAVE_TYPE_CODE";
//
//						
//						PreparedStatement ps_avail = connection.prepareStatement(app_availbility);
//						
//						ps_avail.setString(1, last_sele);
//						ps_avail.setInt(2, empid);
//						ps_avail.setString(3, last_sele);
//						
//						 ResultSet ent_rs_new = ps_avail.executeQuery();
//						
//							while (ent_rs_new.next()) {
//								//xml += "<totl>"
//										//+
//								System.out.println("under if loop ");
//								//ent_rs_new.
//								balance_upto=ent_rs_new.getInt("BALANCE_UPTO_LIMIT");
//								balance_over=ent_rs_new.getInt("BALANCE_OVER_LIMIT");
//								avail_sofar=ent_rs_new.getInt("AVAILED_SOFAR");
//								max_day_allowed=ent_rs_new.getInt("MAX_DAYS_ALLOWED");
//										//+ "</totl> ";
//								
//							}
						String app_availbility="SELECT LEAVE_TYPE_ID, " +
						"  BALANCE_UPTO_LIMIT, " +
						"  BALANCE_OVER_LIMIT, " +
						"  AVAILED_SOFAR, " +
						"  MAX_DAYS_ALLOWED, " +
						"  MAX_BAL_DAYS_ALLOWED " +
						"FROM " +
						"  (SELECT * FROM HRM_LEAVE_ATTRIBUTES_MST WHERE leave_type_code='"+last_sele+"' and PROCESS_FLOW_ID='FR'" +
						"  )cc " +
						"LEFT OUTER JOIN " +
						"  (SELECT * " +
						"  FROM HRM_LEAVE_BALANCE_TRN " +
						"  WHERE employee_id="+empid+" " +
						"  AND leave_type_id='"+last_sele+"' " +
						"  )bb " +
						"ON bb.LEAVE_TYPE_ID=cc.LEAVE_TYPE_CODE";
		System.out.println(app_availbility);
						
						PreparedStatement ps_avail = connection.prepareStatement(app_availbility);
						
						//ps_avail.setString(1, leave_type_id_is);
						//ps_avail.setInt(2, eid);
						//ps_avail.setString(3, leave_type_id_is);
						//System.out.println(" Query "+ps_avail);
						 ResultSet ent_rs_new = ps_avail.executeQuery();
						
							while (ent_rs_new.next()) {
								//xml += "<totl>"
										//+
								System.out.println("under if loop ");
								//ent_rs_new.
								balance_upto=ent_rs_new.getInt("BALANCE_UPTO_LIMIT");
								balance_over=ent_rs_new.getInt("BALANCE_OVER_LIMIT");
								avail_sofar=ent_rs_new.getInt("AVAILED_SOFAR");
								MAX_BAL_DAYS_ALLOWED=ent_rs_new.getInt("MAX_BAL_DAYS_ALLOWED");
								max_day_allowed=ent_rs_new.getInt("MAX_DAYS_ALLOWED");
										//+ "</totl> ";
								
							}
							ps_avail.close();
							ent_rs_new.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					e.getMessage();
				}

						
//				int tot_leave_avail=0;
//			//	System.out.println("last_selelast_selelast_sele   "+ last_sele);
//				if(last_sele.equalsIgnoreCase("EL"))
//				{
//					 
//					//System.out.println("loop one");
//					tot_leave_avail=(balance_upto+balance_over)-last_no_of;
//					 xml += "<avail_leave>"+tot_leave_avail+"</avail_leave>";
//				}
//				else
//				{
//					//System.out.println("loop two");
//					tot_leave_avail=(max_day_allowed-avail_sofar)-last_no_of;					
//					xml += "<avail_leave>"+tot_leave_avail+"</avail_leave>";
//				}
				
				int tot_leave_avail=0;
				//	System.out.println("last_selelast_selelast_sele   "+ last_sele);
					if(last_sele.equalsIgnoreCase("EL"))
					{
						 
						//System.out.println("loop one");
						//tot_leave_avail=MAX_BAL_DAYS_ALLOWED-(balance_upto+balance_over)-(no_of_days+1);
						tot_leave_avail=(balance_upto+balance_over)-(last_no_of+1);
						 xml += "<avail_leave>"+tot_leave_avail+"</avail_leave>";
					}
					else
					{
						//System.out.println("loop two");
						tot_leave_avail=(avail_sofar)-(last_no_of+1);					
						xml += "<avail_leave>"+tot_leave_avail+"</avail_leave>";
					}
						//int bal_upto=Integer.parseInt(balance_upto);
						//int bal_over=Integer.parseInt(balance_over);
						
						//System.out.println("    tot_leave_avail for EL   "+tot_leave_avail);
						
						
							
						
						
						
				//System.out.println("lev_typ   " + lev_typ);
				// String tempstri = elements[i].toString();
				String sqlstr = "SELECT * " +
				"FROM " +
				"  (SELECT * " +
				"  FROM HRM_LEAVE_CUTOFF_MST " +
				"  WHERE EMPLOYEE_ID   =? " +
				"  AND PROCESS_FLOW_ID ='FR' " +
        	"AND LEAVE_TYPE_ID NOT IN (" + lev_typ + ") " +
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
				"ON AA.LEAVE_TYPE_ID=BB.LEAVE_TYPE_CODE";

				System.out.println("my query           " + sqlstr);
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
				sttrrr.close();
				emrs.close();

			} catch (SQLException e) {
				xml = "<response> <command>domcall</command><flag>failure</flag>";
				e.getMessage();
			}
			xml += "</response>";

			
		}

		

	

		if (strCommand.equalsIgnoreCase("Get")) {
			try {

				String eid = request.getParameter("laid");
				// System.out.println(eid);
				xml += "<response>";
				empstmt.setString(1, eid);
				ResultSet emprs = empstmt.executeQuery();
				if (emprs.next()) {
					laid = emprs.getString("LEAVE_APPLN_SLNO");
					// System.out.println(laid.substring(4));
					// System.out.println(laid.substring(0, 4));
					xml += "<laid>" + laid + "</laid> ";
					xml += "<leave_id>" + emprs.getString("LEAVE_APPLN_YEAR")
							+ "</leave_id> ";
					xml += "<eid1>" + emprs.getString("EMPLOYEE_ID")
							+ "</eid1> ";

					xml += "<offid1>" + emprs.getString("OFFICE_ID")
							+ "</offid1> ";
					xml += "<leave_type>" + emprs.getString("LEAVE_TYPE_ID")
							+ "</leave_type> ";

					java.sql.Date DateOfFormation4 = emprs.getDate("FROM_DATE");
					java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date14 = sdf4.format(DateOfFormation4);
					xml += "<txt1>" + date14 + "</txt1> ";
					xml += "<txt2>" + emprs.getString("NO_OF_DAYS")
							+ "</txt2> ";

					java.sql.Date DateOfFormation5 = emprs.getDate("TO_DATE");
					java.text.SimpleDateFormat sdf5 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date15 = sdf5.format(DateOfFormation5);
					xml += "<txt3>" + date15 + "</txt3> ";

					xml += "<process_flow_id>"
							+ emprs.getString("PROCESS_FLOW_ID")
							+ "</process_flow_id> ";
					xml += "<status>success</status> ";
				}
				ps = connection
						.prepareStatement("select * from HRM_LEAVE_APPLN_MST where LEAVE_APPLN_SLNO=?");
				ps.setString(1, eid);
				ResultSet rss = ps.executeQuery();

				if (rss.next()) {

					xml += "<laid>" + laid + "</laid> ";
					xml += "<leave_purp>" + rss.getString("LEAVE_PURPOSE_ID")
							+ "</leave_purp> ";
					xml += "<days_prf>" + rss.getInt("PREFIX_DAYS")
							+ "</days_prf> ";

					xml += "<days_suff>" + rss.getInt("SUFFIX_DAYS")
							+ "</days_suff> ";
					xml += "<cert>" + rss.getString("MC_ATTACHED") + "</cert> ";
					xml += "<add1>" + rss.getString("ADDRESS1_DUR_LEAVE")
							+ "</add1> ";
					xml += "<add2>" + rss.getString("ADDRESS2_DUR_LEAVE")
							+ "</add2> ";
					xml += "<add3>" + rss.getString("ADDRESS3_DUR_LEAVE")
							+ "</add3> ";
					xml += "<txt4>" + rss.getString("TOTAL_NO_OF_DAYS")
							+ "</txt4> ";
					java.sql.Date DateOfFormation3 = rss
							.getDate("DATE_APPLIED");
					java.text.SimpleDateFormat sdf3 = new java.text.SimpleDateFormat(
							"dd/MM/yyyy");
					String date13 = sdf3.format(DateOfFormation3);

					xml += "<appldate>" + date13 + "</appldate> ";
					xml += "<status>success</status> ";

				} else {
					xml += "<status>Nodate</status> ";
				}

				xml += "</response>";
				System.out.println(xml);
				ps.close();
				rss.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if (strCommand.equalsIgnoreCase("LoadLoanID")) {
			xml = "<response>";

			try {

				count = 0;

				UserProfile empProfile = (UserProfile) session
						.getAttribute("UserProfile");

				System.out.println("user id::" + empProfile.getEmployeeId());
				int empid = empProfile.getEmployeeId();
				int oid = 0;
				try {
					ps = connection
							.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
					ps.setInt(1, empid);
					results3 = ps.executeQuery();
					if (results3.next()) {
						oid = results3.getInt("OFFICE_ID");
					}

				} catch (Exception e) {
					System.out.println("catch" + e);
					// e.printStackTrace();
				}

				String sql3 = "select Sss.Employee_Id as Employee_Id,Employee_Name,Designation,LEAVE_APPLN_SLNO,LEAVE_APPLN_YEAR,LEAVE_TYPE_ID from (Select Offid,Employee_Id,Employee_Name,Employee_Initial,Gpf_No,Designation,Employee_Status_Id,Dob "
						+ " From(Select Office_Id As Offid,Office_Name From Com_Mst_Offices Where Office_Id=? )Aa Left Outer Join "
						+ "(Select A.Employee_Id,A.Employee_Name,A.Employee_Initial,A.Gpf_No,Employee_Status_Id,A.Dob,Date_Effective_From, "
						+ "Designation,B.Office_Id From (Select Employee_Id As Empid,Designation_Id,Office_Id,Employee_Status_Id, "
						+ "To_Char(Date_Effective_From,'dd/mm/yyyy')As Date_Effective_From From Hrm_Emp_Current_Posting )b Left Outer Join (SELECT Employee_Id,Employee_Name,Employee_Initial,Gpf_No,To_Char(Date_Of_Birth,'dd/mm/yyyy')As dob "
						+ "FROM Hrm_Mst_Employees)A ON A.Employee_Id=B.Empid "
						+ " Left Outer Join (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations )F "
						+ "On F.Desig=B.Designation_Id )Bb On Bb.Office_Id=Aa.Offid)Sss inner Join ( "
						+ "Select LEAVE_APPLN_SLNO,Employee_Id,LEAVE_APPLN_YEAR,LEAVE_TYPE_ID From HRM_LEAVE_APPLN_TRN )Ddd On Ddd.Employee_Id=Sss.Employee_Id "
						+ " order by Employee_Id";
				System.out.println(sql3);
				PreparedStatement st3 = connection.prepareStatement(sql3);
				st3.setInt(1, oid);
				ResultSet results5 = st3.executeQuery();
				while (results5.next()) {
					// xml=xml+"<option><id>"+rs.getInt("DESIGNATION_ID")+"</id><name>"+rs.getString("DESIGNATION")+"</name></option>";
					xml = xml + "<employee>";
					xml = xml + "<empid>" + results5.getString("Employee_Id")
							+ "</empid>";
					xml = xml + "<empname>"
							+ results5.getString("Employee_Name")
							+ "</empname>";
					// xml=xml+"<initial>"
					// +results3.getString("EMPLOYEE_INITIAL")+"</initial>";
					xml = xml + "<designation>"
							+ results5.getString("Designation")
							+ "</designation>";
					// xml=xml+"<dob>" +results3.getString("dob")+"</dob>";
					/*
					 * if( rs.getDate("DATE_OF_BIRTH")!=null) { String[]
					 * sd=rs.getDate("DATE_OF_BIRTH").toString().split("-");
					 * String od=sd[2]+"/"+sd[1]+"/"+sd[0]; xml=xml+"<dob>"
					 * +od+"</dob>"; } else { xml=xml+"<dob>"
					 * +rs.getDate("DATE_OF_BIRTH")+"</dob>"; }
					 */
					// xml=xml+"<gpf>" +results3.getString("GPF_NO")+"</gpf>";
					xml = xml + "<laid>"
							+ results5.getString("LEAVE_APPLN_SLNO")
							+ "</laid>";
					xml = xml + "<leave_id>"
							+ results5.getString("LEAVE_APPLN_YEAR")
							+ "</leave_id>";
					xml = xml + "<leave_type>"
							+ results5.getString("LEAVE_TYPE_ID")
							+ "</leave_type>";
					xml = xml + "</employee>";
					// System.out.println("ok");
					count++;
				}
				// System.out.println("count::"+count);
				if (count == 0)
					xml = "<response><flag>failure</flag>";
				else
					xml = xml + "<flag>success</flag>";
				System.out.println(xml);
				results3.close();
				ps.close();
			}

			catch (Exception e) {
				System.out.println(xml);
				System.out.println("catch........" + e);
				e.printStackTrace();

				xml = "<response><flag>failure</flag>";
			}

			xml = xml + "</response>";

		}

		System.out.println(xml);
		pw.write(xml);

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;

	}
}