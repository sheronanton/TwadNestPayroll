package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;

/**
 * Servlet implementation class Hrm_Pay_Bill_Process_Validation
 */
public class Hrm_Pay_Bill_Process_Validation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    /**
     * @see HttpServlet#HttpServlet()
     */
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  /** Session Checking */               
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
        String[] empids,reasonforexclude;
        String sql;
      
      
        /** Database Connection */
           try {
        		LoadDriver driver = new LoadDriver();
    			con=driver.getConnection();
    			CommonModel cm=new CommonModel();
               }
               catch(Exception e)
               {
                   System.out.println("Exception in opening connection :"+e);                      
               }
               
   	        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
   	        java.util.Date date= new java.util.Date();
   	        String dateString= dateFormat.format(date);
     
   			
   			java.sql.Timestamp ts=null;
   				try {
   					ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
   				} catch (ParseException e1) {
   					
   					e1.printStackTrace();
   				}
   			
   			
   			
   			HttpSession session = request.getSession(false);
   			
   		
   			String updatedby = (String) session.getAttribute("UserId");    
               
        
        /** Set Content Type */
        response.setContentType(CONTENT_TYPE);
        response.setHeader("Cache-Control","no-cache");
        PrintWriter out = response.getWriter();
        
        
        
        /** Variables Declaration */
        int cmbAcc_UnitCode=0;
        int cmbOffice_code=0;   
        String remit_type="";
        String col_unspent="";
        String xml="";
        String strCommand="";           
        String displayingOrder="";
        int txtRegionId=0;
        int txtBankAccountNo=0;
        
        
        
        /** Get Command Parameter */
        try 
        {
            strCommand=request.getParameter("command");
            System.out.println("assign..here command..."+strCommand);
        }        
        catch(Exception e) 
        {
            System.out.println("Exception in assigning..."+e);
        }
        
      
        
        /** Get Accounting Unit ID */
        try{cmbAcc_UnitCode=Integer.parseInt(request.getParameter("unit_code"));}
        catch(NumberFormatException e){System.out.println("exception"+e );}
        System.out.println("cmbAcc_UnitCode "+cmbAcc_UnitCode);
           int pay_process_id=Integer.parseInt(request.getParameter("pay_process_id"));
           
           
        /** Get Accounting for Office ID */
        try{cmbOffice_code=Integer.parseInt(request.getParameter("acc_off_id"));}
        catch(NumberFormatException e){System.out.println("exception"+e );}
        System.out.println("cmbOffice_code "+cmbOffice_code);
        
        
           String payGroupId="";
        /** Account Type */
        try{payGroupId=request.getParameter("pay_group_id");}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("payGroupId "+payGroupId);
        
        String subGroupId="";
        
        try{subGroupId=request.getParameter("sub_group_id");}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("subGroupId "+subGroupId);
        
 int sysYear=0;
        
        try{sysYear=Integer.parseInt(request.getParameter("syear"));}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("sysYear "+sysYear);
        
