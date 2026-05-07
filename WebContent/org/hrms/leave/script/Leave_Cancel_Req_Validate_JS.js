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
var maxdays=0;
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
		changepageupdate();
	}

}

function changepageupdate(){
	var resp=response.getElementsByTagName("response")[2];
	//var len = resp.getElementsByTagName("LEAVE_APPLN_SLNO").length;		
	if(resp.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
	{
		try{
//			document.getElementById("CmdValidate").disabled=false;
//			document.getElementById("Cmddelete").disabled=false;
			document.getElementById("CmdAdd").disabled=false;
		document.getElementById('leaveExtension').value=resp.getElementsByTagName("CANCEL_REQ_ID")[0].firstChild.nodeValue;
		document.getElementById("appldate").value=resp.getElementsByTagName("CANCEL_REQ_DATE")[0].firstChild.nodeValue;
		
		
		
		document.getElementById("extendFromdate").value=resp.getElementsByTagName("CANCEL_FROM")[0].firstChild.nodeValue;
		document.getElementById("todate").value=resp.getElementsByTagName("CANCEL_TO")[0].firstChild.nodeValue;
		document.getElementById("no_of_days").value=resp.getElementsByTagName("NO_OF_DAYS_CANCEL")[0].firstChild.nodeValue;
		document.getElementById("leave_purp").value=resp.getElementsByTagName("LEAVE_TYPE_ID")[0].firstChild.nodeValue;
		document.getElementById("remarks").value=resp.getElementsByTagName("REASON_FOR_CANCEL")[0].firstChild.nodeValue;
		var dt=resp.getElementsByTagName("PARTIAL_FULL_CANCEL")[0].firstChild.nodeValue;
		for(var i=0;i<2;i++)
			{
			if(document.leave_extend.type[i].value==dt)
				{
				document.leave_extend.type[i].checked=true;
				}
			}
		}catch(dd)
		{
			alert("There is No Request Entry Found!");
//			document.getElementById("CmdValidate").disabled=true;
//			document.getElementById("Cmddelete").disabled=true;
////			document.getElementById("CmdAdd").disabled=true;
			
			
			
			
		}
	}
}
function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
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
		//alert(resp.getElementsByTagName("FROM_DATE")[len-1].firstChild.nodeValue);
		document.getElementById('fromdathidd').value=resp.getElementsByTagName("FROM_DATE")[len-1].firstChild.nodeValue;
		var from=resp.getElementsByTagName("TO_DATE")[len-1].firstChild.nodeValue;
		fromDat(from);
	for ( var i = ll; i < ul; i++) {		
		var slNo=resp.getElementsByTagName("LEAVE_APPLN_SLNO")[i].firstChild.nodeValue;
		var leave_type=resp.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
		var leave_typeName=resp.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
		var from=resp.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var to=resp.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday=resp.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
		var stat=resp.getElementsByTagName("LEAVE_APPL_STATUS_ID")[i].firstChild.nodeValue;
		if(stat=="SAN"){
			stat="Sanctioned";
			
		}else
			{
			stat="Yet to be Sanctioned";
			}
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
		
		var td6=document.createElement("TD");
		var stat=document.createTextNode(stat);
		td6.appendChild(stat);
		tr.appendChild(td6);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td1);
			vartab.appendChild(td4);
			vartab.appendChild(td40);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td5);
			vartab.appendChild(td6);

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
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
			  iframe.innerText="There is No Data to Display";
         else
           
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}			
	//leaveTypeLoad();	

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
		document.getElementById('fromdathidd').value=resp.getElementsByTagName("FROM_DATE")[len-1].firstChild.nodeValue;
		document.getElementById("dolApp").value=resp.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
		var from=resp.getElementsByTagName("TO_DATE")[len-1].firstChild.nodeValue;
		fromDat(from);		
	for ( var i = ll; i < ul; i++) {		
		var slNo=resp.getElementsByTagName("LEAVE_APPLN_SLNO")[i].firstChild.nodeValue;
		var leave_type=resp.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
		var leave_typeName=resp.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
		var from=resp.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var to=resp.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		var noday=resp.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;	
		var stat=resp.getElementsByTagName("LEAVE_APPL_STATUS_ID")[i].firstChild.nodeValue;		
		if(stat=='SAN')
			{
			stat="Sanctioned";
			}else
				{
				stat="To be sanctioned";
				}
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
		var td6=document.createElement("TD");
		var stat=document.createTextNode(stat);
		td6.appendChild(stat);
		tr.appendChild(td6);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td1);
			vartab.appendChild(td4);
			vartab.appendChild(td40);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td5);
			vartab.appendChild(td6);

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
		 if(navigator.appName.indexOf('Microsoft')!=-1){
             iframe.innerText="There is No Data to Display";
		 }else{
             //iframe.innerText="There is No Data to Display";
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
		 }
	}			
	leaveTypeLoad();	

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
	var resp=response.getElementsByTagName("response")[0];	
	var len=resp.getElementsByTagName("ALL_LEAVE_CODE").length;	
	var selectdiv=document.getElementById('leave_purp');
	var listOpt=document.createElement("option");
	selectdiv.length=0;
	selectdiv.appendChild(listOpt);
	listOpt.text="select";
	listOpt.value="select";
	for(var i=0; i<len; i++){
		listOpt=document.createElement("option");
		selectdiv.appendChild(listOpt);
		listOpt.text=resp.getElementsByTagName("ALL_TYPE_NAME")[i].firstChild.nodeValue;
		listOpt.value=resp.getElementsByTagName("ALL_LEAVE_CODE")[i].firstChild.nodeValue;
		//maxdays=resp.getElementsByTagName("MAX_DAYS_ALLOWED")[i].firstChild.nodeValue;
	}	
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
                        met();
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
		var urlhh = "../../../../Leave_Cancel_req?command=loadleavereqid&employeeid="+empn;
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

