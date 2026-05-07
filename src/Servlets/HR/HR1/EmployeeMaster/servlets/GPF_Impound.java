package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.text.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;


public class GPF_Impound extends HttpServlet {
    private static final String CONTENT_TYPE = "application/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException
    {   
    
        Connection con=null;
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
//                                 ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                 ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                 Class.forName(strDriver.trim());
                                 con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                }
                catch(Exception e)
                    {
                       System.out.println("Exception in openeing connection :"+e); 
                       //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                       
                    }
        ResultSet rs=null,rs1=null,rs2=null;
        CallableStatement cs=null;
        PreparedStatement ps=null,ps1=null,ps2=null;
        String xml="";
        int acc_head_code=0;
        String type_trans=null;
        ArrayList journal_values=new ArrayList();
    	FileRead_Bean fileObj=new FileRead_Bean();
        response.setContentType(CONTENT_TYPE);
        PrintWriter out = response.getWriter();
        response.setHeader("Cache-Control","no-cache");  
        HttpSession session=request.getSession(false);
        try
        {
                if(session==null)
                {
                        xml="<response><command>sessionout</command><flag>sessionout</flag></response>";
                        out.println(xml);
                        System.out.println(xml);
                        out.close();
                        return;

                    }
                    //System.out.println(session);

        }catch(Exception e)
        {
                //System.out.println("Redirect Error :"+e);
        }
       // System.out.println("java");
        String command;
        command = request.getParameter("command");
        DecimalFormat df=new DecimalFormat("#0.00");
        session =request.getSession(false);
        String updatedby=(String)session.getAttribute("UserId");
        long l=System.currentTimeMillis();
        java.sql.Timestamp ts=new java.sql.Timestamp(l);
        System.out.println("command"+command);
        int dis_sl_no=0;
        int imp2003_cr=0,imp2003_db=0,impreg_cr=0,impreg_db=0,imp2003_ob=0,impreg_ob=0,balance=0;
        String impound_type=null,fin_year=null;
        int unit, ac_month,ac_year;
         if(command.equalsIgnoreCase("Get")) {
        	// System.out.println("GET  ????????????/");
            xml="<response><command>get</command>";
            try
            {
                System.out.println("try");
                int gpf_no;
                gpf_no = Integer.parseInt(request.getParameter("gpf_no"));
                ps=con.prepareStatement("SELECT GPF_NO FROM HRM_MST_EMPLOYEES WHERE GPF_NO=?");
                ps.setInt(1,gpf_no);
                rs=ps.executeQuery();
                System.out.println("hi123");
                fin_year=request.getParameter("fin_year");
                impound_type=request.getParameter("impound_type");
                System.out.println("impound_type"+impound_type+"impound");
                if(!rs.next()) 
                {
                    xml=xml+"<flag>notExist</flag>";
                }
                else {
                    System.out.println("else------------------>");
                    ps=con.prepareStatement("select  * from(\n" + 
                            "					select e.employee_id,e.employee_name,e.gpf_no,e.dob,e.designation_id,e.offid,e.office_name,f.designation from \n" + 
                            "					(select c.employee_id,c.employee_name,c.gpf_no,c.dob,c.designation_id,d.offid,d.office_name from\n" + 
                            "					(select a.employee_id,a.employee_name,a.gpf_no,a.dob,b.designation_id,b.office_id from\n" + 
                            "					(select employee_id,employee_name,gpf_no,to_char(DATE_OF_BIRTH,'dd/mm/yyyy') as dob from hrm_mst_employees where gpf_no=? )a\n" + 
                            "					left outer join\n" + 
                            "					(select employee_id as empid,designation_id ,office_id from hrm_emp_current_posting)b\n" + 
                            "					on a.employee_id=b.empid)c\n" + 
                            "					left outer join\n" + 
                            "					(select office_id as offid,office_name from com_mst_offices)d\n" + 
                            "					on c.office_id=d.offid)e\n" + 
                            "					left outer join\n" + 
                            "					(select designation_id as desig,DESIGNATION from hrm_mst_designations)f\n" + 
                            "					on f.desig=e.designation_id)g\n" + 
                            "					 left outer join \n" + 
                            "					(select  * from HRM_GPF_IMPOUND_balance_view  " + 
                            "                                        )b1\n" + 
                            "					on b1.gpf_no=g.gpf_no ");
                            ps.setInt(1,gpf_no);

                    rs=ps.executeQuery();
                    System.out.println("first select");
                    if(rs.next()) {
                    	
                      
                        xml=xml+"<emp_name>"+rs.getString("EMPLOYEE_NAME")+" </emp_name>";
                        xml=xml+"<date_of_birth>"+rs.getString("dob")+" </date_of_birth>";
                        xml=xml+"<gpf_no>"+rs.getInt("GPF_NO")+"</gpf_no>";
                        xml=xml+"<designation>"+rs.getString("DESIGNATION")+" </designation>";
                        xml=xml+"<emp_id>"+rs.getInt("EMPLOYEE_ID")+" </emp_id>";
                       // System.out.println("impound_type"+impound_type);
                        if (impound_type.equals("ImpReg"))
                        {
                        	impreg_ob=rs.getInt("impReg_ob");
                        	impreg_cr=rs.getInt("impReg_cr");
                        	impreg_db=rs.getInt("impReg_db");
                        	balance=(impreg_ob+impreg_cr)-impreg_db;
                        	//System.out.println("reg----->");
                        }
                        else
                        {
                        	imp2003_ob=rs.getInt("imp2003_ob");
                        	imp2003_cr=rs.getInt("imp2003_cr");
                        	imp2003_db=rs.getInt("imp2003_db");
                        	balance=(imp2003_ob+imp2003_cr)-imp2003_db;
                        	//System.out.println("2003----->"); HRM_GPF_Impound_disbnew
                        }
                        xml=xml+"<balance>"+balance+"</balance>";
                    }
                   
                    System.out.println("second");
                    ps=con.prepareStatement("select employee_id,ac_month,rel_month,impound_type,type_trans,impound_amount,to_char(date_of_trans,'dd/mm/yyyy') as date_of_trans,ac_year,rel_year,remarks,DISBURSEMENT_SL_NO,fin_year,impound_details from HRM_GPF_Impound_disbnew where gpf_no=? ");
                    ps.setInt(1,gpf_no);
                    rs=ps.executeQuery();  
                    xml=xml+"<flag>success</flag>";
                    
                    while(rs.next()){
                        xml=xml+"<emp_id>"+rs.getInt("employee_id")+"</emp_id>";                
                        xml=xml+"<ac_month>"+rs.getInt("ac_month")+"</ac_month>";
                        xml=xml+"<rel_month>"+rs.getInt("rel_month")+"</rel_month>";
                        xml=xml+"<impound_type>"+rs.getString("impound_type")+"</impound_type>";
                        xml=xml+"<type_trans>"+rs.getString("type_trans")+"</type_trans>";
                        xml=xml+"<amount>"+df.format(rs.getDouble("impound_amount"))+"</amount>";
                        xml=xml+"<date_trans>"+rs.getString("date_of_trans")+"</date_trans>";
                        xml=xml+"<ac_year>"+rs.getInt("ac_year")+"</ac_year>";
                        xml=xml+"<rel_year>"+rs.getInt("rel_year")+"</rel_year>";
                        xml=xml+"<remarks>"+rs.getString("remarks")+"</remarks>";
                        xml=xml+"<fin_year>"+rs.getString("fin_year")+"</fin_year>";
                        xml=xml+"<dis_sl_no>"+rs.getInt("DISBURSEMENT_SL_NO")+"</dis_sl_no>";
                        xml=xml+"<install_type>"+rs.getString("impound_details")+"</install_type>";
                       
                    }
                   
                
                }
                //System.out.println("GET44444444  ????????????/");
                impound_type=request.getParameter("impound_type");
                type_trans=request.getParameter("type_trans");
                System.out.println("impound_type "+impound_type);
                System.out.println("type_trans "+type_trans);
                ps=con.prepareStatement("select gpf_no,sum(IMPOUND_AMOUNT) as imp_amt,TYPE_TRANS from HRM_GPF_Impound_disbnew where gpf_no=? and impound_type=? and TYPE_TRANS=? and PROCESS_FLOW_ID in('CR','ED') group by gpf_no, TYPE_TRANS");
                ps.setInt(1,gpf_no);
                ps.setString(2,impound_type);
                ps.setString(3,"CR");
                rs=ps.executeQuery(); 
                while(rs.next()) {
                		 balance+=rs.getInt("imp_amt");
                }
                ps=con.prepareStatement("select gpf_no,sum(IMPOUND_AMOUNT) as imp_amt,TYPE_TRANS from HRM_GPF_Impound_disbnew where gpf_no=? and impound_type=? and TYPE_TRANS=? and  PROCESS_FLOW_ID in('CR','ED') group by gpf_no, TYPE_TRANS");
                ps.setInt(1,gpf_no);
                ps.setString(2,impound_type);
                ps.setString(3,"DB");
                rs=ps.executeQuery(); 
                while(rs.next()) {
                		 balance-=rs.getInt("imp_amt");
                }
                xml=xml+"<balance_1>"+balance+"</balance_1>";
                System.out.println("GET55555555  ?????ggggggggg???????/"+xml);
                  ps=con.prepareStatement("select cr_achead_code,db_achead_code from hrm_gpf_trans_types where gpf_trans_type_id=?");
                  ps.setString(1,impound_type);
                   rs=ps.executeQuery();
                 if(rs.next()) {
                        if(type_trans.equals("CR"))
                                  acc_head_code=rs.getInt("cr_achead_code");
                           else
                                  acc_head_code=rs.getInt("db_achead_code");
                     xml=xml+"<flag>success</flag>";
                 }
                 xml+="<acc_head_value>"+acc_head_code+"</acc_head_value>";
                }
            
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
           // System.out.println(xml);
        }
         else if(command.equalsIgnoreCase("getone")) {
             unit=Integer.parseInt(request.getParameter("unit").trim());
             ac_month=Integer.parseInt(request.getParameter("ac_month").trim());
             ac_year=Integer.parseInt(request.getParameter("ac_year").trim());
             
             fin_year=request.getParameter("fin_year");
             xml="<response><command>getone</command>";
           try{
                 
               System.out.println("came");   
               ps=con.prepareStatement("select gpf_no,employee_id,ac_month,rel_month,impound_type,type_trans,impound_amount,to_char(date_of_trans,'dd/mm/yyyy') as date_of_trans,ac_year,rel_year,remarks,DISBURSEMENT_SL_NO,fin_year,impound_details,process_flow_id from HRM_GPF_Impound_disbnew where ac_year=? and ac_month=? and accounting_unit_id=?");
               ps.setInt(1,ac_year);
               ps.setInt(2,ac_month);
               ps.setInt(3, unit);
               rs=ps.executeQuery();  
               xml=xml+"<flag>success</flag>";
               int total=0,trial_amt=0;
               while(rs.next()){
                   xml=xml+"<emp_id>"+rs.getInt("employee_id")+"</emp_id>";                
                   xml=xml+"<ac_month>"+rs.getInt("ac_month")+"</ac_month>";
                   xml=xml+"<rel_month>"+rs.getInt("rel_month")+"</rel_month>";
                   xml=xml+"<impound_type>"+rs.getString("impound_type")+"</impound_type>";
                   xml=xml+"<type_trans>"+rs.getString("type_trans")+"</type_trans>";
                   xml=xml+"<amount>"+df.format(rs.getDouble("impound_amount"))+"</amount>";
                   xml=xml+"<date_trans>"+rs.getString("date_of_trans")+"</date_trans>";
                   xml=xml+"<ac_year>"+rs.getInt("ac_year")+"</ac_year>";
                   xml=xml+"<rel_year>"+rs.getInt("rel_year")+"</rel_year>";
                   xml=xml+"<remarks>"+rs.getString("remarks")+"</remarks>";
                   xml=xml+"<fin_year>"+rs.getString("fin_year")+"</fin_year>";
                   xml=xml+"<dis_sl_no>"+rs.getInt("DISBURSEMENT_SL_NO")+"</dis_sl_no>";
                   xml=xml+"<install_type>"+rs.getString("impound_details")+"</install_type>";
                   xml=xml+"<processflowid>"+rs.getString("process_flow_id")+"</processflowid>";
                   xml=xml+"<gpf_no>"+rs.getInt("gpf_no")+"</gpf_no>";
                   ps=con.prepareStatement("select employee_name from hrm_mst_employees where gpf_no=?");
                   ps.setInt(1,rs.getInt("gpf_no"));      
                   rs2=ps.executeQuery(); 
                   if(rs2.next()){
                   xml=xml+"<name>"+rs2.getString(1)+"</name>"; 
                   }else{
                   	 xml=xml+"<name>notmentioned</name>"; 
                   }
               }
               ps.close();
               rs.close();
               ps=con.prepareStatement("select sum(impound_amount)as total,TYPE_TRANS from HRM_GPF_IMPOUND_DISBNEW where ac_year=? and ac_month=? and accounting_unit_id=? and impound_type=? group by TYPE_TRANS order by TYPE_TRANS	");
               ps.setInt(1,ac_year);
               ps.setInt(2,ac_month);
               ps.setInt(3, unit);
               ps.setString(4, "ImpReg");
               rs=ps.executeQuery();
               int cnt=0;
               int CR=0;
               int DB=0;
               while(rs.next()){
            	   cnt=1;
	               total=rs.getInt("total");
	               if(rs.getString(2).equals("CR")){
	            	   xml=xml+"<ctotal>"+total+"</ctotal>";
	            	   CR=1;
	            	 
	               }
	               else{
	            	   DB=1;
	            	   
	            	   xml=xml+"<dtotal>"+total+"</dtotal>";
	            	 
	               }
	               
	                
               }
               if(cnt==0){
            	   xml=xml+"<ctotal>0</ctotal>";
            	   xml=xml+"<dtotal>0</dtotal>";
               }
               else if(CR==0)
            	   xml=xml+"<ctotal>0</ctotal>";
               else if(DB==0)
            	   xml=xml+"<dtotal>0</dtotal>";
               
              
         
               
               ps.setString(4, "Imp2003");
               rs=ps.executeQuery();
               cnt=0;
                CR=0;
               DB=0;
               while(rs.next()){
            	   cnt=1;
	               total=rs.getInt("total");
	               if(rs.getString(2).equals("CR")){
	            	   xml=xml+"<ctotal1>"+total+"</ctotal1>";
	            	   CR=1;
	            	 
	               }
	               else{
	            	   DB=1;
	            	   
	            	   xml=xml+"<dtotal1>"+total+"</dtotal1>";
	            	 
	               }
	              
	                
               }
               if(cnt==0){
            	   xml=xml+"<ctotal1>0</ctotal1>";
            	   xml=xml+"<dtotal1>0</dtotal1>";
               }
               else if(CR==0)
            	   xml=xml+"<ctotal1>0</ctotal1>";
               else if(DB==0)
            	   xml=xml+"<dtotal1>0</dtotal1>";
             
               System.out.println("xml---->"+xml);
               
               
               ps.close();
               rs.close();
               ps=con.prepareStatement("select current_month_credit as cr ,current_month_debit as db,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code in('391002','391302') order by account_head_code");
               ps.setInt(1, unit);
               ps.setInt(2, ac_year);
               ps.setInt(3, ac_month);
               rs=ps.executeQuery();
              int flag=0;
               if(rs.next()){
            	   if(rs.getString("account_head_code").equals("391002")){
	               xml=xml+"<impreg_credit_cr>"+rs.getInt("cr")+"</impreg_credit_cr>";
	               xml=xml+"<impreg_credit_db>"+rs.getInt("db")+"</impreg_credit_db>";
	               if(rs.next())
	            	   flag=0;
	               else
	            	   flag=1;
            	   }
            	   else{
            		   xml=xml+"<impreg_credit_cr>0</impreg_credit_cr>";
    	               xml=xml+"<impreg_credit_db>0</impreg_credit_db>";
            	   }
            	   if(flag==0){
            	   if(rs.getString("account_head_code").equals("391302")){	              
	            	   xml=xml+"<imp2003_credit_cr>"+rs.getInt("cr")+"</imp2003_credit_cr>";
	            	   xml=xml+"<imp2003_credit_db>"+rs.getInt("db")+"</imp2003_credit_db>";
	               }
            	   }
	               else{
	            	   xml=xml+"<imp2003_credit_cr>0</imp2003_credit_cr>";
	            	   xml=xml+"<imp2003_credit_db>0</imp2003_credit_db>";
	               }
            	      
               }
               else
               {
            	   xml=xml+"<impreg_credit_cr>0</impreg_credit_cr>";
            	   xml=xml+"<impreg_credit_db>0</impreg_credit_db>";
            	   xml=xml+"<imp2003_credit_cr>0</imp2003_credit_cr>";
            	   xml=xml+"<imp2003_credit_db>0</imp2003_credit_db>";
               }
               
               ps.close();
               rs.close();
               ps=con.prepareStatement("select current_month_debit as db ,current_month_credit as cr ,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code in('391003','391303') order by account_head_code");
               ps.setInt(1, unit);
               ps.setInt(2, ac_year);
               ps.setInt(3, ac_month);
               rs=ps.executeQuery();
               flag=0;
               if(rs.next()){
            	   if(rs.getString("account_head_code").equals("391003")){
    	               xml=xml+"<impreg_debit_cr>"+rs.getInt("cr")+"</impreg_debit_cr>";
    	               xml=xml+"<impreg_debit_db>"+rs.getInt("db")+"</impreg_debit_db>";
    	               if(rs.next())
    	            	   flag=0;
    	               else
    	            	   flag=1;
                	   }
                	   else{
                		   xml=xml+"<impreg_debit_cr>0</impreg_debit_cr>";
        	               xml=xml+"<impreg_debit_db>0</impreg_debit_db>";
                	   }
            	   	   if(flag==0){
            	   		if(rs.getString("account_head_code").equals("391303")){	              
    	            	   xml=xml+"<imp2003_debit_cr>"+rs.getInt("cr")+"</imp2003_debit_cr>";
    	            	   xml=xml+"<imp2003_debit_db>"+rs.getInt("db")+"</imp2003_debit_db>";
            	   		}
            	   	   }
    	               else{
    	            	   xml=xml+"<imp2003_debit_cr>0</imp2003_debit_cr>";
    	            	   xml=xml+"<imp2003_debit_db>0</imp2003_debit_db>";
    	               }
               }
               else{
            	   xml=xml+"<impreg_debit_cr>0</impreg_debit_cr>";
            	   xml=xml+"<impreg_debit_db>0</impreg_debit_db>";
            	   xml=xml+"<imp2003_debit_cr>0</imp2003_debit_cr>";
            	   xml=xml+"<imp2003_debit_db>0</imp2003_debit_db>";
               }
            	   
               
           }
             catch(SQLException e) {
                 xml=xml+"<flag>failure</flag>";
                 e.printStackTrace();
             }
             finally{
            	 try{
            		 rs.close();
            		 ps.close();
            		 con.close();
            	 }
            	 catch(Exception e){
            		 
            	 }
            	 
             }
             xml=xml+"</response>";
         }
         else if(command.equalsIgnoreCase("AdjustmentJournal")) {
        	 ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
	         ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
	         unit=Integer.parseInt(request.getParameter("unit").trim());  
        	 String command1 = request.getParameter("command1");
	           try{
	        	   System.out.println("AdjustmentJournal");
	        	   int ac_head_code=0;
	        	 
	        	   xml=xml+"<response>";
	        	   if(command1.equals("journal1")){
	        		   journal_values=fileObj.getJournal(unit, ac_month, ac_year, "i",ac_head_code);
	        		   xml=xml+"<command>AdjustmentJournal</command><command1>journal1</command1><flag>success</flag>";
	                 
	        	   }
	        	   else{
	        		   journal_values=fileObj.getIncludeJournal(unit, ac_month, ac_year, "i");
		               xml=xml+"<command>AdjustmentJournal1</command><command1>journal2</command1><flag>success</flag>";
	        	   }
                     
                      String ac_code="";
                      String type="";
                      System.out.println("(journal_values.size()"+journal_values.size());
                      for(int i=0;i<(journal_values.size());i+=8){
                    	  ac_code= ((String) journal_values.get(i+5)).substring(0, 6);
                    	  type=(String) journal_values.get(i+6);
                    	  System.out.println("Code:"+ac_code.substring(0, 6)+"type:"+type);
                    	  
                    	  xml=xml+"<journal_val>"+journal_values.get(i)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+1)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+2)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+3)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+4)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+5)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+6)+"</journal_val>";
                    	  xml=xml+"<journal_val>"+journal_values.get(i+7)+"</journal_val>";
                    	  
                    	  //***********For CR Amount***********************
                    	  if(type.equals("CR") && ac_code.equals("391002"))
                    		  xml=xml+"<imp_regCR_cr_amt>"+journal_values.get(i+7)+"</imp_regCR_cr_amt>";
                    	  else
                    		  xml=xml+"<imp_regCR_cr_amt>0</imp_regCR_cr_amt>";
                    	  
                    	  if(type.equals("CR") && ac_code.equals("391003"))
                    		  xml=xml+"<imp_regDB_cr_amt>"+journal_values.get(i+7)+"</imp_regDB_cr_amt>";
                    	  else
                    		  xml=xml+"<imp_regDB_cr_amt>0</imp_regDB_cr_amt>";
                    	  
                    	  if(type.equals("CR") && ac_code.equals("391302"))
                    		  xml=xml+"<imp_2003CR_cr_amt>"+journal_values.get(i+7)+"</imp_2003CR_cr_amt>";
                    	  else
                    		  xml=xml+"<imp_2003CR_cr_amt>0</imp_2003CR_cr_amt>";
                    	  
                    	  if(type.equals("CR") && ac_code.equals("391303"))
                    		  xml=xml+"<imp_2003DB_cr_amt>"+journal_values.get(i+7)+"</imp_2003DB_cr_amt>";
                    	  else
                    		  xml=xml+"<imp_2003DB_cr_amt>0</imp_2003DB_cr_amt>";
                    	  
                    	  //***********For DR Amount***********************
                    	  if(type.equals("DR") && ac_code.equals("391002"))
                    		  xml=xml+"<imp_regCR_dr_amt>"+journal_values.get(i+7)+"</imp_regCR_dr_amt>";
                    	  else
                    		  xml=xml+"<imp_regCR_dr_amt>0</imp_regCR_dr_amt>";
                    	  
                    	  if(type.equals("DR") && ac_code.equals("391003"))
                    		  xml=xml+"<imp_regDB_dr_amt>"+journal_values.get(i+7)+"</imp_regDB_dr_amt>";
                    	  else
                    		  xml=xml+"<imp_regDB_dr_amt>0</imp_regDB_dr_amt>";
                    	  
                    	  
                    	  if(type.equals("DR") && ac_code.equals("391302"))
                    		  xml=xml+"<imp_2003CR_dr_amt>"+journal_values.get(i+7)+"</imp_2003CR_dr_amt>";
                    	  else
                    		  xml=xml+"<imp_2003CR_dr_amt>0</imp_2003CR_dr_amt>";
                    	  
                    	  if(type.equals("DR") && ac_code.equals("391303"))
                    		  xml=xml+"<imp_2003DB_dr_amt>"+journal_values.get(i+7)+"</imp_2003DB_dr_amt>";
                    	  else
                    		  xml=xml+"<imp_2003DB_dr_amt>0</imp_2003DB_dr_amt>";
                    	  
                      }
	        	   
	        	 }
	           catch(Exception e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	           }
	            xml=xml+"</response>";
	           
	    }
        	
         
         
         
        else if(command.equalsIgnoreCase("Add")) {
            System.out.print("GPF.NO"+request.getParameter("gpf_no").trim());
            int office_id=Integer.parseInt(request.getParameter("office_id"));
            String division_id;
            division_id =request.getParameter("division_id");
            int gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
            int emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
            ac_year=Integer.parseInt(request.getParameter("ac_year"));  
            int rel_month=Integer.parseInt(request.getParameter("rel_month")); 
            int rel_year=Integer.parseInt(request.getParameter("rel_year"));
            impound_type = request.getParameter("impound_type");
           
           
            //System.out.print("GPF.NO"+gpf_no);
             fin_year=request.getParameter("fin_year");
             type_trans=request.getParameter("type_trans");  
            double amount=Double.parseDouble(request.getParameter("amount"));
            //Double d=new Double(df.format(amount));
          
            String date_trans=request.getParameter("date_trans");
            String remarks;
            remarks = request.getParameter("remarks");
            String installType=request.getParameter("install_type");
            xml="<response><command>Add</command>";
            try{
                ps=con.prepareStatement("select employee_id,impound_type,type_trans,\n" + 
                "               DISBURSEMENT_SL_NO as dis_sl_no from HRM_GPF_Impound_disbnew  where GPF_NO=? order by updated_date desc\n" + 
                "               ");
                ps.setInt(1,gpf_no);
                rs=ps.executeQuery(); 
                if(rs.next()) {
                    dis_sl_no=rs.getInt("dis_sl_no");
                    dis_sl_no++;
                }
                rs.close();
                ps.close();
                ps=con.prepareStatement("insert into HRM_GPF_Impound_disbnew(gpf_no,ac_month,ac_year,employee_id,office_id,accounting_unit_id,rel_month,rel_year,type_trans,impound_amount,date_of_trans,remarks,impound_type,updated_by,updated_date,FIN_YEAR,impound_details,PROCESS_FLOW_ID	) values(?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?)");
                ps.setInt(1,gpf_no);
                ps.setInt(2,ac_month);
                ps.setInt(3,ac_year);
                ps.setInt(4,emp_id);
                ps.setInt(5,office_id);
                ps.setString(6,division_id);                
                ps.setInt(7,rel_month);
                ps.setInt(8,rel_year);
                ps.setString(9,type_trans);
                ps.setDouble(10,amount);                
                ps.setString(11,date_trans);
                ps.setString(12,remarks);
                ps.setString(13,impound_type);
                ps.setString(14,updatedby);
                ps.setTimestamp(15,ts);
                ps.setString(16,fin_year);
                ps.setString(17,installType);
                ps.setString(18,"CR");
                ps.executeUpdate();
                System.out.println("amount="+df.format(amount));
                xml=xml+"<flag>success</flag>";
                xml=xml+"<emp_id>"+emp_id+"</emp_id>";  
                xml=xml+"<ac_month>"+ac_month+"</ac_month>";
                xml=xml+"<ac_year>"+ac_year+"</ac_year>";
                xml=xml+"<rel_month>"+rel_month+"</rel_month>";
                xml=xml+"<rel_year>"+rel_year+"</rel_year>";
                xml=xml+"<type_trans>"+type_trans+"</type_trans>";
                xml=xml+"<impound_type>"+impound_type+"</impound_type>";
                xml=xml+"<amount>"+df.format(amount)+"</amount>";
                xml=xml+"<date_trans>"+date_trans+"</date_trans>";
                xml=xml+"<remarks>"+remarks+"</remarks>";
            
                xml=xml+"<fin_year>"+fin_year+"</fin_year>";
                xml=xml+"<dis_sl_no>"+dis_sl_no+"</dis_sl_no>";
                xml=xml+"<install_type>"+installType+"</install_type>";
                            
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("Update")) {
            int office_id=Integer.parseInt(request.getParameter("office_id"));
            String division_id;
            division_id =request.getParameter("division_id");
            int emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
            int gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
            ac_year=Integer.parseInt(request.getParameter("ac_year"));  
            int rel_month=Integer.parseInt(request.getParameter("rel_month")); 
            int rel_year=Integer.parseInt(request.getParameter("rel_year"));
            fin_year=request.getParameter("fin_year");
            dis_sl_no=Integer.parseInt(request.getParameter("dis_sl_no"));
            impound_type = request.getParameter("impound_type");
             type_trans=request.getParameter("type_trans");  
            double amount=Double.parseDouble(request.getParameter("amount"));
            //Double d=new Double(df.format(amount));
            String date_trans=request.getParameter("date_trans");
            String remarks;
            remarks = request.getParameter("remarks");
            String installType=request.getParameter("install_type");
            System.out.println("update");
            xml="<response><command>Update</command>";
            try{
                ps=con.prepareStatement("update HRM_GPF_Impound_disbnew set rel_month=?,rel_year=?,type_trans=?,impound_amount=?,date_of_trans=to_date(?,'dd/mm/yyyy'),remarks=?,updated_by=?,updated_date=?,ac_month=? , ac_year=?,impound_details=?,PROCESS_FLOW_ID=? where gpf_no=? and fin_year=? and impound_type=? and DISBURSEMENT_SL_NO=?");
               
                ps.setInt(1,rel_month);
                ps.setInt(2,rel_year);   
                ps.setString(3,type_trans);
                ps.setDouble(4,amount);
                ps.setString(5,date_trans);
                ps.setString(6,remarks);
                ps.setString(7,updatedby);
                ps.setTimestamp(8,ts);
                ps.setInt(9,ac_month);
                ps.setInt(10,ac_year);
                ps.setString(11,installType);
                ps.setInt(13,gpf_no);
                ps.setString(14,fin_year);
                ps.setString(15,impound_type);
                ps.setInt(16,dis_sl_no);
                ps.setString(12, "MD");
                ps.executeUpdate();
                System.out.println(gpf_no);
                xml=xml+"<flag>success</flag>";
                xml=xml+"<emp_id>"+emp_id+"</emp_id>";  
                xml=xml+"<ac_month>"+ac_month+"</ac_month>";
                xml=xml+"<ac_year>"+ac_year+"</ac_year>";
                xml=xml+"<rel_month>"+rel_month+"</rel_month>";
                xml=xml+"<rel_year>"+rel_year+"</rel_year>";
                xml=xml+"<type_trans>"+type_trans+"</type_trans>";
                xml=xml+"<impound_type>"+impound_type+"</impound_type>";
                xml=xml+"<amount>"+df.format(amount)+"</amount>";
                xml=xml+"<date_trans>"+date_trans+"</date_trans>";
                xml=xml+"<remarks>"+remarks+"</remarks>";
                xml=xml+"<fin_year>"+fin_year+"</fin_year>";
                xml=xml+"<dis_sl_no>"+dis_sl_no+"</dis_sl_no>";
                xml=xml+"<install_type>"+installType+"</install_type>";
               
                
            }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
                
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("Delete")) {
            System.out.println("delete");
            int emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
            int gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
            ac_year=Integer.parseInt(request.getParameter("ac_year"));  
            fin_year=request.getParameter("fin_year");
            dis_sl_no=Integer.parseInt(request.getParameter("dis_sl_no"));
            impound_type = request.getParameter("impound_type");
            System.out.println(emp_id+"  "+ac_month+" "+ac_year+" "+impound_type);
            
            xml="<response><command>Delete</command>";
          try{
                ps=con.prepareStatement("delete from HRM_GPF_Impound_disbnew where gpf_no=? and ac_month=? and ac_year=? and impound_type=? and fin_year=? and DISBURSEMENT_SL_NO=?");
                ps.setInt(1,gpf_no);
                ps.setInt(2,ac_month);
                ps.setInt(3,ac_year);
                ps.setString(4,impound_type);
                ps.setString(5,fin_year);
                ps.setInt(6,dis_sl_no);
                ps.executeUpdate();
             
              xml=xml+"<flag>success</flag>";
              
            
              
          }
            catch(SQLException e) {
                xml=xml+"<flag>failure</flag>";
                e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("unit")) {
            String unit_name;
            System.out.println("unit");
              int office_id=0;
            unit_name = request.getParameter("unit_name");
        xml="<response><command>unit</command>";
            try{
                
                ps=con.prepareStatement("select accounting_unit_id from fas_mst_acct_units where accounting_unit_name=?" );
                ps.setString(1,unit_name);
                rs=ps.executeQuery();
                xml=xml+"<flag>success</flag>";
                if(rs.next()) 
                     {
                          xml=xml+"<unit_id>"+ rs.getInt(1) +"</unit_id>";
                     
                      }
               
                
                
            }
            catch(SQLException e)
            {
                xml=xml+"<flag>failure</flag>";
           e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("partial")) {
            int gpf_no;
            System.out.println("partial block");
            
              gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
        xml="<response><command>partial</command>";
            try{
                
                ps=con.prepareStatement("select e.EMPLOYEE_ID,e.EMPLOYEE_NAME||' '||e.EMPLOYEE_INITIAL as name from HRM_MST_EMPLOYEES e,HRM_EMP_CURRENT_POSTING c where e.GPF_NO=? and c.EMPLOYEE_STATUS_ID in('VRS','SAN','HTD') and e.EMPLOYEE_ID=c.EMPLOYEE_ID" );
                ps.setInt(1,gpf_no);
                rs=ps.executeQuery();
                
                if(rs.next()) 
                     {
                	xml=xml+"<flag>success</flag>";
                          xml=xml+"<EMPLOYEE_ID>"+ rs.getInt(1) +"</EMPLOYEE_ID>";
                          xml=xml+"<name>"+ rs.getString(2) +"</name>";
                     
                      }
                else
                {
                	xml=xml+"<flag>noData</flag>";
                }
                
                
            }
            catch(SQLException e)
            {
                xml=xml+"<flag>failure</flag>";
           e.printStackTrace();
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("acc_head_code")) {
            try{
                impound_type=request.getParameter("impound_type");
                type_trans=request.getParameter("type_trans");
                xml="<response><command>acc_head_code</command>";
                  ps=con.prepareStatement("select cr_achead_code,db_achead_code from hrm_gpf_trans_types where gpf_trans_type_id=?");
                  ps.setString(1,impound_type);
                  System.out.println(impound_type);
                  System.out.println(ps);
                  rs=ps.executeQuery();
                 if(rs.next()) {
                        if(type_trans.equals("CR"))
                                  acc_head_code=rs.getInt("cr_achead_code");
                           else
                                  acc_head_code=rs.getInt("db_achead_code");
                     xml=xml+"<flag>success</flag>";
                 }
                 xml+="<acc_head_value>"+acc_head_code+"</acc_head_value>";
                 
                  
            }
            catch(Exception e) {
                xml=xml+"<flag>failure</flag>";
                System.out.println("Exception "+ e);
               
            }
            xml=xml+"</response>";
        }
        else if(command.equalsIgnoreCase("validate")) {
        	
        	 ac_month=Integer.parseInt(request.getParameter("acmonth"));  
             ac_year=Integer.parseInt(request.getParameter("acyear"));  
             String unit_id=request.getParameter("unit");
             int accId=Integer.parseInt(request.getParameter("unit"));
             fin_year=request.getParameter("fin_year");
             int offId=Integer.parseInt(request.getParameter("officeid"));
             //To insert into table HRM_GPF_DATA_VERIFY_WITH_TB while click the validate
             Integer tot_impreg_DB,tot_impreg_CR,tot_imp2003_DB,tot_imp2003_CR;
             Integer TB_impreg_DB,TB_impreg_CR,TB_imp2003_DB,TB_imp2003_CR;
             Integer excl_impreg_DB,excl_impreg_CR,excl_imp2003_DB,excl_imp2003_CR;
             Integer incl_impreg_DB,incl_impreg_CR,incl_imp2003_DB,incl_imp2003_CR;
             
             tot_impreg_DB=Integer.parseInt(request.getParameter("total_impreg_DB"));
             tot_impreg_CR=Integer.parseInt(request.getParameter("total_impreg_CR"));
             tot_imp2003_DB=Integer.parseInt(request.getParameter("total_imp2003_DB"));
             tot_imp2003_CR=Integer.parseInt(request.getParameter("total_imp2003_CR"));

             TB_impreg_DB=Integer.parseInt(request.getParameter("TB_impreg_DB"));
             TB_impreg_CR=Integer.parseInt(request.getParameter("TB_impreg_CR"));
             TB_imp2003_DB=Integer.parseInt(request.getParameter("TB_imp2003_DB"));
             TB_imp2003_CR=Integer.parseInt(request.getParameter("TB_imp2003_CR"));
            
             excl_impreg_DB=Integer.parseInt(request.getParameter("excl_impreg_DB"));
             excl_impreg_CR=Integer.parseInt(request.getParameter("excl_impreg_CR"));
             excl_imp2003_DB=Integer.parseInt(request.getParameter("excl_imp2003_DB"));
             excl_imp2003_CR=Integer.parseInt(request.getParameter("excl_imp2003_CR"));
            
             incl_impreg_DB=Integer.parseInt(request.getParameter("incl_impreg_DB"));
             incl_impreg_CR=Integer.parseInt(request.getParameter("incl_impreg_CR"));
             incl_imp2003_DB=Integer.parseInt(request.getParameter("incl_imp2003_DB"));
             incl_imp2003_CR=Integer.parseInt(request.getParameter("incl_imp2003_CR"));
            
             xml="<response><command>validate</command>";
             try
             {
		        String sql1="select PROCESS_FLOW_ID from HRM_GPF_IMPOUND_DISBNEW where ac_year=? and ac_month=? and accounting_unit_id=?";
		        String sql="update HRM_GPF_IMPOUND_DISBNEW set PROCESS_FLOW_ID=? ,updated_by=? where ac_year=? and ac_month=? and accounting_unit_id=?";
		        String headCode_sql="select cr_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('ImpReg','Imp2003')"+
									" union"+
									" select db_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('ImpReg','Imp2003')";
        		String jrnl_fr_sql="update  HRM_GPF_JRNL_ADJ_TRN1 set validated='Y' where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
        		/*String verify_sql="insert into HRM_GPF_DATA_VERIFY_WITH_TB values(?,?,?,?,?,?,?,?,?,?,?,?)";
        		String validate_check="select * from HRM_GPF_DATA_VERIFY_WITH_TB where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=?";*/
		        ps=con.prepareStatement(sql1);
		        ps.setInt(1, ac_year);
		        ps.setInt(2, ac_month);
		        ps.setString(3, unit_id);
		        rs=ps.executeQuery();
		        int result=0,flag=0;
		        while(rs.next()){
		        	if(!rs.getString("PROCESS_FLOW_ID").equals("FR")){
				        ps=con.prepareStatement(sql);
				        ps.setString(1, "FR");
				        ps.setString(2, updatedby);
				        ps.setInt(3, ac_year);
				        ps.setInt(4, ac_month);
				        ps.setString(5, unit_id);
				        result=ps.executeUpdate();
				        
		        	} 
		        	else{
		        		flag=1;
		        	}
		        }
		        if(flag==1){
		        	xml=xml+"<validate>already</validate><flag>success</flag>";
		        }
		        else{
		        	xml=xml+"<validate>true</validate><flag>success</flag>";
		        }
		        rs.close();
		        ps.close();
		       /* ps=con.prepareStatement(validate_check);
		        ps.setString(1, unit_id);
		        ps.setInt(2, ac_year);
		        ps.setInt(3, ac_month);
		        rs=ps.executeQuery();
		        if(rs.next()){
		        	xml=xml+"<validate>already</validate><flag>success</flag>";
		        }*/
		       /* else{      
		        		ps=con.prepareStatement(headCode_sql);
						rs=ps.executeQuery();						
						ps1=con.prepareStatement(jrnl_fr_sql);						
						ps2=con.prepareStatement(verify_sql);
						ps2.setInt(1, accId);
						ps2.setInt(2, offId);
						ps2.setInt(3, ac_year);
						ps2.setInt(4, ac_month);
						ps2.setString(10, "NoRemarks");
						ps2.setString(11, updatedby);
						ps2.setTimestamp(12, ts);
						int count=0;
						while(rs.next()){
							ps1.setInt(1, accId);
							ps1.setInt(2, ac_year);
							ps1.setInt(3, ac_month);
							ps1.setInt(4, rs.getInt("head_code"));
							ps1.executeUpdate();
							//To insert into HRM_GPF_DATA_VERIFY_WITH_TB while clicking validate button
							if(count==0){
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_impreg_CR);
								ps2.setInt(7, TB_impreg_CR);
								ps2.setInt(8, excl_impreg_CR);
								ps2.setInt(9, incl_impreg_CR);
							}
							if(count==1){
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_impreg_DB);
								ps2.setInt(7, TB_impreg_DB);
								ps2.setInt(8, excl_impreg_DB);
								ps2.setInt(9, incl_impreg_DB);
							}
							if(count==2){
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_imp2003_CR);
								ps2.setInt(7, TB_imp2003_CR);
								ps2.setInt(8, excl_imp2003_CR);
								ps2.setInt(9, incl_imp2003_CR);
							}
							if(count==3){
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_imp2003_DB);
								ps2.setInt(7, TB_imp2003_DB);
								ps2.setInt(8, excl_imp2003_DB);
								ps2.setInt(9, incl_imp2003_DB);
							}
							count++;
							result=ps2.executeUpdate();
							
							if(result>0)
					        	 xml=xml+"<validate>true</validate><flag>success</flag>";
						}				        
		        }   */    
             }
             catch(Exception e){
            	 xml=xml+"<flag>failure</flag>";
                 System.out.println("Exception "+ e); 
             }
             xml=xml+"</response>";
            
    }
         System.out.println(xml);
         out.println(xml);
	     out.close();
   }
  
}
