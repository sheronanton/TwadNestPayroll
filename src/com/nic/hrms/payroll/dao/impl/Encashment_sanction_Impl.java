package com.nic.hrms.payroll.dao.impl;

import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.record.BeginRecord;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import com.nic.hrms.payroll.model.Encash_sanction_details_dao;
import com.nic.hrms.payroll.model.Encash_sanction_mst_dao;
import com.nic.hrms.payroll.model.Encash_sanction_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.service.Encashment_sanction_service;

public class Encashment_sanction_Impl implements Encashment_sanction_service{
	private SessionFactory sessionFactory;
	
	
	
	
	
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Override

	public boolean Save_encash_sanction_details(Encash_sanction_details_dao details) 
		
	{
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.saveOrUpdate(details);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	

	 
	 return true;
	}

	@Override
	public boolean Save_encash_sanction_mst(Encash_sanction_mst_dao mst) {


		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.saveOrUpdate(mst);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	

	 
	 return true;
 
	}

	@Override
	public boolean Save_encash_sanction_trn(Encash_sanction_trn_dao trn) {

		System.out.println("TEST");
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.saveOrUpdate(trn);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	

	 
	 return true;
	}

	
	
	

	public String  getRetireDate(int empid)
	{
		
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
 		 Transaction transaction = null;
 		String retiredate="";
 		try
 		{
 			
 			
 			 transaction = session.beginTransaction();
	  	     String sql=    " select to_char(RETIREDATE,'dd/mm/yyyy') FROM ALLRETIREMENTVIEW WHERE EMPLOYEE_ID= "+empid ;
	  	     Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 retiredate = ""+obj.next();
				 System.out.println("------------------------>i"+retiredate);
				 }
			 transaction.commit();
 		}
 		catch(Exception e)
 		{
 			e.printStackTrace();
 		}
   	  

   	  return retiredate;
	}
	
	public int getRecordChek(int empid)
	{
		int count=0;
		try
		{
			Session session =SessionFactoryUtils.doGetSession(sessionFactory, true);
			Transaction trans=null;
			trans=session.beginTransaction();
			Criteria crit=session.createCriteria(Encash_sanction_mst_dao.class).add(Property.forName("empid").eq(empid));
			crit.setProjection(Projections.rowCount());
		    List list = crit.list();
			Iterator it = list.iterator();
			if (!it.hasNext()){
				count=0;
			System.out.println("No any data!");
			  }
			  else{
			  while(it.hasNext()){
			Object  yes =   it.next();

			String tt=yes.toString();
			 count=Integer.parseInt(tt);
			  System.out.println("Row: " + count);  
			  }
			  }
			trans.commit();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return count;		
		
	}

	public int getRecordUpdate(int empid)
	{
		int count=0;
		try
		{
			Session session =SessionFactoryUtils.doGetSession(sessionFactory, true);
			Transaction trans=null;
			trans=session.beginTransaction();
			Criteria crit=session.createCriteria(Encash_sanction_mst_dao.class).add(Property.forName("empid").eq(empid)).add(Property.forName("processflowid").eq("FR"));
			crit.setProjection(Projections.rowCount());
		    List list = crit.list();
			Iterator it = list.iterator();
			if (!it.hasNext()){
				count=0;
			System.out.println("No any data!");
			  }
			  else{
			  while(it.hasNext()){
			Object  yes =   it.next();

			String tt=yes.toString();
			 count=Integer.parseInt(tt);
			  System.out.println("Row: " + count);  
			  }
			  }
			trans.commit();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return count;		
		
	}
	
	
	
	public List<Encash_sanction_details_dao> getencashdetails(int empid)
	{
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		List<Encash_sanction_details_dao> li=null;
		Transaction trans=null;
		try{
			trans=session.beginTransaction();
			
		
		   li=session.createCriteria(Encash_sanction_details_dao.class).add(Property.forName("empid").eq(empid)).list();

			trans.commit();

			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}
		
		
		return li;
		
		
	}
	public List <Encash_sanction_mst_dao> getencashmst(int empid)
	{
		List<Encash_sanction_mst_dao> li=null;
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		Transaction trans=null;
		try
		{
		     trans=session.beginTransaction();
			li=session.createCriteria(Encash_sanction_mst_dao.class).add(Property.forName("empid").eq(empid)).list();
			trans.commit();

			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}
		
		
		
		return li;
	}
	
	
	public List<Encash_sanction_trn_dao> getencashmenttrn(int empid)
	{
		List<Encash_sanction_trn_dao> li=null;
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		Transaction trans=null;
		try
		{
			 trans=session.beginTransaction();
		     li=session.createCriteria(Encash_sanction_trn_dao.class).add(Property.forName("empid").eq(empid)).list();
			 trans.commit();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}
		
		
		return li;
	}
	
	
  public String getPayBand(String payband)
  {
	  String paybandid="";
	  Session session=SessionFactoryUtils.getSession(sessionFactory, true);
	  Transaction trans=null;
	  try
	  {
		  trans=session.beginTransaction();
		  String sql="SELECT START_BASIC||'-'||END_BASIC AS PAYBAND FROM HRM_PAY_BAND_MST WHERE PAY_BAND_CODE='"+payband+"'";
		  Query query=session.createSQLQuery(sql);
		  Iterator obj=query.list().iterator();
		  while(obj.hasNext())
		  {
			  paybandid=""+obj.next();
			  
		  }
		  
	  }
	  catch(Exception e)
	  {
		e.printStackTrace();  
	  }
	  finally
	  {
		  SessionFactoryUtils.releaseSession(session, sessionFactory);
	  }
	  

	  
	  return paybandid;
	  
  }
  public String getGradePay(String gradepay)
  {
	  String gradepaycode="";
	  Session session=SessionFactoryUtils.getSession(sessionFactory, true);
	  Transaction trans=null;
	  try
	  {
		  trans=session.beginTransaction();
		  String sql="SELECT GRADEPAY FROM HRM_PAY_GRADEPAY_MST WHERE GRADEPAY_CODE='"+gradepay+"'";
		  Query query=session.createSQLQuery(sql);
		  Iterator obj=query.list().iterator();
		  while(obj.hasNext())
		  {
			  gradepaycode=""+obj.next();
			  
		  }
		  trans.commit();
		  
	  }
	  catch(Exception e)
	  {
		e.printStackTrace();  
	  }
	  finally
	  {
		  SessionFactoryUtils.releaseSession(session, sessionFactory);
	  }
	  

	  
	  return gradepaycode;
	  
  }
	

}
