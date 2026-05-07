package com.nic.hrms.payroll.action;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.Getpay;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.model.Pay_Element_dao;
import com.nic.hrms.payroll.service.SurrenderDetailsService;


public class Surrender_details_updation extends BaseAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	SurrenderDetailsService surrenderservice;
    


	
	public SurrenderDetailsService getSurrenderservice() {
		return surrenderservice;
	}


	public void setSurrenderservice(SurrenderDetailsService surrenderservice) {
		this.surrenderservice = surrenderservice;
	}

	List<Object[]> objsearchlist;
	List<Object[]> getdetail;
	private  List<Pay_El_Sur_San_trn_dao> santrn;
	ArrayList<Object[]> basicdetails;
	
	/* Model Objects */
	
	private Getpay getpayobj;
	private Pay_El_Sur_pay_details_dao pay_san_dao;
	private Pay_El_Sur_San_trn_dao     san_trn_dao;
	private Pay_El_Sur_Sanction_dao    sur_san_dao;
	private Pay_Element_dao            element_dao;
	
	/* Variable Declaration */
	
	private int emp_id;
	private int count_days;
	private int syear;
	private int smonth;
	private int total_days;
	private String slscod;
	
	/*  Model objects Getter and Setter */
	
	public Getpay getGetpayobj() {
		return getpayobj;
	}


	public void setGetpayobj(Getpay getpayobj) {
		this.getpayobj = getpayobj;
	}
	
	

	public Pay_El_Sur_pay_details_dao getPay_san_dao() {
		return pay_san_dao;
	}


	public void setPay_san_dao(Pay_El_Sur_pay_details_dao paySanDao) {
		pay_san_dao = paySanDao;
	}


	public Pay_El_Sur_San_trn_dao getSan_trn_dao() {
		return san_trn_dao;
	}


	public void setSan_trn_dao(Pay_El_Sur_San_trn_dao sanTrnDao) {
		san_trn_dao = sanTrnDao;
	}


	public Pay_Element_dao getElement_dao() {
		return element_dao;
	}


	public void setElement_dao(Pay_Element_dao elementDao) {
		element_dao = elementDao;
	}


	public Pay_El_Sur_Sanction_dao getSur_san_dao() {
		return sur_san_dao;
	}


	public void setSur_san_dao(Pay_El_Sur_Sanction_dao surSanDao) {
		sur_san_dao = surSanDao;
	}
	

	
	 public int getEmp_id() {
		return emp_id;
	}


	public void setEmp_id(int empId) {
		emp_id = empId;
	}


	public int getCount_days() {
		return count_days;
	}


	public void setCount_days(int countDays) {
		count_days = countDays;
	}


	public int getSyear() {
		return syear;
	}


	public void setSyear(int syear) {
		this.syear = syear;
	}


	public int getSmonth() {
		return smonth;
	}


	public void setSmonth(int smonth) {
		this.smonth = smonth;
	}


	public int getTotal_days() {
		return total_days;
	}


	public void setTotal_days(int totalDays) {
		total_days = totalDays;
	}


	public String getSlscod() {
		return slscod;
	}


	public void setSlscod(String slscod) {
		this.slscod = slscod;
	}


