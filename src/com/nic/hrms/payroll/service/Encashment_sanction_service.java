package com.nic.hrms.payroll.service;

import java.util.List;

import com.nic.hrms.payroll.model.Encash_sanction_details_dao;
import com.nic.hrms.payroll.model.Encash_sanction_mst_dao;
import com.nic.hrms.payroll.model.Encash_sanction_trn_dao;

public interface Encashment_sanction_service {
boolean Save_encash_sanction_mst(Encash_sanction_mst_dao mst);
boolean Save_encash_sanction_trn(Encash_sanction_trn_dao trn);
boolean Save_encash_sanction_details(Encash_sanction_details_dao details);
String getRetireDate(int empid);
List<Encash_sanction_details_dao> getencashdetails(int empid);
List<Encash_sanction_mst_dao> getencashmst(int empid);
List<Encash_sanction_trn_dao> getencashmenttrn(int empid);
String getPayBand(String payband);
String getGradePay(String gradepay);
int getRecordChek(int empid);
int getRecordUpdate(int empid);
}
