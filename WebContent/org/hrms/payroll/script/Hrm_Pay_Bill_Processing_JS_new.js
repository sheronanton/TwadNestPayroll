var winemp;
var cmd2="";
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
function getxmlhttpObject()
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
 if (!req && typeof XMLHttpRequest != 'undefined') 00000
 {
       req = new XMLHttpRequest();
 }   
 return req;
} 




function loadMonth()
{
	
	var sales_year=document.bill_processing.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check Processing Year ");
	
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.bill_processing.syear.value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year>year)
    {
    	alert("Processing Year Should be Less than or equal to Current Year");
    	document.bill_processing.syear.value='';
    	 var child=sales_month.childNodes;
    	   for(var c=child.length-1;c>1;c--)
    	   {
    	       sales_month.removeChild(child[c]);
    	   }
    }
    else
    {
    	if(sales_year<year-5)
    	{
    		alert("Check Processing Year");
    		document.bill_processing.syear.value='';
    		 var child=sales_month.childNodes;
    		   for(var c=child.length-1;c>0;c--)
    		   {
    		       sales_month.removeChild(child[c]);
    		   }
    }
    	else
    	{
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    var child=sales_month.childNodes;
   for(var c=child.length-1;c>0;c--)
   {
       sales_month.removeChild(child[c]);
   }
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
    call('get');
    }
    }
}
function getPay_sub(){
	//call('get'); 
	//alert("getPay_sub");
	var pay_group_id=document.bill_processing.pay_group_id.value;
	var txtOffId=document.bill_processing.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	
	     var req=getxmlhttpObject();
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
		    			 document.forms["bill_processing"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
	    
}




var s=0;
var hier=true;
var level=true;
var city=true;
var  other=true;
    
var change=0;



 

var acc=0;


function call(command) {
//alert(command);
	xmlhttp = getxmlhttpObject();
	xmlhttp1 = getxmlhttpObject();
	xmlhttpp = getxmlhttpObject();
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
	var url = "",url1="",url11="";
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.txtOffId.value;
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;
	if (command == "get") {
		url = "../../../../Hrm_Pay_regbill_process_trn.av?command=getdetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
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
		                   //  alert("--"+id);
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
							//alert("Process ID not found or Freezed");
						} else {
							//alert("Failure in loading values");
						}
					} 
				}
			}
		};
		xmlhttp.send(null);
	} 
	else if (command == "empcheck") {
		var pay_group_id=document.bill_processing.pay_group_id.value;
		var sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=empcheck&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth;
	//alert(url11);
		xmlhttpp.open("GET", url11, true);
		xmlhttpp.onreadystatechange = stateChanged5;
		xmlhttpp.send(null);
	} 
	else if (command == "getall") {
		var pro_id=document.bill_processing.pro_id.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=getall&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pro_id"+pro_id;
	  // alert(url11);
		xmlhttpp.open("GET", url11, true);
		xmlhttpp.onreadystatechange = stateChanged2;
		xmlhttpp.send(null);
	} 
	else if (command == "empcheck_select") {
		var pay_group_id=document.bill_processing.pay_group_id.value;
		var sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		
			url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=empcheck_select&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth;
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
		} 
	else if(command=="employeedetails")
	{
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var acc_off_id=document.bill_processing.cmbOffice_code.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var pay_group_id=document.bill_processing.pay_group_id.value;
		var pay_sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var pay_process_id=document.bill_processing.pro_id.value;
		
		var url = "../../../../Hrm_Pay_Bill_Process_Validation?command=employeedetails&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
		xmlhttpp.open("GET", url, true);
		xmlhttpp.onreadystatechange = ValidationGrid;
		xmlhttpp.send(null);
	}
}




function callServer(command)
{
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.cmbOffice_code.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;	
	var pay_process_id=document.bill_processing.pro_id.value;
	document.getElementById('pop1').style.display='block';
	
	 if(command=="Earnings")
	 {
			var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command=Earnings&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
			
	 }
	 else if(command=="PayBill_Process")
	 {
		 if(document.getElementById("pro_id").value=="")
		 {
			 alert("Process Id not found or Freezed for this month");
			var url="";
		 }
		 else if(document.getElementById("ind").checked==true && document.getElementById("eid").value=="")
		 {
			 alert("Enter Employee ID");
			 document.getElementById('pop1').style.display='';
			 return false;
			var url="";
		 }
		 else
		 {
			 var cmd="";
			 if(document.getElementById("all").checked==true)
					{cmd="PayBill_Process";
			 			cmd2="all";}
				else
				{	cmd="PayBill_Process_ind";
			 	cmd2="ind";}
			 
			 var employee_id=document.getElementById("eid").value;
			 
			 
			var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command="+cmd+"&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code+"&employee_id="+employee_id;
//			alert(url);
		 }
			
	 }
	 if(command=="Deductions")
	 {
			var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command=Deductions&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
			
	 }
	 else if(command=="Recovery")
	 {
		    var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command=Recovery&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
			
		 
	 }
	 else if(command=="PreprocessEarn")
	 {
		  
		 
		 var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command=PreprocessEarn&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
			
	 }
	// alert(url);
	 if(url=="")
	 {
		 document.getElementById('pop1').style.display='none';
	 }
	 else
	 {
	 var req=getxmlhttpObject();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	
	 }
	
}

