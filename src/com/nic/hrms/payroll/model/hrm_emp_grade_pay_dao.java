package com.nic.hrms.payroll.model;

import java.io.Serializable;

public class hrm_emp_grade_pay_dao implements Serializable{

	private String gradepaycode;
	private int gradepay;
	private String payband_code;
	private int list_no;
	
	public String getGradepaycode() {
		return gradepaycode;
	}
	public void setGradepaycode(String gradepaycode) {
		this.gradepaycode = gradepaycode;
	}
	public int getGradepay() {
		return gradepay;
	}
	public void setGradepay(int gradepay) {
		this.gradepay = gradepay;
	}
	public String getPayband_code() {
		return payband_code;
	}
	public void setPayband_code(String paybandCode) {
		payband_code = paybandCode;
	}
	public int getList_no() {
		return list_no;
	}
	public void setList_no(int listNo) {
		list_no = listNo;
	}
	
	
	
	
}
