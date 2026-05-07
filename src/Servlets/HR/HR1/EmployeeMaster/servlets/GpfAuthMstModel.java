package Servlets.HR.HR1.EmployeeMaster.servlets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;

public class GpfAuthMstModel {
	private static Connection connection=null;	
	
	public static Connection getDatabaseConnection() {
		return connection;
	}
	public  static synchronized void openConnection(){
		try {
				if(connection==null){
					ResourceBundle rs1=ResourceBundle.getBundle("Servlets.Security.servlets.Config");
	                 String ConnectionString="";
	                 String strDriver=rs1.getString("Config.DATA_BASE_DRIVER");
	                 String strdsn=rs1.getString("Config.DSN");
	                 String strhostname=rs1.getString("Config.HOST_NAME");
	                 String strportno=rs1.getString("Config.PORT_NUMBER");
	                 String strsid=rs1.getString("Config.SID");
	                 String strdbusername=rs1.getString("Config.USER_NAME");
	                 String strdbpassword=rs1.getString("Config.PASSWORD");
//	                 ConnectionString = strdsn.trim() + "@" + strhostname.trim() + ":" + strportno.trim() + ":" +strsid.trim() ;
	                 ConnectionString=strdsn.trim()+"://"+strhostname.trim()+":"+strportno.trim()+"/"+strsid.trim();//PostgresDB Connection

	                 Class.forName(strDriver.trim());
	                 connection=DriverManager.getConnection(ConnectionString,strdbusername.trim(),strdbpassword.trim());		                
				}	
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public static  synchronized void closeConnection(){
		try {
			if(connection!=null){
				connection.close();
				connection=null;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static Connection getConnectionObject(){
		return GpfAuthMstModel.getDatabaseConnection();	
	}
	
	public static GpfAuthMstBean getGpfAuthMstBean(int gpfNo){
		GpfAuthMstBean gpfAuthMstBean=new GpfAuthMstBean();
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			ps=conn1.prepareStatement(" select GPF_NO,SETTLEMENT_REASON,to_char(RELIEVAL_DATE,'dd/mm/yyyy') as RELIEVAL_DATE,to_char(INT_TOBE_CALC_DATE,'dd/mm/yyyy') as INT_TOBE_CALC_DATE ," +
					" PROCESS_FLOW_STATUS_ID,to_char(UPDATED_DATE,'dd/mm/yyyy') as UPDATED_DATE ,UPDATED_BY_USER_ID" +
					" from HRM_GPF_INT_AUTH_MST where GPF_NO=?");
			ps.setInt(1,gpfNo);
            rs=ps.executeQuery();
            if(rs.next()){
            	gpfAuthMstBean.setGpfNo(rs.getInt(1));
            	gpfAuthMstBean.setSettlementReason(rs.getString(2));
            	gpfAuthMstBean.setRelievalDate(rs.getString(3));
            	gpfAuthMstBean.setIntToBeCalcDate(rs.getString(4));
            	gpfAuthMstBean.setStatusId(rs.getString(5));
            	
            }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		
		
		return gpfAuthMstBean;
	}
	public static boolean setGpfAuthMstBean(GpfAuthMstBean gpfAuthMstBean){
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;		
		System.out.println("came 88");
		boolean resultStatus=false;
		
		
		try {
			ps=conn1.prepareStatement(" update HRM_GPF_INT_AUTH_MST " +
					" set GPF_NO=?,SETTLEMENT_REASON=?,RELIEVAL_DATE=to_date(?,'dd-MM-yyyy'),INT_TOBE_CALC_DATE=to_date(?,'dd-MM-yyyy')," +
					" PROCESS_FLOW_STATUS_ID=?,UPDATED_DATE=?,UPDATED_BY_USER_ID=?" +
					" where  GPF_NO=?");
			ps.setInt(1, gpfAuthMstBean.getGpfNo());
			ps.setString(2, gpfAuthMstBean.getSettlementReason());
			ps.setString(3, gpfAuthMstBean.getRelievalDate());
			ps.setString(4, gpfAuthMstBean.getIntToBeCalcDate());
			ps.setString(5, gpfAuthMstBean.getStatusId());
			ps.setTimestamp(6, gpfAuthMstBean.getUpdatedDate());
			ps.setString(7, gpfAuthMstBean.getUpdateByUserId());
			ps.setInt(8, gpfAuthMstBean.getGpfNo());
            int hh=ps.executeUpdate();
            if(hh!=0){
            	resultStatus=true;
            }            
            System.out.println("came here");
            ps.close();
            
            if(gpfAuthMstBean.getStatusId().equalsIgnoreCase("FR")){
            	updateGpfAuthTrn(gpfAuthMstBean);
            }
		}catch(Exception e){
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		
		return resultStatus;
	}
	public static boolean deleteGpfAuthMstBean(int gpfNo){
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		boolean resultStatus=false;
		String processStatus=GpfAuthMstModel.getGpfAuthMstBean(gpfNo).getStatusId().trim();
		if(!processStatus.equals("FR")){
			try {
				ps=conn1.prepareStatement("delete from  HRM_GPF_INT_AUTH_MST where GPF_NO=?"   );				     
				ps.setInt(1,gpfNo);
	            int hh=ps.executeUpdate();
	            if(hh!=0){
	            	resultStatus=true;
	            }
	            
	            System.out.println("came here");
	            ps.close();
			}catch(Exception e){
				e.printStackTrace();
			}
			finally{
				
				try {				
					if(ps!=null){
						ps.close();
					}
				} catch (Exception e2) {
					// TODO: handle exception
				}
			}
		}
		
		return resultStatus;
	}
	public static boolean insertGpfAuthMstBean(GpfAuthMstBean gpfAuthMstBean){
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;		
		
		boolean resultStatus=false;
		
		try {
			ps=conn1.prepareStatement("insert into HRM_GPF_INT_AUTH_MST "    +
					" (GPF_NO,SETTLEMENT_REASON,RELIEVAL_DATE,INT_TOBE_CALC_DATE," +
					" PROCESS_FLOW_STATUS_ID,UPDATED_DATE,UPDATED_BY_USER_ID)" +
					" values(?,?,to_date(?,'dd-MM-yyyy'),to_date(?,'dd-MM-yyyy'),?,?,?)");
			ps.setInt(1, gpfAuthMstBean.getGpfNo());
			ps.setString(2, gpfAuthMstBean.getSettlementReason());
			ps.setString(3, gpfAuthMstBean.getRelievalDate());
			ps.setString(4, gpfAuthMstBean.getIntToBeCalcDate());
			ps.setString(5, gpfAuthMstBean.getStatusId());
			ps.setTimestamp(6, gpfAuthMstBean.getUpdatedDate());
			ps.setString(7, gpfAuthMstBean.getUpdateByUserId());          
            
            int hh=ps.executeUpdate();
            if(hh!=0){
            	resultStatus=true;
            }
            
            System.out.println("came here");
            ps.close();
            
		}catch(Exception e){
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		
		return resultStatus;
	}
	public static boolean updateGpfAuthTrn(GpfAuthMstBean gpfAuthMstBean){
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;		
		
		boolean resultStatus=false;
		List<String> financeYrList=GpfAuthMstModel.financialYearArray(gpfAuthMstBean);
		System.out.println("Size=  "+financeYrList.size());
		int u=0;
		for (u=1 ; u<=financeYrList.size(); u++) {
			String financeYr = (String) financeYrList.get(u-1);
			
			try {
				ps=conn1.prepareStatement("insert into HRM_GPF_INT_AUTH_TRN "    +
						" (GPF_NO,AUTH_SLNO,FINANCIAL_YEAR,INT_AMT_AUTHORISED_REG," +
						" PROCESS_FLOW_STATUS_ID,UPDATED_DATE,UPDATED_BY_USER_ID,PROC_GENERATED,NOTE_GENERATED,INT_AMT_AUTHORISED_IMP,INT_CALCULATED)" +
						" values(?,?,?,?,?,?,?,?,?,?,?)");
				ps.setInt(1, gpfAuthMstBean.getGpfNo());
				ps.setInt(2, u);
				ps.setString(3, financeYr);
				ps.setInt(4, 0);
				ps.setString(5, "CR");
				ps.setTimestamp(6, gpfAuthMstBean.getUpdatedDate());
				ps.setString(7, gpfAuthMstBean.getUpdateByUserId());
				ps.setString(8, "N");
				ps.setString(9, "N");
				ps.setInt(10, 0);
				ps.setString(11, "N");
	            int hh=ps.executeUpdate();
	            if(hh!=0){
	            	resultStatus=true;
	            }
	            
	            System.out.println("came here");
	            ps.close();
			}catch(Exception e){
				e.printStackTrace();
			}
			finally{
				try {
					if(rs!=null){
						rs.close();
					}				
				} catch (Exception e2) {
					// TODO: handle exception
				}
				try {				
					if(ps!=null){
						ps.close();
					}
				} catch (Exception e2) {
					// TODO: handle exception
				}
			}
		}
		
		
		return resultStatus;
	}
	public static List<String> financialYearArray(GpfAuthMstBean gpfAuthMstBean){		
		List<String> lst=new ArrayList<String>();
		
		String currFinYear=GpfAuthMstModel.getCurrentFinanceYear();
		String []tmpYr=gpfAuthMstBean.getRelievalDate().split("/");
		String []tmpCurrFin=currFinYear.split("-");
		
		int startyear=0;
		int endYear=0;
		
		int mnthInt=0;
		int yrInt=0;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		System.out.println("Year=  ...."+yrInt);
		System.out.println("month=  ...."+mnthInt);
		
		if(mnthInt>=1 && mnthInt<=4){
			endYear=(yrInt-1);
			System.out.println("got here 1");
		}
		else if(mnthInt>=5 && mnthInt<=12){
			System.out.println("got here 2");
			endYear=(yrInt);
		}
		System.out.println("Year434=  ...."+endYear);
		try {
			startyear=Integer.parseInt(tmpCurrFin[0].trim());
		} catch (Exception e) {
			// TODO: handle exception
		}
		if(startyear>endYear){
			lst.add(startyear+"-"+(startyear+1));
		}else{
			if (startyear!=0) {
				for (int i = startyear; i <= endYear; i++) {
					lst.add(i+"-"+(i+1));
				}
			}
			
		}
		System.out.println(" startyear= "+startyear+" endYear= "+endYear);
		
		return lst;		
	}
	public static String getCurrentFinanceYear(){
		String resFinYear="";
		
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		String tempFinyear="";
		int closeYr=0;
		String []splStr=null;
		
		try {			
			ps=conn1.prepareStatement("select SLIP_ISSUED_FIN_YEAR from HRM_GPF_LAST_SLIP_ISSUED");				
            rs=ps.executeQuery();
            if(rs.next()){
            	splStr=rs.getString(1).trim().split("-");
            	if(splStr.length==2){
            		try {
            			closeYr=Integer.parseInt(splStr[1].trim());
					} catch (Exception e) {
						// TODO: handle exception
					}
            	}
            }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		resFinYear=closeYr+"-"+(closeYr+1);
		System.out.println("getCurrentFinanceYear()::current finance year= "+tempFinyear);
		
		
		return resFinYear;
	}
	
	public static String getSelectedInterestYear(GpfAuthMstBean gpfAuthMstBean){
		String selectyear="";
		
		String []tmpYr=gpfAuthMstBean.getIntToBeCalcDate().split("/");
		int mnthInt=0;
		int yrInt=0;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
				selectyear=tmpYr[2];
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return selectyear;
	}
	public static String getSelectedInterestMonth(GpfAuthMstBean gpfAuthMstBean){
		String selectMonth="";
		
		String []tmpYr=gpfAuthMstBean.getIntToBeCalcDate().split("/");
		int mnthInt=0;
		int yrInt=0;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
				selectMonth=(mnthInt+"").trim();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return selectMonth;			
	}
	
	
	public static boolean checkGpf(int gpfNo ){
		System.out.println("checkGpf() entry");
		boolean bl=false;
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			ps=conn1.prepareStatement("select gpf_no from HRM_MST_EMPLOYEES where gpf_no=?");
            ps.setInt(1,gpfNo);
            rs=ps.executeQuery();
            if(rs.next())
            {
            		bl=true;
            		System.out.println("checkSettlementGpf() value "+bl +" :gpf value  exist");
            }
            else{
            	System.out.println("checkSettlementGpf() value "+bl +" :gpf value doesnt exist");
            }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		
		return bl;
	}
	
	public static String xmlEmployee(int gpfNo){
		String xml="";
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			ps=conn1.prepareStatement("SELECT e.EMPLOYEE_NAME,to_char(e.DATE_OF_BIRTH,'dd/mm/yyyy'),e.GPF_NO,f.DESIGNATION,e.EMPLOYEE_ID FROM HRM_MST_EMPLOYEES e,HRM_EMP_CURRENT_POSTING d,HRM_MST_DESIGNATIONS f WHERE e.EMPLOYEE_ID=d.EMPLOYEE_ID AND d.DESIGNATION_ID=f.DESIGNATION_ID AND e.GPF_NO=?");
            ps.setInt(1,gpfNo);
            rs=ps.executeQuery();
            if(rs.next()) {
              
                xml+="<emp_name>"+rs.getString(1)+" </emp_name>";
                xml+="<date_of_birth>"+rs.getString(2)+" </date_of_birth>";
                xml+="<gpf_no>"+rs.getString(3)+" </gpf_no>";
                xml+="<designation>"+rs.getString(4)+" </designation>";
                xml+="<emp_id>"+rs.getString(5)+" </emp_id>";
                
                }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		System.out.println("xmlGetBasicData()="+xml);
		return xml;
	}
	
	
	public static String xmlRelieveDetails(GpfAuthMstBean gpfAuthMstBean){
		String xml="";
		xml+="<relieve_status>"+gpfAuthMstBean.getSettlementReason()+"</relieve_status>";
		xml+="<relieve_date>"+gpfAuthMstBean.getRelievalDate()+"</relieve_date>";	
		xml=xml+"<listYear>"+GpfAuthMstModel.xmlLoadListYear(gpfAuthMstBean.getRelievalDate())+"</listYear>";
		xml=xml+"<selectedYear>"+GpfAuthMstModel.getSelectedInterestYear(gpfAuthMstBean)+"</selectedYear>";
		xml=xml+"<listMonth>"+GpfAuthMstModel.xmlLoadListMonth(gpfAuthMstBean.getRelievalDate(), GpfAuthMstModel.getSelectedInterestYear(gpfAuthMstBean))+"</listMonth>"; 
		xml=xml+"<selectedMonth>"+GpfAuthMstModel.getSelectedInterestMonth(gpfAuthMstBean)+"</selectedMonth>";
		xml=xml+"<int_tobe_calc_date>"+gpfAuthMstBean.getIntToBeCalcDate()+"</int_tobe_calc_date>";
		return xml;
	}
	public static String xmlFirstRelieveDetails(int gpfNo){
		String xml="";
		Connection conn1=GpfAuthMstModel.getDatabaseConnection();
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		String empStatusIdStr="";
		String dateOfBirthStr="";
		String relievedDate="";
		
		try {
			ps=conn1.prepareStatement("select A.EMPLOYEE_STATUS_ID,to_char(B.DATE_OF_BIRTH,'dd/mm/yyyy') as DATE_OF_BIRTH,to_char(A.DATE_EFFECTIVE_FROM,'dd/mm/yyyy') as DATE_EFFECTIVE_FROM " +
					" from HRM_EMP_CURRENT_POSTING A ,hrm_mst_employees B where " +					
					" B.GPF_NO =? and B.employee_id = A.employee_id");
            ps.setInt(1,gpfNo);
            rs=ps.executeQuery();
            if(rs.next()) {
            	empStatusIdStr=rs.getString(1).trim();
            	dateOfBirthStr=rs.getString(2).trim();  
            	//relievedDate=rs.getString(3).trim();
            	System.out.print("relievedDate"+relievedDate);
            	System.out.print("relievedDate"+relievedDate);
           }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		try {
			ps=conn1.prepareStatement("SELECT TO_CHAR(A.RETIREDATE,'dd/mm/yyyy') AS RETIREDATE " +
"FROM ALLRETIREMENTVIEW A, " +
"  HRM_MST_EMPLOYEES B " +
"WHERE A.EMPLOYEE_ID = b.employee_id " +
"AND b.gpf_no        =? " +
"UNION " +
"SELECT TO_CHAR(DATE_EFFECTIVE_FROM,'dd/mm/yyyy') AS RETIREDATE " +
"FROM HRM_EMP_CURRENT_POSTING c, " +
"  HRM_MST_EMPLOYEES d " +
"WHERE c.EMPLOYEE_ID     = d.employee_id " +
"AND d.employee_id       =? " +
"AND employee_status_id IN ('SAN','DTH','RES','VRS')");
			
			 ps.setInt(1,gpfNo);
			 ps.setInt(2,gpfNo);
            rs=ps.executeQuery();
            if(rs.next()) {
            	relievedDate=rs.getString(1).trim(); 
            	 System.out.println("relievedDate------????????------>---"+relievedDate);
           }
          
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally{
			try {
				if(rs!=null){
					rs.close();
				}				
			} catch (Exception e2) {
				// TODO: handle exception
			}
			try {				
				if(ps!=null){
					ps.close();
				}
			} catch (Exception e2) {
				// TODO: handle exception
			}
		}
		if(empStatusIdStr.equalsIgnoreCase("SAN")){
			if(checkRelieveDateFallsInAfterLastFinancialYear(relievedDate)){
				xml+="<firstRelieveStatus>SAN</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}else{
				xml+="<firstRelieveStatus>FINISHED</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}
			
		}else if(empStatusIdStr.equalsIgnoreCase("DTH")){
			if(checkRelieveDateFallsInAfterLastFinancialYear(relievedDate)){
				xml+="<firstRelieveStatus>DTH</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";
			}else{
				xml+="<firstRelieveStatus>FINISHED</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}
				
		}else if(empStatusIdStr.equalsIgnoreCase("VRS")){
			if(checkRelieveDateFallsInAfterLastFinancialYear(relievedDate)){
				xml+="<firstRelieveStatus>VRS</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}else{
				xml+="<firstRelieveStatus>FINISHED</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}
			
		}else {
			String futureRetiredDate="";
			java.sql.Date sqlDate=null;
			
			try {
				ps=conn1.prepareStatement(" select to_char(A.RETIREDATE,'dd/mm/yyyy') as RETIREDATE  from ALLRETIREMENTVIEW A,HRM_MST_EMPLOYEES B" +
						" where A.EMPLOYEE_ID = b.employee_id and b.gpf_no=?");
				
	            ps.setInt(1,gpfNo);
	            
	            rs=ps.executeQuery();
	            if(rs.next()) {
	            	futureRetiredDate=rs.getString(1).trim(); 
	            	
	           }
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			finally{
				try {
					if(rs!=null){
						rs.close();
					}				
				} catch (Exception e2) {
					// TODO: handle exception
				}
				try {				
					if(ps!=null){
						ps.close();
					}
				} catch (Exception e2) {
					// TODO: handle exception
				}
			}
			
			String STR_FORMAT="dd/MM/yyyy";
			SimpleDateFormat smpFormat=new SimpleDateFormat(STR_FORMAT);
			Calendar c1= Calendar.getInstance();
			System.out.println("today is ="+smpFormat.format(c1.getTime()));
			String todaysDate=smpFormat.format(c1.getTime());
			
			String []tmpArray=futureRetiredDate.split("/");
			String []todayArray=todaysDate.split("/");
			
			String elseRelieveDate="",slipyear="";
			
			int todayMonth=-1,todayYear=-2,relievedMonth=-3,relievedyear=-4;
			try {
				todayMonth=Integer.parseInt(todayArray[1].trim());
				todayYear=Integer.parseInt(todayArray[2].trim());
				
				relievedMonth=Integer.parseInt(tmpArray[1].trim());
				relievedyear=Integer.parseInt(tmpArray[2].trim());
			} catch (Exception e) {
				// TODO: handle exception
			}
			try{  ps=conn1.prepareStatement("select to_char(SLIP_ISSUED_FIN_YEAR) as slip_year from HRM_GPF_LAST_SLIP_ISSUED");
			
            rs=ps.executeQuery();
            if(rs.next())
            {
           	 slipyear=rs.getString("slip_year").substring(5,8);
           	 System.out.println("slipyear------------>"+slipyear);
            }
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");

		    // Get Date 1
		    Date d1 = null;
		    Date d3= null;Date d2= null;
		    String slips="01/04/"+slipyear;
			try {
				d1 = df.parse(slips);//slip
		   d3 = df.parse(relievedDate);//retire
		    // Get Date 2
		    d2 = df.parse(todaysDate);//current
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		   System.out.println("Finn   "+(d1.equals(d3) ||d3.after(d1) &&  d3.before(d2) || d3.equals(d2)));
		    
			//if((todayMonth==relievedMonth) && (todayYear==relievedyear) ){
		   if (d1.equals(d3) ||d3.after(d1) &&  d3.before(d2) || d3.equals(d2) || ( (d2.getMonth())==d3.getMonth() && d2.getYear()==d3.getYear()) ){
				xml+="<firstRelieveStatus>ThisMonthSAN</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+futureRetiredDate+"</firstRelieveDate>";	
			}else{
				xml+="<firstRelieveStatus>NONE</firstRelieveStatus>";
				xml+="<firstRelieveDate>"+relievedDate+"</firstRelieveDate>";	
			}
		}
		return xml;
	}
	public static boolean checkRelieveDateFallsInAfterLastFinancialYear(String relieveDate){
		String []tmpYr=relieveDate.split("/");
		int mnthInt=0;
		int yrInt=0;
		boolean resultStatus=false;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		String currFinYear=GpfAuthMstModel.getCurrentFinanceYear();
		System.out.print(currFinYear);
		int currStartYr=1;
		try {
			currStartYr=Integer.parseInt((currFinYear.split("-"))[0].trim());
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
			if((yrInt>=currStartYr)){
				resultStatus=true;
			}
			else if(yrInt==currStartYr)
			     if(mnthInt>3)
			     {
		                resultStatus=true;
		            }
			
		
		return resultStatus;
	}
	
	public static String xmlLoadListYear(String relvDate){
		String xml="";
		String []tmpYr=relvDate.split("/");
		int mnthInt=0;
		int yrInt=0;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		if((mnthInt==10)||(mnthInt==11)||(mnthInt==12)){
			xml+="<year>"+yrInt+"</year>";
			xml+="<year>"+(yrInt+1)+"</year>";
		}
		else if((mnthInt>=1)||(mnthInt<=9)){
			xml+="<year>"+yrInt+"</year>";
		}
		
		return xml;
	}
	public static String xmlLoadListMonth(String relvDate,String Year){
		String xml="";
		
		String []tmpYr=relvDate.split("/");
		int mnthInt=0;
		int yrInt=0;
		int sentinel=0;
		int currentYear=0;
		
		if(tmpYr.length==3){
			try {
				mnthInt=Integer.parseInt(tmpYr[1].trim());
				yrInt=Integer.parseInt(tmpYr[2].trim());
				currentYear=Integer.parseInt(Year.trim());
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		if((mnthInt==10)||(mnthInt==11)||(mnthInt==12)){
			sentinel=1;
		}
		else if((mnthInt>=1)||(mnthInt<=9)){
			sentinel=2;
		}
		if(sentinel==1){
			if(mnthInt==10){
				if(currentYear==yrInt){
					xml+="<month><monthName>10</monthName><monthValue>"+monthInString(10)+"</monthValue></month>";
					xml+="<month><monthName>11</monthName><monthValue>"+monthInString(11)+"</monthValue></month>";
					xml+="<month><monthName>12</monthName><monthValue>"+monthInString(12)+"</monthValue></month>";
				}
				else {
					xml+="<month><monthName>1</monthName><monthValue>"+monthInString(1)+"</monthValue></month>";
				}
				
				
			}
			if(mnthInt==11){
				if(currentYear==yrInt){
					xml+="<month><monthName>11</monthName><monthValue>"+monthInString(11)+"</monthValue></month>";
					xml+="<month><monthName>12</monthName><monthValue>"+monthInString(12)+"</monthValue></month>";
				}
				else {
					xml+="<month><monthName>1</monthName><monthValue>"+monthInString(1)+"</monthValue></month>";
					xml+="<month><monthName>2</monthName><monthValue>"+monthInString(2)+"</monthValue></month>";
				}
				
				
			}
			if(mnthInt==12){
				if(currentYear==yrInt){
					xml+="<month><monthName>12</monthName><monthValue>"+monthInString(12)+"</monthValue></month>";
				}
				else {
					xml+="<month><monthName>1</monthName><monthValue>"+monthInString(1)+"</monthValue></month>";
					xml+="<month><monthName>2</monthName><monthValue>"+monthInString(2)+"</monthValue></month>";
					xml+="<month><monthName>3</monthName><monthValue>"+monthInString(3)+"</monthValue></month>";
				}

				
			}
			
		}
		else if(sentinel==2){
			xml+="<month><monthName>"+(mnthInt)+"</monthName><monthValue>"+monthInString(mnthInt)+"</monthValue></month>";
			xml+="<month><monthName>"+(mnthInt+1)+"</monthName><monthValue>"+monthInString(mnthInt+1)+"</monthValue></month>";
			xml+="<month><monthName>"+(mnthInt+2)+"</monthName><monthValue>"+monthInString(mnthInt+2)+"</monthValue></month>";
			xml+="<month><monthName>"+(mnthInt+3)+"</monthName><monthValue>"+monthInString(mnthInt+3)+"</monthValue></month>";
			
		}
		System.out.println("xmlLoadListMonth="+xml);
		return xml;
	}
	
	
	private static String monthInString(int mnth){
		String tmp="";
		if(mnth==1){
			tmp="January";
		}
		else if(mnth==2){
			tmp="February";
		}
		else if(mnth==3){
			tmp="March";
		}
		else if(mnth==4){
			tmp="April";
		}
		else if(mnth==5){
			tmp="May";
		}
		else if(mnth==6){
			tmp="June";
		}
		else if(mnth==7){
			tmp="July";
		}
		else if(mnth==8){
			tmp="August";
		}
		else if(mnth==9){
			tmp="September";
		}
		else if(mnth==10){
			tmp="October";
		}
		else if(mnth==11){
			tmp="November";
		}
		else if(mnth==12){
			tmp="December";
		}

		return tmp;
	}
	
	public  static String[] convertDateToMnthAndYr(String fullDate){
		String []arr=new String[2];
		String []tmpArr=fullDate.split("/");
		for (int i = 1; i < tmpArr.length; i++) {
			arr[i-1]=tmpArr[i];
		}			
		return arr;
	}
	public static String convertMnthAndYrToDate(String month,String year){
		int Idate=0;
		int Imonth=0;
		String date="28";
		try {
			Imonth=Integer.parseInt(month.trim());
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
		if(Imonth==1){
			date="31";
		}
		else if(Imonth==2){
			int yr=0;
			try {
				yr=Integer.parseInt(year.trim());
				if(yr%4==0){
					date="29";
				}
				else{
					date="28";
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		else if(Imonth==3){
			date="31";
		}
		else if(Imonth==4){
			date="30";
		}
		else if(Imonth==5){
			date="31";
		}
		else if(Imonth==6){
			date="30";
		}
		else if(Imonth==7){
			date="31";
		}
		else if(Imonth==8){
			date="31";
		}
		else if(Imonth==9){
			date="30";
		}
		else if(Imonth==10){
			date="31";
		}
		else if(Imonth==11){
			date="30";
		}
		else if(Imonth==12){
			date="31";
		}
		
		String fullDate="";			
		fullDate=date+"/"+month+"/"+year;
		
		return fullDate;
	}
	
}
