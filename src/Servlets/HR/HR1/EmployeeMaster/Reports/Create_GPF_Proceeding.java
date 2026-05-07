package Servlets.HR.HR1.EmployeeMaster.Reports;

import Servlets.Security.classes.UserProfile;
import Servlets.Security.servlets.DBConnection;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import oracle.jdbc.driver.*;
import oracle.sql.*;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;


public class Create_GPF_Proceeding extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
  
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
    	
    	response.setContentType(CONTENT_TYPE);
        
        Connection connection=null;
        try {
            
//                        ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
//                         String ConnectionString="";
//                         String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
//                         String strdsn=rs.getString("Config.DSN");
//                         String strhostname=rs.getString("Config.HOST_NAME");
//                         String strportno=rs.getString("Config.PORT_NUMBER");
//                         String strsid=rs.getString("Config.SID");
//                         String strdbusername=rs.getString("Config.USER_NAME");
//                         String strdbpassword=rs.getString("Config.PASSWORD");
//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
//                         Class.forName(strDriver.trim());
//                         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
        	
        	connection=DBConnection.getConnection();
        }
        catch(Exception e) {
            System.out.println("Exception in connection..."+e);
        }
         try
                {
                    HttpSession session=request.getSession(false);
                    if(session==null)
                    {
                       // System.out.println(request.getContextPath()+"/index.jsp");
                        response.sendRedirect(request.getContextPath()+"/index.jsp");

                    }
                  //  System.out.println(session);

                }catch(Exception e)
                {
                System.out.println("Redirect Error :"+e);
                }
                long l=System.currentTimeMillis();
                java.sql.Timestamp ts=new java.sql.Timestamp(l);
        PrintWriter out = response.getWriter();
        response.setContentType("text/xml");
        response.setHeader("Cache-Control","no-cache");
    //    System.out.println("Office specific Report");
        String xml="";
        String strCommand="";
        
        try {
            strCommand=request.getParameter("Command");
       //  System.out.println("assign....."+strCommand);
           
        }
        
        catch(Exception e) {
            System.out.println("Exception in assigning..."+e);
        }
        
        HttpSession session=request.getSession(false);
        ResultSet rs1=null,rs2=null;
        String pro_year=request.getParameter("yearr");
        PreparedStatement ps1=null,ps2=null;
        ResultSet rs=null;
        PreparedStatement ps=null;
        int offid1=0;
        int user_offid=0;
        int emp_offid=0,intrate=0;
        String off_level="";
        String emp_statid="",strGPF;
        int strEmpId=0;
        UserProfile up=null;
        up=(UserProfile)session.getAttribute("UserProfile");   
        String empId="twad"+Integer.toString(up.getEmployeeId());
        String  profile=(String)session.getAttribute("profile");
        if(strCommand.equalsIgnoreCase("Existg")) {
             strGPF=request.getParameter("EmpGPF");
             xml="<response><command>Existg</command>";
          try
            {         
            //    System.out.println("user login id..."+up.getEmployeeId());
                boolean flag=true;
                ArrayList<String> al=new ArrayList();
            try {
                   ps=connection.prepareStatement("select a.EMPLOYEE_ID,a.EMPLOYEE_NAME,a.EMPLOYEE_INITIAL, " +
                   		"b.DESIGNATION,a.DATE_OF_BIRTH,a.GPF_NO, d.EMPLOYEE_STATUS_ID from HRM_MST_EMPLOYEES a " +
                   		"left outer join  HRM_EMP_CURRENT_POSTING d on a.EMPLOYEE_ID=d.EMPLOYEE_ID" +
                   		" left outer join  HRM_MST_DESIGNATIONS b on d.DESIGNATION_ID=b.DESIGNATION_ID" +
                   		" left outer join  HRM_MST_SERVICE_GROUP c on b.SERVICE_GROUP_ID=c.SERVICE_GROUP_ID" +
                   		" where a.GPF_NO=?");                              
                                 ps.setString(1,strGPF);
                                 rs=ps.executeQuery();                                          
                         if(rs.next())  
                         {
                          // System.out.println("inside employee details");
                             String strEmpName=rs.getString("EMPLOYEE_INITIAL")+".";
                             strEmpName+=rs.getString("EMPLOYEE_NAME");
                              String strEmpGpf=rs.getString("GPF_NO");
                              String strEmpDes=rs.getString("DESIGNATION");
                              String empStu=rs.getString("EMPLOYEE_STATUS_ID");
                             xml=xml+"<GPFflag>success</GPFflag>";
                             xml=xml+"<EmpName>"+strEmpName+"</EmpName>" +
                             		"<EmpGpf>"+strEmpGpf+"</EmpGpf>";
                             xml=xml+"<EmpDes>"+strEmpDes+"</EmpDes>";
                             xml=xml+"<dob>"+rs.getString("DATE_OF_BIRTH")+"</dob>"; 
                             xml=xml+"<EmpStu>"+empStu+"</EmpStu>";
                             ps=connection.prepareStatement("select * from HRM_GPF_INT_AUTH_TRN where GPF_NO=?");
                             ps.setString(1,strGPF);
                             rs=ps.executeQuery();    
                             while(rs.next()){
                            	  al.add(rs.getString("AUTH_SLNO"));     
                            //	  System.out.println("Auth 1 >>>> "+rs.getString("AUTH_SLNO"));
                             }
                             if(al.size()>0){
                             	xml=xml+"<notice>success</notice>"; 
                             	String noid="";
                             	for(int i=0;i<al.size();i++){
                             		noid+=al.get(i).toString()+",";
                             	}
                                 xml=xml+"<noticeID>"+noid+"</noticeID>";       
                             }else {
                                  xml=xml+"<notice>failure</notice>";
                               }
                            
                             rs.close();
                             ps.close();
                         }                         
                        else {
                                xml=xml+"<GPFflag>failure</GPFflag>";
                             }
                          
                    }catch(Exception aee){
                    System.out.println("Exception in the getting values IN get : " + aee);
                        xml=xml+"<flag>failure</flag>";                        
                    }  
         
            }
            catch(Exception e)
            {
              System.out.println(e.getMessage());
            }
                                
                   
        }
            if(strCommand.equalsIgnoreCase("GetDetails")){
            	
        
            String relieve_status="";
    		String relieve_date="";
    		String int_cal="";
    		String int_tobe_calc_date="";
    		String finance_year="";
    		long interest_amt_reg=0;
    		long interest_amt_imp=0;
    		 int current_opening_year = 0;
    		 long cb_ac_re = 0;
    		 long subseq_deposit_re= 0;
    		 long int_amount_re= 0;
    		 long dep_amount_re= 0;
    		 long dep_interest_re= 0;
    		 long subseq_withdraw_re= 0;
    		 long withdraw_amount_re= 0;
    		 long withdraw_interest_re= 0;
    		 long amount_already_re= 0;
    		 long cb_ac_im= 0;
    		 long subseq_deposit_im= 0;
    		 long int_amount_im= 0;
    		 long dep_amount_im= 0;
    		 long dep_interest_im= 0;
    		 long subseq_withdraw_im= 0;
    		 long withdraw_amount_im= 0;
    		 long withdraw_interest_im= 0;
    		 long amount_already_im= 0;
    		 long imp_amt_bal_auth= 0;	//total im
    		 long reg_amt_bal_auth= 0;	//total reg	
    		 long reg_deposit_total= 0;
    		 long reg_deduct_total= 0;
    		 long im_deposit_total= 0;
    		 long im_deduct_total= 0;
    		 long interest_calc_rate= 0,REG_EXCESS_DB=0,REG_INT_EXCESS_DB=0,REG_MISSING_DB=0,REG_INT_MISSING_DB=0,
    		 IMP_EXCESS_DB=0,IMP_INT_EXCESS_DB=0,IMP_MISSING_DB=0,IMP_INT_MISSING_DB=0;
    		String process_flow_id="";	
    		 String from="01/04/",to="31/03/";
    		 String year1="",Fin="";int max_auth=0;
    		 int lastYear=0, tYr=0;int currentOpeningYear=0;
    		//status Data
    		String missing_interest_data="";	
    		String interest_rate_data="";
    	 	String auth=""; 
    	 	auth = request.getParameter("auth");
    	 	int auth_no=Integer.parseInt(auth.replaceAll(" ",""));
    	 	int gpf=Integer.parseInt(request.getParameter("gpf").replaceAll(" ",""));
            xml="<response><command>GetDetails</command>";
        	try {
        		  try{
                   	  ps=connection.prepareStatement("select max(AUTH_SLNO) as AUTH_SLNO from HRM_GPF_INT_AUTH_TRN where GPF_NO=?"); 
           	            ps.setInt(1, gpf);
           	            rs1=ps.executeQuery();
           	            if(rs1.next()){
           	            	max_auth=rs1.getInt("AUTH_SLNO");
           	            }
           	            ps.close();
           	            rs1.close();
                     }catch(Exception e){
                   	  
                     }

                     if(auth_no<max_auth){
                   	  try{
                   	  ps=connection.prepareStatement("select FINANCIAL_YEAR from HRM_GPF_INT_AUTH_TRN where GPF_NO=? and AUTH_SLNO=?"); 
           	            ps.setInt(1, gpf);
           	            ps.setString(2,Integer.toString(auth_no));
           	            rs1=ps.executeQuery();
           	            if(rs1.next()){
           	            	Fin=rs1.getString("FINANCIAL_YEAR");
           	            }
           	            
                     		boolean fiYe=false;
                         	String []tmpYr=Fin.split("-");
                         	if(tmpYr.length==2){
                         		fiYe=true;
                         		int iT=Integer.parseInt(tmpYr[0]);
                         		lastYear=iT;
                         		if(tYr<iT){
                         			tYr=iT;
                         		}
                         	}
                             if(fiYe){
                             	currentOpeningYear=tYr;
                             }
                             from+=(lastYear);
                             to+=(lastYear+1);
           	            ps.close();
           	            rs1.close();
                     }catch(Exception e){
                   	  
                     }
                     }
                     else if(auth_no==max_auth){

                   	  try{
                   	  ps=connection.prepareStatement("select FINANCIAL_YEAR from HRM_GPF_INT_AUTH_TRN where GPF_NO=? and AUTH_SLNO=?"); 
           	            ps.setInt(1, gpf);
           	            ps.setString(2,Integer.toString(auth_no));
           	            rs1=ps.executeQuery();
           	            if(rs1.next()){
           	            	Fin=rs1.getString("FINANCIAL_YEAR");
           	            }
           	            
                     		boolean fiYe=false;
                         	String []tmpYr=Fin.split("-");
                         	if(tmpYr.length==2){
                         		fiYe=true;
                         		int iT=Integer.parseInt(tmpYr[0]);
                         		lastYear=iT;
                         		if(tYr<iT){
                         			tYr=iT;
                         		}
                         	}
                             if(fiYe){
                             	currentOpeningYear=tYr;
                             }
                             from+=(lastYear);
                            // to+=(lastYear+1);
           	            ps.close();
           	            rs1.close();
                     }catch(Exception e){
                   	  
                     }
                     try{
                   	  ps=connection.prepareStatement("select to_char(INT_TOBE_CALC_DATE,'DD/MM/YYYY') as INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST where GPF_NO=?"); 
           	            ps.setInt(1, gpf);
           	            rs1=ps.executeQuery();
           	            if(rs1.next()){
           	            	to=rs1.getString("INT_TOBE_CALC_DATE");
           	            }
           	            ps.close();
           	            rs1.close();
                     }catch(Exception e){
                   	  
                     }
                     }
			//	System.out.println("GET Notic >>>>>>>>...");
				ps=connection.prepareStatement("select REG_CB ,REG_DEPOSIT ,REG_INT ,REG_MISSING_CR_DB ,REG_INT_MISSING_CR_DB ,REG_WITHDRAWALS ,REG_EXCESS_CR_DB  ,REG_INT_EXCESS_CR_DB ," +
	            		"    REG_AMT_ALREADY_AUTH  ,IMP_REG_CB ,IMP_REG_DEPOSIT ,IMP_INT ,IMP_MISS_CR_DB ,IMP_INT_MISS_CR_DB ,IMP_WITH ,IMP_EXCESS_CR_DB ," +
	            		"    IMP_INT_MISS_EXCESS_CR_DB ,IMP_AMT_ALREADY_AUTH ,IMP_AMT_BAL_AUTH ,REG_AMT_BAL_AUTH ,REG_DEPOSIT_TOTAL ," +
	            		"    REG_DEDUCT_TOTAL ,IM_DEPOSIT_TOTAL ,IM_DEDUCT_TOTAL,PROCESS_FLOW_STATUS_ID," +
	            		"REG_EXCESS_DB,REG_INT_EXCESS_DB,REG_MISSING_DB,REG_INT_MISSING_DB,IMP_EXCESS_DB,IMP_INT_EXCESS_DB,IMP_MISSING_DB,IMP_INT_MISSING_DB" +
	            		" from HRM_GPF_INT_AUTH_NOTE where AUTH_SLNO=? and GPF_NO=?"); 
	            ps.setString(1,auth);
	            ps.setInt(2, gpf);
	            rs=ps.executeQuery();
	            if(rs.next()){
	            	
	            	xml+="<auth>success</auth>";
	           		cb_ac_re=rs.getLong(1);
	        	//	System.out.println("1 "+rs.getLong(1));
	        		subseq_deposit_re=rs.getLong(2);
	        	//	System.out.println("2 "+rs.getLong(2));
	        		int_amount_re=rs.getLong(3);
	        		//System.out.println("3"+rs.getDouble(3));
	        		dep_amount_re=rs.getLong(4);
	        		//System.out.println("4"+rs.getDouble(4));
	        		dep_interest_re=rs.getLong(5);
	        		//System.out.println("5"+rs.getDouble(5));
	        		subseq_withdraw_re=rs.getLong(6);
	        		//System.out.println("6"+rs.getDouble(6));
	        		withdraw_amount_re=rs.getLong(7);
	        		//System.out.println("7"+rs.getDouble(7));
	        		withdraw_interest_re=rs.getLong(8);
	        		//System.out.println("8"+rs.getDouble(8));
	        		amount_already_re=rs.getLong(9);
	        		//System.out.println("9"+rs.getDouble(9));
	        		cb_ac_im=rs.getLong(10);
	        		//System.out.println("10"+rs.getDouble(10));
	        		subseq_deposit_im=rs.getLong(11);
	        		//System.out.println("11"+rs.getDouble(11));
	        		int_amount_im=rs.getLong(12);
	        		//System.out.println("12"+rs.getDouble(12));
	        		dep_amount_im=rs.getLong(13);
	        		//System.out.println("13"+rs.getDouble(13));
	        		dep_interest_im=rs.getLong(14);
	        		//System.out.println("14"+rs.getDouble(14));
	        		subseq_withdraw_im=rs.getLong(15);
	        		//System.out.println("15"+rs.getDouble(15));
	        		withdraw_amount_im=rs.getLong(16);
	        		//System.out.println("16"+rs.getDouble(16));
	        		 withdraw_interest_im=rs.getLong(17);
	        		//System.out.println("17"+rs.getDouble(17));
	        		amount_already_im=rs.getLong(18);
	        		//System.out.println("18"+rs.getDouble(18));
	        		imp_amt_bal_auth=rs.getLong(19);
	        		//System.out.println("19"+rs.getDouble(19));
	        		reg_amt_bal_auth=rs.getLong(20);
	        		//System.out.println("20"+rs.getDouble(20));	        		
	        		reg_deposit_total=rs.getLong(21);
	        		//System.out.println("21"+rs.getDouble(21));
	        		reg_deduct_total=rs.getLong(22);
	        		//System.out.println("22"+rs.getDouble(22));
	        		im_deposit_total=rs.getLong(23);
	        		//System.out.println("23"+rs.getDouble(23));
	        		im_deduct_total=rs.getLong(24);
	        		//System.out.println("24"+rs.getDouble(24));		        			        		
	        		process_flow_id=rs.getString(25);
	        		REG_EXCESS_DB=rs.getLong(26);
	        		REG_INT_EXCESS_DB=rs.getLong(27);
	        		REG_MISSING_DB=rs.getLong(28);
	        		REG_INT_MISSING_DB=rs.getLong(29);
	        		IMP_EXCESS_DB=rs.getLong(30);
	        		IMP_INT_EXCESS_DB=rs.getLong(31);
	        		IMP_MISSING_DB=rs.getLong(32);
	        		IMP_INT_MISSING_DB=rs.getLong(33);
	        		
	        		ps2=connection.prepareStatement("select * from HRM_GPF_INT_AUTH_TRN where AUTH_SLNO=? and GPF_NO=?"); 
		            ps2.setString(1,auth);
		            ps2.setInt(2, gpf);
		            rs2=ps2.executeQuery();
		            if(rs2.next()){
		            	finance_year=rs2.getString("FINANCIAL_YEAR");
		            	interest_amt_reg=rs2.getLong("INT_AMT_AUTHORISED_REG");
		            	interest_amt_imp=rs2.getLong("INT_AMT_AUTHORISED_IMP");
		            	int_cal=rs2.getString("INT_CALCULATED");
		            }
		           // System.out.println("Financial "+finance_year);
		       
              		boolean fiYe=false;
                  	String []tmpYr=finance_year.split("-");
                  	if(tmpYr.length==2){
                  		fiYe=true;
                  		int iT=Integer.parseInt(tmpYr[0]);
                  		if(tYr<iT){
                  			tYr=iT;
                  		}
                  	}
                      if(fiYe){
                      	currentOpeningYear=tYr;
                      }
		            ps=connection.prepareStatement("select SETTLEMENT_REASON, to_char(RELIEVAL_DATE,'dd/mm/yyyy') as RELIEVAL_DATE,to_char(INT_TOBE_CALC_DATE,'dd/mm/yyyy') as INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST where GPF_NO=? and PROCESS_FLOW_STATUS_ID='FR'"); 
		            ps.setInt(1, gpf);
		            rs=ps.executeQuery();
		            if(rs.next()){
		            	relieve_status=rs.getString("SETTLEMENT_REASON");
		            	relieve_date=rs.getString("RELIEVAL_DATE");
		            	int_tobe_calc_date=rs.getString("INT_TOBE_CALC_DATE");
		            }
		            xml+="<int_Amt>success</int_Amt>";
		            ps2.close();
		            rs2.close();
	           
        	}
	            else
            		xml+="<auth>NOT_GENERATED</auth>";
                ps.close();
	            rs.close();
               
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			try{
				ps=connection.prepareStatement("SELECT SLIP_ISSUED_FIN_YEAR FROM HRM_GPF_LAST_SLIP_ISSUED");
				  rs=ps.executeQuery();
		            if(rs.next()){
					year1=rs.getString("SLIP_ISSUED_FIN_YEAR");
				}
		            rs.close();
	                ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		boolean fiYe=false;
    	String []tmpYr=finance_year.split("-");
    	if(tmpYr.length==2){
    		fiYe=true;
    		int iT=Integer.parseInt(tmpYr[0]);
    		if(tYr<iT){
    			tYr=iT;
    		}
    	}
        if(fiYe){
        	currentOpeningYear=tYr;
        }
        current_opening_year=currentOpeningYear;
        String Gpf_no=Integer.toString(gpf);
        String period="";
 	   String Proceeding_reference_no="";
 	  String Proceeding_date="";
 	  String Proceeding_post="";
 	 String	Proceeding_perfix=" ";
 	 String Proceeding_suffix=" ";
 	  String Prisiding_offer="";
 	 String	Prisiding_offer_designation="";
 	String Subject="";
 	String Reference="";
 	String Copy="";
 	String Employee_id="";
 	String  Employee_name="";
 	String Employee_des="";
 	String bills="";
 	String PROCESS_FLOW_ID=" ";
 	       if(Gpf_no==null) Gpf_no="";
 	            if(Gpf_no.length()>3){
 	               	if(Gpf_no.substring(0,1).equals("0")){
 	            		Gpf_no=Gpf_no.substring(1,Gpf_no.length());
 	            	}
 	            }
        try{
   		 //  xml="<response><command>GetProDetails</command>";     	
   	                		ps=connection.prepareStatement("select PROC_REF_NO, to_char(PROC_DATE,'DD/MM/YYYY')as PROC_DATE,PRESID_OFFICER_NAME,PRESID_OFFICER_PREFIX,PRESID_OFFICER_SUFFIX,PRESID_OFFICER_DESIG,SUBJECT,REFERENCE,COPY_TO,PRESENTING_BILLS_AT,PROCESS_FLOW_STATUS_ID from HRM_GPF_INT_AUTH_PROC where GPF_NO=? and AUTH_SLNO=?");
   	  		                ps.setString(1,Gpf_no);
   	  		                ps.setInt(2,Integer.parseInt(auth.replaceAll(" ","")));
   	  		                ResultSet rss2=ps.executeQuery();
   	  		                if(rss2.next()){
   	  		                	Proceeding_reference_no=rss2.getString("PROC_REF_NO");
   	  		                	Proceeding_date=rss2.getString("PROC_DATE");
   	  		                	Proceeding_post=rss2.getString("PRESID_OFFICER_NAME");
   	  		                	Proceeding_perfix=rss2.getString("PRESID_OFFICER_PREFIX");
   	  		                	Proceeding_suffix=rss2.getString("PRESID_OFFICER_SUFFIX");
   	  		                	Prisiding_offer_designation=rss2.getString("PRESID_OFFICER_DESIG");
   	  		                	Subject=rss2.getString("SUBJECT");
   	  		                	Reference=rss2.getString("REFERENCE");
   	  		                	Copy=rss2.getString("COPY_TO");
   	  		               // 	period=rss2.getString("PERIOD");
   	  		                	bills=rss2.getString("PRESENTING_BILLS_AT");
   	  		                	PROCESS_FLOW_ID=rss2.getString("PROCESS_FLOW_STATUS_ID");
   	  		                	 xml=xml+"<flag>success</flag>";
   	  		                }
   	  		                else{
   	  		                	xml=xml+"<flag>NoData</flag>";
   	  		                }
   	  		              rss2.close(); 
   	  		              ps.close();
   	  		              if(Proceeding_perfix==null)
   	                    	  Proceeding_perfix=" ";
   	  		            if(Proceeding_perfix=="")
   	                  	  Proceeding_perfix=" ";
   	  		              if(Proceeding_perfix.length()==0)
   	                    	  Proceeding_perfix=" ";
   	                      if(Proceeding_perfix.endsWith("null"))
   	                    	  Proceeding_perfix=" ";
   	                      if(Proceeding_suffix==null)
   	                    	  Proceeding_suffix=" ";
   	                      if(Proceeding_suffix=="")
   	                    	  Proceeding_suffix=" ";
   	                      if(Proceeding_suffix.length()==0)
   	                    	  Proceeding_suffix=" ";
   	                      if(Proceeding_suffix.equals(null))
   	                    	  Proceeding_suffix=" ";
   	                      if(Proceeding_suffix.endsWith("null"))
   	                    	  Proceeding_suffix=" ";
   	  		                ps.close();
   	  		                rss2.close();
   	                	}catch (SQLException e) {
   	    					// TODO Auto-generated catch block
   	    					e.printStackTrace();
   	    				}
                        xml+="<PROC_REFE_NO>"+Proceeding_reference_no+"</PROC_REFE_NO>";
                        xml+="<PROC_DATE>"+Proceeding_date+"</PROC_DATE>";
                        xml+="<PROC_OFFICER>"+Proceeding_post+"</PROC_OFFICER>";
                        xml+="<PROC_OFFICE_DESIGNATION>"+Prisiding_offer_designation+"</PROC_OFFICE_DESIGNATION>";
                        xml+="<SUBJECT>"+Subject+"</SUBJECT>";
                        xml+="<REFERENCE>"+Reference+"</REFERENCE>";
                        xml+="<COPY_TO>"+Copy+"</COPY_TO>";
                    //      xml+="<PERIOD>"+period+"</PERIOD>";
                        xml+="<BILLS>"+bills+"</BILLS>";
                      xml+="<PREFIX>"+Proceeding_perfix+"</PREFIX>";
                      xml+="<SUFFIX>"+Proceeding_suffix+"</SUFFIX>";
                      xml+="<PROCESS_FLOW_ID>"+PROCESS_FLOW_ID+"</PROCESS_FLOW_ID>";

			xml+="<cb_ac_re>"+cb_ac_re+"</cb_ac_re>";
			xml+="<subseq_deposit_re>"+subseq_deposit_re+"</subseq_deposit_re>";
			xml+="<int_amount_re>"+int_amount_re+"</int_amount_re>";
			xml+="<dep_amount_re>"+dep_amount_re+"</dep_amount_re>";
			xml+="<dep_interest_re>"+dep_interest_re+"</dep_interest_re>";
			xml+="<subseq_withdraw_re>"+subseq_withdraw_re+"</subseq_withdraw_re>";
			xml+="<withdraw_amount_re>"+withdraw_amount_re+"</withdraw_amount_re>";
			xml+="<withdraw_interest_re>"+withdraw_interest_re+"</withdraw_interest_re>";
			xml+="<amount_already_re>"+amount_already_re+"</amount_already_re>";
			xml+="<cb_ac_im>"+cb_ac_im+"</cb_ac_im>";
			xml+="<subseq_deposit_im>"+subseq_deposit_im+"</subseq_deposit_im>";
			xml+="<int_amount_im>"+int_amount_im+"</int_amount_im>";
			xml+="<dep_amount_im>"+dep_amount_im+"</dep_amount_im>";
			xml+="<dep_interest_im>"+dep_interest_im+"</dep_interest_im>";
			xml+="<subseq_withdraw_im>"+subseq_withdraw_im+"</subseq_withdraw_im>";
			xml+="<withdraw_amount_im>"+withdraw_amount_im+"</withdraw_amount_im>";
			xml+="<withdraw_interest_im>"+withdraw_interest_im+"</withdraw_interest_im>";
			xml+="<amount_already_im>"+amount_already_im+"</amount_already_im>";
			xml+="<SLIP_ISSUED_FIN_YEAR>"+year1+"</SLIP_ISSUED_FIN_YEAR>";
			
			xml+="<current_opening_year>"+current_opening_year+"</current_opening_year>";
			xml+="<imp_amt_bal_auth>"+imp_amt_bal_auth+"</imp_amt_bal_auth>";			
			xml+="<reg_amt_bal_auth>"+reg_amt_bal_auth+"</reg_amt_bal_auth>";
			xml+="<interest_calc_rate>"+interest_calc_rate+"</interest_calc_rate>";
			xml+="<reg_deposit_total>"+reg_deposit_total+"</reg_deposit_total>";
			xml+="<reg_deduct_total>"+reg_deduct_total+"</reg_deduct_total>";
			xml+="<im_deposit_total>"+im_deposit_total+"</im_deposit_total>";
			xml+="<im_deduct_total>"+im_deduct_total+"</im_deduct_total>";			

			xml+="<missing_interest_data>"+missing_interest_data+"</missing_interest_data>";
			xml+="<interest_rate_data>"+interest_rate_data+"</interest_rate_data>";
			xml+="<status_id>"+process_flow_id+"</status_id>";			
			xml+="<finance_year>"+finance_year+"</finance_year>";
			xml+="<relieve_status>"+relieve_status+"</relieve_status>";
			xml+="<relieve_date>"+relieve_date+"</relieve_date>";							
			xml+="<int_tobe_calc_date>"+int_tobe_calc_date+"</int_tobe_calc_date>";
			xml+="<interest_amt_reg>"+interest_amt_reg+"</interest_amt_reg>";	
			xml+="<interest_amt_imp>"+interest_amt_imp+"</interest_amt_imp>";
			xml+="<from_date>"+from+"</from_date>";
			xml+="<to_date>"+to+"</to_date>";
			xml+="<REG_EXCESS_DB>"+REG_EXCESS_DB+"</REG_EXCESS_DB>";
			xml+="<REG_INT_EXCESS_DB>"+REG_INT_EXCESS_DB+"</REG_INT_EXCESS_DB>";
			xml+="<REG_MISSING_DB>"+REG_MISSING_DB+"</REG_MISSING_DB>";
			xml+="<REG_INT_MISSING_DB>"+REG_INT_MISSING_DB+"</REG_INT_MISSING_DB>";
			xml+="<IMP_EXCESS_DB>"+IMP_EXCESS_DB+"</IMP_EXCESS_DB>";
			xml+="<IMP_INT_EXCESS_DB>"+IMP_INT_EXCESS_DB+"</IMP_INT_EXCESS_DB>";
			xml+="<IMP_MISSING_DB>"+IMP_MISSING_DB+"</IMP_MISSING_DB>";
			xml+="<IMP_INT_MISSING_DB>"+IMP_INT_MISSING_DB+"</IMP_INT_MISSING_DB>";
        }
            if(strCommand.equalsIgnoreCase("Validate")) {
              int Gpf_no=Integer.parseInt(request.getParameter("txtGpf").replaceAll(" ",""));
              int auth=0; 
              auth = Integer.parseInt(request.getParameter("auth").replaceAll(" ",""));
              xml="<response><command>Validate</command>";
              try {         
            	//  System.out.println("Validated  >>> GPF "+Gpf_no+" Auth "+auth);
                   ps=connection.prepareStatement("update HRM_GPF_INT_AUTH_PROC set PROCESS_FLOW_STATUS_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? where GPF_NO=? and AUTH_SLNO=?");                              
                   ps.setString(1,"FR");
                   ps.setString(2,empId);
                   ps.setTimestamp(3,ts); 
                   ps.setString(4,Integer.toString(Gpf_no));     
                   ps.setInt(5,auth);                   
                   rs=ps.executeQuery();  
                   ps=connection.prepareStatement("update HRM_GPF_INT_AUTH_NOTE set PROCESS_FLOW_STATUS_ID=?, NOTE_GENERATED='Y', UPDATED_BY_USER_ID=?,UPDATED_DATE=? where GPF_NO=? and AUTH_SLNO=?");                              
                   ps.setString(1,"FR");
                   ps.setString(2,empId);
                   ps.setTimestamp(3,ts); 
                   ps.setString(4,Integer.toString(Gpf_no));     
                   ps.setInt(5,auth);                   
                   rs=ps.executeQuery();     
                   ps1=connection.prepareStatement("update HRM_GPF_INT_AUTH_TRN set PROC_GENERATED=?,NOTE_GENERATED='Y',PROCESS_FLOW_STATUS_ID='FR', UPDATED_BY_USER_ID=?,UPDATED_DATE=? where GPF_NO=? and AUTH_SLNO=?");                              
                   ps1.setString(1,"Y");
                   ps1.setString(2,empId);
                   ps1.setTimestamp(3,ts);
                   ps1.setInt(4,Gpf_no);     
                   ps1.setInt(5,auth);    
                   rs1=ps1.executeQuery();
                   xml=xml+"<flag>success</flag>";                       
                   rs.close();
                   ps.close();
                   rs1.close();
                   ps1.close();
               }catch(Exception aee){
                    System.out.println("Exception in the getting values IN get " + aee);
                    xml=xml+"<flag>failure</flag>";                        
                }  
             }
        xml=xml+"</response>";
       out.println(xml);
       System.out.println(xml);
    }
    public String StrToAscii(String str){
    	 String test = "";System.out.println(str);
         for ( int i = 0; i < str.length(); ++i ) {
           char c = str.charAt( i );
           int j = (int) c;
         test+=Integer.toString(j)+",";
           }
         return test;
    }
    public static String AsciiToString(String str){
    	String test="",si="";int jk=0,i=0;
    	 for ( int j = 0; j < str.length(); ++j ) {
    		 for ( jk = j; jk < str.length(); ++jk ) {
    		 if(!str.substring(jk,jk+1).equals(",")){
    			 si+=str.substring(jk,jk+1);
    		 }else break;
    		 }
    		i= Integer.parseInt(si);
    		 test+= new Character((char) i).toString();
    		
    		 si="";j=jk;
    	 }
    	return test;
    }
    public void doPost(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
    	
    	//System.out.println("hello");
        Connection connection=null;
        ResultSet rs1=null;
        String pro_year=request.getParameter("yearr");
        PreparedStatement ps1=null;        
        PreparedStatement ps=null;
        String pro_noo=null;
        try {
//            ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
//            String ConnectionString="";
//            String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
//            String strdsn=rs.getString("Config.DSN");
//            String strhostname=rs.getString("Config.HOST_NAME");
//            String strportno=rs.getString("Config.PORT_NUMBER");
//            String strsid=rs.getString("Config.SID");
//            String strdbusername=rs.getString("Config.USER_NAME");
//            String strdbpassword=rs.getString("Config.PASSWORD");
//            ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
//            Class.forName(strDriver.trim());
//            connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim()); 
        	connection=DBConnection.getConnection();
        }
        catch(Exception e) {
            System.out.println("Exception in connection..."+e);
        }   
                 try
                {
                    HttpSession session=request.getSession(false);
                    if(session==null)
                    {
                     //   System.out.println(request.getContextPath()+"/index.jsp");
                        response.sendRedirect(request.getContextPath()+"/index.jsp");
                    }
                  //  System.out.println(session);
                }catch(Exception e)
                {
                System.out.println("Redirect Error :"+e);
                }                
                String strCommand="";                
                try {
                    strCommand=request.getParameter("Command");
                }                
                catch(Exception e) {
                    System.out.println("Exception in assigning..."+e);
                }
                HttpSession session=request.getSession(false);
                UserProfile up=null;
                up=(UserProfile)session.getAttribute("UserProfile");  
                String empId="twad"+Integer.toString(up.getEmployeeId());
                String UserName=up.getEmpInitial()+"."+up.getEmployeeName();
                String UsOff=up.getDesignation();
                Statement st=null;
                ResultSet rss2=null;
                String ddd=null;
            	String auth="",interest_Date=""; 
            	String report_status="Draft",xml="";
                String Employee_id="";
                String Employee_name="";
                String Employee_des="",To="";
        	 	auth = request.getParameter("notice");
                String Proceeding_reference_no=request.getParameter("txtref");
                String Gpf_no=request.getParameter("txtGpf");
                String Proceeding_date=request.getParameter("txtPDat");
                String Proceeding_perfix=request.getParameter("prefix");
                String Proceeding_post=request.getParameter("txtPO");
                String Proceeding_suffix=request.getParameter("suffix");
                String Prisiding_offer_designation=request.getParameter("txtPODesig");
                String Subject=request.getParameter("txtSubject");
                String Reference=request.getParameter("txtRef");
                String Copy=request.getParameter("txtCopy");
                String Period="";
                String bills=request.getParameter("txtbills");
                String WithdrawRs="0";String ImpoundingRs="0";//Year="";
                String WithdrawAmount="(Rupees Zero Only)",ImpoundingAmount="(Rupees Zero Only)";
                java.sql.Date dateto = null;
                String dateString1 = Proceeding_date;
                SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
                java.util.Date d1 = null;
                try
                {
                    d1 = dateFormat1.parse(Proceeding_date.trim());
                }
                catch(ParseException e)
                {
                    d1 = null;
                    System.out.println("error in parsing date");
                }
                dateFormat1.applyPattern("yyyy-MM-dd");
                dateString1 = dateFormat1.format(d1); 
                dateto = java.sql.Date.valueOf(dateString1);
                
               /*String Copy1=StrToAscii(Copy);
               String Subject1=StrToAscii(Subject);
               String Reference1=StrToAscii(Reference);
               String bills=StrToAscii(bills);*/
               /* Copy=AsciiToString(Copy);
                Subject=AsciiToString(Subject);
                Reference=AsciiToString(Reference);
                bills=AsciiToString(bills);*/
                long l=System.currentTimeMillis();
                java.sql.Timestamp ts=new java.sql.Timestamp(l);
               // System.out.println("report_status11 "+report_status);
                if(strCommand.equalsIgnoreCase("draft")){
                	//System.out.println("###############################"+request.getParameter("yer"));
                	pro_year=request.getParameter("yer");
                	 try {                  	
      					Statement sst=connection.createStatement();
     					ResultSet rss=sst.executeQuery("select to_char(proceedings_date,'dd/mm/yyyy') as pd, proceedings_no as pro_no from HRM_GPF_MST_INT_RATE where financial_year='"+pro_year+"'");
     					System.out.println("select proceedings_date as pd, proceedings_no as pro_no from HRM_GPF_MST_INT_RATE where financial_year='"+pro_year+"'");
     					while(rss.next()){
     						 pro_noo=rss.getString("pro_no");
     						 ddd=rss.getString("pd");
     						//System.out.println("#############%%%%%%%%%%%%%%%^^^^^^^^^^^^^^^@@@@@@@ my pro_no is"+pro_noo+" assssssssssdate"+ddd);
     					}
     					rss.close();
                     } catch (SQLException e) {
                     	
                     	System.out.println("query problem"+ e);
       					// TODO Auto-generated catch block
       					e.printStackTrace();
       				}
                	pro_year=request.getParameter("yer");
                try{
                	xml="<response><command>Draft</command>";
                	ps=connection.prepareStatement("select PROC_REF_NO, to_char(PROC_DATE,'DD/MM/YYYY')as PROC_DATE,PRESID_OFFICER_NAME,PRESID_OFFICER_PREFIX,PRESID_OFFICER_SUFFIX,PRESID_OFFICER_DESIG,SUBJECT,REFERENCE,COPY_TO,PRESENTING_BILLS_AT,PROCESS_FLOW_STATUS_ID from HRM_GPF_INT_AUTH_PROC where GPF_NO=? and AUTH_SLNO=?");
 		                ps.setString(1,Gpf_no);
 		               ps.setInt(2,Integer.parseInt(auth.replaceAll(" ","")));
 		                rss2=ps.executeQuery();
 		                if(rss2.next()){
 		                	if(!rss2.getString("PROCESS_FLOW_STATUS_ID").equalsIgnoreCase("FR")){
 		                		report_status="Draft";
 		                	try{
 		                	ps1=connection.prepareStatement("update HRM_GPF_INT_AUTH_PROC set PROC_REF_NO=?," +
 		                			"PROC_DATE=?,PRESID_OFFICER_PREFIX=?,PRESID_OFFICER_NAME=?,PRESID_OFFICER_SUFFIX=?," +
 		                			"PRESID_OFFICER_DESIG=?,SUBJECT=?,REFERENCE=?,COPY_TO=?,UPDATED_BY_USER_ID=?," +
 		                			"UPDATED_DATE=?,PROCESS_FLOW_STATUS_ID=?,PRESENTING_BILLS_AT=? where GPF_NO=? and AUTH_SLNO=?");                              
		                       ps1.setString(1,Proceeding_reference_no);
		                       ps1.setDate(2,dateto);
		                       ps1.setString(3,Proceeding_perfix);
		                       ps1.setString(4,Proceeding_post);
		                       ps1.setString(5,Proceeding_suffix);
		                       ps1.setString(6,Prisiding_offer_designation);
		                       ps1.setString(7,Subject);
		                       ps1.setString(8,Reference);
		                       ps1.setString(9,Copy);
		                       ps1.setString(10,empId);
		                       ps1.setTimestamp(11,ts);                
		                       ps1.setString(12,"CR");
		                       ps1.setString(13,bills);
		                       ps1.setString(14,Gpf_no);
		                       ps1.setInt(15,Integer.parseInt(auth.replaceAll(" ","")));
		                       
		                       ps1.executeUpdate();

		                       ps1.close();
 		                	}catch(Exception aee){
 		 		                  System.out.println("Update : " + aee);
 		                          
 	 		                  } ps.close();rss2.close();}
 		                	else
 		                		report_status=" ";
 		                }
 		                else{
 		                	try {

 		               		ps=connection.prepareStatement("insert into HRM_GPF_INT_AUTH_PROC( GPF_NO,AUTH_SLNO, " +
 		               				"PROC_REF_NO,PROC_DATE,PRESID_OFFICER_PREFIX,PRESID_OFFICER_NAME,PRESID_OFFICER_SUFFIX," +
 		               				"PRESID_OFFICER_DESIG,SUBJECT,REFERENCE,COPY_TO,UPDATED_BY_USER_ID,UPDATED_DATE," +
 		               				"PROCESS_FLOW_STATUS_ID,PRESENTING_BILLS_AT) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 		                       ps.setString(1,Gpf_no);
 		                      ps.setInt(2,Integer.parseInt(auth.replaceAll(" ","")));
 		                       ps.setString(3,Proceeding_reference_no);
 		                       ps.setDate(4,dateto);
 		                       ps.setString(5,Proceeding_perfix);
 		                       ps.setString(6,Proceeding_post);
 		                       ps.setString(7,Proceeding_suffix);
 		                       ps.setString(8,Prisiding_offer_designation);
 		                       ps.setString(9,Subject);
 		                       ps.setString(10,Reference);
 		                       ps.setString(11,Copy);
 		                       ps.setString(12,empId);
 		                       ps.setTimestamp(13,ts);                
 		                       ps.setString(14,"CR");
 		                       ps.setString(15,bills);
 		                       
 		                       ps.executeUpdate();

 		                       ps.close();
 		                  }catch(Exception aee){
 		                  System.out.println("Exception in the getting values IN get : " + aee);
 		                          
 		                  }  
 		                }
                }catch(Exception aee){
                    System.out.println("Select : " + aee);                                               
                } 
               
            /*    try{
                	ps=connection.prepareStatement("select PROC_REF_NO, to_char(PROC_DATE,'DD/MM/YYYY')as PROC_DATE,PRESID_OFFICER_NAME,PRESID_OFFICER_PREFIX,PRESID_OFFICER_SUFFIX,PRESID_OFFICER_DESIG,SUBJECT,REFERENCE,COPY_TO,PRESENTING_BILLS_AT,PROCESS_FLOW_STATUS_ID from HRM_GPF_INT_AUTH_PROC where GPF_NO=? and AUTH_SLNO=?");
 		                ps.setString(1,Gpf_no);
 		                ps.setString(2,auth);
 		                rss2=ps.executeQuery();
 		                if(rss2.next()){
		                     Proceeding_reference_no=rss2.getString("PROC_REF_NO");
		                     Proceeding_date=rss2.getString("PROC_REF_NO");
		                     Proceeding_perfix=rss2.getString("PROC_REF_NO");
		                     Proceeding_post=rss2.getString("PROC_REF_NO");
		                     Proceeding_suffix=rss2.getString("PROC_REF_NO");
		                     Prisiding_offer_designation=rss2.getString("PROC_REF_NO");
		                     Subject=rss2.getString("PROC_REF_NO");
		                     Reference=rss2.getString("PROC_REF_NO");
		                     Copy=rss2.getString("PROC_REF_NO");
		                     bills=rss2.getString("PROC_REF_NO");
 		                }
                }catch(Exception aee){
                    System.out.println("Select 1!! : " + aee);                                               
                } */
       try {
           ps=connection.prepareStatement("select a.EMPLOYEE_ID,a.EMPLOYEE_NAME,a.EMPLOYEE_INITIAL, " +
           		"b.DESIGNATION,a.DATE_OF_BIRTH,a.GPF_NO from HRM_MST_EMPLOYEES a " +
           		"left outer join  HRM_EMP_CURRENT_POSTING d on a.EMPLOYEE_ID=d.EMPLOYEE_ID" +
           		" left outer join  HRM_MST_DESIGNATIONS b on d.DESIGNATION_ID=b.DESIGNATION_ID" +
           		" left outer join  HRM_MST_SERVICE_GROUP c on b.SERVICE_GROUP_ID=c.SERVICE_GROUP_ID" +
           		" where a.GPF_NO=?");                              
                         ps.setString(1,Gpf_no);
                         ResultSet rs34=ps.executeQuery();                                          
                 if(rs34.next())  
                 {
               	  Employee_id=rs34.getString("EMPLOYEE_ID");
               	  Employee_name=rs34.getString("EMPLOYEE_INITIAL")+" ";
               	  Employee_name+=rs34.getString("EMPLOYEE_NAME");
               	  Employee_des=rs34.getString("DESIGNATION");
                  }
                 rs34.close();
                 ps.close();
            }catch(Exception aee){
            System.out.println("Exception in the getting values IN get : " + aee);                                               
            }  
       //   System.out.println("gpfno "+Gpf_no);


                    if(Proceeding_perfix.length()>0)
                    {
                    	 To=Proceeding_perfix+"."+Proceeding_post;
                    }
                    else{
                    	To=Proceeding_post;
                    }
                    if(Proceeding_suffix.length()>0)
                    {
                    	 To+=" "+Proceeding_suffix+".,";
                    }
                    else
                  	  To+=",";
               //     System.out.println("report_status "+report_status);
                    try{
                    	ps1=connection.prepareStatement("select * from HRM_GPF_INT_AUTH_TRN where AUTH_SLNO=? and GPF_NO=?"); 
    		            ps1.setInt(1,Integer.parseInt(auth.replaceAll(" ","")));
    		            ps1.setInt(2, Integer.parseInt(Gpf_no.replaceAll(" ","")));
    		            rss2=ps1.executeQuery();
    		            if(rss2.next()){
    		            	Period=rss2.getString("FINANCIAL_YEAR");
    		          //  	System.out.println("Period "+Period);
    		            }
                    }catch(Exception aee){
                        System.out.println("Period 1!! : " + aee);                                               
                    } 
                    interest_Date="31.3."+Period.substring(0,4);
                    try {                  	
     					st=connection.createStatement();
    					ResultSet rs=st.executeQuery("select coalesce(REG_AMT_BAL_AUTH,0) as WITHDRWAL_AMOUNT from HRM_GPF_INT_AUTH_NOTE where GPF_NO='"+Gpf_no+"' and AUTH_SLNO='"+auth+"' ");
    					while(rs.next()){
    						WithdrawRs=rs.getString("WITHDRWAL_AMOUNT");
    					}
    					rs.close();
                    } catch (SQLException e) {
      					// TODO Auto-generated catch block
      					e.printStackTrace();
      				}
                    try{
    					rs1=st.executeQuery("select coalesce(IMP_AMT_BAL_AUTH,0) as impound_amount from HRM_GPF_INT_AUTH_NOTE where GPF_NO='"+Gpf_no+"' and AUTH_SLNO='"+auth+"' ");
    					while(rs1.next()){
    						ImpoundingRs=rs1.getString("impound_amount");
    					}
    					rs1.close();
                    } catch (SQLException e) {
      					// TODO Auto-generated catch block
      					e.printStackTrace();
      				}
                    try{
                    	WithdrawRs=WithdrawRs.replaceAll(" ","");
                    	ImpoundingRs=ImpoundingRs.replaceAll(" ","");
                    	int wi=Integer.parseInt(WithdrawRs.trim());
                    	int inp=Integer.parseInt(ImpoundingRs.trim());
                    	WithdrawAmount="(Rupees "+EnglishNumberToWords.convert(wi)+" Only)";
                    	ImpoundingAmount="(Rupees "+EnglishNumberToWords.convert(inp)+" Only)";
                    }
                    catch (Exception e) {
      					// TODO Auto-generated catch block
      					e.printStackTrace();
      				}
                    if(Integer.parseInt(auth.replaceAll(" ",""))>1){
                    	Proceeding_reference_no="Addl, Authorisation Letter No. "+Proceeding_reference_no;
                    }
                    else{
                    	Proceeding_reference_no="Authorisation Letter No. "+Proceeding_reference_no;
                    }
                    File reportFile=null;
                    String optbase=request.getParameter("cmbReportType");
                    
                    
                 String  Refnce="1) "+Reference;
                   String ref_new="2) M.D's Proc.No : "+pro_noo +"  Dated "+ddd;
                   System.out.println("my total value "+ref_new+" and "+Refnce);
                    
                    
                   
                    //String sss="select proceedings_no from HRM_GPF_MST_INT_RATE where financial_year='"+pro_year+"'";
                //     System.out.println("Option Selected:"+optbase);
                     try {
                     //    System.out.println("calling servlet");
                         reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/GPF_Proceedings_Draft.jasper"));
                    //     System.out.println(reportFile.getAbsolutePath());
                         String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/GPF_Proceedings_Draft.jasper") + 
                     File.separator;
             //    System.out.println("path="+path);
                      if (!reportFile.exists())
                     throw new JRRuntimeException("File J not found. The report design must be compiled first.");      
                     JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                     Map map=new HashMap();
                     map.put("UserName",UserName);
                     map.put("UsOff",UsOff);
                    map.put("gpfno",Gpf_no+"/TWAD.");
                    map.put("Proceeding_reference_no",Proceeding_reference_no);
                    map.put("Year",Period);
                    map.put("Employee_id",Employee_id);
                    map.put("Employee_name",Employee_name);
                    map.put("Employee_des",Employee_des);
                    map.put("Proceeding_date",Proceeding_date);
                    map.put("To",To);
                    map.put("sign_to","("+Proceeding_post+")");
                    map.put("Prisiding_offer_designation",Prisiding_offer_designation);
                    map.put("Subject",Subject);
                    map.put("Reference",Refnce); 
                    map.put("Ref2",ref_new);
                    map.put("billsAt",bills+".");
                    map.put("Copy",Copy);
                    map.put("Withdrawals_Rs", WithdrawRs+"/-");  
                   map.put("Impounded_Rs", ImpoundingRs+"/-");  
                   map.put("interest_Date", interest_Date);
                   map.put("WithdrawAmount", WithdrawAmount);
                   map.put("ImpoundingAmount", ImpoundingAmount);
                   map.put("report_status", report_status);
                    /*  get the values  */       
                  // System.out.println("report_status "+report_status);
                //    System.out.println("test1");
                //    System.out.println("gpfno :"+gpfno);
                  
                    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
                     
                     String rtype= request.getParameter("cmbReportType");
                     if (rtype.equalsIgnoreCase("HTML"))   
                     {
                                 response.setContentType("text/html");
                                 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Proceeding_Payment_Of_Interest.html\"");
                                 PrintWriter out = response.getWriter();
                                 JRHtmlExporter exporter = new JRHtmlExporter();
                                 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                                 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                                 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                                 exporter.exportReport();
                                  out.flush();
                                 out.close();
                     }
                     else      if (rtype.equalsIgnoreCase("PDF"))   
                     {
                                 byte buf[] = 
                                   JasperExportManager.exportReportToPdf(jasperPrint);
                                 response.setContentType("application/pdf");
                                 response.setContentLength(buf.length);                     
                                 response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Proceeding_Payment_Of_Interest.pdf\"");
                                 OutputStream out = response.getOutputStream();
                                 out.write(buf, 0, buf.length);
                                 out.close();
                     }
                     else      if (rtype.equalsIgnoreCase("EXCEL"))   
                     {
                     
                             response.setContentType("application/vnd.ms-excel");
                              response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Proceeding_Payment_Of_Interest.xls\"");
                              JRXlsExporter exporterXLS = new JRXlsExporter(); 
                              exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);                        
                             ByteArrayOutputStream xlsReport = new ByteArrayOutputStream();
                              exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM,xlsReport); 
                              exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE); 
                              exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE); 
                              exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE); 
                              exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
                              exporterXLS.exportReport(); 
                              byte []bytes;
                             bytes = xlsReport.toByteArray();
                             ServletOutputStream ouputStream = response.getOutputStream();
                             ouputStream.write(bytes, 0, bytes.length);
                             ouputStream.flush();
                             ouputStream.close();
             
                     }
                     else      if (rtype.equalsIgnoreCase("TXT"))   
                     {
                     
                             response.setContentType("text/plain");
                              response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Proceeding_Payment_Of_Interest.txt\"");
                              
                         JRTextExporter exporter = new JRTextExporter();
                         exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                         ByteArrayOutputStream txtReport = new ByteArrayOutputStream();
                         exporter.setParameter(JRExporterParameter.OUTPUT_STREAM,txtReport); 
                         exporter.setParameter(JRTextExporterParameter.CHARACTER_WIDTH, new Integer(200));
                         exporter.setParameter(JRTextExporterParameter.CHARACTER_HEIGHT, new Integer(50));
                         exporter.exportReport(); 
                         
                              byte []bytes;
                             bytes = txtReport.toByteArray();
                             ServletOutputStream ouputStream = response.getOutputStream();
                             ouputStream.write(bytes, 0, bytes.length);
                             ouputStream.flush();
                             ouputStream.close();
             
                     }
                                   
                     } catch (Exception ex) {
                     String connectMsg = 
                         "Could not create the report " + ex.getMessage() + " " + 
                         ex.getLocalizedMessage();
                     System.out.println(connectMsg);
                     }
                       }
//                xml=xml+"<flag>success</flag>";      
//                PrintWriter out1 = response.getWriter();
//                response.setContentType("text/xml");
//                response.setHeader("Cache-Control","no-cache");
//               System.out.println("XML "+xml);
//               out1.println(xml);
    }
}
