package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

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

import com.opensymphony.xwork2.Result;

import Servlets.Security.classes.UserProfile;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.util.*;

public class hrm_leave_el_accrual_sanc extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet results3 = null;
	ResultSet results333 = null;
	PreparedStatement ps = null, lstatement, Pstatement, empstmt,empstmt1;
	private String ladyr;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			ResourceBundle rs = ResourceBundle.getBundle("Servlets.Security.servlets.Config");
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

			empstmt = connection
			.prepareStatement("select * from (Select aa.Accrual_Sanction_Id as Accrual_Sanction_Id,Office_Id,Year_Of_Accrual,Month_Of_Accrual,Sanc_Proc_No,Sanc_Proc_Date,Sanc_Authority_Name, " +
					"Sanc_Authority_Desig,Employee_Id,No_Of_El_Credited,Remarks,Aa.Process_Flow_Id as Process_Flow_Id From ( " +
					"Select * From Hrm_Leave_El_Accrual_Sanc_Mst where Office_Id=? And Accrual_Sanction_Id=?)Aa Left Outer Join(Select * From Hrm_Leave_El_Accrual_Sanc_Trn)Bb " +
					" On Bb.Accrual_Sanction_Id=Aa.Accrual_Sanction_Id ) Ss Left Outer Join (Select Employee_Id,Employee_Initial||' '||Employee_Name As Employee_Name,Designation From ( " +
					"Select Employee_Id As Empid, Designation_Id ,Office_Id, Employee_Status_Id, TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
					"From Hrm_Emp_Current_Posting )B Left Outer Join (Select Employee_Id,Employee_Name, Employee_Initial, Gpf_No,TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
					"From Hrm_Mst_Employees )A On A.Employee_Id=B.Empid Left Outer Join (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations " +
					")F On F.Desig=B.Designation_Id Order By Employee_Id )cc on cc.Employee_Id=ss.Employee_Id ");
			
			empstmt1 = connection
	.prepareStatement("select * from HRM_LEAVE_EL_ACCRUAL_SANC_TRN where LOAN_APPL_ID=? AND LOAN_APPL_YEAR=?");
			Pstatement = connection
					.prepareStatement("select pay_element_name from (select PAY_ELEMENT_ID,pay_element_name from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='RCP' or ELEMENT_SUB_TYPE='RCI' AND PAY_ELEMENT_TYPE_ID='D')e where  e.PAY_ELEMENT_ID=?");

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
		String ACCOUNTING_UNIT_ID = "";
		String xml = "";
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

		int count = 0,ACCRUAL_SANCTION_ID=0;
		String sa_id="",year="",prono="",prodate="", AuthName="",AuthDesg="",month="",remark = "",offid="";
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);
String[] empids,noEL,remarks,verified_date,reason_for;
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

				year = request.getParameter("year");
				prono = request.getParameter("prono");
				prodate = request.getParameter("prodate");
				AuthName = request.getParameter("AuthName");
				AuthDesg = request.getParameter("AuthDesg");
				month = request.getParameter("month");
				offid=request.getParameter("offid");
				empids=request.getParameterValues("empids");
				noEL=request.getParameterValues("noEL");
				remarks=request.getParameterValues("remarks");
				verified_date=request.getParameterValues("VERIFIED_DATE");
				reason_for=request.getParameterValues("REASON");
				for(int i=0;i<empids.length;i++){
					System.out.println("emp id "+empids[i]);
				}
				for(int i=0;i<noEL.length;i++){
					System.out.println("noEL "+noEL[i]);
				}
				for(int i=0;i<remarks.length;i++){
					System.out.println("remarks "+remarks[i]);
				}
				for(int i=0;i<verified_date.length;i++){
					System.out.println("verified_date "+verified_date[i]);
				}
				for(int i=0;i<reason_for.length;i++){
					System.out.println("reason_for "+reason_for[i]);
				}
				try {
					sql = "select coalesce(max(ACCRUAL_SANCTION_ID),0) as ACCRUAL_SANCTION_ID from HRM_LEAVE_EL_ACCRUAL_SANC_MST";
					PreparedStatement ppst = connection.prepareStatement(sql);
					results333 = ppst.executeQuery();
					if (results333.next()) {
						ACCRUAL_SANCTION_ID = results333.getInt("ACCRUAL_SANCTION_ID")+1;
					}
					ppst.close();
					results333.close();
				} catch (Exception e) {

				}

				sql = "insert into HRM_LEAVE_EL_ACCRUAL_SANC_MST(ACCRUAL_SANCTION_ID,OFFICE_ID,YEAR_OF_ACCRUAL,MONTH_OF_ACCRUAL,SANC_PROC_NO,SANC_PROC_DATE,SANC_AUTHORITY_NAME,SANC_AUTHORITY_DESIG,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)"
						+ "values(?,?,?,?,?,?,?,?,?,clock_timestamp(),?)";

				PreparedStatement st = connection.prepareStatement(sql);
				st = connection.prepareStatement(sql);
				st.setInt(1, ACCRUAL_SANCTION_ID);
				st.setString(2, offid);
				st.setString(3, year);
				st.setString(4, month);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = prodate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(prodate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				st.setDate(6, f1);
				st.setString(5, prono);
				st.setString(7, AuthName);
				st.setString(8, AuthDesg);
				st.setString(9, updatedby);
				st.setString(10, "CR");
				st.executeQuery();
				for(int i=0;i<empids.length;i++){
					
					int el_upto=0,el_over=0,extra_el=0,net_el_upto=0,net_el_over=0;
					
					sql = "SELECT BALANCE_UPTO_LIMIT, " +
					"  BALANCE_OVER_LIMIT " +
					"FROM HRM_LEAVE_BALANCE_TRN " +
					"WHERE EMPLOYEE_ID  ='"+empids[i]+"' " +
					"AND PROCESS_FLOW_ID='FR' " +
					"AND LEAVE_TYPE_ID  ='EL'";
;
					PreparedStatement ppst = connection.prepareStatement(sql);
					ResultSet res = ppst.executeQuery();
					if (res.next()) {
						el_upto = res.getInt("BALANCE_UPTO_LIMIT");
						el_over = res.getInt("BALANCE_OVER_LIMIT");
					}
					ppst.close();
					res.close();
					extra_el=Integer.parseInt(noEL[i]);
					
					if(el_over>0)
					{
						int ns=((el_over+extra_el));
						if(ns<=15)
						{
							net_el_over=ns;
							net_el_upto=el_upto;
						}
						else if(ns>15)
						{
							net_el_over=15;
							net_el_upto=el_upto;
						}
					}else
					{
						int ns=((el_upto+extra_el));
						//alert("ns   "+ns);
						if(ns<=240)
						{
							net_el_over=0;
							net_el_upto=ns;
						}
						else if(ns>240)
						{
							int ss=ns-240;
							net_el_over=ss;
							net_el_upto=240;
						}
					}
					/*
					 * 
					 * 
					 * var up240=0;
						try{
							up240=document.getElementById("UPTO_240"+index).value;
						}catch(e){up240=0;}
						up240=parseInt(up240);
						var over240=0;
						try{
							over240=document.getElementById("OVER_240"+index).value;
						}catch(e){over240=0;}
						over240=parseInt(over240);
						var noels=0;
						try{
							noels=document.getElementById("noEL"+index).value;
						}catch(e){noels=0;}
						noels=parseInt(noels);
						//alert("up240   "+up240+"    over240 "+over240  +"     noels "+noels);
						
						//case 1
						
						if(over240>0)
						{
							var ns=parseInt((over240+noels));
							if(ns<=15)
							{
								document.getElementById("NET_OVER_240"+index).value=ns;
								document.getElementById("NET_UPTO_240"+index).value=up240;
							}
							else if(ns>15)
							{
								document.getElementById("NET_OVER_240"+index).value=15;
								document.getElementById("NET_UPTO_240"+index).value=up240;
							}
						}else
						{
							var ns=parseInt((up240+noels));
							//alert("ns   "+ns);
							if(ns<=240)
							{
								document.getElementById("NET_OVER_240"+index).value=0;
								document.getElementById("NET_UPTO_240"+index).value=ns;
							}
							else if(ns>240)
							{
								var ss=ns-240;
								document.getElementById("NET_OVER_240"+index).value=ss;
								document.getElementById("NET_UPTO_240"+index).value=240;
							}
						}
					 */
				sql = "INSERT " +
				"INTO HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
				"  ( " +
				"    ACCRUAL_SANCTION_ID, " +
				"    EMPLOYEE_ID, " +
				"    NO_OF_EL_CREDITED, " +
				"    REMARKS, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID, " +
				"    LAST_SR_VERIFIED_DATE, " +
				"    PRE_EL_CREDIT_UPTO_LIMIT, " +
				"    PRE_EL_CREDIT_OVER_LIMIT, " +
				"    NET_EL_CREDIT_UPTO_LIMIT, " +
				"    NET_EL_CREDIT_OVER_LIMIT, " +
				"    REASON_FOR_CREDIT " +
				"  ) " +
				"  VALUES " +
				"  ( " +
				"    '"+ACCRUAL_SANCTION_ID+"', " +
				"    '"+empids[i]+"', " +
				"    '"+noEL[i]+"', " +
				"    '"+remarks[i]+"', " +
				"    '"+updatedby+"', " +
				"    clock_timestamp(), " +
				"    'CR', " +
				"    to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
				"    '"+el_upto+"', " +
				"    '"+el_over+"', " +
				"    '"+net_el_upto+"', " +
				"    '"+net_el_over+"', " +
				"    '"+reason_for[i]+"' " +
				"  )"
;
			st = connection.prepareStatement(sql);
//			st.setInt(1, ACCRUAL_SANCTION_ID);
//			st.setString(2, empids[i]);
//			st.setString(3, noEL[i]);
//			st.setString(4, remarks[i]);
//			st.setString(5, updatedby);
//			st.setString(6, "CR");
			st.executeQuery();
				}
				xml = "<response><status>success</status><command>Add</command></response>";
				st.close();
				connection.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		}
		else if(strCommand.equalsIgnoreCase("LeaveaccrualID")){
			 try
			   {
				 xml = "<response>";
			HttpSession user_session=null;
			  int emp_code=0;
			   user_session=request.getSession(false);
				//empid=(String)user_session.getAttribute("empid");
				UserProfile up=null;
	 			up=(UserProfile)session.getAttribute("UserProfile");
				emp_code=up.getEmployeeId();
				PreparedStatement st = null;
				st=connection.prepareStatement("select p.OFFICE_ID,v.office_name from HRM_EMP_CURRENT_POSTING p,com_mst_offices_view  v where EMPLOYEE_ID=? and v.office_id = p.office_id");
	              connection.clearWarnings();
	              st.setInt(1,emp_code);
	              results333=st.executeQuery();
               if(results333.next())
               {
                  offid=results333.getString("OFFICE_ID");
              //    offname=results.getString("office_name");
                                    
               }
               results333.close();
               st.close();
               st=connection.prepareStatement("Select Accrual_Sanction_Id,Year_Of_Accrual||'/'||Case When Month_Of_Accrual=1 Then 'January' Else 'July' End " +
               		" As Year_Month_Of_Accrual,Sanc_Proc_No From Hrm_Leave_El_Accrual_Sanc_Mst Where Office_Id=? order by Accrual_Sanction_Id ");
	              st.setString(1,offid);
	              results333=st.executeQuery();
	             
            while(results333.next())
            {
            	 xml=xml+"<Accrual>";
            	xml += "<Accrual_Sanction_Id>"+results333.getString("Accrual_Sanction_Id")+"</Accrual_Sanction_Id>";
            	xml += "<Year_Month_Of_Accrual>"+results333.getString("Year_Month_Of_Accrual")+"</Year_Month_Of_Accrual>";
            	xml += "<Sanc_Proc_No>"+results333.getString("Sanc_Proc_No")+"</Sanc_Proc_No>";
            	xml=xml+"</Accrual>";
            }
            
            xml+="<flag>success</flag></response>";
         }
      catch(Exception e)
      {
    	  xml="<response><flag>failure</flag></response>";
    	  System.out.println(e);
      }
		}
		else if (strCommand.equalsIgnoreCase("Get")) {
			try{
				offid = request.getParameter("offid");
			sa_id = request.getParameter("sa_id");
		// ----------------------------------------
		xml += "<response>";
		
		String update_sql="SELECT YEAR_OF_ACCRUAL, " +
		"  MONTH_OF_ACCRUAL, " +
		"  SANC_PROC_NO, " +
		"  TO_CHAR(SANC_PROC_DATE,'dd/mm/yyyy') AS SANC_PROC_DATE , " +
		"  SANC_AUTHORITY_NAME, " +
		"  SANC_AUTHORITY_DESIG, " +
		"  Employee_Initial " +
		"  ||' ' " +
		"  ||Employee_Name AS Employee_Name, " +
		"  Designation, " +
		"  EMPLOYEE_ID, " +
		"  NO_OF_EL_CREDITED, " +
		"  REMARKS, " +
		"  TO_CHAR(LAST_SR_VERIFIED_DATE,'dd/mm/yyyy') AS LAST_SR_VERIFIED_DATE, " +
		"  PRE_EL_CREDIT_UPTO_LIMIT, " +
		"  PRE_EL_CREDIT_OVER_LIMIT, " +
		"  NET_EL_CREDIT_UPTO_LIMIT, " +
		"  NET_EL_CREDIT_OVER_LIMIT, " +
		"  REASON_FOR_CREDIT, " +
		"  aaa.PROCESS_FLOW_ID AS PROCESS_FLOW_ID " +
		"FROM " +
		"  (SELECT ACCRUAL_SANCTION_ID, " +
		"    YEAR_OF_ACCRUAL, " +
		"    MONTH_OF_ACCRUAL, " +
		"    SANC_PROC_NO, " +
		"    SANC_PROC_DATE, " +
		"    SANC_AUTHORITY_NAME, " +
		"    SANC_AUTHORITY_DESIG, " +
		"    PROCESS_FLOW_ID " +
		"  FROM HRM_LEAVE_EL_ACCRUAL_SANC_MST " +
		"  WHERE ACCRUAL_SANCTION_ID='"+sa_id+"' " +
		"  " +
		"  )aaa " +
		"INNER JOIN " +
		"  (SELECT ACCRUAL_SANCTION_ID, " +
		"    EMPLOYEE_ID, " +
		"    NO_OF_EL_CREDITED, " +
		"    REMARKS, " +
		"    LAST_SR_VERIFIED_DATE, " +
		"    PRE_EL_CREDIT_UPTO_LIMIT, " +
		"    PRE_EL_CREDIT_OVER_LIMIT, " +
		"    NET_EL_CREDIT_UPTO_LIMIT, " +
		"    NET_EL_CREDIT_OVER_LIMIT, " +
		"    REASON_FOR_CREDIT " +
		"  FROM HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
		"  )bbb " +
		"ON aaa.ACCRUAL_SANCTION_ID=bbb.ACCRUAL_SANCTION_ID " +
		"LEFT OUTER JOIN " +
		"  (SELECT Employee_Id AS Empid, " +
		"    Designation_Id , " +
		"    Office_Id, " +
		"    Employee_Status_Id, " +
		"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
		"  FROM Hrm_Emp_Current_Posting " +
		"  )B " +
		"ON bbb.Employee_Id=B.Empid " +
		"LEFT OUTER JOIN " +
		"  (SELECT Employee_Id, " +
		"    Employee_Name, " +
		"    Employee_Initial, " +
		"    Gpf_No, " +
		"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
		"  FROM Hrm_Mst_Employees " +
		"  )A " +
		"ON A.Employee_Id=B.Empid " +
		"LEFT OUTER JOIN " +
		"  (SELECT Designation_Id AS Desig, Designation FROM Hrm_Mst_Designations " +
		"  )F " +
		"ON F.Desig=B.Designation_Id " +
		"ORDER BY bbb.employee_id"


;
		System.out.println("update_sql    "  +update_sql);
		PreparedStatement update_ps=connection.prepareStatement(update_sql);
//		empstmt.setString(1, offid);
//		empstmt.setString(2, sa_id);
		ResultSet emprs = update_ps.executeQuery();
		count=0;
		while (emprs.next())
		{
//			java.sql.Date DateOfFormation4 = emprs
//					.getDate("Sanc_Proc_Date");
//			java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
//					"dd/MM/yyyy");
//			String date14 = sdf4.format(DateOfFormation4);

			xml += "<Sanc_Proc_Date>" + emprs.getString("SANC_PROC_DATE") + "</Sanc_Proc_Date> ";
			xml += "<Year_Of_Accrual>" + emprs.getString("Year_Of_Accrual")+ "</Year_Of_Accrual> ";
			xml += "<Month_Of_Accrual>"+ emprs.getString("Month_Of_Accrual")+ "</Month_Of_Accrual> ";
			xml += "<Sanc_Proc_No>" + emprs.getString("Sanc_Proc_No")+ "</Sanc_Proc_No> ";
			xml += "<Sanc_Authority_Name>" + emprs.getString("Sanc_Authority_Name")+ "</Sanc_Authority_Name> ";
			xml += "<Sanc_Authority_Desig>" + emprs.getString("Sanc_Authority_Desig")+ "</Sanc_Authority_Desig> ";
			xml += "<Employee_Id>" + emprs.getString("Employee_Id")+ "</Employee_Id> ";
			xml += "<Employee_Name>"+ emprs.getString("Employee_Name")+ "</Employee_Name> ";
			xml += "<Designation>" + emprs.getString("Designation")+ "</Designation> ";
			xml += "<No_Of_El_Credited>" + emprs.getString("NO_OF_EL_CREDITED")+ "</No_Of_El_Credited> ";
			xml += "<PRE_EL_CREDIT_UPTO_LIMIT>" + emprs.getString("PRE_EL_CREDIT_UPTO_LIMIT")+ "</PRE_EL_CREDIT_UPTO_LIMIT> ";
			xml += "<PRE_EL_CREDIT_OVER_LIMIT>" + emprs.getString("PRE_EL_CREDIT_OVER_LIMIT")+ "</PRE_EL_CREDIT_OVER_LIMIT> ";
			xml += "<NET_EL_CREDIT_UPTO_LIMIT>" + emprs.getString("NET_EL_CREDIT_UPTO_LIMIT")+ "</NET_EL_CREDIT_UPTO_LIMIT> ";
			xml += "<NET_EL_CREDIT_OVER_LIMIT>" + emprs.getString("NET_EL_CREDIT_OVER_LIMIT")+ "</NET_EL_CREDIT_OVER_LIMIT> ";
			xml += "<Remarks>"+ emprs.getString("Remarks")+ "</Remarks> ";
			xml += "<REASON_FOR_CREDIT>"+ emprs.getString("REASON_FOR_CREDIT")+ "</REASON_FOR_CREDIT> ";
			xml += "<LAST_SR_VERIFIED_DATE>"+ emprs.getString("LAST_SR_VERIFIED_DATE")+ "</LAST_SR_VERIFIED_DATE> ";
			
			xml += "<Process_Flow_Id>"+ emprs.getString("PROCESS_FLOW_ID")+ "</Process_Flow_Id> ";
			//xml += "<status>success</status> ";
			count++;
		}
		if(count>0)
			xml += "<status>success</status> ";
			else
				xml += "<status>fail</status> ";
xml += "</response>";
				System.out.println(xml);
 
			}catch (Exception e) {
				xml += "<status>fail</status> ";
				xml += "</response>";
				e.printStackTrace();
			}
		}
		else if (strCommand.equalsIgnoreCase("Get_emp_config")) {
				try{
					offid = request.getParameter("offid");
			xml = "<response>";
			empstmt1 = connection
			.prepareStatement("Select Employee_Id,Employee_Initial||' '||Employee_Name As Employee_Name,Designation From (" +
					"Select Employee_Id From Hrm_Emp_Controlling_Office Where Controlling_Office_Id=? )Aa inner join (Select Employee_Id As Empid, Designation_Id ,Office_Id, Employee_Status_Id, TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
					"From Hrm_Emp_Current_Posting )B on Aa.Employee_Id=B.Empid Left Outer Join (Select Employee_Id,Employee_Name, Employee_Initial, Gpf_No,TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
					"From Hrm_Mst_Employees )A On A.Employee_Id=B.Empid Left Outer Join (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations " +
					")F On F.Desig=B.Designation_Id order by Employee_Id");
			empstmt1.setString(1, offid);
			ResultSet emprs = empstmt1.executeQuery();
			xml += "<status>success</status> ";
			while(emprs.next())
			{
				xml += "<Employee_Id>" + emprs.getString("Employee_Id")+ "</Employee_Id> ";
				xml += "<Employee_Name>"+ emprs.getString("Employee_Name")+ "</Employee_Name> ";
				xml += "<Designation>" + emprs.getString("Designation")+ "</Designation> ";
			}
			xml += "</response>";
		}catch (Exception e) {
					xml = "<response><status>failure/status></response>";
					e.printStackTrace();
		}
		}
		else if (strCommand.equalsIgnoreCase("Popup_emp_config")) {
			try{
				offid = request.getParameter("offid");
				sa_id=request.getParameter("empids");
				year=request.getParameter("year");
				month=request.getParameter("month");
		xml = "<response>";
		empstmt1 = connection
		.prepareStatement("SELECT Employee_Id, " +
				"  Employee_Initial " +
				"  ||' ' " +
				"  ||Employee_Name AS Employee_Name, " +
				"  Designation, " +
				"  nk.BALANCE_UPTO_LIMIT AS BALANCE_UPTO_LIMIT, " +
				"  nk.BALANCE_OVER_LIMIT AS BALANCE_OVER_LIMIT " +
				"FROM " +
				"  (SELECT Employee_Id " +
				"  FROM Hrm_Emp_Controlling_Office " +
				"  WHERE Controlling_Office_Id='"+offid+"' " +
				"  AND Employee_Id NOT       IN("+sa_id+") " +
				"  AND Employee_Id NOT       IN " +
				"    (SELECT Employee_Id " +
				"    FROM " +
				"      (SELECT Accrual_Sanction_Id " +
				"      FROM Hrm_Leave_El_Accrual_Sanc_Mst " +
				"      WHERE Year_Of_Accrual='"+year+"' " +
				"      AND Month_Of_Accrual ='"+month+"' " +
				"      )Aa " +
				"    LEFT OUTER JOIN " +
				"      (SELECT Accrual_Sanction_Id,Employee_Id FROM Hrm_Leave_El_Accrual_Sanc_Trn " +
				"      )Bb " +
				"    ON Bb.Accrual_Sanction_Id=Aa.Accrual_Sanction_Id " +
				"    ) " +
				"  AND Employee_Id IN " +
				"    (SELECT EMPLOYEE_ID " +
				"    FROM TWADPHASE2.HRM_LEAVE_BALANCE_TRN " +
				"    WHERE PROCESS_FLOW_ID='FR' " +
				"    ) " +
				"  )Aa " +
				"INNER JOIN " +
				"  (SELECT Employee_Id AS Empid, " +
				"    Designation_Id , " +
				"    Office_Id, " +
				"    Employee_Status_Id, " +
				"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
				"  FROM Hrm_Emp_Current_Posting " +
				"  )B " +
				"ON Aa.Employee_Id=B.Empid " +
				"LEFT OUTER JOIN " +
				"  (SELECT Employee_Id, " +
				"    Employee_Name, " +
				"    Employee_Initial, " +
				"    Gpf_No, " +
				"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
				"  FROM Hrm_Mst_Employees " +
				"  )A " +
				"ON A.Employee_Id=B.Empid " +
				"LEFT OUTER JOIN " +
				"  (SELECT Designation_Id AS Desig, Designation FROM Hrm_Mst_Designations " +
				"  )F " +
				"ON F.Desig=B.Designation_Id " +
				"LEFT OUTER JOIN " +
				"  (SELECT Employee_Id, " +
				"    BALANCE_UPTO_LIMIT, " +
				"    BALANCE_OVER_LIMIT " +
				"  FROM HRM_LEAVE_BALANCE_TRN " +
				"  WHERE LEAVE_TYPE_ID='EL' " +
				"  AND PROCESS_FLOW_ID='FR' " +
				"  )nk " +
				"ON Aa.Employee_Id=nk.Employee_Id " +
				"ORDER BY Employee_Id");
		//empstmt1.setString(1, offid);
		ResultSet emprs = empstmt1.executeQuery();
		xml += "<flag>success</flag> ";
		while(emprs.next())
		{
			xml += "<emp>";
			xml += "<Employee_Id>" + emprs.getString("Employee_Id")+ "</Employee_Id> ";
			xml += "<Employee_Name>"+ emprs.getString("Employee_Name")+ "</Employee_Name> ";
			xml += "<BALANCE_UPTO_LIMIT>"+ emprs.getString("BALANCE_UPTO_LIMIT")+ "</BALANCE_UPTO_LIMIT> ";
			xml += "<BALANCE_OVER_LIMIT>"+ emprs.getString("BALANCE_OVER_LIMIT")+ "</BALANCE_OVER_LIMIT> ";
			xml += "<Designation>" + emprs.getString("Designation")+ "</Designation> </emp> ";
		}
		xml += "</response>";
	}catch (Exception e) {
				xml = "<response><flag>failure/flag></response>";
				e.printStackTrace();
	}
	}
		else if (strCommand.equalsIgnoreCase("update")) {
			try {
				sa_id=request.getParameter("sa_id");
				year = request.getParameter("year");
				prono = request.getParameter("prono");
				prodate = request.getParameter("prodate");
				AuthName = request.getParameter("AuthName");
				AuthDesg = request.getParameter("AuthDesg");
				month = request.getParameter("month");
				offid=request.getParameter("offid");
				empids=request.getParameterValues("empids");
				int hj=request.getParameterValues("empids").length;
				System.out.println("emp id leng "+hj);
				noEL=request.getParameterValues("noEL");
				remarks=request.getParameterValues("remarks");
				verified_date=request.getParameterValues("VERIFIED_DATE");
				reason_for=request.getParameterValues("REASON");
				for(int i=0;i<verified_date.length;i++){
					System.out.println("verified_date "+verified_date[i]);
				}
				for(int i=0;i<reason_for.length;i++){
					System.out.println("reason_for "+reason_for[i]);
				}
				String epid="",sql1="";
				PreparedStatement st =null,st1=null;
				for(int i=0;i<empids.length;i++){
					epid+="'"+empids[i]+"',";
				}
				if(epid.length()>0){
					epid=epid.substring(0,epid.length()-1);
					sql1="delete from HRM_LEAVE_EL_ACCRUAL_SANC_TRN where ACCRUAL_SANCTION_ID='"+ sa_id + "' and Employee_Id not in ("+epid+")";
					System.out.println(sql1);
					st = connection.prepareStatement(sql1);
					st.executeUpdate();
					st.close();
				}
				for(int i=0;i<noEL.length;i++){
					System.out.println("noEL "+noEL[i]);
				}
				for(int i=0;i<remarks.length;i++){
					System.out.println("remarks "+remarks[i]);
				}
				sql1 = "update HRM_LEAVE_EL_ACCRUAL_SANC_MST set "
						+ "YEAR_OF_ACCRUAL=?,MONTH_OF_ACCRUAL=?,SANC_PROC_NO=?,SANC_PROC_DATE=?,SANC_AUTHORITY_NAME=?,SANC_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where ACCRUAL_SANCTION_ID='"+sa_id+"'";
				st = connection.prepareStatement(sql1);
				System.out.println(sql1);
				// st.setString(1, ass_pay_id);
				st.setString(1, year);
				st.setString(2, month);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = prodate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(prodate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				st.setString(3, prono);
				st.setDate(4, f1);
				st.setString(5, AuthName);
				st.setString(6, AuthDesg);
				st.setString(7, updatedby);
				st.executeUpdate();
				st.close();
				int j=0;
				for(int i=0;i<empids.length;i++){
					sql="Select Employee_Id From Hrm_Leave_El_Accrual_Sanc_Trn where Accrual_Sanction_Id="+ sa_id + " and Employee_Id='"+empids[i]+"'";
					System.out.println(sql);
					st1 = connection.prepareStatement(sql);
					ResultSet emprs = st1.executeQuery();	
					
int el_upto=0,el_over=0,extra_el=0,net_el_upto=0,net_el_over=0;
					
					sql = "SELECT BALANCE_UPTO_LIMIT, " +
					"  BALANCE_OVER_LIMIT " +
					"FROM HRM_LEAVE_BALANCE_TRN " +
					"WHERE EMPLOYEE_ID  ='"+empids[i]+"' " +
					"AND PROCESS_FLOW_ID='FR' " +
					"AND LEAVE_TYPE_ID  ='EL'";
;
					PreparedStatement ppst = connection.prepareStatement(sql);
					ResultSet res = ppst.executeQuery();
					if (res.next()) {
						el_upto = res.getInt("BALANCE_UPTO_LIMIT");
						el_over = res.getInt("BALANCE_OVER_LIMIT");
					}
					ppst.close();
					res.close();
					extra_el=Integer.parseInt(noEL[i]);
					
					if(el_over>0)
					{
						int ns=((el_over+extra_el));
						if(ns<=15)
						{
							net_el_over=ns;
							net_el_upto=el_upto;
						}
						else if(ns>15)
						{
							net_el_over=15;
							net_el_upto=el_upto;
						}
					}else
					{
						int ns=((el_upto+extra_el));
						//alert("ns   "+ns);
						if(ns<=240)
						{
							net_el_over=0;
							net_el_upto=ns;
						}
						else if(ns>240)
						{
							int ss=ns-240;
							net_el_over=ss;
							net_el_upto=240;
						}
					}
					
					/*
					 * sql = "INSERT " +
				"INTO HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
				"  ( " +
				"    ACCRUAL_SANCTION_ID, " +
				"    EMPLOYEE_ID, " +
				"    NO_OF_EL_CREDITED, " +
				"    REMARKS, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID, " +
				"    LAST_SR_VERIFIED_DATE, " +
				"    PRE_EL_CREDIT_UPTO_LIMIT, " +
				"    PRE_EL_CREDIT_OVER_LIMIT, " +
				"    NET_EL_CREDIT_UPTO_LIMIT, " +
				"    NET_EL_CREDIT_OVER_LIMIT, " +
				"    REASON_FOR_CREDIT " +
				"  ) " +
				"  VALUES " +
				"  ( " +
				"    '"+ACCRUAL_SANCTION_ID+"', " +
				"    '"+empids[i]+"', " +
				"    '"+noEL[i]+"', " +
				"    '"+remarks[i]+"', " +
				"    '"+updatedby+"', " +
				"    clock_timestamp(), " +
				"    'CR', " +
				"    to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
				"    '"+el_upto+"', " +
				"    '"+el_over+"', " +
				"    '"+net_el_upto+"', " +
				"    '"+net_el_over+"', " +
				"    '"+reason_for[i]+"' " +
				"  )"
					 */
					if(emprs.next()){
						
						sql="UPDATE HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
						"SET UPDATED_BY_USER_ID     = '"+updatedby+"', " +
						"  NO_OF_EL_CREDITED        = '"+noEL[i]+"', " +
						"  REMARKS                  = '"+remarks[i]+"', " +
						"  UPDATED_DATE             = clock_timestamp(), " +
						"  PROCESS_FLOW_ID          ='MD', " +
						"  LAST_SR_VERIFIED_DATE    = to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
						"  PRE_EL_CREDIT_UPTO_LIMIT = '"+el_upto+"', " +
						"  PRE_EL_CREDIT_OVER_LIMIT = '"+el_over+"', " +
						"  NET_EL_CREDIT_UPTO_LIMIT = '"+net_el_upto+"', " +
						"  NET_EL_CREDIT_OVER_LIMIT = '"+net_el_over+"', " +
						"  REASON_FOR_CREDIT        =  '"+reason_for[i]+"'" +
						"WHERE ACCRUAL_SANCTION_ID  = '"+sa_id+"' " +
						"AND EMPLOYEE_ID            = '"+empids[i]+"'";

					//sql = "update HRM_LEAVE_EL_ACCRUAL_SANC_TRN set NO_OF_EL_CREDITED='"+noEL[i]+"', REMARKS='"+remarks[i]+"', UPDATED_BY_USER_ID='"+updatedby+"', UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where EMPLOYEE_ID='"+empids[i]+"' and ACCRUAL_SANCTION_ID="+sa_id;
				st1 = connection.prepareStatement(sql);
				System.out.println(sql);
			//	st1.setString(1, updatedby);
				//st.setString(4, empids[i]);
				//st1.setInt(1, ACCRUAL_SANCTION_ID);
				
				j+=st1.executeUpdate(sql);
					}
					else{
						
						
						sql = "INSERT " +
						"INTO HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
						"  ( " +
						"    ACCRUAL_SANCTION_ID, " +
						"    EMPLOYEE_ID, " +
						"    NO_OF_EL_CREDITED, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    LAST_SR_VERIFIED_DATE, " +
						"    PRE_EL_CREDIT_UPTO_LIMIT, " +
						"    PRE_EL_CREDIT_OVER_LIMIT, " +
						"    NET_EL_CREDIT_UPTO_LIMIT, " +
						"    NET_EL_CREDIT_OVER_LIMIT, " +
						"    REASON_FOR_CREDIT " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    '"+sa_id+"', " +
						"    '"+empids[i]+"', " +
						"    '"+noEL[i]+"', " +
						"    '"+remarks[i]+"', " +
						"    '"+updatedby+"', " +
						"    clock_timestamp(), " +
						"    'CR', " +
						"    to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
						"    '"+el_upto+"', " +
						"    '"+el_over+"', " +
						"    '"+net_el_upto+"', " +
						"    '"+net_el_over+"', " +
						"    '"+reason_for[i]+"' " +
						"  )";
						//sql = "insert into HRM_LEAVE_EL_ACCRUAL_SANC_TRN(ACCRUAL_SANCTION_ID,EMPLOYEE_ID,NO_OF_EL_CREDITED,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)"
							//+ "values(?,?,?,?,?,clock_timestamp(),?)";
						System.out.println(sql);
					st = connection.prepareStatement(sql);
//					st.setString(1, sa_id);
//					st.setString(2, empids[i]);
//					st.setString(3, noEL[i]);
//					st.setString(4, remarks[i]);
//					st.setString(5, updatedby);
//					st.setString(6, "MD");
					st.executeQuery();
					}
					}
				System.out.println("j is "+j);
				connection.commit();
				xml = "<response><status>success</status><command>Update</command></response>";
			} catch (Exception e) {
				xml = "<response><status>failure/status></response>";
				e.printStackTrace();
			}

		}
		else if (strCommand.equalsIgnoreCase("delete")) {
			try {
				sa_id = request.getParameter("sa_id");
				sql = "delete from HRM_LEAVE_EL_ACCRUAL_SANC_MST where ACCRUAL_SANCTION_ID='"+ sa_id + "'";

				// System.out.println(sql);
				Statement st = connection.createStatement();
				st.execute(sql);
				sql = "delete from HRM_LEAVE_EL_ACCRUAL_SANC_TRN where ACCRUAL_SANCTION_ID='"+ sa_id + "'";
				st = connection.createStatement();
				st.execute(sql);
				xml = "<response> <status>success</status> <command>delete</command> </response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
		else if (strCommand.equalsIgnoreCase("Validate")) {
			try {

				sa_id=request.getParameter("sa_id");
				year = request.getParameter("year");
				prono = request.getParameter("prono");
				prodate = request.getParameter("prodate");
				AuthName = request.getParameter("AuthName");
				AuthDesg = request.getParameter("AuthDesg");
				month = request.getParameter("month");
				offid=request.getParameter("offid");
				empids=request.getParameterValues("empids");
				noEL=request.getParameterValues("noEL");
				remarks=request.getParameterValues("remarks");
				verified_date=request.getParameterValues("VERIFIED_DATE");
				reason_for=request.getParameterValues("REASON");
				for(int i=0;i<verified_date.length;i++){
					System.out.println("verified_date "+verified_date[i]);
				}
				for(int i=0;i<reason_for.length;i++){
					System.out.println("reason_for "+reason_for[i]);
				}
				String epid="",sql1="";
				PreparedStatement st =null,st1=null;
				for(int i=0;i<empids.length;i++){
					epid+="'"+empids[i]+"',";
				}
				if(epid.length()>0){
					epid=epid.substring(0,epid.length()-1);
					sql1="delete from HRM_LEAVE_EL_ACCRUAL_SANC_TRN where ACCRUAL_SANCTION_ID='"+ sa_id + "' and Employee_Id not in ("+epid+")";
					System.out.println(sql1);
					st = connection.prepareStatement(sql1);
					st.executeUpdate();
					st.close();
				}
				sql1 = "update HRM_LEAVE_EL_ACCRUAL_SANC_MST set "
						+ "YEAR_OF_ACCRUAL=?,MONTH_OF_ACCRUAL=?,SANC_PROC_NO=?,SANC_PROC_DATE=?,SANC_AUTHORITY_NAME=?,SANC_AUTHORITY_DESIG=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where ACCRUAL_SANCTION_ID='"+sa_id+"'";

				st = connection.prepareStatement(sql1);
				System.out.println(sql1);
				st.setString(1, year);
				st.setString(2, month);
				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = prodate;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(prodate.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);
				st.setString(3, prono);
				st.setDate(4, f1);
				st.setString(5, AuthName);
				st.setString(6, AuthDesg);
				st.setString(7, updatedby);
				st.executeUpdate();
				for(int i=0;i<empids.length;i++){
					
int el_upto=0,el_over=0,extra_el=0,net_el_upto=0,net_el_over=0;
					
					sql = "SELECT BALANCE_UPTO_LIMIT, " +
					"  BALANCE_OVER_LIMIT " +
					"FROM HRM_LEAVE_BALANCE_TRN " +
					"WHERE EMPLOYEE_ID  ='"+empids[i]+"' " +
					"AND PROCESS_FLOW_ID='FR' " +
					"AND LEAVE_TYPE_ID  ='EL'";
;
					PreparedStatement ppst = connection.prepareStatement(sql);
					ResultSet res = ppst.executeQuery();
					if (res.next()) {
						el_upto = res.getInt("BALANCE_UPTO_LIMIT");
						el_over = res.getInt("BALANCE_OVER_LIMIT");
					}
					ppst.close();
					res.close();
					extra_el=Integer.parseInt(noEL[i]);
					
					if(el_over>0)
					{
						int ns=((el_over+extra_el));
						if(ns<=15)
						{
							net_el_over=ns;
							net_el_upto=el_upto;
						}
						else if(ns>15)
						{
							net_el_over=15;
							net_el_upto=el_upto;
						}
					}else
					{
						int ns=((el_upto+extra_el));
						//alert("ns   "+ns);
						if(ns<=240)
						{
							net_el_over=0;
							net_el_upto=ns;
						}
						else if(ns>240)
						{
							int ss=ns-240;
							net_el_over=ss;
							net_el_upto=240;
						}
					}
					sql="Select Employee_Id From Hrm_Leave_El_Accrual_Sanc_Trn where Accrual_Sanction_Id="+ sa_id + " and Employee_Id='"+empids[i]+"'";
					System.out.println(sql);
					st1 = connection.prepareStatement(sql);
					ResultSet emprs = st1.executeQuery();	
					if(emprs.next()){
						sql="UPDATE HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
						"SET UPDATED_BY_USER_ID     = '"+updatedby+"', " +
						"  NO_OF_EL_CREDITED        = '"+noEL[i]+"', " +
						"  REMARKS                  = '"+remarks[i]+"', " +
						"  UPDATED_DATE             = clock_timestamp(), " +
						"  PROCESS_FLOW_ID          ='FR', " +
						"  LAST_SR_VERIFIED_DATE    = to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
						"  PRE_EL_CREDIT_UPTO_LIMIT = '"+el_upto+"', " +
						"  PRE_EL_CREDIT_OVER_LIMIT = '"+el_over+"', " +
						"  NET_EL_CREDIT_UPTO_LIMIT = '"+net_el_upto+"', " +
						"  NET_EL_CREDIT_OVER_LIMIT = '"+net_el_over+"', " +
						"  REASON_FOR_CREDIT        =  '"+reason_for[i]+"'" +
						"WHERE ACCRUAL_SANCTION_ID  = '"+sa_id+"' " +
						"AND EMPLOYEE_ID            = '"+empids[i]+"'";

					System.out.println(sql);
				st = connection.prepareStatement(sql);
				
//				st.setString(1, noEL[i]);
//				st.setString(2, remarks[i]);
//				st.setString(3, updatedby);
//				st.setString(4, empids[i]);
//				st.setString(5, sa_id);
				
				st.executeUpdate();
					}
					else{
						sql = "INSERT " +
						"INTO HRM_LEAVE_EL_ACCRUAL_SANC_TRN " +
						"  ( " +
						"    ACCRUAL_SANCTION_ID, " +
						"    EMPLOYEE_ID, " +
						"    NO_OF_EL_CREDITED, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    LAST_SR_VERIFIED_DATE, " +
						"    PRE_EL_CREDIT_UPTO_LIMIT, " +
						"    PRE_EL_CREDIT_OVER_LIMIT, " +
						"    NET_EL_CREDIT_UPTO_LIMIT, " +
						"    NET_EL_CREDIT_OVER_LIMIT, " +
						"    REASON_FOR_CREDIT " +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    '"+sa_id+"', " +
						"    '"+empids[i]+"', " +
						"    '"+noEL[i]+"', " +
						"    '"+remarks[i]+"', " +
						"    '"+updatedby+"', " +
						"    clock_timestamp(), " +
						"    'FR', " +
						"    to_date('"+verified_date[i]+"','dd/mm/yyyy'), " +
						"    '"+el_upto+"', " +
						"    '"+el_over+"', " +
						"    '"+net_el_upto+"', " +
						"    '"+net_el_over+"', " +
						"    '"+reason_for[i]+"' " +
						"  )";
						System.out.println(sql);
					st = connection.prepareStatement(sql);
//					st.setString(1, sa_id);
//					st.setString(2, empids[i]);
//					st.setString(3, noEL[i]);
//					st.setString(4, remarks[i]);
//					st.setString(5, updatedby);
//					st.setString(6, "FR");
					st.executeQuery();
					}
					
					//for balance_trn_update
					/*
					 * sql = "SELECT BALANCE_UPTO_LIMIT, " +
					"  BALANCE_OVER_LIMIT " +
					"FROM HRM_LEAVE_BALANCE_TRN " +
					"WHERE EMPLOYEE_ID  ='"+empids[i]+"' " +
					"AND PROCESS_FLOW_ID='FR' " +
					"AND LEAVE_TYPE_ID  ='EL'";
					 */
					
					sql="UPDATE HRM_LEAVE_BALANCE_TRN " +
					"SET UPDATED_BY_USER_ID     = '"+updatedby+"', " +
					
					"  REMARKS                  = 'By Accrual Sanction', " +
					"  UPDATED_DATE             = clock_timestamp(), " +
				
					
					"  BALANCE_UPTO_LIMIT = '"+net_el_upto+"', " +
					"  BALANCE_OVER_LIMIT = '"+net_el_over+"', " +
					"  MODE_OF_UPDATION        =  'By Accrual Sanction'" +
					"WHERE LEAVE_TYPE_ID  = 'EL' " +
					"AND EMPLOYEE_ID            = '"+empids[i]+"'";

				System.out.println(sql);
			st = connection.prepareStatement(sql);
			
//			st.setString(1, noEL[i]);
//			st.setString(2, remarks[i]);
//			st.setString(3, updatedby);
//			st.setString(4, empids[i]);
//			st.setString(5, sa_id);
			
			st.executeUpdate();
					}
				connection.commit();
				xml = "<response><status>success</status><command>Validated</command></response>";
			} catch (Exception e) {
				xml = "<response><status>Failed</status></response>";
				e.printStackTrace();
			}
		}
	//	System.out.println(xml);
		pw.write(xml);

	}
	
	 public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
	    {
	                  try
	                 {
	                     HttpSession session=request.getSession(false);
	                     if(session==null)
	                     {
	                      //   System.out.println(request.getContextPath()+"/index.jsp");
	                         response.sendRedirect(request.getContextPath()+"/index.jsp");
	                     }
	                   //  System.out.println(session);
	                 }catch(Exception e)
	                 {
	                 System.out.println("Redirect Error :"+e);
	                 }                
	                 String output="",offid="";                
	                 try {
	                     output=request.getParameter("output");
	                     offid=request.getParameter("offids");
	                 }                
	                 catch(Exception e) {
	                     System.out.println("Exception in assigning..."+e);
	                 }
	                 try{
	             		Map parameters = new HashMap();
	             		String s = "",MyQry="";
	             		MyQry="Select Accrual_Sanction_Id,Year_Of_Accrual,Month_Of_Accrual,Sanc_Proc_No,to_char(Sanc_Proc_Date,'dd/MM/yyyy') as Sanc_Proc_Date,Sanc_Authority_Name, " +
	             				"Sanc_Authority_Desig,Office_Name From (" +
	             				"Select * From Hrm_Leave_El_Accrual_Sanc_Mst Where Office_Id='"+offid+"')Aa Left Outer Join(Select Office_Id,Office_Name From  Com_Mst_Offices)Bb " +
	             				" On Bb.Office_Id=Aa.Office_Id order by Accrual_Sanction_Id";
	             		s=request.getRealPath("/Reports/hrm_leave_el_accrual_sanc.jrxml");
	             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
	                System.out.println(MyQry);
	                s=request.getRealPath("/Reports/")+File.separator;
	                System.out.println("Path "+s);
	                parameters.put("SUBREPORT_DIR", s);
	             	JRDesignQuery query=new JRDesignQuery();
	             	query.setText(MyQry);
	             	jasperDesign.setQuery(query);
	             	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
	             	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, connection);
	                ByteArrayOutputStream bout=new ByteArrayOutputStream();
	             	if(output.equalsIgnoreCase("pdf"))
	             	{
	             	OutputStream os=response.getOutputStream();
	             	response.setContentType("application/pdf");
	             	response.setHeader ("Content-Disposition", "attachment;filename=\"Earned_Leave_Accrual_Sanction.pdf\"");
	             	os.write(JasperManager.printReportToPdf(jasperPrint));
	             	os.close();
	             	}
	             	else if(output.equalsIgnoreCase("excel"))
	             	{
	             		response.setContentType("application/vnd.ms-excel");
	             		response.setHeader ("Content-Disposition", "attachment;filename=\"Earned_Leave_Accrual_Sanction.xls\"");
	             		OutputStream os=response.getOutputStream();
	             			JRXlsExporter exporterXLS = new JRXlsExporter(); 
	             			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
	             			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
	             			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
	             			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
	             			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
	             			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
	             			exporterXLS.exportReport();
	             		    byte[] buf=bout.toByteArray();
	             		    os.write(buf);
	             			os.close();
	             		}
	             	else if(output.equalsIgnoreCase("html"))
	             	{
	             		/*response.setContentType("text/html");
	             		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.html\"");
	                     JRHtmlExporter exporter = new JRHtmlExporter();
	                     
	                     exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
	                     exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
	                    exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
	                     exporter.exportReport();
	             		    byte[] buf=bout.toByteArray();
	             		    os.write(buf);
	                   //  byte[] buf=bout.getBytes();
	             	//	os.write(buf);
	             		//os.write(JasperManager.p(jasperPrint)); */
	             		 response.setContentType("text/html");
	             		 response.setHeader ("Content-Disposition", "attachment;filename=\"Earned_Leave_Accrual_Sanction.html\"");
	             		 PrintWriter out = response.getWriter();
	             		 JRHtmlExporter exporter = new JRHtmlExporter();
	             		 // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
	             		 //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
	             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
	             		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
	             		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
	             		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
	             		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
	             		 exporter.exportReport();
	             		  out.flush();
	             		 out.close();
	             		}
	             	}
	             	catch(Exception e)
	             	{
	             		e.printStackTrace();
	             	}
	    }

}
