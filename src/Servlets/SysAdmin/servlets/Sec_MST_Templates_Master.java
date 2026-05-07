package Servlets.SysAdmin.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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

public class Sec_MST_Templates_Master extends HttpServlet{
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
	    	 //	FileRead_Bean fileRead=new FileRead_Bean();
	    	 	String updatedby=(String)session.getAttribute("UserId");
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
	    	 	
		        long l=System.currentTimeMillis();
		        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	    	 	String command=request.getParameter("command");
	    	 	String template_name="";
	    	 	int template_id=0;
	    	 //	System.out.println("Command"+command);
	    	 	int err_code=0;
	    	 	if(command.equals("Add")){	 
	    	 		template_name=request.getParameter("template_name");
	    	 		boolean result=false;
		    	 	try{	    	 	
		    	 	cs = con.prepareCall("{call Sec_MST_Templates_Master(?,?,?,?,?,?)}");
		    	 	cs.setString(1, "");
		    	 	cs.setString(2, template_name);
		    	 	cs.setString(3, updatedby);
		    	 	cs.setTimestamp(4, ts);
		    	 	cs.setString(5, "insert");
		    	 	cs.registerOutParameter(6, Types.INTEGER);
		    	 	cs.execute();
		    	 	err_code=cs.getInt(6);
		    	 	}
		    	 	catch(SQLException se){
		    	 	//	se.getMessage();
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
	    	 	//	System.out.println("GEt");
	    	 		ArrayList element_list=new ArrayList();
	    			String sql="SELECT * from SEC_MST_TEMPLATES order by ROLE_TEMPLATE_ID" ;
	    			try{
	    				Statement st=con.createStatement();
	    				ResultSet rs=st.executeQuery(sql);
	    				while(rs.next()){
	    					element_list.add(rs.getString("ROLE_TEMPLATE_ID"));
	    					element_list.add(rs.getString("ROLE_TEMPLATE_NAME"));
	    				}
	    			}
	    			catch(Exception e){
	    				//System.out.println("Exception"+e.getMessage());
	    			}
	    	 		
	    	 		xml="<response><command>get</command><flag>success</flag>";
	    	 		
	    	 		
	    	 		for(int i=0;i<element_list.size();i+=2){
	    	 			xml=xml+"<template_id>"+element_list.get(i)+"</template_id>";
	    	 			xml=xml+"<template_name>"+element_list.get(i+1)+"</template_name>";
	    	 		}
	    	 		xml=xml+"</response>";
	    	 	}
	    	 
	    	 	else if(command.equals("Update")){	
	    	 		//System.out.println("Update");
	    	 		template_id=Integer.parseInt(request.getParameter("template_id"));
	    	 		template_name=request.getParameter("template_name");
	    	 		try{	    	 	
	    	 			cs = con.prepareCall("{call Sec_MST_Templates_Master(?,?,?,?,?,?)}");
			    	 	cs.setInt(1, template_id);
			    	 	cs.setString(2, template_name);
			    	 	cs.setString(3, updatedby);
			    	 	cs.setTimestamp(4, ts);
			    	 	cs.setString(5, "update");
			    	 	cs.registerOutParameter(6, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(6);
		    	 	}
		    	 	catch(SQLException se){
		    	 	//	se.getMessage();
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
	    	 	//	System.out.println("Delete");
	    	 		template_id=Integer.parseInt(request.getParameter("template_id"));
	    	 		//old_element_id=request.getParameter("old_element_id");
	    	 		try{	    	 	
	    	 			cs = con.prepareCall("{call Sec_MST_Templates_Master(?,?,?,?,?,?)}");
			    	 	cs.setInt(1, template_id);
			    	 	cs.setString(2, "");
			    	 	cs.setString(3, "");
			    	 	cs.setTimestamp(4, ts);
			    	 	cs.setString(5, "delete");
			    	 	cs.registerOutParameter(6, Types.INTEGER);
			    	 	cs.execute();
			    	 	err_code=cs.getInt(6);
			    	 	}
			    	 	catch(SQLException se){
			    	 		//se.getMessage();
			    	 	}
			    	 	
			    	 	 xml="<response><command>delete</command>";
			    	 	if(err_code!=0){
			    	 		xml=xml+"<flag>failure</flag>";	
			    	 	}
			    	 	else
			    	 		xml=xml+"<flag>success</flag>";		    	 	
			    	 	xml=xml+"</response>";
	    	 	}
	    	 //	System.out.println(xml);
	    	 	 out.println(xml);
		}
	    
}