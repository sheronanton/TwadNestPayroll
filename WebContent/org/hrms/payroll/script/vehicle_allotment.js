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

	document.func_as_pay_ele_form.txtEmployeeid.value = rcells.item(2).firstChild.nodeValue;

	document.func_as_pay_ele_form.emp_name.value = rcells.item(1).lastChild.value;
	document.func_as_pay_ele_form.desg.value = rcells.item(2).lastChild.value;
	document.func_as_pay_ele_form.code.value = rcells.item(1).firstChild.nodeValue;
	document.func_as_pay_ele_form.desc.value = rcells.item(3).firstChild.nodeValue;
	document.func_as_pay_ele_form.doj.value = rcells.item(4).firstChild.nodeValue;
	document.func_as_pay_ele_form.txtRemarks.value = rcells.item(4).lastChild.value;

	//document.func_as_pay_ele_form.remark.value = rcells.item(4).lastChild.value;

	document.func_as_pay_ele_form.txtEmployeeid.disabled = true;
	document.func_as_pay_ele_form.add.disabled = true;
	document.func_as_pay_ele_form.update.disabled = false;
	document.func_as_pay_ele_form.delete1.disabled = false;
	document.func_as_pay_ele_form.validate.disabled = false;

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
	//   alert('test');     
	winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	winemp.moveTo(250,250);  
	winemp.focus();

}


function doParentEmp(emp,name,designation)
{
	//document.frmCurrentPosting.txtEmployeeid.value=emp;
	document.getElementById("txtEmployeeid").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("desg").value=designation;
	//doFunction('loadempedit','null');
}
var empn=0;
function met()
{
	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	var offid=document.getElementById("off_id").value;
	if(empn=="")
	{
	}else
	{
		var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
		// alert("add url is"+urlhh);
		xmlhttp.open("GET", urlhh, true);
		xmlhttp.onreadystatechange = function()
		{
			if(xmlhttp.readyState==4)
			{
				if(xmlhttp.status==200)
				{ 
					//stopwaiting(document.HRM_EmpSearch);
					var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];

					var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="failure")
					{
						clear1();
						alert("Sorry! Employee ID Not Found");

					}
					else if(flag=="Success")
					{
						//alert("success");
						if(document.getElementById("off_id").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("desg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							clear1();
						}

					}
				}
			}

		};
		xmlhttp.send(null);
	}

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

