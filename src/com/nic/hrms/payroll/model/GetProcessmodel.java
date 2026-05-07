package com.nic.hrms.payroll.model;

import java.io.Serializable;

public class GetProcessmodel implements Serializable{

	
	
	
	private int office_id;
	private int acct_code;
	private int syear;
	private int smonth;
	private int flag;
	private int process;
	
	
	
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
	
	public int getflag() {
		return flag;
	}
	public void setflag(int flag) {
		this.flag = flag;
	}
	public int getProcess(int process) {
		// TODO Auto-generated method stub
		return process;
	}
	
	public void setProcess(int Process) {
		this.process = Process;
	}
	
	
	
	
	
	
	
}
