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
	
	document.instn_bran_form.inst_id.disabled = true;
	document.instn_bran_form.bran_id.disabled = true;
	document.instn_bran_form.inst_id.value = rcells.item(1).lastChild.value;
	document.instn_bran_form.bran_id.value = rcells.item(2).firstChild.nodeValue;
	document.instn_bran_form.bran_name.value = rcells.item(3).firstChild.nodeValue;
	document.instn_bran_form.bran_st_name.value = rcells.item(4).firstChild.nodeValue;
	document.instn_bran_form.micr.value = rcells.item(5).firstChild.nodeValue;
	document.instn_bran_form.ifsc.value = rcells.item(6).firstChild.nodeValue;
	document.instn_bran_form.addr1.value = rcells.item(7).firstChild.nodeValue;
	document.instn_bran_form.addr2.value = rcells.item(8).firstChild.nodeValue;
	document.instn_bran_form.addr3.value = rcells.item(9).firstChild.nodeValue;
	document.instn_bran_form.city.value = rcells.item(10).firstChild.nodeValue;
	document.instn_bran_form.pincode.value = rcells.item(11).firstChild.nodeValue;
	document.instn_bran_form.dist.value = rcells.item(12).lastChild.value;
	//document.instn_bran_form.city.value = rcells.item(13).lastChild.value;
		
	//document.instn_bran_form.inst_id.value = rcells.item(9).lastChild.value;
	
	document.instn_bran_form.add.disabled = true;
	document.instn_bran_form.update.disabled = false;
	document.instn_bran_form.delete1.disabled = false;
//	document.instn_bran_form.validate.disabled = true;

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
	var len = response.getElementsByTagName("bank_branch_id").length;
	
	
	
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

	var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success'){
