var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var payLevelId = new Array();
var payLevelMin = new Array();
var payLevelMax = new Array();
var gradePay = new Array();
var payBand = new Array();
var postGroup=new Array();
function getxmlhttpObject(){
 var req = false;
 try {
       req= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) {
       try {
            req = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) {
            req = false;
       }
 }
 if (!req && typeof XMLHttpRequest != 'undefined') {
       req = new XMLHttpRequest();
 }   
 return req;
} 

function callServer(command){
	var payLevelId=document.getElementById("pay_level_id").value;
	var payLevelMin=document.getElementById("pay_level_min").value;
	var payLevelMax=document.getElementById("pay_level_max").value;
	var exGradePay=document.getElementById("Ex_grade_pay").value;
	var payBand=document.getElementById("pay_band").value;
	var postGroup=document.getElementById("post_group").value;
	var url = "";
	if(command=="Add"){
		var val=nullCheck();		
			if(val ==true){
						 url = "../../../../Hrm_Pay_Levels_7th?command=Add&payLevelId="+payLevelId+"&payLevelMin="+payLevelMin+"&payLevelMax="+payLevelMax+"&exGradePay="+exGradePay+"&payBand="+payBand+"&postGroup="+postGroup;		
					   var req=getxmlhttpObject();
					   req.open("GET",url,true);
					   req.onreadystatechange=function(){
					        processResponse(req);
					   };
					   req.send(null);
		      }
		}
	 else if(command=="Update"){
		var val=nullCheck();		
			if(val ==true){
						 url = "../../../../Hrm_Pay_Levels_7th?command=Update&payLevelId="+payLevelId+"&payLevelMin="+payLevelMin+"&payLevelMax="+payLevelMax+"&exGradePay="+exGradePay+"&payBand="+payBand+"&postGroup="+postGroup;		
						 var req=getxmlhttpObject();
					   req.open("GET",url,true);
					   req.onreadystatechange=function(){
					        processResponse(req);
					   };
					   req.send(null);
		      }
	}
	 else if(command =="Validate"){

			var val=nullCheck();		
				if(val ==true){
							 url = "../../../../Hrm_Pay_Levels_7th?command=Validate&payLevelId="+payLevelId+"&payLevelMin="+payLevelMin+"&payLevelMax="+payLevelMax+"&exGradePay="+exGradePay+"&payBand="+payBand+"&postGroup="+postGroup;		
							 var req=getxmlhttpObject();
						   req.open("GET",url,true);
						   req.onreadystatechange=function(){
						        processResponse(req);
						   };
						   req.send(null);
			      }
		
	 }
	 else if(command=="Delete"){
			var val=nullCheck();		
				if(val ==true){
							 url = "../../../../Hrm_Pay_Levels_7th?command=Delete&payLevelId="+payLevelId;		
						   var req=getxmlhttpObject();
						   req.open("GET",url,true);
						   req.onreadystatechange=function(){
						        processResponse(req);
						   };
						   req.send(null);
			      }			
		}
}

