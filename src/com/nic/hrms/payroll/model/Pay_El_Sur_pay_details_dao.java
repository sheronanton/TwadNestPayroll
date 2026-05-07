package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.sql.Timestamp;

public class Pay_El_Sur_pay_details_dao implements Serializable{

	
	
	private int slssanctionid;
	private int empid;
	private int slsyear;
	private Date slsdate;
	private String slsdate2;
	private String paybandid;
	private String gradepaycode;
	private int desigid;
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
	public Date getSlsdate() {
		return slsdate;
	}
	public void setSlsdate(Date slsdate) {

		if(slsdate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(slsdate);
		         setSlsdate2(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}

		this.slsdate = slsdate;
	}
	
	public String getSlsdate2() {
		return slsdate2;
	}
	public void setSlsdate2(String slsdate2) {
		this.slsdate2 = slsdate2;
	}
	public String getPaybandid() {
		return paybandid;
	}
	public void setPaybandid(String paybandid) {
		this.paybandid = paybandid;
	}
	public String getGradepaycode() {
		return gradepaycode;
	}
	public void setGradepaycode(String gradepaycode) {
		this.gradepaycode = gradepaycode;
	}
	public int getDesigid() {
		return desigid;
	}
	public void setDesigid(int desigid) {
		this.desigid = desigid;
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
