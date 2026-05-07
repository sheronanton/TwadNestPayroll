package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Updation_of_lic_pci_accountDetails
 */
public class Updation_of_lic_pci_accountDetails_List extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Updation_of_lic_pci_accountDetails_List() {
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
        String institution, policy_no, Remarks,cmbsgroup,institution_branch;
        HttpSession session=request.getSession(false);
        try {
        		LoadDriver load = new LoadDriver();
                con=load.getConnection();
             }catch(Exception e)
                    {
                	e.printStackTrace();
                       //System.out.println("Exception in openeing connection :"+e); 
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                       
                    }
                

                String userid=(String)session.getAttribute("UserId");
                //System.out.println("session id is:"+userid);
              
                String updatedby=(String)session.getAttribute("UserId");
        ResultSet rs=null,rss=null;
        PreparedStatement ps=null,pss=null;
        String xml="";
        int t_id=0;
        String t_desc;
    
        response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        response.setHeader("Cache-Control","no-cache");  
  
        System.out.println("java");
        
        String command;  
        command = request.getParameter("command");
        System.out.println("command is"+command);
        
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
        
        
        
		 if(command.equalsIgnoreCase("load2"))
			{		
			 			  //System.out.println("Into the servlet");
	                      //System.out.println("Getting values");
	                      xml="<response><command>load1</command>";
	                      txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
	                      //System.out.println("emp id: " + txtEmployeeid);
	                      try
	                      {
	                      ps=con.prepareStatement("SELECT * " +
               "FROM " +
               "  (SELECT EMPLOYEE_ID, " +
               "    DESIGNATION_ID, " +
               "  FROM HR_MST_EMP_CURRENT_POSTING " +
               "  ORDER BY EMPLOYEE_ID " +
               "  ) aa " +
               "LEFT OUTER JOIN " +
               "  (SELECT EMPLOYEE_NAME FROM HRM_MST_EMPLOYEES " +
               "  )bb " +
               "ON aa.EMPLOYEE_ID=bb.EMPLOYEE_ID "+ "LEFT OUTER JOIN " +
               "  (SELECT DESIGNATION FROM HRM_MST_DESIGNATIONS " +
               "  )cc " +
               "ON aa.DESIGNATION_ID=cc.DESIGNATION_ID ");
	                      ps.setInt(1,txtEmployeeid);
	                      //System.out.println("emp id:"+txtEmployeeid);
	                      rs=ps.executeQuery();
	                      //System.out.println("resultset:"+rs);
	                      xml=xml+"<flag>success</flag>";
	                      //System.out.println("flag:"+xml);
	                      
	                      while(rs.next())
	                      {
	                    	  xml=xml+"<emp_name>"+ rs.getString("EMPLOYEE_NAME")+"</emp_name>";
	                    	  xml=xml+"<desg_name>"+ rs.getString("DESIGNATION")+"</desg_name>";
	                    	  //xml=xml+"<desg_name1>"+ rs1.getInt("DESIGNATION_ID")+"</desg_name1>";
	                    	  //System.out.println("xml:"+xml);
	                    	 
	                    	  
	                      }
	                      
	                  }
	                  catch(Exception e)
	                  {
	                	  System.out.println("exception in retriving"+e);
	                      xml=xml+"<flag>failure</flag>";  
	                  }
	                  xml=xml+"</response>";
	        }	
        
        
        
