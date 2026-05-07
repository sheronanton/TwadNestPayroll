package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean;



import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class GPF_IMPOUND_SERVLET extends HttpServlet {
    private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
                  response.setContentType(CONTENT_TYPE);
                    System.out.println("servlet called");
                    String strCommand = ""; 
                    String xml="",sxml="",file_type="";
                    PrintWriter pw=response.getWriter();    
                    response.setHeader("Cache-Control","no-cache");
                    Integer OffId=0,accId=0,Ac_mnth=0,Ac_year=0;
                    ArrayList<Object> records=new ArrayList<Object>();
                    ArrayList<Object> trial_amt=new ArrayList<Object>();
                    try
                    {
                      strCommand = request.getParameter("command");      
                      System.out.println("strCommand"+strCommand);
                    }
                    catch(Exception e)
                    {
                      e.printStackTrace();
                    }
                    try{
                  if(strCommand.equals("Show") || strCommand.equals("Error"))
                        {
                        xml="<response><command>Show</command>";
                        OffId=Integer.parseInt(request.getParameter("txtOffId"));
                        accId=Integer.parseInt(request.getParameter("unit_name"));
                        Ac_mnth=Integer.parseInt(request.getParameter("ac_month"));
                        Ac_year=Integer.parseInt(request.getParameter("ac_year"));
                        file_type=request.getParameter("file_type");
                        }
                     String userAgent1 = request.getHeader("User-Agent");
                     String userSeparator1="/";  // default
                     String itemName1="",itemName2="";
                     String filename_path="";
                    if (userAgent1.indexOf("Windows")!=-1)
                     {
                     System.out.println("Comes inside----------");
                       userSeparator1="\\";
                     }  
                     if (userAgent1.indexOf("Linux")!=-1)
                       userSeparator1="/";
                     ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                    if(file_type.equals("s"))
                        filename_path=getServletConfig().getServletContext().getRealPath(rs.getString("Config.SUBSCRIBE_UPLOAD_PATH_VIEW"))+userSeparator1;
                    else
                        filename_path=getServletConfig().getServletContext().getRealPath(rs.getString("Config.WITHDRAW_UPLOAD_PATH_VIEW"))+userSeparator1;
                                       
                    FileRead_Bean fileread=new FileRead_Bean();
                    HttpSession session=request.getSession(true);
                    String updatedby=(String)session.getAttribute("UserId");
                   
                    long l=System.currentTimeMillis();
                    Timestamp ts=new Timestamp(l);
                    records=fileread.getRecords(OffId,accId,Ac_year,Ac_mnth,file_type,filename_path,updatedby,ts,"");
                    
                 //   trial_amt=fileread.getTrialAmt(accId,Ac_year,Ac_mnth,file_type);
                    System.out.println("****Record Size"+records.size());
                    System.out.println("****filetype"+file_type);
                    String title="",title1="";
                    int incr=0;
                     int[][] amt_val=new int[][]{};
                    if(records.size()!=0 ) {
                    if( strCommand.equals("Show")){
                        if(file_type.equals("s")){
                        System.out.println("records**********s"+records);
                        for(int count=1;count<=(Integer)records.get(0);count++)
                            xml=xml+"<title>"+records.get(count)+"</title>";
                        incr=(Integer)records.get(0);
                       
                        for(int l1=incr+1;l1<records.size()-1;l1+=incr){
                        for(int m=0;m<incr;m++){
                                    title="<"+records.get(m+1)+">"; title1="</"+records.get(m+1)+">";
                            String record_Val="";
                                    if(records.get(l1+m)!=null)
                                        record_Val=records.get(l1+m).toString().trim();
                                    if(record_Val.length()==0){                              
                                       record_Val="null";
                                       xml=xml+title +record_Val+ title1;
                                    }
                                    else
                                        xml=xml+title +records.get(l1+m)+ title1;
                        }
                        }
                            xml=xml+"<filetype>Subscribe</filetype>";
                            xml=xml+"<flag>success</flag>";
                        }
                        
                       else{
                            System.out.println("recordds**********w"+records);
                            for(int count=1;count<=(Integer)records.get(0);count++)
                                xml=xml+"<title>"+records.get(count)+"</title>";
                           incr=(Integer)records.get(0);
                              for(int i=incr+1;i<records.size()-1;i+=incr){
                              for(int m=0;m<incr;m++){
                              title="<"+records.get(m+1)+">"; title1="</"+records.get(m+1)+">";
                                String record_Val="";
                              if(records.get(i+m)!=null)
                                record_Val=records.get(i+m).toString().trim();
                              if(record_Val.length()==0){                              
                                 record_Val="null";
                                 xml=xml+title +record_Val+ title1;
                              }
                              else
                                  xml=xml+title +records.get(i+m)+ title1;
                            }
                            }
                            xml=xml+"<filetype>Withdrawl</filetype>";
                            xml=xml+"<flag>success</flag>";
                        }
                   
                     for(int i=0;i<trial_amt.size();i+=2){
                         xml=xml+"<acc_head_code>"+trial_amt.get(i)+"</acc_head_code>";
                         xml=xml+"<curr_mnth_credit>"+trial_amt.get(i+1)+"</curr_mnth_credit>";
                     }
                        xml=xml+"</response>";
                        System.out.println("Xml value in servlet****2 "+xml);
                        pw.print(xml);
                     
                    }
                    
                  }
                  
                  else {
                        xml=xml+"<flag>NoRecord</flag>";
                        pw.print(xml);
                  }
                        System.out.println("Xml value in servlet***1 "+xml);
                 }
                catch(Exception e){        
                    System.out.println("exception in the failure of load"+ e);
                    xml=xml+"<flag>failure</flag>";
                    pw.print(xml);
                }
               
              
          }
    }



                            
                            
                            
                            
                            
                           