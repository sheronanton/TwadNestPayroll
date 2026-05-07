
var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;

function loadvalue(empid) 
{
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	document.Pay_element_catg_Frm.catg_id.disabled = true;
	document.Pay_element_catg_Frm.catg_id.value = rcells.item(1).firstChild.nodeValue;
	document.Pay_element_catg_Frm.catg_desc.value = rcells.item(2).firstChild.nodeValue;
	//document.Pay_element_catg_Frm.fin_year.value = rcells.item(3).lastChild.value;
	//document.getElementById("fin_year").options[0].selected=rcells.item(3).firstChild.nodeValue;
//alert("4 value  "+rcells.item(4).lastChild.value);
	document.Pay_element_catg_Frm.add.disabled = true;
	document.Pay_element_catg_Frm.update.disabled = false;
	document.Pay_element_catg_Frm.delete1.disabled = false;
	document.Pay_element_catg_Frm.validate.disabled = false;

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
	var len = response.getElementsByTagName("ELEMENT_VAL_CATEG_ID").length;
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

	var len = response.getElementsByTagName("ELEMENT_VAL_CATEG_ID").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
	for ( var i = ll; i < parseInt(ul); i++) 
	{

	
		//var gradepay_code = response
		//.getElementsByTagName("gradepay_code")[i].firstChild.nodeValue;
		var ELEMENT_VAL_CATEG_ID = response
				.getElementsByTagName("ELEMENT_VAL_CATEG_ID")[i].firstChild.nodeValue;
		//alert("my check value    ::"+pay_element_type_id);
		var ELEMENT_VAL_CATEG_DESC = response.getElementsByTagName("ELEMENT_VAL_CATEG_DESC")[i].firstChild.nodeValue;
		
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
		var tid = document.createTextNode(ELEMENT_VAL_CATEG_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(ELEMENT_VAL_CATEG_DESC);
		td2.appendChild(tdesc);
		tr.appendChild(td2);
	
		
		tlist.appendChild(tr);

		seq++;
	}
	}
	  catch (err) 
	  {
		  
		  //alert("Error is : "  + err.description + " <br>Error number is " + err.number);
	  }
	document.Pay_element_catg_Frm.catg_id.focus();
	document.Pay_element_catg_Frm.update.disabled = true;
	document.Pay_element_catg_Frm.delete1.disabled = true;
	document.Pay_element_catg_Frm.validate.disabled = true;

}
function stateChanged() 
{

	if (xmlhttp.readyState == 4) 
	{
		if (xmlhttp.status == 200) 
		{
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "get") 
			{
				if (flag == 'success') 
				{

					changepagesize();
					changepage();

				} 
				else 
				{

					document.getElementById("catg_id").value = "";
					document.getElementById("catg_desc").value = "";
					alert("Failure in loading values");
				}

			} 
			else if (command == "Add") 
			{
				if (flag == 'success') 
				{

					changepage();
					document.Pay_element_catg_Frm.update.disabled = true;
					document.Pay_element_catg_Frm.delete1.disabled = true;
					alert("Added Successfully");
					clear1();

				} 
				else if (flag == 'same')
				{
					alert("Record Already Exists");
					clear1();
			    }
				else
				{
					alert("Record not Saved");
					clear1();
				}
		

			} 
			else if (command == "Update") 
			{
				if (flag == 'success') 
				{
					changepage();
					alert("Update Successfully");
					document.Pay_element_catg_Frm.update.disabled = true;
					document.Pay_element_catg_Frm.delete1.disabled = true;
					
					document.Pay_element_catg_Frm.catg_id.disabled = false;
					document.Pay_element_catg_Frm.validate.disabled = true;
					clear1();
					
				

				} 
				else
					alert("Failure in Update");
			} 
			else if (command == "Delete") 
			{
				if (flag == 'success') 
				{
					
					changepage();

					document.Pay_element_catg_Frm.catg_id.disabled = false;
					document.Pay_element_catg_Frm.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					document.Pay_element_catg_Frm.update.disabled = true;
					document.Pay_element_catg_Frm.delete1.disabled = true;
					document.Pay_element_catg_Frm.add.disabled = false;

				} 
				else 
				{
					alert("Not success in Delete");
				}

			} 
			else if (command == "validate") 
			{

				if (flag == 'success')
				{

					changepage();

					document.Pay_element_catg_Frm.catg_id.disabled = false;
					document.Pay_element_catg_Frm.validate.disabled = true;

					alert("validated Successfully");

					clear1();
					document.Pay_element_catg_Frm.update.disabled = true;
					document.Pay_element_catg_Frm.delete1.disabled = true;
					document.Pay_element_catg_Frm.add.disabled = false;

				} 
				else 
				{
					alert("Validation Failure");
				}

			} 
			else if (command == "print") 
			{

				if (flag == 'success') 
				{

					alert("Report  Successfully Generated");

				} 
				else 
				{
					alert("Sorry! Report Generation Failure ");
				}

			}

		}
	}

}
function clear1()
{
	document.Pay_element_catg_Frm.catg_id.value ="";
	document.Pay_element_catg_Frm.catg_desc.value ="";
	
	document.Pay_element_catg_Frm.catg_id.focus();
	document.Pay_element_catg_Frm.catg_desc.disabled = false;
	document.Pay_element_catg_Frm.catg_id.disabled = false;
	document.Pay_element_catg_Frm.add.disabled = false;
	document.Pay_element_catg_Frm.update.disabled = true;
	document.Pay_element_catg_Frm.delete1.disabled = true;
	document.Pay_element_catg_Frm.validate.disabled = true;

}

