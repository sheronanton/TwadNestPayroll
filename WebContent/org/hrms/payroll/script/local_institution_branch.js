function moveAll(fromBox, toBox) {

	if (fromBox.length < 1) {
		alert('There is no item(s) in Source Box');
		return false;
	}

	var length = fromBox.options.length;
	for (i = 0; i < length; i++) {
		var text = fromBox.options[0].text;
		var value = fromBox.options[0].value;
		toBox.options[toBox.length] = new Option(text, value);
		fromBox.remove(0);
	}
}

function moveSelected(fromBox, toBox) {

	if (fromBox.length < 1) {
		alert('There is no item(s) in Source Box');
		return false;
	}

	if (fromBox.options.selectedIndex == -1) {
		alert('Please Select an Item in to move');
		return false;
	}

	while (fromBox.options.selectedIndex >= 0) {
		var text = fromBox.options[fromBox.options.selectedIndex].text;
		var value = fromBox.options[fromBox.options.selectedIndex].value;
		toBox.options[toBox.length] = new Option(text, value);
		fromBox.remove(fromBox.options.selectedIndex);
	}

}
function stateChanged3() {

	if (xmlhttp3.readyState == 4) {
		if (xmlhttp3.status == 200) {
			
			// alert("under statechage3 for validate");
      	     var response4="";
			response4 = xmlhttp3.responseXML.getElementsByTagName("response")[0];
			command = response4.getElementsByTagName("command3")[0].firstChild.nodeValue;
			flag = response4.getElementsByTagName("flag3")[0].firstChild.nodeValue;
			
			if (command == "validate") {
			
				if (flag == 'success') {
				alert("Validate Successfully");
				clearall();

				} else {

					
					alert("Validation Failure");
					clearall();
				}

			} 

			

		}
	}

}


function testFunction(val)
{
    
	//alert(val);
	if(document.lpc_issued_details.select_branches[val].style.color == "green")
	{
		//alert("is green");
		 document.lpc_issued_details.Submit3.disabled=true;
		  document.lpc_issued_details.Submit4.disabled=true;
		
		
	}
	else
	{
		document.lpc_issued_details.Submit3.disabled=false;
		  document.lpc_issued_details.Submit4.disabled=true;
	}
	
}

function testFunction1(val)
{
    
	//alert(val);
	if(document.lpc_issued_details.available_branches[val].style.color != "green")
	{
		//alert("is green");
		 document.lpc_issued_details.Button.disabled=false;
		  document.lpc_issued_details.Submit2.disabled=false;
		
		
	}
	
}

function stateChanged2() {

	if (xmlhttp2.readyState == 4) {
		if (xmlhttp2.status == 200) {
			
			 
      	     var response3="";
			response3 = xmlhttp2.responseXML.getElementsByTagName("response")[0];
			command = response3.getElementsByTagName("command2")[0].firstChild.nodeValue;
			flag = response3.getElementsByTagName("flag2")[0].firstChild.nodeValue;
			
			if (command == "submit") {
			
				if (flag == 'success') {
				alert("Insert Successfully");
				clearall();
				} else {

					
					alert("Insertion Failure");
					clearall();
				}

			} 

			

		}
	}
	
}


