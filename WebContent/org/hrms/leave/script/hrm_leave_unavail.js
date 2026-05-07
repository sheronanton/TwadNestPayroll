var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
var winemp1 = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;

var  off_id="";
var txtid1;
var txtid2;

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
var winjob;

function jobpopup(s1,s2) {
	
	
	txtid1=s1;
	txtid2=s2;
	if (winjob && winjob.open && !winjob.closed) {
		winjob.resizeTo(500, 500);
		winjob.moveTo(250, 250);
		winjob.focus();
		return;
	} else {
		winjob = null;
	}

	winjob = window.open(
			"../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp",
			"JobSearch",
			"status=1,height=500,width=500,resizable=YES, scrollbars=yes");
	winjob.moveTo(250, 250);
	winjob.focus();

}
var off_id="";

function doParentJob(jobid, deptid) {
	document.leave_unavail.dept_id.value = deptid;
	
	document.getElementById(txtid1).value=jobid;
//	alert("jobid   "+jobid);
	//document.leave_unavail.txtOffice_Id.value = jobid;
	
	
	loadOffice(jobid);
	return true;
}



function loadOffice(id) {
	
	//alert("in loadoffice id  "+id);
	
	if (id == "" || id == null) {
		alert("Enter or (Select An Office..Then Click choose..)");
		document.leave_unavail.txtOffice_Id.focus();
		
	} else {
		
		
		//startwaiting(document.leave_unavail);
		var dept_id = document.leave_unavail.dept_id.value;
		
		if (dept_id == "")
			dept_id = "TWAD";
		if (dept_id != "TWAD") {
			var url = "../../../../ServletLoadOfficeDetails.con?command=OtherOffice&ID="
					+ id + "&DeptId=" + dept_id;
		} else {
			var url = "../../../../ServletLoadOfficeDetails.con?command=TwadOffice&ID="
					+ id;
		}
		
		var req = getTransport();
		
		//alert(" url  "+url);
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			LoadOfficeDetails(req);
		};
		req.send(null);
	}
}

function LoadOfficeDetails(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			
			//alert("status ok");
			//stopwaiting(document.leave_unavail);
			var response = req.responseXML.getElementsByTagName("response")[0];
			var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (flag == "success") {
				
				//alert("in office name loading");
				var off_name = response.getElementsByTagName("name")[0];
				
				//alert("off_name  "+off_name);
				/*
				 * var
				 * level=response.getElementsByTagName("level")[0].firstChild.nodeValue;
				 * var
				 * type=response.getElementsByTagName("type")[0].firstChild.nodeValue;
				 * var
				 * add=response.getElementsByTagName("address")[0].firstChild.nodeValue;
				 * var
				 * address1=response.getElementsByTagName("address1")[0].firstChild.nodeValue;
				 * var
				 * address2=response.getElementsByTagName("address2")[0].firstChild.nodeValue;
				 * var
				 * city=response.getElementsByTagName("address")[0].firstChild.nodeValue;
				 * var
				 * district=response.getElementsByTagName("district")[0].firstChild.nodeValue;
				 * var
				 * pincode=response.getElementsByTagName("pincode")[0].firstChild.nodeValue;
				 */

				document.getElementById(txtid2).value = off_name.firstChild.nodeValue;

				// alert(level);
				/*
				 * if(level=="H.O.") { alert("As this Office controls some other
				 * offices,so this Office cannot be Attached");
				 * document.Hrm_TransJoinForm.txtOffice_Id.value="";
				 * document.Hrm_TransJoinForm.txtOfficeName.value="";
				 * document.Hrm_TransJoinForm.txtOfficeType.value="";
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeId.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeName.value="";
				 * document.Hrm_TransJoinForm.txtExistOfficeAddress.value="";
				 * document.Hrm_TransJoinForm.txtOffice_Id.focus(); } else {
				 * document.Hrm_TransJoinForm.txtOfficeName.value=name.firstChild.nodeValue;
				 * if(level=="Division" || level=="Sub-Division")
				 * document.Hrm_TransJoinForm.txtOfficeType.value=type; else
				 * document.Hrm_TransJoinForm.txtOfficeType.value="Office level : " +
				 * level;
				 * 
				 * if(address1!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=address1+"\n"; }
				 * else {
				 * //document.Hrm_TransJoinForm.txtOfficeAddress.value=""; }
				 * if(address2!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+address2+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(city!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+city+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(district!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+district+"\n"; }
				 * else { //
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+"\n"+""; }
				 * if(pincode!=0) { if(pincode!="null") {
				 * document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value+pincode; } }
				 * else {
				 * //document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value; }
				 */

				// document.Hrm_TransJoinForm.txtOfficeAddress.value=document.Hrm_TransJoinForm.txtOfficeAddress.value;
				// document.Hrm_TransJoinForm.txtAttachedOfficeID.focus();
				// OfficeLevel();
			}
		} else {
			var mess = response.getElementsByTagName("message")[0].firstChild.nodeValue;
			alert("Error Occured : \n" + mess);
			document.leave_unavail.txtOfficeName.value = "";
		}
	}
}




