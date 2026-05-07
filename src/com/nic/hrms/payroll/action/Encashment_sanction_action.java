package com.nic.hrms.payroll.action;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpSession;
import java.util.Iterator;

import com.nic.common.baseaction.BaseAction;
import com.nic.hrms.payroll.model.Encash_sanction_details_dao;
import com.nic.hrms.payroll.model.Encash_sanction_mst_dao;
import com.nic.hrms.payroll.model.Encash_sanction_trn_dao;
import com.nic.hrms.payroll.model.Pay_El_Sur_San_trn_dao;
import com.nic.hrms.payroll.model.Pay_Element_dao;
import com.nic.hrms.payroll.service.Encashment_sanction_service;
import com.nic.hrms.payroll.service.SurrenderDetailsService;

public class Encashment_sanction_action extends BaseAction {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8117619289748569914L;
	Encashment_sanction_service encashment_service;
	SurrenderDetailsService surrenderservice;
	
	Encash_sanction_details_dao detail;
	Encash_sanction_mst_dao		mst;
	Encash_sanction_trn_dao		trn;
    Pay_Element_dao            element_dao;
	
    private List<Encash_sanction_trn_dao> santrn;
	List<Object[]> objsearchlist;
	
	
	


	public Encashment_sanction_service getEncashment_service() {
		return encashment_service;
	}
	public void setEncashment_service(Encashment_sanction_service encashmentService) {
		encashment_service = encashmentService;
	}
	public SurrenderDetailsService getSurrenderservice() {
		return surrenderservice;
	}
	public void setSurrenderservice(SurrenderDetailsService surrenderservice) {
		this.surrenderservice = surrenderservice;
	}
	public Encash_sanction_details_dao getDetail() {
		return detail;
	}
	public void setDetail(Encash_sanction_details_dao detail) {
		this.detail = detail;
	}
	public Encash_sanction_mst_dao getMst() {
		return mst;
	}
	public void setMst(Encash_sanction_mst_dao mst) {
		this.mst = mst;
	}
	public Encash_sanction_trn_dao getTrn() {
		return trn;
	}
	public void setTrn(Encash_sanction_trn_dao trn) {
		this.trn = trn;
	}
	
	
	public Pay_Element_dao getElement_dao() {
		return element_dao;
	}
	public void setElement_dao(Pay_Element_dao elementDao) {
		element_dao = elementDao;
	}
	
