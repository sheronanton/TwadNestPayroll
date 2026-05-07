//alert("jsinside");
var winemp=null;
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
/*function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed)
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200);
		winemp.focus();
		return ;
	}
	//   alert('test');    
	winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice1.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}*/




function addRow(tableID) 
{

	var table = document.getElementById(tableID);

	var rowCount = table.rows.length;
	var row = table.insertRow(rowCount);

	var colCount = table.rows[1].cells.length;

	for(var i=0; i<colCount; i++) 
	{

		var newcell = row.insertCell(i);

		newcell.innerHTML = table.rows[1].cells[i].innerHTML;

		switch(newcell.childNodes[0].type) 
		{
		case "text":
			newcell.childNodes[0].value = "";
			break;
		case "checkbox":
			newcell.childNodes[0].checked = false;
			break;
		case "select-one":
			newcell.childNodes[0].selectedIndex = 0;
			break;
		}
	}



}



function deleteRow(tableID) 
{
	try 
	{
		var table = document.getElementById(tableID);
		var rowCount = table.rows.length;

		for(var i=0; i<rowCount; i++) 
		{
			var row = table.rows[i];
			var chkbox = row.cells[0].childNodes[0];
			if(null != chkbox && true == chkbox.checked) 
			{
				if(rowCount <= 2) 
				{
					alert("Cannot delete all the rows.");
					break;
				}
				table.deleteRow(i);
				rowCount--;
				i--;
			}

		}
	}catch(e) 
	{
		alert(e);
	}
}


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
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}

function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	met();
	closeWin();
	

}
var empn=0;


function met() 
{

    xmlhttp = getTransport();
    if (xmlhttp == null) 
    {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") 
    {
    } 
    else 
    {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                        
                        CallServer1('getexisting', 'null');
            			callServer('cutoff','null');
            			CallServer1("leavetype_wo",'null');

                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        }
                   

                }
            }
            
            
        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

   

}




function closeWin()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}

function getTransport()
{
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

function clearAll()
{
	//document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
	//document.Leave_cutoff_details_Frm.emp_name.value="";
	//document.Leave_cutoff_details_Frm.desg_name.value="";
	//document.Leave_cutoff_details_Frm.cod.value="";

	document.getElementById("leavetypeid").value="";

	document.Leave_cutoff_details_Frm.upto.value="";
	document.Leave_cutoff_details_Frm.over.value="";
	document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
	document.Leave_cutoff_details_Frm.remarks.value="";
	document.Leave_cutoff_details_Frm.noofdaysavd.value="";


	document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;

	document.getElementById('mlothertypes').style.display='none';
	document.getElementById('elbalance').style.display='none';
	document.getElementById('nodaysavaildiv').style.display='none';
	document.getElementById('remarksdiv').style.display='block';
	
	

}

function clearAll1()
{
	document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
	document.Leave_cutoff_details_Frm.emp_name.value="";
	document.Leave_cutoff_details_Frm.desg_name.value="";
	document.Leave_cutoff_details_Frm.cod.value="";


	
	 document.getElementById("leavetypeid").options[0].selected='--Select--';
	 document.getElementById("leavetypeid").length=1;

	document.Leave_cutoff_details_Frm.upto.value="";
	document.Leave_cutoff_details_Frm.over.value="";
	document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
	document.Leave_cutoff_details_Frm.remarks.value="";
	document.Leave_cutoff_details_Frm.noofdaysavd.value="";


	document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;

	document.getElementById('mlothertypes').style.display='none';
	document.getElementById('elbalance').style.display='none';
	document.getElementById('remarksdiv').style.display='block';
	
	var tlist=document.getElementById("tlist");
	try
	{
		tlist.innerHTML="";
		
		
	}
	catch(e)
	{
		tlist.innerText="";
	}

}

function showyear()
{

	var date_value = document.Leave_cutoff_details_Frm.cod.value;
	var dateParts = date_value.split("/");

	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);

	return selectedYear;
}

