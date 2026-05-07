package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class GPF_Transaction_Validation
 */
public class GPF_Transaction_Validation extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GPF_Transaction_Validation() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		Connection con = null;

		try {
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();

		} catch (Exception e) {
			System.out.println("Exception in opening connection :" + e);
		}
		ResultSet rs = null, rs1 = null, rs2 = null;
		CallableStatement cs = null;
		PreparedStatement ps = null, ps1 = null, ps2 = null;
		String xml = "";
		DecimalFormat df = new DecimalFormat("#0.00");
		response.setContentType("text/xml");
		int include_jrnl_arr = 0;
		int exclude_jrnl_arr = 0;
		int include_jrnl = 0;
		int exclude_jrnl = 0;
		int a=0,b=0,c=0;
		// int
		// ac_month=Integer.parseInt(request.getParameter("acmonth").trim());
		// int ac_year=Integer.parseInt(request.getParameter("acyear").trim());
		// int unit=Integer.parseInt(request.getParameter("unit").trim());

		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			// System.out.println(session);

		} catch (Exception e) {
			// System.out.println("Redirect Error :"+e);
		}
		System.out.println("java");
		String command;
		command = request.getParameter("command");

		session = request.getSession(false);
		String updatedby = (String) session.getAttribute("UserId");
		long l = System.currentTimeMillis();
		int vflag=0;
		java.sql.Timestamp ts = new java.sql.Timestamp(l);
		System.out.println("got");

		if (command.equalsIgnoreCase("trialbalance")) {
			try {
				int arrear = 0;
				int refund = 0;
				xml = "<response><command>trialbalance</command>";
				xml = xml + "<flag>success</flag>";
				System.out.println("trialbalance ");
				int ac_month = Integer.parseInt(request.getParameter("acmonth")
						.trim());
				int ac_year = Integer.parseInt(request.getParameter("acyear")
						.trim());
				int unit = Integer
						.parseInt(request.getParameter("unit").trim());
				int total = 0;
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? " +
						"and account_head_code in('390302')");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				// jrnl adj for subscription and arrar
				if(rs.next()){
					a=rs.getInt("CREDIT")-rs.getInt("DEBIT");
					exclude_jrnl=(a-rs.getInt("EXCLSN_CR"))+rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b+rs.getInt("INCLSN_CR")-rs.getInt("INCLSN_DR");
					c=include_jrnl;
					arrear = c;
					xml = xml + "<arrear>" + df.format(arrear) + "</arrear>";
				}
				 else {
						xml = xml + "<arrear>" + total + "</arrear>";
				 }
				// jrnl adj for refund
				include_jrnl = 0;
				exclude_jrnl = 0;
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? " +
				"and account_head_code in('390303')");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
		include_jrnl = 0;
		exclude_jrnl = 0;
		a=0;b=0;c=0;
			if(rs.next()){
				a=rs.getInt("CREDIT")-rs.getInt("DEBIT");
				exclude_jrnl=(a-rs.getInt("EXCLSN_CR"))+rs.getInt("EXCLSN_DR");
				b=exclude_jrnl;
				include_jrnl=b+rs.getInt("INCLSN_CR")-rs.getInt("INCLSN_DR");
				c=include_jrnl;
				refund = c;
				xml = xml + "<refund>" + df.format(refund) + "</refund>";
			}
			else {
				xml = xml + "<refund>" + total + "</refund>";
			}
			
				// Regular Withdrawal
				int regWith = 0;
				ps = con
						.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=390305");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				// jrnl adj 4 withdrawal
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				if (rs.next()) {
					a=rs.getInt("DEBIT")-rs.getInt("CREDIT");
					exclude_jrnl=a+rs.getInt("EXCLSN_CR")-rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b-rs.getInt("INCLSN_CR")+rs.getInt("INCLSN_DR");
					c=include_jrnl;
					regWith =c;
					xml = xml + "<withdrawal>" + df.format(regWith)
							+ "</withdrawal>";
				} else {
					xml = xml + "<withdrawal>" + total + "</withdrawal>";

				}
				// 1 % DA Credit
				int daCredit = 0;
				ps = con
						.prepareStatement("select decode(current_month_credit,null,0,current_month_credit) ,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391502");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();

				if (rs.next()) {
					daCredit = rs.getInt(1);

					xml = xml + "<w_credit>" + df.format(daCredit)
							+ "</w_credit>";

				} else {
					xml = xml + "<w_credit>" + total + "</w_credit>";

				}

				// 1 % DA Debit
				int daDebit = 0;
				ps = con
						.prepareStatement("select decode(current_month_debit,null,0,current_month_debit) ,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391503");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();

				if (rs.next()) {
					daDebit = rs.getInt(1);

					xml = xml + "<w_debit>" + df.format(daDebit) + "</w_debit>";

				} else {
					xml = xml + "<w_debit>" + total + "</w_debit>";

				}
				// Impound Regular
				int impRegCredit = 0;
				int impRegDebit = 0;
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391002");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				// jrnl adj
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				if (rs.next()) {
					a=rs.getInt("CREDIT")-rs.getInt("DEBIT");
					exclude_jrnl=(a-rs.getInt("EXCLSN_CR"))+rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b+rs.getInt("INCLSN_CR")-rs.getInt("INCLSN_DR");
					c=include_jrnl;
					impRegCredit =c;
					xml = xml + "<impreg_credit>" + df.format(impRegCredit)
							+ "</impreg_credit>";
				} else {
					xml = xml + "<impreg_credit>" + total + "</impreg_credit>";
				}
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391003");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				// jrnl adj
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				if (rs.next()) {
					a=rs.getInt("DEBIT")-rs.getInt("CREDIT");
					exclude_jrnl=a+rs.getInt("EXCLSN_CR")-rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b-rs.getInt("INCLSN_CR")+rs.getInt("INCLSN_DR");
					c=include_jrnl;
					impRegDebit = c;
					xml = xml + "<impreg_debit>" + df.format(impRegDebit)
							+ "</impreg_debit>";
				} else {
					xml = xml + "<impreg_debit>" + total + "</impreg_debit>";
				}
				// impound 2003
				int imp2003Credit = 0;
				int imp2003Debit = 0;
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391302");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				// jrnl adj
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				if (rs.next()) {
					a=rs.getInt("CREDIT")-rs.getInt("DEBIT");
					exclude_jrnl=(a-rs.getInt("EXCLSN_CR"))+rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b+rs.getInt("INCLSN_CR")-rs.getInt("INCLSN_DR");
					c=include_jrnl;
					imp2003Credit =c;
					xml = xml + "<imp2003_credit>" + df.format(imp2003Credit)
							+ "</imp2003_credit>";
				} else {
					xml = xml + "<imp2003_credit>" + total
							+ "</imp2003_credit>";
				}
				ps = con.prepareStatement("select coalesce(TOTAL_CREDIT_AS_PER_TB,0) as CREDIT,coalesce(TOTAL_DEBIT_AS_PER_TB,0) as DEBIT,coalesce(TOTAL_EXCLSN_CR,0) as EXCLSN_CR,coalesce(TOTAL_EXCLSN_DR,0) as EXCLSN_DR,coalesce(TOTAL_INCLSN_CR,0) as INCLSN_CR,coalesce(TOTAL_INCLSN_DR,0) as INCLSN_DR from HRM_GPF_TB_WITH_EXCL_INCL_VIEW where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code=391303");
				ps.setInt(1, unit);
				ps.setInt(2, ac_year);
				ps.setInt(3, ac_month);
				rs = ps.executeQuery();
				include_jrnl = 0;
				exclude_jrnl = 0;
				a=0;b=0;c=0;
				if (rs.next()) {
					a=rs.getInt("DEBIT")-rs.getInt("CREDIT");
					exclude_jrnl=a+rs.getInt("EXCLSN_CR")-rs.getInt("EXCLSN_DR");
					b=exclude_jrnl;
					include_jrnl=b-rs.getInt("INCLSN_CR")+rs.getInt("INCLSN_DR");
					c=include_jrnl;
					imp2003Debit = c;
					xml = xml + "<imp2003_debit>" + df.format(imp2003Debit)
							+ "</imp2003_debit>";
				} else {
					xml = xml + "<imp2003_debit>" + total + "</imp2003_debit>";
				}
				// Subscription from Form
				int subScriptionForm = 0;
				int refundForm = 0;
				ps = con
						.prepareStatement("select decode(sum(sub_amount),null,0,sum(sub_amount)), decode(sum(ref_amount),null,0,sum(ref_amount)) ,decode(sum(arr_amount),null,0,sum(arr_amount)) from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and process_flow_id='FR' ");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
				
					System.out.print("vflag inside sub"+vflag);
					subScriptionForm = rs.getInt(1) + rs.getInt(3);
					refundForm = rs.getInt(2);
					xml = xml + "<r_sub>" + df.format(subScriptionForm)
							+ "</r_sub>";
					xml = xml + "<r_ref>" + df.format(refundForm) + "</r_ref>";
				} else {
					xml = xml + "<r_sub>" + total + "</r_sub>";
					xml = xml + "<r_ref>" + total + "</r_ref>";
				}
				if(subScriptionForm>0 || refundForm>0 )
					vflag=vflag+1;
				// Withdrawal from Form
				int withdrawalForm = 0;
				ps = con
						.prepareStatement("select decode(sum(WITHDRWAL_AMOUNT),null,0,sum(WITHDRWAL_AMOUNT)) from HRM_GPF_WITHDRAWALNEW_temp where AC_MONTH=? and AC_YEAR=? and acc_unit_id=? and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				System.out.print("vflag"+vflag);
				if (rs.next()) {
					
					System.out.print("vflag inside with"+vflag);
					withdrawalForm = rs.getInt(1);
					xml = xml + "<withdrawal_debit>"
							+ df.format(withdrawalForm) + "</withdrawal_debit>";
				} else {
					xml = xml + "<withdrawal_debit>" + total
							+ "</withdrawal_debit>";
				}
				
				// impound regular from Form
				int impoundRegularCredit = 0;
				int impoundRegularDebit = 0;
				ps = con
						.prepareStatement("select decode(sum(IMPOUND_AMOUNT),null,0,sum(IMPOUND_AMOUNT)) from HRM_GPF_IMPOUND_DISBNEW where AC_MONTH=? and AC_YEAR=? and accounting_unit_id=? and IMPOUND_TYPE='ImpReg' and TYPE_TRANS='CR' and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
					impoundRegularCredit = rs.getInt(1);
					xml = xml + "<impoundreg_credit>"
							+ df.format(impoundRegularCredit)
							+ "</impoundreg_credit>";

				} else {
					xml = xml + "<impoundreg_credit>" + total
							+ "</impoundreg_credit>";
				}

				ps = con
						.prepareStatement("select decode(sum(IMPOUND_AMOUNT),null,0,sum(IMPOUND_AMOUNT)) from HRM_GPF_IMPOUND_DISBNEW where AC_MONTH=? and AC_YEAR=? and accounting_unit_id=? and IMPOUND_TYPE='ImpReg' and TYPE_TRANS='DB' and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
					impoundRegularDebit = rs.getInt(1);
					xml = xml + "<impoundreg_debit>"
							+ df.format(impoundRegularDebit)
							+ "</impoundreg_debit>";

				} else {
					xml = xml + "<impoundreg_debit>" + total
							+ "</impoundreg_debit>";

				}
				// impound2003 from form
				int impound2003Credit = 0;
				int impound2003Debit = 0;
				ps = con
						.prepareStatement("select decode(sum(IMPOUND_AMOUNT),null,0,sum(IMPOUND_AMOUNT)) from HRM_GPF_IMPOUND_DISBNEW where AC_MONTH=? and AC_YEAR=? and accounting_unit_id=? and IMPOUND_TYPE='Imp2003' and TYPE_TRANS='CR' and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
					impound2003Credit = rs.getInt(1);
					xml = xml + "<impound2003_credit>"
							+ df.format(impound2003Credit)
							+ "</impound2003_credit>";

				} else {
					xml = xml + "<impound2003_credit>" + total
							+ "</impound2003_credit>";

				}

				ps = con
						.prepareStatement("select decode(sum(IMPOUND_AMOUNT),null,0,sum(IMPOUND_AMOUNT)) from HRM_GPF_IMPOUND_DISBNEW where AC_MONTH=? and AC_YEAR=? and accounting_unit_id=? and IMPOUND_TYPE='Imp2003' and TYPE_TRANS='DB' and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
					impound2003Debit = rs.getInt(1);
					xml = xml + "<impound2003_debit>"
							+ df.format(impound2003Debit)
							+ "</impound2003_debit>";

				} else {
					xml = xml + "<impound2003_debit>" + total
							+ "</impound2003_debit>";

				}
				// Withdrawal from Form
				ps = con
						.prepareStatement("select decode(sum(withdrwal_amount),null,0,sum(withdrwal_amount)) from HRM_GPF_withdrawalnew where ac_month=? and ac_year=? and acc_unit_id=? and process_flow_id='FR'");
				ps.setInt(1, ac_month);
				ps.setInt(2, ac_year);
				ps.setInt(3, unit);
				rs = ps.executeQuery();
				if (rs.next()) {
					xml = xml + "<with_credit>" + df.format(rs.getInt(1))
							+ "</with_credit>";
				} else {
					xml = xml + "<with_credit>" + total + "</with_credit>";
				}

				xml = xml + "<sub_credit>" + df.format(arrear + daCredit)
						+ "</sub_credit>";
				xml = xml + "<with_debit>" + df.format(regWith + daDebit)
						+ "</with_debit>";

				xml = xml + "<diff_subscription>"
						+ df.format((arrear ) - subScriptionForm)
						+ "</diff_subscription>";
				xml = xml + "<diff_refund>" + df.format(refund - refundForm)
						+ "</diff_refund>";

				xml = xml + "<diff_withdrawal>"
						+ df.format((regWith + daDebit) - withdrawalForm)
						+ "</diff_withdrawal>";

				xml = xml + "<diff_impregcredit>"
						+ df.format(impRegCredit - impoundRegularCredit)
						+ "</diff_impregcredit>";
				xml = xml + "<diff_impregdebit>"
						+ df.format(impRegDebit - impoundRegularDebit)
						+ "</diff_impregdebit>";

				xml = xml + "<diff_imp2003credit>"
						+ df.format(imp2003Credit - impound2003Credit)
						+ "</diff_imp2003credit>";
				xml = xml + "<diff_imp2003debit>"
						+ df.format(imp2003Debit - impound2003Debit)
						+ "</diff_imp2003debit>";
				xml=xml+"<vflag>"+vflag+"</vflag>";

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			// System.out.println(xml);
			out.println(xml);
		} else if (command.equalsIgnoreCase("add")) {
			try {
				System.out.println("Add  ");
				xml = "<response><command>Add</command>";
				int ac_month = Integer.parseInt(request
						.getParameter("ac_month").trim());
				int ac_year = Integer.parseInt(request.getParameter("ac_year")
						.trim());
				int unit = Integer.parseInt(request.getParameter("unit_id")
						.trim());
				String financialYear = request.getParameter("finyear");
				// Statement st=con.createStatement();
				ps = con.prepareStatement("select * from HRM_GPF_DATA_VALIDATE where financial_year='"
								+ financialYear
								+ "' and accounting_unit_id="
								+ unit
								+ " and ac_year="
								+ ac_year
								+ " and ac_month=" + ac_month
								+"and validation='Y' ");
				rs = ps.executeQuery();
				if (rs.next()) {
					xml = xml + "<flag>success123</flag></response>";
				} else {
					 System.out.print("first if---->");
							String sql="select * from HRM_GPF_DATA_VALIDATE where financial_year='"+ financialYear	+ "' and accounting_unit_id="
									+ unit+ " and ac_year="	+ ac_year
									+ " and ac_month=" + ac_month
									+" and validation='N'";
							System.out.println("SQL"+sql);
							
							ps=con.prepareStatement(sql);
							rs= ps.executeQuery();
							if(rs.next())
							{
							   ps=con.prepareStatement("update HRM_GPF_DATA_VALIDATE set validation='Y',UPDATED_BY_USER_ID='"+updatedby+"',UPDATED_DATE=? where financial_year='"
										+ financialYear
										+ "' and accounting_unit_id="
										+ unit
										+ " and ac_year="
										+ ac_year
										+ " and ac_month=" + ac_month);
							   ps.setTimestamp(1,ts);
							   ps.executeUpdate();
							  
							   System.out.print("if---->"+ac_month+ac_year+unit);
							}
							else
							{
								 System.out.print("else---->");
									ps = con.prepareStatement("insert into HRM_GPF_DATA_VALIDATE(financial_year,accounting_unit_id,ac_year,ac_month,validation,UPDATED_BY_USER_ID,UPDATED_DATE) values(?,?,?,?,?,?,?)");
									ps.setString(1, financialYear);
									ps.setInt(2, unit);
									ps.setInt(3, ac_year);
									ps.setInt(4, ac_month);
									ps.setString(5, "Y");
									ps.setString(6, updatedby);
									ps.setTimestamp(7,ts);
									ps.executeUpdate();
							}
							xml = xml + "<flag>success</flag></response>";
						}
				con.commit();

			} catch (Exception e) {
				System.out.println(e);
				xml = xml + "<flag>Failure</flag></response>";
			}
			out.println(xml);
		}

		// System.out.println(xml);

		// System.out.println("Finished");

		// out.close();

		else if (command.equalsIgnoreCase("partial")) {
			int gpf_no;
			System.out.println("partial block");

			gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
			xml = "<response><command>partial</command>";
			try {
				System.out.println("try block");
				ps = con
						.prepareStatement("select EMPLOYEE_ID,name,INT_TOBE_CALC_DATE from (select to_char(INT_TOBE_CALC_DATE,'dd-mm-yyyy')"
								+ "as INT_TOBE_CALC_DATE,GPF_NO from HRM_GPF_INT_AUTH_MST where GPF_NO="
								+ gpf_no
								+ "and "
								+ "PROCESS_FLOW_STATUS_ID='FR' )b left outer join (select EMPLOYEE_ID,"
								+ "EMPLOYEE_NAME||' '||EMPLOYEE_INITIAL as name,gpf_no from HRM_MST_EMPLOYEES)a "
								+ "on a.gpf_no=b.GPF_NO and a.gpf_no=" + gpf_no);
				rs = ps.executeQuery();

				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";
					xml = xml + "<EMPLOYEE_ID>" + rs.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<name>" + rs.getString("name") + "</name>";
					xml = xml + "<int_date>"
							+ rs.getString("INT_TOBE_CALC_DATE")
							+ "</int_date>";
					// xml=xml+"<fin_year>"+ rs.getString("FINANCIAL_YEAR")
					// +"</fin_year>";
					xml=xml+"<gpfNo>"+gpf_no+"</gpfNo>";
				} else {
					System.out.println("record not exists");
					xml = xml + "<flag>noData</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		} else if (command.equalsIgnoreCase("FinancialYear_partial")) {
			int gpf_no,i=0;;
			System.out.println("financial block");

			gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
			xml = "<response><command>FinancialYear_partial</command>";
			try {
				
				ps = con
						.prepareStatement("select FINANCIAL_YEAR from HRM_GPF_INT_AUTH_TRN where GPF_NO="
								+ gpf_no );
				
				rs = ps.executeQuery();

				while(rs.next()) {
					if(i==0){					
					xml = xml + "<flag>success</flag>";
					xml = xml + "<record>";
					}
					xml = xml+"<year>" + rs.getString("FINANCIAL_YEAR")
							
							+ "</year>";
					i++;
//					xml="var opt = document.createElement(\"option\");opt.setAttribute(\'value\',"+rs.getString("FINANCIAL_YEAR")+");" +
//							" opt.innerHTML ="+rs.getString("FINANCIAL_YEAR")+";"+"document.forms[\"frmEmployeeProfile\"].elements[\"txtGpf\"].appendChild(opt);";
				} if(i==0) {
					System.out.println("record not exists");
					xml = xml + "<flag>noData</flag>";
					xml = xml + "<record>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				xml = xml + "<record>";
				e.printStackTrace();
			}
			xml=xml+"</record>";
			xml = xml + "</response>";
			System.out.println(xml);
			out.println(xml);
		}

		else if (command.equalsIgnoreCase("empdetails")) {
            int gpf_no;
            System.out.println("Employee  block");

            gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
            xml = "<response><command>empDetails</command>";
            try {
                System.out.println("try block");
                ps = con.prepareStatement("select * from\n" +
       "(\n" +
       "select employee_id,gpf_no,(employee_name||'.'||employee_initial) as name from hrm_mst_employees where gpf_no=?"+
       ")a\n" +
       "left outer join\n" +
       "(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting\n" +
       ")b\n" +
       "on a.employee_id=b.empid\n" +
       "left outer join\n" +
       "(\n" +
       "select office_id as offid,office_name from com_mst_offices \n" +
       ")c\n" +
       "on c.offid=b.office_id\n" +
       "left outer join\n" +
       "(\n" +
       "select designation_id as desig,DESIGNATION from hrm_mst_designations \n" +
       ")d\n" +
       "on d.desig=b.designation_id"); // have to filter gpf by proceedings/settlement validated
                ps.setInt(1,gpf_no);
                rs = ps.executeQuery();
				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";
					xml = xml + "<EMPLOYEE_ID>" + rs.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<name>" + rs.getString("name") + "</name>";
					xml = xml + "<design>" + rs.getString("DESIGNATION")
							+ "</design>";

				} else {
					System.out.println("record not exists");
					xml = xml + "<flag>noData</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		}

		else if (command.equalsIgnoreCase("empdetailsWorking")) {
            int gpf_no;
            System.out.println("Employee  block");

            gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
            xml = "<response><command>empDetailsWorking</command>";
            try {
                System.out.println("try block");
                ps = con.prepareStatement("Select a.Employee_Id,Gpf_No,Name,DESIGNATION From " +
                		" (Select Employee_Id, designation_id From Hrm_Emp_Current_Posting Where Employee_Id In( " +
                		"Select Employee_Id From Hrm_Mst_Employees Where Gpf_No=? ) And Employee_Status_Id not In ('VRS','SAN','DIS','DTH','RES')" +
                		")A Left Outer Join " +
                		"( Select Employee_Id,Gpf_No,(Employee_Name||'.'||Employee_Initial) As Name From Hrm_Mst_Employees Where Gpf_No=? " +
                		")B on A.Employee_Id=B.Employee_Id " +
                		" left outer join (" +
                		" select designation_id as desig,DESIGNATION from hrm_mst_designations" +
                		" )d on d.desig=A.designation_id "); // have to filter gpf by proceedings/settlement validated
                ps.setInt(1,gpf_no);
                ps.setInt(2,gpf_no);
                rs = ps.executeQuery();
				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";
					xml = xml + "<EMPLOYEE_ID>" + rs.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<name>" + rs.getString("name") + "</name>";
					xml = xml + "<design>" + rs.getString("DESIGNATION")
							+ "</design>";
ps.close();
rs.close();
				} else {
					ps = con.prepareStatement("Select a.Employee_Id,Gpf_No,Name,DESIGNATION From " +
                		" (Select Employee_Id, designation_id From Hrm_Emp_Current_Posting Where Employee_Id In( " +
                		"Select Employee_Id From Hrm_Mst_Employees Where Gpf_No=? ) And Employee_Status_Id In ('VRS','SAN','DIS','DTH','RES')" +
                		")A Left Outer Join " +
                		"( Select Employee_Id,Gpf_No,(Employee_Name||'.'||Employee_Initial) As Name From Hrm_Mst_Employees Where Gpf_No=? " +
                		")B on A.Employee_Id=B.Employee_Id " +
                		" left outer join (" +
                		" select designation_id as desig,DESIGNATION from hrm_mst_designations" +
                		" )d on d.desig=A.designation_id "); // have to filter gpf by proceedings/settlement validated
						                ps.setInt(1,gpf_no);
						                ps.setInt(2,gpf_no);
						                rs = ps.executeQuery();
										if (rs.next()) {
											System.out.println("record exists retired");
											xml = xml + "<flag>retired</flag>";
											

										} else {
											System.out.println("record not exists");
											xml = xml + "<flag>noData</flag>";
										}
				ps.close();
				rs.close();
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		}
		else if (command.equalsIgnoreCase("empDetailsRetired")) {
            int gpf_no;
            System.out.println("Employee  block");

            gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
            xml = "<response><command>empDetailsRetired</command>";
            try {
                System.out.println("try block");
                ps = con.prepareStatement("Select a.Employee_Id,Gpf_No,Name,DESIGNATION From " +
                		" (Select Employee_Id, designation_id From Hrm_Emp_Current_Posting Where Employee_Id In( " +
                		"Select Employee_Id From Hrm_Mst_Employees Where Gpf_No=? ) And Employee_Status_Id In ('VRS','SAN','DIS','DTH','RES')" +
                		")A Left Outer Join " +
                		"( Select Employee_Id,Gpf_No,(Employee_Name||'.'||Employee_Initial) As Name From Hrm_Mst_Employees Where Gpf_No=? " +
                		")B on A.Employee_Id=B.Employee_Id " +
                		" left outer join (" +
                		" select designation_id as desig,DESIGNATION from hrm_mst_designations" +
                		" )d on d.desig=A.designation_id "); // have to filter gpf by proceedings/settlement validated
                ps.setInt(1,gpf_no);
                ps.setInt(2,gpf_no);
                rs = ps.executeQuery();
				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";
					xml = xml + "<EMPLOYEE_ID>" + rs.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<name>" + rs.getString("name") + "</name>";
					xml = xml + "<design>" + rs.getString("DESIGNATION")
							+ "</design>";
ps.close();
rs.close();
				} else {
					ps = con.prepareStatement("Select a.Employee_Id,Gpf_No,Name,DESIGNATION From " +
                		" (Select Employee_Id, designation_id From Hrm_Emp_Current_Posting Where Employee_Id In( " +
                		"Select Employee_Id From Hrm_Mst_Employees Where Gpf_No=? ) And Employee_Status_Id not In ('VRS','SAN','DIS','DTH','RES')" +
                		")A Left Outer Join " +
                		"( Select Employee_Id,Gpf_No,(Employee_Name||'.'||Employee_Initial) As Name From Hrm_Mst_Employees Where Gpf_No=? " +
                		")B on A.Employee_Id=B.Employee_Id " +
                		" left outer join (" +
                		" select designation_id as desig,DESIGNATION from hrm_mst_designations" +
                		" )d on d.desig=A.designation_id "); // have to filter gpf by proceedings/settlement validated
						                ps.setInt(1,gpf_no);
						                ps.setInt(2,gpf_no);
						                rs = ps.executeQuery();
										if (rs.next()) {
											System.out.println("record exists retired");
											xml = xml + "<flag>working</flag>";
											

										} else {
											System.out.println("record not exists");
											xml = xml + "<flag>noData</flag>";
										}
				ps.close();
				rs.close();
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		}
		
		else if (command.equalsIgnoreCase("view_partial")) {
			int gpf_no;
			System.out.println("view partial  block");

			gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
			xml = "<response><command>view_partial</command>";
			try {
				System.out.println("try block");
				ps = con
						.prepareStatement("select distinct a.gpf_no,a.EMPLOYEE_ID,a.name from (select gpf_no from HRM_GPF_SETTLEMENT_NOTE where gpf_no="
								+ gpf_no
								+ ")b "
								+ "left outer join (select EMPLOYEE_ID,EMPLOYEE_NAME||' '||EMPLOYEE_INITIAL as name,gpf_no from HRM_MST_EMPLOYEES)a on a.gpf_no=b.gpf_no and a.gpf_no="
								+ gpf_no);
				rs = ps.executeQuery();

				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";
					xml = xml + "<EMPLOYEE_ID>" + rs.getInt("EMPLOYEE_ID")
							+ "</EMPLOYEE_ID>";
					xml = xml + "<name>" + rs.getString("name") + "</name>";

				} else {
					System.out.println("record not exists");
					xml = xml + "<flag>noData</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		} else if (command.equalsIgnoreCase("interest")) {
			String fin_year;
			System.out.println("iinterest rate  block");

			fin_year = request.getParameter("fin_year").trim();
			xml = "<response><command>interest</command>";
			try {
				System.out.println("try block");
				ps = con
						.prepareStatement("select INTEREST_RATE from HRM_GPF_MST_INT_RATE where FINANCIAL_YEAR='"
								+ fin_year + "'");
				rs = ps.executeQuery();

				if (rs.next()) {
					System.out.println("record exists");
					xml = xml + "<flag>success</flag>";

				} else {
					System.out.println("record not exists");
					xml = xml + "<flag>noData</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			out.println(xml);
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
