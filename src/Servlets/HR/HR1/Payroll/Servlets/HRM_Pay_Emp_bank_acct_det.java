package Servlets.HR.HR1.Payroll.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

public class HRM_Pay_Emp_bank_acct_det extends HttpServlet 
{  
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    }
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
    	 Connection connection=null;
         Statement statement=null;    
       
         ResultSet results3=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",sql; 
         String xml="";
         response.setHeader("Cache-Control","no-cache");
         HttpSession session=request.getSession(false);
         try
         {            
             if(session==null)
             {
                 System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                 response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
                return;
             }
             System.out.println(session);
                 
         }catch(Exception e)
         {
            System.out.println("Redirect Error :"+e);
         }
         try
         {
           strCommand = request.getParameter("command");      
         }
         catch(Exception e)
         {
           e.printStackTrace();
         }
       
    	try
        {
               ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
               String ConnectionString="";
               String strDriver=rs.getString("Config.DATA_BASE_DRIVER");
               String strdsn=rs.getString("Config.DSN");
               String strhostname=rs.getString("Config.HOST_NAME");
               String strportno=rs.getString("Config.PORT_NUMBER");
               String strsid=rs.getString("Config.SID");
               String strdbusername=rs.getString("Config.USER_NAME");
               String strdbpassword=rs.getString("Config.PASSWORD");
                 
//               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                Class.forName(strDriver.trim());
                connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
        }
    	catch (Exception e) {
    		if(strCommand.equalsIgnoreCase("Get"))
    		{
    			xml="Database Service not Available";
    		}
    		else
    		{
    			 xml="<response><status>success</status><value>databaseError</value></response>";
    		}
    		pw.write(xml);
    		 pw.flush();
    	       pw.close();	
    	       System.out.println("databse connection error");
		return;
		}
    	
        int count=0,bankName=0;
          String txtOffId="",emp_id="",SALARY_TYPE_CODE="",PAY_BILL_GROUP_ID="",VEHICLE_ACCT_APPLICABLE="",
          SCHEME_ACCT_APPLICABLE="",dates="",accType,payMode,dateofreq;
         long accountNo, EncaccountNo = 0;
         int empId,branchName;
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        String panNo,EncPan = null;
        String updatedby=(String)session.getAttribute("UserId");
       
        DateFormat dateFormat= new SimpleDateFormat("dd/MMM/yyyy");
        java.util.Date date= new java.util.Date();
        String dateString= dateFormat.format(date);
        java.sql.Timestamp ts=null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try {
			connection.setAutoCommit(false);
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	//	System.out.println("##########554545##Enter servlet");
        if(strCommand.equalsIgnoreCase("Add"))
        {
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		emp_id=request.getParameter("emp_id");
        		SALARY_TYPE_CODE=request.getParameter("SALARY_TYPE_CODE");
        		PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
        		VEHICLE_ACCT_APPLICABLE=request.getParameter("VEHICLE_ACCT_APPLICABLE");
        		SCHEME_ACCT_APPLICABLE=request.getParameter("SCHEME_ACCT_APPLICABLE");
        		dates=request.getParameter("date");
            	
            	PreparedStatement st = null;

		//Insert bank details
		
		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"0");   
    	branchName=Integer.parseInt(request.getParameter("branchName")!=null?request.getParameter("branchName"):"0");   
    	accType=request.getParameter("accType")!=null?request.getParameter("accType"):"";  
    	accountNo=Long.parseLong(request.getParameter("accountNo")!=null?request.getParameter("accountNo"):"0");  
    	payMode=request.getParameter("payMode")!=null?request.getParameter("payMode"):"";  
    	 dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
    	 panNo=request.getParameter("panNo");
    	 System.out.println(" Encrypting ");
  try{

	    String sql1 ="SELECT  TOOLKIT_TEST.encrypt_test(?,?) as EncAccNo,TOOLKIT_TEST.encrypt_test(?,?) as EncPan from dual";
	    ps = connection.prepareStatement(sql1);
	    ps.setLong(1, accountNo);
	    ps.setString(2, emp_id);
	    ps.setString(3, panNo);
	    ps.setString(4, emp_id);
	    ResultSet rs = ps.executeQuery();
	    if (rs.next()) {
	    	EncaccountNo=rs.getLong("EncAccNo");
	    	EncPan=rs.getString("EncPan");
	    	System.out.println("encripted -->"+EncaccountNo+"---"+EncPan);
	    	}}
	    catch (Exception e) {
	        System.out.println("Redirect Error :" + e);
	        xml=xml+"<flag>failure</flag>";
	}
  
  
	/*sql="insert into HRM_PAY_EMP_BANK_AC_MST (EMPLOYEE_ID,"+
"BANK_ID,"+
"BANK_BRANCH_ID,"     +
//"EMP_BANK_ACCOUNT_NO,"+
"ACCOUNT_TYPE,PAYMENT_MODE," +
"EFFECTIVE_FROM_DATE,"+   
"UPDATED_BY_USER_ID," +
"UPDATED_DATE," +
"PROCESS_FLOW_ID,PAN_NO)" +
			"values(?,?,?,?,?,to_date(?,'dd-MM-yyyy'),?,?,?,?)";
System.out.println("dd"+sql);
 st = connection.prepareStatement(sql);
 st.setString(1, emp_id);
st.setInt(2, bankName);
st.setInt(3, branchName);
//st.setLong(4, accountNo);
st.setString(4, accType);
st.setString(5, payMode);
st.setString(6, dateofreq);
st.setString(7, updatedby);
st.setTimestamp(8, ts);
st.setString(9, "CR");
st.setString(10,panNo);
st.executeQuery();*/
  sql="INSERT " 
+"INTO HRM_MST_EMP_ACCT_DETAILS " 
+"  ( " 
+"    EMPLOYEE_ID, " 
+"    ACCOUNT_NO, " 
+"    ENC_ACCT_NO, " 
+"    EMP_PAN, " 
+"    ENC_PAN, " 
+"    UPDATED_DATE, " 
+"    UPDATED_USER " 
+"  ) " 
+"  VALUES " 
+"  ( " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    ?, " 
+"    to_date(?,'dd-MM-yyyy'), " 
+"    ? " 
+"  )";
  st = connection.prepareStatement(sql);
  st.setString(1, emp_id);
 st.setLong(2, accountNo);
 st.setLong(3, EncaccountNo);
 st.setString(4, panNo);
 st.setString(5,EncPan );
 st.setString(6, updatedby);
 st.setTimestamp(7, ts);
 st.setString(8, "CR");
 st.executeQuery();
 
		
		 xml="<response><status>success</status><value>added</value></response>";
		 st.close();
		 connection.commit();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}
        	
        }
        if(strCommand.equalsIgnoreCase("Get"))
        {
        	try{
        	//	System.out.println("enter get");
        		txtOffId = request.getParameter("txtOffId");
        	int j=0;String elementName="";
        	Statement st = connection.createStatement();
        	PreparedStatement st1 = null;
        sql="select * from(Select Employee_Id,Salary_Type_Code,Pay_Bill_Group_Id,Case When Vehicle_Acct_Applicable='Y' Then 'Yes' Else 'No' End " +
        		"As Vehicle_Acct_Applicable,Case When Scheme_Acct_Applicable='Y' Then 'Yes' Else 'No' End As Scheme_Acct_Applicable," +
        		"To_Char(Effective_Date_From,'dd/mm/yyyy') As Effective_Date_From,PROCESS_FLOW_ID  " +
        		"From Hrm_Pay_Emp_Element_Cfg Where Office_Id='"+txtOffId+"'" +
        		")Aa " +
        		"Left Outer Join" +
        		"(Select Salary_Type_Code,Salary_Type_Desc From Hrm_Pay_Salary_Types_Mst " +
        		")Bb On Bb.Salary_Type_Code=Aa.Salary_Type_Code " +
        		"Left Outer Join " +
        		"( " +
        		"select PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC from HRM_PAY_BILL_GROUP_MST " +
        		")Cc On Cc.Pay_Bill_Group_Id=Aa.Pay_Bill_Group_Id";
        xml+="<response>";
		ResultSet result = st.executeQuery(sql);
		while (result.next()) {
			count++;
			xml+="<PROCESS_FLOW_STATUS_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_STATUS_ID>"
			+"<Employee_Id>"+result.getString("Employee_Id")+"</Employee_Id>"
			+"<Salary_Type_Desc>"+result.getString("Salary_Type_Desc")+"</Salary_Type_Desc>"
			+"<PAY_BILL_GROUP_DESC>"+result.getString("PAY_BILL_GROUP_DESC")+"</PAY_BILL_GROUP_DESC>"
			+"<Vehicle_Acct_Applicable>"+result.getString("Vehicle_Acct_Applicable")+"</Vehicle_Acct_Applicable>"
			+"<Scheme_Acct_Applicable>"+result.getString("Scheme_Acct_Applicable")+"</Scheme_Acct_Applicable>"
			+"<Effective_Date_From>"+result.getString("Effective_Date_From")+"</Effective_Date_From>";
		}
		System.out.println("j value"+j +sql);

		if (count == 0) {
			xml+="<status>Nodate</status>";
		}
		else{
		xml+="<status>sucess</status>";
		}
		xml+="</response>";
		 connection.commit();
        	}
        	catch (Exception e) {
        		 try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}

        } 
        
        if(strCommand.equalsIgnoreCase("update"))
        {System.out.println(strCommand);
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		emp_id=request.getParameter("emp_id");
        		SALARY_TYPE_CODE=request.getParameter("SALARY_TYPE_CODE");
        		PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
        		VEHICLE_ACCT_APPLICABLE=request.getParameter("VEHICLE_ACCT_APPLICABLE");
        		SCHEME_ACCT_APPLICABLE=request.getParameter("SCHEME_ACCT_APPLICABLE");
        		dates=request.getParameter("date");
            	PreparedStatement st = null;
//        sql="update Hrm_Pay_Emp_Element_Cfg set Salary_Type_Code=?,Pay_Bill_Group_Id=?,Vehicle_Acct_Applicable=?,Scheme_Acct_Applicable=?,Effective_Date_From=to_date(?,'dd/mm/yyyy'), UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where Employee_Id=?" ;
//        System.out.println(sql);
//        st = connection.prepareStatement(sql);
//		st.setString(1, SALARY_TYPE_CODE);
//		st.setString(2, PAY_BILL_GROUP_ID);
//		st.setString(3, VEHICLE_ACCT_APPLICABLE);
//		st.setString(4, SCHEME_ACCT_APPLICABLE);
//		st.setString(5, dates);
//		st.setString(6, updatedby);
//		st.setString(7, emp_id);
//		st.executeQuery();
		System.out.println("hiii");
		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"");   
      	branchName=Integer.parseInt(request.getParameter("branchName")!=null?request.getParameter("branchName"):"");   
      	accType=request.getParameter("accType")!=null?request.getParameter("accType"):"";  
      	accountNo=Long.parseLong(request.getParameter("accountNo")!=null?request.getParameter("accountNo"):"");  
     	payMode=request.getParameter("payMode")!=null?request.getParameter("payMode"):"";  
      	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
      	panNo=request.getParameter("panNo")!=null?request.getParameter("panNo"):""; 
	sql="update HRM_PAY_EMP_BANK_AC_MST set BANK_ID=?,"+
