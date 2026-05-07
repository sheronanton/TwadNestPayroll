var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var sele_val = new Array();
var chk_frm_to_dt=new Array();

var winemp = null;
var bal_emp = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var Strtotal;
var pagesize = 10;
var seq = 0;
var lev_ty = new Array();
var frm_dt = new Array();
var noofdy = new Array();
var to_dt = new Array();
var frm_sess_ar = new Array();
var to_sess_ar = new Array();
var chk_ar = new Array();
var old_to_date="";
var dom_frm_date=new Array();
var dom_to_date_new=new Array();
var dom_no_of_day_new=new Array();
var starting_from_date="";
var starting_no_of_day="";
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
		alert(message);
		return false;
	}
}

function clickNS4(e){
	if (document.layers||document.getElementById&&!document.all){
		if (e.which==2||e.which==3){
			alert(message);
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

document.oncontextmenu=new Function("alert(message);return false");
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
		return false;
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





//end


function loadjscssfile(filename, filetype)
{
	if (filetype=="js")
	{ //if filename is a external JavaScript file

		if(brow=="iex"){

			var fileref=document.createElement('script');
			fileref.setAttribute("type","text/javascript");
			fileref.setAttribute("src", filename);
		}
		else if(brow="nets")
		{

			var fileref=document.createElement('script');
			fileref.type="text/javascript";
			fileref.src=filename;
		}

	}
	else if (filetype=="css")
	{ //if filename is an external CSS file
		var fileref=document.createElement("link");
		fileref.setAttribute("rel", "stylesheet");
		fileref.setAttribute("type", "text/css");
		fileref.setAttribute("href", filename);
	}
	if (typeof fileref!="undefined")
		document.getElementsByTagName("head")[0].appendChild(fileref);
}
/*
 * loadjscssfile("myscript.js", "js") //dynamically load and add this .js file
loadjscssfile("javascript.php", "js") //dynamically load "javascript.php" as a JavaScript file

 */

var global_date_picker="to_be";
var equal_ret="";
function script_cond_avail()
{

	//alert("calling  avail ");
	var app=document.getElementById('appldate').value ;
	if(app=="")
	{
		alert("Please Enter Leave Application Date!");
		return false;
	}
	else
	{
		document.getElementById('leave_type').disabled=false;
		
		global_date_picker="avail";
		
		equal_ret=false;
	}


}

function script_cond_to_be()
{
	//alert("calling  to be avail");
	var app=document.getElementById('appldate').value ;
	if(app=="")
	{
		alert("Please Enter Leave Application Date!");
		return false;
	}
	else
	{
		document.getElementById('leave_type').disabled=false;
		global_date_picker="to_be";
		equal_ret=true;
	}
}

function date_pick_assign()
{

	if(global_date_picker=="avail")
	{
		//alert("avail choosed");
		showCalendarControl(document.getElementById('txt1'));
	}
	else
	{
		//alert("to be choosed");
		showCalendarControl_after(document.getElementById('txt1'));
	}

}

var browserName=navigator.appName; 
var brow="";

if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
function rename(cur_loc)
{

	cur_loc=cur_loc-2;
	if(cur_loc>=0)
	{
		try
		{
			lev_ty.splice(cur_loc,1); 		
			frm_dt.splice(cur_loc,1); 
			noofdy.splice(cur_loc,1); 
			to_dt.splice(cur_loc,1); 
			chk_ar.splice(cur_loc,1);
			to_sess_ar.splice(cur_loc,1);
			frm_sess_ar.splice(cur_loc,1);
		}
		catch(nb)
		{

		}
	}

}

function purpose_enable()
{
	var may_purpose=document.leave_appl.leave_purp.value;

	if(may_purpose!="OTH")
	{
		var leva = document.getElementById("purpose_oth");
		leva.style.display = 'none';	
		document.leave_appl.purpose_other.disabled=true;
	}
	else
	{
		var leva = document.getElementById("purpose_oth");
		leva.style.display = 'block';		
		document.leave_appl.purpose_other.disabled=false;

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


function Validate_date_2(){
	var dt=document.getElementById("appldate");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}

	return true;
}
var compare_by_on="";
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
			document.body.style.cursor = "default";				 		
			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
				document.getElementById("PHPDATA").style.display  = "none";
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
			else
				{
				document.getElementById("PHPDATA").style.display  = "none";
				}
		}
		else
		{
			document.body.style.cursor = "wait";

			document.getElementById("PHPDATA").style.display  = "block";
			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
			document.getElementById("PHPDATA").innerHTML=temp;
		}
	};
	compar.open("GET", urlhh, true);
	compar.send(null);	
	//}
	
	//end
	
	
		if(document.leave_appl.txt2.value!="")
		{
			fir_date();
			total(this);
		}
	
	return true;
}

var dt_validate=function()
{
	


	var dt=document.getElementById(this.id);
	var frm_ddddd=document.getElementById(this.id).value;
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
	var val="";
	var ids=this.id;

	var lm=ids.length;
	var bb=ids.substring(lm-1, lm);

	var lk=("nofdays"+bb).toString();
	var to_date_=("to_date"+bb).toString();	
	val=document.getElementById(lk).value;	

	
	//start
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
			document.body.style.cursor = "default";				 		
			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
				document.getElementById("PHPDATA").style.display  = "none";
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
								dt.value="";
								document.getElementById(lk).value="";
								document.getElementById(to_date_).value="";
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
								dt.value="";
								document.getElementById(lk).value="";
								document.getElementById(to_date_).value="";
								alert("Please Enter Correct Date related with your Leave Period  pertains");
							}
							
						}
						
					}
				}
			}
			else
				{
				document.getElementById("PHPDATA").style.display  = "none";
				}
		}
		else
		{
			document.body.style.cursor = "wait";

			document.getElementById("PHPDATA").style.display  = "block";
			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
			document.getElementById("PHPDATA").innerHTML=temp;
		}
	};
	compar.open("GET", urlhh, true);
	compar.send(null);	
	//end

	if((val!="") && (frm_ddddd!=""))
	{
//		var ids=this.id;
//		var val="";
//		var lm=ids.length;
//		var bb=ids.substring(lm-1, lm);
//		try
//		{
//		var lk=("frm_date"+bb).toString();
//		val=document.getElementById(lk).value;	
//		}
//		catch(e){
//		return false;
//		}

		//var no_val=document.getElementById(ids).value;
		val=val-1;
		var to_date_=("to_date"+bb).toString();	
		var leave_type_id_is=document.getElementById("leave_type"+bb).value;
		alert("leave_type_id_is   "+leave_type_id_is);
		try{
			var to_dt_ajax_obj= getTransport();
			if (to_dt_ajax_obj == null) {
				alert("Your borwser doesnot support AJAX");
				return;
			}
			var eid=document.getElementById("eid").value;
			
			var to_dtaa = "../../../../To_date_finder?command=to_dt_find&input_dt="+frm_ddddd+"&no_of_days="+val+"&eid="+eid+"&leave_type_id_is="+leave_type_id_is  ;

			to_dt_ajax_obj.onreadystatechange = function() {
				if (to_dt_ajax_obj.readyState == 4) {
					document.body.style.cursor = "default";				 		
					document.getElementById("PHPDATA").innerHTML="";
					if (to_dt_ajax_obj.status == 200) {
						document.getElementById("PHPDATA").style.display  = "none";
						var re = to_dt_ajax_obj.responseXML
						.getElementsByTagName("response")[0];

						var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
						var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
						if (flag == "failure") {
							alert("Date Calculation Failure! Please give correct Format.");

						} else if (flag == "success") {
							if(cmd=="to_dt_find")
							{
								
								//dom call
								var bal_leave=re.getElementsByTagName("bal_leave")[0].firstChild.nodeValue;
								if(bal_leave<0)
								{
									
									dt.value="";

										document.getElementById(to_date_).value="";
										document.leave_appl.txt4.value="";
										//document.getElementById(ll).focus();
								

									
									alert("Your Entry is Exceed : "+Math.abs(bal_leave));

								}else
									{
								//dom call
								document.getElementById(to_date_).value = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;															
									}
								//alert("to date load here");
								
							}
						}
					}
					else
						{
						document.getElementById("PHPDATA").style.display  = "none";
						}
				}
				else
				{
					document.body.style.cursor = "wait";

					document.getElementById("PHPDATA").style.display  = "block";
					var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
					document.getElementById("PHPDATA").innerHTML=temp;
					//alert("dhfhds");
				}
			};
			if(eid!="" && leave_type_id_is!=""){
			to_dt_ajax_obj.open("GET", to_dtaa, true);
			to_dt_ajax_obj.send(null);
			}

		}
		catch(nk)
		{

		}	
		total();
	}
	return true;
};
function date_compare(a)
{
	
	
	
	 
	
	
//	enter type script_cond

//	if((document.leave_appl.script_cond[0].checked!=true)&&(document.leave_appl.script_cond[1].checked!=true))
//	{
//		alert("Please select Leave Period pertains");
//		return false;
//	}

	var appl_date=document.leave_appl.appldate.value;
	var cut_off_dt=document.leave_appl.lev_cutof.value;

	var compar= getTransport();
	if (compar == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var eid1 = document.leave_appl.eid.value;
	selectedleave=sele_val.join();
	if((cut_off_dt!="")&& (appl_date!="")){
	var urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+cut_off_dt +"&appl_date="+appl_date;

	compar.onreadystatechange = function() {
		if (compar.readyState == 4) {
			document.body.style.cursor = "default";				 		
			document.getElementById("PHPDATA").innerHTML="";
			if (compar.status == 200) {
				document.getElementById("PHPDATA").style.display  = "none";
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
							document.getElementById("txt1").disabled=false;
							document.getElementById("txt2").disabled=false;
							if(a=="bychangeevt"){
								document.getElementsByName("script_cond")[0].disabled=true;
								document.getElementsByName("script_cond")[1].disabled=true;
							}
//							else if(a=="byappl_ent"){
//								document.getElementsByName("script_cond")[0].disabled=false;
//								document.getElementsByName("script_cond")[1].disabled=false;
//							}
							
						}
						else
						{
							alert("Leave Application Date Should be greater than Cutoff Date and less than current Date!");
							document.leave_appl.appldate.value="";
							return false;
						}
					}
				}
			}
			else
				{
				document.getElementById("PHPDATA").style.display  = "none";
				}
		}
		else
		{
			document.body.style.cursor = "wait";

			document.getElementById("PHPDATA").style.display  = "block";
			var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
			document.getElementById("PHPDATA").innerHTML=temp;
		}
	};
	compar.open("GET", urlhh, true);
	compar.send(null);	
	}



}
function MyLTC()
{

	if (document.leave_appl.cert[0].checked == true) {
		for ( var i = 0; i < document.leave_appl.ltc.length; i++) {
			document.leave_appl.ltc[i].disabled=true;
		}
		document.leave_appl.ltc[1].checked=true;
	}

	if (document.leave_appl.cert[1].checked == true) {
		for ( var i = 0; i < document.leave_appl.ltc.length; i++) {
			document.leave_appl.ltc[i].disabled=false;
		}
		document.leave_appl.ltc[1].checked=true;
	}

}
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
var lengthwas=0;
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
//	../../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp
	winemp = window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}


function leaveBalpopup() {

	if (bal_emp && bal_emp.open && !bal_emp.closed) {
		bal_emp.resizeTo(500, 600);
		bal_emp.moveTo(200, 200);
		bal_emp.focus();
		return;
	}

	bal_emp = window.open('../../../../org/hrms/leave/jsp/view_leave_balance_details_indivigual.jsp','view','status=1,height=500,width=600,resizable=yes, scrollbars=yes');
	bal_emp.moveTo(250, 250);
	bal_emp.focus();

}

//function reload()
//{
//var id=document.getElementById("eid").value;

//location.reload(true);
//document.getElementById("eid").value = id;
//callServer('cutoff', 'null');
//}

