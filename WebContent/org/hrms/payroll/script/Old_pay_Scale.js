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
	document.Old_Pay_Scale.payband.value = rcells.item(2).lastChild.value;
	
	
	//new source
	
var payval=document.Old_Pay_Scale.payband.value;
	
	
	
	//alert("element type is :::"+document.func_as_pay_ele_form.pay_type.value);
	//var ele_type=document.func_as_pay_ele_form.pay_type.value;
	
	//alert("payband calling");
	xmmlht = getxmlhttpObject();
	if (xmmlht == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	//empn=document.getElementById("txtEmployeeid").value;
	//var offid=document.getElementById("off_id").value;
	if(document.Old_Pay_Scale.payband.selectedIndex==0)
	{
	}else
	{
		var urlnew = "../../../../Old_Pay_Scale?command=loadpay_ele&pay_type=" + payval;
	
		xmmlht.open("GET", urlnew, true);
		xmmlht.onreadystatechange = function()
	{
		if(xmmlht.readyState==4)
        {
          if(xmmlht.status==200)
          { 
        	
               var respe=xmmlht.responseXML.getElementsByTagName("response")[0];
               var command=respe.getElementsByTagName("command")[0].firstChild.nodeValue;
                var flag=respe.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(command=="loadpay_ele")
                {
                if(flag=="failure")
                {
                	clear1();
                	alert("Sorry! Pay Element Not Found");
                	
                }
                else if(flag=="Success")
                {
                	//alert("success reply");
                	var pay_ele = document.getElementById("fin_year");
                	/*try {
                		pay_ele.innerHTML = "";
                	} catch (e) {
                		pay_ele.innerText = "";
                	}*/
                	document.Old_Pay_Scale.fin_year.length=1;
                	var idlen = respe.getElementsByTagName("pay_element_id").length;
                	//var i = 1;
                	for (var i = 1; i <= idlen; i++) {
                		
                		try{
                			
                	var ids=respe.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
                	var disp=respe.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
                	
                	//alert(ids+","+disp);
                		var option = document.createElement("OPTION");
                		option.text = disp;
                		option.value = ids;
                		try {
                			pay_ele.add(option);
                		} catch (errorObject) {
                			pay_ele.add(option, null);
                		}
                		
                		
                		
                	}
                		catch(Ex)
                		{
                			//error
                		}
                	}
                	
                	document.Old_Pay_Scale.fin_year.value = rcells.item(3).lastChild.value;
                	
                }
                }
          }
        }
		
	};
	xmmlht.send(null);
	}
	
	
	
	
	 //document.getElementById("fin_year").options[0].selected=rcells.item(3).lastChild.value;
	// alert("4 value "+rcells.item(4).lastChild.value);
	document.Old_Pay_Scale.add.disabled = true;
	document.Old_Pay_Scale.update.disabled = false;
	document.Old_Pay_Scale.delete1.disabled = false;
	document.Old_Pay_Scale.validate.disabled = false;

}


