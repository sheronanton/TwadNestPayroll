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

function clearAll() {
	document.loan_rejection_reason.code.value = "";
	document.loan_rejection_reason.name.value = "";
	document.loan_rejection_reason.code.disabled = false;
	document.loan_rejection_reason.CmdAdd.disabled = false;
	document.loan_rejection_reason.CmdUpdate.disabled = true;
	document.loan_rejection_reason.CmdDelete.disabled = true;
	document.loan_rejection_reason.CmdValidate.disabled = true;

}

function Exit() {
	self.close();
}
function changepagesize() {

	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("code1").length;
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
function changepage() {

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	document.loan_rejection_reason.code.disabled = false;
	var len = response.getElementsByTagName("code1").length;
	if (response.getElementsByTagName("flag")[0].firstChild.nodeValue == "success") {
		var pageno = document.getElementById("cmbpage").value;

		var ul = 0, ll = 0;

		ul = pageno * pagesize;
		ll = ul - pagesize;

		for ( var i = ll; i < ul; i++) {

			var code = response.getElementsByTagName("code1")[i].firstChild.nodeValue;
			var name = response.getElementsByTagName("name1")[i].firstChild.nodeValue;

			var view = response.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;

			var tr = document.createElement("TR");
			tr.id = seq;
			var td = document.createElement("TD");
			var anc = document.createElement("A");

			if (view == "FR") {
				var am = document.createTextNode("Validated");
				td.appendChild(am);

				tr.appendChild(td);
			} else {

				var url = "javascript:loadValuesFromTable('" + seq + "')";
				anc.href = url;
				var edit = document.createTextNode("Edit");
				anc.appendChild(edit);
				td.appendChild(anc);
				var sch_id = document.createElement("TEXT");
				sch_id.type = "hidden";
				sch_id.name = "name" + seq;
				sch_id.id = "id" + seq;
				sch_id.value = "code=" + code;
				td.appendChild(sch_id);
				tr.appendChild(td);
				var cell = document.createElement("TD");
				var anc = document.createElement("A");
				var url = "javascript:loadValuesFromTable('" + code + "')";
				anc.href = url;
				var txtedit = document.createTextNode("Edit");
				anc.appendChild(txtedit);
				cell.appendChild(anc);
			}

			var td1 = document.createElement("TD");
			var tid = document.createTextNode(code);
			td1.appendChild(tid);
			tr.appendChild(td1);

			var td2 = document.createElement("TD");
			var tdesc = document.createTextNode(name);
			td2.appendChild(tdesc);
			tr.appendChild(td2);

			tlist.appendChild(tr);

			seq++;
		}
	} else {
		var iframe = document.getElementById("tblList");
		iframe.focus();
		if (navigator.appName.indexOf('Microsoft') != -1)
			iframe.innerHTML = "<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
		else
			iframe.innerText = "There is No Date to Display";
		iframe.innerHTML = "<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}

	document.loan_rejection_reason.CmdAdd.disabled = false;
	document.loan_rejection_reason.CmdUpdate.disabled = true;
	document.loan_rejection_reason.CmdDelete.disabled = true;
	document.loan_rejection_reason.CmdValidate.disabled = true;

}

function loadValuesFromTable(rid) {
	var r = document.getElementById(rid);
	var rcells = r.cells;
	var tbody = document.getElementById("tblList");
	var table = document.getElementById("Existing");

	document.loan_rejection_reason.code.value = rcells.item(1).firstChild.nodeValue;
	document.loan_rejection_reason.name.value = rcells.item(2).firstChild.nodeValue;

	document.loan_rejection_reason.code.disabled = true;

	document.loan_rejection_reason.CmdAdd.disabled = true;
	document.loan_rejection_reason.CmdUpdate.disabled = false;
	document.loan_rejection_reason.CmdDelete.disabled = false;
	document.loan_rejection_reason.CmdValidate.disabled = false;
	document.loan_rejection_reason.CmdDelete.focus();

}

function nullCheck() {

	if ((document.loan_rejection_reason.code.value == "")
			|| (document.loan_rejection_reason.code.value <= 0)) {
		alert("Please enter the Loan Rejection Reason code");
		document.loan_rejection_reason.code.focus();
		return false;
	}

	if ((document.loan_rejection_reason.name.value == "")
			|| (document.loan_rejection_reason.name.value <= 0)) {
		alert("Please enter the Loan Rejection  Reason Description  ");
		document.loan_rejection_reason.name.focus();
		return false;
	}

	return true;
}

function callServer(command, param) {

	var code1 = document.loan_rejection_reason.code.value;
	var name1 = document.loan_rejection_reason.name.value;

	var url = "";

	if (command == "Add") {
		var flag = nullCheck();
		if (flag == true) {
			url = "../../../../loan_rejection_reason?command=Add&code1=" + code1
					+ "&name1=" + name1;

			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			}
			req.send(null);
		}

	} else if (command == "Update") {
		var flag = nullCheck();

		if (flag == true) {

			url = "../../../../loan_rejection_reason?command=Update&code1=" + code1
					+ "&name1=" + name1;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			}
			req.send(null);
		}

	}

	else if (command == "Delete") {

		url = "../../../../loan_rejection_reason?command=Delete&code1=" + code1;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null);
	}

	else if (command == "Get") {
		url = "../../../../loan_rejection_reason?command=Get";
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			viewResponse(req);
		}
		req.send(null);
	}

	else if (command == "Validate") {
		url = "../../../../loan_rejection_reason?command=Validate&code1=" + code1;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null);
	}

	else if (command == "Check") {
		var flag = document.loan_rejection_reason.code.value;
		if (flag.length > 0) {
			url = "../../../../loan_rejection_reason?command=check&code1=" + code1;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			}
			req.send(null);
		}

	}

}

