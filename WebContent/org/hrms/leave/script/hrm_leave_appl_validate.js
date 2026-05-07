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
var strr="";
var leave_type_ext= new Array();
var leave_type_frm_dt= new Array();
var leave_type_no_of= new Array();
var leave_type_to_dt= new Array();
var leave_sess_frm_dt= new Array();
var leave_sess_to_dt= new Array();
var already_load=new Array();
var leave_value=new Array();
var edited_value=new Array();
var edited_done="";
var for_checking="";
var browserName=navigator.appName; 
var brow="";

if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}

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



function leaveBalpopup() {

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}

	winemp = window.open(
			"../../../../org/hrms/leave/jsp/view_leave_balance_details_indivigual.jsp",
			"View",
	"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}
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

	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
	"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}

function servicepopupSR() {

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}

	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
	"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}


function doParentEmp(emp, name, designation) {
	// alert(designation +" in doParentEmp");
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	// document.getElementById("edesg").value = designation;
	// alert(designation);
	callServer('Get', 'null');

}

function doParentLoanID(laid, leave_id, off_deput, eid, name) {
	document.getElementById("laid").value = laid;
	document.getElementById("eid").value = eid;
	document.getElementById("ename").value = name;
	// document.getElementById("edesg").value = designation;
	document.getElementById("off_deput").value = off_deput;
	document.getElementById("leave_id").value = leave_id;

	// alert(designation);
	callServer('cutoff', 'null');

	callServer('Get', 'null');
}
function met() {

	// alert("inside met");

	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn = document.getElementById("eid").value;
	var offid = document.getElementById("offid").value;
	if (empn == "") {
	} else {
		var urlhh = "../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="
			+ empn;

		xmlhttp.onreadystatechange = function() {
			if (xmlhttp.readyState == 4) {
				if (xmlhttp.status == 200) {
					//alert(xmlhttp.responseText);
					var responsee = xmlhttp.responseXML
					.getElementsByTagName("response")[0];

					var flag = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (flag == "failure") {
						document.getElementById('eid').value = "";
						document.getElementById('ename').value = "";
						// document.getElementById('edesg').value = "";

						alert("Sorry! Employee ID Not Found");

					} else if (flag == "Success") {

						if (document.getElementById("offid").value == responsee
								.getElementsByTagName("Office_Id")[0].firstChild.nodeValue) {
							document.getElementById("ename").value = responsee
							.getElementsByTagName("empn")[0].firstChild.nodeValue;
							// document.getElementById("edesg").value =
							// responsee
							// .getElementsByTagName("Designation")[0].firstChild.nodeValue;
						} else {
							alert("Employee ID not belongs to this Office.");
							document.getElementById('eid').value = "";
							document.getElementById('ename').value = "";
							// document.getElementById('edesg').value = "";

						}

					}
				}
			}

		};
		xmlhttp.open("GET", urlhh, true);
		xmlhttp.send(null);
	}

	callServer('Get', 'null');

}



function showyear() {

	var date_value = document.leave_appl.appldate.value;
	var dateParts = date_value.split("/");

	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);

	return selectedYear;
}

function checkNull() {



	if (document.leave_appl.department.selectedIndex == 0) {
		alert("Select The Leave Application Id ");

		return false;
	}
	if (document.leave_appl.off_deput.selectedIndex == 0) {
		alert("Select The Leave Type");

		return false;
	}

	if (document.leave_appl.appldate.value == "") {
		alert("Select The Date ");

		return false;
	}


	if (document.leave_appl.txt1.value == "") {
		alert("Enter from date");

		return false;
	}

	if (document.leave_appl.txt2.value == ""
		|| document.leave_appl.txt2.value == 0) {
		alert("Enter No of Days ");

		return false;
	}



	if (document.leave_appl.leave_purp.selectedIndex == 0) {
		alert("Select the  Purpose for which Leave is Taken");

		return false;
	}



	return true;

}


function callServer(command, param) {



	var offid1 = document.leave_appl.offid.value;
	var eid1 = document.leave_appl.eid.value;
	var off_deput = document.leave_appl.off_deput.value;
	var leave_id = document.leave_appl.leave_id.value;
	var department=document.leave_appl.department.value;
	// var leave_purp = document.leave_appl.leave_purp.value;

	var days_prf = document.leave_appl.days_prf.value;

	var days_suff = document.leave_appl.days_suff.value;
	if (days_prf == "") {
		days_prf = 0;
	}
	if (days_suff == "") {
		days_suff = 0;
	}
	var add1 = document.leave_appl.add1.value;
	var add2 = document.leave_appl.add2.value;

	var add3 = document.leave_appl.add3.value;
	var appldate = document.leave_appl.appldate.value;

//	var l_type = document.leave_appl.l_type.value;

	var frm_sess = document.leave_appl.frm_sess.value;
	var to_sess = document.leave_appl.to_sess.value;

	var txt1 = document.leave_appl.txt1.value;
	var txt2 = document.leave_appl.txt2.value;
	var txt3 = document.leave_appl.txt3.value;

	var txt4 = document.leave_appl.txt4.value;

	var phno = document.leave_appl.phno.value;

	var cert = "";
	for ( var i = 0; i < document.leave_appl.cert.length; i++) {
		if (document.leave_appl.cert[i].checked == true) {
			cert = document.leave_appl.cert[i].value;
		}
	}

	if (add2 == "null")
		add2 = "";

	if (add3 == "null")
		add3 = "";

	var leave_purp = "";
	var may_purpose = document.leave_appl.leave_purp.value;

	if (may_purpose != "OTH") {
		leave_purp = document.leave_appl.leave_purp.value;
	} else {

		leave_purp = document.leave_appl.purpose_other.value;
	}

	if (command == "Update") {
		// alert("Update");
		if(!checkNull())
		{
			return false;
		}
		var val=date_val();
		// alert(val);
		if(val==false)
		{

			return false;
		}
		// var flag = checkNull();
		// if (flag) {

		url = "../../../../hrm_leave_appl_updations?command=Update"
			+ "&eid1="
			+ eid1
			+ "&offid1="
			+ offid1
			+ "&leave_id="
			+ leave_id
			+ "&leave_purp="
			+ leave_purp
			+ "&may_purpose="
			+ may_purpose
			+ "&days_prf="
			+ days_prf
			+ "&days_suff="
			+ days_suff
			+ "&appldate="
			+ appldate
			+ "&add1="
			+ add1
			+ "&add2="
			+ add2
			+ "&add3="
			+ add3
			+ "&cert="
			+ cert







			+ "&phno=" + phno;

		// alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}

	// }

	else if (command == "Delete") {
		var flag = checkNull();
		if (flag) {

			url = "../../../../hrm_leave_appl_updations?command=Delete"
				+ "&leave_id=" + leave_id + "&off_deput=" + off_deput
				+ "&department=" + department;

			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}

	}




	else if (command == "total_days") {


		url = "../../../../hrm_leave_appl_updations?command=total_days"
			+ "&off_deput=" + off_deput
			+ "&txt2=" + txt2;
//		alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);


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

		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			clearAll();

			// callServer('Get', 'null');

			return;
		}


		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "total_days") {
			alert("The No.Of Days  exceeds the Maximum limit given for this Leave Type ");
			document.leave_appl.txt2.value="";
			document.leave_appl.txt3.value ="";

			callServer('Get', 'null');



			return;
		} 


		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "db_verify") {
			alert("Already You  have applied leave in this Date ");
			document.leave_appl.txt1.value="";
			callServer('Get', 'null');




			return;
		} 

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "db_verify_valid") {

			document.leave_appl.txt2.value="";
			document.leave_appl.txt3.value="";
			// callServer('Get', 'null');




			return;
		} 



		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAlll();


			return;
		} else if (res == "Notadded") {

			alert("Data already added");

			clearAll();
			return;

		}

	} else {

		alert("Process failure");
	}

}

function total_up() {
	var txt2_r = parseInt(document.leave_appl.txt22.value);

	var txt2_n = parseInt(document.leave_appl.txt2.value);

	var cal = txt2_n - txt2_r;

	// alert(txt2_r);
	// alert(cal);
	var tot = parseInt(document.leave_appl.txt4.value);
	var tot_ch = tot + cal;

	// alert(tot);

	document.leave_appl.txt4.value = tot_ch;

	// alert(tot_ch);
}

function todate() {
	// total_up();

	var s;

	try {
		s = (document.leave_appl.txt1.value).split("/");
	} catch (e) {
		//alert(e);
		return false;
	}

	if (document.leave_appl.txt1.value.length == 10) {

		var one_day = 1000 * 60 * 60 * 24
		* parseInt(document.leave_appl.txt2.value);
		var date1 = new Date(s[2], (s[1] - 1), s[0]);
		var newmin = one_day + date1.getTime();
		var newDate = new Date(newmin);
		var newMonth, newday;
		if ((parseInt(newDate.getMonth()) + 1) <= 9) {
			newMonth = "0" + (parseInt(newDate.getMonth()) + 1);
		} else {
			newMonth = parseInt(newDate.getMonth()) + 1;
		}
		if ((parseInt(newDate.getDate())) <= 9) {
			newday = "0" + parseInt(newDate.getDate());
		} else {
			newday = newDate.getDate();
		}
		document.leave_appl.txt3.value = newday + "/" + newMonth + "/"
		+ newDate.getFullYear();
	}

}

function process_add_new()
{
	//alert("new addtion ");
	var eid1 = document.leave_appl.eid.value;
	var department=document.leave_appl.department.value;
	var ls=new Array();
	ls=department.split("-");
	var val_base=document.getElementById("txt1").value;
	var no_val_sa=parseInt(document.getElementById("txt2").value);
	var val_base4=document.getElementById("txt3").value;
	var leave_type=document.getElementById("leave_type").value;
	var w = document.getElementById("leave_type").selectedIndex;
	var selected_text = document.getElementById("leave_type").options[w].text;

	var frm_sess=document.getElementById("frm_sess").value;
	var to_sess=document.getElementById("to_sess").value;
	var offid1 = document.leave_appl.offid.value;
//var eid1 = document.leave_appl.eid.value;
if(leave_type!="" && val_base!="" && no_val_sa!="" && val_base4!=""){
	
	
		url = "../../../../hrm_leave_appl_updations?command=new_leave_req&leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_type+"&frm_dt="+val_base+"&frm_sess="+frm_sess+"&to_sess="+to_sess+"&no_of_days="+no_val_sa+"&to_date="+val_base4+"&eid1="+eid1+"&offid1="+offid1;
		

//alert(url);
var reqnew1 = getTransport();
reqnew1.open("GET", url, true);
reqnew1.onreadystatechange = function()
{
	if (reqnew1.readyState == 4) 
	{

		if (reqnew1.status == 200) 
		{	


			var resval1 = reqnew1.responseXML.getElementsByTagName("response")[0];
			var res = resval1.getElementsByTagName("status")[0].firstChild.nodeValue;
			var cnt = resval1.getElementsByTagName("command")[0].firstChild.nodeValue;
			if ((res == "success") ) 
			{		
				if(cnt=="new_leave_req"){
					alert("New Leave Type Request Insert Successfully! ");
					document.getElementById("txt1").value="";
					document.getElementById("txt2").value="";
					document.getElementById("txt3").value="";
					callServer('Get','null');
				}
			}else
			{
				alert("New Leave Type Request Insert Failure!");
			}



		}

	}


};
reqnew1.send(null);
}else
	{
	alert("Please Check Your Data Entry");
	}
	}
