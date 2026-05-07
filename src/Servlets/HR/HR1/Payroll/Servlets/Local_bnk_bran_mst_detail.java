package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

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
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Local_bnk_bran_mst_detail extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null, rsss = null;
	PreparedStatement ps = null, pss = null, psss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;
	String xml1 = "", xml2 = "", xmllo = "", xml3 = "";

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		int acc;
		acc = Integer.parseInt(request.getParameter("acc"));

		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("get")) {
			int bnk;
			bnk = Integer.parseInt(request.getParameter("bnk"));
			int dist;
			dist = Integer.parseInt(request.getParameter("dist"));

			xml = "";
			xml = "<response><command>get</command>";
			System.out.println("under get");
			try {
				datas(con, acc, bnk, dist);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
			System.out.println(xml);
		} 
		else if (command.equalsIgnoreCase("getifsc")) {
			int bnk;
			bnk = Integer.parseInt(request.getParameter("bnk_ids"));
			
			xml1 = "";
			xml1 = "<response><command1>getifsc</command1>";
			try{
			psss = con.prepareStatement("select micr_code,ifsc_code from hrm_pay_global_bank_mst where bank_id=?");
			psss.setInt(1,bnk);
	rsss = psss.executeQuery();

	xml1 = xml1 + "<flag1>success</flag1>";

	while (rsss.next()) {

		xml1 = xml1 + "<micr_code>" + rsss.getString("micr_code")
				+ "</micr_code>";
		xml1 = xml1 + "<ifsc_code>" + rsss.getString("ifsc_code")
				+ "</ifsc_code>";

	}
			}
			catch(SQLException c)
			{
				c.getMessage();
				xml1 = xml1 + "<flag1>failure</flag1>";
			}

		
			xml1 = xml1 + "</response>";
			out.println(xml1);
			System.out.println(xml1);
		}
		else if (command.equalsIgnoreCase("get1")) {
			int bnk;
			bnk = Integer.parseInt(request.getParameter("bnk"));
			int dist;
			dist = Integer.parseInt(request.getParameter("dist"));
			xml1 = "";
			xml1 = "<response><command1>get1</command1>";
			System.out.println("under get1");
			datas1(con, acc, bnk, dist);
			xml1 = xml1 + "</response>";
			out.println(xml1);
			System.out.println(xml1);
		} else if (command.equalsIgnoreCase("loadbank")) {
			xmllo = "";
			xmllo = "<response><commandlo>loadbank</commandlo>";
			System.out.println("under load bank");
			datas3(con, acc);
			xmllo = xmllo + "</response>";
			out.println(xmllo);
			System.out.println("this is xmllo" + xmllo);
		} else if (command.equalsIgnoreCase("submitt")) {
			xml2 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			String dojj = "";
			dojj = request.getParameter("doj");
			java.sql.Date f1 = null;
			String dateString1 = dojj;
			java.util.Date d1 = null;
			

			if(dojj=="")
			{
				
				f1=null;
				
			}
			else
			{
				System.out.println("before converting date");
				
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				
				try {
					d1 = dateFormat1.parse(dojj.trim());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
			}
			
			

			String subs = "";
			if (some == "0") {
				subs = "nullpass";
			} else {
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);

			}
			int bnk;
			bnk = Integer.parseInt(request.getParameter("bnk"));

			// System.out.println(name.substring(0,5)); .length();

			xml2 = "<response><command2>submit</command2>";
			System.out.println("under submit");
			datas2(con, acc, subs, updatedby, bnk, f1);
			xml2 = xml2 + "</response>";
			out.println(xml2);
			System.out.println(xml2);
		} else if (command.equalsIgnoreCase("validate")) {
			xml3 = "";
			String some = "";
			some = request.getParameter("sele_bnk");
			String dojj = "";
			dojj = request.getParameter("doj");
			java.sql.Date f1 = null;
			String dateString1 = dojj;
			java.util.Date d1 = null;
			

			if(dojj=="")
			{
				
				f1=null;
				
			}
			else
			{
				System.out.println("before converting date");
				
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				
				try {
					d1 = dateFormat1.parse(dojj.trim());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
			}
			

			String subs = "";
			if (some == "0") {
				subs = "nullpass";
			} else {
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);

			}
			int bnk;
			bnk = Integer.parseInt(request.getParameter("bnk"));
			// System.out.println(name.substring(0,5)); .length();

			xml3 = "<response><command3>validate</command3>";
			System.out.println("under submit");
			datas33(con, acc, subs, updatedby, bnk, f1);
			xml3 = xml3 + "</response>";
			out.println(xml3);
			System.out.println(xml3);
		}
		System.out.println("final out close");
		out.close();

	}

	public void connect() {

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
			con = DriverManager.getConnection(ConnectionString, strdbusername
					.trim(), strdbpassword.trim());
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}

	}

	public void datas(Connection con, int acc, int bnk, int dist)
			throws SQLException {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con
					.prepareStatement("SELECT gbbm.bank_branch_id,gbbm.bank_branch_name||' '||coalesce(GBBM.ADDRESS1,'')||' '||coalesce(GBBM.ADDRESS2,'')||' '||coalesce(GBBM.ADDRESS3,'')||' '||coalesce(GBBM.CITY,'') as address FROM hrm_pay_global_bank_branch_mst gbbm WHERE gbbm.district_code='"
							+ dist
							+ "' AND gbbm.bank_id='"
							+ bnk
							+ "' AND gbbm.bank_branch_id NOT IN (SELECT bbm.bank_branch_id FROM hrm_pay_local_bank_branch_mst bbm WHERE bbm.bank_id='"
							+ bnk
							+ "' AND bbm.accounting_unit_id='"
							+ acc
							+ "')");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<bank_name>" + rs.getString("address")
						+ "</bank_name>";
				xml = xml + "<bank_id>" + rs.getInt("bank_branch_id")
						+ "</bank_id>";

			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		rs.close();
		// xml = xml + "</response>";

	}

	public void datas3(Connection con, int acc) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code

			System.out.println("under data3 method");
			psss = con
					.prepareStatement("select lm.bank_id,gb.bank_name from hrm_pay_local_bank_mst lm,hrm_pay_global_bank_mst gb where lm.process_flow_id='FR' and lm.bank_id = gb.bank_id and lm.accounting_unit_id='"
							+ acc + "' order by gb.bank_name");
			rsss = psss.executeQuery();

			xmllo = xmllo + "<flag1>success</flag1>";

			while (rsss.next()) {

				xmllo = xmllo + "<bank_namelo>" + rsss.getString("bank_name")
						+ "</bank_namelo>";
				xmllo = xmllo + "<bank_idlo>" + rsss.getInt("bank_id")
						+ "</bank_idlo>";

			}

		}

		catch (SQLException e) {
			xml1 = xml1 + "<flaglo>failure</flaglo>";
			e.printStackTrace();
		}
		try {
			rsss.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

	public void datas1(Connection con, int acc, int bnk, int dist) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			pss = con
					.prepareStatement("select bbm.bank_branch_id,gbbm.bank_branch_name||' '||coalesce(GBBM.ADDRESS1,'') ||' '||coalesce(GBBM.ADDRESS2,'')||' '||coalesce(GBBM.ADDRESS3,'')||' '||coalesce(GBBM.CITY,'') as address,bbm.process_flow_id from hrm_pay_local_bank_branch_mst bbm,hrm_pay_global_bank_branch_mst gbbm where  bbm.bank_id='"
							+ bnk
							+ "' and bbm.accounting_unit_id='"
							+ acc
							+ "' and gbbm.bank_branch_id = bbm.bank_branch_id and gbbm.district_code='"
							+ dist + "'");
			rss = pss.executeQuery();

			xml1 = xml1 + "<flag1>success</flag1>";

			while (rss.next()) {

				xml1 = xml1 + "<bank_name1>"
						+ rss.getString("address") + "</bank_name1>";
				xml1 = xml1 + "<bank_id1>" + rss.getInt("bank_branch_id")
						+ "</bank_id1>";
				xml1 = xml1 + "<process_flow_id1>"
						+ rss.getString("process_flow_id")
						+ "</process_flow_id1>";

			}

		}

		catch (SQLException e) {
			xml1 = xml1 + "<flag1>failure</flag1>";
			e.printStackTrace();
		}
		try {
			rss.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

	public void datas2(Connection con, int acc, String some, String updatedby,
			int bnk, Date f1) {

		try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			
			/*
			 * 
			 * 	try {
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			
			
			psss = con
			.prepareStatement("delete from hrm_pay_local_bank_mst where accounting_unit_id='"+acc+"' and process_flow_id<>'FR'");
	try
	{
	psss.executeUpdate();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	psss.close();
	con.commit();

	
	if(some=="nullpass")
	{
		System.out.println("no selection");
		xml2 = xml2 + "<flag2>success</flag2>";
	}
	else
	{
	//System.out.println("my input "+some);
	String[] elements = some.split(",");
	//System.out.println(elements.length);
	
	 
                 
                  for(int j=0;j<elements.length;j++)
                 {
                	  int nnn=0;
                	   nnn=Integer.parseInt(elements[j]);
                	  // System.out.println(nnn);
                	   int val = 0;
                	   
                	   pss = con
						.prepareStatement("select count(accounting_unit_id)from hrm_pay_local_bank_mst where bank_id='"+nnn+"' and accounting_unit_id='"+acc+"'");
				rss = pss.executeQuery();
				String value = "";
				while (rss.next()) {

					val = rss.getInt(1);
					System.out.println("value" + val);

				}

				if (val == 1) {
					System.out.println("already inserted");

				} else {
                   	psss = con.prepareStatement("insert into hrm_pay_local_bank_mst values (?,?,?,clock_timestamp(),'CR')");
                   	psss.setInt(1,acc);
                   	psss.setInt(2,nnn);
                   	psss.setString(3,updatedby);
                   	
							try
							{
								psss.executeUpdate();
							}
							catch(SQLException e)
							{
								xml2 = xml2 + "<flag2>failure</flag2>";
								e.printStackTrace();
							}
                  }
                 }
	
              
	psss.close();
	con.commit();
	

			xml2 = xml2 + "<flag2>success</flag2>";

	}

		}

		catch (Exception e) {
			xml2 = xml2 + "<flag2>failure</flag2>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";
			 */

			psss = con
					.prepareStatement("delete from HRM_PAY_LOCAL_BANK_BRANCH_MST where accounting_unit_id='"
							+ acc
							+ "' and bank_id='"
							+ bnk
							+ "' and process_flow_id<>'FR'");
			try {
				psss.executeUpdate();
			} catch (Exception e) {
				e.printStackTrace();
			}
			psss.close();
			//con.commit();
			System.out.println("successfully deleted");
			// System.out.println("my input "+some);

			if (some == "nullpass") {
				System.out.println("no selection");
				xml2 = xml2 + "<flag2>success</flag2>";
			} else {

				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					int nnn = 0;
					nnn = Integer.parseInt(elements[j]);
					// System.out.println(nnn);
					int val = 0;

					pss = con
							.prepareStatement("select count(accounting_unit_id)from HRM_PAY_LOCAL_BANK_BRANCH_MST where BANK_BRANCH_ID='"
									+ nnn
									+ "' and accounting_unit_id='"
									+ acc
									+ "' and bank_id='" + bnk + "'");
					rss = pss.executeQuery();
					String value = "";
					while (rss.next()) {

						val = rss.getInt(1);
						System.out.println("value" + val);

					}

					if (val == 1) {
						System.out.println("already inserted");

					} else {
						psss = con
								.prepareStatement("insert into HRM_PAY_LOCAL_BANK_BRANCH_MST values (?,?,?,?,clock_timestamp(),'CR',?)");
						psss.setInt(1, acc);
						psss.setInt(2, bnk);
						psss.setInt(3, nnn);
						psss.setString(4, updatedby);
						psss.setDate(5, f1);

						try {
							psss.executeUpdate();
						} catch (SQLException e) {
							xml2 = xml2 + "<flag2>failure</flag2>";
							e.printStackTrace();
						}
					}
				}

				psss.close();
				//con.commit();

				xml2 = xml2 + "<flag2>success</flag2>";

			}

		}

		catch (Exception e) {
			xml2 = xml2 + "<flag2>failure</flag2>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

	public void datas33(Connection con, int acc, String some, String updatedby,
			int bnk, Date f1) {

		try {
			
			if (some == "nullpass") {

				System.out.println("no selection so record deleted");
				xml3 = xml3 + "<flag3>success</flag3>";
			} else {
				// System.out.println("my input "+some);
				String[] elements = some.split(",");
				// System.out.println(elements.length);

				for (int j = 0; j < elements.length; j++) {
					int nnn = 0;
					nnn = Integer.parseInt(elements[j]);
					// System.out.println(nnn);

					psss = con
							.prepareStatement("update HRM_PAY_LOCAL_BANK_BRANCH_MST set PROCESS_FLOW_ID='FR',updated_by_user_id='"
									+ updatedby
									+ "',updated_date=clock_timestamp() where accounting_unit_id=? and bank_id=? and BANK_BRANCH_ID=? ");
					psss.setInt(1, acc);
					psss.setInt(2, bnk);
					psss.setInt(3, nnn);

					try {
						psss.executeUpdate();
					} catch (SQLException e) {
						xml3 = xml3 + "<flag3>failure</flag3>";
						e.printStackTrace();
					}
				}

				psss.close();
				//con.commit();

				xml3 = xml3 + "<flag3>success</flag3>";

			}
		}

		catch (Exception e) {
			xml3 = xml3 + "<flag3>failure</flag3>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}