//		alert(flag)
	
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	//alert("lower "+ll +"upper "+ul);
	try
	{
var bank_id = response.getElementsByTagName("bank_id")[1].firstChild.nodeValue;	
document.getElementById("inst_id").value=bank_id;
	for ( var i = ll; i < ul; i++) {
//alert("loop started");
		var bank_name = response.getElementsByTagName("bank_name")[i].firstChild.nodeValue;
		var bank_id = response
				.getElementsByTagName("bank_id")[i].firstChild.nodeValue;
		var bank_branch_id = response.getElementsByTagName("bank_branch_id")[i].firstChild.nodeValue;
		var bank_branch_name = response.getElementsByTagName("bank_branch_name")[i].firstChild.nodeValue;
		if(bank_branch_name=="null")
		{
			
			bank_branch_name="";
		}
		var micr_code = response.getElementsByTagName("micr_code")[i].firstChild.nodeValue;
		if(micr_code=="null")
		{
			//alert("is null");
			micr_code="";
		}
		var bank_branch_short_name = response.getElementsByTagName("bank_branch_short_name")[i].firstChild.nodeValue;
		if(bank_branch_short_name=="null")
		{
			//alert("is null");
			bank_branch_short_name="";
		}
		var ifsc_code = response.getElementsByTagName("ifsc_code")[i].firstChild.nodeValue;
		if(ifsc_code=="null")
		{
			//alert("is null");
			ifsc_code="";
		}
		var address1 = response.getElementsByTagName("address1")[i].firstChild.nodeValue;
		if(address1=="null")
		{
			//alert("is null");
			address1="";
		}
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
		if(city=="null")
		{
			//alert("is null");
			city="";
		}
		var pincode = response.getElementsByTagName("pincode")[i].firstChild.nodeValue;
		if(pincode=="null")
		{
			//alert("is null");
			pincode="";
		}
		//var process_flow_status_id = response.getElementsByTagName("process_flow_status_id")[i].firstChild.nodeValue;
		var district_name = response.getElementsByTagName("district_name")[i].firstChild.nodeValue;
		if(district_name=="null")
		{
			//alert("is null");
			district_name="";
		}
		//alert("problem no");
		
		
		var district_code = response.getElementsByTagName("district_code")[i].firstChild.nodeValue;
		if(district_code=="null")
		{
			//alert("is null");
			district_code="";
		}
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		

			var url = "javascript:loadvalue('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			tr.appendChild(td);
	

		var td1 = document.createElement("TD");
		var aa = document.createTextNode(bank_name);
		td1.appendChild(aa);
		
		
		var sch_id = document.createElement("TEXT");
		sch_id.type = "hidden";
		sch_id.name = "hidd";
		sch_id.id = "hidd";
		sch_id.value = bank_id;
		td1.appendChild(sch_id);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var bb = document.createTextNode(bank_branch_id);
		td2.appendChild(bb);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var cc = document.createTextNode(bank_branch_name);
		td3.appendChild(cc);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var dd = document.createTextNode(bank_branch_short_name);
		td4.appendChild(dd);
		tr.appendChild(td4);
		
		var td5 = document.createElement("TD");
		var ee = document.createTextNode(micr_code);
		td5.appendChild(ee);
		tr.appendChild(td5);
		
		var td6 = document.createElement("TD");
		var ff = document.createTextNode(ifsc_code);
		td6.appendChild(ff);
		tr.appendChild(td6);
		
		var td7 = document.createElement("TD");
		var gg = document.createTextNode(address1);
		td7.appendChild(gg);
		tr.appendChild(td7);
		
		var td8 = document.createElement("TD");
		var hh = document.createTextNode(address2);
		td8.appendChild(hh);
		tr.appendChild(td8);
		
		var td9 = document.createElement("TD");
		var ii = document.createTextNode(address3);
		td9.appendChild(ii);
		tr.appendChild(td9);
		
		var td10 = document.createElement("TD");
		var jj = document.createTextNode(city);
		td10.appendChild(jj);
		tr.appendChild(td10);
		
		var td11 = document.createElement("TD");
		var kk = document.createTextNode(pincode);
		td11.appendChild(kk);
		tr.appendChild(td11);
		
		
		
		
		var td12 = document.createElement("TD");
		var ll = document.createTextNode(district_name);
		td12.appendChild(ll);
		
		var sch_id1 = document.createElement("TEXT");
		sch_id1.type = "hidden";
		sch_id1.name = "hidd";
		sch_id1.id = "hidd";
		sch_id1.value = district_code;
		
		td12.appendChild(sch_id1);
		tr.appendChild(td12);
	

		tlist.appendChild(tr);

		seq++;
	}
	}
	catch(err)
	{
		//problem
	}
	}
	else
	{
		

		 var iframe=document.getElementById("tblList");
        iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
            iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
        else
            iframe.innerText="There is No Date to Display";
        iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	
	}
	document.instn_bran_form.bran_id.focus();
	document.instn_bran_form.update.disabled = true;
	document.instn_bran_form.delete1.disabled = true;
	//document.instn_bran_form.validate.disabled = true;
	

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
					
					//clear1();

				} else {

					//document.getElementById("bran_id").value = "";
					//document.getElementById("bran_name").value = "";
					alert("Failure in loading values");
				}

			} else if (command == "Add") {
				if (flag == 'success') {

					changepage();

					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;
					alert("Added Successfully");
					//ln=ln+1;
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
					
					alert("Update Successfully");
					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;

					document.instn_bran_form.bran_id.disabled = false;
				//	document.instn_bran_form.validate.disabled = true;
					
					
					changepage();
					clear1();
				} else
				{
					alert("Failure in Update");
					clear1();
				}
			} else if (command == "Delete") {
				if (flag == 'success') {

					

					document.instn_bran_form.bran_id.disabled = false;
					//document.instn_bran_form.validate.disabled = true;
					alert("Deleted Successfully");
				
					document.instn_bran_form.update.disabled = true;
					document.instn_bran_form.delete1.disabled = true;
					document.instn_bran_form.add.disabled = false;
					changepage();
					clear1();
				} else {
					alert("Not success in Delete");
					clear1();
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					changepage();

					document.instn_bran_form.bran_id.disabled = false;
				//	document.instn_bran_form.validate.disabled = true;

					alert("validated Successfully");

					clear1();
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
function clear1() {
	//document.instn_bran_form.bran_id.value = ln+1;//(parseInt(document.instn_bran_form.sr_no.value));
	try
	{
		document.instn_bran_form.pincode.value = "";
	
	document.instn_bran_form.inst_id.selectedIndex = 0;
	document.instn_bran_form.bran_id.value = "";
	//document.instn_bran_form.inst_id.focus();
	//document.instn_bran_form.bran_id.disabled = true;
	document.instn_bran_form.addr1.value = "";
	document.instn_bran_form.addr2.value = "";
	document.instn_bran_form.addr3.value = "";
	document.instn_bran_form.city.value = "";
	//document.instn_bran_form.dist_code.value = "";
	document.instn_bran_form.bran_name.value = "";
	document.instn_bran_form.micr.value = "";
	document.instn_bran_form.ifsc.value = "";
	//document.instn_bran_form.addr3.value = "";
	document.instn_bran_form.bran_st_name.value = "";
	document.instn_bran_form.dist.selectedIndex = 0;
	//sr_no
	document.instn_bran_form.inst_id.disabled = false;
	document.instn_bran_form.bran_id.disabled = false;
	document.instn_bran_form.add.disabled = false;
	document.instn_bran_form.update.disabled = true;
	document.instn_bran_form.delete1.disabled = true;
	//document.instn_bran_form.validate.disabled = true;
	}catch(E)
	{
		//alert(E);
	}
	//autogen();

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var bran_id = 0, bank_name,bran_name,micr_code,bank_branch_short_name,ifsc_code,address1,address2,address3,city,pincode,district_name,district_code=0;
	var url = "";
	if (command == "Add") {

		
		 if (document.instn_bran_form.inst_id.value == 0) {
			alert("Select the Bank Name");
			document.getElementById("inst_id").focus();
		}
		/*
		 else if (document.instn_bran_form.bran_id.value == "") {
			alert("Enter the Branch ID");
			document.getElementById("bran_id").focus();
		}
		*/
		else if (document.instn_bran_form.pincode.value == "") {
			alert("Enter the Pincode");
			document.getElementById("pincode").focus();
		}
		else if (document.instn_bran_form.dist.value == 0) {
			alert("Select the District");
			document.getElementById("dist").focus();
		}
		 else {
			
			 pincode= document.instn_bran_form.pincode.value;
				var bnk_id=document.instn_bran_form.inst_id.value;
				bank_branch_id=document.instn_bran_form.bran_id.value;
				//document.instn_bran_form.bran_id.focus();
				//document.instn_bran_form.bran_id.disabled = true;
				address1=document.instn_bran_form.addr1.value;
				address2=document.instn_bran_form.addr2.value;
				address3=document.instn_bran_form.addr3.value;
				city=document.instn_bran_form.city.value;
				//document.instn_bran_form.dist_code.value = "";
				bran_name=document.instn_bran_form.bran_name.value;
				micr_code=document.instn_bran_form.micr.value;
				ifsc_code=document.instn_bran_form.ifsc.value;
				//document.instn_bran_form.addr3.value = "";
				bank_branch_short_name=document.instn_bran_form.bran_st_name.value;
				district_code=document.instn_bran_form.dist.value;

			url = "../../../../bnk_bran_mst?command=Add&bank_branch_id="+ bank_branch_id + "&bnk_id=" + bnk_id + "&pincode="+ pincode+"&address1="+ address1+"&address2="+ 
			address2+"&address3="+ address3+"&city="+ city+"&bran_name="+ bran_name+"&micr_code="+ micr_code+"&ifsc_code="+ ifsc_code+"&bank_branch_short_name="+ bank_branch_short_name+"&district_code="+ district_code;
			//alert(url);
			xmlhttp.open("POST", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		 if (document.instn_bran_form.inst_id.value == 0) {
				alert("Select the Bank Name");
				document.getElementById("inst_id").focus();
			}
			 else if (document.instn_bran_form.bran_id.value == "") {
				alert("Enter the Branch ID");
				document.getElementById("bran_id").focus();
			}
			else if (document.instn_bran_form.pincode.value == "") {
				alert("Enter the Pincode");
				document.getElementById("pincode").focus();
			}
			else if (document.instn_bran_form.dist.value == 0) {
				alert("Select the District");
				document.getElementById("dist").focus();
			}
			 else {
				
				 pincode= document.instn_bran_form.pincode.value;
					var bnk_id=document.instn_bran_form.inst_id.value;
					bank_branch_id=document.instn_bran_form.bran_id.value;
					//document.instn_bran_form.bran_id.focus();
					//document.instn_bran_form.bran_id.disabled = true;
					address1=document.instn_bran_form.addr1.value;
					address2=document.instn_bran_form.addr2.value;
					address3=document.instn_bran_form.addr3.value;
					city=document.instn_bran_form.city.value;
					//document.instn_bran_form.dist_code.value = "";
					bran_name=document.instn_bran_form.bran_name.value;
					micr_code=document.instn_bran_form.micr.value;
					ifsc_code=document.instn_bran_form.ifsc.value;
					//document.instn_bran_form.addr3.value = "";
					bank_branch_short_name=document.instn_bran_form.bran_st_name.value;
					district_code=document.instn_bran_form.dist.value;

			url = "../../../../bnk_bran_mst?command=Update&bank_branch_id="+ bank_branch_id + "&bnk_id=" + bnk_id + "&pincode="+ pincode+"&address1="+ address1+"&address2="+ 
			address2+"&address3="+ address3+"&city="+ city+"&bran_name="+ bran_name+"&micr_code="+ micr_code+"&ifsc_code="+ ifsc_code+"&bank_branch_short_name="+ bank_branch_short_name+"&district_code="+ district_code;
					xmlhttp.open("POST", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}

	} else if (command == "Delete") {
		var bnk_id=document.instn_bran_form.inst_id.value;
		bank_branch_id=document.instn_bran_form.bran_id.value;
		url = "../../../../bnk_bran_mst?command=Delete&bank_branch_id="+ bank_branch_id + "&bnk_id=" + bnk_id ;

		xmlhttp.open("POST", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {
//alert("work first");
		document.instn_bran_form.bran_name.focus();
		bank_id=document.instn_bran_form.inst_id.value;
		
		url = "../../../../bnk_bran_mst?command=get&bank_id="+bank_id;

		xmlhttp.open("POST", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		
		//alert("work last");
	} else if (command == "validate") {
		bran_id = document.getElementById("bran_id").value;
		url = "../../../../bnk_bran_mst?command=validate&tid1="+ bran_id;

		xmlhttp.open("POST", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.instn_bran_form.action = "../../../../bnk_bran_mst_report?type="
				+ cmbReportType;
		document.instn_bran_form.method = "POST";
		document.instn_bran_form.submit();
		return true;

	}

}