function fir_date_new(){

	var val_base=document.getElementById("txt1").value;
	var no_val_sa=parseInt(document.getElementById("txt2").value);
	var leave_type_id_is=document.getElementById("leave_type").value;
	no_val_sa=no_val_sa-1;	
	try{
		var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if((val_base!="" && leave_type_id_is!="" && no_val_sa!="")){
			var eid=document.getElementById("eid").value;
		var to_dtkk = "../../../../To_date_finder?command=to_dt_find&input_dt="+val_base+"&no_of_days="+no_val_sa +"&eid="+eid+"&leave_type_id_is="+leave_type_id_is;
//alert("to_dtkk  "+to_dtkk);
		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
//				document.body.style.cursor = "default";				 		
//				document.getElementById("PHPDATA").innerHTML="";
				if (to_dt_ajax_obj.status == 200) {
//					document.getElementById("PHPDATA").style.display  = "none";
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");
					} else if (flag == "success") {
						if(cmd=="to_dt_find")
						{
							var bal_leave=re.getElementsByTagName("bal_leave")[0].firstChild.nodeValue;
						if(bal_leave<0)
						{
							
							document.getElementById("txt3").value="";

							document.getElementById("txt2").value="";
								
								//document.getElementById(ll).focus();
						

							
							alert("Your Entry is Exceed : "+Math.abs(bal_leave));

						}else
							{
							document.getElementById("txt3").value = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
//							if(global_date_picker=="to_be")
//							{
//								compare_by_on="<";
//							}
//							else
//							{
//								compare_by_on=">";
//							}

							//var d1=document.getElementById("txt3").value;
							var appl_date=document.getElementById("txt3").value;
							var cur_dt=new Date();

							var to_dtm=parseInt(cur_dt.getDate(),10);
							var to_mt=parseInt(cur_dt.getMonth()+1,10);
							var to_yr=parseInt(cur_dt.getFullYear(),10);
							var new_val=to_dtm+"/"+to_mt+"/"+to_yr;
							
							//start
							
							var compar= getTransport();
							if (compar == null) {
								alert("Your borwser doesnot support AJAX");
								return;
							}
							//var eid1 = document.leave_appl.eid.value;
							//selectedleave=sele_val.join();
							//if((cut_off_dt!="")&& (appl_date!="")){
							var urlhh="";
							//if(global_date_picker="to_be"){
								urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+appl_date +"&appl_date="+ new_val;
							//}
							//else
							//{
								//urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+new_val +"&appl_date="+appl_date;
							//}

							compar.onreadystatechange = function() {
								if (compar.readyState == 4) {
//									document.body.style.cursor = "default";				 		
//									document.getElementById("PHPDATA").innerHTML="";
									if (compar.status == 200) {
//										document.getElementById("PHPDATA").style.display  = "none";
										var re = compar.responseXML.getElementsByTagName("response")[0];
										var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
										var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
										if (flag == "failure") {
											//alert("Leave Application Date Compare process Failure!");
										} else if (flag == "Success") 
										{
											if(cmd=="compare")
											{
												var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
												//alert(document.getElementById("script_cond")[0].checked==true);
												var radiosel_obj=document.getElementsByName("script_cond");
												if(radiosel_obj[1].checked==true){
													
													if(state!="ok")
													{
														//start checking
														if(document.getElementById("txt1").value=="")
														{
															alert("Please Select From Date.");
															return false;
														}
														else if(document.getElementById("txt2").value=="")
														{
															alert("Please Enter No Of Days.");
															return false;
														}else if(document.getElementById("txt3").value==""){
															alert("Please Select To Date.");
															return false;
														}

														var tblen=0;
														tblen = parseInt(document.getElementById('dataTable').rows.length);

//														var arrlen=sele_val.length;
//														for(var lm=0;lm<arrlen;lm++)
//														{
//															sele_val.pop();
//														}
//														var chkk=chk_frm_to_dt.length;
//														for(var lm=0;lm<chkk;lm++)
//														{
//															chk_frm_to_dt.pop();
//														}
														var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;

														var cells=parseInt(currColumns)-5;
														var leng=parseInt(cells)/5;

														var tbid = document.getElementById("dataTable");
														var on=document.getElementById("leave_type").selectedIndex;
														var chosenoption=document.getElementById("leave_type").value;
														if((on!=0)&& (chosenoption!="Select")){
//															sele_val.push(chosenoption);
															var fir_frm=document.getElementById("txt1").value;
															var fir_to=document.getElementById("txt3").value;
															var myinput_dt=fir_frm+"-"+fir_to;
//															chk_frm_to_dt.push(myinput_dt);
															//alert("tblen<2 before");
															if(tblen==2)
															{
																//process check db
																var new_input= getTransport();
																if (new_input == null) {
																	alert("Your borwser doesnot support AJAX");
																	return;
																}
																var eid1 = document.leave_appl.eid.value;
													if((fir_frm!="")&& (fir_to!="") && (eid1!="")){
																var urlhhnew = "../../../../hrm_leave_appl?command=db_verify&date_frm="+fir_frm+"&date_to="+fir_to+"&eid1="+eid1;	

																new_input.open("GET", urlhhnew, true);
																new_input.onreadystatechange = function() {
																	if (new_input.readyState == 4) {
//																		document.body.style.cursor = "default";				 		
//																		document.getElementById("PHPDATA").innerHTML="";

																		if (new_input.status == 200) {
//																			document.getElementById("PHPDATA").style.display  = "none";
																			var re_new = new_input.responseXML.getElementsByTagName("response")[0];
																			var flag = re_new.getElementsByTagName("flag")[0].firstChild.nodeValue;
																			var cmd = re_new.getElementsByTagName("command")[0].firstChild.nodeValue;
																			if (flag == "Success") 
																			{
																				if(cmd=="db_verify")
																				{
																					var stat=re_new.getElementsByTagName("reply")[0].firstChild.nodeValue;
																					//var stat_db=re.getElementsByTagName("reply_db")[0].firstChild.nodeValue;
																					if(stat=="fail"){
																						document.getElementById("txt1").value="";
																						document.getElementById("txt3").value="";
																						document.getElementById("txt2").value="";
																						document.getElementById("leave_type").selectedIndex = 0;
																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");

																						return false;

																					}
																					else if(stat=="valid"){
																					
																						//domcall();
																					}


																				}
																			}
																		}
//																		else
//																			{
//																			document.getElementById("PHPDATA").style.display  = "none";
//																			}
																	}
//																	else
//																	{
//																		document.body.style.cursor = "wait";
//
//																		document.getElementById("PHPDATA").style.display  = "block";
//																		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//																		document.getElementById("PHPDATA").innerHTML=temp;
//																	}
																};

																new_input.send(null);
													}
																//dssdsd
																//domcall();
															}
														}
														//end checking
														
													}
													else
													{
														document.getElementById("txt1").value="";
														document.getElementById("txt2").value="";
														document.getElementById("txt3").value="";
														alert("Please Enter Correct Date related with your Leave Period  pertains");
													}
												}
												else if(radiosel_obj[0].checked==true)
													{
												
													if(state=="ok")
													{
														//start checking
														if(document.getElementById("txt1").value=="")
														{
															alert("Please Select From Date.");
															return false;
														}
														else if(document.getElementById("txt2").value=="")
														{
															alert("Please Enter No Of Days.");
															return false;
														}else if(document.getElementById("txt3").value==""){
															alert("Please Select To Date.");
															return false;
														}

														var tblen=0;
														tblen = parseInt(document.getElementById('dataTable').rows.length);

//														var arrlen=sele_val.length;
//														for(var lm=0;lm<arrlen;lm++)
//														{
//															sele_val.pop();
//														}
//														var chkk=chk_frm_to_dt.length;
//														for(var lm=0;lm<chkk;lm++)
//														{
//															chk_frm_to_dt.pop();
//														}
														var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;

														var cells=parseInt(currColumns)-5;
														var leng=parseInt(cells)/5;

														var tbid = document.getElementById("dataTable");
														var on=document.getElementById("leave_type").selectedIndex;
														var chosenoption=document.getElementById("leave_type").value;
														if((on!=0)&& (chosenoption!="Select")){
//															sele_val.push(chosenoption);
															var fir_frm=document.getElementById("txt1").value;
															var fir_to=document.getElementById("txt3").value;
															var myinput_dt=fir_frm+"-"+fir_to;
//															chk_frm_to_dt.push(myinput_dt);
															//alert("tblen<2 before");
															if(tblen==2)
															{
																//process check db
																var new_input= getTransport();
																if (new_input == null) {
																	alert("Your borwser doesnot support AJAX");
																	return;
																}
																var eid1 = document.leave_appl.eid.value;
													if((fir_frm!="")&& (fir_to!="") && (eid1!="")){
																var urlhhnew = "../../../../hrm_leave_appl?command=db_verify&date_frm="+fir_frm+"&date_to="+fir_to+"&eid1="+eid1;	

																new_input.open("GET", urlhhnew, true);
																new_input.onreadystatechange = function() {
																	if (new_input.readyState == 4) {
//																		document.body.style.cursor = "default";				 		
//																		document.getElementById("PHPDATA").innerHTML="";

																		if (new_input.status == 200) {
//																			document.getElementById("PHPDATA").style.display  = "none";
																			var re_new = new_input.responseXML.getElementsByTagName("response")[0];
																			var flag = re_new.getElementsByTagName("flag")[0].firstChild.nodeValue;
																			var cmd = re_new.getElementsByTagName("command")[0].firstChild.nodeValue;
																			if (flag == "Success") 
																			{
																				if(cmd=="db_verify")
																				{
																					var stat=re_new.getElementsByTagName("reply")[0].firstChild.nodeValue;
																					//var stat_db=re.getElementsByTagName("reply_db")[0].firstChild.nodeValue;
																					if(stat=="fail"){
																						document.getElementById("txt1").value="";
																						document.getElementById("txt3").value="";
																						document.getElementById("txt2").value="";
																						document.getElementById("leave_type").selectedIndex = 0;
																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");

																						return false;

																					}
																					else if(stat=="valid"){
																						
																						//domcall();
																					}


																				}
																			}
																		}
//																		else
//																			{
//																			document.getElementById("PHPDATA").style.display  = "none";
//																			}
																	}
//																	else
//																	{
//																		document.body.style.cursor = "wait";
//
//																		document.getElementById("PHPDATA").style.display  = "block";
//																		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//																		document.getElementById("PHPDATA").innerHTML=temp;
//																	}
																};

																new_input.send(null);
													}
																//dssdsd
																//domcall();
															}
														}
														//end checking
													}
													else
													{
														document.getElementById("txt1").value="";
														document.getElementById("txt2").value="";
														document.getElementById("txt3").value="";
														alert("Please Enter Correct Date related with your Leave Period  pertains");
													}
													
												}
												
											}
										}
									}
//									else
//										{
//										document.getElementById("PHPDATA").style.display  = "none";
//										}
								}
//								else
//								{
//									document.body.style.cursor = "wait";
//
//									document.getElementById("PHPDATA").style.display  = "block";
//									var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//									document.getElementById("PHPDATA").innerHTML=temp;
//								}
							};
							compar.open("GET", urlhh, true);
							compar.send(null);	
							//end
//							alert("Current date  "+new_val+"       frm date   "+d1+"   compare_by_on   "+compare_by_on);
//							var rrr=dt_cmpr_value(new_val,d1,compare_by_on);
//							if(rrr==false)
//							{
//								alert("Please Enter Correct Date related with your Leave Period  pertains");
//								document.getElementById("txt1").value="";
//								document.getElementById("txt3").value="";
//								document.getElementById("txt2").value="";
//							}
//							else
//							{}
						}
					}
				}
				}
//				else
//					{
//					document.getElementById("PHPDATA").style.display  = "none";
//					}
			}
//			else
//			{
//				document.body.style.cursor = "wait";
//
//				document.getElementById("PHPDATA").style.display  = "block";
//				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//				document.getElementById("PHPDATA").innerHTML=temp;
//			}

		};
		to_dt_ajax_obj.open("GET", to_dtkk, true);
		to_dt_ajax_obj.send(null);
		}

	}
	catch(nk)
	{

	}
}


function fir_date(isField) {
//alert(isField);
	// callServer('total_days', 'null');

//	alert("inside calculation");

	var effect_from=new Array();
	var days_value=isField.value;

//	alert(days_value);
	for(var i=0;i<checkbox.length;i++){
		// alert("inside for");


		if(document.getElementsByName("sel")[i].checked==true)
		{


			var	surl=empname[i];
			// var surl1=surl1+'&desig='+desig[i];


			// alert(surl);

			// document.getElementsByName("desig[i]").value=surl;
			// alert(effect_from[i]);

		}



	}

	var val_base = surl;

	var no_val_sa = days_value;

//	alert(no_val_sa);

//	alert(val_base);
	no_val_sa = no_val_sa - 1;
	// if(val_base=="");
	// {
	// alert("Enter the Date");
	// document.leave_appl.txt2.value = "";

	// }
	// if(val_base!="")
	// {

	try {
		var to_dt_ajax_obj = getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var eid=document.getElementById("eid").value;
		var to_dt = "../../../../To_date_finder?command=to_dt_find&input_dt="
			+ val_base + "&no_of_days=" + no_val_sa;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				if (to_dt_ajax_obj.status == 200) {
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");
					} else if (flag == "success") {
						if (cmd == "to_dt_find") {
							txt3= re
							.getElementsByTagName("to_date")[0].firstChild.nodeValue;


							//	

							// effect_from[i]=txt3;
							// alert(txt3);


							for(var i=0;i<checkbox.length;i++){
								// alert("inside for");


								if(document.getElementsByName("sel")[i].checked==true)
								{



									document.getElementById("effect_from"+i).value=txt3;
								}



							}


						}
					}
				}
			}

		};
		to_dt_ajax_obj.open("GET", to_dt, true);
		to_dt_ajax_obj.send(null);

	}

	catch (nk) {

	}
	// }

}
var mk_date = function() {
	try {
	var ids = this.id;
	var val = "";
	var lm = ids.length;
	var bb = ids.substring(lm - 1, lm);
	try {
		var lk = ("frm_date" + bb).toString();
		val = document.getElementById(lk).value;
	} catch (e) {
		return false;
	}

	var no_val = document.getElementById(ids).value;
	no_val = no_val - 1;
	var to_date_ = ("to_date" + bb).toString();
	
		var to_dt_ajax_obj = getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		
		
		var eid=document.getElementById("eid").value;
		var leave_type_id_is=leave_type_ext[parseInt(bb)-1];
		//alert(leave_type_id_is);
		var to_dt = "../../../../To_date_finder?command=to_dt_find&input_dt="
			+ val + "&no_of_days=" + no_val+"&eid="+eid+"&leave_type_id_is="+leave_type_id_is;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				if (to_dt_ajax_obj.status == 200) {
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						if (cmd == "to_dt_find") {
							var bal_leave=re.getElementsByTagName("bal_leave")[0].firstChild.nodeValue;
							if(bal_leave<0)
							{
								
								document.getElementById(ids).value="";

									document.getElementById(to_date_).value="";
									//document.leave_appl.txt4.value="";
									//document.getElementById(ll).focus();
							

								
								alert("Your Entry is Exceed : "+Math.abs(bal_leave));

							}else{
							document.getElementById(to_date_).value = re
							.getElementsByTagName("to_date")[0].firstChild.nodeValue;
							//alert("calling over lap process");
							date_strs=re
							.getElementsByTagName("to_date")[0].firstChild.nodeValue;
							date_strs=date_strs+"-"+val;
							//start

							try{
								var dom_dt_chk= getTransport();
								if (dom_dt_chk == null) {
									alert("Your borwser doesnot support AJAX");
									return;
								}
								var eid1 = document.leave_appl.eid.value;
								if((date_strs!="")&& (eid1!="")){
								var urlhhn = "../../../../hrm_leave_appl?command=chk_new&date_strs="+date_strs+"&eid1="+eid1;	
//alert(urlhhn);
								dom_dt_chk.open("GET", urlhhn, true);
								dom_dt_chk.onreadystatechange = function() {
									if (dom_dt_chk.readyState == 4) {
//										document.body.style.cursor = "default";				 		
//										document.getElementById("PHPDATA").innerHTML="";

										if (dom_dt_chk.status == 200) {
//											document.getElementById("PHPDATA").style.display  = "none";
											var re = dom_dt_chk.responseXML.getElementsByTagName("response")[0];
											var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
											var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
											if (flag == "failure") {
												alert("Leave Type Loading Failure!");
											} else if (flag == "Success") 
											{
												if(cmd=="chk")
												{
													var stat=re.getElementsByTagName("reply")[0].firstChild.nodeValue;
													var stat_db=re.getElementsByTagName("reply_db")[0].firstChild.nodeValue;

													if(stat=="Valid")
													{
														if(stat_db=="db_ok")
														{
															edited_done="made";
															edited_value.push(val);
															edited_value.push(parseInt(no_val)+1);
															edited_value.push(document.getElementById(to_date_).value);
															var frm_sess = ("frm_sess" + bb).toString();
															//alert(document.getElementById(frm_sess).value);
															edited_value.push(document.getElementById(frm_sess).value);
															var to_sess = ("to_sess" + bb).toString();
															//alert(document.getElementById(to_sess).value);
															edited_value.push(document.getElementById(to_sess).value);
															//alert("no problem");
															//domcall();
														}else if(stat_db=="db_prob")
														{
//															var m=lev_ty.length;
															document.getElementById(to_date_).value="";
															document.getElementById(lk).value="";
															document.getElementById(ids).value="";
//															document.getElementById(lev_ty[m-1]).selectedIndex=0;
//															document.getElementById(frm_dt[m-1]).value="";
//															document.getElementById(noofdy[m-1]).value="";
//															document.getElementById(to_dt[m-1]).value="";

															alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
														}

													}
													else if(stat=="fail"){
														if(stat_db=="db_prob")
														{
															document.getElementById(to_date_).value="";
															document.getElementById(lk).value="";
															document.getElementById(ids).value="";
//															var m=lev_ty.length;
//															document.getElementById(lev_ty[m-1]).selectedIndex=0;
//															document.getElementById(frm_dt[m-1]).value="";
//															document.getElementById(noofdy[m-1]).value="";
//															document.getElementById(to_dt[m-1]).value="";
															alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
														}
														else
														{
															document.getElementById(to_date_).value="";
															document.getElementById(lk).value="";
															document.getElementById(ids).value="";
//															var m=lev_ty.length;
//															document.getElementById(lev_ty[m-1]).selectedIndex=0;
//															document.getElementById(frm_dt[m-1]).value="";
//															document.getElementById(noofdy[m-1]).value="";
//															document.getElementById(to_dt[m-1]).value="";
															alert(" There Should Not Be Any Overlapping Over The Period!");
														}
														return false;

													}

												}
											}
										}
//										else
//											{
//											document.getElementById("PHPDATA").style.display  = "none";
//											}
									}
//									else
//									{
//										document.body.style.cursor = "wait";
//
//										document.getElementById("PHPDATA").style.display  = "block";
//										var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//										document.getElementById("PHPDATA").innerHTML=temp;
//									}
								};

								dom_dt_chk.send(null);	
								}

							}catch(ll)
							{
								//alert(ll);
							}
							//end
							//end

						}
					}
					}
				}
			}
		};
		to_dt_ajax_obj.open("GET", to_dt, true);
		to_dt_ajax_obj.send(null);

	} catch (nk) {
alert(nk);
	}
	//total();

	return true;
};
function to_date_md(dt_val) {

	var s;
	var val;
	var lm = dt_val.length;
	var bb = dt_val.substring(lm - 1, lm);
	try {
		var lk = ("frm_date" + bb).toString();
		val = document.getElementById(lk).value;
		s = (val).split("/");
	} catch (e) {
		return false;
	}
	if (val.length == 10) {
		try {
			var noof = ("nofdays" + dt_val).toString();
			var to_date_ = ("to_date" + bb).toString();
			var no_val = document.getElementById(dt_val).value;
			var one_day = 1000 * 60 * 60 * 24 * parseInt(no_val);
			var date1 = new Date(s[2], (s[1] - 1), s[0]);
			var newmin = one_day + date1.getTime();
			var newDate = new Date(newmin);
			var newMonth, newday;
			if ((parseInt(newDate.getMonth()) + 1) <= 9) {
				newMonth = "0" + (parseInt(newDate.getMonth()) + 1);
			} else {
				newMonth = parseInt(newDate.getMonth()) + 1;
			}
			if ((parseInt(newDate.getDate())) <= 9) {
				newday = "0" + parseInt(newDate.getDate());
			} else {
				newday = newDate.getDate();
			}
			document.getElementById(to_date_).value = newday + "/" + newMonth
			+ "/" + newDate.getFullYear();
		} catch (h) {
			// alert(h);
		}
	}
}

