package com.nic.hrms.payroll.service;

import java.util.ArrayList;
import java.util.List;

import com.nic.hrms.payroll.model.InclusionProcess;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;

public interface Surrender_Process_Service {

	
	List<Object[]> getdetails(int office_id,int acct_unitid,int syear,int smonth);
	List<Object[]> getEmployee(int office_id,int acct_unitid,int syear,int smonth);
	List<Object[]> getEmployees(int office_id,int acct_unitid,int syear,int smonth);
	String getProcessDetails(int process_id);
	boolean Addition(InclusionProcess inclobj);
	String getpaysubgroup(int empId);
	
}