function loadband()
{
	var payval=document.Old_Pay_Scale.payband.value;
	
	
	
	//alert("element type is :::"+document.func_as_pay_ele_form.pay_type.value);
	//var ele_type=document.func_as_pay_ele_form.pay_type.value;
	
	//alert("payband calling");
	xmlht = getxmlhttpObject();
	if (xmlht == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	//empn=document.getElementById("txtEmployeeid").value;
	//var offid=document.getElementById("off_id").value;
	if(document.Old_Pay_Scale.payband.selectedIndex==0)
	{
	}else
	{
		var urlnew = "../../../../Old_Pay_Scale?command=loadpay_ele&pay_type=" + payval;
	
		xmlht.open("GET", urlnew, true);
		xmlht.onreadystatechange = function()
	{
		if(xmlht.readyState==4)
        {
          if(xmlht.status==200)
          { 
        	
               var respe=xmlht.responseXML.getElementsByTagName("response")[0];
               var command=respe.getElementsByTagName("command")[0].firstChild.nodeValue;
                var flag=respe.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(command=="loadpay_ele")
                {
                if(flag=="failure")
                {
                	clear1();
                	alert("Sorry! Pay Element Not Found");
                	
                }
                else if(flag=="Success")
                {
                	//alert("success reply");
              	var pay_ele = document.getElementById("fin_year");
                /*	try {
                		pay_ele.innerHTML = "";
                	} catch (e) {
                		pay_ele.innerText = "";
                	}*/
                	
                	document.Old_Pay_Scale.fin_year.length=1;
                	var idlen = respe.getElementsByTagName("pay_element_id").length;
                	//var i = 1;
                	for (var i = 1; i <= idlen; i++) {
                		
                		try{
                			
                	var ids=respe.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
                	var disp=respe.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
                	
                	//alert(ids+","+disp);
                		var option = document.createElement("OPTION");
                		option.text = disp;
                		option.value = ids;
                		try {
                			pay_ele.add(option);
                		} catch (errorObject) {
                			pay_ele.add(option, null);
                		}
                		
                		
                		
                	}
                		catch(Ex)
                		{
                			//error
                		}
                	}
                	
                	
                	
                }
                }
          }
        }
		
	};
	xmlht.send(null);
	}
	
	//call('geting');
	return true;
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

	var len = response.getElementsByTagName("old_payscale_code").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{

	for ( var i = ll; i <=ul; i++) {

		var gradepay_code = response.getElementsByTagName("gradepay_code")[i].firstChild.nodeValue;
		var old_payscale_code = response
				.getElementsByTagName("old_payscale_code")[i].firstChild.nodeValue;
		var old_pay_scale = response.getElementsByTagName("old_pay_scale")[i].firstChild.nodeValue;
		var gradepay = response.getElementsByTagName("gradepay")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;
		var PAY_BAND_CODE = response.getElementsByTagName("PAY_BAND_CODE")[i].firstChild.nodeValue;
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
		var tid = document.createTextNode(old_payscale_code);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(old_pay_scale);
		td2.appendChild(tdesc);
		
		var scid = document.createElement("TEXT");
		scid.type = "hidden";
		scid.name = "hidd";
		scid.id = "hidd";
		scid.value = PAY_BAND_CODE;
		td2.appendChild(scid);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(gradepay);
		td3.appendChild(grad);
		tr.appendChild(td3);
		/*
		 * 
		 * var sch_id=document.createElement("input"); sch_id.type="text";
		 * sch_id.name="adjyear"; sch_id.value=adjyear;
		 */
		// var td4 = document.createElement("TD");
		var sch_id = document.createElement("TEXT");
		sch_id.type = "hidden";
		sch_id.name = "hidd";
		sch_id.id = "hidd";
		sch_id.value = parseInt(gradepay_code);
		// alert("grad value is"+gradepay_code);

		// var code = document.createTextNode(gradepay_code);
		td3.appendChild(sch_id);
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
	document.Old_Pay_Scale.fin_year.length=1;
	document.Old_Pay_Scale.fin_year.selectedIndex = 0;
	document.Old_Pay_Scale.payband.selectedIndex=0;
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
		var opt = document.getElementById("fin_year").value;
		if (document.Old_Pay_Scale.scale_Code.value == "") {
			alert("Enter the Old Pay Scale Code");
			document.getElementById("scale_Code").focus();
		} else if (document.Old_Pay_Scale.old_scale.value == "") {
			alert("Enter the Old Pay Scale");
			document.getElementById("old_scale").focus();
		} else if (document.getElementById("fin_year").value == 0) {
			alert("please choose Grade Pay");
			document.getElementById("fin_year").focus();

		} else {
			scale_Code = document.getElementById("scale_Code").value;

			old_scale = document.getElementById("old_scale").value;
			var opt = document.getElementById("fin_year").value;

			url = "../../../../Old_Pay_Scale?command=Add&old_scale="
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
		if (document.getElementById("fin_year").value == 0) {
			alert("please choose Grade Pay");
			document.getElementById("fin_year").focus();

		} else {

			var opt = document.getElementById("fin_year").value;
			url = "../../../../Old_Pay_Scale?command=Update&old_scale="
					+ old_scale + "&scale_Code=" + scale_Code + "&payscale="
					+ opt;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}

	} else if (command == "Delete") {
		scale_Code = document.getElementById("scale_Code").value;
		old_scale = document.getElementById("old_scale").value;

		url = "../../../../Old_Pay_Scale?command=Delete&tid1=" + scale_Code;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {

		document.Old_Pay_Scale.old_scale.focus();
		url = "../../../../Old_Pay_Scale?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		scale_Code = document.getElementById("scale_Code").value;
		old_scale = document.getElementById("old_scale").value;

		url = "../../../../Old_Pay_Scale?command=validate&tid1="
				+ scale_Code;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.Old_Pay_Scale.action = "../../../../old_pay_scale_report?type="
				+ cmbReportType;
		document.Old_Pay_Scale.method = "POST";
		document.Old_Pay_Scale.submit();
		return true;

	}

}