////////////////////////////////////////////////////////////////////////



function numbersonly1(e, t) {

	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;

	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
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

    winemp = window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250, 250);
    winemp.focus();

}

function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
	met();
	//callServer('Get', 'null');

}

function met() {

    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("eid").value;   
    var offid = document.getElementById("offid").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function() {
            if (xmlhttp.readyState == 4) {
                if (xmlhttp.status == 200) {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) ){
                       
                        document.getElementById("ename").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("edesg").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                        //alert("loading");
                       // callServer('cutoff', 'null');
                    }
                    else if(flag == "not_sr"){
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN")){
                           
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("This Employee Retired!");
                        }else
                        {
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

}





function clearAll() {
	
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
	
	document.getElementById('slno').value = "";
	document.getElementById('tod').value = "";
	document.getElementById('ton').value = "";
	
	document.getElementById('ron').value = "";
	document.getElementById('rod').value = "";
	document.getElementById('jd').value = "";
	
	document.getElementById('txtOffice_Id1').value = "";
	document.getElementById('app_name').value = "";
	document.getElementById('app_desg').value = "";
	

	document.getElementById('ejt').value = "";
	document.getElementById('ajt').value = "";
	document.getElementById('ujt').value = "";
	document.getElementById('txtOffice_Id').value = "";
	
	document.getElementById('txtOfficeName').value = "";
	document.getElementById('txtOfficeName1').value = "";

}

function checkNull() {

	if (document.leave_unavail.eid.value == "") {
		alert("Enter  Employee Id ");

		return false;
	}
	
	if (document.leave_unavail.ton.value == "") {
		alert("Enter  Transfer Order No ");

		return false;
	}
	if (document.leave_unavail.tod.value == "") {
		alert("Enter  Transfer Order Date ");

		return false;
	}

	if (document.leave_unavail.ron.value=="") {
		alert("Enter Relieval Order No");

		return false;
	}

	if (document.leave_unavail.rod.value == "") {
		alert("Enter The Relieval order Date");

		return false;
	}

	

	if (document.leave_unavail.txtOffice_Id.value == "") {
		alert("Enter Office Id from which you have transferred");

		return false;
	}

	if (document.leave_unavail.txtOffice_Id1.value == "") {
		alert("Enter Joining Office Id ");

		return false;
	}

	if (document.leave_unavail.jd.value == "") {
		alert("Enter The Joining Date ");

		return false;
	}

	if (document.leave_unavail.ejt.value == "") {
		alert("Enter the Eligible Joining Time (In Days)");

		return false;
	}
	
	
	if (document.leave_unavail.txtOffice_Id1.value == "") {
		alert("Enter the Joining Office Id");

		return false;
	}
	

	
	if (document.leave_unavail.ajt.value == "") {
		alert("Enter the Availed Joining Time (In Days)");

		return false;
	}
	if (document.leave_unavail.app_name.value == "") {
		alert("Enter The Recommend Officer name");

		return false;
	}
	if (document.leave_unavail.app_desg.value == "") {
		alert("Enter The Recommend Officer Designation");

		return false;
	}

	return true;
}

function callServer(command, param) {

	var offid1 = document.leave_unavail.offid.value;
	var eid1 = document.leave_unavail.eid.value;
	var slno = document.leave_unavail.slno.value;
	var ton = document.leave_unavail.ton.value;
	var tod = document.leave_unavail.tod.value;
	var ron = document.leave_unavail.ron.value;
	var rod = document.leave_unavail.rod.value;
	var txtOffice_Id = document.leave_unavail.txtOffice_Id.value;
	var txtOffice_Id1 = document.leave_unavail.txtOffice_Id1.value;
	var jd = document.leave_unavail.jd.value;
	var ejt = document.leave_unavail.ejt.value;
	var ajt = document.leave_unavail.ajt.value;
	var ujt = document.leave_unavail.ujt.value;
	var app_name = document.leave_unavail.app_name.value;
	var app_desg = document.leave_unavail.app_desg.value;

	if (command == "Add") {
		var flag = checkNull();
		if (flag) {

			url = "../../../../hrm_leave_unavail?command=Add" + "&eid1=" + eid1
					+ "&offid1=" + offid1 + "&slno=" + slno
					+ "&ton=" + ton + "&tod=" + tod
					+ "&ron=" + ron + "&rod=" + rod
					+ "&txtOffice_Id1=" + txtOffice_Id1 + "&jd=" + jd + "&ejt=" + ejt
					+ "&ajt=" + ajt + "&ujt=" + ujt + "&app_name=" + app_name
					+ "&app_desg=" + app_desg + "&txtOffice_Id=" + txtOffice_Id ;
					
					
			//alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}

	else if (command == "Check") {
		var flag = document.leave_unavail.txtOffice_Id.value;
		if (flag.length > 0) {
			url = "../../../../hrm_leave_unavail?command=check&txtOffice_Id=" + txtOffice_Id;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}	

	

	else if (command == "Check1") {
		var flag = document.leave_unavail.txtOffice_Id1.value;
		if (flag.length > 0) {
			url = "../../../../hrm_leave_unavail?command=check1&txtOffice_Id=" + txtOffice_Id1;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}


	else if (command == "Get_off_id") {
		
		
		//var slno = document.getElementById('slno').value;
		//var ron = document.getElementById('ron').value;
		//var ton = document.getElementById('ton').value;
		var off_id = document.getElementById('txtOffice_Id').value;
		//var off_id1 = document.getElementById('txtOffice_Id1').value;

		url = "../../../../hrm_leave_unavail_updations?command=Get_off_id&off_id="
				+ off_id ;
		
		var req = getTransport();
		req.onreadystatechange = function() {
			if (req.readyState == 4) {
				if (req.status == 200) {

					
					var baseResponse = req.responseXML
							.getElementsByTagName("response")[0];

					var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						var name=baseResponse
						.getElementsByTagName("off_name")[0].firstChild.nodeValue;
						
						document.leave_unavail.txtOfficeName.value = baseResponse
								.getElementsByTagName("off_name")[0].firstChild.nodeValue;
						
					}
				}
			}
		};

		req.open("GET", url, true);
		req.send(null);
	}
	
	
else if (command == "Get_off_id1") {
		
		
		//var slno = document.getElementById('slno').value;
		//var ron = document.getElementById('ron').value;
		//var ton = document.getElementById('ton').value;
		var off_id = document.getElementById('txtOffice_Id1').value;
		//var off_id1 = document.getElementById('txtOffice_Id1').value;

		url = "../../../../hrm_leave_unavail_updations?command=Get_off_id&off_id="
				+ off_id ;
		

		var req = getTransport();
		req.onreadystatechange = function() {
			if (req.readyState == 4) {
				if (req.status == 200) {

					//alert(req.responseText);
					var baseResponse = req.responseXML
							.getElementsByTagName("response")[0];

					var res = baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						var name=baseResponse
						.getElementsByTagName("off_name")[0].firstChild.nodeValue;
						
						document.leave_unavail.txtOfficeName1.value = baseResponse
								.getElementsByTagName("off_name")[0].firstChild.nodeValue;
						
					}
				}
			}
		};

		req.open("GET", url, true);
		req.send(null);
	}
	
	else if (command == "Chk") {
		
		var flag = document.leave_unavail.eid.value;
		if (flag.length > 0) {
			url = "../../../../hrm_leave_unavail?command=Chk&eid1=" + eid1;
			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}
}

function Exit() {
	self.close();
}

function processResponse(req) {

	if (req.readyState == 4) {

		if (req.status == 200) {

			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

	if (res == "success") {

		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");

			clearAll();

			return;
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "existing") {
			alert("Already Leave has been availed for this Employee Id");
			clearAll();
		//	//document.leave_unavail.eid.value = "";
		//	document.leave_unavail.ename.value = "";
		//	document.leave_unavail.edesg.value = "";
			
		} 
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notexisting") {
			alert("The given office Id do not Exist");
			document.leave_unavail.txtOffice_Id.value="";
			document.leave_unavail.txtOffice_Id.focus();
		}
		
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Notexisting_1") {
			alert("The given office Id do not Exist");
			document.leave_unavail.txtOffice_Id1.value="";
			document.leave_unavail.txtOffice_Id1.focus();
		}

		 else if (res == "Notadded") {

			alert("Data already added");

			clearAll();
			return;

		}

	} else {

		alert("Process failure");
	}

}
function check_date()
{

    var tod1=new Date(document.leave_unavail.tod.value);
    var rod1=new Date(document.leave_unavail.rod.value);
    var jd1=new Date(document.leave_unavail.jd.value);
    if(jd1<rod1)
    {
    	   	
           
                alert(" Joinig Date Should be Greater than or equal to  Relieval Date ");
                document.leave_unavail.jd.value="";
              
            }
    
}
function grt()
{

var ejt1=parseInt(document.leave_unavail.ejt.value);
var ajt1=parseInt(document.leave_unavail.ajt.value);


if(ajt1>ejt1)
{
	alert("Availed Joining Time showed be less than or equal to  Eligible Joining Time");
	//document.leave_unavail.ujt.value=document.leave_unavail.ujt_hd.value;
	document.leave_unavail.ajt.value="";
document.leave_unavail.ujt.value="";
	
}

}

function validate(isField) {

	splitDate = isField.value.split("/");
	if (splitDate[2] && splitDate[2].length == 2) {
		splitDate[2] = "20" + splitDate[2];
	}
	refDate = new Date(splitDate[1] + "/" + splitDate[0] + "/" + splitDate[2]);
	if (splitDate[1] < 1 || splitDate[1] > 12
			|| refDate.getDate() != splitDate[0] || splitDate[2].length != 4
			|| (!/^20/.test(splitDate[2]))) {
		alert("Please Enter A Valid Date");
		isField.value = "";
		isField.focus();
	}
	check_date();
	
}

function check_date()
{

    var jd=new Date(document.leave_unavail.jd.value);
    var tod=new Date(document.leave_unavail.tod.value);
    var rod=new Date(document.leave_unavail.rod.value);
    if(jd>tod)
    {
        if(rod<jd)
        {
            if(rod>tod)
            {
          
                return true;
            }
            else
            {
                alert("Relieval Order Date should be greater than  transfer order date ");
                document.leave_unavail.rod.value="";
                return false;
            }
           
        }
        else
        {
            alert("Relieval Order Date should be less than  joining  date ");
            document.leave_unavail.rod.value="";
            document.leave_unavail.jd.value="";
            return false;
        }
       
    }
    else
    {
        alert("Joining Date should be greater than  transfer order date");
        return false;
    }

 //  return true;    
   
}
function calins(e,t)
{
	//alert(e.keyCode);
	var unicode =e;
	//alert(unicode);
	//if(unicode !=8)
//	try{
//		 unicode=e.charCode;
//	}catch(s)
//	{
//		unicode=e.keyCode;
//	}

	if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
	{
		if(t.value.length==2 || t.value.length==5)
			t.value=t.value + '/';
		if (unicode<48||unicode>57 ) 
			return false; 
	}


}