"BANK_BRANCH_ID=?,"     +
//"EMP_BANK_ACCOUNT_NO=?,"+
"ACCOUNT_TYPE=?,"+
"PAYMENT_MODE=?," +
"EFFECTIVE_FROM_DATE=to_date(?,'dd-MM-yyyy'),"+   
"UPDATED_BY_USER_ID=?," +
"UPDATED_DATE=?," +
"PROCESS_FLOW_ID=?,PAN_NO=? where EMPLOYEE_ID=?";
System.out.println(sql);
 st = connection.prepareStatement(sql);

st.setInt(1, bankName);
st.setInt(2, branchName);
//st.setLong(3, accountNo);
st.setString(3, accType);
st.setString(4, payMode);
st.setString(5, dateofreq);
st.setString(6, updatedby);
st.setTimestamp(7, ts);
st.setString(8, "MD");
st.setString(9,panNo);
 st.setString(10, emp_id);
st.executeUpdate();
		
		 xml="<response><status>success</status><value>update</value></response>";
		 connection.commit();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		 try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("delete"))
        {
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		emp_id=request.getParameter("emp_id");      
        	sql="delete from Hrm_Pay_Emp_Element_Cfg where Employee_Id='"+emp_id+"'" ;
   //     System.out.println(sql);
		Statement st = connection.createStatement();
		st.execute(sql);
		sql="delete from HRM_PAY_EMP_BANK_AC_MST where EMPLOYEE_ID='"+emp_id+"'" ;
        System.out.println(sql);
		 st = connection.createStatement();
		st.execute(sql);
		 xml="<response><status>success</status><value>delete</value></response>";
		 connection.commit();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		 try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("check"))
        {
        	try{
        		emp_id=request.getParameter("emp_id");             
        	sql="select * from Hrm_Pay_Emp_Element_Cfg where Employee_Id='"+emp_id+"'" ;
   //     System.out.println(sql);
        	ResultSet rs=null;
		Statement st = connection.createStatement();
		rs=st.executeQuery(sql);
		if(rs.next())
		{
		 xml="<response><status>success</status><value>existing</value></response>";
		}
		else{
			xml="<response><status>success</status><value>Notexisting</value>" ;
					
			/*sql="SELECT * " +
			"FROM " +
			"  (SELECT PAY_BAND_CODE AS Pay_Band_Id, " +
			"    employee_id, " +
			"    GRADEPAY AS Gradepay " +
			"  FROM HRM_PAY_EMP_BASICPAY_VIEW " +
			"  WHERE employee_id="+emp_id+" " +
			"  )mst " +
			"LEFT OUTER JOIN " +
			"  (SELECT EMPLOYEE_ID , " +
			"    BANK_ID, " +
			"    BANK_BRANCH_ID, " +
			"    EMP_BANK_ACCOUNT_NO, " +
			"    ACCOUNT_TYPE, " +
			"    PAN_NO, " +
			"    PROCESS_FLOW_ID,to_char(EFFECTIVE_FROM_DATE  ,'dd/mm/yyyy') as EFFECTIVE_FROM_DATE " +
			"  FROM HRM_PAY_EMP_BANK_AC_MST " +
			"  )pay " +
			"ON pay.employee_id = mst.employee_id " +
			"LEFT OUTER JOIN " +
			"  (SELECT BANK_BRANCH_ID,DISTRICT_CODE FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
			"  )gl " +
			"ON gl.BANK_BRANCH_ID = pay.BANK_BRANCH_ID";*/
			
			sql="SELECT * " 
					+"FROM " 
					+"  (SELECT PAY_BAND_CODE AS Pay_Band_Id, " 
					+"    employee_id, " 
					+"    GRADEPAY AS Gradepay " 
					+"  FROM HRM_PAY_EMP_BASICPAY_VIEW " 
					+"  WHERE employee_id= "+emp_id+" " 
					+"  )mst " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT EMPLOYEE_ID , " 
					+"    BANK_ID, " 
					+"    BANK_BRANCH_ID, " 
					+"    ACCOUNT_TYPE, " 
					+"    PAN_NO, " 
					+"    PROCESS_FLOW_ID, " 
					+"    TO_CHAR(EFFECTIVE_FROM_DATE ,'dd/mm/yyyy') AS EFFECTIVE_FROM_DATE " 
					+"  FROM HRM_PAY_EMP_BANK_AC_MST " 
					+"  )pay " 
					+"ON pay.employee_id = mst.employee_id " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT BANK_BRANCH_ID,DISTRICT_CODE FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " 
					+"  )gl " 
					+"ON GL.BANK_BRANCH_ID = PAY.BANK_BRANCH_ID " 
					+"LEFT OUTER JOIN " 
					+"  (SELECT ACCOUNT_NO AS EMP_BANK_ACCOUNT_NO, " 
					+"    employee_id " 
					+"  FROM HRM_MST_EMP_ACCT_DETAILS " 
					+"  )ACc " 
					+"ON acc.employee_id = mst.employee_id" ;
			rs=st.executeQuery(sql);
			if(rs.next())
			{
				xml+="<Pay_Band_Id>"+rs.getString("Pay_Band_Id")+"</Pay_Band_Id>"+
				"<Gradepay>"+rs.getString("Gradepay")+"</Gradepay>";
				xml=xml+"<BANK_ID>"+rs.getInt("BANK_ID")+"</BANK_ID>";
				xml=xml+"<BANK_BRANCH_ID>"+rs.getInt("BANK_BRANCH_ID")+"</BANK_BRANCH_ID>";
				xml=xml+"<EMP_BANK_ACCOUNT_NO>"+rs.getString("EMP_BANK_ACCOUNT_NO")+"</EMP_BANK_ACCOUNT_NO>";
				xml=xml+"<ACCOUNT_TYPE>"+rs.getString("ACCOUNT_TYPE")+"</ACCOUNT_TYPE>";
				xml=xml+"<PAN_NO>"+rs.getString("PAN_NO")+"</PAN_NO>";
				xml=xml+"<DISTRICT_CODE>"+rs.getString("DISTRICT_CODE")+"</DISTRICT_CODE>";
				xml=xml+"<EFFECTIVE_FROM_DATE>"+rs.getString("EFFECTIVE_FROM_DATE")+"</EFFECTIVE_FROM_DATE>";
				xml=xml+"<PROCESS_FLOW_ID>"+rs.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
			}
			else{
				xml+="<Pay_Band_Id>null</Pay_Band_Id>"+
				"<Gradepay>null</Gradepay>";
			}
			xml+="</response>";
		}
		 connection.commit();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		 try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}
        }
        if(strCommand.equalsIgnoreCase("validate"))
        {
        	try{
        		txtOffId = request.getParameter("txtOffId")!=null?request.getParameter("txtOffId").trim():""; 
        		txtOffId=txtOffId.replaceAll(" ", "");  
        		emp_id=request.getParameter("emp_id");
        		SALARY_TYPE_CODE=request.getParameter("SALARY_TYPE_CODE");
        		PAY_BILL_GROUP_ID=request.getParameter("PAY_BILL_GROUP_ID");
        		VEHICLE_ACCT_APPLICABLE=request.getParameter("VEHICLE_ACCT_APPLICABLE");
        		SCHEME_ACCT_APPLICABLE=request.getParameter("SCHEME_ACCT_APPLICABLE");
        		dates=request.getParameter("date");
            	PreparedStatement st = null;
        sql="update Hrm_Pay_Emp_Element_Cfg set Salary_Type_Code=?,Pay_Bill_Group_Id=?,Vehicle_Acct_Applicable=?,Scheme_Acct_Applicable=?,Effective_Date_From=to_date(?,'dd/mm/yyyy'), UPDATED_BY_USER_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where Employee_Id=?" ;
        System.out.println(sql);
        st = connection.prepareStatement(sql);
		st.setString(1, SALARY_TYPE_CODE);
		st.setString(2, PAY_BILL_GROUP_ID);
		st.setString(3, VEHICLE_ACCT_APPLICABLE);
		st.setString(4, SCHEME_ACCT_APPLICABLE);
		st.setString(5, dates);
		st.setString(6, updatedby);
		st.setString(7, emp_id);
		st.executeQuery();
		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):"");   
      	branchName=Integer.parseInt(request.getParameter("branchName")!=null?request.getParameter("branchName"):"");   
      	accType=request.getParameter("accType")!=null?request.getParameter("accType"):"";  
      	accountNo=Long.parseLong(request.getParameter("accountNo")!=null?request.getParameter("accountNo"):"");  
    	payMode=request.getParameter("payMode")!=null?request.getParameter("payMode"):"";  
      	dateofreq=request.getParameter("dateofreq")!=null?request.getParameter("dateofreq"):"";  
      	panNo=request.getParameter("panNo");
	sql="update HRM_PAY_EMP_BANK_AC_MST set BANK_ID=?,"+
