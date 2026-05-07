var monthNames = new Array("January", "February", "March", "April", "May",
		"June", "July", "August", "September", "October", "November",
		"December");
var seq = 0;
var desid;
var BranchName = new Array();
var PolicyNo = new Array();
var Amount = new Array();
var che_month = new Array();
var month = new Array();
var year = new Array();
var arraymonth = new Array();
var Renm = new Array();
var emp_name = new Array();
var desig = new Array();
var Emp_id = new Array();
var z = 0;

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

function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		// document.frmCurrentPosting.txtSNo.focus();
		return true;

	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}
}
var winemp=null;
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed) 
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200); 
		winemp.focus();
		return ;
	}
  //alert('test');     
	winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	winemp.moveTo(250,250);  
	winemp.focus();

}
function getempl() {
	

	
	
	var txtEmployeeid=document.getElementById("eid").value;	
	var office=document.getElementById("txtOffId").value;	

	if(txtEmployeeid=="")
	{
	}else
	{
		var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+txtEmployeeid;
		//alert(urlhh);
		var req=getTransport();
	    req.open("GET",urlhh,true);
	    req.onreadystatechange=function()
		{
			if(req.readyState==4)
			{
				if(req.status==200)
				{ 
				//alert(req.responseText);
					 response=req.responseXML.getElementsByTagName("response")[0];
					 flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="failure")
					{
						//clear1();
						alert("Sorry! Employee ID Not Found");
						document.getElementById("eid").value = "";
						document.getElementById("ename").value = "";
						document.getElementById("edesg").value = "";

					}
					else if(flag=="Success")
					{
						
						if(document.getElementById("txtOffId").value==response.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							  var name =response.getElementsByTagName("empn")[0].firstChild.nodeValue;		
							  var DESIGNATION=response.getElementsByTagName("Designation")[0].firstChild.nodeValue;						 
							  var DESIG= response.getElementsByTagName("Desig")[0].firstChild.nodeValue;
							
							  document.getElementById("ename").value=name;
							  document.getElementById("edesg").value =DESIGNATION;
							  getdetails();

								clearAll();

								var ln = che_month.length;
								for ( var i = 0; i < ln; i++) {
									try {
										che_month.pop();

									} catch (a) {

									}
								}
								loadMon1();
								document.getElementById("upd").style.display = "none";
								document.getElementById("add1").disabled = false;
								document.getElementById("Policy_no").readOnly = false;
								document.getElementById("del").style.display = "none";
							
							
							
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							document.getElementById("eid").value = "";
							document.getElementById("ename").value = "";
							document.getElementById("edesg").value = "";
						}

					}
				}
			}

		};
		req.send(null);
	}



}
function viewResponse1(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert(req.responseText);
			var baseresponse = req.responseXML.getElementsByTagName("response")[0];

			var tagCommand = baseresponse.getElementsByTagName("command")[0];
			var command = tagCommand.firstChild.nodeValue;

			var flag = baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

			if (command == "getEmpl") {
				if (flag == "success") {
					var emp = baseresponse.getElementsByTagName("emp")[0].firstChild.nodeValue;
					var DESIGNATION = baseresponse
							.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;

					document.getElementById("ename").value = emp;
					document.getElementById("edesg").value = DESIGNATION;
					getdetails();

					clearAll();

					var ln = che_month.length;
					for ( var i = 0; i < ln; i++) {
						try {
							che_month.pop();

						} catch (a) {

						}
					}
					loadMon1();
					document.getElementById("upd").style.display = "none";
					document.getElementById("add1").disabled = false;
					document.getElementById("Policy_no").readOnly = false;
					document.getElementById("del").style.display = "none";
				
				} else if (flag == "Failure_1") {
					alert("Enter Valid Employee Id");
					document.getElementById("eid").value = "";
					document.getElementById("ename").value = "";
					document.getElementById("edesg").value = "";
					document.Emp_pay_Emp_lic_Master.submit();
				}
			}
		}
	}
}