function processResponse(req){
	if(req.readyState==4){
		if(req.status==200){		
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	            
	              if(command=="Add"){
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	               alert("Record Added Successfully");
	            	               getPayLevelDet();
	            	               clearall();
	            	    }else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }     
	              if(command=="Update"){
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	               alert("Record Updated Successfully");
	            	               getPayLevelDet();
	            	               clearall();
	            	    }
	            	    else{
	            	    	alert("process failure");
	            	    }
	              }     
	              if(command=="Validate"){
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	               alert("Record Validated Successfully");
	            	               getPayLevelDet();
	            	               clearall();
	            	    }
	            	    else{
	            	    	alert("process failure");
	            	    }
	              }     
	              if(command=="Delete"){
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	               alert("Record Delete Successfully");
	            	               getPayLevelDet();
	            	               clearall();
	            	    }
	            	    else{
	            	    	alert("process failure");
	            	    }
	              }     
		}
	}
}
function getPayLevelDet(){
	 url = "../../../../Hrm_Pay_Levels_7th?command=getPayLevelDet";
	 var req=getxmlhttpObject();
	   req.open("GET",url,true);
	   req.onreadystatechange=function(){
	        processRes(req);
	   };
	   req.send(null);	
}
function processRes(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			baseresponse = req.responseXML.getElementsByTagName("response")[0];
			command = baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
			changepagesize();
			changepage();
		}
	}
}
function changepagesize() {
	try {
		document.getElementById("grid").innerHTML = "";
	} catch (e) {
		document.getElementById("grid").innerTEXT = "";
	}

	pagesize = document.getElementById("cmbpagination").value;

	var len = baseresponse.getElementsByTagName("count").length;

	var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");

		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	changepage();
}
function changepage() {
	var tlist = document.getElementById("grid");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = baseresponse.getElementsByTagName("count").length;
	if (len != 0) {
		if (baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue == "success"){
			var pageno = document.getElementById("cmbpage").value;
			var ul = 0, ll = 0;
			ul = pageno * pagesize;
			ll = ul - pagesize;

			for ( var i = ll; i < ul; i++) {
		
				var PAY_LEVEL_ID = baseresponse
						.getElementsByTagName("PAY_LEVEL_ID")[i].firstChild.nodeValue;
				var PAY_LEVEL_MINIMUM = baseresponse
				        .getElementsByTagName("PAY_LEVEL_MINIMUM")[i].firstChild.nodeValue;
				var PAY_LEVEL_MAXIMUM = baseresponse
						.getElementsByTagName("PAY_LEVEL_MAXIMUM")[i].firstChild.nodeValue;
				var GRADE_PAY = baseresponse
						.getElementsByTagName("GRADE_PAY")[i].firstChild.nodeValue;
				var PAY_BAND_ID = baseresponse
						.getElementsByTagName("PAY_BAND_ID")[i].firstChild.nodeValue;
				var pay_deatils = baseresponse
				        .getElementsByTagName("pay_deatils")[i].firstChild.nodeValue;
				var PAY_GROUP = baseresponse
				        .getElementsByTagName("PAY_GROUP")[i].firstChild.nodeValue;
				var PROCESS_FLOW_ID = baseresponse
		        .getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
				
				if(PAY_GROUP==null || PAY_GROUP=="null"){
					PAY_GROUP="";
				}
				
		
				payLevelId[i] = PAY_LEVEL_ID;
				payLevelMin[i] = PAY_LEVEL_MINIMUM;
				payLevelMax[i] = PAY_LEVEL_MAXIMUM;
				gradePay[i] = GRADE_PAY;
				payBand[i] = PAY_BAND_ID;
				postGroup[i]=PAY_GROUP;
		
				var tr = document.createElement("TR");
				var td = document.createElement("TD");
				tr.id = seq;
				var anc = document.createElement("A");
				
				if (PROCESS_FLOW_ID == "FR"){
			         var am = document.createTextNode("Validated");
			         td.appendChild(am);
			         td.style.color ='green';
					 td.align='center';
			         tr.appendChild(td);
			     }
				 else {
					var url = "javascript:loadvalue('" + i + "')";
					anc.href = url;
					var edit = document.createTextNode("EDIT");
					anc.appendChild(edit);
					td.appendChild(anc);
					tr.appendChild(td);
				 }
		
				var td = document.createElement("td");
				PAY_LEVEL_ID = document.createTextNode(PAY_LEVEL_ID);
				td.appendChild(PAY_LEVEL_ID);
				td.setAttribute("align", "center");
				tr.appendChild(td);
		
				var td = document.createElement("td");
				PAY_LEVEL_MINIMUM = document.createTextNode(PAY_LEVEL_MINIMUM);
				td.appendChild(PAY_LEVEL_MINIMUM);
				td.setAttribute("align", "right");
				tr.appendChild(td);
		
				var td = document.createElement("td");
				PAY_LEVEL_MAXIMUM = document.createTextNode(PAY_LEVEL_MAXIMUM);
				td.appendChild(PAY_LEVEL_MAXIMUM);
				td.setAttribute("align", "right");
				tr.appendChild(td);
		
				var td = document.createElement("td");
				GRADE_PAY = document.createTextNode(GRADE_PAY);
				td.appendChild(GRADE_PAY);
				td.setAttribute("align", "right");
				tr.appendChild(td);
		
				var td = document.createElement("td");
				PAY_BAND_ID = document.createTextNode(PAY_BAND_ID+"-"+pay_deatils);
				td.appendChild(PAY_BAND_ID);
				td.setAttribute("align", "center");
				tr.appendChild(td);
		
				var td = document.createElement("td");
				PAY_GROUP = document.createTextNode(PAY_GROUP);
				td.appendChild(PAY_GROUP);
				td.setAttribute("align", "center");
				tr.appendChild(td);
		
				tlist.appendChild(tr);

			}

		}
	} else {

		var iframe = document.getElementById("grid");
		iframe.focus();
		if (navigator.appName.indexOf('Microsoft') != -1)
			iframe.innerHTML = "<tr><td align=center colspan=7><b>There is No Data to Display</b></td></tr>";
		else
			iframe.innerText = "There is No Date to Display";
		    iframe.innerHTML = "<tr><td align=center colspan=7><b><font color=red>There is No Data to Display</font></b></td></tr>";
	}
}
function loadvalue(i){
	document.getElementById("pay_level_id").value = payLevelId[i];
	document.getElementById("pay_level_min").value = payLevelMin[i];
	document.getElementById("pay_level_max").value = payLevelMax[i];
	document.getElementById("Ex_grade_pay").value = gradePay[i];
	document.getElementById("pay_band").value = payBand[i];
	document.getElementById("post_group").value = postGroup[i];
	document.getElementById("CmdAdd").style.display="none";
	document.getElementById("CmdUpd").style.display="";
	document.getElementById("CmdVal").style.display="";
    document.getElementById("CmdDel").style.display="";
    document.getElementById("pay_level_id").readOnly=true;
}
function nullCheck(){
	if(document.getElementById("pay_level_id").value=="" || document.getElementById("pay_level_id").value==0 || document.getElementById("pay_level_id").value==null){
		alert("Please Enter Pay Level Id");
		document.getElementById("pay_level_id").focus();
		return false;
	}
	else if(document.getElementById("pay_level_min").value=="" || document.getElementById("pay_level_min").value==0 || document.getElementById("pay_level_min").value==null){
		alert("Please Enter Pay Level Mininum");
		document.getElementById("pay_level_min").focus();
		return false;
	}
	else if(document.getElementById("pay_level_max").value=="" || document.getElementById("pay_level_max").value==0 || document.getElementById("pay_level_max").value==null){
		alert("Please Enter Pay Level Maximun");
		document.getElementById("pay_level_max").focus();
		return false;
	}
	else if(document.getElementById("Ex_grade_pay").value=="" || document.getElementById("Ex_grade_pay").value==0 || document.getElementById("Ex_grade_pay").value==null){
		alert("Please Enter Ex-Grede Pay");
		document.getElementById("Ex_grade_pay").focus();
		return false;
	}
	else if (document.getElementById("pay_band").selectedIndex == 0) {
		alert("Please Choose Pay Band details");
		document.getElementById('pay_band').focus();
		return false;
	}
	else if (document.getElementById("post_group").selectedIndex == 0) {
		alert("Please Choose Post Group details");
		document.getElementById('post_group').focus();
		return false;
	}
	var end=parseInt(document.getElementById("pay_level_max").value);
    var start=parseInt(document.getElementById("pay_level_min").value);
    if(start>end){ 
              alert("Pay Level Maximum should be higher than Pay Level Minimum");
              document.getElementById("pay_level_max").focus();
              return false;
         }
	return true;
}

function clearall(){
	document.getElementById("pay_level_id").value="";
	document.getElementById("pay_level_min").value="";
    document.getElementById("pay_level_max").value="";
    document.getElementById("Ex_grade_pay").value="";
    document.getElementById("pay_band").selectedIndex="0";
    document.getElementById("post_group").selectedIndex="0";
}