//function doParentEmp(emp)
//{
//document.HRE_EmployeeServiceDetails.txtEmployeeid.value=emp;
//doFunction('loademp','null');

//}
function doParentEmp(emp, name, designation) {

	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

	callServer('cutoff', 'null');


}


//<p><button class="example4demo">open window</button></p>    onclick="leaveBalpopup()"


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
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (xmlhttp.status == 200) {
					document.getElementById("PHPDATA").style.display  = "none";
					var responsee = xmlhttp.responseXML
					.getElementsByTagName("response")[0];
					var emp_status1=	responsee
					.getElementsByTagName("emp_status")[0].firstChild.nodeValue;

					var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
					if ((flag == "sameoff") || (flag == ("sr")) ){

						document.getElementById("ename").value = responsee
						.getElementsByTagName("name")[0].firstChild.nodeValue;
						document.getElementById("edesg").value = responsee
						.getElementsByTagName("desg")[0].firstChild.nodeValue;

						//alert("loading");
						callServer('cutoff', 'null');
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
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
				//alert("dssdsd");
			}

		};
		xmlhttp.open("GET", urlhh, true);
		xmlhttp.send(null);
	}



}

var selectedleave="";

//var ll="";
function opt_load()
{

	try{
		var domxml= getTransport();
		if (domxml == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var eid1 = document.leave_appl.eid.value;
		selectedleave=sele_val.join();

		var noofdy_len=noofdy.length;
		var last_no_of_day=0;
		if(parseInt(noofdy_len)==1)
		{
			//alert("array length is 0  ");
			last_no_of_day=document.leave_appl.txt2.value;
			ll=document.leave_appl.txt2;
		}
		else if(parseInt(noofdy_len)>1){
			//alert("array length not  0 so lebgth is  "+noofdy_len);
			var ll=noofdy[parseInt(noofdy_len-2)];
			//alert("lll "+ll);
			var noof=document.getElementById(ll).value;
			//alert("no of  "+noof);
			last_no_of_day=parseInt(noof);
		}
		//alert("noofdy_len   "+noofdy_len+"          last_no_of_day    "+last_no_of_day);
		
		if((eid1!="")&& (last_no_of_day!="")){
		var urlhh = "../../../../hrm_leave_appl?command=domcall&selectedval="+selectedleave +"&eid1="+eid1+"&last_no_of_day="+last_no_of_day;
//		alert(urlhh);
		domxml.onreadystatechange = function() {
			if (domxml.readyState == 4) {
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (domxml.status == 200) {
					document.getElementById("PHPDATA").style.display  = "none";
					var re = domxml.responseXML.getElementsByTagName("response")[0];
					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					var cnt=re.getElementsByTagName("cnt")[0].firstChild.nodeValue;

					var bal_leave=re.getElementsByTagName("avail_leave")[0].firstChild.nodeValue;
					if(bal_leave<0)
					{
						var noofdy_len=noofdy.length;

						if(parseInt(noofdy_len)==1)
						{
							document.leave_appl.txt2.value="";
							document.leave_appl.txt3.value="";
							document.leave_appl.txt4.value="";
							//document.leave_appl.txt2.focus();
						}
						else
						{
							ll=noofdy[parseInt(noofdy_len-2)];

							document.getElementById(ll).value="";
							document.leave_appl.txt4.value="";
							//document.getElementById(ll).focus();
						}

						var tben=0;								
						tben = parseInt(document.getElementById('dataTable').rows.length);									
						var tb_obj=document.getElementById('dataTable');
						tb_obj.deleteRow(tben-1);
						tben = parseInt(document.getElementById('dataTable').rows.length);
						lev_ty.pop();
						frm_dt.pop();
						noofdy.pop();
						to_dt.pop();
						frm_sess_ar.pop();
						to_sess_ar.pop();
						chk_ar.pop();



						alert("Your Entry is Exceed : "+Math.abs(bal_leave));

					}
					else
					{

						if (flag == "failure") {
							alert("Leave Type Loading Failure!");
						} else if (flag == "Success") 
						{
							if((cmd=="domcall" )&& (parseInt(cnt)==0))
							{
								var mn="leave_type";													
								var no=lev_ty.length;							
								var tmp=lev_ty[parseInt(no)-1];							
								var lm=tmp.length;							
								var bb=tmp.substring(lm-1, lm);								
								var  ss=parseInt(bb)+1;							
								var des=document.getElementById(tmp);						
								var le = re.getElementsByTagName("LEAVE_TYPE_CODE").length;							
								if(le>0)
								{
									starting_from_date=document.getElementById("txt1").value;
									
									starting_no_of_day=document.getElementById("txt2").value;
									//document.getElementById("txt2").disabled=true;
									var noofdy_len=noofdy.length;
									if(parseInt(noofdy_len)>1){
										var ll=noofdy[parseInt(noofdy_len-2)];
										var lt=lev_ty[parseInt(noofdy_len-2)];
										document.getElementById(ll).disabled=true;
										document.getElementById(lt).disabled=true;
									}
									
									var pt = document.createElement("option");
									pt.innerHTML ="Select";
									var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;								
									var cells=parseInt(currColumns)-5;
									var leng=0;
									try{
										leng=parseInt(cells)/5;
									}
									catch(gg)
									{
										leng=1;
									}								
									document.forms["leave_appl"].elements[tmp].appendChild(pt);
									
									try
									{
										for ( var i =0; i <le; i++) 
										{
											var LEAVE_TYPE_CODE = re.getElementsByTagName("LEAVE_TYPE_CODE")[i].firstChild.nodeValue;
											var LEAVE_TYPE_NAME = re.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
											var opt = document.createElement("option");
											opt.text=LEAVE_TYPE_NAME;
											opt.value=LEAVE_TYPE_CODE;
											if( brow=="nets")
											{
												opt.setAttribute('value',LEAVE_TYPE_CODE);
												opt.innerHTML =LEAVE_TYPE_NAME;
												document.forms["leave_appl"].elements[tmp].appendChild(opt);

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
								else
								{
									var tben=0;								
									tben = parseInt(document.getElementById('dataTable').rows.length);									
									var tb_obj=document.getElementById('dataTable');
									tb_obj.deleteRow(tben-1);
									tben = parseInt(document.getElementById('dataTable').rows.length);
									lev_ty.pop();
									frm_dt.pop();
									noofdy.pop();
									to_dt.pop();
									frm_sess_ar.pop();
									to_sess_ar.pop();
									chk_ar.pop();								
									alert("No More Leave Types are Found !");										
								}
							}
							else
							{
								alert("This Employee Already Requested for Leave");
								return false;
							}
						}
					}
				}
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}

		};
		domxml.open("GET", urlhh, true);
		domxml.send(null);	
		}
	}
	catch(nk)
	{
	}
}


function process_add()
{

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

	var arrlen=sele_val.length;
	for(var lm=0;lm<arrlen;lm++)
	{
		sele_val.pop();
	}
	var chkk=chk_frm_to_dt.length;
	for(var lm=0;lm<chkk;lm++)
	{
		chk_frm_to_dt.pop();
	}
	var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;

	var cells=parseInt(currColumns)-5;
	var leng=parseInt(cells)/5;

	var tbid = document.getElementById("dataTable");
	var on=document.getElementById("leave_type").selectedIndex;
	var chosenoption=document.getElementById("leave_type").value;

	if((on!=0)&& (chosenoption!="Select")){
		sele_val.push(chosenoption);
		var fir_frm=document.getElementById("txt1").value;
		var fir_to=document.getElementById("txt3").value;
		var myinput_dt=fir_frm+"-"+fir_to;
		chk_frm_to_dt.push(myinput_dt);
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
					document.body.style.cursor = "default";				 		
					document.getElementById("PHPDATA").innerHTML="";

					if (new_input.status == 200) {
						document.getElementById("PHPDATA").style.display  = "none";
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
									domcall();
								}


							}
						}
					}
					else
						{
						document.getElementById("PHPDATA").style.display  = "none";
						}
				}else
				{
					document.body.style.cursor = "wait";

					document.getElementById("PHPDATA").style.display  = "block";
					var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
					document.getElementById("PHPDATA").innerHTML=temp;
				}
			};

			new_input.send(null);
}
			//dssdsd
			//domcall();
		}

		if(tblen>2)// ch
		{

			var no=lev_ty.length;
			for(var m=0;m<no;m++)
			{

				var tmval=document.getElementById(lev_ty[m]).value;		

				/*
				 * frm_dt.splice(cur_loc,1); 
			noofdy.splice(cur_loc,1); 
			to_dt.splice(cur_loc,1); 
				 */
				var o=document.getElementById(lev_ty[m]).selectedIndex;
				var frn_dts_ck=document.getElementById(frm_dt[m]).value;
				var noofdy_ck=document.getElementById(noofdy[m]).value;
				var to_dt_ck=document.getElementById(to_dt[m]).value;
				if((o==0))
				{
					alert("Please Choose Leave Type First!");
					return false;

				}
				else if(frn_dts_ck==""){
					alert("Please Choose From Date!");
					return false;
				}
				else if(noofdy_ck=="")
				{
					alert("Please Enter No Of days To Be Take Leave!");
					return false;
				}
				else if(to_dt_ck==""){
					alert("Please Enter Correct Date !");
					return false;
				}
				else
				{
					sele_val.push(tmval);

					var dom_frm_dt=document.getElementById(frm_dt[m]).value;	
					var dom_to_dt=document.getElementById(to_dt[m]).value;	
					var dom_vals=dom_frm_dt+"-"+dom_to_dt;
					chk_frm_to_dt.push(dom_vals);

				}

			}
			var date_strs=chk_frm_to_dt.join();

			try{
				var dom_dt_chk= getTransport();
				if (dom_dt_chk == null) {
					alert("Your borwser doesnot support AJAX");
					return;
				}
				var eid1 = document.leave_appl.eid.value;
				if((date_strs!="")&& (eid1!="")){
				var urlhhn = "../../../../hrm_leave_appl?command=chk&date_strs="+date_strs+"&eid1="+eid1;	

				dom_dt_chk.open("GET", urlhhn, true);
				dom_dt_chk.onreadystatechange = function() {
					if (dom_dt_chk.readyState == 4) {
						document.body.style.cursor = "default";				 		
						document.getElementById("PHPDATA").innerHTML="";

						if (dom_dt_chk.status == 200) {
							document.getElementById("PHPDATA").style.display  = "none";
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
											domcall();
										}else if(stat_db=="db_prob")
										{
											var m=lev_ty.length;


											document.getElementById(lev_ty[m-1]).selectedIndex=0;
											document.getElementById(frm_dt[m-1]).value="";
											document.getElementById(noofdy[m-1]).value="";
											document.getElementById(to_dt[m-1]).value="";

											alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
										}

									}
									else if(stat=="fail"){
										if(stat_db=="db_prob")
										{
											var m=lev_ty.length;
											document.getElementById(lev_ty[m-1]).selectedIndex=0;
											document.getElementById(frm_dt[m-1]).value="";
											document.getElementById(noofdy[m-1]).value="";
											document.getElementById(to_dt[m-1]).value="";
											alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
										}
										else
										{
											alert(" There Should Not Be Any Overlapping Over The Period!");
										}
										return false;

									}

								}
							}
						}
						else
							{
							document.getElementById("PHPDATA").style.display  = "none";
							}
					}else
					{
						document.body.style.cursor = "wait";

						document.getElementById("PHPDATA").style.display  = "block";
						var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
						document.getElementById("PHPDATA").innerHTML=temp;
					}
				};

				dom_dt_chk.send(null);	
				}

			}catch(ll)
			{
				//alert(ll);
			}
		}


	}else
	{
		alert("please Choose Previous Leave Type First!");
		return false;

	}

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
var new_date_by_ajax="";
function domcall() {


	try {
		var tbllen=0;
		tbllen = document.getElementById('dataTable').rows.length;
		var currRow = document.getElementById("dataTable").rows.length;
		var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;
		var tlist = document.getElementById("dataTable");
		try
		{
			var idfor =parseInt( parseInt(tbllen) - 1);
			var no=lev_ty.length;			
			var tmp=lev_ty[parseInt(no)-1];			
			var lm=tmp.length;			
			var bb=tmp.substring(lm-1, lm);			
			idfor=parseInt(bb)+1;			
			lengthwas=0;
		}
		catch(f)
		{
		}
		//alert(idfor);
		var to_dth="";
		if(idfor==1)
			{
			old_to_date=document.getElementById("txt3").value;
			 to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date+"&no_of_day="+1 ;
			
		
			
			//new_dt=glo_date;
			//alert(" new date "+ new_date_by_ajax);
			}else
				{
				
				try{
					//var lm=ids.length;
					var bb=parseInt(idfor)-1;

				var to_date_=("to_date"+bb).toString();	
				
				old_to_date=document.getElementById(to_date_).value;
				//old_to_date=document.getElementById("to_date"+idfor).value;
				}
				catch(kks)
				{
					//alert(kks);
				}
				//alert("date was "+old_to_date);
				 to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date+"&no_of_day="+1 ;
				}
		try{
			var to_dt_ajax_obj= getTransport();
			if (to_dt_ajax_obj == null) {
				alert("Your borwser doesnot support AJAX");
				return;
			}
			//old_to_date=document.getElementById("txt3").value;
			if((old_to_date!="")){
				var eid=document.getElementById("eid").value;
			// to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date ;

			to_dt_ajax_obj.onreadystatechange = function() {
				if (to_dt_ajax_obj.readyState == 4) {
					document.body.style.cursor = "default";				 		
					document.getElementById("PHPDATA").innerHTML="";
					if (to_dt_ajax_obj.status == 200) {
						document.getElementById("PHPDATA").style.display  = "none";
						var re = to_dt_ajax_obj.responseXML
						.getElementsByTagName("response")[0];

						var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
						var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
						//alert(cmd);
						if (flag == "failure") {
							alert("Date Calculation Failure! Please give correct Format.");

						} else if (flag == "success") {
							//alert("flag success");
							if(cmd=="to_dt_find_old")
							{
								//alert("command ok");
								new_date_by_ajax = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
								
								//dom_to_date_new.push(re.getElementsByTagName("to_date")[0].firstChild.nodeValue);
								//start
								lengthwas=idfor;			
								var tr = document.createElement("tr");
								var td = document.createElement("TD");
								var chk = document.createElement("input");
								chk.type = "radio";
								chk.name = "chk" ;//+ idfor;
								chk.id = "chk" ;//+ idfor;
								td.appendChild(chk);
								tr.appendChild(td);

								chk_ar.push(chk.id);
								var td1 = document.createElement("TD");
								var sele = document.createElement("select");
								sele.name = "leave_type" + idfor;
								sele.id = "leave_type" + idfor;
								sele.innerHTML="Select";

								td1.appendChild(sele);
								tr.appendChild(td1);
								lev_ty.push(sele.id);
								var td2 = document.createElement("TD");
								var frm_date = document.createElement("input");
								frm_date.type = "text";
								frm_date.name = "frm_date" + idfor;
								frm_date.id = "frm_date" + idfor;
								frm_date.value="";
								frm_date.maxLength="10";
								frm_date.onblur=dt_validate;
								frm_date.disabled=true;
								frm_date.value=new_date_by_ajax;
								//onfocus="javascript:vDateType='3'; " onkeypress="return calins(event,this);"
								frm_date.onfocus=foucs;  //"javascript:vDateType='3'; ";
								frm_date.onkeypress=keypress; //"return calins(event,this);";
								//frm_date.disabled = "true";
								td2.appendChild(frm_date);
								frm_dt.push(frm_date.id);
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
								frm_sess_ar.push(radioinput.id);			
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
								nofdays.onblur=mk_date;
								nofdays.onkeypress  = onkeyprs;			
								nofdays.maxLength = "4";
								td3.appendChild(nofdays);
								tr.appendChild(td3);
								noofdy.push(nofdays.id);
								var td4 = document.createElement("TD");
								var frm_dte = document.createElement("input");
								frm_dte.type = "text";
								frm_dte.name = "to_date" + idfor;
								frm_dte.id = "to_date" + idfor;
								frm_dte.value="";
								frm_dte.disabled = "true";
								td4.appendChild(frm_dte);
								to_dt.push(frm_dte.id);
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
								to_sess_ar.push(radioinput2.id);			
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
								if(brow=="iex")
								{

									var vartab = tlist.insertRow(-1);

									vartab.appendChild(td);
									vartab.appendChild(td1);
									vartab.appendChild(td2);
									vartab.appendChild(td3);
									vartab.appendChild(td4);

								}else
								{
									tlist.appendChild(tr);
								}

								opt_load();	
								//end
								//alert(new_date_by_ajax);
							}

						}
					}
					else
						{
						document.getElementById("PHPDATA").style.display  = "none";
						}
				}else
				{
					document.body.style.cursor = "wait";

					document.getElementById("PHPDATA").style.display  = "block";
					var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
					document.getElementById("PHPDATA").innerHTML=temp;
				}
			};
			to_dt_ajax_obj.open("GET", to_dth, true);
			to_dt_ajax_obj.send(null);		
			}
		}
		catch(nk)
		{

		}
		
		//old_to_date  to_dt
			
	} catch (errt) {

	}


}