function addss(cmdval) {

	var val = valid();
	if (val == true) {

		var j = 0;
		if (cmdval == 0) {
			j = PolicyNo.length;
		} else {
			// alert(z);

			j = z;

		}
		var mn = "";
		for ( var i = 0; i < 12; i++) {

			if (document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].checked == true) {
				var loc = document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].value;

				if (mn == "")
					mn = loc;
				else
					mn = mn + "," + loc;

			}
		}

		BranchName[j] = document.getElementById("lic_branch_id").value;

		PolicyNo[j] = document.getElementById("Policy_no").value;
		Amount[j] = document.getElementById("Amt").value;
		month[j] = document.getElementById("eff_month").value;
		year[j] = document.getElementById("year").value;
		Renm[j] = document.getElementById("Ramarks").value;
		// alert(PolicyNo[j]);
		arraymonth[j] = mn;

		grid();
		loadMon1();

	}

}

function delvalues() {
	document.getElementById("grid").value = "";

	var val = 0;
	for ( var i = 0; i < PolicyNo.length; i++) {

		if (PolicyNo[i] == document.getElementById("Policy_no").value) {
			val = i;
		}
	}

	PolicyNo.splice(val, 1);
	BranchName.splice(val, 1);
	Amount.splice(val, 1);
	month.splice(val, 1);
	year.splice(val, 1);
	deletion();
	grid();
}
function grid() {

	z = 0;

	try {
		document.getElementById("grid").innerHTML = "";
	} catch (e) {
		document.getElementById("grid").innerTEXT = "";
	}

	var tbody = document.getElementById("grid");

	for ( var i = 0; i < PolicyNo.length; i++) {

		var tr = document.createElement("tr");

		var td = document.createElement("td");
		var text = document.createTextNode("EDIT");
		var a = document.createElement("a");
		a.setAttribute("href", "#");
		a.setAttribute("onclick", "loadvalu(" + i + ")");
		a.appendChild(text);
		td.appendChild(a);
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = BranchName[i];
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = PolicyNo[i];
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = Amount[i];
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = arraymonth[i];
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = month[i];
		tr.appendChild(td);

		var td = document.createElement("td");
		td.innerHTML = year[i];
		tr.appendChild(td);

		tbody.appendChild(tr);
	}

	document.getElementById("lic_branch_id").selectedIndex = 0;
	document.getElementById("eff_month").selectedIndex = 0;
	document.getElementById("Policy_no").value = "";
	document.getElementById("Amt").value = "";
	document.getElementById("year").value = "";

	document.getElementById('Policy_no').readOnly = false;
	document.getElementById('upd').style.display = 'none';
	document.getElementById('del').style.display = 'none';
	document.getElementById('add1').disabled = false;
	document.getElementById('ins').disabled = false;
	document.getElementById('delete').disabled = false;
	document.getElementById('add1').style.display = "";

	var ln = che_month.length;
	for ( var i = 0; i < ln; i++) {
		try {
			che_month.pop();

		} catch (a) {

		}
	}
	Monthclose();

}
function valid() {
	var dt = new Date();
	var years = dt.getFullYear();
	var month = dt.getMonth();

	if (document.getElementById("lic_branch_id").selectedIndex == 0) {
		alert("Please Choose LIC Branch");
		return false;
	} else if (document.getElementById("Policy_no").value == "") {
		alert("Please Enter Policy No");
		document.getElementById('Policy_no').focus();
		return false;
	} else if (document.getElementById("Amt").value == "") {
		alert("Please Enter Amount");
		document.getElementById('Amt').focus();
		return false;
	}

	else if (document.getElementById("eff_month").selectedIndex == 0) {
		alert("Please Choose Upto Month");
		document.getElementById('eff_month').focus();
		return false;
	} else if (document.getElementById("year").value == "") {
		alert("Please Enter Year");
		document.getElementById('year').focus();
		return false;
	} else if (document.getElementById("year").value < years
			|| document.getElementById("year").value > 2050) {
		alert("Please Enter Valid Year");
		document.getElementById("year").value="";
		document.getElementById('year').focus();
		return false;
	} else
		

		count = 0;
		for(x=0; x<document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS.length; x++)
		{
			if(document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[x].checked==true)
			{
			count++;
			}
		}
		if(count==0)
		{
		alert("Select Atlease One Month");
		return false;
		}		

		return true;
}

