package Servlets.HR.HR1.Payroll.Servlets;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class pay_range_cells_mst_7th
 */
public class pay_matrix_data_7th extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public pay_matrix_data_7th() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		String CONTENT_TYPE = "text/xml; charset=windows-1252";
		PrintWriter out = response.getWriter();

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs1 = null;
		response.setContentType(CONTENT_TYPE);
		HttpSession session = request.getSession(false);
		try {
			LoadDriver load = new LoadDriver();
			con = load.getConnection();
		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			session = request.getSession(false);
			if (session == null) {

				response.sendRedirect(request.getContextPath() + "/index.jsp");
			}

		} catch (Exception e) {
			System.out.println("Redirect Error :" + e);
		}

		String xml = "";

		String cmd = request.getParameter("command");
		String updatedby = (String) session.getAttribute("UserId");
		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);

		// boolean bb=false;
		// boolean bb1=false;
		// boolean bb2=false;
		// boolean bb3=false;
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {

			e1.printStackTrace();
		}
		try {
			xml = "";

			if (cmd.equalsIgnoreCase("Add")) {
				xml = xml + "<response><command>Add</command>";
				try {

					int pay_lvl_id = Integer.parseInt(request
							.getParameter("pay_lvl_id"));
					int list_srl_no = Integer.parseInt(request
							.getParameter("list_srl_no"));
					int pay_fix_amt = Integer.parseInt(request
							.getParameter("pay_fix_amt"));
					int old_grd_pay = Integer.parseInt(request
							.getParameter("old_grd_pay"));
					String old_pay_bnd_id = request
							.getParameter("old_pay_bnd_id");

					String sql = "INSERT " + "INTO HRM_PAY_MATRIX_DATA_7TH  "
							+ "  ( " + "    pay_level_id, " + "    list_slno, "
							+ "    pay_fixation_amt, " + "    old_grade_pay, "
							+ "    old_pay_band_id, "
							+ "    updated_by_userid, " + "    updated_date, "
							+ "    process_flow_id " + "  ) " + "  VALUES "
							+ "  ( " + "    ?, " + "    ?, " + "    ?, "
							+ "    ?, " + "    ?, " + "    ?, " + "    ?, "
							+ "    ? " + "  )";
					// System.out.println();
					ps = con.prepareStatement(sql);
					ps.setInt(1, pay_lvl_id);
					ps.setInt(2, list_srl_no);
					ps.setInt(3, pay_fix_amt);
					ps.setInt(4, old_grd_pay);
					ps.setString(5, old_pay_bnd_id);
					ps.setString(6, updatedby);
					ps.setTimestamp(7, ts);
					ps.setString(8, "CR");

					ps.executeUpdate();

					xml = xml + "<flag>Success</flag>";
				} catch (Exception es) {
					xml = xml + "<flag>Failure</flag>";
					System.out.println("ERROR is--->" + es);
				}
				xml = xml + "</response>";

			} else if (cmd.equalsIgnoreCase("Updation")) {
				xml = xml + "<response><command>Updation</command>";
				try {

					int pay_lvl_id = Integer.parseInt(request
							.getParameter("pay_lvl_id"));
					int list_srl_no = Integer.parseInt(request
							.getParameter("list_srl_no"));
					int pay_fix_amt = Integer.parseInt(request
							.getParameter("pay_fix_amt"));
					int old_grd_pay = Integer.parseInt(request
							.getParameter("old_grd_pay"));
					String old_pay_bnd_id = request
							.getParameter("old_pay_bnd_id");

					String sql = "UPDATE HRM_PAY_MATRIX_DATA_7TH "
							+ "SET pay_fixation_amt=?, "
							+ "  old_grade_pay     =?, "
							+ "  old_pay_band_id   =?, "
							+ "  updated_by_userid =?, "
							+ "  updated_date      =?, "
							+ "  process_flow_id   =? "
							+ "WHERE pay_level_id  =? "
							+ "AND list_slno       =?";
					ps = con.prepareStatement(sql);

					ps.setInt(1, pay_fix_amt);
					ps.setInt(2, old_grd_pay);
					ps.setString(3, old_pay_bnd_id);
					ps.setString(4, updatedby);
					ps.setTimestamp(5, ts);
					ps.setString(6, "MD");
					ps.setInt(7, pay_lvl_id);
					ps.setInt(8, list_srl_no);

					ps.executeUpdate();

					xml = xml + "<flag>Success</flag>";

				} catch (Exception es) {
					System.out.println("Error --->" + es);
				}
				xml = xml + "</response>";

			} else if (cmd.equalsIgnoreCase("Validation")) {

				xml = xml + "<response><command>Validation</command>";
				try {

					int pay_lvl_id = Integer.parseInt(request
							.getParameter("pay_lvl_id"));
					int list_srl_no = Integer.parseInt(request
							.getParameter("list_srl_no"));
					int pay_fix_amt = Integer.parseInt(request
							.getParameter("pay_fix_amt"));
					int old_grd_pay = Integer.parseInt(request
							.getParameter("old_grd_pay"));
					String old_pay_bnd_id = request
							.getParameter("old_pay_bnd_id");

					String sql = "UPDATE HRM_PAY_MATRIX_DATA_7TH "
							+ "SET pay_fixation_amt=?, "
							+ "  old_grade_pay     =?, "
							+ "  old_pay_band_id   =?, "
							+ "  updated_by_userid =?, "
							+ "  updated_date      =?, "
							+ "  process_flow_id   =? "
							+ "WHERE pay_level_id  =? "
							+ "AND list_slno       =?";
					ps = con.prepareStatement(sql);

					ps.setInt(1, pay_fix_amt);
					ps.setInt(2, old_grd_pay);
					ps.setString(3, old_pay_bnd_id);
					ps.setString(4, updatedby);
					ps.setTimestamp(5, ts);
					ps.setString(6, "FR");
					ps.setInt(7, pay_lvl_id);
					ps.setInt(8, list_srl_no);

					ps.executeUpdate();

					xml = xml + "<flag>Success</flag>";

				} catch (Exception es) {
					System.out.println("Error --->" + es);
				}
				xml = xml + "</response>";

			} else if (cmd.equalsIgnoreCase("Deletion")) {
				xml = xml + "<response><command>Deletion</command>";
				try {
					int pay_lvl_id = Integer.parseInt(request
							.getParameter("pay_lvl_id"));
					int list_srl_no = Integer.parseInt(request
							.getParameter("list_srl_no"));

					String sql = "delete from  HRM_PAY_MATRIX_DATA_7TH where pay_level_id=? and list_slno=?";
					ps = con.prepareStatement(sql);

					ps.setInt(1, pay_lvl_id);
					ps.setInt(2, list_srl_no);
					ps.executeUpdate();

					xml = xml + "<flag>Success</flag>";

				} catch (Exception es) {
					System.out.println("Error is...>" + es);
				}
				xml = xml + "</response>";

			}

			else if (cmd.equalsIgnoreCase("getAvailable")) {
				int i = 0;

				xml = xml + "<response><command>getAvailable</command>";
				int pay_lvl_id = Integer.parseInt(request
						.getParameter("pay_lvl_id"));
				int list_srl_no = Integer.parseInt(request
						.getParameter("list_srl_no"));

				try {

					String sql = "select pay_fixation_amt,old_grade_pay,old_pay_band_id,process_flow_id from HRM_PAY_MATRIX_DATA_7TH where pay_level_id=? and list_slno=? ";

					ps = con.prepareStatement(sql);
					ps.setInt(1, pay_lvl_id);
					ps.setInt(2, list_srl_no);
					rs1 = ps.executeQuery();

					while (rs1.next()) {

						xml = xml + "<pay_fixation_amt>"
								+ rs1.getInt("pay_fixation_amt")
								+ "</pay_fixation_amt>";
						xml = xml + "<old_grade_pay>"
								+ rs1.getInt("old_grade_pay")
								+ "</old_grade_pay>";
						xml = xml + "<old_pay_band_id>"
								+ rs1.getString("old_pay_band_id")
								+ "</old_pay_band_id>";
						xml = xml + "<process_flow_id>"
								+ rs1.getString("process_flow_id")
								+ "</process_flow_id>";
						xml = xml + "<flag>Already</flag>";

					}

				} catch (Exception es) {
					xml = xml + "<flag>Nodata</flag>";
					System.out.println("Error is--->" + es);
				}
				xml = xml + "</response>";
				System.out.println("------------------->" + xml);
			}

			else if (cmd.equalsIgnoreCase("getvalue")){
				xml = xml + "<response><command>getvalue</command>";
				try {

					String sql = "select pay_level_id,list_slno,pay_fixation_amt,old_grade_pay,old_pay_band_id,process_flow_id from HRM_PAY_MATRIX_DATA_7TH order by pay_level_id,list_slno";

					ps = con.prepareStatement(sql);

					rs1 = ps.executeQuery();

					while (rs1.next()) {
						xml = xml + "<count><pay_level_id>"
								+ rs1.getInt("pay_level_id")
								+ "</pay_level_id>";
						xml = xml + "<list_slno>" + rs1.getInt("list_slno")
								+ "</list_slno>";
						xml = xml + "<pay_fixation_amt>"
								+ rs1.getInt("pay_fixation_amt")
								+ "</pay_fixation_amt>";
						xml = xml + "<old_grade_pay>"
								+ rs1.getInt("old_grade_pay")
								+ "</old_grade_pay>";

						xml = xml + "<old_pay_band_id>"
								+ rs1.getString("old_pay_band_id")
								+ "</old_pay_band_id>";
						xml = xml + "<process_flow_id>"
								+ rs1.getString("process_flow_id")
								+ "</process_flow_id></count>";
						xml = xml + "<flag>success</flag>";

					}

				} catch (Exception es) {
					xml = xml + "<flag>fail</flag>";
					System.out.println("Error is-->" + es);
				}
				xml = xml + "</response>";

			}

		}

		catch (Exception e) {
			System.out.println("ERROR is--->" + e);
		}

		out.println(xml);
		out.close();
System.out.println(xml);
		// end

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
//	             ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	             ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	             Class.forName(strDriver.trim());
	             connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());                          
	         }
	         catch(Exception e) {
	             System.out.println("Exception in connection..."+e);
	         }   
	         try {
	         File reportFile=null;
	         Map map=new HashMap();
	         String rtype= request.getParameter("reportType");
	         reportFile = new File(getServletContext().getRealPath("/WEB-INF/ReportSrc/hrm_pay_matrix_7th.jasper"));
	         JasperReport jasperReport = (JasperReport)JRLoader.loadObject(reportFile.getPath());
	         JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, map, connection);  
	         if (rtype.equalsIgnoreCase("PDF"))   
	         {           	  
	        	  byte buf[] =
	                    	JasperExportManager.exportReportToPdf(jasperPrint);                                   
	                    response.setContentType("application/pdf");
	                    response.setContentLength(buf.length);
	                    response.setHeader ("Content-Disposition", "attachment;filename=\"pay Matrix.pdf\"");
	                    OutputStream out = response.getOutputStream();
	                    out.write(buf, 0, buf.length);
	                    out.close();
	         }
	    }catch(Exception e) {
	        System.out.println("Exception in assigning..."+e);
	    }
	    } 

}
