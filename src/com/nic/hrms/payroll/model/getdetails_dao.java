package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class getdetails_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int empid;
	private Date avail_date;
	private int slssanctionid;
	private String officername;
	private String officerdesig;
	private Date applieddate;
	private String sanprocno;
	private Date sanprocdate;
	private String ava_date;
	private String app_ddate;
	private String sanc_date;

	private int noofdaysencashed;
	private String remarks;
	private String paybandid;
	private String gradepaycode;
	private int grade_amt;
	private int basic_pay;
	private int sls_basic_pay;
	private int da;
	private int sls_da;
	private int hra_amt;
	private int sls_hra_amt;
	private int cca_amt;
	private int sls_cca_amt;
	private int slsyear;
	private int officeid;
	private Date slsdate;
	private String slsdate1;
	
	
	
	public String getSlsdate1() {
		return slsdate1;
	}
	public void setSlsdate1(String slsdate1) {
		this.slsdate1 = slsdate1;
	}
	public String getAva_date() {
		return ava_date;
	}
	public void setAva_date(String avaDate) {
		ava_date = avaDate;
	}
	public String getApp_ddate() {
		return app_ddate;
	}
	public void setApp_ddate(String appDdate) {
		app_ddate = appDdate;
	}
	public String getSanc_date() {
		return sanc_date;
	}
	public void setSanc_date(String sancDate) {
		sanc_date = sancDate;
	}
	public Date getSlsdate() {
		return slsdate;
	}
	public void setSlsdate(Date slsdate) {
		
		if(slsdate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(slsdate);
		         setSlsdate1(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		this.slsdate = slsdate;
	}
	private String updatedBy;
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	private Date updatedDate;
	private String processflowid;


	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public int getGrade_amt() {
		return grade_amt;
	}
	public void setGrade_amt(int gradeAmt) {
		grade_amt = gradeAmt;
	}
	public int getBasic_pay() {
		return basic_pay;
	}
	public void setBasic_pay(int basicPay) {
		basic_pay = basicPay;
	}
	public int getSls_basic_pay() {
		return sls_basic_pay;
	}
	public void setSls_basic_pay(int slsBasicPay) {
		sls_basic_pay = slsBasicPay;
	}
	public int getDa() {
		return da;
	}
	public void setDa(int da) {
		this.da = da;
	}
	public int getSls_da() {
		return sls_da;
	}
	public void setSls_da(int slsDa) {
		sls_da = slsDa;
	}
	public int getHra_amt() {
		return hra_amt;
	}
	public void setHra_amt(int hraAmt) {
		hra_amt = hraAmt;
	}
	public int getSls_hra_amt() {
		return sls_hra_amt;
	}
	public void setSls_hra_amt(int slsHraAmt) {
		sls_hra_amt = slsHraAmt;
	}
	public int getCca_amt() {
		return cca_amt;
	}
	public void setCca_amt(int ccaAmt) {
		cca_amt = ccaAmt;
	}
	public int getSls_cca_amt() {
		return sls_cca_amt;
	}
	public void setSls_cca_amt(int slsCcaAmt) {
		sls_cca_amt = slsCcaAmt;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public Date getAvail_date() {
		return avail_date;
	}
	public void setAvail_date(Date availDate) {
		if(avail_date != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(avail_date);
		         setAva_date(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		avail_date = availDate;
	}
	public int getSlssanctionid() {
		return slssanctionid;
	}
	public void setSlssanctionid(int slssanctionid) {
		this.slssanctionid = slssanctionid;
	}
	public String getOfficername() {
		return officername;
	}
	public void setOfficername(String officername) {
		this.officername = officername;
	}
	public String getOfficerdesig() {
		return officerdesig;
	}
	public void setOfficerdesig(String officerdesig) {
		this.officerdesig = officerdesig;
	}


	public Date getApplieddate() {
		return applieddate;
	}
	public void setApplieddate(Date applieddate) {
		
		if(applieddate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(applieddate);
		         setApp_ddate(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		this.applieddate = applieddate;
	}
	public String getSanprocno() {
		return sanprocno;
	}
	public void setSanprocno(String sanprocno) {
		this.sanprocno = sanprocno;
	}
	public Date getSanprocdate() {
		return sanprocdate;
	}
	public void setSanprocdate(Date sanprocdate) {
		if(sanprocdate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(sanprocdate);
		         setSanc_date(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		this.sanprocdate = sanprocdate;
	}
	public int getNoofdaysencashed() {
		return noofdaysencashed;
	}
	public void setNoofdaysencashed(int noofdaysencashed) {
		this.noofdaysencashed = noofdaysencashed;
	}
	public int getSlsyear() {
		return slsyear;
	}
	public void setSlsyear(int slsyear) {
		this.slsyear = slsyear;
	}
	public int getOfficeid() {
		return officeid;
	}
	public void setOfficeid(int officeid) {
		this.officeid = officeid;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getProcessflowid() {
		return processflowid;
	}
	public void setProcessflowid(String processflowid) {
		this.processflowid = processflowid;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}


}
