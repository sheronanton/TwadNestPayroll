var winemp;
function getTransport() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e1) {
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

function met_new() {

	if (document.getElementById("txtEmployeeid").value == "" || document.getElementById("txtEmployeeid").length == 0) {

		alert("Enter Employee Id");
		javascript: location.reload(true);
	} else {
		var txtEmployeeid = document.getElementById("txtEmployeeid").value;
		var off_id = document.getElementById("off_id").value;
		var process_id = document.getElementById("process_id").value;
		
		url = "../../../../hrm_pay_include_exclude?command=getemployee&txtEmployeeid="+txtEmployeeid+"&off_id="+off_id+"&process_id="+process_id;
	//	alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			newresponse(req);
		};
		req.send(null);
	}
}

function newresponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			
			alert(req.responseText);
			var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
	  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	  		
	  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  	
	  		if(command=="getemployee"){
	  			if(flag=="success"){
	  				

	  			    empname= baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;  				
	  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	  				FLAG= baseresponse.getElementsByTagName("FLAG")[0].firstChild.nodeValue;
	  			if(FLAG==0)
	  			{
	  				document.getElementById("emp_name").value=empname;
	  				document.getElementById("desg").value=DESIGNATION;
	  				document.getElementById("add").disabled=true;
	  				document.getElementById("upd").disabled=false;
	  				getIncdetails();
	  			}
	  			else
	  			{
	  				var answer = confirm("Employee Already Retired from this Office, do you want include this employee for DA Arrear Bill?")
	  				if (answer){
	  					document.getElementById("emp_name").value=empname;
		  				document.getElementById("desg").value=DESIGNATION;
		  				document.getElementById("upd").disabled=true;
		  				document.getElementById("add").disabled=false;
	  				}
	  				else{
	  					document.getElementById("txtEmployeeid").value="";
	  					document.getElementById("emp_name").value="";
		  				document.getElementById("desg").value="";
	  				}

	  			}
	  				
	  				
	  			
	  			}
	  			else
	  			{
	  				//alert("Come here");
	  				alert("Employee Not Belongs to your Paybill Group");
	  				javascript:location.reload(true);
	  				
	  			}
	  			
	  			
	  			}
	  		
	  		else if(command=="Add")
	  		{
	  			if(flag=="success")
	  			{
	  				alert("Successfully Include in DA Arrear Bill");
	  				document.getElementById("txtEmployeeid").value="";
	  				javascript:location.reload(true);
	  			}
	  		}
	  		else if(command=="Updation")
	  		{
	  			if(flag=="success")
	  			{
	  				alert("Successfully Modify Employee Staus");
	  				document.getElementById("txtEmployeeid").value="";
	  				javascript:location.reload(true);
	  			}
	  		}
	  		else if(command=="getIncdetails")
	  		{
	  			
	  			if(flag=="success")
	  			{
	  		
	  				DA_RATE_SLNO= baseresponse.getElementsByTagName("DA_RATE_SLNO")[0].firstChild.nodeValue;  				
	  			
	  				PAY_PROCESS_ID= baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
	  				INCLUDE_IN_BILL= baseresponse.getElementsByTagName("INCLUDE_IN_BILL")[0].firstChild.nodeValue;
	  				
	  				if(INCLUDE_IN_BILL=="Y")
	  				{
	  					//alert("inside y")
            			document.getElementById("Y").checked=true;
            		}
            	   else
            	    {
            		 //  alert("inside n")
            		document.getElementById("N").checked=true;
            		}
	  				document.getElementById("da_slno").value=DA_RATE_SLNO;
	  				document.getElementById("process_id").value=PAY_PROCESS_ID;
	  				
	  				//document.getElementById("").value=DA_RATE_SLNO;
	  			}
	  		}
	  		else if(command=="modifyDetails")
	  		{
	  			var flag= baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  			if(flag=="success")
	  			{
	  				alert("Pay Details Updated Successfully");
	  				javascript:location.reload(true);
	  			}
	  			else
	  			{
	  				alert("Failure To Update Pay Details");
	  			}
	  		}

		}
	}
}

