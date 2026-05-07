var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response,response11 ;
var pagesize = 10;

var ln=0;

function loadvalue(empid) {
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	
	document.instn_bran_form.bran_id.disabled = true;
	document.instn_bran_form.sr_no.value = rcells.item(1).firstChild.nodeValue;
	document.instn_bran_form.bran_id.value = rcells.item(1).firstChild.nodeValue;
	document.instn_bran_form.bran_name.value = rcells.item(2).firstChild.nodeValue;
	document.instn_bran_form.bran_sh_code.value = rcells.item(3).firstChild.nodeValue;
	document.instn_bran_form.addr1.value = rcells.item(5).firstChild.nodeValue;
	document.instn_bran_form.addr2.value = rcells.item(6).firstChild.nodeValue;
	document.instn_bran_form.addr3.value = rcells.item(7).firstChild.nodeValue;
	document.instn_bran_form.city.value = rcells.item(8).firstChild.nodeValue;
	document.instn_bran_form.dist_code.value = rcells.item(9).firstChild.nodeValue;
		
	document.instn_bran_form.inst_id.value = rcells.item(9).lastChild.value;
	
	document.instn_bran_form.add.disabled = true;
	document.instn_bran_form.update.disabled = false;
	document.instn_bran_form.delete1.disabled = false;
	document.instn_bran_form.validate.disabled = false;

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
	var len = response.getElementsByTagName("instn_branch_id").length;
	
	
	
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

	
	
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	//alert("lower "+ll +"upper "+ul);
	try
	{
		//alert("entering");

	for ( var i = ll; i < ul; i++) {
//alert("loop started");
		var instn_branch_id = response.getElementsByTagName("instn_branch_id")[i].firstChild.nodeValue;
		var instn_branch_name = response
				.getElementsByTagName("instn_branch_name")[i].firstChild.nodeValue;
		var instn_branch_short_name = response.getElementsByTagName("instn_branch_short_name")[i].firstChild.nodeValue;
		var instn_name = response.getElementsByTagName("instn_name")[i].firstChild.nodeValue;
		var address1 = response.getElementsByTagName("address1")[i].firstChild.nodeValue;
		var address2 = response.getElementsByTagName("address2")[i].firstChild.nodeValue;
		if(address2=="null")
		{
			//alert("is null");
			address2="";
		}
		var address3 = response.getElementsByTagName("address3")[i].firstChild.nodeValue;
		if(address3=="null")
		{
			//alert("is null");
			address3="";
		}
		var city = response.getElementsByTagName("city")[i].firstChild.nodeValue;
		var district_code = response.getElementsByTagName("district_code")[i].firstChild.nodeValue;
		//var process_flow_status_id = response.getElementsByTagName("process_flow_status_id")[i].firstChild.nodeValue;
		var instn_id = response.getElementsByTagName("instn_id")[i].firstChild.nodeValue;
		
		//alert("problem no");
		
		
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
		var aa = document.createTextNode(instn_branch_id);
		td1.appendChild(aa);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var bb = document.createTextNode(instn_branch_name);
		td2.appendChild(bb);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var cc = document.createTextNode(instn_branch_short_name);
		td3.appendChild(cc);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var dd = document.createTextNode(instn_name);
		td4.appendChild(dd);
		tr.appendChild(td4);
		
		var td5 = document.createElement("TD");
		var ee = document.createTextNode(address1);
		td5.appendChild(ee);
		tr.appendChild(td5);
		
		var td6 = document.createElement("TD");
		var ff = document.createTextNode(address2);
		td6.appendChild(ff);
		tr.appendChild(td6);
		
		var td7 = document.createElement("TD");
		var gg = document.createTextNode(address3);
		td7.appendChild(gg);
		tr.appendChild(td7);
		
		var td8 = document.createElement("TD");
		var hh = document.createTextNode(city);
		td8.appendChild(hh);
		tr.appendChild(td8);
		
		var td9 = document.createElement("TD");
		var ii = document.createTextNode(district_code);
		td9.appendChild(ii);
		
		var sch_id = document.createElement("TEXT");
		sch_id.type = "hidden";
		sch_id.name = "hidd";
		sch_id.id = "hidd";
		sch_id.value = instn_id;
		
		td9.appendChild(sch_id);
		tr.appendChild(td9);
	

		tlist.appendChild(tr);

		seq++;
	}
	}
	catch(err)
	{
		//problem
	}

	document.instn_bran_form.bran_id.focus();
	document.instn_bran_form.update.disabled = true;
	document.instn_bran_form.delete1.disabled = true;
	document.instn_bran_form.validate.disabled = true;
	

}
function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
//			alert(command);
//			alert(flag);
			if (command == "get") {
				if (flag == 'success') {
//					alert("under responce");
					changepagesize();
					changepage();
					
					clear1();

				} else {

					document.getElementById("bran_id").value = "";
					document.getElementById("bran_name").value = "";
					alert("Failure in loading values");
				}

			} else if (command == "Add") {
				if (flag == 'success') {

					call('get');

					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;
					alert("Added Successfully");
					//ln=ln+1;
					//clear1();

				} else if (flag == 'same')
					alert("Record Already Exists");
				else
					alert("Record not Saved");

			} else if (command == "Update") {
				if (flag == 'success') {
					call('get');
					alert("Update Successfully");
					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;

					document.instn_bran_form.bran_id.disabled = false;
					document.instn_bran_form.validate.disabled = true;
					//ln=ln+1;
					//clear1();

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					call('get');

					document.instn_bran_form.bran_id.disabled = false;
					document.instn_bran_form.validate.disabled = true;
					alert("Deleted Successfully");
					//clear1();
					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;
					document.instn_bran_form.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					call('get');

					document.instn_bran_form.bran_id.disabled = false;
					document.instn_bran_form.validate.disabled = true;

					alert("validated Successfully");

					//clear1();
					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;
					document.instn_bran_form.add.disabled = false;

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
function clearall()
{
	window.location.reload(true);
}

function clear1() {
	//document.instn_bran_form.bran_id.value = ln+1;//(parseInt(document.instn_bran_form.sr_no.value));
	document.instn_bran_form.bran_name.value = "";
	//document.instn_bran_form.inst_id.selectedIndex = 0;
	document.instn_bran_form.bran_name.focus();
	document.instn_bran_form.bran_id.disabled = true;
	document.instn_bran_form.addr1.value = "";
	document.instn_bran_form.addr2.value = "";
	document.instn_bran_form.addr3.value = "";
	document.instn_bran_form.city.value = "";
	document.instn_bran_form.dist_code.selectedIndex = 0;
	document.instn_bran_form.bran_sh_code.value = "";
	//sr_no
	
	document.instn_bran_form.add.disabled = false;
	document.instn_bran_form.update.disabled = true;
	document.instn_bran_form.delete1.disabled = true;
	document.instn_bran_form.validate.disabled = true;
	autogen();

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var bran_id = 0, bran_name;
	var url = "";
	if (command == "Add") {

		
		//if (document.instn_bran_form.bran_id.value == "") {
			//alert("Enter the Branch ID");
			//document.getElementById("bran_id").focus();
		//} else 
			if (document.instn_bran_form.bran_name.value == "") {
			alert("Enter the Branch Name");
			document.getElementById("bran_name").focus();
		}else if (document.getElementById("inst_id").value == 0) {
			alert("please Select Institution Name");
			document.getElementById("inst_id").focus();

		} 
		else if (document.instn_bran_form.addr1.value == "") {
			alert("Enter the Address1 ");
			document.getElementById("addr1").focus();
		}
		
		else if (document.instn_bran_form.city.value == "") {
			alert("Enter the City");
			document.getElementById("city").focus();
		}
		else if (document.instn_bran_form.dist_code.value == 0) {
			alert("Choose the District ");
			document.getElementById("dist_code").focus();
		}
		else if (document.instn_bran_form.bran_sh_code.value == "") {
			alert("Enter the Branch Short Code");
			document.getElementById("bran_sh_code").focus();
		}
		//else if ((document.instn_bran_form.addr2.value == "") ||(document.instn_bran_form.addr3.value == "") ) 
		//{
			
			//document.getElementById("addr2").value="--NULL--";
			//document.getElementById("addr3").value="--NULL--";
			//alert(" Address 1 & 2 is Empty");
		//}
		 else {
			
			
			bran_id = parseInt(document.getElementById("sr_no").value);

			bran_name = document.getElementById("bran_name").value;
			var opt = document.getElementById("inst_id").value;
			var addr1=document.instn_bran_form.addr1.value;
			var addr2=document.instn_bran_form.addr2.value;
			var addr3=document.instn_bran_form.addr3.value;
			var cityy=document.instn_bran_form.city.value;
			var dis_code=parseInt(document.getElementById("dist_code").value);
			var sh_code=document.getElementById("bran_sh_code").value;
			//var inst_id=document.getElementById("inst_id").value;

			url = "../../../../instn_branch?command=Add&bran_name="+ bran_name + "&bran_id=" + bran_id + "&combo_val="+ opt+"&addr1="+ addr1+"&addr2="+ 
			addr2+"&addr3="+ addr3+"&cityy="+ cityy+"&dis_code="+ dis_code+"&sh_code="+ sh_code;
			//alert(url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		//if (document.instn_bran_form.bran_id.value == "") {
		//	alert("Enter the Branch ID");
		//	document.getElementById("bran_id").focus();
	//	} else 
			if (document.instn_bran_form.bran_name.value == "") {
			alert("Enter the Branch Name");
			document.getElementById("bran_name").focus();
		}else if (document.getElementById("inst_id").value == 0) {
			alert("please Select Institution Name");
			document.getElementById("inst_id").focus();

		} 
		else if (document.instn_bran_form.addr1.value == "") {
			alert("Enter the Address1 ");
			document.getElementById("addr1").focus();
		}
		
		else if (document.instn_bran_form.city.value == "") {
			alert("Enter the City");
			document.getElementById("city").focus();
		}
		else if (document.instn_bran_form.dist_code.value == "") {
			alert("Enter the District Code");
			document.getElementById("dist_code").focus();
		}
		else if (document.instn_bran_form.bran_sh_code.value == "") {
			alert("Enter the Branch Short Code");
			document.getElementById("bran_sh_code").focus();
		}
		//else if ((document.instn_bran_form.addr2.value == "") ||(document.instn_bran_form.addr3.value == "") ) {
			
			//document.getElementById("addr2").value="--NULL--";
			//document.getElementById("addr3").value="--NULL--";
			//alert(" Address 1 & 2 is Empty");
		//}
		 else {
			
			
			bran_id = parseInt(document.getElementById("sr_no").value);

			bran_name = document.getElementById("bran_name").value;
			var opt = document.getElementById("inst_id").value;
			var addr1=document.instn_bran_form.addr1.value;
			var addr2=document.instn_bran_form.addr2.value;
			var addr3=document.instn_bran_form.addr3.value;
			var cityy=document.instn_bran_form.city.value;
			var dis_code=parseInt(document.getElementById("dist_code").value);
			var sh_code=document.getElementById("bran_sh_code").value;
			//var inst_id=document.getElementById("inst_id").value;
			//url = "../../../../../instn_branch?command=Update&bran_name="
					//+ bran_name + "&bran_id=" + bran_id + "&payscale="
					//+ opt;

			url = "../../../../instn_branch?command=Update&bran_name="+ bran_name + "&bran_id=" + bran_id + "&combo_val="+ opt+"&addr1="+ addr1+"&addr2="+ 
			addr2+"&addr3="+ addr3+"&cityy="+ cityy+"&dis_code="+ dis_code+"&sh_code="+ sh_code;
			//alert(url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}

	} else if (command == "Delete") {
		bran_id = document.getElementById("sr_no").value;
		url = "../../../../instn_branch?command=Delete&tid1=" + bran_id;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {
//alert("work first");
		document.instn_bran_form.bran_name.focus();
		var inst_id=document.getElementById("inst_id").value;
		
		url = "../../../../instn_branch?command=get&inst_id="+inst_id;
//alert(url);
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		
		//alert("work last");
	} else if (command == "validate") {
		bran_id = document.getElementById("sr_no").value;
		url = "../../../../instn_branch?command=validate&tid1="+ bran_id;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.instn_bran_form.action = "../../../../instn_branch_report?type="
				+ cmbReportType;
		document.instn_bran_form.method = "POST";
		document.instn_bran_form.submit();
		return true;

	}

}

function autogen()
{
	url = "../../../../instn_branch?command=autogen";

	

	//xmlhttp.onreadystatechange =
	xmlhttp.onreadystatechange=function()
	{
		if (xmlhttp.readyState == 4) 
		{
			if (xmlhttp.status == 200) 
			{
				response11 = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command = response11.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag = response11.getElementsByTagName("flag")[0].firstChild.nodeValue;
				if (command == "autogen") 
				{
					if (flag == 'success')
					{
						ln= parseInt(response11.getElementsByTagName("length")[0].firstChild.nodeValue);
						//alert("my length "+(ln+1));
						//alert("ln val"+ln);
						document.instn_bran_form.sr_no.value = ln+1;
						document.instn_bran_form.bran_id.value="";
	
					} 
					else 
					{
	
						alert("Failure in max value load");
					}
	
				}
			}
			else
			{
				alert("something problem");
			}
		
		}
	}
	xmlhttp.open("GET", url, true);	
			
	xmlhttp.send(null);
}