function Exit()
{
	self.close();
}

function checkNull()
{


	if(document.Leave_cutoff_details_Frm.txtEmployeeid.value=="")
	{
		alert("Enter Employee ID");
		return false;
	}    
	if(document.Leave_cutoff_details_Frm.leavetypeid.selectedIndex==0)
	{
		alert("Select the Leave type");
		return false;
	}    
	if((document.Leave_cutoff_details_Frm.leavetypeid.value=='SL')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='CL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SCL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='HL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SDL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LADPN')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LABRN')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='COFF')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='RH')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELMC')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELPA')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='FNEMP'))

	{				 

		if(document.Leave_cutoff_details_Frm.noofdaysavailed.value=="")
		{
			alert("Enter the No of Days Availed");
			document.Leave_cutoff_details_Frm.noofdaysavailed.focus();
			return false;
		} 
	}	

	else if(document.Leave_cutoff_details_Frm.leavetypeid.value=='EL')
	{
		if(document.Leave_cutoff_details_Frm.upto.value=="")
		{
			alert("Enter the Balance upto");
			document.Leave_cutoff_details_Frm.upto.focus();
			return false;
		}  
		/*if(document.Leave_cutoff_details_Frm.over.value=="")
		{
			alert("Enter the Balance over");
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}*/   

	}

	if((document.Leave_cutoff_details_Frm.leavetypeid.value=='EOLMC')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='MTL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='EOLWM'))
	{
		if(document.Leave_cutoff_details_Frm.noofdaysavd.value=="")
		{
			alert("Enter the No of Days availed");
			document.Leave_cutoff_details_Frm.noofdaysavd.focus();
			return false;
		}  

	}

	return true;
}



function CallServer1(command,param)
{
	//alert(command);
	if (command == "getexisting") 
	{

       
		var txtEmployeeid;
		txtEmployeeid=document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		url="../../../../Leave_cutoff_details_serv?command=getexisting&txtEmployeeid="+txtEmployeeid;
	
		var req=getTransport();
		req.open("GET",url,true); 
		seq = 0;
		req.onreadystatechange=function()
		{
			viewResponse(req);
		};   
		req.send(null);


	}

	if (command == "cutoffdate") 
	{


		var cod;
		cod=document.Leave_cutoff_details_Frm.cod.value;
		url="../../../../Leave_cutoff_details_serv?command=cutoffdate&cod="+cod;
		//alert(url);
		var req2 = getTransport();
		req2.open("GET", url, true);
		req2.onreadystatechange = function()
		{
			processResponse(req2);
		};
		req2.send(null);


	}

	if (command == "leavetype_wo") 
	{
		var txtEmployeeid;
		txtEmployeeid=document.Leave_cutoff_details_Frm.txtEmployeeid.value;


		url="../../../../Leave_cutoff_details_serv?command=leavetype_wo&txtEmployeeid="+txtEmployeeid;
		//alert(url);
		var reqq=getTransport();
		reqq.open("GET",url,true); 
		seq = 0;
		reqq.onreadystatechange=function()
		{
			if(reqq.readyState==4)
			{ 
				var obj_opti=document.getElementById("leavetypeid");
				document.getElementById("leavetypeid").length=1;
				try{
					if(reqq.status==200)
					{   
						response=reqq.responseXML.getElementsByTagName("response")[0];

						var cmd=response.getElementsByTagName("command")[0].firstChild.nodeValue;
						var flg=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(flg=="success")
						{
							//alert("my flag"+flg);
							if(cmd=="leavetype_wo")
							{
								//alert("my cmd"+cmd);
								var mylen=response.getElementsByTagName("LEAVE_TYPE_CODE").length;
								for(var k=0;k<mylen;k++)
								{
									//alert("under loop");
									try
									{
										var leave_id=response.getElementsByTagName("LEAVE_TYPE_CODE")[k].firstChild.nodeValue;
										var leave_name=response.getElementsByTagName("LEAVE_TYPE_NAME")[k].firstChild.nodeValue;


										var option = document.createElement("OPTION");
										option.text = leave_name;
										option.value = leave_id;
										try 
										{
											obj_opti.add(option);
										} catch (errorObject) 
										{
											obj_opti.add(option, null);
										}
									}
									catch(dd)
									{
										// alert(dd);
									}

								}
							}
						}


					}
				}
				catch(ee)
				{
					//alert(e);
				}
			}
		};   
		reqq.send(null);

	}
}

