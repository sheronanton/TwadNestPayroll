var xmlHttp1 = null;
var seq=1;
var response="";
var winemp=null;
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
function changepagesize() {

	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("LEAVE_TYPE_ID").length;
	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	//response=getTransport();
	changepage();

}
function changepage() {

	var tlist = document.getElementById("tblList");
	//alert(tlist);
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("LEAVE_TYPE_ID").length;	
	if(response.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
		
		{
	
	//	document.getElementById("dolApp").value=response.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {	
		
		var LEAVE_TYPE_ID = response.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
		var BALANCE_UPTO_LIMIT = response.getElementsByTagName("BALANCE_UPTO_LIMIT")[i].firstChild.nodeValue;				
		var BALANCE_OVER_LIMIT = response.getElementsByTagName("BALANCE_OVER_LIMIT")[i].firstChild.nodeValue;
		var AVAILED_SOFAR = response.getElementsByTagName("AVAILED_SOFAR")[i].firstChild.nodeValue;
		var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
var to_be_approve = response.getElementsByTagName("to_be_approve")[i].firstChild.nodeValue;
		
		if(to_be_approve==0 || to_be_approve=="null ")
			{
			to_be_approve="";
			}
		
	
		if(BALANCE_UPTO_LIMIT==0)
			BALANCE_UPTO_LIMIT='';
		if(BALANCE_OVER_LIMIT==0)
			BALANCE_OVER_LIMIT='';
		if(AVAILED_SOFAR==0)
			AVAILED_SOFAR='';
		var tr = document.createElement("TR");
		tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(LEAVE_TYPE_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(BALANCE_UPTO_LIMIT);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(BALANCE_OVER_LIMIT);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);
		var td3=document.createElement("TD");
		var tdto=document.createTextNode(AVAILED_SOFAR);
		td3.appendChild(tdto);
		tr.appendChild(td3);
		var td4=document.createElement("TD");
		var to_be_apprve=document.createTextNode(to_be_approve);
		td4.appendChild(to_be_apprve);
		tr.appendChild(td4);
		
		
		tlist.appendChild(tr);
		seq++;		
	}
	}catch(err){
		//alert(err);
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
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
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();
	document.leave_balance.eid.focus();
	

}

function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
	//response=getTransport();
	changepagesize();
	//callServer('Get', 'null');

}

function empdetail(){	
	//leave_appl
	var eid=window.opener.document.leave_appl.eid.value;
	
	//empn = document.getElementById("eid").value;
	document.getElementById("eid").value=eid;
	if (eid == "") {		
	} else {				
		var req=getTransport();
		var urlhh = "../../../../view_leave_balance.av?command=loademp_sess&empId="+eid;
	
		req.open("GET", urlhh, true);		
		req.onreadystatechange = function() {
			getEmpdetail(req);			
		};
		
		req.send(null);
	}	
	
	
}
function getEmpdetail(req){	
	if (req.readyState == 4) {
		if (req.status == 200) {
			
			response = req.responseXML.getElementsByTagName("response")[0];
			var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if(flag=="success"){
				document.getElementById('ename').value=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
				document.getElementById('edesg').value=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
				changepagesize();
				
			}else{
				alert("Loading failure");				
			}
		}		
	}	
}
