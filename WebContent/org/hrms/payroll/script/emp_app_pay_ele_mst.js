var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var maxlen=0;
function loadvalue(empid) {
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	
	
	var radioLength = document.func_as_pay_ele_form.v_type.length;
	
	
	for(var i = 0; i < radioLength; i++) {
		document.func_as_pay_ele_form.v_type[i].checked = false;
			if(document.func_as_pay_ele_form.v_type[i].value == (rcells.item(1).lastChild.value).toString()) {
		
			document.func_as_pay_ele_form.v_type[i].checked = true;
		}
	}
//alert(rcells.item(0).lastChild.value);
	document.getElementById("pay_ele").value = rcells.item(2).lastChild.value;
	document.getElementById("pay_type").value = rcells.item(0).lastChild.value;
	 document.func_as_pay_ele_form.txtEmployeeid.disabled = true;
	 document.func_as_pay_ele_form.pay_ele.disabled = true;
	 document.func_as_pay_ele_form.pay_type.disabled = true;
	document.func_as_pay_ele_form.add.disabled = true;
	document.func_as_pay_ele_form.update.disabled = false;
	document.func_as_pay_ele_form.delete1.disabled = false;
	document.func_as_pay_ele_form.validate.disabled = false;

}


var winemp=null;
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
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}


function doParentEmp(emp,name,designation)
{
	//document.frmCurrentPosting.txtEmployeeid.value=emp;
	document.getElementById("txtEmployeeid").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("desg").value=designation;
	if(document.getElementById("txtEmployeeid").value!="")
	{
		//alert("not null in empid");
		// document.func_as_pay_ele_form.pay_type.focus();
		met();
		
		
		
	}
	return true;
	//payband();
	//doFunction('loadempedit','null');
}
var empn=0;
function met()
{
	
	
	//alert("met fn onblur calling");
	 //document.func_as_pay_ele_form.pay_type.focus();
	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	var offid=document.getElementById("off_id").value;
	if(empn=="")
	{
	}else
	{
	var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
	// alert("add url is"+urlhh);
	xmlhttp.open("GET", urlhh, true);
	xmlhttp.onreadystatechange = function()
	{
		if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          { 
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
                
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	clear1();
                	alert("Sorry! Employee ID Not Found");
                	
                }
                else if(flag=="Success")
                {
                	//alert("success");
                	if(document.getElementById("off_id").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                	{
                	document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                	document.getElementById("desg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                
                	payband();
                	}
                	else
                	{
                		alert("Employee ID not belongs to this Office.");
                		clear1();
                	}
                	 
                }
          }
        }
		
	};
	xmlhttp.send(null);
	
	
	}
	
	return true;
}

