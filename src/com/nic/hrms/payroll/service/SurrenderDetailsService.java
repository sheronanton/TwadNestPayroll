package com.nic.hrms.payroll.service;

import java.util.ArrayList;
import java.util.List;

import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;


public interface SurrenderDetailsService {

	
	
	
	List<Object[]> getpayband(int emp_id );
	int  getBasicdetails(int empId,String slscod);
	int getdaamt(int empId,String slscod);
	int gethraamt(int empId,int syear,int smonth,String slscod);
	int getccaamt(int empId,int syear,int smonth,String slscod);
	int getData(int emp_id,int syear);
	boolean savepaysurrender(Pay_El_Sur_pay_details_dao pay_san_dao);
	boolean savesurrendermst(Pay_El_Sur_Sanction_dao    sur_san_dao);
	boolean savesanctiontrn(Pay_El_Sur_San_trn_dao san_trn_dao);
	int getSlsno(int empid);
	List<Pay_El_Sur_San_trn_dao> getsanctiontrndetails(int empid,int slsyear);
	List<Pay_El_Sur_pay_details_dao> getpaydetails(int empid,int slsyear);
	  List<Pay_El_Sur_Sanction_dao> getmstdetails(int emp_id, int slsyear);
	int getDesigId(int empid);
	int getLastPay_Year(int empid);
	int getLastPay_Month(int empid);
}
