package com.nic.hrms.payroll.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import Servlets.Security.classes.UserProfile;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.MstOfficesModel;
import com.nic.hrms.payroll.model.com_acct_units_dao;
import com.nic.hrms.payroll.model.hrm_pay_elements_mst_dao;
import com.nic.hrms.payroll.service.Basic_Details_service;

public class hrm_pay_basic_details  extends BaseAction {
	
	int office_id;
	String office_name;
    List<com_acct_units_dao> accDetails;
	Basic_Details_service basic_service;
    List<MstOfficesModel> officedetails;
    List<hrm_pay_elements_mst_dao> elements;

	
	public List<com_acct_units_dao> getAccDetails() {
		return accDetails;
	}

	public void setAccDetails(List<com_acct_units_dao> accDetails) {
		this.accDetails = accDetails;
	}

	
	
	
	
	public List<hrm_pay_elements_mst_dao> getElements() {
		return elements;
	}

	public void setElements(List<hrm_pay_elements_mst_dao> elements) {
		this.elements = elements;
	}

	public List<MstOfficesModel> getOfficedetails() {
		return officedetails;
	}

	public void setOfficedetails(List<MstOfficesModel> officedetails) {
		this.officedetails = officedetails;
	}

	public Basic_Details_service getBasic_service() {
		return basic_service;
	}

	public void setBasic_service(Basic_Details_service basicService) {
		basic_service = basicService;
	}

	public int getOffice_id() {
		return office_id;
	}

	public void setOffice_id(int officeId) {
		office_id = officeId;
	}


	public String getOffice_name() {
		return office_name;
	}


	public void setOffice_name(String officeName) {
		office_name = officeName;
	}







	public String LoadDetails()
	{

		HttpSession session=getRequest().getSession();
	
		
		String userid = (String) session.getAttribute("UserId");
		
		
		UserProfile empProfile=(UserProfile)session.getAttribute("UserProfile");
		 int empid=empProfile.getEmployeeId();
		
		
		System.out.println("user id "+userid);
		office_id=basic_service.getOfficeId(empid);		
		office_name=basic_service.getOfficeName(office_id);
		accDetails=basic_service.getacctDetails(empid, office_id);
		officedetails=basic_service.getOfficeDetails(empid,office_id);
		elements =basic_service.getelementsdetails();
	    

		return SUCCESS;
	}

	
	
	
	
}
