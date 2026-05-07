package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class com_acct_units_dao implements Serializable {

	private int acct_id;
	private String acct_name;
	private int acc_office_id;
	private Integer off_wing;
	private String updatedBy;
	private Timestamp updatedDate;
	public int getAcct_id() {
		return acct_id;
	}
	public void setAcct_id(int acctId) {
		acct_id = acctId;
	}
	public String getAcct_name() {
		return acct_name;
	}
	public void setAcct_name(String acctName) {
		acct_name = acctName;
	}
	public int getAcc_office_id() {
		return acc_office_id;
	}
	public void setAcc_office_id(int accOfficeId) {
		acc_office_id = accOfficeId;
	}
	
	public Integer getOff_wing() {
		return off_wing;
	}
	public void setOff_wing(Integer offWing) {
		off_wing = offWing;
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
	
	
	
	
	
	
}
