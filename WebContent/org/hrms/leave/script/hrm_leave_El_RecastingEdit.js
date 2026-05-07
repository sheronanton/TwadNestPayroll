var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;

function check_date()
{
	var entry=new Date(document.getElementById('entry').value);
	var prob=new Date(document.getElementById('prob').value);
	var sandt=new Date(document.getElementById('sandt').value);
   
    if(entry<prob)
    {
        if(prob<=sandt);
        else 
        {
            alert("Recasting Sanction Date is wrong ");
            return false;
        }
       
    }
    else
    {
        alert("Enter Correct Probation Clearence Date ");
        return false;
    }

       
   return true;
}

function getTransport() {
	var req = false;
	try 
	{
		req= new ActiveXObject("Msxml2.XMLHTTP");
	}
	catch (e) 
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


function numbersonly1(e,t)
{

	var unicode=e.charCode? e.charCode : e.keyCode;
	if(unicode==13)
	{
		try{t.blur();}catch(e){}
		return true;

	}
	if (unicode!=8 && unicode !=9  )
	{
		if (unicode<48||unicode>57 ) 
			return false;
	}
}

function servicepopupSR() {

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	// alert('test');
	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
	"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}

function checkNull()
{
	if(	document.getElementById("prob").value=="")
	{
		alert("Enter The Probation Clearence Date");
		return false;
	}
	
	if(document.getElementById("sanno").value=="")
	{
		alert("Enter The Recasting Sanction No.");
		return false;
	}
	if(document.getElementById("sandt").value=="")
	{
		alert("Enter  The Recasting Sanction Date");
		return false;
	}
	if(document.getElementById("authnm").value=="")
	{
		alert("Enter The Recasting Approving Authority Name");
		return false;
	}
	if(document.getElementById("authdsg").value=="")
	{
		alert("Enter The Recasting Approving Authority Designation");
		return false;
	}
	if(document.getElementById("rct1").value=="")
	{
		alert("Enter The EL to be Credited on Recasting");
		return false;
	}

	if(document.getElementById("rct2").value=="")
	{
		alert("Enter The EL to be Credited on Recasting");
		return false;
	}

	if(document.getElementById("rct3").value=="")
	{
		alert("Enter The EL to be Credited on Recasting");
		return false;
	}

	if(document.getElementById("rct4").value=="")
	{
		alert("Enter The EL to be Credited on Recasting");
		return false;
	}

	if(document.getElementById("rct5").value=="")
	{
		alert("Enter The EL to be Credited on Recasting");
		return false;

	}
	if(!check_date())
	{
		return false;

	}

	return true;
}


function doParentEmp(emp, name, designation) {

//	clearAll();

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

	getyear();


}
function deleteRow() {

	var table = document.getElementById('recast');
	var rowCount = table.rows.length;

	for(var i=1; i<rowCount-1; i++) {
		table.deleteRow(i);
		rowCount--;
		i--;
	}
}



function getyear()
{
	deleteRow();


	var  xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	empn=document.getElementById("eid").value;
	if(empn=="")
	{
	}
	else
	{
		var eid1 = document.el_leave.eid.value;
		var url="../../../../hrm_leave_recast?command=Check&eid="+empn;
		var req1 = getTransport();
		req1.open("GET", url, true);
		req1.onreadystatechange = function() {

			if (req1.readyState == 4) {
				if (req1.status == 200) {
					var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
					var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if(res=="avail")
					{
				
						var url1="../../../../hrm_leave_recast?command=year&eid="+empn;
						var req11 = getTransport();
						req11.open("GET", url1, true);
						req11.onreadystatechange = function() {

							if (req11.readyState == 4) {
								if (req11.status == 200) {
									var baseResponse = req11.responseXML.getElementsByTagName("response")[0];
									var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;

									if (res =="success") {
//										alert(baseResponse.getElementsByTagName("value")[0].firstChild.nodeValue);
										doj=	baseResponse.getElementsByTagName("value")[0].firstChild.nodeValue;
										document.getElementById('entry').value=doj;

										var elem = doj.split('/');

										year = elem[2];

										curryr=baseResponse.getElementsByTagName("value2")[0].firstChild.nodeValue;


										for(var i=1;i<=5&&year<=curryr;i++)
										{
											var table = document.getElementById('recast');
											var rowCount = table.rows.length-1;     

											var row = table.insertRow(rowCount);      


											var cell1 = row.insertCell(0);   
											cell1.innerHTML = i;      


											var cell3 = row.insertCell(1);   
											cell3.innerHTML = parseInt(year) +" <input type=\"hidden\" name=\"yr"+i+"\" id=\"yr"+i+"\" value=\""+parseInt(year)+"\">";


											var cell2 = row.insertCell(2);        
											field="<input type=\"text\" name=\"rct"+i+"\" id=\"rct"+i+"\" value=\"15\" onblur=\"calc_tot()\">";
											//alert(field);
											cell2.innerHTML=field;
											year=parseInt(year)+1;

										}

										calc_tot();
										
										
										callServer('Get', null);
										
										

									}
									else
									{
										alert("Service data is not available.");
										location.reload(true);
									}
								}
							}
						};
					
						req11.send(null);




					
				}
					else
						{
						alert("Data Not Available for Edit");
						}
			}
		}
		
	};

		req1.send(null);
}
}
function calc_tot()
{

	var table = document.getElementById('recast');
	var rowCount = table.rows.length-1; 
	var sum=0;
	for(var val=1;val<rowCount;val++)
	{
		if(document.getElementById('rct'+val).value!="")
			if(parseInt(document.getElementById('rct'+val).value)<=15&&parseInt(document.getElementById('rct'+val).value)>=0)
				sum+=parseInt(document.getElementById('rct'+val).value);
			else
			{
				alert("EL to be Credited on Recasting should not be more than 15 Days");
				document.getElementById('rct'+val).value="";
				return;
			}
	}

	document.getElementById('total').value=sum;
}
function met()
{
	//alert("on blur");

	var  xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	empn=document.getElementById("eid").value;
	var offid=document.getElementById("offid").value;
	if(empn=="")
	{
	}else
	{
		var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;

		xmlhttp.open("GET", urlhh, true);
		xmlhttp.onreadystatechange = function()
		{
			if(xmlhttp.readyState==4)
			{
				if(xmlhttp.status==200)
				{
					var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];

					var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="failure")
					{
						document.getElementById('eid').value="";
						document.getElementById('ename').value="";
						document.getElementById('edesg').value="";


						alert("Sorry! Employee ID Not Found");

					}
					else if(flag=="Success")
					{
						//alert("success");
						if(document.getElementById("offid").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							document.getElementById("ename").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
							getyear();
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							document.getElementById('eid').value="";
							document.getElementById('ename').value="";
							document.getElementById('edesg').value="";

						}

					}
				}
			}

		};

		xmlhttp.send(null);
	}



}