var glo_date = "";
function To_date_finder(input_dt, no_of_days) {

	try {
		var to_dt_ajax_obj = getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var to_dt = "../../../../To_date_finder?command=to_dt_find&input_dt="
			+ input_dt + "&no_of_days=" + no_of_days;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				if (to_dt_ajax_obj.status == 200) {
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						if (cmd == "to_dt_find") {
							glo_date = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
						}

					}
				}
			}
		};
		to_dt_ajax_obj.open("GET", to_dt, true);
		to_dt_ajax_obj.send(null);
	} catch (nk) {

	}
	// return glo_date;
	return true;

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
		// isField.focus();
		// callServer('Get', 'null');
	}

	// date_validation();


}
function chk_fr_date() {
	txt1=document.getElementById("txt1").value;
	if (txt1 == "")

	{
		alert("Enter the Date");
		document.leave_appl.txt2.value = "";

	}


}

function check_cuttoff() {

	var cutoff_date = document.getElementById("leave_cutoff").value;
	var appl_date = document.getElementById("appldate").value;

	if (appl_date < cutoff_date) {
		alert(" The Application Date should be greater than cuttoff Date");
		document.getElementById("appldate").value = "";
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



function clear_drop(id) {
	var size = document.getElementById(id).options.length;

	if (size != 1)
		;
	{
		for (h = size; h > 0; h--)

		{
			try {

				document.getElementById(id).remove(h);
			} catch (errorObject) {
				//alert(errorObject);

			}
		}
	}
}

function load(serv) {

	var dept = "";
	var url = "";
	xmlHttp1 = getxmlhttpObject();
	if (serv == "dept") {

		dept = document.getElementById("department").value;

		url = "../../../../leave_combo?serv=" + serv + "&" + "key="
		+ dept;

		if (dept == "0") {

			clear_drop("off_deput");

			return;
		}

		xmlHttp1.onreadystatechange = function() {

			if (xmlHttp1.readyState == 4) {

				clear_drop("off_deput");

				var val = xmlHttp1.responseXML;

				var cld = val.getElementsByTagName('dprt');

				var place = new Array();
				var place_id = new Array();

				for ( var i = 0; i < cld.length; i++) {
					var item = cld.item(i);
					var sourceStr = item.getElementsByTagName('place').item(0).firstChild.data;
					place_id[i] = item.getElementsByTagName('place').item(0)
					.getAttribute("id");
					place[i] = sourceStr;

				}
//				alert(sourceStr);
				createDrop(place, place_id, "off_deput");
				callServer('empid', 'null');
			}
		};
	} else {

		dept = document.getElementById("off_deput").value;

		url = "../../../../leave_combo?serv=" + serv + "&" + "key="
		+ dept;
		if (dept == "0") {

			clear_drop("slno1");

			return;
		}
		xmlHttp1.onreadystatechange = function() {

			if (xmlHttp1.readyState == 4) {
				clear_drop("slno1");
				var val = xmlHttp1.responseXML;
				// alert(val);

				var cld = val.getElementsByTagName('service');
				var place = new Array();
				var place_id = new Array();
				for ( var i = 0; i < cld.length; i++) {
					var item = cld.item(i);
					var sourceStr = item.getElementsByTagName('desg').item(0).firstChild.data;
					place_id[i] = item.getElementsByTagName('desg').item(0)
					.getAttribute("id");
					place[i] = sourceStr;

				}
				createDrop(place, place_id, "slno1");



			}
		};

	}

	xmlHttp1.open("GET", url, true);

	xmlHttp1.send(null);

}
function createDrop(place, place_id, id) {

	cty_ele = document.getElementById(id);
	// alert(city.length);
	try {
		if (place_id == null)
			place_id = place;
		for (i = 0; i < place.length; i++) {
			// alert(i);

			option = document.createElement("OPTION");
			option.text = place[i];
			option.value = place_id[i];
			try
			{
				cty_ele.add(option);
			}
			catch(aa)
			{
				cty_ele.add(option,null);
			}
		}

	} catch (errorObject) {
		//alert(errorObject);

	}

}





var global_date_picker="avail";
function script_cond_avail()
{

	// alert("calling avail ");
	var app=document.getElementById('appldate').value ;
	if(app=="")
	{
		alert("Please Enter Leave Application Date!");
		return false;
	}
	else
	{

		global_date_picker="avail";
	}


}

function script_cond_to_be()
{
	// alert("calling to be avail");
	var app=document.getElementById('appldate').value ;
	if(app=="")
	{
		alert("Please Enter Leave Application Date!");
		return false;
	}
	else
	{
		global_date_picker="to_be";
	}
}

function date_pick_assign()
{

	if(global_date_picker=="avail")
	{
		// alert("avail choosed");
		showCalendarControl(document.getElementById('txt1'));
	}
	else
	{
		// alert("to be choosed");
		showCalendarControl_after(document.getElementById('txt1'));
	}

}


function id_val1() {



	var d = document.leave_appl.department.selectedIndex;
	var z = document.leave_appl.department.options[d].text;
	var year=(z.substr(-4));


	document.leave_appl.leave_id.value = year;



}
//==============================
//Updations
//=========================

var __pagination=10,_Service_Period_Beg_Year=1966;
var items1;
var items2;
var items3;
var items4;
var items5;
var items6;
var items7;
var items8;
var items9;
var items10;
var items11;
var items12;
var totalblock=0;
var effect_date=new Array();
var checkbox=new Array();
var empid=new Array();
var empname=new Array();
var desig=new Array();
var noEL=new Array();
var remark=new Array();
var effect_from=new Array();
var UPTO_240=new Array();
var OVER_240=new Array();
var NET_UPTO_240=new Array();
var NET_OVER_240=new Array();
var REASON=new Array();
var flag, command, response = "";
var winemp = null;
var winemp1 = null;
var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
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




function loadTable(emp,empnames,desg)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	// if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
	for(j=oldno;(j<checkbox.length && k<newno);j++)
	{k++;
	try{var fd=("effect_from"+j).toString();
	var onj=document.getElementById(fd);
	effect_from[j]=onj.value;
	}catch(e){

	}
	}
	i=0;
	var tbody=document.getElementById("tb");
	try{tbody.innerHTML="";}
	catch(e) {tbody.innerText="";}
	s=0;
	items1=new Array();
	items2=new Array();
	items3=new Array();
	items4=new Array();
	items5=new Array();
	items7=new Array();
	items8=new Array();
	items9=new Array();
	items10=new Array();
	items11=new Array();
	for(i=0;i<emp.length;i++)
	{
		var items=new Array();
		items1[i]=emp[i];
		items2[i]=empnames[i];
		items3[i]=desg[i];
		items5[i]=false;
		// For adding values to existing array
		checkbox.splice(checkbox.length,0,false);
		empid.splice(checkbox.length,0,emp[i]);
		empname.splice(checkbox.length,0,empnames[i]);
		desig.splice(checkbox.length,0,desg[i]);
		noEL.splice(checkbox.length,0,'15');
		remark.splice(checkbox.length,0,'');

		effect_from.splice(checkbox.length,0,'');
		UPTO_240.splice(checkbox.length,0,'');
		OVER_240.splice(checkbox.length,0,'');
		NET_UPTO_240.splice(checkbox.length,0,'');
		NET_OVER_240.splice(checkbox.length,0,'');
		REASON.splice(checkbox.length,0,'');
	}                            
	totalblock=0;
	document.getElementById('newno').value=0;
	// alert(parseInt(items1.length/__pagination));
	if(checkbox.length>0)
	{
		totalblock=parseInt(checkbox.length/__pagination);
		if(checkbox.length%__pagination!=0)
		{
			totalblock=totalblock+1;
		}
		var cmbpage=document.getElementById("cmbpage");
		try{ cmbpage.innerHTML="";
		}catch(e){
			cmbpage.innerText="";
		}
		for(i=1;i<=totalblock;i++)
		{
			var option=document.createElement("OPTION");
			option.text=i;
			option.value=i;
			try
			{
				cmbpage.add(option);
			}catch(errorObject)
			{
				cmbpage.add(option,null);
			}
		}                                  
		loadPage(1);
	}
}




function setTrue(t,index)
{

	if(t.checked==true)
	{
		checkbox[index]=true;
		document.getElementById('empname'+index).disabled=false;
		document.getElementById('desig'+index).disabled=false;
	}

	else
	{
		checkbox[index]=false;
		document.getElementById('empname'+index).disabled=true;
		document.getElementById('desig'+index).disabled=true;
	}


}

function seteffect_from(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("effect_from"+index).value='';
		}
		else
			effect_from[index]=t.value;
		// alert(index+" val"+effect_from[index]);
	}

}


function setdesig(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("desig"+index).value='';
		}
		else
			desig[index]=t.value;
		// alert(index+" val"+desig[index]);
	}

}


function setempname(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("empname"+index).value='';
		}
		else
			empname[index]=t.value;
		// alert(index+" val"+desig[index]);
	}

}

function DeleteEmp(){
	var i=0,kk=0,mm=0;
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(var j=0;j<kk;j++){
			for(var n=0;n<checkbox.length;n++){
				if(checkbox[n]==true)
				{
					checkbox.splice(n, 1);
					empid.splice(n,1);
					empname.splice(n,1);
					desig.splice(n,1);

					effect_from.splice(n,1);
					i=0;
				}
			}
			i=0;
			mm++;
			// alert("MM "+mm+" KK "+kk);
			if(mm==kk){
				var tbody=document.getElementById("tb");
				// alert(tbody.innerHTML);
				try{tbody.innerHTML="";}
				catch(e) {tbody.innerText="";}
//				alert(tbody.innerHTML);
				s=0;
				items1=new Array();
				items2=new Array();
				items3=new Array();
				items4=new Array();
				items5=new Array();
				for(i=0;i<empid.length;i++)
				{
					var items=new Array();
					items1[i]=empid[i];
					items2[i]=empname[i];
					items3[i]=desig[i];
					items[4]=effect_from[i];
					items5[i]=false;
				}                            
				totalblock=0;
				if(checkbox.length>0)
				{
					totalblock=parseInt(checkbox.length/__pagination);
					if(checkbox.length%__pagination!=0)
					{
						totalblock=totalblock+1;
					}
					var cmbpage=document.getElementById("cmbpage");
					try{ cmbpage.innerHTML="";
					}catch(e){
						cmbpage.innerText="";
					}
					for(i=1;i<=totalblock;i++)
					{
						var option=document.createElement("OPTION");
						option.text=i;
						option.value=i;
						try
						{
							cmbpage.add(option);
						}catch(errorObject)
						{
							cmbpage.add(option,null);
						}
					}                                  
					loadPage(1);
				}
			}
		}
	}
	else{
		alert("Select Employee_Id  from the List)");	
	}
}
function btncancel()
{
//	document.leave_appl.cmbControllingLevel.selectedIndex=0;
	var tbody=document.getElementById("tb");
	try{tbody.innerHTML="";}
	catch(e) {tbody.innerText="";}
}

function changepage()
{
//	alert('hai');
	var page=document.leave_appl.cmbpage.value;
	loadPage(parseInt(page));
}

function changepagesize()
{
	__pagination=document.leave_appl.cmbpagination.value;
	var v=document.getElementsByName("sel");
	// alert(v);
	if(v && checkbox)
	{
		totalblock=0;
		// alert(parseInt(items1.length/__pagination));
		if(checkbox.length>0)
		{
			totalblock=parseInt(checkbox.length/__pagination);
			if(checkbox.length%__pagination!=0)
			{
				totalblock=totalblock+1;
			}
			var cmbpage=document.getElementById("cmbpage");
			try{ cmbpage.innerHTML="";
			}catch(e){
				cmbpage.innerText="";
			}
			for(i=1;i<=totalblock;i++)
			{
				var option=document.createElement("OPTION");
				option.text=i;
				option.value=i;
				try
				{
					cmbpage.add(option);
				}catch(errorObject)
				{
					cmbpage.add(option,null);
				}
			} 
		}
		loadPage(1);
	}
}
function sellectall()
{
	var v=document.getElementsByName("sel");
	if(v && checkbox)
	{
		if(document.leave_appl.chkall.checked==true)
		{
			for(i=0;i<checkbox.length;i++)
			{
				checkbox[i]=true;
			}
			for(i=0;i<v.length;i++)
			{
				v[i].checked=true;
			}
		}
		else
		{

			for(i=0;i<checkbox.length;i++)
			{
				checkbox[i]=false;
			}
			for(i=0;i<v.length;i++)
			{
				v[i].checked=false;
			}
		}
	}
}


function inverseselect()
{
	var v=document.getElementsByName("sel");
	if(v && checkbox)
	{
		for(i=0;i<checkbox.length;i++)
		{
			if(checkbox[i]==true)
			{
				checkbox[i]=false;
			}
			else
			{
				checkbox[i]=true;
			}
		}
		for(i=0;i<v.length;i++)
		{
			if(v[i].checked==true)
			{
				v[i].checked=false;
			}
			else
			{
				v[i].checked=true;
			}

		}

	}

}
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
function noEnter(e)
{

	isIE=document.all? 1:0

			keyEntry = !isIE? e.which:event.keyCode;

	if(keyEntry=='38')
	{
		return false;
	}else return true;
}




