package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
public class GPF_Withdrawal_New extends HttpServlet {
	 private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	    private static final String DOC_TYPE = null;
       
   
    public GPF_Withdrawal_New() {
        super();
        
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 	Connection con=null;
		 	FileRead_Bean fileObj=new FileRead_Bean();
   	
	        try{
	        	LoadDriver driver=new LoadDriver();
	        	con=driver.getConnection();
	                    
	        }
	        catch(Exception e){
	        	System.out.println("Exception in opening connection :"+e); 
	        }
	        ResultSet rs=null,rs1=null,rs2=null;
	        CallableStatement cs=null;
	        PreparedStatement ps=null,ps1=null,ps2=null;
	        String xml="";
	        DecimalFormat df=new DecimalFormat("#0.00");
	        ArrayList journal_values=new ArrayList();
	        int office_id=0,gpf_no=0,emp_id=0,ac_month=0,ac_year=0,rel_month=0,rel_year=0,ref_no=0,ref_total=0,sub_no=0,unit=0,offId=0;
	        int with_slno=0;
            String type_trans="",division_id="",remarks="",fileType1="",date="",type="";
            double amount=0.0;
            
           String fileType=request.getParameter("fileType");
	        response.setContentType(CONTENT_TYPE);
	        PrintWriter out = response.getWriter();
	        response.setHeader("Cache-Control","no-cache");  
	        HttpSession session=request.getSession(false);
	        try{
	                if(session==null){
	                        xml="<response><command>sessionout</command><flag>sessionout</flag></response>";
	                        out.println(xml);
	                        out.close();
	                        return;
	                }	               
	        }
	        catch(Exception e){}
	        String command;
	        command = request.getParameter("command");
	        session =request.getSession(false);
	        String updatedby=(String)session.getAttribute("UserId");
	        long l=System.currentTimeMillis();
	        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	        if(command.equalsIgnoreCase("Get")) {
		            gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
		            xml="<response><command>get</command>";
		            try{
		                   
		                    ps=con.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE GPF_NO=?");
		                    ps.setInt(1,gpf_no);
		                    rs=ps.executeQuery();		                    
		                    if(!rs.next()) {
		                        xml=xml+"<flag>failure</flag>";
		                    }
		                    else {
		                        ps=con.prepareStatement(  "					select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
		                                "					(select c.employee_id,c.employee_name,c.employee_initial,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" + 
		                                "					(select a.employee_id,a.employee_name,a.employee_initial,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" + 
		                                "					(select employee_id,employee_name,employee_initial,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where gpf_no=? )a\n" + 
		                                "					left outer join\n" + 
		                                "					(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" + 
		                                "					on a.employee_id=b.empid)c\n" + 
		                                "					left outer join\n" + 
		                                "					(select office_id as offid,office_name from com_mst_offices)d\n" + 
		                                "					on c.office_id=d.offid)e\n" + 
		                                "					left outer join\n" + 
		                                "					(select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" + 
		                                "					on f.desig=e.designation_id\n");
		                        ps.setInt(1,gpf_no);
		                        rs=ps.executeQuery();
		                        if(rs.next()) {
		                          
		                            xml=xml+"<emp_name>"+rs.getString("employee_name")+" </emp_name>";
		                            xml=xml+"<date_of_birth>"+rs.getString("dob")+" </date_of_birth>";
		                            xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+" </gpf_no>";
		                            xml=xml+"<designation>"+rs.getString("designation")+" </designation>";
		                            xml=xml+"<emp_id>"+rs.getInt("employee_id")+" </emp_id>";
		                            xml=xml+"<flag>success</flag>";
		                        }
              
		                    }
	               }
	           
	            catch(SQLException e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	           // System.out.println(xml);
	        }
	         
	         else if(command.equalsIgnoreCase("Getone")) {
		           try{
		        	   
		        	   
		        	   //int officeId=Integer.parseInt(request.getParameter("officeid"));
		        	    ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			            ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			            unit=Integer.parseInt(request.getParameter("unit").trim()); 
			            String name="";
		                        ps=con.prepareStatement("select employee_id,ac_month,rel_month,withdrwal_amount,ac_year,rel_year,remarks,decode(withd_inst_no,null,0,withd_inst_no),decode(withd_tot_inst,null,0,withd_tot_inst),gpf_no,to_char(date_of_payment,'dd/mm/yyyy'),withdraw_type,process_flow_id,WITHDRAWAL_SL_NO from HRM_GPF_withdrawalnew_temp where ac_month=? and ac_year=? and acc_unit_id=? and gpf_file_type='M'");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        xml="<response><command>getone</command>";
		                        xml=xml+"<flag>success</flag>";
		                        
		                        while(rs.next()){
		                            xml=xml+"<emp_id>"+rs.getInt(1)+"</emp_id>";                
		                            xml=xml+"<ac_month>"+rs.getInt(2)+"</ac_month>";
		                            xml=xml+"<rel_month>"+rs.getInt(3)+"</rel_month>";
		                            xml=xml+"<amount>"+df.format(rs.getDouble(4))+"</amount>";
		                            xml=xml+"<ac_year>"+rs.getInt(5)+"</ac_year>";
		                            xml=xml+"<rel_year>"+rs.getInt(6)+"</rel_year>";
		                            xml=xml+"<remarks>"+rs.getString(7)+"</remarks>";
		                            xml=xml+"<ref_no>"+rs.getInt(8)+"</ref_no>";
		                            xml=xml+"<ref_total>"+rs.getInt(9)+"</ref_total>";
		                            xml=xml+"<gpf_no>"+rs.getInt(10)+"</gpf_no>";
		                            xml=xml+"<date>"+rs.getString(11)+"</date>";
		                            xml=xml+"<type>"+rs.getString(12)+"</type>";
		                            xml=xml+"<acc_unit>"+unit+"</acc_unit>";
		                            xml=xml+"<process_id>"+rs.getString(13)+"</process_id>";
		                            xml=xml+"<with_slno>"+rs.getInt(14)+"</with_slno>";
		                            xml=xml+"<filetype>M</filetype>";
		                            
		                            ps=con.prepareStatement("select employee_name||' '||EMPLOYEE_INITIAL from hrm_mst_employees where employee_id=?");
		                            ps.setInt(1, rs.getInt(10));
		                            rs2=ps.executeQuery();
		                            if(rs2.next()){
		                            name=rs2.getString(1);
		                            xml=xml+"<name>"+name+"</name>"; 
		                            }
		                            else
		                            	xml=xml+"<name>notmentioned</name>"; 
		                            
		                            
		                            /* ps=con.prepareStatement("select employee_name,EMPLOYEE_INITIAL from hrm_mst_employees where gpf_no=?");
			                        ps.setInt(1,rs.getInt(10));      
			                        rs2=ps.executeQuery(); 
			                        String name="";
			                        if(rs2.next()){
			                        	name=rs2.getString(1);
			                        	if(rs2.getString(2)!=null)
			                        		name=name+"."+rs2.getString(2);
				                        xml=xml+"<name>"+name+"</name>"; 
			                        }else{
			                        	 xml=xml+"<name>notmentioned</name>"; 
			                        }*/
		                            
		                            
		                        }
		                        
		                        ps=con.prepareStatement("select decode(sum(withdrwal_amount),null,0,sum(withdrwal_amount)) from HRM_GPF_withdrawalnew_temp where ac_month=? and ac_year=? and acc_unit_id=? and gpf_file_type='M' ");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        rs.next();
		                        xml=xml+"<subamount>"+df.format(rs.getInt(1))+"</subamount>";                
	                           
		                        
		                        
		           }
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		          
		        }
	         else if(command.equalsIgnoreCase("Getpop")) {
		           try{
		        	   
		        	   
		        	   //int officeId=Integer.parseInt(request.getParameter("officeid"));
		        	    ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			            ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			            unit=Integer.parseInt(request.getParameter("unit").trim());  
		        	   
		                        ps=con.prepareStatement("select employee_id,ac_month,rel_month,type_trans,sub_amount,ac_year,rel_year,remarks,ref_amount,ref_inst_no,ref_tot_inst,arr_amount,arr_inst_no,arr_tot_inst,gpf_no,serial_no from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and gpf_file_type='M'");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        xml="<response><command>getpop</command>";
		                        xml=xml+"<flag>success</flag>";
		                        
		                        while(rs.next()){
		                            xml=xml+"<emp_id>"+rs.getInt(1)+"</emp_id>";                
		                            xml=xml+"<ac_month>"+rs.getInt(2)+"</ac_month>";
		                            xml=xml+"<rel_month>"+rs.getInt(3)+"</rel_month>";
		                            xml=xml+"<type_trans>"+rs.getString(4)+"</type_trans>";
		                            xml=xml+"<amount>"+df.format(rs.getDouble(5))+"</amount>";
		                            xml=xml+"<ac_year>"+rs.getInt(6)+"</ac_year>";
		                            xml=xml+"<rel_year>"+rs.getInt(7)+"</rel_year>";
		                            xml=xml+"<remarks>"+rs.getString(8)+"</remarks>";
		                            xml=xml+"<ref_amount>"+df.format(rs.getInt(9))+"</ref_amount>";
		                            xml=xml+"<ref_no>"+rs.getInt(10)+"</ref_no>";
		                            xml=xml+"<ref_total>"+rs.getInt(11)+"</ref_total>";
		                            xml=xml+"<rec_amount>"+df.format(rs.getInt(12))+"</rec_amount>";
		                            xml=xml+"<rec_no>"+rs.getInt(13)+"</rec_no>";
		                            xml=xml+"<rec_total>"+rs.getInt(14)+"</rec_total>";
		                            xml=xml+"<gpf_no>"+rs.getInt(15)+"</gpf_no>";
		                            xml=xml+"<sub_seq>"+rs.getInt(16)+"</sub_seq>";
		                            xml=xml+"<acc_unit>"+unit+"</acc_unit>";
		                            
		                            ps=con.prepareStatement("select employee_name from hrm_mst_employees where gpf_no=?");
			                        ps.setInt(1,rs.getInt(1));      
			                        rs=ps.executeQuery();  
			                        xml=xml+"<name>"+unit+"</name>";  
		                            
		                            
		                        }
		                        
		                        ps=con.prepareStatement("select decode(sum(sub_amount),null,0,sum(sub_amount)), decode(sum(ref_amount),null,0,sum(ref_amount)) ,decode(sum(arr_amount),null,0,sum(arr_amount)) from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and gpf_file_type='M' ");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        rs.next();
		                        xml=xml+"<subamount>"+rs.getInt(1)+"</subamount>";                
	                            xml=xml+"<refamount>"+rs.getInt(2)+"</refamount>";
	                            xml=xml+"<arramount>"+rs.getInt(3)+"</arramount>"; 
		                        
		                        
		                        
		                        
		           }
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		           // System.out.println(xml);
		        }
	         else if(command.equalsIgnoreCase("Getupload")) {
		           try{
		        	    ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			            ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			            unit=Integer.parseInt(request.getParameter("unit").trim());  
			            offId=Integer.parseInt(request.getParameter("offId").trim());
		        	   String userAgent1 = request.getHeader("User-Agent");
	                   String userSeparator1="/";  // default
	                   String itemName1="",itemName2="";
	                   String filename_path="";
	                   ArrayList records=new ArrayList();
	                    if (userAgent1.indexOf("Windows")!=-1)
	                     {
	                    // System.out.println("Comes inside----------");
	                       userSeparator1="\\";
	                     }  
	                     if (userAgent1.indexOf("Linux")!=-1)
	                       userSeparator1="/";
	                     ResourceBundle rs_bundle=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                   
	                   // filename_path=getServletConfig().getServletContext().getRealPath(rs_bundle.getString("Config.WITHDRAW_UPLOAD_PATH_VIEW"))+userSeparator1;
	                    fileType="w";
		        	 
		        	   records=fileObj.getRecords(offId,unit, ac_year, ac_month, fileType, filename_path, updatedby, ts,"View");
		        	   
		        	   xml="<response><command>getupload</command>";
                       xml=xml+"<flag>success</flag>";
                       if(records.size()!=0){
	                       if(records.get(0).equals("Invalid")){
			        		   xml=xml+"<File_Valid>Invalid</File_Valid>";
			        	   }
                       }
                       else
                    	   xml=xml+"<File_Valid>Valid</File_Valid>"; 
                       for(int i=0;i<(records.size()-1);i+=15){
                           xml=xml+"<emp_id>"+records.get(i)+"</emp_id>";                
                           xml=xml+"<ac_month>"+records.get(i+1)+"</ac_month>";
                           xml=xml+"<rel_month>"+records.get(i+2)+"</rel_month>";
                           xml=xml+"<amount>"+records.get(i+3)+"</amount>";
                           xml=xml+"<ac_year>"+records.get(i+4)+"</ac_year>";
                           xml=xml+"<rel_year>"+records.get(i+5)+"</rel_year>";
                           xml=xml+"<remarks>"+records.get(i+6)+"</remarks>";
                           xml=xml+"<ref_no>"+records.get(i+7)+"</ref_no>";
                           xml=xml+"<ref_total>"+records.get(i+8)+"</ref_total>";
                           xml=xml+"<gpf_no>"+records.get(i+9)+"</gpf_no>";
                           if(records.get(i+10)!=null)
                        	   xml=xml+"<date>"+records.get(i+10)+"</date>";
                           else
                        	   xml=xml+"<date>Nodate</date>";
                           xml=xml+"<type>"+records.get(i+11)+"</type>";
                           xml=xml+"<acc_unit>"+unit+"</acc_unit>";
                           xml=xml+"<process_id>"+records.get(i+12)+"</process_id>";
                           xml=xml+"<filetype>D</filetype>";
			                        
			                       
                           if(records.get(i+13).equals("null")){
	                        	xml=xml+"<name>No</name>";			                        
	                        }
	                        else{
	                        	xml=xml+"<name>"+records.get(i+13)+"</name>"; 
	                        }
                           xml=xml+"<with_slno>"+records.get(i+14)+"</with_slno>";
		                  //  System.out.println("Value in XMl"+xml);
		                            
		                  }
		                        
		                        	ps=con.prepareStatement("select decode(sum(withdrwal_amount),null,0,sum(withdrwal_amount)) from HRM_GPF_withdrawalnew_temp where ac_month=? and ac_year=? and acc_unit_id=? and gpf_file_type='D' ");
			                        ps.setInt(1,ac_month);
			                        ps.setInt(2,ac_year);
			                        ps.setInt(3,unit);
			                        rs=ps.executeQuery(); 
			                        rs.next();
			                        xml=xml+"<subamount>"+df.format(rs.getInt(1))+"</subamount>";                
		                        
		            }            
		           
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		         
		        }
	         
	         else if(command.equalsIgnoreCase("trialbalance")) {
		           try{
		        	   //System.out.println("trialbalance ");
		        	   ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			           ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			           unit=Integer.parseInt(request.getParameter("unit").trim());  
		        	   int total=0,cr_code=0;
		        	   
		        	   ps=con.prepareStatement("select DB_ACHEAD_CODE from HRM_GPF_TRANS_TYPES where GPF_TRANS_TYPE_ID='DA'");
			           rs=ps.executeQuery();
			           while(rs.next()){
			        	   cr_code=rs.getInt(1);
			           }
			           ps.close();
			           rs.close();
		                        ps=con.prepareStatement("select decode(current_month_debit,null,0,current_month_debit) as current_month_debit ,decode(current_month_credit,null,0,current_month_credit) as current_month_credit,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code in ('390305',?) order by account_head_code ");
		                        ps.setInt(1,unit);
		                       ps.setInt(2,ac_year);
		                       ps.setInt(3,ac_month);
		                       ps.setInt(4,cr_code);
		                       
		                        rs=ps.executeQuery(); 
		                        xml="<response><command>trialbalance</command>";
		                        xml=xml+"<flag>success</flag>";
		                        int flag=0;
		                      if(rs.next()){
		                    	  if(rs.getString("account_head_code").equals("390305")){
		                            xml=xml+"<trial_with_cr>"+rs.getInt("current_month_credit")+"</trial_with_cr>";
		                            xml=xml+"<trial_with_db>"+rs.getInt("current_month_debit")+"</trial_with_db>";
		                            if(rs.next())
		                            	flag=0;
		                            else
		                            	flag=1;
		                    	  }
		                    	  else{
		                    		  xml=xml+"<trial_with_cr>0</trial_with_cr>";
			                          xml=xml+"<trial_with_db>0</trial_with_db>";
		                    	  }
		                    	  if(flag==0){
		                    	  if(rs.getString("account_head_code").equals("391503")){
		                            xml=xml+"<trial_with1_cr>"+rs.getInt("current_month_credit")+"</trial_with1_cr>";
		                            xml=xml+"<trial_with1_db>"+rs.getInt("current_month_debit")+"</trial_with1_db>";
		                           }
		                          }
		                    	  else{
		                        	   xml=xml+"<trial_with1_cr>0</trial_with1_cr>";
		                        	   xml=xml+"<trial_with1_db>0</trial_with1_db>";
		                           }
		                           
		                        }
		                       else{
		                        	xml=xml+"<trial_with_cr>"+total+"</trial_with_cr>";
		                        	xml=xml+"<trial_with_db>"+total+"</trial_with_db>"; 
		                        	xml=xml+"<trial_with1_cr>"+total+"</trial_with1_cr>";   
		                        	xml=xml+"<trial_with1_db>"+total+"</trial_with1_db>";		                       
		                        }
		                      ps.close();
		                      rs.close();
		                      con.commit();  
		           }         
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		           // System.out.println(xml);
		        }
	        //**************************************
	            
	         else if(command.equalsIgnoreCase("AdjustmentJournal")) {
	        	 ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
		         ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
		         unit=Integer.parseInt(request.getParameter("unit").trim());  
	        	 String command1 = request.getParameter("command1");
		           try{
		        	  // System.out.println("AdjustmentJournal");
		        	   int ac_head_code=0;
		        	 
		        	   xml=xml+"<response>";
		        	   if(command1.equals("journal1")){
		        		   journal_values=fileObj.getJournal(unit, ac_month, ac_year, "w",ac_head_code);
		        		   xml=xml+"<command>AdjustmentJournal</command><command1>journal1</command1><flag>success</flag>";
		                 
		        	   }
		        	   else{
		        		   journal_values=fileObj.getIncludeJournal(unit, ac_month, ac_year, "w");
			               xml=xml+"<command>AdjustmentJournal1</command><command1>journal2</command1><flag>success</flag>";
		        	   }
	                     
	                      String ac_code="";
	                     // String type="";
	                     // System.out.println("(journal_values.size()"+journal_values.size());
	                   
	                      for(int i=0;i<(journal_values.size()-1);i+=8){
	                    	  
	                    	  ac_code= ((String) journal_values.get(i+5)).substring(0, 6);
	                    	  type=(String) journal_values.get(i+6);

	                    	  xml=xml+"<journal_val>"+journal_values.get(i)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+1)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+2)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+3)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+4)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+5)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+6)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+7)+"</journal_val>";
	                    	  
	                    	  //***********For CR Amount***********************
	                    	  if(type.equals("CR") && (ac_code.equals("390305")||(ac_code.equals("391503"))))
	                    		  xml=xml+"<with_cr_amt>"+journal_values.get(i+7)+"</with_cr_amt>";
	                    	  else
	                    		  xml=xml+"<with_cr_amt>0</with_cr_amt>";
	                    	  /*if(type.equals("CR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_cr_amt>"+journal_values.get(i+7)+"</ref_cr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_cr_amt>0</ref_cr_amt>";*/
	                    	  //***********For DR Amount***********************
	                    	  if(type.equals("DR") && (ac_code.equals("390305")||(ac_code.equals("391503"))))
	                    		  xml=xml+"<with_dr_amt>"+journal_values.get(i+7)+"</with_dr_amt>";
	                    	  else
	                    		  xml=xml+"<with_dr_amt>0</with_dr_amt>";
	                    	 /* if(type.equals("DR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_dr_amt>"+journal_values.get(i+7)+"</ref_dr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_dr_amt>0</ref_dr_amt>";*/
	                    	  
	                      }
		                        
	                        
	           }
	           
	            catch(Exception e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	           // System.out.println(xml);
	        }
	            
	       //*************************************
	            
	            
	            
	            
	         
	        else if(command.equalsIgnoreCase("Add")) {
	            
	         try{
	        	office_id=Integer.parseInt(request.getParameter("office_id"));
	            division_id =request.getParameter("division_id");
	            gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
	            emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
	            ac_month=Integer.parseInt(request.getParameter("ac_month").trim());  
	            ac_year=Integer.parseInt(request.getParameter("ac_year").trim());
	            rel_month=Integer.parseInt(request.getParameter("rel_month")); 
	            rel_year=Integer.parseInt(request.getParameter("rel_year"));
	            remarks = request.getParameter("remarks");
	            ref_no=Integer.parseInt(request.getParameter("ref_no")); 
	            ref_total=Integer.parseInt(request.getParameter("ref_total")); 
	            amount=Double.parseDouble(request.getParameter("amount")); 
	            unit=Integer.parseInt(division_id);
	            date=request.getParameter("date");
	            type=request.getParameter("type");
	         }
	         catch(Exception e){
	        		 e.printStackTrace();
	        }
  	            xml="<response><command>Add</command>";
	            try{
	            	boolean flag=true;	            		            	
	            	if(amount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name as accounting_unit_name FROM hrm_gpf_withdrawalnew_temp withd,fas_mst_acct_units acc_unit WHERE withd.gpf_no = ? AND withd.rel_month = ? AND rel_year = ? and  withd.withdrwal_amount>0 and withd.WITHDRAW_TYPE=? and withd.acc_unit_id=acc_unit.accounting_unit_id");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		ps.setString(4,type);
	            	    rs=ps.executeQuery();
	            	//	System.out.println("???????????");
	            	    while(rs.next()){
	            	    	flag=false;
	            			xml=xml+"<Add>with</Add>";
	            			xml=xml+"<with_ac_month>"+rs.getInt("ac_month")+"</with_ac_month>";
	            			xml=xml+"<with_ac_year>"+rs.getInt("ac_year")+"</with_ac_year>";
	            			xml=xml+"<with_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</with_ac_unit>";
	            		}
	            		ps.close();
		            	rs.close();
	            	}
	                if(flag==true){
		            			            	
	                	ps=con.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE GPF_NO=?");
		                ps.setInt(1,gpf_no);
		                rs=ps.executeQuery();
		                if(!rs.next()) 
		                {
		                	xml=xml+"<flag>nogpf</flag>";
		                }
		                else {
		                	rs.close();
		                	ps.close();
		                	ps=con.prepareStatement("insert into HRM_GPF_withdrawalnew_temp(gpf_no,ac_month,ac_year,employee_id,office_id,acc_unit_id,rel_month,rel_year,withdrwal_amount,remarks,withd_inst_no,withd_tot_inst,updated_by,updated_date,gpf_file_type,date_of_payment,withdraw_type,PROCESS_FLOW_ID) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),?,?)");
		                	ps.setInt(1,gpf_no);
			                ps.setInt(2,ac_month);
			                ps.setInt(3,ac_year);
			                ps.setInt(4,emp_id);
			                ps.setInt(5,office_id);
			                ps.setString(6,division_id);
			                ps.setInt(7,rel_month);
			                ps.setInt(8,rel_year);
			                ps.setDouble(9,amount);                
			                ps.setString(10,remarks);
			                ps.setInt(11,ref_no);
			                ps.setInt(12,ref_total);
		                    ps.setString(13,updatedby);
			                ps.setTimestamp(14,ts);
			                ps.setString(15,"M");
			                ps.setString(16,date);
			                ps.setString(17,type);
			                ps.setString(18,"CR");
			                ps.executeUpdate();
			                xml=xml+"<flag>success</flag>";
		                }
		            }
		            else{
		            	xml=xml+"<flag>Available</flag>";
		            }
	              
	            }
	            catch(SQLException e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	        }
	        else if(command.equalsIgnoreCase("Update")) {
	            
	            office_id=Integer.parseInt(request.getParameter("office_id"));
	            if(request.getParameter("division_id") != null)
	            	division_id =request.getParameter("division_id");
	            gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
	            emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
	            ac_month=Integer.parseInt(request.getParameter("ac_month").trim());  
	            ac_year=Integer.parseInt(request.getParameter("ac_year").trim());
	            rel_month=Integer.parseInt(request.getParameter("rel_month")); 
	            rel_year=Integer.parseInt(request.getParameter("rel_year"));
	            remarks = request.getParameter("remarks");
	            if(request.getParameter("ref_no") != null)
	            	ref_no=Integer.parseInt(request.getParameter("ref_no")); 
	            if(request.getParameter("ref_total") != null)
	            	ref_total=Integer.parseInt(request.getParameter("ref_total")); 
	            if(request.getParameter("amount") != null)
	            	amount=Double.parseDouble(request.getParameter("amount"));
	           	String date1=request.getParameter("date");
	           	with_slno=Integer.parseInt(request.getParameter("with_slno")); 
	            if(date1.equals(" ") ||date1==" ")
	            	date1=null;	             
	            String dat=date1;	         
	            fileType1=request.getParameter("filetype");
	            type=request.getParameter("type");
	            String old_type=request.getParameter("old_type");
	            unit=Integer.parseInt(division_id);
	            xml="<response><command>Update</command>";
	            try{
	            	boolean flag=true;	            		            	
	            	if(amount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name as accounting_unit_name FROM hrm_gpf_withdrawalnew_temp withd,fas_mst_acct_units acc_unit WHERE withd.gpf_no = ? AND withd.rel_month = ? AND rel_year = ? and  withd.withdrwal_amount>0 and withd.WITHDRAW_TYPE=? and withd.acc_unit_id=acc_unit.accounting_unit_id");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		ps.setString(4,type);
	            	    rs=ps.executeQuery();
	            	    while(rs.next()){
	            	    	if(type.equals(old_type))
	            				flag=true;
	            			else
	            				flag=false;
	            			xml=xml+"<Update>with</Update>";
	            			xml=xml+"<with_ac_month>"+rs.getInt("ac_month")+"</with_ac_month>";
	            			xml=xml+"<with_ac_year>"+rs.getInt("ac_year")+"</with_ac_year>";
	            			xml=xml+"<with_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</with_ac_unit>";
	            		}
	            		ps.close();
		            	rs.close();
	            	}
		        
		           if(flag==true){
		            	ps=con.prepareStatement("update HRM_GPF_withdrawalnew_temp set rel_month=?,rel_year=?,withdrwal_amount=?,remarks=?,withd_inst_no=?,withd_tot_inst=?,updated_by=?,date_of_payment=to_date(?,'dd-mm-yyyy'),withdraw_type=?,PROCESS_FLOW_ID=? where gpf_no=? and ac_month=? and ac_year=? and gpf_file_type=? and WITHDRAW_TYPE=? and acc_unit_id=? and WITHDRAWAL_SL_NO=?");
		                ps.setInt(1,rel_month);
		                ps.setInt(2,rel_year);   
		                ps.setDouble(3,amount);
		                ps.setString(4,remarks);
		                ps.setInt(5,ref_no);
		                ps.setInt(6,ref_total);
		                ps.setString(7,updatedby);
		               
		                if(dat==null)
		                	ps.setNull(8,Types.DATE);
		                else
		                	ps.setString(8,dat);
		                ps.setString(9,type);
		                ps.setString(10,"MD");
		                ps.setInt(11,gpf_no);
		                ps.setInt(12,ac_month);
		                ps.setInt(13,ac_year);
		                ps.setString(14,fileType1);
		                ps.setString(15,old_type);
		                ps.setInt(16,Integer.parseInt(division_id));
		                ps.setInt(17,with_slno);
	             	   int k= ps.executeUpdate();
			           xml="<response><command>Update</command>";
	                   xml=xml+"<flag>success</flag>";
	                   con.commit();
		           }
		           else{
	            	   xml=xml+"<flag>Available</flag>";
		           }
	            }
	            catch(SQLException e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	        }	            
	            
	        else if(command.equalsIgnoreCase("Delete")) {
	           	            
	        	if(request.getParameter("gpf_no")!=null)       
	            gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
	            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
	            ac_year=Integer.parseInt(request.getParameter("ac_year")); 
	            rel_month=Integer.parseInt(request.getParameter("rel_month"));  
	            rel_year=Integer.parseInt(request.getParameter("rel_year"));  
	            type=request.getParameter("with_type");
	            String fileType2=request.getParameter("filetype");
	            if(request.getParameter("division_id") != null)
	            	division_id =request.getParameter("division_id");
	        	with_slno=Integer.parseInt(request.getParameter("with_slno")); 
	            xml="<response><command>Delete</command>";
	          try{
	                ps=con.prepareStatement("delete from HRM_GPF_withdrawalnew_temp where gpf_no=? and ac_month=? and ac_year=? and gpf_file_type=? and WITHDRAW_TYPE=? and rel_month=? and rel_year=? and acc_unit_id=? and WITHDRAWAL_SL_NO=?");
	                ps.setInt(1,gpf_no);
	                ps.setInt(2,ac_month);
	                ps.setInt(3,ac_year);
  	                ps.setString(4,fileType2);
  	                ps.setString(5,type);
  	                ps.setInt(6,rel_month);
	                ps.setInt(7,rel_year);
	                ps.setInt(8,Integer.parseInt(division_id));
	                ps.setInt(9,with_slno);
  	                ps.executeUpdate();
	                
  	                con.commit();
	              xml=xml+"<flag>success</flag>";	              
	          }
	            catch(SQLException e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	        }	  
	        out.println(xml);
	        System.out.println(xml);
	        out.close();        
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
