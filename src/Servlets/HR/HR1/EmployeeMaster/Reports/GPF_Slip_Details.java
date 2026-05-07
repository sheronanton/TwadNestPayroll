package Servlets.HR.HR1.EmployeeMaster.Reports;

import Servlets.Security.classes.UserProfile;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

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


public class GPF_Slip_Details extends HttpServlet {
        private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
   
   
    
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
    }
    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {response.setContentType(CONTENT_TYPE);
        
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

//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
                        System.out.println(request.getContextPath()+"/index.jsp");
                        response.sendRedirect(request.getContextPath()+"/index.jsp");

                    }
                    System.out.println(session);

                }catch(Exception e)
                {
                System.out.println("Redirect Error :"+e);
                }
        PrintWriter out = response.getWriter();
        response.setContentType("text/xml");
        response.setHeader("Cache-Control","no-cache");
        System.out.println("'Office specific Report");
        String xml="";
        String strCommand="";
        
        try {
            strCommand=request.getParameter("Command");
            System.out.println("assign....."+strCommand);
           
        }
        
        catch(Exception e) {
            System.out.println("Exception in assigning..."+e);
        }
        
        HttpSession session=request.getSession(false);
        ResultSet rs1=null;
        PreparedStatement ps1=null;
        ResultSet rs=null;
        PreparedStatement ps=null;

        int offid1=0;
        int user_offid=0;
        int emp_offid=0;
        String off_level="";
        String emp_statid="",strGPF;
        int strEmpId=0,gpf_no;
        UserProfile up=null;
        up=(UserProfile)session.getAttribute("UserProfile");   
        
        
        String  profile=(String)session.getAttribute("profile");
        
       
        
        if(strCommand.equalsIgnoreCase("Existg")) {
            System.out.println("------------");
            
            
             strGPF=request.getParameter("EmpGPF");
             gpf_no=Integer.parseInt(strGPF);
            System.out.println("GPF..."+strGPF);
           // strEmpId=Integer.parseInt(request.getParameter("EmpID"));
            xml="<response><command>Existg</command>";
            System.out.println(xml);
            
            try
            {         
            
                System.out.println("inside try");
               // System.out.println("employee id..."+strEmpId); 
                System.out.println("123");
                
            /*
                UserProfile up=null;
                up=(UserProfile)session.getAttribute("UserProfile");   */
                System.out.println("user login id..."+up.getEmployeeId());
                boolean flag=true;
                System.out.println("flag");
              
                
            /*    
                try
                {
                ps=connection.prepareStatement("SELECT EMPLOYEE_ID FROM HRM_MST_EMPLOYEES WHERE EMPLOYEE_ID=?");
                ps.setInt(1,strEmpId);                
                rs=ps.executeQuery();   
                }
                catch(Exception e)
                {
                  System.out.println(e.getMessage());
                }
                
                if(!rs.next())
                {      
                
                   xml=xml+"<flag>failure</flag>";
                   flag=false;   
                   
                }
                */
              System.out.println("inside flag");
                  
                try {         
                	
                	ps=connection.prepareStatement(  "select e.employee_id,e.employee_name||' '||e.EMPLOYEE_INITIAL as employee_name,e.gpf_no,decode(e.dob,null,'',e.dob) as dob,e.designation_id,e.offid,e.office_name,decode(f.designation,null,'',f.designation) as designation from \n" + 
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
                 /**  ps=connection.prepareStatement("select gpfno,emp_name,desig,dob,initial1,emp_name  from emp_cat where gpfno=?");                              
                   ps.setString(1,strGPF);
                   rs=ps.executeQuery();   */           
                   if(rs.next())  
                   {
						System.out.println("inside employee details");
						String strEmpName=rs.getString("employee_name");
						int strEmpGpf=rs.getInt("gpf_no");
						xml=xml+"<flag>success</flag>";
						xml=xml+"<EmpName>"+strEmpName+"</EmpName><EmpGpf>"+strEmpGpf+"</EmpGpf>";
						xml=xml+"<dob>"+rs.getString("dob")+"</dob>"; 
                    }
                    else {
                                xml=xml+"<flag>failure</flag>";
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
        xml=xml+"</response>";
        
       out.println(xml);
       System.out.println(xml);
    }
    public void doPost(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, IOException {
                      System.out.println("hello");
        Connection connection=null;
        ResultSet rs1=null;
        PreparedStatement ps=null;
        int cnt=0;
        String nominee1=null,nominee2=null,nominee3=null;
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

//                         ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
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
                        System.out.println(request.getContextPath()+"/index.jsp");
                        response.sendRedirect(request.getContextPath()+"/index.jsp");

                    }
                    System.out.println(session);

                }catch(Exception e)
                {
                System.out.println("Redirect Error :"+e);
                }
                      
                      
              //  String s=request.getParameter("txtseloff");
                
             //   System.out.println(s);
                      //String[] val=request.getParameterValues("sel");
                      //String s=request.getParameter("txtseloff");
                    /*  for(int i=0;i<val.length;i++)
                      {
                           s=s+val[i];
                          if(i<val.length-1)
                              s=s+",";  
                      
                      }*/
                    //  System.out.println(s);
                      
               // JasperDesign jasperDesign = null;
                String gpfno=request.getParameter("gpf");
                String fin_year=request.getParameter("fin_year");
               try
               {
                ps=connection.prepareStatement("select GPFNO ,trim(NOMENEE1) as NOMENEE1,trim(RELA1) as RELA1,case when NOMENEE1 is null and RELA1 is null then '' \n" + 
                "     else  initcap(NOMENEE1)||' - '|| initcap(RELA1) end as NOMENEE_1, trim(NOMENEE2) as NOMENEE2,trim(RELA2) as RELA2,\n" + 
                "     case when NOMENEE2 is null and RELA2 is null then '' \n" + 
                "     else  initcap(NOMENEE2)||' - '|| initcap(RELA2) end as NOMENEE_2,\n" + 
                "     trim(NOMENEE3) as NOMENEE3,trim(RELA3) as RELA3,\n" + 
                "     case when NOMENEE3 is null and RELA3 is null then '' \n" + 
                "     else initcap(NOMENEE3)||' - '|| initcap(RELA3) end as NOMENEE_3\n" + 
                "     from NOMINEE where gpfno=? and fin_year=?");                              
                               
                               
                              ps.setString(1,gpfno);
                              ps.setString(2, fin_year);
                              rs1=ps.executeQuery(); 
                              while(rs1.next()) {
                                  nominee1=rs1.getString("NOMENEE_1");
                                  nominee2=rs1.getString("NOMENEE_2");
                                  nominee3=rs1.getString("NOMENEE_3");
                              }
                              if(!nominee2.equals(null)||!nominee2.equals("null"))
                              {
                              if(!nominee3.equals(null)||!nominee3.equals("null"))
                                   nominee2=nominee2+","+nominee3;
                              }
                                   System.out.println("nominee3"+nominee3);
                                    
               }
               catch(Exception e) {
                   System.out.println("Exception"+ e);
               }
               
                   
               
               System.out.println("gpfno"+gpfno);
                File reportFile=null;
               // Map map=null;
                //String deptid=request.getParameter("txtDept_Id");
               // System.out.println("Dept id:"+deptid);
                
                String optbase=request.getParameter("cmbReportType");
                System.out.println("Option Selected:"+optbase);
                try {
                    System.out.println("calling servlet");
                    ps=connection.prepareStatement("select GPFNO,count(*) as cnt from slippr where gpfno=? and fin_year=? group by GPFNO ");
                    ps.setString(1,gpfno);
                    ps.setString(2, fin_year);
                    rs1=ps.executeQuery();
                    if(rs1.next()) {
                      cnt= rs1.getInt("cnt");
                      
                    }
                    if(cnt<19)
                    {
                        reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/General_provident_fund_new_more.jasper"));
                    }  
                    else
                        reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/General_provident_fund_new.jasper"));
                        System.out.println("reportFile"+reportFile);
                    System.out.println(reportFile.getAbsolutePath());
               
                    String path = 
                getServletContext().getRealPath("/WEB-INF/ReportSrc") + 
                File.separator;
            System.out.println("path="+path);
            System.out.println("test1"+fin_year.substring(0,4)+gpfno);
            System.out.println("test1"+fin_year.substring(5)+gpfno);
                 String from="OPENING BALANCE AS ON 1-4-"+  fin_year.substring(0,4);
                 String to="CLOSING BALANCE OF 31-3-"+fin_year.substring(5);
                 String heading="GENERAL PROVIDENT FUND STATEMENT OF ACCOUNTS FOR THE YEAR "+fin_year;
                   // }
               // reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/RelievalTransferDetails.jasper"));
                if (!reportFile.exists())
                throw new JRRuntimeException("File J not found. The report design must be compiled first.");
              
                JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
                Map map=null;
                map = new HashMap();
               map.put("gpfno",gpfno);
               map.put("nominee",nominee1);
               map.put("nominee1",nominee2);
               map.put("fin_year", fin_year); 
               map.put("from", from);
               map.put("to", to);
               map.put("heading",heading);
               /*  get the values  */
               System.out.println("test1");
           
               System.out.println("gpfno :"+gpfno);
              
               
              /* if(ppath!=)
               {}*/
               
               
              // map.put("gpfno",gpfno);
            //   map.put("ppath",ppath);
               
               JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);
                
                String rtype= request.getParameter("cmbReportType");
                if (rtype.equalsIgnoreCase("HTML"))   
                {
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
                else      if (rtype.equalsIgnoreCase("PDF"))   
                {
                            byte buf[] = 
                              JasperExportManager.exportReportToPdf(jasperPrint);
                            response.setContentType("application/pdf");
                            response.setContentLength(buf.length);
                           // response.setHeader("content-disposition", "inline;filename=OpenActionItems.pdf");
                           //response.setContentType("application/force-download");
                        
                            response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.pdf\"");
                            OutputStream out = response.getOutputStream();
                            out.write(buf, 0, buf.length);
                            out.close();
                }
                else      if (rtype.equalsIgnoreCase("EXCEL"))   
                {
                
                        response.setContentType("application/vnd.ms-excel");
                         response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.xls\"");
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
                         response.setHeader ("Content-Disposition", "attachment;filename=\"General_provident_fund.txt\"");
                         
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
