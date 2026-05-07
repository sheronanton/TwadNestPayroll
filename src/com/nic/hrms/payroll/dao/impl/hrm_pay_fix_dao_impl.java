package com.nic.hrms.payroll.dao.impl;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.model.hrm_emp_grade_pay_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_mst_dao;
import com.nic.hrms.payroll.model.hrm_pay_fix_trn_dao;
import com.nic.hrms.payroll.service.hrm_pay_fix_service;

public class hrm_pay_fix_dao_impl implements hrm_pay_fix_service{
	
	
	private SessionFactory sessionFactory;
	
public SessionFactory getSessionFactory() {
		return sessionFactory;
	}


	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}





public List<hrm_pay_fix_mst_dao> getdetails(int empId ) {
		
		List<hrm_pay_fix_mst_dao> ajaxobj=null;
		List<hrm_pay_fix_mst_dao> ajaxobjnew=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		
		try
		{
			
			
			
			 System.out.println("employee id"+ empId);
			 transaction = session.beginTransaction();
			 Criteria criteria =  session.createCriteria(hrm_pay_fix_mst_dao.class).add(Property.forName("emp_id").eq(empId));
			 criteria.setProjection(Projections.max("pay_fix_id"));
			// criteria.setMaxResults(1);
			 ajaxobj=criteria.list();
			 Iterator iterator = ajaxobj.iterator();			
			 int payid=Integer.parseInt(""+iterator.next());   
			 System.out.println(""+payid);
			 
			 Criteria criteria1 =  session.createCriteria(hrm_pay_fix_mst_dao.class).add(Property.forName("pay_fix_id").eq(payid));
			 ajaxobjnew=criteria1.list();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return ajaxobjnew;

	    }
public List<hrm_emp_grade_pay_dao> getgradepay(String pay_band)
{
	List<hrm_emp_grade_pay_dao> objectlist = null;
	Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
	Transaction transaction = null;
	 try
	 {

			 transaction = session.beginTransaction();
			 Criteria criteria1 =  session.createCriteria(hrm_emp_grade_pay_dao.class).add(Property.forName("payband_code").eq(pay_band)).addOrder(Order.asc("gradepay"));
		       objectlist=criteria1.list();
		 transaction.commit();
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
	
	
	return objectlist;
}
public int getMaxfixid()
{
	Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
	Transaction transaction = null;
	int  maxpayid=0;
	try
	{
		 transaction = session.beginTransaction();
		 Criteria criteria = session .createCriteria(hrm_pay_fix_mst_dao.class) .setProjection(Projections.max("pay_fix_id"));
		 maxpayid = (Integer)criteria.uniqueResult();
		 System.out.println("maxpay id"+maxpayid);
		 maxpayid=maxpayid+1;
		 transaction.commit();

	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return maxpayid;
}

public boolean savemst(hrm_pay_fix_mst_dao pay_fix_mst)
{
	  
		  
	  
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.save(pay_fix_mst);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
	  
	  
	return true;
	  
}


public boolean savetrn(hrm_pay_fix_trn_dao pay_fix_trn)
{
	  
		  
	  
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.save(pay_fix_trn);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	
	  
	  
	return true;
	  
}





}