		 else if (command.equalsIgnoreCase("inschk1"))
        { System.out.println("into ins check");
        	xml="<response><command>inschecking</command>"; 
            try 
                    {
                        ps = con.prepareStatement("select INSTN_ID,INSTN_NAME from HRM_PAY_INSTN_MST  where PROCESS_FLOW_STATUS_ID='FR'");
                        rs = ps.executeQuery();
                        xml=xml+"<flag>success</flag>";
                        //System.out.println("xml"+xml);
                        while (rs.next()) 
                            {
                                xml=xml+"<institution>"+rs.getString("INSTN_ID")+"</institution>";
                                //System.out.println("INSTN_ID"+rs.getString("INSTN_ID"));
                                //System.out.println("xml"+xml);
                                xml=xml+"<institution_name>"+rs.getString("INSTN_NAME")+"</institution_name>";
                                //System.out.println("INSTN_NAME"+rs.getString("INSTN_NAME"));
                                //System.out.println("xml"+xml);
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
        else if(command.equalsIgnoreCase("branchchk"))
        {
            xml="<response><command>branchchk</command>"; 
            try 
                    {
            		
            		institution=request.getParameter("institution");
            		//System.out.println(institution);
                        ps = con.prepareStatement("select INSTN_BRANCH_ID,INSTN_BRANCH_NAME from HRM_PAY_INSTN_BRANCH_MST where INSTN_ID='"+institution+"' and PROCESS_FLOW_STATUS_ID='FR'");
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
        
		 
		 
        else if(command.equalsIgnoreCase("getdetails"))
        {
            xml="<response><command>getdetails</command>"; 
            try 
                    {
            	institution="";
            	institution_branch="";
            	cmbAcc_UnitCode=0;
            	cmbOffice_code=0;
            	System.out.println("getdetails"+command);
            	String pay_group_id=request.getParameter("pay_group_id");
             	cmbAcc_UnitCode=Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
             	cmbOffice_code=Integer.parseInt(request.getParameter("cmbOffice_code"));
            	institution=request.getParameter("institution");
            	institution_branch=request.getParameter("institution_branch");
            		System.out.println(institution);
            	
            	
                        ps = con.prepareStatement("SELECT Account_Id, " +
                        		"  Mst.Employee_Id, " +
                        		"  Emp_Name, " +
                        		"  Designation, " +
                        		"  Policy_Ac_No, " +
                        		"  Amount_Of_Recovery, " +
                        		"  Months_Of_Recovery, " +
                        		"  Recovery_Upto_Year, " +
                        		"  Remarks " +
                        		"FROM " +
                        		"  (SELECT Employee_Id " +
                        		"  FROM Hrm_Pay_Bill_Group_Emp_Link " +
                        		"  WHERE Accounting_Unit_Id    =? " +
                        		"  AND Accounting_For_Office_Id=? " +
                        		"  AND Pay_Bill_Group_Id       =? " +
                        		"  )Mst " +
                        		"JOIN " +
                        		"  (SELECT Account_Id, " +
                        		"    Employee_Id, " +
                        		"    Policy_Ac_No, " +
                        		"    Amount_Of_Recovery, " +
                        		"    Months_Of_Recovery, " +
                        		"    Recovery_Upto_Year, " +
                        		"    Remarks " +
                        		"  FROM Hrm_Pay_Emp_Lic_Pli_Ac_Mst " +
                        		"  WHERE Institution_Id=? " +
                        		"  AND Branch_Id       =? " +
                        		"  )Inst " +
                        		"ON Inst.Employee_Id=Mst.Employee_Id " +
                        		"JOIN " +
                        		"  (SELECT EMPLOYEE_ID,DESIGNATION_ID,OFFICE_ID FROM hrm_emp_current_posting " +
                        		"  )des " +
                        		"ON mst.EMPLOYEE_ID=des.EMPLOYEE_ID " +
                        		"JOIN " +
                        		"  (SELECT employee_id AS emp_id, " +
                        		"    employee_prefix " +
                        		"    ||' ' " +
                        		"    ||employee_initial " +
                        		"    ||'.' " +
                        		"    ||employee_name AS emp_name " +
                        		"  FROM hrm_mst_employees " +
                        		"  ) ename " +
                        		"ON mst.EMPLOYEE_ID=ename.emp_id " +
                        		"JOIN " +
                        		"  (SELECT Designation_Id,Designation FROM Hrm_Mst_Designations " +
                        		"  )Description " +
                        		"ON Description.Designation_Id=Des.Designation_Id " +
                        		"ORDER BY Account_Id");
                        ps.setInt(1, cmbAcc_UnitCode);
                        ps.setInt(2, cmbOffice_code);
                        ps.setString(3, pay_group_id);
                        ps.setString(4, institution);
                        ps.setInt(5, Integer.parseInt(institution_branch));
                        
                        rs = ps.executeQuery();
                        int i=0;
                        while (rs.next()) 
                            { 
                            xml=xml+"<count><Account_Id>"+rs.getInt("Account_Id")+"</Account_Id>";
                        	xml=xml+"<Employee_Id>"+rs.getInt("Employee_Id")+"</Employee_Id>";
                        	xml=xml+"<Emp_Name>"+rs.getString("Emp_Name")+"</Emp_Name>";
                        	xml=xml+"<Designation>"+rs.getString("Designation")+"</Designation>";
                        	xml=xml+"<Policy_Ac_No>"+rs.getString("Policy_Ac_No")+"</Policy_Ac_No>";
                        	xml=xml+"<Amount_Of_Recovery>"+rs.getInt("Amount_Of_Recovery")+"</Amount_Of_Recovery>";
                        	xml=xml+"<Recovery_Upto_Year>"+rs.getInt("Recovery_Upto_Year")+"</Recovery_Upto_Year>";
                        	xml=xml+"<Months_Of_Recovery>"+rs.getString("Months_Of_Recovery")+"</Months_Of_Recovery>" ;
                        	xml=xml+"<Remarks>"+rs.getString("Remarks")+"</Remarks></count>";
                        	
                        	i++	;
                                
                            }
                        if(i>0)
                        xml=xml+"<flag>success</flag>";
                        else
                        	xml=xml+"<flag>failure</flag>";  
                    }
              catch(Exception e) 
                    {
                            System.out.println("Exception in branchchk ===> "+e);   
                            xml=xml+"<flag>failure</flag>";  
                    }
                xml=xml+"</response>";
                //System.out.println("xml  with response tag  2"+xml);
                
        }
		 
		 
		 
        
        //
        
        else if(command.equalsIgnoreCase("load3"))
			{
	                      //System.out.println("Getting values");
	                      xml="<response><command>load3</command>";
	                      txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
	                      //System.out.println("txtEmployeeid: " + txtEmployeeid);
	                      try
	                      {
	                      ps=con.prepareStatement("select RETYEAR from ALLRETIREMENTVIEW where EMPLOYEE_ID=?");
	                      ps.setInt(1,txtEmployeeid);
	                      //System.out.println("txtEmployeeid1:"+txtEmployeeid);
	                      rs=ps.executeQuery();
	                      //System.out.println("resultset:"+rs);
	                      xml=xml+"<flag>success</flag>";
	                      //System.out.println("flag:"+xml);
	                      
	                      while(rs.next())
	                      {
	                    	  xml=xml+"<yr_recovery_effect>"+ rs.getString("RETYEAR")+"</yr_recovery_effect>";
	                    	  //System.out.println("xml:"+xml);
	                    	 
	                    	  
	                      }
	                      
	                  }
	                  catch(Exception e)
	                  {
	                	  System.out.println("exception in retriving"+e);
	                      xml=xml+"<flag>failure</flag>";  
	                  }
	                  xml=xml+"</response>";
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
        
		//old code:
		 else if (command.equalsIgnoreCase("add")) {
   		 //System.out.println("hai");
			xml = "<response><command>add</command>";
			//System.out.println("into add");
			

			try {
				//System.out.println("INTO AUTO GENERATION");
				ps = con.prepareStatement("select max(ACCOUNT_ID) from HRM_PAY_EMP_LIC_PLI_AC_MST ");
				//System.out.println("prepare statement:" + ps);
				rs = ps.executeQuery();
				//System.out.println("result:" + rs);
				if (rs.next()) {
					auto_no = rs.getInt(1);
				}
				auto_no = auto_no + 1;
			} catch (SQLException e) {
				System.out.println("exception catched:" + e);
			}
			txtEmployeeid = Integer.parseInt(request.getParameter("txtEmployeeid"));
			institution = request.getParameter("institution");
			institution_id=Integer.parseInt(request.getParameter("institution_id"));
			policy_no=request.getParameter("policy_no");
			amt_recovery=Integer.parseInt(request.getParameter("amt_recovery"));
			//cmbsgroup=request.getParameter("cmbsgroup");
			yr_recovery_effect=Integer.parseInt(request.getParameter("yr_recovery_effect"));
			Remarks = request.getParameter("Remarks");
			cmbOffice_code = Integer.parseInt(request.getParameter("cmbOffice_code"));
			cmbAcc_UnitCode = Integer.parseInt(request.getParameter("cmbAcc_UnitCode"));
			String monthss=request.getParameter("my_Arr");
			//System.out.println("monthss"+monthss);
			
			


			try {


				ps = con.prepareStatement("INSERT " +
						"INTO HRM_PAY_EMP_LIC_PLI_AC_MST " +
						"  ( " +
						"    ACCOUNT_ID, " +
						"    EMPLOYEE_ID, " +
						"    INSTITUTION_ID, " +
						"    BRANCH_ID, " +
						"    POLICY_AC_NO, " +
						"    AMOUNT_OF_RECOVERY, " +
						"    RECOVERY_UPTO_YEAR, " +
						"    REMARKS, " +
						"    UPDATED_BY_USER_ID, " +
						"    UPDATED_DATE, " +
						"    PROCESS_FLOW_ID ," +
						"ACCOUNTING_UNIT_ID,"+
						"ACCOUNTING_FOR_OFFICE_ID,"+
						"MONTHS_OF_RECOVERY"+
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    'CR' ," +
						"    ?, " +
						"    ?," +
						"    ?" +
						"  )" );
				ps.setInt(1, auto_no);
				//System.out.println("num"+auto_no);
				ps.setInt(2, txtEmployeeid);
				//System.out.println("num"+txtEmployeeid);
				ps.setString(3, institution);
				//System.out.println("num"+institution);
				ps.setInt(4, institution_id);
				//System.out.println("num"+institution_id);
				ps.setString(5, policy_no);
				//System.out.println("num"+policy_no);
				ps.setInt(6, amt_recovery);
				//System.out.println("num"+amt_recovery);
				//ps1.setString(7, cmbsgroup);
				//System.out.println("num"+cmbsgroup);
				ps.setInt(7, yr_recovery_effect);
				//System.out.println("num"+yr_recovery_effect);
				ps.setString(8, Remarks);
				//System.out.println("num"+Remarks);
				ps.setString(9, updatedby);
				//System.out.println("num"+updatedby);
				
				ps.setInt(10, cmbAcc_UnitCode);
				//System.out.println("num"+cmbAcc_UnitCode);
				
				ps.setInt(11, cmbOffice_code);
				//System.out.println("num"+cmbOffice_code);
				ps.setString(12, monthss);
				ps.executeUpdate();

				xml = xml + "<flag>success</flag>";

				xml = xml + "<Accounts_id>" + auto_no + "</Accounts_id>";
				xml = xml + "<txtEmployeeid>" + txtEmployeeid + "</txtEmployeeid>";
				xml = xml + "<institution>" + institution + "</institution>";
				xml = xml + "<institution_id>" + institution_id + "</institution_id>";
				xml = xml + "<policy_no>" + policy_no + "</policy_no>";
				xml = xml + "<amt_recovery>" + amt_recovery + "</amt_recovery>";
				//xml = xml + "<cmbsgroup>" + cmbsgroup + "</cmbsgroup>";
				xml = xml + "<yr_recovery_effect>" + yr_recovery_effect + "</yr_recovery_effect>";
				xml = xml + "<Remarks>" + Remarks + "</Remarks>";
				xml = xml + "<cmbAcc_UnitCode>" + cmbAcc_UnitCode + "</cmbAcc_UnitCode>";
				xml = xml + "<cmbOffice_code>" + cmbOffice_code + "</cmbOffice_code>";

			} catch (Exception e) {
				System.out.println("Exception:" + e);
				xml = xml + "<flag>failure</flag>";
			}
			xml = xml + "</response>";
			//System.out.println("xml:" +xml);
   	 }
        
         
       System.out.println(xml);
        out.println(xml);
        out.close();
	}

}
