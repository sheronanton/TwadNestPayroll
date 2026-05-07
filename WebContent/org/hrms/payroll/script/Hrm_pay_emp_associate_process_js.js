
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
function loadMonth() {

	var sales_year = document.getElementById("syear").value;
	var length = sales_year.length;
	// alert(length);
	if (length != 4)
		alert("Check Processing Year ");

	var dt = new Date();
	var year = dt.getFullYear();
	var month = dt.getMonth();
	month = month + 1;
	var sales_year = document.getElementById("syear").value;
	var monthNames = new Array("January", "February", "March", "April", "May",
			"June", "July", "August", "September", "October", "November",
			"December");
	var sales_month = document.getElementById("smonth");
	if (sales_year > year) {
		alert("Processing Year Should be Less than or equal to Current Year");
		document.getElementById("syear").value = '';
		var child = sales_month.childNodes;
		for ( var c = child.length - 1; c > 1; c--) {
			sales_month.removeChild(child[c]);
		}
	} else {
		if (sales_year < year - 5) {
			alert("Check Processing Year");
			document.getElementById("syear").value = '';
			var child = sales_month.childNodes;
			for ( var c = child.length - 1; c > 1; c--) {
				sales_month.removeChild(child[c]);
			}
		} else {
			if (sales_year != year) {
				month = 12;

			}

			var child = sales_month.childNodes;
			for ( var c = child.length - 1; c > 1; c--) {
				sales_month.removeChild(child[c]);
			}
			for (i = month - 1; i >= 0; i--) {
				var opt = document.createElement("option");
				var text = document.createTextNode(monthNames[i]);

				opt.setAttribute("value", i + 1);
				opt.appendChild(text);
				sales_month.appendChild(opt);

			}
		}
	}
}

function LoadingEvent() {
	var dt = new Date();
	var year = dt.getFullYear();

	document.getElementById("syear").value = year;
	loadMonth();

}
function getProcess() {
	
	
	
	var txtOffId = document.getElementById("txtOffId").value;
	var cmbAcc_UnitCode = document.getElementById("cmbAcc_UnitCode").value;
	var syear = document.getElementById("syear").value;
	var smonth = document.getElementById("smonth").value;
	var pay_bill_Group_id = document.getElementById("pay_bill_Group_id").value;

//	var url="../../../../hrm_pay_emp_SLS_with_payprocess?command=getDetails&txtOffId="+txtOffId;
//	url=url+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id;
//	
//	
	url = "../../../../Surrender_Process_loadDetails.html?empassobj.office_id="
			+ txtOffId + "&empassobj.acct_code=" + cmbAcc_UnitCode
			+ "&empassobj.syear=" + syear + "&empassobj.smonth=" + smonth;
	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		processResponse(req);
	}
	req.send(null)

}
function processResponse(req) {
	
	
	
	if (req.readyState == 4) {

		if (req.status == 200) {

			var baseResponse = req.responseXML.getElementsByTagName("response")[0];

			updateResponse(baseResponse);
		}
	}

}

function updateResponse(response) {
	
	
	
	document.getElementById("td_emp").innerHTML = "";
	document.getElementById("td_emp1").innerHTML = "";
	
	document.getElementById("pay_process_id").innerHTML = "";
	var res = response.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if (res == "success") {
	
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "LoadDetails") {

			var len = response.getElementsByTagName("record").length;

			for ( var i = 0; i < len; i++) {
				//alert("for loop process_id");
				var processid = response.getElementsByTagName("processid")[i].firstChild.nodeValue;
				var processdesc = response.getElementsByTagName("processdesc")[i].firstChild.nodeValue;
				var opt = document.createElement("option");
				opt.setAttribute('value', processid);
				opt.innerHTML = processdesc;
				document.forms["slsemp_process"].elements["pay_process_id"]
						.appendChild(opt);
			}

			var len = response.getElementsByTagName("emprecord").length;
			
		
			var emp_select = document.getElementById("td_emp");
		//	var emp_select1 = document.getElementById("td_emp1");
			
			for ( var i = 0; i < len; i++) {
				//alert("in for loop employee");
				var empid = response.getElementsByTagName("empid")[i].firstChild.nodeValue;
				var empname = response.getElementsByTagName("empname")[i].firstChild.nodeValue;
				//alert("employee naem is"+empname);
			//	var flags = response.getElementsByTagName("flags")[i].firstChild.nodeValue;
			//	var PAY_PROCESS_ID = response.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;

//if(flags != 'y')
//{


		var check = document.createElement("input");
		check.setAttribute("type", "checkbox");
		check.setAttribute("name", "emp");
		check.setAttribute("id", "emp" + i);
		check.setAttribute("value", empid);
		
	     
		var text = document.createTextNode(empid + "-" + empname);
//alert("text is"+text);
        var opt = document.createElement("option");

		opt.appendChild(check);
		opt.appendChild(text);
		emp_select.appendChild(opt);

		 var font = document.createElement('font');
		 font.setAttribute("color","#0000FF");		
		 opt.appendChild(font); 
		 font.appendChild(text); 
		// showdetails();
		
//}//
//else
//{
//	alert("checjed");
			/*	var check = document.createElement("input");
				check.setAttribute("type", "checkbox");
				check.setAttribute("name", "emp");
				check.setAttribute("id", "emp" + i);
				check.setAttribute("value", empid);
				check.setAttribute("disabled", "disabled");
				check.setAttribute("checked", "checked");

				

				var text = document.createTextNode(empid + "-" + empname );//+"      " +  "("+ " Linked to Process_id - " + PAY_PROCESS_ID + ")" );

				var opt = document.createElement("option");

				opt.appendChild(check);
				opt.appendChild(text);
				emp_select1.appendChild(opt);

				 var font = document.createElement('font');
				 font.setAttribute("color","#50000");
				 opt.appendChild(font); 
				 font.appendChild(text); 
				
				
}*/



			}

		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add" ) {
			alert("Record  Added Successfully");
			javascript: location.reload(true);
		}
	}
}