function frmrolesubmit()
{
   
    
 
       var sele_bnk="";
      // bnk=document.frmValidationSummaryRep.bank.value;
      // alert("bank id is   ____"+bnk);
      // var doj=document.frmValidationSummaryRep.doj.value;
      
       
        
        if(document.lpc_issued_details.select_branches.length)
        {
                  for(i=0;i<document.lpc_issued_details.select_branches.length;i++)
                    {
                            
                            	sele_bnk= sele_bnk+document.lpc_issued_details.select_branches[i].value +",";
                               
                            
                    }
                    
        }
        xmlhttp2 = getTransport();
        if (xmlhttp2 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url2=null;
        if(sele_bnk=="")
        {
        	sele_bnk=0;
        }
       
       // alert(sele_bnk);
       // alert("a/c unit id"+acc);
        var off_id=document.lpc_issued_details.txtOffId.value;
        url2 = "../../../../HRM_Pay_local_inst_branch?command=submitt&off_id="+ off_id+"&acc_no="+ acc_no+"&cata_type="+cata_type+"&cata_sub_type="+cata_sub_type+"&sele_bnk="+sele_bnk;
 
        xmlhttp2.open("GET", url2, true);
		xmlhttp2.onreadystatechange = stateChanged2;
		xmlhttp2.send(null);
      
}


function frmrolevalidate()
{
   
    
 //alert("validate----");
 var sele_bnk="";
 //bnk=document.frmValidationSummaryRep.bank.value;
 //alert("bank id is   ____"+bnk);
// var doj=document.frmValidationSummaryRep.doj.value;

 
 var off_id=document.lpc_issued_details.txtOffId.value;
 if(document.lpc_issued_details.select_branches.length)
 {
           for(i=0;i<document.lpc_issued_details.select_branches.length;i++)
             {
                     
                     	sele_bnk= sele_bnk+document.lpc_issued_details.select_branches[i].value +",";
                        
                     
             }
             
 }
        xmlhttp3 = getTransport();
        if (xmlhttp3 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url3=null;
        if(sele_bnk=="")
        {
        	
        	alert("Empty Selected Branches  List");
        	document.lpc_issued_details.select_branches.focus();
        	return false;
        }
        else
        {
       
        //alert(sele_bnk);
       // alert("a/c unit id"+acc);
        //alert(sele_bnk);
        	//acc=document.frmValidationSummaryRep.cmbsgroup1.value;
        	 url3 = "../../../../HRM_Pay_local_inst_branch?command=validate&off_id="+ off_id+"&acc_no="+ acc_no+"&cata_type="+cata_type+"&cata_sub_type="+cata_sub_type+"&sele_bnk="+sele_bnk;
 
        xmlhttp3.open("GET", url3, true);
        xmlhttp3.onreadystatechange = stateChanged3;
        xmlhttp3.send(null);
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
var branchName = "";
function getInstitution() {
try{
	var id = document.getElementById("categoryname").value;
	if (id.length == 0) {
		alert("Select Institution Category");
		return false;
	}
	url = "../../../../HRM_Pay_local_inst_branch?command=getInstitution&categoryname="
			+ id;

	
	 var te = document.getElementById("institutionName");
	 try{
		te.innerHTML = "";
	 }
	 catch(E)
	 {
		 te.innerText="";
	 }

	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		//alert('lop');

		//   alert('lop');
		if (req.readyState == 4) {
			if (req.status == 200) {

				var type = document.getElementById("institutionName");
				//type.innerHTML = '';
				var baseResponse = req.responseXML
						.getElementsByTagName("response")[0];
				//alert(baseResponse);
				// var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
				var len = 0;
				try {
					len = baseResponse.getElementsByTagName("record").length;
					//alert("gg"+len);
				} catch (e) {
					//alert("gg");
					//var append="<option value=''>--Select--</option>";
					// type.innerHTML=append;
					// TODO: handle exception
				}
			
				//var append="<option value=''>--Select--</option>";
				//var   
				var option = document.createElement("OPTION");
				option.text = "--Select--";
				option.value = 0;
				try {
					type.add(option);
				} catch (errorObject) {
					type.add(option, null);
				}
				for ( var k = 0; k < len; k++) {
					//alert('hi before');
					var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
					var name = baseResponse
							.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
					//started
					var option = document.createElement("OPTION");
					option.text = name;
					option.value = id;

					try {
						type.add(option);
					} catch (errorObject) {
						type.add(option, null);
					}
					//ended
					//if(id==branchName)
					//{
					//	append+="<option value='"+id+"' selected>"+name+"</option>";
					//}
					//else
					//	{
					//		append+="<option value='"+id+"'>"+name+"</option>";
					//	}

				}
				//alert(append);
				//alert(append);
				//  type.innerHTML=append;
				var te = document.getElementById("available_branches");
				te.innerHTML = "";
				var ype = document.getElementById("select_branches");
				ype.innerHTML = "";
				//type.innerText=append;
				//  alert(brachName);
				// alert("ds");
				// alert(branchName);
				// document.CadreForm.branchName.Value=branchName;
				//  alert("ds");
			}
		}

	}

	req.send(null);
	//  alert(brachName);
}
catch(E)
{
	//alert(E);
	}

}

function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {

try
{
			var i = 0;
			var des = document.getElementById("available_branches");
			des.innerHTML = '';

			var response1 = "";
			response1 = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command1 = response1.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = response1.getElementsByTagName("flag")[0].firstChild.nodeValue;
			var bank_id = response1.getElementsByTagName("bank_id").length;

			if (command1 == "get") {

				if (flag1 == 'success') {
					

					var val = response1.getElementsByTagName("bank_id").length;

					//var option = document.createElement("OPTION");
					for ( var i = 0; i < val; i++) {

						var id = response1.getElementsByTagName("bank_id")[i].firstChild.nodeValue;
						var name = response1.getElementsByTagName("bank_name")[i].firstChild.nodeValue;
						var option = document.createElement("OPTION");
						option.text = name;
						option.value = id;

						try {
							des.add(option);
							
						} catch (errorObject) {
							des.add(option, null);
						}
					}

				} else {

					alert("Failure in loading values");
				}

			}
}catch(E)
{
	//alert(E);
}
		}
		
	}
	

}

function stateChanged1() {

	if (xmlhttp1.readyState == 4) {
		if (xmlhttp1.status == 200) {

			var i = 0;

			var des1 = document.getElementById("select_branches");
			des1.innerHTML = '';
			var response2 = "";
			response2 = xmlhttp1.responseXML.getElementsByTagName("response")[0];
			command = response2.getElementsByTagName("command1")[0].firstChild.nodeValue;
			flag = response2.getElementsByTagName("flag1")[0].firstChild.nodeValue;
			var bank_id = response2.getElementsByTagName("bank_id1").length;
			var processflow = "";
			var proceddflow = 0, cr = 0;
			if (command == "get1") {

				if (flag == 'success') {

					//alert("under success");
					var value = response2.getElementsByTagName("bank_id1").length;

					var option = document.createElement("OPTION");
					for ( var i = 0; i < value; i++) {

						// alert("under loop");
						var id = response2.getElementsByTagName("bank_id1")[i].firstChild.nodeValue;
						var name = response2.getElementsByTagName("bank_name1")[i].firstChild.nodeValue;
						processflow = response2
								.getElementsByTagName("process_flow_id1")[i].firstChild.nodeValue;
						var option = document.createElement("OPTION");
						option.text = name;
						option.value = id;

						if (processflow == 'FR') {
							proceddflow = proceddflow + 1;

							// alert("process flow id is fr");
							try {

								option.style.color = "green";
								option.style.backgroundColor = "#fafafa";
								des1.add(option);
							} catch (errorObject) {
								option.style.color = "green";
								option.style.backgroundColor = "#fafafa";
								des1.add(option, null);
							}
						} else {

							cr = cr + 1;
							try {
								des1.add(option);
							} catch (errorObject) {
								des1.add(option, null);
							}

						}
					}
					if (proceddflow == value && value != 0) {
						//alert("Already Validated");
						document.frmValidationSummaryRep.Submit3.disabled = true;
						document.frmValidationSummaryRep.Submit4.disabled = true;
						document.frmValidationSummaryRep.validate.disabled = true;
					}

					else if (cr == 0) {
						document.frmValidationSummaryRep.validate.disabled = true;
					} else {
						document.frmValidationSummaryRep.Submit3.disabled = false;
						document.frmValidationSummaryRep.Submit4.disabled = false;
						document.frmValidationSummaryRep.validate.disabled = false;
					}

				} else {

					alert("Failure in loading values");
				}

			}

		}
	}

}
function call(command) {
	xmlhttp = getTransport();
	xmlhttp1 = getTransport();
	xmlhttpp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttp1 == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttpp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var url = "", url1 = "", url11 = "";

	if (command == "get") {

		var id = document.getElementById("institutionName").value;
		if (id.length != "") {

			
			url = "../../../../HRM_Pay_local_inst_branch?command=get&acc_no="+ acc_no+"&cata_type="+cata_type+"&cata_sub_type="+cata_sub_type;
			//url = "../../../../Local_bnk_bran_mst_detail?command=get&acc="+acc+"&bnk="+bnk+"&dist="+dist;
			//alert(url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			url1 = "../../../../HRM_Pay_local_inst_branch?command=get1&acc_no="+ acc_no+"&cata_type="+cata_type+"&cata_sub_type="+cata_sub_type;
		
			//url1 = "../../../../Local_bnk_bran_mst_detail?command=get1&acc="+acc+"&bnk="+bnk+"&dist="+dist;

			xmlhttp1.open("GET", url1, true);
			xmlhttp1.onreadystatechange = stateChanged1;
			xmlhttp1.send(null);
		}

	}
}
var acc_no=0;
var cata_type="";
var cata_sub_type="";

function getInst_branches() {
	
	acc_no=document.getElementById("Acc_unit_code").value;
	cata_type=document.getElementById("categoryname").value;
	cata_sub_type=document.getElementById("institutionName").value;
	call('get');

	/*
		var id=document.getElementById("institutionName").value;

		//if(id.length==0)
		//{
		//	alert("Select Institution Name");
		//	return false;
		//}
		 url="../../../../HRM_Pay_local_inst_branch?command=getBranches&institutionName="+id ;

	 	 // alert(url);

	       var req=getTransport();
	       req.open("GET",url,true);        
	       req.onreadystatechange=function()
	       {
	    	   //alert('lop');

	    		//   alert('lop');
	    	   if(req.readyState==4)
	    	   {
	    	       if(req.status==200)
	    	       {    

	    		   var tye=document.getElementById("available_branches");   
	    		   tye.innerHTML='';
	    		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	               //alert(baseResponse);
	              // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	    			var len=0;
	    			try{
	    			len=baseResponse.getElementsByTagName("record").length;
	    			//alert("gg"+len);
	    			}
	    			catch (e) {
	    				//alert("gg");
	    			//	var append="<option value='0'>--Select--</option>";
	    				 // type.innerHTML=append;
						// TODO: handle exception
					}
	    			//var append="";
	    	         //var   
	    			for(var k=0;k<len;k++)
	    	        {
	    				//alert('hi before');
	    				var falg=true;
	    				var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
	    				var name = baseResponse.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
	    				//started
	    				var opt=document.createElement("OPTION");
	    				opt.text=name;
	    				opt.value=id;

	                    try
	                    {
	                    	tye.add(opt);
	                    }
	                    catch(errorObject)
	                    {
	                    	tye.add(opt,null);
	                    }
	    				//ended
	    				//if(id==branchName)
	    				//{
	    				//	append+="<option value='"+id+"' selected>"+name+"</option>";
	    				//}
	    				//else
	    				//{
	    					//if(falg)
	    				//	{
	    					//append+="<option value='"+id+"' >"+name+"</option>";
	    				//	falg=false;
	    				//	}
	    				//	else
	    				//	{
	    				//		append+="<option value='"+id+"' >"+name+"</option>";
	        			//		falg=true;
	    					//}
	    				//}


	    	        }
	    			//alert(append);
	    			//alert(append);
	    		   //type.innerHTML=append;
	    			//type.innerText=append;
	    		 //  alert(brachName);
	    		  // alert("ds");
	    		  // alert(branchName);
	    		  // document.CadreForm.branchName.Value=branchName;
	    		 //  alert("ds");
	    	       }
	    	       }	   

	       }

	                       req.send(null);
	            //  alert(brachName);
	 */
}
function add() {
	var id = document.getElementById("institutionName").value;
	var txtOffId = document.getElementById("txtOffId").value;
	var select_branches = document.getElementById("select_branches");
	var Acc_unit_code = document.getElementById("Acc_unit_code").value;

	var selectBranch = "";
	if (select_branches.length < 1) {
		alert('There is no item(s) in Source Box');
		return false;
	}

	var length = select_branches.options.length;
	for (i = 0; i < length; i++) {
		var text = select_branches.options[0].text;
		var value = select_branches.options[0].value;
		selectBranch = value + "," + selectBranch;
	}
	if (id.length == 0) {
		alert("Select Institution Name");
		return false;
	}
	url = "../../../../HRM_Pay_local_inst_branch?command=Add&institutionName="
			+ id + "&txtOffId=" + txtOffId + "&selectBranch=" + selectBranch
			+ "&Acc_unit_code=" + Acc_unit_code;

	//alert(url);

	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		//alert('lop');

		//   alert('lop');
		if (req.readyState == 4) {
			if (req.status == 200) {

				var baseResponse = req.responseXML
						.getElementsByTagName("response")[0];

				updateResponse(baseResponse);
			}
		}
	}
	req.send(null);

}

function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;

	if (res == "success") {
		//alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
		if (response.getElementsByTagName("value")[0].firstChild.nodeValue == "added") {

			alert("Records Added Successfully");

			clearAll();
			//callServer('Get','null');
		}
	}
}
function clearAll() {
	document.getElementById("institutionName").value = "";
	document.getElementById("categoryname").value = "";
	var type = document.getElementById("available_branches");
	type.innerHTML = "";
	type = document.getElementById("select_branches");
	type.innerHTML = "";
}
