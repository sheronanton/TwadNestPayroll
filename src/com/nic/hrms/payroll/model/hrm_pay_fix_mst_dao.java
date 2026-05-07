package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class hrm_pay_fix_mst_dao implements Serializable {

	
	private int pay_fix_id;
	private int emp_id;
	private int office_id;
	private String order_ref_no;
	private String order_ref_date2;
	private Date order_ref_date;
	private Date effective_from;
	private String effective_from2;
	private String updatedBy;
	private java.sql.Timestamp updatedDate;
	private String process_flow_id;
	private String remarks;
	private String pay_fix_purpose;
	private int basic_pay;
	private String grade_pay;
	private String pay_band;
	private int pay_comm;
	
	
	public int getPay_fix_id() {
		return pay_fix_id;
	}
	public void setPay_fix_id(int payFixId) {
		pay_fix_id = payFixId;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int empId) {
		emp_id = empId;
	}
	public int getOffice_id() {
		return office_id;
	}
	public void setOffice_id(int officeId) {
		office_id = officeId;
	}
	public String getOrder_ref_no() {
		return order_ref_no;
	}
	public void setOrder_ref_no(String orderRefNo) {
		order_ref_no = orderRefNo;
	}
	public String getOrder_ref_date2() {
		return order_ref_date2;
	}
	public void setOrder_ref_date2(String orderRefDate2) {
		order_ref_date2 = orderRefDate2;
	}
	public Date getOrder_ref_date() {
		return order_ref_date;
	}
	public void setOrder_ref_date(Date orderRefDate) {
		
		if(orderRefDate != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(orderRefDate);
		         setOrder_ref_date2(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}
	
		order_ref_date = orderRefDate;
	}
	public Date getEffective_from() {
		return effective_from;
	}
	public void setEffective_from(Date effectiveFrom) {
		
		if(effectiveFrom != null){
			try {
		         DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		         String datefbirth = formatter.format(effectiveFrom);
		         setEffective_from2(datefbirth);
		        }
			catch (Exception e)
		    {
		    e.printStackTrace();
		    }
			}

		effective_from = effectiveFrom;
	}
	public String getEffective_from2() {
		return effective_from2;
	}
	public void setEffective_from2(String effectiveFrom2) {
		effective_from2 = effectiveFrom2;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public java.sql.Timestamp getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(java.sql.Timestamp updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getProcess_flow_id() {
		return process_flow_id;
	}
	public void setProcess_flow_id(String processFlowId) {
		process_flow_id = processFlowId;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPay_fix_purpose() {
		return pay_fix_purpose;
	}
	public void setPay_fix_purpose(String payFixPurpose) {
		pay_fix_purpose = payFixPurpose;
	}
	public int getBasic_pay() {
		return basic_pay;
	}
	public void setBasic_pay(int basicPay) {
		basic_pay = basicPay;
	}
	public String getGrade_pay() {
		return grade_pay;
	}
	public void setGrade_pay(String gradePay) {
		grade_pay = gradePay;
	}
	public String getPay_band() {
		return pay_band;
	}
	public void setPay_band(String payBand) {
		pay_band = payBand;
	}
	public int getPay_comm() {
		return pay_comm;
	}
	public void setPay_comm(int payComm) {
		pay_comm = payComm;
	}
	
	
	
	
	
	
}
