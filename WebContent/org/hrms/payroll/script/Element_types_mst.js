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
	document.Element_types_mst.ele_type.disabled = true;
	document.Element_types_mst.lono.value =rcells.item(3).firstChild.nodeValue; 
	document.Element_types_mst.ele_type.value = rcells.item(1).firstChild.nodeValue;
	document.Element_types_mst.ele_name.value = rcells.item(2).firstChild.nodeValue;
	//document.Element_types_mst.fin_year.value = rcells.item(3).lastChild.value;
	//document.getElementById("fin_year").options[0].selected=rcells.item(3).firstChild.nodeValue;
//alert("4 value  "+rcells.item(4).lastChild.value);
	document.Element_types_mst.add.disabled = true;
	document.Element_types_mst.update.disabled = false;
	document.Element_types_mst.delete1.disabled = false;
	document.Element_types_mst.validate.disabled = false;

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
	var len = response.getElementsByTagName("pay_element_type_id").length;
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

	var len = response.getElementsByTagName("pay_element_type_id").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < parseInt(ul); i++) {

	
		//var gradepay_code = response
		//.getElementsByTagName("gradepay_code")[i].firstChild.nodeValue;
		var lono=response
		.getElementsByTagName("LIST_ORDER_NO")[i].firstChild.nodeValue;
		var pay_element_type_id = response
				.getElementsByTagName("pay_element_type_id")[i].firstChild.nodeValue;
		//alert("my check value    ::"+pay_element_type_id);
		var pay_element_type_name = response.getElementsByTagName("pay_element_type_name")[i].firstChild.nodeValue;
		
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "DISABLE") {
			var am = document.createTextNode("Validated");
			td.appendChild(am);
			td.style.color ='green';
			td.align='center';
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
		var tid = document.createTextNode(pay_element_type_id);
		td1.appendChild(tid);
		td1.align='center';
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(pay_element_type_name);
		td2.appendChild(tdesc);
		tr.appendChild(td2);
	
		
		
		var td0 = document.createElement("TD");
		var tid0 = document.createTextNode(lono);
		td0.appendChild(tid0);
		tr.appendChild(td0);
		tlist.appendChild(tr);

		seq++;
	}
	}
	  catch (err) {
		  
		  //alert("Error is : "  + err.description + " <br>Error number is " + err.number);
	  }
	document.Element_types_mst.ele_type.focus();
	document.Element_types_mst.update.disabled = true;
	document.Element_types_mst.delete1.disabled = true;
	document.Element_types_mst.validate.disabled = true;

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

					document.getElementById("ele_type").value = "";
					document.getElementById("ele_name").value = "";
					document.getElementById("lono").value = "";
					alert("Failure in loading values");
				}

			} else if (command == "Add") {
				if (flag == 'success') {

					changepage();

					document.Element_types_mst.update.disabled = true;
					document.Element_types_mst.delete1.disabled = true;
					alert("Added Successfully");
					clear1();

				} else if (flag == 'same'){
					alert("Record Already Exists");
					clear1();}
				else{
					alert("Record not Saved");
					clear1();}
		

			} else if (command == "Update") {
				if (flag == 'success') {
					changepage();
					alert("Update Successfully");
					document.Element_types_mst.update.disabled = true;
					document.Element_types_mst.delete1.disabled = true;
					
					document.Element_types_mst.ele_type.disabled = false;
					document.Element_types_mst.validate.disabled = true;
					clear1();
					
				

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {
					
					changepage();

					document.Element_types_mst.ele_type.disabled = false;
					document.Element_types_mst.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					document.Element_types_mst.update.disabled = true;
					document.Element_types_mst.delete1.disabled = true;
					document.Element_types_mst.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					

					document.Element_types_mst.ele_type.disabled = false;
					document.Element_types_mst.validate.disabled = true;

					alert("validated Successfully");

					clear1();
					
					
					document.Element_types_mst.update.disabled = true;
					document.Element_types_mst.delete1.disabled = true;
					document.Element_types_mst.add.disabled = false;
					
					changepage();
					call('get');
				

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

	document.Element_types_mst.ele_type.value = "";
	document.Element_types_mst.ele_name.value = "";
	document.Element_types_mst.lono.value = "";
	
	document.Element_types_mst.ele_type.focus();
	document.Element_types_mst.ele_type.disabled = false;
	document.Element_types_mst.add.disabled = false;
	document.Element_types_mst.update.disabled = true;
	document.Element_types_mst.delete1.disabled = true;
	document.Element_types_mst.validate.disabled = true;

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var ele_type = 0, ele_name;
	var url = "";
	if (command == "Add") {

		ele_type = document.getElementById("ele_type").value;

		ele_name = document.getElementById("ele_name").value;
		lstOrd= document.getElementById("lono").value;
	
		if (document.Element_types_mst.ele_type.value == "") {
			alert("Enter the Element Type Code");
			document.getElementById("ele_type").focus();
		} else if (document.Element_types_mst.ele_name.value == "") {
			alert("Enter the Element Name ");
			document.getElementById("ele_name").focus();
		} 
		else if (document.Element_types_mst.lono.value == "") {
			alert("Enter the List Order No. ");
			document.getElementById("lono").focus();
		} 
		else {
			ele_type = document.getElementById("ele_type").value;
			ele_type=ele_type.toUpperCase();
			ele_name = document.getElementById("ele_name").value;
			ele_name=ele_name.toUpperCase();

			url = "../../../../Element_types_mst?command=Add&ele_name="
					+ ele_name + "&ele_type=" + ele_type+"&lstOrd="+lstOrd;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		ele_type = document.getElementById("ele_type").value;
		ele_name = document.getElementById("ele_name").value;
		lstOrd= document.getElementById("lono").value;
		var n = 0;
		if (document.Element_types_mst.ele_name.value == "") {
			alert("Enter the Element Name ");
			document.getElementById("ele_name").focus();
		
		}
		else if (document.Element_types_mst.lono.value == "") {
			alert("Enter the List Order No. ");
			document.getElementById("lono").focus();
		} else {
			ele_type = document.getElementById("ele_type").value;
			ele_type=ele_type.toUpperCase()
			ele_name = document.getElementById("ele_name").value;
			ele_name=ele_name.toUpperCase();

			
			url = "../../../../Element_types_mst?command=Update&ele_name="
					+ ele_name + "&ele_type=" + ele_type+"&lstOrd="+lstOrd;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
		

	} else if (command == "Delete") {
		ele_type = document.getElementById("ele_type").value;
		ele_name = document.getElementById("ele_name").value;

		url = "../../../../Element_types_mst?command=Delete&tid1=" + ele_type;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {

		document.Element_types_mst.ele_type.focus();
		url = "../../../../Element_types_mst?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}
	else if (command == "validate") {
		ele_type = document.getElementById("ele_type").value;
		ele_name = document.getElementById("ele_name").value;

		url = "../../../../Element_types_mst?command=validate&tid1="
				+ ele_type;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.Element_types_mst.action = "../../../../Element_types_mst_report?type="
				+ cmbReportType;
		document.Element_types_mst.method = "POST";
		document.Element_types_mst.submit();
		return true;

	}

}
