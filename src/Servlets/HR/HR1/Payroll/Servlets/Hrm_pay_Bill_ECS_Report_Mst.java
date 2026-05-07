package Servlets.HR.HR1.Payroll.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

/**
 * Servlet implementation class Hrm_pay_Bill_ECS_Report_Mst
 */
public class Hrm_pay_Bill_ECS_Report_Mst extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String command = "";
	String xml = "";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_pay_Bill_ECS_Report_Mst() {
        super();
        // TODO Auto-generated constructor stub
    }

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
		Connection con = null;
		ResultSet res;
		int cnt=0;
		try {

			
		LoadDriver con1=new LoadDriver();
		con=con1.getConnection();
			System.out.println("connection success");
		} catch (Exception e) {
			System.out.println("Exception in connection..." + e);
		}
		ResultSet rs = null;
		PreparedStatement ps = null;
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

		response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache");
		String updatedby=(String)session.getAttribute("UserId");
xml="";
xml="<response>";

command = request.getParameter("command");

	if(command.equalsIgnoreCase("getECSID"))
	{
		int pyear=Integer.parseInt(request.getParameter("pyear"));
		int pmonth=Integer.parseInt(request.getParameter("pmonth"));
		int offID=Integer.parseInt(request.getParameter("offID"));
		String groupID=request.getParameter("groupID");
		
		xml=xml+"<command>getECSID</command>";
		try{
			int premonth=0;
			int preyear=0;
			if(pmonth==1)
			{
				premonth=12;
				preyear=pyear-1;
				
				
			}
			else
			{
				premonth=pmonth-1;
				preyear=pyear;
			}
			
		String sql="SELECT * FROM HRM_PAY_ECS_REPORT_MST WHERE  ACCOUNTING_FOR_OFFICE_ID="+offID+" AND PAY_BILL_GROUP_ID='"+groupID+"'"+
				" AND PAY_PROCESS_YEAR="+preyear+" AND PAY_PROCESS_MONTH="+premonth+" AND ECS_REPORT_STATUS_ID=1" ;
		System.out.println(sql);
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		if(rs.next())
		{
			xml=xml+"<flag>freeze</flag>";
		}
		else
		{
			sql="SELECT ECS_REPORT_ID,ECS_REPORT_DESC,ECS_REPORT_STATUS_ID FROM HRM_PAY_ECS_REPORT_MST WHERE  ACCOUNTING_FOR_OFFICE_ID="+offID+" AND PAY_BILL_GROUP_ID='"+groupID+"'"+
					" AND PAY_PROCESS_YEAR="+pyear+" AND PAY_PROCESS_MONTH="+pmonth ;
			System.out.println(sql);
			PreparedStatement ps1 = con.prepareStatement(sql);
			ResultSet rs1 = ps1.executeQuery();
			while(rs1.next())
			{
				xml=xml+"<count><ReportID>"+rs1.getInt("ECS_REPORT_ID")+"</ReportID>";
				xml=xml+"<ReportDesc>"+rs1.getString("ECS_REPORT_DESC")+"</ReportDesc>";
				xml=xml+"<StatusID>"+rs1.getInt("ECS_REPORT_STATUS_ID")+"</StatusID></count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		}
		catch(Exception e)
		{
			xml=xml+"<flag>failure</flag>";
		}
	}
	else if(command.equalsIgnoreCase("Add"))
	{
		int pyear=Integer.parseInt(request.getParameter("pyear"));
		int unitID=Integer.parseInt(request.getParameter("unit_id"));
		int pmonth=Integer.parseInt(request.getParameter("pmonth"));
		int offID=Integer.parseInt(request.getParameter("offID"));
		int pro_id=Integer.parseInt(request.getParameter("pro_id"));
		String groupID=request.getParameter("groupID");
		String proc_des=request.getParameter("proc_des");
		
		
		try
		{
		
		if(pro_id==0)
		{
			xml=xml+"<command>Add</command>";
			String sql="INSERT " +
					"INTO HRM_PAY_ECS_REPORT_MST " +
					"  ( " +
//					"    ECS_REPORT_ID, " +
					"    ACCOUNTING_UNIT_ID, " +
					"    ACCOUNTING_FOR_OFFICE_ID, " +
					"    PAY_BILL_GROUP_ID, " +
					"    PAY_PROCESS_YEAR, " +
					"    PAY_PROCESS_MONTH, " +
					"    ECS_REPORT_DESC, " +
					"    ECS_REPORT_STATUS_ID, " +
					"    ECS_REPORT_STATUS_DATE, " +
					"    UPDATED_BY_USER_ID, " +
					"    UPDATED_DATE, " +
					"    PROCESS_FLOW_ID " +
					"  ) " +
					"  VALUES " +
					"  ( " +
//					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    ?, " +
					"    SYSDATE, " +
					"    ?, " +
					"    clock_timestamp(), " +
					"    'CR' " +
					"  )";
			ps=con.prepareStatement(sql);
			ps.setInt(1, unitID);
			ps.setInt(2, offID);
			ps.setString(3, groupID);
			ps.setInt(4, pyear);
			ps.setInt(5, pmonth);
			ps.setString(6, proc_des);
			ps.setInt(7, 1);
			ps.setString(8, updatedby);
		cnt=0;
		cnt=ps.executeUpdate();
		
		
		
		if(cnt>0)
			xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>failure</flag>";
			
		}
		else
		{
			
			String sql="UPDATE HRM_PAY_ECS_REPORT_MST " +
					"SET ECS_REPORT_DESC  = ? , " +
					"  UPDATED_BY_USER_ID = ? , " +
					"  UPDATED_DATE       = clock_timestamp() , " +
					"  PROCESS_FLOW_ID    = 'MD' " +
					"WHERE ECS_REPORT_ID  = ?" ;
			
			xml=xml+"<command>update</command>";
			
			ps=con.prepareStatement(sql);
			ps.setString(1, proc_des);
						
			ps.setString(2, updatedby);
			ps.setInt(3, pro_id);
		cnt=0;
		cnt=ps.executeUpdate();
		
		
		
		if(cnt>0)
			xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>failure</flag>";
			
			
		}
		}
		catch(Exception e)
		{
			System.out.println("Exception :"+e);
		}
		
		
	}
	else if(command.equalsIgnoreCase("freeze"))
	{
		int pyear=Integer.parseInt(request.getParameter("pyear"));
		int unitID=Integer.parseInt(request.getParameter("unit_id"));
		int pmonth=Integer.parseInt(request.getParameter("pmonth"));
		int offID=Integer.parseInt(request.getParameter("offID"));
		int pro_id=Integer.parseInt(request.getParameter("pro_id"));
		String groupID=request.getParameter("groupID");
		String proc_des=request.getParameter("proc_des");
		
		
		try
		{
		
		
			
			String sql="UPDATE HRM_PAY_ECS_REPORT_MST " +
					"SET ECS_REPORT_STATUS_ID  = ? , " +
					"  UPDATED_BY_USER_ID = ? , " +
					"  UPDATED_DATE       = clock_timestamp() , " +
					"  PROCESS_FLOW_ID    = 'FR' " +
					"WHERE ECS_REPORT_ID  = ?" ;
			
			xml=xml+"<command>freeze</command>";
			
			ps=con.prepareStatement(sql);
			ps.setString(1, "7");
						
			ps.setString(2, updatedby);
			ps.setInt(3, pro_id);
		cnt=0;
		cnt=ps.executeUpdate();
		
		
		
		if(cnt>0)
			xml=xml+"<flag>success</flag>";
		else
			xml=xml+"<flag>failure</flag>";
			
			
		
		}
		catch(Exception e)
		{
			System.out.println("Exception :"+e);
		}
		
		
	}
	xml=xml+"</response>";
	System.out.println(xml);
	out.println(xml);

	}

}
