package Servlets.HR.HR1.EmployeeMaster.Model;

import Servlets.Security.servlets.DBConnection;

import com.linuxense.javadbf.DBFField;
import com.linuxense.javadbf.DBFReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;

import java.text.DateFormat;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.ResourceBundle;
import java.util.Set;

import javax.servlet.http.HttpSession;


//****This file mainly used for Subscription and Withdrawal Form****//

public class FileRead_Bean {

//    LoadDriver driver = new LoadDriver();
    Connection conn = null;
    PreparedStatement stmt=null,stmt1=null,stmt2=null,stmt3=null,ps=null,ps1=null,ps2=null;
    Statement st=null;
    ResultSet resultSet=null,rs=null,rs1=null,rs_records=null;
   // File subscribesavefile2=null;
    int empid;
    String name="";
    ResourceBundle rsBundle=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
    public int sub_code=0,ref_code=0,with_code=0;
    public String  gen_ledger="";
    
    public FileRead_Bean(){
    	//***Get the fixed value from properties file******/////
		gen_ledger=rsBundle.getString("Config.general_ledger");
		sub_code=Integer.parseInt(rsBundle.getString("Config.sub_head_code"));
		ref_code=Integer.parseInt(rsBundle.getString("Config.ref_head_code"));
		with_code=Integer.parseInt(rsBundle.getString("Config.with_head_code"));
    }
    
