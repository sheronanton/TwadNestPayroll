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
public class Hrm_LTA_Manual_delete extends HttpServlet {
	private static final long serialVersionUID = 1L;
       String xml="",command="";
       Connection con=null;
       PreparedStatement ps=null;
       ResultSet rs=null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_LTA_Manual_delete() {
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
			//System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");

		
		String userid=(String)session.getAttribute("UserId");
	    //System.out.println("session id is:"+userid);

	    //String updatedby=(String)session.getAttribute("UserId");
	    
		command = request.getParameter("command");
		
		 if(command.equalsIgnoreCase("getemp_details")){
			xml=xml+"<command>getemp_details</command>";
			try
			{
			  int emp_id=Integer.parseInt(request.getParameter("emp_id"));
			
		       String sql="";
		          sql="SELECT A.EMPLOYEE_ID, " +
		        		  "  empname, " +
		        		  "  designation, " +
		        		  "  PROCESS_YEAR, " +
		        		  "  PROCESS_MONTH, " +
		        		  "  LTA_CODE, " +
		        		  "  PAY_ELEMENT_ID, " +
		        		  "  decode(AMOUNT_RECOVERED,null,0,AMOUNT_RECOVERED) as AMOUNT_RECOVERED,REMARKS,PAY_ELEMENT_NAME " +
		        		  "FROM " +
		        		  "  (SELECT DISTINCT EMPLOYEE_ID, " +
		        		  "    PROCESS_YEAR, " +
		        		  "    PROCESS_MONTH, " +
		        		  "    LTA_CODE, " +
		        		  "    PAY_ELEMENT_ID, " +
		        		  "    AMOUNT_RECOVERED,REMARKS " +
		        		  "  FROM HRM_LTA_RECOVERY_TRN " +
		        		  "  WHERE EMPLOYEE_ID           ="+emp_id+" " +
		        		  "  UNION " +
		        		  "  SELECT DISTINCT EMPLOYEE_ID, " +
		        		  "    AC_YEAR as PROCESS_MONTH, " +
		        		  "    AC_MONTH as PROCESS_MONTH, " +
		        		  "    LTA_CODE, " +
		        		  "    PAY_ELEMENT_ID, " +
		        		  "    AMOUNT_RECOVERED,REMARKS " +
		        		  "  FROM HRM_LTA_RECOVERY_OTHERS " +
		        		  "  WHERE EMPLOYEE_ID           ="+emp_id+" " +
		        		  "  )A " +
		        		  "LEFT OUTER JOIN " +
		        		  "  (SELECT employee_id, " +
		        		  "    employee_name " +
		        		  "    || '.' " +
		        		  "    || employee_initial AS empname, " +
		        		  "    designation " +
		        		  "  FROM view_employee2 " +
		        		  "  )b " +
		        		  "ON a.employee_id=b.employee_id " +
		                  "LEFT OUTER JOIN " +
					      "  (SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME FROM hrm_pay_elements_mst " +
					      "  )C " +
					      "ON A.PAY_ELEMENT_ID=C.PAY_ELEMENT_ID order by  PROCESS_YEAR,PROCESS_MONTH";
	
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next())
			{
	
				xml=xml+"<count><EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
				xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
				xml=xml+"<PROCESS_YEAR>"+rs.getInt("PROCESS_YEAR")+"</PROCESS_YEAR>";
				xml=xml+"<PROCESS_MONTH>"+rs.getInt("PROCESS_MONTH")+"</PROCESS_MONTH>";
				xml=xml+"<LTA_CODE>"+rs.getString("LTA_CODE")+"</LTA_CODE>";
				xml=xml+"<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
				xml=xml+"<PAY_ELEMENT_NAME>"+rs.getString("PAY_ELEMENT_NAME")+"</PAY_ELEMENT_NAME>";
				xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				xml=xml+"<AMOUNT_RECOVERED>"+rs.getInt("AMOUNT_RECOVERED")+"</AMOUNT_RECOVERED></count>";
				
				
			}
			xml=xml+"<flag>success</flag>";
			}
			catch(Exception e){
				System.out.println(e);
				xml=xml+"<flag>failure</flag>";
			}
		}
		
