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
var maxday=0;
var pre_max=0;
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
	if(document.getElementById("leaveReqId").value=="select"){
		alert("Existing Details doesn't exist");
	}else{
		var resp=response.getElementsByTagName("response")[0];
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
		changepage();
		changepageExtend();
	}
	

}
function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	//var res1=response.responseXML.getElementsByTagName("root")[0];
	var resp=response.getElementsByTagName("response")[0];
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
		var leave_typeName=resp.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
		var from = resp.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var to = resp.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday = resp.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
		
		var tr = document.createElement("TR");
		tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(seq+1);
		td1.appendChild(tid);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(leave_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td40 = document.createElement("TD");
		var tides1 = document.createTextNode(leave_typeName);
		td40.appendChild(tides1);
		tr.appendChild(td40);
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
			vartab.appendChild(td40);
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

}
function changepageExtend() {
	var tlist = document.getElementById("tblExt");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}	
	var resp=response.getElementsByTagName("response")[1];
	var len = resp.getElementsByTagName("LEAVE_APPLN_SLNO").length;		
	if(resp.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{		
	var pageno = document.getElementById("cmbpage").value;	
	var ul = 0, ll = 0,seq=0;
	ul = pageno * pagesize;
	ll = ul - pagesize;	
	try{		
		document.getElementById("dolApp").value=resp.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
		//document.getElementById("extendFromdate").value=resp.getElementsByTagName("TO_DATE")[len-1].firstChild.nodeValue;		
	for ( var i = ll; i < ul; i++) {		
		var slNo=resp.getElementsByTagName("LEAVE_APPLN_SLNO")[i].firstChild.nodeValue;
		var leave_type=resp.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
		var leave_typeName=resp.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
		var from=resp.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var to=resp.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday=resp.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;		
		var tr = document.createElement("TR");
		tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(seq+1);
		td1.appendChild(tid);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(leave_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td40 = document.createElement("TD");
		var tides1 = document.createTextNode(leave_typeName);
		td40.appendChild(tides1);
		tr.appendChild(td40);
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
			vartab.appendChild(td40);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td5);

		}else
		{
			tlist.appendChild(tr);
		}		
		seq++;		
	}
	}catch(err){		
	}
	}
	else{
		 var iframe=document.getElementById("tblExt");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}			
	leaveExtReqId();
	leaveTypeLoad();	

}
function leaveExtReqId(res){
	//var root=req1.responseXML.getElementsByTagName("root")[0];	
	var res2 = response.getElementsByTagName("response")[2];
	var len1 = res2.getElementsByTagName("LEAVE_EXTENSION_ID").length;	
	var select=document.getElementById('leaveExtension');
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
function leaveTypeLoad(){
	//var root=req1.responseXML.getElementsByTagName("root")[0];
	var res2 = response.getElementsByTagName("response")[0];
	var len=res2.getElementsByTagName("ALL_LEAVE_CODE").length;
	var selectdiv=document.getElementById('leave_purp');
	if(res2.getElementsByTagName("status")[0].firstChild.nodeValue=="success"){
		listOpt=document.createElement("option");
		selectdiv.length=0;
		selectdiv.appendChild(listOpt);
		listOpt.text="select";
		listOpt.value="select";
		for(var i=0; i<len; i++){
			listOpt=document.createElement("option");
			selectdiv.appendChild(listOpt);			
			listOpt.text=res2.getElementsByTagName("ALL_TYPE_NAME")[i].firstChild.nodeValue;
			listOpt.value=res2.getElementsByTagName("ALL_LEAVE_CODE")[i].firstChild.nodeValue;
		}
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
    document.leave_extend.eid.focus();

}

function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

	//callServer('Get', 'null');

}
/*function getEmpdetail(req){	
	if (req.readyState == 4) {
		if (req.status == 200) {
			var respons = req.responseXML.getElementsByTagName("response")[0];
			var flag = respons.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if(flag=="Success"){
				document.getElementById('ename').value=respons.getElementsByTagName("empn")[0].firstChild.nodeValue;
				document.getElementById('edesg').value=respons.getElementsByTagName("Designation")[0].firstChild.nodeValue;				
			}else{
				alert("Loading failure");				
			}
		}		
	}	
}*/
function empdetail() {
    var xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    empn = document.getElementById("eid").value;
	var offid = document.getElementById("offid").value;
	document.getElementById("leaveReqId").length=1;
	document.getElementById("leaveReqId").selected=0;
	document.getElementById("dolApp").value="";	
	try{
		document.getElementById("tblList").innerHTML="";
	}catch(e){
		document.getElementById("tblList").innerText="";
	}	
	document.getElementById("leave_purp").length=1;
	document.getElementById("leave_purp").selected=0;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function() {
            if (xmlhttp.readyState == 4) {
                if (xmlhttp.status == 200) {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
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
	if (empn == "") {
	} else {		
		var req=getTransport();
		var urlhh = "../../../../Leave_extension_update?command=loadleavereqid&employeeid="+empn;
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
				var selectdiv=document.getElementById('leaveReqId');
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
var req1="";
function leaveDetails(){
	cleardetails();
	var empn = document.getElementById("eid").value;
	var leave_req_id=document.getElementById('leaveReqId').value;
	url="../../../../Leave_extension_update?command=list&employId="+empn+"&leaveReqId="+leave_req_id;
	req1=getTransport();
	req1.open("GET",url,true);        
	req1.onreadystatechange=function(){
		 viewResponse(req1);
	 };   
	 req1.send(null);
}
var statusflag=false;
function viewResponse(req){
	 if(req.readyState==4){ 
        if(req.status==200){
        var response1="";
        response=req.responseXML.getElementsByTagName("root")[0];        	
        changepagesize();			
        statusflag=true;
        }
    }
}

function clearAll() {
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
	document.getElementById('leaveReqId').length=1;
	document.getElementById('leaveReqId').selectedIndex=0;
	cleardetails();
}
function cleardetails(){
	document.leave_extend.dolApp.value = "";
	document.leave_extend.appldate.value = "";
	document.getElementById('leaveExtension').selectedIndex=0;
	document.getElementById('leaveExtension').length=1;
	document.getElementById('leave_purp').selectedIndex=0;
	document.getElementById('leave_purp').length=1;
	document.leave_extend.extendFromdate.value = "";
	document.leave_extend.no_of_days.value = "";
	document.leave_extend.todate.value="";
	document.leave_extend.sufixdays.value = "";
	var tlist = document.getElementById("tblList");
	try{
		tlist.innerHTML="";
	}catch(e){
		tlist.innerText="";
	}
	var tblExt = document.getElementById("tblExt");
	try{
		tblExt.innerHTML="";
	}catch(e){
		tblExt.innerText="";
	}
	document.getElementById('appldate').disabled=false;
	document.getElementById('leave_purp').disabled=false;
	document.getElementById('extendFromdate').disabled=true;
	document.getElementById('no_of_days').disabled=false;
	document.getElementById('todate').disabled=true;
	document.getElementById('sufixdays').disabled=false;
	document.getElementById('CmdUpdate').disabled=false;
	document.getElementById('CmdDelete').disabled=false;
	document.leave_extend.total_no_of_days.value ="";
	document.leave_extend.mcattach.disabled=false;
	document.leave_extend.mcattach[0].checked=true;
	document.leave_extend.mcattach[1].checked=false;
}
function checkNull() {

	if (document.leave_extend.eid.value == "") {
		alert("Select The Employee Id");
		return false;
	}
	if(document.leave_extend.leaveReqId.value=="select"){
		alert("Select The Leave Request Id");
		return false;
	}
	if (document.leave_extend.appldate.value == "") {
		alert("Select The Date of extension period ");
		return false;
	}
	if (document.leave_extend.leaveExtension.value=="select") {
		alert("Select Extension Id");
		return false;
	}
	if(document.leave_extend.leave_purp.value=="select"){
		alert("Select The Leave Type");
		return false;
	}
	if (document.leave_extend.extendFromdate.value == "") {
		alert("Select The From Date ");
		return false;
	}
	if (document.leave_extend.no_of_days.value == "") {
		alert("Select The No of Days");
		return false;
	}	
	return true;

}
function datcheck(){
	var ret=false;
	if (document.leave_extend.appldate.value!="") {		
		if(checkfromdt(document.leave_extend.appldate)==true){
			ret=true;
			return checkdt(document.leave_extend.appldate);
		}
		if(checkfromdt(document.leave_extend.appldate)==false){			
			ret=false;
		}
	}	
	return ret;
}
function datcheck1(){
	var ret=false;
	if(document.leave_extend.extendFromdate.value!=""){		
		if(checkcurdt(document.leave_extend.extendFromdate)==true){
			ret=true;
			return checkdt(document.leave_extend.extendFromdate);
		}
		if(checkcurdt(document.leave_extend.extendFromdate)==false){			
			ret=false;
		}
	}
	return ret;
}
function leaveExtensionDetail(){
	var eid1 = document.leave_extend.eid.value;
	var leaveReqId = document.leave_extend.leaveReqId.value;
	var leaveExt=document.leave_extend.leaveExtension.value;
	var req = getTransport();
	url="../../../../Leave_extension_update?command=leaveDetail" + "&employId="
	+ eid1 +"&leaveReqId=" + leaveReqId + "&leaveExt=" + leaveExt;
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		detailResponse(req);
	};
	req.send(null);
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
		document.getElementById('appldate').value=response.getElementsByTagName("DATE_EXTENSION_PERIOD")[0].firstChild.nodeValue;
		document.getElementById('leave_purp').value=response.getElementsByTagName("LEAVE_TYPE")[0].firstChild.nodeValue;
		/*var l=document.getElementById("leave_purp").length;
		alert("alert1 "+response.getElementsByTagName("LEAVE_TYPE")[0].firstChild.nodeValue);
		for(var k=0;k<l;k++){
			alert("alert2 "+response.getElementsByTagName("LEAVE_TYPE")[0].firstChild.nodeValue);
			if(response.getElementsByTagName("LEAVE_TYPE")[0].firstChild.nodeValue==document.getElementById("leave_purp")[k].value){
				document.getElementById("leave_purp")[k].selected=true;				
				break;
			}						
		}*/
		document.getElementById('extendFromdate').value=response.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
		document.getElementById('no_of_days').value=response.getElementsByTagName("NO_DAYS")[0].firstChild.nodeValue;
		document.getElementById('todate').value=response.getElementsByTagName("EXTN_REQ_DATE")[0].firstChild.nodeValue;
		document.getElementById('total_no_of_days').value=response.getElementsByTagName("TOTAL_NO_DAYS_INCL_EXTN")[0].firstChild.nodeValue;
		document.getElementById('sufixdays').value=response.getElementsByTagName("SUFFIX_DAYS")[0].firstChild.nodeValue;
		if(response.getElementsByTagName("MC_ATTACHED")[0].firstChild.nodeValue=="y"){
			document.leave_extend.mcattach[0].checked=true;
		}else{
			document.leave_extend.mcattach[1].checked=true;
		}
		var process=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;		
		if(process=="FR"){
			document.getElementById('appldate').disabled=true;
			document.getElementById('leave_purp').disabled=true;
			document.getElementById('extendFromdate').disabled=true;
			document.getElementById('no_of_days').disabled=true;
			document.leave_extend.total_no_of_days.disabled=true;
			document.getElementById('todate').disabled=true;
			document.getElementById('sufixdays').disabled=true;
			document.leave_extend.mcattach.disabled=true;
			document.getElementById('CmdUpdate').disabled=true;
			document.getElementById('CmdDelete').disabled=true;		
			alert("This extension id has been validated");
		}else{
			document.getElementById('appldate').disabled=false;
			document.getElementById('leave_purp').disabled=false;			
			document.getElementById('no_of_days').disabled=false;			
			document.getElementById('sufixdays').disabled=false;
			document.leave_extend.mcattach.disabled=false;
			document.getElementById('CmdUpdate').disabled=false;
			document.getElementById('CmdDelete').disabled=false;
		}
	}else{
		alert("Extension details does not exist for this leave request id");
	}
}

function callServer(command, param) {

	var offid1 = document.leave_extend.offid.value;
	var eid1 = document.leave_extend.eid.value;
	var leaveReqId = document.leave_extend.leaveReqId.value;
	var leaveExtension=document.leave_extend.leaveExtension.value;
	var appldate = document.leave_extend.appldate.value;	
	var leave_purp = document.leave_extend.leave_purp.value;
	var daysFrom = document.leave_extend.extendFromdate.value;
	var nodays = document.leave_extend.no_of_days.value;
	var todate = document.leave_extend.todate.value;
	var sufixdays = document.leave_extend.sufixdays.value;
	var total_no_of_days = document.leave_extend.total_no_of_days.value;
	var mcattach="";
	for (var i=0; i < document.leave_extend.mcattach.length; i++){
	   if (document.leave_extend.mcattach[i].checked){
	      mcattach = document.leave_extend.mcattach[i].value;
	      }
	   }	
	if (sufixdays=="") {
		sufixdays="0";		
	}
	if(command == "Update"){
		var flag = checkNull();
		var flag2 = datcheck();
		var flag3 = datcheck1();
		if ((flag)&&(flag2)&&(flag3)) {

			url = "../../../../Leave_extension_update?command=Update" + "&employId="
					+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId+"&leaveExtension="+leaveExtension 
					+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
					+ "&nodays=" + nodays + "&appldate=" + appldate
					+ "&todate=" + todate+ "&sufixdays=" +sufixdays
					+ "&total_no_of_days="+total_no_of_days+"&mcattach="+mcattach;			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	}else if (command == "Delete") {
		var flag = checkNull();
		if (flag) {

			url = "../../../../Leave_extension_update?command=delete" + "&employId="
					+ eid1 + "&leaveReqId=" + leaveReqId + "&leaveExtension="+leaveExtension;			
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
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Updated Successfully");
			clearAll();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue == "del"){
			alert("Records Deleted Successfully");
			clearAll();
			return;
		}else if (res == "Notadded") {
			alert("Data already deleted");
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="remainDays"){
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
	var extenday=document.getElementById('no_of_days').value;
	var extenId=document.getElementById('leaveExtension').value;
	if(leaveType=="select"){
		alert("please select leave type");
	}else{
		var url="../../../../Leave_extension_update?command=dayscount&employeeId="+employeeId+"&leaveType="+leaveType+"&extenday="+extenday+"&extenId="+extenId;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	
}
function changeToDate(maxday,pre_max){
	var isavail = true;
	var sp=new Array();
	var month=0,day=0,year=0;
	var num=document.getElementById('no_of_days').value;
	num=parseInt(num);	
	var dat=document.getElementById('extendFromdate').value;
	var my_selection=document.leave_extend.leave_purp.value;
	if(my_selection=='EL'){
		if(maxday<0||(maxday<num)){
			isavail=false;
			alert("No leave balance for this leave type or extension day should be less than "+maxday);
		}else{
			isavail=true;
		}
	}
	if(isavail){
		if(isNaN(num)||(num<=0)||(num=="")||(dat=="")){
			alert("No of extension day should be greater than zero ");
			document.getElementById('no_of_days').value="";
			//document.getElementById('no_of_days').focus();
		}else{			
			//var my_selection=document.leave_extend.leave_purp.value;			 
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
					document.getElementById('dathid').value=tr.cells[4].firstChild.nodeValue;
					document.getElementById('first_total').value=parseInt(tr.cells[5].firstChild.nodeValue);		   		
				}else if(i==(eleme-1)){
					var tr1=element.rows[i];
					var total=parseInt(document.getElementById("no_of_days").value)+parseInt(pre_max);				
					document.getElementById('total_no_of_days').value=total;				
					document.getElementById('dathid').value=tr1.cells[4].firstChild.nodeValue;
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
}