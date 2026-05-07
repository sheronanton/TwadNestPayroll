var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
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
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	if(document.getElementById("leaveAppId").value=="select"){
		alert("Existing Details doesn't exist");
	}else{
		var len = response.getElementsByTagName("LEAVE_APPLN_SLNO").length;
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
		changepage();
	}

}
function changepage() {
	var to="";
	var suffix=0;
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("LEAVE_APPLN_SLNO").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
		document.getElementById("dolApp").value=response.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{		
	for ( var i = ll; i < ul; i++) {		
		var slNo = response.getElementsByTagName("LEAVE_APPLN_SLNO")[i].firstChild.nodeValue;
		var leave_type = response.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;				
		var from = response.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		to = response.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday = response.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;		
		suffix = response.getElementsByTagName("SUFFIX_NO_DAYS")[i].firstChild.nodeValue;
		
		var tr = document.createElement("TR");
		tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(slNo);
		td1.appendChild(tid);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(leave_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(from);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);
		var td3=document.createElement("TD");
		var tdto=document.createTextNode(to);
		td3.appendChild(tdto);
		tr.appendChild(td3);
		var td5=document.createElement("TD");
		var tdnoday=document.createTextNode(noday);
		td5.appendChild(tdnoday);
		tr.appendChild(td5);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td1);
			vartab.appendChild(td4);			
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td5);

		}else{
			tlist.appendChild(tr);
		}		
		seq++;		
	}		
	}catch(err){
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
	setDutyDate(to,suffix);
	//leaveTypeLoad();	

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

    winemp = window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250, 250);
    winemp.focus();
    document.join_report.eid.focus();
}

function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

	//callServer('Get', 'null');

}
function empdetail() {
    var xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    empn = document.getElementById("eid").value;
	var offid = document.getElementById("offid").value;
	document.getElementById("leaveAppId").length=1;
	document.getElementById("leaveAppId").selected=0;
	document.getElementById("dolApp").value="";
	try{
		document.getElementById("tblList").innerHTML="";
	}catch(e){
		document.getElementById("tblList").innerText="";
	}	
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;
        //alert("hi");
        xmlhttp.onreadystatechange = function() {
            if (xmlhttp.readyState == 4) {
                if (xmlhttp.status == 200) {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    //alert("test");
                    if ((flag == "sameoff") || (flag == ("sr")) ){
                       
                        document.getElementById("ename").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("edesg").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                        //alert("loading");
                        //callServer('cutoff', 'null');
                    }
                    else if(flag == "not_sr"){
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN")){
                           
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("This Employee Retired!");
                        }else
                        {
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }
    met();
}

function met() {

	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn = document.getElementById("eid").value;
	var offid = document.getElementById("offid").value;
	var empname= document.getElementById("ename").value;
	//if ((empn == "")||(empname=="")) {
	if(empn == ""){
	} else {		
		var req=getTransport();
		var urlhh = "../../../../Leave_extension?command=loadleavereqid&employeeid="+empn;
		req.open("GET", urlhh, true);
		req.onreadystatechange = function() {
			getReqId(req);
		};
		
		req.send(null);
	}

	//callServer('Get', 'null');

}
function getReqId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			var responsee = req.responseXML.getElementsByTagName("response")[0];
			var flag = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (flag == "failure") {
					alert("Sorry! Leave Request Id Not Found for this Employee ID ");
			}else if (flag == "Success") {
				var len=responsee.getElementsByTagName("LEAVE_REQUEST_ID").length;
				var selectdiv=document.getElementById('leaveAppId');
				listOpt=document.createElement("option");
				selectdiv.length=0;
				selectdiv.appendChild(listOpt);
				listOpt.text="select";
				listOpt.value="select";
				for(var i=0; i<len; i++){
					listOpt=document.createElement("option");
					selectdiv.appendChild(listOpt);
					listOpt.text=responsee.getElementsByTagName("LEAVE_REQUEST_ID")[i].firstChild.nodeValue;
					listOpt.value=responsee.getElementsByTagName("LEAVE_REQUEST_ID")[i].firstChild.nodeValue;
				}

			}
		}
	}
}

