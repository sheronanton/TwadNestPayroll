var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
function getTransport(){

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

function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("pro_year").value=year;
	 loadMonth();
	 
}

function loadMonth()
{
	
	var sales_year=document.func_as_pay_ele_form.pro_year.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>=0;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}



function loadMonth_new()
{
	//alert("fads")
	var sales_year=document.func_as_pay_ele_form.pro_year.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
   //alert(month)
  //  for(i=month-1;i>=0;i--)
   i=month-1;
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}



/*function loadMonthda()
{
	
	var sales_year=document.func_as_pay_ele_form.pro_year.value;
	var length=sales_year.length;
//	alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	var bbdate=document.getElementById("bpno").value;
//	alert(bbdate);
	var dates=new Array();
	dates=bbdate.split('/');
	year=dates[2];
	month=dates[1];
	month=parseInt(month);
    var dt=new Date();
//    alert(dt);
    var year1=dt.getFullYear();
    var month1=dt.getMonth();
//    alert(month1);
    month1=month1+1;
//    alert(month1);
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
    
//    if(sales_year!=year){
//    	       month=12;
//    	    
//    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
	  
       sales_month.removeChild(child[c]);
      
   }
  // alert(year)
   //alert(year1)
   
//    for(i=month;i>=0;i--)
//    {
//   alert(month);
   if(parseInt(year)==parseInt(year1))
   {
	   
	   
	   
	   if((month+1)==month1)
       {
       var opt =document.createElement("option"); 
       var text=document.createTextNode(monthNames[month]);
       
       opt.setAttribute("value",month+1);
       opt.appendChild(text);
       sales_month.appendChild(opt);
       }
	   
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month-1]);
        
        opt.setAttribute("value",month);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        
//        alert(month1);
//        alert(month);
        
   }
       
//    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}*/

function take_year()
{
	var yr=document.getElementById('pro_year').value;
	 var dt=new Date();
	 var year=dt.getFullYear();
	 if(yr=="")
	 {
		 alert("Please Enter Year");
		 document.getElementById('pro_year').focus();
		 document.getElementById('smonth').selectedIndex=0;
		 return false;

	 }
	 else if((yr<1960) || (yr>year))
	 {
		 alert("Please Enter Valid year");
		 document.getElementById('pro_year').value="";
		 document.getElementById('smonth').selectedIndex=0;
		 return false;
	 }
	 getStatusId1();
}	


function isNumberKey(evt)
{
	var charCode = (evt.which) ? evt.which : event.keyCode
			if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
			{                
				return true;
			}
			else
			{
				alert("Enter Only Numbers");
				return false;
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


function getsuplementTYPE(){
	var type=document.getElementById("pay_bill_type").value;

	if(type=="SUP"){
		
//		document.getElementById("supp").style.display='';
		document.getElementById("supp_type").selectedIndex=0;
	}
	else{
//		document.getElementById("supp").style.display='none';
		document.getElementById("supp_type").selectedIndex=0;
		
	}
	document.getElementById('proc_des').value="";
	document.getElementById('pro_id').value="";
	document.getElementById("supp_type").selectedIndex=0;
	document.getElementById("cmdsubmit").disabled=false;
	try{
		document.getElementById('stat').value="";
		document.getElementById('pro_ent_date').value="";
	}
	catch(e){
		
	}
	//Load_Name();
}


//
function Load_SubType(){
	
	try
	{
		document.getElementById('smonth').length = 1;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
		var pro_year=document.func_as_pay_ele_form.pro_year.value;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		
		if((unit_id!="") && (cmbOffice_code!="") && (pro_year!="")&& (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Details?command=SubType&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&pay_bill_Group_id="+pay_bill_Group_id;
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("month").length;
							if(len==0)
							{
								alert("No Entry Found !");
								return false;

							}
							else
							{
								//document.getElementById('txtPayEleSub').length = 1;
								for ( var i =0; i <len; i++) {
									var INSTN_ID = response.getElementsByTagName("month")[i].firstChild.nodeValue;
									//alert("INSTN_ID  "+INSTN_ID);
									//var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
									var opt = document.createElement("option");
									opt.setAttribute('value',INSTN_ID);

									opt.innerHTML =monthNames[parseInt(INSTN_ID)-1];
									document.forms["func_as_pay_ele_form"].elements["smonth"].appendChild(opt);
								}
							}
						}
					}
					return true;
				}
			};   
			req.send(null);
		}
		
	}
	catch(E)
	{
		alert(E);
		//return false;
	}
	clear_data();
}
//
//