var setShempfn=function(){
	var tmp_id=this.id;
	var fd=("frm_date"+this.id).toString();
	var onj=document.getElementById(fd);

	if(global_date_picker=="avail")
	{
		var dates=showCalendarControl(onj);		
		onj.value=dates;
	}
	else
	{
		var dates=showCalendarControl_after(onj);		
		onj.value=dates;
	}

	return true;
};

var setShempfn1=function(){
	var ns=("to_date"+this.id).toString();
	var onj=document.getElementById(ns);
	var dates=showCalendarControl(onj);
	onj.value=dates;
	return true;
};

var radioenable=function()
{
	var selected_radio=this.id;
	//alert(selected_radio+"this   "+this.value);	
	var nm=document.getElementsByName(selected_radio);
	for(var n=0;n<nm.length;n++)
	{		
		document.getElementById(selected_radio).checked=true;
	}
};
function clearAll() {
	location.reload(true);

	/*	try
	{
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";

	document.leave_appl.leave_id.value = "";
	document.leave_appl.laid.value = "";
	document.leave_appl.days_prf.value = "";
	document.leave_appl.leave_purp.selectedIndex = 0;
	document.leave_appl.days_suff.value = "";
	document.leave_appl.add1.value = "";
	document.leave_appl.add2.value = "";
	document.leave_appl.add3.value = "";
	document.leave_appl.appldate.value = "";
	document.leave_appl.leave_type.selectedIndex = 0;

	document.getElementById('txt1').value = "";
	document.getElementById('txt2').value = "";
	document.getElementById('txt3').value = "";
	document.getElementById('txt4').value = "";
	lengthwas=0;
	var tben=0;
	selectedleave="";
	var ln=lev_ty.length;
	for(var m=0;m<=ln;m++)
		{
		try
		{
			lev_ty.pop();

			frm_dt.pop();
			noofdy.pop();
			to_dt.pop();
			chk_ar.pop();
			 from_date_ar.pop();
			 to_date_ar.pop();
			 nod_ar.pop();
			 leavetype_ar.pop();
		}
		catch(mm)
		{

		}
		}




	var lnn=document.getElementById('dataTable').rows.length;

	var tb_obj=document.getElementById('dataTable');
	for(var nn=2;nn<parseInt(lnn);nn++)
		{
		try{

		tb_obj.deleteRow(-1);

		}
		catch(f)
		{
			//alert(f);
		}
		}






	document.leave_appl.CmdAdd.disabled = false;
	}
	catch(ss)
	{
		//alert(ss);
	}
	 */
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
	try{
		if (document.leave_appl.eid.value == "") {
			alert("Select The Employee Id");
			return false;
		}	
		if (document.leave_appl.appldate.value == "") {
			alert("Select The Date ");
			return false;
		}
		if (document.leave_appl.leave_type.selectedIndex == 0) {
			alert("Select The Leave Type");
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
		if (document.leave_appl.txt3.value == "") {
			alert("Enter To date");
			return false;
		}
		if (document.leave_appl.leave_purp.selectedIndex == 0) {

			if(document.leave_appl.purpose_other.value == ""){
				alert("Enter Purpose for Leave is Taken");
				return false;
			}

		}
		var testtt=lev_ty.length;
		var ttt=parseInt(testtt)-1;
		var leave_tye_val=document.getElementById(lev_ty[ttt]).value;	
		if(leave_tye_val=="")
		{
			alert("Please Choose Leave Type!");
			return false;
		}
		var tmval=document.getElementById(frm_dt[ttt]).value;	
		if(tmval=="")
		{
			alert("Check Your From Date Entry! Empty Space Not Allowed");
			return false;
		}
		var nofdays_val=document.getElementById(noofdy[ttt]).value;	
		if(nofdays_val=="")
		{
			alert("Check Your No Of Days Entry! Empty Space Not Allowed");
			return false;
		}
		var to_tmval=document.getElementById(to_dt[ttt]).value;	
		if(to_tmval=="")
		{
			alert("Check Your To Date Entry! Empty Space Not Allowed");
			//clearAll();

		}
		
		var dta_len=leavetype_ar.length;
//		var tmp="";
//		for(var i=0;i<dta_len;i++)
//			{
//			
//			}



	}
	catch(nnn)
	{
		//alert(nnn);
	}
	return true;

}

function chk_date() {
	var from_dt = new Date(document.leave_appl.txt1.value);
	var to_dti = new Date(document.leave_appl.txt3.value);
	if (from_dt > to_dti) {
		alert("Please Check with your Date Entry");
	}
}

var from_date_ar=new Array();  
var to_date_ar=new Array(); 
var nod_ar=new Array(); 
var leavetype_ar=new Array(); 
var frm_session_ar=new Array();
var to_session_ar=new Array();

function getarray()
{

	try
	{
		var currRow = document.getElementById("dataTable").rows.length;	
		var tlist = document.getElementById("dataTable");
		if(currRow>2)
		{
			var currRow=lev_ty.length;
			for(var n=0;n<currRow;n++)
			{
				var tmval=document.getElementById(frm_dt[n]).value;	

				from_date_ar.push(tmval);

				var to_tmval=document.getElementById(to_dt[n]).value;	

				to_date_ar.push(to_tmval);

				var nofdays_val=document.getElementById(noofdy[n]).value;	

				nod_ar.push(nofdays_val);

				var leave_tye_val=document.getElementById(lev_ty[n]).value;	

				leavetype_ar.push(leave_tye_val);	

				var frm_ar=document.getElementById(frm_sess_ar[n]).value;	

				frm_session_ar.push(frm_ar);

				var to_ar=document.getElementById(to_sess_ar[n]).value;		

				to_session_ar.push(to_ar);

			}
		}
	}
	catch(kk)
	{
		//alert("get array prob    "+kk);
	}	

}
function callServer(command, param) {
	if (command == "Add") {

		var flag = checkNull();
		if (flag){
			try{
				var offid1 = document.leave_appl.offid.value;
				var eid1 = document.leave_appl.eid.value;
				var laid = document.leave_appl.laid.value;
				var leave_id = showyear();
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
				getarray();

				var chks3 =document.leave_appl.leave_type.value;
				leavetype_ar.push(chks3);
				var chks2 =document.leave_appl.txt2.value;
				nod_ar.push(chks2);
				var chks = document.leave_appl.txt1.value;
				from_date_ar.push(chks);
				var chks5 = document.leave_appl.txt3.value;
				to_date_ar.push(chks5);
				var lve_tye=leavetype_ar.join();
				var nids=nod_ar.join();
				var to_dates=to_date_ar.join();
				var frm_t=from_date_ar.join();
				var f_se_1 = document.leave_appl.frm_sess.value;
				frm_session_ar.push(f_se_1);		
				var f_sess=frm_session_ar.join();
				var t_se_1 = document.leave_appl.to_sess.value;
				to_session_ar.push(t_se_1);
				var t_sess=to_session_ar.join();
				var add1 = document.leave_appl.add1.value;
				var add2 = document.leave_appl.add2.value;
				var add3 = document.leave_appl.add3.value;
				var appldate = document.leave_appl.appldate.value;
				var txt4 = document.leave_appl.txt4.value;
				if(document.leave_appl.cet[0].checked == true){
				var cert = "";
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


			}
			catch(mn)
			{
				//alert(mn);
			}
		}
		if (flag) {
			var lennn=leavetype_ar.length;
			//var sele_valaa=leavetype_ar[lennn];
			//alert(sele_valaa);
			var flg="";
			go_th:
				if(flg=="fail")
				{

				}else{
					for(var i=0;i<lennn-1;i++)
					{

						for(var j=i+1;j<lennn;j++)
						{
							//alert(leavetype_ar[i]+"=="+leavetype_ar[j]);
							if(leavetype_ar[j]==leavetype_ar[i])
							{
								//alert("equal value");
								flg="fail";
								break go_th;
							}
						}
					}
				}
			
			
			url = "../../../../hrm_leave_appl?command=Add&noofdays=" + nids+"&leave_type="+lve_tye+"&fromdate="+frm_t+"&todate="+to_dates + "&eid1="
			+ eid1 +"&offid1=" + offid1 + "&leave_id=" + leave_id + "&leave_purp=" + leave_purp+"&may_purpose="+may_purpose
			+ "&days_prf=" + prev + "&days_suff=" + days_suff+ "&appldate=" + appldate + "&add1=" + add1
			+ "&add2=" + add2 + "&add3=" + add3 + "&cert=" + cert
			+ "&txt4=" + txt4+"&phno="+phno+"&f_sess="+f_sess+"&t_sess="+t_sess+"&pertain="+pertain;
			//   +"&rname="+rname+"&rdesig="+rdesig  +"&My_ltc="+My_ltc
			//alert(url);
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			if(flg!="fail"){
			req.send(null);
			}else
				{
				alert("Same Type Of Leave Applied. Please Check Your Data Entry");
				}
		}

	}
	else if(command == "cutoff")
	{
//		alert("under cutoff");
		var eid1 = document.leave_appl.eid.value;
		url = "../../../../hrm_leave_appl?command=cutoff&empid=" + eid1;

		var reqnew = getTransport();
		reqnew.open("GET", url, true);
		reqnew.onreadystatechange = function()
		{
			if (reqnew.readyState == 4) 
			{
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (reqnew.status == 200) 
				{
					document.getElementById("PHPDATA").style.display  = "none";
					var resval = reqnew.responseXML.getElementsByTagName("response")[0];
					var res = resval.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (res == "Success") 
					{						
						var Dt = resval.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;
						if(Dt=="null")
							{
							alert("No Cut Off Date Entry for this Employee ID");
							}else
								{
								document.getElementById("lev_cutof").value = Dt;
								document.getElementById("CmdAdd").disabled=false;
								document.getElementById("leave_bal").disabled=false;

								callServer('load_leave', 'null');
								}
						
					}
					else if (res == "failure")
					{
						alert("No Leave Balance Entry in this Employee ID : " + eid1);
						document.getElementById("lev_cutof").value = "";
						document.getElementById("CmdAdd").disabled=true;
						document.getElementById("leave_bal").disabled=true;

					}
				}
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}

		};
		reqnew.send(null);
	}	
	else if(command == "load_leave")
	{
		var eid1 = document.leave_appl.eid.value;
		if(eid1!=""){
		url = "../../../../hrm_leave_appl?command=load_leave&empid=" + eid1;

		var reqnew1 = getTransport();
		reqnew1.open("GET", url, true);
		reqnew1.onreadystatechange = function()
		{
			if (reqnew1.readyState == 4) 
			{
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (reqnew1.status == 200) 
				{	
					document.getElementById("PHPDATA").style.display  = "none";
					var des=document.getElementById("leave_type");
					des.length=1;
					var resval1 = reqnew1.responseXML.getElementsByTagName("response")[0];
					var res = resval1.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cnt = resval1.getElementsByTagName("cnt")[0].firstChild.nodeValue;

					var le=resval1.getElementsByTagName("LEAVE_TYPE_CODE").length;
					if(parseInt(cnt)==0){
						if ((res == "Success") ) 
						{		
							
							try{
								for ( var i =0; i <le; i++) {

									var LEAVE_TYPE_CODE = resval1.getElementsByTagName("LEAVE_TYPE_CODE")[i].firstChild.nodeValue;
									var LEAVE_TYPE_NAME = resval1.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
									var opt = document.createElement("option");
									opt.text=LEAVE_TYPE_NAME;
									opt.value=LEAVE_TYPE_CODE;
									if( brow=="nets")
									{
										opt.setAttribute('value',LEAVE_TYPE_CODE);
										opt.innerHTML =LEAVE_TYPE_NAME;
										document.forms["leave_appl"].elements["leave_type"].appendChild(opt);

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
					}else
					{
						alert("This Employee Already Requested for Leave!");
						clearAll();
					}
				}
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}

		};
		reqnew1.send(null);
		}
	}

}
function Exit() {
	self.close();
}

function processResponse(req) {

	if (req.readyState == 4) {
		document.body.style.cursor = "default";				 		
		document.getElementById("PHPDATA").innerHTML="";
		if (req.status == 200) {
			document.getElementById("PHPDATA").style.display  = "none";
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
		else
			{
			document.getElementById("PHPDATA").style.display  = "none";
			}
	}else
	{
		document.body.style.cursor = "wait";

		document.getElementById("PHPDATA").style.display  = "block";
		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
		document.getElementById("PHPDATA").innerHTML=temp;
	}
}
var checkflag = false;
function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {

		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			
			var sl_no=response.getElementsByTagName("slno")[0].firstChild.nodeValue;
			
			alert(" Your Leave Application ID is ("+sl_no +") Added Successfully!");

			clearAll();
			return;
		}

		else if (res == "Notadded") {

			alert("Data already added");

			clearAll();
			return;

		}
	} else {

		alert("Process failure");
		clearAll();
	}

}

function total()
{
	var sum1=0;
	var s =0;
	try
	{

		var m=parseInt(noofdy.length);


		for(var l=0;l<m;l++)
		{


			var new_val=document.getElementById(noofdy[l]).value;		

			sum1=parseInt(sum1)+parseInt(new_val);

		}
		s = parseInt(document.getElementById('txt2').value);			
		sum1=sum1+s;


		document.leave_appl.txt4.value=sum1;
	}
	catch(nnnn)
	{
		document.leave_appl.txt4.value = parseInt(document.getElementById('txt2').value);
	}


}


function total_del(ival)
{
	var new_val=0;
	try{
		if(ival==1)
		{

			new_val=parseInt(document.getElementById("txt2").value);
			//alert(new_val+"  new_val");

		}else
		{
			ival=ival-1;
			var k=("nofdays"+ival).toString();

			new_val=parseInt(document.getElementById(k).value);

		}
		var totall=parseInt(document.leave_appl.txt4.value);



		var new_pass=totall-new_val;

		var de=new_pass.toString();
		document.leave_appl.txt4.value=de;
	}
	catch(sss)
	{
		//alert(sss);
	}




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

function to_date()
{
	var s;
	try
	{
		s=(document.leave_appl.txt1.value).split("/");
	}
	catch(e){

		return false;
	}

	if(document.leave_appl.txt1.value.length==10)
	{

		var
		one_day=1000*60*60*24*parseInt(document.leave_appl.txt2.value);
		var date1=new Date(s[2],(s[1]-1),s[0]);
		var newmin=one_day+date1.getTime();
		var newDate=new Date(newmin);
		var newMonth,newday;
		if((parseInt(newDate.getMonth())+1)<=9)
		{
			newMonth="0"+(parseInt(newDate.getMonth())+1);
		}
		else
		{
			newMonth=parseInt(newDate.getMonth())+1;
		}
		if((parseInt(newDate.getDate()))<=9)
		{
			newday="0"+parseInt(newDate.getDate());
		}
		else
		{
			newday=newDate.getDate();
		}
		document.leave_appl.txt3.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
	}
}


function fir_date(){

	var val_base=document.getElementById("txt1").value;
	var no_val_sa=document.getElementById("txt2").value;
	//alert(no_val_sa);
	if( no_val_sa==0)
		{
		alert("Enter Valid No Of days");
		document.getElementById("txt2").value="";
		document.getElementById("txt3").value="";
		document.getElementById("txt4").value="";
		return false;
		}
	if(no_val_sa!="" )
		{
	no_val_sa=parseInt(no_val_sa)-1;	
		}
	try{
		var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var leave_type_id_is=document.getElementById("leave_type").value;
		if((val_base!="") && (leave_type_id_is!="") ){
			var eid=document.getElementById("eid").value;
		var to_dtkk = "../../../../To_date_finder?command=to_dt_find&input_dt="+val_base+"&no_of_days="+no_val_sa+"&eid="+eid+"&leave_type_id_is="+leave_type_id_is ;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (to_dt_ajax_obj.status == 200) {
					document.getElementById("PHPDATA").style.display  = "none";
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");
					} else if (flag == "success") {
						if(cmd=="to_dt_find")
						{
							
							//start domcall
							var bal_leave=re.getElementsByTagName("bal_leave")[0].firstChild.nodeValue;
							//alert(bal_leave);
							if(bal_leave<0)
							{
								//var noofdy_len=noofdy.length;

								//if(parseInt(noofdy_len)==1)
								//{
									document.leave_appl.txt2.value="";
									document.leave_appl.txt3.value="";
									document.leave_appl.txt4.value="";
									//document.leave_appl.txt2.focus();
								//}
								//else
								//{
									//ll=noofdy[parseInt(noofdy_len-2)];

									//document.getElementById(ll).value="";
									//document.leave_appl.txt4.value="";
									//document.getElementById(ll).focus();
								//}

								

								alert("Your Entry is Exceed : "+Math.abs(bal_leave));

							}else
								{
							//end domcall
							
							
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
									document.body.style.cursor = "default";				 		
									document.getElementById("PHPDATA").innerHTML="";
									if (compar.status == 200) {
										document.getElementById("PHPDATA").style.display  = "none";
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

														var arrlen=sele_val.length;
														for(var lm=0;lm<arrlen;lm++)
														{
															sele_val.pop();
														}
														var chkk=chk_frm_to_dt.length;
														for(var lm=0;lm<chkk;lm++)
														{
															chk_frm_to_dt.pop();
														}
														var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;

														var cells=parseInt(currColumns)-5;
														var leng=parseInt(cells)/5;

														var tbid = document.getElementById("dataTable");
														var on=document.getElementById("leave_type").selectedIndex;
														var chosenoption=document.getElementById("leave_type").value;
														if((on!=0)&& (chosenoption!="Select")){
															sele_val.push(chosenoption);
															var fir_frm=document.getElementById("txt1").value;
															var fir_to=document.getElementById("txt3").value;
															var myinput_dt=fir_frm+"-"+fir_to;
															chk_frm_to_dt.push(myinput_dt);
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
																		document.body.style.cursor = "default";				 		
																		document.getElementById("PHPDATA").innerHTML="";

																		if (new_input.status == 200) {
																			document.getElementById("PHPDATA").style.display  = "none";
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
																		else
																			{
																			document.getElementById("PHPDATA").style.display  = "none";
																			}
																	}else
																	{
																		document.body.style.cursor = "wait";

																		document.getElementById("PHPDATA").style.display  = "block";
																		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
																		document.getElementById("PHPDATA").innerHTML=temp;
																	}
																};

																new_input.send(null);
													}
																//dssdsd
																//domcall();
															}else if(tblen>2)//condition apply here
																
																{
																if((starting_no_of_day!=document.getElementById("txt2").value) || (starting_from_date!=document.getElementById("txt1").value))
																	{
																try{
																alert("Sorry Your Date Entry Some Changes Made,Please Enter newly");
																var table = document.getElementById("dataTable");
																var rowCount = table.rows.length;
																var lc=lev_ty.length;
																
																try{
																	
																for(var n=0;n<lc;n++)
																	{
																	lev_ty.pop(); 		
																	frm_dt.pop(); 	 
																	noofdy.pop(); 	
																	to_dt.pop(); 	
																	chk_ar.pop(); 	
																	to_sess_ar.pop(); 	
																	frm_sess_ar.pop(); 	
																	}
															
																}
																catch(ss)
																{
																	
																}
																for(var i=2; i<rowCount; i++) {
																	
//																	cur_loc=i-2;
//																	if(cur_loc>=0)
//																	{
//																		try
//																		{
//																			lev_ty.splice(cur_loc,1); 		
//																			frm_dt.splice(cur_loc,1); 
//																			noofdy.splice(cur_loc,1); 
//																			to_dt.splice(cur_loc,1); 
//																			chk_ar.splice(cur_loc,1);
//																			to_sess_ar.splice(cur_loc,1);
//																			frm_sess_ar.splice(cur_loc,1);
//																		}
//																		catch(nb)
//																		{
//
//																		}
//																	}
																	
																	table.deleteRow(i);
																	i--;
																}
															
																}
																catch(sa)
																{
																	
																}
																	
																total();
																	}
																}
																//condition end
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

														var arrlen=sele_val.length;
														for(var lm=0;lm<arrlen;lm++)
														{
															sele_val.pop();
														}
														var chkk=chk_frm_to_dt.length;
														for(var lm=0;lm<chkk;lm++)
														{
															chk_frm_to_dt.pop();
														}
														var currColumns=document.getElementById("dataTable").getElementsByTagName("td").length;

														var cells=parseInt(currColumns)-5;
														var leng=parseInt(cells)/5;

														var tbid = document.getElementById("dataTable");
														var on=document.getElementById("leave_type").selectedIndex;
														var chosenoption=document.getElementById("leave_type").value;
														if((on!=0)&& (chosenoption!="Select")){
															sele_val.push(chosenoption);
															var fir_frm=document.getElementById("txt1").value;
															var fir_to=document.getElementById("txt3").value;
															var myinput_dt=fir_frm+"-"+fir_to;
															chk_frm_to_dt.push(myinput_dt);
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
																		document.body.style.cursor = "default";				 		
																		document.getElementById("PHPDATA").innerHTML="";

																		if (new_input.status == 200) {
																			document.getElementById("PHPDATA").style.display  = "none";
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
																		else
																			{
																			document.getElementById("PHPDATA").style.display  = "none";
																			}
																	}else
																	{
																		document.body.style.cursor = "wait";

																		document.getElementById("PHPDATA").style.display  = "block";
																		var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
																		document.getElementById("PHPDATA").innerHTML=temp;
																	}
																};

																new_input.send(null);
													}
																//dssdsd
																//domcall();
															}else if(tblen>2)
																{
																if((starting_no_of_day!=document.getElementById("txt2").value) || (starting_from_date!=document.getElementById("txt1").value))
																{
																try{
																	//alert("Sorry Your Date Entry Some Changes Made,Please Enter newly");
																	var table = document.getElementById("dataTable");
																	var rowCount = table.rows.length;
																	var lc=lev_ty.length;
																	
																	try{
																		
																	for(var n=0;n<lc;n++)
																		{
																		lev_ty.pop(); 		
																		frm_dt.pop(); 	 
																		noofdy.pop(); 	
																		to_dt.pop(); 	
																		chk_ar.pop(); 	
																		to_sess_ar.pop(); 	
																		frm_sess_ar.pop(); 	
																		}
																
																	}
																	catch(ss)
																	{
																		
																	}
																	for(var i=2; i<rowCount; i++) {
																		
//																		cur_loc=i-2;
//																		if(cur_loc>=0)
//																		{
//																			try
//																			{
//																				lev_ty.splice(cur_loc,1); 		
//																				frm_dt.splice(cur_loc,1); 
//																				noofdy.splice(cur_loc,1); 
//																				to_dt.splice(cur_loc,1); 
//																				chk_ar.splice(cur_loc,1);
//																				to_sess_ar.splice(cur_loc,1);
//																				frm_sess_ar.splice(cur_loc,1);
//																			}
//																			catch(nb)
//																			{
	//
//																			}
//																		}
																		
																		table.deleteRow(i);
																		i--;
																	}
																
																	}
																	catch(sa)
																	{
																		
																	}
																	total();
																}
																}
																//condition end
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
									else
										{
										document.getElementById("PHPDATA").style.display  = "none";
										}
								}
								else
								{
									document.body.style.cursor = "wait";

									document.getElementById("PHPDATA").style.display  = "block";
									var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
									document.getElementById("PHPDATA").innerHTML=temp;
								}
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
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}

		};
		to_dt_ajax_obj.open("GET", to_dtkk, true);
		to_dt_ajax_obj.send(null);
		}

	}
	catch(nk)
	{

	}
}

function deleteRow(tableID) {
	var delete_flag="";
	try {
		var table = document.getElementById(tableID);
		var rowCount = table.rows.length;

			
				for(var i=0; i<rowCount; i++) {
					
					var row = table.rows[i];
					var row_new = table.rows[i+1];
					
					var chkbox = row.cells[0].childNodes[0];

					if(null != chkbox && true == chkbox.checked) {
						if(rowCount <= 2) {
							alert("Cannot delete all the rows.");
							break;
						}
						// alert("before deleting");
						if(i==1)
						{
							alert("Base Leave Type Deletion not allowed!");
							chkbox.checked=false;
							//return false;
						}else{

//alert("i   : "+i);
for(var s=i;i<rowCount;s++)
	{
	rename(s);
	
	table.deleteRow(s);
	s--;
	}

//							rename(i);
//							total();
//							table.deleteRow(i);
//						
//
//							i--;


						}
					}
				}
			
	}catch(f)
	{
		total();
		//alert(f);

	}
}
   



//function deleteRow(tableID) {
//	var delete_flag="";
//    try {
//    var table = document.getElementById(tableID);
//    var rowCount = table.rows.length;
////alert("deleting before   :  "+rowCount);
//    delete_go:
//    	if(delete_flag=="already_deleted"){
//    		//alert("Please Choose One by One");
//    	}else
//    		{
//    for(var i=0; i<rowCount; i++) {
//   // alert("under delete for loop");
//        var row = table.rows[i];
//        var row_new = table.rows[i+1];
//       // alert("row id  "+row);
//        var chkbox = row.cells[0].childNodes[0];
//      
//        if(null != chkbox && true == chkbox.checked) {
//            if(rowCount <= 2) {
//                alert("Cannot delete all the rows.");
//                break;
//            }
//           // alert("before deleting");
//           if(i==1)
//           {
//           alert("Base Leave Type Deletion not allowed!");
//           chkbox.checked=false;
//           //return false;
//           }else{
//        	   
//           //alert("my index  :  "+i);
//        	  // alert("dom_frm_date  "+dom_frm_date.join()+"   dom_to_date   "+dom_to_date_new.join()+" no of days "+dom_no_of_day_new.join());
//        	   var from_dt_temp=dom_frm_date[i-2];
//        	 
//        	   //alert(from_dt_temp);
//           rename(i);
//           total();
//            table.deleteRow(i);
//            delete_flag="already_deleted";
//           // var my_use=i;
//            i--;
//            var temp_ids=frm_dt[i-1];
//           // alert(temp_ids);
//            document.getElementById(temp_ids).value=from_dt_temp;
//            var new_sp="";
//            var frs="";
//            for(var ii=i;ii<parseInt(frm_dt.length)+4;ii++)
//            	{
//            	//alert("loop of "+ii);
//            	 
//            var no_of=""; //=document.getElementById(noofdy[ii-1]).value;
//            if(ii!=i)
//            	{
//            	//alert("not equal of ii==i");
//            	frs=document.getElementById(frm_dt[ii-1]).value;
//            	no_of=document.getElementById(noofdy[ii]).value;
//            	}else
//            		{
//            		//alert("equal  ");
//            		no_of=document.getElementById(noofdy[ii-1]).value;
//            		frs=from_dt_temp;
//            		}
//           // alert("frs    "+frs+"   no of "+ no_of);
//            try{
//            	var to_dt_ajax_obj= getTransport();
//            	if (to_dt_ajax_obj == null) {
//            		alert("Your borwser doesnot support AJAX");
//            		return;
//            	}
//            	 to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+frs+"&no_of_day="+no_of ;
//            	// alert(to_dth+"   to_dth");
//            		to_dt_ajax_obj.onreadystatechange = function() {
//            			if (to_dt_ajax_obj.readyState == 4) {
//            				document.body.style.cursor = "default";				 		
//            				document.getElementById("PHPDATA").innerHTML="";
//            				if (to_dt_ajax_obj.status == 200) {
//            					document.getElementById("PHPDATA").style.display  = "none";
//            					var re = to_dt_ajax_obj.responseXML
//            					.getElementsByTagName("response")[0];
//
//            					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
//            					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
//            					if (flag == "failure") {
//            						alert("Date Calculation Failure! Please give correct Format.");
//
//            					} else if (flag == "success") {
//            						if(cmd=="to_dt_find_old")
//            						{
//            							//alert(re.getElementsByTagName("to_date")[0].firstChild.nodeValue);
//            							var to_dates=re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
//            							 if(ii!=i)
//            				            	{
//            							document.getElementById(to_dt[ii-2]).value=to_dates;
//            							}
//            							 else
//            								 {
//            								 document.getElementById(to_dt[ii-1]).value=to_dates;
//            								 }
//            							//start
//            						    try{
//            				            	var to_dt_ajax_obj_1= getTransport();
//            				            	if (to_dt_ajax_obj_1 == null) {
//            				            		alert("Your borwser doesnot support AJAX");
//            				            		return;
//            				            	}
//            				            	 to_dth1 = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+to_dates+"&no_of_day="+1 ;
//            				            	// alert(to_dth1+"  to_dth1");
//            				            	 to_dt_ajax_obj_1.onreadystatechange = function() {
//            				            			if (to_dt_ajax_obj_1.readyState == 4) {
//            				            				document.body.style.cursor = "default";				 		
//            				            				document.getElementById("PHPDATA").innerHTML="";
//            				            				if (to_dt_ajax_obj_1.status == 200) {
//            				            					document.getElementById("PHPDATA").style.display  = "none";
//            				            					var rees = to_dt_ajax_obj_1.responseXML
//            				            					.getElementsByTagName("response")[0];
//
//            				            					var flag = rees.getElementsByTagName("flag")[0].firstChild.nodeValue;
//            				            					var cmd = rees.getElementsByTagName("command")[0].firstChild.nodeValue;
//            				            					if (flag == "failure") {
//            				            						alert("Date Calculation Failure! Please give correct Format.");
//
//            				            					} else if (flag == "success") {
//            				            						if(cmd=="to_dt_find_old")
//            				            						{
//            				            							//alert(rees.getElementsByTagName("to_date")[0].firstChild.nodeValue);
//            				            							if(ii!=i)
//            			            				            	{
//            				            								document.getElementById(frm_dt[ii-1]).value=rees.getElementsByTagName("to_date")[0].firstChild.nodeValue;
//            			            				            	}
//            				            							else
//            				            								{
//            				            								document.getElementById(frm_dt[ii]).value=rees.getElementsByTagName("to_date")[0].firstChild.nodeValue;
//            				            								}
//            				            							
//            				            							new_sp="new_req";
//            				            							frs=rees.getElementsByTagName("to_date")[0].firstChild.nodeValue;
//            				            						}
//            				            					}
//            				            				}
//            				            				else
//            				            					{
//            				            					document.getElementById("PHPDATA").style.display  = "none";
//            				            					}
//            				            			}else
//            				            			{
//            				            				document.body.style.cursor = "wait";
//
//            				            				document.getElementById("PHPDATA").style.display  = "block";
//            				            				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//            				            				document.getElementById("PHPDATA").innerHTML=temp;
//            				            			}
//            				            		};
//            				            		to_dt_ajax_obj_1.open("GET", to_dth1, true);
//            				            		to_dt_ajax_obj_1.send(null);
//            				            	
//            				            }
//            				            catch(fg)
//            				            {
//            				            	//alert(fg);
//            				            }
//            							//end
//            						}
//            					}
//            				}
//            				else
//            					{
//            					document.getElementById("PHPDATA").style.display  = "none";
//            					}
//            			}else
//            			{
//            				document.body.style.cursor = "wait";
//
//            				document.getElementById("PHPDATA").style.display  = "block";
//            				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
//            				document.getElementById("PHPDATA").innerHTML=temp;
//            			}
//            		};
//            		to_dt_ajax_obj.open("GET", to_dth, true);
//            		to_dt_ajax_obj.send(null);
//            	
//            }
//            catch(fg)
//            {
//            	//alert(fg);
//            }
//            	}
////            lev_ty.pop();
////			frm_dt.pop();
////			noofdy.pop();
////			to_dt.pop();
////           
//            //start
////        	var ids=this.id;
////        	var val="";
////        	var lm=ids.length;
//        	//var bb=ids.substring(lm-1, lm);
////            var rl=dom_frm_date.length;
////            //for(var i=0;i<rl;i++)
////            	//{
////            	alert("dom_frm_date  "+dom_frm_date.join()+"   dom_to_date   "+dom_to_date_new.join()+" no of days "+dom_no_of_day_new.join());
////            	
////            	//}
////            var bb=i+1;
////            alert(" bb "+bb+"   rl  "+rl);
////            for(var m=bb;m<=rl;m++)
////            	{
////            	alert("under for loop");
////        	try
////        	{
////        		var lk=("frm_date"+m).toString();
////        		alert("dom_frm_date   "+dom_frm_date[m-1]);
////        		alert("dom_to_date   "+dom_to_date_new[m-1]);
////        		alert(" dom_no_of_day_new "+dom_no_of_day_new[m-1]);
////        		document.getElementById(lk).value=dom_frm_date[m-1];
////        		//alert(val);
////        		//dom_frm_date.push(val);
////        		var to_date_=("to_date"+m).toString();
////        		document.getElementById(to_date_).value=dom_to_date_new[m-1];
////        	}
////        	catch(e){
////        		alert(e);
////        		return false;
////        	}
////            	}
//////            rename(i);
//////            total();
////            //end
//             
//            //rowCount--;
//             //alert("deleting after   :  "+document.getElementById(tableID).rows.length);
//            break delete_go;
//            }
//        }
//
//    }
//    	}
//    }catch(e) {
//       //alert(e);
//    }
//   
//}




function checkdate(objName) {
var datefield = objName;
if (chkdate(objName) == false) {
datefield.select();
alert("That date is invalid.");
datefield.focus();
return false;
}
else {
return true;
}
}


var mk_date=function(){

	var ids=this.id;
	var val="";
	var lm=ids.length;
	var bb=ids.substring(lm-1, lm);
	try
	{
		var lk=("frm_date"+bb).toString();
		val=document.getElementById(lk).value;	
		dom_no_of_day_new.push(val);
		dom_frm_date.push(val);
	}
	catch(e){
		//alert(e);
		return false;
	}
var leave_type_id_is=document.getElementById("leave_type"+bb).value;
var to_date_=("to_date"+bb).toString();	
//alert("leave_type_id_is  "+leave_type_id_is);
	var no_val=document.getElementById(ids).value;
	if(no_val==0)
		{
		alert("Please Enter Valid No Of Days");
		document.getElementById(ids).value="";
		document.getElementById("txt4").value="";
		document.getElementById(to_date_).value="";
		return false;
		}
	
	if(no_val!=""){
		no_val=parseInt(no_val)-1;
	}
	
	
	try{
		var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if((val!="" && leave_type_id_is!="")){
			var eid=document.getElementById("eid").value;
		var to_dte = "../../../../To_date_finder?command=to_dt_find&input_dt="+val+"&no_of_days="+no_val+"&eid="+eid+"&leave_type_id_is="+leave_type_id_is ;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (to_dt_ajax_obj.status == 200) {
					document.getElementById("PHPDATA").style.display  = "none";
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						if(cmd=="to_dt_find")
						{
							
							//start
							var bal_leave=re.getElementsByTagName("bal_leave")[0].firstChild.nodeValue;
							if(bal_leave<0)
							{
								document.getElementById(ids).value="";
									document.leave_appl.txt4.value="";
									document.getElementById(to_date_).value="";
								



								alert("Your Entry is Exceed : "+Math.abs(bal_leave));

							}else
								{
							//end
								dom_to_date_new.push(re.getElementsByTagName("to_date")[0].firstChild.nodeValue);
							document.getElementById(to_date_).value = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;															
							var appl_date=document.getElementById(to_date_).value;
							var cur_dt=new Date();

							var to_dtt=parseInt(cur_dt.getDate(),10);
							var to_mt=parseInt(cur_dt.getMonth()+1,10);
							var to_yr=parseInt(cur_dt.getFullYear(),10);
							var new_val=to_dtt+"/"+to_mt+"/"+to_yr;
							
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
									document.body.style.cursor = "default";				 		
									document.getElementById("PHPDATA").innerHTML="";
									if (compar.status == 200) {
										document.getElementById("PHPDATA").style.display  = "none";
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
														//start
														var lt=chk_frm_to_dt.length;
														
														try{
														for(var i=0;i<lt;i++)
															{
															chk_frm_to_dt.pop();
															
															}
														}
														catch(dd)
														{
															
														}
														var fir_frm=document.getElementById("txt1").value;
														var fir_to=document.getElementById("txt3").value;
														var myinput_dt=fir_frm+"-"+fir_to;
														chk_frm_to_dt.push(myinput_dt);
														var no=lev_ty.length;
														for(var m=0;m<no;m++)
														{

															var tmval=document.getElementById(lev_ty[m]).value;		

															/*
															 * frm_dt.splice(cur_loc,1); 
														noofdy.splice(cur_loc,1); 
														to_dt.splice(cur_loc,1); 
															 */
															var o=document.getElementById(lev_ty[m]).selectedIndex;
															var frn_dts_ck=document.getElementById(frm_dt[m]).value;
															var noofdy_ck=document.getElementById(noofdy[m]).value;
															var to_dt_ck=document.getElementById(to_dt[m]).value;
															if((o==0))
															{
																alert("Please Choose Leave Type First!");
																document.getElementById(frm_dt[m]).value="";
																document.getElementById(noofdy[m]).value="";
																document.getElementById(to_dt[m]).value="";
																return false;

															}
															else if(frn_dts_ck==""){
																alert("Please Choose From Date!");
																document.getElementById(noofdy[m]).value="";
																document.getElementById(to_dt[m]).value="";
																return false;
															}
															else if(noofdy_ck=="")
															{
																alert("Please Enter No Of days To Be Take Leave!");
																
																document.getElementById(to_dt[m]).value="";
																return false;
															}
															else if(to_dt_ck==""){
																alert("Please Enter Correct Date !");
																return false;
															}
															else
															{
																sele_val.push(tmval);

																var dom_frm_dt=document.getElementById(frm_dt[m]).value;	
																var dom_to_dt=document.getElementById(to_dt[m]).value;	
																var dom_vals=dom_frm_dt+"-"+dom_to_dt;
																chk_frm_to_dt.push(dom_vals);

															}

														}
														var date_strs=chk_frm_to_dt.join();

														try{
															var dom_dt_chk= getTransport();
															if (dom_dt_chk == null) {
																alert("Your borwser doesnot support AJAX");
																return;
															}
															var eid1 = document.leave_appl.eid.value;
															if((date_strs!="")&& (eid1!="")){
															var urlhhn = "../../../../hrm_leave_appl?command=chk&date_strs="+date_strs+"&eid1="+eid1;	

															dom_dt_chk.open("GET", urlhhn, true);
															dom_dt_chk.onreadystatechange = function() {
																if (dom_dt_chk.readyState == 4) {
																	document.body.style.cursor = "default";				 		
																	document.getElementById("PHPDATA").innerHTML="";

																	if (dom_dt_chk.status == 200) {
																		document.getElementById("PHPDATA").style.display  = "none";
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
																						//alert("no problem");
																						//domcall();
																					}else if(stat_db=="db_prob")
																					{
																						var m=lev_ty.length;


																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";

																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
																					}

																				}
																				else if(stat=="fail"){
																					if(stat_db=="db_prob")
																					{
																						var m=lev_ty.length;
																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";
																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
																					}
																					else
																					{
																						var m=lev_ty.length;
																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";
																						alert(" There Should Not Be Any Overlapping Over The Period!");
																					}
																					return false;

																				}

																			}
																		}
																	}
																	else
																		{
																		document.getElementById("PHPDATA").style.display  = "none";
																		}
																}else
																{
																	document.body.style.cursor = "wait";

																	document.getElementById("PHPDATA").style.display  = "block";
																	var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
																	document.getElementById("PHPDATA").innerHTML=temp;
																}
															};

															dom_dt_chk.send(null);	
															}

														}catch(ll)
														{
															//alert(ll);
														}
														//end
														
													}
													else
													{
														//document.getElementById(lk).value="";
														document.getElementById(ids).value="";
														document.getElementById(to_date_).value="";
														alert("Please Enter Correct Date related with your Leave Period  pertains");
													}
												}
												else if(radiosel_obj[0].checked==true)
													{
												
													if(state=="ok")
													{
														//start
														var lt=chk_frm_to_dt.length;

														try{
															for(var i=0;i<lt;i++)
															{
																chk_frm_to_dt.pop();

															}
														}
														catch(dd)
														{

														}
														var fir_frm=document.getElementById("txt1").value;
														var fir_to=document.getElementById("txt3").value;
														var myinput_dt=fir_frm+"-"+fir_to;
														chk_frm_to_dt.push(myinput_dt);
														var no=lev_ty.length;
														for(var m=0;m<no;m++)
														{

															var tmval=document.getElementById(lev_ty[m]).value;		

															/*
															 * frm_dt.splice(cur_loc,1); 
														noofdy.splice(cur_loc,1); 
														to_dt.splice(cur_loc,1); 
															 */
															var o=document.getElementById(lev_ty[m]).selectedIndex;
															var frn_dts_ck=document.getElementById(frm_dt[m]).value;
															var noofdy_ck=document.getElementById(noofdy[m]).value;
															var to_dt_ck=document.getElementById(to_dt[m]).value;
															if((o==0))
															{
																alert("Please Choose Leave Type First!");
																document.getElementById(frm_dt[m]).value="";
																document.getElementById(noofdy[m]).value="";
																document.getElementById(to_dt[m]).value="";
																return false;

															}
															else if(frn_dts_ck==""){
																alert("Please Choose From Date!");
																document.getElementById(to_dt[m]).value="";
																document.getElementById(noofdy[m]).value="";
																return false;
															}
															else if(noofdy_ck=="")
															{
																alert("Please Enter No Of days To Be Take Leave!");
																document.getElementById(to_dt[m]).value="";
																return false;
															}
															else if(to_dt_ck==""){
																alert("Please Enter Correct Date !");
																return false;
															}
															else
															{
																sele_val.push(tmval);

																var dom_frm_dt=document.getElementById(frm_dt[m]).value;	
																var dom_to_dt=document.getElementById(to_dt[m]).value;	
																var dom_vals=dom_frm_dt+"-"+dom_to_dt;
																chk_frm_to_dt.push(dom_vals);

															}

														}
														var date_strs=chk_frm_to_dt.join();

														try{
															var dom_dt_chk= getTransport();
															if (dom_dt_chk == null) {
																alert("Your borwser doesnot support AJAX");
																return;
															}
															var eid1 = document.leave_appl.eid.value;
															if((date_strs!="")&& (eid1!="")){
															var urlhhn = "../../../../hrm_leave_appl?command=chk&date_strs="+date_strs+"&eid1="+eid1;	

															dom_dt_chk.open("GET", urlhhn, true);
															dom_dt_chk.onreadystatechange = function() {
																if (dom_dt_chk.readyState == 4) {
																	document.body.style.cursor = "default";				 		
																	document.getElementById("PHPDATA").innerHTML="";

																	if (dom_dt_chk.status == 200) {
																		document.getElementById("PHPDATA").style.display  = "none";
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
																						//domcall();
																					}else if(stat_db=="db_prob")
																					{
																						var m=lev_ty.length;


																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";

																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
																					}

																				}
																				else if(stat=="fail"){
																					if(stat_db=="db_prob")
																					{
																						var m=lev_ty.length;
																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";
																						alert("You Have Already Submitted Leave Request for this Leave Period/Overlapped");
																					}
																					else
																					{
																						var m=lev_ty.length;
																						document.getElementById(lev_ty[m-1]).selectedIndex=0;
																						document.getElementById(frm_dt[m-1]).value="";
																						document.getElementById(noofdy[m-1]).value="";
																						document.getElementById(to_dt[m-1]).value="";
																						alert(" There Should Not Be Any Overlapping Over The Period!");
																					}
																					return false;

																				}

																			}
																		}
																	}
																	else
																		{
																		document.getElementById("PHPDATA").style.display  = "none";
																		}
																}else
																{
																	document.body.style.cursor = "wait";

																	document.getElementById("PHPDATA").style.display  = "block";
																	var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
																	document.getElementById("PHPDATA").innerHTML=temp;
																}
															};

															dom_dt_chk.send(null);	
															}

														}catch(ll)
														{
															//alert(ll);
														}
														
														//end
													}
													else
													{
														//document.getElementById(lk).value="";
														document.getElementById(ids).value="";
														document.getElementById(to_date_).value="";
														alert("Please Enter Correct Date related with your Leave Period  pertains");
													}
													
												}
												
											}
										}
									}
									else
										{
										document.getElementById("PHPDATA").style.display  = "none";
										}
								}
								else
								{
									document.body.style.cursor = "wait";

									document.getElementById("PHPDATA").style.display  = "block";
									var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
									document.getElementById("PHPDATA").innerHTML=temp;
								}
							};
							compar.open("GET", urlhh, true);
							compar.send(null);	
							
						}
					}
					}
				}
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}
		};
		if(eid!="" && leave_type_id_is!=""){
		to_dt_ajax_obj.open("GET", to_dte, true);
		to_dt_ajax_obj.send(null);
		}
		}

	}
	catch(nk)
	{
//alert(nk);
	}	
	total();
	return true;
};
function to_date_md(dt_val)
{

	var s;
	var val;
	var lm=dt_val.length;
	var bb=dt_val.substring(lm-1, lm);
	try
	{
		var lk=("frm_date"+bb).toString();
		val=document.getElementById(lk).value;
		s=(val).split("/");
	}
	catch(e){
		return false;
	}
	if(val.length==10)
	{
		try
		{
			var noof=("nofdays"+dt_val).toString();
			var to_date_=("to_date"+bb).toString();
			var no_val=document.getElementById(dt_val).value;			
			var
			one_day=1000*60*60*24*parseInt(no_val);
			var date1=new Date(s[2],(s[1]-1),s[0]);
			var newmin=one_day+date1.getTime();
			var newDate=new Date(newmin);
			var newMonth,newday;
			if((parseInt(newDate.getMonth())+1)<=9)
			{
				newMonth="0"+(parseInt(newDate.getMonth())+1);
			}
			else
			{
				newMonth=parseInt(newDate.getMonth())+1;
			}
			if((parseInt(newDate.getDate()))<=9)
			{
				newday="0"+parseInt(newDate.getDate());
			}
			else
			{
				newday=newDate.getDate();
			}
			document.getElementById(to_date_).value=newday+"/"+newMonth+"/"+newDate.getFullYear();
		}
		catch(h)
		{
			//alert(h);
		}
	}
}

