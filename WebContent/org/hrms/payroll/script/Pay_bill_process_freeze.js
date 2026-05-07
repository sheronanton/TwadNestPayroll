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
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
  var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>month-4;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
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

//
//function pauseJS(timeInMilliS) {
//	var date = new Date();
//	var curDate = null;
//	do { curDate = new Date(); }
//	while(curDate-date < timeInMilliS);
//	}
//function loadvalue(empid) {
//
//
//	common = empid;
//	var emp_id = document.getElementById(empid);
//	var rcells = emp_id.cells;
//	try
//	{
//
//	document.func_as_pay_ele_form.func_name.value = rcells.item(2).firstChild.nodeValue;
//	document.func_as_pay_ele_form.txtPayEleType.value = rcells.item(3).lastChild.value;
//Load_SubType();
//	
//	//pauseJS(500);
//	document.func_as_pay_ele_form.txtPayEleSub.value = rcells.item(4).lastChild.value;
//	Load_Name();
//	
//	//pauseJS(500);
//	document.func_as_pay_ele_form.pay_element_id.value = rcells.item(5).lastChild.value;
//	
//	
//	//alert(rcells.item(4).lastChild.value);
//	
//	
//	//setTimeout(Load_SubType(),10000);
//	
//	//pauseJS(500);
//	
//	//setTimeout(Load_Name(),14000);
//	
//	
//	//pauseJS(500);
//		
//	
//	document.func_as_pay_ele_form.busi_1.value = rcells.item(3).firstChild.nodeValue;
//	document.func_as_pay_ele_form.busi_2.value = rcells.item(4).firstChild.nodeValue;
//	document.func_as_pay_ele_form.busi_3.value = rcells.item(5).firstChild.nodeValue;
//
//	}
//	catch(er)
//	{
//		alert(er);
//	}
//
//	// document.func_as_pay_ele_form.pay_element_id.disabled = true;
//	// document.func_as_pay_ele_form.txtPayEleSub.disabled = true;
//	// document.func_as_pay_ele_form.txtPayEleType.disabled = true;
//	document.func_as_pay_ele_form.add.disabled = true;
//	document.func_as_pay_ele_form.update.disabled = false;
//	document.func_as_pay_ele_form.delete1.disabled = false;
//	document.func_as_pay_ele_form.validate.disabled = false;
//
//}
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

//function changepagesize() {
//	pagesize = document.getElementById("cmbpagination").value;
//	var len = response.getElementsByTagName("pay_element_id").length;
//	// alert("length"+len);
//	var cmbpage = document.getElementById("cmbpage");
//
//	try {
//		cmbpage.innerHTML = "";
//	} catch (e) {
//		cmbpage.innerText = "";
//	}
//
//	// alert("page size(cmbpagination)"+pagesize);
//	var i = 1;
//	for (i = 1; i <= ((len / pagesize) + 1); i++) {
//		var option = document.createElement("OPTION");
//		option.text = i;
//		option.value = i;
//		try {
//			cmbpage.add(option);
//		} catch (errorObject) {
//			cmbpage.add(option, null);
//		}
//	}
//	changepage();
//
//}
//function changepage() {
//
//	var tlist = document.getElementById("tblList");
//	try {
//		tlist.innerHTML = "";
//	} catch (e) {
//		tlist.innerText = "";
//	}
//
//	var len = response.getElementsByTagName("pay_element_id").length;
//
//	var pageno = document.getElementById("cmbpage").value;
//
//	var ul = 0, ll = 0;
//
//	ul = pageno * pagesize;
//	ll = ul - pagesize;
//	try
//	{
//		for ( var i = ll; i < ul; i++) {
//
//			var pay_element_id = response.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
//
//			var PAY_ELEMENT_TYPE_ID = response.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[i].firstChild.nodeValue;
//			var ELEMENT_SUB_TYPE = response.getElementsByTagName("ELEMENT_SUB_TYPE")[i].firstChild.nodeValue;
//			var pay_element_name = response
//			.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
//			var function_name =
//				response.getElementsByTagName("function_name")[i].firstChild.nodeValue;
//			if(function_name=="null")
//				function_name="";
//			var business_rule1 =
//				response.getElementsByTagName("business_rule1")[i].firstChild.nodeValue;
//			if(business_rule1=="null")
//				business_rule1="";
//			var business_rule2 =
//				response.getElementsByTagName("business_rule2")[i].firstChild.nodeValue;
//			if(business_rule2=="null")
//				business_rule2="";
//			var business_rule3 =
//				response.getElementsByTagName("business_rule3")[i].firstChild.nodeValue;
//			if(business_rule3=="null")
//				business_rule3="";
//			var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;
//
//			var tr = document.createElement("TR");
//			tr.id = seq;
//			var td = document.createElement("TD");
//			var anc = document.createElement("A");
//
//			if (view == "DISABLE") {
//				var am = document.createTextNode("Validated");
//				td.appendChild(am);
//				tr.appendChild(td);
//			} else if (view == "ENABLE") {
//
//				var url = "javascript:loadvalue('" + seq + "')";
//				anc.href = url;
//				var edit = document.createTextNode("Edit");
//				anc.appendChild(edit);
//				td.appendChild(anc);
//				tr.appendChild(td);
//			}
//
//			var td1 = document.createElement("TD");
//			var tid = document.createTextNode(pay_element_name);
//			td1.appendChild(tid);
//			tr.appendChild(td1);
//
//			var td2 = document.createElement("TD");
//			var office_name = document.createTextNode(function_name);
//			td2.appendChild(office_name);
//			tr.appendChild(td2);
//
//			var td3 = document.createElement("TD");
//			var business_rule1 = document.createTextNode(business_rule1);
//			td3.appendChild(business_rule1);
//			var s_id = document.createElement("TEXT");
//			s_id.type = "hidden";
//			s_id.name = "hidd";
//			s_id.id = "hidd";
//			s_id.value = PAY_ELEMENT_TYPE_ID;		
//			td3.appendChild(s_id);
//			tr.appendChild(td3);
//
//			var td4 = document.createElement("TD");
//			var business_rule2 = document.createTextNode(business_rule2);
//			td4.appendChild(business_rule2);
//
//			var sc_id = document.createElement("TEXT");
//			sc_id.type = "hidden";
//			sc_id.name = "hidd";
//			sc_id.id = "hidd";
//			sc_id.value = ELEMENT_SUB_TYPE;		
//			td4.appendChild(sc_id);
//
//			tr.appendChild(td4);
//
//			var td5 = document.createElement("TD");
//			var business_rule3 = document.createTextNode(business_rule3);
//			td5.appendChild(business_rule3);
//
//			var sch_id = document.createElement("TEXT");
//			sch_id.type = "hidden";
//			sch_id.name = "hidd";
//			sch_id.id = "hidd";
//			sch_id.value = pay_element_id;		
//			td5.appendChild(sch_id);
//			tr.appendChild(td5);
//
//			tlist.appendChild(tr);
//
//			seq++;
//		}
//	}
//	catch(err)
//	{
//		// err
//	}
//
//	document.func_as_pay_ele_form.func_name.focus();
//	document.func_as_pay_ele_form.update.disabled = true;
//	document.func_as_pay_ele_form.delete1.disabled = true;
//	document.func_as_pay_ele_form.validate.disabled = true;
//
//}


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
}
//
//




