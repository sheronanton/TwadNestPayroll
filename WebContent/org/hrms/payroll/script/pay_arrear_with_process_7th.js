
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
function getValue()
{
	var txtOffId = document.getElementById("txtOffId").value;
	var cmbAcc_UnitCode = document.getElementById("cmbAcc_UnitCode").value;
	var syear = document.getElementById("syear").value;
	var smonth = document.getElementById("smonth").value;
	
	
	
	url="../../../../pay_arrear_with_process_7th?command=getvalue&txtOffId="+txtOffId+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear+"&smonth="+smonth;
	//alert(url);
	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
    	 processResponse(req);
    };
    	/*if(req.readyState==4)
    	{
    		if(req.status==200)
    		{
    			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	             
	              if(command=="getvalue")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	  if(flag=="SUCCESS")
	            	  {
	            		  alert("hai");
	            		  var count=baseresponse.getElementsByTagName("COUNT");
	            		  alert(count);
                       for(var i=0;i<count.length;i++)
                           {
                    	   alert("wwwwwwww");
	            		      var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	            		      var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	            		        alert(PAY_PROCESS_DESC);
                            }         		
	            	
	            			document.getElementById("pay_process_id").value=PAY_PROCESS_DESC;
	            			alert("end");
	            		  
	            	  }
	              }
    		}
    	}*/
    req.send(null);
    }
    
	
function processResponse(req)
{
	
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              	if(command=="processid"){
	              	//	alert("hai 77777");
	              		loadProcess(baseresponse);
	              		//document.getElementById("supp_type").selectedIndex=0;
	              	}
	              	else if(command=="getstatusid"){
	              		loadstatus(baseresponse);
	              	}
	              	else if(command="Add")
	              	{
	              		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	              		if(flag=='success')
	            	    {	
	              		alert("Inserted Successfully ");
	              		clear();
	            	    }
	              	}
	              	else if(command=="Update"){
	            		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            		if(flag=='success')
	            	    {	
	              		alert("Updated Successfully ");
	              		clear1();
	            	    }
	              	}
		}
	}
} 
function clear() {
	//document.pay_arrear_emp_process.reset();
	document.getElementById("smonth").selectedIndex=0;
	document.getElementById("pay_process_id").innerHTML="";
	document.getElementById("td_emp").innerHTML = "";
	document.getElementById("Remarks").value="";
}	    
function loadProcess(baseresponse){
	
	//document.getElementById("supp_type").selectedIndex==0;
	//document.getElementById("pay_bill_type").selectedIndex=0;
	document.getElementById("pay_process_id").innerHTML="";
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
			var itemcombo=document.getElementById("pay_process_id"); 
			//alert(itemcombo);
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
			
		
			for(i=0;i<leng;i++)
			{
				//alert("hai 11111");
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
          
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt); 
           
			}
           //document.getElementById("pay_process_id").value=PAY_PROCESS_ID;
           //getsubgroup();
			getProcess();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		//getsubgroup();
	}
}



function getProcess() {
	
	var txtOffId = document.getElementById("txtOffId").value;
	var cmbAcc_UnitCode = document.getElementById("cmbAcc_UnitCode").value;
	var syear = document.getElementById("syear").value;
	var smonth = document.getElementById("smonth").value;

	
	
	url="../../../../pay_arrear_with_process_7th?command=gemethod&txtOffId="+txtOffId+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear+"&smonth="+smonth;
	
	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		processResponse1(req);
	}
	req.send(null)

}
function processResponse1(req) {

	if (req.readyState == 4) {

		if (req.status == 200) {

			var baseResponse = req.responseXML.getElementsByTagName("response")[0];

			updateResponse(baseResponse);
		}
	}

}

