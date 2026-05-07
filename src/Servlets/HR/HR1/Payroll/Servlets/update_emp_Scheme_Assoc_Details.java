package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class update_emp_Scheme_Assoc_Details
 */
public class update_emp_Scheme_Assoc_Details extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update_emp_Scheme_Assoc_Details() {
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

		// TODO Auto-generated method stub	connect();
		try {

			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}
		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");
		String update_user = (String) session.getAttribute("UserId");
		
		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			System.out.println("sql is======>"+e1);
		}
		if(command.equalsIgnoreCase("getvalue"))
		{
			try
			{
			System.out.println("get  servlet");
			
			xml="<response><command>getvalue</command>";
			String scheme_cate=request.getParameter("scheme_cate");	
			int Off_id=Integer.parseInt(request.getParameter("off_id"));
			System.out.println("scheme is ===>"+scheme_cate);
			String sss="SELECT SCH_CODE,SCH_NAME,SCH_CATEGORY_ID FROM PMS_SCH_MASTER WHERE SCH_CATEGORY_ID=? and OFFICE_ID=? and SCH_NAME is not null ";	
			ps=con.prepareStatement(sss);	
			System.out.println("after excution");
			ps.setString(1, scheme_cate);	
			ps.setInt(2, Off_id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				
				
				xml=xml+"<count><SCH_CODE>"+rs.getString("SCH_CODE")+"</SCH_CODE>";
				xml=xml+"<SCH_NAME>"+rs.getString("SCH_NAME")+"</SCH_NAME></count>";
				
				
			}
			
			xml=xml+"<flag>SUCCESS</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println("sql error--->"+e);
			}
			
			
		
		}
		
		if(command.equals("getemployee")){
			System.out.println("welcome to servlet");
			int emp_id=Integer.parseInt(request.getParameter("txtEmployeeid"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="select EMPLOYEE_ID,PAY_BILL_GROUP_ID,PAY_BILL_SUBGROUP_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID="+emp_id+" and ACCOUNTING_FOR_OFFICE_ID="+office;
			
			String sql="SELECT a.employee_id AS employee_id , " +
"  a.EMPLOYEE_NAME " +
"  ||'.' " +
"  || a.EMPLOYEE_INITIAL AS empname, " +
"  a.DESIGNATION         AS DESIGNATION, " +
"  b.DESIGNATION_ID      AS DESIGNATION_ID " +
"FROM VIEW_EMPLOYEE2 a, " +
"  HRM_EMP_CURRENT_POSTING b " +
"WHERE a.EMPLOYEE_ID="+emp_id+" " +
"AND b.employee_id  ="+emp_id+"";
			xml="";
			xml = "<response><command>getEmployee</command>";
			
			int cnt=0;
			try
			{
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				if(rs.next()){
			
			try{
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				if(rs.next()){

					
					xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<DESIGNATION_ID>"+rs.getInt("DESIGNATION_ID")+"</DESIGNATION_ID>";
					
                   xml=xml+"<flag>success</flag></response>";
              
                   
				//	xml=xml+"";
				
				}
				
					
					
					System.out.println(xml);
				
			}
			catch(Exception e){
			System.out.println("Error is here ===>"+e);
			}
				}
				
			}
			catch(Exception e){
				
			}
		}
		
		
		
		if(command.equalsIgnoreCase("getData"))
		{
			try
			{
				xml="<response><command>getData</command>";
				int off_id=Integer.parseInt(request.getParameter("off_id"));									
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));	
				
			String sql=	"SELECT  to_char(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, " +
				"  to_char(TO_DATE,'dd/mm/yyyy') as TO_DATE, " +
				"  SCH_SNO, " +
				"  VEHICLE_NO, " +
				"  REMARKS, " +
				"  EMPLOYEE_CATEGORY, " +
				"  SCHEME_CATEGORY " +
				"FROM HRM_PAY_EMP_SCHEME_LINK_MST " +
				"WHERE EMPLOYEE_ID =?" +
				"AND OFFICE_ID=? ";
			
			ps=con.prepareStatement(sql);
			ps.setInt(1, emp_id);
			ps.setInt(2, off_id);
			rs=ps.executeQuery();
			if(rs.next())
			{
				xml=xml+"<FROM_DATE>"+rs.getString("FROM_DATE")+"</FROM_DATE>";
				xml=xml+"<TO_DATE>"+rs.getString("TO_DATE")+"</TO_DATE>";
				xml=xml+"<SCH_SNO>"+rs.getString("SCH_SNO")+"</SCH_SNO>";
				xml=xml+"<VEHICLE_NO>"+rs.getString("VEHICLE_NO")+"</VEHICLE_NO>";
				xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				xml=xml+"<EMPLOYEE_CATEGORY>"+rs.getString("EMPLOYEE_CATEGORY")+"</EMPLOYEE_CATEGORY>";
				xml=xml+"<SCHEME_CATEGORY>"+rs.getString("SCHEME_CATEGORY")+"</SCHEME_CATEGORY>";
				
				
			}
			xml=xml+"<flag>SUCCESS</flag></response>";
			}
			catch(Exception s)
			{
				System.out.println("error is----->"+s);
			}
		}
		
		if(command.equalsIgnoreCase("Update"))
		{
			try
			{
				System.out.println("inside update");
				xml="<response><command>Update</command>";
				int off_id=Integer.parseInt(request.getParameter("off_id"));									
				int emp_id=Integer.parseInt(request.getParameter("emp_id"));	
				String date_from_date=request.getParameter("date_from_date");								
				String date_to=request.getParameter("date_to");					
				String scheme_cate=request.getParameter("scheme_cate");					
				String Vec_no=request.getParameter("Vec_no");					
				String Remarks=request.getParameter("Remarks");	
				String regs=request.getParameter("reg");
				String Scheme_name=request.getParameter("Scheme_name");
				
				String sql="UPDATE HRM_PAY_EMP_SCHEME_LINK_MST " +
						"SET     FROM_DATE      =  to_date(?,'dd/mm/yyyy')," +
						" TO_DATE      =  to_date(?,'dd/mm/yyyy')," +
						" SCH_SNO            = ?, " +
						" VEHICLE_NO         = ?, " +
						" REMARKS            = ?," +	
						" EMPLOYEE_CATEGORY            = ?," +
						" SCHEME_CATEGORY            = ?" +
						"WHERE EMPLOYEE_ID      = ? " +
						"AND OFFICE_ID          = ?";
				
				ps=con.prepareStatement(sql);
				ps.setString(1,date_from_date );
				ps.setString(2,date_to );
				ps.setString(3,Scheme_name );
				ps.setString(4,Vec_no );
				ps.setString(5,Remarks );
				ps.setString(6,regs );
				ps.setString(7,scheme_cate );
				ps.setInt(8,emp_id );
				ps.setInt(9,off_id );
				ps.executeUpdate();
				xml=xml+"<flag>SUCCESS</flag></response>";
			}
			catch(Exception ss)
			{
				System.out.println("error is---->"+ss);
			}
		}
		System.out.println(xml);
		out.println(xml);
		out.close();
		
	
	}

}
