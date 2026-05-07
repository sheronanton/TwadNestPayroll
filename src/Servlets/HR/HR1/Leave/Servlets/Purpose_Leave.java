package Servlets.HR.HR1.Leave.Servlets;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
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

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Purpose_Leave
 */
/*@SuppressWarnings("deprecation")*/
public class Purpose_Leave extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Purpose_Leave() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection connection=null;
        ResultSet resultSet=null;
        response.setContentType("text/xml");
        PrintWriter pw=response.getWriter();
        String strCommand = "";
        String sql = ""; 
        String xml="";        
        response.setHeader("Cache-Control","no-cache");
        HttpSession session=request.getSession(false);
        String userid=(String)session.getAttribute("UserId");
        try{            
            if(session==null){
                //System.out.println(request.getContextPath()+"/index.jsp?message=sessionout");
                response.sendRedirect(request.getContextPath()+"/index.jsp?message=sessionout");
               return;
            }
            //System.out.println(session);                
        }catch(Exception e){
           System.out.println("Redirect Error :"+e);
        }
        try{
          strCommand = request.getParameter("command");
          //System.out.println("command "+strCommand);
        }catch(Exception e){
          e.printStackTrace();
        }
        try{            
   			  LoadDriver driver = new LoadDriver();
   			  connection = driver.getConnection();
   		}catch (Exception e){
   			if(strCommand.equalsIgnoreCase("Get")){
   				xml="Database Service not Available";
   			}else{
   				xml="<response><status>success</status><value>databaseError</value></response>";
   			}
   			pw.write(xml);
   			pw.flush();
   			pw.close();	
   			System.out.println("databse connection error");
   			return;
		}
   		if(strCommand.equalsIgnoreCase("Add")){
   			System.out.println("Add "+strCommand);
   			boolean isInsert = false;
   			String purposeCode = "";
   			String purposeDesc = request.getParameter("leavePurposeDesc");
   			//System.out.println("purposeCode "+purposeCode+" purposeName "+purposeDesc);
   			int max = 0;
   			xml = "";
   			try {
   				sql="select LEAVE_PURPOSE_DESC from HRM_LEAVE_PURPOSE_MST where LEAVE_PURPOSE_DESC='"+purposeDesc+"'";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();
				if(resultSet.next()){
					isInsert = false;
				}else{
					isInsert = true;
				}
				if(isInsert){
					System.out.println("Insert "+isInsert);
					sql="select max(LEAVE_PURPOSE_ID) as max from HRM_LEAVE_PURPOSE_MST";
					preparedStatement = connection.prepareStatement(sql);
					resultSet = preparedStatement.executeQuery();
					if(resultSet.next()){
						max = resultSet.getInt("max");
						max += 1;
					}					
					purposeCode = Integer.toString(max);
					//System.out.println("max "+max+" purposeCode "+purposeCode);
					sql="insert into HRM_LEAVE_PURPOSE_MST(LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC,UPDATED_BY_USET_ID,UPDATED_DATE,PROCESS_FLOW_ID)values(?,?,?,clock_timestamp(),?)";
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setString(1, purposeCode);
					preparedStatement.setString(2, purposeDesc);
					preparedStatement.setString(3, userid);
					preparedStatement.setString(4, "CR");
					preparedStatement.executeUpdate();
					xml+="<response><status>success</status><value>added</value></response>";
				    preparedStatement.close();
				}else{
					xml+="<response><status>success</status><value>Notadded</value></response>";
				}
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}   			
   			
   		}
   		if(strCommand.equalsIgnoreCase("edit")){
   			String purposeCode = request.getParameter("leavePurposeCode");
   			String purposeDesc = request.getParameter("leavePurposeName");
   			xml = "";
   			try {
   				sql="select LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC,PROCESS_FLOW_ID from HRM_LEAVE_PURPOSE_MST where LEAVE_PURPOSE_ID=? and LEAVE_PURPOSE_DESC=?";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, purposeCode);
				preparedStatement.setString(2, purposeDesc);
				resultSet = preparedStatement.executeQuery();				
				if(resultSet.next()){
					xml += "<response><status>success</status><value>no</value>";
					xml+="<PROCESS_FLOW_STATUS_ID>"+resultSet.getString("PROCESS_FLOW_ID")+"</PROCESS_FLOW_STATUS_ID>"
					+"<PURPOSE_CODE>"+resultSet.getString("LEAVE_PURPOSE_ID")+"</PURPOSE_CODE>"
					+"<PURPOSE_DESC>"+resultSet.getString("LEAVE_PURPOSE_DESC")+"</PURPOSE_DESC></response>";
				}else{
					xml +="<response><status>failure</status></response>";
				}				
			    pw.write(xml);
			    pw.flush();
			    pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>failure</status></response>";
				e.printStackTrace();
			}
   			
   		}
   		if(strCommand.equalsIgnoreCase("update")){
   			boolean isUpdate = true;
   			String purposeCode = request.getParameter("leavePurpose");
   			String purposeDesc = request.getParameter("leavePurposeDesc");
   			xml = "";
   			PreparedStatement preparedStatement = null;
   			try {
   				sql="select LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC from HRM_LEAVE_PURPOSE_MST where LEAVE_PURPOSE_ID<>? and LEAVE_PURPOSE_DESC=?";
   				preparedStatement = connection.prepareStatement(sql);
   				preparedStatement.setString(1, purposeCode);
   				preparedStatement.setString(2, purposeDesc);
   				resultSet = preparedStatement.executeQuery();
   				while(resultSet.next()){
   					isUpdate = false;
   				}
   				System.out.println("isupdate "+isUpdate);
   				if(isUpdate){
   					sql="update HRM_LEAVE_PURPOSE_MST set LEAVE_PURPOSE_DESC=?,UPDATED_BY_USET_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='MD' where LEAVE_PURPOSE_ID='"+purposeCode+"'";
   					preparedStatement = connection.prepareStatement(sql);
   					preparedStatement.setString(1, purposeDesc);
   					preparedStatement.setString(2, userid);
   					preparedStatement.executeUpdate();
   					System.out.println("total no of rows updated "+preparedStatement.executeUpdate());
					xml+="<response><status>success</status><value>update</value></response>";
				}else{
					xml+="<response><status>success</status><value>Notadded</value></response>";
				}   				
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>failure</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("delete")){
   			String purposeCode = request.getParameter("leavePurpose");
   			String purposeDesc = request.getParameter("leavePurposeDesc");
   			int delete = -1;
   			xml = "";
   			try {
   				sql="delete from HRM_LEAVE_PURPOSE_MST where LEAVE_PURPOSE_ID='"+purposeCode+"' and LEAVE_PURPOSE_DESC='"+purposeDesc+"'";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				delete = preparedStatement.executeUpdate();
				System.out.println("delete "+delete);
				if(delete>0){
					xml+="<response><status>success</status><value>delete</value></response>";
				}else{
					xml+="<response><status>failure</status></response>";
				}
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>failure</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("validate")){
   			String purposeCode = request.getParameter("leavePurpose");
   			String purposeDesc = request.getParameter("leavePurposeDesc");
   			int isvalid = -1;
   			xml="";
   			try {
   				sql="update HRM_LEAVE_PURPOSE_MST set LEAVE_PURPOSE_DESC=?,UPDATED_BY_USET_ID=?,UPDATED_DATE=clock_timestamp(),PROCESS_FLOW_ID='FR' where LEAVE_PURPOSE_ID='"+purposeCode+"'";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, purposeDesc);
				preparedStatement.setString(2, userid);
				isvalid = preparedStatement.executeUpdate();				
				if(isvalid>0){
					System.out.println("Validate "+isvalid);
					xml+="<response><status>success</status><value>validate</value></response>";
				}else{
					System.out.println("Validate "+isvalid);
					xml+="<response><status>failure</status></response>";
				}
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				xml+="<response><status>failure</status></response>";
				e.printStackTrace();
			}
   		}
   		if(strCommand.equalsIgnoreCase("Get")){
   			System.out.println("select GET "+strCommand);
   			try {
   				Map<Integer,String> map = new TreeMap<Integer, String>();
   				xml="";
   				sql="select LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC,PROCESS_FLOW_ID from HRM_LEAVE_PURPOSE_MST";
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				resultSet = preparedStatement.executeQuery();
				while(resultSet.next()){
					map.put(resultSet.getInt("LEAVE_PURPOSE_ID"), resultSet.getString("LEAVE_PURPOSE_DESC")+"/"+resultSet.getString("PROCESS_FLOW_ID"));
				}
				Iterator<Integer> it = map.keySet().iterator();
				xml+="<response>";
				while(it.hasNext()){
					//Integer i = it.next();
					int s = it.next();
					System.out.println("map key "+s+" value "+map.get(s));
					String[] array = map.get(s).split("/");
					System.out.println("desc "+array[0]+" flow "+array[1]);
					xml+="<PROCESS_FLOW_STATUS_ID>"+array[1]+"</PROCESS_FLOW_STATUS_ID>"
					+"<PURPOSE_CODE>"+s+"</PURPOSE_CODE>"
					+"<PURPOSE_DESC>"+array[0]+"</PURPOSE_DESC>";
				}				
				if(map.isEmpty()){
					xml+="<status>Nodate</status>";
				}else{
					xml+="<status>success</status>";
				}
				xml+="</response>";
				pw.write(xml);
	   			pw.flush();
	   			pw.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
   		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("fileType "+request.getParameter("fileType"));
		Connection connection=null;
        try{
        	LoadDriver driver = new LoadDriver();
  			connection = driver.getConnection();                           
        }catch(Exception e){
            System.out.println("Exception in connection..."+e);
        }   
        try{
        	HttpSession session=request.getSession(false);
            if(session==null){
            	response.sendRedirect(request.getContextPath()+"/index.jsp");
              }                  
            }catch(Exception e){
                System.out.println("Redirect Error :"+e);
             }                
                String output="";                
                try {
                    output=request.getParameter("output");
                }catch(Exception e) {
                    System.out.println("Exception in assigning..."+e);
                }
                try{
            		//Map parameters = new HashMap();
            		String s = "",MyQry="";
            		MyQry="select LEAVE_PURPOSE_ID,LEAVE_PURPOSE_DESC from HRM_LEAVE_PURPOSE_MST order by LEAVE_PURPOSE_ID";            		
            		s=request.getRealPath("WEB-INF/ReportSrc/LEAVE_PURPOSE_MST1.jrxml");
            		output=request.getParameter("fileType");
            		JasperDesign jasperDesign = JasperManager.loadXmlDesign(s);
            		System.out.println(MyQry);
            		JRDesignQuery query=new JRDesignQuery();
            		query.setText(MyQry);
            		jasperDesign.setQuery(query);
            		JasperReport jasperReport = JasperManager.compileReport(jasperDesign);
            		JasperPrint jasperPrint = JasperManager.fillReport(jasperReport, null, connection);
            		ByteArrayOutputStream bout=new ByteArrayOutputStream();
	            	if(output.equalsIgnoreCase("pdf")){
			            	OutputStream os=response.getOutputStream();
			            	response.setContentType("application/pdf");
			            	response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_purpose_Mst.pdf\"");
			            	os.write(JasperManager.printReportToPdf(jasperPrint));
			            	os.close();
	            	}else if(output.equalsIgnoreCase("excel")){
	            			response.setContentType("application/vnd.ms-excel");
	            			response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_purpose_Mst.xls\"");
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
	            		}else if(output.equalsIgnoreCase("html")){            		
		            		 response.setContentType("text/html");
		            		 response.setHeader ("Content-Disposition", "attachment;filename=\"Leave_purpose_Mst.html\"");
		            		 PrintWriter out = response.getWriter();
		            		 JRHtmlExporter exporter = new JRHtmlExporter();            		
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
