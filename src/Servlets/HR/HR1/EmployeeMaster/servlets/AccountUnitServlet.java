package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;
import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;

import java.util.ArrayList;

public class AccountUnitServlet extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        String office_lvl="",fin_year="";
        Integer office_id=0;
        String xml="";
        HttpSession session=request.getSession(true);
        String userId=(String)session.getAttribute("UserId");
        ArrayList account_units=new ArrayList();
        try
        {
        office_lvl=request.getParameter("office_lvl");
        office_id=Integer.parseInt(request.getParameter("office_id"));
        fin_year=request.getParameter("fin_year");
        FileRead_Bean fileReadBean=new FileRead_Bean();
        account_units=fileReadBean.getAccountUnits(fin_year,office_id,office_lvl,userId);
        if(account_units.size()!=0){
        xml = "<response><command>AccountUnit</command>";
        xml = xml + "<flag>success</flag>";
        for (int i = 0; i < account_units.size(); i += 2) {
            xml = xml + "<acc_unit_id>" + account_units.get(i) + "</acc_unit_id>";
            xml = xml + "<acc_unit_name>" + account_units.get(i + 1) + "</acc_unit_name>";
        }
        xml = xml + "</response>";
        System.out.println("xml"+xml);
       
        
        }
        }
        catch(Exception e){
            System.out.println("Exception &&&&&&&"+e.getMessage());
        }
        out.print(xml);
    }
}