function payband()
{
	

	//alert("payband calling");
	xmlhtt = getxmlhttpObject();
	if (xmlhtt == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	//var offid=document.getElementById("off_id").value;
	//alert(empn);
	if(empn=="")
	{
	}else
	{
		var ulhh = "../../../../emp_app_pay_ele_mst?command=payband&txtEmployeeid=" + empn;
	// alert("add url is"+ulhh);
	xmlhtt.open("GET", ulhh, true);
	xmlhtt.onreadystatechange = function()
	{
		//alert(xmlhtt.readyState);
		if(xmlhtt.readyState==4)
        {
			
          if(xmlhtt.status==200)
          { 
        	 // alert("status ok");
               //stopwaiting(document.HRM_EmpSearch);
               var respoee=xmlhtt.responseXML.getElementsByTagName("response1")[0];
               var cond=respoee.getElementsByTagName("command1")[0].firstChild.nodeValue;
                var fg=respoee.getElementsByTagName("flag1")[0].firstChild.nodeValue;
                if(cond=="payband")
                {
                if(fg=="failure")
                {
                	clear1();
                	alert("Sorry! Employee ID Not Found");
                	
                }
                else if(fg=="Success")
                {
                	
                	document.getElementById("pay_band").value=respoee.getElementsByTagName("pay_band_id")[0].firstChild.nodeValue;
                	document.getElementById("grade_pay").value=respoee.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
                	//call('geting');
                	//alert("under paypand calling getting");
                	 
                }
                }
          }
         
         // alert(xmlhtt.status);
        }
		
	};
	xmlhtt.send(null);
	}
	return true;
}

function loadele()
{
	//alert("element type is :::"+document.func_as_pay_ele_form.pay_type.value);
	var ele_type=document.func_as_pay_ele_form.pay_type.value;
	
	//alert("payband calling");
	xmlht = getxmlhttpObject();
	if (xmlht == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	//empn=document.getElementById("txtEmployeeid").value;
	//var offid=document.getElementById("off_id").value;
	if(document.func_as_pay_ele_form.pay_type.selectedIndex==0)
	{
	}else
	{
		var urlnew = "../../../../emp_app_pay_ele_mst?command=loadpay_ele&pay_type=" + ele_type;
	// alert("add url is"+urlnew);
		xmlht.open("GET", urlnew, true);
		xmlht.onreadystatechange = function()
	{
		if(xmlht.readyState==4)
        {
          if(xmlht.status==200)
          { 
        	  //alert("status ok");
               //stopwaiting(document.HRM_EmpSearch);
               var respe=xmlht.responseXML.getElementsByTagName("response")[0];
               var command=respe.getElementsByTagName("command")[0].firstChild.nodeValue;
                var flag=respe.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(command=="loadpay_ele")
                {
                if(flag=="failure")
                {
                	clear1();
                	alert("Sorry! Pay Element Not Found");
                	
                }
                else if(flag=="Success")
                {
                	//alert("success reply");
                	var pay_ele = document.getElementById("pay_ele");
                	try {
                		pay_ele.innerHTML = "";
                	} catch (e) {
                		pay_ele.innerText = "";
                	}
                	var idlen = respe.getElementsByTagName("pay_element_id").length;
                	//var i = 1;
                	for (var i = 1; i <= idlen; i++) {
                		
                		try{
                			
                	var ids=respe.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
                	var disp=respe.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
                	
                	//alert(ids);
                		var option = document.createElement("OPTION");
                		option.text = disp;
                		option.value = ids;
                		try {
                			pay_ele.add(option);
                		} catch (errorObject) {
                			pay_ele.add(option, null);
                		}
                		
                		
                		
                	}
                		catch(Ex)
                		{
                			//error
                		}
                	}
                	
                	
                	call('geting');
                }
                }
          }
        }
		
	};
	xmlht.send(null);
	}
	
	//call('geting');
	return true;
}
function max()
{
	
	//alert(maxlen);
	document.func_as_pay_ele_form.code.value=maxlen+1;
}

function check()
{
	desc = document.getElementById("desc").value;
	sh_desc = document.getElementById("sh_desc").value;
	if(desc<sh_desc)
	{
		return true;
	}
	else
	{
		document.func_as_pay_ele_form.desc.value = "";
		document.func_as_pay_ele_form.sh_desc.value = "";
		alert("Enter Valid Values");
		return false;
	}
}

function checking()
{
	
	//alert("onblur working");
	xml = getxmlhttpObject();
	if (xml == null) 
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}
	//alert("under method");
	var vehiid=0;
var	emppn=document.getElementById("txtEmployeeid").value;
	var pay_type=document.getElementById("pay_type").value;
	var pay_ele=document.getElementById("pay_ele").value;
	
	if(empn=="" && vehiid=="")
	{
	}else
	{
		var urrl = "../../../../emp_app_pay_ele_mst?command=ele_type&txtEmployeeid=" + emppn+"&pay_type=" + pay_type+"&pay_ele=" + pay_ele;
	
	xml.open("GET", urrl, true);
	xml.onreadystatechange = function()
	{
		if(xml.readyState==4)
        {
          if(xml.status==200)
          { 
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xml.responseXML.getElementsByTagName("response")[0];
                
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="avail")
                {
                	
                	alert("This Pay Element Already Entered.");
                	 document.func_as_pay_ele_form.pay_ele.selectedIndex = 0;
            		//clear1();
                	
                }
                
                	 
                }
          }
        };
		
	
        xml.send(null);
	}

}
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : evt.keyCode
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