function viewResponse(req)
{
	if(req.readyState==4)
	{ 

		if(req.status==200)
		{   
			
			response=req.responseXML.getElementsByTagName("response")[0];
			
			stateChanged();
			statusflag=true;

		}
	}
}


function stateChanged()
{

	var tlist=document.getElementById("tlist");
	try
	{
		tlist.innerHTML="";
		// alert("ff");
		
	}
	catch(e)
	{
		tlist.innerText="";
	}
	var cc=response.getElementsByTagName("LEAVE_TYPE_NAME").length;
	for ( var i=0;i<cc;i++)
	{

		try
		{

			var LEAVE_TYPE_NAME = response.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
			
			

			var BALANCE_UPTO_LIMIT = response.getElementsByTagName("BALANCE_UPTO_LIMIT")[i].firstChild.nodeValue;
			if(BALANCE_UPTO_LIMIT=="0")
			{
				BALANCE_UPTO_LIMIT="";
			}	 

			var BALANCE_OVER_LIMIT = response.getElementsByTagName("BALANCE_OVER_LIMIT")[i].firstChild.nodeValue;
			if(BALANCE_OVER_LIMIT=="0")
			{
				BALANCE_OVER_LIMIT="";
			}	 

			var AVAILED_SOFAR = response.getElementsByTagName("AVAILED_SOFAR")[i].firstChild.nodeValue;
			if(AVAILED_SOFAR=="null")
			{
				AVAILED_SOFAR="";
			}	 

			var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
			if(REMARKS=="null")
			{
				REMARKS="";
			}	 



			var tr=document.createElement("TR");

			var td2=document.createElement("TD");
			
			var leavid=document.createTextNode(LEAVE_TYPE_NAME);
			
			//leavid.type="text";
			//leavid.name="leavetypeid";
			//leavid.id="leavetypeid";
			
			td2.appendChild(leavid);             
			tr.appendChild(td2);

			
			var td3=document.createElement("TD");
			var balanceupto=document.createTextNode(BALANCE_UPTO_LIMIT);
			//balanceupto.type="text";
			//balanceupto.name="balanceupto";
			//balanceupto.id="balanceupto";
			td3.appendChild(balanceupto);
			tr.appendChild(td3);

			var td4=document.createElement("TD");
			var balanceover=document.createTextNode(BALANCE_OVER_LIMIT);
			//balanceover.type="text";
			//balanceover.name="balanceover";
			//balanceover.id="balanceover";
			td4.appendChild(balanceover);
			tr.appendChild(td4);



			var td6=document.createElement("TD");
			var availed=document.createTextNode(AVAILED_SOFAR);
			//availed.type="text";
			//availed.name="availed";
			//availed.id="availed";
			td6.appendChild(availed);
			tr.appendChild(td6);

			var td7=document.createElement("TD");
			var remarks=document.createTextNode(REMARKS);
			//remarks.type="text";
			//remarks.name="remarks";
			//remarks.id="remarks";
			td7.appendChild(remarks);
			tr.appendChild(td7);


		

			tlist.appendChild(tr);             
			seq++;     }
		catch(e)
		{
			//alert(e);
		}


	}  


}
function callServer(command, param) 
{


	var txtOffId = document.Leave_cutoff_details_Frm.txtOffId.value;
	var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
	var leavetypeid = document.Leave_cutoff_details_Frm.leavetypeid.value;
	var cod=document.Leave_cutoff_details_Frm.cod.value;
	
	var upto = document.Leave_cutoff_details_Frm.upto.value;
	var over = document.Leave_cutoff_details_Frm.over.value;
	var noofdaysavailed = document.Leave_cutoff_details_Frm.noofdaysavailed.value;
	
	var remarks=document.Leave_cutoff_details_Frm.remarks.value;
	
    var noofdaysavd=document.Leave_cutoff_details_Frm.noofdaysavd.value;
    //alert(noofdaysavd);
    if(noofdaysavailed==0||noofdaysavailed=='')
    	noofdaysavailed=noofdaysavd;

	if (command == "Add") 
	{
		var flag = checkNull();
		if (flag)

		{

			url = "../../../../Leave_cutoff_details_serv?command=Add&txtEmployeeid=" + txtEmployeeid  + "&txtOffId=" + txtOffId
			+  "&upto="+ upto + "&over="+over+"&remarks="+remarks+"&noofdaysavailed="+noofdaysavailed+"&cod="+cod+"&leavetypeid="+leavetypeid;


			var se1e="";
			var req2 = getTransport();
			req2.open("GET", url, true);
			req2.onreadystatechange = function()
			{
				processResponse(req2);
			};
			req2.send(null);
		}

	}

	else if(command == "cutoff")
	{

		var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		url = "../../../../Leave_cutoff_details_serv?command=cutoff&txtEmployeeid=" + txtEmployeeid;

		var reqnew = getTransport();
		reqnew.open("GET", url, true);
		reqnew.onreadystatechange = function()
		{
			if (reqnew.readyState == 4) 
			{

				if (reqnew.status == 200) 
				{

					var resval = reqnew.responseXML.getElementsByTagName("response")[0];
					var res = resval.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (res == "Success") 
					{						
						var Dt = resval.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;
						document.getElementById("cod").value = Dt;
						document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
					}
					else if (res == "failure")
					{
						alert("Leave CutOff Date is Not Available in this Employee ID : " + txtEmployeeid);
						document.Leave_cutoff_details_Frm.cmdsubmit.disabled = true;
						document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
						document.Leave_cutoff_details_Frm.emp_name.value="";
						document.Leave_cutoff_details_Frm.desg_name.value="";
						document.Leave_cutoff_details_Frm.txtEmployeeid.focus();

					}
				}
			}

		};
		reqnew.send(null);
	}	


}
function processResponse(req)
{

	if(req.readyState==4)
	{ 		
		if(req.status==200)
		{  

			var baseResponse=req.responseXML.getElementsByTagName("response")[0];

			updateResponse(baseResponse);
		}
	}

}