function insert() {
	var val = validation();
	if (val == true) {
		var txtOffId = document.getElementById("txtOffId").value;

		var eid = document.getElementById("eid").value;

		var Ramarks = document.getElementById("Ramarks").value;
		var surl = "";
		for ( var i = 0; i < PolicyNo.length; i++) {

			var branch = BranchName[i];
			var Policy = PolicyNo[i];

			var Amt = Amount[i];
			var mon = month[i];
			var yr = year[i];
			var months = arraymonth[i];
			var Rem = Renm[i];
			surl = surl + "&branch=" + branch + "&Policy=" + Policy + "&Amt="
					+ Amt + "&mon=" + mon + "&yr=" + yr + "&che_month="
					+ months + "&Rem=" + Rem;

		}

		url = "../../../../Hrm_pay_Emp_lic_master?command=Addvalues&txtOffId="
				+ txtOffId + "&eid=" + eid + surl;

		// alert(url)

		var req = getTransport();
		req.open("POST", url, true);
		req.onreadystatechange = function() {
			processResponse1(req);
		};
		req.send(null);
	}
}
function processResponse1(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert(req.responseText);
			var baseresponse = req.responseXML.getElementsByTagName("response")[0];

			var tagCommand = baseresponse.getElementsByTagName("command")[0];
			var command = tagCommand.firstChild.nodeValue;

			var flag = baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

			if (command == "Addvalues") {
				if (flag == "SUCCESS") {
					alert("Record Inserted Successfully");
					//getdetails();
					clearAll();
					document.getElementById("eid").value = "";
					document.getElementById("ename").value = "";
					document.getElementById("edesg").value = "";
					document.getElementById("Ramarks").value = "";
					document.getElementById('ins').disabled = true;
					document.getElementById('add1').disabled = false;
					document.getElementById('upd').style.display = 'none';
					document.getElementById('del').style.display = 'none';
					document.Emp_pay_Emp_lic_Master.submit();
					//document.getElementById("grid").innerHTML="";
				}
			}
		}
	}
}

function validation() {
	if (document.getElementById("eid").value == "") {
		alert("Please Enter Employee Id");
		document.getElementById('eid').focus();
		return false;
	}

	else
		return true;
}
function loadvalu(i) {
	loadMon1();

	z = i;
	document.getElementById("lic_branch_id").value = BranchName[i];
	document.getElementById("Policy_no").value = PolicyNo[i];

	document.getElementById("Amt").value = Amount[i];
	document.getElementById("eff_month").value = month[i];
	document.getElementById("year").value = year[i];
	document.getElementById('Policy_no').readOnly = true;

	var arr = new Array();
	arr = arraymonth[i].split(',');

	for ( var j = 0; j < arr.length; j++) {

		for ( var i = 0; i < 12; i++) {

			if (document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].value == arr[j]) {
				document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].checked = true;
			}
		}

	}

	document.getElementById('upd').style.display = "";
	document.getElementById('del').style.display = "";
	document.getElementById('add1').style.display = 'none';

}
function loadMon1() {
	html = "<table cellpadding=0 cellspacing=0 border=0  width='100%' >";
	html = html
			+ "<tr ><td colspan='2'><a name='monthlink' id='monthlink' href='javascript:MonthselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:Monthclose()'>Close</a></td></tr>";

	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jan'  ></td>";
	html = html + "<td >January</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Feb' ></td>";
	html = html + "<td >February</td></tr>";
	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Mar'  ></td>";
	html = html + "<td >March</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Apr' ></td>";
	html = html + "<td >April</td></tr>";
	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='May'  ></td>";
	html = html + "<td >May</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jun' ></td>";
	html = html + "<td >June</td></tr>";
	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jul'  ></td>";
	html = html + "<td >July</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Aug' ></td>";
	html = html + "<td >August</td></tr>";
	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Sep'  ></td>";
	html = html + "<td >September</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Oct' ></td>";
	html = html + "<td >October</td></tr>";
	html = html
			+ "<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Nov'  ></td>";
	html = html + "<td >November</td></tr>";

	html = html
			+ "<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Dec' ></td>";
	html = html + "<td >December</td></tr>";

	html = html + "</table>";
	var iframe = document.getElementById("diviframestatus");
	iframe.style.visibility = 'visible';
	iframe.focus();

	
	
	if (navigator.appName.indexOf('Microsoft') != -1) {
		// alert("this is IE");
		try {
			iframe.innerHTML = html;
		} catch (s) {
			iframe.innerText = html;
		}
	} else {
		iframe.innerHTML = html;
	}
}
function MonthselectAll() {
	var APPLICABLE_MONTHS = "";
	if (document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS) {
		for (i = 0; i < document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS.length; i++) {
			 
			document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].checked = true;
			 
		}
		
		// regiononchange();
	}
}

