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
var winjob;

function jobpopup() {
	if (winjob && winjob.open && !winjob.closed) {
		winjob.resizeTo(500, 500);
		winjob.moveTo(250, 250);
		winjob.focus();
		return;
	} else {
		winjob = null;
	}

	winjob = window.open(
			"../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp",
			"JobSearch",
			"status=1,height=500,width=500,resizable=YES, scrollbars=yes");
	winjob.moveTo(250, 250);
	winjob.focus();

}

function doParentJob(jobid, deptid) {
	document.leave_unavail.dept_id.value = deptid;
	document.leave_unavail.txtOffice_Id.value = jobid;
	//callServer1('Load', 'null');
	loadOffice(jobid);
	return true;
}

function loadOffice(id) {
	if (id == "" || id == null) {
		alert("Enter or (Select An Office..Then Click choose..)");
		document.leave_unavail.txtOffice_Id.focus();
	} else {
		startwaiting(document.leave_unavail);
		var dept_id = document.leave_unavail.dept_id.value;
		if (dept_id == "")
			dept_id = "TWAD";
		if (dept_id != "TWAD") {
			var url = "../../../../ServletLoadOfficeDetails.con?command=OtherOffice&ID="
					+ id + "&DeptId=" + dept_id;
		} else {
			var url = "../../../../ServletLoadOfficeDetails.con?command=TwadOffice&ID="
					+ id;
		}
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			LoadOfficeDetails(req);
		};
		req.send(null);
	}
}

function LoadOfficeDetails(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			stopwaiting(document.leave_unavail);
			var response = req.responseXML.getElementsByTagName("response")[0];
			var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (flag == "success") {
				var off_name = response.getElementsByTagName("name")[0];
				/*
				 * var
				 * level=response.getElementsByTagName("level")[0].firstChild.nodeValue;
				 * var
				 * type=response.getElementsByTagName("type")[0].firstChild.nodeValue;
				 * var
				 * add=response.getElementsByTagName("address")[0].firstChild.nodeValue;
				 * var
				 * address1=response.getElementsByTagName("address1")[0].firstChild.nodeValue;
				 * var
				 * address2=response.getElementsByTagName("address2")[0].firstChild.nodeValue;
				 * var
				 * city=response.getElementsByTagName("address")[0].firstChild.nodeValue;
				 * var
				 * district=response.getElementsByTagName("district")[0].firstChild.nodeValue;
				 * var
				 * pincode=response.getElementsByTagName("pincode")[0].firstChild.nodeValue;
				 */

				document.leave_unavail.txtOfficeName.value = off_name.firstChild.nodeValue;

				// alert(level);
				/*
				 * if(level=="H.O.") { alert("As this Office controls some other
				 * offices,so this Office cannot be Attached");
				 * document.Hrm_TransJoinForm.txtOffice_Id.value="";
				 * document.Hrm_TransJoinForm.txtOfficeName.value="";
				 * document.Hrm_TransJoinForm.txtOfficeType.value="";
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeId.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeName.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeAddress.value="";
				 * document.Hrm_TransJoinForm.txtOffice_Id.focus(); } else {
				 * document.Hrm_TransJoinForm.txtOfficeName.value=name.firstChild.nodeValue;
				 * if(level=="Division" || level=="Sub-Division")
				 * document.Hrm_TransJoinForm.txtOfficeType.value=type; else
				 * document.Hrm_TransJoinForm.txtOfficeType.value="Office level : " +
				 * level;
				 * 
				 * if(address1!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=address1+"\n"; }
				 * else {
				 * //document.Hrm_TransJoinForm.txtOfficeAddress.value=""; }
				 * if(address2!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+address2+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(city!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+city+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(district!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+district+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(pincode!=0) { if(pincode!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+pincode; } }
				 * else {
				 * //document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value; }
				 */

				// document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value;
				// document.Hrm_TransJoinForm.txtAttachedOfficeID.focus();
				// OfficeLevel();
			}
		} else {
			var mess = response.getElementsByTagName("message")[0].firstChild.nodeValue;
			alert("Error Occured : \n" + mess);
			document.leave_unavail.txtOfficeName.value = "";
		}
	}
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

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}

	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice1.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}

function servicepopupLoanID() {

	if (winemp1 && winemp1.open && !winemp1.closed) {
		winemp1.resizeTo(500, 600);
		winemp1.moveTo(200, 200);
		winemp1.focus();
		return;
	}
	winemp1 = window.open(
			"../../../../org/hrms/leave/jsp/Leave_unavail_popup.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250, 250);
	winemp1.focus();
}

function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

	callServer('Get', 'null');

}

