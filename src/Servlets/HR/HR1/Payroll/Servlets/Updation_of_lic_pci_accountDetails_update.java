package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Updation_of_lic_pci_accountDetails_update
 */
public class Updation_of_lic_pci_accountDetails_update extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Updation_of_lic_pci_accountDetails_update() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection con=null;
		int Accounts_id, txtEmployeeid,auto_no = 0,amt_recovery,yr_recovery_effect,cmbAcc_UnitCode,cmbOffice_code,institution_id;
		String institution, policy_no, Remarks,cmbsgroup,institution_branch,yr_recovery_effect1;
		HttpSession session=request.getSession(false);
		try {
		        LoadDriver load = new LoadDriver();
		        con = load.getConnection();
		      }
		      catch(Exception e)
		          {
		      	e.printStackTrace();
		             System.out.println("Exception in openeing connection :"+e); 
		             //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
		             
		          }
		      

		      String userid=(String)session.getAttribute("UserId");
		      System.out.println("session id is:"+userid);
		    
		      String updatedby=(String)session.getAttribute("UserId");
		ResultSet rs=null,rss=null,rs1=null;
		PreparedStatement ps=null,pss=null,ps1=null;
		String xml="";
		int t_id=0;
		String t_desc;

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control","no-cache");  

		//System.out.println("java");

		String command;  
		command = request.getParameter("command");
		
		 if(command.equalsIgnoreCase("empcheck"))
	        {
				
				System.out.println("Employee checking");
				xml="";
				xml+="<response><command>empcheck</command>";
				try{
					System.out.println("Into try");
					int emp_id=Integer.parseInt(request.getParameter("emp_id"));
					System.out.println("empid:"+emp_id);
					
					int pay_group_id=Integer.parseInt(request.getParameter("pay_group_id"));
					System.out.println("pay_group_id:"+pay_group_id);
				
					//ps=con.prepareStatement("select EMPLOYEE_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID=?");
					ps=con.prepareStatement("select EMPLOYEE_ID from HRM_PAY_BILL_GROUP_EMP_LINK where EMPLOYEE_ID=? and PAY_BILL_GROUP_ID=?");
					ps.setInt(1,emp_id);
					ps.setInt(2,pay_group_id);
					rs=ps.executeQuery();
					System.out.println("QUERY:"+rs);
					if(rs.next()){
						xml=xml+"<flag>success</flag>";
						xml=xml+"<emp_id>"+ rs.getString("EMPLOYEE_ID")+"</emp_id>";
					}
					else{
						xml=xml+"<flag>failure</flag>";
					}
				}
				catch(Exception e){
					xml=xml+"<flag>failure</flag>";
					System.out.println("ERROR : "+e);
					
				}
				xml=xml+"</response>";
				System.out.println("xml  with response tag"+xml);	 
			}

		if(command.equalsIgnoreCase("load3"))
		{
		           System.out.println("Getting values");
		            xml="<response><command>load3</command>";
		            txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
		            //System.out.println("txtEmployeeid: " + txtEmployeeid);
		          try
		            {
//		            ps=con.prepareStatement("select RETYEAR from ALLRETIREMENTVIEW where EMPLOYEE_ID=?");
//		            ps.setInt(1,txtEmployeeid);
//		            System.out.println("txtEmployeeid1:"+txtEmployeeid);
//		            rs=ps.executeQuery();
//		            System.out.println("resultset:"+rs);
		            
		            //ps1=con.prepareStatement("select ACCOUNT_ID,POLICY_AC_NO,AMOUNT_OF_RECOVERY,RECOVERY_UPTO_YEAR,REMARKS,INSTITUTION_ID,BRANCH_ID,MONTHS_OF_RECOVERY from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=?");
		      
		        	    ps1=con.prepareStatement("SELECT dd.EMPLOYEE_ID, " +
		        	    		"  aa.DESIGNATION_ID, " +
		        	    		"  bb.EMPLOYEE_NAME, " +
		        	    		"  cc.DESIGNATION, " +
		        	    		"  dd.ACCOUNT_ID " +
		        	    		"FROM " +
		        	    		"  (SELECT EMPLOYEE_ID, " +
		        	    		"    ACCOUNT_ID " +
		        	    		"  FROM HRM_PAY_EMP_LIC_PLI_AC_MST " +
		        	    		"  WHERE EMPLOYEE_ID= "+txtEmployeeid+" " +
		        	    		"  AND PROCESS_FLOW_ID <> 'FR' " +
		        	    		"  )dd " +
		        	    		"LEFT OUTER JOIN " +
		        	    		"  (SELECT EMPLOYEE_ID, " +
		        	    		"    DESIGNATION_ID " +
		        	    		"  FROM HRM_EMP_CURRENT_POSTING " +
		        	    		"  ORDER BY EMPLOYEE_ID " +
		        	    		"  )aa " +
		        	    		"ON dd.EMPLOYEE_ID=aa.EMPLOYEE_ID " +
		        	    		"LEFT OUTER JOIN " +
		        	    		"  (SELECT EMPLOYEE_ID,EMPLOYEE_NAME FROM HRM_MST_EMPLOYEES " +
		        	    		"  )bb " +
		        	    		"ON dd.EMPLOYEE_ID=bb.EMPLOYEE_ID " +
		        	    		"LEFT OUTER JOIN " +
		        	    		"  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
		        	    		"  )cc " +
		        	    		"ON aa.DESIGNATION_ID=cc.DESIGNATION_ID");
		           // ps1.setInt(1,txtEmployeeid);
		           // System.out.println("txtEmployeeid1:"+txtEmployeeid);
		            rs1=ps1.executeQuery();
		           // System.out.println("resultset:"+rs1);
		            
		            //	String monthss=request.getParameter("my_Arr");
		            
		            xml=xml+"<flag>success</flag>";
		            System.out.println("flag:"+xml);
		            

		            
		            while(rs1.next())
		            {
		            	xml=xml+"<emp_name>"+ rs1.getString("EMPLOYEE_NAME")+"</emp_name>";
		          	  	xml=xml+"<desg_name>"+ rs1.getString("DESIGNATION")+"</desg_name>";
		            	xml=xml+"<Accounts_id>"+ rs1.getInt("ACCOUNT_ID")+"</Accounts_id>";
		            	
		            	
//		            	xml=xml+"<yr_recovery_effect>"+ rs.getString("ACCOUNT_ID")+"</yr_recovery_effect>";
		            	
		            	
		            	
		            	
		            	//System.out.println("xml:"+xml);
		            }
		            
		        }
		        catch(Exception e)
		        {
		      	  System.out.println("exception in retriving"+e);
		            xml=xml+"<flag>failure</flag>";  
		        }
		        xml=xml+"</response>";
		        System.out.println("xml:"+xml);
		        
		}

		//CODE FOR EMPLOYEE ID CHECK
		if(command.equalsIgnoreCase("idcheck"))
		  {
		      xml="<response><command>idcheck</command>";
		      try 
		          {
		    	  txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
		    	  ps = con.prepareStatement("select * from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=?"); 
		              ps.setInt(1,txtEmployeeid);
		              rs1 = ps.executeQuery();                       
		              if(rs1.next())      
		              {
		            	  xml=xml+"<flag>success</flag>"; 
		                 
		              }
		              else 
		              {
		            	  xml=xml+"<flag>failure</flag>"; 
		                  System.out.println("xml"+xml);
		              }
		          }
		      catch(Exception e1)
		          { 
		          System.out.println("Exception in idcheck ===> "+e1);
		          }  
		      xml=xml+"</response>";
		      System.out.println("xml "+xml);
		  }

		if(command.equalsIgnoreCase("loaddetails"))
		{
		           System.out.println("Getting values");
		            xml="<response><command>loaddetails</command>";
		            txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
		             int  Accounts_id1=Integer.parseInt(request.getParameter("Accounts_id1"));
		        
		          try
		            {

		      
		        	    ps1=con.prepareStatement("SELECT dd.EMPLOYEE_ID, " +
		        	    		"  dd.POLICY_AC_NO, " +
		        	    		"  dd.AMOUNT_OF_RECOVERY, " +
		        	    		"  dd.RECOVERY_UPTO_YEAR, " +
		        	    		"  dd.REMARKS, " +
		        	    		"  dd.INSTITUTION_ID, " +
		        	    		"  dd.BRANCH_ID, " +
		        	    		"  dd.RECOVERY_UPTO_MONTH , " +
		        	    		"  dd.MONTHS_OF_RECOVERY, " +
		        	    		"  ee.RETYEAR " +
		        	    		"FROM " +
		        	    		"  (SELECT EMPLOYEE_ID, " +
		        	    		"    ACCOUNT_ID, " +
		        	    		"    POLICY_AC_NO, " +
		        	    		"    AMOUNT_OF_RECOVERY, " +
		        	    		"    RECOVERY_UPTO_YEAR, " +
		        	    		"    REMARKS, " +
		        	    		"    INSTITUTION_ID, " +
		        	    		"    RECOVERY_UPTO_MONTH , " +
		        	    		"    BRANCH_ID, " +
		        	    		"    MONTHS_OF_RECOVERY " +
		        	    		"  FROM HRM_PAY_EMP_LIC_PLI_AC_MST " +
		        	    		"  WHERE EMPLOYEE_ID= "+txtEmployeeid+" " + 
		        	    		"AND ACCOUNT_ID="+Accounts_id1+" "+
		        	    		"  )dd " +
		        	    		"LEFT OUTER JOIN " +
		        	    		"  (SELECT EMPLOYEE_ID, RETYEAR FROM ALLRETIREMENTVIEW ORDER BY EMPLOYEE_ID " +
		        	    		"  )ee " +
		        	    		"ON dd.EMPLOYEE_ID=ee.EMPLOYEE_ID");
		          
		            rs1=ps1.executeQuery();

		            
		            xml=xml+"<flag>success</flag>";
		            System.out.println("flag:"+xml);
		            

		            
		            while(rs1.next())
		            {
		            	xml=xml+"<institution>"+ rs1.getString("INSTITUTION_ID")+"</institution>";
		            	xml=xml+"<institution_branch>"+ rs1.getInt("BRANCH_ID")+"</institution_branch>";
		            	xml=xml+"<policy_no>"+ rs1.getString("POLICY_AC_NO")+"</policy_no>";
		            	xml=xml+"<amt_recovery>"+ rs1.getInt("AMOUNT_OF_RECOVERY")+"</amt_recovery>";
		            	xml=xml+"<yr_recovery_effect>"+ rs1.getInt("RECOVERY_UPTO_YEAR")+"</yr_recovery_effect>";
		            	xml=xml+"<RECOVERY_UPTO_MONTH>"+ rs1.getInt("RECOVERY_UPTO_MONTH")+"</RECOVERY_UPTO_MONTH>";
		            	xml=xml+"<Remarks>"+ rs1.getString("REMARKS")+"</Remarks>";
		            	xml=xml+"<monthss>"+ rs1.getString("MONTHS_OF_RECOVERY")+"</monthss>";
		            	xml=xml+"<yr_recovery_effect1>"+ rs1.getString("RETYEAR")+"</yr_recovery_effect1>";
		            	
		            	        	
		            	
		            	System.out.println("xml:"+xml);
		            }
		            
		        }
		        catch(Exception e)
		        {
		      	  System.out.println("exception in retriving"+e);
		            xml=xml+"<flag>failure</flag>";  
		        }
		        xml=xml+"</response>";
		        System.out.println("xml:"+xml);
		        
		}
		
		
		
		

		else if (command.equalsIgnoreCase("inschk1"))
		{
			xml="<response><command>inschecking</command>"; 
		  try 
		          {
		              ps = con.prepareStatement("select INSTN_ID,INSTN_NAME from HRM_PAY_INSTN_MST  where PROCESS_FLOW_STATUS_ID='FR'");
		              rs = ps.executeQuery();
		              xml=xml+"<flag>success</flag>";
		             
		              while (rs.next()) 
		                  {
		                      xml=xml+"<institution>"+rs.getString("INSTN_ID")+"</institution>";                    
		                      xml=xml+"<institution_name>"+rs.getString("INSTN_NAME")+"</institution_name>";
		                    
		                  }
		          }
		    catch(Exception e) 
		          {
		                  System.out.println("Exception in statechk ===> "+e);   
		                  xml=xml+"<flag>failure</flag>";  
		          }
		      xml=xml+"</response>";
		      //System.out.println("xml  with response tag"+xml);
		}

		//branch code
		else if (command.equalsIgnoreCase("branchchk2"))
		{
			xml="<response><command>branchchk2</command>"; 
		  try 
		          {
		              ps = con.prepareStatement("select INSTN_BRANCH_ID,INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST  where PROCESS_FLOW_STATUS_ID='FR'");
		              rs = ps.executeQuery();
		              xml=xml+"<flag>success</flag>";
		              //System.out.println("xml"+xml);
		              while (rs.next()) 
		              {  xml=xml+"<institution_id>"+rs.getString("INSTN_BRANCH_ID")+"</institution_id>";
		                  xml=xml+"<institution_branch>"+rs.getString("INSTN_BRANCH_NAME")+"</institution_branch>";
		                  //System.out.println("branch_name"+rs.getString("INSTN_BRANCH_NAME"));
		              }
		          }
		    catch(Exception e) 
		          {
		                  System.out.println("Exception in branck2 ===> "+e);   
		                  xml=xml+"<flag>failure</flag>";  
		          }
		      xml=xml+"</response>";
		      System.out.println("xml  with response tag"+xml);
		}



		else if(command.equalsIgnoreCase("branchchk"))
		{
		  xml="<response><command>branchchk</command>"; 
		  try 
		          {
		  		
		  		institution=request.getParameter("institution");
		  		System.out.println(institution);
		              ps = con.prepareStatement("select INSTN_BRANCH_ID,INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST where INSTN_ID='"+institution+"' And PROCESS_FLOW_STATUS_ID='FR'");
		              rs = ps.executeQuery();
		              xml=xml+"<flag>success</flag>";
		              while (rs.next()) 
		                  {  xml=xml+"<institution_id>"+rs.getString("INSTN_BRANCH_ID")+"</institution_id>";
		                      xml=xml+"<institution_branch>"+rs.getString("INSTN_BRANCH_NAME")+"</institution_branch>";
		                      //System.out.println("branch_name"+rs.getString("INSTN_BRANCH_NAME"));
		                  }
		          }
		    catch(Exception e) 
		          {
		                  System.out.println("Exception in branchchk ===> "+e);   
		                  xml=xml+"<flag>failure</flag>";  
		          }
		      xml=xml+"</response>";
		      //System.out.println("xml  with response tag  2"+xml);
		      
		}
		
		//CODE FOR POLICY ID CHECKING
        else if(command.equalsIgnoreCase("checkpolicy"))
          {
              xml="<response><command>checkpolicy</command>";
              try 
                  {
            	  txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
            	  System.out.println("Employee Id"+txtEmployeeid);
            	  institution = request.getParameter("institution");
            	  System.out.println("Institution"+institution);
      			  institution_id=Integer.parseInt(request.getParameter("institution_id"));
      			  System.out.println("institution_id"+institution_id);
      			  policy_no=request.getParameter("policy_no");
      			  System.out.println("policy_no"+policy_no);
            	  
            	  
            	  
            	  ps = con.prepareStatement("select EMPLOYEE_ID,POLICY_AC_NO from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=? And INSTITUTION_ID=? And BRANCH_ID=? And POLICY_AC_NO=? ");
            	  System.out.println("Prepare Statement"+ps);
            	  
                      ps.setInt(1,txtEmployeeid);
                      ps.setString(2, institution);
      				  ps.setInt(3, institution_id);
      				  ps.setString(4, policy_no);

                      rs = ps.executeQuery();  
                      
                      System.out.println("rs"+rs);
                      
                      if(rs.next())      
                      {
                          xml=xml+"<flag>failure</flag>";
                      }
                      else 
                      {
                          xml=xml+"<flag>success</flag>";    
                      }
                  }
              catch(Exception e1)
                  { 
                  System.out.println("Exception in Policy idcheck ===> "+e1);
                  }  
              xml=xml+"</response>";
          }
	 
		 //SOCIETY CHECKING
		 
        else if(command.equalsIgnoreCase("societycheck"))
        {
            xml="<response><command>societycheck</command>";
            try 
                {
            	System.out.println("Into Society Checking");
          	    txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
          	    System.out.println("Employee Id"+txtEmployeeid);
          	    institution = request.getParameter("institution");
          	    System.out.println("Institution"+institution);
    			institution_id=Integer.parseInt(request.getParameter("institution_id"));
    			System.out.println("institution_id"+institution_id);
    			  
          	  
          	  
          	  
          	  //ps = con.prepareStatement("select EMPLOYEE_ID,POLICY_AC_NO from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=? And INSTITUTION_ID='LIC' And BRANCH_ID=? And POLICY_AC_NO=? ");
          	  ps = con.prepareStatement("select EMPLOYEE_ID,INSTITUTION_ID,BRANCH_ID from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=? And INSTITUTION_ID='THIRFT' And BRANCH_ID=?");
          	  System.out.println("Prepare Statement"+ps);
          	  
                    ps.setInt(1,txtEmployeeid);
    				ps.setInt(2, institution_id);
    				 

                    rs = ps.executeQuery();  
                    
                    System.out.println("rs"+rs);
                    
                    if(rs.next())      
                    {
                        xml=xml+"<flag>failure</flag>";
                    }
                    else 
                    {
                        xml=xml+"<flag>success</flag>";    
                    }
                }
            catch(Exception e1)
                { 
                System.out.println("Exception in Policy idcheck ===> "+e1);
                }  
            xml=xml+"</response>";
        }
		
		


		//Delete function

		else if(command.equalsIgnoreCase("deleted"))
		{ 
		    xml="<response><command>deleted</command>";
		    txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
		    //System.out.println("txtEmployeeid:"+txtEmployeeid);
		    int  Accounts_id1=Integer.parseInt(request.getParameter("Accounts_id1"));
		    System.out.println("Accounts_id1:"+Accounts_id1);
		    try 
		        {
		            ps = con.prepareStatement("delete from HRM_PAY_EMP_LIC_PLI_AC_MST where EMPLOYEE_ID=? And ACCOUNT_ID=?");  
		            ps.setInt(1,txtEmployeeid);
		            ps.setInt(2,Accounts_id1);
		            ps.executeUpdate();
		            xml = xml+"<flag>success</flag>";
		            xml=xml+"<txtEmployeeid>" + txtEmployeeid + "</txtEmployeeid>";
		            xml = xml + "<Accounts_id>" + Accounts_id1 + "</Accounts_id>";
		        }
		    catch(Exception e) 
		        {
		            xml=xml+"<flag>failure</flag>";
		        }
		    xml=xml+"</response>";
		} 

		//Update Function

		else if(command.equalsIgnoreCase("update"))
		{
			int policy_no1=0;
		    xml="<response><command>update</command>";
		    txtEmployeeid=Integer.parseInt(request.getParameter("txtEmployeeid"));
		    //System.out.println("txtEmployeeid:"+txtEmployeeid);
		    int  Accounts_id1=Integer.parseInt(request.getParameter("Accounts_id1"));
		    System.out.println("Accounts_id1:"+Accounts_id1);
			institution = request.getParameter("institution");
			institution_id=Integer.parseInt(request.getParameter("institution_id"));
			policy_no=request.getParameter("policy_no");
			amt_recovery=Integer.parseInt(request.getParameter("amt_recovery"));
			int eff_month=Integer.parseInt(request.getParameter("eff_month"));
			//cmbsgroup=request.getParameter("cmbsgroup");
			if(policy_no.equals(""))
	        {
			  policy_no1=0;
	        }
		 if(amt_recovery==0)
	        {
			 amt_recovery=0;
	        }
			yr_recovery_effect=Integer.parseInt(request.getParameter("yr_recovery_effect"));
			Remarks = request.getParameter("Remarks");   
			String monthss=request.getParameter("my_Arr");
			
			
		    try {
		            ps = con.prepareStatement("update HRM_PAY_EMP_LIC_PLI_AC_MST set INSTITUTION_ID=?,BRANCH_ID=?,POLICY_AC_NO=?,AMOUNT_OF_RECOVERY=?,RECOVERY_UPTO_YEAR=?,REMARKS=?,MONTHS_OF_RECOVERY=?,PROCESS_FLOW_ID='MD' , RECOVERY_UPTO_MONTH=? where EMPLOYEE_ID=? And ACCOUNT_ID=?");    
		            ps.setString(1, institution);
		            ps.setInt(2, institution_id);
		            ps.setString(3, policy_no);
		            ps.setInt(4, amt_recovery);
		            ps.setInt(5, yr_recovery_effect);
		            ps.setString(6, Remarks);
		            ps.setString(7, monthss);
		            ps.setInt(8, eff_month);
		            ps.setInt(9,txtEmployeeid);
		            ps.setInt(10,Accounts_id1);
		            ps.executeUpdate();
		            
		            xml=xml+"<flag>success</flag>";
		            xml = xml + "<Accounts_id>" + Accounts_id1 + "</Accounts_id>";
		    		xml = xml + "<txtEmployeeid>" + txtEmployeeid + "</txtEmployeeid>";
		    		xml = xml + "<institution>" + institution + "</institution>";
		    	//	xml = xml + "<institution_id>" + institution_id + "</institution_id>";
		    		xml = xml + "<policy_no>" + policy_no + "</policy_no>";
		    		xml = xml + "<amt_recovery>" + amt_recovery + "</amt_recovery>";
		    		//xml = xml + "<cmbsgroup>" + cmbsgroup + "</cmbsgroup>";
		    		xml = xml + "<yr_recovery_effect>" + yr_recovery_effect + "</yr_recovery_effect>";
		    		xml = xml + "<Remarks>" + Remarks + "</Remarks>";
		    		//xml = xml + "<cmbAcc_UnitCode>" + cmbAcc_UnitCode + "</cmbAcc_UnitCode>";
		    		//xml = xml + "<cmbOffice_code>" + cmbOffice_code + "</cmbOffice_code>";
		          
		        }
		    catch(Exception e)
		        {
		             System.out.println("exception in update is"+e);
		             xml=xml+"<flag>failure</flag>";
		        }
		    xml=xml+"</response>";
		    System.out.println("xml"+xml);
		}





		out.println(xml);
		out.close();
	}

}