function viewResponse(req) {
	if (req.readyState == 4) {

		if (req.status == 200) {
			response = req.responseXML.getElementsByTagName("response")[0];
			changepagesize();
			changepage();

			statusflag = true;

		}
	}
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

	var res = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {

			alert("Records Added Successfully");

			clearAll();
			callServer('Get', 'null');
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notadded") {

			alert("Data already added for the particular Loan Rejection Reason Code");

			clearAll();

		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "existing") {
			alert("Loan Rejection Reason Code  Already Exist");
			document.loan_rejection_reason.code.value = "";
			document.loan_rejection_reason.code.focus();
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			clearAll();
			callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validate") {
			alert("Records Validated Successfully");
			clearAll();
			callServer('Get', 'null');
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Delete") {
			alert("Records Deleted Successfully");
			clearAll();
			callServer('Get', 'null');
		}
	} else {

		alert("Process failure");
	}

}
function updateRow(baseResponse) {
	var flag = baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if (flag == "success") {
		alert("Record Updated Successfully.");
		var items = new Array();

		items[0] = document.loan_rejection_reason.code.value;
		items[1] = document.loan_rejection_reason.name.value;

		var r = document.getElementById(items[0]);
		var rcells = r.cells;
		rcells.item(1).firstChild.nodeValue = items[0];
		rcells.item(2).firstChild.nodeValue = items[1].toUpperCase();

		document.loan_rejection_reason.code.value = "";
		document.loan_rejection_reason.name.value = "";

	} else {
		alert("failed to update values");
	}
}

function deleteRow(baseResponse) {
	var flag = baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if (flag == "success") {
		var code1 = baseResponse.getElementsByTagName("code1")[0].firstChild.nodeValue;
		var tbody = document.getElementById("Existing");
		var r = document.getElementById(code1);
		var ri = r.rowIndex;
		tbody.deleteRow(ri);
		document.loan_rejection_reason.code.value = "";
		document.loan_rejection_reason.name.value = "";

		alert("Selected Loan Rejection  code Details are Deleted");
	} else {
		alert("Unable to Delete");
	}

}

