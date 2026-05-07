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
 * Servlet implementation class Hrm_pay_Bill_ECS_Process_Link
 */
public class Hrm_pay_Bill_ECS_Process_Link extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String command = "";
	String xml = "";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Hrm_pay_Bill_ECS_Process_Link() {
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
System.out.println(command);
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
	else if(command.equalsIgnoreCase("GetPayProcessID"))
	{
		System.out.println("GetPayProcessID");
		xml=xml+"<command>GetPayProcessID</command>";
		try{
		int pyear=Integer.parseInt(request.getParameter("pyear"));
		int pmonth=Integer.parseInt(request.getParameter("pmonth"));
		int offID=Integer.parseInt(request.getParameter("offID"));
		int ecsID=Integer.parseInt(request.getParameter("ecsID"));
		String groupID=request.getParameter("groupID");
		
		
		
			
			cnt=0;
		String sql="SELECT B.PAY_PROCESS_ID,B.PAY_PROCESS_DESC FROM HRM_PAY_ECS_REP_PROCESS_LINK A , HRM_PAY_REG_BILL_PROCESS_MST B WHERE A.ECS_REPORT_ID="+ecsID+" "+
" AND B.ACCOUNTING_FOR_OFFICE_ID="+offID+" AND B.PAY_PROCESS_YEAR="+pyear+" AND B.PAY_PROCESS_MONTH="+pmonth+" AND A.PAY_PROCESS_ID=B.PAY_PROCESS_ID AND B.PAY_BILL_GROUP_ID='"+groupID+"' ";
		System.out.println(sql);
		ps=con.prepareStatement(sql);
		rs=ps.executeQuery();
		while(rs.next())
		{
			xml=xml+"<count_ext><PAY_PROCESS_ID>"+rs.getInt("PAY_PROCESS_ID")+"</PAY_PROCESS_ID>";
			xml=xml+"<PAY_PROCESS_DESC>"+rs.getString("PAY_PROCESS_DESC")+"</PAY_PROCESS_DESC></count_ext>";
			cnt++;
		}
		if(cnt>0)
			xml=xml+"<flag_ext>success</flag_ext>";
		else
			xml=xml+"<flag_ext>failure</flag_ext>";
		
		
		cnt=0;
			sql=" SELECT PAY_PROCESS_ID,PAY_PROCESS_DESC FROM HRM_PAY_REG_BILL_PROCESS_MST WHERE ACCOUNTING_FOR_OFFICE_ID="+offID+" "+
				" AND PAY_PROCESS_YEAR="+pyear+" AND PAY_PROCESS_MONTH="+pmonth+" AND PAY_PROCESS_STATUS_ID=1 AND PAY_BILL_GROUP_ID='"+groupID+"' "+
				" AND PAY_PROCESS_ID NOT IN (SELECT PAY_PROCESS_ID FROM HRM_PAY_ECS_REP_PROCESS_LINK) ";
			System.out.println(sql);
			PreparedStatement ps1 = con.prepareStatement(sql);
			ResultSet rs1 = ps1.executeQuery();
			while(rs1.next())
			{
				xml=xml+"<count><ReportID>"+rs1.getInt("PAY_PROCESS_ID")+"</ReportID>";
				xml=xml+"<ReportDesc>"+rs1.getString("PAY_PROCESS_DESC")+"</ReportDesc></count>";
				cnt++;
			}
			if(cnt>0)
				xml=xml+"<flag>success</flag>";
			else
				xml=xml+"<flag>failure</flag>";
			
		}
		
		catch(Exception e)
		{
			System.out.println("Error :"+e);
			xml=xml+"<flag>failure</flag>";
		}
	}
	else if(command.equalsIgnoreCase("Add"))
	{
		String [] pay_process_id;
		int pyear=Integer.parseInt(request.getParameter("pyear"));
		int unitID=Integer.parseInt(request.getParameter("unit_id"));
		int pmonth=Integer.parseInt(request.getParameter("pmonth"));
		int offID=Integer.parseInt(request.getParameter("offID"));
		int ecsID=Integer.parseInt(request.getParameter("ecsID"));
		String groupID=request.getParameter("groupID");
		pay_process_id=request.getParameterValues("pay_process_id");
		
		xml=xml+"<command>Add</command>";
		
		try
		{
		
		String sql="INSERT " +
				"INTO HRM_PAY_ECS_REP_PROCESS_LINK " +
				"  ( " +
				"    ECS_REPORT_ID, " +
				"    PAY_PROCESS_ID, " +
				"    PAY_PROCESS_YEAR, " +
				"    PAY_PROCESS_MONTH, " +
				"    UPDATED_BY_USER_ID, " +
				"    UPDATED_DATE, " +
				"    PROCESS_FLOW_ID " +
				"  ) " +
				"  VALUES " +
				"  ( " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    ?, " +
				"    clock_timestamp(), " +
				"    'CR' " +
				"  )" ;
		
		for(int i=0;i<pay_process_id.length;i++)
		{
			ps=con.prepareStatement(sql);
			ps.setInt(1, ecsID);
			ps.setInt(2, Integer.parseInt(pay_process_id[i]));
			ps.setInt(3, pyear);
			ps.setInt(4, pmonth);
			ps.setString(5, updatedby);
			ps.executeUpdate();
			cnt++;
		}
		
		
		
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
