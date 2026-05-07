package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Hrm_Pay_Elements_MST extends HttpServlet{
	 /**
	 * 
	 */
	private static final long serialVersionUID = -280975622389200804L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	    public void init(ServletConfig config) throws ServletException {
	        super.init(config);
	    }
	  
	    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    		
		}
	    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			// TODO Auto-generated method stub
	    	Connection con=null;
    		response.setContentType(CONTENT_TYPE);
    	    PrintWriter out = response.getWriter();
    	    response.setHeader("Cache-Control","no-cache");  
    	    HttpSession session=request.getSession(false);
    	 	//String updatedby=(String)session.getAttribute("UserId");
    	 	LoadDriver driver=new LoadDriver();
    	 	CallableStatement cs=null; 	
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
    	 	
	        String command=request.getParameter("command");
    	 	int print_order_seq1=0;
    	 	String element_id="",old_element_id="",element_name="",element_short_name="",element_old_code="",element_type="",element_sub_type="";
    	 	String status="",applicable="",payapplicability="";
    	 	//System.out.println("Command"+command);
    	 	int err_code=0;
    	 	if(command.equals("Add")){	 
    	 		element_id=request.getParameter("element_id");
    	 		old_element_id=request.getParameter("old_element_id");
    	 		element_name=request.getParameter("element_name");
    	 		element_short_name=request.getParameter("element_short_name");
    	 		element_old_code=request.getParameter("element_old_code");
    	 		element_type=request.getParameter("element_type");
    	 		element_sub_type=request.getParameter("element_sub_type");
    	 		print_order_seq1=Integer.parseInt(request.getParameter("printOrder"));
    	 		status = request.getParameter("status");
    	 		applicable = request.getParameter("applicable");
    	 		payapplicability = request.getParameter("payapplicability");
    	 		try{
    	 			//System.out.println("check call "+status+" "+applicable+" "+payapplicability);
	    	 	cs = con.prepareCall("{call HRM_PAY_ELEMENTS_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 	cs.setString(1, element_id);
	    	 	cs.setString(2, element_name);
	    	 	cs.setString(3, element_short_name);
	    	 	cs.setString(4, element_old_code);
	    	 	cs.setString(5, element_type);
	    	 	cs.setString(6, element_sub_type);
	    	 	cs.setString(7, old_element_id);
	    	 	cs.setInt(8, print_order_seq1);
	    	 	cs.setString(9, status);
	    	 	cs.setString(10, applicable);
	    	 	cs.setString(11, payapplicability);
	    	 	cs.setString(12, "insert");
	    	 	cs.registerOutParameter(13, Types.INTEGER);
	    	 	cs.execute();
	    	 	err_code=cs.getInt(13);
	    	 	}
	    	 	catch(SQLException se){
	    	 		se.getMessage();
	    	 	}
	    	 	
	    	 	 xml="<response><command>Add</command>";
	    	 	if(err_code!=0){
	    	 		xml=xml+"<flag>failure</flag>";	
	    	 	}
	    	 	else
	    	 		xml=xml+"<flag>success</flag>";	    	 	
	    	 	xml=xml+"</response>";
    	 	}
    	 	
    	 	else if(command.equals("get")){
    	 		//System.out.println("GEt");
    	 		List<String> element_list=new ArrayList<String>();
    	 		String sql = "";
    	 		String elementType = request.getParameter("elementType");
    	 		String elementSubType = request.getParameter("elementSubType");
    			/*String sql="SELECT * " +
    			"FROM( " +
    			"  (SELECT * FROM HRM_PAY_ELEMENTS_MST ORDER BY pay_element_id " +
    			"  ) mst " +
    			"LEFT OUTER JOIN " +
    			"  (SELECT PAY_ELEMENT_TYPE_ID, " +
    			"    PAY_ELEMENT_TYPE_NAME " +
    			"  FROM HRM_PAY_ELEMENT_TYPES_MST " +
    			"  ) mst1 " +
    			"ON mst.PAY_ELEMENT_TYPE_ID=mst1.PAY_ELEMENT_TYPE_ID) " +
    			"LEFT OUTER JOIN " +
    			"  (SELECT PAY_ELEMENT_SUBTYPE_ID, " +
    			"    PAY_ELEMENT_SUBTYPE_DESC " +
    			"  FROM HRM_PAY_ELEMENT_SUB_TYPES_MST " +
    			"  )a " +
    			"ON mst.ELEMENT_SUB_TYPE=a.PAY_ELEMENT_SUBTYPE_ID";*/
    	 		sql = "SELECT * " +
    	 		"FROM " +
    	 		"  (SELECT * " +
    	 		"  FROM HRM_PAY_ELEMENTS_MST " +
    	 		"  WHERE PAY_ELEMENT_TYPE_ID=? " +
    	 		"  AND ELEMENT_SUB_TYPE     =? " +
    	 		"  ORDER BY pay_element_id " +
    	 		"  )mst " +
    	 		"LEFT OUTER JOIN " +
    	 		"  (SELECT PAY_ELEMENT_TYPE_ID, " +
    	 		"    PAY_ELEMENT_TYPE_NAME " +
    	 		"  FROM HRM_PAY_ELEMENT_TYPES_MST " +
    	 		"  )mst1 " +
    	 		"ON mst.PAY_ELEMENT_TYPE_ID=mst1.PAY_ELEMENT_TYPE_ID " +
    	 		"LEFT OUTER JOIN " +
    	 		"  (SELECT PAY_ELEMENT_SUBTYPE_ID, " +
    	 		"    PAY_ELEMENT_SUBTYPE_DESC " +
    	 		"  FROM HRM_PAY_ELEMENT_SUB_TYPES_MST " +
    	 		"  )a " +
    	 		"ON mst.ELEMENT_SUB_TYPE=a.PAY_ELEMENT_SUBTYPE_ID";
    			try{	    				
    				PreparedStatement preparedStatement = con.prepareStatement(sql);
    				preparedStatement.setString(1, elementType);
    				preparedStatement.setString(2, elementSubType);
    				ResultSet rs=preparedStatement.executeQuery();
    				while(rs.next()){
    					element_list.add(rs.getString("PAY_ELEMENT_ID"));
    					element_list.add(rs.getString("PAY_ELEMENT_NAME"));
    					element_list.add(rs.getString("PAY_ELEMENT_SHORT_NAME"));
    					element_list.add(rs.getString("PAY_ELEMENT_OLD_CODE"));
    					element_list.add(rs.getString("PAY_ELEMENT_TYPE_ID"));
    					element_list.add(rs.getString("PAY_ELEMENT_TYPE_NAME"));
    					element_list.add(rs.getString("ELEMENT_SUB_TYPE"));	
    					element_list.add(rs.getString("PAY_ELEMENT_SUBTYPE_DESC"));
    					element_list.add(rs.getString("PRINT_ORDER_SEQ"));
    					element_list.add(rs.getString("ACTIVE_STATUS"));
    					element_list.add(rs.getString("APPLICABLE_ONLY_TO_DEPTN"));
    					element_list.add(rs.getString("PAY_COM_APPLICABILITY"));
    					element_list.add(rs.getString("PROCESS_FLOW_ID"));
    					
    				}
    			}
    			catch(Exception e){
    				System.out.println("Exception"+e.getMessage());
    			}
    	 		
    	 		xml="<response><command>get</command><flag>success</flag>";
    	 		
    	 		
    	 		for(int i=0;i<element_list.size();i+=13){
    	 			xml=xml+"<element_id>"+element_list.get(i)+"</element_id>";
    	 			xml=xml+"<element_name>"+element_list.get(i+1)+"</element_name>";
    	 			xml=xml+"<element_short_name>"+element_list.get(i+2)+"</element_short_name>";
    	 			xml=xml+"<element_old_code>"+element_list.get(i+3)+"</element_old_code>";
    	 			xml=xml+"<element_type_id>"+element_list.get(i+4)+"</element_type_id>";
    	 			xml=xml+"<element_type_name>"+element_list.get(i+5)+"</element_type_name>";
    	 			xml=xml+"<element_sub_type>"+element_list.get(i+6)+"</element_sub_type>";
    	 			xml=xml+"<element_sub_type_desc>"+element_list.get(i+7)+"</element_sub_type_desc>";
    	 			xml=xml+"<PRINT_ORDER_SEQ>"+element_list.get(i+8)+"</PRINT_ORDER_SEQ>";
    	 			xml=xml+"<ACTIVE_STATUS>"+element_list.get(i+9)+"</ACTIVE_STATUS>";
    	 			xml=xml+"<APPLICABLE_ONLY_TO_DEPTN>"+element_list.get(i+10)+"</APPLICABLE_ONLY_TO_DEPTN>";
    	 			xml=xml+"<PAY_COM_APPLICABILITY>"+element_list.get(i+11)+"</PAY_COM_APPLICABILITY>";
    	 			xml=xml+"<process_flow_id>"+element_list.get(i+12)+"</process_flow_id>";	    	 			
    	 		}
    	 		xml=xml+"</response>";
    	 	}
    	 
    	 	else if(command.equals("Update")){	
    	 		//System.out.println("Update");
    	 		element_id=request.getParameter("element_id");
    	 		old_element_id=request.getParameter("old_element_id");
    	 		element_name=request.getParameter("element_name");
    	 		element_short_name=request.getParameter("element_short_name");
    	 		element_old_code=request.getParameter("element_old_code");
    	 		element_type=request.getParameter("element_type");
    	 		element_sub_type=request.getParameter("element_sub_type");
    	 		print_order_seq1=Integer.parseInt(request.getParameter("printOrder"));
    	 		status = request.getParameter("status");
    	 		applicable = request.getParameter("applicable");
    	 		payapplicability = request.getParameter("payapplicability");
	    	 	try{	    	 	
	    	 	cs = con.prepareCall("{call HRM_PAY_ELEMENTS_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 	cs.setString(1, element_id);
	    	 	cs.setString(2, element_name);
	    	 	cs.setString(3, element_short_name);
	    	 	cs.setString(4, element_old_code);
	    	 	cs.setString(5, element_type);
	    	 	cs.setString(6, element_sub_type);
	    	 	cs.setString(7, old_element_id);
	    	 	cs.setInt(8, print_order_seq1);
	    	 	cs.setString(9, status);
	    	 	cs.setString(10, applicable);
	    	 	cs.setString(11, payapplicability);
	    	 	cs.setString(12, "update");
	    	 	cs.registerOutParameter(13, Types.INTEGER);
	    	 	cs.execute();
	    	 	err_code=cs.getInt(13);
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
    	 	
    	 	
    	 	else if(command.equals("Validate")){	
    	 		//System.out.println("Validate");
    	 		element_id=request.getParameter("element_id");
    	 		old_element_id=request.getParameter("old_element_id");
    	 		element_name=request.getParameter("element_name");
    	 		element_short_name=request.getParameter("element_short_name");
    	 		element_old_code=request.getParameter("element_old_code");
    	 		element_type=request.getParameter("element_type");
    	 		element_sub_type=request.getParameter("element_sub_type");
    	 		print_order_seq1=Integer.parseInt(request.getParameter("printOrder"));
    	 		status = request.getParameter("status");
    	 		applicable = request.getParameter("applicable");
    	 		payapplicability = request.getParameter("payapplicability");
	    	 	try{	    	 	
	    	 	cs = con.prepareCall("{call HRM_PAY_ELEMENTS_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
	    	 	cs.setString(1, element_id);
	    	 	cs.setString(2, element_name);
	    	 	cs.setString(3, element_short_name);
	    	 	cs.setString(4, element_old_code);
	    	 	cs.setString(5, element_type);
	    	 	cs.setString(6, element_sub_type);
	    	 	cs.setString(7, old_element_id);
	    	 	cs.setInt(8, print_order_seq1);
	    	 	cs.setString(9, status);
	    	 	cs.setString(10, applicable);
	    	 	cs.setString(11, payapplicability);
	    	 	cs.setString(12, "validate");
	    	 	cs.registerOutParameter(13, Types.INTEGER);
	    	 	cs.execute();
	    	 	err_code=cs.getInt(13);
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
    	 	else if(command.equals("Delete")){	
    	 		//System.out.println("Delete");
    	 		element_id=request.getParameter("element_id");
    	 		//old_element_id=request.getParameter("old_element_id");
    	 		try{	    	 	
		    	 	cs = con.prepareCall("{call HRM_PAY_ELEMENTS_MST_PROC(?,?,?,?,?,?,?,?,?,?,?,?,?)}");
		    	 	cs.setString(1, element_id);
		    	 	cs.setString(2, "");
		    	 	cs.setString(3, "");
		    	 	cs.setString(4, "");
		    	 	cs.setString(5, "");
		    	 	cs.setString(6, "");
		    	 	cs.setString(7, "");
		    	 	cs.setInt(8, 0);
		    	 	cs.setString(9, "");
		    	 	cs.setString(10, "");
		    	 	cs.setString(11, "");
		    	 	cs.setString(12, "delete");
		    	 	cs.registerOutParameter(13, Types.INTEGER);
		    	 	cs.execute();
		    	 	err_code=cs.getInt(13);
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
    	 	System.out.println(xml);
    	 	 out.println(xml);
		}
	    
}
