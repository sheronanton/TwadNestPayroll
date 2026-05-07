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

public class hrm_pay_da_arrear_month_updation extends HttpServlet {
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
				if(strCommand.equalsIgnoreCase("getdetails1"))
				{
					String office_id=request.getParameter("office_id");
					int off_id=0;
					if(office_id.equalsIgnoreCase(""))
						off_id=0;
					else
						off_id=Integer.parseInt(office_id);
					
					xml="";
					xml=xml+"<response><command>getdetails1</command>";
					sql="";
					sql="SELECT mst.DA_RATE_SLNO AS DA_RATE_SLNO, " +
					"  BP_NO, " +
					"  TO_CHAR(BP_DATE,'dd/mm/yyyy') AS BP_DATE, " +
					"  DA_RATE, " +
					"  TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS DATE_EFFECTIVE_FROM, " +
					"  TO_CHAR(DATE_EFFECTIVE_TO,'dd/mm/yyyy')   AS DATE_EFFECTIVE_TO, " +
					"  coalesce(NO_OF_MONTHS,0)                       AS NO_OF_MONTHS, " +
					"  coalesce(PROCESS_FLOW_ID,'NO')                 AS PROCESS_FLOW_ID , DA_DRAWN_PERCENT " +
					"FROM " +
					"  (SELECT DA_RATE_SLNO, " +
					"    BP_NO, " +
					"    BP_DATE, " +
					"    DA_RATE, " +
					"    DATE_EFFECTIVE_FROM, " +
					"    DATE_EFFECTIVE_TO " + 
					"  FROM HRM_PAY_DA_RATE_MST_7TH " +
					"  WHERE DA_RATE_SLNO= " +
					"    (SELECT MAX(DA_RATE_SLNO) AS DA_RATE_SLNO " +
					"    FROM HRM_PAY_DA_RATE_MST_7TH " +
					"    WHERE PROCESS_FLOW_ID='FR' " +
					"    ) " +
					"  )mst " +
					"LEFT OUTER JOIN " +
					"  (SELECT DA_RATE_SLNO, " +
					"    NO_OF_MONTHS, DA_DRAWN_PERCENT, " +
					"    PROCESS_FLOW_ID " +
					"  FROM HRM_PAY_DA_ARREAR_MST where PROCESS_FLOW_ID='FR' AND ACCOUNTING_FOR_OFFICE_ID="+off_id+"" +
					"  )da " +
					"ON da.DA_RATE_SLNO=mst.DA_RATE_SLNO" ;
					System.out.println(sql);
					int cnt=0;
					ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next())
					{
						xml=xml+"<DA_RATE_SLNO>"+rs.getInt("DA_RATE_SLNO")+"</DA_RATE_SLNO>";
						xml=xml+"<BP_NO>"+rs.getString("BP_NO")+"</BP_NO>";
						xml=xml+"<BP_DATE>"+rs.getString("BP_DATE")+"</BP_DATE>";
						xml=xml+"<DA_RATE>"+rs.getInt("DA_RATE")+"</DA_RATE>";
						xml=xml+"<DATE_EFFECTIVE_FROM>"+rs.getString("DATE_EFFECTIVE_FROM")+"</DATE_EFFECTIVE_FROM>";
						xml=xml+"<DATE_EFFECTIVE_TO>"+rs.getString("DATE_EFFECTIVE_TO")+"</DATE_EFFECTIVE_TO>";
						xml=xml+"<NO_OF_MONTHS>"+rs.getInt("NO_OF_MONTHS")+"</NO_OF_MONTHS>";
						xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
						xml=xml+"<DA_DRAWN_PERCENT>"+rs.getInt("DA_DRAWN_PERCENT")+"</DA_DRAWN_PERCENT>";
						cnt++;
						
						String sq="select PAY_PROCESS_YEAR,PAY_PROCESS_MONTH FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE PAY_PROCESS_ID=(SELECT MAX(PAY_PROCESS_ID) FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE ACCOUNTING_FOR_OFFICE_ID="+off_id+" AND PAY_PROCESS_STATUS_ID='7' AND BILL_TYPE_ID='REG')";
						
						PreparedStatement psm=con.prepareStatement(sq);
						ResultSet rss=psm.executeQuery();
						if(rss.next())
						{
							xml=xml+"<PAY_PROCESS_YEAR>"+rss.getInt("PAY_PROCESS_YEAR")+"</PAY_PROCESS_YEAR>";
							xml=xml+"<PAY_PROCESS_MONTH>"+rss.getInt("PAY_PROCESS_MONTH")+"</PAY_PROCESS_MONTH>";
						}
						
					}
					else
						cnt=0;
					
					
					if(cnt>0)
						xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>fail</flag>";
					
