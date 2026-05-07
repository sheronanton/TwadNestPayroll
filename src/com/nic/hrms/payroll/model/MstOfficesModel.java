package com.nic.hrms.payroll.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;


// pojo class for Master table Offices


public class MstOfficesModel implements Serializable {

	
	private static final long serialVersionUID = 1L;

	
	private int office_id1;
	private String office_name;
	private String office_short_name;
	private char office_level_id;
	private int office_head_cadre_id;
	
	private String office_address1;
	private String office_address2;
	private String city_town_name;
	
	private int office_pin_code;
	private int district_code;
	
	private String office_std_code;
	private String office_phone_no;
	
	
	
	

	
	public int getOffice_id1() {
		return office_id1;
	}
	public void setOffice_id1(int officeId1) {
		office_id1 = officeId1;
	}
	public String getOffice_name() {
		return office_name;
	}
	public void setOffice_name(String office_name) {
		this.office_name = office_name;
	}
	public String getOffice_short_name() {
		return office_short_name;
	}
	public void setOffice_short_name(String office_short_name) {
		this.office_short_name = office_short_name;
	}
	public char getOffice_level_id() {
		return office_level_id;
	}
	public void setOffice_level_id(char office_level_id) {
		this.office_level_id = office_level_id;
	}
	public int getOffice_head_cadre_id() {
		return office_head_cadre_id;
	}
	public void setOffice_head_cadre_id(int office_head_cadre_id) {
		this.office_head_cadre_id = office_head_cadre_id;
	}
	public String getOffice_address1() {
		return office_address1;
	}
	public void setOffice_address1(String office_address1) {
		this.office_address1 = office_address1;
	}
	public String getOffice_address2() {
		return office_address2;
	}
	public void setOffice_address2(String office_address2) {
		this.office_address2 = office_address2;
	}
	public String getCity_town_name() {
		return city_town_name;
	}
	public void setCity_town_name(String city_town_name) {
		this.city_town_name = city_town_name;
	}
	public int getOffice_pin_code() {
		return office_pin_code;
	}
	public void setOffice_pin_code(int office_pin_code) {
		this.office_pin_code = office_pin_code;
	}
	public int getDistrict_code() {
		return district_code;
	}
	public void setDistrict_code(int district_code) {
		this.district_code = district_code;
	}
	public String getOffice_std_code() {
		return office_std_code;
	}
	public void setOffice_std_code(String office_std_code) {
		this.office_std_code = office_std_code;
	}
	public String getOffice_phone_no() {
		return office_phone_no;
	}
	public void setOffice_phone_no(String office_phone_no) {
		this.office_phone_no = office_phone_no;
	}
	
	
	
	
	
	
	
}