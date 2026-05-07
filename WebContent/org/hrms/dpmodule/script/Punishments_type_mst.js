var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;

function loadvalue(empid) {
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	document.Old_Pay_Scale.scale_Code.disabled = true;
	document.Old_Pay_Scale.scale_Code.value = rcells.item(1).firstChild.nodeValue;
	document.Old_Pay_Scale.old_scale.value = rcells.item(2).firstChild.nodeValue;
	//alert(rcells.item(3).lastChild.value);
	document.Old_Pay_Scale.list_seq.value = rcells.item(3).firstChild.nodeValue;
//	var n=loadband();
//	//alert(n);
//	if(n==true)
//	{
//		document.Old_Pay_Scale.fin_year.value = rcells.item(3).lastChild.value;
//	}
	
	 //document.getElementById("fin_year").options[0].selected=rcells.item(3).lastChild.value;
	// alert("4 value "+rcells.item(4).lastChild.value);
	document.Old_Pay_Scale.add.disabled = true;
	document.Old_Pay_Scale.update.disabled = false;
	document.Old_Pay_Scale.delete1.disabled = false;
	document.Old_Pay_Scale.validate.disabled = false;

}


function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}
function getxmlhttpObject() {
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
	var len = response.getElementsByTagName("old_payscale_code").length;
	// alert("length"+len);
	var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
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
function changepage() {

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("PUNISHMENT_TYPE_ID").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{

	for ( var i = ll; i <=ul; i++) {

		var PUNISHMENT_TYPE_ID = response.getElementsByTagName("PUNISHMENT_TYPE_ID")[i].firstChild.nodeValue;
		var PUNISHMENT_DESC = response
				.getElementsByTagName("PUNISHMENT_DESC")[i].firstChild.nodeValue;
		if(PUNISHMENT_DESC=="null")
			{
			PUNISHMENT_DESC="";
			}
		var LIST_SEQ_NO = response.getElementsByTagName("LIST_SEQ_NO")[i].firstChild.nodeValue;
		//var gradepay = response.getElementsByTagName("gradepay")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;
	
		//alert(PAY_BAND_CODE);
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "DISABLE") {
			var am = document.createTextNode("Validated");
			td.appendChild(am);
			tr.appendChild(td);
		} else if (view == "ENABLE") {

			var url = "javascript:loadvalue('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(PUNISHMENT_TYPE_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(PUNISHMENT_DESC);
		td2.appendChild(tdesc);
		
//		var scid = document.createElement("TEXT");
//		scid.type = "hidden";
//		scid.name = "hidd";
//		scid.id = "hidd";
//		scid.value = PAY_BAND_CODE;
//		td2.appendChild(scid);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(LIST_SEQ_NO);
		td3.appendChild(grad);
		tr.appendChild(td3);
		/*
		 * 
		 * var sch_id=document.createElement("input"); sch_id.type="text";
		 * sch_id.name="adjyear"; sch_id.value=adjyear;
		 */
		// var td4 = document.createElement("TD");
//		var sch_id = document.createElement("TEXT");
//		sch_id.type = "hidden";
//		sch_id.name = "hidd";
//		sch_id.id = "hidd";
//		sch_id.value = parseInt(gradepay_code);
//		// alert("grad value is"+gradepay_code);
//
//		// var code = document.createTextNode(gradepay_code);
//		td3.appendChild(sch_id);
		// tr.appendChild(td4);

		tlist.appendChild(tr);

		seq++;
	}
	}
	catch(err)
	{
		//err
	}

	document.Old_Pay_Scale.scale_Code.focus();
	document.Old_Pay_Scale.update.disabled = true;
	document.Old_Pay_Scale.delete1.disabled = true;
	document.Old_Pay_Scale.validate.disabled = true;

}
function stateChanged() {

	
	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "get") {
				if (flag == 'success') {
					
					changepagesize();
					changepage();

				} else {

					document.getElementById("scale_Code").value = "";
					document.getElementById("old_scale").value = "";
					alert("Failure in loading values");
				}

			} else if (command == "Add") {
				if (flag == 'success') {

					changepage();

					document.Old_Pay_Scale.update.disabled = true;
					document.Old_Pay_Scale.delete1.disabled = true;
					alert("Added Successfully");
					clear1();

				} else if (flag == 'same')
					alert("Record Already Exists");
				else
					alert("Record not Saved");

			} else if (command == "Update") {
				if (flag == 'success') {
					changepage();
					alert("Update Successfully");
					document.Old_Pay_Scale.update.disabled = true;
					document.Old_Pay_Scale.delete1.disabled = true;

					document.Old_Pay_Scale.scale_Code.disabled = false;
					document.Old_Pay_Scale.validate.disabled = true;
					clear1();

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					document.Old_Pay_Scale.scale_Code.disabled = false;
					document.Old_Pay_Scale.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					document.Old_Pay_Scale.update.disabled = true;
					document.Old_Pay_Scale.delete1.disabled = true;
					document.Old_Pay_Scale.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					changepage();

					document.Old_Pay_Scale.scale_Code.disabled = false;
					document.Old_Pay_Scale.validate.disabled = true;

					alert("validated Successfully");

					clear1();
					document.Old_Pay_Scale.update.disabled = true;
					document.Old_Pay_Scale.delete1.disabled = true;
					document.Old_Pay_Scale.add.disabled = false;

				} else {
					alert("Validation Failure");
				}

			} else if (command == "print") {

				if (flag == 'success') {

					alert("Report  Successfully Generated");

				} else {
					alert("Sorry! Report Generation Failure ");
				}

			}

		}
	}

}
function clear1() {
	document.Old_Pay_Scale.scale_Code.value = "";
	document.Old_Pay_Scale.old_scale.value = "";
	document.Old_Pay_Scale.list_seq.value = "";
	//document.Old_Pay_Scale.fin_year.selectedIndex = 0;
	//document.Old_Pay_Scale.payband.selectedIndex=0;
	document.Old_Pay_Scale.scale_Code.focus();
	document.Old_Pay_Scale.scale_Code.disabled = false;
	document.Old_Pay_Scale.add.disabled = false;
	document.Old_Pay_Scale.update.disabled = true;
	document.Old_Pay_Scale.delete1.disabled = true;
	document.Old_Pay_Scale.validate.disabled = true;
	call("get");

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var scale_Code = 0, old_scale;
	var url = "";
	if (command == "Add") {

		scale_Code = document.getElementById("scale_Code").value;

		old_scale = document.getElementById("old_scale").value;
		var opt = document.getElementById("list_seq").value;
		if (document.Old_Pay_Scale.scale_Code.value == "") {
			alert("Enter Punishment Type Code");
			document.getElementById("scale_Code").focus();
		} else if (document.Old_Pay_Scale.old_scale.value == "") {
			alert("Enter Punishment Type Description");
			document.getElementById("old_scale").focus();
		} else if (document.getElementById("list_seq").value == 0) {
			alert("please Enter List Sequence No");
			document.getElementById("list_seq").focus();

		} else {
			scale_Code = document.getElementById("scale_Code").value;

			old_scale = document.getElementById("old_scale").value;
			var opt = document.getElementById("list_seq").value;

			url = "../../../../Punishments_type_mst?command=Add&old_scale="
					+ old_scale + "&scale_Code=" + scale_Code + "&payscale="
					+ opt;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		scale_Code = document.getElementById("scale_Code").value;
		old_scale = document.getElementById("old_scale").value;
		var n = 0;
		if (document.getElementById("list_seq").value == "") {
			alert("please Enter List Sequence No");
			document.getElementById("list_seq").focus();

		} else {

			var opt = document.getElementById("list_seq").value;
			url = "../../../../Punishments_type_mst?command=Update&old_scale="
					+ old_scale + "&scale_Code=" + scale_Code + "&payscale="
					+ opt;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}

	} else if (command == "Delete") {
		scale_Code = document.getElementById("scale_Code").value;
		old_scale = document.getElementById("old_scale").value;

		url = "../../../../Punishments_type_mst?command=Delete&tid1=" + scale_Code;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {

		document.Old_Pay_Scale.old_scale.focus();
		url = "../../../../Punishments_type_mst?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		scale_Code = document.getElementById("scale_Code").value;
		old_scale = document.getElementById("old_scale").value;

		url = "../../../../Punishments_type_mst?command=validate&tid1="
				+ scale_Code;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.Old_Pay_Scale.action = "../../../../Punishments_type_mst_report?type="
				+ cmbReportType;
		document.Old_Pay_Scale.method = "POST";
		document.Old_Pay_Scale.submit();
		return true;

	}

}