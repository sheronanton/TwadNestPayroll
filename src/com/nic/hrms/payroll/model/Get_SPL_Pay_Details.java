package com.nic.hrms.payroll.model;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
public class Get_SPL_Pay_Details implements Serializable{

	private static final long serialVersionUID = 6678782340706179006L;
	
	
	
	private int payvalue;
	private String payelement;
	
	public int getPayvalue() {
		return payvalue;
	}
	public void setPayvalue(int payvalue) {
		this.payvalue = payvalue;
	}
	public String getPayelement() {
		return payelement;
	}
	public void setPayelement(String payelement) {
		this.payelement = payelement;
	}
	
	

	
	
}
