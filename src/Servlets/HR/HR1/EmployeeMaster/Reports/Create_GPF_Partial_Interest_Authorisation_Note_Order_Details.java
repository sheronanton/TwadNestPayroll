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


public class Create_GPF_Partial_Interest_Authorisation_Note_Order_Details extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
  /*
   * delete from HRM_GPF_INT_AUTH_TRN where GPF_NO=5539
delete from HRM_GPF_INT_AUTH_MST where GPF_NO=5539
delete from HRM_GPF_INT_CREDITED where GPF_NO=5539
delete from HRM_GPF_INT_AUTH_NOTE where GPF_NO=5539
delete from HRM_GPF_INT_AUTH_PROC where GPF_NO=5539
   */
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
    	
    	response.setContentType(CONTENT_TYPE);
        
        Connection connection=null;
        try {
//            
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
                   // System.out.println(session);

                }catch(Exception e)
                {
                System.out.println("Redirect Error :"+e);
                }
                long l=System.currentTimeMillis();
                java.sql.Timestamp ts=new java.sql.Timestamp(l);
        PrintWriter out = response.getWriter();
        response.setContentType("text/xml");
        response.setHeader("Cache-Control","no-cache");
      //  System.out.println("Office specific Report");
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
              //  System.out.println("user login id..."+up.getEmployeeId());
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

                            	ps1=connection.prepareStatement("select SETTLEMENT_REASON, to_char(RELIEVAL_DATE,'dd/mm/yyyy') as RELIEVAL_DATE,to_char(INT_TOBE_CALC_DATE,'dd/mm/yyyy') as INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST where GPF_NO=? and PROCESS_FLOW_STATUS_ID='FR'"); 
              		            ps1.setString(1, strGPF);
              		        //  System.out.println("Auth 2222 >>>> ");
              		            rs1=ps1.executeQuery();
              		         // System.out.println("Auth 2333 >>>> ");
              		            if(rs1.next()){
                            	ps=connection.prepareStatement("select * from HRM_GPF_INT_AUTH_TRN where GPF_NO=?");
                                ps.setString(1,strGPF);
                                rs=ps.executeQuery();  
                             //   System.out.println("Auth 3333 >>>> ");
                                while(rs.next()){
                                	//if(rs.getInt("INT_AMOUNT_AUTHORISED")>0){
                                	// System.out.println("Auth 3333 >>>> ");
                                	  al.add(rs.getString("AUTH_SLNO"));   
                                 }
                                 if(al.size()>0){
                                  	xml=xml+"<notice>success</notice>"; 
                                  	String noid="";
                                  	for(int i=0;i<al.size();i++){
                                  		noid+=al.get(i).toString()+",";
                                  	}
                                      xml=xml+"<noticeID>"+noid+"</noticeID>";
                                 }else
                                  xml=xml+"<notice>failure</notice>";
                                 ps1.close();
                                 rs1.close();
              		            }
              		          else
                                  xml=xml+"<notice>failure</notice>";

                            
                             rs.close();
                             ps.close();
                          //   System.out.println("Auth 3333 >>>> ");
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
            int lastYear=0, tYr=0;int currentOpeningYear=0;
            String from="01/04/",to="31/03/";
    		String year1="",Fin="";int max_auth=0;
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
	            		"    from HRM_GPF_INT_AUTH_NOTE where AUTH_SLNO=? and GPF_NO=? and PROCESS_FLOW_STATUS_ID='FR'"); 
	            ps.setString(1,auth);
	            ps.setInt(2, gpf);
	            rs=ps.executeQuery();
	            if(rs.next()){
	            //	System.out.println("Existing Details >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.//////////////// ");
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
		         //   System.out.println("Existing Details111 >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.//////////////// ");
		         //   System.out.println("Financila "+finance_year);
		        //    System.out.println("Existing Details222 >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.//////////////// ");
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
	            else{
	           // 	System.out.println("NOT {::::::::} Existing Details >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.//////////////// ");
	            	 ps=connection.prepareStatement("select SETTLEMENT_REASON, to_char(RELIEVAL_DATE,'dd/mm/yyyy') as RELIEVAL_DATE,to_char(INT_TOBE_CALC_DATE,'dd/mm/yyyy') as INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST where GPF_NO=? and PROCESS_FLOW_STATUS_ID='FR'"); 
			            ps.setInt(1, gpf);
			            rs=ps.executeQuery();
			            if(rs.next()){
			            	relieve_status=rs.getString("SETTLEMENT_REASON");
			            	relieve_date=rs.getString("RELIEVAL_DATE");
			            	int_tobe_calc_date=rs.getString("INT_TOBE_CALC_DATE");
			            }
			           
	            	ps=connection.prepareStatement("select * from HRM_GPF_INT_AUTH_TRN where AUTH_SLNO=? and GPF_NO=? and NOTE_GENERATED='N'"); 
		            ps.setString(1,auth);
		            ps.setInt(2, gpf);
		            rs=ps.executeQuery();
		            if(rs.next()){
		            	finance_year=rs.getString("FINANCIAL_YEAR");
		            	interest_amt_reg=rs.getLong("INT_AMT_AUTHORISED_REG");
		            	interest_amt_imp=rs.getLong("INT_AMT_AUTHORISED_IMP");
		            	int_cal=rs.getString("INT_CALCULATED");
		            }
		      //    System.out.println("Int Calculated?????????? "+int_cal);
		            if(int_cal.equalsIgnoreCase("Y")){
		            	xml+="<int_Amt>success</int_Amt>";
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
                  		lastYear=iT;
                  		if(tYr<iT){
                  			tYr=iT;
                  		}
                  	}
                      if(fiYe){
                      	currentOpeningYear=tYr;
                      }
                      year1=lastYear+"-"+(lastYear+1);
                      try{
            				ps2=connection.prepareStatement("select * from HRM_GPF_MST_INT_RATE where FINANCIAL_YEAR=?");
            				ps2.setString(1,finance_year );
            				  rs2=ps2.executeQuery();
            		            if(rs2.next()){
            		            	intrate=rs2.getInt("INTEREST_RATE");
            				}
            		            rs2.close();
            	                ps2.close();
            		} catch (SQLException e) {
            			// TODO Auto-generated catch block
            			e.printStackTrace();
            		}
                	  //System.out.println("Auth "+rs.getString("AUTH_SLNO")+"Emp ID>>>>> "+empId);
            		 try{
         				ps2=connection.prepareStatement("delete from HRM_GPF_INT_AUTH_NOTE where GPF_NO=? and AUTH_SLNO=? and PROCESS_FLOW_STATUS_ID!='FR'");
         				 ps2.setInt(1,gpf);
                         ps2.setInt(2,Integer.parseInt(auth.replaceAll(" ","")));
         				  rs2=ps2.executeQuery();
         			//	if(rs2.next()) System.out.println("Deleted");
         			//	System.out.println("dcddfdfdf??????>>>>>>>>Deleted");
         		            rs2.close();
         	                ps2.close();
         		} catch (SQLException e) {
         			// TODO Auto-generated catch block
         			e.printStackTrace();
         		}
                	  System.out.println(gpf+" , "+finance_year+"  , "+currentOpeningYear+"  , "+year1);
                	  int[] pro= processSettlementCalculation(gpf,finance_year,currentOpeningYear,year1);
                	  ps1=connection.prepareStatement("insert into HRM_GPF_INT_AUTH_NOTE " +
                              "(GPF_NO," +
                              "AUTH_SLNO," +
                              "REG_CB," +
                              "REG_DEPOSIT," +
                              "REG_INT," +
                              "REG_MISSING_CR_DB," +
                              "REG_INT_MISSING_CR_DB," +
                              "REG_WITHDRAWALS," +
                              "REG_EXCESS_CR_DB," +
                              "REG_INT_EXCESS_CR_DB," +
                              "REG_AMT_ALREADY_AUTH," +
                              "IMP_REG_CB," +
                              "IMP_REG_DEPOSIT," +
                              "IMP_INT," +
                              "IMP_MISS_CR_DB," +
                              "IMP_INT_MISS_CR_DB," +
                              "IMP_WITH," +
                              "IMP_EXCESS_CR_DB," +
                              "IMP_INT_MISS_EXCESS_CR_DB," +
                              "IMP_AMT_ALREADY_AUTH," +
                              "IMP_AMT_BAL_AUTH," +
                              "REG_AMT_BAL_AUTH," +
                              "INTEREST_CALC_RATE," +
                              "REG_DEPOSIT_TOTAL," +
                              "REG_DEDUCT_TOTAL," +
                              "IM_DEPOSIT_TOTAL," +
                              "IM_DEDUCT_TOTAL," +
                              "NOTE_GENERATED," +
                              "PROCESS_FLOW_STATUS_ID," +
                              "UPDATED_DATE," +
                              "UPDATED_BY_USER_ID," +
                              "REG_EXCESS_DB,REG_INT_EXCESS_DB,REG_MISSING_DB,REG_INT_MISSING_DB,IMP_EXCESS_DB,IMP_INT_EXCESS_DB,IMP_MISSING_DB,IMP_INT_MISSING_DB) " +
                    " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                    ps1.setInt(1,gpf);
                    ps1.setInt(2,Integer.parseInt(auth.replaceAll(" ","")));
                    ps1.setInt(3,pro[0]);
                    ps1.setInt(4,pro[1]);
                    ps1.setInt(5,pro[2]);
                    ps1.setInt(6,pro[3]);
                    ps1.setInt(7,pro[4]);
                    ps1.setInt(8,pro[5]);
                    ps1.setInt(9,pro[6]);
                    ps1.setInt(10,pro[7]);
                    ps1.setInt(11,pro[8]);
                    ps1.setInt(12,pro[9]);
                    ps1.setInt(13,pro[10]);
                    ps1.setInt(14,pro[11]);
                    ps1.setInt(15,pro[12]);
                    ps1.setInt(16,pro[13]);
                    ps1.setInt(17,pro[14]);
                    ps1.setInt(18,pro[15]);
                    ps1.setInt(19,pro[16]);
                    ps1.setInt(20,pro[17]);
                    ps1.setInt(21,pro[23]);
                    ps1.setInt(22,pro[22]);
                    ps1.setInt(23,intrate);
                    ps1.setInt(24,pro[18]);
                    ps1.setInt(25,pro[19]);
                    ps1.setInt(26,pro[20]);
                    ps1.setInt(27,pro[21]);
                    ps1.setString(28,"N");
                    ps1.setString(29,"CR");
                    ps1.setTimestamp(30,ts);
                    ps1.setString(31,empId);
                    ps1.setInt(32,pro[24]);
                    ps1.setInt(33,pro[25]);
                    ps1.setInt(34,pro[26]);
                    ps1.setInt(35,pro[27]);
                    ps1.setInt(36,pro[28]);
                    ps1.setInt(37,pro[29]);
                    ps1.setInt(38,pro[30]);
                    ps1.setInt(39,pro[31]);
                ps1.executeQuery();
                ps1.close();
                ps=connection.prepareStatement("select REG_CB ,REG_DEPOSIT ,REG_INT ,REG_MISSING_CR_DB ,REG_INT_MISSING_CR_DB ,REG_WITHDRAWALS ,REG_EXCESS_CR_DB  ,REG_INT_EXCESS_CR_DB ," +
	            		"    REG_AMT_ALREADY_AUTH  ,IMP_REG_CB ,IMP_REG_DEPOSIT ,IMP_INT ,IMP_MISS_CR_DB ,IMP_INT_MISS_CR_DB ,IMP_WITH ,IMP_EXCESS_CR_DB ," +
	            		"    IMP_INT_MISS_EXCESS_CR_DB ,IMP_AMT_ALREADY_AUTH ,IMP_AMT_BAL_AUTH ,REG_AMT_BAL_AUTH ,REG_DEPOSIT_TOTAL ," +
	            		"    REG_DEDUCT_TOTAL ,IM_DEPOSIT_TOTAL ,IM_DEDUCT_TOTAL,PROCESS_FLOW_STATUS_ID," +
	            		"REG_EXCESS_DB,REG_INT_EXCESS_DB,REG_MISSING_DB,REG_INT_MISSING_DB,IMP_EXCESS_DB,IMP_INT_EXCESS_DB,IMP_MISSING_DB,IMP_INT_MISSING_DB" +
	            		"    from HRM_GPF_INT_AUTH_NOTE where AUTH_SLNO=? and GPF_NO=?"); 
	            ps.setString(1,auth);
	            ps.setInt(2, gpf);
	            rs=ps.executeQuery();
	            if(rs.next()){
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
	            }
                }
		            else{
		            	xml+="<int_Amt>NO_INT</int_Amt>";
		            }
	            }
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
                   ps=connection.prepareStatement("update HRM_GPF_INT_AUTH_NOTE set PROCESS_FLOW_STATUS_ID=?,NOTE_GENERATED=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=? where GPF_NO=? and AUTH_SLNO=?");                              
                   ps.setString(1,"FR");
                   ps.setString(2,"Y");
                   ps.setString(3,empId);
                   ps.setTimestamp(4,ts); 
                   ps.setInt(5,Gpf_no);     
                   ps.setInt(6,auth);    
                   rs=ps.executeQuery();     
                   ps1=connection.prepareStatement("update HRM_GPF_INT_AUTH_TRN set NOTE_GENERATED=? where GPF_NO=? and AUTH_SLNO=?");                              
                   ps1.setString(1,"Y");
                   ps1.setInt(2,Gpf_no);     
                   ps1.setInt(3,auth);    
                   rs1=ps1.executeQuery();
                   xml=xml+"<flag>success</flag>";                       
                   rs.close();
                   ps.close();
                   rs1.close();
                   ps1.close();
               }catch(Exception aee){
                    System.out.println("Exception in the getting values IN get : " + aee);
                    xml=xml+"<flag>failure</flag>";                        
                }  
             }
        xml=xml+"</response>";
       out.println(xml);
      // System.out.println(xml);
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
        PreparedStatement ps1=null;        
        PreparedStatement ps=null;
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
                   // System.out.println(session);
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
                int empId=up.getEmployeeId();
                String UserName=up.getEmpInitial()+"."+up.getEmployeeName();
                String UsOff=up.getDesignation(),Fin="";

                int gpfno=Integer.parseInt(request.getParameter("txtGpf").replaceAll(" ",""));
                int auth_no=Integer.parseInt(request.getParameter("notice").replaceAll(" ",""));
                int max_auth=0;
         // System.out.println("gpfno"+gpfno);
          try{
        	  ps=connection.prepareStatement("select max(AUTH_SLNO) as AUTH_SLNO from HRM_GPF_INT_AUTH_TRN where GPF_NO=?"); 
	            ps.setInt(1, gpfno);
	            rs1=ps.executeQuery();
	            if(rs1.next()){
	            	max_auth=rs1.getInt("AUTH_SLNO");
	            }
	            ps.close();
	            rs1.close();
          }catch(Exception e){
        	  
          }
          int lastYear=0, tYr=0;int currentOpeningYear=0;
          String from="01/04/",to="31/03/";
          if(auth_no<max_auth){
        	  try{
        	  ps=connection.prepareStatement("select FINANCIAL_YEAR from HRM_GPF_INT_AUTH_TRN where GPF_NO=? and AUTH_SLNO=?"); 
	            ps.setInt(1, gpfno);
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
	            ps.setInt(1, gpfno);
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
	            ps.setInt(1, gpfno);
	            rs1=ps.executeQuery();
	            if(rs1.next()){
	            	to=rs1.getString("INT_TOBE_CALC_DATE");
	            }
	            ps.close();
	            rs1.close();
          }catch(Exception e){
        	  
          }
          }
          String EMP_NAME="",SETTLEMENT_REASON="",RETIRED_OR_DIED_DATE="",LAST_FINANCE_DATE="",Reports="";
          try{
        	  ps=connection.prepareStatement("select * from (select GPF_NO,AUTH_SLNO,coalesce(REG_CB,0) as REG_CB,coalesce(REG_DEPOSIT,0) as REG_DEPOSIT,coalesce(REG_INT,0) as REG_INT,coalesce(REG_MISSING_CR_DB,0) as REG_MISSING_CR_DB," +
        	  		"coalesce(REG_INT_MISSING_CR_DB,0) as REG_INT_MISSING_CR_DB,coalesce(REG_WITHDRAWALS,0)as REG_WITHDRAWALS,coalesce(REG_EXCESS_CR_DB,0)as REG_EXCESS_CR_DB," +
        	  		"coalesce(REG_INT_EXCESS_CR_DB,0) as REG_INT_EXCESS_CR_DB,coalesce(REG_AMT_ALREADY_AUTH,0) as REG_AMT_ALREADY_AUTH,coalesce(IMP_REG_CB,0)as IMP_REG_CB,coalesce(IMP_REG_DEPOSIT,0)as IMP_REG_DEPOSIT," +
        	  		"coalesce(IMP_INT,0)as IMP_INT,coalesce(IMP_MISS_CR_DB,0)as IMP_MISS_CR_DB,coalesce(IMP_INT_MISS_CR_DB,0)as IMP_INT_MISS_CR_DB," +
        	  		"coalesce(IMP_WITH,0)as IMP_WITH,coalesce(IMP_EXCESS_CR_DB,0)as IMP_EXCESS_CR_DB,coalesce(IMP_INT_MISS_EXCESS_CR_DB,0)as IMP_INT_MISS_EXCESS_CR_DB," +
        	  		"coalesce(IMP_AMT_ALREADY_AUTH,0)as IMP_AMT_ALREADY_AUTH,coalesce(IMP_AMT_BAL_AUTH,0)as IMP_AMT_BAL_AUTH,coalesce(REG_AMT_BAL_AUTH,0)as REG_AMT_BAL_AUTH," +
        	  		"coalesce(REG_DEPOSIT_TOTAL,0)as REG_DEPOSIT_TOTAL,coalesce(REG_DEDUCT_TOTAL,0)as REG_DEDUCT_TOTAL,coalesce(IM_DEPOSIT_TOTAL,0)as IM_DEPOSIT_TOTAL,coalesce(IM_DEDUCT_TOTAL,0)as IM_DEDUCT_TOTAL,decode(PROCESS_FLOW_STATUS_ID,'FR',' ','ED','Draft','CR','Draft')as REPORT_STATUS from hrm_gpf_int_auth_note where gpf_no=? and auth_slno=?)a " +
        	  		"left outer join " +
        	  		"(select gpf_no as gpf_no1,REGEXP_REPLACE(concat(EMPLOYEE_INITIAL,concat('.',employee_name)),'\\s*', '') as emp_name,SLIP_ISSUED_FIN_YEAR from hrm_mst_employees,HRM_GPF_LAST_SLIP_ISSUED " +
        	  		")b on a.gpf_no=b.gpf_no1 left outer join " +
        	  		"(select gpf_no as gpf_no2,decode(SETTLEMENT_REASON,'SAN','Super-Annuated','DTH','Died','VRS','took VRS')as SETTLEMENT_REASON,to_char(RELIEVAL_DATE,'dd/mm/yyyy') as RETIRED_OR_DIED_DATE, " +
        	  		"to_char(INT_TOBE_CALC_DATE,'dd/mm/yyyy')as INT_TOBE_CALC_DATE from HRM_GPF_INT_AUTH_MST " +
        	  		")c on a.gpf_no=c.gpf_no2 left outer join " +
        	  		"(select gpf_no as gpf_no3,AUTH_SLNO as AUTH_SLNO3,FINANCIAL_YEAR,concat('31.03.',SUBSTR(FINANCIAL_YEAR,1,INSTR(FINANCIAL_YEAR,'-')-1) )as last_finance_date, " +
        	  		"concat('01/04/',SUBSTR(FINANCIAL_YEAR,INSTR(FINANCIAL_YEAR,'-')+1)) as current_finance_date from HRM_GPF_INT_AUTH_TRN " +
        	  		")d on a.gpf_no=d.gpf_no3 and a.AUTH_SLNO=d.AUTH_SLNO3 " +
        	  		"left outer join " +
        	  		"(select FINANCIAL_YEAR as FINANCIAL_YEAR4,coalesce(INTEREST_RATE,0)||'%' as INTEREST_RATE,coalesce(PROCEEDINGS_NO,'') as PROCEEDINGS_NO,coalesce(to_char(PROCEEDINGS_DATE,'dd.mm.yyyy'),'') as PROCEEDINGS_DATE from HRM_GPF_MST_INT_RATE " +
        	  		")e on d.FINANCIAL_YEAR = e.FINANCIAL_YEAR4");
        			  ps.setInt(1, gpfno);
	            ps.setInt(2,auth_no);
	            rs1=ps.executeQuery();
	            if(rs1.next()){
	            	EMP_NAME=rs1.getString("EMP_NAME");
	            	SETTLEMENT_REASON=rs1.getString("SETTLEMENT_REASON");
	            	RETIRED_OR_DIED_DATE=rs1.getString("RETIRED_OR_DIED_DATE");
	            	LAST_FINANCE_DATE=rs1.getString("LAST_FINANCE_DATE");
	            }
	            
        			  		
          }catch(Exception e){
        	  e.printStackTrace();
          }
          Reports="        In this connection it may be stated that while making final settlement in respect  of Thiru/Tmt. "+EMP_NAME+"  G.P.F. Account No. "+gpfno+"/TWAD who "+SETTLEMENT_REASON+" on "+RETIRED_OR_DIED_DATE
          +", the interest was allowed upto "+LAST_FINANCE_DATE+" only. He/She is  eligible for the payment of interest upto the admissibility of interest due is now worked out from "+from+" to "+to+".";
          
                if(strCommand.equalsIgnoreCase("draft")){
              File reportFile=null;
             String optbase=request.getParameter("cmbReportType");
         //     System.out.println("Option Selected:"+optbase);
              try {
              //    System.out.println("calling servlet");
                  reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/GPF_Partial_Interest_Authorisation_Note_Order_Details.jasper"));
             //     System.out.println(reportFile.getAbsolutePath());
                  String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/GPF_Partial_Interest_Authorisation_Note_Order_Details.jasper") + 
              File.separator;
      //    System.out.println("path="+path);
               if (!reportFile.exists())
              throw new JRRuntimeException("File J not found. The report design must be compiled first.");      
              JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
              Map map=new HashMap();
             map.put("gpf_no",gpfno);
             map.put("auth_no",auth_no);
             map.put("from_date",from);
             map.put("to_date",to);
             map.put("Reports",Reports);
                      
             JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
              
              String rtype= request.getParameter("cmbReportType");
              if (rtype.equalsIgnoreCase("HTML"))   
              {
                          response.setContentType("text/html");
                          response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Partial_Interest_Authorisation_Note_Order_Details.html\"");
                          PrintWriter out = response.getWriter();
                          JRHtmlExporter exporter = new JRHtmlExporter();
                          exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                          exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                          exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
                          exporter.exportReport();
                           out.flush();
                          out.close();
              }
              else if (rtype.equalsIgnoreCase("PDF"))   
              {
                          byte buf[] = 
                            JasperExportManager.exportReportToPdf(jasperPrint);
                          response.setContentType("application/pdf");
                          response.setContentLength(buf.length);                     
                          response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Partial_Interest_Authorisation_Note_Order_Details.pdf\"");
                          OutputStream out = response.getOutputStream();
                          out.write(buf, 0, buf.length);
                          out.close();
              }
              else if (rtype.equalsIgnoreCase("EXCEL"))   
              {
              
                      response.setContentType("application/vnd.ms-excel");
                       response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Partial_Interest_Authorisation_Note_Order_Details.xls\"");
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
              else if (rtype.equalsIgnoreCase("TXT"))   
              {
              
                      response.setContentType("text/plain");
                       response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Partial_Interest_Authorisation_Note_Order_Details.txt\"");
                       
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
  }
    public static int[] processSettlementCalculation(int gpfno,String financeYear,int currYear,String lastSlipIssuedFinYear){
        int []a=new int[32];// this value is important
        Connection conn1=null;
        try {
            
            ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
             String ConnectionString="";

             String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
             String strdsn=rs.getString("Config.DSN");
             String strhostname=rs.getString("Config.HOST_NAME");
             String strportno=rs.getString("Config.PORT_NUMBER");
             String strsid=rs.getString("Config.SID");
             String strdbusername=rs.getString("Config.USER_NAME");
             String strdbpassword=rs.getString("Config.PASSWORD");

//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

              Class.forName(strDriver.trim());
              conn1=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
}
catch(Exception e) {
System.out.println("Exception in connection..."+e);
}
        PreparedStatement ps=null;
        ResultSet rs=null;
        OracleCallableStatement oracleCallStatement=null;
        try {
            oracleCallStatement=(OracleCallableStatement) conn1.prepareCall ( "{call HRM_GPF_SETTLEMENT_NOTE_PROC(?,?,?,?,?)}" );
           
            oracleCallStatement.setInt(1, gpfno);
            oracleCallStatement.setString(2, financeYear);
            oracleCallStatement.setInt(3, currYear);
            oracleCallStatement.setString(4, lastSlipIssuedFinYear);
            oracleCallStatement.registerOutParameter( 5, OracleTypes.ARRAY,"HRM_GPF_SETTLEMENT_NOTE_ARRAY");
            oracleCallStatement.executeUpdate();
            ARRAY calculatedArray=oracleCallStatement.getARRAY(5);
            Object[] arr=(Object[]) calculatedArray.getArray();
            for (int i = 0; i < arr.length; i++) {
                try {
                    a[i]=Integer.parseInt(arr[i].toString().trim());
                } catch (Exception e) {
                    // TODO: handle exception
                    e.printStackTrace();
                }
               // System.out.println("row " + i + " = '" + a[i] +"'" );
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        finally{
            try {
                if(oracleCallStatement!=null){
                    oracleCallStatement.close();
                }               
            } catch (Exception e2) {
                // TODO: handle exception
            }
            try {               
                if(ps!=null){
                    ps.close();
                }
            } catch (Exception e2) {
                // TODO: handle exception
            }
        }
        return a;
    }
}
