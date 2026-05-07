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

	//document.paybill_process_status.status_id.disabled = true;
	document.hrm_pay_event_types.event_code.value = rcells.item(1).firstChild.nodeValue;
	document.hrm_pay_event_types.event_desc.value = rcells.item(2).firstChild.nodeValue;
	document.hrm_pay_event_types.event_short_desc.value = rcells.item(3).firstChild.nodeValue;

	document.hrm_pay_event_types.add.disabled = true;
	document.hrm_pay_event_types.update.disabled = false;
	document.hrm_pay_event_types.delete1.disabled = false;
	document.hrm_pay_event_types.validate.disabled = false;

}



function getxmlhttpObject() 
{
	var req = false;
	try 
	{
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) 
	{
		try 
		{
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} 
		catch (e2) 
		{
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') 
	{
		req = new XMLHttpRequest();
	}
	return req;

}

function changepagesize() 
{
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("EVENT_CODE").length;
	var cmbpage = document.getElementById("cmbpage");

	try 
	{
		cmbpage.innerHTML = "";
	} catch (e)
	{
		cmbpage.innerText = "";
	}

	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try
		{
			cmbpage.add(option);
		} 
		catch (errorObject) 
		{
			cmbpage.add(option, null);
		}
	}
	changepage();

}
function changepage() 
{

	var tlist = document.getElementById("tblList");
	try 
	{
		tlist.innerHTML = "";
	} 
	catch (e) 
	{
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("EVENT_CODE").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
		for ( var i = ll; i < parseInt(ul); i++) 
		{

			var EVENT_CODE = response.getElementsByTagName("EVENT_CODE")[i].firstChild.nodeValue;

			var EVENT_DESC = response.getElementsByTagName("EVENT_DESC")[i].firstChild.nodeValue;

			var EVENT_SHORT_DESC = response.getElementsByTagName("EVENT_SHORT_DESC")[i].firstChild.nodeValue;

			var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

			var tr = document.createElement("TR");
			tr.id = seq;
			var td = document.createElement("TD");
			var anc = document.createElement("A");

			if (view == "DISABLE") 
			{
				var am = document.createTextNode("Validated");
				td.appendChild(am);
				td.style.color ='green';
				td.align='center';
				tr.appendChild(td);
			} 
			else if (view == "ENABLE") 
			{
				var url = "javascript:loadvalue('" + seq + "')";
				anc.href = url;
				var edit = document.createTextNode("Edit");
				anc.appendChild(edit);
				td.appendChild(anc);
				tr.appendChild(td);
			}

			var td1 = document.createElement("TD");
			var tid = document.createTextNode(EVENT_CODE);
			td1.appendChild(tid);
			tr.appendChild(td1);

			var td2 = document.createElement("TD");
			var tdesc = document.createTextNode(EVENT_DESC);
			td2.appendChild(tdesc);
			tr.appendChild(td2);

			var td3 = document.createElement("TD");
			var tdesc1 = document.createTextNode(EVENT_SHORT_DESC);
			td3.appendChild(tdesc1);		
			tr.appendChild(td3);


			tlist.appendChild(tr);

			seq++;
		}
	}
	catch (err) 
	{
		//alert(err);
	}
	//document.paybill_process_status.status_id.focus();
	document.hrm_pay_event_types.update.disabled = true;
	document.hrm_pay_event_types.delete1.disabled = true;
	document.hrm_pay_event_types.validate.disabled = true;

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

					//document.getElementById("status_id").value = "";
					document.getElementById("event_code").value = "";
					document.getElementById("event_desc").value = "";
					document.getElementById("event_short_desc").value = "";
					alert("Failure in loading values");
				}

			}
			else if (command == "Add") 
			{
				if (flag == 'success')
				{

					changepage();

					document.hrm_pay_event_types.update.disabled = true;
					document.hrm_pay_event_types.delete1.disabled = true;
					alert("Record Added Successfully");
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
					alert("Record Updated Successfully");

					document.hrm_pay_event_types.event_code.disabled = true;
					document.hrm_pay_event_types.update.disabled = true;
					document.hrm_pay_event_types.delete1.disabled = true;								
					document.hrm_pay_event_types.validate.disabled = true;
					document.hrm_pay_event_types.event_code.value="";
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

					document.hrm_pay_event_types.event_code.disabled = true;					
					document.hrm_pay_event_types.validate.disabled = true;
					alert("Record Deleted Successfully");
					document.hrm_pay_event_types.event_code.value="";
					clear1();
					document.hrm_pay_event_types.update.disabled = true;
					document.hrm_pay_event_types.delete1.disabled = true;
					document.hrm_pay_event_types.add.disabled = false;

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

					document.hrm_pay_event_types.event_code.disabled = true;

					document.hrm_pay_event_types.validate.disabled = true;
					alert("Record Validated Successfully");
					document.hrm_pay_event_types.event_code.value="";
					clear1();
					document.hrm_pay_event_types.update.disabled = true;
					document.hrm_pay_event_types.delete1.disabled = true;
					document.hrm_pay_event_types.add.disabled = false;

				} 
				else 
				{
					alert("Validation Failure");
				}

			} 


		}
	}

}

