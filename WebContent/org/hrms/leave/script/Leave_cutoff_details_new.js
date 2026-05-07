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
self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);




var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ brow="iex";}  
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
                        
                       // CallServer1('getexisting', 'null');
            			callServer('cutoff','null');
            			//CallServer('validatecheck', 'null');
            			//CallServer1("leavetype_wo",'null');
            			//getLeaveType();

                   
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


function clearAll1()
{
	location.reload(true);
//	document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
//	document.Leave_cutoff_details_Frm.emp_name.value="";
//	document.Leave_cutoff_details_Frm.desg_name.value="";
//	document.Leave_cutoff_details_Frm.cod.value="";
//
//
//	
//	 document.getElementById("leavetypeid").options[0].selected='--Select--';
//	 document.getElementById("leavetypeid").length=1;
//
//	document.Leave_cutoff_details_Frm.upto.value="";
//	document.Leave_cutoff_details_Frm.over.value="";
//	document.Leave_cutoff_details_Frm.noofdaysavailed.value="";
//	document.Leave_cutoff_details_Frm.remarks.value="";
//	document.Leave_cutoff_details_Frm.noofdaysavd.value="";
//
//
//	document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
//
//	document.getElementById('mlothertypes').style.display='none';
//	document.getElementById('elbalance').style.display='none';
//	document.getElementById('remarksdiv').style.display='block';
//	
//	var tlist=document.getElementById("tlist");
//	try
//	{
//		tlist.innerHTML="";
//		
//		
//	}
//	catch(e)
//	{
//		tlist.innerText="";
//	}

}



function Exit()
{
	self.close();
}


function CallServer1(command,param)
{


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
	
	else if(command=="Check")
    {
		      var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
                if(flag.length>0)
                {
                	 url="../../../../Leave_cutoff_other_details_serv_new?command=check&txtEmployeeid="+txtEmployeeid;
                var req=getTransport();
                req.open("GET",url,true);        
                req.onreadystatechange=function()
                {
                   processResponse(req);
                }   
                req.send(null);
                }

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


function callServer(command, param) 
{


	
	 if(command == "cutoff")
	{

		var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		url = "../../../../Leave_cutoff_details_serv_new?command=cutoff&txtEmployeeid=" + txtEmployeeid;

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
						//document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
						try
						{
							var vali=document.Leave_cutoff_details_Frm.iamvalidate.value;
							if(vali=="iamvalidate")
							{
								//alert("i am validare");
								getLeaveType_vali();
							}
						}
						catch(d)
						{
							getLeaveType();
						}
						
						
						
						
					}
					else if (res == "failure")
					{
						alert("Leave CutOff Date is Not Available in this Employee ID : " + txtEmployeeid);
						//document.Leave_cutoff_details_Frm.cmdsubmit.disabled = true;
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

	 
	 
	 /*if(command == "validatecheck")
		{

			var txtEmployeeid = document.Leave_cutoff_details_Frm.txtEmployeeid.value;
			url = "../../../../Leave_cutoff_details_serv_new?command=validatecheck&txtEmployeeid=" + txtEmployeeid;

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
							//document.Leave_cutoff_details_Frm.cmdsubmit.disabled = false;
							try
							{
								var vali=document.Leave_cutoff_details_Frm.iamvalidate.value;
								if(vali=="iamvalidate")
								{
									//alert("i am validare");
									getLeaveType_vali();
								}
							}
							catch(d)
							{
								getLeaveType();
							}
							
							
							
							
						}
						else if (res == "failure")
						{
							alert("Leave CutOff Date is Not Available in this Employee ID : " + txtEmployeeid);
							//document.Leave_cutoff_details_Frm.cmdsubmit.disabled = true;
							document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
							document.Leave_cutoff_details_Frm.emp_name.value="";
							document.Leave_cutoff_details_Frm.desg_name.value="";
							document.Leave_cutoff_details_Frm.txtEmployeeid.focus();

						}
					}
				}

			};
			reqnew.send(null);
		}*/	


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

function getLeaveType_vali()
{
	
	var req=getTransport();
	var url="../../../../Leave_cutoff_details_serv_new?command=post_method&emp="+document.getElementById('txtEmployeeid').value;
	req.open("GET", url, true);
	req.onreadystatechange = function()
	{
	//alert("getresponse");
		response=req.responseXML.getElementsByTagName("response")[0];
		changepagesize_vali();
	};
	req.send(null);

};
function getLeaveType()
{
	
	var req=getTransport();
	var url="../../../../Leave_cutoff_details_serv_new?command=post_method&emp="+document.getElementById('txtEmployeeid').value;
	//alert(url);
	req.open("GET", url, true);
	req.onreadystatechange = function()
	{
		if(req.readyState==4)
		{ 

			if(req.status==200)
			{ 
				//alert("req.responseXML "+req.responseXML.getElementsByTagName("response")[0]);
				response=req.responseXML.getElementsByTagName("response")[0];				
				changepagesize();
			}
		}		
	};
	req.send(null);

};
function changepagesize_vali() 
{
	
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("LEAVE_ID").length;
	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject)
		{
			cmbpage.add(option, null);
		}
	}
	changepage_vali();

}
function changepagesize() 
{
	
	
	pagesize = document.getElementById("cmbpagination").value;
	//alert(response.getElementsByTagName("LEAVE_ID").length);
	var lennn="" ;
	try{
	 lennn = parseInt(response.getElementsByTagName("LEAVE_ID").length);
	 //alert("lennn  "+lennn);
	}catch(h)
	{
		//alert(h);
	}
	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((lennn / pagesize) + 1); i++) 
	{
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject)
		{
			cmbpage.add(option, null);
		}
	}
	changepage();

}