function updateResponse(response)
{


	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;

	if(res=="success")
	{
		alert("Record inserted successfully");		
		clearAll();
		CallServer1('getexisting', 'null');
		CallServer1("leavetype_wo",'null');
	}
	else if(res=="Notadded")
	{
		clearAll();
		alert("Sorry! Failure in Loading Value");

	}
	else
	{

		alert("Process failure");
	}

}
var my_sele_leave_id=0;
function divon()
{


	var my_val=document.Leave_cutoff_details_Frm.leavetypeid.value;
	//var maxdays=document.Leave_cutoff_details_Frm.maxdays.value;
	try
	{

		var urrl="../../../../Leave_cutoff_details_serv?command=getavail&leavetypeid="+my_val;
		//alert(urrl);
		var reqnew=getTransport();
		reqnew.open("GET",urrl,true);        
		reqnew.onreadystatechange=function()
		{
			if(reqnew.readyState==4)
			{ 		
				if(reqnew.status==200)
				{  

					var baseResponse=reqnew.responseXML.getElementsByTagName("response")[0];
					var cmd=baseResponse.getElementsByTagName("command")[0].firstChild.nodeValue;
					var flg=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if(flg=="success")
					{
						//alert("flag success");
						if(cmd=="getavail")
						{

							//alert("command success");
							my_sele_leave_id=baseResponse.getElementsByTagName("LEAVE_TYPE_ID")[0].firstChild.nodeValue;
							if((document.Leave_cutoff_details_Frm.leavetypeid.value=='SL')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='CL')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SCL')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='HL')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SDL')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LADPN')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LABRN')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='COFF')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='RH')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELMC')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELPA')
									||(document.Leave_cutoff_details_Frm.leavetypeid.value=='FNEMP'))

							{

								document.getElementById('mlothertypes').style.display='block'; 
								document.getElementById('remarksdiv').style.display='block'; 
								document.getElementById('elbalance').style.display='none'; 
								document.getElementById('mtleolbreakup').style.display='none'; 
								document.getElementById('nodaysavaildiv').style.display='none';
								//document.Leave_cutoff_details_Frm.breakup.disabled = true;

								document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
								document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
								document.Leave_cutoff_details_Frm.exit.disabled = false;
								document.Leave_cutoff_details_Frm.noofdaysavail.value="";
								document.Leave_cutoff_details_Frm.upto.value="";
								document.Leave_cutoff_details_Frm.over.value="";
								document.Leave_cutoff_details_Frm.remarks.value="";

							}

							else if(document.Leave_cutoff_details_Frm.leavetypeid.value=='EL')

							{		

								document.getElementById('elbalance').style.display='block'; 
								document.getElementById('mlothertypes').style.display='none'; 
								document.getElementById('mtleolbreakup').style.display='none'; 
								document.getElementById('remarksdiv').style.display='block'; 
								document.getElementById('nodaysavaildiv').style.display='none'; 
								document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
								document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
								document.Leave_cutoff_details_Frm.exit.disabled = false;
								//document.Leave_cutoff_details_Frm.breakup.disabled = true;

							}
							else 
							{


								document.getElementById('nodaysavaildiv').style.display='block'; 
								document.getElementById('elbalance').style.display='none'; 
								document.getElementById('mlothertypes').style.display='none'; 
								document.getElementById('remarksdiv').style.display='block'; 
								document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
								document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
								document.Leave_cutoff_details_Frm.exit.disabled = false;
								// document.Leave_cutoff_details_Frm.breakup.disabled = false;


							}

						}
					}
					else
					{
						alert("failure in loading leave Type No of days");
					}


				}
			}
		};   
		reqnew.send(null);
	}
	catch(eee)
	{
		//alert(eee);
	}


}



