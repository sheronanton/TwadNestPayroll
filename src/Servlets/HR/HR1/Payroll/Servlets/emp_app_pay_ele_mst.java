package Servlets.HR.HR1.Payroll.Servlets;

//Servlets/HR/HR1/Payroll/Servlets

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.lang.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.HR.HR1.Payroll.Model.CommonModel;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JRRuntimeException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint; //import net.sf.jasperreports.enginedatas().JasperReport;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRHtmlExporterParameter;
import net.sf.jasperreports.engine.export.JRTextExporter;
import net.sf.jasperreports.engine.export.JRTextExporterParameter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.util.JRLoader;

import Servlets.Security.classes.UserProfile;

public class emp_app_pay_ele_mst extends HttpServlet {
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	

	private static final String DOC_TYPE = null;
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	@SuppressWarnings("null")
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoadDriver driver = new LoadDriver();
		con = driver.getConnection();
		// connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		command = request.getParameter("command");
		int empid = 0;
		HttpSession session = request.getSession(false);
		//System.out.println("command" + command);
		String updatedby = (String) session.getAttribute("UserId");

		if (command.equalsIgnoreCase("geting")) {
			xml = "";
			xml = "<response><command>get22</command>";
			//System.out.println("under get");
			empid = Integer.parseInt(request.getParameter("empid"));
			String typ = request.getParameter("typee");
			datas(con, empid, typ);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")) 
		{
			String[] elements = null;
			ArrayList<String> elemid = new ArrayList<String>();
			ArrayList<String> eletypeid = new ArrayList<String>();
			xml = "<response><command>Add</command>";
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String txtPayEleType = request.getParameter("txtPayEleType"); // 1
			String txtPayEleSub = request.getParameter("txtPayEleSub"); // 1
			String Strtotal = request.getParameter("Strtotal"); // 1
			//System.out.println("Strtotal" + Strtotal);
			if (Strtotal.equalsIgnoreCase("dataempty")) {
				//System.out.print("empty val passed");
				try {
					ps = con.prepareStatement("DELETE " +
							"FROM hrm_pay_emp_element_mst " +
							"WHERE PROCESS_FLOW_ID<>'FR' " +
							"AND PAY_ELEMENT_ID   IN " +
							"  (SELECT PAY_ELEMENT_ID " +
							"  FROM HRM_PAY_ELEMENTS_MST " +
							"  WHERE ELEMENT_SUB_TYPE=? " +
							"  )");
					ps.setString(1, txtPayEleSub);
					ps.executeUpdate();
					ps.close();
					//System.out.print("Deleted");
					xml = xml + "<flag>success</flag>";

				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					xml = xml + "<flag>failure</flag>";
				}

			} else {
				elements = Strtotal.split(",");
			
			int nn = elements.length;
		

			try {
				ps = con.prepareStatement("DELETE " +
						"FROM hrm_pay_emp_element_mst " +
						"WHERE PROCESS_FLOW_ID<>'FR' " +
						"AND PAY_ELEMENT_ID   IN " +
						"  (SELECT PAY_ELEMENT_ID " +
						"  FROM HRM_PAY_ELEMENTS_MST " +
						"  WHERE ELEMENT_SUB_TYPE=? " +
						"  )");
				ps.setString(1, txtPayEleSub);
				ps.executeUpdate();
				ps.close();
				

			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			for (int i = 0; i < nn; i++) {
				//System.out.println("aray value " + i + "  is " + elements[i]);
				String tempstri = elements[i].toString();

				String[] e = tempstri.split("-");

				//System.out.println("1      " + e[0] + "  ||    2   " + e[1]);
				elemid.add(e[0].substring(0, 3));
				eletypeid.add(e[1]);
				// elemid[i]=(e[0]).toString().substring(0,3);
				// eletypeid[i]=e[1];
				// System.out.println("1"+e[0]+"    2   "+e[1]);
				// elemid[i]=tempstri.substring(0,3);
				// eletypeid[i]=tempstri.substring(7);
				// System.out.println("Element Type ID"+elemid[i]
				// +" Element Sub Type Value "+eletypeid[i]);
			}

		

			int val = 0;
			Iterator elemid_i = elemid.iterator();
			Iterator eletypeid_i = eletypeid.iterator();

			try {
				while (elemid_i.hasNext()) {
					String id = (String) elemid_i.next();
					String id_val = (String) eletypeid_i.next();
					// System.out.println("Test "+elemid_i.next());
					// System.out.println("Test value "+eletypeid_i.next());

					pss = con.prepareStatement("select count(EMPLOYEE_ID) as cnt from hrm_pay_emp_element_mst where PAY_ELEMENT_ID='"
									+ id + "'");
					rss = pss.executeQuery();
					// String value = "";
					int vall = 0;
					if (rss.next()) {

						vall = rss.getInt(1);
					//	System.out.println("value" + vall);

					}
					if (vall == 0) {
						ps = con.prepareStatement("insert into HRM_PAY_EMP_ELEMENT_MST(employee_id,pay_element_id,element_value_type,updated_by_user_id,updated_date,process_flow_id) values "
										+ "('"
										+ txtEmployeeid
										+ "','"
										+ id
										+ "','"
										+ id_val
										+ "','"
										+ updatedby
										+ "',clock_timestamp(),'CR')");
						// ps.setDate(1,f1);
						ps.executeUpdate();
					} else {
						//System.out.print("already inserted");
					}

				}

			//	System.out.println("inserted");
				// String typ = request.getParameter("typee");
				// datas(con, txtEmployeeid, typ);
				xml = xml + "<flag>success</flag>";

			} catch (Exception e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
		}
			xml = xml + "</response>";
			//System.out.println("add xml" + xml);

		}

		else if (command.equalsIgnoreCase("payband")) {
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2

			xml = "<response1><command1>payband</command1>";
			try {

				ps = con.prepareStatement("SELECT a.pay_band_id, "
						+ "  b.gradepay " + "FROM " + "  (SELECT pay_band_id, "
						+ "    grade_pay_id "
						+ "  FROM hrm_pay_emp_payfix_mst "
						+ "  WHERE employee_id='" + txtEmployeeid + "' "
						+ "  )a " + "LEFT OUTER JOIN "
						+ "  (SELECT * FROM hrm_pay_gradepay_mst " + "  )b "
						+ "ON a.grade_pay_id=b.GRADEPAY_CODE");

				rs = ps.executeQuery();

				xml = xml + "<flag1>Success</flag1>";

				while (rs.next()) {

					xml = xml + "<pay_band_id>" + rs.getString("pay_band_id")
							+ "</pay_band_id>";
					xml = xml + "<gradepay>" + rs.getInt("gradepay")
							+ "</gradepay>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag1>failure</flag1>";
				e.printStackTrace();
			}
			xml = xml + "</response1>";
			// System.out.println(xml);
		} else if (command.equalsIgnoreCase("loadpay_ele")) {
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con.prepareStatement("SELECT pay_element_id, "
						+ "  pay_element_name " + "FROM hrm_pay_elements_mst "
						+ "WHERE pay_element_type_id='" + pay_type + "' "
						+ "AND process_flow_id      ='FR' "
						+ "ORDER BY pay_element_name");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					xml = xml + "<pay_element_id>"
							+ rss.getString("pay_element_id")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>"
							+ rss.getString("pay_element_name")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println(xml);
		} else if (command.equalsIgnoreCase("loadpay_elenew")) {
			String pay_type = request.getParameter("pay_type"); // 2

			xml = "<response><command>loadpay_ele</command>";
			try {

				pss = con.prepareStatement("SELECT pay_element_id, "
						+ "  pay_element_name " + "FROM hrm_pay_elements_mst "
						+ "WHERE pay_element_type_id='" + pay_type + "' "
						+ "AND process_flow_id      ='FR' "
						+ "ORDER BY pay_element_name");

				rss = pss.executeQuery();

				xml = xml + "<flag>Success</flag>";

				while (rss.next()) {

					// xml=xml+"<tr><td><INPUT TYPE='CHECKBOX' NAME='"+
					// rss.getString("pay_element_id")+"' id='"+
					// rss.getString("pay_element_id")+"'>"+rss.getString("pay_element_name")+"</td><td><input name='v_type' id='v_type' value='DIR' type='radio'>Direct&nbsp;&nbsp;<input name='v_type' id='v_type' value='CFG' type='radio'>Configuration</td></tr>";

					xml = xml + "<pay_element_id>"
							+ rss.getString("pay_element_id")
							+ "</pay_element_id>";
					xml = xml + "<pay_element_name>"
							+ rss.getString("pay_element_name")
							+ "</pay_element_name>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println(xml);
		} else if (command.equalsIgnoreCase("Delete")) {
			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String txtPayEleType = request.getParameter("txtPayEleType"); // 1
			String txtPayEleSub = request.getParameter("txtPayEleSub");
			xml = "<response><command>selected</command>";
			try {

				ps = con
						.prepareStatement("SELECT nn.pay_element_id, " +
								"  mm.PAY_ELEMENT_NAME, " +
								"  nn.element_value_type, " +
								"  nn.PROCESS_FLOW_ID " +
								"FROM " +
								"  (SELECT pay_element_id, " +
								"    element_value_type, " +
								"    PROCESS_FLOW_ID " +
								"  FROM hrm_pay_emp_element_mst " +
								"  WHERE employee_id   =? " +
								"  AND pay_element_id IN " +
								"    (SELECT PAY_ELEMENT_ID " +
								"    FROM HRM_PAY_ELEMENTS_MST " +
								"    WHERE ELEMENT_SUB_TYPE=? " +
								"    ) " +
								"  )nn " +
								"LEFT OUTER JOIN " +
								"  (SELECT * FROM HRM_PAY_ELEMENTS_MST " +
								"  )mm " +
								"ON nn.pay_element_id=mm.pay_element_id");
				ps.setInt(1, txtEmployeeid);
				ps.setString(2, txtPayEleSub);
				//ps.setInt(1, txtEmployeeid);
				rs = ps.executeQuery();

				xml = xml + "<flag>success</flag>";

				while (rs.next()) {

					xml = xml + "<pay_element_id>"
							+ rs.getString("pay_element_id")
							+ "</pay_element_id>";
					// xml = xml + "<PAY_ELEMENT_TYPE_NAME>" +
					// rs.getString("PAY_ELEMENT_TYPE_NAME")
					// + "</PAY_ELEMENT_TYPE_NAME>";
					//xml = xml + "<PAY_ELEMENT_NAME>" + rs.getString("PAY_ELEMENT_NAME")
							//+ "</PAY_ELEMENT_NAME>";
					xml = xml + "<element_value_type>"
							+ rs.getString("element_value_type")
							+ "</element_value_type>";
				//	xml = xml + "<ELEMENT_VALUE_TYPE>"
						//	+ rs.getString("ELEMENT_VALUE_TYPE")
							//+ "</ELEMENT_VALUE_TYPE>";
					// xml = xml + "<PROCESS_FLOW_ID>"+
					// rs.getString("PROCESS_FLOW_ID")+ "</PROCESS_FLOW_ID>";
					// xml = xml + "<remarks>" + rs.getString("remarks")
					// + "</remarks>";
					// xml = xml + "<remarks>"+ rs.getString("remarks")+
					// "</remarks>";

					if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) {
						xml = xml + "<vali>DISABLE</vali>";
					} else {
						xml = xml + "<vali>ENABLE</vali>";
					}
				}

			}

			catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.println("selected  xml:" + xml);
		} else if (command.equalsIgnoreCase("validate")) {
			String[] elements = null;
			ArrayList<String> elemid = new ArrayList<String>();
			ArrayList<String> eletypeid = new ArrayList<String>();

			int txtEmployeeid = Integer.parseInt(request
					.getParameter("txtEmployeeid")); // 2
			String txtPayEleType = request.getParameter("txtPayEleType"); // 1
			String txtPayEleSub = request.getParameter("txtPayEleSub"); // 1
			String Strtotal = request.getParameter("Strtotal"); // 1
			
			if (Strtotal == "dataempty") {

			} else {
				elements = Strtotal.split(",");
			}
			int nn = elements.length;
	
			for (int i = 0; i < nn; i++) {
				
				String tempstri = elements[i].toString();

				String[] e = tempstri.split("-");

		
				elemid.add(e[0].substring(0, 3));
				eletypeid.add(e[1]);
				
			}
			xml = "<response><command>validate</command>";
			int val = 0;
			Iterator elemid_i = elemid.iterator();
			Iterator eletypeid_i = eletypeid.iterator();
			try {

				while (elemid_i.hasNext()) {
					//System.out.print("loop exe");
					String id = (String) elemid_i.next();
					String id_val = (String) eletypeid_i.next();

					ps = con
							.prepareStatement("update HRM_PAY_EMP_ELEMENT_MST set  process_flow_id='FR',updated_date=clock_timestamp(),updated_by_user_id='"
									+ updatedby
									+ "' where EMPLOYEE_ID='"
									+ txtEmployeeid
									+ "' and PAY_ELEMENT_ID='"
									+ id + "' ");
					// ps.setInt(1, code);
					// ps.setString(2, numbers);

					ps.executeUpdate();
				}
				//System.out.println("validated");
				xml = xml + "<flag>success</flag>";
				// String typ = request.getParameter("typee");
				// datas(con, txtEmployeeid, typ);

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			//System.out.print(xml);
		} else if (command.equalsIgnoreCase("ele_type")) {

			xml = "<response>";
			try {

				String pay_ele = request.getParameter("pay_ele");
				int txtEmployeeid = Integer.parseInt(request
						.getParameter("txtEmployeeid")); // 2

				pss = con
						.prepareStatement("select count(EMPLOYEE_ID) from HRM_PAY_EMP_ELEMENT_MST where EMPLOYEE_ID='"
								+ txtEmployeeid
								+ "' and PAY_ELEMENT_ID='"
								+ pay_ele + "'");
				rss = pss.executeQuery();
				// String value = "";
				int vall = 0;
				while (rss.next()) {

					vall = rss.getInt(1);
				//	System.out.println("value" + vall);

				}

				if (vall == 1) {
					xml = xml + "<flag>avail</flag>";

				} else {
					xml = xml + "<flag>no</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>no</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}
		else if (command.equalsIgnoreCase("Check")) {

			xml = "<response>";
			try {

				String typein = request.getParameter("typein");
				//int txtEmployeeid = Integer.parseInt(request
						//.getParameter("txtEmployeeid")); // 2

				pss = con
						.prepareStatement("select count(PAY_ELEMENT_ID) from hrm_pay_element_config_mst where PAY_ELEMENT_ID=?");
				pss.setString(1, typein);
				rss = pss.executeQuery();
				// String value = "";
				int vall = 0;
				while (rss.next()) {

					vall = rss.getInt(1);
					//System.out.println("value" + vall);

				}

				if (vall == 1) {
					xml = xml + "<flag>avail</flag>";

				} else {
					xml = xml + "<flag>no</flag>";
				}

			} catch (SQLException e) {
				xml = xml + "<flag>no</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		}

		out.println(xml);
		out.close();

	}

	public void datas(Connection con, int empid, String typun) {

		try {

			ps = con
					.prepareStatement("SELECT b.ELEMENT_SUB_TYPE, "
							+ "  a.PAY_ELEMENT_ID, "
							+ "  b.pay_element_name, "
							+ "  a.ELEMENT_VALUE_TYPE, "
							+ "  a.PROCESS_FLOW_ID "
							+ "FROM "
							+ "  (SELECT EMPLOYEE_ID, "
							+ "    PAY_ELEMENT_ID, "
							+ "    ELEMENT_VALUE_TYPE, "
							+ "    UPDATED_BY_USER_ID, "
							+ "    UPDATED_DATE, "
							+ "    PROCESS_FLOW_ID "
							+ "  FROM HRM_PAY_EMP_ELEMENT_MST "
							+ "  WHERE EMPLOYEE_ID='"
							+ empid
							+ "' "
							+ "  ORDER BY pay_element_id "
							+ "  )a "
							+ "LEFT OUTER JOIN "
							+ "  (SELECT * FROM hrm_pay_elements_mst WHERE pay_element_type_id IN('"
							+ typun + "') " + "  )b "
							+ "ON A.Pay_Element_Id=B.Pay_Element_Id "
							+ "INNER JOIN " + "  (SELECT pay_element_type_id, "
							+ "    PAY_ELEMENT_TYPE_NAME "
							+ "  FROM hrm_pay_element_types_mst " + "  )C "
							+ "ON b.PAY_ELEMENT_TYPE_ID=c.pay_element_type_id");
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";

			while (rs.next()) {

				xml = xml + "<PAY_ELEMENT_TYPE_ID>"
						+ rs.getString("PAY_ELEMENT_TYPE_ID")
						+ "</PAY_ELEMENT_TYPE_ID>";
				// xml = xml + "<PAY_ELEMENT_TYPE_NAME>" +
				// rs.getString("PAY_ELEMENT_TYPE_NAME")
				// + "</PAY_ELEMENT_TYPE_NAME>";
				xml = xml + "<PAY_ELEMENT_ID>" + rs.getString("PAY_ELEMENT_ID")
						+ "</PAY_ELEMENT_ID>";
				xml = xml + "<pay_element_name>"
						+ rs.getString("pay_element_name")
						+ "</pay_element_name>";
				xml = xml + "<ELEMENT_VALUE_TYPE>"
						+ rs.getString("ELEMENT_VALUE_TYPE")
						+ "</ELEMENT_VALUE_TYPE>";
				// xml = xml + "<PROCESS_FLOW_ID>"+
				// rs.getString("PROCESS_FLOW_ID")+ "</PROCESS_FLOW_ID>";
				// xml = xml + "<remarks>" + rs.getString("remarks")
				// + "</remarks>";
				// xml = xml + "<remarks>"+ rs.getString("remarks")+
				// "</remarks>";

				if (rs.getString("PROCESS_FLOW_ID").equalsIgnoreCase("FR")) {
					xml = xml + "<vali>DISABLE</vali>";
				} else {
					xml = xml + "<vali>ENABLE</vali>";
				}
			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}
		// xml = xml + "</response>";

	}

}