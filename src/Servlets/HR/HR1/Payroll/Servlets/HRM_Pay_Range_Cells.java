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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.catalina.connector.Request;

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

public class HRM_Pay_Range_Cells extends HttpServlet 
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
    	 Connection con=null;
         Statement statement=null;    
         ResultSet rs=null;
         PreparedStatement ps=null;
         response.setContentType("text/xml");
         PrintWriter pw=response.getWriter();   
         String strCommand = "",ApplicableElement="",sql = null; 
         String xml="";
         ArrayList columnsList=new ArrayList();
         ArrayList columnsIDList=new ArrayList();
         ArrayList columnsRemarks=new ArrayList();
         ArrayList rowsList=new ArrayList();
         ArrayList rowsIDList=new ArrayList();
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
             ResourceBundle rss=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
               String ConnectionString="";
               String strDriver=rss.getString("Config.DATA_BASE_DRIVER");
               String strdsn=rss.getString("Config.DSN");
               String strhostname=rss.getString("Config.HOST_NAME");
               String strportno=rss.getString("Config.PORT_NUMBER");
               String strsid=rss.getString("Config.SID");
               String strdbusername=rss.getString("Config.USER_NAME");
               String strdbpassword=rss.getString("Config.PASSWORD");
//               ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
               ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

               Class.forName(strDriver.trim());
               con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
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
        String values="",Myqry="",rvalue="";
        String userid=(String)session.getAttribute("UserId");
        System.out.println("session id is:"+userid);
        String updatedby=(String)session.getAttribute("UserId");

        if(strCommand.equalsIgnoreCase("Get"))
        {
        	ApplicableElement=request.getParameter("ApplicableElement");
        	try{
        		ps=con.prepareStatement("select PAY_RANGE_START||'-'||PAY_RANGE_END as pay_range, PAY_RANGE_CODE from HRM_PAY_RANGE_ROWS_MST where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by PAY_RANGE_START" );
        		rs=ps.executeQuery();
        		while(rs.next())
                  {
                  rowsList.add(rs.getString("pay_range"));
                  rowsIDList.add(rs.getString("PAY_RANGE_CODE"));
                  }rs.close();
                  ps.close();
        	}catch(Exception e)
            {
                     e.printStackTrace();
            }
            try{
               ps=con.prepareStatement("select CLASS_DESC,CLASS_CODE,CLASS_REMARKS from HRM_PAY_RANGE_COLUMNS_MST  where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by CLASS_DESC" );
               rs=ps.executeQuery();
               while(rs.next())
               {
                  columnsList.add(rs.getString("CLASS_DESC"));
                  columnsIDList.add(rs.getString("CLASS_CODE"));
                  columnsRemarks.add(rs.getString("CLASS_REMARKS"));
               }rs.close();
                ps.close();
         }catch(Exception e)
         {
                     e.printStackTrace();
         }
        xml="<table id='tList' cellspacing='2' cellpadding='3' border='1' width='89%' align='center'> <tr class=\'tdH\'> ";
        xml+="  <th></th>";
         for(int i=0;i<columnsList.size();i++)
         {
        	 xml+="<th>"+columnsList.get(i)+"<br>"+"("+columnsRemarks.get(i)+")"+"<input type=\"hidden\" id=\"th"+(i+1)+"\" value=\""+columnsIDList.get(i)+"\" name=\"th"+(i+1)+"\"></input></th>";
         } 
         xml+="</tr>";
         for(int i=0;i<rowsIDList.size();i++)
         {
          if(i%2==0)
          {
        	  xml+="<tr class=\"table\"><td>"+rowsList.get(i)+"<input type=\"hidden\" id=\"td"+(i+1)+"\" value=\""+rowsIDList.get(i)+"\" name=\"td"+(i+1)+"\"></input></td>";
         	  for(int j=0;j<columnsList.size();j++)
         {
         Myqry="Select CELL_VALUE From HRM_PAY_RANGE_CELLS_MST where CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsIDList.get(i).toString()+"'";
      //System.out.println(">>> "+Myqry);
         try{
                            ps=con.prepareStatement(Myqry);
                            rs=ps.executeQuery();
                          if(rs.next())
                          {
                          values=rs.getString("CELL_VALUE");     
                          
                          if(values==null)
                        	  values="";
//                          else if(values=="null")
//                        	  values="";
//                          else if(values.equalsIgnoreCase(null))
//                        	  values="";
//                          else if(values.equalsIgnoreCase("null"))
//                        	  values="";
//                          else if(values.length()==0)
//                        	  values="";
                         //System.out.println("values >>> "+values);
                          }rs.close();
                          ps.close();
                 }catch(Exception e)
                             {
                             e.printStackTrace();
                             } 
                 xml+="<td><input type=\"text\" id=\""+rowsIDList.get(i)+""+columnsIDList.get(j)+"\" value=\""+values+"\" name=\""+rowsIDList.get(i)+""+columnsIDList.get(j)+"\" maxlength=\"5\" onkeypress=\"return  numbersonly1(event,this)\" size=\"6\"></input></td>";
         		}
         	 xml+="</tr>";
         		}
         		else{
         		
         			xml+="<tr bgcolor=\"#C3FDB8\"><td>"+rowsList.get(i)+"<input type=\"hidden\" id=\"td"+(i+1)+"\" value=\""+rowsIDList.get(i)+"\" name=\"td"+(i+1)+"\"></input></td>";
         		for(int j=0;j<columnsList.size();j++)
         {
         //Myqry="Select CELL_VALUE From HRM_PAY_RANGE_CELLS_MST where CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'";
         
         Myqry="Select CELL_VALUE From HRM_PAY_RANGE_CELLS_MST where CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsIDList.get(i).toString()+"'";
       System.out.println(">>> "+Myqry);
         try{
                            ps=con.prepareStatement(Myqry);
                            rs=ps.executeQuery();
                          if(rs.next())
                          {
                          values=rs.getString("CELL_VALUE");
                          }rs.close();
                          ps.close();
                 }catch(Exception e)
                             {
                             e.printStackTrace();
                             } 
                 xml+="<td><input type=\"text\" id=\""+rowsIDList.get(i)+""+columnsIDList.get(j)+"\" value=\""+values+"\" name=\""+rowsIDList.get(i)+""+columnsIDList.get(j)+"\" maxlength=\"5\" onkeypress=\"return  numbersonly1(event,this)\" size=\"6\"></input></td>";
         		}
         		xml+="</tr>";
         		}
         
          }
         xml+="</table>";
         }
        else if(strCommand.equalsIgnoreCase("updates")){
        	System.out.println("updates>>> ");
        	xml="<response>";
        	ApplicableElement=request.getParameter("ApplicableElement");
       	 try{
                ps=con.prepareStatement("select PAY_RANGE_CODE from HRM_PAY_RANGE_ROWS_MST where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by PAY_RANGE_START" );
              rs=ps.executeQuery();
            while(rs.next())
            {
            rowsList.add(rs.getString("PAY_RANGE_CODE"));
            }rs.close();
            ps.close();
   }catch(Exception e)
               {
               e.printStackTrace();
               }
               try{
                ps=con.prepareStatement("select CLASS_DESC,CLASS_CODE from HRM_PAY_RANGE_COLUMNS_MST  where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by CLASS_DESC" );
              rs=ps.executeQuery();
            while(rs.next())
            {
            columnsList.add(rs.getString("CLASS_DESC"));
            columnsIDList.add(rs.getString("CLASS_CODE"));
            }rs.close();
            ps.close();
   }catch(Exception e)
   {
       e.printStackTrace();
   } 
   try{
   for(int i=0;i<rowsList.size();i++)
   {
   for(int j=0;j<columnsList.size();j++)
   {
   Myqry = "Select CELL_VALUE From HRM_PAY_RANGE_CELLS_MST where CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'";
  // System.out.println(">>> "+Myqry);
   try{
                      ps=con.prepareStatement(Myqry);
                      rs=ps.executeQuery();
                    if(rs.next())
                    {
                  try{
               	   try {
               		   rvalue=request.getParameter(rowsList.get(i).toString()+columnsIDList.get(j).toString())!=null?request.getParameter(rowsList.get(i).toString()+columnsIDList.get(j).toString()).trim():"0";
               		   if(rvalue=="null")
           				   rvalue=null;
               		   if(rvalue.length()==0)
           				   rvalue=null;
                      }                
                      catch(Exception e) {
                   	  // rvalue="0";
                          System.out.println("Exception in assigning..."+e);
                      }
               	  // System.out.println("RValue ...."+rvalue);
                 System.out.println("update HRM_PAY_RANGE_CELLS_MST set CELL_VALUE="+rvalue+", UPDATED_BY_USER_ID='"+userid+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_STATUS_ID='FR' where  CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'");
               	   ps=con.prepareStatement("update HRM_PAY_RANGE_CELLS_MST set CELL_VALUE="+rvalue+", UPDATED_BY_USER_ID='"+userid+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_STATUS_ID='FR' where  CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'");
                   rs=ps.executeQuery();
                  }catch(Exception e)
                  {
                      e.printStackTrace();
                  }
                    }
                    else{
                   	 try{
                     	   rvalue=rowsList.get(i).toString()+columnsIDList.get(j).toString();
                     	   System.out.println("rvalue=" +rvalue);
                     	   ps=con.prepareStatement("insert into HRM_PAY_RANGE_CELLS_MST (PAY_RANGE_CODE,CLASS_CODE,CELL_VALUE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_STATUS_ID) values('"+rowsList.get(i).toString()+"','"+columnsIDList.get(j).toString()+"',"+request.getParameter(rvalue)+",'"+userid+"',clock_timestamp(),'FR')");
                           rs=ps.executeQuery();
                        }catch(Exception e)
                        {
                            e.printStackTrace();
                        } 
                    }rs.close();
                    ps.close();
           }catch(Exception e)
           {
              e.printStackTrace();
           }
        }
   }xml+="<status>success</status></response>";}catch(Exception e)
   {
	   xml+="<status>failed</status></response>";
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
//             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

             Class.forName(strDriver.trim());
             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
         }
         catch(Exception e) {
             System.out.println("Exception in connection..."+e);
         }   String userid="";
                  try
                 {
                     HttpSession session=request.getSession(false);
                     if(session==null)
                     {
                      //   System.out.println(request.getContextPath()+"/index.jsp");
                         response.sendRedirect(request.getContextPath()+"/index.jsp");
                     }
                     userid=(String)session.getAttribute("UserId");
                   //  System.out.println(session);
                 }catch(Exception e)
                 {
                 System.out.println("Redirect Error :"+e);
                 }  
                 String output="",rvalue="",ApplicableElement=""; 
                 Connection con=null;
                 ResultSet rs=null;
                 PreparedStatement ps=null;
                 try
                 {
                          // System.out.println("hiiiiiiiiiiiiiiiiiiiiiiiiii");
                           ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
                           String ConnectionString="";
                           String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
                           String strdsn=rs1.getString("Config.DSN");
                           String strhostname=rs1.getString("Config.HOST_NAME");
                           String strportno=rs1.getString("Config.PORT_NUMBER");
                           String strsid=rs1.getString("Config.SID");
                           String strdbusername=rs1.getString("Config.USER_NAME");
                           String strdbpassword=rs1.getString("Config.PASSWORD");
//                           ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
                           ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

                           Class.forName(strDriver.trim());
                            con=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());
                            System.out.println("connected");
                 }
                 catch(Exception e)
                 {
                   System.out.println("Exception in connection...."+e);
                 }
                 ArrayList columnsList=new ArrayList();
                 ArrayList columnsIDList=new ArrayList();
                 ArrayList rowsList=new ArrayList();
                 try {
                     output=request.getParameter("output");
                     ApplicableElement=request.getParameter("ApplicableElement");
                 }                
                 catch(Exception e) {
                     System.out.println("Exception in assigning..."+e);
                 }
                 if(output.equalsIgnoreCase("update")){
                	 PrintWriter pw=response.getWriter();   
                	 response.setContentType("text/html");
                	 try{
                         ps=con.prepareStatement("select PAY_RANGE_CODE from HRM_PAY_RANGE_ROWS_MST where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by PAY_RANGE_START" );
                       rs=ps.executeQuery();
                     while(rs.next())
                     {
                     rowsList.add(rs.getString("PAY_RANGE_CODE"));
                     }rs.close();
                     ps.close();
            }catch(Exception e)
                        {
                        e.printStackTrace();
                        }
                        try{
                         ps=con.prepareStatement("select CLASS_DESC,CLASS_CODE from HRM_PAY_RANGE_COLUMNS_MST  where PROCESS_FLOW_STATUS_ID='FR' and APPLICABLE_ELEMENT_ID='"+ApplicableElement+"' order by CLASS_DESC" );
                       rs=ps.executeQuery();
                     while(rs.next())
                     {
                     columnsList.add(rs.getString("CLASS_DESC"));
                     columnsIDList.add(rs.getString("CLASS_CODE"));
                     }rs.close();
                     ps.close();
            }catch(Exception e)
                        {
                        e.printStackTrace();
                        } 
            for(int i=0;i<rowsList.size();i++)
            {
            for(int j=0;j<columnsList.size();j++)
            {
            String Myqry = "Select CELL_VALUE From HRM_PAY_RANGE_CELLS_MST where CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'";
            //System.out.println(">>> "+Myqry);
            try{
                               ps=con.prepareStatement(Myqry);
                               rs=ps.executeQuery();
                             if(rs.next())
                             {
                           try{
                        	   try {
                        		   rvalue=request.getParameter(rowsList.get(i).toString()+columnsIDList.get(j).toString())!=null?request.getParameter(rowsList.get(i).toString()+columnsIDList.get(j).toString()).trim():"0";
                        		   if(rvalue=="null")
                    				   rvalue=null;
                        		   if(rvalue.length()==0)
                    				   rvalue=null;
                               }                
                               catch(Exception e) {
                            	  // rvalue="0";
                                   System.out.println("Exception in assigning..."+e);
                               }
                        	  // System.out.println("RValue ...."+rvalue);
                        	  // System.out.println("update HRM_PAY_RANGE_CELLS_MST set CELL_VALUE="+rvalue+", UPDATED_BY_USER_ID='"+userid+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_STATUS_ID='FR' where  CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'");
                        	   ps=con.prepareStatement("update HRM_PAY_RANGE_CELLS_MST set CELL_VALUE="+rvalue+", UPDATED_BY_USER_ID='"+userid+"',UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_STATUS_ID='FR' where  CLASS_CODE='"+columnsIDList.get(j).toString()+"' and PAY_RANGE_CODE='"+rowsList.get(i).toString()+"'");
                               rs=ps.executeQuery();
                           }catch(Exception e)
                           {
                               e.printStackTrace();
                               }
                             }
                             else{
                            	 try{
                              	   rvalue=rowsList.get(i).toString()+columnsIDList.get(j).toString();
                              	   ps=con.prepareStatement("insert into HRM_PAY_RANGE_CELLS_MST (PAY_RANGE_CODE,CLASS_CODE,CELL_VALUE,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_STATUS_ID) values('"+rowsList.get(i).toString()+"','"+columnsIDList.get(j).toString()+"',"+request.getParameter(rvalue)+",'"+userid+"',clock_timestamp(),'CR')");
                                     rs=ps.executeQuery();
                                 }catch(Exception e)
                                 {
                                     e.printStackTrace();
                                     } 
                            	 
                             }rs.close();
                             ps.close();
                    }catch(Exception e)
                                {
                                e.printStackTrace();
                                }
                 }
            }
            try{
            	//pw.println("<%@ page contentType=\"text/html;charset=windows-1252\"%>");
            	pw.println("<HTML>");
            	pw.println("<head>");
            	pw.println("<link href=\"../../../../css/Sample3.css\" rel=\"stylesheet\" media=\"screen\" />");
            	pw.println("<script type=\"text/javascript\">function cal(){" +
            			"alert(\"Updated Succesfully\");" +
            			"document.CadreForm.action=\"HRM_Pay_Range_Cells?output=gotojsp\";" +
            			 "document.CadreForm.method=\"post\";" +
            			 " document.CadreForm.submit();" +
            			 "}" +
            			 "</script>");    
            	pw.println("</head>");
            	pw.println("<body onload=\"cal()\">");
            	pw.println("<form name=\"CadreForm\" id=\"CadreForm\">");
            	pw.println("</form>");
            //	pw.println("<% response.sendRedirect(request.getContextPath()+\"/org/hrms/payroll/jsp/HRM_Pay_Range_Cells.jsp\");%>");
            	pw.println("</body>");
            	pw.println("</HTML>");
            	
                // RequestDispatcher ree =request.getRequestDispatcher("/org/hrms/payroll/jsp/HRM_Pay_Range_Cells.jsp");
               //  ree.forward(request, response);
               //  return ;
            }catch(Exception e)
            {
                e.printStackTrace();
            }
                }
                 else if(output.equalsIgnoreCase("gotojsp")){
                	 response.sendRedirect(request.getContextPath()+"/org/hrms/payroll/jsp/HRM_Pay_Range_Cells.jsp"); 
                 }
                 else{
                 try{
             		Map parameters = new HashMap();
             		String s = "",MyQry="";
             		MyQry="Select Pay_Range_Start, Pay_Range_End, Pay_Range_Code,Pay_Element_Name,Class_Desc,Cell_Value From(" +
             				"Select Pay_Range_Start, Pay_Range_End, Pay_Range_Code,Applicable_Element_Id From Hrm_Pay_Range_Rows_Mst " +
             				" Where Process_Flow_Status_Id='FR' And Applicable_Element_Id='"+ApplicableElement+"')Aa Left Outer Join " +
             				"(Select Class_Desc,Class_Code,Applicable_Element_Id From Hrm_Pay_Range_Columns_Mst " +
             				" Where Process_Flow_Status_Id='FR' And Applicable_Element_Id='"+ApplicableElement+"')Bb On Bb.Applicable_Element_Id=Aa.Applicable_Element_Id " +
             				" Left Outer Join (Select Pay_Range_Code,Class_Code,Cell_Value From Hrm_Pay_Range_Cells_Mst " +
             				")Cc On  Cc.Pay_Range_Code=Aa.Pay_Range_Code and Cc.Class_Code=Bb.Class_Code  Left Outer Join " +
             				"(Select Pay_Element_Id,Pay_Element_Name From Hrm_Pay_Elements_Mst)dd on dd.Pay_Element_Id=aa.Applicable_Element_Id or dd.Pay_Element_Id=bb.Applicable_Element_Id order by Pay_Range_Start";
             		s=request.getRealPath("/Reports/HRM_Pay_Range_Cells_Cross.jrxml");
             		output=request.getParameter("output");
             	JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
             //   System.out.println(MyQry);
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
             	response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Values.pdf\"");
             	os.write(JasperManager.printReportToPdf(jasperPrint));
             	os.close();
             	}
             	else if(output.equalsIgnoreCase("excel"))
             	{
             		response.setContentType("application/vnd.ms-excel");
             		response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Values.xls\"");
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
             		 response.setHeader ("Content-Disposition", "attachment;filename=\"HRM_Pay_Range_Values.html\"");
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
}
  		