function load_year(){
	try{
		document.getElementById('pro_year').length = 1;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
		document.getElementById("supp_type").selectedIndex=0;
		if((unit_id!="") && (cmbOffice_code!="") && (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Details?command=load_year&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pay_bill_Group_id="+pay_bill_Group_id;
			
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{  
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("PAY_PROCESS_YEAR").length;
							//document.getElementById('pay_element_id').length = 1;
							if(len==0)
								{
								alert("No Entry Found !");
								clear_data();
								return false;

							}
							else
							{
							for ( var i =0; i <len; i++) {
								var PAY_PROCESS_YEAR = response.getElementsByTagName("PAY_PROCESS_YEAR")[i].firstChild.nodeValue;
								
								var opt = document.createElement("option");
								opt.setAttribute('value',PAY_PROCESS_YEAR);
								opt.innerHTML =PAY_PROCESS_YEAR;
								document.forms["func_as_pay_ele_form"].elements["pro_year"].appendChild(opt);
							}
							clear_data();
							}
						}
					}
				}
			};   
			req.send(null);
		}
		return true;
	}
	catch(E)
	{
		return false;
	}

}
function clear_data(){

	document.getElementById("smonth").selectedIndex=0;

	document.getElementById("pay_bill_type").selectedIndex=0;
	
	clear_next();

}
function clear_next(){
	document.getElementById("pay_bill_type").selectedIndex=0;
	document.getElementById("supp_type").value="";
	clear_nexts();
}
function clear_nexts(){
	document.getElementById('proc_des').value="";
	document.getElementById('pro_id').value="";
	document.getElementById("supp_type").selectedIndex=0;
	document.getElementById("cmdsubmit").disabled=false;
	try{
		document.getElementById('stat').value="";
		document.getElementById('pro_ent_date').value="";
	}
	catch(e){
		
	}
}
function call1(command) {
	

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var func_name, pay_element_id,busi_1,busi_2,busi_3;
	var url = "";
	if (command == "Add") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
            var pay_bill_type=document.getElementById("pay_bill_type").value;
            var supp_type=document.getElementById("supp_type").value;
            document.getElementById('pop1').style.display='block';
            if(supp_type=="")
            	supp_type=0;
			
		url = "../../../../Pay_Bill_Process_Details?command=Add&pro_year="
			+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
		
	    xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}


	} else if (command == "Update") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Bill_Process_Details?command=Update&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}


	} 
	else if (command == "Delete") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			
			url = "../../../../Pay_Bill_Process_Details?command=Delete&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&supp_type="+supp_type;
			 

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}
	}

	else if (command == "get") {
		url = "../../../../Pay_Bill_Process_Details?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Bill_Process_Details?command=validate&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			
			
		}

	} 

}
function newResponse(req){
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			
//			alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              	if(command=="processid"){
	              		
	              		var bill_type_id=document.getElementById("supp_type").value;
//	              		alert(bill_type_id);
	              		if(parseInt(bill_type_id)==parseInt(2) ||  parseInt(bill_type_id)==parseInt(1) || parseInt(bill_type_id)==parseInt(3) )
	              		{

		              		
	              		     
		              		var pro=document.getElementById("details");
		              		
		              	
		                 pro.innerHTML="";
		              		
		              		var count=baseresponse.getElementsByTagName("count");
		              		for(var i=0;i<count.length;i++)
		              		{
		              		var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
		              		var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
		            		
		            		var row=document.createElement("tr");
		            		
		            		var td=document.createElement("td");
		            		td.innerHTML=parseInt(i)+1;
		            		td.setAttribute("align", "center");
		            		row.appendChild(td);
		            		
		            		var td=document.createElement("td");
		            		td.innerHTML=PAY_PROCESS_ID + " - " +PAY_PROCESS_DESC;
//		            		td.setAttribute("align", "center");
		            		row.appendChild(td);
		            		pro.appendChild(row);
		              		}
		                    
		                    
		              	
	              		}
	              		else
	              		{
	              		var pro=document.getElementById("pro_id");
	              		
	              	
	                  var child=pro.childNodes;
	                  for(var c=child.length-1;c>0;c--)
	                  {
	                	  pro.removeChild(child[c]);
	                  }
	              		
	              		var count=baseresponse.getElementsByTagName("count");
	              		for(var i=0;i<count.length;i++)
	              		{
	              		var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	              		var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	            		
	            		var opt =document.createElement("option"); 
	                    var text=document.createTextNode(PAY_PROCESS_DESC);
	                    opt.setAttribute("value",PAY_PROCESS_ID);
	                    opt.appendChild(text);
	                    pro.appendChild(opt);  
	              		}
	                    
	                    document.getElementById("proc_des").value=PAY_PROCESS_DESC;
	                    document.getElementById("pro_id").value=PAY_PROCESS_ID;
	                    document.getElementById("cmdsubmit").disabled=true;
	              		document.getElementById("supp_type").selectedIndex=0;
	              		}
	              	}
	              	else if(command=="getstatusid"){
	              		loadstatus1(baseresponse);
	              	}
	              	else if(command=="Update"){
	            		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            		if(flag=='success')
	            	    {	
	              		alert("Updated Successfully ");
	              		clear1();
	            	    }
	              	}
		}
	}
}
function getStatusId1(){

	 if(document.getElementById("unit_id").value=="" || 	document.getElementById("unit_id").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbOffice_code").length==0){
			alert("Enter Accounting Office Code ");
			return false;
		}
		 else if(document.getElementById("pay_bill_Group_id").value=="" || 	document.getElementById("pay_bill_Group_id").length==0){
				alert("select Paybill group id");
				return false;
			}
		 else if(document.getElementById("pro_year").value=="" || 	document.getElementById("pro_year").length==0){
				alert("Enter the Year ");
				return false;
			}
		 else{		
	var cmbAcc_UnitCode=document.getElementById("unit_id").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_bill_Group_id").value;
	var syear=document.getElementById("pro_year").value;
	var smonth=document.getElementById("smonth").value;
	var bill_type=document.getElementById("pay_bill_type").value;
	var supp_type=document.getElementById("supp_type").value;
	var ssmonth=smonth;
	smonth=parseInt(smonth);
	syear=parseInt(syear);
	smonth=parseInt(smonth);
	if(smonth==1){
		smonth=13;
		syear=syear-1;
	}
	smonth=smonth-1;
	var url="../../../../Pay_Bill_Process_Status_Updation_sup?command=getstatusidnew&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id+"&bill_type="+bill_type+"&supp_type="+supp_type+"&ssmonth="+ssmonth;
//alert(url);
	var req=getxmlhttpObject();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        newResponse(req);
	    };
	    req.send(null);
		 }
}