function call(command) 
{

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) 
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var catg_id  = 0, catg_desc;
	var url = "";
	if (command == "Add") 
	{

		catg_id = document.getElementById("catg_id").value;
		catg_desc = document.getElementById("catg_desc").value;
	
		if (document.Pay_element_catg_Frm.catg_id.value == "") 
		{
			alert("Enter the Pay Element value category ID");
			document.getElementById("catg_id").focus();
		} 
		else if (document.Pay_element_catg_Frm.catg_desc.value == "") 
		{
			alert("Enter the Pay Element value category Description");
			document.getElementById("catg_desc").focus();
		} 
		else 
		{
			catg_id = document.getElementById("catg_id").value;
			catg_id=catg_id.toUpperCase();
			catg_desc = document.getElementById("catg_desc").value;
			//catg_desc=catg_desc.toUpperCase();

			url = "../../../../Pay_element_val_category_serv?command=Add&catg_id="
					+ catg_id + "&catg_desc=" + catg_desc;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} 
	else if (command == "Update") 
	{

		catg_id = document.getElementById("catg_id").value;
		catg_desc = document.getElementById("catg_desc").value;		
		var n = 0;
		if (document.Pay_element_catg_Frm.catg_id.value == "") 
		{
			alert("Enter the Pay Element value category ID");
			document.getElementById("catg_id").focus();
		
		}
		else 
		{
			catg_id = document.getElementById("catg_id").value;
			catg_id=catg_id.toUpperCase();
			catg_desc = document.getElementById("catg_desc").value;
			//catg_desc=catg_desc.toUpperCase();
    		url = "../../../../Pay_element_val_category_serv?command=Update&catg_id="
				    + catg_id +"&catg_desc="+catg_desc;
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
		

	} 
	else if (command == "Delete") 
	{
		catg_id = document.getElementById("catg_id").value;
		catg_desc = document.getElementById("catg_desc").value;
		
		url = "../../../../Pay_element_val_category_serv?command=Delete&catg_id="+catg_id;
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") 
	{

		document.Pay_element_catg_Frm.catg_id.focus();
		url = "../../../../Pay_element_val_category_serv?command=get";
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}
	else if (command == "validate")
	{
		catg_id = document.getElementById("catg_id").value;
		catg_desc = document.getElementById("catg_desc").value;

		url = "../../../../Pay_element_val_category_serv?command=validate&catg_id="+catg_id;
     	xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} 
	else if (command == "print") 
	{

		var cmbReportType = document.getElementById("cmbReportType").value;

		document.Pay_element_catg_Frm.action = "../../../../Pay_element_val_category_report_serv?type="+ cmbReportType;
		document.Pay_element_catg_Frm.method = "POST";
		document.Pay_element_catg_Frm.submit();
		return true;

	}

}
