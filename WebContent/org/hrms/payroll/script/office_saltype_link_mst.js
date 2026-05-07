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
	document.office_saltype_link_mst_form.txtOffice_Id.disabled = true;
	document.office_saltype_link_mst_form.txtOffice_Id.value = rcells.item(1).firstChild.nodeValue;
	document.office_saltype_link_mst_form.txtOffice_name.value = rcells.item(2).firstChild.nodeValue;
	//document.office_saltype_link_mst_form.salary_type_id.value = rcells.item(3).firstChild.nodeValue;
	 document.office_saltype_link_mst_form.salary_type_id.value =
	 rcells.item(3).lastChild.value;
	 //document.getElementById("fin_year").options[0].selected=rcells.item(3).firstChild.nodeValue;
	// alert("4 value "+rcells.item(4).lastChild.value);
	document.office_saltype_link_mst_form.add.disabled = true;
	document.office_saltype_link_mst_form.update.disabled = false;
	document.office_saltype_link_mst_form.delete1.disabled = false;
	document.office_saltype_link_mst_form.validate.disabled = false;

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
	var len = response.getElementsByTagName("office_id").length;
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

	var len = response.getElementsByTagName("office_id").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
try
{
	for ( var i = ll; i < ul; i++) {

		var office_id = response.getElementsByTagName("office_id")[i].firstChild.nodeValue;
		var salary_type_id = response
				.getElementsByTagName("salary_type_id")[i].firstChild.nodeValue;
		 var salary_type_desc =
			 response.getElementsByTagName("salary_type_desc")[i].firstChild.nodeValue;
		 var office_name =
		 response.getElementsByTagName("office_name")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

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
		var tid = document.createTextNode(office_id);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		 var td2 = document.createElement("TD");
		 var office_name = document.createTextNode(office_name);
		 td2.appendChild(office_name);
		 tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var tdesc = document.createTextNode(salary_type_desc);
		td3.appendChild(tdesc);
		//tr.appendChild(td2);

		
		/*
		 * 
		 * var sch_id=document.createElement("input"); sch_id.type="text";
		 * sch_id.name="adjyear"; sch_id.value=adjyear;
		 */
		// var td3 = document.createElement("TD");
		 var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
		 sch_id.value = salary_type_id;
		// alert("grad value is"+gradepay_code);

		// var code = document.createTextNode(gradepay_code);
		 td3.appendChild(sch_id);
		 tr.appendChild(td3);

		tlist.appendChild(tr);

		seq++;
	}
}
catch(err)
{
	// err
}

	document.office_saltype_link_mst_form.txtOffice_Id.focus();
	document.office_saltype_link_mst_form.update.disabled = true;
	document.office_saltype_link_mst_form.delete1.disabled = true;
	document.office_saltype_link_mst_form.validate.disabled = true;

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

					document.getElementById("txtOffice_Id").value = "";
					document.getElementById("txtOffice_name").value = "";
					alert("Failure in loading values");
				}

			}
			else if (command == "loadname") {
				if (flag == 'success') {
					//alert("loadingvalue called");

					var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
					 
					//alert("responce office name is  :"+office_n);
					document.getElementById("txtOffice_name").value = office_n;

				} 

			}else if (command == "Add") {
				if (flag == 'success') {
					// alert("add button responce success");
					changepage();

					document.office_saltype_link_mst_form.update.disabled = true;
					document.office_saltype_link_mst_form.delete1.disabled = true;
					alert("Added Successfully");
					clear1();

				} else if (flag == 'same'){
					alert("Record Already Exists");
					clear1();
				}
				
				else{
					alert("Record not Saved");
					clear1();
				}

			} else if (command == "Update") {
				if (flag == 'success') {
					changepage();
					alert("Update Successfully");
					document.office_saltype_link_mst_form.update.disabled = true;
					document.office_saltype_link_mst_form.delete1.disabled = true;

					document.office_saltype_link_mst_form.txtOffice_Id.disabled = false;
					document.office_saltype_link_mst_form.validate.disabled = true;
					clear1();

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					document.office_saltype_link_mst_form.txtOffice_Id.disabled = false;
					document.office_saltype_link_mst_form.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					document.office_saltype_link_mst_form.update.disabled = true;
					document.office_saltype_link_mst_form.delete1.disabled = true;
					document.office_saltype_link_mst_form.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					changepage();

					document.office_saltype_link_mst_form.txtOffice_Id.disabled = false;
					document.office_saltype_link_mst_form.validate.disabled = true;

					alert("validated Successfully");

					clear1();
					document.office_saltype_link_mst_form.update.disabled = true;
					document.office_saltype_link_mst_form.delete1.disabled = true;
					document.office_saltype_link_mst_form.add.disabled = false;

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
	document.office_saltype_link_mst_form.txtOffice_Id.value = "";
	document.office_saltype_link_mst_form.txtOffice_name.value = "";
	 document.office_saltype_link_mst_form.salary_type_id.selectedIndex = 0;
	document.office_saltype_link_mst_form.txtOffice_Id.focus();
	document.office_saltype_link_mst_form.txtOffice_Id.disabled = false;
	document.office_saltype_link_mst_form.add.disabled = false;
	document.office_saltype_link_mst_form.update.disabled = true;
	document.office_saltype_link_mst_form.delete1.disabled = true;
	document.office_saltype_link_mst_form.validate.disabled = true;

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var txtOffice_Id = 0, salary_type_id;
	var url = "";
	if (command == "Add") {
		// alert("add button Clicked");
		//txtOffice_Id = document.getElementById("txtOffice_Id").value;

		//salary_type_id = document.getElementById("salary_type_id").value;
		// var opt = document.getElementById("fin_year").value;
		if (document.office_saltype_link_mst_form.txtOffice_Id.value == "") {
			alert("Choose Ofice ID");
			document.getElementById("txtOffice_Id").focus();
		}   else if (document.office_saltype_link_mst_form.salary_type_id.value ==0) {
			alert("Enter the Salary Type Code");
			document.getElementById("salary_type_id").focus();
		} 
		else {
			txtOffice_Id = document.getElementById("txtOffice_Id").value;

			salary_type_id = document.getElementById("salary_type_id").value;
			// var opt = document.getElementById("fin_year").value;

			url = "../../../../office_saltype_link_mst?command=Add&salary_type_id="
					+ salary_type_id + "&txtOffice_Id=" + txtOffice_Id;
			// alert("add url is"+url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		txtOffice_Id = document.getElementById("txtOffice_Id").value;
		salary_type_id = document.getElementById("salary_type_id").value;
		var n = 0;
			// var opt = document.getElementById("fin_year").value;
			url = "../../../../office_saltype_link_mst?command=Update&salary_type_id="
					+ salary_type_id + "&txtOffice_Id=" + txtOffice_Id;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		

	} 
	else if (command == "loadname") {
		//alert("under here");
		txtOffice_Id = document.getElementById("txtOffice_Id").value;
		//salary_type_id = document.getElementById("salary_type_id").value;
		//var n = 0;
			// var opt = document.getElementById("fin_year").value;
		if(txtOffice_Id=="")
		{
		}
		else
		{
			url = "../../../../office_saltype_link_mst?command=loadname&txtOffice_Id="+ txtOffice_Id;
			//alert(url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
		

	}else if (command == "Delete") {
		txtOffice_Id = document.getElementById("txtOffice_Id").value;
		// salary_type_id = document.getElementById("salary_type_id").value;

		url = "../../../../office_saltype_link_mst?command=Delete&tid1=" + txtOffice_Id;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {
// alert(";ca;;");
		document.office_saltype_link_mst_form.txtOffice_Id.focus();
		url = "../../../../office_saltype_link_mst?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		txtOffice_Id = document.getElementById("txtOffice_Id").value;
		salary_type_id = document.getElementById("salary_type_id").value;

		url = "../../../../office_saltype_link_mst?command=validate&tid1="
				+ txtOffice_Id;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.office_saltype_link_mst_form.action = "../../../../office_saltype_link_mst_report?type="
				+ cmbReportType;
		document.office_saltype_link_mst_form.method = "POST";
		document.office_saltype_link_mst_form.submit();
		return true;

	}

}