function Monthclose() {
	var iframe = document.getElementById("diviframestatus");
	iframe.style.visibility = 'hidden';
}
function clearAll() {

	document.getElementById("Policy_no").value = "";
	document.getElementById("Amt").value = "";
	document.getElementById("year").value = "";

	document.getElementById("eff_month").selectedIndex = 0;
	document.getElementById("lic_branch_id").selectedIndex = 0;
	document.getElementById("Ramarks").value = "";

	document.getElementById('delete').style.display = 'none';
	var ln = che_month.length;
	for ( var i = 0; i < ln; i++) {
		try {
			che_month.pop();
		} catch (a) {

		}
	}

}

function getdetails() {

	document.getElementById("grid").innerHTML = "";
	var txtOffId = document.getElementById("txtOffId").value;
	var eid = document.getElementById("eid").value;

	url = "../../../../Hrm_pay_Emp_lic_master?command=getDetails&eid=" + eid;
	var req = getTransport();
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		viewResponse(req);
	};
	req.send(null);

}
function viewResponse(req) {

	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert(req.responseText);
			baseresponse = req.responseXML.getElementsByTagName("response")[0];

			var command = baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
			changepagesize();
			changepage();
		}
	}
}
function changepagesize() {

	try {
		document.getElementById("grid").innerHTML = "";
	} catch (e) {
		document.getElementById("grid").innerTEXT = "";
	}

	pagesize = document.getElementById("cmbpagination").value;

	var len = baseresponse.getElementsByTagName("count").length;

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

	var tlist = document.getElementById("grid");

	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = baseresponse.getElementsByTagName("count").length;

	if (len != 0) {
		if (baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue == "SUCCESS")

		{

			var pageno = document.getElementById("cmbpage").value;

			var ul = 0, ll = 0;

			ul = pageno * pagesize;
			ll = ul - pagesize;

			for ( var i = ll; i < ul; i++) {

				var EMPLOYEE_ID = baseresponse
						.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
				var empname = baseresponse
				        .getElementsByTagName("empname")[i].firstChild.nodeValue;
				var DESIGNATION = baseresponse
						.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
				var LIC_POLICY_NO = baseresponse
						.getElementsByTagName("LIC_POLICY_NO")[i].firstChild.nodeValue;
				var LIC_BRANCH_NAME = baseresponse
						.getElementsByTagName("LIC_BRANCH_NAME")[i].firstChild.nodeValue;
				var LIC_BRANCH_ID = baseresponse
						.getElementsByTagName("LIC_BRANCH_ID")[i].firstChild.nodeValue;
				var AMOUNT_OF_RECOVERY = baseresponse
						.getElementsByTagName("AMOUNT_OF_RECOVERY")[i].firstChild.nodeValue;
				var MONTHS_OF_RECOVERY = baseresponse
						.getElementsByTagName("MONTHS_OF_RECOVERY")[i].firstChild.nodeValue;
				var RECOVERY_UPTO_MONTH = baseresponse
						.getElementsByTagName("RECOVERY_UPTO_MONTH")[i].firstChild.nodeValue;
				var RECOVERY_UPTO_YEAR = baseresponse
						.getElementsByTagName("RECOVERY_UPTO_YEAR")[i].firstChild.nodeValue;
				var REMARKS = baseresponse
				        .getElementsByTagName("REMARKS")[i].firstChild.nodeValue;

				Emp_id[i] = EMPLOYEE_ID;
				emp_name[i] = empname;
				desig[i] = DESIGNATION;
				arraymonth[i] = MONTHS_OF_RECOVERY;
				BranchName[i] = LIC_BRANCH_ID;
				Amount[i] = AMOUNT_OF_RECOVERY;
				month[i] = RECOVERY_UPTO_MONTH;
				year[i] = RECOVERY_UPTO_YEAR;
				PolicyNo[i] = LIC_POLICY_NO;
				Renm[i] = REMARKS;

				var tr = document.createElement("TR");
				var td = document.createElement("TD");
				tr.id = seq;

				var anc = document.createElement("A");
				var url = "javascript:loadvalue('" + i + "')";
				anc.href = url;
				var edit = document.createTextNode("EDIT");
				anc.appendChild(edit);
				td.appendChild(anc);
				tr.appendChild(td);

				var td = document.createElement("td");
				var EMPLOYEE_ID = document.createTextNode(EMPLOYEE_ID);
				td.appendChild(EMPLOYEE_ID);
				td.setAttribute("align", "center");
				td.setAttribute("style", "display:none");
				tr.appendChild(td);

				var td = document.createElement("td");
				var LIC_BRANCH_NAME = document.createTextNode(LIC_BRANCH_NAME);
				td.appendChild(LIC_BRANCH_NAME);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var LIC_POLICY_NO = document.createTextNode(LIC_POLICY_NO);
				td.appendChild(LIC_POLICY_NO);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var AMOUNT_OF_RECOVERY = document.createTextNode(AMOUNT_OF_RECOVERY);
				td.appendChild(AMOUNT_OF_RECOVERY);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var MONTHS_OF_RECOVERY = document.createTextNode(MONTHS_OF_RECOVERY);
				td.appendChild(MONTHS_OF_RECOVERY);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var RECOVERY_UPTO_MONTH = document.createTextNode(RECOVERY_UPTO_MONTH);
				td.appendChild(RECOVERY_UPTO_MONTH);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var RECOVERY_UPTO_YEAR = document.createTextNode(RECOVERY_UPTO_YEAR);
				td.appendChild(RECOVERY_UPTO_YEAR);
				td.setAttribute("align", "center");
				tr.appendChild(td);

				var td = document.createElement("td");
				var REMARKS = document.createTextNode(REMARKS);
				td.appendChild(REMARKS);
				td.setAttribute("align", "center");
				td.setAttribute("style", "display:none");
				tr.appendChild(td);

				tlist.appendChild(tr);

			}

		}
	} else {

		var iframe = document.getElementById("grid");
		iframe.focus();
		
		if (navigator.appName.indexOf('Microsoft') != -1)
			iframe.innerHTML = "<tr><td align=center colspan=7><b>There is No Data to Display</b></td></tr>";
		else
			iframe.innerText = "There is No Date to Display";
		iframe.innerHTML = "<tr><td align=center colspan=7><b><font color=red>There is No Data to Display</font></b></td></tr>";
	}
}

