package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class GPF_Special_AChead extends HttpServlet{
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	    private static final String DOC_TYPE = null;
	   
	    public void init(ServletConfig config) throws ServletException {
	        super.init(config);
	    }
	  
	    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    		Connection con=null;
	    		System.out.println("spl Head");
	    		response.setContentType(CONTENT_TYPE);
	    	    PrintWriter out = response.getWriter();
	    	    response.setHeader("Cache-Control","no-cache");  
	    	    HttpSession session=request.getSession(false);
	    	 	FileRead_Bean fileRead=new FileRead_Bean();
	    	 	String updatedby=(String)session.getAttribute("UserId");
	    	 	String xml="";
	    	 	try{
		                if(session==null){
		                        xml="<response><command>sessionout</command><flag>sessionout</flag></response>";
		                        out.println(xml);
		                        out.close();
		                        return;
		                }
		               
		                	
		        }catch(Exception e){
		                //System.out.println("Redirect Error :"+e);
		        }
	    	 	
		        long l=System.currentTimeMillis();
		        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	    	 	String command=request.getParameter("command");
	    	 	ArrayList<Object> getAcHead_lst=new ArrayList<Object>();
	    	 	int ac_head=0;
	    	 	String desc="";
	    	 	System.out.println("Command"+command);
	    	 	if(command.equals("Add")){	 
	    	 		
	    	 		ac_head=Integer.parseInt(request.getParameter("ac_head"));
	    	 		desc=request.getParameter("desc");
		    	 	String result=fileRead.setAccountHead(ac_head,updatedby,ts,desc);
		    	 	System.out.println("result"+result);
		    	 	 xml="<response><command>Add</command>";
		    	 	if(result=="true"){
		    	 		xml=xml+"<flag>success</flag>";	
		    	 	}
		    	 	else
		    	 		xml=xml+"<flag>failure</flag>";		    	 	
		    	 	xml=xml+"</response>";
	    	 	}
	    	 	
	    	 	else if(command.equals("get")){
	    	 		System.out.println("Get method");
	    	 		xml="<response><command>get</command><flag>success</flag>";
	    	 		getAcHead_lst=fileRead.getSpecilaAccountHeads();
	    	 		for(int i=0;i<getAcHead_lst.size();i+=3){
	    	 			xml=xml+"<serial_no>"+getAcHead_lst.get(i)+"</serial_no>";
	    	 			xml=xml+"<achead>"+getAcHead_lst.get(i+1)+"</achead>";
	    	 			xml=xml+"<desc>"+getAcHead_lst.get(i+2)+"</desc>";
	    	 			/*xml=xml+"<updated_by>"+getAcHead_lst.get(i+1)+"</updated_by>";
	    	 			xml=xml+"<updated_date>"+getAcHead_lst.get(i+2)+"</updated_date>";*/
	    	 		}
	    	 		xml=xml+"</response>";
	    	 	}
	    	 
	    	 	else if(command.equals("Update")){	  
	    	 		System.out.println("Update method");
	    	 		ac_head=Integer.parseInt(request.getParameter("ac_head"));
	    	 		int old_ac_head=Integer.parseInt(request.getParameter("old_ac_head"));
	    	 		String desc1=request.getParameter("new_desc");
		    	 	int result=fileRead.setUpdateAccountHead(ac_head,old_ac_head,desc1);
		    	 	 xml="<response><command>Update</command>";
		    	 	if(result==0){
		    	 		xml=xml+"<flag>failure</flag>";	
		    	 	}
		    	 	else
		    	 		xml=xml+"<flag>success</flag>";		    	 	
		    	 	xml=xml+"</response>";
	    	 	}
	    	 	 out.println(xml);
		System.out.println("Xml="+xml);
	    }
	    
}
