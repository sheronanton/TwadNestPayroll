package Servlets.HR.HR1.Payroll.Servlets;


import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import org.apache.commons.fileupload.FileItemIterator;
import org.apache.commons.fileupload.FileItemStream;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/**
 * Servlet implementation class newser
 */
public class Hrm_pay_soc_upload extends HttpServlet {

       
    /**
     * @see HttpServlet#HttpServlet()
     */

 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//********************* Connection **************************************
		
		
		Connection con = null;
		ResultSet res;
		ResultSet result;
		PreparedStatement ps=null;
		PreparedStatement ps1=null;
		int cnt=0;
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
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		ResultSet rs = null;

		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				String xml = "<response><command>sessionout</command><flag>sessionout</flag></response>";
				out.println(xml);
				System.out.println(xml);
				out.close();
				return;

			}
			System.out.println(session);

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}
		
		//******************************** end of connection and session **********************
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		String contentType = request.getContentType();


		String [] test = new String[500];
		String [] test1 = new String[500];
		String [] test2 = new String[500];
        Vector dataHolder = new Vector();
        PreparedStatement ps2=null;
        Vector cellVectorHolder = new Vector();
		System.out.println("Content type is :: " +contentType);
		if ((contentType != null) && (contentType.indexOf("multipart/form-data") >= 0)) {
			

			System.out.println(request);
			ServletFileUpload upload = new ServletFileUpload();
			try
			{
				System.out.println(request);
			FileItemIterator iterator = upload.getItemIterator(request);
			while (iterator.hasNext()) {
			    FileItemStream item = iterator.next();
			    InputStream stream = item.openStream();
			    if (!item.isFormField()) {
			        //if it's not a form field it's a file
			    	POIFSFileSystem myFileSystem = new POIFSFileSystem(stream);
//			    	WorkbookSettings ws = new WorkbookSettings();
//			    	ws.setEncoding("Cp1252");
//			        Workbook workbook = Workbook.getWorkbook(stream,ws);
			    	
			        HSSFWorkbook myWorkBook = new HSSFWorkbook(myFileSystem);

	                HSSFSheet mySheet = myWorkBook.getSheetAt(0);

	                Iterator rowIter = mySheet.rowIterator();

	                while (rowIter.hasNext()) {
	                        HSSFRow myRow = (HSSFRow) rowIter.next();
	                        Iterator cellIter = myRow.cellIterator();
	                        Vector cellStoreVector = new Vector();
	                        while (cellIter.hasNext()) {
	                                HSSFCell myCell = (HSSFCell) cellIter.next();
	                                cellStoreVector.addElement(myCell);
	                        }
	                        cellVectorHolder.addElement(cellStoreVector);
	                }
	                
	                dataHolder= cellVectorHolder;
	                 cnt=0;
	                for (int i = 0; i < dataHolder.size(); i++) {
	                    Vector cellStoreVector = (Vector) dataHolder.elementAt(i);
	                    for (int j = 0; j < cellStoreVector.size(); j++) {
	                            HSSFCell myCell = (HSSFCell) cellStoreVector.elementAt(j);
	                            String stringCellValue = myCell.toString();
	                            System.out.print(stringCellValue + "\t");
	                            System.out.print(i + "\t");
	                            if(j==0)
	                            test[i]=stringCellValue;
	                            else if(j==1)
	                                test1[i]=stringCellValue;
	                            else if(j==2)
	                                test2[i]=stringCellValue;
	                      
	                            
	                    }
	                    cnt++;
	                    System.out.println();
	            }
	                
	                
	                
	                
	                
	                
	                ps=null;
	                rs=null;
	                
	                
	                for(int k=0;k<cnt;k++)
	                {
	                	try
	                	{
	                	String sql="";	
	                	 sql="SELECT pay_process_id " +
	                	"FROM " +
	                	"  (SELECT pay_bill_group_id, " +
	                	"    accounting_for_office_id " +
	                	"  FROM hrm_pay_bill_group_emp_link " +
	                	"  WHERE employee_id='"+test[k]+"' " +
	                	"  )mst " +
	                	"JOIN " +
	                	"  (SELECT MAX(pay_process_id) AS pay_process_id, " +
	                	"    pay_bill_group_id, " +
	                	"    accounting_for_office_id " +
	                	"  FROM hrm_pay_reg_bill_process_mst " +
	                	"  WHERE bill_type_id        ='REG' " +
	                	"  AND pay_process_status_id::numeric<>7 " +
	                	"  GROUP BY pay_bill_group_id, " +
	                	"    accounting_for_office_id " +
	                	"  )pro " +
	                	"ON pro.accounting_for_office_id=mst.accounting_for_office_id " +
	                	"AND mst.pay_bill_group_id      =pro.pay_bill_group_id";
	                	
	                	ps=con.prepareStatement(sql);
	                	rs=ps.executeQuery();
	                	if(rs.next())
	                	{
	                		int pro_id=0;
	                		try
	                		{
	                			
	                		pro_id=rs.getInt("pay_process_id");
	                		
	                		sql="";
	                		sql="delete from HRM_PAY_EMP_COOP_SOC_DATA where SALARY_PROCESS_ID="+pro_id+" and employee_id="+(int)Float.parseFloat(test[k]);
	                		ps2=con.prepareStatement(sql);
	                		ps2.executeUpdate();
	                		
	                		String sql1="INSERT " +
	                		"INTO HRM_PAY_EMP_COOP_SOC_DATA " +
	                		"  ( " +
	                		"    EMPLOYEE_ID, " +
	                		"    PAY_ELEMENT_VALUE, " +
	                		"    SALARY_PROCESS_ID " +
	                		"  ) " +
	                		"  VALUES " +
	                		"  ( " +
	                		"    ?, " +
	                		"    ?, " +
	                		"    ? " +
	                		"  )";
	                		ps1=con.prepareStatement(sql1);
	                		ps1.setInt(1, (int)Float.parseFloat(test[k]));
	                		ps1.setInt(2, (int)Float.parseFloat(test2[k]));
	                		ps1.setInt(3, pro_id);
	                		int i=ps1.executeUpdate();
	                		}
	                		catch(Exception e)
	                		{
	                			System.out.println("ERROR in INsert : "+ e);
	                		}
	                		
	                		
	                		
	                	}
	                	else
	                	{
	                		
	                	}
	                
	                	System.out.print( test[k] +"\t");
	                	}
	                	catch(Exception e)
	                	{
	                		System.out.print(test[k]+"\t");
	                		System.out.print("ERROR IN GET VALUE : "+e);
	                	}
	                	
	      
	                	out.println();
	                	
	                }
			       response.sendRedirect("org/hrms/payroll/jsp/Hrm_Pay_Emp_coop_soc_upload.jsp");
			       
			    }
			}
			}
			catch(Exception e)
			{
				System.out.println("Hello :" + e);
			}
//		}
//			else
//			{
//				response.sendRedirect("index.jsp?type=invalid");
//			}
		}
		
	}

}
