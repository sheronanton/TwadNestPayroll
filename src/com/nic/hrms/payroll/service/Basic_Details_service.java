package com.nic.hrms.payroll.service;

import java.util.ArrayList;
import java.util.List;

import com.nic.hrms.payroll.model.MstOfficesModel;
import com.nic.hrms.payroll.model.com_acct_units_dao;
import com.nic.hrms.payroll.model.hrm_pay_elements_mst_dao;

public interface Basic_Details_service {
	
	
	int getOfficeId(int empid);
	String getOfficeName(int office_id);
	List<com_acct_units_dao> getacctDetails(int empid,int office_id);
    List<MstOfficesModel> getOfficeDetails(int empid,int office_id);
    List <hrm_pay_elements_mst_dao> getelementsdetails();
}
