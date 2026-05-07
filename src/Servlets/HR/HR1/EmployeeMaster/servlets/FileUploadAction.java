package Servlets.HR.HR1.EmployeeMaster.servlets;


import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ResourceBundle;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;


import Servlets.HR.HR1.EmployeeMaster.Model.GPFModel;

import com.nic.common.baseaction.BaseAction;
import com.opensymphony.xwork2.ActionSupport;

public class FileUploadAction extends BaseAction implements ServletRequestAware {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4177085900745512589L;
	/**
	 * 
	 */


	private File fileSubscriber;
	private String fileSubscriberContentType;
	private String fileSubscriberFileName;
	
	public File getFileSubscriber() {
		return fileSubscriber;
	}

	public void setFileSubscriber(File fileSubscriber) {
		this.fileSubscriber = fileSubscriber;
	}

	public String getFileSubscriberContentType() {
		return fileSubscriberContentType;
	}

	public void setFileSubscriberContentType(String fileSubscriberContentType) {
		this.fileSubscriberContentType = fileSubscriberContentType;
	}

	public String getFileSubscriberFileName() {
		return fileSubscriberFileName;
	}

	public void setFileSubscriberFileName(String fileSubscriberFileName) {
		this.fileSubscriberFileName = fileSubscriberFileName;
	}
	private File fileWithDraw;
	private String fileWithDrawContentType;
	private String fileWithDrawFileName;
	
	public File getFileWithDraw() {
		return fileWithDraw;
	}

	public void setFileWithDraw(File fileWithDraw) {
		this.fileWithDraw = fileWithDraw;
	}

	public String getFileWithDrawContentType() {
		return fileWithDrawContentType;
	}

	public void setFileWithDrawContentType(String fileWithDrawContentType) {
		this.fileWithDrawContentType = fileWithDrawContentType;
	}

	public String getFileWithDrawFileName() {
		return fileWithDrawFileName;
	}

	public void setFileWithDrawFileName(String fileWithDrawFileName) {
		this.fileWithDrawFileName = fileWithDrawFileName;
	}

	private HttpServletRequest servletRequest;
	
	@SuppressWarnings("deprecation")
	public String execute()
	{
		try {
			boolean success=false;
			HttpServletRequest request=getRequest();
			ResourceBundle rs=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
			String path2 = ServletActionContext.getServletContext().getRealPath(rs.getString("Config.WITHDRAW_UPLOAD_PATH_VIEW"));
			String path1 = ServletActionContext.getServletContext().getRealPath(rs.getString("Config.SUBSCRIBE_UPLOAD_PATH_VIEW"));
			DataInputStream withBlob=null,subBlob=null;
			File dir1=new File(path1);
			if(!dir1.exists())
                success = (dir1).mkdir();
			
			File dir2=new File(path2);
			if(!dir2.exists())
                success = (dir2).mkdir();
			File fileToCreate1=null;
			int flag1=0;
			String sub=this.fileSubscriberFileName;
			if(sub==null || sub=="" || sub.equals(""))
			{
			}
			else
			{
				File fileToCreate = new File(path1, this.fileSubscriberFileName);
	      	 	FileUtils.copyFile(this.fileSubscriber, fileToCreate);
	      	 	flag1=1;
	      	 	FileInputStream fin = new FileInputStream(fileToCreate);
				subBlob = new DataInputStream(fin);
			}
			File with=this.fileWithDraw;
			if(with==null)
			{
				
			}
			else
			{
				fileToCreate1 = new File(path2, this.fileWithDrawFileName);
				FileUtils.copyFile(this.fileWithDraw, fileToCreate1);
				flag1=2;
				FileInputStream fin = new FileInputStream(fileToCreate1);
				withBlob = new DataInputStream(fin);
			}
			request=ServletActionContext.getRequest();
			HttpSession session =request.getSession(true);
			
			String update_user=(String)session.getAttribute("UserId");
			String userAgent1 = request.getHeader("User-Agent");
			
			String subsc="";
			if(flag1==1)
				subsc=this.fileSubscriberFileName;
			else
				subsc=this.fileWithDrawFileName;
			String acc_year=subsc.substring(6,8);
	        acc_year="20"+acc_year;
	  		String acc_month=subsc.substring(4,6);
	  		String officeId=request.getParameter("txtOffId");
	  		String acc_unit=request.getParameter("Acc_unit_code");
	  		String fina_yr=request.getParameter("fin_year");
	  		int flag=0;
	  	    GPFModel gpf=new GPFModel();
 		     flag=gpf.insertGPFRecords(officeId,fina_yr,acc_unit.trim(),acc_month,acc_year,update_user,userAgent1,this.fileWithDrawFileName,this.fileSubscriberFileName,withBlob,subBlob);
 		    System.out.println("After inserting the record");
 		    if(flag!=0)
 		    	return SUCCESS;
 		    else
 		        return INPUT;
		 } 
		catch (Exception e) {
			e.printStackTrace();
			addActionError(e.getMessage());
			return INPUT;
		}

		
	}

	

	@Override
	public void setServletRequest(HttpServletRequest servletRequest) {
		this.servletRequest = servletRequest;

	}

	
}