function leaveDetails(){
	var empn = document.getElementById("eid").value;
	var leave_req_id=document.getElementById('leaveReqId').value;
	url="../../../../Leave_Cancel_req?command=list_approve&employId="+empn+"&leaveReqId="+leave_req_id;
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
       	response=req.responseXML.getElementsByTagName("root")[0];        	
          	changepagesize();
			//changepage();
           statusflag=true;
        }
    }
}

function clearAll() {
	location.reload(true);
/*	document.getElementById('eid').value ="";
	document.getElementById('ename').value ="";
	document.getElementById('edesg').value ="";
	document.getElementById('leaveReqId').length=1;
	document.getElementById('leaveReqId').selectedIndex=0;
	document.leave_extend.dolApp.value ="";
	document.leave_extend.appldate.value ="";
	document.getElementById('leave_purp').selectedIndex=0;
	document.getElementById('leave_purp').length=1;
	document.leave_extend.extendFromdate.value ="";
	document.leave_extend.no_of_days.value ="";
	document.leave_extend.todate.value="";
	document.leave_extend.sufixdays.value ="";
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
	document.leave_extend.total_no_of_days.value ="";
	document.leave_extend.mcattach.disabled=false;
	document.leave_extend.mcattach[0].checked=true;
	document.leave_extend.mcattach[1].checked=false;*/

}
function checkNull() {

	if (document.leave_extend.eid.value=="") {
		alert("Select The Employee Id");
		return false;
	}
	if(document.leave_extend.leaveReqId.value=="select"){
		alert("Select The Leave Request Id");
		return false;
	}
	if (document.leave_extend.appldate.value=="") {
		alert("Select The Date of extension period ");
		return false;
	}	
	if(document.leave_extend.leave_purp.value=="select"){
		alert("Select The Leave Type");
		return false;
	}
	if (document.leave_extend.extendFromdate.value=="") {
		alert("Select The From Date ");
		return false;
	}
	
	if (document.leave_extend.no_of_days.value=="") {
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
function cleardata()
{
	
	document.leave_extend.appldate.value="";
	document.leave_extend.extendFromdate.value="";
	document.leave_extend.no_of_days.value="";
	document.leave_extend.todate.value="";
	document.leave_extend.remarks.value="";
}
function callServer(command, param) {

	var offid1 = document.leave_extend.offid.value;
	var eid1 = document.leave_extend.eid.value;
	var leaveReqId = document.leave_extend.leaveReqId.value;
	var appldate = document.leave_extend.appldate.value;	
	var leave_purp = document.leave_extend.leave_purp.value;
	var daysFrom = document.leave_extend.extendFromdate.value;
	var nodays = document.leave_extend.no_of_days.value;
	
	var todate = document.leave_extend.todate.value;
	var type_sele="";
	for(var i=0;i<2;i++)
		{
		if(document.leave_extend.type[i].checked==true)
			{
			type_sele=document.leave_extend.type[i].value;
			}
		}
	var remarks=document.leave_extend.remarks.value;
	//var sufixdays = document.leave_extend.sufixdays.value;
//	var total_no_of_days = document.leave_extend.total_no_of_days.value;
//	var first_total = document.leave_extend.first_total.value;
//	var taken = document.leave_extend.taken.value;
//	var mcattach="";
//	for (var i=0; i < document.leave_extend.mcattach.length; i++){
//	   if (document.leave_extend.mcattach[i].checked){
//	      mcattach = document.leave_extend.mcattach[i].value;
//	      }
//	   }	
//	if (sufixdays=="") {
//		sufixdays="0";		
//	}	
	if (command == "Add") {
		//var flag = checkNull();
	//	var flag2 = datcheck();
		//var flag3 = datcheck1();		
		//if ((flag)&&(flag2)&&(flag3)) {			
			url = "../../../../Leave_Cancel_req?command=Add" + "&employId="
					+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId 
					+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
					+ "&nodays=" + nodays + "&appldate=" + appldate
					+ "&todate=" + todate+"&type_sele="+type_sele+"&remarks="+remarks;		
			
			//alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		//}

	} else 	if (command == "Update") {
		var req_id=document.leave_extend.leaveExtension.value;
		//var flag = checkNull();
		//	var flag2 = datcheck();
			//var flag3 = datcheck1();		
			//if ((flag)&&(flag2)&&(flag3)) {			
				url = "../../../../Leave_Cancel_req?command=Cancel_Update" + "&employId="
						+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId 
						+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
						+ "&nodays=" + nodays + "&appldate=" + appldate
						+ "&todate=" + todate+"&type_sele="+type_sele+"&remarks="+remarks+"&req_id="+req_id;		
				
				//alert(url);
				var req = getTransport();
				req.open("GET", url, true);
				req.onreadystatechange = function() {
					processResponse(req);
				};
				req.send(null);
			//}

		} else 	if (command == "Delete") {
			var req_id=document.leave_extend.leaveExtension.value;
			//var flag = checkNull();
			//	var flag2 = datcheck();
				//var flag3 = datcheck1();		
				//if ((flag)&&(flag2)&&(flag3)) {			
					url = "../../../../Leave_Cancel_req?command=Cancel_Delete" + "&employId="
							+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId 
							+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
							+ "&nodays=" + nodays + "&appldate=" + appldate
							+ "&todate=" + todate+"&type_sele="+type_sele+"&remarks="+remarks+"&req_id="+req_id;		
					
					//alert(url);
					var req = getTransport();
					req.open("GET", url, true);
					req.onreadystatechange = function() {
						processResponse(req);
					};
					req.send(null);
				//}

			} else 	if (command == "Validate") {
				var req_id=document.leave_extend.leaveExtension.value;
				//var flag = checkNull();
				//	var flag2 = datcheck();
					//var flag3 = datcheck1();		
					//if ((flag)&&(flag2)&&(flag3)) {			
						url = "../../../../Leave_Cancel_req?command=Cancel_Validate" + "&employId="
								+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId 
								+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
								+ "&nodays=" + nodays + "&appldate=" + appldate
								+ "&todate=" + todate+"&type_sele="+type_sele+"&remarks="+remarks+"&req_id="+req_id;		
						
						//alert(url);
						var req = getTransport();
						req.open("GET", url, true);
						req.onreadystatechange = function() {
							processResponse(req);
						};
						req.send(null);
					//}

				} else 	if (command == "Approve") {
					var req_id=document.leave_extend.leaveExtension.value;
					//var flag = checkNull();
					//	var flag2 = datcheck();
						//var flag3 = datcheck1();		
						//if ((flag)&&(flag2)&&(flag3)) {			
							url = "../../../../Leave_Cancel_req?command=Cancel_Approve" + "&employId="
									+ eid1 + "&officeId=" + offid1 + "&leaveReqId=" + leaveReqId 
									+ "&leaveType=" + leave_purp + "&daysFrom=" + daysFrom
									+ "&nodays=" + nodays + "&appldate=" + appldate
									+ "&todate=" + todate+"&type_sele="+type_sele+"&remarks="+remarks+"&req_id="+req_id;		
							
						//	alert(url);
							var req = getTransport();
							req.open("GET", url, true);
							req.onreadystatechange = function() {
								processResponse(req);
							};
							req.send(null);
						//}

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
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded") {
			alert("Data already added");
			clearAll();
			return;
		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="previous"){
			alert("Please Validate previous Extension for this Employee");
			clearAll();
			return;
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update") {
			alert("Records Updated Successfully");
			clearAll();
			return;
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete") {
			alert("Records Deleted Successfully");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Validate") {
			alert("Records Validated Successfully");
			clearAll();
			return;
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Approve") {
			alert("Leave Request has been Approved Successfully");
			clearAll();
			return;
		}
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="remainDays"){
			maxdays=response.getElementsByTagName("remainingDays")[0].firstChild.nodeValue;
			pre_max=response.getElementsByTagName("maxDays")[0].firstChild.nodeValue;
			changeToDate(maxdays,pre_max);
			return;
		}
	}else if (res == "DATE_PROB") {
		alert("Please Check Your Date Entry");
	}else if (res == "already") {
		alert("Leave Cancel Request Already Exist!");
	}else
		{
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
	var old_to_date=document.getElementById('extendFromdate').value;
	var no=document.getElementById('no_of_days').value;
	if(no==0)
	{
		alert("please Enter Valid No Of days");
		return false;
	}
	else
	{
		no=parseInt(no)-1;
	}
	if(old_to_date!="" && no!="")
	{
		var  to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date+"&no_of_day="+no ;
		var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}	to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				if (to_dt_ajax_obj.status == 200) {
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					//alert(cmd);
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						//alert("flag success");
						if(cmd=="to_dt_find_old")
						{
							//alert("command ok");
							document.getElementById('todate').value = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
						}
					}
				}
			}
		};
		to_dt_ajax_obj.open("GET", to_dth, true);
		to_dt_ajax_obj.send(null);		


	}
}
function changeToDate(maxday,pre_max)
{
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
				if(ltype==my_selection)
				{
					var total=parseInt(document.getElementById("no_of_days").value,10)+parseInt(pre_max,10);				
					document.getElementById('total_no_of_days').value=total;				
					document.getElementById('dathid').value=tr.cells[4].firstChild.nodeValue;
					document.getElementById('first_total').value=parseInt(tr.cells[5].firstChild.nodeValue,10);		   		
				}else if(i==(eleme-1))
				{
					var tr1=element.rows[i];
					var total=parseInt(document.getElementById("no_of_days").value)+parseInt(pre_max,10);				
					document.getElementById('total_no_of_days').value=total;				
					document.getElementById('dathid').value=tr1.cells[4].firstChild.nodeValue;
					document.getElementById('first_total').value=tr1.cells[5].firstChild.nodeValue;
				}
			}
			day=parseInt(dat.substring(0,3));
			if(day==0)day=parseInt(dat.substring(1,3));		
			sp=dat.split("/");		
			month=parseInt(sp[1],10);
			year=parseInt(sp[2],10);		
			num=parseInt(num,10)-1;		
			var d = new Date(dat);
			//alert("getDate "+d.setDate(d.getDate()+num));
			d.setFullYear(year, month-1, day+num);		
			
			var dds=d.getDate();
			var mms=d.getMonth()+1;
			var ddl=dds.toString().length;
			//alert(ddl+"  ddl.length");
			var mml=mms.toString().length;
			//alert(mml+"  mml.length");
			var ddstr="";
			var mmstr="";
			if(ddl==1)
				{
				ddstr="0"+dds;
				}else
					{
					ddstr=dds;
					}
			if(mml==1)
				{
				mmstr="0"+mms;
				}else
					{
					mmstr=mms;
					}
			document.getElementById('todate').value=ddstr+"/"+mmstr+"/"+d.getFullYear();
	//alert("day "+d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear());
			//document.getElementById('todate').value=d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear();
		}
	}
}
function fromDat(dat)
{
	var sp=new Array();
	var month=0,day=0,year=0;	
	day=parseInt(dat.substring(0,3));
	if(day==0)day=parseInt(dat.substring(1,3));		
	sp=dat.split("/");		
	month=parseInt(sp[1]);
	year=parseInt(sp[2]);			
	var d = new Date(dat);
	//alert("getDate "+d.setDate(d.getDate()+num));
	d.setFullYear(year, month-1, day+1);		
	//alert("day "+d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear());
	//alert(d.getDate());
	var dds=d.getDate();
	var mms=d.getMonth()+1;
	var ddl=dds.toString().length;
	//alert(ddl+"  ddl.length");
	var mml=mms.toString().length;
	//alert(mml+"  mml.length");
	var ddstr="";
	var mmstr="";
	if(ddl==1)
		{
		ddstr="0"+dds;
		}else
			{
			ddstr=dds;
			}
	if(mml==1)
		{
		mmstr="0"+mms;
		}else
			{
			mmstr=mms;
			}
	//alert(ddstr+"/"+mmstr+"/"+d.getFullYear());
	//document.getElementById('extendFromdate').value=ddstr+"/"+mmstr+"/"+d.getFullYear();
	//document.getElementById('extendFromdate').value=d.getDate()+"/0"+(d.getMonth()+1)+"/"+d.getFullYear();
}