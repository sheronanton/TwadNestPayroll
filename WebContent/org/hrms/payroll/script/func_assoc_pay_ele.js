var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
function pauseJS(timeInMilliS) {
	var date = new Date();
	var curDate = null;
	do { curDate = new Date(); }
	while(curDate-date < timeInMilliS);
	}
function loadvalue(empid) {
	document.getElementById('txtPayEleSub').length = 1;
	//document.getElementById('txtPayEleType').length = 1;
	//document.getElementById('pay_element_id').length = 1;
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	try
	{

	document.func_as_pay_ele_form.func_name.value = rcells.item(2).firstChild.nodeValue;
	
	document.func_as_pay_ele_form.txtPayEleType.value = rcells.item(3).lastChild.value;

//new source


	
		var Caty=document.func_as_pay_ele_form.txtPayEleType.value;
	
			url="../../../../HRM_Pay_Element_Config?command=SubType&txtPayEleType=" + Caty;
			var reqq=getxmlhttpObject();
			reqq.open("GET",url,true);   
			reqq.onreadystatechange=function()
			{
				if(reqq.readyState==4)
				{ 
					if(reqq.status==200)
					{
						var respponse=reqq.responseXML.getElementsByTagName("response")[0];
						var ress=respponse.getElementsByTagName("status")[0].firstChild.nodeValue;
						if(ress=="success")
						{
							var len = respponse.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
							//document.getElementById('txtPayEleSub').length = 1;
							for ( var i =0; i <len; i++) {
								var INSTN_ID = respponse.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
								//alert(INSTN_ID);
								var INSTN_NAME = respponse.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
								var opt = document.createElement("option");
								opt.setAttribute('value',INSTN_ID);
								opt.innerHTML =INSTN_NAME;
								document.forms["func_as_pay_ele_form"].elements["txtPayEleSub"].appendChild(opt);
							}
							document.func_as_pay_ele_form.txtPayEleSub.value = rcells.item(4).lastChild.value;
							document.getElementById('pay_element_id').length = 1;
						}
					}
					
				}
			};   
			reqq.send(null);
		
		

	

	
	//pauseJS(500);
	
	
	//Load_Name();
//new source
//document.getElementById('pay_element_id').length = 1;
		var Caaty=rcells.item(4).lastChild.value;
		//alert("Caaty"+Caaty);
		
			url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caaty;
			var reeeq=getxmlhttpObject();
			reeeq.open("GET",url,true);   
			reeeq.onreadystatechange=function()
			{
				if(reeeq.readyState==4)
				{ 
					if(reeeq.status==200)
					{  
						var response=reeeq.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
							//document.getElementById('pay_element_id').length = 1;
							for ( var i =0; i <len; i++) {
								var INSTN_BRANCH_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
							//	alert(INSTN_BRANCH_ID);
								var INSTN_BRANCH_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
								var opt = document.createElement("option");
								opt.setAttribute('value',INSTN_BRANCH_ID);
								opt.innerHTML =INSTN_BRANCH_NAME;
								document.forms["func_as_pay_ele_form"].elements["pay_element_id"].appendChild(opt);
							}
							var valnew=rcells.item(5).lastChild.value;
						//	alert(valnew);
							document.func_as_pay_ele_form.pay_element_id.value = rcells.item(5).lastChild.value;
						}
					}
				}
			};   
			reeeq.send(null);
	
		
	
	//pauseJS(500);
			
	//alert(rcells.item(5).lastChild.value);
	
	//alert(rcells.item(4).lastChild.value);
	
	
	//setTimeout(Load_SubType(),10000);
	
	//pauseJS(500);
	
	//setTimeout(Load_Name(),14000);
	
	
	//pauseJS(500);
		
	
	document.func_as_pay_ele_form.busi_1.value = rcells.item(3).firstChild.nodeValue;
	document.func_as_pay_ele_form.busi_2.value = rcells.item(4).firstChild.nodeValue;
	document.func_as_pay_ele_form.busi_3.value = rcells.item(5).firstChild.nodeValue;

	}
	catch(er)
	{
		//alert(er);
	}

	 document.func_as_pay_ele_form.pay_element_id.disabled = true;
	 document.func_as_pay_ele_form.txtPayEleSub.disabled = true;
	 document.func_as_pay_ele_form.txtPayEleType.disabled = true;
	document.func_as_pay_ele_form.add.disabled = true;
	document.func_as_pay_ele_form.update.disabled = false;
	document.func_as_pay_ele_form.delete1.disabled = false;
	document.func_as_pay_ele_form.validate.disabled = false;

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
	var len = response.getElementsByTagName("pay_element_id").length;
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

	var len = response.getElementsByTagName("pay_element_id").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
		for ( var i = ll; i < ul; i++) {

			var pay_element_id = response.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;

			var PAY_ELEMENT_TYPE_ID = response.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[i].firstChild.nodeValue;
			var ELEMENT_SUB_TYPE = response.getElementsByTagName("ELEMENT_SUB_TYPE")[i].firstChild.nodeValue;
			var pay_element_name = response
			.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
			var function_name =
				response.getElementsByTagName("function_name")[i].firstChild.nodeValue;
			if(function_name=="null")
				function_name="";
			var business_rule1 =
				response.getElementsByTagName("business_rule1")[i].firstChild.nodeValue;
			if(business_rule1=="null")
				business_rule1="";
			var business_rule2 =
				response.getElementsByTagName("business_rule2")[i].firstChild.nodeValue;
			if(business_rule2=="null")
				business_rule2="";
			var business_rule3 =
				response.getElementsByTagName("business_rule3")[i].firstChild.nodeValue;
			if(business_rule3=="null")
				business_rule3="";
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
			var tid = document.createTextNode(pay_element_name);
			td1.appendChild(tid);
			tr.appendChild(td1);

			var td2 = document.createElement("TD");
			var office_name = document.createTextNode(function_name);
			td2.appendChild(office_name);
			tr.appendChild(td2);

			var td3 = document.createElement("TD");
			var business_rule1 = document.createTextNode(business_rule1);
			td3.appendChild(business_rule1);
			var s_id = document.createElement("TEXT");
			s_id.type = "hidden";
			s_id.name = "hidd";
			s_id.id = "hidd";
			s_id.value = PAY_ELEMENT_TYPE_ID;		
			td3.appendChild(s_id);
			tr.appendChild(td3);

			var td4 = document.createElement("TD");
			var business_rule2 = document.createTextNode(business_rule2);
			td4.appendChild(business_rule2);

			var sc_id = document.createElement("TEXT");
			sc_id.type = "hidden";
			sc_id.name = "hidd";
			sc_id.id = "hidd";
			sc_id.value = ELEMENT_SUB_TYPE;		
			td4.appendChild(sc_id);

			tr.appendChild(td4);

			var td5 = document.createElement("TD");
			var business_rule3 = document.createTextNode(business_rule3);
			td5.appendChild(business_rule3);

			var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			sch_id.value = pay_element_id;		
			td5.appendChild(sch_id);
			tr.appendChild(td5);

			tlist.appendChild(tr);

			seq++;
		}
	}
	catch(err)
	{
		// err
	}

	document.func_as_pay_ele_form.func_name.focus();
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;

}



