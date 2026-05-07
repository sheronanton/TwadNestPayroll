var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var winemp = null;
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;
var maxdays=0;
var pre_max=0;
var winAccHeadCode;
function getTransport() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;
}
function doFunction(Command,param){	
	if(param.length<4){
		alert("Wrong office id");
		return;
	}	
	if(Command=="office"){		
	            var oid=param;	            
	            var url="../../../../Create_Transfer_OrderServ?Command=office&oid="+oid;
	            //alert(url);
	            var req=getTransport();
	            req.open("GET",url,true); 
	            req.onreadystatechange=function(){
	            	if(req.readyState==4){
	                  if(req.status==200){	            	
	            	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	            	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;	            	  
	            	  if(flag=="success"){	            		  
	            		  document.getElementById("officename").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
	            		  return true;
	            	  }else{
	            	     alert("Office Id '"+oid+"' doesn't Exists");
	            	     document.getElementById("last_office").value="";
	            	     document.getElementById("officename").value="";
	            	     return false;

	            	  }
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }
}
function servicepopupSR() {

    if (winemp && winemp.open && !winemp.closed) {
        winemp.resizeTo(500, 600);
        winemp.moveTo(200, 200);
        winemp.focus();
        return;
    }

    winemp = window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250, 250);
    winemp.focus();
    document.suspension.eid.focus();

}
function jobpopup(){
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed){
    	winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250); 
       winAccHeadCode.focus();
    }else{
    	winAccHeadCode=null;
    }        
    winAccHeadCode= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP_TRN.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winAccHeadCode.moveTo(250,250);  
    winAccHeadCode.focus();
    
}
function AccHeadpopup()
{
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed)
    {
       winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250);
       winAccHeadCode.focus();
    }
    else
    {
        winAccHeadCode=null;
    }
       
    winAccHeadCode= window.open("../../../../org/hrms/payroll/jsp/Acc_Head_Dir_List_InUse.jsp","AccountHeadSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winAccHeadCode.moveTo(250,250); 
    winAccHeadCode.focus();
   
}
function numbersonly1(e, t) {

	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;

	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}	
}
function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
	//callServer('Get', 'null');
}
function doParentJob(jobid,deptid){
    document.getElementById('last_office').value=jobid;
    doFunction('office',jobid);    
}
checkEmployees=function(){
	var req = getTransport();
	if (req == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var accountId= document.getElementById("accountUnit").value;
	var accountingOffice = document.getElementById("accountingOffice").value;
	var billGroups= document.getElementById("billGroups").value;
	var employeeId=document.getElementById("eid").value;
	if(accountId=="select"||accountingOffice=="select"||billGroups=="select"){
		document.getElementById("eid").value="";
		document.getElementById("ename").value="";
		document.getElementById("edesg").value="";
		alert("please check Accounting details and Salary bill details");
	}else{
		var urlhh = "../../../../HRM_Suspension?command=checkEmploy&accountId="+accountId+"&accountingOffice="+accountingOffice+"&billGroups="+billGroups+"&employeeId="+employeeId;
		req.open("GET", urlhh, true);
		req.onreadystatechange = function() {
			getReqId(req);
		};
			
			req.send(null);
	}
};
getAccountingOffice = function() {	
	document.getElementById('accountingOffice').selectedIndex=0;
	document.getElementById('accountingOffice').length=1;	
	document.getElementById('billGroups').selectedIndex=0;
	document.getElementById('billGroups').length=1;
	document.getElementById('suspensionReportId').selectedIndex=0;
	document.getElementById('suspensionReportId').length=1;
	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var offid = document.getElementById("offid").value;
	var accountId= document.getElementById("accountUnit").value;	
	if ((offid == "")||(accountId=="select")) {
		alert("please check office id and account unit");
	}else{		
		var req=getTransport();
		var urlhh = "../../../../HRM_Suspension?command=accoffid&accountId="+accountId;
		req.open("GET", urlhh, true);
		req.onreadystatechange = function() {
			getReqId(req);
		};		
		req.send(null);
	}

};
listUser=function(){
	var accountUnit=document.getElementById('accountUnit').value;
	var accountOff=document.getElementById('accountingOffice').value;
	var paybill=document.getElementById('billGroups').value;
	if(accountUnit=="select" && accountOff=="select" && paybill=="select"){
		alert("please check account unit, account unit and pay bill");
	}else{
		var req = getTransport();
		var urlhh = "../../../../HRM_Suspension?command=listUser&accountUnit="+accountUnit+"&accountOff="+accountOff+"&paybill="+paybill;
		req.open("GET", urlhh, true);
		req.onreadystatechange = function() {
			getReqId(req);
		};	
		req.send(null);
	}
	
};
getSuspensionId=function(){
	var employeeId=document.getElementById('eid').value;
	var req = getTransport();
	var urlhh = "../../../../HRM_Suspension?command=suspension&employeeId="+employeeId;
	req.open("GET", urlhh, true);
	req.onreadystatechange = function() {
		getReqId(req);
	};
	
	req.send(null);
};
suspensionDetails=function(){
	var suspensionId=document.getElementById('suspensionReportId').value;
	var req = getTransport();
	var urlhh = "../../../../HRM_Suspension?command=suspensionDetails&suspensionId="+suspensionId;
	req.open("GET", urlhh, true);
	req.onreadystatechange = function() {
		getReqId(req);
	};
	
	req.send(null);
};
function getReqId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			var responsee = req.responseXML.getElementsByTagName("response")[0];
			var command=responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;			
				if(command=="account"){
					var selectdiv=document.getElementById('accountingOffice');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					if (flag == "nodata"){
						alert("Sorry! Accounting office is Not Found for this Accounting unit ");
						selectdiv.selectedIndex=0;
						selectdiv.length=1;
					}else if(flag == "success"){
						var len=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID").length;						
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID")[i].firstChild.nodeValue;
						}
					}
				}else if(command=="paybill"){
					var selectdiv=document.getElementById('billGroups');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					selectdiv.appendChild(listOpt);
					if (flag == "nodata"){
						alert("Sorry! Pay bill is Not Found for this Accounting office");
						selectdiv.selectedIndex=0;
						selectdiv.length=1;						
					}else if(flag == "success"){
						var len=responsee.getElementsByTagName("pay_bill_group_id").length;						
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("pay_bill_group_desc")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("pay_bill_group_id")[i].firstChild.nodeValue;
						}
					}
				}else if(command=="empdetail"){
					if (flag == "nodata"){
						alert("Sorry! Employee is Not Found for this Pay bill ");
						document.getElementById('ename').value="";
						document.getElementById('edesg').value="";
					}else if(flag == "success"){
						document.getElementById('ename').value=responsee.getElementsByTagName("EMPLOYEE_NAME")[0].firstChild.nodeValue;
						document.getElementById('edesg').value=responsee.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
					}
				}else if(command=="listuser"){
					var selectdiv=document.getElementById('eid');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					if(flag=="nodata"){
						alert("Sorry! Employee is Not Found for this Pay bill ");
						document.getElementById('ename').value="";
						document.getElementById('edesg').value="";
					}else if(flag=="success"){
						var len=responsee.getElementsByTagName("EMPLOYEE_ID").length;
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("EMPLOYEE_NAME")[i].firstChild.nodeValue+" "+responsee.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
						}
					}
				}else if(command=="suspension"){
					document.getElementById('edesg').value=responsee.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
					var selectdiv=document.getElementById('suspensionReportId');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					if(flag=="nodata"){
						alert("Sorry! Suspension is Not Found for this Employee ");
					}else if(flag=="success"){						
						var len=responsee.getElementsByTagName("SUSPEND_REPORT_ID").length;
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("SUSPEND_REPORT_ID")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("SUSPEND_REPORT_ID")[i].firstChild.nodeValue;
						}
					}
				}else if(command=="suspensiondetail"){
					if(flag=="nodata"){
						alert("Sorry! Suspension detail is Not Found for this Employee ");
					}else if(flag=="success"){
						var REMARKS=responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
						REMARKS=REMARKS.trim();
						if(REMARKS==null ||REMARKS=='null')
							 REMARKS='';
						document.getElementById('fromdathidd').value=responsee.getElementsByTagName("SUSPENDED_FROM_DATE")[0].firstChild.nodeValue;
						document.getElementById('suspen_date').value=responsee.getElementsByTagName("SUSPENDED_TO_DATE")[0].firstChild.nodeValue;
						document.getElementById('last_office').value=responsee.getElementsByTagName("LAST_WORKING_OFFICE_ID")[0].firstChild.nodeValue;
						document.getElementById('auth_name').value=responsee.getElementsByTagName("REPORTING_AUTH_NAME")[0].firstChild.nodeValue;
						document.getElementById('auth_desig').value=responsee.getElementsByTagName("REPORTING_AUTH_DESIG")[0].firstChild.nodeValue;						
						if(responsee.getElementsByTagName("SUBSISTENCE_ALLOWANCE")[0].firstChild.nodeValue==50){
							document.suspension.subAllow[0].checked=true;
						}else{
							document.suspension.subAllow[1].checked=true;
						}
						document.getElementById('rep_date').value=responsee.getElementsByTagName("REPORT_DATE")[0].firstChild.nodeValue;
						document.getElementById('remarks').value=REMARKS;
					}
					
				}
			
		}
	}
}

