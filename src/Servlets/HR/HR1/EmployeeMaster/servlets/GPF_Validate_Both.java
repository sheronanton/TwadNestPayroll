package Servlets.HR.HR1.EmployeeMaster.servlets;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import java.sql.Timestamp;

import java.util.ArrayList;

import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

public class GPF_Validate_Both extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        System.out.println("********GPF Validate Both?????????????????");
	        response.setContentType(CONTENT_TYPE);
	        PrintWriter out = response.getWriter();
	        String strCommand = "",file_type; 
            String xml="";
            HttpSession session =request.getSession(false);
            response.setContentType("text/xml");
            response.setHeader("Cache-Control","no-cache");
            
            Integer OffId=0,accId=0,Ac_mnth=0,Ac_year=0;
            Integer tot_sub,tot_ref,tot_TB_sub,tot_TB_ref,tot_excl_sub,tot_excl_ref,tot_incl_sub,tot_incl_ref;
            
            OffId=Integer.parseInt(request.getParameter("txtOffId"));
            accId=Integer.parseInt(request.getParameter("unit_name"));
            Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
            Ac_year=Integer.parseInt(request.getParameter("ac_year"));
            file_type=request.getParameter("Val_Type");
            
            tot_sub=Integer.parseInt(request.getParameter("total_asper_form_sub"));
            tot_ref=Integer.parseInt(request.getParameter("total_asper_form_ref"));
            tot_TB_sub=Integer.parseInt(request.getParameter("total_asper_TB_sub"));
            tot_TB_ref=Integer.parseInt(request.getParameter("total_asper_TB_ref"));
            tot_excl_sub=Integer.parseInt(request.getParameter("total_asper_excl_jrnl_sub"));
            tot_excl_ref=Integer.parseInt(request.getParameter("total_asper_excl_jrnl_ref"));
            tot_incl_sub=Integer.parseInt(request.getParameter("total_asper_incl_jrnl_sub"));
            tot_incl_ref=Integer.parseInt(request.getParameter("total_asper_incl_jrnl_ref"));
            FileRead_Bean fileread=new FileRead_Bean();
            
            String result=fileread.setValidate1(OffId,accId,Ac_year,Ac_mnth,file_type,session,tot_sub,tot_ref,tot_TB_sub,tot_TB_ref,tot_excl_sub,tot_excl_ref,tot_incl_sub,tot_incl_ref);
            
        xml="<response><command>Validate</command>";
        if(result.equals("Fail"))
            xml=xml+"<result>Fail</result>";
        else if(result.equals("Success"))
            xml=xml+"<result>Success</result>";
        else if(result.equals("Already"))
        	xml=xml+"<result>Already</result>";
        else if(result.equals("Duplicate")){
        	xml=xml+"<result>Duplicate</result>";
        	String values[]=result.split(",");
        	xml=xml+"<gpf_no>"+values[1]+"</gpf_no>";
        }
        else if(result.equals("Wrong")){
        	xml=xml+"<result>Wrong</result>";
        }
        else{
        	xml=xml+"<result>Wrong_Verify</result>";
        }
        
        xml+="<flag>success</flag>";
        xml=xml+"</response>";
        System.out.println(xml);
        out.println(xml);
    }
}
