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
	document.paybill_process_status.status_id.value = rcells.item(1).firstChild.nodeValue;
	document.paybill_process_status.status_desc.value = rcells.item(2).firstChild.nodeValue;
	document.paybill_process_status.alias_id.value = rcells.item(3).firstChild.nodeValue;

	document.paybill_process_status.add.disabled = true;
	document.paybill_process_status.update.disabled = false;
	document.paybill_process_status.delete1.disabled = false;
	document.paybill_process_status.validate.disabled = false;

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
	var len = response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_ID").length;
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

	var len = response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_ID").length;

	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
	      for ( var i = ll; i < parseInt(ul); i++) 
	{
		
		var PAY_BILL_PROCESS_STATUS_ID = response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_ID")[i].firstChild.nodeValue;
	
		var PAY_BILL_PROCESS_STATUS_DESC = response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_DESC")[i].firstChild.nodeValue;
		
		var PAY_BILL_PROCESS_ALIAS_ID = response.getElementsByTagName("PAY_BILL_PROCESS_ALIAS_ID")[i].firstChild.nodeValue;
		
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
			td.align='center';
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(PAY_BILL_PROCESS_STATUS_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(PAY_BILL_PROCESS_STATUS_DESC);
		td2.appendChild(tdesc);
		tr.appendChild(td2);
				
		var td3 = document.createElement("TD");
		var tdesc1 = document.createTextNode(PAY_BILL_PROCESS_ALIAS_ID);
		td3.appendChild(tdesc1);		
		tr.appendChild(td3);
	
		
		tlist.appendChild(tr);

		seq++;
	}
}
	  catch (err) 
	  {
		    //alert("Error is : "  + err.description + " <br>Error number is " + err.number);
	  }
				//document.paybill_process_status.status_id.focus();
				document.paybill_process_status.update.disabled = true;
				document.paybill_process_status.delete1.disabled = true;
				document.paybill_process_status.validate.disabled = true;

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
					document.getElementById("status_desc").value = "";
					document.getElementById("alias_id").value = "";
					alert("Failure in loading values");
				}

			 }
			else if (command == "Add") 
			{
				  if (flag == 'success')
				{

					changepage();

					document.paybill_process_status.update.disabled = true;
					document.paybill_process_status.delete1.disabled = true;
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
					
					document.paybill_process_status.status_id.disabled = true;
					document.paybill_process_status.update.disabled = true;
					document.paybill_process_status.delete1.disabled = true;								
					document.paybill_process_status.validate.disabled = true;
					document.paybill_process_status.status_id.value="";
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

					document.paybill_process_status.status_id.disabled = true;					
					document.paybill_process_status.validate.disabled = true;
					alert("Record Deleted Successfully");
					document.paybill_process_status.status_id.value="";
					clear1();
					document.paybill_process_status.update.disabled = true;
					document.paybill_process_status.delete1.disabled = true;
					document.paybill_process_status.add.disabled = false;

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
					
					document.paybill_process_status.status_id.disabled = true;
					
					document.paybill_process_status.validate.disabled = true;
					alert("Record Validated Successfully");
					document.paybill_process_status.status_id.value="";
  				    clear1();
					document.paybill_process_status.update.disabled = true;
					document.paybill_process_status.delete1.disabled = true;
					document.paybill_process_status.add.disabled = false;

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
	
	document.paybill_process_status.status_desc.value = "";
	document.paybill_process_status.alias_id.value = "";
	
	//document.paybill_process_status.status_id.focus();
	document.paybill_process_status.status_id.disabled = true;
	document.paybill_process_status.status_id.value = "";
	document.paybill_process_status.add.disabled = false;
	document.paybill_process_status.update.disabled = true;
	document.paybill_process_status.delete1.disabled = true;
	document.paybill_process_status.validate.disabled = true;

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
		        	  alias_id = document.getElementById("alias_id").value;

	        	  /*if (document.paybill_process_status.status_id.value == "") 
	        	  {
	        		  alert("Enter Pay Bill Process Status ID");
	        		  document.getElementById("status_id").focus();
	        	  } */
	        	   if (document.paybill_process_status.status_desc.value == "") 
	        	  {
	        		  alert("Enter Pay Bill Process Status Description ");
	        		  document.getElementById("status_desc").focus();
	        	  } 
	        	  else if (document.paybill_process_status.alias_id.value == "") 
	        	  {
	        		  alert("Enter Pay Bill Process Status Alias ID ");
	        		  document.getElementById("alias_id").focus();
	        	  }  
	        	  else
	        	  {
	        		  status_id = document.getElementById("status_id").value;
	        		  status_id=status_id.toUpperCase();
	        		  status_desc = document.getElementById("status_desc").value;
	        		  status_desc=status_desc.toUpperCase();
	        		  alias_id = document.getElementById("alias_id").value;
	        		  alias_id=alias_id.toUpperCase();

	        		  url = "../../../../Paybillprocess_status_serv?command=Add&status_id="+ status_id + "&status_desc=" + status_desc+"&alias_id=" + alias_id;

	        		  xmlhttp.open("GET", url, true);
	        		  xmlhttp.onreadystatechange = stateChanged;
	        		  xmlhttp.send(null);
	        	  }
	         } 
	         
	           else if (command == "Update") 
	          {

			        	// status_id = document.getElementById("status_id").value;
			        	 status_desc = document.getElementById("status_desc").value;
			        	 alias_id = document.getElementById("alias_id").value;
			        	 var n = 0;
	        	 if (document.paybill_process_status.status_desc.value == "") 
	        	 {
	        		  alert("Enter Pay Bill Process Status Description ");
	        		  document.getElementById("status_desc").focus();

	        	 }
	        	 else if (document.paybill_process_status.alias_id.value == "") 
	        	  {
	        		  alert("Enter Pay Bill Process Status Alias ID ");
	        		  document.getElementById("alias_id").focus();
	        	  }  
	        	 else 
	        	 {
		        		 status_id = document.getElementById("status_id").value;
		        		  //status_id=status_id.toUpperCase();
		        		  status_desc = document.getElementById("status_desc").value;
		        		  status_desc=status_desc.toUpperCase();
		        		  alias_id = document.getElementById("alias_id").value;
		        		  alias_id=alias_id.toUpperCase();

	        		    url = "../../../../Paybillprocess_status_serv?command=Update&status_id="+ status_id + "&status_desc=" + status_desc+"&alias_id=" + alias_id;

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
	        		  alias_id = document.getElementById("alias_id").value;
	        		  alias_id=alias_id.toUpperCase();

	        		  	url = "../../../../Paybillprocess_status_serv?command=Delete&status_id=" + status_id;

						xmlhttp.open("GET", url, true);				
						xmlhttp.onreadystatechange = stateChanged;
						xmlhttp.send(null);
	           	}

	           else if (command == "get") 
	           {

	        	   	document.paybill_process_status.status_id.focus();
	        	   	
		            url = "../../../../Paybillprocess_status_serv?command=get";

					xmlhttp.open("GET", url, true);
					xmlhttp.onreadystatechange = stateChanged;
					xmlhttp.send(null);
	           }
	          
	           else if (command == "validate") 
	           
	           {
	        	     status_id = document.getElementById("status_id").value;
		        	 status_desc = document.getElementById("status_desc").value;
		        	 alias_id = document.getElementById("alias_id").value;
		        	 
		        	 url = "../../../../Paybillprocess_status_serv?command=validate&status_id="+ status_id +"&status_desc="+status_desc+"&alias_id=" + alias_id;

					xmlhttp.open("GET", url, true);
					xmlhttp.onreadystatechange = stateChanged;
					xmlhttp.send(null);

	           } 
	           
}
