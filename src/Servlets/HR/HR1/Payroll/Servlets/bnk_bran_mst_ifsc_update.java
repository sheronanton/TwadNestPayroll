
package Servlets.HR.HR1.Payroll.Servlets;
//Servlets/HR/HR1/Payroll/Servlets



import java.io.IOException;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import java.util.ResourceBundle;

import javax.servlet.*;
import javax.servlet.http.*;


public class bnk_bran_mst_ifsc_update extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CONTENT_TYPE = "text/xml; charset=windows-1252";
	ResultSet rs = null, rss = null;
	PreparedStatement ps = null, pss = null;
	Connection con = null;
	String xml = "";
	int t_id = 0;
	String t_desc;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		connect();

		response.setContentType(CONTENT_TYPE);
		PrintWriter out = response.getWriter();
		response.setHeader("Cache-Control", "no-cache");

		String command;
		int bank_id=0;
		command = request.getParameter("command");
	

		if (command.equalsIgnoreCase("Get")) {
			xml = "<response><command>get</command>";
			bank_id=Integer.parseInt(request.getParameter("bank_id"));
			datas(con,bank_id);
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Add")){
			int district_code = Integer.parseInt(request
					.getParameter("district_code")); // 2
			int bank_branch_id = Integer.parseInt(request
					.getParameter("bank_branch_id")); // 1
			int bnk_id = Integer.parseInt(request.getParameter("bnk_id")); // 1
			int pincode = Integer.parseInt(request.getParameter("pincode")); // 1
			String address1 = request.getParameter("address1"); // 2
			String address2 = request.getParameter("address2"); // 2
			String address3 = request.getParameter("address3"); // 2
			String city = request.getParameter("city"); // 2
			String bran_name = request.getParameter("bran_name"); // 2
			String micr_code = request.getParameter("micr_code"); // 2
			String ifsc_code = request.getParameter("ifsc_code"); // 2
			String bank_branch_short_name = request
					.getParameter("bank_branch_short_name"); // 1

			xml = "<response><command>Add</command>";

			int val = 0;

			try {
				pss = con.prepareStatement("select count(mm.bank_branch_id) from hrm_pay_global_bank_branch_mst mm where mm.bank_branch_id='"
								+ bank_branch_id
								+ "' and mm.bank_id='"
								+ bnk_id + "'");
				rss = pss.executeQuery();
				while (rss.next()) {
					val = rss.getInt(1);
				}

				if (val == 1) {
					xml = xml + "<flag>same</flag>";

				} else {
					ps = con.prepareStatement("insert into hrm_pay_global_bank_branch_mst  bm(bm.bank_id,bm.bank_branch_id,bm.bank_branch_name,bm.bank_branch_short_name,bm.micr_code,bm.ifsc_code,bm.address1,bm.address2,bm.address3,bm.city,bm.pincode,bm.district_code) values(?,?,?,?,?,?,?,?,?,?,?,?)");
					ps.setInt(1, bnk_id);
					ps.setInt(2, bank_branch_id);
					ps.setString(3, bran_name);
					ps.setString(4, bank_branch_short_name);
					ps.setString(5, micr_code);
					ps.setString(6, ifsc_code);
					ps.setString(7, address1);
					ps.setString(8, address2);
					ps.setString(9, address3);
					ps.setString(10, city);
					ps.setInt(11, pincode);
					ps.setInt(12, district_code);
					ps.executeUpdate();
					datas(con, bnk_id);
				}

			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			

		}

		else if (command.equalsIgnoreCase("Update")){
			int district_code = Integer.parseInt(request
					.getParameter("district_code")); // 2
			int bank_branch_id = Integer.parseInt(request
					.getParameter("bank_branch_id")); // 1
			int bnk_id = Integer.parseInt(request.getParameter("bnk_id")); // 1
			int pincode = Integer.parseInt(request.getParameter("pincode")); // 1
			String address1 = request.getParameter("address1"); // 2
			String address2 = request.getParameter("address2"); // 2
			String address3 = request.getParameter("address3"); // 2
			String city = request.getParameter("city"); // 2
			String bran_name = request.getParameter("bran_name"); // 2
			String micr_code = request.getParameter("micr_code"); // 2
			String ifsc_code = request.getParameter("ifsc_code"); // 2
			String bank_branch_short_name = request
					.getParameter("bank_branch_short_name"); // 1
			xml = "<response><command>Update</command>";

			try{
				ps = con.prepareStatement("update hrm_pay_global_bank_branch_mst bm set bm.bank_branch_name=?,bm.bank_branch_short_name=?,bm.micr_code=?,bm.ifsc_code=?,bm.address1=?,bm.address2=?,bm.address3=?,bm.city=?,bm.pincode=?,bm.district_code=? where bm.bank_id=? and bm.bank_branch_id=?");
				ps.setString(1, bran_name);
				ps.setString(2, bank_branch_short_name);
				ps.setString(3, micr_code);
				ps.setString(4, ifsc_code);
				ps.setString(5, address1);
				ps.setString(6, address2);
				ps.setString(7, address3);
				ps.setString(8, city);
				ps.setInt(9, pincode);
				ps.setInt(10, district_code);
				ps.setInt(11, bnk_id);
				ps.setInt(12, bank_branch_id);
				ps.executeUpdate();			
				datas(con, bnk_id);
			} catch (SQLException e){
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
		} else if (command.equalsIgnoreCase("Delete")){
			xml = "<response><command>Delete</command>";
			try {
				int bank_branch_id = Integer.parseInt(request
						.getParameter("bank_branch_id")); // 1
				int bnk_id = Integer.parseInt(request.getParameter("bnk_id")); // 1
				ps = con.prepareStatement("delete from hrm_pay_global_bank_branch_mst bm where bm.bank_id='"
						+ bnk_id
						+ "' and bm.bank_branch_id='"
						+ bank_branch_id
						+ "'");
				ps.executeUpdate();
				datas(con, bnk_id);
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			
		}
 else if (command.equalsIgnoreCase("Validate")){
			xml = "<response><command>validate</command>";
			try {
				int bank_branch_id = Integer.parseInt(request
						.getParameter("bank_branch_id")); // 1
				int bnk_id = Integer.parseInt(request.getParameter("bnk_id")); // 1

				ps = con.prepareStatement("update hrm_pay_global_bank_branch_mst bm  set process_flow_id='FR' where bm.bank_id='"
						+ bnk_id
						+ "' and bm.bank_branch_id='"
						+ bank_branch_id
						+ "'");
				ps.executeUpdate();
				datas(con, bnk_id);
			} catch (SQLException e) {
				xml = xml + "<flag>failure</flag>";
				e.printStackTrace();
			}
			xml = xml + "</response>";
			
		} 
        System.out.println(xml);
		out.println(xml);
		out.close();

	}

	public void connect() {
		try {
			ResourceBundle rs1 = ResourceBundle
					.getBundle("Servlets.Security.servlets.Config");
			String ConnectionString = "";

			String strDriver = rs1.getString("Config.DATA_BASE_DRIVER");
			String strdsn = rs1.getString("Config.DSN");
			String strhostname = rs1.getString("Config.HOST_NAME");
			String strportno = rs1.getString("Config.PORT_NUMBER");
			String strsid = rs1.getString("Config.SID");
			String strdbusername = rs1.getString("Config.USER_NAME");
			String strdbpassword = rs1.getString("Config.PASSWORD");
//			ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":"
//					+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			con = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in openeing connection :" + e);

		}
	}

	public void datas(Connection con, int bank_id) {
		String Sql = null;
		try {
			
			Sql = "SELECT * "
					+ "FROM "
					+ "  (SELECT * "
					+ "  FROM "
					+ "    ( SELECT bank_id,bank_name FROM hrm_pay_global_bank_mst WHERE bank_id=? "
					+ "    )a "
					+ "  LEFT OUTER JOIN "
					+ "    (SELECT bank_branch_id, "
					+ "      bank_id AS bankid, "
					+ "      bank_branch_name, "
					+ "      bank_branch_short_name, "
					+ "      micr_code, "
					+ "      ifsc_code, "
					+ "      address1, "
					+ "      address2, "
					+ "      address3, "
					+ "      city, "
					+ "      pincode, "
					+ "      district_code "
					+ "    FROM hrm_pay_global_bank_branch_mst "
					+ "    )b "
					+ "  ON a.bank_id=b.bankid "
					+ "  LEFT OUTER JOIN "
					+ "    ( SELECT district_name,district_code AS dis_code FROM com_mst_districts "
					+ "    )c " + "  ON c.dis_code=b.district_code " + "  )AA "
					+ "WHERE AA.ifsc_code IS NULL OR AA.micr_code is null order by bank_branch_name ";

			ps = con.prepareStatement(Sql);
			ps.setInt(1, bank_id);
			rs = ps.executeQuery();

			xml = xml + "<flag>success</flag>";
			int count = 0;
			while (rs.next()){
				count++;
				// if(count<20)
				
					xml = xml + "<count><bank_name>" + rs.getString("bank_name")
							+ "</bank_name>";
					xml = xml + "<bank_id>" + rs.getInt("bank_id")
							+ "</bank_id>";
					xml = xml + "<bank_branch_id>"
							+ rs.getInt("bank_branch_id") + "</bank_branch_id>";
					xml = xml + "<bank_branch_name>"
							+ rs.getString("bank_branch_name")
							+ "</bank_branch_name>";
					xml = xml + "<micr_code>" + rs.getString("micr_code")
							+ "</micr_code>";
					xml = xml + "<bank_branch_short_name>"
							+ rs.getString("bank_branch_short_name")
							+ "</bank_branch_short_name>";
					xml = xml + "<ifsc_code>" + rs.getString("ifsc_code")
							+ "</ifsc_code>";
					xml = xml + "<address1>" + rs.getString("address1")
							+ "</address1>";
					xml = xml + "<address2>" + rs.getString("address2")
							+ "</address2>";
					xml = xml + "<address3>" + rs.getString("address3")
							+ "</address3>";
					xml = xml + "<city>" + rs.getString("city") + "</city>";
					xml = xml + "<pincode>" + rs.getString("pincode")
							+ "</pincode>";
					xml = xml + "<district_name>"
							+ rs.getString("district_name")
							+ "</district_name>";
					xml = xml + "<district_code>"
							+ rs.getString("district_code")
							+ "</district_code></count>";
				
				
			}

		}

		catch (SQLException e) {
			xml = xml + "<flag>failure</flag>";
			e.printStackTrace();
		}

	}

}