function doParent(emp,empname,desg) {
	loadTable(emp,empname,desg);
//	document.getElementById("eid").value = loan_ids;
//	callServer('Get', 'null');
}


function checkNull() {

	for(var i=0;i<checkbox.length;i++){

		// alert("cc "+checkbox[i]);
		// alert(empid[i]);
		// if(document.getElementsByName("sel")[i].checked==true)
		// {
		if(checkbox.length==0)
		{
			alert("Select Employee Id ");
			return false;
		}

		else{

			if(checkbox[i]==true){
				if(effect_from[i]==''){
					alert("Please fill the Date column  for Employee ID :"+empid[i]);
					return false;
				}
			}


		}
	}
	return true;
}



function callServer(command, param) {

	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	// if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
	for(j=oldno;(j<checkbox.length && k<newno);j++)
	{k++;
	if(checkbox[j]==false){
		try{var fd=("effect_from"+j).toString();
		var onj=document.getElementById(fd);
		effect_from[j]=onj.value;
		}catch(e){

		}
	}
	}
	var surl='';

	var surl1="";
	var surl="";
	// var bulkstr="";
	// if(document.getElementById('tblList').rows[i].cells[0].childNodes[0].checked==true){
	// bulkstr+=document.getElementById('tblList').rows[i].cells[4].childNodes[0].data+"_";
	// / bulkstr+="|";
//	}

	// alert(bulkstr);


	if (command == "Update") {
		
	
		var offid1 = document.leave_appl.offid.value;
		var eid1 = document.leave_appl.eid.value;
		var department=document.leave_appl.department.value;
		var ls=new Array();
		ls=department.split("-");
		var leave_purp="";
		var may_purpose=document.leave_appl.leave_purp.value;

		if(may_purpose!="OTH")
		{
			leave_purp= document.leave_appl.leave_purp.value;
		}
		else
		{

			leave_purp = document.leave_appl.purpose_other.value;
		}


		var prev = document.getElementById("days_prf").value;
		var days_suff = document.leave_appl.days_suff.value;
		var phno=document.leave_appl.phno.value;		
		if (phno== "") {			
			phno=0;
		}

		if(prev=="")
		{
			prev=0;
		}			
		if(days_suff=="")
		{
			days_suff=0;
		}
		var add1 = document.leave_appl.add1.value;
		var add2 = document.leave_appl.add2.value;
		var add3 = document.leave_appl.add3.value;
		var appldate = document.leave_appl.appldate.value;
		var cert = "";
		if(document.leave_appl.cet[0].checked == true){
			
			for ( var i = 0; i < document.leave_appl.cert.length; i++) {
				if (document.leave_appl.cert[i].checked == true) {
					cert = document.leave_appl.cert[i].value;
				}
			}
			}else
				{
				cert='N';
				}
		var pertain="";
		if(document.leave_appl.script_cond[0].checked == true)
			{
			pertain="alr";
			}
			
		else if(document.leave_appl.script_cond[1].checked == true)
			{
			pertain="fut";
			}
			if(appldate!="" && leave_purp!="" && eid1!="" && offid1!="")
			{

				url = "../../../../hrm_leave_appl_updations?command=Update&eid1="
			+ eid1 +"&offid1=" + offid1  + "&leave_purp=" + leave_purp+"&may_purpose="+may_purpose
			+ "&days_prf=" + prev + "&days_suff=" + days_suff+ "&appldate=" + appldate + "&add1=" + add1
			+ "&add2=" + add2 + "&add3=" + add3 + "&cert=" + cert
			+"&phno="+phno+"&pertain="+pertain+"&leave_ids="+ls[0]+"&sl_nos="+ls[1];
				
			//	alert(url);
				var req = getTransport();
				req.open("GET", url, true);
				req.onreadystatechange = function() {
					processResponse(req);
				};
				req.send(null);

			} 
			else
			{
				if(appldate=="")
				{
					alert("please Enter Application Date !");

				}else if(leave_purp=="")
				{
					alert("Please Select Purpose of Leave !");
				}else if(eid1=="")
				{
					alert("Employee ID Not Loaded Successfully!");
				}else if(offid1=="")
				{
					alert("Office ID Not Loaded Successfully!");
				}
			}
		
	}



	if (command == "Delete") {
		var department=document.leave_appl.department.value;
		var ls=new Array();
		ls=department.split("-");

			url = "../../../../hrm_leave_appl_updations?command=Delete&leave_ids="+ls[0]+"&sl_nos="+ls[1];
			// alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);

	
	}




	if (command == "Delete_grid") {



		// alert(checkbox.checked[i].length);
		var oldno=document.getElementById('oldno').value;
		var newno=document.getElementById('newno').value;

		var department=document.leave_appl.department.value;
		var slno=document.leave_appl.slno.value;
		var leave_id=document.leave_appl.leave_id.value;
		// if(newno==0)oldno+__pagination;
		var i=0,j=0,k=0;
		for(j=oldno;(j<checkbox.length && k<newno);j++)
		{k++;
		try{var fd=("effect_from"+j).toString();// alert(fd);
		var onj=document.getElementById(fd);
		effect_from[j]=onj.value;
		// alert(onj.value);
		}catch(e){

		}
		}



		var count=0;

		for(var i=0;i<checkbox.length;i++){
			// alert(i);

			if(checkbox[i]==true)
			{
				count++;
				surl=surl+'&desg_id='+desg_id[i];


//				surl=surl+'&effect_from='+effect_from[i];
			}


		}

		if(count>0)
		{



			url = "../../../../hrm_leave_appl_updations?command=Delete_grid&department="+department +"&leave_id="+leave_id+"&slno="+slno+surl;
		//	alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);

		} 
		else
		{
			// alert("Select the Leave Type");
		}
	}


	else if (command == "Get") {


		var department=document.leave_appl.department.value;
		//var slno=document.leave_appl.slno.value;
		//var leave_id=document.leave_appl.leave_id.value;

		var prelaid1 ;
		// = document.leave_appl.loan_id.value;
		if(department.length>0){
			// url =
			// "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
			var ls=new Array();
			ls=department.split("-");
			var tlist = document.getElementById("tb");
			try
			{
				
				tlist.innerHTML="";
			}
			catch(f)
			{
				//alert(f);
				tlist.innerText="";
			}
//			var leave_type_ext= new Array();
//			var leave_type_frm_dt= new Array();
//			var leave_type_no_of= new Array();
//			var leave_type_to_dt= new Array();
//			var leave_sess_frm_dt= new Array();
//			var leave_sess_to_dt= new Array();
//			
//			var leave_value=new Array();
			
			
			try{
				for(var i=0;i<=already_load.length;i++)
				{
				already_load.pop();
				}
			var n=leave_type_ext.length;
			//alert(" n value "+n);
			for(var i=0;i<=n;i++)
			{
				//alert("pop "+i);
				
				
				leave_type_ext.pop();
				leave_type_frm_dt.pop();
				leave_type_no_of.pop();
				leave_type_to_dt.pop();
				leave_sess_frm_dt.pop();
				leave_sess_to_dt.pop();
				leave_value.pop();
			}
			}
			catch(r)
			{
				//alert(r);
			}
			
var leave_ids=document.getElementById("leave_id").value;
var sl_nos=document.getElementById("slno").value;
			url= "../../../../hrm_leave_appl_updations?command=get_details&leave_ids="+ls[0]+"&sl_nos="+ls[1];
		//alert(url);
			var req1 = getTransport();
			req1.onreadystatechange = function() {
				if (req1.readyState == 4) {
					if (req1.status == 200) {
						// alert(req1.responseText);
						response = req1.responseXML
						.getElementsByTagName("response")[0];
						// alert("Hello");
						var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
						if (res == "success") {
					//	alert("success");
							var len = response.getElementsByTagName("Employee_Id").length;

							var Employee_Id;
							var Employee_Name;
							var Designation;
							var Designation_id;
							var no=null;var days_prf=null; var days_suff=null; var aad1=null;var aad2=null;var aad3=null;
							checkbox=null;
							empid=null;
							empname=null;
							desig=null;
							desg_id=null;
							effect_from=null;
							checkbox=new Array();
							empid=new Array();
							empname=new Array();
							desig=new Array();
							desg_id=new Array();
							effect_from=new Array();
							var mm=0;
							no=response.getElementsByTagName("CONTACT_PHONE_NO")[0].firstChild.nodeValue;

							if (no == "null" || no==0) {
								no = "";
							}

							document.leave_appl.phno.value=no;

							days_prf = response
							.getElementsByTagName("PREFIX_NO_DAYS")[0].firstChild.nodeValue;

							document.leave_appl.days_prf.value=days_prf;
							
							if (days_prf == 0) {
								document.leave_appl.days_prf.value = "";
							}
							
							days_suff = response
							.getElementsByTagName("SUFFIX_NO_DAYS")[0].firstChild.nodeValue;

							document.leave_appl.days_suff.value=days_suff;


							if (days_suff== 0) {
								document.leave_appl.days_suff.value = "";
							}



							add1 = response
							.getElementsByTagName("ADDRESS1_DUR_LEAVE")[0].firstChild.nodeValue;

							if (add1 == "null") {
								add1 = "";
							}
							document.leave_appl.add1.value=add1;

							

							add2 = response
							.getElementsByTagName("ADDRESS2_DUR_LEAVE")[0].firstChild.nodeValue;

							if (add2 == "null") {
								add2= "";
							}
							document.leave_appl.add2.value=add2;

							
							add3 = response
							.getElementsByTagName("ADDRESS3_DUR_LEAVE")[0].firstChild.nodeValue;

							if (add3 == "null") {
								add3 = "";
							}
							document.leave_appl.add3.value=add3;

									 

							purpose_other= response
							.getElementsByTagName("PURPOSE_OTHERS")[0].firstChild.nodeValue;

							if (purpose_other == "null") {
								purpose_other = "";
							}

							//document.leave_appl.purpose_other.value=purpose_other;

							leave_purp = response
							.getElementsByTagName("PURPOSE_ALIAS_CODE")[0].firstChild.nodeValue;
						
							document.leave_appl.leave_purp.value=leave_purp;


							if (leave_purp == "OTH") {

								var leva = document.getElementById("purpose_oth");
								leva.style.display = 'block';
								document.leave_appl.purpose_other.value = purpose_other;

								document.leave_appl.purpose_other.disabled = false;
							}
							else
								{
								var leva = document.getElementById("purpose_oth");
								leva.style.display = 'none';
								document.leave_appl.purpose_other.value = "";

								document.leave_appl.purpose_other.disabled = false;
								}




							document.leave_appl.designation.value = response
							.getElementsByTagName("designation")[0].firstChild.nodeValue;
							document.leave_appl.eid.value = response
							.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
							document.leave_appl.ename.value = response
							.getElementsByTagName("Employee_Name")[0].firstChild.nodeValue;

							document.leave_appl.appldate.value = response
							.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;

							document.leave_appl.leave_cutoff.value = response
							.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;



							script_cond = response
							.getElementsByTagName("PERIOD_PERTAINS")[0].firstChild.nodeValue;

							if(script_cond=="alr")
							{
								document.leave_appl.script_cond[0].checked = true;
							}
							else
							{
								document.leave_appl.script_cond[1].checked = true;
							}
							document.leave_appl.script_cond[0].disabled=true;
							document.leave_appl.script_cond[1].disabled=true;
							document.leave_appl.cert.value = response
							.getElementsByTagName("MC_ATTACHED")[0].firstChild.nodeValue;
							var mc_val=response
							.getElementsByTagName("MC_ATTACHED")[0].firstChild.nodeValue;
if(mc_val=="Y")
	{
	document.leave_appl.cet[0].checked =true;
	var leva = document.getElementById("mc_need");
	leva.style.display = 'block';
	document.leave_appl.cert[0].checked =true;
	
	}
else
	{
	document.leave_appl.cet[1].checked =true;
	var leva = document.getElementById("mc_need");
	leva.style.display = 'none';	
	}

							document.getElementById("leave_bal").disabled=false;
							
//							var leave_type_ext= new Array();
//							var leave_type_frm_dt= new Array();
//							var leave_type_no_of= new Array();
//							var leave_type_to_dt= new Array();
//							var leave_sess_frm_dt= new Array();
//							var leave_sess_to_dt= new Array();
							//tb
							try{
								var cnt_val=response
								.getElementsByTagName("cnt_val").length;
								if(cnt_val==0)
								{
								}
								else
								{
								var ln=response
								.getElementsByTagName("LEAVE_TYPE_ID").length;
								for(var i=0;i<ln;i++)
									{
							var leave_ids_new=	response
							.getElementsByTagName("LEAVE_TYPE_ID")[i].firstChild.nodeValue;
							leave_type_ext.push(leave_ids_new);
							
							var leave_value_new=	response
							.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
							leave_value.push(leave_value_new);

							var frm_d=	response
							.getElementsByTagName("trn_frm_date")[i].firstChild.nodeValue;
							leave_type_frm_dt.push(frm_d);

							var no_f=	response
							.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
							leave_type_no_of.push(no_f);

							var to_d=	response
							.getElementsByTagName("trn_to_date")[i].firstChild.nodeValue;
							leave_type_to_dt.push(to_d);

							var frm_sess=	response
							.getElementsByTagName("FROM_SESSION")[i].firstChild.nodeValue;
							leave_sess_frm_dt.push(frm_sess);

							var to_sess=	response
							.getElementsByTagName("TO_SESSION")[i].firstChild.nodeValue;
							leave_sess_to_dt.push(to_sess);
									}
								}
							}catch(dd)
							{
								//alert(dd);
							}
						
	//for(var n=0;n<leave_type_ext.length;n++)
		//{
		//alert("for loop calling ");
	call_load_trn_data();
		//}
						}
						else {
							alert("Details Not Found for the this ID");


							return;
						}
					} 
				}

			};
			req1.open("GET", url, true);
			req1.send(null);
		}
	}


	else 	if (command == "Print") {

		// alert(checkbox.checked[i].length);



		var yer=document.leave_appl.output.value;

		url = "../../../../Hrm_new_health_insurance_update?command=output="+yer;
		// alert(url);
		var req = getTransport();
		req.open("POST", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);

	} 
	else 	if (command == "Validation") {

		// alert(checkbox.checked[i].length);



		

		var offid1 = document.leave_appl.offid.value;
		var eid1 = document.leave_appl.eid.value;
		var department=document.leave_appl.department.value;
		var ls=new Array();
		ls=department.split("-");
		url= "../../../../hrm_leave_appl_updations?command=Validation&leave_ids="+ls[0]+"&sl_nos="+ls[1];
		//alert(url);
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					// alert(req1.responseText);
					response = req1.responseXML
					.getElementsByTagName("response")[0];
					// alert("Hello");
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					var command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (res == "success") {
						if(command=="Validation")
							{
							alert("Record Validated Successfully");
							location.reload(true);
							}
						
					}else
						{
						alert("Record Validation Failure");
						location.reload(true);
						}
				}
			}
		};
		req1.open("GET", url, true);
		if(ls!="")
			{
		req1.send(null);
			}


	} 



}
function Exit() {
	self.close();
}
function processResponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Validated  Successfully");
			clearAll();
			return;
		}
		else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			var sl_no=response.getElementsByTagName("slno")[0].firstChild.nodeValue;
			alert("Your Leave Application ID is ("+sl_no+") Updated Successfully");
			location.reload(true);
			// clearAll();
			// callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			document.leave_appl.CmdValidate.disabled = true;
			// clearAll();
			// callServer('Get', 'null');
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "db_verify") {
			alert("Already You  have applied leave in this Date ");


			for(var i=0;i<checkbox.length;i++){
				// alert("inside for");


				if(document.getElementsByName("sel")[i].checked==true)
				{



					document.getElementById("empname"+i).value="";
					document.getElementById("effect_from"+i).value="";
					document.getElementById("desig"+i).value="";
				}



			}
			// callServer('Get', 'null');





		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Delete") {
			alert("Records Deleted Successfully");
			location.reload(true);
			//callServer('Get', 'null');
			var tlist = document.getElementById("tb");
			try {
				tlist.innerHTML = "";
			} catch (e) {
				tlist.innerText = "";
			}
		}
	} else {
		alert("Process failure");
	}
}