function updateResponse(response) {
	
	var res = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	document.getElementById("td_emp").innerHTML="";
	if (res == "success") {
		//alert(res);
		//if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "LoadDetails") {

			//var len = response.getElementsByTagName("record").length;

			//for ( var i = 0; i < len; i++) {
			//	var processid = response.getElementsByTagName("processid")[i].firstChild.nodeValue;
			//	var processdesc = response.getElementsByTagName("processdesc")[i].firstChild.nodeValue;
			//	var opt = document.createElement("option");
			//	opt.setAttribute('value', processid);
			//	opt.innerHTML = processdesc;
			//	document.forms["pay_arrear_emp_process"].elements["pay_process_id"]
			//			.appendChild(opt);
			//}

			var len = response.getElementsByTagName("count").length;
		//alert(len);
			var emp_select = document.getElementById("td_emp");
			for ( var i = 0; i < len; i++) {
				var empid = response.getElementsByTagName("employee_id")[i].firstChild.nodeValue;
				var empname = response.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
				var sancid = response.getElementsByTagName("PAY_ARREAR_SANCTION_ID")[i].firstChild.nodeValue;
				
				var check = document.createElement("input");
				check.setAttribute("type", "checkbox");
				check.setAttribute("name", "emp");
				check.setAttribute("id", "emp" + i);
				check.setAttribute("value", empid+"-"+sancid);

				var text = document.createTextNode(sancid + "-"+ empid + "-" + empname);

				var opt = document.createElement("option");

				opt.appendChild(check);
				opt.appendChild(text);
				emp_select.appendChild(opt);
				//getValue();

			}

		//} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
		//	alert("Record Added Successfully");
		//	javascript: location.reload(true);
		}
	}
//}
function clearone() {
	document.pay_arrear_emp_process.reset();
	document.getElementById("td_emp").innerHTML = "";
}

//function onsubmit_val() {
//	var flag = checkvalid();
//	if (flag == true) {
//
//		var office_id = document.getElementById("txtOffId").value;
//		var acct_id = document.getElementById("cmbAcc_UnitCode").value;
//		var syear = document.getElementById("syear").value;
//		var smonth = document.getElementById("smonth").value;
//		var process_id = document.getElementById("pay_process_id").value;
//		// var remark=document.getElementById("remark").value;
//		var emp_val = document.getElementsByName("emp");
//		var len = emp_val.length;
//		var employee = "";
//
//		for ( var i = 0; i < len; i++) {
//
//			if (document.getElementsByName("emp")[i].checked == true)
//				employee = employee + "&inclobj.employee="
//						+ document.getElementsByName("emp")[i].value;
////			var val=document.getElementsByName("emp")[i].value;
////			var newa=new Array();
////			newa=val.split("-");
////			alert(newa[0]);
//		}
//
//		url = "../../../../Surrender_Process_Add.html?inclobj.office_id="
//				+ office_id + "&inclobj.acct_code=" + acct_id
//				+ "&inclobj.syear=" + syear + "&inclobj.smonth=" + smonth
//				+ "&inclobj.process_id=" + process_id;
//		url = url + employee;
//		var req = getTransport();
//		req.open("GET", url, true);
//		req.onreadystatechange = function() {
//			processResponse(req);
//		}
//		req.send(null)
//	}
//
//}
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
function Add()
{
var validation=	checkvalid();
if(validation=true)
	var office_id = document.getElementById("txtOffId").value;
	var pay_process_id=document.getElementById("pay_process_id").value;
	var acct_id = document.getElementById("cmbAcc_UnitCode").value;
	var syear = document.getElementById("syear").value;
	var smonth = document.getElementById("smonth").value;
	var Remarks = document.getElementById("Remarks").value;
	var emp_val = document.getElementsByName("emp");
	var len = emp_val.length;
	var employee = "";    
	  //alert(len);
	  var surl="";
	  var flag=true;
	for ( var i = 0; i < len; i++) {
		

		if (document.getElementsByName("emp")[i].checked == true )
		{
		//	employee = employee + "&inclobj.employee="
				//	+ document.getElementsByName("emp")[i].value;
		
		var val=document.getElementsByName("emp")[i].value;
		var newa=new Array();
		newa=val.split("-");
		var employee_id=newa[0];	
		var sanction_id=newa[1];
		
		surl=surl+"&employee_id="+employee_id+"&sanction_id="+sanction_id;
		
		//alert()
		}
		
	    }
	if(surl=="")
 	  {
 		  alert("Atleast check one Employee");
 		 
 	  }
	else
	{
	var url="../../../../pay_arrear_with_process_7th?command=Add&office_id="+office_id+"&pay_process_id="+pay_process_id+"&acct_id="+acct_id+"&syear="+syear+"&smonth="+smonth+"&Remarks="+Remarks+surl;
		//alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		}
		req.send(null)
	}
}