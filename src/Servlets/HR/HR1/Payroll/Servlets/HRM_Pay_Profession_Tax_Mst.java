package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class HRM_Pay_Profession_Tax_Mst
 */
public class HRM_Pay_Profession_Tax_Mst extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HRM_Pay_Profession_Tax_Mst() {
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
		response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();
        String strCommand = "";         
        String xml="";        
        response.setHeader("Cache-Control","no-cache");
        HttpSession session=request.getSession(false);
        String userid=(String)session.getAttribute("UserId");
        try{            
            if(session==null){
                //System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
               return;
            }
            //System.out.println(session);                
        }catch(Exception e){
           System.out.println("Redirect Error :"+e);
        }
        try{
          strCommand = request.getParameter("command");
          //System.out.println("command "+strCommand);
        }catch(Exception e){
          e.printStackTrace();
        }
        try{
   		}catch (Exception e){
   			if(strCommand.equalsIgnoreCase("loadleavereqid")){
   				xml="Database Service not Available";
   			}else{
   				xml="<response><status>success</status><value>databaseError</value></response>";
   			}
   			/*pw.write(xml);
   			pw.flush();
   			pw.close();	*/
   			System.out.println("databse connection error");
   			return;
		}
   		if(strCommand.equalsIgnoreCase("accoffid")){
   			int accountId = Integer.parseInt(request.getParameter("accountId"));
   			xml="";
   			try {
   				PayProfessionImpl pay = new PayProfessionImpl();
   				xml = pay.accountOffice(accountId);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><command>fail</command><status>fail</status></response>";
				e.printStackTrace();
			}				
   		}
   		if(strCommand.equalsIgnoreCase("Get")){
   			int accountId = Integer.parseInt(request.getParameter("accountId"));
   			int accountOffice = Integer.parseInt(request.getParameter("accountOffice"));
   			xml="";   			
   			try {
   				PayProfessionImpl load = new PayProfessionImpl();
				xml = load.viewExistingDetails(accountId, accountOffice);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}			
   		}
   		if(strCommand.equalsIgnoreCase("Add")){
   			CommonModel common = new CommonModel();
   			xml = "";
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int startSalary = Integer.parseInt(request.getParameter("startPay"));
   			int endSalary= Integer.parseInt(request.getParameter("endPay"));
   			int taxAmount = Integer.parseInt(request.getParameter("professionTaxAvail"));   			
   			int accountId = Integer.parseInt(request.getParameter("accountUnit"));
   			int accountOffice = Integer.parseInt(request.getParameter("accountingOffice")); 
   			java.sql.Date effectiveFrom = common.date_convertion(request.getParameter("dateEffectiveFrom"));
   			String remarks = request.getParameter("remarks");
   			try {
   				PayProfessionImpl pay = new PayProfessionImpl();
				xml = pay.addPayTax(officeId,startSalary,endSalary,taxAmount,effectiveFrom,accountId,accountOffice,userid,remarks);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("edit")){
   			int accountOfficeId = Integer.parseInt(request.getParameter("officeId"));
   			int paySlNo = Integer.parseInt(request.getParameter("pay_range"));
   			xml = "";   			
   			try {
   				PayProfessionImpl pay = new PayProfessionImpl();
				xml = pay.editPayTax(accountOfficeId, paySlNo);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("Update")){
   			CommonModel common = new CommonModel();
   			xml = "";
   			int officeId = Integer.parseInt(request.getParameter("officeId"));
   			int startSalary = Integer.parseInt(request.getParameter("startPay"));
   			int endSalary= Integer.parseInt(request.getParameter("endPay"));
   			int taxAmount = Integer.parseInt(request.getParameter("professionTaxAvail"));   			
   			int accountId = Integer.parseInt(request.getParameter("accountUnit"));
   			int accountOffice = Integer.parseInt(request.getParameter("accountingOffice")); 
   			java.sql.Date effectiveFrom = common.date_convertion(request.getParameter("dateEffectiveFrom"));
   			int payNo = Integer.parseInt(request.getParameter("payNo"));
   			String check = request.getParameter("check");
   			String remarks = request.getParameter("remarks");
   			try {
   				PayProfessionImpl pay = new PayProfessionImpl();
				xml = pay.updatePayTax(officeId, startSalary, endSalary, taxAmount, effectiveFrom, accountId, accountOffice, userid, payNo, check, remarks);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("delete")){
   			xml = "";
   			int accountOffice = Integer.parseInt(request.getParameter("accountingOffice"));  			
   			int payNo = Integer.parseInt(request.getParameter("payNo"));
   			try {
				PayProfessionImpl pay = new PayProfessionImpl();
				xml = pay.deletePayTax(accountOffice, payNo);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml="<response><status>fail</status></response>";
				e.printStackTrace();
			}
   		}   		
   		pw.write(xml);
		pw.flush();
		pw.close();
	}

}