function validateDate(dtControl)
{
	var input = document.getElementById(dtControl);
	var validformat=/^\d{1,2}\/\d{1,2}\/\d{4}$/; // Basic check for format
	// validity
	var returnval=false;
	if (!validformat.test(input.value))
		alert('Invalid Date Format. Please correct.');
	else{ // Detailed check for valid date ranges
		var dayfield=input.value.split("/")[0];
		var monthfield=input.value.split("/")[1];
		var yearfield=input.value.split("/")[2];

		var dayobj = new Date(yearfield, monthfield-1, dayfield);
		if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
		{ alert('Invalid Date');
		input.value='';
		}
		else
		{
			returnval=true;
		}
	}
	if (returnval==false) return false;
	return returnval;
} 

function getPay_sub(){
	// call('get');
	// alert("getPay_sub");
	var pay_group_id=document.leave_appl.pay_group_id.value;
	var txtOffId=document.leave_appl.offid.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	// alert(url);
	var req=getTransport();
	req.open("GET",url,true);   
	req.onreadystatechange=function()
	{
		if(req.readyState==4)
		{ 
			if(req.status==200)
			{
				var response=req.responseXML.getElementsByTagName("response")[0];
				var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
				if(res=="sucess")
				{

					var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
					for ( var i =0; i <len; i++) {
						var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
						var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
						var opt = document.createElement("option");
						opt.setAttribute('value',INSTN_ID);
						opt.innerHTML =INSTN_NAME;
						document.forms["leave_appl"].elements["pay_bill_subgroup_id"].appendChild(opt);
					}
				}
			}
		}
	};   
	req.send(null);

}

//=====================================================
function loadPage(page)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	// if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
	for(j=oldno;(j<checkbox.length && k<newno);j++)
	{k++;
	try{var fd=("effect_from"+j).toString();// alert(fd);
	var onj=document.getElementById(fd);
	effect_from[j]=onj.value;
	// alert(onj.value);
	}catch(e){

	}
	}
	var c=0;
	var p=__pagination*(page-1);
	document.getElementById('oldno').value=p;
	var tbody=document.getElementById("tb");
	try{tbody.innerHTML="";}
	catch(e) {tbody.innerText="";}
	document.leave_appl.cmbpage.selectedIndex=page-1;



	for(i=p;i<checkbox.length && c<__pagination;i++)
	{
		c++;
		var tbody=document.getElementById("tb");
		var mycurrent_row=document.createElement("TR");
		var descell=document.createElement("TD");
		descell.setAttribute('align','center');
		var sc="";


		if(checkbox[i]==true)
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' checked  onclick='setTrue(this,"+i+")'>");
			}
			else
			{
				sc=document.createElement("input");
				sc.type="checkbox";
				sc.name="sel";
				sc.id='sel' +i;
				sc.checked=true;
				sc.setAttribute('onclick','setTrue(this,'+i+')');
				// alert('setTrue(this,'+i+')');
			}
		}
		else
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' onclick='setTrue(this,"+i+")' >");
			}
			else
			{
				sc=document.createElement("input");
				sc.type="checkbox";
				sc.name="sel";
				sc.id='sel' +i;
				sc.checked=false;
				sc.setAttribute('onclick','setTrue(this,'+i+')');
				// alert('setTrue(this,'+i+')');
			}

		}
		descell.appendChild(sc);
		mycurrent_row.appendChild(descell);
		// var cbox=document.getElementById('sel'+i);
		// alert(cbox.value);

		cell2=document.createElement("TD");
		cell2.setAttribute('align','left');
		if(empid[i]!="null")
		{
			var currentText=document.createTextNode(empid[i]);
			var       sc=document.createElement("input");  
			sc.type="hidden";      

			sc.name="desg_id";        
			sc.id='desg_id' +i;
			sc.value=desg_id[i];
		}
		else
		{
			var currentText=document.createTextNode('');
		}
		cell2.appendChild(currentText);
		mycurrent_row.appendChild(cell2);
		cell2=document.createElement("TD");
		cell2.setAttribute('align','left');
		// alert(items[j]);

		if(empname[i]!="null")
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled=disabled name='empname" +i+"' value='"+empname[i]+"' id='empname" +i+"' maxlength='10'" +
						" size='10' onkeypress='keypress'  onblur='db_verify(this);setempname(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='empname' +i;
				sc.id='empname' +i;
				sc.value=empname[i];
				sc.onblur=my_blur_evt;
				sc.setAttribute('onblur','db_verify(this);setempname(this,'+i+')');
				sc.size="10";
				sc.setAttribute('onkeypress','keypress');
				sc.maxLength=10;
				sc.disabled=true;
				sc.onkeypress=keypress;


				descell.appendChild(sc);


			}
		}
		else
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled=disabled name='empname" +i+"' id='empname" +i+"' value='"+empname[i]+"' maxlength='10'" +
						" size='10'  onkeypress='keypress' onblur='db_verify(this);setempname(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='empname' +i;
				sc.id='empname' +i;
				sc.setAttribute('onblur','db_verify(this);setempname(this,'+i+')');
				sc.size="10";
				sc.onkeypress=keypress;

				sc.setAttribute('onkeypress','keypress');
				sc.maxLength=10;


				descell.appendChild(sc);


			}
		}
		cell2.appendChild(sc);
		mycurrent_row.appendChild(cell2);
		cell2=document.createElement("TD");
		cell2.setAttribute('align','left');
		// alert(items[j]);




		if(desig[i]!="null")
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled='true' name='desig" +i+"' value='"+desig[i]+"' id='desig" +i+"' maxlength='10'" +
						" size='10' onkeypress='return calins(event,this) onblur='fir_date(this);setdesig(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='desig' +i;
				sc.id='desig' +i;
				sc.value=desig[i];
				sc.setAttribute('onblur','fir_date(this);setdesig(this,'+i+')');
				sc.size="10";
				// sc.setAttribute('onkeypress','return calins(event,this)');
				sc.maxLength=10;
				sc.disabled=true;


				descell.appendChild(sc);


			}
		}
		else
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled='true' name='desig" +i+"' id='desig" +i+"' value='"+desig[i]+"' maxlength='10'" +
						" size='10'  onkeypress='return calins(event,this)' onblur='fir_date(this);setdesig(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='desig' +i;
				sc.id='desig' +i;
				sc.setAttribute('onblur','fir_date(this);setdesig(this,'+i+')');
				sc.size="10";

				// sc.setAttribute('onkeypress','return calins(event,this)');
				sc.maxLength=10;


				descell.appendChild(sc);


			}
		}
		cell2.appendChild(sc);
		mycurrent_row.appendChild(cell2);

		descell=document.createElement("TD");
		descell.setAttribute('align','left');
		// alert(items[j]);




		// ]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]







		// ]]]]]]]]]]]]]]]]]]]]]]]]


		var image='';
		if(effect_date[i]!="null")
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled='true' name='effect_from" +i+"' value='"+effect_from[i]+"' id='effect_from" +i+"' maxlength='10'" +
						" size='10' onkeypress='return calins(event,this) onblur='validate(this);seteffect_from(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='effect_from' +i;
				sc.id='effect_from' +i;
				sc.value=effect_date[i];
				sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
				sc.size="10";
				sc.setAttribute('onkeypress','return calins(event,this)');
				sc.maxLength=10;
				sc.disabled=true;


				descell.appendChild(sc);


			}
		}
		else
		{
			if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
			{
				var sc=document.createElement("<INPUT type='text' disabled='true' name='effect_from" +i+"' id='effect_from" +i+"' value='"+effect_from[i]+"' maxlength='10'" +
						" size='10'  onkeypress='return calins(event,this)' onblur='validate(this);seteffect_from(this,"+i+")' >");


				descell.appendChild(sc);


			}
			else
			{
				var sc=document.createElement("input");
				sc.type="text";
				sc.name='effect_from' +i;
				sc.id='effect_from' +i;
				sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
				sc.size="10";

				sc.setAttribute('onkeypress','return calins(event,this)');
				sc.maxLength=10;


				descell.appendChild(sc);


			}
		}

		mycurrent_row.appendChild(descell);


		descell=document.createElement("TD");
		descell.setAttribute('align','left');
		// alert(items[j]);





		tbody.appendChild(mycurrent_row);
		document.getElementById('newno').value=i+1;

	}

	// document.leave_appl.CmdUpdate.disabled = false;
	document.leave_appl.CmdDelete.disabled = false;


	var cell=document.getElementById("divcmbpage");
	cell.style.display="block";
	var cell=document.getElementById("divpage");
	cell.style.display="block";
	cell.innerText= ' / ' +totalblock;
	if(page<totalblock)
	{
		var cell=document.getElementById("divnext");
		cell.style.display="block";
		try{cell.innerHTML="";}
		catch(e) {cell.innerText="";}
		var anc=document.createElement("A");
		var url="javascript:loadPage("+(page+1)+")";
		anc.href=url;
		// anc.setAttribute('style','text-decoratin:none');
		var txtedit=document.createTextNode("<<Next>>");
		anc.appendChild(txtedit);
		cell.appendChild(anc);
	}
	else
	{
		var cell=document.getElementById("divnext");
		cell.style.display="block";
		try{cell.innerHTML="";}
		catch(e) {cell.innerText="";}
	}
	if(page>1)
	{
		var cell=document.getElementById("divpre");
		cell.style.display="block";
		// cell.innerText='';
		try{cell.innerHTML="";}
		catch(e) {cell.innerText="";}
		var anc=document.createElement("A");
		var url="javascript:loadPage("+(page-1)+")";
		anc.href=url;
		var txtedit=document.createTextNode("<<Previous>>");
		anc.appendChild(txtedit);
		cell.appendChild(anc);
	}
	else
	{
		var cell=document.getElementById("divpre");
		cell.style.display="block";
		try{cell.innerHTML="";}
		catch(e) {cell.innerText="";}
	}


}
var setShempfn=function(){
	try{var tmp_id=this.id;
	// var fd=("effect_from"+tmp_id);
	// alert(tmp_id);
	var onj=document.getElementById("effect_from"+tmp_id);
	var dates=showCalendarControl(onj);
	if(dates.length==10)
	{
		onj.value=dates;
		effect_from[tmp_id]=dates;
	}
	}catch(e){}
	return true;
};


var my_blur_evt=function()
{
	db_verify(this);
	//alert("my id "+this.id);
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("empname"+index).value='';
		}
		else
			empname[index]=t.value;
		// alert(index+" val"+desig[index]);
	}

};
function validate(isField){

	splitDate = isField.value.split("/");
	if (splitDate[2] && splitDate[2].length == 2){
		splitDate[2] = "20"+splitDate[2];
	}
	refDate = new Date(splitDate[1]+"/"+splitDate[0]+"/"+splitDate[2]);
	if (splitDate[1] < 1 || splitDate[1] > 12 || refDate.getDate() != splitDate[0] || splitDate[2].length != 4 || (!/^20/.test(splitDate[2])))
	{
		alert("Please Enter A Valid Date");
		isField.value = "";

	}
	else
	{

		var date_value=isField.value;

		var d = new Date();
		var curr_date = d.getDate();
		var curr_month = d.getMonth();
		var curr_year = d.getFullYear();
		var cur_date=(curr_date + "/" + curr_month 
				+ "/" + curr_year);





		if(cur_date<date_value)

		{
			alert("The Date value should not exceed the current Date");
			isField.value = "";
		}

	}
}
function purpose_enable() {
	var may_purpose = document.leave_appl.leave_purp.value;

	if (may_purpose != "OTH") {
		var leva = document.getElementById("purpose_oth");
		leva.style.display = 'none';
		document.leave_appl.purpose_other.disabled = true;
	} else {
		var leva = document.getElementById("purpose_oth");
		leva.style.display = 'block';
		document.leave_appl.purpose_other.disabled = false;

	}

}




function purpose_disabled()
{
	var leva = document.getElementById("purpose_oth");
	leva.style.display = 'none';
	document.leave_appl.leave_purp.selectedIndex = 0;
}

function cert_enable() {
	var cer_req = "";
	for ( var i = 0; i < document.leave_appl.cert_req.length; i++) {
		if (document.leave_appl.cert_req[i].checked == true) {
			cer_req = document.leave_appl.cert_req[i].value;
		}
	}

	if (cer_req != "Y") {
		var leva = document.getElementById("cert_div");
		leva.style.display = 'block';
		document.leave_appl.cert.disabled = true;
	} else {
		var leva = document.getElementById("cert_div");
		leva.style.display = 'none';
		document.leave_appl.cert.disabled = false;

	}

}

function cert_disable() {

	var leva = document.getElementById("cert_div");
	leva.style.display = 'none';
	document.leave_appl.cert.disabled = true;

}function clearAll() {
location.reload(true);
//	document.getElementById('eid').value = "";
//
//	document.getElementById('ename').value = "";
//	document.getElementById('designation').value = "";
//	document.leave_appl.department.selectedIndex = 0;
//	// document.leave_appl.off_deput.selectedIndex = 0;
//	document.leave_appl.leave_id.value = "";
//
//	document.leave_appl.days_prf.value = "";
//	document.leave_appl.leave_purp.selectedIndex = 0;
//	document.leave_appl.days_suff.value = "";
//	document.leave_appl.add1.value = "";
//	document.leave_appl.add2.value = "";
//	document.leave_appl.add3.value = "";
//
//	document.leave_appl.appldate.value = "";
//	document.leave_appl.phno.value = "";
//	document.leave_appl.leave_cutoff.value = "";
//	document.leave_appl.purpose_other.value = "";
//	document.leave_appl.slno.value = "";
////	document.leave_appl.frm_sess.selectedIndex = 0;
////	document.leave_appl.to_sess.selectedIndex = 0;
//	purpose_disabled();
//	cert_disable();
//	var cmbpage = document.getElementById("cmbpage");
//
//	try {
//		cmbpage.innerHTML = "";
//	} catch (e) {
//		cmbpage.innerText = "";
//	}
//	var tbody=document.getElementById("tb");
//	try{tbody.innerHTML="";}
//	catch(e) {tbody.innerText="";}
//	checkbox=null;
//	empid=null;
//	empname=null;
//	desig=null;
//	effect_from=null;
//
//	checkbox=new Array();
//	empid=new Array();
//	empname=new Array();
//	desig=new Array();
//	effect_from=new Array();




	// document.leave_appl.CmdUpdate.disabled = true;
	// document.leave_appl.CmdDelete.disabled = true;

}


