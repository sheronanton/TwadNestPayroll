var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var inc = 0;
var employee_id = new Array();
var employee_name = new Array();
var emp_designation = new Array();
var list_seq = new Array();
var list_id = new Array();
var list_type = new Array();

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

function call(command) {
	try {
		document.getElementById("tb").innerHTML = "";
	} catch (err) {
		document.getElementById("tb").innerText = "";
	}

	xmlhttp = getxmlhttpObject();
	xmlhttp1 = getxmlhttpObject();
	xmlhttpp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttp1 == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttpp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}

	inc = 0;
	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp = document.getElementById("tb");
	var child = san_emp.childNodes;
	for ( var c = child.length - 1; c >= 1; c--) {
		san_emp.removeChild(child[c]);
	}
	for ( var i = 0; i < employee_id.length; i++) {
		employee_id.splice(i, 1);
		list_seq.splice(i, 1);
		list_type.splice(i, 1);
		employee_name.splice(i, 1);
		emp_designation.splice(i, 1);

	}

	if (command == "employeedetails") {

		inc = 0;

		var acc_off_id = document.bill_processing.cmbOffice_code.value;
		var unit_code = document.bill_processing.cmbAcc_UnitCode.value;
		var pay_group_id = document.bill_processing.pay_group_id.value;
		var paysub = document.bill_processing.pay_subgroup_id.value;

		var url = "../../../../Hrm_Pay_Emp_list_order_updation?command=employeedetails&pay_group_id="
				+ pay_group_id
				+ "&acc_off_id="
				+ acc_off_id
				+ "&unit_code="
				+ unit_code + "&paysub=" + paysub;
		//		alert(url);
		xmlhttpp.open("GET", url, true);
		xmlhttpp.onreadystatechange = viewResponse;
		xmlhttpp.send(null);
	}
}
function viewResponse() {

	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {

			response = xmlhttpp.responseXML.getElementsByTagName("response")[0];

			changepagesize();

			statusflag = true;

		}
	}
}

