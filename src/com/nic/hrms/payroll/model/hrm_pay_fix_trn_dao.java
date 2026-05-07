package com.nic.hrms.payroll.model;

import java.io.Serializable;

public class hrm_pay_fix_trn_dao implements Serializable{
	
	
	private int pay_fix_id;
	private int emp_id;
	private String pay_element_id;
	private int pay_element_value;
	private int office_id;
	private String updatedBy;
	private java.sql.Timestamp updatedDate;
	private String process_flow_id;
	private String remarks;
	
	
	public int getPay_fix_id() {
		return pay_fix_id;
	}
	public void setPay_fix_id(int payFixId) {
		pay_fix_id = payFixId;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int empId) {
		emp_id = empId;
	}
	public String getPay_element_id() {
		return pay_element_id;
	}
	public void setPay_element_id(String payElementId) {
		pay_element_id = payElementId;
	}
	public int getPay_element_value() {
		return pay_element_value;
	}
	public void setPay_element_value(int payElementValue) {
		pay_element_value = payElementValue;
	}
	public int getOffice_id() {
		return office_id;
	}
	public void setOffice_id(int officeId) {
		office_id = officeId;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public java.sql.Timestamp getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(java.sql.Timestamp updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getProcess_flow_id() {
		return process_flow_id;
	}
	public void setProcess_flow_id(String processFlowId) {
		process_flow_id = processFlowId;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	

}