function clearone() {
	document.slsemp_process.reset();
	document.getElementById("td_emp").innerHTML = "";
}

function onsubmit_val() {
	
	var flag = checkvalid();
	if (flag == true) {

		var office_id = document.getElementById("txtOffId").value;
		var acct_id = document.getElementById("cmbAcc_UnitCode").value;
		var syear = document.getElementById("syear").value;
		var smonth = document.getElementById("smonth").value;
		var process_id = document.getElementById("pay_process_id").value;
		// var remark=document.getElementById("remark").value;
		var emp_val = document.getElementsByName("emp");
		var len = emp_val.length;
		var employee = "";

		for ( var i = 0; i < len; i++) {

			if (document.getElementsByName("emp")[i].checked == true)
				employee = employee + "&inclobj.employee="
						+ document.getElementsByName("emp")[i].value;
		}
		
		url = "../../../../Surrender_Process_Add.html?inclobj.office_id="
				+ office_id + "&inclobj.acct_code=" + acct_id
				+ "&inclobj.syear=" + syear + "&inclobj.smonth=" + smonth
				+ "&inclobj.process_id=" + process_id;
		url = url + employee;
//		alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null)
	}

}
function showdetails() {
	//alert("hai showdetails");
	var txtOffId = document.getElementById("txtOffId").value;
	var cmbAcc_UnitCode = document.getElementById("cmbAcc_UnitCode").value;
	var syear = document.getElementById("syear").value;
	var smonth = document.getElementById("smonth").value;
	if(smonth=="")
	{
		alert("Select Month");
	}
	else
	{
	var url="../../../../Pay_Bill_Process_Status_Updation_sup?command=getDetails&txtOffId="+txtOffId+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear+"&smonth="+smonth;
	
	
	url = "../../../../Surrender_Process_loadDetailss.html?empassobj.office_id="
			+ txtOffId + "&empassobj.acct_code=" + cmbAcc_UnitCode
			+ "&empassobj.syear=" + syear + "&empassobj.smonth=" + smonth;
	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		processResponses(req);
	}
	req.send(null)
	}
	
}
function processResponses(req) {
	
	
	
	if (req.readyState == 4) {

		if (req.status == 200) {

			var baseResponse = req.responseXML.getElementsByTagName("response")[0];

			updateResponses(baseResponse);
		}
	}

}
function updateResponses(response) {
	
	
	//alert("hhhhhhhhhhh");
//	document.getElementById("td_emp").innerHTML = "";
	document.getElementById("td_emp1").innerHTML = "";
	
//	document.getElementById("pay_process_id").innerHTML = "";
	var res = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
//alert(res);
if (res == "success") {
	//alert("result is"+res);
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "LoadDetailss") {
			//alert("command is");
			//var len = response.getElementsByTagName("record").length;
			//alert("len is"+len);
		/*	for ( var i = 0; i < len; i++) {
				
				var processid = response.getElementsByTagName("processid")[i].firstChild.nodeValue;
				var processdesc = response.getElementsByTagName("processdesc")[i].firstChild.nodeValue;
				var opt = document.createElement("option");
				opt.setAttribute('value', processid);
				opt.innerHTML = processdesc;
				document.forms["slsemp_process"].elements["pay_process_id"]
						.appendChild(opt);
			}*/

			var len = response.getElementsByTagName("emprecord").length;
			
		
		//	var emp_select = document.getElementById("td_emp");
			var emp_select1 = document.getElementById("td_emp1");
			
			for ( var i = 0; i < len; i++) {
				var empid = response.getElementsByTagName("empid")[i].firstChild.nodeValue;
				var empname = response.getElementsByTagName("empname")[i].firstChild.nodeValue;
				var flags = response.getElementsByTagName("flags")[i].firstChild.nodeValue;
				var PAY_PROCESS_ID = response.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;

/*if(flags != 'y')
{


		var check = document.createElement("input");
		check.setAttribute("type", "checkbox");
		check.setAttribute("name", "emp");
		check.setAttribute("id", "emp" + i);
		check.setAttribute("value", empid);
		
	     
		var text = document.createTextNode(empid + "-" + empname);

        var opt = document.createElement("option");

		opt.appendChild(check);
		opt.appendChild(text);
		emp_select.appendChild(opt);

		 var font = document.createElement('font');
		 font.setAttribute("color","#0000FF");		
		 opt.appendChild(font); 
		 font.appendChild(text); 
		
}
else
{*/
	//alert("checjed");
				var check = document.createElement("input");
				check.setAttribute("type", "checkbox");
				check.setAttribute("name", "emp1");
				check.setAttribute("id", "emp1" + i);
				check.setAttribute("value", empid);
				check.setAttribute("disabled", "disabled");
				check.setAttribute("checked", "checked");

				

				var text = document.createTextNode(empid + "-" + empname +"      " +  "("+ " Linked to Process_id - " + PAY_PROCESS_ID + ")" );

				var opt = document.createElement("option");

				opt.appendChild(check);
				opt.appendChild(text);
				emp_select1.appendChild(opt);

				 var font = document.createElement('font');
				 font.setAttribute("color","#50000");
				 opt.appendChild(font); 
				 font.appendChild(text); 
				
				
//}

//showdetails();

			}

		} /*else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add" ) {
			alert("Record  Added Successfully");
			javascript: location.reload(true);
		}*/
	}
}
/*function processResponsess(req)
{
	alert("processresponse=====>");
	if(req.readyState==4)
	{
		if(req.status==200)
		{
			
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
			     
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	   
	              
	              if(command=="getDetails")
	              {
	            	  alert("processresponse=====>"+command);
	            	  var len = response.getElementsByTagName("count").length;
	            	  alert("length is=========>"+length);
	            	  var emp_select1 = document.getElementById("td_emp1");
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	 alert("processresponse=====>"+flag);
	            	    	for ( var i = 0; i < len; i++) {
	            				var empid = response.getElementsByTagName("employee")[i].firstChild.nodeValue;
	            				var empname = response.getElementsByTagName("empname")[i].firstChild.nodeValue;
	            				
	            				var check = document.createElement("input");
	            				check.setAttribute("type", "checkbox");
	            				check.setAttribute("name", "emp");
	            				check.setAttribute("id", "emp" + i);
	            				check.setAttribute("value", empid);
	            				check.setAttribute("disabled", "disabled");
	            				check.setAttribute("checked", "checked");

	            				

	            				var text = document.createTextNode(empid + "-" + empname +"      " +  "("+ " Linked to Process_id - " + PAY_PROCESS_ID + ")" );

	            				var opt = document.createElement("option");

	            				opt.appendChild(check);
	            				opt.appendChild(text);
	            				emp_select1.appendChild(opt);

	            				 var font = document.createElement('font');
	            				 font.setAttribute("color","#50000");
	            				 opt.appendChild(font); 
	            				 font.appendChild(text); 
	            				
	            	    	}
	            	    	
	            	    	//document.acting_arrangement.reset();
	            	    //	clear();
	            	    //	Griddetails();
	            	    //	 document.getElementById("report_period").options[0].selected='---Select ---';
	            		//   	 document.getElementById("report_period").length=1;
	            	    	javascript:location.reload(true);
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
		}
	}
}*/
function checkvalid() {
	if (document.getElementById("smonth").value == "") {
		alert("Select Month ");
		return false;
	} else if (document.getElementById("syear").value == "") {
		alert("Enter Process Year");
		return false;
	} else if (document.getElementById("pay_process_id").value == "") {
		alert("Select Pay Process ID");
	}

	return true;

}