package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Hrm_Pay_Fixation_7th extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }
 
      
 
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
		Connection connection = null;
        PreparedStatement ps=null;
		ResultSet res = null;
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "", sql;
		String xml = "";
		response.setHeader("Cache-Control", "no-cache");
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			ResourceBundle rs = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs.getString("Config.DSN");
			String strhostname = rs.getString("Config.HOST_NAME");
			String strportno = rs.getString("Config.PORT_NUMBER");
			String strsid = rs.getString("Config.SID");
			String strdbusername = rs.getString("Config.USER_NAME");
			String strdbpassword = rs.getString("Config.PASSWORD");

//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			if (strCommand.equalsIgnoreCase("Get")) {
				xml = "Database Service not Available";
			} else {
				xml = "<response><status>success</status><value>databaseError</value></response>";
			}
			pw.write(xml);
			pw.flush();
			pw.close();
			return;
		}

	

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		if (strCommand.equalsIgnoreCase("Add")) {
			xml="";
			xml+="<response><command>Add</command>";
			try {
				  String sqls="";
				  int empId   = 0;
				  int desigId = 0;
				  String payBand = null;
				  String gradeBand = null;
				  int basicE01=0;
				  int basicPay = 0;
				  int gradepayonly = 0;
				  int dearnessallo=0;
				  String applPayMatrix=null;
				  int revisedPay = 0;
				  int personalPay = 0;
				  int sugApplicableAmt =0;
				  int finalRevisedBasicPay = 0;
				  String dobIncrement = null;
				  String otherInfo = null;
				  String sancNo = null;
				  String sancDate = null;
				  String desigHead =null;
				  String PAY_FIXATION_AS_ON="";
				  String postStatusId="";
				  int txtOffId =0;
				  
				
				  
				  empId         = Integer.parseInt(request.getParameter("empId"));
				  desigId       = Integer.parseInt(request.getParameter("desigId"));
				  payBand       = request.getParameter("prePayBand");
				  gradeBand     = request.getParameter("pregradeBand");
				  basicE01      = Integer.parseInt(request.getParameter("basicE01"));
				  gradepayonly = Integer.parseInt(request.getParameter("gradepayonly"));
				  basicPay    = Integer.parseInt(request.getParameter("basisPay"));
				  dearnessallo   = Integer.parseInt(request.getParameter("dearnessallo"));
				  applPayMatrix  = request.getParameter("applPayMatrix");
				  otherInfo     = request.getParameter("otherInfo");
				  desigHead     = request.getParameter("desigHead");
				  sancNo        = request.getParameter("sancNo");
				  sancDate      = request.getParameter("sancDate");
				  personalPay   =Integer.parseInt(request.getParameter("personalPay"));
				  revisedPay  = Integer.parseInt(request.getParameter("revisedPay"));
				 // sugApplicableAmt  = Integer.parseInt(request.getParameter("sugApplicableAmt"));
			//	  finalRevisedBasicPay  = Integer.parseInt(request.getParameter("finalRevisedBasicPay"));
				   
				  PAY_FIXATION_AS_ON=request.getParameter("payfixDate");
				  //postStatusId =request.getParameter("postStatusId");
				  txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
				  
				 // Timestamp timestamp = new Timestamp(System.currentTimeMillis());
				  
				  
				sqls= "INSERT " +
						"INTO HRM_PAY_FIXATION_7TH " +
						"  ( " +
						"    EMPLOYEE_ID, " +
						"    PAY_FIXATION_AS_ON, " +
						"    DESIGNATON_ID, " +
						//"    POST_STATUS, " +
						"    PRE_PAY_BAND_ID, " +
						"    PRE_GRADE_PAY_ID, " +
						"    PAY_IN_PAYBAND, " +
						"    GRADE_PAY_AMT, " +
						"    BASIC_PAY, " +
						"    DA, " +
						"    LEVEL_IN_PAY_MATRIX, " +
						"    AMT_ARRIVED_IN_PAY_MATIX, " +
						"    AMT_ROUNDED_OFF, " +
						"    APPLICABLE_CELL_NO, " +
						"    REVISED_BASIC_PAY, " +
						"    REVISED_PERSONAL_PAY, " +
						"    NEXT_INCREMENT_DATE, " +
						"    OTHER_INFO, " +
						"    OFFICE_ORDER_DATE, " +
						"    SIGNING_OFFICE_ID, " +
						"    SIGNING_OFFICER_DESIG_ID, " +
						"    RECORD_INSERTED_DATE, " +
						"    RECORD_LAST_UPDATED_DATE, " +
						"    RECORD_UPDATED_BY_USER, " +
						"    RECORD_STATUS_ID,OFFICE_REG_NO" +
						"  ) " +
						"  VALUES " +
						"  ( " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						//"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    to_date(?,'dd/mm/yyyy'), " +
						"    ?, " +
						"    ?, " +
						"    clock_timestamp(), " +
						"    clock_timestamp(), " +
						"    ?, " +
						"    ?,? " +
						"  )";
				  //System.out.println("after sqls"+sqls);
				  
				    ps=connection.prepareStatement(sqls);		
				  /*  ps.setInt(1, empId);
				    ps.setString(2, PAY_FIXATION_AS_ON);
				    ps.setInt(3, desigId);
				    ps.setString(4, postStatusId);
				    ps.setString(5, payBand);
				    ps.setInt(6, gradeBand);
				    ps.setInt(7, basicE01);
				    ps.setInt(8, gradepayonly);
				    ps.setInt(9, basicPay);
				    ps.setInt(10, dearnessallo);
				    ps.setString(11, applPayMatrix);
				    ps.setInt(12, revisedPay);
				    ps.setInt(13, sugApplicableAmt);
				    ps.setInt(14, finalRevisedBasicPay);
				    ps.setInt(15, personalPay);
				    ps.setString(16, PAY_FIXATION_AS_ON);
				    ps.setString(17, otherInfo);
				    ps.setString(18, sancDate);
				    ps.setInt(19, revisedPay);
				    ps.setInt(20, txtOffId);
				    ps.setString(21, desigHead);
				    ps.setTimestamp(22, ts);
				    ps.setTimestamp(23, ts);
				    ps.setString(24, updatedby);
				    ps.setString(25, "CR");
				    ps.setString(26, sancNo);*/
				    ps.setInt(1, empId);
				    ps.setString(2, PAY_FIXATION_AS_ON);
				    ps.setInt(3, desigId);
				  //  ps.setString(4, postStatusId);
				    ps.setString(4, payBand);
				    ps.setString(5, gradeBand);
				    ps.setInt(6, basicE01);
				    ps.setInt(7, gradepayonly);
				    ps.setInt(8, basicPay);
				    ps.setInt(9, dearnessallo);
				    ps.setString(10, applPayMatrix);
				    ps.setInt(11, finalRevisedBasicPay);
				    ps.setInt(12, revisedPay);
                    ps.setInt(13, sugApplicableAmt);
				    ps.setInt(14, finalRevisedBasicPay);
				    ps.setInt(15, personalPay);
				    ps.setString(16, PAY_FIXATION_AS_ON);
				    ps.setString(17, otherInfo);
				    ps.setString(18, sancDate);
				    ps.setInt(19, txtOffId);
				    ps.setString(20, desigHead);
				   // ps.setTimestamp(21, timestamp);
				   // ps.setTimestamp(21, timestamp);
				    ps.setString(21, updatedby);
				    ps.setString(22, "CR");
				    ps.setString(23, sancNo);
				    ps.executeUpdate();				    		
				    xml=xml+"<flag>success</flag></response>";
				
			} catch (Exception e) {
				xml =xml+"<flag>failure</flag></response>";
				e.printStackTrace();
			}

		}
		
		else if(strCommand.equalsIgnoreCase("Update")){
			xml=xml+"<response><command>Update</command>";
			try{
				  String sqls="";
				  int empId   = 0;
				  int desigId = 0;
				  String payBand = null;
				  String gradeBand = null;
				  int basicE01=0;
				  int basicPay = 0;
				  int gradepayonly = 0;
				  int dearnessallo=0;
				  String applPayMatrix=null;
				  int revisedPay = 0;
				  int personalPay = 0;
				  int sugApplicableAmt =0;
				  int finalRevisedBasicPay = 0;
				  String dobIncrement = null;
				  String otherInfo = null;
				  String sancNo = null;
				  String sancDate = null;
				  String desigHead =null;
				  String PAY_FIXATION_AS_ON="";
				  String postStatusId="";
				  int txtOffId =0;
				  
				  empId         = Integer.parseInt(request.getParameter("empId"));
				  desigId       = Integer.parseInt(request.getParameter("desigId"));
				  payBand       = request.getParameter("prePayBand");
				  gradeBand     = request.getParameter("pregradeBand");
				  basicE01      = Integer.parseInt(request.getParameter("basicE01"));
				  gradepayonly = Integer.parseInt(request.getParameter("gradepayonly"));
				  basicPay    = Integer.parseInt(request.getParameter("basisPay"));
				  dearnessallo   = Integer.parseInt(request.getParameter("dearnessallo"));
				  applPayMatrix  = request.getParameter("applPayMatrix");
				  otherInfo     = request.getParameter("otherInfo");
				  desigHead     = request.getParameter("desigHead");
				  sancNo        = request.getParameter("sancNo");
				  sancDate      = request.getParameter("sancDate");
				  personalPay   =Integer.parseInt(request.getParameter("personalPay"));
				  revisedPay  = Integer.parseInt(request.getParameter("revisedPay"));
				  sugApplicableAmt  = Integer.parseInt(request.getParameter("sugApplicableAmt"));
				  finalRevisedBasicPay  = Integer.parseInt(request.getParameter("finalRevisedBasicPay"));
				//  postStatusId =request.getParameter("postStatusId");
				  txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
				  PAY_FIXATION_AS_ON=request.getParameter("payfixDate");
				  
				  System.out.println("--->"+PAY_FIXATION_AS_ON);
				  
				//  Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			      //  System.out.println(timestamp);
			        
				sqls=" UPDATE HRM_PAY_FIXATION_7TH " +
						" SET DESIGNATON_ID         = ?, " +
						//"  POST_STATUS              = ?, " +
						"  PRE_PAY_BAND_ID          = ?, " +
						"  PRE_GRADE_PAY_ID         = ?, " +
						"  PAY_IN_PAYBAND           = ?, " +
						"  GRADE_PAY_AMT            = ?, " +
						"  BASIC_PAY                = ?, " +
						"  DA                       = ?, " +
						"  LEVEL_IN_PAY_MATRIX      = ?, " +
						"  AMT_ARRIVED_IN_PAY_MATIX = ?, " +
						"  AMT_ROUNDED_OFF          = ?, " +
						"  APPLICABLE_CELL_NO       = ?, " +
						"  REVISED_BASIC_PAY        = ?, " +
						"  REVISED_PERSONAL_PAY     = ?, " +
						"  OTHER_INFO               = ?, " +
						"  OFFICE_ORDER_DATE        = to_date(?,'dd/mm/yyyy'), " +
						"  SIGNING_OFFICE_ID        = ?, " +
						"  SIGNING_OFFICER_DESIG_ID = ?, " +
						"  RECORD_LAST_UPDATED_DATE = clock_timestamp(), " +
						"  RECORD_UPDATED_BY_USER   = ?, " +
						"  RECORD_STATUS_ID         = ?, " +
						"  OFFICE_REG_NO            = ?, " +
						" PAY_FIXATION_AS_ON        =to_date('"+PAY_FIXATION_AS_ON+"','dd/mm/yyyy') " +
						" WHERE EMPLOYEE_ID          = ?";

				    ps=connection.prepareStatement(sqls);					    
				    ps.setInt(1, desigId);
				   // ps.setString(2, postStatusId);
				    ps.setString(2, payBand);
				    ps.setString(3, gradeBand);
				    ps.setInt(4, basicE01);
				    ps.setInt(5, gradepayonly);
				    ps.setInt(6, basicPay);
				    ps.setInt(7, dearnessallo);
				    ps.setString(8, applPayMatrix);
				    ps.setInt(9, finalRevisedBasicPay );
				    ps.setInt(10, revisedPay);
                    ps.setInt(11, sugApplicableAmt);
				    ps.setInt(12, finalRevisedBasicPay);
				    ps.setInt(13, personalPay);
				    ps.setString(14, otherInfo);
				    ps.setString(15, sancDate);
				    ps.setInt(16, txtOffId);
				    ps.setString(17, desigHead);
				  //  ps.setTimestamp(18, timestamp);
				    ps.setString(18, updatedby);
				    ps.setString(19, "CR");
				    ps.setString(20, sancNo);
				    ps.setInt(21, empId);
				    ps.executeUpdate();	
				
				    xml=xml+"<flag>success</flag></response>";
				
			}
			catch (Exception e) {
				xml =xml+"<flag>failure</flag></response>";
				e.printStackTrace();
			}
			
		}
		else if(strCommand.equalsIgnoreCase("validate")){

			xml=xml+"<response><command>validate</command>";
			try{
				  String sqls="";
				  int empId   = 0;
				  int desigId = 0;
				  String payBand = null;
				  String gradeBand = null;
				  int basicE01=0;
				  int basicPay = 0;
				  int gradepayonly = 0;
				  int dearnessallo=0;
				  String applPayMatrix=null;
				  int revisedPay = 0;
				  int personalPay = 0;
				  int sugApplicableAmt =0;
				  int finalRevisedBasicPay = 0;
				  String dobIncrement = null;
				  String otherInfo = null;
				  String sancNo = null;
				  String sancDate = null;
				  String desigHead =null;
				  String PAY_FIXATION_AS_ON="";
				  String postStatusId="";
				  int txtOffId =0;
				 // Timestamp timestamp = new Timestamp(System.currentTimeMillis());
				  empId         = Integer.parseInt(request.getParameter("empId"));
				  desigId       = Integer.parseInt(request.getParameter("desigId"));
				  payBand       = request.getParameter("prePayBand");
				  gradeBand     = request.getParameter("pregradeBand");
				  basicE01      = Integer.parseInt(request.getParameter("basicE01"));
				  gradepayonly = Integer.parseInt(request.getParameter("gradepayonly"));
				  basicPay    = Integer.parseInt(request.getParameter("basisPay"));
				  dearnessallo   = Integer.parseInt(request.getParameter("dearnessallo"));
				  applPayMatrix  = request.getParameter("applPayMatrix");
				  otherInfo     = request.getParameter("otherInfo");
				  desigHead     = request.getParameter("desigHead");
				  sancNo        = request.getParameter("sancNo");
				  sancDate      = request.getParameter("sancDate");
				  personalPay   =Integer.parseInt(request.getParameter("personalPay"));
				  revisedPay  = Integer.parseInt(request.getParameter("revisedPay"));
				  sugApplicableAmt  = Integer.parseInt(request.getParameter("sugApplicableAmt"));
				  finalRevisedBasicPay  = Integer.parseInt(request.getParameter("finalRevisedBasicPay"));
				 //postStatusId =request.getParameter("postStatusId");
				  txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
				  PAY_FIXATION_AS_ON=request.getParameter("payfixDate");
				  
				sqls=" UPDATE HRM_PAY_FIXATION_7TH " +
						" SET DESIGNATON_ID         = ?, " +
						//"  POST_STATUS              = ?, " +
						"  PRE_PAY_BAND_ID          = ?, " +
						"  PRE_GRADE_PAY_ID         = ?, " +
						"  PAY_IN_PAYBAND           = ?, " +
						"  GRADE_PAY_AMT            = ?, " +
						"  BASIC_PAY                = ?, " +
						"  DA                       = ?, " +
						"  LEVEL_IN_PAY_MATRIX      = ?, " +
						"  AMT_ARRIVED_IN_PAY_MATIX = ?, " +
						"  AMT_ROUNDED_OFF          = ?, " +
						"  APPLICABLE_CELL_NO       = ?, " +
						"  REVISED_BASIC_PAY        = ?, " +
						"  REVISED_PERSONAL_PAY     = ?, " +
						"  OTHER_INFO               = ?, " +
						"  OFFICE_ORDER_DATE        = to_date(?,'dd/mm/yyyy'),  " +
						"  SIGNING_OFFICE_ID        = ?, " +
						"  SIGNING_OFFICER_DESIG_ID = ?, " +
						"  RECORD_LAST_UPDATED_DATE = clock_timestamp(), " +
						"  RECORD_UPDATED_BY_USER   = ?, " +
						"  RECORD_STATUS_ID         = ?, " +
						"  OFFICE_REG_NO            = ?, " +
						" PAY_FIXATION_AS_ON        =to_date('"+PAY_FIXATION_AS_ON+"','dd/mm/yyyy') " +
						" WHERE EMPLOYEE_ID          = ?";

				    ps=connection.prepareStatement(sqls);					    
				    ps.setInt(1, desigId);
				    //ps.setString(2, postStatusId);
				    ps.setString(2, payBand);
				    ps.setString(3, gradeBand);
				    ps.setInt(4, basicE01);
				    ps.setInt(5, gradepayonly);
				    ps.setInt(6, basicPay);
				    ps.setInt(7, dearnessallo);
				    ps.setString(8, applPayMatrix);
				    ps.setInt(9, finalRevisedBasicPay );
				    ps.setInt(10, revisedPay);
                    ps.setInt(11, sugApplicableAmt);
				    ps.setInt(12, finalRevisedBasicPay);
				    ps.setInt(13, personalPay);
				    ps.setString(14, otherInfo);
				    ps.setString(15, sancDate);
				    ps.setInt(16, txtOffId);
				    ps.setString(17, desigHead);
				    //ps.setTimestamp(18, timestamp);
				    ps.setString(18, updatedby);
				    ps.setString(19, "FR");
				    ps.setString(20, sancNo);
				    ps.setInt(21, empId);
				    ps.executeUpdate();			
				    
				    
				    
				    
				    
				    
				   /* 
				    int m_count=0;
				    int m_PayFixId=0;
				String ss="select count(*) as m_count from HRM_PAY_EMP_PAYFIX_MST_7TH where employee_id="+empId+"";
				PreparedStatement ps1=connection.prepareStatement(ss);	
				 ResultSet res1=ps1.executeQuery();
				 if(res1.next()){
					 m_count=res1.getInt("m_count");
				 }
				 
				   */
				// if(m_count==0){
				    int m_PayFixId=0;	 
				String  msql="select max(PAY_FIXATION_ID) as m_PayFixId from HRM_PAY_EMP_PAYFIX_MST_7TH";
				PreparedStatement ps2=connection.prepareStatement(msql);	
				ResultSet res2=ps2.executeQuery();
				if(res2.next()){
					  m_PayFixId=res2.getInt("m_PayFixId");
				 }
	             
				if(m_PayFixId>0){
					m_PayFixId=m_PayFixId+1;
				}else{
					m_PayFixId=1;
				}
					
					 int paycom=7;
				String sqlinsert=	"INSERT " +
						 "INTO HRM_PAY_EMP_PAYFIX_MST_7TH " +
						 "  ( " +
						 "    PAY_FIXATION_ID, " +
						 "    EMPLOYEE_ID, " +
						 "    OFFICE_ID, " +
						 "    PAY_BAND_OLD, " +
						 "    PAY_FIX_ORDER_REF_NO, " +
						 "    PAY_FIX_ORDER_REF_DATE, " +
						 "    EFFECTIVE_FROM, " +
						 "    UPDATED_BY_USER_ID, " +
						 "    UPDATED_DATE, " +
						 "    PROCESS_FLOW_ID, " +
						 "    REMARKS, " +
						 "    LEVEL_OF_PAY, " +
						 "    BASIC_PAY, " +
						 "    GRADE_PAY_ID, " +
						 "    PAY_BAND_ID, " +
						 "    APPLICABLE_PAY_COMMSN,PAY_FIX_PURPOSE_ID " +
						 "  ) " +
						 "  VALUES " +
						 "  ( " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    to_date(? ,'dd/mm/yyyy') , " +
						 "    to_date(? ,'dd/mm/yyyy') , " +
						 "    ?, " +
						 "    clock_timestamp(), " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?, " +
						 "    ?,? " +
						 "  )" ;
				
				    PreparedStatement pqs=connection.prepareStatement(sqlinsert);
				    pqs.setInt(1, m_PayFixId);
				    pqs.setInt(2, empId);
				    pqs.setInt(3,txtOffId );
				    pqs.setString(4, payBand);
				    pqs.setString(5, sancNo);
				    pqs.setString(6, sancDate);
				    pqs.setString(7, PAY_FIXATION_AS_ON);
				    pqs.setString(8, updatedby);
				    pqs.setString(9, "FR");
				    pqs.setString(10, otherInfo);
				    pqs.setString(11, applPayMatrix);
				    pqs.setInt(12, finalRevisedBasicPay);	
				    pqs.setString(13,gradeBand);
				    pqs.setString(14, payBand);
				    pqs.setInt(15, paycom);
				    pqs.setString(16, "FIX");
				    pqs.executeUpdate();	
				    
				    
				  
				    
				    
				    String inTrn="INSERT " +
				    		"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
				    		"  ( " +
				    		"    PAY_FIXATION_ID, " +
				    		"    EMPLOYEE_ID, " +
				    		"    PAY_ELEMENT_ID, " +
				    		"    PAY_ELEMENT_VALUE, " +
				    		"    OFFICE_ID, " +
				    		"    UPDATED_BY_USER_ID, " +
				    		"    UPDATED_DATE, " +
				    		"    PROCESS_FLOW_ID " +
				    		
				    		"  ) " +
				    		"  VALUES " +
				    		"  ( " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    clock_timestamp(), " +
				    		"    ? " +			    	
				    		"  ) ";

				    PreparedStatement pqs1=connection.prepareStatement(inTrn);
				    pqs1.setInt(1, m_PayFixId);
				    pqs1.setInt(2, empId);
				    pqs1.setString(3, "E01");
				    pqs1.setInt(4, finalRevisedBasicPay);
				    pqs1.setInt(5, txtOffId);
				    pqs1.setString(6, updatedby);
				    pqs1.setString(7, "FR");
				  
				    pqs1.executeUpdate();	
				    
				    
				    String inTrn1="INSERT " +
				    		"INTO HRM_PAY_EMP_PAYFIX_TRN_7TH " +
				    		"  ( " +
				    		"    PAY_FIXATION_ID, " +
				    		"    EMPLOYEE_ID, " +
				    		"    PAY_ELEMENT_ID, " +
				    		"    PAY_ELEMENT_VALUE, " +
				    		"    OFFICE_ID, " +
				    		"    UPDATED_BY_USER_ID, " +
				    		"    UPDATED_DATE, " +
				    		"    PROCESS_FLOW_ID " +
				    		
				    		"  ) " +
				    		"  VALUES " +
				    		"  ( " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    ?, " +
				    		"    clock_timestamp(), " +
				    		"    ?" +			    	
				    		"  ) ";

				    PreparedStatement pqs2=connection.prepareStatement(inTrn1);
				    pqs2.setInt(1, m_PayFixId);
				    pqs2.setInt(2, empId);
				    pqs2.setString(3, "E02");
				    pqs2.setInt(4, personalPay);
				    pqs2.setInt(5, txtOffId);
				    pqs2.setString(6, updatedby);
				    pqs2.setString(7, "FR");
				   
				    pqs2.executeUpdate();	
				
				    xml=xml+"<flag>success</flag></response>";
				
			}
			catch (Exception e) {
				xml =xml+"<flag>failure</flag></response>";
				e.printStackTrace();
			}
			
		
		}
		/*else if(strCommand.equalsIgnoreCase("Delete")){
		    	xml=xml+"<response><command>Delete</command>";
		    	try{
		    		int payLevelId=0;
		    		payLevelId   =Integer.parseInt(request.getParameter("payLevelId"));
		    		 sql="DELETE FROM HRM_PAY_LEVELS_7TH WHERE PAY_LEVEL_ID = ?";
		    		ps=connection.prepareStatement(sql);
		    		ps.setInt(1, payLevelId);
		    		ps.executeUpdate();
		    		xml=xml+"<flag>success</flag></response>";	
		    	}
		    	catch(Exception e){
		    		System.out.println("Erros is----->"+e);
		    		xml=xml+"<flag>failure</flag></response>";
		    	}
		    	
		    }*/
		else if(strCommand.equalsIgnoreCase("grade")){
			String band=request.getParameter("payband");
			xml="";
			xml = "<response><command>grade</command>";
			int cnt=0;
			try{
                ps=connection.prepareStatement("select GRADEPAY_CODE,GRADEPAY from HRM_PAY_GRADEPAY_MST where PAY_BAND_CODE=? order by GRADEPAY ");
				ps.setString(1, band);														
			    res=ps.executeQuery();
				while(res.next()){
					xml=xml+"<grade><GRADEPAY_CODE>"+res.getString("GRADEPAY_CODE")+"</GRADEPAY_CODE>";
					xml=xml+"<GRADEPAY>"+res.getInt("GRADEPAY")+"</GRADEPAY></grade>";
					cnt++;
				}
												
				if(cnt>0)
					xml=xml+"<flag>success</flag>";
				else
					xml=xml+"<flag>failure</flag>";
				    xml=xml+"</response>";
									
				}
			    catch(Exception e){
				   System.out.println("ERROR: "+e);
				}
		
		
		}
		else if(strCommand.equalsIgnoreCase("getDAPercen")){
			xml=xml+"<response><command>getDAPercen</command>";
			int fixyear=Integer.parseInt(request.getParameter("fixyear"));
			String fixmonth=request.getParameter("fixmonth");
			
			
			System.out.println(fixmonth);
			
			System.out.println(fixyear);
			
			
			if(fixyear==2016 && fixmonth.equalsIgnoreCase("01")){
				fixyear=2015;
				fixmonth="12";
			}
			else{
			//	fixyear=fixyear;
			//	fixmonth=fixmonth;
				fixyear=2023;
				fixmonth="08";
			}
			String effectiveDate="01/"+fixmonth+"/"+fixyear;
			
			System.out.println("effectiveDate--->"+effectiveDate);
			
			int da_rate=0;
			int da_sl_no=0;
        try{
        	effectiveDate="14-08-2023";
				String sql1="SELECT MAX(da_rate_slno) AS m_da_rate_slno " +
						"FROM HRM_PAY_DA_RATE_MST " +
						"WHERE date_effective_from <= to_date('"+effectiveDate+"','dd/mm/yyyy')"; 
				PreparedStatement ps1=connection.prepareStatement(sql1);
				ResultSet res1=ps1.executeQuery();
				if(res1.next()){
					
					da_sl_no=res1.getInt("m_da_rate_slno");
				}
				
				
				
				sql="select da_rate  as m_da_rate from HRM_PAY_DA_RATE_MST where da_rate_slno = "+da_sl_no+"";
				
				//sql=" select  DA_RATE from  HRM_PAY_DA_RATE_MST WHERE   to_date('"+effectiveDate+"','dd/mm/yyyy') between DATE_EFFECTIVE_FROM and DATE_EFFECTIVE_To";
				    
			    ps=connection.prepareStatement(sql);
			    res=ps.executeQuery();
			    while(res.next()){
			    	da_rate=res.getInt("m_da_rate");
			    	xml=xml+"<da_rate>"+da_rate+"</da_rate>";
			    }
			    xml=xml+"<flag>success</flag></response>";
		}
			catch(Exception e){
				
				e.printStackTrace();
				xml =xml+"<flag>failure</flag></response>";
			}
		}
		else if(strCommand.equalsIgnoreCase("getLevelPayMst")){

			xml=xml+"<response><command>getLevelPayMst</command>";
			try{
				String cmdValue=null;
				int revisedPay=0;
				revisedPay=Integer.parseInt(request.getParameter("revisedPay"));
				cmdValue=request.getParameter("cmdValue");
				int firstDigit = Integer.parseInt(Integer.toString(revisedPay).substring(0, 1));
				System.out.println("firstDigit-------->"+firstDigit);
				
				
				sql="SELECT PAY_LEVEL_ID, " +
						"  LIST_SLNO, " +
						"  PAY_FIXATION_AMT " +
						"FROM " +
						"  (SELECT PAY_LEVEL_ID, " +
						"    LIST_SLNO, " +
						"    PAY_FIXATION_AMT " +
						"  FROM HRM_PAY_MATRIX_DATA_7TH " +
						"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
						"    (SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+1 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+2 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+3 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+4 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+5 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+6 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+7 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+8 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+9 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+10 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT  >= "+revisedPay+" " +
						"    ) " +
						"  AND PAY_LEVEL_ID='"+cmdValue+"' " +
						"  ORDER BY ABS(PAY_FIXATION_AMT - "+revisedPay+") ASC " +
						"  ) as opt1 " +
						"ORDER BY PAY_FIXATION_AMT ASC "+
						"limit 10";
				
				/*sql="SELECT PAY_LEVEL_ID, " +
						"  LIST_SLNO, " +
						"  PAY_FIXATION_AMT " +
						"FROM " +
						"  (SELECT PAY_LEVEL_ID, " +
						"    LIST_SLNO, " +
						"    PAY_FIXATION_AMT " +
						"  FROM HRM_PAY_MATRIX_DATA_7TH " +
						"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
						"    (SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT ="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+1 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT <="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+2 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT <="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+3 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT <="+revisedPay+" " +
						"    UNION ALL " +
						"    SELECT PAY_LEVEL_ID, " +
						"      LIST_SLNO+4 " +
						"    FROM HRM_PAY_MATRIX_DATA_7TH " +
						"    WHERE PAY_FIXATION_AMT <="+revisedPay+" " +
						"    ) " +
						"  AND PAY_LEVEL_ID='"+cmdValue+"' " +
						"  ORDER BY ABS(PAY_FIXATION_AMT - "+revisedPay+") ASC " +
						"  ) " +
						"WHERE ROWNUM <=5 ORDER BY PAY_FIXATION_AMT ASC ";
				*/
				System.out.println("------->"+sql);
				
	
				    int cnt=0;
				    ps=connection.prepareStatement(sql);
				    res=ps.executeQuery();
				    while(res.next()){
				    	cnt++;
				    	xml=xml+"<cnt><payLevelId>"+res.getInt("PAY_LEVEL_ID")+"</payLevelId>";	
				    	xml=xml+"<payListNo>"+res.getInt("LIST_SLNO")+"</payListNo>";	
				    	xml=xml+"<payFixAmt>"+res.getInt("PAY_FIXATION_AMT")+"</payFixAmt></cnt>";	
				    }
				    
				    if(cnt == 0){
				    	
				    	
				    	
				    	/*sql="SELECT PAY_LEVEL_ID, " +
				    			"  LIST_SLNO, " +
				    			"  PAY_FIXATION_AMT " +
				    			"FROM " +
				    			"  (SELECT PAY_LEVEL_ID, " +
				    			"    LIST_SLNO, " +
				    			"    PAY_FIXATION_AMT " +
				    			"  FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
				    			"    (SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID ="+cmdValue+") " +
				    			"    UNION ALL " +
				    			"    SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO+1 " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID ="+cmdValue+")  " +
				    			"    UNION ALL " +
				    			"    SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO+2 " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID= "+cmdValue+")) " +
				    			"    ) " +
				    			"  ) " +
				    			"WHERE ROWNUM <=3 " +
				    			"ORDER BY PAY_FIXATION_AMT ASC" ;*/
				    	sql="SELECT PAY_LEVEL_ID, " +
				    			"  LIST_SLNO, " +
				    			"  PAY_FIXATION_AMT " +
				    			"FROM " +
				    			"  (SELECT PAY_LEVEL_ID, " +
				    			"    LIST_SLNO, " +
				    			"    PAY_FIXATION_AMT " +
				    			"  FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"  WHERE ( PAY_LEVEL_ID,LIST_SLNO) IN " +
				    			"    (SELECT PAY_LEVEL_ID, " +
				    			"      LIST_SLNO " +
				    			"    FROM HRM_PAY_MATRIX_DATA_7TH " +
				    			"    WHERE ( PAY_LEVEL_ID= "+cmdValue+") " +
				    			"    ) and PAY_FIXATION_AMT like '"+firstDigit+"%' " +
				    			"  ) " +
				    			"ORDER BY PAY_FIXATION_AMT ASC" ;
				    	
				    	// System.out.println("inside----->"+sql);
				    	
				    	ps=connection.prepareStatement(sql);
					    res=ps.executeQuery();
					    while(res.next()){
					    	cnt++;
					    	xml=xml+"<cnt><payLevelId>"+res.getInt("PAY_LEVEL_ID")+"</payLevelId>";	
					    	xml=xml+"<payListNo>"+res.getInt("LIST_SLNO")+"</payListNo>";	
					    	xml=xml+"<payFixAmt>"+res.getInt("PAY_FIXATION_AMT")+"</payFixAmt></cnt>";	
					    }
				    }
				    
				    xml=xml+"<flag>success</flag></response>";
			}
           catch(Exception e){
				e.printStackTrace();
				xml =xml+"<flag>failure</flag></response>";
			}
		
		}
		else if(strCommand.equalsIgnoreCase("getLevelPay")){
			xml=xml+"<response><command>getLevelPay</command>";
			try{
				int gradePay=0;
				gradePay=Integer.parseInt(request.getParameter("gradePay"));
				sql="select PAY_LEVEL_ID,PAY_LEVEL_MINIMUM,PAY_LEVEL_MAXIMUM,GRADE_PAY,PAY_BAND_ID from HRM_PAY_LEVELS_7TH where GRADE_PAY="+gradePay+"";
				 ps=connection.prepareStatement(sql);
				    res=ps.executeQuery();
				    while(res.next()){
				    	xml=xml+"<payLevelId>"+res.getInt("PAY_LEVEL_ID")+"</payLevelId>";	
				    	xml=xml+"<payLevelMin>"+res.getInt("PAY_LEVEL_MINIMUM")+"</payLevelMin>";	
				    	xml=xml+"<payLevelMax>"+res.getInt("PAY_LEVEL_MAXIMUM")+"</payLevelMax>";	
				    	xml=xml+"<payBandId>"+res.getString("PAY_BAND_ID")+"</payBandId>";
				    	System.out.println("QQQQQQQ--->"+res.getInt("PAY_LEVEL_ID"));
				    }
				    xml=xml+"<flag>success</flag></response>";
			}
           catch(Exception e){
				e.printStackTrace();
				xml =xml+"<flag>failure</flag></response>";
			}
		}
		
		else if(strCommand.equalsIgnoreCase("getEmp")){
			xml=xml+"<response><command>getEmp</command>";
			int empId=Integer.parseInt(request.getParameter("empId"));
			int count=0;
			String elidate="";
			String elidate1="";
			int elicnt=0;
			int elicnt1=0;
			int elidatecnt=0;
			elidate="01/01/2016";
			try{
				
				
				sql="SELECT COUNT(1) AS cnts " +
						"FROM hrm_emp_service_data " +
						"WHERE employee_id                 ="+empId+" " +
						"AND extract(YEAR FROM date_from) <=2015 " +
						"AND extract(MONTH FROM date_from)<=12";
				ps=connection.prepareStatement(sql);
				res=ps.executeQuery();
				if(res.next()){
					elicnt=res.getInt("cnts");
				}
				

				String ss="SELECT EMPLOYEE_ID, " +
						"  COUNT(1)                                  AS knt, " +
						"  TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS empjoindate " +
						"FROM HRM_EMP_CURRENT_POSTING " +
						"WHERE EMPLOYEE_ID  ="+empId+" " +
						"GROUP BY EMPLOYEE_ID, " +
						"  TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy')" ;
						  ps=connection.prepareStatement(ss);
				res=ps.executeQuery();
				if(res.next()){
					elicnt1=res.getInt("knt");
					elidate1=res.getString("empjoindate");
				}
				
				
				   SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			        Date date1 = sdf.parse(elidate);
			        Date date2 = sdf.parse(elidate1);
			        if (date1.compareTo(date2) >= 0) {
			        	elidatecnt=1;
			        	
			        	System.out.println("elidatecnt--->"+elidatecnt);
			        	
			        }
			        else if(date1.compareTo(date2) < 0)
			        {
			        	
			        	elidatecnt=0;
			        	System.out.println("elidatecnt else--->"+elidatecnt);
			        }
			    System.out.println("date1------>"+date1);
				System.out.println("date2------>"+date2);
				
				
				//if(elicnt==0 && )
				//if(elicnt1>0){
				
				String RECORD_STATUS_ID="";
				
				if(elicnt>0 || (elicnt==0 && elicnt1>0 && elidatecnt==1) ){
				
					elidate="01/01/2016";
					
					
				sql="select count(*) as cnt,RECORD_STATUS_ID from hrm_pay_fixation_7th where employee_id=? group by RECORD_STATUS_ID ";
				ps=connection.prepareStatement(sql);
				ps.setInt(1, empId);
				res=ps.executeQuery();
				if(res.next()){
					count=res.getInt("cnt");
					RECORD_STATUS_ID=res.getString("RECORD_STATUS_ID");
				}
				
				
				if(count > 0){
					xml=xml+"<flag>Exist</flag><RECORD_STATUS_ID>"+RECORD_STATUS_ID+"</RECORD_STATUS_ID></response>";
				}
				else{
				sql="SELECT B.Empid, " +
						"  Employee_Name " +
						"  ||' . ' " +
						"  ||Employee_Initial AS Employee_Name, " +
						"  BASIC_PAY, " +
						"  COALESCE(PAY_ELEMENT_VALUE,NULL,0,PAY_ELEMENT_VALUE) AS BASIC_E01_OLD, " +
						" hrm_pay_get_basic(B.Empid, '01-DEC-2015') as BASIC_E01, " +
						"  Designation, " +
						"  cur_desig, " +
						"  J.PAY_BAND_CODE, " +
						"  PAYBAND_ADDL, " +
						"  LTRIM(PAY_BAND) AS PAY_BAND, " +
						"  pay_bandMst, " +
						"  BASIC_PAY, " +
						"  GRADEPAY, " +
						"  gradepayMst, " +
						"  GRADE_PAY_CODEADDL, " +
						"  k.GRADEPAY_CODE, " +
						"  COALESCE(Designation,NULL,cur_desig,Designation)                   AS desig_ason_cur, " +
						"  COALESCE(PAYBAND_ADDL,NULL,J.PAY_BAND_CODE,PAYBAND_ADDL)             AS PAYBAND_ADDL_CUR, " +
						"  COALESCE(GRADE_PAY_CODEADDL,NULL,K.GRADEPAY_CODE,GRADE_PAY_CODEADDL) AS GRADE_PAY_CODEADDL_CUR, " +
						"  b.Designation_Id                                                 AS Designation_Id , " +
						"  curr_off_id , " +
						"  COALESCE(sPayFlag,NULL,'N',sPayFlag)                      AS splpayflag, " +
						"  COALESCE(EMPLOYEE_GRADE,NULL,OFFICE_GRADE,EMPLOYEE_GRADE) AS EMPLOYEE_GRADE, " +
						"  Desig " +
						" FROM " +
						"  (SELECT Employee_Id AS Empid, " +
						"    Designation_Id , " +
						"    Employee_Status_Id, " +
						"    OFFICE_GRADE, " +
						"    hrm_pay_get_control_id(office_id)         AS curr_off_id, " +
						"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
						"  FROM hrm_emp_current_posting " +
						"  WHERE Employee_Id=? " +
						"  )b " +
						" LEFT OUTER JOIN " +
						"  (SELECT Employee_Id, " +
						"    Employee_Name, " +
						"    Employee_Initial, " +
						"    Gpf_No, " +
						"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
						"  FROM Hrm_Mst_Employees " +
						"  )A " +
						" ON A.Employee_Id=B.Empid " +
						" LEFT OUTER JOIN " +
						"  (SELECT employee_id, " +
						"    DESIGNATION_ID, " +
						"    EMPLOYEE_GRADE, " +
						"    PAYBAND_ADDL, " +
						"    GRADE_PAY_CODEADDL, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH " +
						"  FROM " +
						"    (SELECT employee_id, " +
						"      PAY_PROCESS_YEAR, " +
						"      PAY_PROCESS_MONTH, " +
						"      DESIGNATION_ID, " +
						"      EMPLOYEE_GRADE, " +
						"      PAY_BAND_ID    AS PAYBAND_ADDL, " +
						"      GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
						"    FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						"    ORDER BY PAY_PROCESS_YEAR DESC, " +
						"      PAY_PROCESS_MONTH DESC " +
						"    ) as opt1 " +
						"  WHERE PAY_PROCESS_YEAR<=2015 " +
						"  AND PAY_PROCESS_MONTH <=12 " +
						"  AND employee_id        =? " +
						"  LIMIT 1 " +
						"  )H " +
						" ON A.employee_id=H.employee_id " +
						" LEFT OUTER JOIN " +
						"  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
						"  )F " +
						" ON H.DESIGNATION_ID::numeric=F.Desig " +
						" LEFT OUTER JOIN " +
						"  (SELECT Designation_Id ,Designation AS cur_desig FROM Hrm_Mst_Designations " +
						"  )G " +
						" ON b.DESIGNATION_ID=G.Designation_Id " +
						" LEFT OUTER JOIN " +
						"  (SELECT designation_id, " +
						"    Designation AS dd, " +
						"    'Y'         AS sPayFlag " +
						"  FROM HRM_SPL_PAY_DESIG_VIEW " +
						"  )sp " +
						" ON b.DESIGNATION_ID=sp.DESIGNATION_ID " +
						" LEFT OUTER JOIN " +
						"  (SELECT pay_band_code, " +
						"    TO_CHAR(start_basic,'9,99,999') " +
						"    || ' - ' " +
						"    || ltrim(TO_CHAR(end_basic,'9,99,999')) AS pay_bandMst " +
						"  FROM hrm_pay_band_mst " +
						"  ) J " +
						" ON J.pay_band_code = H.PAYBAND_ADDL " +
						" LEFT OUTER JOIN " +
						"  ( SELECT gradepay_code, gradepay AS gradepayMst FROM HRM_PAY_GRADEPAY_MST " +
						"  ) K " +
						" ON K.gradepay_code = H.GRADE_PAY_CODEADDL " +
						" LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BAND_CODE, " +
						"    PAY_BAND, " +
						"    GRADEPAY_CODE, " +
						"    GRADEPAY, " +
						"    BASIC_PAY " +
						"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						"  WHERE Employee_Id=? " +
						"  )E " +
						" ON A.employee_id=E.employee_id " +
						" LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    PAY_ELEMENT_VALUE " +
						"  FROM " +
						"    (SELECT EMPLOYEE_ID, " +
						"      SALARY_YEAR, " +
						"      SALARY_MONTH, " +
						"      MAX(PAY_ELEMENT_VALUE) AS PAY_ELEMENT_VALUE " +
						"    FROM HRM_PAY_ELIGIBLE_PAY " +
						"    GROUP BY EMPLOYEE_ID, " +
						"      SALARY_YEAR, " +
						"      SALARY_MONTH " +
						"    ORDER BY SALARY_YEAR DESC, " +
						"      salary_month DESC " +
						"    ) as opt2 " +
						"  WHERE EMPLOYEE_ID =? " +
						"  AND SALARY_YEAR  <=2015 " +
						"  AND SALARY_MONTH <=12 " +
						"  LIMIT 1 " +
						"  )Z " +
						" ON B.Empid=Z.EMPLOYEE_ID ";

				 System.out.println("sql default---->"+sql);
				
					ps=connection.prepareStatement(sql);
					ps.setInt(1, empId);
					ps.setInt(2, empId);
					ps.setInt(3, empId);
					ps.setInt(4, empId);
					res=ps.executeQuery();
				    if(res.next()){
						xml=xml+"<Office_Id>"+res.getInt("curr_off_id")+"</Office_Id>";
						xml=xml+"<employee_id>"+res.getInt("Empid")+"</employee_id>";	
						xml=xml+"<Designation_Id>"+res.getInt("Designation_Id")+"</Designation_Id>";	
						xml=xml+"<empname>"+res.getString("Employee_Name")+"</empname>";	
						xml=xml+"<splpayflag>"+res.getString("splpayflag")+"</splpayflag>";	
						xml=xml+"<Designation>"+res.getString("desig_ason_cur")+"</Designation>";	
						xml=xml+"<PAY_BAND_CODE>"+res.getString("PAYBAND_ADDL_CUR")+"</PAY_BAND_CODE>";
						xml=xml+"<PAY_BAND>"+res.getString("pay_bandMst")+"</PAY_BAND>";
						xml=xml+"<BASIC_PAY>"+res.getInt("BASIC_PAY")+"</BASIC_PAY>";
						xml=xml+"<BASIC_E01>"+res.getString("BASIC_E01")+"</BASIC_E01>";
						xml=xml+"<GRADEPAY>"+res.getString("gradepayMst")+"</GRADEPAY>";
						xml=xml+"<elidate>"+elidate+"</elidate>";
						xml=xml+"<GRADEPAY_CODE>"+res.getString("GRADE_PAY_CODEADDL_CUR")+"</GRADEPAY_CODE>";
						xml=xml+"<EMPLOYEE_GRADE>"+res.getString("EMPLOYEE_GRADE")+"</EMPLOYEE_GRADE>";
						xml=xml+"<flag>success</flag></response>";
				}
				/*else{
			           try
			           {
			        	  String s=" select Hrm_Emp_Get_board_join_date("+empId+") as joiningdate from dual";
			        	   ps=connection.prepareStatement(s);
						   res=ps.executeQuery();
						    if(res.next()){
						    	elidate=res.getString("joiningdate");
						    	xml=xml+"<elidate>"+elidate+"</elidate>";
						    }
						    xml=xml+"<flag>success</flag></response>";
			           }
			           catch(Exception es){
			        	   es.printStackTrace();
			           }
					xml = xml + "<flag>joinsuccess</flag></response>";
					xml =xml+"<flag>failure</flag></response>";
				}*/
				}
				//}
				}else{
					//System.out.println("inside else part");
					String periodfrom="";
					int minyear=0;
					int minmonth=0;
					try
					{
						/*String s="select  min(to_char(date_from,'yyyy/mm/dd'))  as mindate_Eff from hrm_emp_service_data where employee_id=  "+empId+" ";
						ps=connection.prepareStatement(s);
						res=ps.executeQuery();
						if(res.next()){
							mindate=res.getString("mindate_Eff");
						}*/
						
						/*if(!mindate.equalsIgnoreCase(" ")){
							
							
							String ss=
									"SELECT employee_id, " +
											"  MIN(extract(YEAR FROM to_date('"+mindate+"','yyyy/mm/dd')))  AS minyear, " +
											"  MIN(extract(MONTH FROM to_date('"+mindate+"','yyyy/mm/dd'))) AS minmonth " +
											"FROM hrm_emp_service_data " +
											"WHERE employee_id="+empId+" " +
											"GROUP BY employee_id" ;
							
							//System.out.println("SS----->"+ss);
							
							ps=connection.prepareStatement(ss);
							res=ps.executeQuery();
							while(res.next()){
								
								
								minyear=res.getString("minyear");
								minmonth=res.getString("minmonth")+1;
							}*/
							//System.out.println("minyear--->"+minyear);
							//System.out.println("minmonth--->"+minmonth);
							//if(!minyear.equalsIgnoreCase("") || !minmonth.equalsIgnoreCase("") ){
								
						
						

						       String subqry="SELECT EMPLOYEE_ID, " +
						    		   "  SALARY_YEAR, " +
						    		   "  SALARY_MONTH, " +
						    		   "  PAY_ELEMENT_VALUE " +
						    		   "FROM " +
						    		   "  (SELECT EMPLOYEE_ID, " +
						    		   "    SALARY_YEAR, " +
						    		   "    SALARY_MONTH, " +
						    		   "    MAX(PAY_ELEMENT_VALUE) AS PAY_ELEMENT_VALUE " +
						    		   "  FROM HRM_PAY_ELIGIBLE_PAY " +
						    		   "  GROUP BY EMPLOYEE_ID, " +
						    		   "    SALARY_YEAR, " +
						    		   "    SALARY_MONTH " +
						    		   "  ORDER BY SALARY_YEAR DESC, " +
						    		   "    salary_month DESC " +
						    		   "  ) as opt1 " +
						    		   "WHERE EMPLOYEE_ID =? " +
						    		   "LIMIT 1" ;
						            ps=connection.prepareStatement(subqry);
								    ps.setInt(1, empId);
								    res=ps.executeQuery();
									if(res.next()){
										minyear=res.getInt("SALARY_YEAR");
										minmonth=res.getInt("SALARY_MONTH");
									}
						 String mthdsc="";
						 minyear=2023;
						 minmonth=8;
						 
									try
									{
										String s="select month_desc from mst_month where month_id=?::varchar";
										ps=connection.prepareStatement(s);
										ps.setInt(1, minmonth);

										res=ps.executeQuery();
									    if(res.next()){
									    	mthdsc=res.getString("month_desc");
									    }
									}catch(Exception es){
										
									}
									
									periodfrom="01-"+mthdsc+"-"+minyear;
									try
									{
									System.out.println("sql pre pre ---->");
									
								sql="SELECT B.Empid, PAY_PROCESS_YEAR,  To_Char(PAY_PROCESS_MONTH, '09') as PAY_PROCESS_MONTH, " +
										"  Employee_Name " +
										"  ||' . ' " +
										"  ||Employee_Initial AS Employee_Name, " +
										"  BASIC_PAY, " +
										" hrm_pay_get_basic(B.Empid,'"+periodfrom+"') as BASIC_E01, " +
										"  case when PAY_ELEMENT_VALUE is NULL then 0 else PAY_ELEMENT_VALUE end AS BASIC_E01_OLD, " +
										"  Designation, " +
										"  cur_desig, " +
										"  J.PAY_BAND_CODE, " +
										"  PAYBAND_ADDL, " +
										"  LTRIM(PAY_BAND) AS PAY_BAND, " +
										"  pay_bandMst, " +
										"  BASIC_PAY, " +
										"  GRADEPAY, " +
										"  gradepayMst, " +
										"  GRADE_PAY_CODEADDL, " +
										"  K.GRADEPAY_CODE, " +
										"  case when Designation is NULL then cur_desig else Designation end AS desig_ason_cur, " +
										"  case when PAYBAND_ADDL is NULL then J.PAY_BAND_CODE else PAYBAND_ADDL end AS PAYBAND_ADDL_CUR, " +
										"  case when GRADE_PAY_CODEADDL is NULL then K.GRADEPAY_CODE else GRADE_PAY_CODEADDL end AS GRADE_PAY_CODEADDL_CUR, " +
										"  b.Designation_Id                                                 AS Designation_Id , " +
										"  curr_off_id , " +
										"  case when sPayFlag is NULL then 'N' else sPayFlag end AS splpayflag, " +
										"  case when EMPLOYEE_GRADE is NULL then OFFICE_GRADE else EMPLOYEE_GRADE end AS EMPLOYEE_GRADE, " +
										"  Desig " +
										" FROM " +
										"  (SELECT Employee_Id AS Empid, " +
										"    Designation_Id , " +
										"    Employee_Status_Id, " +
										"    OFFICE_GRADE, " +
										"    hrm_pay_get_control_id(office_id)         AS curr_off_id, " +
										"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
										"  FROM hrm_emp_current_posting " +
										"  WHERE Employee_Id=? " +
										"  )b " +
										" LEFT OUTER JOIN " +
										"  (SELECT Employee_Id, " +
										"    Employee_Name, " +
										"    Employee_Initial, " +
										"    Gpf_No, " +
										"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
										"  FROM Hrm_Mst_Employees " +
										"  )A " +
										" ON A.Employee_Id=B.Empid " +
										" LEFT OUTER JOIN " +
										" ( SELECT * " +
										" FROM " +
										"  (SELECT employee_id, " +
										"    PAY_PROCESS_YEAR, " +
										"    PAY_PROCESS_MONTH, " +
										"    DESIGNATION_ID, " +
										"    EMPLOYEE_GRADE, " +
										"    PAY_BAND_ID    AS PAYBAND_ADDL, " +
										"    GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
										"  FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
										"  WHERE employee_id=? " +
										"  ORDER BY PAY_PROCESS_YEAR ASC, " +
										"    PAY_PROCESS_MONTH ASC " +
										"  )as ff " +
										" limit 1" +
										"  )H " +
										" ON A.employee_id=H.employee_id " +
										" LEFT OUTER JOIN " +
										"  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
										"  )F " +
										" ON H.DESIGNATION_ID=F.Desig::varchar " +
										" LEFT OUTER JOIN " +
										"  (SELECT Designation_Id ,Designation AS cur_desig FROM Hrm_Mst_Designations " +
										"  )G " +
										" ON b.DESIGNATION_ID=G.Designation_Id " +
										" LEFT OUTER JOIN " +
										"  (SELECT designation_id, " +
										"    Designation AS dd, " +
										"    'Y'         AS sPayFlag " +
										"  FROM HRM_SPL_PAY_DESIG_VIEW " +
										"  )sp " +
										" ON b.DESIGNATION_ID=sp.DESIGNATION_ID " +
										" LEFT OUTER JOIN " +
										"  (SELECT pay_band_code, " +
										"    TO_CHAR(start_basic,'9,99,999') " +
										"    || ' - ' " +
										"    || ltrim(TO_CHAR(end_basic,'9,99,999')) AS pay_bandMst " +
										"  FROM hrm_pay_band_mst " +
										"  ) J " +
										" ON J.pay_band_code = H.PAYBAND_ADDL " +
										" LEFT OUTER JOIN " +
										"  ( SELECT gradepay_code, gradepay AS gradepayMst FROM HRM_PAY_GRADEPAY_MST " +
										"  ) K " +
										" ON K.gradepay_code = H.GRADE_PAY_CODEADDL " +
										" LEFT OUTER JOIN " +
										"  (SELECT EMPLOYEE_ID, " +
										"    PAY_BAND_CODE, " +
										"    PAY_BAND, " +
										"    GRADEPAY_CODE, " +
										"    GRADEPAY, " +
										"    BASIC_PAY " +
										"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
										"  WHERE Employee_Id=? " +
										"  )E " +
										" ON A.employee_id=E.employee_id " +
										" LEFT OUTER JOIN " +
										"  (SELECT EMPLOYEE_ID, " +
										"    SALARY_YEAR, " +
										"    SALARY_MONTH, " +
										"    PAY_ELEMENT_VALUE " +
										"  FROM " +
										"    (SELECT EMPLOYEE_ID, " +
										"      SALARY_YEAR, " +
										"      SALARY_MONTH, " +
										"      MAX(PAY_ELEMENT_VALUE) AS PAY_ELEMENT_VALUE " +
										"    FROM HRM_PAY_ELIGIBLE_PAY " +
										"    GROUP BY EMPLOYEE_ID, " +
										"      SALARY_YEAR, " +
										"      SALARY_MONTH " +
										"    ORDER BY SALARY_YEAR DESC, " +
										"      salary_month DESC " +
										"    )as kk " +
										"  WHERE EMPLOYEE_ID =? " +
										/*"  AND SALARY_YEAR  <="+minyear+" " +
										"  AND SALARY_MONTH <="+minmonth+" " +*/
										"  limit 1 " +
										"  )l " +
										" ON B.Empid=l.EMPLOYEE_ID ";

								System.out.println("sql test ---->"+sql);
								
									ps=connection.prepareStatement(sql);
									System.out.println("sql else ---->1");
									ps.setInt(1, empId);
									System.out.println("sql else ---->2");
									ps.setInt(2, empId);
									System.out.println("sql else ---->3");
									ps.setInt(3, empId);
									System.out.println("sql else ---->4");
									ps.setInt(4, empId);
									System.out.println("sql else ---->5-"+sql);
									res=ps.executeQuery();
									System.out.println("sql else ---->"+sql);
								    if(res.next()){
								    	System.out.println("sql else ---->pre");
								    	elidate="01"+"/"+res.getString("PAY_PROCESS_MONTH")+"/"+res.getInt("PAY_PROCESS_YEAR");
								    	
										xml=xml+"<Office_Id>"+res.getInt("curr_off_id")+"</Office_Id>";
										xml=xml+"<employee_id>"+res.getInt("Empid")+"</employee_id>";	
										xml=xml+"<Designation_Id>"+res.getInt("Designation_Id")+"</Designation_Id>";	
										xml=xml+"<empname>"+res.getString("Employee_Name")+"</empname>";	
										xml=xml+"<splpayflag>"+res.getString("splpayflag")+"</splpayflag>";	
										xml=xml+"<Designation>"+res.getString("desig_ason_cur")+"</Designation>";	
										xml=xml+"<PAY_BAND_CODE>"+res.getString("PAYBAND_ADDL_CUR")+"</PAY_BAND_CODE>";
										xml=xml+"<PAY_BAND>"+res.getString("pay_bandMst")+"</PAY_BAND>";
										xml=xml+"<BASIC_PAY>"+res.getInt("BASIC_PAY")+"</BASIC_PAY>";
										xml=xml+"<BASIC_E01>"+res.getString("BASIC_E01")+"</BASIC_E01>";
										xml=xml+"<GRADEPAY>"+res.getString("gradepayMst")+"</GRADEPAY>";
										xml=xml+"<GRADEPAY_CODE>"+res.getString("GRADE_PAY_CODEADDL_CUR")+"</GRADEPAY_CODE>";
										xml=xml+"<EMPLOYEE_GRADE>"+res.getString("EMPLOYEE_GRADE")+"</EMPLOYEE_GRADE>";
										xml=xml+"<elidate>"+elidate+"</elidate>";
										xml=xml+"<flag>success</flag></response>";
										System.out.println("sql else ---->done");
								}
									 
					}catch(Exception es){
						es.printStackTrace();
					}
								
								
							//}
							
							
							
						//}
						
					}
					catch(Exception es){
						
					}
				}
			}
			catch (Exception e) {
				xml =xml+"<flag>failure</flag></response>";
				e.printStackTrace();
			}
		}
		else if(strCommand.equalsIgnoreCase("getnewEmpDet")){

			xml=xml+"<response><command>getnewEmpDet</command>";
			int empId=Integer.parseInt(request.getParameter("empId"));
			int fixyear=Integer.parseInt(request.getParameter("fixyear"));
			int fixmonth=Integer.parseInt(request.getParameter("fixmonth"));
			/*String payfixdate=request.getParameter("dat");
			
			
			SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
			 Date dates = null;
			try {
				dates = formatter.parse(payfixdate);
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			 int fixyear= dates.getYear();
			 int fixmonth =dates.getMonth();
			System.out.println(dates);
			
*/			
			/*int fixyear=0;
			int fixmonth=0;
			 try {
				Date date1=new SimpleDateFormat("dd/mm/yyyy").parse(payfixdate);
				fixyear=date1.get
				fixmonth=date1.getMonth();
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}  */
			String mthdsc="";
			 
			try
			{
				String s="select month_desc from mst_month where month_id=?::varchar";
				ps=connection.prepareStatement(s);
				ps.setInt(1, fixmonth);

				res=ps.executeQuery();
			    if(res.next()){
			    	mthdsc=res.getString("month_desc");
			    }
			}catch(Exception es){
				
			}
			
			String peridfrom="";
			
			peridfrom="01-"+mthdsc+"-"+fixyear;
			System.out.println("peridfrom---->"+peridfrom);
			 System.out.println(fixyear);
			 System.out.println(fixmonth);
			int count=0;
			try{
				sql="select count(*) as cnt from hrm_pay_fixation_7th where employee_id=? and RECORD_STATUS_ID ='FR' ";
				ps=connection.prepareStatement(sql);
				ps.setInt(1, empId);
				res=ps.executeQuery();
				if(res.next()){
					count=res.getInt("cnt");
				}
				
				
				if(count > 0){
					xml=xml+"<flag>Exist</flag></response>";
				}
				else{
				sql="SELECT B.Empid,hrm_pay_get_basic(B.Empid,'"+peridfrom+"') as BASIC_E01, " +
						"  Employee_Name " +
						"  ||' . ' " +
						"  ||Employee_Initial AS Employee_Name, " +
						"  BASIC_PAY, " +
						"CASE WHEN PAY_ELEMENT_VALUE IS NULL THEN 0 ELSE PAY_ELEMENT_VALUE END AS BASIC_E01_OLD," +
//						"  DECODE(PAY_ELEMENT_VALUE,NULL,0,PAY_ELEMENT_VALUE) AS BASIC_E01_OLD, " +
						"  Designation, " +
						"  cur_desig, " +
						"  J.PAY_BAND_CODE, " +
						"  PAYBAND_ADDL, " +
						"  LTRIM(PAY_BAND) AS PAY_BAND, " +
						"  pay_bandMst, " +
						"  BASIC_PAY, " +
						"  GRADEPAY, " +
						"  gradepayMst, " +
						"  GRADE_PAY_CODEADDL, " +
						"  K.GRADEPAY_CODE, " +
//						"  DECODE(Designation,NULL,cur_desig,Designation)                   AS desig_ason_cur, " +
						"CASE WHEN Designation IS NULL THEN cur_desig ELSE Designation end AS desig_ason_cur,"+
//						"  DECODE(PAYBAND_ADDL,NULL,PAY_BAND_CODE,PAYBAND_ADDL)             AS PAYBAND_ADDL_CUR, " +
						"CASE WHEN PAYBAND_ADDL IS NULL THEN J.PAY_BAND_CODE ELSE PAYBAND_ADDL end AS PAYBAND_ADDL_CUR,"+
//						"  DECODE(GRADE_PAY_CODEADDL,NULL,GRADEPAY_CODE,GRADE_PAY_CODEADDL) AS GRADE_PAY_CODEADDL_CUR, " +
						"CASE WHEN GRADE_PAY_CODEADDL IS NULL THEN K.GRADEPAY_CODE ELSE GRADE_PAY_CODEADDL end AS GRADE_PAY_CODEADDL_CUR,"+
						"  b.Designation_Id                                                 AS Designation_Id , " +
						"  curr_off_id , " +
						//"  DECODE(sPayFlag,NULL,'N',sPayFlag)                      AS splpayflag, " +
						"CASE WHEN sPayFlag IS NULL THEN 'N' ELSE sPayFlag end  AS splpayflag,"+
						//"  DECODE(EMPLOYEE_GRADE,NULL,OFFICE_GRADE,EMPLOYEE_GRADE) AS EMPLOYEE_GRADE, " +
						"case when EMPLOYEE_GRADE is NULL then OFFICE_GRADE else EMPLOYEE_GRADE end  AS EMPLOYEE_GRADE,"+
						"  Desig " +
						" FROM " +
						"  (SELECT Employee_Id AS Empid, " +
						"    Designation_Id , " +
						"    Employee_Status_Id, " +
						"    OFFICE_GRADE, " +
						"    hrm_pay_get_control_id(office_id)         AS curr_off_id, " +
						"    TO_CHAR(Date_Effective_From,'dd/mm/yyyy') AS Date_Effective_From " +
						"  FROM hrm_emp_current_posting " +
						"  WHERE Employee_Id=? " +
						"  )b " +
						" LEFT OUTER JOIN " +
						"  (SELECT Employee_Id, " +
						"    Employee_Name, " +
						"    Employee_Initial, " +
						"    Gpf_No, " +
						"    TO_CHAR(Date_Of_Birth,'dd/mm/yyyy') AS Dob " +
						"  FROM Hrm_Mst_Employees " +
						"  )A " +
						" ON A.Employee_Id=B.Empid " +
						" LEFT OUTER JOIN " +
						"  (SELECT employee_id, " +
						"    DESIGNATION_ID, " +
						"    EMPLOYEE_GRADE, " +
						"    PAYBAND_ADDL, " +
						"    GRADE_PAY_CODEADDL, " +
						"    PAY_PROCESS_YEAR, " +
						"    PAY_PROCESS_MONTH " +
						"  FROM " +
						"    (SELECT employee_id, " +
						"      PAY_PROCESS_YEAR, " +
						"      PAY_PROCESS_MONTH, " +
						"      DESIGNATION_ID, " +
						"      EMPLOYEE_GRADE, " +
						"      PAY_BAND_ID    AS PAYBAND_ADDL, " +
						"      GRADE_PAY_CODE AS GRADE_PAY_CODEADDL " +
						"    FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						"    ORDER BY PAY_PROCESS_YEAR DESC, " +
						"      PAY_PROCESS_MONTH DESC " +
						"    )AS ff " +
						"  WHERE PAY_PROCESS_YEAR<="+fixyear+" " +
						"  AND PAY_PROCESS_MONTH <="+fixmonth+" " +
						"  AND employee_id        =? " +
						"  limit 1 " +
						"  )H " +
						" ON A.employee_id=H.employee_id " +
						" LEFT OUTER JOIN " +
						"  (SELECT Designation_Id AS Desig,Designation FROM Hrm_Mst_Designations " +
						"  )F " +
						" ON H.DESIGNATION_ID=F.Desig::varchar " +
						" LEFT OUTER JOIN " +
						"  (SELECT Designation_Id ,Designation AS cur_desig FROM Hrm_Mst_Designations " +
						"  )G " +
						" ON b.DESIGNATION_ID=G.Designation_Id " +
						" LEFT OUTER JOIN " +
						"  (SELECT designation_id, " +
						"    Designation AS dd, " +
						"    'Y'         AS sPayFlag " +
						"  FROM HRM_SPL_PAY_DESIG_VIEW " +
						"  )sp " +
						" ON b.DESIGNATION_ID=sp.DESIGNATION_ID " +
						" LEFT OUTER JOIN " +
						"  (SELECT pay_band_code, " +
						"    TO_CHAR(start_basic,'9,99,999') " +
						"    || ' - ' " +
						"    || ltrim(TO_CHAR(end_basic,'9,99,999')) AS pay_bandMst " +
						"  FROM hrm_pay_band_mst " +
						"  ) J " +
						" ON J.pay_band_code = H.PAYBAND_ADDL " +
						" LEFT OUTER JOIN " +
						"  ( SELECT gradepay_code, gradepay AS gradepayMst FROM HRM_PAY_GRADEPAY_MST " +
						"  ) K " +
						" ON K.gradepay_code = H.GRADE_PAY_CODEADDL " +
						" LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    PAY_BAND_CODE, " +
						"    PAY_BAND, " +
						"    GRADEPAY_CODE, " +
						"    GRADEPAY, " +
						"    BASIC_PAY " +
						"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						"  WHERE Employee_Id=? " +
						"  )E " +
						" ON A.employee_id=E.employee_id " +
						" LEFT OUTER JOIN " +
						"  (SELECT EMPLOYEE_ID, " +
						"    SALARY_YEAR, " +
						"    SALARY_MONTH, " +
						"    PAY_ELEMENT_VALUE " +
						"  FROM " +
						"    (SELECT EMPLOYEE_ID, " +
						"      SALARY_YEAR, " +
						"      SALARY_MONTH, " +
						"      MAX(PAY_ELEMENT_VALUE) AS PAY_ELEMENT_VALUE " +
						"    FROM HRM_PAY_ELIGIBLE_PAY " +
						"    GROUP BY EMPLOYEE_ID, " +
						"      SALARY_YEAR, " +
						"      SALARY_MONTH " +
						"    ORDER BY SALARY_YEAR DESC, " +
						"      salary_month DESC " +
						"    )as kk " +
						"  WHERE EMPLOYEE_ID =? " +
						"  AND SALARY_YEAR  <="+fixyear+" " +
						"  AND SALARY_MONTH <="+fixmonth+" " +
						"  LIMIT 1 " +
						"  )l " +
						" ON B.Empid=l.EMPLOYEE_ID ";

				 System.out.println(" sql---->"+sql);
				
					ps=connection.prepareStatement(sql);
					ps.setInt(1, empId);
					ps.setInt(2, empId);
					ps.setInt(3, empId);
					ps.setInt(4, empId);
					res=ps.executeQuery();
				    if(res.next()){
						xml=xml+"<Office_Id>"+res.getInt("curr_off_id")+"</Office_Id>";
						xml=xml+"<employee_id>"+res.getInt("Empid")+"</employee_id>";	
						xml=xml+"<Designation_Id>"+res.getInt("Designation_Id")+"</Designation_Id>";	
						xml=xml+"<empname>"+res.getString("Employee_Name")+"</empname>";	
						xml=xml+"<splpayflag>"+res.getString("splpayflag")+"</splpayflag>";	
						xml=xml+"<Designation>"+res.getString("desig_ason_cur")+"</Designation>";	
						xml=xml+"<PAY_BAND_CODE>"+res.getString("PAYBAND_ADDL_CUR")+"</PAY_BAND_CODE>";
						xml=xml+"<PAY_BAND>"+res.getString("pay_bandMst")+"</PAY_BAND>";
						xml=xml+"<BASIC_PAY>"+res.getInt("BASIC_PAY")+"</BASIC_PAY>";
						xml=xml+"<BASIC_E01>"+res.getString("BASIC_E01")+"</BASIC_E01>";
						xml=xml+"<GRADEPAY>"+res.getString("gradepayMst")+"</GRADEPAY>";
						xml=xml+"<GRADEPAY_CODE>"+res.getString("GRADE_PAY_CODEADDL_CUR")+"</GRADEPAY_CODE>";
						xml=xml+"<EMPLOYEE_GRADE>"+res.getString("EMPLOYEE_GRADE")+"</EMPLOYEE_GRADE>";
						xml=xml+"<flag>success</flag></response>";
				}
				else{
					xml = xml + "<flag>failure</flag></response>";
				}
				}
			}
			catch (Exception e) {
				xml =xml+"<flag>failure</flag></response>";
				e.printStackTrace();
			}
		
		}
		else if(strCommand.equalsIgnoreCase("getPayFixDetails")){
			xml=xml+"<response><command>getPayFixDetails</command>";
			int txtOffId=Integer.parseInt(request.getParameter("txtOffId"));
			try{
				 sql="SELECT A.EMPLOYEE_ID, " +
						 "  EMPNAME, " +
						 "  TO_CHAR(PAY_FIXATION_AS_ON,'dd/mm/yyyy') AS PAY_FIXATION_AS_ON, " +
						 "  A.DESIGNATON_ID, " +
						 "  DESIGNATION, " +
						 "  A.PRE_PAY_BAND_ID, " +
						 "  A.PRE_GRADE_PAY_ID, " +
						 "  A.PAY_IN_PAYBAND, " +
						 "  A.GRADE_PAY_AMT, " +
						 "  A.BASIC_PAY, " +
						 "  A.DA, " +
						 "  A.LEVEL_IN_PAY_MATRIX, " +
						 "  A.AMT_ARRIVED_IN_PAY_MATIX, " +
						 "  A.AMT_ROUNDED_OFF, " +
						 "  A.APPLICABLE_CELL_NO, " +
						 "  A.REVISED_BASIC_PAY, " +
						 "  A.REVISED_PERSONAL_PAY, " +
						 "  A.OTHER_INFO, " +
						 "  TO_CHAR(OFFICE_ORDER_DATE,'DD/MM/YYYY') AS OFFICE_ORDER_DATE, " +
						 "  A.SIGNING_OFFICE_ID, " +
						 "  A.SIGNING_OFFICER_DESIG_ID, " +
						 "  sig.singoff, " +
						 "  RECORD_STATUS_ID, " +
						 "  A.OFFICE_REG_NO, " +
						 "  DESIGNATION, " +
						 "  A.BASIC_PAY AS PRE_BASIC_PAY, " +
						 "  D.PAY_BAND_CODE, COALESCE(sPayFlag,null,'N',sPayFlag) as splpayflag, " +
						 "  GRADEPAY AS PRE_GRADEPAY, " +
						 "  GRADEPAY_CODE, " +
						 "  COALESCE(EMPLOYEE_GRADE,NULL,OFFICE_GRADE,EMPLOYEE_GRADE) AS EMPLOYEE_GRADE, " +
						 "  PAY_LEVEL_MINIMUM " +
						 "  || '-' " +
						 "  || PAY_LEVEL_MAXIMUM AS payLevelMinMax, " +
						 "  payband,remk,offregno,Offorderdr " +
						 "FROM " +
						 "  (SELECT EMPLOYEE_ID, " +
						 "    PAY_FIXATION_AS_ON, " +
						 "    DESIGNATON_ID, " +
						 "    PRE_PAY_BAND_ID, " +
						 "    PRE_GRADE_PAY_ID, " +
						 "    PAY_IN_PAYBAND, " +
						 "    GRADE_PAY_AMT, " +
						 "    BASIC_PAY, " +
						 "    DA, " +
						 "    LEVEL_IN_PAY_MATRIX, " +
						 "    AMT_ARRIVED_IN_PAY_MATIX, " +
						 "    AMT_ROUNDED_OFF, " +
						 "    APPLICABLE_CELL_NO, " +
						 "    REVISED_BASIC_PAY, " +
						 "    REVISED_PERSONAL_PAY, " +
						 "    OTHER_INFO, " +
						 "    OFFICE_ORDER_DATE, " +
						 "    SIGNING_OFFICE_ID, " +
						 "    SIGNING_OFFICER_DESIG_ID, " +
						 "    RECORD_STATUS_ID, " +
						 "    OFFICE_REG_NO " +
						 "  FROM HRM_PAY_FIXATION_7TH " +
						 "  WHERE SIGNING_OFFICE_ID="+txtOffId+" " +
						 "  )A " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT SIGNING_OFFICE_ID, " +
						 "    SIGNING_OFFICER_DESIG_ID AS singoff,OTHER_INFO as remk,coalesce(OFFICE_REG_NO,null,' ',OFFICE_REG_NO) as offregno,  to_char(OFFICE_ORDER_DATE,'dd/mm/yyyy') as Offorderdr " +
						 "  FROM HRM_PAY_FIXATION_7TH " +
						 "  WHERE SIGNING_OFFICE_ID       ="+txtOffId+" " +
						 "  AND RECORD_LAST_UPDATED_DATE IN " +
						 "    (SELECT MAX(RECORD_LAST_UPDATED_DATE) " +
						 "    FROM HRM_PAY_FIXATION_7TH " +
						 "    WHERE SIGNING_OFFICE_ID="+txtOffId+" " +
						 "    ) " +
						 "  )sig " +
						 " ON sig.SIGNING_OFFICE_ID=A.SIGNING_OFFICE_ID " +
						 " LEFT OUTER JOIN " +
						 "  (SELECT DESIGNATION_ID,DESIGNATION FROM HRM_MST_DESIGNATIONS " +
						 "  )B " +
						 " ON A.DESIGNATON_ID=B.DESIGNATION_ID " +
						 " LEFT OUTER JOIN " +
						 " (SELECT designation_id, " +
						 "  Designation AS dd, " +
						 "  'Y'         AS sPayFlag " +
						 " FROM HRM_SPL_PAY_DESIG_VIEW " +
						 " ) sp ON A.DESIGNATON_ID=sp.DESIGNATION_ID" +
						 " LEFT OUTER JOIN " +
						 "  (SELECT EMPLOYEE_ID, " +
						 "    EMPLOYEE_NAME " +
						 "    || '.' " +
						 "    || EMPLOYEE_INITIAL AS EMPNAME " +
						 "  FROM HRM_MST_EMPLOYEES " +
						 "  )C " +
						 "ON A.EMPLOYEE_ID=C.EMPLOYEE_ID " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT EMPLOYEE_ID, " +
						 "    PAY_BAND_CODE, " +
						 "    PAY_BAND, " +
						 "    GRADEPAY_CODE, " +
						 "    GRADEPAY, " +
						 "    BASIC_PAY " +
						 "  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
						 "  )D " +
						 "ON A.employee_id=D.employee_id " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT employee_id, " +
						 "    DESIGNATION_ID, " +
						 "    EMPLOYEE_GRADE " +
						 "  FROM HRM_PAY_REG_BILL_INCLSN_ADDL " +
						 "  WHERE PAY_PROCESS_YEAR=2017 " +
						 "  AND PAY_PROCESS_MONTH =9 " +
						 "  )E " +
						 "ON A.employee_id =E.employee_id " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT Employee_Id AS Empid, " +
						 "    Designation_Id , " +
						 "    Employee_Status_Id, " +
						 "    OFFICE_GRADE " +
						 "  FROM hrm_emp_current_posting " +
						 "  )F " +
						 "ON A.employee_id=F.Empid " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT PAY_LEVEL_ID, " +
						 "    PAY_LEVEL_MINIMUM, " +
						 "    PAY_LEVEL_MAXIMUM " +
						 "  FROM HRM_PAY_LEVELS_7TH " +
						 "  )G " +
						 "ON A.LEVEL_IN_PAY_MATRIX::NUMERIC=G.PAY_LEVEL_ID " +
						 "LEFT OUTER JOIN " +
						 "  (SELECT PAY_BAND_CODE, " +
						 "    START_BASIC " +
						 "    || '-' " +
						 "    || END_BASIC AS payband " +
						 "  FROM HRM_PAY_BAND_MST " +
						 "  )H " +
						 "ON A.PRE_PAY_BAND_ID=H.PAY_BAND_CODE " +
						 "ORDER BY RECORD_STATUS_ID ASC";
				 
				 System.out.println("==>"+sql);
				 
				        ps=connection.prepareStatement(sql);
				       // ps.setInt(1, txtOffId);
				        res=ps.executeQuery();
				        while(res.next()){
				        	xml=xml+"<cnt><empId>"+res.getInt("EMPLOYEE_ID")+"</empId>";
				        	xml=xml+"<payFixation>"+res.getString("PAY_FIXATION_AS_ON")+"</payFixation>";
				        	xml=xml+"<empName>"+res.getString("EMPNAME")+"</empName>";
				        	xml=xml+"<DESIGNATON_ID>"+res.getString("DESIGNATON_ID")+"</DESIGNATON_ID>";
				        	xml=xml+"<desig>"+res.getString("DESIGNATION")+"</desig>";
				        	xml=xml+"<singoff>"+res.getString("singoff")+"</singoff>";
				        	xml=xml+"<splpayflag>"+res.getString("splpayflag")+"</splpayflag>";
				        	//xml=xml+"<postStatus>"+res.getString("POST_STATUS")+"</postStatus>";
				        	xml=xml+"<prePayBand>"+res.getString("PRE_PAY_BAND_ID")+"</prePayBand>";
				        	xml=xml+"<preGradeBand>"+res.getString("PRE_GRADE_PAY_ID")+"</preGradeBand>";
				        	xml=xml+"<payInPayband>"+res.getInt("PAY_IN_PAYBAND")+"</payInPayband>";
				        	xml=xml+"<gradePayAmt>"+res.getInt("GRADE_PAY_AMT")+"</gradePayAmt>";
				        	xml=xml+"<basicPay>"+res.getInt("BASIC_PAY")+"</basicPay>";
				        	xml=xml+"<dearAllo>"+res.getInt("DA")+"</dearAllo>";
				        	xml=xml+"<levelPayMatrix>"+res.getString("LEVEL_IN_PAY_MATRIX")+"</levelPayMatrix>";
				        	xml=xml+"<amtArrived>"+res.getInt("AMT_ARRIVED_IN_PAY_MATIX")+"</amtArrived>";
				        	xml=xml+"<amtRound>"+res.getInt("AMT_ROUNDED_OFF")+"</amtRound>";
				        	xml=xml+"<appCell>"+res.getInt("APPLICABLE_CELL_NO")+"</appCell>";
				        	xml=xml+"<revisedBasicpay>"+res.getInt("REVISED_BASIC_PAY")+"</revisedBasicpay>";
				        	xml=xml+"<revisedPersonal>"+res.getInt("REVISED_PERSONAL_PAY")+"</revisedPersonal>";
				        	xml=xml+"<otherInfo>"+res.getString("OTHER_INFO")+"</otherInfo>";
				        	xml=xml+"<offOrderDate>"+res.getString("OFFICE_ORDER_DATE")+"</offOrderDate>";
				        	xml=xml+"<employeeGrade>"+res.getString("EMPLOYEE_GRADE")+"</employeeGrade>";
				        	xml=xml+"<prepaybandcode>"+res.getString("PAY_BAND_CODE")+"</prepaybandcode>";
				        	xml=xml+"<pregradecode>"+res.getString("GRADEPAY_CODE")+"</pregradecode>";
				        	xml=xml+"<recordStatusId>"+res.getString("RECORD_STATUS_ID")+"</recordStatusId>";
				        	xml=xml+"<payLevelMinMax>"+res.getString("payLevelMinMax")+"</payLevelMinMax>";
				        	xml=xml+"<payband>"+res.getString("payband")+"</payband>";
				        	
				        	
				        	xml=xml+"<remk>"+res.getString("remk")+"</remk>";
				        	xml=xml+"<offregno>"+res.getString("offregno")+"</offregno>";
				        	xml=xml+"<Offorderdr>"+res.getString("Offorderdr")+"</Offorderdr>";
				        	
				        	xml=xml+"<signOffDesig>"+res.getString("SIGNING_OFFICER_DESIG_ID")+"</signOffDesig>";
				        	xml=xml+"<offRegNo>"+res.getString("OFFICE_REG_NO")+"</offRegNo></cnt>";
				        	
				        }
				        xml=xml+"<flag>success</flag></response>";	

			}
			catch(Exception e){
				e.printStackTrace();
				xml = xml + "<flag>failure</flag></response>";
			}
		}
		

		System.out.println(xml);
		pw.write(xml);
		pw.flush();
		pw.close();
	}
  
}
