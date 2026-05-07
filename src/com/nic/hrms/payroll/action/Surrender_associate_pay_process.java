package com.nic.hrms.payroll.action;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.GetProcessmodel;
import com.nic.hrms.payroll.model.InclusionProcess;
import com.nic.hrms.payroll.service.Surrender_Process_Service;

public class Surrender_associate_pay_process extends BaseAction{
	
	
	
	Surrender_Process_Service sur_Process_service;
	
	List<Object[]> objsearchlist ;
	List<Object[]> emplist ;
	GetProcessmodel empassobj;
	InclusionProcess inclobj;

	public InclusionProcess getInclobj() {
		return inclobj;
	}

	public void setInclobj(InclusionProcess inclobj) {
		this.inclobj = inclobj;
	}

	public Surrender_Process_Service getSur_Process_service() {
		return sur_Process_service;
	}

	public void setSur_Process_service(Surrender_Process_Service surProcessService) {
		sur_Process_service = surProcessService;
	}


	public GetProcessmodel getEmpassobj() {
		return empassobj;
	}

	public void setEmpassobj(GetProcessmodel empassobj) {
		this.empassobj = empassobj;
	}
	
	public String loadDetails()
	{
		try
		{
			System.out.println("in first load details");
			StringBuffer xmlString = new StringBuffer();
		    PrintWriter out = getResponse().getWriter();
		    xmlString.append("<response>");
		    xmlString.append("<command>LoadDetails</command>");
		    
			int office_id=empassobj.getOffice_id();
			int acct_code=empassobj.getAcct_code();
			int syear=empassobj.getSyear();
			int smonth=empassobj.getSmonth();
	//	int process=empassobj.getProcess();
			 objsearchlist=sur_Process_service.getdetails(office_id, acct_code, syear, smonth);
			
			 for(Object[] tl: objsearchlist)
			 {
				 Object[] temp=tl;
				
				 for(int i=0;i<temp.length;i=i+3)
				 {
				 xmlString.append("<record>");
				 xmlString.append("<processid>" +temp[i]+ "</processid>"); 
				 xmlString.append("<processdesc>" +temp[i+2]+ "</processdesc>");
				 xmlString.append("</record>");	
				 }
			}
			
		
			emplist=sur_Process_service.getEmployee(office_id, acct_code, syear, smonth);
			 for(Object[] tl: emplist)
			 {
				 Object[] temp=tl;
				
				 for(int i=0;i<temp.length;i=i+2)
				 {
				 xmlString.append("<emprecord>");
				 xmlString.append("<empid>" +temp[i]+ "</empid>"); 
				 xmlString.append("<empname>" +temp[i+1]+ "</empname>");
				// xmlString.append("<flags>" +temp[i+2]+ "</flags>");
				// xmlString.append("<PAY_PROCESS_ID>" +temp[i+3]+ "</PAY_PROCESS_ID>");
				 xmlString.append("</emprecord>");		
				 }	
			}
			
			 xmlString.append("<flag>success</flag>");
			 xmlString.append("</response>");
			 getResponse().setContentType("text/xml");
			 System.out.println(xmlString.toString());
			 out.println(xmlString.toString());
			 out.flush();
			 out.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return null;


	}
	public String loadDetailss()
	{
		try
		{
System.out.println("in second loadDetailsss");
			
			StringBuffer xmlString = new StringBuffer();
		    PrintWriter out = getResponse().getWriter();
		    xmlString.append("<response>");
		    xmlString.append("<command>LoadDetailss</command>");
		    
			int office_id=empassobj.getOffice_id();
			int acct_code=empassobj.getAcct_code();
			int syear=empassobj.getSyear();
			int smonth=empassobj.getSmonth();
	//	int process=empassobj.getProcess();
			 objsearchlist=sur_Process_service.getdetails(office_id, acct_code, syear, smonth);
			
			 for(Object[] tl: objsearchlist)
			 {
				 Object[] temp=tl;
				
				 for(int i=0;i<temp.length;i=i+3)
				 {
				 xmlString.append("<record>");
				 xmlString.append("<processid>" +temp[i]+ "</processid>"); 
				 xmlString.append("<processdesc>" +temp[i+2]+ "</processdesc>");
				 xmlString.append("</record>");	
				 }
			}
			
		
			emplist=sur_Process_service.getEmployees(office_id, acct_code, syear, smonth);
			 for(Object[] tl: emplist)
			 {
				 Object[] temp=tl;
				
				 for(int i=0;i<temp.length;i=i+4)
				 {
				 xmlString.append("<emprecord>");
				 xmlString.append("<empid>" +temp[i]+ "</empid>"); 
				 xmlString.append("<empname>" +temp[i+1]+ "</empname>");
				 xmlString.append("<flags>" +temp[i+2]+ "</flags>");
				 xmlString.append("<PAY_PROCESS_ID>" +temp[i+3]+ "</PAY_PROCESS_ID>");
				 xmlString.append("</emprecord>");		
				 }	
			}
			
			 xmlString.append("<flag>success</flag>");
			 xmlString.append("</response>");
			 getResponse().setContentType("text/xml");
			 System.out.println(xmlString.toString());
			 out.println(xmlString.toString());
			 out.flush();
			 out.close();
			
		
		}
	catch (Exception es) {
		// TODO: handle exception
		es.printStackTrace();
	}
	return null;
	}
	public String Add()
	{
		try
		{
           HttpSession session=getRequest().getSession();
			
			
			String updatedby = (String) session.getAttribute("UserId");
			System.out.println("user id "+updatedby);
			DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
			java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			
			
		StringBuffer xmlString = new StringBuffer();
	    PrintWriter out = getResponse().getWriter();
	    xmlString.append("<response>");
	    xmlString.append("<command>Add</command>");
	    String pay_group="";
	   
	    int office_id=inclobj.getOffice_id();
	    inclobj.setAcc_office_id(office_id);
	    int  process_id=inclobj.getProcess_id();
	    int[] employee=inclobj.getEmployee();
	    
         pay_group=sur_Process_service.getProcessDetails(process_id);
         inclobj.setPay_groupid(pay_group);         
         inclobj.setUpdatedBy(updatedby);
         inclobj.setUpdatedDate(ts);
         inclobj.setProcessflowid("CR");

         
	    for(int i=0;i<employee.length;i++)
	    {
	    	 inclobj.setEmployee_id(employee[i]);
	    	 String paysubgroup= sur_Process_service.getpaysubgroup(employee[i]);
	    	 inclobj.setSub_group(paysubgroup);
	         sur_Process_service.Addition(inclobj);
	    }
	    xmlString.append("<flag>success</flag>");
		 xmlString.append("</response>");
		getResponse().setContentType("text/xml");
		System.out.println(xmlString.toString());
			out.println(xmlString.toString());
	    
	    
		
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		

		return null;
	}

}
