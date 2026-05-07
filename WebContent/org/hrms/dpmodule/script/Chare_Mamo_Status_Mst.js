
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
	
	document.leave_application_status.status_id.disabled = true;
	document.leave_application_status.status_id.value = rcells.item(1).firstChild.nodeValue;
	document.leave_application_status.status_desc.value = rcells.item(2).firstChild.nodeValue;

	document.leave_application_status.add.disabled = true;
	document.leave_application_status.update.disabled = false;
	document.leave_application_status.delete1.disabled = false;
	document.leave_application_status.validate.disabled = false;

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
	var len = response.getElementsByTagName("MEMO_STATUS_ID").length;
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
		} catch (errorObject) 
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

	var len = response.getElementsByTagName("MEMO_STATUS_ID").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
	      for ( var i = ll; i < parseInt(ul); i++) 
	{
		
		var MEMO_STATUS_ID = response.getElementsByTagName("MEMO_STATUS_ID")[i].firstChild.nodeValue;
	
		var MEMO_STATUS_DESC = response.getElementsByTagName("MEMO_STATUS_DESC")[i].firstChild.nodeValue;
		
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "DISABLE") 
		{
			var am = document.createTextNode("Validated");
			td.appendChild(am);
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
		var tid = document.createTextNode(MEMO_STATUS_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(MEMO_STATUS_DESC);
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
				//document.leave_application_status.status_id.focus();
				document.leave_application_status.update.disabled = true;
				document.leave_application_status.delete1.disabled = true;
				document.leave_application_status.validate.disabled = true;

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

					document.getElementById("status_id").value = "";
					document.getElementById("status_desc").value = "";
					alert("Failure in loading values");
				}

			 }
			else if (command == "Add") 
			{
				  if (flag == 'success')
				{

					changepage();

					document.leave_application_status.update.disabled = true;
					document.leave_application_status.delete1.disabled = true;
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
					document.leave_application_status.update.disabled = true;
					document.leave_application_status.delete1.disabled = true;					
					document.leave_application_status.status_id.disabled = true;
					document.leave_application_status.validate.disabled = true;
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
				
					alert("Record Deleted Successfully");
					clear1();
					document.leave_application_status.status_id.disabled = true;
					document.leave_application_status.status_id.value="";
					document.leave_application_status.update.disabled = true;
					document.leave_application_status.delete1.disabled = true;
					document.leave_application_status.add.disabled = false;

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

					document.leave_application_status.status_id.disabled = false;
					document.leave_application_status.validate.disabled = true;

					alert("Record Validated Successfully");

					clear1();
					document.leave_application_status.update.disabled = true;
					document.leave_application_status.delete1.disabled = true;
					document.leave_application_status.add.disabled = false;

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
	//document.leave_application_status.status_id.value = "";
	document.leave_application_status.status_desc.value = "";
	
	//document.leave_application_status.status_id.focus();
	document.leave_application_status.status_id.disabled = true;
	document.leave_application_status.status_id.value = "";
	document.leave_application_status.add.disabled = false;
	document.leave_application_status.update.disabled = true;
	document.leave_application_status.delete1.disabled = true;
	document.leave_application_status.validate.disabled = true;

}


function clearall() 
{
	document.leave_application_status.status_id.value = "";
	document.leave_application_status.status_desc.value = "";
	
	//document.leave_application_status.status_id.focus();
	document.leave_application_status.status_id.disabled = true;
	document.leave_application_status.add.disabled = false;
	document.leave_application_status.update.disabled = true;
	document.leave_application_status.delete1.disabled = true;
	document.leave_application_status.validate.disabled = true;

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

		        	  status_id = document.getElementById("status_id").value;
		        	  status_desc = document.getElementById("status_desc").value;

	        	 
	        	   if (document.leave_application_status.status_desc.value == "") 
	        	  {
	        		  alert("Enter Memo Status Description ");
	        		  document.getElementById("status_desc").focus();
	        	  }  
	        	  else
	        	  {
	        		  //status_id = document.getElementById("status_id").value;
	        		  //status_id=status_id.toUpperCase();
	        		  status_desc = document.getElementById("status_desc").value;
	        		  status_desc=status_desc.toUpperCase();

	        		  url = "../../../../Chare_Mamo_Status_Mst?command=Add&status_id="+ status_id + "&status_desc=" + status_desc;

	        		  xmlhttp.open("GET", url, true);
	        		  xmlhttp.onreadystatechange = stateChanged;
	        		  xmlhttp.send(null);
	        	  }
	         } 
	         
	           else if (command == "Update") 
	          {

			        	 status_id = document.getElementById("status_id").value;
			        	 status_desc = document.getElementById("status_desc").value;
			        	 var n = 0;
	        	 if (document.leave_application_status.status_desc.value == "") 
	        	 {
	        		  alert("Enter Memo Status Description ");
	        		  document.getElementById("status_desc").focus();

	        	 }
	        	 else 
	        	 {
		        		   status_id = document.getElementById("status_id").value;
		        		 //status_id=status_id.toUpperCase();
		        		  status_desc = document.getElementById("status_desc").value;
		        		  status_desc=status_desc.toUpperCase();

	        		    url = "../../../../Chare_Mamo_Status_Mst?command=Update&status_id="+ status_id + "&status_desc=" + status_desc;

		        		 xmlhttp.open("GET", url, true);
		        		 xmlhttp.onreadystatechange = stateChanged;
		        		 xmlhttp.send(null);
	        	 }
		

	          } 
	           else if (command == "Delete") 
	           {
	        	      status_id = document.getElementById("status_id").value;
	        		  //status_id=status_id.toUpperCase();
	        		  status_desc = document.getElementById("status_desc").value;
	        		  status_desc=status_desc.toUpperCase();

	        		  	url = "../../../../Chare_Mamo_Status_Mst?command=Delete&status_id=" + status_id;

						xmlhttp.open("GET", url, true);				
						xmlhttp.onreadystatechange = stateChanged;
						xmlhttp.send(null);
	           	}

	           else if (command == "get") 
	           {
	        	   //alert("get inside");

	        	   //	document.leave_application_status.status_id.focus();
	        	   	
		            url = "../../../../Chare_Mamo_Status_Mst?command=get";

					xmlhttp.open("GET", url, true);
					xmlhttp.onreadystatechange = stateChanged;
					xmlhttp.send(null);
	           }
	          
	           else if (command == "validate") 
	           
	           {
	        	     status_id = document.getElementById("status_id").value;
		        	 status_desc = document.getElementById("status_desc").value;
		        	 
		        	 url = "../../../../Chare_Mamo_Status_Mst?command=validate&status_id="+ status_id +"&status_desc="+status_desc;

					xmlhttp.open("GET", url, true);
					xmlhttp.onreadystatechange = stateChanged;
					xmlhttp.send(null);

	           } 
	           /*else if (command == "print") 
	           {

	        	   var cmbReportType = document.getElementById("cmbReportType").value;

	        	   document.leave_application_status.action = "../../../../leave_application_status_report?type="+ cmbReportType;
	        	   document.leave_application_status.method = "POST";
	        	   document.leave_application_status.submit();
	        	   return true;

	           }*/

}
