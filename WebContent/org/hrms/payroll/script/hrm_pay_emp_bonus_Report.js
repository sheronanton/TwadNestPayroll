
var xmlhttp;

var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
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

function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("pro_year").value=year;
	 loadMonth();
	 
}

function loadMonth()
{ 
	  
	var sales_year=document.getElementById("eff_year").value;
	var length=sales_year.length;
	
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
   // var sales_year=document.func_as_pay_ele_form.eff_year.value;
     var sales_month=document.getElementById("eff_month");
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
    getPayProcess();
}

function loadMonthda()
{
	
	var sales_year=document.hrm_pay_emp_bonus_Report.eff_year.value;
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
    var year1=dt.getFullYear();
    var month1=dt.getMonth();
    month1=month1+1;
   // var sales_year=document.func_as_pay_ele_form.eff_year.value;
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
//    for(i=month;i>=0;i--)
//    {
//   alert(month);
   if(parseInt(year)==parseInt(year1))
   {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month-1]);
        
        opt.setAttribute("value",month);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        
        if((month+1)==month)
        {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month]);
        
        opt.setAttribute("value",month+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        }
   }
       
//    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}

function take_year()
{
	var yr=document.getElementById('eff_year').value;
	 var dt=new Date();
	 var year=dt.getFullYear();
	 if(yr=="")
	 {
		 alert("Please Enter Year");
		 document.getElementById('eff_year').focus();
		 document.getElementById('smonth').selectedIndex=0;
		 return false;

	 }
	 else if((yr<1960) || (yr>year))
	 {
		 alert("Please Enter Valid year");
		 document.getElementById('eff_year').value="";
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

//
//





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

	 

function Proce_id(){

	try{
		document.getElementById("pro_id").innerHTML="";
		var smonth=document.getElementById("eff_month").value;
		//alert("smonth==>"+smonth);
		var eff_year=document.getElementById("eff_year").value;
		var txtOffId=document.getElementById("txtOffId").value;
		var pay_bill_group_id=document.getElementById("pay_bill_group_id").value;
		
		
		
	
	
		
			url="../../../../hrm_pay_emp_bonus_Report?command=getProcess_id&txtOffId=" + txtOffId+"&eff_year="+eff_year+"&smonth="+smonth+"&pay_bill_group_id="+pay_bill_group_id;
//			alert(url);
			var req=getTransport();
			req.open("POST",url,true);   
			req.onreadystatechange=function()
			{
				 pro_response(req);
			};   
			req.send(null);
		
		return true;
	}
	catch(E)
	{
		return false;
	}

}

function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../hrm_pay_ECS_report_Bonus?command=getdetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
//	alert(url);
	xmlhttp.open("GET", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pro_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>0;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (xmlhttp.readyState == 4) {
			if (xmlhttp.status == 200) {
				 var i=0;
	 	    var responsee="";
	 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				var bank_id = responsee.getElementsByTagName("pay").length;
				if (command1 == "PAY_PROCESS_ID") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("pay").length;
	                  var option=document.createElement("OPTION");
	                 for(var i=0;i<value;i++)
	                  {
	                      var id=responsee.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	                      var name=responsee.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	                      var option=document.createElement("OPTION");
	                        option.text=id+"-"+name;
	                        option.value=id;
	                        try
	                        {
	                       	 bank.add(option);
	                        }
	                        catch(errorObject)
	                        {
	                       	 bank.add(option,null);
	                        }
	                  }
					}else if(flag1 == 'notexist'){
						//alert("Data Not Found");
					} else {
						//alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);

}


function pro_response(req)
{
	if(req.readyState==4)
	{ 
		if(req.status==200)
		{  
			var baseresponse=req.responseXML.getElementsByTagName("resp")[0];
		
              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
          
              var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
			  var itemcombo=document.getElementById("pro_id");
			  var len=baseresponse.getElementsByTagName("count");
			  
			if(flag=="success")
			{		
				for(var i=0;i<len.length;i++)
				{
				
				 var sub_id=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
				 var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
		          var proc= sub_id+ '-'+PAY_PROCESS_DESC;
		            var opt =document.createElement("option"); 
		            var text=document.createTextNode(proc);
		            opt.setAttribute("value",sub_id);
		            opt.appendChild(text);
		            itemcombo.appendChild(opt);  
		            
				}
				
			}
			
		}
	}
}
function clearall()
{ 
	  
      
      
       document.getElementById("pro_id").selectedIndex=0;
      
}
function Load_Name(){
	try{
		//document.getElementById('pay_element_id').length = 1;
		var smonth=document.hrm_pay_emp_bonus_Report.smonth.value;
		var unit_id=document.hrm_pay_emp_bonus_Report.unit_id.value;
		var cmbOffice_code=document.hrm_pay_emp_bonus_Report.cmbOffice_code.value;
		var eff_year=document.hrm_pay_emp_bonus_Report.eff_year.value;
		var pay_bill_Group_id=document.hrm_pay_emp_bonus_Report.pay_bill_Group_id.value;
		var process_type=document.getElementById("pay_bill_type").value;
		if((unit_id!="") && (cmbOffice_code!="") && (eff_year!="")&& (smonth!="")&& (pay_bill_Group_id!="")){
			url="../../../../Pay_Bill_Process_Details?command=Load_Name&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&eff_year="+eff_year+"&smonth="+smonth+"&pay_bill_Group_id="+pay_bill_Group_id+"&process_type="+process_type;
			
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
	var smonth=document.hrm_pay_emp_bonus_Report.smonth.value;
	var unit_code=document.hrm_pay_emp_bonus_Report.unit_id.value;
	var acc_off_id=document.hrm_pay_emp_bonus_Report.cmbOffice_code.value;
	var syear=document.hrm_pay_emp_bonus_Report.eff_year.value;
	var pay_group_id=document.hrm_pay_emp_bonus_Report.pay_bill_Group_id.value;	
	var pay_process_id=proid;


		
		var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation?command=PayBill_Process&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
				//alert(url);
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
			   	        	self.location='Pay_Encashment_resultpage.jsp';
						    
			   	        	
			   	        	
			   	        	 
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
				//alert("hai 12");
				if (flag == 'success') {
					var desc=document.getElementById("proc_des").value;
					var process_id = response.getElementsByTagName("processid")[0].firstChild.nodeValue;
					//alert(desc);
					//alert(process_id);
					document.write("<html><head><link href='../../../../css/Sample3.css' rel='stylesheet' media='screen'/></head><body><table border='1'><tr class='tdH'><td height='20px'></td></tr><tr><td> Successfully Created supplement process id TERMINAL EL ENCASHMENT ( "+process_id+" - "+desc+" )</td></tr><tr class='tdH' align='center' ><td><input type='button' align='center' value='close' onclick='javascript:self.close()'></input></td></tr></table></body></html>  ");
					//alert("Added Successfully");
					//clear1();
					
					//var processid = response.getElementsByTagName("processid")[0].firstChild.nodeValue;
					//alert(processid);
					//paybillprocess(processid);
					
					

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
	if(document.hrm_pay_emp_bonus_Report.eff_year.value=="")
	{
		alert("Enter Process Year!");
		ret=false;
	}
	else if(document.hrm_pay_emp_bonus_Report.smonth.selectedIndex==0)
	{
		alert("Choose Process Month !");
		ret=false;
	}
	
	else if(document.hrm_pay_emp_bonus_Report.off_id.value=="")
	{
		alert("Enter Office ID!");
		ret=false;
	}
	
	else if(document.hrm_pay_emp_bonus_Report.proc_des.value=="")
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
			var eff_year=document.getElementById("eff_year").value;
			var smonth=document.getElementById("smonth").value;
			var pay_bill_Group_id=document.getElementById("pay_bill_Group_id").value;
			var proc_des=document.getElementById("proc_des").value;
			var cmbOffice_code=document.getElementById("cmbOffice_code").value;
			var unit_id=document.getElementById("unit_id").value;
			var off_id=document.getElementById("off_id").value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
            var supp_type=document.getElementById("supp_type").value;
			
			
//			var eff_year=document.func_as_pay_ele_form.eff_year.value;
//			var smonth=document.func_as_pay_ele_form.smonth.value;		
//			var pay_bill_Group_id=document.func_as_pay_ele_form.pay_bill_Group_id.value;
//			var proc_des=document.func_as_pay_ele_form.proc_des.value;
//			var cmbOffice_code=document.func_as_pay_ele_form.cmbOffice_code.value;
//			var unit_id=document.func_as_pay_ele_form.unit_id.value;
//			var off_id=document.func_as_pay_ele_form.off_id.value;
//            var pay_bill_type=document.getElementById("pay_bill_type").value;
//            var supp_type=document.getElementById("supp_type").value;
            document.getElementById('pop1').style.display='block';
            if(supp_type=="")
            	supp_type=0;
			
		url = "../../../../Pay_Arrear_Process_Details?command=Add&eff_year="
			+ eff_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
		//alert(url);
	    xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}


	} else if (command == "Update") {
		var chk=check_null();
		if(chk==true)
		{
			
			var eff_year=document.hrm_pay_emp_bonus_Report.eff_year.value;
			var smonth=document.hrm_pay_emp_bonus_Report.smonth.value;		
			var pay_bill_Group_id=document.hrm_pay_emp_bonus_Report.pay_bill_Group_id.value;
			var proc_des=document.hrm_pay_emp_bonus_Report.proc_des.value;
			var cmbOffice_code=document.hrm_pay_emp_bonus_Report.cmbOffice_code.value;
			var unit_id=document.hrm_pay_emp_bonus_Report.unit_id.value;
			var off_id=document.hrm_pay_emp_bonus_Report.off_id.value;
			var pro_id=document.hrm_pay_emp_bonus_Report.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Encash_Process_Details?command=Update&eff_year="
				+ eff_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
		}


	} 
	else if (command == "Delete") {
		var chk=check_null();
		if(chk==true)
		{
			
			var eff_year=document.hrm_pay_emp_bonus_Report.eff_year.value;
			var smonth=document.hrm_pay_emp_bonus_Report.smonth.value;		
			var pay_bill_Group_id=document.hrm_pay_emp_bonus_Report.pay_bill_Group_id.value;
			var proc_des=document.hrm_pay_emp_bonus_Report.proc_des.value;
			var cmbOffice_code=document.hrm_pay_emp_bonus_Report.cmbOffice_code.value;
			var unit_id=document.hrm_pay_emp_bonus_Report.unit_id.value;
			var off_id=document.hrm_pay_emp_bonus_Report.off_id.value;
			var pro_id=document.hrm_pay_emp_bonus_Report.pro_id.value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			
			url = "../../../../Pay_Encash_Process_Details?command=Delete&eff_year="
				+ eff_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&supp_type="+supp_type;
			 

		xmlhttp.open("GET", url, true);

		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		}
	}

	else if (command == "get") {
		url = "../../../../Pay_Encash_Process_Details?command=get";

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
	} else if (command == "validate") {
		var chk=check_null();
		if(chk==true)
		{
			
			var eff_year=document.hrm_pay_emp_bonus_Report.eff_year.value;
			var smonth=document.hrm_pay_emp_bonus_Report.smonth.value;		
			var pay_bill_Group_id=document.hrm_pay_emp_bonus_Report.pay_bill_Group_id.value;
			var proc_des=document.hrm_pay_emp_bonus_Report.proc_des.value;
			var cmbOffice_code=document.hrm_pay_emp_bonus_Report.cmbOffice_code.value;
			var unit_id=document.hrm_pay_emp_bonus_Report.unit_id.value;
			var off_id=document.hrm_pay_emp_bonus_Report.off_id.value;
			var pro_id=document.hrm_pay_emp_bonus_Report.pro_id.value;
			var pay_bill_type=document.getElementById("pay_bill_type").value;
			var supp_type=document.getElementById("supp_type").value;
            if(supp_type=="")
            	supp_type=0;
			url = "../../../../Pay_Encash_Process_Details?command=validate&eff_year="
				+ eff_year + "&smonth=" + smonth+ "&pay_bill_Group_id=" + pay_bill_Group_id+ "&proc_des=" + proc_des+ "&cmbOffice_code=" + cmbOffice_code+ "&unit_id=" + unit_id+ "&off_id=" + off_id+"&pro_id="+pro_id+"&pay_bill_type="+pay_bill_type+"&supp_type="+supp_type;
			
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			
			
		}

	} 

}
