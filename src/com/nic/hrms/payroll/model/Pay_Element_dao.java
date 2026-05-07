package com.nic.hrms.payroll.model;

import java.io.Serializable;

public class Pay_Element_dao implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5216242589824518687L;

	
	private int monthbasic;
	private int monthda;
	private int monthhra;
	private int monthcca;
	private int halfbasic;
	private int halfda;
	private int halfhra;
	private int halfcca;
	private int uelbasic;
	private int uelda;
	private int uelhra;
	private int uelcca;
	private String processflowid;
	
	
	
	public int getMonthbasic() {
		return monthbasic;
	}
	public void setMonthbasic(int monthbasic) {
		this.monthbasic = monthbasic;
	}
	public int getMonthda() {
		return monthda;
	}
	public void setMonthda(int monthda) {
		this.monthda = monthda;
	}
	public int getMonthhra() {
		return monthhra;
	}
	public void setMonthhra(int monthhra) {
		this.monthhra = monthhra;
	}
	public int getMonthcca() {
		return monthcca;
	}
	public void setMonthcca(int monthcca) {
		this.monthcca = monthcca;
	}
	public int getHalfbasic() {
		return halfbasic;
	}
	public void setHalfbasic(int halfbasic) {
		this.halfbasic = halfbasic;
	}
	public int getHalfda() {
		return halfda;
	}
	public void setHalfda(int halfda) {
		this.halfda = halfda;
	}
	public int getHalfhra() {
		return halfhra;
	}
	public void setHalfhra(int halfhra) {
		this.halfhra = halfhra;
	}
	public int getHalfcca() {
		return halfcca;
	}
	public void setHalfcca(int halfcca) {
		this.halfcca = halfcca;
	}
	public int getUelbasic() {
		return uelbasic;
	}
	public void setUelbasic(int uelbasic) {
		this.uelbasic = uelbasic;
	}
	public int getUelda() {
		return uelda;
	}
	public void setUelda(int uelda) {
		this.uelda = uelda;
	}
	public int getUelhra() {
		return uelhra;
	}
	public void setUelhra(int uelhra) {
		this.uelhra = uelhra;
	}
	public int getUelcca() {
		return uelcca;
	}
	public void setUelcca(int uelcca) {
		this.uelcca = uelcca;
	}
	public String getProcessflowid() {
		return processflowid;
	}
	public void setProcessflowid(String processflowid) {
		this.processflowid = processflowid;
	}
	
	
	
	
	
	
	
}