function changepagesize() {
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PAY_ELEMENT_TYPE_ID").length;
	// alert("length"+len);
	
	var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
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
	//alert("change page calling");

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("PAY_ELEMENT_TYPE_ID").length;
	//maxlen=parseInt(response.getElementsByTagName("trans_slno")[len-1].firstChild.nodeValue);
	//alert("under page length"+len);
	//maxlen=len;
	//document.func_as_pay_ele_form.code.value=maxlen+1;
	var pageno = document.getElementById("cmbpage").value;
var dir_config="";
	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
try
{
	for ( var i = ll; i < ul; i++) {
		
		//alert("loop working");

		var PAY_ELEMENT_TYPE_ID = response.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[i].firstChild.nodeValue;
		
		//alert("PAY_ELEMENT_TYPE_ID"+PAY_ELEMENT_TYPE_ID);
		
		 var PAY_ELEMENT_ID =
			 response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
		 if(PAY_ELEMENT_ID=="null")
			 PAY_ELEMENT_ID="";
		 
			//alert("PAY_ELEMENT_ID"+PAY_ELEMENT_ID);
		 var pay_element_name =
		 response.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
		 if(pay_element_name=="null")
			 pay_element_name="";
		// alert("pay_element_name"+pay_element_name);
		 
		 var ELEMENT_VALUE_TYPE =
			 response.getElementsByTagName("ELEMENT_VALUE_TYPE")[i].firstChild.nodeValue;
			 if(ELEMENT_VALUE_TYPE=="null")
				 ELEMENT_VALUE_TYPE="";
			 if(ELEMENT_VALUE_TYPE=="DIR")
			 {
				 dir_config="DIRECT";
			 }
			 else
			 {
				 dir_config="Configuration";
			 }
			
			// alert("ELEMENT_VALUE_TYPE"+ELEMENT_VALUE_TYPE);
			 
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "DISABLE") {
			var am = document.createTextNode("Validated");
			td.appendChild(am);
			
		} else if (view == "ENABLE") {

			var url = "javascript:loadvalue('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			
		}
		//tr.appendChild(td);
		var sch = document.createElement("TEXT");
		sch.type = "hidden";
		sch.name = "hid";
		sch.id = "hid";
		sch.value = PAY_ELEMENT_TYPE_ID;		
		 td.appendChild(sch);
		
		tr.appendChild(td);
		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(dir_config);
		td1.appendChild(tid);
		//tr.appendChild(td1);
		
		var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			 sch_id.value = ELEMENT_VALUE_TYPE;		
			 td1.appendChild(sch_id);
			 tr.appendChild(td1);
		
		 var td2 = document.createElement("TD");
		 var employee_id = document.createTextNode(pay_element_name);
		 td2.appendChild(employee_id);
		 //tr.appendChild(td2);

		 var sch_id1 = document.createElement("TEXT");
		 sch_id1.type = "hidden";
		 sch_id1.name = "hidd1";
		 sch_id1.id = "hidd1";
		 sch_id1.value = PAY_ELEMENT_ID;		
			 td2.appendChild(sch_id1);
			 tr.appendChild(td2);
			 
	
		tlist.appendChild(tr);

		seq++;
	}
}
catch(err)
{
	// err
}

	//document.func_as_pay_ele_form.txtEmployeeid.focus();
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;

}
function stateChanged() {

	//alert(xmlhttp.readyState+ " "+xmlhttp.status);
	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
		
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			//alert(command);
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "get22") {
				if (flag == 'success') {
					
					changepagesize();
					//changepage();

				} else {
					clear1();
					
					alert("Failure in loading values");
				}

			
			
			}else if (command == "Add") {
				if (flag == 'success') {
					// alert("add button responce success");
					changepage();

					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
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
					changepage();
					alert("Update Successfully");
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					clear1();
					

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					alert("Deleted Successfully");
					clear1();
					
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
					document.func_as_pay_ele_form.add.disabled = false;

				} else {
					alert("Not success in Delete");
				}

			} else if (command == "validate") {

				if (flag == 'success') {

					changepage();

					//document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;

					alert("validated Successfully");
					

					clear1();
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
					document.func_as_pay_ele_form.add.disabled = false;

				} else {
					alert("Validation Failure");
				}

			} 

		}
	}

}
function clear1() {
	
	document.func_as_pay_ele_form.txtEmployeeid.disabled = false;
	document.func_as_pay_ele_form.pay_type.disabled = false;
	document.func_as_pay_ele_form.pay_ele.disabled = false;
	document.func_as_pay_ele_form.pay_band.value = "";
	document.func_as_pay_ele_form.grade_pay.value = "";
	
	 document.func_as_pay_ele_form.pay_type.selectedIndex = 0;
	 document.func_as_pay_ele_form.pay_ele.selectedIndex = 0;
	 document.func_as_pay_ele_form.v_type[0].checked=true;
	
	document.func_as_pay_ele_form.add.disabled = false;
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;
	

}

