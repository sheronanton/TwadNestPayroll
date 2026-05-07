package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;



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

public class Employee_Sanction_Order_Updation_7th extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		HttpSession session = request.getSession(false);
		System.out.println("command" + command);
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

		if (command.equalsIgnoreCase("Get")) {
			xml = "<response><command>get</command>";
			datas(con);
			xml = xml + "</response>";
		} 
	 
		else if(command.equals("Add")){
			xml = "<response><command>Add</command>";
			
			   int off_id=Integer.parseInt(request.getParameter("off_id"));
		       int  emp_id=Integer.parseInt(request.getParameter("emp_id"));
		       String sanc_pro_no=request.getParameter("sanc_pro_no");
		       String arr_sanc_pro_date=request.getParameter("arr_sanc_pro_date");
		       String  pur_arr_pay=request.getParameter("pur_arr_pay");
		       String arr_eff_frm_date=request.getParameter("arr_eff_frm_date");
		       String arr_eff_to_date=request.getParameter("arr_eff_to_date");
		       String remarks=request.getParameter("remarks");
		       int pay_arr_id=0;
		       String ss="select  max(PAY_ARREAR_SANCTION_ID) as sanid from HRM_PAY_ARREAR_SANC_MST_7th where EMPLOYEE_ID=? ";
	           try{  
		    	   ps=con.prepareStatement(ss);
		    	   ps.setInt(1,emp_id );
				   rs=ps.executeQuery();
				   if(rs.next())
				   {	   		  
		    	     pay_arr_id=rs.getInt("sanid")+1;
				   }
		       }
		       catch(Exception es){
		    	   es.printStackTrace();
		       }
			       String sql="INSERT " +
			       "INTO HRM_PAY_ARREAR_SANC_MST_7th " +
			       "  ( " +
			       "    EMPLOYEE_ID, " +
			       "    PAY_ARREAR_SANCTION_ID, " +
			       "    SAN_PROCEEDING_NO, " +
			       "    SAN_PROCEEDING_DATE, " +
			       "    SAN_PROCEEDING_OFFICE_ID, " +
			       "    ARREAR_DESCRIPTION, " +
			       "    ARREAR_EFFECT_FROM_DATE, " +
			       "    ARREAR_EFFECT_TO_DATE, " +
			       "    REMARKS, " +
			       "    UPDATED_BY_USER_ID, " + 
			       "    UPDATED_DATE, " +
			       "    UPDATED_BY_OFFICE_ID, " +
			       "    PROCESS_FLOW_ID " +
			       "  ) " +
			       "  VALUES " +
			       "  ( " +
			       "    ?, " +
			       "    ?, " +
			       "    ?, " +
			       "   to_date(?,'dd/mm/yyyy'), " +
			       "    ?, " +
			       "    ?, " +
			   	   "    to_date(?,'dd/mm/yyyy'), " +
				   "    to_date(?,'dd/mm/yyyy'), " +
			       "    ?, " +
			       "    ?, " +
			       "    ?, " +
			       "    ?, " +
			       "    ? " +
			       "  )";

	       try{ 
				ps=con.prepareStatement(sql);
				ps.setInt(1,emp_id );
				ps.setInt(2,pay_arr_id);
				ps.setString(3,sanc_pro_no);
				ps.setString(4,arr_sanc_pro_date);
				ps.setInt(5, off_id);
				ps.setString(6,pur_arr_pay);
				ps.setString(7, arr_eff_frm_date);
				ps.setString(8, arr_eff_to_date);
				ps.setString(9, remarks);
				ps.setString(10, updatedby);
				ps.setTimestamp(11, ts);
				ps.setInt(12, off_id);
				ps.setString(13, "CR");
				ps.executeUpdate();
				xml=xml+"<flag>success</flag></response>";
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
	     
		}
		else if(command.equals("getvalue")){
			xml="<response><command>getvalue</command>";
			String emp_id=request.getParameter("emp_id");

			String sql="SELECT EMPLOYEE_ID, " +
		    " PAY_ARREAR_SANCTION_ID,"+
			"  SAN_PROCEEDING_NO, " +
			"  to_char(SAN_PROCEEDING_DATE,'dd/mm/yyyy') as SAN_PROCEEDING_DATE, " +
			"  SAN_PROCEEDING_OFFICE_ID, " +
			"  ARREAR_DESCRIPTION, " +
			"  to_char(ARREAR_EFFECT_FROM_DATE,'dd/mm/yyyy') as ARREAR_EFFECT_FROM_DATE, " +
			"  to_char(ARREAR_EFFECT_TO_DATE,'dd/mm/yyyy') as ARREAR_EFFECT_TO_DATE, " +
			"  REMARKS, " +
			"  UPDATED_BY_USER_ID, " +
			"  UPDATED_DATE, " +
			"  UPDATED_BY_OFFICE_ID, " +
			"  PROCESS_FLOW_ID " +
			" FROM HRM_PAY_ARREAR_SANC_MST_7th "+
			" WHERE EMPLOYEE_ID=?"+
			" and pay_arrear_sanction_id=(select max(PAY_ARREAR_SANCTION_ID) from HRM_PAY_ARREAR_SANC_MST_7th where employee_id=? and process_flow_id<>'FR')";
			try{	
				ps=con.prepareStatement(sql);
				ps.setInt(1,Integer.parseInt(emp_id));
				ps.setInt(2,Integer.parseInt(emp_id));
				
				rs=ps.executeQuery();
				if(rs.next()){
					xml=xml+"<PAY_ARREAR_SANCTION_ID>"+rs.getInt("PAY_ARREAR_SANCTION_ID")+"</PAY_ARREAR_SANCTION_ID>";
					xml=xml+"<SAN_PROCEEDING_NO>"+rs.getString("SAN_PROCEEDING_NO")+"</SAN_PROCEEDING_NO>";
					xml=xml+"<SAN_PROCEEDING_DATE>"+rs.getString("SAN_PROCEEDING_DATE")+"</SAN_PROCEEDING_DATE>";
					xml=xml+"<ARREAR_DESCRIPTION>"+rs.getString("ARREAR_DESCRIPTION")+"</ARREAR_DESCRIPTION>";
					xml=xml+"<ARREAR_EFFECT_FROM_DATE>"+rs.getString("ARREAR_EFFECT_FROM_DATE")+"</ARREAR_EFFECT_FROM_DATE>";
					xml=xml+"<ARREAR_EFFECT_TO_DATE>"+rs.getString("ARREAR_EFFECT_TO_DATE")+"</ARREAR_EFFECT_TO_DATE>";
					xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
				}
				
				xml=xml+"<flag>SUCCESS</flag></response>";
			}
			catch(Exception e)
			{
				
			}
		}
		else if(command.equals("updation")){			
			   xml="<response><command>updation</command>";
			   int off_id=Integer.parseInt(request.getParameter("off_id"));
		       int  emp_id=Integer.parseInt(request.getParameter("emp_id"));
		       String sanc_pro_no=request.getParameter("sanc_pro_no");
		       String arr_sanc_pro_date=request.getParameter("arr_sanc_pro_date");
		       String  pur_arr_pay=request.getParameter("pur_arr_pay");
		       String arr_eff_frm_date=request.getParameter("arr_eff_frm_date");
		       String arr_eff_to_date=request.getParameter("arr_eff_to_date");
		       String remarks=request.getParameter("remarks");
		       int pay_arr_id=0;
		       String ss="select  max(PAY_ARREAR_SANCTION_ID)  as sanid from HRM_PAY_ARREAR_SANC_MST_7th where EMPLOYEE_ID=? ";
		       try{
		    	  
			    	   ps=con.prepareStatement(ss);
			    	   ps.setInt(1,emp_id );
					   rs=ps.executeQuery();
					   if(rs.next()){	   		
						   pay_arr_id= rs.getInt("sanid");
					   }
			       }
			       catch(Exception es)
			       {
			    	   es.printStackTrace();
			       }
			    
			      
		       String sql="UPDATE HRM_PAY_ARREAR_SANC_MST_7th " +
		       " SET SAN_PROCEEDING_NO      = ?, " +
		      "  SAN_PROCEEDING_DATE      =  to_date(?,'dd/mm/yyyy')," +
		       "  SAN_PROCEEDING_OFFICE_ID =  ?, " +
		       "  ARREAR_DESCRIPTION       =  ?, " +
		       "  ARREAR_EFFECT_FROM_DATE  =  to_date(?,'dd/mm/yyyy'), " +
		       "  ARREAR_EFFECT_TO_DATE    =  to_date(?,'dd/mm/yyyy')," +
		       "  REMARKS                  =  ?, " +
		       "  PROCESS_FLOW_ID          =  ?, " +
		       " UPDATED_DATE = sysdate " +
		       " WHERE EMPLOYEE_ID         = ? " +
		       "AND PAY_ARREAR_SANCTION_ID = ?";
		       
		       try{
		    	    ps=con.prepareStatement(sql);
					ps.setString(1,sanc_pro_no);
					ps.setString(2,arr_sanc_pro_date);
					ps.setInt(3, off_id);
					ps.setString(4,pur_arr_pay);
					ps.setString(5, arr_eff_frm_date);
					ps.setString(6, arr_eff_to_date);
					ps.setString(7, remarks);				
					ps.setString(8, "FR");
					ps.setInt(9,emp_id );
					ps.setInt(10,pay_arr_id);
				    ps.executeUpdate();
		    	    xml=xml+"<flag>success1</flag></response>";
		    	   }
		       
		       catch(Exception s){
			    	 System.out.println("exception "+s);
			    	 xml=xml+"<flag>failure</flag>";
		       }
		    
			
		}
		else if(command.equals("updation1")){			
			   xml="<response><command>updation1</command>";
			   int off_id=Integer.parseInt(request.getParameter("off_id"));
		       int  emp_id=Integer.parseInt(request.getParameter("emp_id"));
		       String sanc_pro_no=request.getParameter("sanc_pro_no");
		       String arr_sanc_pro_date=request.getParameter("arr_sanc_pro_date");
		       String  pur_arr_pay=request.getParameter("pur_arr_pay");
		       String arr_eff_frm_date=request.getParameter("arr_eff_frm_date");
		       String arr_eff_to_date=request.getParameter("arr_eff_to_date");
		       String remarks=request.getParameter("remarks");
		       int pay_arr_id=0;
		       String ss="select  max(PAY_ARREAR_SANCTION_ID)  as sanid from HRM_PAY_ARREAR_SANC_MST_7th where EMPLOYEE_ID=?  ";
		          try{
			    	   ps=con.prepareStatement(ss);
			    	   ps.setInt(1,emp_id );
					   rs=ps.executeQuery();
					   if(rs.next()){	   		
						   pay_arr_id= rs.getInt("sanid");
					   }
			       }
			       catch(Exception es){
			    	   es.printStackTrace();
			       }
			    
			      
		       String sql="UPDATE HRM_PAY_ARREAR_SANC_MST_7th " +
		       " SET SAN_PROCEEDING_NO      = ?, " +
		      "  SAN_PROCEEDING_DATE      =  to_date(?,'dd/mm/yyyy')," +
		       "  SAN_PROCEEDING_OFFICE_ID =  ?, " +
		       "  ARREAR_DESCRIPTION       =  ?, " +
		       "  ARREAR_EFFECT_FROM_DATE  =  to_date(?,'dd/mm/yyyy'), " +
		       "  ARREAR_EFFECT_TO_DATE    =  to_date(?,'dd/mm/yyyy')," +
		       "  REMARKS                  =  ?, " +
		       "  PROCESS_FLOW_ID          =  ? " +
		       " WHERE EMPLOYEE_ID         = ? " +
		       "AND PAY_ARREAR_SANCTION_ID = ?";
		       
		       try{
		    	    ps=con.prepareStatement(sql);
					ps.setString(1,sanc_pro_no);
					ps.setString(2,arr_sanc_pro_date);
					ps.setInt(3, off_id);
					ps.setString(4,pur_arr_pay);
					ps.setString(5, arr_eff_frm_date);
					ps.setString(6, arr_eff_to_date);
					ps.setString(7, remarks);				
					ps.setString(8, "CR");
					ps.setInt(9,emp_id );
					ps.setInt(10,pay_arr_id);				
				    ps.executeUpdate();
		    	    xml=xml+"<flag>success1</flag></response>";
		    	}   
		       catch(Exception s){		    
			    	 System.out.println("exception "+s);
			    	 xml=xml+"<flag>failure</flag>";
		       }
		    
			
		}
		else if(command.equals("getemployee")){
			int emp_id=Integer.parseInt(request.getParameter("txtEmployeeid"));
			int office=Integer.parseInt(request.getParameter("office"));
			int cnt1=0;
			xml="";
			xml = "<response><command>getEmployee</command>";
			try{
				String s="select count(1) as cnt from hrm_pay_fixation_7th where employee_id=? and RECORD_STATUS_ID ='FR' ";
				ps=con.prepareStatement(s);
				ps.setInt(1, emp_id);
				rs=ps.executeQuery();
				
				if(rs.next()){
					cnt1=rs.getInt("cnt");
					  
				}
				if(cnt1==0)
					 xml=xml+"<flag>noteligible</flag></response>";
			}
			catch(Exception es){
				  xml=xml+"<flag>noteligible</flag></response>";
			}
			int cnt2=0;
			try{
				String payArr="SELECT count(1) as knt FROM HRM_PAY_ARREAR_PROC_LINK_7TH where EMPLOYEE_ID="+emp_id+"" ;
				ps=con.prepareStatement(payArr);
				//ps.setInt(1, emp_id);
				rs=ps.executeQuery();
				if(rs.next()){
					cnt2=rs.getInt("knt");
					  
				}
				System.out.println("knt--->"+cnt2);
			}catch(Exception es){
				
			}
			
			if(cnt2>1){
				xml=xml+"<flag>exist</flag></response>";
			}
			else{
			
			if(cnt1 >0){
				
				/*
				String sql1="SELECT mst.EMPLOYEE_ID AS EMPLOYEE_ID, " +
						"  PAY_BILL_GROUP_ID, " +
						"  PAY_BILL_SUBGROUP_ID, " +
						"  PAY_FIXATION_AS_ON " +
						"FROM " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUBGROUP_ID " +
						"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
						"  WHERE EMPLOYEE_ID            ="+emp_id+" " +
						"  AND ACCOUNTING_FOR_OFFICE_ID ="+office+" " +
						"  UNION " +
						"  SELECT employee_id, " +
						"    PAY_BILL_GROUP_ID, " +
						"    PAY_BILL_SUB_GROUP_ID " +
						"  FROM hrm_pay_detached_emp_mst " +
						"  WHERE detachment_id= " +
						"    (SELECT MAX(detachment_id) " +
						"    FROM hrm_pay_detached_emp_mst " +
						"    WHERE employee_id  ="+emp_id+" " +
						"    ) " +
						"  AND OFFICE_ID ="+office+" " +
						"  )mst " +
						"LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    TO_CHAR(PAY_FIXATION_AS_ON,'dd/mm/yyyy') AS PAY_FIXATION_AS_ON " +
						"  FROM hrm_pay_fixation_7th " +
						"  )lvl " +
						"ON lvl.EMPLOYEE_ID=mst.EMPLOYEE_ID";
				
				System.out.println("sql1---->"+sql1);
*/				
			/*String sql1="SELECT EMPLOYEE_ID, " +
					"  PAY_BILL_GROUP_ID, " +
					"  PAY_BILL_SUBGROUP_ID " +
					"FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
					"WHERE EMPLOYEE_ID           ="+emp_id+" " +
					"AND ACCOUNTING_FOR_OFFICE_ID="+office+" " +
					"UNION " +
					"SELECT employee_id, " +
					"  PAY_BILL_GROUP_ID, " +
					"  PAY_BILL_SUB_GROUP_ID " +
					"FROM hrm_pay_detached_emp_mst " +
					"WHERE detachment_id= " +
					"  (SELECT MAX(detachment_id) " +
					"  FROM hrm_pay_detached_emp_mst " +
					"  WHERE employee_id="+emp_id+" " +
					"  ) " +
					"AND OFFICE_ID="+office+"";
			*/
				String todate="";
				String fromdate="";
				String mth="";
				try{
					String s="SELECT Extract(YEAR FROM REGULAR_EFFECT_DATE)                                AS comYear, " +
							"  to_char(last_day(add_months(REGULAR_EFFECT_DATE,-1)),'dd/mm/yyyy')      AS daycount, " +
							"  TO_CHAR(Extract(MONTH FROM REGULAR_EFFECT_DATE), '09')                     AS comMonth, " +
							"  Extract(YEAR FROM ARREAR_EFFECT_DATE)                                      AS ArrEffYear, " +
							"  TO_CHAR(1+TRUNC((ARREAR_EFFECT_DATE))-TRUNC(ARREAR_EFFECT_DATE,'MM'),'09') AS Arrdayscount, " +
							"  TO_CHAR(Extract(MONTH FROM ARREAR_EFFECT_DATE) , '09')                     AS ArrEffMonth " +
							"FROM HRM_PAY_COMMISSION_CONFIG" ;
					System.out.println("s------->"+s);
					
			PreparedStatement psp=con.prepareStatement(s);
			ResultSet res=psp.executeQuery();
			if(res.next()){
				
					mth=res.getString("comMonth");
				
				System.out.println("---------->"+mth);
				
				fromdate=res.getString("Arrdayscount")+"/"+res.getString("ArrEffMonth")+"/"+res.getInt("ArrEffYear");
				todate=res.getString("daycount");
				xml=xml+"<fromdate>"+fromdate+"</fromdate>";
				xml=xml+"<todate>"+todate+"</todate>";
			}
				}
				catch(Exception es){
					es.printStackTrace();
				}
				
				
			String sql="select employee_id,EMPLOYEE_NAME ||'.'||EMPLOYEE_INITIAL as empname,DESIGNATION from VIEW_EMPLOYEE2 where EMPLOYEE_ID="+emp_id;
			
			
			int cnt=0;
			try{
				//ps=con.prepareStatement(sql1);
				//rs=ps.executeQuery();
				//if(rs.next()){
					//xml=xml+"<payfixationdate>"+rs.getString("PAY_FIXATION_AS_ON")+"</payfixationdate>";
			try{
				ps=null;
				rs=null;
				ps=con.prepareStatement(sql);
				rs=ps.executeQuery();
				if(rs.next()){
					xml=xml+"<employee_id>"+rs.getInt("employee_id")+"</employee_id>";					
					xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
					xml=xml+"<DESIGNATION>"+rs.getString("DESIGNATION")+"</DESIGNATION>";	
					
                    xml=xml+"<flag>success</flag></response>";
				}
				
			}
			catch(Exception e){
			e.printStackTrace();
			}
				//}
				
			}
			catch(Exception e){
				e.printStackTrace();
			}
			}
		}
		}
        System.out.println(xml);
		out.println(xml);
		out.close();

	}

	public void connect(){

		try{
			LoadDriver driver = new LoadDriver();
			con = driver.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}

	}

	public void datas(Connection con){

		try{
			// select a2.gradepay_code,
			// a2.old_payscale_code,a2.old_pay_scale,a1.gradepay,
			// a2.process_flow_status_id from hrm_pay_gradepay_mst a1,
			// hrm_pay_oldscale_mst a2 where a1.gradepay_code=a2.gradepay_code
			ps = con.prepareStatement("SELECT a2.PAY_ELEMENT_TYPE_ID, "
					+ "  a2.ELEMENT_SUB_TYPE, " + "  a1.pay_element_id, "
					+ "  a2.PAY_ELEMENT_NAME, " + "  a1.function_name, "
					+ "  a1.business_rule1, " + "  a1.business_rule2, "
					+ "  a1.business_rule3, " + "  a1.process_flow_id "
					+ "FROM " + "  (SELECT fm.pay_element_id, "
					+ "    fm.function_name, " + "    fm.business_rule1, "
					+ "    fm.business_rule2, " + "    fm.business_rule3, "
					+ "    fm.process_flow_id "
					+ "  FROM hrm_pay_element_func_mst fm "
					+ "  ORDER BY fm.function_name " + "  )a1 "
					+ "LEFT OUTER JOIN " + "  (SELECT pay_element_id, "
					+ "    PAY_ELEMENT_NAME, " + "    PAY_ELEMENT_TYPE_ID, "
					+ "    ELEMENT_SUB_TYPE " + "  FROM HRM_PAY_ELEMENTS_MST "
					+ "  )a2 " + "ON a1.pay_element_id=a2.pay_element_id");
			rs = ps.executeQuery();
			xml = xml + "<flag>success</flag>";
			while (rs.next()){
				xml = xml + "<PAY_ELEMENT_TYPE_ID>"
						+ rs.getString("PAY_ELEMENT_TYPE_ID")
						+ "</PAY_ELEMENT_TYPE_ID>";
				xml = xml + "<ELEMENT_SUB_TYPE>"
						+ rs.getString("ELEMENT_SUB_TYPE")
						+ "</ELEMENT_SUB_TYPE>";

				xml = xml + "<pay_element_id>" + rs.getString("pay_element_id")
						+ "</pay_element_id>";
				xml = xml + "<pay_element_name>"
						+ rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<function_name>" + rs.getString("function_name")
						+ "</function_name>";
				xml = xml + "<business_rule1>" + rs.getString("business_rule1")
						+ "</business_rule1>";
				xml = xml + "<business_rule2>" + rs.getString("business_rule2")
						+ "</business_rule2>";
				xml = xml + "<business_rule3>" + rs.getString("business_rule3")
						+ "</business_rule3>";
				if (rs.getString("process_flow_id").equalsIgnoreCase("FR")) {
					xml = xml + "<vali>DISABLE</vali>";
				} else {
					xml = xml + "<vali>ENABLE</vali>";
				}
			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}