package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class InclusionProcess  implements Serializable{
	
	
	int office_id;
	int acct_code;
	int syear;
	int smonth;
	int process_id;
	int acc_office_id;
	int[] employee;
	String pay_groupid;
	String sub_group;
	String updatedBy;
	Timestamp updatedDate;
	String processflowid;
	int employee_id;
	
	public int getEmployee_id() {
		return employee_id;
	}
	public void setEmployee_id(int employeeId) {
		employee_id = employeeId;
	}
	public int getOffice_id() {
		return office_id;
	}
	public void setOffice_id(int officeId) {
		office_id = officeId;
	}
	public int getAcct_code() {
		return acct_code;
	}
	public void setAcct_code(int acctCode) {
		acct_code = acctCode;
	}
	public int getSyear() {
		return syear;
	}
	public void setSyear(int syear) {
		this.syear = syear;
	}
	public int getSmonth() {
		return smonth;
	}
	public void setSmonth(int smonth) {
		this.smonth = smonth;
	}
	public int getProcess_id() {
		return process_id;
	}
	public void setProcess_id(int processId) {
		process_id = processId;
	}

	public int[] getEmployee() {
		return employee;
	}
	public void setEmployee(int[] employee) {
		this.employee = employee;
	}
	public int getAcc_office_id() {
		return acc_office_id;
	}
	public void setAcc_office_id(int accOfficeId) {
		acc_office_id = accOfficeId;
	}
	public String getPay_groupid() {
		return pay_groupid;
	}
	public void setPay_groupid(String payGroupid) {
		pay_groupid = payGroupid;
	}
	public String getSub_group() {
		return sub_group;
	}
	public void setSub_group(String subGroup) {
		sub_group = subGroup;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Timestamp getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Timestamp updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getProcessflowid() {
		return processflowid;
	}
	public void setProcessflowid(String processflowid) {
		this.processflowid = processflowid;
	}
	
	
	
	
	
	

}