/*         Action Methods Start */	
	
	
	
	public String GetBasic()
	{
		try{
			System.out.println("WELCOME TO GET BASIC");
			    int basic=0,dearallow=0,hraamt=0,ccaamt=0,totalamount=0,perday=0,slstot=0;
			    int halfbasic=0,halfda=0,halfhra=0,halfcca=0,halftotal=0,halfperday=0,entry=0;
			   
			    StringBuffer xmlString = new StringBuffer();
				PrintWriter out = getResponse().getWriter();
				xmlString.append("<response>");
				emp_id=getpayobj.getEmp_id();
				syear=getpayobj.getSyear();
				smonth=getpayobj.getSmonth();
				int total_days1=getpayobj.getTotal_days();
				total_days=30;
				count_days=getpayobj.getCount_days();
				slscod=getpayobj.getSlscod();
				
				System.out.println("SLSOD : "+slscod);
				 int year=surrenderservice.getLastPay_Year(emp_id);
		            int month=surrenderservice.getLastPay_Month(emp_id);
		            syear=year;
		            smonth=month;
		            
		            slscod="01/"+month+"/"+ year;
		            System.out.println("SLSOD : "+"01/"+month+"/"+ year);  
				entry=surrenderservice.getData(emp_id,syear);
				basic=surrenderservice.getBasicdetails(emp_id, slscod);
				dearallow=surrenderservice.getdaamt(emp_id,slscod);
				hraamt=surrenderservice.gethraamt(emp_id, syear, smonth,slscod);
				ccaamt=surrenderservice.getccaamt(emp_id, syear, smonth,slscod);
				totalamount=basic+dearallow+hraamt+ccaamt;
				perday=totalamount/total_days;
				slstot=perday*count_days;
				float test=((float)basic* (float)count_days)/(float)total_days;
				System.out.println("the value "+test);
				halfbasic=(int) Math.round(test);
				
				halfda=(int) Math.round(((float)dearallow*(float)count_days)/(float)total_days);

				halfhra=(int) Math.round(((float)hraamt*(float)count_days)/(float)total_days);
				System.out.println("Hra amount =" +halfhra);
				halfcca=(int) Math.round(((float)ccaamt*(float)count_days)/(float)total_days);
				halftotal=halfbasic+halfda+halfhra+halfcca;
				halfperday=slstot/count_days;
			    System.out.println("half per day "+halfperday);
				
				
			    
			    
				objsearchlist=surrenderservice.getpayband(emp_id);
				xmlString.append("<command>GetBasic</command>");
			    xmlString.append("<flag>success</flag>");
			  
			         xmlString.append("<entry>" +entry+ "</entry>");
				
		    	     xmlString.append("<basic>" +basic+ "</basic>");
					 xmlString.append("<da>" +dearallow+ "</da>");
					 xmlString.append("<hra>" +hraamt+ "</hra>");
					 xmlString.append("<cca>" +ccaamt+ "</cca>");
					 xmlString.append("<totalamt>" +totalamount+ "</totalamt>");
					 xmlString.append("<perday>" +perday+ "</perday>");
					 xmlString.append("<slstot>" +slstot+ "</slstot>");	
					 
					 
					 xmlString.append("<halfbasic>" +halfbasic+ "</halfbasic>");
					 xmlString.append("<halfda>" +halfda+ "</halfda>");
					 xmlString.append("<halfhra>" +halfhra+ "</halfhra>");
					 xmlString.append("<halfcca>" +halfcca+ "</halfcca>");
					 xmlString.append("<halftotal>" +halftotal+ "</halftotal>");
					 xmlString.append("<halfperday>" +halfperday+ "</halfperday>");
					 xmlString.append("<total_days>" +total_days1+ "</total_days>");
					 xmlString.append("<count_days>" +count_days+ "</count_days>");

								
					 for(Object[] tl: objsearchlist)
					 {
						Object[] temp=tl;
			    	     xmlString.append("<record>");
						
						 xmlString.append("<payband>" +temp[1]+ "</payband>");
						 xmlString.append("<gradepay>" +temp[2]+ "</gradepay>");
						 xmlString.append("<basicpay>" +temp[3]+ "</basicpay>");
						 xmlString.append("<bandcode>" +temp[4]+ "</bandcode>");
						 xmlString.append("<gradecode>" +temp[5]+ "</gradecode>");
						 
						 
						 
						 
						 xmlString.append("</record>");				
			       }
			   
			     xmlString.append("</response>");
				 getResponse().setContentType("text/xml");
				 System.out.println(xmlString.toString());
				 out.println(xmlString.toString());
				 out.flush();
				 out.close();
				
				
				
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}

		
		return null;
	}
	
	public String Add()
	{
		try
		{
			HttpSession session=getRequest().getSession();
			
			
			String updatedby = (String) session.getAttribute("UserId");
			System.out.println("user id "+updatedby);
			DateFormat dateFormat= new SimpleDateFormat("dd/mm/yyyy");
	        java.util.Date date= new java.util.Date();
	        String dateString= dateFormat.format(date);
			java.sql.Timestamp ts=null;
			try {
				ts = new java.sql.Timestamp(dateFormat.parse(dateString).getTime());
			} catch (ParseException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
					
			
			int monthbasic=element_dao.getMonthbasic();
			int monthda=element_dao.getMonthda();
			int monthhra=element_dao.getMonthhra();
			int monthcca=element_dao.getMonthcca();
			
			int halfbasic=element_dao.getHalfbasic();
			int halfda=element_dao.getHalfda();
			int halfhra=element_dao.getHalfhra();
			int halfcca=element_dao.getHalfcca();
			
			int desigid=surrenderservice.getDesigId(pay_san_dao.getEmpid());
			
			StringBuffer xmlString = new StringBuffer();
			PrintWriter out = getResponse().getWriter();
			xmlString.append("<response>");
			
			/*   HRM_PAY_EL_SUR_PAY_DETAILS  */
			pay_san_dao.setDesigid(desigid);
			pay_san_dao.setUpdatedBy(updatedby);
			pay_san_dao.setUpdatedDate(ts);
			pay_san_dao.setProcessflowid("CR");
			
			
		
					
			surrenderservice.savepaysurrender(pay_san_dao);
			
			
			int slsno=surrenderservice.getSlsno(pay_san_dao.getEmpid());
			
			/*      HRM_PAY_EL_SUR_SAN_MST          */
			sur_san_dao.setSlssanctionid(slsno);
			sur_san_dao.setUpdatedBy(updatedby);
			sur_san_dao.setUpdatedDate(ts);
			sur_san_dao.setProcessflowid("CR");
			sur_san_dao.setLink_process("N");
			
			surrenderservice.savesurrendermst(sur_san_dao);
			/* HRM_PAY_EL_SUR_SAN_TRN  */
			
			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E01");
			san_trn_dao.setPay_value_month(monthbasic);
			san_trn_dao.setPay_element_sls(halfbasic);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid("CR");
			
			surrenderservice .savesanctiontrn(san_trn_dao);
			
			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E05");
			san_trn_dao.setPay_value_month(monthda);
			san_trn_dao.setPay_element_sls(halfda);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid("CR");
			
			surrenderservice .savesanctiontrn(san_trn_dao);
		
			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E06");
			san_trn_dao.setPay_value_month(monthhra);
			san_trn_dao.setPay_element_sls(halfhra);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid("CR");
			
			surrenderservice .savesanctiontrn(san_trn_dao);
			
			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E07");
			san_trn_dao.setPay_value_month(monthcca);
			san_trn_dao.setPay_element_sls(halfcca);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid("CR");
			
			surrenderservice .savesanctiontrn(san_trn_dao);
	
			xmlString.append("<command>Add</command>");
			 xmlString.append("<flag>success</flag>");
			 xmlString.append("</response>");
			getResponse().setContentType("text/xml");
			System.out.println(xmlString.toString());
				out.println(xmlString.toString());
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return null;
	}
	
	public String GetDetails()
	{
		 try
		 {
				StringBuffer xmlString = new StringBuffer();
				PrintWriter out = getResponse().getWriter();
				xmlString.append("<response>");
				 xmlString.append("<command>getDetails</command>");
				boolean flag = false;
		  int empid=getpayobj.getEmp_id();
		  int slsyear=getpayobj.getSyear();
		  System.out.println("employee id: "+empid+" Slsyear :"+slsyear);
		  
		  
		  List<Pay_El_Sur_pay_details_dao> li=surrenderservice.getpaydetails(empid,slsyear);
		  
			for(Pay_El_Sur_pay_details_dao tmp:li)
			{
				 xmlString.append("<sanctionid>"+tmp.getSlssanctionid()+ "</sanctionid>");
				 xmlString.append("<paybandid>"+tmp.getPaybandid()+ "</paybandid>");
				 xmlString.append("<gradepaycode>"+tmp.getGradepaycode()+ "</gradepaycode>");
				 xmlString.append("<slsadate>"+tmp.getSlsdate2()+ "</slsadate>");
				 xmlString.append("<processflow>"+tmp.getProcessflowid()+ "</processflow>");

			}
		  List<Pay_El_Sur_Sanction_dao> li1 =surrenderservice.getmstdetails(empid,slsyear);
		  
		  for(Pay_El_Sur_Sanction_dao tmp:li1)
			{
				
				 xmlString.append("<offname>"+tmp.getOfficername()+ "</offname>");
				 xmlString.append("<offdesig>"+tmp.getOfficerdesig()+ "</offdesig>");
				 xmlString.append("<sanprocno>"+tmp.getSanprocno()+ "</sanprocno>");
				 xmlString.append("<sanprocdate>"+tmp.getSanprocdate2()+ "</sanprocdate>");
				 xmlString.append("<sancdays>"+tmp.getNoofdaysencashed()+ "</sancdays>");
				 xmlString.append("<remark>"+tmp.getRemarks()+ "</remark>");
				 
				 

			}
		  
		  santrn=surrenderservice.getsanctiontrndetails(empid,slsyear);
		  Iterator<Pay_El_Sur_San_trn_dao> iterator = santrn.iterator();
		  while(iterator.hasNext()){
			  Pay_El_Sur_San_trn_dao iter = iterator.next();
				 System.out.println("-------------------------->system print for payelement ="+iter.getPay_element_id());
				 System.out.println("-------------------------->system print for payelement value ="+iter.getPay_value_month());
				/* int  branch = iter.getBranchId();
				 String bName = (iter.getBranchName()).trim();*/
				 xmlString.append("<record>");
				 xmlString.append("<payid>"+iter.getPay_element_id()+ "</payid>");
				 xmlString.append("<monthvalue>"+iter.getPay_value_month()+ "</monthvalue>");
				 xmlString.append("<slsvalue>"+iter.getPay_element_sls()+"</slsvalue>");
				 xmlString.append("<flowid>"+iter.getProcessflowid()+"</flowid>");
				 xmlString.append("</record>");
				 flag = true;
			    }
		  
		  if(flag) {
				 xmlString.append("<flag>success</flag>");	 
			 } else {
				 xmlString.append("<flag>failure</flag>");
			 }
			 
			 xmlString.append("</response>");
			 getResponse().setContentType("text/xml");
			 System.out.println(xmlString.toString());
			 out.println(xmlString.toString());
		  
		  
		  
		  
		 }
		 catch(Exception e)
		 {
			 
		 }
		return null;
	}
	
}