function addRow(baseResponse) {
	var flag = baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if (flag == "success") {
		alert("Record Inserted Into Database successfully.");
		did = baseResponse.getElementsByTagName("code1")[0].firstChild.nodeValue;
		var items = new Array();
		cadid = baseResponse.getElementsByTagName("code1")[0].firstChild.nodeValue;
		cadn = document.loan_rejection_reason.name.value;

		cadn = cadn.toUpperCase();
		cadsn = cadsn.toUpperCase();

		var tbody = document.getElementById("tblList");
		var mycurrent_row = document.createElement("TR");
		mycurrent_row.id = cadid;
		var cell = document.createElement("TD");
		var anc = document.createElement("A");
		var url = "javascript:loadValuesFromTable('" + cadid + "')";
		anc.href = url;
		var txtedit = document.createTextNode("Edit");
		anc.appendChild(txtedit);
		cell.appendChild(anc);
		mycurrent_row.appendChild(cell);

		var cell1 = document.createElement("TD");
		var cdid = document.createTextNode(cadid);
		cell1.appendChild(cdid);
		mycurrent_row.appendChild(cell1);

		var cell2 = document.createElement("TD");
		var cddesc = document.createTextNode(cadn);
		cell2.appendChild(cddesc);
		mycurrent_row.appendChild(cell2);

		tbody.appendChild(mycurrent_row);
		document.loan_rejection_reason.code.value = "";
		document.loan_rejection_reason.name.value = "";

	} else if (flag == "failure") {
		alert("Failed to Insert Values");
	} else if (flag == "Already") {
		alert(" Exist Already");
	}

}

function getRow(baseResponse) {
	var flag = baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if (flag == "success") {
		var tbody = document.getElementById("tblList");
		var table = document.getElementById("Existing");
		var t = 0;
		for (t = tbody.rows.length - 1; t >= 0; t--) {
			tbody.deleteRow(0);
		}

		var DId = baseResponse.getElementsByTagName("code1");

		for ( var k = 0; k < DId.length; k++) {
			var DId = baseResponse.getElementsByTagName("code1");
			var DDesc = baseResponse.getElementsByTagName("name1");

			var cDId = DId.item(k).firstChild.nodeValue;
			var cDDesc = DDesc.item(k).firstChild.nodeValue;

			var mycurrent_row = document.createElement("TR");
			mycurrent_row.id = cDId;
			var cell = document.createElement("TD");
			var anc = document.createElement("A");
			var url = "javascript:loadValuesFromTable('" + cDId + "')";
			anc.href = url;
			var txtedit = document.createTextNode("Edit");
			anc.appendChild(txtedit);
			cell.appendChild(anc);
			mycurrent_row.appendChild(cell);

			var cell2 = document.createElement("TD");
			var desid = document.createTextNode(cDId);
			cell2.appendChild(desid);
			mycurrent_row.appendChild(cell2);

			var cell3 = document.createElement("TD");
			var desdesc = document.createTextNode(cDDesc);
			cell3.appendChild(desdesc);
			mycurrent_row.appendChild(cell3);

			tbody.appendChild(mycurrent_row);

		}

	} else {
		alert("Failed to Load Values");
	}
}


function spl_char(field) {
	var txtvalue;
	var i;
	txtvalue = new String(field.value);
	i = (txtvalue.indexOf("'") + txtvalue.indexOf('"'));
	i = (i + txtvalue.indexOf("<") + txtvalue.indexOf('>') + txtvalue
			.indexOf('%'));
	i = (i + txtvalue.indexOf("&") + txtvalue.indexOf("#") + txtvalue
			.indexOf("("));
	i = (i + txtvalue.indexOf("+") + txtvalue.indexOf(")") + txtvalue
			.indexOf("@"));
	i = (i + txtvalue.indexOf("~") + txtvalue.indexOf("`") + txtvalue
			.indexOf("!"));
	i = (i + txtvalue.indexOf("^") + txtvalue.indexOf("*") + txtvalue
			.indexOf("="));
	i = (i + txtvalue.indexOf("|") + txtvalue.indexOf(";") + txtvalue
			.indexOf("$"));
	i = (i + txtvalue.indexOf(",") + txtvalue.indexOf("?"));
	i = (i + txtvalue.indexOf("[") + txtvalue.indexOf("]"));
	i = (i + txtvalue.indexOf("{") + txtvalue.indexOf("}"));

	if (i != -26) {
		alert("Special character(s) are not allowed");
		field.value = "";
		field.focus();
		return false;
	} else {
		return true;
	}
}