function getPaybillgroup(){		
	document.getElementById('billGroups').selectedIndex=0;
	document.getElementById('billGroups').length=1;
	document.getElementById('suspensionReportId').selectedIndex=0;
	document.getElementById('suspensionReportId').length=1;
	var accountingOffice = document.getElementById("accountingOffice").value;	
	url="../../../../HRM_Suspension?command=paybill&accountingOffice="+accountingOffice;
	 var req=getTransport();
	 req.open("GET",url,true);        
	 req.onreadystatechange=function(){
		 getReqId(req);
	 };   
	 req.send(null);
}
function clearAll() {
	document.getElementById('eid').value ="";	
	document.getElementById('edesg').value ="";	
	document.getElementById('accountUnit').selectedIndex=0;
	document.getElementById('accountingOffice').selectedIndex=0;
	document.getElementById('accountingOffice').length=1;	
	document.getElementById('billGroups').selectedIndex=0;
	document.getElementById('billGroups').length=1;
	document.getElementById('suspensionReportId').selectedIndex=0;
	document.getElementById('suspensionReportId').length=1;
	document.suspension.edesg.value ="";
	document.suspension.fromdathidd.value ="";	
	document.suspension.suspen_date.value ="";
	document.suspension.last_office.value="";
	document.suspension.auth_name.value ="";		
	document.suspension.auth_desig.value ="";	
	document.suspension.subAllow[0].checked=true;
	document.suspension.subAllow[1].checked=false;
	document.suspension.rep_date.value ="";
	document.suspension.remarks.value ="";

}
function checkNull() {

	if (document.suspension.accountUnit.value=="select") {
		alert("Select Account unit Id");
		return false;
	}
	if(document.suspension.accountingOffice.value=="select"){
		alert("Select Account office");
		return false;
	}
	if (document.suspension.billGroups.value=="select") {
		alert("Select Pay bill ");
		return false;
	}	
	/*if(document.suspension.leave_purp.value=="select"){
		alert("Select The Leave Type");
		return false;
	}*/
	if (document.suspension.eid.value=="") {
		alert("Enter Employee Id ");
		return false;
	}	
	if (document.suspension.fromdathidd.value=="") {
		alert("Select Suspended from date");
		return false;
	}
	if (document.suspension.suspen_date.value=="") {
		alert("Select Suspended To date");
		return false;
	}
	return true;

}
/*function datcheck(){
	var ret=false;
	if (document.suspension.appldate.value!="") {		
		if(checkfromdt(document.suspension.appldate)==true){
			ret=true;
			return checkdt(document.suspension.appldate);
		}
		if(checkfromdt(document.suspension.appldate)==false){			
			ret=false;
		}
	}	
	return ret;
}*/
function datcheck1(){
	var ret=false;
	if(document.suspension.fromdathidd.value!=""){		
		if(mycheckcurdt(document.suspension.fromdathidd)==true){
			ret=true;
			return mycheckdt(document.suspension.fromdathidd);
		}
		if(mycheckcurdt(document.suspension.fromdathidd)==false){			
			ret=false;
		}
	}
	return ret;
}