	public String Add() throws IOException{
		System.out.println("WELCOME "  + mst.getApplieddate());
		 StringBuffer xmlString = new StringBuffer();
		 PrintWriter out=getResponse().getWriter();
		 xmlString.append("<response><command>Add</command>");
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
			
			String process=mst.getProcessflowid();
			System.out.println("process flow "+process);
			
			
			
			int monthbasic=element_dao.getMonthbasic();
			int monthda=element_dao.getMonthda();
			int monthhra=element_dao.getMonthhra();
			int monthcca=element_dao.getMonthcca();
			int encashbasic=element_dao.getHalfbasic();
			int encashda=element_dao.getHalfda();
			int encashhra=element_dao.getHalfhra();
			int encashcca=element_dao.getHalfcca();
			
			int uelbasic=element_dao.getUelbasic();
			int uelda=element_dao.getUelda();
			int uelhra=element_dao.getUelhra();
			int uelcca=element_dao.getUelcca();
			//mst.setProcessflowid("CR");
			mst.setUpdatedBy(updatedby);
			mst.setUpdatedDate(ts);
			mst.setLink_process_id("N");
			encashment_service.Save_encash_sanction_mst(mst);		
			
			
			
			
			int desigid=surrenderservice.getDesigId(detail.getEmpid());
			
			detail.setDesign_id(desigid);
			detail.setUpdatedBy(updatedby);
			detail.setUpdatedDate(ts);
			//detail.setProcessflowid("CR");
			
			encashment_service.Save_encash_sanction_details(detail);
			
			
			
			
			trn.setElement_id("E01");
			trn.setElement_value(monthbasic);
			trn.setElement_encash_value(encashbasic);
			trn.setUel_encash_value(uelbasic);
			trn.setUpdatedBy(updatedby);
			trn.setUpdatedDate(ts);
			//trn.setProcessflowid("CR");
			encashment_service.Save_encash_sanction_trn(trn);
			
			trn.setElement_id("E05");
			trn.setElement_value(monthda);
			trn.setElement_encash_value(encashda);
			trn.setUel_encash_value(uelda);
			trn.setUpdatedBy(updatedby);
			trn.setUpdatedDate(ts);
			//trn.setProcessflowid("CR");
			encashment_service.Save_encash_sanction_trn(trn);
			
			trn.setElement_id("E06");
			trn.setElement_value(monthhra);
			trn.setElement_encash_value(encashhra);
			trn.setUel_encash_value(uelhra);
			trn.setUpdatedBy(updatedby);
			trn.setUpdatedDate(ts);
			//trn.setProcessflowid("CR");
			encashment_service.Save_encash_sanction_trn(trn);
			
			
			trn.setElement_id("E07");
			trn.setElement_value(monthcca);
			trn.setElement_encash_value(encashcca);
			trn.setUel_encash_value(uelcca);
			trn.setUpdatedBy(updatedby);
			trn.setUpdatedDate(ts);
			//trn.setProcessflowid("CR");
			encashment_service.Save_encash_sanction_trn(trn);
			
			String process1=mst.getProcessflowid();
			System.out.println("process flow "+process1);
			
		   xmlString.append("<flag>success</flag>");
			
			
		}
		catch(Exception e)
		{
			xmlString.append("<flag>failure</flag>");
			e.printStackTrace();
		}
		 xmlString.append("</response>");
			getResponse().setContentType("text/xml");
			System.out.println(xmlString.toString());
				out.println(xmlString.toString());
		return null;
	
	}
	
	public String GetEncashment()
	{
		System.out.println("GetEncashment------");
		StringBuffer xmlString = new StringBuffer();
		 try {
			 
	
			 
			PrintWriter out=getResponse().getWriter();
			xmlString.append("<response><command>EncashmentDetails</command>");
			int empid=detail.getEmpid();
		
			String retiredate=encashment_service.getRetireDate(empid);
			int encashdays=mst.getNoofdaysanc();
			int uel_encashdays=mst.getDaysuelencash();
        
//            int year=Integer.parseInt(retiredate.substring(6, 10));
//            
//            int month=Integer.parseInt(retiredate.substring(3, 5));
            
            int year=surrenderservice.getLastPay_Year(empid);
            int month=surrenderservice.getLastPay_Month(empid);
            
            System.out.println("YEAR : "+year);
            System.out.println("MONTH : "+month);
            retiredate="01/"+month+"/"+year;
           	int basicpay=surrenderservice.getBasicdetails(empid, retiredate);
            int dearallow=surrenderservice.getdaamt(empid,retiredate);
			int hraamt=surrenderservice.gethraamt(empid, year, month,retiredate);
			int ccaamt=surrenderservice.getccaamt(empid, year, month,retiredate); 
			int total_days=30;
			int totalamount=basicpay+dearallow+hraamt+ccaamt;
			float perday=totalamount/total_days;
			System.out.println("Per day"+perday);
			//int encash_tot=(int) (perday * encashdays);
			//int uel_encash_tot=(int) (perday * uel_encashdays);
			
			
			float test=((float)basicpay/ (float)total_days)*(float)encashdays;
			System.out.println("the value "+test);
			int encashbasic=(int) Math.round(test);
			
			int encashda=(int) Math.round(((float)dearallow/ (float)total_days)*(float)encashdays);

			int encashhra=(int) Math.round(((float)hraamt/ (float)total_days)*(float)encashdays);
			
			int encashcca=(int) Math.round(((float)ccaamt/ (float)total_days)*(float)encashdays);
			
			int encash_tot=encashbasic+encashda+encashhra+encashcca;
			
			int uel_basic=(int) Math.round(((float)basicpay/ (float)total_days)*(float)uel_encashdays);
			
			int uel_da=(int) Math.round(((float)dearallow/ (float)total_days)*(float)uel_encashdays);
			
			int uel_hra=(int) Math.round(((float)hraamt/ (float)total_days)*(float)uel_encashdays);
			
			int uel_cca=(int) Math.round(((float)ccaamt/ (float)total_days)*(float)uel_encashdays);
			
			int uel_encash_tot=uel_basic+uel_da+uel_hra+uel_cca;
            int itvalue=(int) (uel_encash_tot * 0.20);
			int educessvalue=(int) Math.round((itvalue * 0.03));
			
			int uel_deduct=uel_encash_tot-(itvalue+educessvalue);
			
			objsearchlist=surrenderservice.getpayband(empid);
			
		    xmlString.append("<flag>success</flag>");
		  
	    	    
	    	     xmlString.append("<basic>" +basicpay+ "</basic>");
				 xmlString.append("<da>" +dearallow+ "</da>");
				 xmlString.append("<hra>" +hraamt+ "</hra>");
				 xmlString.append("<cca>" +ccaamt+ "</cca>");
				 xmlString.append("<totalamt>" +totalamount+ "</totalamt>");
				 xmlString.append("<perday>" +perday+ "</perday>");
				 xmlString.append("<encash_tot>" +encash_tot+ "</encash_tot>");	
				 xmlString.append("<uel_encash_tot>" +uel_encash_tot+ "</uel_encash_tot>");	
				 
				 
				 xmlString.append("<encashbasic>" +encashbasic+ "</encashbasic>");
				 xmlString.append("<encashda>" +encashda+ "</encashda>");
				 xmlString.append("<encashhra>" +encashhra+ "</encashhra>");
				 xmlString.append("<encashcca>" +encashcca+ "</encashcca>");
				
				 xmlString.append("<uelbasic>" +uel_basic+ "</uelbasic>");
				 xmlString.append("<uelda>" +uel_da+ "</uelda>");
				 xmlString.append("<uelhra>" +uel_hra+ "</uelhra>");
				 xmlString.append("<uelcca>" +uel_cca+ "</uelcca>");
				
				 xmlString.append("<itvalue>" +itvalue+ "</itvalue>");
				 xmlString.append("<cessvalue>" +educessvalue+ "</cessvalue>");
				 xmlString.append("<uel_deduct>" +uel_deduct+ "</uel_deduct>");
				 
				
				 xmlString.append("<total_days>" +total_days+ "</total_days>");
				 
				 xmlString.append("<count_days>" +encashdays+ "</count_days>");
				 
				 xmlString.append("<uel_encash_days>" +uel_encashdays+ "</uel_encash_days>");
				 

							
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
			
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

		
		
		return null;
	}
	public String GetDetails()
	{
		System.out.println("GetDetails------");
		try
		{
		String paybandid="",gradepaycode="";
		StringBuffer xmlString = new StringBuffer();
		PrintWriter out=getResponse().getWriter();
		xmlString.append("<response><command>Details</command>");
		boolean flag = false;
		int empid=detail.getEmpid();
		

		List<Encash_sanction_details_dao>li=encashment_service.getencashdetails(empid);
		for(Encash_sanction_details_dao tmp :li )
		{
			xmlString.append("<sanction_date>"+tmp.getEncash_san_date2()+"</sanction_date>");
			xmlString.append("<pay_band_id>"+tmp.getPay_band_id()+"</pay_band_id>");
			xmlString.append("<grade_pay_code>"+tmp.getGrade_pay_code()+"</grade_pay_code>");
			paybandid=tmp.getPay_band_id();
			gradepaycode=tmp.getGrade_pay_code();
			flag = true;
			
		}
		
		String pay_band=encashment_service.getPayBand(paybandid);
		String grade_pay=encashment_service.getGradePay(gradepaycode);
		
		xmlString.append("<payband>"+paybandid+"-"+pay_band+"</payband>");
		xmlString.append("<gradepay>"+grade_pay+"</gradepay>");
		
		
		List<Encash_sanction_mst_dao> sanmst=encashment_service.getencashmst(empid);
		
		for(Encash_sanction_mst_dao tmp :sanmst)
		{
			xmlString.append("<applied_date>"+tmp.getApplied_date1()+"</applied_date>");
			xmlString.append("<san_procno>"+tmp.getSanprocno()+"</san_procno>");
			xmlString.append("<san_proc_date>"+tmp.getSanprocdate1()+"</san_proc_date>");
			xmlString.append("<sanc_days>"+tmp.getNoofdaysanc()+"</sanc_days>");
			xmlString.append("<uel_sanc_days>"+tmp.getDaysuelencash()+"</uel_sanc_days>");
			
			xmlString.append("<el_sanc_amt>"+tmp.getElencashamount()+"</el_sanc_amt>");
			xmlString.append("<uel_sanc_amt>"+tmp.getUelencashamount()+"</uel_sanc_amt>");
			xmlString.append("<tot_sanc_amt>"+tmp.getTotalencashamt()+"</tot_sanc_amt>");
			
			xmlString.append("<tot_uel_deduct>"+tmp.getTotalueldeduct()+"</tot_uel_deduct>");
			xmlString.append("<it_dedcut>"+tmp.getItdeduct()+"</it_dedcut>");
			xmlString.append("<cess_deduct>"+tmp.getCessdeduct()+"</cess_deduct>");
			
			
			
			
			xmlString.append("<office_name>"+tmp.getOfficername()+"</office_name>");
			xmlString.append("<officer_desig>"+tmp.getOfficerdesig()+"</officer_desig>");
			xmlString.append("<officeid>"+tmp.getOfficeid()+"</officeid>");
			xmlString.append("<remarks>"+tmp.getRemarks()+"</remarks>");

		}
		
		
		
		
		List<Encash_sanction_trn_dao> santrn=encashment_service.getencashmenttrn(empid);
		 Iterator<Encash_sanction_trn_dao> iterator = santrn.iterator();
      	 while(iterator.hasNext())
		 {
			 Encash_sanction_trn_dao iter=iterator.next();
			 
			 xmlString.append("<record>");
			 xmlString.append("<payid>"+iter.getElement_id()+ "</payid>");
			 xmlString.append("<monthvalue>"+iter.getElement_value()+ "</monthvalue>");
			 xmlString.append("<encashvalue>"+iter.getElement_encash_value()+"</encashvalue>");
			 xmlString.append("<uelvalue>"+iter.getUel_encash_value()+"</uelvalue>");
			 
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
			e.printStackTrace();
		}
		
		
		
		
		
		return null;
	}
	
	
	public String Getvalidadd()
	{
		try
		{
		StringBuffer xmlString = new StringBuffer();
		PrintWriter out=getResponse().getWriter();
		xmlString.append("<response><command>Records</command>");
		boolean flag = false;
		int empid=detail.getEmpid();
		int count=encashment_service.getRecordChek(empid);
		xmlString.append("<recordlength>"+count+"</recordlength>");
		xmlString.append("<employee>"+empid+"</employee>");
		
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
	
	public String Getvalidupdate()
	{
		try
		{
		StringBuffer xmlString = new StringBuffer();
		PrintWriter out=getResponse().getWriter();
		xmlString.append("<response><command>RecordsValidate</command>");
		boolean flag = false;
		int empid=detail.getEmpid();
		int count=encashment_service.getRecordUpdate(empid);
		int addcount=encashment_service.getRecordChek(empid);
		xmlString.append("<recordlength>"+count+"</recordlength>");
		xmlString.append("<addcount>"+addcount+"</addcount>");
		
		xmlString.append("<employee>"+empid+"</employee>");
		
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
	
	
	
}
