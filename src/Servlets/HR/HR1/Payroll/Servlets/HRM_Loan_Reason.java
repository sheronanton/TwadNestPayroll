package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class HRM_Loan_Reason
 */
public class HRM_Loan_Reason extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HRM_Loan_Reason() {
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
		HttpSession session = request.getSession(false);
		Connection connection = null;
		ResultSet resultSet = null;
		String sql = "";
		response.setContentType("text/xml");
		response.setHeader("Cache-Control","no-cache");
		PrintWriter pw=response.getWriter();
		String updatedby = (String) session.getAttribute("UserId");
		String xml="";
		LoadDriver driver = new LoadDriver();
		connection = driver.getConnection();
		String id = request.getParameter("id");
		String from = request.getParameter("from");
		if(from.equals("list")){
			try {
				List<LoanReasonbean> loan = new ArrayList<LoanReasonbean>();
				LoanReasonbean bean = null;				
				Statement statement = connection.createStatement();				
				sql="select b.loan_reason_code as loan_reason_code, b.loan_reason_desc as loan_reason_desc, a.process_flow_id as process_flow_id from HRM_LNADV_LOAN_REASON_LINK_MST a,HRM_LNADV_LOAN_REASON_MST b,HRM_LNADV_LOANS_MST c where a.LOAN_CODE='"+id+"' and a.loan_code=c.loan_code and a.loan_reason_code=b.loan_reason_code";
				resultSet = statement.executeQuery(sql);				
				xml = "";			
				xml = "<root><response>";			
				while(resultSet.next()){
					bean = new LoanReasonbean();
					bean.setLoanReasonId(resultSet.getString("loan_reason_code"));
					bean.setLoanReasonName(resultSet.getString("loan_reason_desc"));
					loan.add(bean);
					xml+="<LOAN_REASON_CODE_ID>"+resultSet.getString("loan_reason_code")+"</LOAN_REASON_CODE_ID>"
					+"<LOAN_REASON_VALUE>"+resultSet.getString("loan_reason_desc")+"</LOAN_REASON_VALUE>"
					+"<PROCESS_FLOW_ID>"+resultSet.getString("process_flow_id")+"</PROCESS_FLOW_ID>";					
				}
				if(loan.isEmpty()){
					xml = xml + "<flag>failure</flag>";
				}else{
					xml = xml + "<flag>success</flag>";
				}
				xml+="</response>";
				//System.out.println(xml);
				  // pw.write(xml);
				   //pw.flush();
				   //pw.close();
				List<LoanReasonbean> reason = new ArrayList<LoanReasonbean>();
				LoanReasonbean bean1 = null;				
				sql = "select loan_reason_code, loan_reason_desc from HRM_LNADV_LOAN_REASON_MST";
				resultSet = statement.executeQuery(sql);				
				while(resultSet.next()){
					bean1 = new LoanReasonbean();
					bean1.setLoanReasonId(resultSet.getString("loan_reason_code"));
					bean1.setLoanReasonName(resultSet.getString("loan_reason_desc"));
					reason.add(bean1);					
				}				
				Iterator<LoanReasonbean> it = loan.iterator();
				while(it.hasNext()){
					LoanReasonbean element = it.next();
					if(reason.contains(element)){
						reason.remove(element);
					}
					
				}
				xml=xml+"<response>";
				if(!loan.isEmpty()){
					for(LoanReasonbean m: reason){						
							xml+="<LOAN_REASON_CODE_ID>"+m.getLoanReasonId()+"</LOAN_REASON_CODE_ID>"
							+"<LOAN_REASON_VALUE>"+m.getLoanReasonName()+"</LOAN_REASON_VALUE>";											
					}					
				}else{					
					for(LoanReasonbean m: reason){
						xml+="<LOAN_REASON_CODE_ID>"+m.getLoanReasonId()+"</LOAN_REASON_CODE_ID>"
						+"<LOAN_REASON_VALUE>"+m.getLoanReasonName()+"</LOAN_REASON_VALUE>";
					}
				}
				if(reason.isEmpty()){
					xml+="<flag>failure</flag>";
				}else{
					xml = xml + "<flag>success</flag>";
				}
				xml=xml+"</response>";
				xml=xml+"</root>";
				//System.out.println("Loan Length  "+loan.length);		
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<flag>failure</flag>";
				e.printStackTrace();
			}
		   //System.out.println(xml);
		   pw.write(xml);
		   pw.flush();
		   pw.close();
		}
		if(from.equals("first")){
			try {				
				sql="select LOAN_CODE,LOAN_DESC from HRM_LNADV_LOANS_MST";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();
				xml="";
				xml = xml+"<response>";
				while(resultSet.next()){
					xml += "<LOAN_CODE_ID>"+resultSet.getString("LOAN_CODE")+"</LOAN_CODE_ID>"
						+"<LOAN_CODE_DESC>"+resultSet.getString("LOAN_DESC")+"</LOAN_CODE_DESC>";	
				}
				xml = xml+"</response>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//System.out.println(xml);
			   pw.write(xml);
			   pw.flush();
			   pw.close();
		}
		if(from.equalsIgnoreCase("submitt")){
			System.out.println("Check submit");
			xml = "";
			String loanCode = request.getParameter("acc");
			System.out.println("Loan Id "+loanCode);			
			String some = "";
			some = request.getParameter("sele_bnk");
			String subs = "";
			if (some == "0") {
				subs = "nullpass";
			}else{
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);
			}
			xml = "<response><command2>submit</command2>";
			System.out.println("under submit");
			try {
				PreparedStatement psss = null;
				PreparedStatement pss = null;
				psss = connection.prepareStatement("delete from HRM_LNADV_LOAN_REASON_LINK_MST where LOAN_CODE='"+ loanCode+ "' and process_flow_id<>'FR'");
				try{
					psss.executeUpdate();
				}catch (Exception e) {
					e.printStackTrace();
				}
				psss.close();
				connection.commit();
				System.out.println("successfully deleted");
				if (some == "nullpass") {
					System.out.println("no selection");
					xml = xml + "<flag2>success</flag2>";
				}else{
					String[] elements = some.split(",");
					// System.out.println(elements.length);
					for (int j = 0; j < elements.length; j++) {
						String nnn = "";
						nnn = elements[j];
						// System.out.println(nnn);
						int val = 0;

						pss = connection.prepareStatement("select count(LOAN_CODE) as num from HRM_LNADV_LOAN_REASON_LINK_MST where LOAN_CODE='"+ loanCode+ "' and LOAN_REASON_CODE='"+nnn+"'");
						resultSet = pss.executeQuery();						
						while (resultSet.next()) {
							val = resultSet.getInt("num");
							//System.out.println("value" + val);
						}
						if(val == 1){
							System.out.println("already inserted");
						}else{
							psss = connection.prepareStatement("insert into HRM_LNADV_LOAN_REASON_LINK_MST values (?,?,?,clock_timestamp(),'CR')");
							psss.setString(1, loanCode);							
							psss.setString(2, nnn);
							psss.setString(3, updatedby);
							try{
								psss.executeUpdate();
							}catch (SQLException e){
								xml = xml + "<flag2>failure</flag2>";
								e.printStackTrace();
							}
						}
					}

					psss.close();
					connection.commit();
					xml = xml + "<flag2>success</flag2>";

				}

			}catch (Exception e) {
				xml = xml + "<flag2>failure</flag2>";
				e.printStackTrace();
			}
			xml = xml + "</response>";			
			//System.out.println(xml);
			pw.write(xml);
			pw.flush();
			pw.close();
			
		}
		/*if(from.equalsIgnoreCase("responsecode")){
			try {
				xml = "";
				sql="select LOAN_REASON_CODE,LOAN_REASON_DESC from HRM_LNADV_LOAN_REASON_MST";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();
				xml+="<responsetag>";
				while(resultSet.next()){
					xml += "<LOAN_REASON_CODE_ID>"+resultSet.getString("LOAN_REASON_CODE")+"</LOAN_REASON_CODE_ID>"
					+"<LOAN_REASON_CODE_DEC>"+resultSet.getString("LOAN_REASON_DESC")+"</LOAN_REASON_CODE_DEC>";
				}
				xml+="</responsetag>";
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			pw.write(xml);
			pw.flush();
			pw.close();
		}*/
		if(from.equals("validate")){
			xml = "";
			String some = "";
			some = request.getParameter("sele_bnk");			
			String acc = request.getParameter("acc");
			String subs = "";
			PreparedStatement psss = null;
			if (some == "0") {
				subs = "nullpass";
			}else{
				int len = some.length();
				subs = some.substring(0, len - 1);
				System.out.println(subs);

			}			
			xml = "<response><command3>validate</command3>";
			System.out.println("under submit");
			try {				
				if (some == "nullpass") {
					System.out.println("no selection so record deleted");
					xml = xml + "<flag3>success</flag3>";
				} else {
					// System.out.println("my input "+some);
					String[] elements = some.split(",");
					// System.out.println(elements.length);
					int ps = -1;

					for (int j = 0; j < elements.length; j++) {
						String nnn = "";
						nnn = elements[j];
						psss = connection
								.prepareStatement("update HRM_LNADV_LOAN_REASON_LINK_MST set PROCESS_FLOW_ID='FR',updated_by_user_id='"
										+ updatedby
										+ "',updated_date=clock_timestamp() where LOAN_CODE=?");
						psss.setString(1, acc);
						try {
							ps = psss.executeUpdate();
						} catch (SQLException e) {
							xml = xml + "<flag3>failure</flag3>";
							e.printStackTrace();
						}
					}
					System.out.println("ps "+ps);
					if(ps>0){
						xml = xml + "<flag3>success</flag3>";
					}else{
						xml = xml + "<flag3>failure</flag3>";
					}
					

					psss.close();
					connection.commit();

					

				}
			}

			catch (Exception e) {
				xml = xml + "<flag3>failure</flag3>";
				e.printStackTrace();
			}
			xml = xml + "</response>";			
			//System.out.println(xml);
			pw.write(xml);
			pw.flush();
			pw.close();
		}
	}

}