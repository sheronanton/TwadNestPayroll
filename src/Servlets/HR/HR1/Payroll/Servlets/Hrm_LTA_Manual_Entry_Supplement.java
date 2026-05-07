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
public class Hrm_LTA_Manual_Entry_Supplement extends HttpServlet {
	private static final long serialVersionUID = 1L;
       String xml="",command="";
       Connection con=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Manual_Entry_Supplement() {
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
		
		 if(command.equalsIgnoreCase("get_pay_ele"))
		 {
			xml=xml+"<command>get_pay_ele</command>";
			try
			{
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
			catch(Exception e)
			{
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		 else if(command.equalsIgnoreCase("get_fas_data"))
		 {
			 xml=xml+"<command>get_fas_data</command>";
			 String ac_code="";
			 int cur_month_cre=0;
			 int sup_tot=0;
			 try
			 {
				 String sql=" SELECT OLD_LOAN_CODE, " +
						 "  AC_HEAD_CODE, " +
						 "  UPDATED_BY_USER_ID, " +
						 "  UPDATED_DATE, " +
						 "  PROCESS_FLOW_ID " +
						 "FROM HRM_LTA_TYPE_MST" ;
				 ps=con.prepareStatement(sql);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					 ac_code=ac_code+""+rs.getString("AC_HEAD_CODE")+",";
				 }
				 ac_code=ac_code.substring(0, ac_code.length()-1);
				 int ac_year=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 
				 System.out.println("ac_code---->"+ac_code);
				 
				 String sqlqry=" SELECT CURRENT_MONTH_CREDIT " +
							   " FROM fas_trial_balance_supplement " +
							   " WHERE cashbook_year  ="+ac_year+" " +
							   " AND cashbook_month   ="+acMonth+" " +
							   " AND account_head_code in("+ac_code+")";
				 ps=con.prepareStatement(sqlqry);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					 cur_month_cre=rs.getInt("CURRENT_MONTH_CREDIT");
					 
					 	
				 }
				 
				 String qry="SELECT SUM(JOURNAL_AMOUNT) AS sup_tot FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN where AC_YEAR="+ac_year+"";
				 ps=con.prepareStatement(qry);
				 rs=ps.executeQuery();
				 while(rs.next())
				 {
					 sup_tot=rs.getInt("sup_tot");
					 			 	
				 }
				 xml=xml+"<cur_month_cre>"+cur_month_cre+"</cur_month_cre>";
				 xml=xml+"<sup_tot>"+sup_tot+"</sup_tot>";
				 xml=xml+"<flag>success</flag>";
				 
			 }
			 catch(Exception es)
			 {
				 es.printStackTrace();
			 }
		 }
		 else if(command.equalsIgnoreCase("Add"))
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
				 String tr_type=request.getParameter("tr_type");
				 
				 String sql="";
				     
				 
				 sql= "INSERT " +
				 "INTO HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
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
				 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY,TRANS_TYPE " +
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
				 "    ?,?,?" +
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
				 ps.setString(14, tr_type);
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
		 
		 else if(command.equalsIgnoreCase("Update"))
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
				 String tr_type=request.getParameter("tr_type");
				 String sql="";
				   sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ? " ;
						  
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						 
						   ps.executeUpdate();
						   
						   sql= "INSERT " +
									 "INTO HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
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
									 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY,TRANS_TYPE " +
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
									 "    ?,?,?" +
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
									 ps.setString(14, tr_type);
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
		 
		 else  if(command.equalsIgnoreCase("Validate"))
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
				 String tr_type=request.getParameter("tr_type");
				 
				 String sql="";
				   sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ? " ;
						   
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						   ps.executeUpdate();
						  
						   
						   sql= "INSERT " +
									 "INTO HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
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
									 "    PROCESS_FLOW_ID,MODE_OF_RECOVERY,TRANS_TYPE " +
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
									 "    ?,?,?" +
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
									 ps.setString(14, tr_type);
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
		 
		 else  if(command.equalsIgnoreCase("Delete"))
		 {
			 xml=xml+"<command>Delete</command>";
			 try
			 {
				 
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 int voucherNo=Integer.parseInt(request.getParameter("voucherNo"));
				 String tr_type=request.getParameter("tr_type");
				 
				 String sql="";
				 
				     sql= "DELETE " +
						   "FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
						   "WHERE ACCOUNTING_UNIT_ID     = ? " +
						   "AND ACCOUNTING_FOR_OFFICE_ID = ? " +
						   "AND AC_YEAR                  = ? " +
						   "AND AC_MONTH                 = ? " +
						   "AND VOUCHER_JOURNAL_NO       = ? " +
						   "AND TRANS_TYPE               =? ";
				   
						   ps=con.prepareStatement(sql);
						   ps.setInt(1, acUnitID);
						   ps.setInt(2, acOfficeID);
						   ps.setInt(3, acYear);
						   ps.setInt(4, acMonth);
						   ps.setInt(5, voucherNo);
						   ps.setString(6, tr_type);
						   ps.executeUpdate();
						   xml=xml+"<flag>success</flag>";	
			 }
			 catch(Exception es)
			 
			 {
				 xml=xml+"<flag>failure</flag>";	
				 System.out.println("Error-->"+es);
			 }
			 
		 }
		 
		 else if(command.equalsIgnoreCase("getdata"))
		 {
			 xml=xml+"<command>getdata</command>";
			 try
			 {
				 int acUnitID=Integer.parseInt(request.getParameter("acUnitID"));
				 int acOfficeID=Integer.parseInt(request.getParameter("acOfficeID"));
				 int acYear=Integer.parseInt(request.getParameter("acYear"));
				 int acMonth=Integer.parseInt(request.getParameter("acMonth"));
				 
				 String sql="";
				 int i=0;
				 sql="SELECT ACCOUNTING_UNIT_ID, " +
						 "  ACCOUNTING_FOR_OFFICE_ID, " +
						 "  AC_YEAR, " +
						 "  AC_MONTH, " +
						 "  VOUCHER_JOURNAL_NO, " +
						 "  VOUCHER_JOURNAL_DATE,TRANS_TYPE, " +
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
						 "    VOUCHER_JOURNAL_NO,TRANS_TYPE, " +
						 "    TO_CHAR(VOUCHER_JOURNAL_DATE,'dd/mm/yyyy') AS VOUCHER_JOURNAL_DATE, " +
						 "    LTA_CODE, " +
						 "    PAY_ELEMENT_ID, " +
						 "    JOURNAL_AMOUNT, " +
						 "    REMARKS, " +
						 "    MODE_OF_RECOVERY, " +
						 "    PROCESS_FLOW_ID " +
						 "  FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
						 "  WHERE ACCOUNTING_UNIT_ID    = ?" +
						 "  AND ACCOUNTING_FOR_OFFICE_ID= ? and AC_YEAR= ? and AC_MONTH= ? " +
						 "  )A " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM hrm_pay_elements_mst " +
						 "  )B " +
						 "ON A.PAY_ELEMENT_ID=B.PAY_ELEMENT_ID order by AC_YEAR Desc,AC_MONTH";
				 
						 ps=con.prepareStatement(sql);
						 ps.setInt(1, acUnitID);
						 ps.setInt(2, acOfficeID);
						 ps.setInt(3, acYear);
						 ps.setInt(4, acMonth);
						 rs=ps.executeQuery();
						 while(rs.next())
						 {
							    xml=xml+"<COUNT><ACCOUNTING_UNIT_ID>"+rs.getInt("ACCOUNTING_UNIT_ID")+"</ACCOUNTING_UNIT_ID>";
								xml=xml+"<ACCOUNTING_FOR_OFFICE_ID>"+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+"</ACCOUNTING_FOR_OFFICE_ID>";
								xml=xml+"<AC_YEAR>"+rs.getInt("AC_YEAR")+"</AC_YEAR>";
								xml=xml+"<AC_MONTH>"+rs.getInt("AC_MONTH")+"</AC_MONTH>";
								xml=xml+"<TRANS_TYPE>"+rs.getString("TRANS_TYPE")+"</TRANS_TYPE>";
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
		 else if(command.equalsIgnoreCase("getltadata")) 
		 {
	           try 
	           {
	        	   
	        	   xml="<response><command>getltadata</command>";
	        	 //  System.out.println();
	        	   //int officeId=Integer.parseInt(request.getParameter("officeid"));
	        	  int process_month=Integer.parseInt(request.getParameter("process_month").trim());  
	        	  int	process_year=Integer.parseInt(request.getParameter("process_year").trim());  
	        	  int  unit=Integer.parseInt(request.getParameter("unit").trim()); 
		          String  lta_type=request.getParameter("lta_type").trim();
		           String tr_type=request.getParameter("tr_type").trim();
		            
		            
		            String ss="select Hrm_Lta_Get_Tb_Data("+unit+","+process_year+","+process_month+",'"+lta_type+"') AS fastot from dual";
		            System.out.println("sss--->"+ss);
		            ps=con.prepareStatement(ss);
		            rs=ps.executeQuery();
		            while(rs.next())
		            {
		            	xml=xml+"<fastot>"+rs.getInt("fastot")+"</fastot>";
		            }
		            
		            
		            String sql="SELECT SUM(JOURNAL_AMOUNT) as ltatot  " +
		            		"FROM HRM_LTA_JOURNAL_SUPPLEMENT_TRN " +
		            		"WHERE AC_YEAR ="+process_year+" " +
		            		"AND AC_MONTH  ="+process_month+" " +
		            		"AND trans_type='"+tr_type+"' " +
		            		"AND lta_code  ='"+lta_type+"'";
		            ps=con.prepareStatement(sql);
		            rs=ps.executeQuery();
		            while(rs.next())
		            {
		            	xml=xml+"<ltatot>"+rs.getInt("ltatot")+"</ltatot>";
		            }
		            
//		            String sql="select HRM_LTA_GET_TOT_DATA("+unit+","+process_year+","+process_month+",'"+lta_type+"') AS  ltatot from dual";
//		            System.out.println("sql--->"+sql);
//		            ps=con.prepareStatement(sql);
//		            rs=ps.executeQuery();
//		            while(rs.next())
//		            {
//		            	xml=xml+"<ltatot>"+rs.getInt("ltatot")+"</ltatot>";
//		            }
//		            
		            
		            xml=xml+"<flag>success</flag>";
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