function leaveDetails(){
	var empn = document.getElementById("eid").value;
	var leave_req_id=document.getElementById('leaveAppId').value;
	url="../../../../Joining_report?command=list&employId="+empn+"&leaveReqId="+leave_req_id;
	 var req=getTransport();
	 req.open("GET",url,true);        
	 req.onreadystatechange=function(){
		 viewResponse(req);
	 };   
	 req.send(null);
}
var statusflag=false;
function viewResponse(req){
	 if(req.readyState==4){ 
        if(req.status==200){
       	response=req.responseXML.getElementsByTagName("response")[0];        	
          	changepagesize();
			//changepage();
           statusflag=true;
        }
    }
}

function clearAll() {
	document.getElementById('eid').value ="";
	document.getElementById('ename').value ="";
	document.getElementById('edesg').value ="";
	document.getElementById('leaveAppId').length=1;
	document.getElementById('leaveAppId').selectedIndex=0;	
	clearExist();
}
function clearExist(){
	document.join_report.dolApp.value ="";	
	document.getElementById('joinReportSlNo').selectedIndex=0;
	document.getElementById('joinReportSlNo').length=1;
	document.getElementById('dateJoinDuty').value ="";
	document.join_report.remember.value ="";	
	document.join_report.fitnessdate.value="";	
	var tlist = document.getElementById("tblList");
	try{
		tlist.innerHTML="";
	}catch(e){
		tlist.innerText="";
	}		
	document.join_report.joinSession[0].checked=true;
	document.join_report.joinSession[1].checked=false;
	document.join_report.doctorCertificate[0].checked=true;
	document.join_report.doctorCertificate[1].checked=false;
	document.join_report.medicalBound[0].checked=true;
	document.join_report.medicalBound[1].checked=false;
	document.join_report.joinSession[0].disabled=false;
	document.join_report.joinSession[1].disabled=false;
	document.join_report.doctorCertificate[0].disabled=false;
	document.join_report.doctorCertificate[1].disabled=false;
	document.join_report.medicalBound[0].disabled=false;
	document.join_report.medicalBound[1].disabled=false;
	document.getElementById('dateJoinDuty').disabled=false;
	document.join_report.remember.disabled=false;	
	document.join_report.fitnessdate.disabled=false;	

}
function setDutyDate(dat,suffix){	
	var sp=new Array();
	var month=0,day=0,year=0;		
	if(dat==""){
		document.getElementById('dateJoinDuty').value="";		
	}else{
		day=parseInt(dat.substring(0,3));
		if(day==0)day=parseInt(dat.substring(1,3));
		sp=dat.split("/");
		//day=parseInt(sp[0])+parseInt(suffix)+1;
		month=parseInt(sp[1]);
		year=parseInt(sp[2]);				
		var d = new Date(dat);
		//alert("getDate "+d.setDate(d.getDate()+num));
		//d.setFullYear(year, month-1, day);
		d.setFullYear(year, month-1, day+parseInt(suffix)+1);
		//alert("day "+d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear());
		document.getElementById('dateJoinDuty').value=d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear();						
	}
}

function checkNull() {

	if (document.join_report.eid.value=="") {
		alert("Select The Employee Id");
		return false;
	}
	if(document.join_report.leaveAppId.value=="select"){
		alert("Select the leave application Id");
		return false;
	}
	if (document.join_report.dateJoinDuty.value=="") {
		alert("Enter the date of joining duty");
		return false;
	}	
	if(document.join_report.remember.value==""){
		alert("Enter Remarks");
		return false;
	}
	if (document.join_report.fitnessdate.value=="") {
		alert("Enter fitness date");
		return false;
	}		
	return true;

}
/*function datcheck(){
	var ret=false;
	if (document.join_report.appldate.value!="") {		
		if(checkfromdt(document.join_report.appldate)==true){
			ret=true;
			return checkdt(document.join_report.appldate);
		}
		if(checkfromdt(document.join_report.appldate)==false){			
			ret=false;
		}
	}	
	return ret;
}
function datcheck1(){
	var ret=false;
	if(document.join_report.extendFromdate.value!=""){		
		if(checkcurdt(document.join_report.extendFromdate)==true){
			ret=true;
			return checkdt(document.join_report.extendFromdate);
		}
		if(checkcurdt(document.join_report.extendFromdate)==false){			
			ret=false;
		}
	}
	return ret;
}*/

