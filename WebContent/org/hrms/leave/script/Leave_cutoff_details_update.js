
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
var my_sele_leave_id=0;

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



function chk_date() 
{
	var from_dt = new Date(document.leave_appl.txt1.value);
	var to_dt = new Date(document.leave_appl.txt3.value);

	if (from_dt > to_dt)
	{
		alert("To Date should not be greater than From Date");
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
                       
                        document.getElementById("emp_name").value = responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                        
                        callServer('cutoffupdate','null');
						callServer('Get', 'null');

                   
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
	   // document.Leave_cutoff_details_Frm.emp_name.value="";
	    //document.Leave_cutoff_details_Frm.desg_name.value="";
	    //document.Leave_cutoff_details_Frm.cod.value="";
	    
	    document.getElementById("leave_type").value="";
	    
	    document.Leave_cutoff_details_Frm.upto.value="";
	    document.Leave_cutoff_details_Frm.over.value="";
	    document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
	    document.Leave_cutoff_details_Frm.remarks.value="";
	    document.Leave_cutoff_details_Frm.noofdaysavd.value="";
	    	    
	    document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;
	    
	    document.getElementById('mlothertypes').style.display='none';
	    document.getElementById('nodaysavaildiv').style.display='none';
	    document.getElementById('elbalance').style.display='none';
	    document.getElementById('remarksdiv').style.display='block';
}

function clearAll1()
{
	document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
	document.Leave_cutoff_details_Frm.emp_name.value="";
	document.Leave_cutoff_details_Frm.desg_name.value="";
	document.Leave_cutoff_details_Frm.cod.value="";

	document.getElementById("leave_type").options[0].selected='--Select--';
	document.getElementById("leave_type").length=1;
	document.Leave_cutoff_details_Frm.upto.value="";
	document.Leave_cutoff_details_Frm.over.value="";
	document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
	document.Leave_cutoff_details_Frm.remarks.value="";
	document.Leave_cutoff_details_Frm.noofdaysavd.value="";


	document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;

	document.getElementById('mlothertypes').style.display='none';
	document.getElementById('elbalance').style.display='none';
	document.getElementById('nodaysavaildiv').style.display='none';
	document.getElementById('remarksdiv').style.display='block';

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
	if(document.Leave_cutoff_details_Frm.leave_type.selectedIndex==0)
	{
		alert("Select the Leave type");
		return false;
	} 

	/*if((document.Leave_cutoff_details_Frm.leavetypeid.value=='SL')||(document.Leave_cutoff_details_Frm.leavetypeid.value=='CL')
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
		if(document.Leave_cutoff_details_Frm.over.value=="")
		{
			alert("Enter the Balance over");
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}   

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

	}*/

	return true;
}
var newlen=0;
function my_func(ff)
{

	var max_len=0;
	local=document.getElementById(ff).value;
	var my_val=document.Leave_cutoff_details_Frm.leave_type.value;

	try
	{

		var urrl="../../../../Leave_cutoff_details_serv?command=getavail&leavetypeid="+my_val;
	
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
						if(cmd=="getavail")
						{
 						    max_len=baseResponse.getElementsByTagName("LEAVE_TYPE_ID")[0].firstChild.nodeValue;					
							newlen=max_len;		
							
							if(parseInt(local)>parseInt(newlen))	
								
							{
							
								alert("Your Entry is Exceed to Maximum Days Allowed");	

								if((document.Leave_cutoff_details_Frm.leave_type.value=='SL')||(document.Leave_cutoff_details_Frm.leave_type.value=='CL')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='SCL')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='HL')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='SDL')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='LADPN')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='LABRN')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='COFF')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='RH')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='UELMC')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='UELPA')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='FNEMP'))
								{
									
									document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
									document.Leave_cutoff_details_Frm.noofdaysavailed.focus();		
									return false;
								}


								if((document.Leave_cutoff_details_Frm.leave_type.value=='EOLMC')||(document.Leave_cutoff_details_Frm.leave_type.value=='MTL')
										||(document.Leave_cutoff_details_Frm.leave_type.value=='EOLWM'))
								{
									
									document.Leave_cutoff_details_Frm.noofdaysavd.value="";
									document.Leave_cutoff_details_Frm.noofdaysavd.focus();
									return false;
								}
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

	
	return true; 
}

function callupto()
{
	
	var sele_id=document.getElementById("leave_type").value;
	if(sele_id=='EL')
	{
		var upto=parseInt(document.Leave_cutoff_details_Frm.upto.value);

		if(upto<=224 )
		{ 
		
			document.Leave_cutoff_details_Frm.over.disabled =true;			
			document.Leave_cutoff_details_Frm.over.value="";
			return false;
		}
		
		if(upto>=225 && upto<=240)
		{ 
		
		    document.Leave_cutoff_details_Frm.over.disabled =false;	    
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}
		if(upto>240)
		{
			
			alert("Your Entry is Exceed to Maximum Days Allowed");	
			
			document.Leave_cutoff_details_Frm.over.disabled =true;			
			document.Leave_cutoff_details_Frm.over.value="";
			document.Leave_cutoff_details_Frm.upto.value="";
			document.Leave_cutoff_details_Frm.upto.focus();
		} 		
			
	}

}
function callover()
{
	
	var sele_id=document.getElementById("leave_type").value;
	if(sele_id=='EL')
	{
		var over=parseInt(document.Leave_cutoff_details_Frm.over.value);
		if(over>15)
		{ 
			alert("Your Entry is Exceed to Maximum Days Allowed");
			document.Leave_cutoff_details_Frm.over.focus();
			return false;
		}
	}

}

