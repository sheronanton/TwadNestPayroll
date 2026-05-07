var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");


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
   //for(i=month-1;i>=0;i--) for upto current month 
   // for(i=month-1;i>month-7;i--) upto last 6 months
   
    for(i=month-1;i>month-7;i--)
    {
    	if(i>=0)
    	{
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
    	}
    }
   // document.getElementById("supp_type").selectedIndex=0;
   // document.getElementById("supp").style.display='none';
   
}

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
		
		document.getElementById("supp").style.display='';
		document.getElementById("supp_type").innerHTML="";
	}
	else{
		document.getElementById("supp").style.display='none';
		document.getElementById("supp_type").innerHTML="";
	}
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
			url="../../../../Pay_Bill_Process_Status_Updation?command=SubType&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&pay_bill_Group_id="+pay_bill_Group_id;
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
}
//
//




function load_year(){
	try{
		document.getElementById('pro_year').length = 1;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
	//	document.getElementById("supp_type").selectedIndex=0;
		if((unit_id!="") && (cmbOffice_code!="") && (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Status_Updation?command=load_year&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pay_bill_Group_id="+pay_bill_Group_id;
			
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
		if((unit_id!="") && (cmbOffice_code!="") && (pro_year!="")&& (smonth!="")&& (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Status_Updation?command=Load_Name&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id;
			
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
								alert("No Entry Found !");
								return false;

							}
							else
							{
							document.getElementById('pro_id').value = response.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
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
							
							document.getElementById('pro_ent_date').value =  response.getElementsByTagName("PAY_PROCESS_STATUS_DATE")[0].firstChild.nodeValue;
							document.getElementById("pay_bill_type").value=response.getElementsByTagName("BILL_TYPE_ID")[0].firstChild.nodeValue;
						//	document.getElementById("supp_type").value=response.getElementsByTagName("SUPPLEMENT_TYPE_ID")[0].firstChild.nodeValue;
//							if(document.getElementById("pay_bill_type").value=="SUP")
//								document.getElementById("supp").style.display='';
//							else{
//								document.getElementById("supp").style.display='none';
//								document.getElementById("supp_type").selectedIndex=0;
//							}
							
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
function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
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
					// alert("add button responce success");
					//changepage();

					//document.func_as_pay_ele_form.update.disabled = true;
					//document.func_as_pay_ele_form.delete1.disabled = true;
					alert("Added Successfully");
					clear1();

				} else if (flag == 'same'){
					alert("Record Already Exists");
					clear1();
				}

				else{
					alert("Record not Saved");
					clear1();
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
	else if(document.func_as_pay_ele_form.pay_bill_Group_id.selectedIndex == 0)
	{
		alert("Choose Pay Bill Group ID !");
		ret=false;
	}
	else if(document.func_as_pay_ele_form.off_id.value=="")
	{
		alert("Enter Office ID!");
		ret=false;
	}
//	else if(document.getElementById("pay_bill_type").value=="SUP"){
//		if(document.getElementById("supp_type").selectedIndex==0){
//			alert("Select Supplement Type ");
//			ret=false;
//		}
//		else
//			ret=true;
//	}
	else
		ret=true;
	return ret;


}


function call(command) {
	

	
	var func_name, pay_element_id,busi_1,busi_2,busi_3;
	var url = "";
	
		var chk=nullch();
		if(chk==true)
		{
			
			var pro_year=document.getElementById("pro_year").value;
			var smonth=document.getElementById("smonth").value;		
			var pay_bill_Group_id=document.getElementById("pay_bill_Group_id").value;
		//	var proc_des=document.getElementById("proc_des").value;
			var cmbOffice_code=document.getElementById("cmbOffice_code").value;
			var unit_id=document.getElementById("unit_id").value;
			var off_id=document.getElementById("off_id").value;
		//	var pro_id=document.getElementById("pro_id").value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=1;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Bill_Process_Status_Updation?command=Update&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+  "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
//			alert(url);
			var req=getTransport();
		    req.open("GET",url,true);
		    req.onreadystatechange=function()
		    {
		        processResponse(req);
		    };
		    req.send(null);
			 
		}



}
//New Source
function nullch(){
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
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				return false;
			}
		 else if(document.getElementById("pay_bill_type").value=="" || 	document.getElementById("pay_bill_type").length==0){
				alert("Select Pay Process Id ");
				return false;
			}
		  else
			 return true;
}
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
function clearone(){
	
}
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              	if(command=="processid"){
	              		loadProcess(baseresponse);
	              		document.getElementById("supp_type").innerHTML="";
	              	}
	              	else if(command=="getstatusid"){
	              		loadstatus(baseresponse);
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
function process_id(){
			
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
				 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
						alert("Select Month ");
						document.getElementById("pay_bill_type").selectedIndex=0;
						document.getElementById("supp_type").innerHTML="";
						
						return false;
					}
				 else{
					 //alert("process_id");
			
					 	   document.getElementById("cmdsubmit").disabled=false;
			var cmbAcc_UnitCode=document.getElementById("unit_id").value;
			var cmbOffice_code=document.getElementById("cmbOffice_code").value;
			var pay_group_id=document.getElementById("pay_bill_Group_id").value;
			var syear=document.getElementById("pro_year").value;
			var smonth=document.getElementById("smonth").value;
			var pay_process_id=document.getElementById("pay_bill_type");
		    var child=pay_process_id.childNodes;
		    for(var c=child.length-1;c>1;c--)
		    {
		    	pay_process_id.removeChild(child[c]);
		    }
			var url="../../../../Pay_Bill_Process_Status_Updation?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
			url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id;
			//alert(url);
			var req=getTransport();
			    req.open("GET",url,true);
			    req.onreadystatechange=function()
			    {
			        processResponse(req);
			    };
			    req.send(null);
				 }
		}	

function clear_details()
{
	document.getElementById("smonth").selectedIndex=0;
	document.getElementById("pay_bill_type").selectedIndex=0;
	document.getElementById("supp_type").innerHTML="";
	}

function getStatusId(){
	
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
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				document.getElementById("pay_bill_type").selectedIndex=0;
				document.getElementById("supp_type").innerHTML="";
				return false;
			}
		 else if(document.getElementById("pay_bill_type").value=="" || 	document.getElementById("pay_bill_type").length==0){
				alert("Select Pay Process Id ");
				document.getElementById("supp_type").innerHTML="";
				return false;
			}
		 else{
//				document.getElementById("supp_type").disabled=false;
			 	   document.getElementById("cmdsubmit").disabled=false;
			 //alert("process_id");
	var cmbAcc_UnitCode=document.getElementById("unit_id").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_bill_Group_id").value;
	var syear=document.getElementById("pro_year").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pay_bill_type").value;
 
	var url="../../../../Pay_Bill_Process_Status_Updation?command=getstatusid&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id+"&pay_process_id="+pay_process_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }
}	


var winjob;

function jobpopup()
{
    if (winjob && winjob.open && !winjob.closed) 
    {
       winjob.resizeTo(500,500);
       winjob.moveTo(250,250); 
       winjob.focus();
       return;
    }
    else
    {
        winjob=null
    }
        
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(250,250);  
    winjob.focus();
    
}
function doParentJob(jobid,deptid)
{
    document.getElementById("off_id").value=jobid;
//    document.Hrm_TransJoinForm.txtOffice_Id.value=jobid;
//    callServer1('Load','null');
//    loadOffice(jobid);
//    reloadpage(this);
    
    location.href="../../../../hrms/payroll/jsp/Pay_Bill_Process_Status_Unfreeze.jsp?officeID="+jobid;
//    return true
}

function loadstatus(baseresponse){

	
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
			
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
//           alert(PAY_PROCESS_ID);
           if(PAY_PROCESS_ID==1)           
           document.getElementById("supp_type").innerHTML="BILL INITIATED";
           else
        	   document.getElementById("supp_type").innerHTML="PAY PROCESS FREEZED";
//           if(PAY_PROCESS_ID==7){
//        	   document.getElementById("supp_type").disabled=true;
//        	   document.getElementById("cmdsubmit").disabled=true;
//           }
    }
	else{
		document.getElementById("supp_type").innerHTML="";
//		document.getElementById("supp_type").disabled=false;
 	   document.getElementById("cmdsubmit").disabled=false;
	}
}
function loadProcess(baseresponse){
	document.getElementById("supp_type").innerHTML="";
	document.getElementById("pay_bill_type").selectedIndex=0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
			var itemcombo=document.getElementById("pay_bill_type");   
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
		
			for(i=0;i<leng;i++)
			{
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  
			}
         //  document.getElementById("pay_process_id").value=PAY_PROCESS_ID;
           //getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		//getsubgroup();
	}
}