function loadvalue(i) {
	// alert("inside load after database");
	z = i;
	loadMon1();
	document.getElementById("lic_branch_id").value = BranchName[i];
	document.getElementById("Amt").value = Amount[i];
	document.getElementById("eff_month").value = month[i];
	document.getElementById("year").value = year[i];
	document.getElementById("Policy_no").value = PolicyNo[i];
	document.getElementById("Ramarks").value = Renm[i];
	// document.getElementById("Ramarks").value=Renm[i];
	document.getElementById("eid").value = Emp_id[i];
	document.getElementById("edesg").value = desig[i];
	document.getElementById("ename").value = emp_name[i];

	document.getElementById('Policy_no').readOnly = true;
	document.getElementById('add1').disabled = true;
	document.getElementById('ins').disabled = true;
	document.getElementById('delete').disabled = true;

	// document.getElementById('upd').disabled=true;
	// document.getElementById('del').disabled=true;
	document.getElementById('upd').style.display = "";
	document.getElementById('del').style.display = "";
	document.getElementById('delete').style.display = "none";
	var arraymon = new Array();
	arraymon = arraymonth[i].split(',');

	for ( var j = 0; j < arraymon.length; j++) {
		for ( var i = 0; i < 12; i++) {
			if (document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].value == arraymon[j]) {
				document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].checked = true;
			}
		}
	}
}