    //******************This method used to get the records from subscriptionnew_temp and withdrawalnew_temp and stored  these records to that corresponding table using some conditions***////
    public synchronized ArrayList<Object>  getRecords(int officeId,int accId,int ac_year,int ac_month,String filetype,String filename_path,String updatedBy,Timestamp ts,String From) {
        ArrayList<Object> records = new ArrayList<Object>();
        ArrayList<Object> records1 = new ArrayList<Object>();
//        conn = driver.getConnection();
        conn=DBConnection.getConnection();
        String sql="",insert_sql="",query1="",search_sql="";
        int emp_Id=0,flag=0;

        try{
        	if(filetype.equals("s")){
        		sql="select accounting_unit_id,ac_year,ac_month,GPF_FILE_TYPE,PROCESS_FLOW_ID from HRM_GPF_SUBSCRIPTIONNEW_temp where ac_month=? and ac_year=? and accounting_unit_id=? order by gpf_no";
        		search_sql="select count(*) as count_rec,a.gpf_file_type as gpfFileType from"+ 
        					" (select gpf_file_type from hrm_gpf_subscriptionnew_temp  where accounting_unit_id=? and ac_year=? and ac_month=? group by gpf_file_type)a group by a.gpf_file_type";
        	}
        	else{
        		sql="select acc_unit_id,ac_year,ac_month,GPF_FILE_TYPE,PROCESS_FLOW_ID,TYPE_TRANS from HRM_GPF_withdrawalnew_TEMP where ac_month=? and ac_year=? and acc_unit_id=? order by gpf_no";
        		search_sql="select count(*) as count_rec,a.gpf_file_type as gpfFileType from"+ 
							" (select gpf_file_type from HRM_GPF_withdrawalnew_TEMP  where acc_unit_id=? and ac_year=? and ac_month=?  group by gpf_file_type)a group by a.gpf_file_type";
        	}
        	stmt=conn.prepareStatement(sql);
        	stmt.setInt(1,ac_month);
        	stmt.setInt(2,ac_year);
        	stmt.setInt(3,accId);
        	rs=stmt.executeQuery();
        	if(rs.next()){
        		flag=1;
        		if(rs.getString("process_flow_id").equals("FR"))
        			flag=1;
        		else{
	        		stmt1=conn.prepareStatement(search_sql);
	            	stmt1.setInt(1,accId);
	            	stmt1.setInt(2,ac_year);
	            	stmt1.setInt(3,ac_month);
	            	rs1=stmt1.executeQuery();
	            	flag=0;
	             while(rs1.next())
	             {
	            	if(rs1.getString("gpfFileType").equals("D"))	            		
	            		flag=1;
	             }
	             }
            	
        	}
        	if(flag==0){
        		String  ac_year_mnth,acc_values[]=new String[2],rel_year_mnth,rel_values[];
                int acc_year,ac_mnth,rel_year,rel_mnth;
        		try {
                    if(filetype.equals("w")){
                    //    System.out.println("FileType*****w****");
                        sql = "SELECT WITHDRAW_CONTENT FROM hrm_gpf_file_upload where accounting_unit_id='"+accId+"' and ac_month='"+ac_month+"' and ac_year='"+ac_year+"'";
                        insert_sql="insert into HRM_GPF_WITHDRAWALNEW_TEMP(GPF_NO,AC_MONTH,AC_YEAR,EMPLOYEE_ID,OFFICE_ID,ACC_UNIT_ID,WITHDRAW_TYPE,WITHDRWAL_AMOUNT,REMARKS,UPDATED_DATE,UPDATED_BY,REL_MONTH,REL_YEAR,WITHD_TOT_INST,WITHD_INST_NO,GPF_FILE_TYPE,PROCESS_FLOW_ID,CON_AMOUNT,SL_NO,TYPE_TRANS) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'DB')";
                    }
                    else{
                   //     System.out.println("FileType*****s****");
                        sql = "SELECT SUBSCRIBE_CONTENT FROM hrm_gpf_file_upload where accounting_unit_id='"+accId+"' and ac_month='"+ac_month+"' and ac_year='"+ac_year+"'";
                        insert_sql="insert into HRM_GPF_SUBSCRIPTIONNEW_TEMP(GPF_NO,AC_MONTH,AC_YEAR,EMPLOYEE_ID,OFFICE_ID,ACCOUNTING_UNIT_ID,REL_MONTH,REL_YEAR,TYPE_TRANS,SUB_AMOUNT,REF_AMOUNT,REF_INST_NO,REF_TOT_INST,ARR_AMOUNT,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,GPF_FILE_TYPE,SERIAL_NO,REMARKS,PROCESS_FLOW_ID,DA_AMT)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                    }    
                   stmt = conn.prepareStatement(sql);
                   resultSet = stmt.executeQuery();
                   if (resultSet.next()) {
                      //  String filename = resultSet.getString(1);
                      //  filename_path=filename_path+filename;
                      //  InputStream is =new FileInputStream(filename_path);                	   
                	   Blob filename = resultSet.getBlob(1);
                     //  System.out.println("FileName = " + filename);
                       InputStream is = filename.getBinaryStream();
                        try {
                            DBFReader reader = new DBFReader(is);
                            int numberOfFields = reader.getFieldCount();
                            records.add(numberOfFields);
                            for (int i = 0; i < numberOfFields; i++) {
                                DBFField field = reader.getField(i);
                                records.add(field.getName());
                            }
                            Object[] rowObjects;
                            while ((rowObjects = reader.nextRecord()) != null) {
                                for (int i = 0; i < rowObjects.length; i++) {
                                	records.add(rowObjects[i]);
                                }
                            }
                            is.close();
                        } 
                        catch (Exception e) {
                            System.out.println("Exceptionin getRecords() in filereadBean"+e.getMessage());
                        }
                        finally{
                        	resultSet.close();
                        	stmt.close();
                        }
                  }
                   
                 //********After dbf file read,that corresponding value will store into arraylist with column name*******///
                   int rec_size=(Integer)records.get(0);
                   stmt1=conn.prepareStatement(insert_sql);
                   System.out.println("dbf file"+records);
                   int CON_AMT=0,SL_NO=0;
              for(int i=rec_size+1,j=1;i<records.size();i++){                     
                  try{
                  if(filetype.equals("s")){
                	  int DA_AMT=0;
                       if(records.get(j).equals("ACCT_MMYY")){
                         if(records.get(i)!=null & records.get(i)!=" " & ((String)records.get(i)).trim().length()!=0 ){
                                ac_year_mnth=(String)records.get(i);
                             acc_values=ac_year_mnth.split("/");
                             acc_year=Integer.parseInt(acc_values[1]);
                             ac_mnth=Integer.parseInt(acc_values[0]);
                             stmt1.setInt(2, ac_mnth);
                             stmt1.setInt(3, acc_year);
                         }
                           else
                           {
                               stmt1.setInt(2, 0);
                               stmt1.setInt(3, 0);
                           }
                       }
                       else if(records.get(j).equals("GPFNO")){
                    	   if(records.get(i)!=null & records.get(i)!=" " & ((String)records.get(i)).trim().length()!=0 ){
	                           //To select the employee id based on gpf number
	                              query1="select employee_id from HRM_MST_EMPLOYEES where gpf_no=?";
	                              stmt2=conn.prepareStatement(query1);
	                           String gpfno=(String)records.get(i);
	                           Integer gpfno1=Integer.parseInt(gpfno);
	                              stmt2.setInt(1, gpfno1);
	                              resultSet=stmt2.executeQuery();
	                              if(resultSet.next())
	                               emp_Id=resultSet.getInt(1);
	                           else
	                               emp_Id=0;
	                             
	                              stmt2.close();
	                              resultSet.close();
	                       stmt1.setInt(1, Integer.parseInt(records.get(i).toString()));
                    	   }
                    	   else
                    		   stmt1.setInt(1, 0);                    	   
                             
                    	   
                           stmt1.setInt(4,emp_Id);
                           stmt1.setInt(5,officeId);
                           stmt1.setInt(6,accId);
                           stmt1.setString(9,"CR");
                           stmt1.setString(17,updatedBy);
                           stmt1.setTimestamp(18,ts);
                           stmt1.setString(19,"D");
                           stmt1.setString(21, "noRemarks");
                           stmt1.setString(22, "CR");
                       }
                       else if(records.get(j).equals("SUB_AMT")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setFloat(10,((Double)records.get(i)).floatValue());
                           else
                               stmt1.setInt(10,0);
                       }
                       else if(records.get(j).equals("SUB_AR_AMT")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setFloat(14,((Double)records.get(i)).floatValue());
                           else
                               stmt1.setInt(14,0);
                       }
                       else if(records.get(j).equals("AR_INS_NO")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(15,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(15,0);
                       }
                       else if(records.get(j).equals("AR_INS_TOT")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(16,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(16,0);
                       }
                       else if(records.get(j).equals("REF_AMT")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(11,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(11,0);
                       }
                       else if(records.get(j).equals("REF_INS_NO")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(12,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(12,0);
                       }
                       else if(records.get(j).equals("REF_INS_TO")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(13,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(13,0);
                       }
                       else if(records.get(j).equals("REL_MMYY")){
                           if(records.get(i)!=null &  records.get(i)!=" " &  ((String)records.get(i)).trim().length()!=0 ){
                           rel_year_mnth=(String)records.get(i);
                           rel_values=rel_year_mnth.split("/");
                           rel_year=Integer.parseInt(rel_values[1]);
                           rel_mnth=Integer.parseInt(rel_values[0]);
                           stmt1.setInt(7,rel_mnth);
                           stmt1.setInt(8,rel_year);
                           }
                           else{
                               stmt1.setInt(7,0);
                               stmt1.setInt(8,0);
                           }
                       }
                       else if(records.get(j).equals("SL_NO")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                               stmt1.setInt(20,((Double)records.get(i)).intValue());
                           else
                               stmt1.setInt(20,0);
                       }
                       else if(records.get(j).equals("DA_AMT")){
                    	   String a=records.get(i)+"";
                    	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                    		   DA_AMT=((Double)records.get(i)).intValue();
                           else
                               DA_AMT=0;
                       }
                       
                     
                        if(j==(Integer)records.get(0)){
                         j=1;
                         stmt1.setInt(23, DA_AMT);
                         flag=stmt1.executeUpdate();
                         conn.commit();
                        }
                        else  
                         j++;
              }
              else{
            	
            	  if(records.get(j).equals("ACCT_MMYY")){
                      if(records.get(i)!=null &  records.get(i)!=" " &  ((String)records.get(i)).trim().length()!=0 ){
                          ac_year_mnth=(String)records.get(i);
                          acc_values=ac_year_mnth.split("/");
                          acc_year=Integer.parseInt(acc_values[1]);
                          ac_mnth=Integer.parseInt(acc_values[0]);
                          stmt1.setInt(2, ac_mnth);
                          stmt1.setInt(3, acc_year);
                      }
                      else{
                          stmt1.setInt(2, 0);
                          stmt1.setInt(3, 0);
                      }
                    }
                    else if(records.get(j).equals("GPFNO")){
                    	 if(records.get(i)!=null &  records.get(i)!=" " &  ((String)records.get(i)).trim().length()!=0 ){
                        //To select the employee id based on gpf number
                           query1="select employee_id from HRM_MST_EMPLOYEES where gpf_no=?";
                           stmt2=conn.prepareStatement(query1);
                        String gpfno=(String)records.get(i);
                        Integer gpfno1=Integer.parseInt(gpfno);
                           stmt2.setInt(1, gpfno1);
                           resultSet=stmt2.executeQuery();
                           if(resultSet.next())
                            emp_Id=resultSet.getInt(1);
                           else
                            emp_Id=0;
                           stmt2.close();
                           resultSet.close();
                         stmt1.setInt(1, Integer.parseInt(records.get(i).toString()));
                    	 }
                    	 else
                    		 stmt1.setInt(1, 0);
                       
                        stmt1.setInt(4,emp_Id);
                        stmt1.setInt(5,officeId);
                        stmt1.setInt(6,accId);
                        stmt1.setString(9, "noRemarks");
                        stmt1.setTimestamp(10,ts);
                        stmt1.setString(11,updatedBy);                        
                        stmt1.setString(16,"D");                       
                        stmt1.setString(17, "CR");
                    }
                    else if(records.get(j).equals("ADV_TYP")){
                         if(records.get(i)!=null &  records.get(i)!=" " &  ((String)records.get(i)).trim().length()!=0 )
                             stmt1.setString(7,records.get(i).toString());
                         else
                             stmt1.setString(7,"");
                    }
                    else if(records.get(j).equals("ADV_AMT")){
                    	 String a=records.get(i)+"";
                  	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                            stmt1.setFloat(8,((Double)records.get(i)).floatValue());
                        else
                            stmt1.setFloat(8,(float) 0.0);
                    }
                
                    else if(records.get(j).equals("INST_AMT")){
                    	 String a=records.get(i)+"";
                  	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                        stmt1.setInt(14,((Double)records.get(i)).intValue());
                        else
                             stmt1.setInt(14,0);
                    }
                    else if(records.get(j).equals("NO_INST")){
                    	 String a=records.get(i)+"";
                  	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                            stmt1.setInt(15,((Double)records.get(i)).intValue());
                        else
                            stmt1.setInt(15,0);
                    }
                    else if(records.get(j).equals("REL_MMYY")){
                        if(records.get(i)!=null &  records.get(i)!=" " &  ((String)records.get(i)).trim().length()!=0 ){
                        rel_year_mnth=(String)records.get(i);
                        rel_values=rel_year_mnth.split("/");
                        rel_year=Integer.parseInt(rel_values[1]);
                        rel_mnth=Integer.parseInt(rel_values[0]);
                        stmt1.setInt(12,rel_mnth);
                        stmt1.setInt(13,rel_year);
                        }
                        else
                        {
                            stmt1.setInt(12,0);
                            stmt1.setInt(13,0);
                        }
                    }
            	  
                    else if(records.get(j).equals("CON_AMT")){
                 	   String a=records.get(i)+"";
                 	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                           CON_AMT=((Double)records.get(i)).intValue();
                        else
                           CON_AMT=0;
                    }
                    else if(records.get(j).equals("SL_NO")){
                  	   String a=records.get(i)+"";
                  	   if(records.get(i)!=null &  records.get(i)!=" " &  a.trim().length()!=0 )
                  		 SL_NO=((Double)records.get(i)).intValue();
                         else
                        	 SL_NO=0;
                     }
                   
                     if(j==(Integer)records.get(0)){
                    	 j=1;
                    	 stmt1.setInt(18, CON_AMT);
                    	 stmt1.setInt(19, SL_NO);
                    	 flag=stmt1.executeUpdate();   
                    	  conn.commit();
                     }
                     else
                    	 j++;
              }
                  conn.commit();
              }
              catch (Exception e) {
                  System.out.println("********?????*****"+e.getMessage());
              }
              if(rec_size>0 & records.size()<=0)
            	  System.out.println("");
              
             }
                
        }//close the try
        catch(Exception e){ 
        	System.out.println(" Main try Exception"+e.getMessage());
        }
      finally{
        	stmt1.close();
        	stmt2.close();
       }
      }//close the else
        stmt.close();
        rs.close();
        if(From.equals("View")){
	        if(filetype.equals("s"))
	        	sql=  "select  decode(employee_id,null,0,employee_id) as emp_id,ac_month,\n" + 
       "                rel_month,\n" + 
       "                type_trans,\n" + 
       "                sub_amount,\n" + 
       "                ac_year,\n" + 
       "                rel_year,\n" + 
       "                remarks,\n" + 
       "                ref_amount,\n" + 
       "                ref_inst_no,\n" + 
       "                ref_tot_inst,\n" + 
       "                arr_amount,\n" + 
       "                arr_inst_no,\n" + 
       "                arr_tot_inst,\n" + 
       "                gpf_no,\n" + 
       "                serial_no,\n" + 
       "                process_flow_id,\n" + 
       "                decode(employee_name,null,'null',employee_name) as employee_name,SUBSCRIBE_SL_NO\n" + 
       "                 from\n" + 
       "                ((SELECT\n" + 
       "                  ac_month,\n" + 
       "                rel_month,\n" + 
       "                 type_trans,\n" + 
       "                  sub_amount,\n" + 
       "                ac_year,\n" + 
       "                 rel_year,\n" + 
       "                  remarks,\n" + 
       "                  ref_amount,\n" + 
       "                ref_inst_no,\n" + 
       "                 ref_tot_inst,\n" + 
       "                arr_amount,\n" + 
       "                decode(arr_inst_no,NULL,0,arr_inst_no)as arr_inst_no,\n" + 
       "                 decode(arr_tot_inst,NULL,0,arr_tot_inst) as arr_tot_inst,\n" + 
       "                gpf_no,\n" + 
       "                  serial_no,\n" + 
       "                process_flow_id,SUBSCRIBE_SL_NO\n" + 
       "                 FROM hrm_gpf_subscriptionnew_temp\n" + 
       "                 WHERE ac_month = ?\n" + 
       "                  AND ac_year = ?\n" + 
       "                  AND accounting_unit_id = ?\n" + 
       "                 AND gpf_file_type = 'D' and (sub_amount>0 or arr_amount>0 or ref_amount >0))\n" + 
       "               )a\n" + 
       "                 left outer join\n" + 
       "                 (select employee_id ,gpf_no as gpfno,(employee_name||' '||EMPLOYEE_INITIAL) as employee_name from hrm_mst_employees)b\n" + 
       "                 on a.gpf_no=b.gpfno\n" + 
       "                 ORDER BY gpf_no";
	        else
	        	//sql="select employee_id,ac_month,rel_month,withdrwal_amount,ac_year,rel_year,remarks,decode(withd_inst_no,null,0,withd_inst_no),decode(withd_tot_inst,null,0,withd_tot_inst),gpf_no,to_char(date_of_payment,'dd/mm/yyyy'),withdraw_type,PROCESS_FLOW_ID	from HRM_GPF_withdrawalnew_temp where ac_month=? and ac_year=? and acc_unit_id=? and gpf_file_type='D' order by gpf_no";
	        	sql="select decode(employee_id,null,0,employee_id) as emp_id,\n" + 
       "	        	ac_month,\n" + 
       "	        	rel_month,\n" + 
       "	        	withdrwal_amount,\n" + 
       "	        	ac_year,\n" + 
       "	        	rel_year,\n" + 
       "	        	remarks,\n" + 
       "	        	withd_inst_no,\n" + 
       "	        	withd_tot_inst,\n" + 
       "	        	gpf_no,\n" + 
       "	        	date_of_payment,\n" + 
       "	        	withdraw_type,\n" + 
       "	        	process_flow_id,\n" + 
       "	        	decode(employee_name,null,'null',employee_name) as employee_name,WITHDRAWAL_SL_NO,\n" +
       "	        	a.TYPE_TRANS as TYPE_TRANS\n" +
       "	        	 from((SELECT ac_month,\n" + 
       "			    rel_month,\n" + 
       "			    withdrwal_amount,\n" + 
       "			    ac_year,\n" + 
       "			    rel_year,\n" + 
       "			    remarks,\n" + 
       "			    DECODE(withd_inst_no,NULL,0,withd_inst_no)   AS withd_inst_no,\n" + 
       "			    DECODE(withd_tot_inst,NULL,0,withd_tot_inst) AS withd_tot_inst,\n" + 
       "			    gpf_no,\n" + 
       "			    TO_CHAR(date_of_payment,'dd/mm/yyyy') AS date_of_payment,\n" + 
       "			    withdraw_type,\n" + 
       "			    process_flow_id,WITHDRAWAL_SL_NO,TYPE_TRANS\n" + 
       "			  FROM hrm_gpf_withdrawalnew_temp \n" + 
       "			 	 WHERE ac_month =? AND ac_year = ?\n" + 
       "	        	    AND acc_unit_id = ? and (withdrwal_amount>0)\n" + 
       "			  AND gpf_file_type = 'D') \n" + 
       "			 )a\n" + 
       "	        	 left outer join\n" + 
       "	        	 (SELECT employee_id ,gpf_no AS gpfno,(employee_name||' '||employee_initial)as employee_name FROM hrm_mst_employees)b\n" + 
       "	        	 ON a.gpf_no = b.gpfno\n" + 
       "	        	 ORDER BY gpf_no";
	        try{
	             stmt=conn.prepareStatement(sql);
	             stmt.setInt(1,ac_month);
	             stmt.setInt(2,ac_year);
	             stmt.setInt(3,accId);
	             
	             rs_records=stmt.executeQuery();
	             ResultSetMetaData rsmd = rs_records.getMetaData();
	             int numberOfColumns = rsmd.getColumnCount();
	           
	            if(flag>0){
	                while(rs_records.next()){
	                	for(int i=1;i<=numberOfColumns;i++){
	                        records1.add(rs_records.getString(i));
	                    }
	                }
	            }
	        }
	        catch(Exception e){
	             System.out.println("select records from temp//////"+e.getMessage());
	        }
	        finally{
	                rs_records.close();
	                stmt.close();
	        }
	        }
       
        }//close the main try
        catch(Exception e){ 
        	System.out.println("???????????????????????????"+e.getMessage());
        }
    ArrayList<Object> result=new ArrayList<Object>();
     if(records1.size()==0 & records.size()!=0){
    	 result.add("Invalid");
    	 return result;
     }
     else
    	 return records1;	
    }//***Close the getRecords() Method*******//
    public ArrayList getFinished_finyear() {
        ArrayList finyear = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="";
        int acyear=0;
        int curr_year=0;
        int curr_mnth=0;
        Calendar now = Calendar.getInstance();
        try {
            curr_year=now.get(Calendar.YEAR);
            curr_mnth=now.get(Calendar.MONTH);
            curr_mnth=curr_mnth+1;
            sql="select max(substr(SLIP_ISSUED_FIN_YEAR,6)) from HRM_GPF_LAST_SLIP_ISSUED";
            stmt = conn.prepareStatement(sql);
            resultSet = stmt.executeQuery();
            if(resultSet.next()){
                acyear=resultSet.getInt(1);
            }
            if(curr_mnth<4)
                curr_year=curr_year-1;
                for(;acyear<curr_year;acyear++)
                {
                    String year=acyear+"-"+(acyear+1);
                    finyear.add(year);
                }
        }
        catch(Exception e){
            System.out.println("Exception in getFinanceDate"+e.getMessage());
        }
        return finyear;
    }

    
    //***This method is used to Validate the subscription and withdrawl file from temp to subscriptionnew and withdrawalnew table****// 
    public String setValidate1(int offId,int accId,int ac_year,int ac_month,String filetype, HttpSession session,int tot_sub,int tot_ref,int tot_TB_sub,int tot_TB_ref,int tot_excl_sub,int tot_excl_ref,int tot_incl_sub,int tot_incl_ref) {
       String result="";
       int i=0;
      String sql="",update_sql_temp="",file_update="",sql2="",duplicate_check_sql="",temp_updatedby_sql="";
      String verify_sql="",update_sql_new="",insert_credit_sql="",update_regular_all="";
      String headCode_sql="", jrnl_fr_sql;
      conn = DBConnection.getConnection();
      PreparedStatement pst=null;
      Statement st=null;
      ResultSet rs=null;
      String updatedby=(String)session.getAttribute("UserId");
      long l=System.currentTimeMillis();
      java.sql.Timestamp ts=new java.sql.Timestamp(l);
      int res[]=new int[100];
        	
        	if(filetype.equals("s")){
        		//****Check the records whether it is already available or not based that acc_unit_id and ac_month and ac_year*******//
        		sql2="select * from HRM_GPF_regular_all_credits where ac_month="+ac_month+" and ac_year="+ac_year+" and accounting_unit_id="+accId;
        		//**** Update the processflow_id to 'FR' in HRM_GPF_SUBSCRIPTIONNEW_temp table for Freeze that record ****//
        		update_sql_temp="update HRM_GPF_SUBSCRIPTIONNEW_temp set PROCESS_FLOW_ID='FR' where ac_month="+ac_month+" and ac_year="+ac_year+" and accounting_unit_id="+accId;
        		//****Update the SUB_VALIDATED field to 'Y' in HRM_GPF_FILE_UPLOAD table after validation*****//
        		file_update="update HRM_GPF_FILE_UPLOAD set SUB_VALIDATED='Y' where ac_month="+ac_month+" and ac_year="+ac_year+" and accounting_unit_id="+accId;
        		/****Find the duplicate records while click the Validate button***
        		duplicate_check_sql="select count(*) as count,gpf_no,ac_month,ac_year,REL_MONTH,REL_YEAR from HRM_GPF_SUBSCRIPTIONNEW_temp where  ac_month=? and ac_year=? group by gpf_no,ac_month,ac_year,REL_MONTH,REL_YEAR having count(*)>1";*/
        		
        		headCode_sql="select cr_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('SUB','REF') order by head_code";
				jrnl_fr_sql="update  HRM_GPF_JRNL_ADJ_TRN1 set validated='Y' where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
				verify_sql="insert into HRM_GPF_DATA_VERIFY_WITH_TB values(?,?,?,?,?,?,?,?,?,?,?,?)";
				insert_credit_sql="insert into HRM_GPF_REGULAR_ALL_CREDITS(gpf_no,ac_month,ac_year,rel_month,rel_year,ACCOUNTING_UNIT_ID,office_id,TOTAL_INSTALMENTS,INSTALMENT_NO,amount,credit_type_id,posted_from,RECORD_REF_NO,serial_no,employee_id,UPDATED_BY_USER_ID,UPDATED_DATE)"+
									" ("+
									" select GPF_NO,AC_MONTH,AC_year,rel_month,rel_year,accounting_unit_id,office_id,0 as TOTAL_INSTALMENTS,0 as INSTALMENT_NO,sub_amount as amount,'SUBSCR' as CREDIT_TYPE_ID,case when gpf_file_type='D' then 'Posted from UploadedData' when gpf_file_type='M' then 'Posted from Manual' else 'Others' end as POSTED_FROM,SUBSCRIBE_SL_NO,SERIAL_NO,employee_id,?,? from hrm_gpf_subscriptionnew_temp where accounting_unit_id="+accId+" and ac_month="+ac_month+" and ac_year="+ac_year+" and sub_amount>0"+
									" union"+
									" select GPF_NO,AC_MONTH,AC_year,rel_month,rel_year,accounting_unit_id,office_id, REF_TOT_INST as TOTAL_INSTALMENTS,REF_INST_NO as INSTALMENT_NO,ref_amount as amount,'REFUND' as CREDIT_TYPE_ID,case when gpf_file_type='D' then 'Posted from UploadedData' when gpf_file_type='M' then 'Posted from Manual' else 'Others' end as POSTED_FROM,SUBSCRIBE_SL_NO,SERIAL_NO,employee_id,?,? from hrm_gpf_subscriptionnew_temp where accounting_unit_id="+accId+" and ac_month="+ac_month+" and ac_year="+ac_year+" and ref_amount>0 and rel_month=ac_month and ac_year=rel_year"+
									" union"+
									" select GPF_NO,AC_MONTH,AC_year,rel_month,rel_year,accounting_unit_id,office_id,ARR_TOT_INST as TOTAL_INSTALMENTS,ARR_INST_NO  as INSTALMENT_NO,arr_amount as amount, 'SUBARR' as CREDIT_TYPE_ID,case when gpf_file_type='D' then 'Posted from UploadedData' when gpf_file_type='M' then 'Posted from Manual' else 'Others' end as POSTED_FROM,SUBSCRIBE_SL_NO,SERIAL_NO,employee_id,?,? FROM  hrm_gpf_subscriptionnew_temp where accounting_unit_id="+accId+" and ac_month="+ac_month+" and ac_year="+ac_year+" and arr_amount>0"+
									" union"+
									" select GPF_NO,AC_MONTH,AC_year,rel_month,rel_year,accounting_unit_id,office_id,REF_TOT_INST as TOTAL_INSTALMENTS,REF_INST_NO as INSTALMENT_NO ,ref_amount as amount,'REFARR' as CREDIT_TYPE_ID,case when gpf_file_type='D' then 'Posted from UploadedData' when gpf_file_type='M' then 'Posted from Manual' else 'Others' end as POSTED_FROM,SUBSCRIBE_SL_NO,SERIAL_NO,employee_id,?,? from hrm_gpf_subscriptionnew_temp where accounting_unit_id="+accId+" and ac_month="+ac_month+" and ac_year="+ac_year+" and ref_amount>0 and (rel_month<>ac_month or ac_year<>rel_year)"+
									")";			
        	}
        	else{
        		//****Check the records whether it is already available or not based that acc_unit_id and ac_month and ac_year*******//
        		sql2="select * from HRM_GPF_regular_all_debits where ac_month="+ac_month+" and ac_year="+ac_year+" and accounting_unit_id="+accId;
        		//**** Update the processflow_id to 'FR' in HRM_GPF_WITHDRAWALNEW_temp table for Freeze that record ****//
        		update_sql_temp="update HRM_GPF_WITHDRAWALNEW_temp set PROCESS_FLOW_ID='FR' where ac_month="+ac_month+" and ac_year="+ac_year+" and acc_unit_id="+accId;
        		//***Following query used to insert the record (which are having WITHDRWAL_AMOUNT>0) into HRM_GPF_WITHDRAWALNEW from HRM_GPF_WITHDRAWALNEW_temp****/////
        		sql="insert into HRM_GPF_WITHDRAWALNEW(select * from(select * from HRM_GPF_WITHDRAWALNEW_temp where ac_month="+ac_month+" and ac_year="+ac_year+" and acc_unit_id="+accId+")"+
        		" minus"+
        		" (select * from HRM_GPF_WITHDRAWALNEW_temp where ac_month="+ac_month+" and ac_year="+ac_year+" and acc_unit_id="+accId+" and WITHDRWAL_AMOUNT=0))";
        		update_sql_new="update HRM_GPF_WITHDRAWALNEW set PROCESS_FLOW_ID='FR' where ac_month="+ac_month+" and ac_year="+ac_year+" and acc_unit_id="+accId;
        		file_update="update HRM_GPF_FILE_UPLOAD set WITH_VALIDATED='Y' where ac_month='"+ac_month+"' and ac_year='"+ac_year+"' and accounting_unit_id='"+accId+"'";
        		//**** Update the updated_by,updated_date fields to the current user and current date in subscriptionNew table while click the validate button***//
        		temp_updatedby_sql="update HRM_GPF_WITHDRAWALNEW set updated_by=? , updated_date=? where ac_month="+ac_month+" and ac_year="+ac_year+" and acc_unit_id="+accId;
        		/****Find the duplicate records while click the Validate button***
        		duplicate_check_sql="select count(*) as count,WITHDRAW_TYPE,gpf_no,ac_month,ac_year,REL_MONTH,REL_YEAR  from HRM_GPF_WITHDRAWALNEW_TEMP where  ac_month=? and ac_year=? group by WITHDRAW_TYPE,gpf_no,ac_month,ac_year,REL_MONTH,REL_YEAR having count(*)>1";*/
        		headCode_sql="select db_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('WDR') order by head_code";
        		jrnl_fr_sql="update  HRM_GPF_JRNL_ADJ_TRN1 set validated='Y' where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
        		verify_sql="insert into HRM_GPF_DATA_VERIFY_WITH_TB values(?,?,?,?,?,?,?,?,?,?,?,?)";
        		insert_credit_sql="INSERT\n" +
        	       " INTO HRM_GPF_REGULAR_ALL_DEBITS\n" +
        	       "  (\n" +
        	       "    GPF_NO,\n" +
        	       "    AC_YEAR,\n" +
        	       "    AC_MONTH,\n" +
        	       "    DEBIT_TYPE_ID,\n" +
        	       "    EMPLOYEE_ID,\n" +
        	       "    OFFICE_ID,\n" +
        	       "    ACCOUNTING_UNIT_ID,\n" +
        	       "    AMOUNT,\n" +
        	       "    DATE_OF_PAYMENT,\n" +
        	       "    REL_YEAR,\n" +
        	       "    REL_MONTH,\n" +
        	       "    WITHD_TOT_INST,\n" +
        	       "    WITHD_INST_NO,\n" +
        	       "    RECORD_REF_NO,\n" +
        	       "    CON_AMOUNT,UPDATED_BY_USER_ID,UPDATED_DATE \n" +
        	       "  )\n" +
        	       "  (SELECT GPF_NO,\n" +
        	       "      AC_YEAR,\n" +
        	       "      AC_MONTH,\n" +
        	       "      (CASE WITHDRAW_TYPE\n" +
        	       "        WHEN 'L' then 'LICPREM'\n" +
        	       "        when 'T' then 'TEMPADV'\n" +
        	       "        when 'F' then 'FINALSET'\n" +
        	       "        when 'P' then 'PARTFINAL'\n" +
        	       "        when 'C'  then 'CONVERTPF'\n" +
        	       "        when 'D' then 'DA1PERC'\n" +
        	       "        else 'Others'\n" +
        	       "        end) as debit_type_id,\n" +
        	       "          EMPLOYEE_ID,\n" +
        	       "          OFFICE_ID,\n" +
        	       "          ACC_UNIT_ID,\n" +
        	       "          WITHDRWAL_AMOUNT,\n" +
        	       "          DATE_OF_PAYMENT,\n" +
        	       "          REL_YEAR,\n" +
        	       "          REL_MONTH,\n" +
        	       "          WITHD_TOT_INST,\n" +
        	       "          WITHD_INST_NO,\n" +
        	       "          WITHDRAWAL_SL_NO,\n" +
        	       "          con_amount,?,? \n" +
        	       "        FROM HRM_GPF_WITHDRAWALNEW\n" +
        	       "        WHERE process_flow_id='FR' and acc_unit_id="+accId+" and ac_month="+ac_month+" and ac_year="+ac_year+" \n" +        	      
        	       " )" ;
        	}
        	try{
        		st=conn.createStatement();
        		rs=st.executeQuery(sql2);
        		
        		int res1=0;
        		if(rs.next()){
        			result="Already";        		
        		}
        		else
        		{
	        		st.close();       			
	        		st=conn.createStatement();
	        		try{
	        		if(filetype.equals("w")){
	        			res1=st.executeUpdate(sql);
	        			conn.commit();
	        			st.addBatch(update_sql_temp);
	        			st.addBatch(update_sql_new);
		            	st.addBatch(file_update);
		            	//st.addBatch(temp_updatedby_sql);
		            	res=st.executeBatch();
		            	pst=conn.prepareStatement(temp_updatedby_sql);
		            	pst.setString(1, updatedby);
		            	pst.setTimestamp(2, ts);
		            	pst.executeQuery();
	        			if(res1>0){
		        			ps=conn.prepareStatement(insert_credit_sql);
		        			ps.setString(1, updatedby);
		        			ps.setTimestamp(2, ts);
		        			res1=0;
		        			res1=ps.executeUpdate();
		        			conn.commit();
		        			st.close();
		        			st=conn.createStatement();
		        	    	result="Success";
	        			}
	        		}
	        		if(filetype.equals("s")){
	        			ps=conn.prepareStatement(insert_credit_sql);
	        			ps.setString(1, updatedby);
	        			ps.setTimestamp(2, ts);
	        			ps.setString(3, updatedby);
	        			ps.setTimestamp(4, ts);
	        			ps.setString(5, updatedby);
	        			ps.setTimestamp(6, ts);
	        			ps.setString(7, updatedby);
	        			ps.setTimestamp(8, ts);
	        			res1=ps.executeUpdate();
	        			conn.commit();
		            	st.addBatch(update_sql_temp);
		               	st.addBatch(file_update);
		            	st.executeBatch();	
		            	conn.commit();
		            	result="Success";
		        	}
	        		}
	        		catch(Exception e){
	        			System.out.println("Exception undefined exception by withdrawal "+e);
	        			result="Wrong";	        			
	        		}
	        		
	        		//Update the trn1 table as (validated is 'Y')  
	        		try{
	        			if(result.equals("Success")){
			        		ps=conn.prepareStatement(headCode_sql);
							rs=ps.executeQuery();					
							ps1=conn.prepareStatement(jrnl_fr_sql);
							while(rs.next()){
								ps1.setInt(1, accId);
								ps1.setInt(2, ac_year);
								ps1.setInt(3, ac_month);
								ps1.setInt(4, rs.getInt("head_code"));
								ps1.executeUpdate();
								conn.commit();
			        		}
	        			}
	        		}
	        		catch(Exception e){}
	        		
	      //Insert into verify table 
	       	if(res1>0 && result.equals("Success")){
	        			try{
		        		rs.close();	        		
		        		ps=conn.prepareStatement(headCode_sql);
						rs=ps.executeQuery();
												
						ps2=conn.prepareStatement(verify_sql);
						ps2.setInt(1, accId);
						ps2.setInt(2, offId);
						ps2.setInt(3, ac_year);
						ps2.setInt(4, ac_month);
						ps2.setString(10, "NoRemarks");
						ps2.setString(11, updatedby);
						ps2.setTimestamp(12, ts);
						int count=0;
						while(rs.next()){
							//To insert into HRM_GPF_DATA_VERIFY_WITH_TB while clicking validate button
							if(count==0){
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_sub);
								ps2.setInt(7, tot_TB_sub);
								ps2.setInt(8, tot_excl_sub);
								ps2.setInt(9, tot_incl_sub);
							}
							else{
								ps2.setInt(5, rs.getInt("head_code"));
								ps2.setInt(6, tot_ref);
								ps2.setInt(7, tot_TB_ref);
								ps2.setInt(8, tot_excl_ref);
								ps2.setInt(9, tot_incl_ref);
							}
							count++;
							ps2.executeUpdate();
							conn.commit();
						}						
					}
	        		catch(Exception e){
	        			result="Wrong_Verify";
	        		}
        		}
        		}
        	}
        	catch(Exception e){ 
        		System.out.println("//////////////"+e.getMessage());
            }
        	 return result;
        }//***Close the setValidate1() Method*******//
    
    //****Get the Slip Year ***//
    @SuppressWarnings("unchecked")
	public ArrayList getSlipYear() {
        ArrayList dateLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="";
        int acyear=0;
        int curr_year=0;
        int curr_mnth=0;
        Calendar now = Calendar.getInstance();
        try {
            curr_year=now.get(Calendar.YEAR);
            curr_mnth=now.get(Calendar.MONTH);
            curr_mnth=curr_mnth+1;
            sql="select max(substr(SLIP_ISSUED_FIN_YEAR,6)) from HRM_GPF_LAST_SLIP_ISSUED";
            stmt = conn.prepareStatement(sql);
            resultSet = stmt.executeQuery();
            if(resultSet.next()){
                acyear=resultSet.getInt(1);
            }
           // acyear=2010;
            if(curr_mnth>=4)
            	curr_year=curr_year+1;
            	System.out.println("curr_year"+curr_year);
            for(;acyear<curr_year;acyear++){
            String year=acyear+"-"+(acyear+1);
                dateLst.add(year);
                
                System.out.println("year  in "+year);
            }          
        }
        catch(Exception e){
            System.out.println("Exception in getFinanceDate"+e.getMessage());
        }
        return dateLst;
    }//****Close of the getSlipYear() method****//
    @SuppressWarnings("unchecked")
  	public ArrayList getFinancialYear() {
          ArrayList dateLst = new ArrayList();
          conn = DBConnection.getConnection();
          String sql="";
          int acyear=0;
          int curr_year=0;
          int curr_mnth=0;
          Calendar now = Calendar.getInstance();
          try {
              curr_year=now.get(Calendar.YEAR);
              curr_mnth=now.get(Calendar.MONTH);
              curr_mnth=curr_mnth+1;
             
             
              if(curr_mnth>=4)
              	curr_year=curr_year+1;
              	System.out.println("curr_year"+curr_year);
              	int i=3;
             while(i>0)
             {
            	 dateLst.add((curr_year-1)+"-"+curr_year);
            	 curr_year=curr_year-1;
            	 i--;
             }
              	
          }
          catch(Exception e){
              System.out.println("Exception in getFinanceDate"+e.getMessage());
          }
          return dateLst;
      }//****Close of the getSlipYear() method****//
      
    
    @SuppressWarnings("unchecked")
	public ArrayList getSlipYear_temp() {
        ArrayList dateLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="";
        int acyear=0;
        int curr_year=0;
        int curr_mnth=0;
        Calendar now = Calendar.getInstance();
        try {
            curr_year=now.get(Calendar.YEAR);
            curr_mnth=now.get(Calendar.MONTH);
            curr_mnth=curr_mnth+1;
            sql="select max(substr(SLIP_ISSUED_FIN_YEAR,6)) from HRM_GPF_LAST_SLIP_ISSUED";
            stmt = conn.prepareStatement(sql);
            resultSet = stmt.executeQuery();
            if(resultSet.next()){
                acyear=resultSet.getInt(1);
            }
            //acyear=2010;
            if(curr_mnth>=4)
            	curr_year=curr_year+1;
            	System.out.println("curr_year"+curr_year);
            for(;acyear<curr_year;acyear++){
            String year=acyear+"-"+(acyear+1);
            
                dateLst.add(year);
                
            }          
        }
        catch(Exception e){
            System.out.println("Exception in getFinanceDate"+e.getMessage());
        }
        return dateLst;
    }//****Close of the getSlipYear() method****//
    
    
    @SuppressWarnings("unchecked")
	public ArrayList getSlipYear_basecuryear() {
        ArrayList dateLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="";
        int acyear=0;
        int curr_year=0;
        int curr_mnth=0;
        Calendar now = Calendar.getInstance();
        try {
            curr_year=now.get(Calendar.YEAR);
            curr_mnth=now.get(Calendar.MONTH);
            curr_mnth=curr_mnth+1;
            sql="select max(substr(SLIP_ISSUED_FIN_YEAR,6)) from HRM_GPF_LAST_SLIP_ISSUED";
            stmt = conn.prepareStatement(sql);
            resultSet = stmt.executeQuery();
            if(resultSet.next()){
                acyear=resultSet.getInt(1);
            }
            System.out.println("a/c year"+acyear +" current month"+curr_mnth);
            //acyear=2010;
            if(curr_mnth<4)
            	curr_year=curr_year-1;
           
            	System.out.println("curr_year"+curr_year);
            	
            	for(;acyear<curr_year;acyear++)
            	{
            		String year=acyear+"-"+(acyear+1);
            		dateLst.add(year);
            	}
           // for(;acyear<=curr_year;acyear++){
           // String year=acyear+"-"+(acyear+1);
            //    dateLst.add(year);
           // }          
        }
        catch(Exception e){
            System.out.println("Exception in getFinanceDate"+e.getMessage());
        }
        return dateLst;
    }
    
// new changes
    
    public ArrayList getSlipYear_new() {
        ArrayList dateLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="";
        int acyear=0;
        int curr_year=0;
        int curr_mnth=0;
        Calendar now = Calendar.getInstance();
        try {
            curr_year=now.get(Calendar.YEAR);
            curr_mnth=now.get(Calendar.MONTH);
            curr_mnth=curr_mnth+1;
            sql="select max(substr(SLIP_ISSUED_FIN_YEAR,6)) from HRM_GPF_LAST_SLIP_ISSUED";
            stmt = conn.prepareStatement(sql);
            resultSet = stmt.executeQuery();
            if(resultSet.next()){
                acyear=resultSet.getInt(1);
            }
           // acyear=2010;
            if(curr_mnth>=4)
            	curr_year=curr_year+1;
            acyear=acyear+1;
            	System.out.println("curr_year  before for loop"+curr_year);
            for(;acyear<curr_year;acyear++){
            String year=acyear+"-"+(acyear+1);
                dateLst.add(year);
                
                System.out.println("year  in "+year);
            }          
        }
        catch(Exception e){
            System.out.println("Exception in getFinanceDate"+e.getMessage());
        }
        return dateLst;
    }//**
    
    
    //****Start of the AccountUnit Load method****//
    @SuppressWarnings({ "unchecked"})
	public ArrayList getAccountUnits(String fin_year,int off_id,String off_lvl,String userId) {
        ArrayList accLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="",sql1="";
        String dates[]=fin_year.split("-");
        String start="01-apr-"+dates[0];
        String end="31-mar-"+dates[1];
        try
        {
        if(off_lvl.equals("H.O.") || off_lvl.equals("HO")){
        	
        	try{
                stmt=conn.prepareStatement("select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id not in('999','5','6')order by accounting_unit_name" );        
                resultSet=stmt.executeQuery();
                                 while(resultSet.next()) 
                                 {
                                    accLst.add(resultSet.getString(1));
                                    accLst.add(resultSet.getString(2));
                                 } 
                }
                catch(Exception e){
                    System.out.println("Exception ****"+e.getMessage());
                }
                finally{
                    try{
                        resultSet.close();
                        stmt.close();
                    }
                    catch(Exception e){
                        System.out.println("Exception in Finally"+e.getMessage());
                    }
                }
        }                
        else{
        	sql="select accounting_unit_id, accounting_unit_name from "+
        	"(select accounting_unit_id from fas_mst_acct_units "+
        	"where accounting_unit_office_id=? "+
        	"union "+
        	"select accounting_unit_id from HRM_MST_GRANT_CLOSED_OFFICE "+
        	"where user_id=? and enabled='y' and "+
        	"accounting_unit_id not in('999','5','6') "+
        	") aa "+
        	"left outer join "+
        	"( "+
        	"select accounting_unit_id as acct_uid, accounting_unit_name from fas_mst_acct_units "+
        	") bb "+
        	"on aa.accounting_unit_id = bb.acct_uid order by accounting_unit_name";
            stmt=conn.prepareStatement(sql);
            stmt.setInt(1,off_id);
            stmt.setString(2,userId);
            resultSet=stmt.executeQuery();
            while(resultSet.next()){
               	accLst.add(resultSet.getString("accounting_unit_id"));
                accLst.add(resultSet.getString("accounting_unit_name"));
            }
           // Collections.sort(accLst);
        }
        }
        catch(Exception e){
            System.out.println("Exception in getAccountUnits "+e.getMessage());
        }
       return accLst;
    }//****Close of the getAccountUnits() method****//

    
    public ArrayList getAccountUnits_rep(String fin_year,int off_id,String off_lvl,String userId) {
        ArrayList accLst = new ArrayList();
        conn = DBConnection.getConnection();
        String sql="",sql1="";
        String dates[]=fin_year.split("-");
        String start="01-apr-"+dates[0];
        String end="31-mar-"+dates[1];
        String level=null,var=null;
        int office_id=0;
        System.out.println("empid------------"+empid);
        
        try
        {
        	
        	
    		
           
           ps=conn.prepareStatement("select OFFICE_LEVEL_ID from com_mst_offices where OFFICE_ID=?" );
    	    ps.setInt(1,off_id);
           rs=ps.executeQuery();
                if(rs.next()) 
                {
                  level=rs.getString(1);
                
                }
           rs.close();
           ps.close();
           System.out.println("level------------"+level);
           
           
           if(level.equals("RN"))
           {
           	var="REGION_OFFICE_ID="+off_id;
           }
           else if(level.equals("CL"))
           {
           	var="CIRCLE_OFFICE_ID="+off_id;
           }
           else if(level.equals("DN"))
           {
           	var="DIVISION_OFFICE_ID="+off_id;
           }
           else if(level.equals("SD"))
           {
           	var="SUBDIVISION_OFFICE_ID="+off_id;
           }
           else if(level.equals("AW"))
           {
           	var="AUDITWING_OFFICE_ID="+off_id;
           }
           else if(level.equals("LB"))
           {
           	var="LAB_OFFICE_ID="+off_id;
           }
            System.out.println("emp_name------------"+var);
        	
        if(off_lvl.equals("H.O.") || off_lvl.equals("HO")){
        	
        	try{
                stmt=conn.prepareStatement("select accounting_unit_id,accounting_unit_name from fas_mst_acct_units where accounting_unit_id not in('999','5','6')order by accounting_unit_name" );        
                resultSet=stmt.executeQuery();
                                 while(resultSet.next()) 
                                 {
                                    accLst.add(resultSet.getString(1));
                                    accLst.add(resultSet.getString(2));
                                 } 
                }
                catch(Exception e){
                    System.out.println("Exception ****"+e.getMessage());
                }
                finally{
                    try{
                        resultSet.close();
                        stmt.close();
                    }
                    catch(Exception e){
                        System.out.println("Exception in Finally"+e.getMessage());
                    }
                }
        }                
        else{
        	sql="SELECT accounting_unit_id, " +
"  accounting_unit_name " +
"FROM " +
"  (SELECT Accounting_Unit_Id " +
"  FROM Fas_Mst_Acct_Units " +
"  WHERE Accounting_Unit_Office_Id IN("+off_id+") " +
"  UNION " +
"  SELECT Accounting_Unit_Id " +
"  FROM Fas_Mst_Acct_Units " +
"  WHERE accounting_unit_office_id IN " +
"    (SELECT office_id FROM COM_MST_ALL_OFFICES_VIEW WHERE "+var+" )" +

"  UNION " +
"  SELECT Accounting_Unit_Id " +
"  FROM Hrm_Mst_Grant_Closed_Office " +
"  WHERE user_id               ='"+userId+"' " +
"  AND enabled                 ='y' " +
"  AND Accounting_Unit_Id NOT IN('999','5','6') " +
"  ) aa " +
"LEFT OUTER JOIN " +
"  (SELECT accounting_unit_id AS acct_uid, " +
"    accounting_unit_name " +
"  FROM fas_mst_acct_units " +
"  ) bb " +
"ON aa.accounting_unit_id = bb.acct_uid " +
"ORDER BY accounting_unit_name";
        	System.out.println("Query "+sql);
            stmt=conn.prepareStatement(sql);
           
            resultSet=stmt.executeQuery();
            while(resultSet.next()){
               	accLst.add(resultSet.getString("accounting_unit_id"));
                accLst.add(resultSet.getString("accounting_unit_name"));
            }
           // Collections.sort(accLst);
        }
        }
        catch(Exception e){
            System.out.println("Exception in getAccountUnits "+e.getMessage());
        }
       return accLst;
    }//****Close of the getAccountUnits() method****//
    //****To Find the Duplicate Entries and No Master Entries****//
	public ArrayList<Object> checkForErrorList(String fileType,int accId,int Ac_year,int Ac_mnth,int error) {
		ArrayList<Object> err=new ArrayList<Object>();
		//Set err=new LinkedHashSet();
		String sql="",sub_sql="",ref_sql="",arr_sql="",query="",with_sql="";
	 	conn = DBConnection.getConnection();
		Integer gpf_no=0;
		try{
			if(fileType.equals("s"))
				sql="select gpf_no from HRM_GPF_subscriptionNEW_TEMP where accounting_unit_id=? and ac_month=? and ac_year=? and employee_id=0"+
					" minus"+
					" select gpf_no from HRM_GPF_subscriptionNEW_TEMP where accounting_unit_id=? and ac_month=? and ac_year=? and sub_amount=0 and ref_amount=0 and arr_amount=0";
			else
				sql="select gpf_no from HRM_GPF_WITHDRAWALNEW_TEMP where acc_unit_id=? and ac_month=? and ac_year=? and employee_id=0"+
					" minus"+
					" select gpf_no from HRM_GPF_WITHDRAWALNEW_TEMP where acc_unit_id=? and ac_month=? and ac_year=? and WITHDRWAL_AMOUNT=0";
			stmt=conn.prepareStatement(sql);
			stmt.setInt(1,accId);
			stmt.setInt(2,Ac_mnth);
			stmt.setInt(3,Ac_year);
			stmt.setInt(4,accId);
			stmt.setInt(5,Ac_mnth);
			stmt.setInt(6,Ac_year);
			resultSet=stmt.executeQuery();
		
			while(resultSet.next()){
				gpf_no=resultSet.getInt("gpf_no");
				if(error==1){
					sql="select * from HRM_MST_EMPLOYEES where GPF_NO=?";
					stmt1=conn.prepareStatement(sql);
					stmt1.setInt(1, gpf_no);
					rs=stmt1.executeQuery();
					if(!rs.next())
						err.add(gpf_no);
					rs.close();
					stmt1.close();
				}
				else if(error==2){
					if(gpf_no>12646)
						err.add(gpf_no);
				}
			}
			stmt.close();
			if(error==3){
				if(fileType.equals("s")){
								sub_sql="SELECT row_id, " +
								"  GPF_NO AS gpfno, " +
								"  (REL_MONTH " +
								"  ||'-' " +
								"  || REL_YEAR) AS rel_year_month, " +
								"  (AC_MONTH " +
								"  ||'-' " +
								"  || AC_YEAR) AS ac_year_month, " +
								"  ACCOUNTING_UNIT_ID, " +
								"  UPDATED_BY, " +
								"  SUBSCRIBE_SL_NO, " +
								"  SUB_AMOUNT, " +
								"  ARR_AMOUNT, " +
								"  REF_AMOUNT, " +
								"  accounting_unit_name " +
								"FROM " +
								"  (SELECT subscribe_sl_no AS row_id, " +
								"    GPF_NO                AS gpf_no1, " +
								"    REL_MONTH             AS rel_month1, " +
								"    REL_YEAR              AS rel_year1, " +
								"    AC_MONTH, " +
								"    AC_YEAR, " +
								"    ACCOUNTING_UNIT_ID, " +
								"    EMPLOYEE_ID, " +
								"    OFFICE_ID, " +
								"    TYPE_TRANS, " +
								"    REF_INST_NO, " +
								"    REF_TOT_INST, " +
								"    ARR_INST_NO, " +
								"    ARR_TOT_INST, " +
								"    UPDATED_BY, " +
								"    UPDATED_DATE, " +
								"    SUBSCRIBE_SL_NO, " +
								"    GPF_FILE_TYPE, " +
								"    SERIAL_NO, " +
								"    REMARKS, " +
								"    SUB_AMOUNT, " +
								"    ARR_AMOUNT, " +
								"    REF_AMOUNT, " +
								"    PROCESS_FLOW_ID " +
								"  FROM hrm_gpf_subscriptionnew_temp aa " +
								"  ) a " +
								"RIGHT OUTER JOIN " +
								"  (SELECT GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH, " +
								"    COUNT(*) AS no_of_duplicates " +
								"  FROM hrm_gpf_subscriptionnew_temp bb " +
								"  WHERE gpf_no   > 0 " +
								"  AND sub_amount > 0 " +
								"  GROUP BY GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH " +
								"  HAVING COUNT(*) > 1 " +
								"  ) b " +
								"ON a.gpf_no1     = b.gpf_no " +
								"AND a.rel_year1  = b.rel_year " +
								"AND a.rel_month1 = b.rel_month " +
								"LEFT OUTER JOIN " +
								"  (SELECT accounting_unit_id AS acc_id, " +
								"    accounting_unit_name " +
								"  FROM fas_mst_acct_units " +
								"  )a " +
								"ON accounting_unit_id=a.acc_id " +
								"WHERE gpf_no        IN " +
								"  (SELECT gpf_no " +
								"  FROM hrm_gpf_subscriptionnew_temp cc " +
								"  WHERE ac_month         = ? " +
								"  AND ac_year            = ? " +
								"  AND accounting_unit_id = ? " +
								"  AND sub_amount         >0 " +
								"  AND rel_month          =b.rel_month " +
								"  AND rel_year           =b.rel_year " +
								"  ) " +
								"UNION " +
								"SELECT row_id, " +
								"  GPF_NO AS gpfno, " +
								"  (REL_MONTH " +
								"  ||'-' " +
								"  || REL_YEAR) AS rel_year_month, " +
								"  (AC_MONTH " +
								"  ||'-' " +
								"  || AC_YEAR) AS ac_year_month, " +
								"  ACCOUNTING_UNIT_ID, " +
								"  UPDATED_BY, " +
								"  SUBSCRIBE_SL_NO, " +
								"  SUB_AMOUNT, " +
								"  ARR_AMOUNT, " +
								"  REF_AMOUNT, " +
								"  accounting_unit_name " +
								"FROM " +
								"  (SELECT subscribe_sl_no AS row_id, " +
								"    GPF_NO                AS gpf_no1, " +
								"    REL_MONTH             AS rel_month1, " +
								"    REL_YEAR              AS rel_year1, " +
								"    AC_MONTH, " +
								"    AC_YEAR, " +
								"    ACCOUNTING_UNIT_ID, " +
								"    EMPLOYEE_ID, " +
								"    OFFICE_ID, " +
								"    TYPE_TRANS, " +
								"    REF_INST_NO, " +
								"    REF_TOT_INST, " +
								"    ARR_INST_NO, " +
								"    ARR_TOT_INST, " +
								"    UPDATED_BY, " +
								"    UPDATED_DATE, " +
								"    SUBSCRIBE_SL_NO, " +
								"    GPF_FILE_TYPE, " +
								"    SERIAL_NO, " +
								"    REMARKS, " +
								"    SUB_AMOUNT, " +
								"    ARR_AMOUNT, " +
								"    REF_AMOUNT, " +
								"    PROCESS_FLOW_ID " +
								"  FROM hrm_gpf_subscriptionnew_temp aa " +
								"  ) a " +
								"RIGHT OUTER JOIN " +
								"  (SELECT GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH, " +
								"    COUNT(*) AS no_of_duplicates " +
								"  FROM hrm_gpf_subscriptionnew_temp bb " +
								"  WHERE gpf_no   > 0 " +
								"  AND ref_amount > 0 " +
								"  GROUP BY GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH " +
								"  HAVING COUNT(*) > 1 " +
								"  ) b " +
								"ON a.gpf_no1     = b.gpf_no " +
								"AND a.rel_year1  = b.rel_year " +
								"AND a.rel_month1 = b.rel_month " +
								"LEFT OUTER JOIN " +
								"  (SELECT accounting_unit_id AS acc_id, " +
								"    accounting_unit_name " +
								"  FROM fas_mst_acct_units " +
								"  )a " +
								"ON accounting_unit_id=a.acc_id " +
								"WHERE gpf_no        IN " +
								"  (SELECT gpf_no " +
								"  FROM hrm_gpf_subscriptionnew_temp cc " +
								"  WHERE ac_month         = ? " +
								"  AND ac_year            = ? " +
								"  AND accounting_unit_id = ? " +
								"  AND ref_amount         >0 " +
								"  AND rel_month          =b.rel_month " +
								"  AND rel_year           =b.rel_year " +
								"  ) " +
								"UNION " +
								"SELECT row_id, " +
								"  GPF_NO AS gpfno, " +
								"  (REL_MONTH " +
								"  ||'-' " +
								"  || REL_YEAR) AS rel_year_month, " +
								"  (AC_MONTH " +
								"  ||'-' " +
								"  || AC_YEAR) AS ac_year_month, " +
								"  ACCOUNTING_UNIT_ID, " +
								"  UPDATED_BY, " +
								"  SUBSCRIBE_SL_NO, " +
								"  SUB_AMOUNT, " +
								"  ARR_AMOUNT, " +
								"  REF_AMOUNT, " +
								"  accounting_unit_name " +
								"FROM " +
								"  (SELECT subscribe_sl_no AS row_id, " +
								"    GPF_NO                AS gpf_no1, " +
								"    REL_MONTH             AS rel_month1, " +
								"    REL_YEAR              AS rel_year1, " +
								"    AC_MONTH, " +
								"    AC_YEAR, " +
								"    ACCOUNTING_UNIT_ID, " +
								"    EMPLOYEE_ID, " +
								"    OFFICE_ID, " +
								"    TYPE_TRANS, " +
								"    REF_INST_NO, " +
								"    REF_TOT_INST, " +
								"    ARR_INST_NO, " +
								"    ARR_TOT_INST, " +
								"    UPDATED_BY, " +
								"    UPDATED_DATE, " +
								"    SUBSCRIBE_SL_NO, " +
								"    GPF_FILE_TYPE, " +
								"    SERIAL_NO, " +
								"    REMARKS, " +
								"    SUB_AMOUNT, " +
								"    ARR_AMOUNT, " +
								"    REF_AMOUNT, " +
								"    PROCESS_FLOW_ID " +
								"  FROM hrm_gpf_subscriptionnew_temp aa " +
								"  ) a " +
								"RIGHT OUTER JOIN " +
								"  (SELECT GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH, " +
								"    COUNT(*) AS no_of_duplicates " +
								"  FROM hrm_gpf_subscriptionnew_temp bb " +
								"  WHERE gpf_no   > 0 " +
								"  AND arr_amount > 0 " +
								"  GROUP BY GPF_NO, " +
								"    REL_YEAR, " +
								"    REL_MONTH " +
								"  HAVING COUNT(*) > 1 " +
								"  ) b " +
								"ON a.gpf_no1     = b.gpf_no " +
								"AND a.rel_year1  = b.rel_year " +
								"AND a.rel_month1 = b.rel_month " +
								"LEFT OUTER JOIN " +
								"  (SELECT accounting_unit_id AS acc_id, " +
								"    accounting_unit_name " +
								"  FROM fas_mst_acct_units " +
								"  )a " +
								"ON accounting_unit_id=a.acc_id " +
								"WHERE gpf_no        IN " +
								"  (SELECT gpf_no " +
								"  FROM hrm_gpf_subscriptionnew_temp cc " +
								"  WHERE ac_month         = ? " +
								"  AND ac_year            = ? " +
								"  AND accounting_unit_id = ? " +
								"  AND arr_amount         >0 " +
								"  AND rel_month          =b.rel_month " +
								"  AND rel_year           =b.rel_year " +
								"  )order by gpfno" ;
				/*	sub_sql="select  row_id, GPF_NO as gpfno, (REL_MONTH ||'-'|| REL_YEAR) as rel_year_month, (AC_MONTH  ||'-'||  AC_YEAR) as ac_year_month, ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,PROCESS_FLOW_ID,accounting_unit_name\n" +
				       "from\n" +
				       "(\n" +
				       "select  subscribe_sl_no as row_id, GPF_NO as gpf_no1, REL_MONTH as rel_month1,REL_YEAR as rel_year1, AC_MONTH,AC_YEAR,ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,\n" +
				       "PROCESS_FLOW_ID from hrm_gpf_subscriptionnew_temp aa\n" +
				       ") a\n" +
				       "right  outer join\n" +
				       "(\n" +
				       "select GPF_NO, REL_YEAR, REL_MONTH, count(*) as no_of_duplicates from hrm_gpf_subscriptionnew_temp bb\n" +
				       "where gpf_no > 0 and sub_amount > 0\n" +
				       "group by GPF_NO, REL_YEAR, REL_MONTH   having count(*) > 1\n" +
				       ") b\n" +
				       "on a.gpf_no1 = b.gpf_no and a.rel_year1 = b.rel_year and a.rel_month1 = b.rel_month\n" +
				       "\n" +
				       "LEFT OUTER JOIN\n" +
				       "  (SELECT accounting_unit_id AS acc_id,\n" +
				       "    accounting_unit_name\n" +
				       "  FROM fas_mst_acct_units\n" +
				       "  )a\n" +
				       "ON accounting_unit_id=a.acc_id\n" +
				       "where  gpf_no in  ( select gpf_no from hrm_gpf_subscriptionnew_temp cc\n" +
				       "                    where ac_month = ? and ac_year = ? and accounting_unit_id = ? and sub_amount>0 and rel_month=b.rel_month and rel_year=b.rel_year)\n" +
				       "order by gpf_no, rel_year, rel_month" ;
					
					ref_sql="select  row_id, GPF_NO as gpfno, (REL_MONTH ||'-'|| REL_YEAR) as rel_year_month, (AC_MONTH  ||'-'||  AC_YEAR) as ac_year_month, ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,PROCESS_FLOW_ID,accounting_unit_name\n" +
				       "from\n" +
				       "(\n" +
				       "select  subscribe_sl_no as row_id, GPF_NO as gpf_no1, REL_MONTH as rel_month1,REL_YEAR as rel_year1, AC_MONTH,AC_YEAR,ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,\n" +
				       "PROCESS_FLOW_ID from hrm_gpf_subscriptionnew_temp aa\n" +
				       ") a\n" +
				       "right  outer join\n" +
				       "(\n" +
				       "select GPF_NO, REL_YEAR, REL_MONTH, count(*) as no_of_duplicates from hrm_gpf_subscriptionnew_temp bb\n" +
				       "where gpf_no > 0 and ref_amount > 0\n" +
				       "group by GPF_NO, REL_YEAR, REL_MONTH   having count(*) > 1\n" +
				       ") b\n" +
				       "on a.gpf_no1 = b.gpf_no and a.rel_year1 = b.rel_year and a.rel_month1 = b.rel_month\n" +
				       "\n" +
				       "LEFT OUTER JOIN\n" +
				       "  (SELECT accounting_unit_id AS acc_id,\n" +
				       "    accounting_unit_name\n" +
				       "  FROM fas_mst_acct_units\n" +
				       "  )a\n" +
				       "ON accounting_unit_id=a.acc_id\n" +
				       "where  gpf_no in  ( select gpf_no from hrm_gpf_subscriptionnew_temp cc\n" +
				       "                    where ac_month = ? and ac_year = ? and accounting_unit_id = ? and ref_amount>0 and rel_month=b.rel_month and rel_year=b.rel_year)\n" +
				       "order by gpf_no, rel_year, rel_month" ;
				
					arr_sql="select  row_id, GPF_NO as gpfno, (REL_MONTH ||'-'|| REL_YEAR) as rel_year_month, (AC_MONTH  ||'-'||  AC_YEAR) as ac_year_month, ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,PROCESS_FLOW_ID,accounting_unit_name\n" +
				       "from\n" +
				       "(\n" +
				       "select  subscribe_sl_no as row_id, GPF_NO as gpf_no1, REL_MONTH as rel_month1,REL_YEAR as rel_year1, AC_MONTH,AC_YEAR,ACCOUNTING_UNIT_ID,\n" +
				       "EMPLOYEE_ID,OFFICE_ID,TYPE_TRANS,REF_INST_NO,REF_TOT_INST,ARR_INST_NO,ARR_TOT_INST,UPDATED_BY,UPDATED_DATE,\n" +
				       "SUBSCRIBE_SL_NO,GPF_FILE_TYPE,SERIAL_NO,REMARKS,SUB_AMOUNT,ARR_AMOUNT,REF_AMOUNT,\n" +
				       "PROCESS_FLOW_ID from hrm_gpf_subscriptionnew_temp aa\n" +
				       ") a\n" +
				       "right  outer join\n" +
				       "(\n" +
				       "select GPF_NO, REL_YEAR, REL_MONTH, count(*) as no_of_duplicates from hrm_gpf_subscriptionnew_temp bb\n" +
				       "where gpf_no > 0 and arr_amount > 0\n" +
				       "group by GPF_NO, REL_YEAR, REL_MONTH   having count(*) > 1\n" +
				       ") b\n" +
				       "on a.gpf_no1 = b.gpf_no and a.rel_year1 = b.rel_year and a.rel_month1 = b.rel_month\n" +
				       "\n" +
				       "LEFT OUTER JOIN\n" +
				       "  (SELECT accounting_unit_id AS acc_id,\n" +
				       "    accounting_unit_name\n" +
				       "  FROM fas_mst_acct_units\n" +
				       "  )a\n" +
				       "ON accounting_unit_id=a.acc_id\n" +
				       "where  gpf_no in  ( select gpf_no from hrm_gpf_subscriptionnew_temp cc\n" +
				       "                    where ac_month = ? and ac_year = ? and accounting_unit_id = ? and arr_amount>0 and rel_month=b.rel_month and rel_year=b.rel_year)\n" +
				       "order by gpf_no, rel_year, rel_month" ;*/
				}
				else{
					
		with_sql="SELECT row_id, " +
		"  GPF_NO AS gpfno, " +
		"  (AC_MONTH " +
		"  ||'-' " +
		"  || AC_YEAR) AS ac_year_month, " +
		"  (rel_MONTH1 " +
		"  ||'-' " +
		"  || rel_YEAR1) AS rel_year_month, " +
		"  ACC_UNIT_ID   AS accounting_unit_id, " +
		"  EMPLOYEE_ID, " +
		"  OFFICE_ID, " +
		"  WITHDRWAL_AMOUNT, " +
		"  DATE_OF_PAYMENT, " +
		"  UPDATED_BY, " +
		"  UPDATED_DATE, " +
		"  GPF_FILE_TYPE, " +
		"  REMARKS, " +
		"  WITHD_TOT_INST, " +
		"  WITHD_INST_NO, " +
		"  WITHDRAWAL_SL_NO, " +
		"  PROCESS_FLOW_ID, " +
		"  accounting_unit_name " +
		"FROM " +
		"  (SELECT WITHDRAWAL_SL_NO AS row_id, " +
		"    GPF_NO                 AS gpf_no1, " +
		"    REL_MONTH              AS rel_month1, " +
		"    REL_YEAR               AS rel_year1, " +
		"    AC_MONTH               AS AC_MONTH1, " +
		"    AC_YEAR                AS AC_YEAR1, " +
		"    ACC_UNIT_ID, " +
		"    EMPLOYEE_ID, " +
		"    OFFICE_ID, " +
		"    WITHDRWAL_AMOUNT, " +
		"    DATE_OF_PAYMENT, " +
		"    UPDATED_BY, " +
		"    UPDATED_DATE, " +
		"    GPF_FILE_TYPE, " +
		"    REMARKS, " +
		"    WITHD_TOT_INST, " +
		"    WITHD_INST_NO, " +
		"    WITHDRAWAL_SL_NO, " +
		"    PROCESS_FLOW_ID " +
		"  FROM HRM_GPF_WITHDRAWALNEW_TEMP aa " +
		"  ) a " +
		"RIGHT OUTER JOIN " +
		"  (SELECT GPF_NO, " +
		"    ac_YEAR, " +
		"    ac_MONTH, " +
		"    COUNT(*) AS no_of_duplicates " +
		"  FROM HRM_GPF_WITHDRAWALNEW_TEMP bb " +
		"  WHERE gpf_no         > 0 " +
		"  AND WITHDRWAL_AMOUNT > 0 " +
		"  GROUP BY GPF_NO, " +
		"    ac_YEAR, " +
		"    ac_MONTH, " +
		"    withdraw_type " +
		"  HAVING COUNT(*) > 1 " +
		"  ) b " +
		"ON a.gpf_no1    = b.gpf_no " +
		"AND a.ac_year1  = b.ac_year " +
		"AND a.ac_month1 = b.ac_month " +
		"LEFT OUTER JOIN " +
		"  (SELECT accounting_unit_id AS acc_id, " +
		"    accounting_unit_name " +
		"  FROM fas_mst_acct_units " +
		"  )a " +
		"ON acc_unit_id=a.acc_id " +
		"WHERE gpf_no IN " +
		"  (SELECT gpf_no " +
		"  FROM HRM_GPF_WITHDRAWALNEW_TEMP cc " +
		"  WHERE ac_month      = ? " +
		"  AND ac_year         = ? " +
		"  AND acc_unit_id     = ? " +
		"  AND WITHDRWAL_AMOUNT>0 " +
		"  AND ac_month        =b.ac_month " +
		"  AND ac_year         =b.ac_year " +
		"  ) " +
		"ORDER BY gpf_no, " +
		"  ac_year, " +
		"  ac_month";
	}
				int j=0;
				String duplicate_by="";
				if(fileType.equals("s"))					
					query=sub_sql;
				else					
					query=with_sql;
			    	
					stmt2=conn.prepareStatement(query);	
					if(fileType.equals("s")){
						stmt2.setInt(1,Ac_mnth);
						stmt2.setInt(2,Ac_year);
						stmt2.setInt(3,accId);
						stmt2.setInt(4,Ac_mnth);
						stmt2.setInt(5,Ac_year);
						stmt2.setInt(6,accId);
						stmt2.setInt(7,Ac_mnth);
						stmt2.setInt(8,Ac_year);
						stmt2.setInt(9,accId);
					}
					else{
						stmt2.setInt(1,Ac_mnth);
						stmt2.setInt(2,Ac_year);
						stmt2.setInt(3,accId);
					}
					rs=stmt2.executeQuery();
					int ac_id=0;
					String sqll="";
					int count=0;
					while(rs.next()){				   
					   if(fileType.equals("s")){
						   if(count==0){
							   err.add("sub");
							   err.add(10);
						   }
						   err.add(rs.getString("gpfno"));
						   err.add(rs.getString("ac_year_month"));
						   err.add(rs.getString("rel_year_month"));					   
						   err.add(rs.getString("accounting_unit_id"));
						   err.add(rs.getString("accounting_unit_name"));
						   err.add(rs.getString("sub_amount"));
						   err.add(rs.getString("ref_amount"));
						   err.add(rs.getString("arr_amount"));
					   }
					   else{
						   if(count==0){
							   err.add("with");
							   err.add(8);
						   }
						   err.add(rs.getString("gpfno"));
						   err.add(rs.getString("ac_year_month"));
						   err.add(rs.getString("rel_year_month"));					   
						   err.add(rs.getString("accounting_unit_id"));
						   err.add(rs.getString("accounting_unit_name"));
						   err.add(rs.getString("WITHDRWAL_AMOUNT"));
					   }
					   err.add(rs.getString("UPDATED_BY"));	
					   err.add(rs.getString("row_id"));	
					 	count++;			   
					}
					
				}
					stmt2.close();
					rs.close();
				//} 
			
		}
		catch(Exception e){
			System.out.println("Error:"+e.getMessage());
		}
		finally{try{
			resultSet.close();
			
			}
		catch(SQLException s){}
		}
		/*ArrayList error_arr=new ArrayList<Object>();
		error_arr.addAll(err);*/
		return err;
	}//****close of the errorlist() method****//

    //****Push the records from temp table to hrm_gpf_jrnl_adj_trn when difference of the fileupload data and trialbalnce data value is 0****//
	public String getPush(int[] total,int[] trial,int[] accode ,int[] diff,int acc_unit,int ac_month,int ac_year){
		int i;
		String sql1="select * from hrm_gpf_jrnl_adj_trn where ACCOUNTING_UNIT_ID=? and  AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
		String update_sql="update hrm_gpf_jrnl_adj_trn set VALUE_AS_PER_DATA=?,VALUE_AS_PER_TB=?,DIFFERENCE_VALUE=? where ACCOUNTING_UNIT_ID=? and  AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
		String del_sql="delete from hrm_gpf_jrnl_adj_trn where ACCOUNTING_UNIT_ID=? and  AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?";
		String sql="insert into hrm_gpf_jrnl_adj_trn(ACCOUNTING_UNIT_ID,AC_YEAR,AC_MONTH,VALUE_AS_PER_DATA,VALUE_AS_PER_TB,DIFFERENCE_VALUE,AC_HEAD_CODE) values(?,?,?,?,?,?,?)";
		
		PreparedStatement ps=null,ps_insert=null,ps_update=null;
		try{
			conn=DBConnection.getConnection();
			ps=conn.prepareStatement(sql1);
			ps.setInt(1, acc_unit);
			ps.setInt(2, ac_year);
			ps.setInt(3, ac_month);
			
			for(i=0;i<accode.length;i++){
				ps.setInt(4, accode[i]);
				rs=ps.executeQuery();
				if(rs.next()){
					if(diff[i]!=0){
						ps_update=conn.prepareStatement(update_sql);
						ps_update.setInt(1, total[i]);
						ps_update.setInt(2, trial[i]);
						ps_update.setInt(3, diff[i]);
						ps_update.setInt(4, acc_unit);
						ps_update.setInt(5, ac_year);
						ps_update.setInt(6, ac_month);
						ps_update.setInt(7, accode[i]);
						ps_update.executeUpdate();
						conn.commit();
						ps_update.close();
					}
					else{
						ps_update=conn.prepareStatement(del_sql);
						ps_update.setInt(1, acc_unit);
						ps_update.setInt(2, ac_year);
						ps_update.setInt(3, ac_month);
						ps_update.setInt(4, accode[i]);
						ps_update.executeUpdate();
						conn.commit();
						ps_update.close();
					}
					
				}
				else{
					if(diff[i]!=0){
						ps_insert=conn.prepareStatement(sql);
						ps_insert.setInt(1, acc_unit);
						ps_insert.setInt(2, ac_year);
						ps_insert.setInt(3, ac_month);
						ps_insert.setInt(4, total[i]);
						ps_insert.setInt(5, trial[i]);
						ps_insert.setInt(6, diff[i]);						
						ps_insert.setInt(7, accode[i]);
						ps_insert.executeUpdate();
						conn.commit();
						ps_insert.close();
					}
				}
				conn.commit();
			}
			
		}
		catch(Exception e){
			System.out.println("Exception in PUSH");
			e.printStackTrace();
		}
		return "";
	}//****close the Push method****//
	
	//****To display the Journal value Transaction ****//
	@SuppressWarnings("unchecked")
	public ArrayList getAdjustmentJournal(int unit,int ac_month,int ac_year,String fileType){
		ArrayList journal_values=new ArrayList();
		int adj_ac_year=0,adj_ac_month=0,ac_head_code=0;
		try{
			//System.out.println("getAdjustmentJournal");
			conn = DBConnection.getConnection();
			String journal_sql="select JRNL_tobe_MONTH,JRNL_TOBE_YEAR from HRM_GPF_JRNL_ADJ_TRN1 where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE in (?) and PROCESS_FLOW_ID='FR'";
			ps=conn.prepareStatement(journal_sql);
			ps.setInt(1, unit);
			ps.setInt(2, ac_year);
			ps.setInt(3, ac_month);
		//	System.out.println(unit+":"+ac_year+":"+ac_month);
			for(int j=0;j<4;j++){
				
		  			if(fileType.equals("s")){
		  				
						if(j==0){
						//	System.out.println("sub_code");
							ps.setInt(4, sub_code);
							rs1=ps.executeQuery();
							
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=sub_code;						
						}
						
						else if(j==1){
							//System.out.println("ref_code");
							ps.setInt(4, ref_code);
							rs1=ps.executeQuery();						
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=ref_code;
						}
						
						else
							break;
						
					}
					else if(fileType.equals("w")){
						
						//System.out.println("with_code");
							ps.setString(4, "391503,390305");
							rs1=ps.executeQuery();
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
				    	  	j=3;
				    	  	ac_head_code=with_code;
					}
		  			
		  			//****To get impound journal Transaction******
					else{
						String sqll="select CR_ACHEAD_CODE,DB_ACHEAD_CODE from HRM_GPF_TRANS_TYPES where GPF_TRANS_TYPE_ID in('ImpReg','Imp2003')";
						st=conn.createStatement();
						rs=st.executeQuery(sqll);
						rs.next();
						if(j==0){
							//System.out.println("imp_reg_cr_code");
							ps.setInt(4, sub_code);
							rs1=ps.executeQuery();
							
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=rs.getInt("CR_ACHEAD_CODE");						
						}
						
						else if(j==1){
							//System.out.println("imp_reg_dr_code");
							ps.setInt(4, ref_code);
							rs1=ps.executeQuery();						
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=rs.getInt("DB_ACHEAD_CODE");		
						}
						
						else if(j==2){
							rs.next();
							//System.out.println("imp_2003_cr_code");
							ps.setInt(4, ref_code);
							rs1=ps.executeQuery();						
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=rs.getInt("CR_ACHEAD_CODE");
						}
						else if(j==3){
							rs.next();
							//System.out.println("imp_2003_dr_code");
							ps.setInt(4, ref_code);
							rs1=ps.executeQuery();						
							if(rs1.next()){
								adj_ac_year=rs1.getInt("JRNL_tobe_year");
								adj_ac_month=rs1.getInt("JRNL_tobe_MONTH");
							}
							ac_head_code=rs.getInt("DB_ACHEAD_CODE");
						}
						
						
						else
							break;
					}
		  			
		  			
		  			//System.out.println("ac_head_code"+ac_head_code);
		  			if(this.getJournal(unit,adj_ac_month,adj_ac_year,fileType,ac_head_code).size()!=0)
		  				journal_values.addAll(this.getJournal(unit,adj_ac_month,adj_ac_year,fileType,ac_head_code));
		  			//System.out.println("jounal_values in getAdjustmentJournal"+journal_values);
			}
		}
		catch(Exception e){
			//System.out.println("Exception in getAdjustmentJournal");
			e.printStackTrace();
		}
		finally{try{
			rs1.close();
			rs.close();
			ps.close();
			st.close();
			}
		catch(SQLException s){}
		}
		return journal_values;
	}

	@SuppressWarnings("unchecked")
	public ArrayList getJournal(int unit,int ac_month,int ac_year,String fileType,int ac_head_code){
		//System.out.println("Get Journal");
		ArrayList journal_values=new ArrayList();
		int code1=0,code2=0,code3=0,code4=0,code5=0;
		if(ac_head_code>0){
			//This is called from getAdjustmentJournal function so v have to check the year as jrnl_tobe_year and month as jrnl_tobe_month*******
			code1=ac_head_code;
			code2=0;
			code3=0;
			code4=0;
			code5=0;
		}
		else{
			if(fileType.equals("s")){
				code1=sub_code;
				code2=ref_code;
				code3=0;
				code4=0;
				code5=0;
			}
			else if(fileType.equals("w")){
				code1=0;
				code2=0;
				code3=with_code;
				code4=0;
				code5=391503;
			}
			else{
				code1=391002;
				code2=391003;
				code3=391302;
				code4=391303;
				code5=391503;
			}
			//For directly check the year as ac_year and month as ac_month****** 
		}
		//System.out.println("code1:code2:code3"+code1+":"+code2+":"+code3);
		//***For Journal Transaction*************************
		try{
			conn = DBConnection.getConnection();
			System.out.println("code1:code2:code3"+code1+":"+code2+":"+code3+code4+code5);
		String	sql="select distinct * from\n" +
		      "(\n" +
		      "    select mst.accounting_unit_id,mst.cashbook_year, mst.cashbook_month,mst.VOUCHER_NO, to_char(mst.voucher_date,'dd/mm/yy')as voucher_date \n" +
		      "    from fas_journal_master mst,fas_journal_transaction trn \n" +
		      "    where mst.accounting_unit_id=trn.accounting_unit_id and \n" +
		      "    mst.cashbook_year=trn.cashbook_year and\n" +
		      "    mst.cashbook_month=trn.cashbook_month and\n" +
		      "    mst.VOUCHER_NO=trn.VOUCHER_NO and\n" +
		      "    mst.accounting_unit_id=? and \n" +
		      "    mst.cashbook_year=? and \n" +
		      "    mst.cashbook_month=? and \n" +
		      "    mst.journal_type_code in (53,61)  and \n" +
		      "    mst.journal_status= 'L'  and \n" +
		      "    trn.account_head_code in(?,?,?,?,?)\n" +
		      ") mst1,fas_journal_transaction trn1\n" +
		      "where\n" +
		      "    mst1.accounting_unit_id=trn1.accounting_unit_id and\n" +
		      "    mst1.cashbook_year=trn1.cashbook_year and\n" +
		      "    mst1.cashbook_month=trn1.cashbook_month and\n" +
		      "    mst1.VOUCHER_NO=trn1.VOUCHER_NO and\n " +
		      "	   trn1.account_head_code in(?,?,?,?,?)order by mst1.voucher_no,trn1.sl_no,trn1.cr_dr_indicator" ;
		
		ps1=conn.prepareStatement(sql);
		
		String acc_desc_sql="select ACCOUNT_HEAD_DESC from COM_MST_ACCOUNT_HEADS where ACCOUNT_HEAD_CODE=?"; 
		stmt=conn.prepareStatement(acc_desc_sql);
		  
				    ps1.setInt(1,unit);
				    ps1.setInt(2,ac_year);
				    ps1.setInt(3,ac_month);
				   
				    ps1.setInt(4, code1);
				    ps1.setInt(5, code2);
				    ps1.setInt(6, code3);
				    ps1.setInt(7, code4);
				    ps1.setInt(8, code5);
				    ps1.setInt(9, code1);
				    ps1.setInt(10, code2);
				    ps1.setInt(11, code3);
				    ps1.setInt(12, code4);
				    ps1.setInt(13, code5);
				  //  System.out.println("Sql: "+sql);
				   System.out.println(sql)   ;
				    rs=ps1.executeQuery();
				   // System.out.println(unit+":"+ac_year+":"+ac_month+":"+gen_ledger);
				    int acc_code=0;
				    String acc_code_desc="";
				    
				    while(rs.next()){
				    	journal_values.add(rs.getInt("cashbook_year"));
				    	journal_values.add(rs.getInt("cashbook_month"));
				    	journal_values.add(rs.getString("voucher_date"));
				    	journal_values.add(rs.getInt("VOUCHER_NO"));
				    	journal_values.add(rs.getInt("sl_no"));
				    	acc_code=rs.getInt("ACCOUNT_HEAD_CODE");
				    	stmt.setInt(1, acc_code);
				    	rs1=stmt.executeQuery();
				    	if(rs1.next())
				    		acc_code_desc=Integer.toString(acc_code)+" ("+rs1.getString("ACCOUNT_HEAD_DESC")+")";
				    	
				    	journal_values.add(acc_code_desc);
				    	journal_values.add(rs.getString("cr_dr_indicator"));
				    	journal_values.add(rs.getInt("amount"));
			    }
				   // System.out.println("jounal_values"+journal_values);
		}
		
		catch(Exception e){
			//System.out.println("Error in getJournal Function"+e.getMessage());
			e.printStackTrace();
		}
		finally{
		try{
			rs.close();
			ps1.close();			
		}
		catch(SQLException s){}
		}
		return journal_values;
	}//****End of Get Journal method()********************//
	
	
	
	public ArrayList getIncludeJournal(int unit,int ac_month,int ac_year,String fileType){
		String sql="select CASHBOOK_YEAR,CASHBOOK_MONTH,VOUCHER_NO,JRNL_TRN_SLNO,AC_HEAD_CODE,to_char(voucher_date,'dd/mm/yy')as voucher_date,CR_DR_INDICATOR,AMOUNT,ac_desc from"+
					" ("+
					" (select * from HRM_GPF_JRNL_ADJ_TRN1  where ACCOUNTING_UNIT_ID=? and AC_YEAR=? and AC_MONTH=? and AC_HEAD_CODE=?)"+
					" )a"+
					" left outer join"+
					" (select ACCOUNT_HEAD_CODE,(ACCOUNT_HEAD_CODE || '(' ||ACCOUNT_HEAD_DESC||')'  )as ac_desc from COM_MST_ACCOUNT_HEADS)b on a.AC_HEAD_CODE=b.ACCOUNT_HEAD_CODE";
		
		String headCode_sql="";
		ArrayList<Object> result=new ArrayList<Object>();
		try{
			conn = DBConnection.getConnection();
			String from="";
			if(fileType.equals("s")){
				headCode_sql="select cr_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('SUB','REF')";
				ps=conn.prepareStatement(headCode_sql);
				rs=ps.executeQuery();
			}
			else if(fileType.equals("w")){
				headCode_sql="select db_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in ('WDR','DA')";
				ps=conn.prepareStatement(headCode_sql);
				rs=ps.executeQuery();
			}
			else{
				
				headCode_sql="select cr_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('ImpReg','Imp2003')"+
								" union"+
								" select db_achead_code as head_code from hrm_gpf_trans_types where gpf_trans_type_id in('ImpReg','Imp2003')";
				ps=conn.prepareStatement(headCode_sql);
				rs=ps.executeQuery();
			}
			ps1=conn.prepareStatement(sql);			
			while(rs.next()){
				ps1.setInt(1, unit);
				ps1.setInt(2, ac_year);
				ps1.setInt(3, ac_month);
				ps1.setInt(4, rs.getInt("head_code"));
				
				try{
				rs1=ps1.executeQuery();
				while(rs1.next()){						
					result.add(rs1.getInt("cashbook_year"));
					result.add(rs1.getInt("cashbook_month"));
					result.add(rs1.getString("VOUCHER_DATE"));
					result.add(rs1.getInt("VOUCHER_NO"));
					result.add(rs1.getInt("JRNL_TRN_SLNO"));
					result.add(rs1.getString("AC_desc"));
					result.add(rs1.getString("CR_DR_INDICATOR"));
					result.add(rs1.getInt("AMOUNT"));
				}
				}
				catch(Exception e){
					System.out.println("error in getincludeJournal*****:"+e.getMessage());
				}
				rs1.close();
			}
		}
		catch(Exception e){
			System.out.println("error in getincludeJournal:"+e.getMessage());
		}
		return result;
	}

	
	
	//*****get account unit id based user id for missing debit/credit form******
	public ArrayList getAccUnit(int emp_id){
		ArrayList<Object> result=new ArrayList<Object>();
		String sql_accunit_details="SELECT accounting_unit_id,accounting_unit_name FROM fas_mst_acct_units a " +
									" WHERE accounting_unit_office_id IN(5000)" +
									" AND a.accounting_unit_id = 3 ";
		String sql_office_details="select * from COM_MST_OFFICES where office_id=?";
		conn=DBConnection.getConnection();
		int oid=0;
		try{
			ps=conn.prepareStatement("select OFFICE_ID from HRM_EMP_CURRENT_POSTING where EMPLOYEE_ID=?");
			ps.setInt(1,emp_id);
			rs=ps.executeQuery();
			if(rs.next()) 
			{
				oid=rs.getInt("OFFICE_ID");
			}
			rs.close();
			ps.close();
			if(oid==5000){
				ps=conn.prepareStatement(sql_accunit_details);
				rs=ps.executeQuery();
				if(rs.next()){
					result.add(rs.getInt("accounting_unit_id"));
					result.add(rs.getString("accounting_unit_name"));
					stmt=conn.prepareStatement(sql_office_details);
					stmt.setInt(1, 5000);
					rs1=stmt.executeQuery();
					if(rs1.next()){
						result.add(rs1.getString("office_address1"));
						result.add(rs1.getString("office_address2"));
						result.add(rs1.getString("CITY_TOWN_NAME"));
					}
				}
			}
		}
		catch(Exception e){
		
		}
		return result;
	}//****close of the accunit() for missing debit/credit form****//
	
	public String setAccountHead(int ac_head,String updatedby,Timestamp ts,String desc){
		String sql="insert into HRM_GPF_SPL_ACHEAD(AC_HEAD,UPDATED_BY,UPDATED_DATE,TYPE) values(?,?,?,?)";
		int serialno=0;
		int result=0;
		String result1="false";
		try{
			conn=DBConnection.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, ac_head);
			ps.setString(2, updatedby);
			ps.setTimestamp(3, ts);
			ps.setString(4, desc);
			result=ps.executeUpdate();
			conn.commit();
			if(result>0)
				result1="true";
			else
				result1="false";
		}
		catch(Exception e){
			System.out.println("Error in setAccountHead method"+e.getMessage());
		}
		return result1;
	}
	
	public ArrayList getSpecilaAccountHeads(){
		ArrayList Ac_Heads=new ArrayList();
		String sql="select * from HRM_GPF_SPL_ACHEAD order by serialno";
		try{
			conn=DBConnection.getConnection();
			st=conn.createStatement();
			rs=st.executeQuery(sql);
			while(rs.next()){
				Ac_Heads.add(rs.getInt("serialno"));
				Ac_Heads.add(rs.getInt("AC_HEAD"));
				Ac_Heads.add(rs.getString("type"));
			
			}
		}
		catch(Exception e){
			
		}
		return Ac_Heads;
	}
	
	public ArrayList setEditAccountHead(int acHead){
		String sql="select * from HRM_GPF_SPL_ACHEAD where AC_HEAD="+acHead;
		ArrayList Ac_Heads=new ArrayList();
		try{
			conn=DBConnection.getConnection();
			st=conn.createStatement();
			rs=st.executeQuery(sql);
			while(rs.next()){
				Ac_Heads.add(rs.getInt("AC_HEAD"));
				Ac_Heads.add(rs.getString("UPDATED_BY"));
				Ac_Heads.add(rs.getString("UPDATED_DATE"));
			}
		}
		catch(Exception e){
			
		}
		return Ac_Heads;
	}
	
	public int setUpdateAccountHead(int acHead,int old_ac_head,String new_desc){
		String sql="update HRM_GPF_SPL_ACHEAD set AC_HEAD=?, type=? where AC_HEAD=?";
		int result=0;
		try{
			conn=DBConnection.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1,acHead);
			ps.setString(2,new_desc);
			ps.setInt(3,old_ac_head);
			result=ps.executeUpdate();		
			conn.commit();
		}
		catch(Exception e){
			
		}
		return result;
	}
	
	public void setValidateToCreditType(){
		
	}
	
	
}



