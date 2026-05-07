package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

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

public class hrm_pay_arrear_repor_7th extends HttpServlet {
	/**
	 *  
	 */
	private static final long serialVersionUID = 1L;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException

	{
		
		

		Connection con = null;


		ResultSet results3 = null;
		ResultSet rs = null,rs1=null,rs2=null;
		PreparedStatement ps = null,ps1=null,ps2=null;
		Statement stt = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";

		String board_pro_date1 = "";
		String date_from1 = "";
		String date_to1 = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);

		int count = 0;
		int auto_no = 0;
		// int da_slno=0;
		//int da_rate = 0;
		//String board_pro = "", board_date = "", board_pro_date = "", date_from = "", date_to = "";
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

		try {
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			
		}
			try
			{
				
				if(strCommand.equalsIgnoreCase("procidnew"))
				{
					
					System.out.println("without using details if");
					xml="";
					xml+="<response><command>PAY_PROCESS_ID</command>";
					try
					{
					int unit_code=Integer.parseInt(request.getParameter("unit_code"));
					int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
					int syear=Integer.parseInt(request.getParameter("syear"));
					int smonth=Integer.parseInt(request.getParameter("smonth"));
					String pay_group_id=request.getParameter("pay_group_id");
					System.out.println(unit_code+acc_off_id+acc_off_id);				
					System.out.println("unit_code"+unit_code+"acc_off_id"+acc_off_id+"syear"+syear);
					String sql2="SELECT PAY_PROCESS_ID, " 
						+"PAY_PROCESS_DESC,PAY_PROCESS_STATUS_DATE FROM HRM_PAY_REG_BILL_PROCESS_MST " 
						+" WHERE ACCOUNTING_UNIT_ID    ='"+unit_code+"' " 
						+"AND ACCOUNTING_FOR_OFFICE_ID='"+acc_off_id+"' " 
						+"AND PAY_PROCESS_YEAR        ='"+syear+"' " 
						+"AND PAY_PROCESS_MONTH       ='"+smonth+"'"
					
						+"AND PAY_BILL_GROUP_ID       ='"+pay_group_id+"'"
						+"AND BILL_TYPE_ID            ='SUP' " 
						+"AND SUPPLEMENT_TYPE_ID      =8";
						
					Statement st = con.createStatement();  
					System.out.println("query"+sql2);
					rs =null;
					 rs = st.executeQuery(sql2);
					int exist=0;
					while(rs.next()) {
						exist=1;
						   xml+="<pay><PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>" +
						   		"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></pay>";
					}
					if(exist==1)
					 xml+="<status>success</status>";
					else
						xml+="<status>notexist</status>";
					rs.close();
					st.close();
					}
					catch(Exception e)
					{
						System.out.println("exception"+e);
						xml+="<status>failure</status>";
					}
					xml+="</response>";
				}
				
			}
			catch(Exception e)
			{
				System.out.println("ERROR IN PROCESSING :"+e);
			}
		
			
			System.out.println(xml);
			pw.println(xml);
	
		
	}
}