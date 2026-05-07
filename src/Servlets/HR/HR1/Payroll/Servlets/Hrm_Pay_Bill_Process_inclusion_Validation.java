package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class Hrm_Pay_Bill_Process_inclusion_Validation
 */
public class Hrm_Pay_Bill_Process_inclusion_Validation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
       String xml="",command="";
       Connection con=null;
       ResultSet rs=null;
       PreparedStatement ps=null;
       
       ResultSet rs2=null,rs3=null,res=null;
       PreparedStatement ps2=null,ps3=null;
       String[] empids,reasonforexclude;
       String sql;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_Pay_Bill_Process_inclusion_Validation() {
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
		 try
	        {
	            HttpSession session=request.getSession(false);
	            if(session==null)
	            {
	                System.out.println(request.getContextPath()+"/index.jsp");
	                response.sendRedirect(request.getContextPath()+"/index.jsp");
	                return;
	            }
	            System.out.println(session);
	                
	        }catch(Exception e)
	        {
	        System.out.println("Redirect Error :"+e);
	        }
	        
	      
	        
	        /** Variables Declaration */
	       
	      
	      
	        /** Database Connection */
	           try {
	        		LoadDriver driver = new LoadDriver();
	    			con=driver.getConnection();
	    			CommonModel cm=new CommonModel();
	               }
	               catch(Exception e)
	               {
	                   System.out.println("Exception in opening connection :"+e);                      
	               }
	               
	   	        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
	   	        java.util.Date date= new java.util.Date();
	   	        String dateString= dateFormat.format(date);
	     
	   			
	   			java.sql.Timestamp ts=null;
	   				try {
	   					ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
	   				} catch (ParseException e1) {
	   					
	   					e1.printStackTrace();
	   				}
	   			
	   			
	   			
	   			HttpSession session = request.getSession(false);
	   			
	   		
	   			String updatedby = (String) session.getAttribute("UserId");    
	               
	        
	        /** Set Content Type */
	        response.setContentType(CONTENT_TYPE);
	        response.setHeader("Cache-Control","no-cache");
	        PrintWriter out = response.getWriter();
			xml="";
			xml="<response>";
			String command=request.getParameter("command");
	        if(command.equalsIgnoreCase("getEmployee")){
				System.out.println("Enter into getEmployee");
				xml=xml+"<command>getEmployee</command>";
				int unit_id=Integer.parseInt(request.getParameter("unit_code"));
				
				int off_id=Integer.parseInt(request.getParameter("off_id"));
				
				String group_id=request.getParameter("group_id");
			
				String pay_subgroup_id=request.getParameter("pay_subgroup_id");
				
				int processid=Integer.parseInt(request.getParameter("pro_id"));				
				int year=Integer.parseInt(request.getParameter("year"));	
				int month=Integer.parseInt(request.getParameter("month"));	
				
			 	
				try{
					ps=null;
				ps=con.prepareStatement("SELECT emp.EMPLOYEE_ID, " +
						"  emp_name, " +
						"  DESIGNATION " +
						"FROM ( " +
						"  (SELECT EMPLOYEE_ID " +
						"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
						"  WHERE ACCOUNTING_UNIT_ID    =? " +
						"  AND ACCOUNTING_FOR_OFFICE_ID=? " +
						"  AND PAY_BILL_GROUP_ID       =? " +
						"  AND PAY_BILL_SUB_GROUP_ID   =? " +
						"  AND PAY_PROCESS_YEAR        =? " +
						"  AND PAY_PROCESS_MONTH       =? " +
						"  AND PAY_PROCESS_ID          =? " +
						"  AND PROCESS_FLOW_ID        !='FR' " +
						"  )emp " +
						"JOIN " +
						"  (SELECT employee_id AS emp_id, " +
						"    employee_prefix " +
						"    ||' ' " +
						"    ||employee_initial " +
						"    ||'.' " +
						"    ||employee_name AS emp_name " +
						"  FROM hrm_mst_employees " +
						"  ) ename " +
						"ON emp.EMPLOYEE_ID=ename.emp_id " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
						"  )d_id " +
						"ON emp.EMPLOYEE_ID=d_id.EMPLOYEE_ID " +
						"JOIN " +
						"  (SELECT EMPLOYEE_ID,BASIC_PAY FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						"  )basic " +
						"ON basic.EMPLOYEE_ID=emp.EMPLOYEE_ID " +
						"JOIN " +
						"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
						"  )des " +
						"ON d_id.DESIGNATION_ID=des.DESIGNATION_ID ) " +
						"ORDER BY EMPLOYEE_ID");
				ps.setInt(1,unit_id );
				ps.setInt(2,off_id );
				ps.setString(3,group_id );
				ps.setString(4,pay_subgroup_id );
				ps.setInt(5,year );
				ps.setInt(6,month );
				ps.setInt(7,processid );
				res=ps.executeQuery();
				int cnt=0;
				while(res.next()){
					xml=xml+"<count>";
					xml=xml+"<EMPLOYEE_ID>"+res.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
					xml=xml+"<emp_name>"+res.getString("emp_name")+"</emp_name>";
					xml=xml+"<DESIGNATION>"+res.getString("DESIGNATION")+"</DESIGNATION>";		
					xml=xml+"</count>";
					cnt++;
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";	
				}
				catch(Exception e){
					System.out.println(e);
					xml=xml+"<flag>failure</flag>";
				}
		
		}
	        if(command.equalsIgnoreCase("validate")){
			
				xml=xml+"<command>validate</command>";
				int unit_id=Integer.parseInt(request.getParameter("unit_code"));
				
				int off_id=Integer.parseInt(request.getParameter("off_id"));
				
				String group_id=request.getParameter("group_id");
			
				String pay_subgroup_id=request.getParameter("pay_subgroup_id");
				
				int processid=Integer.parseInt(request.getParameter("pro_id"));				
				int year=Integer.parseInt(request.getParameter("year"));	
				int month=Integer.parseInt(request.getParameter("month"));	
				System.out.println("Enter into validate");
			 	
				try{
					ps=null;
					String sql="UPDATE HRM_PAY_REG_BILL_PROC_INCLSN " +
					"SET PROCESS_FLOW_ID         =? " +
					"WHERE ACCOUNTING_UNIT_ID    =? " +
					"AND ACCOUNTING_FOR_OFFICE_ID=? " +
					"AND PAY_BILL_GROUP_ID       =? " +
					"AND PAY_BILL_SUB_GROUP_ID   =? " +
					"AND PAY_PROCESS_YEAR        =? " +
					"AND PAY_PROCESS_MONTH       =? " +
					"AND PAY_PROCESS_ID          =? " +
					"AND PROCESS_FLOW_ID          !='FR'"   ;
					System.out.println(sql);
				ps=con.prepareStatement(sql);
				ps.setString(1,"FR" );
				ps.setInt(2,unit_id );
				ps.setInt(3,off_id );
				ps.setString(4,group_id );
				ps.setString(5,pay_subgroup_id );
				ps.setInt(6,year );
				ps.setInt(7,month );
				ps.setInt(8,processid );
				
				int cnt=0;
				cnt=ps.executeUpdate();
				System.out.println("fnish  validate");
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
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
