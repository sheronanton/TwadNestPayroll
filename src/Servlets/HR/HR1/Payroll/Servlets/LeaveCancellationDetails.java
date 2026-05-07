package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class LeaveCancellationDetails extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection=null;
    private Statement statement=null;    
   
    private ResultSet results3=null;
    private PreparedStatement ps=null;
    
    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
        
        
        /**
         * Variables Declaration 
         */
        String strCommand = "",sql,toDate,fromDate,Remarks,type,reqDate; 
        String xml="";
        int count=0,paidAmount,receiptNo,noOfDays,stopYear,stopMonth,
        empId,leaveReq_id,year,Acc_unit_code,txtOffId,recYear,recMonth,days_suffix;
      
        
        /**
         * Set Content Type
         */
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();    
        response.setHeader("Cache-Control","no-cache");
        
        
        /**
         * Session Checking 
         */
        HttpSession session=request.getSession(false);
        try
        {            
            if(session==null)
            {
                System.out.println(request.getContextPath()+"/index.jsp");
                response.sendRedirect(request.getContextPath()+"/index.jsp");
               
            }
            System.out.println(session);
                
        }catch(Exception e)
        {
           System.out.println("Redirect Error :"+e);
        }
        try{
        	LoadDriver driver=new LoadDriver();
        	connection=driver.getConnection();
                    
        }
        catch(Exception e){
        	System.out.println("Exception in opening connection :"+e); 
        }
        
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        
        
        /**
         * Command Parameter 
         */
        try
        {
          strCommand = request.getParameter("command");      
        }
        catch(Exception e)
        {
          e.printStackTrace();
        }
        String updatedby=(String)session.getAttribute("UserId");
       
        long l=System.currentTimeMillis();
        java.sql.Timestamp ts=new java.sql.Timestamp(l);
		
		//System.out.println("Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	//System.out.println("Enter1 servlet");
        	try{
        		//boolean idcheck=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		String loan []=null;
        		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
        		leaveReq_id=Integer.parseInt(loan [0]);
                year=Integer.parseInt(loan [1]);
               // txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	reqDate=request.getParameter("reqDate")!=null?request.getParameter("reqDate"):"";  
            	 
            	type=request.getParameter("type")!=null?request.getParameter("type"):"";  
            	fromDate=request.getParameter("fromDate")!=null?request.getParameter("fromDate"):"";  
            	noOfDays=Integer.parseInt(request.getParameter("noOfDays")!=null?request.getParameter("noOfDays"):"");  
            	toDate=request.getParameter("toDate")!=null?request.getParameter("toDate"):"";  
            	days_suffix=Integer.parseInt(request.getParameter("days_suffix")!=null?request.getParameter("days_suffix"):"");  
            	
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
          
            	
        	sql="insert into HRM_LEAVE_APPLN_CANCEL (LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO,PARTIAL_FULL_CANCEL,CANCEL_FROM,CANCEL_TO,NO_OF_DAYS_CANCEL,CANCEL_REQ_DATE," +
        			" REASON_FOR_CANCEL,NO_OF_DAYS_SUFFIX,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID) " +
        			"values(?,?,?,to_date(?,'dd-MM-yyyy'),to_date(?,'dd-MM-yyyy'),?,to_date(?,'dd-MM-yyyy'),?,?,?,?,?)";
      //  System.out.println("dd"+sql+"/n"+type);
	PreparedStatement	 st = connection.prepareStatement(sql);
		 st.setInt(1, year);
		st.setInt(2, leaveReq_id);
		st.setString(3, type);
		
		st.setString(4, fromDate);
		st.setString(5, toDate);
		st.setInt(6, noOfDays);
		st.setString(7, reqDate);
		st.setString(8, Remarks);
		st.setInt(9, days_suffix);
		st.setString(10, updatedby);
		st.setTimestamp(11, ts);
		st.setString(12, "CR");
		
		st.executeQuery();
		xml=xml+"<response><command>Add</command>";
		 xml=xml+"<flag>success</flag>";
		 
      
			xml=xml+"</response>";
		
		 st.close();
            
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("Get1"))
        {
        	try{
        		//System.out.println("enter get");
        		 response.setContentType("text/xml");
        		 String loan []=null;
         		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
         		leaveReq_id=Integer.parseInt(loan [0]);
                 year=Integer.parseInt(loan [1]);
        	Statement st = connection.createStatement();
        	 sql="SELECT LEAVE_TYPE_ID,to_char(FROM_DATE,'dd/mm/yyyy') as FROM_DATE,to_char(TO_DATE,'dd/mm/yyyy') as TO_DATE,NO_OF_DAYS FROM HRM_LEAVE_APPLN_TRN " +
     		" where LEAVE_APPLN_YEAR='"+year+"' and LEAVE_APPLN_SLNO='"+leaveReq_id+"' and PROCESS_FLOW_ID='FR'" ;
     //   System.out.println(sql);
        				ResultSet result = st.executeQuery(sql);
        				xml="<table border='1' width='100%'><tr class='table' align='center'><th>SNO</th><th>Leave type</th><th>from</th>" +
        						"<th>To</th><th>No of Days</th></tr>";
		
		 
	boolean flag=true;
		// xml=xml+"<command>Get</command>";
		
		
		while (result.next()) 
		{
			count++;
			flag=false;
			xml=xml+"<tr align='center'><td align='left'>"+count+"</td><td align='left'>" +
					"<input type='text' id='type"+count+"' name='type"+count+"' value='"+result.getString("LEAVE_TYPE_ID")+"' class='disab' readonly='readonly'/>  " +
					"</td><td align='left'><input type='text' value='"+result.getString("FROM_DATE")+"' id='from"+count+"' name='from"+count+"' class='disab' readonly='readonly'/>" +
					"</td><td align='left'><input type='text' value='"+result.getString("TO_DATE")+"' id='to"+count+"' name='to"+count+"' class='disab' readonly='readonly'/>" +
					"</td><td align='left'><input type='text' value='"+result.getString("NO_OF_DAYS")+"' id='nodays"+count+"' name='nodays"+count+"' class='disab' readonly='readonly'/>" +
					"</td></tr>";
			
			
		}
		xml=xml+"<tr><td colspan='5'><input type='hidden' name='count'  value='"+count+"'</td></tr></table>";
		if(flag)
		{
			xml="Leave applied details not found";
		}
	//	System.out.println(sql);
		
		//System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		e.printStackTrace();
			}

        }
        else  if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        		System.out.println("enter get");
        		 response.setContentType("text/xml");
        		 String loan []=null;
         		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
         		leaveReq_id=Integer.parseInt(loan [0]);
                 year=Integer.parseInt(loan [1]);
        	Statement st = connection.createStatement();
       
		
		sql="select PARTIAL_FULL_CANCEL,to_char(CANCEL_FROM,'dd/mm/yyyy') as CANCEL_FROM,to_char(CANCEL_TO,'dd/mm/yyyy') as CANCEL_TO ,NO_OF_DAYS_CANCEL,to_char(CANCEL_REQ_DATE,'dd/mm/yyyy') as CANCEL_REQ_DATE ," +
        			" REASON_FOR_CANCEL,NO_OF_DAYS_SUFFIX from HRM_LEAVE_APPLN_CANCEL  where LEAVE_APPLN_SLNO='"+leaveReq_id+"' and LEAVE_APPLN_YEAR='"+year+"'";
		//System.out.println(sql);
		xml="<response><flag>success</flag>";
		ResultSet result = st.executeQuery(sql);
		if (result.next()) 
		{
			xml=xml+"<PARTIAL_FULL_CANCEL>"+result.getString("PARTIAL_FULL_CANCEL")+"</PARTIAL_FULL_CANCEL>";
			xml=xml+"<CANCEL_FROM>"+result.getString("CANCEL_FROM")+"</CANCEL_FROM>";
			xml=xml+"<CANCEL_TO>"+result.getString("CANCEL_TO")+"</CANCEL_TO>";
			xml=xml+"<NO_OF_DAYS_CANCEL>"+result.getString("NO_OF_DAYS_CANCEL")+"</NO_OF_DAYS_CANCEL>";
			xml=xml+"<CANCEL_REQ_DATE>"+result.getString("CANCEL_REQ_DATE")+"</CANCEL_REQ_DATE>";
			xml=xml+"<REASON_FOR_CANCEL>"+result.getString("REASON_FOR_CANCEL")+"</REASON_FOR_CANCEL>";
			xml=xml+"<NO_OF_DAYS_SUFFIX>"+result.getString("NO_OF_DAYS_SUFFIX")+"</NO_OF_DAYS_SUFFIX>";
			
		}
		
		
		//System.out.println(sql);
		xml=xml+"</response>";
		//System.out.println("-"+xml+"-");
        	}
        	catch (Exception e) {
        		e.printStackTrace();
			}

        }
        else   if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		String loan []=null;
        		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
        		leaveReq_id=Integer.parseInt(loan [0]);
                year=Integer.parseInt(loan [1]);
               // txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	reqDate=request.getParameter("reqDate")!=null?request.getParameter("reqDate"):"";  
            	 
            	type=request.getParameter("type")!=null?request.getParameter("type"):"";  
            	fromDate=request.getParameter("fromDate")!=null?request.getParameter("fromDate"):"";  
            	noOfDays=Integer.parseInt(request.getParameter("noOfDays")!=null?request.getParameter("noOfDays"):"");  
            	toDate=request.getParameter("toDate")!=null?request.getParameter("toDate"):"";  
            	days_suffix=Integer.parseInt(request.getParameter("days_suffix")!=null?request.getParameter("days_suffix"):"");  
            	
            	Remarks=request.getParameter("Remarks")!=null?request.getParameter("Remarks"):"";  
        	sql="update HRM_LEAVE_APPLN_CANCEL set PARTIAL_FULL_CANCEL=?,CANCEL_FROM=to_date(?,'dd/mm/yyyy'),CANCEL_TO=to_date(?,'dd/mm/yyyy'),NO_OF_DAYS_CANCEL=?,CANCEL_REQ_DATE=to_date(?,'dd/mm/yyyy')," +
        			" REASON_FOR_CANCEL=?,NO_OF_DAYS_SUFFIX=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=? where LEAVE_APPLN_SLNO=? and LEAVE_APPLN_YEAR='"+year+"'" ;
       // System.out.println(sql);
        PreparedStatement st = connection.prepareStatement(sql);
       	st.setString(1, type);
		st.setString(2, fromDate);
		st.setString(3, toDate);
		st.setInt(4, noOfDays);
		st.setString(5, reqDate);
		st.setString(6, Remarks);
		st.setInt(7, days_suffix);
		st.setString(8, updatedby);
		st.setTimestamp(9, ts);
		st.setString(10, "MD");
		 st.setInt(11, leaveReq_id);
		st.executeUpdate();
		xml=xml+"<response><command>Update</command>";
		 xml=xml+"<flag>success</flag>";
		 
		
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><flag>failure</flag></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		String loan []=null;
        		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
        		leaveReq_id=Integer.parseInt(loan [0]);
                year=Integer.parseInt(loan [1]);
        	sql="delete from HRM_LEAVE_APPLN_CANCEL where LEAVE_APPLN_SLNO='"+leaveReq_id+"' and LEAVE_APPLN_YEAR='"+year+"'" ;
       // System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response>";
		xml=xml+"<command>Delete</command>";
		xml=xml+"<flag>success</flag>";
		 
		
			xml=xml+"</response>";
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("Validate"))
        {
        	try{
        		String loan []=null;
        		loan=(request.getParameter("leaveReq_id")!=null?request.getParameter("leaveReq_id"):"").split("-");
        		leaveReq_id=Integer.parseInt(loan [0]);
                year=Integer.parseInt(loan [1]);
        	sql="update  HRM_LEAVE_APPLN_CANCEL set PROCESS_FLOW_ID='FR' where LEAVE_APPLN_SLNO='"+leaveReq_id+"' and LEAVE_APPLN_YEAR='"+year+"'" ;
        	//System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		xml=xml+"<response><command>validate</command>";
		 xml=xml+"<flag>success</flag>";
		 
		 
			xml=xml+"</response>";
       	}
       	catch (Exception e) {
       		xml=xml+"<response><status>failure</status></response>";
       		e.printStackTrace();
			}
        }
        else  if(strCommand.equalsIgnoreCase("getApp_Id"))
        {

        	try{
        		String offid="";
        		boolean flag=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	
        	 	sql="SELECT  " +
"  LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO " +
"FROM " +
"  (SELECT LEAVE_APPLN_SLNO, " +
"    LEAVE_APPLN_YEAR " +
"  FROM HRM_LEAVE_APPLN_MST " +
"  WHERE EMPLOYEE_ID='"+empId+"'  and PROCESS_FLOW_ID='FR'" +
"  ) a " +
"INNER JOIN " +
"  (SELECT LEAVE_APPLN_YEAR AS lyear, " +
"    LEAVE_APPLN_SLNO       AS sno " +
"  FROM HRM_LEAVE_APPLN_TRN where PROCESS_FLOW_ID='FR'" +
"  ) b " +
"ON a.LEAVE_APPLN_SLNO =b.sno " +
"AND a.LEAVE_APPLN_YEAR=b.lyear " +
"MINUS " +
"SELECT LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO FROM HRM_LEAVE_APPLN_CANCEL" ;
                System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		xml=xml+"<response>";
        		
       		 
        		
       		 xml=xml+"<command>getApp_Id</command>";
       		
        		while(rs.next())
        		{
        			if(flag)
        			{
        				 xml=xml+"<flag>success</flag>";
        				 flag=false;
        			}
        			xml=xml+"<record>";
        			offid="Sno: "+rs.getInt("LEAVE_APPLN_SLNO")+" - Year: "+rs.getInt("LEAVE_APPLN_YEAR");
        			xml=xml+"<appid>"+rs.getInt("LEAVE_APPLN_SLNO")+"-"+rs.getInt("LEAVE_APPLN_YEAR")+"</appid>";
        			xml=xml+"<appvalue>"+offid+"</appvalue>";
        			xml=xml+"</record>";
        		}
        		
        		if(flag)
        		{
        			 xml=xml+"<flag>nodata</flag>";
        		}
        		
        		
        		xml=xml+"</response>";
        		
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        else  if(strCommand.equalsIgnoreCase("getupdateApp_Id"))
        {

        	try{
        		String offid="";
        		boolean flag=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	
        	 	sql="select LEAVE_APPLN_YEAR,LEAVE_APPLN_SLNO from HRM_LEAVE_APPLN_CANCEL where PROCESS_FLOW_ID not in ('FR')" ;
              //  System.out.println(sql);
        		Statement st = connection.createStatement();
        		ResultSet rs= st.executeQuery(sql);
        		xml=xml+"<response>";
        		
       		 
        		
       		 xml=xml+"<command>getApp_Id</command>";
       		
        		while(rs.next())
        		{
        			if(flag)
        			{
        				 xml=xml+"<flag>success</flag>";
        				 flag=false;
        			}
        			xml=xml+"<record>";
        			offid="Sno: "+rs.getInt("LEAVE_APPLN_SLNO")+" - Year: "+rs.getInt("LEAVE_APPLN_YEAR");
        			
        			xml=xml+"<appid>"+rs.getInt("LEAVE_APPLN_SLNO")+"-"+rs.getInt("LEAVE_APPLN_YEAR")+"</appid>";
        			xml=xml+"<appvalue>"+offid+"</appvalue>";
        			xml=xml+"</record>";
        		}
        		
        		if(flag)
        		{
        			 xml=xml+"<flag>nodata</flag>";
        		}
        		
        		xml=xml+"</response>";
        		
        	}
        	catch (Exception e) {
        		xml=xml+"<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        	
        }
        
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}
