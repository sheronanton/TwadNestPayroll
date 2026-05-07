var xmlhttp;var seq=0;var common="",mn,yr,v;
function Exit()
{
    window.close();
}

var winemp;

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
function clearall()
{ 
	   document.salary_details.cmbAcc_UnitCode.selectedIndex = 0;
	   document.salary_details.cmbOffice_code.selectedIndex = 0;
      
       document.salary_details.eff_month.selectedIndex = 0;
       document.getElementById('pay_bill_subgroup_id').length = 1;
       document.getElementById("pro_id").selectedIndex=0;
       document.salary_details.pay_bill_subgroup_id.selectedIndex = 0;
       document.salary_details.pay_bill_group_id.selectedIndex= 0;
}
function changegroup()
{
	document.getElementById("pay_bill_group_id").selectedIndex = 0;
	document.getElementById("pro_id").selectedIndex = 0;
	document.getElementById("pay_bill_subgroup_id").selectedIndex = 0;
	getPay_sub();
}

function type_function(type){
	if(type=='all'){
		document.getElementById("sub").style.display='none';
	}
	else{
		document.getElementById("sub").style.display='';
	}
	
}


function call(command)
{
xmlhttp=getxmlhttpObject();
if(xmlhttp==null)
{
    alert("Your borwser doesnot support AJAX");
    return;
    }   
        var office_id;
        var url="";
        if(command=="print")
        { 
                if(nullCheck())
                {
                	  txtOffId=document.getElementById("txtOffId").value;
                      eff_month=document.getElementById("eff_month").value;
                      eff_year=document.getElementById("eff_year").value;
                      url="../../../../../pay_bill_details?command=print&txtOffId="+txtOffId+"&eff_month="+eff_month+"&eff_year="+eff_year;
                      xmlhttp.open("GET",url,true);
                      xmlhttp.onreadystatechange=stateChanged;
                      xmlhttp.send(null);       
        }
    }
}


function nullCheck()
{
//	if (document.salary_details.cmbAcc_UnitCode.selectedIndex == 0) {
//		alert("Select Accounting Unit Code");
//		return false;
//	}
//	else if (document.salary_details.cmbOffice_code.selectedIndex == 0) {
//		alert("Enter Accounting For Office Code");
//		return false;
//	}
	//alert(document.getElementById("pro_id").value);
	 if (document.salary_details.eff_year.value.length!=4) {
		alert("Enter Valid Year");
		return false;
	}

	 else if(document.getElementById("pro_id").value=="")
	 {
		 alert("Salary Process Id not found for this Month");
		 return false;
	 }

	else if(document.getElementById("group").checked==false){
	 if (document.salary_details.pay_bill_subgroup_id.selectedIndex == 0) {
		alert("Select the Paybill Sub Group");
		return false;
	}
	 else
	 {
		 
		 checkprocess();
		
		
	 }
	}
	else
	{
		   //ddocument.getElementById('pop1').style.display='block';
		 checkprocess();
		
	}
}
function checkprocess(){
	
	var processid=document.salary_details.pro_id.value;


	var  url="../../../../pay_bill_details?command=pro_status&processid=" + processid;
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	    	 processresponse(req);
	   	 
	     };   
	     req.send(null);
}
function paybillprocessing()
{
	//alert("Come here");
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var syear=document.getElementById("eff_year").value;
	var smonth=document.getElementById("eff_month").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_bill_group_id").value;	
	var pay_process_id=document.getElementById("pro_id").value;
	document.getElementById('pop1').style.display='block';

	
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
		   	        	 alert("Pay Bill Processing Calculation Succeeded");
		   	        	
					    
		   	        	document.salary_details.submit();
		   	        	document.getElementById('pop1').style.display='none';
		   	        	 
		   	         }
		   	     }
		     };
			     req.send(null);
	 
}
function processresponse(req)
{
	 if(req.readyState==4)
	     { 
	         if(req.status==200)
	         {
    var response=req.responseXML.getElementsByTagName("response")[0];
    var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
   
 	if(res=="success")
 	{
 		//alert("Hello");
 	     var PAYBILL_PROC_REQUIRED=response.getElementsByTagName("PAYBILL_PROC_REQUIRED")[0].firstChild.nodeValue;
 	    // alert(PAYBILL_PROC_REQUIRED);
 	     if(PAYBILL_PROC_REQUIRED=='Y')
 	     {
 	    	//alert("Kindly Do Paybill Processing");
 	    	paybillprocessing();
 	     }
 	     else
 	     {
 	    	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
 	    	var eff_year=document.getElementById("eff_year").value;
 	    	var eff_month=document.getElementById("eff_month").value;
 	    	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
 	    	var pay_bill_group_id=document.getElementById("pay_bill_group_id").value;	
 	    	var pro_id=document.getElementById("pro_id").value;
 	    	var color=document.getElementById("color").value;
 	     	var output=document.getElementById("output").value;
 	     	var pay_bill_subgroup_id=document.getElementById("pay_bill_subgroup_id").value;
 	     	var txtOffId=document.getElementById("txtOffId").value;
 	     	url="";
 	     	url=url+"salary_details_report.jsp?cmbAcc_UnitCode="+cmbAcc_UnitCode+"&eff_year="+eff_year+"&eff_month="+eff_month+"&cmbOffice_code="+cmbOffice_code;
 	     	url=url+"&pay_bill_group_id="+pay_bill_group_id+"&pro_id="+pro_id+"&color="+color+"&output="+output+"&pay_bill_subgroup_id="+pay_bill_subgroup_id+"&txtOffId="+txtOffId;
 	     	//alert(url);
 	    	window.location.href=url;
 	    	 //document.salary_details.submit();
 	     }
 	}
 	else
 		alert("Kindly Do Paybill Processing");
	     }
	     }
}
function getPay_sub(){
	getPayProcess();
	var pay_bill_group_id=document.salary_details.pay_bill_group_id.value;
	var txtOffId=document.salary_details.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId;
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	   	  if(req.readyState==4)
	   	     { 
	   	         if(req.status==200)
	   	         {
	        var response=req.responseXML.getElementsByTagName("response")[0];
	        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	     	if(res=="sucess")
	     	{
	     		    var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
	     			for ( var i =0; i <len; i++) {
	     				var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
	     				var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
			    		 var opt = document.createElement("option");
		    			 opt.setAttribute('value',INSTN_ID);
		    			 opt.innerHTML =INSTN_NAME;
		    			 document.forms["salary_details"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
}












