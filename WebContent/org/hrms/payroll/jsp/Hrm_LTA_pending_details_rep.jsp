<%@page import="antlr.collections.impl.IntRange"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="Servlets.HR.HR1.EmployeeMaster.Model.LoadDriver,java.sql.*,java.io.*,java.util.*" %>
    <%@ page import="Servlets.Security.classes.UserProfile" %>    
     
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title> Employee Retirement Projection Report  </title>
<link href="../../../../../../css/Sample3.css" rel="stylesheet"
          media="screen"/>
<script src="../../../../jquerycalendar/jquery-latest_3.6.0.js"></script>


	     
 	 
	        
	     
	     <script type="text/javascript">
	     	     
	   
	     
	    $(document).ready(function() 
    	{ 
    
         $("#generate_report_Excel1").click(function()
         {
           // alert("hi")
             document.getElementById("output").value='EXCEl';
		     document.Hrm_LTA_pending_details_rep.submit();
         
         });
        
        
        $("#generate_report_PDF1").click(function(){
        
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_pending_details_rep.submit();
     
        });
        
        
         $("#generate_report_Excel").click(function(){
        
        
            document.getElementById("output").value='EXCEl';
		    document.Hrm_LTA_pending_details_rep.submit();
         
         });
        
        
        $("#generate_report_PDF").click(function(){
       
            document.getElementById("output").value='PDF';
		    document.Hrm_LTA_pending_details_rep.submit();
         
        });
        
        
    } 
); 
	     
	     </script>
	    
	     
</head>
<body>
<%

/*int officeid=0;
int process_month=0;
int process_year=0;
int unit=0;*/
int reg_id=0;
//String lta_type="";

String fin_year="";
String sql="";
PreparedStatement ps=null;
Connection connection = null;
ResultSet rs=null;

String acc_name="";

//officeid=Integer.parseInt(request.getParameter("officeid"));
fin_year=request.getParameter("fin_year");
reg_id=Integer.parseInt(request.getParameter("reg_id"));
System.out.println("reg_id"+reg_id);
//unit=Integer.parseInt(request.getParameter("unit"));
//lta_type=request.getParameter("lta_type");
String[] array = fin_year.split("-"); 


int p_yr=Integer.parseInt(array[0]);
int p_yr1= Integer.parseInt(array[1]);





try {

	LoadDriver driver=new LoadDriver();
	connection=driver.getConnection();
} catch (Exception ex) {
    String connectMsg =
        "Could not create the connection" + ex.getMessage() + " " +
        ex.getLocalizedMessage();
    System.out.println(connectMsg);
}

try {
    session = request.getSession(false);
    if (session == null) {
        System.out.println(request.getContextPath() + "/index.jsp");
        response.sendRedirect(request.getContextPath() + "/index.jsp");

    }
    System.out.println(session);

} catch (Exception e) {
    System.out.println("Redirect Error :" + e);
}

// JasperDesign jasperDesign = null;
File reportFile = null;


Map map = null;

try {
    System.out.println("calling Employee Detail servlet");


    /*************************************************************************/
    /*  to get the office level  */
    session = request.getSession(false);
    UserProfile empProfile =
        (UserProfile)session.getAttribute("UserProfile");

    System.out.println("user id::" + empProfile.getEmployeeId());
    int empid = empProfile.getEmployeeId();
    int oid = 0;
    String deptid = "", officelevel = "";

   // PreparedStatement ps = null;
    PreparedStatement ps1 = null;
   }
catch (Exception e) {
    System.out.println("Redirect Error :" + e);
}

String reg_name="";
sql="select office_id,office_name from com_mst_all_offices_view where  office_level_id='RN' and REGION_OFFICE_ID="+reg_id+" order by off_order";
ps=connection.prepareStatement(sql);
rs=ps.executeQuery();
while(rs.next())
{
   reg_name=rs.getString("office_name");
}
 
 %>

<form name="Hrm_LTA_pending_details_rep" method="POST" action="../../../../Hrm_LTA_pending_details_rep">




<input type="hidden" name="output" id="output" value="PDF" />
<input type="hidden" name="fin_year" id="fin_year" value="<%=fin_year %>" />
<input type="hidden" name="reg_id" id="reg_id" value="<%=reg_id %>" />