function db_verify() {

	// alert("Inside db_verify");

	var eid1 = document.leave_appl.eid.value;
	var effect_from=new Array();

	// alert(days_value);
	for(var i=0;i<checkbox.length;i++){
		// alert("inside for");


		if(document.getElementsByName("sel")[i].checked==true)
		{


			var	surl=empname[i];
			var	surl1=effect_date[i];
			var	surl2=desg_id[i];
			document.getElementById("effect_from"+i).value="";
			document.getElementById("desig"+i).value="";
			// var surl1=surl1+'&desig='+desig[i];


			// alert(surl);

			// document.getElementsByName("desig[i]").value=surl;
			// alert(effect_from[i]);

		}



	}


	url = "../../../../hrm_leave_appl_updations?command=db_verify"
		+"&date_frm="+surl
		+"&date_to="+surl1 
		+"&off_deput="+surl2
		+"&eid1="+eid1;
//	alert(url);
	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		processResponse(req);
	};
	req.send(null);


}
var keypress=function(event){
	var key;
	try{
		
		 key=(typeof event!='undefined')?window.event.keyCode:e.keyCode;
	}catch(g)
	{
		//key=(typeof e!='undefined')?window.event.charCode:e.charCode;
	}

	return calins(key,this);
};
var foucs=function(){
	vDateType='3';
};

function DeleteEmp(){



	var i=0,kk=0,mm=0;
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	// if(newno==0)oldno+__pagination;
	var j=0,k=0;
	for(j=oldno;(j<checkbox.length && k<newno);j++)
	{k++;
	if(checkbox[j]==false){
		try{var fd=("desg_id"+j).toString();
		var onj=document.getElementById(fd);
		desg_id[j]=onj.value;
		}catch(e){

		}
	}
	}
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(j=0;j<kk;j++){
			for(var n=0;n<checkbox.length;n++){
				if(checkbox[n]==true)
				{
					checkbox.splice(n, 1);
					empid.splice(n,1);
					empname.splice(n,1);
					desig.splice(n,1);
					effect_from.splice(n,1);
					i=0;
				}
			}
			i=0;
			mm++;
			// alert("MM "+mm+" KK "+kk);
			if(mm==kk){
				var tbody=document.getElementById("tb");
				// alert(tbody.innerHTML);
				try{tbody.innerHTML="";}
				catch(e) {tbody.innerText="";}
				// alert(tbody.innerHTML);
				s=0;
				items1=new Array();
				items2=new Array();
				items3=new Array();
				items4=new Array();
				items5=new Array();

				for(i=0;i<empid.length;i++)
				{
					var items=new Array();
					items1[i]=empid[i];
					items2[i]=empname[i];
					items3[i]=desig[i];
					items5[i]=false;


				}                            
				totalblock=0;
				if(checkbox.length>0)
				{
					totalblock=parseInt(checkbox.length/__pagination);
					if(checkbox.length%__pagination!=0)
					{
						totalblock=totalblock+1;
					}
					var cmbpage=document.getElementById("cmbpage");
					try{ cmbpage.innerHTML="";
					}catch(e){
						cmbpage.innerText="";
					}
					for(i=1;i<=totalblock;i++)
					{
						var option=document.createElement("OPTION");
						option.text=i;
						option.value=i;
						try
						{
							cmbpage.add(option);
						}catch(errorObject)
						{
							cmbpage.add(option,null);
						}
					}                                  
					loadPage(1);
				}
			}
		}

	}

	else{
		alert("Select Leave Type");	
	}
}


function purpose_enable_new()
{



	if (document.leave_appl.cet[0].checked == true)
	{
		var leva = document.getElementById("mc_need");
		leva.style.display = 'block';	
	}
	else
	{
		var leva = document.getElementById("mc_need");
		leva.style.display = 'none';	
	}



}


function Validate_date_3(){
	var dt=document.getElementById("txt1");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
	//start
	var appl_date=dt.value;
	var cur_dt=new Date();

	var to_dtdf=parseInt(cur_dt.getDate(),10);
	var to_mt=parseInt(cur_dt.getMonth()+1,10);
	var to_yr=parseInt(cur_dt.getFullYear(),10);
	var new_val=to_dtdf+"/"+to_mt+"/"+to_yr;
	//var cut_off_dt=document.leave_appl.lev_cutof.value;

	var compar= getTransport();
	if (compar == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//var eid1 = document.leave_appl.eid.value;
	//selectedleave=sele_val.join();
	//if((cut_off_dt!="")&& (appl_date!="")){
	var urlhh="";
	//if(global_date_picker="to_be"){
		urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+appl_date +"&appl_date="+ new_val;
	//}
	//else
	//{
		//urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+new_val +"&appl_date="+appl_date;
	//}

	compar.onreadystatechange = function() {
		if (compar.readyState == 4) {
//			document.body.style.cursor = "default";				 		
//			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
//				document.getElementById("PHPDATA").style.display  = "none";
				var re = compar.responseXML.getElementsByTagName("response")[0];
				var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
				var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
				if (flag == "failure") {
					//alert("Leave Application Date Compare process Failure!");
				} else if (flag == "Success") 
				{
					if(cmd=="compare")
					{
						var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
						//alert(document.getElementById("script_cond")[0].checked==true);
						var radiosel_obj=document.getElementsByName("script_cond");
						if(radiosel_obj[1].checked==true){
							
							if(state!="ok")
							{
								
							}
							else
							{
								document.getElementById("txt1").value="";
								document.getElementById("txt2").value="";
								document.getElementById("txt3").value="";
								alert("Please Enter Correct Date related with your Leave Period  pertains");
							}
						}
						else if(radiosel_obj[0].checked==true)
							{
						
							if(state=="ok")
							{
								
							}
							else
							{
								document.getElementById("txt1").value="";
								document.getElementById("txt2").value="";
								document.getElementById("txt3").value="";
								alert("Please Enter Correct Date related with your Leave Period  pertains");
							}
							
						}
						
					}
				}
			}
//			else
//				{
//				document.getElementById("PHPDATA").style.display  = "none";
//				}
		}
//		else
//		{
//			document.body.style.cursor = "wait";
//
//			document.getElementById("PHPDATA").style.display  = "block";
//			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//			document.getElementById("PHPDATA").innerHTML=temp;
//		}
	};
	compar.open("GET", urlhh, true);
	if(isDate(dt.value)==true)
		{
	compar.send(null);	
		}
	//}
	
	//end
	
	
		if(document.leave_appl.txt2.value!="")
		{
			fir_date();
			//total(this);
		}
	
	return true;
}
function load_added_date()
{
	//alert("new date loaded method calling");
	var department=document.leave_appl.department.value;
	//var slno=document.leave_appl.slno.value;
	//var leave_id=document.leave_appl.leave_id.value;

	//var prelaid1 ;
	// = document.leave_appl.loan_id.value;
	//if(department.length>0){
		// url =
		// "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var ls=new Array();
		ls=department.split("-");
	url = "../../../../hrm_leave_appl_updations?command=load_added_date&leave_ids="+ls[0]+"&sl_nos="+ls[1];
//alert(url);
	var reqnew1 = getTransport();
	reqnew1.open("GET", url, true);
	reqnew1.onreadystatechange = function()
	{
		if (reqnew1.readyState == 4) 
		{
//			document.body.style.cursor = "default";				 		
//			document.getElementById("PHPDATA").innerHTML="";
			if (reqnew1.status == 200) 
			{		

				//alert("status ok");	
				var re = reqnew1.responseXML
				.getElementsByTagName("response")[0];

				var flag = re.getElementsByTagName("status")[0].firstChild.nodeValue;
				var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
			//	alert("cmd  "+cmd);
				if (flag == "fail") {
					alert("Date Calculation Failure! Please give correct Format.");

				} else if (flag == "success") {
					if(cmd=="load_added_date")
					{
						//alert(re.getElementsByTagName("new_date")[0].firstChild.nodeValue);
						document.getElementById("txt1").value=re.getElementsByTagName("new_date")[0].firstChild.nodeValue;
						document.getElementById("txt1").disabled=true;
					}
				}
			}


		}
		
	};
	reqnew1.send(null);
}
function call_load_trn_data()
{

	
	var arr_len= leave_type_ext.length;
	if(arr_len==0)
		{
		alert("Your Requested Leave Entries are Already Comformed!");
		var leva = document.getElementById("req_leave");
		leva.style.display = 'block';	
		var leva = document.getElementById("req_leave_new");
		leva.style.display = 'none';	
		//load leave type
		var already="";
		document.getElementsByName("script_cond")[0].disabled=true;
		document.getElementsByName("script_cond")[1].disabled=true;
	//	alert("no array length"); 
		opt_load("leave_type",already);
		document.getElementById('txt1').value="";
		document.getElementById('txt1').disabled=false;
		//load_added_date();
		 
		}
	else
		{
		//alert("this employee have so many values");
		
		
		//alert("arr_lenv         "+arr_len);
		
		
			var leva = document.getElementById("req_leave");
			leva.style.display = 'block';
			var leva = document.getElementById("req_leave_new");
			leva.style.display = 'none';
		
			
			for(var i=0;i<already_load.length;i++)
				{
				already_load.pop();
				}
		//	alert("new already_load  "+already_load.join());
			
		for(var i=0;i<arr_len;i++)
			{
//alert("inner for loop");

			
			
			
			
			try {
				var tbllen=0;
				tbllen = document.getElementById('tb').rows.length;
				var currRow = document.getElementById("tb").rows.length;
				//var currColumns=document.getElementById("tb").getElementsByTagName("tr").length;
				var tlist = document.getElementById("tb");
				var idfor =i;
			//	alert("id base "+idfor);
//				try
//				{
//					var idfor =parseInt( parseInt(tbllen) - 1);
//					var no=lev_ty.length;			
//					var tmp=lev_ty[parseInt(no)-1];			
//					var lm=tmp.length;			
//					var bb=tmp.substring(lm-1, lm);			
//					idfor=parseInt(bb)+1;			
//					lengthwas=0;
//				}
//				catch(f)
//				{
//				}
//				lengthwas=idfor;	
//				document.forms["leave_appl"].elements["frm_date" + idfor].value=leave_type_frm_dt[idfor];
//				document.forms["leave_appl"].elements["nofdays" + idfor].value=leave_type_no_of[idfor];
//				document.forms["leave_appl"].elements["to_date" + idfor].value=leave_type_to_dt[idfor];
//				document.forms["leave_appl"].elements["frm_sess"+idfor].value=leave_sess_frm_dt[idfor];
//				document.forms["leave_appl"].elements["to_sess"+idfor].value=leave_sess_to_dt[idfor];
				
				
				var tr = document.createElement("tr");
				var td = document.createElement("TD");
				var chk = document.createElement("input");
				chk.type = "radio";
				chk.name = "chk" ;//+ idfor;
				chk.id = "chk" + idfor;
				chk.onclick =conform_pro;
				td.appendChild(chk);
				//alert("pass by hidden "+leave_type_ext[idfor]);
				var chk4 = document.createElement("input");
				chk4.type = "hidden";
				chk4.name = "leave_id" + idfor;
				chk4.id ="leave_id" + idfor;
				chk4.value=leave_type_ext[idfor];
				td.appendChild(chk4);
				
				//tr.appendChild(td);

				//chk_ar.push(chk.id);
				var td1 = document.createElement("TD");
				var sele =document.createTextNode(leave_value[idfor]);
				//sele.name = "leave_type" + idfor;
			//	sele.id = "leave_type" + idfor;
				
				//alert(leave_value[idfor]);
				//sele.value=leave_value[idfor];
				//sele.innerHTML="Select";

				td1.appendChild(sele);
				tr.appendChild(td1);
				//lev_ty.push(sele.id);
				var td2 = document.createElement("TD");
				var frm_date = document.createTextNode(leave_type_frm_dt[idfor]+"  :  "+leave_sess_frm_dt[idfor]);
				//frm_date.type = "text";
				//frm_date.name = "frm_date" + idfor;
				//frm_date.id = "frm_date" + idfor;
				//frm_date.value="";
				//frm_date.maxLength="10";
				//frm_date.onblur=dt_validate;
				//onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);"
				//frm_date.onfocus=foucs;  //"javascript:vDateType='3'; ";
				//frm_date.onkeypress=keypress; //"return calins(event,this);";
				//frm_date.disabled = "true";
				td2.appendChild(frm_date);
				//frm_dt.push(frm_date.id);
				var image = document.createElement("img");
				image.src = "../../../../images/calendr3.gif";
				image.id=idfor;
				//image.onclick = setShempfn;
				//td2.appendChild(image);			
				var BR1 = document.createElement("BR");
				//td2.appendChild(BR1);			
				var Session_f = document.createTextNode("Session From :");
				//td2.appendChild(Session_f);
				var radioinput = document.createElement("select");			
				radioinput.name="frm_sess"+idfor;
				radioinput.id="frm_sess"+idfor;
				//frm_sess_ar.push(radioinput.id);			
				var opt = document.createElement("option");
				opt.text='FN';
				opt.value='FN';
				if( brow=="nets")
				{
					opt.setAttribute('value','FN');
					opt.innerHTML ='FN';
					radioinput.appendChild(opt);

				}else if(brow=="iex")
				{

					var y = new Option();
					y.value='FN';
					y.text ='FN';
					try
					{
						radioinput.add(y);
					}
					catch(errorObject)
					{
						radioinput.add(y,null);
					}
				}			
				var opt1 = document.createElement("option");
				opt1.text='AN';
				opt1.value='AN';
				if( brow=="nets")
				{
					opt1.setAttribute('value','AN');
					opt1.innerHTML ='AN';
					radioinput.appendChild(opt1);

				}else if(brow=="iex")
				{

					var y1 = new Option();
					y1.value='AN';
					y1.text ='AN';
					try
					{
						radioinput.add(y1);
					}
					catch(errorObject)
					{
						radioinput.add(y1,null);
					}
				}

				//td2.appendChild(radioinput);			
				tr.appendChild(td2);
				var td3 = document.createElement("TD"); 
				var nofdays = document.createTextNode(leave_type_no_of[idfor]);
				//nofdays.type = "text";
				//nofdays.name = "nofdays" + idfor;
				//nofdays.id = "nofdays" + idfor;
				//nofdays.onblur=mk_date;
				//nofdays.onkeypress  = onkeyprs;			
				//nofdays.maxLength = "3";
				td3.appendChild(nofdays);
				tr.appendChild(td3);
				//noofdy.push(nofdays.id);
				var td4 = document.createElement("TD");
				var frm_dte =document.createTextNode(leave_type_to_dt[idfor]+"  :  "+leave_sess_to_dt[idfor]);
				//frm_dte.type = "text";
				//frm_dte.name = "to_date" + idfor;
				//frm_dte.id = "to_date" + idfor;
				//frm_dte.value="";
				//frm_dte.disabled = "true";
				td4.appendChild(frm_dte);
				//to_dt.push(frm_dte.id);
				var imge = new Image();
				imge.src = "../../../../images/calendr3.gif";
				imge.id=idfor;
				//imge.onclick = setShempfn1;	
				//td4.appendChild(imge);			
				var BR = document.createElement("BR");
				//td4.appendChild(BR);			
				var Session_t = document.createTextNode("Session To :");
				//td4.appendChild(Session_t);
				var radioinput2 = document.createElement("select");			
				radioinput2.name="to_sess"+idfor;
				radioinput2.id="to_sess"+idfor;
				//to_sess_ar.push(radioinput2.id);			
				var opt2 = document.createElement("option");
				opt2.text='AN';
				opt2.value='AN';
				if( brow=="nets")
				{
					opt2.setAttribute('value','AN');
					opt2.innerHTML ='AN';
					radioinput2.appendChild(opt2);

				}else if(brow=="iex")
				{
					var y2 = new Option();
					y2.value='AN';
					y2.text ='AN';
					try
					{
						radioinput2.add(y2);
					}
					catch(errorObject)
					{
						radioinput2.add(y2,null);
					}
				}

				var opt3 = document.createElement("option");
				opt3.text='FN';
				opt3.value='FN';
				if( brow=="nets")
				{
					opt3.setAttribute('value','FN');
					opt3.innerHTML ='FN';
					radioinput2.appendChild(opt3);

				}else if(brow=="iex")
				{

					var y5 = new Option();
					y5.value='FN';
					y5.text ='FN';
					try
					{
						radioinput2.add(y5);
					}
					catch(errorObject)
					{
						radioinput2.add(y5,null);
					}
				}			
				//td4.appendChild(radioinput2);		
				tr.appendChild(td4);
				if(brow=="iex")
				{

					var vartab = tlist.insertRow(-1);

					//vartab.appendChild(td);
					vartab.appendChild(td1);
					vartab.appendChild(td2);
					vartab.appendChild(td3);
					vartab.appendChild(td4);

				}else
				{
					tlist.appendChild(tr);
				}
var alreadyloaded="";


				
				opt_id="leave_type" + idfor;

				var new_arrivel=leave_type_ext[idfor];
				new_arrivel="'"+new_arrivel+"'";

				
				already_load.push(new_arrivel);
				
				//alert('already_load   '+already_load.join());
			} catch (errt) {
//alert(errt);
			}
			
			
			
			}
		strr="";
		 strr=already_load.join();
		opt_load("leave_type",strr);
		load_added_date();
//		else
//		{
//			
//		}
		

		
		}
	}


