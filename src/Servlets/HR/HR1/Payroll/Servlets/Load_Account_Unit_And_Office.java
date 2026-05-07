package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class Load_Account_Unit_And_Office
 */
public class Load_Account_Unit_And_Office extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 private static final String CONTENT_TYPE = "text/xml; charset=UTF-8";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Load_Account_Unit_And_Office() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 try
	        {
	            HttpSession session=request.getSession(false);
	            if(session==null)
	            {
	                
	                  System.out.println(request.getContextPath()+"/index.jsp");              
	                  response.sendRedirect(request.getContextPath()+"/index.jsp");
	                return;
	            }
	            System.out.println(session);
	                
	        }catch(Exception e)
	        {
	        System.out.println("Redirect Error :"+e);
	        }
	        
	        
	        int employee_id=0;
	        
	        HttpSession session=request.getSession(false);
	        UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");          
	        System.out.println("user id::"+empProfile.getEmployeeId());
	        employee_id=empProfile.getEmployeeId();
	        
	        
	        
	  
	        Connection con=null;
	        ResultSet rs=null,rs2=null,rs3=null,rsbank=null;
	        PreparedStatement ps=null,ps2=null,ps3=null,psbank=null;
	        //String xml="";
	        response.setContentType(CONTENT_TYPE);
	        response.setHeader("Cache-Control","no-cache");
	        PrintWriter out = response.getWriter();
	        String strCommand="";
	        try 
	        {
	                               ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                               String ConnectionString="";

	                               String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
	                               String strdsn=rs1.getString("Config.DSN");
	                               String strhostname=rs1.getString("Config.HOST_NAME");
	                               String strportno=rs1.getString("Config.PORT_NUMBER");
	                               String strsid=rs1.getString("Config.SID");
	                               String strdbusername=rs1.getString("Config.USER_NAME");
	                               String strdbpassword=rs1.getString("Config.PASSWORD");
//	                               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	                               Class.forName(strDriver.trim());
	                               con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
	        }
	        catch(Exception e)
	        {
	             System.out.println("Exception in opening connection :"+e);
	             //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");

	        }
	       
	        try 
	        {
	            strCommand=request.getParameter("Command");
	            System.out.println("assign..here command..."+strCommand);
	           
	        }
	        
	        catch(Exception e) 
	        {
	            System.out.println("Exception in assigning..."+e);
	        } 
		
		
		
		if(strCommand.equalsIgnoreCase("LoadUnitWise_Office")) 
	        {
	            String CONTENT_TYPE = "text/xml; charset=windows-1252";
	            response.setContentType(CONTENT_TYPE);
	            String xml="";
	            xml="<response><command>"+strCommand+"</command>";
	            
	            int cmbAcc_UnitCode=0;
	             try{
	             cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
	             }
	             catch(Exception e){System.out.println("Exception to catch account head ");}
	            try {
	                    ps=con.prepareStatement("select ACCOUNTING_FOR_OFFICE_ID,b.OFFICE_NAME from FAS_MST_ACCT_UNIT_OFFICES a," +
	                    "COM_MST_OFFICES b where a.ACCOUNTING_FOR_OFFICE_ID=b.OFFICE_ID and a.ACCOUNTING_UNIT_ID=? ");
	                    ps.setInt(1,cmbAcc_UnitCode);
	                    rs=ps.executeQuery();
	                    int cnt=0;
	                    
	                    while(rs.next())
	                    {
	                        xml=xml+"<offid>"+rs.getInt("ACCOUNTING_FOR_OFFICE_ID")+"</offid>";
	                        xml=xml+"<offname>"+rs.getString("OFFICE_NAME")+"</offname>";
	                        cnt++;
	                    }
	                    if(cnt!=0)
	                        xml=xml+"<flag>success</flag>";
	                    else
	                        xml=xml+"<flag>failure</flag>";
	                }
	               catch(Exception e)
	               {
	               System.out.println("catch..HERE.in load head code."+e);
	               xml=xml+"<flag>failure</flag>";
	               }
	           xml=xml+"</response>";
	           System.out.println(xml);
	           out.println(xml);
	        }
		
		
	
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
