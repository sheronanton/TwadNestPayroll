package com.nic.hrms.payroll.service;

import java.util.List;

import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.getdetails_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;

public interface Surrender_validation_Service {
	List<getdetails_dao> getpaydetails(int empid,int slsyear);
//	List<getdetails_dao> getemp_pay(int empId, int slsYear);	
	List<Pay_El_Sur_pay_details_dao> getemp_pay(int empId, int slsYear);
	List<Pay_El_Sur_San_trn_dao> get_element_value(int empId, int slsYear);
	int getpayvalue(String payVal);
	String getbandvalue(String paybandid);
	boolean savepaysurrender(Pay_El_Sur_pay_details_dao payobj);
	boolean savesanctiontrn(Pay_El_Sur_San_trn_dao sanTrnDao);
	boolean savesurrendermst(Pay_El_Sur_Sanction_dao surSanDao);
	int getBasicdetails(int empId, int syear, int smonth, int totalDays,int countDays, String slscod);

}
