package Servlets.HR.HR1.EmployeeMaster.Model;


import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;
import Servlets.Security.servlets.DBConnection;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;

import java.sql.*;
import java.util.*;
public class GPFModel {
	FileRead_Bean fileread=new FileRead_Bean();

/* 
 * Code to insert the Records 
 */
   public int insertGPFRecords(String officeId,String fina_yr, String acc_unit,String acc_month,String acc_year,String user, String userAgent1,String with,String sub,DataInputStream withBlob, DataInputStream subBlob) {
           
        Statement st=null;
        ArrayList<Object> sample=new ArrayList<Object>();
        ResultSet rs=null;
        int dot,sep,dot1,sep1,setflag=0,setwflag=0;
        //String withdrw="",subsc="",withDrawfile_new="",subscribe_file_new="";
     //   FileInputStream fs=null,fs1=null;          
        Connection con=null;
            int flag=0,upd=0;
            Integer off_id=Integer.parseInt(officeId);
            Integer ac_mon=Integer.parseInt(acc_month);
            Integer ac_yea=Integer.parseInt(acc_year);
          try {
//            LoadDriver ld;
//            ld = new LoadDriver();
//            con=ld.getConnection();
        	  con=DBConnection.getConnection();
            String sql=null;
              ResourceBundle rb=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
              String withd=rb.getString("Config.WITHDRAW_UPLOAD_PATH_VIEW");
              String subscribe=rb.getString("Config.SUBSCRIBE_UPLOAD_PATH_VIEW");
              PreparedStatement pst1=null;
              long l=System.currentTimeMillis();
              Timestamp ts=new Timestamp(l);
              System.out.println("The Timestamp date is^^^^^^^"+ts);
            st=con.createStatement();
           boolean res=checkUpload(acc_unit,acc_month,acc_year,"sub","Upload2");
           boolean res1=checkUpload(acc_unit,acc_month,acc_year,"with","Upload2");
           sql="select * from HRM_GPF_SUBSCRIPTIONNEW where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? ";
		    pst1=con.prepareStatement(sql);
		   pst1.setString(1,acc_unit);
		   pst1.setInt(2, ac_mon);
          pst1.setInt(3,ac_yea);
          rs=pst1.executeQuery();
          if(rs.next())
          {
       	   setflag=1;
          }
          sql="select * from HRM_GPF_withdrawalnew where ACC_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? ";
		    pst1=con.prepareStatement(sql);
		   pst1.setString(1,acc_unit);
		   pst1.setInt(2, ac_mon);
          pst1.setInt(3,ac_yea);
          rs=pst1.executeQuery();
          if(rs.next())
          {
       	   setwflag=1;
          }
        
           if(res==true && res1==true)
           {

    		   
        	 
        	   if(with==null || with=="" || with.equals(""))
        	   {
        		   if(setflag==0)
                   { 
        		   sql="update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,SUBSCRIBE_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?";
        		   if(subBlob!=null)
            	   {
            		   pst1=con.prepareStatement(sql);
                	   pst1.setString(6,acc_unit);
                	   pst1.setString(3,user);
                	   pst1.setTimestamp(4,ts);
                	   pst1.setString(5,fina_yr);
                       pst1.setString(2,sub);
                       pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
                       pst1.setInt(7, ac_mon);
                       pst1.setInt(8,ac_yea);
                       upd=pst1.executeUpdate();
                       pst1.close();
            		   sql="delete from HRM_GPF_SUBSCRIPTIONNEW_TEMP where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
            		   pst1=con.prepareStatement(sql);
            		   pst1.setString(1,acc_unit);
            		   pst1.setInt(2, ac_mon);
                       pst1.setInt(3,ac_yea);
                       pst1.setString(4,"D");
                       int upd1=pst1.executeUpdate();
                       if(upd1>0)
                    	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
                       pst1.close();
            	   }

        	   }
        	   }
        	   else if(sub==null || sub=="" || sub.equals(""))
        	   {
        		   if(setwflag==0)
        		   {
        		   sql="update HRM_GPF_FILE_UPLOAD set WITHDRAW_CONTENT=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?";
        		   if(withBlob!=null)
            	   {
            		   
            	  // PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set OFFICE_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=?,WITHDRAW_CONTENT=? where WITHDRAW_FILE=?");
            	   pst1=con.prepareStatement(sql);
            	   pst1.setString(6,acc_unit);
            	   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
                   pst1.setString(2,with);
                   pst1.setBinaryStream(1,withBlob, (int) withBlob.available());
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   pst1.close();
                   sql="delete from HRM_GPF_WITHDRAWALNEW_TEMP where ACC_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
                   pst1=con.prepareStatement(sql);
        		   pst1.setString(1,acc_unit);
        		   pst1.setInt(2, ac_mon);
                   pst1.setInt(3,ac_yea);
                   pst1.setString(4,"D");
                   int upd1=pst1.executeUpdate();
                   if(upd1>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
                   pst1.close();
                   
                   }
        	   }
        	   }
        	   else
        	   {

        	    pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,WITHDRAW_CONTENT=?,SUBSCRIBE_FILE=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
        	   pst1.setString(8,acc_unit);
        	   pst1.setString(5,user);
        	   pst1.setTimestamp(6,ts);
        	   pst1.setString(7,fina_yr);
        	 //  pst1.setBinaryStream(2,withBlob, (int) withBlob.available());
        	   pst1.setString(4,with);
               pst1.setString(3,sub);
             //  pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
               pst1.setInt(9,ac_mon);
               pst1.setInt(10,ac_yea);
               
               if(with==null || with=="" || with.equals(""))
            	   pst1.setObject(2, null);
               else
               pst1.setBinaryStream(2,withBlob, (int) withBlob.available());
               
               if(sub==null || sub=="" || sub.equals(""))
            	   pst1.setObject(1, null);
               else
               pst1.setBinaryStream(1,subBlob,(int)subBlob.available());
               
               upd=pst1.executeUpdate();
               pst1.close();
               int upd1=0;
               if(setflag==0)
               {
		               sql="delete from HRM_GPF_SUBSCRIPTIONNEW_TEMP where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
		    		   pst1=con.prepareStatement(sql);
		    		   pst1.setString(1,acc_unit);
		    		   pst1.setInt(2, ac_mon);
		               pst1.setInt(3,ac_yea);
		               pst1.setString(4,"D");
		               upd1=pst1.executeUpdate();
		               if(upd1>0)
		            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
		               pst1.close();
               }
               if(setwflag==0)
               {
		               sql="delete from HRM_GPF_WITHDRAWALNEW_TEMP where ACC_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
		               pst1=con.prepareStatement(sql);
		    		   pst1.setString(1,acc_unit);
		    		   pst1.setInt(2, ac_mon);
		               pst1.setInt(3,ac_yea);
		               pst1.setString(4,"D");
		               int upd2=pst1.executeUpdate();
		               if(upd2>0)
		            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
		               pst1.close();
               }
        	   }
        	  
           }
           if(res==false && res1==true)
           {
        	   
        	   if(withBlob!=null)
        	   {
        		   if(setwflag==0)
        		   {
        	   pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set WITHDRAW_CONTENT=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
        	   pst1.setString(6,acc_unit);
        	   pst1.setString(3,user);
        	   pst1.setTimestamp(4,ts);
        	   pst1.setString(5,fina_yr);
               pst1.setString(2,with);
               pst1.setBinaryStream(1,withBlob, (int) withBlob.available());
               pst1.setInt(7, ac_mon);
               pst1.setInt(8,ac_yea);
               upd=pst1.executeUpdate();
               pst1.close();
               sql="delete from HRM_GPF_WITHDRAWALNEW_TEMP where ACC_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
               pst1=con.prepareStatement(sql);
    		   pst1.setString(1,acc_unit);
    		   pst1.setInt(2, ac_mon);
               pst1.setInt(3,ac_yea);
               pst1.setString(4,"D");
               int upd1=pst1.executeUpdate();
               if(upd1>0)
            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
               pst1.close();
               }
        	   }
        	 /*  if(withBlob==null){
        		   PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set WITHDRAW_CONTENT=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
            	   pst1.setBinaryStream(1,withBlob, (int) withBlob.available());
                   pst1.setString(2,with);
                   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
            	   pst1.setString(6,acc_unit);
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   if(upd>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
                   pst1.close();
        	   }*/
        	   
        	   if(subBlob!=null){
        		   if(setflag==0)
            	   {
        		   pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,SUBSCRIBE_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
            	   pst1.setString(6,acc_unit);
            	   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
                   pst1.setString(2,sub);
                   pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   pst1.close();
                  sql="delete from HRM_GPF_SUBSCRIPTIONNEW_TEMP where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
        		   pst1=con.prepareStatement(sql);
        		   pst1.setString(1,acc_unit);
        		   pst1.setInt(2, ac_mon);
                   pst1.setInt(3,ac_yea);
                   pst1.setString(4,"D");
                   int upd1=pst1.executeUpdate();
                   if(upd1>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
                   pst1.close();
        	   }
        	   }
        	 /*  if(subBlob==null)
        	   {
        		   PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,SUBSCRIBE_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
            	   pst1.setString(6,acc_unit);
            	   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
                   pst1.setString(2,sub);
                   pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   if(upd>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
                   pst1.close();
        	   }*/
        	   
           }
           if(res==true && res1==false)
           {
        	   if(subBlob!=null)
        	   {
        		   if(setflag==0)
            	   {
        		   pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,SUBSCRIBE_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
            	   pst1.setString(6,acc_unit);
            	   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
                   pst1.setString(2,sub);
                   pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   pst1.close();
                   sql="delete from HRM_GPF_SUBSCRIPTIONNEW_TEMP where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
        		   pst1=con.prepareStatement(sql);
        		   pst1.setString(1,acc_unit);
        		   pst1.setInt(2, ac_mon);
                   pst1.setInt(3,ac_yea);
                   pst1.setString(4,"D");
                   int upd1=pst1.executeUpdate();
                   pst1.close();
                   if(upd1>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
            	   
               }
        	   }
        	/*   if(subBlob==null)
        	   {
        		   PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set SUBSCRIBE_CONTENT=?,SUBSCRIBE_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
            	   pst1.setString(6,acc_unit);
            	   pst1.setString(3,user);
            	   pst1.setTimestamp(4,ts);
            	   pst1.setString(5,fina_yr);
                   pst1.setString(2,sub);
                   pst1.setBinaryStream(1,subBlob, (int) subBlob.available());
                   pst1.setInt(7, ac_mon);
                   pst1.setInt(8,ac_yea);
                   upd=pst1.executeUpdate();
                   pst1.close();
                   if(upd>0)
                	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
        	   }*/
        	   if(withBlob!=null)
        	   {
        	   // PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set OFFICE_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=?,WITHDRAW_CONTENT=? where WITHDRAW_FILE=?");
        	   pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set WITHDRAW_CONTENT=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
        	   pst1.setString(6,acc_unit);
        	   pst1.setString(3,user);
        	   pst1.setTimestamp(4,ts);
        	   pst1.setString(5,fina_yr);
               pst1.setString(2,with);
               pst1.setBinaryStream(1,withBlob, (int) withBlob.available());
               pst1.setInt(7, ac_mon);
               pst1.setInt(8,ac_yea);
               upd=pst1.executeUpdate();
               pst1.close();
               sql="delete from HRM_GPF_WITHDRAWALNEW_TEMP where ACC_UNIT_ID=? and AC_MONTH=? and AC_YEAR=? and GPF_FILE_TYPE=?";
               pst1=con.prepareStatement(sql);
    		   pst1.setString(1,acc_unit);
    		   pst1.setInt(2, ac_mon);
               pst1.setInt(3,ac_yea);
               pst1.setString(4,"D");
               int upd1=pst1.executeUpdate();
               if(upd1>0)
            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
               pst1.close();
               }
        	/*   if(withBlob==null)
        	   {
        	   // PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set OFFICE_ID=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=?,WITHDRAW_CONTENT=? where WITHDRAW_FILE=?");
        	   PreparedStatement pst1=con.prepareStatement("update HRM_GPF_FILE_UPLOAD set WITHDRAW_CONTENT=?,WITHDRAW_FILE=?,UPDATED_BY_USER_ID=?,UPDATED_DATE=?,FINANCIAL_YEAR=? where ACCOUNTING_UNIT_ID=? and AC_MONTH=? and AC_YEAR=?");
        	   pst1.setString(6,acc_unit);
        	   pst1.setString(3,user);
        	   pst1.setTimestamp(4,ts);
        	   pst1.setString(5,fina_yr);
               pst1.setString(2,with);
               pst1.setBinaryStream(1,withBlob, (int) withBlob.available());
               pst1.setInt(7, ac_mon);
               pst1.setInt(8,ac_yea);
               upd=pst1.executeUpdate();
               pst1.close();
               if(upd>0)
            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
               pst1.close();
               }*/
           }
           
          if(res==false && res1==false)
           {
        	  
               PreparedStatement pst=con.prepareStatement("insert into HRM_GPF_FILE_UPLOAD values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
               pst.setInt(1,off_id);
               pst.setInt(2,ac_mon);
               pst.setInt(3,ac_yea);
               pst.setString(4,acc_unit);
               pst.setString(5,user);
               pst.setTimestamp(6,ts);
               pst.setString(7,with);
               pst.setString(8,sub);
               pst.setString(9,fina_yr);
               pst.setString(10,"N");
               pst.setString(11,"N");
               if(with==null || with=="" || with.equals(""))
            	   pst.setObject(12, null);
               else
               pst.setBinaryStream(12,withBlob, (int) withBlob.available());
               
               if(sub==null || sub=="" || sub.equals(""))
            	   pst.setObject(13, null);
               else
               pst.setBinaryStream(13,subBlob,(int)subBlob.available());
               upd=pst.executeUpdate();
               if(upd>0)
               {
            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"s","",user,ts,"Upload");
            	   sample=fileread.getRecords(off_id,Integer.parseInt(acc_unit),ac_yea,ac_mon,"w","",user,ts,"Upload");
               }
           }
             System.out.println("Updation Status:"+upd);
           
          }
          catch(Exception e) {
              System.out.println("The Error in GPFModel->UpdateGPFRecords():"+e);
              e.printStackTrace();
          }
          finally
          {
        	  try {
				con.close();
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
          }
          return upd;
        }
        
        /*
         * Code to View the Details
         */
         
         public ArrayList getGPFImpoundDetails() {
         ArrayList details=new ArrayList();
//    LoadDriver ld=new LoadDriver();
    Connection con=DBConnection.getConnection();
    Statement st=null;
    ResultSet rs=null;
             try {
                 st=con.createStatement();
                 rs=st.executeQuery("select * from HRM_GPF_FILE_UPLOAD");
                 while(rs.next()) {
                     details.add(rs.getString(1));//officeId
                     details.add(rs.getString(2)); //month
                     details.add(rs.getString(3));//year
                     details.add(rs.getString(4));//acc_unit
                    // details.add(rs.getString(5));
                 }
             }
             catch(Exception e) {
             System.out.println("The Error in GPFModel->getGPFImpoundDetails:"+e);
         }
         return details;
}
         
         public boolean checkUpload(String acc_unit,String acc_month,String acc_year,String filetype,String from)
         {
//        	 LoadDriver ld=new LoadDriver();
        	    Connection con=DBConnection.getConnection();
        	    Statement st=null;
        	    ResultSet rs=null;
        	    if(filetype==null)
        	    	filetype="";
        	    int ac_unit=Integer.parseInt(acc_unit);
        	    try
        	    {
        	    	 String sql="";
        	    	 st=con.createStatement();
        	    	 if(filetype.equals("sub"))
        	    	  sql="select * from HRM_GPF_FILE_UPLOAD where SUB_VALIDATED='N' and ACCOUNTING_UNIT_ID='"+ac_unit+"' and AC_MONTH='"+acc_month+"' and AC_YEAR='"+acc_year+"'";
        	    	 else
        	    	  sql="select * from HRM_GPF_FILE_UPLOAD where WITH_VALIDATED='N' and ACCOUNTING_UNIT_ID='"+ac_unit+"' and AC_MONTH='"+acc_month+"' and AC_YEAR='"+acc_year+"'";
                     rs=st.executeQuery(sql);
                     if(rs.next())
                     {
                    	 boolean res=false;
                    	 if(filetype.equals("sub"))
                    	 {
                   		 String ff=rs.getString("SUBSCRIBE_FILE");
                    		if(ff==null){ 
                    			
                    				
                    				res=true;
                    		}
                    		else{
                    			res= true;
                    		}
                    	 }
                    	 if(filetype.equals("with"))
                    	 {
                    		 String ff=rs.getString("WITHDRAW_FILE");
                    		if(ff==null) {
                    			
                    			
                    				res=true;
                    		}
                    		else{
                    			res= true;
                    		}
                    	 }
                    	 
                    	return res;
                     }
                     else
                    	 return false;
        	    }
        	    catch(Exception e)
        	    {
        	    	System.out.println("The Error while checking Uploaded:"+e);
        	    	return false;
        	    }
        	 
                 }

		public boolean checkUploadValidated(String acc_unit,String acc_month,String acc_year,String filetype) {
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
    	    if(filetype==null)
    	    	filetype="";
    	    int ac_unit=Integer.parseInt(acc_unit);
    	    try
    	    {
    	    	 st=con.createStatement();
    	    	 String sql="";
    	    	 if(filetype.equals("sub"))
       	    	  sql="select * from HRM_GPF_FILE_UPLOAD where SUBSCRIBE_FILE is NOT NULL and SUB_VALIDATED='Y' and ACCOUNTING_UNIT_ID='"+ac_unit+"' and AC_MONTH='"+acc_month+"' and AC_YEAR='"+acc_year+"'";
       	    	 else
       	    	  sql="select * from HRM_GPF_FILE_UPLOAD where WITHDRAW_FILE is NOT NULL and WITH_VALIDATED='Y' and ACCOUNTING_UNIT_ID='"+ac_unit+"' and AC_MONTH='"+acc_month+"' and AC_YEAR='"+acc_year+"'";
                 rs=st.executeQuery(sql);
                 if(rs.next())
                	 return true;
                 else
                	 return false;
    	    }
    	    catch(Exception e)
    	    {
    	    	System.out.println("The Error while checking Uploaded:"+e);
    	    	return false;
    	    }
		}
		
		
		public ArrayList getAccountHeadCodes(String accUnit, String acYear, String acMonth)
		{
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
    	    ArrayList arr=new ArrayList();
    	    try
    	    {
    	    	st=con.createStatement();
    	    	String sql="select distinct b.AC_HEAD_CODE, mst.ACCOUNT_HEAD_DESC from HRM_GPF_JRNL_ADJ_TRN b inner join "+  
    	    	"COM_MST_ACCOUNT_HEADS mst  on b.AC_HEAD_CODE=mst.ACCOUNT_HEAD_CODE " +
    	    	"where ACCOUNTING_UNIT_ID='"+Integer.parseInt(accUnit)+"' and AC_YEAR='"+Integer.parseInt(acYear)+"' and AC_MONTH='"+Integer.parseInt(acMonth)+"'"+
    	    	"order by b.AC_HEAD_CODE";
    	    	rs=st.executeQuery(sql);
    	    	
    	    	while(rs.next())
    	    	{
    	    		arr.add(rs.getInt(1));
    	    	}
    	    }
    	    catch(Exception e)
    	    {
    	    	System.out.println("The Error in getting Acc Head Codes:"+e);
    	    }
			return arr;
		}

	

		public int updateJournalAdjustment(String accUnit, String acYear,
				String acMonth, String acHeadCode, Integer tobeMonth,
				Integer tobeYear,
				String jRNLRefNo, String remarks,String user) throws SQLException {
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
    	    ArrayList arr=new ArrayList();
    	    int k=0;
			try
			{
				 long l=System.currentTimeMillis();
	              Timestamp ts=new Timestamp(l);
				st=con.createStatement();
				 PreparedStatement pst=con.prepareStatement("update HRM_GPF_JRNL_ADJ_TRN set JRNL_TOBE_MONTH=?,JRNL_TOBE_YEAR=?,JRNL_REF_NO=?,REMARKS=?,PROCESS_FLOW_ID=?,UPDATED_BY=?,UPDATED_DATE=? where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?");
	    	    pst.setInt(1,tobeMonth);
	    	 //   pst.setInt(2,actualMonth);
	    	   // pst.setInt(3,actualyear);
	    	    pst.setInt(2, tobeYear);
	    	    pst.setInt(3,Integer.parseInt(jRNLRefNo));
	    	    pst.setString(4, remarks);
	    	    pst.setString(5,"MD");
	    	    pst.setString(6,user);
	    	    pst.setTimestamp(7,ts);
	    	    pst.setString(8,accUnit);
	    	    pst.setInt(10,Integer.parseInt(acMonth));
	    	    pst.setInt(9,Integer.parseInt(acYear));
	    	    pst.setInt(11,Integer.parseInt(acHeadCode));
	    	     k=pst.executeUpdate();
	    	     pst.close();
	    	     return k;
			}
			catch(Exception e)
			{
				System.out.println("The Error is:"+e);
				return k;
			}
			finally
			{
				con.close();
			}
			
		}

		public ArrayList getTotalValues(String accHeadCode, String accUnit, String acYear,String acMonth) {
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
    	    ArrayList arr=new ArrayList();
    	  
    	    try
    	    {
    	    	st=con.createStatement();
    	    	String sql="select VALUE_AS_PER_DATA,VALUE_AS_PER_TB,DIFFERENCE_VALUE from HRM_GPF_JRNL_ADJ_TRN where ACCOUNTING_UNIT_ID='"+Integer.parseInt(accUnit)+"' and AC_YEAR='"+Integer.parseInt(acYear)+"' and AC_MONTH='"+Integer.parseInt(acMonth)+"' and AC_HEAD_CODE='"+Integer.parseInt(accHeadCode)+"'";
    	    	
    	    	rs=st.executeQuery(sql);
    	    	while(rs.next()){
    	    		arr.add(rs.getInt(1));
    	    		arr.add(rs.getInt(2));
    	    		arr.add(rs.getInt(3));
    	    	}
    	    }
    	    catch(Exception e)
    	    {
    	    	System.out.println("the error in loading total values:"+e);
    	    }
			return arr;
		}

		public String getHeadCodeDesc(String accHeadCode) {
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
    	    String headcodeDesc="";
    	    try
    	    {
    	    	st=con.createStatement();
    	    	rs=st.executeQuery("select ACCOUNT_HEAD_DESC from COM_MST_ACCOUNT_HEADS where ACCOUNT_HEAD_CODE='"+accHeadCode+"'");
    	    	while(rs.next())
    	    	{
    	    		headcodeDesc=rs.getString(1);
    	    	}   	    	
    	    }
    	    catch(Exception e)
    	    {
    	    	System.out.println("The Error is:"+e);
    	    }
			return headcodeDesc;
		}
		
		public ArrayList tobeMadeMonthYear(String accHeadCode, String accUnit, String acYear,String acMonth)
		{
			ArrayList arr=new ArrayList();
//			LoadDriver ld=new LoadDriver();
    	    Connection con=DBConnection.getConnection();
    	    Statement st=null;
    	    ResultSet rs=null;
			try
			{
			st=con.createStatement();
			String sql="select JRNL_TOBE_MONTH,JRNL_TOBE_YEAR from HRM_GPF_JRNL_ADJ_TRN where ACCOUNTING_UNIT_ID='"+Integer.parseInt(accUnit)+"' and AC_YEAR='"+Integer.parseInt(acYear)+"' and AC_MONTH='"+Integer.parseInt(acMonth)+"' and AC_HEAD_CODE='"+Integer.parseInt(accHeadCode)+"'";
			rs=st.executeQuery(sql);
			while(rs.next())
			{
				arr.add(rs.getInt(1));
				arr.add(rs.getInt(2));
			}
			}
			catch(Exception e)
			{
				System.out.println("The Error is :"+e);
			}
			return arr;
		}

		
}
