package com.nic.hrms.payroll.service;

import java.util.List;

import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.model.hrm_emp_grade_pay_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_mst_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_trn_dao;

public interface hrm_pay_fix_service {

	List<hrm_pay_fix_mst_dao> getdetails(int empid);
	List <hrm_emp_grade_pay_dao> getgradepay(String pay_band);
	int getMaxfixid();
	boolean savemst(hrm_pay_fix_mst_dao pay_fix_mst);
	boolean savetrn(hrm_pay_fix_trn_dao pay_fix_trn);
}