function loadstatus1(baseresponse){

	
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
			
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
           
           if(PAY_PROCESS_ID!=7){
        	   alert("Please Freeze Previous month Regular Bill Process ID Status");
        	   document.getElementById("smonth").selectedIndex=0;
        	   clear_next();
           }
    }
	else{
		var data=baseresponse.getElementsByTagName("data")[0].firstChild.nodeValue;
		//alert("Data :"+data);
		if(data=="no")
		{
		alert("Please Create Previous Month Regular Bill Process ID");
		document.getElementById("smonth").selectedIndex=0;
		}
 	   clear_next();
	}
	clear_next();
	var pay_subgroup_id=document.getElementById("pro_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[1]);
	
}
function getdetails(){

	try{
		//document.getElementById('pay_element_id').length = 1;
		var smonth=document.func_as_pay_ele_form.smonth.value;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
		var pro_year=document.func_as_pay_ele_form.pro_year.value;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		var process_type=document.getElementById("pay_bill_type").value;
		var process=document.getElementById("pro_id").value;
		if((unit_id!="") && (cmbOffice_code!="") && (pro_year!="")&& (smonth!="")&& (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Details?command=getdetails&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id+"&process_type="+process_type+"&process="+process;
			
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{  
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(res=="success")
						{					
							var len = response.getElementsByTagName("PAY_PROCESS_ID").length;
							//document.getElementById('pay_element_id').length = 1;
							if(len==0)
								{
								//alert("No Entry Found !");
								document.getElementById("cmdsubmit").disabled=false;
								document.getElementById("supp_type").value="";
								document.getElementById('proc_des').value="";
								document.getElementById('pro_id').value="";
								document.getElementById("supp_type").selectedIndex=0;
								try{
									document.getElementById('stat').value="";
									document.getElementById('pro_ent_date').value="";
								}
								catch(e){
									
								}
					
								return false;

							}
							else
							{
								
							
							var dess=response.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
							if(dess=="null" || dess=="")
								{
								document.getElementById('proc_des').value="";
								}else
									{
									document.getElementById('proc_des').value=dess;
									}
							//document.getElementById('proc_des').value =  response.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
							try
							{
							document.getElementById('stat').value =  response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_DESC")[0].firstChild.nodeValue;
							}
							catch(err)
							{
							}
							
							
							document.getElementById("pay_bill_type").value=response.getElementsByTagName("BILL_TYPE_ID")[0].firstChild.nodeValue;
							document.getElementById("supp_type").value=response.getElementsByTagName("SUPPLEMENT_TYPE_ID")[0].firstChild.nodeValue;
							if(document.getElementById("pay_bill_type").value=="SUP"){
//								document.getElementById("supp").style.display='';
								
							}
							else{
//								document.getElementById("supp").style.display='none';
								document.getElementById("supp_type").selectedIndex=0;
								
							}
							
							try{
								document.getElementById('pro_ent_date').value =  response.getElementsByTagName("PAY_PROCESS_STATUS_DATE")[0].firstChild.nodeValue;
							}
							catch(e){
								document.getElementById("cmdsubmit").disabled=true;
							}
							}
						}
					}
				}
			};   
			req.send(null);
		}
		return true;
	}
	catch(E)
	{
		return false;
	}

}
function Load_Name(){
	try{
		//document.getElementById('pay_element_id').length = 1;
		var smonth=document.func_as_pay_ele_form.smonth.value;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
		var pro_year=document.func_as_pay_ele_form.pro_year.value;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		var process_type=document.getElementById("pay_bill_type").value;
		if((unit_id!="") && (cmbOffice_code!="") && (pro_year!="")&& (smonth!="")&& (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Details?command=Load_Name&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id+"&process_type="+process_type;
			
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{  
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(res=="success")
						{					
							var len = response.getElementsByTagName("PAY_PROCESS_ID").length;
							//document.getElementById('pay_element_id').length = 1;
							if(len==0)
								{
								//alert("No Entry Found !");
								document.getElementById("cmdsubmit").disabled=false;
								document.getElementById("supp_type").value="";
								document.getElementById('proc_des').value="";
								document.getElementById('pro_id').value="";
								document.getElementById("supp_type").selectedIndex=0;
								try{
									document.getElementById('stat').value="";
									document.getElementById('pro_ent_date').value="";
								}
								catch(e){
									
								}
					
								return false;

							}
							else
							{
								var san_emp=document.getElementById("pro_id");
							    var child=san_emp.childNodes;
							    for(var c=child.length-1;c>0;c--)
							    {
							    	san_emp.removeChild(child[c]);
							    }
							    var count=response.getElementsByTagName("count");
						         var itemcombo=document.getElementById("pro_id");
						         for(var i=0;i<count.length;i++)
						         {
						        	 
						            var sub_id=response.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
						            var sub_desc=response.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
						            var opt =document.createElement("option"); 
						            var text=document.createTextNode(sub_desc);
						            opt.setAttribute("value",sub_id);
						            opt.appendChild(text);
						            itemcombo.appendChild(opt);  
						         }
							
							var dess=response.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
							if(dess=="null" || dess=="")
								{
								document.getElementById('proc_des').value="";
								}else
									{
									document.getElementById('proc_des').value=dess;
									}
							//document.getElementById('proc_des').value =  response.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
							try
							{
							document.getElementById('stat').value =  response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_DESC")[0].firstChild.nodeValue;
							}
							catch(err)
							{
							}
							
							
							document.getElementById("pay_bill_type").value=response.getElementsByTagName("BILL_TYPE_ID")[0].firstChild.nodeValue;
							document.getElementById("supp_type").value=response.getElementsByTagName("SUPPLEMENT_TYPE_ID")[0].firstChild.nodeValue;
							if(document.getElementById("pay_bill_type").value=="SUP"){
//								document.getElementById("supp").style.display='';
								document.getElementById("cmdsubmit").disabled=false;
								document.getElementById("supp_type").value="";
								document.getElementById('proc_des').value="";
								document.getElementById('pro_id').value="";
								document.getElementById("supp_type").selectedIndex=0;
								try{
									document.getElementById('stat').value="";
									document.getElementById('pro_ent_date').value="";
								}
								catch(e){
									
								}
							}
							else{
//								document.getElementById("supp").style.display='none';
								document.getElementById("supp_type").selectedIndex=0;
								document.getElementById("pro_id").selectedIndex=1;
							}
							
							try{
								document.getElementById('pro_ent_date').value =  response.getElementsByTagName("PAY_PROCESS_STATUS_DATE")[0].firstChild.nodeValue;
							}
							catch(e){
								document.getElementById("cmdsubmit").disabled=true;
							}
							var processflow=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
							
							if(processflow=="FR")
							{
								alert("Record Already Validated ");
								if(document.getElementById("formstat").value=="Update")
								{
								document.getElementById("cmdsubmit").disabled=true;
								document.getElementById("delete1").disabled=true;
								document.getElementById("validate").disabled=true;
								}			
								
							}
							
							
							
							
							}
						}
					}
				}
			};   
			req.send(null);
		}
		return true;
	}
	catch(E)
	{
		return false;
	}
}