function clear1() 
{
	document.hrm_pay_event_types.event_code.value = "";
	document.hrm_pay_event_types.event_desc.value = "";
	document.hrm_pay_event_types.event_short_desc.value = "";

	//document.paybill_process_status.status_id.focus();
	document.hrm_pay_event_types.event_code.disabled = true;
	document.hrm_pay_event_types.event_code.value = "";
	document.hrm_pay_event_types.add.disabled = false;
	document.hrm_pay_event_types.update.disabled = true;
	document.hrm_pay_event_types.delete1.disabled = true;
	document.hrm_pay_event_types.validate.disabled = true;

}

function call(command) 
{

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) 
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var ele_type = 0, ele_name;
	var url = "";

	if (command == "Add")
	{
		var event_desc= document.getElementById("event_desc").value;
		var event_short_desc = document.getElementById("event_short_desc").value;

		if (event_desc == "") 
		{
			alert("Enter Event Description. ");
			document.getElementById("event_desc").focus();
			return false;
		} 
		else if (event_short_desc == "") 
		{
			alert("Enter Event Short Description ");
			document.getElementById("event_short_desc").focus();
			return false;
		}  
		else
		{
			event_desc=event_desc.toUpperCase();
			event_short_desc=event_short_desc.toUpperCase();

			url = "../../../../Hrm_pay_event_types_mst_serv?command=Add&&event_desc=" + event_desc+"&event_short_desc=" + event_short_desc;
		
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}
	} 

	else if (command == "Update") 
	{

		var event_code = document.getElementById("event_code").value;
		var event_desc = document.getElementById("event_desc").value;
		var event_short_desc = document.getElementById("event_short_desc").value;
		var n = 0;
		if (event_desc == "") 
		{
			alert("Enter Event Description.");
			document.getElementById("event_desc").focus();
			return false;

		}
		else if (event_short_desc == "") 
		{
			alert("Enter Event Short Description");
			document.getElementById("event_short_desc").focus();
			return false;
		}  
		else 
		{
			event_desc=event_desc.toUpperCase();
			event_short_desc=event_short_desc.toUpperCase();

			url = "../../../../Hrm_pay_event_types_mst_serv?command=Update&event_code="+ event_code + "&event_desc=" + event_desc+"&event_short_desc=" + event_short_desc;

			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}


	} 
	else if (command == "Delete") 
	{
		var event_code = document.getElementById("event_code").value;
		
		url = "../../../../Hrm_pay_event_types_mst_serv?command=Delete&event_code=" + event_code;

		xmlhttp.open("GET", url, true);				
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "get") 
	{
		url = "../../../../Hrm_pay_event_types_mst_serv?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	}

	else if (command == "validate") 
	{
		var event_code = document.getElementById("event_code").value;
		var event_desc = document.getElementById("event_desc").value;
		var event_short_desc = document.getElementById("event_short_desc").value;
		var n = 0;
		if (event_desc == "") 
		{
			alert("Enter Event Description.");
			document.getElementById("event_desc").focus();
			return false;

		}
		else if (event_short_desc == "") 
		{
			alert("Enter Event Short Description");
			document.getElementById("event_short_desc").focus();
			return false;
		}  
		else 
		{
			event_desc=event_desc.toUpperCase();
			event_short_desc=event_short_desc.toUpperCase();
			
			url = "../../../../Hrm_pay_event_types_mst_serv?command=validate&event_code="+ event_code + "&event_desc=" + event_desc+"&event_short_desc=" + event_short_desc;

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	} 

	}
}
