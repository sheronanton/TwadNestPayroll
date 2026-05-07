var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
var winemp1 = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;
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

function servicepopupSR() {
	if(winemp1 && winemp1.open && !winemp1.closed) winemp1.close();
	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(600, 700);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	winemp = window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
			"status=1,height=600,width=700,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();
}
function servicepopupLoanID() {
	//if(winemp && winemp.open && !winemp.closed) winemp.close();
	if (winemp1 && winemp1.open && !winemp1.closed) {
		winemp1.resizeTo(500, 600);
		winemp1.moveTo(200, 200);
		winemp1.focus();
		return;
	}
	winemp1 = window.open("../../../../org/hrms/payroll/jsp/Loan_App_Popup.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250, 250);
	winemp1.focus();
}
function doFunction(Command,param)
{
    var empid=document.frmCurrentPosting.emp_id.value;
    if(Command=='loadempedit')
    {
        var check=notNull(null);
        if(check)
        {
                startwaiting(document.frmCurrentPosting) ;
                service=null;
                var url="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empid;
                req.open("GET",url,true);
                req.onreadystatechange=handleResponse;
                if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();  
        }        
    }
}
function doParentEmp(emp, name, designation) {
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
//	callServer('Get', 'null');
}
function doParentLoanID(loan_ids, emp, name, designation) {
	document.getElementById("laid").value = loan_ids;
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
	//callServer('Get', 'null');
}
function met() {
	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	empn = document.getElementById("eid").value;
	var offid = document.getElementById("offid").value;
	if (empn == "") {
	} else {
		var urlhh = "../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="
				+ empn;
		xmlhttp.onreadystatechange = function() {
			if (xmlhttp.readyState == 4) {
				if (xmlhttp.status == 200) {
					var responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
					var flag = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (flag == "failure") {
						document.getElementById('eid').value = "";
						document.getElementById('ename').value = "";
						document.getElementById('edesg').value = "";
						alert("Sorry! Employee ID Not Found");
					} else if (flag == "Success") {
						if (document.getElementById("offid").value == responsee
								.getElementsByTagName("Office_Id")[0].firstChild.nodeValue) {
							document.getElementById("ename").value = responsee
									.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("edesg").value = responsee
									.getElementsByTagName("Designation")[0].firstChild.nodeValue;
							loanAppId();
						} else {
							alert("Employee ID not belongs to this Office.");
							document.getElementById('eid').value = "";
							document.getElementById('ename').value = "";
							document.getElementById('edesg').value = "";
						}
					}
				}
			}
		};
		xmlhttp.open("GET", urlhh, true);
		xmlhttp.send(null);		
	}
	
}

function loanAppId(){
	var req = getTransport();
	if (req == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var empName = document.getElementById("eid").value;
	var officeId = document.getElementById("offid").value;
	if (empName == "") {
	}else{
		url = "../../../../hrm_lnadv_emp_loan_appl?command=loadloan" + "&empName="
		+ empName + "&officeId=" + officeId ;		
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			loadLoanApplId(req);
		};
		req.send(null);
	}
}
function loadLoanApplId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			//alert("in added");
			response = req.responseXML.getElementsByTagName("response")[0];
			viewLoanApplId();
		}
	}
}
function viewLoanApplId(){
	var command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
	var flag = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	if(command=="getloanid"){
		if(flag=="success"){
			var len=response.getElementsByTagName("loan_appl_year").length;
			var selectdiv=document.getElementById('laid');
			var listOpt=document.createElement("option");
			selectdiv.length=0;
			selectdiv.appendChild(listOpt);
			listOpt.text="select";
			listOpt.value="select";
			for(var i=0; i<len; i++){
				listOpt=document.createElement("option");
				selectdiv.appendChild(listOpt);
				listOpt.text=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
				listOpt.value=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
			}
		}else{
			alert("There is no loan application Id for this Employee");
		}
	}else{
		alert("Process Failure");
	}
	
}

function clearAll() {
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
	document.loan_appl.loan_id.value = "";
	document.loan_appl.laid.value = "";
	document.loan_appl.loan_amt.value = "";
	document.loan_appl.loan_reason.value = "";
	document.loan_appl.loan_apl.selectedIndex = 0;
	document.loan_appl.Remarks.value = "";
	document.loan_appl.appldate.value = "";
	document.loan_appl.laid.selectedIndex = 0;
	document.loan_appl.laid.length= 1;
	
	document.loan_appl.CmdUpdate.disabled = true;
	document.loan_appl.CmdDelete.disabled = true;
	document.loan_appl.CmdValidate.disabled = true;
	document.loan_appl.CmdAdd.disabled = false;
}
function clearUpdate(){
	
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
	document.loan_appl.loan_id.value = "";	
	document.loan_appl.loan_amt.value = "";
	document.loan_appl.loan_reason.value = "";
	document.loan_appl.loan_apl.selectedIndex = 0;	
	document.loan_appl.Remarks.value = "";
	document.loan_appl.appldate.value = "";
	document.loan_appl.laid.selectedIndex = 0;
	document.loan_appl.laid.length = 1;
	
	document.loan_appl.CmdUpdate.disabled = false;
	document.loan_appl.CmdDelete.disabled = true;
	document.loan_appl.CmdValidate.disabled = true;
}
function showyear() {
	var date_value = document.loan_appl.appldate.value;
	var dateParts = date_value.split("/");
	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);
	return selectedYear;
}

