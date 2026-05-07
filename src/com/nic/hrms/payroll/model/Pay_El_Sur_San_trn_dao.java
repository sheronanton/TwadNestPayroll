package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class Pay_El_Sur_San_trn_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private int slssanctionid;
	private int empid;
	private int slsyear;
	private String pay_element_id;
	private int pay_value_month;
	private int pay_element_sls;
	private String updatedBy;
	private Timestamp updatedDate;
	private String processflowid;
	public int getSlssanctionid() {
		return slssanctionid;
	}
	public void setSlssanctionid(int slssanctionid) {
		this.slssanctionid = slssanctionid;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public int getSlsyear() {
		return slsyear;
	}
	public void setSlsyear(int slsyear) {
		this.slsyear = slsyear;
	}
	public String getPay_element_id() {
		return pay_element_id;
	}
	public void setPay_element_id(String payElementId) {
		pay_element_id = payElementId;
	}
	public int getPay_value_month() {
		return pay_value_month;
	}
	public void setPay_value_month(int payValueMonth) {
		pay_value_month = payValueMonth;
	}
	public int getPay_element_sls() {
		return pay_element_sls;
	}
	public void setPay_element_sls(int payElementSls) {
		pay_element_sls = payElementSls;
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
