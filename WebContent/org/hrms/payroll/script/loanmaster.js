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
	document.loanmaster.code.value = "";
	document.loanmaster.name.value = "";
	document.loanmaster.sname.value = "";
	document.loanmaster.ltype[0].checked = true;
	document.loanmaster.inst[0].checked = true;
	document.loanmaster.maxamt.value = "";
	document.loanmaster.code.disabled = false;

	document.loanmaster.CmdAdd.disabled = false;
	document.loanmaster.CmdUpdate.disabled = true;
	document.loanmaster.CmdDelete.disabled = true;
	document.loanmaster.CmdValidate.disabled = true;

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
	document.loanmaster.code.disabled = false;
	var len = response.getElementsByTagName("code1").length;
	if (response.getElementsByTagName("flag")[0].firstChild.nodeValue == "success") {
		var pageno = document.getElementById("cmbpage").value;

		var ul = 0, ll = 0;

		ul = pageno * pagesize;
		ll = ul - pagesize;
		try {

			for ( var i = ll; i < ul; i++) {

				var code = response.getElementsByTagName("code1")[i].firstChild.nodeValue;
				var name = response.getElementsByTagName("name1")[i].firstChild.nodeValue;
				var sname = response.getElementsByTagName("sname1")[i].firstChild.nodeValue;
				var ltype = response.getElementsByTagName("ltype1")[i].firstChild.nodeValue;
				var lttemp = "";
				if (ltype == "S") {
					// alert(ltype);
					lttemp = "Short Term";
				} else if (ltype == "L") {
					lttemp = "Long Term";
				}

				var inst = response.getElementsByTagName("inst1")[i].firstChild.nodeValue;
				var maxamt = response.getElementsByTagName("maxamt1")[i].firstChild.nodeValue;

				var temps = "";
				if (inst == "Y") {
					// alert(inst);
					temps = "Yes";
				} else {
					temps = "No";
				}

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

				var td3 = document.createElement("TD");
				var tid1 = document.createTextNode(sname);
				td3.appendChild(tid1);
				tr.appendChild(td3);

				var td4 = document.createElement("TD");
				var tdesc1 = document.createTextNode(lttemp);
				td4.appendChild(tdesc1);

				var sch_d1 = document.createElement("TEXT");
				sch_d1.type = "hidden";
				sch_d1.name = "hidd";
				sch_d1.id = "hidd";
				sch_d1.value = ltype;
				td4.appendChild(sch_d1);
				tr.appendChild(td4);

				var td5 = document.createElement("TD");
				var tid2 = document.createTextNode(temps);
				td5.appendChild(tid2);

				var sch_id1 = document.createElement("TEXT");
				sch_id1.type = "hidden";
				sch_id1.name = "hidd";
				sch_id1.id = "hidd";
				sch_id1.value = inst;
				td5.appendChild(sch_id1);

				tr.appendChild(td5);

				var td6 = document.createElement("TD");
				var tid3 = document.createTextNode(maxamt);
				td6.appendChild(tid3);
				tr.appendChild(td6);

				tlist.appendChild(tr);

				seq++;
			}
		} catch (E) {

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

	document.loanmaster.CmdAdd.disabled = false;
	document.loanmaster.CmdUpdate.disabled = true;
	document.loanmaster.CmdDelete.disabled = true;
	document.loanmaster.CmdValidate.disabled = true;

}

function loadValuesFromTable(rid) {
	var r = document.getElementById(rid);
	var rcells = r.cells;
	var tbody = document.getElementById("tblList");
	var table = document.getElementById("Existing");
	try {

		document.loanmaster.code.value = rcells.item(1).firstChild.nodeValue;
		document.loanmaster.name.value = rcells.item(2).firstChild.nodeValue;
		document.loanmaster.sname.value = rcells.item(3).firstChild.nodeValue;
		// document.loanmaster.ltype.value = rcells.item(4).lastChild.value;
		// document.loanmaster.inst.value = rcells.item(5).lastChild.value;

		var nn = document.loanmaster.inst;
		var inp = rcells.item(5).lastChild.value;
		// alert(rcells.item(4).lastChild.value);
		var len = nn.length;

		for ( var i = 0; i < len; i++) {
			if (nn[i].value == inp) {
				nn[i].checked = true;
			}

		}

		document.loanmaster.maxamt.value = rcells.item(6).firstChild.nodeValue;

		var lt = document.loanmaster.ltype;
		var inp2 = rcells.item(4).lastChild.value;
		var leen = lt.length;
		// alert(rcells.item(5).firstChild.nodeValue);
		for ( var i = 0; i < leen; i++) {
			if (lt[i].value == inp2) {
				lt[i].checked = true;
			}
		}

		document.loanmaster.code.disabled = true;
	} catch (E) {
		// alert(E);
	}

	document.loanmaster.CmdAdd.disabled = true;
	document.loanmaster.CmdUpdate.disabled = false;
	document.loanmaster.CmdDelete.disabled = false;
	document.loanmaster.CmdValidate.disabled = false;
	document.loanmaster.CmdDelete.focus();

}

function nullCheck() {

	if ((document.loanmaster.code.value == "")
			|| (document.loanmaster.code.value <= 0)) {
		alert("Please enter the Loan code");
		document.loanmaster.code.focus();
		return false;
	}

	if ((document.loanmaster.name.value == "")
			|| (document.loanmaster.name.value <= 0)) {
		alert("Please enter the Loan Description  ");
		document.loanmaster.name.focus();
		return false;
	}
	if ((document.loanmaster.sname.value == "")
			|| (document.loanmaster.sname.value <= 0)) {
		alert("Please enter the Loan Short  Description  ");
		document.loanmaster.sname.focus();
		return false;
	}

	if ((document.loanmaster.maxamt.value == "")
			|| (document.loanmaster.maxamt.value <= 0)) {
		alert("Please enter the Maximum Loan  Amount  ");
		document.loanmaster.maxamt.focus();
		return false;
	}

	return true;
}

function callServer(command, param) {

	var code1 = document.loanmaster.code.value;
	var name1 = document.loanmaster.name.value;
	var sname1 = document.loanmaster.sname.value;
	var maxamt1 = document.loanmaster.maxamt.value;
	// var ltype1 = document.loanmaster.ltype.value;
	// var inst1 = document.loanmaster.inst.value;

	var ltype1 = "";
	for ( var i = 0; i < document.loanmaster.ltype.length; i++) {
		if (document.loanmaster.ltype[i].checked == true) {
			ltype1 = document.loanmaster.ltype[i].value;
		}
	}

	var inst1 = "";
	for ( var i = 0; i < document.loanmaster.inst.length; i++) {
		if (document.loanmaster.inst[i].checked == true) {
			inst1 = document.loanmaster.inst[i].value;
		}
	}

	var url = "";

	if (command == "Add") {
		var flag = nullCheck();
		if (flag == true) {
			url = "../../../../loanmaster?command=Add&code1=" + code1
					+ "&name1=" + name1 + "&sname1=" + sname1 + "&ltype1="
					+ ltype1 + "&inst1=" + inst1 + "&maxamt1=" + maxamt1;
			// alert(url);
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

			url = "../../../../loanmaster?command=Update&code1=" + code1
					+ "&name1=" + name1 + "&sname1=" + sname1 + "&ltype1="
					+ ltype1 + "&inst1=" + inst1 + "&maxamt1=" + maxamt1;
			// alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			}
			req.send(null);
		}

	}

	else if (command == "Delete") {

		url = "../../../../loanmaster?command=Delete&code1=" + code1;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null);
	}

	else if (command == "Get") {
		url = "../../../../loanmaster?command=Get";
		// alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			viewResponse(req);
		}
		req.send(null);
	}

	else if (command == "Validate") {
		url = "../../../../loanmaster?command=Validate&code1=" + code1;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null);
	}

	else if (command == "Check") {
		var flag = document.loanmaster.code.value;
		if (flag.length > 0) {
			url = "../../../../loanmaster?command=check&code1=" + code1;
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

			alert("Data already added for the particular Loan  Code");

			clearAll();

		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "existing") {
			alert("Loan  Code  Already Exist");
			document.loanmaster.code.value = "";
			document.loanmaster.code.focus();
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

		items[0] = document.loanmaster.code.value;
		items[1] = document.loanmaster.name.value;
		items[2] = document.loanmaster.sname.value;
		items[3] = document.loanmaster.ltype.value;
		items[4] = document.loanmaster.inst.value;
		items[5] = document.loanmaster.maxamt.value;

		var r = document.getElementById(items[0]);
		var rcells = r.cells;
		rcells.item(1).firstChild.nodeValue = items[0];
		rcells.item(2).firstChild.nodeValue = items[1];
		rcells.item(3).firstChild.nodeValue = items[2];
		rcells.item(4).firstChild.nodeValue = items[3];
		rcells.item(5).firstChild.nodeValue = items[4];
		rcells.item(6).firstChild.nodeValue = items[5];

		document.loanmaster.code.value = "";
		document.loanmaster.name.value = "";
		document.loanmaster.sname.value = "";
		document.loanmaster.ltype.value = "";
		document.loanmaster.inst.value = "";
		document.loanmaster.maxamt.value = "";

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
		document.loanmaster.code.value = "";
		document.loanmaster.name.value = "";
		document.loanmaster.sname.value = "";
		document.loanmaster.ltype.value = "";
		document.loanmaster.inst.value = "";
		document.loanmaster.maxamt.value = "";
		alert("Selected  code Details are Deleted");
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
		cadn = document.loanmaster.name.value;
		cadn1 = document.loanmaster.sname.value;
		cadn2 = document.loanmaster.ltype.value;
		cadn3 = document.loanmaster.inst.value;
		cadn4 = document.loanmaster.maxamt.value;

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

		var cell3 = document.createElement("TD");
		var cddesc1 = document.createTextNode(cadn1);
		cell3.appendChild(cddesc1);
		mycurrent_row.appendChild(cell3);

		var cell4 = document.createElement("TD");
		var cddesc2 = document.createTextNode(cadn2);
		cell4.appendChild(cddesc2);
		mycurrent_row.appendChild(cell4);

		var cell5 = document.createElement("TD");
		var cddesc3 = document.createTextNode(cadn3);
		cell5.appendChild(cddesc3);
		mycurrent_row.appendChild(cell5);

		var cell6 = document.createElement("TD");
		var cddesc4 = document.createTextNode(cadn4);
		cell6.appendChild(cddesc4);
		mycurrent_row.appendChild(cell6);

		tbody.appendChild(mycurrent_row);

		document.loanmaster.code.value = "";
		document.loanmaster.name.value = "";
		document.loanmaster.sname.value = "";
		document.loanmaster.ltype.value = "";
		document.loanmaster.inst.value = "";
		document.loanmaster.maxamt.value = "";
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
			var DId1 = baseResponse.getElementsByTagName("sname1");
			var DDesc1 = baseResponse.getElementsByTagName("ltype1");

			var DId2 = baseResponse.getElementsByTagName("inst1");
			var DId3 = baseResponse.getElementsByTagName("maxamt1");

			var cDId = DId.item(k).firstChild.nodeValue;
			var cDDesc = DDesc.item(k).firstChild.nodeValue;
			var cDDesc1 = DId1.item(k).firstChild.nodeValue;
			// var cDDesc2 = DDesc1.item(k).firstChild.nodeValue;
			var cDDesc3 = DId2.item(k).firstChild.nodeValue;
			var cDDesc4 = DId3.item(k).firstChild.nodeValue;

			if (cDDesc2 == "Long Term") {
				document.loanmaster.ltype.checked[0] == true;
			} else {
				document.loanmaster.ltype.checked[1] == true;
			}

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

			var cell4 = document.createElement("TD");
			var desdesc1 = document.createTextNode(cDDesc1);
			cell4.appendChild(desdesc1);
			mycurrent_row.appendChild(cell4);

			var cell5 = document.createElement("TD");
			var desdesc2 = document.createTextNode(cDDesc2);
			cell5.appendChild(desdesc2);
			mycurrent_row.appendChild(cell5);

			var cell6 = document.createElement("TD");
			var desdesc3 = document.createTextNode(cDDesc3);
			cell6.appendChild(desdesc3);
			mycurrent_row.appendChild(cell6);

			var cell7 = document.createElement("TD");
			var desdesc4 = document.createTextNode(cDDesc4);
			cell7.appendChild(desdesc4);
			mycurrent_row.appendChild(cell7);

			tbody.appendChild(mycurrent_row);

		}

	} else {
		alert("Failed to Load Values");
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

			return false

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
