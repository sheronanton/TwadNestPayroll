package Servlets.HR.HR1.EmployeeMaster.Reports;
import java.io.IOException;
import java.io.OutputStream;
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

import java.io.*;

import javax.servlet.http.HttpSession;

import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class ViewBalanceReport
 */
public class FileUploadForGPFReport extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FileUploadForGPFReport() {
        super();
        // TODO Auto-generated constructor stub
    }
private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
{
	   Connection con=null;
	    
	    ResultSet rs=null;
	    PreparedStatement ps=null;
	   String OfcLoad=request.getParameter("OfcLoad");
	   String validated=request.getParameter("validated");
	   String fin_year=request.getParameter("fin_year");
	   String output=request.getParameter("optoutputtype");
	   String fil=request.getParameter("filter");
	   int empid=0,office_id=0;
	   if(fin_year==null)
	   {
		   fin_year="";   
	   }
	   if(validated==null)
	   {
		   validated="";   
	   }
	   if(fil==null)
	   {
		   fil="";   
	   }
	  
	   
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
//                              ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
	try
	{
        ps=con.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?" );
	    ps.setInt(1,empid);
        rs=ps.executeQuery();
             if(rs.next()) 
             {
               office_id=rs.getInt(1);
             
             }
        rs.close();
        ps.close();
        System.out.println("emp_name------------"+office_id);
        
	Map parameters = new HashMap();
	String temp1 []=null;
	temp1 = fin_year.split("-");
	String y1=temp1[0],y2=temp1[1];
	parameters.put("fin_year", fin_year);
	parameters.put("file_load", OfcLoad.trim().equalsIgnoreCase("in")?"Office With file uploaded ":"Offices which yet to upload the files ");
	String temp="";
	temp=validated.equalsIgnoreCase("y")?"and Validated":"but not Validated";
	parameters.put("validated",OfcLoad.trim().equalsIgnoreCase("in")?temp:"");

	//InputStream reportStream = this.class.getResourceAsStream("/the-cat-report.xml");
	

	System.out.println("Before");
	
	System.out.println("After"+OfcLoad+"-------"+fin_year+"---"+validated);
	String s1="",s2="",s3,s="";
	JRDesignQuery query=new JRDesignQuery();
	if(OfcLoad.equalsIgnoreCase("in")&&fil.equalsIgnoreCase("month"))
	{
		if(office_id==5000)
		{
	 s1="      SELECT trn.accounting_unit_id,\n" + 
	 "             mst.accounting_unit_name,\n" + 
	 "             trim(to_char(to_date(trn.ac_month,'mm'),'MON')||'-'||trn.ac_year )as month\n" + 
	 "         FROM hrm_gpf_file_upload trn,fas_mst_acct_units mst where mst.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null)))\n" + 
	 "         and \n" + 
	 "            mst.accounting_unit_id=trn.accounting_unit_id\n" + 
	 "            and trn.financial_year = '"+fin_year+"'\n" + 
	 "         AND (trn.sub_validated = '"+validated+"' )\n" +
         "ORDER BY trn.ac_year,trn.ac_month";
		}
		else
		{
			s1="SELECT trn.accounting_unit_id,\n" +
	        "                  mst.accounting_unit_name,\n" +
	        "                  trim(to_char(to_date(trn.ac_month,'mm'),'MON')||'-'||trn.ac_year )as month\n" +
	        "              FROM hrm_gpf_file_upload trn,fas_mst_acct_units mst,FAS_MST_ACCT_UNIT_OFFICES f\n" +
	        "            where mst.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null)))\n" +
	        "            AND f.accounting_unit_id=mst.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN\n" +
	        "            (SELECT office_id FROM COM_OFFICE_CONTROL WHERE CONTROLLING_OFFICE_ID="+office_id+" OR office_id="+office_id+")\n" +
	        "              and\n" +
	        "                 mst.accounting_unit_id=trn.accounting_unit_id\n" +
	        "                 and trn.financial_year = '"+fin_year+"'\n" +
	        "              AND (trn.sub_validated = '"+validated+"' )\n" +
	        "         ORDER BY trn.ac_year,trn.ac_month"; 
					}
	System.out.println("in Mont"+s1); 
	 query.setText(s1);
		// s=	request.getRealPath("/Reports/gpf_file_upload_month.jrxml");
		 s=	request.getRealPath("/Reports/gpf_file_upload_month.jrxml");
	}
	
	else if(OfcLoad.equalsIgnoreCase("in")&&fil.equalsIgnoreCase("office"))
	{
		if(office_id==5000)
		{
			s2="   select accounting_unit_id,accounting_unit_name,ltrim  ( extract( xmlagg( xmlelement( \"V\", ',' || month_desc ) order by sno),'/V/text()'),','  )as month from\n" + 
			"( SELECT trn.accounting_unit_id,\n" + 
			"                  mst.accounting_unit_name,m.month_desc,trn.ac_month,m.month_id,m.sno\n" + 
			"                  \n" + 
			"              FROM hrm_gpf_file_upload trn,fas_mst_acct_units mst,MST_MONTH m\n" + 
			"              WHERE\n" + 
			"                 mst.accounting_unit_id=trn.accounting_unit_id\n" + 
			"                 and trn.financial_year = '"+fin_year+"' and trn.ac_month=m.month_id\n" + 
			"              AND (trn.sub_validated = '"+validated+"' ) and  mst.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null)))\n" + 
			"            \n" + 
			"           )a\n" + 
			"            group by a.accounting_unit_id,a.accounting_unit_name";
		}
		else
		{
			s2="select accounting_unit_id,accounting_unit_name,ltrim  ( extract( xmlagg( xmlelement(\"V\", ',' || month_desc ) order by sno),'/V/text()'),','  )as month from " +
					"( SELECT trn.accounting_unit_id,mst.accounting_unit_name,m.month_desc,trn.ac_month,m.month_id,m.sno FROM hrm_gpf_file_upload trn,fas_mst_acct_units mst,MST_MONTH m,FAS_MST_ACCT_UNIT_OFFICES f WHERE mst.accounting_unit_id=trn.accounting_unit_id " +
					"and trn.financial_year = '"+fin_year+"' and trn.ac_month=m.month_id AND (trn.sub_validated = '"+validated+"' ) and  mst.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null))) AND f.accounting_unit_id=mst.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN (SELECT office_id FROM COM_OFFICE_CONTROL WHERE CONTROLLING_OFFICE_ID="+office_id+" OR office_id="+office_id+"))a group by a.accounting_unit_id,a.accounting_unit_name";  
		}
		System.out.println("in Mont"+s2); 
		query.setText(s2);
		s=	request.getRealPath("/Reports/gpf_file_upload_offices.jrxml");
	}
	else if(OfcLoad.equalsIgnoreCase("not in")&&fil.equalsIgnoreCase("month"))
	{
		if(office_id==5000)
		{
			s3="select accounting_unit_id,accounting_unit_name,month_id,case when aa.MONTH_ID>=4 then aa.MONTH_DESC||'-'||substr(aa.financial_year,1,4) else aa.MONTH_DESC||'-'||substr(aa.financial_year,6,4) end\n" + 
			"as MONTH_DESC\n" + 
			"from (select fas.accounting_unit_id,fas.accounting_unit_name,m.month_id,\n" + 
			"m.MONTH_DESC,(select distinct financial_year from hrm_gpf_file_upload where financial_year='"+fin_year+"') as financial_year\n" + 
			"from fas_mst_acct_units fas,MST_MONTH m where fas.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null)))\n" + 
			"order by m.rowid,accounting_unit_id )aa\n" + 
			"where aa.MONTH_ID not in (select to_number(ac_month) as mon from hrm_gpf_file_upload where financial_year='"+fin_year+"'\n" + 
			"and accounting_unit_id=aa.accounting_unit_id )" ;
		}
		else 
		{
			s3="select accounting_unit_id,accounting_unit_name,month_id,case when aa.MONTH_ID>=4 then aa.MONTH_DESC||'-'||substr(aa.financial_year,1,4) else aa.MONTH_DESC||'-'||substr(aa.financial_year,6,4) end\n" +
	        "            as MONTH_DESC\n" +
	        "            from (select fas.accounting_unit_id,fas.accounting_unit_name,m.month_id,\n" +
	        "            m.MONTH_DESC,(select distinct financial_year from hrm_gpf_file_upload where financial_year='"+fin_year+"') as financial_year\n" +
	        "            from fas_mst_acct_units fas,MST_MONTH m,FAS_MST_ACCT_UNIT_OFFICES f where fas.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null)))\n" +
	        "      AND f.accounting_unit_id=fas.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN(SELECT office_id FROM COM_OFFICE_CONTROL WHERE CONTROLLING_OFFICE_ID="+office_id+" OR office_id="+office_id+")\n" +
	        "            order by m.rowid,accounting_unit_id )aa\n" +
	        "            where aa.MONTH_ID not in (select to_number(ac_month) as mon from hrm_gpf_file_upload where financial_year='"+fin_year+"'\n" +
	        "            and accounting_unit_id=aa.accounting_unit_id )";
		}
		System.out.println("not in office"+s3);
		query.setText(s3);
		 s=	request.getRealPath("/Reports/groupby_month.jrxml");
	}
	else if(OfcLoad.equalsIgnoreCase("not in")&&fil.equalsIgnoreCase("office"))
		{
		if(office_id==5000)
		{
		s3="SELECT a.accounting_unit_id,TRIM(a.accounting_unit_name||c.status_effect||e.status_effect)  AS accounting_unit_name,a.MONTH FROM (SELECT accounting_unit_id, accounting_unit_name, LTRIM(EXTRACT(xmlagg(xmlelement(v,    ',' || month_desc) ORDER BY sno),    '/V/text()'),    ',') AS  MONTH FROM (SELECT fas.accounting_unit_id, fas.accounting_unit_name, month_id, month_desc,  sno FROM fas_mst_acct_units fas, mst_month  WHERE fas.accounting_unit_id NOT IN(5,    6,    999) ORDER BY sno) aa WHERE month_id NOT IN (SELECT to_number(ac_month) AS mon " +
				"FROM hrm_gpf_file_upload WHERE financial_year = '"+fin_year+"' AND accounting_unit_id = aa.accounting_unit_id) GROUP BY accounting_unit_id, accounting_unit_name) a LEFT OUTER JOIN (SELECT accounting_unit_id acc_unit_id,  accounting_unit_office_id  FROM fas_mst_acct_units   WHERE accounting_unit_office_id IN    (SELECT office_id  FROM com_mst_offices  WHERE office_status_id = 'CL' and (status_effective_from BETWEEN '01-apr-"+y1+"' and '31-mar-"+y2+"')) ) b ON a.accounting_unit_id = b.acc_unit_id LEFT OUTER JOIN  ( SELECT decode(to_char(status_effective_from),    NULL,    '',    '(Colsed on ' || to_char(status_effective_from) || ')') AS  status_effect, office_id FROM com_mst_offices WHERE office_status_id = 'CL'  )c " +
				"ON accounting_unit_office_id = office_id LEFT OUTER JOIN ( SELECT accounting_unit_id acc_unit_id, accounting_unit_office_id FROM fas_mst_acct_units  WHERE accounting_unit_office_id IN (SELECT office_id FROM com_mst_offices  WHERE office_status_id = 'CR' and (status_effective_from BETWEEN '01-apr-"+y1+"' and '31-mar-"+y2+"') ) )d ON a.accounting_unit_id = d.acc_unit_id LEFT OUTER JOIN ( SELECT decode(to_char(status_effective_from),    NULL,    '',    '(Opened on ' || to_char(status_effective_from) || ')') AS status_effect, office_id FROM com_mst_offices  WHERE office_status_id = 'CR' )e ON d.accounting_unit_office_id =e.office_id"; 
		}
		else
		{
			s3="SELECT a.accounting_unit_id,\n" +
	        "  TRIM(a.accounting_unit_name\n" +
	        "  ||c.status_effect\n" +
	        "  ||e.status_effect) AS accounting_unit_name,\n" +
	        "  a.MONTH\n" +
	        "FROM\n" +
	        "  (SELECT accounting_unit_id,\n" +
	        "    accounting_unit_name,\n" +
	        "    LTRIM(EXTRACT(xmlagg(xmlelement(v, ','|| month_desc) ORDER BY sno), '/V/text()'), ',') AS MONTH\n" +
	        "  FROM\n" +
	        "    (SELECT fas.accounting_unit_id,\n" +
	        "      fas.accounting_unit_name,\n" +
	        "      month_id,\n" +
	        "      month_desc,\n" +
	        "      sno\n" +
	        "    FROM fas_mst_acct_units fas,FAS_MST_ACCT_UNIT_OFFICES f,\n" +
	        "      mst_month\n" +
	        "    WHERE fas.accounting_unit_id  in ( Select * from( SELECT accounting_unit_id " +
	 "FROM fas_mst_acct_units WHERE accounting_unit_id Not In(5,    6,    999) And ACCOUNTING_UNIT_OFFICE_ID In" +
	 "(select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')<=SUBSTR('"+fin_year+"',1,INSTR('"+fin_year+"','-')-1)" +
	 		" union select office_id from com_mst_offices where to_char(date_of_formation,'yyyy')=SUBSTR('"+fin_year+"',INSTR('"+fin_year+"','-')+1) " +
	 				" and to_char(date_of_formation,'MM')<=3 union select office_id from com_mst_offices where  date_of_formation is   null))) AND f.accounting_unit_id=fas.accounting_unit_id AND f.ACCOUNTING_FOR_OFFICE_ID IN\n" +
	        "    (SELECT office_id FROM COM_OFFICE_CONTROL WHERE CONTROLLING_OFFICE_ID="+office_id+" OR office_id="+office_id+")\n" +
	        "    ORDER BY sno\n" +
	        "    ) aa\n" +
	        "  WHERE month_id NOT IN\n" +
	        "    (SELECT to_number(ac_month) AS mon\n" +
	        "    FROM hrm_gpf_file_upload\n" +
	        "    WHERE financial_year   = '"+fin_year+"'\n" +
	        "    AND accounting_unit_id = aa.accounting_unit_id\n" +
	        "    )\n" +
	        "  GROUP BY accounting_unit_id,\n" +
	        "    accounting_unit_name\n" +
	        "  ) a\n" +
	        "LEFT OUTER JOIN\n" +
	        "  (SELECT accounting_unit_id acc_unit_id,\n" +
	        "    accounting_unit_office_id\n" +
	        "  FROM fas_mst_acct_units\n" +
	        "  WHERE accounting_unit_office_id IN\n" +
	        "    (SELECT office_id\n" +
	        "    FROM com_mst_offices\n" +
	        "    WHERE office_status_id = 'CL'\n" +
	        "    AND (status_effective_from BETWEEN '01-apr-"+y1+"' AND '31-mar-"+y2+"')\n" +
	        "    )\n" +
	        "  ) b\n" +
	        "ON a.accounting_unit_id = b.acc_unit_id\n" +
	        "LEFT OUTER JOIN\n" +
	        "  (SELECT DECODE(TO_CHAR(status_effective_from), NULL, '', '(Colsed on '\n" +
	        "    || TO_CHAR(status_effective_from)\n" +
	        "    || ')') AS status_effect,\n" +
	        "    office_id\n" +
	        "  FROM com_mst_offices\n" +
	        "  WHERE office_status_id = 'CL'\n" +
	        "  )c\n" +
	        "ON accounting_unit_office_id = office_id\n" +
	        "LEFT OUTER JOIN\n" +
	        "  (SELECT accounting_unit_id acc_unit_id,\n" +
	        "    accounting_unit_office_id\n" +
	        "  FROM fas_mst_acct_units\n" +
	        "  WHERE accounting_unit_office_id IN\n" +
	        "    (SELECT office_id\n" +
	        "    FROM com_mst_offices\n" +
	        "    WHERE office_status_id = 'CR'\n" +
	        "    AND (status_effective_from BETWEEN '01-apr-"+y1+"' AND '31-mar-"+y2+"')\n" +
	        "    )\n" +
	        "  )d\n" +
	        "ON a.accounting_unit_id = d.acc_unit_id\n" +
	        "LEFT OUTER JOIN\n" +
	        "  (SELECT DECODE(TO_CHAR(status_effective_from), NULL, '', '(Opened on '\n" +
	        "    || TO_CHAR(status_effective_from)\n" +
	        "    || ')') AS status_effect,\n" +
	        "    office_id\n" +
	        "  FROM com_mst_offices\n" +
	        "  WHERE office_status_id = 'CR'\n" +
	        "  )e\n" +
	        "ON d.accounting_unit_office_id =e.office_id";
		}
		System.out.println("not in office"+s3);
		query.setText(s3);
		 s=	request.getRealPath("/Reports/gpf_file_upload_offices.jrxml");
	}
	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
	
	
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
	response.setHeader ("Content-Disposition", "attachment;filename=\"gpf_file_upload_offices.pdf\"");
	os.write(JasperManager.printReportToPdf(jasperPrint));
	}
	else if(output.equalsIgnoreCase("excel"))
	{
		response.setContentType("application/vnd.ms-excel");
		response.setHeader ("Content-Disposition", "attachment;filename=\"gpf_file_upload_offices.xls\"");

			JRXlsExporter exporterXLS = new JRXlsExporter(); 
			exporterXLS.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
			exporterXLS.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, bout);
			exporterXLS.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
			exporterXLS.setParameter(JRXlsExporterParameter.IS_AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
			exporterXLS.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
			exporterXLS.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
			exporterXLS.exportReport();
                        System.out.println("hi000");
			//byte[] buf=bout.getBytes();
                        byte[] buf=bout.toByteArray();
			//os.write(buf);
		}
	else if(output.equalsIgnoreCase("html"))
	{
		response.setContentType("text/html");
		response.setHeader ("Content-Disposition", "attachment;filename=\"gpf_file_upload_offices.html\"");
        JRHtmlExporter exporter = new JRHtmlExporter();
        
        exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,  false);
        exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
        exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, bout);
        exporter.exportReport();
		    byte[] buf=bout.toByteArray();
		    os.write(buf);
        /*byte[] buf=bout.getBytes();
		os.write(buf);*/
		//os.write(JasperManager.p(jasperPrint));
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
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doProcess(request, response);
		// TODO Auto-generated method stub
	}

}
