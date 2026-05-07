package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Servlets.HR.HR1.EmployeeMaster.Model.GPFModel;

public class GPFCheckUploaded extends HttpServlet{
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	 private Connection connection=null; 
	 public void init(ServletConfig config) throws ServletException {
	        super.init(config);
	    }
	 public void doGet(HttpServletRequest request, 
             HttpServletResponse response) throws ServletException, IOException     {
		     response.setContentType(CONTENT_TYPE);
		     PrintWriter out = response.getWriter();
		     response.setHeader("Cache-Control","no-cache"); 
		     String subfilename=request.getParameter("q");
		     String filetype=request.getParameter("filetype");
		     String acc_year=subfilename.substring(6,8);
		        acc_year="20"+acc_year;
		  		String acc_month=subfilename.substring(4,6);
		  		String acc_unit=subfilename.substring(1,4);
		  		acc_unit=subfilename.substring(subfilename.length()-11,subfilename.length()-8);
		  		acc_month=subfilename.substring(subfilename.length()-8,subfilename.length()-6);
		  		acc_year=subfilename.substring(subfilename.length()-6,subfilename.length()-4);
		  		acc_year="20"+acc_year;
		     
		     GPFModel gm=new GPFModel();
		     String from=null;
		     boolean res=gm.checkUpload(acc_unit,acc_month,acc_year,filetype,from);
		     boolean res1=gm.checkUploadValidated(acc_unit,acc_month,acc_year,filetype);
		     String xml="<response><command>get</command>";
		     xml=xml+"<flag>"+res+"</flag>";
		     xml=xml+"<validate>"+res1+"</validate>";
		     xml=xml+"</response>";
		     System.out.println("XXXMMLL:"+xml);
		     out.println(xml);
	 }


}