function paybillprocess(proid)
{
	document.getElementById('pop1').style.display='none';
	document.getElementById('pop2').style.display='block';
		//alert("Come here");
	var smonth=document.func_as_pay_ele_form.smonth.value;
	var unit_code=document.func_as_pay_ele_form.unit_id.value;
	var acc_off_id=document.func_as_pay_ele_form.cmbOffice_code.value;
	var syear=document.func_as_pay_ele_form.pro_year.value;
	var pay_group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;	
	var pay_process_id=proid;


		
		var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation?command=PayBill_Process&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
//				alert(url);
				  var req=getTransport();
				  //alert(req);
				     req.open("POST",url,true);   
				     req.onreadystatechange=function()
				     {
				    
				   	  if(req.readyState==4)
				   	     { 
				   	         if(req.status==200)
				   	         {
			   	        	 //alert("Pay Bill Processing Calculation Succeeded");
			   	        	self.location='Pay_Bill_Process_Details_resultpage.jsp';
						    
			   	        	
			   	        	
			   	        	 
			   	         }
			   	     }
			     };
				     req.send(null);
		 
	
}
function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			document.getElementById('pop1').style.display='none';
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "get") {
				if (flag == 'success') {

					changepagesize();
					changepage();

				} else {
					clear1();

					alert("Failure in loading values");
				}

			}
			else if (command == "loadname") {
				if (flag == 'success') {
					//alert("loadingvalue called");

					var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;

					//alert("responce office name is  :"+office_n);
					document.getElementById("func_name").value = office_n;

				} 

			}else if (command == "Add") {
				if (flag == 'success') {
					//document.write("<html><body><table><tr class='tdH'><td height='20px'></td></tr><tr><td> Successfully Created Regular Bill Process Id. Please Go to Paybill Processing <input type='button' onclick='javascript:self.location('Hrm_Pay_Bill_Processing_JSP.jsp')'></input></td></tr></table></body></html>  ");
					//alert("Added Successfully");
					//clear1();
					var desc=document.getElementById("proc_des").value;
					var processid = response.getElementsByTagName("processid")[0].firstChild.nodeValue;
					//alert(processid);
					var supp_type=document.getElementById("pay_bill_type").value;
//					alert(supp_type);
					if(supp_type=="REG")
					{
						
					paybillprocess(processid);
					}
					else
					{
						var str = (document.getElementById('pay_bill_type').options[document.getElementById('pay_bill_type').selectedIndex].text);
						
						document.write("<html><head><link href='../../../../css/Sample3.css' rel='stylesheet' media='screen'/></head><body><table border='1' align='center' whidh='90%'><tr class='tdH'><td height='30px'></td></tr><tr><td height='30px'> Successfully Created "+str+"supplement process id ( "+processid+" - "+desc+" )</td></tr><tr class='tdH'  align='center'><td height='30px'><input type='button'  value='Exit' onclick='javascript:self.close()'></input></td></tr></table></body></html>  ");
					}
					
					

				} 

				else{
					var data = response.getElementsByTagName("data")[0].firstChild.nodeValue;
					if(data="exist")
					{
						
						alert("PyaBill process ID already Created for this Month");
						//document.write("<html><script type='javascript'>alert('come here');  </script><body><table barder='1' width='80%' align='center'><tr class='tdH'><td height='20px'></td></tr><tr><td> Successfully Created Regular Bill Process Id. Please Go to Paybill Processing <input type='button' onclick='gotothispage()' value='Click Here'></input></td></tr></table></body></html>  ");
					}
					else
					alert("paybillProcess error");
					//clear1();
				}

			} else if (command == "Update") {
				if (flag == 'success') {
					//changepage();
					alert("Update Successfully");
					
					clear1();

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					//changepage();

					
					alert("Deleted Successfully");
					clear1();
					

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					


					alert("validated Successfully");

					clear1();
					

				} else {
					alert("Validation Failure");
				}

			} else if (command == "print") {

				if (flag == 'success') {

					alert("Report  Successfully Generated");

				} else {
					alert("Sorry! Report Generation Failure ");
				}

			}

		}
	}

}
function clear1() {

	location.reload(true);	

}