var glo_date="";
function To_date_finder(input_dt,no_of_days)
{

	try{
		var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if((input_dt!="")&& (no_of_days!="")){
			var eid=document.getElementById("eid").value;
		var to_dth = "../../../../To_date_finder?command=to_dt_find&input_dt="+input_dt+"&no_of_days="+no_of_days+"&eid="+eid ;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
				document.body.style.cursor = "default";				 		
				document.getElementById("PHPDATA").innerHTML="";
				if (to_dt_ajax_obj.status == 200) {
					document.getElementById("PHPDATA").style.display  = "none";
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						if(cmd=="to_dt_find")
						{
							glo_date = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
						}

					}
				}
				else
					{
					document.getElementById("PHPDATA").style.display  = "none";
					}
			}else
			{
				document.body.style.cursor = "wait";

				document.getElementById("PHPDATA").style.display  = "block";
				var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
				document.getElementById("PHPDATA").innerHTML=temp;
			}
		};
		to_dt_ajax_obj.open("GET", to_dth, true);
		to_dt_ajax_obj.send(null);		
		}
	}
	catch(nk)
	{

	}
	//return glo_date;
	return true;

}



var no_of_day_calc=function(){
	//alert("no_of_day_finder");
	var onj=document.getElementById(txt3);alert("no_of_day_finder");
	var dates=showCalendarControl(document.leave_appl.txt3);alert("no_of_day_finder");
	onj.value=dates;
	//alert("no_of_day_finder");

	if((document.leave_appl.txt3.value!="")&& (document.leave_appl.txt1.value!="")){
		//alert("calling no of days finder");
		var from_dts=document.leave_appl.txt1.value;
		var to_dts=document.leave_appl.txt3.value;
		//alert("from date   "+from_dts+"   to_dts  "+to_dts);
	}
	//return true;
};


