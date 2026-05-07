var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var maxlen=0;
function loadvalue(empid) {
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	
	document.func_as_pay_ele_form.code.value = rcells.item(1).firstChild.nodeValue;
	
	document.func_as_pay_ele_form.desc.value = rcells.item(2).firstChild.nodeValue;
	document.func_as_pay_ele_form.sh_desc.value = rcells.item(3).firstChild.nodeValue;
	document.func_as_pay_ele_form.percent.value = rcells.item(4).firstChild.nodeValue;
	
	 //document.func_as_pay_ele_form.remark.value = rcells.item(4).lastChild.value;
	
	 //document.func_as_pay_ele_form.code.disabled = true;
	document.func_as_pay_ele_form.add.disabled = true;
	document.func_as_pay_ele_form.update.disabled = false;
	document.func_as_pay_ele_form.delete1.disabled = false;
	document.func_as_pay_ele_form.validate.disabled = false;

}

function max()
{
	
	//alert(maxlen);
	document.func_as_pay_ele_form.code.value=maxlen+1;
}

function check()
{
	desc = document.getElementById("desc").value;
	sh_desc = document.getElementById("sh_desc").value;
	if(desc<sh_desc)
	{
		return true;
	}
	else
	{
		document.func_as_pay_ele_form.desc.value = "";
		document.func_as_pay_ele_form.sh_desc.value = "";
		alert("Enter Valid Values");
		return false;
	}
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
	var len = response.getElementsByTagName("pay_breakup_code").length;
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

	var len = response.getElementsByTagName("pay_breakup_code").length;
	maxlen=parseInt(response.getElementsByTagName("pay_breakup_code")[len-1].firstChild.nodeValue);
	//alert("under page"+maxlen);
	//maxlen=len;
	document.func_as_pay_ele_form.code.value=maxlen+1;
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
try
{
	for ( var i = ll; i < ul; i++) {

		var pay_breakup_code = response.getElementsByTagName("pay_breakup_code")[i].firstChild.nodeValue;
		
		var pay_breakup_desc = response
				.getElementsByTagName("pay_breakup_desc")[i].firstChild.nodeValue;
		 if(pay_breakup_desc=="null")
			 pay_breakup_desc="";
		 
		 var pay_breakup_short_desc =
			 response.getElementsByTagName("pay_breakup_short_desc")[i].firstChild.nodeValue;
		 if(pay_breakup_short_desc=="null")
			 pay_breakup_short_desc="";
		 
		 var applicable_percent =
		 response.getElementsByTagName("applicable_percent")[i].firstChild.nodeValue;
		 if(applicable_percent=="null")
			 applicable_percent="";
		 
		
		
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
		var tid = document.createTextNode(pay_breakup_code);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		 var td2 = document.createElement("TD");
		 var office_name = document.createTextNode(pay_breakup_desc);
		 td2.appendChild(office_name);
		 tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var business_rule1 = document.createTextNode(pay_breakup_short_desc);
		td3.appendChild(business_rule1);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var business_rule2 = document.createTextNode(applicable_percent);
		td4.appendChild(business_rule2);
		tr.appendChild(td4);
		
		//var td5 = document.createElement("TD");
		//var business_rule3 = document.createTextNode(business_rule3);
		//td5.appendChild(business_rule3);
		
		// var sch_id = document.createElement("TEXT");
		//	sch_id.type = "hidden";
		//	sch_id.name = "hidd";
		//	sch_id.id = "hidd";
			// sch_id.value = remarks;		
			// td4.appendChild(sch_id);
			// tr.appendChild(td4);

		tlist.appendChild(tr);

		seq++;
	}
}
catch(err)
{
	// err
}

	document.func_as_pay_ele_form.desc.focus();
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;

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
					clear1();
					
					alert("Failure in loading values");
				}

			
			
			}else if (command == "Add") {
				if (flag == 'success') {
					// alert("add button responce success");
					changepage();

					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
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
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					clear1();
					

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
					document.func_as_pay_ele_form.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					changepage();

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;

					alert("validated Successfully");
					

					clear1();
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
					document.func_as_pay_ele_form.add.disabled = false;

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
	//document.func_as_pay_ele_form.code.value = "";
	document.func_as_pay_ele_form.desc.value = "";
	document.func_as_pay_ele_form.sh_desc.value = "";
	document.func_as_pay_ele_form.percent.value = "";
	//document.func_as_pay_ele_form.remark.value = "";
	 //document.func_as_pay_ele_form.pay_element_id.selectedIndex = 0;
	document.func_as_pay_ele_form.desc.focus();
	//document.func_as_pay_ele_form.code.disabled = false;
	document.func_as_pay_ele_form.add.disabled = false;
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;
	max();

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var code, pay_element_id,desc,sh_desc,percent,remark;
	var url = "";
	if (command == "Add") {
		
		if (document.func_as_pay_ele_form.desc.value == "") {
			alert("Enter the Pay From value");
			document.getElementById("desc").focus();
		}   
		else if (document.func_as_pay_ele_form.sh_desc.value == "") {
			alert("Enter the Pay To Value");
			document.getElementById("sh_desc").focus();
		}  
		else if (document.func_as_pay_ele_form.percent.value == "") {
			alert("Enter the Pay Subscription Value");
			document.getElementById("percent").focus();
		}  
		else {
			check();
			//code = document.getElementById("code").value;
			desc = document.getElementById("desc").value;
			sh_desc = document.getElementById("sh_desc").value;
			percent = document.getElementById("percent").value;
			//mark = document.getElementById("remark").value;

			//pay_element_id = document.getElementById("pay_element_id").value;
			// var opt = document.getElementById("fin_year").value;

			url = "../../../../subscri_slab_detail?command=Add&desc=" + desc+ "&sh_desc=" + sh_desc+ "&percent=" + percent;
			// alert("add url is"+url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			//max();
		}
	} else if (command == "Update") {

		
			
		if (document.func_as_pay_ele_form.desc.value == "") {
			alert("Enter the Pay From value");
			document.getElementById("desc").focus();
		}   
		else if (document.func_as_pay_ele_form.sh_desc.value == "") {
			alert("Enter the Pay To Value");
			document.getElementById("sh_desc").focus();
		}  
		else if (document.func_as_pay_ele_form.percent.value == "") {
			alert("Enter the Pay Subscription Value");
			document.getElementById("percent").focus();
		}  
		else {
			check();
				code = document.getElementById("code").value;
				desc = document.getElementById("desc").value;
				sh_desc = document.getElementById("sh_desc").value;
				percent = document.getElementById("percent").value;
				//remark = document.getElementById("remark").value;
			url = "../../../../subscri_slab_detail?command=Update&code="
					+ code + "&desc=" + desc+ "&sh_desc=" + sh_desc+ "&percent=" + percent;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			//max();
		}
		

	} 
	else if (command == "Delete") {
		code = document.getElementById("code").value;
		// pay_element_id = document.getElementById("pay_element_id").value;

		url = "../../../../subscri_slab_detail?command=Delete&code="
					+ code ;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
	}

	else if (command == "get") {
 //alert(";ca;;");
		//document.func_assoc_pay_ele_form.func_name.focus();
		url = "../../../../subscri_slab_detail?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
	} else if (command == "validate") {
		code = document.getElementById("code").value;
		//pay_element_id = document.getElementById("pay_element_id").value;

		url = "../../../../subscri_slab_detail?command=validate&code="
					+ code ;


		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.func_as_pay_ele_form.action = "../../../../subscri_slab_detail_report?type="
				+ cmbReportType;
		document.func_as_pay_ele_form.method = "POST";
		document.func_as_pay_ele_form.submit();
		return true;

	}

}
