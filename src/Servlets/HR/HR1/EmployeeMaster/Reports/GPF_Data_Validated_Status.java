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
public class GPF_Data_Validated_Status extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Data_Validated_Status() {
        super();
      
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
//                                ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
    String fin_year1=fin_year.substring(0,4);
    String fin_year2=fin_year.substring(5);
    System.out.println(fin_year1+fin_year2);
   
    String filter=request.getParameter("filter");
	   String validated=request.getParameter("validated");
    
    String output=request.getParameter("optoutputtype");


    System.out.println("fin_year-----------------="+fin_year);
  
	try
	{
		 int finyear=Integer.parseInt(fin_year1);
		 int finyear1=Integer.parseInt(fin_year2);
		ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
	    ps.setInt(1,empid);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               office_id=rs.getInt(1);
             
             }
        rs.close();
        ps.close();
        //office_id=5000;
        System.out.println("office_id------------"+office_id);
        
        ps=con.prepareStatement("select OFFICE_LEVEL_ID from com_mst_offices where OFFICE_ID=?" );
	    ps.setInt(1,office_id);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               level=rs.getString(1);
             
             }
        rs.close();
        ps.close();
        System.out.println("level------------"+level);
        
        
        if(level.equals("RN"))
        {
        	var="REGION_OFFICE_ID="+office_id;
        }
        else if(level.equals("CL"))
        {
        	var="CIRCLE_OFFICE_ID="+office_id;
        }
        else if(level.equals("DN"))
        {
        	var="DIVISION_OFFICE_ID="+office_id;
        }
        else if(level.equals("SD"))
        {
        	var="SUBDIVISION_OFFICE_ID="+office_id;
        }
        else if(level.equals("AW"))
        {
        	var="AUDITWING_OFFICE_ID="+office_id;
        }
        else if(level.equals("LB"))
        {
        	var="LAB_OFFICE_ID="+office_id;
        }
		Map parameters = new HashMap();
		String s = "";
		String t1 = "GPF Data Validated Report for "+fin_year;
		String t2 = "GPF Data Yet to be Validated Report for "+fin_year;
        
        
	//Map parameters = new HashMap();
	//parameters.put("Title", "The Cat Report");

	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");

	String MyQry="";
	
	if(filter.equals("office")&&validated.equals("Y"))
	{ parameters.put("Title",t1);
		if(office_id==5000)
		{
		MyQry="select DISTINCT ccc.accounting_unit_id,ccc.accounting_unit_name,ccc.month from(" +
				
				"SELECT accounting_unit_id, accounting_unit_name FROM fas_mst_acct_units " +
        "WHERE accounting_unit_id NOT IN(5,    6,    999)   and ACCOUNTING_UNIT_OFFICE_ID in (select office_id from com_mst_offices " +
        "where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  union " +
        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
        "and to_char(date_of_formation,'MM')<=3  union select office_id from com_mst_offices where  date_of_formation is   null) " +
		
        ")u LEFT OUTER JOIN  (" +
        
        "select DISTINCT b.accounting_unit_id as accounting_unit_id,b.accounting_unit_name as accounting_unit_name,\n" +
        "  ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  )as month from\n" +
        "(SELECT  a.accounting_unit_id, a.accounting_unit_name, g.ac_month,\n" +
        "m.month_id,m.sno,m.month_desc \n" +
        "FROM fas_mst_acct_units a,hrm_gpf_data_validate g,MST_MONTH m \n" +
        " WHERE a.accounting_unit_id NOT IN(5,    6,    999) and g.validation='"+validated+"'\n" +
        " and a.accounting_unit_id=g.accounting_unit_id\n" +
        " and g.ac_month=m.month_id\n" +
        " and g.financial_year='"+fin_year+"'\n" +
        " )b group by b.accounting_unit_id,b.accounting_unit_name" +
        
        ")ccc on ccc.accounting_unit_id=u.accounting_unit_id order by ccc.accounting_unit_id";
		}
		else
		{
			MyQry="select DISTINCT ccc.accounting_unit_id,ccc.accounting_unit_name,ccc.month from(" +
					
					"SELECT accounting_unit_id, accounting_unit_name FROM fas_mst_acct_units " +
        "WHERE accounting_unit_id NOT IN(5,    6,    999)   and ACCOUNTING_UNIT_OFFICE_ID in (select office_id from com_mst_offices " +
        "where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  union " +
        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
        "and to_char(date_of_formation,'MM')<=3  union select office_id from com_mst_offices where  date_of_formation is   null)" +
					
	        ")u LEFT OUTER JOIN  ( select DISTINCT b.accounting_unit_id as accounting_unit_id,b.accounting_unit_name as accounting_unit_name,\n" +
	        "  ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  )as month from\n" +
	        "(SELECT  a.accounting_unit_id, a.accounting_unit_name, g.ac_month,\n" +
	        "m.month_id,m.sno,m.month_desc\n" +
	        "FROM fas_mst_acct_units a,hrm_gpf_data_validate g,MST_MONTH m,FAS_MST_ACCT_UNIT_OFFICES f \n" +
	        " WHERE a.accounting_unit_id NOT IN(5,    6,    999) and f.accounting_unit_id=a.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN (SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+") and g.validation='"+validated+"'\n" +
	        " and a.accounting_unit_id=g.accounting_unit_id\n" +
	        " and g.ac_month=m.month_id\n" +
	        " and g.financial_year='"+fin_year+"'\n" +
	        " )b group by b.accounting_unit_id,b.accounting_unit_name" +
        ")ccc on ccc.accounting_unit_id=u.accounting_unit_id order by ccc.accounting_unit_id";
		}
		s=request.getRealPath("/Reports/data_valid_office.jrxml");
	}
	else if(validated.equals("N")&& filter.equals("office"))
	{ 	parameters.put("Title", t2);
	if(office_id==5000)
		{
		MyQry="SELECT DISTINCT xx.accounting_unit_id AS accounting_unit_id,\n" + 
	       "	        accounting_unit_name             AS accounting_unit_name,month\n" + 
	       "	       \n" + 
	       "	      FROM\n" + 
	       "	        (SELECT accounting_unit_id,\n" + 
	       "	          accounting_unit_name\n" + 
	       "	        FROM fas_mst_acct_units\n" + 
	       "	        WHERE accounting_unit_id NOT  IN(5, 6, 999)\n" + 
	       "	        AND ACCOUNTING_UNIT_OFFICE_ID IN\n" + 
	       "	          (SELECT office_id\n" + 
	       "	          FROM com_mst_offices\n" + 
	       "	          WHERE TO_CHAR(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)\n" + 
	       "	          UNION\n" + 
	       "	          SELECT office_id\n" + 
	       "	          FROM com_mst_offices\n" + 
	       "	          WHERE TO_CHAR(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)\n" + 
	       "	          AND TO_CHAR(date_of_formation,'MM')   <=3\n" + 
	       "	          UNION\n" + 
	       "	          SELECT office_id\n" + 
	       "	          FROM com_mst_offices\n" + 
	       "	          WHERE date_of_formation IS NULL\n" + 
	       "	      \n" + 
	       "	          )\n" + 
	       "	        ) u\n" + 
	       "	        inner join\n" + 
	       "          \n" + 
	       "	       (select accounting_unit_id,ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  ) as month from\n" + 
	       "(\n" + 
	       "select accounting_unit_id,cashbook_year,cashbook_month,month_desc,sno from\n" + 
	       "(\n" + 
	       "select distinct t.accounting_unit_id,t.cashbook_year,t.cashbook_month   FROM fas_trial_balance t, fas_trial_balance_status s \n" + 
	       "	            WHERE t.account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503) \n" + 
	       "	            AND (t.current_month_credit  <> 0\n" + 
	       "	            OR t.current_month_debit <> 0 ) and ((t.cashbook_year="+finyear+" and t.cashbook_month>=4) or (t.cashbook_year="+finyear1+" and t.cashbook_month<=3))   and t.accounting_unit_id=s.accounting_unit_id and t.cashbook_year=s.cashbook_year and t.cashbook_month=s.cashbook_month\n" + 
	       "	            minus\n" + 
	       "	            select accounting_unit_id,ac_year,ac_month from hrm_gpf_data_validate WHERE validation = 'Y' and (ac_year="+finyear+" and ac_month>=4) or (ac_year="+finyear1+" and ac_month<=3)\n" + 
	       ")	aa\n" + 
	       "left outer join\n" + 
	       "	            (\n" + 
	       "	            select month_id,month_desc,sno from mst_month \n" + 
	       "	            )bb\n" + 
	       "	            on aa.cashbook_month=bb.month_id \n" + 
	       "              )\n" + 
	       "              group by accounting_unit_id\n" + 
	       "	          )xx on u.accounting_unit_id=xx.accounting_unit_id\n" + 
	       "	            ORDER BY accounting_unit_id   " ;
	        
		}
		else
		{
			MyQry="SELECT DISTINCT xx.accounting_unit_id AS accounting_unit_id,\n" + 
		       "	        accounting_unit_name             AS accounting_unit_name,month,ACCOUNTING_UNIT_OFFICE_ID\n" + 
		       "	       \n" + 
		       "	      FROM\n" + 
		       "	        (SELECT accounting_unit_id,\n" + 
		       "	          accounting_unit_name,ACCOUNTING_UNIT_OFFICE_ID\n" + 
		       "	        FROM fas_mst_acct_units\n" + 
		       "	        WHERE accounting_unit_id NOT  IN(5, 6, 999)\n" + 
		       "	        AND ACCOUNTING_UNIT_OFFICE_ID IN\n" + 
		       "	          (SELECT office_id\n" + 
		       "	          FROM com_mst_offices\n" + 
		       "	          WHERE TO_CHAR(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)\n" + 
		       "	          UNION\n" + 
		       "	          SELECT office_id\n" + 
		       "	          FROM com_mst_offices\n" + 
		       "	          WHERE TO_CHAR(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)\n" + 
		       "	          AND TO_CHAR(date_of_formation,'MM')   <=3\n" + 
		       "	          UNION\n" + 
		       "	          SELECT office_id\n" + 
		       "	          FROM com_mst_offices\n" + 
		       "	          WHERE date_of_formation IS NULL\n" + 
		       "	      \n" + 
		       "	          )\n" + 
		       "	        ) u\n" + 
		       "	        inner join\n" + 
		       "          \n" + 
		       "	       (select accounting_unit_id,ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  ) as month from\n" + 
		       "(\n" + 
		       "select accounting_unit_id,cashbook_year,cashbook_month,month_desc,sno from\n" + 
		       "(\n" + 
		       "select distinct t.accounting_unit_id,t.cashbook_year,t.cashbook_month   FROM fas_trial_balance t, fas_trial_balance_status s\n" + 
		       "	            WHERE t.account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503)\n" + 
		       "	            AND (t.current_month_credit  <> 0\n" + 
		       "	            OR t.current_month_debit <> 0 ) and ((t.cashbook_year="+finyear+" and t.cashbook_month>=4) or (t.cashbook_year="+finyear1+" and t.cashbook_month<=3))   and t.accounting_unit_id=s.accounting_unit_id and t.cashbook_year=s.cashbook_year and t.cashbook_month=s.cashbook_month \n" + 
		       "	            minus\n" + 
		       "	            select accounting_unit_id,ac_year,ac_month from hrm_gpf_data_validate WHERE validation = 'Y' and (ac_year="+finyear+" and ac_month>=4) or (ac_year="+finyear1+" and ac_month<=3)\n" + 
		       ")	aa\n" + 
		       "left outer join\n" + 
		       "	            (\n" + 
		       "	            select month_id,month_desc,sno from mst_month \n" + 
		       "	            )bb\n" + 
		       "	            on aa.cashbook_month=bb.month_id \n" + 
		       "              )\n" + 
		       "              group by accounting_unit_id\n" + 
		       "	          )xx on u.accounting_unit_id=xx.accounting_unit_id  where  ACCOUNTING_UNIT_OFFICE_ID in(SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+" )\n"  + 
		       "	            ORDER BY accounting_unit_id   " ;
		    	}
	s=request.getRealPath("/Reports/data_valid_office.jrxml");
	}
	else if(filter.equals("month")&&validated.equals("Y"))
	{
		parameters.put("Title", t1);
		if(office_id==5000)
		{
		 MyQry="select DISTINCT aa.accounting_unit_id as accounting_unit_id,aa.accounting_unit_name as accounting_unit_name,case when aa.MONTH_ID>=4 then aa.MONTH_DESC||'-'||substr(aa.financial_year,1,4) else aa.MONTH_DESC||'-'||substr(aa.financial_year,6,4) end\n" +
	        "            as month\n" +
	        "            from " +
	        "(SELECT accounting_unit_id, accounting_unit_name FROM fas_mst_acct_units " +
	        "WHERE accounting_unit_id NOT IN(5,    6,    999)   and ACCOUNTING_UNIT_OFFICE_ID in (select office_id from com_mst_offices " +
	        "where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  union " +
	        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	        "and to_char(date_of_formation,'MM')<=3  union select office_id from com_mst_offices where  date_of_formation is   null) " +
	        ") u LEFT OUTER JOIN" +
	        "(select fas.accounting_unit_id,fas.accounting_unit_name,m.month_id,\n" +
	        "            m.MONTH_DESC,(select distinct financial_year from hrm_gpf_file_upload where financial_year='"+fin_year+"') as financial_year\n" +
	        "            from fas_mst_acct_units fas,MST_MONTH m where fas.accounting_unit_id not in (5,6,999)\n" +
	        "            order by m.rowid,accounting_unit_id )aa on aa.accounting_unit_id=u.accounting_unit_id\n" +
	        "            where aa.MONTH_ID  in (select to_number(ac_month) as mon from hrm_gpf_data_validate where financial_year='"+fin_year+"' and validation='Y' and accounting_unit_id=aa.accounting_unit_id ) order by month ,accounting_unit_id";
		}
		else
		{
			MyQry="select DISTINCT aa.accounting_unit_id as accounting_unit_id,aa.accounting_unit_name as accounting_unit_name,case when aa.MONTH_ID>=4 then aa.MONTH_DESC||'-'||substr(aa.financial_year,1,4) else aa.MONTH_DESC||'-'||substr(aa.financial_year,6,4) end\n" +
	        "            as month\n" +
	        "            from " +
	        "(SELECT accounting_unit_id, accounting_unit_name FROM fas_mst_acct_units " +
	        "WHERE accounting_unit_id NOT IN(5,    6,    999)   and ACCOUNTING_UNIT_OFFICE_ID in (select office_id from com_mst_offices " +
	        "where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)  union " +
	        "select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	        "and to_char(date_of_formation,'MM')<=3  union select office_id from com_mst_offices where  date_of_formation is   null) " +
	        ") u LEFT OUTER JOIN" +
	        "(select fas.accounting_unit_id,fas.accounting_unit_name,m.month_id,\n" +
	        "            m.MONTH_DESC,(select distinct financial_year from hrm_gpf_file_upload where financial_year='"+fin_year+"') as financial_year\n" +
	        "            from fas_mst_acct_units fas,MST_MONTH m,FAS_MST_ACCT_UNIT_OFFICES f where fas.accounting_unit_id not in (5,6,999) AND f.accounting_unit_id=fas.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN (SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+") \n" +
	        "            order by m.rowid,accounting_unit_id )aa  on aa.accounting_unit_id=u.accounting_unit_id\n" +
	        "            where aa.MONTH_ID  in (select to_number(ac_month) as mon from hrm_gpf_data_validate where financial_year='"+fin_year+"' and validation='Y' and accounting_unit_id=aa.accounting_unit_id ) order by month ,accounting_unit_id";
		}
		 s=request.getRealPath("/Reports/data_valid_month.jrxml");
	}
	else if(filter.equals("month")&&validated.equals("N"))
	{
		parameters.put("Title", t2);
		if(office_id==5000)
		{
		 MyQry="SELECT DISTINCT aa.accounting_unit_id AS accounting_unit_id,\n" + 
	       "  accounting_unit_name             AS accounting_unit_name,month_desc||'-'||cashbook_year as month,cashbook_year,cashbook_month\n" + 
	       " \n" + 
	       "FROM\n" + 
	       "  (SELECT accounting_unit_id,\n" + 
	       "    accounting_unit_name\n" + 
	       "  FROM fas_mst_acct_units\n" + 
	       "  WHERE accounting_unit_id NOT  IN(5, 6, 999)\n" + 
	       "  AND ACCOUNTING_UNIT_OFFICE_ID IN\n" + 
	       "    (SELECT office_id\n" + 
	       "    FROM com_mst_offices\n" + 
	       "    WHERE TO_CHAR(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)\n" + 
	       "    UNION\n" + 
	       "    SELECT office_id\n" + 
	       "    FROM com_mst_offices\n" + 
	       "    WHERE TO_CHAR(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)\n" + 
	       "    AND TO_CHAR(date_of_formation,'MM')   <=3\n" + 
	       "    UNION\n" + 
	       "    SELECT office_id\n" + 
	       "    FROM com_mst_offices\n" + 
	       "    WHERE date_of_formation IS NULL\n" + 
	      
	       "    )\n" + 
	       "  ) u\n" + 
	       "  inner join\n" + 
	       " ( select distinct t.accounting_unit_id,t.cashbook_year,t.cashbook_month   FROM fas_trial_balance t, fas_trial_balance_status s \n" + 
	       "      WHERE t.account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503)\n" + 
	       "      AND (t.current_month_credit  <> 0 \n" + 
	       "      OR t.current_month_debit <> 0 ) and ((t.cashbook_year="+finyear+" and t.cashbook_month>=4) or (t.cashbook_year="+finyear1+" and t.cashbook_month<=3))  and t.accounting_unit_id=s.accounting_unit_id and t.cashbook_year=s.cashbook_year and t.cashbook_month=s.cashbook_month \n" + 
	       "      minus\n" + 
	       "      select accounting_unit_id,ac_year,ac_month from hrm_gpf_data_validate WHERE validation = 'Y' and (ac_year="+finyear+" and ac_month>=4) or (ac_year="+finyear1+" and ac_month<=3)\n" + 
	       "      ) aa\n" + 
	       "      on aa.accounting_unit_id=u.accounting_unit_id\n" + 
	       "      left outer join\n" + 
	       "      (\n" + 
	       "      select month_id,month_desc from mst_month\n" + 
	       "      )bb\n" + 
	       "      on aa.cashbook_month=bb.month_id\n" + 
	       "    \n" + 
	       "      ORDER BY cashbook_year ,cashbook_month,\n" + 
	       "  accounting_unit_id ";
		}
		else
		{
			MyQry="SELECT DISTINCT aa.accounting_unit_id AS accounting_unit_id,ACCOUNTING_UNIT_OFFICE_ID,\n" + 
		       "  accounting_unit_name             AS accounting_unit_name,month_desc||'-'||cashbook_year as month,cashbook_year,cashbook_month\n" + 
		       " \n" + 
		       "FROM\n" + 
		       "  (SELECT accounting_unit_id,\n" + 
		       "    accounting_unit_name,ACCOUNTING_UNIT_OFFICE_ID\n" + 
		       "  FROM fas_mst_acct_units\n" + 
		       "  WHERE accounting_unit_id NOT  IN(5, 6, 999)\n" + 
		       "  AND ACCOUNTING_UNIT_OFFICE_ID IN\n" + 
		       "    (SELECT office_id\n" + 
		       "    FROM com_mst_offices\n" + 
		       "    WHERE TO_CHAR(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)\n" + 
		       "    UNION\n" + 
		       "    SELECT office_id\n" + 
		       "    FROM com_mst_offices\n" + 
		       "    WHERE TO_CHAR(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1)\n" + 
		       "    AND TO_CHAR(date_of_formation,'MM')   <=3\n" + 
		       "    UNION\n" + 
		       "    SELECT office_id\n" + 
		       "    FROM com_mst_offices\n" + 
		       "    WHERE date_of_formation IS NULL\n" + 
		      
		       "    )\n" + 
		       "  ) u\n" + 
		       "  inner join\n" + 
		       " ( select distinct t.accounting_unit_id,t.cashbook_year,t.cashbook_month   FROM fas_trial_balance t,fas_trial_balance_status s \n" + 
		       "      WHERE t.account_head_code    IN ( 390302,390303, 390305,391002,391003, 391302,391303, 391502, 391503)\n" + 
		       "      AND (t.current_month_credit  <> 0\n" + 
		       "      OR t.current_month_debit <> 0 ) and ((t.cashbook_year="+finyear+" and t.cashbook_month>=4) or (t.cashbook_year="+finyear1+" and t.cashbook_month<=3))  and t.accounting_unit_id=s.accounting_unit_id and t.cashbook_year=s.cashbook_year and t.cashbook_month=s.cashbook_month \n" + 
		       "      minus\n" + 
		       "      select accounting_unit_id,ac_year,ac_month from hrm_gpf_data_validate WHERE validation = 'Y' and (ac_year="+finyear+" and ac_month>=4) or (ac_year="+finyear1+" and ac_month<=3)\n" + 
		       "      ) aa\n" + 
		       "      on aa.accounting_unit_id=u.accounting_unit_id\n" + 
		       "      left outer join\n" + 
		       "      (\n" + 
		       "      select month_id,month_desc from mst_month\n" + 
		       "      )bb\n" + 
		       "      on aa.cashbook_month=bb.month_id\n" + 
		       "    where  ACCOUNTING_UNIT_OFFICE_ID in(SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+" ) \n"+
		       "      ORDER BY cashbook_year ,cashbook_month,\n" + 
		       "  accounting_unit_id ";
		}
		 s=request.getRealPath("/Reports/data_valid_month.jrxml");
	}
	/*else if(validated.equals("N")&& filter.equals("office"))
	{
		MyQry=" \n" + 
		"  select accounting_unit_id,accounting_unit_name,    ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  ) as month  from\n" + 
		"  (\n" + 
		"  select fas.accounting_unit_id,\n" + 
		"         fas.accounting_unit_name,MONTH_ID,MONTH_DESC,sno\n" + 
		"  from fas_mst_acct_units fas,MST_MONTH where fas.accounting_unit_id not in(5,6,999) order by sno\n" + 
		"  )aa where MONTH_ID not in\n" + 
		"  (\n" + 
		"      select to_number(ac_month)as mon from HRM_GPF_DATA_VALIDATE where financial_year='"+fin_year+"' and accounting_unit_id=aa.accounting_unit_id\n" + 
		"  ) group by accounting_unit_id,accounting_unit_name\n" + 
		" \n";
		s=request.getRealPath("/Reports/data_notvalid_office.jrxml");
	}
	else
	{
		MyQry="select accounting_unit_id,accounting_unit_name,case when MONTH_ID<4 then month_desc||'-'||substr(financial_year,6,4)\n" + 
		"  else month_desc||'-'||substr(financial_year,1,4) end as month  from\n" + 
		"  (\n" + 
		"  select fas.accounting_unit_id,\n" + 
		"         fas.accounting_unit_name,MONTH_ID,MONTH_DESC,sno,(select distinct financial_year from HRM_GPF_FILE_UPLOAD where financial_year='"+fin_year+"') as financial_year\n" + 
		"  from fas_mst_acct_units fas,MST_MONTH where fas.accounting_unit_id not in(5,6,999) order by sno,accounting_unit_id\n" + 
		"  )aa where MONTH_ID not in\n" + 
		"  (\n" + 
		"      select to_number(ac_month) as mon from HRM_GPF_DATA_VALIDATE where financial_year='"+fin_year+"' and accounting_unit_id=aa.accounting_unit_id\n" + 
		"  )\n";
		s=request.getRealPath("/Reports/data_notvalid_month.jrxml");
	}*/
	
	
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
	response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Data_Validated_Status.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"GPF_Data_Validated_Status.xls\"");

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
		 response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.html\"");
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