function clearAll() {

	document.getElementById("prob").value="";
	document.getElementById("sanno").value="";
	document.getElementById("sandt").value="";
	document.getElementById("authnm").value="";
	document.getElementById("authdsg").value="";

	document.getElementById("rct1").value="";
	document.getElementById("rct2").value="";
	document.getElementById("rct3").value="";
	document.getElementById("rct4").value="";
	document.getElementById("rct5").value="";

}


function checker()
{
	var eid1 = document.el_leave.eid.value;
	var url="../../../../hrm_leave_recast?command=Check&eid="+empn;
	var req1 = getTransport();
	req1.open("GET", url, true);
	req1.onreadystatechange = function() {

		if (req1.readyState == 4) {
			if (req1.status == 200) {
				var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
				var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
				if(res=="avail")
				{
					alert("Data Already Exist");
					location.reload(true);
					return true;
				}
				else
					return false;
			}
		}
	};

	req1.send(null);


}


function callServer(command, param) {

//	alert(command);

	var offid1 = document.el_leave.offid.value;
	var eid1 = document.el_leave.eid.value;

	var entry=document.getElementById("entry").value;
	var prob=document.getElementById("prob").value;
	var total=document.getElementById("total").value;
	var sanno=document.getElementById("sanno").value;
	var sandt=document.getElementById("sandt").value;
	var authnm=document.getElementById("authnm").value;
	var authdsg=document.getElementById("authdsg").value;

	var rct1=document.getElementById("rct1").value;
	var rct2=document.getElementById("rct2").value;
	var rct3=document.getElementById("rct3").value;
	var rct4=document.getElementById("rct4").value;
	var rct5=document.getElementById("rct5").value;


	var yr1=document.getElementById("yr1").value;
	var yr2=document.getElementById("yr2").value;
	var yr3=document.getElementById("yr3").value;
	var yr4=document.getElementById("yr4").value;
	var yr5=document.getElementById("yr5").value;

	
	
	
	if (command == "Update") {
		var  xmlhttp = getTransport();
		if (xmlhttp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		//alert("under method");
		empn=document.getElementById("eid").value;
		if(empn=="")
		{
		}else
		{
			
			if(checkNull())
					{
			var url="../../../../hrm_leave_recast?command=Update&eid="+empn+"&offid="+offid1+"&entry="+entry+"&prob="+prob+"&total="+total;
			url+="&sanno="+sanno+"&sandt="+sandt+"&authnm="+authnm+"&authdsg="+authdsg;
			url+="&rct1="+rct1+"&rct2="+rct2+"&rct3="+rct3+"&rct4="+rct4+"&rct5="+rct5;
			url+="&yr1="+yr1+"&yr2="+yr2+"&yr3="+yr3+"&yr4="+yr4+"&yr5="+yr5;
	
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = function() {

				if (xmlhttp.readyState == 4) {
					if (xmlhttp.status == 200) {
						var response = xmlhttp.responseXML.getElementsByTagName("response")[0];
						var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

						if (res == "success") {

							if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update") {
								alert("Records Update Successfully");
								location.reload(true);
								return;
							}
						}
						else if (res == "fail") {
							alert("Process Failure");
							location.reload(true);

							return;

						} 
					}
				}

			};

			xmlhttp.send(null);

		}
		}
	}

	else if (command == "Delete") {
			var  xmlhttp = getTransport();
			if (xmlhttp == null) {
				alert("Your borwser doesnot support AJAX");
				return;
			}
			//alert("under method");
			empn=document.getElementById("eid").value;
			if(empn=="")
			{
			}else
			{


				var url="../../../../hrm_leave_recast?command=Delete&eid="+empn;
				url+="&yr1="+yr1+"&yr2="+yr2+"&yr3="+yr3+"&yr4="+yr4+"&yr5="+yr5;
				//alert(url);

				//var req1 = getTransport();
				xmlhttp.open("GET", url, true);
				xmlhttp.onreadystatechange = function() {

					if (xmlhttp.readyState == 4) {
						if (xmlhttp.status == 200) {
							var response = xmlhttp.responseXML.getElementsByTagName("response")[0];
							var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

							if (res == "success") {

								if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete") {
									alert("Records Deleted Successfully");
									location.reload(true);
									return;
								}
							}
							else if (res == "fail") {
								alert("Process Failure");
								location.reload(true);

								return;

							} 
						}
					}

				};
		
				xmlhttp.send(null);

			}
		}
	else if (command == "Validate") {
		var  xmlhttp = getTransport();
		if (xmlhttp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		//alert("under method");
		empn=document.getElementById("eid").value;
		if(empn=="")
		{
		}else
		{


			var url2="../../../../hrm_leave_recast?command=Validate&eid="+empn;
			url2+="&yr1="+yr1+"&yr2="+yr2+"&yr3="+yr3+"&yr4="+yr4+"&yr5="+yr5;
			//alert(url);

			//var req1 = getTransport();
			xmlhttp.open("GET", url2, true);
			xmlhttp.onreadystatechange = function() {

				if (xmlhttp.readyState == 4) {
					if (xmlhttp.status == 200) {
						var response = xmlhttp.responseXML.getElementsByTagName("response")[0];
						var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

						if (res == "success") {

							if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="Validate") {
								alert("Records Validated Successfully");
								location.reload(true);
								return;
							}
						}
						else if (res == "fail") {
							alert("Process Failure");
							location.reload(true);

							return;

						} 
					}
				}

			};
		
			xmlhttp.send(null);

		}
	}


	else if (command == "Get") {
		var  req = getTransport();
		if (req == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		//alert("under method");
		empn=document.getElementById("eid").value;
		if(empn=="")
		{
		}else
		{


			var url3="../../../../hrm_leave_recast?command=Get&eid="+empn;
			url3+="&yr1="+yr1+"&yr2="+yr2+"&yr3="+yr3+"&yr4="+yr4+"&yr5="+yr5;
//			alert(url);

			req.open("GET", url3, true);
			req.onreadystatechange = function() {

				if (req.readyState == 4) {
					if (req.status == 200) {
						
						
						var response = req.responseXML.getElementsByTagName("response")[0];
						var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

						if (res == "success") {

							document.getElementById("entry").value=response.getElementsByTagName("DATE_OF_ENTRY_INTO_SERVICE")[0].firstChild.nodeValue;
							document.getElementById("prob").value=response.getElementsByTagName("PROBATION_CLEAR_DATE")[0].firstChild.nodeValue;

							document.getElementById("sanno").value=response.getElementsByTagName("RECAST_SANC_NO")[0].firstChild.nodeValue;
							document.getElementById("sandt").value=response.getElementsByTagName("RECAST_SANC_DATE")[0].firstChild.nodeValue;
							document.getElementById("authnm").value=response.getElementsByTagName("APPR_AUTHORITY_NAME")[0].firstChild.nodeValue;
							document.getElementById("authdsg").value=response.getElementsByTagName("APPR_AUTHORITY_DESIG")[0].firstChild.nodeValue;

							document.getElementById("rct1").value=response.getElementsByTagName("DAYS_EL_TO_BE_CREDITED0")[0].firstChild.nodeValue;
							document.getElementById("rct2").value=response.getElementsByTagName("DAYS_EL_TO_BE_CREDITED1")[0].firstChild.nodeValue;
							document.getElementById("rct3").value=response.getElementsByTagName("DAYS_EL_TO_BE_CREDITED2")[0].firstChild.nodeValue;
							document.getElementById("rct4").value=response.getElementsByTagName("DAYS_EL_TO_BE_CREDITED3")[0].firstChild.nodeValue;
							document.getElementById("rct5").value=response.getElementsByTagName("DAYS_EL_TO_BE_CREDITED4")[0].firstChild.nodeValue;

							document.getElementById("total").value=response.getElementsByTagName("TOTAL_EL_TO_BE_CREDITED")[0].firstChild.nodeValue;
						//	alert(response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue);
							if(response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue=='FR')
								{
								
								alert("This User Data Has Been Validated");
								document.getElementById("CmdDelete").disabled=true;
								document.getElementById("CmdUpdate").disabled=true;
								document.getElementById("CmdValidate").disabled=true;
								
								
								}



						}
						else if (res == "fail") {
							alert("Process Failure");
							location.reload(true);

							return;

						} 
					}
				}

			};

			req.send(null);
		}
	}
}
		