function check_null()
{
	var ret=true;
	if(document.func_as_pay_ele_form.pro_year.value=="")
	{
		alert("Enter Process Year!");
		ret=false;
	}
	else if(document.func_as_pay_ele_form.smonth.selectedIndex==0)
	{
		alert("Choose Process Month !");
		ret=false;
	}
	
	else if(document.func_as_pay_ele_form.off_id.value=="")
	{
		alert("Enter Office ID!");
		ret=false;
	}
	
	else if(document.func_as_pay_ele_form.proc_des.value=="")
	{
		alert("Enter Pay Process Description");
		ret=false;
	}
	
		else
			ret=true;
	
	
	return ret;


}


function call(command) {
	

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var func_name, pay_element_id,busi_1,busi_2,busi_3;
	var url = "";
	if (command == "Add") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
            var pay_bill_type=document.getElementById("pay_bill_type").value;
            var supp_type=document.getElementById("supp_type").value;
            document.getElementById('pop1').style.display='block';
            if(supp_type=="")
            	supp_type=0;
			
		url = "../../../../Pay_Bill_Process_Details?command=Add&pro_year="
			+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
		
	    xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}


	} else if (command == "Update") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Bill_Process_Details?command=Update&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}


	} 
	else if (command == "Delete") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			
			url = "../../../../Pay_Bill_Process_Details?command=Delete&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&supp_type="+supp_type;
			 

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}
	}

	else if (command == "get") {
		url = "../../../../Pay_Bill_Process_Details?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		var chk=check_null();
		if(chk==true)
		{
			
			var pro_year=document.func_as_pay_ele_form.pro_year.value;
			var smonth=document.func_as_pay_ele_form.smonth.value;		
			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
			var proc_des=document.func_as_pay_ele_form.proc_des.value;
			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
			var unit_id=document.func_as_pay_ele_form.unit_id.value;
			var off_id=document.func_as_pay_ele_form.off_id.value;
			var pro_id=document.func_as_pay_ele_form.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Bill_Process_Details?command=validate&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			
			
		}

	} 

}
