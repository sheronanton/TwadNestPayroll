package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Encash_sanction_details_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5701856704465976111L;
	
	private int empid;
	private Date encash_sanc_date;
	private String encash_san_date2;
	private String pay_band_id;
	private String grade_pay_code;
	private int design_id;
	private String updatedBy;
	private Timestamp updatedDate;
	private String processflowid;
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public Date getEncash_sanc_date() {
		return encash_sanc_date;
	}
	public void setEncash_sanc_date(Date encashSancDate) {
		if(encashSancDate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(encashSancDate);
		         setEncash_san_date2(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		encash_sanc_date = encashSancDate;
	}
	public String getEncash_san_date2() {
		return encash_san_date2;
	}
	public void setEncash_san_date2(String encashSanDate2) {
		encash_san_date2 = encashSanDate2;
	}
	public String getPay_band_id() {
		return pay_band_id;
	}
	public void setPay_band_id(String payBandId) {
		pay_band_id = payBandId;
	}
	public String getGrade_pay_code() {
		return grade_pay_code;
	}
	public void setGrade_pay_code(String gradePayCode) {
		grade_pay_code = gradePayCode;
	}

	public int getDesign_id() {
		return design_id;
	}
	public void setDesign_id(int designId) {
		design_id = designId;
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