function Load_SubType(){
	try
	{
		document.getElementById('txtPayEleSub').length = 1;
		var Caty=document.func_as_pay_ele_form.txtPayEleType.value;
		if(Caty!=0){
			url="../../../../HRM_Pay_Element_Config?command=SubType&txtPayEleType=" + Caty;
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
							document.getElementById('txtPayEleSub').length = 1;
							for ( var i =0; i <len; i++) {
								var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
								var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
								var opt = document.createElement("option");
								opt.setAttribute('value',INSTN_ID);
								opt.innerHTML =INSTN_NAME;
								document.forms["func_as_pay_ele_form"].elements["txtPayEleSub"].appendChild(opt);
							}
						}
					}
					return true;
				}
			};   
			req.send(null);
		}
		
	}
	catch(E)
	{
		return false;
	}
}


function Load_Name(){
	try{
		document.getElementById('pay_element_id').length = 1;
		var Caty=document.func_as_pay_ele_form.txtPayEleSub.value;
		if(Caty!=0)
		{
			url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caty;
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{  
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
							document.getElementById('pay_element_id').length = 1;
							for ( var i =0; i <len; i++) {
								var INSTN_BRANCH_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
								var INSTN_BRANCH_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
								var opt = document.createElement("option");
								opt.setAttribute('value',INSTN_BRANCH_ID);
								opt.innerHTML =INSTN_BRANCH_NAME;
								document.forms["func_as_pay_ele_form"].elements["pay_element_id"].appendChild(opt);
							}
						}
					}
				}
			};   
			req.send(null);
		}
		return true;
	}
	catch(E)
	{
		return false;
	}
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

			}
			else if (command == "loadname") {
				if (flag == 'success') {
					//alert("loadingvalue called");

					var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;

					//alert("responce office name is  :"+office_n);
					document.getElementById("func_name").value = office_n;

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

					document.func_as_pay_ele_form.func_name.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					clear1();

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					document.func_as_pay_ele_form.func_name.disabled = false;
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

					document.func_as_pay_ele_form.func_name.disabled = false;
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

	
	/*var cmbpage = document.getElementById("txtPayEleSub");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}
	
	var cmage = document.getElementById("pay_element_id");

	try {
		cmage.innerHTML = "";
	} catch (e) {
		cmage.innerText = "";
	}*/
	document.func_as_pay_ele_form.txtPayEleType.value=0;
	document.func_as_pay_ele_form.txtPayEleSub.value=0;
	document.func_as_pay_ele_form.busi_1.value = "";
	document.func_as_pay_ele_form.busi_2.value = "";
	document.func_as_pay_ele_form.busi_3.value = "";
	document.func_as_pay_ele_form.func_name.value = "";
	document.func_as_pay_ele_form.pay_element_id.selectedIndex = 0;
	document.func_as_pay_ele_form.pay_element_id.focus();
	document.func_as_pay_ele_form.pay_element_id.disabled = false;
	document.func_as_pay_ele_form.txtPayEleSub.disabled = false;
	document.func_as_pay_ele_form.txtPayEleType.disabled = false;
	document.func_as_pay_ele_form.add.disabled = false;
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var func_name, pay_element_id,busi_1,busi_2,busi_3;
	var url = "";
	if (command == "Add") {

		if (document.func_as_pay_ele_form.func_name.value == "") {
			alert("Enter the Function Name");
			document.getElementById("func_name").focus();
		}   else if (document.func_as_pay_ele_form.pay_element_id.value ==0) {
			alert("Choose Pay Element ID");
			document.getElementById("pay_element_id").focus();
		} 
		else {
			func_name = document.getElementById("func_name").value;
			busi_1 = document.getElementById("busi_1").value;
			busi_2 = document.getElementById("busi_2").value;
			busi_3 = document.getElementById("busi_3").value;


			pay_element_id = document.getElementById("pay_element_id").value;
			// var opt = document.getElementById("fin_year").value;

			url = "../../../../func_assoc_pay_ele?command=Add&pay_element_id="
				+ pay_element_id + "&func_name=" + func_name+ "&busi_1=" + busi_1+ "&busi_2=" + busi_2+ "&busi_3=" + busi_3;
			// alert("add url is"+url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} else if (command == "Update") {

		if (document.func_as_pay_ele_form.func_name.value == "") {
			alert("Enter the Function Name");
			document.getElementById("func_name").focus();
		}   else if (document.func_as_pay_ele_form.pay_element_id.value ==0) {
			alert("Choose Pay Element ID");
			document.getElementById("pay_element_id").focus();
		} 
		else {
			func_name = document.getElementById("func_name").value;
			busi_1 = document.getElementById("busi_1").value;
			busi_2 = document.getElementById("busi_2").value;
			busi_3 = document.getElementById("busi_3").value;


			pay_element_id = document.getElementById("pay_element_id").value;
			url = "../../../../func_assoc_pay_ele?command=Update&pay_element_id="
				+ pay_element_id + "&func_name=" + func_name+ "&busi_1=" + busi_1+ "&busi_2=" + busi_2+ "&busi_3=" + busi_3;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}


	} 
	else if (command == "Delete") {
		pay_element_id = document.getElementById("pay_element_id").value;
		// pay_element_id = document.getElementById("pay_element_id").value;

		url = "../../../../func_assoc_pay_ele?command=Delete&pay_element_id="
			+ pay_element_id ;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") {
		//alert(";ca;;");
		//document.func_assoc_pay_ele_form.func_name.focus();
		url = "../../../../func_assoc_pay_ele?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		func_name = document.getElementById("func_name").value;
		pay_element_id = document.getElementById("pay_element_id").value;

		url = "../../../../func_assoc_pay_ele?command=validate&pay_element_id="
			+ pay_element_id ;


		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.func_as_pay_ele_form.action = "../../../../func_assoc_pay_ele_report?type="
			+ cmbReportType;
		document.func_as_pay_ele_form.method = "POST";
		document.func_as_pay_ele_form.submit();
		return true;

	}

}
