package  Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;
import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class Hrm_LTA_details extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
    private static final String DOC_TYPE = null;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }
  
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		Connection con=null;
    	 	//System.out.println("welcome to subsciption details");
    	 	FileRead_Bean fileObj=new FileRead_Bean();
	        try{
	        	LoadDriver driver=new LoadDriver();
	        	con=driver.getConnection();
	        }
	        catch(Exception e){
	        	//System.out.println("Exception in opening connection :"+e); 
	        }
	        ResultSet rs=null,rs1=null,rs2=null;
	        CallableStatement cs=null;
	        PreparedStatement ps=null,ps1=null,ps2=null;
	        String xml="",sql="",lta_type="";
	        DecimalFormat df=new DecimalFormat("#0.00");
	        int gpf_no=0,emp_id=0,process_month=0,process_year=0,ac_month=0,ac_year=0,rel_month=0,rel_year=0,ref_no=0,ref_total=0,sub_no=0;
	        int offId=0,unit=0,office_id=0;
            String type_trans="",division_id="",remarks="",fileType1="";
            int subscribe_slno=0;
            double ref_amount=0.0,subAmount=0.0,arrAmount=0.0;
            double ref_amount1=0.0,subAmount1=0.0,arrAmount1=0.0;
	        ArrayList journal_values=new ArrayList();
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
	        }catch(Exception e){
	                //System.out.println("Redirect Error :"+e);
	        }
	      //  System.out.println("java");
	        String command;
	        command = request.getParameter("command");	        
	        session =request.getSession(false);
	        String updatedby=(String)session.getAttribute("UserId");
	        long l=System.currentTimeMillis();
	        java.sql.Timestamp ts=new java.sql.Timestamp(l);
	       // System.out.println("got");
	        if(command.equalsIgnoreCase("Get")) {
	        	gpf_no = Integer.parseInt(request.getParameter("gpf_no").trim());
		        xml="<response><command>get</command>";
		        try{
		        	ps=con.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE GPF_NO=?");
		        	ps.setInt(1,gpf_no);
		        	rs=ps.executeQuery();
		            	if(!rs.next()){
		            		xml=xml+"<flag>failure</flag>";
		                }
		                else {
		              //      System.out.println("new query--------------->");
		                    ps=con.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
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
	         
	        else if(command.equalsIgnoreCase("getdetails")) {
		           try{
		        	   xml="<response><command>getdetails</command>";
		        	 //  System.out.println();
		        	   //int officeId=Integer.parseInt(request.getParameter("officeid"));
		        	   process_month=Integer.parseInt(request.getParameter("process_month").trim());  
		        	   	process_year=Integer.parseInt(request.getParameter("process_year").trim());  
			            unit=Integer.parseInt(request.getParameter("unit").trim()); 
			            lta_type=request.getParameter("lta_type").trim();
			            String name="";
			            
			            
			            String ss="select Hrm_Lta_Get_Tb_Data("+unit+","+process_year+","+process_month+",'"+lta_type+"') AS fastot from dual";
			            System.out.println("sss--->"+ss);
			            ps=con.prepareStatement(ss);
			            rs=ps.executeQuery();
			            while(rs.next()){
			            	xml=xml+"<fastot>"+rs.getInt("fastot")+"</fastot>";
			            }
			            
			        
			            String trs_type=null;
			            String sub_qury=null;

			          

			            	sub_qury="  	  UNION SELECT ACCOUNTING_UNIT_ID, " +
				            		"    ACCOUNTING_FOR_OFFICE_ID, " +
				            		"    0 AS EMPLOYEE_ID , " +
				            		"    AC_YEAR, " +
				            		"    AC_MONTH, " +
				            		"    LTA_CODE, " +
				            		"    SUM(JOURNAL_AMOUNT) AS AMOUNT_RECOVERED , " +
				            		
				            		"    PROCESS_FLOW_ID, " +
				            		"    0        AS PAY_PROCESS_ID, " +
				            		"    'MANUAL' AS DATA_FROM " +
				            		"  FROM HRM_LTA_JOURNAL_TRN " +
				            		"  WHERE AC_YEAR         ="+process_year+" " +
				            		"  AND AC_MONTH         ="+process_month+" " +
				            		"  AND ACCOUNTING_UNIT_ID="+unit+" " +
				            		"  AND LTA_CODE          ='"+lta_type+"' " +
				            		
				            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
				            		"    ACCOUNTING_FOR_OFFICE_ID, " +
				            		"    0, " +
				            		"    AC_YEAR, " +
				            		"    AC_MONTH, " +
				            		"    LTA_CODE, " +
				            		
				            		"    PROCESS_FLOW_ID, " +
				            		"    0, " +
				            		"    'MANUAL' " ;
			            
			            
			            
			            
			            // sql="";
			            sql="SELECT ACCOUNTING_UNIT_ID, " +
			            		"  ACCOUNTING_FOR_OFFICE_ID, " +
			            		"  mst.EMPLOYEE_ID, " +
			            		"  decode(empname,null,' ',empname) as empname, " +
			            		"  decode(designation,null,' ',designation) as designation, " +
			            		"  PROCESS_YEAR, " +
			            		"  PROCESS_MONTH, " +
			            		"  LTA_CODE, " +
			            		"  AMOUNT_RECOVERED, " +
			            		
			            		"  PROCESS_FLOW_ID, " +
			            		"  PAY_PROCESS_ID, " +
			            		//"  Hrm_Lta_Get_Tb_Data(ACCOUNTING_UNIT_ID,PROCESS_YEAR,PROCESS_MONTH,LTA_CODE) AS fastot, " +
			            		"  DATA_FROM " +
			            		"FROM " +
			            		"  (SELECT ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID , " +
			            		"    PROCESS_YEAR, " +
			            		"    PROCESS_MONTH, " +
			            		"    LTA_CODE, " +
			            		"    SUM(AMOUNT_RECOVERED) AS AMOUNT_RECOVERED , " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    PAY_PROCESS_ID, " +
			            		"    DATA_FROM " +
			            		"  FROM HRM_LTA_RECOVERY_TRN " +
			            		"  WHERE PROCESS_YEAR    =? " +
			            		"  AND PROCESS_MONTH     =? " +
			            		"  AND ACCOUNTING_UNIT_ID=? " +
			            		"  AND LTA_CODE          =? " +
			            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID, " +
			            		"    PROCESS_YEAR, " +
			            		"    PROCESS_MONTH, " +
			            		"    LTA_CODE, " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    PAY_PROCESS_ID, " +
			            		"    DATA_FROM " +
			            		"  UNION " +
			            		"  SELECT ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID , " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		"    SUM(AMOUNT_RECOVERED) AS AMOUNT_RECOVERED , " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0        AS PAY_PROCESS_ID, " +
			            		"    'MANUAL' AS DATA_FROM " +
			            		"  FROM HRM_LTA_RECOVERY_OTHERS " +
			            		"  WHERE AC_YEAR         =? " +
			            		"  AND AC_MONTH          =? " +
			            		"  AND ACCOUNTING_UNIT_ID=? " +
			            		"  AND LTA_CODE          =? " +
			            		"  GROUP BY ACCOUNTING_UNIT_ID, " +
			            		"    ACCOUNTING_FOR_OFFICE_ID, " +
			            		"    EMPLOYEE_ID, " +
			            		"    AC_YEAR, " +
			            		"    AC_MONTH, " +
			            		"    LTA_CODE, " +
			            		
			            		"    PROCESS_FLOW_ID, " +
			            		"    0, " +
			            		"    'MANUAL' " +
			            	
			            		"  "+sub_qury+" " +
			            		"  )mst " +
			            		"LEFT OUTER JOIN " +
			            		"  (SELECT employee_id, " +
			            		"    employee_name " +
			            		"    || '.' " +
			            		"    || employee_initial AS empname, " +
			            		"    designation " +
			            		"  FROM view_employee2 " +
			            		"  )sub " +
			            		"ON mst.EMPLOYEE_ID=sub.EMPLOYEE_ID";
			         System.out.println("sql is--->"+sql);
		                        ps=con.prepareStatement(sql);
		                        ps.setInt(1,process_year);
		                        ps.setInt(2,process_month);
		                        ps.setInt(3,unit);
		                        ps.setString(4,lta_type);
		                        ps.setInt(5,process_year);
		                        ps.setInt(6,process_month);
		                        ps.setInt(7,unit);
		                        ps.setString(8,lta_type);
		                        rs=ps.executeQuery(); 
		                       
		                        xml=xml+"<flag>success</flag>";
		                        
		                        while(rs.next()){
		                            xml=xml+"<tot><EMPLOYEE_ID>"+rs.getInt("EMPLOYEE_ID")+"</EMPLOYEE_ID>";                
		                            xml=xml+"<PROCESS_YEAR>"+rs.getInt("PROCESS_YEAR")+"</PROCESS_YEAR>";
		                            xml=xml+"<PROCESS_MONTH>"+rs.getInt("PROCESS_MONTH")+"</PROCESS_MONTH>";
		                          
		                            xml=xml+"<LTA_CODE>"+rs.getString("LTA_CODE")+"</LTA_CODE>";
		                            xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
		                            xml=xml+"<DATA_FROM>"+rs.getString("DATA_FROM")+"</DATA_FROM>";
		                            xml=xml+"<empname>"+rs.getString("empname")+"</empname>";
		                            xml=xml+"<designation>"+rs.getString("designation")+"</designation>";
		                           // xml=xml+"<amount>"+df.format(rs.getDouble(5))+"</amount>";
		                            xml=xml+"<AMOUNT_RECOVERED>"+rs.getInt("AMOUNT_RECOVERED")+"</AMOUNT_RECOVERED></tot>";
		                            //xml=xml+"<REMARKS>"+rs.getString("REMARKS")+"</REMARKS>";
		                                 
		                            //xml=xml+"<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
		                           /* xml=xml+"<rel_year>"+rs.getInt(7)+"</rel_year>";
		                            xml=xml+"<PAY_ELEMENT_ID>"+rs.getString("PAY_ELEMENT_ID")+"</PAY_ELEMENT_ID>";
		                            xml=xml+"<ref_amount>"+df.format(rs.getInt(9))+"</ref_amount>";
		                            xml=xml+"<ref_no>"+rs.getInt(10)+"</ref_no>";
		                            xml=xml+"<ref_total>"+rs.getInt(11)+"</ref_total>";
		                            xml=xml+"<rec_amount>"+df.format(rs.getInt(12))+"</rec_amount>";		                                                   
		                            xml=xml+"<rec_no>"+rs.getInt(13)+"</rec_no>";		                         
		                            xml=xml+"<rec_total>"+rs.getInt(14)+"</rec_total>";
		                            xml=xml+"<gpf_no>"+rs.getInt(15)+"</gpf_no>";
		                            xml=xml+"<sub_seq>"+rs.getInt("serial_no")+"</sub_seq>";
		                            xml=xml+"<process_id>"+rs.getString("process_flow_id")+"</process_id>";
		                            xml=xml+"<REF_ARR_AMT>"+rs.getString("REF_ARR_AMT")+"</REF_ARR_AMT>";
		                            xml=xml+"<REF_ARR_REL_YR>"+rs.getString("REF_ARR_REL_YR")+"</REF_ARR_REL_YR>";
		                            xml=xml+"<REF_ARR_REL_MTH>"+rs.getString("REF_ARR_REL_MTH")+"</REF_ARR_REL_MTH>";
		                            xml=xml+"<acc_unit>"+unit+"</acc_unit>";
		                            xml=xml+"<filetype>M</filetype>";
		                            xml=xml+"<subscribe_slno>"+rs.getInt("SUBSCRIBE_SL_NO")+"</subscribe_slno>";
		                            ps=con.prepareStatement("select employee_name||' '||EMPLOYEE_INITIAL from hrm_mst_employees where employee_id=?");
		                            ps.setInt(1, rs.getInt(1));
		                            rs2=ps.executeQuery();
		                            if(rs2.next()){
		                            name=rs2.getString(1);
		                            xml=xml+"<name>"+name+"</name>"; 
		                            }
		                            else
		                            	xml=xml+"<name>notmentioned</name>"; 
		                         }
		                        
		                        ps=con.prepareStatement("select decode(sum(sub_amount),null,0,sum(sub_amount)), decode(sum(ref_amount),null,0,sum(ref_amount)) ,decode(sum(arr_amount),null,0,sum(arr_amount)),DECODE(SUM(REF_ARR_AMT),NULL,0,SUM(REF_ARR_AMT)) as REF_ARR_AMT from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and gpf_file_type='M' ");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        rs.next();
		                        xml=xml+"<subamount>"+df.format(rs.getInt(1))+"</subamount>";                
	                            xml=xml+"<refamount>"+df.format(rs.getInt(2))+"</refamount>";
	                            xml=xml+"<arramount>"+df.format(rs.getInt(3))+"</arramount>"; 
	                            xml=xml+"<rerarramount>"+rs.getInt(4)+"</rerarramount>";*/
		                            
		                            
		                           
	                           
		                        }
		                        sql="SELECT DECODE(SUM(AMOUNT_RECOVERED),NULL,0,SUM(AMOUNT_RECOVERED)) as total " +
	                            		"FROM HRM_LTA_RECOVERY_TRN " +
	                            		"WHERE PROCESS_YEAR    =? " +
	                            		"AND PROCESS_MONTH     =? " +
	                            		"AND ACCOUNTING_UNIT_ID=? and DATA_FROM='PAYROLL' and LTA_CODE='"+lta_type+"'";
	                            ps=con.prepareStatement(sql);
		                        ps.setInt(1,process_year);
		                        ps.setInt(2,process_month);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        while(rs.next()){
		                            xml=xml+"<total>"+rs.getInt("total")+"</total>";     
		                        }
		                        
		                        sql="SELECT DECODE(SUM(AMOUNT_RECOVERED),NULL,0,SUM(AMOUNT_RECOVERED)) as tota " +
	                            		"FROM HRM_LTA_RECOVERY_OTHERS " +
	                            		"WHERE AC_YEAR    =? " +
	                            		"AND AC_MONTH     =? " +
	                            		"AND ACCOUNTING_UNIT_ID=? and LTA_CODE='"+lta_type+"'";
	                            ps=con.prepareStatement(sql);
		                        ps.setInt(1,process_year);
		                        ps.setInt(2,process_month);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        while(rs.next()){
		                            xml=xml+"<tota>"+rs.getInt("tota")+"</tota>";     
		                        }
		                        
		                        int cnt=0;
		                        int tot_journal_db=0;
		                        String   sqls="SELECT ACCOUNTING_FOR_OFFICE_ID, " +
		                        		"  AC_YEAR, " +
		                        		"  AC_MONTH, " +
		                        		"  LTA_CODE, " +
		                        		"  SUM(JOURNAL_AMOUNT) tot_journal_db " +
		                        		"FROM HRM_LTA_JOURNAL_TRN " +
		                        		"WHERE ACCOUNTING_UNIT_ID="+unit+" " +
		                        		"AND AC_YEAR             ="+process_year+" " +
		                        		"AND AC_MONTH            ="+process_month+" " +
		                        		"AND LTA_CODE            ='"+lta_type+"' " +
		                        		"AND TRANS_TYPE          ='DB' " +
		                        		"GROUP BY ACCOUNTING_FOR_OFFICE_ID, " +
		                        		"  AC_YEAR, " +
		                        		"  AC_MONTH, " +
		                        		"  LTA_CODE";
					         System.out.println("sqls--->"+sqls);
					         ps=con.prepareStatement(sqls);
					            rs=ps.executeQuery();
					            while(rs.next())
					            {
					            	cnt++;
					            	
					            	  tot_journal_db= rs.getInt("tot_journal_db");
					            
					            			
					    
					            }
					            if(cnt>0)
				            	{
				            	 xml=xml+"<tot_journal_db>"+tot_journal_db+"</tot_journal_db>";
				            	}
				            	else
				            	{
				            		xml=xml+"<tot_journal_db>"+tot_journal_db+"</tot_journal_db>";
				            	}
		                       
		                       /* sql="select Hrm_Lta_Get_Tb_Data("+unit+","+process_year+","+process_month+",'"+lta_type+"') as fastot from dual " ;
	                            		
	                            ps=con.prepareStatement(sql);
		                       // ps.setInt(1,process_year);
		                        //ps.setInt(2,process_month);
		                       // ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        while(rs.next()){
		                            xml=xml+"<fastot>"+rs.getInt("fastot")+"</fastot>";     
		                        }*/
		                        
		               }
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		          
		        }
	        else if(command.equalsIgnoreCase("valid"))
	        {
	        	process_month=Integer.parseInt(request.getParameter("process_month").trim());  
        	   	process_year=Integer.parseInt(request.getParameter("process_year").trim());  
	            unit=Integer.parseInt(request.getParameter("unit").trim()); 
	            lta_type=request.getParameter("lta_type").trim();
	            xml="<response><command>valid</command>";
	            try
	            {
	            	sql="UPDATE HRM_LTA_RECOVERY_TRN " +
	            			"SET PROCESS_FLOW_ID      ='FR', " +
	            			"  UPDATED_BY_USER_ID     =?, " +
	            			"  UPDATED_DATE           =? " +
	            			" WHERE ACCOUNTING_UNIT_ID = ? " +
	            			" AND PROCESS_YEAR         = ? " +
	            			" AND PROCESS_MONTH        = ? " +
	            			" AND LTA_CODE             = '"+lta_type+"'";
	            	System.out.println("sql is------>"+sql);
	            	ps=con.prepareStatement(sql);
	            	ps.setString(1,updatedby);
	                ps.setTimestamp(2,ts);
	                ps.setInt(3, unit);
	                ps.setInt(4, process_year);
	                ps.setInt(5, process_month);
	                ps.executeUpdate();
	                
	            	sql="UPDATE HRM_LTA_RECOVERY_OTHERS " +
	            			"SET PROCESS_FLOW_ID      ='FR', " +
	            			"  UPDATED_BY_USER_ID     =?, " +
	            			"  UPDATED_DATE           =? " +
	            			" WHERE ACCOUNTING_UNIT_ID = ? " +
	            			" AND AC_YEAR         = ? " +
	            			" AND AC_MONTH        = ? " +
	            			" AND LTA_CODE             = '"+lta_type+"'";
	            	System.out.println("sql is------>"+sql);
	            	ps=con.prepareStatement(sql);
	            	ps.setString(1,updatedby);
	                ps.setTimestamp(2,ts);
	                ps.setInt(3, unit);
	                ps.setInt(4, process_year);
	                ps.setInt(5, process_month);
	                ps.executeUpdate();
	                
	                
	                
	                sql="UPDATE HRM_LTA_JOURNAL_TRN " +
	            			"SET PROCESS_FLOW_ID      ='FR', " +
	            			"  UPDATED_BY_USER_ID     =?, " +
	            			"  UPDATED_DATE           =? " +
	            			" WHERE ACCOUNTING_UNIT_ID = ? " +
	            			" AND AC_YEAR         = ? " +
	            			" AND AC_MONTH        = ? " +
	            			" AND LTA_CODE             = '"+lta_type+"'";
	                ps=con.prepareStatement(sql);
	            	ps.setString(1,updatedby);
	                ps.setTimestamp(2,ts);
	                ps.setInt(3, unit);
	                ps.setInt(4, process_year);
	                ps.setInt(5, process_month);
	                ps.executeUpdate();
	                
	                
	                xml=xml+"<flag>success</flag>";
	                //ps.setString(1,updatedby);

	            }
	            catch(Exception es)
	            {
	            	System.out.println("Excep----->"+es);
	            	 xml=xml+"<flag>error</flag>";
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
		                        
		                        ps=con.prepareStatement("select decode(sum(sub_amount),null,0,sum(sub_amount)), decode(sum(ref_amount),null,0,sum(ref_amount)) ,decode(sum(arr_amount),null,0,sum(arr_amount)),DECODE(SUM(REF_ARR_AMT),NULL,0,SUM(REF_ARR_AMT)) as REF_ARR_AMT from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and gpf_file_type='M' ");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        rs.next();
		                        xml=xml+"<subamount>"+rs.getInt(1)+"</subamount>";                
	                            xml=xml+"<refamount>"+rs.getInt(2)+"</refamount>";
	                            xml=xml+"<arramount>"+rs.getInt(3)+"</arramount>"; 
	                            xml=xml+"<rerarramount>"+df.format(rs.getInt(4))+"</rerarramount>";
		                        
		           }
		           
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		           // System.out.println(xml);
		        }
	         else if(command.equalsIgnoreCase("Getupload")) {
	        	  //System.out.println("getupload");
	        	  String filename_path="";
	              ArrayList records=new ArrayList();
		           try{
		        	   ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			           ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			           unit=Integer.parseInt(request.getParameter("unit").trim());  
		        	   offId=Integer.parseInt(request.getParameter("offId").trim());
		        	 /*  String userAgent1 = request.getHeader("User-Agent");
	                   String userSeparator1="/";  // default*/
	                   //String itemName1="",itemName2="";
	                  
	                 /*   if (userAgent1.indexOf("Windows")!=-1)
	                     {
	                     System.out.println("Comes inside----------");
	                       userSeparator1="\\";
	                     }  
	                     if (userAgent1.indexOf("Linux")!=-1)
	                       userSeparator1="/";*/
	                 /*    ResourceBundle rs_bundle=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                     filename_path=getServletConfig().getServletContext().getRealPath(rs_bundle.getString("Config.SUBSCRIBE_UPLOAD_PATH_VIEW"))+userSeparator1;*/
	                     fileType="s";
		        	   records=fileObj.getRecords(offId,unit, ac_year, ac_month, fileType, filename_path, updatedby, ts,"View");
		        	 //  System.out.println("records size------------"+records.size());
		        	  
		               xml="<response><command>getupload</command>";
		               xml=xml+"<flag>success</flag>";
		               if(records.size()!=0){
			               if(records.get(0).equals("Invalid")){
			        		   xml=xml+"<File_Valid>Invalid</File_Valid>";
			        	   }
		               }
		               else
		            	   xml=xml+"<File_Valid>Valid</File_Valid>"; 		             		                        
		                      try{
		                        	for(int i=0;i<(records.size()-1);i+=22){
		                            xml=xml+"<emp_id>"+records.get(i)+"</emp_id>";                
		                            xml=xml+"<ac_month>"+records.get(i+1)+"</ac_month>";
		                            xml=xml+"<rel_month>"+records.get(i+2)+"</rel_month>";
		                            xml=xml+"<type_trans>"+records.get(i+3)+"</type_trans>";
		                            xml=xml+"<amount>"+records.get(i+4)+"</amount>";
		                            xml=xml+"<ac_year>"+records.get(i+5)+"</ac_year>";
		                            xml=xml+"<rel_year>"+records.get(i+6)+"</rel_year>";
		                            xml=xml+"<remarks>"+records.get(i+7)+"</remarks>";
		                            xml=xml+"<ref_amount>"+records.get(i+8)+"</ref_amount>";
		                            xml=xml+"<ref_no>"+records.get(i+9)+"</ref_no>";
		                            xml=xml+"<ref_total>"+records.get(i+10)+"</ref_total>";
		                            xml=xml+"<rec_amount>"+records.get(i+11)+"</rec_amount>";
		                            xml=xml+"<rec_no>"+records.get(i+12)+"</rec_no>";
		                            xml=xml+"<rec_total>"+records.get(i+13)+"</rec_total>";
		                            xml=xml+"<gpf_no>"+records.get(i+14)+"</gpf_no>";
		                            xml=xml+"<sub_seq>"+records.get(i+15)+"</sub_seq>";
		                            xml=xml+"<process_id>"+records.get(i+16)+"</process_id>";
		                            xml=xml+"<ref_arr_amt>"+records.get(i+19)+"</ref_arr_amt>";
		                            xml=xml+"<ref_arr_rel_yr>"+records.get(i+20)+"</ref_arr_rel_yr>";
		                            xml=xml+"<ref_arr_rel_mth>"+records.get(i+21)+"</ref_arr_rel_mth>";
		                            xml=xml+"<filetype>D</filetype>";
		                            if(records.get(i+17).equals("null")){
			                        	xml=xml+"<name>No</name>";			                        
			                        }
			                        else{
			                        	xml=xml+"<name>"+records.get(i+17)+"</name>"; 
			                        }
		                            xml=xml+"<subscribe_slno>"+records.get(i+18)+"</subscribe_slno>";
		                            
		                        }
		                      }
		                      catch(Exception e){
		                    	  System.out.println("Exception in for loop********");
		                    	  e.printStackTrace();
		                      }
		                        
		                        ps=con.prepareStatement("select decode(sum(sub_amount),null,0,sum(sub_amount)), decode(sum(ref_amount),null,0,sum(ref_amount)) ,decode(sum(arr_amount),null,0,sum(arr_amount)),DECODE(SUM(REF_ARR_AMT),NULL,0,SUM(REF_ARR_AMT)) as REF_ARR_AMT from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? and gpf_file_type='D' ");
		                        ps.setInt(1,ac_month);
		                        ps.setInt(2,ac_year);
		                        ps.setInt(3,unit);
		                        rs=ps.executeQuery(); 
		                        rs.next();
		                        xml=xml+"<subamount>"+df.format(rs.getInt(1))+"</subamount>";                
	                            xml=xml+"<refamount>"+df.format(rs.getInt(2))+"</refamount>";
	                            xml=xml+"<arramount>"+df.format(rs.getInt(3))+"</arramount>"; 
	                            xml=xml+"<rerarramount>"+df.format(rs.getInt(4))+"</rerarramount>";
		                        
		            }            
		            catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		            }
		            xml=xml+"</response>";
		         
		        }
	         
	         else if(command.equalsIgnoreCase("trialbalance")) {
		           try{
		        	   
		         //  System.out.println("trialbalance ");
		        	   int cr_code=0;
		        	   ac_month=Integer.parseInt(request.getParameter("acmonth").trim());  
			           ac_year=Integer.parseInt(request.getParameter("acyear").trim());  
			           unit=Integer.parseInt(request.getParameter("unit").trim());  
		        	   int total=0;
		        	  ps=con.prepareStatement("select CR_ACHEAD_CODE from HRM_GPF_TRANS_TYPES where GPF_TRANS_TYPE_ID='DA'");
		        	  rs=ps.executeQuery();
		        	  while(rs.next()){
			        	  cr_code=rs.getInt(1);
		        	  }
		        	  ps.close();
		        	  rs.close();
		                       ps=con.prepareStatement("select decode(current_month_credit,null,0,current_month_credit) as current_month_credit,decode(current_month_debit,null,0,current_month_debit) as current_month_debit,account_head_code from FAS_TRIAL_BALANCE where accounting_unit_id=? and cashbook_year=? and cashbook_month=? and account_head_code in('390302','390303') order by account_head_code");
		                       
		                       ps.setInt(1,unit);
		                       ps.setInt(2,ac_year);
		                       ps.setInt(3,ac_month); 
		                    //   ps.setInt(4,cr_code);
		                       rs=ps.executeQuery(); 
		                        xml="<response><command>trialbalance</command>";
		                        xml=xml+"<flag>success</flag>";
		                        int flag=0;
		                      if(rs.next()){
		                    	  if(rs.getString("account_head_code").equals("390302")){
		                            xml=xml+"<trial_sub_cr>"+rs.getInt("current_month_credit")+"</trial_sub_cr>";   
		                            xml=xml+"<trial_sub_db>"+rs.getInt("current_month_debit")+"</trial_sub_db>";
		                            if(rs.next())
		                            	flag=0;
		                            else
		                            	flag=1;
		                    	  }
		                    	  else{
		                    		  xml=xml+"<trial_sub_cr>0</trial_sub_cr>";   
			                          xml=xml+"<trial_sub_db>0</trial_sub_db>";  
		                    	  }
		                    	  if(flag==0){
		                    	  if(rs.getString("account_head_code").equals("390303")){
		                            	xml=xml+"<trial_ref_cr>"+rs.getInt("current_month_credit")+"</trial_ref_cr>";
		                            	xml=xml+"<trial_ref_db>"+rs.getInt("current_month_debit")+"</trial_ref_db>";
		                          }
		                    	  }
		                          else{
		                            	xml=xml+"<trial_ref_cr>0</trial_ref_cr>";
		                            	xml=xml+"<trial_ref_db>0</trial_ref_db>";
		                          }
		                      }
		                      else{
		                    	  	xml=xml+"<trial_sub_cr>"+total+"</trial_sub_cr>";
		                    	  	xml=xml+"<trial_sub_db>"+total+"</trial_sub_db>"; 
			                        xml=xml+"<trial_ref_cr>"+total+"</trial_ref_cr>";
			                        xml=xml+"<trial_ref_db>"+total+"</trial_ref_db>";
			                        xml=xml+"<trial_sub1_cr>"+total+"</trial_sub1_cr>";
			                        xml=xml+"<trial_sub1_db>"+total+"</trial_sub1_db>";
		                      }
		                      ps.close();
		                      rs.close();
		                  con.commit(); 
		           //***For Journal Transaction*************************
		              /*    int ac_head_code=0;
		                  journal_values=fileObj.getJournal(unit, ac_month, ac_year, "s",ac_head_code);
	                      xml=xml+"<command1>journal</command1>";
	                      String ac_code="";
	                      String type="";
	                      for(int i=0;i<(journal_values.size()-1);i+=8){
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
	                    	  if(type.equals("CR") && ac_code.equals("390302"))
	                    		  xml=xml+"<sub_cr_amt>"+journal_values.get(i+7)+"</sub_cr_amt>";
	                    	  else
	                    		  xml=xml+"<sub_cr_amt>0</sub_cr_amt>";
	                    	  if(type.equals("CR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_cr_amt>"+journal_values.get(i+7)+"</ref_cr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_cr_amt>0</ref_cr_amt>";
	                    	  //***********For DR Amount***********************
	                    	  if(type.equals("DR") && ac_code.equals("390302"))
	                    		  xml=xml+"<sub_dr_amt>"+journal_values.get(i+7)+"</sub_dr_amt>";
	                    	  else
	                    		  xml=xml+"<sub_dr_amt>0</sub_dr_amt>";
	                    	  if(type.equals("DR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_dr_amt>"+journal_values.get(i+7)+"</ref_dr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_dr_amt>0</ref_dr_amt>";
	                    	  
	                      }*/
		                        
		           }
		           catch(SQLException e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		           }
		            xml=xml+"</response>";
		           
		        }
	         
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
		        		   journal_values=fileObj.getJournal(unit, ac_month, ac_year, "s",ac_head_code);
		        		   xml=xml+"<command>AdjustmentJournal</command><command1>journal1</command1><flag>success</flag>";
		                 
		        	   }
		        	   else{
		        		   journal_values=fileObj.getIncludeJournal(unit, ac_month, ac_year, "s");
			               xml=xml+"<command>AdjustmentJournal1</command><command1>journal2</command1><flag>success</flag>";
		        	   }
	                     
	                      String ac_code="";
	                      String type="";
	                   //   System.out.println("(journal_values.size()"+journal_values.size());
	                      for(int i=0;i<(journal_values.size());i+=8){
	                    	  ac_code= ((String) journal_values.get(i+5)).substring(0, 6);
	                    	  type=(String) journal_values.get(i+6);
	                    	//  System.out.println("Code:"+ac_code.substring(0, 6)+"type:"+type);
	                    	  
	                    	  xml=xml+"<journal_val>"+journal_values.get(i)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+1)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+2)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+3)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+4)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+5)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+6)+"</journal_val>";
	                    	  xml=xml+"<journal_val>"+journal_values.get(i+7)+"</journal_val>";
	                    	  
	                    	  //***********For CR Amount***********************
	                    	  if(type.equals("CR") && ac_code.equals("390302"))
	                    		  xml=xml+"<sub_cr_amt>"+journal_values.get(i+7)+"</sub_cr_amt>";
	                    	  else
	                    		  xml=xml+"<sub_cr_amt>0</sub_cr_amt>";
	                    	  if(type.equals("CR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_cr_amt>"+journal_values.get(i+7)+"</ref_cr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_cr_amt>0</ref_cr_amt>";
	                    	  //***********For DR Amount***********************
	                    	  if(type.equals("DR") && ac_code.equals("390302"))
	                    		  xml=xml+"<sub_dr_amt>"+journal_values.get(i+7)+"</sub_dr_amt>";
	                    	  else
	                    		  xml=xml+"<sub_dr_amt>0</sub_dr_amt>";
	                    	  if(type.equals("DR") && ac_code.equals("390303"))
	                    		  xml=xml+"<ref_dr_amt>"+journal_values.get(i+7)+"</ref_dr_amt>";
	                    	  else
	                    		  xml=xml+"<ref_dr_amt>0</ref_dr_amt>";
	                    	  
	                      }
		        	   
		        	 }
		           catch(Exception e) {
		                xml=xml+"<flag>failure</flag>";
		                e.printStackTrace();
		           }
		            xml=xml+"</response>";
		           
		    }
	        	         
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
	            type_trans=request.getParameter("type_trans");  
	         
	            remarks = request.getParameter("remarks");
	            ref_no=Integer.parseInt(request.getParameter("ref_no")); 
	            ref_total=Integer.parseInt(request.getParameter("ref_total")); 
	            subAmount=Double.parseDouble(request.getParameter("subamount")); 
	            arrAmount=Double.parseDouble(request.getParameter("arramount"));
	            ref_amount=Double.parseDouble(request.getParameter("ref_amount")); 
	            unit=Integer.parseInt(division_id);
	        	}
	        	catch(Exception e){
	        		e.printStackTrace();
	        	}
	            int serialNo=1;  
	            
	            xml="<response><command>Add</command>";
	            try{
	               	boolean flag=true;	            		            	
	            	if(subAmount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name  as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.sub_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            	    rs=ps.executeQuery();
	            	//	System.out.println("???????????");
	            	    
	            	   if(rs.next()){
	            			flag=false;
	            			xml=xml+"<sub>already</sub>";
	            			xml=xml+"<sub_ac_month>"+rs.getInt("ac_month")+"</sub_ac_month>";
	            			xml=xml+"<sub_ac_year>"+rs.getInt("ac_year")+"</sub_ac_year>";
	            			xml=xml+"<sub_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</sub_ac_unit>";
	            		}
	            	  
	            		//System.out.println("***********1");
	            	}
	            	 else
	            		   xml=xml+"<sub>no</sub>";
	            	if(arrAmount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name  as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.arr_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id");
	            		
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		
	            		rs=ps.executeQuery();
	            		if(rs.next()){
	            			flag=false;
	            			xml=xml+"<arr>already</arr>";
	            			xml=xml+"<arr_ac_month>"+rs.getInt("ac_month")+"</arr_ac_month>";
	            			xml=xml+"<arr_ac_year>"+rs.getInt("ac_year")+"</arr_ac_year>";
	            			xml=xml+"<arr_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</arr_ac_unit>";
	            		}
	            		
	            			
	            		//System.out.println("***********2");
	            	}
	            	else
            			xml=xml+"<arr>no</arr>";
	            	if(ref_amount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name  as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.ref_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            	
	            		rs=ps.executeQuery();
	            		if(rs.next()){
	            			flag=false;
	            			xml=xml+"<ref>already</ref>";
	            			xml=xml+"<ref_ac_month>"+rs.getInt("ac_month")+"</ref_ac_month>";
	            			xml=xml+"<ref_ac_year>"+rs.getInt("ac_year")+"</ref_ac_year>";
	            			xml=xml+"<ref_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</ref_ac_unit>";
	            		}
	            		
	            		//System.out.println("***********3");
	            	}
	            	else
            			xml=xml+"<ref>no</ref>";
	            
	            	
	            	ps=con.prepareStatement("select max(serial_no) as SERIAL_NO from HRM_GPF_SUBSCRIPTIONNEW_temp where gpf_no=? and ac_year=? and ac_month=? ");  	
	            	ps.setInt(1,gpf_no);
		            ps.setInt(2,ac_year);
		            ps.setInt(3,ac_month);
		            rs=ps.executeQuery(); 
	            	if(rs.next())
	            	{
	            		serialNo=rs.getInt("SERIAL_NO");
	            	//	System.out.println("Serial No"+serialNo);
	            		serialNo=serialNo+1;
	            	}
	            	ps.close();
	            	rs.close();
	           	     
		            if(flag==true){
		              	rs.close();
		            	ps.close();
		            	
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
		            	
		                ps=con.prepareStatement("insert into HRM_GPF_SUBSCRIPTIONNEW_temp(gpf_no,ac_month,ac_year,employee_id,office_id,accounting_unit_id,rel_month,rel_year,type_trans,sub_amount,remarks,ref_amount,ref_inst_no,ref_tot_inst,arr_amount,updated_by,updated_date,gpf_file_type,SERIAL_NO,PROCESS_FLOW_ID) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
		                ps.setInt(1,gpf_no);
		                ps.setInt(2,ac_month);
		                ps.setInt(3,ac_year);
		                ps.setInt(4,emp_id);
		                ps.setInt(5,office_id);
		                ps.setString(6,division_id);
		                ps.setInt(7,rel_month);
		                ps.setInt(8,rel_year);
		                ps.setString(9,type_trans);
		                ps.setDouble(10,subAmount);                
		                ps.setString(11,remarks);
		                ps.setDouble(12,ref_amount);
		                ps.setInt(13,ref_no);
		                ps.setInt(14,ref_total);
		                ps.setDouble(15,arrAmount);
		                
		                ps.setString(16,updatedby);
		                ps.setTimestamp(17,ts);
		                ps.setString(18,"M");
		                ps.setInt(19,serialNo);
		                ps.setString(20, "CR");
		                ps.executeUpdate();
		                xml=xml+"<flag>success</flag>";
		               // xml=xml+"<Add>success</Add>";
		                xml=xml+"<emp_id>"+emp_id+"</emp_id>";  
		                xml=xml+"<ac_month>"+ac_month+"</ac_month>";
		                xml=xml+"<ac_year>"+ac_year+"</ac_year>";
		                xml=xml+"<rel_month>"+rel_month+"</rel_month>";
		                xml=xml+"<rel_year>"+rel_year+"</rel_year>";
		                xml=xml+"<type_trans>"+type_trans+"</type_trans>";
		                xml=xml+"<amount>"+df.format(subAmount)+"</amount>";
		                xml=xml+"<remarks>"+remarks+"</remarks>";
		                xml=xml+"<ref_amount>"+df.format(ref_amount)+"</ref_amount>";
		                xml=xml+"<ref_no>"+ref_no+"</ref_no>";
		                xml=xml+"<ref_total>"+ref_total+"</ref_total>";
		                xml=xml+"<rec_amount>"+df.format(arrAmount)+"</rec_amount>";
		                
		                con.commit();  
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
	          
	       // System.out.println("update??????????????????????????????????????????????????");
	            try{
	            gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
	            emp_id=Integer.parseInt(request.getParameter("emp_id").trim()); 
	            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
	            ac_year=Integer.parseInt(request.getParameter("ac_year"));  
	            rel_month=Integer.parseInt(request.getParameter("rel_month")); 
	            rel_year=Integer.parseInt(request.getParameter("rel_year"));
	            if(request.getParameter("type_trans") != null)
	            	type_trans=request.getParameter("type_trans");  
	            if(request.getParameter("division_id") != null)
	            	division_id =request.getParameter("division_id");
	           
	            remarks = request.getParameter("remarks");
	            if(request.getParameter("ref_amount") != null)
	            	ref_amount=Double.parseDouble(request.getParameter("ref_amount"));
	            if(request.getParameter("ref_no") != null)
	            	ref_no=Integer.parseInt(request.getParameter("ref_no")); 
	            if(request.getParameter("ref_total") != null)
	            	ref_total=Integer.parseInt(request.getParameter("ref_total"));
	            if(request.getParameter("subamount") != null)
	            	subAmount=Double.parseDouble(request.getParameter("subamount")); 
	            if(request.getParameter("arramount") != null)
	            	arrAmount=Double.parseDouble(request.getParameter("arramount")); 
	            if(request.getParameter("sub_no") != null)
	            	sub_no=Integer.parseInt(request.getParameter("sub_no").trim()); 
	            fileType1=request.getParameter("filetype");
	            subscribe_slno=Integer.parseInt(request.getParameter("subscribe_slno")); ;
	            }
	            catch(Exception e){
	            	e.printStackTrace();
	            }
	   	            
	            xml="<response><command>Update</command>";
	            try{
	            	boolean flag=true;	            		            	
	            	if(subAmount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name  as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.sub_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id and serial_no <>?");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		ps.setInt(4,sub_no);
	            	    rs=ps.executeQuery();
	            	//System.out.println("???????????");
	            		while(rs.next()){
	            			flag=false;
	            			xml=xml+"<Update>sub</Update>";
	            			xml=xml+"<sub_ac_month>"+rs.getInt("ac_month")+"</sub_ac_month>";
	            			xml=xml+"<sub_ac_year>"+rs.getInt("ac_year")+"</sub_ac_year>";
	            			xml=xml+"<sub_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</sub_ac_unit>";
	            		}
	            	//System.out.println("***********1");
	            		ps.close();
		            	rs.close();
	            	}
	            	if(arrAmount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.arr_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id and serial_no <>?");
	            		
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		ps.setInt(4,sub_no);
	            		
	            		rs=ps.executeQuery();
	            		while(rs.next()){
	            			flag=false;
	            			xml=xml+"<Update>arrear</Update>";
	            			xml=xml+"<arr_ac_month>"+rs.getInt("ac_month")+"</arr_ac_month>";
	            			xml=xml+"<arr_ac_year>"+rs.getInt("ac_year")+"</arr_ac_year>";
	            			xml=xml+"<arr_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</arr_ac_unit>";
	            		}
	            		//System.out.println("***********2");
	            		ps.close();
		            	rs.close();
	            	}
	            	if(ref_amount!=0){
	            		ps=con.prepareStatement("SELECT ac_year,ac_month,acc_unit.accounting_unit_name as accounting_unit_name FROM hrm_gpf_subscriptionnew_temp sub,fas_mst_acct_units acc_unit WHERE sub.gpf_no  = ? AND sub.rel_month = ? AND sub.rel_year  = ? AND sub.ref_amount>0 and sub.accounting_unit_id=acc_unit.accounting_unit_id and serial_no <>?");
	            		ps.setInt(1,gpf_no);
	            		ps.setInt(2,rel_month);
	            		ps.setInt(3,rel_year);
	            		ps.setInt(4,sub_no);
	            		rs=ps.executeQuery();
	            		while(rs.next()){
	            			flag=false;
	            			xml=xml+"<Update>refund</Update>";
	            			xml=xml+"<ref_ac_month>"+rs.getInt("ac_month")+"</ref_ac_month>";
	            			xml=xml+"<ref_ac_year>"+rs.getInt("ac_year")+"</ref_ac_year>";
	            			xml=xml+"<ref_ac_unit>"+(rs.getString("accounting_unit_name")).trim()+"</ref_ac_unit>";
	            		}
	            	//	System.out.println("***********3");
	            		ps.close();
		            	rs.close();
	            	}
	            	
	            	if(flag==true){
	            
		                ps=con.prepareStatement("update HRM_GPF_SUBSCRIPTIONNEW_temp set rel_month=?,rel_year=?,type_trans=?,sub_amount=?,remarks=?,ref_amount=?,ref_inst_no=?,ref_tot_inst=?,arr_amount=?,updated_by=?,updated_date=?,PROCESS_FLOW_ID=? where gpf_no=? and ac_month=? and ac_year=? and serial_no=? and gpf_file_type=? and accounting_unit_id=? and SUBSCRIBE_SL_NO=?");
		                ps.setInt(1,rel_month);
		                ps.setInt(2,rel_year);   
		                ps.setString(3,type_trans);
		                ps.setDouble(4,subAmount);
		                ps.setString(5,remarks);
		                ps.setDouble(6,ref_amount);
		                ps.setInt(7,ref_no);
		                ps.setInt(8,ref_total);
		                ps.setDouble(9,arrAmount);
		                ps.setString(10,updatedby);
		                ps.setTimestamp(11,ts);
		                ps.setString(12,"MD");
		                ps.setInt(13,gpf_no);
		                ps.setInt(14,ac_month);
		                ps.setInt(15,ac_year);
		                ps.setInt(16,sub_no);
		                ps.setString(17,fileType1);
		                ps.setInt(18,Integer.parseInt(division_id));
		                ps.setInt(19,subscribe_slno);
		                ps.executeUpdate();
		                
		                con.commit();
		                
		                ps=con.prepareStatement("select employee_id,ac_month,rel_month,type_trans,sub_amount,ac_year,rel_year,remarks,ref_amount,ref_inst_no,ref_tot_inst,arr_amount,arr_inst_no,arr_tot_inst,gpf_no,serial_no from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and  gpf_file_type='M'");
	                    ps.setInt(1,ac_month);
	                    ps.setInt(2,ac_year);
	                    rs=ps.executeQuery(); 
	                    xml="<response><command>Update</command>";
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
	                        xml=xml+"<acc_unit>"+division_id+"</acc_unit>";
	                    }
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
	         //  System.out.println("delete");
	       	// System.out.println("delete***"+request.getParameter("gpf_no"));
	            if(request.getParameter("gpf_no")!=null) 
	            
	            gpf_no=Integer.parseInt(request.getParameter("gpf_no").trim()); 
	            ac_month=Integer.parseInt(request.getParameter("ac_month"));  
	            ac_year=Integer.parseInt(request.getParameter("ac_year"));  
	            sub_no=Integer.parseInt(request.getParameter("sub_no").trim()); 
	            String fileType2=request.getParameter("filetype");
	            rel_month=Integer.parseInt(request.getParameter("rel_month"));  
	            rel_year=Integer.parseInt(request.getParameter("rel_year")); 
	            subscribe_slno=Integer.parseInt(request.getParameter("subscribe_slno"));
	            if(request.getParameter("division_id") != null)
	            	division_id =request.getParameter("division_id");
	            xml="<response><command>Delete</command>";
	          try{
	                ps=con.prepareStatement("delete from HRM_GPF_SUBSCRIPTIONNEW_temp where gpf_no=? and ac_month=? and ac_year=? and serial_no=? and gpf_file_type=? and rel_month=? and rel_year=? and SUBSCRIBE_SL_NO=?");
	                ps.setInt(1,gpf_no);
	                ps.setInt(2,ac_month);
	                ps.setInt(3,ac_year);
	                ps.setInt(4,sub_no);
	                ps.setString(5,fileType2);
	                ps.setInt(6,rel_month);
	                ps.setInt(7,rel_year);
	                ps.setInt(8,subscribe_slno);
	            
	                ps.executeUpdate();
	                con.commit();
	                
	              ps=con.prepareStatement("select employee_id,ac_month,rel_month,type_trans,sub_amount,ac_year,rel_year,remarks,ref_amount,ref_inst_no,ref_tot_inst,arr_amount,arr_inst_no,arr_tot_inst from HRM_GPF_SUBSCRIPTIONNEW_temp where gpf_no=?");
	              ps.setInt(1,gpf_no);
	              rs=ps.executeQuery();  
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
	              }
	              con.commit();
	          }
	         
	            catch(SQLException e) {
	                xml=xml+"<flag>failure</flag>";
	                e.printStackTrace();
	            }
	            xml=xml+"</response>";
	        }
	        else if(command.equalsIgnoreCase("unit")) {
	            String unit_name;
	           // System.out.println("unit");
	             office_id=0;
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
	               
	                con.commit();
	                
	            }
	            catch(SQLException e)
	            {
	                xml=xml+"<flag>failure</flag>";
	           e.printStackTrace();
	            }
	            xml=xml+"</response>";
	        }
	         out.println(xml);
	        System.out.println("adfdas"+xml);
	        out.close();
	        

        }
}