function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var code, pay_element_id,desc,sh_desc,percent,remark;
	var url = "";
	if (command == "Add") {
		
		
		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;
		
		var ele=document.func_as_pay_ele_form.pay_ele.value;
		var elen=document.func_as_pay_ele_form.pay_ele.selectedIndex;
	
		var radioLength = document.func_as_pay_ele_form.v_type.length;
		
		
		for(var i = 0; i < radioLength; i++) {
			if(document.func_as_pay_ele_form.v_type[i].checked == true)
			{
				var typess=document.func_as_pay_ele_form.v_type[i].value;
			
				
			}
		}

		if(empid=="")
		{
			alert("Enter Employee ID");
			document.func_as_pay_ele_form.pay_type.txtEmployeeid.focus();
			return false;
		}
		else
			if (typee==0)
			{
				alert("Choose Pay Element Type");
				document.func_as_pay_ele_form.pay_type.selectedIndex=0;
				return false;
			}
			else
				if(elen==0)
				{
					alert("Choose Pay Element ");
					document.func_as_pay_ele_form.pay_ele.selectedIndex=0;
					return false;
				}
		else {
			//check();
			
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
		

			url = "../../../../emp_app_pay_ele_mst?command=Add&txtEmployeeid=" + txtEmployeeid+ "&ele=" + ele+ "&typess=" + typess+"&typee="+ vals;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			//max();
		}
	} else if (command == "Update") {

		

		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;
		
		var ele=document.func_as_pay_ele_form.pay_ele.value;
		var elen=document.func_as_pay_ele_form.pay_ele.selectedIndex;
	
		var radioLength = document.func_as_pay_ele_form.v_type.length;
		
		
		for(var i = 0; i < radioLength; i++) {
			if(document.func_as_pay_ele_form.v_type[i].checked == true)
			{
				var typess=document.func_as_pay_ele_form.v_type[i].value;
			
				
			}
		}


			//check();
			
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			
			url = "../../../../emp_app_pay_ele_mst?command=Update&txtEmployeeid=" + txtEmployeeid+ "&ele=" + ele+ "&typess=" + typess+"&typee="+ vals;
		
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
	
		

	} 
	else if (command == "Delete") {

		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;
		
		var ele=document.func_as_pay_ele_form.pay_ele.value;
		var elen=document.func_as_pay_ele_form.pay_ele.selectedIndex;
		
		var radioLength = document.func_as_pay_ele_form.v_type.length;
		
		
		for(var i = 0; i < radioLength; i++) {
			if(document.func_as_pay_ele_form.v_type[i].checked == true)
			{
				var typess=document.func_as_pay_ele_form.v_type[i].value;
			
				
			}
		}

{
			//check();
		
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			
		url = "../../../../emp_app_pay_ele_mst?command=Delete&txtEmployeeid=" + txtEmployeeid+ "&ele=" + ele+ "&typess=" + typess+"&typee="+ vals;
		
		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
		}
	}

	else if (command == "geting") {
		
	
		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;
	
		if(empid=="")
		{
			alert("Enter Employee ID");
			document.func_as_pay_ele_form.pay_type.selectedIndex=0;
			return false;
		}
		else
			if (typee==0)
			{
				alert("Choose Pay Element Type");
				document.func_as_pay_ele_form.pay_type.selectedIndex=0;
				return false;
			}
	
		url = "../../../../emp_app_pay_ele_mst?command=geting&empid="+ empid+"&typee="+ vals;
	
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	
	} else if (command == "validate") {
		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;
		//var vals=document.func_as_pay_ele_form.pay_type.value;
		//alert(typee);
		var ele=document.func_as_pay_ele_form.pay_ele.value;
		var elen=document.func_as_pay_ele_form.pay_ele.selectedIndex;
		//alert("document.func_as_pay_ele_form.v_type.value"+document.func_as_pay_ele_form.v_type.value);
		var radioLength = document.func_as_pay_ele_form.v_type.length;
		
		
		for(var i = 0; i < radioLength; i++) {
			if(document.func_as_pay_ele_form.v_type[i].checked == true)
			{
				var typess=document.func_as_pay_ele_form.v_type[i].value;
			
				
			}
		}


			//check();
			
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			
		url = "../../../../emp_app_pay_ele_mst?command=validate&txtEmployeeid=" + txtEmployeeid+ "&ele=" + ele+ "&typess=" + typess+"&typee="+ vals;


		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		//max();
		
	} 


 {
			if(document.func_as_pay_ele_form.v_type[i].checked == true)
			{
				var typess=document.func_as_pay_ele_form.v_type[i].value;
			
				
			}
		}
		}


			//check();
			
			//txtEmployeeid = document.getElementById("txtEmployeeid").value;
			
	//	url = "../../../../emp_app_pay_ele_mst?command=validate&txtEmployeeid=" + txtEmployeeid+ "&ele=" + ele+ "&typess=" + typess+"&