function checkk()
{

	//alert("onblur working");
	xml = getxmlhttpObject();
	if (xml == null) 
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	var vehiid=0;
	empn=document.getElementById("txtEmployeeid").value;
	vehiid=document.getElementById("desc").value;
	//var offid=document.getElementById("off_id").value;
	if(empn=="" && vehiid=="")
	{
	}else
	{
		var urrl = "../../../../vehicle_allotment?command=checkvehi&txtEmployeeid=" + empn+"&vehiid=" + vehiid;
		// alert("add url is"+urlhh);
		xml.open("GET", urrl, true);
		xml.onreadystatechange = function()
		{
			if(xml.readyState==4)
			{
				if(xml.status==200)
				{ 
					//stopwaiting(document.HRM_EmpSearch);
					var responsee=xml.responseXML.getElementsByTagName("response")[0];

					var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="avail")
					{

						alert("Already Entered.");
						clear1();

					}


				}
			}
		};


		xml.send(null);
	}

}
function isNumberKey(evt)
{
	var charCode = (evt.which) ? evt.which : evt.keyCode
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
	var len = response.getElementsByTagName("trans_slno").length;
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

	var len = response.getElementsByTagName("trans_slno").length;
	maxlen=parseInt(response.getElementsByTagName("trans_slno")[len-1].firstChild.nodeValue);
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

			var trans_slno = response.getElementsByTagName("trans_slno")[i].firstChild.nodeValue;

			var employee_id = response
			.getElementsByTagName("employee_id")[i].firstChild.nodeValue;
			if(employee_id=="null")
				employee_id="";

			var emp_name =
				response.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
			if(emp_name=="null")
				emp_name="";

			var Designation =
				response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
			if(Designation=="null")
				Designation="";

			var vehicle_id =
				response.getElementsByTagName("vehicle_id")[i].firstChild.nodeValue;
			if(vehicle_id=="null")
				vehicle_id="";
			var from_date =
				response.getElementsByTagName("from_date")[i].firstChild.nodeValue;
			if(from_date=="null")
				from_date="";
			var remarks =
				response.getElementsByTagName("remarks")[i].firstChild.nodeValue;
			if(remarks=="null")
				remarks="";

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
			var tid = document.createTextNode(trans_slno);
			td1.appendChild(tid);
			//tr.appendChild(td1);

			var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			sch_id.value = emp_name;		
			td1.appendChild(sch_id);
			tr.appendChild(td1);

			var td2 = document.createElement("TD");
			var employee_id = document.createTextNode(employee_id);
			td2.appendChild(employee_id);
			//tr.appendChild(td2);

			var sch_id1 = document.createElement("TEXT");
			sch_id1.type = "hidden";
			sch_id1.name = "hidd1";
			sch_id1.id = "hidd1";
			sch_id1.value = Designation;		
			td2.appendChild(sch_id1);
			tr.appendChild(td2);

			var td3 = document.createElement("TD");
			var business_rule1 = document.createTextNode(vehicle_id);
			td3.appendChild(business_rule1);
			tr.appendChild(td3);

			var td4 = document.createElement("TD");
			var business_rule2 = document.createTextNode(from_date);
			td4.appendChild(business_rule2);
			//tr.appendChild(td4);

			//var td5 = document.createElement("TD");
			//var business_rule3 = document.createTextNode(business_rule3);
			//td5.appendChild(business_rule3);

			var sch_id2 = document.createElement("TEXT");
			sch_id2.type = "hidden";
			sch_id2.name = "hidd3";
			sch_id2.id = "hidd3";
			sch_id2.value = remarks;		
			td4.appendChild(sch_id2);
			tr.appendChild(td4);

			tlist.appendChild(tr);

			seq++;
		}
	}
	catch(err)
	{
		// err
	}

	document.func_as_pay_ele_form.txtEmployeeid.focus();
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

					//alert("Failure in loading values");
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
	document.func_as_pay_ele_form.emp_name.value = "";
	document.func_as_pay_ele_form.txtEmployeeid.value = "";
	document.func_as_pay_ele_form.desg.value = "";
	document.func_as_pay_ele_form.doj.value = "";
	document.func_as_pay_ele_form.txtRemarks.value = "";
	document.func_as_pay_ele_form.txtEmployeeid.disabled = false;
	//document.func_as_pay_ele_form.pay_element_id.selectedIndex = 0;
	document.func_as_pay_ele_form.txtEmployeeid.focus();
	document.func_as_pay_ele_form.desc.value = "";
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
		//alert("add");

		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.desc.value == "") {
			alert("Enter the Vehicle Reg.No");
			document.getElementById("desc").focus();
		}  
		else if (document.func_as_pay_ele_form.doj.value == "") {
			alert("Enter the Date ");
			document.getElementById("doj").focus();
		}  
		else {
			//check();
			//code = document.getElementById("code").value;
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			desc = document.getElementById("desc").value;
			doj = document.getElementById("doj").value;
			mark = document.getElementById("txtRemarks").value;

			off_id = document.getElementById("off_id").value;
			// var opt = document.getElementById("fin_year").value;

			url = "../../../../vehicle_allotment?command=Add&txtEmployeeid=" + txtEmployeeid+ "&desc=" + desc+ "&doj=" + doj+ "&mark=" + mark+ "&off_id=" + off_id;
			// alert("add url is"+url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			//max();
		}
	} else if (command == "Update") {



		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.desc.value == "") {
			alert("Enter the Vehicle Reg.No");
			document.getElementById("desc").focus();
		}  
		else if (document.func_as_pay_ele_form.doj.value == "") {
			alert("Enter the Date ");
			document.getElementById("doj").focus();
		}  
		else {
			//check();
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			desc = document.getElementById("desc").value;
			doj = document.getElementById("doj").value;
			mark = document.getElementById("txtRemarks").value;

			off_id = document.getElementById("off_id").value;
			var code = document.getElementById("code").value;
			url = "../../../../vehicle_allotment?command=Update&txtEmployeeid=" + txtEmployeeid+ "&desc=" + desc+ "&doj=" + doj+ "&mark=" + mark+ "&off_id=" + off_id+ "&code=" + code;
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			//max();
		}


	} 
	else if (command == "Delete") {
		code = document.getElementById("code").value;
		// pay_element_id = document.getElementById("pay_element_id").value;
		txtEmployeeid = document.getElementById("txtEmployeeid").value;
		url = "../../../../vehicle_allotment?command=Delete&code="+ code+"&txtEmployeeid="+ txtEmployeeid ;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
	}

	else if (command == "get") {
		//alert(";ca;;");
		//document.func_assoc_pay_ele_form.func_name.focus();
		url = "../../../../vehicle_allotment?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
	} else if (command == "validate") {
		code = document.getElementById("code").value;
		// pay_element_id = document.getElementById("pay_element_id").value;
		txtEmployeeid = document.getElementById("txtEmployeeid").value;

		url = "../../../../vehicle_allotment?command=validate&code="+ code+"&txtEmployeeid="+ txtEmployeeid ;


		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();

	} else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.func_as_pay_ele_form.action = "../../../../vehicle_allotment_report?type="
			+ cmbReportType;
		document.func_as_pay_ele_form.method = "POST";
		document.func_as_pay_ele_form.submit();
		return true;

	}

}