function my_func(ff)
{


	local=document.getElementById(ff).value;
	if(parseInt(local)>parseInt(my_sele_leave_id))
	{

		alert("Your Entry is Exceed to Maximum Days Allowed");	

		if((document.Leave_cutoff_details_Frm.leavetypeid.value=='SL')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='CL')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SCL')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='HL')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SDL')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LADPN')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LABRN')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='COFF')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='RH')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELMC')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELPA')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='FNEMP'))
		{
			document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
			document.Leave_cutoff_details_Frm.noofdaysavailed.focus();		
			return false;
		}


		if((document.Leave_cutoff_details_Frm.leavetypeid.value=='EOLMC')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='MTL')
				||(document.Leave_cutoff_details_Frm.leavetypeid.value=='EOLWM'))
		{
			
			document.Leave_cutoff_details_Frm.noofdaysavd.value="";
			document.Leave_cutoff_details_Frm.noofdaysavd.focus();
			return false;

		}


	}
	return true; 
}


function callupto()
{
	if(document.Leave_cutoff_details_Frm.leavetypeid.value=='EL')
	{
		var upto=parseInt(document.Leave_cutoff_details_Frm.upto.value);
		if(upto<=224)
		{ 
			document.Leave_cutoff_details_Frm.over.disabled = true;
			document.Leave_cutoff_details_Frm.remarks.focus();
			return false;
		}
		else if(upto>=225 && upto<=240)
		{ 
			
			document.Leave_cutoff_details_Frm.over.disabled = false;
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}
		else if (upto>240)
		{
			document.Leave_cutoff_details_Frm.over.disabled=true;
			alert("Your Entry is Exceed to Maximum Days Allowed");
			document.Leave_cutoff_details_Frm.upto.value="";
			document.Leave_cutoff_details_Frm.upto.focus();
			return false;
		} 		
		
			
	}

}


