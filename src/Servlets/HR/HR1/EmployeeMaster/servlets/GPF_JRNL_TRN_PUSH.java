package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;


public class GPF_JRNL_TRN_PUSH extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
    public GPF_JRNL_TRN_PUSH() {
        super();
        
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 System.out.println("servlet called");
	     response.setContentType(CONTENT_TYPE);
	     PrintWriter pw=response.getWriter();
	     int total_sub,total_ref,trial_sub,trial_ref,diff_sub,diff_ref,accode_sub,accode_ref;
	     int acc_unit,ac_month,ac_year;
	     String fileType="";
	     int total[]=new int[10],trial[]=new int[10],ac_code[],diff[]=new int[10];
	     
	     
	     acc_unit=Integer.parseInt(request.getParameter("Acc_unit_id"));
	     ac_month=Integer.parseInt(request.getParameter("ac_month"));
	     ac_year=Integer.parseInt(request.getParameter("ac_year"));
	     fileType=request.getParameter("fileType");
	   //  values=request.getParameterValues("values");
	     if(fileType.equals("s")){
	    	 ac_code=new int[2];
		     total[0]=Integer.parseInt(request.getParameter("total_sub"));
		     total[1]=Integer.parseInt(request.getParameter("total_ref"));
		     trial[0]=Integer.parseInt(request.getParameter("trial_sub"));
		     trial[1]=Integer.parseInt(request.getParameter("trial_ref"));
		     diff[0]=Integer.parseInt(request.getParameter("diff_sub"));
		     diff[1]=Integer.parseInt(request.getParameter("diff_ref"));
		     ac_code[0]=Integer.parseInt(request.getParameter("ac_code"));
		     ac_code[1]=Integer.parseInt(request.getParameter("ac_code1"));
	     }
	     else{
	    	 ac_code=new int[1];
	    	 total[0]=Integer.parseInt(request.getParameter("total"));
		     //total[1]=Integer.parseInt(request.getParameter("total_ref"));
		     trial[0]=Integer.parseInt(request.getParameter("trial"));
		    // trial[1]=Integer.parseInt(request.getParameter("trial_ref"));
		     diff[0]=Integer.parseInt(request.getParameter("diff"));
		    // diff[1]=Integer.parseInt(request.getParameter("diff_ref"));
		     ac_code[0]=Integer.parseInt(request.getParameter("ac_code"));
		   //  ac_code[1]=Integer.parseInt(request.getParameter("ac_code1"));
	     }
	     FileRead_Bean fileread=new FileRead_Bean();
	     fileread.getPush(total,trial,ac_code,diff,acc_unit,ac_month,ac_year);
		
	}

}
