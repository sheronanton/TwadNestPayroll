package com.nic.hrms.payroll.action;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.Getpay;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_Sanction_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_pay_details_dao;
import com.nic.hrms.payroll.model.Pay_Element_dao;
import com.nic.hrms.payroll.model.getdetails_dao;
import com.nic.hrms.payroll.service.SurrenderDetailsService;
import com.nic.hrms.payroll.service.Surrender_validation_Service;

public class Surrender_details_validation extends BaseAction{

	
	PrintWriter out;
	/**
	 * 
	 */

	private static final long serialVersionUID = 1L;
	Surrender_validation_Service service_validation;
	SurrenderDetailsService surrenderservice;
	public getdetails_dao getobj;
	
	private Getpay getpayobjnew;
	public Pay_El_Sur_pay_details_dao payobj;

	private Pay_El_Sur_San_trn_dao     san_trn_dao;
	private Pay_El_Sur_Sanction_dao    sur_san_dao;
	private Pay_Element_dao            element_dao;
	List<Object[]> objsearchlist;
	List<Object[]> getdetail;

	private int count_days;
	private int syear;
	private int smonth;
	private int total_days;
	private String slscod;
	
	public Pay_Element_dao getElement_dao() {
		return element_dao;
	}
	public void setElement_dao(Pay_Element_dao elementDao) {
		element_dao = elementDao;
	}
	String pay_val="",pay_band="";
	public Pay_El_Sur_pay_details_dao getPayobj() {
		return payobj;
	}
	public void setPayobj(Pay_El_Sur_pay_details_dao payobj) {
		this.payobj = payobj;
	}
	public String getPay_val() {
		return pay_val;
	}
	public void setPay_val(String payVal) {
		pay_val = payVal;
	}
	public String getPay_band() {
		return pay_band;
	}
	public void setPay_band(String payBand) {
		pay_band = payBand;
	}
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int empId) {
		emp_id = empId;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public getdetails_dao getGetobj() {
		return getobj;
	}
	public void setGetobj(getdetails_dao getobj) {
		this.getobj = getobj;
	}
	private int emp_id;
	private int sls_year;

	public Surrender_validation_Service getService_validation() {
		return service_validation;
	}
	public void setService_validation(Surrender_validation_Service serviceValidation) {
		service_validation = serviceValidation;
	}
	
	public Pay_El_Sur_San_trn_dao getSan_trn_dao() {
		return san_trn_dao;
	}
	public void setSan_trn_dao(Pay_El_Sur_San_trn_dao sanTrnDao) {
		san_trn_dao = sanTrnDao;
	}
	public Pay_El_Sur_Sanction_dao getSur_san_dao() {
		return sur_san_dao;
	}
	public void setSur_san_dao(Pay_El_Sur_Sanction_dao surSanDao) {
		sur_san_dao = surSanDao;
	}
	public int getSls_year() {
		return sls_year;
	}
	public void setSls_year(int slsYear) {
		sls_year = slsYear;
	}
	public Getpay getGetpayobjnew() {
		return getpayobjnew;
	}
	public void setGetpayobjnew(Getpay getpayobjnew) {
		this.getpayobjnew = getpayobjnew;
	}
	public SurrenderDetailsService getSurrenderservice() {
		return surrenderservice;
	}
	public void setSurrenderservice(SurrenderDetailsService surrenderservice) {
		this.surrenderservice = surrenderservice;
	}
	public List<Object[]> getObjsearchlist() {
		return objsearchlist;
	}
	public void setObjsearchlist(List<Object[]> objsearchlist) {
		this.objsearchlist = objsearchlist;
	}
	public List<Object[]> getGetdetail() {
		return getdetail;
	}
	public void setGetdetail(List<Object[]> getdetail) {
		this.getdetail = getdetail;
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
	
	
	public String GetBasic()
	{
		try{
			
			    int basic=0,dearallow=0,hraamt=0,ccaamt=0,totalamount=0,perday=0,slstot=0;
			    int halfbasic=0,halfda=0,halfhra=0,halfcca=0,halftotal=0,halfperday=0;
			    StringBuffer xmlString = new StringBuffer();
				PrintWriter out = getResponse().getWriter();
				xmlString.append("<response>");
				emp_id=getpayobjnew.getEmp_id();
				syear=getpayobjnew.getSyear();
				smonth=getpayobjnew.getSmonth();
				int total_days1=getpayobjnew.getTotal_days();
				total_days=30;
				count_days=getpayobjnew.getCount_days();
				slscod=getpayobjnew.getSlscod();
				System.out.println(slscod);
				basic=service_validation.getBasicdetails(emp_id, syear, smonth, total_days, count_days,slscod);
				System.out.println(basic);
				//dearallow=surrenderservice.getdaamt(emp_id, syear, smonth, total_days, count_days,slscod);
				//hraamt=surrenderservice.gethraamt(emp_id, syear, smonth, total_days, count_days,slscod);
				//ccaamt=surrenderservice.getccaamt(emp_id, syear, smonth, total_days, count_days,slscod);
				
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
	
	
	
	

	public void Add(){
		StringBuffer xmlString = new StringBuffer();
		try {
			HttpSession session=getRequest().getSession();
			xmlString.append("<response>");
			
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
//			
			int halfbasic=element_dao.getHalfbasic();
			int halfda=element_dao.getHalfda();
			int halfhra=element_dao.getHalfhra();
			int halfcca=element_dao.getHalfcca();
			String flow_id=element_dao.getProcessflowid();
			
			
			
			PrintWriter out = getResponse().getWriter();
			
//			System.out.println("sls_id : "+payobj.getSlssanctionid());
//			System.out.println("getEmpid : "+payobj.getEmpid());
//			System.out.println("Grade Pay Code : "+payobj.getGradepaycode());
//			System.out.println("Pay band Id : "+payobj.getPaybandid());
			/*   HRM_PAY_EL_SUR_PAY_DETAILS  */
			System.out.println("WELCOME TO ADD FUNCTION");
			payobj.setDesigid(13);
			payobj.setUpdatedBy(updatedby);
			payobj.setUpdatedDate(ts);
			payobj.setProcessflowid(flow_id);
			boolean check =service_validation.savepaysurrender(payobj);
//			
			System.out.println(check);
			System.out.println(sur_san_dao.getSanprocdate2());
			
			
			
			DateFormat formater = new SimpleDateFormat("dd/MM/yyyy");  
			java.util.Date parsedUtilDate = formater.parse(sur_san_dao.getSanprocdate2());  
			java.sql.Date sqltDate= new java.sql.Date(parsedUtilDate.getTime()); 
			
			
			
			
			
			
			
			
//			/*      HRM_PAY_EL_SUR_SAN_MST          */
		     	System.out.println(sqltDate);
		    	System.out.println(sur_san_dao.getSlssanctionid());
			sur_san_dao.setUpdatedBy(updatedby);
			sur_san_dao.setUpdatedDate(ts);
			sur_san_dao.setProcessflowid(flow_id);
			sur_san_dao.setSanprocdate(sqltDate);
					
			
		
		    
			check=service_validation.savesurrendermst(sur_san_dao);
			System.out.println(check);
//			
//		//	int slsno=surrenderservice.getSlsno(pay_san_dao.getEmpid());
//			/* HRM_PAY_EL_SUR_SAN_TRN  */
//			int slno=
//			
//			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E01");
			san_trn_dao.setPay_value_month(monthbasic);
			san_trn_dao.setPay_element_sls(halfbasic);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid(flow_id);
			
			check =service_validation .savesanctiontrn(san_trn_dao);
//			
//			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E05");
			san_trn_dao.setPay_value_month(monthda);
			san_trn_dao.setPay_element_sls(halfda);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid(flow_id);
//			
			check =service_validation .savesanctiontrn(san_trn_dao);
//		
//			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E06");
			san_trn_dao.setPay_value_month(monthhra);
			san_trn_dao.setPay_element_sls(halfhra);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid(flow_id);
//			
			check =service_validation .savesanctiontrn(san_trn_dao);
//			
//			san_trn_dao.setSlssanctionid(slsno);
			san_trn_dao.setPay_element_id("E07");
			san_trn_dao.setPay_value_month(monthcca);
			san_trn_dao.setPay_element_sls(halfcca);
			san_trn_dao.setUpdatedBy(updatedby);
			san_trn_dao.setUpdatedDate(ts);
			san_trn_dao.setProcessflowid(flow_id);
//			
			check =service_validation .savesanctiontrn(san_trn_dao);
			System.out.println("FINAL : "+check);
			xmlString.append("<command>Add</command>");
		if(check==true){			
			 xmlString.append("<flag>success</flag>");
		}
		else
			xmlString.append("<flag>failure</flag>");
			 xmlString.append("</response>");
			getResponse().setContentType("text/xml");
			System.out.println(xmlString.toString());
				out.println(xmlString.toString());
			
		}
		catch(Exception e){
			
		}
	}
	public void GetDetails(){
		StringBuffer xmlString = new StringBuffer();
		try {
			System.out.println("Hai");
			out=getResponse().getWriter();
		//	xmlString=null;
			
			emp_id=getobj.getEmpid();
			sls_year=getobj.getSlsyear();
			List<getdetails_dao> li=service_validation.getpaydetails(emp_id,sls_year);
			System.out.println(emp_id);
			xmlString.append("<response><command>pass</command>");
			for(getdetails_dao tmp:li)
			{
				 
				 xmlString.append("<sanctionid>"+tmp.getSlssanctionid()+ "</sanctionid>");
				 xmlString.append("<p_date>"+tmp.getSanc_date()+ "</p_date>");
				 xmlString.append("<p_no>"+tmp.getSanprocno()+ "</p_no>");
				 xmlString.append("<off_name>"+tmp.getOfficername()+ "</off_name>");
				 xmlString.append("<off_design>"+tmp.getOfficerdesig()+ "</off_design>");
				 xmlString.append("<app_date>"+tmp.getApp_ddate()+ "</app_date>");
				 xmlString.append("<no_days>"+tmp.getNoofdaysencashed()+ "</no_days>");
				 xmlString.append("<remark>"+tmp.getRemarks()+ "</remark>");
				 xmlString.append("<processflow>"+tmp.getProcessflowid()+ "</processflow>");
				
			}
//			int emp_id_new=payobj.getEmpid();
//			int sls_year_new=payobj.getSlsyear();
			
			
			//List<getdetails_dao> lis=service_validation.getemp_pay(emp_id,sls_year);
			List<Pay_El_Sur_pay_details_dao> lis=service_validation.getemp_pay(emp_id,sls_year);
			for(Pay_El_Sur_pay_details_dao tmp:lis)
			{
				 
				 xmlString.append("<grade_pay>"+tmp.getGradepaycode()+ "</grade_pay>");
				 xmlString.append("<pay_band>"+tmp.getPaybandid()+ "</pay_band>");
				 pay_val=tmp.getGradepaycode();
				 pay_band=tmp.getPaybandid();
	
			}
			System.out.println("pay_val : "+pay_val);
			System.out.println("pay_band : "+pay_band);
			int pay_grade_value=service_validation.getpayvalue(pay_val);
			System.out.println("pay_band_value : "+pay_grade_value);
			xmlString.append("<pay_grade_value>"+pay_grade_value+ "</pay_grade_value>");
			 
			String pay_band_value=service_validation.getbandvalue(pay_band);
			System.out.println("pay_band_value : "+pay_band_value);
			xmlString.append("<pay_band_value>"+pay_band_value+ "</pay_band_value>");
			
			
			List<Pay_El_Sur_San_trn_dao> lis1=service_validation.get_element_value(emp_id,sls_year);
			for(Pay_El_Sur_San_trn_dao tmp:lis1)
			{
				 
				 xmlString.append("<count><element_id>"+tmp.getPay_element_id()+ "</element_id>");
				 xmlString.append("<element_sls>"+tmp.getPay_element_sls()+ "</element_sls>");
				 xmlString.append("<element_value>"+tmp.getPay_value_month()+ "</element_value></count>");
				
			}
			xmlString.append("<flag>success</flag></response>");
			
			} catch (IOException e) {	
				xmlString.append("<flag>failure</flag></response>");
			e.printStackTrace();
			
		}
			 getResponse().setContentType("text/xml");
			 System.out.println(xmlString.toString());
			 out.println(xmlString.toString());
	}
}
