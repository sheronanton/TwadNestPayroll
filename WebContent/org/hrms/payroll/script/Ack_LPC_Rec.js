var xmlhttp;
var seq = 0;
var common = "",xmlhtt="";
var length = 0;
var flag, command, response;
var pagesize = 10;
var maxlen=0;
function loadvalue(empid) {
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	
	// document.func_as_pay_ele_form.pay_band.value =
	// rcells.item(2).firstChild.nodeValue;
	
	// document.func_as_pay_ele_form.grade_pay.value =
	// rcells.item(1).lastChild.value;
	document.func_as_pay_ele_form.pay_type.value = rcells.item(1).lastChild.value;
	// alert(rcells.item(2).lastChild.value);
	document.func_as_pay_ele_form.pay_ele.value = rcells.item(2).lastChild.value;
	document.func_as_pay_ele_form.year.value =rcells.item(4).lastChild.value;
	document.func_as_pay_ele_form.last_recovered_month.value = rcells.item(3).lastChild.value;
	document.func_as_pay_ele_form.val.value = rcells.item(4).firstChild.nodeValue;
	
	 // document.func_as_pay_ele_form.remark.value =
		// rcells.item(4).lastChild.value;
	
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
     // alert('test');
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}



function servicepopupSR23()
{
   
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
     // alert('test');
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup.jsp","mywindow_ESP1","status=1,height=400,width=500,resizable=YES, scrollbars=yes");  
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function doParentEmp(emp)
{
	
document.getElementById("txtEmployeeid").value=emp;


if(document.getElementById("txtEmployeeid").value!="")
{
	//alert("yes sir");
	//document.func_as_pay_ele_form.doj.focus();
	met();
}
closeWin();
// call('get','s');
// alert("1");
//getgpf();
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}

/*
 * function doParentEmp(emp,name,designation) { //
 * document.frmCurrentPosting.txtEmployeeid.value=emp;
 * document.getElementById("txtEmployeeid").value=emp;
 * document.getElementById("emp_name").value=name;
 * document.getElementById("desg").value=designation;
 * if(document.getElementById("txtEmployeeid").value!="") { // alert("not null
 * in empid"); // document.func_as_pay_ele_form.pay_type.focus(); met();
 * 
 * 
 *  } // payband(); // doFunction('loadempedit','null'); }
 */


var empn=0;
function met()
{
	
	//alert("yes sir");
	// alert("onblur also calling");
	 // document.func_as_pay_ele_form.pay_type.focus();
	var xmlhttp1 = getxmlhttpObject();
	if (xmlhttp1 == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	// alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	//alert(empn)
	var offid=document.getElementById("off_id").value;
	if(empn=="")
	{
	}else
	{
	var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
	//alert("add url is "+urlhh);
	xmlhttp1.onreadystatechange=function()
	    {
		
		
		 if(xmlhttp1.readyState==4)
 	    {
			 try{
 	       if(xmlhttp1.status==200)
 	       {
               // stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp1.responseXML.getElementsByTagName("response")[0];
                
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	clear1();
                	alert("Sorry! Employee ID Not Found");
                	
                }
                else if(flag=="Success")
                {
                	// alert("success");
                	if(document.getElementById("off_id").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                	{
                	document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                	document.getElementById("desg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                	 checkforempId();
                	//payband();
                	}
                	else
                	{
                		alert("Employee ID not belongs to this Office.");
                		clear1();
                	}
                	 
                }
          }
			 }
 	      catch(Err)
 	 	{
 	 		alert(Err);
 	 	}
 	 	
 	       
        }
		
	};
	xmlhttp1.open("GET", urlhh, true);
	xmlhttp1.send(null);
	}
	
	
	
	
}


function checkforempId()
{
	
	empId=document.getElementById("txtEmployeeid").value;
	var txtOffId=document.getElementById("off_id").value;
	// document.func_as_pay_ele_form.lpc_slno.value
	// var empId=document.lpc_issued_details.txtEmployeeid.value;
	
	// var txtOffId=document.lpc_issued_details.txtOffId.value;
   // var Acc_unit_code=document.lpc_issued_details.Acc_unit_code.value;
    if(txtOffId=="")
    { 
         alert("Please Enter the Office Id");
         document.getElementById("off_id").focus();
         return false;
    }
    else if(empId=="")
    {
    	alert("Please Enter the Employee Id");
        document.getElementById("txtEmployeeid").focus();
        return false;
    }
   
	// alert(empId);
	url="../../../../Ack_LPC_Rec?command=checkemployee&txtEmployeeid=" + empId+"&off_id="+txtOffId;
	// url=url+"&txtOffId="+txtOffId+"&Acc_unit_code="+Acc_unit_code;

    var req=getxmlhttpObject();
    req.open("GET",url,true);  
   
    req.onreadystatechange=function()
    {
    	 if(req.readyState==4)
    	    {
    	    	
    	       if(req.status==200)
    	       {
    	    	   
    	            response=req.responseXML.getElementsByTagName("response55")[0];
    	            command=response.getElementsByTagName("command55")[0].firstChild.nodeValue;
    	            flag=response.getElementsByTagName("flag55")[0].firstChild.nodeValue;
    	            
    	            if(command=="checkemployee")
    	            {
    	            	
    	                if(flag=='success')
    	                {
    	                	//alert("current emp success");
    	                	payband();
    	                	// met();
    	                }
    	                else
    	                {
    	                	alert(" Employee Not Found under this office");
    	                	clear1();
    	                }
    	            }
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}


function payband()
{
	
	// alert("payband calling");
	xmlhtt = getxmlhttpObject();
	if (xmlhtt == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	// alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	 var offid=document.getElementById("off_id").value;
	// alert(empn);
	if(empn=="")
	{
	}else
	{
		var ulhh = "../../../../Ack_LPC_Rec?command=payband&txtEmployeeid=" + empn+"&offid="+offid;
	// alert("add url is"+ulhh);
	xmlhtt.open("GET", ulhh, true);
	xmlhtt.onreadystatechange = function()
	{
		// alert(xmlhtt.readyState);
		if(xmlhtt.readyState==4)
        {
			
          if(xmlhtt.status==200)
          { 
        	 // alert("status ok");
               // stopwaiting(document.HRM_EmpSearch);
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
                	
                	// document.getElementById("lpc_slno").value=respoee.getElementsByTagName("lpc_slno")[0].firstChild.nodeValue;
                	var lpc_sll=parseInt(respoee.getElementsByTagName("lpc_slno")[0].firstChild.nodeValue);
                	
                	var dateof=respoee.getElementsByTagName("decoded_date")[0].firstChild.nodeValue;
                	var OFFICE_NAME=respoee.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
                	var ISSUING_OFFICE_ID=respoee.getElementsByTagName("ISSUING_OFFICE_ID")[0].firstChild.nodeValue;
                	if(ISSUING_OFFICE_ID=="")
                	{document.getElementById("issued_off_id").value="";}else{
                		document.getElementById("issued_off_id").value=ISSUING_OFFICE_ID;
                		
                	}
                	if(OFFICE_NAME==""){document.getElementById("issued_off_name").value="";}else{document.getElementById("issued_off_name").value=OFFICE_NAME;}
                	//OFFICE_NAME,ISSUING_OFFICE_ID
                	if(lpc_sll==0 && dateof=="null")
                	{
                		// no entry in issue table
                		document.getElementById("lpc_slno").value="";
                		document.getElementById("doj").value="";
                		document.func_as_pay_ele_form.add.disabled = true;
                		document.func_as_pay_ele_form.update.disabled = true;
                		document.func_as_pay_ele_form.validate.disabled = true;
                	}
                		
                	else if( lpc_sll!=0 && dateof=="null")
                	{
                		
                		// no entry in
                		document.getElementById("lpc_slno").value=lpc_sll;
                		document.getElementById("doj").value="";
                		document.func_as_pay_ele_form.add.disabled = false;
                		document.func_as_pay_ele_form.update.disabled = true;
                		document.func_as_pay_ele_form.validate.disabled = true;
                		
                	}
                	else if(lpc_sll!=0 && dateof!="null")
                    	{
                		// n
                		document.getElementById("lpc_slno").value=lpc_sll;
                    		document.getElementById("doj").value=dateof;
                    		document.func_as_pay_ele_form.add.disabled = true;
                    		
                    	}
                	
                	var cr_fr=respoee.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
                	// if(dateof=="NO_VALUE")
                // {
                	// document.func_as_pay_ele_form.update.disabled = false;
                	// document.func_as_pay_ele_form.validate.disabled = false;
                	// }
                	// else
                	// {
                		// document.getElementById("doj").value=dateof;
                	// }
                	if(cr_fr=="FR")
                	{
                		document.func_as_pay_ele_form.update.disabled = true;
                		document.func_as_pay_ele_form.validate.disabled = true;
                		document.func_as_pay_ele_form.doj.disabled = true;
                	}
                	else
                	{
                		document.func_as_pay_ele_form.update.disabled = false;
                		document.func_as_pay_ele_form.validate.disabled = false;
                		document.func_as_pay_ele_form.doj.disabled = false;
                	}
            
                	
                	// call('geting');
                	// alert("under paypand calling getting");
                	 
                }
                }
          }
         
         // alert(xmlhtt.status);
        }
		
	};
	xmlhtt.send(null);
	}
}

function loadele()
{
	// alert("element type is
	// :::"+document.func_as_pay_ele_form.pay_type.value);
	var ele_type=document.func_as_pay_ele_form.pay_type.value;
	
	// alert("payband calling");
	xmlht = getxmlhttpObject();
	if (xmlht == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	// alert("under method");
	// empn=document.getElementById("txtEmployeeid").value;
	// var offid=document.getElementById("off_id").value;
	if(document.func_as_pay_ele_form.pay_type.selectedIndex==0)
	{
	}else
	{
		var urlnew = "../../../../Ack_LPC_Rec?command=loadpay_ele&pay_type=" + ele_type;
	// alert("add url is"+urlnew);
		xmlht.open("GET", urlnew, true);
		xmlht.onreadystatechange = function()
	{
		if(xmlht.readyState==4)
        {
          if(xmlht.status==200)
          { 
        	  // alert("status ok");
               // stopwaiting(document.HRM_EmpSearch);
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
                	// alert("success reply");
                	var pay_ele = document.getElementById("pay_ele");
                	try {
                		pay_ele.innerHTML = "";
                	} catch (e) {
                		pay_ele.innerText = "";
                	}
                	var idlen = respe.getElementsByTagName("pay_element_id").length;
                	// var i = 1;
                	for (var i = 1; i <= idlen; i++) {
                		// alert("under loop");
                		
                		try{
                			
                	var ids=respe.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
                	var disp=respe.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
                	
                	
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
                			// error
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
	
	// call('geting');
}
function max()
{
	
	// alert(maxlen);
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

function testele()
{
	
	// alert("onblur working");
	xml = getxmlhttpObject();
	if (xml == null) 
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}
	// alert("under method");
	var pay_ele="";
	empn=document.getElementById("txtEmployeeid").value;
	pay_ele=document.getElementById("pay_ele").value;
	// var offid=document.getElementById("off_id").value;
	if(empn=="" && pay_ele=="")
	{
	}else
	{
		var urrl = "../../../../Ack_LPC_Rec?command=testele&txtEmployeeid=" + empn+"&pay_ele=" + pay_ele;
	// alert("add url is"+urrl);
	xml.open("GET", urrl, true);
	xml.onreadystatechange = function()
	{
		if(xml.readyState==4)
        {
          if(xml.status==200)
          { 
               // stopwaiting(document.HRM_EmpSearch);
               var responsee=xml.responseXML.getElementsByTagName("response")[0];
                
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="avail")
                {
                	
                	alert("Already Entered.");
            		clear1();
                	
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
	var len = response.getElementsByTagName("pay_element_id").length;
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

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("pay_element_id").length;
	// maxlen=parseInt(response.getElementsByTagName("pay_element_id")[len-1].firstChild.nodeValue);
	// alert("under page"+maxlen);
	// maxlen=len;
	// document.func_as_pay_ele_form.code.value=maxlen+1;
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
try
{
	for ( var i = ll; i < ul; i++) {

		var pay_element_id = response.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
		
		var salary_year = response
				.getElementsByTagName("salary_year")[i].firstChild.nodeValue;
		 if(employee_id=="null")
			 employee_id="";
		 
		 var month =
			 response.getElementsByTagName("month")[i].firstChild.nodeValue;
		 if(month=="null")
			 month="";
		 
		 var salary_month =
		 response.getElementsByTagName("salary_month")[i].firstChild.nodeValue;
		 if(salary_month=="null")
			 salary_month="";
		 
		 var element_value =
			 response.getElementsByTagName("element_value")[i].firstChild.nodeValue;
			 if(element_value=="null")
				 element_value="";
			 var pay_element_name =
				 response.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
				 if(pay_element_name=="null")
					 pay_element_name="";
				 var PAY_ELEMENT_TYPE_ID =
					 response.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[i].firstChild.nodeValue;
					 if(PAY_ELEMENT_TYPE_ID=="null")
						 PAY_ELEMENT_TYPE_ID="";
					 var PAY_ELEMENT_TYPE_NAME =
						 response.getElementsByTagName("PAY_ELEMENT_TYPE_NAME")[i].firstChild.nodeValue;
						 if(PAY_ELEMENT_TYPE_NAME=="null")
							 PAY_ELEMENT_TYPE_NAME="";
		
		var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "DISABLE") {
			var am = document.createTextNode("Validated");
			td.appendChild(am);
			tr.appendChild(td);
		} else if (view == "ENABLE") {

			var url = "javascript:loadvalue('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(PAY_ELEMENT_TYPE_NAME);
		td1.appendChild(tid);
		// tr.appendChild(td1);
		
		var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			 sch_id.value = PAY_ELEMENT_TYPE_ID;		
			 td1.appendChild(sch_id);
			 tr.appendChild(td1);
		
		 var td2 = document.createElement("TD");
		 var employee_id = document.createTextNode(pay_element_name);
		 td2.appendChild(employee_id);
		 // tr.appendChild(td2);

		 var sch_id1 = document.createElement("TEXT");
		 sch_id1.type = "hidden";
		 sch_id1.name = "hidd1";
		 sch_id1.id = "hidd1";
		 sch_id1.value = pay_element_id;		
			 td2.appendChild(sch_id1);
			 tr.appendChild(td2);
			 
		var td3 = document.createElement("TD");
		var business_rule1 = document.createTextNode(month);
		td3.appendChild(business_rule1);
		
		 var sch_i2 = document.createElement("TEXT");
		 sch_i2.type = "hidden";
		 sch_i2.name = "hidd3";
		 sch_i2.id = "hidd3";
		 sch_i2.value = salary_month;		
			 td3.appendChild(sch_i2);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var business_rule2 = document.createTextNode(element_value);
		td4.appendChild(business_rule2);
		// tr.appendChild(td4);
		
		// var td5 = document.createElement("TD");
		// var business_rule3 = document.createTextNode(business_rule3);
		// td5.appendChild(business_rule3);
		
		 var sch_id2 = document.createElement("TEXT");
		 sch_id2.type = "hidden";
		 sch_id2.name = "hidd4";
		 sch_id2.id = "hidd4";
		 sch_id2.value = salary_year;		
			 td4.appendChild(sch_id2);
			 tr.appendChild(td4);

		tlist.appendChild(tr);

		seq++;
	}
}
catch(err)
{
	// err
}

	// document.func_as_pay_ele_form.txtEmployeeid.focus();
	document.func_as_pay_ele_form.update.disabled = true;
	document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;

}
function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "get22") {
				if (flag == 'success') {
					
					changepagesize();
					changepage();

				} else {
					clear1();
					
					alert("Failure in loading values");
				}

			
			
			}else if (command == "Add") {
				if (flag == 'success') {
					// alert("add button responce success");
					// changepage();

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

					// document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;
					clear1();
					

				} else
					alert("Failure in Update");
			} else if (command == "Delete") {
				if (flag == 'success') {

					changepage();

					// document.func_as_pay_ele_form.code.disabled = false;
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

					// document.func_as_pay_ele_form.code.disabled = false;
					document.func_as_pay_ele_form.validate.disabled = true;

					alert("validated Successfully");
					

					clear1();
					document.func_as_pay_ele_form.update.disabled = true;
					document.func_as_pay_ele_form.delete1.disabled = true;
					document.func_as_pay_ele_form.add.disabled = false;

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
	document.func_as_pay_ele_form.emp_name.value = "";
	document.func_as_pay_ele_form.txtEmployeeid.value = "";
	document.func_as_pay_ele_form.desg.value = "";
	document.func_as_pay_ele_form.lpc_slno.value = "";
	document.func_as_pay_ele_form.doj.value = "";
	 // document.func_as_pay_ele_form.last_recovered_month.selectedIndex = 0;
	document.func_as_pay_ele_form.txtEmployeeid.disabled = false;	
	// document.func_as_pay_ele_form.pay_band.value = "";
	// document.func_as_pay_ele_form.grade_pay.value = "";
	// document.func_as_pay_ele_form.pay_type.selectedIndex = 0;
	// document.func_as_pay_ele_form.pay_ele.selectedIndex = 0;
	// document.func_as_pay_ele_form.v_type[0].checked=true;
	// document.func_as_pay_ele_form.txtEmployeeid.focus();
	// document.func_as_pay_ele_form.pay_ele.disabled = false;
	// document.func_as_pay_ele_form.pay_type.disabled = false;
	document.func_as_pay_ele_form.add.disabled = false;
	document.func_as_pay_ele_form.update.disabled = true;
	// document.func_as_pay_ele_form.delete1.disabled = true;
	document.func_as_pay_ele_form.validate.disabled = true;
	
	
	// max();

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
		// alert("add");
		
		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.lpc_slno.value == "") {
			alert("Enter the LPC Issued Sl.No");
			document.getElementById("lpc_slno").focus();
		}  
		else if (document.func_as_pay_ele_form.doj.value == "") {
			alert("Select LPC Received Date  ");
			document.getElementById("doj").focus();
		}  
	
		else {
			
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			// pay_ele = document.getElementById("pay_ele").value;
			doj = document.getElementById("doj").value;
			lpc_slno = document.getElementById("lpc_slno").value;
			ac_unit = document.getElementById("ac_unit").value;
			off_id = document.getElementById("off_id").value;
			// var typee=document.func_as_pay_ele_form.pay_type.value;
			// var opt = document.getElementById("fin_year").value;

			url = "../../../../Ack_LPC_Rec?command=Add&txtEmployeeid=" + txtEmployeeid+ "&doj=" + doj+ "&lpc_slno=" + lpc_slno+ "&ac_unit=" + ac_unit+ "&off_id=" + off_id;
			// alert("add url is"+url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange =function()
			{
				if (xmlhttp.readyState == 4) {
					if (xmlhttp.status == 200) {
						response = xmlhttp.responseXML.getElementsByTagName("response")[0];
						command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
						flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if (command == "Add") {
							if (flag == 'success') {
								alert("Insert Successfully");
								clear1();

							} else {
								clear1();
								
								alert("Insertion Failure");
							}
						}
					}
				}
			};
			xmlhttp.send(null);
			// max();
		}
	} else if (command == "Update") {

		
		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.lpc_slno.value == "") {
			alert("Enter the LPC Issued Sl.No");
			document.getElementById("lpc_slno").focus();
		}  
		else if (document.func_as_pay_ele_form.doj.value == "") {
			alert("Select LPC Received Date  ");
			document.getElementById("doj").focus();
		}  
		
		else {
			// check();
			// code = document.getElementById("code").value;
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			// pay_ele = document.getElementById("pay_ele").value;
			doj = document.getElementById("doj").value;
			lpc_slno = document.getElementById("lpc_slno").value;
			ac_unit = document.getElementById("ac_unit").value;
			off_id = document.getElementById("off_id").value;
			// var typee=document.func_as_pay_ele_form.pay_type.value;
			// var opt = document.getElementById("fin_year").value;
			// var opt = document.getElementById("fin_year").value;
			url = "../../../../Ack_LPC_Rec?command=Update&txtEmployeeid=" + txtEmployeeid+ "&doj=" + doj+ "&lpc_slno=" + lpc_slno+ "&ac_unit=" + ac_unit+ "&off_id=" + off_id;
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = function()
			{
				if (xmlhttp.readyState == 4) {
					if (xmlhttp.status == 200) {
						response = xmlhttp.responseXML.getElementsByTagName("response")[0];
						command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
						flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if (command == "Update") {
							if (flag == 'success') {
								alert("Update Successfully");
								clear1();

							} else {
								clear1();
								
								alert("Update Failure");
							}
						}
					}
				}
			};
			xmlhttp.send(null);
			// max();
		}
		

	} 
	else if (command == "Delete") {
		
		
		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.pay_ele.value == "") {
			alert("Choose Pay Element Type");
			document.getElementById("pay_ele").focus();
		}  
		else if (document.func_as_pay_ele_form.year.value == "") {
			alert("Enter the year ");
			document.getElementById("year").focus();
		}  else if (document.func_as_pay_ele_form.last_recovered_month.value == "") {
			alert("Choose the Month ");
			document.getElementById("last_recovered_month").focus();
		} 
		else if (document.func_as_pay_ele_form.val.value == "") {
			alert("Enter Element Value ");
			document.getElementById("val").focus();
		}  
		else
			if (document.func_as_pay_ele_form.pay_type.selectedIndex==0)
			{
				alert("Choose Pay Element Type");
				document.func_as_pay_ele_form.pay_type.selectedIndex=0;
				
			}
		else {
			// check();
			// code = document.getElementById("code").value;
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			pay_ele = document.getElementById("pay_ele").value;
			year = document.getElementById("year").value;
			last_recovered_month = document.getElementById("last_recovered_month").value;
			val = document.getElementById("val").value;
			off_id = document.getElementById("off_id").value;
			var typee=document.func_as_pay_ele_form.pay_type.value;
			// var opt = document.getElementById("fin_year").value;
		url = "../../../../Ack_LPC_Rec?command=Delete&txtEmployeeid=" + txtEmployeeid+ "&pay_ele=" + pay_ele+ "&year=" + year+ "&last_recovered_month=" + last_recovered_month+ "&off_id=" + off_id+ "&val=" + val+ "&typee=" + typee;

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		// max();
	}
	}

	else if (command == "geting") {
 // alert(";ca;;");
		// document.func_assoc_pay_ele_form.func_name.focus();
	var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
	// var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
	var off_id=document.func_as_pay_ele_form.off_id.value;
	// alert(typee);
	if(empid=="")
	{
		alert("Enter Employee ID");
		// document.func_as_pay_ele_form.pay_type.selectedIndex=0;
		return false;
	}
	else
		if (off_id=="")
		{
			alert("Enter Office ID");
			// document.func_as_pay_ele_form.pay_type.selectedIndex=0;
			return false;
		}
	/*
	 * if(empid=="") { alert("Enter Employee ID"); return false; }
	 */
	
		url = "../../../../Ack_LPC_Rec?command=geting&empid="+ empid+"&off_id="+ off_id;

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		
	
		// max();
	} else if (command == "validate") {
		
		if (document.func_as_pay_ele_form.txtEmployeeid.value == "") {
			alert("Enter the Employee ID");
			document.getElementById("txtEmployeeid").focus();
		}   
		else if (document.func_as_pay_ele_form.lpc_slno.value == "") {
			alert("Enter the LPC Issued Sl.No");
			document.getElementById("lpc_slno").focus();
		}  
		else if (document.func_as_pay_ele_form.doj.value == "") {
			alert("Select LPC Received Date  ");
			document.getElementById("doj").focus();
		}  
		
		else {
			// check();
			// code = document.getElementById("code").value;
			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			// pay_ele = document.getElementById("pay_ele").value;
			doj = document.getElementById("doj").value;
			lpc_slno = document.getElementById("lpc_slno").value;
			ac_unit = document.getElementById("ac_unit").value;
			off_id = document.getElementById("off_id").value;
			// var typee=document.func_as_pay_ele_form.pay_type.value;
			// var opt = document.getElementById("fin_year").value;
			// var opt = document.getElementById("fin_year").value;

		url = "../../../../Ack_LPC_Rec?command=validate&txtEmployeeid=" + txtEmployeeid+ "&doj=" + doj+ "&lpc_slno=" + lpc_slno+ "&ac_unit=" + ac_unit+ "&off_id=" + off_id;

// alert(url);
		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = function()
		{
			if (xmlhttp.readyState == 4) {
				if (xmlhttp.status == 200) {
					response = xmlhttp.responseXML.getElementsByTagName("response")[0];
					command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
					flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (command == "validate") {
						if (flag == 'success') {
							alert("Validate Successfully");
							clear1();

						} else {
							clear1();
							
							alert("Validate Failure");
						}
					}
				}
			}
		};
		xmlhttp.send(null);
		}
		// max();

	} 

}
