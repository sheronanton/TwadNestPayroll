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
import java.util.Date;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Hrm_Pay_Elements_Attr_MST extends HttpServlet{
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
		                //System.out.println("Redirect Error :"+e);
		        }
	    	 	
		        long l=System.currentTimeMillis();
		        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	    	 	String command=request.getParameter("command");
	    	 	ArrayList<Object> getAcHead_lst=new ArrayList<Object>();
	    	 	int ac_head=0,pay_value=0;
	    	 	String updatedby=(String)session.getAttribute("UserId");
	    	 	String element_id="",old_element_id="",element_value_type="",remarks="";
	    	 	String payslip,sub_month,appl_IT,appl_PT;
	    	 	String suspended,min_gpf,pension,appl_dcrg,loss_pay;
	    	 	String date_from, lst_ord,officespec;
	    	 	Timestamp updated_date;
	    	 	
	    	
	    	 	int err_code=0;
	    	 	if(command.equals("Add"))
	    	 	{	 
	    	 		element_id=request.getParameter("element_name");
	    	 		old_element_id=request.getParameter("element_name");
	    	 		element_value_type=request.getParameter("element_value_type");
	    	 		payslip=request.getParameter("payslip");
	    	 		sub_month=request.getParameter("sub_month");
	    	 		appl_IT=request.getParameter("income_tax");
	    	 		appl_PT=request.getParameter("prof_tax");
	    	 		suspended=request.getParameter("suspension");
	    	 		min_gpf=request.getParameter("min_gpf");
	    	 		pension=request.getParameter("pension");
	    	 		appl_dcrg=request.getParameter("dcrg");
	    	 		loss_pay=request.getParameter("loss_pay");
	    	 		date_from=request.getParameter("date");
	    	 		remarks=request.getParameter("remarks");
	    	 		lst_ord=request.getParameter("lst_ord");
	    	 		officespec=request.getParameter("office_spec");
	    	 		
	    	 		pay_value=Integer.parseInt(request.getParameter("pay_element_value"));

		    	 	boolean result=false;
		    	 	try{	    	 	
		    	 	cs = con.prepareCall("{call HRM_PAY_ELEMENTS_ATTR_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
		    	 	cs.setString(1, element_id);
		    	 	cs.setString(2, element_value_type);
		    	 	cs.setString(3, payslip);
		    	 	cs.setString(4, sub_month);
		    	 	cs.setString(5, appl_IT);
		    	 	cs.setString(6, appl_PT);
		    	 	cs.setString(7, suspended);
		    		cs.setString(8, min_gpf);
		    	 	cs.setString(9, pension);
		    	 	cs.setString(10, appl_dcrg);
		    	 	cs.setString(11, loss_pay);
		    	 	cs.setString(12, date_from);
		    	 	cs.setString(13, updatedby);
		    	 	cs.setTimestamp(14, ts);
		    	 	cs.setString(15, remarks);
		    	 	cs.setString(16, old_element_id);
		    	 	cs.setString(17, lst_ord);
		    	 	cs.setString(18, "insert");
		    	 	cs.setInt(19,pay_value);
		    	 	cs.setString(20, officespec);
		    	 	cs.registerOutParameter(21, Types.INTEGER);
		    	 	cs.execute();
		    	 	err_code=cs.getInt(19);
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
	    	 		String element_type=request.getParameter("element_type");
	    	 		String element_sub_type=request.getParameter("element_sub_type");
	    	 		xml="<response><command>get</command>";
	    	 		try{
	    			String sql="SELECT PAY_ELEMENT_ID,PAY_ELEMENT_NAME ," 
	    			+"  PAY_ELEMENT_VALUE_TYPE, " 
	    			+"  LIST_ORDER_SEQ_NO, " 
	    			+"  RECUR_FOR_SUB_MONTH, " 
	    			+"  PAY_ELEMENT_FIXED_VALUE, " 
	    			+"  IS_OFFICE_SPECIFIC,PROCESS_FLOW_ID " 
	    			+"FROM " 
	    			+"  (SELECT PAY_ELEMENT_ID, " 
	    			+"    PAY_ELEMENT_VALUE_TYPE, " 
	    			+"    LIST_ORDER_SEQ_NO, " 
	    			+"    RECUR_FOR_SUB_MONTH, " 
	    			+"    PAY_ELEMENT_FIXED_VALUE, " 
	    			+"    IS_OFFICE_SPECIFIC,PROCESS_FLOW_ID " 
	    			+"  FROM HRM_PAY_ELEMENT_ATTR_MST " 
	    			+"  )ATTR " 
	    			+"JOIN " 
	    			+"  (SELECT PAY_ELEMENT_ID AS pay_id, " 
	    			+"    PAY_ELEMENT_NAME, " 
	    			+"    PAY_ELEMENT_TYPE_ID, " 
	    			+"    ELEMENT_SUB_TYPE " 
	    			+"  FROM HRM_PAY_ELEMENTS_MST " 
	    			+"  WHERE PAY_ELEMENT_TYPE_ID='"+element_type+"'" 
	    			+"  AND ELEMENT_SUB_TYPE     ='"+element_sub_type+"'" 
	    			+"  ) PAYELE " 
	    			+"ON PAYELE.pay_id=ATTR.PAY_ELEMENT_ID  ORDER BY PAY_ELEMENT_ID";
	    		  System.out.println(sql);
	    				Statement st=con.createStatement();
	    				ResultSet rs=st.executeQuery(sql);
	    				while(rs.next()){
	    					
	    					xml=xml+"<element_id>"+rs.getString("PAY_ELEMENT_ID")+"</element_id>";
		    	 			xml=xml+"<element_name>"+rs.getString("PAY_ELEMENT_NAME")+"</element_name>";
		    	 			xml=xml+"<element_value_type>"+rs.getString("PAY_ELEMENT_VALUE_TYPE")+"</element_value_type>";
		    	 			xml=xml+"<pay_fix_value>"+rs.getInt("PAY_ELEMENT_FIXED_VALUE")+"</pay_fix_value>";
		    	 			xml=xml+"<sub_month>"+rs.getString("RECUR_FOR_SUB_MONTH")+"</sub_month>";
		    	 			xml=xml+"<officespec>"+rs.getString("IS_OFFICE_SPECIFIC")+"</officespec>";
		    	 			xml=xml+"<seq_no>"+rs.getInt("LIST_ORDER_SEQ_NO")+"</seq_no>";
		    	 			xml=xml+"<process_id>"+rs.getString("PROCESS_FLOW_ID")+"</process_id>";
		    	 		
	    					
	    				}
	    				xml=xml+"<flag>success</flag>";
	    			}
	    			catch(Exception e){
	    				System.out.println("Exception"+e.getMessage());
	    			}
	    	 		
	    	 		
	    	 		
	    	 			    	 		xml=xml+"</response>";
	    	 		System.out.println(xml);
	    	 	}
	    	 	 if(command.equalsIgnoreCase("check"))
	    	        {
	    	        	try{
	    	        	//	classcode = request.getParameter("txtClassCode")!=null?request.getParameter("txtClassCode").trim():""; 
	    	        	//	classcode=classcode.replaceAll(" ", "");       
	    	        		element_id=request.getParameter("element_name");
	    	        		String sql="select * from HRM_PAY_ELEMENT_Attr_MST where PAY_ELEMENT_ID='"+element_id+"'" ;
	    	   //     System.out.println(sql);
	    	        	ResultSet rs=null;
	    			Statement st = con.createStatement();
	    			rs=st.executeQuery(sql);
	    			if(rs.next())
	    			{
	    			 xml="<response><command>check</command><flag>existing</flag></response>";
	    			}
	    			else{
	    				xml="<response><command>check</command><flag>Notexisting</flag></response>";
	    			}
	    	        	}
	    	        	catch (Exception e) {
	    	        		xml="<response><status>failure</status></response>";
	    	        		e.printStackTrace();
	    				}
	    	        }
	    	 	else if(command.equals("Update")){	
	    	 		System.out.println("Update");
	    	 		element_id=request.getParameter("element_name");
	    	 		old_element_id=request.getParameter("element_name");
	    	 		element_value_type=request.getParameter("element_value_type");
	    	 		payslip=request.getParameter("payslip");
	    	 		sub_month=request.getParameter("sub_month");
	    	 		appl_IT=request.getParameter("income_tax");
	    	 		appl_PT=request.getParameter("prof_tax");
	    	 		suspended=request.getParameter("suspension");
	    	 		min_gpf=request.getParameter("min_gpf");
	    	 		pension=request.getParameter("pension");
	    	 		appl_dcrg=request.getParameter("dcrg");
	    	 		loss_pay=request.getParameter("loss_pay");
	    	 		date_from=request.getParameter("date");
	    	 		remarks=request.getParameter("remarks");
	    	 		lst_ord=request.getParameter("lst_ord");
	    	 		officespec=request.getParameter("office_spec");
     	 		   System.out.println("element_id "+element_id);
	    	 		System.out.println("element_value_type "+element_value_type);
	    	 		System.out.println("payslip "+payslip);
	    	 		System.out.println("sub_month "+sub_month);
	    	 		System.out.println("appl_IT "+appl_IT);
	    	 		System.out.println("appl_IT "+appl_PT);
	    	 		System.out.println("suspended "+suspended);
	    	 		System.out.println("min_gpf "+min_gpf);
	    	 		System.out.println("pension "+pension);
	    	 		System.out.println("appl_dcrg "+appl_dcrg);
	    	 		System.out.println("loss_pay "+loss_pay);
	    	 		System.out.println("date_from "+date_from);
	    	 		System.out.println("remarks "+remarks);
	    	 		System.out.println("updatedby "+updatedby);
	    	 		System.out.println("ts "+ts);
		    	 		System.out.println("old_element_id "+old_element_id);
		    	 		pay_value=Integer.parseInt(request.getParameter("pay_element_value"));
		    	 	boolean result=false;
		    	 	try{	    	 	
		    	 		cs = con.prepareCall("{call HRM_PAY_ELEMENTS_ATTR_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
		    	 		cs.setString(1, element_id);
			    	 	cs.setString(2, element_value_type);
			    	 	cs.setString(3, payslip);
			    	 	cs.setString(4, sub_month);
			    	 	cs.setString(5, appl_IT);
			    	 	cs.setString(6, appl_PT);
			    	 	cs.setString(7, suspended);
			    		cs.setString(8, min_gpf);
			    	 	cs.setString(9, pension);
			    	 	cs.setString(10, appl_dcrg);
			    	 	cs.setString(11, loss_pay);
			    	 	cs.setString(12, date_from);
			    	 	cs.setString(13, updatedby);
			    	 	cs.setTimestamp(14, ts);
			    	 	cs.setString(15, remarks);
			    	 	cs.setString(16, old_element_id);
			    	 	cs.setString(17, lst_ord);
			    	 	cs.setString(18,"Update");
			    	 	cs.setInt(19,pay_value);
			    	 	cs.setString(20,officespec);
			    	 	cs.registerOutParameter(21, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(19);
		    	 	}
		    	 	catch(SQLException se){
		    	 		se.printStackTrace();
		    	 		se.getMessage();
		    	 	}
		    	 	System.out.println("err_code "+err_code);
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
	    	 		element_id=request.getParameter("element_name");
	    	 		old_element_id=request.getParameter("old_element_id");
	    	 		System.out.println("old_element_id"+old_element_id);
	    	 		try{	    	 	
	    	 			cs = con.prepareCall("{call HRM_PAY_ELEMENTS_ATTR_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			    	 	cs.setString(1, "");
			    	 	cs.setString(2, "");
			    	 	cs.setString(3, "");
			    	 	cs.setString(4, "");
			    	 	cs.setString(5, "");
			    	 	cs.setString(6, "");
			    	 	cs.setString(7, "");
			    		cs.setString(8, "");
			    	 	cs.setString(9, "");
			    	 	cs.setString(10, "");
			    	 	cs.setString(11, "");
			    	 	cs.setString(12, "");
			    	 	cs.setString(13, "");
			    	 	cs.setTimestamp(14, null);
			    	 	cs.setString(15, "");
			    	 	cs.setString(16, old_element_id);
			    		cs.setString(17, "");
			    	 	cs.setString(18, "delete");
			    	 	cs.registerOutParameter(19, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(19);
			    	 	}
			    	 	catch(SQLException se){
			    	 		se.getMessage();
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
	    	 		element_id=request.getParameter("element_name");
	    	 		old_element_id=request.getParameter("old_element_id");
	    	 		try{
	    	 			ps=con.prepareStatement("update HRM_PAY_ELEMENT_ATTR_MST set PROCESS_FLOW_ID='FR'  where PAY_ELEMENT_ID='"+old_element_id+"'");
	    	 			/*cs = con.prepareCall("{call HRM_PAY_ELEMENTS_ATTR_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 			cs.setString(1, "");
			    	 	cs.setString(2, "");
			    	 	cs.setString(3, "");
			    	 	cs.setString(4, "");
			    	 	cs.setString(5, "");
			    	 	cs.setString(6, "");
			    	 	cs.setString(7, "");
			    		cs.setString(8, "");
			    	 	cs.setString(9, "");
			    	 	cs.setString(10, "");
			    	 	cs.setString(11, "");
			    	 	cs.setString(12, "");
			    	 	cs.setString(13, "");
			    	 	cs.setTimestamp(14, null);
			    	 	cs.setString(15, "");
			    	 	cs.setString(16, old_element_id);
			    		cs.setString(17, "");
			    	 	cs.setString(18, "validate");
			    	 	cs.registerOutParameter(19, Types.INTEGER);*/
			    	 	if(ps.execute())
			    	 	err_code=0;
			    	 	}
			    	 	catch(SQLException se){
			    	 		err_code=1;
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
	    	 	else if(command.equalsIgnoreCase("gettingvalue"))
	    	 	{
	    	 		 xml="<response><command>gettingvalue</command>";
	    	 	String  pay_element=request.getParameter("element_name");
	    	 	try {
	    	 		
	    	 	String sql="SELECT PAY_ELEMENT_ID, " 
	    	 	+"  PAY_ELEMENT_VALUE_TYPE, " 
	    	 	+"  LIST_ORDER_SEQ_NO, " 
	    	 	+"  SHOW_IN_PAYSLIP, " 
	    	 	+"  RECUR_FOR_SUB_MONTH, " 
	    	 	+"  APPLICABLE_IT, " 
	    	 	+"  APPLICABLE_PROF_TAX, " 
	    	 	+"  APPLICABLE_SUSPENDED, " 
	    	 	+"  APPLICABLE_MIN_GPF, " 
	    	 	+"  APPLICABLE_PENSION, " 
	    	 	+"  APPLICABLE_DCRG, " 
	    	 	+"  APPLICABLE_LOSS_OF_PAY, " 
	    	 	+"  to_char(EFFECTIVE_DATE_FROM,'dd/mm/yyyy') as EFFECTIVE_DATE_FROM," 
	    	 	+"  UPDATED_BY_USER_ID, " 
	    	 	+"  UPDATED_DATE, " 
	    	 	+"  PROCESS_FLOW_ID, " 
	    	 	+"  REMARKS, " 
	    	 	+"  PAY_ELEMENT_FIXED_VALUE, " 
	    	 	+"  IS_OFFICE_SPECIFIC " 
	    	 	+"FROM HRM_PAY_ELEMENT_ATTR_MST " 
	    	 	+"WHERE pay_element_id='"+pay_element+"'";
	    	 		
	    	 	  
	    	 	
					Statement stm=con.createStatement();
					ResultSet rst=null;
				    rst=stm.executeQuery(sql);
					
					while(rst.next())
					{
						
						   System.out.println("Sql  "+rst.getString("EFFECTIVE_DATE_FROM") );
						xml=xml+"<element_id>"+rst.getString("PAY_ELEMENT_ID")+"</element_id>";
	    	 			
	    	 			xml=xml+"<element_value_type>"+rst.getString("PAY_ELEMENT_VALUE_TYPE")+"</element_value_type>";
	    	 			xml=xml+"<listorder>"+rst.getInt("LIST_ORDER_SEQ_NO")+"</listorder>";
	    	 			xml=xml+"<pay_fix_value>"+rst.getInt("PAY_ELEMENT_FIXED_VALUE")+"</pay_fix_value>";
	    	 			xml=xml+"<sub_month>"+rst.getString("RECUR_FOR_SUB_MONTH")+"</sub_month>";
	    	 			xml=xml+"<officespec>"+rst.getString("IS_OFFICE_SPECIFIC")+"</officespec>";
	    	 			xml=xml+"<payslip>"+rst.getString("SHOW_IN_PAYSLIP")+"</payslip>";
	    	 			xml=xml+"<appit>"+rst.getString("APPLICABLE_IT")+"</appit>";
	    	 			xml=xml+"<apptax>"+rst.getString("APPLICABLE_PROF_TAX")+"</apptax>";
	    	 			xml=xml+"<appsuspend>"+rst.getString("APPLICABLE_SUSPENDED")+"</appsuspend>";
	    	 			xml=xml+"<appgpf>"+rst.getString("APPLICABLE_MIN_GPF")+"</appgpf>";
	    	 			xml=xml+"<applpension>"+rst.getString("APPLICABLE_PENSION")+"</applpension>";
	    	 			xml=xml+"<appdcrg>"+rst.getString("APPLICABLE_DCRG")+"</appdcrg>";
	    	 			xml=xml+"<apploss>"+rst.getString("APPLICABLE_LOSS_OF_PAY")+"</apploss>";
	    	 			xml=xml+"<effectdate>"+rst.getString("EFFECTIVE_DATE_FROM")+"</effectdate>";
	    	 			xml=xml+"<remarks>"+rst.getString("REMARKS")+"</remarks>"; 	 			
	    	 			
	    	 			xml=xml+"<process_id>"+rst.getString("PROCESS_FLOW_ID")+"</process_id>";
						
						
						
						
						
					}
					
					
					xml=xml+"<flag>success</flag>";		    	 	
		    	 	xml=xml+"</response>";
					
					
					
					
					
					
					
					
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	 	
	    	 	
	    	 	
	    	 	
	    	 	
	    	 	
	    	 	
	    	 	}
	    	 	 
	    	 	 
	    	 	 
	    	 	System.out.println(xml);
	    	 	 out.println(xml);
		}
	    
}