function Add()
{
	var val=validation();
	if(val==true)
	{
	//alert("hai");
	var eff_year=document.getElementById("eff_year").value;
	var eff_month=document.getElementById("eff_month").value;
	var emp_id=document.getElementById("txtEmployeeid").value;
	var da_slno=document.getElementById("da_slno").value;
	var off_id=document.getElementById("off_id").value;
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var pay_bill_group_id=document.getElementById("pay_bill_group_id").value;
	var process_id=document.getElementById("process_id").value;
	if(document.getElementById("Y").checked==true)
		var stastus="Y";
	else
		var stastus="N";
	
	var req = getTransport();
	var url = "../../../../hrm_pay_include_exclude?command=Add&emp_id="
		+ emp_id + "&da_slno=" + da_slno+ "&off_id=" + off_id+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&pay_bill_group_id="+pay_bill_group_id+"&process_id="+process_id+"&stastus="+stastus+"&eff_year="+eff_year+"&eff_month="+eff_month;
	//alert(url);
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		newresponse(req);
	}
	req.send(null);
	}
}
function updation()
{
	var eff_year=document.getElementById("eff_year").value;
	var eff_month=document.getElementById("eff_month").value;
	var emp_id=document.getElementById("txtEmployeeid").value;
	var da_slno=document.getElementById("da_slno").value;
	var off_id=document.getElementById("off_id").value;
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var pay_bill_group_id=document.getElementById("pay_bill_group_id").value;
	var process_id=document.getElementById("process_id").value;
	if(document.getElementById("Y").checked==true)
		var stastus="Y";
	else
		var stastus="N";
	
	var req = getTransport();
	var url = "../../../../hrm_pay_include_exclude?command=Updation&emp_id="
		+ emp_id + "&da_slno=" + da_slno+ "&off_id=" + off_id+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&pay_bill_group_id="+pay_bill_group_id+"&process_id="+process_id+"&stastus="+stastus+"&eff_year="+eff_year+"&eff_month="+eff_month;
	alert(url);
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		newresponse(req);
	};
	req.send(null);
}
function getIncdetails()
{
	
	var emp_id=document.getElementById("txtEmployeeid").value;
	var da_slno=document.getElementById("da_slno").value;
	var off_id=document.getElementById("off_id").value;
	var req = getTransport();
	var url = "../../../../hrm_pay_include_exclude?command=getIncdetails&emp_id="+ emp_id + "&off_id=" + off_id+ "&da_slno=" + da_slno;
	//alert(url)
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		newresponse(req);
	}
	req.send(null);
}

function validation()
{
	 if(document.getElementById("eff_year").value=="")
	{
		alert("Please Enter Year");
		document.getElementById('eff_year').focus();
		return false;
	}
else if(document.getElementById("eff_month").value=="")
{
	alert("Please Select Month");
	document.getElementById('eff_month').focus();
	return false;
}
else if(document.Hrm_pay_include_exclude.status[0].checked==false && document.Hrm_pay_include_exclude.status[1].checked==false)
	 {
	 		alert("Select Yes  or No  ");
	 		return false;
	 }
else if(document.getElementById("txtEmployeeid").value=="" )
{
	alert("Please Enter Employee Id");
	document.getElementById('txtEmployeeid').focus();
	return false;
}

	else
	return true;

}

function loadMonth()
{
	
	var sales_year=document.getElementById("eff_year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	sales_year=parseInt(sales_year);
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=parseInt(month)+1;
    year=parseInt(year);
    var sales_year=document.getElementById("eff_year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("eff_month");
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
        sales_month.removeChild(child[c]);
    }
    if(sales_year>year)
    {
    	alert("year is should be "+year+" or less than "+year);
    }
    else
    {
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
//    alert(year);
//    alert(month);

   
   if(year==sales_year)
   {
	   month=month-1;
	   for(i=month;i>=0;i--)
	    {
	        var opt =document.createElement("option"); 
	        var text=document.createTextNode(monthNames[i]);
	        
	        opt.setAttribute("value",i+1);
	        opt.appendChild(text);
	        sales_month.appendChild(opt);
	       
	    }
   }
   else
   {
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }
    }
    document.getElementById("eff_month").selectedIndex=0;
   
//    callServer('GET1');
    getPayProcess();
   document.getElementById("bo").style.display='none';
}


//********************************************* GET PROCESS ID ********************************************************************

function getPayProcess()
{
 
      var acc_off_id=document.getElementById("off_id").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var PAY_BILL_GROUP_ID=document.getElementById("pay_bill_group_id").value;  
      var eff_year=document.getElementById("eff_year").value;
      var eff_month=document.getElementById("eff_month").value;
	var req=getTransport();
	
	
	
	
	
	url = "../../../../hrm_pay_include_exclude?command=procid&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&eff_year="+eff_year+"&eff_month="+eff_month;
	
	req.open("GET", url, true);
	req.onreadystatechange=function()
	{
		 var bank=document.getElementById("process_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>0;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (req.readyState == 4) {
			if (req.status == 200) {
				//alert(req.responseText);
				 var i=0;
	 	    var responsee="";
	 	  responsee = req.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				
				flag1 = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
				
				if (command1 == "procid") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("count").length;
				
	                  var option=document.createElement("process_id");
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
	req.send(null);

}





function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};













