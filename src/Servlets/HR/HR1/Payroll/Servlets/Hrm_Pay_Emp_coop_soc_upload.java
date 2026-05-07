package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class Hrm_Pay_Bill_Process_Validation
 */
public class Hrm_Pay_Emp_coop_soc_upload extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	String xml="";
	String [] emp_id;
	String [] pay_val;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  /** Session Checking */               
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
        Connection con=null;
        ResultSet rs=null;
        PreparedStatement ps=null;
        PreparedStatement ps1=null;
        ResultSet rs1=null;
        ResultSet rs2=null,rs3=null;
        PreparedStatement ps2=null,ps3=null;
        String[] empids,reasonforexclude;
        String sql;
      
      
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
        xml="<response>";
        
        int cnt=0;
       String command =request.getParameter("command");
       if(command.equalsIgnoreCase("getEmployee"))
       {
    	   cnt=0;
    	   xml=xml+"<command>getEmployee</command>";
    	   try
    	   {
    	   int pro_id =Integer.parseInt(request.getParameter("process_id"));
    	   ps=null;
    	    sql="";
    	   sql="SELECT mst.employee_id AS employee_id, " +
    	   "  employee_name , " +
    	   "  designation , " +
    	   "  list_seq_no , " +
    	   "  pay_element_value, " +
    	   "  society_name " +
    	   "FROM " +
    	   "  (SELECT employee_id, " +
    	   "    pay_element_value " +
    	   "  FROM HRM_PAY_EMP_COOP_SOC_DATA " +
    	   "  WHERE salary_process_id="+pro_id+" " +
    	   "  )mst " +
    	   "LEFT OUTER JOIN " +
    	   "  (SELECT EMPLOYEE_ID , " +
    	   "    EMPLOYEE_NAME " +
    	   "    || '.' " +
    	   "    || EMPLOYEE_INITIAL AS employee_name , " +
    	   "    DESIGNATION , " +
    	   "    LIST_SEQ_NO " +
    	   "  FROM VIEW_EMPLOYEE2 " +
    	   "  ) emp " +
    	   "ON emp.employee_id = mst.employee_id " +
    	   "LEFT OUTER JOIN " +
    	   "  (SELECT employee_id, " +
    	   "    society_id, " +
    	   "    society_name " +
    	   "  FROM " +
    	   "    (SELECT employee_id,coop_society_id FROM hrm_pay_society_emp_link " +
    	   "    )emp " +
    	   "  LEFT OUTER JOIN " +
    	   "    ( SELECT society_id,society_name FROM hrm_pay_society_list_view " +
    	   "    )soc_view " +
    	   "  ON emp.coop_society_id=soc_view.society_id " +
    	   "  ORDER BY society_id, " +
    	   "    employee_id " +
    	   "  )society ON mst.employee_id=society.employee_id " +
    	   "ORDER BY society_name, " +
    	   "  employee_id" ;
    	   ps=con.prepareStatement(sql);
    	   rs=ps.executeQuery();
    	   while(rs.next())
    	   {
    		   xml=xml+"<count>";
    		   xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";
    		   xml=xml+"<employee_name>"+rs.getString("employee_name")+"</employee_name>";
    		   xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
    		   xml=xml+"<society_name>"+rs.getString("society_name")+"</society_name>";
    		   xml=xml+"<pay_element_value>"+rs.getInt("pay_element_value")+"</pay_element_value>";
    		   xml=xml+"</count>";
    		   cnt++;
    	   }
    	   
    	   if(cnt>0)
    		   xml=xml+"<flag>success</flag>";
    	   else
    		   xml=xml+"<flag>nodata</flag>";
    	   
    	   }
    	   catch(Exception e)
    	   {
    		   xml=xml+"<flag>nodata</flag>";
    		   System.out.println("ERROR in getEmployee : "+e);
    	   }
    	   
       }
       else if(command.equalsIgnoreCase("update"))
       {
    	   xml=xml+"<command>update</command>";
    	   try
    	   {
    	   int cmbAcc_UnitCode =Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
    	   int cmbOffice_code =Integer.parseInt(request.getParameter("cmbOffice_code"));
    	   String pay_group_id =request.getParameter("pay_group_id");
    	   int syear =Integer.parseInt(request.getParameter("syear"));
    	   int smonth =Integer.parseInt(request.getParameter("smonth"));
    	   int pro_id =Integer.parseInt(request.getParameter("pay_process_id"));
    	   emp_id=request.getParameterValues("employee_id");
    	   pay_val=request.getParameterValues("pay_value");
    	   cnt=0;
    	   for(int p=0;p<emp_id.length;p++)
    	   {
    	   
    	   String subgroup="";
    	   String flag="";
    	   String sql2="";
    	   sql2="SELECT pay_bill_subgroup_id, " +
    	   "  	case when PAY_ELEMENT_ID is null then 'N' \n"
    	   + "		   when PAY_ELEMENT_ID = 'D53' then 'Y'\n"
    	   + "	 end as FLAG "	 +
    	   "FROM " +
    	   "  (SELECT pay_bill_subgroup_id, " +
    	   "    employee_id " +
    	   "  FROM hrm_pay_bill_group_emp_link " +
    	   "  WHERE employee_id="+Integer.parseInt(emp_id[p])+" " +
    	   "  )mst " +
    	   "LEFT OUTER JOIN " +
    	   "  (SELECT PAY_ELEMENT_ID , " +
    	   "    employee_id " +
    	   "  FROM hrm_pay_emp_recovery_trn " +
    	   "  WHERE salary_process_id="+pro_id+" " +
    	   "  AND pay_element_id     ='D53' " +
    	   "  )emp " +
    	   "ON emp.employee_id=mst.employee_id";
    	   ps=con.prepareStatement(sql2);
    	   rs=ps.executeQuery();
    	   if(rs.next())
    	   {
    		   subgroup=rs.getString("pay_bill_subgroup_id");
    		   flag=rs.getString("flag");
    	   }
    	   
    	   if(flag.equalsIgnoreCase("N"))
    	   {
    		   ps=null;
    	    sql="";
    	    sql="INSERT " +
    	    "INTO HRM_PAY_EMP_RECOVERY_TRN " +
    	    "  ( " +
    	    "    ACCOUNTING_UNIT_ID, " +
    	    "    ACCOUNTING_FOR_OFFICE_ID, " +
    	    "    SALARY_YEAR, " +
    	    "    SALARY_MONTH, " +
    	    "    SALARY_PROCESS_ID, " +
    	    "    PAY_BILL_GROUP_ID, " +
    	    "    PAY_BILL_SUBGROUP_ID, " +
    	    "    EMPLOYEE_ID, " +
    	    "    PAY_ELEMENT_ID, " +
    	    "    AMT_TOBE_RECOVD_DUR_MONTH, " +
    	    "    AMT_RECOVD_DUR_MONTH, " +
    	    "    UPDATED_BY_USER_ID, " +
    	    "    UPDATED_DATE, " +
    	    "    PROCESS_FLOW_ID, " +
    	    "    IS_RECOVERY_EFFECTED " +
    	    "  ) " +
    	    "  values " +
    	    "  ( " +
    	    "    ?::numeric, " +
    	    "    ?::numeric, " +
    	    "    ?::numeric, " +
    	    "    ?::numeric, " +
    	    "    ?::numeric, " +
    	    "    ?::varchar, " +
    	    "    ?::varchar, " +
    	    "    ?::numeric, " +
    	    "    ?::varchar, " +
    	    "    ?::numeric, " +
    	    "    ?::numeric, " +
    	    "    ?::varchar, " +
    	    "    clock_timestamp(), " +
    	    "    ?::varchar, " +
    	    "    ?::varchar " +
    	    "  )";
    	    ps=con.prepareStatement(sql);
    	    ps.setInt(1, cmbAcc_UnitCode);
    	    ps.setInt(2, cmbOffice_code);
    	    ps.setInt(3, syear);
    	    ps.setInt(4, smonth);
    	    ps.setInt(5, pro_id);
    	    ps.setString(6, pay_group_id);
    	    ps.setString(7, subgroup);
    	    ps.setInt(8, Integer.parseInt(emp_id[p]));
    	    ps.setString(9, "D53");
    	    ps.setInt(10, Integer.parseInt(pay_val[p]));
    	    ps.setInt(11, Integer.parseInt(pay_val[p]));
    	    ps.setString(12, updatedby);
    	    ps.setString(13, "CR");
    	    ps.setString(14, "Y");
    	    ps.executeUpdate();
    	    
    	   }
    	   else
    	   {
    		   String sql3="";
    		   sql3="update hrm_pay_emp_recovery_trn set amt_recovd_dur_month=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp() ,PROCESS_FLOW_ID='CR',IS_RECOVERY_EFFECTED='Y'    where salary_process_id=? and pay_element_id='D53' and employee_id=?";
    		   ps2=con.prepareStatement(sql3);
    		   ps2.setInt(1, Integer.parseInt(pay_val[p]));
    		   ps2.setString(2, updatedby);
    		   ps2.setInt(3, pro_id);
    		   ps2.setInt(4, Integer.parseInt(emp_id[p]));
    		   ps2.executeUpdate();
    	   }
    	   cnt++;
    	   }
    	   if(cnt>0)
    		   xml=xml+"<flag>success</flag>";
    	   else
    		   xml=xml+"<flag>nodata</flag>";
    	   }
    	   catch(Exception e)
    	   {
    		   xml=xml+"<flag>nodata</flag>";
    		   System.out.println("ERROR in INSERT : "+e);
    	   }
    	   
       }
       xml=xml+"</response>";
       System.out.println(xml);
       out.println(xml);
                           
	}

	        
	        }