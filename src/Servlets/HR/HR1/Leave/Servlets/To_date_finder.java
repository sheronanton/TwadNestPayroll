package Servlets.HR.HR1.Leave.Servlets;


//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

public class To_date_finder extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection con = null;
		try {

			ResourceBundle rs1 = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs1.getString("Config.DSN");
			String strhostname = rs1.getString("Config.HOST_NAME");
			String strportno = rs1.getString("Config.PORT_NUMBER");
			String strsid = rs1.getString("Config.SID");
			String strdbusername = rs1.getString("Config.USER_NAME");
			String strdbpassword = rs1.getString("Config.PASSWORD");
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			e.printStackTrace();
			

		}
		CommonModel  cm=new CommonModel();
		
		ResultSet rs = null, rss = null;
		PreparedStatement ps = null, pss = null;
		String xml = "";
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

	

		String command;
		command = request.getParameter("command");

		if (command.equalsIgnoreCase("to_dt_find")) {

			xml = "<response><command>to_dt_find</command>";
			try {
				
				String frm_dt= request.getParameter("input_dt");
				int no_of_days=Integer.parseInt(request.getParameter("no_of_days"));
				int balance_upto = 0;
				int balance_over = 0;
				int avail_sofar=0;
				int max_day_allowed=0;
				int MAX_BAL_DAYS_ALLOWED=0;
				int eid=Integer.parseInt(request.getParameter("eid"));
				String leave_type_id_is= request.getParameter("leave_type_id_is");
				try{
				String app_availbility="SELECT LEAVE_TYPE_ID, " +
				"  BALANCE_UPTO_LIMIT, " +
				"  BALANCE_OVER_LIMIT, " +
				"  AVAILED_SOFAR, " +
				"  MAX_DAYS_ALLOWED, " +
				"  MAX_BAL_DAYS_ALLOWED " +
				"FROM " +
				"  (SELECT * FROM HRM_LEAVE_ATTRIBUTES_MST WHERE leave_type_code='"+leave_type_id_is+"' and PROCESS_FLOW_ID='FR'" +
				"  )cc " +
				"LEFT OUTER JOIN " +
				"  (SELECT * " +
				"  FROM HRM_LEAVE_BALANCE_TRN " +
				"  WHERE employee_id="+eid+" " +
				"  AND leave_type_id='"+leave_type_id_is+"' " +
				"  )bb " +
				"ON bb.LEAVE_TYPE_ID=cc.LEAVE_TYPE_CODE";
System.out.println(app_availbility);
				
				PreparedStatement ps_avail = con.prepareStatement(app_availbility);
				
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
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			e.getMessage();
		}

				
		int tot_leave_avail=0;
	//	System.out.println("last_selelast_selelast_sele   "+ last_sele);
		if(leave_type_id_is.equalsIgnoreCase("EL"))
		{
			 
			//System.out.println("loop one");
			//tot_leave_avail=MAX_BAL_DAYS_ALLOWED-(balance_upto+balance_over)-(no_of_days+1);
			tot_leave_avail=(balance_upto+balance_over)-(no_of_days+1);
			 xml += "<bal_leave>"+tot_leave_avail+"</bal_leave>";
		}
		else
		{
			//System.out.println("loop two");
			tot_leave_avail=(avail_sofar)-(no_of_days+1);					
			xml += "<bal_leave>"+tot_leave_avail+"</bal_leave>";
		}
				
				
				Date frm_date=cm.date_convertion(frm_dt);
				
				ps = con.prepareStatement("select to_char((? + ?),'dd/mm/yyyy') as new_dt from dual");
				ps.setDate(1,(java.sql.Date) frm_date);
				ps.setInt(2,no_of_days);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<to_date>"
							+ rs.getString("new_dt")
							+ "</to_date>";
					
					
				}

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
				e.getMessage();
			}
			xml = xml + "</response>";

		}

		if (command.equalsIgnoreCase("to_dt_find_old")) {

			xml = "<response><command>to_dt_find_old</command>";
			try {
				
				String frm_dt= request.getParameter("input_dt"); 
				int no_of_days=Integer.parseInt(request.getParameter("no_of_day"));
				Date frm_date=cm.date_convertion(frm_dt);
				
				ps = con.prepareStatement("select to_char((? + ?),'dd/mm/yyyy') as new_dt from dual");
				ps.setDate(1,(java.sql.Date) frm_date);
				ps.setInt(2,no_of_days);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<to_date>"
							+ rs.getString("new_dt")
							+ "</to_date>";
					
					
				}

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
				e.getMessage();
			}
			xml = xml + "</response>";
			System.out.println("xml   "+xml);

		}
		if (command.equalsIgnoreCase("no_of_day")) {

			xml = "<response><command>no_of_day</command>";
			try {
				
				String frm_dt= request.getParameter("input_dt");
				String  to_date_frm=request.getParameter("to_date");
				Date frm_date=cm.date_convertion(frm_dt);
				Date to_date=cm.date_convertion(to_date_frm);
				
				ps = con.prepareStatement("select (to_date(?,'DD-MM-YYYY') - to_date(?,'DD-MM-YYYY')) as new_noof_day from dual");
				ps.setDate(1,(java.sql.Date) to_date);
				ps.setDate(2,(java.sql.Date) frm_date);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<to_date>"
							+ rs.getInt("new_noof_day")
							+ "</to_date>";
					
					
				}

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
				e.getMessage();
			}
			xml = xml + "</response>";

		}

	
		

		
		out.println(xml);
		out.close();

	}

}