//appl date start



//appl date end

//calendar before start

function positionInfo(object) {

	var p_elm = object;

	this.getElementLeft = getElementLeft;
	function getElementLeft() {
		var x = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			x+= elm.offsetLeft;
			elm = elm.offsetParent;
		}
		return parseInt(x);
	}

	this.getElementWidth = getElementWidth;
	function getElementWidth(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetWidth);
	}

	this.getElementRight = getElementRight;
	function getElementRight(){
		return getElementLeft(p_elm) + getElementWidth(p_elm);
	}

	this.getElementTop = getElementTop;
	function getElementTop() {
		var y = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			y+= elm.offsetTop;
			elm = elm.offsetParent;
		}
		return parseInt(y);
	}

	this.getElementHeight = getElementHeight;
	function getElementHeight(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetHeight);
	}

	this.getElementBottom = getElementBottom;
	function getElementBottom(){
		return getElementTop(p_elm) + getElementHeight(p_elm);
	}
}

function CalendarControl() {

	var calendarId = 'CalendarControl';
	var currentYear = 0;
	var currentMonth = 0;
	var currentDay = 0;

	var selectedYear = 0;
	var selectedMonth = 0;
	var selectedDay = 0;

	var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	var dateField = null;

	function getProperty(p_property){
		var p_elm = calendarId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if (elm != null){
			if(elm.style){
				elm = elm.style;
				if(elm[p_property]){
					return elm[p_property];
				} else {
					return null;
				}
			} else {
				return null;
			}
		}
	}

	function setElementProperty(p_property, p_value, p_elmId){
		var p_elm = p_elmId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if((elm != null) && (elm.style != null)){
			elm = elm.style;
			elm[ p_property ] = p_value;
		}
	}

	function setProperty(p_property, p_value) {
		setElementProperty(p_property, p_value, calendarId);
	}

	function getDaysInMonth(year, month) {
		return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	}

	function getDayOfWeek(year, month, day) {
		var date = new Date(year,month-1,day);
		return date.getDay();
	}

	this.clearDate = clearDate;
	function clearDate() {
		dateField.value = '';
		hide();
	}

	this.setDate = setDate;
	function setDate(year, month, day) {
		if (dateField) {
			if (month < 10) {month = "0" + month;}
			if (day < 10) {day = "0" + day;}

			//var dateString = month+"-"+day+"-"+year;
			var dateString =day+"/"+ month+"/"+year;
			dateField.value = dateString;
			//dateField.blur();
			hide();
		}
		return;
	}

	this.changeMonth = changeMonth;
	function changeMonth(change)
	{
		//change here check arrow month ; if change=0 means calender will not allow
		if(change == -1)
		{
			if(currentYear == (getCurrentYear()-39)  )
			{
				if(currentMonth == 1 )
				{

					change=0;
				}
			}
		}
		else if(change == 1)
		{
			//alert(currentYear+"-curryear"+getCurrentYear()+"-"+getCurrentMonth() );
			if(currentYear == getCurrentYear()  )
			{
				if(currentMonth >= getCurrentMonth() )
				{

					change=0;
				}
			}
		}
		currentMonth += change;
		currentDay = 0;
		if(currentMonth > 12) {
			currentMonth = 1;
			currentYear++;
		} else if(currentMonth < 1) {
			currentMonth = 12;
			currentYear--;
		}

		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable();
	}

	this.changeYear = changeYear;
	function changeYear(change)
	{
		//change here check arrow year ; if change=0 means calender will not allow
		if(change == 1)
		{

			if(currentYear >= getCurrentYear() )
			{
				change=0;

			}

		}
		if(change == -1)
		{

			if(currentYear <= (getCurrentYear()-39)  )
			{
				change=0;
			}


		}


		currentYear += change;
		if(currentYear == getCurrentYear()  )
		{
			if(currentMonth > getCurrentMonth())
				currentMonth=getCurrentMonth();
		}
		currentDay = 0;
		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable();
	}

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

	function calendarDrawTable() {

		var dayOfMonth = 1;
		var validDay = 0;
		var startDayOfWeek = getDayOfWeek(currentYear, currentMonth, dayOfMonth);
		var daysInMonth = getDaysInMonth(currentYear, currentMonth);
		var css_class = null; //CSS class for each day

		var table = "<table cellspacing='0' cellpadding='0' border='0'>";
		table = table + "<tr class='header'>";
		table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear(-1);'>&laquo;</a></td>";
		table = table + "  <td colspan='3' class='title'>" + months[currentMonth-1] + "<br>" + currentYear + "</td>";

		table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth(1);'>&gt;</a></td>";
		table = table + "</tr>";
		table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

		for(var week=0; week < 6; week++) {
			table = table + "<tr>";
			for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++)
			{
				if(week == 0 && startDayOfWeek == dayOfWeek) 
				{
					validDay = 1;
				} else if (validDay == 1 && dayOfMonth > daysInMonth) 
				{
					validDay = 0;
				}

				if(validDay) 
				{
					if (dayOfMonth == selectedDay && currentYear == selectedYear && currentMonth == selectedMonth)
					{
						css_class = 'current';
					} else if (dayOfWeek == 0 || dayOfWeek == 6) 
					{
						css_class = 'weekend';
					} else 
					{
						css_class = 'weekday';
					}
					//chage in == getCurrentMonth() to <= getCurrentMonth()  and == getCurrentYear() to <= getCurrentYear()
					if(currentYear == getCurrentYear()  && currentMonth <= getCurrentMonth() && dayOfMonth <= getCurrentDay() )
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}
					else if(currentYear == getCurrentYear()  && currentMonth < getCurrentMonth() )
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}
					else  if(currentYear < getCurrentYear()   && currentYear >= (parseInt(getCurrentYear())-10))
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}


					else
					{
						table = table + "<td><a class='"+css_class+"'>"+dayOfMonth+"</a></td>";
					}

					//table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					dayOfMonth++;
				} else {
					table = table + "<td class='empty'>&nbsp;</td>";
				}
			}
			table = table + "</tr>";
		}

		table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl();'>Clear</a> | <a href='javascript:hideCalendarControl();'>Close</a></td></tr>";
		table = table + "</table>";

		return table;
	}

	this.show = show;
	function show(field) {
		can_hide = 0;

		// If the calendar is visible and associated with
		// this field do not do anything.
		if (dateField == field) {
			return;
		} else {
			dateField = field;
		}
		if(dateField) {
			try {
				var dateString = new String(dateField.value);
				var dateParts = dateString.split("/");

				selectedDay = parseInt(dateParts[0],10);
				selectedMonth = parseInt(dateParts[1],10);
				selectedYear = parseInt(dateParts[2],10);
			} catch(e) {}


		}

		if (!(selectedYear && selectedMonth && selectedDay)) {
			selectedMonth = getCurrentMonth();
			selectedDay = getCurrentDay();
			selectedYear = getCurrentYear();
		}

		currentMonth = selectedMonth;
		currentDay = selectedDay;
		currentYear = selectedYear;

		if(document.getElementById){

			calendar = document.getElementById(calendarId);
			calendar.innerHTML = calendarDrawTable(currentYear, currentMonth);

			setProperty('display', 'block');


			var fieldPos = new positionInfo(dateField);
			var calendarPos = new positionInfo(calendarId);

			var x = fieldPos.getElementLeft();
			var y = fieldPos.getElementBottom();

			setProperty('left', x + "px");
			setProperty('top', y + "px");

			if (document.all) {
				if(navigator.userAgent.indexOf('Opera')==-1)
					setElementProperty('display', 'block', 'CalendarControlIFrame');

				setElementProperty('left', x + "px", 'CalendarControlIFrame');
				setElementProperty('top', y + "px", 'CalendarControlIFrame');
				setElementProperty('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
				setElementProperty('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
			}

			/**/
		}

	}

	this.hide = hide;
	function hide() {
		if(dateField) {
			setProperty('display', 'none');
			setElementProperty('display', 'none', 'CalendarControlIFrame');
			dateField = null;
		}
	}

	this.visible = visible;
	function visible() {
		return dateField;
	}

	this.can_hide = can_hide;
	var can_hide = 0;
}

var calendarControl = new CalendarControl();

function showCalendarControl(textField) {
	// textField.onblur = hideCalendarControl;
	calendarControl.show(textField);
}

function clearCalendarControl() {
	calendarControl.clearDate();
}

function hideCalendarControl() {
	if (calendarControl.visible()) {
		calendarControl.hide();
	}
}

function setCalendarControlDate(year, month, day) {
	calendarControl.setDate(year, month, day);
}

function changeCalendarControlYear(change) {
	calendarControl.changeYear(change);
}

function changeCalendarControlMonth(change) {
	calendarControl.changeMonth(change);
}





//valendar before end
//calendar after new

function positionInfo_fn(object) {

	var p_elm = object;

	this.getElementLeft_fn = getElementLeft_fn;
	function getElementLeft_fn() {
		var x = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			x+= elm.offsetLeft;
			elm = elm.offsetParent;
		}
		return parseInt(x);
	}

	this.getElementWidth_fn = getElementWidth_fn;
	function getElementWidth_fn(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetWidth);
	}

	this.getElementRight_fn = getElementRight_fn;
	function getElementRight_fn(){
		return getElementLeft_fn(p_elm) + getElementWidth_fn(p_elm);
	}

	this.getElementTop_fn = getElementTop_fn;
	function getElementTop_fn() {
		var y = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			y+= elm.offsetTop;
			elm = elm.offsetParent;
		}
		return parseInt(y);
	}

	this.getElementHeight_fn = getElementHeight_fn;
	function getElementHeight_fn(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetHeight);
	}

	this.getElementBottom_fn = getElementBottom_fn;
	function getElementBottom_fn(){
		return getElementTop_fn(p_elm) + getElementHeight_fn(p_elm);
	}
}

