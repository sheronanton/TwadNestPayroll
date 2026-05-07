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

import com.opensymphony.xwork2.inject.ContainerBuilder.Command;

import Servlets.Security.servlets.DBConnection;

/**
 * Servlet implementation class Hrm_LTA_Manual_Entry
 */
public class Hrm_LTA_Manual_Entry_Debit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       String xml="",command="";
       Connection con=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Manual_Entry_Debit() {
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
		
		 if(command.equalsIgnoreCase("get_pay_ele")){
			xml=xml+"<command>get_pay_ele</command>";
			try{
			String ltaCode=request.getParameter("ltaCode");
			
			System.out.println("ltaCode : "+ltaCode);
	
			ps=con.prepareStatement("SELECT A.PAY_ELEMENT_ID,B.PAY_ELEMENT_NAME,B.LIST_SEQ_NO FROM HRM_LTA_PAYELEMENT_LINK A,HRM_PAY_ELEMENTS_MST B WHERE LTA_CODE=? AND A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID");
			ps.setString(1, ltaCode);
			rs=ps.executeQuery();
			while(rs.next())
			{
	
				xml=xml+"<count><PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
				xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME></count>";
				
				
			}
			xml=xml+"<flag>success</flag>";
			}
			catch(Exception e){
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		 if(command.equalsIgnoreCase("Add"))
		 {
			 xml=xml+"<command>Add</command>";
			 try
			 { 
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
				 String voucherDate=request.getParameter("voucherDate");
				 String ltaCode=request.getParameter("ltaCode");
				 String elementID=request.getParameter("elementID");
				 int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
				 String detailsOfRecovery=request.getParameter("detailsOfRecovery");
				 String modeOfRecovery=request.getParameter("modeOfRecovery");
				 
				 String sql="";
				     
				 
				 sql= "INSERT " +
				 "INTO HRM_LTA_JOURNAL_DEBIT_TRN " +
				 "  ( " +
				 "    ACCOUNTING_UNIT_ID, " +
				 "    ACCOUNTING_FOR_OFFICE_ID, " +
				 "    AC_YEAR, " +
				 "    AC_MONTH, " +
				 "    VOUCHER_JOURNAL_NO, " +
				 "    VOUCHER_JOURNAL_DATE, " +
				 "    LTA_CODE, " +
				 "    PAY_ELEMENT_ID, " +
				 "    JOURNAL_AMOUNT, " +
				 "    REMARKS, " +
				 "    UPDATED_BY_USER_ID, " +
				 "    UPDATED_DATE, " +
				 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY " +
				 "  ) " +
				 "  VALUES " +
				 "  ( " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    to_date(?,'dd/mm/yyyy'), " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    ?, " +
				 "    clock_timestamp(), " +
				 "    ?,?" +
				 "  )";
				 ps=con.prepareStatement(sql);
				 ps.setInt(1, acUnitID);
				 ps.setInt(2, acOfficeID);
				 ps.setInt(3, acYear);
				 ps.setInt(4, acMonth);
				 ps.setInt(5, voucherNo);
				 ps.setString(6, voucherDate);
				 ps.setString(7, ltaCode);
				 ps.setString(8, elementID);
				 ps.setInt(9, journal_amt);
				 ps.setString(10, detailsOfRecovery);
				 ps.setString(11, updatedby);
				 ps.setString(12, "CR");
				 ps.setString(13, modeOfRecovery);
				 int i=ps.executeUpdate();
					if(i>0)
					{
						xml=xml+"<flag>success</flag>";	
					}
					else
						xml=xml+"<flag>failure</flag>";
				 
			 }
		 
			catch(Exception e)
			{
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		 }
		 
		 if(command.equalsIgnoreCase("Update"))
		 {
			 xml=xml+"<command>Update</command>";
			 try
			 {
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
				 String voucherDate=request.getParameter("voucherDate");
				 String ltaCode=request.getParameter("ltaCode");
				 String elementID=request.getParameter("elementID");
				 int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
				 String detailsOfRecovery=request.getParameter("detailsOfRecovery");
				 String modeOfRecovery=request.getParameter("modeOfRecovery");
				 
				 String sql="";
				   sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ?";
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						   ps.executeUpdate();
						   
						   sql= "INSERT " +
									 "INTO HRM_LTA_JOURNAL_DEBIT_TRN " +
									 "  ( " +
									 "    ACCOUNTING_UNIT_ID, " +
									 "    ACCOUNTING_FOR_OFFICE_ID, " +
									 "    AC_YEAR, " +
									 "    AC_MONTH, " +
									 "    VOUCHER_JOURNAL_NO, " +
									 "    VOUCHER_JOURNAL_DATE, " +
									 "    LTA_CODE, " +
									 "    PAY_ELEMENT_ID, " +
									 "    JOURNAL_AMOUNT, " +
									 "    REMARKS, " +
									 "    UPDATED_BY_USER_ID, " +
									 "    UPDATED_DATE, " +
									 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY " +
									 "  ) " +
									 "  VALUES " +
									 "  ( " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    to_date(?,'dd/mm/yyyy'), " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    clock_timestamp(), " +
									 "    ?,?" +
									 "  )";
									 ps=con.prepareStatement(sql);
									 ps.setInt(1, acUnitID);
									 ps.setInt(2, acOfficeID);
									 ps.setInt(3, acYear);
									 ps.setInt(4, acMonth);
									 ps.setInt(5, voucherNo);
									 ps.setString(6, voucherDate);
									 ps.setString(7, ltaCode);
									 ps.setString(8, elementID);
									 ps.setInt(9, journal_amt);
									 ps.setString(10, detailsOfRecovery);
									 ps.setString(11, updatedby);
									 ps.setString(12, "MD");
									 ps.setString(13, modeOfRecovery);
									 int i=ps.executeUpdate();
										if(i>0)
										{
											xml=xml+"<flag>success</flag>";	
										}
										else
											xml=xml+"<flag>failure</flag>";
			   

			 }
			 catch(Exception e)
			 {
				 System.out.println("Error--->"+e);
			 }
		 }
		 
		 if(command.equalsIgnoreCase("Validate"))
		 {
			 xml=xml+"<command>Validate</command>";
			 try
			 {
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
				 String voucherDate=request.getParameter("voucherDate");
				 String ltaCode=request.getParameter("ltaCode");
				 String elementID=request.getParameter("elementID");
				 int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
				 String detailsOfRecovery=request.getParameter("detailsOfRecovery");
				 String modeOfRecovery=request.getParameter("modeOfRecovery");
				 
				 String sql="";
				   sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ?";
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						   ps.executeUpdate();
						   
						   sql= "INSERT " +
									 "INTO HRM_LTA_JOURNAL_DEBIT_TRN " +
									 "  ( " +
									 "    ACCOUNTING_UNIT_ID, " +
									 "    ACCOUNTING_FOR_OFFICE_ID, " +
									 "    AC_YEAR, " +
									 "    AC_MONTH, " +
									 "    VOUCHER_JOURNAL_NO, " +
									 "    VOUCHER_JOURNAL_DATE, " +
									 "    LTA_CODE, " +
									 "    PAY_ELEMENT_ID, " +
									 "    JOURNAL_AMOUNT, " +
									 "    REMARKS, " +
									 "    UPDATED_BY_USER_ID, " +
									 "    UPDATED_DATE, " +
									 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY " +
									 "  ) " +
									 "  VALUES " +
									 "  ( " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    to_date(?,'dd/mm/yyyy'), " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    ?, " +
									 "    clock_timestamp(), " +
									 "    ?,?" +
									 "  )";
									 ps=con.prepareStatement(sql);
									 ps.setInt(1, acUnitID);
									 ps.setInt(2, acOfficeID);
									 ps.setInt(3, acYear);
									 ps.setInt(4, acMonth);
									 ps.setInt(5, voucherNo);
									 ps.setString(6, voucherDate);
									 ps.setString(7, ltaCode);
									 ps.setString(8, elementID);
									 ps.setInt(9, journal_amt);
									 ps.setString(10, detailsOfRecovery);
									 ps.setString(11, updatedby);
									 ps.setString(12, "FR");
									 ps.setString(13, modeOfRecovery);
									 int i=ps.executeUpdate();
										if(i>0)
										{
											xml=xml+"<flag>success</flag>";	
										}
										else
											xml=xml+"<flag>failure</flag>";
			   

			 }
			 catch(Exception e)
			 {
				 System.out.println("Error--->"+e);
			 }
		 }
		 
		 if(command.equalsIgnoreCase("Delete"))
		 {
			 xml=xml+"<command>Delete</command>";
			 try
			 {
				 
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
				 
				 String sql="";
				 
				     sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ?";
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						   ps.executeUpdate();
						   xml=xml+"<flag>success</flag>";	
			 }
			 catch(Exception es)
			 
			 {
				 xml=xml+"<flag>failure</flag>";	
				 System.out.println("Error-->"+es);
			 }
			 
		 }
		 
		 if(command.equalsIgnoreCase("getdata"))
		 {
			 xml=xml+"<command>getdata</command>";
			 try
			 {
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 String sql="";
				 int i=0;
				 sql="SELECT ACCOUNTING_UNIT_ID, " +
						 "  ACCOUNTING_FOR_OFFICE_ID, " +
						 "  AC_YEAR, " +
						 "  AC_MONTH, " +
						 "  VOUCHER_JOURNAL_NO, " +
						 "  VOUCHER_JOURNAL_DATE, " +
						 "  LTA_CODE, " +
						 "  A.PAY_ELEMENT_ID, " +
						 "  PAY_ELEMENT_NAME, " +
						 "  JOURNAL_AMOUNT, " +
						 "  MODE_OF_RECOVERY, " +
						 "  DECODE(REMARKS,NULL,' ',REMARKS) AS REMARKS, " +
						 "  PROCESS_FLOW_ID " +
						 "FROM " +
						 "  (SELECT ACCOUNTING_UNIT_ID, " +
						 "    ACCOUNTING_FOR_OFFICE_ID, " +
						 "    AC_YEAR, " +
						 "    AC_MONTH, " +
						 "    VOUCHER_JOURNAL_NO, " +
						 "    TO_CHAR(VOUCHER_JOURNAL_DATE,'dd/mm/yyyy') AS VOUCHER_JOURNAL_DATE, " +
						 "    LTA_CODE, " +
						 "    PAY_ELEMENT_ID, " +
						 "    JOURNAL_AMOUNT, " +
						 "    REMARKS, " +
						 "    MODE_OF_RECOVERY, " +
						 "    PROCESS_FLOW_ID " +
						 "  FROM HRM_LTA_JOURNAL_DEBIT_TRN " +
						 "  WHERE ACCOUNTING_UNIT_ID    = ?" +
						 "  AND ACCOUNTING_FOR_OFFICE_ID= ? " +
						 "  )A " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM hrm_pay_elements_mst " +
						 "  )B " +
						 "ON A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID order by AC_YEAR Desc,AC_MONTH";
				 
						 ps=con.prepareStatement(sql);
						 ps.setInt(1, acUnitID);
						 ps.setInt(2, acOfficeID);
						 rs=ps.executeQuery();
						 while(rs.next())
						 {
							    xml=xml+"<COUNT><ACCOUNTING_UNIT_ID>"+rs.getInt("ACCOUNTING_UNIT_ID")+"</ACCOUNTING_UNIT_ID>";
								xml=xml+"<ACCOUNTING_FOR_OFFICE_ID>"+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+"</ACCOUNTING_FOR_OFFICE_ID>";
								xml=xml+"<AC_YEAR>"+rs.getInt("AC_YEAR")+"</AC_YEAR>";
								xml=xml+"<AC_MONTH>"+rs.getInt("AC_MONTH")+"</AC_MONTH>";
								xml=xml+"<VOUCHER_JOURNAL_NO>"+rs.getString("VOUCHER_JOURNAL_NO")+"</VOUCHER_JOURNAL_NO>";
								xml=xml+"<VOUCHER_JOURNAL_DATE>"+rs.getString("VOUCHER_JOURNAL_DATE")+"</VOUCHER_JOURNAL_DATE>";
								xml=xml+"<LTA_CODE>"+rs.getString("LTA_CODE")+"</LTA_CODE>";
								xml=xml+"<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
								xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
								
								xml=xml+"<JOURNAL_AMOUNT>"+rs.getString("JOURNAL_AMOUNT")+"</JOURNAL_AMOUNT>";
								xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
								xml=xml+"<MODE_OF_RECOVERY>"+rs.getString("MODE_OF_RECOVERY")+"</MODE_OF_RECOVERY>";
								xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS></COUNT>";
								
								xml=xml+"<flag>success</flag>";
								i++;
						 }
						 if(i==0)
								xml=xml+"<flag>failure</flag>";
							}

			 
			 catch(Exception e)
				{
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