<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699">Long Term Advance Financial Year <%=fin_year %> <br>Region name: <%=reg_name %>
</td>

<td   width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699" > <img alt="PDF" id="generate_report_PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" class="PDF"  title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" class="EXCEL" style="cursor:pointer" id="generate_report_Excel"  title="Download Excel"></td>
</tr>
</table>
<div id="test"> 
<table id='myTable' style='border:1px solid #0489B1'  border='1' bordercolor='#fffddd'  width="100%">
<tr style="color:#fff" bgcolor="#4D94B8" align="center" >
<td width="5%">Sl.No</td><td width="5%"> Office Id</td>
<td width="30%"> Office Name</td>
<td width="30%">Pending Months </td>


</tr>
<%
int i=0;
 String off_name="";
	
	String tot_off_id="";
	sql="select office_id,office_name from com_mst_all_offices_view where region_office_id="+reg_id+" order by off_order";
	ps=connection.prepareStatement(sql);
	rs=ps.executeQuery();
	while(rs.next())
	{
	    tot_off_id=tot_off_id+rs.getString("office_id")+",";
	}
	tot_off_id=tot_off_id.substring(0, tot_off_id.length()-1);
	//System.out.print("tot_off_id->"+tot_off_id);
	%>
	<%
	
/* 	String sqls="SELECT Y.office_name, " +
			"  ACCOUNTING_FOR_OFFICE_ID, " +
			"  pending_MONTH " +
			"FROM " +
			"  (SELECT office_name, " +
			"    c.ACCOUNTING_FOR_OFFICE_ID, " +
			"    pending_MONTH " +
			"  FROM " +
			"    (SELECT ACCOUNTING_FOR_OFFICE_ID, " +
			"      ltrim ( extract( xmlagg( xmlelement( \"V\", ',' " +
			"      || month_desc ) " +
			"    ORDER BY sno),'/V/text()'),',' ) AS pending_MONTH " +
			"    FROM " +
			"      (SELECT * " +
			"      FROM " +
			"        (SELECT * " +
			"        FROM ( " +
			" SELECT * " +
			" FROM " +
			"  (SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
			"    "+p_yr+"                               AS process_year, " +
			"    OFFICE_ID                          AS ACCOUNTING_FOR_OFFICE_ID " +
			"  FROM MST_MONTH, " +
			"    COM_MST_OFFICES " +
			"  WHERE OFFICE_STATUS_ID='CR' " +
			"  AND office_id        IN " +
			"    (SELECT ACCOUNTING_FOR_OFFICE_ID AS OFFICE_ID " +
			"    FROM FAS_MST_ACCT_UNIT_OFFICES " +
			"    WHERE extract (YEAR FROM DATE_EFFECTIVE_FROM)<="+p_yr+" " +
			"    AND extract (MONTH FROM DATE_EFFECTIVE_FROM) =12 " +
			"    ) " +
			"  UNION " +
			"  SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
			"    "+p_yr1+"                              AS process_year, " +
			"    OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
			"  FROM MST_MONTH, " +
			"    COM_MST_OFFICES " +
			"  WHERE OFFICE_STATUS_ID='CR' " +
			"  AND office_id        IN " +
			"    (SELECT ACCOUNTING_FOR_OFFICE_ID AS OFFICE_ID " +
			"    FROM FAS_MST_ACCT_UNIT_OFFICES " +
			"    WHERE extract (YEAR FROM DATE_EFFECTIVE_FROM)<= "+p_yr1+"      " +
			"    AND extract (MONTH FROM DATE_EFFECTIVE_FROM) <=4 " +
			"    ) " +
			"  )" +
			"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
			"          AND month_list BETWEEN 4 AND 12) " +
			"          OR (PROCESS_YEAR= "+p_yr1+"   " +
			"          AND month_list BETWEEN 1 AND 3)) " +
			"          ) " +
			"        MINUS " +
			"          (SELECT month_list, " +
			"            process_year, " +
			"            ACCOUNTING_FOR_OFFICE_ID " +
			"          FROM " +
			"            ( SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
			"               "+p_yr+"                                  AS process_year, " +
			"              OFFICE_ID                           AS ACCOUNTING_FOR_OFFICE_ID " +
			"            FROM MST_MONTH, " +
			"              COM_MST_OFFICES " +
			"            WHERE OFFICE_STATUS_ID='CR' " +
			"            UNION " +
			"            SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
			"               "+p_yr1+"                                AS process_year, " +
			"              OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
			"            FROM MST_MONTH, " +
			"              COM_MST_OFFICES " +
			"            WHERE OFFICE_STATUS_ID='CR' " +
			"            ) " +
			"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
			"          AND month_list BETWEEN 4 AND 12) " +
			"          OR (PROCESS_YEAR= "+p_yr1+"   " +
			"          AND month_list BETWEEN 1 AND 3)) " +
			"          MINUS " +
			"          SELECT DISTINCT cashbook_month, " +
			"            cashbook_year, " +
			"            OFFICE_ID " +
			"          FROM " +
			"            (SELECT cashbook_month, " +
			"              cashbook_year, " +
			"              ACCOUNTING_UNIT_ID " +
			"            FROM fas_trial_balance " +
			"            WHERE ACCOUNT_HEAD_CODE IN(830601, 120401, 830604, 120404, 830602, 120402) " +
			"            AND ((CASHBOOK_YEAR      = "+p_yr+"   " +
			"            AND CASHBOOK_MONTH BETWEEN 4 AND 12) " +
			"            OR (CASHBOOK_YEAR= "+p_yr1+"   " +
			"            AND CASHBOOK_MONTH BETWEEN 1 AND 3)) " +
			"            AND Current_Month_Credit <>0 " +
			"            )A " +
			"          LEFT OUTER JOIN " +
			"            (SELECT ACCOUNTING_UNIT_ID ACC_UNIT_ID, " +
			"              ACCOUNTING_FOR_OFFICE_ID AS OFFICE_ID " +
			"            FROM FAS_MST_ACCT_UNIT_OFFICES " +
			"            )B " +
			"          ON B.ACC_UNIT_ID=A.ACCOUNTING_UNIT_ID " +
			"          UNION " +
			"          SELECT DISTINCT PROCESS_MONTH AS MONTH_ID, " +
			"            PROCESS_YEAR, " +
			"            ACCOUNTING_FOR_OFFICE_ID " +
			"          FROM HRM_LTA_RECOVERY_TRN " +
			"          WHERE ((PROCESS_YEAR = "+p_yr+"   " +
			"          AND PROCESS_MONTH BETWEEN 4 AND 12) " +
			"          OR (PROCESS_YEAR= "+p_yr1+"   " +
			"          AND PROCESS_MONTH BETWEEN 1 AND 3)) " +
			"          AND ACCOUNTING_FOR_OFFICE_ID IN " +
			"            (SELECT office_id " +
			"            FROM COM_MST_ALL_OFFICES_VIEW " +
			"            WHERE REGION_OFFICE_ID   ="+reg_id+" " +
			"            AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
			"            ) " +
				" UNION " +
				" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
				"  AC_YEAR, " +
				"  ACCOUNTING_FOR_OFFICE_ID " +
				" FROM HRM_LTA_RECOVERY_OTHERS " +
				" WHERE ((AC_YEAR = "+p_yr+"   " +
				" AND AC_MONTH BETWEEN 4 AND 12) " +
				" OR (AC_YEAR = "+p_yr1+"   " +
				" AND AC_MONTH BETWEEN 1 AND 3)) " +
				" AND ACCOUNTING_FOR_OFFICE_ID IN " +
				"  (SELECT office_id " +
				"  FROM COM_MST_ALL_OFFICES_VIEW " +
				"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
				"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
				"  )" +
				 " UNION " +
				" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
				"  AC_YEAR, " +
				"  ACCOUNTING_FOR_OFFICE_ID " +
				" FROM HRM_LTA_JOURNAL_TRN " +
				" WHERE ((AC_YEAR =  "+p_yr+"   " +
				" AND AC_MONTH BETWEEN 4 AND 12) " +
				" OR (AC_YEAR = "+p_yr1+"   " +
				" AND AC_MONTH BETWEEN 1 AND 3)) " +
				" AND ACCOUNTING_FOR_OFFICE_ID IN " +
				"  (SELECT office_id " +
				"  FROM COM_MST_ALL_OFFICES_VIEW " +
				"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
				"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
				"  )" +
				"          ) " +
				"        ) " +
			"      WHERE ((PROCESS_YEAR= "+p_yr+"   " +
			"      AND month_list BETWEEN 4 AND 12 ) " +
			"      OR (PROCESS_YEAR= "+p_yr1+"   " +
			"      AND month_list BETWEEN 1 AND 3)) " +
			"      AND ACCOUNTING_FOR_OFFICE_ID IN " +
			"        (SELECT office_id " +
			"        FROM COM_MST_ALL_OFFICES_VIEW " +
			"        WHERE REGION_OFFICE_ID   ="+reg_id+" " +
			"        AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
			"        ) " +
			"      AND ( ( PROCESS_YEAR< " +
			"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
			"        )) " +
			"      OR ( month_list<= " +
			"        (SELECT EXTRACT (MONTH FROM SYSDATE) FROM DUAL " +
			"        ) " +
			"      AND PROCESS_YEAR= " +
			"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
			"        ))) " +
			"      ) a " +
			"    LEFT OUTER JOIN " +
			"      (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
			"      )b " +
			"    ON a.month_list=b.MONTH_ID " +
			"    GROUP BY ACCOUNTING_FOR_OFFICE_ID " +
			"    )C " +
			"  LEFT OUTER JOIN " +
			"    (SELECT office_id,office_name FROM com_mst_offices " +
			"    )D " +
			"  ON C.ACCOUNTING_FOR_OFFICE_ID=d.office_id " +
			"  )Y " +
			"LEFT OUTER JOIN " +
			"  (SELECT OFFICE_ID,OFFICE_NAME,OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
			"  )Z " +
			"ON Y.ACCOUNTING_FOR_OFFICE_ID=Z.OFFICE_ID " +
			"ORDER BY OFF_ORDER"; */
			String sqls="SELECT Y.office_name, " +
					"  ACCOUNTING_FOR_OFFICE_ID, " +
					"  pending_MONTH " +
					"FROM " +
					"  (SELECT office_name, " +
					"    c.ACCOUNTING_FOR_OFFICE_ID, " +
					"    pending_MONTH " +
					"  FROM " +
					"    (SELECT ACCOUNTING_FOR_OFFICE_ID, " +
					"      ltrim ( extract( xmlagg( xmlelement( \"V\", ',' " +
					"      || month_desc ) " +
					"    ORDER BY sno),'/V/text()'),',' ) AS pending_MONTH " +
					"    FROM " +
					"      (SELECT * " +
					"      FROM " +
					"        (SELECT * " +
					"        FROM " +
					"          (SELECT * " +
					"          FROM " +
					"            ( SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
					"              "+p_yr+"                                AS process_year, " +
					"              OFFICE_ID                           AS ACCOUNTING_FOR_OFFICE_ID " +
					"            FROM MST_MONTH, " +
					"              COM_MST_OFFICES " +
					"            WHERE OFFICE_STATUS_ID='CR' " +
					"            UNION " +
					"            SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
					"              "+p_yr1+"                         AS process_year, " +
					"              OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
					"            FROM MST_MONTH, " +
					"              COM_MST_OFFICES " +
					"            WHERE OFFICE_STATUS_ID='CR' " +
					"            ) " +
					"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
					"          AND month_list BETWEEN 4 AND 12) " +
					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
					"          AND month_list BETWEEN 1 AND 3)) " +
					"          ) " +
					"        MINUS " +
					"          (SELECT month_list, " +
					"            process_year, " +
					"            ACCOUNTING_FOR_OFFICE_ID " +
					"          FROM " +
					"            ( SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
					"               "+p_yr+"                                  AS process_year, " +
					"              OFFICE_ID                           AS ACCOUNTING_FOR_OFFICE_ID " +
					"            FROM MST_MONTH, " +
					"              COM_MST_OFFICES " +
					"            WHERE OFFICE_STATUS_ID='CR' " +
					"            UNION " +
					"            SELECT DISTINCT TO_NUMBER(MONTH_ID) AS month_list, " +
					"               "+p_yr1+"                                AS process_year, " +
					"              OFFICE_ID                         AS ACCOUNTING_FOR_OFFICE_ID " +
					"            FROM MST_MONTH, " +
					"              COM_MST_OFFICES " +
					"            WHERE OFFICE_STATUS_ID='CR' " +
					"            ) " +
					"          WHERE ((PROCESS_YEAR= "+p_yr+"   " +
					"          AND month_list BETWEEN 4 AND 12) " +
					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
					"          AND month_list BETWEEN 1 AND 3)) " +
					"          MINUS " +
					"          SELECT DISTINCT cashbook_month, " +
					"            cashbook_year, " +
					"            OFFICE_ID " +
					"          FROM " +
					"            (SELECT cashbook_month, " +
					"              cashbook_year, " +
					"              ACCOUNTING_UNIT_ID " +
					"            FROM fas_trial_balance " +
					"            WHERE ACCOUNT_HEAD_CODE IN(830601, 120401, 830604, 120404, 830602, 120402) " +
					"            AND ((CASHBOOK_YEAR      = "+p_yr+"   " +
					"            AND CASHBOOK_MONTH BETWEEN 4 AND 12) " +
					"            OR (CASHBOOK_YEAR= "+p_yr1+"   " +
					"            AND CASHBOOK_MONTH BETWEEN 1 AND 3)) " +
					"            AND Current_Month_Credit <>0 " +
					"            )A " +
					"          LEFT OUTER JOIN " +
					"            (SELECT ACCOUNTING_UNIT_ID ACC_UNIT_ID, " +
					"              ACCOUNTING_FOR_OFFICE_ID AS OFFICE_ID " +
					"            FROM FAS_MST_ACCT_UNIT_OFFICES " +
					"            )B " +
					"          ON B.ACC_UNIT_ID=A.ACCOUNTING_UNIT_ID " +
					"          UNION " +
					"          SELECT DISTINCT PROCESS_MONTH AS MONTH_ID, " +
					"            PROCESS_YEAR, " +
					"            ACCOUNTING_FOR_OFFICE_ID " +
					"          FROM HRM_LTA_RECOVERY_TRN " +
					"          WHERE ((PROCESS_YEAR = "+p_yr+"   " +
					"          AND PROCESS_MONTH BETWEEN 4 AND 12) " +
					"          OR (PROCESS_YEAR= "+p_yr1+"   " +
					"          AND PROCESS_MONTH BETWEEN 1 AND 3)) " +
					"          AND ACCOUNTING_FOR_OFFICE_ID IN " +
					"            (SELECT office_id " +
					"            FROM COM_MST_ALL_OFFICES_VIEW " +
					"            WHERE REGION_OFFICE_ID   ="+reg_id+" " +
					"            AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
					"            ) " +
					" UNION " +
					" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
					"  AC_YEAR, " +
					"  ACCOUNTING_FOR_OFFICE_ID " +
					" FROM HRM_LTA_RECOVERY_OTHERS " +
					" WHERE ((AC_YEAR = "+p_yr+"   " +
					" AND AC_MONTH BETWEEN 4 AND 12) " +
					" OR (AC_YEAR ="+p_yr1+"   " +
					" AND AC_MONTH BETWEEN 1 AND 3)) " +
					" AND ACCOUNTING_FOR_OFFICE_ID IN " +
					"  (SELECT office_id " +
					"  FROM COM_MST_ALL_OFFICES_VIEW " +
					"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
					"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
					"  )" +		
					" UNION " +
					" SELECT DISTINCT AC_MONTH AS MONTH_ID, " +
					"  AC_YEAR, " +
					"  ACCOUNTING_FOR_OFFICE_ID " +
					" FROM HRM_LTA_JOURNAL_TRN " +
					" WHERE ((AC_YEAR =  "+p_yr+"   " +
					" AND AC_MONTH BETWEEN 4 AND 12) " +
					" OR (AC_YEAR = "+p_yr1+"   " +
					" AND AC_MONTH BETWEEN 1 AND 3)) " +
					" AND ACCOUNTING_FOR_OFFICE_ID IN " +
					"  (SELECT office_id " +
					"  FROM COM_MST_ALL_OFFICES_VIEW " +
					"  WHERE REGION_OFFICE_ID    ="+reg_id+" " +
					"  AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
					"  )" +
					"          ) " +
					"        ) " +
					"      WHERE ((PROCESS_YEAR= "+p_yr+"   " +
					"      AND month_list BETWEEN 4 AND 12 ) " +
					"      OR (PROCESS_YEAR= "+p_yr1+"   " +
					"      AND month_list BETWEEN 1 AND 3)) " +
					"      AND ACCOUNTING_FOR_OFFICE_ID IN " +
					"        (SELECT office_id " +
					"        FROM COM_MST_ALL_OFFICES_VIEW " +
					"        WHERE REGION_OFFICE_ID   ="+reg_id+" " +
					"        AND OFFICE_LEVEL_ID NOT IN('SD','LB','AW') " +
					"        ) " +
					"      AND ( ( PROCESS_YEAR< " +
					"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
					"        )) " +
					"      OR ( month_list<= " +
					"        (SELECT EXTRACT (MONTH FROM SYSDATE) FROM DUAL " +
					"        ) " +
					"      AND PROCESS_YEAR= " +
					"        (SELECT EXTRACT (YEAR FROM SYSDATE ) FROM DUAL " +
					"        ))) " +
					"      ) a " +
					"    LEFT OUTER JOIN " +
					"      (SELECT MONTH_ID,MONTH_DESC,SNO FROM MST_MONTH ORDER BY SNO " +
					"      )b " +
					"    ON a.month_list=b.MONTH_ID " +
					"    GROUP BY ACCOUNTING_FOR_OFFICE_ID " +
					"    )C " +
					"  LEFT OUTER JOIN " +
					"    (SELECT office_id,office_name FROM com_mst_offices " +
					"    )D " +
					"  ON C.ACCOUNTING_FOR_OFFICE_ID=d.office_id " +
					"  )Y " +
					"LEFT OUTER JOIN " +
					"  (SELECT OFFICE_ID,OFFICE_NAME,OFF_ORDER FROM COM_MST_ALL_OFFICES_VIEW " +
					"  )Z " +
					"ON Y.ACCOUNTING_FOR_OFFICE_ID=Z.OFFICE_ID " +
					"ORDER BY OFF_ORDER";

			System.out.print("sql------>"+sqls);
			
			  ps=connection.prepareStatement(sqls);
	          rs=ps.executeQuery();
	         while(rs.next())
	         {
			     i++;
			    int ac_id=rs.getInt("ACCOUNTING_FOR_OFFICE_ID");
			     off_name=rs.getString("office_name");
			     String mth_list=rs.getString("pending_MONTH");
			     
			     out.print("<tr><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+i+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='center'>"+ac_id+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+off_name+"</td><td style ='color: blue;padding-left:5px;font-size:14px;height:60px' align='left'>"+mth_list+"</td></tr>");
			     
			  }
	
	
 %>

</table>
</div>
<table width="100%" style="border:1px solid #0489B1" >
<tr style="height:30px" >

<td width="30%" align="right" style="color: #fff;padding-left:5px;" bgcolor="#006699"><img alt="Back" src="back.png" width="30" height="30" style="cursor:pointer" onclick="window.history.go(-1)"  title="Go Back" > &nbsp; &nbsp; <img alt="Back" src="close.png" width="30" height="30" style="cursor:pointer" onclick="self.close()" title="Close" ></td>
<td width="40%" align="center" style="color: #fff;padding-left:5px;" bgcolor="#006699"  > </td>
<td width="30%" align="left" style="color: #fff;padding-left:5px;" bgcolor="#006699"> <img alt="PDF" src="pdf.png" width="30" height="30" style="cursor:pointer" id="generate_report_PDF1" onclick="download('PDF')" title="Download PDF"> &nbsp; &nbsp; <img alt="Excel" width="30" height="30" src="excel.png" style="cursor:pointer" id="generate_report_Excel1"  title="Download Excel"></td>

</tr>

</table>


</form>
</body>
</html>