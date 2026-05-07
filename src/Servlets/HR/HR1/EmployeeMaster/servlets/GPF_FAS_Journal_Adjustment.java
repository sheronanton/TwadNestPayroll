package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.GPFModel;

public class GPF_FAS_Journal_Adjustment extends HttpServlet {
	
	
	 public void init(ServletConfig config) throws ServletException {
		  super.init(config);
	        
	    }
	 public void doGet(HttpServletRequest request, 
             HttpServletResponse response)throws ServletException, IOException{
		 	System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
		    String xml="";
		    response.setContentType("text/xml");
	        PrintWriter out = response.getWriter();
	        String command=request.getParameter("command");
	       System.out.println("^^^^^^^^^^^^^^^^^^^^^"+command);
	        GPFModel gpfModel=new GPFModel();
	        if(command.equalsIgnoreCase("submitDetails"))
	        {
		 	try
		 	{
		 	String acc_unit=request.getParameter("acc_unit");
	        String ac_year=request.getParameter("ac_year");
	        String ac_month=request.getParameter("ac_month");
	        String ac_head_code=request.getParameter("ac_head_code");
	        Integer tobeMonth=Integer.parseInt(request.getParameter("tobeMonth"));
	        Integer tobeYear=Integer.parseInt(request.getParameter("tobeYear"));
	       // Integer actualMonth=Integer.parseInt(request.getParameter("actualMonth"));
	      //  Integer actualyear=Integer.parseInt(request.getParameter("actualyear"));
	        String JRNL_refNo=request.getParameter("JRNL_refNo");
	        String remarks=request.getParameter("remarks");
	    	HttpSession session =request.getSession(true);
				String update_user=(String)session.getAttribute("UserId");
	        int flag=0;
	        try {
				flag=gpfModel.updateJournalAdjustment(acc_unit,ac_year,ac_month,ac_head_code,tobeMonth,tobeYear,JRNL_refNo,remarks,update_user);
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
	        xml = "<response><command>AccountUnit</command>";
	        xml = xml + "<flag>"+flag+"</flag>";
	        xml=xml+"</response>";
	        
		 	}
		 	catch(Exception e)
		 	{
		 		System.out.println("The Error in*******"+e);
		 	}
	        }
	        else if(command.equalsIgnoreCase("headcode"))
	        {
	          	String acc_unit=request.getParameter("acc_unit");
		        String ac_year=request.getParameter("ac_year");
		        String ac_month=request.getParameter("ac_month");
		        ArrayList headcodes=gpfModel.getAccountHeadCodes(acc_unit,ac_year,ac_month);
		        xml = "<response><command>headcodes</command>";
        		for(int i=0;i<headcodes.size();i++)
	        	{
        			xml = xml + "<headcode>"+headcodes.get(i)+"</headcode>";
 	       
 	     
	        	}
        	    xml=xml+"</response>";
	        }
	        
	        else
	        {
	        	String acc_unit=request.getParameter("acc_unit");
		        String ac_year=request.getParameter("ac_year");
		        String ac_month=request.getParameter("ac_month");
	        	String acc_head_code=request.getParameter("headcode");
	        	ArrayList arr=gpfModel.getTotalValues(acc_head_code,acc_unit,ac_year,ac_month);
	        	String headcode_desc=gpfModel.getHeadCodeDesc(acc_head_code);
	        	ArrayList arr1=gpfModel.tobeMadeMonthYear(acc_head_code,acc_unit,ac_year,ac_month);
	        	 xml = "<response><command>loaddata</command>";
	        		if(arr.size()!=0)
		        	{
	 	         xml = xml + "<upData>"+arr.get(0)+"</upData>";
	 	        xml = xml + "<trialData>"+arr.get(1)+"</trialData>";
	 	        xml = xml + "<Diff>"+arr.get(2)+"</Diff>";
	 	        xml=xml+"<headDesc>"+headcode_desc+"</headDesc>";
	 	        xml=xml+"<toBeMonth>"+arr1.get(0)+"</toBeMonth>";
	 	       xml=xml+"<toBeYear>"+arr1.get(1)+"</toBeYear>";
	 	         xml=xml+"</response>";
		        	}
	        		else
	        		{
	        			 xml = xml + "<upData>"+0+"</upData>";
	     	 	        xml = xml + "<trialData>"+0+"</trialData>";
	     	 	        xml = xml + "<Diff>"+0+"</Diff>";
	     	 	         xml=xml+"</response>";
	        		}
	        	
	        }
	        System.out.println("$$$$$$$$$$$$$$$$$$$"+xml);
		 	out.println(xml);
	 }

}