		 if(command.equalsIgnoreCase("Delete"))
		 {
			 xml=xml+"<command>Delete</command>";
			 try
			 {
				 
				 int emp_id=Integer.parseInt(request.getParameter("emp_id"));
				 int pro_Year=Integer.parseInt(request.getParameter("pro_Year"));
				 int ProMonth=Integer.parseInt(request.getParameter("ProMonth"));
				 String ltaCode=request.getParameter("ltaCode");
				 String elementID=request.getParameter("elementID");
				 int journal_amt=Integer.parseInt(request.getParameter("journal_amt"));
				 
				 System.out.println("emp_id----->"+emp_id);
				 System.out.println("pro_Year----->"+pro_Year);
				 System.out.println("ProMonth----->"+ProMonth);
				 System.out.println("ltaCode----->"+ltaCode);
				 System.out.println("elementID----->"+elementID);
				 System.out.println("journal_amt----->"+journal_amt);
				 
				 String sql="";
				 int total=0;
				    int i=0;
				    sql= " SELECT COUNT(*)  as tot " +
				    		"FROM HRM_LTA_RECOVERY_OTHERS " +
				    		"WHERE EMPLOYEE_ID   ="+emp_id+" " +
				    		"AND AC_YEAR         ="+pro_Year+" " +
				    		"AND AC_MONTH        ="+ProMonth+" " +
				    		"AND LTA_CODE        ='"+ltaCode+"' " +
				    		"AND pay_element_id  ='"+elementID+"' " +
				    		"AND AMOUNT_RECOVERED= "+journal_amt+" " ;
				    System.out.println("s------>"+sql);
				    
				    ps=con.prepareStatement(sql);
					rs=ps.executeQuery();
					if(rs.next())
					{
						 i++;
						 total=rs.getInt("tot");
					}
				 
				    if(total>0)
				    {
				    	System.out.println("inside");
					    String ss="";
					 
					    ss=" DELETE " +
							   "FROM HRM_LTA_RECOVERY_OTHERS " +
							   "WHERE EMPLOYEE_ID   ="+emp_id+" " +
							   "AND AC_YEAR         ="+pro_Year+" " +
							   "AND AC_MONTH         ="+ProMonth+" " +
							   "AND LTA_CODE        ='"+ltaCode+"' " +
							   "AND PAY_ELEMENT_ID  ='"+elementID+"' " +
							   "AND AMOUNT_RECOVERED = "+journal_amt+" " ;
					   ps=con.prepareStatement(ss);
					   ps.executeUpdate();
					   xml=xml+"<flag>success</flag>";	

				 }
				    else
				    {
						 int j=0;
						 String sqls="SELECT COUNT(*) " +
								 "FROM HRM_LTA_RECOVERY_TRN " +
								 "WHERE EMPLOYEE_ID   ="+emp_id+" " +
								 "AND PROCESS_YEAR         ="+pro_Year+" " +
								 "AND PROCESS_MONTH        ="+ProMonth+" " +
								 "AND LTA_CODE        ='"+ltaCode+"' " +
								 "AND pay_element_id   ='"+elementID+"' " +
								 "AND AMOUNT_RECOVERED=  "+journal_amt+" " ;
						  System.out.println("f------>"+sqls);
						    ps=con.prepareStatement(sqls);
							rs=ps.executeQuery();
						    if(rs.next())
							{
								 j++;
							}
						     if(j>0)
						     {
						    	 System.out.println("inside JJJJ");
						    	 String del_sql="";
						    	 del_sql= " DELETE " +
										   "FROM HRM_LTA_RECOVERY_TRN " +
										   "WHERE EMPLOYEE_ID   ="+emp_id+" " +
										   "AND PROCESS_YEAR         ="+pro_Year+" " +
										   "AND PROCESS_MONTH         ="+ProMonth+" " +
										   "AND LTA_CODE        ='"+ltaCode+"' " +
										   "AND PAY_ELEMENT_ID  ='"+elementID+"' " +
										   "AND AMOUNT_RECOVERED = "+journal_amt+" " ;
								   ps=con.prepareStatement(del_sql);
								   ps.executeUpdate();
								   xml=xml+"<flag>success</flag>";	
						     }
					  }
			 }
			 catch(Exception es)
			 
			 {
				 xml=xml+"<flag>failure</flag>";	
				 System.out.println("Error-->"+es);
			 }
			 
		 }
		 
		 
		 
		xml=xml+"</response>";
		System.out.println(xml);
		out.println(xml);
		out.close();
		
	}

}
