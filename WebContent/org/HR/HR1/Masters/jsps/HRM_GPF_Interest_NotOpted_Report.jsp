<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="java.util.ArrayList"%>
<%@page import="Servlets.HR.HR1.EmployeeMaster.Model.FileRead_Bean"%><html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

<script type="text/javascript">
	function btnsubmit()
	{
	
	var year=document.gpfInterestNotOptedForm.fin_year.value;
	var cmbReportType=document.gpfInterestNotOptedForm.cmbReportType.value;
	if(year==0)
	{
	alert("Select Financial Year");
	document.gpfInterestNotOptedForm.fin_year.focus;
	return false;
	}
	
	document.gpfInterestNotOptedForm.action="<%=request.getContextPath()%>/HRM_GPF_Interest_not_opted_report?fin_year="+year+"&cmbReportType="+cmbReportType;
	document.gpfInterestNotOptedForm.submit();
	
	}
	</script>
<link href="../../../../../css/Sample3.css" rel="stylesheet"
	media="screen" />


<title>PF INTEREST NOT OPTED
		REPORT</title>
</head>
<body>
<form   name="gpfInterestNotOptedForm">
<%
   ArrayList fin_year_lst=new ArrayList();
     String dateStr="";
  try{
	  FileRead_Bean r=new FileRead_Bean();
	  
	    fin_year_lst=r.getSlipYear_temp();
	   
	  HttpSession session1=request.getSession(false);
	  }
	  catch(Exception e)
	  {
	  }
	  %>
<table cellspacing="2" cellpadding="3" border="1" width="75%"
	align="center">
	<tr>
		<td colspan="2" class="tdH">
		<div align="center"><strong>GPF INTEREST NOT OPTED
		REPORT</strong></div>
		</td>
	</tr>
	<tr class="table">

		<td>
		<div align="left">Financial Year</div>
		</td>
		<td>
		<div align="left"><select name="fin_year" id="fin_year">
			<option value="0">--Select Financial Year--</option>
			<%try
                 {
                 for(int j=0;j<fin_year_lst.size();j++)
              { %>
			<option value="<%=(String)fin_year_lst.get(j)%>"><%=(String)fin_year_lst.get(j)%>
			</option>
			<%  }
                 
  }
catch(Exception e)
{
System.out.println(e);
}

                 
              %>
		</select></div>
		</td>
	</tr>
	 <tr class="table">
                       <td align="left">Report&nbsp;Type</td>
                       <td align="left"><select name="cmbReportType">
                              <option value="PDF" selected="selected">PDF</option>
                              <option value="EXCEL">EXCEL</option>
                            <!--  <option value="TXT">TXT</option>-->
                              <option value="HTML">HTML</option>
                            </select> 
                        </td>
                </tr>      
                <tr class="tdH">
                  <td colspan="2">
                    <div align="center">
                    <!--input type="hidden" id="photoPath" name="photoPath"></input-->
                      <input type="button" id="cmdsubmit" name="Submit"
                             value="Submit" onclick="javascript:btnsubmit()"></input>
                       
                      <input type="reset" value="Clear"></input>
                       
                      <input type="button" value="Exit" onclick="self.close()"></input>
                    </div>
                  </td>
                </tr>
	</table>
	</form>
</body>
</html>
