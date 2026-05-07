package com.nic.hrms.payroll.dao.impl;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Property;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import com.nic.hrms.payroll.model.Encash_sanction_trn_dao;
import com.nic.hrms.payroll.model.MstOfficesModel;
import com.nic.hrms.payroll.model.com_acct_units_dao;
import com.nic.hrms.payroll.model.hrm_pay_elements_mst_dao;
import com.nic.hrms.payroll.service.Basic_Details_service;

public class Basic_Details_Impl implements Basic_Details_service {

	private SessionFactory sessionFactory;

	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	
	
	public int getOfficeId(int empid)
	{
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		int office_id=0;
		Transaction transaction=null;
		try
		{
		   transaction=session.beginTransaction();
		   String sql="select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID="+empid;
		   
		   Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				String office =""+obj.next();
				office_id=Integer.parseInt(office);
				 System.out.println("------------------------>i"+office_id);
				 }
			 transaction.commit();

			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		return office_id;
	}

  public String getOfficeName(int offid)
  {
	  
	  String office_name="";
	  
	  Session session=SessionFactoryUtils.doGetSession(sessionFactory, true);
	  
	  
	  Transaction transaction=null;
	  try
	  {
		  transaction=session.beginTransaction();
		  String sql="SELECT OFFICE_NAME FROM COM_MST_OFFICES WHERE OFFICE_ID="+offid;
		  Query query=session.createSQLQuery(sql);
		  Iterator obj=query.list().iterator();
		  while(obj.hasNext()){
			   office_name=""+obj.next();
		  }
		  
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
		  
	  }

	  
	  return office_name;
	  
	  
  }


public List<com_acct_units_dao> getacctDetails(int empid, int officeId) {
	
	List acctdetails = null;
	int wingno=0;
	Session session=SessionFactoryUtils.doGetSession(sessionFactory, true);
	Transaction transaction=null;
	try
	{
		transaction=session.beginTransaction();
		
		if(officeId==5000)
		{
			String sql="select OFFICE_WING_SINO from hrm_emp_current_wing where employee_id="+empid+" and office_id="+officeId;
			Query query=session.createSQLQuery(sql);
			Iterator obj=query.list().iterator();
			while(obj.hasNext()){
				String  wingno1=""+obj.next();
				wingno=Integer.parseInt(wingno1);
				
			  }
			acctdetails= session.createCriteria(com_acct_units_dao.class).add(Property.forName("acc_office_id").eq(officeId)).add(Property.forName("off_wing").eq(wingno)).list();
			
		}
		else
		{
			System.out.println("welcome to other offices"+officeId);
		acctdetails=session.createCriteria(com_acct_units_dao.class).add(Property.forName("acc_office_id").eq(officeId)).list();
		}

	}
	catch (Exception e) {
		e.printStackTrace();
	}
	
	
	return acctdetails;
}

@Override
public List<MstOfficesModel> getOfficeDetails(int empid, int officeId) {
	
	    int unitid=0;
	    int acc_offid=0;
	    List off_details=null;
	    Session session=SessionFactoryUtils.doGetSession(sessionFactory, true);
	    Transaction trans=null;
	    try
	    {
	    	trans=session.beginTransaction();
	    	 String sql="select ACCOUNTING_UNIT_ID from FAS_MST_ACCT_UNIT_OFFICES where ACCOUNTING_FOR_OFFICE_ID="+officeId;
	    	 Query query=session.createSQLQuery(sql);
				Iterator obj=query.list().iterator();
				while(obj.hasNext()){
					String  wingno1=""+obj.next();
					unitid=Integer.parseInt(wingno1);
					
				  }
				String sql2="SELECT ACCOUNTING_FOR_OFFICE_ID FROM FAS_MST_ACCT_UNIT_OFFICES WHERE ACCOUNTING_UNIT_ID= "+unitid;
				 Query query1=session.createSQLQuery(sql2);
					Iterator obj1=query1.list().iterator();
					while(obj1.hasNext()){
						String  wingno1=""+obj1.next();
						acc_offid=Integer.parseInt(wingno1);
						
					  }
					System.out.println("accounting office id ="+acc_offid);
				
					off_details=session.createCriteria(MstOfficesModel.class).add(Property.forName("office_id1").eq(acc_offid)).list();
						
					
				
				
				
	    }
	    catch(Exception e)
	    {
	    	e.printStackTrace();
	    }
	    
	    
	    
	    return off_details;
	
	
}


public List<hrm_pay_elements_mst_dao> getelementsdetails()
{
	List pay_elements=null;
	Session session=SessionFactoryUtils.doGetSession(sessionFactory, true);
	Transaction trans=null;
	String earntype="E";
	try
	{
		trans=session.beginTransaction();
		pay_elements=session.createCriteria(hrm_pay_elements_mst_dao.class).add(Property.forName("payElementTypeId").eq(earntype)).list();
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return pay_elements;
}

   
 
	
	
}