function load_year(){
	try{
		document.getElementById('pro_year').length = 1;
		var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
		var unit_id=document.func_as_pay_ele_form.unit_id.value;
		var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
		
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
			url="../../../../Pay_Bill_Process_Freeze?command=Load_Name&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pro_year="+pro_year+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id;
			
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
							document.getElementById('process_status').value =  response.getElementsByTagName("PAY_PROCESS_STATUS_ID")[0].firstChild.nodeValue;
							try
							{
							document.getElementById('stat').value =  response.getElementsByTagName("PAY_BILL_PROCESS_STATUS_DESC")[0].firstChild.nodeValue;
							}
							catch(err)
							{
							}
							
							document.getElementById('pro_ent_date').value =  response.getElementsByTagName("PAY_PROCESS_STATUS_DATE")[0].firstChild.nodeValue;
							document.getElementById("pay_bill_type").value=response.getElementsByTagName("BILL_TYPE_ID")[0].firstChild.nodeValue;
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
//try{
//	document.func_as_pay_ele_form.pro_year.selectedIndex=0;
//	document.func_as_pay_ele_form.pro_year.length=1;
//	document.func_as_pay_ele_form.smonth.selectedIndex=0;
//	document.func_as_pay_ele_form.smonth.length=1;
//	document.func_as_pay_ele_form.pay_bill_Group_id.length=1;
//	document.func_as_pay_ele_form.pro_id.value="";
//	document.func_as_pay_ele_form.stat.value="";
//	document.func_as_pay_ele_form.pro_ent_date.value="";
//	document.func_as_pay_ele_form.pay_bill_Group_id.selectedIndex = 0;
//
//	document.func_as_pay_ele_form.proc_des.value = "";
//}
//catch(f)
//{
//	//alert(f);
//	}
	location.reload(true);	
//	
//	
//	document.func_as_pay_ele_form.pay_element_id.disabled = false;
//	document.func_as_pay_ele_form.txtPayEleSub.disabled = false;
//	document.func_as_pay_ele_form.txtPayEleType.disabled = false;
//	document.func_as_pay_ele_form.add.disabled = false;
//	document.func_as_pay_ele_form.update.disabled = true;
//	document.func_as_pay_ele_form.delete1.disabled = true;
//	document.func_as_pay_ele_form.validate.disabled = true;

}

function check_null()
{
	var ret=true;
	if(document.func_as_pay_ele_form.pro_year.value=="")
	{
		alert("Please Enter Process Year!");
		ret=false;
	}
	else if(document.func_as_pay_ele_form.smonth.selectedIndex==0)
	{
		alert("Please Choose Process Month !");
		ret=false;
	}
	else if(document.func_as_pay_ele_form.pay_bill_Group_id.selectedIndex == 0)
	{
		alert("Please Choose Pay Bill Group ID !");
		ret=false;
	}
	else if(document.func_as_pay_ele_form.off_id.value=="")
	{
		alert("Please Enter Office ID!");
		ret=false;
	}
	
	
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
            
			
		url = "../../../../Pay_Bill_Process_Details?command=Add&pro_year="
			+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pay_bill_type="+pay_bill_type;
		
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
			var pro_status=document.getElementById("process_status").value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			url = "../../../../Pay_Bill_Process_Freeze?command=Update&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&pro_status="+pro_status;
			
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
			
			url = "../../../../Pay_Bill_Process_Details?command=Delete&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id;
			 

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}
	}

	else if (command == "get") {
		//alert(";ca;;");
		//document.func_assoc_pay_ele_form.func_name.focus();
		url = "../../../../Pay_Bill_Process_Freeze?command=get";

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
			var pro_status=document.getElementById("process_status").value;
			
			url = "../../../../Pay_Bill_Process_Freeze?command=validate&pro_year="
				+ pro_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pro_status="+pro_status;
			


		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}

	} 

}
