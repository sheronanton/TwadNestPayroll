package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.lang.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class Hrm_Pay_adhoc_bills_trn extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	

	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		int empid = 0;
		
		command = request.getParameter("command");
		
		HttpSession session = request.getSession(false);
	
		String updatedby = (String) session.getAttribute("UserId");

		String [] employee_id; 	String [] ecs_bill_date; 	String [] desig_id;
		String [] office_id; 		String [] ecs_bill_type_id; 			String [] ecs_amt;
		String [] remarks;
		 DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
		    java.util.Date date= new java.util.Date();
		    String dateString= dateFormat.format(date);
		java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		 if(command.equalsIgnoreCase("getemployee")){
			 try
			 {
					xml="<response><command>getemployee</command>";
			int emp_id=Integer.parseInt(request.getParameter("employee"));
			int office=Integer.parseInt(request.getParameter("office"));
			String sql1="SELECT A.EMPLOYEE_ID AS EMPID, " +
					"  EMPLOYEE_NAME      AS empname , " +
					"  DESIGNATION,office_name " +
					"FROM " +
					"  (SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUBGROUP_ID,ACCOUNTING_FOR_OFFICE_ID " +
					"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"  WHERE EMPLOYEE_ID           ="+emp_id+" " +
					"  AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
					"  UNION " +
					"  SELECT EMPLOYEE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_BILL_SUB_GROUP_ID,0 as ACCOUNTING_FOR_OFFICE_ID " +
					"  FROM HRM_PAY_DETACHED_EMP_MST " +
					"  WHERE DETACHMENT_ID= " +
					"    (SELECT MAX(DETACHMENT_ID) " +
					"    FROM HRM_PAY_DETACHED_EMP_MST " +
					"    WHERE EMPLOYEE_ID="+emp_id+" " +
					"    ) " +
					"  AND OFFICE_ID="+office+" " +
					"  )A " +
					"JOIN " +
					"  (SELECT EMPLOYEE_ID, " +
					"    EMPLOYEE_NAME " +
					"    || ' . ' " +
					"    || EMPLOYEE_INITIAL AS EMPLOYEE_NAME, " +
					"    DESIGNATION " +
					"  FROM VIEW_EMPLOYEE2 " +
					"  )B " +
					" ON B.EMPLOYEE_ID=A.EMPLOYEE_ID" +
					 "  left outer join " +
					 "(SELECT office_id,office_name FROM com_mst_offices " +
					 " )C ON A.ACCOUNTING_FOR_OFFICE_ID=c.office_id ";
			
			
				ps=con.prepareStatement(sql1);
				rs=ps.executeQuery();
				int cnt=0;
				if(rs.next()){
			
			
			

					
					xml=xml+"<employee_id>"+rs.getInt("EMPID")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";
					xml=xml+"<office_name>"+rs.getString("office_name")+"</office_name>";
					
					cnt++;
				
				}
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
					else
						xml=xml+"<flag>failure</flag>";
					
					xml=xml+"</response>";
					
					System.out.println(xml);
				
			}
			catch(Exception e){
			System.out.println("Error--->"+e);
			}
				
			
		}
		if(command.equalsIgnoreCase("addvalues"))
		{
			int desig=0;
			int off_id=0;
			String emp_grade="";
			xml="<response><command>addvalues</command>";
			 employee_id =request.getParameterValues("employee_id");
			 ecs_bill_date =request.getParameterValues("ecs_trans_dt");
			 ecs_bill_type_id =request.getParameterValues("adhoc_bill_id");
			 ecs_amt=request.getParameterValues("ecs_amt");
			 remarks=request.getParameterValues("remarks");
			 System.out.println("employee_id"+employee_id);
			
			
			 try
      	   {
				 
       		 for(int j=0;j<employee_id.length;j++)
       		 {
    		 
      		String    sql="DELETE FROM HRM_PAY_ADHOC_BILL_TRN WHERE  ECS_TRANS_DATE=to_date('"+ecs_bill_date[j]+"','dd/mm/yyyy')";
               ps=con.prepareStatement(sql);
      		  // ps.setInt(1,Integer.parseInt(emp_id[j]));
               ps.executeQuery();
       		 }
      	   }
      	   catch(Exception es)
      	   {
      		   System.out.println("error is===>"+es);
      		   
      	   }
			
			
			
			 try
      	   {
				
				 
       		 for(int j=0;j<employee_id.length;j++)
       		 {
    		 
      		 String  sql="SELECT A.employee_id, " +
      				"  designation_id, " +
      				"  office_id,OFFICE_GRADE from " +
      				"  (SELECT EMPLOYEE_ID, " +
      				"    PAY_BILL_GROUP_ID, " +
      				"    PAY_BILL_SUBGROUP_ID, " +
      				"    ACCOUNTING_FOR_OFFICE_ID " +
      				"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
      				"  WHERE EMPLOYEE_ID in ("+employee_id[j]+") " +
      				"  )A " +
      				"JOIN " +
      				"  ( SELECT employee_id,designation_id,office_id,OFFICE_GRADE FROM hrm_emp_current_posting " +
      				"  )B " +
      				"ON A.employee_id=B.employee_id";
      		 System.out.println(sql);
               ps=con.prepareStatement(sql);
      		  // ps.setInt(1,Integer.parseInt(emp_id[j]));
               rs=ps.executeQuery();
               while(rs.next())
               {
            	   desig=rs.getInt("designation_id");
            	   off_id=rs.getInt("office_id");
            	   emp_grade=rs.getString("OFFICE_GRADE");
               }
               
               
               String ss="INSERT " +
            		   "INTO HRM_PAY_ADHOC_BILL_TRN " +
            		   "  ( " +
            		   "    ECS_TRANS_DATE, " +
            		   "    EMPLOYEE_ID, " +
            		   "    DESIGNATION_ID, " +
            		   "    OFFICE_ID, " +
            		   "    ADHOC_BILL_TYPE_ID, " +
            		   "    ECS_AMOUNT, " +
            		   "    REMARKS, " +
            		   "    UPDATED_BY_USER_ID, " +
            		   "    UPDATED_DATE, " +
            		   "    PROCESS_FLOW_ID, " +
            		   "    EMPLOYEE_GRADE " +
            		   "  ) " +
            		   "  VALUES " +
            		   "  ( " +
            		   "    to_date(?,'dd/mm/yyyy'), " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ?, " +
            		   "    ? " +
            		   "  )";
                     ps=con.prepareStatement(ss);
                     ps.setString(1, ecs_bill_date[j]);
                     ps.setInt(2, Integer.parseInt(employee_id[j]));
                     ps.setInt(3, desig);
                     ps.setInt(4, off_id);
                     ps.setInt(5, Integer.parseInt(ecs_bill_type_id[j]));
                     ps.setInt(6, Integer.parseInt(ecs_amt[j]));
                     ps.setString(7, remarks[j]);
                     ps.setString(8, updatedby);
                     ps.setTimestamp(9, ts);
                     ps.setString(10, "CR");
                     ps.setString(11, emp_grade);
                    ps.executeUpdate();
                    
                    xml=xml+"<flag>success</flag>";
       		 }
       		
      	   }
      	   catch(Exception es)
      	   {
      		   System.out.println("error is===>"+es);
      		 xml=xml+"<flag>error</flag>";
      	   }
			 xml=xml+"</response>";
		}
		if(command.equalsIgnoreCase("getdetails"))
		{
			xml="<response><command>getdetails</command>";
			String ecs_trs_dt=request.getParameter("ecs_trs_dt");
					
			try
			{
				String sql=" SELECT ECS_TRANS_DATE, " +
						"  EMPLOYEE_ID, " +
						"  DESIGNATION_ID, " +
						"  OFFICE_ID, " +
						"  A.ADHOC_BILL_TYPE_ID, " +
						"  ADHOC_BILL_TYPE_DESC, " +
						"  ECS_AMOUNT, " +
						"  decode(REMARKS,null,' ',REMARKS) as REMARKS, " +
						"  PROCESS_FLOW_ID, " +
						"  EMPLOYEE_GRADE " +
						"FROM " +
						"  (SELECT TO_CHAR(ECS_TRANS_DATE,'dd/mm/yyyy') AS ECS_TRANS_DATE, " +
						"    EMPLOYEE_ID, " +
						"    DESIGNATION_ID, " +
						"    OFFICE_ID, " +
						"    trim(ADHOC_BILL_TYPE_ID) AS ADHOC_BILL_TYPE_ID, " +
						"    ECS_AMOUNT, " +
						"    REMARKS, " +
						"    PROCESS_FLOW_ID, " +
						"    EMPLOYEE_GRADE " +
						"  FROM HRM_PAY_ADHOC_BILL_TRN " +
						"  WHERE ECS_TRANS_DATE=to_date('"+ecs_trs_dt+"','dd/mm/yyyy') " +
						"  )A " +
						"LEFT OUTER JOIN " +
						"  (SELECT trim(ADHOC_BILL_TYPE_ID) AS ADHOC_BILL_TYPE_ID, " +
						"    ADHOC_BILL_TYPE_DESC " +
						"  FROM HRM_PAY_ADHOC_BILL_TYPES " +
						"  )B " +
						"ON A.ADHOC_BILL_TYPE_ID=B.ADHOC_BILL_TYPE_ID order by DESIGNATION_ID,EMPLOYEE_ID";
				       ps=con.prepareStatement(sql);
				       rs=ps.executeQuery();
				       while(rs.next())
				       {
				    	   xml=xml+"<tot><ECS_TRANS_DATE>"+rs.getString("ECS_TRANS_DATE")+"</ECS_TRANS_DATE>";
				    	   xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				    	   xml=xml+"<DESIGNATION_ID>"+rs.getInt("DESIGNATION_ID")+"</DESIGNATION_ID>";
				    	   xml=xml+"<OFFICE_ID>"+rs.getInt("OFFICE_ID")+"</OFFICE_ID>";
				    	   xml=xml+"<ADHOC_BILL_TYPE_ID>"+rs.getInt("ADHOC_BILL_TYPE_ID")+"</ADHOC_BILL_TYPE_ID>";
				    	   xml=xml+"<ECS_AMOUNT>"+rs.getInt("ECS_AMOUNT")+"</ECS_AMOUNT>";
				    	   xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				    	   xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				    	   xml=xml+"<ADHOC_BILL_TYPE_DESC>"+rs.getString("ADHOC_BILL_TYPE_DESC")+"</ADHOC_BILL_TYPE_DESC>";
				    	   xml=xml+"<EMPLOYEE_GRADE>"+rs.getString("EMPLOYEE_GRADE")+"</EMPLOYEE_GRADE></tot>";
				    	  
				    	   
				    	  
				       }
				       xml=xml+"<flag>success</flag>";
			}
			catch(Exception es)
			{
				System.out.println("Error---->"+es);
				xml=xml+"<flag>error</flag>";
			}
			xml=xml+"</response>";
		}
				
		
		if(command.equalsIgnoreCase("get_adhoc_det"))
		{

			xml="<response><command>get_adhoc_det</command>";
			String ecs_trs_dt=request.getParameter("ecs_trs_dt");
			int bill_type_id=Integer.parseInt(request.getParameter("bill_type_id"));
					
			try
			{
				String sql=" SELECT ECS_TRANS_DATE, " +
						"  EMPLOYEE_ID, " +
						"  DESIGNATION_ID, " +
						"  OFFICE_ID, " +
						"  A.ADHOC_BILL_TYPE_ID, " +
						"  ADHOC_BILL_TYPE_DESC, " +
						"  ECS_AMOUNT, " +
						"  decode(REMARKS,null,' ',REMARKS) as REMARKS, " +
						"  PROCESS_FLOW_ID, " +
						"  EMPLOYEE_GRADE " +
						"FROM " +
						"  (SELECT TO_CHAR(ECS_TRANS_DATE,'dd/mm/yyyy') AS ECS_TRANS_DATE, " +
						"    EMPLOYEE_ID, " +
						"    DESIGNATION_ID, " +
						"    OFFICE_ID, " +
						"    trim(ADHOC_BILL_TYPE_ID) AS ADHOC_BILL_TYPE_ID, " +
						"    ECS_AMOUNT, " +
						"    REMARKS, " +
						"    PROCESS_FLOW_ID, " +
						"    EMPLOYEE_GRADE " +
						"  FROM HRM_PAY_ADHOC_BILL_TRN " +
						"  WHERE ECS_TRANS_DATE=to_date('"+ecs_trs_dt+"','dd/mm/yyyy') and ADHOC_BILL_TYPE_ID="+ bill_type_id+" " +
						"  )A " +
						"LEFT OUTER JOIN " +
						"  (SELECT trim(ADHOC_BILL_TYPE_ID) AS ADHOC_BILL_TYPE_ID, " +
						"    ADHOC_BILL_TYPE_DESC " +
						"  FROM HRM_PAY_ADHOC_BILL_TYPES " +
						"  )B " +
						"ON A.ADHOC_BILL_TYPE_ID=B.ADHOC_BILL_TYPE_ID order by DESIGNATION_ID,EMPLOYEE_ID";
				       ps=con.prepareStatement(sql);
				       rs=ps.executeQuery();
				       while(rs.next())
				       {
				    	   xml=xml+"<tot><ECS_TRANS_DATE>"+rs.getString("ECS_TRANS_DATE")+"</ECS_TRANS_DATE>";
				    	   xml=xml+"<EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";
				    	   xml=xml+"<DESIGNATION_ID>"+rs.getInt("DESIGNATION_ID")+"</DESIGNATION_ID>";
				    	   xml=xml+"<OFFICE_ID>"+rs.getInt("OFFICE_ID")+"</OFFICE_ID>";
				    	   xml=xml+"<ADHOC_BILL_TYPE_ID>"+rs.getInt("ADHOC_BILL_TYPE_ID")+"</ADHOC_BILL_TYPE_ID>";
				    	   xml=xml+"<ECS_AMOUNT>"+rs.getInt("ECS_AMOUNT")+"</ECS_AMOUNT>";
				    	   xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				    	   xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
				    	   xml=xml+"<ADHOC_BILL_TYPE_DESC>"+rs.getString("ADHOC_BILL_TYPE_DESC")+"</ADHOC_BILL_TYPE_DESC>";
				    	   xml=xml+"<EMPLOYEE_GRADE>"+rs.getString("EMPLOYEE_GRADE")+"</EMPLOYEE_GRADE></tot>";
				    	  
				    	   
				    	  
				       }
				       xml=xml+"<flag>success</flag>";
			}
			catch(Exception es)
			{
				System.out.println("Error---->"+es);
				xml=xml+"<flag>error</flag>";
			}
			xml=xml+"</response>";
		
		}
System.out.println(xml);
		out.println(xml);
		out.close();

	}

	
}