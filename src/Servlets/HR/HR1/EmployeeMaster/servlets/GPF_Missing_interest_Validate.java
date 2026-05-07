package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

import Servlets.HR.HR1.EmployeeMaster.Reports.EnglishNumberToWords;
import Servlets.Security.classes.UserProfile;

/**
 * Servlet implementation class GPF_Missing_interest_Validate
 */
public class GPF_Missing_interest_Validate extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GPF_Missing_interest_Validate() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
    	Connection con2=null;
        Connection con=null;
        Connection con1=null;
        //int rs=null;
        ResultSet rs2=null;
        ResultSet rs3=null;
        ResultSet rs4=null;
        ResultSet rs5=null;
        ResultSet rs=null;
        PreparedStatement ps1=null;
        PreparedStatement ps=null;
        PreparedStatement ps2=null;
        java.sql.Statement st=null;
    	   int empid=0;
    	   long l=System.currentTimeMillis();
           java.sql.Timestamp ts=new java.sql.Timestamp(l);
           String ConnectionString="";
           String strDriver="",strdsn="",strhostname="",strportno="",strsid="",strdbusername="",strdbpassword="";
    	   String updatedby="",slip_finyear="";
           try {
                       
                                    ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                                  

                                   strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                                     strdsn=rs1.getString("Config.DSN");
                                     strhostname=rs1.getString("Config.HOST_NAME");
                                     strportno=rs1.getString("Config.PORT_NUMBER");
                                     strsid=rs1.getString("Config.SID");
                                     strdbusername=rs1.getString("Config.USER_NAME");
                                     strdbpassword=rs1.getString("Config.PASSWORD");
//                                    ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                                     ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                                     Class.forName(strDriver.trim());
                                    con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                                   // con1=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                                   // con2=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());    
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
                               	      
                                 //	    System.out.println("user id::"+empProfile.getEmployeeId());
                                 	    empid=empProfile.getEmployeeId(); 
                                 	    updatedby=(String)session.getAttribute("UserId");
                                  //     System.out.println("user id..."+updatedby);
                                      
                                       
                                 	    if(session==null)
                                       {
                                           System.out.println(request.getContextPath()+"/index.jsp");
                                           response.sendRedirect(request.getContextPath()+"/index.jsp");

                                       }
                                 //      System.out.println(session);

                                   }catch(Exception e)
                                   {
                                   System.out.println("Redirect Error :"+e);
                                   }
    //  System.out.println("------------My Java called----------------");
      String strCommand="";                
      try {
          strCommand=request.getParameter("Command");
      }                
      catch(Exception e) {
          System.out.println("Exception in assigning..."+e);
      }

    	//gpf_no=4081;
      if(strCommand.equalsIgnoreCase("validate")){
    	try{
    		int jrnl=0,serial=0;
    		
    		jrnl=Integer.parseInt(request.getParameter("jrnl"));
    		
    		ps=con.prepareStatement("select SERIAL_NO from HRM_GPF_MISSING_CR_DB_CON where HO_JRNL_MST_ID="+jrnl);
    		  rs3=ps.executeQuery();
    		  while(rs3.next())
    		  {
    		serial=rs3.getInt("SERIAL_NO");
    		ps=con.prepareStatement("update HRM_GPF_MISSING_INTEREST set PROCESS_FLOW_STATUS_ID='FR' where SERIAL_NO="+serial);
           
            ps.executeUpdate();
            ps=con.prepareStatement("update HRM_GPF_MISSING_INT_MNTH_WISE set PROCESS_FLOW_STATUS_ID='FR' where SERIAL_NO="+serial);
            
            ps.executeUpdate();
    		  }
            //rs.close();
            ps.close();          
    	}
    	catch(SQLException e)
    	{
    		 System.out.println("----------------Error in gpf_no");
    		e.printStackTrace();
    	}
    }
    else if(strCommand.equalsIgnoreCase("report")){
    	int jrnl=0,rel_year=0;String report_status="",fin_years="";
    	 try {
    		 jrnl=Integer.parseInt(request.getParameter("jrnl").replaceAll(" ",""));
    		 rel_year=Integer.parseInt(request.getParameter("rel_year").replaceAll(" ",""));
    		 fin_years=request.getParameter("fin_years");
    		 report_status=request.getParameter("report");
         }                
         catch(Exception e) {
             System.out.println("Exception in assigning..."+e);
         }
        // System.out.println("rel_year  >>>>>>>>>>>>>"+rel_year);
         int serial_no=0,jrnl_id=0,intmnth=0,intyear=0;
         String Fin_year="'"+Integer.toString((rel_year-1))+"-"+Integer.toString(rel_year)+"'",fin_year11=Fin_year,fin_year12="'Fin'";
        // System.out.println("fin_years*****  >>>>>>>>>>>>>"+Fin_year);
         fin_years=fin_years.replaceAll(" ","");
         if(fin_years.length()>0){
         fin_years=fin_years.substring(0,fin_years.length()-1);
         Fin_year=fin_years;
         fin_year11=Fin_year.substring(0,11);
         if(fin_years.length()>13)
         {
         fin_year12=Fin_year.substring(12,Fin_year.length());
       //  System.out.println("fin_years  >>>>>>>>>>>>>"+fin_year12);
         fin_year12=fin_year12.replaceAll(","+fin_year11,"");
         fin_year12=fin_year12.replaceAll(fin_year11+",","");
         fin_year12=fin_year12.replaceAll(fin_year11,"");
         if(fin_year12.length()<2){
        	 fin_year12="'Fin'";
         }
       //  System.out.println("fin_years  ???>>>>>>"+fin_year12);
         }
         }
         try{
        	 st=con.createStatement();
        	 rs2=st.executeQuery("select * from HRM_GPF_Missing_CR_DB_CON where HO_JRNL_MST_ID="+jrnl+" order by serial_no");
        	 if(rs2.next()){
        		 intmnth=rs2.getInt("int_calculated_month");
     		  	intyear=rs2.getInt("int_calculated_Year");
     		  	if(intmnth>0){
     		  	if(intmnth>=4)
     		  		slip_finyear=intyear+"-"+(intyear+1);
     		  	if(intmnth<4)
     		  		slip_finyear=(intyear-1)+"-"+intyear;
     		  	}
        		// slip_finyear=rs2.getString("SLIP_ISSUED_FIN_YEAR");
        	 }
         }catch (Exception e){
        	 e.printStackTrace();
         }
         //'1990-1991','1991-1992','1992-1993','1993-1994','1994-1995','1995-1996','1996-1997','1997-1998','1998-1999','1999-2000','2000-2001','2001-2002','2002-2003','2003-2004','1990-1991'
        //System.out.println("fin_years  >>>>>>>>>>>>>"+Fin_year);
                   File reportFile=null;
                   String optbase=request.getParameter("cmbReportType");
                   try {
                        reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/View_Missing_Interest_Balance.jasper"));
                        String path = getServletContext().getRealPath("/WEB-INF/ReportSrc/View_Missing_Interest_Balance.jasper") + 
                    File.separator;
                    String path1=getServletContext().getRealPath("/WEB-INF/ReportSrc")+File.separator;
                 if (!reportFile.exists())
                    throw new JRRuntimeException("File J not found. The report design must be compiled first.");      
                    JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                    Map map=new HashMap();
                 /*   System.out.println("fin_year "+Fin_year);
                    System.out.println("fin_year11 "+fin_year11);
                    System.out.println("fin_year12 "+fin_year12);
                    System.out.println("journal_id "+Integer.toString(jrnl));
                    System.out.println("SUBREPORT_DIR "+path1);
                    System.out.println("report_status "+report_status);
                    System.out.println("slip_finyear "+slip_finyear);*/
                    
                    map.put("fin_year",Fin_year);
                    map.put("fin_year11",fin_year11);
                    map.put("fin_year12",fin_year12);
                    map.put("journal_id",Integer.toString(jrnl));
                    map.put("SUBREPORT_DIR",path1);
                    map.put("report_status",report_status);
                    map.put("slip_finyear",slip_finyear);
                    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, con);
                    String rtype= request.getParameter("rtype");
                    if (rtype.equalsIgnoreCase("HTML"))   
                    {
                                response.setContentType("text/html");
                                response.setHeader ("Content-Disposition", "attachment;filename=\"View_Missing_Interest_Balance.html\"");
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
                                response.setHeader ("Content-Disposition", "attachment;filename=\"View_Missing_Interest_Balance.pdf\"");
                                OutputStream out = response.getOutputStream();
                                out.write(buf, 0, buf.length);
                                out.close();
                    }
                    else      if (rtype.equalsIgnoreCase("EXCEL"))   
                    {
                    
                            response.setContentType("application/vnd.ms-excel");
                             response.setHeader ("Content-Disposition", "attachment;filename=\"View_Missing_Interest_Balance.xls\"");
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
                             response.setHeader ("Content-Disposition", "attachment;filename=\"View_Missing_Interest_Balance.txt\"");
                             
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

    	//System.out.println("BYE BYE----------------C U-------------------------"); 
        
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