function callServer(command, param) {

	var offid1 = document.join_report.offid.value;
	var eid1 = document.join_report.eid.value;
	var leaveAppId = document.join_report.leaveAppId.value;
	var dateJoinDuty = document.join_report.dateJoinDuty.value;	
	var remark = document.join_report.remember.value;	
	var fitnessdate = document.join_report.fitnessdate.value;	
	var doctorCertificate="";
	var medicalBound="";
	var joinSession="";
	for (var i=0; i < document.join_report.doctorCertificate.length; i++){
	   if (document.join_report.doctorCertificate[i].checked){
		   doctorCertificate = document.join_report.doctorCertificate[i].value;
	      }
	   }
	for (var i=0; i < document.join_report.medicalBound.length; i++){
		   if (document.join_report.medicalBound[i].checked){
			   medicalBound = document.join_report.medicalBound[i].value;
		      }
		   }
	for (var i=0; i < document.join_report.joinSession.length; i++){
		   if (document.join_report.joinSession[i].checked){
			   joinSession = document.join_report.joinSession[i].value;
		      }
		   }
	if(remark==""){
		remark=" ";
	}
	if (command == "Add") {
		var flag = checkNull();				
		if (flag){			
			url = "../../../../Joining_report?command=Add" + "&employId="
					+ eid1 + "&officeId=" + offid1 + "&leaveAppId=" + leaveAppId 
					+ "&remark=" + remark+ "&dateJoinDuty=" + dateJoinDuty
					+ "&fitnessdate=" + fitnessdate+"&joinSession="+joinSession
					+"&doctorCertificate="+doctorCertificate+"&medicalBound="+medicalBound;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}else if(command == "Update"){
		var flag = checkNull();
		var joinReportNo=document.join_report.joinReportSlNo.value;
		if ((flag)&&(joinReportNo !="select")){			
			url = "../../../../Joining_report?command=Update" + "&employId="
					+ eid1 + "&officeId=" + offid1 + "&leaveAppId=" + leaveAppId 
					+ "&remark=" + remark+ "&dateJoinDuty=" + dateJoinDuty
					+ "&fitnessdate=" + fitnessdate+"&joinSession="+joinSession
					+"&doctorCertificate="+doctorCertificate+"&medicalBound="+medicalBound+"&joinReportSlNo="+joinReportNo;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	}else if(command == "Delete"){		
		var joinReportNo=document.join_report.joinReportSlNo.value;
		if (joinReportNo !="select"){			
			url = "../../../../Joining_report?command=Delete" + "&employId="
					+ eid1+ "&leaveAppId=" + leaveAppId					
					+"&joinReportSlNo="+joinReportNo;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	}else if(command == "Validate"){
		var flag = checkNull();
		var joinReportNo=document.join_report.joinReportSlNo.value;
		if ((flag)&&(joinReportNo !="select")){			
			url = "../../../../Joining_report?command=validate" + "&employId="
			+ eid1 + "&officeId=" + offid1 + "&leaveAppId=" + leaveAppId 
			+ "&remark=" + remark+ "&dateJoinDuty=" + dateJoinDuty
			+ "&fitnessdate=" + fitnessdate+"&joinSession="+joinSession
			+"&doctorCertificate="+doctorCertificate+"&medicalBound="+medicalBound+"&joinReportSlNo="+joinReportNo;			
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
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			clearAll();
			return;
		}else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "update"){
			alert("Records Updated Successfully");
			clearAll();
			clearUpdate();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notupdate"){
			alert("Data not updated");
			clearAll();
			clearUpdate();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "del"){
			alert("Records Deleted successfully");
			clearAll();
			clearUpdate();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notdel"){
			alert("Records not deleted");
			clearAll();
			clearUpdate();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "validate"){
			alert("Records validated successfullly");
			clearAll();
			clearUpdate();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notvalidate"){
			alert("Records not validated");
			clearAll();
			clearUpdate();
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

function leaveExtensionDetail(){
	var eid1 = document.join_report.eid.value;
	var leaveApplId = document.join_report.leaveAppId.value;
	var joinReportslNo=document.join_report.joinReportSlNo.value;
	if(joinReportslNo=="select"){
		clearUpdate();
	}else{
		var req = getTransport();
		url="../../../../Joining_report?command=leaveDetail" + "&employId="
		+ eid1 +"&leaveApplId=" + leaveApplId + "&joinReportslNo=" + joinReportslNo;
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			detailResponse(req);
		};
		req.send(null);
	}
}
function detailResponse(req){
	if (req.readyState == 4) {
		if (req.status == 200) {			
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			stickResponse(baseResponse);
		}
	}
}
function stickResponse(response){
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success"){
		document.getElementById('dateJoinDuty').value=response.getElementsByTagName("DATE_OF_JOIN_DUTY")[0].firstChild.nodeValue;		
		document.getElementById('remember').value=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;		
		document.getElementById('fitnessdate').value=response.getElementsByTagName("FITNESS_DATE")[0].firstChild.nodeValue;		
		if(response.getElementsByTagName("JOIN_SESSION")[0].firstChild.nodeValue=="fn"){
			document.join_report.joinSession[0].checked=true;
		}else{
			document.join_report.joinSession[1].checked=true;
		}
		if(response.getElementsByTagName("DOCTOR_CERT_PRODUCED")[0].firstChild.nodeValue=="y"){
			document.join_report.doctorCertificate[0].checked=true;
		}else{
			document.join_report.doctorCertificate[1].checked=true;
		}
		if(response.getElementsByTagName("MED_BOARD_CERT_PRODUCED")[0].firstChild.nodeValue=="y"){
			document.join_report.medicalBound[0].checked=true;
		}else{
			document.join_report.medicalBound[1].checked=true;
		}
		var process=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;		
		if(process=="FR"){
			document.getElementById('dateJoinDuty').disabled=true;
			document.getElementById('remember').disabled=true;			
			document.getElementById('fitnessdate').disabled=true;
			document.join_report.joinSession[0].disabled=true;
			document.join_report.joinSession[1].disabled=true;
			document.join_report.doctorCertificate[0].disabled=true;
			document.join_report.doctorCertificate[1].disabled=true;
			document.join_report.medicalBound[0].disabled=true;
			document.join_report.medicalBound[1].disabled=true;			
			document.getElementById('CmdUpdate').disabled=true;
			document.getElementById('CmdDelete').disabled=true;			
			document.getElementById('CmdValidate').disabled=true;
			alert("This Join Report Id has been validated");
		}else{
			document.getElementById('dateJoinDuty').disabled=false;
			document.getElementById('remember').disabled=false;			
			document.getElementById('fitnessdate').disabled=false;			
			document.join_report.joinSession[0].disabled=false;
			document.join_report.joinSession[1].disabled=false;
			document.join_report.doctorCertificate[0].disabled=false;
			document.join_report.doctorCertificate[1].disabled=false;
			document.join_report.medicalBound[0].disabled=false;
			document.join_report.medicalBound[1].disabled=false;
			document.getElementById('CmdUpdate').disabled=false;
			document.getElementById('CmdDelete').disabled=false;
			document.getElementById('CmdValidate').disabled=false;
		}
	}else{
		alert("Extension details does not exist for this leave request id");
	}
}
var req1="";
function updateleaveDetails(){
	clearExist();
	var empn = document.getElementById("eid").value;
	var leave_req_id=document.getElementById('leaveAppId').value;
	url="../../../../Joining_report?command=updatelist&employId="+empn+"&leaveReqId="+leave_req_id;
	 req1=getTransport();
	 req1.open("GET",url,true);        
	 req1.onreadystatechange=function(){
		 updateViewResponse(req1);
	 };   
	 req1.send(null);
}
var sstatusflag=false;
function updateViewResponse(req){
	 if(req.readyState==4){ 
        if(req.status==200){
        var response1="";
        response1=req.responseXML.getElementsByTagName("root");        	
        updatechangepagesize(response1);
        updatechangepage(response1);
           sstatusflag=true;
        }
    }
}
function updatechangepagesize(res) {
	
	pagesize = document.getElementById("cmbpagination").value;
	//alert(res.responseXML.getElementsByTagName("root")[0]);
	var res1=req1.responseXML.getElementsByTagName("root")[0];
	var resp=res1.getElementsByTagName("response")[0];
	var len = resp.getElementsByTagName("LEAVE_APPLN_SLNO").length;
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
	updatechangepage(res);

}
function updatechangepage(res) {
	var to="";
	var suffix=0;
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var res1=req1.responseXML.getElementsByTagName("root")[0];
	var resp=res1.getElementsByTagName("response")[0];
	var len = resp.getElementsByTagName("LEAVE_APPLN_SLNO").length;	
	if(resp.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{		
		document.getElementById("dolApp").value=resp.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {		
		var slNo = resp.getElementsByTagName("LEAVE_APPLN_SLNO")[i].firstChild.nodeValue;
		var leave_type = resp.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;				
		var from = resp.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		to = resp.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday = resp.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;		
		suffix = resp.getElementsByTagName("SUFFIX_NO_DAYS")[i].firstChild.nodeValue;		
		var tr = document.createElement("TR");
		tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(slNo);
		td1.appendChild(tid);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(leave_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(from);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);
		var td3=document.createElement("TD");
		var tdto=document.createTextNode(to);
		td3.appendChild(tdto);
		tr.appendChild(td3);
		var td5=document.createElement("TD");
		var tdnoday=document.createTextNode(noday);
		td5.appendChild(tdnoday);
		tr.appendChild(td5);
		tlist.appendChild(tr);
		seq++;		
	}	
	}catch(err){		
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
	setDutyDate(to,suffix);
	leaveExtReqId(res);
	//leaveTypeLoad(res);	

}
function leaveExtReqId(res){
	var root=req1.responseXML.getElementsByTagName("root")[0];	
	var res2 = root.getElementsByTagName("response")[1];
	var len1 = res2.getElementsByTagName("LEAVE_EXTENSION_ID").length;	
	var select=document.getElementById('joinReportSlNo');
	if(res2.getElementsByTagName("status")[0].firstChild.nodeValue=="success"){		
		listOpt=document.createElement("option");
		select.length=0;
		select.appendChild(listOpt);
		listOpt.text="select";
		listOpt.value="select";	
		for(var i=0; i<len1; i++){
			listOpt=document.createElement("option");
			select.appendChild(listOpt);
			listOpt.text=res2.getElementsByTagName("LEAVE_EXTENSION_ID")[i].firstChild.nodeValue;
			listOpt.value=res2.getElementsByTagName("LEAVE_EXTENSION_ID")[i].firstChild.nodeValue;
		}
	}else{
		//alert("Fail");
	}
}
function clearupdatevalid(){
	clearAll();
	clearUpdate();
}
function clearUpdate(){
	document.join_report.joinSession[0].checked=true;
	document.join_report.joinSession[1].checked=false;
	document.join_report.doctorCertificate[0].checked=true;
	document.join_report.doctorCertificate[1].checked=false;
	document.join_report.medicalBound[0].checked=true;
	document.join_report.medicalBound[1].checked=false;
	document.join_report.joinSession[0].disabled=false;
	document.join_report.joinSession[1].disabled=false;
	document.join_report.doctorCertificate[0].disabled=false;
	document.join_report.doctorCertificate[1].disabled=false;
	document.join_report.medicalBound[0].disabled=false;
	document.join_report.medicalBound[1].disabled=false;
	document.getElementById('dateJoinDuty').disabled=false;
	document.getElementById('dateJoinDuty').value="";
	document.join_report.remember.value ="";	
	document.join_report.fitnessdate.value="";
	document.join_report.remember.disabled=false;	
	document.join_report.fitnessdate.disabled=false;
	document.getElementById('CmdUpdate').disabled=false;
	document.getElementById('CmdDelete').disabled=false;
	document.getElementById('CmdValidate').disabled=false;
}
