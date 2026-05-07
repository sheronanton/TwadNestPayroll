package com.nic.hrms.payroll.dao.impl;

import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.orm.hibernate3.SessionFactoryUtils;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.InclusionProcess;
import com.nic.hrms.payroll.service.Surrender_Process_Service;

public class Surrender_Process_Impl extends BaseAction implements Surrender_Process_Service {

	private SessionFactory sessionFactory;
	

	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}



	public List<Object[]> getdetails(int office_id,int acct_unitid,int syear,int smonth)
	{
	List<Object[]> list=null;
		
	 List <Object[]> test=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		
		
		try
		{
			 transaction = session.beginTransaction();
			 String sql="SELECT pay_process_id, " 
						 +"  pay_process_desc, " 
						 +"  pay_process_id " 
						 +"  ||'-' " 
						 +"  ||pay_process_desc  as description " 
						 +"FROM hrm_pay_reg_bill_process_mst " 
						 +"WHERE accounting_unit_id    = "+acct_unitid 
						 +"AND accounting_for_office_id= "+office_id 
						 +"AND pay_process_year        = "+syear 
						 +"AND pay_process_month       = "+smonth 
						 +"AND pay_process_status_id!  =7 " 
						 +"AND supplement_type_id      =2" +
						 "ORDER BY description DESC"
						 ;
			 
			 Query query=session.createSQLQuery(sql);	
			 list=query.list();
			 transaction.commit();
		
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return list;


		
	}
	public List<Object[]> getEmployee(int office_id,int acct_unitid,int syear,int smonth)
	{
		List<Object[]> list=null;
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		
		try
		{
			 transaction = session.beginTransaction();
			 String sql  =   "SELECT employee, " +
			 "  empname " +
			 "FROM " +
			 "  (SELECT EMPLOYEE_ID AS EMPLOYEE " +
			 "  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
			 "  WHERE SLS_SANCTION_ID IN " +
			 "    (SELECT SLS_SANCTION_ID " +
			 "    FROM HRM_PAY_SLS_SAN_MST_NEW " +
			 "    WHERE ACCOUNTING_OFFICE_ID="+office_id+" " +
			 "    ) " +
			 "  AND SLS_YEAR         ="+syear+" " +
			 "  AND employee_id NOT IN " +
			 "    (SELECT employee_id " +
			 "    FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
			 "    WHERE PAY_PROCESS_ID IN " +
			 "      (SELECT PAY_PROCESS_ID " +
			 "      FROM HRM_PAY_REG_BILL_PROCESS_MST " +
			 "      WHERE pay_process_year="+syear+" " +
			 "      AND BILL_TYPE_ID      ='SUP' " +
			 "      AND SUPPLEMENT_TYPE_ID=2 " +
			 "      ) " +
			 "    ) " +
			 "  ) sur " +
			 "JOIN " +
			 "  (SELECT employee_id, " +
			 "    employee_name " +
			 "    ||'.' " +
			 "    ||employee_initial AS empname " +
			 "  FROM hrm_mst_employees " +
			 "  ) emp " +
			 "ON emp.employee_id=sur.employee";
		   /* String sql= "SELECT employee, " +
		    "  empname, " +
		    "  flags " +
		    "FROM " +
		    "  (SELECT employee_id AS employee " +
		    "  FROM hrm_pay_el_sur_san_mst " +
		    "  WHERE sanc_office_id =  " + office_id
		    + "  AND sls_year         =  " +syear
		    + "  )sur " +
		    "JOIN " +
		    "  (SELECT employee_id, " +
		    "    employee_name " +
		    "    ||'.' " +
		    "    ||employee_initial AS empname " +
		    "  FROM hrm_mst_employees " +
		    "  ) emp " +
		    "ON emp.employee_id=sur.employee " +
		    "LEFT OUTER JOIN " +
		    "  (SELECT employee_id, 'y' AS flags FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
		    "  )sub1 " +
		    "ON sub1.employee_id=sur.employee";*/ 
			
		
			 
			/*String sql=         "SELECT employee, " +
			 "  empname, " +
			"flag, "+
			"PAY_PROCESS_ID "+
			
			 "FROM " +
			 "  (SELECT employee_id AS employee " +
			 "  FROM hrm_pay_el_sur_san_mst " +
			 "  WHERE sanc_office_id =  " +office_id
			 +"  AND sls_year         =  " +syear
			+ "  )sur " +
			 "JOIN " +
			 "  (SELECT employee_id, " +
			 "    employee_name " +
			 "    ||'.' " +
			 "    ||employee_initial AS empname " +
			 "  FROM hrm_mst_employees " +
			 "  ) emp " +
			 "ON emp.employee_id=sur.employee " +
			 "LEFT OUTER JOIN " +
			 "  (SELECT employee_id, " +
			 " PAY_PROCESS_ID, "+
			 "    'y' AS flag " +
			 "  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
			 "  WHERE pay_process_year="+syear+
			  "  AND pay_process_month = " +smonth+
			
			 "  )sub1 " +
			 "ON sub1.employee_id=sur.employee"; */
			 
			 Query query=session.createSQLQuery(sql);	
			 list= query.list();
			 transaction.commit();
        

			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return list;
	}
	public List<Object[]> getEmployees(int office_id,int acct_unitid,int syear,int smonth)
	{
	List<Object[]> list=null;
	Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
	Transaction transaction = null;
	
	try
	{
		 transaction = session.beginTransaction();
		/* String sql  =   "SELECT employee, " 
						 +"  empname " 
						 +"FROM " 
						 +"  (SELECT employee_id AS employee " 
						 +"  FROM hrm_pay_el_sur_san_mst " 
						 +"  WHERE sanc_office_id    = "+office_id 														
						 +"  AND sls_year            = "+syear 
						 + "  AND employee_id not in " 
						 + "    ( SELECT employee_id FROM HRM_PAY_REG_BILL_PROC_INCLSN  where pay_process_year="+syear+" and pay_process_month="+smonth +
						 "    ) " 
						 +"  ) sur " 
						 +"JOIN " 
						 +"  (SELECT employee_id, " 
						 +"    employee_name " 
						 +"    ||'.' " 
						 +"    ||employee_initial AS empname " 
						 +"  FROM hrm_mst_employees " 
						 +"  ) emp " 
						 +"ON emp.employee_id=sur.employee";*/
	   /* String sql= "SELECT employee, " +
	    "  empname, " +
	    "  flags " +
	    "FROM " +
	    "  (SELECT employee_id AS employee " +
	    "  FROM hrm_pay_el_sur_san_mst " +
	    "  WHERE sanc_office_id =  " + office_id
	    + "  AND sls_year         =  " +syear
	    + "  )sur " +
	    "JOIN " +
	    "  (SELECT employee_id, " +
	    "    employee_name " +
	    "    ||'.' " +
	    "    ||employee_initial AS empname " +
	    "  FROM hrm_mst_employees " +
	    "  ) emp " +
	    "ON emp.employee_id=sur.employee " +
	    "LEFT OUTER JOIN " +
	    "  (SELECT employee_id, 'y' AS flags FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
	    "  )sub1 " +
	    "ON sub1.employee_id=sur.employee";*/ 
		
	System.out.println("welcome to second employeee test");
		 
		String sql=         "SELECT employee, " +
		"  empname, " +
		"  flag, " +
		"  PAY_PROCESS_ID " +
		"FROM " +
		"  (SELECT EMPLOYEE_ID AS EMPLOYEE " +
		"  FROM HRM_PAY_SLS_SAN_EMP_DET_NEW " +
		"  WHERE SLS_SANCTION_ID IN " +
		"    (SELECT SLS_SANCTION_ID " +
		"    FROM HRM_PAY_SLS_SAN_MST_NEW " +
		"    WHERE ACCOUNTING_OFFICE_ID=" +office_id+" " +
		"    ) " +
		"  AND sls_year = " +syear +" " +
		"  )sur " +
		"JOIN " +
		"  (SELECT employee_id, " +
		"    employee_name " +
		"    ||'.' " +
		"    ||employee_initial AS empname " +
		"  FROM hrm_mst_employees " +
		"  ) emp " +
		"ON emp.employee_id=sur.employee " +
		"JOIN " +
		"  (SELECT employee_id, " +
		"    PAY_PROCESS_ID, " +
		"    'y' AS flag " +
		"  FROM HRM_PAY_REG_BILL_PROC_INCLSN " +
		"  WHERE PAY_PROCESS_ID IN " +
		"    (SELECT PAY_PROCESS_ID " +
		"    FROM HRM_PAY_REG_BILL_PROCESS_MST " +
		"    WHERE pay_process_year=" +syear +" " +
		"    AND PAY_PROCESS_MONTH = " +smonth +"" +
		"    AND BILL_TYPE_ID      ='SUP' " +
		"    AND SUPPLEMENT_TYPE_ID=2 " +
		"    ) " +
		"  )sub1 " +
		"ON sub1.employee_id=sur.employee"; 
		 
		 Query query=session.createSQLQuery(sql);	
		 list= query.list();
		 transaction.commit();
    

		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	
	
	return list;
}
	public String getProcessDetails(int process_id)
	{
		String pay_group="";
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		try
		{
			transaction = session.beginTransaction();
			String sql="select pay_bill_group_id from hrm_pay_reg_bill_process_mst where pay_process_id="+process_id;
			
			 Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 pay_group = (String) obj.next();
				 System.out.println("------------------------>i"+pay_group);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
			
		
	
		return pay_group;
	}
	public boolean Addition(InclusionProcess inclobj) {
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;

		try
		{
			transaction = session.beginTransaction();
			
			session.save(inclobj);
			transaction.commit();
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
		return true;
		
	}
 public String getpaysubgroup(int empId)
 {
		String subgroup="";
		Session session = SessionFactoryUtils.doGetSession(sessionFactory,true);
		Transaction transaction = null;
		try
		{
			transaction = session.beginTransaction();
			String sql="select pay_bill_subgroup_id from hrm_pay_bill_group_emp_link where employee_id="+empId;
			
			 Query query =session.createSQLQuery(sql);
			 Iterator obj=query.list().iterator();
			 while(obj.hasNext()){
				 subgroup = (String) obj.next();
				 System.out.println("------------------------>i"+subgroup);
				 }
  		}
  		catch(Exception e)
  		{
  			e.printStackTrace();
  		}
			
		
	
		return subgroup;
	
	 
 }

	
	
}