function opt_load(opt_id,alreadyloaded)
{
	var eid1 = document.leave_appl.eid.value;
	var department=document.leave_appl.department.value;
	//var slno=document.leave_appl.slno.value;
	//var leave_id=document.leave_appl.leave_id.value;

	//var prelaid1 ;
	// = document.leave_appl.loan_id.value;
	//if(department.length>0){
		// url =
		// "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var ls=new Array();
		ls=department.split("-");
	
	if(eid1!=""){
	url = "../../../../hrm_leave_appl_updations?command=load_leave_new&empid=" + eid1+"&alreadyloaded="+alreadyloaded+"&leave_ids="+ls[0]+"&sl_nos="+ls[1];
//alert(url);
	var reqnew1 = getTransport();
	reqnew1.open("GET", url, true);
	reqnew1.onreadystatechange = function()
	{
		if (reqnew1.readyState == 4) 
		{
//			document.body.style.cursor = "default";				 		
//			document.getElementById("PHPDATA").innerHTML="";
			if (reqnew1.status == 200) 
			{	
//				document.getElementById("PHPDATA").style.display  = "none";
				var des=document.getElementById(opt_id);
				try
				{
					des.innerHTML="";
				}catch(ds)
				{
					des.innerText="";
				}
				//des.length=1;
				var opt = document.createElement("option");
				if( brow=="nets")
				{
					opt.setAttribute('value','0');
					opt.innerHTML ="--Select--";
					document.forms["leave_appl"].elements[opt_id].appendChild(opt);

				}else if(brow=="iex")
				{

					var y = new Option();
					y.value='0';
					y.text ="--Select--";
					try
					{
						des.add(y,2);
					}
					catch(errorObject)
					{
						des.add(y,des.options[des.options.length]);
					}
				}
				var resval1 = reqnew1.responseXML.getElementsByTagName("response")[0];
				var res = resval1.getElementsByTagName("flag")[0].firstChild.nodeValue;
				var cnt = resval1.getElementsByTagName("cnt")[0].firstChild.nodeValue;

				var le=resval1.getElementsByTagName("LEAVE_TYPE_CODE").length;
//				if(parseInt(cnt)==0){
					if ((res == "Success") ) 
					{		
						
						try{
							for ( var i =0; i <le; i++) {

								var LEAVE_TYPE_CODE = resval1.getElementsByTagName("LEAVE_TYPE_CODE")[i].firstChild.nodeValue;
								var LEAVE_TYPE_NAME = resval1.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
								//alert("under for loop leave id"+LEAVE_TYPE_CODE);
								var opt = document.createElement("option");
								opt.text=LEAVE_TYPE_NAME;
								opt.value=LEAVE_TYPE_CODE;
								if( brow=="nets")
								{
									opt.setAttribute('value',LEAVE_TYPE_CODE);
									opt.innerHTML =LEAVE_TYPE_NAME;
									document.forms["leave_appl"].elements[opt_id].appendChild(opt);

								}else if(brow=="iex")
								{

									var y = new Option();
									y.value=LEAVE_TYPE_CODE;
									y.text =LEAVE_TYPE_NAME;
									try
									{
										des.add(y,2);
									}
									catch(errorObject)
									{
										des.add(y,des.options[des.options.length]);
									}
								}
							}									
						}catch(kkk)
						{
						}			

					}
					else if (res == "failure")
					{
						alert("Leave Type Loading failure!");
					}
//				}else
//				{
//					alert("This Employee Already Requested for Leave!");
//					//clearAll();
//				}
			}
//			else
//				{
//				document.getElementById("PHPDATA").style.display  = "none";
//				}
		}
//		else
//		{
//			document.body.style.cursor = "wait";
//
//			document.getElementById("PHPDATA").style.display  = "block";
//			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//			document.getElementById("PHPDATA").innerHTML=temp;
//		}

	};
	reqnew1.send(null);
	}
}


var conform_pro=function()
{
	//alert("data content " + this.id);
};

function Deleteleave()
{
	//alert("i am delete process done ");
	var ln=""; var local_id="";
	try{
	 ln=document.forms["leave_appl"].chk.length;
	 for(var i=0;i<ln;i++)
	 {
		 if(document.leave_appl.chk[i].checked==true)
		 {
			 //alert("i am selected");
			 local_id=document.leave_appl.chk[i].id;
		 }
	 }
	}
	catch(fs)
	{
		//alert(fs +" from fs ");
		//alert(" ln undefinded conform ");
		 local_id="chk0";
	}
	
	//document.forms["leave_appl"].chk.length;
	// alert('ln   '+ln);
	
//	 if(ln!="undefined")
//	 {
//		
//	 }
//	 else
//	 {
//		 
//	 }
	//alert("selected id was "+ local_id);
	if(local_id=="")
		{
		local_id="chk0";
		}
	//alert("selected id new was "+ local_id);
	var k=local_id.substring(local_id.length-1, local_id.length);
	for_checking=k;
	var leave_id_selec= document.getElementById("leave_id" + k).value;
//	alert("selected leave type id was  "+leave_id_selec);
	var department=document.leave_appl.department.value;
	//var slno=document.leave_appl.slno.value;
	//var leave_id=document.leave_appl.leave_id.value;

	//var prelaid1 ;
	// = document.leave_appl.loan_id.value;
	//if(department.length>0){
		// url =
		// "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var ls=new Array();
		ls=department.split("-");
	//var eid1 = document.leave_appl.eid.value;
	if(local_id!=""){
	url = "../../../../hrm_leave_appl_updations?command=delete_ext&leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec;
//alert(url);
	var reqnew1 = getTransport();
	reqnew1.open("GET", url, true);
	reqnew1.onreadystatechange = function()
	{
		if (reqnew1.readyState == 4) 
		{

			if (reqnew1.status == 200) 
			{	


				var resval1 = reqnew1.responseXML.getElementsByTagName("response")[0];
				var res = resval1.getElementsByTagName("status")[0].firstChild.nodeValue;
				var cnt = resval1.getElementsByTagName("command")[0].firstChild.nodeValue;
				if ((res == "success") ) 
				{		
					if(cnt=="delete_ext"){
						alert("The Entry for the Leave type  "+leave_value[k]+"has been Deleted Successfully");

						callServer('Get','null');
					}
				}else
				{
					alert("delete process failure !");
				}



			}

		}


	};
	reqnew1.send(null);
	}

	
}

function conform()
{
	//alert("i am conform process done");
	
	//var ln=document.forms["leave_appl"].chk.length;
	var ln=""; var local_id="";
	try{
	 ln=document.forms["leave_appl"].chk.length;
	 for(var i=0;i<ln;i++)
	 {
		 if(document.leave_appl.chk[i].checked==true)
		 {
			 //alert("i am selected");
			 local_id=document.leave_appl.chk[i].id;
		 }
	 }
	}
	catch(fs)
	{
//		alert(fs +" from fs ");
//		alert(" ln undefinded conform ");
//		 local_id="chk0";
	}
//	alert("selected id was "+ local_id);
	if(local_id=="")
		{
		local_id="chk0";
		}
	//alert("selected id new was "+ local_id);
	var k=local_id.substring(local_id.length-1, local_id.length);
	
	var leave_id_selec= document.getElementById("leave_id" + k).value;
	//alert("selected leave type id was  "+leave_id_selec);
	var department=document.leave_appl.department.value;
	//var slno=document.leave_appl.slno.value;
	//var leave_id=document.leave_appl.leave_id.value;

	//var prelaid1 ;
	// = document.leave_appl.loan_id.value;
	//if(department.length>0){
		// url =
		// "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var ls=new Array();
		ls=department.split("-");
	//var eid1 = document.leave_appl.eid.value;
	if(local_id!=""){
		
		if(edited_done=="made")
			{
			
			url = "../../../../hrm_leave_appl_updations?command=conform&leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec+"&frm_dt="+edited_value[0]+"&frm_sess="+edited_value[3]+"&to_sess="+edited_value[4]+"&no_of_days="+edited_value[1]+"&to_date="+edited_value[2]+"&edited_done=yes";
			}else
				{
				url = "../../../../hrm_leave_appl_updations?command=conform&leave_ids="+ls[0]+"&sl_nos="+ls[1]+"&leave_id_selec="+leave_id_selec+"&edited_done=no";
				}
	
//alert(url);
	var reqnew1 = getTransport();
	reqnew1.open("GET", url, true);
	reqnew1.onreadystatechange = function()
	{
		if (reqnew1.readyState == 4) 
		{

			if (reqnew1.status == 200) 
			{	


				var resval1 = reqnew1.responseXML.getElementsByTagName("response")[0];
				var res = resval1.getElementsByTagName("status")[0].firstChild.nodeValue;
				var cnt = resval1.getElementsByTagName("command")[0].firstChild.nodeValue;
				if ((res == "success") ) 
				{		
					if(cnt=="conform"){
						alert("The Entry for the Leave type  "+leave_value[k]+"has been confirmed Successfully");

						callServer('Get','null');
					}
				}else
				{
					alert("conform process failure !");
				}



			}

		}


	};
	reqnew1.send(null);
	}

	
}