function changepagesize() {

	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("count").length;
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

	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp = document.getElementById("tb");
	var child = san_emp.childNodes;
	for ( var c = child.length - 1; c >= 1; c--) {
		san_emp.removeChild(child[c]);
	}
	var len = response.getElementsByTagName("count").length;
	var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if (flag == 'success') {

		var pageno = document.getElementById("cmbpage").value;

		var ul = 0, ll = 0;

		ul = pageno * pagesize;
		ll = ul - pagesize;
		var id_val = 0;

		if (inc == 0) {
			for ( var j = 0; j < len; j++) {
				inc = 1;

				var EMPLOYEE_ID = response.getElementsByTagName("empid")[j].firstChild.nodeValue;
				var emp_name = response.getElementsByTagName("emp_name")[j].firstChild.nodeValue;
				var DESIGNATION = response.getElementsByTagName("designation")[j].firstChild.nodeValue;
				var LIST_SEQ_NO = response.getElementsByTagName("LIST_SEQ_NO")[j].firstChild.nodeValue;
				employee_id[j] = EMPLOYEE_ID;
				employee_name[j] = emp_name;
				emp_designation[j] = DESIGNATION;
				LIST_SEQ_NO = parseInt(LIST_SEQ_NO);
				list_seq[j] = LIST_SEQ_NO;
				list_id[j] = "LIST_SEQ_" + j;
				if (LIST_SEQ_NO == 0)
					list_type[j] = "in";
				else
					list_type[j] = "up";

			}
		}

		for ( var i = ll; i < ul; i++) {

			//alert(i);
			try {

				if (i < len) {
					var itemcombo = document.getElementById("tb");

					var row = document.createElement("tr");

					var td1 = document.createElement("td");
					var emp_id = document.createTextNode(employee_id[i]);
					td1.appendChild(emp_id);
					td1.setAttribute("align", "center");
					td1.setAttribute("id", employee_id[i]);
					row.appendChild(td1);

					var td2 = document.createElement("td");
					var emp_na = document.createTextNode(employee_name[i]);
					td2.appendChild(emp_na);
					td2.setAttribute("align", "left");
					row.appendChild(td2);

					var td3 = document.createElement("td");
					var design = document.createTextNode(emp_designation[i]);
					td3.appendChild(design);
					td3.setAttribute("align", "left");
					row.appendChild(td3);

					var td4 = document.createElement("td");
					var y = document.createElement("input");
					y.setAttribute("type", "text");
					y.setAttribute("name", list_id[i]);
					y.setAttribute("id", list_id[i]);
					y.setAttribute("value", list_seq[i]);
					y.setAttribute("onchange", "list_order(" + i + ")");
					td4.appendChild(y);
					row.appendChild(td4);
					itemcombo.appendChild(row);
				}

			} catch (e) {
				getRecords_new();
			}
		}

	} else {
		var iframe = document.getElementById("tb");
		iframe.focus();
		if (navigator.appName.indexOf('Microsoft') != -1)
			iframe.innerHTML = "<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
		else
			iframe.innerText = "There is No Date to Display";
		iframe.innerHTML = "<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	}

}

function list_order(arrayval) {

	var id = list_id[arrayval];

	var list = document.getElementById(id).value;

	list_seq[arrayval] = list;
}

function requestResponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			var baseresponse = req.responseXML.getElementsByTagName("response")[0];
			var tagCommand = baseresponse.getElementsByTagName("command")[0];
			var command = tagCommand.firstChild.nodeValue;

			if (command == "getsubgroup") {

				loadsubgroup(baseresponse);
			} else if (command == "update") {

				var flag = baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

				if (flag == 'success')
					alert("Successfully Updated");
				else
					alert("Updatation Failure");
			}

		}
	}
}
function loadsubgroup(baseresponse) {
	//alert("Hello");
	document.getElementById("pay_subgroup_id").selectedIndex == 0;
	var flag = baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if (flag == 'success') {
		var count = baseresponse.getElementsByTagName("count");
		var itemcombo = document.getElementById("pay_subgroup_id");
		for ( var i = 0; i < count.length; i++) {
			var sub_id = baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
			var sub_desc = baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
			var opt = document.createElement("option");
			var text = document.createTextNode(sub_desc);
			opt.setAttribute("value", sub_id);
			opt.appendChild(text);
			itemcombo.appendChild(opt);
		}

	}

}
function getsubgroup() {

	inc = 0;
	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp = document.getElementById("tb");
	var child = san_emp.childNodes;
	for ( var c = child.length - 1; c >= 1; c--) {
		san_emp.removeChild(child[c]);
	}
	for ( var i = 0; i < employee_id.length; i++) {
		employee_id.splice(i, 1);
		list_seq.splice(i, 1);
		list_type.splice(i, 1);
		employee_name.splice(i, 1);
		emp_designation.splice(i, 1);

	}

	var unit_code = document.getElementById("cmbAcc_UnitCode").value;
	var off_id = document.getElementById("cmbOffice_code").value;
	var group_id = document.getElementById("pay_group_id").value;
	var pay_subgroup_id = document.getElementById("pay_subgroup_id");
	var child = pay_subgroup_id.childNodes;
	for ( var c = child.length - 1; c > 1; c--) {
		pay_subgroup_id.removeChild(child[c]);
	}
	var url = "../../../../Hrm_Emp_monthly_deduction_Updation?command=getsupgroup&unit_code="
			+ unit_code + "&off_id=" + off_id + "&group_id=" + group_id;

	var req = getxmlhttpObject();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		requestResponse(req);
	};
	req.send(null);
}

function ADD(command) {
	var unit_code = document.getElementById("cmbAcc_UnitCode").value;
	var off_id = document.getElementById("cmbOffice_code").value;
	var group_id = document.getElementById("pay_group_id").value;
	var pay_subgroup_id = document.getElementById("pay_subgroup_id").value;

	var surl = "";
	for ( var i = 0; i < employee_id.length; i++) {

		surl = surl + "&emp_id=" + employee_id[i];
		surl = surl + "&list_seq=" + list_seq[i];
		surl = surl + "&list_type=" + list_type[i];

	}
	var url = "../../../../Hrm_Pay_Emp_list_order_updation?command=" + command
			+ surl;

	var req = getxmlhttpObject();
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		requestResponse(req);
	};
	req.send(null);
}

function cleartwo() {
	document.getElementById("pay_group_id").selectedIndex = 0;
	document.getElementById("pay_subgroup_id").selectedIndex = 0;
	clearones();
}
function clearones() {
	inc = 0;
	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp = document.getElementById("tb");
	var child = san_emp.childNodes;
	for ( var c = child.length - 1; c >= 1; c--) {
		san_emp.removeChild(child[c]);
	}
	for ( var i = 0; i < employee_id.length; i++) {
		employee_id.splice(i, 1);
		list_seq.splice(i, 1);
		list_type.splice(i, 1);
		employee_name.splice(i, 1);
		emp_designation.splice(i, 1);

	}
}
