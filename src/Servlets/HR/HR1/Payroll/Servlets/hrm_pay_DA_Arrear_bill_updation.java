package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class hrm_pay_DA_Arrear_bill_updation
 */
public class hrm_pay_DA_Arrear_bill_updation extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public hrm_pay_DA_Arrear_bill_updation() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		Connection con = null;


		ResultSet results3 = null;
		ResultSet rs = null,rs1=null,rs2=null;
		PreparedStatement ps = null,ps1=null,ps2=null;
		Statement stt = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";
		xml="<response>";
		String board_pro_date1 = "";
		String date_from1 = "";
		String date_to1 = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);

		int count = 0;
		int auto_no = 0;
		int i=0;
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
		if(strCommand.equalsIgnoreCase("getDAdetails"))
		{
			
			System.out.println("without using details if");
			
			xml+="<command>getDAdetails</command>";
			
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int da_slno=Integer.parseInt(request.getParameter("da_slno"));
			int Office_id=Integer.parseInt(request.getParameter("cmbOffice_code"));
			
			sql="SELECT DA_DUE_PERCENT, " +
			"  DA_DRAWN_PERCENT, " +
			"  NO_OF_MONTHS, " +
			"  DA_ARREAR_FROM_MONTH, " +
			"  DA_ARREAR_TO_MONTH, " +
			"  EMP.SALARY_MONTH, " +
			"  EMP.SALARY_YEAR, " +
			"  EMP.DA_ARR_TRANS_TYPE, " +
			"  BASIC_PAY_AMT, " +
			"  DA_ARR_DUE_AMT, " +
			"  DA_ARR_DRAWN_AMT, " +
			"  DA_ARR_DIFF_AMT, " +
			"  EMP.REP_PERD_BREAKUP_SLNO, " +
			"  ORDEBY,REMARKS, " +
//			"  extract(DAY FROM LAST_DAY(to_date('01/' || EMP.SALARY_MONTH ||'/' || EMP.SALARY_YEAR,'dd/mm/yyyy')) ) AS NDAYS , " +
			"  DECODE(NO_OF_DAYS_FULL_PAY,NULL,NODAYS,NO_OF_DAYS_FULL_PAY) AS NO_OF_DAYS_FULL_PAY " +
			"FROM " +
			"  (SELECT DA_RATE_SLNO, " +
			"    DA_DUE_PERCENT, " +
			"    DA_DRAWN_PERCENT, " +
			"    NO_OF_MONTHS, " +
			"    DA_ARREAR_FROM_MONTH, " +
			"    DA_ARREAR_TO_MONTH " +
			"  FROM HRM_PAY_DA_ARREAR_MST " +
			"  WHERE DA_RATE_SLNO          ="+da_slno+"  " +
			"  AND ACCOUNTING_FOR_OFFICE_ID="+Office_id+" " +
			"  )MST " +
			"LEFT OUTER JOIN " +
			"  (SELECT DA_RATE_SLNO, " +
			"    EMPLOYEE_ID, " +
			"    SALARY_MONTH, " +
			"    SALARY_YEAR, " +
			"    'REG' AS DA_ARR_TRANS_TYPE, " +
			"    BASIC_PAY_AMT, " +
			"    DA_ARR_DUE_AMT, " +
			"    DA_ARR_DRAWN_AMT, " +
			"    DA_ARR_DIFF_AMT, " +
			"    REP_PERD_BREAKUP_SLNO, " +
			"    0 AS ORDEBY,REMARKS ,NO_OF_DAYS AS NODAYS " +
			"  FROM HRM_PAY_DA_ARREAR_BREAKUP " +
			"  WHERE EMPLOYEE_ID="+emp_id+" " +
			"  UNION " +
			"  SELECT DA_RATE_SLNO, " +
			"    EMPLOYEE_ID, " +
			"    PROCESS_MONTH, " +
			"    PROCESS_YEAR, " +
			"    DA_ARR_TRANS_TYPE, " +
			"    BASIC_PAY_AMT, " +
			"    DA_ARR_DUE_AMT, " +
			"    DA_ARR_DRAWN_AMT, " +
			"    DA_ARR_DIFF_AMT, " +
			"    0,1 AS ORDEBY,REMARKS ,NO_OF_DAYS AS NODAYS " +
			"  FROM HRM_PAY_DA_ARREAR_ADDL " +
			"  WHERE EMPLOYEE_ID="+emp_id+" " +
			"  )EMP " +
			"ON EMP.DA_RATE_SLNO=MST.DA_RATE_SLNO " +
			" LEFT OUTER JOIN " +
			"  (SELECT EMPLOYEE_ID, " +
			"    SALARY_YEAR, " +
			"    SALARY_MONTH, " +
			"    REP_PERD_BREAKUP_SLNO, " +
			"    NO_OF_DAYS_FULL_PAY, " +
			"    'REG' AS DA_ARR_TRANS_TYPE " +
			"  FROM HRM_PAY_EMP_ATTENDANCE " +
			"  )ATT " +
			"ON ATT.EMPLOYEE_ID       =EMP.EMPLOYEE_ID " +
			"AND ATT.SALARY_YEAR      =EMP.SALARY_YEAR " +
			"AND ATT.SALARY_MONTH     =EMP.SALARY_MONTH " +
			"AND ATT.DA_ARR_TRANS_TYPE='REG' and ATT.REP_PERD_BREAKUP_SLNO=EMP.REP_PERD_BREAKUP_SLNO " +
			"ORDER BY ORDEBY, " +
			"  SALARY_YEAR, " +
			"  SALARY_MONTH, " +
			"  REP_PERD_BREAKUP_SLNO" ;
			System.out.println(sql);
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next())
			{
			 xml=xml+"<count>";
			 xml=xml+"<DA_DUE_PERCENT>"+rs.getInt("DA_DUE_PERCENT")+"</DA_DUE_PERCENT>";
			 xml=xml+"<DA_DRAWN_PERCENT>"+rs.getInt("DA_DRAWN_PERCENT")+"</DA_DRAWN_PERCENT>";
			 xml=xml+"<NO_OF_MONTHS>"+rs.getInt("NO_OF_MONTHS")+"</NO_OF_MONTHS>";
			 xml=xml+"<DA_ARREAR_FROM_MONTH>"+rs.getInt("DA_ARREAR_FROM_MONTH")+"</DA_ARREAR_FROM_MONTH>";
			 xml=xml+"<DA_ARREAR_TO_MONTH>"+rs.getInt("DA_ARREAR_TO_MONTH")+"</DA_ARREAR_TO_MONTH>";
			 xml=xml+"<SALARY_MONTH>"+rs.getInt("SALARY_MONTH")+"</SALARY_MONTH>";
			 xml=xml+"<SALARY_YEAR>"+rs.getInt("SALARY_YEAR")+"</SALARY_YEAR>";
			 xml=xml+"<DA_ARR_TRANS_TYPE>"+rs.getString("DA_ARR_TRANS_TYPE")+"</DA_ARR_TRANS_TYPE>";
			 xml=xml+"<BASIC_PAY_AMT>"+rs.getInt("BASIC_PAY_AMT")+"</BASIC_PAY_AMT>";
			 xml=xml+"<DA_ARR_DUE_AMT>"+rs.getFloat("DA_ARR_DUE_AMT")+"</DA_ARR_DUE_AMT>";
			 xml=xml+"<DA_ARR_DRAWN_AMT>"+rs.getFloat("DA_ARR_DRAWN_AMT")+"</DA_ARR_DRAWN_AMT>";
			 xml=xml+"<DA_ARR_DIFF_AMT>"+rs.getFloat("DA_ARR_DIFF_AMT")+"</DA_ARR_DIFF_AMT>";
			 xml=xml+"<REP_PERD_BREAKUP_SLNO>"+rs.getInt("REP_PERD_BREAKUP_SLNO")+"</REP_PERD_BREAKUP_SLNO>";
				
//			 xml=xml+"<NDAYS>"+rs.getInt("NDAYS")+"</NDAYS>";
			 xml=xml+"<NO_OF_DAYS_FULL_PAY>"+rs.getInt("NO_OF_DAYS_FULL_PAY")+"</NO_OF_DAYS_FULL_PAY>";
			 xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
			 xml=xml+"</count>";
			 i++;
			}
			
			
		}
		
		else if(strCommand.equalsIgnoreCase("modifyDetails"))
		{
			xml+="<command>modifyDetails</command>";
			int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			int da_slno=Integer.parseInt(request.getParameter("da_slno"));
			int Office_id=Integer.parseInt(request.getParameter("cmbOffice_code"));
			int process_id=Integer.parseInt(request.getParameter("process_id"));
			int eff_year=Integer.parseInt(request.getParameter("eff_year"));
			int eff_month=Integer.parseInt(request.getParameter("eff_month"));
			String [] syear;			String [] smonth;
			String [] rep_prd;			String [] type;
			String [] basic;			String [] due_amt;
			String [] drawn_amt;		String [] diff_amt;
			String [] no_of_days;		String [] remark;
			
			syear=request.getParameterValues("syear");
			smonth=request.getParameterValues("smonth");
			rep_prd=request.getParameterValues("rep_prd");
			type=request.getParameterValues("type");
			basic=request.getParameterValues("basic");
			due_amt=request.getParameterValues("due_amt");
			drawn_amt=request.getParameterValues("drawn_amt");
			diff_amt=request.getParameterValues("diff_amt");
			no_of_days=request.getParameterValues("no_of_days");
			remark=request.getParameterValues("remark");
			
			String QUERY="UPDATE HRM_PAY_DA_EMP_INCLSN SET UPDATED_BY_USERID='FORM' WHERE DA_RATE_SLNO="+da_slno+" AND EMPLOYEE_ID="+emp_id;
			ps=con.prepareStatement(QUERY);
			ps.executeUpdate();
			
			
			String s="Delete FROM HRM_PAY_DA_ARREAR_ADDL WHERE DA_RATE_SLNO="+da_slno+" AND EMPLOYEE_ID="+emp_id;
			ps=con.prepareStatement(s);
			ps.executeUpdate();
			
			sql="Delete FROM HRM_PAY_DA_ARREAR_BREAKUP WHERE DA_RATE_SLNO=? AND EMPLOYEE_ID=?";
			ps=con.prepareStatement(sql);
			ps.setInt(1, da_slno);
			ps.setInt(2, emp_id);
			ps.executeUpdate();
			for(int j=0;j<syear.length;j++)
			{
				
				if(type[j].equalsIgnoreCase("SLS") || type[j].equalsIgnoreCase("INC") )
				{
					
					

							try
							{
						String sq="INSERT " +
						"INTO HRM_PAY_DA_ARREAR_ADDL " +
						"  ( " +
						"    DA_RATE_SLNO, " +
						"    EMPLOYEE_ID, " +
						"    PROCESS_MONTH, " +
						"    PROCESS_YEAR, " +
						"    DA_ARR_TRANS_TYPE, " +
						"    PAY_PROCESS_ID, " +
						"    BASIC_PAY_AMT, " +
						"    DA_ARR_DUE_AMT, " +
						"    DA_ARR_DRAWN_AMT, " +
						"    DA_ARR_DIFF_AMT, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    NO_OF_DAYS , INSERT_BY " +
						"  ) " +
						"  VALUES " +
						"  (  ?,  ?,  ?,   ?,   ?,   ?,   ?,   ?,   ?,   ?,   ?,   ?,   clock_timestamp(),   ?,    ? , ? )";
						
						ps=con.prepareStatement(sq);
						ps.setInt(1, da_slno);
						ps.setInt(2, emp_id);
						ps.setInt(3, Integer.parseInt(smonth[j]));
						ps.setInt(4, Integer.parseInt(syear[j]));
						ps.setString(5, type[j]);
						ps.setInt(6, process_id);
						ps.setInt(7, Integer.parseInt(basic[j]));
						ps.setFloat(8, Float.parseFloat(due_amt[j]));
						ps.setFloat(9, Float.parseFloat(drawn_amt[j]));
						ps.setFloat(10, Float.parseFloat(diff_amt[j]));
						ps.setString(11, remark[j]);
						ps.setString(12, updatedby);
						ps.setString(13, "CR");
						ps.setInt(14, Integer.parseInt(no_of_days[j]));
						ps.setString(15, "FORM");
						ps.executeUpdate();
							}
							catch(Exception e)
							{
								System.out.println("Error IN ADD Update "+e);
							}
						
						
						
						
					
					
				}
				else
				{
					System.out.print("WELCOME");
					try
					{
						ps=null;
						System.out.println(emp_id);
						System.out.println(da_slno);
						System.out.println(Integer.parseInt(syear[j]));
						System.out.println(process_id);
						System.out.println(Integer.parseInt(rep_prd[j]));
						
//						ps.setInt(3, Integer.parseInt(smonth[j]));
//						ps.setInt(4, Integer.parseInt(syear[j]));
//						ps.setString(12, type[j]);
//						ps.setInt(5, process_id);
//						ps.setInt(5, Integer.parseInt(rep_prd[j]));
						int knt=0;
					
					
					System.out.println("KNT = "+knt);
					knt=0;
					if(knt>0)
					{
					String sq=" UPDATE HRM_PAY_DA_ARREAR_BREAKUP " +
					"SET BASIC_PAY_AMT         = ? , " +
					"  DA_ARR_DUE_AMT          = ? , " +
					"  DA_ARR_DRAWN_AMT        = ? , " +
					"  DA_ARR_DIFF_AMT         = ? , " +
					"  REMARKS                 = ? , " +
					"  UPDATED_BY_USER_ID      = ? , " +
					"  UPDATED_DATE            = clock_timestamp() , " +
					"  PROCESS_FLOW_ID         = ? , INSERT_BY = 'FORM' ,NO_OF_DAYS="+Integer.parseInt(no_of_days[j])+"" +
					"WHERE DA_RATE_SLNO        = ? " +
					"AND EMPLOYEE_ID           = ? " +
					"AND SALARY_MONTH          = ? " +
					"AND SALARY_YEAR           = ? " +
					"AND PAY_PROCESS_ID        = ? " +
					"AND REP_PERD_BREAKUP_SLNO = ?  " ;
					
					ps=con.prepareStatement(sq);
					
					ps.setInt(1, Integer.parseInt(basic[j]));
					ps.setFloat(2, Float.parseFloat(due_amt[j]));
					ps.setFloat(3, Float.parseFloat(drawn_amt[j]));
					ps.setFloat(4, Float.parseFloat(diff_amt[j]));
					ps.setString(5, remark[j]);
					ps.setString(6, updatedby);
					ps.setString(7, "CR");
					ps.setInt(8, da_slno);
					ps.setInt(9, emp_id);
					ps.setInt(10, Integer.parseInt(smonth[j]));
					ps.setInt(11, Integer.parseInt(syear[j]));
//					ps.setString(12, type[j]);
					ps.setInt(12, process_id);
					ps.setInt(13, Integer.parseInt(rep_prd[j]));
					i=ps.executeUpdate();
					}
					else
					{
						String sq="INSERT " +
						"INTO HRM_PAY_DA_ARREAR_BREAKUP " +
						"  ( " +
						"    DA_RATE_SLNO, " +
						"    EMPLOYEE_ID, " +
						"    SALARY_MONTH, " +
						"    SALARY_YEAR, " +
						"    PAY_PROCESS_ID, " +
						"    BASIC_PAY_AMT, " +
						"    DA_ARR_DUE_AMT, " +
						"    DA_ARR_DRAWN_AMT, " +
						"    DA_ARR_DIFF_AMT, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID, " +
						"    REP_PERD_BREAKUP_SLNO, " +
						"    INSERT_BY,NO_OF_DAYS " +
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
						"    clock_timestamp(), " +
						"    ?, " +
						"    ?, " +
						"    ? , ? " +
						"  )" ;
						
						ps=null;
						ps=con.prepareStatement(sq);
						ps.setInt(1, da_slno);
						ps.setInt(2, emp_id);
						ps.setInt(3, Integer.parseInt(smonth[j]));
						ps.setInt(4, Integer.parseInt(syear[j]));
//						ps.setString(5, type[j]);
						ps.setInt(5, process_id);
						ps.setInt(6, Integer.parseInt(basic[j]));
						ps.setFloat(7, Float.parseFloat(due_amt[j]));
						ps.setFloat(8, Float.parseFloat(drawn_amt[j]));
						ps.setFloat(9, Float.parseFloat(diff_amt[j]));
						ps.setString(10, remark[j]);
						ps.setString(11, updatedby);
						ps.setString(12, "CR");
						ps.setInt(13, Integer.parseInt(rep_prd[j]));
						ps.setString(14, "FORM");
						ps.setInt(15, Integer.parseInt(no_of_days[j]));
						i=ps.executeUpdate();
					}
					
					}
					catch(Exception e)
					{
						System.out.println("Error IN  Update "+e);
					}
				}
				
			}
			
//			CallableStatement cs=con.prepareCall("{hrm_pay_calc_da_arrear_summary(?,?,?,?,?,?,?,?)}") ;
//			cs.setInt(parameterIndex, x)
		}
		
		}
		catch(Exception e)
		{
			System.out.println("ERROR :"+e);
		}
		
		
		
		
		
		if(i>0)
			xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>fail</flag>";
		
		
		xml=xml+"</response>";

		System.out.println(xml);
		pw.println(xml);
		
	}

}
