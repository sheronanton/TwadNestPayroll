package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
public class Hrm_Pay_Emp_list_order_updation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	String command = "";
	String xml = "";
	String [] emp_id;
	String [] list_seq;
	String [] list_type;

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
   			
   		
//   			String updatedby = (String) session.getAttribute("UserId");    
               
        
        /** Set Content Type */
        response.setContentType(CONTENT_TYPE);
        response.setHeader("Cache-Control","no-cache");
        PrintWriter out = response.getWriter();
        
        
        
        /** Variables Declaration */
        int cmbAcc_UnitCode=0;
        int cmbOffice_code=0;   
  
xml="";
        String strCommand="";           

        String paysub="";
        
        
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

           
           
        /** Get Accounting for Office ID */
        try{cmbOffice_code=Integer.parseInt(request.getParameter("acc_off_id"));}
        catch(NumberFormatException e){System.out.println("exception"+e );}
        System.out.println("cmbOffice_code "+cmbOffice_code);
        
        
           String payGroupId="";
        /** Account Type */
        try{payGroupId=request.getParameter("pay_group_id");}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("payGroupId "+payGroupId);
        
        try{paysub=request.getParameter("paysub");}
        catch(Exception e){System.out.println("exception"+e );}
        System.out.println("paysub "+paysub);

      
        

        

        
      
     
        
        if(strCommand.equalsIgnoreCase("employeedetails") ) 
        {
        
        
        
       
             String CONTENT_TYPE = "text/xml; charset=windows-1252";
             response.setContentType(CONTENT_TYPE);
            
              xml="<response><command>employeedetails</command>";
       

                  
                  
                  
                  try {
                  	
                  	
                	  String  sql="SELECT b.empid , " +
"  b.emp_name " +
"  ||'-' " +
"  ||'-' " +
"  ||coalesce(dob,'') AS emp_name, " +
"  d.desi , " +
"  LIST_SEQ_NO " +
"FROM " +
"  (SELECT EMPLOYEE_ID " +
"  FROM HRM_PAY_BILL_GROUP_EMP_LINK " +
"  WHERE ACCOUNTING_UNIT_ID    =? " +
"  AND ACCOUNTING_FOR_OFFICE_ID=? " +
"  AND PAY_BILL_GROUP_ID       =? " +
"  AND PAY_BILL_SUBGROUP_ID       =?   " +
"  ) a " +
"LEFT OUTER JOIN " +
"  (SELECT EMPLOYEE_ID, LIST_SEQ_NO FROM HRM_PAY_EMP_LIST_ORDER_MST " +
"  ) li " +
"ON li.EMPLOYEE_ID=a.EMPLOYEE_ID " +
"LEFT OUTER JOIN " +
"  (SELECT employee_id AS empid, " +
"    gpf_no, " +
"    (employee_name " +
"    ||'.' " +
"    ||employee_initial)                 AS EMP_NAME, " +
"    TO_CHAR(DATE_OF_BIRTH,'dd/mm/yyyy') AS dob " +
"  FROM hrm_mst_employees " +
"  )b " +
"ON a.employee_id=b.empid " +
"LEFT OUTER JOIN " +
"  ( SELECT designation_id,employee_id AS empid FROM HRM_EMP_CURRENT_POSTING " +
"  )cc " +
"ON cc.empid=a.employee_id " +
"LEFT OUTER JOIN " +
"  ( SELECT designation_id,DESIGNATION AS desi FROM HRM_MST_DESIGNATIONS " +
"  )d " +
"ON cc.DESIGNATION_ID=d.DESIGNATION_ID " +
"ORDER BY LIST_SEQ_NO" ;
                  	
                  	System.out.println("sql data "+sql);
                  	
                  	ps=con.prepareStatement(sql);
                  	ps.setInt(1,cmbAcc_UnitCode);
                  	ps.setInt(2,cmbOffice_code);
                  	ps.setString(3,payGroupId);
                  	ps.setString(4,paysub);
//                  	
//                  	ps.setInt(4,sysYear);
//                  	ps.setInt(5,sysMonth);
//                  	ps.setInt(6, pay_process_id);
//                  	ps.setString(7, pay_element);
                  	
                 int count=0; 	
                  	
                  	rs=ps.executeQuery();
                  	while(rs.next())
                  	{
                  		xml=xml+"<count><empid>"+rs.getInt("empid")+"</empid>";                  
                  		xml=xml+"<emp_name>"+rs.getString("emp_name")+"</emp_name>";
                  		xml=xml+"<designation>"+rs.getString("desi")+"</designation>";                  	
                  		xml=xml+"<LIST_SEQ_NO>"+rs.getInt("LIST_SEQ_NO")+"</LIST_SEQ_NO></count>";
                  		
                  		count++;
                  		
                  	}
                  	
                  	if(count>0)
                  	{
                  		
                  		 xml=xml+"<flag>success</flag>";
                  	}else
                  		 xml=xml+"<flag>norecords</flag>";	
                          
                       
                  }catch(Exception e){
                	  e.printStackTrace();
                  }
                  xml=xml+"</response>";
             

                       
                 
            }

        
       
	    System.out.println(xml);
	    out.println(xml);
	
                           
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType(CONTENT_TYPE);


	        PrintWriter out = response.getWriter();
	        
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
	      
	        
	        
	     
	       
	        
	         String update_user=(String)session.getAttribute("UserId");
	       
	        
	       
	         
	        //----------------------------------------------------------------------------------------------//
	         /* Get voucher Number from Selected Check Box */         
	      
	         
	         /* Get Office Accounting Unit ID */          
	     
	        
	             
	             
	      
	         
	          
	         
	          
	            emp_id=request.getParameterValues("emp_id");
		        list_seq=request.getParameterValues("list_seq");
		        list_type=request.getParameterValues("list_type"); 
		        for(int i=0;i<emp_id.length;i++){
		        System.out.println("Emp_id="+emp_id[i]);
      		  System.out.println("list_seq="+list_seq[i]);
      		  System.out.println("list_type="+list_type[i]);
		        }
		        command=request.getParameter("command");
	       xml="<response>";
	       int cnt=0;
	              if(command.equalsIgnoreCase("update")){
	            	  xml = xml+"<command>update</command>";
	        		  System.out.println("***********************************************************");
	            	  for(int i=0;i<emp_id.length;i++){
	            		  ps=null;
	            		  String sql="";
	        
	            		  System.out.println("Emp_id="+emp_id[i]);
	            		  System.out.println("list_seq="+list_seq[i]);
	            		  System.out.println("list_type="+list_type[i]);
	            		  if(list_type[i].equalsIgnoreCase("in") && Integer.parseInt(list_seq[i])!=0){
	            			  sql="INSERT INTO HRM_PAY_EMP_LIST_ORDER_MST (  EMPLOYEE_ID,LIST_SEQ_NO )  VALUES  (    ?,    ?  )";
	            			  
	    	            	  try {
	    	            		  System.out.println(sql);
	    	          			ps=con.prepareStatement(sql);
	    	          			ps.setInt(1, Integer.parseInt(emp_id[i]));
	    	            		  ps.setInt(2, Integer.parseInt(list_seq[i]));
	    	            
	    			
	    						  ps.executeUpdate();
	    					} 
	    	            	  catch (SQLException e) {
	    	            		  System.out.println(e);
	    						e.printStackTrace();
	    					}
	            		  }
	            
	            		  else if(list_type[i].equalsIgnoreCase("up"))
	            		  {
	            			  sql= "UPDATE HRM_PAY_EMP_LIST_ORDER_MST SET LIST_SEQ_NO   = ? WHERE EMPLOYEE_ID = ?";
	            			  try {
	    	            		  System.out.println(sql);
	    	          			ps=con.prepareStatement(sql);
	    	          		  ps.setInt(1, Integer.parseInt(list_seq[i]));
	    	          			ps.setInt(2, Integer.parseInt(emp_id[i]));
	    	            	
	    	            
	    			
	    						  ps.executeUpdate();
	    					} 
	    	            	  catch (SQLException e) {
	    	            		  System.out.println(e);
	    						e.printStackTrace();
	    					}
	            		  }
	            	
					cnt++;
	            	  }
	            	if(cnt>0){
	            		xml = xml+"<flag>success</flag>";
	            	}
	            	else
	            		xml = xml+"<flag>failure</flag>";
	            	  
	              }
	             
	              xml = xml+"</response>";      
	               
	      	    System.out.println(xml);
	    	    out.println(xml);  
	                
	     	
	                                                      
	        
	         
	        }
	        
	        
	    
	       
	        
	        
	        }