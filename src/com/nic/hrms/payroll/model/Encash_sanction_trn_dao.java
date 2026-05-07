package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class Encash_sanction_trn_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2752872107768276740L;

	private int empid;
	private String element_id;
	private int element_value;
	private int element_encash_value;
	private int uel_encash_value;
	private String updatedBy;
	private Timestamp updatedDate;
	private String processflowid;
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getElement_id() {
		return element_id;
	}
	public void setElement_id(String elementId) {
		element_id = elementId;
	}
	public int getElement_value() {
		return element_value;
	}
	public void setElement_value(int elementValue) {
		element_value = elementValue;
	}

	public int getElement_encash_value() {
		return element_encash_value;
	}
	public void setElement_encash_value(int elementEncashValue) {
		element_encash_value = elementEncashValue;
	}
		
	
	public int getUel_encash_value() {
		return uel_encash_value;
	}
	public void setUel_encash_value(int uelEncashValue) {
		uel_encash_value = uelEncashValue;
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
