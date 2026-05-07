package com.nic.hrms.payroll.model;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
public class Getpay implements Serializable{

	private static final long serialVersionUID = 6678782340706179006L;
	
	
	private int emp_id;
	private int count_days;
	private int syear;
	private int smonth;
	private int total_days;
	String slscod;
	
	
	
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int empId) {
		emp_id = empId;
	}
	public int getCount_days() {
		return count_days;
	}
	public void setCount_days(int countDays) {
		count_days = countDays;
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
	public int getTotal_days() {
		return total_days;
	}
	public void setTotal_days(int totalDays) {
		total_days = totalDays;
	}
	public String getSlscod() {
		return slscod;
	}
	public void setSlscod(String slscod) {
		this.slscod = slscod;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
