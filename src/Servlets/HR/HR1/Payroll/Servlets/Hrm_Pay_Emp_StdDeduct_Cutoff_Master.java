package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Hrm_Pay_Emp_StdDeduct_Cutoff_Master extends HttpServlet {
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	    private static final String DOC_TYPE = null;
	   
	    public void init(ServletConfig config) throws ServletException {
	        super.init(config);
	    }
	  
	    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    		Connection con=null;
	    		response.setContentType(CONTENT_TYPE);
	    	    PrintWriter out = response.getWriter();
	    	    response.setHeader("Cache-Control","no-cache");  
	    	    HttpSession session=request.getSession(false);
	    	 	FileRead_Bean fileRead=new FileRead_Bean();
	    	 	LoadDriver driver=new LoadDriver();
	    	 	CallableStatement cs=null; 
	    	 	PreparedStatement ps=null; 
	    	 	ResultSet rs1=null;
	    	 	String xml="";
	    	 	try{
		                if(session==null){
		                        xml="<response><command>sessionout</command><flag>sessionout</flag></response>";
		                        out.println(xml);
		                        out.close();
		                        return;
		                }
		               
		             con=driver.getConnection();   	
		        }catch(Exception e){
		                
		        }
	    	 	
		        long l=System.currentTimeMillis();
		        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	    	 	String command=request.getParameter("command");
	    	 	
	    	 	String updatedby=(String)session.getAttribute("UserId");
	    	 	int EMPLOYEE_ID=0,OFFICE_ID=0,ACCOUNTING_UNIT_ID=0,DEDUCTION_AMOUNT=0,TOTAL_INSTALMENTS=0,LAST_RECOVERED_INST_NO=0,LAST_RECOVERED_YEAR=0,LAST_RECOVERED_MONTH=0;
	    	 	String REMARKS="",DEDUCTION_CODE="",CUTOFF_DATE="";
	    	 	String accId_Sql="select accounting_unit_id from fas_mst_acct_units where accounting_unit_office_id=?";
	    	 	int err_code=0;
	    	 	if(command.equals("Add")){	 
	    	 		EMPLOYEE_ID=Integer.parseInt(request.getParameter("emp_id"));
	    	 		OFFICE_ID=Integer.parseInt(request.getParameter("office_id"));
	    	 		CUTOFF_DATE=request.getParameter("date");
	    	 		DEDUCTION_CODE=request.getParameter("std_deduction");
	    	 		DEDUCTION_AMOUNT=Integer.parseInt(request.getParameter("ded_amt"));
	    	 		TOTAL_INSTALMENTS=Integer.parseInt(request.getParameter("tot_inst"));
	    	 		LAST_RECOVERED_INST_NO=Integer.parseInt(request.getParameter("last_recovered_inst_no"));
	    	 		LAST_RECOVERED_YEAR=Integer.parseInt(request.getParameter("last_recovered_year"));
	    	 		LAST_RECOVERED_MONTH=Integer.parseInt(request.getParameter("last_recovered_month"));
	    	 		REMARKS=request.getParameter("remarks");
		    	 	boolean result=false;
		    	 	
		    	 	try{	    	 
		    	 		ps=con.prepareStatement(accId_Sql);
		    	 		ps.setInt(1,OFFICE_ID);
		    	 		rs1=ps.executeQuery();
		    	 		if(rs1.next())
		    	 			ACCOUNTING_UNIT_ID=Integer.parseInt(rs1.getString("accounting_unit_id"));
		    	 	cs = con.prepareCall("{call PAY_StdDeduct_cutoff_Master(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
		    	 	cs.setInt(1, EMPLOYEE_ID);
		    	 	cs.setInt(2, OFFICE_ID);
		    	 	cs.setInt(3, ACCOUNTING_UNIT_ID);
		    	 	cs.setString(4, CUTOFF_DATE);
		    	 	cs.setString(5, DEDUCTION_CODE);
		    	 	cs.setInt(6, DEDUCTION_AMOUNT);
		    	 	cs.setInt(7, TOTAL_INSTALMENTS);
		    		cs.setInt(8, LAST_RECOVERED_INST_NO);
		    	 	cs.setInt(9, LAST_RECOVERED_YEAR);
		    	 	cs.setInt(10, LAST_RECOVERED_MONTH);
		    	 	cs.setString(11, updatedby);
		    	 	cs.setString(12, REMARKS);
		    	 	cs.setString(13, "insert");
		    	 	cs.registerOutParameter(14, Types.INTEGER);
		    	 	cs.execute();
		    	 	err_code=cs.getInt(14);
		    	 	}
		    	 	catch(SQLException se){
		    	 		se.getMessage();
		    	 	}
		    	 	System.out.println("err_code "+err_code);
		    	 	 xml="<response><command>Add</command>";
		    	 	if(err_code!=0){
		    	 		xml=xml+"<flag>failure</flag>";	
		    	 	}
		    	 	else
		    	 		xml=xml+"<flag>success</flag>";	    	 	
		    	 	xml=xml+"</response>";
	    	 	}
	    	 	
	    	 	else if(command.equals("get")){
	    	 		System.out.println("GEt");
	    	 		ArrayList element_list=new ArrayList();
	    			String sql="SELECT employee_id,employee_name, " +
	    			"  office_id, " +
	    			"  accounting_unit_id, " +
	    			"  cutoff_date, " +
	    			"  deduction_code, " +
	    			"  deduction_amount, " +
	    			"  total_instalments, " +
	    			"  last_recovered_inst_no, " +
	    			"  last_recovered_year,last_recovered_month as month, " +
	    			"  DECODE(last_recovered_month,'1','Jan','2','Feb','3','Mar','4','Apr','5','May','6','Jun','7','Jul','8','Aug','9','Sep','10','Oct','11','Nov','12','Dec',NULL,' ')AS last_recovered_month, " +
	    			"  updated_by_user_id, " +
	    			"  updated_date, " +
	    			"  process_flow_id, " +
	    			"  remarks, " +
	    			"  pay_id, " +
	    			"  pay_element_name, " +
	    			"  office_name, " +
	    			"  accounting_unit_name, " +
	    			"  designation " +
	    			"FROM " +
	    			"  (SELECT * " +
	    			"  FROM " +
	    			"    (SELECT * FROM HRM_PAY_EMP_STD_DED_CUTOFF_MST " +
	    			"    ) a " +
	    			"  LEFT OUTER JOIN " +
	    			"    (SELECT PAY_ELEMENT_ID AS pay_id,PAY_ELEMENT_NAME FROM HRM_PAY_ELEMENTS_MST " +
	    			"    )b " +
	    			"  ON a.deduction_code=b.pay_id " +
	    			"  LEFT OUTER JOIN " +
	    			"    (SELECT employee_id AS empl_id,employee_name FROM hrm_mst_employees " +
	    			"    )c " +
	    			"  ON a.employee_id=c.empl_id " +
	    			"  LEFT OUTER JOIN " +
	    			"    (SELECT office_id AS off_id,office_name FROM com_mst_offices " +
	    			"    )d " +
	    			"  ON a.office_id=d.off_id " +
	    			"  LEFT OUTER JOIN " +
	    			"    (SELECT accounting_unit_id AS acc_id, " +
	    			"      accounting_unit_name " +
	    			"    FROM fas_mst_acct_units " +
	    			"    )e " +
	    			"  ON a.accounting_unit_id=e.acc_id " +
	    			"  LEFT OUTER JOIN " +
	    			"    (SELECT employee_id AS emp_id, " +
	    			"      designation_id    AS desg_id " +
	    			"    FROM hrm_emp_current_posting " +
	    			"    )f " +
	    			"  ON a.employee_id=f.emp_id " +
	    			"  )mm " +
	    			"LEFT OUTER JOIN " +
	    			"  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
	    			"  )g " +
	    			"ON g.Desig =mm.desg_id " +
	    			"ORDER BY deduction_code";
	    			try{
	    				Statement st=con.createStatement();
	    				ResultSet rs=st.executeQuery(sql);
	    				while(rs.next()){
	    					element_list.add(rs.getString("employee_id"));
	    					element_list.add(rs.getString("employee_name"));
	    					element_list.add(rs.getString("office_id"));
	    					element_list.add(rs.getString("office_name"));
	    					element_list.add(rs.getString("accounting_unit_id"));
	    					element_list.add(rs.getString("accounting_unit_name"));
	    					element_list.add(rs.getString("DEDUCTION_CODE"));
	    					element_list.add(rs.getString("pay_element_name"));
	    					element_list.add(rs.getDate("CUTOFF_DATE"));	    					
	    					element_list.add(rs.getString("DEDUCTION_AMOUNT"));
	    					element_list.add(rs.getString("TOTAL_INSTALMENTS"));
	    					element_list.add(rs.getString("LAST_RECOVERED_INST_NO"));
	    					element_list.add(rs.getString("LAST_RECOVERED_YEAR"));
	    					element_list.add(rs.getString("LAST_RECOVERED_MONTH"));
	    					element_list.add(rs.getString("UPDATED_BY_USER_ID"));
	    					element_list.add(rs.getString("REMARKS"));
	    					element_list.add(rs.getString("PROCESS_FLOW_ID"));
	    					element_list.add(rs.getString("UPDATED_DATE"));
	    					element_list.add(rs.getString("designation"));
	    					element_list.add(rs.getString("month"));
	    				}
	    			}
	    			catch(Exception e){
	    				System.out.println("Exception"+e.getMessage());
	    			}
	    	 		
	    	 		xml="<response><command>get</command><flag>success</flag>";
	    	 		
	    	 		System.out.println("size is "+element_list.size());
	    	 		for(int i=0;i<element_list.size();i+=20){
	    	 			xml=xml+"<emp_id>"+element_list.get(i)+"</emp_id>";
	    	 			xml=xml+"<emp_name>"+element_list.get(i+1)+"</emp_name>";
	    	 			xml=xml+"<office_id>"+element_list.get(i+2)+"</office_id>";
	    	 			xml=xml+"<office_name>"+element_list.get(i+3)+"</office_name>";
	    	 			xml=xml+"<acc_id>"+element_list.get(i+4)+"</acc_id>";
	    	 			xml=xml+"<acc_name>"+element_list.get(i+5)+"</acc_name>";
	    	 			xml=xml+"<ded_code>"+element_list.get(i+6)+"</ded_code>";
	    	 			xml=xml+"<ded_name>"+element_list.get(i+7)+"</ded_name>";
	    	 			xml=xml+"<cutoff_date>"+element_list.get(i+8)+"</cutoff_date>";
	    	 			xml=xml+"<ded_amt>"+element_list.get(i+9)+"</ded_amt>";
	    	 			xml=xml+"<tot_inst>"+element_list.get(i+10)+"</tot_inst>";
	    	 			xml=xml+"<LAST_RECOVERED_INST_NO>"+element_list.get(i+11)+"</LAST_RECOVERED_INST_NO>";
	    	 			xml=xml+"<LAST_RECOVERED_YEAR>"+element_list.get(i+12)+"</LAST_RECOVERED_YEAR>";
	    	 			xml=xml+"<LAST_RECOVERED_Month>"+element_list.get(i+13)+"</LAST_RECOVERED_Month>";
	    	 			xml=xml+"<UPDATED_BY>"+element_list.get(i+14)+"</UPDATED_BY>";
	    	 			xml=xml+"<remark>"+element_list.get(i+15)+"</remark>";
	    	 			xml=xml+"<process_id>"+element_list.get(i+16)+"</process_id>";	   
	    	 			xml=xml+"<UPDATED_date>"+element_list.get(i+17)+"</UPDATED_date>";	    	 			 	 			
	    	 			xml=xml+"<designation>"+element_list.get(i+18)+"</designation>";
	    	 			xml=xml+"<month>"+element_list.get(i+19)+"</month>";
	    	 		}
	    	 		xml=xml+"</response>";
	    	 	}
	    	 	
	    	 	else if(command.equals("Update")){	
	    	 		System.out.println("Update");
	    	 		EMPLOYEE_ID=Integer.parseInt(request.getParameter("emp_id"));
	    	 		OFFICE_ID=Integer.parseInt(request.getParameter("office_id"));
	    	 		CUTOFF_DATE=request.getParameter("date");
	    	 		DEDUCTION_CODE=request.getParameter("std_deduction");
	    	 		DEDUCTION_AMOUNT=Integer.parseInt(request.getParameter("ded_amt"));
	    	 		TOTAL_INSTALMENTS=Integer.parseInt(request.getParameter("tot_inst"));
	    	 		LAST_RECOVERED_INST_NO=Integer.parseInt(request.getParameter("last_recovered_inst_no"));
	    	 		LAST_RECOVERED_YEAR=Integer.parseInt(request.getParameter("last_recovered_year"));
	    	 		LAST_RECOVERED_MONTH=Integer.parseInt(request.getParameter("last_recovered_month"));
	    	 		REMARKS=request.getParameter("remarks");
	    	 	
		    	 	boolean result=false;
		    	 	try{
		    	 		ps=con.prepareStatement(accId_Sql);
		    	 		ps.setInt(1,OFFICE_ID);
		    	 		rs1=ps.executeQuery();
		    	 		if(rs1.next())
		    	 			ACCOUNTING_UNIT_ID=Integer.parseInt(rs1.getString("accounting_unit_id"));
			    	 	cs = con.prepareCall("{call PAY_StdDeduct_cutoff_Master(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			    	 	cs.setInt(1, EMPLOYEE_ID);
			    	 	cs.setInt(2, OFFICE_ID);
			    	 	cs.setInt(3, ACCOUNTING_UNIT_ID);
			    	 	cs.setString(4, CUTOFF_DATE);
			    	 	cs.setString(5, DEDUCTION_CODE);
			    	 	cs.setInt(6, DEDUCTION_AMOUNT);
			    	 	cs.setInt(7, TOTAL_INSTALMENTS);
			    		cs.setInt(8, LAST_RECOVERED_INST_NO);
			    	 	cs.setInt(9, LAST_RECOVERED_YEAR);
			    	 	cs.setInt(10, LAST_RECOVERED_MONTH);
			    	 	cs.setString(11, updatedby);
			    	 	cs.setString(12, REMARKS);
			    	 	cs.setString(13, "update");
			    	 	cs.registerOutParameter(14, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(14);
			    	}
		    	 	catch(SQLException se){
		    	 		se.getMessage();
		    	 	}
		    	 	
		    	 	 xml="<response><command>update</command>";
		    	 	if(err_code!=0){
		    	 		xml=xml+"<flag>failure</flag>";	
		    	 	}
		    	 	else
		    	 		xml=xml+"<flag>success</flag>";		    	 	
		    	 	xml=xml+"</response>";
	    	 	}
	    	 	else if(command.equals("Delete")){	
	    	 		System.out.println("Delete");
	    	 		EMPLOYEE_ID=Integer.parseInt(request.getParameter("emp_id"));
	    	 		DEDUCTION_CODE=request.getParameter("std_deduction");
	    	 		
	    	 		try{	    	 	
	    	 			cs = con.prepareCall("{call PAY_StdDeduct_cutoff_Master(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 			cs.setInt(1, EMPLOYEE_ID);
			    	 	cs.setInt(2, OFFICE_ID);
			    	 	cs.setInt(3, ACCOUNTING_UNIT_ID);
			    	 	cs.setString(4, CUTOFF_DATE);
			    	 	cs.setString(5, DEDUCTION_CODE);
			    	 	cs.setInt(6, DEDUCTION_AMOUNT);
			    	 	cs.setInt(7, TOTAL_INSTALMENTS);
			    		cs.setInt(8, LAST_RECOVERED_INST_NO);
			    	 	cs.setInt(9, LAST_RECOVERED_YEAR);
			    	 	cs.setInt(10, LAST_RECOVERED_MONTH);
			    	 	cs.setString(11, updatedby);
			    	 	cs.setString(12, REMARKS);
			    	 	cs.setString(13, "delete");
			    	 	cs.registerOutParameter(14, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(14);
			    	 	}
			    	 	catch(SQLException se){
			    	 		System.out.println(se.getMessage());
			    	 	}
			    	 	
			    	 	 xml="<response><command>delete</command>";
			    	 	if(err_code!=0){
			    	 		xml=xml+"<flag>failure</flag>";	
			    	 	}
			    	 	else
			    	 		xml=xml+"<flag>success</flag>";		    	 	
			    	 	xml=xml+"</response>";
	    	 	}
	    	 	else if(command.equals("Validate")){	
	    	 		System.out.println("Validate");
	    	 		EMPLOYEE_ID=Integer.parseInt(request.getParameter("emp_id"));
	    	 		DEDUCTION_CODE=request.getParameter("std_deduction");
	    	 		try{	    	 	
	    	 			cs = con.prepareCall("{call PAY_StdDeduct_cutoff_Master(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 			cs.setInt(1, EMPLOYEE_ID);
			    	 	cs.setInt(2, OFFICE_ID);
			    	 	cs.setInt(3, ACCOUNTING_UNIT_ID);
			    	 	cs.setString(4, CUTOFF_DATE);
			    	 	cs.setString(5, DEDUCTION_CODE);
			    	 	cs.setInt(6, DEDUCTION_AMOUNT);
			    	 	cs.setInt(7, TOTAL_INSTALMENTS);
			    		cs.setInt(8, LAST_RECOVERED_INST_NO);
			    	 	cs.setInt(9, LAST_RECOVERED_YEAR);
			    	 	cs.setInt(10, LAST_RECOVERED_MONTH);
			    	 	cs.setString(11, updatedby);
			    	 	cs.setString(12, REMARKS);
			    	 	cs.setString(13, "validate");
			    	 	cs.registerOutParameter(14, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(14);
			    	 	}
			    	 	catch(SQLException se){
			    	 		se.getMessage();
			    	 	}
			    	 	
			    	 	 xml="<response><command>validate</command>";
			    	 	if(err_code!=0){
			    	 		xml=xml+"<flag>failure</flag>";	
			    	 	}
			    	 	else
			    	 		xml=xml+"<flag>success</flag>";		    	 	
			    	 	xml=xml+"</response>";
	    	 	}
	    	 	else if(command.equals("check")){
	    	 		DEDUCTION_CODE=request.getParameter("std_deduction");
	    	 		String check="n";
	    	 		
	    	 		
	    	 		try
	    	 		{
	    	 			PreparedStatement ps1=con.prepareStatement("select pay_element_id from hrm_pay_element_config_mst where is_instalment_based='Y' and process_flow_id='FR' and pay_element_id=?");
	    	 			ps1.setString(1,DEDUCTION_CODE );
	    	 			ResultSet rs=ps1.executeQuery();
	    	 			xml="<response><command>check</command>";
	    	 			
	    				if(rs.next())
	    				{
	    				     check="y";
	    				}
	    				 xml+="<flag>"+check+"</flag></response>";
	    	 		}
	    	 		catch(Exception e)
	    	 		{
	    	 			
	    	 			System.out.println("Exception check"+e);
	    	 		}
	    	 	}
	    	 	System.out.println(xml);
	    	 	 out.println(xml);
		}

}