function callServer(command, param) {

	var offid1 = document.suspension.offid.value;
	var eid1 = document.suspension.eid.value;	
	var desg = document.suspension.edesg.value;
	var accountUnit = document.suspension.accountUnit.value;
	var accountingOffice = document.suspension.accountingOffice.value;	
	var billGroups = document.suspension.billGroups.value;
	var suspensionReportId = document.suspension.suspensionReportId.value;
	var suspension_date = document.suspension.fromdathidd.value;
	var todate = document.suspension.suspen_date.value;
	var last_office = document.suspension.last_office.value;
	var auth_name = document.suspension.auth_name.value;
	var auth_desig = document.suspension.auth_desig.value;
	var subAllow = "";
	var rep_date = document.suspension.rep_date.value;
	var remarks = document.suspension.remarks.value;	
	for (var i=0; i < document.suspension.subAllow.length; i++){
	   if (document.suspension.subAllow[i].checked){
		   subAllow = document.suspension.subAllow[i].value;
	      }
	   }		
	if (command == "Add") {
		var flag = checkNull();
		//var flag2 = datcheck();
		var flag3 = datcheck1();		
		if ((flag)&&(flag3)) {
		//if(flag){
			url = "../../../../HRM_Suspension?command=Add" + "&employId="
				+ eid1 + "&officeId=" + offid1 + "&accountUnit=" + accountUnit 
				+ "&accountingOffice=" + accountingOffice + "&billGroups=" + billGroups
				+ "&suspension_date=" + suspension_date+"&last_office="+last_office
				+ "&todate=" + todate+ "&auth_name=" +auth_name+"&auth_desig="+auth_desig
				+"&rep_date="+rep_date+"&subAllow="+subAllow+"&remarks="+remarks;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);			
		}
		

	}else if(command == "Update"){
		var flag = checkNull();
		var flag3 = datcheck1();		
		if ((flag)&&(flag3)) {
			var suspensionId=document.getElementById('suspensionReportId').value;
			url = "../../../../HRM_Suspension?command=Update" + "&employId="
				+ eid1 + "&officeId=" + offid1 + "&accountUnit=" + accountUnit 
				+ "&accountingOffice=" + accountingOffice + "&billGroups=" + billGroups
				+ "&suspension_date=" + suspension_date+"&last_office="+last_office
				+ "&todate=" + todate+ "&auth_name=" +auth_name+"&auth_desig="+auth_desig
				+"&rep_date="+rep_date+"&subAllow="+subAllow+"&remarks="+remarks
				+"&suspensionId="+suspensionId;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	}else if(command=="Delete"){
		var suspensionId=document.getElementById('suspensionReportId').value;
		url = "../../../../HRM_Suspension?command=Delete&suspensionId="+suspensionId;	
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
		processResponse(req);
		};
		req.send(null);
	}else if(command == "Validate"){
		var flag = checkNull();
		var flag3 = datcheck1();		
		if ((flag)&&(flag3)) {
			var suspensionId=document.getElementById('suspensionReportId').value;
			url = "../../../../HRM_Suspension?command=Validate" + "&employId="
				+ eid1 + "&officeId=" + offid1 + "&accountUnit=" + accountUnit 
				+ "&accountingOffice=" + accountingOffice + "&billGroups=" + billGroups
				+ "&suspension_date=" + suspension_date+"&last_office="+last_office
				+ "&todate=" + todate+ "&auth_name=" +auth_name+"&auth_desig="+auth_desig
				+"&rep_date="+rep_date+"&subAllow="+subAllow+"&remarks="+remarks
				+"&suspensionId="+suspensionId;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	}
}
function Exit() {
	self.close();
}

