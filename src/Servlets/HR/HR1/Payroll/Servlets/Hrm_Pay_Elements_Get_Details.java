package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

public class Hrm_Pay_Elements_Get_Details extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	    private static final String DOC_TYPE = null;
    public Hrm_Pay_Elements_Get_Details() {
        super();        
    }
	@SuppressWarnings("unchecked")
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection con=null;
		response.setContentType(CONTENT_TYPE);
	    PrintWriter out = response.getWriter();
	    response.setHeader("Cache-Control","no-cache");  
	    HttpSession session=request.getSession(false);
	 	String updatedby=(String)session.getAttribute("UserId");
	 	LoadDriver driver=new LoadDriver();
	 	CallableStatement cs=null; 	
	 	CommonModel model=new CommonModel();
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
	 	
        /*long l=System.currentTimeMillis();
        java.sql.Timestamp ts=new java.sql.Timestamp(l);*/
	 	String command=request.getParameter("command");
	 	if(command.equalsIgnoreCase("getSubType")){
	 		xml="<response><command>SubType</command>";
	 		String element_type_id=request.getParameter("element_type_id");
	 		ArrayList<Object> element_sub_types=new ArrayList<Object>();
	 		element_sub_types=model.getElementSubTypes(element_type_id);
	 		 for(int j=0;j<element_sub_types.size();j+=2){
	 			xml = xml + "<PAY_ELEMENT_SUBTYPE_ID>"+ element_sub_types.get(j)+ "</PAY_ELEMENT_SUBTYPE_ID>";
	 			xml = xml + "<PAY_ELEMENT_SUBTYPE_NAME>"+ element_sub_types.get(j+1)+ "</PAY_ELEMENT_SUBTYPE_NAME>";
	 		 }
	 		 xml=xml+"<flag>success</flag></response>";
	 	}
	 	
	 	if(command.equalsIgnoreCase("getElementNames")){
	 		xml="<response><command>ElementName</command>";
	 		String element_sub_type_id=request.getParameter("element_sub_type_id");
	 		ArrayList<Object> element_names=new ArrayList<Object>();
	 		element_names=model.getElementNames(element_sub_type_id);
	 		 for(int j=0;j<element_names.size();j+=2){
			 xml+="<PAY_ELEMENT_ID>"+element_names.get(j)+"</PAY_ELEMENT_ID><PAY_ELEMENT_NAME>"+element_names.get(j+1)+"</PAY_ELEMENT_NAME>";
			}
	 		xml=xml+"<flag>success</flag></response>";
		}
	      System.out.println("xml="+xml);  	
	        out.print(xml);
	}
}
