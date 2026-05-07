package Servlets.HR.HR1.Leave.Servlets;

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

import com.opensymphony.xwork2.Result;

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

public class Leave_Surrender_Details extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Connection connection=null;
    private Statement statement=null;    
   
    private ResultSet results3,resultset;
    private PreparedStatement ps=null;
    
    

    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
        
        
        /**
         * Variables Declaration 
         */
        String strCommand = "",sql,presidofficer_name,Remarks,reqDate,presidofficersuffix,signingauthoritydesig,cutoffdate=""; 
        String presidingofficerdesig,proceedingno,proceedingdate,txtSubject,txtReference,addpage1,addpage2,copyto,signingauthorityname;
     

        String xml="";
        int count=0, empId,elbalanceupto=0,year,noofdayssurrender,surrenderamount,txtOffId,recYear,recMonth,days_suffix,elbalanceover,balance_upto_limit=0,balance_over_limit=0;
        int leaveSurrenderno=0,max=0,applno=0;
        
        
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
		
	  System.out.println("Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	//System.out.println("Enter1 servlet");
        	try{
        		//boolean idcheck=true;
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		System.out.println("emp_id"+empId);
                txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	reqDate=request.getParameter("reqDate")!=null?request.getParameter("reqDate"):"";  
            	System.out.println("Welcome1");
            	try
            	{
            	String sql1="select count(*)as max from hrm_leave_surrender_trn where EMPLOYEE_ID="+empId;
            	Statement stmt=connection.createStatement();
            	
                ResultSet rs3=stmt.executeQuery(sql1);
            	while(rs3.next())
            	{
            	   max=rs3.getInt("max");
            	}
            	   System.out.println("maximum: "+max);
            	   
            	   rs3.close();
            	   stmt.close();
            	
            	}
            	catch(NullPointerException e)
            	{
            		System.out.println("Exception thrown");
               		max=0;
               	
            	}            	
            	if(max>0)
            	{
            	Statement stm=connection.createStatement();
            	
             ResultSet 	re3=stm.executeQuery("select max(SURRENDER_APPL_SLNO)as SURRENDER_APPL_SLNO from hrm_leave_surrender_Trn where EMPLOYEE_ID="+empId);
            	                   
     			 while (re3.next())
     			  {
     			      
     				int   scode1=re3.getInt("SURRENDER_APPL_SLNO");
     			  
     			 leaveSurrenderno=scode1+1;
     			 
     			 System.out.println("Welcome   "+leaveSurrenderno);
     			  }
            	}
            	else
            		leaveSurrenderno=1;
            	
            	
     			     System.out.println("this is leave surrender no   "+leaveSurrenderno);
            	//leaveSurrenderno=Integer.parseInt(request.getParameter("leaveSurrenderno")!=null?request.getParameter("leaveSurrenderno"):"");  
            	  String sttt=request.getParameter("elbalanceupto");
     			  elbalanceupto=Integer.parseInt(sttt); 
           
            	elbalanceover=Integer.parseInt(request.getParameter("elbalanceover"));  
            	noofdayssurrender=Integer.parseInt(request.getParameter("noofdayssurrender")); 
            	surrenderamount=Integer.parseInt(request.getParameter("surrenderamount"));  
            	
            	presidofficer_name=request.getParameter("presidofficer_name")!=null?request.getParameter("presidofficer_name"):""; 
            	presidofficersuffix=request.getParameter("presidofficersuffix")!=null?request.getParameter("presidofficersuffix"):"";  
            	presidingofficerdesig=request.getParameter("presidingofficerdesig")!=null?request.getParameter("presidingofficerdesig"):"";  
            	proceedingno=request.getParameter("proceedingno")!=null?request.getParameter("proceedingno"):"";  
            	proceedingdate=request.getParameter("proceedingdate")!=null?request.getParameter("proceedingdate"):"";  
            	txtSubject=request.getParameter("txtSubject")!=null?request.getParameter("txtSubject"):"";  
            	txtReference=request.getParameter("txtReference")!=null?request.getParameter("txtReference"):"";  
            	addpage1=request.getParameter("addpage1")!=null?request.getParameter("addpage1"):"";  
            	addpage2=request.getParameter("addpage2")!=null?request.getParameter("addpage2"):"";  
            	copyto=request.getParameter("copyto")!=null?request.getParameter("copyto"):"";  
            	signingauthorityname=request.getParameter("signingauthorityname")!=null?request.getParameter("signingauthorityname"):"";  
            	signingauthoritydesig=request.getParameter("signingauthoritydesig")!=null?request.getParameter("signingauthoritydesig"):"";  
            	Remarks=request.getParameter("remark")!=null?request.getParameter("remark"):"";  
          System.out.println("This is date"+noofdayssurrender);
            	
        	sql="INSERT INTO HRM_LEAVE_SURRENDER_TRN( SURRENDER_APPL_SLNO,EMPLOYEE_ID,OFFICE_ID,SURRENDER_DATE,BEFORE_EL_BAL_UPTO_LIMIT,BEFORE_EL_BAL_OVER_LIMIT,NO_OF_DAYS_OF_SURRENDER,"+

"SURRENDER_AMOUNT,PRE_OFFICER_NAME,PRE_OFFICER_SUFFIX,PRE_OFFICER_DESIG,SANCTION_PROC_NO,SANCTION_PROC_DATE,PROCEED_SUBJECT,PROCEED_REFERENCE,"+

"REF_ADDL_PARA_1,REF_ADDL_PARA_2,COPY_TO,SIGN_AUTHORITY_NAME,SIGN_AUTHORITY_DESIG,REMARKS,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID )"+

"VALUES(?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?)";
      
	PreparedStatement st = connection.prepareStatement(sql);
		st.setInt(1, leaveSurrenderno);
		st.setInt(2, empId);
		st.setInt(3, txtOffId);
		st.setString(4, reqDate);
		st.setInt(5, elbalanceupto);
		st.setInt(6, elbalanceover);
		st.setInt(7, noofdayssurrender);
		st.setInt(8, surrenderamount);
		st.setString(9,presidofficer_name);
		st.setString(10,presidofficersuffix);
		st.setString(11,presidingofficerdesig);
		st.setString(12, proceedingno);
		st.setString(13, proceedingdate);
		st.setString(14,txtSubject);
		st.setString(15,txtReference);
		st.setString(16, addpage1);
		st.setString(17, addpage2);
		st.setString(18, copyto);
		st.setString(19, signingauthorityname);
		st.setString(20, signingauthoritydesig);
		st.setString(21, Remarks);
		st.setString(22, updatedby);
		st.setTimestamp(23, ts);
		st.setString(24, "CR");
		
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
     
   
        else   if(strCommand.equalsIgnoreCase("update"))
        {
        	try{
        		
        		System.out.println("update");
       		    empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
                txtOffId=Integer.parseInt(request.getParameter("txtOffId")!=null?request.getParameter("txtOffId"):"");   
            	reqDate=request.getParameter("reqDate")!=null?request.getParameter("reqDate"):"";  
            	leaveSurrenderno=Integer.parseInt(request.getParameter("leaveSurrenderno")!=null?request.getParameter("leaveSurrenderno"):"");  
            	elbalanceupto=Integer.parseInt(request.getParameter("elbalanceupto")!=null?request.getParameter("elbalanceupto"):"");  
            	elbalanceover=Integer.parseInt(request.getParameter("elbalanceover"));  
            	noofdayssurrender=Integer.parseInt(request.getParameter("noofdayssurrender"));  
            	surrenderamount=Integer.parseInt(request.getParameter("surrenderamount")!=null?request.getParameter("surrenderamount"):"");  
           
            	presidofficer_name=request.getParameter("presidofficer_name")!=null?request.getParameter("presidofficer_name"):""; 
            	presidofficersuffix=request.getParameter("presidofficersuffix")!=null?request.getParameter("presidofficersuffix"):"";  
            	presidingofficerdesig=request.getParameter("presidingofficerdesig")!=null?request.getParameter("presidingofficerdesig"):"";  
            	proceedingno=request.getParameter("proceedingno")!=null?request.getParameter("proceedingno"):"";  
            	proceedingdate=request.getParameter("proceedingdate")!=null?request.getParameter("proceedingdate"):"";  
            	txtSubject=request.getParameter("txtSubject")!=null?request.getParameter("txtSubject"):"";  
            	txtReference=request.getParameter("txtReference")!=null?request.getParameter("txtReference"):"";  
            	addpage1=request.getParameter("addpage1")!=null?request.getParameter("addpage1"):"";  
            	addpage2=request.getParameter("addpage2")!=null?request.getParameter("addpage2"):"";  
            	copyto=request.getParameter("copyto")!=null?request.getParameter("copyto"):"";  
            	signingauthorityname=request.getParameter("signingauthorityname")!=null?request.getParameter("signingauthorityname"):"";  
            	signingauthoritydesig=request.getParameter("signingauthoritydesig")!=null?request.getParameter("signingauthoritydesig"):"";  
            	Remarks=request.getParameter("remark")!=null?request.getParameter("remark"):"";  
     
        	sql="update  HRM_LEAVE_SURRENDER_TRN set "+
         "OFFICE_ID=?,SURRENDER_DATE=to_date(?,'DD/MM/YYYY'),BEFORE_EL_BAL_UPTO_LIMIT=?,BEFORE_EL_BAL_OVER_LIMIT=?,"+
         "NO_OF_DAYS_OF_SURRENDER=?,SURRENDER_AMOUNT=?,PRE_OFFICER_NAME=?,PRE_OFFICER_SUFFIX=?,PRE_OFFICER_DESIG=?,SANCTION_PROC_NO=?,"+
         "SANCTION_PROC_DATE=to_date(?,'DD/MM/YYYY'),PROCEED_SUBJECT=?,PROCEED_REFERENCE=?,REF_ADDL_PARA_1=?,REF_ADDL_PARA_2=?,COPY_TO=?,SIGN_AUTHORITY_NAME=?,"+
         "SIGN_AUTHORITY_DESIG=?,REMARKS=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID=? "+ 
         " WHERE SURRENDER_APPL_SLNO=? AND EMPLOYEE_ID=?";
        		 System.out.println(" 12servlet"+sql);
        		 

        PreparedStatement st = connection.prepareStatement(sql);
       
		st.setInt(1, txtOffId);
		st.setString(2, reqDate);
		st.setInt(3, elbalanceupto);
		st.setInt(4, elbalanceover);
		st.setInt(5, noofdayssurrender);
		st.setInt(6, surrenderamount);
		st.setString(7,presidofficer_name);
		st.setString(8,presidofficersuffix);
		st.setString(9,presidingofficerdesig);
		st.setString(10, proceedingno);
		st.setString(11, proceedingdate);
		st.setString(12,txtSubject);
		st.setString(13,txtReference);
		st.setString(14, addpage1);
		st.setString(15, addpage2);
		st.setString(16, copyto);
		st.setString(17, signingauthorityname);
		st.setString(18, signingauthoritydesig);
		st.setString(19, Remarks);
		st.setString(20, updatedby);
		st.setTimestamp(21, ts);
		st.setString(22, "MD");
		st.setInt(23, leaveSurrenderno);
		st.setInt(24, empId);
		
		st.executeUpdate();
		
            	
            	
		 System.out.println("Execution Finished");
 		
         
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
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		leaveSurrenderno=Integer.parseInt(request.getParameter("leaveSurrenderno")!=null?request.getParameter("leaveSurrenderno"):"");  
            	
        	sql="delete from HRM_LEAVE_SURRENDER_TRN  where SURRENDER_APPL_SLNO ='"+leaveSurrenderno+"' and EMPLOYEE_ID='"+empId+"'" ;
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
        	
        	
        	System.out.println("Enter into servlet");
        	
        	try{
        		empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        		leaveSurrenderno=Integer.parseInt(request.getParameter("leaveSurrenderno")!=null?request.getParameter("leaveSurrenderno"):"");  
            	sql="update  HRM_LEAVE_SURRENDER_TRN set PROCESS_FLOW_ID='FR' where SURRENDER_APPL_SLNO='"+leaveSurrenderno+"' and EMPLOYEE_ID='"+empId+"'" ;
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
        else if(strCommand.equalsIgnoreCase("getSurrender"))
        {
        	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");  
        	System.out.println("welcome");
    		try
    		{
        	sql="select SURRENDER_APPL_SLNO from HRM_LEAVE_SURRENDER_TRN where employee_id="+empId +" and   process_flow_id not in 'FR' order by SURRENDER_APPL_SLNO";
        	Statement st3=connection.createStatement();
        	xml=xml+"<response><command>getSurrender</command>";
    		   
        	 ResultSet res=st3.executeQuery(sql);
        	 while(res.next())
        	 {
        	  applno=res.getInt("SURRENDER_APPL_SLNO");
        	  xml=xml+"<count>";             	  
   		      xml=xml+"<surrender>"+applno+"</surrender>";
   		      xml=xml+"</count>";
           
        	 }
        	 xml=xml+"<flag>success</flag>";
   		     xml=xml+"</response>";
    		 
        	
    		}
    		catch(Exception e)
    		{
    			System.out.println("Exception e" +e);
    		}
        	
        }
        else if(strCommand.equalsIgnoreCase("getDetails"))
        {
        	try
        	{
        	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        	leaveSurrenderno=Integer.parseInt(request.getParameter("surrenderno")!=null?request.getParameter("surrenderno"):"");  
        	
        	
        	Statement stmt=connection.createStatement();
        	xml=xml+"<response><command>getDetails</command>";
        	 xml=xml+"<flag>success</flag>";
   		    
        	sql="SELECT  to_char(SURRENDER_DATE,'dd/MM/YYYY')as SURRENDER_DATE, BEFORE_EL_BAL_UPTO_LIMIT,  BEFORE_EL_BAL_OVER_LIMIT,  NO_OF_DAYS_OF_SURRENDER,  SURRENDER_AMOUNT," +
        			"  PRE_OFFICER_NAME,  PRE_OFFICER_SUFFIX,  PRE_OFFICER_DESIG,  SANCTION_PROC_NO, to_char(SANCTION_PROC_DATE,'dd/MM/YYYY')as SANCTION_PROC_DATE,  PROCEED_SUBJECT,  PROCEED_REFERENCE,  " +
        			"REF_ADDL_PARA_1,  REF_ADDL_PARA_2,  COPY_TO,  SIGN_AUTHORITY_NAME,  SIGN_AUTHORITY_DESIG,  REMARKS FROM HRM_LEAVE_SURRENDER_TRN where employee_id="+empId+" and surrender_appl_slno="+leaveSurrenderno;
        	
        	ResultSet rs3=stmt.executeQuery(sql);
        	while(rs3.next())
        	{
        		           		      		
                  xml=xml+"<SURRENDER_DATE>"+rs3.getString("SURRENDER_DATE")+"</SURRENDER_DATE>";
                  xml=xml+"<BEFORE_EL_BAL_UPTO_LIMIT>"+rs3.getString("BEFORE_EL_BAL_UPTO_LIMIT")+"</BEFORE_EL_BAL_UPTO_LIMIT>";
                  xml=xml+"<BEFORE_EL_BAL_OVER_LIMIT>"+rs3.getString("BEFORE_EL_BAL_OVER_LIMIT")+"</BEFORE_EL_BAL_OVER_LIMIT>";
                  xml=xml+"<NO_OF_DAYS_OF_SURRENDER>"+rs3.getInt("NO_OF_DAYS_OF_SURRENDER")+"</NO_OF_DAYS_OF_SURRENDER>";
                  xml=xml+"<SURRENDER_AMOUNT>"+rs3.getInt("SURRENDER_AMOUNT")+"</SURRENDER_AMOUNT>";
                  xml=xml+"<PRE_OFFICER_NAME>"+rs3.getString("PRE_OFFICER_NAME")+"</PRE_OFFICER_NAME>";
                  xml=xml+"<PRE_OFFICER_SUFFIX>"+rs3.getString("PRE_OFFICER_SUFFIX")+"</PRE_OFFICER_SUFFIX>";
                  xml=xml+"<PRE_OFFICER_DESIG>"+rs3.getString("PRE_OFFICER_DESIG")+"</PRE_OFFICER_DESIG>";
                  xml=xml+"<SANCTION_PROC_NO>"+rs3.getString("SANCTION_PROC_NO")+"</SANCTION_PROC_NO>";
                  xml=xml+"<SANCTION_PROC_DATE>"+rs3.getString("SANCTION_PROC_DATE")+"</SANCTION_PROC_DATE>";
                  xml=xml+"<PROCEED_SUBJECT>"+rs3.getString("PROCEED_SUBJECT")+"</PROCEED_SUBJECT>";
                  xml=xml+"<PROCEED_REFERENCE>"+rs3.getString("PROCEED_REFERENCE")+"</PROCEED_REFERENCE>";
                  xml=xml+"<REF_ADDL_PARA_1>"+rs3.getString("REF_ADDL_PARA_1")+"</REF_ADDL_PARA_1>";
                  xml=xml+"<REF_ADDL_PARA_2>"+rs3.getString("REF_ADDL_PARA_2")+"</REF_ADDL_PARA_2>";
                  xml=xml+"<COPY_TO>"+rs3.getString("COPY_TO")+"</COPY_TO>";
                  xml=xml+"<SIGN_AUTHORITY_NAME>"+rs3.getString("SIGN_AUTHORITY_NAME")+"</SIGN_AUTHORITY_NAME>";
                  xml=xml+"<SIGN_AUTHORITY_DESIG>"+rs3.getString("SIGN_AUTHORITY_DESIG")+"</SIGN_AUTHORITY_DESIG>";
                  xml=xml+"<REMARKS>"+rs3.getString("REMARKS")+"</REMARKS>";
                      		
        		
        		
        	}
        	 xml=xml+"</response>";
       		 
        	
        	
        	 
        	}
        	catch(Exception e)
        	{
        		System.out.println("Exception welcome");
        	}
        	
        }
        
        else if(strCommand.equalsIgnoreCase("getCutoff"))
        {
        	System.out.println("Heloow welcome to servlet");
        	
        	
        	try
        	{
        	empId = Integer.parseInt(request.getParameter("empId")!=null?request.getParameter("empId"):"");   
        	System.out.println("Employee ID"+empId);
            String	sqlbal="select BALANCE_UPTO_LIMIT,BALANCE_OVER_LIMIT FROM HRM_LEAVE_BALANCE_TRN WHERE EMPLOYEE_ID="+empId+" AND LEAVE_TYPE_ID='EL'";       	
            Statement st = connection.createStatement();
    		
            
            ResultSet result=st.executeQuery(sqlbal);
         	while(result.next())
         	{
         		balance_upto_limit=result.getInt("BALANCE_UPTO_LIMIT");
         		balance_over_limit=result.getInt("BALANCE_OVER_LIMIT");
         		
         	}
          	System.out.println("cutoffdate"+balance_upto_limit);
         	System.out.println("cutoffdate"+balance_over_limit);
         	
        	String sqlcut="select to_char(CUTOFF_DATE,'dd/MM/YYYY')as CUTOFF_DATE from HRM_LEAVE_CUTOFF_CFG where employee_id="+empId ;
        	System.out.println("sqlcut  "+sqlcut);
        	resultset=st.executeQuery(sqlcut);
         	while(resultset.next())
              cutoffdate=resultset.getString("CUTOFF_DATE");
         	
         	System.out.println("cutoffdate"+cutoffdate);
         	
         	
         	
       
         	int total=balance_upto_limit+balance_over_limit;
         	
         	if(total>15)
         		total=15;
         	
        	xml=xml+"<response><command>getCutoff</command>";
   		    xml=xml+"<flag>success</flag>";
   		    xml=xml+"<cutoffdate>"+cutoffdate+"</cutoffdate>";
   		    xml=xml+"<balanceupto>"+balance_upto_limit+"</balanceupto>";
   		    xml=xml+"<balanceover>"+balance_over_limit+"</balanceover>";
   		    xml=xml+"<total>"+total+"</total>";
		    
   		    xml=xml+"</response>";
   		 
        	}
        	catch(Exception e)
        	{
        		System.out.println("Exception "+e);
        	}
         	
        }
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }

}