"BANK_BRANCH_ID=?,"     +
"EMP_BANK_ACCOUNT_NO=?,"+
"ACCOUNT_TYPE=?,PAYMENT_MODE=?" +
"EFFECTIVE_FROM_DATE=to_date(?,'dd-MM-yyyy'),"+   
"UPDATED_BY_USER_ID=?," +
"UPDATED_DATE=?," +
"PROCESS_FLOW_ID=? PAN_NO=? where EMPLOYEE_ID=? " ;
System.out.println(sql);
 st = connection.prepareStatement(sql);

st.setInt(1, bankName);
st.setInt(2, branchName);
st.setLong(3, accountNo);
st.setString(4, accType);
st.setString(5, payMode);
st.setString(6, dateofreq);
st.setString(7, updatedby);
st.setTimestamp(8, ts);
st.setString(9, "FR");
st.setString(10, panNo);
 st.setString(11, emp_id);
st.executeUpdate();
		
		 xml="<response><status>success</status><value>validate</value></response>";
		 connection.commit();
        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		 try {
					connection.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		e.printStackTrace();
			}
        }
    if(strCommand.equalsIgnoreCase("edit"))
        {
        	try{
        		emp_id=request.getParameter("emp_id");    
        	sql="Select * From(select Employee_Id,Salary_Type_Code,Pay_Bill_Group_Id," +
        			"Vehicle_Acct_Applicable, Scheme_Acct_Applicable, " +
        			"To_Char(Effective_Date_From,'dd/mm/yyyy') As Effective_Date_From,Process_Flow_Id From Hrm_Pay_Emp_Element_Cfg Where Employee_Id='"+emp_id+"')Ss " +
        					" Left Outer Join " +
        					"(Select Employee_Id,Pay_Band_Id From Hrm_Pay_Emp_Payfix_Mst " +
        					")Aa On Ss.Employee_Id=Aa.Employee_Id " +
        					"Left Outer Join " +
        					"(Select Gradepay_Code,Gradepay,PAY_BAND_CODE From Hrm_Pay_Gradepay_Mst " +
        					")bb on bb.PAY_BAND_CODE=Pay_Band_Id" +
        					" Left Outer Join" +
        					" (" +
        					"Select Empid, Employee_Name ||' ' ||Employee_Initial AS Employee_Name,Designation From " +
        					"(Select Employee_Id As Empid,Designation_Id  From " +
        					" hrm_emp_current_posting)b " +
        					" Left Outer Join " +
        					"(Select Employee_Id,Employee_Name,Employee_Initial From Hrm_Mst_Employees)A  " +
        					" On A.Employee_Id=B.Empid " +
        					" left outer join " +
        					"(Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F " +
        					" On F.Desig=B.Designation_Id)Ddd On Ddd.Empid=Ss.Employee_Id";
       System.out.println(sql);
		Statement st = connection.createStatement();
		ResultSet result=st.executeQuery(sql);
		while(result.next())
		{
			 xml="<response><status>success</status><value>no</value><Employee_Id>"+result.getString("Employee_Id")+"</Employee_Id>" +
			 		"<Salary_Type_Code>"+result.getString("Salary_Type_Code")+"</Salary_Type_Code>" +
			 		"<Pay_Bill_Group_Id>"+result.getString("Pay_Bill_Group_Id")+"</Pay_Bill_Group_Id>" +
			 		"<Vehicle_Acct_Applicable>"+result.getString("Vehicle_Acct_Applicable")+"</Vehicle_Acct_Applicable>" +
			 		"<Scheme_Acct_Applicable>"+result.getString("Scheme_Acct_Applicable")+"</Scheme_Acct_Applicable>" +
			 		"<Effective_Date_From>"+result.getString("Effective_Date_From")+"</Effective_Date_From>" +
			 		"<Gradepay>"+result.getString("Gradepay")+"</Gradepay>" +
			 		"<Pay_Band_Id>"+result.getString("Pay_Band_Id")+"</Pay_Band_Id>" +
			 		"<Employee_Name>"+result.getString("Employee_Name")+"</Employee_Name>" +
			 		"<Designation>"+result.getString("Designation")+"</Designation>" +
			 		"<ProcessFlow>"+result.getString("PROCESS_FLOW_ID")+"</ProcessFlow>";
		}
		
		 sql="select EMPLOYEE_ID,BANK_ID,BANK_BRANCH_ID,EMP_BANK_ACCOUNT_NO,ACCOUNT_TYPE,PROCESS_FLOW_ID,PAYMENT_MODE,TO_CHAR(EFFECTIVE_FROM_DATE,'DD/MM/YYYY') as EFFECTIVE_FROM_DATE,PAN_NO" +
         " from HRM_PAY_EMP_BANK_AC_MST where EMPLOYEE_ID='"+emp_id+"'" ;
			 result = st.executeQuery(sql);


while (result.next()) {



xml=xml+"<bankName>"+result.getString("BANK_ID")+"</bankName>";
	
xml=xml+"<branchName>"+result.getString("BANK_BRANCH_ID")+"</branchName>";
xml=xml+"<accountNo>"+result.getString("EMP_BANK_ACCOUNT_NO")+"</accountNo>";
xml=xml+"<accType>"+result.getString("ACCOUNT_TYPE")+"</accType>";
xml=xml+"<payMode>"+result.getString("PAYMENT_MODE")+"</payMode>";
xml=xml+"<dateofreq>"+result.getString("EFFECTIVE_FROM_DATE")+"</dateofreq>";
xml=xml+"<PROCESS_FLOW_ID>"+result.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_ID>";
xml=xml+"<PAN_NO>"+result.getString("PAN_NO")+"</PAN_NO></response>";

}

        	}
        	catch (Exception e) {
        		xml="<response><status>failure</status></response>";
        		e.printStackTrace();
			}
        }
    else  if(strCommand.equalsIgnoreCase("branchName"))
    {

    	try{
    	 
    		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):""); 
        
    	sql="select  distinct BANK_BRANCH_ID,BANK_BRANCH_NAME from (select BANK_BRANCH_ID as bid,BANK_ID as id1," +
    			"BANK_BRANCH_NAME from HRM_PAY_GLOBAL_BANK_BRANCH_MST) a inner join (select BANK_BRANCH_ID,BANK_ID  " +
    			"from  HRM_PAY_LOCAL_BANK_BRANCH_MST  where BANK_ID='"+bankName+"' and PROCESS_FLOW_ID='FR') b " +
    					"on a.bid=b.BANK_BRANCH_ID and a.id1=b.BANK_ID order by BANK_BRANCH_NAME" ;
    System.out.println(sql);
	Statement st = connection.createStatement();
	xml=xml+"<response>";
	
	ResultSet rs=st.executeQuery(sql);
	//System.out.println( "8888"+rs.next());
	
	while(rs.next())
	{
		xml=xml+"<record>";
	//	System.out.println(sql);
	xml=xml+"<branchId>" +rs.getString("BANK_BRANCH_ID")+ "</branchId>";
	xml=xml+"<BANK_BRANCH_NAME>" +rs.getString("BANK_BRANCH_NAME")+ "</BANK_BRANCH_NAME>";
	xml=xml+"</record>";
	}
		
		xml=xml+"</response>";
    	}
    	catch (Exception e) {
    		xml=xml+"<response><status>failure</status></response>";
    		e.printStackTrace();
		}
    	
    }
    else  if(strCommand.equalsIgnoreCase("district"))
    {

    	try{
    	 
    		bankName=Integer.parseInt(request.getParameter("bankName")!=null?request.getParameter("bankName"):""); 
        
    	sql="SELECT distinct DISTRICT_CODE,DISTRICT_NAME FROM (SELECT DISTRICT_CODE FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST " +
    			"WHERE BANK_ID='"+bankName+"') A " +
    			"LEFT OUTER JOIN (SELECT DISTRICT_NAME ,DISTRICT_CODE as code FROM COM_MST_DISTRICTS) B ON a.DISTRICT_CODE=b.code" ;
    System.out.println(sql);
	Statement st = connection.createStatement();
	xml=xml+"<response>";
	
	ResultSet rs=st.executeQuery(sql);
	//System.out.println( "8888"+rs.next());
	
	while(rs.next())
	{
		xml=xml+"<record>";
	//	System.out.println(sql);
	xml=xml+"<branchId>" +rs.getString("DISTRICT_CODE")+ "</branchId>";
	xml=xml+"<BANK_BRANCH_NAME>" +rs.getString("DISTRICT_NAME")+ "</BANK_BRANCH_NAME>";
	xml=xml+"</record>";
	}
		
		xml=xml+"</response>";
    	}
    	catch (Exception e) {
    		xml=xml+"<response><status>failure</status></response>";
    		e.printStackTrace();
		}
    	
    }
    
        System.out.println(xml);
        pw.write(xml);
        pw.flush();
        pw.close();  
    }
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException
    {
   	 Connection connection=null;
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
//         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
         ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

         Class.forName(strDriver.trim());
         connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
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
             String output="",txtOffId="";                
             try {
                 output=request.getParameter("output");
                 txtOffId=request.getParameter("txtOffId");
             }                
             catch(Exception e) {
                 System.out.println("Exception in assigning..."+e);
             }
             try{
         		Map parameters = new HashMap();
         		String s = "",MyQry="";
         		MyQry="SELECT * FROM (SELECT ddd.Empid,ddd.Employee_Name,ddd.Designation,ddd.Office_Id,ss.Salary_Type_Code,ss.Pay_Bill_Group_Id,ss.Vehicle_Acct_Applicable," +
         				"    ss.Scheme_Acct_Applicable,ss.Effective_Date_From ,ss.Process_Flow_Id,aa.Pay_Band_Id,bb.Gradepay,bb.Gradepay_Code,bb.Salary_Type_Desc," +
         				"    cc.PAY_BILL_GROUP_DESC  FROM (SELECT Empid, Employee_Name ||' '||Employee_Initial AS Employee_Name, Designation, Office_Id" +
         				"    From (Select Employee_Id As Empid, Designation_Id, Office_Id From Hrm_Emp_Current_Posting Where Office_Id="+txtOffId+" )B  Left Outer Join (Select Employee_Id,Employee_Name,Employee_Initial From Hrm_Mst_Employees)A On A.Employee_Id=B.Empid" +
         						" Left Outer Join (Select Designation_Id As Desig,Designation From Hrm_Mst_Designations)F On F.Desig=B.Designation_Id )Ddd" +
         						" INNER JOIN  (SELECT Employee_Id, Salary_Type_Code, Pay_Bill_Group_Id,  CASE WHEN Vehicle_Acct_Applicable='Y' THEN 'Yes'" +
         						" ELSE 'No'  END AS Vehicle_Acct_Applicable, Case   When Scheme_Acct_Applicable='Y'  Then 'Yes'  Else 'No'  End  As Scheme_Acct_Applicable, To_Char(Effective_Date_From,'dd/mm/yyyy') As Effective_Date_From, " +
         						"Process_Flow_Id FROM Hrm_Pay_Emp_Element_Cfg )Ss ON Ddd.Empid=Ss.Employee_Id LEFT OUTER JOIN (SELECT Employee_Id,Pay_Band_Id FROM Hrm_Pay_Emp_Payfix_Mst" +
         						")Aa ON Ss.Employee_Id=Aa.Employee_Id LEFT OUTER JOIN (SELECT Gradepay_Code,Gradepay,PAY_BAND_CODE FROM Hrm_Pay_Gradepay_Mst)Bb ON PAY_BAND_CODE=Aa.Pay_Band_Id LEFT OUTER JOIN (SELECT Salary_Type_Code,Salary_Type_Desc FROM Hrm_Pay_Salary_Types_Mst" +
         						")Bb  ON Bb.Salary_Type_Code=Ss.Salary_Type_Code LEFT OUTER JOIN ( SELECT PAY_BILL_GROUP_ID,PAY_BILL_GROUP_DESC FROM HRM_PAY_BILL_GROUP_MST " +
         						")Cc On Cc.Pay_Bill_Group_Id =Ss.Pay_Bill_Group_Id ) bbb LEFT OUTER JOIN (SELECT EMPLOYEE_ID, BANK_NAME, BANK_BRANCH_NAME, " +
         						"Emp_Bank_Account_No, Account_Type, Payment_Mode, Effective_From_Date From (Select Employee_Id, Bank_Id, Bank_Branch_Id, " +
         						"Emp_Bank_Account_No, Account_Type, Payment_Mode, To_Char(Effective_From_Date,'dd/mm/yyyy') As Effective_From_Date From Hrm_Pay_Emp_Bank_Ac_Mst Order By Employee_Id ) a LEFT OUTER JOIN (SELECT BANK_ID AS bid,BANK_NAME FROM HRM_PAY_GLOBAL_BANK_MST ) d ON d.bid=a.BANK_ID LEFT OUTER JOIN    (SELECT BANK_BRANCH_NAME," +
         						" BANK_BRANCH_ID AS br_id, BANK_ID FROM HRM_PAY_GLOBAL_BANK_BRANCH_MST ) f On F.Br_Id   =A.Bank_Branch_Id And F.Bank_Id=A.Bank_Id )aaa ON aaa.EMPLOYEE_ID=bbb.Empid ";
         		s=request.getRealPath("/Reports/HRM_Pay_Emp_Element_Cfg.jrxml");
         		output=request.getParameter("output");
         	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
            System.out.println(MyQry);
         	JRDesignQuery query=new JRDesignQuery();
         	query.setText(MyQry);
         	jasperDesign.setQuery(query);
         	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
         	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
         	if(output.equalsIgnoreCase("pdf"))
         	{
         	OutputStream os=response.getOutputStream();
         	response.setContentType("application/pdf");
         	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Element_Cfg.pdf\"");
         	os.write(JasperManager.printReportToPdf(jasperPrint));
         	os.close();
         	}
         	else if(output.equalsIgnoreCase("excel"))
         	{
         		response.setContentType("application/vnd.ms-excel");
         		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Element_Cfg.xls\"");
         		OutputStream os=response.getOutputStream();
         			JRXlsExporter exporterXLS = new JRXlsExporter(); 
         			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
         			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
         			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
         			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
         			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
         			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
         			exporterXLS.exportReport();
         		    byte[] buf=bout.toByteArray();
         		    os.write(buf);
         			os.close();
         		}
         	else if(output.equalsIgnoreCase("html"))
         	{
         		/*response.setContentType("text/html");
         		response.setHeader ("Content-Disposition", "attachment;filename=\"ViewBalance.html\"");
                 JRHtmlExporter exporter = new JRHtmlExporter();
                 
                 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
                 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
                 exporter.exportReport();
         		    byte[] buf=bout.toByteArray();
         		    os.write(buf);
               //  byte[] buf=bout.getBytes();
         	//	os.write(buf);
         		//os.write(JasperManager.p(jasperPrint)); */
         		 response.setContentType("text/html");
         		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Emp_Element_Cfg.html\"");
         		 PrintWriter out = response.getWriter();
         		 JRHtmlExporter exporter = new JRHtmlExporter();
         		 // File f=new File(getServletContext().getRealPath("/WEB-INF/Report/"));
         		 //  exporter.setParameter(JRHtmlExporterParameter.IS_OUTPUT_IMAGES_TO_DIR,true);
         		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR_NAME,getServletContext().getRealPath("/WEB-INF/Report/"));
         		 //  exporter.setParameter(JRHtmlExporterParameter.IMAGES_DIR,f);
         		 exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
         		 exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
         		 exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, out);
         		 exporter.exportReport();
         		  out.flush();
         		 out.close();
         		}
         	}
         	catch(Exception e)
         	{
         		e.printStackTrace();
         	}
}
}