int sysMonth=0;
        
        try{sysMonth=Integer.parseInt(request.getParameter("smonth"));}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("sysMonth "+sysMonth);
        
      
        
        
        if(strCommand.equalsIgnoreCase("employeedetails") ) 
        {
        
        
        
       
             String CONTENT_TYPE = "text/xml; charset=windows-1252";
             response.setContentType(CONTENT_TYPE);
            
              xml="<response><command>employeedetails</command>";
             
                    try {
                    	
                    	
                     sql="SELECT empid , \n"+
								"  emp_name  \n"+
								" ||'-'  \n"+
								 "	||employee_id  \n"+
								 " ||'-'  \n"+
								 " ||dob AS emp_name,d.desi,PROCESS_FLOW_ID,REASON_FOR_EXCLUSION  \n"+
							"	FROM  \n"+
							"	  (SELECT EMPLOYEE_ID,REASON_FOR_EXCLUSION,PROCESS_FLOW_ID  \n"+
							"	  FROM HRM_PAY_REG_BILL_PROC_EXCLSN  \n"+
								 " WHERE ACCOUNTING_UNIT_ID    =? \n"+
								 " AND ACCOUNTING_FOR_OFFICE_ID=?  \n"+
								 " AND PAY_BILL_GROUP_ID       =? \n"+
								 " AND PAY_BILL_SUB_GROUP_ID   =? \n"+
								 " AND PAY_PROCESS_YEAR        =?  \n"+
								 " AND PAY_PROCESS_MONTH       =? \n"+
								 " )a  \n"+
							"	LEFT OUTER JOIN  \n"+
							"	  (SELECT employee_id AS empid,  \n"+
							"	    gpf_no,  \n"+
								"    (employee_name  \n"+
								"    ||'.'  \n"+
								 "   ||employee_initial)                 AS EMP_NAME,  \n"+
								"    TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob  \n"+
								"  FROM hrm_mst_employees  \n"+
							"	  )b  \n"+
							"	ON a.employee_id=b.empid \n"+
              "  left outer join \n"+
              "  ( \n"+
              "  select designation_id,employee_id as empid FROM HRM_EMP_CURRENT_POSTING \n"+
              " )cc \n"+
              "  on cc.empid=a.employee_id \n"+
               "  left outer join \n"+
              "  ( \n"+
              "  select designation_id,DESIGNATION as desi FROM HRM_MST_DESIGNATIONS  \n"+
            "    )d \n"+
            "    on cc.DESIGNATION_ID=d.DESIGNATION_ID \n"+
               " ORDER BY emp_name" ;
                    	
                    	
                    	
                    	ps=con.prepareStatement(sql);
                    	ps.setInt(1,cmbAcc_UnitCode);
                    	ps.setInt(2,cmbOffice_code);
                    	ps.setString(3,payGroupId);
                    	ps.setString(4,subGroupId);
                    	ps.setInt(5,sysYear);
                    	ps.setInt(6,sysMonth);
                    	
                   int count=0; 	
                    	
                    	rs=ps.executeQuery();
                    	while(rs.next())
                    	{
                    		xml=xml+"<empid>"+rs.getInt("empid")+"</empid>";
                    		xml=xml+"<emp_name>"+rs.getString("emp_name")+"</emp_name>";
                    		xml=xml+"<designation>"+rs.getString("desi")+"</designation>";
                    		xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
                    		xml=xml+"<REASON_FOR_EXCLUSION>"+rs.getString("REASON_FOR_EXCLUSION")+"</REASON_FOR_EXCLUSION>";
                    		
                    		count++;
                    		
                    	}
                    	
                    	if(count>0)
                    	{
                    		
                    		 xml=xml+"<flag>success</flag>";
                    	}else
                    		 xml=xml+"<flag>norecords</flag>";	
                            
                         
                    }catch(Exception e){}
                    xml=xml+"</response>";
        }
        else if(strCommand.equalsIgnoreCase("Add"))
        {

			try {
				
				System.out.println("In Add");
				
				empids=request.getParameterValues("empids");
				reasonforexclude=request.getParameterValues("reasonforexclude");
				System.out.println(reasonforexclude);
				
				
				int j=0;
			
				
				for(int i=0;i<empids.length;i++){
				sql = "UPDATE HRM_PAY_REG_BILL_PROC_EXCLSN " 
+"SET REASON_FOR_EXCLUSION=?, " 
+"  PROCESS_FLOW_ID       =? " 
+" WHERE ACCOUNTING_UNIT_ID=? " 
+" AND ACCOUNTING_FOR_OFFICE_ID=? " 
+" AND PAY_BILL_GROUP_ID       =? " 
+" AND PAY_BILL_SUB_GROUP_ID   =? " 
+" AND PAY_PROCESS_YEAR        =? " 
+" AND PAY_PROCESS_MONTH       =? " 
+" AND EMPLOYEE_ID             =?";
			ps = con.prepareStatement(sql);
			
			ps.setString(1, reasonforexclude[i]);
			ps.setString(2, "FR");
        	ps.setInt(3,cmbAcc_UnitCode);
        	ps.setInt(4,cmbOffice_code);
        	ps.setString(5,payGroupId);
        	ps.setString(6,subGroupId);
        	ps.setInt(7,sysYear);
        	ps.setInt(8,sysMonth);
        	ps.setString(9,empids[i]);
			
			ps.executeQuery();
				}
				
				/*
			    CallableStatement call=con.prepareCall("{call  hrm_pay_insert_inclsn_proc(?,?,?,?,?,?,?)}");
		          call.setInt(1,pay_process_id);
		          call.setInt(2,cmbOffice_code);
		          call.setString(3,payGroupId);
		          call.setInt(4,sysYear);
		          call.setInt(5,sysMonth);	
		          call.setString(6, subGroupId);
		          call.setString(7, updatedby);
		          call.execute();*/
				
			
				
				
				
				
				
				
				
				xml = "<response><status>success</status><command>Add</command></response>";
				ps.close();
				con.commit();
			} catch (Exception e) {
				xml = "<response><status>Notadded</status></response>";
				e.printStackTrace();
			}

		
        }
        
       
	    System.out.println(xml);
	    out.println(xml);
	
                           
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType(CONTENT_TYPE);
	        
	        
	        /* Variables Declaration */ 
	       
		   Connection con=null;
	        
	      
	        /* Session Checking */
	        HttpSession session = request.getSession(false);       
	              
	      
	        /* Database Connection */
	        try {
	        	LoadDriver driver = new LoadDriver();
				con=driver.getConnection();
				CommonModel cm=new CommonModel();
	        } catch (Exception e) {
	            System.out.println("Exception in opening connection :" + e);
	           

	        }
	        
	        
	        /* Variables Declaration */ 
	        
	        PreparedStatement ps=null;
	        String HO_accunitid=null;
	        String HO_officeid=null;
	        int HO_cashbookyear=0;
	        int HO_cashbookmonth=0;
	        
	        
	        String comRemarks =null;
	        
	        int TotalRecords=0;
	        
	        
	        String chckparameter_Voucher_no[]=null;
	        String empids[]=null;
	        String Office_acctofficeid[] =null;
	       
	        
	      
	        int err_code=0;
	        
	        
	     
	       
	         /* Get User ID */ 
	         String update_user=(String)session.getAttribute("UserId");
	       
	        
	       
	         
	        //----------------------------------------------------------------------------------------------//
	         /* Get voucher Number from Selected Check Box */         
	      
	         
	         /* Get Office Accounting Unit ID */          
	          try {
	        	  empids = request.getParameterValues("empid");  
	          }
	          catch (Exception e) {
	              System.out.println("Error getting Accounting Unit ID "+e);
	          }
	         int cmbAcc_UnitCode=0;
	         /* Get Office Accounting for Office ID */         
	          try{cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));}
	          catch(NumberFormatException e){System.out.println("exception"+e );}
	          System.out.println("cmbAcc_UnitCode "+cmbAcc_UnitCode);
	             
	             
	         int cmbOffice_code=0;
	          /** Get Accounting for Office ID */
	          try{cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));}
	          catch(NumberFormatException e){System.out.println("exception"+e );}
	          System.out.println("cmbOffice_code "+cmbOffice_code);
	          
	          
	             int payGroupId=0;
	          /** Account Type */
	          try{payGroupId=Integer.parseInt(request.getParameter("pay_group_id"));}
	          catch(Exception e){System.out.println("exception"+e );}
	          System.out.println("payGroupId "+payGroupId);
	          
	          int subGroupId=0;
	          
	          try{subGroupId=Integer.parseInt(request.getParameter("pay_bill_subgroup_id"));}
	          catch(Exception e){System.out.println("exception"+e );}
	          System.out.println("subGroupId "+subGroupId);
	          
	   int sysYear=0;
	          
	          try{sysYear=Integer.parseInt(request.getParameter("syear"));}
	          catch(Exception e){System.out.println("exception"+e );}
	          System.out.println("sysYear "+sysYear);
	          
	  int sysMonth=0;
	          
	          try{sysMonth=Integer.parseInt(request.getParameter("smonth"));}
	          catch(Exception e){System.out.println("exception"+e );}
	          System.out.println("sysMonth "+sysMonth);
	          
	          try
	          {
	     	   chckparameter_Voucher_no = request.getParameterValues("chckparameter");  
	           
	          }
	          catch(Exception e)
	          {
	     	   System.out.println("Error 1 ---->"+e);
	          }
	          
	          
	          
	        try
	         {
	           con.clearWarnings();
	           con.setAutoCommit(false);
	           
	           
	           /** Main For Loop. It will iterate all records */
	         
	     	      for(int k=0;k<chckparameter_Voucher_no.length;k++)
	     	      {
	     	    	  
	     	    	  int place=Integer.parseInt(chckparameter_Voucher_no[k]);
	     	    	  
	     	    	  
	     	    	  int empId=Integer.parseInt(empids[place]);
	     	    	ps=con.prepareStatement("update HRM_PAY_REG_BILL_PROC_EXCLSN set REASON_FOR_EXCLUSION=? where ACCOUNTING_UNIT_ID=? and AND ACCOUNTING_FOR_OFFICE_ID=?  AND PAY_BILL_GROUP_ID =? AND PAY_BILL_SUB_GROUP_ID=? AND PAY_PROCESS_YEAR=? AND PAY_PROCESS_MONTH=? and EMPLOYEE_ID=? ");  
	     	    	ps.setInt(1,cmbAcc_UnitCode);
                	ps.setInt(2,cmbOffice_code);
                	ps.setInt(3,payGroupId);
                	ps.setInt(4,subGroupId);
                	ps.setInt(5,sysYear);
                	ps.setInt(6,sysMonth);
                	ps.setInt(7,empId);  
                	ps.executeUpdate();
                	
	     	        
	     	      }
	     	      
	              
	              /** Only true condition */
	             
	                  
	                    
	                    
	         }catch(Exception e){
	        	 System.out.println(e);
	         }          
	                    
	                    
	                    
	               
	                
	                
	     	
	                                                      
	        
	         
	        }
	        
	        
	    
	       
	        
	        
	        }