					xml=xml+"</response>";
				}
				else if(strCommand.equalsIgnoreCase("getdetails"))
		{
					String office_id=request.getParameter("office_id");
					int off_id=0;
					if(office_id.equalsIgnoreCase(""))
						off_id=0;
					else
						off_id=Integer.parseInt(office_id);
			
			xml="";
			xml=xml+"<response><command>getdetails</command>";
			sql="";
			sql="SELECT mst.DA_RATE_SLNO AS DA_RATE_SLNO, " +
			"  BP_NO, " +
			"  TO_CHAR(BP_DATE,'dd/mm/yyyy') AS BP_DATE, " +
			"  DA_RATE, " +
			"  TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS DATE_EFFECTIVE_FROM, " +
			"  TO_CHAR(DATE_EFFECTIVE_TO,'dd/mm/yyyy')   AS DATE_EFFECTIVE_TO, " +
			"  coalesce(NO_OF_MONTHS,0)                       AS NO_OF_MONTHS, " +
			"  coalesce(PROCESS_FLOW_ID,'NO')                 AS PROCESS_FLOW_ID " +
			"FROM " +
			"  (SELECT DA_RATE_SLNO, " +
			"    BP_NO, " +
			"    BP_DATE, " +
			"    DA_RATE, " +
			"    DATE_EFFECTIVE_FROM, " +
			"    DATE_EFFECTIVE_TO " +
			//"  FROM HRM_PAY_DA_RATE_MST " +
			"  FROM HRM_PAY_DA_RATE_MST_7TH " + 
			"  WHERE DA_RATE_SLNO= " +
			"    (SELECT MAX(DA_RATE_SLNO) AS DA_RATE_SLNO " +
			//"    FROM HRM_PAY_DA_RATE_MST " +
			"    FROM HRM_PAY_DA_RATE_MST_7TH " +
			"    WHERE PROCESS_FLOW_ID='FR' " +
			"    ) " +
			"  )mst " +
			"LEFT OUTER JOIN " +
			"  (SELECT DA_RATE_SLNO, " +
			"    NO_OF_MONTHS, " +
			"    PROCESS_FLOW_ID " +
			"  FROM HRM_PAY_DA_ARREAR_MST where ACCOUNTING_FOR_OFFICE_ID="+off_id+"" +
			"  )da " +
			"ON da.DA_RATE_SLNO=mst.DA_RATE_SLNO" ;
			int cnt=0;
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			if(rs.next())
			{
				xml=xml+"<DA_RATE_SLNO>"+rs.getInt("DA_RATE_SLNO")+"</DA_RATE_SLNO>";
				xml=xml+"<BP_NO>"+rs.getString("BP_NO")+"</BP_NO>";
				xml=xml+"<BP_DATE>"+rs.getString("BP_DATE")+"</BP_DATE>";
				xml=xml+"<DA_RATE>"+rs.getInt("DA_RATE")+"</DA_RATE>";
				xml=xml+"<DATE_EFFECTIVE_FROM>"+rs.getString("DATE_EFFECTIVE_FROM")+"</DATE_EFFECTIVE_FROM>";
				xml=xml+"<DATE_EFFECTIVE_TO>"+rs.getString("DATE_EFFECTIVE_TO")+"</DATE_EFFECTIVE_TO>";
				xml=xml+"<NO_OF_MONTHS>"+rs.getInt("NO_OF_MONTHS")+"</NO_OF_MONTHS>";
				xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				cnt++;
				String sq="select PAY_PROCESS_YEAR,PAY_PROCESS_MONTH FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE PAY_PROCESS_ID=(SELECT MAX(PAY_PROCESS_ID) FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE ACCOUNTING_FOR_OFFICE_ID="+off_id+" AND PAY_PROCESS_STATUS_ID::numeric =7 AND BILL_TYPE_ID='REG')";
				System.out.println(sq);
				PreparedStatement psm=con.prepareStatement(sq);
				ResultSet rss=psm.executeQuery();
				if(rss.next())
				{
					xml=xml+"<PAY_PROCESS_YEAR>"+rss.getInt("PAY_PROCESS_YEAR")+"</PAY_PROCESS_YEAR>";
					xml=xml+"<PAY_PROCESS_MONTH>"+rss.getInt("PAY_PROCESS_MONTH")+"</PAY_PROCESS_MONTH>";
				}
			}
			else
				cnt=0;
			
			
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>fail</flag>";
			
			xml=xml+"</response>";
		}
				else if(strCommand.equalsIgnoreCase("procid"))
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
						+"AND SUPPLEMENT_TYPE_ID::numeric      =3 and PAY_PROCESS_STATUS_ID::numeric <> 7";
						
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
				else if(strCommand.equalsIgnoreCase("procidencash"))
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
						+"AND SUPPLEMENT_TYPE_ID      =5";
						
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
				else if(strCommand.equalsIgnoreCase("procidnew"))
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
						+"AND SUPPLEMENT_TYPE_ID      =4";
						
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
				else if(strCommand.equalsIgnoreCase("calc"))
				{
					
					System.out.println("without using details if");
					xml="";
					xml+="<response><command>calc</command>";
					try
					{
					int unit_code=Integer.parseInt(request.getParameter("unit_code"));
					int acc_off_id=Integer.parseInt(request.getParameter("acc_off_id"));
					int syear=Integer.parseInt(request.getParameter("syear"));
					int smonth=Integer.parseInt(request.getParameter("smonth"));
					String pay_group_id=request.getParameter("pay_group_id");
					
					int da_slno=Integer.parseInt(request.getParameter("da_slno"));
					int pro_id=Integer.parseInt(request.getParameter("pro_id"));
					System.out.println(unit_code+acc_off_id+acc_off_id);				
					System.out.println("unit_code - "+unit_code+"acc_off_id - "+acc_off_id+"syear - "+syear+"smonth - "+smonth);
					System.out.println("da rate" +da_slno);
					System.out.println("pro_id" +pro_id);
					System.out.println("pay_group_id" +pay_group_id);
					
				int i =0;
					
					CallableStatement call1=con.prepareCall("call  hrm_pay_calc_da_arrear(?,?,?,?,?,?,?)");
			         
			          
			          call1.setInt(1, unit_code);
			          call1.setInt(2,acc_off_id);
			          call1.setString(3,pay_group_id);
			          call1.setInt(4,syear);
			          call1.setInt(5,smonth);	
			          call1.setInt(6,pro_id);
			          call1.setInt(7, da_slno);			         
			          call1.execute();
//			          i=call1.executeUpdate();
				
							 xml+="<status>success</status>";
						
					}
					catch(Exception e)
					{
						System.out.println("exception"+e);
						xml+="<status>failure</status>";
					}
					xml+="</response>";
				}
		else if(strCommand.equalsIgnoreCase("add"))
		{
			xml="";
			xml=xml+"<response><command>add</command>";
			int i=0;
			
			int daslno=Integer.parseInt(request.getParameter("da_slno"));			
			int da_rate=Integer.parseInt(request.getParameter("da_rate"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			
			int monthfrom=Integer.parseInt(request.getParameter("monthfrom"));
			int year=Integer.parseInt(request.getParameter("year"));
			int monthto=Integer.parseInt(request.getParameter("monthto"));
			int nomonth=Integer.parseInt(request.getParameter("nomonth"));
			
		
			int daoldrate=0;
			
			if(year==2018 && monthfrom>6){
				System.out.println("hiiiiiiiiiii");
//				ps1=con.prepareStatement("select DA_RATE_SLNO,DA_RATE,rownum from HRM_PAY_DA_RATE_MST_7TH where rownum=1 and DA_RATE_SLNO <>(select max(DA_RATE_SLNO) from HRM_PAY_DA_RATE_MST_7TH)order by DA_RATE_SLNO desc");
				ps1=con.prepareStatement("SELECT DA_RATE_SLNO,DA_RATE FROM HRM_PAY_DA_RATE_MST_7th where DA_RATE_SLNO in(SELECT MAX(DA_RATE_SLNO-1) FROM HRM_PAY_DA_RATE_MST_7th)");
				rs1=ps1.executeQuery();
				if(rs1.next())
				{
					daoldrate=rs1.getInt("DA_RATE");
				}
				sql="";
				sql="INSERT " +
				"INTO HRM_PAY_DA_ARREAR_MST " +
				"  ( " +
				"    DA_RATE_SLNO, " +
				"    DA_DUE_PERCENT, " +
				"    DA_DRAWN_PERCENT, " +
				"    DA_ARREAR_FROM_MONTH, " +
				"    DA_ARREAR_FROM_YEAR, " +
				"    DA_ARREAR_TO_MONTH, " +
				"    DA_ARREAR_TO_YEAR, " +
				"    NO_OF_MONTHS, " +
				"    REMARKS, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID, " +
				"    ACCOUNTING_UNIT_ID, " +
				"    ACCOUNTING_FOR_OFFICE_ID " +
				"  ) " +
				"  VALUES " +
				"  ( " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    clock_timestamp(), " +
				"    ?, " +
				"    ?, " +
				"    ? " +
				"  )";
				ps=null;
				ps=con.prepareStatement(sql);
				ps.setInt(1, daslno);
				ps.setInt(2, da_rate);
				ps.setInt(3, daoldrate);
				ps.setInt(4, monthfrom);
				ps.setInt(5, year);
				ps.setInt(6, monthto);
				ps.setInt(7, year);
				ps.setInt(8, nomonth);
				ps.setString(9, "");
				ps.setString(10, updatedby);
				ps.setString(11, "CR");
				ps.setInt(12, unit_id);
				ps.setInt(13, office_id);
				i=ps.executeUpdate();
				if(i>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>fail</flag>";
				
				
				xml=xml+"</response>";	
			}
			else{
//			ps1=con.prepareStatement("select DA_RATE_SLNO,DA_RATE,rownum from HRM_PAY_DA_RATE_MST_7TH where rownum=1 and DA_RATE_SLNO <>(select max(DA_RATE_SLNO) from HRM_PAY_DA_RATE_MST_7TH)order by DA_RATE_SLNO desc");
				ps1=con.prepareStatement("SELECT DA_RATE_SLNO,DA_RATE FROM HRM_PAY_DA_RATE_MST_7th where DA_RATE_SLNO in(SELECT MAX(DA_RATE_SLNO-1) FROM HRM_PAY_DA_RATE_MST_7th)");
			rs1=ps1.executeQuery();
			if(rs1.next())
			{
				daoldrate=rs1.getInt("DA_RATE");
			}
			sql="";
			sql="INSERT " +
			"INTO HRM_PAY_DA_ARREAR_MST " +
			"  ( " +
			"    DA_RATE_SLNO, " +
			"    DA_DUE_PERCENT, " +
			"    DA_DRAWN_PERCENT, " +
			"    DA_ARREAR_FROM_MONTH, " +
			"    DA_ARREAR_FROM_YEAR, " +
			"    DA_ARREAR_TO_MONTH, " +
			"    DA_ARREAR_TO_YEAR, " +
			"    NO_OF_MONTHS, " +
			"    REMARKS, " +
			"    UPDATED_BY_USER_ID, " +
			"    UPDATED_DATE, " +
			"    PROCESS_FLOW_ID, " +
			"    ACCOUNTING_UNIT_ID, " +
			"    ACCOUNTING_FOR_OFFICE_ID " +
			"  ) " +
			"  VALUES " +
			"  ( " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    ?, " +
			"    clock_timestamp(), " +
			"    ?, " +
			"    ?, " +
			"    ? " +
			"  )";
			ps=null;
			ps=con.prepareStatement(sql);
			ps.setInt(1, daslno);
			ps.setInt(2, da_rate);
			ps.setInt(3, daoldrate);
			ps.setInt(4, monthfrom);
			ps.setInt(5, year);
			ps.setInt(6, monthto);
			ps.setInt(7, year);
			ps.setInt(8, nomonth);
			ps.setString(9, "");
			ps.setString(10, updatedby);
			ps.setString(11, "CR");
			ps.setInt(12, unit_id);
			ps.setInt(13, office_id);
			i=ps.executeUpdate();
			if(i>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>fail</flag>";
			
			
			xml=xml+"</response>";
		}
		}
		else if(strCommand.equalsIgnoreCase("validate"))
		{
			xml="";
			xml=xml+"<response><command>validate</command>";
			int i=0;
			
			int daslno=Integer.parseInt(request.getParameter("da_slno"));			
			int da_rate=Integer.parseInt(request.getParameter("da_rate"));
			int unit_id=Integer.parseInt(request.getParameter("unit_id"));
			int office_id=Integer.parseInt(request.getParameter("office_id"));
			
			int monthfrom=Integer.parseInt(request.getParameter("monthfrom"));
			int year=Integer.parseInt(request.getParameter("year"));
			int monthto=Integer.parseInt(request.getParameter("monthto"));
			int nomonth=Integer.parseInt(request.getParameter("nomonth"));
			
		
			int daoldrate=0;
			
			if(year==2018 && monthfrom>6){
				
//				ps1=con.prepareStatement("select DA_RATE_SLNO,DA_RATE,rownum from HRM_PAY_DA_RATE_MST_7TH where rownum=1 and DA_RATE_SLNO <>(select max(DA_RATE_SLNO) from HRM_PAY_DA_RATE_MST_7TH)order by DA_RATE_SLNO desc");
				
				ps1=con.prepareStatement("SELECT DA_RATE_SLNO,DA_RATE FROM HRM_PAY_DA_RATE_MST_7th where DA_RATE_SLNO in(SELECT MAX(DA_RATE_SLNO-1) FROM HRM_PAY_DA_RATE_MST_7th)");
				rs1=ps1.executeQuery();
				if(rs1.next())
				{
					daoldrate=rs1.getInt("DA_RATE");
				}
				sql="";
				sql="UPDATE HRM_PAY_DA_ARREAR_MST " +
				"SET DA_DUE_PERCENT     = ?, " +
				"  DA_DRAWN_PERCENT     = ?, " +
				"  DA_ARREAR_FROM_MONTH = ?, " +
				"  DA_ARREAR_FROM_YEAR  = ?, " +
				"  DA_ARREAR_TO_MONTH   = ?, " +
				"  DA_ARREAR_TO_YEAR    = ?, " +
				"  NO_OF_MONTHS         = ?, " +
				"  UPDATED_BY_USER_ID   = ?, " +
				"  UPDATED_DATE         = clock_timestamp(), " +
				"  PROCESS_FLOW_ID      = ? " +
				"WHERE DA_RATE_SLNO     = ? AND " +
				"  ACCOUNTING_UNIT_ID         = ? AND " +
				"  ACCOUNTING_FOR_OFFICE_ID         = ? " ;
				ps=null;
				ps=con.prepareStatement(sql);			
				ps.setInt(1, da_rate);
				ps.setInt(2, daoldrate);
				ps.setInt(3, monthfrom);
				ps.setInt(4, year);
				ps.setInt(5, monthto);
				ps.setInt(6, year);
				ps.setInt(7, nomonth);			
				ps.setString(8, updatedby);
				ps.setString(9, "FR");
				ps.setInt(10, daslno);
				ps.setInt(11, unit_id);
				ps.setInt(12, office_id);
				i=ps.executeUpdate();
				if(i>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>fail</flag>";
				
				
				xml=xml+"</response>";
				
			}else{
			
//			ps1=con.prepareStatement("select DA_RATE_SLNO,DA_RATE,rownum from HRM_PAY_DA_RATE_MST_7TH where rownum=1 and DA_RATE_SLNO <>(select max(DA_RATE_SLNO) from HRM_PAY_DA_RATE_MST_7TH)order by DA_RATE_SLNO desc");
				ps1=con.prepareStatement("SELECT DA_RATE_SLNO,DA_RATE FROM HRM_PAY_DA_RATE_MST_7th where DA_RATE_SLNO in(SELECT MAX(DA_RATE_SLNO-1) FROM HRM_PAY_DA_RATE_MST_7th)");
			rs1=ps1.executeQuery();
			if(rs1.next())
			{
				daoldrate=rs1.getInt("DA_RATE");
			}
			sql="";
			sql="UPDATE HRM_PAY_DA_ARREAR_MST " +
			"SET DA_DUE_PERCENT     = ?, " +
			"  DA_DRAWN_PERCENT     = ?, " +
			"  DA_ARREAR_FROM_MONTH = ?, " +
			"  DA_ARREAR_FROM_YEAR  = ?, " +
			"  DA_ARREAR_TO_MONTH   = ?, " +
			"  DA_ARREAR_TO_YEAR    = ?, " +
			"  NO_OF_MONTHS         = ?, " +
			"  UPDATED_BY_USER_ID   = ?, " +
			"  UPDATED_DATE         = clock_timestamp(), " +
			"  PROCESS_FLOW_ID      = ? " +
			"WHERE DA_RATE_SLNO     = ? AND " +
			"  ACCOUNTING_UNIT_ID         = ? AND " +
			"  ACCOUNTING_FOR_OFFICE_ID         = ? " ;
			ps=null;
			ps=con.prepareStatement(sql);			
			ps.setInt(1, da_rate);
			ps.setInt(2, daoldrate);
			ps.setInt(3, monthfrom);
			ps.setInt(4, year);
			ps.setInt(5, monthto);
			ps.setInt(6, year);
			ps.setInt(7, nomonth);			
			ps.setString(8, updatedby);
			ps.setString(9, "FR");
			ps.setInt(10, daslno);
			ps.setInt(11, unit_id);
			ps.setInt(12, office_id);
			i=ps.executeUpdate();
			if(i>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>fail</flag>";
			
			
			xml=xml+"</response>";
		}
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