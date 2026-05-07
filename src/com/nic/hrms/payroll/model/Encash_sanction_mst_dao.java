package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Encash_sanction_mst_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7985629149937968332L;

	private int empid;
	private Date applieddate;
	private String applied_date1;
	private String sanprocno;
	private Date sanprocdate;
	private String sanprocdate1;
	private int noofdaysanc;
	
	private int daysuelencash;
	private int elencashamount;
	private int uelencashamount;
	private int totalencashamt;
	
	
	private String officername;
	private String officerdesig;
	private int officeid;
	private String remarks;
	private String updatedBy;
	private Timestamp updatedDate;
	private String processflowid;
	private String link_process_id;
	private int unit_id;
	
	private int totalueldeduct;
	private int itdeduct;
	private int cessdeduct;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public Date getApplieddate() {
		return applieddate;
	}
	public void setApplieddate(Date applieddate) {
		
		if(applieddate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(applieddate);
		         setApplied_date1(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
		
		
		
		
		
		this.applieddate = applieddate;
	}
	public String getApplied_date1() {
		return applied_date1;
	}
	public void setApplied_date1(String appliedDate1) {
		applied_date1 = appliedDate1;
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
		         setSanprocdate1(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}

		
		this.sanprocdate = sanprocdate;
	}

	public String getSanprocdate1() {
		return sanprocdate1;
	}
	public void setSanprocdate1(String sanprocdate1) {
		this.sanprocdate1 = sanprocdate1;
	}
	public int getNoofdaysanc() {
		return noofdaysanc;
	}
	public void setNoofdaysanc(int noofdaysanc) {
		this.noofdaysanc = noofdaysanc;
	}
	
	
	public int getDaysuelencash() {
		return daysuelencash;
	}
	public void setDaysuelencash(int daysuelencash) {
		this.daysuelencash = daysuelencash;
	}
	public int getElencashamount() {
		return elencashamount;
	}
	public void setElencashamount(int elencashamount) {
		this.elencashamount = elencashamount;
	}
	public int getUelencashamount() {
		return uelencashamount;
	}
	public void setUelencashamount(int uelencashamount) {
		this.uelencashamount = uelencashamount;
	}
	public int getTotalencashamt() {
		return totalencashamt;
	}
	public void setTotalencashamt(int totalencashamt) {
		this.totalencashamt = totalencashamt;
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
	public String getLink_process_id() {
		return link_process_id;
	}
	public void setLink_process_id(String linkProcessId) {
		link_process_id = linkProcessId;
	}
	public int getUnit_id() {
		return unit_id;
	}
	public void setUnit_id(int unitId) {
		unit_id = unitId;
	}
	public int getTotalueldeduct() {
		return totalueldeduct;
	}
	public void setTotalueldeduct(int totalueldeduct) {
		this.totalueldeduct = totalueldeduct;
	}
	public int getItdeduct() {
		return itdeduct;
	}
	public void setItdeduct(int itdeduct) {
		this.itdeduct = itdeduct;
	}
	public int getCessdeduct() {
		return cessdeduct;
	}
	public void setCessdeduct(int cessdeduct) {
		this.cessdeduct = cessdeduct;
	}

	
	
	
	
	
}
