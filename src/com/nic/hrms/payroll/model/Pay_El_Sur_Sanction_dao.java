package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Pay_El_Sur_Sanction_dao  implements Serializable {

	
	private  int  slssanctionid;
	private int empid;
	private int slsyear;
	private Date applieddate;
	private String sanprocno;
	private Date sanprocdate;
	private String sanprocdate2;
	private int noofdaysencashed;
	private String officername;
	private String officerdesig;
	private int officeid;
	private String remarks;
	private String updatedBy;
	private Timestamp updatedDate;
	private String processflowid;
	private String link_process;
	private int acct_unitid;
	
	
	
	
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
	public Date getApplieddate() {
		return applieddate;
	}
	public void setApplieddate(Date applieddate) {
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
		         setSanprocdate2(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		
		
		
		
		this.sanprocdate = sanprocdate;
	}
	

	
	public String getSanprocdate2() {
		return sanprocdate2;
	}
	public void setSanprocdate2(String sanprocdate2) {
		this.sanprocdate2 = sanprocdate2;
	}
	public int getNoofdaysencashed() {
		return noofdaysencashed;
	}
	public void setNoofdaysencashed(int noofdaysencashed) {
		this.noofdaysencashed = noofdaysencashed;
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
	public int getOfficeid() {
		return officeid;
	}
	public void setOfficeid(int officeid) {
		this.officeid = officeid;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public String getLink_process() {
		return link_process;
	}
	public void setLink_process(String linkProcess) {
		link_process = linkProcess;
	}
	public int getAcct_unitid() {
		return acct_unitid;
	}
	public void setAcct_unitid(int acctUnitid) {
		acct_unitid = acctUnitid;
	}
	
	
	
	
	
	
	
	
	
	
}
