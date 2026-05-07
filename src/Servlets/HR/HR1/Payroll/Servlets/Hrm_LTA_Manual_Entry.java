package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.Security.servlets.DBConnection;

/**
 * Servlet implementation class Hrm_LTA_Manual_Entry
 */
public class Hrm_LTA_Manual_Entry extends HttpServlet {
	private static final long serialVersionUID = 1L;
       String xml="",command="";
       Connection con=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Manual_Entry() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		con=DBConnection.getConnection();
		xml="";
		xml="<response>";
		PrintWriter out = response.getWriter();
		
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

		
		String userid=(String)session.getAttribute("UserId");
	    System.out.println("session id is:"+userid);

	    String updatedby=(String)session.getAttribute("UserId");
	    
		command = request.getParameter("command");
		String withemp=request.getParameter("withemp");
		 if(command.equalsIgnoreCase("getEmployeeDetails")){
			xml=xml+"<command>getEmployeeDetails</command>";
			try{
			int empID=Integer.parseInt(request.getParameter("empID"));
			
			System.out.println("empID : "+empID);
	
			ps=con.prepareStatement("SELECT EMPLOYEE_NAME ||'.' || EMPLOYEE_INITIAL AS EMPNAME , DESIGNATION FROM VIEW_EMPLOYEE2 WHERE EMPLOYEE_ID=?");
			ps.setInt(1, empID);
			rs=ps.executeQuery();
			if(rs.next()){
	
				xml=xml+"<empName>"+rs.getString("EMPNAME")+"</empName>";
				xml=xml+"<designation>"+rs.getString("DESIGNATION")+"</designation>";
				xml=xml+"<flag>success</flag>";
				
			}
			else
				xml=xml+"<flag>failure</flag>";
			}
			catch(Exception e){
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		 else if(command.equalsIgnoreCase("getExistingDetails")){
				xml=xml+"<command>getExistingDetails</command>";
				try{
				int empID=Integer.parseInt(request.getParameter("empID"));
				int acYear=Integer.parseInt(request.getParameter("acYear"));
				int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				String ltaCode=request.getParameter("ltaCode");
				System.out.println("empID : "+empID);
		
				ps=con.prepareStatement("SELECT A.PAY_ELEMENT_ID, " +
						"  B.PAY_ELEMENT_NAME, " +
						"  A.AMOUNT_RECOVERED, " +
						"  A.CURRENT_INST_NO, " +
						"  A.TOTAL_INST_NO, " +
						"  A.MODE_OF_RECOVERY, " +
						"  A.VOUCHER_NO,A.PRE_CLOSURE, " +
						"  TO_CHAR(A.VOUCHER_DATE,'dd/mm/yyyy') AS VOUC_DATE, " +
						"  A.REMARKS,A.REL_YEAR,A.REL_MONTH " +
						"FROM HRM_LTA_RECOVERY_OTHERS A, " +
						"  HRM_PAY_ELEMENTS_MST B " +
						"WHERE EMPLOYEE_ID           =? " +
						"AND AC_YEAR                 =? " +
						"AND AC_MONTH                =? " +
						"AND LTA_CODE                =? " +
						"AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"AND A.PAY_ELEMENT_ID        =B.PAY_ELEMENT_ID");
				ps.setInt(1, empID);
				ps.setInt(2, acYear);
				ps.setInt(3, acMonth);
				ps.setString(4, ltaCode);
				ps.setInt(5, acOfficeID);
				rs=ps.executeQuery();
				int i=0;
				while(rs.next()){
		
					xml=xml+"<COUNT><PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
					xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
					xml=xml+"<AMOUNT_RECOVERED>"+rs.getString("AMOUNT_RECOVERED")+"</AMOUNT_RECOVERED>";
					xml=xml+"<CURRENT_INST_NO>"+rs.getString("CURRENT_INST_NO")+"</CURRENT_INST_NO>";
					xml=xml+"<TOTAL_INST_NO>"+rs.getString("TOTAL_INST_NO")+"</TOTAL_INST_NO>";
					xml=xml+"<MODE_OF_RECOVERY>"+rs.getString("MODE_OF_RECOVERY")+"</MODE_OF_RECOVERY>";
					xml=xml+"<VOUCHER_NO>"+rs.getString("VOUCHER_NO")+"</VOUCHER_NO>";
					xml=xml+"<VOUC_DATE>"+rs.getString("VOUC_DATE")+"</VOUC_DATE>";
					xml=xml+"<REL_YEAR>"+rs.getString("REL_YEAR")+"</REL_YEAR>";
					xml=xml+"<REL_MONTH>"+rs.getString("REL_MONTH")+"</REL_MONTH>";
					xml=xml+"<PRE_CLOSURE>"+rs.getString("PRE_CLOSURE")+"</PRE_CLOSURE>";
					xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS></COUNT>";
					
					xml=xml+"<flag>success</flag>";
					i++;
				}
				if(i==0)
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			}
		 else if(command.equalsIgnoreCase("getExistwoemp"))
		 {

				xml=xml+"<command>getExistwoemp</command>";
				try{
				//int empID=Integer.parseInt(request.getParameter("empID"));
				int acYear=Integer.parseInt(request.getParameter("acYear"));
				int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				String ltaCode=request.getParameter("ltaCode");
				//System.out.println("empID : "+empID);
		
				ps=con.prepareStatement("SELECT A.ACCOUNTING_UNIT_ID, " +
						"  A.ACCOUNTING_FOR_OFFICE_ID, " +
						"  A.AC_YEAR,B.PAY_ELEMENT_NAME, " +
						"  A.AC_MONTH, " +
						"  A.LTA_CODE, " +
						"  A.PAY_ELEMENT_ID, " +
						"  A.JOURNAL_AMOUNT, " +
						"  A.VOUCHER_NO, " +
						"  TO_CHAR(A.VOUCHER_DATE,'dd/mm/yyyy') AS VOUCHER_DATE," +
						"  A.REMARKS, " +
						"  A.PROCESS_FLOW_ID,A.TRANS_TYPE " +
						"FROM HRM_LTA_JOURNAL_TRN A, " +
						"  HRM_PAY_ELEMENTS_MST B " +
						"WHERE AC_YEAR               =? " +
						"AND AC_MONTH                =? " +
						"AND LTA_CODE                =? " +
						"AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"AND A.PAY_ELEMENT_ID        =B.PAY_ELEMENT_ID");
				//ps.setInt(1, empID);
				ps.setInt(1, acYear);
				ps.setInt(2, acMonth);
				ps.setString(3, ltaCode);
				ps.setInt(4, acOfficeID);
				rs=ps.executeQuery();
				int i=0;
				while(rs.next()){
		
					xml=xml+"<COUNT><PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
					xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
					xml=xml+"<JOURNAL_AMOUNT>"+rs.getString("JOURNAL_AMOUNT")+"</JOURNAL_AMOUNT>";
					xml=xml+"<VOUCHER_NO>"+rs.getString("VOUCHER_NO")+"</VOUCHER_NO>";
					xml=xml+"<VOUC_DATE>"+rs.getString("VOUCHER_DATE")+"</VOUC_DATE>";
					xml=xml+"<TRANS_TYPE>"+rs.getString("TRANS_TYPE")+"</TRANS_TYPE>";
					xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS></COUNT>";
					
					xml=xml+"<flag>success</flag>";
					i++;
				}
				if(i==0)
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			
		 }
		 else if(command.equalsIgnoreCase("Add") && withemp.equals("Y")){
				xml=xml+"<command>Add</command>";
				try{
					int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
					int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
					int amtOfRecovery=Integer.parseInt(request.getParameter("amtOfRecovery"));
					int instNo=Integer.parseInt(request.getParameter("instNo"));
					int totalInstNo=Integer.parseInt(request.getParameter("totalInstNo"));
					String modeOfRecovery=request.getParameter("modeOfRecovery");
					String detailsOfRecovery=request.getParameter("detailsOfRecovery");
					int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
					String voucherDate=request.getParameter("voucherDate");
					
					int rel_year=Integer.parseInt(request.getParameter("rel_year"));
					int rel_mth=Integer.parseInt(request.getParameter("rel_mth"));
					
					
					String pre_cls=request.getParameter("pre_cls");
					
				System.out.println("empID : "+empID);
		
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_LTA_RECOVERY_OTHERS " +
						"  ( " +
						"    ACCOUNTING_UNIT_ID, " +
						"    ACCOUNTING_FOR_OFFICE_ID, " +
						"    EMPLOYEE_ID, " +
						"    AC_YEAR, " +
						"    AC_MONTH, " +
						"    LTA_CODE, " +
						"    PAY_ELEMENT_ID, " +
						"    AMOUNT_RECOVERED, " +
						"    CURRENT_INST_NO, " +
						"    TOTAL_INST_NO, " +
						"    MODE_OF_RECOVERY, " +
						"    VOUCHER_NO, " +
						"    VOUCHER_DATE, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID,REL_YEAR,REL_MONTH,PRE_CLOSURE " +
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
						"    ?, " +
						"    ?, " +
						"    TO_DATE(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?,?,?,? " +
						"  )");
				ps.setInt(1, acUnitID);
				ps.setInt(2, acOfficeID);
				ps.setInt(3, empID);
				ps.setInt(4, acYear);
				ps.setInt(5, acMonth);
				ps.setString(6, ltaCode);
				ps.setString(7, elementID);
				ps.setInt(8, amtOfRecovery);
				ps.setInt(9, instNo);
				ps.setInt(10, totalInstNo);
				ps.setString(11, modeOfRecovery);
				ps.setInt(12, voucherNo);
				ps.setString(13, voucherDate);
				ps.setString(14, detailsOfRecovery);
				ps.setString(15, updatedby);
				ps.setString(16, "CR");
				ps.setInt(17,rel_year);
				ps.setInt(18,rel_mth);
				ps.setString(19, pre_cls);
				int i=ps.executeUpdate();
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			}
		 
		 
		 else if(command.equalsIgnoreCase("Add") && withemp.equals("N"))
		 {

				xml=xml+"<command>Add1</command>";
				try{
					//int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
					int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
					int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
					//int instNo=Integer.parseInt(request.getParameter("instNo"));
					//int totalInstNo=Integer.parseInt(request.getParameter("totalInstNo"));
					//String modeOfRecovery=request.getParameter("journal_amt");
					String detailsOfRecovery=request.getParameter("detailsOfRecovery");
					int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
					String voucherDate=request.getParameter("voucherDate");
					
					String trans_type=request.getParameter("trans_type");
					
					
				//System.out.println("empID : "+empID);
					ps=con.prepareStatement("DELETE FROM HRM_LTA_JOURNAL_TRN WHERE ACCOUNTING_UNIT_ID=?  AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=?");
					ps.setInt(1, acUnitID);
					
					//ps.setInt(2, empID);
					ps.setInt(2, acYear);
					ps.setInt(3, acMonth);
					
					ps.setString(4, elementID);
					ps.executeUpdate();
					
					ps=con.prepareStatement("INSERT " +
						"INTO HRM_LTA_JOURNAL_TRN " +
						"  ( " +
						"    ACCOUNTING_UNIT_ID, " +
						"    ACCOUNTING_FOR_OFFICE_ID, " +
						"    AC_YEAR, " +
						"    AC_MONTH, " +
						"    LTA_CODE, " +
						"    PAY_ELEMENT_ID, " +
						"    JOURNAL_AMOUNT, " +
						"    VOUCHER_NO, " +
						"    VOUCHER_DATE, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID,TRANS_TYPE " +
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
						"    TO_DATE(?,'dd/mm/yyyy'),  " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?,? " +
						"  )");
				ps.setInt(1, acUnitID);
				ps.setInt(2, acOfficeID);
				ps.setInt(3, acYear);
				ps.setInt(4, acMonth);
				ps.setString(5, ltaCode);
				ps.setString(6, elementID);
				ps.setInt(7, journal_amt);
				ps.setInt(8, voucherNo);
				ps.setString(9, voucherDate);
				ps.setString(10, detailsOfRecovery);
				ps.setString(11, updatedby);
				ps.setString(12, "CR");
				ps.setString(13, trans_type);
				int i=ps.executeUpdate();
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			
		 }
		 
		 
		 else if(command.equalsIgnoreCase("Update") && withemp.equals("N"))
		 {

				xml=xml+"<command>Update1</command>";
				try{
					//int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
					int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
					int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
					//int instNo=Integer.parseInt(request.getParameter("instNo"));
					//int totalInstNo=Integer.parseInt(request.getParameter("totalInstNo"));
					//String modeOfRecovery=request.getParameter("journal_amt");
					String detailsOfRecovery=request.getParameter("detailsOfRecovery");
					int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
					String voucherDate=request.getParameter("voucherDate");
					String trans_type=request.getParameter("trans_type");
				//System.out.println("empID : "+empID);
					ps=con.prepareStatement("DELETE FROM HRM_LTA_JOURNAL_TRN WHERE ACCOUNTING_UNIT_ID=?  AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=?");
					ps.setInt(1, acUnitID);
					
					//ps.setInt(2, empID);
					ps.setInt(2, acYear);
					ps.setInt(3, acMonth);
					
					ps.setString(4, elementID);
					ps.executeUpdate();
					
					ps=con.prepareStatement("INSERT " +
						"INTO HRM_LTA_JOURNAL_TRN " +
						"  ( " +
						"    ACCOUNTING_UNIT_ID, " +
						"    ACCOUNTING_FOR_OFFICE_ID, " +
						"    AC_YEAR, " +
						"    AC_MONTH, " +
						"    LTA_CODE, " +
						"    PAY_ELEMENT_ID, " +
						"    JOURNAL_AMOUNT, " +
						"    VOUCHER_NO, " +
						"    VOUCHER_DATE, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID,TRANS_TYPE " +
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
						"    TO_DATE(?,'dd/mm/yyyy'),  " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?,? " +
						"  )");
				ps.setInt(1, acUnitID);
				ps.setInt(2, acOfficeID);
				ps.setInt(3, acYear);
				ps.setInt(4, acMonth);
				ps.setString(5, ltaCode);
				ps.setString(6, elementID);
				ps.setInt(7, journal_amt);
				ps.setInt(8, voucherNo);
				ps.setString(9, voucherDate);
				ps.setString(10, detailsOfRecovery);
				ps.setString(11, updatedby);
				ps.setString(12, "CR");
				ps.setString(13, trans_type);
				int i=ps.executeUpdate();
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			
		 }
		 else if(command.equalsIgnoreCase("Update") && withemp.equals("Y")){
				xml=xml+"<command>Update</command>";
				try{
					int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
					int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
					int amtOfRecovery=Integer.parseInt(request.getParameter("amtOfRecovery"));
					int instNo=Integer.parseInt(request.getParameter("instNo"));
					int totalInstNo=Integer.parseInt(request.getParameter("totalInstNo"));
					String modeOfRecovery=request.getParameter("modeOfRecovery");
					String detailsOfRecovery=request.getParameter("detailsOfRecovery");
					int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
					String voucherDate=request.getParameter("voucherDate");
					
					int rel_year=Integer.parseInt(request.getParameter("rel_year"));
					int rel_mth=Integer.parseInt(request.getParameter("rel_mth"));
					
					String pre_cls=request.getParameter("pre_cls");
				System.out.println("empID : "+empID);
		
				//if((rel_year >0 && rel_mth>0) && pre_cls.equalsIgnoreCase("N"))
				//{
					
					ps=con.prepareStatement("DELETE FROM HRM_LTA_RECOVERY_OTHERS WHERE ACCOUNTING_UNIT_ID=? AND EMPLOYEE_ID=? AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=?");
					ps.setInt(1, acUnitID);
					ps.setInt(2, empID);
					ps.setInt(3, acYear);
					ps.setInt(4, acMonth);
					ps.setString(5, elementID);
					ps.executeUpdate();
	
				//}
				//else if((rel_year ==0 && rel_mth==0) && pre_cls.equalsIgnoreCase("Y"))
				//{
					

					/*ps=con.prepareStatement("DELETE FROM HRM_LTA_RECOVERY_OTHERS WHERE ACCOUNTING_UNIT_ID=? AND EMPLOYEE_ID=? AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=? AND REL_YEAR=? AND REL_MONTH=? ");
					ps.setInt(1, acUnitID);
					ps.setInt(2, empID);
					ps.setInt(3, acYear);
					ps.setInt(4, acMonth);
					ps.setString(5, elementID);
					ps.setInt(6, rel_year);
					ps.setInt(7, rel_mth);
					ps.executeUpdate();*/

				//}
				ps=con.prepareStatement("INSERT " +
						"INTO HRM_LTA_RECOVERY_OTHERS " +
						"  ( " +
						"    ACCOUNTING_UNIT_ID, " +
						"    ACCOUNTING_FOR_OFFICE_ID, " +
						"    EMPLOYEE_ID, " +
						"    AC_YEAR, " +
						"    AC_MONTH, " +
						"    LTA_CODE, " +
						"    PAY_ELEMENT_ID, " +
						"    AMOUNT_RECOVERED, " +
						"    CURRENT_INST_NO, " +
						"    TOTAL_INST_NO, " +
						"    MODE_OF_RECOVERY, " +
						"    VOUCHER_NO, " +
						"    VOUCHER_DATE, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID,REL_YEAR,REL_MONTH,PRE_CLOSURE " +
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
						"    ?, " +
						"    ?, " +
						"    TO_DATE(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    ?,?,?,? " +
						"  )");
				ps.setInt(1, acUnitID);
				ps.setInt(2, acOfficeID);
				ps.setInt(3, empID);
				ps.setInt(4, acYear);
				ps.setInt(5, acMonth);
				ps.setString(6, ltaCode);
				ps.setString(7, elementID);
				ps.setInt(8, amtOfRecovery);
				ps.setInt(9, instNo);
				ps.setInt(10, totalInstNo);
				ps.setString(11, modeOfRecovery);
				ps.setInt(12, voucherNo);
				ps.setString(13, voucherDate);
				ps.setString(14, detailsOfRecovery);
				ps.setString(15, updatedby);
				ps.setString(16, "CR");
				ps.setInt(17,rel_year);
				ps.setInt(18,rel_mth);
				ps.setString(19,pre_cls);
				int i=ps.executeUpdate();
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			}
		 else if(command.equalsIgnoreCase("Delete") && withemp.equals("Y")){
				xml=xml+"<command>Delete</command>";
				try{
					int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
//					int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
//					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
					int rel_year=Integer.parseInt(request.getParameter("rel_year"));
					int rel_mth=Integer.parseInt(request.getParameter("rel_mth"));
					
				System.out.println("empID : "+empID);
		
				ps=con.prepareStatement("DELETE FROM HRM_LTA_RECOVERY_OTHERS WHERE ACCOUNTING_UNIT_ID=? AND EMPLOYEE_ID=? AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=? AND REL_YEAR=? AND REL_MONTH=?  ");
				ps.setInt(1, acUnitID);
				
				ps.setInt(2, empID);
				ps.setInt(3, acYear);
				ps.setInt(4, acMonth);
				
				ps.setString(5, elementID);
				ps.setInt(6,rel_year);
				ps.setInt(7,rel_mth);
				int i=ps.executeUpdate();
				
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			}
		 else if(command.equalsIgnoreCase("Delete") && withemp.equals("N"))
		 {

				xml=xml+"<command>Delete1</command>";
				try{
					//int empID=Integer.parseInt(request.getParameter("empID"));
					int acYear=Integer.parseInt(request.getParameter("acYear"));
					int acMonth=Integer.parseInt(request.getParameter("acMonth"));
					int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
					
					System.out.println("voucherNo"+voucherNo);
					
//					String ltaCode=request.getParameter("ltaCode");
					int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
					String elementID=request.getParameter("elementID");
		
				
		
				ps=con.prepareStatement("DELETE FROM HRM_LTA_JOURNAL_TRN WHERE ACCOUNTING_UNIT_ID=? AND VOUCHER_NO=? AND AC_YEAR=? AND AC_MONTH=? AND PAY_ELEMENT_ID=?");
				ps.setInt(1, acUnitID);
				
				ps.setInt(2, voucherNo);
				ps.setInt(3, acYear);
				ps.setInt(4, acMonth);
				
				ps.setString(5, elementID);
				int i=ps.executeUpdate();
				
				if(i>0){
		
					
					xml=xml+"<flag>success</flag>";
					
				}
				else
					xml=xml+"<flag>failure</flag>";
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
			
		 }
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
		
	}

}
