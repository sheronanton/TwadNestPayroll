package com.nic.hrms.payroll.dao.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.model.getdetails_dao;
import com.nic.hrms.payroll.service.Surrender_validation_Service;

public class getdetails_daoimpl implements Surrender_validation_Service{
	private SessionFactory sessionFactory;
	private getdetails_dao getobj;
	public Pay_El_Sur_pay_details_dao payobj;
	public Pay_El_Sur_pay_details_dao getPayobj() {
		return payobj;
	}
	public void setPayobj(Pay_El_Sur_pay_details_dao payobj) {
		this.payobj = payobj;
	}
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	public getdetails_dao getGetobj() {
		return getobj;
	}
	public void setGetobj(getdetails_dao getobj) {
		this.getobj = getobj;
	}
	@Override
	public List<getdetails_dao> getpaydetails(int empid, int slsyear) {

		System.out.println("pay details "+empid+""+slsyear);
		List<getdetails_dao> Nm=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
		
				Query qry=session.createQuery("from getdetails_dao where empid=:Empid and slsyear=:Slsyear");
				System.out.println(qry);
				qry.setInteger("Empid", empid);
				qry.setInteger("Slsyear", slsyear);
			//	qry.setString("Processflowid", "CR");
				Nm=qry.list();
				
				trans.commit();
		
		} catch(Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		System.out.println("--------------------------------------->error in Loading the records ");
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
		// TODO Auto-generated method stub
		return Nm;
	
	
	}
	public List<Pay_El_Sur_San_trn_dao> get_element_value(int empId, int slsYear){

		System.out.println("pay details "+empId+""+slsYear);
		List<Pay_El_Sur_San_trn_dao> Nm=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
		
				Query qry=session.createQuery("from Pay_El_Sur_San_trn_dao where empid=:Empid and slsyear=:Slsyear ");
				System.out.println(qry);
				qry.setInteger("Empid", empId);
				qry.setInteger("Slsyear", slsYear);
				Nm=qry.list();
				
				trans.commit();
		
		} catch(Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		System.out.println("--------------------------------------->error in Loading the records ");
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
		// TODO Auto-generated method stub
		return Nm;
	
	
	
	}
	
	public List<Pay_El_Sur_pay_details_dao> getemp_pay(int empid, int slsyear) {

		System.out.println("pay details "+empid+""+slsyear);
		List<Pay_El_Sur_pay_details_dao> Nm=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
		
				Query qry=session.createQuery("from Pay_El_Sur_pay_details_dao where empid=:Empid and slsyear=:Slsyear ");
				System.out.println(qry);
				qry.setInteger("Empid", empid);
				qry.setInteger("Slsyear", slsyear);
				Nm=qry.list();
				
				trans.commit();
		
		} catch(Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		System.out.println("--------------------------------------->error in Loading the records ");
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
		// TODO Auto-generated method stub
		return Nm;
	
	
	}
	
	
	
	@Override
	public int getpayvalue(String gradepaycode) {
		System.out.println("gradepaycode "+gradepaycode);
		int pay_value=0;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
				Query qry=session.createSQLQuery("SELECT GRADEPAY FROM HRM_PAY_GRADEPAY_MST WHERE GRADEPAY_CODE='"+gradepaycode+"'");
				Iterator obj=qry.list().iterator();
				while(obj.hasNext()){
					pay_value=Integer.parseInt( ""+ obj.next());
				}
				trans.commit();		
				System.out.println("pay_value :"+ pay_value);
		} catch(Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println("--------------------------------------->error in Loading the records ");
		}finally{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}	
			// TODO Auto-generated method stub
			
		
		return pay_value;
	}
	@Override
	public String getbandvalue(String paybandid) {
		System.out.println("paybandid "+paybandid);
		String paybandvalue="";
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
				Query qry=session.createSQLQuery("select START_BASIC || '-' || END_BASIC from HRM_PAY_BAND_MST where PAY_BAND_CODE='"+paybandid+"'");
				Iterator obj=qry.list().iterator();
				while(obj.hasNext()){
					paybandvalue=(String) obj.next();
				}
				System.out.println("paybandvalue :"+ paybandvalue);
				trans.commit();				
		} catch(Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println("--------------------------------------->error in Loading the records ");
		}finally{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}	
			// TODO Auto-generated method stub
			
		
		return paybandvalue;
	}
	@Override
	public boolean savepaysurrender(Pay_El_Sur_pay_details_dao payobj) {
		boolean a=false;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {		
		System.out.println("sls_id : "+payobj.getSlssanctionid());
		System.out.println("getEmpid : "+payobj.getEmpid());
		System.out.println("Grade Pay Code : "+payobj.getGradepaycode());
		System.out.println("Pay band Id : "+payobj.getPaybandid());
		trans = session.beginTransaction();
		session.update(payobj);
		trans.commit();
		a=true;
		} catch (Exception e) {
			a=false;
		// TODO: handle exception
		e.printStackTrace();
	}
		finally{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}	
	  
	return a;
	}
	@Override
	public boolean savesanctiontrn(Pay_El_Sur_San_trn_dao sanTrnDao) {
		boolean a=false;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {		
	
		trans = session.beginTransaction();
		session.update(sanTrnDao);
		trans.commit();
		a=true;
		} catch (Exception e) {
			a=false;
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
	  
	  
	return a;
	}
	@Override
	public boolean savesurrendermst(Pay_El_Sur_Sanction_dao surSanDao) {
		boolean a=false;
		System.out.println("COME HERE");
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {	
		
	
		trans = session.beginTransaction();
		
		session.update(surSanDao);
		trans.commit();
		a=true;
		} catch (Exception e) {
			a=false;
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	

	 
	 return a;
		
	}
	@Override
	public int getBasicdetails(int empId, int syear, int smonth, int totalDays,int countDays, String slscod) {
		java.sql.Date sqltDate = null;
	   	  try{
		DateFormat formater = new SimpleDateFormat("dd/MM/yyyy");  
		java.util.Date parsedUtilDate = formater.parse(slscod);  
			sqltDate= new java.sql.Date(parsedUtilDate.getTime()); 
		 System.out.println("slsdate "+sqltDate);
	}
	   	  catch(Exception e){
	   	  System.out.print("ERROR :"+e);
	   	  }
    Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		 Transaction transaction = null;
		 int basicpay=0;
		try
		{
			
			 System.out.println("slsdate "+slscod);
			 transaction = session.beginTransaction();
 	     String sql=    " SELECT hrm_pay_get_basic("+empId+",to_date('"+sqltDate+"','dd/mm/yyyy')) AS val FROM dual " ;
 	     Query query =session.createSQLQuery(sql);
		 Iterator obj=query.list().iterator();
		 while(obj.hasNext()){
			 basicpay = Integer.parseInt(""+obj.next());
			 System.out.println("------------------------>i"+basicpay);
			 }
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	  

	  return basicpay;
 
	}
}