function CalendarControl_fn() {

	var calendarId = 'CalendarControl';
	var currentYear = 0;
	var currentMonth = 0;
	var currentDay = 0;

	var selectedYear = 0;
	var selectedMonth = 0;
	var selectedDay = 0;

	var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	var dateField_n = null;

	function getProperty_fn(p_property){
		var p_elm = calendarId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if (elm != null){
			if(elm.style){
				elm = elm.style;
				if(elm[p_property]){
					return elm[p_property];
				} else {
					return null;
				}
			} else {
				return null;
			}
		}
	}

	function setElementProperty_fn(p_property, p_value, p_elmId){
		var p_elm = p_elmId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if((elm != null) && (elm.style != null)){
			elm = elm.style;
			elm[ p_property ] = p_value;
		}
	}

	function setProperty_fn(p_property, p_value) {
		setElementProperty_fn(p_property, p_value, calendarId);
	}

	function getDaysInMonth_fn(year, month) {
		return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	}

	function getDayOfWeek_fn(year, month, day) {
		var date = new Date(year,month-1,day);
		return date.getDay();
	}

	this.clearDate_fn = clearDate_fn;
	function clearDate_fn() {
		dateField_n.value = '';
		hide_fn();
	}

	this.setDate_fn = setDate_fn;
	function setDate_fn(year, month, day) {
		if (dateField_n) {
			if (month < 10) {month = "0" + month;}
			if (day < 10) {day = "0" + day;}

			//var dateString = month+"-"+day+"-"+year;
			var dateString =day+"/"+ month+"/"+year;
			dateField_n.value = dateString;
			//dateField.blur();
			hide_fn();
		}
		return;
	}

	this.changeMonth_fn = changeMonth_fn;
	function changeMonth_fn(change) {



		if(change == 1)
		{

			if(currentMonth == getCurrentMonth_fn() )
			{
				change=1;

			}

		}
		if(change == -1)
		{

			if(currentMonth == getCurrentMonth_fn() )
			{

				// if(currentYear < getCurrentYear() )
					// {
					change=0;
					// }
				//  else
					//  {
					//change=1;
			}
		}




		currentMonth += change;
		currentDay = 0;
		if(currentMonth > 12) {
			currentMonth = 1;
			currentYear++;
		} else if(currentMonth < 1) {
			currentMonth = 12;
			currentYear--;
		}

		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable_fn();
	}

	this.changeYear_fn = changeYear_fn;
	function changeYear_fn(change) {

		if(change == 1)
		{

			if(currentYear == getCurrentYear_fn() )
			{
				change=1;

			}

		}
		if(change == -1)
		{

			if(currentYear == getCurrentYear_fn()  )
			{
				change=0;
			}


		}


		currentYear += change;
		if(currentYear == getCurrentYear_fn()  )
		{
			if(currentMonth > getCurrentMonth_fn())
				currentMonth=getCurrentMonth_fn();
		}
		currentDay = 0;
		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable_fn();

	}

	function getCurrentYear_fn() {
		var year = new Date().getYear();
		if(year < 1900) year += 1900;
		return year;
	}

	function getCurrentMonth_fn() {
		return new Date().getMonth() + 1;
	} 

	function getCurrentDay_fn() {
		return new Date().getDate();
	}

	function calendarDrawTable_fn() {

		var dayOfMonth = 1;
		var validDay = 0;
		var startDayOfWeek = getDayOfWeek_fn(currentYear, currentMonth, dayOfMonth);
		var daysInMonth = getDaysInMonth_fn(currentYear, currentMonth);
		var css_class = null; //CSS class for each day

		var table = "<table cellspacing='0' cellpadding='0' border='0'>";
		table = table + "<tr class='header'>";
		table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth_fn(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear_fn(-1);'>&laquo;</a></td>";
		table = table + "  <td colspan='3' class='title'>" + months[currentMonth-1] + "<br>" + currentYear + "</td>";
		table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear_fn(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth_fn(1);'>&gt;</a></td>";
		table = table + "</tr>";
		table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

		for(var week=0; week < 6; week++) {
			table = table + "<tr>";
			for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++) {
				if(week == 0 && startDayOfWeek == dayOfWeek) {
					validDay = 1;
				} else if (validDay == 1 && dayOfMonth > daysInMonth) {
					validDay = 0;
				}

				if(validDay) {
					if (dayOfMonth == selectedDay && currentYear == selectedYear && currentMonth == selectedMonth) {
						css_class = 'current';
					} else if (dayOfWeek == 0 || dayOfWeek == 6) {
						css_class = 'weekend';
					} else {
						css_class = 'weekday';
					}


					if(currentYear == getCurrentYear_fn()  && currentMonth == getCurrentMonth_fn() && dayOfMonth < getCurrentDay_fn() )
					{

						table = table + "<td>"+dayOfMonth+"</td>";
						// table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";

					}
					else 
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate_fn("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
						//table = table + "<td>"+dayOfMonth+"</td>";
					}


					dayOfMonth++;
				} else {
					table = table + "<td class='empty'>&nbsp;</td>";
				}
			}
			table = table + "</tr>";
		}

		table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl_fn();'>Clear</a> | <a href='javascript:hideCalendarControl_fn();'>Close</a></td></tr>";
		table = table + "</table>";

		return table;
	}

	this.show_fn = show_fn;
	function show_fn(field) {
		can_hide = 0;

		// If the calendar is visible and associated with
		// this field do not do anything.
		if (dateField_n == field) {
			return;
		} else {
			dateField_n = field;
		}
		if(dateField_n) {
			try {
				var dateString = new String(dateField.value);
				var dateParts = dateString.split("/");

				selectedDay = parseInt(dateParts[0],10);
				selectedMonth = parseInt(dateParts[1],10);
				selectedYear = parseInt(dateParts[2],10);
			} catch(e) {}


		}

		if (!(selectedYear && selectedMonth && selectedDay)) {
			selectedMonth = getCurrentMonth_fn();
			selectedDay = getCurrentDay_fn();
			selectedYear = getCurrentYear_fn();
		}

		currentMonth = selectedMonth;
		currentDay = selectedDay;
		currentYear = selectedYear;

		if(document.getElementById){

			calendar = document.getElementById(calendarId);
			calendar.innerHTML = calendarDrawTable_fn(currentYear, currentMonth);

			setProperty_fn('display', 'block');


			var fieldPos = new positionInfo_fn(dateField_n);
			var calendarPos = new positionInfo_fn(calendarId);

			var x = fieldPos.getElementLeft_fn();
			var y = fieldPos.getElementBottom_fn();

			setProperty_fn('left', x + "px");
			setProperty_fn('top', y + "px");

			if (document.all) {
				if(navigator.userAgent.indexOf('Opera')==-1)
					setElementProperty_fn('display', 'block', 'CalendarControlIFrame');

				setElementProperty_fn('left', x + "px", 'CalendarControlIFrame');
				setElementProperty_fn('top', y + "px", 'CalendarControlIFrame');
				setElementProperty_fn('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
				setElementProperty_fn('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
			}

			/**/
		}

	}

	this.hide_fn = hide_fn;
	function hide_fn() {
		if(dateField_n) {
			setProperty_fn('display', 'none');
			setElementProperty_fn('display', 'none', 'CalendarControlIFrame');
			dateField_n = null;
		}
	}

	this.visible_fn = visible_fn;
	function visible_fn() {
		return dateField_n;
	}

	this.can_hide = can_hide;
	var can_hide = 0;
}

var calendarControl_obj = new CalendarControl_fn();

function showCalendarControl_after(textField) {
	// textField.onblur = hideCalendarControl;
	calendarControl_obj.show_fn(textField);
}

function clearCalendarControl_fn() {
	calendarControl_obj.clearDate_fn();
}

function hideCalendarControl_fn() {
	if (calendarControl_obj.visible_fn()) {
		calendarControl_obj.hide_fn();
	}
}

function setCalendarControlDate_fn(year, month, day) {
	calendarControl_obj.setDate_fn(year, month, day);
}

function changeCalendarControlYear_fn(change) {
	calendarControl_obj.changeYear_fn(change);
}

function changeCalendarControlMonth_fn(change) {
	calendarControl_obj.changeMonth_fn(change);
}

document.write("<iframe id='CalendarControlIFrame' src='javascript:false;' frameBorder='0' scrolling='no'></iframe>");
document.write("<div id='CalendarControl' ></div>");

//calendar after new end