function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			///alert(req.responseText);
			document.getElementById('pop1').style.display='none';
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	            
	              if(command=="Recovery")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	               alert("Recovery Pre-Process Calculation Excueted");
	            	               clearcombo();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              if(command=="Earnings")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	               alert("Earnings Calculation Succeeded");
	            	               clearcombo();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              if(command=="PayBill_Process")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	    			
	            	               alert("Pay Bill Processing / Kindly Wait");
	            	               if(cmd2=='all'){
	            	               testing();}
	            	              // clearcombo();
	            	              // }
	            	    			//else{
	            	    		//		reprocess();
	            	    		//	}
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              else if(command=="getEmployee"){
		            	var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		        			if(flag=="success"){
		        				
		        				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
		        				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
		        				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
		        				document.getElementById("ename").value=empname;
		        				document.getElementById("edesg").value=DESIGNATION;
		        				 
		        			}
		        			else
		        			{
		        				alert("Employee Id does not belongs to this office . ");
		        				javascript:location.reload(true);
		        			}
		        			
		        			
		        			}
	              
	              
	              if(command=="Deductions")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	               alert("Deductions Calculation Succeeded");
	            	               clearcombo();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              if(command=="EarningsPreprocess")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	               alert("Earnings Pre-Process Excueted");
	            	               clearcombo();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              
	              
	              
		}
	}
}






function clearAll() {
	
	document.bill_processing.pay_group_id.selectedIndex = 0;
	document.bill_processing.pro_id.selectedIndex = 0;
	call('get');
	 

	
	
}

function clearcombo()
{
	//alert("HELLO");
	document.bill_processing.pay_group_id.selectedIndex = 0;
	document.bill_processing.pro_id.selectedIndex = 0;
	call('get');
	
}


function met()
{

	

	if(document.getElementById("eid").value=="" || document.getElementById("eid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		//document.getElementById("smonth").selectedIndex=0;
		   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getemployee&employee="+txtEmployeeid+"&office="+office;
	       //alert(url);
		   var req=getxmlhttpObject();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   processResponse(req);
	       }
	       req.send(null);
	}




}
function change_event()
{
	if(document.getElementById("all").checked==true)
		document.getElementById("empdetails").style.display='none';
	else
		document.getElementById("empdetails").style.display='';
}

function testing(){
	//alert("re process");
	
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.cmbOffice_code.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;	
	var pay_process_id=document.bill_processing.pro_id.value;
	//var employee_id=document.getElementById("eid").value;
	document.getElementById('pop2').style.display='block';
	//document.getElementById("smonth").selectedIndex=0;
	 var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command=Reprocess&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
     //  alert(url);
	 
		
	   var req=getxmlhttpObject();
       req.open("POST",url,true);
       req.onreadystatechange=function()
       { 
    	   processResponse2(req);
       }
       req.send(null);
}

function processResponse2(req)
{
	
if(req.readyState==4)
{
	if(req.status==200)
	{		
		//document.getElementById('pop1').style.display='none';
		      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
              var tagCommand=baseresponse.getElementsByTagName("command")[0];
              var command=tagCommand.firstChild.nodeValue;
              
             /* var responsee="";
		 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
					var command2 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;*/
					//alert("command2--"+command);
					
					var len=baseresponse.getElementsByTagName("empid").length;
					//alert("Length>>>>"+len);
					
					//var bank_id = responsee.getElementsByTagName("pay").length;
            

            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	
            	    if(flag=='success')
            	    {
            	    	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
            		var syear=document.bill_processing.syear.value;
            		var smonth=document.bill_processing.smonth.value;
            		var acc_off_id=document.bill_processing.cmbOffice_code.value;
            		var pay_group_id=document.bill_processing.pay_group_id.value;	
            		var pay_process_id=document.bill_processing.pro_id.value;
            	             //  alert("Recovery Pre-Process Calculation Excueted");
            	              // clearcombo();
            	//	alert("len -"+len);
            	               cmd="PayBill_Process_ind";
            	               for(var i=0;i<len;i++)
       						{
       						var emp_id = baseresponse.getElementsByTagName("empid")[i].firstChild.nodeValue;
       						//alert("eid-"+emp_id);
       						
            	       		var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation_new2?command="+cmd+"&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code+"&employee_id="+emp_id;
        	       						//alert("ind-"+url);
        	       						var req=getxmlhttpObject();
        	       				       req.open("POST",url,true);
        	       				       req.onreadystatechange=function()
        	       				       { 
        	       				    	   processResponse3(req);
        	       				       }
        	       				       req.send(null);
            	    }
            	               }
            	    else
            	    {
            	    	alert("process failure");
            	    }
              
	}
}
}
function processResponse3(req)
{
	
if(req.readyState==4)
{
	if(req.status==200)
	{
		document.getElementById('pop2').style.display='none';
	      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
        var tagCommand=baseresponse.getElementsByTagName("command")[0];
        var command=tagCommand.firstChild.nodeValue;
        if(command=="PayBill_Process")
        {

      	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
      	
      	    if(flag=='success')
      	    {
      	               alert("Pay Bill Processing Calculation Succeeded ");
      	             ////  testing();
      	              
      	    }
      	    else
      	    {
      	    	alert("process failure");
      	    }
        }
	}
}
}