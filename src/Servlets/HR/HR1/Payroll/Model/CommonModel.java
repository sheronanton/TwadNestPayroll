package Servlets.HR.HR1.Payroll.Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.sql.Date;

import Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver;

public class CommonModel {
	LoadDriver driver = new LoadDriver();
    Connection conn = null;
    PreparedStatement stmt=null,stmt1=null,stmt2=null,stmt3=null,ps=null,ps1=null,ps2=null;
    Statement st=null;
    ResultSet resultSet=null,rs=null,rs1=null,rs_records=null;
	  //****Start of the Eleemnt Types Loading Load method****//
    @SuppressWarnings({ "unchecked"})
	public ArrayList getElementTypes() {
        ArrayList typeLst = new ArrayList();
        conn = driver.getConnection();
        String sql="";
        
        try
        {
                stmt=conn.prepareStatement("select PAY_ELEMENT_TYPE_ID,PAY_ELEMENT_TYPE_NAME from HRM_PAY_ELEMENT_TYPES_MST " );        
                resultSet=stmt.executeQuery();
                while(resultSet.next()) 
                {
                	typeLst.add(resultSet.getString("PAY_ELEMENT_TYPE_ID"));
                	typeLst.add(resultSet.getString("PAY_ELEMENT_TYPE_NAME"));
                } 
        }
        catch(Exception e){
            System.out.println("Exception in getAccountUnits "+e.getMessage());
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
       return typeLst;
    }
    
    
    public ArrayList getElementSubTypes(String element_type_id) {
        ArrayList subTypeLst = new ArrayList();
        conn = driver.getConnection();
        String sql="select PAY_ELEMENT_SUBTYPE_ID,PAY_ELEMENT_SUBTYPE_DESC from hrm_pay_element_sub_types_mst where PAY_ELEMENT_TYPE_ID=?";
        
        try
        {
                stmt=conn.prepareStatement(sql);
                stmt.setString(1,element_type_id);
                resultSet=stmt.executeQuery();
                while(resultSet.next()) 
                {
                	subTypeLst.add(resultSet.getString("PAY_ELEMENT_SUBTYPE_ID"));
                	subTypeLst.add(resultSet.getString("PAY_ELEMENT_SUBTYPE_DESC"));
                } 
        }
        catch(Exception e){
            System.out.println("Exception in getAccountUnits "+e.getMessage());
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
       return subTypeLst;
    }
    
    public ArrayList getElementNames(String element_sub_type_id) {
    	
        ArrayList namesLst = new ArrayList();
        conn = driver.getConnection();
        String sql="";        
        try
        {
                stmt=conn.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE=?" );
                stmt.setString(1,element_sub_type_id);
                resultSet=stmt.executeQuery();
                while(resultSet.next()) 
                {
                	
                	namesLst.add(resultSet.getString("PAY_ELEMENT_ID"));
                	System.out.println(resultSet.getString("PAY_ELEMENT_ID"));
                	namesLst.add(resultSet.getString("PAY_ELEMENT_NAME"));
                	System.out.println(resultSet.getString("PAY_ELEMENT_NAME"));
                } 
        }
        catch(Exception e){
            System.out.println("Exception in getelementnames "+e.getMessage());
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
        System.out.println(namesLst);
       return namesLst;
    }
    
    public ArrayList getStdDeductions() {
        ArrayList deductionLst = new ArrayList();
        conn = driver.getConnection();
        String sql="";        
        try
        {
                stmt=conn.prepareStatement("select PAY_ELEMENT_ID,PAY_ELEMENT_NAME from HRM_PAY_ELEMENTS_MST where ELEMENT_SUB_TYPE='STD'" );        
                resultSet=stmt.executeQuery();
                while(resultSet.next()) 
                {
                	deductionLst.add(resultSet.getString("PAY_ELEMENT_ID"));
                	deductionLst.add(resultSet.getString("PAY_ELEMENT_NAME"));
                } 
        }
        catch(Exception e){
            System.out.println("Exception in getelementnames "+e.getMessage());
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
       return deductionLst;
    }
    
    public Date date_convertion(String doj)
    {
        String dojj = doj;
       
        java.sql.Date formatted_date = null;
        String dateString1 = dojj;
        java.util.Date d1 = null;
       

        if(dojj=="")
        {
           
            formatted_date=null;
           
        }
        else
        {
            //System.out.println("before converting date");
           
            SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
           
            try {
                d1 = dateFormat1.parse(dojj.trim());
            } catch (ParseException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            dateFormat1.applyPattern("yyyy-MM-dd");
            dateString1 = dateFormat1.format(d1);
            formatted_date = java.sql.Date.valueOf(dateString1);
           
           
        }
        return formatted_date;
    }

}