function callServer(command, param) 

{

//alert("command is"+command);
	try
	{

		var txtOffId = document.Leave_cutoff_details_Frm.txtOffId.value;
		var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		var leavetypeid = document.Leave_cutoff_details_Frm.leave_type.value;

        //var cod=document.Leave_cutoff_details_Frm.cod.value;
       // var noofdaysavail=document.Leave_cutoff_details_Frm.noofdaysavail.value;

		var upto = document.Leave_cutoff_details_Frm.upto.value;
		var over = document.Leave_cutoff_details_Frm.over.value;
		var noofdaysavailed = document.Leave_cutoff_details_Frm.noofdaysavailed.value;
		
        // if(noofdaysavailed=="")
	      //  noofdaysavailed=0;    
		var remarks=document.Leave_cutoff_details_Frm.remarks.value;

	    var noofdaysavd=document.Leave_cutoff_details_Frm.noofdaysavd.value;
	    //alert(noofdaysavd);
	    if(noofdaysavailed==0||noofdaysavailed=='')
	    noofdaysavailed=noofdaysavd;

	}
	catch(err)
	{

	}
	if (command == "Update") 
	{

		var flag = checkNull();
		if (flag)
		      
		{
          
			url = "../../../../Leave_cutoff_details_serv?command=Update&txtEmployeeid=" + txtEmployeeid  + "&txtOffId=" + txtOffId
			+  "&upto="+ upto + "&over="+over+"&remarks="+remarks+"&noofdaysavailed="+noofdaysavailed+"&leavetypeid="+leavetypeid;
		 
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() 
		{
			processResponse(req);
		};
		req.send(null);
		
		}       
	}
	else if (command == "Delete") 
	{
		

			url = "../../../../Leave_cutoff_details_serv?command=Delete&txtEmployeeid="
				+ txtEmployeeid + "&leavetypeid=" + leavetypeid ;
    //alert("url="+url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() 
			{
				processResponse(req);
			};
			req.send(null);
		

	}
	
	
	else if (command == "Get") 
	{
		

		var emp_ids=document.getElementById("txtEmployeeid").value;
		if(emp_ids!="")
		{
			
			document.getElementById("leave_type").length=1;
			var obj=document.getElementById("leave_type");
			url = "../../../../Leave_cutoff_details_serv?command=Get&emp_id=" + emp_ids;
			
			var req = getTransport();
			//req.open("GET", url, true);
			req.onreadystatechange = function() 
			{
				if (req.readyState == 4) 
				{
					if (req.status == 200) 
					{

						
						var baseResponse = req.responseXML.getElementsByTagName("response")[0];
						var cmd=baseResponse.getElementsByTagName("command")[0].firstChild.nodeValue;
						var flg=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
						if(flg=="success")
						{
							if(cmd=="Get")
							{
								var ln=baseResponse.getElementsByTagName("LEAVE_TYPE_ID").length;
								
								for (i = 0; i <ln; i++) 
								{

									var ids=baseResponse.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
									var disp=baseResponse.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
									var option = document.createElement("OPTION");
									option.text = disp;
									option.value = ids;
									try 
									{
										obj.add(option);
									} 
									catch (errorObject) 
									{
										obj.add(option, null);
									}

								}
							}
						}
						else if(flg=="failure")
						{
							alert("failure in Loading Values");
						}


					}
				}
			};
			req.open("GET", url, true);
			req.send(null);
		}
	}
		
	else if(command == "cutoffupdate")
	{

		var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		url = "../../../../Leave_cutoff_details_serv?command=cutoffupdate&txtEmployeeid=" + txtEmployeeid;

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
						document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;
					}
					else if (res == "failure")
					{
						alert("Leave CutOff Date is Not Available in this Employee ID : " + txtEmployeeid);
						document.Leave_cutoff_details_Frm.cmdUpdate.disabled = true;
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
	
	
	else if (command == "loaddata") 
		{
			
			var sele_id=document.getElementById("leave_type").value;
			var emp_id=document.getElementById("txtEmployeeid").value;
			if((sele_id!="") && (emp_id!=""))
			{
				
				url = "../../../../Leave_cutoff_details_serv?command=loaddata&emp_id=" + emp_id+"&sele_id="+sele_id;
				//alert(url);
				var req_new = getTransport();
				//req_new.open("GET", url, true);
				//var obj=document.getElementById("leave_type");
				req_new.onreadystatechange = function() 
				{
					if (req_new.readyState == 4) 
					{
						if (req_new.status == 200)
						{

							// alert(req.responseText);
							var baseResponse = req_new.responseXML.getElementsByTagName("response")[0];
							var cmd=baseResponse.getElementsByTagName("command")[0].firstChild.nodeValue;
							var flg=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
							if(flg=="success")
							{
								if(cmd=="loaddata")
								{
									
									if((sele_id=='SL')||(sele_id=='CL')||(sele_id=='SCL')||(sele_id=='HL')
									   ||(sele_id=='SDL')||(sele_id=='LADPN')||(sele_id=='LABRN')||(sele_id=='COFF')||(sele_id=='RH')||(sele_id=='UELMC')||(sele_id=='UELPA')||(sele_id=='FNEMP'))
									{
										
										var AVAILED_SOFAR=baseResponse.getElementsByTagName("AVAILED_SOFAR")[0].firstChild.nodeValue;
										
										var REMARKS=baseResponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
										/*REMARKS=REMARKS.trim();
										if(REMARKS=="null" || REMARKS==null)
										{
											REMARKS='';
										}*/
										if(REMARKS=="null")
										{
											REMARKS="";
										}	
										document.getElementById("remarks").value=REMARKS;
										
										document.getElementById("noofdaysavailed").value=AVAILED_SOFAR;
										
										 document.getElementById('mlothertypes').style.display='block'; 
										 document.getElementById('remarksdiv').style.display='block'; 
										 document.getElementById('elbalance').style.display='none'; 
										 document.getElementById('nodaysavaildiv').style.display='none';
										
										 
										 document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;
										 document.Leave_cutoff_details_Frm.cmdDelete.disabled = false;
										 document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
										 document.Leave_cutoff_details_Frm.exit.disabled = false;
									
										 
						
										
									}
									
									else if((sele_id=='EL'))										
									{
										
									
									
										var BALANCE_UPTO=baseResponse.getElementsByTagName("BALANCE_UPTO_LIMIT")[0].firstChild.nodeValue;
										
										var REMARKS=baseResponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
										if(REMARKS=="null")
										{
											REMARKS="";
										}	 
										var BALANCE_OVER=baseResponse.getElementsByTagName("BALANCE_OVER_LIMIT")[0].firstChild.nodeValue;
									
										
									
										 document.getElementById("remarks").value=REMARKS;		
										 document.getElementById("upto").value=BALANCE_UPTO;
										 if(BALANCE_OVER=="0")
									     {
											
											document.Leave_cutoff_details_Frm.over.disabled = true;
											document.Leave_cutoff_details_Frm.over.value="";
										 }	
										 else
											  document.getElementById("over").value=BALANCE_OVER;
										
																		 
										 document.getElementById('elbalance').style.display='block'; 
										 document.getElementById('mlothertypes').style.display='none';				 
										 document.getElementById('remarksdiv').style.display='block'; 
										 document.getElementById('nodaysavaildiv').style.display='none';
										 document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;
										 document.Leave_cutoff_details_Frm.cmdDelete.disabled = false;
										 document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
										 document.Leave_cutoff_details_Frm.exit.disabled = false;
										
									}
									else 
									{
										try
										{
											
									   
										 var AVAILED_SOFAR=baseResponse.getElementsByTagName("AVAILED_SOFAR")[0].firstChild.nodeValue;
										 var REMARKS=baseResponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
										 if(REMARKS=="null")
											{
												REMARKS="";
											}	 
										 
										 document.getElementById('noofdaysavd').value=AVAILED_SOFAR;
										 document.getElementById("remarks").value=REMARKS;
										 
										 document.getElementById('elbalance').style.display='none'; 
										 document.getElementById('mlothertypes').style.display='none'; 
										 document.getElementById('remarksdiv').style.display='block'; 
										 document.getElementById('nodaysavaildiv').style.display='block';
										 document.Leave_cutoff_details_Frm.cmdUpdate.disabled = false;
										 document.Leave_cutoff_details_Frm.cmdDelete.disabled = false;
										 document.Leave_cutoff_details_Frm.CmdClear.disabled = false;
										 document.Leave_cutoff_details_Frm.exit.disabled = false;
															 
										}
										catch(e)
										{
											alert(e);
										}

									}

								}
								}
							}
							else if(flg=="failure")
							{
								alert("failure in Loading Values");
							}


						}
					};
					req_new.open("GET", url, true);
					req_new.send(null);
				}
				
			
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
var checkflag=false;
function updateResponse(response) 
{

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	//alert("res="+res);
	 //alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") 
	{

		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") 
		{
			alert("Record Updated Successfully");
			clearAll();	
			callServer('Get', 'null');
			
			return;
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "existing")
		{
			alert("Leave Type Code Already Exist");
			document.Leave_cutoff_details_Frm.txtEmployeeid.value = "";
			document.Leave_cutoff_details_Frm.txtEmployeeid.focus();
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") 
		{
			alert("Record Deleted Successfully");
			clearAll();	
			callServer('Get', 'null');
			return;
		} 
		else if (res == "Notadded") 
		{

			alert("Data already added");

			clearAll();
			return;

		}

	} 
	else 
	{

		alert("Process failure");
	}

}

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


