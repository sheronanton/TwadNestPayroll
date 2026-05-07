package com.nic.hrms.payroll.dao.impl;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Property;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import com.nic.hrms.payroll.model.Getpay;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.service.SurrenderDetailsService;


public class SurrenderDetailsImpl implements SurrenderDetailsService{

	
	private SessionFactory sessionFactory;
	private Getpay getpayobj;
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	public Getpay getGetpayobj() {
		return getpayobj;
	}
	public void setGetpayobj(Getpay getpayobj) {
		this.getpayobj = getpayobj;
	}
	
	public List<Object[]> getpayband(int empId ) {
		
		List<Object[]> list=null;
		
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		
		try
		{
			 transaction = session.beginTransaction();
			 String sql="SELECT EMPLOYEE_ID, PAY_BAND_CODE ||'  -'||PAY_BAND as payband,   GRADEPAY,  BASIC_PAY,PAY_BAND_CODE,GRADEPAY_CODE  FROM HRM_PAY_EMP_BASICPAY_VIEW  where employee_id="+empId;
 
			 Query query=session.createSQLQuery(sql);	
			 list=query.list();
			 transaction.commit();
        for(Object[] tl: list)
			 {
				Object[] temp=tl;
				System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>"+temp[0]+"\t"+temp[1]+"\t"+temp[2]+"\t"+temp[3]);
				//System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> OFFICE ID"+(Object)temp[0]);			
			 }	
 
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return list;

	    }
	public int getData(int emp_id,int slsyear)
	{
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		
		int exist=0;
	
  			

			System.out.println("pay details "+emp_id+""+slsyear);
			List<Pay_El_Sur_Sanction_dao> Nm=null;
			
			Transaction trans = null;
			
			try {	
				
					trans = session.beginTransaction();
					
					Query qry=session.createQuery("from Pay_El_Sur_Sanction_dao where empid=:Empid and slsyear=:Slsyear ");
					
					qry.setInteger("Empid", emp_id);
					qry.setInteger("Slsyear", slsyear);
					Nm=qry.list();
					exist=Nm.size();
				
					
					trans.commit();
	  	  
		
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  
		return exist;
		
		
	}
	
	
	
      public int  getBasicdetails(int empId,String slscod)
      {    	   	  
    	  
         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
  		 Transaction transaction = null;
  		 int basicpay=0;
  		try
  		{
  			
  			 System.out.println("slsdate "+slscod);
  			 transaction = session.beginTransaction();
	  	     String sql=    " SELECT hrm_pay_get_basic("+empId+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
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

      public int  getdaamt(int empId,String slscod)
      {    	   	  
    	  
         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
  		 Transaction transaction = null;
  		 int daamt=0;
  		try
  		{
  			
  			 System.out.println("slsdate "+slscod);
  			 transaction = session.beginTransaction();
	  	     String sql=    " SELECT hrm_pay_get_da_amt_new_encash("+empId+",to_date('"+slscod+"','dd/mm/yyyy')) AS val FROM dual " ;
	  	    System.out.println("Sql Query :"+sql);
	  	     Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 daamt = Integer.parseInt(""+obj.next());
				 System.out.println("------------------------>i"+daamt);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  

    	  return daamt;
      }
	
      public int  gethraamt(int empId,int syear,int smonth,String slscod)
      {    	   	  
    	  
         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
  		 Transaction transaction = null;
  		 int hraamt=0;
  		try
  		{
  			
  			
  			 transaction = session.beginTransaction();
	  	     String sql=    " select coalesce(hrm_pay_get_hra_amt("+empId+","+syear+","+smonth+",1,to_date('"+slscod+"','dd/mm/yyyy')),0) as hravalue from dual";
	  	    System.out.println("Sql Query :"+sql);
	  	     Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 hraamt = Integer.parseInt(""+obj.next());
				 System.out.println("------------------------>i"+hraamt);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  

    	  return hraamt;
      }
	
      public int  getccaamt(int empId,int syear,int smonth,String slscod)
      {    	   	  
    	  
         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
  		 Transaction transaction = null;
  		 int ccaamt=0;
  		try
  		{
  			
  			
  			 transaction = session.beginTransaction();
	  	     String sql=    " select coalesce(hrm_pay_get_cca_amt_sls("+empId+","+syear+","+smonth+",1,to_date('"+slscod+"','dd/mm/yyyy')),0) as ccavalue from dual";
	  	     System.out.println("Sql Query :"+sql);
	  	     Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 ccaamt = Integer.parseInt(""+obj.next());
				 System.out.println("------------------------>i"+ccaamt);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  

    	  return ccaamt;
      }
	  public int getDesigId(int empid)
	  {    	   	  
    	  
	         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
	  		 Transaction transaction = null;
	  		 int employee=0;
	  		try
	  		{
	  			
	  			
	  			 transaction = session.beginTransaction();
		  	     String sql=    " select designation_id from hrm_emp_current_posting where employee_id="+empid;
		  	     Query query =session.createSQLQuery(sql);
				 Iterator obj=query.list().iterator();
				 while(obj.hasNext()){
					 employee = Integer.parseInt(""+obj.next());
					 
					 }
	  		}
	  		catch(Exception e)
	  		{
	  			e.printStackTrace();
	  		}
	    	  

	    	  return employee;
	      }
	
	  public boolean savepaysurrender(Pay_El_Sur_pay_details_dao pay_san_dao)
	  {
		  
			  
		  
			Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
			Transaction trans = null;
		try {			
			trans = session.beginTransaction();
			session.save(pay_san_dao);
			trans.commit();
			} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}	
		  
		  
		return true;
		  
	  }
	
	 public boolean savesurrendermst(Pay_El_Sur_Sanction_dao    sur_san_dao)
	 {

			Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
			Transaction trans = null;
		try {			
			trans = session.beginTransaction();
			session.save(sur_san_dao);
			trans.commit();
			} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally{
			SessionFactoryUtils.releaseSession(session, sessionFactory);
		}	

		 
		 return true;
	 }
	
	
	public boolean savesanctiontrn(Pay_El_Sur_San_trn_dao san_trn_dao)
	{
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
	try {			
		trans = session.beginTransaction();
		session.save(san_trn_dao);
		trans.commit();
		} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}finally{
		SessionFactoryUtils.releaseSession(session, sessionFactory);
	}	

		
		return true;
		
	}
	
	  public int  getSlsno(int empId)
      {    	   	  
    	  
         Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
  		 Transaction transaction = null;
  		 int slsno=0;
  		try
  		{
  			 transaction = session.beginTransaction();
	  	     String sql=    " select max(SLS_SANCTION_ID) as slsno from HRM_PAY_EL_SUR_PAY_DETAILS where employee_id="+empId+" and process_flow_id<>'FR'";
	  	     Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 slsno = Integer.parseInt(""+obj.next());
				 System.out.println("------------------------>i"+slsno);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  

    	  return slsno;
      }
	
	 public List<Pay_El_Sur_San_trn_dao> getsanctiontrndetails(int empid,int slsyear)
	 {
		 
		 Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
			List<Pay_El_Sur_San_trn_dao> ajaxobj = null;
			Transaction trans = null;
			try{
				System.out.println("------------------------------->empid"+empid);
				trans = session.beginTransaction();
				
			    ajaxobj =  session.createCriteria(Pay_El_Sur_San_trn_dao.class).add(Property.forName("empid").eq(empid))
			    .add(Property.forName("slsyear").eq(slsyear)).list();
		
				System.out.println("ajaxobj..--------------------->" + ajaxobj);
				trans.commit();
				
			}catch(Exception e){
				e.printStackTrace();
				System.out.println("-------------------------------> error in  daoImpl");
				
			}finally{
				SessionFactoryUtils.releaseSession(session, sessionFactory);
			}
			
			return ajaxobj; 
		 
		 
	 }
	public List<Pay_El_Sur_pay_details_dao> getpaydetails(int empid,int slsyear)
	{
		System.out.println("pay details "+empid+""+slsyear);

		List<Pay_El_Sur_pay_details_dao> Nm=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
				
				Query qry=session.createQuery("from Pay_El_Sur_pay_details_dao where empid=:Empid and slsyear=:Slsyear ");
				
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
	public   List<Pay_El_Sur_Sanction_dao> getmstdetails(int emp_id,int slsyear)
	{

		System.out.println("pay details "+emp_id+""+slsyear);
		List<Pay_El_Sur_Sanction_dao> Nm=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory, true);
		Transaction trans = null;
		
		try {	
			
				trans = session.beginTransaction();
				
				Query qry=session.createQuery("from Pay_El_Sur_Sanction_dao where empid=:Empid and slsyear=:Slsyear ");
				
				qry.setInteger("Empid", emp_id);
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
	public int getLastPay_Month(int empid) {
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		
		int smonth=0;
	
  			

		
			List<Pay_El_Sur_Sanction_dao> Nm=null;
			
			Transaction trans = null;
			
			try {	
				
					trans = session.beginTransaction();
					String sql=    " select salary_month from HRM_PAY_LASTPAY_DRAWN_MST where employee_id="+empid;
			  	     Query query =session.createSQLQuery(sql);
			  	   
					 Iterator obj=query.list().iterator();
					 while(obj.hasNext()){
						 smonth = Integer.parseInt(""+obj.next());
						 System.out.println("------------------------>i"+smonth);
						 }
					
					
				
					
					trans.commit();
	  	  
		
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  
		return smonth;
		
		
	}
	@Override
	public int getLastPay_Year(int empid) {
		Session session=SessionFactoryUtils.getSession(sessionFactory, true);
		
		int syear=0;
	
  			

		
			List<Pay_El_Sur_Sanction_dao> Nm=null;
			
			Transaction trans = null;
			
			try {	
				
					trans = session.beginTransaction();
					String sql=    "select salary_year from HRM_PAY_LASTPAY_DRAWN_MST where employee_id="+empid;
			  	     Query query =session.createSQLQuery(sql);
			  	   
					 Iterator obj=query.list().iterator();
					 while(obj.hasNext()){
						 syear = Integer.parseInt(""+obj.next());
						 System.out.println("------------------------>i"+syear);
						 }
					
					
				
					
					trans.commit();
	  	  
		
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
    	  
		return syear;
		
		
	}
	
	
      }
   