function checkNull() {
	if (document.loan_appl.eid.value == "") {
		alert("Enter Employee Id");
		return false;
	}
	if (document.loan_appl.appldate.value == "") {
		alert("Select Date of Application");
		return false;
	}
	if (document.loan_appl.loan_apl.value == 0) {
		alert("Select The Loan Type");
		return false;
	}
	if (document.loan_appl.loan_amt.value == "") {
		alert("Enter Loan Amount");
		return false;
	}
	if (document.loan_appl.loan_reason.value == "") {
		alert("Enter Loan Reason code");
		return false;
	}
	return true;
}

function callServer(command, param) {
	var offid1 = document.loan_appl.offid.value;
	var eid1 = document.loan_appl.eid.value;
	var laid1 = document.loan_appl.laid.value;
	var prelaid1 = showyear();
	var loan_code = document.loan_appl.loan_apl.value;
	var loan_reason = document.loan_appl.loan_reason.value;
	var loan_amt = document.loan_appl.loan_amt.value;
	var appldate = document.loan_appl.appldate.value;
	var Remarks1 = document.loan_appl.Remarks.value;
if(Remarks1=="null")
		Remarks1="";
	if (command == "Add") {
		var flag = checkNull();
		if (flag) {
			url = "../../../../hrm_lnadv_emp_loan_appl?command=Add" + "&eid1="
					+ eid1 + "&offid1=" + offid1 + "&lperiod=" + prelaid1 +"&laid=" + laid1
					+ "&loan_code=" + loan_code + "&loan_amt=" + loan_amt
					+ "&loan_reason=" + loan_reason + "&appldate=" + appldate
					+ "&Remarks1=" + Remarks1;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	} else if (command == "Update") {
		var flag = checkNull();
		if (flag) {
			if (document.loan_appl.laid.value == "") {
				alert("Enter Loan Application ID");
			}
			else{
			url = "../../../../hrm_lnadv_emp_loan_appl?command=Update"
					+ "&lperiod=" + prelaid1 +"&laid=" + laid1 + "&loan_code=" + loan_code
					+ "&loan_amt=" + loan_amt + "&loan_reason=" + loan_reason
					+ "&appldate=" + appldate + "&Remarks1=" + Remarks1;
			var req1 = getTransport();
			req1.onreadystatechange = function() {
				processResponse(req1);
			};
			req1.open("GET", url, true);
			req1.send(null);
		}
		}
	}

	else if (command == "Delete") {
		if (document.loan_appl.laid.value == "") {
			alert("Enter Loan Application ID");
		}
		else if(document.loan_appl.loan_id.value == ""){
			alert("Enter Loan Application Year");
		}else{
		url = "../../../../hrm_lnadv_emp_loan_appl?command=Delete"
			+ "&lperiod=" + prelaid1 +"&laid=" + laid1;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	}
	else if (command == "Get") {
		var laid = document.getElementById('laid').value;
		var prelaid1 ;
		//= document.loan_appl.loan_id.value;
		if(laid.length>0){
		url = "../../../../hrm_lnadv_emp_loan_appl?command=Get&laid=" + laid;
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
					var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						document.loan_appl.eid.value = baseResponse
						.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
						//met();
						document.loan_appl.appldate.value = baseResponse
								.getElementsByTagName("APPLIED_DATE")[0].firstChild.nodeValue;
						document.loan_appl.loan_id.value = baseResponse
								.getElementsByTagName("Pre_LOAN_APPL_ID")[0].firstChild.nodeValue;
						/*document.loan_appl.laid.value = baseResponse
								.getElementsByTagName("Suf_LOAN_APPL_ID")[0].firstChild.nodeValue;*/						
						if(baseResponse.getElementsByTagName("REASON_CODE")[0].firstChild.nodeValue==null||baseResponse.getElementsByTagName("REASON_CODE")[0].firstChild.nodeValue=='null'){
							document.loan_appl.loan_reason.value = "";
						}else{
							document.loan_appl.loan_reason.value = baseResponse
							.getElementsByTagName("REASON_CODE")[0].firstChild.nodeValue;
						}						
						document.loan_appl.loan_amt.value = baseResponse
								.getElementsByTagName("APPLIED_LOAN_AMOUNT")[0].firstChild.nodeValue;
						document.loan_appl.loan_apl.value = baseResponse
								.getElementsByTagName("LOAN_CODE")[0].firstChild.nodeValue;
						document.loan_appl.Remarks.value = baseResponse
								.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
						if(document.loan_appl.Remarks.value=="null")
						{
							document.loan_appl.Remarks.value="";
						}
						pfid = baseResponse
								.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
						if (pfid == 'FR') {
							alert("Loan Application ID Already Validated");
							//document.loan_appl.CmdAdd.disabled = true;
							document.loan_appl.CmdUpdate.disabled = true;
							document.loan_appl.CmdDelete.disabled = true;
							document.loan_appl.CmdValidate.disabled = true;
						} else {
							//document.loan_appl.CmdAdd.disabled = true;
							document.loan_appl.CmdUpdate.disabled = false;
							document.loan_appl.CmdDelete.disabled = false;
							document.loan_appl.CmdValidate.disabled = false;
						}
					}
					else {
						alert("Details Not Found for the Specified Loan ID");
						clearUpdate();						
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		}
	}

	else if (command == "Validate") {
		var flag = checkNull();
		if (flag) {
			if (document.loan_appl.laid.value == "") {
				alert("Enter Loan Application ID");
			}
			else{
			url = "../../../../hrm_lnadv_emp_loan_appl?command=Validate"
				+ "&lperiod=" + prelaid1 +"&laid=" + laid1+ "&loan_code=" + loan_code
					+ "&loan_amt=" + loan_amt + "&appldate=" + appldate
					+ "&loan_reason=" + loan_reason + "&Remarks1=" + Remarks1;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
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
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			clearAll();
			return;
		}
		else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			clearAll();			
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			clearAll();			
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
		}
	} else {
		alert("Process failure");
	}
}