function processResponse(req) {

	if (req.readyState == 4) {

		if (req.status == 200) {
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add") {
			alert("Records Added Successfully");
			document.getElementById('eid').value="";
			document.getElementById('ename').value="";
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded") {
			alert("Suspension status is open");
			document.getElementById('eid').value="";
			document.getElementById('ename').value="";
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="update") {
			alert("Records Updated Successfully");
			document.getElementById('eid').selectedIndex=0;
			document.getElementById('eid').length=1;
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="delete") {
			alert("Records Deleted Successfully");
			document.getElementById('eid').selectedIndex=0;
			document.getElementById('eid').length=1;
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate") {
			alert("Records Validated Successfully");
			document.getElementById('eid').selectedIndex=0;
			document.getElementById('eid').length=1;
			clearAll();
			return;
		}
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="remainDays"){
			maxdays=response.getElementsByTagName("remainingDays")[0].firstChild.nodeValue;
			pre_max=response.getElementsByTagName("maxDays")[0].firstChild.nodeValue;
			changeToDate(maxdays,pre_max);
			return;
		}
	}else{
		alert("Process failure");
	}

}
function noEnter(e)
{
  
   isIE=document.all? 1:0;
      
   keyEntry = !isIE? e.which:event.keyCode;
                 
   if(keyEntry=='38')
   {
     return false;
   }
}
function totaldaysRemain(){
	var employeeId=document.getElementById('eid').value;
	var leaveType=document.getElementById('leave_purp').value;
	if(leaveType=="select"){
		alert("please select leave type");
	}else{
		var url="../../../../Leave_extension?command=dayscount&employeeId="+employeeId+"&leaveType="+leaveType;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	
}
function changeToDate(maxday,pre_max){	
	var sp=new Array();
	var month=0,day=0,year=0;
	var num=document.getElementById('no_of_days').value;
	num=parseInt(num);	
	var dat=document.getElementById('extendFromdate').value;
	if(isNaN(num)||(num<=0)||(num=="")||(dat=="")||(maxday<num)){
		alert("No of extension day should be greater than zero and extension day should be less than "+maxday);
		document.getElementById('no_of_days').value="";
		document.getElementById('no_of_days').focus();
	}else{			
		var my_selection=document.suspension.leave_purp.value;			 
		var eleme=document.getElementById("tblList").rows.length;		
		var element=document.getElementById("tblList");
		document.getElementById('taken').value=pre_max;
		//alert("pre_max "+pre_max);
		for(var i=0;i<eleme;i++){			
			var tr=element.rows[i];
			var ltype=tr.cells[1].firstChild.nodeValue;
			if(ltype==my_selection){
				var total=parseInt(document.getElementById("no_of_days").value)+parseInt(pre_max);				
				document.getElementById('total_no_of_days').value=total;				
				document.getElementById('fromdathidd').value=tr.cells[4].firstChild.nodeValue;
				document.getElementById('first_total').value=parseInt(tr.cells[5].firstChild.nodeValue);		   		
			}else if(i==(eleme-1)){
				var tr1=element.rows[i];
				var total=parseInt(document.getElementById("no_of_days").value)+parseInt(pre_max);				
				document.getElementById('total_no_of_days').value=total;				
				document.getElementById('fromdathidd').value=tr1.cells[4].firstChild.nodeValue;
				document.getElementById('first_total').value=tr1.cells[5].firstChild.nodeValue;
			}
		}
		day=parseInt(dat.substring(0,3));
		if(day==0)day=parseInt(dat.substring(1,3));		
		sp=dat.split("/");		
		month=parseInt(sp[1]);
		year=parseInt(sp[2]);		
		num=parseInt(num)-1;		
		var d = new Date(dat);
		//alert("getDate "+d.setDate(d.getDate()+num));
		d.setFullYear(year, month-1, day+num);		
		//alert("day "+d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear());
		document.getElementById('todate').value=d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear();
	}
}