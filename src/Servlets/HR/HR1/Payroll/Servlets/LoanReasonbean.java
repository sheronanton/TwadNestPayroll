package Servlets.HR.HR1.Payroll.Servlets;

import java.io.Serializable;

public class LoanReasonbean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6382187752758218342L;
	
	private String loanReasonId;
	
	private String loanReasonName;

	/**
	 * @return the loanReasonId
	 */
	public String getLoanReasonId() {
		return loanReasonId;
	}

	/**
	 * @param loanReasonId the loanReasonId to set
	 */
	public void setLoanReasonId(String loanReasonId) {
		this.loanReasonId = loanReasonId;
	}

	/**
	 * @return the loanReasonName
	 */
	public String getLoanReasonName() {
		return loanReasonName;
	}

	/**
	 * @param loanReasonName the loanReasonName to set
	 */
	public void setLoanReasonName(String loanReasonName) {
		this.loanReasonName = loanReasonName;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub		
		if(obj == null || !(obj instanceof LoanReasonbean)){
			return false;
		}
		LoanReasonbean bean = (LoanReasonbean) obj;
		if((bean.getLoanReasonId().equals(loanReasonId))&&(bean.getLoanReasonName().equals(loanReasonName))){
			return true;
		}
		return false;
	}	 
	

}
