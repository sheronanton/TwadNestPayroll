package Servlets.HR.HR1.Leave.Servlets;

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
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ResourceBundle;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.*;

public class hrm_leave_recast extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	Statement statement = null;
	ResultSet rs=null;
	PreparedStatement empstmt,empstmt1;
	private String offid1;
	private String eid1;
	private String total;
	private String entry;
	private String prob;
	private String sanno;
	private String sandt;
	private String authnm;
	private String authdsg;




	public void init(ServletConfig config) throws ServletException {
		super.init(config);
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
//			+ strportno.trim() + ":" + strsid.trim();
			ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

			Class.forName(strDriver.trim());
			connection = DriverManager.getConnection(ConnectionString,
					strdbusername.trim(), strdbpassword.trim());

			empstmt = connection
			.prepareStatement("select date_from from hrm_emp_service_data where service_list_slno='1' AND employee_id=?");

		} catch (Exception e) {
			System.out.println("Exception in openeing connection:" + e);
		}
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		System.out.println("java");
		response.setContentType("text/xml");
		PrintWriter pw = response.getWriter();
		String strCommand = "",reqid="";
		String xml = "";
		response.setHeader("Cache-Control", "no-cache");

		HttpSession session = request.getSession(false);
		try {
			if (session == null) {
				System.out.println(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				response.sendRedirect(request.getContextPath()
						+ "/index.jsp?message=sessionout");
				return;
			}
			System.out.println(session);

		} catch (Exception e)
		{
			System.out.println("Redirect Error :" + e);
		}
		try {
			strCommand = request.getParameter("command");
		} catch (Exception e) {
			e.printStackTrace();
		}
		String userid = (String) session.getAttribute("UserId");
		System.out.println("session id is:" + userid);

		String updatedby = (String) session.getAttribute("UserId");

		DateFormat dateFormat = new SimpleDateFormat("dd/MMM/yyyy");
		java.util.Date date = new java.util.Date();
		String dateString = dateFormat.format(date);
		java.sql.Timestamp ts = null;
		try {
			ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println(strCommand);

		if(strCommand.equals("year"))
		{
			reqid=request.getParameter("eid");
			try {
				empstmt.setString(1, reqid);
				rs=empstmt.executeQuery();
				if(rs.next())
				{
					java.sql.Date DateOfFormation11 = rs.getDate(1);

					java.text.SimpleDateFormat sdf11 = new java.text.SimpleDateFormat(
					"dd/MM/yyyy");
					String date1 = sdf11.format(DateOfFormation11);

					Calendar cal = Calendar.getInstance();
					int year = cal.get(Calendar.YEAR);
					System.out.println(year);
					xml = "<response><status>success</status><value>"+date1+"</value> <value2>"+year+"</value2></response>";

				}
				else
				{
					xml = "<response><status>fail</status></response>";
				}


			} catch (SQLException e) {
				xml = "<response><status>fail</status></response>";
				e.printStackTrace();
			}
			pw.write(xml);

		}

		else if(strCommand.equals("Update"))
		{
			offid1 =  request.getParameter("offid");


			entry= request.getParameter("entry");
			prob= request.getParameter("prob");
			total= request.getParameter("total");
			sanno= request.getParameter("sanno");
			sandt= request.getParameter("sandt");
			authnm= request.getParameter("authnm");
			authdsg= request.getParameter("authdsg");

			String[] rct={request.getParameter("rct1"),request.getParameter("rct2"), request.getParameter("rct3"), request.getParameter("rct4"), request.getParameter("rct5")};

			eid1 =  request.getParameter("eid");
			String[] yr={request.getParameter("yr1"),request.getParameter("yr2"),request.getParameter("yr3"),request.getParameter("yr4"),request.getParameter("yr5")};

			String Sql="update HRM_LEAVE_EL_RECASTING_MST set OFFICE_ID=?,DATE_OF_ENTRY_INTO_SERVICE=?,PROBATION_CLEAR_DATE=?,RECAST_SANC_DATE=?,RECAST_SANC_NO=?,APPR_AUTHORITY_NAME=?,APPR_AUTHORITY_DESIG=?,TOTAL_EL_TO_BE_CREDITED=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=?";
			String sql1="update HRM_LEAVE_EL_RECASTING_TRN set DAYS_EL_TO_BE_CREDITED=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,PROCESS_FLOW_ID='MD' where EMPLOYEE_ID=? AND RECASTED_FOR_YEAR=?";
			try {
				PreparedStatement st = connection.prepareStatement(Sql);


				st.setString(1,offid1);

				java.sql.Date f1 = null;
				System.out.println("before converting date");
				String dateString1 = entry;
				System.out.println(dateString1);
				SimpleDateFormat dateFormat1 = new SimpleDateFormat(
				"dd/MM/yyyy");
				java.util.Date d1;
				d1 = dateFormat1.parse(entry.trim());
				dateFormat1.applyPattern("yyyy-MM-dd");
				dateString1 = dateFormat1.format(d1);
				f1 = java.sql.Date.valueOf(dateString1);
				System.out.println(f1);

				st.setDate(2,f1);



				java.sql.Date f11 = null;
				System.out.println("before converting date");
				String dateString11 = prob;
				System.out.println(dateString11);
				SimpleDateFormat dateFormat11 = new SimpleDateFormat(
				"dd/MM/yyyy");
				java.util.Date d11;
				d11 = dateFormat11.parse(prob.trim());
				dateFormat11.applyPattern("yyyy-MM-dd");
				dateString11 = dateFormat11.format(d11);
				f11 = java.sql.Date.valueOf(dateString11);
				System.out.println(f11);

				st.setDate(3,f11);


				java.sql.Date f111 = null;
				System.out.println("before converting date");
				String dateString111 = sandt;
				System.out.println(dateString111);
				SimpleDateFormat dateFormat111 = new SimpleDateFormat(
				"dd/MM/yyyy");
				java.util.Date d111;
				d111 = dateFormat111.parse(sandt.trim());
				dateFormat111.applyPattern("yyyy-MM-dd");
				dateString111 = dateFormat111.format(d111);
				f111 = java.sql.Date.valueOf(dateString111);
				System.out.println(f111);

				st.setDate(4,f111);

				st.setString(5,sanno);
				st.setString(6,authnm);
				st.setString(7,authdsg);

				st.setString(8,total);
				st.setString(9, updatedby);
				st.setTimestamp(10, ts);
				st.setString(11,eid1);
				st.execute();


				PreparedStatement st1 = connection.prepareStatement(sql1);




				for(int i=0;i<5;i++)
				{


					st1.setString(1,rct[i]);

					st1.setString(2, updatedby);
					st1.setTimestamp(3, ts);
					st1.setString(4,eid1);
					st1.setString(5,yr[i]);
					st1.execute();
				}

				xml = "<response><status>success</status><command>Update</command></response>";
				st1.close();
				connection.commit();


			} catch (Exception e) {
				// TODO Auto-generated catch block

				xml = "<response><status>fail</status></response>";
				e.printStackTrace();
			} 

			pw.write(xml);
		}
		else
			if(strCommand.equals("Validate"))
			{
				eid1 =  request.getParameter("eid");
				String[] yr={request.getParameter("yr1"),request.getParameter("yr2"),request.getParameter("yr3"),request.getParameter("yr4"),request.getParameter("yr5")};



				String Sql="update HRM_LEAVE_EL_RECASTING_MST set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID=?";
				String sql1="update HRM_LEAVE_EL_RECASTING_TRN set PROCESS_FLOW_ID='FR' where EMPLOYEE_ID=? AND RECASTED_FOR_YEAR=?";
				try {
					PreparedStatement st = connection.prepareStatement(Sql);

					st.setString(1,eid1);
					st.execute();


					PreparedStatement st1 = connection.prepareStatement(sql1);




					for(int i=0;i<5;i++)
					{



						st1.setString(1,eid1);
						st1.setString(2,yr[i]);
						st1.execute();
					}

					xml = "<response><status>success</status><command>Validate</command></response>";
					st1.close();
					connection.commit();


				} catch (Exception e) {
					// TODO Auto-generated catch block

					xml = "<response><status>fail</status></response>";
					e.printStackTrace();
				} 

				pw.write(xml);
			}
			else

				if(strCommand.equals("Check"))
				{
					eid1 =  request.getParameter("eid");
					String Sql="select count(*) from HRM_LEAVE_EL_RECASTING_MST where EMPLOYEE_ID="+eid1;

					Statement stmt;
					try {
						stmt = connection.createStatement();
						ResultSet rs=stmt.executeQuery(Sql);

						if(rs.next())
						{
							if(rs.getInt(1)>=1)
								xml="<response> <status>avail</status> </response> ";
							else
								xml="<response> <status>noavail</status> </response> ";
						}
						else
						{
							xml=" <response> <status>noavail</status> </response> ";
						}
						pw.write(xml);

					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
				else
					if(strCommand.equals("Add"))
					{
						offid1 =  request.getParameter("offid");
						eid1 =  request.getParameter("eid");

						entry= request.getParameter("entry");
						prob= request.getParameter("prob");
						total= request.getParameter("total");
						sanno= request.getParameter("sanno");
						sandt= request.getParameter("sandt");
						authnm= request.getParameter("authnm");
						authdsg= request.getParameter("authdsg");

						String[] rct={request.getParameter("rct1"),request.getParameter("rct2"), request.getParameter("rct3"), request.getParameter("rct4"), request.getParameter("rct5")};
						String[] yr={request.getParameter("yr1"),request.getParameter("yr2"),request.getParameter("yr3"),request.getParameter("yr4"),request.getParameter("yr5")};

						String Sql="insert into HRM_LEAVE_EL_RECASTING_MST (EMPLOYEE_ID,OFFICE_ID,DATE_OF_ENTRY_INTO_SERVICE,PROBATION_CLEAR_DATE,RECAST_SANC_DATE,RECAST_SANC_NO,APPR_AUTHORITY_NAME,APPR_AUTHORITY_DESIG,TOTAL_EL_TO_BE_CREDITED,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID) values(?,?,?,?,?,?,?,?,?,?,?,'CR')";
						String sql1="insert into HRM_LEAVE_EL_RECASTING_TRN(EMPLOYEE_ID,OFFICE_ID,RECASTED_FOR_YEAR,DAYS_EL_TO_BE_CREDITED,UPDATED_BY_USER_ID,UPDATED_DATE,PROCESS_FLOW_ID)values(?,?,?,?,?,?,'CR')   ";
						try {
							PreparedStatement st = connection.prepareStatement(Sql);

							st.setString(1,eid1);
							st.setString(2,offid1);

							java.sql.Date f1 = null;
							System.out.println("before converting date");
							String dateString1 = entry;
							System.out.println(dateString1);
							SimpleDateFormat dateFormat1 = new SimpleDateFormat(
							"dd/MM/yyyy");
							java.util.Date d1;
							d1 = dateFormat1.parse(entry.trim());
							dateFormat1.applyPattern("yyyy-MM-dd");
							dateString1 = dateFormat1.format(d1);
							f1 = java.sql.Date.valueOf(dateString1);
							System.out.println(f1);

							st.setDate(3,f1);



							java.sql.Date f11 = null;
							System.out.println("before converting date");
							String dateString11 = prob;
							System.out.println(dateString11);
							SimpleDateFormat dateFormat11 = new SimpleDateFormat(
							"dd/MM/yyyy");
							java.util.Date d11;
							d11 = dateFormat11.parse(prob.trim());
							dateFormat11.applyPattern("yyyy-MM-dd");
							dateString11 = dateFormat11.format(d11);
							f11 = java.sql.Date.valueOf(dateString11);
							System.out.println(f11);

							st.setDate(4,f11);


							java.sql.Date f111 = null;
							System.out.println("before converting date");
							String dateString111 = sandt;
							System.out.println(dateString111);
							SimpleDateFormat dateFormat111 = new SimpleDateFormat(
							"dd/MM/yyyy");
							java.util.Date d111;
							d111 = dateFormat111.parse(sandt.trim());
							dateFormat111.applyPattern("yyyy-MM-dd");
							dateString111 = dateFormat111.format(d111);
							f111 = java.sql.Date.valueOf(dateString111);
							System.out.println(f111);

							st.setDate(5,f111);

							st.setString(6,sanno);
							st.setString(7,authnm);
							st.setString(8,authdsg);

							st.setString(9,total);
							st.setString(10, updatedby);
							st.setTimestamp(11, ts);
							st.execute();


							PreparedStatement st1 = connection.prepareStatement(sql1);




							for(int i=0;i<5;i++)
							{

								st1.setString(1,eid1);
								st1.setString(2,offid1);
								st1.setString(3,yr[i]);
								st1.setString(4,rct[i]);

								st1.setString(5, updatedby);
								st1.setTimestamp(6, ts);
								st1.execute();
							}

							xml = "<response><status>success</status><command>Add</command></response>";
							st1.close();
							connection.commit();


						} catch (Exception e) {
							// TODO Auto-generated catch block

							xml = "<response><status>Notadded</status></response>";
							e.printStackTrace();
						} 

						pw.write(xml);
					}
					else
						if (strCommand.equalsIgnoreCase("Get")) {
							try {
								eid1 =  request.getParameter("eid");
								String[] yr={request.getParameter("yr1"),request.getParameter("yr2"),request.getParameter("yr3"),request.getParameter("yr4"),request.getParameter("yr5")};



								String Sql="select * from HRM_LEAVE_EL_RECASTING_MST where EMPLOYEE_ID=?";
								String sql1="select * from HRM_LEAVE_EL_RECASTING_TRN where EMPLOYEE_ID=? AND RECASTED_FOR_YEAR=?";

								PreparedStatement stln = connection.prepareStatement(Sql);

								xml += "<response>";


								stln.setString(1, eid1);

								ResultSet emprs = stln.executeQuery();
								if (emprs.next())
								{
									java.sql.Date DateOfFormation4 = emprs
									.getDate("DATE_OF_ENTRY_INTO_SERVICE");
									java.text.SimpleDateFormat sdf4 = new java.text.SimpleDateFormat(
									"dd/MM/yyyy");
									String date14 = sdf4.format(DateOfFormation4);

									xml += "<DATE_OF_ENTRY_INTO_SERVICE>" + date14 + "</DATE_OF_ENTRY_INTO_SERVICE> ";
									xml += "<OFFICE_ID>" + emprs.getString("OFFICE_ID")
									+ "</OFFICE_ID> ";


									java.sql.Date DateOfFormation41 = emprs
									.getDate("PROBATION_CLEAR_DATE");
									java.text.SimpleDateFormat sdf41 = new java.text.SimpleDateFormat(
									"dd/MM/yyyy");
									String date141 = sdf41.format(DateOfFormation41);

									xml += "<PROBATION_CLEAR_DATE>"
										+ date141
										+ "</PROBATION_CLEAR_DATE> ";



									java.sql.Date DateOfFormation411 = emprs
									.getDate("RECAST_SANC_DATE");
									java.text.SimpleDateFormat sdf411 = new java.text.SimpleDateFormat(
									"dd/MM/yyyy");
									String date1411 = sdf411.format(DateOfFormation411);


									xml += "<RECAST_SANC_DATE>" + date1411
									+ "</RECAST_SANC_DATE> ";
									xml += "<RECAST_SANC_NO>" + emprs.getString("RECAST_SANC_NO")
									+ "</RECAST_SANC_NO> ";
									xml += "<APPR_AUTHORITY_NAME>" + emprs.getString("APPR_AUTHORITY_NAME")
									+ "</APPR_AUTHORITY_NAME> ";
									xml += "<APPR_AUTHORITY_DESIG>" + emprs.getString("APPR_AUTHORITY_DESIG")
									+ "</APPR_AUTHORITY_DESIG> ";


									xml += "<TOTAL_EL_TO_BE_CREDITED>" + emprs.getString("TOTAL_EL_TO_BE_CREDITED")
									+ "</TOTAL_EL_TO_BE_CREDITED> ";

									xml += "<PROCESS_FLOW_ID>" + emprs.getString("PROCESS_FLOW_ID")
									+ "</PROCESS_FLOW_ID> ";

									xml += "<status>success</status> ";


									PreparedStatement stsc = connection.prepareStatement(sql1);



									for(int i=0;i<yr.length;i++)
									{

										stsc.setString(1,eid1);
										stsc.setString(2,yr[i]);

										ResultSet result = stsc.executeQuery();

										if(result.next())
										{
											xml+="<tab2>success</tab2>";

											xml += "<DAYS_EL_TO_BE_CREDITED"+i+">" + result.getString("DAYS_EL_TO_BE_CREDITED")
											+ "</DAYS_EL_TO_BE_CREDITED"+i+">" ;
											xml += "<PROCESS_FLOW_ID"+i+">" + result.getString("PROCESS_FLOW_ID")
											+ "</PROCESS_FLOW_ID"+i+">" ;


										}
										else
										{
											xml+="<tab2>No</tab2>";
										}


									}

								}
							}
							catch(Exception e)
							{
								xml+="<status>No</status>";
								System.out.println(e);
							}
							xml += "</response>";
							System.out.println(xml);
							pw.write(xml);
						}
						else
						{
							if(strCommand.equals("Delete"))
							{
								eid1 =  request.getParameter("eid");
								String[] yr={request.getParameter("yr1"),request.getParameter("yr2"),request.getParameter("yr3"),request.getParameter("yr4"),request.getParameter("yr5")};



								String Sql="Delete HRM_LEAVE_EL_RECASTING_MST where EMPLOYEE_ID=?";
								String sql1="Delete HRM_LEAVE_EL_RECASTING_TRN where EMPLOYEE_ID=? AND RECASTED_FOR_YEAR=?";
								try {
									PreparedStatement st = connection.prepareStatement(Sql);

									st.setString(1,eid1);
									st.execute();


									PreparedStatement st1 = connection.prepareStatement(sql1);




									for(int i=0;i<5;i++)
									{



										st1.setString(1,eid1);
										st1.setString(2,yr[i]);
										st1.execute();
									}

									xml = "<response><status>success</status><command>Delete</command></response>";
									st1.close();
									connection.commit();


								} catch (Exception e) {
									// TODO Auto-generated catch block

									xml = "<response><status>fail</status></response>";
									e.printStackTrace();
								} 


							}
					
							System.out.println(xml);
							pw.write(xml);

						}

	}
}
