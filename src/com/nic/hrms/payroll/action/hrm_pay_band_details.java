package com.nic.hrms.payroll.action;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.Get_SPL_Pay_Details;
import com.nic.hrms.payroll.model.hrm_emp_grade_pay_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_mst_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_trn_dao;
import com.nic.hrms.payroll.service.Encashment_sanction_service;
import com.nic.hrms.payroll.service.hrm_pay_fix_service;

public class hrm_pay_band_details extends BaseAction{

	hrm_pay_fix_mst_dao pay_fix_mst;
	hrm_pay_fix_trn_dao pay_fix_trn;
	hrm_pay_fix_service pay_fix_service;
	List<hrm_pay_fix_mst_dao> objsearchlist;
	Encashment_sanction_service encashment_service;
	List<hrm_emp_grade_pay_dao> objectlist;
	Get_SPL_Pay_Details splpay;

	
	
	
	public Get_SPL_Pay_Details getSplpay() {
		return splpay;
	}
	public void setSplpay(Get_SPL_Pay_Details splpay) {
		this.splpay = splpay;
	}
	public Encashment_sanction_service getEncashment_service() {
		return encashment_service;
	}
	public void setEncashment_service(Encashment_sanction_service encashmentService) {
		encashment_service = encashmentService;
	}
	public hrm_pay_fix_mst_dao getPay_fix_mst() {
		return pay_fix_mst;
	}
	public void setPay_fix_mst(hrm_pay_fix_mst_dao payFixMst) {
		pay_fix_mst = payFixMst;
	}
	public hrm_pay_fix_trn_dao getPay_fix_trn() {
		return pay_fix_trn;
	}
	public void setPay_fix_trn(hrm_pay_fix_trn_dao payFixTrn) {
		pay_fix_trn = payFixTrn;
	}
	public hrm_pay_fix_service getPay_fix_service() {
		return pay_fix_service;
	}
	public void setPay_fix_service(hrm_pay_fix_service payFixService) {
		pay_fix_service = payFixService;
	}
	 
	public String Add() throws IOException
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

		int pay_id=pay_fix_service.getMaxfixid();
		System.out.println(""+pay_id);

		pay_fix_mst.setPay_fix_id(pay_id);
		pay_fix_mst.setProcess_flow_id("CR");
		pay_fix_mst.setUpdatedBy(updatedby);
		pay_fix_mst.setUpdatedDate(ts);
		
	    pay_fix_trn.setPay_fix_id(pay_id);		
		pay_fix_trn.setProcess_flow_id("CR");
		pay_fix_trn.setUpdatedBy(updatedby);
		pay_fix_trn.setUpdatedDate(ts);
		
		pay_fix_service.savemst(pay_fix_mst);
		pay_fix_service.savetrn(pay_fix_trn);
		
		if(splpay.getPayvalue()!=0)
		{
			pay_fix_trn.setPay_element_id(splpay.getPayelement());
			pay_fix_trn.setPay_element_value(splpay.getPayvalue());
			pay_fix_service.savetrn(pay_fix_trn);
		}
		
		
		   
		xmlString.append("<command>Add</command>");
		 xmlString.append("<flag>success</flag>");
		 xmlString.append("</response>");
		getResponse().setContentType("text/xml");
		System.out.println(xmlString.toString());
			out.println(xmlString.toString());
		
		
		
		return null;
	}
	
	public String Loadgpay()
	{
		StringBuffer xmlString = new StringBuffer();
		
		
		
		try
		{
			PrintWriter out = getResponse().getWriter();
			boolean flag = false;
			xmlString.append("<response>");
			xmlString.append("<command>Loadgpay</command>");

			String pay_band=pay_fix_mst.getPay_band();
			objectlist=pay_fix_service.getgradepay(pay_band);			
			Iterator<hrm_emp_grade_pay_dao> iter=objectlist.iterator();
			while (iter.hasNext())
			{
				hrm_emp_grade_pay_dao iterator=iter.next();
				 xmlString.append("<count>");
				 xmlString.append("<gradepaycode>"+""+iterator.getGradepaycode()+ "</gradepaycode>");
				 xmlString.append("<gradepay>"+""+iterator.getGradepay()+ "</gradepay>");
				 
				 xmlString.append("</count>");
				 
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
	
	
	public String getExists() 
	{
		
		
		try
		{
		StringBuffer xmlString = new StringBuffer();
		PrintWriter out = getResponse().getWriter();
		boolean flag = false;
		xmlString.append("<response>");
		 xmlString.append("<command>getExists</command>");
		int employee_id=pay_fix_mst.getEmp_id();
	    System.out.println(""+employee_id);
	    objsearchlist=pay_fix_service.getdetails(employee_id);
	    Iterator<hrm_pay_fix_mst_dao> iterator = objsearchlist.iterator();
	    while(iterator.hasNext())
	    {
	    	hrm_pay_fix_mst_dao iter = iterator.next();
	    	System.out.println(""+iter.getPay_fix_id());
	    	 xmlString.append("<payfixid>"+iter.getPay_fix_id()+ "</payfixid>");
			 xmlString.append("<refno>"+iter.getOrder_ref_no()+ "</refno>");
			 xmlString.append("<refdate>"+iter.getOrder_ref_date2()+ "</refdate>");
			 xmlString.append("<paycomm>"+iter.getPay_comm()+ "</paycomm>");
			
			 String payband=encashment_service.getPayBand(iter.getPay_band());
			 xmlString.append("<payband>"+iter.getPay_band()+"-"+payband+ "</payband>");
			 String gradepay =encashment_service.getGradePay(iter.getGrade_pay());
			 xmlString.append("<gradepay>"+gradepay+ "</gradepay>");
			 xmlString.append("<effectfrom>"+iter.getEffective_from2()+ "</effectfrom>");
			 xmlString.append("<paypurpose>"+iter.getPay_fix_purpose()+ "</paypurpose>");
			 xmlString.append("<basicpay>"+iter.getBasic_pay()+ "</basicpay>");
			 flag = true;
	    }
	  
	    
	    if(flag) {
			 xmlString.append("<flag>success</flag>");	 
		 } else {
			 xmlString.append("<flag>failure</flag>");
		 }
		 
		 xmlString.append("</response>");
		 getResponse().setContentType("text/xml");
		 System.out.println(xmlString.toString());
		 out.println(xmlString.toString());
		
		}
		catch(Exception e)
		{
			
		}
		
		
		return null;
	}
	
	
	
	
	
}
