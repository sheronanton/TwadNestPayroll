package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class hrm_pay_elements_mst_dao implements Serializable {

	/** 
	 * This attribute maps to the column PAY_ELEMENT_ID in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementId;

	/** 
	 * This attribute maps to the column PAY_ELEMENT_NAME in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementName;

	/** 
	 * This attribute maps to the column PAY_ELEMENT_SHORT_NAME in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementShortName;

	/** 
	 * This attribute maps to the column PAY_ELEMENT_OLD_CODE in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementOldCode;

	/** 
	 * This attribute maps to the column PAY_ELEMENT_TYPE_ID in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementTypeId;

	/** 
	 * This attribute maps to the column ELEMENT_SUB_TYPE in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String elementSubType;

	/** 
	 * This attribute maps to the column PROCESS_FLOW_ID in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String processFlowId;

	/** 
	 * This attribute maps to the column PAY_ELEMENT_VAL_CATGE_ID in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payElementValCatgeId;

	/** 
	 * This attribute maps to the column PRINT_ORDER_SEQ in the HRM_PAY_ELEMENTS_MST table.
	 */
	private int printOrderSeq;

	/** 
	 * This attribute represents whether the primitive attribute printOrderSeq is null.
	 */

	/** 
	 * This attribute maps to the column APPLICABLE_ONLY_TO_DEPTN in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String applicableOnlyToDeptn;

	/** 
	 * This attribute maps to the column ACTIVE_STATUS in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String activeStatus;

	/** 
	 * This attribute maps to the column PAY_COM_APPLICABILITY in the HRM_PAY_ELEMENTS_MST table.
	 */
	private String payComApplicability;
	
	

	public String getPayElementId() {
		return payElementId;
	}

	public void setPayElementId(String payElementId) {
		this.payElementId = payElementId;
	}

	public String getPayElementName() {
		return payElementName;
	}

	public void setPayElementName(String payElementName) {
		this.payElementName = payElementName;
	}

	public String getPayElementShortName() {
		return payElementShortName;
	}

	public void setPayElementShortName(String payElementShortName) {
		this.payElementShortName = payElementShortName;
	}

	public String getPayElementOldCode() {
		return payElementOldCode;
	}

	public void setPayElementOldCode(String payElementOldCode) {
		this.payElementOldCode = payElementOldCode;
	}

	public String getPayElementTypeId() {
		return payElementTypeId;
	}

	public void setPayElementTypeId(String payElementTypeId) {
		this.payElementTypeId = payElementTypeId;
	}

	public String getElementSubType() {
		return elementSubType;
	}

	public void setElementSubType(String elementSubType) {
		this.elementSubType = elementSubType;
	}

	public String getProcessFlowId() {
		return processFlowId;
	}

	public void setProcessFlowId(String processFlowId) {
		this.processFlowId = processFlowId;
	}

	public String getPayElementValCatgeId() {
		return payElementValCatgeId;
	}

	public void setPayElementValCatgeId(String payElementValCatgeId) {
		this.payElementValCatgeId = payElementValCatgeId;
	}

	public int getPrintOrderSeq() {
		return printOrderSeq;
	}

	public void setPrintOrderSeq(int printOrderSeq) {
		this.printOrderSeq = printOrderSeq;
	}

	public String getApplicableOnlyToDeptn() {
		return applicableOnlyToDeptn;
	}

	public void setApplicableOnlyToDeptn(String applicableOnlyToDeptn) {
		this.applicableOnlyToDeptn = applicableOnlyToDeptn;
	}

	public String getActiveStatus() {
		return activeStatus;
	}

	public void setActiveStatus(String activeStatus) {
		this.activeStatus = activeStatus;
	}

	public String getPayComApplicability() {
		return payComApplicability;
	}

	public void setPayComApplicability(String payComApplicability) {
		this.payComApplicability = payComApplicability;
	}
	
	
	
	
	
	
	
}
