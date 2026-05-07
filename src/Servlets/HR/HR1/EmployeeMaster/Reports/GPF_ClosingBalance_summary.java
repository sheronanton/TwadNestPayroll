package Servlets.HR.HR1.EmployeeMaster.Reports;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

import Servlets.Security.classes.UserProfile;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;

//import com.sun.xml.internal.messaging.saaj.util.ByteOutputStream;

/**
 * Servlet implementation class ViewBalanceReport
 */
public class GPF_ClosingBalance_summary extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_ClosingBalance_summary() {
        super();
        // TODO Auto-generated constructor stub
    }
    private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
    	   Connection con=null;
    	   int empid=0,office_id=0;
    	   String level="",var="";
    	
    	    ResultSet rs=null;
    	    PreparedStatement ps=null;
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
//                                    ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                    ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                    Class.forName(strDriver.trim());
                                    con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                   }
                   catch(Exception e)
                       {
                          System.out.println("Exception in openeing connection :"+e); 
                          //sendMessage(response,"probably Failed to Establish connection to the database server.. due to "+e,"ok");   
                          
                       }

                           try
                                   {
                                       HttpSession session=request.getSession(false);
                                       UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
                              	      
                                  	    System.out.println("user id::"+empProfile.getEmployeeId());
                                  	    empid=empProfile.getEmployeeId();
                                       if(session==null)
                                       {
                                           System.out.println(request.getContextPath()+"/index.jsp");
                                           response.sendRedirect(request.getContextPath()+"/index.jsp");

                                       }
                                       System.out.println(session);

                                   }catch(Exception e)
                                   {
                                   System.out.println("Redirect Error :"+e);
                                   }
        
        String fin_year=request.getParameter("fin_year");
      //  String fin_year1=fin_year.substring(0,4);
      //  String fin_year2=fin_year.substring(5);
      //  System.out.println(fin_year1+fin_year2);
       
       String type=request.getParameter("type");
    	//   String validated=request.getParameter("validated");
        
        String output=request.getParameter("optoutputtype");


        System.out.println("fin_year-----------------="+fin_year); 
        System.out.println("type-----------------="+type); 
    	try
    	{

    		Map parameters = new HashMap();
    		String s = "";
    		String t1 = fin_year;
    		String t2 = type;
    		 System.out.println("t1-----------------="+t1); 
    	        System.out.println("t2-----------------="+t2);   
    	//Map parameters = new HashMap();
    	//parameters.put("Title", "The Cat Report");

    	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");

    	String MyQry="";
    	
    	if(type.equalsIgnoreCase("ImpReg"))
    	{ 
    		parameters.put("Title",t1);
    		parameters.put("type", t2);
    		MyQry="SELECT Gpf.Gpf_No, " +
    		"  E.Employee_Name, " +
    		"  C.Office_Id, " +
    		"  C.Office_Name, " +
    		"  C.Designation, " +
    		"  Trans_Type, " +
    		"  coalesce(Gpf.Impreg,0) AS Ob, " +
    		"  CASE " +
    		"    WHEN Trans_Type='CR' " +
    		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)+(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.cr_imp_amt,0)) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Cr_Imp_Amt , " +
    		"  CASE " +
    		"    WHEN Trans_Type='DB' " +
    		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)-(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.db_imp_amt,0)) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Db_Imp_Amt , " +
    		"  CASE " +
    		"    WHEN Trans_Type='CR' " +
    		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)+(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.cr_imp_amt,0)) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    WHEN Trans_Type='DB' " +
    		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)-(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.db_imp_amt,0)) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Outpuut " +
    		"FROM " +
    		"  (SELECT Gpf_No, " +
    		"    Opening_Balance AS Impreg " +
    		"  FROM HRM_GPF_IMPOUND_OB " +
    		"  WHERE Financial_Year='"+fin_year+"' " +
    		"  AND IMPOUND_TYPE_ID ='ImpReg' " +
    		"  )Gpf " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Emp.Gpf_No, " +
    		"    Emp.Employee_Id, " +
    		"    Emp.Employee_Name " +
    		"    ||' ' " +
    		"    ||Emp.Employee_Initial AS Employee_Name " +
    		"  FROM Hrm_Mst_Employees Emp " +
    		"  )E " +
    		"ON E.Gpf_No=Gpf.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  ( SELECT Employee_Id,Office_Id,Designation_Id FROM Hrm_Emp_Current_Posting " +
    		"  )Cp " +
    		"ON E.Employee_Id=Cp.Employee_Id " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Oo.Office_Id, " +
    		"    Oo.Office_Name, " +
    		"    D.Designation_Id, " +
    		"    D.Designation " +
    		"  FROM Com_Mst_Offices Oo, " +
    		"    Hrm_Mst_Designations D " +
    		"  )C " +
    		"ON C.Office_Id      =Cp.Office_Id " +
    		"AND C.Designation_Id=Cp.Designation_Id " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Gpf_No, " +
    		"    SUM(Sub_Amount+Arr_Amount+Ref_Amount) AS Sum1 " +
    		"  FROM Hrm_Gpf_Subscriptionnew_Temp " +
    		"  GROUP BY Gpf_No " +
    		"  )S " +
    		"ON S.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Gpf_No, " +
    		"    SUM(Withdrwal_Amount) AS Sum2 " +
    		"  FROM Hrm_Gpf_Withdrawalnew_Temp " +
    		"  GROUP BY Gpf_No " +
    		"  )Wdraw " +
    		"ON Wdraw.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
    		"    Journal_Ref_No, " +
    		"    coalesce(Ms_Amount,0)   AS Ms_Amount, " +
    		"    coalesce(Ms_Interest,0) AS Ms_Interest, " +
    		"    Trans_Type, " +
    		"    Serial_No, " +
    		"    Gpf_No " +
    		"  FROM " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      SUM(Amount) AS Ms_Amount, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    FROM Hrm_Gpf_Missing_Cr_Db_Con " +
    		"    WHERE Interest_Calculated_Status='Y' " +
    		"    AND CATEGORY                    ='ImpReg' " +
    		"    GROUP BY Ho_Jrnl_Mst_Id, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    )A " +
    		"  LEFT OUTER JOIN " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      Journal_Ref_No , " +
    		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
    		"    FROM Hrm_Gpf_Missing_Cr_Db_Mst " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    )B " +
    		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
    		"  INNER JOIN " +
    		"    (SELECT SUM(Interest_Value) AS Ms_Interest, " +
    		"      Serial_No , " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    FROM Hrm_Gpf_Missing_Interest " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    AND FIN_YEAR                ='"+fin_year+"' " +
    		"    GROUP BY Serial_No, " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    ) C " +
    		"  ON C.Serial_No        =A.Serial_No " +
    		"  )Ms_It ON Ms_It.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
    		"    Journal_Ref_No, " +
    		"    coalesce(Ex_Amount,0)   AS Ex_Amount, " +
    		"    coalesce(Ex_Interest,0) AS Ex_Interest, " +
    		"    Trans_Type, " +
    		"    Serial_No, " +
    		"    Gpf_No " +
    		"  FROM " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
    		"      ||'/' " +
    		"      ||Rel_Year)  AS Rel_Mm_Yyyy, " +
    		"      SUM( Amount) AS Ex_Amount, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    FROM Hrm_Gpf_Excess_Cr_Db_Con " +
    		"    WHERE Interest_Calculated_Status='Y' " +
    		"    AND CATEGORY                    ='ImpReg' " +
    		"    GROUP BY Ho_Jrnl_Mst_Id, " +
    		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
    		"      ||'/' " +
    		"      ||Rel_Year), " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    )A " +
    		"  LEFT OUTER JOIN " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      Journal_Ref_No , " +
    		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
    		"    FROM Hrm_Gpf_Excess_Cr_Db_Mst " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    )B " +
    		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
    		"  INNER JOIN " +
    		"    (SELECT SUM(Interest_Value) AS Ex_Interest, " +
    		"      Serial_No , " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    FROM Hrm_Gpf_Excess_Interest " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    AND FIN_YEAR                ='"+fin_year+"' " +
    		"    GROUP BY Serial_No, " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    ) C " +
    		"  ON C.Serial_No        =A.Serial_No " +
    		"  )Ex_It ON Ex_It.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT gpf_no AS imp_gpf, " +
    		"    CASE " +
    		"      WHEN (type_trans='CR') " +
    		"      THEN imp_amt " +
    		"    END AS cr_imp_amt, " +
    		"    CASE " +
    		"      WHEN (type_trans='DB') " +
    		"      THEN imp_amt " +
    		"    END AS db_imp_amt " +
    		"  FROM " +
    		"    (SELECT SUM(impound_amount) AS imp_amt, " +
    		"      gpf_no, " +
    		"      type_trans " +
    		"    FROM hrm_gpf_impound_disbnew " +
    		"    WHERE impound_type='ImpReg' " +
    		"    AND fin_year      ='"+fin_year+"' " +
    		"    GROUP BY gpf_no, " +
    		"      type_trans " +
    		"    ) " +
    		"  )Imp " +
    		"ON imp.imp_gpf=gpf.gpf_no  ORDER BY c.office_id ";

    	s=request.getRealPath("/Reports/Closing_balance_regular.jrxml");//Closing_balance_impoud.jrxml
    	}
    		else if(type.equalsIgnoreCase("Imp2003"))
        	{ 
        		parameters.put("Title",t1);
        		parameters.put("type", t2);
            		MyQry="SELECT Gpf.Gpf_No, " +
        		"  E.Employee_Name, " +
        		"  C.Office_Id, " +
        		"  C.Office_Name, " +
        		"  C.Designation, " +
        		"  Trans_Type, " +
        		"  coalesce(Gpf.Impreg,0) AS Ob, " +
        		"  CASE " +
        		"    WHEN Trans_Type='CR' " +
        		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)+(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.cr_imp_amt,0)) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
        		"    ELSE coalesce(0,0) " +
        		"  END AS Cr_Imp_Amt , " +
        		"  CASE " +
        		"    WHEN Trans_Type='DB' " +
        		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)-(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.db_imp_amt,0)) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
        		"    ELSE coalesce(0,0) " +
        		"  END AS Db_Imp_Amt , " +
        		"  CASE " +
        		"    WHEN Trans_Type='CR' " +
        		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)+(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.cr_imp_amt,0)) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
        		"    WHEN Trans_Type='DB' " +
        		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)-(coalesce(Ms_It.Ms_Amount,0)+coalesce(imp.db_imp_amt,0)) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
        		"    ELSE coalesce(0,0) " +
        		"  END AS Outpuut " +
        		"FROM " +
        		"  (SELECT Gpf_No, " +
        		"    Opening_Balance AS Impreg " +
        		"  FROM HRM_GPF_IMPOUND_OB " +
        		"  WHERE Financial_Year='"+fin_year+"' " +
        		"  AND IMPOUND_TYPE_ID ='Imp2003' " +
        		"  )Gpf " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT Emp.Gpf_No, " +
        		"    Emp.Employee_Id, " +
        		"    Emp.Employee_Name " +
        		"    ||' ' " +
        		"    ||Emp.Employee_Initial AS Employee_Name " +
        		"  FROM Hrm_Mst_Employees Emp " +
        		"  )E " +
        		"ON E.Gpf_No=Gpf.Gpf_No " +
        		"LEFT OUTER JOIN " +
        		"  ( SELECT Employee_Id,Office_Id,Designation_Id FROM Hrm_Emp_Current_Posting " +
        		"  )Cp " +
        		"ON E.Employee_Id=Cp.Employee_Id " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT Oo.Office_Id, " +
        		"    Oo.Office_Name, " +
        		"    D.Designation_Id, " +
        		"    D.Designation " +
        		"  FROM Com_Mst_Offices Oo, " +
        		"    Hrm_Mst_Designations D " +
        		"  )C " +
        		"ON C.Office_Id      =Cp.Office_Id " +
        		"AND C.Designation_Id=Cp.Designation_Id " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT Gpf_No, " +
        		"    SUM(Sub_Amount+Arr_Amount+Ref_Amount) AS Sum1 " +
        		"  FROM Hrm_Gpf_Subscriptionnew_Temp " +
        		"  GROUP BY Gpf_No " +
        		"  )S " +
        		"ON S.Gpf_No=E.Gpf_No " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT Gpf_No, " +
        		"    SUM(Withdrwal_Amount) AS Sum2 " +
        		"  FROM Hrm_Gpf_Withdrawalnew_Temp " +
        		"  GROUP BY Gpf_No " +
        		"  )Wdraw " +
        		"ON Wdraw.Gpf_No=E.Gpf_No " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
        		"    Journal_Ref_No, " +
        		"    coalesce(Ms_Amount,0)   AS Ms_Amount, " +
        		"    coalesce(Ms_Interest,0) AS Ms_Interest, " +
        		"    Trans_Type, " +
        		"    Serial_No, " +
        		"    Gpf_No " +
        		"  FROM " +
        		"    (SELECT Ho_Jrnl_Mst_Id, " +
        		"      SUM(Amount) AS Ms_Amount, " +
        		"      Trans_Type, " +
        		"      Category, " +
        		"      Serial_No, " +
        		"      Gpf_No, " +
        		"      Slip_Print_Under " +
        		"    FROM Hrm_Gpf_Missing_Cr_Db_Con " +
        		"    WHERE Interest_Calculated_Status='Y' " +
        		"    AND CATEGORY                    ='Imp2003' " +
        		"    GROUP BY Ho_Jrnl_Mst_Id, " +
        		"      Trans_Type, " +
        		"      Category, " +
        		"      Serial_No, " +
        		"      Gpf_No, " +
        		"      Slip_Print_Under " +
        		"    )A " +
        		"  LEFT OUTER JOIN " +
        		"    (SELECT Ho_Jrnl_Mst_Id, " +
        		"      Journal_Ref_No , " +
        		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
        		"    FROM Hrm_Gpf_Missing_Cr_Db_Mst " +
        		"    WHERE Process_Flow_Status_Id='FR' " +
        		"    )B " +
        		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
        		"  INNER JOIN " +
        		"    (SELECT SUM(Interest_Value) AS Ms_Interest, " +
        		"      Serial_No , " +
        		"      Category, " +
        		"      Gpf_No " +
        		"    FROM Hrm_Gpf_Missing_Interest " +
        		"    WHERE Process_Flow_Status_Id='FR' " +
        		"    AND FIN_YEAR                ='"+fin_year+"' " +
        		"    GROUP BY Serial_No, " +
        		"      Category, " +
        		"      Gpf_No " +
        		"    ) C " +
        		"  ON C.Serial_No        =A.Serial_No " +
        		"  )Ms_It ON Ms_It.Gpf_No=E.Gpf_No " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
        		"    Journal_Ref_No, " +
        		"    coalesce(Ex_Amount,0)   AS Ex_Amount, " +
        		"    coalesce(Ex_Interest,0) AS Ex_Interest, " +
        		"    Trans_Type, " +
        		"    Serial_No, " +
        		"    Gpf_No " +
        		"  FROM " +
        		"    (SELECT Ho_Jrnl_Mst_Id, " +
        		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
        		"      ||'/' " +
        		"      ||Rel_Year)  AS Rel_Mm_Yyyy, " +
        		"      SUM( Amount) AS Ex_Amount, " +
        		"      Trans_Type, " +
        		"      Category, " +
        		"      Serial_No, " +
        		"      Gpf_No, " +
        		"      Slip_Print_Under " +
        		"    FROM Hrm_Gpf_Excess_Cr_Db_Con " +
        		"    WHERE Interest_Calculated_Status='Y' " +
        		"    AND CATEGORY                    ='Imp2003' " +
        		"    GROUP BY Ho_Jrnl_Mst_Id, " +
        		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
        		"      ||'/' " +
        		"      ||Rel_Year), " +
        		"      Trans_Type, " +
        		"      Category, " +
        		"      Serial_No, " +
        		"      Gpf_No, " +
        		"      Slip_Print_Under " +
        		"    )A " +
        		"  LEFT OUTER JOIN " +
        		"    (SELECT Ho_Jrnl_Mst_Id, " +
        		"      Journal_Ref_No , " +
        		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
        		"    FROM Hrm_Gpf_Excess_Cr_Db_Mst " +
        		"    WHERE Process_Flow_Status_Id='FR' " +
        		"    )B " +
        		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
        		"  INNER JOIN " +
        		"    (SELECT SUM(Interest_Value) AS Ex_Interest, " +
        		"      Serial_No , " +
        		"      Category, " +
        		"      Gpf_No " +
        		"    FROM Hrm_Gpf_Excess_Interest " +
        		"    WHERE Process_Flow_Status_Id='FR' " +
        		"    AND FIN_YEAR                ='"+fin_year+"' " +
        		"    GROUP BY Serial_No, " +
        		"      Category, " +
        		"      Gpf_No " +
        		"    ) C " +
        		"  ON C.Serial_No        =A.Serial_No " +
        		"  )Ex_It ON Ex_It.Gpf_No=E.Gpf_No " +
        		"LEFT OUTER JOIN " +
        		"  (SELECT gpf_no AS imp_gpf, " +
        		"    CASE " +
        		"      WHEN (type_trans='CR') " +
        		"      THEN imp_amt " +
        		"    END AS cr_imp_amt, " +
        		"    CASE " +
        		"      WHEN (type_trans='DB') " +
        		"      THEN imp_amt " +
        		"    END AS db_imp_amt " +
        		"  FROM " +
        		"    (SELECT SUM(impound_amount) AS imp_amt, " +
        		"      gpf_no, " +
        		"      type_trans " +
        		"    FROM hrm_gpf_impound_disbnew " +
        		"    WHERE impound_type='Imp2003' " +
        		"    AND fin_year      ='"+fin_year+"' " +
        		"    GROUP BY gpf_no, " +
        		"      type_trans " +
        		"    ) " +
        		"  )Imp " +
        		"ON imp.imp_gpf=gpf.gpf_no  ORDER BY c.office_id ";

        	s=request.getRealPath("/Reports/Closing_balance_regular.jrxml");//Closing_balance_impoud.jrxml
        	
    	}
    	else if(type.equalsIgnoreCase("Regular"))
    	{ 
    		parameters.put("Title",t1);
    		parameters.put("type", t2);
     		MyQry=
    	
    		"SELECT Gpf.Gpf_No, " +
    		"  E.Employee_Name, " +
    		"  C.Office_Id, " +
    		"  C.Office_Name, " +
    		"  C.Designation, " +
    		"  Trans_Type, " +
    		"  coalesce(Gpf.Impreg,0) AS Ob, " +
    		"  CASE " +
    		"    WHEN Trans_Type='CR' " +
    		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)+coalesce(Ms_It.Ms_Amount,0) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Cr_Imp_Amt , " +
    		"  CASE " +
    		"    WHEN Trans_Type='DB' " +
    		"    THEN coalesce(Sum1,0)-coalesce(Sum2,0)-coalesce(Ms_It.Ms_Amount,0) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Db_Imp_Amt , " +
    		"  CASE " +
    		"    WHEN Trans_Type='CR' " +
    		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)+coalesce(Ms_It.Ms_Amount,0) +coalesce(Ms_It.Ms_Interest,0)-coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    WHEN Trans_Type='DB' " +
    		"    THEN coalesce(Gpf.Impreg,0)+coalesce(Sum1,0)-coalesce(Sum2,0)-coalesce(Ms_It.Ms_Amount,0) -coalesce(Ms_It.Ms_Interest,0)+coalesce(Ex_It.Ex_Interest,0)+coalesce(Ex_It.Ex_Amount,0) " +
    		"    ELSE coalesce(0,0) " +
    		"  END AS Outpuut " +
    		"FROM " +
    		"  (SELECT Gpf_No, " +
    		"    Opening_Balance_Regular AS Impreg " +
    		"  FROM Hrm_Gpf_Regular_Ob " +
    		"  WHERE Financial_Year='"+fin_year+"' " +
    		"  )Gpf " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Emp.Gpf_No, " +
    		"    Emp.Employee_Id, " +
    		"    Emp.Employee_Name " +
    		"    ||' ' " +
    		"    ||Emp.Employee_Initial AS Employee_Name " +
    		"  FROM Hrm_Mst_Employees Emp " +
    		"  )E " +
    		"ON E.Gpf_No=Gpf.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  ( SELECT Employee_Id,Office_Id,Designation_Id FROM Hrm_Emp_Current_Posting " +
    		"  )Cp " +
    		"ON E.Employee_Id=Cp.Employee_Id " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Oo.Office_Id, " +
    		"    Oo.Office_Name, " +
    		"    D.Designation_Id, " +
    		"    D.Designation " +
    		"  FROM Com_Mst_Offices Oo, " +
    		"    Hrm_Mst_Designations D " +
    		"  )C " +
    		"ON C.Office_Id      =Cp.Office_Id " +
    		"AND C.Designation_Id=Cp.Designation_Id " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Gpf_No, " +
    		"    SUM(Sub_Amount+Arr_Amount+Ref_Amount) AS Sum1 " +
    		"  FROM Hrm_Gpf_Subscriptionnew_Temp " +
    		"  GROUP BY Gpf_No " +
    		"  )S " +
    		"ON S.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT Gpf_No, " +
    		"    SUM(Withdrwal_Amount) AS Sum2 " +
    		"  FROM Hrm_Gpf_Withdrawalnew_Temp " +
    		"  GROUP BY Gpf_No " +
    		"  )Wdraw " +
    		"ON Wdraw.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
    		"    Journal_Ref_No, " +
    		"    coalesce(Ms_Amount,0)   AS Ms_Amount, " +
    		"    coalesce(Ms_Interest,0) AS Ms_Interest, " +
    		"    Trans_Type, " +
    		"    Serial_No, " +
    		"    Gpf_No " +
    		"  FROM " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      SUM(Amount) AS Ms_Amount, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    FROM Hrm_Gpf_Missing_Cr_Db_Con " +
    		"    WHERE Interest_Calculated_Status='Y' " +
    		"    AND CATEGORY ='Regular' " +
    		"    GROUP BY Ho_Jrnl_Mst_Id, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    )A " +
    		"  LEFT OUTER JOIN " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      Journal_Ref_No , " +
    		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
    		"    FROM Hrm_Gpf_Missing_Cr_Db_Mst " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    )B " +
    		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
    		"  INNER JOIN " +
    		"    (SELECT SUM(Interest_Value) AS Ms_Interest, " +
    		"      Serial_No , " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    FROM Hrm_Gpf_Missing_Interest " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    AND FIN_YEAR  ='"+fin_year+"' " +
    		"    GROUP BY Serial_No, " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    ) C " +
    		"  ON C.Serial_No        =A.Serial_No " +
    		"  )Ms_It ON Ms_It.Gpf_No=E.Gpf_No " +
    		"LEFT OUTER JOIN " +
    		"  (SELECT A.Ho_Jrnl_Mst_Id AS Ho_Jrnl_Mst_Id, " +
    		"    Journal_Ref_No, " +
    		"    coalesce(Ex_Amount,0)   AS Ex_Amount, " +
    		"    coalesce(Ex_Interest,0) AS Ex_Interest, " +
    		"    Trans_Type, " +
    		"    Serial_No, " +
    		"    Gpf_No " +
    		"  FROM " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
    		"      ||'/' " +
    		"      ||Rel_Year)  AS Rel_Mm_Yyyy, " +
    		"      SUM( Amount) AS Ex_Amount, " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    FROM Hrm_Gpf_Excess_Cr_Db_Con " +
    		"    WHERE Interest_Calculated_Status='Y' " +
    		"    AND CATEGORY  ='Regular' " +
    		"    GROUP BY Ho_Jrnl_Mst_Id, " +
    		"      ( TO_CHAR(To_Date(Rel_Month,'mm'),'mm') " +
    		"      ||'/' " +
    		"      ||Rel_Year), " +
    		"      Trans_Type, " +
    		"      Category, " +
    		"      Serial_No, " +
    		"      Gpf_No, " +
    		"      Slip_Print_Under " +
    		"    )A " +
    		"  LEFT OUTER JOIN " +
    		"    (SELECT Ho_Jrnl_Mst_Id, " +
    		"      Journal_Ref_No , " +
    		"      TO_CHAR(Journal_Ref_Date,'mm/yyyy') AS Ac_Mm_Yyyy " +
    		"    FROM Hrm_Gpf_Excess_Cr_Db_Mst " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    )B " +
    		"  ON A.Ho_Jrnl_Mst_Id=B.Ho_Jrnl_Mst_Id " +
    		"  INNER JOIN " +
    		"    (SELECT SUM(Interest_Value) AS Ex_Interest, " +
    		"      Serial_No , " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    FROM Hrm_Gpf_Excess_Interest " +
    		"    WHERE Process_Flow_Status_Id='FR' " +
    		"    AND FIN_YEAR  ='"+fin_year+"' " +
    		"    GROUP BY Serial_No, " +
    		"      Category, " +
    		"      Gpf_No " +
    		"    ) C " +
    		"  ON C.Serial_No        =A.Serial_No " +
    		"  )Ex_It ON Ex_It.Gpf_No=E.Gpf_No  ORDER BY c.office_id ";

    		s=request.getRealPath("/Reports/Closing_balance_regular.jrxml");

    	}	
    	//System.out.println("The Servlet Path---> "+s);
    	//System.out.println("Before");
    	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
    	//System.out.println("After");
            System.out.println(MyQry);
    	JRDesignQuery query=new JRDesignQuery();
    	query.setText(MyQry);
    	jasperDesign.setQuery(query);
    	
    	JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
    	
    	//
    	JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, parameters, con);
    	OutputStream os=response.getOutputStream();
    	//ByteOutputStream bout=new ByteOutputStream();
            ByteArrayOutputStream bout=new ByteArrayOutputStream();
    	//response.setContentType("application/vnd.ms-excel");
    	if(output.equalsIgnoreCase("pdf"))
    	{
    	response.setContentType("application/pdf");
    	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_CB_summary.pdf\"");
    	os.write(JasperManager.printReportToPdf(jasperPrint));
    	}
    	else if(output.equalsIgnoreCase("excel"))
    	{
    		response.setContentType("application/vnd.ms-excel");
    		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_CB_summary.xls\"");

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
    			//byte[] buf=bout.getBytes();
    			//os.write(buf);
    		}
    	else if(output.equalsIgnoreCase("html"))
    	{

            response.setContentType("text/html");
            response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_CB_summary.html\"");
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
    	
    	
    	/*//Code used for Excel report
    	*/
    	//;
    	
    	//os.write(Jaspe)
    	//os.write(buf);
    	
    	os.close();
    	
    	System.out.println("Written print");
    	//JasperViewer.viewReport(jasperPrint);
    	//JasperManager.printReportToPdfFile(jasperPrint, "C:\\sample.pdf");
    	System.out.println("jasp compltd");
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	
    }
    	/**
    	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
    	 */
    	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		doProcess(request, response);
    		
    	}

    	/**
    	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
    	 */
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		doProcess(request, response);
    			}

    }