function doParentLoanID(slno, ron, ton, eid, name, desig) {

	// alert("inside loadid");
	document.getElementById("slno").value = slno;
	document.getElementById("eid").value = eid;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = desig;
	document.getElementById("ton").value = ton;
	document.getElementById("ron").value = ron;
	// alert(slno +""+ron +""+ton +""+eid+""+ name);
	// alert(designation);
	callServer('Get', 'null');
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
		var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="
				+ empn;

		xmlhttp.onreadystatechange = function() {
			if (xmlhttp.readyState == 4) {
				if (xmlhttp.status == 200) {
					var responsee = xmlhttp.responseXML
							.getElementsByTagName("response")[0];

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

	callServer('Get', 'null');

}

function clearAll() {
	

	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
	
	document.getElementById('slno').value = "";
	document.getElementById('tod').value = "";
	document.getElementById('ton').value = "";
	
	document.getElementById('ron').value = "";
	document.getElementById('rod').value = "";
	document.getElementById('jd').value = "";
	
	document.getElementById('txtOffice_Id1').value = "";
	document.getElementById('app_name').value = "";
	document.getElementById('app_desg').value = "";
	

	document.getElementById('ejt').value = "";
	document.getElementById('ajt').value = "";
	document.getElementById('ujt').value = "";
	document.getElementById('txtOffice_Id').value = "";
	
	document.getElementById('txtOfficeName').value = "";
	document.getElementById('txtOfficeName1').value = "";
	
}

function checkNull() {

	
	if (document.leave_unavail.eid.value == "") {
		alert("Enter  Employee Id ");

		return false;
	}
	
	if (document.leave_unavail.ton.value == "") {
		alert("Enter  Transfer Order No ");

		return false;
	}
	if (document.leave_unavail.tod.value == "") {
		alert("Enter  Transfer Order Date ");

		return false;
	}

	if (document.leave_unavail.ron.value=="") {
		alert("Enter Relieval Order No");

		return false;
	}

	if (document.leave_unavail.rod.value == "") {
		alert("Enter The Relieval order Date");

		return false;
	}

	

	if (document.leave_unavail.txtOffice_Id.value == "") {
		alert("Enter Office Id from which you have transferred");

		return false;
	}

	if (document.leave_unavail.txtOffice_Id1.value == "") {
		alert("Enter Joining Office Id ");

		return false;
	}

	if (document.leave_unavail.jd.value == "") {
		alert("Enter The Joining Date ");

		return false;
	}

	if (document.leave_unavail.ejt.value == "") {
		alert("Enter the Eligible Joining Time (In Days)");

		return false;
	}
	
	
	if (document.leave_unavail.txtOffice_Id1.value == "") {
		alert("Enter the Joining Office Id");

		return false;
	}
	

	
	
	if (document.leave_unavail.app_name.value == "") {
		alert("Enter The Recommend Officer name");

		return false;
	}
	if (document.leave_unavail.app_desg.value == "") {
		alert("Enter The Recommend Officer Designation");

		return false;
	}

	return true;
}

function days()
{
	var d=parseInt(document.leave_unavail.ejt);
	var e=parseInt(document.leave_unavail.ujt);
	
	if(d<e)
	{
		alert(" The Unavalied Joining Time should  be less than Eligible Time");
	}
}

function callServer(command, param) {

	var offid1 = document.leave_unavail.offid.value;
	var eid1 = document.leave_unavail.eid.value;
	var slno = document.leave_unavail.slno.value;
	var ton = document.leave_unavail.ton.value;
	var tod = document.leave_unavail.tod.value;
	var ron = document.leave_unavail.ron.value;
	var rod = document.leave_unavail.rod.value;
	var txtOffice_Id = document.leave_unavail.txtOffice_Id.value;
	var txtOffice_Id1 = document.leave_unavail.txtOffice_Id1.value;
	var jd = document.leave_unavail.jd.value;
	var ejt = document.leave_unavail.ejt.value;
	var ajt = document.leave_unavail.ajt.value;
	var ujt = document.leave_unavail.ujt.value;
	var app_name = document.leave_unavail.app_name.value;
	var app_desg = document.leave_unavail.app_desg.value;

	if (command == "Validate") {
		var flag = checkNull();
		if (flag) {

			url = "../../../../hrm_leave_unavail_updations?command=Validate" + "&eid1=" + eid1
					+ "&offid1=" + offid1 + "&slno=" + slno
					+ "&ton=" + ton + "&tod=" + tod
					+ "&ron=" + ron + "&rod=" + rod
					+ "&txtOffice_Id1=" + txtOffice_Id1 + "&jd=" + jd + "&ejt=" + ejt
					+ "&ajt=" + ajt + "&ujt=" + ujt + "&app_name=" + app_name
					+ "&app_desg=" + app_desg + "&txtOffice_Id=" + txtOffice_Id ;
					
					
			//alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}

	else if (command == "Get") {
		var slno = document.getElementById('slno').value;
		var ron = document.getElementById('ron').value;
var ton = document.getElementById('ton').value;
var off_id = document.getElementById('txtOffice_Id').value;
var off_id1 = document.getElementById('txtOffice_Id1').value;
		
		

		url = "../../../../hrm_leave_unavail_updations?command=Get&slno=" + slno+"&off_id="+off_id+"&off_id1="+off_id1;
		//alert(url);		
		
	
		
		var req = getTransport();
		req.onreadystatechange = function() {
			if (req.readyState == 4) {
				if (req.status == 200) {

					// alert(req.responseText);
					var baseResponse = req.responseXML
							.getElementsByTagName("response")[0];

					var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						document.leave_unavail.eid.value = baseResponse
						.getElementsByTagName("eid1")[0].firstChild.nodeValue;
				document.leave_unavail.ename.value = baseResponse
				.getElementsByTagName("Employee_Name")[0].firstChild.nodeValue;
				document.leave_unavail.edesg.value = baseResponse
				.getElementsByTagName("Designation")[0].firstChild.nodeValue;


						document.leave_unavail.slno.value = baseResponse
								.getElementsByTagName("slno")[0].firstChild.nodeValue;

						document.leave_unavail.ton.value = baseResponse
								.getElementsByTagName("ton")[0].firstChild.nodeValue;
						document.leave_unavail.tod.value = baseResponse
								.getElementsByTagName("tod")[0].firstChild.nodeValue;
						document.leave_unavail.ron.value = baseResponse
								.getElementsByTagName("ron")[0].firstChild.nodeValue;
						document.leave_unavail.rod.value = baseResponse
						.getElementsByTagName("rod")[0].firstChild.nodeValue;
						
						document.leave_unavail.txtOffice_Id.value = baseResponse
						.getElementsByTagName("txtOffice_Id")[0].firstChild.nodeValue;
						document.leave_unavail.txtOffice_Id1.value = baseResponse
								.getElementsByTagName("txtOffice_Id1")[0].firstChild.nodeValue;
						document.leave_unavail.jd.value = baseResponse
								.getElementsByTagName("jd")[0].firstChild.nodeValue;
						document.leave_unavail.ejt.value = baseResponse
						.getElementsByTagName("ejt")[0].firstChild.nodeValue;
						document.leave_unavail.ujt.value = baseResponse
								.getElementsByTagName("ujt")[0].firstChild.nodeValue;

						document.leave_unavail.app_name.value = baseResponse
								.getElementsByTagName("app_name")[0].firstChild.nodeValue;

						document.leave_unavail.app_desg.value = baseResponse
								.getElementsByTagName("app_desg")[0].firstChild.nodeValue;
						
						document.leave_unavail.app_desg.value = baseResponse
						.getElementsByTagName("app_desg")[0].firstChild.nodeValue;
						
						document.leave_unavail.txtOfficeName.value = baseResponse
						.getElementsByTagName("off_name")[0].firstChild.nodeValue;
						document.leave_unavail.txtOfficeName1.value = baseResponse
						.getElementsByTagName("off_name1")[0].firstChild.nodeValue;
						
						
						pfid1 = baseResponse
						.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
						
						if ( pfid1 == 'FR') {
							alert("This  ID has been  Already Validated");

							document.leave_unavail.CmdValidate.disabled = true;
							
						} else {

							document.leave_unavail.CmdValidate.disabled = false;
						}
						
					} 
					}

				}
			};

		
		req.open("GET", url, true);
		req.send(null);
	}


}

function Exit() {
	self.close();
}

function processResponse(req) {

	if (req.readyState == 4) {

		if (req.status == 200) {

			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

	if (res == "success") {

		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validate") {
			alert(" Validated Successfully");

	clearAll();

			return;
		}

		

		 else if (res == "Notadded") {

			alert("Data already added");

			clearAll();
			return;

		}

	} else {

		alert("Process failure");
	}

}
