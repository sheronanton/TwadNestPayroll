package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class hrm_emp_current_wing_dao implements Serializable {
	

	private int emp_id;
    private int offId;
    private int off_wing;
    private Date date_effect;
    private String updatedBy;
	private Timestamp updatedDate;
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int empId) {
		emp_id = empId;
	}
	public int getOffId() {
		return offId;
	}
	public void setOffId(int offId) {
		this.offId = offId;
	}
	public int getOff_wing() {
		return off_wing;
	}
	public void setOff_wing(int offWing) {
		off_wing = offWing;
	}
	public Date getDate_effect() {
		return date_effect;
	}
	public void setDate_effect(Date dateEffect) {
		date_effect = dateEffect;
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