function callover()
{
	if(document.Leave_cutoff_details_Frm.leavetypeid.value=='EL')
	{
		var over=parseInt(document.Leave_cutoff_details_Frm.over.value);
		if(over>15)
		{ 
			alert("Your Entry is Exceed to Maximum Days Allowed");
			document.Leave_cutoff_details_Frm.over.value="";
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}
	}

}	 

function checkNulldiv()
{


	if((document.Leave_cutoff_details_Frm.leavetypeid.value=='SL')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='CL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SCL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='HL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='SDL')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LADPN')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='LABRN')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='COFF')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='RH')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELMC')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='UELPA')
			||(document.Leave_cutoff_details_Frm.leavetypeid.value=='FNEMP'))

	{				 

		if(document.Leave_cutoff_details_Frm.noofdaysavailed.value=="")
		{
			alert("Enter the No of Days availed");
			document.Leave_cutoff_details_Frm.noofdaysavailed.focus();
			return false;
		} 
	}	

	else if(document.Leave_cutoff_details_Frm.leavetypeid.value=='EL')
	{
		if(document.Leave_cutoff_details_Frm.upto.value=="")
		{
			alert("Enter the Balance upto");
			document.Leave_cutoff_details_Frm.upto.focus();
			return false;
		}  
		if(document.Leave_cutoff_details_Frm.over.value=="")
		{
			alert("Enter the Balance over");
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}   

	}

	if(document.Leave_cutoff_details_Frm.noofdaysavd.value=="")
	{
		alert("Enter the No of Days availed");
		document.Leave_cutoff_details_Frm.noofdaysavd.focus();
		return false;
	}   


}


var checkflag=false;


function checkdt(t)
{

	if(t.value.length==0)
		return false;
	if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
	{        
		// var c=t.value.replace(/-/g,'/');
		var c=t.value;
		try{
			var f=DateFormat(t,c,event,true,'3');
		}catch(e){
			//exception  start

			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
			if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
			{

				alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
						t.value="";
						t.focus();
						return false;
					}
				}

			}

			t.value=c;
			if(err!=0)
			{
				t.value="";
				return false;
			}
			return true;


			//exception end

		}
		if( f==true)
		{
			//alert(f);
			//t.value=c.replace(/\//g,'-');
			t.value=c;
			var sc=t.value.split('/');
			var currenDay =sc[0];
			var currentMonth=sc[1];
			var currentYear=sc[2];
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());

			if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
			{

				alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
						t.value="";
						t.focus();
						return false;
					}
				}

			}

			t.value=c;

			return true;

		}
		else
		{
			if(err!=0)
			{
				t.value="";
				return false;
			}
		}

	}
	else
	{
		alert('Date format  should be (dd-mm-yyyy)');
		t.value="";
		//t.focus();
		return false
	}

}
function calins(e,t)
{
	var unicode=e.charCode? e.charCode : e.keyCode;
	//alert(unicode);
	//if(unicode !=8)

	if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
	{
		if(t.value.length==2 || t.value.length==5)
			t.value=t.value + '/';
		if (unicode<48||unicode>57 ) 
			return false; 
	}


}

function getCurrentYear()
{
	var year = new Date().getYear();
	if(year < 1900) year += 1900;
	return year;
}

function getCurrentMonth() 
{
	return new Date().getMonth() + 1;
} 

function getCurrentDay() 
{
	return new Date().getDate();
}