function Edit_leave()
{
	//alert("edit process done here");
	document.getElementsByName("script_cond")[0].disabled=true;
	document.getElementsByName("script_cond")[1].disabled=true;
	
	var ln;var local_id="";//=document.forms["leave_appl"].chk.length;
	//document.forms["leave_appl"].chk.length;
	//alert('ln   '+ln);
	try{
		 ln=document.forms["leave_appl"].chk.length;
		 for(var i=0;i<ln;i++)
		 {
			 if(document.leave_appl.chk[i].checked==true)
			 {
				 //alert("i am selected");
				 local_id=document.leave_appl.chk[i].id;
			 }
		 }
		}
		catch(fs)
		{
//			alert(fs +" from fs ");
//			alert(" ln undefinded conform ");
//			 local_id="chk0";
		}
//		alert("selected id was "+ local_id);
		if(local_id=="")
			{
			local_id="chk0";
			}
	//alert(local_id  +"  local_id  ");
	//alert("selected id was "+ local_id);
	var k=local_id.substring(parseInt(local_id.length)-1, local_id.length);
	//alert("k     " + k);
	var leave_id_selec= document.getElementById("leave_id" + k).value;
	//alert(leave_id_selec);
	//alert("selected leave type id was  "+leave_id_selec);
//	var leave_type_ext= new Array();
//	var leave_type_frm_dt= new Array();
//	var leave_type_no_of= new Array();
//	var leave_type_to_dt= new Array();
//	var leave_sess_frm_dt= new Array();
//	var leave_sess_to_dt= new Array();
//	var already_load=new Array();
//	var leave_value=new Array();
	
	var frm_date_val=leave_type_frm_dt[k];
	var no_of_days=leave_type_no_of[k];
	var to_date_val=leave_type_to_dt[k];
	var frm_sess_val=leave_sess_frm_dt[k];
	var to_ses_val=leave_sess_to_dt[k];
	//alert("selected frm_date_val "+frm_date_val+"   no_of_days   "+no_of_days +"    to_date_val  "+to_date_val+"     frm_sess_val    "+frm_sess_val+"        to_ses_val   "+to_ses_val);
			
	try
	{
		var lj=document.getElementById('tb').getElementsByTagName('tr')[k].getElementsByTagName('td').length;
	for(var i=0;i<3;i++)
	{
		//alert(i);
		var lj=document.getElementById('tb').getElementsByTagName('tr')[k].getElementsByTagName('td').length;
		//alert("tr length "+document.getElementById('tb').getElementsByTagName('tr')[k].getElementsByTagName('td').length);
	var myTD=document.getElementById('tb').getElementsByTagName('tr')[k].getElementsByTagName('td')[parseInt(lj)-1];
	//alert(myTD);
	myTD.parentNode.removeChild(myTD);
	}
	
	
	
	var tbllen=0;
	tbllen = document.getElementById('tb').rows.length;
	var currRow = document.getElementById("tb").rows.length;
	var currColumns=document.getElementById("tb").getElementsByTagName("td").length;
	var tlist = document.getElementById("tb");

	var tr = document.getElementById('tb').getElementsByTagName('tr')[k];
	idfor=parseInt(k)+1;
	var td2 = document.createElement("TD");
	var frm_date = document.createElement("input");
	frm_date.type = "text";
	frm_date.name = "frm_date" + idfor;
	frm_date.id = "frm_date" + idfor;
	frm_date.value=frm_date_val;
	frm_date.maxLength="10";
	frm_date.onfocus=foucs;
	frm_date.onkeypress=keypress;
	frm_date.onblur=dt_validate;
	//frm_date.onblur=dt_validate;
	//onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);"
	//frm_date.onfocus=foucs;  //"javascript:vDateType='3'; ";
	//frm_date.onkeypress=keypress; //"return calins(event,this);";
	//frm_date.disabled = "true";
	td2.appendChild(frm_date);
	//frm_dt.push(frm_date.id);
	var image = document.createElement("img");
	image.src = "../../../../images/calendr3.gif";
	image.id=idfor;
	//image.onclick = setShempfn;
	//td2.appendChild(image);			
	var BR1 = document.createElement("BR");
	td2.appendChild(BR1);			
	var Session_f = document.createTextNode("Session From :");
	td2.appendChild(Session_f);
	var radioinput = document.createElement("select");			
	radioinput.name="frm_sess"+idfor;
	radioinput.id="frm_sess"+idfor;
	//frm_sess_ar.push(radioinput.id);			
	var opt = document.createElement("option");
	opt.text='FN';
	opt.value='FN';
	if( brow=="nets")
	{
		opt.setAttribute('value','FN');
		opt.innerHTML ='FN';
		radioinput.appendChild(opt);

	}else if(brow=="iex")
	{

		var y = new Option();
		y.value='FN';
		y.text ='FN';
		try
		{
			radioinput.add(y);
		}
		catch(errorObject)
		{
			radioinput.add(y,null);
		}
	}			
	var opt1 = document.createElement("option");
	opt1.text='AN';
	opt1.value='AN';
	if( brow=="nets")
	{
		opt1.setAttribute('value','AN');
		opt1.innerHTML ='AN';
		radioinput.appendChild(opt1);

	}else if(brow=="iex")
	{

		var y1 = new Option();
		y1.value='AN';
		y1.text ='AN';
		try
		{
			radioinput.add(y1);
		}
		catch(errorObject)
		{
			radioinput.add(y1,null);
		}
	}

	td2.appendChild(radioinput);			
	tr.appendChild(td2);
	var td3 = document.createElement("TD");
	var nofdays = document.createElement("input");
	nofdays.type = "text";
	nofdays.name = "nofdays" + idfor;
	nofdays.id = "nofdays" + idfor;
	nofdays.value=no_of_days;
	nofdays.onblur=mk_date;
	nofdays.onkeypress  = onkeyprs;			
	nofdays.maxLength = "4";
	td3.appendChild(nofdays);
	tr.appendChild(td3);
	//noofdy.push(nofdays.id);
	var td4 = document.createElement("TD");
	var frm_dte = document.createElement("input");
	frm_dte.type = "text";
	frm_dte.name = "to_date" + idfor;
	frm_dte.id = "to_date" + idfor;
	frm_dte.value=to_date_val;
	frm_dte.maxLength="10";
	frm_dte.onfocus=foucs;
	frm_dte.onkeypress=keypress;
	frm_dte.disabled = "true";
	td4.appendChild(frm_dte);
	//to_dt.push(frm_dte.id);
	var imge = new Image();
	imge.src = "../../../../images/calendr3.gif";
	imge.id=idfor;
	//imge.onclick = setShempfn1;	
	//td4.appendChild(imge);			
	var BR = document.createElement("BR");
	td4.appendChild(BR);			
	var Session_t = document.createTextNode("Session To :");
	td4.appendChild(Session_t);
	var radioinput2 = document.createElement("select");			
	radioinput2.name="to_sess"+idfor;
	radioinput2.id="to_sess"+idfor;
	//to_sess_ar.push(radioinput2.id);			
	var opt2 = document.createElement("option");
	opt2.text='AN';
	opt2.value='AN';
	if( brow=="nets")
	{
		opt2.setAttribute('value','AN');
		opt2.innerHTML ='AN';
		radioinput2.appendChild(opt2);

	}else if(brow=="iex")
	{
		var y2 = new Option();
		y2.value='AN';
		y2.text ='AN';
		try
		{
			radioinput2.add(y2);
		}
		catch(errorObject)
		{
			radioinput2.add(y2,null);
		}
	}

	var opt3 = document.createElement("option");
	opt3.text='FN';
	opt3.value='FN';
	if( brow=="nets")
	{
		opt3.setAttribute('value','FN');
		opt3.innerHTML ='FN';
		radioinput2.appendChild(opt3);

	}else if(brow=="iex")
	{

		var y5 = new Option();
		y5.value='FN';
		y5.text ='FN';
		try
		{
			radioinput2.add(y5);
		}
		catch(errorObject)
		{
			radioinput2.add(y5,null);
		}
	}			
	td4.appendChild(radioinput2);		
	tr.appendChild(td4);
	document.getElementById("frm_sess"+idfor).value=frm_sess_val;
	document.getElementById("to_sess"+idfor).value=to_ses_val;
	
	//edited_done="made";
	}
	catch(g)
	{
		//alert(g);
	}
	
	
	
	
//	if(brow=="iex")
//	{
//
//		var vartab = tlist.insertRow(-1);
//
//		vartab.appendChild(td);
//		vartab.appendChild(td1);
//		vartab.appendChild(td2);
//		vartab.appendChild(td3);
//		vartab.appendChild(td4);
//
//	}else
//	{
//		tlist.appendChild(tr);
//	}


}


var onkeyprs=function(){
	try{
		var unicode = event.charCode ? event.charCode : event.keyCode;
		if (unicode == 13) {		
			return true;

		}
		if (unicode != 8 && unicode != 9) {
			if (unicode < 48 || unicode > 57)
				return false;
		}
	}catch(d){}
};


self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);
//start

//alert('hai com js');
var __pagination=5;
//********************  Year Constant Range *****************************
var _Service_Period_Beg_Year=1966;

/*function mouseclick()
{
 if(event.button==2)
 {
   alert('Premission denied to right click');
      return false;
  }
}
window.onmousedown=mouseclick;
window.onmouseclick=mouseclick;
document.onmousedown=mouseclick;
document.onmouseclick=mouseclick;
*/

//***********************disable the right mouse click*****************************

//for temporary purpose it has been commented

var message="Permission denied to right click";

function clickIE4(){
	if (event.button==2){
		//alert(message);
		return false;
	}
}

function clickNS4(e){
	if (document.layers||document.getElementById&&!document.all){
		if (e.which==2||e.which==3){
			//alert(message);
			return false;
		}
	}
}


//upto these

if (document.layers){
	document.captureEvents(Event.MOUSEDOWN);
	document.onmousedown=clickNS4;
}
else if (document.all&&!document.getElementById){
	document.onmousedown=clickIE4;
}

document.oncontextmenu=new Function("alert(message);return false")
//***********************************************************************************

//****************************disable the content copy**********************
/*function onKeyDown(event) {
// current pressed key
var unicode=event.charCode? event.charCode : event.keyCode;
var pressedKey = String.fromCharCode(unicode).toLowerCase();

if (event.ctrlKey && (unicode == 67 || unicode == 99)) 
{

  // disable key press porcessing
  alert("Permission denied to copy the content");
  typeof event.which == 'undefined' ? event.keyCode == 0 : event.which == 0;

  event.returnValue = false;

  //return false;
}

} 

*/
//********************************************************************************
//*********************  change the cursor *************************************8
function mousewait()
{

	alert('please wait......');
	return false;
	//status="please wait...";
}
function mousewait1()
{

	status= 'please wait......';
	return false;
	//status="please wait...";
}

function startwaiting(frm)
{
	//alert(frm.elements);
	// if( frm.elements!=null)
	{

		for(i=0;i<frm.elements.length;i++)
		{
			if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
				frm.elements[i].style.cursor='wait';
			//document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
		}
	}
	document.body.style.cursor='wait';

	//document.onmousedown=mousewait;
	//document.onclick=mousewait;
}

function statuswaiting(frm)
{
	//if(frm.elements!='undefined' && frm.elements!=null)
	for(i=0;i<frm.elements.length;i++)
	{
		if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
			frm.elements[i].style.cursor='wait';
		//document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
	}
	document.body.style.cursor='wait';

	//document.onmousedown=mousewait1;
	//document.onclick=mousewait1;
}


function stopwaiting(frm)
{
	//if( frm.elements!=null)
	for(i=0;i<frm.elements.length;i++)
	{
		if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
			frm.elements[i].style.cursor='default';
	}
	document.body.style.cursor='default';

	document.onmousedown=null;
	document.onclick=null;
	status= '';

}

//********************************************************************************

//This Coding for Date Validation and Checking     
function calins(e,t)
{
	var unicode=e;//.charCode? e.charCode : e.keyCode;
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

function checkcurdt(t)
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
			var dayobj = new Date(currentYear, currentMonth-1, currenDay);
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
			if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
						t.value="";
						t.focus();
						return false;
					}
				}

			}
			else if(dayobj.getMonth()+1!=currentMonth){
				alert("Enter Valid Month");
				t.value="";
				return false;   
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

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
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
		alert('Date format  should be (dd/mm/yyyy)');
		t.value="";
		//t.focus();
		return false;
	}
	//date_compare();
	return true;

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
			if(currentYear<1970)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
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

			if(currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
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
		alert('Date format  should be (dd/mm/yyyy)');
		t.value="";
		//t.focus();
		return false
	}

};

function getCurrentYear() {
	var year = new Date().getYear();
	if(year < 1900) year += 1900;
	return year;
}

function getCurrentMonth() {
	return new Date().getMonth() + 1;
} 

function getCurrentDay() {
	return new Date().getDate();
}


var dt_validate=function()
{
	
//alert("id "+this.id);
var cal=(this.id).toString();

var new_cal=cal.substring(cal.length-1,cal.length);
//alert("new call "+new_cal);
	var dt=document.getElementById(this.id);
	var frm_ddddd=document.getElementById(this.id).value;
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
	
	var appl_date=dt.value;
	var cur_dt=new Date();

	var to_dtrr=parseInt(cur_dt.getDate(),10);
	var to_mt=parseInt(cur_dt.getMonth()+1,10);
	var to_yr=parseInt(cur_dt.getFullYear(),10);
	var new_val=to_dtrr+"/"+to_mt+"/"+to_yr;
	//var cut_off_dt=document.leave_appl.lev_cutof.value;

	var compar= getTransport();
	if (compar == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//var eid1 = document.leave_appl.eid.value;
	//selectedleave=sele_val.join();
	//if((cut_off_dt!="")&& (appl_date!="")){
	var urlhh="";
	//if(global_date_picker="to_be"){
		urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+appl_date +"&appl_date="+ new_val;
	//}
	//else
	//{
		//urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+new_val +"&appl_date="+appl_date;
	//}

	compar.onreadystatechange = function() {
		if (compar.readyState == 4) {
//			document.body.style.cursor = "default";				 		
//			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
//				document.getElementById("PHPDATA").style.display  = "none";
				var re = compar.responseXML.getElementsByTagName("response")[0];
				var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
				var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
				if (flag == "failure") {
					//alert("Leave Application Date Compare process Failure!");
				} else if (flag == "Success") 
				{
					if(cmd=="compare")
					{
						var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
						//alert(document.getElementById("script_cond")[0].checked==true);
						var radiosel_obj=document.getElementsByName("script_cond");
						if(radiosel_obj[1].checked==true){
							
							if(state!="ok")
							{
								document.getElementById("to_date"+new_cal).value="";
								document.getElementById("nofdays"+new_cal).value="";
							}
							else
							{
								dt.value="";
								document.getElementById("to_date"+new_cal).value="";
								document.getElementById("nofdays"+new_cal).value="";
								alert("Please Enter Correct Date related with your Leave Period  pertains");
							}
						}
						else if(radiosel_obj[0].checked==true)
							{
						
							if(state=="ok")
							{
								document.getElementById("to_date"+new_cal).value="";
								document.getElementById("nofdays"+new_cal).value="";
							}
							else
							{
								dt.value="";
								document.getElementById("to_date"+new_cal).value="";
								document.getElementById("nofdays"+new_cal).value="";
								alert("Please Enter Correct Date related with your Leave Period  pertains");
							}
							
						}
						
					}
				}
			}
//			else
//				{
//				document.getElementById("PHPDATA").style.display  = "none";
//				}
		}
//		else
//		{
//			document.body.style.cursor = "wait";
//
//			document.getElementById("PHPDATA").style.display  = "block";
//			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//			document.getElementById("PHPDATA").innerHTML=temp;
//		}
	};
	compar.open("GET", urlhh, true);
	compar.send(null);	
	
	
};

function date_compare()
{
	
	document.getElementsByName("script_cond")[0].disabled=true;
	document.getElementsByName("script_cond")[1].disabled=true;
//	enter type script_cond

//	if((document.leave_appl.script_cond[0].checked!=true)&&(document.leave_appl.script_cond[1].checked!=true))
//	{
//		alert("Please select Leave Period pertains");
//		return false;
//	}

	var appl_date=document.leave_appl.appldate.value;
	var cut_off_dt=document.leave_appl.leave_cutoff.value;

	var compar= getTransport();
	if (compar == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//var eid1 = document.leave_appl.eid.value;
	//selectedleave=sele_val.join();
	if((cut_off_dt!="")&& (appl_date!="")){
	var urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+cut_off_dt +"&appl_date="+appl_date;

	compar.onreadystatechange = function() {
		if (compar.readyState == 4) {
//			document.body.style.cursor = "default";				 		
//			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
//				document.getElementById("PHPDATA").style.display  = "none";
				var re = compar.responseXML.getElementsByTagName("response")[0];
				var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
				var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
				if (flag == "failure") {
					alert("Leave Application Date Compare process Failure!");
				} else if (flag == "Success") 
				{
					if(cmd=="compare")
					{
						var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
						if(state=="ok")
						{
							var arr_len= leave_type_ext.length;
							if(arr_len==0)
								{
								document.getElementById("txt1").disabled=false;
								}else
									{
									document.getElementById("txt1").disabled=true;
									}
							
							document.getElementById("txt2").disabled=false;
							
						}
						else
						{
							alert("Leave Application Date Entry Not allowed!");
							document.leave_appl.appldate.value="";
							return false;
						}
					}
				}
			}
			else
				{
//				document.getElementById("PHPDATA").style.display  = "none";
				}
		}
//		else
//		{
//			document.body.style.cursor = "wait";
//
//			document.getElementById("PHPDATA").style.display  = "block";
//			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//			document.getElementById("PHPDATA").innerHTML=temp;
//		}
	};
	compar.open("GET", urlhh, true);
	compar.send(null);	
	}



}