function updation() {

	var branch = document.getElementById("lic_branch_id").value;
	var Policy = document.getElementById("Policy_no").value;
	var Amt = document.getElementById("Amt").value;
	var mon = document.getElementById("eff_month").value;
	var yr = document.getElementById("year").value;

	var eid = document.getElementById("eid").value;

	var Ramarks = document.getElementById("Ramarks").value;

	try {
		var ln = che_month.length;

		for ( var i = 0; i < ln; i++) {
			try {

				che_month.pop();

			} catch (a) {

			}
		}
		for ( var i = 0; i < 12; i++) {

			if (document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].checked == true) {
				var loc = document.Emp_pay_Emp_lic_Master.APPLICABLE_MONTHS[i].value;
				che_month.push(loc);

			}
		}

	} catch (ggg) {

	}

	url = "../../../../Hrm_pay_Emp_lic_master?command=updation&branch="
			+ branch + "&Policy=" + Policy + "&Amt=" + Amt + "&mon=" + mon
			+ "&yr=" + yr + "&Ramarks=" + Ramarks + "&eid=" + eid
			+ "&che_month=" + che_month;

	var req = getTransport();
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		processRespon(req);
	};
	req.send(null);

}
function processRespon(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert(req.responseText);
			var baseresponse = req.responseXML.getElementsByTagName("response")[0];

			var tagCommand = baseresponse.getElementsByTagName("command")[0];
			var command = tagCommand.firstChild.nodeValue;

			var flag = baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

			if (command == "updation") {
				if (flag == "SUCCESS") {
					alert("Record Updated Successfully");
					getdetails();
					clearAll();
					loadMon1();
					document.getElementById('ins').style.display = "";
				}
			} else if (command == "deletion") {
				if (flag == "SUCCESS") {
					alert("Record Deleted Successfully");
					//getdetails();
					clearAll();
					document.getElementById("eid").value = "";
					document.getElementById("ename").value = "";
					document.getElementById("edesg").value = "";
					document.getElementById("Ramarks").value = "";
					document.getElementById('ins').disabled = true;
					loadMon1();
					document.getElementById('Policy_no').readOnly = false;
					document.Emp_pay_Emp_lic_Master.submit();

				}
			}
		}
	}
}
function deletion() {
	// alert("inside deletion");
	var txtOffId = document.getElementById("txtOffId").value;
	document.getElementById("grid").innerHTML = "";
	var eid = document.getElementById("eid").value;
	var Policy = document.getElementById("Policy_no").value;

	url = "../../../../Hrm_pay_Emp_lic_master?command=deletion&eid=" + eid
			+ "&Policy=" + Policy;
	// alert(url);
	var req = getTransport();
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		processRespon(req);
	};
	req.send(null);
}
