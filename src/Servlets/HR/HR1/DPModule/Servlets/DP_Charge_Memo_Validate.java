package Servlets.HR.HR1.DPModule.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DP_Charge_Memo
 */
public class DP_Charge_Memo_Validate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";     
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DP_Charge_Memo_Validate () {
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
	        
	      
	        
	        /** Variables Declaration */
	        Connection con=null;
	        ResultSet rs=null;
	        PreparedStatement ps=null;
	        
	        ResultSet rs2=null,rs3=null;
	        PreparedStatement ps2=null,ps3=null;
	        
	      
	      
	        /** Database Connection */
	           try {
	                                ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                                String ConnectionString="";

	                                String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
	                                String strdsn=rs1.getString("Config.DSN");
	                                String strhostname=rs1.getString("Config.HOST_NAME");
	                                String strportno=rs1.getString("Config.PORT_NUMBER");
	                                String strsid=rs1.getString("Config.SID");
	                                String strdbusername=rs1.getString("Config.USER_NAME");
	                                String strdbpassword=rs1.getString("Config.PASSWORD");
//	                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	                                Class.forName(strDriver.trim());
	                                con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
	               }
	               catch(Exception e)
	               {
	                   System.out.println("Exception in opening connection :"+e);                      
	               }
	               
	               
	        
	        /** Set Content Type */
	        response.setContentType(CONTENT_TYPE);
	        response.setHeader("Cache-Control","no-cache");
	        PrintWriter out = response.getWriter();
	        
	        
	        
	        /** Variables Declaration */
	       
	       
	        String xml="";
	        String strCommand="";  
	        
	        strCommand=request.getParameter("command");
	        if(strCommand.equalsIgnoreCase("empdetails") ) 
	        {
	        	 int empId=0;
	        	 
	        	 empId=Integer.parseInt(request.getParameter("empid"));
	            
	              xml="<response><command>empdetails</command>";
	             
	                    try {
	                    	String sql="select emp_Name,cc.designation_id,d.desi from \n"+
	                    		"	(SELECT employee_id AS empid,  \n"+
								 "   gpf_no,  \n"+
								  "  (employee_name  \n"+
								  "  ||'.'  \n"+
								 "   ||employee_initial)                 AS EMP_NAME, \n"+ 
								  "  TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob  \n"+
								  "  FROM hrm_mst_employees where  employee_id=?)b \n"+ 
							     "  left outer join \n"+
							     " (select designation_id,employee_id as empid FROM HRM_EMP_CURRENT_POSTING)cc \n"+
                                " on cc.empid=b.empid \n"+
                                " left outer join  \n"+
                                " (select designation_id,DESIGNATION as desi FROM HRM_MST_DESIGNATIONS)d  \n"+
                                " on cc.DESIGNATION_ID=d.DESIGNATION_ID  \n"+
                                "  ORDER BY emp_name ";
	                    	
	                    	
	                    	ps=con.prepareStatement(sql);
	                    	ps.setInt(1, empId);
	                    	rs=ps.executeQuery();
	                    	int count=0;
	                    	if(rs.next())
	                    	{
	                    		 xml= xml+"<empname>"+rs.getString("emp_Name")+"</empname>";
	                    		 xml= xml+"<designationid>"+rs.getInt("designation_id")+"</designationid>";
	                    		 xml= xml+"<designation>"+rs.getString("desi")+"</designation>";
	                    		 count++;
	                    	}
	                    		
	                    	if(count>0)
	                    		 xml=xml+"<flag>success</flag>";
	                    	else
	                    		 xml=xml+"<flag>nodata</flag>";
	                    }catch(Exception e){}
	        }
	        else if(strCommand.equalsIgnoreCase("loaddata") ) 
	        {
	        	
	            
	              xml="<response><command>loaddata</command>";
	             
	                    try {
	                    	String sql="select distinct aa.employee_id,b.EMP_NAME from  \n"+
                                    " (select employee_id from HRM_DP_CHARGE_MEMO_TRN where process_flow_id!='FR')aa \n"+
	                    		 "	left outer join \n"+
	                    		 "	(SELECT employee_id AS empid,  \n"+
	                    		 "  gpf_no,   \n"+
	                    		 "   (employee_name  \n"+
	                    		 "   ||'.'  \n"+
	                    		 "   ||employee_initial)                 AS EMP_NAME, \n"+ 
	                    		 "   TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob  \n"+
	                    		 " FROM hrm_mst_employees \n"+
	                    		 " )b  \n"+
	                    		 " on aa.employee_id=b.empid";
	                    	
	                    	
	                    	ps=con.prepareStatement(sql);
	                    
	                    	rs=ps.executeQuery();
	                    	int count=0;
	                    	while(rs.next())
	                    	{
	                    		 xml= xml+"<empname>"+rs.getString("EMP_NAME")+"</empname>";
	                    		 xml= xml+"<empid>"+rs.getInt("employee_id")+"</empid>";
	                    		 count++;
	                    	}
	                    		
	                    	if(count>0)
	                    		 xml=xml+"<flag>success</flag>";
	                    	else
	                    		 xml=xml+"<flag>nodata</flag>";
	                    }catch(Exception e){}
	        }
	        else if(strCommand.equalsIgnoreCase("loadmemoid") ) 
	        {
	        	
	            
	              xml="<response><command>loadmemoid</command>";
	             
	                    try {
	                    	 int empId=0;
	        	        	 
	        	        	 empId=Integer.parseInt(request.getParameter("empid"));
	                    	String sql="select CHARGE_MEMO_ID from HRM_DP_CHARGE_MEMO_TRN where process_flow_id!='FR' and employee_id=?";
	                    	
	                    	
	                    	ps=con.prepareStatement(sql);
	                    	ps.setInt(1, empId);
	                    	rs=ps.executeQuery();
	                    	int count=0;
	                    	while(rs.next())
	                    	{
	                    		 xml= xml+"<memoid>"+rs.getInt("CHARGE_MEMO_ID")+"</memoid>";
	                    		 
	                    		 count++;
	                    	}
	                    		
	                    	if(count>0)
	                    		 xml=xml+"<flag>success</flag>";
	                    	else
	                    		 xml=xml+"<flag>nodata</flag>";
	                    }catch(Exception e){}
	        }
	        else if(strCommand.equalsIgnoreCase("loadmemodetails") ) 
	        {
	        	
	            
	              xml="<response><command>loadmemodetails</command>";
	             
	                    try {
	                    	 int empId=0,memoId=0;
	        	        	 
	        	        	 empId=Integer.parseInt(request.getParameter("empid"));
	        	        	 memoId=Integer.parseInt(request.getParameter("memoid"));
	                    	String sql="select CHARGE_MEMO_NO,to_char(CHARGE_MEMO_DATE,'dd/MM/yyyy') as CHARGE_MEMO_DATE,CHARGE_MEMO_GIST,AUTHORITY_NAME,AUTHORITY_DESIG,REMARKS,TYPE_OF_CHARGE from HRM_DP_CHARGE_MEMO_TRN where  employee_id=? and CHARGE_MEMO_ID=?";
	                    	
	                    	
	                    	ps=con.prepareStatement(sql);
	                    	ps.setInt(1, empId);
	                    	ps.setInt(2,memoId);
	                    	rs=ps.executeQuery();
	                    	int count=0;
	                    	while(rs.next())
	                    	{
	                    		 xml= xml+"<memono>"+rs.getString("CHARGE_MEMO_NO")+"</memono>";
	                    		 xml= xml+"<memodate>"+rs.getString("CHARGE_MEMO_DATE")+"</memodate>";
	                    		 xml= xml+"<memogist>"+rs.getString("CHARGE_MEMO_GIST")+"</memogist>";
	                    		 xml= xml+"<authname>"+rs.getString("AUTHORITY_NAME")+"</authname>";
	                    		 xml= xml+"<authdesig>"+rs.getString("AUTHORITY_DESIG")+"</authdesig>";
	                    		 xml= xml+"<remarks>"+rs.getString("REMARKS")+"</remarks>";
	                    		 xml= xml+"<naturememo>"+rs.getString("TYPE_OF_CHARGE")+"</naturememo>";
	                    		 count++;
	                    	}
	                    		
	                    	if(count>0)
	                    		 xml=xml+"<flag>success</flag>";
	                    	else
	                    		 xml=xml+"<flag>nodata</flag>";
	                    }catch(Exception e){}
	        }
	        xml=xml+"</response>";
		    System.out.println(xml);
		    out.println(xml);   
	        
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 HttpSession session=request.getSession(false);
		try
	        {
	           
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
	        
	      
	        
	        /** Variables Declaration */
	        Connection con=null;
	        ResultSet rs=null;
	        PreparedStatement ps=null;
	        
	        ResultSet rs2=null,rs3=null;
	        PreparedStatement ps2=null,ps3=null;
	        
	      
	      
	        /** Database Connection */
	           try {
	                                ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                                String ConnectionString="";

	                                String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
	                                String strdsn=rs1.getString("Config.DSN");
	                                String strhostname=rs1.getString("Config.HOST_NAME");
	                                String strportno=rs1.getString("Config.PORT_NUMBER");
	                                String strsid=rs1.getString("Config.SID");
	                                String strdbusername=rs1.getString("Config.USER_NAME");
	                                String strdbpassword=rs1.getString("Config.PASSWORD");
//	                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                                
	                                ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection
	                                Class.forName(strDriver.trim());
	                                con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
	               }
	               catch(Exception e)
	               {
	                   System.out.println("Exception in opening connection :"+e);                      
	               }
	               
	               
	        
	        /** Set Content Type */
	        response.setContentType(CONTENT_TYPE);
	        response.setHeader("Cache-Control","no-cache");
	        PrintWriter out = response.getWriter();
	        
	        String update_user=(String)session.getAttribute("UserId");
	        long l=System.currentTimeMillis();
            Timestamp ts=new Timestamp(l);    
	        /** Variables Declaration */
	       
	       
	        String xml="";
	        String strCommand="";  
	        
	        strCommand=request.getParameter("command");
	        if(strCommand.equalsIgnoreCase("Add") ) 
	        {
	        	 int empId=0,officeId=0,designationId=0,memoStatus=0;
	        	 String memoDate="",memoGist="",authorityName="",authorityDesignation="",remarks="";
	        	 empId=Integer.parseInt(request.getParameter("empid"));
	        	 officeId=Integer.parseInt(request.getParameter("officeid"));
	        	 designationId=Integer.parseInt(request.getParameter("designation"));
	        	 
	        	 memoDate=request.getParameter("memodate");
	        	 String memoNo=request.getParameter("memono");
	        	 memoGist=request.getParameter("memogist");
	        	 authorityName=request.getParameter("authorityname");
	        	 authorityDesignation=request.getParameter("authoritydesignation");
	        	 remarks=request.getParameter("remarks");
	        	 memoStatus=Integer.parseInt(request.getParameter("memostatus"));
	        	String natureMemo= request.getParameter("naturememo");
	            
	              xml="<response><command>Add</command>";
	             
	                    try {
	                    	
	                    	int count=0;
	                    	ps=con.prepareStatement("select max(CHARGE_MEMO_ID) as total from HRM_DP_CHARGE_MEMO_TRN");
	                    	rs=ps.executeQuery();
	                    	if(rs.next())
	                    		count=rs.getInt("total");
	                    	
	                    	count ++;
	                    		
	                    
	                    	String sql="insert into HRM_DP_CHARGE_MEMO_TRN (CHARGE_MEMO_ID,EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID,CHARGE_MEMO_NO,CHARGE_MEMO_DATE,CHARGE_MEMO_GIST," +
	                    			" AUTHORITY_NAME,AUTHORITY_DESIG,REMARKS,CHARGE_MEMO_STATUS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID,TYPE_OF_CHARGE_MEMO ) values(?,?,?,?,?,to_date(?,'dd/MM/yyyy'),?,?,?,?,?,?,?,?,?)";
	                    System.out.println(sql);
	                    	ps=con.prepareStatement(sql);
	                    	ps.setInt(1, count);
	                    	ps.setInt(2, empId);
	                    	ps.setInt(3, designationId);
	                    	ps.setInt(4, officeId);
	                    	ps.setString(5, memoNo);
	                    	ps.setString(6, memoDate);
	                    	ps.setString(7, memoGist);
	                    	ps.setString(8, authorityName);
	                    	ps.setString(9, authorityDesignation);
	                    	ps.setString(10, remarks);
	                    	ps.setInt(11, memoStatus);
	                    	ps.setString(12, update_user);
	                    	ps.setTimestamp(13, ts);
	                    	ps.setString(14, "CR");
	                    	ps.setString(15, natureMemo);
	                    	ps.execute();
	               
	                    		 xml=xml+"<flag>success</flag>";
	                    	
	                    		
	                    }catch(Exception e){
	                    	System.out.println(e);
	                    	 xml=xml+"<flag>failure</flag>";
	                    }
	        }
	        if(strCommand.equalsIgnoreCase("update") ) 
	        {
	        	 int empId=0,officeId=0,designationId=0,memoStatus=0,memoId=0;
	        	 String memoDate="",memoGist="",authorityName="",authorityDesignation="",remarks="";
	        	 empId=Integer.parseInt(request.getParameter("empid"));
	        	 officeId=Integer.parseInt(request.getParameter("officeid"));
	        	 designationId=Integer.parseInt(request.getParameter("designation"));
	        	 
	        	 memoDate=request.getParameter("memodate");
	        	 String memoNo=request.getParameter("memono");
	        	 memoGist=request.getParameter("memogist");
	        	 authorityName=request.getParameter("authorityname");
	        	 authorityDesignation=request.getParameter("authoritydesignation");
	        	 remarks=request.getParameter("remarks");
	        	 memoStatus=Integer.parseInt(request.getParameter("memostatus"));
	        	String natureMemo= request.getParameter("naturememo");
	        	memoId=Integer.parseInt(request.getParameter("memoid"));
	              xml="<response><command>update</command>";
	             
	                    try {
	                    	
	                    	
	                    		
	                    
	                    	String sql="update HRM_DP_CHARGE_MEMO_TRN set DESIGNATION_ID=?,OFFICE_ID=?,CHARGE_MEMO_NO=?,CHARGE_MEMO_DATE=?,CHARGE_MEMO_GIST=?," +
	                    			" AUTHORITY_NAME=?,AUTHORITY_DESIG=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,TYPE_OF_CHARGE=? where CHARGE_MEMO_ID=? and EMPLOYEE_ID=?";
	                    System.out.println(sql);
	                    	ps=con.prepareStatement(sql);
	                    	
	                    	
	                    	ps.setInt(1, designationId);
	                    	ps.setInt(2, officeId);
	                    	ps.setString(3, memoNo);
	                    	ps.setString(4, memoDate);
	                    	ps.setString(5, memoGist);
	                    	ps.setString(6, authorityName);
	                    	ps.setString(7, authorityDesignation);
	                    	ps.setString(8, remarks);
	                    	
	                    	ps.setString(9, update_user);
	                    	ps.setTimestamp(10, ts);
	                    	ps.setString(11, "MD");
	                    	ps.setString(12, natureMemo);
	                    	ps.setInt(13, memoId);
	                    	ps.setInt(14, empId);
	                    	ps.executeUpdate();
	               
	                    		 xml=xml+"<flag>success</flag>";
	                    	
	                    		
	                    }catch(Exception e){
	                    	System.out.println(e);
	                    	 xml=xml+"<flag>failure</flag>";
	                    }
	        }
	        if(strCommand.equalsIgnoreCase("validate") ) 
	        {
	        	 int empId=0,officeId=0,designationId=0,memoStatus=0,memoId=0;
	        	 String memoDate="",memoGist="",authorityName="",authorityDesignation="",remarks="";
	        	 empId=Integer.parseInt(request.getParameter("empid"));
	        	 officeId=Integer.parseInt(request.getParameter("officeid"));
	        	 designationId=Integer.parseInt(request.getParameter("designation"));
	        	 
	        	 memoDate=request.getParameter("memodate");
	        	 String memoNo=request.getParameter("memono");
	        	 memoGist=request.getParameter("memogist");
	        	 authorityName=request.getParameter("authorityname");
	        	 authorityDesignation=request.getParameter("authoritydesignation");
	        	 remarks=request.getParameter("remarks");
	        	 memoStatus=Integer.parseInt(request.getParameter("memostatus"));
	        	String natureMemo= request.getParameter("naturememo");
	        	memoId=Integer.parseInt(request.getParameter("memoid"));
	              xml="<response><command>validate</command>";
	             
	                    try {
	                    	
	                    	
	                    		
	                    
	                    	String sql="update HRM_DP_CHARGE_MEMO_TRN set DESIGNATION_ID=?,OFFICE_ID=?,CHARGE_MEMO_NO=?,CHARGE_MEMO_DATE=?,CHARGE_MEMO_GIST=?," +
	                    			" AUTHORITY_NAME=?,AUTHORITY_DESIG=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=?,TYPE_OF_CHARGE=? where CHARGE_MEMO_ID=? and EMPLOYEE_ID=?";
	                    System.out.println(sql);
	                    	ps=con.prepareStatement(sql);
	                    	
	                    	
	                    	ps.setInt(1, designationId);
	                    	ps.setInt(2, officeId);
	                    	ps.setString(3, memoNo);
	                    	ps.setString(4, memoDate);
	                    	ps.setString(5, memoGist);
	                    	ps.setString(6, authorityName);
	                    	ps.setString(7, authorityDesignation);
	                    	ps.setString(8, remarks);
	                    	
	                    	ps.setString(9, update_user);
	                    	ps.setTimestamp(10, ts);
	                    	ps.setString(11, "FR");
	                    	ps.setString(12, natureMemo);
	                    	ps.setInt(13, memoId);
	                    	ps.setInt(14, empId);
	                    	ps.executeUpdate();
	               
	                    		 xml=xml+"<flag>success</flag>";
	                    	
	                    		
	                    }catch(Exception e){
	                    	System.out.println(e);
	                    	 xml=xml+"<flag>failure</flag>";
	                    }
	        }
	        
	        xml=xml+"</response>";
		    System.out.println(xml);
		    out.println(xml);   
	}

}
