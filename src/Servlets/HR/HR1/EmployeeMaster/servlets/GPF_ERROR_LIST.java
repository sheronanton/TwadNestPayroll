package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import java.util.ArrayList;
import java.util.ResourceBundle;


public class GPF_ERROR_LIST extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    public GPF_ERROR_LIST() {
        super();
      
    }


    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        System.out.println("servlet called");
        String strCommand = ""; 
        String xml="",file_type="";
        response.setContentType(CONTENT_TYPE);
        PrintWriter pw=response.getWriter();    
        Integer OffId=0,accId=0,Ac_mnth=0,Ac_year=0;
        ArrayList<Object> records=new ArrayList<Object>();
        HttpSession session=request.getSession(true);
        try
        {
          strCommand = request.getParameter("command");      
          System.out.println("strCommand"+strCommand);
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
        try{
      if(strCommand.equals("Show") || strCommand.equals("Error"))
            {
            xml="<response><command>Error</command>";
            OffId=Integer.parseInt(request.getParameter("txtOffId"));
            accId=Integer.parseInt(request.getParameter("unit_name"));
            Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
            Ac_year=Integer.parseInt(request.getParameter("ac_year"));
            file_type=request.getParameter("file_type");
            }
                               
             
            FileRead_Bean fr=new FileRead_Bean();
            ArrayList arr_emp=new ArrayList();
            arr_emp=fr.checkForErrorList(file_type,accId,Ac_year,Ac_mnth,1);
          
            ArrayList eligible=new ArrayList();
            eligible=fr.checkForErrorList(file_type,accId,Ac_year,Ac_mnth,2);
            
            ArrayList eligible_relmmyy=new ArrayList();
            eligible_relmmyy=fr.checkForErrorList(file_type,accId,Ac_year,Ac_mnth,3);
        
            session.setAttribute("emp_avail",arr_emp);
            session.setAttribute("eligible",eligible);
            session.setAttribute("eligible_relmmyy",eligible_relmmyy);
            
            if(arr_emp.size()==0 && eligible.size()==0 && eligible_relmmyy.size()==0)
            	xml=xml+"<result>Valid</result>";
            else
            	xml=xml+"<result>NotValid</result>";
            xml+="<flag>success</flag>";
            xml=xml+"</response>";
            System.out.println("XML:"+xml);
            pw.print(xml);
            pw.close();
    }
	
    catch(Exception e){        
        System.out.println("exception in the failure of load"+ e);
    }
    
}
}