var my_method=function()
{
	
	var my_id=this.id;
	var vaal=this.value;
	try{
		if(this.checked==true)
		{
			//alert("ok ");
		


		//alert("value is "+vaal);
		
		if(my_id=="EL")
		{
			document.getElementById("balUp"+vaal).disabled=false;
			document.getElementById("balOver"+vaal).disabled=true;
			document.getElementById("remark"+vaal).disabled=false;
		}
		else
		{

			document.getElementById("avail"+vaal).disabled=false;
			document.getElementById("remark"+vaal).disabled=false;
		}
		}
		else
		{
			
			if(my_id=="EL")
			{
				
				document.getElementById("balUp"+vaal).disabled=true;
				document.getElementById("balUp"+vaal).value="";
				document.getElementById("balOver"+vaal).disabled=true;
				document.getElementById("balOver"+vaal).value="";
				document.getElementById("remark"+vaal).disabled=true;
				document.getElementById("remark"+vaal).value="";
			}
			else
			{

				document.getElementById("avail"+vaal).disabled=true;
				document.getElementById("avail"+vaal).value="";
				document.getElementById("remark"+vaal).disabled=true;
				document.getElementById("remark"+vaal).value="";
			}
		}
	}
	catch(s)
	{
		//alert(s);
	}
	
	
};
var blur_call=function()
{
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

var blur_vali=function()
{
	var my_id=this.id;
	var arr=new Array();
	 arr=my_id.split("balUp");
	 
	var upto=this.value;
	var nxt_id="balOver"+arr[1];
	
	try{
		
		if(document.getElementById(nxt_id).value!="" && upto!="")
			{
//			var ss=document.getElementById(nxt_id).value;
//			var limit=upto+parseInt(ss);
//			if(limit>240)
//				{
//				alert("dsfsdf 240");
//				alert("Your Entry is Exceed to Maximum Days Allowed");
//				document.getElementById(nxt_id).value="";
//				this.value="";
//				this.focus();
//				}
			document.getElementById(nxt_id).value="";
			}
	//var upto=parseInt(document.Leave_cutoff_details_Frm.upto.value);
	if(upto<=224)
	{ 
		document.getElementById(nxt_id).disabled = true;
		document.getElementById(nxt_id).value="";
		//document.Leave_cutoff_details_Frm.remarks.focus();
		return false;
	}
	else if(upto>=225 && upto<=240)
	{ 
		
		document.getElementById(nxt_id).disabled = false;
		document.getElementById(nxt_id).focus();
		return false;
	}
	else if (upto>240)
	{
		//alert("greater 240");
		document.getElementById(nxt_id).disabled=true;
		document.getElementById(nxt_id).value="";
		alert("Your Entry is Exceed to Maximum Days Allowed");
		this.value="";
		this.focus();
		return false;
	} 	
	}
	catch(sss)
	{
		//alert(sss);
	}
	
};



var blur_vali1=function()
{
	var my_id=this.id;
	
	//var my_id=this.id;
	var arr=new Array();
	 arr=my_id.split("balOver");
	 
	//var upto=this.value;
	var nxt_id="balUp"+arr[1];
	var dsss=document.getElementById(nxt_id).value;
	//alert("dsss  "+dsss);
	
	var over=parseInt(this.value);
	
	if(over<=15)
		{
	var bb=255-parseInt(dsss);
	try{
		
		if(over>bb)
		{ 
			alert("Your Entry is Exceed to Balance Days Availed ");
			document.getElementById(my_id).value="";
			//document.getElementById(my_id).focus();
			return false;
		}
	}
	catch(sss)
	{
		//alert(sss);
	}
		}else
			{
			alert("Your Entry is Exceed to Balance Days Availed ");
			document.getElementById(my_id).value="";
			//document.getElementById(my_id).focus();
			return false;
			
			}
	
};


var blur_vali2=function()
{
	var my_id=this.id;
	
	var over=this.value;
	var arr=new Array();
	 arr=my_id.split("avail");
	 
	var upto=this.value;
	var nxt_id="max"+arr[1];
	
	var max_val=document.getElementById(nxt_id).value;
	//alert("my input "+over +"my hidden input  "+max_val);
	
if(parseInt(over)>parseInt(max_val))
{
	alert("Your Entry is Exceed to Maximum Days Allowed");
	this.value="";
}
	
	
};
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

var process_len=0;

function changepage_vali() 
{
	
	
	

	process_len=0;
	var tlist = document.getElementById("tblList");
	try
	{
		tlist.innerHTML = "";
	} catch (e)
	{
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("LEAVE_ID").length;	
	//alert("length"+len);
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
	{		
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
		//alert("under try");
	for ( var i = ll; i < ul; i++) 
	{	
		//alert("under for loop");
		var leavename=response.getElementsByTagName("LEAVE_NAME")[i].firstChild.nodeValue;
		
		var LEAVE_ID=response.getElementsByTagName("LEAVE_ID")[i].firstChild.nodeValue;
		var el_flag="";
		var oth_flg="";
		
		var balupto=response.getElementsByTagName("BALANCE_UPTO_LIMIT")[i].firstChild.nodeValue;
	//	alert("balupto :  " +balupto +"       LEAVE_ID  :"+ LEAVE_ID);
		//if(balupto=="0" || balupto=="" || balupto=="null")
		//{
			//alert(" EL here come");
			//balupto="";
			//el_flag="no_val";
		//}

		
		var balover=response.getElementsByTagName("BALANCE_OVER_LIMIT")[i].firstChild.nodeValue;
		if(balover=="0")
		{
			balover="";
		}
		
		var availedsofar=response.getElementsByTagName("AVAILED_SOFAR")[i].firstChild.nodeValue;
		//alert("availedsofar :  " +availedsofar +"       LEAVE_ID  :"+ LEAVE_ID);
		//if(availedsofar=="0" || availedsofar=="" || availedsofar=="null")
		//{
			//alert("here come");
			//availedsofar="";
			//oth_flg="no_val";
		//}else
		//{
		//	oth_flg="have_val";
		//}
		
		var MAX_DAYS_ALLOWED=response.getElementsByTagName("MAX_DAYS_ALLOWED")[i].firstChild.nodeValue;
		
		var remark=response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		var pro_fl=response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;		
		//remark=remark.trim();
		if(remark==null ||remark=='null')
		remark='';
		
		var tr = document.createElement("TR");
		tr.id = seq;	
		
		//if(pro_fl!="FR")
		//{
			
			
			
		
		
		
		//var tr = document.createElement("TR");
		//tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(leavename);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		
		var td4 = document.createElement("TD");	
		if(LEAVE_ID=="EL")
		{
		var txt1= document.createElement("input");
		//txt1.type="hidden";
		txt1.name="balUp"+LEAVE_ID;
		txt1.id="balUp"+LEAVE_ID;
		txt1.onkeypress=blur_call;
		txt1.onblur=blur_vali;
		txt1.maxLength="3";
		//txt1.maxLength="4";
		if(balupto==0 || pro_fl=="FR")
		{
			txt1.disabled=true;
		
		}
		else
		{
				txt1.disabled=false;
				//txt11.checked=true;
		}
		txt1.value=balupto;		
		td4.appendChild(txt1);
		}		
		tr.appendChild(td4);
		
		
		
		var td40 = document.createElement("TD");
		if(LEAVE_ID=="EL")
		{
		var txt2= document.createElement("input");
		//txt2.type="hidden";
		txt2.name="balOver"+LEAVE_ID;
		txt2.id="balOver"+LEAVE_ID;
		txt2.onkeypress=blur_call;
		txt2.onblur=blur_vali1;
		txt2.maxLength="2";
		
			
		txt2.value=balover;
		if(balover==0 || pro_fl=="FR")
		{
		txt2.disabled=true;
		}
		else
		{
			txt2.disabled=false;
			//txt11.checked=true;
		}
		td40.appendChild(txt2);
		}
		
		tr.appendChild(td40);
		
		
		
		var td2=document.createElement("TD");			
		var txt3= document.createElement("input");
		txt3.name="avail"+LEAVE_ID;
		txt3.id="avail"+LEAVE_ID;
		txt3.value=availedsofar;
		txt3.onkeypress=blur_call;
		txt3.maxLength="4";
		txt3.onblur=blur_vali2;
		if(availedsofar==0 || pro_fl=="FR")
		{
			txt3.disabled=true;
		}
		else
		{
		    txt3.disabled=false;
		    //txt11.checked=true;
		}
		if(LEAVE_ID!="EL")
		{
		td2.appendChild(txt3);
		}
     	tr.appendChild(td2);
     	
     	
     	
     	var txt13= document.createElement("input");
     	txt13.type="hidden";
     	txt13.name="max"+LEAVE_ID;
     	txt13.id="max"+LEAVE_ID;
     	//txt13.onkeypress=blur_call;
     	//txt13.onblur=blur_vali;
		
     	txt13.value=MAX_DAYS_ALLOWED;		
     	td2.appendChild(txt13);
		
		tr.appendChild(td2);
		
		
		
		
    	
		var td3=document.createElement("TD");
		var txt4= document.createElement("input");
		txt4.name="remark"+LEAVE_ID;
		txt4.id="remark"+LEAVE_ID;
	
		txt4.setAttribute("style","height: 37px; width: 165px");
		if(remark=="" || pro_fl=="FR")
		{
			txt4.disabled=true;
		}
		else
		{
			txt4.disabled=false;
		    //txt11.checked=true;
		}
		txt4.value=remark;		
		td3.appendChild(txt4);
		
		tr.appendChild(td3);
		
		
		var td1_1 = document.createElement("TD");
		var txt11= document.createElement("input");
		txt11.type="button";
		txt11.name=LEAVE_ID;
		txt11.id=LEAVE_ID;
		txt11.value="Validate";	
		txt11.onclick=validate_me;
		if(pro_fl=="FR")
			{
			txt11.disabled=true;	
			}else
				{
				txt11.disabled=false;	
				}
		
		//txt11.disabled=false;	
		td1_1.appendChild(txt11);
		tr.appendChild(td1_1);
		
		
		
		if(LEAVE_ID=="EL" && balupto!="0")
		{
			//alert("this is  "+LEAVE_ID+"  balupto   "+balupto);
			process_len=parseInt(process_len)+1;
			//alert("appending "+process_len);
			if(brow=="iex"){
				var vartab = tlist.insertRow(-1);
				
				vartab.appendChild(td1);
				vartab.appendChild(td4);
				vartab.appendChild(td40);
				vartab.appendChild(td2);
				vartab.appendChild(td3);
				vartab.appendChild(td1_1);
			}
			else
			{
				tlist.appendChild(tr);
			}
		}
		
		if(LEAVE_ID!="EL" && availedsofar!="0")
		{
			//alert("this is  "+LEAVE_ID+"  availedsofar   "+availedsofar);
			process_len=parseInt(process_len)+1;
			//alert("appending "+process_len);
			if(brow=="iex"){
				var vartab = tlist.insertRow(-1);
				
				vartab.appendChild(td1);
				vartab.appendChild(td4);
				vartab.appendChild(td40);
				vartab.appendChild(td2);
				vartab.appendChild(td3);
				vartab.appendChild(td1_1);
			}
			else
			{
				tlist.appendChild(tr);
			}
		}
		
//		if(el_flag=="no_val" || oth_flg=="no_val")
//		{
//			
//		}else{
//			process_len=parseInt(process_len)+1;
//			//alert("appending "+process_len);
//		tlist.appendChild(tr);
//		}
//		if(brow=="iex"){
//			var vartab = tlist.insertRow(-1);
//			vartab.appendChild(td1_1);
//			vartab.appendChild(td1);
//			vartab.appendChild(td4);
//			vartab.appendChild(td40);
//			vartab.appendChild(td2);
//			vartab.appendChild(td3);			
//		}
//		else
//		{
//			tlist.appendChild(tr);
//		}
		seq++;	
		
		
	
	//	}
		
	}
	}
	catch(err)
	{
		//alert(err);
	}
	}
	try{
	//alert(process_len+"   process_len");
	if(parseInt(process_len)==0)
	{
		
		 var iframe=document.getElementById("tblList");
         //iframe.focus();
		 //if(navigator.appName.indexOf('Microsoft')!=-1)
		 try{
             iframe.innerHTML="<tr><td align=center colspan=6>There is No Data to Display</td></tr>";
		 }catch(f)
		 {
			 iframe.innerText="There is No Data to Display";
	         //iframe.innerHTML="<tr><td align=center colspan=6>There is No Data to Display</td></tr>";
		 }
        // else
             
         //alert("There is NO Records to Validate");
	}	}
	catch(ff)
	{
		//alert(ff);
	}
		

}

function changepage() 
{
	
	var tlist = document.getElementById("tblList");
	try
	{
		tlist.innerHTML = "";
	} catch (e)
	{
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("LEAVE_ID").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
	{		
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try
	{
		
	for ( var i = ll; i < ul; i++) 
	{			
		var leavename=response.getElementsByTagName("LEAVE_NAME")[i].firstChild.nodeValue;		
		var LEAVE_ID=response.getElementsByTagName("LEAVE_ID")[i].firstChild.nodeValue;		
		var balupto=response.getElementsByTagName("BALANCE_UPTO_LIMIT")[i].firstChild.nodeValue;		
		if(balupto=="0")
		{
			balupto="";
		}	 

		
		var balover=response.getElementsByTagName("BALANCE_OVER_LIMIT")[i].firstChild.nodeValue;		
		if(balover=="0")
		{
			balover="";
		}
		
		var availedsofar=response.getElementsByTagName("AVAILED_SOFAR")[i].firstChild.nodeValue;		
		if(availedsofar=="0")
		{
			availedsofar="";
		}		
		var MAX_DAYS_ALLOWED=response.getElementsByTagName("MAX_DAYS_ALLOWED")[i].firstChild.nodeValue;		
		var remark=response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;		
		var pro_fl=response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;		
		//remark=remark.trim();
		if(remark==null ||remark=='null')
		remark='';		
		var tr = document.createElement("TR");
		tr.id = seq;	
		var td1_1 = document.createElement("TD");
		var txt11= document.createElement("input");
		txt11.type="checkbox";
		txt11.name="MY_checkbox";
		txt11.id=LEAVE_ID;
		txt11.value=seq;	
		txt11.onclick=my_method;
		if(pro_fl=="FR")
		{
			txt11.disabled=true;	
		}
		td1_1.appendChild(txt11);
		tr.appendChild(td1_1);
		
		
		//var tr = document.createElement("TR");
		//tr.id = seq;		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(leavename);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		
		var td4 = document.createElement("TD");	
		if(LEAVE_ID=="EL")
		{
		var txt1= document.createElement("input");
		//txt1.type="hidden";
		txt1.name="balUp"+seq;
		txt1.id="balUp"+seq;
		txt1.onkeypress=blur_call;
		txt1.onblur=blur_vali;
		txt1.maxLength="3";
		if(balupto==0 || pro_fl=="FR")
		{
			txt1.disabled=true;
		
		}
		else
		{
				txt1.disabled=false;
				txt11.checked=true;
		}
		txt1.value=balupto;		
		td4.appendChild(txt1);
		}		
		tr.appendChild(td4);
		
		
		
		var td40 = document.createElement("TD");
		if(LEAVE_ID=="EL")
		{
		var txt2= document.createElement("input");
		//txt2.type="hidden";
		txt2.name="balOver"+seq;
		txt2.id="balOver"+seq;
		txt2.maxLength="2";
		txt2.onkeypress=blur_call;
		txt2.onblur=blur_vali1;
		
			
		txt2.value=balover;
		if(balover==0 || pro_fl=="FR")
		{
		txt2.disabled=true;
		}
		else
		{
			txt2.disabled=false;
			txt11.checked=true;
		}
		td40.appendChild(txt2);
		}
		
		tr.appendChild(td40);
		
		
		
		var td2=document.createElement("TD");			
		var txt3= document.createElement("input");
		txt3.name="avail"+seq;
		txt3.id="avail"+seq;
		txt3.maxLength="4";
		txt3.value=availedsofar;
		txt3.onkeypress=blur_call;
		txt3.onblur=blur_vali2;
		if(availedsofar==0 || pro_fl=="FR")
		{
			txt3.disabled=true;
		}
		else
		{
		    txt3.disabled=false;
		    txt11.checked=true;
		}
		if(LEAVE_ID!="EL")
		{
		td2.appendChild(txt3);
		}
     	tr.appendChild(td2);
     	
     	
     	
     	var txt13= document.createElement("input");
     	txt13.type="hidden";
     	txt13.name="max"+seq;
     	txt13.id="max"+seq;
     	//txt13.onkeypress=blur_call;
     	//txt13.onblur=blur_vali;
		
     	txt13.value=MAX_DAYS_ALLOWED;		
     	td2.appendChild(txt13);
		
		tr.appendChild(td2);
		
		
		
		
    	
		var td3=document.createElement("TD");
		var txt4= document.createElement("input");
		txt4.name="remark"+seq;
		txt4.id="remark"+seq;
	
		txt4.setAttribute("style","height: 37px; width: 165px");
		if(remark=="" || pro_fl=="FR")
		{
			txt4.disabled=true;
		}
		else
		{
			txt4.disabled=false;
		    txt11.checked=true;
		}
		txt4.value=remark;		
		td3.appendChild(txt4);
		tr.appendChild(td3);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td1_1);
			vartab.appendChild(td1);
			vartab.appendChild(td4);
			vartab.appendChild(td40);
			vartab.appendChild(td2);
			vartab.appendChild(td3);			
		}
		else
		{
			tlist.appendChild(tr);
		}	
		seq++;		
	}
	}
	catch(err)
	{
		//alert(err);
	}
	}
	else
	{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}			
		

}
var mypass=new Array();
var el_val=new Array();
var error_list=new Array();
var unchecked_entry=new Array();
function call_add()
{
	var pp=el_val.length;
	for(var i=0;i<pp;i++)
	{
		el_val.pop();
	}
	var ptp=mypass.length;
	for(var i=0;i<ptp;i++)
	{
		mypass.pop();
	}
	var pttp=error_list.length;
	for(var i=0;i<pttp;i++)
	{
		error_list.pop();
	}
//	validation
try{

	for(var i=0;i<seq;i++)
	{

		if(document.Leave_cutoff_details_Frm.MY_checkbox[i].checked==true)
		{
			//alert("clicked id was "+document.Leave_cutoff_details_Frm.MY_checkbox[i].id);
			var id_is=document.Leave_cutoff_details_Frm.MY_checkbox[i].id;
			if(id_is!="EL")
			{
				//alert("not el");
				var dt="avail"+i;
				var val=document.getElementById(dt).value;
				if(val=="")
				{
					//alert("Please Enter Leave Type of  "+id_is +"   inputs");
					error_list.push(id_is);
				}
				else
				{
					
					var rem=document.getElementById("remark"+i).value;
					if(rem=="")
						{
						rem='null';
						}
					var lc=id_is+"-"+val+"_"+rem;
					mypass.push(lc);
				}

			}
			else if(id_is=="EL")
			{
				var upto_id="balUp"+i;
				var balOver_id="balOver"+i;
				var upto=document.getElementById(upto_id).value;
				var val=document.getElementById(balOver_id).value;
			
				if(val=="")
				{
					val=0;
				}
				//alert("upto "+upto+"  val "+val);
				try{
					//var upto=parseInt(document.Leave_cutoff_details_Frm.upto.value);
					if(upto!="")
					{ 

						el_val.push(upto);
						el_val.push(val);
						var rem=document.getElementById("remark"+i).value;
						if(rem=="")
						{
							rem="null";
						}
						
						el_val.push(rem);
					}
					else
					{
						//alert("Please Enter Leave Type of  "+id_is +"   inputs");
						error_list.push(id_is);

					}

				}
				catch(sss)
				{
					//alert(sss);
				}

			}

		}
		else
		{
			//alert("unchecked entry");
			var id_is=document.Leave_cutoff_details_Frm.MY_checkbox[i].id;
			//alert("un ckeched id"+id_is+"                   status "+id_is.disabled);
//			if(id_is.disabled=true)
//			{
//				alert("this id was disabled  "+id_is);
//			}
//			else if(id_is.disabled=false)
//			{
//				alert("this id not  disabled  "+id_is);
//			}
			id_is="'"+id_is+"'";
			unchecked_entry.push(id_is);
		}

	}
}
catch(aa)
{
	alert(aa);
}

	var ln=error_list.length;
	var err=error_list.join();
	if(ln!=0)
	{
		alert("Please Enter Leave Type of "+err +"   inputs")	;
	}
	else
	{

		var others=mypass.join();
		var els=el_val.join();
		//alert("my inputs was        "+ others+"        el  "+els);
		//start]
		
		
			var txtEmployeeid;
			txtEmployeeid=document.Leave_cutoff_details_Frm.txtEmployeeid.value;
			var cod=document.Leave_cutoff_details_Frm.cod.value;
			var off_id=document.Leave_cutoff_details_Frm.txtOffId.value;


			url="../../../../Leave_cutoff_details_serv_new?command=adddata&txtEmployeeid="+txtEmployeeid+"&cod="+cod+"&off_id="+off_id+"&el_val="+els+"&others="+others+"&unchecked_entry="+unchecked_entry;
	//  alert(url);
			var reqq=getTransport();
			reqq.open("GET",url,true); 
			seq = 0;
			reqq.onreadystatechange=function()
			{
				if(reqq.readyState==4)
				{ 
					
					try{
						if(reqq.status==200)
						{   
							response=reqq.responseXML.getElementsByTagName("response")[0];

							var cmd=response.getElementsByTagName("command")[0].firstChild.nodeValue;
							var flg=response.getElementsByTagName("status")[0].firstChild.nodeValue;
							if(flg=="success")
							{
								//alert("my flag"+flg);
								if(cmd=="adddata")
								{
									
									alert(" Record Inserted Successfully");
									location.reload(true);
									
//									
								}
							}
							else
							{
								alert("Insertion Failure");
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

		
		
		//end
		
		
	}

}

var validate_me=function()
{
	//alert ("under validation by id "+this.id);
	
	
	var txtEmployeeid;
	txtEmployeeid=document.Leave_cutoff_details_Frm.txtEmployeeid.value;
	var cod=document.Leave_cutoff_details_Frm.cod.value;
	var off_id=document.Leave_cutoff_details_Frm.txtOffId.value;

var idss=this.id;
var rema=document.getElementById("remark"+idss).value;
var upt="";
var ove="";

var values="";
if(idss=="EL")
{
	upt=document.getElementById("balUp"+idss).value;
	ove=document.getElementById("balOver"+idss).value;
if(ove=="")
{
	ove=0;
}
	values=upt+"-"+ove;
			//"&el_val="+els+"&others="+others+"&unchecked_entry="+unchecked_entry;
	//alert(url);
}else
{
	values=document.getElementById("avail"+idss).value;
}
url="../../../../Leave_cutoff_details_serv_new?command=validation_process&txtEmployeeid="+txtEmployeeid+"&cod="+cod+"&off_id="+off_id+"&type="
+idss+"&rema=	"+rema+"&values="+values;
//alert(url);
	var reqq=getTransport();
	reqq.open("GET",url,true); 
	seq = 0;
	reqq.onreadystatechange=function()
	{
		if(reqq.readyState==4)
		{ 
			
			try{
				if(reqq.status==200)
				{   
					response=reqq.responseXML.getElementsByTagName("response")[0];

					var cmd=response.getElementsByTagName("command")[0].firstChild.nodeValue;
					var flg=response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if(flg=="success")
					{
						//alert("my flag"+flg);
						if(cmd=="validation_process")
						{
							
							alert("Record Validated Successfully");
							//location.reload(true);
							getLeaveType_vali();
							
//							
						}
					}
					else
					{
						alert("Record Validated Failure");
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

};

